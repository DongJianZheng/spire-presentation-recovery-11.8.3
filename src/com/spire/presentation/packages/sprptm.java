package com.spire.presentation.packages;

public class sprptm extends sprqqe {
   private sprikm spr_u203C_;
   private sprktm spr_u201D_;
   private sprmpm spr_u2031_;

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local17_14 = sprrvmx = new sprrvm(3);
      sprrvmx__local17_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvmx__local17_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      if (this.spr_u2031_ != null) {
         sprrvmx__local17_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      }

      return new sprcen(sprrvmx__local17_14);
   }

   public sprmpm spr_u2103__u21C6_/* $VF was: spr℃⇆ */() {
      return this.spr_u2031_;
   }

   public sprikm spr_u203C__u21AE_/* $VF was: spr‼↮ */() {
      return this.spr_u203C_;
   }

   public static com.spire.presentation.packages.sprptm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprptm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprptm)(null);
         } else {
            com.spire.presentation.packages.sprptm recoveredValue3 = new com.spire.presentation.packages.sprptm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprptm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprptm recoveredValue4 = (com.spire.presentation.packages.sprptm)(arg0);
         return (com.spire.presentation.packages.sprptm)(recoveredValue4);
      }
   }

   public sprktm spr_u2103__u222B_/* $VF was: spr℃∫ */() {
      return this.spr_u201D_;
   }

   


   public sprptm(com.spire.presentation.packages.sprktm arg0, com.spire.presentation.packages.sprikm arg1, com.spire.presentation.packages.sprmpm arg2) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }

   private sprptm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprktm recoveredValue4 = new com.spire.presentation.packages.sprktm((java.math.BigInteger)((((com.spire.presentation.packages.sprktm)((com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0)))))))).spr_u2540_())));
      this.spr_u201D_ = recoveredValue4;
      com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprikm recoveredValue6 = com.spire.presentation.packages.sprikm.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
      this.spr_u203C_ = recoveredValue6;
      int recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue7 <= 2) {
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue8 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprmpm recoveredValue9 = com.spire.presentation.packages.sprmpm.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
         this.spr_u2031_ = recoveredValue9;
         return;
      }
   }

   public sprptm(int arg0, com.spire.presentation.packages.sprikm arg1, com.spire.presentation.packages.sprmpm arg2) {
      com.spire.presentation.packages.sprktm recoveredValue2 = new com.spire.presentation.packages.sprktm((long)(((long)(arg0))));
      this((com.spire.presentation.packages.sprktm)(recoveredValue2), (com.spire.presentation.packages.sprikm)(arg1), (com.spire.presentation.packages.sprmpm)(arg2));
      return;
   }
}
