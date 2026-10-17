package com.spire.presentation.packages;

public class sprvyl extends sprpnl {
   public sprvyl(boolean i, boolean j) {
      super(4, (boolean)i, false, spr_u232D__u2500_/* $VF was: spr⌭─ */((boolean)j));
   }

   public sprvyl(boolean i, boolean j, byte[] abyte) {
      super(4, (boolean)i, (boolean)j, abyte);
   }

   public boolean spr_uFEFF__u2014__u232C_/* $VF was: spr﻿—⌬ */() {
      return this.spr_u203C_[0] != 0;
   }

   private static byte[] spr_u232D__u2500_(boolean arg0) {
      byte[] recoveredValue0 = new byte[1];
      byte[] recoveredValue1 = recoveredValue0;
      if ((arg0 ? 1 : 0) == 0) {
         return (byte[])(recoveredValue1);
      } else {
         recoveredValue1[0] = (byte)1;
         return (byte[])(recoveredValue1);
      }
   }
}
