package inventory;

import org.junit.platform.suite.api.SelectClasses;
import org.junit.platform.suite.api.Suite;

@Suite
@SelectClasses({
        InventoryServiceTDDTest.class,
        InventoryParameterizedTest.class
})
public class InventoryTestSuite {
}