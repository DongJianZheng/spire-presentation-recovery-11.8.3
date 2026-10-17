package com.spire.presentation.packages;

public class sprjeh extends sprqqe implements sprlm {
   private final sprco spr_u2026_;
   public static final int spr_u203C_ = 0;
   private final int spr_u201D_;
   public static final int spr_u2031_ = 1;

   public static com.spire.presentation.packages.sprjeh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprjeh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprjeh)(null);
         } else {
            com.spire.presentation.packages.sprjeh recoveredValue3 = new com.spire.presentation.packages.sprjeh((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprjeh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprjeh recoveredValue4 = (com.spire.presentation.packages.sprjeh)(arg0);
         return (com.spire.presentation.packages.sprjeh)(recoveredValue4);
      }
   }

   public static sprjeh spr_u2557__u232E_/* $VF was: spr╗⌮ */(spruih spruih) {
      return new sprjeh(0, spruih);
   }

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u201D_;
   }

   

   public static sprjeh spr_u232B__u2339_/* $VF was: spr⌫⌹ */(spruih spruih) {
      return new sprjeh(1, spruih);
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u201D_, this.spr_u2026_);
   }

   public sprco spr_u215D__u232E_/* $VF was: spr⅝⌮ */() {
      return this.spr_u2026_;
   }


   public sprjeh(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2026_ = arg1;
      return;
   }

   private sprjeh(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u201D_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      switch ((int)(recoveredValue1)) {
         case 0: case 1: {
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.spruih recoveredValue4 = com.spire.presentation.packages.spruih.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u2026_ = recoveredValue4;
               return;
            }
         }
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue14 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.spratc.spr_u2156__u201C_((java.lang.String)(("5\u000f*\u00000\b8A?\t3\b?\u0004|\u0017=\r)\u0004|"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_())))))).toString())));
         throw recoveredValue14;
         }
      }
   }
}
