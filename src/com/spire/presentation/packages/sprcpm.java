package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprcpm extends sprqqe {
   public BigInteger spr_u2026_;
   private static final BigInteger spr_u203C_ = BigInteger.valueOf(1L);
   public byte[] spr_u201D_;
   public sprdim spr_u2031_;

   public BigInteger spr_u25A7__u2030_/* $VF was: spr▧‰ */() {
      return this.spr_u2026_;
   }

   public byte[] spr_u2501__u2031_/* $VF was: spr━‱ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u201D_);
   }

   

   public sprdim spr_u2444_/* $VF was: spr⑄ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local32_14 = sprrvmx = new sprrvm(3);
      sprrvmx__local32_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvmx__local32_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u201D_));
      if (!this.spr_u2026_.equals(spr_u203C_)) {
         sprrvmx__local32_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u2026_));
      }

      return new sprcen(sprrvmx__local32_14);
   }

   public static com.spire.presentation.packages.sprcpm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprcpm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprcpm)(null);
         } else {
            com.spire.presentation.packages.sprcpm recoveredValue3 = new com.spire.presentation.packages.sprcpm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprcpm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprcpm recoveredValue4 = (com.spire.presentation.packages.sprcpm)(arg0);
         return (com.spire.presentation.packages.sprcpm)(recoveredValue4);
      }
   }


   public sprcpm(com.spire.presentation.packages.sprdim arg0, byte[] arg1, int arg2) {
      super();
      this.spr_u2031_ = arg0;
      byte[] recoveredValue0 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg1));
      this.spr_u201D_ = recoveredValue0;
      long recoveredValue1 = (long)(arg2);
      java.math.BigInteger recoveredValue2 = java.math.BigInteger.valueOf((long)(recoveredValue1));
      this.spr_u2026_ = recoveredValue2;
      return;
   }

   private sprcpm(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprdim recoveredValue1 = com.spire.presentation.packages.sprdim.spr_u2531__u201C_((java.lang.Object)(recoveredValue0));
      this.spr_u2031_ = recoveredValue1;
      com.spire.presentation.packages.sprco recoveredValue2 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sproug recoveredValue3 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
      byte[] recoveredValue4 = ((com.spire.presentation.packages.sproug)(recoveredValue3)).spr_u222D__u21C6_();
      byte[] recoveredValue5 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(recoveredValue4));
      this.spr_u201D_ = recoveredValue5;
      int recoveredValue6 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (recoveredValue6 != 3) {
         java.math.BigInteger recoveredValue7 = com.spire.presentation.packages.sprcpm.spr_u203C_;
         this.spr_u2026_ = recoveredValue7;
         return;
      } else {
         com.spire.presentation.packages.sprco recoveredValue8 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sprktm recoveredValue9 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue8));
         java.math.BigInteger recoveredValue10 = ((com.spire.presentation.packages.sprktm)(recoveredValue9)).spr_u2540_();
         this.spr_u2026_ = recoveredValue10;
         return;
      }
   }
}
