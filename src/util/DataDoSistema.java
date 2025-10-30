
package util;

import java.time.LocalDate;
/**
 *
 * @auth+or Julius Rapha
 */
public class DataDoSistema {
    
    private static final LocalDate DATA = LocalDate.now();
    private static final int DAY = DATA.getDayOfMonth();
    private static final int MONTH = DATA.getMonthValue();
    private static final int YEAR = DATA.getYear();
        
    public static int getDay() {    
        return DAY;
    }     
    
    public static int getMonth() {
        return MONTH;
    }
    
    public static int getYear() {
        return YEAR;
    }
    
    public String getDate() {
        return ""+DAY+"/"+MONTH+"/"+YEAR;
    }
}