package com.spire.presentation.packages;

public class sprpxg extends sprqqe {
   private final sprnah spr_u203C_;
   private final sprjbh spr_u201D_;
   private final sprjih spr_u2031_;

   public sprnah spr_u2154__u232C_/* $VF was: spr⅔⌬ */() {
      return this.spr_u203C_;
   }

   public sprjih spr_u2545__u2026_/* $VF was: spr╅… */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprpxg spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprpxg);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprpxg)(null);
         } else {
            com.spire.presentation.packages.sprpxg recoveredValue3 = new com.spire.presentation.packages.sprpxg((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprpxg)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprpxg recoveredValue4 = (com.spire.presentation.packages.sprpxg)(arg0);
         return (com.spire.presentation.packages.sprpxg)(recoveredValue4);
      }
   }

   

   public sprjbh spr_u215A__u232C_/* $VF was: spr⅚⌬ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[3];
      boolean flag = true;
      asprco[0] = this.spr_u201D_;
      asprco[1] = this.spr_u203C_;
      asprco[2] = this.spr_u2031_;
      return new sprcen(asprco);
   }

   public static sprjxg spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprjxg();
   }


   private sprpxg(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 3)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsqaa.spr_u2156__u201C_((java.lang.String)(("W\bB\u0015Q\u0004W\u0014\u0012\u0003W\u0001G\u0015\\\u0013WPA\u0019H\u0015\u0012\u001fTP\u0001"))))));
         throw recoveredValue4;
      }
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprjbh recoveredValue6 = com.spire.presentation.packages.sprjbh.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u201D_ = recoveredValue6;
      com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprnah recoveredValue8 = com.spire.presentation.packages.sprnah.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u203C_ = recoveredValue8;
      com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
      com.spire.presentation.packages.sprjih recoveredValue10 = com.spire.presentation.packages.sprjih.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
      this.spr_u2031_ = recoveredValue10;
      return;
   }

   public sprpxg(com.spire.presentation.packages.sprjbh arg0, com.spire.presentation.packages.sprnah arg1, com.spire.presentation.packages.sprjih arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }
}
