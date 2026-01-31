package practices;

public class ReverseString {

	public static void main(String[] args) {
		
		 
        String S = "VINOD"; 
        String R = "";
        char ch;
        

        for (int i = 0; i < S.length(); i++) {
          	
          	// extracts each character
            ch = S.charAt(i);
            
            System.out.println("Char : " +ch);
          
          	// adds each character in
            // front of the existing string
            R =  ch + R; 
        }
      
        System.out.println(R);
		
	}
}
