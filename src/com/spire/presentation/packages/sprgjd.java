package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprgjd {
   private final BigInteger spr_u203C_;
   private final BigInteger spr_u201D_;
   private final BigInteger spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 3;
      int l1 = 4 << 3 ^ 5;
      int i2 = 5 << 3 ^ 4;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public sprgjd(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, boolean i) {
      spryld.spr_u250C__u06E9_/* $VF was: spr┌۩ */(biginteger, "p");
      spryld.spr_u250C__u06E9_/* $VF was: spr┌۩ */(biginteger1, sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */("-"));
      spryld.spr_u250C__u06E9_/* $VF was: spr┌۩ */(biginteger2, "g");
      if (!i) {
         if (!biginteger.subtract(spryld.spr_u2031_).mod(biginteger1).equals(spryld.spr_u201D_)) {
            throw new IllegalArgumentException(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Dp\u0005}Y(G)\u0014?Q}Q+Q3X$\u00149]+].]?X8\u0014?M}E"));
         }

         if (biginteger2.compareTo(BigInteger.valueOf(2L)) == -1 || biginteger2.compareTo(biginteger.subtract(spryld.spr_u2031_)) == 1) {
            throw new IllegalArgumentException(sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */(";H1\u001d/\u001c|\n9H5\u0006|3nD|\u0018qY\u0001"));
         }

         if (!biginteger2.modPow(biginteger1, biginteger).equals(spryld.spr_u2031_)) {
            throw new IllegalArgumentException(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */(":j,\u00140[9\u0014-\u00140A.@}Q,A<X}\u0005"));
         }

         if (!biginteger.isProbablePrime(20)) {
            throw new IllegalArgumentException(sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */(",H1\u001d/\u001c|\n9H,\u001a5\u00059"));
         }

         if (!biginteger1.isProbablePrime(20)) {
            throw new IllegalArgumentException(sprpzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("E}Y(G)\u0014?Q}D/]0Q"));
         }
      }

      this.spr_u2031_ = biginteger;
      this.spr_u203C_ = biginteger1;
      this.spr_u201D_ = biginteger2;
   }

   public sprgjd(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      this(biginteger, biginteger1, biginteger2, false);
   }

   public BigInteger spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u203C_;
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u2031_;
   }
}
