package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprhag extends sprmbg {
   private sprsvf spr_u201D_ = new sprsvf();
   private sprsil spr_u2031_;

   public com.spire.presentation.packages.spramk spr_u2154__u222F_(byte[] arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprmbg)(this)).spr_u2031_;
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         java.lang.IllegalStateException recoveredValue4 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprhgaa.spr_u2156__u201C_((java.lang.String)(("\u0012h\u0019q\u0014x\u0002=\u0011q\u0002x\u0011y\t=\u0005n\u0015y"))))));
         throw recoveredValue4;
      }
      ((com.spire.presentation.packages.sprmbg)(this)).spr_u2031_ = ((1 & 1) != 0);
      com.spire.presentation.packages.sprepk recoveredValue5 = ((com.spire.presentation.packages.sprmbg)(this)).spr_u203C_;
      com.spire.presentation.packages.sprsvf recoveredValue6 = ((com.spire.presentation.packages.sprhag)(this)).spr_u201D_;
      com.spire.presentation.packages.spryvf recoveredValue7 = com.spire.presentation.packages.sprmbg.spr_u215B__u222E_((byte[])(arg0));
      byte[] recoveredValue8 = ((com.spire.presentation.packages.sprsvf)(recoveredValue6)).spr_u2531__u2013_((com.spire.presentation.packages.sprbj)(recoveredValue7));
      com.spire.presentation.packages.sprepk recoveredValue9 = ((com.spire.presentation.packages.sprepk)(recoveredValue5)).spr_u2579__u2446_((byte[])(recoveredValue8));
      com.spire.presentation.packages.sprepk recoveredValue10 = ((com.spire.presentation.packages.sprmbg)(this)).spr_u203C_;
      com.spire.presentation.packages.spramk recoveredValue11 = ((com.spire.presentation.packages.sprepk)(recoveredValue10)).spr_u2535__u2013_();
      return (com.spire.presentation.packages.spramk)(recoveredValue11);
   }

   public byte[] spr_u2155__u222F_/* $VF was: spr⅕∯ */() {
      return sprmbg.spr_u2579__u2243_/* $VF was: spr╹≃ */((spryvf)this.spr_u2031_.spr_u2155_/* $VF was: spr⅕ */());
   }

   public sprhag(sprddm sprddm, byte[] abyte, byte[] abyte1, SecureRandom securerandom) {
      super(sprddm, abyte, abyte1, securerandom);
      sprowf sprowf = new sprowf();
      sprowf.spr_u253A_/* $VF was: spr┺ */(new sprgye(securerandom, 2048));
      this.spr_u2031_ = sprowf.spr_u2503_/* $VF was: spr┃ */();
      this.spr_u201D_.spr_u2547__u2013_/* $VF was: spr╇– */(this.spr_u2031_.spr_u252B_/* $VF was: spr┫ */());
   }

   public sprmbg spr_u2476__u222F_/* $VF was: spr⑶∯ */(byte[] abyte) {
      this.spr_u203C_.spr_u2476__u222F_/* $VF was: spr⑶∯ */(abyte);
      return this;
   }
}
