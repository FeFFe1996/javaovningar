public class Main10 {
    public static void main(String[] args) {
        int[] numbers = {5, 12, 8, 21, 3};
        int max = numbers[0]; //max värdet sätts till första lagringsutrymmet
        int min = numbers[0]; //min värdet --||--
        int sum = 0;
        for(int i = 0; i < numbers.length; i++){
            if(numbers[i] > max){ //Checkar värdet på platsen mot max värdet och byter max värdet om det är större
                max = numbers[i];
            }
            else if(numbers[i] < min){ //ditto fast för minsta värdet.
                min = numbers[i];
            }
            sum += numbers[i]; //adderar värdena på platsen i en variabel.
        }
        System.out.println("Totalt: " + sum);
        System.out.println("max: " + max + " " + "min: " + min);
    }
}

