package com.spire.presentation.packages;

public class sprbbh extends sprqqe implements spryd {
   private final sprdsg spr_u201D_;
   private final sprdsg spr_u2031_;

   public sprdsg spr_u2042__u232E_/* $VF was: spr⁂⌮ */() {
      return this.spr_u201D_;
   }

   public sprdsg spr_u2019__u232D_/* $VF was: spr’⌭ */() {
      return this.spr_u2031_;
   }

   

   public static sprgah spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprgah();
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u2031_;
      asprco[1] = this.spr_u201D_;
      return new sprcen(asprco);
   }

   public static com.spire.presentation.packages.sprbbh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprbbh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprbbh)(null);
         } else {
            com.spire.presentation.packages.sprbbh recoveredValue3 = new com.spire.presentation.packages.sprbbh((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprbbh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprbbh recoveredValue4 = (com.spire.presentation.packages.sprbbh)(arg0);
         return (com.spire.presentation.packages.sprbbh)(recoveredValue4);
      }
   }


   private sprbbh(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.SaveToHtmlOption.spr_u2156__u201C_((java.lang.String)(("\n\u0017\u001f\n\f\u001b\n\u000bO\u001c\n\u001e\u001a\n\u0001\f\nO\u001c\u0006\u0015\nO\u0000\tO]"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprdsg recoveredValue6 = com.spire.presentation.packages.sprdsg.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u2031_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprdsg recoveredValue8 = com.spire.presentation.packages.sprdsg.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u201D_ = recoveredValue8;
      return;
   }

   public sprbbh(com.spire.presentation.packages.sprdsg arg0, com.spire.presentation.packages.sprdsg arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
