package com.spire.presentation.packages;

public final class sprtiea {
   public final int spr_u203C_;
   public final int spr_u201D_;
   public final int spr_u2031_;

   public sprtiea(byte[] abyte) {
      this.spr_u201D_ = abyte[2];
      this.spr_u2031_ = abyte[1];
      this.spr_u203C_ = abyte[0];
   }

   public static void spr_u258E__u2120_(com.spire.presentation.packages.sprtiea arg0, byte[] arg1) {
      arg0.spr_u322B__u20E1__u2120_((byte[])(arg1));
      return;
   }

   private void spr_u322B__u20E1__u2120_(byte[] arg0) {
      byte recoveredValue0 = arg0[0];
      byte recoveredValue1 = recoveredValue0;
      byte recoveredValue2 = arg0[2];
      byte recoveredValue3 = recoveredValue2;
      int recoveredValue4 = this.spr_u201D_;
      byte recoveredValue5 = (byte)(recoveredValue4);
      byte recoveredValue6 = arg0[1];
      byte recoveredValue7 = com.spire.presentation.packages.sprhdea.spr_u258F__u2120_((byte)(recoveredValue5), (byte)(recoveredValue6));
      int recoveredValue8 = (recoveredValue1 + recoveredValue7);
      int recoveredValue9 = recoveredValue8;
      int recoveredValue10 = this.spr_u2031_;
      byte recoveredValue11 = (byte)(recoveredValue10);
      byte recoveredValue12 = arg0[1];
      byte recoveredValue13 = com.spire.presentation.packages.sprhdea.spr_u258F__u2120_((byte)(recoveredValue11), (byte)(recoveredValue12));
      int recoveredValue14 = (recoveredValue3 + recoveredValue13);
      int recoveredValue15 = recoveredValue14;
      int recoveredValue16 = this.spr_u203C_;
      byte recoveredValue17 = (byte)(recoveredValue16);
      byte recoveredValue18 = (byte)(recoveredValue9);
      byte recoveredValue19 = com.spire.presentation.packages.sprhdea.spr_u258F__u2120_((byte)(recoveredValue17), (byte)(recoveredValue18));
      int recoveredValue20 = (recoveredValue14 + recoveredValue19);
      int recoveredValue21 = recoveredValue20;
      int recoveredValue22 = (recoveredValue9 & 255);
      byte recoveredValue23 = (byte)(recoveredValue22);
      arg0[0] = recoveredValue23;
      int recoveredValue25 = (recoveredValue21 & 255);
      byte recoveredValue26 = (byte)(recoveredValue25);
      arg0[2] = recoveredValue26;
      return;
   }
}
