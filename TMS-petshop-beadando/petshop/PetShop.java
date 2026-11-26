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
        // TODO: adjuk hozzá az állatot a pets sorhoz
        pets.add(pet);
    }

    public synchronized Pet getRandomPet() {
        // TODO: adjunk vissza egy véletlenszerű állatot, vagy null-t, ha nincs elérhető állat
        Pet[] arr = pets.toArray(new Pet[0]);
        if (arr.length == 0) return null;
        Pet pet = arr[ThreadLocalRandom.current().nextInt(arr.length)];
        pets.remove(pet);
        return pet;
    }

    public void enterShop() {
        // TODO: növeljük a látogatók számát
        currentVisitors.incrementAndGet();
    }

    public void leaveShop() {
        // TODO: csökkentsük a látogatók számát
        currentVisitors.decrementAndGet();
    }

    public int getCurrentVisitors() {
        // TODO: adjuk vissza az aktuális látogatók számát
        return currentVisitors.get();
    }

    public void goToCheckout(CheckoutRequest request)
            throws InterruptedException {
        // TODO: adjuk hozzá a fizetési kérelmet a blokkoló sorhoz
        checkoutQueue.put(request);
    }

    public CheckoutRequest getNextCheckout()
            throws InterruptedException {
        // TODO: kérjük le a következő fizetési kérelmet
        return checkoutQueue.take();
    }

    public synchronized void processCheckout(CheckoutRequest request) {
        // TODO: 1. határozzuk meg az állat árát
        Pet pet = request.getPet();
        int price = pet.getPrice();
        // TODO: 2. frissítsük a bevételt
        revenue += price;
        // TODO: 3. írjuk ki a tranzakció adatait
        System.out.println("Fizetés feldolgozva: " + request + " | Ár: " + price);
    }

    public synchronized int getRevenue() {
        return revenue;
    }
}