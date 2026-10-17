package com.spire.presentation.packages;

public class sprppg extends sprqqe {
   private final int spr_u203C_;
   private final int spr_u201D_;
   private final spraye spr_u2031_;

   public static com.spire.presentation.packages.sprppg spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprppg);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprppg)(null);
         } else {
            com.spire.presentation.packages.sprppg recoveredValue3 = new com.spire.presentation.packages.sprppg((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprppg)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprppg recoveredValue4 = (com.spire.presentation.packages.sprppg)(arg0);
         return (com.spire.presentation.packages.sprppg)(recoveredValue4);
      }
   }

   public spraye spr_u2584__u2020_/* $VF was: spr▄† */() {
      return new spraye(this.spr_u2031_);
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvmx;
      sprrvm sprrvmx__local23_14 = sprrvmx = new sprrvm();
      sprrvmx__local23_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u203C_));
      sprrvmx__local23_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprktm(this.spr_u201D_));
      sprrvmx__local23_14.spr_u2153__u2502_/* $VF was: spr⅓│ */(new sprfvg(this.spr_u2031_.spr_u2018_/* $VF was: spr‘ */()));
      return new sprcen(sprrvmx__local23_14);
   }

   public int spr_u2449__u2046_/* $VF was: spr⑉⁆ */() {
      return this.spr_u201D_;
   }

   public int spr_u2444__u00AC_/* $VF was: spr⑄¬ */() {
      return this.spr_u203C_;
   }

   


   private sprppg(com.spire.presentation.packages.sprszm arg0) {
      super();
      com.spire.presentation.packages.sprco recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprktm recoveredValue1 = (com.spire.presentation.packages.sprktm)((java.lang.Object)(recoveredValue0));
      int recoveredValue2 = ((com.spire.presentation.packages.sprktm)(recoveredValue1)).spr_u2122__u232E_();
      this.spr_u203C_ = recoveredValue2;
      com.spire.presentation.packages.sprco recoveredValue3 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprktm recoveredValue4 = (com.spire.presentation.packages.sprktm)((java.lang.Object)(recoveredValue3));
      int recoveredValue5 = ((com.spire.presentation.packages.sprktm)(recoveredValue4)).spr_u2122__u232E_();
      this.spr_u201D_ = recoveredValue5;
      com.spire.presentation.packages.spraye recoveredValue10 = new com.spire.presentation.packages.spraye((byte[])((((com.spire.presentation.packages.sproug)(((com.spire.presentation.packages.sproug)((java.lang.Object)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(2)))))))).spr_u222D__u21C6_())));
      this.spr_u2031_ = recoveredValue10;
      return;
   }

   public sprppg(int arg0, int arg1, com.spire.presentation.packages.spraye arg2) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u201D_ = arg1;
      com.spire.presentation.packages.spraye recoveredValue1 = new com.spire.presentation.packages.spraye((com.spire.presentation.packages.spraye)(arg2));
      this.spr_u2031_ = recoveredValue1;
      return;
   }
}
