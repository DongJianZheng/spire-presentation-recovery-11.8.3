package com.spire.presentation.packages;

public class sprxmh extends sprqqe implements sprlm {
   private final int spr_u2026_;
   public static final int spr_u203C_ = 0;
   private final sprco spr_u201D_;
   public static final int spr_u2031_ = 1;

   public static sprxmh spr_u2511__u232E_/* $VF was: spr┑⌮ */(sprgfh sprgfh) {
      return new sprxmh(1, sprgfh);
   }

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u2026_;
   }

   public static com.spire.presentation.packages.sprxmh spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprxmh);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprxmh)(null);
         } else {
            com.spire.presentation.packages.sprxmh recoveredValue3 = new com.spire.presentation.packages.sprxmh((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprxmh)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprxmh recoveredValue4 = (com.spire.presentation.packages.sprxmh)(arg0);
         return (com.spire.presentation.packages.sprxmh)(recoveredValue4);
      }
   }

   public static sprxmh spr_u2476__u232D_/* $VF was: spr⑶⌭ */(sprgfh sprgfh) {
      return new sprxmh(0, sprgfh);
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u2026_, this.spr_u201D_);
   }

   public sprco spr_u2544__u232D_/* $VF was: spr╄⌭ */() {
      return this.spr_u201D_;
   }

   


   private sprxmh(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u2026_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprxmh)(this)).spr_u2026_;
      switch ((int)(recoveredValue1)) {
         case 0: case 1: {
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.sprgfh recoveredValue4 = com.spire.presentation.packages.sprgfh.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u201D_ = recoveredValue4;
               return;
            }
         }
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue14 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrpja.spr_u2156__u201C_((java.lang.String)((",\u001b3\u0014)\u001c!U&\u001d*\u001c&\u0010e\u0003$\u00190\u0010e"))))))))).append((int)((((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_())))))).toString())));
         throw recoveredValue14;
         }
      }
   }

   public sprxmh(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u2026_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }
}
