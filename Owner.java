public class Owner {
    private String ownerName;
    private Pet pet;

    public Owner(String ownerName, Pet pet) {
        this.ownerName = ownerName;
        this.pet = pet;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public Pet getPet() {
        return pet;
    }
}