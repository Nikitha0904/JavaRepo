import java.util.Objects;
import java.util.Scanner;

public class TestStrings {
    public static void main(){
//        String filename = "example.doc";
//        System.out.println(filename);
//        filename = "example.bak";
//        System.out.println(filename);
//        Scanner sc = new Scanner(System.in);
//        String input1, input2;
//        input1 = sc.nextLine();
//        input2 = sc.nextLine();
//        System.out.println(input1 + " " + input2);
//        if(input1.equals(input2)){
//            System.out.println("Strings are equal");
//        }else if(input1.compareTo(input2) > 0){
//            System.out.println("First string is lexicographically forward");
//        }else{
//            System.out.println("Second string is lexicographically forward");
//        }
        String  sentence = "the quick brown fox swallowed down the lazy chicken";

        // Count occurrences of "ow"
        int countOfOw = 0;
        int index = sentence.indexOf("ow");
        while (index != -1) {
            countOfOw++;
            index = sentence.indexOf("ow", index + 1);
        }

        System.out.println ("ow occurs " + countOfOw + " times in "+ sentence);



    }
}
