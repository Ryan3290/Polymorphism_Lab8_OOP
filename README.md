1. The reference type is Product because the variable p is declared as Product

2. It fails because p is declared as type Product

3. This happens because of polymorphism each product class can override calculatePrice() with its own implementation

4. @Override tells Java that we intend to override a method inherited from a parent class

5. ProductService did not need to change because it works with the parent Product class

