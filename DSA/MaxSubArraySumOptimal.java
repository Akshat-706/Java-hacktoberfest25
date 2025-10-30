public class MaxSubArraySumOptimal {
    public static void maxSubArraySum(int numbers[]){
        int maxSum = Integer.MIN_VALUE;
        int currSum = 0;
        int prefix[] = new int[numbers.length];
        prefix[0] = numbers[0]; //0 tk no sum
        //calculate prefix array

        for(int i = 1; i< numbers.length; i++){ //we can start from 0 as well but then we need to handle i-1 case
            prefix[i] = prefix[i-1] + numbers[i];      }


        for(int i = 0; i < numbers.length; i++){
            int start = i;
            for(int j = i; j < numbers.length; j++){
                int end = j;

                currSum = start == 0? prefix[end]: prefix[end] - prefix[start-1]; //if start 0, calculate sum till end only else subtract sum till start-1 from sum till end
                // for(int k = start; k <= end; k++){
                //     currSum += numbers[k];
                // }
                // System.out.println(currSum);
                if(currSum > maxSum){
                    maxSum = currSum;
                }
            }
        }
        System.out.println("Maximum Subarray Sum: " + maxSum);
    }

    public static void main(String[] args) {
        int numbers[] = {2,4,6,8,10};
        maxSubArraySum(numbers);
    }
}
