package com.spire.presentation.packages;

public class sprbkh extends sprqqe implements sprlm {
   private final int spr_u203C_;
   private final sprco spr_u201D_;
   public static final int spr_u2031_ = 0;

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u203C_;
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u203C_, this.spr_u201D_);
   }

   public static sprbkh spr_u21A0__u232D_/* $VF was: spr↠⌭ */(sprkgh sprkgh) {
      return new sprbkh(0, sprkgh);
   }

   public static com.spire.presentation.packages.sprbkh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprbkh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprbkh)(null);
         } else {
            com.spire.presentation.packages.sprbkh recoveredValue3 = new com.spire.presentation.packages.sprbkh((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprbkh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprbkh recoveredValue4 = (com.spire.presentation.packages.sprbkh)(arg0);
         return (com.spire.presentation.packages.sprbkh)(recoveredValue4);
      }
   }

   public sprco spr_u2019__u232E_/* $VF was: spr’⌮ */() {
      return this.spr_u201D_;
   }


   public sprbkh(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   private sprbkh(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u203C_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprbkh)(this)).spr_u203C_;
      switch ((int)(recoveredValue1)) {
         case 0: {
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.sprkgh recoveredValue4 = com.spire.presentation.packages.sprkgh.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u201D_ = recoveredValue4;
               return;
            }
         }
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue14 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjre.spr_u2156__u201C_((java.lang.String)(("v%i*s\"{k|#p\"|.?=~'j.?"))))))))).append((int)((((com.spire.presentation.packages.sprbkh)(this)).spr_u203C_)))))).toString())));
         throw recoveredValue14;
         }
      }
   }
}
