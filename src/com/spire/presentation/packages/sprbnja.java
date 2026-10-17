package com.spire.presentation.packages;

public final class sprbnja {
   private int spr_u203B_;
   private sprrgja spr_u00A7_;
   private int spr_u2046_;
   private float spr_u2122_;
   private int spr_u2021_;
   private int spr_u2022_;
   private int spr_u00AE_;
   private float spr_u00A9_;
   private sprcmja spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private sprrgja spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public void spr_u25D0__u233B__uFEFF__u2014_/* $VF was: spr◐⌻﻿— */(int i) {
      this.spr_u2046_ = i;
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2021_;
   }

   public void spr_u2508__u233C__uFEFF__u2014_/* $VF was: spr┈⌼﻿— */(int i, int j, int[] aint) {
      if (i >= 0 && i <= this.spr_u2021_ - 1 && j >= 0 && j <= this.spr_u203C_ - 1) {
         int k;
         if ((k = sprgmja.spr_u2581__u00AC__uFEFF__u2014_/* $VF was: spr▁¬﻿— */(this.spr_u2031_) >> 3) != 0) {
            int l = this.spr_u2046_;
            byte[] abyte = (byte[])this.spr_u00A7_.spr_u2542__u2326__uFEFF__u2014_/* $VF was: spr╂⌦﻿— */().spr_u2534__u00AE_/* $VF was: spr┴® */();
            int i1 = i * k + j * l;

            int j1;
            for (int k1 = j1 = 0; k1 < k; k1 = j1) {
               int l1 = j1;
               byte b0 = abyte[i1];
               i1++;
               j1++;
               aint[l1] = b0;
            }
         }
      } else {
         throw new ArrayIndexOutOfBoundsException(sprtma.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"-5\u007fztzb/yzb<-6b9f?izl(h;"));
      }
   }

   public int spr_u25D1__u251B_/* $VF was: spr◑┛ */() {
      return this.spr_u2046_;
   }

   public void spr_u2504__u00A7_/* $VF was: spr┄§ */(int i) {
      this.spr_u2021_ = i;
   }

   public sprrgja spr_u233A__u251C_/* $VF was: spr⌺├ */() {
      return this.spr_u00A7_;
   }

   public static int spr_u2500__u233B__uFEFF__u2014_/* $VF was: spr─⌻﻿— */(int i, int j, int k) {
      if (j < 8) {
         int j1 = 8 / j;
         int i1 = i / j1 + (i % j1 == 0 ? 0 : 1);
         return k - i1;
      } else {
         int l = j >> 3;
         return k - i * l;
      }
   }

   public void spr_u3027__u00A9__uFEFF__u2014_/* $VF was: spr〧©﻿— */(int i) {
      this.spr_u2031_ = i;
   }

   public void spr_u251E__u233B__uFEFF__u2014_/* $VF was: spr┞⌻﻿— */(sprrgja sprrgja) {
      this.spr_u00A7_ = sprrgja;
   }

   public void spr_u2046__u233B__uFEFF__u2014_/* $VF was: spr⁆⌻﻿— */(sprbnja sprbnja) {
      sprbnja.spr_u203C_ = this.spr_u203C_;
      sprbnja.spr_u2021_ = this.spr_u2021_;
      sprbnja.spr_u2031_ = this.spr_u2031_;
      sprbnja.spr_u00B6_ = this.spr_u00B6_;
      sprbnja.spr_u2046_ = this.spr_u2046_;
      sprbnja.spr_u00A7_ = new sprrgja(this.spr_u233A__u251C_/* $VF was: spr⌺├ */().spr_u2542__u2326__uFEFF__u2014_/* $VF was: spr╂⌦﻿— */());
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u203C_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 3 << 2 ^ 1;
      int l1 = (3 ^ 5) << 3 ^ 3;
      int i2 = (3 ^ 5) << 3 ^ 4;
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

   public sprbnja() {
   }

   public sprbnja(int i, int j, int k, int l, int i1, byte[] abyte) {
      this.spr_u203C_ = j;
      this.spr_u2021_ = i;
      this.spr_u2046_ = l;
      this.spr_u2031_ = k;
      this.spr_u00B6_ = i1;
      this.spr_u00A7_ = new sprrgja(sprvlca.spr_u2543__u2583_/* $VF was: spr╃▃ */(abyte));
   }

   public static int spr_u00A9__u233B__uFEFF__u2014_/* $VF was: spr©⌻﻿— */(int i, int j) {
      int k = i * j / 32;
      int l = i * j % 32;
      return k * 4 + (l > 0 ? 4 : 0);
   }

   public int spr_u2446__u2440_/* $VF was: spr⑆⑀ */() {
      return this.spr_u00B6_;
   }

   public void spr_u2328__u233B__uFEFF__u2014_/* $VF was: spr⌨⌻﻿— */(int i) {
      this.spr_u00B6_ = i;
   }

   public int spr_u2582__u2517_/* $VF was: spr▂┗ */() {
      return this.spr_u2031_;
   }

   public sprbnja spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      sprbnja sprbnja = new sprbnja();
      this.spr_u2046__u233B__uFEFF__u2014_/* $VF was: spr⁆⌻﻿— */(sprbnja);
      return sprbnja;
   }

   public void spr_u2519__u00A7_/* $VF was: spr┙§ */(int i) {
      this.spr_u203C_ = i;
   }
}
