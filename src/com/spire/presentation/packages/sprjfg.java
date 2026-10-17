package com.spire.presentation.packages;

import java.io.OutputStream;
import javax.crypto.Mac;
import javax.crypto.SecretKey;

public class sprjfg implements sprsf {
   public final byte[] spr_u2026_;
   public final javax.crypto.Mac spr_u203C_;
   public final sprqng spr_u201D_;
   public final javax.crypto.SecretKey spr_u2031_;

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return new sprddm(sprqng.spr_u2476__u2327_/* $VF was: spr⑶⌧ */(this.spr_u201D_), new sprqrm(this.spr_u2026_, sprqng.spr_uFEFF__u2014__u2326_/* $VF was: spr﻿—⌦ */(this.spr_u201D_)));
   }

   @Override
   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u203C_.doFinal();
   }

   @Override
   public sprnfg spr_u2447_/* $VF was: spr⑇ */() {
      return new sprnfg(this.spr_u250C_/* $VF was: spr┌ */(), this.spr_u2031_.getEncoded());
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return new sprtck(this.spr_u203C_);
   }

   public sprjfg(sprqng sprqng, byte[] abyte, Mac mac, SecretKey secretkey) {
      this.spr_u201D_ = sprqng;
      this.spr_u2026_ = abyte;
      this.spr_u203C_ = mac;
      this.spr_u2031_ = secretkey;
   }
}
