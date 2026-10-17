package com.spire.presentation.packages;

public class sprxll {
   public int spr_u203C_;
   private final sprwn spr_u201D_;
   public byte[] spr_u2031_;

   public sprxll(sprwn sprwn) {
      this.spr_u201D_ = sprwn;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 << 3 ^ 3;
      int k1 = 5 << 4;
      int l1 = 5 << 4 ^ 2 << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public byte[] spr_u253F__u2046_/* $VF was: spr┿⁆ */() throws sprull {
      byte[] abyte = this.spr_u201D_.spr_u250A_/* $VF was: spr┊ */(this.spr_u2031_, 0, this.spr_u203C_);
      this.spr_u2504_/* $VF was: spr┄ */();
      return abyte;
   }

   public void spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */(boolean i, sprbj sprbj) {
      this.spr_u2504_/* $VF was: spr┄ */();
      this.spr_u201D_.spr_u25A8__uFEFF__u2014_/* $VF was: spr▨﻿— */((boolean)i, sprbj);
      byte[] abyte = new byte[this.spr_u201D_.spr_u2507_/* $VF was: spr┇ */() + (i ? 1 : 0)];
      boolean flag = true;
      this.spr_u2031_ = abyte;
      this.spr_u203C_ = 0;
   }

   public int spr_u2502_/* $VF was: spr│ */() {
      return this.spr_u201D_.spr_u2502_/* $VF was: spr│ */();
   }

   public int spr_u2501__u21A0_/* $VF was: spr━↠ */() {
      return this.spr_u203C_;
   }

   public sprwn spr_u2339__uFEFF__u2014_/* $VF was: spr⌹﻿— */() {
      return this.spr_u201D_;
   }

   public void spr_u2520__u21A1_/* $VF was: spr┠↡ */(byte[] abyte, int i, int j) {
      if (j != 0) {
         if (j < 0) {
            throw new IllegalArgumentException(sprbxp.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u007fA9[>G\u007fY{\u000f\u007f\u000fpJyNjFhJ>Fp_k[>C{Ay[v\u000e"));
         }

         if (this.spr_u203C_ + j > this.spr_u2031_.length) {
            throw new sprddl(
               sprzofa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0013e\u0006t\u001fa\u00061\u0006~Ra\u0000~\u0011t\u0001bR|\u0017b\u0001p\u0015tRe\u001d~R}\u001d\u007f\u00151\u0014~\u00001\u0011x\u0002y\u0017c"
               )
            );
         }

         System.arraycopy(abyte, i, this.spr_u2031_, this.spr_u203C_, j);
         this.spr_u203C_ += j;
      }
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      int i;
      if (this.spr_u2031_ != null) {
         for (int j = i = 0; j < this.spr_u2031_.length; j = i) {
            this.spr_u2031_[i++] = 0;
         }
      }

      this.spr_u203C_ = 0;
   }

   public void spr_u2019__u21A0_/* $VF was: spr’↠ */(byte i) {
      if (this.spr_u203C_ >= this.spr_u2031_.length) {
         throw new sprddl(sprbxp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f[jJs_j\u000fj@>_l@}Jm\\>B{\\mNyJ>[q@>CqAy\u000fx@l\u000f}FnG{]"));
      }

      this.spr_u2031_[this.spr_u203C_++] = (byte)i;
   }

   public int spr_u2507_/* $VF was: spr┇ */() {
      return this.spr_u201D_.spr_u2507_/* $VF was: spr┇ */();
   }
}
