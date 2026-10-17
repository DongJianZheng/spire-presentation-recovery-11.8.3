package com.spire.presentation.packages;

import java.util.Enumeration;

public class sprxle extends sprkra {
   private sprxue spr_u201D_;
   private sprtzd spr_u2031_;

   /** @deprecated */
   public sprxle(sprbne sprbne) {
      Enumeration enumeration;
      this.spr_u201D_ = (sprxue)(enumeration = sprbne.spr_u2532__u222B_/* $VF was: spr┲∫ */()).nextElement();
      this.spr_u2031_ = (sprtzd)enumeration.nextElement();
   }

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return this.spr_u201D_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   public sprtzd spr_u2153__u21C6_/* $VF was: spr⅓⇆ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   public static sprxle spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprxle) {
         return (sprxle)object;
      } else {
         return object != null ? new sprxle(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }

   public static sprxle spr_u2516__u201C_/* $VF was: spr┖“ */(spryte spryte, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2516__u201C_/* $VF was: spr┖“ */(spryte, (boolean)i));
   }
}
