import java.util.*;
import java.util.Scanner;

public class Problem0 {
    void problem1000() {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.println(a + b);

        sc.close();
    }

    void problem1008() {
        Scanner sc = new Scanner(System.in);

        int a = sc.nextInt();
        int b = sc.nextInt();

        System.out.printf("%.10f\n", (double) a / b); // 상대오차가 10-9 이하

        sc.close();
    }

    void problem1152() {
        Scanner sc = new Scanner(System.in);
        String line = sc.nextLine();

        if (line.trim().isEmpty()) {
            System.out.println(0);
        } else {
            System.out.println(line.trim().split("\\s+").length);
        }
    }

    void problem1157(){
        Scanner sc = new Scanner(System.in);

        String str = sc.nextLine().toUpperCase();
        Map<Character, Integer> map = new HashMap<>();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isLetter(ch)) {
                map.put(ch, map.getOrDefault(ch, 0) + 1);
            }
        }

        int max = 0;
        char result = '?';
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            int count = entry.getValue();
            if (count > max) {
                max = count;
                result = entry.getKey();
            } else if (count == max) {
                result = '?';
            }
        }

        System.out.println(result);
        sc.close();
    }
    void problem1316() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        sc.nextLine();

        int cnt = 0;

        for (int i = 0; i < n; i++) {
            String str = sc.nextLine();
            boolean[] visited = new boolean[26];
            boolean isGroup = true;

            char prev = str.charAt(0);
            visited[prev - 'a'] = true;

            for (int j = 1; j < str.length(); j++) {
                char c = str.charAt(j);

                if (c != prev) {
                    if (visited[c - 'a']) {
                        isGroup = false;
                        break;
                    }
                    visited[c - 'a'] = true;
                }
                prev = c;
            }

            if (isGroup) cnt++;
        }

        System.out.println(cnt);
    }

    void problem1330() {
        Scanner scanner = new Scanner(System.in);


        int num = scanner.nextInt() - scanner.nextInt();
        System.out.println(num > 0 ? ">" : num < 0 ? "<" : "==");
    }

    void problem1546() {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] nums = new int[n];
        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int max = Arrays.stream(nums).max().getAsInt();
        double total = 0;

        for (int i = 0; i < n; i++) {
            total += (double) nums[i] / max * 100;
        }

        System.out.println(total / n);
    }

    void problem2438() {
        Scanner scanner = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();
        int n = scanner.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                sb.append("*");
            }
            sb.append("\n");
        }

        System.out.print(sb);
    }

    void problem2439() {
        Scanner scanner = new Scanner(System.in);
        StringBuilder sb = new StringBuilder();

        int i = scanner.nextInt();
        for (int num = 1; num <= i; num++) {
            sb.append(" ".repeat(i - num));
            sb.append("*".repeat(num));
            sb.append("\n");
        }

        System.out.println(sb);
    }

    void problem2444() {
        Scanner sc = new Scanner(System.in);
        int input = sc.nextInt();

        for (int i = 1; i <= input; i++) {
            System.out.println(" ".repeat(input - i) + "*".repeat(i * 2 - 1));
        }

        for (int i = input - 1; i >= 1; i--) {
            System.out.println(" ".repeat(input - i) + "*".repeat(i * 2 - 1));
        }
    }

    void problem2480() {
        Scanner scanner = new Scanner(System.in);
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();


        int reward;
        if (a == b && b == c) {
            reward = 10000 + a * 1000;
        } else if (a == b || a == c) {
            reward = 1000 + a * 100;
        } else if (b == c) {
            reward = 1000 + b * 100;
        } else {
            reward = Math.max(a, Math.max(b, c)) * 100;
        }

        System.out.println(reward);
    }


    //시작하는 시각과 오븐구이를 하는 데 필요한 시간이 분단위로 주어졌을 때, 끝나는 시각
    void problem2525() {
        Scanner scanner = new Scanner(System.in);
        int h = scanner.nextInt();
        int m = scanner.nextInt();
        int progress = scanner.nextInt();

        int t = (h * 60 + m + progress) % (60 * 24);

        System.out.println(t / 60 + " " + t % 60);
    }

    void problem2562() {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> list = new ArrayList<>();

        for (int i = 0; i < 9; i++) {
            list.add(sc.nextInt());
        }
        int max = Collections.max(list);
        int index = list.indexOf(max) + 1;

        System.out.println(max);
        System.out.println(index);
    }

    void problem2588() {
        Scanner scanner = new Scanner(System.in);

        int a = scanner.nextInt();
        int b = scanner.nextInt();


        int num1 = a * (b % 10);
        int num2 = a * (b % 100 / 10);
        int num3 = a * (b % 1000 / 100);

        System.out.println(num1);
        System.out.println(num2);
        System.out.println(num3);
        System.out.println(num1 + (num2 * 10) + (num3 * 100));

        scanner.close();
    }

    public static void problem2675() {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();
        for (int i = 0; i < t; i++) {
            int num = sc.nextInt();
            String str = sc.next();

            for (int j = 0; j < str.length(); j++) {
                char c = str.charAt(j);
                for (int k = 0; k < num; k++) {
                    System.out.print(c);
                }
            }
            System.out.println();
        }
    }

    void problem2739() {
        Scanner sc = new Scanner(System.in);

        int num = sc.nextInt();
        int i = 1;
        while (i <= 9) {
            System.out.println(num + " * " + i + " = " + num * i);
            i++;
        }
    }

    void problem2743() {
        Scanner sc = new Scanner(System.in);
        System.out.println(sc.next().length());
    }

    //연도가 주어졌을 때, 윤년이면 1, 아니면 0을 출력하는 프로그램을 작성하시오.
    //윤년은 연도가 4의 배수이면서, 100의 배수가 아닐 때 또는 400의 배수일 때이다.
    void problem2753() {
        Scanner sc = new Scanner(System.in);

        int year = sc.nextInt();

        System.out.println(
                ((year % 4 == 0) && (year % 400 == 0 || year % 100 != 0)) ? 1 : 0
        );
    }

    //알람을 45분 앞서는 시간으로 바꾸는 것
    void problem2884() {
        Scanner scanner = new Scanner(System.in);

        int h = scanner.nextInt();
        int m = scanner.nextInt() - 45;

        if (m < 0) {
            m += 60;
            h = h - 1;
            if (h < 0) h = 23;
        }

        System.out.println(h + " " + m);
    }

    void problem2908() {
        Scanner sc = new Scanner(System.in);
        String[] nums = sc.nextLine().split(" ");

        int a = Integer.parseInt(new StringBuilder(nums[0]).reverse().toString());
        int b = Integer.parseInt(new StringBuilder(nums[1]).reverse().toString());

        System.out.println(Math.max(a, b));
    }

    void problem2941(){
        Scanner sc = new Scanner(System.in);
        String[] list = {"c=", "c-", "dz=", "d-", "lj", "nj", "s=", "z="};

        String input= sc.nextLine();

        for (String s : list) {
            input = input.replace(s, "*");
        }

        System.out.println(input.length());
    }

    void problem3003() {
        Scanner sc = new Scanner(System.in);

        int[] chess = {1, 1, 2, 2, 2, 8};
        int[] input = Arrays.stream(sc.nextLine().split(" "))
                .mapToInt(Integer::parseInt)
                .toArray();

        for (int i = 0; i < chess.length; i++) {
            System.out.print((chess[i] - input[i]) + " ");
        }
    }

    void problem3052() {
        Scanner sc = new Scanner(System.in);
        Set<Integer> set = new HashSet<>();

        for (int i = 0; i < 10; i++) {
            set.add(sc.nextInt() % 42);
        }
        System.out.println(set.size());
    }


    void problem5597() {
        Scanner sc = new Scanner(System.in);
        boolean[] check = new boolean[30];

        for (int i = 0; i < 28; i++) {
            int num = sc.nextInt();
            check[num - 1] = true;
        }

        for (int i = 0; i < 30; i++) {
            if (!check[i]) {
                System.out.println(i + 1);
            }
        }
    }

    void problem5622() {
        Scanner sc = new Scanner(System.in);
        String input = sc.next();
        int sum = 0;

        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c >= 'A' && c <= 'C') sum += 3;
            else if (c <= 'F') sum += 4;
            else if (c <= 'I') sum += 5;
            else if (c <= 'L') sum += 6;
            else if (c <= 'O') sum += 7;
            else if (c <= 'S') sum += 8;
            else if (c <= 'V') sum += 9;
            else sum += 10;
        }

        System.out.println(sum);
    }


    void problem8393() {
        Scanner sc = new Scanner(System.in);
        int result = 0;

        for (int i = sc.nextInt(); i > 0; i--) {
            result += i;
        }

        System.out.println(result);
    }

    void problem9086() {
        Scanner sc = new Scanner(System.in);

        for (int i = sc.nextInt(); i > 0; i--) {
            String s = sc.next();
            char first = s.charAt(0);
            char last = s.charAt(s.length() - 1);

            System.out.println(first + last);
        }
    }

    void problem9498() {
        Scanner scanner = new Scanner(System.in);

        System.out.println(
                switch (scanner.nextInt() / 10) {
                    case 10, 9 -> "A";
                    case 8 -> "B";
                    case 7 -> "C";
                    case 6 -> "D";
                    default -> "F";
                }
        );
    }
}
