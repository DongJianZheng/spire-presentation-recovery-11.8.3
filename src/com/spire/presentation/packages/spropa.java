package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class spropa implements sprg {
   public final byte[] spr_u203C_;
   public byte spr_u201D_;
   public final byte[] spr_u2031_;

   public spropa() {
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
      this.spr_u203C_ = abyte1;
      this.spr_u201D_ = 61;
      byte[] abyte = new byte[128];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u2030__u2021_/* $VF was: spr‰‡ */();
   }

   @Override
   public int spr_u2026_/* $VF was: spr… */(String s, OutputStream outputstream) throws IOException {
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
         byte[] abyte3 = this.spr_u2031_;
         char c2 = s.charAt(l);
         l++;
         byte b0 = abyte3[c2];
         j = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, l, k);
         byte[] abyte2 = this.spr_u2031_;
         char c1 = s.charAt(j);
         j++;
         byte b1 = abyte2[c1];
         j = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, j, k);
         byte[] abyte1 = this.spr_u2031_;
         char c0 = s.charAt(j);
         j++;
         byte b2 = abyte1[c0];
         j = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, j, k);
         byte[] abyte = this.spr_u2031_;
         int j1 = s.charAt(j);
         j++;
         byte b3 = abyte[j1];
         if ((b0 | b1 | b2 | b3) < 0) {
            throw new IOException(
               sprzxe.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "J\bU\u0007O\u000fGF@\u000eB\u0014B\u0005W\u0003Q\u0015\u0003\u0003M\u0005L\u0013M\u0012F\u0014F\u0002\u0003\u000fMFA\u0007P\u0003\u0015R\u0003\u0002B\u0012B"
               )
            );
         }

         outputstream.write(b0 << 2 | b1 >> 4);
         outputstream.write(b1 << 4 | b2 >> 2);
         j1 = b2 << 6;
         b4 += 3;
         outputstream.write(j1 | b3);
         i1 = l = this.spr_u2022__u2021_/* $VF was: spr•‡ */(s, j, k);
      }

      return b4 + this.spr_u215B__u201D_/* $VF was: spr⅛” */(outputstream, s.charAt(i - 4), s.charAt(i - 3), s.charAt(i - 2), s.charAt(i - 1));
   }

   public void spr_u2030__u2021_/* $VF was: spr‰‡ */() {
      int i;
      for (int k = i = 0; k < this.spr_u2031_.length; k = i) {
         this.spr_u2031_[i++] = -1;
      }

      for (int j = i = 0; j < this.spr_u203C_.length; j = i) {
         byte b0 = this.spr_u203C_[i];
         byte b1 = (byte)i;
         i++;
         this.spr_u2031_[b0] = b1;
      }
   }

   @Override
   public int spr_u2030_/* $VF was: spr‰ */(byte[] abyte, int i, int j, OutputStream outputstream) throws IOException {
      int k = j % 3;
      int l = j - k;

      int l1;
      for (int l3 = l1 = i; l3 < i + l; l3 = l1) {
         int i1 = abyte[l1] & 255;
         int j1 = abyte[l1 + 1] & 255;
         int k1 = abyte[l1 + 2] & 255;
         outputstream.write(this.spr_u203C_[i1 >>> 2 & 63]);
         outputstream.write(this.spr_u203C_[(i1 << 4 | j1 >>> 4) & 63]);
         outputstream.write(this.spr_u203C_[(j1 << 2 | k1 >>> 6) & 63]);
         int i4 = k1 & 63;
         l1 += 3;
         outputstream.write(this.spr_u203C_[i4]);
      }

      int k3;
      switch (k) {
         case 1:

            int j3;
            l1 = (j3 = abyte[i + l] & 255) >>> 2 & 63;
            int i3 = j3 << 4 & 63;
            k3 = l;
            outputstream.write(this.spr_u203C_[l1]);
            outputstream.write(this.spr_u203C_[i3]);
            outputstream.write(this.spr_u201D_);
            outputstream.write(this.spr_u201D_);
            break;
         case 2:
            int k2 = abyte[i + l] & 255;
            int l2 = abyte[i + l + 1] & 255;
            l1 = k2 >>> 2 & 63;
            int i2 = (k2 << 4 | l2 >>> 4) & 63;
            int j2 = l2 << 2 & 63;
            outputstream.write(this.spr_u203C_[l1]);
            outputstream.write(this.spr_u203C_[i2]);
            outputstream.write(this.spr_u203C_[j2]);
            outputstream.write(this.spr_u201D_);
         case 0:
         default:
            k3 = l;
      }

      return k3 / 3 * 4 + (k == 0 ? 0 : 4);
   }

   @Override
   public int spr_u2013_/* $VF was: spr– */(byte[] abyte, int i, int j, OutputStream outputstream) throws IOException {
      byte b4 = 0;
      int k;
      int k1 = k = i + j;

      while (true) {
         if (k1 <= i) {
            k1 = i;
            break;
         }

         if (!this.spr_u25CD__u201D_/* $VF was: spr◍” */((char)abyte[k - 1])) {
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
         byte b7 = abyte[j1];
         j1++;
         byte b0 = this.spr_u2031_[b7];
         l = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, j1, i1);
         byte b6 = abyte[l];
         l++;
         byte b1 = this.spr_u2031_[b6];
         l = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, l, i1);
         byte b5 = abyte[l];
         l++;
         byte b2 = this.spr_u2031_[b5];
         l = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, l, i1);
         int l1 = abyte[l];
         l++;
         byte b3 = this.spr_u2031_[l1];
         if ((b0 | b1 | b2 | b3) < 0) {
            throw new IOException(
               sprzxe.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "J\bU\u0007O\u000fGF@\u000eB\u0014B\u0005W\u0003Q\u0015\u0003\u0003M\u0005L\u0013M\u0012F\u0014F\u0002\u0003\u000fMFA\u0007P\u0003\u0015R\u0003\u0002B\u0012B"
               )
            );
         }

         outputstream.write(b0 << 2 | b1 >> 4);
         outputstream.write(b1 << 4 | b2 >> 2);
         l1 = b2 << 6;
         b4 += 3;
         outputstream.write(l1 | b3);
         k1 = j1 = this.spr_uFE3C__u201D_/* $VF was: spr︼” */(abyte, l, i1);
      }

      return b4 + this.spr_u215B__u201D_/* $VF was: spr⅛” */(outputstream, (char)abyte[k - 4], (char)abyte[k - 3], (char)abyte[k - 2], (char)abyte[k - 1]);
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

   private int spr_u215B__u201D_(OutputStream arg0, char arg1, char arg2, char arg3, char arg4) throws IOException {
      if (arg3 == this.spr_u201D_) {
         byte var11 = this.spr_u2031_[arg1];
         byte var13 = this.spr_u2031_[arg2];
         if ((var11 | var13) < 0) {
            throw new IOException(sprwsia.spr_u2156__u201C_("{(d'~/vfq.s4s%f#`52#|%}3|2w4w\"2'ffw(vf} 2$s5wp&fv'f'"));
         } else {
            arg0.write(var11 << 2 | var13 >> 4);
            return 1;
         }
      } else if (arg4 == this.spr_u201D_) {
         byte var10 = this.spr_u2031_[arg1];
         byte var12 = this.spr_u2031_[arg2];
         byte var14 = this.spr_u2031_[arg3];
         if ((var10 | var12 | var14) < 0) {
            throw new IOException(sprzxe.spr_u2156__u201C_("\u000fM\u0010B\nJ\u0002\u0003\u0005K\u0007Q\u0007@\u0012F\u0014PFF\b@\tV\bW\u0003Q\u0003GFB\u0012\u0003\u0003M\u0002\u0003\tEFA\u0007P\u0003\u0015R\u0003\u0002B\u0012B"));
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
            throw new IOException(sprwsia.spr_u2156__u201C_("{(d'~/vfq.s4s%f#`52#|%}3|2w4w\"2'ffw(vf} 2$s5wp&fv'f'"));
         } else {
            arg0.write(var6 << 2 | var7 >> 4);
            arg0.write(var7 << 4 | var8 >> 2);
            arg0.write(var8 << 6 | var9);
            return 3;
         }
      }
   }

   private int spr_uFE3C__u201D_(byte[] arg0, int arg1, int arg2) {
      for(int var10000 = arg1; var10000 < arg2 && this.spr_u25CD__u201D_((char)arg0[arg1]); var10000 = arg1) {
         ++arg1;
      }

      return arg1;
   }
}
