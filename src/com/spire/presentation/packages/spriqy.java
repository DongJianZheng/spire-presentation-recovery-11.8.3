package com.spire.presentation.packages;

public class spriqy {
   public static byte[] spr_u2021__u258D_/* $VF was: spr‡▍ */(byte[] abyte) {
      try {
         sprhpy a;
         if ((a = new sprhpy(abyte, 0)).spr_u2020_ == 0) {
            a.spr_u2020_ = ((a.spr_u201D_ * a.spr_u2019_ + 31 & -32) >> 3) * Math.abs(a.spr_u00AE_);
         }

         if (a.spr_u00B6_ == 0 && a.spr_u2019_ < 16) {
            a.spr_u00B6_ = 1 << a.spr_u2019_;
         }

         sprbny sprbny = new sprbny(null);
         int i = 14;
         int j = a.spr_u201C_ + a.spr_u00B6_ * 4 + a.spr_u2020_;
         char[] achar = new char[2];
         boolean flag1 = true;
         achar[0] = 'B';
         achar[1] = 'M';
         sprbny.spr_u203C_ = achar;
         sprbny.spr_u2026_ = i + j;
         sprbny.spr_u201D_ = i + a.spr_u201C_ + a.spr_u00B6_ * 4;
         byte[] abyte2 = new byte[sprbny.spr_u2026_];
         boolean flag = true;
         byte[] ax = abyte2;
         sprbny.spr_u2019__u258D_/* $VF was: spr’▍ */(abyte2, 0);
         System.arraycopy(abyte, 0, ax, i, j);
         return ax;
      } catch (Exception exception) {
         spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
         return null;
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = 2 << 3 ^ 2 ^ 5;
      int i2 = 5 << 3 ^ 5;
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
