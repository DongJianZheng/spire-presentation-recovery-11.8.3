package com.spire.presentation.packages;

public final class sprrbia {
   public boolean spr_u201D_;
   private sprzdia spr_u2031_;

   public String spr_u2019__u222E__uFEFF__u2014_/* $VF was: spr’∮﻿— */() {
      return this.spr_u2031_.spr_u201D_;
   }

   public String spr_u2520__u250E_/* $VF was: spr┠┎ */() {
      return this.spr_u2031_.spr_u2026_;
   }

   public int spr_u2587__u2440_/* $VF was: spr▇⑀ */() {
      return this.spr_u2031_.spr_u203C_;
   }

   public boolean spr_u2511__u222D__uFEFF__u2014_/* $VF was: spr┑∭﻿— */() {
      return false;
   }

   public boolean spr_u2326__u222E__uFEFF__u2014_/* $VF was: spr⌦∮﻿— */() {
      return this.spr_u201D_;
   }

   public String spr_u250B__u222D__uFEFF__u2014_/* $VF was: spr┋∭﻿— */() {
      return new StringBuilder().insert(0, this.spr_u2031_.spr_u2026_).append("\\").append(this.spr_u2031_.spr_u201D_).toString();
   }

   public boolean spr_u215A__u232B_/* $VF was: spr⅚⌫ */() {
      return true;
   }

   public sprrbia(sprzdia sprzdia) {
      this.spr_u2031_ = sprzdia;
      this.spr_u201D_ = true;
   }

   public boolean spr_u2444__u222E__uFEFF__u2014_/* $VF was: spr⑄∮﻿— */() {
      return true;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int l1 = (2 ^ 5) << 4 ^ 5 << 1;
      int i2 = (3 ^ 5) << 4 ^ 2 << 1;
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

   public int spr_u2539__u222D__uFEFF__u2014_/* $VF was: spr┹∭﻿— */() {
      return this.spr_u2031_.spr_u2020_;
   }

   public boolean spr_u258D__u222D__uFEFF__u2014_/* $VF was: spr▍∭﻿— */() {
      return false;
   }

   public boolean spr_u25A1__u222D__uFEFF__u2014_/* $VF was: spr□∭﻿— */() {
      return false;
   }

   public boolean spr_u2543__u2593_/* $VF was: spr╃▓ */() {
      return false;
   }
}
