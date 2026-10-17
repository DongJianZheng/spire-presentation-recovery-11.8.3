package com.spire.presentation.packages;

import java.io.IOException;

public class sprvfb implements sprja {
   public final sprcyd spr_u201D_;
   public final sprebb spr_u2031_;

   @Override
   public sprga spr_u2446_/* $VF was: spr⑆ */(sprije sprije) throws sprfya {
      try {
         sprhgb sprhgb = this.spr_u2031_.spr_u2541__u2042_/* $VF was: spr╁⁂ */(this.spr_u201D_.spr_u2503__u203B_/* $VF was: spr┃※ */());
         sprexa sprexa = sprebb.spr_u251A__u203B_/* $VF was: spr┚※ */(this.spr_u2031_, sprije, sprhgb);
         return new spricb(this.spr_u2031_, sprije, sprexa);
      } catch (IOException ioexception) {
         throw new sprfya(
            new StringBuilder().insert(0, sprktk.spr_u2156__u201C_/* $VF was: spr⅖“ */("F(@5S$J?MpL>\u0003#F$V \u0019p")).append(ioexception).toString(), ioexception
         );
      }
   }

   public sprvfb(sprebb sprebb, sprcyd sprcyd) {
      this.spr_u2031_ = sprebb;
      this.spr_u201D_ = sprcyd;
   }

   @Override
   public sprcyd spr_u2514_/* $VF was: spr└ */() {
      return this.spr_u201D_;
   }

   @Override
   public boolean spr_u251E_/* $VF was: spr┞ */() {
      return true;
   }
}
