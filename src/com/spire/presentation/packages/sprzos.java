package com.spire.presentation.packages;

public abstract class sprzos {
   private sprfcs spr_u201D_;
   private sprfcs spr_u2031_;

   public sprfcs spr_u2512__u00AC_/* $VF was: spr┒¬ */() {
      return this.spr_u201D_;
   }

   public sprfcs spr_u2026__u00A9_/* $VF was: spr…© */() {
      return this.spr_u2031_;
   }

   public void spr_u2590__u2546_/* $VF was: spr▐╆ */() {
      this.spr_u201D_ = new sprfcs(
         this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (this.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()),
         this.spr_u2031_.spr_u3181_() - (this.spr_u201D_.spr_u3181_() - this.spr_u2031_.spr_u3181_())
      );
   }

      public sprzos(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }


   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 5 << 1;
      int l1 = 5 << 3 ^ 1;
      int i2 = 4 << 4 ^ 2 << 2 ^ 1;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }
}
