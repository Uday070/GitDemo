package seleniumdemo;

public class Code {

	public static void main(String[] args) {
		
		String word = "God";
		
		for (int i=0; i<word.length();i++) {
			char word1 = word.charAt(i);
			String Sub = word.substring(0,i) + word.substring(i+1);
			System.out.println(word1+Sub);
		}
		

	}

}
