package IntPract;

public class palindrome {

	public static void main(String[] args) {
			
		String s = "Madam";
		
		String ors = s;
		
		String rev = " ";
		
	
		
		for(int i=s.length()-1; i>=0; i--)
		{
			rev = rev + s.charAt(i);
		}
		
		System.out.println(rev);
		
		if(ors == rev)
		{
			System.out.println(ors+ " is palindrome");
		}
	
	}
	

}
