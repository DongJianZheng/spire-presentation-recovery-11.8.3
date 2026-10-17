package com.spire.presentation.packages;

public class sprveca {
   private double spr_u201C_;
   public sprgeja spr_u2018_;
   private sprgeja spr_u2020_;
   private double spr_u2026_ ;
   private boolean spr_u203C_;
   private boolean spr_u201D_;
   private double spr_u2031_;

   public static double spr_u222C__u252B_/* $VF was: spr∬┫ */(double d0) {
      if (Math.abs(d0) > 360.0) {
         d0 %= 360.0;
      }

      if (d0 < 0.0) {
         d0 += 360.0;
      }

      return d0;
   }

   public boolean spr_u252A__u3020_/* $VF was: spr┪〠 */() {
      return this.spr_u201D_;
   }

      public sprveca(com.spire.presentation.packages.sprgeja arg0, com.spire.presentation.packages.sprgeja arg1, double arg2, double arg3, boolean arg4) {
      super();
      this.spr_u2026_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
      this.spr_u2018_ = arg0;
      this.spr_u2020_ = arg1;
      this.spr_u201C_ = arg2;
      this.spr_u2031_ = arg3;
      this.spr_u203C_ = arg4;
      return;
   }


   public double spr_u2533__u250B_/* $VF was: spr┳┋ */() {
      return this.spr_u2031_;
   }

   public float spr_u224B__u3020_/* $VF was: spr≋〠 */() {
      return 7.5F;
   }

   public sprgeja spr_u222D__u3020_/* $VF was: spr∭〠 */() {
      return this.spr_u2018_;
   }

   public double spr_u2557__u3020_/* $VF was: spr╗〠 */() {
      if (Double.isNaN(this.spr_u2026_)) {
         this.spr_u2026_ = spr_u2504__u3020_/* $VF was: spr┄〠 */(this.spr_u201C_, this.spr_u2031_, this.spr_u2020_);
      }

      return this.spr_u2026_;
   }

   public static double[] spr_u2042__u3027_/* $VF was: spr⁂〧 */(double d0, double d1, sprgeja sprgeja) {
      if (spryxp.spr_u2536__u2523_/* $VF was: spr┶┣ */(d1)) {
         double[] adouble2 = new double[1];
         boolean flag = true;
         adouble2[0] = 0.0;
         return adouble2;
      }

      double d2;
      int i;
      int l;
      if (d1 >= 10.0) {
         d2 = 1.0;
         l = i = (int)Math.ceil(d1);
      } else {
         d2 = d1 / 10.0;
         l = i = 10;
      }

      double[] adouble1 = new double[l];
      boolean flag1 = true;
      double[] adouble = adouble1;
      double d3 = d0;

      int a;
      for (int k = a = 0; k < i; k = a) {
         sprikn sprikn = new sprikn(sprgeja, d3, d2);
         sprsuja ax = sprikn.spr_u3004__u2509_/* $VF was: spr〄┉ */();
         sprsuja axx = sprikn.spr_u2525__u250A_/* $VF was: spr┥┊ */();
         sprsuja axxx = sprikn.spr_u250F__u232E_/* $VF was: spr┏⌮ */();
         double axxxx = Math.sqrt(Math.pow(axx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), 2.0) + Math.pow(axx.spr_u3181_() - ax.spr_u3181_(), 2.0));
         double axxxxx = Math.sqrt(
            Math.pow(axx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), 2.0) + Math.pow(axx.spr_u3181_() - axxx.spr_u3181_(), 2.0)
         );
         double d6 = Math.sqrt(Math.pow(axxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), 2.0) + Math.pow(axxx.spr_u3181_() - ax.spr_u3181_(), 2.0));
         double axxxxxx = (axxxx + axxxxx + d6) / 2.0;
         adouble[a] = Math.sqrt(axxxxxx * (axxxxxx - axxxx) * (axxxxxx - axxxxx) * (axxxxxx - d6));
         a++;
         d3 += d2;
      }

      return adouble;
   }

   public boolean spr_u251D__u3027_/* $VF was: spr┝〧 */() {
      return this.spr_u203C_;
   }

   public double spr_u00A9__u250B_/* $VF was: spr©┋ */() {
      return this.spr_u201C_;
   }

   public static double spr_u2504__u3020_/* $VF was: spr┄〠 */(double d0, double d1, sprgeja sprgeja) {
      if (spryxp.spr_u25D1__u2523_/* $VF was: spr◑┣ */(sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 1.0)) {
         return spr_u222C__u252B_/* $VF was: spr∬┫ */(d0 + d1 / 2.0);
      }

      double[] adouble = spr_u2042__u3027_/* $VF was: spr⁂〧 */(d0, d1, sprgeja);
      double d2 = 0.0;

      int a;
      for (int l = a = 0; l < adouble.length; l = a) {
         d2 += adouble[a++];
      }

      double d5 = d2 / 2.0;
      double d3 = 0.0;
      int j = 0;
      int k = j = 0;

      while (true) {
         if (k >= adouble.length) {
            k = j;
            break;
         }

         if ((d3 += adouble[j]) >= d5) {
            k = j;
            break;
         }

         k = ++j;
      }

      double d4 = (k + 1) * (d1 / adouble.length);
      return spr_u222C__u252B_/* $VF was: spr∬┫ */(d0 + d4);
   }

   public void spr_u258B__u3020_/* $VF was: spr▋〠 */(boolean i) {
      this.spr_u201D_ = (boolean)i;
   }
}
