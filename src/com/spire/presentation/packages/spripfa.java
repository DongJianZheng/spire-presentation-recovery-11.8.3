package com.spire.presentation.packages;

public class spripfa extends sprrqfa {
   private final byte[] spr_u201D_;
   private final byte[] spr_u2031_;

   @Override
   public int spr_u00A9__u2019_(int arg0) {
      int recoveredValue0 = (arg0 & 16777215);
      int recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.spripfa)(this)).spr_u2031_;
      byte recoveredValue3 = recoveredValue2[recoveredValue1];
      java.lang.Byte recoveredValue4 = java.lang.Byte.valueOf((byte)(recoveredValue3));
      int recoveredValue5 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue4), (int)(6));
      if (recoveredValue5 <= 0) {
         com.spire.presentation.packages.sprvna recoveredValue6 = ((com.spire.presentation.packages.sprrqfa)(this)).spr_u2031_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprvna)(recoveredValue6)).spr_u00A9__u2019_((int)(arg0));
         java.lang.Integer recoveredValue8 = java.lang.Integer.valueOf((int)(recoveredValue7));
         byte recoveredValue9 = com.spire.presentation.packages.spresca.spr_u2507__u2158_((java.lang.Object)(recoveredValue8), (int)(9));
         byte recoveredValue10 = recoveredValue9;
         byte[] recoveredValue11 = ((com.spire.presentation.packages.spripfa)(this)).spr_u2031_;
         recoveredValue11[recoveredValue1] = (byte)(1);
         byte[] recoveredValue12 = ((com.spire.presentation.packages.spripfa)(this)).spr_u201D_;
         recoveredValue12[recoveredValue1] = recoveredValue10;
         java.lang.Byte recoveredValue13 = java.lang.Byte.valueOf((byte)(recoveredValue10));
         int recoveredValue14 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue13), (int)(6));
         return (int)(recoveredValue14);
      } else {
         byte[] recoveredValue15 = ((com.spire.presentation.packages.spripfa)(this)).spr_u201D_;
         byte recoveredValue16 = recoveredValue15[recoveredValue1];
         byte recoveredValue17 = recoveredValue16;
         java.lang.Byte recoveredValue18 = java.lang.Byte.valueOf((byte)(recoveredValue16));
         int recoveredValue19 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue18), (int)(6));
         return (int)(recoveredValue19);
      }
   }

   public spripfa(sprvna sprvna) {
      super(sprvna);
      byte[] abyte1 = new byte[16777216];
      boolean flag1 = true;
      this.spr_u201D_ = abyte1;
      byte[] abyte = new byte[16777216];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }
}
