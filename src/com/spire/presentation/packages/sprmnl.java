package com.spire.presentation.packages;

import java.io.OutputStream;

public class sprmnl implements sprjj {
   private final sprjj spr_u201D_;
   private final int spr_u2031_;

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u201D_.spr_u250C_/* $VF was: spr┌ */();
   }

   @Override
   public byte[] spr_u2525_/* $VF was: spr┥ */() {
      byte[] abyte1 = new byte[this.spr_u2031_];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u201D_.spr_u2525_/* $VF was: spr┥ */(), 0, abyte, 0, abyte.length);
      return abyte;
   }

   public sprmnl(sprjj sprjj) {
      this(sprjj, 28);
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u201D_.spr_u233C_/* $VF was: spr⌼ */();
   }

   public sprmnl(sprjj sprjj, int i) {
      this.spr_u201D_ = sprjj;
      this.spr_u2031_ = i;
   }
}
