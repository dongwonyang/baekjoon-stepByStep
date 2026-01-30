import java.io.*;
import java.util.Arrays;
import java.util.Scanner;

public class Problem10000 {
    void problem10430() {
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        System.out.println((a + b) % c);
        System.out.println(((a % c) + (b % c)) % c);
        System.out.println((a * b) % c);
        System.out.println(((a % c) * (b % c)) % c);

        scanner.close();
    }

    void problem10807() {
        Scanner sc = new Scanner(System.in);

        int[] list = new int[sc.nextInt()];

        for (int i = 0; i < list.length; i++) {
            list[i] = sc.nextInt();
        }

        int v = sc.nextInt();
        int count = 0;

        for (int num : list) {
            if (num == v) {
                count++;
            }
        }

        System.out.println(count);
    }

    void problem10811() {
        Scanner sc = new Scanner(System.in);

        int[] list = new int[sc.nextInt()];
        for (int i = 0; i < list.length; i++) {
            list[i] = i + 1;
        }

        for (int i = 0, num = sc.nextInt(); i < num; i++) {
            int a = sc.nextInt() - 1;
            int b = sc.nextInt() - 1;

            while (a < b) {
                int temp = list[a];
                list[a] = list[b];
                list[b] = temp;
                a++;
                b--;
            }
        }

        for (int i = 0; i < list.length; i++) {
            System.out.print(list[i] + " ");
        }
    }

    void problem10818() {
        Scanner sc = new Scanner(System.in);
        int[] list = new int[sc.nextInt()];
        for (int i = 0; i < list.length; i++) {
            list[i] = sc.nextInt();
        }
        int min = Arrays.stream(list).min().getAsInt();
        int max = Arrays.stream(list).max().getAsInt();

        System.out.println(min + " " + max);
    }

    void problem10809() {
        Scanner sc = new Scanner(System.in);

        String str = sc.next();
        for (char c = 'a'; c <= 'z'; c++) {
            System.out.printf(str.indexOf(c) + " ");
        }
    }

    void problem10810() {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();

        int[] list = new int[n];

        for (int x = 0; x < m; x++) {
            int i = sc.nextInt();
            int j = sc.nextInt();
            int k = sc.nextInt();

            for (int idx = i; idx <= j; idx++) {
                list[idx - 1] = k;
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.print(list[i] + " ");
        }
    }

    void problem10813() {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int m = sc.nextInt();
        int[] list = new int[n];

        for (int i = 0; i < n; i++) {
            list[i] = i + 1;
        }

        for (int i = 0; i < m; i++) {
            int first = sc.nextInt() - 1;
            int second = sc.nextInt() - 1;

            int temp = 0;

            temp = list[first];
            list[first] = list[second];
            list[second] = temp;
        }

        for (int i : list)
            System.out.print(i + " ");
    }

    void problem10869() {
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        System.out.println(a + b);
        System.out.println(a - b);
        System.out.println(a * b);
        System.out.println(a / b);
        System.out.println(a % b);

        scanner.close();
    }

    void problem10871() {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt(), x = sc.nextInt();
        int[] list = new int[a];

        for (int i = 0; i < a; i++) {
            list[i] = sc.nextInt();
        }

        for (int i : list) {
            if (i < x) System.out.print(i + " ");
        }
    }

    void problem10926() {
        Scanner scanner = new Scanner(System.in);

        String id = scanner.nextLine();

        System.out.println(id + "??!");

        scanner.close();
    }

    void problem10950() {
        Scanner sc = new Scanner(System.in);

        for (int i = sc.nextInt(); i > 0; i--) {
            System.out.println(sc.nextInt() + sc.nextInt());
        }
    }

    void problem10951() {
        Scanner sc = new Scanner(System.in);

        while (sc.hasNextInt()) {
            int a = sc.nextInt();
            int b = sc.nextInt();
            System.out.println(a + b);
        }
    }

    void problem10952() {
        Scanner sc = new Scanner(System.in);
        while (true) {
            int a = sc.nextInt(), b = sc.nextInt();

            if (a == 0 && b == 0) break;

            System.out.println(a + b);
        }
    }

    void problem10988() {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();

        String reversed = new StringBuilder(str).reverse().toString();

        System.out.println(str.equals(reversed) ? 1:0);
    }


    void problem11021() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int cnt = Integer.parseInt(br.readLine());

        for (int i = 1; i <= cnt; i++) {
            String[] input = br.readLine().split(" ");
            int a = Integer.parseInt(input[0]);
            int b = Integer.parseInt(input[1]);
            sb.append("Case #").append(i).append(": ").append(a + b).append("\n");
        }

        System.out.print(sb);
    }

    void problem11022() {
        Scanner scanner = new Scanner(System.in);

        int temp = 1;
        int num = scanner.nextInt();
        while (temp <= num) {
            int a = scanner.nextInt();
            int b = scanner.nextInt();
            System.out.printf("Case #%d: %d + %d = %d%n", temp, a, b, a + b);
            temp++;
        }
    }

    void problem11382() {
        Scanner scanner = new Scanner(System.in);

        Long a = scanner.nextLong();
        Long b = scanner.nextLong();
        Long c = scanner.nextLong();

        System.out.println(a + b + c);

        scanner.close();
    }

    void problem11654() {
        Scanner sc = new Scanner(System.in);
        System.out.println((int) sc.next().charAt(0));
    }

    void problem11718() {
        Scanner sc = new Scanner(System.in);
        while (sc.hasNextLine()) {
            System.out.println(sc.nextLine());
        }
    }

    void problem11720() {
        Scanner sc = new Scanner(System.in);

        sc.nextInt();
        String str = sc.next();
        int sum = 0;

        for (int i = 0; i < str.length(); i++) {
            sum += str.charAt(i) - '0';
        }

        System.out.print(sum);
    }


    void problem14681() {
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();

        System.out.println(
                a > 0 && b > 0 ? 1 :
                        a < 0 && b > 0 ? 2 :
                                a < 0 && b < 0 ? 3 :
                                        a > 0 && b < 0 ? 4 : ""
        );
    }

    void problem15552() throws IOException {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(System.out));


        for (int i = Integer.parseInt(br.readLine()); i > 0; i--) {
            String[] input = br.readLine().split(" ");
            int a = Integer.parseInt(input[0]);
            int b = Integer.parseInt(input[1]);
            bw.write((a + b) + "\n");
        }

        bw.flush();
        bw.close();
        br.close();
    }

    void problem18108() {
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = a - 543;

        System.out.println(b);
        scanner.close();
    }
}
