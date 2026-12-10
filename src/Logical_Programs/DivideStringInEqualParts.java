package Logical_Programs;

public class DivideStringInEqualParts {

    public static void main(String[] args) {

        String str = "Programmable";
        int n = 3;
        int length = str.length();
        if (length % 2 != 0) {
            System.out.println("String cannot be divided into 'n' equal parts");
        }

        int partSize = length / n;
        for (int i = 0; i < length; i = i + partSize) {
            System.out.println(str.substring(i, i + partSize));
        }
    }
}

/*The string "Programmable" has 12 characters. If we divide it into n = 3 equal parts,
  each part will contain 4 characters.*/
