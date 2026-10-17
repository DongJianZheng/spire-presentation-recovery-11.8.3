package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprzmd implements sprt {
   private static final int spr_u00B6_ = 160;
   private sprqnd spr_u201C_;
   private BigInteger spr_u2018_;
   private BigInteger spr_u2020_;
   private BigInteger spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private BigInteger spr_u2031_;

   public sprzmd(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, int i, int j, BigInteger biginteger3, sprqnd sprqnd) {
      if (j != 0) {
         if (BigInteger.valueOf(2L ^ j - 1).compareTo(biginteger) == 1) {
            throw new IllegalArgumentException(
               sprzyd.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u00101\u00027G5G/\u00065\u0012<G*\u0017<\u00040\u00010\u0002=Ky\u000e-G4\u0012*\u0013y\u00148\u00130\u0014?\u001eyU\u0007O5JhNy[dG)"
               )
            );
         }

         if (j < i) {
            throw new IllegalArgumentException(
               sprtpa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0013\u0013\u0001\u0015D\u0017D\r\u0005\u0017\u0011\u001eD\b\u0014\u001e\u0007\u0012\u0002\u0012\u0001\u001fH[\r\u000fD\u0016\u0005\u0002D\u0015\u000b\u000fD\u0019\u0001[\b\u001e\u0017\bD\u000f\f\u001a\n[\t[\u0012\u001a\b\u000e\u0001"
               )
            );
         }
      }

      this.spr_u2026_ = biginteger1;
      this.spr_u2020_ = biginteger;
      this.spr_u2031_ = biginteger2;
      this.spr_u201D_ = i;
      this.spr_u203C_ = j;
      this.spr_u2018_ = biginteger3;
      this.spr_u201C_ = sprqnd;
   }

   public sprzmd(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3, sprqnd sprqnd) {
      this(biginteger, biginteger1, biginteger2, 160, 0, biginteger3, sprqnd);
   }

   @Override
   public int hashCode() {
      return this.spr_u2523__u2046_/* $VF was: spr┣⁆ */().hashCode()
         ^ this.spr_u2584__u2020_/* $VF was: spr▄† */().hashCode()
         ^ (this.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() != null ? this.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().hashCode() : 0);
   }

   public int spr_u21AE__u2042_/* $VF was: spr↮⁂ */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u2020_;
   }

   public sprzmd(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, int i) {
      this(biginteger, biginteger1, biginteger2, spr_u2544__uFE3C_/* $VF was: spr╄︼ */(i), i, null, null);
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u2031_;
   }

   public BigInteger spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u2026_;
   }

   public sprzmd(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, int i, int j) {
      this(biginteger, biginteger1, biginteger2, i, j, null, null);
   }

   public sprzmd(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      this(biginteger, biginteger1, biginteger2, 0);
   }

   public int spr_u2535__uFE3C_/* $VF was: spr┵︼ */() {
      return this.spr_u203C_;
   }

   public sprqnd spr_u232D__uFE3C_/* $VF was: spr⌭︼ */() {
      return this.spr_u201C_;
   }

   public sprzmd(BigInteger biginteger, BigInteger biginteger1) {
      this(biginteger, biginteger1, null, 0);
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprzmd)) {
         return false;
      }

      sprzmd sprzmd = (sprzmd)object;
      if (this.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() != null) {
         if (!this.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().equals(sprzmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */())) {
            return false;
         }
      } else if (sprzmd.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() != null) {
         return false;
      }

      return sprzmd.spr_u2523__u2046_/* $VF was: spr┣⁆ */().equals(this.spr_u2020_) && sprzmd.spr_u2584__u2020_/* $VF was: spr▄† */().equals(this.spr_u2026_);
   }

   public BigInteger spr_u215B__uFE3B_/* $VF was: spr⅛︻ */() {
      return this.spr_u2018_;
   }

   private static int spr_u2544__uFE3C_(int arg0) {
      if (arg0 != 0) {
         if (arg0 >= 160) {
            return (int)(160);
         } else {
            return (int)(arg0);
         }
      } else {
         return (int)(160);
      }
   }
}
