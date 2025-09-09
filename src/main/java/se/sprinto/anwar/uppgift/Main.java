package se.sprinto.anwar.uppgift;

public class Main {

    public static void printPhrase(String[] phraseList) {
        String phrase = "";
        for (String word : phraseList) {
            System.out.println(word + " ");
        }
    }

    public static int maxValue(int[] intList) {
        int max = 0;
        for (int number : intList) {
            if (number > max) {
                max = number;
            }
        }
        return max;
    }

    public static double maxValue(double numberOne, double numberTwo) {
        return Math.max(numberOne, numberTwo);
    }

    public static void fullName(String firstName, String lastName) {
        System.out.println(firstName + " " + lastName);
    }

    public static void main(String[] args) {
        String[] phraseList = {"Hello", "World", "!"};
        printPhrase(phraseList);

        int[] numbers = {1, 43, 14, 436, 74, 3, 563, 4};
        int biggestNumber = maxValue(numbers);
        System.out.println(biggestNumber);

        double number = maxValue(23, 42);
        System.out.println(number);

        fullName("Anwar", "Asry");
    }
}