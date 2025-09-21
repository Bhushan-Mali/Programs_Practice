package Array;

import java.util.ArrayList;

public class CompareElements {
    public static void main(String[] args) {

        String[] team1 = {"Aakash","Harsha","Bhushan","Ganesh","Vipula"};
        String[] team2 = {"Ganesh","Resha","Bhushan","Vipula","Sandesh"};
        
        ArrayList<String> commonElements = new ArrayList<>();

        for (int i=0; i < team1.length; i++){
            for (int j=0; j < team2.length; j++){
                if (team1[i].equals(team2[j])){
                    commonElements.add(team1[i]);
                }
            }
        }
        System.out.println(commonElements);
    }

}
