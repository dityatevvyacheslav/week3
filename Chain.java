public class Chain {
    public static void main(String[] args) {
        PasswordCheck checker = new LenghtCheck();
        checker.setNext(new DigitCheck()).setNext(new UpperCaseCheck());

        String[] passwords = {"short", "longpass", "longpass123", "Longpass123" };

        for (String password : passwords) {
            System.out.println("\nПроверка пароля " + password);
            if (checker.check(password)) {
                System.out.println("Пароль прошел проверку");
            } else {
                System.out.println("Пароль не прошел проверку");
            }

        }

    }
}

abstract class PasswordCheck {
    protected PasswordCheck next;

    public PasswordCheck setNext(PasswordCheck next) {
        this.next = next;
        return next;
    }

    public boolean check(String password) {
        if (next != null) {
            return validate(password) && next.check(password);
        }

        return validate(password);
    }

    abstract public boolean validate(String password);
}

class LenghtCheck extends PasswordCheck {
    public boolean validate(String password) {
        if (password.length() >= 8) {
            return true;
        }
        System.out.println("Пароль меньше 8 символов");
        return false;
    }
}

class DigitCheck extends PasswordCheck {
    public boolean validate(String password) {
        if (password.matches(".*\\d.*")) {
            return true;
        }
        System.out.println("Пароль должен содержать цифры");
        return false;
    }
}

class UpperCaseCheck extends PasswordCheck {
    public boolean validate(String password) {
        if (password.matches(".*[A-Z].*")) {
            return true;
        }
        System.out.println("Пароль должен содержать заглавные буквы");
        return false;
    }
}