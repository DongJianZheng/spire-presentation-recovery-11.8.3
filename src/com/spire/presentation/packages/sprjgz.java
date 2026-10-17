package com.spire.presentation.packages;

import java.util.Locale;

public class sprjgz {
   public Double spr_u2026_;
   public String spr_u203C_;
   public float spr_u201D_;
   public Double spr_u2031_;

   public sprjgz() {
   }

   public sprjgz(sprzmz sprzmz, String s) {
      if (sprzmz != null) {
         this.spr_u2582__u2595_/* $VF was: spr▂▕ */(sprzmz, s);
      }
   }

   public void spr_u2527__u2591_/* $VF was: spr┧░ */(sprzmz sprzmz, String s) {
      if (!Double.isNaN(this.spr_u201D_) && !Double.isNaN(this.spr_u2031_) && !Double.isNaN(this.spr_u2026_)) {
         Locale locale3 = sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         String s3 = sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("W2u\u0018N\bH!S\u0003_");
         Object[] aobject1 = new Object[0];
         boolean flag1 = true;
         String.format(locale3, s3, aobject1);
         String s2 = sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013K\u0015[\u0013J\u0015[\u0013I\u0015");
         Object[] aobject = new Object[3];
         boolean flag = true;
         Locale locale = sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         String s4 = sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("W2s\u0003T\bH!S\u0003_");
         Object[] aobject2 = new Object[0];
         boolean flag2 = true;
         aobject[0] = String.format(locale, s4, aobject2);
         Locale locale1 = sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         s4 = sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0005$,\u0012\u001b\u000f\t\u0015\u000b\u001e*\u001e\u001c\f\r\u001e\u0006/\u001f\u0014$\u0012\u0006\u001e\u001b"
         );
         aobject2 = new Object[0];
         flag2 = true;
         aobject[1] = String.format(locale1, s4, aobject2);
         Locale locale2 = sprvfja.spr_u2522__u232C__uFEFF__u2014_/* $VF was: spr┢⌬﻿— */(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
         s4 = sprzaq.spr_u2156__u201C_/* $VF was: spr⅖“ */("W2u\u0018N\bH!S\u0003_");
         aobject2 = new Object[0];
         flag2 = true;
         aobject[2] = String.format(locale2, s4, aobject2);
         String a = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s2, aobject);
         sprzmz.spr_u252E__u253B_/* $VF was: spr┮┻ */(s, sprzmz.spr_u25A0__u250E_/* $VF was: spr■┎ */(), a);
      }
   }

   public void spr_u2595__u2595_/* $VF was: spr▕▕ */(double d0) {
      this.spr_u201D_ = (float)d0;
   }

   public void spr_u2500__u2595_/* $VF was: spr─▕ */(double d0) {
      this.spr_u2031_ = d0;
   }

   public double spr_u2122__u2595_/* $VF was: spr™▕ */() {
      return this.spr_u2026_;
   }

   public void spr_u2583__u2595_/* $VF was: spr▃▕ */(double d0) {
      this.spr_u2026_ = d0;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 2 << 1;
      int l1 = 5 << 3 ^ 4;
      int i2 = 5 << 4 ^ 3;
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

   public double spr_u201C__u2595_/* $VF was: spr“▕ */() {
      return this.spr_u2031_;
   }

   public double spr_u21C7__u25A0_/* $VF was: spr⇇■ */() {
      return this.spr_u201D_;
   }

   public void spr_u2582__u2595_/* $VF was: spr▂▕ */(sprzmz sprzmz, String s) {
      sprjgz sprjgz;
      if (sprzmz != null) {
         sprjgz = this;
         this.spr_u203C_ = sprzmz.spr_u258A__u253B_/* $VF was: spr▊┻ */(s, sprzmz.spr_u25A0__u250E_/* $VF was: spr■┎ */(), "0 0 0");
      } else {
         sprjgz = this;
         this.spr_u203C_ = "0 0 0";
      }

      String[] a;
      String[] astring1 = a = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(sprjgz.spr_u203C_, ' ');
      this.spr_u201D_ = sprpaia.spr_u258C__u215A_/* $VF was: spr▌⅚ */(a[0], sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
      this.spr_u2031_ = sprpkja.spr_u2120__u2530_/* $VF was: spr℠┰ */(a[1]);
      this.spr_u2026_ = sprpkja.spr_u2120__u2530_/* $VF was: spr℠┰ */(astring1[2]);
   }
}
