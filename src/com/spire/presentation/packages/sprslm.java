package com.spire.presentation.packages;

public class sprslm extends sprqqe {
   private sprszm spr_u2031_;

   public static com.spire.presentation.packages.sprslm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprslm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprslm)(null);
         } else {
            com.spire.presentation.packages.sprslm recoveredValue3 = new com.spire.presentation.packages.sprslm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprslm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprslm recoveredValue4 = (com.spire.presentation.packages.sprslm)(arg0);
         return (com.spire.presentation.packages.sprslm)(recoveredValue4);
      }
   }

   public spraum[] spr_u2521__u21C7_/* $VF was: spr┡⇇ */() {
      spraum[] aspraum1 = new spraum[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      spraum[] aspraum = aspraum1;

      int i;
      for (int j = i = 0; j < aspraum.length; j = i) {
         int k = i;
         spraum spraum = com.spire.presentation.packages.spraum.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         aspraum[k] = spraum;
      }

      return aspraum;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprcen(this.spr_u2031_);
   }


   public sprslm(com.spire.presentation.packages.spraum[] arg0) {
      super();
      com.spire.presentation.packages.sprcen recoveredValue1 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco[])(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   private sprslm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprszm recoveredValue1 = (com.spire.presentation.packages.sprszm)((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprszm recoveredValue2 = ((com.spire.presentation.packages.sprslm)(this)).spr_u2031_;
      java.util.Enumeration recoveredValue3 = ((com.spire.presentation.packages.sprszm)(recoveredValue2)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue4 = recoveredValue3;
      java.util.Enumeration recoveredValue5 = (java.util.Enumeration)(recoveredValue3);
      looprecoveredValue6: while (true) {
         boolean recoveredValue7 = ((java.util.Enumeration)(recoveredValue5)).hasMoreElements();
         if ((recoveredValue7 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue8 = ((java.util.Enumeration)(recoveredValue4)).nextElement();
            com.spire.presentation.packages.spraum recoveredValue9 = com.spire.presentation.packages.spraum.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
            java.util.Enumeration recoveredValue10 = (java.util.Enumeration)(recoveredValue4);
            recoveredValue5 = recoveredValue10;
            continue looprecoveredValue6;
         }
      }
   }
}
