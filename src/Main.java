//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static int[] twoSum(int[] nums, int target) {

        for (int i = 0; i < nums.length; i++) {                              // Xarici dövr - birinci ədədi seçirik
            for (int j = i + 1; j < nums.length; j++) {                      // Daxili dövr - ikinci ədədi seçirik
                if (nums[i] + nums[j] == target) {                           // İki ədədin cəmi target-ə bərabərdirsə -> cavab tapıldı
                    return new int[] {i, j};
                }
            }
        }
        return new int[] {};                                                 // Problem deyir ki həmişə 1 həll var, buna görə buraya düşməyəcək
    }
    public static void main(String[] args) {
        int[] nums = {2, 7, 11, 15};
        int target = 9;

        int[] result = twoSum(nums, target);

        System.out.println("[" + result[0] + ", " + result[1] + "]");

    }
}