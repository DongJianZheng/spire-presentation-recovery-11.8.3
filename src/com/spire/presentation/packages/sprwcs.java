package com.spire.presentation.packages;

public class sprwcs {
   private sprbbs spr_u2031_;

   public sprxls spr_u250A__u2545_/* $VF was: spr┊╅ */() {
      sprxls a;
      sprxls sprxlsx = a = new sprxls(sprpis.spr_u2020_, true);
      sprxlsx.spr_u2153__u2547_/* $VF was: spr⅓╇ */(new sprfcs(this.spr_u2031_.spr_u2580__u2509_/* $VF was: spr▀┉ */(), this.spr_u2031_.spr_u250E__u250A_/* $VF was: spr┎┊ */()));
      a.spr_u2153__u2547_/* $VF was: spr⅓╇ */(new sprfcs(this.spr_u2031_.spr_u2580__u2509_/* $VF was: spr▀┉ */(), this.spr_u2031_.spr_u2518__u250A_/* $VF was: spr┘┊ */()));
      sprxlsx.spr_u2153__u2547_/* $VF was: spr⅓╇ */(new sprfcs(this.spr_u2031_.spr_u2109__u2513_/* $VF was: spr℉┓ */(), this.spr_u2031_.spr_u2518__u250A_/* $VF was: spr┘┊ */()));
      sprxlsx.spr_u2153__u2547_/* $VF was: spr⅓╇ */(new sprfcs(this.spr_u2031_.spr_u2109__u2513_/* $VF was: spr℉┓ */(), this.spr_u2031_.spr_u250E__u250A_/* $VF was: spr┎┊ */()));
      sprxlsx.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      return sprxlsx;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 3 << 2 ^ 1;
      int k1 = (2 ^ 5) << 4 ^ 3;
      int l1 = 5 << 3 ^ 3 ^ 5;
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

   public sprwcs(sprbbs sprbbs) {
      this.spr_u2031_ = sprbbs;
   }

   public double spr_u2447__u2545_/* $VF was: spr⑇╅ */(double d0) {
      double a;
      if ((a = (this.spr_u2031_.spr_u2518__u250A_/* $VF was: spr┘┊ */() - d0) / this.spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) == 1.0) {
         a -= 1.0E-10;
      }

      return 1.0 - a;
   }

   public sprbbs spr_u2534__u2026_/* $VF was: spr┴… */() {
      return this.spr_u2031_;
   }

   public double spr_u25D1__u2545_/* $VF was: spr◑╅ */(double d0) {
      double a;
      if ((a = (this.spr_u2031_.spr_u2109__u2513_/* $VF was: spr℉┓ */() - d0) / this.spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) == 1.0) {
         a -= 1.0E-10;
      }

      return 1.0 - a;
   }

   public sprwcs(sprctr[] asprctr) {
      if (asprctr.length == 0) {
         this.spr_u2031_ = new sprbbs();
      } else {
         double d0 = Double.MAX_VALUE;
         double d1 = -Double.MAX_VALUE;
         double d2 = Double.MAX_VALUE;
         double d3 = -Double.MAX_VALUE;

         int a;
         for (int j = a = 0; j < asprctr.length; j = ++a) {
            sprctr ax;
            sprbbs axx;
            if ((axx = (ax = asprctr[a]).spr_u2156__u2543_/* $VF was: spr⅖╃ */()).spr_u2580__u2509_/* $VF was: spr▀┉ */() < d0) {
               d0 = axx.spr_u2580__u2509_/* $VF was: spr▀┉ */();
            }

            if (axx.spr_u2109__u2513_/* $VF was: spr℉┓ */() > d1) {
               d1 = axx.spr_u2109__u2513_/* $VF was: spr℉┓ */();
            }

            if (ax.spr_u244A__u2545_/* $VF was: spr⑊╅ */().spr_u2159__u2544_/* $VF was: spr⅙╄ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
               if (axx.spr_u250E__u250A_/* $VF was: spr┎┊ */() < d2) {
                  d2 = axx.spr_u250E__u250A_/* $VF was: spr┎┊ */();
               }

               if (axx.spr_u2518__u250A_/* $VF was: spr┘┊ */() > d3) {
                  d3 = axx.spr_u2518__u250A_/* $VF was: spr┘┊ */();
               }
            }
         }

         this.spr_u2031_ = new sprbbs(d0, d2, d1, d3);
      }
   }
}
