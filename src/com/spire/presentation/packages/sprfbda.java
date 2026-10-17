package com.spire.presentation.packages;

public class sprfbda implements sprhea {
   public static final byte[] spr_u201D_;
   private static final byte[] spr_u2031_;

   static {
      byte[] abyte = new byte[16];
      byte b0 = 1;
      abyte[0] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('0', 4);
      abyte[1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('1', 4);
      abyte[2] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('2', 4);
      abyte[3] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('3', 4);
      abyte[4] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('4', 4);
      abyte[5] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('5', 4);
      abyte[6] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('6', 4);
      abyte[7] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('7', 4);
      abyte[8] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('8', 4);
      abyte[9] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('9', 4);
      abyte[10] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('a', 4);
      abyte[11] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('b', 4);
      abyte[12] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('c', 4);
      abyte[13] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('d', 4);
      abyte[14] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('e', 4);
      abyte[15] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('f', 4);
      spr_u2031_ = abyte;
      abyte = new byte[128];
      spr_u201D_ = abyte;

      int i;
      for (int j = i = 0; j < spr_u2031_.length; j = i) {
         abyte = spr_u201D_;
         int k = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spr_u2031_[i], 6);
         b0 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i, 9);
         i++;
         abyte[k] = b0;
      }

      spr_u201D_[65] = spr_u201D_[97];
      spr_u201D_[66] = spr_u201D_[98];
      spr_u201D_[67] = spr_u201D_[99];
      spr_u201D_[68] = spr_u201D_[100];
      spr_u201D_[69] = spr_u201D_[101];
      spr_u201D_[70] = spr_u201D_[102];
   }

   @Override
   public int spr_u00AE__u2019_/* $VF was: spr®’ */(String s, spreen spreen) {
      int i = 0;
      int j;
      int l = j = s.length();

      while (l > 0 && this.spr_u25CD__u201D_/* $VF was: spr◍” */(s.charAt(j - 1))) {
         l = --j;
      }

      int k;
      for (l = k = 0; l < j; l = k) {
         l = k;

         while (l < j && this.spr_u25CD__u201D_/* $VF was: spr◍” */(s.charAt(k))) {
            l = ++k;
         }

         byte[] abyte = spr_u201D_;
         char c0 = s.charAt(k);
         k++;
         byte b0 = abyte[c0];
         l = k;

         while (l < j && this.spr_u25CD__u201D_/* $VF was: spr◍” */(s.charAt(k))) {
            l = ++k;
         }

         byte[] abyte1 = spr_u201D_;
         c0 = s.charAt(k);
         k++;
         byte b1 = abyte1[c0];
         Integer integer = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) << 4 | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6);
         i++;
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(integer, 9));
      }

      return i;
   }

   @Override
   public int spr_u2523__u2019_/* $VF was: spr┣’ */(byte[] abyte, int i, int j, spreen spreen) {
      int k;
      for (int i1 = k = i; i1 < i + j; i1 = k) {
         int l = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[k], 6);
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spr_u2031_[l >> 4]);
         int j1 = l & 15;
         k++;
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spr_u2031_[j1]);
      }

      return j * 2;
   }

   @Override
   public int spr_u2524__u2019_/* $VF was: spr┤’ */(byte[] abyte, int i, int j, spreen spreen) {
      int k = 0;
      int l;
      int j1 = l = i + j;

      while (true) {
         if (j1 <= i) {
            j1 = i;
            break;
         }

         if (!this.spr_u25CD__u201D_/* $VF was: spr◍” */(spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(abyte[l - 1], 6))) {
            j1 = i;
            break;
         }

         j1 = --l;
      }

      int i1 = j1;

      for (j1 = i1; j1 < l; j1 = i1) {
         j1 = i1;

         while (j1 < l && this.spr_u25CD__u201D_/* $VF was: spr◍” */(spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(abyte[i1], 6))) {
            j1 = ++i1;
         }

         byte[] abyte1 = spr_u201D_;
         Byte obyte = abyte[i1];
         i1++;
         byte b0 = abyte1[spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(obyte, 6)];
         j1 = i1;

         while (j1 < l && this.spr_u25CD__u201D_/* $VF was: spr◍” */(spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(abyte[i1], 6))) {
            j1 = ++i1;
         }

         byte[] abyte2 = spr_u201D_;
         obyte = abyte[i1];
         i1++;
         byte b1 = abyte2[spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(obyte, 6)];
         Integer integer = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) << 4 | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6);
         k++;
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(integer, 9));
      }

      return k;
   }

   private boolean spr_u25CD__u201D_(char arg0) {
      return arg0 == 10 || arg0 == 13 || arg0 == 9 || arg0 == 32;
   }
}
