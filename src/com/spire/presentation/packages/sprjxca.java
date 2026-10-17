package com.spire.presentation.packages;

public class sprjxca extends sprxdd {
   private final sprqk spr_u2031_;

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return i;
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprt, spraed.class)) {
         sprt = ((spraed)sprt).spr_u25D1_/* $VF was: spr◑ */();
      }

      this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
   }

   public byte[] spr_u2019__u21A0_/* $VF was: spr’↠ */(byte i) {
      byte[] abyte = new byte[1];
      boolean flag = true;
      abyte[0] = this.spr_u2031_.spr_u2536_/* $VF was: spr┶ */((byte)i);
      return abyte;
   }

   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2031_.spr_u2589_/* $VF was: spr▉ */();
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return 0;
   }

   public byte[] spr_u2520__u21A1_/* $VF was: spr┠↡ */(byte[] abyte, int i, int j) {
      if (j < 1) {
         return null;
      }

      byte[] abyte2 = new byte[j];
      boolean flag = true;
      byte[] abyte1 = abyte2;
      this.spr_u2031_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, 0);
      return abyte2;
   }

   public byte[] spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) {
      if (j < 1) {
         byte[] abyte2 = new byte[0];
         boolean flag = true;
         return abyte2;
      } else {
         byte[] abyte1 = this.spr_u2520__u21A1_/* $VF was: spr┠↡ */(abyte, i, j);
         this.spr_u2504_/* $VF was: spr┄ */();
         return abyte1;
      }
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      if (j < 1) {
         return 0;
      }

      if (j > 0) {
         this.spr_u2031_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
      }

      return j;
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) {
      if (j >= abyte.length) {
         throw new sprjkd(sprhyz.spr_u2156__u201C_/* $VF was: spr⅖“ */("j1q4p0%&p\"c!wdq+jdv,j6q"));
      }

      abyte[j] = this.spr_u2031_.spr_u2536_/* $VF was: spr┶ */((byte)i);
      return 1;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   public sprjxca(sprqk sprqk) {
      if (sprqk == null) {
         throw new sprkyja(sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("#;0:% "));
      }

      this.spr_u2031_ = sprqk;
   }

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return i;
   }

   public byte[] spr_u253F__u2046_/* $VF was: spr┿⁆ */() {
      this.spr_u2504_/* $VF was: spr┄ */();
      byte[] abyte = new byte[0];
      boolean flag = true;
      return abyte;
   }
}
