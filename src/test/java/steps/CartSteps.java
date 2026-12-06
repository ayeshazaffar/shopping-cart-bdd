package steps;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.cucumber.datatable.DataTable;
import shop.Cart;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class CartSteps {

    private final World world;

    // picocontainer injects the shared World here
    public CartSteps(World world) {
        this.world = world;
    }

    @Before
    public void setUp() {
        world.cart = new Cart();
        world.error = null;
    }

    @After
    public void tearDown() {
        // a fresh World is created for each scenario, so nothing to clean
    }

    @AfterStep
    public void afterEachStep(Scenario scenario) {
        if (scenario.isFailed()) {
            scenario.log("A step failed in scenario: " + scenario.getName());
        }
    }

    @ParameterType("\\$(\\d+(?:\\.\\d+)?)")
    public double money(String amount) {
        return Double.parseDouble(amount);
    }

    @Given("an empty cart")
    public void an_empty_cart() {
        world.cart = new Cart();
        world.error = null;
    }

    @When("I add {int} {string} to the cart")
    public void i_add_to_the_cart(int quantity, String item) {
        world.cart.add(item, quantity);
    }

    @When("the customer adds these items")
    public void the_customer_adds_these_items(DataTable table) {
        List<Map<String, String>> rows = table.asMaps();
        for (Map<String, String> row : rows) {
            world.cart.add(row.get("item"), Integer.parseInt(row.get("quantity")));
        }
    }

    @When("I remove {string} from the cart")
    public void i_remove_from_the_cart(String item) {
        world.cart.remove(item);
    }

    @When("I apply the code {string}")
    public void i_apply_the_code(String code) {
        world.cart.applyCode(code);
    }

    @Then("the cart should contain {int} {string}")
    public void the_cart_should_contain(int quantity, String item) {
        assertEquals(quantity, world.cart.quantityOf(item));
    }

    @Then("the cart should not contain {string}")
    public void the_cart_should_not_contain(String item) {
        assertEquals(0, world.cart.quantityOf(item));
    }

    @Then("the cart should be empty")
    public void the_cart_should_be_empty() {
        assertTrue(world.cart.isEmpty());
    }

    @Then("the subtotal should be {money}")
    public void the_subtotal_should_be(double expected) {
        assertEquals(expected, world.cart.subtotal(), 0.001);
    }

    @Then("the shipping should be {money}")
    public void the_shipping_should_be(double expected) {
        assertEquals(expected, world.cart.shipping(), 0.001);
    }

    @Then("the total should be {money}")
    public void the_total_should_be(double expected) {
        assertEquals(expected, world.cart.total(), 0.001);
    }
}