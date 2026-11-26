import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import petshop.customer.*;
import petshop.*;
import petshop.pet.*;
public class Main {
    public static void main(String[] args) {
        // TODO: 1. hozzuk létre a PetShop példányt
        PetShop shop = new PetShop();

        // TODO: 2. hozzuk létre az állatokat és adjuk hozzá őket a bolthoz (legalább annyi állat legyen, mint gyerek)
        List<Pet> pets = new ArrayList<>();
        pets.add(new ChineseHamster("Beton.Hofi", 1, State.FINE));
        pets.add(new CornSnake("Gúrbi",1, State.PLAYFUL));
        pets.add(new GuineaPig("Vzs",1, State.FINE));
        pets.add(new SenegalParrot("Melcsi", 1, State.SLEEPY));
        pets.add(new TurkishAngora("Tbany", 1, State.FINE));

        for (Pet pet : pets) {
            shop.addPet(pet);
        }


        // TODO: 3. hozzuk létre a pénztárost, a szülőket és a gyerekeiket (mindent az indítás előtt)
        Cashier cashier = new Cashier(shop);

        List<Parent> parents = new ArrayList<>();
        List<Child> children = new ArrayList<>();
        
        Parent parent1 = new Parent("Anna", shop, 2);
        Child child1 = new Child("Bence", parent1);
        Child child2 = new Child("Dóra", parent1);

        Parent parent2 = new Parent("Gábor", shop, 1);
        Child child3 = new Child("Eszter", parent2);

        parents.add(parent1);
        parents.add(parent2);
        children.add(child1);
        children.add(child2);
        children.add(child3);
        
        // TODO: 4. hozzuk létre az ExecutorService-t (legyen elegendő szál az ÖSSZES feladathoz, különben a szimuláció holtpontra juthat)
        int totalTasks = pets.size() + 1 + parents.size() + children.size();
        ExecutorService executor = Executors.newFixedThreadPool(totalTasks);

        // TODO: 5. indítsuk el az állatokat, a pénztárost, a szülőket és a gyerekeket
        for (Pet pet : pets) {
            executor.submit(pet);
        }
        executor.submit(cashier);

        List<Future<?>> customerFutures = new ArrayList<>();
        for (Parent parent : parents) {
            customerFutures.add(executor.submit(parent));
        }
        for (Child child : children) {
            customerFutures.add(executor.submit(child));
        }

        // TODO: 6. várjuk meg az összes vásárlói feladat (szülők és gyerekek) befejezését
        for (Future<?> future : customerFutures) {
            try {
                future.get();
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            } catch (ExecutionException e) {
                System.err.println("Hiba egy vásárlói szálban: " + e.getCause());
            }
        }
        // TODO: 7. shutdownNow()
        executor.shutdownNow();
        // TODO: 8. awaitTermination()
        try {
            if (!executor.awaitTermination(5, TimeUnit.SECONDS)) {
                System.err.println("Nem sikerült minden feladatot időben leállítani.");
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        // TODO: 9. írjuk ki a napi bevételt
        System.out.println("Napi bevétel: " + shop.getRevenue());
    }
}