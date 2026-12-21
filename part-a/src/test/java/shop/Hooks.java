package shop;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

public class Hooks {
    private final World world;
    public Hooks(World world) { this.world = world; }
    @Before
    public void setUp() { world.cart = new Cart(); world.error = null; }
    @AfterStep
    public void afterStep(Scenario scenario) { if (scenario.isFailed()) scenario.attach("Failed: " + scenario.getName(), "text/plain", "failure"); }
    @After
    public void tearDown() { world.cart = null; world.error = null; }
}