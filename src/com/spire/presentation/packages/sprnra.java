package com.spire.presentation.packages;

public abstract class sprnra {
   public static final char spr_u201C_ = 'I';
   public static final char spr_u2018_ = 'Z';
   public int spr_u2020_;
   public static final char spr_u2026_ = 'L';
   public static final char spr_u203C_ = 'U';
   public int spr_u201D_;
   public static final char spr_u2031_ = 'R';

   public abstract sprula spr_u2553__u2046_/* $VF was: spr╓⁆ */(sprula sprula);

   public abstract sprnra spr_u2586__u2021_/* $VF was: spr▆‡ */();

   @Override
   public abstract String toString();

   public abstract sprula spr_u203C__u2046_/* $VF was: spr‼⁆ */(sprula sprula);

   public abstract boolean spr_u21AE_/* $VF was: spr↮ */();

   public abstract sprnra spr_u2590__u2020_/* $VF was: spr▐† */(sprkqa sprkqa);

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 3 << 2 ^ 1;
      int k1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int l1 = (3 ^ 5) << 3 ^ 1;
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

   public abstract sprnra spr_u257F__u2046_/* $VF was: spr╿⁆ */(sprnra sprnra);

   public int spr_u21AE__u2046_/* $VF was: spr↮⁆ */() {
      return this.spr_u2020_;
   }

   public abstract byte[] spr_u2018_/* $VF was: spr‘ */();

   public int spr_u2546__u2046_/* $VF was: spr╆⁆ */() {
      return this.spr_u201D_;
   }
}
