package com.spire.presentation.packages;

public class sprrfe extends sprkra {
   public sprbne spr_u201D_;
   public sprbne spr_u2031_;

   public spriae[] spr_u3028__u21C7_/* $VF was: spr〨⇇ */() {
      if (this.spr_u2031_ == null) {
         return null;
      }

      spriae[] aspriae1 = new spriae[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      spriae[] aspriae = aspriae1;

      int i;
      for (int j = i = 0; j != this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         spriae spriae = com.spire.presentation.packages.spriae.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         aspriae[k] = spriae;
      }

      return aspriae;
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      }

      return new sprpse(sprlre);
   }

   public static com.spire.presentation.packages.sprrfe spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprrfe);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprrfe)(null);
         } else {
            com.spire.presentation.packages.sprrfe recoveredValue3 = new com.spire.presentation.packages.sprrfe((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprrfe)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprrfe recoveredValue4 = (com.spire.presentation.packages.sprrfe)(arg0);
         return (com.spire.presentation.packages.sprrfe)(recoveredValue4);
      }
   }

   

   public sprwje[] spr_u2529__u2031_/* $VF was: spr┩‱ */() {
      sprwje[] asprwje1 = new sprwje[this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprwje[] asprwje = asprwje1;

      int i;
      for (int j = i = 0; j != this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sprwje sprwje = com.spire.presentation.packages.sprwje.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprwje[k] = sprwje;
      }

      return asprwje;
   }


   public sprrfe(com.spire.presentation.packages.sprwje arg0) {
      super();
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra)(arg0));
      this.spr_u201D_ = recoveredValue1;
      return;
   }

   private sprrfe(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue0 < 1) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(("CBe\u0003rFpVdMbF!PhYd\u0019!"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 2)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprawc.spr_u2156__u201C_((java.lang.String)(("CBe\u0003rFpVdMbF!PhYd\u0019!"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         com.spire.presentation.packages.spra recoveredValue22 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprbne recoveredValue23 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
         this.spr_u201D_ = recoveredValue23;
         int recoveredValue24 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (recoveredValue24 <= 1) {
            return;
         } else {
            com.spire.presentation.packages.spra recoveredValue25 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprbne recoveredValue26 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue25));
            this.spr_u2031_ = recoveredValue26;
            return;
         }
      }
   }
}
