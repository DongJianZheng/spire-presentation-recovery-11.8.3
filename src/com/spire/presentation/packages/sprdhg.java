package com.spire.presentation.packages;

import java.io.OutputStream;

public class sprdhg implements sprge {
   private sprljg spr_u201D_;
   private sprddm spr_u2031_;

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) {
      return this.spr_u201D_.spr_u2519_/* $VF was: spr┙ */(abyte);
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      if (this.spr_u201D_ == null) {
         throw new IllegalStateException(sprhhf.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\u007f3s's$hat.nas/s5s v(i$~"));
      } else {
         return this.spr_u201D_;
      }
   }

   public sprdhg(sprddm sprddm, sprljg sprljg) {
      this.spr_u2031_ = sprddm;
      this.spr_u201D_ = sprljg;
   }
}
