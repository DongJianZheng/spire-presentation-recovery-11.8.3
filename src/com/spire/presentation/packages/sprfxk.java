package com.spire.presentation.packages;

public class sprfxk implements spryy {
   private sprmr spr_u2020_;
   private boolean spr_u2026_;
   private byte[] spr_u203C_;
   private boolean spr_u201D_;
   private sprtpk spr_u2031_;

   public sprfxk(sprmr sprmr, boolean i) {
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
      this.spr_u2020_ = sprmr;
      this.spr_u2026_ = !i;
   }

   @Override
   public byte[] spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(byte[] abyte, int i, int j) throws sprull {
      if (this.spr_u201D_) {
         throw new IllegalStateException(sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */("%>?q84?q->9q>?<#*!;8%6"));
      }

      if (j < 16) {
         throw new sprull(sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("_N]RKP\nDKTK\u0000^OE\u0000YHER^"));
      }

      int k;
      if ((k = j / 8) * 8 != j) {
         throw new sprull(sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */("$%&90;q/0?0k<>\"?q)4k0k<>=?8;=.q$7kik32%.\""));
      }

      boolean flag3;
      sprfxk sprfxk;
      if (!this.spr_u2026_) {
         flag3 = true;
         sprfxk = this;
      } else {
         flag3 = false;
         sprfxk = this;
      }

      this.spr_u2020_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(flag3, sprfxk.spr_u2031_);
      byte[] abyte4 = new byte[j - this.spr_u203C_.length];
      boolean flag = true;
      byte[] abyte1 = abyte4;
      abyte4 = new byte[this.spr_u203C_.length];
      boolean flag1 = true;
      byte[] abyte2 = abyte4;
      abyte4 = new byte[8 + this.spr_u203C_.length];
      boolean flag2 = true;
      byte[] abyte3 = abyte4;
      int k2;
      if (--k == 1) {
         this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(abyte, i, abyte3, 0);
         System.arraycopy(abyte3, 0, abyte2, 0, this.spr_u203C_.length);
         System.arraycopy(abyte3, this.spr_u203C_.length, abyte1, 0, 8);
         k2 = k;
      } else {
         System.arraycopy(abyte, i, abyte2, 0, this.spr_u203C_.length);
         System.arraycopy(abyte, i + this.spr_u203C_.length, abyte1, 0, j - this.spr_u203C_.length);

         int l;
         int i1;
         for (int l2 = l = 5; l2 >= 0; l2 = --l) {
            for (int i3 = i1 = k; i3 >= 1; i3 = i1) {
               System.arraycopy(abyte2, 0, abyte3, 0, this.spr_u203C_.length);
               System.arraycopy(abyte1, 8 * (i1 - 1), abyte3, this.spr_u203C_.length, 8);
               int j1 = k * l + i1;
               int k1 = 1;

               for (int j3 = j1; j3 != 0; j3 = j1) {
                  byte b0 = (byte)j1;
                  abyte3[this.spr_u203C_.length - k1] = (byte)(abyte3[this.spr_u203C_.length - k1] ^ b0);
                  k1++;
                  j1 >>>= 8;
               }

               this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(abyte3, 0, abyte3, 0);
               System.arraycopy(abyte3, 0, abyte2, 0, 8);
               int i4 = i1 - 1;
               i1--;
               System.arraycopy(abyte3, 8, abyte1, 8 * i4, 8);
            }
         }

         k2 = k;
      }

      if (k2 != 1) {
         if (!sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte2, this.spr_u203C_)) {
            throw new sprull(sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("IHOCAS_M\nFKIFEN"));
         }
      } else if (!sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte2, this.spr_u203C_)) {
         System.arraycopy(abyte, i, abyte2, 0, this.spr_u203C_.length);
         System.arraycopy(abyte, i + this.spr_u203C_.length, abyte1, 0, j - this.spr_u203C_.length);

         int l1;
         for (int k3 = l1 = 5; k3 >= 0; k3 = l1) {
            System.arraycopy(abyte2, 0, abyte3, 0, this.spr_u203C_.length);
            System.arraycopy(abyte1, 0, abyte3, this.spr_u203C_.length, 8);
            int i2 = k * l1 + 1;
            int j2 = 1;

            for (int l3 = i2; l3 != 0; l3 = i2) {
               byte b1 = (byte)i2;
               abyte3[this.spr_u203C_.length - j2] = (byte)(abyte3[this.spr_u203C_.length - j2] ^ b1);
               j2++;
               i2 >>>= 8;
            }

            this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(abyte3, 0, abyte3, 0);
            System.arraycopy(abyte3, 0, abyte2, 0, 8);
            l1--;
            System.arraycopy(abyte3, 8, abyte1, 0, 8);
         }

         if (!sproze.spr_u233C__u2021_/* $VF was: spr⌼‡ */(abyte2, this.spr_u203C_)) {
            throw new sprull(sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */("2#4(:8$&q-0\"=.5"));
         }
      }

      return abyte1;
   }

   @Override
   public byte[] spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(byte[] abyte, int i, int j) {
      if (!this.spr_u201D_) {
         throw new IllegalStateException(sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("NET\nSOT\nFER\nWXAZPCNM"));
      }

      if (j < 8) {
         throw new sprddl(sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */("<#*!k5*%*q&$8%k3.q*%k=.08%kik32%.\""));
      }

      int k;
      if ((k = j / 8) * 8 != j) {
         throw new sprddl(sprsvda.spr_u2156__u201C_/* $VF was: spr⅖“ */("]RKP\nDKTK\u0000GUYT\nBO\u0000K\u0000GUFTCPFE\nOL\u0000\u0012\u0000HY^EY"));
      }

      this.spr_u2020_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(this.spr_u2026_, this.spr_u2031_);
      byte[] abyte3 = new byte[j + this.spr_u203C_.length];
      int k2 = 1;
      byte[] abyte1 = abyte3;
      System.arraycopy(this.spr_u203C_, 0, abyte1, 0, this.spr_u203C_.length);
      System.arraycopy(abyte, i, abyte1, this.spr_u203C_.length, j);
      if (k == 1) {
         this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte1, 0);
         return abyte1;
      }

      abyte3 = new byte[8 + this.spr_u203C_.length];
      k2 = 1;
      byte[] abyte2 = abyte3;

      int l;
      int i1;
      for (int l1 = l = 0; l1 != 6; l1 = ++l) {
         for (int i2 = i1 = 1; i2 <= k; i2 = i1) {
            System.arraycopy(abyte1, 0, abyte2, 0, this.spr_u203C_.length);
            System.arraycopy(abyte1, 8 * i1, abyte2, this.spr_u203C_.length, 8);
            this.spr_u2020_.spr_u2543_/* $VF was: spr╃ */(abyte2, 0, abyte2, 0);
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

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2020_.spr_u2589_/* $VF was: spr▉ */();
   }

   public sprfxk(sprmr sprmr) {
      this(sprmr, false);
   }

   @Override
   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      this.spr_u201D_ = (boolean)i;
      if (sprbj instanceof sprbgk) {
         sprbj = ((sprbgk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
      }

      if (sprbj instanceof sprtpk) {
         this.spr_u2031_ = (sprtpk)sprbj;
      } else {
         if (sprbj instanceof sprkpk) {
            this.spr_u203C_ = ((sprkpk)sprbj).spr_u252A_/* $VF was: spr┪ */();
            this.spr_u2031_ = (sprtpk)((sprkpk)sprbj).spr_u25D1_/* $VF was: spr◑ */();
            if (this.spr_u203C_.length != 8) {
               throw new IllegalArgumentException(sprgig.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u001dq%>?q. >0'q?>ki"));
            }
         }
      }
   }
}
