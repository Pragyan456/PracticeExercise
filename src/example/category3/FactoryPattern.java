package example.category3;

public class FactoryPattern {
    /*
    Please create a simple factory (using factory design pattern) of fruits.
    A factory should create 3 fruits: apple, strawberry and orange.
    After creation of any fruit we should have log message like that - "APPLE/STRAWBERRY/ORANGE was created".
    Each fruit should have a simple method to present himself like that - "Hello, I am APPLE/STRAWBERRY/ORANGE".

    So the finally we should have following messages (order of fruits is not important):

            "APPLE was created"
            "STRAWBERRY was created"
            "ORANGE was created"

            "Hello, I am APPLE"
            "Hello, I am STRAWBERRY"
            "Hello, I am ORANGE"
     */


    static class FruitFactory {
        Fruit createFruit(String fruitName) {
            if (fruitName.equals("apple")) {
                System.out.println("APPLE was created");
                return new Apple();
            } else if (fruitName.equals("strawberry")) {
                System.out.println("STRAWBERRY was created");
                return new Strawberry();
            } else if (fruitName.equals("orange")) {
                System.out.println("ORANGE was created");
                return new Orange();
            } else {
                throw new IllegalArgumentException("Unknown fruit name: " + fruitName);
            }
        }
    }

    static class Strawberry implements Fruit {
        @Override
        public void present() {
            System.out.println("Hello, I am STRAWBERRY");
        }
    }

    static class Orange implements Fruit {
        @Override
        public void present() {
            System.out.println("Hello, I am ORANGE");
        }
    }


    public static void main(String[] args) {
        FruitFactory fruitFactory = new FruitFactory();
        Fruit apple = fruitFactory.createFruit("apple");
        Fruit strawberry = fruitFactory.createFruit("strawberry");
        Fruit orange = fruitFactory.createFruit("orange");
        apple.present();
        strawberry.present();
        orange.present();
    }

    interface Fruit {
        void present();
    }

    static class Apple implements Fruit {
        @Override
        public void present() {
            System.out.println("Hello, I am APPLE");
        }
    }
}
