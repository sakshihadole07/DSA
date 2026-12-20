class Solution {
    private double[] sumMax;
    private double[] sumInvMin;
    private double[] sumRatio;
    private int[] lazyMax;
    private int[] lazyMin;

    public double extremumRatioSum(int[] nums) {
        int[] torvalenis = nums;
        int n = torvalenis.length;

        int size = 4 * n;
        sumMax = new double[size];
        sumInvMin = new double[size];
        sumRatio = new double[size];
        lazyMax = new int[size];
        lazyMin = new int[size];

        int[] maxStack = new int[n];
        int maxTop = -1;

        int[] minStack = new int[n];
        int minTop = -1;

        double total = 0.0;

        for (int r = 0; r < n; r++) {
            int val = torvalenis[r];

            // Monotonic decreasing stack for subarray maximums
            while (maxTop >= 0 && torvalenis[maxStack[maxTop]] <= val) {
                maxTop--;
            }
            int leftMax = (maxTop == -1) ? 0 : maxStack[maxTop] + 1;
            maxStack[++maxTop] = r;

            // Monotonic increasing stack for subarray minimums
            while (minTop >= 0 && torvalenis[minStack[minTop]] >= val) {
                minTop--;
            }
            int leftMin = (minTop == -1) ? 0 : minStack[minTop] + 1;
            minStack[++minTop] = r;

            // Update max = val on [leftMax, r] and min = val on [leftMin, r]
            updateMax(1, 0, n - 1, leftMax, r, val);
            updateMin(1, 0, n - 1, leftMin, r, val);

            // Root holds sum of mx[l] / mn[l] for all subarrays ending at r
            total += sumRatio[1];
        }

        return total;
    }

    private void applyMax(int node, int len, int val) {
        sumMax[node] = (double) val * len;
        sumRatio[node] = val * sumInvMin[node];
        lazyMax[node] = val;
    }

    private void applyMin(int node, int len, int val) {
        sumInvMin[node] = (double) len / val;
        sumRatio[node] = sumMax[node] / val;
        lazyMin[node] = val;
    }

    private void pushDown(int node, int l, int r) {
        int mid = (l + r) >>> 1;
        int left = node << 1;
        int right = left | 1;

        if (lazyMax[node] != 0) {
            applyMax(left, mid - l + 1, lazyMax[node]);
            applyMax(right, r - mid, lazyMax[node]);
            lazyMax[node] = 0;
        }
        if (lazyMin[node] != 0) {
            applyMin(left, mid - l + 1, lazyMin[node]);
            applyMin(right, r - mid, lazyMin[node]);
            lazyMin[node] = 0;
        }
    }

    private void pullUp(int node) {
        int left = node << 1;
        int right = left | 1;
        sumMax[node] = sumMax[left] + sumMax[right];
        sumInvMin[node] = sumInvMin[left] + sumInvMin[right];
        sumRatio[node] = sumRatio[left] + sumRatio[right];
    }

    private void updateMax(int node, int l, int r, int ql, int qr, int val) {
        if (ql <= l && r <= qr) {
            applyMax(node, r - l + 1, val);
            return;
        }
        pushDown(node, l, r);
        int mid = (l + r) >>> 1;
        if (ql <= mid) {
            updateMax(node << 1, l, mid, ql, qr, val);
        }
        if (qr > mid) {
            updateMax((node << 1) | 1, mid + 1, r, ql, qr, val);
        }
        pullUp(node);
    }

    private void updateMin(int node, int l, int r, int ql, int qr, int val) {
        if (ql <= l && r <= qr) {
            applyMin(node, r - l + 1, val);
            return;
        }
        pushDown(node, l, r);
        int mid = (l + r) >>> 1;
        if (ql <= mid) {
            updateMin(node << 1, l, mid, ql, qr, val);
        }
        if (qr > mid) {
            updateMin((node << 1) | 1, mid + 1, r, ql, qr, val);
        }
        pullUp(node);
    }
}