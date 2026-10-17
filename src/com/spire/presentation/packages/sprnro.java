package com.spire.presentation.packages;

@sprtea
public class sprnro {
   private byte[] spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public int spr_u25D1__u251B_/* $VF was: spr◑┛ */() {
      return this.spr_u203C_;
   }

   public sprnro(sprbnja sprbnja) {
      this.spr_u2031_ = sprbnja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      this.spr_u201D_ = sprbnja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      this.spr_u203C_ = sprbnja.spr_u25D1__u251B_/* $VF was: spr◑┛ */();
      int i;
      byte[] abyte = new byte[i = sprbnja.spr_u25D1__u251B_/* $VF was: spr◑┛ */() * sprbnja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()];
      boolean flag = true;
      this.spr_u2026_ = abyte;
      sprtlia.spr_u2506__u222F__uFEFF__u2014_/* $VF was: spr┆∯﻿— */(sprbnja.spr_u233A__u251C_/* $VF was: spr⌺├ */(), this.spr_u2026_, 0, i);
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u201D_;
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2031_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int l1 = 5 << 3 ^ 2 ^ 5;
      int i2 = 5 << 3;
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

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      return this.spr_u2026_;
   }
}
