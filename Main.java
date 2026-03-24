public class Main {
    public static void main(String[] args) {

        System.out.println();
        System.out.println("SRP TEST");
        System.out.println();
        Pet pet = new Pet("Buddy");
        Owner owner = new Owner("John", pet);

        System.out.println(owner.getOwnerName());
        System.out.println(pet.makeSound());
        System.out.println(pet.eat());

        System.out.println();
        System.out.println("OCP TEST");
        System.out.println();
        Customer student = new Customer("Alice", new StudentDiscount());
        System.out.println("Student final price: " + student.applyDiscount(1000));

        Customer senior = new Customer("Bob", new SeniorDiscount());
        System.out.println("Senior final price: " + senior.applyDiscount(1000));

        System.out.println();
        System.out.println("ISP TEST");
        System.out.println();
        BasicPhone basicPhone = new BasicPhone();
        basicPhone.makeCall("09123456789");
        basicPhone.sendSMS("09123456789", "Hello!");

        SmartPhone smartPhone = new SmartPhone();
        smartPhone.browseWeb("google.com");
        smartPhone.takePicture();

        System.out.println();
        System.out.println("DIP TEST");
        System.out.println();
        Order order1 = new Order(500, new EWallet());
        PaymentProcessor processor = new PaymentProcessor();
        processor.processPayment(order1);

        Order order2 = new Order(1000, new CreditCard());
        processor.processPayment(order2);

        Order order3 = new Order(300, new Cash());
        processor.processPayment(order3);
    }
}