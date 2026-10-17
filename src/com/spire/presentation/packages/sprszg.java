package com.spire.presentation.packages;

public class sprszg extends sprqqe {
   private final sprvrg spr_u201D_;
   private final spruhh spr_u2031_;

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, sprejy.spr_u2156__u201C_/* $VF was: spr⅖“ */("!\b\u001b\u0000\u0013\u0000\u0003\u0010'\f\u0005\u0000\u0018\r,"))
         .append(this.spr_u201D_)
         .append(" ")
         .append(this.spr_u2031_)
         .append("]")
         .toString();
   }

   public spruhh spr_u25A2__u232B_/* $VF was: spr▢⌫ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u201D_;
      asprco[1] = this.spr_u2031_;
      return new sprcen(asprco);
   }

   public static sprhug spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprhug();
   }

   public sprvrg spr_u215D__uFE34_/* $VF was: spr⅝︴ */() {
      return this.spr_u201D_;
   }

   

   public static com.spire.presentation.packages.sprszg spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprszg);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprszg)(null);
         } else {
            com.spire.presentation.packages.sprszg recoveredValue3 = new com.spire.presentation.packages.sprszg((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprszg)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprszg recoveredValue4 = (com.spire.presentation.packages.sprszg)(arg0);
         return (com.spire.presentation.packages.sprszg)(recoveredValue4);
      }
   }


   private sprszg(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprmro.spr_u2156__u201C_((java.lang.String)(("\u0019L\fQ\u001f@\u0019P\\G\u0019E\tQ\u0012W\u0019\u0014\u000f]\u0006Q\\[\u001a\u0014N"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprvrg recoveredValue6 = com.spire.presentation.packages.sprvrg.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.spruhh recoveredValue8 = com.spire.presentation.packages.spruhh.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u2031_ = recoveredValue8;
      return;
   }

   public sprszg(com.spire.presentation.packages.sprvrg arg0, com.spire.presentation.packages.spruhh arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
