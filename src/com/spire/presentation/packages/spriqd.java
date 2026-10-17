package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.Key;
import javax.crypto.Mac;

public class spriqd implements sprha {
   public final sprxod spr_u2026_;
   public final java.security.Key spr_u203C_;
   public final sprije spr_u201D_;
   public final javax.crypto.Mac spr_u2031_;

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return new sprdbd(this.spr_u2031_);
   }

   public spriqd(sprxod sprxod, sprije sprije, Key key, Mac mac) {
      this.spr_u2026_ = sprxod;
      this.spr_u201D_ = sprije;
      this.spr_u203C_ = key;
      this.spr_u2031_ = mac;
   }

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u201D_;
   }

   @Override
   public spreya spr_u2447_/* $VF was: spr⑇ */() {
      return new sprgib(this.spr_u201D_, this.spr_u203C_);
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2031_.doFinal();
   }
}
