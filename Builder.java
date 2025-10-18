public class Builder {
    public static void main(String[] args) {

        Car car1 = new Car.Builder()
                .setBrand("bmw")
                .setColor("red")
                .setYear(2023)
                .build();

        Car car2 = new Car.Builder()
                .setBrand("honda")
                .setColor("black")
                .build();

        Car car3 = new Car.Builder()
                .setBrand("audi")
                .build();

        System.out.println("Машина 1: " + car1);
        System.out.println("Машина 2: " + car2);
        System.out.println("Машина 3: " + car3);
    }
}


class Car {
    private String brand;
    private String color;
    private int year;

    private Car(Builder builder) {
        this.brand = builder.brand;
        this.color = builder.color;
        this.year = builder.year;
    }

    public static class Builder {
        private String brand;
        private String color = "white";
        private int year = 2024;

        public Builder setBrand(String brand) {
            this.brand = brand;
            return this;
        }

        public Builder setColor(String color) {
            this.color = color;
            return this;
        }

        public Builder setYear(int year) {
            this.year = year;
            return this;
        }

        public Car build() {
            return new Car(this);
        }
    }

    public String toString() {
        return brand + " " + color + " " + year + " года";
    }
}