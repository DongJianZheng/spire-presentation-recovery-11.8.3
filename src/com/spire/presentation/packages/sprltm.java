package com.spire.presentation.packages;

public class sprltm extends sprqqe {
   private final sprrqm[] spr_u2031_;

   public static sprltm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public static com.spire.presentation.packages.sprltm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprltm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprltm)(null);
         } else {
            com.spire.presentation.packages.sprltm recoveredValue3 = new com.spire.presentation.packages.sprltm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprltm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprltm recoveredValue4 = (com.spire.presentation.packages.sprltm)(arg0);
         return (com.spire.presentation.packages.sprltm)(recoveredValue4);
      }
   }

   

   

   public sprrqm[] spr_u00AE__u2501_/* $VF was: spr®━ */() {
      return sprdom.spr_u2022__u2501_/* $VF was: spr•━ */(this.spr_u2031_);
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprcen(this.spr_u2031_);
   }

   public int spr_u2339_/* $VF was: spr⌹ */() {
      return this.spr_u2031_.length;
   }


   public sprltm(com.spire.presentation.packages.sprrqm arg0) {
      super();
      com.spire.presentation.packages.sprrqm[] recoveredValue0 = new com.spire.presentation.packages.sprrqm[1];
      ((java.lang.Object[])(recoveredValue0))[0] = arg0;
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   public sprltm(com.spire.presentation.packages.sprrqm[] arg0) {
      super();
      com.spire.presentation.packages.sprrqm[] recoveredValue0 = com.spire.presentation.packages.sprdom.spr_u2022__u2501_((com.spire.presentation.packages.sprrqm[])(arg0));
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   private sprltm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprrqm[] recoveredValue1 = new com.spire.presentation.packages.sprrqm[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue4 == recoveredValue6) {
            return;
         } else {
            com.spire.presentation.packages.sprrqm[] recoveredValue7 = ((com.spire.presentation.packages.sprltm)(this)).spr_u2031_;
            com.spire.presentation.packages.sprco recoveredValue8 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue3));
            com.spire.presentation.packages.sprrqm recoveredValue9 = com.spire.presentation.packages.sprrqm.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
            int recoveredValue10 = recoveredValue3 + (1);
            ((java.lang.Object[])(recoveredValue7))[recoveredValue3] = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue3 = recoveredValue11;
            recoveredValue4 = recoveredValue12;
            continue looprecoveredValue5;
         }
      }
   }
}
