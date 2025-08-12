package ArrayListProg;

import java.util.ArrayList;

public class SimpleChache {

	
	public static void main(String[] args) {
		
		
		
     ArrayList<String> cachedItems=new ArrayList<>();
     final int CHACE_LIMIT = 5;
     
     
     public void addItemsToChace(String item)
     
     {
    	 if(cachedItems.size()>= CHACE_LIMIT)
    	 {
    		 cachedItems.remove(0);//remove oldest
    		 
    	 }
    	
    		 cachedItems.add(item);
    	 System.out.println("added to cache"  +  item + "current cache "+ cachedItems);
    	 
     }
	
	
     
     public static void main(String[] args) {
    	 
    	 
    	 
    	 SimpleChache simpleChache =new SimpleChache();
    	 
    	 
    	 
    	 
    	 simpleChache.addItemsToChace("data1");
    	 simpleChache.addItemsToChace("data2");
    	 simpleChache.addItemsToChace("data3");
    	 
     }
		
	}
	
	
	
	
	
	
	
	
	
	
	
