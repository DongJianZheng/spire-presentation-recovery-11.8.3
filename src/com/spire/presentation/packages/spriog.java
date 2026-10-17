package com.spire.presentation.packages;

import java.io.InputStream;
import javax.crypto.Cipher;

public class spriog implements sprfj {
   public final sprddm spr_u203C_;
   public final javax.crypto.Cipher spr_u201D_;
   public final sprjng spr_u2031_;

   public spriog(sprjng sprjng, sprddm sprddm, Cipher cipher) {
      this.spr_u2031_ = sprjng;
      this.spr_u203C_ = sprddm;
      this.spr_u201D_ = cipher;
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u203C_;
   }

   @Override
   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      return new sprsvj(inputstream, this.spr_u201D_);
   }
}
