package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.SecureRandom;

public class sprwvl extends sprwol implements sprpw {
   private sprzu spr_u201D_;
   private sprbqg spr_u2031_;
   public final com.spire.presentation.packages.sprqtl spr_u203C_;

   @Override
   public OutputStream spr_u21C7__u2013_/* $VF was: spr⇇– */() {
      return new sprxql(this.spr_u201D_);
   }

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      this.spr_u2031_ = new sprbqg(outputstream, this.spr_u201D_.spr_u2444_/* $VF was: spr⑄ */().length);
      return sprnnk.spr_u2515__u2444_/* $VF was: spr┕⑄ */(this.spr_u2031_, this.spr_u2026_);
   }

   public sprwvl(sprqtl sprqtl, sprlem sprlem, int i, SecureRandom securerandom) throws sprlyl {
      super(sprqtl, sprlem, i, securerandom);
      this.spr_u203C_ = sprqtl;
      this.spr_u201D_ = this.spr_u2531_/* $VF was: spr┱ */();
   }

   @Override
   public byte[] spr_uFE34__u2013_/* $VF was: spr︴– */() {
      return this.spr_u2031_.spr_u2444_/* $VF was: spr⑄ */();
   }

   private com.spire.presentation.packages.sprzu spr_u2531_() {
      java.lang.Object recoveredValue0 = ((com.spire.presentation.packages.sprwol)(this)).spr_u2026_;
      boolean recoveredValue1 = ((java.lang.Object)(recoveredValue0) instanceof com.spire.presentation.packages.sprzu);
      if (!((recoveredValue1 ? 1 : 0) != 0)) {
         java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprrdaa.spr_u2156__u201C_((java.lang.String)(("^%j)g.+?dkh9n*\u007f.+\n~?c.e?b(j?n/+\u0004~?{>\u007fkN%h9r;\u007f$yk|\"\u007f#d>\u007fkJ>\u007f#n%\u007f\"h*n/+\u000fj?jkh\"{#n9*"))))));
         throw recoveredValue5;
      }
      java.lang.Object recoveredValue6 = ((com.spire.presentation.packages.sprwol)(this)).spr_u2026_;
      com.spire.presentation.packages.sprzu recoveredValue7 = (com.spire.presentation.packages.sprzu)((java.lang.Object)(recoveredValue6));
      return (com.spire.presentation.packages.sprzu)(recoveredValue7);
   }
}
