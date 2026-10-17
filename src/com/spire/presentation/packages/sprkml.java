package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprkml {
   public sprgf spr_u203C_;
   public BigInteger spr_u201D_;
   public BigInteger spr_u2031_;

   public BigInteger spr_u222C__u21A1_/* $VF was: spr∬↡ */(byte[] abyte, byte[] abyte1, byte[] abyte2) {
      BigInteger biginteger = sprvbl.spr_u2583__u246B_/* $VF was: spr▃⑫ */(this.spr_u203C_, this.spr_u201D_, abyte, abyte1, abyte2);
      return this.spr_u2031_.modPow(biginteger, this.spr_u201D_);
   }

   public void spr_u00AE__u246B_/* $VF was: spr®⑫ */(BigInteger biginteger, BigInteger biginteger1, sprgf sprgf) {
      this.spr_u201D_ = biginteger;
      this.spr_u2031_ = biginteger1;
      this.spr_u203C_ = sprgf;
   }

   public void spr_u2022__u246B_/* $VF was: spr•⑫ */(sprzok sprzok, sprgf sprgf) {
      this.spr_u201D_ = sprzok.spr_u2444__u00AC_/* $VF was: spr⑄¬ */();
      this.spr_u2031_ = sprzok.spr_u2584__u2020_/* $VF was: spr▄† */();
      this.spr_u203C_ = sprgf;
   }
}
