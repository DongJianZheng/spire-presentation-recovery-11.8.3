package com.spire.presentation.packages;

@sprtea
public class sprxro {
   private byte[] spr_u203C_;
   @sprtea
   public sprbnja spr_u201D_;
   private sprvkja spr_u2031_;

   public int spr_u2157__u251B_/* $VF was: spr⅗┛ */(int i) {
      return this.spr_u203C_[i * 4 + 1] & 0xFF;
   }

   public void spr_u2581__u2018_/* $VF was: spr▁‘ */() {
      sprtlia.spr_u2508__u222F__uFEFF__u2014_/* $VF was: spr┈∯﻿— */(this.spr_u203C_, 0, this.spr_u201D_.spr_u233A__u251C_/* $VF was: spr⌺├ */(), this.spr_u203C_.length);
      this.spr_u2031_.spr_u2326__u2120_/* $VF was: spr⌦℠ */(this.spr_u201D_);
   }

   public void spr_u253F__u251B_/* $VF was: spr┿┛ */(int i, int j, int k, int l, int i1) {
      i *= 4;
      this.spr_u203C_[i + 3] = (byte)j;
      this.spr_u203C_[i + 2] = (byte)k;
      this.spr_u203C_[i + 1] = (byte)l;
      this.spr_u203C_[i + 0] = (byte)i1;
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   public byte[] spr_u2554__u251B_/* $VF was: spr╔┛ */() {
      return this.spr_u203C_;
   }

   public int spr_u232E__u251C_/* $VF was: spr⌮├ */() {
      return this.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * this.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   public sprrgja spr_u233A__u251C_/* $VF was: spr⌺├ */() {
      return this.spr_u201D_.spr_u233A__u251C_/* $VF was: spr⌺├ */();
   }

   public int spr_u2120__u251B_/* $VF was: spr℠┛ */(int i) {
      return this.spr_u203C_[i * 4 + 2] & 0xFF;
   }

   public int spr_u2557__u251B_/* $VF was: spr╗┛ */(int i) {
      return this.spr_u203C_[i * 4] & 0xFF;
   }

   public int spr_u25D1__u251B_/* $VF was: spr◑┛ */() {
      return this.spr_u201D_.spr_u25D1__u251B_/* $VF was: spr◑┛ */();
   }

   @sprtea
   public sprxro(sprvkja sprvkja, sprbnja sprbnja) {
      this.spr_u2031_ = sprvkja;
      this.spr_u201D_ = sprbnja;
      byte[] abyte = new byte[this.spr_u201D_.spr_u25D1__u251B_/* $VF was: spr◑┛ */() * this.spr_u201D_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()];
      boolean flag = true;
      this.spr_u203C_ = abyte;
      sprtlia.spr_u2506__u222F__uFEFF__u2014_/* $VF was: spr┆∯﻿— */(this.spr_u201D_.spr_u233A__u251C_/* $VF was: spr⌺├ */(), this.spr_u203C_, 0, this.spr_u203C_.length);
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u201D_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 3 << 3 ^ 1;
      int l1 = 4 << 3 ^ 1;
      int i2 = (2 ^ 5) << 4 ^ 5;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   public int spr_u222B__u251C_/* $VF was: spr∫├ */(int i) {
      return this.spr_u203C_[i * 4 + 3] & 0xFF;
   }

   public void spr_u2019__u251C_/* $VF was: spr’├ */(int i, int j) {
      this.spr_u203C_[i * 4 + 3] = (byte)j;
   }
}
