package com.spire.presentation.packages;

public class sprdae extends sprkra {
   public sprnte spr_u201D_;
   public sprkme spr_u2031_;

   public static com.spire.presentation.packages.sprdae spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprdae);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprdae)(null);
         } else {
            com.spire.presentation.packages.sprdae recoveredValue3 = new com.spire.presentation.packages.sprdae((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprdae)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprdae recoveredValue4 = (com.spire.presentation.packages.sprdae)(arg0);
         return (com.spire.presentation.packages.sprdae)(recoveredValue4);
      }
   }

   public sprnte spr_u250A__u2021_/* $VF was: spr┊‡ */() {
      return this.spr_u201D_;
   }

   public sprkme spr_u2591__u201D_/* $VF was: spr░” */() {
      return this.spr_u2031_;
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      }

      return new sprpse(sprlre);
   }


   private sprdae(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprkme recoveredValue3 = com.spire.presentation.packages.sprkme.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2031_ = recoveredValue3;
      boolean recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
      if ((recoveredValue4 ? 1 : 0) == 0) {
         return;
      } else {
         java.lang.Object recoveredValue5 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
         com.spire.presentation.packages.sprnte recoveredValue6 = com.spire.presentation.packages.sprnte.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u201D_ = recoveredValue6;
         return;
      }
   }

   public sprdae(com.spire.presentation.packages.sprkme arg0, com.spire.presentation.packages.sprnte arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
