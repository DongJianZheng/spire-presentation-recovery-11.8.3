package com.spire.presentation.packages;

public class sprctg extends sprqqe implements sprlm {
   private final sprco spr_u2020_;
   private final int spr_u2026_;
   public static final int spr_u203C_ = 2;
   public static final int spr_u201D_ = 0;
   public static final int spr_u2031_ = 1;

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u2026_, this.spr_u2020_);
   }

   public static sprqbh spr_u244A__u232C_/* $VF was: spr⑊⌬ */() {
      return new sprqbh();
   }

   public sprco spr_u2506__u232D_/* $VF was: spr┆⌭ */() {
      return this.spr_u2020_;
   }

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u2026_;
   }

   public static com.spire.presentation.packages.sprctg spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprctg);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprctg)(null);
         } else {
            com.spire.presentation.packages.sprctg recoveredValue3 = new com.spire.presentation.packages.sprctg((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprctg)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprctg recoveredValue4 = (com.spire.presentation.packages.sprctg)(arg0);
         return (com.spire.presentation.packages.sprctg)(recoveredValue4);
      }
   }

   public static sprctg spr_u222C__u232E_/* $VF was: spr∬⌮ */(sprgfh sprgfh) {
      return new sprctg(0, sprgfh);
   }

   public static sprctg spr_u2042__u232D_/* $VF was: spr⁂⌭ */(sprdlh sprdlh) {
      return new sprctg(2, sprdlh);
   }

   

   public static sprctg spr_u2339__u232D_/* $VF was: spr⌹⌭ */(sprgfh sprgfh) {
      return new sprctg(1, sprgfh);
   }


   public sprctg(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2026_ = arg0;
      this.spr_u2020_ = arg1;
      return;
   }

   private sprctg(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2026_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprctg)(this)).spr_u2026_;
      switch ((int)(recoveredValue1)) {
         case 0: case 1: {
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.sprgfh recoveredValue4 = com.spire.presentation.packages.sprgfh.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u2020_ = recoveredValue4;
               return;
            }
         }
         }
         case 2: {
         com.spire.presentation.packages.sprqqe recoveredValue5 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sprdlh recoveredValue6 = com.spire.presentation.packages.sprdlh.spr_u2531__u201C_((java.lang.Object)(recoveredValue5));
         this.spr_u2020_ = recoveredValue6;
         return;
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue16 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprehea.spr_u2156__u201C_((java.lang.String)(("a\n~\u0005d\rlDk\fg\rk\u0001(\u0012i\b}\u0001("))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_())))))).toString())));
         throw recoveredValue16;
         }
      }
   }
}
