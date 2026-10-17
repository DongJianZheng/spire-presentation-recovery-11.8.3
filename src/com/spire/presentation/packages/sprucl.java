package com.spire.presentation.packages;

import java.io.InputStream;
import javax.crypto.Cipher;

public class sprucl implements sprfj {
   public final javax.crypto.Cipher spr_u203C_;
   public final sprpkl spr_u201D_;
   public final sprddm spr_u2031_;

   @Override
   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      return new sprsvj(inputstream, this.spr_u203C_);
   }

   public sprucl(sprpkl sprpkl, sprddm sprddm, Cipher cipher) {
      this.spr_u201D_ = sprpkl;
      this.spr_u2031_ = sprddm;
      this.spr_u203C_ = cipher;
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u2031_;
   }
}
