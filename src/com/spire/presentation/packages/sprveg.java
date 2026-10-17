package com.spire.presentation.packages;

import java.util.Arrays;

public class sprveg {
   private final sprtff spr_u2031_;

   public sprveg(sprtff sprtff) {
      this.spr_u2031_ = sprtff;
   }

   public sprxye spr_u2102__u2243_/* $VF was: sprℂ≃ */(byte[] abyte) {
      sprxye sprxye = this.spr_u2031_.spr_u2503__u222E_/* $VF was: spr┃∮ */();

      int i;
      for (int j = i = 0; j < this.spr_u2031_.spr_u2509__u222E_/* $VF was: spr┉∮ */() - 1; j = i) {
         short[] ashort = sprxye.spr_u201D_;
         int k = i;
         short short1 = (short)spr_u2159__u2243_/* $VF was: spr⅙≃ */(abyte[i] & 255);
         i++;
         ashort[k] = short1;
      }

      sprxye.spr_u201D_[this.spr_u2031_.spr_u2509__u222E_/* $VF was: spr┉∮ */() - 1] = 0;
      return sprxye;
   }

   public spruhf spr_u2042__u224B_/* $VF was: spr⁂≋ */(byte[] abyte) {
      int i = this.spr_u2031_.spr_u2509__u222E_/* $VF was: spr┉∮ */();
      int j = ((sprhze)this.spr_u2031_).spr_u2585__u222E_/* $VF was: spr▅∮ */();
      spruhf spruhf = new spruhf((sprhze)this.spr_u2031_);
      int[] aint1 = new int[i - 1];
      int l2 = 1;
      int[] aint = aint1;

      int k;
      for (int l = k = 0; l < (i - 1) / 4; l = k) {
         aint[4 * k + 0] = ((abyte[15 * k + 0] & 255) << 2)
            + ((abyte[15 * k + 1] & 255) << 10)
            + ((abyte[15 * k + 2] & 255) << 18)
            + ((abyte[15 * k + 3] & 255) << 26);
         aint[4 * k + 1] = ((abyte[15 + k * 3] & 255 & 192) >> 4)
            + ((abyte[15 * k + 4] & 255) << 4)
            + ((abyte[15 * k + 5] & 255) << 12)
            + ((abyte[15 * k + 6] & 255) << 20)
            + ((abyte[15 * k + 7] & 255) << 28);
         aint[4 * k + 2] = ((abyte[15 + k * 7] & 255 & 240) >> 2)
            + ((abyte[15 * k + 8] & 255) << 6)
            + ((abyte[15 * k + 9] & 255) << 14)
            + ((abyte[15 * k + 10] & 255) << 22)
            + ((abyte[15 * k + 11] & 255) << 30);
         int k2 = 4 * k + 3;
         l2 = (abyte[15 * k + 11] & 255 & 252) + ((abyte[15 * k + 12] & 255) << 8) + ((abyte[15 * k + 13] & 255) << 16) + ((abyte[15 * k + 14] & 255) << 24);
         k++;
         aint[k2] = l2;
      }

      if (i - 1 > (i - 1) / 4 * 4) {
         k = (i - 1) / 4;
         aint[4 * k + 0] = ((abyte[15 * k + 0] & 255) << 2)
            + ((abyte[15 * k + 1] & 255) << 10)
            + ((abyte[15 * k + 2] & 255) << 18)
            + ((abyte[15 * k + 3] & 255) << 26);
         aint[4 * k + 1] = ((abyte[15 + k * 3] & 255 & 192) >> 4)
            + ((abyte[15 * k + 4] & 255) << 4)
            + ((abyte[15 * k + 5] & 255) << 12)
            + ((abyte[15 * k + 6] & 255) << 20)
            + ((abyte[15 * k + 7] & 255) << 28);
      }

      for (int i1 = k = 0; i1 < j / 2; i1 = k) {
         int l1 = k;
         l2 = aint[k] | 1;
         k++;
         aint[l1] = l2;
      }

      for (int j1 = k = j / 2; j1 < j; j1 = k) {
         int i2 = k;
         l2 = aint[k] | 2;
         k++;
         aint[i2] = l2;
      }

      Arrays.sort(aint);

      for (int k1 = k = 0; k1 < i - 1; k1 = k) {
         int j2 = k;
         short short1 = (short)(aint[k] & 3);
         k++;
         spruhf.spr_u201D_[j2] = short1;
      }

      spruhf.spr_u201D_[i - 1] = 0;
      return spruhf;
   }

   public sprqvf spr_u257E__u2243_/* $VF was: spr╾≃ */(byte[] abyte) {
      if (this.spr_u2031_ instanceof sprkbf) {
         sprqze sprqzex = (sprqze)this.spr_u2102__u2243_/* $VF was: sprℂ≃ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, this.spr_u2031_.spr_u2593__u222D_/* $VF was: spr▓∭ */()));
         sprqze sprqzex__local101_17 = (sprqze)this.spr_u2102__u2243_/* $VF was: sprℂ≃ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, this.spr_u2031_.spr_u2593__u222D_/* $VF was: spr▓∭ */(), abyte.length));
         return new sprqvf(sprqzex__local101_17, sprqzex__local101_17);
      } else if (this.spr_u2031_ instanceof sprhze) {
         spruhf spruhfx = (spruhf)this.spr_u2102__u2243_/* $VF was: sprℂ≃ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, this.spr_u2031_.spr_u2593__u222D_/* $VF was: spr▓∭ */()));
         spruhf spruhfx__local105_17 = this.spr_u2042__u224B_/* $VF was: spr⁂≋ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, this.spr_u2031_.spr_u2593__u222D_/* $VF was: spr▓∭ */(), abyte.length));
         return new sprqvf(spruhfx__local105_17, spruhfx__local105_17);
      } else {
         throw new IllegalArgumentException(sprrcba.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fhygcok&\u007fic\u007faibonj/rvvj"));
      }
   }

   public sprqvf spr_u2585__u224B_/* $VF was: spr▅≋ */(byte[] abyte) {
      if (this.spr_u2031_ instanceof sprkbf) {
         sprqze sprqzex = this.spr_u2158__u2243_/* $VF was: spr⅘≃ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, this.spr_u2031_.spr_u2593__u222D_/* $VF was: spr▓∭ */()));
         sprqze sprqzex__local115_17 = this.spr_u2158__u2243_/* $VF was: spr⅘≃ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, this.spr_u2031_.spr_u2593__u222D_/* $VF was: spr▓∭ */(), abyte.length));
         return new sprqvf(sprqzex__local115_17, sprqzex__local115_17);
      } else if (this.spr_u2031_ instanceof sprhze) {
         spruhf spruhfx = (spruhf)this.spr_u2102__u2243_/* $VF was: sprℂ≃ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, 0, this.spr_u2031_.spr_u2593__u222D_/* $VF was: spr▓∭ */()));
         spruhf spruhfx__local119_17 = this.spr_u2042__u224B_/* $VF was: spr⁂≋ */(sproze.spr_u25A7__u201D_/* $VF was: spr▧” */(abyte, this.spr_u2031_.spr_u2593__u222D_/* $VF was: spr▓∭ */(), abyte.length));
         return new sprqvf(spruhfx__local119_17, spruhfx__local119_17);
      } else {
         throw new IllegalArgumentException(
            sprzuy.spr_u2156__u201C_/* $VF was: spr⅖“ */("=\n\u0002\u0005\u0018\r\u0010D\u0004\u000b\u0018\u001d\u001a\u000b\u0019\r\u0015\bT\u0010\r\u0014\u0011")
         );
      }
   }

   public sprqze spr_u2158__u2243_/* $VF was: spr⅘≃ */(byte[] abyte) {
      int i = this.spr_u2031_.spr_u2509__u222E_/* $VF was: spr┉∮ */();
      short short1 = 0;
      sprqze sprqze = (sprqze)this.spr_u2102__u2243_/* $VF was: sprℂ≃ */(abyte);

      int j;
      for (int j1 = j = 0; j1 < i - 1; j1 = j) {
         short short5 = sprqze.spr_u201D_[j];
         int k1 = j;
         short5 = (short)(short5 | -(sprqze.spr_u201D_[j] >>> 1));
         j++;
         sprqze.spr_u201D_[k1] = short5;
      }

      for (int k = j = 0; k < i - 1; k = j) {
         short short2 = (short)(sprqze.spr_u201D_[j + 1] * sprqze.spr_u201D_[j]);
         j++;
         short1 += short2;
      }

      short1 = (short)(1 | -((short1 & '\uffff') >>> 15));

      for (int b0 = 0; b0 < i - 1;) {
         short short3 = (short)(short1 * sprqze.spr_u201D_[b0]);
         b0 += 2;
         sprqze.spr_u201D_[short1] = short3;
      }

      for (int l = j = 0; l < i - 1; l = j) {
         int i1 = j;
         short short4 = (short)(3 & (sprqze.spr_u201D_[j] & 65535 ^ (sprqze.spr_u201D_[j] & '\uffff') >>> 15));
         j++;
         sprqze.spr_u201D_[i1] = short4;
      }

      return sprqze;
   }

   private static int spr_u2159__u2243_(int arg0) {
      int recoveredValue0 = (arg0 % 3);
      return (int)(recoveredValue0);
   }
}
