public class Main {
    public static void main(String[] args) {
        System.out.println("Animals and Bowl");

        Dog anfisa = new Dog("Anfisa");
        Dog zhuk = new Dog("Zhuk");
        Cat semen = new Cat("Semen");
        Cat baton = new Cat("Baton");
        Cat zhorik = new Cat("Zhorik");

        anfisa.run(150);
        zhuk.run(600);
        anfisa.swim(8);
        zhuk.swim(20);

        semen.run(180);
        baton.run(250);
        zhorik.swim(5);

        System.out.println("Total animals: " + Animal.getCount());
        System.out.println("Total dogs: " + Dog.getCount());
        System.out.println("Total cats: " + Cat.getCount());
        System.out.println();

        Bowl bowl = new Bowl(25);
        Cat[] cats = { semen, baton, zhorik };
        int appetite = 10;

        for (Cat cat : cats) {
            cat.eat(bowl, appetite);
        }

        System.out.println("Food left in bowl: " + bowl.getFood());
        for (Cat cat : cats) {
            cat.printSatiety();
        }

        System.out.println();
        bowl.addFood(15);
        zhorik.eat(bowl, appetite);
        zhorik.printSatiety();
        System.out.println("Food left in bowl: " + bowl.getFood());
    }
}

class Animal {
    private static int count = 0;

    private final String name;
    private final int runLimit;
    private final int swimLimit;

    public Animal(String name, int runLimit, int swimLimit) {
        this.name = name;
        this.runLimit = runLimit;
        this.swimLimit = swimLimit;
        count++;
    }

    public String getName() {
        return name;
    }

    public static int getCount() {
        return count;
    }

    public void run(int distance) {
        if (distance < 0) {
            System.out.println(name + ": distance cannot be negative.");
        } else if (distance <= runLimit) {
            System.out.println(name + " ran " + distance + " m.");
        } else {
            System.out.println(name + " cannot run " + distance + " m (limit: " + runLimit + " m).");
        }
    }

    public void swim(int distance) {
        if (swimLimit == 0) {
            System.out.println(name + " cannot swim.");
        } else if (distance < 0) {
            System.out.println(name + ": distance cannot be negative.");
        } else if (distance <= swimLimit) {
            System.out.println(name + " swam " + distance + " m.");
        } else {
            System.out.println(name + " cannot swim " + distance + " m (limit: " + swimLimit + " m).");
        }
    }
}

class Dog extends Animal {
    private static int count = 0;

    public Dog(String name) {
        super(name, 500, 10);
        count++;
    }

    public static int getCount() {
        return count;
    }
}

class Cat extends Animal {
    private static int count = 0;
    private boolean full = false;

    public Cat(String name) {
        super(name, 200, 0);
        count++;
    }

    public static int getCount() {
        return count;
    }

    public boolean isFull() {
        return full;
    }

    public void eat(Bowl bowl, int amount) {
        if (amount <= 0) {
            System.out.println(getName() + " needs a positive amount of food.");
            return;
        }
        if (bowl.takeFood(amount)) {
            full = true;
            System.out.println(getName() + " ate " + amount + " food and is now full.");
        } else {
            System.out.println(getName() + " did not touch the bowl (not enough food for " + amount + ").");
        }
    }

    public void printSatiety() {
        System.out.println(getName() + " is full: " + full);
    }
}

class Bowl {
    private int food;

    public Bowl(int food) {
        this.food = Math.max(0, food);
    }

    public int getFood() {
        return food;
    }

    public boolean takeFood(int amount) {
        if (amount > 0 && food >= amount) {
            food -= amount;
            return true;
        }
        return false;
    }

    public void addFood(int amount) {
        if (amount > 0) {
            food += amount;
            System.out.println("Added " + amount + " food. Total in bowl: " + food);
        }
    }
}