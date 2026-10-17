package com.spire.presentation.packages;

public class spreme extends sprkra {
   private sprsve spr_u203C_;
   private sprije spr_u201D_;
   private sprmra spr_u2031_;

   public sprije spr_u2520__u222B_/* $VF was: spr┠∫ */() {
      return this.spr_u201D_;
   }

   

   public sprsve spr_u2500__u21C6_/* $VF was: spr─⇆ */() {
      return this.spr_u203C_;
   }

   

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre = new sprlre();
      this.spr_u253C__u222B_/* $VF was: spr┼∫ */(sprlre, 0, this.spr_u201D_);
      this.spr_u253C__u222B_/* $VF was: spr┼∫ */(sprlre, 1, this.spr_u203C_);
      sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      return new sprpse(sprlre);
   }

   public static com.spire.presentation.packages.spreme spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spreme);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spreme)(null);
         } else {
            com.spire.presentation.packages.spreme recoveredValue3 = new com.spire.presentation.packages.spreme((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spreme)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spreme recoveredValue4 = (com.spire.presentation.packages.spreme)(arg0);
         return (com.spire.presentation.packages.spreme)(recoveredValue4);
      }
   }

   public sprmra spr_u2595__u21C6_/* $VF was: spr▕⇆ */() {
      return this.spr_u2031_;
   }

   private void spr_u253C__u222B_(sprlre arg0, int arg1, spra arg2) {
      if (arg2 != null) {
         arg0.spr_u2557__u222B_(new sprhse(true, arg1, arg2));
      }

   }


   public spreme(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprsve arg1, byte[] arg2) {
      com.spire.presentation.packages.sprmra recoveredValue1 = new com.spire.presentation.packages.sprmra((byte[])(arg2));
      this((com.spire.presentation.packages.sprije)(arg0), (com.spire.presentation.packages.sprsve)(arg1), (com.spire.presentation.packages.sprmra)(recoveredValue1));
      return;
   }

   public spreme(com.spire.presentation.packages.sprije arg0, com.spire.presentation.packages.sprsve arg1, com.spire.presentation.packages.sprmra arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }

   private spreme(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      int recoveredValue1 = (recoveredValue0 - 1);
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.spra recoveredValue3 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue1));
      com.spire.presentation.packages.sprmra recoveredValue4 = com.spire.presentation.packages.sprmra.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
      this.spr_u2031_ = recoveredValue4;
      int recoveredValue5 = recoveredValue2 + (-1);
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(recoveredValue5);
      looprecoveredValue9: while (true) {
         if (recoveredValue8 < 0) {
            return;
         } else {
            com.spire.presentation.packages.spra recoveredValue10 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue7));
            com.spire.presentation.packages.spryte recoveredValue11 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue10));
            com.spire.presentation.packages.spryte recoveredValue12 = recoveredValue11;
            int recoveredValue13 = ((com.spire.presentation.packages.spryte)(recoveredValue11)).spr_u2502__uFEFF__u2014_();
            if (recoveredValue13 != 0) {
               com.spire.presentation.packages.sprsve recoveredValue14 = com.spire.presentation.packages.sprsve.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue12), (boolean)(((1 & 1) != 0)));
               this.spr_u203C_ = recoveredValue14;
               int recoveredValue15 = recoveredValue7 + (-1);
               int recoveredValue16 = (int)(recoveredValue15);
               int recoveredValue17 = (int)(recoveredValue15);
               recoveredValue7 = recoveredValue16;
               recoveredValue8 = recoveredValue17;
               continue looprecoveredValue9;
            } else {
               com.spire.presentation.packages.sprije recoveredValue18 = com.spire.presentation.packages.sprije.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue12), (boolean)(((1 & 1) != 0)));
               this.spr_u201D_ = recoveredValue18;
               int recoveredValue19 = recoveredValue7 + (-1);
               int recoveredValue20 = (int)(recoveredValue19);
               int recoveredValue21 = (int)(recoveredValue19);
               recoveredValue7 = recoveredValue20;
               recoveredValue8 = recoveredValue21;
               continue looprecoveredValue9;
            }
         }
      }
   }
}
