package org.example.steps;

import io.cucumber.java.en.*;
import io.cucumber.datatable.DataTable;
import org.example.model.Order;
import org.example.model.OrderItem;
import org.example.service.OrderService;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

public class PlaceOrderSteps {

    private final OrderService orderService = SharedContext.getOrderService();

    private Order lastOrder;

    @When("клиентът прави поръчка с адрес {string}, плащане {string} и продукти:")
    public void placeOrder(String address, String payment, DataTable table) {
        List<OrderItem> items = new ArrayList<>();
        List<Map<String, String>> rows = table.asMaps();

        for (Map<String, String> row : rows) {
            String name     = row.get("продукт");
            int    qty      = Integer.parseInt(row.get("количество"));
            double price    = Double.parseDouble(row.get("цена"));
            items.add(new OrderItem(name, qty, price));
        }

        String email = SharedContext.getAuthService().isLoggedIn()
                ? SharedContext.getAuthService().getLoggedInUser().getEmail()
                : "anonymous";

        lastOrder = orderService.placeOrder(email, address, payment, items);
    }

    @Then("поръчката е записана успешно")
    public void orderPlaced() {
        assertNotNull(lastOrder, "Поръчката трябва да е записана");
    }

    @Then("поръчката е отхвърлена")
    public void orderRejected() {
        assertNull(lastOrder, "Поръчката трябва да е отхвърлена");
    }

    @Then("статусът на поръчката е {string}")
    public void orderStatus(String expected) {
        assertNotNull(lastOrder);
        assertEquals(expected, lastOrder.getStatus());
    }

    @Then("общата сума на поръчката е {double}")
    public void orderTotal(double expected) {
        assertNotNull(lastOrder);
        assertEquals(expected, lastOrder.getTotalAmount(), 0.001);
    }

    @Then("поръчката има валиден идентификатор")
    public void orderHasId() {
        assertNotNull(lastOrder);
        assertTrue(lastOrder.getId() > 0, "Идентификаторът трябва да е по-голям от 0");
    }
}
