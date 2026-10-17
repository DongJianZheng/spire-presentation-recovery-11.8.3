package com.spire.presentation.packages;

public class sprsbb extends sprkra {
   private byte[] spr_u201D_;
   private sprooe spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u201D_));
      return new sprpse(sprlre);
   }

   

   public byte[] spr_u2157_/* $VF was: spr⅗ */() {
      return sprzra.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   public static com.spire.presentation.packages.sprsbb spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprsbb);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprsbb)(null);
         } else {
            com.spire.presentation.packages.sprsbb recoveredValue3 = new com.spire.presentation.packages.sprsbb((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprsbb)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprsbb recoveredValue4 = (com.spire.presentation.packages.sprsbb)(arg0);
         return (com.spire.presentation.packages.sprsbb)(recoveredValue4);
      }
   }


   private sprsbb(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprwsga.spr_u2156__u201C_((java.lang.String)(("-&$*~ 8o-*/oco"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.spra recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprooe recoveredValue12 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
      this.spr_u2031_ = recoveredValue12;
      com.spire.presentation.packages.spra recoveredValue13 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprxue recoveredValue14 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      byte[] recoveredValue15 = ((com.spire.presentation.packages.sprxue)(recoveredValue14)).spr_u222D__u21C6_();
      this.spr_u201D_ = recoveredValue15;
      return;
   }

   public sprsbb(byte[] arg0) {
      super();
      com.spire.presentation.packages.sprooe recoveredValue1 = new com.spire.presentation.packages.sprooe((long)(0L));
      this.spr_u2031_ = recoveredValue1;
      this.spr_u201D_ = arg0;
      return;
   }
}
