class Solution {
    public boolean isValid(String s) 
    {
        Boolean result = true;

        Stack<Character> mystack = new Stack<>();

        for(int index = 0; index < s.length(); index = index + 1)
        {
            char ch = s.charAt(index);

            if(ch == '(' ||ch == '[' || ch == '{')
            {
                mystack.push(s.charAt(index));

            }
            else
            {
                if(mystack.isEmpty())
                {
                    result = false;
                    break;
                }


                if(ch == ')' && mystack.peek() != '(' ||
                   ch == ']' && mystack.peek() != '[' ||
                   ch == '}' && mystack.peek() != '{')
                {
                    result = false;
                    break;
                }

                mystack.pop();

            }
        }

        if(!mystack.isEmpty())
        {
            result = false;
        }


        return result;

    }
}