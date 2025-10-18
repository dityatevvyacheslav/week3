public class Strategy {
    public static void main(String[] args) {
        Calculator calculator = new Calculator();

        calculator.setOperation(new Plus());
        System.out.println("2 + 2 = " + calculator.calc(2, 2));

        calculator.setOperation(new Minus());
        System.out.println("2 - 2 = " + calculator.calc(2, 2));
    }
}


interface Operation {
    int calc(int a, int b);
}

class Plus implements Operation {
    public int calc(int a, int b) {
        return a + b;
    }
}

class Minus implements Operation {
    public int calc(int a, int b) {
        return a - b;
    }
}

class Calculator {
    private Operation operation;

    public void setOperation(Operation operation) {
        this.operation = operation;
    }

    public int calc(int a, int b) {
        return operation.calc(a, b);
    }
}


