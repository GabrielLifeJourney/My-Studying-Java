import java.util.Calendar;
import java.util.Locale;
import java.text.DateFormat;

public class Aula115_LocaleTest01 {
    public static void main(String[] args) {
        //pt-br
        Locale localeItaly = new Locale("it","IT");
        Locale localeCH = new Locale("it","CH");
        Locale localeIndia = new Locale("hi", "IN");
        Locale localeJapao = new Locale("ja", "JP");
        Locale localeHorlanda = new Locale("nl", "NL");

        Calendar calendar = Calendar.getInstance();
        DateFormat df1 = DateFormat.getDateInstance(DateFormat.FULL, localeItaly);
        DateFormat df2 = DateFormat.getDateInstance(DateFormat.FULL, localeCH);
        DateFormat df3 = DateFormat.getDateInstance(DateFormat.FULL, localeIndia);
        DateFormat df4 = DateFormat.getDateInstance(DateFormat.FULL, localeJapao);
        DateFormat df5 = DateFormat.getDateInstance(DateFormat.FULL, localeHorlanda);

        System.out.println("Italia" + df1.format(calendar.getTime()));
        System.out.println("Suiça" + df2.format(calendar.getTime()));
        System.out.println("India" + df3.format(calendar.getTime()));
        System.out.println("Japao" + df4.format(calendar.getTime()));
        System.out.println("Holanda" + df5.format(calendar.getTime()));

        System.out.println(localeItaly.getDisplayCountry(localeItaly));
        System.out.println(localeCH.getDisplayCountry(localeCH));
        System.out.println(localeIndia.getDisplayCountry(localeIndia));
        System.out.println(localeJapao.getDisplayCountry(localeJapao));
        System.out.println(localeHorlanda.getDisplayCountry(localeHorlanda));

    }
}
