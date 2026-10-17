package com.spire.presentation.packages;

public class sprxeh extends sprqqe implements sprlm {
   private final int spr_u2026_;
   private final sprco spr_u203C_;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 0;

   public static sprxeh spr_u2022__u232D_/* $VF was: spr•⌭ */() {
      return new sprxeh(1, sprpen.spr_u2031_);
   }

   public static sprxeh spr_u215B__u232D_/* $VF was: spr⅛⌭ */(spryrg spryrg) {
      return new sprxeh(0, spryrg);
   }

   

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u2026_, this.spr_u203C_);
   }

   public sprco spr_u250B__u232D_/* $VF was: spr┋⌭ */() {
      return this.spr_u203C_;
   }

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u2026_;
   }

   public static com.spire.presentation.packages.sprxeh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxeh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxeh)(null);
         } else {
            com.spire.presentation.packages.sprxeh recoveredValue3 = new com.spire.presentation.packages.sprxeh((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprxeh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxeh recoveredValue4 = (com.spire.presentation.packages.sprxeh)(arg0);
         return (com.spire.presentation.packages.sprxeh)(recoveredValue4);
      }
   }


   public sprxeh(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u203C_ = arg1;
      this.spr_u2026_ = arg0;
      return;
   }

   private sprxeh(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2026_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprxeh)(this)).spr_u2026_;
      switch ((int)(recoveredValue1)) {
         case 0: {
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.spryrg recoveredValue4 = com.spire.presentation.packages.spryrg.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u203C_ = recoveredValue4;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprqqe recoveredValue5 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprfan recoveredValue6 = com.spire.presentation.packages.sprfan.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u203C_ = recoveredValue6;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sproxc.spr_u2156__u201C_((java.lang.String)(("\u001eF\u0001I\u001bA\u0013\b\u0014@\u0018A\u0014MW^\u0016D\u0002MW"))))))))).append((int)((((com.spire.presentation.packages.sprxeh)(this)).spr_u2026_)))))).toString())));
         throw recoveredValue16;
         }
      }
   }
}
