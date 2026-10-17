package com.spire.presentation.packages;

public class sprvrm extends sprqqe {
   private final byte[] spr_u203C_;
   private final sprvhm spr_u201D_;
   private final sprlem spr_u2031_;

   public static com.spire.presentation.packages.sprvrm spr_u250B__u222D_(com.spire.presentation.packages.sprnvm arg0, boolean arg1) {
      com.spire.presentation.packages.sprvrm recoveredValue2 = new com.spire.presentation.packages.sprvrm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(arg0), (boolean)(arg1)))));
      return (com.spire.presentation.packages.sprvrm)(recoveredValue2);
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm;
      (sprrvm = new sprrvm(3)).spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      if (this.spr_u201D_ != null) {
         sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprycn(false, 0, this.spr_u201D_));
      }

      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u203C_));
      return new sprcen(sprrvm);
   }

   public sprlem spr_u2153__u21C6_/* $VF was: spr⅓⇆ */() {
      return this.spr_u2031_;
   }

   public static com.spire.presentation.packages.sprvrm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprvrm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprvrm)(null);
         } else {
            com.spire.presentation.packages.sprvrm recoveredValue3 = new com.spire.presentation.packages.sprvrm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprvrm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprvrm recoveredValue4 = (com.spire.presentation.packages.sprvrm)(arg0);
         return (com.spire.presentation.packages.sprvrm)(recoveredValue4);
      }
   }

   public sprvhm spr_u2541__uFEFF__u2014_/* $VF was: spr╁﻿— */() {
      return this.spr_u201D_;
   }

   public byte[] spr_u2525__u2500_/* $VF was: spr┥─ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }


   public sprvrm(com.spire.presentation.packages.sprlem arg0, com.spire.presentation.packages.sprvhm arg1, byte[] arg2) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      byte[] recoveredValue0 = com.spire.presentation.packages.sproze.spr_u2592__u201D_((byte[])(arg2));
      this.spr_u203C_ = recoveredValue0;
      return;
   }

   private sprvrm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 != 2)) {
         com.spire.presentation.packages.sprco recoveredValue1 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprlem recoveredValue2 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue1));
         this.spr_u2031_ = recoveredValue2;
         com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sproug recoveredValue4 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sproug)(recoveredValue4)).spr_u222D__u21C6_();
         this.spr_u203C_ = recoveredValue5;
         this.spr_u201D_ = null;
         return;
      }
      int recoveredValue6 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue6 != 3)) {
         com.spire.presentation.packages.sprco recoveredValue7 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
         com.spire.presentation.packages.sprlem recoveredValue8 = com.spire.presentation.packages.sprlem.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
         this.spr_u2031_ = recoveredValue8;
         com.spire.presentation.packages.sprco recoveredValue9 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
         com.spire.presentation.packages.sprnvm recoveredValue10 = com.spire.presentation.packages.sprnvm.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
         com.spire.presentation.packages.sprvhm recoveredValue11 = com.spire.presentation.packages.sprvhm.spr_u250B__u222D_((com.spire.presentation.packages.sprnvm)(recoveredValue10), (boolean)(((0 & 1) != 0)));
         this.spr_u201D_ = recoveredValue11;
         com.spire.presentation.packages.sprco recoveredValue12 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2));
         com.spire.presentation.packages.sproug recoveredValue13 = com.spire.presentation.packages.sproug.spr_u2531__u201C_((java.lang.Object)(recoveredValue12));
         byte[] recoveredValue14 = ((com.spire.presentation.packages.sproug)(recoveredValue13)).spr_u222D__u21C6_();
         this.spr_u203C_ = recoveredValue14;
         return;
      }
      java.lang.IllegalArgumentException recoveredValue24 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprfxd.spr_u2156__u201C_((java.lang.String)(("lYrYv@w\u0017jRhB|YzR9[|Y~Cq\r9"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
      throw recoveredValue24;
   }
}
