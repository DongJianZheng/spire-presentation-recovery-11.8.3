package com.spire.presentation.packages;

public class sprwhh extends sprqqe implements sprlm {
   public static final int spr_u2020_ = 2;
   private final int spr_u2026_;
   private final sprco spr_u203C_;
   public static final int spr_u201D_ = 1;
   public static final int spr_u2031_ = 0;

   public static sprwhh spr_u258D__u2339_/* $VF was: spr▍⌹ */(sproug sproug) {
      return new sprwhh(2, sproug);
   }

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u2026_;
   }

   

   public static sprwhh spr_u2527__u232E_/* $VF was: spr┧⌮ */(byte[] abyte) {
      byte b0 = 2;
      return new sprwhh(2, new sprfvg(sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte)));
   }

   public static com.spire.presentation.packages.sprwhh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprwhh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprwhh)(null);
         } else {
            com.spire.presentation.packages.sprwhh recoveredValue3 = new com.spire.presentation.packages.sprwhh((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprwhh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprwhh recoveredValue4 = (com.spire.presentation.packages.sprwhh)(arg0);
         return (com.spire.presentation.packages.sprwhh)(recoveredValue4);
      }
   }

   public static sprwhh spr_u233B__u2339_/* $VF was: spr⌻⌹ */(byte[] abyte) {
      boolean flag = false;
      return new sprwhh(0, new sprfvg(sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte)));
   }

   public sprco spr_u252F__u2339_/* $VF was: spr┯⌹ */() {
      return this.spr_u203C_;
   }

   public static sprwhh spr_u257A__u2339_/* $VF was: spr╺⌹ */(sproug sproug) {
      return new sprwhh(1, sproug);
   }

   public static sprwhh spr_u253E__u232E_/* $VF was: spr┾⌮ */(sproug sproug) {
      return new sprwhh(0, sproug);
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u2026_, this.spr_u203C_);
   }

   public static sprwhh spr_u00AC__u2339_/* $VF was: spr¬⌹ */(byte[] abyte) {
      boolean flag = true;
      return new sprwhh(1, new sprfvg(sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte)));
   }


   public sprwhh(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2026_ = arg0;
      this.spr_u203C_ = arg1;
      return;
   }

   private sprwhh(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      switch ((int)(recoveredValue0)) {
         case 0: case 1: case 2: {
         looprecoveredValue1: while (true) {
            if (0 != 0) {
               continue looprecoveredValue1;
            } else {
               int recoveredValue2 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
               this.spr_u2026_ = recoveredValue2;
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.sproug recoveredValue4 = com.spire.presentation.packages.sprfvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u203C_ = recoveredValue4;
               return;
            }
         }
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue14 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprlya.spr_u2156__u201C_((java.lang.String)(("]hBgXoP&Wn[oWc\u0014pUjAc\u0014"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_())))))).toString())));
         throw recoveredValue14;
         }
      }
   }
}
