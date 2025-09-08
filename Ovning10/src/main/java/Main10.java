import java.util.Arrays;

public class Main10 {
    public static void main(String[] args) {
        int count = (Integer.parseInt(System.console().readLine("Hur många värden vill du ha? ")));
        int[] numbers = new int[count];
        for(int i=0; i<count; i++){
            numbers[i] = (int)(Math.random()*101);
        }
        System.out.println(Arrays.toString(numbers));
        findMaxMin(numbers);
    }

    private static void findMaxMin(int[] numbers) {
        int maxNr = numbers[0]; //max värdet sätts till första lagringsutrymmet
        int minNr = numbers[0]; //min värdet --||--
        int sum = 0;
        for (int i = 0; i < numbers.length; i++) {
            if(numbers[i] > maxNr){
                maxNr = numbers[i];
            } else if (numbers[i] < minNr) {
                minNr = numbers[i];
            }
            sum += numbers[i]; //adderar värdena på platsen i en variabel.
        }
        double avgNr = ((double)sum)/numbers.length;
        System.out.println("Totalt: " + sum);
        System.out.println("Average: " + avgNr);
        System.out.println("max: " + maxNr + " " + "min: " + minNr);
    }
}

