package com.spire.presentation.packages;

public final class spryhs {
   public double spr_u00A9_;
   public spryhs spr_u2019_;
   public spryhs spr_u00B6_;
   private double spr_u201C_;
   public boolean spr_u2018_;
   public boolean spr_u2020_;
   public boolean spr_u2026_;
   public sprfcs spr_u203C_;
   private double spr_u201D_;
   public spryhs spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 5;
      int k1 = 5 << 3 ^ 2 ^ 5;
      int l1 = 1 << 3 ^ 2 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public double spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u201C_;
   }

   public double spr_u3181_() {
      return this.spr_u201D_;
   }

   public spryhs(sprfcs sprfcs, spryhs spryhs) {
      this(sprfcs);
      this.spr_u2019_ = spryhs;
   }

   public spryhs(sprfcs sprfcs) {
      this.spr_u201C_ = sprfcs.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      this.spr_u201D_ = sprfcs.spr_u3181_();
      this.spr_u203C_ = sprfcs;
      this.spr_u2031_ = null;
      this.spr_u00B6_ = null;
      this.spr_u2018_ = false;
      this.spr_u2020_ = false;
      this.spr_u2019_ = null;
      this.spr_u00A9_ = 0.0;
      this.spr_u2026_ = false;
   }
}
