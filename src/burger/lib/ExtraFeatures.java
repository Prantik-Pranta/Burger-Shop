
package burger.lib;
// ExtraFeatures Interface
public interface ExtraFeatures {
    void addExtraToppings(String toppings);
    void includeDrink(boolean withDrink);
}

/*

+----------------+     +-------------------+     +----------------------+
|  BurgerShop    |     |   BurgerManager  |     |    BurgerOrder      |
+----------------+     +-------------------+     +----------------------+
| -scanner       |     | -orders          |     | -orderId            |
| -burgerManager |     | +addOrder()      |     | -orderDate          |
| +main()        |     | +removeOrder()   |     | -burger            |
| +displayMenu() |     | +modifyOrder()   |     | +getOrderDetails() |
+----------------+     | +validateInput() |     +----------------------+
         |            +-------------------+              |
         |                    |                         |
         |                    |                         |
    +----v----+        +-----v-----+            +------v-------+
    | Burger  |        | Exception |            | DeluxeBurger |
    +---------+        +-----------+            +-------------+

*/