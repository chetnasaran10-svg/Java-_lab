
import java.util.Stack;

class Solution {
    public int calPoints(String[] operations) {

        Stack<Integer> st = new Stack<>();

        for (int i = 0; i < operations.length; i++) {

            String op = operations[i];

            if (op.equals("C")) {
                st.pop();
            }

            else if (op.equals("D")) {
                st.push(st.peek() * 2);
            }

            else if (op.equals("+")) {
                int a = st.pop();
                int b = st.peek();

                st.push(a);
                st.push(a + b);
            }

            else {
                st.push(Integer.parseInt(op));
            }
        }

        int ans = 0;

        while (!st.isEmpty()) {
            ans += st.pop();
        }

        return ans;
    }
}