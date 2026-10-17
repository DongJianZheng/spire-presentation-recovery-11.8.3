package com.spire.presentation.packages;

public class sprtxl extends sprpnl {
   public String spr_u00AC__u2500_/* $VF was: spr¬─ */() {
      byte[] abyte;
      if ((abyte = this.spr_u2534__u00AE_/* $VF was: spr┴® */()).length == 1) {
         return "";
      }

      byte[] abyte2 = new byte[abyte.length - 1];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      System.arraycopy(abyte, 1, abyte1, 0, abyte1.length);
      return sprkoe.spr_u2102__u201D_/* $VF was: sprℂ” */(abyte1);
   }

   public byte spr_u203B__u21A0_/* $VF was: spr※↠ */() {
      return this.spr_u2534__u00AE_/* $VF was: spr┴® */()[0];
   }

   public sprtxl(boolean i, boolean j, byte[] abyte) {
      super(29, (boolean)i, (boolean)j, abyte);
   }

   public sprtxl(boolean i, byte j, String s) {
      super(29, (boolean)i, false, spr_u00A9__u2476_/* $VF was: spr©⑶ */((byte)j, s));
   }

   private static byte[] spr_u00A9__u2476_(byte arg0, java.lang.String arg1) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprkoe.spr_u2026__u2021_((java.lang.String)(arg1));
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue1.length;
      int recoveredValue3 = (1 + recoveredValue2);
      byte[] recoveredValue4 = new byte[recoveredValue3];
      byte[] recoveredValue5 = recoveredValue4;
      recoveredValue5[0] = arg0;
      int recoveredValue6 = recoveredValue1.length;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue1), (int)(0), (java.lang.Object)(recoveredValue5), (int)(1), (int)(recoveredValue6));
      return (byte[])(recoveredValue5);
   }
}
