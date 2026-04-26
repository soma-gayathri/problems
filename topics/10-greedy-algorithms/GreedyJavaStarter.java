public class GreedyJavaStarter {

    // Problem 1: Maximum Balanced String Partitions
    // TODO: Write your algorithm here.
    public static int maxBalancedStringPartitions(String s) {
        // START YOUR CODE

        // END YOUR CODE
        throw new UnsupportedOperationException("TODO: implement maxBalancedStringPartitions");
    }

    // Problem 2: Interval Scheduling (Maximum Non-overlapping Intervals)
    // TODO: Write your algorithm here.
    public static int maxNonOverlappingIntervals(int[][] intervals) {
        // START YOUR CODE

        // END YOUR CODE
        throw new UnsupportedOperationException("TODO: implement maxNonOverlappingIntervals");
    }

    private static void assertEquals(String testName, int expected, int actual) {
        if (expected != actual) {
            throw new AssertionError(
                testName + " failed. Expected: " + expected + ", Actual: " + actual
            );
        }
        System.out.println("[PASS] " + testName + " -> " + actual);
    }

    public static void main(String[] args) {
        // Set to true after you finish each section.
        boolean runProblem1Tests = false;
        boolean runProblem2Tests = false;

        // ----------------------------
        // Problem 1: Add your 2 test cases
        // ----------------------------
        if (runProblem1Tests) {
            // TODO Test 1:
            // String s1 = "...";
            // int expected1 = ...;
            // assertEquals("BalancedPartitions Test 1", expected1, maxBalancedStringPartitions(s1));

            // TODO Test 2:
            // String s2 = "...";
            // int expected2 = ...;
            // assertEquals("BalancedPartitions Test 2", expected2, maxBalancedStringPartitions(s2));
        } else {
            System.out.println("Problem 1 tests skipped. Set runProblem1Tests = true after implementing.");
        }

        // ----------------------------
        // Problem 2: Add your 2 test cases
        // ----------------------------
        if (runProblem2Tests) {
            // TODO Test 1:
            // int[][] intervals1 = { {.., ..}, {.., ..} };
            // int expected1 = ...;
            // assertEquals("IntervalScheduling Test 1", expected1, maxNonOverlappingIntervals(intervals1));

            // TODO Test 2:
            // int[][] intervals2 = { {.., ..}, {.., ..} };
            // int expected2 = ...;
            // assertEquals("IntervalScheduling Test 2", expected2, maxNonOverlappingIntervals(intervals2));
        } else {
            System.out.println("Problem 2 tests skipped. Set runProblem2Tests = true after implementing.");
        }

        System.out.println("Starter template ran successfully.");
    }
}
