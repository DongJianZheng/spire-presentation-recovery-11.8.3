package com.spire.presentation.packages;

public class sprbcda extends sprxdd {
   private final sprmla spr_u2031_;

   @Override
   public int spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(int i) {
      return this.spr_u2031_.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(i);
   }

   @Override
   public int spr_u257C_/* $VF was: spr╼ */() {
      return this.spr_u2031_.spr_u257C_/* $VF was: spr╼ */();
   }

   @Override
   public int spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */(byte i, byte[] abyte, int j) {
      return this.spr_u2031_.spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */((byte)i, abyte, j);
   }

   @Override
   public int spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(byte[] abyte, int i, int j, byte[] abyte1, int k) {
      return this.spr_u2031_.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, k);
   }

   public String spr_u2589_/* $VF was: spr▉ */() {
      return this.spr_u2031_.spr_u2589_/* $VF was: spr▉ */();
   }

   @Override
   public int spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(int i) {
      return this.spr_u2031_.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(i);
   }

   @Override
   public void spr_u2510_/* $VF was: spr┐ */(boolean i, sprt sprt) {
      if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprt, spraed.class)) {
         sprt = ((spraed)sprt).spr_u25D1_/* $VF was: spr◑ */();
      }

      this.spr_u2031_.spr_u2510_/* $VF was: spr┐ */((boolean)i, sprt);
   }

   public byte[] spr_u2520__u21A1_/* $VF was: spr┠↡ */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja(sprkyp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u001a\u0006\u0001\u0002"));
      }

      if (j < 1) {
         return null;
      }

      int k;
      byte[] abyte3;
      if ((k = this.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(j)) > 0) {
         abyte3 = new byte[k];
         boolean flag1 = true;
      } else {
         abyte3 = null;
      }

      byte[] abyte1 = abyte3;
      int l = this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, 0);
      if (k > 0 && l < k) {
         abyte3 = new byte[l];
         boolean flag = true;
         byte[] abyte2 = abyte3;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), 0, l);
         abyte1 = abyte2;
      }

      return abyte1;
   }

   public sprbcda(sprmla sprmla) {
      if (sprmla == null) {
         throw new sprkyja(sprliy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000eJ\u001dK\bQ"));
      }

      this.spr_u2031_ = sprmla;
   }

   public byte[] spr_u2019__u21A0_/* $VF was: spr’↠ */(byte i) {
      int j;
      byte[] abyte2;
      if ((j = this.spr_u2538__uFEFF__u2014_/* $VF was: spr┸﻿— */(1)) > 0) {
         abyte2 = new byte[j];
         boolean flag1 = true;
      } else {
         abyte2 = null;
      }

      byte[] abyte = abyte2;
      int k = this.spr_u00A9__uFEFF__u2014_/* $VF was: spr©﻿— */((byte)i, abyte, 0);
      if (j > 0 && k < j) {
         abyte2 = new byte[k];
         boolean flag = true;
         byte[] abyte1 = abyte2;
         sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, k);
         abyte = abyte1;
      }

      return abyte;
   }

   public byte[] spr_u2543__u2013_/* $VF was: spr╃– */(byte[] abyte, int i, int j) {
      if (abyte == null) {
         throw new sprkyja(sprkyp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f\u001a\u0006\u0001\u0002"));
      }

      int k = this.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(j);
      byte[] abyte3 = new byte[0];
      boolean flag = true;
      byte[] abyte1 = abyte3;
      if (k > 0) {
         abyte3 = new byte[k];
         flag = true;
         abyte1 = abyte3;
         int l = j > 0 ? this.spr_u257E__uFEFF__u2014_/* $VF was: spr╾﻿— */(abyte, i, j, abyte1, 0) : 0;
         if ((l = l + this.spr_u257E_/* $VF was: spr╾ */(abyte1, l)) < abyte1.length) {
            abyte3 = new byte[l];
            flag = true;
            byte[] abyte2 = abyte3;
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), 0, l);
            abyte1 = abyte2;
         }
      }

      return abyte1;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   public byte[] spr_u253F__u2046_/* $VF was: spr┿⁆ */() {
      byte[] abyte2 = new byte[0];
      boolean flag = true;
      byte[] abyte = abyte2;
      int i;
      if ((i = this.spr_u2584__uFEFF__u2014_/* $VF was: spr▄﻿— */(0)) > 0) {
         abyte2 = new byte[i];
         flag = true;
         abyte = abyte2;
         int j;
         if ((j = this.spr_u257E_/* $VF was: spr╾ */(abyte, 0)) < abyte.length) {
            abyte2 = new byte[j];
            flag = true;
            byte[] abyte1 = abyte2;
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, j);
            abyte = abyte1;
         }
      }

      return abyte;
   }

   @Override
   public int spr_u257E_/* $VF was: spr╾ */(byte[] abyte, int i) {
      return this.spr_u2031_.spr_u257E_/* $VF was: spr╾ */(abyte, i);
   }
}
