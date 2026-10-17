package com.spire.presentation.packages;

public class sprbxa implements spry {
   private sprpya spr_u2031_;

   @Override
   public void spr_u250D_/* $VF was: spr┍ */(sprccb sprccb) {
      this.spr_u2031_ = (sprpya)sprccb;
   }

   @Override
   public sprwnd spr_u2503_/* $VF was: spr┃ */() {
      int i = this.spr_u2031_.spr_u2339_;
      int j = this.spr_u2031_.spr_u232C_;
      int k = this.spr_u2031_.spr_u201C_;
      int l = this.spr_u2031_.spr_u21A0_;
      int i1 = this.spr_u2031_.spr_u222E_;
      int j1 = this.spr_u2031_.spr_u00B6_;
      int k1 = this.spr_u2031_.spr_u232D_;
      boolean flag = this.spr_u2031_.spr_u2031_;
      boolean flag1 = this.spr_u2031_.spr_uFEFF__u2014_;
      sprama spramaxxx = null;
      boolean flag2 = flag;

      while (true) {
         sprk sprk;
         sprama spramax;
         if (flag2) {
            sprk = this.spr_u2031_.spr_u2021_ == 0
               ? sprhpa.spr_u233A__u2020_/* $VF was: spr⌺† */(i, k, k, flag1, this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */())
               : sprpqa.spr_u2543__u2020_/* $VF was: spr╃† */(i, l, i1, j1, j1, this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */());
            spramax = sprk.spr_u2247_/* $VF was: spr≇ */();
            spramax.spr_u222F__u2020_/* $VF was: spr∯† */(3);
            spramax.spr_u2026_[0]++;
         } else {
            sprk = this.spr_u2031_.spr_u2021_ == 0
               ? sprhpa.spr_u233A__u2020_/* $VF was: spr⌺† */(i, k, k - 1, flag1, this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */())
               : sprpqa.spr_u2543__u2020_/* $VF was: spr╃† */(i, l, i1, j1, j1 - 1, this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */());
            sprama spramaxx;
            if ((spramaxxx = (spramaxx = sprk.spr_u2247_/* $VF was: spr≇ */()).spr_u257F__u2021_/* $VF was: spr╿‡ */()) == null) {
               flag2 = flag;
               continue;
            }

            spramax = spramaxx;
         }

         sprama spramaxx;
         if ((spramaxx = spramax.spr_u215A__u2021_/* $VF was: spr⅚‡ */(j)) != null) {
            if (flag) {
               (spramaxxx = new sprama(i)).spr_u2026_[0] = 1;
            }

            sprwua sprwua;
            while ((sprwua = com.spire.presentation.packages.sprwua.spr_u2440__u2020_/* $VF was: spr⑀† */(i, k1, k1 - 1, this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */())).spr_u215A__u2021_/* $VF was: spr⅚‡ */(j) == null) {
            }

            sprama spramaxxx__local58_20 = sprwua.spr_u222C_/* $VF was: spr∬ */(spramaxx, j);
            spramaxxx__local58_20.spr_u251C__u2020_/* $VF was: spr├† */(j);
            spramaxxx__local58_20.spr_u2476__u2020_/* $VF was: spr⑶† */(j);
            sprwua.spr_u222D_/* $VF was: spr∭ */();
            spramaxx.spr_u222D_/* $VF was: spr∭ */();
            spryeb spryeb = new spryeb(spramaxxx__local58_20, sprk, spramaxxx__local58_20, this.spr_u2031_.spr_u21A0__u203B_/* $VF was: spr↠※ */());
            sprobb sprobb = new sprobb(spramaxxx__local58_20, this.spr_u2031_.spr_u21A0__u203B_/* $VF was: spr↠※ */());
            return new sprwnd(sprobb, spryeb);
         }

         flag2 = flag;
      }
   }
}
