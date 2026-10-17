package com.spire.presentation.packages;

import java.security.Provider;
import java.security.SecureRandom;
import javax.crypto.SecretKey;

public class sprrvd extends sprwsd {
   public sprrvd spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      ((sprrhb)this.spr_u201D_).spr_u253B__u2042_/* $VF was: spr┻⁂ */(s);
      return this;
   }

   public sprrvd(sprkne sprkne, SecretKey secretkey) {
      super(sprkne, new sprrhb(secretkey));
   }

   public sprrvd spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      ((sprrhb)this.spr_u201D_).spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(provider);
      return this;
   }

   public sprrvd(byte[] abyte, SecretKey secretkey) {
      this(new sprkne(abyte, null, null), secretkey);
   }

   public sprrvd spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      ((sprrhb)this.spr_u201D_).spr_u2159__u2042_/* $VF was: spr⅙⁂ */(securerandom);
      return this;
   }
}
