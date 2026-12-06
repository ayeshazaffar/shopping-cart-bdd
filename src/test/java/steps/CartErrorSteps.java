package steps;

import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class CartErrorSteps {

    private final World world;

    // same shared World instance, injected into this class too
    public CartErrorSteps(World world) {
        this.world = world;
    }

    @When("I try to add {int} {string} to the cart")
    public void i_try_to_add_to_the_cart(int quantity, String item) {
        try {
            world.cart.add(item, quantity);
        } catch (RuntimeException e) {
            world.error = e;
        }
    }

    @When("I try to apply the code {string}")
    public void i_try_to_apply_the_code(String code) {
        try {
            world.cart.applyCode(code);
        } catch (RuntimeException e) {
            world.error = e;
        }
    }

    @Then("I should see the error {string}")
    public void i_should_see_the_error(String expectedMessage) {
        assertNotNull(world.error, "Expected an error but none was thrown");
        assertEquals(expectedMessage, world.error.getMessage());
    }
}