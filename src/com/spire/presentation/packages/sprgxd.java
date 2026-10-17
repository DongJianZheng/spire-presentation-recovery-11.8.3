package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.SecureRandom;

public class sprgxd implements sproa {
   private sprije spr_u2026_;
   private sprnld spr_u201D_;
   private Object spr_u2031_;
   public final com.spire.presentation.packages.sprutd spr_u203C_;

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u2026_;
   }

   @Override
   public spreya spr_u2447_/* $VF was: spr⑇ */() {
      return new spreya(this.spr_u2026_, this.spr_u201D_.spr_u2447_/* $VF was: spr⑇ */());
   }

   public sprgxd(sprutd sprutd, sprtzd sprtzd, int i, SecureRandom securerandom) throws sprlqd {
      this.spr_u203C_ = sprutd;
      if (securerandom == null) {
         securerandom = new SecureRandom();
      }

      sprwed sprwed = sprutd.spr_u2521__u21A0_/* $VF was: spr┡↠ */(sprutd).spr_u2535__u21A0_/* $VF was: spr┵↠ */(sprtzd, securerandom);
      this.spr_u201D_ = new sprnld(sprwed.spr_u258B__uFE3C_/* $VF was: spr▋︼ */());
      this.spr_u2026_ = sprutd.spr_u2521__u21A0_/* $VF was: spr┡↠ */(sprutd).spr_u2524__u21A0_/* $VF was: spr┤↠ */(sprtzd, this.spr_u201D_, securerandom);
      sprutd.spr_u2521__u21A0_/* $VF was: spr┡↠ */(sprutd);
      this.spr_u2031_ = sprcvd.spr_u25A5__u21A1_/* $VF was: spr▥↡ */(true, this.spr_u201D_, this.spr_u2026_);
   }

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      return this.spr_u2031_ instanceof sprxdd ? new sprkjd(outputstream, (sprxdd)this.spr_u2031_) : new sprkjd(outputstream, (sprqk)this.spr_u2031_);
   }
}
