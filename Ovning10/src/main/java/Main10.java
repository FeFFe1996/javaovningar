import java.util.Arrays;

public class Main10 {
    public static void main(String[] args) {
            int count = (Integer.parseInt(System.console().readLine("Hur många värden vill du ha? ")));
            int[] numbers = new int[count];
            for (int i = 0; i < count; i++) {
                numbers[i] = (int) (Math.random() * 101);
            }
            System.out.println(Arrays.toString(numbers));
            int maxNr = findMax(numbers);
            int minNr = findMin(numbers);
            int sum = totalResult(numbers);
            int twoBiggest = twoBiggestNr(numbers);
            double avgNr = ((double)sum)/numbers.length;
            System.out.println("Totalt: " + sum);
            System.out.println("Average: " + avgNr);
            System.out.println("max: " + maxNr + " " + "min: " + minNr);
            System.out.println("Two Biggest: " + twoBiggest);
    }

    public static int findMax(int[] numbers) {
        int maxNr = numbers[0]; //max värdet sätts till första lagringsutrymmet

        for (int i = 0; i < numbers.length; i++) {
            if(numbers[i] > maxNr){
                maxNr = numbers[i];
            }
        }
        return maxNr;
    }
    public static int findMin(int[] numbers) {
        int minNr = numbers[0];
        for (int i = 0; i < numbers.length; i++) {
            if(numbers[i] < minNr){
                minNr = numbers[i];
            }
        }
        return minNr;
    }

    public static int totalResult(int[] numbers) {
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            sum += numbers[i];
        }
        return sum;
    }
    public static int twoBiggestNr(int[] numbers) {
        int biggestTotal = 0;
        int firstNr = 0;
        int secondNr = 0;
        for (int i = 0; i < numbers.length-1; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                int sumValue = numbers[i] + numbers[j];
                if( sumValue > biggestTotal){
                    biggestTotal = sumValue;
                    firstNr = numbers[i];
                    secondNr = numbers[j];
                }
            }
        }
        System.out.println("First: " + firstNr);
        System.out.println("Second: " + secondNr);
        return biggestTotal;
    }
}

