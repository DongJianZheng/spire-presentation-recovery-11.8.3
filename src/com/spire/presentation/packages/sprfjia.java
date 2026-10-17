package com.spire.presentation.packages;

public abstract class sprfjia extends sprpzda {
   public static byte[][] spr_u201C_;
   public static final int spr_u2018_ = 8;
   public static byte[][] spr_u2031_;

   @Override
   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      if (this.spr_u00A9_ == null) {
         this.spr_u258B__uFE3C_/* $VF was: spr▋︼ */();
      }

      return (byte[])this.spr_u00A9_.clone();
   }

   public static boolean spr_u2515__u222C__uFEFF__u2014_/* $VF was: spr┕∬﻿— */(byte[] abyte) {
      if (abyte == null) {
         throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u001c<\u0005p\"5\u0010")));
      }

      if (abyte.length != 8) {
         throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprpwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("*E\u0012Y\u001a\u00176R\u0004\u00171R\u0013P\t_")));
      }

      int i;
      for (int l = i = 0; l < abyte.length; l = ++i) {
         switch (abyte[i] & 0xFF | 17) {
            case 17:
            case 31:
            case 241:
            case 255:
            default:
               return false;
         }
      }

      for (int k = i = 0; k < spr_u201C_.length; k = ++i) {
         int j;
         k = j = 0;

         while (true) {
            if (k >= abyte.length) {
               k = j;
               break;
            }

            if ((abyte[j] & 255 ^ spr_u201C_[i][j] & 255) > 1) {
               k = j;
               break;
            }

            k = ++j;
         }

         if (k == 8) {
            return true;
         }
      }

      return false;
   }

   public static boolean spr_u2532__u222E__uFEFF__u2014_/* $VF was: spr┲∮﻿— */(byte[] abyte) {
      if (abyte == null) {
         throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u001c<\u0005p\"5\u0010")));
      }

      if (abyte.length != 8) {
         throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprpwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("*E\u0012Y\u001a\u00176R\u0004\u00171R\u0013P\t_")));
      }

      int i;
      for (int l = i = 0; l < abyte.length; l = ++i) {
         switch (abyte[i] & 0xFF | 17) {
            case 17:
            case 31:
            case 241:
            case 255:
            default:
               return false;
         }
      }

      for (int k = i = 0; k < spr_u2031_.length; k = ++i) {
         int j;
         k = j = 0;

         while (true) {
            if (k >= abyte.length) {
               k = j;
               break;
            }

            if ((abyte[j] & 255 ^ spr_u2031_[i][j] & 255) > 1) {
               k = j;
               break;
            }

            k = ++j;
         }

         if (k == 8) {
            return true;
         }
      }

      return false;
   }

   public static sprfjia spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      return spr_u252D__u215B_/* $VF was: spr┭⅛ */("System.Security.Cryptography.DES");
   }

   

   @Override
   public void spr_u2501__u2022_/* $VF was: spr━• */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja("Key");
      }

      if (abyte.length != 8) {
         throw new sprquha(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\u001b?\u00077I\u001b\f)I\u001c\f>\u000e$\u0001")));
      }

      if (spr_u2515__u222C__uFEFF__u2014_/* $VF was: spr┕∬﻿— */(abyte)) {
         throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprpwk.spr_u2156__u201C_/* $VF was: spr⅖“ */("*R\u001c\\]|\u0018N")));
      }

      if (spr_u2532__u222E__uFEFF__u2014_/* $VF was: spr┲∮﻿— */(abyte)) {
         throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */(":5\u00049I\u0007\f1\u0002p\"5\u0010")));
      }

      this.spr_u00A9_ = (byte[])abyte.clone();
   }

   public static sprfjia spr_u252D__u215B_/* $VF was: spr┭⅛ */(String s) {
      return (sprfjia)sprheia.spr_u224C__u222D__uFEFF__u2014_/* $VF was: spr≌∭﻿— */(s);
   }

   static {
      byte[][] abyte11 = new byte[4][];
      boolean flag = true;
      abyte11[0] = new byte[]{1, 1, 1, 1, 1, 1, 1, 1};
      byte[] abyte = new byte[8];
      boolean flag1 = true;
      abyte[0] = 31;
      abyte[1] = 31;
      abyte[2] = 31;
      abyte[3] = 31;
      abyte[4] = 15;
      abyte[5] = 15;
      abyte[6] = 15;
      abyte[7] = 15;
      abyte11[1] = abyte;
      byte[] abyte1 = new byte[8];
      flag1 = true;
      abyte1[0] = -31;
      abyte1[1] = -31;
      abyte1[2] = -31;
      abyte1[3] = -31;
      abyte1[4] = -15;
      abyte1[5] = -15;
      abyte1[6] = -15;
      abyte1[7] = -15;
      abyte11[2] = abyte1;
      byte[] abyte2 = new byte[8];
      flag1 = true;
      abyte2[0] = -1;
      abyte2[1] = -1;
      abyte2[2] = -1;
      abyte2[3] = -1;
      abyte2[4] = -1;
      abyte2[5] = -1;
      abyte2[6] = -1;
      abyte2[7] = -1;
      abyte11[3] = abyte2;
      spr_u201C_ = abyte11;
      abyte11 = new byte[12][];
      flag = true;
      byte[] abyte3 = new byte[8];
      flag1 = true;
      abyte3[0] = 0;
      abyte3[1] = 30;
      abyte3[2] = 0;
      abyte3[3] = 30;
      abyte3[4] = 0;
      abyte3[5] = 14;
      abyte3[6] = 0;
      abyte3[7] = 14;
      abyte11[0] = abyte3;
      byte[] abyte4 = new byte[8];
      flag1 = true;
      abyte4[0] = 0;
      abyte4[1] = -32;
      abyte4[2] = 0;
      abyte4[3] = -32;
      abyte4[4] = 0;
      abyte4[5] = -16;
      abyte4[6] = 0;
      abyte4[7] = -16;
      abyte11[1] = abyte4;
      byte[] abyte5 = new byte[8];
      flag1 = true;
      abyte5[0] = 0;
      abyte5[1] = -2;
      abyte5[2] = 0;
      abyte5[3] = -2;
      abyte5[4] = 0;
      abyte5[5] = -2;
      abyte5[6] = 0;
      abyte5[7] = -2;
      abyte11[2] = abyte5;
      byte[] abyte6 = new byte[8];
      flag1 = true;
      abyte6[0] = 30;
      abyte6[1] = 0;
      abyte6[2] = 30;
      abyte6[3] = 0;
      abyte6[4] = 14;
      abyte6[5] = 0;
      abyte6[6] = 14;
      abyte6[7] = 0;
      abyte11[3] = abyte6;
      byte[] abyte7 = new byte[8];
      flag1 = true;
      abyte7[0] = 30;
      abyte7[1] = -32;
      abyte7[2] = 30;
      abyte7[3] = -32;
      abyte7[4] = 14;
      abyte7[5] = -16;
      abyte7[6] = 14;
      abyte7[7] = -16;
      abyte11[4] = abyte7;
      byte[] abyte8 = new byte[8];
      flag1 = true;
      abyte8[0] = 30;
      abyte8[1] = -2;
      abyte8[2] = 30;
      abyte8[3] = -2;
      abyte8[4] = 14;
      abyte8[5] = -2;
      abyte8[6] = 14;
      abyte8[7] = -2;
      abyte11[5] = abyte8;
      byte[] abyte9 = new byte[8];
      flag1 = true;
      abyte9[0] = -32;
      abyte9[1] = 0;
      abyte9[2] = -32;
      abyte9[3] = 0;
      abyte9[4] = -16;
      abyte9[5] = 0;
      abyte9[6] = -16;
      abyte9[7] = 0;
      abyte11[6] = abyte9;
      byte[] abyte10 = new byte[8];
      flag1 = true;
      abyte10[0] = -32;
      abyte10[1] = 30;
      abyte10[2] = -32;
      abyte10[3] = 30;
      abyte10[4] = -16;
      abyte10[5] = 14;
      abyte10[6] = -16;
      abyte10[7] = 14;
      abyte11[7] = abyte10;
      byte[] abyte12 = new byte[8];
      boolean flag2 = true;
      abyte12[0] = -32;
      abyte12[1] = -2;
      abyte12[2] = -32;
      abyte12[3] = -2;
      abyte12[4] = -16;
      abyte12[5] = -2;
      abyte12[6] = -16;
      abyte12[7] = -2;
      abyte11[8] = abyte12;
      abyte12 = new byte[8];
      flag2 = true;
      abyte12[0] = -2;
      abyte12[1] = 0;
      abyte12[2] = -2;
      abyte12[3] = 0;
      abyte12[4] = -2;
      abyte12[5] = 0;
      abyte12[6] = -2;
      abyte12[7] = 0;
      abyte11[9] = abyte12;
      abyte12 = new byte[8];
      flag2 = true;
      abyte12[0] = -2;
      abyte12[1] = 30;
      abyte12[2] = -2;
      abyte12[3] = 30;
      abyte12[4] = -2;
      abyte12[5] = 14;
      abyte12[6] = -2;
      abyte12[7] = 14;
      abyte11[10] = abyte12;
      abyte12 = new byte[8];
      flag2 = true;
      abyte12[0] = -2;
      abyte12[1] = -32;
      abyte12[2] = -2;
      abyte12[3] = -32;
      abyte12[4] = -2;
      abyte12[5] = -16;
      abyte12[6] = -2;
      abyte12[7] = -16;
      abyte11[11] = abyte12;
      spr_u2031_ = abyte11;
   }


   public sprfjia() {
      super();
      ((com.spire.presentation.packages.sprpzda)(this)).spr_u201D_ = 64;
      ((com.spire.presentation.packages.sprpzda)(this)).spr_u2026_ = 64;
      ((com.spire.presentation.packages.sprpzda)(this)).spr_u2031_ = 8;
      com.spire.presentation.packages.sprfuha[] recoveredValue0 = new com.spire.presentation.packages.sprfuha[1];
      ((com.spire.presentation.packages.sprpzda)(this)).spr_u2019_ = recoveredValue0;
      com.spire.presentation.packages.sprfuha[] recoveredValue1 = ((com.spire.presentation.packages.sprpzda)(this)).spr_u2019_;
      com.spire.presentation.packages.sprfuha recoveredValue3 = new com.spire.presentation.packages.sprfuha((int)(64), (int)(64), (int)(0));
      ((java.lang.Object[])(recoveredValue1))[0] = recoveredValue3;
      com.spire.presentation.packages.sprfuha[] recoveredValue4 = new com.spire.presentation.packages.sprfuha[1];
      ((com.spire.presentation.packages.sprpzda)(this)).spr_u00B6_ = recoveredValue4;
      com.spire.presentation.packages.sprfuha[] recoveredValue5 = ((com.spire.presentation.packages.sprpzda)(this)).spr_u00B6_;
      com.spire.presentation.packages.sprfuha recoveredValue7 = new com.spire.presentation.packages.sprfuha((int)(64), (int)(64), (int)(0));
      ((java.lang.Object[])(recoveredValue5))[0] = recoveredValue7;
      return;
   }
}
