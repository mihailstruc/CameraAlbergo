import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        CameraAlbergo c1 = new CameraAlbergo(17, 40.0, 75.0, 110.0);
        System.out.println(c1.display());

        double risultato1 = c1.calcCosto(2, 'S');
        double risultato2 = c1.calcCosto(5, 'D');
        double risultato3 = c1.calcCosto(10, 'T');
        double risultato4 = c1.calcCosto(12, 'S');
        double risultato5 = c1.calcCosto(0, 'D');
        double risultato6 = c1.calcCosto(4, 'A');

        System.out.println("Test 1(2 , S)); " + risultato1);
        System.out.println("Test 2(5 , D)); " + risultato2);
        System.out.println("Test 3(10 , T)); " + risultato3);
        System.out.println("Test 4(12 , S)); " + risultato4);

        if (risultato5 == -0.1){
            System.out.println("Test 5 (0 &&, D): Dati non validi");
        }  else {
            System.out.println("Test 5: " + risultato5);
        }

        if (risultato6 == -0.1){
            System.out.println("Test 6 (4 &&. A); Dati non validi");
        } else  {
            System.out.println("Test 5:" + risultato6);
        }
    }
}