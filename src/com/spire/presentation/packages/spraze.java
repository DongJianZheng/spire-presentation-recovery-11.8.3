package com.spire.presentation.packages;

public class spraze {
   private sprgf spr_u2031_;

   public byte[] spr_u250A__u203B_(byte[] arg0) {
      int recoveredValue0 = arg0.length;
      byte[] recoveredValue1 = new byte[recoveredValue0];
      byte[] recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprgf recoveredValue3 = this.spr_u2031_;
      int recoveredValue4 = arg0.length;
      ((com.spire.presentation.packages.sprgf)(recoveredValue3)).spr_u2449_((byte[])(arg0), (int)(0), (int)(recoveredValue4));
      com.spire.presentation.packages.sprgf recoveredValue5 = this.spr_u2031_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprgf)(recoveredValue5)).spr_u2522__uFEFF__u2014_();
      byte[] recoveredValue7 = new byte[recoveredValue6];
      byte[] recoveredValue8 = recoveredValue7;
      com.spire.presentation.packages.sprgf recoveredValue9 = this.spr_u2031_;
      int recoveredValue10 = ((com.spire.presentation.packages.sprgf)(recoveredValue9)).spr_u257E_((byte[])(recoveredValue8), (int)(0));
      this.spr_u00AE__u203B_((byte[])(arg0), (byte[])(recoveredValue8));
      this.spr_u2515__u203B_((byte[])(arg0));
      return (byte[])(recoveredValue8);
   }

   public spraze(sprgf sprgf) {
      this.spr_u2031_ = sprgf;
   }

   private void spr_u00AE__u203B_(byte[] arg0, byte[] arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = arg0.length;
         if (recoveredValue4 >= recoveredValue6) {
            return;
         } else {
            byte recoveredValue7 = arg0[recoveredValue3];
            int recoveredValue8 = (255 & recoveredValue7);
            byte recoveredValue9 = arg1[recoveredValue3];
            int recoveredValue10 = (255 & recoveredValue9);
            int recoveredValue11 = (recoveredValue8 + recoveredValue10);
            int recoveredValue12 = (recoveredValue11 + recoveredValue2);
            int recoveredValue13 = recoveredValue12;
            byte recoveredValue14 = (byte)(recoveredValue13);
            arg0[recoveredValue3] = recoveredValue14;
            int recoveredValue15 = recoveredValue3 + (1);
            int recoveredValue16 = (recoveredValue13 >> 8);
            byte recoveredValue17 = (byte)(recoveredValue16);
            byte recoveredValue18 = recoveredValue17;
            int recoveredValue19 = (int)(recoveredValue18);
            int recoveredValue20 = (int)(recoveredValue15);
            int recoveredValue21 = (int)(recoveredValue15);
            recoveredValue2 = recoveredValue19;
            recoveredValue3 = recoveredValue20;
            recoveredValue4 = recoveredValue21;
            continue looprecoveredValue5;
         }
      }
   }

   private void spr_u2515__u203B_(byte[] arg0) {
      int recoveredValue0 = 1;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = arg0.length;
         if (recoveredValue4 >= recoveredValue6) {
            return;
         } else {
            byte recoveredValue7 = arg0[recoveredValue3];
            int recoveredValue8 = (255 & recoveredValue7);
            int recoveredValue9 = (recoveredValue8 + recoveredValue2);
            int recoveredValue10 = recoveredValue9;
            byte recoveredValue11 = (byte)(recoveredValue10);
            arg0[recoveredValue3] = recoveredValue11;
            int recoveredValue12 = recoveredValue3 + (1);
            int recoveredValue13 = (recoveredValue10 >> 8);
            byte recoveredValue14 = (byte)(recoveredValue13);
            byte recoveredValue15 = recoveredValue14;
            int recoveredValue16 = (int)(recoveredValue15);
            int recoveredValue17 = (int)(recoveredValue12);
            int recoveredValue18 = (int)(recoveredValue12);
            recoveredValue2 = recoveredValue16;
            recoveredValue3 = recoveredValue17;
            recoveredValue4 = recoveredValue18;
            continue looprecoveredValue5;
         }
      }
   }
}
