package com.spire.presentation.packages;

public class sprhsfa extends sprrqfa {
   private final short[] spr_u201D_;
   private final byte[] spr_u2031_;

   public sprhsfa(sprvna sprvna) {
      super(sprvna);
      short[] ashort = new short[16777216];
      boolean flag1 = true;
      this.spr_u201D_ = ashort;
      byte[] abyte = new byte[16777216];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }

   @Override
   public int spr_u00A9__u2019_(int arg0) {
      int recoveredValue0 = (arg0 & 16777215);
      int recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprhsfa)(this)).spr_u2031_;
      byte recoveredValue3 = recoveredValue2[recoveredValue1];
      java.lang.Byte recoveredValue4 = java.lang.Byte.valueOf((byte)(recoveredValue3));
      int recoveredValue5 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue4), (int)(6));
      if (recoveredValue5 <= 0) {
         com.spire.presentation.packages.sprvna recoveredValue6 = ((com.spire.presentation.packages.sprrqfa)(this)).spr_u2031_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprvna)(recoveredValue6)).spr_u00A9__u2019_((int)(arg0));
         java.lang.Integer recoveredValue8 = java.lang.Integer.valueOf((int)(recoveredValue7));
         short recoveredValue9 = com.spire.presentation.packages.spresca.spr_u2158__u2157_((java.lang.Object)(recoveredValue8), (int)(9));
         short recoveredValue10 = recoveredValue9;
         byte[] recoveredValue11 = ((com.spire.presentation.packages.sprhsfa)(this)).spr_u2031_;
         recoveredValue11[recoveredValue1] = (byte)(1);
         short[] recoveredValue12 = ((com.spire.presentation.packages.sprhsfa)(this)).spr_u201D_;
         recoveredValue12[recoveredValue1] = recoveredValue10;
         return (int)(recoveredValue10);
      } else {
         short[] recoveredValue13 = ((com.spire.presentation.packages.sprhsfa)(this)).spr_u201D_;
         short recoveredValue14 = recoveredValue13[recoveredValue1];
         short recoveredValue15 = recoveredValue14;
         return (int)(recoveredValue14);
      }
   }
}
