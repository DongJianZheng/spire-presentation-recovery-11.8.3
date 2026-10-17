package com.spire.presentation.packages;

public class sprkke extends sprkra {
   public sprooe spr_u201D_;
   public sprxue spr_u2031_;

   public int spr_u2538__u21C6_/* $VF was: spr┸⇆ */() {
      return this.spr_u201D_.spr_u2540_/* $VF was: spr╀ */().intValue();
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   public static com.spire.presentation.packages.sprkke spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprkke);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprkke)(null);
         } else {
            com.spire.presentation.packages.sprkke recoveredValue3 = new com.spire.presentation.packages.sprkke((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprkke)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprkke recoveredValue4 = (com.spire.presentation.packages.sprkke)(arg0);
         return (com.spire.presentation.packages.sprkke)(recoveredValue4);
      }
   }

   

   public sprxue spr_u222B__u21C6_/* $VF was: spr∫⇆ */() {
      return this.spr_u2031_;
   }


   private sprkke(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprooe recoveredValue3 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u201D_ = recoveredValue3;
      java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprxue recoveredValue5 = com.spire.presentation.packages.sprxue.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      this.spr_u2031_ = recoveredValue5;
      return;
   }

   public sprkke(int arg0, com.spire.presentation.packages.sprxue arg1) {
      super();
      com.spire.presentation.packages.sprooe recoveredValue2 = new com.spire.presentation.packages.sprooe((long)(((long)(arg0))));
      this.spr_u201D_ = recoveredValue2;
      this.spr_u2031_ = arg1;
      return;
   }
}
