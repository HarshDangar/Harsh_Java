public class P3099 {
    public static void main(String[] args) {
        System.out.println(sumOfTheDigitsOfHarshadNumber(18));
    }

    private static int sumOfTheDigitsOfHarshadNumber(int x) {
        int sum = 0;

        int temp = x;
        while(temp != 0) {
            sum += temp % 10;
            temp /= 10;
        }

        return x % sum == 0 ? sum : -1;
    }
}
