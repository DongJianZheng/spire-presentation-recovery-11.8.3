package com.spire.presentation.packages;

public class spruuia {
   private int spr_u2031_ = 0;

   public spruuia() {
   }

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprsjfa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000!:! ~"))
         .append(sprleja.spr_u322F__u20E0__u232D__uFEFF__u2014_/* $VF was: spr㈯⃠⌭﻿— */(sprlqia.class, this.spr_u2031_))
         .toString();
   }

   public spruuia(int i) {
      if (i >= 0 && i <= 6) {
         this.spr_u2031_ = i;
      } else {
         throw new sprawja("level");
      }
   }

   public int spr_u203C__u2508_/* $VF was: spr‼┈ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 4 ^ 4 << 1;
      int k1 = 5 << 3 ^ 5;
      int l1 = 5 << 4 ^ 5;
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
}
