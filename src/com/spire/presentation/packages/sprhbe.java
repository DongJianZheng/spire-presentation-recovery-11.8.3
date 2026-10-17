package com.spire.presentation.packages;

public class sprhbe extends sprkra {
   private sprbne spr_u2031_;

   public sprlke[] spr_u2521__u21C7_/* $VF was: spr┡⇇ */() {
      sprlke[] asprlke1 = new sprlke[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprlke[] asprlke = asprlke1;

      int i;
      for (int j = i = 0; j < asprlke.length; j = i) {
         int k = i;
         sprlke sprlke = com.spire.presentation.packages.sprlke.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprlke[k] = sprlke;
      }

      return asprlke;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return new sprpse(this.spr_u2031_);
   }

   

   public static com.spire.presentation.packages.sprhbe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprhbe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprhbe)(null);
         } else {
            com.spire.presentation.packages.sprhbe recoveredValue3 = new com.spire.presentation.packages.sprhbe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprhbe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprhbe recoveredValue4 = (com.spire.presentation.packages.sprhbe)(arg0);
         return (com.spire.presentation.packages.sprhbe)(recoveredValue4);
      }
   }


   private sprhbe(com.spire.presentation.packages.sprbne arg0) {
      super();
      com.spire.presentation.packages.spra recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprbne recoveredValue1 = (com.spire.presentation.packages.sprbne)((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprbne recoveredValue2 = ((com.spire.presentation.packages.sprhbe)(this)).spr_u2031_;
      java.util.Enumeration recoveredValue3 = ((com.spire.presentation.packages.sprbne)(recoveredValue2)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue4 = recoveredValue3;
      java.util.Enumeration recoveredValue5 = (java.util.Enumeration)(recoveredValue3);
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Enumeration)(recoveredValue5)).hasMoreElements();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Enumeration)(recoveredValue4)).nextElement();
            com.spire.presentation.packages.sprlke recoveredValue9 = com.spire.presentation.packages.sprlke.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
            java.util.Enumeration recoveredValue10 = (java.util.Enumeration)(recoveredValue4);
            recoveredValue5 = recoveredValue10;
            continue looprecoveredValue6;
         }
      }
   }

   public sprhbe(com.spire.presentation.packages.sprlke[] arg0) {
      super();
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra[])(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
