package com.spire.presentation.packages;

import java.math.BigInteger;
import javax.crypto.spec.DHParameterSpec;

public class sprrhi extends DHParameterSpec {
   private sprsuk spr_u2026_;
   private final BigInteger spr_u203C_;
   private final int spr_u201D_;
   private final BigInteger spr_u2031_;

   public sprrhi(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3, int i, int j) {
      super(biginteger, biginteger2, j);
      this.spr_u2031_ = biginteger1;
      this.spr_u203C_ = biginteger3;
      this.spr_u201D_ = i;
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u2031_;
   }

   public sprrhi(sprwsk sprwsk) {
      this(
         sprwsk.spr_u2523__u2046_/* $VF was: spr┣⁆ */(),
         sprwsk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */(),
         sprwsk.spr_u2584__u2020_/* $VF was: spr▄† */(),
         sprwsk.spr_u215B__uFE3B_/* $VF was: spr⅛︻ */(),
         sprwsk.spr_u21AE__u2042_/* $VF was: spr↮⁂ */(),
         sprwsk.spr_u2535__uFE3C_/* $VF was: spr┵︼ */()
      );
      this.spr_u2026_ = sprwsk.spr_u232D__uFE3C_/* $VF was: spr⌭︼ */();
   }

   public sprrhi(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, int i) {
      this(biginteger, biginteger1, biginteger2, null, i);
   }

   public sprrhi(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3, int i) {
      this(biginteger, biginteger1, biginteger2, biginteger3, 0, i);
   }

   public int spr_u21AE__u2042_/* $VF was: spr↮⁂ */() {
      return this.spr_u201D_;
   }

   public sprrhi(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      this(biginteger, biginteger1, biginteger2, null, 0);
   }

   public sprwsk spr_u2121__uFE3B_/* $VF was: spr℡︻ */() {
      return new sprwsk(this.getP(), this.getG(), this.spr_u2031_, this.spr_u201D_, this.getL(), this.spr_u203C_, this.spr_u2026_);
   }

   public BigInteger spr_u215B__uFE3B_/* $VF was: spr⅛︻ */() {
      return this.spr_u203C_;
   }
}
