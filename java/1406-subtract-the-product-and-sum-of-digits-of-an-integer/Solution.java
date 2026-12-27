class Solution {
    public int subtractProductAndSum(int n) {
        int sum = 0;
        int product = 1;
        while(n > 0){
            int last = n%10;
            sum = sum + last;
            product = product * last;
            n = n/10;
        }
        // System.out.println(sum);
        // System.out.println(product);
        return product - sum;
    }
}