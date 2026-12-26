
class Solution {
    public int[] asteroidCollision(int[] asteroids) {
        Stack<Integer> st = new Stack<>();
        for (int n : asteroids) {
            boolean alive = true;
            while (!st.isEmpty() && n < 0 && st.peek() > 0) {
                if (st.peek() < Math.abs(n)) {
                    st.pop();
                }
                else if (st.peek() == Math.abs(n)) {
                    st.pop();
                    alive = false;
                    break;
                }
                else {
                    alive = false;
                    break;
                }
            }
            if (alive) {
                st.push(n);
            }
        }
        int[] ans = new int[st.size()];
        for (int i = ans.length - 1; i >= 0; i--)  ans[i] = st.pop();

        return ans;
    }
}
