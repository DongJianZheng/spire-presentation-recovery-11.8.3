package com.spire.presentation.packages;

@sprtea
public class sprfbn {
   private sprfbn spr_u201D_;
   private spravp spr_u2031_ = new spravp();

   @sprtea
   public spravp spr_u2535__u2505_/* $VF was: spr┵┅ */() {
      return this.spr_u2031_;
   }

   @sprtea
   public boolean spr_u253B__u2504_/* $VF was: spr┻┄ */(String s) {
      sprfbn sprfbnx;
      for (sprfbn sprfbnx__local16_19 = sprfbnx = this; sprfbnx__local16_19 != null; sprfbnx__local16_19 = sprfbnx__local16_19 = sprfbnx__local16_19.spr_u201D_) {
         if (sprfbnx__local16_19.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(s)) {
            return true;
         }
      }

      return false;
   }

   public spralq spr_u252A__u2505_/* $VF was: spr┪┅ */() {
      spralq spralq = new spralq();

      int i;
      for (int j = i = 0; j < this.spr_u2535__u2505_/* $VF was: spr┵┅ */().spr_u257C__u00AC_/* $VF was: spr╼¬ */().size(); j = i) {
         Object object = this.spr_u2535__u2505_/* $VF was: spr┵┅ */().spr_u2153__u2326_/* $VF was: spr⅓⌦ */(i);
         spravp spravp = this.spr_u2535__u2505_/* $VF was: spr┵┅ */();
         i++;
         spralq.spr_u2545__u00AC_/* $VF was: spr╅¬ */(object, spravp.spr_u2447__u00A9_/* $VF was: spr⑇© */(object));
      }

      return spralq;
   }

   public sprfbn(sprfbn sprfbn) {
      this.spr_u201D_ = sprfbn;
   }
}
