package com.spire.presentation.packages;

@sprtea
public class sprhlaa implements Cloneable {
   private String spr_u203C_;
   private String spr_u201D_;
   private String spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 1 << 1;
      int k1 = 4 << 4 ^ 3 << 1;
      int l1 = 5 << 4 ^ 3 << 1;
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

   public sprhlaa spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return (sprhlaa)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   @sprtea
   public sprhlaa(String s, String s1, String s2) {
      this.spr_u2031_ = s;
      this.spr_u201D_ = s1;
      this.spr_u203C_ = s2;
   }

   @sprtea
   public String spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u203C_;
   }

   @sprtea
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u2031_;
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   @sprtea
   public String spr_u250A__u21C7_/* $VF was: spr┊⇇ */() {
      return this.spr_u201D_;
   }
}
