package hugeInt;

public class HugeInteger {

    private final int[] numbers = new int[40];

    public void parse(String value) {
        for (int counter = 0; counter < value.length(); counter++) {
            numbers[numbers.length - 1 - counter] = Character.getNumericValue(value.charAt(value.length() - counter - 1));
        }

    }

    public String toString() {
        String result = "";

        for (int counter = 0; counter < numbers.length; counter++) {
            if (numbers[counter] != 0) {
                for (int number = counter; number < numbers.length; number++) {
                    result += numbers[number];
                }
                break;
            }
        }

        return result;

    }

    public HugeInteger add(HugeInteger number) {
        HugeInteger result = new HugeInteger();
        int num = 0;
        for (int count = numbers.length - 1; count >= 0; count--) {

             int sum = this.numbers[count] + number.numbers[count] + num;
             num = 0;
             String sumString = "" + sum;

             if (sumString.length() == 2) {
                 result.numbers[count] = Character.getNumericValue(sumString.charAt(1));
                 num = Character.getNumericValue(sumString.charAt(0));
             }

             else {
                 result.numbers[count] = sum;
             }
        }


        return result;
    }

    public boolean isGreaterThan(HugeInteger number) {


    }

    static void main() {
        HugeInteger h = new HugeInteger();
        HugeInteger hh = new HugeInteger();
        h.parse("33");
        hh.parse("44");
        System.out.println(h.add(hh));

    }
}
