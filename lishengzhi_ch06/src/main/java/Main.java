public class Main {
    public static void main(String[] args) {
        // 测试数据
        int n = 4;
        int m = 3;
        int cost = 20;

        // 重量矩阵 w[部件][供应商]
        int[][] weights = {
            {10, 8, 12},
            {7, 9, 8},
            {15, 11, 9},
            {6, 10, 8}
        };

        // 价格矩阵 c[部件][供应商]
        int[][] costs = {
            {8, 6, 9},
            {4, 7, 5},
            {9, 8, 6},
            {3, 7, 5}
        };

        Solution solution = new Solution();
        solution.findMinWeightDesign(n, m, cost, weights, costs);
    }
}
