/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ethiopiancalendar3;

/**
 *
 * @author user
 */


import java.util.Scanner;
import java.time.LocalDate;

public class ECtoGC {
	/*
	 * 
	 * first check ethiopian leap or nor if leap apply the date the same for normal
	 * year
	 * 
	 * accept month in number, year in number, date in number
	 * 
	 * e.g check date 29, month 2, 2010
	 * 
	 * check the year 2010 leap or not
	 * 
	 * then since month is less than 4 add 7 year to find the year since the day is
	 * greater than 23 for the second month add( 29+ cuttoff)%30 then to get the
	 * date of Gregorian then increase the month by 1 i.e 2+1 =g.c month=emonth.equ
	 * for moth2 +1
	 * 
	 * e.g date 29 ,month 2,2010
	 * 
	 * date =(29+10)%30=9 month=gmnothequiv+1==>10+1=11 which means november year
	 * =2010+7=2017
	 * 
	 * 
	 */

	static int year;
	static int month;
	static int date;
	static int mFirstDay;
	static int mebacha;
	static int start;
	static int nDays;
	static int gdate;
	static int gmonth;
	static int gyear;

	static int ametAlem;
	static final int ametFeda = 5500;
        static boolean eleap=false;

	int eMonthnoDate[] = { 0, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 5 };
	int elMonthnoDate[] = { 0, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 30, 6 };
	int gMonthNoDate[] = { 0, 31, 29, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
	int lgMonthNoDate[] = { 0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31 };
	int add[] = { 0, 10, 10, 9, 9, 8, 7, 9, 8, 8, 7, 7, 6, 5 };// if ethiopian year is not leap days to be added
	int ladd[] = { 0, 11, 11, 10, 10, 9, 8, 9, 8, 8, 7, 7, 6, 5 };// if ethiopian year is leap days to be added
	int emonthequivalent[] = { 0, 5, 6, 7, 8, 9, 10, 11, 12, 13, 1, 2, 3, 4 };// gmonth 5=ethiopian month 1
	int gmonthequivalent[] = { 0, 9, 10, 11, 12, 1, 2, 3, 4, 5, 6, 7, 8, 9 };// gregorian month equivalent w/h means
																				// ethiopian month 1==g month 9

	/*ECtoGC(int gm, int gd, int gy) {

		gmonth=gm;
		gdate=gd;
		gyear=gy;
	}*/
	
	
	private static int getAmetAlem() {

		ametAlem = year + ametFeda;

		return ametAlem;
	}

	private static int getMteneRabete() {
		int metenerabete = getAmetAlem() % 4;

		return metenerabete;

	}

	void convert() {
		LocalDate converted = EthiopianDate.toGregorian(year, month, date);
		gdate = converted.getDayOfMonth();
		gmonth = converted.getMonthValue();
		gyear = converted.getYear();
		eleap = EthiopianDate.isLeapYear(year);
	}

	private void legacyConvert() {

		if ((getMteneRabete())== 3) {// which means it is leap year
                        eleap=true;
			if ((month == 1) && (date >= 1 && date <= 19)) {
				gyear = year + 7;
				gdate = date + 10;
				gmonth = gmonthequivalent[month];

			} else if ((month == 1) && (date >= 20 && date <= 30)) {
				gyear = year + 7;
				gdate = date + 10;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month + 1];
			}

			// for tikimt
			else if ((month == 2) && (date >= 1 && date <= 20)) {
				gyear = year + 7;
				gdate = date + 10;
				gmonth = gmonthequivalent[month];

			} else if ((month == 2) && (date >= 21 && date <= 30)) {
				gyear = year + 7;
				gdate = date + 10;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Hidar
			else if ((month == 3) && (date >= 1 && date <= 20)) {
				gyear = year + 7;
				gdate = date + 9;
				gmonth = gmonthequivalent[month];

			} else if ((month == 3) && (date >= 21 && date <= 30)) {
				gyear = year + 7;
				gdate = date + 9;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month + 1];
			}

			// for tahisas
			else if ((month == 4) && (date >= 1 && date <= 21)) {
				gyear = year + 7;
				gdate = date + 9;
				gmonth = gmonthequivalent[month];

			} else if ((month == 4) && (date >= 22 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 8;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Tire
			else if ((month == 5) && (date >= 1 && date <= 22)) {
				gyear = year + 8;
				gdate = date + 8;
				gmonth = gmonthequivalent[month];

			} else if ((month == 5) && (date >= 23 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 7;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Yekatit
			else if ((month == 6) && (date >= 1 && date <= 21)) {
				gyear = year + 8;
				gdate = date + 7;
				gmonth = gmonthequivalent[month];

			} else if ((month == 6) && (date >= 22 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 9;
				gdate = gdate % 29;
				gmonth = gmonthequivalent[month + 1];
			}

			// for megabit
			else if ((month == 7) && (date >= 1 && date <= 22)) {
				gyear = year + 8;
				gdate = date + 9;
				gmonth = gmonthequivalent[month];

			} else if ((month == 7) && (date >= 23 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 8;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Miyaziya
			else if ((month == 8) && (date >= 1 && date <= 22)) {
				gyear = year + 8;
				gdate = date + 8;
				gmonth = gmonthequivalent[month];

			} else if ((month == 8) && (date >= 22 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 8;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Genbot
			else if ((month == 9) && (date >= 1 && date <= 23)) {
				gyear = year + 8;
				gdate = date + 8;
				gmonth = gmonthequivalent[month];

			} else if ((month == 9) && (date >= 24 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 7;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			}
			// for Sene
			else if ((month == 10) && (date >= 1 && date <= 23)) {
				gyear = year + 8;
				gdate = date + 7;
				gmonth = gmonthequivalent[month];

			} else if ((month == 10) && (date >= 24 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 7;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Hamle
			else if ((month == 11) && (date >= 1 && date <= 24)) {
				gyear = year + 8;
				gdate = date + 7;
				gmonth = gmonthequivalent[month];

			} else if ((month == 11) && (date >= 25 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 6;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			}
			// for Nehase
			else if ((month == 12) && (date >= 1 && date <= 25)) {
				gyear = year + 8;
				gdate = date + 6;
				gmonth = gmonthequivalent[month];

			} else if ((month == 12) && (date >= 26 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 6;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			} else if ((month == 13) && (date >= 1 && date <= 6)) {
				gyear = year + 8;
				gdate = date + 5;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month];
			} else {
				///
			}
		}
		else if ((getMteneRabete())== 0) {// which means it is leap year

			if ((month == 1) && (date >= 1 && date <= 19)) {
				gyear = year + 7;
				gdate = date + 11;
				gmonth = gmonthequivalent[month];

			} else if ((month == 1) && (date >= 20 && date <= 30)) {
				gyear = year + 7;
				gdate = date + 11;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month + 1];
			}

			// for tikimt
			else if ((month == 2) && (date >= 1 && date <= 20)) {
				gyear = year + 7;
				gdate = date + 11;
				gmonth = gmonthequivalent[month];

			} else if ((month == 2) && (date >= 21 && date <= 30)) {
				gyear = year + 7;
				gdate = date + 10;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Hidar
			else if ((month == 3) && (date >= 1 && date <= 20)) {
				gyear = year + 7;
				gdate = date + 10;
				gmonth = gmonthequivalent[month];

			} else if ((month == 3) && (date >= 21 && date <= 30)) {
				gyear = year + 7;
				gdate = date + 10;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month + 1];
			}

			// for tahisas
			else if ((month == 4) && (date >= 1 && date <= 21)) {
				gyear = year + 7;
				gdate = date + 10;
				gmonth = gmonthequivalent[month];

			} else if ((month == 4) && (date >= 22 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 9;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Tire
			else if ((month == 5) && (date >= 1 && date <= 22)) {
				gyear = year + 8;
				gdate = date + 9;
				gmonth = gmonthequivalent[month];

			} else if ((month == 5) && (date >= 23 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 9;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Yekatit
			else if ((month == 6) && (date >= 1 && date <= 21)) {
				gyear = year + 8;
				gdate = date + 8;
				gmonth = gmonthequivalent[month];

			} else if ((month == 6) && (date >= 22 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 9;
				gdate = gdate % 29;
				gmonth = gmonthequivalent[month + 1];
			}

			// for megabit
			else if ((month == 7) && (date >= 1 && date <= 22)) {
				gyear = year + 8;
				gdate = date + 9;
				gmonth = gmonthequivalent[month];

			} else if ((month == 7) && (date >= 23 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 9;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Miyaziya
			else if ((month == 8) && (date >= 1 && date <= 22)) {
				gyear = year + 8;
				gdate = date + 8;
				gmonth = gmonthequivalent[month];

			} else if ((month == 8) && (date >= 22 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 8;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Genbot
			else if ((month == 9) && (date >= 1 && date <= 23)) {
				gyear = year + 8;
				gdate = date + 8;
				gmonth = gmonthequivalent[month];

			} else if ((month == 9) && (date >= 24 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 7;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			}
			// for Sene
			else if ((month == 10) && (date >= 1 && date <= 23)) {
				gyear = year + 8;
				gdate = date + 7;
				gmonth = gmonthequivalent[month];

			} else if ((month == 10) && (date >= 24 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 7;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Hamle
			else if ((month == 11) && (date >= 1 && date <= 24)) {
				gyear = year + 8;
				gdate = date + 7;
				gmonth = gmonthequivalent[month];

			} else if ((month == 11) && (date >= 25 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 6;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			}
			// for Nehase
			else if ((month == 12) && (date >= 1 && date <= 25)) {
				gyear = year + 8;
				gdate = date + 6;
				gmonth = gmonthequivalent[month];

			} else if ((month == 12) && (date >= 26 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 6;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			} else if ((month == 13) && (date >= 1 && date <= 5)) {
				gyear = year + 8;
				gdate = date + 5;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month];
			} 
		}
		
		else {// which means it is not leap year

			if ((month == 1) && (date >= 1 && date <= 19)) {
				gyear = year + 7;
				gdate = date + 10;
				gmonth = gmonthequivalent[month];

			} else if ((month == 1) && (date >= 20 && date <= 30)) {
				gyear = year + 7;
				gdate = date + 10;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month + 1];
			}

			// for tikimt
			else if ((month == 2) && (date >= 1 && date <= 20)) {
				gyear = year + 7;
				gdate = date + 10;
				gmonth = gmonthequivalent[month];

			} else if ((month == 2) && (date >= 21 && date <= 30)) {
				gyear = year + 7;
				gdate = date + 9;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Hidar
			else if ((month == 3) && (date >= 1 && date <= 20)) {
				gyear = year + 7;
				gdate = date + 9;
				gmonth = gmonthequivalent[month];

			} else if ((month == 3) && (date >= 21 && date <= 30)) {
				gyear = year + 7;
				gdate = date + 9;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month + 1];
			}

			// for tahisas
			else if ((month == 4) && (date >= 1 && date <= 21)) {
				gyear = year + 7;
				gdate = date + 9;
				gmonth = gmonthequivalent[month];

			} else if ((month == 4) && (date >= 22 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 8;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Tire
			else if ((month == 5) && (date >= 1 && date <= 22)) {
				gyear = year + 8;
				gdate = date + 8;
				gmonth = gmonthequivalent[month];

			} else if ((month == 5) && (date >= 23 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 7;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Yekatit
			else if ((month == 6) && (date >= 1 && date <= 21)) {
				gyear = year + 8;
				gdate = date + 7;
				gmonth = gmonthequivalent[month];

			} else if ((month == 6) && (date >= 22 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 9;
				gdate = gdate % 28;
				gmonth = gmonthequivalent[month + 1];
			}

			// for megabit
			else if ((month == 7) && (date >= 1 && date <= 22)) {
				gyear = year + 8;
				gdate = date + 9;
				gmonth = gmonthequivalent[month];

			} else if ((month == 7) && (date >= 23 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 8;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Miyaziya
			else if ((month == 8) && (date >= 1 && date <= 22)) {
				gyear = year + 8;
				gdate = date + 8;
				gmonth = gmonthequivalent[month];

			} else if ((month == 8) && (date >= 22 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 8;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Genbot
			else if ((month == 9) && (date >= 1 && date <= 23)) {
				gyear = year + 8;
				gdate = date + 8;
				gmonth = gmonthequivalent[month];

			} else if ((month == 9) && (date >= 24 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 7;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			}
			// for Sene
			else if ((month == 10) && (date >= 1 && date <= 23)) {
				gyear = year + 8;
				gdate = date + 7;
				gmonth = gmonthequivalent[month];

			} else if ((month == 10) && (date >= 24 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 7;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month + 1];
			}

			// for Hamle
			else if ((month == 11) && (date >= 1 && date <= 24)) {
				gyear = year + 8;
				gdate = date + 7;
				gmonth = gmonthequivalent[month];

			} else if ((month == 11) && (date >= 25 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 6;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			}
			// for Nehase
			else if ((month == 12) && (date >= 1 && date <= 25)) {
				gyear = year + 8;
				gdate = date + 6;
				gmonth = gmonthequivalent[month];

			} else if ((month == 12) && (date >= 26 && date <= 30)) {
				gyear = year + 8;
				gdate = date + 6;
				gdate = gdate % 31;
				gmonth = gmonthequivalent[month + 1];
			} 
			//pagume
			else if ((month == 13) && (date >= 1 && date <= 5)) {
				gyear = year + 8;
				gdate = date + 5;
				gdate = gdate % 30;
				gmonth = gmonthequivalent[month];
			} else {
				///
			}

		}

	}

	protected int getGDate() {
		return gdate;
	}

	protected int getGmonth() {
		return gmonth;
	}

	protected int getGYear() {
		return gyear;
	}

	public static void ECtoGCmain(int dat,int mnth,int yer) {

		ECtoGC eg = new ECtoGC();

		
		date = dat;		
		month = mnth;		
		year = yer;		
		eg.convert();
		
	}
}