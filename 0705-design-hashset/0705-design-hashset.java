class MyHashSet {

    boolean [] set = new boolean[1000000 + 1];

    public MyHashSet() 
    {

    }
    
    public void add(int key) 
    {
        
        set[key] = true;

    }
    
    public void remove(int key) 
    {
        if(set[key] == true)
        {
            set[key] = false;
        }
    }
    
    public boolean contains(int key) 
    {
        boolean result = true;

        if(set[key] == false)
        {
            result = false;
        }

        return result;
    }
}

/**
 * Your MyHashSet object will be instantiated and called as such:
 * MyHashSet obj = new MyHashSet();
 * obj.add(key);
 * obj.remove(key);
 * boolean param_3 = obj.contains(key);
 */