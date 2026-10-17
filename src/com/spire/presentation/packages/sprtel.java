package com.spire.presentation.packages;

import java.math.BigInteger;
import java.security.SecureRandom;

public class sprtel implements sprwn {
   private boolean spr_u201C_;
   private SecureRandom spr_u2018_;
   private static final BigInteger spr_u2020_ = BigInteger.valueOf(2L);
   private static final BigInteger spr_u2026_ = BigInteger.valueOf(1L);
   private int spr_u203C_;
   private static final BigInteger spr_u201D_ = BigInteger.valueOf(0L);
   private sprjtk spr_u2031_;

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      sprtel sprtel;
      if (sprbj instanceof sprbgk) {
         sprbgk sprbgk = (sprbgk)sprbj;
         this.spr_u2031_ = (sprjtk)sprbgk.spr_u25D1_/* $VF was: spr◑ */();
         sprtel = this;
         this.spr_u2018_ = sprbgk.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
      } else {
         this.spr_u2031_ = (sprjtk)sprbj;
         sprtel = this;
         this.spr_u2018_ = sprybl.spr_u21C6__uFEFF__u2014_/* $VF was: spr⇆﻿— */();
      }

      sprtel.spr_u201C_ = (boolean)i;
      this.spr_u203C_ = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */().bitLength();
      if (i) {
         if (!(this.spr_u2031_ instanceof sprssk)) {
            throw new IllegalArgumentException(spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("pwrzXzYK@yYrVPPbezGzX~A~Gh\u0015zG~\u0015iPj@rG~Q;StG;PuViLkArZu\u001b"));
         }
      } else if (!(this.spr_u2031_ instanceof sprwrk)) {
         throw new IllegalArgumentException(
            sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "u\u001ew\u0013]\u0013\\\"B\u001bF\u0013D\u0017{\u0017I\"Q\u0000Q\u001fU\u0006U\u0000CRQ\u0000URB\u0017A\u0007Y\u0000U\u0016\u0010\u0014_\u0000\u0010\u0016U\u0011B\u000b@\u0006Y\u001d^\\"
            )
         );
      }

      sprybl.spr_u322C__u20DD__u246B_/* $VF was: spr㈬⃝⑫ */(
         new sprfdl(
            "RSA",
            sprrkl.spr_u2446__u246B_/* $VF was: spr⑆⑫ */(this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */()),
            this.spr_u2031_,
            sprlrk.spr_u251C__u2446_/* $VF was: spr├⑆ */((boolean)i)
         )
      );
   }

   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      return this.spr_u201C_ ? (this.spr_u203C_ - 1) / 8 : 2 * ((this.spr_u203C_ + 7) / 8);
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      return this.spr_u201C_ ? 2 * ((this.spr_u203C_ + 7) / 8) : (this.spr_u203C_ - 1) / 8;
   }

   @Override
   public byte[] spr_u250A_/* $VF was: spr┊ */(byte[] abyte, int i, int j) {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("^Y\\TvTw\u0015~[|\\uP;[tA;\\u\\o\\zYrF~Q"));
      }

      int k = this.spr_u201C_ ? (this.spr_u203C_ - 1 + 7) / 8 : this.spr_u2507_/* $VF was: spr┇ */();
      if (j > k) {
         throw new sprddl(
            sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Y\u001c@\u0007DRD\u001d_R\\\u0013B\u0015URV\u001dBRu\u001ew\u0013]\u0013\\RS\u001b@\u001aU\u0000\u001ex")
         );
      }

      BigInteger biginteger = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u2523__u2046_/* $VF was: spr┣⁆ */();
      if (this.spr_u2031_ instanceof sprwrk) {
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
         sprwrk sprwrk = (sprwrk)this.spr_u2031_;
         return sprhdf.spr_u2508__u201D_/* $VF was: spr┈” */(
            biginteger5.modPow(biginteger.subtract(spr_u2026_).subtract(sprwrk.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()), biginteger).multiply(biginteger6).mod(biginteger)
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
         throw new sprddl(spronq.spr_u2156__u201C_/* $VF was: spr⅖“ */("r[k@o\u0015oZt\u0015wTiR~\u0015}Zi\u0015^Y\\TvTw\u0015x\\k]~G5?"));
      }

      sprssk sprssk = (sprssk)this.spr_u2031_;
      int l;
      BigInteger biginteger2;
      BigInteger biginteger7 = biginteger2 = sprhdf.spr_u203B__u222D_/* $VF was: spr※∭ */(l = biginteger.bitLength(), this.spr_u2018_);

      while (biginteger7.equals(spr_u201D_) || biginteger2.compareTo(biginteger.subtract(spr_u2020_)) > 0) {
         biginteger7 = biginteger2 = sprhdf.spr_u203B__u222D_/* $VF was: spr※∭ */(l, this.spr_u2018_);
      }

      BigInteger biginteger3 = this.spr_u2031_.spr_u25D1_/* $VF was: spr◑ */().spr_u2584__u2020_/* $VF was: spr▄† */().modPow(biginteger2, biginteger);
      BigInteger biginteger4 = biginteger1.multiply(sprssk.spr_u3181_().modPow(biginteger2, biginteger)).mod(biginteger);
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
}
