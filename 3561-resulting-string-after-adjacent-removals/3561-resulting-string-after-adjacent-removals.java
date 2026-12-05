class Solution {
    public String resultingString(String s) {
        Deque<Character> stack=new ArrayDeque<>();
        for(int i=0;i<s.length();i++){
            char ch=s.charAt(i);
            if(stack.isEmpty()){
                stack.offerLast(ch);
            }else{
                char top=stack.peekLast();
                if(Math.abs(top-ch)==1||(ch=='a'&&top=='z')||(top=='a'&&ch=='z')){
                    stack.pollLast();
                }else{  
                stack.offerLast(ch);
                }
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!stack.isEmpty()){
            sb.append(stack.pollFirst());
        }
        return sb.toString();
    }
}