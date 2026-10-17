package com.spire.presentation.packages;

import java.math.BigInteger;

public class sprhdm extends sprqqe {
   private sprktm spr_u201D_;
   private sprgbf spr_u2031_;

   public static com.spire.presentation.packages.sprhdm spr_u2531__u201C_(java.lang.Object arg0) {
      boolean recoveredValue0 = (arg0 instanceof com.spire.presentation.packages.sprhdm);
      if ((recoveredValue0 ? 1 : 0) == 0) {
         if (arg0 == null) {
            return (com.spire.presentation.packages.sprhdm)(null);
         } else {
            com.spire.presentation.packages.sprhdm recoveredValue3 = new com.spire.presentation.packages.sprhdm((com.spire.presentation.packages.sprszm)((com.spire.presentation.packages.sprszm.spr_u2531__u201C_((java.lang.Object)(arg0)))));
            return (com.spire.presentation.packages.sprhdm)(recoveredValue3);
         }
      } else {
         com.spire.presentation.packages.sprhdm recoveredValue4 = (com.spire.presentation.packages.sprhdm)(arg0);
         return (com.spire.presentation.packages.sprhdm)(recoveredValue4);
      }
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      sprrvm sprrvm = new sprrvm(2);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u2031_);
      sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(this.spr_u201D_);
      return new sprcen(sprrvm);
   }

   

   

   public static sprhdm spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm sprnvm, boolean i) {
      return spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u250B__u222D_/* $VF was: spr┋∭ */(sprnvm, (boolean)i));
   }

   public BigInteger spr_u2553__u21AE_/* $VF was: spr╓↮ */() {
      return this.spr_u201D_.spr_u322C__u20DD__u21C6_/* $VF was: spr㈬⃝⇆ */();
   }

   public byte[] spr_u222E__u2031_/* $VF was: spr∮‱ */() {
      return this.spr_u2031_.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }


   public sprhdm(com.spire.presentation.packages.sprdye arg0, com.spire.presentation.packages.sprktm arg1) {
      super();
      if (!(arg0 != null)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprljg.spr_u2156__u201C_((java.lang.String)(("?O}Y|\u001b8_yRvSl\u001czY8RmPt"))))));
         throw recoveredValue3;
      }
      if (!(arg1 != null)) {
         java.lang.IllegalArgumentException recoveredValue7 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprmwy.spr_u2156__u201C_((java.lang.String)(("@W\u0000B\td\bR\tS\u0002U@\u0007\u0004F\tI\bSGE\u0002\u0007\tR\u000bK"))))));
         throw recoveredValue7;
      }
      this.spr_u2031_ = arg0;
      this.spr_u201D_ = arg1;
      return;
   }

   public sprhdm(byte[] arg0, int arg1) {
      super();
      if (!(arg0 != null)) {
         java.lang.IllegalArgumentException recoveredValue3 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprljg.spr_u2156__u201C_((java.lang.String)(("?O}Y|\u001b8_yRvSl\u001czY8RmPt"))))));
         throw recoveredValue3;
      }
      com.spire.presentation.packages.sprdye recoveredValue5 = new com.spire.presentation.packages.sprdye((byte[])(arg0));
      this.spr_u2031_ = recoveredValue5;
      com.spire.presentation.packages.sprktm recoveredValue8 = new com.spire.presentation.packages.sprktm((long)(((long)(arg1))));
      this.spr_u201D_ = recoveredValue8;
      return;
   }

   private sprhdm(com.spire.presentation.packages.sprszm arg0) {
      super();
      int recoveredValue0 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_();
      if (!(recoveredValue0 == 2)) {
         java.lang.IllegalArgumentException recoveredValue10 = new java.lang.IllegalArgumentException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprmwy.spr_u2156__u201C_((java.lang.String)(("e\u0006CGT\u0002V\u0012B\tD\u0002\u0007\u0014N\u001dB]\u0007"))))))))).append((int)((((com.spire.presentation.packages.sprszm)(arg0)).spr_u2339_())))))).toString())));
         throw recoveredValue10;
      }
      com.spire.presentation.packages.sprco recoveredValue11 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(0));
      com.spire.presentation.packages.sprgbf recoveredValue12 = com.spire.presentation.packages.sprgbf.spr_u2531__u201C_((java.lang.Object)(recoveredValue11));
      this.spr_u2031_ = recoveredValue12;
      com.spire.presentation.packages.sprco recoveredValue13 = ((com.spire.presentation.packages.sprszm)(arg0)).spr_u2026__u222B_((int)(1));
      com.spire.presentation.packages.sprktm recoveredValue14 = com.spire.presentation.packages.sprktm.spr_u2531__u201C_((java.lang.Object)(recoveredValue13));
      this.spr_u201D_ = recoveredValue14;
      return;
   }
}
