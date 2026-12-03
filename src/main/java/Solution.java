public class Solution {
    public static void main(String[] args) {
    Solution s = new Solution();          // should print 4
    System.out.print(s.rightTriangle(3, "*"));          // should print a triangle
}
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        int i;
        String allotherstrings="";
        for(i=0;i < str.length(); i +=2){
            String currentstring=str.substring(i,i+1);
            allotherstrings += currentstring;

        }
        return allotherstrings;
    
    }

    public int halvingSteps(int num) {
        int count=1;
        int number=num;
        while (num >=1){
            number=num/2;


        }
        return count;
    }

    public double factorial(int num) {
        int x=num;
        double result=0;
        while (x >=1){
         result += num*(num-1);
                num--;


        }
        return result;
    }

    public String rightTriangle(int rows, String symbol) {
        int i;
        int j;
        for (i=0;i<rows;i++){
            for(j=0;j<rows;j++){
                System.out.print("*");
            }
            System.out.println("");
        }
        return "";
    }

}
