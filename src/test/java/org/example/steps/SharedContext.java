package org.example.steps;

import org.example.service.AuthService;
import org.example.service.OrderService;

/**
 * Singleton context shared across all step definition classes within a scenario.
 * Cucumber creates a new instance of each step class per scenario,
 * so we use static state here and reset it via the Background step.
 */
public class SharedContext {

    private static final AuthService  authService  = new AuthService();
    private static final OrderService orderService = new OrderService();

    public static AuthService  getAuthService()  { return authService; }
    public static OrderService getOrderService() { return orderService; }

    public static void reset() {
        authService.reset();
        orderService.reset();
    }
}
