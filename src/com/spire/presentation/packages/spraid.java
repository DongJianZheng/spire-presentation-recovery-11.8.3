package com.spire.presentation.packages;

import java.security.SecureRandom;

public class spraid implements spryn {
   private sprnjd spr_u2026_;
   private SecureRandom spr_u203C_;
   private sprgnd spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      this.spr_u2031_ = (boolean)i;
      if (sprt instanceof spraed) {
         spraed spraedx;
         spraed spraedx__local16_17 = spraedx = (spraed)sprt;
         this.spr_u203C_ = spraedx__local16_17.spr_u257D__u2046_/* $VF was: spr╽⁆ */();
         this.spr_u2026_ = (sprnjd)spraedx__local16_17.spr_u25D1_/* $VF was: spr◑ */();
      } else {
         if (i) {
            this.spr_u203C_ = new SecureRandom();
         }

         this.spr_u2026_ = (sprnjd)sprt;
      }
   }

   public spraid(sprff sprff) {
      this.spr_u201D_ = new sprgnd(sprff);
   }

   @Override
   public byte[] spr_u2242__uFEFF__u2014_/* $VF was: spr≂﻿— */(byte[] abyte, int i, int j) throws sprpjd {
      if (this.spr_u2031_) {
         throw new IllegalStateException(spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("S{I4NqI4[{O4HzJf\\dM}Ss"));
      }

      int k = this.spr_u201D_.spr_u257C_/* $VF was: spr╼ */();
      if (j < 2 * k) {
         throw new sprpjd(spryrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rL\u0014W\u0010\u0002\u0010M\u000b\u0002\u0017J\u000bP\u0010"));
      }

      byte[] abyte4 = new byte[j];
      byte b1 = 1;
      byte[] abyte1 = abyte4;
      abyte4 = new byte[k];
      b1 = 1;
      byte[] abyte2 = abyte4;
      System.arraycopy(abyte, i, abyte1, 0, j);
      System.arraycopy(abyte, i, abyte2, 0, abyte2.length);
      int l1 = k;
      boolean flag1 = false;
      this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */(false, new sprnjd(this.spr_u2026_.spr_u25D1_/* $VF was: spr◑ */(), abyte2));

      for (int l = k; l1 < abyte1.length; l1 = l) {
         this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte1, l, abyte1, l);
         l += k;
      }

      System.arraycopy(abyte1, abyte1.length - abyte2.length, abyte2, 0, abyte2.length);
      this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */(false, new sprnjd(this.spr_u2026_.spr_u25D1_/* $VF was: spr◑ */(), abyte2));
      this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte1, 0, abyte1, 0);
      this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */(false, this.spr_u2026_);
      int k1 = 0;

      for (int i2 = k1; i2 < abyte1.length; i2 = k1) {
         this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte1, k1, abyte1, k1);
         k1 += k;
      }

      if ((abyte1[0] & 255) > abyte1.length - 4) {
         throw new sprpjd(spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("cOuMdXp\u001d\u007fXm\u001dwRfOaM`Xp"));
      }

      byte[] abyte5 = new byte[abyte1[0] & 0xFF];
      boolean flag = true;
      byte[] abyte3 = abyte5;
      System.arraycopy(abyte1, 4, abyte3, 0, abyte1[0]);
      int i1 = 0;

      int j1;
      for (int j2 = j1 = 0; j2 != 3; j2 = j1) {
         byte b0 = (byte)(~abyte1[1 + j1]);
         b1 = abyte3[j1];
         j1++;
         i1 |= b0 ^ b1;
      }

      if (i1 != 0) {
         throw new sprpjd(spryrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0016C\u0014R\u0001FDI\u0001[DD\u0005K\bQDA\fG\u0007I\u0017W\t"));
      } else {
         return abyte3;
      }
   }

   @Override
   public String spr_u2589_/* $VF was: spr▉ */() {
      return new StringBuilder()
         .insert(0, this.spr_u201D_.spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */().spr_u2589_/* $VF was: spr▉ */())
         .append(spryez.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012F{W\u000e&\f%jf\\d"))
         .toString();
   }

   @Override
   public byte[] spr_u252E__uFEFF__u2014_/* $VF was: spr┮﻿— */(byte[] abyte, int i, int j) {
      if (!this.spr_u2031_) {
         throw new IllegalStateException(spryrb.spr_u2156__u201C_/* $VF was: spr⅖“ */("L\u000bVDQ\u0001VDD\u000bPDU\u0016C\u0014R\rL\u0003"));
      }

      this.spr_u201D_.spr_u2510_/* $VF was: spr┐ */(true, this.spr_u2026_);
      int k = this.spr_u201D_.spr_u257C_/* $VF was: spr╼ */();
      byte[] abyte1;
      byte[] abyte2;
      if (j + 4 < k * 2) {
         abyte2 = new byte[k * 2];
         boolean flag1 = true;
         abyte1 = abyte2;
      } else {
         abyte2 = new byte[(j + 4) % k == 0 ? j + 4 : ((j + 4) / k + 1) * k];
         boolean flag = true;
         abyte1 = abyte2;
      }

      abyte2[0] = (byte)j;
      abyte1[1] = (byte)(~abyte[i]);
      abyte1[2] = (byte)(~abyte[i + 1]);
      abyte1[3] = (byte)(~abyte[i + 2]);
      System.arraycopy(abyte, i, abyte1, 4, j);

      int l;
      for (int i1 = l = j + 4; i1 < abyte1.length; i1 = l) {
         int l1 = l;
         byte b0 = (byte)this.spr_u203C_.nextInt();
         l++;
         abyte1[l1] = b0;
      }

      for (int j1 = l = 0; j1 < abyte1.length; j1 = l) {
         this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte1, l, abyte1, l);
         l += k;
      }

      for (int k1 = l = 0; k1 < abyte1.length; k1 = l) {
         this.spr_u201D_.spr_u2543_/* $VF was: spr╃ */(abyte1, l, abyte1, l);
         l += k;
      }

      return abyte1;
   }
}
