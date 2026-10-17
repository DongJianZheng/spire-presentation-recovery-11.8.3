package com.spire.presentation.packages;

import java.io.IOException;
import java.text.DateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public final class sprgbq extends sprhfq {
   public static final sprvaa spr_u201D_ = new sprvdq();
   private final List<DateFormat> spr_u2031_ = new ArrayList<>();

   public Date spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      if (sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */() == sprijq.spr_u00AE_) {
         sprndq.spr_u258B__u2532_/* $VF was: spr▋┲ */();
         return null;
      } else {
         return this.spr_u2594__u2532_/* $VF was: spr▔┲ */(sprndq.spr_u222E__u2532_/* $VF was: spr∮┲ */());
      }
   }

   public synchronized void spr_u203B__u2531_/* $VF was: spr※┱ */(sprwzp sprwzp, Date date) throws IOException {
      if (date == null) {
         sprwzp.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      } else {
         String s = this.spr_u2031_.get(0).format(date);
         sprwzp.spr_u2019__u2531_/* $VF was: spr’┱ */(s);
      }
   }

   public sprgbq() {
      this.spr_u2031_.add(DateFormat.getDateTimeInstance(2, 2, Locale.US));
      if (!Locale.getDefault().equals(Locale.US)) {
         this.spr_u2031_.add(DateFormat.getDateTimeInstance(2, 2));
      }

      if (sprtdq.spr_u233B__u2531_/* $VF was: spr⌻┱ */()) {
         this.spr_u2031_.add(spreaq.spr_u2551__u2532_/* $VF was: spr║┲ */(2, 2));
      }
   }

   private synchronized java.util.Date spr_u2594__u2532_(java.lang.String arg0) {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprgbq)(this)).spr_u2031_;
      java.util.Iterator recoveredValue1 = ((java.util.List)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      java.util.Iterator recoveredValue3 = (java.util.Iterator)(recoveredValue1);
      looprecoveredValue4: while (true) {
         boolean recoveredValue5 = ((java.util.Iterator)(recoveredValue3)).hasNext();
         if (!((recoveredValue5 ? 1 : 0) == 0)) {
            java.lang.Object recoveredValue6 = ((java.util.Iterator)(recoveredValue2)).next();
            java.text.DateFormat recoveredValue7 = (java.text.DateFormat)((java.lang.Object)(recoveredValue6));
            java.text.DateFormat recoveredValue8 = recoveredValue7;
            try {
               java.util.Date recoveredValue9 = ((java.text.DateFormat)(recoveredValue8)).parse((java.lang.String)(arg0));
               return (java.util.Date)(recoveredValue9);
            } catch (java.text.ParseException recoveredValue10) {
               java.util.Iterator recoveredValue11 = (java.util.Iterator)(recoveredValue2);
               recoveredValue3 = recoveredValue11;
               continue looprecoveredValue4;
            }
         }
         try {
            java.text.ParsePosition recoveredValue13 = new java.text.ParsePosition((int)(0));
            java.util.Date recoveredValue14 = com.spire.presentation.packages.sprgyp.spr_u232C__u2531_((java.lang.String)(arg0), (java.text.ParsePosition)(recoveredValue13));
            return (java.util.Date)(recoveredValue14);
         } catch (java.text.ParseException recoveredValue15) {
            com.spire.presentation.packages.spricq recoveredValue17 = new com.spire.presentation.packages.spricq((java.lang.String)(arg0), (java.lang.Throwable)(recoveredValue15));
            throw recoveredValue17;
         }
      }
   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      java.util.Date recoveredValue0 = (java.util.Date)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprgbq)(this)).spr_u203B__u2531_((com.spire.presentation.packages.sprwzp)(arg0), (java.util.Date)(recoveredValue0));
      return;
   }

}
