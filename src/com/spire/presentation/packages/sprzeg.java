package com.spire.presentation.packages;


import com.spire.presentation.packages.sprkxy;
import com.spire.presentation.packages.sproze;
import com.spire.presentation.packages.sprsph;
public class sprzeg {
   public long[] spr_u2018_;
   public byte[] spr_u2020_;
   public int spr_u2026_;
   private static long[] spr_u203C_;
   public int spr_u201D_;
   public int spr_u2031_;

   public void spr_u258E__u2243_/* $VF was: spr▎≃ */(byte[] abyte, int i) {
      byte[] abyte2 = new byte[1];
      boolean flag = true;
      abyte2[0] = 2;
      byte[] abyte1 = abyte2;
      this.spr_u2550__u2243_/* $VF was: spr═≃ */(abyte, i);
      this.spr_u2550__u2243_/* $VF was: spr═≃ */(abyte1, 1);
      this.spr_uFEFF__u2014__u224B_/* $VF was: spr﻿—≋ */(31);
   }

   public void spr_u222B__u224B_/* $VF was: spr∫≋ */(byte[] abyte, int i) {
      int j;
      int k = j = i & 7;
      this.spr_u3027__u224B_/* $VF was: spr〧≋ */(abyte, i - j);
      if (k != 0) {
         byte[] abyte2 = new byte[8];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         this.spr_u3027__u224B_/* $VF was: spr〧≋ */(abyte1, 8);
         System.arraycopy(abyte1, 0, abyte, i - j, j);
      }
   }

   public sprzeg() {
      this(288);
   }

   public sprzeg(int i) {
      long[] along = new long[26];
      boolean flag1 = true;
      this.spr_u2018_ = along;
      byte[] abyte = new byte[192];
      boolean flag = true;
      this.spr_u2020_ = abyte;
      this.spr_u2122__u06E9_/* $VF was: spr™۩ */(i);
   }

   static {
      long[] along = new long[24];
      boolean flag = true;
      along[0] = 1L;
      along[1] = 32898L;
      along[2] = -9223372036854742902L;
      along[3] = -9223372034707259392L;
      along[4] = 32907L;
      along[5] = 2147483649L;
      along[6] = -9223372034707259263L;
      along[7] = -9223372036854743031L;
      along[8] = 138L;
      along[9] = 136L;
      along[10] = 2147516425L;
      along[11] = 2147483658L;
      along[12] = 2147516555L;
      along[13] = -9223372036854775669L;
      along[14] = -9223372036854742903L;
      along[15] = -9223372036854743037L;
      along[16] = -9223372036854743038L;
      along[17] = -9223372036854775680L;
      along[18] = 32778L;
      along[19] = -9223372034707292150L;
      along[20] = -9223372034707259263L;
      along[21] = -9223372036854742912L;
      along[22] = 2147483649L;
      along[23] = -9223372034707259384L;
      spr_u203C_ = along;
   }

   public void spr_u25A1__u2243_/* $VF was: spr□≃ */(byte[] abyte, int i) {
      this.spr_u3027__u224B_/* $VF was: spr〧≋ */(abyte, i);
   }

   public void spr_u2501__u224B_/* $VF was: spr━≋ */(byte[] abyte, byte[] abyte1, int i, byte[] abyte2) {
      sproze.spr_u257A__u201D_/* $VF was: spr╺” */(this.spr_u2018_, 0L);
      this.spr_u2550__u2243_/* $VF was: spr═≃ */(abyte1, i);
      this.spr_u2550__u2243_/* $VF was: spr═≃ */(abyte2, abyte2.length);
      this.spr_uFEFF__u2014__u224B_/* $VF was: spr﻿—≋ */(31);
      this.spr_u3027__u224B_/* $VF was: spr〧≋ */(abyte, 64);
   }

   public void spr_u2536__u224B_/* $VF was: spr┶≋ */(byte[] abyte, byte[] abyte1, int i, int j) {
      byte[] abyte2 = new byte[]{1};
      this.spr_u2550__u2243_/* $VF was: spr═≃ */(abyte, i);
      this.spr_u2550__u2243_/* $VF was: spr═≃ */(abyte1, j);
      this.spr_u2550__u2243_/* $VF was: spr═≃ */(abyte2, abyte2.length);
      this.spr_uFEFF__u2014__u224B_/* $VF was: spr﻿—≋ */(31);
   }

   private void spr_u2550__u2243_(byte[] arg0, int arg1) {
      int var3 = 0;
      int var4 = this.spr_u2026_ >> 3;
      int var10000 = arg1;

      while((long)var10000 + this.spr_u2018_[25] >= (long)var4) {
         int var5;
         for(int var9 = var5 = 0; (long)var9 < (long)var4 - this.spr_u2018_[25]; var9 = var5) {
            int var6 = (int)(this.spr_u2018_[25] + (long)var5) >> 3;
            long[] var10 = this.spr_u2018_;
            long var10002 = var10[var6] ^ spr_u253F__u224B_(arg0[var5 + var3] & 255) << (int)(8L * (this.spr_u2018_[25] + (long)var5 & 7L));
            ++var5;
            var10[var6] = var10002;
         }

         arg1 = (int)((long)arg1 - ((long)var4 - this.spr_u2018_[25]));
         var3 = (int)((long)var3 + ((long)var4 - this.spr_u2018_[25]));
         var10000 = arg1;
         this.spr_u2018_[25] = 0L;
         spr_u2580__u2243_(this.spr_u2018_);
      }

      int var7;
      for(int var11 = var7 = 0; var11 < arg1; var11 = var7) {
         int var8 = (int)(this.spr_u2018_[25] + (long)var7) >> 3;
         long[] var12 = this.spr_u2018_;
         long var14 = var12[var8] ^ spr_u253F__u224B_(arg0[var7 + var3] & 255) << (int)(8L * (this.spr_u2018_[25] + (long)var7 & 7L));
         ++var7;
         var12[var8] = var14;
      }

      long[] var13 = this.spr_u2018_;
      var13[25] += (long)arg1;
   }

   private void spr_u3027__u224B_(byte[] arg0, int arg1) {
      int var3 = this.spr_u2026_ >> 3;

      int var4;
      for(int var10000 = var4 = 0; var10000 < arg1 && (long)var4 < this.spr_u2018_[25]; var10000 = var4) {
         int var10001 = var4;
         byte var10002 = (byte)((int)(this.spr_u2018_[(int)((long)var3 - this.spr_u2018_[25] + (long)var4 >> 3)] >> (int)(8L * ((long)var3 - this.spr_u2018_[25] + (long)var4 & 7L))));
         ++var4;
         arg0[var10001] = var10002;
      }

      int var5 = var4;
      int var6;
      int var8 = var6 = arg1 - var4;
      long[] var10 = this.spr_u2018_;

      for(var10[25] -= (long)var4; var8 > 0; this.spr_u2018_[25] = (long)(var3 - var4)) {
         var8 = 0;
         spr_u2580__u2243_(this.spr_u2018_);

         for(var4 = 0; var8 < var6 && var4 < var3; var8 = var4) {
            int var11 = var5 + var4;
            byte var12 = (byte)((int)(this.spr_u2018_[var4 >> 3] >> 8 * (var4 & 7)));
            ++var4;
            arg0[var11] = var12;
         }

         var5 += var4;
         var8 = var6 -= var4;
      }

   }

   private void spr_uFEFF__u2014__u224B_(int arg0) {
      int var2 = this.spr_u2026_ >> 3;
      long[] var10002 = this.spr_u2018_;
      int var10003 = (int)this.spr_u2018_[25] >> 3;
      var10002[var10003] ^= spr_u253F__u224B_(arg0) << (int)(8L * (this.spr_u2018_[25] & 7L));
      long[] var10001 = this.spr_u2018_;
      var10001[var2 - 1 >> 3] ^= spr_u253F__u224B_(128) << 8 * (var2 - 1 & 7);
      this.spr_u2018_[25] = 0L;
   }

   private static /* synthetic */ long spr_u253F__u224B_(int arg0) {
        return (long)arg0 & 0xFFFFFFFFL;
    }

   private static /* synthetic */ void spr_u2580__u2243_(long[] arg0) {
        int n;
        long l = arg0[0];
        long l2 = arg0[1];
        long l3 = arg0[2];
        long l4 = arg0[3];
        long l5 = arg0[4];
        long l6 = arg0[5];
        long l7 = arg0[6];
        long l8 = arg0[7];
        long l9 = arg0[8];
        long l10 = arg0[9];
        long l11 = arg0[10];
        long l12 = arg0[11];
        long l13 = arg0[12];
        long l14 = arg0[13];
        long l15 = arg0[14];
        long l16 = arg0[15];
        long l17 = arg0[16];
        long l18 = arg0[17];
        long l19 = arg0[18];
        long l20 = arg0[19];
        long l21 = arg0[20];
        long l22 = arg0[21];
        long l23 = arg0[22];
        long l24 = arg0[23];
        long l25 = arg0[24];
        int n2 = n = 0;
        while (n2 < 24) {
            long l26 = l ^ l6 ^ l11 ^ l16 ^ l21;
            long l27 = l2 ^ l7 ^ l12 ^ l17 ^ l22;
            long l28 = l3 ^ l8 ^ l13 ^ l18 ^ l23;
            long l29 = l4 ^ l9 ^ l14 ^ l19 ^ l24;
            long l30 = l5 ^ l10 ^ l15 ^ l20 ^ l25;
            long l31 = (l27 << 1 | l27 >>> -1) ^ l30;
            long l32 = (l28 << 1 | l28 >>> -1) ^ l26;
            long l33 = (l29 << 1 | l29 >>> -1) ^ l27;
            long l34 = (l30 << 1 | l30 >>> -1) ^ l28;
            long l35 = (l26 << 1 | l26 >>> -1) ^ l29;
            l ^= l31;
            l6 ^= l31;
            l11 ^= l31;
            l16 ^= l31;
            l21 ^= l31;
            l2 ^= l32;
            l7 ^= l32;
            l12 ^= l32;
            l17 ^= l32;
            l22 ^= l32;
            l3 ^= l33;
            l8 ^= l33;
            l13 ^= l33;
            l18 ^= l33;
            l23 ^= l33;
            l4 ^= l34;
            l9 ^= l34;
            l14 ^= l34;
            l19 ^= l34;
            l24 ^= l34;
            l5 ^= l35;
            l10 ^= l35;
            l15 ^= l35;
            l20 ^= l35;
            l25 ^= l35;
            l27 = l2 << 1 | l2 >>> 63;
            l2 = l7 << 44 | l7 >>> 20;
            l7 = l10 << 20 | l10 >>> 44;
            l10 = l23 << 61 | l23 >>> 3;
            l23 = l15 << 39 | l15 >>> 25;
            l15 = l21 << 18 | l21 >>> 46;
            l21 = l3 << 62 | l3 >>> 2;
            l3 = l13 << 43 | l13 >>> 21;
            l13 = l14 << 25 | l14 >>> 39;
            l14 = l20 << 8 | l20 >>> 56;
            l20 = l24 << 56 | l24 >>> 8;
            l24 = l16 << 41 | l16 >>> 23;
            l16 = l5 << 27 | l5 >>> 37;
            l5 = l25 << 14 | l25 >>> 50;
            l25 = l22 << 2 | l22 >>> 62;
            l22 = l9 << 55 | l9 >>> 9;
            l9 = l17 << 45 | l17 >>> 19;
            l17 = l6 << 36 | l6 >>> 28;
            l6 = l4 << 28 | l4 >>> 36;
            l4 = l19 << 21 | l19 >>> 43;
            l19 = l18 << 15 | l18 >>> 49;
            l18 = l12 << 10 | l12 >>> 54;
            l12 = l8 << 6 | l8 >>> 58;
            l8 = l11 << 3 | l11 >>> 61;
            l11 = l27;
            l26 = l ^ (l2 ^ 0xFFFFFFFFFFFFFFFFL) & l3;
            l27 = l2 ^ (l3 ^ 0xFFFFFFFFFFFFFFFFL) & l4;
            l3 ^= (l4 ^ 0xFFFFFFFFFFFFFFFFL) & l5;
            l4 ^= (l5 ^ 0xFFFFFFFFFFFFFFFFL) & l;
            l5 ^= (l ^ 0xFFFFFFFFFFFFFFFFL) & l2;
            l = l26;
            l2 = l27;
            l26 = l6 ^ (l7 ^ 0xFFFFFFFFFFFFFFFFL) & l8;
            l27 = l7 ^ (l8 ^ 0xFFFFFFFFFFFFFFFFL) & l9;
            l8 ^= (l9 ^ 0xFFFFFFFFFFFFFFFFL) & l10;
            l9 ^= (l10 ^ 0xFFFFFFFFFFFFFFFFL) & l6;
            l10 ^= (l6 ^ 0xFFFFFFFFFFFFFFFFL) & l7;
            l6 = l26;
            l7 = l27;
            l26 = l11 ^ (l12 ^ 0xFFFFFFFFFFFFFFFFL) & l13;
            l27 = l12 ^ (l13 ^ 0xFFFFFFFFFFFFFFFFL) & l14;
            l13 ^= (l14 ^ 0xFFFFFFFFFFFFFFFFL) & l15;
            l14 ^= (l15 ^ 0xFFFFFFFFFFFFFFFFL) & l11;
            l15 ^= (l11 ^ 0xFFFFFFFFFFFFFFFFL) & l12;
            l11 = l26;
            l12 = l27;
            l26 = l16 ^ (l17 ^ 0xFFFFFFFFFFFFFFFFL) & l18;
            l27 = l17 ^ (l18 ^ 0xFFFFFFFFFFFFFFFFL) & l19;
            l18 ^= (l19 ^ 0xFFFFFFFFFFFFFFFFL) & l20;
            l19 ^= (l20 ^ 0xFFFFFFFFFFFFFFFFL) & l16;
            l20 ^= (l16 ^ 0xFFFFFFFFFFFFFFFFL) & l17;
            l16 = l26;
            l17 = l27;
            l26 = l21 ^ (l22 ^ 0xFFFFFFFFFFFFFFFFL) & l23;
            l27 = l22 ^ (l23 ^ 0xFFFFFFFFFFFFFFFFL) & l24;
            l23 ^= (l24 ^ 0xFFFFFFFFFFFFFFFFL) & l25;
            l24 ^= (l25 ^ 0xFFFFFFFFFFFFFFFFL) & l21;
            l25 ^= (l21 ^ 0xFFFFFFFFFFFFFFFFL) & l22;
            l21 = l26;
            l22 = l27;
            l ^= spr_u203C_[n++];
            n2 = n;
        }
        arg0[0] = l;
        arg0[1] = l2;
        arg0[2] = l3;
        arg0[3] = l4;
        arg0[4] = l5;
        arg0[5] = l6;
        arg0[6] = l7;
        arg0[7] = l8;
        arg0[8] = l9;
        arg0[9] = l10;
        arg0[10] = l11;
        arg0[11] = l12;
        arg0[12] = l13;
        arg0[13] = l14;
        arg0[14] = l15;
        arg0[15] = l16;
        arg0[16] = l17;
        arg0[17] = l18;
        arg0[18] = l19;
        arg0[19] = l20;
        arg0[20] = l21;
        arg0[21] = l22;
        arg0[22] = l23;
        arg0[23] = l24;
        arg0[24] = l25;
    }

   private void spr_u2122__u06E9_(int arg0) {
      switch (arg0) {
         case 128: case 224: case 256: case 288: case 384: case 512: {
         com.spire.presentation.packages.sprzeg recoveredValue0 = (com.spire.presentation.packages.sprzeg)(this);
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               com.spire.presentation.packages.sprzeg recoveredValue2 = (com.spire.presentation.packages.sprzeg)(recoveredValue0);
               recoveredValue0 = recoveredValue2;
               continue looprecoveredValue1;
            } else {
               int recoveredValue3 = (arg0 << 1);
               int recoveredValue4 = (1600 - recoveredValue3);
               recoveredValue0.spr_u251F__u224B_((int)(recoveredValue4));
               return;
            }
         }
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue8 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsph.spr_u2156__u201C_((java.lang.String)(("*\u001d<8-\u001a/\u0000 T%\u0001;\u0000h\u0016-T'\u001a-T'\u0012hEzLdTzF|XhF}BdTzLpXhGp@dT'\u0006hAyFf"))))));
         throw recoveredValue8;
         }
      }
   }

   private void spr_u251F__u224B_(int arg0) {
      if (arg0 <= 0) {
         java.lang.IllegalStateException recoveredValue3 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprkxy.spr_u2156__u201C_((java.lang.String)((" B?M%E-\f;M=IiZ(@<I"))))));
         throw recoveredValue3;
      } else {
         if (arg0 >= 1600) {
            java.lang.IllegalStateException recoveredValue7 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprkxy.spr_u2156__u201C_((java.lang.String)((" B?M%E-\f;M=IiZ(@<I"))))));
            throw recoveredValue7;
         } else {
            int recoveredValue8 = (arg0 % 64);
            if (!(recoveredValue8 == 0)) {
               java.lang.IllegalStateException recoveredValue12 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprkxy.spr_u2156__u201C_((java.lang.String)((" B?M%E-\f;M=IiZ(@<I"))))));
               throw recoveredValue12;
            }
            ((com.spire.presentation.packages.sprzeg)(this)).spr_u2026_ = arg0;
            long[] recoveredValue13 = ((com.spire.presentation.packages.sprzeg)(this)).spr_u2018_;
            com.spire.presentation.packages.sproze.spr_u257A__u201D_((long[])(recoveredValue13), (long)(0L));
            byte[] recoveredValue14 = ((com.spire.presentation.packages.sprzeg)(this)).spr_u2020_;
            com.spire.presentation.packages.sproze.spr_u21C7__u2021_((byte[])(recoveredValue14), (byte)((byte)(0)));
            ((com.spire.presentation.packages.sprzeg)(this)).spr_u2031_ = 0;
            int recoveredValue15 = (1600 - arg0);
            int recoveredValue16 = (recoveredValue15 / 2);
            ((com.spire.presentation.packages.sprzeg)(this)).spr_u201D_ = recoveredValue16;
            return;
         }
      }
   }
}
