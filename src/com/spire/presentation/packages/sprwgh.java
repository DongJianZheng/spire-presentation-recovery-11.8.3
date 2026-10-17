package com.spire.presentation.packages;

public class sprwgh extends sprqqe implements sprlm {
   public static final int spr_u2018_ = 1;
   private final int spr_u2020_;
   public static final int spr_u2026_ = 0;
   private final sprco spr_u203C_;
   public static final int spr_u201D_ = 3;
   public static final int spr_u2031_ = 2;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u2020_, this.spr_u203C_).spr_u201C_/* $VF was: spr“ */();
   }

   public static sprwgh spr_u2555__u2339_/* $VF was: spr╕⌹ */(sprteh sprteh) {
      return new sprwgh(1, sprteh);
   }

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u2020_;
   }

   public static sprwgh spr_u201D__u2339_/* $VF was: spr”⌹ */() {
      return new sprwgh(3, sprpen.spr_u2031_);
   }

   public static com.spire.presentation.packages.sprwgh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprwgh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprwgh)(null);
         } else {
            com.spire.presentation.packages.sprwgh recoveredValue3 = new com.spire.presentation.packages.sprwgh((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprwgh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprwgh recoveredValue4 = (com.spire.presentation.packages.sprwgh)(arg0);
         return (com.spire.presentation.packages.sprwgh)(recoveredValue4);
      }
   }

   public static sprwgh spr_u2538__u2339_/* $VF was: spr┸⌹ */(sprbeh sprbeh) {
      return new sprwgh(0, sprbeh);
   }

   public static sprwgh spr_u2588__u232E_/* $VF was: spr█⌮ */(sproug sproug) {
      return new sprwgh(2, sproug);
   }

   public static sprwgh spr_u251E__u2339_/* $VF was: spr┞⌹ */(byte[] abyte) {
      byte b0 = 2;
      return new sprwgh(2, new sprfvg(abyte));
   }

   public sprco spr_u258F__u2339_/* $VF was: spr▏⌹ */() {
      return this.spr_u203C_;
   }

   


   public sprwgh(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2020_ = arg0;
      this.spr_u203C_ = arg1;
      return;
   }

   private sprwgh(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2020_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprwgh)(this)).spr_u2020_;
      switch ((int)(recoveredValue1)) {
         case 0: {
         looprecoveredValue2: while (true) {
            if (!(0 != 0)) {
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.sprbeh recoveredValue4 = com.spire.presentation.packages.sprbeh.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u203C_ = recoveredValue4;
               return;
            }
            continue looprecoveredValue2;
         }
         }
         case 1: {
         com.spire.presentation.packages.sprqqe recoveredValue5 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprteh recoveredValue6 = com.spire.presentation.packages.sprteh.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u203C_ = recoveredValue6;
         return;
         }
         case 2: {
         com.spire.presentation.packages.sprqqe recoveredValue7 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sproug recoveredValue8 = com.spire.presentation.packages.sprfvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
         this.spr_u203C_ = recoveredValue8;
         return;
         }
         case 3: {
         com.spire.presentation.packages.sprqqe recoveredValue9 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprfan recoveredValue10 = com.spire.presentation.packages.sprfan.spr_u2531__u201C_((java.lang.Object)(recoveredValue9));
         this.spr_u203C_ = recoveredValue10;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue20 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprqad.spr_u2156__u201C_((java.lang.String)(("\u000eJ\u0011E\u000bM\u0003\u0004\u0004L\bM\u0004AGR\u0006H\u0012AG"))))))))).append((int)((((com.spire.presentation.packages.sprwgh)(this)).spr_u2020_)))))).toString())));
         throw recoveredValue20;
         }
      }
   }
}
