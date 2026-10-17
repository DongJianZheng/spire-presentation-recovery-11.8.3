package com.spire.presentation.packages;

public class sprqze extends sprxye {
   @Override
   public void spr_u2031__u222E_/* $VF was: spr‱∮ */(byte[] abyte) {
      int i;
      for (int j = i = 0; j < this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() / 8; j = i) {
         this.spr_u201D_[8 * i + 0] = (short)(abyte[13 * i + 0] & 0xFF | ((short)(abyte[13 * i + 1] & 0xFF) & 31) << 8);
         this.spr_u201D_[8 * i + 1] = (short)(
            (abyte[13 * i + 1] & 255) >>> 5 | (short)(abyte[13 * i + 2] & 0xFF) << 3 | ((short)(abyte[13 * i + 3] & 0xFF) & 3) << 11
         );
         this.spr_u201D_[8 * i + 2] = (short)((abyte[13 * i + 3] & 255) >>> 2 | ((short)(abyte[13 * i + 4] & 0xFF) & 127) << 6);
         this.spr_u201D_[8 * i + 3] = (short)(
            (abyte[13 * i + 4] & 255) >>> 7 | (short)(abyte[13 * i + 5] & 0xFF) << 1 | ((short)(abyte[13 * i + 6] & 0xFF) & 15) << 9
         );
         this.spr_u201D_[8 * i + 4] = (short)(
            (abyte[13 * i + 6] & 255) >>> 4 | (short)(abyte[13 * i + 7] & 0xFF) << 4 | ((short)(abyte[13 * i + 8] & 0xFF) & 1) << 12
         );
         this.spr_u201D_[8 * i + 5] = (short)((abyte[13 * i + 8] & 255) >>> 1 | ((short)(abyte[13 * i + 9] & 0xFF) & 63) << 7);
         this.spr_u201D_[8 * i + 6] = (short)(
            (abyte[13 * i + 9] & 255) >>> 6 | (short)(abyte[13 * i + 10] & 0xFF) << 2 | ((short)(abyte[13 * i + 11] & 0xFF) & 7) << 10
         );
         int k = 8 * i + 7;
         short short1 = (short)((abyte[13 * i + 11] & 255) >>> 3 | (short)(abyte[13 * i + 12] & 0xFF) << 5);
         i++;
         this.spr_u201D_[k] = short1;
      }

      sprqze sprqze;
      switch (this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() & 7) {
         case 2:

            this.spr_u201D_[8 * i + 0] = (short)(abyte[13 * i + 0] & 0xFF | ((short)(abyte[13 * i + 1] & 0xFF) & 31) << 8);
            this.spr_u201D_[8 * i + 1] = (short)(
               (abyte[13 * i + 1] & 255) >>> 5 | (short)(abyte[13 * i + 2] & 0xFF) << 3 | ((short)(abyte[13 * i + 3] & 0xFF) & 3) << 11
            );
         default:
            sprqze = this;
            break;
         case 4:
            sprqze = this;
            this.spr_u201D_[8 * i + 0] = (short)(abyte[13 * i + 0] & 0xFF | ((short)(abyte[13 * i + 1] & 0xFF) & 31) << 8);
            this.spr_u201D_[8 * i + 1] = (short)(
               (abyte[13 * i + 1] & 255) >>> 5 | (short)(abyte[13 * i + 2] & 0xFF) << 3 | ((short)(abyte[13 * i + 3] & 0xFF) & 3) << 11
            );
            this.spr_u201D_[8 * i + 2] = (short)((abyte[13 * i + 3] & 255) >>> 2 | ((short)(abyte[13 * i + 4] & 0xFF) & 127) << 6);
            this.spr_u201D_[8 * i + 3] = (short)(
               (abyte[13 * i + 4] & 255) >>> 7 | (short)(abyte[13 * i + 5] & 0xFF) << 1 | ((short)(abyte[13 * i + 6] & 0xFF) & 15) << 9
            );
      }

      sprqze.spr_u201D_[this.spr_u2031_.spr_u2509__u222E_/* $VF was: spr┉∮ */() - 1] = 0;
   }

   @Override
   public byte[] spr_u2500__u222E_/* $VF was: spr─∮ */(int i) {
      byte[] ashort1 = new byte[i];
      short short1 = 1;
      byte[] abyte = (byte[])ashort1;
      short[] ashort1__short_array_737_57 = new short[8];
      short1 = 1;
      short[] ashort = ashort1__short_array_737_57;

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

         abyte[13 * j + 0] = (byte)(ashort[0] & 0xFF);
         abyte[13 * j + 1] = (byte)(ashort[0] >>> 8 | (ashort[1] & 7) << 5);
         abyte[13 * j + 2] = (byte)(ashort[1] >>> 3 & 0xFF);
         abyte[13 * j + 3] = (byte)(ashort[1] >>> 11 | (ashort[2] & 63) << 2);
         abyte[13 * j + 4] = (byte)(ashort[2] >>> 6 | (ashort[3] & 1) << 7);
         abyte[13 * j + 5] = (byte)(ashort[3] >>> 1 & 0xFF);
         abyte[13 * j + 6] = (byte)(ashort[3] >>> 9 | (ashort[4] & 15) << 4);
         abyte[13 * j + 7] = (byte)(ashort[4] >>> 4 & 0xFF);
         abyte[13 * j + 8] = (byte)(ashort[4] >>> 12 | (ashort[5] & 127) << 1);
         abyte[13 * j + 9] = (byte)(ashort[5] >>> 7 | (ashort[6] & 3) << 6);
         abyte[13 * j + 10] = (byte)(ashort[6] >>> 2 & 0xFF);
         abyte[13 * j + 11] = (byte)(ashort[6] >>> 10 | (ashort[7] & 31) << 3);
         int i2 = 13 * j + 12;
         byte b0 = (byte)(ashort[7] >>> 5);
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

      switch (this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() - 8 * (this.spr_u2031_.spr_u2522__u222D_/* $VF was: spr┢∭ */() / 8)) {
         case 4:
            abyte[13 * j + 0] = (byte)(ashort[0] & 0xFF);
            abyte[13 * j + 1] = (byte)(ashort[0] >>> 8 | (ashort[1] & 7) << 5);
            abyte[13 * j + 2] = (byte)(ashort[1] >>> 3 & 0xFF);
            abyte[13 * j + 3] = (byte)(ashort[1] >>> 11 | (ashort[2] & 63) << 2);
            abyte[13 * j + 4] = (byte)(ashort[2] >>> 6 | (ashort[3] & 1) << 7);
            abyte[13 * j + 5] = (byte)(ashort[3] >>> 1 & 0xFF);
            abyte[13 * j + 6] = (byte)(ashort[3] >>> 9 | (ashort[4] & 15) << 4);
         case 2:

            abyte[13 * j + 0] = (byte)(ashort[0] & 0xFF);
            abyte[13 * j + 1] = (byte)(ashort[0] >>> 8 | (ashort[1] & 7) << 5);
            abyte[13 * j + 2] = (byte)(ashort[1] >>> 3 & 0xFF);
            abyte[13 * j + 3] = (byte)(ashort[1] >>> 11 | (ashort[2] & 63) << 2);
         default:
            return abyte;
      }
   }

   @Override
   public void spr_u2527__u222D_/* $VF was: spr┧∭ */(sprxye sprxye) {
      sprqze sprqzexxx = new sprqze((sprkbf)this.spr_u2031_);
      sprqze sprqzex = new sprqze((sprkbf)this.spr_u2031_);
      sprqze sprqzexx = new sprqze((sprkbf)this.spr_u2031_);
      sprqze sprqzexxx__local131_14 = new sprqze((sprkbf)this.spr_u2031_);
      this.spr_u2542__u222E_/* $VF was: spr╂∮ */(sprxye, sprqzexxx__local131_14, sprqzex, sprqzexx, sprqzexxx__local131_14);
   }

   public sprqze(sprkbf sprkbf) {
      super(sprkbf);
   }

   @Override
   public void spr_u2502__u222E_/* $VF was: spr│∮ */(sprxye sprxye) {
      sprqze sprqzexxx = new sprqze((sprkbf)this.spr_u2031_);
      sprqze sprqzex = new sprqze((sprkbf)this.spr_u2031_);
      sprqze sprqzexx = new sprqze((sprkbf)this.spr_u2031_);
      sprqze sprqzexxx__local144_14 = new sprqze((sprkbf)this.spr_u2031_);
      this.spr_u257A__u222D_/* $VF was: spr╺∭ */(sprxye, sprqzexxx__local144_14, sprqzex, sprqzexx, sprqzexxx__local144_14);
   }

   @Override
   public void spr_u3027__u222D_/* $VF was: spr〧∭ */(sprxye sprxye) {
      sprqze sprqzexxx = new sprqze((sprkbf)this.spr_u2031_);
      sprqze sprqzex = new sprqze((sprkbf)this.spr_u2031_);
      sprqze sprqzexx = new sprqze((sprkbf)this.spr_u2031_);
      sprqze sprqzexxx__local153_14 = new sprqze((sprkbf)this.spr_u2031_);
      this.spr_u2536__u222D_/* $VF was: spr┶∭ */(sprxye, sprqzexxx__local153_14, sprqzex, sprqzexx, sprqzexxx__local153_14);
   }

   @Override
   public void spr_u258D__u222E_/* $VF was: spr▍∮ */(sprxye sprxye) {
      int i = this.spr_u201D_.length;
      sprqze sprqze = new sprqze((sprkbf)this.spr_u2031_);
      short short1 = (short)(3 - i % 3);
      sprqze.spr_u201D_[0] = (short)(sprxye.spr_u201D_[0] * (2 - short1) + sprxye.spr_u201D_[1] * 0 + sprxye.spr_u201D_[2] * short1);
      sprqze.spr_u201D_[1] = (short)(sprxye.spr_u201D_[1] * (2 - short1) + sprxye.spr_u201D_[2] * 0);
      sprqze.spr_u201D_[2] = (short)(sprxye.spr_u201D_[2] * (2 - short1));
      short short2 = 0;

      int j;
      for (int k1 = j = 3; k1 < i; k1 = j) {
         sprqze.spr_u201D_[0] = (short)(sprqze.spr_u201D_[0] + sprxye.spr_u201D_[j] * (short2 + 2 * short1));
         sprqze.spr_u201D_[1] = (short)(sprqze.spr_u201D_[1] + sprxye.spr_u201D_[j] * (short2 + short1));
         sprqze.spr_u201D_[2] = (short)(sprqze.spr_u201D_[2] + sprxye.spr_u201D_[j] * short2);
         k1 = short2 + short1;
         j++;
         short2 = (short)(k1 % 3);
      }

      sprqze.spr_u201D_[1] = (short)(sprqze.spr_u201D_[1] + sprxye.spr_u201D_[0] * (short2 + short1));
      sprqze.spr_u201D_[2] = (short)(sprqze.spr_u201D_[2] + sprxye.spr_u201D_[0] * short2);
      sprqze.spr_u201D_[2] = (short)(sprqze.spr_u201D_[2] + sprxye.spr_u201D_[1] * (short2 + short1));

      for (int l = j = 3; l < i; l = j) {
         int l1 = j;
         short short4 = (short)(sprqze.spr_u201D_[j - 3] + 2 * (sprxye.spr_u201D_[j] + sprxye.spr_u201D_[j - 1] + sprxye.spr_u201D_[j - 2]));
         j++;
         sprqze.spr_u201D_[l1] = short4;
      }

      sprqze.spr_u233C__u222E_/* $VF was: spr⌼∮ */();
      sprqze.spr_u222F__u222E_/* $VF was: spr∯∮ */();
      int i1 = 0;
      this.spr_u201D_[0] = (short)(-sprqze.spr_u201D_[0]);

      for (int k = 0; i1 < i - 1; i1 = k) {
         int j1 = k + 1;
         short short3 = (short)(sprqze.spr_u201D_[k] - sprqze.spr_u201D_[k + 1]);
         k++;
         this.spr_u201D_[j1] = short3;
      }
   }
}
