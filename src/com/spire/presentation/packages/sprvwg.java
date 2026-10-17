package com.spire.presentation.packages;

public class sprvwg extends sprqqe implements sprlm {
   private final int spr_u2020_;
   public static final int spr_u2026_ = 0;
   public static final int spr_u203C_ = 1;
   private final sprco spr_u201D_;
   public static final int spr_u2031_ = 2;

   

   public static sprvwg spr_u2501__u232E_/* $VF was: spr━⌮ */(sprwih sprwih) {
      return new sprvwg(0, sprwih);
   }

   public static sprvwg spr_u2102__u232D_/* $VF was: sprℂ⌭ */(sprwih sprwih) {
      return new sprvwg(1, sprwih);
   }

   public static sprvwg spr_u2500__u232D_/* $VF was: spr─⌭ */(sprfkh sprfkh) {
      return new sprvwg(2, sprfkh);
   }

   public sprco spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u201D_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u2020_, this.spr_u201D_);
   }

   public static com.spire.presentation.packages.sprvwg spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprvwg);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprvwg)(null);
         } else {
            com.spire.presentation.packages.sprvwg recoveredValue3 = new com.spire.presentation.packages.sprvwg((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprvwg)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprvwg recoveredValue4 = (com.spire.presentation.packages.sprvwg)(arg0);
         return (com.spire.presentation.packages.sprvwg)(recoveredValue4);
      }
   }

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u2020_;
   }


   public sprvwg(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2020_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   private sprvwg(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2020_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprvwg)(this)).spr_u2020_;
      switch ((int)(recoveredValue1)) {
         case 0: case 1: {
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.sprwih recoveredValue4 = com.spire.presentation.packages.sprwih.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u201D_ = recoveredValue4;
               return;
            }
         }
         }
         case 2: {
         com.spire.presentation.packages.sprqqe recoveredValue5 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprfkh recoveredValue6 = com.spire.presentation.packages.sprfkh.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u201D_ = recoveredValue6;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprveda.spr_u2156__u201C_((java.lang.String)(("\tI\u0016F\fN\u0004\u0007\u0003O\u000fN\u0003B@Q\u0001K\u0015B@"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_())))))).toString())));
         throw recoveredValue16;
         }
      }
   }
}
