import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;

public class Day1 {
    public static ArrayList<Integer> populate()  throws FileNotFoundException {
        ArrayList<Integer> nums = new ArrayList<>();
        File f = new File("Day1.txt");
        Scanner s = new Scanner(f);
        while (s.hasNextInt())
            nums.add(s.nextInt());
        return nums;
    }
    // public static int count(ArrayList<Integer> nums) {
    //     int first = nums.get(0);
    //     int count = 0;
    //     for (int j = 1; j < nums.size(); j++) {
    //         if (nums.get(j) == first) {
    //             count++;
    //         }
    //     }
    //     return count;
    // }
    public static int mode(ArrayList<Integer> nums) {
        int mode = nums.get(0);
        int maxCount = 1;
        for (int i = 0; i < nums.size(); i++) {
            int count = 1;
            for (int j = i + 1; j < nums.size(); j++) {
                if (nums.get(j) == nums.get(i)) {
                    count++;
                }
            }
            if (count > maxCount) {
                maxCount = count;
                mode = nums.get(i);
            }
        }
        return mode;
    }
    public static void remove(int i, ArrayList<Integer> nums) {
        for (int j = 0; j < nums.size(); j++) {
            if (nums.get(j) == i) {
                nums.remove(j);
                j--;
            }
        }
    }
    public static void main(String[] args) throws FileNotFoundException {
        int[] nums = new int[1000];
        File f = new File("Day1.txt");
        Scanner s = new Scanner(f);
        while (s.hasNextInt()) {
            nums[s.nextInt()]++;
        }
        int max = 0;
        int first = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max) {
                max = nums[i];
                first = i;
            }
        }
        System.out.println(first);
        max = 0;
        int second = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max && i != first) {
                max = nums[i];
                second = i;
            }
        }
        System.out.println(second);
        max = 0;
        int third = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max && i != first && i != second) {
                max = nums[i];
                third = i;
            }
        }
        System.out.println(third);
        System.out.println(first * second * third);

        for (int i = 0; i < nums.length; i++) {
            if (nums[i] < 3 && nums[i] > 0) {
                System.out.println(i + " " + nums[i]);
            }
        }

        System.out.println(567 * 606 * 856);

        // ArrayList<Integer> nums = populate();
        // System.out.println(nums);
        // int first = mode(nums);
        // remove(first, nums);
        // int second = mode(nums);
        // remove(second, nums);
        // int third = mode(nums);
        // System.out.println(first + " " + second + " " + third);
        // int first = nums[0];
        // int count = 0;
        // for (int j = 1; j < nums.length; j++) {
        //     if (nums[j] == first) {
        //         count++;
        //     }
        // }
    }
}
