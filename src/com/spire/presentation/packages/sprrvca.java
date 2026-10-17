package com.spire.presentation.packages;

public class sprrvca extends sprkra {
   private byte[] spr_u2031_;

   public static sprrvca spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprxue.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public static sprrvca spr_u2521__u201C_/* $VF was: spr┡“ */(sprszd sprszd) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszd.spr_u2585__u21AE_/* $VF was: spr▅↮ */(sprtie.spr_u00AE_));
   }

   public byte[] spr_u2589__u201C_/* $VF was: spr▉“ */() {
      return this.spr_u2031_;
   }

   public sprrvca(sprxue sprxue) {
      this.spr_u2031_ = sprxue.spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   public sprrvca(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return new sprlqe(this.spr_u2031_);
   }

   public static sprrvca spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprrvca) {
         return (sprrvca)object;
      } else {
         return object != null ? new sprrvca(sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }
}
