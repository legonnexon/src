public class PetMachine {

    private boolean clean = true;

    private int water = 30;

    private int shampoo = 10;

    private Pet pet;

    public void takeShower() {
        if (this.pet == null) {
            System.out.println("Sem Pet no momento.");
            return;
        }
        
        this.water -= 10;
        this.shampoo -= 2;
        this.clean = false;

        pet.setClean(true);
        System.out.printf("O Pet %s esta limpo!", pet.getName());
    }

    public void addWater() {
        if (water == 30) {
            System.out.println("Capacidade maxima de agua atingida.");
            return;
        }

        water += 2;
    }

    
    public void addShampoo() {
        if (shampoo == 10) {
            System.out.println("Capacidade maxima de shampoo atingida.");
            return;
        }

        shampoo += 2;
    }

    public int getWater() {
        return water;
    }

    public int getShampoo() {
        return shampoo;
    }

    public boolean hasPet() {
        return pet != null;
    }

    public void setPet(Pet pet) {
        if (!this.clean) {
            System.out.println("Maquina suja! Limpe antes de adicionar um pet.");
            return;
        }
        if (hasPet()) {
            System.out.printf("O pet %s no momento.\n", this.pet.getName());
            return;
        }

        this.pet = pet;
    }

    public void removePet() {
        this.clean = this.pet.isClean();

        System.out.printf("O pet %s esta limpo!", this.pet.getName());
        this.pet = null;
    }

    public void wash() {
        this.water -= 3;
        this.shampoo -= 2;
        this.clean = true;
    }
}

