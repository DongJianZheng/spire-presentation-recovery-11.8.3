package com.spire.presentation.packages;

import java.io.InputStream;
import javax.crypto.Cipher;
import javax.crypto.CipherInputStream;

public class sprxud implements sprfa {
   public final sprije spr_u203C_;
   public final javax.crypto.Cipher spr_u201D_;
   public final sprnxd spr_u2031_;

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u203C_;
   }

   @Override
   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      return new CipherInputStream(inputstream, this.spr_u201D_);
   }

   public sprxud(sprnxd sprnxd, sprije sprije, Cipher cipher) {
      this.spr_u2031_ = sprnxd;
      this.spr_u203C_ = sprije;
      this.spr_u201D_ = cipher;
   }
}
