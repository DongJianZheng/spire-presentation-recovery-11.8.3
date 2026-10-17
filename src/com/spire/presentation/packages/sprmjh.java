package com.spire.presentation.packages;

public class sprmjh extends sprqqe implements sprlm {
   public static final int spr_u2018_ = 3;
   private final int spr_u2020_;
   private final sprco spr_u2026_;
   public static final int spr_u203C_ = 0;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 2;

   

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u2020_;
   }

   public static sprmjh spr_u00A9__u232D_/* $VF was: spr©⌭ */(sprfih sprfih) {
      return new sprmjh(2, sprfih);
   }

   public static com.spire.presentation.packages.sprmjh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprmjh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprmjh)(null);
         } else {
            com.spire.presentation.packages.sprmjh recoveredValue3 = new com.spire.presentation.packages.sprmjh((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprmjh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprmjh recoveredValue4 = (com.spire.presentation.packages.sprmjh)(arg0);
         return (com.spire.presentation.packages.sprmjh)(recoveredValue4);
      }
   }

   public sprco spr_u258D__u232D_/* $VF was: spr▍⌭ */() {
      return this.spr_u2026_;
   }

   public static sprmjh spr_u322E__u20DE__u232D_/* $VF was: spr㈮⃞⌭ */(sprzdh sprzdh) {
      return new sprmjh(3, sprzdh);
   }

   public static sprmjh spr_u2109__u232D_/* $VF was: spr℉⌭ */(sprzdh sprzdh) {
      return new sprmjh(0, sprzdh);
   }

   public static sprmjh spr_u25CD__u232D_/* $VF was: spr◍⌭ */(byte[] abyte) {
      byte b0 = 3;
      return new sprmjh(3, new sprfvg(sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte)));
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u2020_, this.spr_u2026_);
   }

   public static sprmjh spr_u322F__u20E0__u232D_/* $VF was: spr㈯⃠⌭ */(byte[] abyte) {
      boolean flag = false;
      return new sprmjh(0, new sprfvg(sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte)));
   }

   public static sprmjh spr_u244A__u232E_/* $VF was: spr⑊⌮ */(spredh spredh) {
      return new sprmjh(1, spredh);
   }


   public sprmjh(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2020_ = arg0;
      this.spr_u2026_ = arg1;
      return;
   }

   private sprmjh(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2020_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprmjh)(this)).spr_u2020_;
      switch ((int)(recoveredValue1)) {
         case 0: case 3: {
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.sprzdh recoveredValue4 = com.spire.presentation.packages.sprzdh.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u2026_ = recoveredValue4;
               return;
            }
         }
         }
         case 1: {
         com.spire.presentation.packages.sprqqe recoveredValue5 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.spredh recoveredValue6 = com.spire.presentation.packages.spredh.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u2026_ = recoveredValue6;
         return;
         }
         case 2: {
         com.spire.presentation.packages.sprqqe recoveredValue7 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprfih recoveredValue8 = com.spire.presentation.packages.sprfih.spr_u2531__u201C_((java.lang.Object)(recoveredValue7));
         this.spr_u2026_ = recoveredValue8;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue18 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sproqo.spr_u2156__u201C_((java.lang.String)(("^fAi[aS(T`XaTm\u0017~VdBm\u0017"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_())))))).toString())));
         throw recoveredValue18;
         }
      }
   }
}
