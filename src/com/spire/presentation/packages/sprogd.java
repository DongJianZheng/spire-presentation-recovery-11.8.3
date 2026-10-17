package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprogd {
   public sprlc spr_u203C_;
   public BigInteger spr_u201D_;
   public BigInteger spr_u2031_;

   public void spr_u2535__u06E9_/* $VF was: spr┵۩ */(BigInteger biginteger, BigInteger biginteger1, sprlc sprlc) {
      this.spr_u2031_ = biginteger;
      this.spr_u201D_ = biginteger1;
      this.spr_u203C_ = sprlc;
   }

   public BigInteger spr_u222C__u21A1_/* $VF was: spr∬↡ */(byte[] abyte, byte[] abyte1, byte[] abyte2) {
      BigInteger biginteger = sprjnd.spr_u233B__u21A1_/* $VF was: spr⌻↡ */(this.spr_u203C_, this.spr_u2031_, abyte, abyte1, abyte2);
      return this.spr_u201D_.modPow(biginteger, this.spr_u2031_);
   }
}
