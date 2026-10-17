package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.security.MessageDigest;

public class spriyl implements sprjj {
   private MessageDigest spr_u201D_;
   private ByteArrayOutputStream spr_u2031_ = new ByteArrayOutputStream();

   @Override
   public byte[] spr_u2525_/* $VF was: spr┥ */() {
      byte[] abyte = this.spr_u201D_.digest(this.spr_u2031_.toByteArray());
      this.spr_u2031_.reset();
      return abyte;
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u2031_;
   }

   public spriyl(MessageDigest messagedigest) {
      this.spr_u201D_ = messagedigest;
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return new sprddm(sprgt.spr_u2020_);
   }
}
