package com.spire.presentation.packages;

public class sprxcda implements sprhea {
   public byte spr_u203C_;
   public final byte[] spr_u201D_;
   public final byte[] spr_u2031_;

   public void spr_u2030__u2021_/* $VF was: spr‰‡ */() {
      int i;
      for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
         byte[] abyte = this.spr_u201D_;
         int k = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(this.spr_u2031_[i], 6);
         byte b0 = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(i, 9);
         i++;
         abyte[k] = b0;
      }
   }

   @Override
   public int spr_u00AE__u2019_/* $VF was: spr®’ */(String s, spreen spreen) {
      byte b4 = 0;
      int i;
      int i1 = i = s.length();

      while (i1 > 0 && this.spr_u25CD__u201D_/* $VF was: spr◍” */(s.charAt(i - 1))) {
         i1 = --i;
      }

      int j = 0;
      int k = i - 4;
      int l;
      i1 = l = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, j, k);

      while (i1 < k) {
         byte[] abyte3 = this.spr_u201D_;
         char c3 = s.charAt(l);
         l++;
         byte b0 = abyte3[c3];
         j = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, l, k);
         byte[] abyte2 = this.spr_u201D_;
         char c2 = s.charAt(j);
         j++;
         byte b1 = abyte2[c2];
         j = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, j, k);
         byte[] abyte1 = this.spr_u201D_;
         char c1 = s.charAt(j);
         j++;
         byte b2 = abyte1[c1];
         j = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, j, k);
         byte[] abyte = this.spr_u201D_;
         char c0 = s.charAt(j);
         j++;
         byte b3 = abyte[c0];
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(
            spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) << 2 | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6) >> 4, 9)
         );
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(
            spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6) << 4 | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b2, 6) >> 2, 9)
         );
         Integer integer = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b2, 6) << 6 | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b3, 6);
         b4 += 3;
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(integer, 9));
         i1 = l = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, j, k);
      }

      return b4 + this.spr_u2042__u2159_/* $VF was: spr⁂⅙ */(spreen, s.charAt(i - 4), s.charAt(i - 3), s.charAt(i - 2), s.charAt(i - 1));
   }

   @Override
   public int spr_u2524__u2019_/* $VF was: spr┤’ */(byte[] abyte, int i, int j, spreen spreen) {
      byte b4 = 0;
      int k;
      int k1 = k = i + j;

      while (true) {
         if (k1 <= i) {
            k1 = i;
            break;
         }

         if (!this.spr_u25CD__u201D_/* $VF was: spr◍” */(spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(abyte[k - 1], 6))) {
            k1 = i;
            break;
         }

         k1 = --k;
      }

      int l = k1;
      int i1 = k - 4;
      int j1;
      k1 = j1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, l, i1);

      while (k1 < i1) {
         byte[] abyte4 = this.spr_u201D_;
         Byte obyte3 = abyte[j1];
         j1++;
         byte b0 = abyte4[spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(obyte3, 6)];
         l = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, j1, i1);
         byte[] abyte3 = this.spr_u201D_;
         Byte obyte2 = abyte[l];
         l++;
         byte b1 = abyte3[spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(obyte2, 6)];
         l = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, l, i1);
         byte[] abyte2 = this.spr_u201D_;
         Byte obyte1 = abyte[l];
         l++;
         byte b2 = abyte2[spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(obyte1, 6)];
         l = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, l, i1);
         byte[] abyte1 = this.spr_u201D_;
         Byte obyte = abyte[l];
         l++;
         byte b3 = abyte1[spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(obyte, 6)];
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(
            spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b0, 6) << 2 | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6) >> 4, 9)
         );
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(
            spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b1, 6) << 4 | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b2, 6) >> 2, 9)
         );
         Integer integer = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b2, 6) << 6 | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(b3, 6);
         b4 += 3;
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */(integer, 9));
         k1 = j1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, l, i1);
      }

      return b4
         + this.spr_u2042__u2159_/* $VF was: spr⁂⅙ */(
            spreen,
            spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(abyte[k - 4], 6),
            spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(abyte[k - 3], 6),
            spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(abyte[k - 2], 6),
            spresca.spr_u2023__u2158_/* $VF was: spr‣⅘ */(abyte[k - 1], 6)
         );
   }

   @Override
   public int spr_u2523__u2019_/* $VF was: spr┣’ */(byte[] abyte, int i, int j, spreen spreen) {
      int k = j % 3;
      int l = j - k;

      int l1;
      for (int l3 = l1 = i; l3 < i + l; l3 = l1) {
         int i1 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[l1], 6) & 0xFF;
         int j1 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[l1 + 1], 6) & 0xFF;
         int k1 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[l1 + 2], 6) & 0xFF;
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(
            this.spr_u2031_[spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i1, 9), 10) >> 2, 10) & 63]
         );
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(
            this.spr_u2031_[(i1 << 4 | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(j1, 9), 10) >> 4, 10))
               & 63]
         );
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(
            this.spr_u2031_[(j1 << 2 | spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(k1, 9), 10) >> 6, 10))
               & 63]
         );
         int i4 = k1 & 63;
         l1 += 3;
         spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u2031_[i4]);
      }

      int k3;
      switch (k) {
         case 1:

            int j3;
            l1 = (j3 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i + l], 6) & 0xFF) >> 2 & 63;
            int i3 = j3 << 4 & 63;
            k3 = l;
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u2031_[l1]);
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u2031_[i3]);
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u203C_);
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u203C_);
            break;
         case 2:
            int k2 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i + l], 6) & 0xFF;
            int l2 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(abyte[i + l + 1], 6) & 0xFF;
            l1 = k2 >> 2 & 63;
            int i2 = (k2 << 4 | l2 >> 4) & 63;
            int j2 = l2 << 2 & 63;
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u2031_[l1]);
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u2031_[i2]);
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u2031_[j2]);
            spreen.spr_u00AE__u2503_/* $VF was: spr®┃ */(this.spr_u203C_);
         case 0:
         default:
            k3 = l;
      }

      return k3 / 3 * 4 + (k == 0 ? 0 : 4);
   }

   public sprxcda() {
      byte[] abyte1 = new byte[64];
      boolean flag1 = true;
      abyte1[0] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('A', 4);
      abyte1[1] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('B', 4);
      abyte1[2] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('C', 4);
      abyte1[3] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('D', 4);
      abyte1[4] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('E', 4);
      abyte1[5] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('F', 4);
      abyte1[6] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('G', 4);
      abyte1[7] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('H', 4);
      abyte1[8] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('I', 4);
      abyte1[9] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('J', 4);
      abyte1[10] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('K', 4);
      abyte1[11] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('L', 4);
      abyte1[12] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('M', 4);
      abyte1[13] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('N', 4);
      abyte1[14] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('O', 4);
      abyte1[15] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('P', 4);
      abyte1[16] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('Q', 4);
      abyte1[17] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('R', 4);
      abyte1[18] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('S', 4);
      abyte1[19] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('T', 4);
      abyte1[20] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('U', 4);
      abyte1[21] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('V', 4);
      abyte1[22] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('W', 4);
      abyte1[23] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('X', 4);
      abyte1[24] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('Y', 4);
      abyte1[25] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('Z', 4);
      abyte1[26] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('a', 4);
      abyte1[27] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('b', 4);
      abyte1[28] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('c', 4);
      abyte1[29] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('d', 4);
      abyte1[30] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('e', 4);
      abyte1[31] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('f', 4);
      abyte1[32] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('g', 4);
      abyte1[33] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('h', 4);
      abyte1[34] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('i', 4);
      abyte1[35] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('j', 4);
      abyte1[36] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('k', 4);
      abyte1[37] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('l', 4);
      abyte1[38] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('m', 4);
      abyte1[39] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('n', 4);
      abyte1[40] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('o', 4);
      abyte1[41] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('p', 4);
      abyte1[42] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('q', 4);
      abyte1[43] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('r', 4);
      abyte1[44] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('s', 4);
      abyte1[45] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('t', 4);
      abyte1[46] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('u', 4);
      abyte1[47] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('v', 4);
      abyte1[48] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('w', 4);
      abyte1[49] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('x', 4);
      abyte1[50] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('y', 4);
      abyte1[51] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('z', 4);
      abyte1[52] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('0', 4);
      abyte1[53] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('1', 4);
      abyte1[54] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('2', 4);
      abyte1[55] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('3', 4);
      abyte1[56] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('4', 4);
      abyte1[57] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('5', 4);
      abyte1[58] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('6', 4);
      abyte1[59] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('7', 4);
      abyte1[60] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('8', 4);
      abyte1[61] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('9', 4);
      abyte1[62] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('+', 4);
      abyte1[63] = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('/', 4);
      this.spr_u2031_ = abyte1;
      this.spr_u203C_ = spresca.spr_u2507__u2158_/* $VF was: spr┇⅘ */('=', 4);
      byte[] abyte = new byte[128];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u2030__u2021_/* $VF was: spr‰‡ */();
   }


   private boolean spr_u25CD__u201D_(char arg0) {
      return arg0 == 10 || arg0 == 13 || arg0 == 9 || arg0 == 32;
   }

   private int spr_u2022__u2021_(String arg0, int arg1, int arg2) {
      for(int var10000 = arg1; var10000 < arg2 && this.spr_u25CD__u201D_(arg0.charAt(arg1)); var10000 = arg1) {
         ++arg1;
      }

      return arg1;
   }

   private int spr_u2042__u2159_(spreen arg0, char arg1, char arg2, char arg3, char arg4) {
      if (arg3 == spresca.spr_u232E__u2158_(this.spr_u203C_, 6)) {
         byte var11 = this.spr_u201D_[arg1];
         byte var13 = this.spr_u201D_[arg2];
         arg0.spr_u00AE__u2503_(spresca.spr_u2507__u2158_(spresca.spr_u232E__u2158_(var11, 6) << 2 | spresca.spr_u232E__u2158_(var13, 6) >> 4, 9));
         return 1;
      } else if (arg4 == spresca.spr_u232E__u2158_(this.spr_u203C_, 6)) {
         byte var10 = this.spr_u201D_[arg1];
         byte var12 = this.spr_u201D_[arg2];
         byte var14 = this.spr_u201D_[arg3];
         arg0.spr_u00AE__u2503_(spresca.spr_u2507__u2158_(spresca.spr_u232E__u2158_(var10, 6) << 2 | spresca.spr_u232E__u2158_(var12, 6) >> 4, 9));
         arg0.spr_u00AE__u2503_(spresca.spr_u2507__u2158_(spresca.spr_u232E__u2158_(var12, 6) << 4 | spresca.spr_u232E__u2158_(var14, 6) >> 2, 9));
         return 2;
      } else {
         byte var6 = this.spr_u201D_[arg1];
         byte var7 = this.spr_u201D_[arg2];
         byte var8 = this.spr_u201D_[arg3];
         byte var9 = this.spr_u201D_[arg4];
         arg0.spr_u00AE__u2503_(spresca.spr_u2507__u2158_(spresca.spr_u232E__u2158_(var6, 6) << 2 | spresca.spr_u232E__u2158_(var7, 6) >> 4, 9));
         arg0.spr_u00AE__u2503_(spresca.spr_u2507__u2158_(spresca.spr_u232E__u2158_(var7, 6) << 4 | spresca.spr_u232E__u2158_(var8, 6) >> 2, 9));
         arg0.spr_u00AE__u2503_(spresca.spr_u2507__u2158_(spresca.spr_u232E__u2158_(var8, 6) << 6 | spresca.spr_u232E__u2158_(var9, 6), 9));
         return 3;
      }
   }

   private int spr_uFE3C__u201D_(byte[] arg0, int arg1, int arg2) {
      for(int var10000 = arg1; var10000 < arg2 && this.spr_u25CD__u201D_(spresca.spr_u2023__u2158_(arg0[arg1], 6)); var10000 = arg1) {
         ++arg1;
      }

      return arg1;
   }
}
