package com.spire.presentation.packages;

@sprtea
public class sprjqx {
   private String spr_u2020_;
   private int spr_u2026_;
   private sprtyo spr_u203C_;
   private int spr_u201D_;
   private byte[] spr_u2031_;

   public int spr_u2515__u2519_/* $VF was: spr┕┙ */() {
      int a;
      if ((a = this.spr_u2026_ >> 4) > 5) {
         a = 0;
      }

      return a;
   }

   public int spr_u00A9__u251F_/* $VF was: spr©┟ */() {
      int a;
      if ((a = this.spr_u2026_ & 15) > 2) {
         a = a == 8 ? 1 : 0;
      }

      return a;
   }

   public int spr_u2517__u250E_/* $VF was: spr┗┎ */() {
      return this.spr_u201D_;
   }

   public String spr_uFEFF__u2014__u2544_/* $VF was: spr﻿—╄ */() {
      return this.spr_u2020_;
   }

   public void spr_u25D0__u2584_/* $VF was: spr◐▄ */(int i, sprklr sprklr) {
      this.spr_u203C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(i, sprklr);
   }

   @sprtea
   public void spr_u2535__u2584_/* $VF was: spr┵▄ */(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   public sprklr spr_u2529__u2585_/* $VF was: spr┩▅ */(int i) {
      if (this.spr_u203C_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(i)) {
         return (sprklr)this.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(i);
      } else if (this.spr_u203C_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(0)) {
         return (sprklr)this.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(0);
      } else {
         throw new sprbzja();
      }
   }

   @sprtea
   public byte[] spr_u2556__u00A9_/* $VF was: spr╖© */() {
      return this.spr_u2031_;
   }

   public sprjqx(String s, int i, int j) {
      this.spr_u2020_ = s;
      this.spr_u201D_ = i;
      this.spr_u2026_ = j;
      this.spr_u203C_ = new sprtyo();
   }
}
