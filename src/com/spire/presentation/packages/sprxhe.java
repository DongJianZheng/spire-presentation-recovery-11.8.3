package com.spire.presentation.packages;

public class sprxhe extends sprkra {
   private sprbne spr_u2031_;

   public static com.spire.presentation.packages.sprxhe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxhe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxhe)(null);
         } else {
            com.spire.presentation.packages.sprxhe recoveredValue3 = new com.spire.presentation.packages.sprxhe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxhe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxhe recoveredValue4 = (com.spire.presentation.packages.sprxhe)(arg0);
         return (com.spire.presentation.packages.sprxhe)(recoveredValue4);
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this.spr_u2031_;
   }

   

   public sprube[] spr_u322D__u20DF__u21C7_/* $VF was: spr㈭⃟⇇ */() {
      sprube[] asprube1 = new sprube[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprube[] asprube = asprube1;

      int i;
      for (int j = i = 0; j < asprube.length; j = i) {
         int k = i;
         sprube sprube = com.spire.presentation.packages.sprube.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprube[k] = sprube;
      }

      return asprube;
   }


   public sprxhe(com.spire.presentation.packages.sprube[] arg0) {
      super();
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra[])(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   private sprxhe(com.spire.presentation.packages.sprbne arg0) {
      super();
      java.util.Enumeration recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2532__u222B_();
      java.util.Enumeration recoveredValue1 = recoveredValue0;
      java.util.Enumeration recoveredValue2 = (java.util.Enumeration)(recoveredValue0);
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((java.util.Enumeration)(recoveredValue2)).hasMoreElements();
         if ((recoveredValue4 ? 1 : 0) == 0) {
            this.spr_u2031_ = arg0;
            return;
         } else {
            java.lang.Object recoveredValue5 = ((java.util.Enumeration)(recoveredValue1)).nextElement();
            com.spire.presentation.packages.sprube recoveredValue6 = com.spire.presentation.packages.sprube.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
            java.util.Enumeration recoveredValue7 = (java.util.Enumeration)(recoveredValue1);
            recoveredValue2 = recoveredValue7;
            continue looprecoveredValue3;
         }
      }
   }
}
