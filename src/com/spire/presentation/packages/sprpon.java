package com.spire.presentation.packages;

@sprtea
public class sprpon {
   private sprqjn[] spr_u201D_;
   private Integer[] spr_u2031_;

   public sprpon(Integer[] ainteger, sprqjn[] asprqjn) {
      this.spr_u2031_ = ainteger;
      this.spr_u201D_ = asprqjn;
   }

   public String spr_u2327_/* $VF was: spr⌧ */() {
      sprpon[] asprpon = new sprpon[1];
      boolean flag = true;
      asprpon[0] = this;
      return spr_u2532__u2508_/* $VF was: spr┲┈ */(asprpon);
   }

   public int spr_u2584__u2508_/* $VF was: spr▄┈ */() {
      return this.spr_u2158__u2507_/* $VF was: spr⅘┇ */().length;
   }

   public float spr_u2526__u2508_/* $VF was: spr┦┈ */(int i, float f) {
      float f1 = 0.0F;
      sprqjn[] asprqjn = this.spr_u2440__u2506_/* $VF was: spr⑀┆ */();

      int j;
      for (int k = j = 0; k < asprqjn.length; k = j) {
         float f2 = asprqjn[j].spr_u2526__u2508_/* $VF was: spr┦┈ */(i, f);
         j++;
         f1 += f2;
      }

      return f1;
   }

   public sprqjn[] spr_u2440__u2506_/* $VF was: spr⑀┆ */() {
      return this.spr_u201D_;
   }

   public Integer[] spr_u2158__u2507_/* $VF was: spr⅘┇ */() {
      return this.spr_u2031_;
   }

   public sprpon spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      Integer[] ainteger1 = new Integer[this.spr_u2158__u2507_/* $VF was: spr⅘┇ */().length];
      boolean flag = true;
      Integer[] ainteger = ainteger1;
      sprqjn[] asprqjn1 = new sprqjn[this.spr_u2440__u2506_/* $VF was: spr⑀┆ */().length];
      flag = true;
      sprqjn[] asprqjn = asprqjn1;
      System.arraycopy(this.spr_u2158__u2507_/* $VF was: spr⅘┇ */(), 0, ainteger, 0, this.spr_u2158__u2507_/* $VF was: spr⅘┇ */().length);

      int i;
      for (int j = i = 0; j < this.spr_u2440__u2506_/* $VF was: spr⑀┆ */().length; j = i) {
         sprqjn[] asprqjn2 = this.spr_u2440__u2506_/* $VF was: spr⑀┆ */();
         int k = i;
         sprqjn sprqjn = asprqjn2[i].spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
         i++;
         asprqjn[k] = sprqjn;
      }

      return new sprpon(ainteger, asprqjn);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ 2 << 1;
      int k1 = 1 << 3 ^ 2;
      int l1 = 1 << 3 ^ 1;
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

   public static String spr_u2532__u2508_/* $VF was: spr┲┈ */(sprpon[] asprpon) {
      StringBuilder stringbuilder = new StringBuilder(asprpon.length);

      int i;
      for (int i1 = i = 0; i1 < asprpon.length; i1 = ++i) {
         Integer[] ainteger;
         int j = (ainteger = asprpon[i].spr_u2158__u2507_/* $VF was: spr⅘┇ */()).length;

         int k;
         for (int l = k = 0; l < j; l = k) {
            Integer integer = ainteger[k];
            k++;
            sprghha.spr_u2018__u21C6__uFEFF__u2014_/* $VF was: spr‘⇆﻿— */(stringbuilder, sprmbka.spr_u253A__u252A_/* $VF was: spr┺┪ */(integer));
         }
      }

      return stringbuilder.toString();
   }
}
