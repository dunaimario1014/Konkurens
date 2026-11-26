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
        boolean enteredShop = false;
        try {
            petShop.enterShop();
            enteredShop = true;

            choosingFinishedLatch.await();

            List<Pet> chosenPets = new ArrayList<>();
            selectedPets.drainTo(chosenPets);

            List<CheckoutRequest> requests = new ArrayList<>();
            for (Pet pet : chosenPets) {
                CheckoutRequest request = new CheckoutRequest(this, pet);
                requests.add(request);
                petShop.goToCheckout(request);
            }

            for (CheckoutRequest request : requests) {
                request.awaitProcessed();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            for (int i = 0; i < numberOfChildren; i++) {
                familyFinished.offer(true);
            }
            if (enteredShop) {
                petShop.leaveShop();
            }
        }
    }
}