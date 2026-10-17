package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.Signature;

public class sprybk implements sprge {
   public final byte[] spr_u2018_;
   public final java.io.OutputStream spr_u2020_;
   public final sprpak spr_u2026_;
   public final byte[] spr_u203C_;
   public final sprjj spr_u201D_;
   public final java.security.Signature spr_u2031_;

   public sprybk(sprpak sprpak, OutputStream outputstream, sprjj sprjj, Signature signature, byte[] abyte, byte[] abyte1) {
      this.spr_u2026_ = sprpak;
      this.spr_u2020_ = outputstream;
      this.spr_u201D_ = sprjj;
      this.spr_u2031_ = signature;
      this.spr_u203C_ = abyte;
      this.spr_u2018_ = abyte1;
   }

   @Override
   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) {
      byte[] abyte1 = this.spr_u201D_.spr_u2525_/* $VF was: spr┥ */();

      try {
         this.spr_u2031_.initVerify(sprpak.spr_u258B__u2440_/* $VF was: spr▋⑀ */(this.spr_u2026_));
         this.spr_u2031_.update(abyte1);
         sprybk sprybk;
         if (this.spr_u203C_ != null && sproze.spr_u2520__u201D_/* $VF was: spr┠” */(abyte1, this.spr_u203C_)) {
            sprybk = this;
            byte[] abyte2 = this.spr_u201D_.spr_u2525_/* $VF was: spr┥ */();
            this.spr_u2031_.update(abyte2);
         } else {
            sprybk = this;
            this.spr_u2031_.update(this.spr_u2018_);
         }

         return sprybk.spr_u2031_.verify(abyte);
      } catch (Exception exception) {
         throw new RuntimeException(exception.getMessage(), exception);
      }
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u2020_;
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return null;
   }
}
