package com.spire.presentation.packages;

import java.security.Provider;
import java.security.interfaces.ECPublicKey;

public class sprfck {
   private sprrr spr_u203C_ = new sprrul();
   private final ECPublicKey spr_u201D_;
   private final byte[] spr_u2031_;

   public sprfck spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u203C_ = new sprkhi(provider);
      return this;
   }

   public sprfck spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u203C_ = new sprxil(s);
      return this;
   }

   public sprdyj spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprdyj(this.spr_u201D_, this.spr_u2031_, this.spr_u203C_, null);
   }

   public sprfck(ECPublicKey ecpublickey, byte[] abyte) {
      this.spr_u201D_ = ecpublickey;
      this.spr_u2031_ = abyte;
   }
}
