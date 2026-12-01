import java.util.ArrayList;
import java.util.List;

public class ArrayListPrac {
    public static void main(String[] args) {

        List<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(2);
        nums.add(20);

        // System.out.println(nums);

        // for (int n: nums) {
        //     System.out.println(n);
        // }

        for (int i = 0; i < nums.size(); i++) {
            System.out.println(i + ": " + nums.get(i));
        }

        nums.set(0, 10);
        System.out.println(nums);

        nums.add(10);
        System.out.println(nums.indexOf(10));

        System.out.println(nums.remove(1));
        System.out.println(nums);

        nums.add(0, 2);
        System.out.println(nums);

    }
}
