package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprtje extends sprkra {
   private BigInteger spr_u201D_;
   private BigInteger spr_u2031_;

   public static sprtje spr_u2521__u201C_/* $VF was: spr┡“ */(sprszd sprszd) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszd.spr_u2585__u21AE_/* $VF was: spr▅↮ */(sprtie.spr_u2022_));
   }

   public BigInteger spr_u2590__u21AE_/* $VF was: spr▐↮ */() {
      return this.spr_u201D_;
   }

   public static com.spire.presentation.packages.sprtje spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprtje);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprtje)(null);
         } else {
            com.spire.presentation.packages.sprtje recoveredValue3 = new com.spire.presentation.packages.sprtje((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprtje)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprtje recoveredValue4 = (com.spire.presentation.packages.sprtje)(arg0);
         return (com.spire.presentation.packages.sprtje)(recoveredValue4);
      }
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(0, new sprooe(this.spr_u2031_)));
      }

      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprhse(1, new sprooe(this.spr_u201D_)));
      }

      return new sprpse(sprlre);
   }

   public BigInteger spr_u2592__u21AE_/* $VF was: spr▒↮ */() {
      return this.spr_u2031_;
   }


   private sprtje(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (recoveredValue2 == recoveredValue4) {
            return;
         } else {
            com.spire.presentation.packages.spra recoveredValue5 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue1));
            com.spire.presentation.packages.spryte recoveredValue6 = com.spire.presentation.packages.spryte.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
            com.spire.presentation.packages.spryte recoveredValue7 = recoveredValue6;
            int recoveredValue8 = ((com.spire.presentation.packages.spryte)(recoveredValue6)).spr_u2502__uFEFF__u2014_();
            if (recoveredValue8 != 0) {
               int recoveredValue9 = ((com.spire.presentation.packages.spryte)(recoveredValue7)).spr_u2502__uFEFF__u2014_();
               if (recoveredValue9 != 1) {
                  java.lang.IllegalArgumentException recoveredValue13 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprehaa.spr_u2156__u201C_((java.lang.String)(("\u0001H?H;Q:\u0006 G3\u00061H7I!H C&C0\b"))))));
                  throw recoveredValue13;
               } else {
                  com.spire.presentation.packages.sprooe recoveredValue14 = com.spire.presentation.packages.sprooe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue7), (boolean)(((0 & 1) != 0)));
                  java.math.BigInteger recoveredValue15 = ((com.spire.presentation.packages.sprooe)(recoveredValue14)).spr_u2540_();
                  this.spr_u201D_ = recoveredValue15;
                  int recoveredValue16 = recoveredValue1 + (1);
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(recoveredValue16);
                  recoveredValue1 = recoveredValue17;
                  recoveredValue2 = recoveredValue18;
                  continue looprecoveredValue3;
               }
            } else {
               com.spire.presentation.packages.sprooe recoveredValue19 = com.spire.presentation.packages.sprooe.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue7), (boolean)(((0 & 1) != 0)));
               java.math.BigInteger recoveredValue20 = ((com.spire.presentation.packages.sprooe)(recoveredValue19)).spr_u2540_();
               this.spr_u2031_ = recoveredValue20;
               int recoveredValue21 = recoveredValue1 + (1);
               int recoveredValue22 = (int)(recoveredValue21);
               int recoveredValue23 = (int)(recoveredValue21);
               recoveredValue1 = recoveredValue22;
               recoveredValue2 = recoveredValue23;
               continue looprecoveredValue3;
            }
         }
      }
   }

   public sprtje(java.math.BigInteger arg0, java.math.BigInteger arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
