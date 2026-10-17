package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.Key;
import javax.crypto.Mac;

public class sprstd implements sprha {
   public final java.security.Key spr_u2026_;
   public final sprije spr_u203C_;
   public final sprapd spr_u201D_;
   public final javax.crypto.Mac spr_u2031_;

   @Override
   public spreya spr_u2447_/* $VF was: spr⑇ */() {
      return new sprgib(this.spr_u203C_, this.spr_u2026_);
   }

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u203C_;
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return new sprdbd(this.spr_u2031_);
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2031_.doFinal();
   }

   public sprstd(sprapd sprapd, sprije sprije, Key key, Mac mac) {
      this.spr_u201D_ = sprapd;
      this.spr_u203C_ = sprije;
      this.spr_u2026_ = key;
      this.spr_u2031_ = mac;
   }
}
