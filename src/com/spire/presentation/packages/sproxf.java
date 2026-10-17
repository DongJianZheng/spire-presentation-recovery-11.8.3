package com.spire.presentation.packages;

public class sproxf extends sprixf {
   public sproxf(int i, int j) {
      super(i, j);
   }

   @Override
   public short[] spr_u00AE__u2247_/* $VF was: spr®≇ */(byte[] abyte) {
      short[] ashort1 = new short[this.spr_u2031_ * this.spr_u2031_];
      boolean flag = true;
      short[] ashort = ashort1;
      byte[] abyte3 = new byte[16 * this.spr_u2031_ / 8];
      flag = true;
      byte[] abyte1 = abyte3;
      abyte3 = new byte[2 + abyte.length];
      flag = true;
      byte[] abyte2 = abyte3;
      System.arraycopy(abyte, 0, abyte2, 2, abyte.length);
      sprnil sprnil = new sprnil(128);

      short short1;
      for (short short3 = short1 = 0; short3 < this.spr_u2031_; short3 = ++short1) {
         sprpxe.spr_u2514__u222C_/* $VF was: spr└∬ */(short1, abyte2, 0);
         sprnil.spr_u2449_/* $VF was: spr⑉ */(abyte2, 0, abyte2.length);
         sprnil.spr_u2543__u2013_/* $VF was: spr╃– */(abyte1, 0, abyte1.length);
         short short2 = 0;

         for (short short4 = short2; short4 < this.spr_u2031_; short4 = ++short2) {
            ashort[short1 * this.spr_u2031_ + short2] = (short)(sprpxe.spr_u253B__u222C_/* $VF was: spr┻∬ */(abyte1, 2 * short2) & this.spr_u201D_ - 1);
         }
      }

      return ashort;
   }
}
