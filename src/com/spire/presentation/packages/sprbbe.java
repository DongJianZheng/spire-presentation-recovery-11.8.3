package com.spire.presentation.packages;

public class sprbbe extends sprkra {
   private sprxue spr_u201D_;
   private sprije spr_u2031_;

   public byte[] spr_u06E9__u21C6_/* $VF was: spr۩⇆ */() {
      return this.spr_u201D_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      return new sprpse(sprlre);
   }

   public sprije spr_u2594__u21C7_/* $VF was: spr▔⇇ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprbbe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprbbe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprbbe)(null);
         } else {
            com.spire.presentation.packages.sprbbe recoveredValue3 = new com.spire.presentation.packages.sprbbe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprbbe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprbbe recoveredValue4 = (com.spire.presentation.packages.sprbbe)(arg0);
         return (com.spire.presentation.packages.sprbbe)(recoveredValue4);
      }
   }


   private sprbbe(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprije recoveredValue3 = com.spire.presentation.packages.sprije.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2031_ = recoveredValue3;
      java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprxue recoveredValue5 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      this.spr_u201D_ = recoveredValue5;
      return;
   }

   public sprbbe(com.spire.presentation.packages.sprije arg0, byte[] arg1) {
      super();
      this.spr_u2031_ = arg0;
      com.spire.presentation.packages.sprlqe recoveredValue1 = new com.spire.presentation.packages.sprlqe((byte[])(arg1));
      this.spr_u201D_ = recoveredValue1;
      return;
   }
}
