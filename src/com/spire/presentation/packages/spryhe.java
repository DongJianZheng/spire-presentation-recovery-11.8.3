package com.spire.presentation.packages;

public class spryhe extends sprkra {
   private sprrpe spr_u201D_;
   private sprrpe spr_u2031_;

   public sprrpe spr_u00A9_/* $VF was: spr© */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.spryhe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spryhe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spryhe)(null);
         } else {
            com.spire.presentation.packages.spryhe recoveredValue3 = new com.spire.presentation.packages.spryhe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spryhe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spryhe recoveredValue4 = (com.spire.presentation.packages.spryhe)(arg0);
         return (com.spire.presentation.packages.spryhe)(recoveredValue4);
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 0, this.spr_u201D_));
      }

      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(false, 1, this.spr_u2031_));
      }

      return new sprpse(sprlre);
   }

   public sprrpe spr_u2020_/* $VF was: spr† */() {
      return this.spr_u201D_;
   }


   private spryhe(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.spryte recoveredValue5 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue4));
            com.spire.presentation.packages.spryte recoveredValue6 = recoveredValue5;
            int recoveredValue7 = ((com.spire.presentation.packages.spryte)(recoveredValue5)).spr_u2502__uFEFF__u2014_();
            if (recoveredValue7 != 0) {
               int recoveredValue8 = ((com.spire.presentation.packages.spryte)(recoveredValue6)).spr_u2502__uFEFF__u2014_();
               if (recoveredValue8 != 1) {
                  continue looprecoveredValue2;
               } else {
                  com.spire.presentation.packages.sprrpe recoveredValue9 = com.spire.presentation.packages.sprrpe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue6), (boolean)(((0 & 1) != 0)));
                  this.spr_u2031_ = recoveredValue9;
                  continue looprecoveredValue2;
               }
            } else {
               com.spire.presentation.packages.sprrpe recoveredValue10 = com.spire.presentation.packages.sprrpe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue6), (boolean)(((0 & 1) != 0)));
               this.spr_u201D_ = recoveredValue10;
               continue looprecoveredValue2;
            }
         }
      }
   }
}
