public class Solution {
    public static void main(String[] args) {
    Solution s = new Solution();          // should print 4
    s.everyOtherChar("ab cd");      // should print a triangle
}
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        String allotherstrings = "";
        for (int i = 0; i < str.length(); i += 2) {
            String currentstring = str.substring(i, i + 1);
            if (currentstring != " ") {
                allotherstrings += currentstring;
            }
        }
        return allotherstrings;
    }

        
        

    public int halvingSteps(int num) {
        int steps=0;
        while (num >1){
            num=num/2;
            steps++;


        }
        return steps;
    }

    public double factorial(int num) {
        double result=1.0;
        for(int i=2;i<=num;i++){

            result *=i;

        }
        return result;
    }

    public String rightTriangle(int rows, String symbol) {
        String result = "";
        int i;
        int j;
        for (i = 0; i < rows; i++) {
            for (j = 0; j < i; j++) {
                result += symbol;
            }
            System.out.println();
        }
        return result;
    }
}
