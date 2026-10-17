package com.spire.presentation.packages;

public class sprudh extends sprqqe implements sprlm {
   private final int spr_u2026_;
   public static final int spr_u203C_ = 1;
   public static final int spr_u201D_ = 0;
   private final sprco spr_u2031_;

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u2026_;
   }

   public static sprudh spr_u232D__u2339_/* $VF was: spr⌭⌹ */(sprjfh sprjfh) {
      return new sprudh(0, sprjfh);
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u2026_, this.spr_u2031_);
   }

   

   public static sprudh spr_u232E__u2339_/* $VF was: spr⌮⌹ */(sprqgh sprqgh) {
      return new sprudh(1, sprqgh);
   }

   public static com.spire.presentation.packages.sprudh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprudh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprudh)(null);
         } else {
            com.spire.presentation.packages.sprudh recoveredValue3 = new com.spire.presentation.packages.sprudh((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprudh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprudh recoveredValue4 = (com.spire.presentation.packages.sprudh)(arg0);
         return (com.spire.presentation.packages.sprudh)(recoveredValue4);
      }
   }

   public sprco spr_u21A0__u2339_/* $VF was: spr↠⌹ */() {
      return this.spr_u2031_;
   }


   private sprudh(com.spire.presentation.packages.sprnvm arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      com.spire.presentation.packages.sprqqe recoveredValue1 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
      this((int)(recoveredValue0), (com.spire.presentation.packages.sprco)(recoveredValue1));
      return;
   }

   public sprudh(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2026_ = arg0;
      switch ((int)(arg0)) {
         case 0: {
         looprecoveredValue0: while (true) {
            if (0 != 0) {
               continue looprecoveredValue0;
            } else {
               com.spire.presentation.packages.sprjfh recoveredValue1 = com.spire.presentation.packages.sprjfh.spr_u2531__u201C_((java.lang.Object)(arg1));
               this.spr_u2031_ = recoveredValue1;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprqgh recoveredValue2 = com.spire.presentation.packages.sprqgh.spr_u2531__u201C_((java.lang.Object)(arg1));
         this.spr_u2031_ = recoveredValue2;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprtkk.spr_u2156__u201C_((java.lang.String)(("\u0003[\u001cT\u0006\\\u000e\u0015\t]\u0005\\\tPJC\u000bY\u001fPJ"))))))))).append((int)(arg0))))).toString())));
         throw recoveredValue11;
         }
      }
   }
}
