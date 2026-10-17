package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.SecureRandom;

public class sprwol implements sprmh {
   public Object spr_u2026_;
   private sprddm spr_u201D_;
   private sprtpk spr_u2031_;
   public final com.spire.presentation.packages.sprqtl spr_u203C_;

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      return sprnnk.spr_u2515__u2444_/* $VF was: spr┕⑄ */(outputstream, this.spr_u2026_);
   }

   public sprwol(sprqtl sprqtl, sprlem sprlem, int i, SecureRandom securerandom) throws sprlyl {
      this.spr_u203C_ = sprqtl;
      if (securerandom == null) {
         securerandom = new SecureRandom();
      }

      sprjyk sprjyk = sprqtl.spr_u2551__u244A_/* $VF was: spr║⑊ */(sprqtl).spr_u2506__u246B_/* $VF was: spr┆⑫ */(sprlem, i, securerandom);
      this.spr_u2031_ = new sprtpk(sprjyk.spr_u258B__uFE3C_/* $VF was: spr▋︼ */());
      this.spr_u201D_ = sprqtl.spr_u2551__u244A_/* $VF was: spr║⑊ */(sprqtl).spr_u2121__u244A_/* $VF was: spr℡⑊ */(sprlem, this.spr_u2031_, securerandom);
      this.spr_u2026_ = sprmol.spr_u222F__u2446_/* $VF was: spr∯⑆ */(true, this.spr_u2031_, this.spr_u201D_);
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprnfg spr_u2447_/* $VF was: spr⑇ */() {
      return new sprnfg(this.spr_u201D_, this.spr_u2031_.spr_u2447_/* $VF was: spr⑇ */());
   }
}
