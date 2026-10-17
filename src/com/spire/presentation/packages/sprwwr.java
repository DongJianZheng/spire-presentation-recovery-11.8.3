package com.spire.presentation.packages;

import com.spire.presentation.IAudio;

public class sprwwr {
   private final sprtyo<spryry, sprhjca> spr_u203C_ = new sprtyo<>();
   private sprrbca spr_u201D_;
   private sprvky spr_u2031_;

   public sprvky spr_u222C__u2543_/* $VF was: spr∬╃ */() {
      return this.spr_u2031_;
   }

   public sprwwr(sprrbca sprrbca) {
      this.spr_u201D_ = sprrbca;
      this.spr_u21A1__u2543_/* $VF was: spr↡╃ */(sprrbca.spr_u224B_.spr_u2019_);
   }

   public void spr_u21A1__u2543_/* $VF was: spr↡╃ */(sprvky sprvky) {
      this.spr_u2031_ = sprvky;
   }

   public IAudio spr_u252C__u2543_/* $VF was: spr┬╃ */(String s) throws Exception {
      int i = 0;
      int[] aint1 = new int[1];
      boolean flag = true;
      aint1[0] = i;
      int[] aint = aint1;
      int j = !sprmija.spr_u258E__u215A_/* $VF was: spr▎⅚ */(s, aint) ? 1 : 0;
      i = aint[0];
      return j != 0
         ? null
         : this.spr_u2505__u2544_/* $VF was: spr┅╄ */(this.spr_u222C__u2543_/* $VF was: spr∬╃ */().spr_u232B__u2122_/* $VF was: spr⌫™ */().spr_u2554__u2588_/* $VF was: spr╔█ */().spr_u2539__u2586_/* $VF was: spr┹▆ */(i));
   }

   public IAudio spr_u2505__u2544_/* $VF was: spr┅╄ */(spryry spryry) throws Exception {
      if (!this.spr_u203C_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(spryry)) {
         sprhjca sprhjca = (sprhjca)this.spr_u201D_.spr_u322B__u20E1__u2154_/* $VF was: spr㈫⃡⅔ */().append(spryry.spr_u25A6__u258F_/* $VF was: spr▦▏ */().spr_u2522__u2590_/* $VF was: spr┢▐ */());
         this.spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(spryry, sprhjca);
         return sprhjca;
      } else {
         return this.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(spryry);
      }
   }
}
