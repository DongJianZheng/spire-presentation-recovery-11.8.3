package com.spire.presentation.packages;

public class spriql extends sprpnl {
   public spriql(boolean i, int j, int k) {
      super(5, (boolean)i, false, spr_u2046__u2476_/* $VF was: spr⁆⑶ */(j, k));
   }

   public int spr_u2020__u2500_/* $VF was: spr†─ */() {
      return this.spr_u203C_[1] & 0xFF;
   }

   public int spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */() {
      return this.spr_u203C_[0] & 0xFF;
   }

   public spriql(boolean i, boolean j, byte[] abyte) {
      super(5, (boolean)i, (boolean)j, abyte);
   }

   private static byte[] spr_u2046__u2476_(int arg0, int arg1) {
      byte[] recoveredValue0 = new byte[2];
      byte[] recoveredValue1 = recoveredValue0;
      byte recoveredValue2 = (byte)(arg0);
      recoveredValue1[0] = recoveredValue2;
      byte recoveredValue3 = (byte)(arg1);
      recoveredValue1[1] = recoveredValue3;
      return (byte[])(recoveredValue1);
   }
}
