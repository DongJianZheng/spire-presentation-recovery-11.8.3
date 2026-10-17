package com.spire.presentation.packages;

import java.io.OutputStream;
import javax.crypto.Mac;
import javax.crypto.SecretKey;

public class sprcpg implements sprsf {
   public final sprqrm spr_u2020_;
   public final sprykg spr_u2026_;
   public final javax.crypto.Mac spr_u203C_;
   public final sprlem spr_u201D_;
   public final javax.crypto.SecretKey spr_u2031_;

   @Override
   public sprnfg spr_u2447_/* $VF was: spr⑇ */() {
      return new sprnfg(this.spr_u250C_/* $VF was: spr┌ */(), this.spr_u2031_.getEncoded());
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return new sprtck(this.spr_u203C_);
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u203C_.doFinal();
   }

   public sprcpg(sprykg sprykg, sprlem sprlem, sprqrm sprqrm, Mac mac, SecretKey secretkey) {
      this.spr_u2026_ = sprykg;
      this.spr_u201D_ = sprlem;
      this.spr_u2020_ = sprqrm;
      this.spr_u203C_ = mac;
      this.spr_u2031_ = secretkey;
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return new sprddm(this.spr_u201D_, this.spr_u2020_);
   }
}
