package com.spire.presentation.packages;

public class sprnnm extends sprqqe {
   private spridn spr_u203C_;
   private sprktm spr_u201D_;
   private sprnum spr_u2031_;

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local17_14 = sprrvmx = new sprrvm(3);
      sprrvmx__local17_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      sprrvmx__local17_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      if (this.spr_u203C_ != null) {
         sprrvmx__local17_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprkdn(false, 1, this.spr_u203C_));
      }

      return new sprqcn(sprrvmx__local17_14);
   }

   

   public sprnum spr_u233E__u222B_/* $VF was: spr⌾∫ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprnnm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprnnm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprnnm)(null);
         } else {
            com.spire.presentation.packages.sprnnm recoveredValue3 = new com.spire.presentation.packages.sprnnm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprnnm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprnnm recoveredValue4 = (com.spire.presentation.packages.sprnnm)(arg0);
         return (com.spire.presentation.packages.sprnnm)(recoveredValue4);
      }
   }

   public sprktm spr_u201D_/* $VF was: spr” */() {
      return this.spr_u201D_;
   }

   public spridn spr_u25A5__u222B_/* $VF was: spr▥∫ */() {
      return this.spr_u203C_;
   }


   public sprnnm(com.spire.presentation.packages.sprnum arg0, com.spire.presentation.packages.spridn arg1) {
      super();
      if (arg1 != null) {
         com.spire.presentation.packages.sprktm recoveredValue1 = new com.spire.presentation.packages.sprktm((long)(2L));
         this.spr_u201D_ = recoveredValue1;
         this.spr_u2031_ = arg0;
         this.spr_u203C_ = arg1;
         return;
      } else {
         com.spire.presentation.packages.sprktm recoveredValue2 = new com.spire.presentation.packages.sprktm((long)(0L));
         this.spr_u201D_ = recoveredValue2;
         this.spr_u2031_ = arg0;
         this.spr_u203C_ = arg1;
         return;
      }
   }

   private sprnnm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprktm recoveredValue1 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprnum recoveredValue3 = com.spire.presentation.packages.sprnum.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      this.spr_u2031_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue4 != 3) {
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprnvm recoveredValue6 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.spridn recoveredValue7 = com.spire.presentation.packages.spridn.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue6), (boolean)(((0 & 1) != 0)));
         this.spr_u203C_ = recoveredValue7;
         return;
      }
   }

   public sprnnm(com.spire.presentation.packages.sprnum arg0) {
      this((com.spire.presentation.packages.sprnum)(arg0), (com.spire.presentation.packages.spridn)(null));
      return;
   }
}
