/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ethiopiancalendar3;

import java.util.Calendar;
import java.util.GregorianCalendar;

/**
 *
 * @author user
 */
public class CurrentDate {
    
    static int month;
    static int year;
    static int date;
    
    public CurrentDate(){
         GregorianCalendar gcal = new GregorianCalendar();
   
        int gmonth = gcal.get(Calendar.MONTH) + 1;
        int gdate = gcal.get(Calendar.DATE);
        int gyear = gcal.get(Calendar.YEAR);

        
        GCtoEC c1 = new GCtoEC(gmonth, gdate, gyear);
        c1.convert();

        month = c1.getEMonth();
        year = c1.getEYear();
        date = c1.getEDate();
    }
    
    static void setCDate(int det){
        date=det;
    }
    static void setCMonth(int mnth){
        month=mnth;
    }
    static void setCYear(int yer){
        year=yer;
    }
    static int getCDate(){
       return date;
    }
    static int getCMonth(){
        return month;
    }
    static int getCYear(){
        return year;
    }

    void previousMonth() {
        month--;
    }
    
    
}
