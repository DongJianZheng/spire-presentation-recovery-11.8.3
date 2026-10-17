package com.spire.presentation.packages;

public abstract class spruwha extends sprpzda {
   public static boolean spr_u2515__u222C__uFEFF__u2014_/* $VF was: spr┕∬﻿— */(byte[] abyte) {
      if (abyte == null) {
         throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\bN\u0011\u00026G\u0004")));
      }

      int i;
      if (abyte.length == 16) {
         for (int i1 = i = 0; i1 < 8; i1 = ++i) {
            if (abyte[i] != abyte[i + 8]) {
               return false;
            }
         }
      } else {
         if (abyte.length != 24) {
            throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprpoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("F`~|v2Zwh2]w\u007fuez")));
         }

         boolean flag = true;
         int j;
         int k = j = 0;

         while (true) {
            if (k >= 8) {
               
               break;
            }

            if (abyte[j] != abyte[j + 8]) {
               flag = false;
               break;
            }

            k = ++j;
         }

         if (!flag) {
            for (int l = j = 8; l < 16; l = ++j) {
               if (abyte[j] != abyte[j + 8]) {
                  return false;
               }
            }
         }
      }

      return true;
   }

   @Override
   public byte[] spr_u2447_/* $VF was: spr⑇ */() {
      if (this.spr_u00A9_ == null) {
         spruwha spruwha = this;
         this.spr_u258B__uFE3C_/* $VF was: spr▋︼ */();

         while (spr_u2515__u222C__uFEFF__u2014_/* $VF was: spr┕∬﻿— */(spruwha.spr_u00A9_)) {
            spruwha = this;
            this.spr_u258B__uFE3C_/* $VF was: spr▋︼ */();
         }
      }

      return (byte[])this.spr_u00A9_.clone();
   }

   @Override
   public void spr_u2501__u2022_/* $VF was: spr━• */(byte[] abyte) {
      if (abyte == null) {
         throw new sprkyja("Key");
      }

      if (spr_u2515__u222C__uFEFF__u2014_/* $VF was: spr┕∬﻿— */(abyte)) {
         throw new sprlcia(sprzxda.spr_u250D__u215E_/* $VF was: spr┍⅞ */(sprabi.spr_u2156__u201C_/* $VF was: spr⅖“ */("u\u0018C\u0016\u00026G\u0004")));
      }

      this.spr_u00A9_ = (byte[])abyte.clone();
   }

   public spruwha() {
      this.spr_u201D_ = 192;
      this.spr_u2026_ = 64;
      this.spr_u2031_ = 8;
      sprfuha[] asprfuha = new sprfuha[1];
      boolean flag = true;
      this.spr_u2019_ = asprfuha;
      boolean flag1 = false;
      this.spr_u2019_[0] = new sprfuha(128, 192, 64);
      asprfuha = new sprfuha[1];
      flag = true;
      this.spr_u00B6_ = asprfuha;
      this.spr_u00B6_[0] = new sprfuha(64, 64, 0);
   }

   public static spruwha spr_u2447__u203B_/* $VF was: spr⑇※ */() {
      return spr_u252D__u215B_/* $VF was: spr┭⅛ */("System.Security.Cryptography.TripleDES");
   }

   public static spruwha spr_u252D__u215B_/* $VF was: spr┭⅛ */(String s) {
      return (spruwha)sprheia.spr_u224C__u222D__uFEFF__u2014_/* $VF was: spr≌∭﻿— */(s);
   }
}
