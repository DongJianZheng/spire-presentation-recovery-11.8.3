package com.spire.presentation.packages;

public class sprmtm extends sprqqe {
   public sprszm spr_u201D_;
   public sprszm spr_u2031_;

   

   public static com.spire.presentation.packages.sprmtm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmtm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmtm)(null);
         } else {
            com.spire.presentation.packages.sprmtm recoveredValue3 = new com.spire.presentation.packages.sprmtm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprmtm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmtm recoveredValue4 = (com.spire.presentation.packages.sprmtm)(arg0);
         return (com.spire.presentation.packages.sprmtm)(recoveredValue4);
      }
   }

   public sprdcm[] spr_u3028__u21C7_/* $VF was: spr〨⇇ */() {
      if (this.spr_u2031_ == null) {
         return null;
      }

      sprdcm[] asprdcm1 = new sprdcm[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprdcm[] asprdcm = asprdcm1;

      int i;
      for (int j = i = 0; j != this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sprdcm sprdcm = com.spire.presentation.packages.sprdcm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprdcm[k] = sprdcm;
      }

      return asprdcm;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      }

      return new sprcen(sprrvm);
   }

   public sprhum[] spr_u2529__u2031_/* $VF was: spr┩‱ */() {
      sprhum[] asprhum1 = new sprhum[this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprhum[] asprhum = asprhum1;

      int i;
      for (int j = i = 0; j != this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sprhum sprhum = com.spire.presentation.packages.sprhum.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprhum[k] = sprhum;
      }

      return asprhum;
   }


   public sprmtm(com.spire.presentation.packages.sprhum arg0) {
      super();
      com.spire.presentation.packages.sprcen recoveredValue1 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco)(arg0));
      this.spr_u201D_ = recoveredValue1;
      return;
   }

   private sprmtm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 < 1) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprejk.spr_u2156__u201C_((java.lang.String)(("]`{!ldntzo|d?rv{z;?"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 2)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprejk.spr_u2156__u201C_((java.lang.String)(("]`{!ldntzo|d?rv{z;?"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         com.spire.presentation.packages.sprco recoveredValue22 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprszm recoveredValue23 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
         this.spr_u201D_ = recoveredValue23;
         int recoveredValue24 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue24 <= 1) {
            return;
         } else {
            com.spire.presentation.packages.sprco recoveredValue25 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprszm recoveredValue26 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue25));
            this.spr_u2031_ = recoveredValue26;
            return;
         }
      }
   }
}
