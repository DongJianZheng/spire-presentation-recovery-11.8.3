package com.spire.presentation.packages;

@sprtea
public class sprsjo {
   private String spr_u201D_;
   private sprslo spr_u2031_;

   @sprtea
   public sprsjo(String s, sprslo sprslo) {
      this.spr_u201D_ = s;
      this.spr_u2031_ = sprslo;
   }

   @sprtea
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   @sprtea
   public sprslo spr_u257B__u2513_/* $VF was: spr╻┓ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 1 << 3 ^ 5;
      int l1 = 4 << 4 ^ 5 << 1;
      int i2 = 4 << 4 ^ (3 ^ 5) << 1;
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

   @sprtea
   public sprsjo(String s) {
      this(s, sprxmo.spr_u2020_);
   }

   @Override
   public boolean equals(Object object) {
      sprsjo sprsjo;
      if ((sprsjo = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, sprsjo.class)) == null) {
         return false;
      } else {
         return this == sprsjo
            ? true
            : this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equals(sprsjo.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
               && this.spr_u257B__u2513_/* $VF was: spr╻┓ */().spr_u250A__u21C7_/* $VF was: spr┊⇇ */().startsWith("http://www.ofdspec.org");
      }
   }
}
