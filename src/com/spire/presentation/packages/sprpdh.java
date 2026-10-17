package com.spire.presentation.packages;

public class sprpdh extends sprqqe implements sprlm {
   public static final int spr_u2018_ = 0;
   public static final int spr_u2020_ = 3;
   private final sprco spr_u2026_;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 1;
   private final int spr_u2031_;

   public static com.spire.presentation.packages.sprpdh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprpdh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprpdh)(null);
         } else {
            com.spire.presentation.packages.sprpdh recoveredValue3 = new com.spire.presentation.packages.sprpdh((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprpdh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprpdh recoveredValue4 = (com.spire.presentation.packages.sprpdh)(arg0);
         return (com.spire.presentation.packages.sprpdh)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u2031_, this.spr_u2026_);
   }

   public static sprpdh spr_u250F__u232D_/* $VF was: spr┏⌭ */(sprezg sprezg) {
      return new sprpdh(1, sprezg);
   }

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u2031_;
   }

   public static sprpdh spr_u2579__u232D_/* $VF was: spr╹⌭ */(sprpyg sprpyg) {
      return new sprpdh(2, sprpyg);
   }

   public sprco spr_u258C__u232D_/* $VF was: spr▌⌭ */() {
      return this.spr_u2026_;
   }

   public static sprpdh spr_u232B__u232D_/* $VF was: spr⌫⌭ */(sprjdh sprjdh) {
      return new sprpdh(0, sprjdh);
   }

   

   public static sprpdh spr_u2153__u232D_/* $VF was: spr⅓⌭ */(sprivg sprivg) {
      return new sprpdh(3, sprivg);
   }


   private sprpdh(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2031_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprpdh)(this)).spr_u2031_;
      switch ((int)(recoveredValue1)) {
         case 0: {
         looprecoveredValue2: while (true) {
            if (!(0 != 0)) {
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.sprjdh recoveredValue4 = com.spire.presentation.packages.sprjdh.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u2026_ = recoveredValue4;
               return;
            }
            continue looprecoveredValue2;
         }
         }
         case 1: {
         com.spire.presentation.packages.sprqqe recoveredValue5 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprezg recoveredValue6 = com.spire.presentation.packages.sprezg.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u2026_ = recoveredValue6;
         return;
         }
         case 2: {
         com.spire.presentation.packages.sprqqe recoveredValue7 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprpyg recoveredValue8 = com.spire.presentation.packages.sprpyg.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
         this.spr_u2026_ = recoveredValue8;
         return;
         }
         case 3: {
         com.spire.presentation.packages.sprqqe recoveredValue9 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprivg recoveredValue10 = com.spire.presentation.packages.sprivg.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
         this.spr_u2026_ = recoveredValue10;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue20 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprdnaa.spr_u2156__u201C_((java.lang.String)(("t!k.q&yo~'r&~*=9|#h*="))))))))).append((int)((((com.spire.presentation.packages.sprpdh)(this)).spr_u2031_)))))).toString())));
         throw recoveredValue20;
         }
      }
   }

   public sprpdh(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2031_ = arg0;
      this.spr_u2026_ = arg1;
      return;
   }
}
