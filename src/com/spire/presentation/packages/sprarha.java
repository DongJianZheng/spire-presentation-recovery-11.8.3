package com.spire.presentation.packages;

public class sprarha implements sprzea {
   private boolean spr_u203C_;
   private static final int spr_u201D_ = 4;
   private static final int spr_u2031_ = 3;

   @Override
   public boolean spr_u25A4__u2018_/* $VF was: spr▤‘ */() {
      return false;
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
      if (!this.spr_u203C_) {
         if (i) {
         }

         this.spr_u203C_ = true;
      }
   }

   public static byte[] spr_u232E__u222C__uFEFF__u2014_/* $VF was: spr⌮∬﻿— */(byte[] abyte, int i, int j) {
      byte b0 = 3;
      byte b1 = 4;
      int k = j / b0;
      int l = j % b0;
      byte[] abyte3 = new byte[j != 0 ? (j + 2) / b0 * b1 : 0];
      boolean flag = true;
      byte[] abyte1 = abyte3;
      byte b2 = 0;

      int i1;
      for (int i2 = i1 = 0; i2 < k; i2 = i1) {
         spr_u2109__u215E_/* $VF was: spr℉⅞ */(abyte, i, b0, abyte1, b2);
         i += b0;
         i1++;
         b2 += b1;
      }

      byte[] abyte2 = sprufia.spr_u201D_;
      switch (l) {
         case 1:

            int l1 = abyte[i] & 255;
            abyte1[b2] = abyte2[l1 >> 2];
            abyte1[b2 + 1] = abyte2[l1 << 4 & 48];
            abyte1[b2 + 2] = 61;
            abyte1[b2 + 3] = 61;
            return abyte1;
         case 2:
            int j1 = abyte[i] & 255;
            int k1 = abyte[i + 1] & 255;
            abyte1[b2] = abyte2[j1 >> 2];
            abyte1[b2 + 1] = abyte2[j1 << 4 & 48 | k1 >> 4];
            abyte1[b2 + 2] = abyte2[k1 << 2 & 60];
            abyte1[b2 + 3] = 61;
         case 0:
         default:
            return abyte1;
      }
   }

   public static void spr_u2109__u215E_/* $VF was: spr℉⅞ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      byte[] abyte2 = sprufia.spr_u201D_;
      int l = abyte[i] & 255;
      int i1 = abyte[i + 1] & 255;
      int j1 = abyte[i + 2] & 255;
      abyte1[k] = abyte2[l >> 2];
      abyte1[k + 1] = abyte2[l << 4 & 48 | i1 >> 4];
      abyte1[k + 2] = abyte2[i1 << 2 & 60 | j1 >> 6];
      abyte1[k + 3] = abyte2[j1 & 63];
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
   }

   @Override
   public boolean spr_u2500__u2018_/* $VF was: spr─‘ */() {
      return true;
   }

   @Override
   public int spr_u2502_/* $VF was: spr│ */() {
      return 4;
   }

   @Override
   public int spr_u2507_/* $VF was: spr┇ */() {
      return 3;
   }

   @Override
   public byte[] spr_u222D__u2019_/* $VF was: spr∭’ */(byte[] abyte, int i, int j) {
      if (this.spr_u203C_) {
         throw new sprofia(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("R[gGuOi[kooGgEDEiJm"));
      } else if (abyte == null) {
         throw new sprkyja(sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eb\u0017y\u0013N\u0012j\u0001i\u0015"));
      } else if (j < 0) {
         throw new sprawja(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("@hYs]EFsGr"), sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("[,W"));
      } else if (i > abyte.length - j) {
         throw new sprquha(
            new StringBuilder()
               .insert(0, sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("@hYs]EFsGr$\fyg[gDc]c[&GgDc\u0013&"))
               .append(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0011i\u0015j\u000bc\u0010")))
               .toString()
         );
      } else if (j > this.spr_u2507_/* $VF was: spr┇ */()) {
         throw new sprquha(
            new StringBuilder()
               .insert(0, sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("yg[gDc]c[&GgDc\u0013&"))
               .append(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("E\tz\u0006`\u000ehGe\t|\u0012xG`\u0002b\u0000x\u000f")))
               .toString()
         );
      } else {
         return spr_u232E__u222C__uFEFF__u2014_/* $VF was: spr⌮∬﻿— */(abyte, i, j);
      }
   }

   @Override
   public void dispose() {
      this.spr_u257A__u2502_/* $VF was: spr╺│ */(true);
      sprxcja.spr_u2526__u232C__uFEFF__u2014_/* $VF was: spr┦⌬﻿— */(this);
   }

   @Override
   public int spr_u2555__u2019_/* $VF was: spr╕’ */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (this.spr_u203C_) {
         throw new sprofia(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("}tHhZ`FtDDEiJm"));
      }

      if (abyte == null) {
         throw new sprkyja(sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eb\u0017y\u0013N\u0012j\u0001i\u0015"));
      }

      if (abyte1 == null) {
         throw new sprkyja(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("Fs]v\\rksO`Lt"));
      }

      if (j < 0) {
         throw new sprquha(sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\t|\u0012x$c\u0012b\u0013"), sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\t6"));
      }

      if (j > abyte.length) {
         throw new sprquha(
            sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\t|\u0012x$c\u0012b\u0013"), sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("fpLtOjFq"))
         );
      }

      if (i < 0) {
         throw new sprawja(sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eb\u0017y\u0013C\u0001j\u0014i\u0013"), sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\t6"));
      }

      if (i > abyte.length - j) {
         throw new sprquha(
            new StringBuilder()
               .insert(0, sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eb\u0017y\u0013C\u0001j\u0014i\u0013\u0001m\\\u0006~\u0006a\u0002x\u0002~Gb\u0006a\u00026G"))
               .append(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("fpLtOjFq")))
               .toString()
         );
      }

      if (k < 0) {
         throw new sprawja(sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u0012x\u0017y\u0013C\u0001j\u0014i\u0013"), sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\t6"));
      }

      if (k > abyte1.length - j) {
         throw new sprquha(
            new StringBuilder()
               .insert(0, sprgpr.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u0012x\u0017y\u0013C\u0001j\u0014i\u0013\u0001m\\\u0006~\u0006a\u0002x\u0002~Gb\u0006a\u00026G"))
               .append(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprwqc.spr_u2156__u201C_/* $VF was: spr⅖“ */("fpLtOjFq")))
               .toString()
         );
      }

      spr_u2109__u215E_/* $VF was: spr℉⅞ */(abyte, i, j, abyte1, k);
      return this.spr_u2502_/* $VF was: spr│ */();
   }
}
