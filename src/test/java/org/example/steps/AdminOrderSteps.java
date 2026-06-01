package org.example.steps;

import io.cucumber.java.en.*;
import io.cucumber.datatable.DataTable;
import org.example.model.Order;
import org.example.model.OrderItem;
import org.example.service.AuthService;
import org.example.service.OrderService;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class AdminOrderSteps {

    private final AuthService  authService  = SharedContext.getAuthService();
    private final OrderService orderService = SharedContext.getOrderService();

    private List<Order> lastFilteredOrders;
    private List<Order> lastAllOrders;
    private boolean     lastUpdateResult;

    @Given("администраторът е регистриран с имейл {string} и парола {string} и роля {string}")
    public void registerAdmin(String email, String password, String role) {
        authService.registerAdmin(email, password, "Admin", "User");
    }

    @Given("администраторът е влязъл с имейл {string} и парола {string}")
    public void adminLogin(String email, String password) {
        authService.login(email, password);
    }

    @Given("съществуват следните поръчки в системата:")
    public void seedOrders(DataTable table) {
        List<Map<String, String>> rows = table.asMaps();
        for (Map<String, String> row : rows) {
            List<OrderItem> items = List.of(new OrderItem(
                    row.get("продукт"),
                    Integer.parseInt(row.get("количество")),
                    Double.parseDouble(row.get("цена"))
            ));
            orderService.placeOrder(
                    row.get("имейл"),
                    row.get("адрес"),
                    row.get("плащане"),
                    items
            );
        }
    }

    @When("администраторът преглежда всички поръчки")
    public void viewAllOrders() {
        lastAllOrders = orderService.getAllOrders();
    }

    @When("администраторът променя статуса на поръчка {int} на {string}")
    public void adminUpdateStatus(int orderId, String newStatus) {
        String role = authService.isLoggedIn()
                ? authService.getLoggedInUser().getRole()
                : "guest";
        lastUpdateResult = orderService.updateStatus(orderId, newStatus, role);
    }

    @When("администраторът филтрира поръчките по статус {string}")
    public void filterByStatus(String status) {
        lastFilteredOrders = orderService.getOrdersByStatus(status);
    }

    @When("клиентът се опитва да промени статуса на поръчка {int} на {string}")
    public void clientTriesUpdateStatus(int orderId, String newStatus) {
        String role = authService.isLoggedIn()
                ? authService.getLoggedInUser().getRole()
                : "guest";
        lastUpdateResult = orderService.updateStatus(orderId, newStatus, role);
    }

    @Then("броят на поръчките е {int}")
    public void totalOrderCount(int expected) {
        assertNotNull(lastAllOrders);
        assertEquals(expected, lastAllOrders.size());
    }

    @Then("статусът на поръчка {int} е {string}")
    public void orderStatusIs(int orderId, String expected) {
        Order order = orderService.getOrderById(orderId);
        assertNotNull(order, "Поръчката трябва да съществува");
        assertEquals(expected, order.getStatus());
    }

    @Then("броят на филтрираните поръчки е {int}")
    public void filteredOrderCount(int expected) {
        assertNotNull(lastFilteredOrders);
        assertEquals(expected, lastFilteredOrders.size());
    }

    @Then("промяната е отказана")
    public void updateRejected() {
        assertFalse(lastUpdateResult, "Промяната трябва да е отказана");
    }
}
