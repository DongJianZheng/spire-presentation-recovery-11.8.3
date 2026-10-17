package com.spire.presentation.packages;

public class sprgmh extends sprqqe implements sprlm {
   public static final int spr_u2020_ = 1;
   private final sprco spr_u2026_;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 2;
   private final int spr_u2031_;

   public static com.spire.presentation.packages.sprgmh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprgmh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprgmh)(null);
         } else {
            com.spire.presentation.packages.sprgmh recoveredValue3 = new com.spire.presentation.packages.sprgmh((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprgmh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprgmh recoveredValue4 = (com.spire.presentation.packages.sprgmh)(arg0);
         return (com.spire.presentation.packages.sprgmh)(recoveredValue4);
      }
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u2031_, this.spr_u2026_);
   }

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u2031_;
   }

   public boolean spr_u00A7__u232E_/* $VF was: spr§⌮ */() {
      return this.spr_u2031_ == 1;
   }

   public static sprgmh spr_u2031__u232E_/* $VF was: spr‱⌮ */(sprjch sprjch) {
      return new sprgmh(1, sprjch);
   }

   public static sprgmh spr_u2513__u232D_/* $VF was: spr┓⌭ */(sprjfh sprjfh) {
      return new sprgmh(2, sprjfh);
   }

   public sprco spr_u258A__u232D_/* $VF was: spr▊⌭ */() {
      return this.spr_u2026_;
   }

   public static sprgmh spr_u21C6__u232D_/* $VF was: spr⇆⌭ */(sprjfh sprjfh) {
      return new sprgmh(0, sprjfh);
   }


   public sprgmh(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u2026_ = arg1;
      return;
   }

   private sprgmh(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2031_ = recoveredValue0;
      com.spire.presentation.packages.sprqqe recoveredValue1 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
      com.spire.presentation.packages.sprqqe recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprgmh)(this)).spr_u2031_;
      switch ((int)(recoveredValue3)) {
         case 0: case 2: {
         looprecoveredValue4: while (true) {
            if (0 != 0) {
               continue looprecoveredValue4;
            } else {
               com.spire.presentation.packages.sprjfh recoveredValue5 = com.spire.presentation.packages.sprjfh.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
               this.spr_u2026_ = recoveredValue5;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprjch recoveredValue6 = com.spire.presentation.packages.sprjch.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
         this.spr_u2026_ = recoveredValue6;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sproen.spr_u2156__u201C_((java.lang.String)(("Y|Fs\\{T2Sz_{Sw\u0010dQ~Ew\u0010"))))))))).append((int)((((com.spire.presentation.packages.sprgmh)(this)).spr_u2031_)))))).toString())));
         throw recoveredValue16;
         }
      }
   }
}
