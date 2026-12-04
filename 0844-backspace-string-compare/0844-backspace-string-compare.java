class Solution {
    public boolean backspaceCompare(String s, String t) 
    {  
        Stack<Character> mystack = new Stack<>();
        Stack<Character> mystack2 = new Stack<>();
        Stack<Character> temp = new Stack<>();
        boolean result = true;

        for(int index = 0; index < s.length(); index = index + 1)
        {
            char ch = s.charAt(index);

            if(!mystack.isEmpty())
            {
                if(ch == '#')
                {
                    mystack.pop();
                }
                else if(ch != '#')
                {
                    mystack.push(ch);
                }
            }
            else
            {
                if(ch != '#')
                {
                    mystack.push(ch);
                }
            }
        }

        for(int j = 0; j < t.length(); j = j + 1)
        {
            char ch = t.charAt(j);

            if(!mystack2.isEmpty())
            {
                if(ch == '#')
                {
                    mystack2.pop();
                }
                else if(ch != '#')
                {
                    mystack2.push(ch);
                }
            }
            else
            {
                if(ch != '#')
                {
                    mystack2.push(ch);
                }
            }
        }

        for(int k = mystack.size() - 1; k > -1; k = k - 1)
        {
            temp.push(mystack.pop());
        }

        StringBuilder sb = new StringBuilder();

        for(int l = temp.size() - 1; l > -1; l = l - 1)
        {
            sb.append(temp.pop());
        }

        // while(!temp.isEmpty())
        // {
        //     temp.pop();
        // }

        for(int z = mystack2.size() - 1; z > -1; z = z - 1)
        {
            temp.push(mystack2.pop());
        }

        StringBuilder sb2 = new StringBuilder();

        for(int i = temp.size() - 1; i > -1; i = i - 1)
        {
            sb2.append(temp.pop());
        }

        String S1 = sb.toString();
        String S2 = sb2.toString();

        if(S1.equals(S2))
        {
            result = true;
        }
        else
        {
            result = false;
        }

        return result;

    }
}