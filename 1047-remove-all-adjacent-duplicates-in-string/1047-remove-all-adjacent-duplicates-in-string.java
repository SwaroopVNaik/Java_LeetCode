class Solution {
    public String removeDuplicates(String s) 
    {
        Stack<Character> mystack = new Stack<>();
        Stack<Character> temp = new Stack<>();

        for(int index = 0; index < s.length(); index = index + 1)
        {
            char ch = s.charAt(index);

            if(!mystack.isEmpty())
            {
                if(ch == mystack.peek())
                {
                    temp.push(mystack.pop());
                }
                else if(ch != mystack.peek())
                {
                    mystack.push(ch);
                }
            }
            else
            {
                mystack.push(ch);
            }
        }

        Stack<Character> temp2 = new Stack<>();

        for(int j = mystack.size() - 1; j >= 0 ; j--)
        {
            temp2.push(mystack.pop());
        }

        StringBuilder sb = new StringBuilder();

        for(int k = temp2.size() - 1; k >= 0; k--)
        {
            sb.append(temp2.pop());
        }

        return sb.toString();
    }
}