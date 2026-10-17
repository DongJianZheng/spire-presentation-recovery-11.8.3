package com.spire.presentation.packages;

public class sprkgh extends sprqqe {
   private final sproug spr_u201D_;
   private final sprzdh spr_u2031_;

   public static com.spire.presentation.packages.sprkgh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprkgh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprkgh)(null);
         } else {
            com.spire.presentation.packages.sprkgh recoveredValue3 = new com.spire.presentation.packages.sprkgh((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprkgh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprkgh recoveredValue4 = (com.spire.presentation.packages.sprkgh)(arg0);
         return (com.spire.presentation.packages.sprkgh)(recoveredValue4);
      }
   }

   public sprzdh spr_u2023__u2339_/* $VF was: spr‣⌹ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprco[] asprco = new sprco[2];
      boolean flag = true;
      asprco[0] = this.spr_u201D_;
      asprco[1] = this.spr_u2031_;
      return sprpch.spr_u253F__u2339_/* $VF was: spr┿⌹ */(asprco);
   }

   public static sprcnh spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprcnh();
   }

   public sproug spr_u2587__u2013_/* $VF was: spr▇– */() {
      return this.spr_u201D_;
   }

   


   private sprkgh(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue4 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprsqr.spr_u2156__u201C_((java.lang.String)(("{\u001an\u0007}\u0016{\u0006>\u0011{\u0013k\u0007p\u0001{Bm\u000bd\u0007>\rxB,"))))));
         throw recoveredValue4;
      }
      java.util.Iterator recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).iterator();
      java.util.Iterator recoveredValue6 = recoveredValue5;
      java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue6)).next();
      com.spire.presentation.packages.sproug recoveredValue8 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
      this.spr_u201D_ = recoveredValue8;
      java.lang.Object recoveredValue9 = ((java.util.Iterator)(recoveredValue5)).next();
      com.spire.presentation.packages.sprzdh recoveredValue10 = com.spire.presentation.packages.sprzdh.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
      this.spr_u2031_ = recoveredValue10;
      return;
   }

   public sprkgh(com.spire.presentation.packages.sproug arg0, com.spire.presentation.packages.sprzdh arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
