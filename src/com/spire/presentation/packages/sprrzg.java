package com.spire.presentation.packages;

public class sprrzg extends sprqqe implements sprlm {
   public final sprco spr_u203C_;
   public final int spr_u201D_;
   public static final int spr_u2031_ = 0;

   public static sprrzg spr_u2326__u232C_/* $VF was: spr⌦⌬ */(byte[] abyte) {
      if (abyte.length != 16) {
         throw new IllegalArgumentException(sprvfk.spr_u2156__u201C_/* $VF was: spr⅖“ */("rCpAjN>KkUj\u0006|C>\u0017("));
      }

      boolean flag = false;
      return new sprrzg(0, new sprfvg(abyte));
   }

   public sprco spr_u3027__u232B_/* $VF was: spr〧⌫ */() {
      return this.spr_u203C_;
   }

   public static com.spire.presentation.packages.sprrzg spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprrzg);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprrzg)(null);
         } else {
            com.spire.presentation.packages.sprrzg recoveredValue3 = new com.spire.presentation.packages.sprrzg((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sprrzg)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprrzg recoveredValue4 = (com.spire.presentation.packages.sprrzg)(arg0);
         return (com.spire.presentation.packages.sprrzg)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u201D_, this.spr_u203C_);
   }

   

   public static sprrzg spr_u25CF__u232B_/* $VF was: spr●⌫ */(sproug sproug) {
      return spr_u2326__u232C_/* $VF was: spr⌦⌬ */(sproug.spr_u222D__u21C6_/* $VF was: spr∭⇆ */());
   }

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u201D_;
   }


   private sprrzg(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u201D_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sprrzg)(this)).spr_u201D_;
      switch ((int)(recoveredValue1)) {
         case 0: {
         looprecoveredValue2: while (true) {
            if (0 != 0) {
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.packages.sprqqe recoveredValue3 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
               com.spire.presentation.packages.sproug recoveredValue4 = com.spire.presentation.packages.sprfvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue3));
               this.spr_u203C_ = recoveredValue4;
               return;
            }
         }
         }
         default: {
         java.lang.IllegalArgumentException recoveredValue14 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprrpja.spr_u2156__u201C_((java.lang.String)((",\u001b3\u0014)\u001c!U&\u001d*\u001c&\u0010e\u0003$\u00190\u0010e"))))))))).append((int)((((com.spire.presentation.packages.sprrzg)(this)).spr_u201D_)))))).toString())));
         throw recoveredValue14;
         }
      }
   }

   public sprrzg(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u203C_ = arg1;
      return;
   }
}
