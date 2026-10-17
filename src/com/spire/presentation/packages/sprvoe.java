package com.spire.presentation.packages;

public class sprvoe extends sprkra {
   private sprooe[] spr_u203C_;
   private sprooe[] spr_u201D_;
   private sprtse[] spr_u2031_;

   

   public static com.spire.presentation.packages.sprvoe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprvoe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprvoe)(null);
         } else {
            com.spire.presentation.packages.sprvoe recoveredValue3 = new com.spire.presentation.packages.sprvoe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprvoe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprvoe recoveredValue4 = (com.spire.presentation.packages.sprvoe)(arg0);
         return (com.spire.presentation.packages.sprvoe)(recoveredValue4);
      }
   }

   public sprooe spr_u2555__u222B_/* $VF was: spr╕∫ */(int i) {
      return this.spr_u203C_[i];
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlrexx = new sprlre();

      int i;
      for (int j = i = 0; j != this.spr_u201D_.length; j = i) {
         sprlre sprlrex;
         sprlre sprlrexx__local31_17 = sprlrex = new sprlre();
         sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_[i]);
         sprlrexx__local31_17.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u203C_[i]);
         if (this.spr_u2031_[i] != null) {
            sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_[i]);
         }

         i++;
         sprlrexx__local31_17.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sprpse(sprlrex));
      }

      return new sprpse(sprlrexx);
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u201D_.length;
   }

   public sprtse spr_u251A__u222B_/* $VF was: spr┚∫ */(int i) {
      return this.spr_u2031_[i];
   }

   public sprooe spr_u222C__u222B_/* $VF was: spr∬∫ */(int i) {
      return this.spr_u201D_[i];
   }

   


   public sprvoe(com.spire.presentation.packages.sprooe arg0, com.spire.presentation.packages.sprooe arg1) {
      this((com.spire.presentation.packages.sprooe)(arg0), (com.spire.presentation.packages.sprooe)(arg1), (com.spire.presentation.packages.sprtse)(null));
      return;
   }

   private sprvoe(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprooe[] recoveredValue1 = new com.spire.presentation.packages.sprooe[recoveredValue0];
      this.spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprooe[] recoveredValue3 = new com.spire.presentation.packages.sprooe[recoveredValue2];
      this.spr_u203C_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprtse[] recoveredValue5 = new com.spire.presentation.packages.sprtse[recoveredValue4];
      this.spr_u2031_ = recoveredValue5;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (recoveredValue8 == recoveredValue10) {
            return;
         } else {
            com.spire.presentation.packages.spra recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(recoveredValue7));
            com.spire.presentation.packages.sprbne recoveredValue12 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
            com.spire.presentation.packages.sprbne recoveredValue13 = recoveredValue12;
            com.spire.presentation.packages.sprooe[] recoveredValue14 = ((com.spire.presentation.packages.sprvoe)(this)).spr_u201D_;
            com.spire.presentation.packages.spra recoveredValue15 = ((com.spire.presentation.packages.sprbne)(recoveredValue13)).spr_u2026__u222B_((int)(0));
            com.spire.presentation.packages.sprooe recoveredValue16 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue15));
            ((java.lang.Object[])(recoveredValue14))[recoveredValue7] = recoveredValue16;
            com.spire.presentation.packages.sprooe[] recoveredValue17 = ((com.spire.presentation.packages.sprvoe)(this)).spr_u203C_;
            com.spire.presentation.packages.spra recoveredValue18 = ((com.spire.presentation.packages.sprbne)(recoveredValue13)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprooe recoveredValue19 = com.spire.presentation.packages.sprooe.spr_u2531__u201C_((java.lang.Object)(recoveredValue18));
            ((java.lang.Object[])(recoveredValue17))[recoveredValue7] = recoveredValue19;
            int recoveredValue20 = ((com.spire.presentation.packages.sprbne)(recoveredValue13)).spr_u2339_();
            if (recoveredValue20 <= 2) {
               int recoveredValue21 = recoveredValue7 + (1);
               int recoveredValue22 = (int)(recoveredValue21);
               int recoveredValue23 = (int)(recoveredValue21);
               recoveredValue7 = recoveredValue22;
               recoveredValue8 = recoveredValue23;
               continue looprecoveredValue9;
            } else {
               com.spire.presentation.packages.sprtse[] recoveredValue24 = ((com.spire.presentation.packages.sprvoe)(this)).spr_u2031_;
               com.spire.presentation.packages.spra recoveredValue25 = ((com.spire.presentation.packages.sprbne)(recoveredValue13)).spr_u2026__u222B_((int)(2));
               com.spire.presentation.packages.sprtse recoveredValue26 = com.spire.presentation.packages.sprtse.spr_u2531__u201C_((java.lang.Object)(recoveredValue25));
               ((java.lang.Object[])(recoveredValue24))[recoveredValue7] = recoveredValue26;
               int recoveredValue27 = recoveredValue7 + (1);
               int recoveredValue28 = (int)(recoveredValue27);
               int recoveredValue29 = (int)(recoveredValue27);
               recoveredValue7 = recoveredValue28;
               recoveredValue8 = recoveredValue29;
               continue looprecoveredValue9;
            }
         }
      }
   }

   public sprvoe(com.spire.presentation.packages.sprooe arg0, com.spire.presentation.packages.sprooe arg1, com.spire.presentation.packages.sprtse arg2) {
      super();
      com.spire.presentation.packages.sprooe[] recoveredValue0 = new com.spire.presentation.packages.sprooe[1];
      this.spr_u201D_ = recoveredValue0;
      com.spire.presentation.packages.sprooe[] recoveredValue1 = new com.spire.presentation.packages.sprooe[1];
      this.spr_u203C_ = recoveredValue1;
      com.spire.presentation.packages.sprtse[] recoveredValue2 = new com.spire.presentation.packages.sprtse[1];
      this.spr_u2031_ = recoveredValue2;
      com.spire.presentation.packages.sprooe[] recoveredValue3 = ((com.spire.presentation.packages.sprvoe)(this)).spr_u201D_;
      ((java.lang.Object[])(recoveredValue3))[0] = arg0;
      com.spire.presentation.packages.sprooe[] recoveredValue4 = ((com.spire.presentation.packages.sprvoe)(this)).spr_u203C_;
      ((java.lang.Object[])(recoveredValue4))[0] = arg1;
      com.spire.presentation.packages.sprtse[] recoveredValue5 = ((com.spire.presentation.packages.sprvoe)(this)).spr_u2031_;
      ((java.lang.Object[])(recoveredValue5))[0] = arg2;
      return;
   }
}
