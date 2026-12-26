package ethiopiancalendar3;

import java.util.HashMap;
import java.util.Map;
import java.util.prefs.Preferences;

final class AppLanguage {
    enum Language {
        AMHARIC("አማርኛ"),
        ENGLISH("English"),
        AFAAN_OROMO("Afaan Oromoo"),
        TIGRIGNA("ትግርኛ"),
        SOMALI("Soomaali");

        private final String displayName;

        Language(String displayName) {
            this.displayName = displayName;
        }

        @Override
        public String toString() {
            return displayName;
        }
    }

    private static final Preferences PREFERENCES = Preferences.userNodeForPackage(AppLanguage.class);
    private static final Map<String, String[]> TEXT = new HashMap<>();
    private static Language selected = loadLanguage();
    private static final String ENGLISH_HELP_TEXT =
            "CALENDAR\nUse ‹ and › to move between months and « and » to move between years. Monthly holidays appear beside the calendar.\n\n"
                    + "DATE CONVERTER\nChoose a conversion direction, select or enter the month, day, and year, then press Convert.\n\n"
                    + "HOLIDAYS AND FASTS\nChoose This year for the current Ethiopian year. Choose Choose year to enter another year. Islamic observance dates are approximate.\n\n"
                    + "TASKS\nSelect Add or double-click blank list space. Enter a name, details, Ethiopian start/end dates, end time, and status. Select a task and choose Edit or Delete; double-click a task to edit it. Export saves a UTF-8 CSV and can filter by date range. Deadline reminders apply to In progress tasks. Tasks are kept for this app session only.\n\n"
                    + "SETTINGS\nUse the gear menu to choose a color scheme or language. The title-bar buttons minimize, maximize/restore, and close the app.";

    static {
        add("የኢትዮጵያ ቀን መቁጠሪያ", "Ethiopian Calendar", "Kaalaandarii Itoophiyaa", "መቁጸሪ ዕለታት ኢትዮጵያ", "Jadwalka Itoobiya");
        add("ቀን መቁጠሪያ", "Calendar", "Kalendarii", "መቁጸሪ ዕለታት", "Jadwalka taariikhda");
        add("ቀን መቀየሪያ", "Date converter", "Jijjiirraa guyyaa", "መቀየሪ ዕለት", "Beddelaha taariikhda");
        add("በዓላትና አጽዋማት", "Holidays and fasts", "Ayyaana fi sooma", "በዓላትን ጾማትን", "Ciidaha iyo soonka");
        add("ስራ", "Tasks", "Hojii", "ስራሕ", "Hawlaha");
        add("የዚህ ዓመት", "This year", "Bara kana", "ናይዚ ዓመት", "Sanadkan");
        add("ዓመት ይምረጡ", "Choose year", "Bara filadhu", "ዓመት ምረጽ", "Dooro sannad");
        add("ከኢትዮጵያ ወደ ግሪጎሪያን", "Ethiopian to Gregorian", "Itoophiyaa irraa gara Giriigooriyaan", "ካብ ኢትዮጵያ ናብ ጎርጎርዮሳዊ", "Itoobiya ilaa Miilaadi");
        add("ከግሪጎሪያን ወደ ኢትዮጵያ", "Gregorian to Ethiopian", "Giriigooriyaan irraa gara Itoophiyaa", "ካብ ጎርጎርዮሳዊ ናብ ኢትዮጵያ", "Miilaadi ilaa Itoobiya");
        add("ወር", "Month", "Ji'a", "ወርሒ", "Bil");
        add("ቀን", "Day", "Guyyaa", "ዕለት", "Maalin");
        add("ዓመት", "Year", "Bara", "ዓመት", "Sannad");
        add("ይለውጡ", "Convert", "Jijjiiri", "ቀይር", "Beddel");
        add("አሳይ", "Show", "Agarsiisi", "ኣርኢ", "Muuji");
        add("የኢትዮጵያ ቀን ይምረጡ/ያስገቡ", "Select or enter an Ethiopian date", "Guyyaa Itoophiyaa filadhu ykn galchi", "ዕለት ኢትዮጵያ ምረጽ ወይ ኣእቱ", "Dooro ama geli taariikhda Itoobiya");
        add("የግሪጎሪያን ቀን ይምረጡ/ያስገቡ", "Select or enter a Gregorian date", "Guyyaa Giriigooriyaan filadhu ykn galchi", "ዕለት ጎርጎርዮሳዊ ምረጽ ወይ ኣእቱ", "Dooro ama geli taariikhda Miilaadiga");
        add("ወደ ግሪጎሪያን", "To Gregorian", "Gara Giriigooriyaan", "ናብ ጎርጎርዮሳዊ", "U beddel Miilaadi");
        add("ወደ ኢትዮጵያ", "To Ethiopian", "Gara Itoophiyaa", "ናብ ኢትዮጵያ", "U beddel Itoobiya");
        add("አክል", "Add", "Dabaluu", "ወስኽ", "Ku dar");
        add("አርም", "Edit", "Gulaali", "ኣስተኻኽል", "Wax ka beddel");
        add("ሰርዝ", "Delete", "Haqi", "ሰርዝ", "Tirtir");
        add("አውጣ", "Export", "Alergi", "ለኣኽ", "Dhoofin");
        add("የስራ ስም", "Task name", "Maqaa hojii", "ስም ስራሕ", "Magaca hawsha");
        add("የስራ ዝርዝር", "Task details", "Ibsa hojii", "ዝርዝር ስራሕ", "Faahfaahinta hawsha");
        add("የመጀመሪያ ቀን", "Start date", "Guyyaa jalqabaa", "ዕለት መጀመርታ", "Taariikhda bilowga");
        add("የመጨረሻ ቀን", "End date", "Guyyaa xumuraa", "ዕለት መወዳእታ", "Taariikhda dhammaadka");
        add("የመጨረሻ ሰዓት", "End time", "Yeroo xumuraa", "ሰዓት መወዳእታ", "Waqtiga dhammaadka");
        add("ሁኔታ", "Status", "Haala", "ኩነታት", "Xaaladda");
        add("ቀን ይምረጡ", "Choose date", "Guyyaa filadhu", "ዕለት ምረጽ", "Dooro taariikh");
        add("ይምረጡ", "Choose", "Filadhu", "ምረጽ", "Dooro");
        add("ማንኛውም ቀን", "Any date", "Guyyaa kamiyyuu", "ዝኾነ ዕለት", "Taariikh kasta");
        add("የመጀመሪያ ቀን (አማራጭ)", "From date (optional)", "Guyyaa jalqabaa (dirqama miti)", "ካብ ዕለት (ኣማራጺ)", "Taariikhda laga bilaabo (ikhtiyaari)");
        add("የመጨረሻ ቀን (አማራጭ)", "To date (optional)", "Hanga guyyaa (dirqama miti)", "ክሳብ ዕለት (ኣማራጺ)", "Ilaa taariikhda (ikhtiyaari)");
        add("በመስራት ላይ", "In progress", "Hojjetamaa jira", "ይስራሕ ኣሎ", "Socda");
        add("ተጠናቋል", "Finished", "Xumurame", "ተዛዚሙ", "Dhammaaday");
        add("ተሰርዟል", "Canceled", "Haqame", "ተሰሪዙ", "La joojiyay");
        add("ቅንብሮች እና የቀለም ገጽታ", "Settings and color scheme", "Qindaa'inaafi halluu", "ቅጥዒን ሕብርን", "Dejinta iyo muuqaalka");
        add("የቀለም ገጽታ", "Color scheme", "Halluu", "ሕብሪ", "Muuqaalka");
        add("ቋንቋ", "Language", "Afaan", "ቋንቋ", "Luqad");
        add("ዓ.ም", "E.C.", "E.C.", "E.C.", "E.C.");
        add("Help", "Help", "Gargaarsa", "ሓገዝ", "Caawimaad");
        add("About", "About", "Waa'ee", "ብዛዕባ", "Ku saabsan");
        add("ዝጋ", "Close", "Cufi", "ዕጸው", "Xir");
        add("አሳንስ", "Minimize", "Xiqqeessi", "ኣንእስ", "Yaree");
        add("አሳድግ", "Maximize", "Guddisi", "ዓቢ", "Weynee");
        add("መልስ", "Restore", "Deebisi", "መልስ", "Soo celi");
        add("ከዚህ በፊት ያለው ወር", "Previous month", "Ji'a darbe", "ዝሓለፈ ወርሒ", "Bishii hore");
        add("ቀጣይ ወር", "Next month", "Ji'a itti aanu", "ዝቕጽል ወርሒ", "Bisha xigta");
        add("ከዚህ በፊት ያለው ዓመት", "Previous year", "Bara darbe", "ዝሓለፈ ዓመት", "Sannadkii hore");
        add("ቀጣይ ዓመት", "Next year", "Bara itti aanu", "ዝቕጽል ዓመት", "Sannadka xiga");
        add("ሰርዝ", "Cancel", "Dhiisi", "ሰርዝ", "Jooji");
        add("የኢትዮጵያ ቀን ይምረጡ", "Choose Ethiopian date", "Guyyaa Itoophiyaa filadhu", "ዕለት ኢትዮጵያ ምረጽ", "Dooro taariikhda Itoobiya");
        add("የመጨረሻ ቀን ማስታወሻ", "Deadline reminder", "Yaadachiisa yeroo xumuraa", "መዘኻኸሪ ግዜ", "Xusuusin kama dambays ah");
        add("የመጨረሻ ቀን ደርሷል: ", "Deadline reached: ", "Yeroon xumuraa ga'e: ", "ግዜ መወዳእታ በጺሑ: ", "Waqtiga kama dambaysta ah: ");
        add("ስራዎች በትክክል ወጥተዋል።", "Tasks exported successfully.", "Hojiiwwan alergaman.", "ስራሕ ተላኢኹ።", "Hawlaha waa la dhoofiyay.");
        add("ማውጣት አልተሳካም", "Export failed", "Alergiin hin milkoofne", "ምልኣኽ ኣይተዓወተን", "Dhoofintu way fashilantay");
        add("ስራ ጨምር", "Add task", "Hojii dabaluu", "ስራሕ ወስኽ", "Ku dar hawl");
        add("ስራ አርም", "Edit task", "Hojii gulaaluu", "ስራሕ ኣስተኻኽል", "Wax ka beddel hawsha");
        add("ስራ ሰርዝ", "Delete task", "Hojii haqi", "ስራሕ ሰርዝ", "Tirtir hawsha");
        add("ስራ ስም ያስፈልጋል", "Task required", "Maqaan hojii barbaachisa", "ስም ስራሕ የድሊ", "Magaca hawsha waa loo baahan yahay");
        add("የቀን ክልል ስህተት", "Invalid date range", "Hanga guyyaa sirrii miti", "ዘይቅኑዕ ክልል ዕለት", "Xadka taariikhda ma saxna");
        add("የመጀመሪያ ቀን ከመጨረሻ ቀን በፊት ወይም እኩል መሆን አለበት።", "Start date must be on or before the end date.", "Guyyaan jalqabaa guyyaa xumuraa dura ykn waliin ta'uu qaba.", "ዕለት መጀመርታ ቅድሚ ወይ ምስ ዕለት መወዳእታ ክኸውን ኣለዎ።", "Taariikhda bilowgu waa inay ka horraysaa ama la mid noqotaa taariikhda dhammaadka.");
        add("የወሩ በዓላት", "Monthly holidays", "Ayyaana ji'aa", "በዓላት ወርሒ", "Ciidaha bisha");
        add("የኢትዮጵያ ዓ.ም አስገብተው አሳይ የሚለውን ጠቅ ያድርጉ ",
            "Enter an Ethiopian year, then select Show.",
            "Bara Itoophiyaa galchi; achiis Show filadhu.",
            "ዓመት ኢትዮጵያ ኣእትዉ፣ ድሕሪኡ Show ምረጹ።",
            "Geli sannadka Itoobiya, dabadeed dooro Show.");
        add("የኢትዮጵያ ቀን ይምረጡ", "Choose Ethiopian date", "Guyyaa Itoophiyaa filadhu", "ዕለት ኢትዮጵያ ምረጽ", "Dooro taariikhda Itoobiya");
        add("ወር ይምረጡ", "Please select a month.", "Maaloo ji'a filadhu.", "በጃኹም ወርሒ ምረጹ።", "Fadlan dooro bil.");
        add("ከ1 እስከ 30 ቀን ያስገቡ", "Enter a day from 1 to 30.", "Guyyaa 1 hanga 30 galchi.", "ካብ 1 ክሳብ 30 ዘሎ ዕለት ኣእቱ።", "Geli maalin u dhexeysa 1 iyo 30.");
        add("ከ1 እስከ", "Enter a day between 1 and", "Guyyaa 1 hanga", "ካብ 1 ክሳብ", "Geli maalin u dhexeysa 1 iyo");
        add("ከ1 እስከ 9999 ያለ ትክክለኛ ዓመት ያስገቡ", "Enter a valid year from 1 to 9999.", "Bara sirrii 1 hanga 9999 galchi.", "ካብ 1 ክሳብ 9999 ዘሎ ቅኑዕ ዓመት ኣእቱ።", "Geli sannad sax ah oo u dhexeeya 1 iyo 9999.");
        add("ትክክለኛ እሴት ያስገቡ", "Enter a valid value.", "Maaloo gatii sirrii galchi.", "ቅኑዕ እሴት ኣእቱ።", "Geli qiime sax ah.");
        add("የግቤት ስህተት", "Input error", "Dogoggora galchaa", "ጌጋ ኣእታዊ", "Khalad gelin");
        add("የስራ ስም ያስገቡ", "Enter a task name.", "Maqaa hojii galchi.", "ስም ስራሕ ኣእቱ።", "Geli magaca hawsha.");
        add("ስራዎችን ወደ ውጭ ላክ", "Export tasks", "Hojiiwwan alergi", "ስራሕ ለኣኽ", "Dhoofinta hawlaha");
        add("የመጀመሪያው ቀን ከመጨረሻው ቀን በፊት መሆን አለበት።", "Start date must be before end date.", "Guyyaan jalqabaa guyyaa xumuraa dura ta'uu qaba.", "ዕለት መጀመርታ ቅድሚ ዕለት መወዳእታ ክኸውን ኣለዎ።", "Taariikhda bilowgu waa inay ka horraysaa taariikhda dhammaadka.");
        add("The start date must be before the end date.", "The start date must be before the end date.", "Guyyaan jalqabaa guyyaa xumuraa dura ta'uu qaba.", "ዕለት መጀመርታ ቅድሚ ዕለት መወዳእታ ክኸውን ኣለዎ።", "Taariikhda bilowgu waa inay ka horraysaa taariikhda dhammaadka.");
        add("Unable to export tasks: ", "Unable to export tasks: ", "Hojiiwwan alarge hin dandeenye: ", "ስራሕ ምልኣኽ ኣይተኻእለን: ", "Dhoofinta hawlaha waa fashilantay: ");
        add("ስራዎችን እንደ CSV አውጣ", "Export tasks as CSV", "Hojiiwwan akka CSV alergi", "ስራሕ ከም CSV ለኣኽ", "Hawlaha u dhoofi CSV ahaan");
        add("ማውጣት ተጠናቋል", "Export complete", "Alergiin xumurame", "ምልኣኽ ተዛዚሙ", "Dhoofintu way dhammaatay");
        add("የግሪጎሪያን መጀመሪያ ቀን", "Gregorian start date", "Guyyaa Giriigooriyaan jalqabaa", "ጎርጎርዮሳዊ ዕለት መጀመርታ", "Taariikhda Miilaadiga bilowga");
        add("የግሪጎሪያን መጨረሻ ቀን", "Gregorian end date", "Guyyaa Giriigooriyaan xumuraa", "ጎርጎርዮሳዊ ዕለት መወዳእታ", "Taariikhda Miilaadiga dhammaadka");
        add("ኢትዮጵያ አዲስ ዓመት", "Ethiopian New Year", "Bara Haaraa Itoophiyaa", "ሓድሽ ዓመት ኢትዮጵያ", "Sannadka Cusub ee Itoobiya");
        add("መስቀል", "Meskel", "Masqalaa", "መስቀል", "Meskal");
        add("ገና (የኢትዮጵያ ገና)", "Genna (Ethiopian Christmas)", "Gannaa (Ayyaana Dhalootaa)", "ገና (ልደት ክርስቶስ)", "Genna (Kirismaska Itoobiya)");
        add("ጥምቀት", "Timkat", "Timkaatii", "ጥምቀት", "Timkat");
        add("የአድዋ ድል ቀን", "Adwa Victory Day", "Guyyaa Injifannoo Adwaa", "መዓልቲ ዓወት ዓድዋ", "Maalinta Guusha Adwa");
        add("ስቅለት (ዓርብ)", "Siklet (Good Friday)", "Sikileetii (Jimaata Gaarii)", "ስቅለት (ዓርቢ ስቅለት)", "Siklet (Jimcaha Wanaagsan)");
        add("ፋሲካ (ትንሳኤ)", "Fasika (Easter)", "Faasikaa", "ትንሳኤ", "Fasika (Iidda Qiyaame)");
        add("የሰራተኞች ቀን", "Labour Day", "Guyyaa Hojjettootaa", "መዓልቲ ሰራሕተኛታት", "Maalinta Shaqaalaha");
        add("የአርበኞች ድል ቀን", "Patriots' Victory Day", "Guyyaa Injifannoo Goototaa", "መዓልቲ ዓወት ኣርበኛታት", "Maalinta Guusha Wadaniyiinta");
        add("የረመዳን ጾም መጀመሪያ (ግምታዊ)", "Ramadan begins (approx.)", "Jalqaba Ramadaanaa (tilmaama)", "መጀመርታ ረመዳን (ግምታዊ)", "Bilowga Ramadaan (qiyaas)");
        add("ዒድ አልፈጥር (ግምታዊ)", "Eid al-Fitr (approx.)", "Iid al-Fixrii (tilmaama)", "ዒድ ኣልፈጥር (ግምታዊ)", "Ciidul Fidriga (qiyaas)");
        add("አረፋ (ግምታዊ)", "Day of Arafah (approx.)", "Guyyaa Arafaah (tilmaama)", "መዓልቲ ዓረፋ (ግምታዊ)", "Maalinta Carafo (qiyaas)");
        add("ዒድ አልአድሐ (ግምታዊ)", "Eid al-Adha (approx.)", "Iid al-Adhaa (tilmaama)", "ዒድ ኣልኣድሓ (ግምታዊ)", "Ciidul Adxaa (qiyaas)");
        add("መውሊድ", "Mawlid", "Mawliida", "መውሊድ", "Mowliid");
        add("ስሪት 1.0.1", "Version 1.0.1", "Gosa 1.0.1", "ስሪት 1.0.1", "Nooca 1.0.1");
        add("አሳድግ ወይም መልስ", "Maximize or restore", "Guddisi ykn deebisi", "ዓቢ ወይ መልስ", "Weynee ama soo celi");
        add("የአጠቃቀም እርዳታ", "Help", "Gargaarsa", "ሓገዝ", "Caawimaad");
        add("ስለ ሶፍትዌሩ", "About", "Waa'ee", "ብዛዕባ", "Ku saabsan");
        add("ዘመን መለወጫ: ", "New Year: ", "Bara Haaraa: ", "ሓድሽ ዓመት: ", "Sannadka cusub: ");
        add("መስቀል: ", "Meskel: ", "Masqalaa: ", "መስቀል: ", "Meskal: ");
        add("ጥምቀት: ", "Timkat: ", "Timkaatii: ", "ጥምቀት: ", "Timkat: ");
        add("ጾመ ነቢያት/የገና ጾም: ", "Prophets' Fast: ", "Sooma Raajotaa: ", "ጾም ነቢያት: ", "Soonka Nebiyada: ");
        add("ገና: ", "Genna: ", "Gannaa: ", "ገና: ", "Genna: ");
        add("ነነዌ ጾም : ", "Nineveh Fast: ", "Sooma Nineewee: ", "ጾም ነነዌ: ", "Soonka Nineweh: ");
        add("አብይ ጾም: ", "Great Lent: ", "Sooma Guddaa: ", "ዓቢይ ጾም: ", "Soonka weyn: ");
        add("ደብረ ዘይት: ", "Debre Zeit: ", "Debre Zeit: ", "ደብረ ዘይት: ", "Debre Zeit: ");
        add("ሆሳእና: ", "Hosanna: ", "Hosaa'inaa: ", "ሆሳእና: ", "Hosanna: ");
        add("ስቅለት: ", "Good Friday: ", "Jimaata Gaarii: ", "ስቅለት: ", "Jimcaha Wanaagsan: ");
        add("ትንሳኤ: ", "Easter: ", "Faasikaa: ", "ትንሳኤ: ", "Ciidda Qiyaame: ");
        add("እርከበ ካህናት: ", "Priests' Gathering: ", "Walga'ii Lubootaa: ", "እርከበ ካህናት: ", "Kulanka wadaaddada: ");
        add("እርገት: ", "Ascension: ", "Ol-ba'uu: ", "ዕርገት: ", "Kor u kaca: ");
        add("ጰራቅሊጦስ: ", "Pentecost: ", "Pheenxeqostee: ", "ጰራቅሊጦስ: ", "Bentakostiga: ");
        add("ጾመ ሐዋርያት: ", "Apostles' Fast: ", "Sooma Ergamootaa: ", "ጾም ሃዋርያት: ", "Soonka Rasuullada: ");
        add("ጾመ ድኅነት: ", "Salvation Fast: ", "Sooma Fayyinaa: ", "ጾም ድሕነት: ", "Soonka Badbaadada: ");
        add("ጾመ ፍልሰታ: ", "Assumption Fast: ", "Sooma Filsataa: ", "ጾም ፍልሰታ: ", "Soonka Filsata: ");
        add("የእስልምና በዓላት (ግምታዊ)", "Islamic observances (approximate)", "Ayyaana Islaamaa (tilmaama)", "በዓላት እስልምና (ግምታዊ)", "Munaasabadaha Islaamka (qiyaas)");
        add("ከ1 እስከ 9992 ያለ ዓመት ያስገቡ", "Enter a year from 1 to 9992.", "Bara 1 hanga 9992 galchi.", "ካብ 1 ክሳብ 9992 ዘሎ ዓመት ኣእቱ።", "Geli sannad u dhexeeya 1 iyo 9992.");
        add("ዓመት ያስገቡ", "Enter a year.", "Bara galchi.", "ዓመት ኣእቱ።", "Geli sannad.");
        add("ትክክለኛ እሴት ያስገቡ", "Enter a valid value.", "Gatii sirrii galchi.", "ቅኑዕ እሴት ኣእቱ።", "Geli qiime sax ah.");
        add("ስህተት", "Error", "Dogoggora", "ጌጋ", "Khalad");
        add("ዘግይቷል", "Overdue", "Yeroon darbe", "ግዜ ሓሊፉ", "Wuu dhaafay");
        add("አሁን ያለው ዓመት", "Current year", "Bara ammaa", "እዚ ዓመት", "Sannadkan hadda");
        add("ክላሲክ", "Classic", "Durii", "ክላሲክ", "Caadi");
        add("ውቅያኖስ", "Ocean", "Oceenii", "ውቅያኖስ", "Badweyn");
        add("ሌሊት", "Night", "Halkan", "ለይቲ", "Habeen");
        add("የ", "Feasts and fasts of", "Ayyaanaa fi sooma bara", "በዓላትን ጾማትን ናይ", "Ciidaha iyo soonka sannadka");
    }

    private AppLanguage() {
    }

    static Language getSelected() {
        return selected;
    }

    static void setSelected(Language language) {
        selected = language;
        PREFERENCES.put("language", language.name());
    }

    static String text(String defaultText) {
        String[] translations = TEXT.get(defaultText);
        return translations == null ? defaultText : translations[selected.ordinal()];
    }

    static String ethiopianEraLabel() {
        return text("ዓ.ም");
    }

    static String languageName(Language language) {
        return language.displayName;
    }

    static String[] monthNames() {
        switch (selected) {
            case ENGLISH:
                return new String[] {"", "September", "October", "November", "December", "January",
                    "February", "March", "April", "May", "June", "July", "August", "Pagume"};
            case AFAAN_OROMO:
                return new String[] {"", "Fulbaana", "Onkololeessa", "Sadaasa", "Muddee", "Amajjii", "Guraandhala", "Bitootessa", "Ebla", "Caamsa", "Waxabajjii", "Adooleessa", "Hagayya", "Qaammee"};
            case TIGRIGNA:
                return new String[] {"", "መስከረም", "ጥቅምቲ", "ሕዳር", "ታሕሳስ", "ጥሪ", "ለካቲት", "መጋቢት", "ሚያዝያ", "ግንቦት", "ሰነ", "ሓምለ", "ነሓሰ", "ጳጉሜን"};
            case SOMALI:
                return new String[] {"", "Meskarem", "Tikimt", "Hidar", "Tahsas", "Tir", "Yekatit", "Megabit", "Miyaziya", "Ginbot", "Sene", "Hamle", "Nehase", "Pagume"};
            default:
                return new String[] {"", "መስከረም", "ጥቅምት", "ህዳር", "ታህሳስ", "ጥር", "የካቲት", "መጋቢት", "ሚያዝያ", "ግንቦት", "ሰኔ", "ሐምሌ", "ነሐሴ", "ጳጉሜ"};
        }
    }

    static String[] weekdayNames() {
        switch (selected) {
            case ENGLISH:
                return new String[] {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
            case AFAAN_OROMO:
                return new String[] {"Wiixata", "Kibxata", "Roobii", "Kamisa", "Jimaata", "Sanbata", "Dilbata"};
            case TIGRIGNA:
                return new String[] {"ሰኑይ", "ሰሉስ", "ረቡዕ", "ሓሙስ", "ዓርቢ", "ቀዳም", "ሰንበት"};
            case SOMALI:
                return new String[] {"Isniin", "Talaado", "Arbaco", "Khamiis", "Jimco", "Sabti", "Axad"};
            default:
                return new String[] {"ሰኞ", "ማክሰኞ", "እሮብ", "ሐሙስ", "አርብ", "ቅዳሜ", "እሁድ"};
        }
    }

    static String[] gregorianMonthNames() {
        switch (selected) {
            case AMHARIC:
                return new String[] {" ", "ጃንዩወሪ", "ፌብሩወሪ", "ማርች", "ኤፕሪል", "ሜይ", "ጁን", "ጁላይ", "ኦገስት", "ሴፕቴምበር", "ኦክቶበር", "ኖቬምበር", "ዲሴምበር"};
            case AFAAN_OROMO:
                return new String[] {" ", "Amajjii", "Guraandhala", "Bitootessa", "Ebla", "Caamsa", "Waxabajjii", "Adooleessa", "Hagayya", "Fuulbana", "Onkololeessa", "Sadaasa", "Muddee"};
            case TIGRIGNA:
                return new String[] {" ", "ጃንዩወሪ", "ፌብሩወሪ", "ማርች", "ኤፕሪል", "ሜይ", "ጁን", "ጁላይ", "ኦገስት", "ሴፕቴምበር", "ኦክቶበር", "ኖቬምበር", "ዲሴምበር"};
            case SOMALI:
                return new String[] {" ", "Janaayo", "Febraayo", "Maarso", "Abriil", "Maajo", "Juun", "Luuliyo", "Agoosto", "Sebtembar", "Oktoobar", "Nofeembar", "Diseembar"};
            default:
                return new String[] {" ", "January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December"};
        }
    }

    static String helpText() {
        switch (selected) {
            case AMHARIC:
            case ENGLISH:
                return ENGLISH_HELP_TEXT;
            case AFAAN_OROMO:
                return "KALENDAARII\n‹ fi › fayyadamuun ji'a, « fi » fayyadamuun bara jijjiiri. Ayyaanonni ji'aa kalendaarii bira jiru.\n\n"
                        + "JIJJIIرRA GUYYAA\nKallattii jijjiirraa filadhu; ji'a, guyyaa fi bara galchi; achiis Convert tuqi.\n\n"
                        + "AYYAANAA FI SOOMA\nBara kana filachuun ayyaana bara Itoophiyaa ammaa ilaali. Bara biraa ilaaluuf Choose year filadhu. Guyyoonni ayyaana Islaamaa tilmaama.\n\n"
                        + "HOJII\nAdd filadhu ykn iddoo duwwaa tarree hojii irratti yeroo lama tuqi. Maqaa, ibsa, guyyaa jalqabaa fi xumuraa Itoophiyaa, yeroo xumuraa fi haala galchi. Hojii filadhuutii Edit ykn Delete filadhu; hojii irratti yeroo lama tuquun gulaali. Export faayila CSV UTF-8 baasa, daangaa guyyaa filachuu dandeessa. Yaadachiisni hojii Hojjetamaa jira irratti hojjeta. Hojiiwwan yeroo app kana qofaaf kuufamu.\n\n"
                        + "QINDaa'INA\nMallattoo gear tuquun halluu ykn afaan filadhu. Buttons gubbaa app xiqqeessu, guddisu/deebisu fi cufu.";
            case TIGRIGNA:
                return "መቁጸሪ ዕለታት\n‹ እና › ብምጥቃም ወርሒ፣ « እና » ብምጥቃም ዓመት ቀይሩ። ናይቲ ወርሒ በዓላት ኣብ ጎኒ መቁጸሪ ይረኣዩ።\n\n"
                        + "መቀየሪ ዕለት\nኣንፈት ምቕያር ምረጹ፤ ወርሒ፣ ዕለትን ዓመትን ኣእትዉ፤ Convert ጠውቑ።\n\n"
                        + "በዓላትን ጾማትን\nናይዚ ዓመት ንምርኣይ የዚህ ዓመት ምረጹ። ካልእ ዓመት ንምርኣይ ዓመት ምረጹ። ዕለታት እስልምና ግምታዊ እዮም።\n\n"
                        + "ስራሕ\nAdd ጠውቑ ወይ ኣብ ባዶ ቦታ ዝርዝር ስራሕ ክልተ ግዜ ጠውቑ። ስም፣ ዝርዝር መግለጺ፣ ናይ ኢትዮጵያ መጀመርታን መወዳእታን ዕለት፣ ሰዓትን ኩነታትን ኣእትዉ። ስራሕ ምረጹ፤ Edit ወይ Delete ጠውቑ፤ ኣብ ስራሕ ክልተ ግዜ ብምጥዋቕ ኣስተኻኽሉ። Export UTF-8 CSV ፋይል ይፈጥር። መዘኻኸሪ ን In progress ጥራይ እዩ። ስራሕ ኣብዚ ክፍለ ጊዜ ጥራይ ይቕመጥ።\n\n"
                        + "ቅጥዒ\nኣብ ምልክት gear ጠውቑ እሞ ሕብሪ ወይ ቋንቋ ምረጹ።";
            case SOMALI:
                return "JADWALKA\n‹ iyo › u isticmaal bilaha; « iyo » u isticmaal sannadaha. Ciidaha bisha waxay ka muuqdaan dhinaca jadwalka.\n\n"
                        + "BEDDEL TAARIIKH\nDooro jihada beddelka, geli bisha, maalinta iyo sannadka, dabadeed taabo Convert.\n\n"
                        + "CIIDAHA IYO SOONKA\nDooro Sanadkan si aad u aragto sannadka Itoobiya ee hadda. Dooro Choose year si aad u eegto sannad kale. Taariikhaha ciidaha Islaamku waa qiyaas.\n\n"
                        + "HAWLAHA\nDooro Add ama laba jeer guji meel bannaan oo liiska ah. Geli magaca, faahfaahinta, taariikhda bilowga iyo dhammaadka Itoobiya, waqtiga dhammaadka iyo xaaladda. Dooro hawl kadibna taabo Edit ama Delete; laba-guji hawsha si aad wax uga beddesho. Export wuxuu sameeyaa CSV UTF-8, wuxuuna shaandhayn karaa taariikhaha. Xusuusintu waxay u shaqaysaa hawlaha socda oo keliya. Hawluhu waxay ku jiraan fadhigan app-ka oo keliya.\n\n"
                        + "DEJINTA\nTaabo calaamadda gear si aad u doorato muuqaal ama luqad. Badhamada kore waxay yareeyaan, weyneeyaan/soo celiyaan, ama xiraan app-ka.";
            default:
                return "የቀን መቁጠሪያ\n‹ እና › በመጫን ወርን፤ « እና » በመጫን ዓመትን ይቀይሩ። የወሩ በዓላት ከቀን መቁጠሪያው ጎን ይታያሉ።\n\n"
                        + "ቀን መቀየሪያ\nየመቀየሪያ አቅጣጫ ይምረጡ፤ ወር፣ ቀን እና ዓመት ያስገቡ፤ Convert ይጫኑ።\n\n"
                        + "በዓላትና አጽዋማት\nየዚህ ዓመትን በመምረጥ የአሁኑን ዓመት በዓላት ይመልከቱ። ሌላ ዓመት ለማየት ዓመት ይምረጡን ይጫኑ። የእስልምና በዓላት ቀኖች ግምታዊ ናቸው።\n\n"
                        + "ስራ\nAdd ይጫኑ ወይም በባዶ የስራ ዝርዝር ቦታ ሁለት ጊዜ ይጫኑ። የስራ ስምና ዝርዝር፣ የኢትዮጵያ መጀመሪያና መጨረሻ ቀን፣ የመጨረሻ ሰዓት እና ሁኔታ ያስገቡ። ስራን ለማስተካከል ይምረጡና Edit ይጫኑ ወይም ስራውን ሁለት ጊዜ ይጫኑ። Delete ለማጥፋት፤ Export የቀን ክልል ያለው UTF-8 CSV ያወጣል። ማስጠንቀቂያ ለ In progress ብቻ ይመጣል። ስራዎች በዚህ የመተግበሪያ ክፍለ ጊዜ ብቻ ይቀመጣሉ።\n\n"
                        + "ቅንብሮች\nየማርሽ ምልክቱን በመጫን የቀለም ገጽታ ወይም ቋንቋ ይምረጡ።";
        }
    }

    static String yearFeastsTitle(int year) {
        switch (selected) {
            case ENGLISH:
                return "Feasts and fasts of " + year + " E.C.";
            case AFAAN_OROMO:
                return "Ayyaanaa fi sooma bara " + year + " E.C.";
            case TIGRIGNA:
                return "በዓላትን ጾማትን ናይ " + year + " " + ethiopianEraLabel();
            case SOMALI:
                return "Ciidaha iyo soonka sannadka " + year + " E.C.";
            default:
                return "የ " + year + " " + ethiopianEraLabel() + " አጽዋማትና በዓላት";
        }
    }

    private static void add(String amharic, String english, String oromo, String tigrigna, String somali) {
        String[] translations = {amharic, english, oromo, tigrigna, somali};
        TEXT.put(amharic, translations);
        TEXT.put(english, translations);
    }

    private static Language loadLanguage() {
        try {
            return Language.valueOf(PREFERENCES.get("language", Language.AMHARIC.name()));
        } catch (IllegalArgumentException exception) {
            return Language.AMHARIC;
        }
    }
}
