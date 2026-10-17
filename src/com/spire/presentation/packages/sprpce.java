package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprpce extends sprkra {
   private sprgpe spr_u203C_;
   private spruhe spr_u201D_;
   private sprooe spr_u2031_;

   public static com.spire.presentation.packages.sprpce spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprpce);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprpce)(null);
         } else {
            com.spire.presentation.packages.sprpce recoveredValue3 = new com.spire.presentation.packages.sprpce((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprpce)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprpce recoveredValue4 = (com.spire.presentation.packages.sprpce)(arg0);
         return (com.spire.presentation.packages.sprpce)(recoveredValue4);
      }
   }

   

   public sprgpe spr_u2526__u21C7_/* $VF was: spr┦⇇ */() {
      return this.spr_u203C_;
   }

   public spruhe spr_u2515__u21C7_/* $VF was: spr┕⇇ */() {
      return this.spr_u201D_;
   }

   public BigInteger spr_u232C__u21C6_/* $VF was: spr⌬⇆ */() {
      return null == this.spr_u2031_ ? null : this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_.spr_u201C_/* $VF was: spr“ */());
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_);
      if (null != this.spr_u2031_) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      }

      return new sprpse(sprlre);
   }


   public sprpce(com.spire.presentation.packages.spruhe arg0, com.spire.presentation.packages.sprgpe arg1, java.math.BigInteger arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      if (((java.lang.Object)(null)) == ((java.lang.Object)(arg2))) {
         return;
      } else {
         com.spire.presentation.packages.sprooe recoveredValue1 = new com.spire.presentation.packages.sprooe((java.math.BigInteger)(arg2));
         this.spr_u2031_ = recoveredValue1;
         return;
      }
   }

   private sprpce(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue0 < 2) {
         java.lang.IllegalArgumentException recoveredValue2 = new java.lang.IllegalArgumentException();
         throw recoveredValue2;
      } else {
         int recoveredValue3 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (recoveredValue3 <= 3) {
            com.spire.presentation.packages.spra recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.spruhe recoveredValue5 = com.spire.presentation.packages.spruhe.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
            this.spr_u201D_ = recoveredValue5;
            com.spire.presentation.packages.spra recoveredValue6 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprgpe recoveredValue7 = com.spire.presentation.packages.sprgpe.spr_u2531__u201C_((java.lang.Object)(recoveredValue6));
            this.spr_u203C_ = recoveredValue7;
            int recoveredValue8 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
            if (recoveredValue8 <= 2) {
               return;
            } else {
               com.spire.presentation.packages.spra recoveredValue9 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(2));
               com.spire.presentation.packages.sprooe recoveredValue10 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
               this.spr_u2031_ = recoveredValue10;
               return;
            }
         } else {
            java.lang.IllegalArgumentException recoveredValue12 = new java.lang.IllegalArgumentException();
            throw recoveredValue12;
         }
      }
   }

   public sprpce(com.spire.presentation.packages.spruhe arg0, com.spire.presentation.packages.sprgpe arg1) {
      this((com.spire.presentation.packages.spruhe)(arg0), (com.spire.presentation.packages.sprgpe)(arg1), (java.math.BigInteger)(null));
      return;
   }
}
