public class Pet {
    private String petName;

    public Pet(String petName) {
        this.petName = petName;
    }

    public String makeSound() {
        return "Animal sound";
    }

    public String eat() {
        return "Eating...";
    }
}
