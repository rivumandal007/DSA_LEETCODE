class Solution {
    public int maxHeightOfTriangle(int red, int blue) {
        int count1 = 0;
        int count2 = 0;

        int r = red, b = blue;
        int j = 1;

        while (true) {
            if (j % 2 == 0) {
                if (j > r) break;
                r -= j;
            } else {
                if (j > b) break;
                b -= j;
            }
            count1++;
            j++;
        }

        r = red;
        b = blue;
        j = 1;

        while (true) {
            if (j % 2 == 0) {
                if (j > b) break;
                b -= j;
            } else {
                if (j > r) break;
                r -= j;
            }
            count2++;
            j++;
        }

        return Math.max(count1, count2);
    }
}