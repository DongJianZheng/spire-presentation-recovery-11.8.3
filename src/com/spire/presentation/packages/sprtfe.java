package com.spire.presentation.packages;

public class sprtfe extends sprkra {
   public sprxue spr_u201D_;
   public sprooe spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   public sprtfe(sprbne sprbne) {
      this.spr_u201D_ = (sprxue)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(0);
      this.spr_u2031_ = (sprooe)sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(1);
   }

   public sprtfe(byte[] abyte, int i) {
      this.spr_u201D_ = new sprlqe(abyte);
      this.spr_u2031_ = new sprooe(i);
   }

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return this.spr_u201D_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   public int spr_u2513__u21C7_/* $VF was: spr┓⇇ */() {
      return this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */().intValue();
   }

   public static sprtfe spr_u2531__u201C_/* $VF was: spr┱“ */(Object object) {
      if (object instanceof sprtfe) {
         return (sprtfe)object;
      } else {
         return object != null ? new sprtfe(sprbne.spr_u2531__u201C_/* $VF was: spr┱“ */(object)) : null;
      }
   }
}
