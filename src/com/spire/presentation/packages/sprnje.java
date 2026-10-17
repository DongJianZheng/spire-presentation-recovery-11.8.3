package com.spire.presentation.packages;

import java.util.Enumeration;

public class sprnje extends sprkra {
   private byte[] spr_u201D_;
   private sprije spr_u2031_;

   public sprnje(sprije sprije, byte[] abyte) {
      this.spr_u201D_ = abyte;
      this.spr_u2031_ = sprije;
   }

   public static sprnje spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }

   public byte[] spr_u2525_/* $VF was: spr┥ */() {
      return this.spr_u201D_;
   }

   public sprije spr_u203B__u21AE_/* $VF was: spr※↮ */() {
      return this.spr_u2031_;
   }

   public static sprnje spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprnje) {
         return (sprnje)object;
      } else {
         return object != null ? new sprnje(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u201D_));
      return new sprpse(sprlre);
   }

   public sprnje(sprbne sprbne) {
      Enumeration enumeration;
      this.spr_u2031_ = sprije.spr_u2531__u201C_/* $VF was: spr┱“ */((enumeration = sprbne.spr_u2532__u222B_/* $VF was: spr┲∫ */()).nextElement());
      this.spr_u201D_ = sprxue.spr_u2531__u201C_/* $VF was: spr┱“ */(enumeration.nextElement()).spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }
}
