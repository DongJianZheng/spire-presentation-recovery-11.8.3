package com.spire.presentation.packages;

public class sprddm extends sprqqe {
   private sprlem spr_u201D_;
   private sprco spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      }

      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.sprddm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprddm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprddm)(null);
         } else {
            com.spire.presentation.packages.sprddm recoveredValue3 = new com.spire.presentation.packages.sprddm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprddm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprddm recoveredValue4 = (com.spire.presentation.packages.sprddm)(arg0);
         return (com.spire.presentation.packages.sprddm)(recoveredValue4);
      }
   }

   

   

   public sprco spr_u25D1_/* $VF was: spr◑ */() {
      return this.spr_u2031_;
   }

   public sprlem spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u201D_;
   }

   public static sprddm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }


   public sprddm(com.spire.presentation.packages.sprlem arg0) {
      super();
      this.spr_u201D_ = arg0;
      return;
   }

   public sprddm(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private sprddm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 < 1) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprcno.spr_u2156__u201C_((java.lang.String)(("|4ZuM0O [;]0\u001e&W/[o\u001e"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 2)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprcno.spr_u2156__u201C_((java.lang.String)(("|4ZuM0O [;]0\u001e&W/[o\u001e"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         com.spire.presentation.packages.sprco recoveredValue22 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprlem recoveredValue23 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
         this.spr_u201D_ = recoveredValue23;
         int recoveredValue24 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (!(recoveredValue24 != 2)) {
            com.spire.presentation.packages.sprco recoveredValue25 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
            this.spr_u2031_ = recoveredValue25;
            return;
         }
         this.spr_u2031_ = null;
         return;
      }
   }
}
