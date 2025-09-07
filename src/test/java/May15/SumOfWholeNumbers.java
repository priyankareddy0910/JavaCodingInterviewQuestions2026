package May15;

public class SumOfWholeNumbers {
    public static void main(String[] args) {
        String input = "20abc30xyz50&&(*&";
        int result = 0;

        for(String number : input.split("\\D+")){
            result = result + Integer.parseInt(number);
        }
        System.out.println(result);
    }
}
