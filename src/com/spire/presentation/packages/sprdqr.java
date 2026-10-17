package com.spire.presentation.packages;

public class sprdqr {
   public static final double spr_u2020_ = 180.0 / Math.PI;
   public static final double spr_u2026_ = Math.PI / 180.0;
   private static final double spr_u203C_ = 1.0E-5F;
   public static final double spr_u201D_ = 100000.0;
   private static final double spr_u2031_ = 1.0E-7;

   public static double spr_u25A7__u253D_/* $VF was: spr▧┽ */(sprzlr sprzlr, spronr spronr, spronr[] aspronr) {
      double a = sprzlr.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      double ax = sprzlr.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      double axx = spronr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double d3 = spronr.spr_u3181_();
      if (ax > a) {
         a = sprzlr.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         ax = sprzlr.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         axx = spronr.spr_u3181_();
         d3 = spronr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      }

      double d4 = Math.abs(axx);
      double d5 = Math.abs(d3);
      double d6 = 0.0;
      double d7 = 0.0;
      double[] adouble2 = new double[1];
      boolean flag = true;
      adouble2[0] = d6;
      double[] adouble = adouble2;
      adouble2 = new double[1];
      flag = true;
      adouble2[0] = d7;
      double[] adouble1 = adouble2;
      double axxx = spr_u25A0__u253D_/* $VF was: spr■┽ */(a, ax, d4, d5, adouble, adouble1);
      d6 = adouble[0];
      d7 = adouble1[0];
      if (axx < 0.0) {
         d6 = -d6;
      }

      if (d3 < 0.0) {
         d7 = -d7;
      }

      aspronr[0] = sprzlr.spr_u222B__u00AC_/* $VF was: spr∫¬ */() < sprzlr.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() ? new spronr(d7, d6) : new spronr(d6, d7);
      return axxx;
   }

   public static com.spire.presentation.packages.sprzlr spr_u222F__u253E_(com.spire.presentation.packages.sprzlr arg0, double arg1, com.spire.presentation.packages.sprrnr[] arg2) {
      double recoveredValue0 = ((com.spire.presentation.packages.sprzlr)(arg0)).spr_u222B__u00AC_();
      double recoveredValue1 = ((com.spire.presentation.packages.sprzlr)(arg0)).spr_u2525__uFEFF__u2014_();
      com.spire.presentation.packages.sprzlr recoveredValue2 = com.spire.presentation.packages.sprdqr.spr_u2539__u253D_((double)(recoveredValue0), (double)(recoveredValue1), (double)(arg1));
      com.spire.presentation.packages.sprzlr recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprrnr recoveredValue4 = com.spire.presentation.packages.sprdqr.spr_u25D1__u253E_((com.spire.presentation.packages.sprzlr)(recoveredValue3), (double)(arg1));
      ((java.lang.Object[])(arg2))[0] = recoveredValue4;
      return (com.spire.presentation.packages.sprzlr)(recoveredValue3);
   }

   public static double spr_u257E__u253D_/* $VF was: spr╾┽ */(double d0) {
      double a;
      if ((a = d0 % 360.0) < 0.0) {
         a += 360.0;
      }

      return a;
   }

      public static boolean spr_u2526__u253E_(com.spire.presentation.packages.spronr arg0, com.spire.presentation.packages.spronr arg1, com.spire.presentation.packages.spronr arg2) {
      boolean recoveredValue0 = com.spire.presentation.packages.sprdqr.spr_u2583__u253D_((com.spire.presentation.packages.spronr)(arg0), (com.spire.presentation.packages.spronr)(arg2), (double)(9.999999747378752e-06D));
      if (!((recoveredValue0 ? 1 : 0) == 0)) {
         return ((1 & 1) != 0);
      }
      boolean recoveredValue1 = com.spire.presentation.packages.sprdqr.spr_u2583__u253D_((com.spire.presentation.packages.spronr)(arg1), (com.spire.presentation.packages.spronr)(arg2), (double)(9.999999747378752e-06D));
      if (!((recoveredValue1 ? 1 : 0) == 0)) {
         return ((1 & 1) != 0);
      }
      com.spire.presentation.packages.spronr recoveredValue9 = new com.spire.presentation.packages.spronr((double)((((((com.spire.presentation.packages.spronr)(arg1)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.spronr)(arg0)).spr_u2546__uFEFF__u2014_())))), (double)((((((com.spire.presentation.packages.spronr)(arg1)).spr_u3181_()) - (((com.spire.presentation.packages.spronr)(arg0)).spr_u3181_())))));
      com.spire.presentation.packages.spronr recoveredValue10 = recoveredValue9;
      com.spire.presentation.packages.spronr recoveredValue18 = new com.spire.presentation.packages.spronr((double)((((((com.spire.presentation.packages.spronr)(arg2)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.spronr)(arg0)).spr_u2546__uFEFF__u2014_())))), (double)((((((com.spire.presentation.packages.spronr)(arg2)).spr_u3181_()) - (((com.spire.presentation.packages.spronr)(arg0)).spr_u3181_())))));
      com.spire.presentation.packages.spronr recoveredValue19 = recoveredValue18;
      com.spire.presentation.packages.spronr recoveredValue27 = new com.spire.presentation.packages.spronr((double)((((((com.spire.presentation.packages.spronr)(arg2)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.spronr)(arg1)).spr_u2546__uFEFF__u2014_())))), (double)((((((com.spire.presentation.packages.spronr)(arg2)).spr_u3181_()) - (((com.spire.presentation.packages.spronr)(arg1)).spr_u3181_())))));
      com.spire.presentation.packages.spronr recoveredValue28 = recoveredValue27;
      double recoveredValue29 = ((com.spire.presentation.packages.spronr)(recoveredValue10)).spr_u2546__uFEFF__u2014_();
      double recoveredValue30 = ((com.spire.presentation.packages.spronr)(recoveredValue19)).spr_u3181_();
      double recoveredValue31 = (recoveredValue29 * recoveredValue30);
      double recoveredValue32 = ((com.spire.presentation.packages.spronr)(recoveredValue19)).spr_u2546__uFEFF__u2014_();
      double recoveredValue33 = ((com.spire.presentation.packages.spronr)(recoveredValue10)).spr_u3181_();
      double recoveredValue34 = (recoveredValue32 * recoveredValue33);
      double recoveredValue35 = (recoveredValue31 - recoveredValue34);
      double recoveredValue36 = recoveredValue35;
      double recoveredValue37 = ((com.spire.presentation.packages.spronr)(recoveredValue10)).spr_u2546__uFEFF__u2014_();
      double recoveredValue38 = ((com.spire.presentation.packages.spronr)(recoveredValue19)).spr_u2546__uFEFF__u2014_();
      double recoveredValue39 = (recoveredValue37 * recoveredValue38);
      double recoveredValue40 = ((com.spire.presentation.packages.spronr)(recoveredValue10)).spr_u3181_();
      double recoveredValue41 = ((com.spire.presentation.packages.spronr)(recoveredValue19)).spr_u3181_();
      double recoveredValue42 = (recoveredValue40 * recoveredValue41);
      double recoveredValue43 = (recoveredValue39 + recoveredValue42);
      double recoveredValue44 = recoveredValue43;
      double recoveredValue45 = ((com.spire.presentation.packages.spronr)(recoveredValue10)).spr_u2546__uFEFF__u2014_();
      double recoveredValue46 = ((com.spire.presentation.packages.spronr)(recoveredValue28)).spr_u2546__uFEFF__u2014_();
      double recoveredValue47 = (recoveredValue45 * recoveredValue46);
      double recoveredValue48 = ((com.spire.presentation.packages.spronr)(recoveredValue10)).spr_u3181_();
      double recoveredValue49 = ((com.spire.presentation.packages.spronr)(recoveredValue28)).spr_u3181_();
      double recoveredValue50 = (recoveredValue48 * recoveredValue49);
      double recoveredValue51 = (recoveredValue47 + recoveredValue50);
      double recoveredValue52 = recoveredValue51;
      boolean recoveredValue53 = com.spire.presentation.packages.sprdqr.spr_u2021__u253E_((double)(recoveredValue36), (double)(1e-07D));
      if ((recoveredValue53 ? 1 : 0) == 0) {
         return ((0 & 1) != 0);
      } else {
         int recoveredValue54 = (recoveredValue44 > -1e-07D ? 1 : recoveredValue44 == -1e-07D ? 0 : -1);
         if (recoveredValue54 <= 0) {
            return ((0 & 1) != 0);
         } else {
            int recoveredValue55 = (recoveredValue52 < 1e-07D ? -1 : recoveredValue52 == 1e-07D ? 0 : 1);
            if (!(recoveredValue55 >= 0)) {
               return ((1 & 1) != 0);
            }
            return ((0 & 1) != 0);
         }
      }
   }


   public static spronr spr_u2522__u253D_/* $VF was: spr┢┽ */(sprrnr sprrnr, spronr spronr) {
      double a = sprrnr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double ax = sprrnr.spr_u2109__u2513_/* $VF was: spr℉┓ */();
      double axx = sprrnr.spr_u3181_();
      double axxx = sprrnr.spr_u2518__u250A_/* $VF was: spr┘┊ */();
      double axxxx = a + (ax - a) / 2.0;
      double axxxxx = axx + (axxx - axx) / 2.0;
      double axxxxxx = spronr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double axxxxxxx = spronr.spr_u3181_();
      int axxxxxxxx = spr_u2542__u253D_/* $VF was: spr╂┽ */(sprrnr, axxxx, axxxxx);
      int j = spr_u2542__u253D_/* $VF was: spr╂┽ */(sprrnr, axxxxxx, axxxxxxx);

      while ((axxxxxxxx | j) != 0 && (axxxxxxxx & j) == 0) {
         int k = axxxxxxxx != sprtlr.spr_u2031_.spr_u2540_/* $VF was: spr╀ */() ? axxxxxxxx : j;
         double d8;
         double d9;
         int l;
         if ((k & sprtlr.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()) == sprtlr.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()) {
            d8 = axxxx + (axxxxxx - axxxx) * (axx - axxxxx) / (axxxxxxx - axxxxx);
            d9 = axx;
            l = k;
         } else if ((k & sprtlr.spr_u201D_.spr_u2540_/* $VF was: spr╀ */()) == sprtlr.spr_u201D_.spr_u2540_/* $VF was: spr╀ */()) {
            d8 = axxxx + (axxxxxx - axxxx) * (axxx - axxxxx) / (axxxxxxx - axxxxx);
            d9 = axxx;
            l = k;
         } else if ((k & sprtlr.spr_u203C_.spr_u2540_/* $VF was: spr╀ */()) == sprtlr.spr_u203C_.spr_u2540_/* $VF was: spr╀ */()) {
            d9 = axxxxx + (axxxxxxx - axxxxx) * (ax - axxxx) / (axxxxxx - axxxx);
            d8 = ax;
            l = k;
         } else if ((k & sprtlr.spr_u201C_.spr_u2540_/* $VF was: spr╀ */()) == sprtlr.spr_u201C_.spr_u2540_/* $VF was: spr╀ */()) {
            d9 = axxxxx + (axxxxxxx - axxxxx) * (a - axxxx) / (axxxxxx - axxxx);
            d8 = a;
            l = k;
         } else {
            d8 = 0.0;
            d9 = 0.0;
            l = k;
         }

         if (l == axxxxxxxx) {
            axxxx = d8;
            axxxxx = d9;
            axxxxxxxx = spr_u2542__u253D_/* $VF was: spr╂┽ */(sprrnr, axxxx, axxxxx);
         } else {
            axxxxxx = d8;
            axxxxxxx = d9;
            j = spr_u2542__u253D_/* $VF was: spr╂┽ */(sprrnr, axxxxxx, axxxxxxx);
         }
      }

      return new spronr(axxxxxx, axxxxxxx);
   }

      public static int spr_u21C6__u253E_(com.spire.presentation.packages.spronr arg0, com.spire.presentation.packages.spronr arg1, com.spire.presentation.packages.spronr arg2, com.spire.presentation.packages.spronr arg3, com.spire.presentation.packages.spronr[] arg4) {
      double recoveredValue0 = ((com.spire.presentation.packages.spronr)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue1 = ((com.spire.presentation.packages.spronr)(arg1)).spr_u2546__uFEFF__u2014_();
      double recoveredValue2 = (recoveredValue0 - recoveredValue1);
      double recoveredValue3 = ((com.spire.presentation.packages.spronr)(arg3)).spr_u3181_();
      double recoveredValue4 = ((com.spire.presentation.packages.spronr)(arg2)).spr_u3181_();
      double recoveredValue5 = (recoveredValue3 - recoveredValue4);
      double recoveredValue6 = (recoveredValue2 * recoveredValue5);
      double recoveredValue7 = ((com.spire.presentation.packages.spronr)(arg0)).spr_u3181_();
      double recoveredValue8 = ((com.spire.presentation.packages.spronr)(arg1)).spr_u3181_();
      double recoveredValue9 = (recoveredValue7 - recoveredValue8);
      double recoveredValue10 = ((com.spire.presentation.packages.spronr)(arg3)).spr_u2546__uFEFF__u2014_();
      double recoveredValue11 = ((com.spire.presentation.packages.spronr)(arg2)).spr_u2546__uFEFF__u2014_();
      double recoveredValue12 = (recoveredValue10 - recoveredValue11);
      double recoveredValue13 = (recoveredValue9 * recoveredValue12);
      double recoveredValue14 = (recoveredValue6 - recoveredValue13);
      double recoveredValue15 = recoveredValue14;
      double recoveredValue16 = ((com.spire.presentation.packages.spronr)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue17 = ((com.spire.presentation.packages.spronr)(arg2)).spr_u2546__uFEFF__u2014_();
      double recoveredValue18 = (recoveredValue16 - recoveredValue17);
      double recoveredValue19 = ((com.spire.presentation.packages.spronr)(arg3)).spr_u3181_();
      double recoveredValue20 = ((com.spire.presentation.packages.spronr)(arg2)).spr_u3181_();
      double recoveredValue21 = (recoveredValue19 - recoveredValue20);
      double recoveredValue22 = (recoveredValue18 * recoveredValue21);
      double recoveredValue23 = ((com.spire.presentation.packages.spronr)(arg0)).spr_u3181_();
      double recoveredValue24 = ((com.spire.presentation.packages.spronr)(arg2)).spr_u3181_();
      double recoveredValue25 = (recoveredValue23 - recoveredValue24);
      double recoveredValue26 = ((com.spire.presentation.packages.spronr)(arg3)).spr_u2546__uFEFF__u2014_();
      double recoveredValue27 = ((com.spire.presentation.packages.spronr)(arg2)).spr_u2546__uFEFF__u2014_();
      double recoveredValue28 = (recoveredValue26 - recoveredValue27);
      double recoveredValue29 = (recoveredValue25 * recoveredValue28);
      double recoveredValue30 = (recoveredValue22 - recoveredValue29);
      double recoveredValue31 = recoveredValue30;
      double recoveredValue32 = java.lang.Math.abs((double)(recoveredValue15));
      int recoveredValue33 = (recoveredValue32 < 1e-07D ? -1 : recoveredValue32 == 1e-07D ? 0 : 1);
      if (!(recoveredValue33 >= 0)) {
         com.spire.presentation.packages.spronr recoveredValue35 = new com.spire.presentation.packages.spronr();
         ((java.lang.Object[])(arg4))[0] = recoveredValue35;
         return (int)(0);
      }
      double recoveredValue36 = (recoveredValue31 / recoveredValue15);
      double recoveredValue37 = recoveredValue36;
      com.spire.presentation.packages.spronr recoveredValue51 = new com.spire.presentation.packages.spronr((double)((((((com.spire.presentation.packages.spronr)(arg0)).spr_u2546__uFEFF__u2014_()) + ((recoveredValue37 * (((((com.spire.presentation.packages.spronr)(arg1)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.spronr)(arg0)).spr_u2546__uFEFF__u2014_())))))))), (double)((((((com.spire.presentation.packages.spronr)(arg0)).spr_u3181_()) + ((recoveredValue37 * (((((com.spire.presentation.packages.spronr)(arg1)).spr_u3181_()) - (((com.spire.presentation.packages.spronr)(arg0)).spr_u3181_())))))))));
      ((java.lang.Object[])(arg4))[0] = recoveredValue51;
      return (int)(1);
   }


   public static boolean spr_u258B__u253D_/* $VF was: spr▋┽ */(sprrjr sprrjr) {
      return sprrjr.spr_u2540_/* $VF was: spr╀ */() >= sprrjr.spr_u2449_.spr_u2540_/* $VF was: spr╀ */()
         && sprrjr.spr_u2540_/* $VF was: spr╀ */() <= sprrjr.spr_u2021_.spr_u2540_/* $VF was: spr╀ */();
   }

      public static boolean spr_u2153__u253D_(com.spire.presentation.packages.spronr arg0, double arg1, com.spire.presentation.packages.spronr arg2, com.spire.presentation.packages.spronr arg3, com.spire.presentation.packages.spronr[] arg4) {
      com.spire.presentation.packages.sprgpr recoveredValue7 = new com.spire.presentation.packages.sprgpr((double)((((((com.spire.presentation.packages.spronr)(arg3)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.spronr)(arg2)).spr_u2546__uFEFF__u2014_())))), (double)((((((com.spire.presentation.packages.spronr)(arg3)).spr_u3181_()) - (((com.spire.presentation.packages.spronr)(arg2)).spr_u3181_())))));
      com.spire.presentation.packages.sprgpr recoveredValue8 = recoveredValue7;
      java.lang.Object recoveredValue9 = null;
      com.spire.presentation.packages.spronr[] recoveredValue10 = new com.spire.presentation.packages.spronr[1];
      ((java.lang.Object[])(recoveredValue10))[0] = recoveredValue9;
      com.spire.presentation.packages.spronr[] recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.spronr recoveredValue21 = new com.spire.presentation.packages.spronr((double)((((((com.spire.presentation.packages.spronr)(arg0)).spr_u2546__uFEFF__u2014_()) + (((com.spire.presentation.packages.sprgpr)((((com.spire.presentation.packages.sprgpr)(recoveredValue8)).spr_u2553__u253E_()))).spr_u2595__u253E_())))), (double)((((((com.spire.presentation.packages.spronr)(arg0)).spr_u3181_()) + (((com.spire.presentation.packages.sprgpr)((((com.spire.presentation.packages.sprgpr)(recoveredValue8)).spr_u2553__u253E_()))).spr_u3180__u253D_())))));
      int recoveredValue22 = com.spire.presentation.packages.sprdqr.spr_u21C6__u253E_((com.spire.presentation.packages.spronr)(arg0), (com.spire.presentation.packages.spronr)(recoveredValue21), (com.spire.presentation.packages.spronr)(arg2), (com.spire.presentation.packages.spronr)(arg3), (com.spire.presentation.packages.spronr[])(recoveredValue11));
      if (recoveredValue22 <= 0) {
         int recoveredValue23 = 0;
         com.spire.presentation.packages.spronr recoveredValue24 = recoveredValue11[0];
         com.spire.presentation.packages.spronr recoveredValue25 = recoveredValue24;
         if (recoveredValue23 == 0) {
            com.spire.presentation.packages.spronr recoveredValue27 = new com.spire.presentation.packages.spronr();
            ((java.lang.Object[])(arg4))[0] = recoveredValue27;
            return ((0 & 1) != 0);
         } else {
            double recoveredValue28 = com.spire.presentation.packages.sprdqr.spr_u2529__u253E_((com.spire.presentation.packages.spronr)(recoveredValue25), (com.spire.presentation.packages.spronr)(arg0));
            double recoveredValue29 = recoveredValue28;
            double recoveredValue30 = (arg1 * arg1);
            double recoveredValue31 = (recoveredValue29 * recoveredValue29);
            double recoveredValue32 = (recoveredValue30 - recoveredValue31);
            double recoveredValue33 = java.lang.Math.sqrt((double)(recoveredValue32));
            double recoveredValue34 = recoveredValue33;
            com.spire.presentation.packages.sprgpr recoveredValue35 = ((com.spire.presentation.packages.sprgpr)(recoveredValue8)).spr_u253D__u203C_();
            com.spire.presentation.packages.sprgpr recoveredValue36 = recoveredValue35;
            com.spire.presentation.packages.spronr recoveredValue46 = new com.spire.presentation.packages.spronr((double)((((((com.spire.presentation.packages.spronr)(recoveredValue25)).spr_u2546__uFEFF__u2014_()) - (((((com.spire.presentation.packages.sprgpr)(recoveredValue36)).spr_u2595__u253E_()) * recoveredValue34))))), (double)((((((com.spire.presentation.packages.spronr)(recoveredValue25)).spr_u3181_()) - (((((com.spire.presentation.packages.sprgpr)(recoveredValue36)).spr_u3180__u253D_()) * recoveredValue34))))));
            ((java.lang.Object[])(arg4))[0] = recoveredValue46;
            com.spire.presentation.packages.spronr recoveredValue47 = arg4[0];
            boolean recoveredValue48 = com.spire.presentation.packages.sprdqr.spr_u2526__u253E_((com.spire.presentation.packages.spronr)(arg2), (com.spire.presentation.packages.spronr)(arg3), (com.spire.presentation.packages.spronr)(recoveredValue47));
            if (!((recoveredValue48 ? 1 : 0) == 0)) {
               return ((1 & 1) != 0);
            }
            com.spire.presentation.packages.spronr recoveredValue50 = new com.spire.presentation.packages.spronr();
            ((java.lang.Object[])(arg4))[0] = recoveredValue50;
            return ((0 & 1) != 0);
         }
      } else {
         int recoveredValue51 = 1;
         com.spire.presentation.packages.spronr recoveredValue52 = recoveredValue11[0];
         com.spire.presentation.packages.spronr recoveredValue53 = recoveredValue52;
         if (recoveredValue51 == 0) {
            com.spire.presentation.packages.spronr recoveredValue55 = new com.spire.presentation.packages.spronr();
            ((java.lang.Object[])(arg4))[0] = recoveredValue55;
            return ((0 & 1) != 0);
         } else {
            double recoveredValue56 = com.spire.presentation.packages.sprdqr.spr_u2529__u253E_((com.spire.presentation.packages.spronr)(recoveredValue53), (com.spire.presentation.packages.spronr)(arg0));
            double recoveredValue57 = recoveredValue56;
            double recoveredValue58 = (arg1 * arg1);
            double recoveredValue59 = (recoveredValue57 * recoveredValue57);
            double recoveredValue60 = (recoveredValue58 - recoveredValue59);
            double recoveredValue61 = java.lang.Math.sqrt((double)(recoveredValue60));
            double recoveredValue62 = recoveredValue61;
            com.spire.presentation.packages.sprgpr recoveredValue63 = ((com.spire.presentation.packages.sprgpr)(recoveredValue8)).spr_u253D__u203C_();
            com.spire.presentation.packages.sprgpr recoveredValue64 = recoveredValue63;
            com.spire.presentation.packages.spronr recoveredValue74 = new com.spire.presentation.packages.spronr((double)((((((com.spire.presentation.packages.spronr)(recoveredValue53)).spr_u2546__uFEFF__u2014_()) - (((((com.spire.presentation.packages.sprgpr)(recoveredValue64)).spr_u2595__u253E_()) * recoveredValue62))))), (double)((((((com.spire.presentation.packages.spronr)(recoveredValue53)).spr_u3181_()) - (((((com.spire.presentation.packages.sprgpr)(recoveredValue64)).spr_u3180__u253D_()) * recoveredValue62))))));
            ((java.lang.Object[])(arg4))[0] = recoveredValue74;
            com.spire.presentation.packages.spronr recoveredValue75 = arg4[0];
            boolean recoveredValue76 = com.spire.presentation.packages.sprdqr.spr_u2526__u253E_((com.spire.presentation.packages.spronr)(arg2), (com.spire.presentation.packages.spronr)(arg3), (com.spire.presentation.packages.spronr)(recoveredValue75));
            if (!((recoveredValue76 ? 1 : 0) == 0)) {
               return ((1 & 1) != 0);
            }
            com.spire.presentation.packages.spronr recoveredValue78 = new com.spire.presentation.packages.spronr();
            ((java.lang.Object[])(arg4))[0] = recoveredValue78;
            return ((0 & 1) != 0);
         }
      }
   }


   public static boolean spr_uFE34__u253E_/* $VF was: spr︴┾ */(sprrjr sprrjr) {
      return sprrjr == sprrjr.spr_u2026_ || sprrjr == sprrjr.spr_u2505_;
   }

   public static double spr_u253F__u253D_/* $VF was: spr┿┽ */(double d0) {
      return d0 * 360.0 / 127.0;
   }

   public static spronr spr_u2539__u253E_/* $VF was: spr┹┾ */(sprrnr sprrnr, spronr spronr) {
      double a = Math.max(sprrnr.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprrnr.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) / 2.0;
      spronr spronrx = sprrnr.spr_u250F__u232E_/* $VF was: spr┏⌮ */();
      sprgpr ax;
      sprgpr sprgprx = spr_u2021__u253E_/* $VF was: spr‡┾ */((ax = spronr.spr_u2327__u253E_/* $VF was: spr⌧┾ */(spronr, spronrx)).spr_u2031__u2013_/* $VF was: spr‱– */(), 1.0E-6)
         ? new sprgpr()
         : sprgpr.spr_u25CD__u253E_/* $VF was: spr◍┾ */(ax.spr_u253D__u203C_/* $VF was: spr┽‼ */(), a);
      return new spronr(spronrx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprgprx.spr_u2595__u253E_/* $VF was: spr▕┾ */(), spronrx.spr_u3181_() + sprgprx.spr_u3180__u253D_/* $VF was: sprㆀ┽ */());
   }

   public static boolean spr_u2528__u253E_/* $VF was: spr┨┾ */(sprrjr sprrjr) {
      return sprrjr == sprrjr.spr_u2031_ || sprrjr == sprrjr.spr_u222F_;
   }

      public static int spr_u25A1__u253E_(com.spire.presentation.packages.spronr arg0, com.spire.presentation.packages.spronr arg1, com.spire.presentation.packages.spronr arg2, com.spire.presentation.packages.spronr arg3, com.spire.presentation.packages.spronr[] arg4) {
      double recoveredValue0 = 1e-07D;
      double recoveredValue1 = ((com.spire.presentation.packages.spronr)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue2 = ((com.spire.presentation.packages.spronr)(arg1)).spr_u2546__uFEFF__u2014_();
      double recoveredValue3 = (recoveredValue1 - recoveredValue2);
      double recoveredValue4 = ((com.spire.presentation.packages.spronr)(arg3)).spr_u3181_();
      double recoveredValue5 = ((com.spire.presentation.packages.spronr)(arg2)).spr_u3181_();
      double recoveredValue6 = (recoveredValue4 - recoveredValue5);
      double recoveredValue7 = (recoveredValue3 * recoveredValue6);
      double recoveredValue8 = ((com.spire.presentation.packages.spronr)(arg0)).spr_u3181_();
      double recoveredValue9 = ((com.spire.presentation.packages.spronr)(arg1)).spr_u3181_();
      double recoveredValue10 = (recoveredValue8 - recoveredValue9);
      double recoveredValue11 = ((com.spire.presentation.packages.spronr)(arg3)).spr_u2546__uFEFF__u2014_();
      double recoveredValue12 = ((com.spire.presentation.packages.spronr)(arg2)).spr_u2546__uFEFF__u2014_();
      double recoveredValue13 = (recoveredValue11 - recoveredValue12);
      double recoveredValue14 = (recoveredValue10 * recoveredValue13);
      double recoveredValue15 = (recoveredValue7 - recoveredValue14);
      double recoveredValue16 = recoveredValue15;
      double recoveredValue17 = ((com.spire.presentation.packages.spronr)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue18 = ((com.spire.presentation.packages.spronr)(arg2)).spr_u2546__uFEFF__u2014_();
      double recoveredValue19 = (recoveredValue17 - recoveredValue18);
      double recoveredValue20 = ((com.spire.presentation.packages.spronr)(arg3)).spr_u3181_();
      double recoveredValue21 = ((com.spire.presentation.packages.spronr)(arg2)).spr_u3181_();
      double recoveredValue22 = (recoveredValue20 - recoveredValue21);
      double recoveredValue23 = (recoveredValue19 * recoveredValue22);
      double recoveredValue24 = ((com.spire.presentation.packages.spronr)(arg0)).spr_u3181_();
      double recoveredValue25 = ((com.spire.presentation.packages.spronr)(arg2)).spr_u3181_();
      double recoveredValue26 = (recoveredValue24 - recoveredValue25);
      double recoveredValue27 = ((com.spire.presentation.packages.spronr)(arg3)).spr_u2546__uFEFF__u2014_();
      double recoveredValue28 = ((com.spire.presentation.packages.spronr)(arg2)).spr_u2546__uFEFF__u2014_();
      double recoveredValue29 = (recoveredValue27 - recoveredValue28);
      double recoveredValue30 = (recoveredValue26 * recoveredValue29);
      double recoveredValue31 = (recoveredValue23 - recoveredValue30);
      double recoveredValue32 = recoveredValue31;
      double recoveredValue33 = ((com.spire.presentation.packages.spronr)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue34 = ((com.spire.presentation.packages.spronr)(arg1)).spr_u2546__uFEFF__u2014_();
      double recoveredValue35 = (recoveredValue33 - recoveredValue34);
      double recoveredValue36 = ((com.spire.presentation.packages.spronr)(arg0)).spr_u3181_();
      double recoveredValue37 = ((com.spire.presentation.packages.spronr)(arg2)).spr_u3181_();
      double recoveredValue38 = (recoveredValue36 - recoveredValue37);
      double recoveredValue39 = (recoveredValue35 * recoveredValue38);
      double recoveredValue40 = ((com.spire.presentation.packages.spronr)(arg0)).spr_u3181_();
      double recoveredValue41 = ((com.spire.presentation.packages.spronr)(arg1)).spr_u3181_();
      double recoveredValue42 = (recoveredValue40 - recoveredValue41);
      double recoveredValue43 = ((com.spire.presentation.packages.spronr)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue44 = ((com.spire.presentation.packages.spronr)(arg2)).spr_u2546__uFEFF__u2014_();
      double recoveredValue45 = (recoveredValue43 - recoveredValue44);
      double recoveredValue46 = (recoveredValue42 * recoveredValue45);
      double recoveredValue47 = (recoveredValue39 - recoveredValue46);
      double recoveredValue48 = recoveredValue47;
      double recoveredValue49 = java.lang.Math.abs((double)(recoveredValue16));
      int recoveredValue50 = (recoveredValue49 < recoveredValue0 ? -1 : recoveredValue49 == recoveredValue0 ? 0 : 1);
      if (!(recoveredValue50 >= 0)) {
         com.spire.presentation.packages.spronr recoveredValue52 = new com.spire.presentation.packages.spronr();
         ((java.lang.Object[])(arg4))[0] = recoveredValue52;
         return (int)(0);
      }
      double recoveredValue53 = (recoveredValue32 / recoveredValue16);
      double recoveredValue54 = recoveredValue53;
      double recoveredValue55 = (recoveredValue48 / recoveredValue16);
      double recoveredValue56 = recoveredValue55;
      double recoveredValue57 = (0.0D - recoveredValue0);
      int recoveredValue58 = (recoveredValue57 < recoveredValue54 ? -1 : recoveredValue57 == recoveredValue54 ? 0 : 1);
      if (recoveredValue58 > 0) {
         com.spire.presentation.packages.spronr recoveredValue60 = new com.spire.presentation.packages.spronr();
         ((java.lang.Object[])(arg4))[0] = recoveredValue60;
         return (int)(-1);
      } else {
         double recoveredValue61 = (1.0D + recoveredValue0);
         int recoveredValue62 = (recoveredValue54 < recoveredValue61 ? -1 : recoveredValue54 == recoveredValue61 ? 0 : 1);
         if (recoveredValue62 > 0) {
            com.spire.presentation.packages.spronr recoveredValue64 = new com.spire.presentation.packages.spronr();
            ((java.lang.Object[])(arg4))[0] = recoveredValue64;
            return (int)(-1);
         } else {
            double recoveredValue65 = (0.0D - recoveredValue0);
            int recoveredValue66 = (recoveredValue65 < recoveredValue56 ? -1 : recoveredValue65 == recoveredValue56 ? 0 : 1);
            if (!(recoveredValue66 > 0)) {
               com.spire.presentation.packages.spronr recoveredValue80 = new com.spire.presentation.packages.spronr((double)((((((com.spire.presentation.packages.spronr)(arg0)).spr_u2546__uFEFF__u2014_()) + ((recoveredValue54 * (((((com.spire.presentation.packages.spronr)(arg1)).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.spronr)(arg0)).spr_u2546__uFEFF__u2014_())))))))), (double)((((((com.spire.presentation.packages.spronr)(arg0)).spr_u3181_()) + ((recoveredValue54 * (((((com.spire.presentation.packages.spronr)(arg1)).spr_u3181_()) - (((com.spire.presentation.packages.spronr)(arg0)).spr_u3181_())))))))));
               ((java.lang.Object[])(arg4))[0] = recoveredValue80;
               return (int)(1);
            }
            com.spire.presentation.packages.spronr recoveredValue82 = new com.spire.presentation.packages.spronr();
            ((java.lang.Object[])(arg4))[0] = recoveredValue82;
            return (int)(-1);
         }
      }
   }


   public static double spr_u21A0__u253E_/* $VF was: spr↠┾ */(double d0) {
      return d0 / 360.0 * 127.0;
   }

      public static double spr_u2529__u253E_(com.spire.presentation.packages.spronr arg0, com.spire.presentation.packages.spronr arg1) {
      double recoveredValue0 = ((com.spire.presentation.packages.spronr)(arg1)).spr_u2546__uFEFF__u2014_();
      double recoveredValue1 = ((com.spire.presentation.packages.spronr)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue2 = (recoveredValue0 - recoveredValue1);
      double recoveredValue3 = recoveredValue2;
      double recoveredValue4 = ((com.spire.presentation.packages.spronr)(arg1)).spr_u3181_();
      double recoveredValue5 = ((com.spire.presentation.packages.spronr)(arg0)).spr_u3181_();
      double recoveredValue6 = (recoveredValue4 - recoveredValue5);
      double recoveredValue7 = recoveredValue6;
      double recoveredValue8 = (recoveredValue3 * recoveredValue3);
      double recoveredValue9 = (recoveredValue7 * recoveredValue7);
      double recoveredValue10 = (recoveredValue8 + recoveredValue9);
      double recoveredValue11 = java.lang.Math.sqrt((double)(recoveredValue10));
      return (double)(recoveredValue11);
   }


      public static boolean spr_u2583__u253D_(com.spire.presentation.packages.spronr arg0, com.spire.presentation.packages.spronr arg1, double arg2) {
      double recoveredValue0 = ((com.spire.presentation.packages.spronr)(arg0)).spr_u2546__uFEFF__u2014_();
      double recoveredValue1 = ((com.spire.presentation.packages.spronr)(arg1)).spr_u2546__uFEFF__u2014_();
      double recoveredValue2 = (recoveredValue0 - recoveredValue1);
      double recoveredValue3 = java.lang.Math.abs((double)(recoveredValue2));
      int recoveredValue4 = (recoveredValue3 < arg2 ? -1 : recoveredValue3 == arg2 ? 0 : 1);
      if (recoveredValue4 > 0) {
         return ((0 & 1) != 0);
      } else {
         double recoveredValue5 = ((com.spire.presentation.packages.spronr)(arg0)).spr_u3181_();
         double recoveredValue6 = ((com.spire.presentation.packages.spronr)(arg1)).spr_u3181_();
         double recoveredValue7 = (recoveredValue5 - recoveredValue6);
         double recoveredValue8 = java.lang.Math.abs((double)(recoveredValue7));
         int recoveredValue9 = (recoveredValue8 < arg2 ? -1 : recoveredValue8 == arg2 ? 0 : 1);
         if (!(recoveredValue9 > 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }


   public static sprzlr spr_u252F__u253D_/* $VF was: spr┯┽ */(double d0, double d1, double d2) {
      if (d1 != 0.0 && d2 != 0.0) {
         double d3 = d2;
         double d4 = d1;
         if (d0 < 1.0) {
            d4 = d2 * d0;
         } else if (d0 == 1.0) {
            if (d1 < d2) {
               d3 = d1;
            } else {
               d4 = d2;
            }
         } else {
            d3 = d1 / d0;
         }

         double d5 = Math.min(1.0, d1 / d4);
         double d6 = Math.min(1.0, d2 / d3);
         d3 *= Math.min(d5, d6);
         d4 *= Math.min(d5, d6);
         return new sprzlr(d4, d3);
      } else {
         return new sprzlr(d1, d2);
      }
   }

   public static boolean spr_u2021__u253E_/* $VF was: spr‡┾ */(double d0, double d1) {
      return Math.abs(d0) <= d1;
   }

   public static boolean spr_u2534__u253D_/* $VF was: spr┴┽ */(sprrnr sprrnr, spronr spronr) {
      double a = spronr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprrnr.spr_u250F__u232E_/* $VF was: spr┏⌮ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      double d1 = spronr.spr_u3181_() - sprrnr.spr_u250F__u232E_/* $VF was: spr┏⌮ */().spr_u3181_();
      return a * a / (sprrnr.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprrnr.spr_u222B__u00AC_/* $VF was: spr∫¬ */())
            + d1 * d1 / (sprrnr.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * sprrnr.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
         <= 1.0;
   }

   private static int spr_u2542__u253D_(sprrnr bounds, double x, double y) {
      int a = sprtlr.spr_u2031_.spr_u2540_();
      double var10000;
      if (x < bounds.spr_u2546__uFEFF__u2014_()) {
         a |= sprtlr.spr_u201C_.spr_u2540_();
         var10000 = y;
      } else {
         if (x > bounds.spr_u2109__u2513_()) {
            a |= sprtlr.spr_u203C_.spr_u2540_();
         }

         var10000 = y;
      }

      if (var10000 < bounds.spr_u3181_()) {
         return a | sprtlr.spr_u00B6_.spr_u2540_();
      } else {
         if (y > bounds.spr_u2518__u250A_()) {
            a |= sprtlr.spr_u201D_.spr_u2540_();
         }

         return a;
      }
   }

   private static double spr_u25A0__u253D_(double arg0, double arg1, double arg2, double arg3, double[] arg4, double[] arg5) {
      int recoveredValue0 = (arg3 > 0.0D ? 1 : arg3 == 0.0D ? 0 : -1);
      if (recoveredValue0 <= 0) {
         double recoveredValue1 = (arg0 * arg2);
         double recoveredValue2 = recoveredValue1;
         double recoveredValue3 = com.spire.presentation.packages.sprdqr.spr_u2527__u250A_((double)(arg0));
         double recoveredValue4 = com.spire.presentation.packages.sprdqr.spr_u2527__u250A_((double)(arg1));
         double recoveredValue5 = (recoveredValue3 - recoveredValue4);
         double recoveredValue6 = recoveredValue5;
         int recoveredValue7 = (recoveredValue2 < recoveredValue6 ? -1 : recoveredValue2 == recoveredValue6 ? 0 : 1);
         if (recoveredValue7 >= 0) {
            arg4[0] = arg0;
            arg5[0] = 0.0D;
            double recoveredValue8 = (arg2 - arg0);
            double recoveredValue9 = java.lang.Math.abs((double)(recoveredValue8));
            double recoveredValue10 = recoveredValue9;
            return (double)(recoveredValue10);
         } else {
            double recoveredValue11 = (recoveredValue2 / recoveredValue6);
            double recoveredValue12 = recoveredValue11;
            double recoveredValue13 = (arg0 * recoveredValue12);
            arg4[0] = recoveredValue13;
            double recoveredValue14 = (recoveredValue12 * recoveredValue12);
            double recoveredValue15 = (1.0D - recoveredValue14);
            double recoveredValue16 = java.lang.Math.sqrt((double)(recoveredValue15));
            double recoveredValue17 = (arg1 * recoveredValue16);
            arg5[0] = recoveredValue17;
            double recoveredValue18 = arg4[0];
            double recoveredValue19 = (recoveredValue18 - arg2);
            double recoveredValue20 = com.spire.presentation.packages.sprdqr.spr_u2527__u250A_((double)(recoveredValue19));
            double recoveredValue21 = arg5[0];
            double recoveredValue22 = com.spire.presentation.packages.sprdqr.spr_u2527__u250A_((double)(recoveredValue21));
            double recoveredValue23 = (recoveredValue20 + recoveredValue22);
            double recoveredValue24 = java.lang.Math.sqrt((double)(recoveredValue23));
            double recoveredValue25 = recoveredValue24;
            return (double)(recoveredValue24);
         }
      } else {
         int recoveredValue26 = (arg2 > 0.0D ? 1 : arg2 == 0.0D ? 0 : -1);
         if (recoveredValue26 <= 0) {
            arg4[0] = 0.0D;
            arg5[0] = arg1;
            double recoveredValue27 = (arg3 - arg1);
            double recoveredValue28 = java.lang.Math.abs((double)(recoveredValue27));
            double recoveredValue29 = recoveredValue28;
            return (double)(recoveredValue28);
         } else {
            double recoveredValue30 = (arg2 / arg0);
            double recoveredValue31 = recoveredValue30;
            double recoveredValue32 = (arg3 / arg1);
            double recoveredValue33 = recoveredValue32;
            double recoveredValue34 = com.spire.presentation.packages.sprdqr.spr_u2527__u250A_((double)(recoveredValue31));
            double recoveredValue35 = com.spire.presentation.packages.sprdqr.spr_u2527__u250A_((double)(recoveredValue33));
            double recoveredValue36 = (recoveredValue34 + recoveredValue35);
            double recoveredValue37 = (recoveredValue36 - 1.0D);
            double recoveredValue38 = recoveredValue37;
            int recoveredValue39 = (recoveredValue37 > 0.0D ? 1 : recoveredValue37 == 0.0D ? 0 : -1);
            if (recoveredValue39 == 0) {
               arg4[0] = arg2;
               arg5[0] = arg3;
               double recoveredValue40 = 0.0D;
               return (double)(recoveredValue40);
            } else {
               double recoveredValue41 = (arg0 / arg1);
               double recoveredValue42 = com.spire.presentation.packages.sprdqr.spr_u2527__u250A_((double)(recoveredValue41));
               double recoveredValue43 = recoveredValue42;
               double recoveredValue44 = com.spire.presentation.packages.sprdqr.spr_u2102__u253D_((double)(recoveredValue42), (double)(recoveredValue31), (double)(recoveredValue33), (double)(recoveredValue38));
               double recoveredValue45 = recoveredValue44;
               double recoveredValue46 = (recoveredValue43 * arg2);
               double recoveredValue47 = (recoveredValue45 + recoveredValue43);
               double recoveredValue48 = (recoveredValue46 / recoveredValue47);
               arg4[0] = recoveredValue48;
               double recoveredValue49 = (recoveredValue45 + 1.0D);
               double recoveredValue50 = (arg3 / recoveredValue49);
               arg5[0] = recoveredValue50;
               double recoveredValue51 = arg4[0];
               double recoveredValue52 = (recoveredValue51 - arg2);
               double recoveredValue53 = com.spire.presentation.packages.sprdqr.spr_u2527__u250A_((double)(recoveredValue52));
               double recoveredValue54 = arg5[0];
               double recoveredValue55 = (recoveredValue54 - arg3);
               double recoveredValue56 = com.spire.presentation.packages.sprdqr.spr_u2527__u250A_((double)(recoveredValue55));
               double recoveredValue57 = (recoveredValue53 + recoveredValue56);
               double recoveredValue58 = java.lang.Math.sqrt((double)(recoveredValue57));
               double recoveredValue59 = recoveredValue58;
               return (double)(recoveredValue59);
            }
         }
      }
   }

   private static com.spire.presentation.packages.sprrnr spr_u25D1__u253E_(com.spire.presentation.packages.sprzlr arg0, double arg1) {
      com.spire.presentation.packages.sprqgp recoveredValue1 = new com.spire.presentation.packages.sprqgp();
      com.spire.presentation.packages.sprqgp recoveredValue2 = recoveredValue1;
      float recoveredValue3 = (float)(arg1);
      com.spire.presentation.packages.sprsuja recoveredValue11 = new com.spire.presentation.packages.sprsuja((float)(((float)((((((com.spire.presentation.packages.sprzlr)(arg0)).spr_u222B__u00AC_()) / 2.0D))))), (float)(((float)((((((com.spire.presentation.packages.sprzlr)(arg0)).spr_u2525__uFEFF__u2014_()) / 2.0D))))));
      ((com.spire.presentation.packages.sprqgp)(recoveredValue1)).spr_u203C__u2520_((float)(recoveredValue3), (com.spire.presentation.packages.sprsuja)(recoveredValue11));
      com.spire.presentation.packages.sprgeja recoveredValue17 = new com.spire.presentation.packages.sprgeja((float)(0.0F), (float)(0.0F), (float)(((float)((((com.spire.presentation.packages.sprzlr)(arg0)).spr_u222B__u00AC_())))), (float)(((float)((((com.spire.presentation.packages.sprzlr)(arg0)).spr_u2525__uFEFF__u2014_())))));
      com.spire.presentation.packages.sprgeja recoveredValue18 = ((com.spire.presentation.packages.sprqgp)(recoveredValue2)).spr_u25A4__u250C_((com.spire.presentation.packages.sprgeja)(recoveredValue17));
      com.spire.presentation.packages.sprgeja recoveredValue19 = recoveredValue18;
      com.spire.presentation.packages.sprrnr recoveredValue29 = new com.spire.presentation.packages.sprrnr((double)(((double)((((com.spire.presentation.packages.sprgeja)(recoveredValue19)).spr_u2546__uFEFF__u2014_())))), (double)(((double)((((com.spire.presentation.packages.sprgeja)(recoveredValue19)).spr_u3181_())))), (double)(((double)((((com.spire.presentation.packages.sprgeja)(recoveredValue19)).spr_u2109__u2513_())))), (double)(((double)((((com.spire.presentation.packages.sprgeja)(recoveredValue19)).spr_u2518__u250A_())))));
      return (com.spire.presentation.packages.sprrnr)(recoveredValue29);
   }

   private static double spr_u2527__u250A_(double arg0) {
      double recoveredValue0 = (arg0 * arg0);
      return (double)(recoveredValue0);
   }

   private static double spr_u2102__u253D_(double arg0, double arg1, double arg2, double arg3) {
      int recoveredValue0 = 10;
      double recoveredValue1 = (arg0 * arg1);
      double recoveredValue2 = recoveredValue1;
      double recoveredValue3 = (arg2 - 1.0D);
      double recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (arg3 < 0.0D ? -1 : arg3 == 0.0D ? 0 : 1);
      if (recoveredValue5 >= 0) {
         double recoveredValue6 = com.spire.presentation.packages.sprdqr.spr_u224B__u253E_((double)(recoveredValue2), (double)(arg2));
         double recoveredValue7 = (recoveredValue6 - 1.0D);
         double recoveredValue8 = recoveredValue7;
         double recoveredValue9 = 0.0D;
         int recoveredValue10 = 0;
         double recoveredValue11 = (double)(arg3);
         double recoveredValue12 = (double)(recoveredValue4);
         double recoveredValue13 = (double)(recoveredValue8);
         double recoveredValue14 = (double)(recoveredValue9);
         int recoveredValue15 = (int)(recoveredValue10);
         int recoveredValue16 = (int)(0);
         looprecoveredValue17: while (true) {
            if (recoveredValue16 >= recoveredValue0) {
               return (double)(recoveredValue14);
            } else {
               double recoveredValue18 = (recoveredValue12 + recoveredValue13);
               double recoveredValue19 = (recoveredValue18 / 2.0D);
               double recoveredValue20 = recoveredValue19;
               int recoveredValue21 = (recoveredValue19 > recoveredValue12 ? 1 : recoveredValue19 == recoveredValue12 ? 0 : -1);
               if (recoveredValue21 == 0) {
                  return (double)(recoveredValue20);
               } else {
                  int recoveredValue22 = (recoveredValue20 > recoveredValue13 ? 1 : recoveredValue20 == recoveredValue13 ? 0 : -1);
                  if (recoveredValue22 != 0) {
                     double recoveredValue23 = (recoveredValue20 + arg0);
                     double recoveredValue24 = (recoveredValue2 / recoveredValue23);
                     double recoveredValue25 = recoveredValue24;
                     double recoveredValue26 = (recoveredValue20 + 1.0D);
                     double recoveredValue27 = (arg2 / recoveredValue26);
                     double recoveredValue28 = recoveredValue27;
                     double recoveredValue29 = com.spire.presentation.packages.sprdqr.spr_u2527__u250A_((double)(recoveredValue25));
                     double recoveredValue30 = com.spire.presentation.packages.sprdqr.spr_u2527__u250A_((double)(recoveredValue28));
                     double recoveredValue31 = (recoveredValue29 + recoveredValue30);
                     double recoveredValue32 = (recoveredValue31 - 1.0D);
                     double recoveredValue33 = recoveredValue32;
                     int recoveredValue34 = (recoveredValue32 > 0.0D ? 1 : recoveredValue32 == 0.0D ? 0 : -1);
                     if (recoveredValue34 <= 0) {
                        int recoveredValue35 = (recoveredValue33 < 0.0D ? -1 : recoveredValue33 == 0.0D ? 0 : 1);
                        if (recoveredValue35 >= 0) {
                           return (double)(recoveredValue20);
                        } else {
                           double recoveredValue36 = recoveredValue20;
                           int recoveredValue37 = recoveredValue15 + (1);
                           double recoveredValue38 = (double)(recoveredValue33);
                           double recoveredValue39 = (double)(recoveredValue12);
                           double recoveredValue40 = (double)(recoveredValue36);
                           double recoveredValue41 = (double)(recoveredValue20);
                           int recoveredValue42 = (int)(recoveredValue37);
                           int recoveredValue43 = (int)(recoveredValue37);
                           recoveredValue11 = recoveredValue38;
                           recoveredValue12 = recoveredValue39;
                           recoveredValue13 = recoveredValue40;
                           recoveredValue14 = recoveredValue41;
                           recoveredValue15 = recoveredValue42;
                           recoveredValue16 = recoveredValue43;
                           continue looprecoveredValue17;
                        }
                     } else {
                        double recoveredValue44 = recoveredValue20;
                        int recoveredValue45 = recoveredValue15 + (1);
                        double recoveredValue46 = (double)(recoveredValue33);
                        double recoveredValue47 = (double)(recoveredValue44);
                        double recoveredValue48 = (double)(recoveredValue13);
                        double recoveredValue49 = (double)(recoveredValue20);
                        int recoveredValue50 = (int)(recoveredValue45);
                        int recoveredValue51 = (int)(recoveredValue45);
                        recoveredValue11 = recoveredValue46;
                        recoveredValue12 = recoveredValue47;
                        recoveredValue13 = recoveredValue48;
                        recoveredValue14 = recoveredValue49;
                        recoveredValue15 = recoveredValue50;
                        recoveredValue16 = recoveredValue51;
                        continue looprecoveredValue17;
                     }
                  } else {
                     return (double)(recoveredValue20);
                  }
               }
            }
         }
      } else {
         double recoveredValue52 = 0.0D;
         double recoveredValue53 = 0.0D;
         int recoveredValue54 = 0;
         double recoveredValue55 = (double)(arg3);
         double recoveredValue56 = (double)(recoveredValue4);
         double recoveredValue57 = (double)(recoveredValue52);
         double recoveredValue58 = (double)(recoveredValue53);
         int recoveredValue59 = (int)(recoveredValue54);
         int recoveredValue60 = (int)(0);
         looprecoveredValue61: while (true) {
            if (recoveredValue60 >= recoveredValue0) {
               return (double)(recoveredValue58);
            } else {
               double recoveredValue62 = (recoveredValue56 + recoveredValue57);
               double recoveredValue63 = (recoveredValue62 / 2.0D);
               double recoveredValue64 = recoveredValue63;
               int recoveredValue65 = (recoveredValue63 > recoveredValue56 ? 1 : recoveredValue63 == recoveredValue56 ? 0 : -1);
               if (recoveredValue65 == 0) {
                  return (double)(recoveredValue64);
               } else {
                  int recoveredValue66 = (recoveredValue64 > recoveredValue57 ? 1 : recoveredValue64 == recoveredValue57 ? 0 : -1);
                  if (recoveredValue66 != 0) {
                     double recoveredValue67 = (recoveredValue64 + arg0);
                     double recoveredValue68 = (recoveredValue2 / recoveredValue67);
                     double recoveredValue69 = recoveredValue68;
                     double recoveredValue70 = (recoveredValue64 + 1.0D);
                     double recoveredValue71 = (arg2 / recoveredValue70);
                     double recoveredValue72 = recoveredValue71;
                     double recoveredValue73 = com.spire.presentation.packages.sprdqr.spr_u2527__u250A_((double)(recoveredValue69));
                     double recoveredValue74 = com.spire.presentation.packages.sprdqr.spr_u2527__u250A_((double)(recoveredValue72));
                     double recoveredValue75 = (recoveredValue73 + recoveredValue74);
                     double recoveredValue76 = (recoveredValue75 - 1.0D);
                     double recoveredValue77 = recoveredValue76;
                     int recoveredValue78 = (recoveredValue76 > 0.0D ? 1 : recoveredValue76 == 0.0D ? 0 : -1);
                     if (recoveredValue78 <= 0) {
                        int recoveredValue79 = (recoveredValue77 < 0.0D ? -1 : recoveredValue77 == 0.0D ? 0 : 1);
                        if (recoveredValue79 >= 0) {
                           return (double)(recoveredValue64);
                        } else {
                           double recoveredValue80 = recoveredValue64;
                           int recoveredValue81 = recoveredValue59 + (1);
                           double recoveredValue82 = (double)(recoveredValue77);
                           double recoveredValue83 = (double)(recoveredValue56);
                           double recoveredValue84 = (double)(recoveredValue80);
                           double recoveredValue85 = (double)(recoveredValue64);
                           int recoveredValue86 = (int)(recoveredValue81);
                           int recoveredValue87 = (int)(recoveredValue81);
                           recoveredValue55 = recoveredValue82;
                           recoveredValue56 = recoveredValue83;
                           recoveredValue57 = recoveredValue84;
                           recoveredValue58 = recoveredValue85;
                           recoveredValue59 = recoveredValue86;
                           recoveredValue60 = recoveredValue87;
                           continue looprecoveredValue61;
                        }
                     } else {
                        double recoveredValue88 = recoveredValue64;
                        int recoveredValue89 = recoveredValue59 + (1);
                        double recoveredValue90 = (double)(recoveredValue77);
                        double recoveredValue91 = (double)(recoveredValue88);
                        double recoveredValue92 = (double)(recoveredValue57);
                        double recoveredValue93 = (double)(recoveredValue64);
                        int recoveredValue94 = (int)(recoveredValue89);
                        int recoveredValue95 = (int)(recoveredValue89);
                        recoveredValue55 = recoveredValue90;
                        recoveredValue56 = recoveredValue91;
                        recoveredValue57 = recoveredValue92;
                        recoveredValue58 = recoveredValue93;
                        recoveredValue59 = recoveredValue94;
                        recoveredValue60 = recoveredValue95;
                        continue looprecoveredValue61;
                     }
                  } else {
                     return (double)(recoveredValue64);
                  }
               }
            }
         }
      }
   }

   private static double spr_u224B__u253E_(double arg0, double arg1) {
      double recoveredValue0 = (arg0 * arg0);
      double recoveredValue1 = (arg1 * arg1);
      double recoveredValue2 = (recoveredValue0 + recoveredValue1);
      double recoveredValue3 = java.lang.Math.sqrt((double)(recoveredValue2));
      return (double)(recoveredValue3);
   }


   public sprdqr() {
      super();
      return;
   }

   private static com.spire.presentation.packages.sprzlr spr_u2539__u253D_(double arg0, double arg1, double arg2) {
      com.spire.presentation.packages.sprzlr recoveredValue1 = new com.spire.presentation.packages.sprzlr();
      com.spire.presentation.packages.sprzlr recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (arg2 < 0.0D ? -1 : arg2 == 0.0D ? 0 : 1);
      if (recoveredValue3 >= 0) {
         double recoveredValue4 = (arg2 % 360.0D);
         double recoveredValue5 = recoveredValue4;
         boolean recoveredValue6 = com.spire.presentation.packages.sprdqr.spr_u257F__u253D_((double)(recoveredValue4), (double)(0.0D));
         if ((recoveredValue6 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprzlr recoveredValue8 = new com.spire.presentation.packages.sprzlr((double)(arg0), (double)(arg1));
            return (com.spire.presentation.packages.sprzlr)(recoveredValue8);
         } else {
            boolean recoveredValue9 = com.spire.presentation.packages.sprdqr.spr_u257F__u253D_((double)(recoveredValue5), (double)(180.0D));
            if (!((recoveredValue9 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprzlr recoveredValue11 = new com.spire.presentation.packages.sprzlr((double)(arg0), (double)(arg1));
               return (com.spire.presentation.packages.sprzlr)(recoveredValue11);
            }
            boolean recoveredValue12 = com.spire.presentation.packages.sprdqr.spr_u257F__u253D_((double)(recoveredValue5), (double)(90.0D));
            if ((recoveredValue12 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprzlr recoveredValue14 = new com.spire.presentation.packages.sprzlr((double)(arg1), (double)(arg0));
               return (com.spire.presentation.packages.sprzlr)(recoveredValue14);
            } else {
               boolean recoveredValue15 = com.spire.presentation.packages.sprdqr.spr_u257F__u253D_((double)(recoveredValue5), (double)(270.0D));
               if (!((recoveredValue15 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprzlr recoveredValue17 = new com.spire.presentation.packages.sprzlr((double)(arg1), (double)(arg0));
                  return (com.spire.presentation.packages.sprzlr)(recoveredValue17);
               }
               double recoveredValue18 = com.spire.presentation.packages.sprdqr.spr_u201C__u253E_((double)(recoveredValue5));
               double recoveredValue19 = (recoveredValue18 * 0.017453292519943295D);
               double recoveredValue20 = recoveredValue19;
               double recoveredValue21 = java.lang.Math.cos((double)(recoveredValue19));
               double recoveredValue22 = recoveredValue21;
               double recoveredValue23 = java.lang.Math.sin((double)(recoveredValue20));
               double recoveredValue24 = recoveredValue23;
               double recoveredValue25 = java.lang.Math.max((double)(arg0), (double)(arg1));
               double recoveredValue26 = recoveredValue25;
               double recoveredValue27 = java.lang.Math.min((double)(arg0), (double)(arg1));
               double recoveredValue28 = recoveredValue27;
               double recoveredValue29 = 100.0D;
               int recoveredValue30 = 0;
               com.spire.presentation.packages.sprzlr recoveredValue31 = (com.spire.presentation.packages.sprzlr)(recoveredValue2);
               int recoveredValue32 = (int)(recoveredValue30);
               int recoveredValue33 = (int)(0);
               looprecoveredValue34: while (true) {
                  double recoveredValue35 = (double)(recoveredValue33);
                  int recoveredValue36 = (recoveredValue35 < recoveredValue29 ? -1 : recoveredValue35 == recoveredValue29 ? 0 : 1);
                  if (recoveredValue36 > 0) {
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue31);
                  } else {
                     double recoveredValue37 = (double)(recoveredValue32);
                     double recoveredValue38 = (recoveredValue29 - recoveredValue37);
                     double recoveredValue39 = (recoveredValue38 / recoveredValue29);
                     double recoveredValue40 = recoveredValue39;
                     double recoveredValue41 = (recoveredValue26 * recoveredValue40);
                     double recoveredValue42 = recoveredValue41;
                     double recoveredValue43 = (recoveredValue26 - recoveredValue42);
                     double recoveredValue44 = (recoveredValue43 / recoveredValue22);
                     double recoveredValue45 = recoveredValue44;
                     double recoveredValue46 = (recoveredValue44 * recoveredValue24);
                     double recoveredValue47 = recoveredValue46;
                     double recoveredValue48 = (recoveredValue42 / recoveredValue24);
                     double recoveredValue49 = recoveredValue48;
                     double recoveredValue50 = (recoveredValue48 * recoveredValue22);
                     double recoveredValue51 = recoveredValue50;
                     double recoveredValue52 = (recoveredValue47 + recoveredValue51);
                     double recoveredValue53 = (recoveredValue52 - recoveredValue28);
                     double recoveredValue54 = recoveredValue53;
                     double recoveredValue55 = (recoveredValue53 * recoveredValue22);
                     double recoveredValue56 = recoveredValue55;
                     double recoveredValue57 = (recoveredValue55 * recoveredValue22);
                     double recoveredValue58 = recoveredValue57;
                     double recoveredValue59 = (recoveredValue28 - recoveredValue51);
                     double recoveredValue60 = (recoveredValue59 + recoveredValue58);
                     double recoveredValue61 = recoveredValue60;
                     int recoveredValue62 = (recoveredValue54 > 0.0D ? 1 : recoveredValue54 == 0.0D ? 0 : -1);
                     if (recoveredValue62 < 0) {
                        int recoveredValue63 = recoveredValue32 + (1);
                        com.spire.presentation.packages.sprzlr recoveredValue64 = (com.spire.presentation.packages.sprzlr)(recoveredValue31);
                        int recoveredValue65 = (int)(recoveredValue63);
                        int recoveredValue66 = (int)(recoveredValue63);
                        recoveredValue31 = recoveredValue64;
                        recoveredValue32 = recoveredValue65;
                        recoveredValue33 = recoveredValue66;
                        continue looprecoveredValue34;
                     } else {
                        int recoveredValue67 = (recoveredValue61 < recoveredValue28 ? -1 : recoveredValue61 == recoveredValue28 ? 0 : 1);
                        if (recoveredValue67 > 0) {
                           int recoveredValue68 = recoveredValue32 + (1);
                           com.spire.presentation.packages.sprzlr recoveredValue69 = (com.spire.presentation.packages.sprzlr)(recoveredValue31);
                           int recoveredValue70 = (int)(recoveredValue68);
                           int recoveredValue71 = (int)(recoveredValue68);
                           recoveredValue31 = recoveredValue69;
                           recoveredValue32 = recoveredValue70;
                           recoveredValue33 = recoveredValue71;
                           continue looprecoveredValue34;
                        } else {
                           int recoveredValue72 = (recoveredValue61 > 0.0D ? 1 : recoveredValue61 == 0.0D ? 0 : -1);
                           if (recoveredValue72 < 0) {
                              int recoveredValue73 = recoveredValue32 + (1);
                              com.spire.presentation.packages.sprzlr recoveredValue74 = (com.spire.presentation.packages.sprzlr)(recoveredValue31);
                              int recoveredValue75 = (int)(recoveredValue73);
                              int recoveredValue76 = (int)(recoveredValue73);
                              recoveredValue31 = recoveredValue74;
                              recoveredValue32 = recoveredValue75;
                              recoveredValue33 = recoveredValue76;
                              continue looprecoveredValue34;
                           } else {
                              double recoveredValue77 = (recoveredValue54 * recoveredValue24);
                              double recoveredValue78 = recoveredValue77;
                              int recoveredValue79 = (arg0 < arg1 ? -1 : arg0 == arg1 ? 0 : 1);
                              if (recoveredValue79 >= 0) {
                                 com.spire.presentation.packages.sprzlr recoveredValue83 = new com.spire.presentation.packages.sprzlr((double)(((recoveredValue45 - recoveredValue78))), (double)(((recoveredValue49 - recoveredValue56))));
                                 com.spire.presentation.packages.sprzlr recoveredValue84 = recoveredValue83;
                                 double recoveredValue85 = ((com.spire.presentation.packages.sprzlr)(recoveredValue83)).spr_u2525__uFEFF__u2014_();
                                 double recoveredValue86 = ((com.spire.presentation.packages.sprzlr)(recoveredValue84)).spr_u222B__u00AC_();
                                 double recoveredValue87 = (recoveredValue85 * recoveredValue86);
                                 double recoveredValue88 = ((com.spire.presentation.packages.sprzlr)(recoveredValue31)).spr_u222B__u00AC_();
                                 double recoveredValue89 = ((com.spire.presentation.packages.sprzlr)(recoveredValue31)).spr_u2525__uFEFF__u2014_();
                                 double recoveredValue90 = (recoveredValue88 * recoveredValue89);
                                 int recoveredValue91 = (recoveredValue87 > recoveredValue90 ? 1 : recoveredValue87 == recoveredValue90 ? 0 : -1);
                                 if (recoveredValue91 <= 0) {
                                    int recoveredValue92 = recoveredValue32 + (1);
                                    com.spire.presentation.packages.sprzlr recoveredValue93 = (com.spire.presentation.packages.sprzlr)(recoveredValue31);
                                    int recoveredValue94 = (int)(recoveredValue92);
                                    int recoveredValue95 = (int)(recoveredValue92);
                                    recoveredValue31 = recoveredValue93;
                                    recoveredValue32 = recoveredValue94;
                                    recoveredValue33 = recoveredValue95;
                                    continue looprecoveredValue34;
                                 } else {
                                    com.spire.presentation.packages.sprzlr recoveredValue96 = recoveredValue84;
                                    int recoveredValue97 = recoveredValue32 + (1);
                                    com.spire.presentation.packages.sprzlr recoveredValue98 = (com.spire.presentation.packages.sprzlr)(recoveredValue96);
                                    int recoveredValue99 = (int)(recoveredValue97);
                                    int recoveredValue100 = (int)(recoveredValue97);
                                    recoveredValue31 = recoveredValue98;
                                    recoveredValue32 = recoveredValue99;
                                    recoveredValue33 = recoveredValue100;
                                    continue looprecoveredValue34;
                                 }
                              } else {
                                 com.spire.presentation.packages.sprzlr recoveredValue103 = new com.spire.presentation.packages.sprzlr((double)(((recoveredValue49 - recoveredValue56))), (double)(((recoveredValue45 - recoveredValue78))));
                                 com.spire.presentation.packages.sprzlr recoveredValue104 = recoveredValue103;
                                 double recoveredValue105 = ((com.spire.presentation.packages.sprzlr)(recoveredValue103)).spr_u2525__uFEFF__u2014_();
                                 double recoveredValue106 = ((com.spire.presentation.packages.sprzlr)(recoveredValue104)).spr_u222B__u00AC_();
                                 double recoveredValue107 = (recoveredValue105 * recoveredValue106);
                                 double recoveredValue108 = ((com.spire.presentation.packages.sprzlr)(recoveredValue31)).spr_u222B__u00AC_();
                                 double recoveredValue109 = ((com.spire.presentation.packages.sprzlr)(recoveredValue31)).spr_u2525__uFEFF__u2014_();
                                 double recoveredValue110 = (recoveredValue108 * recoveredValue109);
                                 int recoveredValue111 = (recoveredValue107 > recoveredValue110 ? 1 : recoveredValue107 == recoveredValue110 ? 0 : -1);
                                 if (recoveredValue111 <= 0) {
                                    int recoveredValue112 = recoveredValue32 + (1);
                                    com.spire.presentation.packages.sprzlr recoveredValue113 = (com.spire.presentation.packages.sprzlr)(recoveredValue31);
                                    int recoveredValue114 = (int)(recoveredValue112);
                                    int recoveredValue115 = (int)(recoveredValue112);
                                    recoveredValue31 = recoveredValue113;
                                    recoveredValue32 = recoveredValue114;
                                    recoveredValue33 = recoveredValue115;
                                    continue looprecoveredValue34;
                                 } else {
                                    com.spire.presentation.packages.sprzlr recoveredValue116 = recoveredValue104;
                                    int recoveredValue117 = recoveredValue32 + (1);
                                    com.spire.presentation.packages.sprzlr recoveredValue118 = (com.spire.presentation.packages.sprzlr)(recoveredValue116);
                                    int recoveredValue119 = (int)(recoveredValue117);
                                    int recoveredValue120 = (int)(recoveredValue117);
                                    recoveredValue31 = recoveredValue118;
                                    recoveredValue32 = recoveredValue119;
                                    recoveredValue33 = recoveredValue120;
                                    continue looprecoveredValue34;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         double recoveredValue121 = (360.0D + arg2);
         double recoveredValue122 = recoveredValue121;
         double recoveredValue123 = (recoveredValue122 % 360.0D);
         double recoveredValue124 = recoveredValue123;
         boolean recoveredValue125 = com.spire.presentation.packages.sprdqr.spr_u257F__u253D_((double)(recoveredValue123), (double)(0.0D));
         if ((recoveredValue125 ? 1 : 0) != 0) {
            com.spire.presentation.packages.sprzlr recoveredValue127 = new com.spire.presentation.packages.sprzlr((double)(arg0), (double)(arg1));
            return (com.spire.presentation.packages.sprzlr)(recoveredValue127);
         } else {
            boolean recoveredValue128 = com.spire.presentation.packages.sprdqr.spr_u257F__u253D_((double)(recoveredValue124), (double)(180.0D));
            if (!((recoveredValue128 ? 1 : 0) == 0)) {
               com.spire.presentation.packages.sprzlr recoveredValue130 = new com.spire.presentation.packages.sprzlr((double)(arg0), (double)(arg1));
               return (com.spire.presentation.packages.sprzlr)(recoveredValue130);
            }
            boolean recoveredValue131 = com.spire.presentation.packages.sprdqr.spr_u257F__u253D_((double)(recoveredValue124), (double)(90.0D));
            if ((recoveredValue131 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprzlr recoveredValue133 = new com.spire.presentation.packages.sprzlr((double)(arg1), (double)(arg0));
               return (com.spire.presentation.packages.sprzlr)(recoveredValue133);
            } else {
               boolean recoveredValue134 = com.spire.presentation.packages.sprdqr.spr_u257F__u253D_((double)(recoveredValue124), (double)(270.0D));
               if (!((recoveredValue134 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprzlr recoveredValue136 = new com.spire.presentation.packages.sprzlr((double)(arg1), (double)(arg0));
                  return (com.spire.presentation.packages.sprzlr)(recoveredValue136);
               }
               double recoveredValue137 = com.spire.presentation.packages.sprdqr.spr_u201C__u253E_((double)(recoveredValue124));
               double recoveredValue138 = (recoveredValue137 * 0.017453292519943295D);
               double recoveredValue139 = recoveredValue138;
               double recoveredValue140 = java.lang.Math.cos((double)(recoveredValue138));
               double recoveredValue141 = recoveredValue140;
               double recoveredValue142 = java.lang.Math.sin((double)(recoveredValue139));
               double recoveredValue143 = recoveredValue142;
               double recoveredValue144 = java.lang.Math.max((double)(arg0), (double)(arg1));
               double recoveredValue145 = recoveredValue144;
               double recoveredValue146 = java.lang.Math.min((double)(arg0), (double)(arg1));
               double recoveredValue147 = recoveredValue146;
               double recoveredValue148 = 100.0D;
               int recoveredValue149 = 0;
               com.spire.presentation.packages.sprzlr recoveredValue150 = (com.spire.presentation.packages.sprzlr)(recoveredValue2);
               int recoveredValue151 = (int)(recoveredValue149);
               int recoveredValue152 = (int)(0);
               looprecoveredValue153: while (true) {
                  double recoveredValue154 = (double)(recoveredValue152);
                  int recoveredValue155 = (recoveredValue154 < recoveredValue148 ? -1 : recoveredValue154 == recoveredValue148 ? 0 : 1);
                  if (recoveredValue155 > 0) {
                     return (com.spire.presentation.packages.sprzlr)(recoveredValue150);
                  } else {
                     double recoveredValue156 = (double)(recoveredValue151);
                     double recoveredValue157 = (recoveredValue148 - recoveredValue156);
                     double recoveredValue158 = (recoveredValue157 / recoveredValue148);
                     double recoveredValue159 = recoveredValue158;
                     double recoveredValue160 = (recoveredValue145 * recoveredValue159);
                     double recoveredValue161 = recoveredValue160;
                     double recoveredValue162 = (recoveredValue145 - recoveredValue161);
                     double recoveredValue163 = (recoveredValue162 / recoveredValue141);
                     double recoveredValue164 = recoveredValue163;
                     double recoveredValue165 = (recoveredValue163 * recoveredValue143);
                     double recoveredValue166 = recoveredValue165;
                     double recoveredValue167 = (recoveredValue161 / recoveredValue143);
                     double recoveredValue168 = recoveredValue167;
                     double recoveredValue169 = (recoveredValue167 * recoveredValue141);
                     double recoveredValue170 = recoveredValue169;
                     double recoveredValue171 = (recoveredValue166 + recoveredValue170);
                     double recoveredValue172 = (recoveredValue171 - recoveredValue147);
                     double recoveredValue173 = recoveredValue172;
                     double recoveredValue174 = (recoveredValue172 * recoveredValue141);
                     double recoveredValue175 = recoveredValue174;
                     double recoveredValue176 = (recoveredValue174 * recoveredValue141);
                     double recoveredValue177 = recoveredValue176;
                     double recoveredValue178 = (recoveredValue147 - recoveredValue170);
                     double recoveredValue179 = (recoveredValue178 + recoveredValue177);
                     double recoveredValue180 = recoveredValue179;
                     int recoveredValue181 = (recoveredValue173 > 0.0D ? 1 : recoveredValue173 == 0.0D ? 0 : -1);
                     if (recoveredValue181 < 0) {
                        int recoveredValue182 = recoveredValue151 + (1);
                        com.spire.presentation.packages.sprzlr recoveredValue183 = (com.spire.presentation.packages.sprzlr)(recoveredValue150);
                        int recoveredValue184 = (int)(recoveredValue182);
                        int recoveredValue185 = (int)(recoveredValue182);
                        recoveredValue150 = recoveredValue183;
                        recoveredValue151 = recoveredValue184;
                        recoveredValue152 = recoveredValue185;
                        continue looprecoveredValue153;
                     } else {
                        int recoveredValue186 = (recoveredValue180 < recoveredValue147 ? -1 : recoveredValue180 == recoveredValue147 ? 0 : 1);
                        if (recoveredValue186 > 0) {
                           int recoveredValue187 = recoveredValue151 + (1);
                           com.spire.presentation.packages.sprzlr recoveredValue188 = (com.spire.presentation.packages.sprzlr)(recoveredValue150);
                           int recoveredValue189 = (int)(recoveredValue187);
                           int recoveredValue190 = (int)(recoveredValue187);
                           recoveredValue150 = recoveredValue188;
                           recoveredValue151 = recoveredValue189;
                           recoveredValue152 = recoveredValue190;
                           continue looprecoveredValue153;
                        } else {
                           int recoveredValue191 = (recoveredValue180 > 0.0D ? 1 : recoveredValue180 == 0.0D ? 0 : -1);
                           if (recoveredValue191 < 0) {
                              int recoveredValue192 = recoveredValue151 + (1);
                              com.spire.presentation.packages.sprzlr recoveredValue193 = (com.spire.presentation.packages.sprzlr)(recoveredValue150);
                              int recoveredValue194 = (int)(recoveredValue192);
                              int recoveredValue195 = (int)(recoveredValue192);
                              recoveredValue150 = recoveredValue193;
                              recoveredValue151 = recoveredValue194;
                              recoveredValue152 = recoveredValue195;
                              continue looprecoveredValue153;
                           } else {
                              double recoveredValue196 = (recoveredValue173 * recoveredValue143);
                              double recoveredValue197 = recoveredValue196;
                              int recoveredValue198 = (arg0 < arg1 ? -1 : arg0 == arg1 ? 0 : 1);
                              if (recoveredValue198 >= 0) {
                                 com.spire.presentation.packages.sprzlr recoveredValue202 = new com.spire.presentation.packages.sprzlr((double)(((recoveredValue164 - recoveredValue197))), (double)(((recoveredValue168 - recoveredValue175))));
                                 com.spire.presentation.packages.sprzlr recoveredValue203 = recoveredValue202;
                                 double recoveredValue204 = ((com.spire.presentation.packages.sprzlr)(recoveredValue202)).spr_u2525__uFEFF__u2014_();
                                 double recoveredValue205 = ((com.spire.presentation.packages.sprzlr)(recoveredValue203)).spr_u222B__u00AC_();
                                 double recoveredValue206 = (recoveredValue204 * recoveredValue205);
                                 double recoveredValue207 = ((com.spire.presentation.packages.sprzlr)(recoveredValue150)).spr_u222B__u00AC_();
                                 double recoveredValue208 = ((com.spire.presentation.packages.sprzlr)(recoveredValue150)).spr_u2525__uFEFF__u2014_();
                                 double recoveredValue209 = (recoveredValue207 * recoveredValue208);
                                 int recoveredValue210 = (recoveredValue206 > recoveredValue209 ? 1 : recoveredValue206 == recoveredValue209 ? 0 : -1);
                                 if (recoveredValue210 <= 0) {
                                    int recoveredValue211 = recoveredValue151 + (1);
                                    com.spire.presentation.packages.sprzlr recoveredValue212 = (com.spire.presentation.packages.sprzlr)(recoveredValue150);
                                    int recoveredValue213 = (int)(recoveredValue211);
                                    int recoveredValue214 = (int)(recoveredValue211);
                                    recoveredValue150 = recoveredValue212;
                                    recoveredValue151 = recoveredValue213;
                                    recoveredValue152 = recoveredValue214;
                                    continue looprecoveredValue153;
                                 } else {
                                    com.spire.presentation.packages.sprzlr recoveredValue215 = recoveredValue203;
                                    int recoveredValue216 = recoveredValue151 + (1);
                                    com.spire.presentation.packages.sprzlr recoveredValue217 = (com.spire.presentation.packages.sprzlr)(recoveredValue215);
                                    int recoveredValue218 = (int)(recoveredValue216);
                                    int recoveredValue219 = (int)(recoveredValue216);
                                    recoveredValue150 = recoveredValue217;
                                    recoveredValue151 = recoveredValue218;
                                    recoveredValue152 = recoveredValue219;
                                    continue looprecoveredValue153;
                                 }
                              } else {
                                 com.spire.presentation.packages.sprzlr recoveredValue222 = new com.spire.presentation.packages.sprzlr((double)(((recoveredValue168 - recoveredValue175))), (double)(((recoveredValue164 - recoveredValue197))));
                                 com.spire.presentation.packages.sprzlr recoveredValue223 = recoveredValue222;
                                 double recoveredValue224 = ((com.spire.presentation.packages.sprzlr)(recoveredValue222)).spr_u2525__uFEFF__u2014_();
                                 double recoveredValue225 = ((com.spire.presentation.packages.sprzlr)(recoveredValue223)).spr_u222B__u00AC_();
                                 double recoveredValue226 = (recoveredValue224 * recoveredValue225);
                                 double recoveredValue227 = ((com.spire.presentation.packages.sprzlr)(recoveredValue150)).spr_u222B__u00AC_();
                                 double recoveredValue228 = ((com.spire.presentation.packages.sprzlr)(recoveredValue150)).spr_u2525__uFEFF__u2014_();
                                 double recoveredValue229 = (recoveredValue227 * recoveredValue228);
                                 int recoveredValue230 = (recoveredValue226 > recoveredValue229 ? 1 : recoveredValue226 == recoveredValue229 ? 0 : -1);
                                 if (recoveredValue230 <= 0) {
                                    int recoveredValue231 = recoveredValue151 + (1);
                                    com.spire.presentation.packages.sprzlr recoveredValue232 = (com.spire.presentation.packages.sprzlr)(recoveredValue150);
                                    int recoveredValue233 = (int)(recoveredValue231);
                                    int recoveredValue234 = (int)(recoveredValue231);
                                    recoveredValue150 = recoveredValue232;
                                    recoveredValue151 = recoveredValue233;
                                    recoveredValue152 = recoveredValue234;
                                    continue looprecoveredValue153;
                                 } else {
                                    com.spire.presentation.packages.sprzlr recoveredValue235 = recoveredValue223;
                                    int recoveredValue236 = recoveredValue151 + (1);
                                    com.spire.presentation.packages.sprzlr recoveredValue237 = (com.spire.presentation.packages.sprzlr)(recoveredValue235);
                                    int recoveredValue238 = (int)(recoveredValue236);
                                    int recoveredValue239 = (int)(recoveredValue236);
                                    recoveredValue150 = recoveredValue237;
                                    recoveredValue151 = recoveredValue238;
                                    recoveredValue152 = recoveredValue239;
                                    continue looprecoveredValue153;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static double spr_u201C__u253E_(double arg0) {
      int recoveredValue0 = (arg0 < 0.0D ? -1 : arg0 == 0.0D ? 0 : 1);
      if (recoveredValue0 >= 0) {
         int recoveredValue1 = (arg0 > 270.0D ? 1 : arg0 == 270.0D ? 0 : -1);
         if (!(recoveredValue1 <= 0)) {
            double recoveredValue2 = (360.0D - arg0);
            double recoveredValue3 = recoveredValue2;
            return (double)(recoveredValue2);
         }
         int recoveredValue4 = (arg0 > 180.0D ? 1 : arg0 == 180.0D ? 0 : -1);
         if (!(recoveredValue4 < 0)) {
            double recoveredValue5 = (arg0 - 180.0D);
            double recoveredValue6 = (recoveredValue5 + 0.0001D);
            double recoveredValue7 = recoveredValue6;
            return (double)(recoveredValue6);
         }
         int recoveredValue8 = (arg0 > 90.0D ? 1 : arg0 == 90.0D ? 0 : -1);
         if (recoveredValue8 <= 0) {
            return (double)(arg0);
         } else {
            double recoveredValue9 = (180.0D - arg0);
            double recoveredValue10 = recoveredValue9;
            return (double)(recoveredValue10);
         }
      } else {
         double recoveredValue11 = (360.0D + arg0);
         double recoveredValue12 = recoveredValue11;
         int recoveredValue13 = (recoveredValue12 > 270.0D ? 1 : recoveredValue12 == 270.0D ? 0 : -1);
         if (!(recoveredValue13 <= 0)) {
            double recoveredValue14 = (360.0D - recoveredValue12);
            double recoveredValue15 = recoveredValue14;
            return (double)(recoveredValue14);
         }
         int recoveredValue16 = (recoveredValue12 > 180.0D ? 1 : recoveredValue12 == 180.0D ? 0 : -1);
         if (!(recoveredValue16 < 0)) {
            double recoveredValue17 = (recoveredValue12 - 180.0D);
            double recoveredValue18 = (recoveredValue17 + 0.0001D);
            double recoveredValue19 = recoveredValue18;
            return (double)(recoveredValue18);
         }
         int recoveredValue20 = (recoveredValue12 > 90.0D ? 1 : recoveredValue12 == 90.0D ? 0 : -1);
         if (recoveredValue20 <= 0) {
            return (double)(recoveredValue12);
         } else {
            double recoveredValue21 = (180.0D - recoveredValue12);
            double recoveredValue22 = recoveredValue21;
            return (double)(recoveredValue22);
         }
      }
   }

   private static boolean spr_u257F__u253D_(double arg0, double arg1) {
      double recoveredValue0 = 0.001D;
      double recoveredValue1 = (arg1 + recoveredValue0);
      int recoveredValue2 = (arg0 < recoveredValue1 ? -1 : arg0 == recoveredValue1 ? 0 : 1);
      if (recoveredValue2 > 0) {
         return ((0 & 1) != 0);
      } else {
         double recoveredValue3 = (arg1 - recoveredValue0);
         int recoveredValue4 = (arg0 > recoveredValue3 ? 1 : arg0 == recoveredValue3 ? 0 : -1);
         if (!(recoveredValue4 < 0)) {
            return ((1 & 1) != 0);
         }
         return ((0 & 1) != 0);
      }
   }
}
