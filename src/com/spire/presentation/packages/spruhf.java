package com.spire.presentation.packages;

public class spruhf extends sprxye {
   @Override
   public byte[] spr_u2500__u222E_/* $VF was: spr─∮ */(int i) {
      byte[] ashort1 = new byte[i];
      short short1 = 1;
      byte[] abyte = (byte[])ashort1;
      short[] ashort1__short_array_737_6 = new short[8];
      short1 = 1;
      short[] ashort = ashort1__short_array_737_6;

      int j;
      for (int i1 = j = 0; i1 < this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() / 8; i1 = j) {
         int k;
         for (int j1 = k = 0; j1 < 8; j1 = k) {
            int i3 = 8 * j;
            int l2 = k;
            short1 = (short)spr_u2525__u222E_/* $VF was: spr┥∮ */(this.spr_u201D_[i3 + k] & 65535, this.spr_u2031_.spr_u253B__u222D_/* $VF was: spr┻∭ */());
            k++;
            ashort[l2] = short1;
         }

         abyte[11 * j + 0] = (byte)(ashort[0] & 0xFF);
         abyte[11 * j + 1] = (byte)(ashort[0] >>> 8 | (ashort[1] & 31) << 3);
         abyte[11 * j + 2] = (byte)(ashort[1] >>> 5 | (ashort[2] & 3) << 6);
         abyte[11 * j + 3] = (byte)(ashort[2] >>> 2 & 0xFF);
         abyte[11 * j + 4] = (byte)(ashort[2] >>> 10 | (ashort[3] & 127) << 1);
         abyte[11 * j + 5] = (byte)(ashort[3] >>> 7 | (ashort[4] & 15) << 4);
         abyte[11 * j + 6] = (byte)(ashort[4] >>> 4 | (ashort[5] & 1) << 7);
         abyte[11 * j + 7] = (byte)(ashort[5] >>> 1 & 0xFF);
         abyte[11 * j + 8] = (byte)(ashort[5] >>> 9 | (ashort[6] & 63) << 2);
         abyte[11 * j + 9] = (byte)(ashort[6] >>> 6 | (ashort[7] & 7) << 5);
         int i2 = 11 * j + 10;
         byte b0 = (byte)(ashort[7] >>> 3);
         j++;
         abyte[i2] = b0;
      }

      int l;
      for (int k1 = l = 0; k1 < this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() - 8 * j; k1 = l) {
         int k2 = 8 * j;
         int j2 = l;
         short1 = (short)spr_u2525__u222E_/* $VF was: spr┥∮ */(this.spr_u201D_[k2 + l] & 65535, this.spr_u2031_.spr_u253B__u222D_/* $VF was: spr┻∭ */());
         l++;
         ashort[j2] = short1;
      }

      for (int l1 = l; l1 < 8; l1 = l) {
         ashort[l++] = 0;
      }

      switch (this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() & 7) {
         case 2:

            abyte[11 * j + 0] = (byte)(ashort[0] & 0xFF);
            abyte[11 * j + 1] = (byte)(ashort[0] >>> 8 | (ashort[1] & 31) << 3);
            abyte[11 * j + 2] = (byte)(ashort[1] >>> 5 | (ashort[2] & 3) << 6);
         default:
            return abyte;
         case 4:
            abyte[11 * j + 0] = (byte)(ashort[0] & 0xFF);
            abyte[11 * j + 1] = (byte)(ashort[0] >>> 8 | (ashort[1] & 31) << 3);
            abyte[11 * j + 2] = (byte)(ashort[1] >>> 5 | (ashort[2] & 3) << 6);
            abyte[11 * j + 3] = (byte)(ashort[2] >>> 2 & 0xFF);
            abyte[11 * j + 4] = (byte)(ashort[2] >>> 10 | (ashort[3] & 127) << 1);
            abyte[11 * j + 5] = (byte)(ashort[3] >>> 7 | (ashort[4] & 15) << 4);
            return abyte;
      }
   }

   @Override
   public void spr_u2527__u222D_/* $VF was: spr┧∭ */(sprxye sprxye) {
      spruhf spruhfxxx = new spruhf((sprhze)this.spr_u2031_);
      spruhf spruhfx = new spruhf((sprhze)this.spr_u2031_);
      spruhf spruhfxx = new spruhf((sprhze)this.spr_u2031_);
      spruhf spruhfxxx__local77_14 = new spruhf((sprhze)this.spr_u2031_);
      this.spr_u2542__u222E_/* $VF was: spr╂∮ */(sprxye, spruhfxxx__local77_14, spruhfx, spruhfxx, spruhfxxx__local77_14);
   }

   @Override
   public void spr_u2502__u222E_/* $VF was: spr│∮ */(sprxye sprxye) {
      spruhf spruhfxxx = new spruhf((sprhze)this.spr_u2031_);
      spruhf spruhfx = new spruhf((sprhze)this.spr_u2031_);
      spruhf spruhfxx = new spruhf((sprhze)this.spr_u2031_);
      spruhf spruhfxxx__local86_14 = new spruhf((sprhze)this.spr_u2031_);
      this.spr_u257A__u222D_/* $VF was: spr╺∭ */(sprxye, spruhfxxx__local86_14, spruhfx, spruhfxx, spruhfxxx__local86_14);
   }

   @Override
   public void spr_u258D__u222E_/* $VF was: spr▍∮ */(sprxye sprxye) {
      int i = this.spr_u201D_.length;
      System.arraycopy(sprxye.spr_u201D_, 0, this.spr_u201D_, 0, i);
      this.spr_u222F__u222E_/* $VF was: spr∯∮ */();
   }

   @Override
   public void spr_u2031__u222E_/* $VF was: spr‱∮ */(byte[] abyte) {
      int i = this.spr_u201D_.length;

      int j;
      for (int k = j = 0; k < this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() / 8; k = j) {
         this.spr_u201D_[8 * j + 0] = (short)((abyte[11 * j + 0] & 255) >>> 0 | ((short)(abyte[11 * j + 1] & 0xFF) & 7) << 8);
         this.spr_u201D_[8 * j + 1] = (short)((abyte[11 * j + 1] & 255) >>> 3 | ((short)(abyte[11 * j + 2] & 0xFF) & 63) << 5);
         this.spr_u201D_[8 * j + 2] = (short)(
            (abyte[11 * j + 2] & 255) >>> 6 | ((short)(abyte[11 * j + 3] & 0xFF) & 255) << 2 | ((short)(abyte[11 * j + 4] & 0xFF) & 1) << 10
         );
         this.spr_u201D_[8 * j + 3] = (short)((abyte[11 * j + 4] & 255) >>> 1 | ((short)(abyte[11 * j + 5] & 0xFF) & 15) << 7);
         this.spr_u201D_[8 * j + 4] = (short)((abyte[11 * j + 5] & 255) >>> 4 | ((short)(abyte[11 * j + 6] & 0xFF) & 127) << 4);
         this.spr_u201D_[8 * j + 5] = (short)(
            (abyte[11 * j + 6] & 255) >>> 7 | ((short)(abyte[11 * j + 7] & 0xFF) & 255) << 1 | ((short)(abyte[11 * j + 8] & 0xFF) & 3) << 9
         );
         this.spr_u201D_[8 * j + 6] = (short)((abyte[11 * j + 8] & 255) >>> 2 | ((short)(abyte[11 * j + 9] & 0xFF) & 31) << 6);
         int l = 8 * j + 7;
         short short1 = (short)((abyte[11 * j + 9] & 255) >>> 5 | ((short)(abyte[11 * j + 10] & 0xFF) & 255) << 3);
         j++;
         this.spr_u201D_[l] = short1;
      }

      spruhf spruhf;
      switch (this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() & 7) {
         case 2:

            this.spr_u201D_[8 * j + 0] = (short)((abyte[11 * j + 0] & 255) >>> 0 | ((short)(abyte[11 * j + 1] & 0xFF) & 7) << 8);
            this.spr_u201D_[8 * j + 1] = (short)((abyte[11 * j + 1] & 255) >>> 3 | ((short)(abyte[11 * j + 2] & 0xFF) & 63) << 5);
         default:
            spruhf = this;
            break;
         case 4:
            spruhf = this;
            this.spr_u201D_[8 * j + 0] = (short)((abyte[11 * j + 0] & 255) >>> 0 | ((short)(abyte[11 * j + 1] & 0xFF) & 7) << 8);
            this.spr_u201D_[8 * j + 1] = (short)((abyte[11 * j + 1] & 255) >>> 3 | ((short)(abyte[11 * j + 2] & 0xFF) & 63) << 5);
            this.spr_u201D_[8 * j + 2] = (short)(
               (abyte[11 * j + 2] & 255) >>> 6 | ((short)(abyte[11 * j + 3] & 0xFF) & 255) << 2 | ((short)(abyte[11 * j + 4] & 0xFF) & 1) << 10
            );
            this.spr_u201D_[8 * j + 3] = (short)((abyte[11 * j + 4] & 255) >>> 1 | ((short)(abyte[11 * j + 5] & 0xFF) & 15) << 7);
      }

      spruhf.spr_u201D_[i - 1] = 0;
   }

   public spruhf(sprhze sprhze) {
      super(sprhze);
   }

   @Override
   public void spr_u3027__u222D_/* $VF was: spr〧∭ */(sprxye sprxye) {
      spruhf spruhfxxx = new spruhf((sprhze)this.spr_u2031_);
      spruhf spruhfx = new spruhf((sprhze)this.spr_u2031_);
      spruhf spruhfxx = new spruhf((sprhze)this.spr_u2031_);
      spruhf spruhfxxx__local151_14 = new spruhf((sprhze)this.spr_u2031_);
      this.spr_u2536__u222D_/* $VF was: spr┶∭ */(sprxye, spruhfxxx__local151_14, spruhfx, spruhfxx, spruhfxxx__local151_14);
   }
}
