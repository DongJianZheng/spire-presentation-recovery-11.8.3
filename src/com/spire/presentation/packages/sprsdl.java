package com.spire.presentation.packages;

import java.io.FilterInputStream;
import java.io.InputStream;
import java.util.zip.InflaterInputStream;

public class sprsdl implements sprsu {
   public final sprskl spr_u201D_;
   public final sprddm spr_u2031_;

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u2031_;
   }

   @Override
   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      FilterInputStream filterinputstream = new InflaterInputStream(inputstream);
      if (sprskl.spr_u2580__u246B_/* $VF was: spr▀⑫ */(this.spr_u201D_) >= 0L) {
         filterinputstream = new sprvcl(filterinputstream, sprskl.spr_u2580__u246B_/* $VF was: spr▀⑫ */(this.spr_u201D_));
      }

      return filterinputstream;
   }

   public sprsdl(sprskl sprskl, sprddm sprddm) {
      this.spr_u201D_ = sprskl;
      this.spr_u2031_ = sprddm;
   }
}
