class Solution {
    public double average(int[] salary) {
        
        int min = salary[0];
        int max = salary[0];
        int sum = 0;

        for(int num : salary){
            if(num < min){
                min = num;
            }

            if(num > max){
                max = num;
            }

            sum += num;
        }

        sum -= min;
        sum -= max;

        double res = (double) sum / (salary.length - 2);
        return res;
    }
}