package com.spire.presentation.packages;

public class sprbke extends sprkra {
   public sprbne spr_u201D_;
   public sprbne spr_u2031_;

   public spriae[] spr_u3028__u21C7_/* $VF was: spr〨⇇ */() {
      if (this.spr_u201D_ == null) {
         return null;
      }

      spriae[] aspriae1 = new spriae[this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      spriae[] aspriae = aspriae1;

      int i;
      for (int j = i = 0; j != this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         spriae spriae = com.spire.presentation.packages.spriae.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         aspriae[k] = spriae;
      }

      return aspriae;
   }

   public sprlee[] spr_u2529__u2031_/* $VF was: spr┩‱ */() {
      sprlee[] asprlee1 = new sprlee[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprlee[] asprlee = asprlee1;

      int i;
      for (int j = i = 0; j != this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sprlee sprlee = com.spire.presentation.packages.sprlee.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprlee[k] = sprlee;
      }

      return asprlee;
   }

   public static com.spire.presentation.packages.sprbke spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprbke);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprbke)(null);
         } else {
            com.spire.presentation.packages.sprbke recoveredValue3 = new com.spire.presentation.packages.sprbke((com.spire.presentation.packages.sprbne)((com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprbke)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprbke recoveredValue4 = (com.spire.presentation.packages.sprbke)(arg0);
         return (com.spire.presentation.packages.sprbke)(recoveredValue4);
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      sprlre sprlre;
      (sprlre = new sprlre()).spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(this.spr_u201D_);
      }

      return new sprpse(sprlre);
   }

   


   private sprbke(com.spire.presentation.packages.sprbne arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
      if (recoveredValue0 < 1) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprmvz.spr_u2156__u201C_((java.lang.String)(("f @aW$U4A/G$\u00042M;A{\u0004"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 2)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprmvz.spr_u2156__u201C_((java.lang.String)(("f @aW$U4A/G$\u00042M;A{\u0004"))))))))).append((int)((((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         com.spire.presentation.packages.spra recoveredValue22 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprbne recoveredValue23 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
         this.spr_u2031_ = recoveredValue23;
         int recoveredValue24 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2339_();
         if (recoveredValue24 <= 1) {
            return;
         } else {
            com.spire.presentation.packages.spra recoveredValue25 = ((com.spire.presentation.packages.sprbne)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprbne recoveredValue26 = com.spire.presentation.packages.sprbne.spr_u2531__u201C_((java.lang.Object)(recoveredValue25));
            this.spr_u201D_ = recoveredValue26;
            return;
         }
      }
   }

   public sprbke(com.spire.presentation.packages.sprlee arg0) {
      super();
      com.spire.presentation.packages.sprpse recoveredValue1 = new com.spire.presentation.packages.sprpse((com.spire.presentation.packages.spra)(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
