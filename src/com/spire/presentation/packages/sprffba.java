package com.spire.presentation.packages;

import java.awt.Color;

public class sprffba extends sprisq implements sprfca {
   public void spr_u322B__u20E1__u322B__u20E1_/* $VF was: spr㈫⃡㈫⃡ */(Color color, float f) {
   }

   public boolean spr_u2584__u322F__u20E0_/* $VF was: spr▄㈯⃠ */(sprffba sprffba) {
      if (this.size() != sprffba.size()) {
         return false;
      }

      int a;
      for (int j = a = 0; j < this.spr_u2546__u2506_/* $VF was: spr╆┆ */().size(); j = ++a) {
         if (!this.spr_u2592__u322F__u20E0_/* $VF was: spr▒㈯⃠ */(a).spr_u257A__u322B__u20E1_/* $VF was: spr╺㈫⃡ */(sprffba.spr_u2592__u322F__u20E0_/* $VF was: spr▒㈯⃠ */(a))) {
            return false;
         }
      }

      return true;
   }

   public sprxzaa spr_u2592__u322F__u20E0_/* $VF was: spr▒㈯⃠ */(int i) {
      return (sprxzaa)this.spr_u2546__u2506_/* $VF was: spr╆┆ */().get(i);
   }

   @Override
   public spraea spr_u2534_/* $VF was: spr┴ */(int i) {
      return (spraea)this.spr_u2546__u2506_/* $VF was: spr╆┆ */().get(i);
   }

   @Override
   public void spr_u2556__u00B6_/* $VF was: spr╖¶ */(sprmqja sprmqja, float f) {
      sprxzaa a = new sprxzaa();
      a.spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
      a.spr_u258B__u00B6_/* $VF was: spr▋¶ */(f);
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2546__u2506_/* $VF was: spr╆┆ */(), a);
   }
}
