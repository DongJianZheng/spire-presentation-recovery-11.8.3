package com.spire.presentation.packages;

@sprtea
public abstract class sprkqo {
   @sprtea
   public byte[] spr_u21C7_/* $VF was: spr⇇ */() {
      sprpdja sprpdja = this.spr_u2523__u2524_/* $VF was: spr┣┤ */();

      try {
         return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   @sprtea
   public sprpdja spr_u2523__u2524_/* $VF was: spr┣┤ */() {
      sprpdja sprpdja = new sprpdja();
      sprruo sprruo = new sprruo(sprpdja);
      this.spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo);
      return sprpdja;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int k1 = 1 << 3 ^ 2;
      int l1 = 4 << 4 ^ 3 << 1;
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

   @sprtea
   public abstract void spr_u2590__u251C_/* $VF was: spr▐├ */(sprruo sprruo);
}
