package inter_1;

import java.util.*;

public class Demo {

	public static void main(String[] args) {
		String Str = "My name is Dashwath";
		String rev="";
		int count=0;
		Str=Str.toLowerCase();
		
		
		
		Map<Character,Integer> map=new HashMap<>();
		
		for (int i =Str.length()-1;i>=0; i--) {
		
			rev+=Str.charAt(i);
			char ch=Str.charAt(i);
			if(map.containsKey(ch))
			{
				map.put(ch, map.get(ch)+1);
			}
			else {
				map.put(ch, 1);
			}
			if(ch!=' ')
			{
				count++;
			}
			
		}
		System.out.println("count of given string ");
		System.out.println(count);
		System.out.println();
		
		System.out.println("reversed string==> "+rev);
		System.out.println();
		
		for(Map.Entry<Character,Integer> entry:map.entrySet())
		{
			if(entry.getValue()==1)
			{
				System.out.println("least nunber of occurance");
				System.out.println(entry.getKey()+ "====>"+entry.getValue());
			}
		}
		
		

	}

}
