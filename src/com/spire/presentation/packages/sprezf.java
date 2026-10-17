package com.spire.presentation.packages;

public class sprezf {
   private final sprud spr_u2031_ = new sprnil(256);

   private static void spr_u25D1__u2046_(byte[] left, byte[] right) {
      int i = 0;
      while (i != left.length) {
         left[i] = (byte)(left[i] ^ right[i]);
         ++i;
      }
   }

   private sprezf(byte[] first, byte[] second) {
      this.spr_u2031_.spr_u2449_(first, 0, first.length);
      if (second != null) {
         this.spr_u2031_.spr_u2449_(second, 0, second.length);
      }
      sproze.spr_u21C7__u2021_(first, (byte)0);
   }

   public sprezf(byte[] first, byte[] second, sprcxf ignored) {
      this(first, second);
   }

   public byte[] spr_u215D__u2243_/* $VF was: spr⅝≃ */(byte[] abyte) {
      byte[] abyte2 = new byte[abyte.length];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2031_.spr_u2543__u2013_/* $VF was: spr╃– */(abyte1, 0, abyte1.length);
      spr_u25D1__u2046_/* $VF was: spr◑⁆ */(abyte, abyte1);
      sproze.spr_u21C7__u2021_/* $VF was: spr⇇‡ */(abyte1, (byte)0);
      return abyte;
   }
}
