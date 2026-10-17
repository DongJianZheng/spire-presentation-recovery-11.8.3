package com.spire.presentation.packages;

public abstract class sprzye {
   public static final char spr_u201C_ = 'U';
   public static final char spr_u2018_ = 'Z';
   public static final char spr_u2020_ = 'L';
   public int spr_u2026_;
   public int spr_u203C_;
   public static final char spr_u201D_ = 'R';
   public static final char spr_u2031_ = 'I';

   public abstract sprcye spr_u2546__u222E_/* $VF was: spr╆∮ */(sprcye sprcye);

   public abstract sprcye spr_u25A8__u222D_/* $VF was: spr▨∭ */(sprcye sprcye);

   public abstract boolean spr_u21AE_/* $VF was: spr↮ */();

   public abstract byte[] spr_u2018_/* $VF was: spr‘ */();

   public int spr_u2546__u2046_/* $VF was: spr╆⁆ */() {
      return this.spr_u203C_;
   }

   @Override
   public abstract String toString();

   public abstract sprzye spr_u215D__u222D_/* $VF was: spr⅝∭ */(sprzye sprzye);

   public abstract sprzye spr_u2586__u2021_/* $VF was: spr▆‡ */();

   public abstract sprzye spr_u2578__u222D_/* $VF was: spr╸∭ */(sprwff sprwff);

   public int spr_u21AE__u2046_/* $VF was: spr↮⁆ */() {
      return this.spr_u2026_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 3 ^ 2 ^ 5;
      int k1 = 4 << 4 ^ 4 << 1;
      int l1 = (3 ^ 5) << 3 ^ 3;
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
