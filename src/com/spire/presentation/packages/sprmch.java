package com.spire.presentation.packages;

public class sprmch extends sprqqe implements sprlm, spryd {
   private final int spr_u2020_;
   public static final int spr_u2026_ = 1;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 2;
   private final sprco spr_u2031_;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u2020_, this.spr_u2031_);
   }

   public sprco spr_u233B__u232E_/* $VF was: spr⌻⌮ */() {
      return this.spr_u2031_;
   }

   public static sprmch spr_u2525__u232D_/* $VF was: spr┥⌭ */(sprghh sprghh) {
      return new sprmch(2, sprghh);
   }

   

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u2020_;
   }

   public static com.spire.presentation.packages.sprmch spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmch);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmch)(null);
         } else {
            com.spire.presentation.packages.sprmch recoveredValue3 = new com.spire.presentation.packages.sprmch((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprmch)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmch recoveredValue4 = (com.spire.presentation.packages.sprmch)(arg0);
         return (com.spire.presentation.packages.sprmch)(recoveredValue4);
      }
   }

   public static sprmch spr_u2504__u232E_/* $VF was: spr┄⌮ */(sprvdh sprvdh) {
      return new sprmch(1, sprvdh);
   }

   public static sprmch spr_u2539__u232D_/* $VF was: spr┹⌭ */(sprkch sprkch) {
      return new sprmch(0, sprkch);
   }


   private sprmch(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2020_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprmch)(this)).spr_u2020_;
      switch ((int)(recoveredValue1)) {
         case 0: {
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.sprkch recoveredValue4 = com.spire.presentation.packages.sprkch.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u2031_ = recoveredValue4;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprqqe recoveredValue5 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprvdh recoveredValue6 = com.spire.presentation.packages.sprvdh.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u2031_ = recoveredValue6;
         return;
         }
         case 2: {
         com.spire.presentation.packages.sprqqe recoveredValue7 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprghh recoveredValue8 = com.spire.presentation.packages.sprghh.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
         this.spr_u2031_ = recoveredValue8;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue18 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprojn.spr_u2156__u201C_((java.lang.String)(("2--\"7*?c8+4*8&{5:/.&{"))))))))).append((int)((((com.spire.presentation.packages.sprmch)(this)).spr_u2020_)))))).toString())));
         throw recoveredValue18;
         }
      }
   }

   public sprmch(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2020_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }
}
