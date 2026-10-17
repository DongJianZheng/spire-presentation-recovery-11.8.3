package com.spire.presentation.packages;

public class sprnfg {
   private Object spr_u201D_;
   private sprddm spr_u2031_;

   public sprnfg(sprddm sprddm, Object object) {
      this.spr_u2031_ = sprddm;
      this.spr_u201D_ = object;
   }

   /** @deprecated */
   public sprnfg(Object object) {
      this.spr_u2031_ = null;
      this.spr_u201D_ = object;
   }

   public sprnfg(sprddm sprddm, byte[] abyte) {
      this.spr_u2031_ = sprddm;
      this.spr_u201D_ = abyte;
   }

   public Object spr_u2046__u203B_/* $VF was: spr⁆※ */() {
      return this.spr_u201D_;
   }

   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u2031_;
   }
}
