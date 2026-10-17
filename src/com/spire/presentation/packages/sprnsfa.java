package com.spire.presentation.packages;

public class sprnsfa extends sprrqfa {
   private final int[] spr_u201D_;
   private final byte[] spr_u2031_;

   @Override
   public int spr_u00A9__u2019_(int arg0) {
      int recoveredValue0 = (arg0 & 16777215);
      int recoveredValue1 = recoveredValue0;
      byte[] recoveredValue2 = ((com.spire.presentation.packages.sprnsfa)(this)).spr_u2031_;
      byte recoveredValue3 = recoveredValue2[recoveredValue1];
      java.lang.Byte recoveredValue4 = java.lang.Byte.valueOf((byte)(recoveredValue3));
      int recoveredValue5 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue4), (int)(6));
      if (recoveredValue5 <= 0) {
         com.spire.presentation.packages.sprvna recoveredValue6 = ((com.spire.presentation.packages.sprrqfa)(this)).spr_u2031_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprvna)(recoveredValue6)).spr_u00A9__u2019_((int)(arg0));
         int recoveredValue8 = recoveredValue7;
         byte[] recoveredValue9 = ((com.spire.presentation.packages.sprnsfa)(this)).spr_u2031_;
         recoveredValue9[recoveredValue1] = (byte)(1);
         int[] recoveredValue10 = ((com.spire.presentation.packages.sprnsfa)(this)).spr_u201D_;
         recoveredValue10[recoveredValue1] = recoveredValue8;
         return (int)(recoveredValue8);
      } else {
         int[] recoveredValue11 = ((com.spire.presentation.packages.sprnsfa)(this)).spr_u201D_;
         int recoveredValue12 = recoveredValue11[recoveredValue1];
         int recoveredValue13 = recoveredValue12;
         return (int)(recoveredValue12);
      }
   }

   public sprnsfa(sprvna sprvna) {
      super(sprvna);
      int[] aint = new int[16777216];
      boolean flag1 = true;
      this.spr_u201D_ = aint;
      byte[] abyte = new byte[16777216];
      boolean flag = true;
      this.spr_u2031_ = abyte;
   }
}
