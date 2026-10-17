package com.spire.presentation.packages;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

public class sprwgn {
   private static final Map spr_u201D_ = new HashMap();
   public static Locale spr_u2031_ = spr_u2590__u2501_/* $VF was: spr▐━ */();

   public static Date spr_u2535__u2502_/* $VF was: spr┵│ */(Date date) throws ParseException {
      Locale locale;
      if ((locale = Locale.getDefault()) == null) {
         return date;
      }

      synchronized (spr_u201D_) {
         Long olong;
         if ((olong = (Long)spr_u201D_.get(locale)) == null) {
            olong = spr_u253C__u2502_/* $VF was: spr┼│ */(
               new SimpleDateFormat(sprwlp.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\rv\rB9k\u0010G<b\u0019|\u0007u"))
                  .parse(sprinh.spr_u2156__u201C_/* $VF was: spr⅖“ */("kxmqjpjpjqjqjq\u001d\f\u000ejjq`qj"))
                  .getTime()
            );
            spr_u201D_.put(locale, olong);
         }

         return olong != 0L ? new Date(date.getTime() - olong) : date;
      }
   }

   private static java.lang.Long spr_u253C__u2502_(long arg0) {
      java.lang.Long recoveredValue0 = com.spire.presentation.packages.sprtwe.spr_u06E9__u222C_((long)(arg0));
      return recoveredValue0;
   }

   private static java.util.Locale spr_u2590__u2501_() {
      java.lang.String recoveredValue0 = "en";
      java.util.Locale recoveredValue1 = java.util.Locale.getDefault();
      java.lang.String recoveredValue2 = ((java.util.Locale)(recoveredValue1)).getLanguage();
      boolean recoveredValue3 = ((java.lang.String)(recoveredValue0)).equalsIgnoreCase((java.lang.String)(recoveredValue2));
      if (!((recoveredValue3 ? 1 : 0) == 0)) {
         java.util.Locale recoveredValue4 = java.util.Locale.getDefault();
         return (java.util.Locale)(recoveredValue4);
      }
      java.util.Locale[] recoveredValue5 = java.util.Locale.getAvailableLocales();
      java.util.Locale[] recoveredValue6 = recoveredValue5;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         int recoveredValue11 = recoveredValue6.length;
         if (recoveredValue9 == recoveredValue11) {
            java.util.Locale recoveredValue12 = java.util.Locale.getDefault();
            return (java.util.Locale)(recoveredValue12);
         } else {
            java.lang.String recoveredValue13 = "en";
            java.util.Locale recoveredValue14 = recoveredValue6[recoveredValue8];
            java.lang.String recoveredValue15 = ((java.util.Locale)(recoveredValue14)).getLanguage();
            boolean recoveredValue16 = ((java.lang.String)(recoveredValue13)).equalsIgnoreCase((java.lang.String)(recoveredValue15));
            if (!((recoveredValue16 ? 1 : 0) == 0)) {
               java.util.Locale recoveredValue17 = recoveredValue6[recoveredValue8];
               return (java.util.Locale)(recoveredValue17);
            }
            int recoveredValue18 = recoveredValue8 + (1);
            int recoveredValue19 = (int)(recoveredValue18);
            int recoveredValue20 = (int)(recoveredValue18);
            recoveredValue8 = recoveredValue19;
            recoveredValue9 = recoveredValue20;
            continue looprecoveredValue10;
         }
      }
   }
}
