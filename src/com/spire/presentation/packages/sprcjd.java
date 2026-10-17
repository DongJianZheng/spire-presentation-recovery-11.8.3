package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprcjd {
   private boolean spr_u201D_;
   private sprmtc spr_u2031_;

   public int spr_u2507_/* $VF was: spr┇ */() {
      int i = this.spr_u2031_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().bitLength();
      return this.spr_u201D_ ? (i + 7) / 8 - 1 : (i + 7) / 8;
   }

   public byte[] spr_u322E__u20DE__uFE3C_/* $VF was: spr㈮⃞︼ */(BigInteger biginteger) {
      byte[] abyte = biginteger.toByteArray();
      if (this.spr_u201D_) {
         if (abyte[0] == 0 && abyte.length > this.spr_u2502_/* $VF was: spr│ */()) {
            byte[] abyte4 = new byte[abyte.length - 1];
            boolean flag = true;
            byte[] abyte2 = abyte4;
            System.arraycopy(abyte, 1, abyte2, 0, abyte2.length);
            return abyte2;
         }

         if (abyte.length < this.spr_u2502_/* $VF was: spr│ */()) {
            byte[] abyte6 = new byte[this.spr_u2502_/* $VF was: spr│ */()];
            boolean flag2 = true;
            byte[] abyte1 = abyte6;
            System.arraycopy(abyte, 0, abyte1, abyte1.length - abyte.length, abyte.length);
            return abyte1;
         }
      } else if (abyte[0] == 0) {
         byte[] abyte5 = new byte[abyte.length - 1];
         boolean flag1 = true;
         byte[] abyte3 = abyte5;
         System.arraycopy(abyte, 1, abyte3, 0, abyte3.length);
         return abyte3;
      }

      return abyte;
   }

   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      sprcjd sprcjd;
      if (sprt instanceof spraed) {
         spraed spraed = (spraed)sprt;
         this.spr_u2031_ = (sprmtc)spraed.spr_u25D1_/* $VF was: spr◑ */();
         sprcjd = this;
      } else {
         this.spr_u2031_ = (sprmtc)sprt;
         sprcjd = this;
      }

      sprcjd.spr_u201D_ = (boolean)i;
   }

   public int spr_u2502_/* $VF was: spr│ */() {
      int i = this.spr_u2031_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */().bitLength();
      return this.spr_u201D_ ? (i + 7) / 8 : (i + 7) / 8 - 1;
   }

   public BigInteger spr_u2592__uFE3B_/* $VF was: spr▒︻ */(byte[] abyte, int i, int j) {
      if (j > this.spr_u2507_/* $VF was: spr┇ */() + 1) {
         throw new sprjkd(sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("cgz|~)~fe)fhxno)lfx)XZK)i`zao{$"));
      }

      if (j == this.spr_u2507_/* $VF was: spr┇ */() + 1 && !this.spr_u201D_) {
         throw new sprjkd(spracda.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u0007>\u001c:I:\u0006!I\"\b<\u000e+I(\u0006<I\u001c:\u000fI-\u0000>\u0001+\u001b`"));
      }

      byte[] abyte1;
      if (i == 0 && j == abyte.length) {
         abyte1 = abyte;
      } else {
         byte[] abyte2 = new byte[j];
         boolean flag = true;
         abyte1 = abyte2;
         System.arraycopy(abyte, i, abyte1, 0, j);
      }

      BigInteger biginteger;
      if ((biginteger = new BigInteger(1, abyte1)).compareTo(this.spr_u2031_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */()) >= 0) {
         throw new sprjkd(sprpon.spr_u2156__u201C_/* $VF was: spr⅖“ */("cgz|~)~fe)fhxno)lfx)XZK)i`zao{$"));
      } else {
         return biginteger;
      }
   }

   public BigInteger spr_u2247__uFE3C_/* $VF was: spr≇︼ */(BigInteger biginteger) {
      if (this.spr_u2031_ instanceof sprisc) {
         sprisc sprisc = (sprisc)this.spr_u2031_;
         sprisc spriscx = (sprisc)this.spr_u2031_;
         BigInteger biginteger1 = ((sprisc)this.spr_u2031_).spr_u2523__u2046_/* $VF was: spr┣⁆ */();
         BigInteger biginteger2 = sprisc.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */();
         BigInteger biginteger3 = spriscx.spr_u2327__uFE3B_/* $VF was: spr⌧︻ */();
         BigInteger biginteger4 = sprisc.spr_u2023__uFE3B_/* $VF was: spr‣︻ */();
         BigInteger biginteger5 = spriscx.spr_u2542__u2046_/* $VF was: spr╂⁆ */();
         BigInteger biginteger6 = biginteger.remainder(biginteger1).modPow(biginteger3, biginteger1);
         BigInteger biginteger7 = biginteger.remainder(biginteger2).modPow(biginteger4, biginteger2);
         return biginteger6.subtract(biginteger7).multiply(biginteger5).mod(biginteger1).multiply(biginteger2).add(biginteger7);
      } else {
         return biginteger.modPow(this.spr_u2031_.spr_u2555__uFE3B_/* $VF was: spr╕︻ */(), this.spr_u2031_.spr_u2542__uFE3B_/* $VF was: spr╂︻ */());
      }
   }
}
