import java.util.Scanner;

public class Problem20000 {

    void problem25206() {
        Scanner sc = new Scanner(System.in);

        double totalCredit = 0.0;
        double totalScore = 0.0;

        for (int i = 0; i < 20; i++) {
            String[] line = sc.nextLine().split(" ");
            double credit = Double.parseDouble(line[1]);
            String grade = line[2];

            if (grade.equals("P")) continue;

            double score = switch (grade) {
                case "A+" -> 4.5;
                case "A0" -> 4.0;
                case "B+" -> 3.5;
                case "B0" -> 3.0;
                case "C+" -> 2.5;
                case "C0" -> 2.0;
                case "D+" -> 1.5;
                case "D0" -> 1.0;
                case "F"  -> 0.0;
                default   -> 0.0;
            };

            totalScore += score * credit;
            totalCredit += credit;
        }

        System.out.println(totalScore / totalCredit);
    }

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
