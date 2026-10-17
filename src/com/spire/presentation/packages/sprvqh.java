package com.spire.presentation.packages;

import java.util.Collection;
import java.util.Collections;
import java.util.HashSet;

public class sprvqh extends sprsvh {
   private sprale spr_u2031_;

   @Override
   public void spr_u253A__u233C_/* $VF was: spr┺⌼ */(sprxi sprxi) {
      if (!(sprxi instanceof sprrai)) {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(
                  0,
                  sprsqr.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "W\fw\u0016w\u0003r\u000bd\u0003j\u000bq\f>\u0012\u007f\u0010\u007f\u000f{\u0016{\u0010mBs\u0017m\u0016>\u0000{B\u007f\f>\u000bp\u0011j\u0003p\u0001{Bq\u0004>"
                  )
               )
               .append(sprrai.class.getName())
               .append(".")
               .toString()
         );
      }

      this.spr_u2031_ = new sprale((sprrai)sprxi);
   }

   @Override
   public Collection spr_u257A__u233B_/* $VF was: spr╺⌻ */(sprhd sprhd) throws sprine {
      if (!(sprhd instanceof sprrme)) {
         return Collections.EMPTY_SET;
      } else {
         sprrme sprrme = (sprrme)sprhd;
         HashSet hashset = new HashSet();
         if (sprrme.spr_u2583__u201C_/* $VF was: spr▃“ */()) {
            hashset.addAll(this.spr_u2031_.spr_u2018__u222C_/* $VF was: spr‘∬ */(sprrme));
            return hashset;
         } else {
            hashset.addAll(this.spr_u2031_.spr_u2018__u222C_/* $VF was: spr‘∬ */(sprrme));
            hashset.addAll(this.spr_u2031_.spr_u2013__u222D_/* $VF was: spr–∭ */(sprrme));
            hashset.addAll(this.spr_u2031_.spr_u322E__u20DE__u222C_/* $VF was: spr㈮⃞∬ */(sprrme));
            hashset.addAll(this.spr_u2031_.spr_u250A__u222D_/* $VF was: spr┊∭ */(sprrme));
            hashset.addAll(this.spr_u2031_.spr_u2593__u222C_/* $VF was: spr▓∬ */(sprrme));
            return hashset;
         }
      }
   }
}
