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
public class Tewsak {

    /*
	 * in this class we find the day  of meteke for the specified month and year 
	 * 
	 * 
	 * 
     */
    int metkee;
    static int month; //current month
    static int year;
    static int ametAlem;
    static int mebacha;
    static final int ametFeda = 5500;
    static int start;
    static int mFirstDay;

    public Tewsak(int metkee, int month1, int year1) {
        this.metkee = metkee;
        month = month1;
        year = year1;
    }

    protected static int getAmetAlem() {

        ametAlem = year + ametFeda;

        return ametAlem;
    }

    private static int getMebacha() {
        mebacha = (getAmetAlem() + getMteneRabete()) % 7;

        return mebacha;

    }

    private static int getMteneRabete() {
        int metenerabete = getAmetAlem() / 4;

        return metenerabete;

    }

    private static int getMonthFirstDay() {

        if (month == 1) {
            mFirstDay = getMebacha() + 0;
            start = mFirstDay % 7;

        } else if (month == 2) {
            mFirstDay = getMebacha() + 2;
            start = mFirstDay % 7;

        } else if (month == 3) {
            mFirstDay = getMebacha() + 4;
            start = mFirstDay % 7;

        } else if (month == 4) {
            mFirstDay = getMebacha() + 6;
            start = mFirstDay % 7;

        } else if (month == 5) {
            mFirstDay = getMebacha() + 8;
            start = mFirstDay % 7;

        } else if (month == 6) {
            mFirstDay = getMebacha() + 10;
            start = mFirstDay % 7;

        } else if (month == 7) {
            mFirstDay = getMebacha() + 12;
            start = mFirstDay % 7;

        } else if (month == 8) {
            mFirstDay = getMebacha() + 14;
            start = mFirstDay % 7;

        } else if (month == 9) {
            mFirstDay = getMebacha() + 16;
            start = mFirstDay % 7;

        } else if (month == 10) {
            mFirstDay = getMebacha() + 18;
            start = mFirstDay % 7;

        } else if (month == 11) {
            mFirstDay = getMebacha() + 20;
            start = mFirstDay % 7;

        } else if (month == 12) {
            mFirstDay = getMebacha() + 22;
            start = mFirstDay % 7;

        } else if (month == 13) {
            mFirstDay = getMebacha() + 24;
            start = mFirstDay % 7;

        }
        return start;

    }

    public int getEletTewsak() {

        /*int eMonth;
		int year;
		// metekee ke 14 kanese beale meteke be Tikimit(month=2 yewelal)
		// metekee ke 14 kebeletee beale meteke be meskerem(month=1 yewelal)
		
		if(getMetkee()>14) {
			 eMonth=1;
		}
		else {
			eMonth=2;
		}
	
		Tewsak tsk=new Tewsak(getMetkee(),eMonth,year);//
         */
        int tsk = EthioBeal.getMetkee() + getMonthFirstDay();// to find the tewsak of the day
        tsk = tsk % 7 - 1;

        if (tsk == 0) {
            return 6;
        } else if (tsk == 1) {
            return 5;
        } else if (tsk == 2) {
            return 4;
        } else if (tsk == 3) {
            return 3;
        } else if (tsk == 4) {
            return 2;
        } else if (tsk == 5) {
            return 8;
        } else {
            return 7; //if it is sunday
        }

    }

}
