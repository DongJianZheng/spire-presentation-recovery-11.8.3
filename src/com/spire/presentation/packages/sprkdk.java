package com.spire.presentation.packages;

import javax.crypto.SecretKey;

public final class sprkdk implements SecretKey {
   private final byte[] spr_u201D_;
   private final SecretKey spr_u2031_;

   @Override
   public boolean equals(Object object) {
      return this.spr_u2031_.equals(object);
   }

   @Override
   public String getAlgorithm() {
      return this.spr_u2031_.getAlgorithm();
   }

   public sprkdk(SecretKey secretkey, byte[] abyte) {
      this.spr_u2031_ = secretkey;
      this.spr_u201D_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   @Override
   public byte[] getEncoded() {
      return this.spr_u2031_.getEncoded();
   }

   @Override
   public String getFormat() {
      return this.spr_u2031_.getFormat();
   }

   public byte[] spr_u2525__u2013_/* $VF was: spr┥– */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }
}
