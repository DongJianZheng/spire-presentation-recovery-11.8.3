package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprdgd implements spry {
   private sprold spr_u201D_;
   private static final BigInteger spr_u2031_ = BigInteger.valueOf(1L);

   @Override
   public void spr_u250D_/* $VF was: spr┍ */(sprccb sprccb) {
      this.spr_u201D_ = (sprold)sprccb;
   }

   @Override
   public sprwnd spr_u2503_/* $VF was: spr┃ */() {
      sprdgd sprdgd = this;
      int i;
      int j = (i = this.spr_u201D_.spr_u251B__u2046_/* $VF was: spr┛⁆ */()) >>> 1;
      int k = i - j;
      int l = i / 3;
      int i1 = i >>> 2;
      BigInteger biginteger4 = this.spr_u201D_.spr_u2157__uFE34_/* $VF was: spr⅗︴ */();
      BigInteger biginteger = this.spr_u253C__uFE3C_/* $VF was: spr┼︼ */(k, biginteger4);

      while (true) {
         BigInteger biginteger1;
         while ((biginteger1 = sprdgd.spr_u253C__uFE3C_/* $VF was: spr┼︼ */(j, biginteger4)).subtract(biginteger).abs().bitLength() >= l) {
            BigInteger biginteger2;
            if ((biginteger2 = biginteger.multiply(biginteger1)).bitLength() != i) {
               biginteger = biginteger.max(biginteger1);
               sprdgd = this;
            } else {
               if (sprotb.spr_u2592__u203B_/* $VF was: spr▒※ */(biginteger2) >= i1) {
                  if (biginteger.compareTo(biginteger1) < 0) {
                     BigInteger biginteger11 = biginteger;
                     biginteger = biginteger1;
                     biginteger1 = biginteger11;
                  }

                  BigInteger biginteger5 = biginteger.subtract(spr_u2031_);
                  BigInteger biginteger6 = biginteger1.subtract(spr_u2031_);
                  BigInteger biginteger7 = biginteger5.multiply(biginteger6);
                  BigInteger biginteger3;
                  BigInteger biginteger12 = biginteger3 = biginteger4.modInverse(biginteger7);
                  BigInteger biginteger8 = biginteger12.remainder(biginteger5);
                  BigInteger biginteger9 = biginteger12.remainder(biginteger6);
                  BigInteger biginteger10 = biginteger1.modInverse(biginteger);
                  return new sprwnd(
                     new sprmtc(false, biginteger2, biginteger4),
                     new sprisc(biginteger2, biginteger4, biginteger3, biginteger, biginteger1, biginteger8, biginteger9, biginteger10)
                  );
               }

               sprdgd = this;
               biginteger = this.spr_u253C__uFE3C_/* $VF was: spr┼︼ */(k, biginteger4);
            }
         }

         sprdgd = this;
      }
   }

   public BigInteger spr_u253C__uFE3C_/* $VF was: spr┼︼ */(int i, BigInteger biginteger) {
      BigInteger biginteger1;
      while (
         (biginteger1 = new BigInteger(i, 1, this.spr_u201D_.spr_u257D__u2046_/* $VF was: spr╽⁆ */())).mod(biginteger).equals(spr_u2031_)
            || !biginteger1.isProbablePrime(this.spr_u201D_.spr_u2328__uFE3B_/* $VF was: spr⌨︻ */())
            || !biginteger.gcd(biginteger1.subtract(spr_u2031_)).equals(spr_u2031_)
      ) {
      }

      return biginteger1;
   }
}
