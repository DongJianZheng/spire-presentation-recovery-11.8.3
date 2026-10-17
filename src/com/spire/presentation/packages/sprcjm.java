package com.spire.presentation.packages;

public class sprcjm extends sprpnl {
   public static final byte spr_u203C_ = 4;
   public static final byte spr_u201D_ = 2;
   public static final byte spr_u2031_ = 1;

   public sprcjm(boolean i, int j) {
      super(30, (boolean)i, false, spr_u250C__u2500_/* $VF was: spr┌─ */((byte)j));
   }

   public boolean spr_u232B__u2500_/* $VF was: spr⌫─ */() {
      return this.spr_u2514__u2476_/* $VF was: spr└⑶ */((byte)1);
   }

   public sprcjm(boolean i, boolean j, byte[] abyte) {
      super(30, (boolean)i, (boolean)j, abyte);
   }

   public sprcjm(boolean i, byte j) {
      super(30, (boolean)i, false, spr_u250C__u2500_/* $VF was: spr┌─ */((byte)j));
   }

   public boolean spr_u2514__u2476_/* $VF was: spr└⑶ */(byte i) {
      return (((sprpnl)this).spr_u203C_[0] & i) != 0;
   }

   public byte spr_u2551__u232C_/* $VF was: spr║⌬ */() {
      return ((sprpnl)this).spr_u203C_[0];
   }

   private static final byte[] spr_u250C__u2500_(byte arg0) {
      byte[] var10000 = new byte[1];
      boolean var10002 = true;
      var10000[0] = (byte)arg0;
      return var10000;
   }
}
