package stack;

import java.util.Stack;

public class infixToPostfix {

    static int priority(char ch){
        if(ch=='^') return 3;
        if(ch=='*' || ch == '/') return 2;
        if(ch=='+' || ch == '-') return 1;
        return -1;
    }

    static String convert(String exp){
        Stack<Character> st= new Stack<>();
        StringBuilder sb = new StringBuilder();

        for(int i=0; i<exp.length(); i++){
            char ch = exp.charAt(i);
            if(Character.isLetterOrDigit(ch)){
                sb.append(ch);
            }
            else if(ch == '('){
                st.push('(');
            }
            else if(ch==')'){
                while(!st.isEmpty() && !st.peek().equals('(')){
                    sb.append(st.pop());
                }
                st.pop();
            }
            else{
                while(!st.isEmpty() && st.peek() != '(' && priority(ch)<priority(st.peek()) || (priority(ch)==priority(st.peek()) && ch!='^') ){
                    sb.append(st.pop());
                }
                st.push(ch);
            }

        }
        while(!st.isEmpty()){
            sb.append(st.pop());
        }

        return sb.toString();
    }
}
