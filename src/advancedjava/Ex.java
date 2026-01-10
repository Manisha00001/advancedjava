package advancedjava;
import java.util.HashMap;
import java.util.Map;
public class Ex {
	public static void main(String[] args)
	{
HashMap<Character,Integer> hm = new HashMap<>();
hm.put('H',34);
hm.put('V',23);
for(char ch:hm.keySet())
{
	System.out.println(ch);
}
for(Integer ch1:hm.values())
{
	System.out.println(ch1);
}
for(Map.Entry<Character, Integer> it:hm.entrySet())
{
	System.out.println(it);
}
	}
}
