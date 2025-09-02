import java.util.Arrays;

class Solution {
    private int n;
    private int m;
    private int maxCost;
    private int[][] weights;
    private int[][] costs;

    private int minWeight = Integer.MAX_VALUE;
    private int[] bestSolution;
    private int[] currentSolution;
    public void findMinWeightDesign(int n, int m, int cost, int[][] w, int[][] c) {
        this.n = n;
        this.m = m;
        this.maxCost = cost;
        this.weights = w;
        this.costs = c;
        this.bestSolution = new int[n];
        this.currentSolution = new int[n];
        solve(0, 0, 0);
        printResult();
    }
    private void solve(int level, int currentWeight, int currentCost) {
        if (currentWeight >= minWeight) {
            return;
        }
        if (currentCost > maxCost) {
            return;
        }

        if (level == n) {
            minWeight = currentWeight;
            System.arraycopy(currentSolution, 0, bestSolution, 0, n);
            return;
        }
        for (int j = 0; j < m; j++) {
            currentSolution[level] = j;
            solve(level + 1, currentWeight + weights[level][j], currentCost + costs[level][j]);
        }
    }
    private void printResult() {
        if (minWeight == Integer.MAX_VALUE) {
            System.out.println("在给定的成本限制内未找到解决方案.");
        } else {
            System.out.println("各部件的最优供应商选择方案:");
            System.out.println(Arrays.toString(bestSolution));

            int finalCost = 0;
            for (int i = 0; i < n; i++) {
                finalCost += costs[i][bestSolution[i]];
            }

            System.out.println("最小总重量 = " + minWeight);
            System.out.println("对应的总成本 = " + finalCost);
        }
    }
}