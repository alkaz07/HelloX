public class Melons {
    static void main() {
        int[] melons = input();
        int maxMelon = findMinOrMax(melons,false);
        int minMelon = findMinOrMax(melons,true);
        IO.println(minMelon+" "+maxMelon);
    }
    static int[] input(){
        int n = Integer.parseInt(IO.readln());
        int[] melons = new int[n];
        for (int i = 0; i < n; i++){
            melons[i] = Integer.parseInt(IO.readln());
        }
        return melons;
    }
    static int findMinOrMax(int[] nums,boolean mode){
        int max = nums[0];
        for (int num:nums) {
            if (mode) {
                if (num < max) {
                    max = num;
                }
            }
            else{
                if(num > max){
                    max = num;
                }
            }
        }
        return max;
    }
}