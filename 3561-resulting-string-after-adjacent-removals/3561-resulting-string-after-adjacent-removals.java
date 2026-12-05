class Solution {
    public String resultingString(String s) {
        Stack<Character> st = new Stack<>() ;

        for(int i = 0; i<s.length(); i++) {
            if(st.isEmpty()) {
                st.push(s.charAt(i)) ;
            }

            else {
                char a = s.charAt(i) ;
                char b = st.peek() ;

                if(Math.abs((a-b))%26 == 1 || (a=='z'&&b=='a')|| (a=='a'&&b=='z')) st.pop() ;
                else st.push(s.charAt(i)) ;
            }
        }

        StringBuilder sb = new StringBuilder() ;
        while(!st.isEmpty()) {
            sb.append(st.pop());
        }

        return sb.reverse().toString() ;
    }
}