package petshop.customer;

import petshop.pet.Pet;
import java.util.concurrent.ThreadLocalRandom;
public class Child extends Customer {
    private Parent parent;

    public Child(String name, Parent parent) {
        super(name, parent.getPetShop());
        this.parent = parent;
    }

    @Override
    public void run() {
        petShop.enterShop();
        try {
            Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 3001));

            Pet selectedPet = petShop.getRandomPet();
            if (selectedPet != null) {
                parent.addSelectedPet(selectedPet);
            }
            // ha a gyerek külön jelzi a választás végét a szülőnek, az is itt marad

            parent.awaitFamilyFinished();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            petShop.leaveShop();
        }
    }
}