package com.spire.presentation.packages;

public class sprdhh extends sprqqe {
   private final sprjfh spr_u201D_;
   private final sprvrg spr_u2031_;

   public sprvrg spr_u252B__u2339_/* $VF was: spr┫⌹ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprdhh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprdhh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprdhh)(null);
         } else {
            com.spire.presentation.packages.sprdhh recoveredValue3 = new com.spire.presentation.packages.sprdhh((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprdhh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprdhh recoveredValue4 = (com.spire.presentation.packages.sprdhh)(arg0);
         return (com.spire.presentation.packages.sprdhh)(recoveredValue4);
      }
   }

   public static sprqch spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprqch();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u201D_;
      asprco[1] = sprenh.spr_u2531__u201C_/* $VF was: spr┱“ */(this.spr_u2031_);
      return new sprcen(asprco);
   }

   public sprjfh spr_u2327__u2339_/* $VF was: spr⌧⌹ */() {
      return this.spr_u201D_;
   }

   


   public sprdhh(com.spire.presentation.packages.sprjfh arg0, com.spire.presentation.packages.sprvrg arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private sprdhh(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprxoa.spr_u2156__u201C_((java.lang.String)(("T\u0011A\fR\u001dT\r\u0011\u001aT\u0018D\f_\nTIB\u0000K\f\u0011\u0006WI\u0003"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprjfh recoveredValue6 = com.spire.presentation.packages.sprjfh.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u201D_ = recoveredValue6;
      int recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue7 <= 1)) {
         java.lang.Class recoveredValue8 = com.spire.presentation.packages.sprvrg.class;
         com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         java.lang.Object recoveredValue10 = com.spire.presentation.packages.sprenh.spr_u2586__u2339_((java.lang.Class)(recoveredValue8), (java.lang.Object)(recoveredValue9));
         com.spire.presentation.packages.sprvrg recoveredValue11 = (com.spire.presentation.packages.sprvrg)((java.lang.Object)(recoveredValue10));
         this.spr_u2031_ = recoveredValue11;
         return;
      }
      this.spr_u2031_ = null;
      return;
   }
}
