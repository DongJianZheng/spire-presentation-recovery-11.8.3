package com.spire.presentation.packages;

public final class sprqas {
   private sprocs spr_u203C_;
   private sprfcs spr_u201D_;
   private sprfcs spr_u2031_;

   public sprfcs spr_u2503__uFE34_/* $VF was: spr┃︴ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u257B__u2544_/* $VF was: spr╻╄ */(sprqas sprqas) {
      double a = this.spr_u2503__uFE34_/* $VF was: spr┃︴ */().spr_u3181_() - this.spr_u2578__u2545_/* $VF was: spr╸╅ */().spr_u3181_();
      double ax = this.spr_u2578__u2545_/* $VF was: spr╸╅ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - this.spr_u2503__uFE34_/* $VF was: spr┃︴ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double axx = sprqas.spr_u2503__uFE34_/* $VF was: spr┃︴ */().spr_u3181_() - sprqas.spr_u2578__u2545_/* $VF was: spr╸╅ */().spr_u3181_();
      double d3 = sprqas.spr_u2578__u2545_/* $VF was: spr╸╅ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprqas.spr_u2503__uFE34_/* $VF was: spr┃︴ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      return Math.abs(a * d3 - axx * ax) > 1.0E-6;
   }

   public sprfcs spr_u2578__u2545_/* $VF was: spr╸╅ */() {
      return this.spr_u2031_;
   }

   public sprfcs spr_u252F__u2544_/* $VF was: spr┯╄ */(sprqas sprqas) {
      double a = this.spr_u2503__uFE34_/* $VF was: spr┃︴ */().spr_u3181_() - this.spr_u2578__u2545_/* $VF was: spr╸╅ */().spr_u3181_();
      double d1 = this.spr_u2578__u2545_/* $VF was: spr╸╅ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - this.spr_u2503__uFE34_/* $VF was: spr┃︴ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double ax = a * this.spr_u2578__u2545_/* $VF was: spr╸╅ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + d1 * this.spr_u2578__u2545_/* $VF was: spr╸╅ */().spr_u3181_();
      double axx = sprqas.spr_u2503__uFE34_/* $VF was: spr┃︴ */().spr_u3181_() - sprqas.spr_u2578__u2545_/* $VF was: spr╸╅ */().spr_u3181_();
      double d4 = sprqas.spr_u2578__u2545_/* $VF was: spr╸╅ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprqas.spr_u2503__uFE34_/* $VF was: spr┃︴ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double d5 = axx * sprqas.spr_u2578__u2545_/* $VF was: spr╸╅ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + d4 * sprqas.spr_u2578__u2545_/* $VF was: spr╸╅ */().spr_u3181_();
      double axxx;
      if (Math.abs(axxx = a * d4 - axx * d1) < 1.0E-6) {
         throw new IllegalStateException(sprjdz.spr_u2156__u201C_/* $VF was: spr⅖“ */("Mp}fh{{j}z8nwwvj6"));
      }

      double d7 = (d4 * ax - d1 * d5) / axxx;
      double d8 = (a * d5 - axx * ax) / axxx;
      return new sprfcs(d7, d8);
   }

      public sprqas(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1) {
      super();
      ((com.spire.presentation.packages.sprqas)(this)).spr_u252E__u2544_((com.spire.presentation.packages.sprfcs)(arg0));
      ((com.spire.presentation.packages.sprqas)(this)).spr_u2583__u2545_((com.spire.presentation.packages.sprfcs)(arg1));
      this.spr_u203C_ = null;
      return;
   }


   public sprqas spr_u2519__u2506_/* $VF was: spr┙┆ */() {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u2557__u2545_/* $VF was: spr╗╅ */(this) : null;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 5 << 1;
      int k1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int l1 = 4 << 4 ^ 1 << 1;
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

   public sprqas spr_u215A__u2506_/* $VF was: spr⅚┆ */() {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u2446__u2545_/* $VF was: spr⑆╅ */(this) : null;
   }

   public void spr_u2583__u2545_/* $VF was: spr▃╅ */(sprfcs sprfcs) {
      this.spr_u201D_ = sprfcs;
   }

   public void spr_u252E__u2544_/* $VF was: spr┮╄ */(sprfcs sprfcs) {
      this.spr_u2031_ = sprfcs;
   }

      public sprqas(com.spire.presentation.packages.sprfcs arg0, com.spire.presentation.packages.sprfcs arg1, com.spire.presentation.packages.sprocs arg2) {
      super();
      ((com.spire.presentation.packages.sprqas)(this)).spr_u252E__u2544_((com.spire.presentation.packages.sprfcs)(arg0));
      ((com.spire.presentation.packages.sprqas)(this)).spr_u2583__u2545_((com.spire.presentation.packages.sprfcs)(arg1));
      this.spr_u203C_ = arg2;
      return;
   }


   public sprubs spr_u322F__u20E0__u2021_/* $VF was: spr㈯⃠‡ */() {
      return sprubs.spr_u232D__u2544_/* $VF was: spr⌭╄ */(this.spr_u2578__u2545_/* $VF was: spr╸╅ */(), this.spr_u2503__uFE34_/* $VF was: spr┃︴ */());
   }
}
