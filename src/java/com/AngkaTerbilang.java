package com;

import static com.dimata.wpupload.form.wpnamabadan.FrmNamaBadan.FRM_FIELD_TMT;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.logging.Level;
import java.util.logging.Logger;
import static org.apache.poi.hssf.usermodel.HeaderFooter.date;

public class AngkaTerbilang{
 
    public static void main( String [] args ){
        try {
            SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");
            SimpleDateFormat time = new SimpleDateFormat("yyyy-MM-dd hh:mm:ss");

            Calendar calendar = Calendar.getInstance();
            calendar.add(Calendar.DAY_OF_MONTH, -1);

            Date dateNow = new Date();

            String time1 = format.format(calendar.getTime())+" 23:59:00";
            Calendar now = Calendar.getInstance();
            now.set(Calendar.HOUR_OF_DAY, 00);
            now.set(Calendar.MINUTE, 30);
            now.set(Calendar.SECOND, 0);

            //search data
            System.out.println(""+now.getTime());
            if(now.getTime().after(dateNow) && time.parse(time1).before(dateNow)){
                System.err.println("true");
    //                    String whereClause = ""+PstESPTPD.fieldNames[PstESPTPD.FLD_TANGGAL_TERIMA]+" IN ('"+format.format(calendar.getTime())+"','"+format.format(dateNow)+"')";
    //                    whereClause += " AND and `"+PstESPTPD.fieldNames[PstESPTPD.FLD_TANGGAL_TERIMA]+"` in ('7','18','19')";
    //                    Vector listAlltagihan = PstESPTPD.listAllTagihanRek(0, 0, whereClause, "","");
    //                    if(listAlltagihan.size() > 0){
    //
    //                    }
            }else{
                System.err.println("false");
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
    }
     
    public static String terbilang(int value){
        String terbilang = "";          
        if ( value <12 ) {
            terbilang = " "+ bilang( value );
        }else if ( value<20 ){
            terbilang = terbilang( value - 10 )+" belas ";
        }else if ( value<100 ){
            terbilang = terbilang( value/10 )+" puluh "+terbilang( value % 10 );
        }else if ( value<200 ){
            terbilang = " seratus "+terbilang( value - 100 );
        }else if ( value<1000 ){
            terbilang = terbilang( value/100 )+" ratus "+terbilang(value % 100);
        }else if ( value<2000 ){
            terbilang = " seribu "+ terbilang(value-1000);
        }else if ( value<1000000 ){
            terbilang = terbilang( value/1000 )+" ribu "+terbilang(value % 1000);
        }else if ( value< 1000000000 ){
            terbilang = terbilang( value/1000000)+" juta "+ terbilang( value % 1000000);
        }else {
            terbilang = terbilang( value/1000000000)+ " milyar "+ terbilang( value%1000000000 );
        }
        return terbilang;
    }
     
    static String bilang(int value){
        String bilang = "";
            switch ( value ){
                case 0 : bilang = ""; break;
                case 1 : bilang = "satu"; break;
                case 2 : bilang = "dua"; break;
                case 3 : bilang = "tiga"; break;
                case 4 : bilang = "empat"; break;
                case 5 : bilang = "lima"; break;
                case 6 : bilang = "enam"; break;
                case 7 : bilang = "tujuh"; break;
                case 8 : bilang = "delapan"; break;
                case 9 : bilang = "sembilan"; break;
                case 10 : bilang = "sepuluh"; break;
                case 11 : bilang = "sebelas"; break;
                default : bilang = "tidak terdefinisi";
            }
        return bilang;
    }       
}