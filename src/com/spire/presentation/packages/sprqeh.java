package com.spire.presentation.packages;

public class sprqeh extends sprqqe implements sprlm {
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 1;
   private final sprco spr_u201D_;
   private final int spr_u2031_;

   

   public sprco spr_u2542__u232E_/* $VF was: spr╂⌮ */() {
      return this.spr_u201D_;
   }

   public static sprqeh spr_u2506__u2339_/* $VF was: spr┆⌹ */(sprudh sprudh) {
      return new sprqeh(1, sprudh);
   }

   public static sprqeh spr_u3027__u232E_/* $VF was: spr〧⌮ */(sprogh sprogh) {
      return new sprqeh(0, sprogh);
   }

   public static com.spire.presentation.packages.sprqeh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprqeh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprqeh)(null);
         } else {
            com.spire.presentation.packages.sprqeh recoveredValue3 = new com.spire.presentation.packages.sprqeh((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprqeh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprqeh recoveredValue4 = (com.spire.presentation.packages.sprqeh)(arg0);
         return (com.spire.presentation.packages.sprqeh)(recoveredValue4);
      }
   }

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u2031_, this.spr_u201D_);
   }


   private sprqeh(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2031_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprqeh)(this)).spr_u2031_;
      switch ((int)(recoveredValue1)) {
         case 0: {
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.sprogh recoveredValue4 = com.spire.presentation.packages.sprogh.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u201D_ = recoveredValue4;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprqqe recoveredValue5 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprudh recoveredValue6 = com.spire.presentation.packages.sprudh.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u201D_ = recoveredValue6;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprjnn.spr_u2156__u201C_((java.lang.String)(("\u00131\f>\u00166\u001e\u007f\u00197\u00156\u0019:Z)\u001b3\u000f:Z"))))))))).append((int)((((com.spire.presentation.packages.sprqeh)(this)).spr_u2031_)))))).toString())));
         throw recoveredValue16;
         }
      }
   }

   public sprqeh(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
