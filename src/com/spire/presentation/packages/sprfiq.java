package com.spire.presentation.packages;

import java.io.IOException;
import java.sql.Date;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;

public final class sprfiq extends sprhfq {
   private final DateFormat spr_u201D_ = new SimpleDateFormat(sprloja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001bs\u001b\u001e2\u0012vG/G/"));
   public static final sprvaa spr_u2031_ = new sprghq();

   public synchronized void spr_u252F__u2532_/* $VF was: spr┯┲ */(sprwzp sprwzp, Date date) throws IOException {
      sprwzp.spr_u2019__u2531_/* $VF was: spr’┱ */(date == null ? null : this.spr_u201D_.format(date));
   }

   public synchronized Date spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      if (sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */() == sprijq.spr_u00AE_) {
         sprndq.spr_u258B__u2532_/* $VF was: spr▋┲ */();
         return null;
      }

      try {
         long i = this.spr_u201D_.parse(sprndq.spr_u222E__u2532_/* $VF was: spr∮┲ */()).getTime();
         return new Date(i);
      } catch (ParseException parseexception) {
         throw new spricq(parseexception);
      }
   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      java.sql.Date recoveredValue0 = (java.sql.Date)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprfiq)(this)).spr_u252F__u2532_((com.spire.presentation.packages.sprwzp)(arg0), (java.sql.Date)(recoveredValue0));
      return;
   }

}
