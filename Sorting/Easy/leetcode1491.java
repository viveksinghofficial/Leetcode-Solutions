//https://leetcode.com/problems/average-salary-excluding-the-minimum-and-maximum-salary/description/

class Solution {
    public double average(int[] salary) {
        Arrays.sort(salary);

        double average = 0.0d;
        double sum = 0.0d;
        int count = 0;
        

        for(int i = 1; i < salary.length - 1; i++){
            count++;
            sum += salary[i];
            average = sum / count;
        }
        return average;
    }
}