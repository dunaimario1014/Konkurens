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
            Pet selectedPet = null;
            while (selectedPet == null) {
                Thread.sleep(ThreadLocalRandom.current().nextInt(1000, 3001));
                selectedPet = petShop.getRandomPet();
            }
            parent.addSelectedPet(selectedPet);
            parent.notifyChildFinished();
            parent.awaitFamilyFinished();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            parent.notifyChildFinished();
        } finally {
            petShop.leaveShop();
        }
    }
}