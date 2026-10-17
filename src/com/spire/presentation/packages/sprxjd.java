package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprxjd extends sprccb {
   private int spr_u203C_;
   private boolean spr_u201D_ = false;
   private int spr_u2031_;

   public int spr_u25A9__uFE34_/* $VF was: spr▩︴ */() {
      return this.spr_u203C_;
   }

   public sprxjd(SecureRandom securerandom, int i, int j, int k) {
      this(securerandom, i, j, k, false);
   }

   public sprxjd(SecureRandom securerandom, int i, int j, int k, boolean l) {
      super(securerandom, i);
      this.spr_u2031_ = j;
      if (k % 2 == 1) {
         throw new IllegalArgumentException(
            sproah.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u000b(61\u00040\t\f\u00175\b9\u0016|\b)\u0016(E>\u0000|\u0004|\b)\t(\f,\t9E3\u0003|W")
         );
      }

      if (k < 30) {
         throw new IllegalArgumentException(
            sprlsy.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001bG\fz\u0015H\u0014E([\u0011D\u001dZXD\rZ\f\t\u001aLX\u0017E\tK\u0019XO\u0017[XZ\u001dJ\r[\u0011]\u0001\t\nL\u0019Z\u0017G\u000b"
            )
         );
      }

      this.spr_u203C_ = k;
      this.spr_u201D_ = (boolean)l;
   }

   public boolean spr_u2531__uFE3B_/* $VF was: spr┱︻ */() {
      return this.spr_u201D_;
   }

   public int spr_u2328__uFE3B_/* $VF was: spr⌨︻ */() {
      return this.spr_u2031_;
   }
}
