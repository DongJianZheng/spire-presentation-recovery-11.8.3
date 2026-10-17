package com.spire.presentation.packages;

public class sprske extends sprkra {
   private spruce spr_u201D_;
   private sprpee spr_u2031_;

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      }

      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      }

      return new sprpse(sprlre);
   }

   

   public static com.spire.presentation.packages.sprske spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprske);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprske)(null);
         } else {
            com.spire.presentation.packages.sprske recoveredValue3 = new com.spire.presentation.packages.sprske((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprske)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprske recoveredValue4 = (com.spire.presentation.packages.sprske)(arg0);
         return (com.spire.presentation.packages.sprske)(recoveredValue4);
      }
   }

   public spruce spr_u3027__u21A0_/* $VF was: spr〧↠ */() {
      return this.spr_u201D_;
   }

   public sprpee spr_u2159__u21A0_/* $VF was: spr⅙↠ */() {
      return this.spr_u2031_;
   }


   private sprske(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.spra recoveredValue5 = (com.spire.presentation.packages.spra)((java.lang.Object)(recoveredValue4));
            com.spire.presentation.packages.spra recoveredValue6 = recoveredValue5;
            boolean recoveredValue7 = ((java.lang.Object)(recoveredValue5) instanceof com.spire.presentation.packages.sprpee);
            if ((recoveredValue7 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprpee recoveredValue8 = com.spire.presentation.packages.sprpee.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
               this.spr_u2031_ = recoveredValue8;
               continue looprecoveredValue2;
            } else {
               boolean recoveredValue9 = ((java.lang.Object)(recoveredValue6) instanceof com.spire.presentation.packages.sprx);
               if ((recoveredValue9 ? 1 : 0) == 0) {
                  boolean recoveredValue10 = ((java.lang.Object)(recoveredValue6) instanceof com.spire.presentation.packages.spruce);
                  if ((recoveredValue10 ? 1 : 0) != 0) {
                     com.spire.presentation.packages.spruce recoveredValue11 = com.spire.presentation.packages.spruce.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
                     this.spr_u201D_ = recoveredValue11;
                     continue looprecoveredValue2;
                  } else {
                     boolean recoveredValue12 = ((java.lang.Object)(recoveredValue6) instanceof com.spire.presentation.packages.sprbne);
                     if ((recoveredValue12 ? 1 : 0) == 0) {
                        java.lang.IllegalArgumentException recoveredValue23 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprkhfa.spr_u2156__u201C_((java.lang.String)(("<Z\u0003U\u0019]\u0011\u0014\u0010X\u0010Y\u0010Z\u0001\u0014\u001cZU\u0013&d G\u0010F;[\u0001]\u0016QR\u000eU"))))))))).append((java.lang.String)((((java.lang.Class)((((java.lang.Object)(recoveredValue6)).getClass()))).getName())))))).toString())));
                        throw recoveredValue23;
                     } else {
                        com.spire.presentation.packages.spruce recoveredValue24 = com.spire.presentation.packages.spruce.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
                        this.spr_u201D_ = recoveredValue24;
                        continue looprecoveredValue2;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprpee recoveredValue25 = com.spire.presentation.packages.sprpee.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
                  this.spr_u2031_ = recoveredValue25;
                  continue looprecoveredValue2;
               }
            }
         }
      }
   }

   public sprske(com.spire.presentation.packages.spruce arg0, com.spire.presentation.packages.sprpee arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
