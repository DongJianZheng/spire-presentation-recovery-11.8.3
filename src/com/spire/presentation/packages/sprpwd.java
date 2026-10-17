package com.spire.presentation.packages;

import java.io.InputStream;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;

public class sprpwd implements sprfa {
   public final javax.crypto.Cipher spr_u203C_;
   public final sprije spr_u201D_;
   public final sprmyd spr_u2031_;

   @Override
   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      return new CipherInputStream(inputstream, this.spr_u203C_);
   }

   public sprpwd(sprmyd sprmyd, sprije sprije, Cipher cipher) {
      this.spr_u2031_ = sprmyd;
      this.spr_u201D_ = sprije;
      this.spr_u203C_ = cipher;
   }

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u201D_;
   }
}
