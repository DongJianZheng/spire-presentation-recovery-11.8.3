package com.spire.presentation.packages;

public class sprdsg extends sprqqe {
   private final sprnah spr_u201D_;
   private final sprjbh spr_u2031_;

   public static sprtxg spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprtxg();
   }

   public static com.spire.presentation.packages.sprdsg spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprdsg);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprdsg)(null);
         } else {
            com.spire.presentation.packages.sprdsg recoveredValue3 = new com.spire.presentation.packages.sprdsg((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprdsg)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprdsg recoveredValue4 = (com.spire.presentation.packages.sprdsg)(arg0);
         return (com.spire.presentation.packages.sprdsg)(recoveredValue4);
      }
   }

   

   public sprnah spr_u2154__u232C_/* $VF was: spr⅔⌬ */() {
      return this.spr_u201D_;
   }

   public sprjbh spr_u215A__u232C_/* $VF was: spr⅚⌬ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u2031_;
      asprco[1] = this.spr_u201D_;
      return new sprcen(asprco);
   }


   private sprdsg(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprznj.spr_u2156__u201C_((java.lang.String)(("h`}}nlh|-khix}c{h8~qw}-wk8?"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprjbh recoveredValue6 = com.spire.presentation.packages.sprjbh.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprnah recoveredValue8 = com.spire.presentation.packages.sprnah.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u201D_ = recoveredValue8;
      return;
   }

   public sprdsg(com.spire.presentation.packages.sprjbh arg0, com.spire.presentation.packages.sprnah arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
