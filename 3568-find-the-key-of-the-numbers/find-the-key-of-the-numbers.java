class Solution {
    static int[] min(int num1, int num2, int num3) {
        List<Integer> l1 = new ArrayList<>();
        List<Integer> l2 = new ArrayList<>();
        List<Integer> l3 = new ArrayList<>();

        while(num1 > 0) {
            l1.add(num1 % 10);
            num1 /= 10;
        }

        while(num2 > 0) {
            l2.add(num2 % 10);
            num2 /= 10;
        }

        while(num3 > 0) {
            l3.add(num3 % 10);
            num3 /= 10;
        }

        while(l1.size() < 4) l1.add(0);
        while(l2.size() < 4) l2.add(0);
        while(l3.size() < 4) l3.add(0);

        int[] arr = new int[4];

        for(int i = 0; i < 4; i++) {
            arr[i] = Math.min(l1.get(i),
                     Math.min(l2.get(i), l3.get(i)));
        }

        return arr;
    }

    public int generateKey(int num1, int num2, int num3) {
        int[] arr = min(num1, num2, num3);

        int ans = 0;

        for(int i = 3; i >= 0; i--) {
            ans = ans * 10 + arr[i];
        }

        return ans;
    }
}