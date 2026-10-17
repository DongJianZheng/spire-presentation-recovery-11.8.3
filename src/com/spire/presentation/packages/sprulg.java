package com.spire.presentation.packages;

import java.io.IOException;

public class sprulg {
   private sprlem spr_u203C_;
   private sprrvm spr_u201D_ = new sprrvm();
   private sprco spr_u2031_;

   public sprulg(sprpxl sprpxl) throws IOException {
      this(sprpxl.spr_u2509__u201D_/* $VF was: spr┉” */());
   }

   public sprulg spr_u00B6__u2327_/* $VF was: spr¶⌧ */(sprlem sprlem, sprco sprco) {
      this.spr_u201D_.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprurm(sprlem, new sprocn(sprco)));
      return this;
   }

   public sprulg(sprndm sprndm) throws IOException {
      this.spr_u203C_ = sprdl.spr_u250F_;
      this.spr_u2031_ = new sprtom(sprdl.spr_u2449_, new sprfvg(sprndm.spr_u2018_/* $VF was: spr‘ */()));
   }

   public sprulg(sprcom sprcom, sprmh sprmh) {
      this.spr_u203C_ = sprdl.spr_u322B__u20E1_;
      this.spr_u2031_ = new sprclg(sprcom).spr_u2542__u2327_/* $VF was: spr╂⌧ */(sprmh).spr_u2509__u201D_/* $VF was: spr┉” */();
   }

   public sprulg(sprcom sprcom) {
      this.spr_u203C_ = sprdl.spr_u250E_;
      this.spr_u2031_ = sprcom;
   }

   public sprulg(sprffm sprffm) throws IOException {
      this.spr_u203C_ = sprdl.spr_u21A1_;
      this.spr_u2031_ = new sprtom(sprdl.spr_u2510_, new sprfvg(sprffm.spr_u2018_/* $VF was: spr‘ */()));
   }

   public sprypg spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprypg(new sprkam(this.spr_u203C_, this.spr_u2031_, new sprocn(this.spr_u201D_)));
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l1 = (3 ^ 5) << 4 ^ 5;
      int i2 = 4 << 4 ^ 1 << 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int j1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int k1 = 2;
      int l = j1;
      int i = l1;

      while (l >= 0) {
         int i1 = j;
         char c0 = s.charAt(j);
         j--;
         achar[i1] = (char)(c0 ^ i);
         if (j < 0) {
            break;
         }

         k1 = j--;
         achar[k1] = (char)(s.charAt(k1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprulg(sprtpl sprtpl) throws IOException {
      this(sprtpl.spr_u2509__u201D_/* $VF was: spr┉” */());
   }
}
