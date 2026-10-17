package com.spire.presentation.packages;

public class spresm extends sprqqe {
   private sprszm spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.spresm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spresm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spresm)(null);
         } else {
            com.spire.presentation.packages.spresm recoveredValue3 = new com.spire.presentation.packages.spresm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spresm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spresm recoveredValue4 = (com.spire.presentation.packages.spresm)(arg0);
         return (com.spire.presentation.packages.spresm)(recoveredValue4);
      }
   }

   public sprnkm[] spr_u322D__u20DF__u21C7_/* $VF was: spr㈭⃟⇇ */() {
      sprnkm[] asprnkm1 = new sprnkm[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprnkm[] asprnkm = asprnkm1;

      int i;
      for (int j = i = 0; j < asprnkm.length; j = i) {
         int k = i;
         sprnkm sprnkm = com.spire.presentation.packages.sprnkm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprnkm[k] = sprnkm;
      }

      return asprnkm;
   }

   


   public spresm(com.spire.presentation.packages.sprnkm[] arg0) {
      super();
      com.spire.presentation.packages.sprcen recoveredValue1 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco[])(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   private spresm(com.spire.presentation.packages.sprszm arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.util.Enumeration recoveredValue2 = (java.util.Enumeration)(recoveredValue0);
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((java.util.Enumeration)(recoveredValue2)).hasMoreElements();
         if ((recoveredValue4 ? 1 : 0) == 0) {
            this.spr_u2031_ = arg0;
            return;
         } else {
            java.lang.Object recoveredValue5 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.sprnkm recoveredValue6 = com.spire.presentation.packages.sprnkm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
            java.util.Enumeration recoveredValue7 = (java.util.Enumeration)(recoveredValue1);
            recoveredValue2 = recoveredValue7;
            continue looprecoveredValue3;
         }
      }
   }
}
