package com.spire.presentation.packages;

import java.io.Serializable;

public class sprvxja implements Serializable {
   private String spr_u2026_;
   private sprnaka spr_u203C_;
   private String spr_u201D_;
   private static final long spr_u2031_ = -5551548644124109996L;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = (2 ^ 5) << 3;
      int k1 = 1 << 3 ^ 3 ^ 5;
      int l1 = 2 << 3 ^ 1;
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

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u201D_;
   }

   public void spr_uFE3B__u244A__uFEFF__u2014_/* $VF was: spr︻⑊﻿— */(sprnaka sprnaka) {
      this.spr_u203C_ = sprnaka;
   }

   public String spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2026_;
   }

   public void spr_u254B__u250E_/* $VF was: spr╋┎ */(String s) {
      this.spr_u2026_ = s;
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u201D_ = s;
   }

   public sprnaka spr_u2542__u2449__uFEFF__u2014_/* $VF was: spr╂⑉﻿— */() {
      return this.spr_u203C_;
   }
}
