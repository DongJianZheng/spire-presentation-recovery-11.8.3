package com.spire.presentation.packages;

public class sprmnh extends sprqqe {
   private final spryfh spr_u201D_;
   private final sprvch spr_u2031_;

   public sprvch spr_u252D__u2339_/* $VF was: spr┭⌹ */() {
      return this.spr_u2031_;
   }

   public spryfh spr_u2585__u2339_/* $VF was: spr▅⌹ */() {
      return this.spr_u201D_;
   }

   public static sprnih spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprnih();
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u2031_;
      asprco[1] = this.spr_u201D_;
      return new sprcen(asprco);
   }

   public static com.spire.presentation.packages.sprmnh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmnh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmnh)(null);
         } else {
            com.spire.presentation.packages.sprmnh recoveredValue3 = new com.spire.presentation.packages.sprmnh((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprmnh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmnh recoveredValue4 = (com.spire.presentation.packages.sprmnh)(arg0);
         return (com.spire.presentation.packages.sprmnh)(recoveredValue4);
      }
   }


   private sprmnh(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprbjy.spr_u2156__u201C_((java.lang.String)(("(B=_.N(^mI(K8_#Y(\u001a>S7_mU+\u001a\u007f"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprvch recoveredValue6 = com.spire.presentation.packages.sprvch.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.spryfh recoveredValue8 = com.spire.presentation.packages.spryfh.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u201D_ = recoveredValue8;
      return;
   }

   public sprmnh(com.spire.presentation.packages.sprvch arg0, com.spire.presentation.packages.spryfh arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
