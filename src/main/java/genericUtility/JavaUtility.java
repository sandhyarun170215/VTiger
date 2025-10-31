package genericUtility;



import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

/**
 * THis is a utility class which contains the functionality from JAVA library
 * @author GFGC
 *@version 25-09-30
 */

public class JavaUtility {
	
	/**
	 * This is a generic method to fetch Calendar details for the given pattern
	 * @param pattern
	 * @return
	 */
	public String getCalenderDetails(String pattern)
	{
		Calendar cal = Calendar.getInstance();
		Date d = cal.getTime();
		SimpleDateFormat sdf = new SimpleDateFormat(pattern);
		String value = sdf.format(d);
		return value;
	}
	
	/**
	 * This is generic method to generate random numbers
	 * @param bound
	 * @return
	 */
	
	public int generateRandom(int bound)
	{
		Random r = new Random();
		int value = r.nextInt(bound);
		return value;
	}

}
