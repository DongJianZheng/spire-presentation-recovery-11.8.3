package com.spire.presentation.packages;

public class spraum extends sprqqe {
   private sprrlm spr_u201D_;
   private spratm spr_u2031_;

   

   

   public spratm spr_u253F__u21C6_/* $VF was: spr┿⇆ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_.spr_u201C_/* $VF was: spr“ */());
      if (null != this.spr_u201D_) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_.spr_u201C_/* $VF was: spr“ */());
      }

      return new sprcen(sprrvm);
   }

   public static com.spire.presentation.packages.spraum spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.spraum);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.spraum)(null);
         } else {
            com.spire.presentation.packages.spraum recoveredValue3 = new com.spire.presentation.packages.spraum((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.spraum)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.spraum recoveredValue4 = (com.spire.presentation.packages.spraum)(arg0);
         return (com.spire.presentation.packages.spraum)(recoveredValue4);
      }
   }

   public sprrlm spr_u3180__u21C7_/* $VF was: sprㆀ⇇ */() {
      return this.spr_u201D_;
   }


   public spraum(com.spire.presentation.packages.spratm arg0, com.spire.presentation.packages.sprrlm arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   public spraum(com.spire.presentation.packages.spratm arg0) {
      this((com.spire.presentation.packages.spratm)(arg0), (com.spire.presentation.packages.sprrlm)(null));
      return;
   }

   private spraum(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 < 1) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sproqj.spr_u2156__u201C_((java.lang.String)(("g%AdV!T1@*F!\u00057L>@~\u0005"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      } else {
         int recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (!(recoveredValue11 <= 2)) {
            java.lang.IllegalArgumentException recoveredValue21 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sproqj.spr_u2156__u201C_((java.lang.String)(("g%AdV!T1@*F!\u00057L>@~\u0005"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
            throw recoveredValue21;
         }
         com.spire.presentation.packages.sprco recoveredValue22 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.spratm recoveredValue23 = com.spire.presentation.packages.spratm.spr_u2531__u201C_((java.lang.Object)(recoveredValue22));
         this.spr_u2031_ = recoveredValue23;
         int recoveredValue24 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue24 <= 1) {
            return;
         } else {
            com.spire.presentation.packages.sprco recoveredValue25 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
            com.spire.presentation.packages.sprrlm recoveredValue26 = com.spire.presentation.packages.sprrlm.spr_u2531__u201C_((java.lang.Object)(recoveredValue25));
            this.spr_u201D_ = recoveredValue26;
            return;
         }
      }
   }
}
