package com.spire.presentation.packages;

public class sprmrm extends sprqqe {
   private final sprrdm[] spr_u2031_;

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprcen(this.spr_u2031_);
   }

   public static sprmrm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public static com.spire.presentation.packages.sprmrm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmrm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmrm)(null);
         } else {
            com.spire.presentation.packages.sprmrm recoveredValue3 = new com.spire.presentation.packages.sprmrm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprmrm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmrm recoveredValue4 = (com.spire.presentation.packages.sprmrm)(arg0);
         return (com.spire.presentation.packages.sprmrm)(recoveredValue4);
      }
   }

   

   public sprrdm[] spr_u25A1__u201D_/* $VF was: spr□” */() {
      return sprcrm.spr_u2019__u2501_/* $VF was: spr’━ */(this.spr_u2031_);
   }


   public sprmrm(com.spire.presentation.packages.sprrdm arg0) {
      super();
      com.spire.presentation.packages.sprrdm[] recoveredValue0 = new com.spire.presentation.packages.sprrdm[1];
      ((java.lang.Object[])(recoveredValue0))[0] = arg0;
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   public sprmrm(com.spire.presentation.packages.sprrdm[] arg0) {
      super();
      com.spire.presentation.packages.sprrdm[] recoveredValue0 = com.spire.presentation.packages.sprcrm.spr_u2019__u2501_((com.spire.presentation.packages.sprrdm[])(arg0));
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   private sprmrm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      com.spire.presentation.packages.sprrdm[] recoveredValue1 = new com.spire.presentation.packages.sprrdm[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
         if (recoveredValue4 == recoveredValue6) {
            return;
         } else {
            com.spire.presentation.packages.sprrdm[] recoveredValue7 = ((com.spire.presentation.packages.sprmrm)(this)).spr_u2031_;
            com.spire.presentation.packages.sprco recoveredValue8 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(recoveredValue3));
            com.spire.presentation.packages.sprrdm recoveredValue9 = com.spire.presentation.packages.sprrdm.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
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
