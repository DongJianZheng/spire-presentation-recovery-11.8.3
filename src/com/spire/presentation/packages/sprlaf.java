package com.spire.presentation.packages;

public class sprlaf implements sprii {
   private spredf spr_u2031_;

   @Override
   public void spr_u253A_/* $VF was: spr┺ */(sprgye sprgye) {
      this.spr_u2031_ = (spredf)sprgye;
   }

   @Override
   public sprsil spr_u2503_/* $VF was: spr┃ */() {
      int i = this.spr_u2031_.spr_u2122_;
      int j = this.spr_u2031_.spr_u2026_;
      int k = this.spr_u2031_.spr_u201D_;
      int l = this.spr_u2031_.spr_u00AE_;
      int i1 = this.spr_u2031_.spr_u00AC_;
      int j1 = this.spr_u2031_.spr_uFE3B_;
      int k1 = this.spr_u2031_.spr_u2023_;
      boolean flag = this.spr_u2031_.spr_u203C_;
      boolean flag1 = this.spr_u2031_.spr_uFEFF__u2014_;
      sprhgf sprhgfxxx = null;
      boolean flag2 = flag;

      while (true) {
         sprhm sprhm;
         sprhgf sprhgfx;
         if (flag2) {
            sprhm = this.spr_u2031_.spr_u2046_ == 0
               ? sprmdf.spr_u233A__u2020_/* $VF was: spr⌺† */(i, k, k, flag1, this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */())
               : spreye.spr_u2543__u2020_/* $VF was: spr╃† */(i, l, i1, j1, j1, this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */());
            sprhgfx = sprhm.spr_u2247_/* $VF was: spr≇ */();
            sprhgfx.spr_u222F__u2020_/* $VF was: spr∯† */(3);
            sprhgfx.spr_u201D_[0]++;
         } else {
            sprhm = this.spr_u2031_.spr_u2046_ == 0
               ? sprmdf.spr_u233A__u2020_/* $VF was: spr⌺† */(i, k, k - 1, flag1, this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */())
               : spreye.spr_u2543__u2020_/* $VF was: spr╃† */(i, l, i1, j1, j1 - 1, this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */());
            sprhgf sprhgfxx;
            if ((sprhgfxxx = (sprhgfxx = sprhm.spr_u2247_/* $VF was: spr≇ */()).spr_u257F__u2021_/* $VF was: spr╿‡ */()) == null) {
               flag2 = flag;
               continue;
            }

            sprhgfx = sprhgfxx;
         }

         sprhgf sprhgfxx;
         if ((sprhgfxx = sprhgfx.spr_u215A__u2021_/* $VF was: spr⅚‡ */(j)) != null) {
            if (flag) {
               (sprhgfxxx = new sprhgf(i)).spr_u201D_[0] = 1;
            }

            sprchf sprchf;
            while ((sprchf = com.spire.presentation.packages.sprchf.spr_u2440__u2020_/* $VF was: spr⑀† */(i, k1, k1 - 1, this.spr_u2031_.spr_u257D__u2046_/* $VF was: spr╽⁆ */())).spr_u215A__u2021_/* $VF was: spr⅚‡ */(j) == null) {
            }

            sprhgf sprhgfxxx__local58_20 = sprchf.spr_u222E__uFEFF__u2014_/* $VF was: spr∮﻿— */(sprhgfxx, j);
            sprhgfxxx__local58_20.spr_u251C__u2020_/* $VF was: spr├† */(j);
            sprhgfxxx__local58_20.spr_u2476__u2020_/* $VF was: spr⑶† */(j);
            sprchf.spr_u222D_/* $VF was: spr∭ */();
            sprhgfxx.spr_u222D_/* $VF was: spr∭ */();
            sprnff sprnff = new sprnff(sprhgfxxx__local58_20, sprhm, sprhgfxxx__local58_20, this.spr_u2031_.spr_u21A0__u203B_/* $VF was: spr↠※ */());
            sprygf sprygf = new sprygf(sprhgfxxx__local58_20, this.spr_u2031_.spr_u21A0__u203B_/* $VF was: spr↠※ */());
            return new sprsil(sprygf, sprnff);
         }

         flag2 = flag;
      }
   }
}
