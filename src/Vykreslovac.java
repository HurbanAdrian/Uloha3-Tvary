import java.util.Scanner;
public class Vykreslovac {

    public void nacitajSubor(String nazovSuboru) {
        Scanner scanner = new Scanner(nazovSuboru);
        while (scanner.hasNextLine()) {
            String nazov = scanner.next();
        }
    }

    public void vytvorTvar(String nazovTvaru) {
        nazovTvaru = nazovTvaru.toLowerCase();

        switch (nazovTvaru) {
            case "kruh":
                System.out.println("Tvar je kruh");
                Kruh kruh = new Kruh();
                break;
            case "obdlznik":
                System.out.println("Tvar je obdlznik");
                break;
            case "trojuohnik":
                System.out.println("Tvar je trojuhelnik");
                break;
            default:
                System.out.println("Tvar neexistuje");
        }
    }
}
