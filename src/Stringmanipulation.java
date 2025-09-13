
public class Stringmanipulation {

	public static void main(String[] args) {
	     String originalString = "Capgemini2025process";
	        String convertedString = convertString(originalString);
	        System.out.println(convertedString);
	    }
	    
	    public static String convertString(String original) {
	        StringBuilder stringBuilder = new StringBuilder();
	        
	        // Append "Capgemin"
	        stringBuilder.append(original.substring(0, 8));
	        
	        // Append "i"
	        stringBuilder.append("i");
	        
	        // Append "process"
	        stringBuilder.append(original.substring(8, 15));
	        
	        // Append "2025"
	        stringBuilder.append("2025");
	        
	        return stringBuilder.toString();

	}

}
