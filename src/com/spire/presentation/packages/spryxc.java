package com.spire.presentation.packages;


import com.spire.presentation.packages.sprced;
import com.spire.presentation.packages.sprlc;
import com.spire.presentation.packages.sprnld;
import com.spire.presentation.packages.sprt;
import com.spire.presentation.packages.sprucda;
import com.spire.presentation.packages.sprvf;
import com.spire.presentation.packages.sprvpa;
import com.spire.presentation.packages.sprzra;
import java.math.BigInteger;
import java.security.SecureRandom;

public class spryxc implements sprvf {
   private final byte[] spr_u2020_;
   private final sprced spr_u2026_;
   private static final BigInteger spr_u203C_ = BigInteger.valueOf(0L);
   private final byte[] spr_u201D_;
   private BigInteger spr_u2031_;

   public spryxc(sprlc sprlc) {
      this.spr_u2026_ = new sprced(sprlc);
      byte[] abyte1 = new byte[this.spr_u2026_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag1 = true;
      this.spr_u2020_ = abyte1;
      byte[] abyte = new byte[this.spr_u2026_.spr_u2542__uFEFF__u2014_/* $VF was: spr╂﻿— */()];
      boolean flag = true;
      this.spr_u201D_ = abyte;
   }

   @Override
   public BigInteger spr_u2556_/* $VF was: spr╖ */() {
      byte[] abyte1 = new byte[(this.spr_u2031_.bitLength() + 7) / 8];
      boolean flag = true;
      byte[] abyte = abyte1;

      while (true) {
         int i;
         int k = i = 0;

         while (k < abyte.length) {
            this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2020_, 0, this.spr_u2020_.length);
            this.spr_u2026_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2020_, 0);
            int j = Math.min(abyte.length - i, this.spr_u2020_.length);
            System.arraycopy(this.spr_u2020_, 0, abyte, i, j);
            k = i += j;
         }

         BigInteger biginteger;
         if ((biginteger = this.spr_u2532__uFE34_/* $VF was: spr┲︴ */(abyte)).compareTo(spr_u203C_) > 0 && biginteger.compareTo(this.spr_u2031_) < 0) {
            return biginteger;
         }

         this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2020_, 0, this.spr_u2020_.length);
         this.spr_u2026_.spr_u244A_/* $VF was: spr⑊ */((byte)0);
         this.spr_u2026_.spr_u257E_/* $VF was: spr╾ */(this.spr_u201D_, 0);
         this.spr_u2026_.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(new sprnld(this.spr_u201D_));
         this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2020_, 0, this.spr_u2020_.length);
         this.spr_u2026_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2020_, 0);
      }
   }

   @Override
   public void spr_u2532__uFEFF__u2014_/* $VF was: spr┲﻿— */(BigInteger biginteger, BigInteger biginteger1, byte[] abyte) {
      this.spr_u2031_ = biginteger;
      sprzra.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u2020_, (byte)1);
      sprzra.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(this.spr_u201D_, (byte)0);
      byte[] abyte5 = new byte[(biginteger.bitLength() + 7) / 8];
      boolean flag = true;
      byte[] abyte1 = abyte5;
      byte[] abyte2;
      System.arraycopy(abyte2 = sprvpa.spr_u2508__u201D_/* $VF was: spr┈” */(biginteger1), 0, abyte1, abyte1.length - abyte2.length, abyte2.length);
      abyte5 = new byte[(biginteger.bitLength() + 7) / 8];
      flag = true;
      byte[] abyte3 = abyte5;
      BigInteger biginteger2;
      if ((biginteger2 = this.spr_u2532__uFE34_/* $VF was: spr┲︴ */(abyte)).compareTo(biginteger) > 0) {
         biginteger2 = biginteger2.subtract(biginteger);
      }

      byte[] abyte4;
      System.arraycopy(abyte4 = sprvpa.spr_u2508__u201D_/* $VF was: spr┈” */(biginteger2), 0, abyte3, abyte3.length - abyte4.length, abyte4.length);
      this.spr_u2026_.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(new sprnld(this.spr_u201D_));
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2020_, 0, this.spr_u2020_.length);
      this.spr_u2026_.spr_u244A_/* $VF was: spr⑊ */((byte)0);
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
      this.spr_u2026_.spr_u257E_/* $VF was: spr╾ */(this.spr_u201D_, 0);
      this.spr_u2026_.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(new sprnld(this.spr_u201D_));
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2020_, 0, this.spr_u2020_.length);
      this.spr_u2026_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2020_, 0);
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2020_, 0, this.spr_u2020_.length);
      this.spr_u2026_.spr_u244A_/* $VF was: spr⑊ */((byte)1);
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(abyte1, 0, abyte1.length);
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(abyte3, 0, abyte3.length);
      this.spr_u2026_.spr_u257E_/* $VF was: spr╾ */(this.spr_u201D_, 0);
      this.spr_u2026_.spr_u25A2__uFEFF__u2014_/* $VF was: spr▢﻿— */(new sprnld(this.spr_u201D_));
      this.spr_u2026_.spr_u2449_/* $VF was: spr⑉ */(this.spr_u2020_, 0, this.spr_u2020_.length);
      this.spr_u2026_.spr_u257E_/* $VF was: spr╾ */(this.spr_u2020_, 0);
   }

   @Override
   public void spr_u2556__uFEFF__u2014_/* $VF was: spr╖﻿— */(BigInteger biginteger, SecureRandom securerandom) {
      throw new IllegalStateException(sprucda.spr_u2156__u201C_/* $VF was: spr⅖“ */("Tk~izortu;uto;hnkktio~\u007f"));
   }

   @Override
   public boolean spr_u2446__uFEFF__u2014_/* $VF was: spr⑆﻿— */() {
      return true;
   }

   private /* synthetic */ BigInteger spr_u2532__uFE34_(byte[] arg0) {
        BigInteger bigInteger = new BigInteger(1, arg0);
        if (arg0.length * 8 > this.spr_u2031_.bitLength()) {
            bigInteger = bigInteger.shiftRight(arg0.length * 8 - this.spr_u2031_.bitLength());
        }
        return bigInteger;
    }
}
