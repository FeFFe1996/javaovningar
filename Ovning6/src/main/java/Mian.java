
public class Mian {
    public static void main(String[] args) {
        int nrGissning = 0;
        int hemligtNr = (int)(Math.random()*101);
        int tries = 0;

        while(nrGissning != hemligtNr){
            String gissning = System.console().readLine("Vilket nummer gissar du på?? ");
            nrGissning = Integer.parseInt(gissning);
            tries++;
            if(nrGissning > hemligtNr){
                System.out.println("För högt, försök igen");

            }
            else if (nrGissning < hemligtNr) {
                System.out.println("För lågt, försök igen");

            }
            else {
                System.out.println("Grattis!!! Du gissade rätt på: "+ tries + " försök!");
            }
        }


    }
}
