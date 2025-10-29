import java.util.Scanner;

public class Problem20000 {
    void problem25304() {
        Scanner sc = new Scanner(System.in);
        int total = sc.nextInt();

        for(int i= sc.nextInt(); i>0; i--){
            total -= sc.nextInt() * sc.nextInt();
        }
        System.out.println(total ==0 ? "Yes" : "No");
    }

    void problem25314(){
        Scanner sc = new Scanner(System.in);
        for(int i = sc.nextInt()/4; i>0; i--){
            System.out.print("long ");
        }
        System.out.print("int");
    }

    void problem27866() {
        Scanner sc = new Scanner(System.in);
        System.out.println(sc.next().charAt(sc.nextInt() - 1));
    }

}
