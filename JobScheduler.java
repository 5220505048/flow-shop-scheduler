import java.util.Arrays;

/**
 * Flow Shop Scheduling Optimizer
 * This class calculates the minimum completion time for jobs across multiple machines
 * considering transition costs using Dynamic Programming.
 */
public class JobScheduler {

    private static int numberOfJobs;
    private static int numberOfMachines;
    private static int[][] jobProcessingTimes;
    private static int[][] transitionCosts;
    private static int[][] dpTable;

    public static int findMinCompletionTime() {
        // Initialize DP table: dpTable[jobIndex][machineIndex]
        dpTable = new int[numberOfJobs][numberOfMachines];

        // Base Case: Initialize the first job's completion time for each machine
        System.arraycopy(jobProcessingTimes[0], 0, dpTable[0], 0, numberOfMachines);

        // Dynamic Programming: Calculate min cost for each subsequent job
        for (int i = 1; i < numberOfJobs; i++) {
            for (int j = 0; j < numberOfMachines; j++) {
                dpTable[i][j] = Integer.MAX_VALUE;
                for (int k = 0; k < numberOfMachines; k++) {
                    // Cost = Previous Min Cost + Transition from Machine K to J + Current Job Time on Machine J
                    int currentPathCost = dpTable[i - 1][k] + transitionCosts[k][j] + jobProcessingTimes[i][j];
                    dpTable[i][j] = Math.min(dpTable[i][j], currentPathCost);
                }
            }
        }

        // The answer is the minimum value in the last row of the DP table
        return Arrays.stream(dpTable[numberOfJobs - 1]).min().getAsInt();
    }

    public static void main(String[] args) {
        // Sample Data Initialization
        numberOfJobs = 3;
        numberOfMachines = 3;

        jobProcessingTimes = new int[][]{
                {4, 2, 3}, // Job 1 processing times on M1, M2, M3
                {2, 3, 1}, // Job 2 processing times
                {3, 2, 4}  // Job 3 processing times
        };

        transitionCosts = new int[][]{
                {0, 2, 3}, // From M1 to [M1, M2, M3]
                {2, 0, 1}, // From M2 to [M1, M2, M3]
                {3, 1, 0}  // From M3 to [M1, M2, M3]
        };

        int result = findMinCompletionTime();
        System.out.println("Optimization Result (Min Completion Time): " + result);
    }
}