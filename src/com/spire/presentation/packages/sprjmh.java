package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprjmh extends sprhkh {
   private final OutputStream spr_u2026_;
   private final sprmh spr_u203C_;
   private final String spr_u201D_;
   private final sprfwl spr_u2031_;

   @Override
   public java.io.OutputStream spr_u232D__u21A0_() throws java.io.IOException {
      com.spire.presentation.packages.sprfhh recoveredValue0 = ((com.spire.presentation.packages.sprhkh)(this)).spr_u2031_;
      java.io.OutputStream recoveredValue1 = ((com.spire.presentation.packages.sprjmh)(this)).spr_u2026_;
      ((com.spire.presentation.packages.sprfhh)(recoveredValue0)).spr_u253E__u233A_((java.io.OutputStream)(recoveredValue1));
      java.io.OutputStream recoveredValue2 = ((com.spire.presentation.packages.sprjmh)(this)).spr_u2026_;
      java.lang.String recoveredValue3 = "\r\n";
      byte[] recoveredValue4 = com.spire.presentation.packages.sprkoe.spr_u215D__u201D_((java.lang.String)(recoveredValue3));
      ((java.io.OutputStream)(recoveredValue2)).write((byte[])(recoveredValue4));
      try {
         java.io.OutputStream recoveredValue5 = ((com.spire.presentation.packages.sprjmh)(this)).spr_u2026_;
         java.io.OutputStream recoveredValue6 = recoveredValue5;
         java.lang.String recoveredValue7 = "base64";
         java.lang.String recoveredValue8 = ((com.spire.presentation.packages.sprjmh)(this)).spr_u201D_;
         boolean recoveredValue9 = ((java.lang.String)(recoveredValue7)).equals((java.lang.Object)(recoveredValue8));
         if ((recoveredValue9 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprfwl recoveredValue10 = ((com.spire.presentation.packages.sprjmh)(this)).spr_u2031_;
            java.io.OutputStream recoveredValue11 = com.spire.presentation.packages.sprich.spr_u2444__u233A_((java.io.OutputStream)(recoveredValue6));
            com.spire.presentation.packages.sprmh recoveredValue12 = ((com.spire.presentation.packages.sprjmh)(this)).spr_u203C_;
            java.io.OutputStream recoveredValue13 = ((com.spire.presentation.packages.sprfwl)(recoveredValue10)).spr_u2580__u244A_((java.io.OutputStream)(recoveredValue11), (com.spire.presentation.packages.sprmh)(recoveredValue12));
            java.io.OutputStream recoveredValue14 = recoveredValue13;
            com.spire.presentation.packages.sprejh recoveredValue16 = new com.spire.presentation.packages.sprejh((java.io.OutputStream)(recoveredValue14), (java.io.OutputStream)(recoveredValue6));
            return (java.io.OutputStream)(recoveredValue16);
         } else {
            com.spire.presentation.packages.sprych recoveredValue18 = new com.spire.presentation.packages.sprych((java.io.OutputStream)(recoveredValue6));
            com.spire.presentation.packages.sprych recoveredValue19 = recoveredValue18;
            com.spire.presentation.packages.sprfwl recoveredValue20 = ((com.spire.presentation.packages.sprjmh)(this)).spr_u2031_;
            java.io.OutputStream recoveredValue21 = com.spire.presentation.packages.sprich.spr_u2444__u233A_((java.io.OutputStream)(recoveredValue19));
            com.spire.presentation.packages.sprmh recoveredValue22 = ((com.spire.presentation.packages.sprjmh)(this)).spr_u203C_;
            java.io.OutputStream recoveredValue23 = ((com.spire.presentation.packages.sprfwl)(recoveredValue20)).spr_u2580__u244A_((java.io.OutputStream)(recoveredValue21), (com.spire.presentation.packages.sprmh)(recoveredValue22));
            java.io.OutputStream recoveredValue24 = recoveredValue23;
            com.spire.presentation.packages.sprejh recoveredValue26 = new com.spire.presentation.packages.sprejh((java.io.OutputStream)(recoveredValue24), (java.io.OutputStream)(recoveredValue19));
            return (java.io.OutputStream)(recoveredValue26);
         }
      } catch (com.spire.presentation.packages.sprlyl recoveredValue27) {
         com.spire.presentation.packages.sprcch recoveredValue30 = new com.spire.presentation.packages.sprcch((java.lang.String)((((com.spire.presentation.packages.sprlyl)(recoveredValue27)).getMessage())), (java.lang.Throwable)(recoveredValue27));
         throw recoveredValue30;
      }
   }


   private sprjmh(com.spire.presentation.packages.sprslh arg0, com.spire.presentation.packages.sprmh arg1, java.io.OutputStream arg2) {
      com.spire.presentation.packages.sprfhh recoveredValue4 = new com.spire.presentation.packages.sprfhh((java.util.List)((com.spire.presentation.packages.sprjmh.spr_u2154__u2339_((java.util.Map)((com.spire.presentation.packages.sprslh.spr_u2528__u233A_((com.spire.presentation.packages.sprslh)(arg0))))))), (java.lang.String)((((com.spire.presentation.packages.sprslh)(arg0)).spr_u2031_)));
      super((com.spire.presentation.packages.sprfhh)(recoveredValue4));
      com.spire.presentation.packages.sprfwl recoveredValue5 = com.spire.presentation.packages.sprslh.spr_u250E__u233A_((com.spire.presentation.packages.sprslh)(arg0));
      this.spr_u2031_ = recoveredValue5;
      java.lang.String recoveredValue6 = ((com.spire.presentation.packages.sprslh)(arg0)).spr_u2031_;
      this.spr_u201D_ = recoveredValue6;
      this.spr_u203C_ = arg1;
      this.spr_u2026_ = arg2;
      return;
   }

   public sprjmh(com.spire.presentation.packages.sprslh arg0, com.spire.presentation.packages.sprmh arg1, java.io.OutputStream arg2, com.spire.presentation.packages.sprpih arg3) {
      this((com.spire.presentation.packages.sprslh)(arg0), (com.spire.presentation.packages.sprmh)(arg1), (java.io.OutputStream)(arg2));
      return;
   }
}
