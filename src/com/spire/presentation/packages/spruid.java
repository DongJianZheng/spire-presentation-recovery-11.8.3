package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class spruid implements sprh {
   private static final BigInteger spr_u201C_ = BigInteger.valueOf(0L);
   private boolean spr_u2018_;
   private int spr_u2020_;
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(2L);
   private static final BigInteger spr_u203C_ = BigInteger.valueOf(1L);
   private sprpld spr_u201D_;
   private SecureRandom spr_u2031_;

   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      return this.spr_u2018_ ? (this.spr_u2020_ - 1) / 8 : 2 * ((this.spr_u2020_ + 7) / 8);
   }

   @Override
   public byte[] spr_u250A_/* $VF was: spr┊ */(byte[] abyte, int i, int j) {
      if (this.spr_u201D_ == null) {
         throw new IllegalStateException(sprylp.spr_u2156__u201C_/* $VF was: spr⅖“ */("+e)h\u0003h\u0002)\u000bg\t`\u0000lNg\u0001}N`\u0000`\u001a`\u000fe\u0007z\u000bm"));
      }

      int k = this.spr_u2018_ ? (this.spr_u2020_ - 1 + 7) / 8 : this.spr_u2507_/* $VF was: spr┇ */();
      if (j > k) {
         throw new sprjkd(sprizd.spr_u2156__u201C_/* $VF was: spr⅖“ */("T9M\"IwI8RwQ6O0Xw[8Owx;z6P6Qw^>M?X%\u0013]"));
      }

      BigInteger biginteger = this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      if (this.spr_u201D_ instanceof sprimd) {
         byte[] abyte9 = new byte[j / 2];
         boolean flag1 = true;
         byte[] abyte5 = abyte9;
         abyte9 = new byte[j / 2];
         flag1 = true;
         byte[] abyte6 = abyte9;
         System.arraycopy(abyte, i, abyte5, 0, abyte5.length);
         System.arraycopy(abyte, i + abyte5.length, abyte6, 0, abyte6.length);
         BigInteger biginteger5 = new BigInteger(1, abyte5);
         BigInteger biginteger6 = new BigInteger(1, abyte6);
         sprimd sprimd = (sprimd)this.spr_u201D_;
         return sprvpa.spr_u2508__u201D_/* $VF was: spr┈” */(
            biginteger5.modPow(biginteger.subtract(spr_u203C_).subtract(sprimd.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()), biginteger).multiply(biginteger6).mod(biginteger)
         );
      }

      byte[] abyte1;
      if (i == 0 && j == abyte.length) {
         abyte1 = abyte;
      } else {
         byte[] abyte10 = new byte[j];
         boolean flag2 = true;
         abyte1 = abyte10;
         System.arraycopy(abyte, i, abyte1, 0, j);
      }

      BigInteger biginteger1;
      if ((biginteger1 = new BigInteger(1, abyte1)).compareTo(biginteger) >= 0) {
         throw new sprjkd(
            sprylp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007g\u001e|\u001a)\u001af\u0001)\u0002h\u001cn\u000b)\bf\u001c)+e)h\u0003h\u0002)\r`\u001ea\u000b{@\u0003")
         );
      }

      sprzkd sprzkd = (sprzkd)this.spr_u201D_;
      int l = biginteger.bitLength();
      BigInteger biginteger2;
      BigInteger biginteger7 = biginteger2 = new BigInteger(l, this.spr_u2031_);

      while (biginteger7.equals(spr_u201C_) || biginteger2.compareTo(biginteger.subtract(spr_u2026_)) > 0) {
         biginteger7 = biginteger2 = new BigInteger(l, this.spr_u2031_);
      }

      BigInteger biginteger3 = this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */().modPow(biginteger2, biginteger);
      BigInteger biginteger4 = biginteger1.multiply(sprzkd.spr_u3181_().modPow(biginteger2, biginteger)).mod(biginteger);
      byte[] abyte2 = biginteger3.toByteArray();
      byte[] abyte3 = biginteger4.toByteArray();
      byte[] abyte7 = new byte[this.spr_u2502_/* $VF was: spr│ */()];
      boolean flag = true;
      byte[] abyte4 = abyte7;
      byte[] abyte8;
      if (abyte2.length > abyte4.length / 2) {
         System.arraycopy(abyte2, 1, abyte4, abyte4.length / 2 - (abyte2.length - 1), abyte2.length - 1);
         abyte8 = abyte3;
      } else {
         System.arraycopy(abyte2, 0, abyte4, abyte4.length / 2 - abyte2.length, abyte2.length);
         abyte8 = abyte3;
      }

      if (abyte8.length > abyte4.length / 2) {
         System.arraycopy(abyte3, 1, abyte4, abyte4.length - (abyte3.length - 1), abyte3.length - 1);
         return abyte4;
      } else {
         System.arraycopy(abyte3, 0, abyte4, abyte4.length - abyte3.length, abyte3.length);
         return abyte4;
      }
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      return this.spr_u2018_ ? 2 * ((this.spr_u2020_ + 7) / 8) : (this.spr_u2020_ - 1) / 8;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      spruid spruid;
      if (sprt instanceof spraed) {
         spraed spraed = (spraed)sprt;
         this.spr_u201D_ = (sprpld)spraed.spr_u25D1_/* $VF was: spr◑ */();
         spruid = this;
         this.spr_u2031_ = spraed.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      } else {
         this.spr_u201D_ = (sprpld)sprt;
         spruid = this;
         this.spr_u2031_ = new SecureRandom();
      }

      spruid.spr_u2018_ = (boolean)i;
      this.spr_u2020_ = this.spr_u201D_.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength();
      if (i) {
         if (!(this.spr_u201D_ instanceof sprzkd)) {
            throw new IllegalArgumentException(
               sprizd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012Q\u0010\\:\\;m\"_;T4v2D\u0007\\%\\:X#X%Nw\\%XwO2L\"T%X3\u001d1R%\u001d2S4O.M#T8Sy")
            );
         }
      } else if (!(this.spr_u201D_ instanceof sprimd)) {
         throw new IllegalArgumentException(
            sprylp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "+e)h\u0003h\u0002Y\u001c`\u0018h\u001al%l\u0017Y\u000f{\u000fd\u000b}\u000b{\u001d)\u000f{\u000b)\u001cl\u001f|\u0007{\u000bmNo\u0001{Nm\u000bj\u001cp\u001e}\u0007f\u0000'"
            )
         );
      }
   }
}
