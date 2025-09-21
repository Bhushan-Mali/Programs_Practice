package String;

//count the characters from String
public class CountCharacters {

    public static void main(String[] args) {

        String statement = "The best of both worlds";
        int count = 0;

        for(int i=0; i<statement.length(); i++) {
            //Counts each character except space
//            if(String.charAt(i) != ' ')
//              count++;
//            }
            count = count + 1;
        }
        System.out.println(count);
    }
}
