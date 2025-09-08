public class Main {
    public static void main(String[] args) {
        String antal = System.console().readLine("Write a number: ");
        int nrAntal =  Integer.parseInt(antal);
        System.out.println(nrAntal);
        findNrTwo(nrAntal);

    }

    public static void findNrTwo(int nr){
        while(nr > 2){ //loopa igenom nummret sålänge det är större än två
            if  (nr%2==0) {
                nr = nr/2;
                System.out.println(nr);
            }
            else if  (nr%2==1) {
                nr = (nr * 3) + 1;
                System.out.println(nr);
            }
        }
    }
}
