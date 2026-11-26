package petshop;

import petshop.pet.Pet;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;

public class PetShop {
    private AtomicInteger currentVisitors;
    private int revenue;
    private ConcurrentLinkedQueue<Pet> pets;
    private BlockingQueue<CheckoutRequest> checkoutQueue;

    public PetShop() {
        this.currentVisitors = new AtomicInteger(0);
        this.revenue = 0;
        this.pets = new ConcurrentLinkedQueue<>();
        this.checkoutQueue = new LinkedBlockingQueue<>();
    }

    public synchronized void addPet(Pet pet) {
        pets.add(pet);
    }

    public synchronized Pet getRandomPet() {
        while (!pets.isEmpty()) {
            Pet[] availablePets = pets.toArray(new Pet[0]);
            Pet pet = availablePets[ThreadLocalRandom.current().nextInt(availablePets.length)];
            if (pets.remove(pet) && pet.select()) {
                return pet;
            }
        }
        return null;
    }

    public void enterShop() {
        currentVisitors.incrementAndGet();
    }

    public void leaveShop() {
        currentVisitors.decrementAndGet();
    }

    public int getCurrentVisitors() {
        return currentVisitors.get();
    }

    public void goToCheckout(CheckoutRequest request)
            throws InterruptedException {
        checkoutQueue.put(request);
    }

    public CheckoutRequest getNextCheckout()
            throws InterruptedException {
        return checkoutQueue.take();
    }

    public synchronized void processCheckout(CheckoutRequest request) {
        Pet pet = request.getPet();
        int price = pet.getPrice();
        revenue += price;
        System.out.println("Fizetés feldolgozva: " + request + " | Ár: " + price);
        request.markProcessed();
    }

    public synchronized int getRevenue() {
        return revenue;
    }
}