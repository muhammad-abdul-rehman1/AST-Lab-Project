package shop;

import java.math.BigDecimal;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class CartSteps {
    private final World world;
    public CartSteps(World world) { this.world = world; }
    @io.cucumber.java.ParameterType("[0-9]+(?:[.][0-9]{1,2})?") public BigDecimal money(String value) { return new BigDecimal(value); }
        @Given("an empty cart") public void empty() { world.cart = new Cart(); world.error = null; }
        @When("the customer adds {int} {string}") @Given("the customer has added {int} {string}") public void add(int quantity, String item) { world.cart.add(item, quantity); }
    @When("the customer adds these items") public void addTable(DataTable table) { for (Map<String, String> row : table.asMaps()) world.cart.add(row.get("item"), Integer.parseInt(row.get("quantity"))); }
    @When("the customer removes {string}") public void remove(String item) { world.cart.remove(item); }
    @When("the customer applies code {string}") public void apply(String code) { world.cart.applyCode(code); }
    @When("the customer tries to add {int} {string}") public void tryAdd(int quantity, String item) { world.error = assertThrows(IllegalArgumentException.class, () -> world.cart.add(item, quantity)); }
    @When("the customer tries to apply code {string}") public void tryCode(String code) { world.error = assertThrows(IllegalArgumentException.class, () -> world.cart.applyCode(code)); }
    @Then("the error is {string}") public void errorIs(String expected) { assertNotNull(world.error); assertEquals(expected, world.error.getMessage()); }
    @Then("the cart contains {int} {string}") public void contains(int quantity, String item) { assertEquals(quantity, world.cart.quantityOf(item)); }
    @Then("the cart does not contain {string}") public void absent(String item) { assertEquals(0, world.cart.quantityOf(item)); }
    @Then("the subtotal is ${money}") public void subtotal(BigDecimal expected) { assertEquals(0, expected.compareTo(world.cart.subtotal())); }
    @Then("the discounted subtotal is ${money}") public void discount(BigDecimal expected) { assertEquals(0, expected.compareTo(world.cart.discountedSubtotal())); }
    @Then("shipping is ${money}") public void shipping(BigDecimal expected) { assertEquals(0, expected.compareTo(world.cart.shipping())); }
    @Then("the total is ${money}") public void total(BigDecimal expected) { assertEquals(0, expected.compareTo(world.cart.total())); }
    @Then("the code status is {string}") public void codeStatus(String status) { if (status.equals("valid")) { org.junit.jupiter.api.Assertions.assertNull(world.error); } else { assertEquals("invalid", status); assertNotNull(world.error); } }
    @When("the customer attempts code {string}") public void attemptCode(String code) { try { world.cart.applyCode(code); world.error = null; } catch (IllegalArgumentException e) { world.error = e; } }
    @When("the cart has these quantities") public void quantities(DataTable table) { for (Map<String, String> row : table.asMaps()) { int quantity = Integer.parseInt(row.get("quantity")); if (quantity != 0) world.cart.add(row.get("item"), quantity); } }
    }