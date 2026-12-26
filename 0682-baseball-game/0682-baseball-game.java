class Solution {
    public int calPoints(String[] operations) {
        Stack<Integer> st = new Stack<>();
        for (String c : operations) {
            if (c.equals("C")) st.pop();
            else if (c.equals("D")) st.push(st.peek() * 2);
            else if (c.equals("+")) {
                int f = st.pop();
                int s = st.peek();
                st.push(f);
                st.push(f + s);
            }
            else  st.push(Integer.parseInt(c));
            
        }
        int sum = 0;
        while (!st.isEmpty())  sum += st.pop();
        return sum;
    }
}