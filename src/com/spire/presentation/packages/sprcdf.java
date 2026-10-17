package com.spire.presentation.packages;

public class sprcdf extends spruhf {
   @Override
   public void spr_u2031__u222E_/* $VF was: spr‱∮ */(byte[] abyte) {
      int i;
      for (int j = i = 0; j < this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() / 2; j = i) {
         this.spr_u201D_[2 * i + 0] = (short)((abyte[3 * i + 0] & 255) >>> 0 | ((short)(abyte[3 * i + 1] & 0xFF) & 15) << 8);
         int k = 2 * i + 1;
         short short1 = (short)((abyte[3 * i + 1] & 255) >>> 4 | ((short)(abyte[3 * i + 2] & 0xFF) & 255) << 4);
         i++;
         this.spr_u201D_[k] = short1;
      }

      this.spr_u201D_[this.spr_u2031_.spr_u2509__u222E_/* $VF was: spr┉∮ */() - 1] = 0;
   }

   public sprcdf(sprhze sprhze) {
      super(sprhze);
   }

   @Override
   public byte[] spr_u2500__u222E_/* $VF was: spr─∮ */(int i) {
      byte[] abyte1 = new byte[i];
      byte b0 = 1;
      byte[] abyte = abyte1;
      int j = this.spr_u2031_.spr_u253B__u222D_/* $VF was: spr┻∭ */();

      int k;
      for (int l = k = 0; l < this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() / 2; l = k) {
         abyte[3 * k + 0] = (byte)(spr_u2525__u222E_/* $VF was: spr┥∮ */(this.spr_u201D_[2 * k + 0] & 65535, j) & 0xFF);
         abyte[3 * k + 1] = (byte)(
            spr_u2525__u222E_/* $VF was: spr┥∮ */(this.spr_u201D_[2 * k + 0] & 65535, j) >>> 8 | (spr_u2525__u222E_/* $VF was: spr┥∮ */(this.spr_u201D_[2 * k + 1] & 65535, j) & 15) << 4
         );
         int i1 = 3 * k + 2;
         b0 = (byte)(spr_u2525__u222E_/* $VF was: spr┥∮ */(this.spr_u201D_[2 * k + 1] & 65535, j) >>> 4);
         k++;
         abyte[i1] = b0;
      }

      return abyte;
   }
}
