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
public class EthioBeal {

    static int aa;// amete alem
    static int eMonth;
    static int metkee;
    static int tewsak;
    static int mebaja;
    static int nenwMonth;
    static int year;
    static int tinsaeMonth;
     static int tinsaeDate;
    static int sekletMonth;
     static int sekletDate;
     static int genaDate;

     
   // String ethioMonth[] = {" ", "Meskerem", "Tikemet", "Hidar", "Tahisas", "Tir", "Yekatit", "Megabit", "Miyaziya", "Ginbot", "Sena", "Hamle", "Nehase", "Pagume"};
 String ethioMonth[] = {" ", "መስከረም", "ጥቅምት", "ህዳር", "ታህሳስ", "ጥር", "የካቲት", "መጋቢት", "ሚያዚያ", "ግንቦት", "ሰኔ", "ሐምሌ", "ነሐሴ", "ጳጉሜ"};
   
    public static int getWonber() {

        int wonber = aa % 19 - 1;// aa%neuskemer(19)-1

        return wonber;

    }

    public static int getMetkee() {

        metkee = (getWonber() * 19) % 30; // (wonber*tinte metkee(19))%30

        return metkee;
    }

    public static int getMetkeMonth() {

        // metekee ke 14 kanese beale meteke be Tikimit(month=2 yewelal)
        // metekee ke 14 kebeletee beale meteke be meskerem(month=1 yewelal)
        if (getMetkee() > 14) {
            eMonth = 1;
        } else {
            eMonth = 2;
        }

        return eMonth;
    }

    public int getMebajaHamer() {

        mebaja = getMetkee() + tewsak;// you should calculate metekee time
        if (mebaja > 30) {
            mebaja = mebaja % 30;
        } else {
            mebaja = getMetkee() + tewsak;
        }
        return mebaja;
    }

    public String getMeskel() {
        int meskel = 17;
        int month = 1;

        return ethioMonth[1] + " " + meskel + " " + " " + year;
    }

    public String getZemenMelewocha() {
        int enkutatash = 1;
        int month = 1;
        String elet;
        int mebacha = (aa + getMteneRabete()) % 7;
        if (mebacha == 0) {
            elet = "ሰኞ";
        } else if (mebacha == 1) {
            elet = "ማክሰኞ";
        } else if (mebacha == 2) {
            elet = "እሮብ";
        } else if (mebacha == 3) {
            elet = "ሐሙስ";
        } else if (mebacha == 4) {
            elet = "አርብ";
        } else if (mebacha == 5) {
            elet = "ቅዳሜ";
        } else {
            elet = "እሁድ";
        }

        return elet + " " + ethioMonth[month] + " 1, " + year;
    }

    public String TsomeNebiyat() {//tsome lidet
        int leaptst = aa % 4;
        if (leaptst == 0) {
            return ethioMonth[3] + " 15, " + year;
        } else {
            return ethioMonth[3] + " 16, " + year;
        }
    }

    public String getGena() {
        int leaptst = aa % 4;
        if (leaptst == 0) {
            genaDate=28;
            return ethioMonth[4] + " 28, " + year;
        } else {
            genaDate=29;
            return ethioMonth[4] + " 29, " + year;
        }
    }

    public int getGenaDate(){
        return genaDate;
    }
    public String getTimket() {

        int month = 5;
        return ethioMonth[month] + " 11, " + year;
    }

    public String getTsomeFilseta() {
        return ethioMonth[12] + " 1 " + year;
    }

    public int getNenewMonth() {
        if (getMetkee() >= 14) {
            if ((getMetkee() + tewsak) > 30) {
                nenwMonth = 6;
            } else {
                nenwMonth = 5;
            }
        }
        if (getMetkee() > 0 && getMetkee() < 14) {
            nenwMonth = 6;
        }
        if (getMetkee() == 0) {
            nenwMonth = 6;
        }

        return nenwMonth;
    }

    public String getNenewStart() {/// here i should put the logic for nenew to find on which month it is started

        int nenew = mebaja + 0;

        return ethioMonth[getNenewMonth()] + " " + nenew;
    }

    private static int getMteneRabete() {
        int metenerabete = aa / 4;

        return metenerabete;

    }

    public String getKudadeStart() {

        int kudade = mebaja + 14;
        int month = nenwMonth;
        if (kudade > 30) {
            kudade = kudade % 30;
            month = month + 1;
            return ethioMonth[month] + " " + kudade;
        } else {
            return ethioMonth[month] + " " + kudade;
        }
    }

    public String getDebreZeyitStart() {

        int debreZeyit = mebaja + 11;
        int month = nenwMonth + 1;
        if (debreZeyit > 30) {
            debreZeyit = debreZeyit % 30;
            month = month + 1;
            return ethioMonth[month] + " " + debreZeyit;
        } else {

            return ethioMonth[month] + " " + debreZeyit;
        }
    }

    public String getHosaena() {

        int hosaena = mebaja + 2;
        int month = nenwMonth + 2;
        if (hosaena > 30) {
            hosaena = hosaena % 30;
            month = month + 1;

            return ethioMonth[month] + " " + hosaena;
        } else {
            return ethioMonth[month] + " " + hosaena;
        }
    }

    public String getSekelet() {

        int seklet = mebaja + 7;
        int month = nenwMonth + 2;
        if (seklet > 30) {
            seklet = seklet % 30;
             sekletDate=seklet;
            month = month + 1;
            sekletMonth=month;
            return ethioMonth[month] + " " + seklet;
        } else {
            seklet = mebaja + 7;
            sekletMonth=month;
            sekletDate=seklet;
            return ethioMonth[month] + " " + seklet;
        }
    }

    public int getSekletMonth(){
        return sekletMonth;
    }
    public int getSekletDate(){
        return sekletDate;
    }
    
    public String getTinsae() {

        int tinsae = mebaja + 9;
        int month = nenwMonth + 2;
        if (tinsae > 30) {
            tinsae = tinsae % 30;
            tinsaeDate=tinsae;
            month = month + 1;
            tinsaeMonth=month;
            return ethioMonth[month] + " " + tinsae;
        } else {
            tinsaeMonth=month;
            tinsae = mebaja + 9;
            tinsaeDate=tinsae;
            return ethioMonth[month] + " " + tinsae;
        }
    }
    public int getTinsaeMonth(){
        return tinsaeMonth;
    }
    public int getTinsaeDate(){
        return tinsaeDate;
    }
    public String getRekebeKahinat() {

        int rKahinat = mebaja + 3;
        int month = nenwMonth + 3;
        if (rKahinat > 30) {

            rKahinat = rKahinat % 30;
            month = month + 1;
            return ethioMonth[month] + " " + rKahinat;
        } else {

            return ethioMonth[month] + " " + rKahinat;
        }
    }

    public String getErget() {

        int erget = mebaja + 18;
        int month = nenwMonth + 3;
        if (erget > 30) {
            erget = erget % 30;
            month = month + 1;
            return ethioMonth[month] + " " + erget;
        } else {
            return ethioMonth[month] + " " + erget;
        }
    }

    public String getPeraklitos() {

        int peraklitos = mebaja + 28;
        int month = nenwMonth + 3;
        if (peraklitos > 30) {
            peraklitos = peraklitos % 30;
            month = month + 1;
            return ethioMonth[month] + " " + peraklitos;
        } else {

            return ethioMonth[month] + " " + peraklitos;
        }
    }

    public String getTsomeHawariat() {

        int tHawariat = mebaja + 29;
        int month = nenwMonth + 3;
        if (tHawariat > 30) {
            tHawariat = tHawariat % 30;
            month = month + 1;

            return ethioMonth[month] + " " + tHawariat;
        } else {
            return ethioMonth[month] + " " + tHawariat;
        }
    }

    public String getTsomeDihinet() {

        int tDehinet = mebaja + 1;
        int month = nenwMonth + 4;
        if (tDehinet > 30) {
            tDehinet = tDehinet % 30;

            month = month + 1;
            return ethioMonth[month] + " " + tDehinet;
        } else {

            return ethioMonth[month] + " " + tDehinet;
        }
    }

    public static void EthioBealmain(int yer) {

        year = yer;
        aa = 5500 + year;

        Tewsak tsk = new Tewsak(getMetkee(), getMetkeMonth(), year);
        tewsak = tsk.getEletTewsak();
        EthioBeal eb = new EthioBeal();
        getWonber();
        getMetkee();
        eb.getMebajaHamer();

    }

}
