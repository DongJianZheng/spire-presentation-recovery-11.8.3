package com.spire.presentation.packages;

public class sprtkd implements spryn {
   private sprff spr_u2026_;
   private byte[] spr_u203C_;
   private sprnld spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u2031_ = (boolean)i;
      if (sprt instanceof spraed) {
         sprt = ((spraed)sprt).spr_u25D1_/* $VF was: spr◑ */();
      }

      if (sprt instanceof sprnld) {
         this.spr_u201D_ = (sprnld)sprt;
      } else {
         if (sprt instanceof sprnjd) {
            this.spr_u203C_ = ((sprnjd)sprt).spr_u252A_/* $VF was: spr┪ */();
            this.spr_u201D_ = (sprnld)((sprnjd)sprt).spr_u25D1_/* $VF was: spr◑ */();
            if (this.spr_u203C_.length != 8) {
               throw new IllegalArgumentException(sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015>|\u00063\u001c|\r-\u001d=\u0004|\u001c3Hd"));
            }
         }
      }
   }

   @Override
   public byte[] spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(byte[] abyte, int i, int j) {
      if (!this.spr_u2031_) {
         throw new IllegalStateException(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("SlI#NfI#[lO#Jq\\sMjSd"));
      }

      int k;
      if ((k = j / 8) * 8 != j) {
         throw new sprjkd(sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u001a=\u0018|\f=\u001c=H1\u001d/\u001c|\n9H=H1\u001d0\u001c5\u00180\r|\u0007:HdH>\u0011(\r/"));
      }

      byte[] abyte3 = new byte[j + this.spr_u203C_.length];
      int k2 = 1;
      byte[] abyte1 = abyte3;
      abyte3 = new byte[8 + this.spr_u203C_.length];
      k2 = 1;
      byte[] abyte2 = abyte3;
      System.arraycopy(this.spr_u203C_, 0, abyte1, 0, this.spr_u203C_.length);
      System.arraycopy(abyte, i, abyte1, this.spr_u203C_.length, j);
      int l1 = 0;
      this.spr_u2026_.spr_u2510_/* $VF was: spr┐ */(true, this.spr_u201D_);

      int i1;
      for (int l = 0; l1 != 6; l1 = ++l) {
         for (int i2 = i1 = 1; i2 <= k; i2 = i1) {
            System.arraycopy(abyte1, 0, abyte2, 0, this.spr_u203C_.length);
            System.arraycopy(abyte1, 8 * i1, abyte2, this.spr_u203C_.length, 8);
            this.spr_u2026_.spr_u2543_/* $VF was: spr╃ */(abyte2, 0, abyte2, 0);
            int j1 = k * l + i1;
            int k1 = 1;

            for (int j2 = j1; j2 != 0; j2 = j1) {
               byte b0 = (byte)j1;
               abyte2[this.spr_u203C_.length - k1] = (byte)(abyte2[this.spr_u203C_.length - k1] ^ b0);
               k1++;
               j1 >>>= 8;
            }

            System.arraycopy(abyte2, 0, abyte1, 0, 8);
            k2 = 8 * i1;
            i1++;
            System.arraycopy(abyte2, 8, abyte1, k2, 8);
         }
      }

      return abyte1;
   }

   public sprtkd(sprff sprff) {
      byte[] abyte = new byte[8];
      boolean flag = true;
      abyte[0] = -90;
      abyte[1] = -90;
      abyte[2] = -90;
      abyte[3] = -90;
      abyte[4] = -90;
      abyte[5] = -90;
      abyte[6] = -90;
      abyte[7] = -90;
      this.spr_u203C_ = abyte;
      this.spr_u2026_ = sprff;
   }

   @Override
   public byte[] spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(byte[] abyte, int i, int j) throws sprpjd {
      if (this.spr_u2031_) {
         throw new IllegalStateException(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("SlI#NfI#[lO#HmJq\\sMjSd"));
      }

      int k;
      if ((k = j / 8) * 8 != j) {
         throw new sprpjd(
            sprmis.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0006+\u001a=\u0018|\f=\u001c=H1\u001d/\u001c|\n9H=H1\u001d0\u001c5\u00180\r|\u0007:HdH>\u0011(\r/")
         );
      }

      byte[] abyte4 = new byte[j - this.spr_u203C_.length];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      abyte4 = new byte[this.spr_u203C_.length];
      flag = true;
      byte[] abyte2 = abyte4;
      abyte4 = new byte[8 + this.spr_u203C_.length];
      flag = true;
      byte[] abyte3 = abyte4;
      System.arraycopy(abyte, i, abyte2, 0, this.spr_u203C_.length);
      System.arraycopy(abyte, i + this.spr_u203C_.length, abyte1, 0, j - this.spr_u203C_.length);
      this.spr_u2026_.spr_u2510_/* $VF was: spr┐ */(false, this.spr_u201D_);
      k--;

      int l;
      int i1;
      for (int l1 = l = 5; l1 >= 0; l1 = --l) {
         for (int i2 = i1 = k; i2 >= 1; i2 = i1) {
            System.arraycopy(abyte2, 0, abyte3, 0, this.spr_u203C_.length);
            System.arraycopy(abyte1, 8 * (i1 - 1), abyte3, this.spr_u203C_.length, 8);
            int j1 = k * l + i1;
            int k1 = 1;

            for (int j2 = j1; j2 != 0; j2 = j1) {
               byte b0 = (byte)j1;
               abyte3[this.spr_u203C_.length - k1] = (byte)(abyte3[this.spr_u203C_.length - k1] ^ b0);
               k1++;
               j1 >>>= 8;
            }

            this.spr_u2026_.spr_u2543_/* $VF was: spr╃ */(abyte3, 0, abyte3, 0);
            System.arraycopy(abyte3, 0, abyte2, 0, 8);
            int k2 = i1 - 1;
            i1--;
            System.arraycopy(abyte3, 8, abyte1, 8 * k2, 8);
         }
      }

      if (!sprzra.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte2, this.spr_u203C_)) {
         throw new sprpjd(spreyc.spr_u2156__u201C_/* $VF was: spr⅖“ */("`Uf^hNvP#[bToXg"));
      } else {
         return abyte1;
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2026_.spr_u2589_/* $VF was: spr▉ */();
   }
}
