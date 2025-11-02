package WebElements;

public class StringOP {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		String str="Welcome To Sel ";
		/*String str1=str.concat("To Selenium");
		System.out.println("Concate str: "+str1);
		String replacedstr=str.replace(str, "Welcome to java");
		System.out.println("Replaced str is:  "+replacedstr);
		
		*/
		String  substr=str.substring(0).replace('T', 't');
		System.out.println("Sub str is:  "+substr);
	}

}
