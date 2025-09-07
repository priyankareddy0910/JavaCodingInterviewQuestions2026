package May15;
import java.util.Scanner;
public class TitleCaseExample {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a sentence: ");
        String input = scanner.nextLine();
        String result = "";

        // 'a' ,"a"

        for(String word : input.toLowerCase().split(" ")){
            result = result + word.substring(0,1).toUpperCase()
                    +word.substring(1)+ " ";
        }
        System.out.println(result);
    }
}
