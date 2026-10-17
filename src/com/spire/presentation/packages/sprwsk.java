package com.spire.presentation.packages;

import com.spire.presentation.ShapeAlignmentEnum;
import java.math.BigInteger;

public class sprwsk implements sprbj {
   private int spr_u00B6_;
   private sprsuk spr_u201C_;
   private static final int spr_u2018_ = 160;
   private int spr_u2020_;
   private BigInteger spr_u2026_;
   private BigInteger spr_u203C_;
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   public sprwsk(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2) {
      this(biginteger, biginteger1, biginteger2, 0);
   }

   public BigInteger spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() {
      return this.spr_u2031_;
   }

   public int spr_u21AE__u2042_/* $VF was: spr↮⁂ */() {
      return this.spr_u00B6_;
   }

   public sprsuk spr_u232D__uFE3C_/* $VF was: spr⌭︼ */() {
      return this.spr_u201C_;
   }

   public sprwsk(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, int i, int j) {
      this(biginteger, biginteger1, biginteger2, i, j, null, null);
   }

   public BigInteger spr_u215B__uFE3B_/* $VF was: spr⅛︻ */() {
      return this.spr_u2026_;
   }

   public int spr_u2535__uFE3C_/* $VF was: spr┵︼ */() {
      return this.spr_u2020_;
   }

   public sprwsk(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, int i) {
      this(biginteger, biginteger1, biginteger2, spr_u2544__uFE3C_/* $VF was: spr╄︼ */(i), i, null, null);
   }

   @Override
   public int hashCode() {
      return this.spr_u2523__u2046_/* $VF was: spr┣⁆ */().hashCode()
         ^ this.spr_u2584__u2020_/* $VF was: spr▄† */().hashCode()
         ^ (this.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() != null ? this.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().hashCode() : 0);
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof sprwsk)) {
         return false;
      }

      sprwsk sprwsk = (sprwsk)object;
      if (this.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() != null) {
         if (!this.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */().equals(sprwsk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */())) {
            return false;
         }
      } else if (sprwsk.spr_u322C__u20DD_/* $VF was: spr㈬⃝ */() != null) {
         return false;
      }

      return sprwsk.spr_u2523__u2046_/* $VF was: spr┣⁆ */().equals(this.spr_u203C_) && sprwsk.spr_u2584__u2020_/* $VF was: spr▄† */().equals(this.spr_u201D_);
   }

   public sprwsk(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, BigInteger biginteger3, sprsuk sprsuk) {
      this(biginteger, biginteger1, biginteger2, 160, 0, biginteger3, sprsuk);
   }

   public BigInteger spr_u2584__u2020_/* $VF was: spr▄† */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u2523__u2046_/* $VF was: spr┣⁆ */() {
      return this.spr_u203C_;
   }

   public sprwsk(BigInteger biginteger, BigInteger biginteger1, BigInteger biginteger2, int i, int j, BigInteger biginteger3, sprsuk sprsuk) {
      if (j != 0) {
         if (j > biginteger.bitLength()) {
            throw new IllegalArgumentException(
               ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "AcSe\u0016g\u0016}WgCn\u0016xFnUbPbSo\u001a+_\u007f\u0016fCxB+EjBbEmO+\u0004U\u001eg\u001b:\u001f+\n6\u0016{"
               )
            );
         }

         if (j < i) {
            throw new IllegalArgumentException(
               sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "p\tb\u000f'\r'\u0017f\rr\u0004'\u0012w\u0004d\ba\bb\u0005+An\u0015'\ff\u0018'\u000fh\u0015'\u0003bAk\u0004t\u0012'\u0015o\u0000iAjAq\u0000k\u0014b"
               )
            );
         }
      }

      if (i > biginteger.bitLength()
         && !sprjcf.spr_u2042__u222D_/* $VF was: spr⁂∭ */(ShapeAlignmentEnum.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ud[%E{_yS%Fx[dRnZ%EnU~DbBr\u0018o^%WgZdATCeEjPni{i}WgCn"))) {
         throw new IllegalArgumentException(
            sprsdz.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "r\u000ft\u0000a\u0004'\u0011'\u0017f\rr\u0004'\u0012hAt\ff\rkAt\u0011b\u0002n\u0007n\u0002'\r'\u0013b\u0010r\bu\u0004c"
            )
         );
      }

      this.spr_u201D_ = biginteger1;
      this.spr_u203C_ = biginteger;
      this.spr_u2031_ = biginteger2;
      this.spr_u00B6_ = i;
      this.spr_u2020_ = j;
      this.spr_u2026_ = biginteger3;
      this.spr_u201C_ = sprsuk;
   }

   public sprwsk(BigInteger biginteger, BigInteger biginteger1) {
      this(biginteger, biginteger1, null, 0);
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
