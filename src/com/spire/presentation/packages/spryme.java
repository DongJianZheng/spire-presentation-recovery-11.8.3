package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class spryme implements sprtf {
   public byte spr_u203C_;
   public final byte[] spr_u201D_;
   public final byte[] spr_u2031_;

   public int spr_u222B_/* $VF was: spr∫ */(byte[] abyte, int i, int j, byte[] abyte1, int k) throws IOException {
      int l = i;
      int i1 = i + j - 2;
      int j1 = k;

      for (int j3 = l; j3 < i1; j3 = l) {
         byte b0 = abyte[l];
         int k3 = abyte[++l] & 255;
         l++;
         int k1 = k3;
         j3 = abyte[l] & 255;
         l++;
         int l1 = j3;
         abyte1[j1++] = this.spr_u201D_[b0 >>> 2 & 63];
         abyte1[j1++] = this.spr_u201D_[(b0 << 4 | k1 >>> 4) & 63];
         abyte1[j1++] = this.spr_u201D_[(k1 << 2 | l1 >>> 6) & 63];
         abyte1[j1++] = this.spr_u201D_[l1 & 63];
      }

      int l2;
      switch (j - (l - i)) {
         case 1:

            l2 = abyte[l] & 255;
            l++;
            int j2 = l2;
            abyte1[j1++] = this.spr_u201D_[j2 >>> 2 & 63];
            abyte1[j1++] = this.spr_u201D_[j2 << 4 & 63];
            abyte1[j1++] = this.spr_u203C_;
            abyte1[j1++] = this.spr_u203C_;
            l2 = j1;
            break;
         case 2:
            int i3 = abyte[l] & 255;
            l++;
            int i2 = i3;
            l2 = abyte[l] & 255;
            l++;
            int k2 = l2;
            abyte1[j1++] = this.spr_u201D_[i2 >>> 2 & 63];
            abyte1[j1++] = this.spr_u201D_[(i2 << 4 | k2 >>> 4) & 63];
            abyte1[j1++] = this.spr_u201D_[k2 << 2 & 63];
            abyte1[j1++] = this.spr_u203C_;
            l2 = j1;
            break;
         default:
            l2 = j1;
      }

      return l2 - k;
   }

   @Override
   public int spr_u3004_/* $VF was: spr〄 */(int i) {
      return i / 4 * 3;
   }

   @Override
   public int spr_u2013_/* $VF was: spr– */(byte[] abyte, int i, int j, OutputStream outputstream) throws IOException {
      byte[] abyte2 = new byte[54];
      int l3 = 1;
      byte[] abyte1 = abyte2;
      int k = 0;
      byte b4 = 0;
      int l;
      int l2;
      int k2 = l = i + j;

      while (true) {
         if (k2 <= i) {
            l2 = l;
            break;
         }

         if (!this.spr_u25CD__u201D_/* $VF was: spr◍” */((char)abyte[l - 1])) {
            l2 = l;
            break;
         }

         k2 = --l;
      }

      if (l2 == 0) {
         return 0;
      }

      int i1 = 0;

      int j1;
      for (int i3 = j1 = l; i3 > i && i1 != 4; i3 = --j1) {
         if (!this.spr_u25CD__u201D_/* $VF was: spr◍” */((char)abyte[j1 - 1])) {
            i1++;
         }
      }

      int j3 = i1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, i, j1);

      while (j3 < j1) {
         byte b6 = abyte[i1];
         i1++;
         byte b0 = this.spr_u2031_[b6];
         i1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, i1, j1);
         byte b5 = abyte[i1];
         i1++;
         byte b1 = this.spr_u2031_[b5];
         i1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, i1, j1);
         int j4 = abyte[i1];
         i1++;
         byte b2 = this.spr_u2031_[j4];
         i1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, i1, j1);
         int k3 = abyte[i1];
         i1++;
         byte b3 = this.spr_u2031_[k3];
         if ((b0 | b1 | b2 | b3) < 0) {
            throw new IOException(sprtip.spr_u2156__u201C_/* $VF was: spr⅖“ */("zwex\u007fpw9pqrkrzg|aj3|}z|l}mvkv}3p}9qx`|%-3}rmr"));
         }

         int i4 = k;
         j4 = b0 << 2;
         k++;
         abyte1[i4] = (byte)(j4 | b1 >> 4);
         l3 = k;
         i4 = b1 << 4;
         k++;
         abyte1[l3] = (byte)(i4 | b2 >> 2);
         k3 = k;
         l3 = b2 << 6;
         k++;
         abyte1[k3] = (byte)(l3 | b3);
         if (k == abyte1.length) {
            outputstream.write(abyte1);
            k = 0;
         }

         b4 += 3;
         j3 = i1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, i1, j1);
      }

      if (k > 0) {
         outputstream.write(abyte1, 0, k);
      }

      int k1;
      int l1;
      int i2;
      int j2 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(
         abyte,
         (
               i2 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(
                  abyte, (l1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, (k1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, i1, l)) + 1, l)) + 1, l
               )
            )
            + 1,
         l
      );
      return b4 + this.spr_u215B__u201D_/* $VF was: spr⅛” */(outputstream, (char)abyte[k1], (char)abyte[l1], (char)abyte[i2], (char)abyte[j2]);
   }

   public void spr_u2030__u2021_/* $VF was: spr‰‡ */() {
      int i;
      for (int k = i = 0; k < this.spr_u2031_.length; k = i) {
         this.spr_u2031_[i++] = -1;
      }

      for (int j = i = 0; j < this.spr_u201D_.length; j = i) {
         byte b0 = this.spr_u201D_[i];
         byte b1 = (byte)i;
         i++;
         this.spr_u2031_[b0] = b1;
      }
   }

   public spryme() {
      byte[] abyte1 = new byte[64];
      boolean flag1 = true;
      abyte1[0] = 65;
      abyte1[1] = 66;
      abyte1[2] = 67;
      abyte1[3] = 68;
      abyte1[4] = 69;
      abyte1[5] = 70;
      abyte1[6] = 71;
      abyte1[7] = 72;
      abyte1[8] = 73;
      abyte1[9] = 74;
      abyte1[10] = 75;
      abyte1[11] = 76;
      abyte1[12] = 77;
      abyte1[13] = 78;
      abyte1[14] = 79;
      abyte1[15] = 80;
      abyte1[16] = 81;
      abyte1[17] = 82;
      abyte1[18] = 83;
      abyte1[19] = 84;
      abyte1[20] = 85;
      abyte1[21] = 86;
      abyte1[22] = 87;
      abyte1[23] = 88;
      abyte1[24] = 89;
      abyte1[25] = 90;
      abyte1[26] = 97;
      abyte1[27] = 98;
      abyte1[28] = 99;
      abyte1[29] = 100;
      abyte1[30] = 101;
      abyte1[31] = 102;
      abyte1[32] = 103;
      abyte1[33] = 104;
      abyte1[34] = 105;
      abyte1[35] = 106;
      abyte1[36] = 107;
      abyte1[37] = 108;
      abyte1[38] = 109;
      abyte1[39] = 110;
      abyte1[40] = 111;
      abyte1[41] = 112;
      abyte1[42] = 113;
      abyte1[43] = 114;
      abyte1[44] = 115;
      abyte1[45] = 116;
      abyte1[46] = 117;
      abyte1[47] = 118;
      abyte1[48] = 119;
      abyte1[49] = 120;
      abyte1[50] = 121;
      abyte1[51] = 122;
      abyte1[52] = 48;
      abyte1[53] = 49;
      abyte1[54] = 50;
      abyte1[55] = 51;
      abyte1[56] = 52;
      abyte1[57] = 53;
      abyte1[58] = 54;
      abyte1[59] = 55;
      abyte1[60] = 56;
      abyte1[61] = 57;
      abyte1[62] = 43;
      abyte1[63] = 47;
      this.spr_u201D_ = abyte1;
      this.spr_u203C_ = 61;
      byte[] abyte = new byte[128];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u2030__u2021_/* $VF was: spr‰‡ */();
   }

   @Override
   public int spr_u2026_/* $VF was: spr… */(String s, OutputStream outputstream) throws IOException {
      byte[] abyte1 = new byte[54];
      int l3 = 1;
      byte[] abyte = abyte1;
      int i = 0;
      byte b4 = 0;
      int j;
      int j2;
      int i2 = j = s.length();

      while (true) {
         if (i2 <= 0) {
            j2 = j;
            break;
         }

         if (!this.spr_u25CD__u201D_/* $VF was: spr◍” */(s.charAt(j - 1))) {
            j2 = j;
            break;
         }

         i2 = --j;
      }

      if (j2 == 0) {
         return 0;
      }

      int k = 0;

      int l;
      for (int k2 = l = j; k2 > 0 && k != 4; k2 = --l) {
         if (!this.spr_u25CD__u201D_/* $VF was: spr◍” */(s.charAt(l - 1))) {
            k++;
         }
      }

      int l2 = k = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, 0, l);

      while (l2 < l) {
         byte[] abyte4 = this.spr_u2031_;
         char c1 = s.charAt(k);
         k++;
         byte b0 = abyte4[c1];
         k = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, k, l);
         byte[] abyte3 = this.spr_u2031_;
         char c0 = s.charAt(k);
         k++;
         byte b1 = abyte3[c0];
         k = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, k, l);
         byte[] abyte2 = this.spr_u2031_;
         int i4 = s.charAt(k);
         k++;
         byte b2 = abyte2[i4];
         k = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, k, l);
         abyte1 = this.spr_u2031_;
         int k3 = s.charAt(k);
         k++;
         byte b3 = abyte1[k3];
         if ((b0 | b1 | b2 | b3) < 0) {
            throw new IOException(sprove.spr_u2156__u201C_/* $VF was: spr⅖“ */("w(h'r/zf}.\u007f4\u007f%j#l5>#p%q3p2{4{\">/pf|'m#(r>\"\u007f2\u007f"));
         }

         int i3 = i;
         i4 = b0 << 2;
         i++;
         abyte[i3] = (byte)(i4 | b1 >> 4);
         l3 = i;
         int j3 = b1 << 4;
         i++;
         abyte[l3] = (byte)(j3 | b2 >> 2);
         k3 = i;
         l3 = b2 << 6;
         i++;
         byte b5 = (byte)(l3 | b3);
         b4 += 3;
         abyte[k3] = b5;
         if (i == abyte.length) {
            outputstream.write(abyte);
            i = 0;
         }

         l2 = k = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, k, l);
      }

      if (i > 0) {
         outputstream.write(abyte, 0, i);
      }

      int i1;
      int j1;
      int k1;
      int l1 = this.spr_u2022__u2021_/* $VF was: spr•‡ */(
         s,
         (k1 = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, (j1 = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, (i1 = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, k, j)) + 1, j)) + 1, j)) + 1,
         j
      );
      return b4 + this.spr_u215B__u201D_/* $VF was: spr⅛” */(outputstream, s.charAt(i1), s.charAt(j1), s.charAt(k1), s.charAt(l1));
   }

   @Override
   public int spr_u2555__uFEFF__u2014_/* $VF was: spr╕﻿— */(int i) {
      return (i + 2) / 3 * 4;
   }

   @Override
   public int spr_u2030_/* $VF was: spr‰ */(byte[] abyte, int i, int j, OutputStream outputstream) throws IOException {
      if (j < 0) {
         return 0;
      }

      byte[] abyte2 = new byte[72];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      int k;
      int j1 = k = j;

      while (j1 > 0) {
         int l = Math.min(54, k);
         int i1 = this.spr_u222B_/* $VF was: spr∫ */(abyte, i, l, abyte1, 0);
         outputstream.write(abyte1, 0, i1);
         i += l;
         j1 = k -= l;
      }

      return (j + 2) / 3 * 4;
   }


   private boolean spr_u25CD__u201D_(char arg0) {
      return arg0 == 10 || arg0 == 13 || arg0 == 9 || arg0 == 32;
   }

   private int spr_uFE3C__u201D_(byte[] arg0, int arg1, int arg2) {
      for(int var10000 = arg1; var10000 < arg2 && this.spr_u25CD__u201D_((char)arg0[arg1]); var10000 = arg1) {
         ++arg1;
      }

      return arg1;
   }

   private int spr_u215B__u201D_(OutputStream arg0, char arg1, char arg2, char arg3, char arg4) throws IOException {
      if (arg3 == this.spr_u203C_) {
         if (arg4 != this.spr_u203C_) {
            throw new IOException(sprtip.spr_u2156__u201C_("p}oruz}3z{xaxpmvk`9vwpvfwg|a|w9rm3|}}3vu9qx`|%-3}rmr"));
         } else {
            byte var11 = this.spr_u2031_[arg1];
            byte var13 = this.spr_u2031_[arg2];
            if ((var11 | var13) < 0) {
               throw new IOException(sprove.spr_u2156__u201C_("/p0\u007f*w\">%v'l'}2{4mf{(})k(j#l#zf\u007f2>#p\">)xf|'m#(r>\"\u007f2\u007f"));
            } else {
               arg0.write(var11 << 2 | var13 >> 4);
               return 1;
            }
         }
      } else if (arg4 == this.spr_u203C_) {
         byte var10 = this.spr_u2031_[arg1];
         byte var12 = this.spr_u2031_[arg2];
         byte var14 = this.spr_u2031_[arg3];
         if ((var10 | var12 | var14) < 0) {
            throw new IOException(sprtip.spr_u2156__u201C_("p}oruz}3z{xaxpmvk`9vwpvfwg|a|w9rm3|}}3vu9qx`|%-3}rmr"));
         } else {
            arg0.write(var10 << 2 | var12 >> 4);
            arg0.write(var12 << 4 | var14 >> 2);
            return 2;
         }
      } else {
         byte var6 = this.spr_u2031_[arg1];
         byte var7 = this.spr_u2031_[arg2];
         byte var8 = this.spr_u2031_[arg3];
         byte var9 = this.spr_u2031_[arg4];
         if ((var6 | var7 | var8 | var9) < 0) {
            throw new IOException(sprove.spr_u2156__u201C_("/p0\u007f*w\">%v'l'}2{4mf{(})k(j#l#zf\u007f2>#p\">)xf|'m#(r>\"\u007f2\u007f"));
         } else {
            arg0.write(var6 << 2 | var7 >> 4);
            arg0.write(var7 << 4 | var8 >> 2);
            arg0.write(var8 << 6 | var9);
            return 3;
         }
      }
   }

   private int spr_u2022__u2021_(String arg0, int arg1, int arg2) {
      for(int var10000 = arg1; var10000 < arg2 && this.spr_u25CD__u201D_(arg0.charAt(arg1)); var10000 = arg1) {
         ++arg1;
      }

      return arg1;
   }
}
