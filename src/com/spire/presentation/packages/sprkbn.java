package com.spire.presentation.packages;

public class sprkbn extends sprqqe {
   private final sprllm spr_u201D_;
   private final sprndm[] spr_u2031_;

   public static com.spire.presentation.packages.sprkbn spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprkbn);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprkbn)(null);
         } else {
            com.spire.presentation.packages.sprkbn recoveredValue3 = new com.spire.presentation.packages.sprkbn((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprkbn)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprkbn recoveredValue4 = (com.spire.presentation.packages.sprkbn)(arg0);
         return (com.spire.presentation.packages.sprkbn)(recoveredValue4);
      }
   }

   public sprndm[] spr_u2586__u2031_/* $VF was: spr▆‱ */() {
      sprndm[] asprndm1 = new sprndm[this.spr_u2031_.length];
      boolean flag = true;
      sprndm[] asprndm = asprndm1;
      System.arraycopy(this.spr_u2031_, 0, asprndm, 0, this.spr_u2031_.length);
      return asprndm;
   }

   

   public sprllm spr_u25A5__u2501_/* $VF was: spr▥━ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(2)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprcen(this.spr_u2031_));
      return new sprcen(sprrvm);
   }


   private sprkbn(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprllm recoveredValue1 = com.spire.presentation.packages.sprllm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprszm recoveredValue3 = com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprszm recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprszm)(recoveredValue3)).spr_u2339_();
      com.spire.presentation.packages.sprndm[] recoveredValue6 = new com.spire.presentation.packages.sprndm[recoveredValue5];
      this.spr_u2031_ = recoveredValue6;
      int recoveredValue7 = 0;
      int recoveredValue8 = (int)(recoveredValue7);
      int recoveredValue9 = (int)(0);
      looprecoveredValue10: while (true) {
         com.spire.presentation.packages.sprndm[] recoveredValue11 = ((com.spire.presentation.packages.sprkbn)(this)).spr_u2031_;
         int recoveredValue12 = recoveredValue11.length;
         if (recoveredValue9 == recoveredValue12) {
            return;
         } else {
            com.spire.presentation.packages.sprndm[] recoveredValue13 = ((com.spire.presentation.packages.sprkbn)(this)).spr_u2031_;
            com.spire.presentation.packages.sprco recoveredValue14 = ((com.spire.presentation.packages.sprszm)(recoveredValue4)).spr_u2026__u222B_((int)(recoveredValue8));
            com.spire.presentation.packages.sprndm recoveredValue15 = com.spire.presentation.packages.sprndm.spr_u2531__u201C_((java.lang.Object)(recoveredValue14));
            int recoveredValue16 = recoveredValue8 + (1);
            ((java.lang.Object[])(recoveredValue13))[recoveredValue8] = recoveredValue15;
            int recoveredValue17 = (int)(recoveredValue16);
            int recoveredValue18 = (int)(recoveredValue16);
            recoveredValue8 = recoveredValue17;
            recoveredValue9 = recoveredValue18;
            continue looprecoveredValue10;
         }
      }
   }

   public sprkbn(com.spire.presentation.packages.sprllm arg0, com.spire.presentation.packages.sprndm[] arg1) {
      super();
      this.spr_u201D_ = arg0;
      int recoveredValue0 = arg1.length;
      com.spire.presentation.packages.sprndm[] recoveredValue1 = new com.spire.presentation.packages.sprndm[recoveredValue0];
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprndm[] recoveredValue2 = ((com.spire.presentation.packages.sprkbn)(this)).spr_u2031_;
      int recoveredValue3 = arg1.length;
      java.lang.System.arraycopy((java.lang.Object)(arg1), (int)(0), (java.lang.Object)(recoveredValue2), (int)(0), (int)(recoveredValue3));
      return;
   }
}
