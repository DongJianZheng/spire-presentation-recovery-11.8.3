package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprfkm extends sprqqe {
   public sproug spr_u201D_;
   public sprktm spr_u2031_;

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      if (this.spr_u2031_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      }

      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }

   

   public BigInteger spr_u253E__u21C7_/* $VF was: spr┾⇇ */() {
      return this.spr_u2031_ == null ? null : this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
   }

   public static com.spire.presentation.packages.sprfkm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprfkm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprfkm)(null);
         } else {
            com.spire.presentation.packages.sprfkm recoveredValue3 = new com.spire.presentation.packages.sprfkm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprfkm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprfkm recoveredValue4 = (com.spire.presentation.packages.sprfkm)(arg0);
         return (com.spire.presentation.packages.sprfkm)(recoveredValue4);
      }
   }

   public byte[] spr_u252A_/* $VF was: spr┪ */() {
      return this.spr_u201D_.spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }


   public sprfkm(byte[] arg0) {
      super();
      this.spr_u2031_ = null;
      com.spire.presentation.packages.sprfvg recoveredValue1 = new com.spire.presentation.packages.sprfvg((byte[])(arg0));
      this.spr_u201D_ = recoveredValue1;
      return;
   }

   public sprfkm(int arg0, byte[] arg1) {
      super();
      com.spire.presentation.packages.sprktm recoveredValue2 = new com.spire.presentation.packages.sprktm((long)(((long)(arg0))));
      this.spr_u2031_ = recoveredValue2;
      com.spire.presentation.packages.sprfvg recoveredValue4 = new com.spire.presentation.packages.sprfvg((byte[])(arg1));
      this.spr_u201D_ = recoveredValue4;
      return;
   }

   private sprfkm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue0 != 1) {
         com.spire.presentation.packages.sprco recoveredValue1 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprktm recoveredValue2 = (com.spire.presentation.packages.sprktm)((java.lang.Object)(recoveredValue1));
         this.spr_u2031_ = recoveredValue2;
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sproug recoveredValue4 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue3));
         this.spr_u201D_ = recoveredValue4;
         return;
      } else {
         this.spr_u2031_ = null;
         com.spire.presentation.packages.sprco recoveredValue5 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sproug recoveredValue6 = (com.spire.presentation.packages.sproug)((java.lang.Object)(recoveredValue5));
         this.spr_u201D_ = recoveredValue6;
         return;
      }
   }
}
