import java.util.Scanner;

class ReverseThreeDigit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Yash Yadav, 24csu240");

        System.out.print("Enter a 3-digit number: ");
        int num = sc.nextInt();

        int hundreds = num / 100;
        int tens = (num / 10) % 10;
        int units = num % 10;

        int reversed = units * 100 + tens * 10 + hundreds;
        System.out.println("Reversed number: " + reversed);

        sc.close();
    }
}
