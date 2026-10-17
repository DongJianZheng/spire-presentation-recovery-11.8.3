package com.spire.presentation.packages;

public class sprglm extends sprqqe {
   public sprddm spr_u203C_;
   public sprdye spr_u201D_;
   public sprszm spr_u2031_;

   

   public static sprglm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public static com.spire.presentation.packages.sprglm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprglm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprglm)(null);
         } else {
            com.spire.presentation.packages.sprglm recoveredValue3 = new com.spire.presentation.packages.sprglm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprglm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprglm recoveredValue4 = (com.spire.presentation.packages.sprglm)(arg0);
         return (com.spire.presentation.packages.sprglm)(recoveredValue4);
      }
   }

   public sprszm spr_u2529__u2031_/* $VF was: spr┩‱ */() {
      return this.spr_u2031_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local38_14 = sprrvmx = new sprrvm(3);
      sprrvmx__local38_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u203C_);
      sprrvmx__local38_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      if (this.spr_u2031_ != null) {
         sprrvmx__local38_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 0, this.spr_u2031_));
      }

      return new sprcen(sprrvmx__local38_14);
   }

   public sprddm spr_u2518__u203B_/* $VF was: spr┘※ */() {
      return this.spr_u203C_;
   }

   public sprdye spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u201D_;
   }


   public sprglm(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprdye arg1) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   public sprglm(com.spire.presentation.packages.sprddm arg0, com.spire.presentation.packages.sprdye arg1, com.spire.presentation.packages.sprszm arg2) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u2031_ = arg2;
      return;
   }

   private sprglm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprddm recoveredValue1 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u203C_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprdye recoveredValue3 = (com.spire.presentation.packages.sprdye)((java.lang.Object)(recoveredValue2));
      this.spr_u201D_ = recoveredValue3;
      int recoveredValue4 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue4 != 3) {
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprnvm recoveredValue6 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue5));
         com.spire.presentation.packages.sprszm recoveredValue7 = com.spire.presentation.packages.sprszm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue6), (boolean)(((1 & 1) != 0)));
         this.spr_u2031_ = recoveredValue7;
         return;
      }
   }
}
