class Solution {
    public String fractionAddition(String expression) {
        int numerator = 0, denominator = 1;
        int i = 0, n = expression.length();

        while (i < n) {
            int sign = 1;
            if (expression.charAt(i) == '+' || expression.charAt(i) == '-') {
                sign = (expression.charAt(i) == '-') ? -1 : 1;
                i++;
            }

            int currNum = 0;
            while (i < n && Character.isDigit(expression.charAt(i))) {
                currNum = currNum * 10 + (expression.charAt(i++) - '0');
            }
            currNum *= sign; 
            i++; 

            int currDen = 0;
            while (i < n && Character.isDigit(expression.charAt(i))) {
                currDen = currDen * 10 + (expression.charAt(i++) - '0');
            }
            numerator = numerator * currDen + currNum * denominator;
            denominator *= currDen;
            int g = gcd(Math.abs(numerator), denominator);
            numerator /= g;
            denominator /= g;
        }

        return numerator + "/" + denominator;
    }
    private int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
}