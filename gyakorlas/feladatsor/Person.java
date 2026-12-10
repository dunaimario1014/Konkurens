public class Person {
    // TODO: mezők (pl. name, age)
    // TODO: konstruktor(ok)
    // TODO: getter/setter metódusok és toString()
    private String name;
    private int age;

    public Person(String name, int age){
        this.name = name;
        this.age = age;
    }
    public String getName(){
        return name;
    }
    public int getAge(){
        return age;
    }
    public static void main(String[] args) {
        // TODO: példányosítás és metódushívások tesztelése
        Person per = new Person("Rudika", 6);
        System.out.println(per.getName());
        System.out.println(per.getAge());
    }
}