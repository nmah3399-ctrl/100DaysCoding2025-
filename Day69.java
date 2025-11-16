import java.util.Scanner;

public class Day69 {

    public static void main(String[] args) {
      Scanner n = new Scanner(System.in);
        System.out.print("masukkan panjang: ");
        int p = n.nextInt();
        System.out.print("masukkan lebar: ");
        int l = n.nextInt();
       
        for(int i = 1; i <= p; i++){
            for(int j = 1; j <= l; j++){
                    System.out.print("|_|");
            }
            System.out.println("");
        }
    }
}
