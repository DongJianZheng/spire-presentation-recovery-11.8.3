package com.spire.presentation.packages;

public class sprzeh extends sprqqe implements sprlm {
   private final int spr_u2026_;
   private final sprco spr_u203C_;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 0;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u2026_, this.spr_u203C_);
   }

   public static sprzeh spr_uFEFF__u2014__u232E_/* $VF was: spr﻿—⌮ */(sprctg sprctg) {
      return new sprzeh(0, sprctg);
   }

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u2026_;
   }

   public sprco spr_u2502__u232D_/* $VF was: spr│⌭ */() {
      return this.spr_u203C_;
   }

   public static com.spire.presentation.packages.sprzeh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprzeh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprzeh)(null);
         } else {
            com.spire.presentation.packages.sprzeh recoveredValue3 = new com.spire.presentation.packages.sprzeh((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprzeh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprzeh recoveredValue4 = (com.spire.presentation.packages.sprzeh)(arg0);
         return (com.spire.presentation.packages.sprzeh)(recoveredValue4);
      }
   }

   

   public static sprzeh spr_u2589__u232D_/* $VF was: spr▉⌭ */(sprgfh sprgfh) {
      return new sprzeh(1, sprgfh);
   }


   private sprzeh(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2026_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprzeh)(this)).spr_u2026_;
      switch ((int)(recoveredValue1)) {
         case 0: {
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.sprctg recoveredValue4 = com.spire.presentation.packages.sprctg.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u203C_ = recoveredValue4;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprqqe recoveredValue5 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprgfh recoveredValue6 = com.spire.presentation.packages.sprgfh.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u203C_ = recoveredValue6;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprznj.spr_u2156__u201C_((java.lang.String)(("dv{yaqi8npbqn}-nltx}-"))))))))).append((int)((((com.spire.presentation.packages.sprzeh)(this)).spr_u2026_)))))).toString())));
         throw recoveredValue16;
         }
      }
   }

   public sprzeh(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2026_ = arg0;
      this.spr_u203C_ = arg1;
      return;
   }
}
