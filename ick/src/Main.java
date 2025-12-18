import java.util.Scanner;
import java.util.Objects;


class MyException extends Exception {
    public MyException(String message){
        super(message);
    }
}


class WhoCanItBe {
    String yourName;

    public WhoCanItBe(String yourName) {
        this.yourName = yourName;
    }

    public void canIGo() throws MyException {
        if (Objects.equals(yourName, "Марсэль")) {
            throw new MyException("Это Марсэль крутяк !");
        } else if (yourName == null || yourName.trim().isEmpty()) {
            throw new MyException("Имя не может быть пустым!");
        } else {
            System.out.println("Входи, " + yourName);
        }
    }
}


public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Как тебя зовут? ");
            String name = sc.nextLine().trim();

            WhoCanItBe person = new WhoCanItBe(name);
            person.canIGo();

        } catch (MyException e) {
            System.out.println("Ошибка: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Неожиданная ошибка: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}