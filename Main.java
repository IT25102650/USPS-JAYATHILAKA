package question5;

public class Main {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        // Expression 1: (3*4 + 5*7)^2
        int part1 = calc.multiply(3, 4);  // 3*4
        int part2 = calc.multiply(5, 7);  // 5*7
        int sum = calc.add(part1, part2); // 12 + 35 = 47
        int result1 = calc.square(sum);    // 47^2 = 2209

        System.out.println("Expression 1: (3*4 + 5*7)^2");
        System.out.println("Step by step:");
        System.out.println("3*4 = " + part1);
        System.out.println("5*7 = " + part2);
        System.out.println(part1 + " + " + part2 + " = " + sum);
        System.out.println(sum + "^2 = " + result1);
        System.out.println("Result: " + result1);

        System.out.println("\n-------------------\n");

        // Expression 2: (4 + 7)^2 + (8 + 3)^2
        int sum1 = calc.add(4, 7);         // 4+7 = 11
        int sum2 = calc.add(8, 3);         // 8+3 = 11
        int square1 = calc.square(sum1);    // 11^2 = 121
        int square2 = calc.square(sum2);    // 11^2 = 121
        int result2 = calc.add(square1, square2); // 121 + 121 = 242

        System.out.println("Expression 2: (4 + 7)^2 + (8 + 3)^2");
        System.out.println("Step by step:");
        System.out.println("(4+7) = " + sum1);
        System.out.println("(8+3) = " + sum2);
        System.out.println(sum1 + "^2 = " + square1);
        System.out.println(sum2 + "^2 = " + square2);
        System.out.println(square1 + " + " + square2 + " = " + result2);
        System.out.println("Result: " + result2);
    }
}