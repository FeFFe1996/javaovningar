import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int iterator = 1;
        String nameList = "";
        for(int i = 0; i < iterator; i++){
            String nameInput = System.console().readLine("Skriv ett namn, programmet avslutas med enter eller en punkt: ");
            if(nameInput.length()>0 && !nameInput.equals(".")){
                nameList = nameList.concat(nameInput+", ");
                System.out.println(nameList);
                iterator++;
            }
            else if (nameInput == ".") {
                System.out.println("Avslutar programet");
            } else{
                System.out.println("Avslutar programet");
            }
        }
    }
}
