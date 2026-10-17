package com.spire.presentation.packages;

import java.io.OutputStream;
import java.security.Key;
import javax.crypto.Mac;

public class sprwgl implements sprsf {
   public final java.security.Key spr_u2026_;
   public final sprdil spr_u203C_;
   public final sprddm spr_u201D_;
   public final javax.crypto.Mac spr_u2031_;

   @Override
   public sprnfg spr_u2447_/* $VF was: spr⑇ */() {
      return new spreqg(this.spr_u201D_, this.spr_u2026_);
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u201D_;
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2031_.doFinal();
   }

   public sprwgl(sprdil sprdil, sprddm sprddm, Key key, Mac mac) {
      this.spr_u203C_ = sprdil;
      this.spr_u201D_ = sprddm;
      this.spr_u2026_ = key;
      this.spr_u2031_ = mac;
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return new sprtck(this.spr_u2031_);
   }
}
