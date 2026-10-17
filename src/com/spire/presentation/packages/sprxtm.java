package com.spire.presentation.packages;

public class sprxtm extends sprqqe {
   public sprszm spr_u201D_;
   public sprszm spr_u2031_;

   public static com.spire.presentation.packages.sprxtm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxtm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxtm)(null);
         } else {
            com.spire.presentation.packages.sprxtm recoveredValue3 = new com.spire.presentation.packages.sprxtm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxtm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxtm recoveredValue4 = (com.spire.presentation.packages.sprxtm)(arg0);
         return (com.spire.presentation.packages.sprxtm)(recoveredValue4);
      }
   }

   public sprdcm[] spr_u3028__u21C7_/* $VF was: spr〨⇇ */() {
      if (this.spr_u201D_ == null) {
         return null;
      }

      sprdcm[] asprdcm1 = new sprdcm[this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprdcm[] asprdcm = asprdcm1;

      int i;
      for (int j = i = 0; j != this.spr_u201D_.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sprdcm sprdcm = com.spire.presentation.packages.sprdcm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u201D_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprdcm[k] = sprdcm;
      }

      return asprdcm;
   }

   public sprknm[] spr_u2529__u2031_/* $VF was: spr┩‱ */() {
      sprknm[] asprknm1 = new sprknm[this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprknm[] asprknm = asprknm1;

      int i;
      for (int j = i = 0; j != this.spr_u2031_.spr_u2339_/* $VF was: spr⌹ */(); j = i) {
         int k = i;
         sprknm sprknm = com.spire.presentation.packages.sprknm.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_.spr_u2026__u222B_/* $VF was: spr…∫ */(i));
         i++;
         asprknm[k] = sprknm;
      }

      return asprknm;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      }

      return new sprcen(sprrvm);
   }


   private sprxtm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 < 1) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprfgq.spr_u2156__u201C_((java.lang.String)(("|\u0017ZVM\u0013O\u0003[\u0018]\u0013\u001e\u0005W\f[L\u001e"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 2)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprfgq.spr_u2156__u201C_((java.lang.String)(("|\u0017ZVM\u0013O\u0003[\u0018]\u0013\u001e\u0005W\f[L\u001e"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         com.spire.presentation.packages.sprco recoveredValue22 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprszm recoveredValue23 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
         this.spr_u2031_ = recoveredValue23;
         int recoveredValue24 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue24 <= 1) {
            return;
         } else {
            com.spire.presentation.packages.sprco recoveredValue25 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprszm recoveredValue26 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue25));
            this.spr_u201D_ = recoveredValue26;
            return;
         }
      }
   }

   public sprxtm(com.spire.presentation.packages.sprknm arg0) {
      super();
      com.spire.presentation.packages.sprcen recoveredValue1 = new com.spire.presentation.packages.sprcen((com.spire.presentation.packages.sprco)(arg0));
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
