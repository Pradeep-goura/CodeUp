package Traveler.java;


import java.util.HashSet;
import java.util.Scanner;

public class Main {

    public int farthestCity(int[] nums, int initialEnergy) {
        int energy = initialEnergy;

        for (int i = 0; i < nums.length; i++) {
            energy -= nums[i];
            if (energy < 0) {
                // Cannot reach city i, so farthest is (i - 1)
                return i - 1;
            }
        }

        // If journey completed, return last index
        return nums.length - 1;
    }

    public int minFlips(int[] nums) {
        int count0 = 0, count1 = 0;

        for (int num : nums) {
            if (num == 0) count0++;
            else count1++;
        }

        // Minimum flips will be whichever count is smaller
        return Math.min(count0, count1);
    }

    public int minPaintingTime(int[] time) {
        if (time.length == 0) return 0;

        int total = 0;
        int maxTime = Integer.MIN_VALUE;

        for (int t : time) {
            total += t;
            maxTime = Math.max(maxTime, t);
        }

        // Skip the wall with the maximum time
        return total - maxTime;
    }

    public int findUnique(int[] nums) {
        int result = 0;
        for (int num : nums) {
            result ^= num; // XOR operation
        }
        return result;
    }

    public boolean hasPairWithSum(int[] nums, int k) {
        HashSet<Integer> seen = new HashSet<>();

        for (int num : nums) {
            int complement = k - num;
            if (seen.contains(complement)) {
                return true; // Pair found
            }
            seen.add(num);
        }
        return false; // No pair found
    }

    public int findBalanceIndex(int[] nums) {
        int totalSum = 0;
        for (int num : nums) {
            totalSum += num;
        }

        int prefixSum = 0;
        for (int i = 0; i < nums.length; i++) {
            int suffixSum = totalSum - prefixSum - nums[i];
            if (prefixSum == suffixSum) {
                return i; // Found the index
            }
            prefixSum += nums[i];
        }

        return -1; // No such index found
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Main object = new Main();
        int choice = 1;
        String text = """
                0. for no operation.
                1. Efficient Traveler.
                2. The Sum That Stands Out.
                3. Flip The Switch.
                4. Sum That Stands Out.
                5. Smart Pair finder.
                6. The Minimalist Painter.""";
        System.out.println(text);
        try{
            while (choice != 0) {
                System.out.print("Enter choice: ");
                choice = sc.nextInt();
                if (choice == 0) return;
                System.out.print("Enter array size: ");
                int size = sc.nextInt();
                int[] nums = new int[size];
                System.out.println("Enter array elements:");
                for (int i = 0; i < size; i++) nums[i] = sc.nextInt();

                switch (choice) {
                    case 1:
                        // Problem 1


                        System.out.print("Enter initial energy: ");
                        int energy = sc.nextInt();

                        System.out.println("Farthest city index: " +
                                object.farthestCity(nums, energy));
                        break;

                    case 2:
                        // Problem 2

                        System.out.println("First index where prefix = suffix: " +
                                object.findBalanceIndex(nums));
                        break;

                    case 3:
                        // Problem 3

                        System.out.println("Minimum flips required: " +
                                object.minFlips(nums));
                        break;
                    case 4:
                        // Problem 4

                        System.out.println("Unique element: " +
                                object.findUnique(nums));
                        break;

                    case 5:
                        // Problem 5

                        System.out.print("Enter target sum (k): ");
                        int kVal = sc.nextInt();
                        System.out.println("Pair exists: " +
                                object.hasPairWithSum(nums, kVal));
                        break;

                    case 6:
                        // Problem 6

                        System.out.println("Minimum total time after skipping one wall: " +
                                object.minPaintingTime(nums));
                        break;

                    default:
                        System.out.println("Invalid choice!");
                }
            }
        }
        catch(Exception e){
            System.out.println("Invalid choice!");
        }
        finally {
            sc.close();
        }

    }
}
