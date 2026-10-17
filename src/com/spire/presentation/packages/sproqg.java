package com.spire.presentation.packages;

public class sproqg extends sprqqe implements sprlm {
   private final int spr_u203C_;
   public static final int spr_u201D_ = 0;
   private final sprco spr_u2031_;

   public int spr_u2530__u232C_/* $VF was: spr┰⌬ */() {
      return this.spr_u203C_;
   }

   

   public static sproqg spr_u2546__u232D_/* $VF was: spr╆⌭ */(byte[] abyte) {
      boolean flag = false;
      return new sproqg(0, new sprfvg(abyte));
   }

   public static com.spire.presentation.packages.sproqg spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sproqg);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sproqg)(null);
         } else {
            com.spire.presentation.packages.sproqg recoveredValue3 = new com.spire.presentation.packages.sproqg((com.spire.presentation.packages.sprnvm)((com.spire.presentation.packages.sprnvm.spr_u233E__u224B_((java.lang.Object)(arg0), (int)(128)))));
            return (com.spire.presentation.packages.sproqg)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sproqg recoveredValue4 = (com.spire.presentation.packages.sproqg)(arg0);
         return (com.spire.presentation.packages.sproqg)(recoveredValue4);
      }
   }

   public sprco spr_u2328__u232D_/* $VF was: spr⌨⌭ */() {
      return this.spr_u2031_;
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprycn(this.spr_u203C_, this.spr_u2031_);
   }

   public static sproqg spr_u253C__u232D_/* $VF was: spr┼⌭ */(sproug sproug) {
      return new sproqg(0, sproug);
   }


   public sproqg(int arg0, com.spire.presentation.packages.sprco arg1) {
      super();
      this.spr_u203C_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   private sproqg(com.spire.presentation.packages.sprnvm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2502__uFEFF__u2014_();
      this.spr_u203C_ = recoveredValue0;
      int recoveredValue1 = ((com.spire.presentation.packages.sproqg)(this)).spr_u203C_;
      if (!(recoveredValue1 != 0)) {
         com.spire.presentation.packages.sprqqe recoveredValue2 = ((com.spire.presentation.packages.sprnvm)(arg0)).spr_u2525__u2502_();
         com.spire.presentation.packages.sproug recoveredValue3 = com.spire.presentation.packages.sprfvg.spr_u2531__u201C_((java.lang.Object)(recoveredValue2));
         com.spire.presentation.packages.sproug recoveredValue4 = recoveredValue3;
         byte[] recoveredValue5 = ((com.spire.presentation.packages.sproug)(recoveredValue3)).spr_u222D__u21C6_();
         int recoveredValue6 = recoveredValue5.length;
         if (!(recoveredValue6 == 16)) {
            java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdkea.spr_u2156__u201C_((java.lang.String)(("it{ :)kre1{ezxfv(\u007fge( >1jh|t{"))))));
            throw recoveredValue10;
         }
         this.spr_u2031_ = recoveredValue4;
         return;
      }
      java.lang.IllegalArgumentException recoveredValue20 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprppy.spr_u2156__u201C_((java.lang.String)(("l7s8i0ayf1j0f<%/d5p<%"))))))))).append((int)((((com.spire.presentation.packages.sproqg)(this)).spr_u203C_)))))).toString())));
      throw recoveredValue20;
   }
}
