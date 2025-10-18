public class Proxy {
    public static void main(String[] args) {
        new RentalProxy(16, true).rentCar("Toyota");
        new RentalProxy(19, false).rentCar("Toyota");
        new RentalProxy(19, true).rentCar("Audi");
        new RentalProxy(28, true).rentCar("Audi");
        new RentalProxy(18, true).rentCar("Toyota");
    }
}

interface CarRental {
    void rentCar(String model);
}

class RealCarRental implements CarRental {
    public void rentCar(String model) {
        System.out.println("Был арендован " + model);
    }
}

class RentalProxy implements CarRental {
    private RealCarRental realRental;
    private int driverAge;
    private boolean hasLicense;

    public RentalProxy(int driverAge, boolean hasLicense) {
        this.driverAge = driverAge;
        this.hasLicense = hasLicense;
    }

    public void rentCar(String model) {
        if (driverAge < 18) {
            System.out.println("Возраст меньше 18 лет");
            return;
        }
        if (!hasLicense) {
            System.out.println("Нет прав");
            return;
        }

        if (driverAge < 28 && model.equals("Audi")) {
            System.out.println("Ауди только с 28 лет");
            return;
        }

        getRealRent().rentCar(model);
    }

    private RealCarRental getRealRent() {
        if (realRental == null) {
            realRental = new RealCarRental();
        }
        return realRental;
    }

}
