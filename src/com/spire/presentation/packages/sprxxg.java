package com.spire.presentation.packages;

public class sprxxg extends sprqqe implements spryd {
   private final sprbvg spr_u201D_;
   private final sprdvg spr_u2031_;

   public static sprmsg spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprmsg();
   }

   public static com.spire.presentation.packages.sprxxg spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxxg);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxxg)(null);
         } else {
            com.spire.presentation.packages.sprxxg recoveredValue3 = new com.spire.presentation.packages.sprxxg((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprxxg)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxxg recoveredValue4 = (com.spire.presentation.packages.sprxxg)(arg0);
         return (com.spire.presentation.packages.sprxxg)(recoveredValue4);
      }
   }

   public sprbvg spr_u2326__u232D_/* $VF was: spr⌦⌭ */() {
      return this.spr_u201D_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u201D_;
      asprco[1] = this.spr_u2031_;
      return sprpch.spr_u253F__u2339_/* $VF was: spr┿⌹ */(asprco);
   }

   public sprdvg spr_u2023__u232E_/* $VF was: spr‣⌮ */() {
      return this.spr_u2031_;
   }


   private sprxxg(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprppy.spr_u2156__u201C_((java.lang.String)(("`!u<f-`=%*`(p<k:`yv0\u007f<%6cy7"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprbvg recoveredValue6 = com.spire.presentation.packages.sprbvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprdvg recoveredValue8 = com.spire.presentation.packages.sprdvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u2031_ = recoveredValue8;
      return;
   }

   public sprxxg(com.spire.presentation.packages.sprbvg arg0, com.spire.presentation.packages.sprdvg arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
