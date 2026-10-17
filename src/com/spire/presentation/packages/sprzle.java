package com.spire.presentation.packages;

public class sprzle extends sprkra {
   private sprdne spr_u2026_;
   private sprbne spr_u203C_;
   private sprlue spr_u201D_;
   private sprmra spr_u2031_;

   

   public sprmra spr_u251E__u222B_/* $VF was: spr┞∫ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrex;
      sprlre sprlrex__local32_14 = sprlrex = new sprlre();
      sprlrex__local32_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2026_);
      sprlrex__local32_14.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      this.spr_u253C__u222B_/* $VF was: spr┼∫ */(sprlrex__local32_14, 0, this.spr_u2031_);
      this.spr_u253C__u222B_/* $VF was: spr┼∫ */(sprlrex__local32_14, 1, this.spr_u203C_);
      return new sprpse(sprlrex__local32_14);
   }

   public sprdne spr_u2530__u2122_/* $VF was: spr┰™ */() {
      return this.spr_u2026_;
   }

   public sprlue spr_u224B__uFE3B_/* $VF was: spr≋︻ */() {
      return this.spr_u201D_;
   }

   public sprtne[] spr_u2587__u21C6_/* $VF was: spr▇⇆ */() {
      if (this.spr_u203C_ == null) {
         return null;
      }

      sprtne[] asprtne1 = new sprtne[this.spr_u203C_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprtne[] asprtne = asprtne1;

      int i;
      for (int j = i = 0; j < asprtne.length; j = i) {
         int k = i;
         sprtne sprtne = com.spire.presentation.packages.sprtne.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u203C_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprtne[k] = sprtne;
      }

      return asprtne;
   }

   

   

   public static com.spire.presentation.packages.sprzle spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprzle);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprzle)(null);
         } else {
            com.spire.presentation.packages.sprzle recoveredValue3 = new com.spire.presentation.packages.sprzle((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprzle)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprzle recoveredValue4 = (com.spire.presentation.packages.sprzle)(arg0);
         return (com.spire.presentation.packages.sprzle)(recoveredValue4);
      }
   }

   private void spr_u253C__u222B_(sprlre arg0, int arg1, spra arg2) {
      if (arg2 != null) {
         arg0.spr_u2557__u222B_(new sprhse(true, arg1, arg2));
      }

   }


   public sprzle(com.spire.presentation.packages.sprdne arg0, com.spire.presentation.packages.sprlue arg1, com.spire.presentation.packages.sprmra arg2, com.spire.presentation.packages.sprtne[] arg3) {
      super();
      this.spr_u2026_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u2031_ = arg2;
      if (arg3 == null) {
         return;
      } else {
         com.spire.presentation.packages.sprlre recoveredValue1 = new com.spire.presentation.packages.sprlre();
         com.spire.presentation.packages.sprlre recoveredValue2 = recoveredValue1;
         int recoveredValue3 = 0;
         int recoveredValue4 = (int)(recoveredValue3);
         int recoveredValue5 = (int)(0);
         looprecoveredValue6: while (true) {
            int recoveredValue7 = arg3.length;
            if (recoveredValue5 >= recoveredValue7) {
               com.spire.presentation.packages.sprpse recoveredValue9 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.sprlre)(recoveredValue2));
               this.spr_u203C_ = recoveredValue9;
               return;
            } else {
               int recoveredValue10 = recoveredValue4 + (1);
               com.spire.presentation.packages.sprtne recoveredValue11 = arg3[recoveredValue4];
               ((com.spire.presentation.packages.sprlre)(recoveredValue2)).spr_u2557__u222B_((com.spire.presentation.packages.spra)(recoveredValue11));
               int recoveredValue12 = (int)(recoveredValue10);
               int recoveredValue13 = (int)(recoveredValue10);
               recoveredValue4 = recoveredValue12;
               recoveredValue5 = recoveredValue13;
               continue looprecoveredValue6;
            }
         }
      }
   }

   private sprzle(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.lang.Object recoveredValue2 = ((java.util.Enumeration)(recoveredValue0)).nextElement();
      com.spire.presentation.packages.sprdne recoveredValue3 = com.spire.presentation.packages.sprdne.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2026_ = recoveredValue3;
      java.lang.Object recoveredValue4 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
      com.spire.presentation.packages.sprlue recoveredValue5 = com.spire.presentation.packages.sprlue.spr_u2531__u201C_((java.lang.Object)(recoveredValue4));
      this.spr_u201D_ = recoveredValue5;
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Enumeration)(recoveredValue1)).hasMoreElements();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.spryte recoveredValue9 = (com.spire.presentation.packages.spryte)((java.lang.Object)(recoveredValue8));
            com.spire.presentation.packages.spryte recoveredValue10 = recoveredValue9;
            int recoveredValue11 = ((com.spire.presentation.packages.spryte)(recoveredValue9)).spr_u2502__uFEFF__u2014_();
            if (recoveredValue11 != 0) {
               com.spire.presentation.packages.sprbne recoveredValue12 = com.spire.presentation.packages.sprbne.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue10), (boolean)(((1 & 1) != 0)));
               this.spr_u203C_ = recoveredValue12;
               continue looprecoveredValue6;
            } else {
               com.spire.presentation.packages.sprmra recoveredValue13 = com.spire.presentation.packages.sprmra.spr_u2516__u201C_((com.spire.presentation.packages.spryte)(recoveredValue10), (boolean)(((1 & 1) != 0)));
               this.spr_u2031_ = recoveredValue13;
               continue looprecoveredValue6;
            }
         }
      }
   }

   public sprzle(com.spire.presentation.packages.sprdne arg0, com.spire.presentation.packages.sprlue arg1, com.spire.presentation.packages.sprmra arg2) {
      this((com.spire.presentation.packages.sprdne)(arg0), (com.spire.presentation.packages.sprlue)(arg1), (com.spire.presentation.packages.sprmra)(arg2), (com.spire.presentation.packages.sprtne[])(null));
      return;
   }

   public sprzle(com.spire.presentation.packages.sprdne arg0, com.spire.presentation.packages.sprlue arg1) {
      this((com.spire.presentation.packages.sprdne)(arg0), (com.spire.presentation.packages.sprlue)(arg1), (com.spire.presentation.packages.sprmra)(null), (com.spire.presentation.packages.sprtne[])(null));
      return;
   }
}
