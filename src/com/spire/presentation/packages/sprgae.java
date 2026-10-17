package com.spire.presentation.packages;

public class sprgae extends sprkra {
   private sprije spr_u201D_;
   private byte[] spr_u2031_;

   public static com.spire.presentation.packages.sprgae spr_u2531__u201C_(java.lang.Object arg0) {
      if (arg0 == null) {
         com.spire.presentation.packages.sprgae recoveredValue0 = (com.spire.presentation.packages.sprgae)((java.lang.Object)(arg0));
         return (com.spire.presentation.packages.sprgae)(recoveredValue0);
      } else {
         boolean recoveredValue1 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprgae);
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprgae recoveredValue2 = (com.spire.presentation.packages.sprgae)((java.lang.Object)(arg0));
            return (com.spire.presentation.packages.sprgae)(recoveredValue2);
         }
         boolean recoveredValue3 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.packages.sprbne);
         if (!((recoveredValue3 ? 1 : 0) == 0)) {
            com.spire.presentation.packages.sprgae recoveredValue6 = new com.spire.presentation.packages.sprgae((com.spire.presentation.packages.sprbne)(((com.spire.presentation.packages.sprbne)((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprgae)(recoveredValue6);
         }
         java.lang.IllegalArgumentException recoveredValue17 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spryxaa.spr_u2156__u201C_((java.lang.String)(("T)Q Z$QeR'W ^1\u001d,SeZ I\fS6I$S&X\u007f\u001d"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(arg0)).getClass()))).getName())))))).toString())));
         throw recoveredValue17;
      }
   }

   public sprije spr_u2541__u2013_/* $VF was: spr╁– */() {
      return this.spr_u201D_;
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprlqe(this.spr_u2031_));
      return new sprpse(sprlre);
   }

   public byte[] spr_u246B__u21C6_/* $VF was: spr⑫⇆ */() {
      return this.spr_u2031_;
   }


   public sprgae(com.spire.presentation.packages.sprije arg0, byte[] arg1) {
      super();
      this.spr_u201D_ = arg0;
      int recoveredValue0 = arg1.length;
      byte[] recoveredValue1 = new byte[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprgae)(this)).spr_u2031_;
      int recoveredValue3 = arg1.length;
      java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue2), (int)(0), (int)(recoveredValue3));
      return;
   }

   private sprgae(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprmdf.spr_u2156__u201C_((java.lang.String)(("\fI*\b=M?]+F-Mn['R+\u0012n"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.spra recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprije recoveredValue12 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
      this.spr_u201D_ = recoveredValue12;
      com.spire.presentation.packages.spra recoveredValue13 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprxue recoveredValue14 = com.spire.presentation.packages.sprlqe.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      byte[] recoveredValue15 = ((com.spire.presentation.packages.sprxue)(recoveredValue14)).spr_u222D__u21C6_();
      this.spr_u2031_ = recoveredValue15;
      return;
   }
}
