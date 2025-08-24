class Solution {
    public String removeStars(String s) {
        Stack<Character> stack=new Stack<>();
        for(int index=0;index<s.length();index++)
        {
            char ch=s.charAt(index);
            if(ch!='*')
            {
                stack.push(ch);
            }
            else
            {
                stack.pop();
            }
        }
        StringBuilder sb=new StringBuilder();
        while(!stack.isEmpty())
        {
        sb.append(stack.pop());
        }
        return sb.reverse().toString();
    }
}
//type2
class Solution {
    public String removeStars(String s) {
        StringBuilder sb=new StringBuilder();
        for(int index=0;index<s.length();index++)
        {
            char ch=s.charAt(index);
            if(ch!='*')
            {
               
                sb.append(ch);
            }
            else
            {
              
              sb.deleteCharAt(sb.length()-1);
            }
        }
       
        return sb.toString();
    }
}