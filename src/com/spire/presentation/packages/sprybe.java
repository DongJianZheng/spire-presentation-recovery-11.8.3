package com.spire.presentation.packages;

public class sprybe extends sprkra {
   public sprxue spr_u2031_;

   public sprybe(byte[] abyte) {
      this.spr_u2031_ = new sprlqe(abyte);
   }

   public static sprybe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprybe) {
         return (sprybe)object;
      } else {
         return object != null ? new sprybe(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      }

      return new sprpse(sprlre);
   }

   public sprybe(sprbne sprbne) {
      if (sprbne.spr_u2339_/* $VF was: spr⌹ */() == 1) {
         this.spr_u2031_ = (sprxue)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0);
      } else {
         this.spr_u2031_ = null;
      }
   }

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return this.spr_u2031_ != null ? this.spr_u2031_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */() : null;
   }
}
