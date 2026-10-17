package com.spire.presentation.packages;

import java.io.IOException;
import java.sql.Time;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class sprniq extends sprhfq {
   private final DateFormat spr_u201D_ = new SimpleDateFormat(sprljg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Tp\u0006uQ\"Ok\u001cy"));
   public static final sprvaa spr_u2031_ = new sprmcq();

   public synchronized void spr_u222B__u2531_/* $VF was: spr∫┱ */(sprwzp sprwzp, Time time) throws IOException {
      sprwzp.spr_u2019__u2531_/* $VF was: spr’┱ */(time == null ? null : this.spr_u201D_.format(time));
   }

   public synchronized Time spr_u2242__u2531_/* $VF was: spr≂┱ */(sprndq sprndq) throws IOException {
      if (sprndq.spr_u2579__u2506_/* $VF was: spr╹┆ */() == sprijq.spr_u00AE_) {
         sprndq.spr_u258B__u2532_/* $VF was: spr▋┲ */();
         return null;
      }

      try {
         Date date = this.spr_u201D_.parse(sprndq.spr_u222E__u2532_/* $VF was: spr∮┲ */());
         return new Time(date.getTime());
      } catch (ParseException parseexception) {
         throw new spricq(parseexception);
      }
   }

   public void spr_u21C6__u2532_(com.spire.presentation.packages.sprwzp arg0, java.lang.Object arg1) throws java.io.IOException {
      java.sql.Time recoveredValue0 = (java.sql.Time)((java.lang.Object)(arg1));
      ((com.spire.presentation.packages.sprniq)(this)).spr_u222B__u2531_((com.spire.presentation.packages.sprwzp)(arg0), (java.sql.Time)(recoveredValue0));
      return;
   }

}
