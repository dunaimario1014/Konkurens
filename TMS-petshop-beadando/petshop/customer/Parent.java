package petshop.customer;

import petshop.PetShop;
import petshop.pet.Pet;
import petshop.CheckoutRequest;
import java.util.concurrent.CountDownLatch;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

public class Parent extends Customer {
    private int numberOfChildren;
    private BlockingQueue<Pet> selectedPets;
    private BlockingQueue<Boolean> familyFinished;
    private CountDownLatch choosingFinishedLatch;

    public Parent(String name, PetShop petShop, int numberOfChildren) {
        super(name, petShop);
        this.numberOfChildren = numberOfChildren;
        this.selectedPets = new LinkedBlockingQueue<>();
        this.familyFinished = new LinkedBlockingQueue<>();
        this.choosingFinishedLatch = new CountDownLatch(numberOfChildren);
    }

    public void notifyChildFinished() {
        choosingFinishedLatch.countDown();
    }

    public void addSelectedPet(Pet pet) throws InterruptedException {
        selectedPets.put(pet);
    }

    public void awaitFamilyFinished() throws InterruptedException {
        familyFinished.take();
    }

    @Override
    public void run() {
        try {
            // 1. lépjünk be a boltba (paramétert ellenőrizd a PetShop-ban!)
            petShop.enterShop();

            // 2-3. várjuk meg az összes gyerek választását és gyűjtsük össze az állatokat
            choosingFinishedLatch.await();

            List<Pet> chosenPets = new ArrayList<>();
            selectedPets.drainTo(chosenPets);

            // 4. küldjük el a fizetési kérelmeket (metódusnevet ellenőrizd a PetShop-ban!)
            for (Pet pet : chosenPets) {
                petShop.goToCheckout(new CheckoutRequest(this, pet));
            }

            // 5. jelezzük minden gyereknek, hogy indulhatnak haza
            for (int i = 0; i < numberOfChildren; i++) {
                familyFinished.put(true);
            }

            // 6. hagyjuk el a boltot
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally{
            petShop.leaveShop();
        }
    }
}