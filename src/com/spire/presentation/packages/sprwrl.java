package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.SecureRandom;

public class sprwrl implements sprmh {
   private sprtpk spr_u2026_;
   private sprddm spr_u203C_;
   private Object spr_u2031_;
   public final com.spire.presentation.packages.sprgwl spr_u201D_;

   @Override
   public sprnfg spr_u2447_/* $VF was: spr⑇ */() {
      return new sprnfg(this.spr_u203C_, this.spr_u2026_.spr_u2447_/* $VF was: spr⑇ */());
   }

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      return sprnnk.spr_u2515__u2444_/* $VF was: spr┕⑄ */(outputstream, this.spr_u2031_);
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u203C_;
   }

   public sprwrl(sprgwl sprgwl, sprlem sprlem, int i, SecureRandom securerandom) throws sprcsl {
      this.spr_u201D_ = sprgwl;
      securerandom = sprybl.spr_u2554__u244A_/* $VF was: spr╔⑊ */(securerandom);
      sprjyk sprjyk = sprgwl.spr_u252D__u2476_/* $VF was: spr┭⑶ */(sprgwl).spr_u233B__u2446_/* $VF was: spr⌻⑆ */(sprlem, securerandom);
      this.spr_u2026_ = new sprtpk(sprjyk.spr_u258B__uFE3C_/* $VF was: spr▋︼ */());
      this.spr_u203C_ = sprgwl.spr_u252D__u2476_/* $VF was: spr┭⑶ */(sprgwl).spr_u2121__u244A_/* $VF was: spr℡⑊ */(sprlem, this.spr_u2026_, securerandom);
      sprgwl.spr_u252D__u2476_/* $VF was: spr┭⑶ */(sprgwl);
      this.spr_u2031_ = sprrsl.spr_u222F__u2446_/* $VF was: spr∯⑆ */(true, this.spr_u2026_, this.spr_u203C_);
   }
}
