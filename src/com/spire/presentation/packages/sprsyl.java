package com.spire.presentation.packages;

public class sprsyl extends sprpnl {
   public byte spr_u2247__u2476_/* $VF was: spr≇⑶ */() {
      return this.spr_u203C_[0];
   }

   public sprsyl(boolean i, boolean j, byte[] abyte) {
      super(12, (boolean)i, (boolean)j, abyte);
   }

   public int spr_u250F_/* $VF was: spr┏ */() {
      return this.spr_u203C_[1] & 0xFF;
   }

   public sprsyl(boolean i, byte j, int k, byte[] abyte) {
      super(12, (boolean)i, false, spr_u258C__u2476_/* $VF was: spr▌⑶ */((byte)j, (byte)k, abyte));
   }

   public byte[] spr_u2326__u222C_/* $VF was: spr⌦∬ */() {
      byte[] abyte1 = new byte[this.spr_u203C_.length - 2];
      boolean flag = true;
      byte[] abyte = abyte1;
      System.arraycopy(this.spr_u203C_, 2, abyte, 0, abyte.length);
      return abyte;
   }

   private static byte[] spr_u258C__u2476_(byte arg0, byte arg1, byte[] arg2) {
      int recoveredValue0 = arg2.length;
      int recoveredValue1 = (2 + recoveredValue0);
      byte[] recoveredValue2 = new byte[recoveredValue1];
      byte[] recoveredValue3 = recoveredValue2;
      recoveredValue3[0] = arg0;
      recoveredValue3[1] = arg1;
      int recoveredValue4 = arg2.length;
      java.lang.System.arraycopy((java.lang.Object)(arg2), (int)(0), (java.lang.Object)(recoveredValue3), (int)(2), (int)(recoveredValue4));
      return (byte[])(recoveredValue3);
   }
}
