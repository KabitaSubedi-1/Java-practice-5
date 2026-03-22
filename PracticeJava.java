public class PracticeJava {
    public static void main(String[] args) {
        int[] numbers = {12, 7, 19, 4, 15};
        int sum = 0;
        int highest = numbers[0];
        int lowest = numbers[0];

        System.out.println("Java Practice 5");
        System.out.println("Numbers in the array:");

        for (int number : numbers) {
            System.out.println(number);
            sum += number;

            if (number > highest) {
                highest = number;
            }

            if (number < lowest) {
                lowest = number;
            }
        }

        double average = (double) sum / numbers.length;

        System.out.println("Total: " + sum);
        System.out.println("Average: " + average);
        System.out.println("Highest number: " + highest);
        System.out.println("Lowest number: " + lowest);

        if (average >= 10) {
            System.out.println("The average is 10 or more.");
        } else {
            System.out.println("The average is less than 10.");
        }
    }
}
