package com.spire.presentation.packages;

public class sprbrm extends sprqqe {
   private final sprlem spr_u201D_;
   private final sprco spr_u2031_;

   public static com.spire.presentation.packages.sprbrm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprbrm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         boolean recoveredValue1 = (arg0 instanceof com.spire.presentation.packages.sprco);
         if ((recoveredValue1 ? 1 : 0) == 0) {
            boolean recoveredValue2 = (arg0 instanceof byte[]);
            if ((recoveredValue2 ? 1 : 0) == 0) {
               return (com.spire.presentation.packages.sprbrm)(null);
            } else {
               com.spire.presentation.packages.sprszm recoveredValue3 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0));
               com.spire.presentation.packages.sprbrm recoveredValue4 = com.spire.presentation.packages.sprbrm.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               return (com.spire.presentation.packages.sprbrm)(recoveredValue4);
            }
         } else {
            com.spire.presentation.packages.sprco recoveredValue5 = (com.spire.presentation.packages.sprco)(arg0);
            com.spire.presentation.packages.sprxgf recoveredValue6 = ((com.spire.presentation.packages.sprco)(recoveredValue5)).spr_u201C_();
            com.spire.presentation.packages.sprxgf recoveredValue7 = recoveredValue6;
            boolean recoveredValue8 = (recoveredValue6 instanceof com.spire.presentation.packages.sprszm);
            if ((recoveredValue8 ? 1 : 0) == 0) {
               return (com.spire.presentation.packages.sprbrm)(null);
            } else {
               com.spire.presentation.packages.sprbrm recoveredValue11 = new com.spire.presentation.packages.sprbrm((com.spire.presentation.packages.sprszm)(((com.spire.presentation.packages.sprszm)(recoveredValue7))));
               return (com.spire.presentation.packages.sprbrm)(recoveredValue11);
            }
         }
      } else {
         com.spire.presentation.packages.sprbrm recoveredValue12 = (com.spire.presentation.packages.sprbrm)(arg0);
         return (com.spire.presentation.packages.sprbrm)(recoveredValue12);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u201D_;
      asprco[1] = this.spr_u2031_;
      return new sprcen(asprco);
   }

   public sprlem spr_u254B__u2502_/* $VF was: spr╋│ */() {
      return this.spr_u201D_;
   }

   

   public sprco spr_u2527__u2500_/* $VF was: spr┧─ */() {
      return this.spr_u2031_;
   }


   private sprbrm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprehga.spr_u2156__u201C_((java.lang.String)(("\bB*R>I8B{J.T/\u00079B{\u0015{B7B6B5S(\t"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprlem recoveredValue6 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      this.spr_u2031_ = recoveredValue7;
      return;
   }

   public sprbrm(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
