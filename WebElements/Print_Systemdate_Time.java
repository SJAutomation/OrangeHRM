package WebElements;

import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

public class Print_Systemdate_Time {

	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 // here we are only capturing current date, which you can use for your automated scripts.
		//DateFormat dateFormat = new SimpleDateFormat("dd");
		
		 DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy");
		 
		 //get current date time with Date()
		 Date date = new Date();
		 
		 // Now format the date
		 String date1= dateFormat.format(date);
		 
		 System.out.println(date1);

	}

}
