package petshop;

import petshop.customer.Parent;
import petshop.pet.Pet;
import java.util.concurrent.CountDownLatch;

public class CheckoutRequest {
    private Parent parent;
    private Pet pet;
    private CountDownLatch processed;

    public CheckoutRequest(Parent parent, Pet pet) {
        this.parent = parent;
        this.pet = pet;
        this.processed = new CountDownLatch(1);
    }

    public Parent getParent() {
        return parent;
    }

    public Pet getPet() {
        return pet;
    }

    public void awaitProcessed() throws InterruptedException {
        processed.await();
    }

    public void markProcessed() {
        processed.countDown();
    }

    @Override
    public String toString() {
        return "Vásárló: " + parent.getName() + " | Állat: " + pet;
    }
}