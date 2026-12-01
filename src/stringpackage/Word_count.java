








package stringpackage;

public class Word_count {

	public static void main(String[] args) 
//	4. String sentence = "Java is simple and easy to learn"; 
//	  Count the number of words in the sentence.
	{
		String res="Java is simple and easy to learn";
		String ar[]=res.split(" ");
		for(String c:ar)
		{
			System.out.println(c);
		}
		
		System.out.println("The number of words: "+ar.length);

	}

}
