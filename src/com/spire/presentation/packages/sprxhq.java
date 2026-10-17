package com.spire.presentation.packages;

import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.ParsePosition;

public class sprxhq extends sprhfq {
   private DateFormat spr_u2031_;

   public void spr_u252F__u2532_/* $VF was: spr┯┲ */(sprwzp sprwzp, Date date) throws IOException {
      if (date == null) {
         sprwzp.spr_u2526__u232E_/* $VF was: spr┦⌮ */();
      } else {
         String s;
         sprwzp sprwzpx;
         if (this.spr_u2031_ != null) {
            s = this.spr_u2031_.format(date);
            sprwzpx = sprwzp;
         } else {
            s = date.toString();
            sprwzpx = sprwzp;
         }

         sprwzpx.spr_u2019__u2531_/* $VF was: spr’┱ */(s);
      }
   }

   public sprxhq(DateFormat dateformat) {
      this.spr_u2031_ = dateformat;
   }

   public Date spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      if (sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */() == sprijq.spr_u00AE_) {
         sprndq.spr_u258B__u2532_/* $VF was: spr▋┲ */();
         return null;
      }

      String s = sprndq.spr_u222E__u2532_/* $VF was: spr∮┲ */();

      try {
         return this.spr_u2031_ != null ? new Date(this.spr_u2031_.parse(s).getTime()) : new Date(sprgyp.spr_u232C__u2531_/* $VF was: spr⌬┱ */(s, new ParsePosition(0)).getTime());
      } catch (ParseException parseexception) {
         throw new sprziq(parseexception);
      }
   }

   public void spr_u2502__u2530_/* $VF was: spr│┰ */(DateFormat dateformat) {
      this.spr_u2031_ = dateformat;
   }

   public sprxhq() {
   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      java.sql.Date recoveredValue0 = (java.sql.Date)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprxhq)(this)).spr_u252F__u2532_((com.spire.presentation.packages.sprwzp)(arg0), (java.sql.Date)(recoveredValue0));
      return;
   }

}
