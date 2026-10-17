package com.spire.presentation.packages;

public class sprsam extends sprpnl {
   public String spr_u251A__u2476_/* $VF was: spr┚⑶ */() {
      return sprkoe.spr_u25CD__u222C_/* $VF was: spr◍∬ */(this.spr_u203C_, 0, this.spr_u203C_.length - 1);
   }

   public sprsam(boolean i, boolean j, byte[] abyte) {
      super(6, (boolean)i, (boolean)j, abyte);
      if (abyte[abyte.length - 1] != 0) {
         throw new IllegalArgumentException(
            sprrwja.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u000f|\u001f|Kt\u0005=\u0019x\fx\u0013=\u0006t\u0018n\u0002s\f=\u0005h\u0007qKi\u000eo\u0006t\u0005|\u001ft\u0004s"
            )
         );
      }
   }

   public sprsam(boolean i, String s) {
      super(6, (boolean)i, false, spr_u2505__u2500_/* $VF was: spr┅─ */(s));
   }

   public byte[] spr_u2590__u2476_/* $VF was: spr▐⑶ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u203C_);
   }

   private static byte[] spr_u2505__u2500_(java.lang.String arg0) {
      byte[] recoveredValue0 = com.spire.presentation.packages.sprkoe.spr_u2026__u2021_((java.lang.String)(arg0));
      byte[] recoveredValue1 = com.spire.presentation.packages.sproze.spr_u2326__u2021_((byte[])(recoveredValue0), (byte)((byte)0));
      return recoveredValue1;
   }
}
