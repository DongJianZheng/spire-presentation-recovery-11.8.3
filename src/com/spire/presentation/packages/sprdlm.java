package com.spire.presentation.packages;

public class sprdlm extends sprqqe {
   private final byte[] spr_u203C_;
   private final sprddm spr_u201D_;
   private final byte[] spr_u2031_;

   

   public static com.spire.presentation.packages.sprdlm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprdlm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprdlm)(null);
         } else {
            com.spire.presentation.packages.sprdlm recoveredValue3 = new com.spire.presentation.packages.sprdlm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprdlm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprdlm recoveredValue4 = (com.spire.presentation.packages.sprdlm)(arg0);
         return (com.spire.presentation.packages.sprdlm)(recoveredValue4);
      }
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(3)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      if (this.spr_u203C_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 0, new sprfvg(this.spr_u203C_)));
      }

      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(true, 2, new sprfvg(this.spr_u2031_)));
      return new sprcen(sprrvm);
   }

   public static sprdlm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }


   public sprdlm(com.spire.presentation.packages.sprddm arg0, byte[] arg1, byte[] arg2) {
      super();
      this.spr_u201D_ = arg0;
      byte[] recoveredValue0 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg1));
      this.spr_u203C_ = recoveredValue0;
      byte[] recoveredValue1 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg2));
      this.spr_u2031_ = recoveredValue1;
      return;
   }

   public sprdlm(com.spire.presentation.packages.sprddm arg0, byte[] arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = null;
      byte[] recoveredValue0 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg1));
      this.spr_u2031_ = recoveredValue0;
      return;
   }

   private sprdlm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprddm recoveredValue1 = com.spire.presentation.packages.sprddm.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u201D_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue2 != 2) {
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprnvm recoveredValue4 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue3));
         com.spire.presentation.packages.sproug recoveredValue5 = com.spire.presentation.packages.sproug.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue4), (boolean)(((1 & 1) != 0)));
         byte[] recoveredValue6 = ((com.spire.presentation.packages.sproug)(recoveredValue5)).spr_u222D__u21C6_();
         this.spr_u203C_ = recoveredValue6;
         com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprnvm recoveredValue8 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue7));
         com.spire.presentation.packages.sproug recoveredValue9 = com.spire.presentation.packages.sproug.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue8), (boolean)(((1 & 1) != 0)));
         byte[] recoveredValue10 = ((com.spire.presentation.packages.sproug)(recoveredValue9)).spr_u222D__u21C6_();
         this.spr_u2031_ = recoveredValue10;
         return;
      } else {
         this.spr_u203C_ = null;
         com.spire.presentation.packages.sprco recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprnvm recoveredValue12 = (com.spire.presentation.packages.sprnvm)((java.lang.Object)(recoveredValue11));
         com.spire.presentation.packages.sproug recoveredValue13 = com.spire.presentation.packages.sproug.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue12), (boolean)(((1 & 1) != 0)));
         byte[] recoveredValue14 = ((com.spire.presentation.packages.sproug)(recoveredValue13)).spr_u222D__u21C6_();
         this.spr_u2031_ = recoveredValue14;
         return;
      }
   }
}
