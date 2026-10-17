package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprnhl {
   private final BigInteger spr_u203C_;
   private final BigInteger spr_u201D_;
   private final BigInteger spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3;
      int l1 = 5 << 4 ^ 3 << 2 ^ 1;
      int i2 = 5 << 4 ^ 2 << 2 ^ 1;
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

   public sprnhl(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, boolean i) {
      sprkil.spr_u250C__u06E9_/* $VF was: spr┌۩ */(biginteger, "p");
      sprkil.spr_u250C__u06E9_/* $VF was: spr┌۩ */(biginteger1, sprfxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("h"));
      sprkil.spr_u250C__u06E9_/* $VF was: spr┌۩ */(biginteger2, "g");
      if (!i) {
         if (!biginteger.subtract(sprkil.spr_u201D_).mod(biginteger1).equals(sprkil.spr_u2031_)) {
            throw new IllegalArgumentException(sprxnc.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u000ep\u0003,V2WaA$\u0003$U$M-ZaG(U(P(A-FaA8\u00030"));
         }

         if (biginteger2.compareTo(BigInteger.valueOf(2L)) == -1 || biginteger2.compareTo(biginteger.subtract(sprkil.spr_u201D_)) == 1) {
            throw new IllegalArgumentException(sprfxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("~\u0017tBjC9U|\u0017pY9l+\u001b9G4\u0006D"));
         }

         if (!biginteger2.modPow(biginteger1, biginteger).equals(sprkil.spr_u201D_)) {
            throw new IllegalArgumentException(sprxnc.spr_u2156__u201C_/* $VF was: spr⅖“ */("D\u001fRaN.GaSaN4P5\u0003$R4B-\u0003p"));
         }

         if (!biginteger.isProbablePrime(20)) {
            throw new IllegalArgumentException(sprfxd.spr_u2156__u201C_/* $VF was: spr⅖“ */("i\u0017tBjC9U|\u0017iEpZ|"));
         }

         if (!biginteger1.isProbablePrime(20)) {
            throw new IllegalArgumentException(sprxnc.spr_u2156__u201C_/* $VF was: spr⅖“ */("0\u0003,V2WaA$\u00031Q(N$"));
         }
      }

      this.spr_u203C_ = biginteger;
      this.spr_u2031_ = biginteger1;
      this.spr_u201D_ = biginteger2;
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u203C_;
   }

   public sprnhl(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      this(biginteger, biginteger1, biginteger2, false);
   }

   public BigInteger spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u2031_;
   }
}
