package com.spire.presentation.packages;

import java.util.Iterator;

public final class sprxmba {
   private static void spr_u2541__u2109_/* $VF was: spr╁℉ */(sprdmba axis, sprpeja rect, boolean isDisplayAxisSameAsBar) {
      sprlfja a = new sprlfja(
         axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u252F__u2013_/* $VF was: spr┯– */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u252F__u2013_/* $VF was: spr┯– */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
      sprlmba ax = axis.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      if (axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u203C_ || axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u2026_) {
         isDisplayAxisSameAsBar = !isDisplayAxisSameAsBar;
      }

      sprdmba var10000;
      if (isDisplayAxisSameAsBar) {
         if (axis.spr_u2023_) {
            if (rect.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < a.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + spr_u201D_
               && axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u2580__u2026_/* $VF was: spr▀… */()) {
               var10000 = axis;
               axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */()
                  .spr_u2503__u2109_/* $VF was: spr┃℉ */()
                  .spr_u00AE_
                  .spr_u253E__u2122_/* $VF was: spr┾™ */(rect.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - a.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
            } else {
               var10000 = axis;
               axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */()
                  .spr_u2503__u2109_/* $VF was: spr┃℉ */()
                  .spr_u00AE_
                  .spr_u253E__u2122_/* $VF was: spr┾™ */(rect.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - a.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
            }
         } else if (ax.spr_u25A6_/* $VF was: spr▦ */().spr_u2109__u2513_/* $VF was: spr℉┓ */() - rect.spr_u2109__u2513_/* $VF was: spr℉┓ */() < a.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + spr_u201D_
            && axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u2580__u2026_/* $VF was: spr▀… */()) {
            var10000 = axis;
            axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */()
               .spr_u2503__u2109_/* $VF was: spr┃℉ */()
               .spr_u00AE_
               .spr_u253E__u2122_/* $VF was: spr┾™ */(ax.spr_u25A6_/* $VF was: spr▦ */().spr_u2109__u2513_/* $VF was: spr℉┓ */() - a.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - spr_u201D_);
         } else {
            var10000 = axis;
            axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u253E__u2122_/* $VF was: spr┾™ */(rect.spr_u2109__u2513_/* $VF was: spr℉┓ */());
         }
      } else if (axis.spr_u2023_) {
         if (ax.spr_u25A6_/* $VF was: spr▦ */().spr_u2518__u250A_/* $VF was: spr┘┊ */() - rect.spr_u2518__u250A_/* $VF was: spr┘┊ */() < a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + spr_u201D_
            && axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u250B__u2026_/* $VF was: spr┋… */()) {
            var10000 = axis;
            axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */()
               .spr_u2503__u2109_/* $VF was: spr┃℉ */()
               .spr_u00AE_
               .spr_u2122__u00A7_/* $VF was: spr™§ */(ax.spr_u25A6_/* $VF was: spr▦ */().spr_u2518__u250A_/* $VF was: spr┘┊ */() - a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - spr_u201D_);
         } else {
            var10000 = axis;
            axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u2122__u00A7_/* $VF was: spr™§ */(rect.spr_u2518__u250A_/* $VF was: spr┘┊ */());
         }
      } else if (rect.spr_u3181_() < a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + spr_u201D_
         && axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u250B__u2026_/* $VF was: spr┋… */()) {
         var10000 = axis;
         axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u2122__u00A7_/* $VF was: spr™§ */(a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + spr_u201D_);
      } else {
         var10000 = axis;
         axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u2122__u00A7_/* $VF was: spr™§ */(rect.spr_u3181_() - a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      }

      if (var10000.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < 0) {
         axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u253E__u2122_/* $VF was: spr┾™ */(0);
         var10000 = axis;
      } else {
         if (axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u2109__u2513_/* $VF was: spr℉┓ */() > ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
            axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */()
               .spr_u2503__u2109_/* $VF was: spr┃℉ */()
               .spr_u00AE_
               .spr_u253E__u2122_/* $VF was: spr┾™ */(
                  ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
               );
         }

         var10000 = axis;
      }

      if (var10000.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u3181_() < 0) {
         axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u2122__u00A7_/* $VF was: spr™§ */(0);
      } else {
         if (axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u2518__u250A_/* $VF was: spr┘┊ */() > ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
            axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */()
               .spr_u2503__u2109_/* $VF was: spr┃℉ */()
               .spr_u00AE_
               .spr_u2122__u00A7_/* $VF was: spr™§ */(
                  ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
               );
         }
      }
   }

   private static void spr_u2582__u2103_/* $VF was: spr▂℃ */(
      sprlmba chart, sprxaa g, sprdmba valueAxis, sprlfja labelSize, sprlfja displayUnitSize, sprpeja[] rect, boolean isDisplayAxisSameAsBar
   ) {
      if (isDisplayAxisSameAsBar) {
         switch (valueAxis.spr_u2339_) {
            case 0:
            default:
               return;
            case 1:
               if (!chart.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()
                  && (chart.spr_u3020__u00B6_/* $VF was: spr〠¶ */().spr_u257A__u2026_/* $VF was: spr╺… */() || chart.spr_u2154__u00B6_/* $VF was: spr⅔¶ */())) {
                  chart.spr_u21A1_ = chart.spr_u21A1_ + labelSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                  chart.spr_u21A1_ = chart.spr_u21A1_ + displayUnitSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                  return;
               }

               rect[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(rect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - labelSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
               rect[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(rect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - displayUnitSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
               return;
            case 2:
               if (!chart.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()
                  && (chart.spr_u3020__u00B6_/* $VF was: spr〠¶ */().spr_u257A__u2026_/* $VF was: spr╺… */() || chart.spr_u2154__u00B6_/* $VF was: spr⅔¶ */())) {
                  chart.spr_u244A_ = chart.spr_u244A_ - labelSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                  chart.spr_u21A1_ = chart.spr_u21A1_ + labelSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                  chart.spr_u244A_ = chart.spr_u244A_ - displayUnitSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                  chart.spr_u21A1_ = chart.spr_u21A1_ + displayUnitSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                  return;
               }

               rect[0].spr_u2122__u00A7_/* $VF was: spr™§ */(rect[0].spr_u3181_() + labelSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
               rect[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(rect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - labelSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
               rect[0].spr_u2122__u00A7_/* $VF was: spr™§ */(rect[0].spr_u3181_() + displayUnitSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
               rect[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(rect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - displayUnitSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
               return;
            case 3:
               if (chart.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && chart.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
                  rect[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(rect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - 5);
                  return;
               }
         }
      } else {
         switch (valueAxis.spr_u2339_) {
            case 0:
            case 3:
            default:
               break;
            case 1:
               if (chart.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()
                  || !chart.spr_u3020__u00B6_/* $VF was: spr〠¶ */().spr_u257A__u2026_/* $VF was: spr╺… */() && !chart.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                  if (!chart.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
                     rect[0].spr_u253E__u2122_/* $VF was: spr┾™ */(rect[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     rect[0].spr_u2504__u00A7_/* $VF was: spr┄§ */(rect[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() - labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     rect[0].spr_u253E__u2122_/* $VF was: spr┾™ */(rect[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + displayUnitSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     rect[0].spr_u2504__u00A7_/* $VF was: spr┄§ */(rect[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() - displayUnitSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     return;
                  }

                  sprlfja a = chart.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u215F__u2109_/* $VF was: spr⅟℉ */();
                  if (labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + displayUnitSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() > a.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
                     rect[0]
                        .spr_u253E__u2122_/* $VF was: spr┾™ */(
                           rect[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                              + (labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + displayUnitSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - a.spr_u222B__u00AC_/* $VF was: spr∫¬ */())
                        );
                     rect[0]
                        .spr_u2504__u00A7_/* $VF was: spr┄§ */(
                           rect[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                              - (labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + displayUnitSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - a.spr_u222B__u00AC_/* $VF was: spr∫¬ */())
                        );
                     return;
                  }
               } else {
                  if (!chart.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
                     chart.spr_u2042_ = chart.spr_u2042_ - labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                     chart.spr_u00B6_ = chart.spr_u00B6_ + labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                     chart.spr_u2042_ = chart.spr_u2042_ - displayUnitSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                     chart.spr_u00B6_ = chart.spr_u00B6_ + displayUnitSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                     return;
                  }

                  sprlfja a = chart.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u215F__u2109_/* $VF was: spr⅟℉ */();
                  if (labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + displayUnitSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() > a.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
                     chart.spr_u2042_ = chart.spr_u2042_
                        - (labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + displayUnitSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - a.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     chart.spr_u00B6_ = chart.spr_u00B6_
                        + (labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + displayUnitSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - a.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     return;
                  }
               }
               break;
            case 2:
               if (!chart.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()
                  && (chart.spr_u3020__u00B6_/* $VF was: spr〠¶ */().spr_u257A__u2026_/* $VF was: spr╺… */() || chart.spr_u2154__u00B6_/* $VF was: spr⅔¶ */())) {
                  chart.spr_u00B6_ = chart.spr_u00B6_ + labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  chart.spr_u00B6_ = chart.spr_u00B6_ + displayUnitSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  return;
               }

               rect[0].spr_u2504__u00A7_/* $VF was: spr┄§ */(rect[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() - labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
               rect[0].spr_u2504__u00A7_/* $VF was: spr┄§ */(rect[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() - displayUnitSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
               return;
         }
      }
   }

   private static void spr_u3181__u2102_(sprdmba axis, boolean isDisplayAxisSameAsBar) {
      sprlmba a = axis.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      if (axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u203C_ || axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u2026_) {
         isDisplayAxisSameAsBar = !isDisplayAxisSameAsBar;
      }

      if (isDisplayAxisSameAsBar) {
         axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */()
            .spr_u2503__u2109_/* $VF was: spr┃℉ */()
            .spr_u00AE_
            .spr_u2122__u00A7_/* $VF was: spr™§ */(a.spr_u244A_ + (a.spr_u21A1_ - axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) / 2);
      } else {
         axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */()
            .spr_u2503__u2109_/* $VF was: spr┃℉ */()
            .spr_u00AE_
            .spr_u253E__u2122_/* $VF was: spr┾™ */(a.spr_u2042_ + (a.spr_u00B6_ - axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) / 2);
      }
   }

   private static void spr_u2511__u2103_/* $VF was: spr┑℃ */(
      sprlmba chart, sprxaa g, sprdmba categoryAxis, sprlfja labelSize, int labelOffset, sprpeja[] rect, boolean isDisplayAxisSameAsBar, boolean isTimeAxis
   ) {
      if (isDisplayAxisSameAsBar) {
         switch (categoryAxis.spr_u2339_) {
            case 0:
            default:
               return;
            case 1:
               if (chart.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()
                  || !chart.spr_u3020__u00B6_/* $VF was: spr〠¶ */().spr_u257A__u2026_/* $VF was: spr╺… */() && !chart.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                  if (!chart.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
                     rect[0].spr_u253E__u2122_/* $VF was: spr┾™ */(rect[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + labelOffset);
                     rect[0].spr_u2504__u00A7_/* $VF was: spr┄§ */(rect[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() - (labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + labelOffset));
                     return;
                  }

                  sprlfja a = chart.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u215F__u2109_/* $VF was: spr⅟℉ */();
                  if (labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + labelOffset > a.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
                     rect[0]
                        .spr_u253E__u2122_/* $VF was: spr┾™ */(
                           rect[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + labelOffset - a.spr_u222B__u00AC_/* $VF was: spr∫¬ */())
                        );
                     rect[0]
                        .spr_u2504__u00A7_/* $VF was: spr┄§ */(
                           rect[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() - (labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + labelOffset - a.spr_u222B__u00AC_/* $VF was: spr∫¬ */())
                        );
                     return;
                  }
               } else {
                  if (!chart.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
                     chart.spr_u2042_ = chart.spr_u2042_ - (labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + labelOffset);
                     chart.spr_u00B6_ = chart.spr_u00B6_ + labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + labelOffset;
                     return;
                  }

                  sprlfja a = chart.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u215F__u2109_/* $VF was: spr⅟℉ */();
                  if (labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + labelOffset > a.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
                     chart.spr_u2042_ = chart.spr_u2042_ - (labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + labelOffset - a.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     chart.spr_u00B6_ = chart.spr_u00B6_ + (labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + labelOffset - a.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     return;
                  }
               }
               break;
            case 2:
               if (!chart.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()
                  && (chart.spr_u3020__u00B6_/* $VF was: spr〠¶ */().spr_u257A__u2026_/* $VF was: spr╺… */() || chart.spr_u2154__u00B6_/* $VF was: spr⅔¶ */())) {
                  chart.spr_u00B6_ = chart.spr_u00B6_ + labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + labelOffset;
                  return;
               }

               rect[0].spr_u2504__u00A7_/* $VF was: spr┄§ */(rect[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() - (labelSize.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + labelOffset));
               return;
            case 3:
               spr_u2580__u2103_/* $VF was: spr▀℃ */(sprquba.spr_u2327__u2109_/* $VF was: spr⌧℉ */(categoryAxis), rect, (boolean)isDisplayAxisSameAsBar, labelSize, labelOffset);
               return;
         }
      } else {
         if (chart.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */() && categoryAxis.spr_u25A5__u2026_/* $VF was: spr▥… */() != sproaba.spr_u2031_) {
            categoryAxis.spr_u2339_ = 0;
            categoryAxis.spr_u250D__u2026_/* $VF was: spr┍… */(sprikba.spr_u201D_);
            categoryAxis.spr_uFE34__u2026_/* $VF was: spr︴… */(sprikba.spr_u201D_);
            labelOffset = 0;
         }

         switch (categoryAxis.spr_u2339_) {
            case 0:
            default:
               break;
            case 1:
               if (!chart.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()
                  && (chart.spr_u3020__u00B6_/* $VF was: spr〠¶ */().spr_u257A__u2026_/* $VF was: spr╺… */() || chart.spr_u2154__u00B6_/* $VF was: spr⅔¶ */())) {
                  chart.spr_u21A1_ = chart.spr_u21A1_ + labelSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + labelOffset;
                  return;
               }

               rect[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(rect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (labelSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + labelOffset));
               return;
            case 2:
               if (chart.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()
                  || !chart.spr_u3020__u00B6_/* $VF was: spr〠¶ */().spr_u257A__u2026_/* $VF was: spr╺… */() && !chart.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                  if (chart.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */() && categoryAxis.spr_u25A5__u2026_/* $VF was: spr▥… */() == sproaba.spr_u2031_) {
                     rect[0].spr_u2122__u00A7_/* $VF was: spr™§ */(rect[0].spr_u3181_() + labelSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + labelOffset);
                     rect[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(rect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (labelSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + labelOffset + spr_u2031_));
                     return;
                  }

                  rect[0].spr_u2122__u00A7_/* $VF was: spr™§ */(rect[0].spr_u3181_() + labelSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + labelOffset);
                  rect[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(rect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (labelSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + labelOffset));
                  return;
               }

               if (chart.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */() && categoryAxis.spr_u25A5__u2026_/* $VF was: spr▥… */() == sproaba.spr_u2031_) {
                  chart.spr_u244A_ = chart.spr_u244A_ - (labelSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + labelOffset);
                  chart.spr_u21A1_ = chart.spr_u21A1_ + labelSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + labelOffset + spr_u2031_;
                  return;
               }

               chart.spr_u244A_ = chart.spr_u244A_ - (labelSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + labelOffset);
               chart.spr_u21A1_ = chart.spr_u21A1_ + labelSize.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + labelOffset;
               return;
            case 3:
               if (chart.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()
                  || !chart.spr_u3020__u00B6_/* $VF was: spr〠¶ */().spr_u257A__u2026_/* $VF was: spr╺… */() && !chart.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                  if (chart.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */() && categoryAxis.spr_u25A5__u2026_/* $VF was: spr▥… */() == sproaba.spr_u2031_) {
                     rect[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(rect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - spr_u2031_);
                     return;
                  }

                  spr_u2580__u2103_/* $VF was: spr▀℃ */(sprquba.spr_u2327__u2109_/* $VF was: spr⌧℉ */(categoryAxis), rect, (boolean)isDisplayAxisSameAsBar, labelSize, labelOffset);
                  return;
               }

               if (chart.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */() && categoryAxis.spr_u25A5__u2026_/* $VF was: spr▥… */() == sproaba.spr_u2031_) {
                  chart.spr_u21A1_ = chart.spr_u21A1_ + spr_u2031_;
                  return;
               }

               spr_u2580__u2103_/* $VF was: spr▀℃ */(sprquba.spr_u2327__u2109_/* $VF was: spr⌧℉ */(categoryAxis), rect, (boolean)isDisplayAxisSameAsBar, labelSize, labelOffset);
               return;
         }
      }
   }

   private static void spr_u257A__u2109_/* $VF was: spr╺℉ */(sprxaa g, sprlmba chart, sprqrba firstPrimarySeries, sprqrba firstSecondarySeries, sprpeja[] rect) {
      if (!firstPrimarySeries.spr_u2326__u2109_/* $VF was: spr⌦℉ */() && !firstSecondarySeries.spr_u2326__u2109_/* $VF was: spr⌦℉ */()) {
         if (firstPrimarySeries.spr_u2550__u2103_/* $VF was: spr═℃ */() || firstSecondarySeries.spr_u2550__u2103_/* $VF was: spr═℃ */()) {
            sprphja a = new sprphja(chart.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 0.2F, chart.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
            int ax = chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2512__u2026_/* $VF was: spr┒… */() == sprhhba.spr_u2020_ ? 0 : 1;
            int axx = chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2512__u2026_/* $VF was: spr┒… */() == sprhhba.spr_u2020_ ? 0 : 1;
            sprpeja[] var33;
            if (!chart.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()) {
               if (firstPrimarySeries.spr_u2550__u2103_/* $VF was: spr═℃ */() && ax != 0) {
                  chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u224C_ = a.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2504_ = a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               }

               if (firstSecondarySeries.spr_u2550__u2103_/* $VF was: spr═℃ */() && axx != 0) {
                  chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u224C_ = a.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2504_ = a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               }

               var33 = rect;
            } else {
               sprlfja axxx = sprlfja.spr_u203C_;
               int axxxx = 0;
               int axxxxx = 0;
               if (firstPrimarySeries.spr_u2550__u2103_/* $VF was: spr═℃ */() && ax != 0) {
                  chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u224C_ = a.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2504_ = a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                  sprlfja axxxxxx = sprzdba.spr_u2542__u2102_/* $VF was: spr╂ℂ */(
                     g, "a", chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250B__u00AC_/* $VF was: spr┋¬ */()
                  );
                  chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u2551__u2103_/* $VF was: spr║℃ */(axxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2);
                  axxxx = chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250E__u2103_/* $VF was: spr┎℃ */();

                  int axxxxxxx;
                  for (int var31 = axxxxxxx = 0; var31 < chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u00AC_.size(); var31 = ++axxxxxxx) {
                     String axxxxxxxx = chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u00AC_.get(axxxxxxx).toString();
                     sprhhp axxxxxxxxx = chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250B__u00AC_/* $VF was: spr┋¬ */();
                     int axxxxxxxxxx = chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */();
                     sprlfja axxxxxxxxxxx;
                     if ((axxxxxxxxxxx = sprzdba.spr_u2592__u2102_/* $VF was: spr▒ℂ */(
                              chart.spr_u2243__u2026_/* $VF was: spr≃… */(), axxxxxxxx, axxxxxxxxxx, axxxxxxxxx, a, sprwjba.spr_u2021_, sprwjba.spr_u2021_
                           ))
                           .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                        > axxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
                        axxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(axxxxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     }

                     if (axxxxxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > axxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
                        axxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(axxxxxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                     }
                  }
               }

               if (firstSecondarySeries.spr_u2550__u2103_/* $VF was: spr═℃ */() && axx != 0) {
                  chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u224C_ = a.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2504_ = a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                  sprlfja var24 = sprzdba.spr_u2542__u2102_/* $VF was: spr╂ℂ */(
                     g, "a", chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250B__u00AC_/* $VF was: spr┋¬ */()
                  );
                  chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u2551__u2103_/* $VF was: spr║℃ */(var24.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2);
                  axxxxx = chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250E__u2103_/* $VF was: spr┎℃ */();

                  int var25;
                  for (int var32 = var25 = 0; var32 < chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u00AC_.size(); var32 = ++var25) {
                     String var26 = chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u00AC_.get(var25).toString();
                     sprhhp var27 = chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250B__u00AC_/* $VF was: spr┋¬ */();
                     int var28 = chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */();
                     sprlfja var29;
                     if ((var29 = sprzdba.spr_u2592__u2102_/* $VF was: spr▒ℂ */(chart.spr_u2243__u2026_/* $VF was: spr≃… */(), var26, var28, var27, a, sprwjba.spr_u2021_, sprwjba.spr_u2021_))
                           .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                        > axxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
                        axxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(var29.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     }

                     if (var29.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > axxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
                        axxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(var29.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                     }
                  }
               }

               if (axxx == sprlfja.spr_u203C_) {
                  if (axxxx < axxxxx) {
                     axxxx = axxxxx;
                  }

                  axxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(axxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + axxxx);
                  axxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(axxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + axxxx);
               }

               var33 = rect;
               rect[0].spr_u2519__u201C__uFEFF__u2014_/* $VF was: spr┙“﻿— */(-axxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), -axxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
            }

            sprtkba.spr_u250F__u2102_/* $VF was: spr┏ℂ */(var33);
            int axxx = 15;
            if (rect[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() < axxx) {
               rect[0].spr_u2504__u00A7_/* $VF was: spr┄§ */(axxx);
            }

            if (rect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() < axxx) {
               rect[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(axxx);
            }
         }
      } else {
         sprxaba a = firstPrimarySeries.spr_u2583_/* $VF was: spr▃ */();
         sprxaba ax = firstSecondarySeries.spr_u2583_/* $VF was: spr▃ */();
         int axx = 75;
         int axxx = 100;
         sprmfba.spr_u257C__u322F__u20E0_/* $VF was: spr╼㈯⃠ */(chart, rect, firstPrimarySeries);
         sprmfba.spr_u257C__u322F__u20E0_/* $VF was: spr╼㈯⃠ */(chart, rect, firstSecondarySeries);
         if (a != sprxaba.spr_uFEFF__u2014_ && ax != sprxaba.spr_uFEFF__u2014_) {
            if (a != sprxaba.spr_u250B_ && ax != sprxaba.spr_u250B_) {
               sprtkba.spr_u250F__u2102_/* $VF was: spr┏ℂ */(rect);
            } else {
               if (a == sprxaba.spr_u250B_) {
                  axx = firstPrimarySeries.spr_u253B__u00A7_/* $VF was: spr┻§ */();
                  axxx = firstPrimarySeries.spr_u232E__u00B6_/* $VF was: spr⌮¶ */();
               }

               if (ax == sprxaba.spr_u250B_) {
                  axx = firstSecondarySeries.spr_u253B__u00A7_/* $VF was: spr┻§ */();
                  axxx = firstSecondarySeries.spr_u232E__u00B6_/* $VF was: spr⌮¶ */();
               }

               int var22;
               sprlmba var30;
               if ((var22 = 100 * rect[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() / (200 + axx + axxx / 2)) <= rect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2) {
                  var30 = chart;
                  chart.spr_u25A7__u2109_/* $VF was: spr▧℉ */(var22);
               } else {
                  var30 = chart;
                  chart.spr_u25A7__u2109_/* $VF was: spr▧℉ */(rect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2);
               }

               var30.spr_u2584__u2109_/* $VF was: spr▄℉ */((int)(chart.spr_u2508__u3004_/* $VF was: spr┈〄 */() * axx / 100.0F));
               chart.spr_u251F__u3004_/* $VF was: spr┟〄 */((int)(chart.spr_u2508__u3004_/* $VF was: spr┈〄 */() * axxx / 100.0F / 2.0F));
            }
         } else {
            if (a == sprxaba.spr_uFEFF__u2014_) {
               axx = firstPrimarySeries.spr_u253B__u00A7_/* $VF was: spr┻§ */();
               axxx = firstPrimarySeries.spr_u232E__u00B6_/* $VF was: spr⌮¶ */();
            }

            if (ax == sprxaba.spr_uFEFF__u2014_) {
               axx = firstSecondarySeries.spr_u253B__u00A7_/* $VF was: spr┻§ */();
               axxx = firstSecondarySeries.spr_u232E__u00B6_/* $VF was: spr⌮¶ */();
            }

            int axxxx;
            sprlmba var10000;
            if ((axxxx = 100 * rect[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() / (200 + 2 * axx + axxx)) <= rect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2) {
               var10000 = chart;
               chart.spr_u25A7__u2109_/* $VF was: spr▧℉ */(axxxx);
            } else {
               var10000 = chart;
               chart.spr_u25A7__u2109_/* $VF was: spr▧℉ */(rect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2);
            }

            var10000.spr_u2584__u2109_/* $VF was: spr▄℉ */((int)(chart.spr_u2508__u3004_/* $VF was: spr┈〄 */() * axx / 100.0F));
            chart.spr_u251F__u3004_/* $VF was: spr┟〄 */((int)(chart.spr_u2508__u3004_/* $VF was: spr┈〄 */() * axxx / 100.0F));
         }
      }
   }

   private static void spr_u2155__u322B__u20E1_/* $VF was: spr⅕㈫⃡ */(sprdmba axis, sprumba nSeries) {
      sprwvn a = axis.spr_u00AC_;
      int ax;
      sprumba var10000;
      if (axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() != sprykba.spr_u203C_ && axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() != sprykba.spr_u2026_) {
         ax = 0;
         var10000 = nSeries;
      } else {
         ax = 1;
         var10000 = nSeries;
      }

      sprvz axx = var10000.spr_u250C__u2109_/* $VF was: spr┌℉ */();

      int axxx;
      for (int var39 = axxx = 0; var39 < axx.size(); var39 = ++axxx) {
         sprqrba axxxx;
         sprxaba axxxxx = (axxxx = (sprqrba)axx.spr_u232C__u00A9_/* $VF was: spr⌬© */(axxx)).spr_u258D__u2103_/* $VF was: spr▍℃ */();
         sprrtba axxxxxx;
         int axxxxxxx;
         if ((ax != 0 ? (axxxxxx = axxxx.spr_u2514__u2109_/* $VF was: spr└℉ */()) : (axxxxxx = axxxx.spr_u2523__u2103_/* $VF was: spr┣℃ */())) != null
            && axxxxxx.spr_u3020__u2026_/* $VF was: spr〠… */() != spryaba.spr_u2020_) {
            for (int var40 = axxxxxxx = 0; var40 < axxxx.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); var40 = ++axxxxxxx) {
               sprloba axxxxxxxx = axxxx.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(axxxxxxx);
               double axxxxxxxxx = 0.0;
               if (ax != 0) {
                  axxxxxxxxx = axxxxxxxx.spr_u215F__u2026_/* $VF was: spr⅟… */();
               } else {
                  axxxxxxxxx = axxxxxxxx.spr_u222E__u2018_/* $VF was: spr∮‘ */();
               }

               double axxxxxxxxxx = 0.0;
               double axxxxxxxxxxx = 0.0;
               int var43;
               switch (sprjvba.spr_u2018_[axxxxxx.spr_u2583_/* $VF was: spr▃ */().ordinal()]) {
                  case 1:
                     axxxxxxxxxxx = axxxxxxxxxx = axxxxxx.spr_u2159__u00B6_/* $VF was: spr⅙¶ */();
                     var43 = ax;
                     break;
                  case 2:
                     axxxxxxxxxx = axxxxxx.spr_u2159__u00B6_/* $VF was: spr⅙¶ */() * Math.abs(axxxxxxxxx) / 100.0;
                     axxxxxxxxxxx = axxxxxx.spr_u2159__u00B6_/* $VF was: spr⅙¶ */() * Math.abs(axxxxxxxxx) / 100.0;
                     var43 = ax;
                     break;
                  case 3:
                     double axxxxxxxxxxxx = 0.0;

                     label162: {
                        try {
                           axxxxxxxxxxxx = axxxxxx.spr_u2156__u2026_/* $VF was: spr⅖… */().size() > axxxxxxx
                              ? sprpkja.spr_u250A__u2019_/* $VF was: spr┊’ */(axxxxxx.spr_u2156__u2026_/* $VF was: spr⅖… */().spr_u232C__u00A9_/* $VF was: spr⌬© */(axxxxxxx))
                              : 0.0;
                        } catch (sprcqq var26) {
                           spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(var26);
                           break label162;
                        }

                     }

                     axxxxxxxxxx = axxxxxxxxxxxx;

                     label157: {
                        try {
                           axxxxxxxxxxxx = axxxxxx.spr_u233E__u2018_/* $VF was: spr⌾‘ */().size() > axxxxxxx
                              ? sprpkja.spr_u250A__u2019_/* $VF was: spr┊’ */(axxxxxx.spr_u233E__u2018_/* $VF was: spr⌾‘ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(axxxxxxx))
                              : 0.0;
                        } catch (sprcqq var25) {
                           spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(var25);
                           break label157;
                        }

                     }

                     axxxxxxxxxxx = axxxxxxxxxxxx;
                  default:
                     var43 = ax;
               }

               // Original BCI 373–715: slot 11 is the point value, 13/15 are
               // interval widths; the branch-local accumulation uses 17/19/21.
               if (var43 != 0 && (axxxxx == sprxaba.spr_u21AE_ || axxxxx == sprxaba.spr_u232E_)) {
                  double groupedValue = axxxxxxxxx;
                  for (int priorSeries = 0; priorSeries < axxx; priorSeries++) {
                     sprloba point = ((sprqrba)axx.spr_u232C__u00A9_/* $VF was: spr⌬© */(priorSeries))
                        .spr_u2550__u2109_/* $VF was: spr═℉ */()
                        .spr_u258A__u2109_/* $VF was: spr▊℉ */(axxxxxxx);
                     if (point != null) {
                        double sample = point.spr_u215F__u2026_/* $VF was: spr⅟… */();
                        if (sample > 0.0 && axxxxxxxxx > 0.0) {
                           groupedValue += sample;
                        }
                        if (sample <= 0.0 && axxxxxxxxx <= 0.0) {
                           groupedValue += sample;
                        }
                     }
                  }
                  axxxxxxxxx = groupedValue;
               } else if (var43 != 0 && (axxxxx == sprxaba.spr_u2507_ || axxxxx == sprxaba.spr_u222E_)) {
                  double groupedValue = axxxxxxxxx;
                  double totalAbsolute = 0.0;
                  for (int priorSeries = 0; priorSeries < axxx; priorSeries++) {
                     sprloba point = ((sprqrba)axx.spr_u232C__u00A9_/* $VF was: spr⌬© */(priorSeries))
                        .spr_u2550__u2109_/* $VF was: spr═℉ */()
                        .spr_u258A__u2109_/* $VF was: spr▊℉ */(axxxxxxx);
                     if (point != null) {
                        double sample = point.spr_u215F__u2026_/* $VF was: spr⅟… */();
                        if (sample > 0.0 && axxxxxxxxx > 0.0) {
                           groupedValue += sample;
                        }
                        if (sample <= 0.0 && axxxxxxxxx <= 0.0) {
                           groupedValue += sample;
                        }
                     }
                  }
                  for (int everySeries = 0; everySeries < axx.size(); everySeries++) {
                     sprloba point = ((sprqrba)axx.spr_u232C__u00A9_/* $VF was: spr⌬© */(everySeries))
                        .spr_u2550__u2109_/* $VF was: spr═℉ */()
                        .spr_u258A__u2109_/* $VF was: spr▊℉ */(axxxxxxx);
                     if (point != null) {
                        totalAbsolute += Math.abs(point.spr_u215F__u2026_/* $VF was: spr⅟… */());
                     }
                  }
                  axxxxxxxxx = groupedValue * 100.0 / totalAbsolute;
                  axxxxxxxxxxx = axxxxxxxxxxx * 100.0 / totalAbsolute;
                  axxxxxxxxxx = axxxxxxxxxx * 100.0 / totalAbsolute;
               }

               if (axxxxxxxxxxx > 0.0
                  && axxxxxxxxxxx + axxxxxxxxx >= axis.spr_u2510__u00A9_/* $VF was: spr┐© */()
                  && (axxxxxx.spr_u3020__u2026_/* $VF was: spr〠… */() == spryaba.spr_u2031_ || axxxxxx.spr_u3020__u2026_/* $VF was: spr〠… */() == spryaba.spr_u201C_)) {
                  double var30;
                  for (double var48 = var30 = axis.spr_u2510__u00A9_/* $VF was: spr┐© */() + axis.spr_u2154__u2026_/* $VF was: spr⅔… */();
                     var48 <= axxxxxxxxxxx + axxxxxxxxx + axis.spr_u2154__u2026_/* $VF was: spr⅔… */();
                     var48 = var30 += axis.spr_u2154__u2026_/* $VF was: spr⅔… */()
                  ) {
                     a.add(0, var30);
                  }

                  axis.spr_u2524__u2026_/* $VF was: spr┤… */((Double)a.get(0));
               }

               if (axxxxxxxxxx < 0.0
                  && -axxxxxxxxxx + axxxxxxxxx >= axis.spr_u2510__u00A9_/* $VF was: spr┐© */()
                  && (axxxxxx.spr_u3020__u2026_/* $VF was: spr〠… */() == spryaba.spr_u2031_ || axxxxxx.spr_u3020__u2026_/* $VF was: spr〠… */() == spryaba.spr_u2018_)) {
                  double var31;
                  for (double var49 = var31 = axis.spr_u2510__u00A9_/* $VF was: spr┐© */() + axis.spr_u2154__u2026_/* $VF was: spr⅔… */();
                     var49 <= -axxxxxxxxxx + axxxxxxxxx + axis.spr_u2154__u2026_/* $VF was: spr⅔… */();
                     var49 = var31 += axis.spr_u2154__u2026_/* $VF was: spr⅔… */()
                  ) {
                     a.add(0, var31);
                  }

                  axis.spr_u2524__u2026_/* $VF was: spr┤… */((Double)a.get(0));
               }

               if (axxxxxxxxxx > 0.0
                  && axxxxxxxxx - axxxxxxxxxx < axis.spr_u2551__u00A9_/* $VF was: spr║© */()
                  && (axxxxxx.spr_u3020__u2026_/* $VF was: spr〠… */() == spryaba.spr_u2031_ || axxxxxx.spr_u3020__u2026_/* $VF was: spr〠… */() == spryaba.spr_u2018_)) {
                  double var32;
                  for (double var50 = var32 = axis.spr_u2551__u00A9_/* $VF was: spr║© */() - axis.spr_u2154__u2026_/* $VF was: spr⅔… */();
                     var50 >= axxxxxxxxx - axxxxxxxxxx - axis.spr_u2154__u2026_/* $VF was: spr⅔… */();
                     var50 = var32
                  ) {
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(a, var32);
                     var32 -= axis.spr_u2154__u2026_/* $VF was: spr⅔… */();
                  }

                  axis.spr_u201C__u2018_/* $VF was: spr“‘ */((Double)a.get(a.size() - 1));
               }

               if (axxxxxxxxxxx < 0.0
                  && axxxxxxxxx + axxxxxxxxxxx <= axis.spr_u2551__u00A9_/* $VF was: spr║© */()
                  && (axxxxxx.spr_u3020__u2026_/* $VF was: spr〠… */() == spryaba.spr_u2031_ || axxxxxx.spr_u3020__u2026_/* $VF was: spr〠… */() == spryaba.spr_u201C_)) {
                  double var33;
                  for (double var51 = var33 = axis.spr_u2551__u00A9_/* $VF was: spr║© */() - axis.spr_u2154__u2026_/* $VF was: spr⅔… */();
                     var51 >= axxxxxxxxx + axxxxxxxxxxx - axis.spr_u2154__u2026_/* $VF was: spr⅔… */();
                     var51 = var33
                  ) {
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(a, var33);
                     var33 -= axis.spr_u2154__u2026_/* $VF was: spr⅔… */();
                  }

                  axis.spr_u201C__u2018_/* $VF was: spr“‘ */((Double)a.get(a.size() - 1));
               }
            }
         }
      }
   }

   public static int spr_u201D_ = 10;
   public static int spr_u2031_ = 8;

   public static sprwvn spr_u2544__u2109_/* $VF was: spr╄℉ */(spruba spruba) {
      sprwvn sprwvn = null;
      sprwvn sprwvnx = sprwvn = new sprxnba();
      spr_u3020__u322B__u20E1_/* $VF was: spr〠㈫⃡ */(spruba, spr_u2595__u2102_/* $VF was: spr▕ℂ */(spruba) - 1, 0, sprwvn);
      return sprwvnx;
   }

   public static boolean spr_u2518__u2109_/* $VF was: spr┘℉ */(sprlmba sprlmba) {
      return sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2447_
         || sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2046_
         || sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2504_
         || sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u251D_
         || sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u233B_;
   }

   public static float spr_uFEFF__u2014__u2109_/* $VF was: spr﻿—℉ */(sprxaa sprxaa, sprdmba sprdmba, boolean i, sprqrba sprqrba, sprpeja sprpeja) {
      if (sprdmba.spr_u2512__u2026_/* $VF was: spr┒… */() == sprhhba.spr_u2020_) {
         return 0.0F;
      }

      sprxaba sprxaba = sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */();
      sprkqba a = sprdmba.spr_u2588__u3004_/* $VF was: spr█〄 */();
      sprloba sprloba = sprqrba.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(0);
      String s = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("iF逴畁栒彦");
      boolean j = false;
      if (sprloba != null) {
         s = sprloba.spr_u2579__u2026_/* $VF was: spr╹… */();
         j = sprloba.spr_u2447__u2026_/* $VF was: spr⑇… */();
      }

      int k = 0;
      if (a.spr_u2158__u00A7_/* $VF was: spr⅘§ */() && sprloba != null) {
         k = 1;
      }

      String s1 = "";

      int ax;
      for (int i1 = ax = 0; i1 < sprdmba.spr_u00AC_.size(); i1 = ++ax) {
         double d0 = (Double)sprdmba.spr_u00AC_.get(ax);
         if (sprxaba == sprxaba.spr_u222E_ || sprxaba == sprxaba.spr_u2507_) {
            d0 /= 100.0;
            s = sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("]a");
         }

         String s2 = "";
         if ((k != 0 ? (s2 = sprilba.spr_u224B__u2102_/* $VF was: spr≋ℂ */(d0, s, j)) : (s2 = sprquba.spr_u2513__u2103_/* $VF was: spr┓℃ */(sprdmba, d0))).length()
            > s1.length()) {
            s1 = s2;
         }
      }

      sprlfja sprlfja = new sprlfja(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      new sprphja();
      sprphja sprphja;
      if (a.spr_u250C__u00B6_/* $VF was: spr┌¶ */() == 0) {
         sprphja = sprzdba.spr_u2546__u2102_/* $VF was: spr╆ℂ */(
            sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */(),
            s1,
            a.spr_u250C__u00B6_/* $VF was: spr┌¶ */(),
            a.spr_u250B__u00AC_/* $VF was: spr┋¬ */(),
            sprtkba.spr_u25A9__u322B__u20E1_/* $VF was: spr▩㈫⃡ */(sprlfja),
            sprwjba.spr_u2021_,
            sprwjba.spr_u2021_
         );
      } else {
         sprphja = sprzdba.spr_u2546__u2102_/* $VF was: spr╆ℂ */(
            sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */(),
            s1,
            a.spr_u250C__u00B6_/* $VF was: spr┌¶ */(),
            a.spr_u250B__u00AC_/* $VF was: spr┋¬ */(),
            sprtkba.spr_u25A9__u322B__u20E1_/* $VF was: spr▩㈫⃡ */(sprlfja),
            sprwjba.spr_u2021_,
            sprwjba.spr_u2021_
         );
      }

      float f = 0.0F;
      return i ? sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * (sprdmba.spr_u00AC_.size() - 1) : sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * (sprdmba.spr_u00AC_.size() - 1);
   }

   public static String spr_u257B__u2109_/* $VF was: spr╻℉ */(sprlmba sprlmba) {
      sprumba sprumba = sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */();
      sprumba sprumbax = new sprumba(sprlmba);
      sprumba sprumbaxx = new sprumba(sprlmba);
      Iterator iterator = sprumba.iterator();

      while (iterator.hasNext()) {
         sprqrba a;
         if ((a = (sprqrba)iterator.next()).spr_u2517__u2103_/* $VF was: spr┗℃ */() == sprpiba.spr_u201D_) {
            sprumbax.spr_u2534__u2103_/* $VF was: spr┴℃ */(a);
         } else {
            sprumbaxx.spr_u2534__u2103_/* $VF was: spr┴℃ */(a);
         }
      }

      if (sprumbax.spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0) {
         return sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "9B\u0006ZI]\f\\\u0000K\u001a\u000e\b\\\f\u000e\bB\u0005\u000e\u0006@I]\fM\u0006@\rO\u001bWIO\u0011G\u001a\u0000Ic\u001c]\u001d\u000e\u001aK\u001d\u000e\u0006@\f\u000e\u0006\\IC\u0006\\\f\u000e\u0006HI~\u0005A\u001d\u000e\u001aK\u001bG\f]IA\u0007\u000e\u0019\\\u0000C\b\\\u0010\u000e\bV\u0000]H"
         );
      }

      spr_u258C__u2102_/* $VF was: spr▌ℂ */(sprumba);
      sprqrba sprqrba = sprumbax.spr_u2519__u2109_/* $VF was: spr┙℉ */(0);

      int i;
      for (int l = i = 1; l < sprumbax.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l = ++i) {
         sprqrba sprqrbax;
         if ((sprqrbax = sprumbax.spr_u2519__u2109_/* $VF was: spr┙℉ */(i)).spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */()) {
            sprqrbax.spr_u251E__u2103_/* $VF was: spr┞℃ */(sprpiba.spr_u2020_);
            sprumbaxx.spr_u2534__u2103_/* $VF was: spr┴℃ */(sprqrbax);
         }
      }

      sprqrba sprqrbax = new sprqrba(sprlmba, null, sprxaba.spr_uFE34_);
      if (sprumbaxx.size() > 0) {
         sprqrbax = sprumbaxx.spr_u2519__u2109_/* $VF was: spr┙℉ */(0);
      } else {
         sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u251B__u00A9_/* $VF was: spr┛© */(false);
         sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2511__u00A7_/* $VF was: spr┑§ */("");
         sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u251B__u00A9_/* $VF was: spr┛© */(false);
         sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2511__u00A7_/* $VF was: spr┑§ */("");
      }

      int j;
      for (int k = j = 1; k < sprumbaxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = ++j) {
         if (sprumbaxx.spr_u2519__u2109_/* $VF was: spr┙℉ */(j).spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */()) {
            return sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0017\u0002)\bd\u000e,\f6\u0019d\u0019=\u001d!\u001ed\u000e%\u0003*\u00020M&\bd\u000e+\u0000&\u0004*\b M3\u00040\u0005d\u00020\u0005!\u001fd\u0019=\u001d!\u001ee"
            );
         }
      }

      return "";
   }

   public static int spr_u2584__u2103_/* $VF was: spr▄℃ */(sprsuja sprsuja, sprgeja sprgeja) {
      int i = 6;
      if (sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */() + i < sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) {
         return 2;
      } else if (sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */() - i > sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) {
         return 4;
      } else if (sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() < sprsuja.spr_u3181_()) {
         return 3;
      } else {
         return sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */() >= sprsuja.spr_u3181_() ? 1 : 0;
      }
   }

   public static void spr_u257F__u2109_/* $VF was: spr╿℉ */(
      sprxaa sprxaa, sprdmba sprdmba, double d0, double d1, sprwvn sprwvn, sprxaba sprxaba, sprpeja sprpeja, boolean i, sprqrba sprqrba
   ) {
      double d2 = d0;
      double d3 = d1;
      sprlmba sprlmba = sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      if (d0 == d1 && d0 == 0.0) {
         sprdmba.spr_u2524__u2026_/* $VF was: spr┤… */(10.0);
         d0 = 10.0;
         d2 = 10.0;
         sprdmba.spr_u201C__u2018_/* $VF was: spr“‘ */(1.0);
      }

      boolean a = sprdmba.spr_u244A__u2026_/* $VF was: spr⑊… */();
      boolean j = sprdmba.spr_u2510__u2026_/* $VF was: spr┐… */();
      double d4 = 0.0;
      int k = 1;
      boolean ax;
      if (ax = sprqrba.spr_u2530__u2109_/* $VF was: spr┰℉ */()) {
         if (d0 == 100.0 && sprdmba.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
            sprdmba.spr_u2524__u2026_/* $VF was: spr┤… */(100.0);
         }

         if (d1 >= 1.0 && sprdmba.spr_u2510__u2026_/* $VF was: spr┐… */()) {
            sprdmba.spr_u201C__u2018_/* $VF was: spr“‘ */(1.0);
         }
      }

      double d5 = 0.0;
      double d6 = 0.0;
      double[] adouble5 = new double[1];
      boolean flag2 = true;
      adouble5[0] = d5;
      double[] adouble = adouble5;
      adouble5 = new double[1];
      flag2 = true;
      adouble5[0] = d6;
      double[] adouble1 = adouble5;
      adouble5 = new double[1];
      flag2 = true;
      adouble5[0] = d1;
      double[] adouble2 = adouble5;
      adouble5 = new double[1];
      flag2 = true;
      adouble5[0] = d0;
      double[] adouble3 = adouble5;
      adouble5 = new double[1];
      flag2 = true;
      adouble5[0] = d4;
      double[] adouble4 = adouble5;
      int[] aint1 = new int[1];
      flag2 = true;
      aint1[0] = k;
      int[] axx = aint1;
      spr_u2018__u2109_/* $VF was: spr‘℉ */(adouble, adouble1, adouble2, adouble3, adouble4, axx, sprdmba, (boolean)i);
      d5 = adouble[0];
      d6 = adouble1[0];
      d1 = adouble2[0];
      d0 = adouble3[0];
      d4 = adouble4[0];
      k = aint1[0];
      spr_u322B__u20E1__u2102_/* $VF was: spr㈫⃡ℂ */(sprdmba, k, d4, d6, d5, sprwvn, d2, d3, a, j, ax);
      int l = spr_u2508__u2102_/* $VF was: spr┈ℂ */(sprxaa, sprdmba, (boolean)i, sprqrba, sprpeja);
      int axxx = 0;
      sprdmba sprdmbax;
      if (sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2585__u3004_/* $VF was: spr▅〄 */()) {
         if (i) {
            sprdmbax = sprdmba;
            axxx = (int)sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         } else {
            sprdmbax = sprdmba;
            axxx = (int)sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         }
      } else if (i) {
         axxx = sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         sprdmbax = sprdmba;
      } else {
         axxx = sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         sprdmbax = sprdmba;
      }

      while (sprdmbax.spr_u2592__u2026_/* $VF was: spr▒… */() && sprwvn.size() > 3 && l > axxx && axxx != 0) {
         d4++;
         sprdmbax = sprdmba;
         spr_u322B__u20E1__u2102_/* $VF was: spr㈫⃡ℂ */(sprdmba, k, d4, d6, d5, sprwvn, d2, d3, a, j, ax);
         l = spr_u2508__u2102_/* $VF was: spr┈ℂ */(sprxaa, sprdmba, (boolean)i, sprqrba, sprpeja);
      }

      if (sprwvn.size() >= 2) {
         sprdmba.spr_u2524__u2026_/* $VF was: spr┤… */(sprdmba.spr_u232E__u3004_/* $VF was: spr⌮〄 */((Double)sprwvn.get(0)));
         sprdmba.spr_u201C__u2018_/* $VF was: spr“‘ */(sprdmba.spr_u232E__u3004_/* $VF was: spr⌮〄 */((Double)sprwvn.get(sprwvn.size() - 1)));
         if (sprdmba.spr_u2592__u2026_/* $VF was: spr▒… */()) {
            sprdmba.spr_u2021__u2018_/* $VF was: spr‡‘ */(sprdmba.spr_u232E__u3004_/* $VF was: spr⌮〄 */(d4));
         }

         if (sprdmba.spr_u2326__u2026_/* $VF was: spr⌦… */()) {
            sprdmba.spr_u222D__u2026_/* $VF was: spr∭… */(sprdmba.spr_u2154__u2026_/* $VF was: spr⅔… */());
         }
      }
   }

   public static void spr_u2157__u2103_/* $VF was: spr⅗℃ */(sprxaa sprxaa, sprdmba sprdmba, sprwvn sprwvn, sprpeja sprpeja, sprxaba sprxaba, sprumba sprumba, boolean i) {
      sprwvn.clear();
      sprlmba a = sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      int ax = spr_u251A__u2102_/* $VF was: spr┚ℂ */(sprumba.spr_u222C__u2109_/* $VF was: spr∬℉ */());
      if (sprxaba != sprxaba.spr_u2013_ && sprxaba != sprxaba.spr_u21A1_) {
         spr_u25A4__u2103_/* $VF was: spr▤℃ */(sprdmba);
         if (sprdmba.spr_u25A5__u2026_/* $VF was: spr▥… */() == sproaba.spr_u2031_) {
            spr_u2102__u2102_(sprxaa, sprdmba, sprpeja, sprxaba, sprumba, (boolean)i);
         } else {
            sprwvn sprwvnx;
            if ((sprdmba.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u00B6_
                     ? (sprwvnx = a.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u258B__u2103_/* $VF was: spr▋℃ */())
                     : (sprwvnx = a.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u203B__u2109_/* $VF was: spr※℉ */()))
                  .size()
               > 0) {
               boolean k = spr_u257F__u2103_/* $VF was: spr╿℃ */(sprwvnx);

               int l1;
               for (int j4 = l1 = 0; j4 < sprwvnx.size() && l1 < ax; j4 = ++l1) {
                  sprfnba axx;
                  if ((axx = (sprfnba)sprwvnx.get(l1)).spr_u2440__u2018_/* $VF was: spr⑀‘ */() && k) {
                     String s1 = sprrbba.spr_u252E__u322F__u20E0_/* $VF was: spr┮㈯⃠ */(
                        sprtkba.spr_u257D__u322B__u20E1_/* $VF was: spr╽㈫⃡ */(sprpkja.spr_u250A__u2019_/* $VF was: spr┊’ */(axx.spr_u00A9__u2018_/* $VF was: spr©‘ */()), a.spr_u2503__u2026_/* $VF was: spr┃… */()),
                        axx.spr_u2591__u2026_/* $VF was: spr░… */(),
                        axx.spr_u257C__u00B6_/* $VF was: spr╼¶ */()
                     );
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, s1);
                  } else if (axx.spr_u00A9__u2018_/* $VF was: spr©‘ */() != null) {
                     String s = axx.spr_u00A9__u2018_/* $VF was: spr©‘ */().toString();
                     if (sprxaba == sprxaba.spr_u2020_
                        && axx.spr_u222F__u2026_/* $VF was: spr∯… */() != null
                        && axx.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u00A9__u2018_/* $VF was: spr©‘ */() != null) {
                        s = (String)axx.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u00A9__u2018_/* $VF was: spr©‘ */() + (String)axx.spr_u00A9__u2018_/* $VF was: spr©‘ */();
                     }

                     int k2 = 0;
                     String[] astring;
                     if ((astring = s.split(sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("rG"))).length == 2) {
                        int l2 = 1;

                        int j3;
                        for (int k4 = j3 = 0; k4 < astring[1].length(); k4 = ++j3) {
                           if (astring[1].charAt(j3) != '0') {
                              l2 = 0;
                           }
                        }

                        if (l2 != 0) {
                           k2 = 1;
                        }
                     }

                     label166: {
                        int i3;
                        i3 = 0;
                        label165:
                        if (sprdmba.spr_u2444__u2026_/* $VF was: spr⑄… */() != null
                           && (
                              sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("]a").equals(sprdmba.spr_u2444__u2026_/* $VF was: spr⑄… */().spr_u2440__u00AC_/* $VF was: spr⑀¬ */())
                                 || sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eG\u001eL").equals(sprdmba.spr_u2444__u2026_/* $VF was: spr⑄… */().spr_u2440__u00AC_/* $VF was: spr⑀¬ */())
                                 || sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("tCt]a").equals(sprdmba.spr_u2444__u2026_/* $VF was: spr⑄… */().spr_u2440__u00AC_/* $VF was: spr⑀¬ */())
                           )) {
                           try {
                              Double.parseDouble(s);
                              i3 = 1;
                           } catch (Exception exception) {
                              i3 = 0;
                              break label165;
                           }

                           j4 = i3;
                           break label166;
                        }

                        j4 = i3;
                     }

                     if (j4 != 0) {
                        sprwvn.add(Double.parseDouble(s));
                     } else if (k2 != 0) {
                        sprwvn.add(astring[0]);
                     } else {
                        sprwvn.add(s);
                     }
                  }
               }

               for (int l4 = l1 = 0; l4 < sprumba.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l4 = ++l1) {
                  sprqrba sprqrba = sprumba.spr_u2519__u2109_/* $VF was: spr┙℉ */(l1);

                  int j2;
                  for (int i5 = j2 = 0; i5 < sprqrba.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i5 = j2) {
                     sprqrba.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(j2).spr_u2514__u2026_/* $VF was: spr└… */(j2++ + 1);
                  }
               }
            } else {
               int k1;
               if (sprxaba == sprxaba.spr_u201C_) {
                  for (int j5 = k1 = 1; j5 <= sprumba.spr_u2534_/* $VF was: spr┴ */(0).spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j5 = k1) {
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, k1);
                     sprfnba sprfnba = new sprfnba(null, k1);
                     k1++;
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvnx, sprfnba);
                  }
               } else {
                  for (int k5 = k1 = 1; k5 <= ax; k5 = k1) {
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, k1);
                     sprfnba sprfnbax = new sprfnba(null, k1);
                     k1++;
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvnx, sprfnbax);
                  }

                  for (int l5 = k1 = 0; l5 < sprumba.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l5 = ++k1) {
                     sprqrba sprqrba = sprumba.spr_u2519__u2109_/* $VF was: spr┙℉ */(k1);

                     int i2;
                     for (int i6 = i2 = 0; i6 < sprqrba.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i6 = i2) {
                        sprqrba.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(i2).spr_u2514__u2026_/* $VF was: spr└… */(i2++ + 1);
                     }
                  }
               }
            }

            sprdmba sprdmbax;
            if (!sprdmba.spr_u215A__u00B6_/* $VF was: spr⅚¶ */() && !sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
               sprdmbax = sprdmba;
               sprdmba.spr_u201C__u2018_/* $VF was: spr“‘ */(1.0);
               sprdmba.spr_u2524__u2026_/* $VF was: spr┤… */(ax);
            } else {
               sprdmbax = sprdmba;
               sprdmba.spr_u201C__u2018_/* $VF was: spr“‘ */(1.0);
               sprdmba.spr_u2524__u2026_/* $VF was: spr┤… */(ax);
            }

            sprdmbax.spr_u2021__u2018_/* $VF was: spr‡‘ */(1.0);
            sprdmba.spr_u222D__u2026_/* $VF was: spr∭… */(sprdmba.spr_u2154__u2026_/* $VF was: spr⅔… */() / 2.0);
         }
      } else {
         double d0 = 0.0;
         double d1 = 0.0;
         double[] adouble4 = new double[1];
         boolean flag4 = true;
         adouble4[0] = d0;
         double[] adouble = adouble4;
         adouble4 = new double[1];
         flag4 = true;
         adouble4[0] = d1;
         double[] axx = adouble4;
         spr_u2449__u2109_/* $VF was: spr⑉℉ */(sprumba.spr_u222C__u2109_/* $VF was: spr∬℉ */(), adouble, axx, sprdmba);
         d0 = adouble[0];
         d1 = axx[0];
         if (sprxaba == sprxaba.spr_u21A1_ && d0 == 0.0 && d1 == 0.0) {
            sprdmba.spr_u2021__u2018_/* $VF was: spr‡‘ */(1.0);
         }

         int axxx;
         for (int k3 = axxx = 0; k3 < sprumba.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k3 = ++axxx) {
            sprqrba sprqrba = sprumba.spr_u2519__u2109_/* $VF was: spr┙℉ */(axxx);
            double d2 = 0.0;
            double d3 = 0.0;
            sprumba axxxx = new sprumba(a);
            axxxx.spr_u2534__u2103_/* $VF was: spr┴℃ */(sprqrba);
            double[] adouble5 = new double[1];
            boolean flag5 = true;
            adouble5[0] = d2;
            double[] adouble2 = adouble5;
            adouble5 = new double[1];
            flag5 = true;
            adouble5[0] = d3;
            double[] axxxxx = adouble5;
            spr_u2449__u2109_/* $VF was: spr⑉℉ */(axxxx.spr_u222C__u2109_/* $VF was: spr∬℉ */(), adouble2, axxxxx, sprdmba);
            d2 = adouble2[0];
            d3 = axxxxx[0];
            boolean axxxxxx = true;
            sprvuba sprvuba = sprqrba.spr_u2550__u2109_/* $VF was: spr═℉ */();
            int axxxxxxx;
            int l3 = axxxxxxx = 0;

            while (true) {
               if (l3 >= sprvuba.spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {

                  break;
               }

               if (!sprvuba.spr_u2534_/* $VF was: spr┴ */(axxxxxxx).spr_u2153__u2026_/* $VF was: spr⅓… */()) {
                  axxxxxx = false;
                  break;
               }

               l3 = ++axxxxxxx;
            }

            if (axxxxxx || sprqrba.spr_u244A_) {
               sprvuba sprvubax = sprqrba.spr_u2550__u2109_/* $VF was: spr═℉ */();

               int axxxxxxxx;
               for (int i4 = axxxxxxxx = 0; i4 < sprvubax.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i4 = axxxxxxxx) {
                  sprvubax.spr_u2534_/* $VF was: spr┴ */(axxxxxxxx).spr_u2514__u2026_/* $VF was: spr└… */(axxxxxxxx++ + 1);
               }
            }
         }

         boolean flag1 = sprdmba.spr_u244A__u2026_/* $VF was: spr⑊… */();
         boolean flag2 = sprdmba.spr_u2510__u2026_/* $VF was: spr┐… */();
         adouble[0] = d0;
         axx[0] = d1;
         spr_u2449__u2109_/* $VF was: spr⑉℉ */(sprumba.spr_u222C__u2109_/* $VF was: spr∬℉ */(), adouble, axx, sprdmba);
         d0 = adouble[0];
         d1 = axx[0];
         spr_u2242__u2103_/* $VF was: spr≂℃ */(sprxaa, sprdmba, d1, d0, sprwvn, sprxaba, sprpeja, true, sprumba.spr_u2519__u2109_/* $VF was: spr┙℉ */(0));
      }
   }

   public static void spr_u2501__u2103_/* $VF was: spr━℃ */(sprlmba sprlmba) {
      sprxaa a = sprlmba.spr_u2243__u2026_/* $VF was: spr≃… */();
      sprumba ax = sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */();
      if (sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0
         && spr_u251A__u2102_/* $VF was: spr┚ℂ */(sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u222C__u2109_/* $VF was: spr∬℉ */()) != 0) {
         String s = spr_u257B__u2109_/* $VF was: spr╻℉ */(sprlmba);
         if (!"".equals(s)) {
            throw new IllegalArgumentException(s);
         }

         spr_u25A7__u2102_/* $VF was: spr▧ℂ */(sprlmba);
         sprumba sprumbax = new sprumba(sprlmba);
         sprumba sprumbaxx = new sprumba(sprlmba);
         Iterator iterator = ax.iterator();

         while (iterator.hasNext()) {
            sprqrba axx;
            if ((axx = (sprqrba)iterator.next()).spr_u2517__u2103_/* $VF was: spr┗℃ */() == sprpiba.spr_u201D_) {
               sprumbax.spr_u2534__u2103_/* $VF was: spr┴℃ */(axx);
            } else {
               sprumbaxx.spr_u2534__u2103_/* $VF was: spr┴℃ */(axx);
            }
         }

         if (sprlmba.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u257C__u00A7_/* $VF was: spr╼§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0 || spr_u2518__u2109_/* $VF was: spr┘℉ */(sprlmba)) {
            sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2019_ = true;
         }

         if (sprlmba.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u25A9__u00B6_/* $VF was: spr▩¶ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0 || spr_u2518__u2109_/* $VF was: spr┘℉ */(sprlmba)) {
            sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u00B6_ = true;
         }

         sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */()
            .spr_u2530__u2103_/* $VF was: spr┰℃ */(spr_u215F__u322B__u20E1_/* $VF was: spr⅟㈫⃡ */(sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u257C__u00A7_/* $VF was: spr╼§ */()));
         sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */()
            .spr_u253E__u2109_/* $VF was: spr┾℉ */(spr_u215F__u322B__u20E1_/* $VF was: spr⅟㈫⃡ */(sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u25A9__u00B6_/* $VF was: spr▩¶ */()));
         sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */()
            .spr_u00A7__u2109_/* $VF was: spr§℉ */(spr_u2544__u2109_/* $VF was: spr╄℉ */(sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u257C__u00A7_/* $VF was: spr╼§ */()));
         sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */()
            .spr_u25D0__u2103_/* $VF was: spr◐℃ */(spr_u2544__u2109_/* $VF was: spr╄℉ */(sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u25A9__u00B6_/* $VF was: spr▩¶ */()));
         if (!sprlmba.spr_u232B__u2018_/* $VF was: spr⌫‘ */().spr_u2557__u00AC_/* $VF was: spr╗¬ */() && spr_uFE3C__u2109_/* $VF was: spr︼℉ */(sprlmba)) {
            spr_u21C7__u2103_/* $VF was: spr⇇℃ */(sprlmba.spr_u232B__u2018_/* $VF was: spr⌫‘ */(), sprlmba.spr_u250C__u2026_/* $VF was: spr┌… */());
            spr_u25A2__u2103_/* $VF was: spr▢℃ */(sprlmba);
         }

         sprtkba.spr_u2520__u322B__u20E1_/* $VF was: spr┠㈫⃡ */(sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u258B__u2103_/* $VF was: spr▋℃ */(), sprumbax);
         sprtkba.spr_u2520__u322B__u20E1_/* $VF was: spr┠㈫⃡ */(sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u203B__u2109_/* $VF was: spr※℉ */(), sprumbaxx);
         sprqrba sprqrba = sprumbax.spr_u2519__u2109_/* $VF was: spr┙℉ */(0);
         sprqrba sprqrbax = new sprqrba(sprlmba, null, sprxaba.spr_uFE34_);
         if (sprumbaxx.size() > 0) {
            sprqrbax = (sprqrba)sprumbaxx.spr_u2534_/* $VF was: spr┴ */(0);
         }

         boolean axx;
         boolean axxx;
         sprpeja axxxx;
         sprlmba sprlmbax;
         label917: {
            sprtkba.spr_u2554__u322F__u20E0_/* $VF was: spr╔㈯⃠ */(sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), sprumbax, sprqrba);
            sprtkba.spr_u2554__u322F__u20E0_/* $VF was: spr╔㈯⃠ */(sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), sprumbaxx, sprqrbax);
            axx = spr_u2154__u322B__u20E1_/* $VF was: spr⅔㈫⃡ */(sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */());
            axxx = spr_u2154__u322B__u20E1_/* $VF was: spr⅔㈫⃡ */(sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */());
            spr_u2539__u2109_/* $VF was: spr┹℉ */(sprlmba, axx, axxx);
            boolean axxxxx = sprgaba.spr_u222E__u2103_/* $VF was: spr∮℃ */(sprlmba);
            sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */().spr_u2020_ = axxxxx;
            spr_u21A1__u2102_/* $VF was: spr↡ℂ */(sprlmba);
            axxxx = new sprpeja(
               spr_u201D_ + sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
               spr_u201D_ + sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u3181_(),
               sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() - spr_u201D_ * 2,
               sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - spr_u201D_ * 2
            );
            if (sprlmba.spr_u258F__u2026_/* $VF was: spr▏… */()) {
               if (sprumbaxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0
                  && (sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u201C_ || sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2242_ || axxxxx)) {
                  sprqrba sprqrbaxx = sprqrba;
                  int l;
                  if (sprqrba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2242_ || sprqrba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2247_) {
                     for (int j10 = l = 1; j10 < sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j10 = ++l) {
                        if (sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2534_/* $VF was: spr┴ */(l).spr_u2593__u00A7_/* $VF was: spr▓§ */() != null
                           && sprqrbaxx.spr_u2550__u2109_/* $VF was: spr═℉ */() != null
                           && sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2534_/* $VF was: spr┴ */(l).spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */()
                              > sprqrbaxx.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
                           sprqrbaxx = sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2519__u2109_/* $VF was: spr┙℉ */(l);
                        }
                     }
                  }

                  sprpeja[] asprpeja13 = new sprpeja[1];
                  boolean flag18 = true;
                  asprpeja13[0] = axxxx;
                  sprpeja[] asprpeja4 = asprpeja13;
                  sprgaba.spr_u3028__u2102_(a, sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */(), sprqrbaxx, asprpeja4);
                  axxxx = asprpeja4[0];
                  sprlmbax = sprlmba;
                  break label917;
               }

               if (sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u203C_ || sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2510_) {
                  sprpeja[] asprpeja12 = new sprpeja[1];
                  boolean flag17 = true;
                  asprpeja12[0] = axxxx;
                  sprpeja[] asprpeja3 = asprpeja12;
                  sprqrba sprqrbaxx = sprqrba;
                  sprgaba.spr_u3028__u2102_(a, sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */(), sprqrbaxx, asprpeja3);
                  axxxx = asprpeja3[0];
                  sprlmbax = sprlmba;
                  break label917;
               }

               spr_u215D__u2102_/* $VF was: spr⅝ℂ */(sprlmba);
               sprpeja[] asprpeja23 = new sprpeja[1];
               boolean flag31 = true;
               asprpeja23[0] = axxxx;
               sprpeja[] asprpeja = asprpeja23;
               sprgaba.spr_u2326__u2103_/* $VF was: spr⌦℃ */(a, sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */(), asprpeja);
               axxxx = asprpeja[0];
            }

            sprlmbax = sprlmba;
         }

         if (sprlmbax.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            if (sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f\u0007K\fJI\\\f^\u0005O\nKIL\fH\u0006\\\f\u000e\u001bK\u0007J\f\\H")
               .equals(sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2523__u00AC_/* $VF was: spr┣¬ */())) {
               if (sprlmba.spr_u258F__u2026_/* $VF was: spr▏… */()
                  && sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */().spr_u2159__u2109_/* $VF was: spr⅙℉ */().spr_u2557__u3004_/* $VF was: spr╗〄 */() > 0
                  && !sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(
                     sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */().spr_u2159__u2109_/* $VF was: spr⅙℉ */().spr_u2534_/* $VF was: spr┴ */(0).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
                  )) {
                  sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */()
                     .spr_u2511__u00A7_/* $VF was: spr┑§ */(
                        sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */().spr_u2159__u2109_/* $VF was: spr⅙℉ */().spr_u2534_/* $VF was: spr┴ */(0).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
                     );
               } else if (sprlmba.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 1
                  && !sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(sprlmba.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2534_/* $VF was: spr┴ */(0).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
                  sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */()
                     .spr_u2511__u00A7_/* $VF was: spr┑§ */(sprlmba.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2534_/* $VF was: spr┴ */(0).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               } else {
                  sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2511__u00A7_/* $VF was: spr┑§ */("");
               }
            }

            sprphja sprphja = new sprphja(axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 0.9F, axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 0.5F);
            sprlfja sprlfja = sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u251A__u2103_/* $VF was: spr┚℃ */(sprphja);
            if (sprxaba.spr_u201C_.equals(sprlmba.spr_u2583_/* $VF was: spr▃ */())) {
               sprpeja sprpejax = new sprpeja(
                  spr_u201D_ + sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
                  spr_u201D_ + sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u3181_(),
                  sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() - spr_u201D_ * 2,
                  sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - spr_u201D_ * 2
               );
               sprphja = new sprphja(sprpejax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 0.8F, sprpejax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 0.5F);
               sprlfja = sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u251A__u2103_/* $VF was: spr┚℃ */(sprphja);
            }

            sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */()
               .spr_u2503__u2109_/* $VF was: spr┃℉ */()
               .spr_u00AE_
               .spr_u253E__u2122_/* $VF was: spr┾™ */((sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) / 2);
            sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u2122__u00A7_/* $VF was: spr™§ */(sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u3181_() + spr_u201D_);
            sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u25D1__u232E__uFEFF__u2014_/* $VF was: spr◑⌮﻿— */(sprlfja);
            axxxx.spr_u2122__u00A7_/* $VF was: spr™§ */(axxxx.spr_u3181_() + sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + spr_u2031_);
            axxxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + spr_u2031_));
         }

         if (sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            spr_u00A9__u2109_/* $VF was: spr©℉ */(sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axx);
            new sprphja();
            sprphja sprphjaxxxxxxxxxxxxxxxx = new sprphja();
            sprphja sprphjax;
            if (axx) {
               sprphjaxxxxxxxxxxxxxxxx = new sprphja(
                  sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 0.9F, sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 0.9F
               );
               sprphjax = sprphjaxxxxxxxxxxxxxxxx;
               sprlmbax = sprlmba;
            } else {
               sprphjaxxxxxxxxxxxxxxxx = new sprphja(
                  sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 0.9F, sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 0.9F
               );
               sprphjax = sprphjaxxxxxxxxxxxxxxxx;
               sprlmbax = sprlmba;
            }

            sprlfja sprlfja = sprlmbax.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u251A__u2103_/* $VF was: spr┚℃ */(sprphjax);
            if (sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u254B__u2026_/* $VF was: spr╋… */() == sprxjba.spr_u203C_
               && !sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
               sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2023_ = false;
            } else if (sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u254B__u2026_/* $VF was: spr╋… */() != sprxjba.spr_u203C_
               && sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
               sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2023_ = false;
            }

            sprpeja[] asprpeja14 = new sprpeja[1];
            boolean flag19 = true;
            asprpeja14[0] = axxxx;
            sprpeja[] asprpeja5 = asprpeja14;
            spr_u250E__u2102_/* $VF was: spr┎ℂ */(sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), asprpeja5, axx, sprlfja);
            axxxx = asprpeja5[0];
         }

         if (sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            spr_u00A9__u2109_/* $VF was: spr©℉ */(sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axx);
            new sprphja();
            sprphja sprphjaxxx = new sprphja();
            sprphja sprphjax;
            if (axx) {
               sprphjaxxx = new sprphja(
                  sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 0.9F, sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 0.9F
               );
               sprphjax = sprphjaxxx;
               sprlmbax = sprlmba;
            } else {
               sprphjaxxx = new sprphja(
                  sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 0.9F, sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 0.9F
               );
               sprphjax = sprphjaxxx;
               sprlmbax = sprlmba;
            }

            sprlfja sprlfja = sprlmbax.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u251A__u2103_/* $VF was: spr┚℃ */(sprphjax);
            if (sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u254B__u2026_/* $VF was: spr╋… */() == sprxjba.spr_u203C_
               && !sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2023_ = false;
            } else if (sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u254B__u2026_/* $VF was: spr╋… */() != sprxjba.spr_u203C_
               && sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2023_ = false;
            }

            sprpeja[] asprpeja15 = new sprpeja[1];
            boolean flag20 = true;
            asprpeja15[0] = axxxx;
            sprpeja[] asprpeja6 = asprpeja15;
            spr_u250E__u2102_/* $VF was: spr┎ℂ */(sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), asprpeja6, axx, sprlfja);
            axxxx = asprpeja6[0];
         }

         if (sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */() && sprumbaxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
            spr_u00A9__u2109_/* $VF was: spr©℉ */(sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), axxx);
            new sprphja();
            sprphja sprphjaxxxxxx = new sprphja();
            sprphja sprphjax;
            if (axx) {
               sprphjaxxxxxx = new sprphja(
                  sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 0.9F, sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 0.9F
               );
               sprphjax = sprphjaxxxxxx;
               sprlmbax = sprlmba;
            } else {
               sprphjaxxxxxx = new sprphja(
                  sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 0.9F, sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 0.9F
               );
               sprphjax = sprphjaxxxxxx;
               sprlmbax = sprlmba;
            }

            sprlfja sprlfja = sprlmbax.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u251A__u2103_/* $VF was: spr┚℃ */(sprphjax);
            if (axx == axxx) {
               sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2023_ = !sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2023_;
            } else {
               sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2023_ = !sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2023_;
            }

            sprpeja[] asprpeja16 = new sprpeja[1];
            boolean flag21 = true;
            asprpeja16[0] = axxxx;
            sprpeja[] asprpeja7 = asprpeja16;
            spr_u250E__u2102_/* $VF was: spr┎ℂ */(sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), asprpeja7, axxx, sprlfja);
            axxxx = asprpeja7[0];
         }

         if (sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */() && sprumbaxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
            spr_u00A9__u2109_/* $VF was: spr©℉ */(sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), axxx);
            new sprphja();
            sprphja sprphjaxxxxxxxxx = new sprphja();
            sprphja sprphjax;
            if (axx) {
               sprphjaxxxxxxxxx = new sprphja(
                  sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 0.9F, sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 0.9F
               );
               sprphjax = sprphjaxxxxxxxxx;
               sprlmbax = sprlmba;
            } else {
               sprphjaxxxxxxxxx = new sprphja(
                  sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 0.9F, sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 0.9F
               );
               sprphjax = sprphjaxxxxxxxxx;
               sprlmbax = sprlmba;
            }

            sprlfja sprlfja = sprlmbax.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u251A__u2103_/* $VF was: spr┚℃ */(sprphjax);
            if (axx == axxx) {
               sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2023_ = !sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2023_;
            } else {
               sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2023_ = !sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2023_;
            }

            sprpeja[] asprpeja17 = new sprpeja[1];
            boolean flag22 = true;
            asprpeja17[0] = axxxx;
            sprpeja[] asprpeja8 = asprpeja17;
            spr_u250E__u2102_/* $VF was: spr┎ℂ */(sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), asprpeja8, axxx, sprlfja);
            axxxx = asprpeja8[0];
         }

         label860: {
            sprgaba.spr_u2520__u2102_/* $VF was: spr┠ℂ */(sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */(), axxxx);
            if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()) {
               if (sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2534__u2026_/* $VF was: spr┴… */().spr_u3181_() < 0) {
                  sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */()
                     .spr_u2519__u00A7_/* $VF was: spr┙§ */(
                        sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                           + sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2534__u2026_/* $VF was: spr┴… */().spr_u3181_()
                     );
                  sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2122__u00A7_/* $VF was: spr™§ */(0);
               }

               if (sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < 0) {
                  sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */()
                     .spr_u2504__u00A7_/* $VF was: spr┄§ */(
                        sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                           + sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                     );
                  sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u253E__u2122_/* $VF was: spr┾™ */(0);
               }

               if (sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() + sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() > 4000) {
                  sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2504__u00A7_/* $VF was: spr┄§ */(4000 - sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
               }

               if (sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u3181_() > 4000) {
                  sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2519__u00A7_/* $VF was: spr┙§ */(4000 - sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u3181_());
               }

               axxxx.spr_u253E__u2122_/* $VF was: spr┾™ */(sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u25A0__u2109_/* $VF was: spr■℉ */());
               axxxx.spr_u2122__u00A7_/* $VF was: spr™§ */(sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2595__u3004_/* $VF was: spr▕〄 */());
               axxxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2109__u2109_/* $VF was: spr℉℉ */());
               axxxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u253D__u3004_/* $VF was: spr┽〄 */());
               if (axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */() > sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
                  axxxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
               }

               if (axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */() > sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
                  sprlmbax = sprlmba;
                  axxxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - axxxx.spr_u3181_());
                  break label860;
               }
            } else if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2518__u2026_/* $VF was: spr┘… */()) {
               if (sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u3181_() > 4000) {
                  sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2519__u00A7_/* $VF was: spr┙§ */(4000 - sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u3181_());
               }

               axxxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u253D__u3004_/* $VF was: spr┽〄 */());
               axxxx.spr_u2122__u00A7_/* $VF was: spr™§ */((sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) / 2);
            }

            sprlmbax = sprlmba;
         }

         sprpeja sprpejax;
         boolean flag9;
         boolean i1;
         label848: {
            sprlmbax.spr_u06E9__u3004_/* $VF was: spr۩〄 */(
               axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxx.spr_u3181_(), axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            );
            sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u00AE_ = new sprpeja(
               axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxx.spr_u3181_(), axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            );
            sprpejax = new sprpeja(axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxx.spr_u3181_(), axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
            flag9 = false;
            i1 = spr_u2501__u2109_/* $VF was: spr━℉ */(sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */());
            if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(axxxx) && sprlmba.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
               spr_u2120__u2103_/* $VF was: spr℠℃ */(sprlmba);
               if (!axx && !axxx && !i1) {
                  sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2339_ = 0;
                  sprlmba.spr_u250C__u2026_/* $VF was: spr┌… */().spr_u250D__u2026_/* $VF was: spr┍… */(sprikba.spr_u201D_);
                  sprlmba.spr_u250C__u2026_/* $VF was: spr┌… */().spr_uFE34__u2026_/* $VF was: spr︴… */(sprikba.spr_u201D_);
                  sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2339_ = 0;
                  sprlmba.spr_u232B__u2018_/* $VF was: spr⌫‘ */().spr_u250D__u2026_/* $VF was: spr┍… */(sprikba.spr_u201D_);
                  sprlmba.spr_u232B__u2018_/* $VF was: spr⌫‘ */().spr_uFE34__u2026_/* $VF was: spr︴… */(sprikba.spr_u201D_);
                  flag9 = true;
               }

               sprlfja sprlfja = sprlwba.spr_u2153__u322B__u20E1_/* $VF was: spr⅓㈫⃡ */(a, sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */());
               sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2527__u3004_/* $VF was: spr┧〄 */(sprlfja);
               int axxxxx = sprlwba.spr_u2154__u2102_/* $VF was: spr⅔ℂ */(a, sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */(), axxxx);
               sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2542__u3004_/* $VF was: spr╂〄 */(axxxxx);
               int axxxxxx = sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + axxxxx;
               if (sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()) {
                  axxxx.spr_u253E__u2122_/* $VF was: spr┾™ */(axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                  axxxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                  axxxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - axxxxxx);
                  if (i1) {
                     sprlmbax = sprlmba;
                     sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u253E__u2122_/* $VF was: spr┾™ */(axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
                     sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2122__u00A7_/* $VF was: spr™§ */(axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */());
                     sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2504__u00A7_/* $VF was: spr┄§ */(axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     axxxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - spr_u2031_);
                     break label848;
                  }
               } else {
                  sprlmba.spr_u2042_ = sprlmba.spr_u2042_ - sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  sprlmba.spr_u00B6_ = sprlmba.spr_u00B6_ + sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  sprlmba.spr_u21A1_ += axxxxxx;
               }
            }

            sprlmbax = sprlmba;
         }

         sprumba sprumbaxxx;
         if (sprlmbax.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2447_ || sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2046_) {
            sprumbaxxx = sprumbax;
            sprtgba.spr_u253C__u2102_/* $VF was: spr┼ℂ */(sprumbax.spr_u222C__u2109_/* $VF was: spr∬℉ */(), sprqrbax);
         } else if (sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2504_) {
            sprumbaxxx = sprumbax;
            sprgtba.spr_u2553__u322B__u20E1_/* $VF was: spr╓㈫⃡ */(sprumbax.spr_u222C__u2109_/* $VF was: spr∬℉ */());
         } else if (sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u251D_) {
            sprumbaxxx = sprumbax;
            sprpdba.spr_u2553__u322B__u20E1_/* $VF was: spr╓㈫⃡ */(sprumbax.spr_u222C__u2109_/* $VF was: spr∬℉ */());
         } else if (sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2510_) {
            sprumbaxxx = sprumbax;
            sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u251B__u00A9_/* $VF was: spr┛© */(false);
            sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u251B__u00A9_/* $VF was: spr┛© */(false);
         } else {
            if (sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u233B_) {
               sprtoba.spr_u25CD__u2103_/* $VF was: spr◍℃ */(sprumbax.spr_u222C__u2109_/* $VF was: spr∬℉ */());
            }

            sprumbaxxx = sprumbax;
         }

         int j1 = spr_u251A__u2102_/* $VF was: spr┚ℂ */(sprumbaxxx.spr_u222C__u2109_/* $VF was: spr∬℉ */());
         int k1 = spr_u251A__u2102_/* $VF was: spr┚ℂ */(sprumbaxx.spr_u222C__u2109_/* $VF was: spr∬℉ */());
         double d9 = 0.0;
         double axxxxx = 0.0;
         double d21;
         if (spr_u253D__u2102_/* $VF was: spr┽ℂ */(sprlmba, sprumbax.spr_u222C__u2109_/* $VF was: spr∬℉ */(), sprumbaxx.spr_u222C__u2109_/* $VF was: spr∬℉ */())) {
            sprdmba sprdmba = spr_u2022__u2109_/* $VF was: spr•℉ */(sprlmba);
            double[] adouble14 = new double[1];
            boolean flag32 = true;
            adouble14[0] = d9;
            double[] adouble = adouble14;
            adouble14 = new double[1];
            flag32 = true;
            adouble14[0] = axxxxx;
            double[] axxxxxx = adouble14;
            spr_u215A__u2102_/* $VF was: spr⅚ℂ */(sprumbax.spr_u222C__u2109_/* $VF was: spr∬℉ */(), sprumbaxx.spr_u222C__u2109_/* $VF was: spr∬℉ */(), adouble, axxxxxx, sprdmba);
            d9 = adouble[0];
            axxxxx = adouble14[0];
            sprlmba.spr_u2022_ = d9;
            sprlmba.spr_u21A0_ = axxxxx;
            sprlmba.spr_u21AE_ = true;
            sprlmba.spr_u233B_ = sprdmba;
            d21 = axxxxx;
         } else {
            double[] adouble8 = new double[1];
            boolean flag23 = true;
            adouble8[0] = d9;
            double[] adouble4 = adouble8;
            double[] adouble9 = new double[1];
            flag23 = true;
            adouble9[0] = axxxxx;
            double[] adouble5 = adouble9;
            spr_u257B__u2102_/* $VF was: spr╻ℂ */(sprumbax.spr_u222C__u2109_/* $VF was: spr∬℉ */(), adouble4, adouble5, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */());
            d9 = adouble4[0];
            d21 = axxxxx = adouble9[0];
         }

         double d10 = d21;
         double d11 = d9;
         boolean axxxxxx = sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2592__u2026_/* $VF was: spr▒… */();
         boolean axxxxxxx = sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2326__u2026_/* $VF was: spr⌦… */();
         boolean axxxxxxxx = sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u244A__u2026_/* $VF was: spr⑊… */();
         boolean axxxxxxxxx = sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2510__u2026_/* $VF was: spr┐… */();
         if (sprlmba.spr_u21AE_) {
            sprqrba sprqrbaxx;
            if (sprlmba.spr_u233B_ == sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */()) {
               sprqrbaxx = sprqrba;
               spr_u2242__u2103_/* $VF was: spr≂℃ */(
                  a,
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(),
                  axxxxx,
                  d9,
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00AC_,
                  sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */(),
                  axxxx,
                  axx,
                  sprumbax.spr_u2519__u2109_/* $VF was: spr┙℉ */(0)
               );
            } else {
               spr_u2242__u2103_/* $VF was: spr≂℃ */(
                  a,
                  sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(),
                  axxxxx,
                  d9,
                  sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u00AC_,
                  sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */(),
                  axxxx,
                  axxx,
                  sprumbaxx.spr_u2519__u2109_/* $VF was: spr┙℉ */(0)
               );
               sprqrbaxx = sprqrba;
            }

            if (sprqrbaxx.spr_u2550__u2103_/* $VF was: spr═℃ */() && sprqrbax.spr_u2550__u2103_/* $VF was: spr═℃ */()) {
               double d1 = 0.0;
               double d2 = 0.0;
               double[] adouble10 = new double[1];
               boolean flag24 = true;
               adouble10[0] = d1;
               double[] adouble2 = adouble10;
               double[] adouble11 = new double[1];
               flag24 = true;
               adouble11[0] = d2;
               double[] axxxxxxxxxx = adouble11;
               spr_u257B__u2102_/* $VF was: spr╻ℂ */(sprumbax.spr_u222C__u2109_/* $VF was: spr∬℉ */(), adouble2, axxxxxxxxxx, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */());
               d1 = adouble2[0];
               d2 = axxxxxxxxxx[0];
               spr_u2242__u2103_/* $VF was: spr≂℃ */(
                  a,
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(),
                  d2,
                  d1,
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00AC_,
                  sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */(),
                  axxxx,
                  axx,
                  sprumbax.spr_u2519__u2109_/* $VF was: spr┙℉ */(0)
               );
               adouble2[0] = d1;
               axxxxxxxxxx[0] = d2;
               spr_u257B__u2102_/* $VF was: spr╻ℂ */(sprumbaxx.spr_u222C__u2109_/* $VF was: spr∬℉ */(), adouble2, axxxxxxxxxx, sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */());
               d1 = adouble2[0];
               d2 = axxxxxxxxxx[0];
               spr_u2242__u2103_/* $VF was: spr≂℃ */(
                  a,
                  sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(),
                  d2,
                  d1,
                  sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u00AC_,
                  sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */(),
                  axxxx,
                  axxx,
                  sprumbaxx.spr_u2519__u2109_/* $VF was: spr┙℉ */(0)
               );
               spr_u2543__u2109_/* $VF was: spr╃℉ */(sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */());
               spr_u2543__u2109_/* $VF was: spr╃℉ */(sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */());
            }

            sprlmbax = sprlmba;
            spr_u2121__u2103_/* $VF was: spr℡℃ */(spr_u2520__u2109_/* $VF was: spr┠℉ */(sprlmba), sprlmba.spr_u233B_);
         } else {
            spr_u2242__u2103_/* $VF was: spr≂℃ */(
               a,
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(),
               axxxxx,
               d9,
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00AC_,
               sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */(),
               axxxx,
               axx,
               sprumbax.spr_u2519__u2109_/* $VF was: spr┙℉ */(0)
            );
            sprlmbax = sprlmba;
         }

         boolean l1 = sprlmbax.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2592__u2026_/* $VF was: spr▒… */();
         boolean axxxxxxxxxx = sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2326__u2026_/* $VF was: spr⌦… */();
         boolean flag10 = sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u244A__u2026_/* $VF was: spr⑊… */();
         boolean axxxxxxxxxxx = sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2510__u2026_/* $VF was: spr┐… */();
         if (sprlmba.spr_u21AE_ && !spr_u2518__u2109_/* $VF was: spr┘℉ */(sprlmba)) {
            
            spr_u2157__u2103_/* $VF was: spr⅗℃ */(
               a, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u00AC_, axxxx, sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */(), ax, axx
            );
         } else {
            if (!spr_u2518__u2109_/* $VF was: spr┘℉ */(sprlmba)) {
               spr_u2157__u2103_/* $VF was: spr⅗℃ */(
                  a, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u00AC_, axxxx, sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */(), sprumbax, axx
               );
            }

            
         }

         if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(axxxx)
            && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2020_
            && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222B_) {
            int k10 = 1;
            spr_u21C6__u2102_/* $VF was: spr⇆ℂ */(sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), sprumbax, sprlmba);
            int i2 = 1;

            while (true) {
               if (k10 >= sprumbax.spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
                  break;
               }

               if (sprqrba.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(0) != null) {
                  break;
               }

               sprqrba = sprumbax.spr_u2519__u2109_/* $VF was: spr┙℉ */(i2++);
               k10 = i2;
            }

            sprlfja sprlfja = sprquba.spr_u25A9__u2103_/* $VF was: spr▩℃ */(a, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), sprqrba, axx);
            spr_u2542__u2109_/* $VF was: spr╂℉ */(sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axx);
            new sprphja();
            sprphja sprphjaxxxxxxxxxxxx = new sprphja();
            sprphja sprphjax;
            if (!axx) {
               sprphjaxxxxxxxxxxxx = new sprphja(sprpejax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpejax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
               sprphjax = sprphjaxxxxxxxxxxxx;
               sprlmbax = sprlmba;
            } else {
               sprphjaxxxxxxxxxxxx = new sprphja(sprpejax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpejax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
               sprphjax = sprphjaxxxxxxxxxxxx;
               sprlmbax = sprlmba;
            }

            sprlfja sprlfjax = sprlmbax.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2449__u3004_/* $VF was: spr⑉〄 */().spr_u232C__u3004_/* $VF was: spr⌬〄 */(sprphjax);
            sprpeja[] asprpeja18 = new sprpeja[1];
            boolean flag25 = true;
            asprpeja18[0] = axxxx;
            sprpeja[] axxxxxxxxxxxx = asprpeja18;
            spr_u2582__u2103_/* $VF was: spr▂℃ */(sprlmba, a, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), sprlfja, sprlfjax, axxxxxxxxxxxx, axx);
            axxxx = asprpeja18[0];
         }

         if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(axxxx)
            && !flag9
            && sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
            && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2020_
            && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222B_) {
            spr_u21C6__u2102_/* $VF was: spr⇆ℂ */(sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), sprumbax, sprlmba);
            sprlfja sprlfjaxxxxx = sprquba.spr_u2529__u2109_/* $VF was: spr┩℉ */(a, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxxx, j1, axx, sprqrba);
            float f7 = sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u252F__u2013_/* $VF was: spr┯– */();
            int k4 = (int)(
               sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250E__u2103_/* $VF was: spr┎℃ */()
                     + sprquba.spr_u2506__u2103_/* $VF was: spr┆℃ */(f7)
                     + sprquba.spr_u00AE__u2109_/* $VF was: spr®℉ */(f7)
                  + 0.5
            );
            if (sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2020__u2109_/* $VF was: spr†℉ */() != null) {
               k4 += k4 * sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2020__u2109_/* $VF was: spr†℉ */().length;
            }

            if (sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2013_ || sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u21A1_) {
               spr_u2542__u2109_/* $VF was: spr╂℉ */(sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axx);
               new sprphja();
               sprphja sprphjaxxxxxxxxxxxxxxx = new sprphja();
               sprphja sprphjax;
               if (axx) {
                  sprphjaxxxxxxxxxxxxxxx = new sprphja(
                     sprpejax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpejax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                  );
                  sprphjax = sprphjaxxxxxxxxxxxxxxx;
                  sprlmbax = sprlmba;
               } else {
                  sprphjaxxxxxxxxxxxxxxx = new sprphja(
                     sprpejax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpejax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                  );
                  sprphjax = sprphjaxxxxxxxxxxxxxxx;
                  sprlmbax = sprlmba;
               }

               sprlfja sprlfjax = sprlmbax.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2449__u3004_/* $VF was: spr⑉〄 */().spr_u232C__u3004_/* $VF was: spr⌬〄 */(sprphjax);
               k4 += sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
            }

            sprpeja[] asprpeja19 = new sprpeja[1];
            boolean flag26 = true;
            asprpeja19[0] = axxxx;
            sprpeja[] asprpeja10 = asprpeja19;
            spr_u2511__u2103_/* $VF was: spr┑℃ */(sprlmba, a, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), sprlfjaxxxxx, k4, asprpeja10, axx, i1);
            axxxx = asprpeja19[0];
            if (sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()
               && sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
               && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2020_
               && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222B_) {
               float f14 = spr_uFEFF__u2014__u2109_/* $VF was: spr﻿—℉ */(a, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axx, sprqrba, axxxx);
               int k = 0;
               boolean flag11;
               if (axx) {
                  k = axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  flag11 = axxxxxx;
               } else {
                  k = axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                  flag11 = axxxxxx;
               }

               if (flag11 && sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00AC_.size() > 3 && f14 > k && k != 0) {
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00AC_.clear();
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2026_/* $VF was: spr•… */(axxxxxx);
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u201D__u2018_/* $VF was: spr”‘ */(axxxxxxx);
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u322D__u20DF__u2026_/* $VF was: spr㈭⃟… */(axxxxxxxx);
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2529__u2026_/* $VF was: spr┩… */(axxxxxxxxx);
                  spr_u2242__u2103_/* $VF was: spr≂℃ */(
                     a,
                     sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(),
                     axxxxx,
                     d9,
                     sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00AC_,
                     sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */(),
                     axxxx,
                     axx,
                     sprumbax.spr_u2519__u2109_/* $VF was: spr┙℉ */(0)
                  );
               }
            }
         }

         if (sprumbaxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
            double d12 = 0.0;
            double d14 = 0.0;
            if (sprlmba.spr_u21AE_) {
               sprlmbax = sprlmba;
               d12 = sprlmba.spr_u2022_;
               d14 = sprlmba.spr_u21A0_;
            } else {
               double[] adouble12 = new double[1];
               boolean flag27 = true;
               adouble12[0] = d12;
               double[] adouble6 = adouble12;
               double[] adouble13 = new double[1];
               flag27 = true;
               adouble13[0] = d14;
               double[] adouble7 = adouble13;
               spr_u257B__u2102_/* $VF was: spr╻ℂ */(sprumbaxx.spr_u222C__u2109_/* $VF was: spr∬℉ */(), adouble6, adouble7, sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */());
               d12 = adouble6[0];
               d14 = adouble7[0];
               sprlmbax = sprlmba;
               spr_u2242__u2103_/* $VF was: spr≂℃ */(
                  a,
                  sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(),
                  d14,
                  d12,
                  sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u00AC_,
                  sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */(),
                  axxxx,
                  axxx,
                  sprumbaxx.spr_u2519__u2109_/* $VF was: spr┙℉ */(0)
               );
            }

            spr_u2155__u322B__u20E1_/* $VF was: spr⅕㈫⃡ */(sprlmbax.spr_u222C__u3004_/* $VF was: spr∬〄 */(), sprumbaxx);
            spr_u2157__u2103_/* $VF was: spr⅗℃ */(
               a, sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u00AC_, axxxx, sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */(), sprumbaxx, axxx
            );
            spr_u2155__u322B__u20E1_/* $VF was: spr⅕㈫⃡ */(sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), sprumbaxx);
            if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(axxxx)
               && sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
               && sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2020_
               && sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222B_) {
               spr_u21C6__u2102_/* $VF was: spr⇆ℂ */(sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), sprumbaxx, sprlmba);
               sprlfja sprlfjax = sprquba.spr_u25A9__u2103_/* $VF was: spr▩℃ */(a, sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), sprqrbax, axxx);
               spr_u2542__u2109_/* $VF was: spr╂℉ */(sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), axxx);
               new sprphja();
               sprphja sprphjaxx = new sprphja();
               sprphja sprphjax;
               if (!axxx) {
                  sprphjaxx = new sprphja(sprpejax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpejax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                  sprphjax = sprphjaxx;
                  sprlmbax = sprlmba;
               } else {
                  sprphjaxx = new sprphja(sprpejax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpejax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                  sprphjax = sprphjaxx;
                  sprlmbax = sprlmba;
               }

               sprlfja sprlfjaxDisplayUnit = sprlmbax.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2449__u3004_/* $VF was: spr⑉〄 */().spr_u232C__u3004_/* $VF was: spr⌬〄 */(sprphjax);
               if (axx == axxx) {
                  if (sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2339_ != 3 && sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2339_ == sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2339_) {
                     sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2339_ = 0;
                  }
               } else if (sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2339_ != 3 && sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2339_ == sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2339_
                  )
                {
                  sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2339_ = 0;
               }

               sprpeja[] asprpeja20 = new sprpeja[1];
               boolean flag28 = true;
               asprpeja20[0] = axxxx;
               sprpeja[] axxxxxxxxxxxx = asprpeja20;
               spr_u2582__u2103_/* $VF was: spr▂℃ */(sprlmba, a, sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), sprlfjax, sprlfjaxDisplayUnit, axxxxxxxxxxxx, axxx);
               axxxx = asprpeja20[0];
            }

            if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(axxxx)
               && !flag9
               && sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
               && sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2020_
               && sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222B_) {
               spr_u21C6__u2102_/* $VF was: spr⇆ℂ */(sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), sprumbaxx, sprlmba);
               sprlfja sprlfjaxx = sprquba.spr_u2529__u2109_/* $VF was: spr┩℉ */(a, sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), axxxx, k1, axxx, sprqrbax);
               float f16 = sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u252F__u2013_/* $VF was: spr┯– */();
               int k9 = (int)(
                  sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250E__u2103_/* $VF was: spr┎℃ */()
                        + sprquba.spr_u2506__u2103_/* $VF was: spr┆℃ */(f16)
                        + sprquba.spr_u00AE__u2109_/* $VF was: spr®℉ */(f16)
                     + 0.5
               );
               if (sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2013_ || sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u21A1_) {
                  spr_u2542__u2109_/* $VF was: spr╂℉ */(sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxx);
                  new sprphja();
                  sprphja sprphjaxxxxx = new sprphja();
                  sprphja sprphjax;
                  if (axxx) {
                     sprphjaxxxxx = new sprphja(sprpejax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpejax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                     sprphjax = sprphjaxxxxx;
                     sprlmbax = sprlmba;
                  } else {
                     sprphjaxxxxx = new sprphja(sprpejax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpejax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                     sprphjax = sprphjaxxxxx;
                     sprlmbax = sprlmba;
                  }

                  sprlfja sprlfjax = sprlmbax.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2449__u3004_/* $VF was: spr⑉〄 */().spr_u232C__u3004_/* $VF was: spr⌬〄 */(sprphjax);
                  k9 += sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               }

               if (axx == axxx) {
                  if (sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2339_ != 3 && sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2339_ == sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2339_) {
                     sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2339_ = 0;
                  }
               } else if (sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2339_ != 3 && sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2339_ == sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2339_
                  )
                {
                  sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2339_ = 0;
               }

               sprpeja[] asprpeja21 = new sprpeja[1];
               boolean flag29 = true;
               asprpeja21[0] = axxxx;
               sprpeja[] asprpeja11 = asprpeja21;
               spr_u2511__u2103_/* $VF was: spr┑℃ */(sprlmba, a, sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), sprlfjaxx, k9, asprpeja11, axxx, i1);
               axxxx = asprpeja21[0];
            }
         }

         label792: {
            if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(axxxx)
               && sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
               && sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2512__u2026_/* $VF was: spr┒… */() != sprhhba.spr_u2020_
               && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2020_
               && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222B_) {
               sprquba.spr_u21A0__u2109_/* $VF was: spr↠℉ */(a, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), sprqrba, axx);
               float f1 = sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2122_;
               float f8 = sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00B6_;
               if (!axx) {
                  if (sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()) {
                     if (axxxx.spr_u3181_() - sprpejax.spr_u3181_() < f8) {
                        int l4 = (int)(f8 - (axxxx.spr_u3181_() - sprpejax.spr_u3181_()));
                        axxxx.spr_u2122__u00A7_/* $VF was: spr™§ */(axxxx.spr_u3181_() + l4);
                        axxxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - l4);
                     }

                     if (sprpejax.spr_u2518__u250A_/* $VF was: spr┘┊ */() - axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */() < f1) {
                        int i5 = (int)(f1 - (sprpejax.spr_u2518__u250A_/* $VF was: spr┘┊ */() - axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */()));
                        axxxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - i5);
                        break label792;
                     }
                  } else {
                     if (axxxx.spr_u3181_() - sprlmba.spr_u244A_ < f8) {
                        int j5 = (int)(f8 - (axxxx.spr_u3181_() - sprlmba.spr_u244A_));
                        sprlmba.spr_u244A_ -= j5;
                        sprlmba.spr_u21A1_ += j5;
                     }

                     if (sprlmba.spr_u244A_ + sprlmba.spr_u21A1_ - axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */() < f1) {
                        int k5 = (int)(f1 - (sprlmba.spr_u244A_ + sprlmba.spr_u21A1_ - axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */()));
                        sprlmba.spr_u21A1_ += k5;
                        break label792;
                     }
                  }
               } else if (sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()) {
                  if (axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprpejax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < f1) {
                     int l5 = (int)(f1 - (axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprpejax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()));
                     axxxx.spr_u253E__u2122_/* $VF was: spr┾™ */(axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + l5);
                     axxxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - l5);
                  }

                  if (sprpejax.spr_u2109__u2513_/* $VF was: spr℉┓ */() - axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */() < f8) {
                     int i6 = (int)(f8 - (sprpejax.spr_u2109__u2513_/* $VF was: spr℉┓ */() - axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */()));
                     axxxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - i6);
                     break label792;
                  }
               } else {
                  if (axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprlmba.spr_u2042_ < f1) {
                     int j6 = (int)(f1 - (axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprlmba.spr_u2042_));
                     sprlmba.spr_u2042_ -= j6;
                     sprlmba.spr_u00B6_ += j6;
                  }

                  if (sprlmba.spr_u2042_ + sprlmba.spr_u00B6_ - axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */() < f8) {
                     int k6 = (int)(f8 - (sprlmba.spr_u2042_ + sprlmba.spr_u00B6_ - axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */()));
                     sprlmba.spr_u00B6_ += k6;
                  }
               }
            }

         }

         label775: {
            if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(axxxx)
               && sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
               && sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2512__u2026_/* $VF was: spr┒… */() != sprhhba.spr_u2020_
               && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2020_
               && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222B_
               && (sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2122_ > 0.0F || sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u00B6_ > 0.0F)) {
               float f2 = sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2122_;
               float f9 = sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u00B6_;
               if (axx) {
                  if (sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()) {
                     if (axxxx.spr_u3181_() - sprpejax.spr_u3181_() < f9) {
                        int l6 = (int)(f9 - (axxxx.spr_u3181_() - sprpejax.spr_u3181_()));
                        axxxx.spr_u2122__u00A7_/* $VF was: spr™§ */(axxxx.spr_u3181_() + l6);
                        axxxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - l6);
                     }

                     if (sprpejax.spr_u2518__u250A_/* $VF was: spr┘┊ */() - axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */() < f2) {
                        int i7 = (int)(f2 - (sprpejax.spr_u2518__u250A_/* $VF was: spr┘┊ */() - axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */()));
                        axxxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - i7);
                        break label775;
                     }
                  } else {
                     if (axxxx.spr_u3181_() - sprlmba.spr_u244A_ < f9) {
                        int j7 = (int)(f9 - (axxxx.spr_u3181_() - sprlmba.spr_u244A_));
                        sprlmba.spr_u244A_ -= j7;
                        sprlmba.spr_u21A1_ += j7;
                     }

                     if (sprlmba.spr_u244A_ + sprlmba.spr_u21A1_ - axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */() < f2) {
                        int k7 = (int)(f2 - (sprlmba.spr_u244A_ + sprlmba.spr_u21A1_ - axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */()));
                        sprlmba.spr_u21A1_ += k7;
                        break label775;
                     }
                  }
               } else if (sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()) {
                  if (axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprpejax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < f2) {
                     int l7 = (int)(f2 - (axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprpejax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()));
                     axxxx.spr_u253E__u2122_/* $VF was: spr┾™ */(axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + l7);
                     axxxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - l7);
                  }

                  if (sprpejax.spr_u2109__u2513_/* $VF was: spr℉┓ */() - axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */() < f9) {
                     int i8 = (int)(f9 - (sprpejax.spr_u2109__u2513_/* $VF was: spr℉┓ */() - axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */()));
                     axxxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - i8);
                     break label775;
                  }
               } else {
                  if (axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprlmba.spr_u2042_ < f2) {
                     int j8 = (int)(f2 - (axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprlmba.spr_u2042_));
                     sprlmba.spr_u2042_ -= j8;
                     sprlmba.spr_u00B6_ += j8;
                  }

                  if (sprlmba.spr_u2042_ + sprlmba.spr_u00B6_ - axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */() < f9) {
                     int k8 = (int)(f9 - (sprlmba.spr_u2042_ + sprlmba.spr_u00B6_ - axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */()));
                     sprlmba.spr_u00B6_ += k8;
                  }
               }
            }

         }

         if (sprumbaxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
            if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(axxxx)
               && sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()
               && sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
               && sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2512__u2026_/* $VF was: spr┒… */() != sprhhba.spr_u2020_
               && sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2020_
               && sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222B_) {
               if (!axxx) {
                  float f3 = sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2504_ / 2.0F;
                  if (axxxx.spr_u3181_() - sprpejax.spr_u3181_() < f3) {
                     int j2 = (int)(f3 - (axxxx.spr_u3181_() - sprpejax.spr_u3181_()));
                     axxxx.spr_u2122__u00A7_/* $VF was: spr™§ */(axxxx.spr_u3181_() + j2);
                     axxxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - j2);
                  }

                  if (sprpejax.spr_u2518__u250A_/* $VF was: spr┘┊ */() - axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */() < f3) {
                     int k2 = (int)(f3 - (sprpejax.spr_u2518__u250A_/* $VF was: spr┘┊ */() - axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */()));
                     axxxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - k2);
                  }
               } else {
                  float f4 = sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u224C_ / 2.0F;
                  if (axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprpejax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < f4) {
                     int l2 = (int)(f4 - (axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprpejax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()));
                     axxxx.spr_u253E__u2122_/* $VF was: spr┾™ */(axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + l2);
                     axxxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - l2);
                  }

                  if (sprpejax.spr_u2109__u2513_/* $VF was: spr℉┓ */() - axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */() < f4) {
                     int i3 = (int)(f4 - (sprpejax.spr_u2109__u2513_/* $VF was: spr℉┓ */() - axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */()));
                     axxxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - i3);
                  }
               }
            }

            if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(axxxx)
               && sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()
               && sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
               && sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2512__u2026_/* $VF was: spr┒… */() != sprhhba.spr_u2020_
               && sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2020_
               && sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222B_
               && (sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2122_ > 0.0F || sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u00B6_ > 0.0F)) {
               if (axxx) {
                  float f5 = sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2504_ / 2.0F;
                  if (axxxx.spr_u3181_() - sprpejax.spr_u3181_() < f5) {
                     int j3 = (int)(f5 - (axxxx.spr_u3181_() - sprpejax.spr_u3181_()));
                     axxxx.spr_u2122__u00A7_/* $VF was: spr™§ */(axxxx.spr_u3181_() + j3);
                     axxxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - j3);
                  }

                  if (sprpejax.spr_u2518__u250A_/* $VF was: spr┘┊ */() - axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */() < f5) {
                     int k3 = (int)(f5 - (sprpejax.spr_u2518__u250A_/* $VF was: spr┘┊ */() - axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */()));
                     axxxx.spr_u2519__u00A7_/* $VF was: spr┙§ */(axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - k3);
                  }
               } else {
                  float f6 = sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u224C_ / 2.0F;
                  if (axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprpejax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < f6) {
                     int l3 = (int)(f6 - (axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprpejax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()));
                     axxxx.spr_u253E__u2122_/* $VF was: spr┾™ */(axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + l3);
                     axxxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - l3);
                  }

                  if (sprpejax.spr_u2109__u2513_/* $VF was: spr℉┓ */() - axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */() < f6) {
                     int i4 = (int)(f6 - (sprpejax.spr_u2109__u2513_/* $VF was: spr℉┓ */() - axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */()));
                     axxxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - i4);
                  }
               }
            }
         }

         if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(axxxx)) {
            sprpeja[] asprpeja22 = new sprpeja[1];
            boolean flag30 = true;
            asprpeja22[0] = axxxx;
            sprpeja[] asprpeja9 = asprpeja22;
            spr_u2247__u2109_/* $VF was: spr≇℉ */(sprlmba, asprpeja9);
            axxxx = asprpeja22[0];
            sprlmba.spr_u2591__u3004_/* $VF was: spr░〄 */(
               new sprgeja(axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxx.spr_u3181_(), axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
            );
            asprpeja9[0] = axxxx;
            spr_u257A__u2109_/* $VF was: spr╺℉ */(a, sprlmba, sprqrba, sprqrbax, asprpeja9);
            axxxx = asprpeja9[0];
            int j4 = 0;
            int l8 = 0;
            int l10;
            if (axx) {
               l8 = (int)sprlmba.spr_u2582__u2109_/* $VF was: spr▂℉ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               j4 = axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               l10 = l8;
            } else {
               l8 = (int)sprlmba.spr_u2582__u2109_/* $VF was: spr▂℉ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               j4 = axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               l10 = l8;
            }

            if (l10 > j4) {
               float f13 = spr_uFEFF__u2014__u2109_/* $VF was: spr﻿—℉ */(a, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axx, sprqrba, axxxx);
               if (axxxxxx && sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00AC_.size() > 3 && f13 > j4 && j4 != 0) {
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00AC_.clear();
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2026_/* $VF was: spr•… */(axxxxxx);
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u201D__u2018_/* $VF was: spr”‘ */(axxxxxxx);
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u322D__u20DF__u2026_/* $VF was: spr㈭⃟… */(axxxxxxxx);
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2529__u2026_/* $VF was: spr┩… */(axxxxxxxxx);
                  spr_u2242__u2103_/* $VF was: spr≂℃ */(
                     a,
                     sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(),
                     axxxxx,
                     d9,
                     sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00AC_,
                     sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */(),
                     axxxx,
                     axx,
                     sprumbax.spr_u2519__u2109_/* $VF was: spr┙℉ */(0)
                  );
               }
            }
         } else {
            sprlmba.spr_u2591__u3004_/* $VF was: spr░〄 */(
               new sprgeja(axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxx.spr_u3181_(), axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
            );
         }

         if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()) {
            sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u00AE_ = new sprpeja(
               axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxx.spr_u3181_(), axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            );
         } else {
            sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u00AE_ = new sprpeja(
               axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - 2, axxxx.spr_u3181_() - 2, axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + 2, axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + 2
            );
         }

         sprpeja sprpejaxx = new sprpeja(sprlmba.spr_u2042_, sprlmba.spr_u244A_, sprlmba.spr_u00B6_, sprlmba.spr_u21A1_);
         if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(axxxx) && !sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()) {
            if (sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
               spr_u2541__u2109_/* $VF was: spr╁℉ */(sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), sprpejaxx, axx);
            }

            if (sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */() && sprumbaxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
               spr_u2541__u2109_/* $VF was: spr╁℉ */(sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), sprpejaxx, axxx);
            }

            if (sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
               spr_u2541__u2109_/* $VF was: spr╁℉ */(sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), sprpejaxx, axx);
            }

            if (sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */() && sprumbaxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
               spr_u2541__u2109_/* $VF was: spr╁℉ */(sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), sprpejaxx, axxx);
            }
         }

         if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(axxxx) && sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            spr_u3181__u2102_(sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axx);
         }

         if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(axxxx) && sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            spr_u3181__u2102_(sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axx);
         }

         if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(axxxx)
            && sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
            && sprumbaxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
            spr_u3181__u2102_(sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), axxx);
         }

         if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(axxxx)
            && sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
            && sprumbaxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
            spr_u3181__u2102_(sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), axxx);
         }

         if (sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()
            && sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
            && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2020_
            && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222B_) {
            float f10 = spr_uFEFF__u2014__u2109_/* $VF was: spr﻿—℉ */(a, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axx, sprqrba, axxxx);
            int i9 = 0;
            boolean flag12;
            if (axx) {
               i9 = axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               flag12 = axxxxxx;
            } else {
               i9 = axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               flag12 = axxxxxx;
            }

            if (flag12 && sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00AC_.size() > 3 && f10 > i9 && i9 != 0) {
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00AC_.clear();
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2026_/* $VF was: spr•… */(axxxxxx);
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u201D__u2018_/* $VF was: spr”‘ */(axxxxxxx);
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u322D__u20DF__u2026_/* $VF was: spr㈭⃟… */(axxxxxxxx);
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2529__u2026_/* $VF was: spr┩… */(axxxxxxxxx);
               spr_u2242__u2103_/* $VF was: spr≂℃ */(
                  a,
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(),
                  axxxxx,
                  d9,
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00AC_,
                  sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */(),
                  axxxx,
                  axx,
                  sprumbax.spr_u2519__u2109_/* $VF was: spr┙℉ */(0)
               );
            }
         }

         if (sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()
            && sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
            && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2013_) {
            float f11 = spr_uFEFF__u2014__u2109_/* $VF was: spr﻿—℉ */(a, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), true, sprqrba, axxxx);
            int j9 = 0;
            boolean i11;
            if (axx) {
               j9 = axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               i11 = l1;
            } else {
               j9 = axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               i11 = l1;
            }

            if (i11 && sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u00AC_.size() > 3 && f11 > j9 && j9 != 0) {
               sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u00AC_.clear();
               sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2022__u2026_/* $VF was: spr•… */((boolean)l1);
               sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u201D__u2018_/* $VF was: spr”‘ */(axxxxxxxxxx);
               sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u322D__u20DF__u2026_/* $VF was: spr㈭⃟… */(flag10);
               sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2529__u2026_/* $VF was: spr┩… */(axxxxxxxxxxx);
               spr_u2157__u2103_/* $VF was: spr⅗℃ */(
                  a, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u00AC_, axxxx, sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */(), sprumbax, axx
               );
            }
         }

         if (axx && axxxxxx) {
            spr_u2504__u2109_/* $VF was: spr┄℉ */(
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(),
               d10,
               d11,
               sprlmba.spr_u2583_/* $VF was: spr▃ */(),
               axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
               axx,
               ax.spr_u2519__u2109_/* $VF was: spr┙℉ */(0),
               axxxxxxxx,
               axxxxxxxxx,
               axxxxxx
            );
         }

         if (spr_u2547__u2103_/* $VF was: spr╇℃ */(sprlmba.spr_u2583_/* $VF was: spr▃ */())) {
            sprouba.spr_u2021__u2109_/* $VF was: spr‡℉ */(
               a, ax, axxxx, ax.spr_u251A__u2109_/* $VF was: spr┚℉ */(), (boolean)l1, axxxxxxxxxx, flag10, axxxxxxxxxxx, axxxxxx, axxxxxxx, axxxxxxxx, axxxxxxxxx
            );
            double d13 = sprlmba.spr_u2020__u2026_/* $VF was: spr†… */().spr_u2510__u00A9_/* $VF was: spr┐© */();
            double d16 = sprlmba.spr_u2020__u2026_/* $VF was: spr†… */().spr_u2551__u00A9_/* $VF was: spr║© */();
            double d17 = sprlmba.spr_u2020__u2026_/* $VF was: spr†… */().spr_u2154__u2026_/* $VF was: spr⅔… */();
            int l9 = (int)sprouba.spr_u252B__u2103_/* $VF was: spr┫℃ */(axxxx);
            double d19 = Double.NaN;
            Iterator iterator1 = sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().iterator();

            while (iterator1.hasNext()) {
               sprqrba axxxxxxxxxxxx;
               sprqrba sprqrbaxx = axxxxxxxxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iterator1.next(), sprqrba.class);
               double d3 = sprqrbaxx.spr_u2590__u00A7_/* $VF was: spr▐§ */() / 100.0F;
               double axxxxxxxxxxxxx = 0.0;

               Iterator iterator3;
               for (Iterator iterator4 = iterator3 = sprqrbaxx.spr_u2550__u2109_/* $VF was: spr═℉ */().iterator(); iterator4.hasNext(); iterator4 = iterator3) {
                  double axxxxxxxxxxxxxx;
                  axxxxxxxxxxxxx = (axxxxxxxxxxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iterator3.next(), sprloba.class).spr_u2516__u2026_/* $VF was: spr┖… */())
                        > axxxxxxxxxxxxx
                     ? axxxxxxxxxxxxxx
                     : axxxxxxxxxxxxx;
               }

               iterator3 = axxxxxxxxxxxx.spr_u2550__u2109_/* $VF was: spr═℉ */().iterator();

               while (iterator3.hasNext()) {
                  sprloba axxxxxxxxxxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iterator3.next(), sprloba.class);
                  double d20 = axxxxxxxxxxxxxx.spr_u2516__u2026_/* $VF was: spr┖… */();
                  double d6 = axxxxxxxxxxxxxx.spr_u215F__u2026_/* $VF was: spr⅟… */();
                  double axxxxxxxxxxxxxxx = 0.0;
                  double d22;
                  if (axxxxxxxxxxxx.spr_u233E__u00B6_/* $VF was: spr⌾¶ */() == sprugba.spr_u2026_) {
                     axxxxxxxxxxxxxxx = l9 * Math.sqrt(d20 / axxxxxxxxxxxxx) * d3;
                     d22 = d6;
                  } else {
                     axxxxxxxxxxxxxxx = l9 * d20 / axxxxxxxxxxxxx * d3;
                     d22 = d6;
                  }

                  double d8 = d22
                     + axxxxxxxxxxxxxxx / (axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / (sprlmba.spr_u2020__u2026_/* $VF was: spr†… */().spr_u2510__u00A9_/* $VF was: spr┐© */() - d16));
                  if (Double.isNaN(d19)) {
                     d19 = d8;
                  } else {
                     d19 = d8 > d19 ? d8 : d19;
                  }
               }
            }

            if (d19 > d13) {
               int i10 = (int)Math.ceil((d19 - d13) / d17);
               Iterator iterator2 = sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().iterator();

               while (iterator2.hasNext()) {
                  sprqrba sprqrbaxx;
                  if (!(sprqrbaxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iterator2.next(), sprqrba.class))
                        .spr_u252C__u2103_/* $VF was: spr┬℃ */()
                        .spr_u250C__u2026_/* $VF was: spr┌… */()
                        .spr_u2557__u00AC_/* $VF was: spr╗¬ */()
                     && !sprqrbaxx.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
                     sprqrbaxx.spr_u2506__u00B6_/* $VF was: spr┆¶ */((int)(sprqrbaxx.spr_u2590__u00A7_/* $VF was: spr▐§ */() * (1.0 / (d13 + i10 * d17))));
                  } else {
                     sprqrbaxx.spr_u2506__u00B6_/* $VF was: spr┆¶ */((int)(sprqrbaxx.spr_u2590__u00A7_/* $VF was: spr▐§ */() * (d13 / (d13 + i10 * d17))));
                  }
               }

               sprlmba.spr_u2020__u2026_/* $VF was: spr†… */().spr_u2524__u2026_/* $VF was: spr┤… */(d13 + i10 * d17);
            }
         }

         sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u258A__u3004_/* $VF was: spr▊〄 */();
         axxxx = sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_uFE3C_;
         float f12 = spr_u2503__u2103_/* $VF was: spr┃℃ */(sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axx);
         double d15 = sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u246B__u2026_/* $VF was: spr⑫… */();
         float f15 = spr_u2503__u2103_/* $VF was: spr┃℃ */(
            sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axxx
         );
         double d18 = sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u246B__u2026_/* $VF was: spr⑫… */();
         float f17 = spr_u2503__u2103_/* $VF was: spr┃℃ */(sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axxxx.spr_u3181_(), axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), axx);
         float f18 = spr_u2503__u2103_/* $VF was: spr┃℃ */(sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), axxxx.spr_u3181_(), axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), axxx);
         float axxxxxxxxxxxx = spr_u201C__u2102_/* $VF was: spr“ℂ */(sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxxx.spr_u3181_(), axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), axx, sprumbax);
         float f19 = spr_u201C__u2102_/* $VF was: spr“ℂ */(sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), axxxx.spr_u3181_(), axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), axxx, sprumbaxx);
         float f20 = 0.0F;
         float f21 = 0.0F;
         sprqrba sprqrbaxx;
         if (sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u21A1_ && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2013_) {
            f20 = spr_u201C__u2102_/* $VF was: spr“ℂ */(
               sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axx, sprumbax
            );
            sprqrbaxx = sprqrbax;
         } else {
            f20 = spr_u2503__u2103_/* $VF was: spr┃℃ */(sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), !axx);
            sprqrbaxx = sprqrbax;
         }

         boolean flag13;
         if (sprqrbaxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u21A1_ && sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2013_) {
            f21 = spr_u201C__u2102_/* $VF was: spr“ℂ */(
               sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axxx, sprumbaxx
            );
            flag13 = axx;
         } else {
            f21 = spr_u2503__u2103_/* $VF was: spr┃℃ */(sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), !axxx);
            flag13 = axx;
         }

         label688: {
            if (flag13) {
               sprsuja sprsuja = new sprsuja(f12, axxxx.spr_u3181_());
               sprsuja sprsujax = new sprsuja(f12, axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */());
               if (sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                  sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsuja);
                  sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsujax);
               } else {
                  sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsujax);
                  sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsuja);
               }
            } else {
               sprsuja sprsuja = new sprsuja(axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), f17);
               sprsuja sprsujax = new sprsuja(axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */(), f17);
               if (!sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                  sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsuja);
                  sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsujax);
                  break label688;
               }

               sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsujax);
               sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsuja);
            }

         }

         label682: {
            if (axxx) {
               sprsuja sprsuja = new sprsuja(f12, axxxx.spr_u3181_());
               sprsuja sprsujax = new sprsuja(f12, axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */());
               if (sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                  sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsuja);
                  sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsujax);
               } else {
                  sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsujax);
                  sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsuja);
               }
            } else {
               sprsuja sprsuja = new sprsuja(axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), f17);
               sprsuja sprsujax = new sprsuja(axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */(), f17);
               if (!sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                  sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsuja);
                  sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsujax);
                  break label682;
               }

               sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsujax);
               sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsuja);
            }

         }

         label676: {
            if (axx) {
               sprsuja sprsuja = new sprsuja(axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxxxxxxxxxx);
               sprsuja sprsujax = new sprsuja(axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */(), axxxxxxxxxxxx);
               if (!sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsuja);
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsujax);
               } else {
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsujax);
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsuja);
               }
            } else {
               sprsuja sprsuja = new sprsuja(f20, axxxx.spr_u3181_());
               sprsuja sprsujax = new sprsuja(f20, axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */());
               if (sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsuja);
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsujax);
                  break label676;
               }

               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsujax);
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsuja);
            }

         }

         label670: {
            if (axxx) {
               sprsuja sprsuja = new sprsuja(axxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxxxxxxxxxx);
               sprsuja sprsujax = new sprsuja(axxxx.spr_u2109__u2513_/* $VF was: spr℉┓ */(), axxxxxxxxxxxx);
               if (!sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                  sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsuja);
                  sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsujax);
               } else {
                  sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsujax);
                  sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsuja);
               }
            } else {
               sprsuja sprsuja = new sprsuja(f20, axxxx.spr_u3181_());
               sprsuja sprsujax = new sprsuja(f20, axxxx.spr_u2518__u250A_/* $VF was: spr┘┊ */());
               if (sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                  sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsuja);
                  sprlmbax = sprlmba;
                  sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsujax);
                  break label670;
               }

               sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u250C__u2509_/* $VF was: spr┌┉ */(sprsujax);
               sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u21C7__u250A_/* $VF was: spr⇇┊ */(sprsuja);
            }

            sprlmbax = sprlmba;
         }

         sprlmbax.spr_u232E_ = true;
      }
   }

   public static void spr_u2580__u2103_/* $VF was: spr▀℃ */(sprdmba sprdmba, sprpeja[] asprpeja, boolean i, sprlfja sprlfja, int j) {
      sprlfja sprlfjax = sprkgba.spr_u2533__u322F__u20E0_/* $VF was: spr┳㈯⃠ */(sprlfja);
      sprlmba a = sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      sprlfjax.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprlfjax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + j);
      sprlfjax.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + j);
      float ax = asprpeja[0].spr_u3181_();
      float f1 = asprpeja[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      if (i) {
         ax = asprpeja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         f1 = asprpeja[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      }

      double d0 = sprdmba.spr_u232E__u2018_/* $VF was: spr⌮‘ */()
         ? sprdmba.spr_u2021__u3004_/* $VF was: spr‡〄 */(sprdmba.spr_u246B__u2026_/* $VF was: spr⑫… */())
         : sprdmba.spr_u246B__u2026_/* $VF was: spr⑫… */();
      double d1 = sprdmba.spr_u232E__u2018_/* $VF was: spr⌮‘ */()
         ? sprdmba.spr_u2021__u3004_/* $VF was: spr‡〄 */(sprdmba.spr_u2510__u00A9_/* $VF was: spr┐© */())
         : sprdmba.spr_u2510__u00A9_/* $VF was: spr┐© */();
      double d2 = sprdmba.spr_u232E__u2018_/* $VF was: spr⌮‘ */()
         ? sprdmba.spr_u2021__u3004_/* $VF was: spr‡〄 */(sprdmba.spr_u2551__u00A9_/* $VF was: spr║© */())
         : sprdmba.spr_u2551__u00A9_/* $VF was: spr║© */();
      if (sprdmba.spr_u254B__u2026_/* $VF was: spr╋… */() == sprxjba.spr_u203C_) {
         d0 = d1;
      }

      if (d0 > d1) {
         d0 = d1;
      }

      if (d0 < d2) {
         d0 = d2;
      }

      float f2 = (float)((d0 - d2) / (d1 - d2) * f1);
      if (i) {
         int k = 2;
         sprpeja sprpeja = sprkgba.spr_u2585__u322F__u20E0_/* $VF was: spr▅㈯⃠ */(asprpeja[0]);

         for (int j2 = k; j2 > 0; j2 = k) {
            label81: {
               boolean flag = false;
               asprpeja[0] = new sprpeja(
                  sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
               );
               int axx;
               if ((axx = (int)(sprlfjax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - f2)) > 0) {
                  if (a.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()) {
                     if (sprdmba.spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                        asprpeja[0].spr_u2504__u00A7_/* $VF was: spr┄§ */(asprpeja[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() - axx);
                     } else {
                        asprpeja[0].spr_u253E__u2122_/* $VF was: spr┾™ */(asprpeja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axx);
                        sprpeja sprpejax = asprpeja[0];
                        sprpejax.spr_u2504__u00A7_/* $VF was: spr┄§ */(asprpeja[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() - axx);
                     }
                     break label81;
                  }

                  if (sprdmba.spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                     a.spr_u00B6_ += axx;
                     break label81;
                  }

                  a.spr_u2042_ -= axx;
                  a.spr_u00B6_ += axx;
               }

            }

            float f3 = asprpeja[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() * f2;
            int l1 = sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            k--;
            f2 = f3 / l1;
         }
      } else {
         int i1 = 2;
         sprpeja sprpeja = sprkgba.spr_u2585__u322F__u20E0_/* $VF was: spr▅㈯⃠ */(asprpeja[0]);

         for (int k1 = i1; k1 > 0; k1 = i1) {
            label67: {
               asprpeja[0] = new sprpeja(
                  sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
               );
               int j1;
               if ((j1 = (int)(sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - f2)) > 0) {
                  if (a.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()) {
                     if (sprdmba.spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                        asprpeja[0].spr_u2122__u00A7_/* $VF was: spr™§ */(asprpeja[0].spr_u3181_() + j1);
                        sprpeja sprpejax = asprpeja[0];
                        sprpejax.spr_u2519__u00A7_/* $VF was: spr┙§ */(asprpeja[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - j1);
                     } else {
                        asprpeja[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(asprpeja[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - j1);
                     }
                     break label67;
                  }

                  if (sprdmba.spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                     a.spr_u244A_ -= j1;
                     a.spr_u21A1_ += j1;
                     break label67;
                  }

                  a.spr_u21A1_ += j1;
               }

            }

            float f4 = asprpeja[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * f2;
            int i2 = sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
            i1--;
            f2 = f4 / i2;
         }
      }
   }

   public static void spr_u2120__u2103_/* $VF was: spr℠℃ */(sprlmba sprlmba) {
      sprwvn sprwvn = (sprwvn)sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u250C__u2109_/* $VF was: spr┌℉ */();
      sprxlba sprxlba = sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u322D__u20DF__u00A7_/* $VF was: spr㈭⃟§ */();

      int a;
      for (int j = a = 0; j < sprwvn.size(); j = a) {
         sprqrba sprqrba = (sprqrba)sprwvn.get(a);
         sprxuba ax = new sprxuba(a);
         ax.spr_u2503__u00AC_/* $VF was: spr┃¬ */(sprqrba.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
         a++;
         ax.spr_u2509__u3004_/* $VF was: spr┉〄 */(sprmeba.spr_u2020_);
         ax.spr_u3181__u2109_/* $VF was: sprㆁ℉ */(sprqrba);
         sprxlba.spr_u2521__u3004_/* $VF was: spr┡〄 */(ax);
      }
   }

   public static void spr_u2553__u2103_/* $VF was: spr╓℃ */(sprdmba sprdmba, double d0, double d1, double[] adouble, int i, double d2, double d3, boolean j, boolean k) {
      double d4;
      double d5;
      double[] adouble1;
      label143: {
         d4 = d0;
         d5 = d1;
         int l = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(adouble[0]);
         if (i == 1) {
            double d6 = d1;
            if (!sprdmba.spr_u2510__u2026_/* $VF was: spr┐… */()) {
               d4 = sprdmba.spr_u2551__u00A9_/* $VF was: spr║© */();
            } else {
               double d21 = d6;

               while (d21 >= d0 || d0 - d6 < adouble[0]) {
                  double d8;
                  d4 = d8 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d6, l);
                  double d7 = adouble[0];
                  d21 = d6 = sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(d8, d7);
               }

               if ((!(sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(d3, d4) > adouble[0]) || sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d4, 5) == 0.0)
                  && (d3 - d1) / (d4 - d1) > 0.9523809523809523
                  && sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d4, 5) != 0.0) {
                  d4 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d4 - adouble[0], l);
               }
            }
         } else if (i == 2) {
            double d9 = d0;
            if (!sprdmba.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
               d5 = sprdmba.spr_u2510__u00A9_/* $VF was: spr┐© */();
            } else {
               double d19 = d9;

               while (d19 <= d1 || d9 < d1 + adouble[0]) {
                  double d10;
                  d5 = d10 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d9, l);
                  double d15 = adouble[0];
                  d19 = d9 = sprtkba.spr_u2595__u322F__u20E0_/* $VF was: spr▕㈯⃠ */(d10, d15);
               }

               if ((!(sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(d5, d2) > adouble[0]) || d5 == 0.0) && (d2 - d0) / (d5 - d0) > 0.9523809523809523 && d5 != 0.0) {
                  d5 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d5 + adouble[0], l);
               }
            }
         } else {
            double d11 = 0.0;
            if (!sprdmba.spr_u2510__u2026_/* $VF was: spr┐… */()) {
               d4 = sprdmba.spr_u2551__u00A9_/* $VF was: spr║© */();
            } else {
               while (d11 >= d0 || d0 - d11 < adouble[0]) {
                  double d12;
                  d4 = d12 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d11, l);
                  double d16 = adouble[0];
                  d11 = sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(d12, d16);
                  if (Math.abs(d0 - d11 - adouble[0]) < Math.pow(10.0, -10.0)) {
                     adouble[0] = Math.abs(d0 - d11);
                  }
               }

               if ((!(sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(d3, d4) > adouble[0]) || sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d4, 5) == 0.0)
                  && (d3 - d1) / (d4 - d1) > 0.9523809523809523
                  && sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d4, 5) != 0.0) {
                  d4 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d4 - adouble[0], l);
               }
            }

            d11 = 0.0;
            if (!sprdmba.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
               adouble1 = adouble;
               d5 = sprdmba.spr_u2551__u00A9_/* $VF was: spr║© */();
               break label143;
            }

            double d20 = d11;

            while (d20 <= d1 || d11 < d1 + adouble[0]) {
               double d13;
               d5 = d13 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d11, l);
               double d17 = adouble[0];
               d20 = d11 = sprtkba.spr_u2595__u322F__u20E0_/* $VF was: spr▕㈯⃠ */(d13, d17);
            }

            if (sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(d5, d2) > adouble[0] && d5 != 0.0) {
               adouble1 = adouble;
               break label143;
            }

            if ((d2 - d0) / (d5 - d0) > 0.9523809523809523 && d5 != 0.0) {
               d5 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d5 + adouble[0], l);
            }
         }

         adouble1 = adouble;
      }

      double d14 = adouble1[0];
      double d18 = (d5 - d4) / adouble[0];
      int i1 = 11;
      if (spr_u2547__u2103_/* $VF was: spr╇℃ */(sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2583_/* $VF was: spr▃ */())
         && (sprdmba.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u203C_ || sprdmba.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u2026_)) {
         i1 = 10;
      }

      if (d18 >= i1) {
         spr_u2590__u2102_/* $VF was: spr▐ℂ */(adouble);
      } else {
         spr_u2504__u2103_/* $VF was: spr┄℃ */(adouble);
         if (d5 - d4 > 10.0 * adouble[0]) {
            adouble[0] = d14;
         }
      }
   }

   public static void spr_u2504__u2109_/* $VF was: spr┄℉ */(
      sprdmba sprdmba, double d0, double d1, sprxaba sprxaba, float f, boolean i, sprqrba sprqrba, boolean j, boolean k, boolean l
   ) {
      sprlmba a = sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      sprwvn ax = sprdmba.spr_u00AC_;
      if (sprdmba.spr_u2512__u2026_/* $VF was: spr┒… */() != sprhhba.spr_u2020_) {
         if (ax.size() > 2) {
            double d2 = d0;
            double d3 = d1;
            if (d0 == d1 && d0 == 0.0) {
               sprdmba.spr_u2524__u2026_/* $VF was: spr┤… */(1.0);
               d0 = 1.0;
               d2 = 1.0;
               sprdmba.spr_u201C__u2018_/* $VF was: spr“‘ */(0.0);
               j = false;
               k = false;
            }

            if (i && l) {
               boolean i1 = false;
               if (sprxaba == sprxaba.spr_u222E_
                  || sprxaba == sprxaba.spr_u2507_
                  || a.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2026_
                  || a.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u250D_) {
                  i1 = true;
               }

               if (i1) {
                  if (d0 == 100.0 && j) {
                     sprdmba.spr_u2524__u2026_/* $VF was: spr┤… */(100.0);
                  }

                  if (d1 == -100.0 && k) {
                     sprdmba.spr_u201C__u2018_/* $VF was: spr“‘ */(-100.0);
                  }
               }

               double d4;
               double d5;
               int j1;
               sprdmba sprdmbax;
               label91: {
                  j1 = 1;
                  d4 = (Double)sprdmba.spr_u00AC_.get(sprdmba.spr_u00AC_.size() - 1);
                  d5 = (Double)sprdmba.spr_u00AC_.get(0);
                  if (j && k) {
                     j1 = 3;
                     if (d4 == 0.0) {
                        j1 = 2;
                     }

                     if (d5 == 0.0) {
                        j1 = 1;
                        sprdmbax = sprdmba;
                        break label91;
                     }
                  } else {
                     if (!j && k) {
                        j1 = 1;
                        sprdmbax = sprdmba;
                        break label91;
                     }

                     j1 = 2;
                  }

                  sprdmbax = sprdmba;
               }

               double d6 = sprdmbax.spr_u2154__u2026_/* $VF was: spr⅔… */();
               double[] adouble1 = new double[1];
               boolean flag = true;
               adouble1[0] = d6;
               double[] adouble = adouble1;
               if (!i1) {
                  spr_u2528__u2103_/* $VF was: spr┨℃ */(adouble, sprdmba, sprqrba, f, j1, d4, d5, d2, d3, (boolean)j, (boolean)k, i1);
               }

               d6 = adouble[0];
               if (ax.size() >= 2) {
                  sprdmba.spr_u2524__u2026_/* $VF was: spr┤… */((Double)ax.get(0));
                  sprdmba.spr_u201C__u2018_/* $VF was: spr“‘ */((Double)ax.get(ax.size() - 1));
                  sprdmba.spr_u2021__u2018_/* $VF was: spr‡‘ */(d6);
                  if (sprdmba.spr_u2326__u2026_/* $VF was: spr⌦… */()) {
                     sprdmba.spr_u222D__u2026_/* $VF was: spr∭… */(sprdmba.spr_u2154__u2026_/* $VF was: spr⅔… */() / 5.0);
                  }
               }
            }
         }
      }
   }

   public static float spr_u2503__u2103_/* $VF was: spr┃℃ */(sprdmba sprdmba, int i, int j, boolean k) {
      float f = 0.0F;
      int l;
      sprdmba sprdmbax;
      if (k) {
         if (sprdmba.spr_u2022__u2018_/* $VF was: spr•‘ */()) {
            l = 0;
            sprdmbax = sprdmba;
         } else {
            l = 1;
            sprdmbax = sprdmba;
         }
      } else if (sprdmba.spr_u2022__u2018_/* $VF was: spr•‘ */()) {
         l = 1;
         sprdmbax = sprdmba;
      } else {
         l = 0;
         sprdmbax = sprdmba;
      }

      double d0 = sprdmbax.spr_u232E__u2018_/* $VF was: spr⌮‘ */()
         ? sprdmba.spr_u2021__u3004_/* $VF was: spr‡〄 */(sprdmba.spr_u246B__u2026_/* $VF was: spr⑫… */())
         : sprdmba.spr_u246B__u2026_/* $VF was: spr⑫… */();
      double d1 = sprdmba.spr_u232E__u2018_/* $VF was: spr⌮‘ */()
         ? sprdmba.spr_u2021__u3004_/* $VF was: spr‡〄 */(sprdmba.spr_u2510__u00A9_/* $VF was: spr┐© */())
         : sprdmba.spr_u2510__u00A9_/* $VF was: spr┐© */();
      double d2 = sprdmba.spr_u232E__u2018_/* $VF was: spr⌮‘ */()
         ? sprdmba.spr_u2021__u3004_/* $VF was: spr‡〄 */(sprdmba.spr_u2551__u00A9_/* $VF was: spr║© */())
         : sprdmba.spr_u2551__u00A9_/* $VF was: spr║© */();
      if (sprdmba.spr_u254B__u2026_/* $VF was: spr╋… */() == sprxjba.spr_u203C_) {
         d0 = d1;
      }

      if (sprdmba.spr_u254B__u2026_/* $VF was: spr╋… */() == sprxjba.spr_u2026_ && Double.isNaN(sprdmba.spr_u246B__u2026_/* $VF was: spr⑫… */())) {
         d0 = d2;
      }

      if (d0 > d1) {
         d0 = d1;
      }

      if (d0 < d2) {
         d0 = d2;
      }

      sprdmba.spr_u224B__u2026_/* $VF was: spr≋… */(sprdmba.spr_u232E__u2018_/* $VF was: spr⌮‘ */() ? sprdmba.spr_u232E__u3004_/* $VF was: spr⌮〄 */(d0) : d0);
      if (l == 0) {
         f = (float)(i + (d1 - d0) / (d1 - d2) * j);
         sprdmbax = sprdmba;
      } else {
         f = (float)(i + (d0 - d2) / (d1 - d2) * j);
         sprdmbax = sprdmba;
      }

      if (sprdmbax.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2504_ && d2 < 0.0) {
         f = i + j;
      }

      return f;
   }

   public static void spr_u2103__u2103_/* $VF was: spr℃℃ */(sprxaa sprxaa, sprsnba sprsnba, sprpeja sprpeja, sprsuja sprsuja, float f) {
      sprsuja sprsujax = new sprsuja(sprpeja.spr_u2580__u2509_/* $VF was: spr▀┉ */(), sprpeja.spr_u250E__u250A_/* $VF was: spr┎┊ */() + sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2);
      sprsuja sprsujaSlot6 = new sprsuja(sprpeja.spr_u2580__u2509_/* $VF was: spr▀┉ */() + sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2, sprpeja.spr_u250E__u250A_/* $VF was: spr┎┊ */());
      sprsuja sprsujaxx = new sprsuja(sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */(), sprpeja.spr_u250E__u250A_/* $VF was: spr┎┊ */() + sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2);
      sprsuja sprsujaxxx = new sprsuja(sprpeja.spr_u2580__u2509_/* $VF was: spr▀┉ */() + sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2, sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */());
      sprsuja sprsujaxxxxx = sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();
      int ax = sprxaa.spr_u2551__u2122_/* $VF was: spr║™ */();
      sprxaa.spr_u251D__u00A7_/* $VF was: spr┝§ */(4);
      int j = spr_u2584__u2103_/* $VF was: spr▄℃ */(sprsuja, sprgeja.spr_u2122__u2339__uFEFF__u2014_/* $VF was: spr™⌹﻿— */(sprpeja));
      sprdrja sprdrja = new sprdrja();
      sprxaa sprxaax;
      switch (j) {
         case 1:

            sprdrja.spr_u2157__u2508_/* $VF was: spr⅗┈ */(sprsuja, sprsujaSlot6);
            sprfvja sprfvja = sprsnba.spr_u2154__u3004_/* $VF was: spr⅔〄 */(sprdrja);
            if (sprsnba.spr_u2579__u00B6_/* $VF was: spr╹¶ */()) {
               sprfvja = new sprfvja(
                  sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(
                     180,
                     sprfvja.spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */(),
                     sprfvja.spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */(),
                     sprfvja.spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */()
                  )
               );
            }

            sprfvja = spr_u2512__u2109_/* $VF was: spr┒℉ */(sprfvja, sprsnba);
            sprxaax = sprxaa;
            sprdrja.spr_u251B__u233C__uFEFF__u2014_/* $VF was: spr┛⌼﻿— */(sprfvja);
            sprxaa.spr_u2446__u00B6_/* $VF was: spr⑆¶ */(sprfvja, sprdrja);
            break;
         case 2:
            sprsujaxxxxx = new sprsuja(sprsujaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f, sprsujax.spr_u3181_());
            sprdrja.spr_u2157__u2508_/* $VF was: spr⅗┈ */(sprsuja, sprsujaxxxxx);
            sprdrja.spr_u2157__u2508_/* $VF was: spr⅗┈ */(sprsujaxxxxx, sprsujaxx);
            sprfvja sprfvjax = sprsnba.spr_u2154__u3004_/* $VF was: spr⅔〄 */(sprdrja);
            if (sprsnba.spr_u2579__u00B6_/* $VF was: spr╹¶ */()) {
               sprfvjax = new sprfvja(
                  sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(
                     180,
                     sprfvjax.spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */(),
                     sprfvjax.spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */(),
                     sprfvjax.spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */()
                  )
               );
            }

            sprfvjax = spr_u2512__u2109_/* $VF was: spr┒℉ */(sprfvjax, sprsnba);
            sprxaax = sprxaa;
            sprdrja.spr_u251B__u233C__uFEFF__u2014_/* $VF was: spr┛⌼﻿— */(sprfvjax);
            sprxaa.spr_u2446__u00B6_/* $VF was: spr⑆¶ */(sprfvjax, sprdrja);
            break;
         case 3:
            sprdrja.spr_u2157__u2508_/* $VF was: spr⅗┈ */(sprsuja, sprsujaxxx);
            sprfvja sprfvjaxx = sprsnba.spr_u2154__u3004_/* $VF was: spr⅔〄 */(sprdrja);
            if (sprsnba.spr_u2579__u00B6_/* $VF was: spr╹¶ */()) {
               sprfvjaxx = new sprfvja(
                  sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(
                     180,
                     sprfvjaxx.spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */(),
                     sprfvjaxx.spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */(),
                     sprfvjaxx.spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */()
                  )
               );
            }

            sprfvjaxx = spr_u2512__u2109_/* $VF was: spr┒℉ */(sprfvjaxx, sprsnba);
            sprxaax = sprxaa;
            sprdrja.spr_u251B__u233C__uFEFF__u2014_/* $VF was: spr┛⌼﻿— */(sprfvjaxx);
            sprxaa.spr_u2446__u00B6_/* $VF was: spr⑆¶ */(sprfvjaxx, sprdrja);
            break;
         case 4:
            sprsujaxxxxx = new sprsuja(sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f, sprsujaxx.spr_u3181_());
            sprdrja.spr_u2157__u2508_/* $VF was: spr⅗┈ */(sprsuja, sprsujaxxxxx);
            sprdrja.spr_u2157__u2508_/* $VF was: spr⅗┈ */(sprsujaxxxxx, sprsujax);
            sprfvja axx = sprsnba.spr_u2154__u3004_/* $VF was: spr⅔〄 */(sprdrja);
            if (sprsnba.spr_u2579__u00B6_/* $VF was: spr╹¶ */()) {
               axx = new sprfvja(
                  sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(
                     180,
                     axx.spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */(),
                     axx.spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */(),
                     axx.spr_u224C__u00B6_/* $VF was: spr≌¶ */().spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */()
                  )
               );
            }

            axx = spr_u2512__u2109_/* $VF was: spr┒℉ */(axx, sprsnba);
            sprdrja.spr_u251B__u233C__uFEFF__u2014_/* $VF was: spr┛⌼﻿— */(axx);
            sprxaa.spr_u2446__u00B6_/* $VF was: spr⑆¶ */(axx, sprdrja);
         default:
            sprxaax = sprxaa;
      }

      sprxaax.spr_u251D__u00A7_/* $VF was: spr┝§ */(ax);
   }

   public static void spr_u250D__u2109_/* $VF was: spr┍℉ */(sprvz sprvz, double[] adouble, double[] adouble1) {
      sprvz sprvzx = spr_u2551__u2109_/* $VF was: spr║℉ */(sprvz);
      int j = 0;
      adouble[0] = 0.0;
      adouble1[0] = 0.0;

      for (int ax = 0; j < sprvzx.size(); j = ++ax) {
         double d0 = 0.0;
         double d1 = 0.0;
         double[] adouble4 = new double[1];
         boolean flag = true;
         adouble4[0] = d0;
         double[] adouble2 = adouble4;
         double[] adouble5 = new double[1];
         flag = true;
         adouble5[0] = d1;
         double[] adouble3 = adouble5;
         spr_u222D__u2102_/* $VF was: spr∭ℂ */((sprwvn)sprvzx.spr_u232C__u00A9_/* $VF was: spr⌬© */(ax), adouble2, adouble3);
         d0 = adouble2[0];
         d1 = adouble3[0];
         if (ax == 0) {
            adouble[0] = d0;
            adouble1[0] = d1;
         } else {
            if (d0 < adouble[0]) {
               adouble[0] = d0;
            }

            if (d1 > adouble1[0]) {
               adouble1[0] = d1;
            }
         }
      }
   }

   public static int spr_uFE3C__u2102_/* $VF was: spr︼ℂ */(sprwvn sprwvn) {
      int i = 0;
      int j = 0;

      int a;
      for (int j1 = a = 0; j1 < sprwvn.size(); j1 = ++a) {
         sprvuba sprvuba = ((sprqrba)sprwvn.get(a)).spr_u2550__u2109_/* $VF was: spr═℉ */();

         int ax;
         for (int i1 = ax = 0; i1 < sprvuba.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i1 = ++ax) {
            if (sprvuba.spr_u2534_/* $VF was: spr┴ */(ax) != null) {
               double axx;
               if ((axx = sprvuba.spr_u2534_/* $VF was: spr┴ */(ax).spr_u215F__u2026_/* $VF was: spr⅟… */()) > 0.0) {
                  i = 1;
               } else if (axx < 0.0) {
                  j = 1;
               }
            }
         }
      }

      if (i != 0 && j == 0) {
         return 1;
      } else {
         return i == 0 && j != 0 ? 2 : 3;
      }
   }

   public static int spr_u251A__u2102_/* $VF was: spr┚ℂ */(sprvz sprvz) {
      sprwvn sprwvn = new sprfsba();

      int a;
      for (int j = a = 0; j < sprvz.size(); j = a) {
         sprvuba sprvuba = ((sprqrba)sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2550__u2109_/* $VF was: spr═℉ */();
         a++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprvuba.spr_u2593__u00AC_/* $VF was: spr▓¬ */());
      }

      sprwvn.spr_u2500__u222B_/* $VF was: spr─∫ */();
      return sprwvn.size() == 0 ? 0 : (Integer)sprwvn.get(sprwvn.size() - 1);
   }

   public static sprwvn[] spr_u215F__u322B__u20E1_/* $VF was: spr⅟㈫⃡ */(spruba spruba) {
      sprwvn[] asprwvn = null;
      int a;
      if ((a = spr_u2595__u2102_/* $VF was: spr▕ℂ */(spruba)) > 1) {
         sprwvn[] asprwvn1 = new sprwvn[a - 1];
         boolean flag = true;
         asprwvn = asprwvn1;

         int ax;
         for (int k = ax = 0; k < a - 1; k = ax) {
            asprwvn[ax] = new sprqsba();
            int l = ax;
            spr_u3020__u322B__u20E1_/* $VF was: spr〠㈫⃡ */(spruba, ax++, 0, asprwvn[l]);
         }
      }

      return asprwvn;
   }

   public static void spr_u215D__u2102_/* $VF was: spr⅝ℂ */(sprlmba sprlmba) {
      sprwvn sprwvn = (sprwvn)sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u250C__u2109_/* $VF was: spr┌℉ */();
      sprspba a;
      sprspba sprspbax = a = sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */();
      sprxlba ax = sprspbax.spr_u201D__u3020_/* $VF was: spr”〠 */();
      sprxlba axx = sprspbax.spr_u2159__u2109_/* $VF was: spr⅙℉ */();
      if (sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u251D_) {
         String[] astring1 = new String[3];
         boolean flag = true;
         astring1[0] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("(J\r");
         astring1[1] = sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("?!\t1\u000e!");
         astring1[2] = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("=A\u001dO\u0005");
         String[] astring = astring1;

         int l;
         for (int i3 = l = 0; i3 < astring.length; i3 = l) {
            sprxuba sprxubaxx = new sprxuba(a, l);
            sprxubaxx.spr_u2503__u00AC_/* $VF was: spr┃¬ */(astring[l]);
            sprxubaxx.spr_u2509__u3004_/* $VF was: spr┉〄 */(sprmeba.spr_u2020_);
            sprxubaxx.spr_u3181__u2109_/* $VF was: sprㆁ℉ */((sprqrba)sprwvn.get(0));
            l++;
            axx.spr_u2521__u3004_/* $VF was: spr┡〄 */(sprxubaxx);
         }
      } else {
         int i = 1;

         int axxx;
         for (int j3 = axxx = 0; j3 < sprwvn.size(); j3 = ++axxx) {
            sprqrba sprqrba = (sprqrba)sprwvn.get(axxx);
            if (axxx == 0 && sprqrba.spr_u2528__u00B6_/* $VF was: spr┨¶ */()) {
               i = 0;
            }

            int k = sprqrba.spr_u2544__u00B6_/* $VF was: spr╄¶ */();
            sprxuba axxxx;
            if ((axxxx = ax.spr_u2476__u3004_/* $VF was: spr⑶〄 */(k)) == null) {
               sprxuba axxxxx = new sprxuba(a, k);
               axxxxx.spr_u2503__u00AC_/* $VF was: spr┃¬ */(sprqrba.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               axxxxx.spr_u2509__u3004_/* $VF was: spr┉〄 */(sprmeba.spr_u2020_);
               axxxxx.spr_u3181__u2109_/* $VF was: sprㆁ℉ */(sprqrba);
               axx.spr_u2521__u3004_/* $VF was: spr┡〄 */(axxxxx);
            } else if (!axxxx.spr_u252D__u00A7_/* $VF was: spr┭§ */()) {
               sprxuba sprxubax = new sprxuba(a, k);
               sprxubax.spr_u2503__u00AC_/* $VF was: spr┃¬ */(sprqrba.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               sprxubax.spr_u2509__u3004_/* $VF was: spr┉〄 */(sprmeba.spr_u2020_);
               sprxubax.spr_u3181__u2109_/* $VF was: sprㆁ℉ */(sprqrba);
               sprxubax.spr_u215E__u00A7_/* $VF was: spr⅞§ */(axxxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */());
               axx.spr_u2521__u3004_/* $VF was: spr┡〄 */(sprxubax);
            }
         }

         if (i != 0) {
            sprwvn sprwvnx = sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2522__u2109_/* $VF was: spr┢℉ */();
            int i1 = axx.size() > 0 ? axx.size() - 1 : 0;

            int k1;
            for (int k2 = k1 = 0; k2 < sprwvnx.size(); k2 = ++k1) {
               sprvmba sprvmbax = (sprvmba)sprwvnx.get(k1);
               sprxuba axxxx;
               int i2;
               if ((axxxx = ax.spr_u2476__u3004_/* $VF was: spr⑶〄 */(i2 = sprwvn.size() + sprvmbax.spr_u2544__u00B6_/* $VF was: spr╄¶ */())) == null) {
                  sprxuba axxxxx = new sprxuba(a, i2);
                  axxxxx.spr_u2503__u00AC_/* $VF was: spr┃¬ */(sprvmbax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  axxxxx.spr_u2509__u3004_/* $VF was: spr┉〄 */(sprmeba.spr_u2026_);
                  axxxxx.spr_u3181__u2109_/* $VF was: sprㆁ℉ */(sprvmbax.spr_u2535__u2109_/* $VF was: spr┵℉ */().spr_u258A__u2103_/* $VF was: spr▊℃ */());
                  axxxxx.spr_u2503__u3004_/* $VF was: spr┃〄 */(sprvmbax);
                  spr_u2522__u2103_/* $VF was: spr┢℃ */(axxxxx, axx, i1);
               } else if (!axxxx.spr_u252D__u00A7_/* $VF was: spr┭§ */()) {
                  sprxuba sprxubax = new sprxuba(a, i2);
                  sprxubax.spr_u2503__u00AC_/* $VF was: spr┃¬ */(sprvmbax.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  sprxubax.spr_u2509__u3004_/* $VF was: spr┉〄 */(sprmeba.spr_u2026_);
                  sprxubax.spr_u3181__u2109_/* $VF was: sprㆁ℉ */(sprvmbax.spr_u2535__u2109_/* $VF was: spr┵℉ */().spr_u258A__u2103_/* $VF was: spr▊℃ */());
                  sprxubax.spr_u2503__u3004_/* $VF was: spr┃〄 */(sprvmbax);
                  sprxubax.spr_u215E__u00A7_/* $VF was: spr⅞§ */(axxxx.spr_u250B__u00AC_/* $VF was: spr┋¬ */());
                  spr_u2522__u2103_/* $VF was: spr┢℃ */(sprxubax, axx, i1);
               }
            }
         } else {
            sprwvn sprwvnx = sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u257A__u2103_/* $VF was: spr╺℃ */();
            int j1 = axx.size() > 0 ? axx.size() - 1 : 0;

            int l1;
            for (int l2 = l1 = 0; l2 < sprwvnx.size(); l2 = ++l1) {
               sprvmba sprvmba = (sprvmba)sprwvnx.get(l1);
               int j2;
               sprxuba sprxubax;
               if ((sprxubax = ax.spr_u2476__u3004_/* $VF was: spr⑶〄 */(j2 = sprwvn.size() + sprvmba.spr_u2544__u00B6_/* $VF was: spr╄¶ */())) == null) {
                  sprxuba replacement = new sprxuba(a, j2);
                  replacement.spr_u2503__u00AC_/* $VF was: spr┃¬ */(sprvmba.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  replacement.spr_u2509__u3004_/* $VF was: spr┉〄 */(sprmeba.spr_u2026_);
                  replacement.spr_u3181__u2109_/* $VF was: sprㆁ℉ */(sprvmba.spr_u2535__u2109_/* $VF was: spr┵℉ */().spr_u258A__u2103_/* $VF was: spr▊℃ */());
                  replacement.spr_u2503__u3004_/* $VF was: spr┃〄 */(sprvmba);
                  spr_u2522__u2103_/* $VF was: spr┢℃ */(replacement, axx, j1);
               } else if (!sprxubax.spr_u252D__u00A7_/* $VF was: spr┭§ */()) {
                  sprxuba replacement = new sprxuba(a, j2);
                  replacement.spr_u2503__u00AC_/* $VF was: spr┃¬ */(sprvmba.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
                  replacement.spr_u2509__u3004_/* $VF was: spr┉〄 */(sprmeba.spr_u2026_);
                  replacement.spr_u3181__u2109_/* $VF was: sprㆁ℉ */(sprvmba.spr_u2535__u2109_/* $VF was: spr┵℉ */().spr_u258A__u2103_/* $VF was: spr▊℃ */());
                  replacement.spr_u2503__u3004_/* $VF was: spr┃〄 */(sprvmba);
                  replacement.spr_u215E__u00A7_/* $VF was: spr⅞§ */(sprxubax.spr_u250B__u00AC_/* $VF was: spr┋¬ */());
                  spr_u2522__u2103_/* $VF was: spr┢℃ */(replacement, axx, j1);
               }
            }
         }
      }
   }

   public static void spr_u3004__u322B__u20E1_/* $VF was: spr〄㈫⃡ */(sprlmba sprlmba) {
      if (!sprlmba.spr_u232E_) {
         spr_u2501__u2103_/* $VF was: spr━℃ */(sprlmba);
      }

      if (sprlmba.spr_u2328_) {
         sprlmba.spr_u2328_ = false;
      } else {
         int a = sprlmba.spr_u2243__u2026_/* $VF was: spr≃… */().spr_u322F__u20E0__u00A7_/* $VF was: spr㈯⃠§ */();
         sprydba.spr_u246B__u2103_/* $VF was: spr⑫℃ */(sprlmba);
         sprxaa ax = sprlmba.spr_u2243__u2026_/* $VF was: spr≃… */();
         sprumba axx = sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */();
         if (sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0
            && spr_u251A__u2102_/* $VF was: spr┚ℂ */(sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u222C__u2109_/* $VF was: spr∬℉ */()) != 0) {
            sprumba sprumbaxLeft = new sprumba(sprlmba);
            sprumba sprumbaxRight = new sprumba(sprlmba);
            Iterator iterator = axx.iterator();

            while (iterator.hasNext()) {
               sprqrba axxx;
               if ((axxx = (sprqrba)iterator.next()).spr_u2517__u2103_/* $VF was: spr┗℃ */() == sprpiba.spr_u201D_) {
                  sprumbaxLeft.spr_u2534__u2103_/* $VF was: spr┴℃ */(axxx);
               } else {
                  sprumbaxRight.spr_u2534__u2103_/* $VF was: spr┴℃ */(axxx);
               }
            }

            sprqrba sprqrba = sprumbaxLeft.spr_u2519__u2109_/* $VF was: spr┙℉ */(0);
            sprqrba sprqrbax = new sprqrba(sprlmba, null, sprxaba.spr_uFE34_);
            if (sprumbaxRight.size() > 0) {
               sprqrbax = (sprqrba)sprumbaxRight.spr_u2534_/* $VF was: spr┴ */(0);
            }

            boolean axxx = spr_u2154__u322B__u20E1_/* $VF was: spr⅔㈫⃡ */(sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */());
            boolean axxxx = spr_u2154__u322B__u20E1_/* $VF was: spr⅔㈫⃡ */(sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */());
            int axxxxx = spr_u251A__u2102_/* $VF was: spr┚ℂ */(sprumbaxLeft.spr_u222C__u2109_/* $VF was: spr∬℉ */());
            int axxxxxx;
            if ((axxxxxx = spr_u251A__u2102_/* $VF was: spr┚ℂ */(sprumbaxRight.spr_u222C__u2109_/* $VF was: spr∬℉ */()))
               < sprlmba.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u25A9__u00B6_/* $VF was: spr▩¶ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
               axxxxxx = sprlmba.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u25A9__u00B6_/* $VF was: spr▩¶ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */();
            }

            boolean axxxxxxx = sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u25A5__u3004_/* $VF was: spr▥〄 */();
            sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2013__u3020_/* $VF was: spr–〠 */();
            sprpeja axxxxxxxx = sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_uFE3C_;
            float axxxxxxxxx = spr_u2503__u2103_/* $VF was: spr┃℃ */(
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axxxxxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axxx
            );
            double axxxxxxxxxx = sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u246B__u2026_/* $VF was: spr⑫… */();
            float axxxxxxxxxxx = spr_u2503__u2103_/* $VF was: spr┃℃ */(
               sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), axxxxxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axxxx
            );
            double axxxxxxxxxxxx = sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u246B__u2026_/* $VF was: spr⑫… */();
            float axxxxxxxxxxxxx = spr_u2503__u2103_/* $VF was: spr┃℃ */(
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axxxxxxxx.spr_u3181_(), axxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), axxx
            );
            float axxxxxxxxxxxxxx = spr_u2503__u2103_/* $VF was: spr┃℃ */(
               sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), axxxxxxxx.spr_u3181_(), axxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), axxxx
            );
            float axxxxxxxxxxxxxxx = spr_u201C__u2102_/* $VF was: spr“ℂ */(
               sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxxxxxxx.spr_u3181_(), axxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), axxx, sprumbaxLeft
            );
            float f5 = spr_u201C__u2102_/* $VF was: spr“ℂ */(
               sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), axxxxxxxx.spr_u3181_(), axxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), axxxx, sprumbaxRight
            );
            float f6 = 0.0F;
            float f7 = 0.0F;
            sprqrba sprqrbaxx;
            if (sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u21A1_ || sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2013_) {
               f6 = spr_u2503__u2103_/* $VF was: spr┃℃ */(
                  sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxxxxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), !axxx
               );
               sprqrbaxx = sprqrbax;
            } else if (spr_u2518__u2109_/* $VF was: spr┘℉ */(sprlmba)) {
               sprqrbaxx = sprqrbax;
               f6 = axxxxxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            } else {
               f6 = spr_u201C__u2102_/* $VF was: spr“ℂ */(
                  sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxxxxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axxx, sprumbaxLeft
               );
               sprqrbaxx = sprqrbax;
            }

            if (sprqrbaxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u21A1_ || sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2013_) {
               f7 = spr_u2503__u2103_/* $VF was: spr┃℃ */(
                  sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), axxxxxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), !axxxx
               );
               sprqrbaxx = sprqrba;
            } else if (sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2046_) {
               sprqrbaxx = sprqrba;
               f7 = axxxxxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            } else {
               f7 = spr_u201C__u2102_/* $VF was: spr“ℂ */(
                  sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), axxxxxxxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), axxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axxxx, sprumbaxRight
               );
               sprqrbaxx = sprqrba;
            }

            if (sprqrbaxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2020_ && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222B_) {
               sprquba.spr_u2023__u2109_/* $VF was: spr‣℉ */(ax, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axxxxxxxx, axxx, sprqrba);
               sprquba.spr_u2023__u2109_/* $VF was: spr‣℉ */(ax, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxxxxxxx, axxx, sprqrba);
               sprqrbaxx = sprqrbax;
            } else {
               sprquba.spr_u2556__u2109_/* $VF was: spr╖℉ */(ax, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axxxxxxxx, axxxxx);
               sprqrbaxx = sprqrbax;
            }

            if (sprqrbaxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2020_ && sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222B_) {
               sprquba.spr_u2023__u2109_/* $VF was: spr‣℉ */(ax, sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), axxxxxxxx, axxxx, sprqrbax);
               sprquba.spr_u2023__u2109_/* $VF was: spr‣℉ */(ax, sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), axxxxxxxx, axxxx, sprqrbax);
            } else {
               sprquba.spr_u2556__u2109_/* $VF was: spr╖℉ */(ax, sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), axxxxxxxx, axxxxxx);
            }

            int l = 0;
            float f8 = 0.0F;
            float f9 = 0.0F;
            float f10 = 0.0F;
            float f11 = 0.0F;
            double d2 = 0.0;
            sprvz axxxxxxxxxxxxxxxx;
            sprqrbaxx = (sprqrba)(axxxxxxxxxxxxxxxx = axx.spr_u250C__u2109_/* $VF was: spr┌℉ */()).spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
            sprwvn sprwvn = new sprtqba();
            sprwvn sprwvnx = new sprzlba();
            sprwvn sprwvnxx = new sprfpba();
            sprwvn sprwvnxxx = new sprdsba();
            sprwvn sprwvnxxxx = new sprcmba();
            sprwvn sprwvnxxxxx = new sprjqba();
            sprwvn sprwvnxxxxxx = new sprcsba();
            int i1 = 0;

            int axxxxxxxxxxxxxxxxx;
            for (int l1 = axxxxxxxxxxxxxxxxx = 0; l1 < axxxxxxxxxxxxxxxx.size() && !axxxxxxx; l1 = ++axxxxxxxxxxxxxxxxx) {
               sprqrba axxxxxxxxxxxxxxxxxx;
               sprlmba sprlmbax;
               if ((axxxxxxxxxxxxxxxxxx = (sprqrba)axxxxxxxxxxxxxxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(axxxxxxxxxxxxxxxxx)).spr_u2517__u2103_/* $VF was: spr┗℃ */() == sprpiba.spr_u201D_
                  )
                {
                  l = axxxxx;
                  f8 = axxxxxxxxx;
                  d2 = axxxxxxxxxx;
                  f9 = axxxxxxxxxxxxx;
                  sprlmbax = sprlmba;
               } else {
                  l = axxxxxx;
                  f8 = axxxxxxxxxxx;
                  d2 = axxxxxxxxxxxx;
                  f9 = axxxxxxxxxxxxxx;
                  sprlmbax = sprlmba;
               }

               label425: {
                  if (sprlmbax.spr_u21AE_) {
                     if (sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */() == sprlmba.spr_u233B_) {
                        f8 = axxxxxxxxx;
                        d2 = axxxxxxxxxx;
                        f9 = axxxxxxxxxxxxx;
                        sprqrbaxx = axxxxxxxxxxxxxxxxxx;
                        break label425;
                     }

                     f8 = axxxxxxxxxxx;
                     d2 = axxxxxxxxxxxx;
                     f9 = axxxxxxxxxxxxxx;
                  }

                  sprqrbaxx = axxxxxxxxxxxxxxxxxx;
               }

               sprxaba[] asprxaba1 = new sprxaba[2];
               boolean flag5 = true;
               asprxaba1[0] = sprxaba.spr_uFE34_;
               asprxaba1[1] = sprxaba.spr_u224B_;
               if (sprqrbaxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                  sprwvn sprwvnxxxxxxx = sprioba.spr_u2026__u2102_/* $VF was: spr…ℂ */(ax, axxxxxxxxxxxxxxxxxx, axxxxxxxx, f9, d2, l);
                  sprwvn.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
               } else {
                  asprxaba1 = new sprxaba[1];
                  flag5 = true;
                  asprxaba1[0] = sprxaba.spr_u21AE_;
                  if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                     sprwvn sprwvnxxxxxxx = sprioba.spr_u2122__u2102_/* $VF was: spr™ℂ */(ax, axxxxxxxxxxxxxxxxxx, axxxxxxxx, l);
                     sprwvn.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
                  } else {
                     asprxaba1 = new sprxaba[1];
                     flag5 = true;
                     asprxaba1[0] = sprxaba.spr_u2507_;
                     if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                        sprwvn sprwvnxxxxxxx = sprioba.spr_uFEFF__u2014__u2102_/* $VF was: spr﻿—ℂ */(ax, axxxxxxxxxxxxxxxxxx, axxxxxxxx, l);
                        sprwvn.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
                     } else {
                        asprxaba1 = new sprxaba[2];
                        flag5 = true;
                        asprxaba1[0] = sprxaba.spr_u2500_;
                        asprxaba1[1] = sprxaba.spr_u2018_;
                        if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                           sprwvn sprwvnxxxxxxx = sprioba.spr_u246B__u2102_/* $VF was: spr⑫ℂ */(ax, axxxxxxxxxxxxxxxxxx, axxxxxxxx, f9, d2, l);
                           sprwvnx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
                        } else {
                           asprxaba1 = new sprxaba[2];
                           flag5 = true;
                           asprxaba1[0] = sprxaba.spr_u2524_;
                           asprxaba1[1] = sprxaba.spr_u2511_;
                           if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                              sprwvn sprwvnxxxxxxx = sprioba.spr_u2528__u2102_/* $VF was: spr┨ℂ */(ax, axxxxxxxxxxxxxxxxxx, axxxxxxxx, f9, l);
                              sprwvnx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
                           } else {
                              asprxaba1 = new sprxaba[2];
                              flag5 = true;
                              asprxaba1[0] = sprxaba.spr_u250A_;
                              asprxaba1[1] = sprxaba.spr_u00AE_;
                              if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                                 sprwvn sprwvnxxxxxxx = sprioba.spr_u25A4__u2102_/* $VF was: spr▤ℂ */(ax, axxxxxxxxxxxxxxxxxx, axxxxxxxx, f9, l);
                                 sprwvnx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
                              } else {
                                 asprxaba1 = new sprxaba[1];
                                 flag5 = true;
                                 asprxaba1[0] = sprxaba.spr_u233A_;
                                 if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                                    sprwvn sprwvnxxxxxxx = sprtoba.spr_u2578__u2109_/* $VF was: spr╸℉ */(ax, sprlmba, axxxxxxxxxxxxxxxxxx, axxxxxxxx, f8, d2, l);
                                    sprwvnxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
                                 } else {
                                    asprxaba1 = new sprxaba[1];
                                    flag5 = true;
                                    asprxaba1[0] = sprxaba.spr_u232E_;
                                    if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                                       sprwvn sprwvnxxxxxxx = sprtoba.spr_u252E__u2103_/* $VF was: spr┮℃ */(ax, sprlmba, axxxxxxxxxxxxxxxxxx, axxxxxxxx, l);
                                       sprwvnxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
                                    } else {
                                       asprxaba1 = new sprxaba[1];
                                       flag5 = true;
                                       asprxaba1[0] = sprxaba.spr_u222E_;
                                       if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                                          sprwvn sprwvnxxxxxxx = sprtoba.spr_u2579__u2103_/* $VF was: spr╹℃ */(ax, sprlmba, axxxxxxxxxxxxxxxxxx, axxxxxxxx, l);
                                          sprwvnxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
                                       } else {
                                          asprxaba1 = new sprxaba[1];
                                          flag5 = true;
                                          asprxaba1[0] = sprxaba.spr_u2013_;
                                          if (axxxxxxxxxxxxxxxxxx.spr_u253A__u2109_/* $VF was: spr┺℉ */(asprxaba1)) {
                                             sprwvn sprwvnxxxxxxx = sprycba.spr_u222F__u322B__u20E1_/* $VF was: spr∯㈫⃡ */(ax, axxxxxxxxxxxxxxxxxx, axxxxxxxx, f9, d2, l);
                                             sprwvnx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
                                          } else {
                                             asprxaba1 = new sprxaba[1];
                                             flag5 = true;
                                             asprxaba1[0] = sprxaba.spr_u2516_;
                                             if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                                                sprwvn sprwvnxxxxxxx = spranba.spr_u2513__u2109_/* $VF was: spr┓℉ */(ax, sprlmba, axxxxxxxxxxxxxxxxxx, axxxxxxxx, f9, d2, l);
                                                sprwvnx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
                                             } else {
                                                asprxaba1 = new sprxaba[1];
                                                flag5 = true;
                                                asprxaba1[0] = sprxaba.spr_u233E_;
                                                if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                                                   sprwvn sprwvnxxxxxxx = spranba.spr_u252C__u2109_/* $VF was: spr┬℉ */(ax, sprlmba, axxxxxxxxxxxxxxxxxx, axxxxxxxx, f9, l);
                                                   sprwvnx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
                                                } else {
                                                   asprxaba1 = new sprxaba[1];
                                                   flag5 = true;
                                                   asprxaba1[0] = sprxaba.spr_u2449_;
                                                   if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                                                      sprwvn sprwvnxxxxxxx = spranba.spr_u250F__u2109_/* $VF was: spr┏℉ */(
                                                         ax, sprlmba, axxxxxxxxxxxxxxxxxx, axxxxxxxx, f9, l
                                                      );
                                                      sprwvnx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
                                                   } else {
                                                      asprxaba1 = new sprxaba[3];
                                                      flag5 = true;
                                                      asprxaba1[0] = sprxaba.spr_u201C_;
                                                      asprxaba1[1] = sprxaba.spr_u2242_;
                                                      asprxaba1[2] = sprxaba.spr_u203C_;
                                                      if (axxxxxxxxxxxxxxxxxx.spr_u253A__u2109_/* $VF was: spr┺℉ */(asprxaba1) && i1 == 0) {
                                                         sprmfba.spr_u2158__u2102_/* $VF was: spr⅘ℂ */(ax, axxxxxxxx, axxxxxxxxxxxxxxxxxx);
                                                      } else {
                                                         asprxaba1 = new sprxaba[2];
                                                         flag5 = true;
                                                         asprxaba1[0] = sprxaba.spr_u2020_;
                                                         asprxaba1[1] = sprxaba.spr_u222B_;
                                                         if (axxxxxxxxxxxxxxxxxx.spr_u253A__u2109_/* $VF was: spr┺℉ */(asprxaba1)) {
                                                            sprwvn sprwvnxxxxxxx = sprkbba.spr_u2022__u2103_/* $VF was: spr•℃ */(ax, axxxxxxxxxxxxxxxxxx, axxxxxxxx, l);
                                                            sprwvnxxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
                                                         } else {
                                                            asprxaba1 = new sprxaba[2];
                                                            flag5 = true;
                                                            asprxaba1[0] = sprxaba.spr_u21A1_;
                                                            asprxaba1[1] = sprxaba.spr_u2031_;
                                                            if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                                                               sprwvn sprwvnxxxxxxx = sprouba.spr_u254B__u2109_/* $VF was: spr╋℉ */(
                                                                  ax, axxxxxxxxxxxxxxxxxx, axxxxxxxx, f9, d2, l
                                                               );
                                                               sprwvnx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
                                                            } else {
                                                               asprxaba1 = new sprxaba[2];
                                                               flag5 = true;
                                                               asprxaba1[0] = sprxaba.spr_u2447_;
                                                               asprxaba1[1] = sprxaba.spr_u2046_;
                                                               if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                                                                  sprwvn sprwvnxxxxxxx = sprtgba.spr_u2533__u2102_/* $VF was: spr┳ℂ */(
                                                                     ax, axxxxxxxxxxxxxxxxxx, axxxxxxxx, f9
                                                                  );
                                                                  sprwvnxxxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
                                                               } else {
                                                                  asprxaba1 = new sprxaba[1];
                                                                  flag5 = true;
                                                                  asprxaba1[0] = sprxaba.spr_u2504_;
                                                                  if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                                                                     sprwvnxxxxx = sprgtba.spr_u215B__u2103_/* $VF was: spr⅛℃ */(ax, axxxxxxxxxxxxxxxx, axxxxxxxx, f9);
                                                                     break;
                                                                  }

                                                                  asprxaba1 = new sprxaba[1];
                                                                  flag5 = true;
                                                                  asprxaba1[0] = sprxaba.spr_u251D_;
                                                                  if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                                                                     sprwvnxxxxxx = sprpdba.spr_u2590__u322F__u20E0_/* $VF was: spr▐㈯⃠ */(ax, axxxxxxxxxxxxxxxx, axxxxxxxx, f9);
                                                                     break;
                                                                  }

                                                                  asprxaba1 = new sprxaba[1];
                                                                  flag5 = true;
                                                                  asprxaba1[0] = sprxaba.spr_u2510_;
                                                                  if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                                                                     sprwbba.spr_u2531__u2102_/* $VF was: spr┱ℂ */(ax, axxxxxxxxxxxxxxxxxx, axxxxxxxx);
                                                                  } else {
                                                                     asprxaba1 = new sprxaba[1];
                                                                     flag5 = true;
                                                                     asprxaba1[0] = sprxaba.spr_u233B_;
                                                                     if (axxxxxxxxxxxxxxxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba1)) {
                                                                        sprwvn sprwvnxxxxxxx = sprtoba.spr_u2531__u2103_/* $VF was: spr┱℃ */(
                                                                           ax, axxxxxxxxxxxxxxxx, axxxxxxxx, f9
                                                                        );
                                                                        sprwvnxx.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprwvnxxxxxxx);
                                                                        break;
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
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }

            for (int i2 = axxxxxxxxxxxxxxxxx = 0; i2 < axxxxxxxxxxxxxxxx.size(); i2 = ++axxxxxxxxxxxxxxxxx) {
               sprqrba sprqrbaxxxx;
               sprqrbaxx = sprqrbaxxxx = (sprqrba)axxxxxxxxxxxxxxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(axxxxxxxxxxxxxxxxx);
               sprxaba[] asprxaba = new sprxaba[1];
               boolean flag4 = true;
               asprxaba[0] = sprxaba.spr_u2013_;
               if (!sprqrbaxx.spr_u253A__u2109_/* $VF was: spr┺℉ */(asprxaba)) {
                  double d4 = 0.0;
                  asprxaba = new sprxaba[1];
                  flag4 = true;
                  asprxaba[0] = sprxaba.spr_u233A_;
                  if (sprqrbaxxxx.spr_u25A1__u2103_/* $VF was: spr□℃ */(asprxaba)) {
                     d4 = sprqrbaxxxx.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(axxxxxxxxxxxxxxxxx) != null
                        ? sprqrbaxxxx.spr_u2550__u2109_/* $VF was: spr═℉ */()
                           .spr_u258A__u2109_/* $VF was: spr▊℉ */(axxxxxxxxxxxxxxxxx)
                           .spr_u251C__u2109_/* $VF was: spr├℉ */()
                           .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                        : 0.0;
                  }

                  double axxxxxxxxxxxxxxxxxx = sprqrbaxxxx.spr_u2514__u2109_/* $VF was: spr└℉ */()
                     .spr_u252D__u00B6_/* $VF was: spr┭¶ */()
                     .spr_u253F__u00A7_/* $VF was: spr┿§ */()
                     .spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  sprqrbaxxxx.spr_u2514__u2109_/* $VF was: spr└℉ */()
                     .spr_u252D__u00B6_/* $VF was: spr┭¶ */()
                     .spr_u253F__u00A7_/* $VF was: spr┿§ */()
                     .spr_u2516__u00AC_/* $VF was: spr┖¬ */(axxxxxxxxxxxxxxxxxx + 2.0 * d4);
                  sprtkba.spr_u203C__u322B__u20E1_/* $VF was: spr‼㈫⃡ */(ax, sprqrbaxxxx.spr_u2514__u2109_/* $VF was: spr└℉ */(), sprqrbaxxxx.spr_u258D__u2103_/* $VF was: spr▍℃ */(), axxxxxxxx);
                  sprqrbaxxxx.spr_u2514__u2109_/* $VF was: spr└℉ */()
                     .spr_u252D__u00B6_/* $VF was: spr┭¶ */()
                     .spr_u253F__u00A7_/* $VF was: spr┿§ */()
                     .spr_u2516__u00AC_/* $VF was: spr┖¬ */(axxxxxxxxxxxxxxxxxx);
                  axxxxxxxxxxxxxxxxxx = sprqrbaxxxx.spr_u2523__u2103_/* $VF was: spr┣℃ */()
                     .spr_u252D__u00B6_/* $VF was: spr┭¶ */()
                     .spr_u253F__u00A7_/* $VF was: spr┿§ */()
                     .spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  sprqrbaxxxx.spr_u2523__u2103_/* $VF was: spr┣℃ */()
                     .spr_u252D__u00B6_/* $VF was: spr┭¶ */()
                     .spr_u253F__u00A7_/* $VF was: spr┿§ */()
                     .spr_u2516__u00AC_/* $VF was: spr┖¬ */(axxxxxxxxxxxxxxxxxx + 2.0 * d4);
                  sprtkba.spr_u203C__u322B__u20E1_/* $VF was: spr‼㈫⃡ */(ax, sprqrbaxxxx.spr_u2523__u2103_/* $VF was: spr┣℃ */(), sprqrbaxxxx.spr_u258D__u2103_/* $VF was: spr▍℃ */(), axxxxxxxx);
                  sprqrbaxxxx.spr_u2523__u2103_/* $VF was: spr┣℃ */()
                     .spr_u252D__u00B6_/* $VF was: spr┭¶ */()
                     .spr_u253F__u00A7_/* $VF was: spr┿§ */()
                     .spr_u2516__u00AC_/* $VF was: spr┖¬ */(axxxxxxxxxxxxxxxxxx);
               }
            }

            for (int j2 = axxxxxxxxxxxxxxxxx = 0; j2 < axxxxxxxxxxxxxxxx.size(); j2 = ++axxxxxxxxxxxxxxxxx) {
               sprqrba sprqrbaxxxx;
               if ((sprqrbaxxxx = (sprqrba)axxxxxxxxxxxxxxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(axxxxxxxxxxxxxxxxx)).spr_u2517__u2103_/* $VF was: spr┗℃ */() == sprpiba.spr_u201D_) {
                  f8 = axxxxxxxxx;
                  d2 = axxxxxxxxxx;
                  f9 = axxxxxxxxxxxxx;
                  sprqrbaxx = sprqrbaxxxx;
               } else {
                  f8 = axxxxxxxxxxx;
                  d2 = axxxxxxxxxxxx;
                  f9 = axxxxxxxxxxxxxx;
                  sprqrbaxx = sprqrbaxxxx;
               }

               if (sprqrbaxx.spr_u2535__u2109_/* $VF was: spr┵℉ */().size() > 0) {
                  if (sprqrbaxxxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u233A_
                     && sprqrbaxxxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u232E_
                     && sprqrbaxxxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222E_) {
                     sprydba.spr_u2156__u322B__u20E1_/* $VF was: spr⅖㈫⃡ */(ax, sprqrbaxxxx, axxxxxxxx, f9, d2);
                  } else {
                     sprydba.spr_u06E9__u2103_/* $VF was: spr۩℃ */(ax, sprqrbaxxxx, axxxxxxxx, f8, d2);
                  }
               }
            }

            sprioba.spr_u2019__u2102_/* $VF was: spr’ℂ */(ax, sprlmba, sprwvn);
            sprioba.spr_u253B__u2102_/* $VF was: spr┻ℂ */(ax, sprlmba, sprwvnx);
            sprtoba.spr_u252E__u2109_/* $VF was: spr┮℉ */(ax, sprlmba, axxxxxxxx, sprwvnxx);
            sprkbba.spr_u25D1__u2102_/* $VF was: spr◑ℂ */(ax, sprlmba, sprwvnxxx);
            sprtgba.spr_u2031__u2103_/* $VF was: spr‱℃ */(ax, sprlmba, sprwvnxxxx);
            sprgtba.spr_u2542__u2103_/* $VF was: spr╂℃ */(ax, sprlmba, axxxxxxxx, sprwvnxxxxx);
            sprpdba.spr_u2551__u322F__u20E0_/* $VF was: spr║㈯⃠ */(ax, sprlmba, sprwvnxxxxxx);
            if (sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
               sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u215C__u00AC_/* $VF was: spr⅜¬ */();
            }

            if (sprlmba.spr_u2120__u3004_/* $VF was: spr℠〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()) {
               sprlmba.spr_u2243__u2026_/* $VF was: spr≃… */().spr_u251F__u00B6_/* $VF was: spr┟¶ */(4);
            }

            if (sprqrba.spr_u2550__u2103_/* $VF was: spr═℃ */()) {
               sprqrbaxx = sprqrbax;
               sprquba.spr_u2505__u2103_/* $VF was: spr┅℃ */(ax, sprumbaxLeft, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxxxxxxx);
            } else {
               label499: {
                  if (sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
                     && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2020_
                     && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222B_) {
                     if (axxx) {
                        sprqrbaxx = sprqrbax;
                        sprquba.spr_u258E__u2103_/* $VF was: spr▎℃ */(
                           ax,
                           sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(),
                           sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */(),
                           axxxxxxxxx,
                           axxxxxxxx,
                           axxxxx
                        );
                        break label499;
                     }

                     if (sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2013_ || sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u21A1_) {
                        sprquba.spr_u246B__u2109_/* $VF was: spr⑫℉ */(
                           ax,
                           sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(),
                           sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */(),
                           axxxxxxxxxxxxx,
                           axxxxxxxx,
                           sprqrba
                        );
                        sprqrbaxx = sprqrbax;
                        break label499;
                     }

                     sprquba.spr_u2591__u2103_/* $VF was: spr░℃ */(
                        ax,
                        sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(),
                        sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */(),
                        axxxxxxxxxxxxx,
                        axxxxxxxx,
                        axxxxx,
                        axxx
                     );
                  }

                  sprqrbaxx = sprqrbax;
               }
            }

            if (sprqrbaxx.spr_u2550__u2103_/* $VF was: spr═℃ */()) {
               sprquba.spr_u2505__u2103_/* $VF was: spr┅℃ */(ax, sprumbaxRight, sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), axxxxxxxx);
            } else if (sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
               && sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2020_
               && sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222B_) {
               if (axxxx) {
                  sprquba.spr_u258E__u2103_/* $VF was: spr▎℃ */(
                     ax, sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(), sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */(), axxxxxxxxxxx, axxxxxxxx, axxxxxx
                  );
               } else if (sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2013_ && sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u21A1_) {
                  sprquba.spr_u2591__u2103_/* $VF was: spr░℃ */(
                     ax,
                     sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(),
                     sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */(),
                     axxxxxxxxxxxxxx,
                     axxxxxxxx,
                     axxxxxx,
                     axxxx
                  );
               } else {
                  sprquba.spr_u246B__u2109_/* $VF was: spr⑫℉ */(
                     ax,
                     sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */(),
                     sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */(),
                     axxxxxxxxxxxxxx,
                     axxxxxxxx,
                     sprqrbax
                  );
               }
            }

            int k2 = axxxxxxxxxxxxxxxxx = 1;

            while (true) {
               if (k2 >= sprumbaxLeft.spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {

                  break;
               }

               if (sprqrba.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(0) != null) {

                  break;
               }

               sprqrba = sprumbaxLeft.spr_u2519__u2109_/* $VF was: spr┙℉ */(axxxxxxxxxxxxxxxxx++);
               k2 = axxxxxxxxxxxxxxxxx;
            }

            label330: {
               if (sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
                  if (axxx) {
                     sprdmba sprdmba = sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */();

                     sprquba.spr_u2109__u2103_/* $VF was: spr℉℃ */(
                        ax, sprdmba, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */(), axxxxxxxxxxxxxxx, axxxxxxxx, sprqrba
                     );
                     break label330;
                  }

                  if (sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2020_ || sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u222B_) {
                     sprquba.spr_u232D__u2109_/* $VF was: spr⌭℉ */(ax, sprumbaxLeft, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axxxxxxxx);

                     break label330;
                  }

                  sprquba.spr_u2554__u2109_/* $VF was: spr╔℉ */(
                     ax, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */(), f6, axxxxxxxx, sprqrba
                  );
               }


            }

            label318: {
               if (sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
                  if (axxxx) {
                     sprdmba sprdmbax = sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */();

                     sprquba.spr_u2109__u2103_/* $VF was: spr℉℃ */(ax, sprdmbax, sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */(), f5, axxxxxxxx, sprqrbax);
                     break label318;
                  }

                  if (sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2020_ || sprqrbax.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u222B_) {
                     sprquba.spr_u232D__u2109_/* $VF was: spr⌭℉ */(ax, sprumbaxRight, sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), axxxxxxxx);

                     break label318;
                  }

                  sprquba.spr_u2554__u2109_/* $VF was: spr╔℉ */(
                     ax, sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */(), sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */(), f7, axxxxxxxx, sprqrbax
                  );
               }


            }

            if (sprlmba.spr_u2120__u3004_/* $VF was: spr℠〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()) {
               sprlmba.spr_u2243__u2026_/* $VF was: spr≃… */().spr_u251F__u00B6_/* $VF was: spr┟¶ */(a);
            }

            for (int l2 = axxxxxxxxxxxxxxxxx = 0; l2 < axxxxxxxxxxxxxxxx.size(); l2 = ++axxxxxxxxxxxxxxxxx) {
               if (sprlmba.spr_u2120__u3004_/* $VF was: spr℠〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()
                  && sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()) {
                  sprlmba.spr_u2243__u2026_/* $VF was: spr≃… */().spr_u251F__u00B6_/* $VF was: spr┟¶ */(4);
               }

               sprqrba sprqrbaxxx = (sprqrba)axxxxxxxxxxxxxxxx.spr_u232C__u00A9_/* $VF was: spr⌬© */(axxxxxxxxxxxxxxxxx);
               sprydba.spr_u222F__u2102_/* $VF was: spr∯ℂ */(ax, sprqrbaxxx);
               if (sprlmba.spr_u2120__u3004_/* $VF was: spr℠〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()
                  && sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()) {
                  sprlmba.spr_u2243__u2026_/* $VF was: spr≃… */().spr_u251F__u00B6_/* $VF was: spr┟¶ */(a);
               }
            }

            if (sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
               sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u215C__u00AC_/* $VF was: spr⅜¬ */();
            }

            if (sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u215C__u00AC_/* $VF was: spr⅜¬ */();
            }

            if (sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */() && sprumbaxRight.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
               sprlmba.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u215C__u00AC_/* $VF was: spr⅜¬ */();
            }

            if (sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */() && sprumbaxRight.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
               sprlmba.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u215C__u00AC_/* $VF was: spr⅜¬ */();
            }

            if (sprlmba.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
               sprxaa sprxaax;
               if (spr_u2501__u2109_/* $VF was: spr━℉ */(sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */())) {
                  sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u253E__u2122_/* $VF was: spr┾™ */(sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_uFE3C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
                  sprxaax = ax;
                  sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_uFE3C_.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
               } else {
                  sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u253E__u2122_/* $VF was: spr┾™ */(sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_uFE3C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
                  sprxaax = ax;
                  sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2122__u00A7_/* $VF was: spr™§ */(sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_uFE3C_.spr_u2518__u250A_/* $VF was: spr┘┊ */());
                  sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_uFE3C_.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
               }

               sprlwba.spr_u233A__u2103_/* $VF was: spr⌺℃ */(
                  sprxaax,
                  sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */(),
                  sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
                  sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u3181_(),
                  sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
                  axxx
               );
            }

            boolean flag3 = sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */().spr_u2020_;
            if (sprlmba.spr_u258F__u2026_/* $VF was: spr▏… */()) {
               if (sprlmba.spr_u2120__u3004_/* $VF was: spr℠〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()
                  && sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()) {
                  sprlmba.spr_u2243__u2026_/* $VF was: spr≃… */().spr_u251F__u00B6_/* $VF was: spr┟¶ */(4);
               }

               sprlmba sprlmbax;
               if (sprumbaxRight.spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0
                  && (
                     sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u201C_
                        || sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2242_
                        || sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u203C_
                        || flag3
                  )) {
                  sprqrba sprqrbaxxxx = sprqrba;
                  int k1;
                  if (sprqrba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2242_ || sprqrba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2247_) {
                     for (int i3 = k1 = 1; i3 < sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i3 = ++k1) {
                        if (sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2534_/* $VF was: spr┴ */(k1).spr_u2593__u00A7_/* $VF was: spr▓§ */() != null
                           && sprqrbaxxxx.spr_u2550__u2109_/* $VF was: spr═℉ */() != null
                           && sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2534_/* $VF was: spr┴ */(k1).spr_u2593__u00A7_/* $VF was: spr▓§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */()
                              > sprqrbaxxxx.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
                           sprqrbaxxxx = sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2519__u2109_/* $VF was: spr┙℉ */(k1);
                        }
                     }
                  }

                  sprgaba.spr_u25A2__u2102_/* $VF was: spr▢ℂ */(ax, sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */(), sprqrbaxxxx);
                  sprlmbax = sprlmba;
               } else if (sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u203C_ && sprqrba.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2510_) {
                  sprgaba.spr_u3004__u2102_/* $VF was: spr〄ℂ */(ax, sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */(), axxx, sprqrba);
                  sprlmbax = sprlmba;
               } else {
                  sprqrba sprqrbaxxx = sprqrba;
                  sprlmbax = sprlmba;
                  sprgaba.spr_u25A2__u2102_/* $VF was: spr▢ℂ */(ax, sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */(), sprqrbaxxx);
               }

               if (sprlmbax.spr_u2120__u3004_/* $VF was: spr℠〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()
                  && sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()) {
                  sprlmba.spr_u2243__u2026_/* $VF was: spr≃… */().spr_u251F__u00B6_/* $VF was: spr┟¶ */(a);
               }
            }

            sprlmba.spr_u2120__u3004_/* $VF was: spr℠〄 */().spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u251B__u3004_/* $VF was: spr┛〄 */(sprlmba.spr_u2120__u3004_/* $VF was: spr℠〄 */().spr_uFE3C_);
         }
      }
   }

   public static float spr_u201C__u2102_/* $VF was: spr“ℂ */(sprdmba sprdmba, int i, int j, boolean k, sprumba sprumba) {
      if (sprumba.spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0) {
         return 0.0F;
      }

      float f = 0.0F;
      int l;
      sprdmba sprdmbax;
      if (k) {
         if (sprdmba.spr_u2022__u2018_/* $VF was: spr•‘ */()) {
            l = 0;
            sprdmbax = sprdmba;
         } else {
            l = 1;
            sprdmbax = sprdmba;
         }
      } else if (sprdmba.spr_u2022__u2018_/* $VF was: spr•‘ */()) {
         l = 1;
         sprdmbax = sprdmba;
      } else {
         l = 0;
         sprdmbax = sprdmba;
      }

      sprlmba sprlmba = sprdmbax.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      if (sprdmba.spr_u25A5__u2026_/* $VF was: spr▥… */() != sproaba.spr_u2031_) {
         int a = spr_u251A__u2102_/* $VF was: spr┚ℂ */(sprumba.spr_u222C__u2109_/* $VF was: spr∬℉ */());
         if (sprdmba.spr_u215A__u00B6_/* $VF was: spr⅚¶ */() || sprlmba.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
            a++;
         }

         int j1 = 1;
         if (a <= j1) {
            a = 2;
         }

         double ax = sprdmba.spr_u246B__u2026_/* $VF was: spr⑫… */();
         if (sprdmba.spr_u254B__u2026_/* $VF was: spr╋… */() == sprxjba.spr_u203C_) {
            ax = a;
         }

         sprumba sprumbax;
         if (ax > a) {
            ax = a;
            sprumbax = sprumba;
         } else {
            if (ax < j1) {
               ax = j1;
            }

            sprumbax = sprumba;
         }

         if (sprumbax.spr_u2519__u2109_/* $VF was: spr┙℉ */(0).spr_u25A8__u2103_/* $VF was: spr▨℃ */()) {
            ax = sprdmba.spr_u232E__u2018_/* $VF was: spr⌮‘ */()
               ? sprdmba.spr_u2021__u3004_/* $VF was: spr‡〄 */(sprdmba.spr_u246B__u2026_/* $VF was: spr⑫… */())
               : sprdmba.spr_u246B__u2026_/* $VF was: spr⑫… */();
            double d1 = sprdmba.spr_u232E__u2018_/* $VF was: spr⌮‘ */()
               ? sprdmba.spr_u2021__u3004_/* $VF was: spr‡〄 */(sprdmba.spr_u2510__u00A9_/* $VF was: spr┐© */())
               : sprdmba.spr_u2510__u00A9_/* $VF was: spr┐© */();
            double d2 = sprdmba.spr_u232E__u2018_/* $VF was: spr⌮‘ */()
               ? sprdmba.spr_u2021__u3004_/* $VF was: spr‡〄 */(sprdmba.spr_u2551__u00A9_/* $VF was: spr║© */())
               : sprdmba.spr_u2551__u00A9_/* $VF was: spr║© */();
            if (sprdmba.spr_u254B__u2026_/* $VF was: spr╋… */() == sprxjba.spr_u203C_) {
               ax = d1;
            }

            if (ax > d1) {
               ax = d1;
            }

            if (ax < d2) {
               ax = d2;
            }

            sprdmba.spr_u224B__u2026_/* $VF was: spr≋… */(sprdmba.spr_u232E__u2018_/* $VF was: spr⌮‘ */() ? sprdmba.spr_u232E__u3004_/* $VF was: spr⌮〄 */(ax) : ax);
            if (l != 0) {
               f = (float)(i + (d1 - ax) / (d1 - d2) * j);
            } else {
               f = (float)(i + (ax - d2) / (d1 - d2) * j);
            }
         } else {
            sprdmba.spr_u224B__u2026_/* $VF was: spr≋… */(ax);
            if (l != 0) {
               f = (float)(i + (a - ax) / (a - j1) * j);
            } else {
               f = (float)(i + (ax - j1) / (a - j1) * j);
            }
         }
      } else {
         sprozaa a = sprdmba.spr_u203C__u2018_/* $VF was: spr‼‘ */();
         int l1 = (int)sprdmba.spr_u2510__u00A9_/* $VF was: spr┐© */();
         int i2 = (int)sprdmba.spr_u2551__u00A9_/* $VF was: spr║© */();
         int j2 = 0;
         sprozaa sprozaax;
         if (!sprdmba.spr_u215A__u00B6_/* $VF was: spr⅚¶ */() && !sprlmba.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
            if ((j2 = sprquba.spr_u2512__u2103_/* $VF was: spr┒℃ */(a, l1, i2, sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2503__u2026_/* $VF was: spr┃… */())) == 0) {
               j2 = 1;
            }

            sprozaax = a;
         } else {
            sprozaax = a;
            j2 = sprquba.spr_u2512__u2103_/* $VF was: spr┒℃ */(
               a,
               l1 = sprquba.spr_u2514__u2103_/* $VF was: spr└℃ */(a, a, 1, l1, sprlmba.spr_u2503__u2026_/* $VF was: spr┃… */()),
               i2,
               sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2503__u2026_/* $VF was: spr┃… */()
            );
         }

         int k1 = sprquba.spr_u250D__u2103_/* $VF was: spr┍℃ */(sprozaax, (int)sprdmba.spr_u246B__u2026_/* $VF was: spr⑫… */(), sprlmba.spr_u2503__u2026_/* $VF was: spr┃… */());
         if (sprdmba.spr_u254B__u2026_/* $VF was: spr╋… */() == sprxjba.spr_u203C_) {
            k1 = l1;
         }

         if (k1 > l1) {
            k1 = l1;
            sprdmbax = sprdmba;
         } else {
            if (k1 < i2) {
               k1 = i2;
            }

            sprdmbax = sprdmba;
         }

         sprdmbax.spr_u224B__u2026_/* $VF was: spr≋… */(k1);
         if (l != 0) {
            return i + j - (float)sprquba.spr_u2512__u2103_/* $VF was: spr┒℃ */(a, k1, i2, sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2503__u2026_/* $VF was: spr┃… */()) / j2 * j;
         }

         f = i + (float)sprquba.spr_u2512__u2103_/* $VF was: spr┒℃ */(a, k1, i2, sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2503__u2026_/* $VF was: spr┃… */()) / j2 * j;
      }

      return f;
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   public static void spr_u2242__u2103_/* $VF was: spr≂℃ */(
      sprxaa sprxaa, sprdmba sprdmba, double d0, double d1, sprwvn sprwvn, sprxaba sprxaba, sprpeja sprpeja, boolean i, sprqrba sprqrba
   ) {
      if (sprdmba.spr_u232E__u2018_/* $VF was: spr⌮‘ */()) {
         spr_u257F__u2109_/* $VF was: spr╿℉ */(sprxaa, sprdmba, d0, d1, sprwvn, sprxaba, sprpeja, (boolean)i, sprqrba);
      } else {
         double d2 = d0;
         double d3 = d1;
         sprlmba sprlmba = sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */();
         sprdmba sprdmbax;
         if (d0 == d1 && d0 == 0.0) {
            if (sprdmba.spr_u2022__u2018_/* $VF was: spr•‘ */()) {
               sprdmbax = sprdmba;
               sprdmba.spr_u2524__u2026_/* $VF was: spr┤… */(0.0);
               d0 = 0.0;
               d2 = 0.0;
               sprdmba.spr_u201C__u2018_/* $VF was: spr“‘ */(-1.0);
            } else {
               sprdmbax = sprdmba;
               sprdmba.spr_u2524__u2026_/* $VF was: spr┤… */(1.0);
               d0 = 1.0;
               d2 = 1.0;
               sprdmba.spr_u201C__u2018_/* $VF was: spr“‘ */(0.0);
            }
         } else {
            label149: {
               if (d0 <= d1) {
                  if (!sprdmba.spr_u244A__u2026_/* $VF was: spr⑊… */() && sprdmba.spr_u2510__u2026_/* $VF was: spr┐… */()) {
                     sprdmbax = sprdmba;
                     sprdmba.spr_u201C__u2018_/* $VF was: spr“‘ */(d0 - 1.0);
                     d1 = sprdmba.spr_u2551__u00A9_/* $VF was: spr║© */();
                     break label149;
                  }

                  if (sprdmba.spr_u244A__u2026_/* $VF was: spr⑊… */() && !sprdmba.spr_u2510__u2026_/* $VF was: spr┐… */()) {
                     sprdmba.spr_u2524__u2026_/* $VF was: spr┤… */(d1 + 1.0);
                     d0 = sprdmba.spr_u2510__u00A9_/* $VF was: spr┐© */();
                  }
               }

               sprdmbax = sprdmba;
            }
         }

         boolean a = sprdmbax.spr_u244A__u2026_/* $VF was: spr⑊… */();
         boolean j = sprdmba.spr_u2510__u2026_/* $VF was: spr┐… */();
         double d4 = 0.0;
         int ax = 1;
         boolean axx;
         if (axx = spr_u2447__u2103_/* $VF was: spr⑇℃ */(sprxaba)) {
            if (d0 == 100.0 && sprdmba.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
               sprdmba.spr_u2524__u2026_/* $VF was: spr┤… */(100.0);
            }

            if (d1 == -100.0 && sprdmba.spr_u2510__u2026_/* $VF was: spr┐… */()) {
               sprdmba.spr_u201C__u2018_/* $VF was: spr“‘ */(-100.0);
            }
         }

         double d5 = 0.0;
         double d6 = 0.0;
         double[] adouble6 = new double[1];
         boolean flag3 = true;
         adouble6[0] = d5;
         double[] adouble = adouble6;
         double[] adouble7 = new double[1];
         flag3 = true;
         adouble7[0] = d6;
         double[] adouble1 = adouble7;
         double[] adouble8 = new double[1];
         flag3 = true;
         adouble8[0] = d1;
         double[] adouble2 = adouble8;
         double[] adouble9 = new double[1];
         flag3 = true;
         adouble9[0] = d0;
         double[] adouble3 = adouble9;
         double[] adouble10 = new double[1];
         flag3 = true;
         adouble10[0] = d4;
         double[] adouble4 = adouble10;
         int[] aint1 = new int[1];
         flag3 = true;
         aint1[0] = ax;
         int[] axxx = aint1;
         spr_u253C__u2109_/* $VF was: spr┼℉ */(adouble, adouble1, adouble2, adouble3, adouble4, axxx, sprdmba, (boolean)i, d2, d3, a, j);
         d5 = adouble[0];
         d6 = adouble1[0];
         d1 = adouble2[0];
         d0 = adouble3[0];
         d4 = adouble4[0];
         ax = axxx[0];
         if (((sprqrba)sprlmba.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2534_/* $VF was: spr┴ */(0)).spr_u244A_) {
            d4 = 1.0;
         }

         int axxxx;
         if ((axxxx = (int)Math.log10((int)((d5 - d6) / d4))) < 0) {
            axxxx = 0;
         }

         int i1 = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(d5);
         int j1 = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(d6);
         if ((i1 > j1 ? (axxxx = axxxx + i1) : (axxxx = axxxx + j1)) > 13) {
            axxxx = 13;
         }

         if (axxxx + 2 < 16) {
            d4 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d4, axxxx + 2);
            if (sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(sprdmba.spr_u2154__u2026_/* $VF was: spr⅔… */(), axxxx + 2) == d4) {
               sprdmba.spr_u215C__u3004_/* $VF was: spr⅜〄 */(d4);
            }
         }

         label122: {
            if (!sprdmba.spr_u2326__u2026_/* $VF was: spr⌦… */()) {
               if (!sprdmba.spr_u2592__u2026_/* $VF was: spr▒… */() && sprdmba.spr_u2154__u2026_/* $VF was: spr⅔… */() < sprdmba.spr_u2505__u2026_/* $VF was: spr┅… */()) {
                  sprdmbax = sprdmba;
                  break label122;
               }

               if (d4 < sprdmba.spr_u2505__u2026_/* $VF was: spr┅… */()) {
                  d4 = sprdmba.spr_u2505__u2026_/* $VF was: spr┅… */();
               }
            }

            sprdmbax = sprdmba;
         }

         spr_u2013__u2109_/* $VF was: spr–℉ */(sprdmbax, ax, d4, d6, d5, sprwvn, d2, d3, a, j, axx);
         float f = spr_uFEFF__u2014__u2109_/* $VF was: spr﻿—℉ */(sprxaa, sprdmba, (boolean)i, sprqrba, sprpeja);
         int k1 = 0;
         if (sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2585__u3004_/* $VF was: spr▅〄 */()) {
            if (i) {
               k1 = (int)sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               sprdmbax = sprdmba;
            } else {
               k1 = (int)sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               sprdmbax = sprdmba;
            }
         } else if (i) {
            k1 = sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            sprdmbax = sprdmba;
         } else {
            k1 = sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
            sprdmbax = sprdmba;
         }

         for (; sprdmbax.spr_u2592__u2026_/* $VF was: spr▒… */() && sprwvn.size() > 3 && f > k1 + 1 && k1 != 0; sprdmbax = sprdmba) {
            double d8 = 0.0;
            double[] adouble11 = new double[1];
            flag3 = true;
            adouble11[0] = d4;
            adouble4 = adouble11;
            double[] adouble12 = new double[1];
            flag3 = true;
            adouble12[0] = d8;
            double[] adouble5 = adouble12;
            spr_u2500__u2102_/* $VF was: spr─ℂ */(d4, adouble4, adouble5);
            double d7 = adouble4[0];
            double d9 = adouble5[0];
            d4 = d7 * 10.0;
            spr_u2013__u2109_/* $VF was: spr–℉ */(sprdmba, ax, d4, d6, d5, sprwvn, d2, d3, a, j, axx);
            if ((f = spr_uFEFF__u2014__u2109_/* $VF was: spr﻿—℉ */(sprxaa, sprdmba, (boolean)i, sprqrba, sprpeja)) > k1) {
               String s;
               String s1;
               if ((s = String.valueOf(d4)).contains("1")) {
                  s1 = s.replace("1", sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("v"));
               } else if (s.contains(sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("["))) {
                  s1 = s.replace(sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("v"), sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\\"));
               } else {
                  if (s.contains(sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("q"))) {
                     s = String.valueOf(d4 * 2.0);
                  }

                  s1 = s;
               }

               d4 = Double.parseDouble(s1);
               spr_u2013__u2109_/* $VF was: spr–℉ */(sprdmba, ax, d4, d6, d5, sprwvn, d2, d3, a, j, axx);
               f = spr_uFEFF__u2014__u2109_/* $VF was: spr﻿—℉ */(sprxaa, sprdmba, (boolean)i, sprqrba, sprpeja);
            }
         }

         if (sprwvn.size() >= 2) {
            sprdmba.spr_u2524__u2026_/* $VF was: spr┤… */((Double)sprwvn.get(0));
            sprdmba.spr_u201C__u2018_/* $VF was: spr“‘ */((Double)sprwvn.get(sprwvn.size() - 1));
            if (sprdmba.spr_u2592__u2026_/* $VF was: spr▒… */()) {
               sprdmba.spr_u2021__u2018_/* $VF was: spr‡‘ */(d4);
            }

            if (sprdmba.spr_u2326__u2026_/* $VF was: spr⌦… */()) {
               sprdmba.spr_u222D__u2026_/* $VF was: spr∭… */(sprdmba.spr_u2154__u2026_/* $VF was: spr⅔… */() / 5.0);
            }
         }
      }
   }

   public static sprwvn spr_u2159__u2102_/* $VF was: spr⅙ℂ */(sprwvn sprwvn, boolean i) {
      sprwvn sprwvnx = new sprarba();

      int a;
      for (int l = a = 0; l < sprwvn.size(); l = a) {
         int k = spr_u2505__u2102_/* $VF was: spr┅ℂ */(((sprnka)sprwvn.get(a)).spr_u00A9__u2018_/* $VF was: spr©‘ */(), (boolean)i);
         a++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvnx, k);
      }

      return sprwvnx;
   }

      public static void spr_u215A__u2102_(com.spire.presentation.packages.sprvz arg0, com.spire.presentation.packages.sprvz arg1, double[] arg2, double[] arg3, com.spire.presentation.packages.sprdmba arg4) {
      double recoveredValue0 = 0.0D;
      double recoveredValue1 = 0.0D;
      double[] recoveredValue2 = new double[1];
      recoveredValue2[0] = recoveredValue0;
      double[] recoveredValue3 = recoveredValue2;
      double[] recoveredValue4 = new double[1];
      recoveredValue4[0] = recoveredValue1;
      double[] recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprxmba.spr_u250D__u2109_((com.spire.presentation.packages.sprvz)(arg0), (double[])(recoveredValue3), (double[])(recoveredValue5));
      double recoveredValue6 = recoveredValue3[0];
      double recoveredValue7 = recoveredValue6;
      double recoveredValue8 = recoveredValue4[0];
      double recoveredValue9 = recoveredValue8;
      double recoveredValue10 = 0.0D;
      double recoveredValue11 = 0.0D;
      double[] recoveredValue12 = new double[1];
      recoveredValue12[0] = recoveredValue10;
      double[] recoveredValue13 = recoveredValue12;
      double[] recoveredValue14 = new double[1];
      recoveredValue14[0] = recoveredValue11;
      double[] recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprxmba.spr_u250D__u2109_((com.spire.presentation.packages.sprvz)(arg1), (double[])(recoveredValue13), (double[])(recoveredValue15));
      double recoveredValue16 = recoveredValue13[0];
      double recoveredValue17 = recoveredValue16;
      double recoveredValue18 = recoveredValue14[0];
      double recoveredValue19 = recoveredValue18;
      int recoveredValue20 = (recoveredValue7 < recoveredValue17 ? -1 : recoveredValue7 == recoveredValue17 ? 0 : 1);
      if (recoveredValue20 >= 0) {
         arg2[0] = recoveredValue17;
         int recoveredValue21 = (recoveredValue9 < recoveredValue19 ? -1 : recoveredValue9 == recoveredValue19 ? 0 : 1);
         if (recoveredValue21 >= 0) {
            arg3[0] = recoveredValue9;
            boolean recoveredValue22 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u2026_();
            if ((recoveredValue22 ? 1 : 0) != 0) {
               boolean recoveredValue23 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u244A__u2026_();
               if ((recoveredValue23 ? 1 : 0) != 0) {
                  return;
               } else {
                  boolean recoveredValue24 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u232E__u2018_();
                  if ((recoveredValue24 ? 1 : 0) == 0) {
                     double recoveredValue25 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                     arg3[0] = recoveredValue25;
                     return;
                  } else {
                     double recoveredValue26 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                     double recoveredValue27 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2021__u3004_((double)(recoveredValue26));
                     arg3[0] = recoveredValue27;
                     return;
                  }
               }
            } else {
               boolean recoveredValue28 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u232E__u2018_();
               if ((recoveredValue28 ? 1 : 0) == 0) {
                  double recoveredValue29 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2551__u00A9_();
                  arg2[0] = recoveredValue29;
                  boolean recoveredValue30 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u244A__u2026_();
                  if ((recoveredValue30 ? 1 : 0) != 0) {
                     return;
                  } else {
                     boolean recoveredValue31 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u232E__u2018_();
                     if ((recoveredValue31 ? 1 : 0) == 0) {
                        double recoveredValue32 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                        arg3[0] = recoveredValue32;
                        return;
                     } else {
                        double recoveredValue33 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                        double recoveredValue34 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2021__u3004_((double)(recoveredValue33));
                        arg3[0] = recoveredValue34;
                        return;
                     }
                  }
               } else {
                  double recoveredValue35 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2551__u00A9_();
                  double recoveredValue36 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2021__u3004_((double)(recoveredValue35));
                  arg2[0] = recoveredValue36;
                  boolean recoveredValue37 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u244A__u2026_();
                  if ((recoveredValue37 ? 1 : 0) != 0) {
                     return;
                  } else {
                     boolean recoveredValue38 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u232E__u2018_();
                     if ((recoveredValue38 ? 1 : 0) == 0) {
                        double recoveredValue39 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                        arg3[0] = recoveredValue39;
                        return;
                     } else {
                        double recoveredValue40 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                        double recoveredValue41 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2021__u3004_((double)(recoveredValue40));
                        arg3[0] = recoveredValue41;
                        return;
                     }
                  }
               }
            }
         } else {
            arg3[0] = recoveredValue19;
            boolean recoveredValue42 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u2026_();
            if ((recoveredValue42 ? 1 : 0) != 0) {
               boolean recoveredValue43 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u244A__u2026_();
               if ((recoveredValue43 ? 1 : 0) != 0) {
                  return;
               } else {
                  boolean recoveredValue44 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u232E__u2018_();
                  if ((recoveredValue44 ? 1 : 0) == 0) {
                     double recoveredValue45 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                     arg3[0] = recoveredValue45;
                     return;
                  } else {
                     double recoveredValue46 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                     double recoveredValue47 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2021__u3004_((double)(recoveredValue46));
                     arg3[0] = recoveredValue47;
                     return;
                  }
               }
            } else {
               boolean recoveredValue48 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u232E__u2018_();
               if ((recoveredValue48 ? 1 : 0) == 0) {
                  double recoveredValue49 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2551__u00A9_();
                  arg2[0] = recoveredValue49;
                  boolean recoveredValue50 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u244A__u2026_();
                  if ((recoveredValue50 ? 1 : 0) != 0) {
                     return;
                  } else {
                     boolean recoveredValue51 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u232E__u2018_();
                     if ((recoveredValue51 ? 1 : 0) == 0) {
                        double recoveredValue52 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                        arg3[0] = recoveredValue52;
                        return;
                     } else {
                        double recoveredValue53 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                        double recoveredValue54 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2021__u3004_((double)(recoveredValue53));
                        arg3[0] = recoveredValue54;
                        return;
                     }
                  }
               } else {
                  double recoveredValue55 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2551__u00A9_();
                  double recoveredValue56 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2021__u3004_((double)(recoveredValue55));
                  arg2[0] = recoveredValue56;
                  boolean recoveredValue57 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u244A__u2026_();
                  if ((recoveredValue57 ? 1 : 0) != 0) {
                     return;
                  } else {
                     boolean recoveredValue58 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u232E__u2018_();
                     if ((recoveredValue58 ? 1 : 0) == 0) {
                        double recoveredValue59 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                        arg3[0] = recoveredValue59;
                        return;
                     } else {
                        double recoveredValue60 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                        double recoveredValue61 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2021__u3004_((double)(recoveredValue60));
                        arg3[0] = recoveredValue61;
                        return;
                     }
                  }
               }
            }
         }
      } else {
         arg2[0] = recoveredValue7;
         int recoveredValue62 = (recoveredValue9 < recoveredValue19 ? -1 : recoveredValue9 == recoveredValue19 ? 0 : 1);
         if (recoveredValue62 >= 0) {
            arg3[0] = recoveredValue9;
            boolean recoveredValue63 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u2026_();
            if ((recoveredValue63 ? 1 : 0) != 0) {
               boolean recoveredValue64 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u244A__u2026_();
               if ((recoveredValue64 ? 1 : 0) != 0) {
                  return;
               } else {
                  boolean recoveredValue65 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u232E__u2018_();
                  if ((recoveredValue65 ? 1 : 0) == 0) {
                     double recoveredValue66 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                     arg3[0] = recoveredValue66;
                     return;
                  } else {
                     double recoveredValue67 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                     double recoveredValue68 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2021__u3004_((double)(recoveredValue67));
                     arg3[0] = recoveredValue68;
                     return;
                  }
               }
            } else {
               boolean recoveredValue69 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u232E__u2018_();
               if ((recoveredValue69 ? 1 : 0) == 0) {
                  double recoveredValue70 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2551__u00A9_();
                  arg2[0] = recoveredValue70;
                  boolean recoveredValue71 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u244A__u2026_();
                  if ((recoveredValue71 ? 1 : 0) != 0) {
                     return;
                  } else {
                     boolean recoveredValue72 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u232E__u2018_();
                     if ((recoveredValue72 ? 1 : 0) == 0) {
                        double recoveredValue73 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                        arg3[0] = recoveredValue73;
                        return;
                     } else {
                        double recoveredValue74 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                        double recoveredValue75 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2021__u3004_((double)(recoveredValue74));
                        arg3[0] = recoveredValue75;
                        return;
                     }
                  }
               } else {
                  double recoveredValue76 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2551__u00A9_();
                  double recoveredValue77 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2021__u3004_((double)(recoveredValue76));
                  arg2[0] = recoveredValue77;
                  boolean recoveredValue78 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u244A__u2026_();
                  if ((recoveredValue78 ? 1 : 0) != 0) {
                     return;
                  } else {
                     boolean recoveredValue79 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u232E__u2018_();
                     if ((recoveredValue79 ? 1 : 0) == 0) {
                        double recoveredValue80 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                        arg3[0] = recoveredValue80;
                        return;
                     } else {
                        double recoveredValue81 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                        double recoveredValue82 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2021__u3004_((double)(recoveredValue81));
                        arg3[0] = recoveredValue82;
                        return;
                     }
                  }
               }
            }
         } else {
            arg3[0] = recoveredValue19;
            boolean recoveredValue83 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u2026_();
            if ((recoveredValue83 ? 1 : 0) != 0) {
               boolean recoveredValue84 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u244A__u2026_();
               if ((recoveredValue84 ? 1 : 0) != 0) {
                  return;
               } else {
                  boolean recoveredValue85 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u232E__u2018_();
                  if ((recoveredValue85 ? 1 : 0) == 0) {
                     double recoveredValue86 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                     arg3[0] = recoveredValue86;
                     return;
                  } else {
                     double recoveredValue87 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                     double recoveredValue88 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2021__u3004_((double)(recoveredValue87));
                     arg3[0] = recoveredValue88;
                     return;
                  }
               }
            } else {
               boolean recoveredValue89 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u232E__u2018_();
               if ((recoveredValue89 ? 1 : 0) == 0) {
                  double recoveredValue90 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2551__u00A9_();
                  arg2[0] = recoveredValue90;
                  boolean recoveredValue91 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u244A__u2026_();
                  if ((recoveredValue91 ? 1 : 0) != 0) {
                     return;
                  } else {
                     boolean recoveredValue92 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u232E__u2018_();
                     if ((recoveredValue92 ? 1 : 0) == 0) {
                        double recoveredValue93 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                        arg3[0] = recoveredValue93;
                        return;
                     } else {
                        double recoveredValue94 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                        double recoveredValue95 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2021__u3004_((double)(recoveredValue94));
                        arg3[0] = recoveredValue95;
                        return;
                     }
                  }
               } else {
                  double recoveredValue96 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2551__u00A9_();
                  double recoveredValue97 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2021__u3004_((double)(recoveredValue96));
                  arg2[0] = recoveredValue97;
                  boolean recoveredValue98 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u244A__u2026_();
                  if ((recoveredValue98 ? 1 : 0) != 0) {
                     return;
                  } else {
                     boolean recoveredValue99 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u232E__u2018_();
                     if ((recoveredValue99 ? 1 : 0) == 0) {
                        double recoveredValue100 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                        arg3[0] = recoveredValue100;
                        return;
                     } else {
                        double recoveredValue101 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2510__u00A9_();
                        double recoveredValue102 = ((com.spire.presentation.packages.sprdmba)(arg4)).spr_u2021__u3004_((double)(recoveredValue101));
                        arg3[0] = recoveredValue102;
                        return;
                     }
                  }
               }
            }
         }
      }
   }


   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean spr_u2154__u322B__u20E1_/* $VF was: spr⅔㈫⃡ */(sprxaba sprxaba) {
      switch (sprjvba.spr_u203C_[sprxaba.ordinal()]) {
         case 5:
         case 24:
         case 25:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         case 48:
         case 49:
         case 50:

            return true;
         case 6:
         case 7:
         case 8:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         case 16:
         case 17:
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         default:
            return false;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean spr_u2447__u2103_/* $VF was: spr⑇℃ */(sprxaba sprxaba) {
      switch (sprjvba.spr_u203C_[sprxaba.ordinal()]) {
         case 20:
         case 21:
         case 22:
         case 23:
         case 25:
         case 37:
         case 38:
         case 42:
         case 45:
         case 48:
         case 51:
         case 52:
         case 53:
         case 54:

            return true;
         case 24:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 39:
         case 40:
         case 41:
         case 43:
         case 44:
         case 46:
         case 47:
         case 49:
         case 50:
         default:
            return false;
      }
   }

   public static int spr_u2505__u2102_/* $VF was: spr┅ℂ */(Object object, boolean i) {
      int j = -10000;
      if (object == null) {
         return j;
      }

      switch (sprvfia.spr_u2547__u222F__uFEFF__u2014_/* $VF was: spr╇∯﻿— */(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(object))) {
         case 3:
         case 9:
         case 14:

            return sprpkja.spr_u25A4__u2019_/* $VF was: spr▤’ */(object);
         case 16:
            return sprquba.spr_u2590__u2103_/* $VF was: spr▐℃ */(sprpkja.spr_u2556__u2019_/* $VF was: spr╖’ */(object), (boolean)i);
         case 18:
            String s = object.toString();
            if ("".equals(s)) {
               return j;
            } else {
               try {
                  return Integer.parseInt(s);
               } catch (Exception exception) {
                  spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
                  return j;
               }
            }
         default:
            try {
               return sprpkja.spr_u25A4__u2019_/* $VF was: spr▤’ */(object);
            } catch (sprcqq sprcqq) {
               spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(sprcqq);
               return j;
            }
      }
   }

   public static void spr_u257B__u2102_/* $VF was: spr╻ℂ */(sprvz sprvz, double[] adouble, double[] adouble1, sprdmba sprdmba) {
      sprvz sprvzx = spr_u2551__u2109_/* $VF was: spr║℉ */(sprvz);
      adouble[0] = 0.0;
      adouble1[0] = 0.0;
      int i = 0;

      int ax;
      for (int k = ax = 0; k < sprvzx.size(); k = ++ax) {
         double d0 = 0.0;
         double d1 = 0.0;
         double[] adouble4 = new double[1];
         boolean flag1 = true;
         adouble4[0] = d0;
         double[] adouble2 = adouble4;
         double[] adouble5 = new double[1];
         flag1 = true;
         adouble5[0] = d1;
         double[] adouble3 = adouble5;
         boolean axx = spr_u222D__u2102_/* $VF was: spr∭ℂ */((sprwvn)sprvzx.spr_u232C__u00A9_/* $VF was: spr⌬© */(ax), adouble2, adouble3);
         d0 = adouble2[0];
         d1 = adouble3[0];
         if (ax == i && !axx) {
            i++;
         } else if (ax == i) {
            adouble[0] = d0;
            adouble1[0] = d1;
         } else {
            if (d0 < adouble[0]) {
               adouble[0] = d0;
            }

            if (d1 > adouble1[0]) {
               adouble1[0] = d1;
            }
         }
      }

      if (i == sprvzx.size() && sprdmba.spr_u2510__u2026_/* $VF was: spr┐… */() != sprdmba.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
         adouble[0] = 0.0;
         adouble1[0] = 1.0;
         if (!sprdmba.spr_u2510__u2026_/* $VF was: spr┐… */()) {
            sprdmba.spr_u201C__u2018_/* $VF was: spr“‘ */(0.0);
         }

         if (!sprdmba.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
            sprdmba.spr_u2524__u2026_/* $VF was: spr┤… */(1.0);
            return;
         }
      } else {
         sprdmba sprdmbax;
         if (!sprdmba.spr_u2510__u2026_/* $VF was: spr┐… */()) {
            adouble[0] = sprdmba.spr_u232E__u2018_/* $VF was: spr⌮‘ */()
               ? sprdmba.spr_u2021__u3004_/* $VF was: spr‡〄 */(sprdmba.spr_u2551__u00A9_/* $VF was: spr║© */())
               : sprdmba.spr_u2551__u00A9_/* $VF was: spr║© */();
            sprdmbax = sprdmba;
         } else {
            if (sprdmba.spr_u232E__u2018_/* $VF was: spr⌮‘ */()) {
               adouble[0] = sprdmba.spr_u2021__u3004_/* $VF was: spr‡〄 */(adouble[0]);
            }

            sprdmbax = sprdmba;
         }

         if (!sprdmbax.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
            adouble1[0] = sprdmba.spr_u232E__u2018_/* $VF was: spr⌮‘ */()
               ? sprdmba.spr_u2021__u3004_/* $VF was: spr‡〄 */(sprdmba.spr_u2510__u00A9_/* $VF was: spr┐© */())
               : sprdmba.spr_u2510__u00A9_/* $VF was: spr┐© */();
            return;
         }

         if (sprdmba.spr_u232E__u2018_/* $VF was: spr⌮‘ */()) {
            adouble1[0] = sprdmba.spr_u2021__u3004_/* $VF was: spr‡〄 */(adouble1[0]);
         }
      }
   }

   public static void spr_u21A1__u2102_/* $VF was: spr↡ℂ */(sprlmba sprlmba) {
      sprumba a;
      int ax = (a = sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */()).spr_u2593__u00AC_/* $VF was: spr▓¬ */();
      sprmqja[] axx = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */()
         .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
         .spr_u233C__u2109_/* $VF was: spr⌼℉ */(sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */(), a.spr_u2545__u2103_/* $VF was: spr╅℃ */());
      sprmqja axxx = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2532__u2109_/* $VF was: spr┲℉ */("lt1");
      sprmqja sprmqjax = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2532__u2109_/* $VF was: spr┲℉ */("dk1");

      int axxxx;
      for (int l4 = axxxx = 0; l4 < a.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l4 = ++axxxx) {
         sprqrba axxxxx;
         sprqrba sprqrbax = axxxxx = a.spr_u2519__u2109_/* $VF was: spr┙℉ */(axxxx);
         int axxxxxx = sprqrbax.spr_u250D__u00B6_/* $VF was: spr┍¶ */();
         sprxaba sprxaba = sprqrbax.spr_u2583_/* $VF was: spr▃ */();
         sprmqja sprmqjaFill = new sprmqja();
         sprmqja sprmqjaxx = new sprmqja();
         if (axxxxxx < axx.length) {
            sprmqjaFill = axx[axxxxxx];
            sprmqjaxx = axx[axxxxxx];
         }

         sprmqja sprmqjaxxx = sprmqjaxx;
         axxxxx.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A7__u3004_/* $VF was: spr▧〄 */(sprmqjaFill);
         if (axxxxx.spr_u2517__u2103_/* $VF was: spr┗℃ */() == sprpiba.spr_u2020_ && sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2046_) {
            axxxxx.spr_u2510__u2103_/* $VF was: spr┐℃ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqjaxx);
         }

         label255: {
            if (axxxxx.spr_u253E__u2103_/* $VF was: spr┾℃ */()) {
               axxxxx.spr_u2510__u2103_/* $VF was: spr┐℃ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqjaxx);
               if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 8) {

                  spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxx.spr_u2510__u2103_/* $VF was: spr┐℃ */(), 3);
                  break label255;
               }

               if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 24) {

                  spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxx.spr_u2510__u2103_/* $VF was: spr┐℃ */(), 5);
                  break label255;
               }

               if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 32) {

                  spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxx.spr_u2510__u2103_/* $VF was: spr┐℃ */(), 7);
                  break label255;
               }

               if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 48) {

                  spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxx.spr_u2510__u2103_/* $VF was: spr┐℃ */(), 5);
                  break label255;
               }
            } else {
               sprlmba sprlmbax;
               if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() >= 9 && sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 16) {
                  sprlmbax = sprlmba;
                  axxxxx.spr_u2510__u2103_/* $VF was: spr┐℃ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, spr_u252B__u2109_/* $VF was: spr┫℉ */(axxx)));
                  spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxx.spr_u2510__u2103_/* $VF was: spr┐℃ */(), 1);
               } else if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() == 33) {
                  sprlmbax = sprlmba;
                  sprmqja sprmqjaxxxx = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqjax, 0.925);
                  sprmqjaxxxx = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, sprmqjaxxxx);
                  axxxxx.spr_u2510__u2103_/* $VF was: spr┐℃ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqjaxxxx);
                  spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxx.spr_u2510__u2103_/* $VF was: spr┐℃ */(), 1);
               } else {
                  if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() == 34) {
                     sprmqja sprmqjaxxxx = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u3180__u2103_/* $VF was: sprㆀ℃ */(sprmqjaxx, 0.5);
                     sprmqjaxxxx = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, sprmqjaxxxx);
                     axxxxx.spr_u2510__u2103_/* $VF was: spr┐℃ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqjaxxxx);
                     spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxx.spr_u2510__u2103_/* $VF was: spr┐℃ */(), 1);
                  }

                  sprlmbax = sprlmba;
               }

               if (sprlmbax.spr_u222E__u2026_/* $VF was: spr∮… */() >= 35 && sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 40) {
                  int j2 = sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() - 34;
                  sprmqja axxxxxxx = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */()
                     .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
                     .spr_u2532__u2109_/* $VF was: spr┲℉ */(new StringBuilder().insert(0, "accent").append(j2).toString());
                  axxxxxxx = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u3180__u2103_/* $VF was: sprㆀ℃ */(axxxxxxx, 0.5);
                  axxxxxxx = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, axxxxxxx);
                  axxxxx.spr_u2510__u2103_/* $VF was: spr┐℃ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(axxxxxxx);
                  spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxx.spr_u2510__u2103_/* $VF was: spr┐℃ */(), 1);
               }
            }


         }

         label268: {
            if (axxxxx.spr_u253E__u2103_/* $VF was: spr┾℃ */()) {
               axxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqjaxxx);
               sprqrba sprqrbaxx;
               if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 8) {
                  sprqrbaxx = axxxxx;
                  axxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_uFE3B__u3004_/* $VF was: spr︻〄 */(7);
               } else if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 24) {
                  sprqrbaxx = axxxxx;
                  axxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_uFE3B__u3004_/* $VF was: spr︻〄 */(9);
               } else if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 32) {
                  sprqrbaxx = axxxxx;
                  axxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_uFE3B__u3004_/* $VF was: spr︻〄 */(13);
               } else {
                  if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 48) {
                     axxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_uFE3B__u3004_/* $VF was: spr︻〄 */(9);
                  }

                  sprqrbaxx = axxxxx;
               }

               sprqrbaxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_u2339__u2109_/* $VF was: spr⌹℉ */(sprgaba.spr_u2594__u2102_/* $VF was: spr▔ℂ */(axxxxx, axxxxxx));
               int k2;
               if ((k2 = axxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_u2159__u00A7_/* $VF was: spr⅙§ */().spr_u2540_/* $VF was: spr╀ */()) == 5 || k2 == 6 || k2 == 8) {

                  axxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A7__u3004_/* $VF was: spr▧〄 */(sprmqja.spr_u2031_);
                  break label268;
               }

               axxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A7__u3004_/* $VF was: spr▧〄 */(sprmqjaxxx);
            }


         }

         sprvuba sprvuba;
         int l2 = (sprvuba = axxxxx.spr_u2550__u2109_/* $VF was: spr═℉ */()).spr_u2593__u00AC_/* $VF was: spr▓¬ */();
         sprwvn sprwvn = new sprwvn();
         int l = -1;
         spruba spruba;
         if (axxxxx.spr_u2528__u00B6_/* $VF was: spr┨¶ */()) {
            spruba = a.spr_u25A9__u00B6_/* $VF was: spr▩¶ */();
         } else {
            spruba = a.spr_u257C__u00A7_/* $VF was: spr╼§ */();
         }

         int i1 = 1;
         if (axxxxx.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u203C_ || axxxxx.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2510_) {
            int axxxxxxx;
            for (int i4 = axxxxxxx = 0; i4 < sprvuba.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); i4 = ++axxxxxxx) {
               if (sprvuba.spr_u258A__u2109_/* $VF was: spr▊℉ */(axxxxxxx) != null) {
                  if (i1 != 0
                     && (
                        spruba.spr_u2534_/* $VF was: spr┴ */(axxxxxxx).spr_u21C7__u2018_/* $VF was: spr⇇‘ */() == null
                           || spruba.spr_u2534_/* $VF was: spr┴ */(axxxxxxx).spr_u21C7__u2018_/* $VF was: spr⇇‘ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0
                     )) {
                     i1 = 0;
                  }

                  if (!sprwvn.contains(spruba.spr_u2534_/* $VF was: spr┴ */(axxxxxxx).spr_u00A9__u2018_/* $VF was: spr©‘ */()) && i1 != 0) {
                     sprwvn.add(spruba.spr_u2534_/* $VF was: spr┴ */(axxxxxxx).spr_u00A9__u2018_/* $VF was: spr©‘ */());
                  }
               }
            }

            if ((l2 = sprwvn.size()) == 0) {
               l2 = sprvuba.size();
            }

            sprwvn.clear();
            i1 = 1;
         }

         sprmqja[] asprmqja1 = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */()
            .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
            .spr_u233C__u2109_/* $VF was: spr⌼℉ */(sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */(), l2);
         int k1 = 0;
         if (axxxxx.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u201C_
            || axxxxx.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2502_
            || axxxxx.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2440_
            || axxxxx.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u250B_
            || axxxxx.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u00A9_
            || axxxxx.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_uFEFF__u2014_
            || axxxxx.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2242_
            || axxxxx.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2247_) {
            k1 = 1;
         }

         sprwvn sprwvnx = new sprwvn();

         int axxxxxxx;
         for (int j4 = axxxxxxx = 0; j4 < sprvuba.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j4 = ++axxxxxxx) {
            sprloba axxxxxxxx;
            if ((axxxxxxxx = sprvuba.spr_u258A__u2109_/* $VF was: spr▊℉ */(axxxxxxx)) != null) {
               if ((k1 == 0 || !axxxxx.spr_u257F__u00B6_/* $VF was: spr╿¶ */())
                  && (k1 != 0 || !axxxxx.spr_u257F__u00B6_/* $VF was: spr╿¶ */() || ax != 1)
                  && axxxxx.spr_u2583_/* $VF was: spr▃ */() != sprxaba.spr_u203C_
                  && axxxxx.spr_u2583_/* $VF was: spr▃ */() != sprxaba.spr_u2510_) {
                  label332: {
                     axxxxxxxx.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A7__u3004_/* $VF was: spr▧〄 */(sprmqjaFill);
                     if (axxxxx.spr_u253E__u2103_/* $VF was: spr┾℃ */()) {
                        axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqjaxx);
                        if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 8) {
                           sprqrbax = axxxxx;
                           spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */(), 3);
                           break label332;
                        }

                        if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 24) {
                           sprqrbax = axxxxx;
                           spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */(), 5);
                           break label332;
                        }

                        if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 32) {
                           sprqrbax = axxxxx;
                           spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */(), 7);
                           break label332;
                        }

                        if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 48) {
                           sprqrbax = axxxxx;
                           spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */(), 5);
                           break label332;
                        }
                     } else {
                        sprlmba sprlmbax;
                        if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() >= 9 && sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 16) {
                           sprlmbax = sprlmba;
                           axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */()
                              .spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, spr_u252B__u2109_/* $VF was: spr┫℉ */(axxx)));
                           spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */(), 1);
                        } else if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() == 33) {
                           sprlmbax = sprlmba;
                           sprmqja sprmqjaxxxx = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqjax, 0.925);
                           axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqjaxxxx);
                           spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */(), 1);
                        } else {
                           if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() == 34) {
                              sprmqja sprmqjaxxxx = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u3180__u2103_/* $VF was: sprㆀ℃ */(sprmqjaxx, 0.5);
                              sprmqjaxxxx = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, sprmqjaxxxx);
                              axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqjaxxxx);
                              spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */(), 1);
                           }

                           sprlmbax = sprlmba;
                        }

                        if (sprlmbax.spr_u222E__u2026_/* $VF was: spr∮… */() >= 35 && sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 40) {
                           int i3 = sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() - 34;
                           sprmqja sprmqjaxxxxx = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */()
                              .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
                              .spr_u2532__u2109_/* $VF was: spr┲℉ */(new StringBuilder().insert(0, "accent").append(i3).toString());
                           sprmqjaxxxxx = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u3180__u2103_/* $VF was: sprㆀ℃ */(sprmqjaxxxxx, 0.5);
                           sprmqjaxxxxx = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, sprmqjaxxxxx);
                           axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqjaxxxxx);
                           spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */(), 1);
                        }
                     }

                     sprqrbax = axxxxx;
                  }

                  if (sprqrbax.spr_u253E__u2103_/* $VF was: spr┾℃ */()) {
                     axxxxxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqjaxxx);
                     sprloba sprlobax;
                     if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 8) {
                        sprlobax = axxxxxxxx;
                        axxxxxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_uFE3B__u3004_/* $VF was: spr︻〄 */(7);
                     } else if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 24) {
                        sprlobax = axxxxxxxx;
                        axxxxxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_uFE3B__u3004_/* $VF was: spr︻〄 */(9);
                     } else if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 32) {
                        sprlobax = axxxxxxxx;
                        axxxxxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_uFE3B__u3004_/* $VF was: spr︻〄 */(13);
                     } else {
                        if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 48) {
                           axxxxxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_uFE3B__u3004_/* $VF was: spr︻〄 */(9);
                        }

                        sprlobax = axxxxxxxx;
                     }

                     sprlobax.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_u2339__u2109_/* $VF was: spr⌹℉ */(sprgaba.spr_u2594__u2102_/* $VF was: spr▔ℂ */(axxxxx, axxxxxx));
                     int j3;
                     sprqrba sprqrbaxx;
                     if ((j3 = axxxxxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_u2159__u00A7_/* $VF was: spr⅙§ */().spr_u2540_/* $VF was: spr╀ */()) != 5 && j3 != 6 && j3 != 8) {
                        axxxxxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A7__u3004_/* $VF was: spr▧〄 */(sprmqjaxxx);
                        sprqrbaxx = axxxxx;
                     } else {
                        axxxxxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A7__u3004_/* $VF was: spr▧〄 */(sprmqja.spr_u2031_);
                        sprqrbaxx = axxxxx;
                     }

                     if (!Double.isNaN(
                           sprqrbaxx.spr_u2030__u00B6_/* $VF was: spr‰¶ */().spr_u252D__u00B6_/* $VF was: spr┭¶ */().spr_u253F__u00A7_/* $VF was: spr┿§ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                        )
                        && axxxxx.spr_u2030__u00B6_/* $VF was: spr‰¶ */().spr_u252D__u00B6_/* $VF was: spr┭¶ */().spr_u253F__u00A7_/* $VF was: spr┿§ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() > 0.0) {
                        axxxxxxxx.spr_u2030__u00B6_/* $VF was: spr‰¶ */()
                           .spr_u252D__u00B6_/* $VF was: spr┭¶ */()
                           .spr_u253F__u00A7_/* $VF was: spr┿§ */()
                           .spr_u2516__u00AC_/* $VF was: spr┖¬ */(
                              (float)axxxxx.spr_u2030__u00B6_/* $VF was: spr‰¶ */().spr_u252D__u00B6_/* $VF was: spr┭¶ */().spr_u253F__u00A7_/* $VF was: spr┿§ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                           );
                     }
                  }
               } else {
                  sprmqja sprmqjaxxxx;
                  sprmqja sprmqjaxxxxx;
                  sprmqja sprmqjaxxxxxxx;
                  if (axxxxx.spr_u2583_/* $VF was: spr▃ */() != sprxaba.spr_u203C_ && axxxxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2510_) {
                     sprmqjaxxxx = asprmqja1[axxxxxxx];
                     sprmqjaxxxxxxx = sprmqjaxxxxx = asprmqja1[axxxxxxx];
                  } else {
                     if (i1 != 0
                        && (
                           spruba.spr_u2534_/* $VF was: spr┴ */(axxxxxxx).spr_u21C7__u2018_/* $VF was: spr⇇‘ */() == null
                              || spruba.spr_u2534_/* $VF was: spr┴ */(axxxxxxx).spr_u21C7__u2018_/* $VF was: spr⇇‘ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0
                        )) {
                        i1 = 0;
                     }

                     sprmqja[] asprmqja2;
                     if (!sprwvn.contains(spruba.spr_u2534_/* $VF was: spr┴ */(axxxxxxx).spr_u00A9__u2018_/* $VF was: spr©‘ */()) && i1 != 0) {
                        asprmqja2 = asprmqja1;
                        l++;
                        sprwvn.add(spruba.spr_u2534_/* $VF was: spr┴ */(axxxxxxx).spr_u00A9__u2018_/* $VF was: spr©‘ */());
                     } else {
                        if (i1 == 0) {
                           l++;
                        }

                        asprmqja2 = asprmqja1;
                     }

                     sprmqjaxxxx = asprmqja2[l];
                     sprmqjaxxxxxxx = sprmqjaxxxxx = asprmqja1[l];
                  }

                  sprmqja sprmqjaxxxxxx = sprmqjaxxxxxxx;
                  sprwvn axxxxxxxxx;
                  sprwvn sprwvnxx = axxxxxxxxx = new sprwvn();
                  sprloba sprlobax = axxxxxxxx;
                  sprwvnxx.add(axxxxxxxx);

                  while (
                     sprlobax.spr_u25D0__u2026_/* $VF was: spr◐… */() != null
                        && (axxxxx.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u203C_ || axxxxx.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2510_)
                  ) {
                     axxxxxxxx = (sprloba)axxxxxxxx.spr_u25D0__u2026_/* $VF was: spr◐… */();
                     sprlobax = axxxxxxxx;
                     axxxxxxxxx.add(axxxxxxxx);
                  }

                  int axxxxxxxxxx;
                  for (int k4 = axxxxxxxxxx = 0; k4 < axxxxxxxxx.size(); k4 = ++axxxxxxxxxx) {
                     axxxxxxxx = (sprloba)axxxxxxxxx.get(axxxxxxxxxx);
                     if (!sprwvnx.contains(axxxxxxxx)) {
                        sprwvnx.add(axxxxxxxx);
                        if (axxxxxxxx.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u203C__u2026_/* $VF was: spr‼… */() == sprmqja.spr_u2031_) {
                           axxxxxxxx.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A7__u3004_/* $VF was: spr▧〄 */(sprmqjaxxxx);
                        }

                        label358: {
                           if (axxxxx.spr_u253E__u2103_/* $VF was: spr┾℃ */()) {
                              axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqjaxxxxx);
                              if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 8) {

                                 spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */(), 3);
                                 break label358;
                              }

                              if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 24) {

                                 spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */(), 5);
                                 break label358;
                              }

                              if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 32) {

                                 spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */(), 7);
                                 break label358;
                              }

                              if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 48) {

                                 spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */(), 5);
                                 break label358;
                              }
                           } else {
                              sprlmba sprlmbax;
                              if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() >= 9 && sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 16) {
                                 sprlmbax = sprlmba;
                                 axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */()
                                    .spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, spr_u252B__u2109_/* $VF was: spr┫℉ */(axxx)));
                                 spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */(), 1);
                              } else if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() == 33) {
                                 sprlmbax = sprlmba;
                                 sprmqjaxxxxxxx = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */()
                                    .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
                                    .spr_u2328__u2109_/* $VF was: spr⌨℉ */(sprmqjax, 0.925);
                                 sprmqjaxxxxxxx = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, sprmqjaxxxxxxx);
                                 axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqjaxxxxxxx);
                                 spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */(), 1);
                              } else {
                                 if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() == 34) {
                                    sprmqjaxxxxxxx = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */()
                                       .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
                                       .spr_u3180__u2103_/* $VF was: sprㆀ℃ */(sprmqjaxx, 0.5);
                                    sprmqjaxxxxxxx = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, sprmqjaxxxxxxx);
                                    axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqjaxxxxxxx);
                                    spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */(), 1);
                                 }

                                 sprlmbax = sprlmba;
                              }

                              if (sprlmbax.spr_u222E__u2026_/* $VF was: spr∮… */() >= 35 && sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 40) {
                                 int k3 = sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() - 34;
                                 sprmqja axxxxxxxxxxx = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */()
                                    .spr_u2154__u2103_/* $VF was: spr⅔℃ */()
                                    .spr_u2532__u2109_/* $VF was: spr┲℉ */(new StringBuilder().insert(0, "accent").append(k3).toString());
                                 axxxxxxxxxxx = sprlmba.spr_u2507__u25A8_/* $VF was: spr┇▨ */().spr_u2154__u2103_/* $VF was: spr⅔℃ */().spr_u3180__u2103_/* $VF was: sprㆀ℃ */(axxxxxxxxxxx, 0.5);
                                 axxxxxxxxxxx = sprmqja.spr_u2020__u233E__uFEFF__u2014_/* $VF was: spr†⌾﻿— */(255, axxxxxxxxxxx);
                                 axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(axxxxxxxxxxx);
                                 spr_u2544__u2103_/* $VF was: spr╄℃ */(axxxxxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */(), 1);
                              }
                           }


                        }

                        if (axxxxx.spr_u253E__u2103_/* $VF was: spr┾℃ */()) {
                           axxxxxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2042__u3020_/* $VF was: spr⁂〠 */(sprmqjaxxxxxx);
                           sprloba sprlobaxx;
                           if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 8) {
                              sprlobaxx = axxxxxxxx;
                              axxxxxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_uFE3B__u3004_/* $VF was: spr︻〄 */(7);
                           } else if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 24) {
                              sprlobaxx = axxxxxxxx;
                              axxxxxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_uFE3B__u3004_/* $VF was: spr︻〄 */(9);
                           } else if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 32) {
                              sprlobaxx = axxxxxxxx;
                              axxxxxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_uFE3B__u3004_/* $VF was: spr︻〄 */(13);
                           } else {
                              if (sprlmba.spr_u222E__u2026_/* $VF was: spr∮… */() <= 48) {
                                 axxxxxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_uFE3B__u3004_/* $VF was: spr︻〄 */(9);
                              }

                              sprlobaxx = axxxxxxxx;
                           }

                           sprlobaxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_u2339__u2109_/* $VF was: spr⌹℉ */(sprgaba.spr_u2594__u2102_/* $VF was: spr▔ℂ */(axxxxx, axxxxxxx));
                           int l3;
                           if ((l3 = axxxxxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_u2159__u00A7_/* $VF was: spr⅙§ */().spr_u2540_/* $VF was: spr╀ */()) != 5 && l3 != 6 && l3 != 8) {
                              axxxxxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A7__u3004_/* $VF was: spr▧〄 */(sprmqjaxxxxxx);
                           } else {
                              axxxxxxxx.spr_u2019__u2109_/* $VF was: spr’℉ */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A7__u3004_/* $VF was: spr▧〄 */(sprmqja.spr_u2031_);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }


   private static void spr_u2544__u2103_/* $VF was: spr╄℃ */(sprsnba line, int width) {
      if (line.spr_u2584__u00B6_/* $VF was: spr▄¶ */() == sprpbba.spr_u2031_) {
         line.spr_u252A__u3004_/* $VF was: spr┪〄 */().spr_u2516__u00AC_/* $VF was: spr┖¬ */(width);
      }
   }

   private static boolean spr_u2547__u2103_/* $VF was: spr╇℃ */(sprxaba type) {
      return type == sprxaba.spr_u2031_ || type == sprxaba.spr_u21A1_;
   }

   private static sprdmba spr_u2022__u2109_/* $VF was: spr•℉ */(sprlmba c) {
      sprdmba a = c.spr_u2156__u3004_/* $VF was: spr⅖〄 */();
      sprdmba ax = c.spr_u222C__u3004_/* $VF was: spr∬〄 */();
      return a.spr_u2557__u00AC_/* $VF was: spr╗¬ */() && !ax.spr_u2557__u00AC_/* $VF was: spr╗¬ */() ? a : ax;
   }

   private static sprdmba spr_u2520__u2109_/* $VF was: spr┠℉ */(sprlmba c) {
      sprdmba a = c.spr_u2156__u3004_/* $VF was: spr⅖〄 */();
      sprdmba ax = c.spr_u222C__u3004_/* $VF was: spr∬〄 */();
      return a.spr_u2557__u00AC_/* $VF was: spr╗¬ */() && !ax.spr_u2557__u00AC_/* $VF was: spr╗¬ */() ? ax : a;
   }

   private static void spr_u2543__u2109_/* $VF was: spr╃℉ */(sprdmba axis) {
      axis.spr_u21C6_ = axis.spr_u00AC_;
      axis.spr_u250C_ = axis.spr_u2510__u00A9_/* $VF was: spr┐© */();
      axis.spr_u2327_ = axis.spr_u2551__u00A9_/* $VF was: spr║© */();
      axis.spr_u224B_ = axis.spr_u2154__u2026_/* $VF was: spr⅔… */();
      axis.spr_u00A9_ = axis.spr_u2505__u2026_/* $VF was: spr┅… */();
   }

   private static void spr_u00A9__u2109_/* $VF was: spr©℉ */(sprdmba axis, boolean isDisplayAxisSameAsBar) {
      sprlmba a = axis.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      if (axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u203C_ || axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u2026_) {
         isDisplayAxisSameAsBar = !isDisplayAxisSameAsBar;
      }

      if (isDisplayAxisSameAsBar && axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_uFEFF__u2014_) {
         axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u258D__u00B6_/* $VF was: spr▍¶ */(-90);
      }
   }

   private static void spr_u2542__u2109_/* $VF was: spr╂℉ */(sprdmba axis, boolean isDisplayAxisSameAsBar) {
      sprlmba a = axis.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      if (axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u203C_ || axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u2026_) {
         isDisplayAxisSameAsBar = !isDisplayAxisSameAsBar;
      }

      if (isDisplayAxisSameAsBar && axis.spr_u2449__u3004_/* $VF was: spr⑉〄 */().spr_u2046__u3004_/* $VF was: spr⁆〄 */()) {
         axis.spr_u2449__u3004_/* $VF was: spr⑉〄 */().spr_u258D__u00B6_/* $VF was: spr▍¶ */(90);
      }
   }

   private static void spr_u2121__u2103_/* $VF was: spr℡℃ */(sprdmba axis, sprdmba sameAxis) {
      axis.spr_u00AC_ = sameAxis.spr_u00AC_;
      axis.spr_u2524__u2026_/* $VF was: spr┤… */(sameAxis.spr_u2510__u00A9_/* $VF was: spr┐© */());
      axis.spr_u201C__u2018_/* $VF was: spr“‘ */(sameAxis.spr_u2551__u00A9_/* $VF was: spr║© */());
      axis.spr_u21A0__u2026_/* $VF was: spr↠… */(sameAxis.spr_u233B__u2018_/* $VF was: spr⌻‘ */());
      axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(sameAxis.spr_u2154__u2026_/* $VF was: spr⅔… */());
      axis.spr_u2120__u2026_/* $VF was: spr℠… */(sameAxis.spr_u215B__u2026_/* $VF was: spr⅛… */());
      axis.spr_u222D__u2026_/* $VF was: spr∭… */(sameAxis.spr_u2505__u2026_/* $VF was: spr┅… */());
   }


   private static boolean spr_uFE3C__u2109_/* $VF was: spr︼℉ */(sprlmba c) {
      int a;
      for (int var10000 = a = 0; var10000 < c.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); var10000 = ++a) {
         sprxja ax;
         if ((ax = c.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2534_/* $VF was: spr┴ */(a)).spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2020_
            || ax.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u222B_
            || ax.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_uFE3B_) {
            return false;
         }
      }

      for (int var4 = a = 0; var4 < c.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2593__u00AC_/* $VF was: spr▓¬ */(); var4 = ++a) {
         if (c.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2534_/* $VF was: spr┴ */(a).spr_u2528__u00B6_/* $VF was: spr┨¶ */()) {
            return true;
         }
      }

      return false;
   }

   private static void spr_u21C7__u2103_/* $VF was: spr⇇℃ */(spryba x2, spryba x1) {
      if (!x2.spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
         x2.spr_u3181__u2026_/* $VF was: sprㆁ… */(x1.spr_u215A__u00B6_/* $VF was: spr⅚¶ */());
         x2.spr_u3004__u2026_/* $VF was: spr〄… */(x1.spr_u25A5__u2026_/* $VF was: spr▥… */());
         x2.spr_u2502__u2026_/* $VF was: spr│… */(x1.spr_u2541__u2026_/* $VF was: spr╁… */());
         if (!x1.spr_u2541__u2026_/* $VF was: spr╁… */()) {
            x2.spr_u2583__u2026_/* $VF was: spr▃… */(x1.spr_u203C__u2018_/* $VF was: spr‼‘ */());
         }

         x2.spr_u21A0__u2026_/* $VF was: spr↠… */(x1.spr_u233B__u2018_/* $VF was: spr⌻‘ */());
         x2.spr_u2120__u2026_/* $VF was: spr℠… */(x1.spr_u215B__u2026_/* $VF was: spr⅛… */());
         x2.spr_u2022__u2026_/* $VF was: spr•… */(x1.spr_u2592__u2026_/* $VF was: spr▒… */());
         if (!x1.spr_u2592__u2026_/* $VF was: spr▒… */()) {
            x2.spr_u2021__u2018_/* $VF was: spr‡‘ */(x1.spr_u2154__u2026_/* $VF was: spr⅔… */());
         }

         x2.spr_u201D__u2018_/* $VF was: spr”‘ */(x1.spr_u2326__u2026_/* $VF was: spr⌦… */());
         if (!x1.spr_u2326__u2026_/* $VF was: spr⌦… */()) {
            x2.spr_u222D__u2026_/* $VF was: spr∭… */(x1.spr_u2505__u2026_/* $VF was: spr┅… */());
         }

         x2.spr_u322D__u20DF__u2026_/* $VF was: spr㈭⃟… */(x1.spr_u244A__u2026_/* $VF was: spr⑊… */());
         if (!x1.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
            x2.spr_u2524__u2026_/* $VF was: spr┤… */(x1.spr_u2510__u00A9_/* $VF was: spr┐© */());
         }

         x2.spr_u2529__u2026_/* $VF was: spr┩… */(x1.spr_u2510__u2026_/* $VF was: spr┐… */());
         if (!x1.spr_u2510__u2026_/* $VF was: spr┐… */()) {
            x2.spr_u201C__u2018_/* $VF was: spr“‘ */(x1.spr_u2551__u00A9_/* $VF was: spr║© */());
         }
      }
   }

   private static void spr_u2247__u2109_/* $VF was: spr≇℉ */(sprlmba chart, sprpeja[] plotArea) {
      int a = plotArea[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - chart.spr_u2042_;
      int ax = chart.spr_u2042_ + chart.spr_u00B6_ - plotArea[0].spr_u2109__u2513_/* $VF was: spr℉┓ */();
      int axx = plotArea[0].spr_u3181_() - chart.spr_u244A_;
      int axxx = chart.spr_u244A_ + chart.spr_u21A1_ - plotArea[0].spr_u2518__u250A_/* $VF was: spr┘┊ */();
      if (chart.spr_u2042_ < 0) {
         plotArea[chart.spr_u2042_ = 0].spr_u253E__u2122_/* $VF was: spr┾™ */(a);
      }

      if (chart.spr_u00B6_ > chart.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
         chart.spr_u00B6_ = chart.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      }

      int axxxx = chart.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - ax;
      if (plotArea[0].spr_u2109__u2513_/* $VF was: spr℉┓ */() > axxxx) {
         plotArea[0].spr_u2504__u00A7_/* $VF was: spr┄§ */(axxxx - plotArea[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
      }

      if (chart.spr_u244A_ < 0) {
         chart.spr_u244A_ = 0;
         int axxxxx = plotArea[0].spr_u2518__u250A_/* $VF was: spr┘┊ */();
         plotArea[0].spr_u2122__u00A7_/* $VF was: spr™§ */(axx);
         plotArea[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(axxxxx - plotArea[0].spr_u3181_());
      }

      if (chart.spr_u21A1_ > chart.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
         chart.spr_u21A1_ = chart.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      }

      int axxxxx = chart.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - axxx;
      if (plotArea[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > axxxxx) {
         plotArea[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(axxxxx - plotArea[0].spr_u3181_());
      }
   }

   private static void spr_u25A2__u2103_/* $VF was: spr▢℃ */(sprlmba c) {
      int a;
      for (int var10000 = a = 0; var10000 < c.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u203B__u2109_/* $VF was: spr※℉ */().size(); var10000 = a) {
         sprnka ax = (sprnka)c.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u203B__u2109_/* $VF was: spr※℉ */().get(a);
         sprfnba axx = new sprfnba(null, ax.spr_u00A9__u2018_/* $VF was: spr©‘ */());
         axx.spr_u2557__u00B6_/* $VF was: spr╗¶ */(ax.spr_u257C__u00B6_/* $VF was: spr╼¶ */());
         axx.spr_u00A9__u2026_/* $VF was: spr©… */(ax.spr_u2440__u2018_/* $VF was: spr⑀‘ */());
         axx.spr_u2589__u2026_/* $VF was: spr▉… */(ax.spr_u2546__u2026_/* $VF was: spr╆… */());
         axx.spr_u233E__u2026_/* $VF was: spr⌾… */(ax.spr_u2591__u2026_/* $VF was: spr░… */());
         sprumba var7 = c.spr_u2026__u3004_/* $VF was: spr…〄 */();
         a++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(var7.spr_u2536__u2109_/* $VF was: spr┶℉ */(), axx);
      }

      c.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u203B__u2109_/* $VF was: spr※℉ */().clear();

      for (int var8 = a = 0; var8 < c.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u258B__u2103_/* $VF was: spr▋℃ */().size(); var8 = a) {
         sprnka ax = (sprnka)c.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u258B__u2103_/* $VF was: spr▋℃ */().get(a);
         sprfnba var6 = new sprfnba(null, ax.spr_u00A9__u2018_/* $VF was: spr©‘ */());
         var6.spr_u2557__u00B6_/* $VF was: spr╗¶ */(ax.spr_u257C__u00B6_/* $VF was: spr╼¶ */());
         var6.spr_u00A9__u2026_/* $VF was: spr©… */(ax.spr_u2440__u2018_/* $VF was: spr⑀‘ */());
         var6.spr_u2589__u2026_/* $VF was: spr▉… */(ax.spr_u2546__u2026_/* $VF was: spr╆… */());
         var6.spr_u233E__u2026_/* $VF was: spr⌾… */(ax.spr_u2591__u2026_/* $VF was: spr░… */());
         sprumba var9 = c.spr_u2026__u3004_/* $VF was: spr…〄 */();
         a++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(var9.spr_u203B__u2109_/* $VF was: spr※℉ */(), var6);
      }
   }

   private static void spr_u250E__u2102_/* $VF was: spr┎ℂ */(sprdmba axis, sprpeja[] rect, boolean isDisplayAxisSameAsBar, sprlfja titleSizeIn) {
      sprlfja a = new sprlfja(titleSizeIn.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), titleSizeIn.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      sprlmba ax = axis.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      if (axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u203C_ || axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u2026_) {
         isDisplayAxisSameAsBar = !isDisplayAxisSameAsBar;
      }

      sprdmba var10000;
      if (isDisplayAxisSameAsBar) {
         if (axis.spr_u2023_) {
            var10000 = axis;
            axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u253E__u2122_/* $VF was: spr┾™ */(rect[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
            rect[0].spr_u253E__u2122_/* $VF was: spr┾™ */(rect[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + a.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + spr_u2031_);
            rect[0].spr_u2504__u00A7_/* $VF was: spr┄§ */(rect[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() - (a.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + spr_u2031_));
         } else {
            var10000 = axis;
            axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */()
               .spr_u2503__u2109_/* $VF was: spr┃℉ */()
               .spr_u00AE_
               .spr_u253E__u2122_/* $VF was: spr┾™ */(rect[0].spr_u2109__u2513_/* $VF was: spr℉┓ */() - a.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
            rect[0].spr_u2504__u00A7_/* $VF was: spr┄§ */(rect[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() - (a.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + spr_u2031_));
         }
      } else if (axis.spr_u2023_) {
         axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */()
            .spr_u2503__u2109_/* $VF was: spr┃℉ */()
            .spr_u00AE_
            .spr_u2122__u00A7_/* $VF was: spr™§ */(rect[0].spr_u2518__u250A_/* $VF was: spr┘┊ */() - a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
         var10000 = axis;
         rect[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(rect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + spr_u2031_));
      } else {
         axis.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u2122__u00A7_/* $VF was: spr™§ */(rect[0].spr_u3181_());
         var10000 = axis;
         rect[0].spr_u2122__u00A7_/* $VF was: spr™§ */(rect[0].spr_u3181_() + a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + spr_u2031_);
         rect[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(rect[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + spr_u2031_));
      }

      var10000.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u25D1__u232E__uFEFF__u2014_/* $VF was: spr◑⌮﻿— */(a);
   }

   private static void spr_u2522__u2103_/* $VF was: spr┢℃ */(sprxuba entry, sprxlba entries, int startIndex) {
      if (entries.spr_u2557__u3004_/* $VF was: spr╗〄 */() == 0) {
         entries.spr_u2521__u3004_/* $VF was: spr┡〄 */(entry);
         return;
      }
      int inserted = 0;
      for (int i = startIndex; i < entries.spr_u2557__u3004_/* $VF was: spr╗〄 */(); i++) {
         if (entries.spr_u2534_/* $VF was: spr┴ */(i).spr_u2544__u00B6_/* $VF was: spr╄¶ */()
               > entry.spr_u2544__u00B6_/* $VF was: spr╄¶ */()) {
            entries.spr_u3027__u2109_/* $VF was: spr〧℉ */(i, entry);
            inserted = 1;
            break;
         }
      }
      if (inserted == 0) {
         entries.spr_u2521__u3004_/* $VF was: spr┡〄 */(entry);
      }
   }


   private static void spr_u21C6__u2102_/* $VF was: spr⇆ℂ */(sprdmba labelAxis, sprdmba otherAxis, sprumba nSeries, sprlmba chart) {
      sprxaba a;
      if ((a = nSeries.spr_u2519__u2109_/* $VF was: spr┙℉ */(0).spr_u258D__u2103_/* $VF was: spr▍℃ */()) == sprxaba.spr_u2046_ && labelAxis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u2026_) {
         labelAxis.spr_u2339_ = 2;
      } else {
         switch (sprjvba.spr_u2026_[labelAxis.spr_u2512__u2026_/* $VF was: spr┒… */().ordinal()]) {
            case 1:
               labelAxis.spr_u2339_ = 0;
               return;
            case 2:
               labelAxis.spr_u2339_ = 1;
               if (otherAxis.spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                  labelAxis.spr_u2339_ = 2;
                  return;
               }
               break;
            case 3:
               labelAxis.spr_u2339_ = 2;
               if (otherAxis.spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                  labelAxis.spr_u2339_ = 1;
                  return;
               }
               break;
            case 4:
               labelAxis.spr_u2339_ = 3;
               sprdmba var10000;
               if (otherAxis.spr_u254B__u2026_/* $VF was: spr╋… */() == sprxjba.spr_u203C_) {
                  if (!otherAxis.spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                     labelAxis.spr_u2339_ = 2;
                     var10000 = otherAxis;
                  } else {
                     labelAxis.spr_u2339_ = 1;
                     var10000 = otherAxis;
                  }
               } else {
                  label150: {
                     if (otherAxis.spr_u254B__u2026_/* $VF was: spr╋… */() == sprxjba.spr_u201D_) {
                        if (otherAxis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u203C_ || otherAxis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u2026_) {
                           if (a == sprxaba.spr_u2504_) {
                              var10000 = otherAxis;
                              otherAxis.spr_u224B__u2026_/* $VF was: spr≋… */(otherAxis.spr_u2551__u00A9_/* $VF was: spr║© */());
                           } else {
                              var10000 = otherAxis;
                              otherAxis.spr_u224B__u2026_/* $VF was: spr≋… */(0.0);
                           }
                           break label150;
                        }

                        if (otherAxis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u00B6_ || otherAxis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u2020_) {
                           if (a == sprxaba.spr_u2013_ || a == sprxaba.spr_u21A1_) {
                              var10000 = otherAxis;
                              otherAxis.spr_u224B__u2026_/* $VF was: spr≋… */(0.0);
                              break label150;
                           }

                           otherAxis.spr_u224B__u2026_/* $VF was: spr≋… */(otherAxis.spr_u2551__u00A9_/* $VF was: spr║© */());
                        }
                     }

                     var10000 = otherAxis;
                  }
               }

               if (var10000.spr_u254B__u2026_/* $VF was: spr╋… */() == sprxjba.spr_u2026_) {
                  if (otherAxis.spr_u25A5__u2026_/* $VF was: spr▥… */() != sproaba.spr_u2031_
                     && (otherAxis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u00B6_ || otherAxis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u2020_)
                     && nSeries.spr_u2519__u2109_/* $VF was: spr┙℉ */(0).spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u21A1_
                     && nSeries.spr_u2519__u2109_/* $VF was: spr┙℉ */(0).spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2013_) {
                     int ax = spr_u251A__u2102_/* $VF was: spr┚ℂ */(nSeries.spr_u222C__u2109_/* $VF was: spr∬℉ */());
                     if (otherAxis.spr_u215A__u00B6_/* $VF was: spr⅚¶ */() || chart.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
                        ax++;
                     }

                     int axx = 1;
                     if (ax <= axx) {
                        ax = 2;
                     }

                     double axxx = otherAxis.spr_u246B__u2026_/* $VF was: spr⑫… */();
                     if (otherAxis.spr_u254B__u2026_/* $VF was: spr╋… */() == sprxjba.spr_u203C_) {
                        axxx = ax;
                     }

                     if (axxx > ax) {
                        axxx = ax;
                        var10000 = otherAxis;
                     } else {
                        if (axxx < axx) {
                           axxx = axx;
                        }

                        var10000 = otherAxis;
                     }

                     if (!var10000.spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                        if (axxx == axx) {
                           labelAxis.spr_u2339_ = 1;
                           return;
                        }
                     } else if (axxx == axx) {
                        labelAxis.spr_u2339_ = 2;
                        return;
                     }
                  } else {
                     double ax = otherAxis.spr_u2551__u00A9_/* $VF was: spr║© */();
                     if (otherAxis.spr_u246B__u2026_/* $VF was: spr⑫… */() <= ax || Double.isNaN(otherAxis.spr_u246B__u2026_/* $VF was: spr⑫… */())) {
                        if (!otherAxis.spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                           labelAxis.spr_u2339_ = 1;
                           return;
                        }

                        labelAxis.spr_u2339_ = 2;
                     }
                  }
               }
         }
      }
   }


   private static boolean spr_u253D__u2102_/* $VF was: spr┽ℂ */(sprlmba c, sprvz primarySeries, sprvz secondarySeries) {
      if (secondarySeries.size() > 0 && primarySeries.size() > 0) {
         sprdmba a = c.spr_u2156__u3004_/* $VF was: spr⅖〄 */();
         sprdmba ax = c.spr_u222C__u3004_/* $VF was: spr∬〄 */();
         sprqrba axx = (sprqrba)primarySeries.spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
         sprqrba axxx = (sprqrba)secondarySeries.spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
         if (axx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_uFE34_
            && axx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u21AE_
            && axx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2507_
            && axx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2013_) {
            if (axx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u233A_
               && axx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u232E_
               && axx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222E_) {
               if (axx.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2020_) {
                  if (axxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2020_) {
                     return false;
                  }
               } else {
                  if (axx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222B_) {
                     return false;
                  }

                  if (axxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2020_) {
                     return true;
                  }
               }
            } else if (axxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u233A_
               && axxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u232E_
               && axxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u222E_) {
               return false;
            }
         } else if (axxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_uFE34_
            && axxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u21AE_
            && axxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2507_
            && axxx.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2013_) {
            return false;
         }

         return !a.spr_u2557__u00AC_/* $VF was: spr╗¬ */() || !ax.spr_u2557__u00AC_/* $VF was: spr╗¬ */();
      } else {
         return false;
      }
   }

   private static void spr_u3020__u2102_/* $VF was: spr〠ℂ */(sprdmba axis, boolean isDisplayAxisSameAsBar) {
      sprdmba a;
      if ((a = sprquba.spr_u2327__u2109_/* $VF was: spr⌧℉ */(axis)) != null) {
         sprdmba var10000;
         if (a.spr_u254B__u2026_/* $VF was: spr╋… */() != sprxjba.spr_u203C_ || a.spr_u2022__u2018_/* $VF was: spr•‘ */()) {
            if (a.spr_u254B__u2026_/* $VF was: spr╋… */() != sprxjba.spr_u203C_ && a.spr_u2022__u2018_/* $VF was: spr•‘ */()) {
               if (!isDisplayAxisSameAsBar) {
                  if (axis.spr_u258F__u3004_/* $VF was: spr▏〄 */()) {
                     axis.spr_u2327__u3004_/* $VF was: spr⌧〄 */(sprsdba.spr_u2031_);
                     var10000 = axis;
                  } else {
                     axis.spr_u2327__u3004_/* $VF was: spr⌧〄 */(sprsdba.spr_u201C_);
                     var10000 = axis;
                  }
               } else if (axis.spr_u258F__u3004_/* $VF was: spr▏〄 */()) {
                  axis.spr_u2327__u3004_/* $VF was: spr⌧〄 */(sprsdba.spr_u201C_);
                  var10000 = axis;
               } else {
                  axis.spr_u2327__u3004_/* $VF was: spr⌧〄 */(sprsdba.spr_u2031_);
                  var10000 = axis;
               }
            } else if (!isDisplayAxisSameAsBar) {
               if (axis.spr_u258F__u3004_/* $VF was: spr▏〄 */()) {
                  axis.spr_u2327__u3004_/* $VF was: spr⌧〄 */(sprsdba.spr_u2020_);
                  var10000 = axis;
               } else {
                  axis.spr_u2327__u3004_/* $VF was: spr⌧〄 */(sprsdba.spr_u201D_);
                  var10000 = axis;
               }
            } else if (axis.spr_u258F__u3004_/* $VF was: spr▏〄 */()) {
               axis.spr_u2327__u3004_/* $VF was: spr⌧〄 */(sprsdba.spr_u201D_);
               var10000 = axis;
            } else {
               axis.spr_u2327__u3004_/* $VF was: spr⌧〄 */(sprsdba.spr_u2020_);
               var10000 = axis;
            }
         } else if (!isDisplayAxisSameAsBar) {
            if (axis.spr_u258F__u3004_/* $VF was: spr▏〄 */()) {
               var10000 = axis;
               axis.spr_u2327__u3004_/* $VF was: spr⌧〄 */(sprsdba.spr_u2031_);
            } else {
               var10000 = axis;
               axis.spr_u2327__u3004_/* $VF was: spr⌧〄 */(sprsdba.spr_u201C_);
            }
         } else if (axis.spr_u258F__u3004_/* $VF was: spr▏〄 */()) {
            axis.spr_u2327__u3004_/* $VF was: spr⌧〄 */(sprsdba.spr_u201C_);
            var10000 = axis;
         } else {
            axis.spr_u2327__u3004_/* $VF was: spr⌧〄 */(sprsdba.spr_u2031_);
            var10000 = axis;
         }

         if (var10000.spr_u2512__u2026_/* $VF was: spr┒… */() == sprhhba.spr_u2031_) {
            switch (sprjvba.spr_u2031_[axis.spr_u2585__u2109_/* $VF was: spr▅℉ */().ordinal()]) {
               case 1:
                  axis.spr_u2327__u3004_/* $VF was: spr⌧〄 */(sprsdba.spr_u2031_);
                  return;
               case 2:
                  axis.spr_u2327__u3004_/* $VF was: spr⌧〄 */(sprsdba.spr_u2020_);
                  return;
               case 3:
                  axis.spr_u2327__u3004_/* $VF was: spr⌧〄 */(sprsdba.spr_u201C_);
                  return;
               case 4:
                  axis.spr_u2327__u3004_/* $VF was: spr⌧〄 */(sprsdba.spr_u201D_);
            }
         }
      }
   }

   private static void spr_u2539__u2109_/* $VF was: spr┹℉ */(sprlmba chart, boolean primaryAxisIsDisplayAxisSameAsBar, boolean secondaryAxisIsDisplayAxisSameAsBar) {
      spr_u3020__u2102_/* $VF was: spr〠ℂ */(chart.spr_u2247__u3004_/* $VF was: spr≇〄 */(), (boolean)primaryAxisIsDisplayAxisSameAsBar);
      spr_u3020__u2102_/* $VF was: spr〠ℂ */(chart.spr_u222B__u3004_/* $VF was: spr∫〄 */(), (boolean)secondaryAxisIsDisplayAxisSameAsBar);
      spr_u3020__u2102_/* $VF was: spr〠ℂ */(chart.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), (boolean)primaryAxisIsDisplayAxisSameAsBar);
      spr_u3020__u2102_/* $VF was: spr〠ℂ */(chart.spr_u222C__u3004_/* $VF was: spr∬〄 */(), (boolean)secondaryAxisIsDisplayAxisSameAsBar);
   }


   private static boolean spr_u215D__u2103_/* $VF was: spr⅝℃ */(String format) {
      String var1;
      return format == null
         ? false
         : (var1 = format.toLowerCase()).indexOf("y") != -1
            || var1.indexOf("d") != -1
            || var1.indexOf("m") != -1 && var1.indexOf("h") == -1 && var1.indexOf("s") == -1;
   }

   private static boolean spr_u2501__u2109_/* $VF was: spr━℉ */(sprdmba axis) {
      if (axis.spr_u25A5__u2026_/* $VF was: spr▥… */() != sproaba.spr_u203C_) {
         return axis.spr_u25A5__u2026_/* $VF was: spr▥… */() == sproaba.spr_u2031_;
      }
      sprlmba chart = axis.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      sprwvn entries;
      sprwvn[] alternate;
      if (axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u00B6_) {
         entries = chart.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u258B__u2103_/* $VF was: spr▋℃ */();
         alternate = chart.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2020__u2109_/* $VF was: spr†℉ */();
      } else {
         entries = chart.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u203B__u2109_/* $VF was: spr※℉ */();
         alternate = chart.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u232E__u2109_/* $VF was: spr⌮℉ */();
      }
      if (alternate != null) return false;
      if (entries.size() > 0) {
         sprfnba first = (sprfnba) entries.get(0);
         if (first.spr_u2440__u2018_/* $VF was: spr⑀‘ */()
               && spr_u215D__u2103_/* $VF was: spr⅝℃ */(first.spr_u2591__u2026_/* $VF was: spr░… */())) {
            int accepted = 1;
            int index = 0;
            while (index < entries.size()) {
               sprfnba item = (sprfnba) entries.get(index);
               if (!item.spr_u2546__u2026_/* $VF was: spr╆… */()) {
                  int missing = 0;
                  if (item.spr_u00A9__u2018_/* $VF was: spr©‘ */() == null) missing = 1;
                  if (item.spr_u00A9__u2018_/* $VF was: spr©‘ */().equals("")) missing = 1;
                  if (missing != 0) {
                     accepted = 0;
                     break;
                  }
                  int recognized = 0;
                  switch (Integer.parseInt(String.valueOf(
                        sprvfia.spr_u2547__u222F__uFEFF__u2014_/* $VF was: spr╇∯﻿— */(
                           sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(item.spr_u00A9__u2018_/* $VF was: spr©‘ */()))))) {
                     case 3:
                     case 9:
                     case 14:
                     case 16:
                        recognized = 1;
                  }
                  if (recognized == 0) {
                     accepted = 0;
                     break;
                  }
               }
               index++;
            }
            if (accepted != 0) return true;
         }
      }
      return false;
   }


   private static void spr_u25A7__u2102_/* $VF was: spr▧ℂ */(sprlmba chart) {
      Iterator a = chart.spr_u2026__u3004_/* $VF was: spr…〄 */().iterator();

      while (a.hasNext()) {
         sprqrba ax;
         if ((ax = (sprqrba)a.next()).spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u2013_ && ax.spr_u258D__u2103_/* $VF was: spr▍℃ */() != sprxaba.spr_u21A1_) {
            ax.spr_u2523__u2103_/* $VF was: spr┣℃ */().spr_uFE34__u2018_/* $VF was: spr︴‘ */(spryaba.spr_u2020_);
         }

         switch (sprjvba.spr_u203C_[ax.spr_u258D__u2103_/* $VF was: spr▍℃ */().ordinal()]) {
            case 6:
            case 11:
            case 14:
               if (ax.spr_u2509__u2103_/* $VF was: spr┉℃ */()) {
                  ax.spr_u2510__u00B6_/* $VF was: spr┐¶ */(true);
               }

               chart.spr_u2511__u2026_/* $VF was: spr┑… */(false);
               if (ax.spr_u2517__u2103_/* $VF was: spr┗℃ */() == sprpiba.spr_u201D_) {
                  chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u251B__u00A9_/* $VF was: spr┛© */(false);
                  chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2511__u00A7_/* $VF was: spr┑§ */("");
                  chart.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u251B__u00A9_/* $VF was: spr┛© */(false);
                  chart.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2511__u00A7_/* $VF was: spr┑§ */("");
                  chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2543__u3004_/* $VF was: spr╃〄 */().spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u00B6_);
                  chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u322D__u20DF__u3004_/* $VF was: spr㈭⃟〄 */().spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u00B6_);
                  chart.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2543__u3004_/* $VF was: spr╃〄 */().spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u00B6_);
                  chart.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u322D__u20DF__u3004_/* $VF was: spr㈭⃟〄 */().spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u00B6_);
               } else {
                  chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u251B__u00A9_/* $VF was: spr┛© */(false);
                  chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2511__u00A7_/* $VF was: spr┑§ */("");
                  chart.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u251B__u00A9_/* $VF was: spr┛© */(false);
                  chart.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2511__u00A7_/* $VF was: spr┑§ */("");
                  chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2543__u3004_/* $VF was: spr╃〄 */().spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u00B6_);
                  chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u322D__u20DF__u3004_/* $VF was: spr㈭⃟〄 */().spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u00B6_);
                  chart.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u2543__u3004_/* $VF was: spr╃〄 */().spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u00B6_);
                  chart.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u322D__u20DF__u3004_/* $VF was: spr㈭⃟〄 */().spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u00B6_);
               }
               break;
            case 26:
               if (ax.spr_u2517__u2103_/* $VF was: spr┗℃ */() == sprpiba.spr_u201D_) {
                  chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u3181__u2026_/* $VF was: sprㆁ… */(false);
               } else {
                  chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u3181__u2026_/* $VF was: sprㆁ… */(false);
               }
               break;
            case 31:
            case 33:
               chart.spr_u2511__u2026_/* $VF was: spr┑… */(false);
               if (ax.spr_u2517__u2103_/* $VF was: spr┗℃ */() == sprpiba.spr_u201D_) {
                  chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u3004__u2026_/* $VF was: spr〄… */(sproaba.spr_u2020_);
                  chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2511__u00A7_/* $VF was: spr┑§ */("");
                  chart.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2511__u00A7_/* $VF was: spr┑§ */("");
                  chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2543__u3004_/* $VF was: spr╃〄 */().spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u00B6_);
                  chart.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u322D__u20DF__u3004_/* $VF was: spr㈭⃟〄 */().spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u00B6_);
               } else {
                  chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u3004__u2026_/* $VF was: spr〄… */(sproaba.spr_u2020_);
                  chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2511__u00A7_/* $VF was: spr┑§ */("");
                  chart.spr_u222C__u3004_/* $VF was: spr∬〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2511__u00A7_/* $VF was: spr┑§ */("");
                  chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u2543__u3004_/* $VF was: spr╃〄 */().spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u00B6_);
                  chart.spr_u222B__u3004_/* $VF was: spr∫〄 */().spr_u322D__u20DF__u3004_/* $VF was: spr㈭⃟〄 */().spr_u2531__u00B6_/* $VF was: spr┱¶ */(sprpbba.spr_u00B6_);
               }
         }
      }
   }

   private static sprmqja spr_u252B__u2109_/* $VF was: spr┫℉ */(sprmqja color) {
      sprdtba a = new sprdtba("r", color.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */());
      sprdtba ax = new sprdtba("g", color.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */());
      sprdtba axx = new sprdtba("b", color.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */());
      if (a.spr_u2157__u2555_/* $VF was: spr⅗╕ */() != 0 && ax.spr_u2157__u2555_/* $VF was: spr⅗╕ */() != 0 && axx.spr_u2157__u2555_/* $VF was: spr⅗╕ */() != 0) {
         sprjuba axxx = new sprjuba();
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(axxx, a);
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(axxx, ax);
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(axxx, axx);
         axxx.spr_u2500__u222B_/* $VF was: spr─∫ */();
         sprdtba axxxx = (sprdtba)axxx.get(0);
         sprdtba axxxxx = (sprdtba)axxx.get(1);
         sprdtba axxxxxx = (sprdtba)axxx.get(2);
         int axxxxxxx = axxxx.spr_u2157__u2555_/* $VF was: spr⅗╕ */();
         Iterator axxxxxxxx;
         Iterator var10000 = axxxxxxxx = axxx.iterator();

         while (var10000.hasNext()) {
            sprdtba axxxxxxxxx = (sprdtba)axxxxxxxx.next();
            var10000 = axxxxxxxx;
            axxxxxxxxx.spr_u2021__u2102_/* $VF was: spr‡ℂ */(axxxxxxx - axxxxxxxxx.spr_u2157__u2555_/* $VF was: spr⅗╕ */());
         }

         int axxxxxxxxx = 42;
         int var15 = axxxx.spr_u2157__u2555_/* $VF was: spr⅗╕ */() + axxxxx.spr_u2157__u2555_/* $VF was: spr⅗╕ */() + axxxxxx.spr_u2157__u2555_/* $VF was: spr⅗╕ */();
         int axxxxxxxxxx = axxxx.spr_u224C__u2102_/* $VF was: spr≌ℂ */() + axxxxx.spr_u224C__u2102_/* $VF was: spr≌ℂ */() + axxxxxx.spr_u224C__u2102_/* $VF was: spr≌ℂ */();
         int axxxxxxxxxxx = sprtkba.spr_u2542__u322F__u20E0_/* $VF was: spr╂㈯⃠ */((float)var15 / axxxxxxxxx);
         if (var15 > 30) {
            if (axxxxxx.spr_u224C__u2102_/* $VF was: spr≌ℂ */() == 0) {
               int var19 = sprtkba.spr_uFE34__u322B__u20E1_/* $VF was: spr︴㈫⃡ */(axxxxxxxxxxx / 3);
               axxxx.spr_u252B__u2555_/* $VF was: spr┫╕ */(axxxx.spr_u2157__u2555_/* $VF was: spr⅗╕ */() - var19);
               axxxxx.spr_u252B__u2555_/* $VF was: spr┫╕ */(axxxxx.spr_u2157__u2555_/* $VF was: spr⅗╕ */() - var19);
               axxxxxx.spr_u252B__u2555_/* $VF was: spr┫╕ */(axxxxxx.spr_u2157__u2555_/* $VF was: spr⅗╕ */() - var19);
               return sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(a.spr_u2157__u2555_/* $VF was: spr⅗╕ */(), ax.spr_u2157__u2555_/* $VF was: spr⅗╕ */(), axx.spr_u2157__u2555_/* $VF was: spr⅗╕ */());
            }

            int var10001 = axxxx.spr_u2157__u2555_/* $VF was: spr⅗╕ */();
            axxxxxxxxxxx--;
            axxxx.spr_u252B__u2555_/* $VF was: spr┫╕ */(var10001 - 1);
            if (axxxxx.spr_u224C__u2102_/* $VF was: spr≌ℂ */() == 0) {
               var10001 = axxxxx.spr_u2157__u2555_/* $VF was: spr⅗╕ */();
               axxxxxxxxxxx--;
               axxxxx.spr_u252B__u2555_/* $VF was: spr┫╕ */(var10001 - 1);
               sprdtba var20;
               if (axxxxxxxxxxx > 0) {
                  axxxxxx.spr_u252B__u2555_/* $VF was: spr┫╕ */(axxxxxx.spr_u2157__u2555_/* $VF was: spr⅗╕ */() - axxxxxxxxxxx);
                  var20 = a;
               } else {
                  axxxxxx.spr_u252B__u2555_/* $VF was: spr┫╕ */(axxxxxx.spr_u2157__u2555_/* $VF was: spr⅗╕ */() - 1);
                  var20 = a;
               }

               return sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(var20.spr_u2157__u2555_/* $VF was: spr⅗╕ */(), ax.spr_u2157__u2555_/* $VF was: spr⅗╕ */(), axx.spr_u2157__u2555_/* $VF was: spr⅗╕ */());
            }

            int axxxxxxxxxxxx = sprtkba.spr_uFE34__u322B__u20E1_/* $VF was: spr︴㈫⃡ */((float)axxxxx.spr_u224C__u2102_/* $VF was: spr≌ℂ */() / axxxxxxxxxx * axxxxxxxxxxx);
            axxxxx.spr_u252B__u2555_/* $VF was: spr┫╕ */(axxxxx.spr_u2157__u2555_/* $VF was: spr⅗╕ */() - axxxxxxxxxxxx);
            if ((axxxxxxxxxxx = axxxxxxxxxxx - axxxxxxxxxxxx) > 0) {
               axxxxxx.spr_u252B__u2555_/* $VF was: spr┫╕ */(axxxxxx.spr_u2157__u2555_/* $VF was: spr⅗╕ */() - axxxxxxxxxxx);
               return sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(a.spr_u2157__u2555_/* $VF was: spr⅗╕ */(), ax.spr_u2157__u2555_/* $VF was: spr⅗╕ */(), axx.spr_u2157__u2555_/* $VF was: spr⅗╕ */());
            }

            axxxxxx.spr_u252B__u2555_/* $VF was: spr┫╕ */(axxxxxx.spr_u2157__u2555_/* $VF was: spr⅗╕ */() - 1);
         }
      }

      return sprmqja.spr_u2581__u2528_/* $VF was: spr▁┨ */(a.spr_u2157__u2555_/* $VF was: spr⅗╕ */(), ax.spr_u2157__u2555_/* $VF was: spr⅗╕ */(), axx.spr_u2157__u2555_/* $VF was: spr⅗╕ */());
   }

   private static boolean spr_u257F__u2103_/* $VF was: spr╿℃ */(sprwvn categoryLabels) {
      int a;
      for (int var10000 = a = 0; var10000 < categoryLabels.size(); var10000 = ++a) {
         if (sprvfia.spr_u2547__u222F__uFEFF__u2014_/* $VF was: spr╇∯﻿— */(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(((sprfnba)categoryLabels.get(a)).spr_u00A9__u2018_/* $VF was: spr©‘ */())) == 18) {
            return true;
         }
      }

      return false;
   }

   private static void spr_u2449__u2109_/* $VF was: spr⑉℉ */(sprvz list, double[] minValue, double[] maxValue, sprdmba axis) {
      int var10000 = 0;
      minValue[0] = 2.147483647E9;
      maxValue[0] = -2.1474836E9F;

      for (int a = 0; var10000 < list.size(); var10000 = ++a) {
         sprqrba ax;
         sprvuba axx = (ax = (sprqrba)list.spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2550__u2109_/* $VF was: spr═℉ */();
         double axxx = 2.147483647E9;
         double axxxx = -2.1474836E9F;
         int axxxxx = 1;
         int axxxxxx = 1;

         int axxxxxxx;
         for (int var23 = axxxxxxx = 0; var23 < axx.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); var23 = ++axxxxxxx) {
            if (!axx.spr_u2534_/* $VF was: spr┴ */(axxxxxxx).spr_u2586__u2026_/* $VF was: spr▆… */()) {
               axxxxxx = 0;
            }
         }

         for (int var24 = axxxxxxx = 0; var24 < axx.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); var24 = ++axxxxxxx) {
            if (axx.spr_u2534_/* $VF was: spr┴ */(axxxxxxx) != null && (!axx.spr_u2534_/* $VF was: spr┴ */(axxxxxxx).spr_u2586__u2026_/* $VF was: spr▆… */() || axxxxxx != 0)) {
               double axxxxxxxx = axx.spr_u2534_/* $VF was: spr┴ */(axxxxxxx).spr_u222E__u2018_/* $VF was: spr∮‘ */();
               if (axxxxx != 0) {
                  axxx = axxxxxxxx;
                  axxxx = axxxxxxxx;
                  axxxxx = 0;
               }

               if (axxxxxxxx < axxx) {
                  axxx = axxxxxxxx;
               }

               if (axxxxxxxx > axxxx) {
                  axxxx = axxxxxxxx;
               }
            }
         }

         if (axxxxx != 0) {
            axxx = 0.0;
            axxxx = 0.0;
         }

         double axxxxxxxx = 0.0;
         double axxxxxxxxx = 0.0;

         int axxxxxxxxxx;
         for (int var25 = axxxxxxxxxx = 0; var25 < ax.spr_u2535__u2109_/* $VF was: spr┵℉ */().size(); var25 = ++axxxxxxxxxx) {
            sprvmba axxxxxxxxxxx;
            if ((axxxxxxxxxxx = ax.spr_u2535__u2109_/* $VF was: spr┵℉ */().spr_u00AC__u2109_/* $VF was: spr¬℉ */(axxxxxxxxxx)).spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
               if (axxxxxxxxxxx.spr_u2594__u00A7_/* $VF was: spr▔§ */() > axxxxxxxx) {
                  axxxxxxxx = axxxxxxxxxxx.spr_u2594__u00A7_/* $VF was: spr▔§ */();
               }

               if (axxxxxxxxxxx.spr_u2587__u00A7_/* $VF was: spr▇§ */() > axxxxxxxxx) {
                  axxxxxxxxx = axxxxxxxxxxx.spr_u2587__u00A7_/* $VF was: spr▇§ */();
               }
            }
         }

         axxx -= axxxxxxxxx;
         axxxx += axxxxxxxx;
         if (axxx < minValue[0]) {
            minValue[0] = axxx;
         }

         if (axxxx > maxValue[0]) {
            maxValue[0] = axxxx;
         }
      }

      if (!axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
         minValue[0] = axis.spr_u232E__u2018_/* $VF was: spr⌮‘ */() ? axis.spr_u2021__u3004_/* $VF was: spr‡〄 */(axis.spr_u2551__u00A9_/* $VF was: spr║© */()) : axis.spr_u2551__u00A9_/* $VF was: spr║© */();
      }

      if (!axis.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
         maxValue[0] = axis.spr_u232E__u2018_/* $VF was: spr⌮‘ */() ? axis.spr_u2021__u3004_/* $VF was: spr‡〄 */(axis.spr_u2510__u00A9_/* $VF was: spr┐© */()) : axis.spr_u2510__u00A9_/* $VF was: spr┐© */();
      }
   }


   private static void spr_u25A4__u2103_/* $VF was: spr▤℃ */(sprdmba axis) {
      if (axis.spr_u25A5__u2026_/* $VF was: spr▥… */() == sproaba.spr_u203C_) {
         sprlmba a = axis.spr_u252C__u2103_/* $VF was: spr┬℃ */();
         sprwvn ax;
         sprwvn[] axx;
         if (axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u00B6_) {
            ax = a.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u258B__u2103_/* $VF was: spr▋℃ */();
            axx = a.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2020__u2109_/* $VF was: spr†℉ */();
         } else {
            ax = a.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u203B__u2109_/* $VF was: spr※℉ */();
            axx = a.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u232E__u2109_/* $VF was: spr⌮℉ */();
         }

         if (axx == null) {
            sprfnba axxx;
            if (ax.size() > 0 && (axxx = (sprfnba)ax.get(0)).spr_u2440__u2018_/* $VF was: spr⑀‘ */() && spr_u215D__u2103_/* $VF was: spr⅝℃ */(axxx.spr_u2591__u2026_/* $VF was: spr░… */())) {
               int axxxx = 1;
               int axxxxx;
               int var12 = axxxxx = 0;

               label62:
               while (true) {
                  if (var12 >= ax.size()) {
                     break;
                  }

                  sprfnba axxxxxx;
                  if (!(axxxxxx = (sprfnba)ax.get(axxxxx)).spr_u2546__u2026_/* $VF was: spr╆… */()) {
                     int axxxxxxx = 0;
                     if (axxxxxx.spr_u00A9__u2018_/* $VF was: spr©‘ */() == null) {
                        axxxxxxx = 1;
                     }

                     if (axxxxxx.spr_u00A9__u2018_/* $VF was: spr©‘ */().equals("")) {
                        axxxxxxx = 1;
                     }

                     if (axxxxxxx != 0) {
                        axxxx = 0;
                        break;
                     }

                     int axxxxxxxx = 0;
                     switch (Integer.parseInt(
                        String.valueOf(sprvfia.spr_u2547__u222F__uFEFF__u2014_/* $VF was: spr╇∯﻿— */(sprriia.spr_u233E__u2022_/* $VF was: spr⌾• */(axxxxxx.spr_u00A9__u2018_/* $VF was: spr©‘ */())))
                     )) {
                        case 3:
                        case 9:
                        case 14:
                        case 16:
                           axxxxxxxx = 1;
                        default:
                           if (axxxxxxxx == 0) {
                              axxxx = 0;
                              break label62;
                           }
                     }
                  }

                  var12 = ++axxxxx;
               }

               if (axxxx != 0) {
                  axis.spr_u3004__u2026_/* $VF was: spr〄… */(sproaba.spr_u2031_);
               }
            }
         }
      }
   }


   private static sprozaa spr_u2153__u2102_/* $VF was: spr⅓ℂ */(sprvz list, boolean date1904) {
      sprozaa a = sprozaa.spr_u2018_;
      int ax = 28;

      int axx;
      for (int var10000 = axx = 0; var10000 < list.size() - 1; var10000 = ++axx) {
         sprgtja axxx = sprquba.spr_u2583__u2103_/* $VF was: spr▃℃ */(((Integer)list.spr_u232C__u00A9_/* $VF was: spr⌬© */(axx)).intValue(), (boolean)date1904);
         sprgtja axxxx = sprquba.spr_u2583__u2103_/* $VF was: spr▃℃ */(((Integer)list.spr_u232C__u00A9_/* $VF was: spr⌬© */(axx + 1)).intValue(), (boolean)date1904);
         if (axxx.spr_u2519__u2440__uFEFF__u2014_/* $VF was: spr┙⑀﻿— */(ax).spr_u203C__u2444__uFEFF__u2014_/* $VF was: spr‼⑄﻿— */(axxxx) > 0) {
            a = sprozaa.spr_u201D_;
         } else if (axxx.spr_u257B__u2440__uFEFF__u2014_/* $VF was: spr╻⑀﻿— */(1).spr_u203C__u2444__uFEFF__u2014_/* $VF was: spr‼⑄﻿— */(axxxx) > 0 && a == sprozaa.spr_u2018_) {
            a = sprozaa.spr_u2026_;
         }
      }

      return a;
   }

   private static void spr_u00B6__u2109_/* $VF was: spr¶℉ */(sprxaa g, sprdmba axis, sprpeja rect, sprxaba chartType, boolean isDisplayAxisSameAsBar, boolean isAutoLabels) {
      sprlmba a = axis.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      float ax = 0.0F;
      String axx = sprquba.spr_u2513__u2103_/* $VF was: spr┓℃ */(axis, axis.spr_u2510__u00A9_/* $VF was: spr┐© */());
      sprphja axxx = new sprphja(rect.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), rect.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      boolean axxxx = axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u258C__u00A7_/* $VF was: spr▌§ */();
      sprlfja axxxxx = sprzdba.spr_u2592__u2102_/* $VF was: spr▒ℂ */(
         a.spr_u2243__u2026_/* $VF was: spr≃… */(), axx, 0, axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250B__u00AC_/* $VF was: spr┋¬ */(), axxx, sprwjba.spr_u2021_, sprwjba.spr_u2021_
      );
      float axxxxxx;
      float axxxxxxx;
      sprdmba var10000;
      if (isDisplayAxisSameAsBar) {
         axxxxxxx = rect.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         if (axxxx) {
            var10000 = axis;
            axxxxxx = axxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         } else {
            axxxxxx = axxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
            var10000 = axis;
         }
      } else {
         axxxxxxx = rect.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         if (axxxx) {
            var10000 = axis;
            axxxxxx = axxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         } else if (axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */() == 0) {
            var10000 = axis;
            axxxxxx = axxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         } else if (axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */() != 90 && axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */() != -90) {
            axxxxxx = (float)(
               axxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / Math.sin(Math.abs(axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */()) * Math.PI / 180.0)
            );
            var10000 = axis;
         } else {
            axxxxxx = axxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
            var10000 = axis;
         }
      }

      int axxxxxxxx = (int)var10000.spr_u2510__u00A9_/* $VF was: spr┐© */();
      int axxxxxxxxx = (int)axis.spr_u2551__u00A9_/* $VF was: spr║© */();
      sprozaa axxxxxxxxxx = axis.spr_u203C__u2018_/* $VF was: spr‼‘ */();
      int axxxxxxxxxxx;
      if (!axis.spr_u215A__u00B6_/* $VF was: spr⅚¶ */() && !a.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
         if ((
               axxxxxxxxxxx = sprquba.spr_u2512__u2103_/* $VF was: spr┒℃ */(
                  axxxxxxxxxx, axxxxxxxx, axxxxxxxxx, axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2503__u2026_/* $VF was: spr┃… */()
               )
            )
            == 0) {
            axxxxxxxxxxx = 1;
         }

         var10000 = axis;
      } else {
         axxxxxxxxxxx = sprquba.spr_u2512__u2103_/* $VF was: spr┒℃ */(axxxxxxxxxx, axxxxxxxx, axxxxxxxxx, axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2503__u2026_/* $VF was: spr┃… */()) + 1;
         var10000 = axis;
      }

      if (var10000.spr_u2592__u2026_/* $VF was: spr▒… */() && axis.spr_u2326__u2026_/* $VF was: spr⌦… */()) {
         int var34 = axxxxxxxxxxx;

         while (true) {
            if (var34 * (axxxxxx + ax) < axxxxxxx) {
               axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(1.0);
               axis.spr_u222D__u2026_/* $VF was: spr∭… */(1.0);
               axis.spr_u21A0__u2026_/* $VF was: spr↠… */(axis.spr_u203C__u2018_/* $VF was: spr‼‘ */());
               axis.spr_u2120__u2026_/* $VF was: spr℠… */(axis.spr_u203C__u2018_/* $VF was: spr‼‘ */());
               return;
            }

            if (!axxxx || isAutoLabels) {
               break;
            }

            if (axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */() != 0) {
               if (axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */() == 45) {
                  axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u258D__u00B6_/* $VF was: spr▍¶ */(90);
                  axxxxxx = axxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               }
               break;
            }

            axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u258D__u00B6_/* $VF was: spr▍¶ */(45);
            axxxxxx = (float)(
               axxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / Math.sin(Math.abs(axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */()) * Math.PI / 180.0)
            );
            var34 = axxxxxxxxxxx;
         }

         if (axxxx && !isAutoLabels && axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */() > 0) {
            axxxxxx *= 2.0F;
         }

         int axxxxxxxxxxxx = (int)(axxxxxxx / (axxxxxx + ax));
         int axxxxxxxxxxxxx = axxxxxxxxxxx % axxxxxxxxxxxx == 0 ? axxxxxxxxxxx / axxxxxxxxxxxx : axxxxxxxxxxx / axxxxxxxxxxxx + 1;
         if (axis.spr_u203C__u2018_/* $VF was: spr‼‘ */() != sprozaa.spr_u201D_) {
            if (axis.spr_u203C__u2018_/* $VF was: spr‼‘ */() != sprozaa.spr_u2026_) {
               axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axxxxxxxxxxxxx);
               axis.spr_u222D__u2026_/* $VF was: spr∭… */((int)(axis.spr_u2154__u2026_/* $VF was: spr⅔… */() / 2.0) == 0 ? 1.0 : (int)(axis.spr_u2154__u2026_/* $VF was: spr⅔… */() / 2.0));
               axis.spr_u21A0__u2026_/* $VF was: spr↠… */(sprozaa.spr_u2018_);
               axis.spr_u2120__u2026_/* $VF was: spr℠… */(sprozaa.spr_u2018_);
            } else if (axxxxxxxxxxxxx < 12) {
               axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axxxxxxxxxxxxx);
               axis.spr_u222D__u2026_/* $VF was: spr∭… */((int)(axis.spr_u2154__u2026_/* $VF was: spr⅔… */() / 2.0) == 0 ? 1.0 : (int)(axis.spr_u2154__u2026_/* $VF was: spr⅔… */() / 2.0));
               axis.spr_u21A0__u2026_/* $VF was: spr↠… */(sprozaa.spr_u2026_);
               axis.spr_u2120__u2026_/* $VF was: spr℠… */(sprozaa.spr_u2026_);
            } else {
               axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axxxxxxxxxxxxx % 12 == 0 ? axxxxxxxxxxxxx / 12 : axxxxxxxxxxxxx / 12 + 1);
               axis.spr_u222D__u2026_/* $VF was: spr∭… */((int)(axis.spr_u2154__u2026_/* $VF was: spr⅔… */() / 2.0) == 0 ? 1.0 : (int)(axis.spr_u2154__u2026_/* $VF was: spr⅔… */() / 2.0));
               axis.spr_u21A0__u2026_/* $VF was: spr↠… */(sprozaa.spr_u2018_);
               axis.spr_u2120__u2026_/* $VF was: spr℠… */(sprozaa.spr_u2018_);
            }
         } else if (axxxxxxxxxxxxx <= 2) {
            axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axxxxxxxxxxxxx);
            axis.spr_u222D__u2026_/* $VF was: spr∭… */(1.0);
            axis.spr_u21A0__u2026_/* $VF was: spr↠… */(axis.spr_u203C__u2018_/* $VF was: spr‼‘ */());
            axis.spr_u2120__u2026_/* $VF was: spr℠… */(axis.spr_u203C__u2018_/* $VF was: spr‼‘ */());
         } else if (axxxxxxxxxxxxx > 2 && axxxxxxxxxxxxx <= 7) {
            axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(7.0);
            axis.spr_u222D__u2026_/* $VF was: spr∭… */(1.0);
            axis.spr_u21A0__u2026_/* $VF was: spr↠… */(axis.spr_u203C__u2018_/* $VF was: spr‼‘ */());
            axis.spr_u2120__u2026_/* $VF was: spr℠… */(axis.spr_u203C__u2018_/* $VF was: spr‼‘ */());
         } else if (axxxxxxxxxxxxx > 7 && axxxxxxxxxxxxx <= 14) {
            axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(14.0);
            axis.spr_u222D__u2026_/* $VF was: spr∭… */(7.0);
            axis.spr_u21A0__u2026_/* $VF was: spr↠… */(axis.spr_u203C__u2018_/* $VF was: spr‼‘ */());
            axis.spr_u2120__u2026_/* $VF was: spr℠… */(axis.spr_u203C__u2018_/* $VF was: spr‼‘ */());
         } else if (axxxxxxxxxxxxx > 14 && axxxxxxxxxxxxx <= 30) {
            axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(1.0);
            axis.spr_u222D__u2026_/* $VF was: spr∭… */(1.0);
            axis.spr_u21A0__u2026_/* $VF was: spr↠… */(sprozaa.spr_u2026_);
            axis.spr_u2120__u2026_/* $VF was: spr℠… */(sprozaa.spr_u2026_);
         } else if (axxxxxxxxxxxxx > 30 && axxxxxxxxxxxxx <= 360) {
            axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axxxxxxxxxxxxx % 30 == 0 ? axxxxxxxxxxxxx / 30 : axxxxxxxxxxxxx / 30 + 1);
            axis.spr_u222D__u2026_/* $VF was: spr∭… */((int)(axis.spr_u2154__u2026_/* $VF was: spr⅔… */() / 2.0) == 0 ? 1.0 : (int)(axis.spr_u2154__u2026_/* $VF was: spr⅔… */() / 2.0));
            axis.spr_u21A0__u2026_/* $VF was: spr↠… */(sprozaa.spr_u2026_);
            axis.spr_u2120__u2026_/* $VF was: spr℠… */(sprozaa.spr_u2026_);
         } else {
            axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axxxxxxxxxxxxx % 360 == 0 ? axxxxxxxxxxxxx / 360 : axxxxxxxxxxxxx / 360 + 1);
            axis.spr_u222D__u2026_/* $VF was: spr∭… */((int)(axis.spr_u2154__u2026_/* $VF was: spr⅔… */() / 2.0) == 0 ? 1.0 : (int)(axis.spr_u2154__u2026_/* $VF was: spr⅔… */() / 2.0));
            axis.spr_u21A0__u2026_/* $VF was: spr↠… */(sprozaa.spr_u2018_);
            axis.spr_u2120__u2026_/* $VF was: spr℠… */(sprozaa.spr_u2018_);
         }
      } else {
         if (axis.spr_u2592__u2026_/* $VF was: spr▒… */() && !axis.spr_u2326__u2026_/* $VF was: spr⌦… */()) {
            int var25 = sprtkba.spr_uFE34__u322B__u20E1_/* $VF was: spr︴㈫⃡ */(
               (float)(
                  sprquba.spr_u250A__u2109_/* $VF was: spr┊℉ */(
                        axis.spr_u215B__u2026_/* $VF was: spr⅛… */(), axxxxxxxx, axxxxxxxxx, axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2503__u2026_/* $VF was: spr┃… */()
                     )
                     / axis.spr_u2505__u2026_/* $VF was: spr┅… */()
               )
            );
            int var32;
            if (!axis.spr_u215A__u00B6_/* $VF was: spr⅚¶ */() && !a.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
               axxxxxxxxxxx = var25;
               if (var25 == 0) {
                  axxxxxxxxxxx = 1;
               }

               var32 = axxxxxxxxxxx;
            } else {
               var32 = axxxxxxxxxxx = var25 + 1;
            }

            while (true) {
               if (var32 * (axxxxxx + ax) < axxxxxxx) {
                  axis.spr_u21A0__u2026_/* $VF was: spr↠… */(axis.spr_u215B__u2026_/* $VF was: spr⅛… */());
                  axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axis.spr_u2505__u2026_/* $VF was: spr┅… */());
                  return;
               }

               if (!axxxx || isAutoLabels) {
                  break;
               }

               if (axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */() != 0) {
                  if (axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */() == 45) {
                     axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u258D__u00B6_/* $VF was: spr▍¶ */(90);
                     axxxxxx = axxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                  }
                  break;
               }

               axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u258D__u00B6_/* $VF was: spr▍¶ */(45);
               axxxxxx = (float)(
                  axxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / Math.sin(Math.abs(axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */()) * Math.PI / 180.0)
               );
               var32 = axxxxxxxxxxx;
            }

            if (axxxx && !isAutoLabels && axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */() > 0) {
               axxxxxx *= 2.0F;
            }

            int axxxxxxxxxxxx = (int)(axxxxxxx / (axxxxxx + ax));
            int axxxxxxxxxxxxx = axxxxxxxxxxx % axxxxxxxxxxxx == 0 ? axxxxxxxxxxx / axxxxxxxxxxxx : axxxxxxxxxxx / axxxxxxxxxxxx + 1;
            if (axis.spr_u203C__u2018_/* $VF was: spr‼‘ */() != sprozaa.spr_u201D_) {
               if (axis.spr_u203C__u2018_/* $VF was: spr‼‘ */() == sprozaa.spr_u2026_) {
                  if (axxxxxxxxxxxxx < 12) {
                     if (axis.spr_u215B__u2026_/* $VF was: spr⅛… */() == sprozaa.spr_u2026_) {
                        if (axis.spr_u2505__u2026_/* $VF was: spr┅… */() <= axxxxxxxxxxxxx) {
                           axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axxxxxxxxxxxxx);
                           axis.spr_u21A0__u2026_/* $VF was: spr↠… */(sprozaa.spr_u2026_);
                           return;
                        }

                        axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axis.spr_u2505__u2026_/* $VF was: spr┅… */());
                        axis.spr_u21A0__u2026_/* $VF was: spr↠… */(sprozaa.spr_u2026_);
                        return;
                     }

                     axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axis.spr_u2505__u2026_/* $VF was: spr┅… */());
                     axis.spr_u21A0__u2026_/* $VF was: spr↠… */(sprozaa.spr_u2018_);
                     return;
                  }

                  axxxxxxxxxxxxx = axxxxxxxxxxxxx % 12 == 0 ? axxxxxxxxxxxxx / 12 : axxxxxxxxxxxxx / 12 + 1;
                  if (axis.spr_u215B__u2026_/* $VF was: spr⅛… */() == sprozaa.spr_u2026_) {
                     axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axxxxxxxxxxxxx);
                     axis.spr_u21A0__u2026_/* $VF was: spr↠… */(sprozaa.spr_u2018_);
                     return;
                  }

                  if (axis.spr_u2505__u2026_/* $VF was: spr┅… */() <= axxxxxxxxxxxxx) {
                     axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axxxxxxxxxxxxx);
                     axis.spr_u21A0__u2026_/* $VF was: spr↠… */(sprozaa.spr_u2018_);
                     return;
                  }

                  axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axis.spr_u2505__u2026_/* $VF was: spr┅… */());
                  axis.spr_u21A0__u2026_/* $VF was: spr↠… */(sprozaa.spr_u2018_);
                  return;
               }

               if (axis.spr_u2505__u2026_/* $VF was: spr┅… */() <= axxxxxxxxxxxxx) {
                  axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axxxxxxxxxxxxx);
                  var10000 = axis;
               } else {
                  axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axis.spr_u2505__u2026_/* $VF was: spr┅… */());
                  var10000 = axis;
               }

               var10000.spr_u21A0__u2026_/* $VF was: spr↠… */(sprozaa.spr_u2018_);
               return;
            }

            if (axxxxxxxxxxxxx <= 2) {
               if (axis.spr_u215B__u2026_/* $VF was: spr⅛… */().spr_u2540_/* $VF was: spr╀ */() > axis.spr_u203C__u2018_/* $VF was: spr‼‘ */().spr_u2540_/* $VF was: spr╀ */()) {
                  axis.spr_u21A0__u2026_/* $VF was: spr↠… */(axis.spr_u215B__u2026_/* $VF was: spr⅛… */());
                  axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axis.spr_u2505__u2026_/* $VF was: spr┅… */());
                  return;
               }

               axis.spr_u21A0__u2026_/* $VF was: spr↠… */(axis.spr_u203C__u2018_/* $VF was: spr‼‘ */());
               axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axxxxxxxxxxxxx);
               if (axis.spr_u2154__u2026_/* $VF was: spr⅔… */() < axis.spr_u2505__u2026_/* $VF was: spr┅… */()) {
                  axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axis.spr_u2505__u2026_/* $VF was: spr┅… */());
                  return;
               }
            } else if (axxxxxxxxxxxxx > 2 && axxxxxxxxxxxxx <= 7) {
               if (axis.spr_u215B__u2026_/* $VF was: spr⅛… */().spr_u2540_/* $VF was: spr╀ */() > axis.spr_u203C__u2018_/* $VF was: spr‼‘ */().spr_u2540_/* $VF was: spr╀ */()) {
                  axis.spr_u21A0__u2026_/* $VF was: spr↠… */(axis.spr_u215B__u2026_/* $VF was: spr⅛… */());
                  axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axis.spr_u2505__u2026_/* $VF was: spr┅… */());
                  return;
               }

               axis.spr_u21A0__u2026_/* $VF was: spr↠… */(axis.spr_u203C__u2018_/* $VF was: spr‼‘ */());
               axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(7.0);
               if (axis.spr_u2154__u2026_/* $VF was: spr⅔… */() < axis.spr_u2505__u2026_/* $VF was: spr┅… */()) {
                  axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axis.spr_u2505__u2026_/* $VF was: spr┅… */());
                  return;
               }
            } else if (axxxxxxxxxxxxx > 7 && axxxxxxxxxxxxx <= 14) {
               if (axis.spr_u215B__u2026_/* $VF was: spr⅛… */().spr_u2540_/* $VF was: spr╀ */() > axis.spr_u203C__u2018_/* $VF was: spr‼‘ */().spr_u2540_/* $VF was: spr╀ */()) {
                  axis.spr_u21A0__u2026_/* $VF was: spr↠… */(axis.spr_u215B__u2026_/* $VF was: spr⅛… */());
                  axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axis.spr_u2505__u2026_/* $VF was: spr┅… */());
                  return;
               }

               axis.spr_u21A0__u2026_/* $VF was: spr↠… */(axis.spr_u203C__u2018_/* $VF was: spr‼‘ */());
               axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(14.0);
               if (axis.spr_u2154__u2026_/* $VF was: spr⅔… */() < axis.spr_u2505__u2026_/* $VF was: spr┅… */()) {
                  axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axis.spr_u2505__u2026_/* $VF was: spr┅… */());
                  return;
               }
            } else if (axxxxxxxxxxxxx > 14 && axxxxxxxxxxxxx <= 30) {
               if (axis.spr_u215B__u2026_/* $VF was: spr⅛… */() == sprozaa.spr_u2018_) {
                  axis.spr_u21A0__u2026_/* $VF was: spr↠… */(axis.spr_u215B__u2026_/* $VF was: spr⅛… */());
                  axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axis.spr_u2505__u2026_/* $VF was: spr┅… */());
                  return;
               }

               axis.spr_u21A0__u2026_/* $VF was: spr↠… */(sprozaa.spr_u2026_);
               axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(1.0);
               if (axis.spr_u2154__u2026_/* $VF was: spr⅔… */() < axis.spr_u2505__u2026_/* $VF was: spr┅… */() && axis.spr_u215B__u2026_/* $VF was: spr⅛… */() == sprozaa.spr_u2026_) {
                  axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axis.spr_u2505__u2026_/* $VF was: spr┅… */());
                  return;
               }
            } else if (axxxxxxxxxxxxx > 30 && axxxxxxxxxxxxx <= 360) {
               if (axis.spr_u215B__u2026_/* $VF was: spr⅛… */() == sprozaa.spr_u2018_) {
                  axis.spr_u21A0__u2026_/* $VF was: spr↠… */(axis.spr_u215B__u2026_/* $VF was: spr⅛… */());
                  axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axis.spr_u2505__u2026_/* $VF was: spr┅… */());
                  return;
               }

               axis.spr_u21A0__u2026_/* $VF was: spr↠… */(sprozaa.spr_u2026_);
               axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axxxxxxxxxxxxx % 30 == 0 ? axxxxxxxxxxxxx / 30 : axxxxxxxxxxxxx / 30 + 1);
               if (axis.spr_u2154__u2026_/* $VF was: spr⅔… */() < axis.spr_u2505__u2026_/* $VF was: spr┅… */() && axis.spr_u215B__u2026_/* $VF was: spr⅛… */() == sprozaa.spr_u2026_) {
                  axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axis.spr_u2505__u2026_/* $VF was: spr┅… */());
                  return;
               }
            } else {
               axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axxxxxxxxxxxxx % 360 == 0 ? axxxxxxxxxxxxx / 360 : axxxxxxxxxxxxx / 360 + 1);
               axis.spr_u21A0__u2026_/* $VF was: spr↠… */(sprozaa.spr_u2018_);
               if (axis.spr_u2154__u2026_/* $VF was: spr⅔… */() < axis.spr_u2505__u2026_/* $VF was: spr┅… */() && axis.spr_u215B__u2026_/* $VF was: spr⅛… */() == sprozaa.spr_u2018_) {
                  axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(axis.spr_u2505__u2026_/* $VF was: spr┅… */());
                  return;
               }
            }
         } else if (!axis.spr_u2592__u2026_/* $VF was: spr▒… */() && axis.spr_u2326__u2026_/* $VF was: spr⌦… */()) {
            axis.spr_u222D__u2026_/* $VF was: spr∭… */((int)(axis.spr_u2154__u2026_/* $VF was: spr⅔… */() / 2.0) == 0 ? 1.0 : (int)(axis.spr_u2154__u2026_/* $VF was: spr⅔… */() / 2.0));
            axis.spr_u2120__u2026_/* $VF was: spr℠… */(axis.spr_u233B__u2018_/* $VF was: spr⌻‘ */());
            if (axxxx && !isAutoLabels) {
               int var24 = sprtkba.spr_uFE34__u322B__u20E1_/* $VF was: spr︴㈫⃡ */(
                  (float)(
                     sprquba.spr_u250A__u2109_/* $VF was: spr┊℉ */(
                           axis.spr_u233B__u2018_/* $VF was: spr⌻‘ */(), axxxxxxxx, axxxxxxxxx, axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2503__u2026_/* $VF was: spr┃… */()
                        )
                        / axis.spr_u2154__u2026_/* $VF was: spr⅔… */()
                  )
               );
               int var31;
               if (!axis.spr_u215A__u00B6_/* $VF was: spr⅚¶ */() && !a.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
                  axxxxxxxxxxx = var24;
                  if (var24 == 0) {
                     axxxxxxxxxxx = 1;
                  }

                  var31 = axxxxxxxxxxx;
               } else {
                  var31 = axxxxxxxxxxx = var24 + 1;
               }

               while (var31 * (axxxxxx + ax) > axxxxxxx) {
                  if (axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */() == 0) {
                     axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u258D__u00B6_/* $VF was: spr▍¶ */(45);
                     axxxxxx = (float)(
                        axxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                           / Math.sin(Math.abs(axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */()) * Math.PI / 180.0)
                     );
                     var31 = axxxxxxxxxxx;
                  } else {
                     if (axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */() == 45) {
                        axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u258D__u00B6_/* $VF was: spr▍¶ */(90);
                        return;
                     }

                     var31 = axxxxxxxxxxx;
                  }
               }
            }
         } else if (axxxx && !isAutoLabels) {
            int axxxxxxxxxxxx = sprtkba.spr_uFE34__u322B__u20E1_/* $VF was: spr︴㈫⃡ */(
               (float)(
                  sprquba.spr_u250A__u2109_/* $VF was: spr┊℉ */(
                        axis.spr_u233B__u2018_/* $VF was: spr⌻‘ */(), axxxxxxxx, axxxxxxxxx, axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2503__u2026_/* $VF was: spr┃… */()
                     )
                     / axis.spr_u2154__u2026_/* $VF was: spr⅔… */()
               )
            );
            int var30;
            if (!axis.spr_u215A__u00B6_/* $VF was: spr⅚¶ */() && !a.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
               axxxxxxxxxxx = axxxxxxxxxxxx;
               if (axxxxxxxxxxxx == 0) {
                  axxxxxxxxxxx = 1;
               }

               var30 = axxxxxxxxxxx;
            } else {
               var30 = axxxxxxxxxxx = axxxxxxxxxxxx + 1;
            }

            while (var30 * (axxxxxx + ax) > axxxxxxx) {
               if (axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */() == 0) {
                  axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u258D__u00B6_/* $VF was: spr▍¶ */(45);
                  axxxxxx = (float)(
                     axxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / Math.sin(Math.abs(axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */()) * Math.PI / 180.0)
                  );
                  var30 = axxxxxxxxxxx;
               } else {
                  if (axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250C__u00B6_/* $VF was: spr┌¶ */() == 45) {
                     axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u258D__u00B6_/* $VF was: spr▍¶ */(90);
                     return;
                  }

                  var30 = axxxxxxxxxxx;
               }
            }
         }
      }
   }

   private static void spr_u2102__u2102_(sprxaa g, sprdmba axis, sprpeja rect, sprxaba chartType, sprumba nSeries, boolean isDisplayAxisSameAsBar) {
      sprlmba a = axis.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      sprwvn ax = axis.spr_u00AC_;
      sprwvn axx;
      sprumba var10000;
      if (axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u00B6_) {
         axx = a.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u258B__u2103_/* $VF was: spr▋℃ */();
         var10000 = nSeries;
      } else {
         axx = a.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u203B__u2109_/* $VF was: spr※℉ */();
         var10000 = nSeries;
      }

      int axxx = spr_u251A__u2102_/* $VF was: spr┚ℂ */(var10000.spr_u222C__u2109_/* $VF was: spr∬℉ */());
      int axxxx = 0;
      if (axx.size() == 0) {
         axxxx = 1;
      }

      sprwvn axxxxx;
      label111: {
         axxxxx = new sprfqba();
         if (axx.size() > 0) {
            sprwvn var31 = axx;

            while (var31.size() > axxx) {
               var31 = axx;
               axx.remove(axx.size() - 1);
            }

            int axxxxxx;
            for (int var32 = axxxxxx = 0; var32 < axx.size(); var32 = ++axxxxxx) {
               sprnka axxxxxxx;
               if ((axxxxxxx = (sprnka)axx.get(axxxxxx)).spr_u00A9__u2018_/* $VF was: spr©‘ */() != null
                  && axxxxxxx.spr_u00A9__u2018_/* $VF was: spr©‘ */().toString().equals(sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r'\u0001("))) {
                  axx.remove(axxxxxx--);
               } else {
                  int axxxxxxxx;
                  if ((
                        axxxxxxxx = spr_u2505__u2102_/* $VF was: spr┅ℂ */(
                           axxxxxxx.spr_u00A9__u2018_/* $VF was: spr©‘ */(), axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2503__u2026_/* $VF was: spr┃… */()
                        )
                     )
                     >= 0) {
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(axxxxx, axxxxxxxx);
                  } else if (!axxxxxxx.spr_u2546__u2026_/* $VF was: spr╆… */()) {
                     axxxx = 1;
                     axxxxx.clear();
                     axx.clear();
                     break label111;
                  }
               }
            }
         }

      }

      if (axxxx != 0) {
         String axxxxxx = "";
         if (axis.spr_u203C__u2018_/* $VF was: spr‼‘ */() == sprozaa.spr_u201D_) {
            axxxxxx = sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */(" k\tk\u0014=\u0014=");
         } else if (axis.spr_u203C__u2018_/* $VF was: spr‼‘ */() == sprozaa.spr_u2026_) {
            axxxxxx = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c$cDW\u0010");
         } else {
            axxxxxx = sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014=\u0014=");
         }

         int var22;
         for (int var34 = var22 = 1; var34 <= axxx; var34 = var22) {
            sprfnba var26 = new sprfnba(null, var22);
            var26.spr_u2557__u00B6_/* $VF was: spr╗¶ */(false);
            var26.spr_u233E__u2026_/* $VF was: spr⌾… */(axxxxxx);
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(axx, var26);
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(axxxxx, var22++);
         }
      }

      int var20;
      for (int var35 = var20 = 0; var35 < nSeries.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); var35 = ++var20) {
         sprqrba axxxxxx = nSeries.spr_u2519__u2109_/* $VF was: spr┙℉ */(var20);

         int var27;
         for (int var36 = var27 = 0; var36 < axx.size(); var36 = ++var27) {
            sprloba axxxxxxx;
            if ((axxxxxxx = axxxxxx.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(var27)) != null) {
               int axxxxxxxx = spr_u2505__u2102_/* $VF was: spr┅ℂ */(
                  ((sprfnba)axx.get(var27)).spr_u00A9__u2018_/* $VF was: spr©‘ */(), axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2503__u2026_/* $VF was: spr┃… */()
               );
               axxxxxxx.spr_u2514__u2026_/* $VF was: spr└… */(axxxxxxxx);
            }
         }
      }

      sprrlba var21 = new sprrlba();
      var21.spr_u233A__u2510_/* $VF was: spr⌺┐ */(axxxxx);
      var21.spr_u2500__u222B_/* $VF was: spr─∫ */();
      if (axis.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
         axis.spr_u2524__u2026_/* $VF was: spr┤… */(
            sprquba.spr_u250D__u2103_/* $VF was: spr┍℃ */(axis.spr_u203C__u2018_/* $VF was: spr‼‘ */(), (Integer)var21.get(var21.size() - 1), a.spr_u2503__u2026_/* $VF was: spr┃… */())
         );
      }

      if (axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
         axis.spr_u201C__u2018_/* $VF was: spr“‘ */(
            sprquba.spr_u250D__u2103_/* $VF was: spr┍℃ */(axis.spr_u203C__u2018_/* $VF was: spr‼‘ */(), (Integer)var21.get(0), a.spr_u2503__u2026_/* $VF was: spr┃… */())
         );
      }

      if (axis.spr_u2541__u2026_/* $VF was: spr╁… */()) {
         sprozaa axxxxxx = spr_u2153__u2102_/* $VF was: spr⅓ℂ */(var21, a.spr_u2503__u2026_/* $VF was: spr┃… */());
         axis.spr_u2583__u2026_/* $VF was: spr▃… */(axxxxxx);
      }

      spr_u00B6__u2109_/* $VF was: spr¶℉ */(g, axis, rect, chartType, (boolean)isDisplayAxisSameAsBar, (axxxx != 0));
      int var25 = (int)axis.spr_u2551__u00A9_/* $VF was: spr║© */();
      int axxxxxx = (int)axis.spr_u2510__u00A9_/* $VF was: spr┐© */();
      int var29 = var25;
      ax.clear();
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(ax, var25);
      var29 = sprquba.spr_u2514__u2103_/* $VF was: spr└℃ */(
         axis.spr_u203C__u2018_/* $VF was: spr‼‘ */(), axis.spr_u233B__u2018_/* $VF was: spr⌻‘ */(), (int)axis.spr_u2154__u2026_/* $VF was: spr⅔… */(), var29, a.spr_u2503__u2026_/* $VF was: spr┃… */()
      );

      for (int var37 = axxxxxx; var37 - var29 >= 0; var37 = axxxxxx) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(ax, var29);
         var29 = sprquba.spr_u2514__u2103_/* $VF was: spr└℃ */(
            axis.spr_u203C__u2018_/* $VF was: spr‼‘ */(), axis.spr_u233B__u2018_/* $VF was: spr⌻‘ */(), (int)axis.spr_u2154__u2026_/* $VF was: spr⅔… */(), var29, a.spr_u2503__u2026_/* $VF was: spr┃… */()
         );
      }
   }


   private static int spr_u2595__u2102_/* $VF was: spr▕ℂ */(spruba categoryLabels) {
      if (categoryLabels.spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 0) {
         return 0;
      }

      sprnka a = categoryLabels.spr_u2534_/* $VF was: spr┴ */(0);
      int ax = 1;
      sprnka var10000 = a;

      while (var10000.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         spruba var3 = a.spr_u21C7__u2018_/* $VF was: spr⇇‘ */();
         ax++;
         var10000 = a = var3.spr_u2534_/* $VF was: spr┴ */(0);
      }

      return ax;
   }

   private static sprvz spr_u2551__u2109_/* $VF was: spr║℉ */(sprvz list) {
      sprqrba a = (sprqrba)list.spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
      sprwvn ax = new sprwrba();
      sprwvn axx = new sprplba();
      sprwvn axxx = new sprwmba();
      Iterator axxxx = list.iterator();

      while (axxxx.hasNext()) {
         sprqrba axxxxx;
         sprqrba var10000 = axxxxx = (sprqrba)axxxx.next();
         sprxaba[] var10001 = new sprxaba[1];
         boolean var10003 = true;
         var10001[0] = a.spr_u2583_/* $VF was: spr▃ */();
         if (var10000.spr_u25A1__u2103_/* $VF was: spr□℃ */(var10001)) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(axxx, axxxxx);
         } else {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(axx, axxxxx);
         }
      }

      if (axxx.size() > 0) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(ax, axxx);
      }

      sprwvn axxxxx = new sprrvba();
      if (axx.size() > 0) {
         a = (sprqrba)axx.get(0);
         sprcoba var11 = new sprcoba();
         var11.spr_u233A__u2510_/* $VF was: spr⌺┐ */(axx);
         axx.clear();
         Iterator axxxxxx = var11.iterator();

         while (axxxxxx.hasNext()) {
            sprqrba axxxxxxx;
            sprqrba var12 = axxxxxxx = (sprqrba)axxxxxx.next();
            sprxaba[] var13 = new sprxaba[1];
            boolean var14 = true;
            var13[0] = a.spr_u2583_/* $VF was: spr▃ */();
            if (var12.spr_u25A1__u2103_/* $VF was: spr□℃ */(var13)) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(axxxxx, axxxxxxx);
            } else {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(axx, axxxxxxx);
            }
         }
      }

      if (axxxxx.size() > 0) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(ax, axxxxx);
      }

      if (axx.size() > 0) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(ax, axx);
      }

      return ax;
   }

   private static void spr_u3020__u322B__u20E1_/* $VF was: spr〠㈫⃡ */(spruba categoryLabels, int targetLevel, int seekLevel, sprwvn list) {
      int a;
      if (targetLevel == seekLevel) {
         for (int var10000 = a = 0; var10000 < categoryLabels.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); var10000 = a) {
            sprnka ax = categoryLabels.spr_u2534_/* $VF was: spr┴ */(a);
            a++;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(list, ax);
         }
      } else {
         for (int var7 = a = 0; var7 < categoryLabels.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); var7 = a) {
            spruba var8 = categoryLabels.spr_u2534_/* $VF was: spr┴ */(a).spr_u21C7__u2018_/* $VF was: spr⇇‘ */();
            a++;
            spr_u3020__u322B__u20E1_/* $VF was: spr〠㈫⃡ */(var8, targetLevel, seekLevel + 1, list);
         }
      }
   }


   private static void spr_u258C__u2102_/* $VF was: spr▌ℂ */(sprumba nSeries) {
      Iterator a = nSeries.iterator();

      while (a.hasNext()) {
         sprqrba ax;
         sprqrba var10000 = ax = (sprqrba)a.next();
         var10000.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(var10000.spr_u2583_/* $VF was: spr▃ */());
         switch (sprjvba.spr_u203C_[ax.spr_u2583_/* $VF was: spr▃ */().ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
               ax.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(sprxaba.spr_uFE34_);
               break;
            case 5:
               ax.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(sprxaba.spr_u233A_);
               break;
            case 6:
            case 7:
            case 8:
            case 9:
            case 10:
               ax.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(sprxaba.spr_u201C_);
               break;
            case 11:
            case 12:
            case 13:
               ax.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(sprxaba.spr_u2242_);
               break;
            case 14:
               ax.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(sprxaba.spr_u203C_);
               break;
            case 15:
               ax.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(sprxaba.spr_u2510_);
               break;
            case 16:
            case 17:
            case 18:
            case 19:
               ax.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(sprxaba.spr_u21AE_);
               break;
            case 20:
            case 21:
            case 22:
            case 23:
               ax.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(sprxaba.spr_u2507_);
               break;
            case 24:
               ax.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(sprxaba.spr_u232E_);
               break;
            case 25:
               ax.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(sprxaba.spr_u222E_);
               break;
            case 26:
            case 27:
            case 28:
            case 29:
            case 30:
               ax.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(sprxaba.spr_u2013_);
               break;
            case 31:
            case 32:
               ax.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(sprxaba.spr_u2020_);
               break;
            case 33:
               ax.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(sprxaba.spr_u222B_);
               break;
            case 34:
            case 35:
               ax.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(sprxaba.spr_u21A1_);
               break;
            case 36:
               ax.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(sprxaba.spr_u2019_);
               break;
            case 37:
               ax.spr_u322F__u20E0__u2103_/* $VF was: spr㈯⃠℃ */(sprxaba.spr_u2026_);
         }
      }
   }

   private static int spr_u2508__u2102_/* $VF was: spr┈ℂ */(sprxaa g, sprdmba axis, boolean isDisplayAxisSameAsBar, sprqrba firstSeries, sprpeja rect) {
      if (axis.spr_u2512__u2026_/* $VF was: spr┒… */() == sprhhba.spr_u2020_) {
         return 0;
      }

      sprkqba a = axis.spr_u2588__u3004_/* $VF was: spr█〄 */();
      sprloba ax;
      sprloba var10000 = ax = firstSeries.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(0);
      String axx = var10000.spr_u2579__u2026_/* $VF was: spr╹… */();
      boolean axxx = var10000.spr_u2447__u2026_/* $VF was: spr⑇… */();
      int axxxx = 0;
      if (a.spr_u2158__u00A7_/* $VF was: spr⅘§ */() && ax != null) {
         axxxx = 1;
      }

      int axxxxx = 0;

      int axxxxxx;
      for (int var19 = axxxxxx = 0; var19 < axis.spr_u00AC_.size(); var19 = ++axxxxxx) {
         double axxxxxxx = axis.spr_u232E__u3004_/* $VF was: spr⌮〄 */((Double)axis.spr_u00AC_.get(axxxxxx));
         if (firstSeries.spr_u2530__u2109_/* $VF was: spr┰℉ */()) {
            axxxxxxx /= 100.0;
            axx = sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("]a");
         }

         String axxxxxxxx = "";
         if (axxxx != 0) {
            axxxxxxxx = sprilba.spr_u224B__u2102_/* $VF was: spr≋ℂ */(axxxxxxx, axx, axxx);
         } else {
            axxxxxxxx = sprquba.spr_u2513__u2103_/* $VF was: spr┓℃ */(axis, axxxxxxx);
         }

         sprlfja axxxxxxxxx = new sprlfja(rect.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), rect.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
         sprlfja axxxxxxxxxx = sprzdba.spr_u322F__u20E0__u2102_/* $VF was: spr㈯⃠ℂ */(
            axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */(),
            axxxxxxxx,
            a.spr_u250C__u00B6_/* $VF was: spr┌¶ */(),
            a.spr_u250B__u00AC_/* $VF was: spr┋¬ */(),
            axxxxxxxxx,
            sprwjba.spr_u2021_,
            sprwjba.spr_u2021_
         );
         int var20;
         if (isDisplayAxisSameAsBar) {
            if (axxxxxx != 0 && axxxxxx != axis.spr_u00AC_.size() - 1) {
               axxxxx += axxxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               var20 = axxxxxx;
            } else {
               axxxxx += axxxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2;
               var20 = axxxxxx;
            }
         } else if (axxxxxx != 0 && axxxxxx != axis.spr_u00AC_.size() - 1) {
            axxxxx += axxxxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
            var20 = axxxxxx;
         } else {
            axxxxx += axxxxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2;
            var20 = axxxxxx;
         }

         if (var20 != 0 && axxxxxx != axis.spr_u00AC_.size() - 1) {
            axxxxx -= 2;
         } else {
            axxxxx--;
         }
      }

      return (int)(axxxxx + 0.5);
   }


   private static void spr_u2590__u2102_/* $VF was: spr▐ℂ */(double[] step) {
      int a = sprpkja.spr_u2103__u2022__uFEFF__u2014_/* $VF was: spr℃•﻿— */(sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */().spr_u233C__u232C__uFEFF__u2014_/* $VF was: spr⌼⌬﻿— */());
      int ax = 1;
      if (step[0] < 0.0) {
         ax = 0;
      }

      step[0] = Math.abs(step[0]);
      int axx = 1;
      double[] var10000;
      if (step[0] > 1.0) {
         String axxx = step[0] + "";
         var10000 = step;
         axx = Integer.parseInt(Character.toString(axxx.charAt(0)));
      } else {
         if (step[0] == 0.0) {
            step[0] = 0.0;
            return;
         }

         var10000 = step;
      }

      label48: {
         if (var10000[0] < 1.0) {
            String axxx = step[0] + "";

            int axxxx;
            for (int var7 = axxxx = 0; var7 < axxx.length(); var7 = ++axxxx) {
               if (axxx.charAt(axxxx) != '0' && axxx.charAt(axxxx) != a) {
                  axx = Integer.parseInt(Character.toString(axxx.charAt(axxxx)));
                  break label48;
               }
            }
         }

      }

      int var9;
      if (axx != 1 && axx != 5) {
         step[0] = step[0] * 5.0 / 2.0;
         var9 = ax;
      } else {
         step[0] = 2.0 * step[0];
         var9 = ax;
      }

      if (var9 == 0) {
         step[0] = -step[0];
      }
   }

   private static void spr_u2504__u2103_/* $VF was: spr┄℃ */(double[] step) {
      int a = sprpkja.spr_u2103__u2022__uFEFF__u2014_/* $VF was: spr℃•﻿— */(sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */().spr_u233C__u232C__uFEFF__u2014_/* $VF was: spr⌼⌬﻿— */());
      int ax = 1;
      if (step[0] < 0.0) {
         ax = 0;
      }

      step[0] = Math.abs(step[0]);
      int axx = 1;
      double[] var10000;
      if (step[0] > 1.0) {
         String axxx = step[0] + "";
         var10000 = step;
         axx = Integer.parseInt(Character.toString(axxx.charAt(0)));
      } else {
         if (step[0] == 0.0) {
            step[0] = 0.0;
            return;
         }

         var10000 = step;
      }

      label48: {
         if (var10000[0] < 1.0) {
            String axxx = step[0] + "";

            int axxxx;
            for (int var7 = axxxx = 0; var7 < axxx.length(); var7 = ++axxxx) {
               if (axxx.charAt(axxxx) != '0' && axxx.charAt(axxxx) != a) {
                  axx = Integer.parseInt(Character.toString(axxx.charAt(axxxx)));
                  break label48;
               }
            }
         }

      }

      int var9;
      if (axx != 1 && axx != 2) {
         step[0] = step[0] * 2.0 / 5.0;
         var9 = ax;
      } else {
         step[0] /= 2.0;
         var9 = ax;
      }

      if (var9 == 0) {
         step[0] = -step[0];
      }
   }


   private static void spr_u2018__u2109_/* $VF was: spr‘℉ */(
      double[] calculateMaxValue,
      double[] calculateMinValue,
      double[] minValue,
      double[] maxValue,
      double[] step,
      int[] direction,
      sprdmba axis,
      boolean isDisplayAxisSameAsBar
   ) {
      step[0] = 1.0;
      if (axis.spr_u2592__u2026_/* $VF was: spr▒… */()) {
         double var12 = spr_u232E__u2103_/* $VF was: spr⌮℃ */(minValue[0]);
         double var13 = spr_u258C__u2103_/* $VF was: spr▌℃ */(maxValue[0]);
         calculateMinValue[0] = var12;
         calculateMaxValue[0] = var13;
         if (axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
            direction[0] = 3;
            if (var12 >= 0.0 && var13 >= 0.0) {
               axis.spr_u201C__u2018_/* $VF was: spr“‘ */(axis.spr_u232E__u3004_/* $VF was: spr⌮〄 */(0.0));
               direction[0] = 2;
               calculateMinValue[0] = 0.0;
            } else {
               axis.spr_u201C__u2018_/* $VF was: spr“‘ */(axis.spr_u232E__u3004_/* $VF was: spr⌮〄 */(var12));
               direction[0] = 2;
               calculateMinValue[0] = var12;
            }
         } else if (!axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
            direction[0] = 1;
            calculateMaxValue[0] = axis.spr_u2021__u3004_/* $VF was: spr‡〄 */(axis.spr_u2510__u00A9_/* $VF was: spr┐© */());
            maxValue[0] = calculateMaxValue[0];
         } else if (axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && !axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
            direction[0] = 2;
            calculateMinValue[0] = axis.spr_u2021__u3004_/* $VF was: spr‡〄 */(axis.spr_u2551__u00A9_/* $VF was: spr║© */());
            minValue[0] = calculateMinValue[0];
         } else {
            direction[0] = 2;
            calculateMinValue[0] = axis.spr_u2021__u3004_/* $VF was: spr‡〄 */(axis.spr_u2551__u00A9_/* $VF was: spr║© */());
            calculateMaxValue[0] = axis.spr_u2021__u3004_/* $VF was: spr‡〄 */(axis.spr_u2510__u00A9_/* $VF was: spr┐© */());
            minValue[0] = axis.spr_u2021__u3004_/* $VF was: spr‡〄 */(axis.spr_u2551__u00A9_/* $VF was: spr║© */());
            maxValue[0] = axis.spr_u2021__u3004_/* $VF was: spr‡〄 */(axis.spr_u2510__u00A9_/* $VF was: spr┐© */());
         }
      } else {
         step[0] = axis.spr_u2021__u3004_/* $VF was: spr‡〄 */(axis.spr_u2154__u2026_/* $VF was: spr⅔… */());
         double a = (int)minValue[0];
         double ax = (int)maxValue[0] + step[0];
         calculateMinValue[0] = a;
         calculateMaxValue[0] = ax;
         if (axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
            direction[0] = 3;
            if (a >= 0.0 && ax >= 0.0) {
               axis.spr_u201C__u2018_/* $VF was: spr“‘ */(axis.spr_u232E__u3004_/* $VF was: spr⌮〄 */(0.0));
               direction[0] = 2;
               calculateMinValue[0] = 0.0;
            } else {
               axis.spr_u201C__u2018_/* $VF was: spr“‘ */(axis.spr_u232E__u3004_/* $VF was: spr⌮〄 */(a));
               direction[0] = 2;
               calculateMinValue[0] = a;
            }
         } else if (!axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
            direction[0] = 1;
            calculateMaxValue[0] = axis.spr_u2021__u3004_/* $VF was: spr‡〄 */(axis.spr_u2510__u00A9_/* $VF was: spr┐© */());
            maxValue[0] = calculateMaxValue[0];
         } else if (axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && !axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
            direction[0] = 2;
            calculateMinValue[0] = axis.spr_u2021__u3004_/* $VF was: spr‡〄 */(axis.spr_u2551__u00A9_/* $VF was: spr║© */());
            minValue[0] = calculateMinValue[0];
         } else {
            direction[0] = 2;
            calculateMinValue[0] = axis.spr_u2021__u3004_/* $VF was: spr‡〄 */(axis.spr_u2551__u00A9_/* $VF was: spr║© */());
            calculateMaxValue[0] = axis.spr_u2021__u3004_/* $VF was: spr‡〄 */(axis.spr_u2510__u00A9_/* $VF was: spr┐© */());
            minValue[0] = axis.spr_u2021__u3004_/* $VF was: spr‡〄 */(axis.spr_u2551__u00A9_/* $VF was: spr║© */());
            maxValue[0] = axis.spr_u2021__u3004_/* $VF was: spr‡〄 */(axis.spr_u2510__u00A9_/* $VF was: spr┐© */());
         }
      }
   }

   private static double spr_u232E__u2103_/* $VF was: spr⌮℃ */(double val) {
      int a = 1;
      if (val < 0.0) {
         a = 0;
      }

      val = Math.abs(val);
      if (a == 0) {
         double ax;
         if ((ax = sprtkba.spr_u2020__u322B__u20E1_/* $VF was: spr†㈫⃡ */(val)) != val) {
            ax++;
         }

         return -ax;
      } else {
         return sprtkba.spr_u2020__u322B__u20E1_/* $VF was: spr†㈫⃡ */(val);
      }
   }

   private static double spr_u258C__u2103_/* $VF was: spr▌℃ */(double val) {
      int a = 1;
      if (val < 0.0) {
         a = 0;
      }

      val = Math.abs(val);
      if (a != 0) {
         double ax;
         if ((ax = sprtkba.spr_u2020__u322B__u20E1_/* $VF was: spr†㈫⃡ */(val)) != val) {
            ax++;
         }

         return ax;
      } else {
         return -sprtkba.spr_u2020__u322B__u20E1_/* $VF was: spr†㈫⃡ */(val);
      }
   }

   private static void spr_u2500__u2102_/* $VF was: spr─ℂ */(double val, double[] step, double[] maxScale) {
      int a = 1;
      if (val < 0.0) {
         a = 0;
      }

      double var6;
      double var10000 = var6 = Math.abs(val);
      step[0] = 0.0;
      maxScale[0] = 0.0;
      int var7;
      if (var10000 > 1.0) {
         spr_u250E__u2109_/* $VF was: spr┎℉ */(var6, step, maxScale);
         var7 = a;
      } else {
         if (var6 == 0.0) {
            return;
         }

         int ax = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(var6);
         spr_u250E__u2109_/* $VF was: spr┎℉ */(var6 * Math.pow(10.0, ax), step, maxScale);
         var7 = a;
         step[0] /= Math.pow(10.0, ax);
         maxScale[0] /= Math.pow(10.0, ax);
      }

      if (var7 == 0) {
         step[0] = -step[0];
         maxScale[0] = -maxScale[0];
      }
   }

   private static void spr_u250E__u2109_/* $VF was: spr┎℉ */(double val, double[] step, double[] maxScale) {
      int a = sprpkja.spr_u2103__u2022__uFEFF__u2014_/* $VF was: spr℃•﻿— */(sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */().spr_u233C__u232C__uFEFF__u2014_/* $VF was: spr⌼⌬﻿— */());
      val = Math.abs(val);
      step[0] = 1.0;
      maxScale[0] = 1.0;
      String ax = val + "";
      String axx = "";
      if (ax.indexOf(sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001")) > 0) {
         String[] axxx;
         ax = (axxx = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(ax, 'E'))[0];
         axx = new StringBuilder().insert(0, sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(",")).append(axxx[1]).toString();
      }

      int axxx = Integer.parseInt(Character.toString(ax.charAt(0)));
      int axxxx = 0;
      if (ax.length() > 1) {
         if (ax.charAt(1) != a) {
            axxxx = Integer.parseInt(Character.toString(ax.charAt(1)));
         } else {
            axxxx = Integer.parseInt(Character.toString(ax.charAt(2)));
         }
      }

      int axxxxx = 1;

      int axxxxxx;
      for (int var10000 = axxxxxx = 1; var10000 < ax.length() - 1; var10000 = ++axxxxxx) {
         if (ax.charAt(axxxxxx) != a && Integer.parseInt(Character.toString(ax.charAt(axxxxxx))) != 0) {
            axxxxx = 0;
         }
      }

      String var20;
      if (axxx == 1) {
         if (axxxxx != 0) {
            var20 = ax;
            step[0] = 1.0;
            axxxxxx = axxxx / 2;
            axxxx = ++axxxxxx * 2;
         } else {
            axxxxxx = axxxx / 2;
            axxxx = ++axxxxxx * 2;
            var20 = ax;
            step[0] = 2.0;
         }
      } else if (axxx < 5) {
         double[] var21;
         if (axxxx % 5 > 0) {
            axxxx = 0;
            var21 = step;
            axxx++;
         } else {
            axxxx = 5;
            var21 = step;
         }

         var21[0] = 5.0;
         var20 = ax;
      } else {
         axxx++;
         var20 = ax;
         step[0] = 10.0;
         axxxx = 0;
      }

      axxxxxx = var20.length();
      int axxxxxxx;
      if ((axxxxxxx = ax.indexOf(a, 0)) > 0) {
         axxxxxx = axxxxxxx;
      }

      if ("".equals(axx)) {
         step[0] *= Math.pow(10.0, axxxxxx - 2);
         maxScale[0] = (axxx * 10 + axxxx) * Math.pow(10.0, axxxxxx - 2);
      } else {
         step[0] *= Math.pow(10.0, axxxxxx - 2);
         maxScale[0] = (axxx * 10 + axxxx) * Math.pow(10.0, axxxxxx - 2);
         boolean var10004 = false;
         step[0] = sprpkja.spr_u2120__u2530_/* $VF was: spr℠┰ */(step[0] + axx);
         maxScale[0] = sprpkja.spr_u2120__u2530_/* $VF was: spr℠┰ */(maxScale[0] + "" + axx);
      }
   }


   private static void spr_u322B__u20E1__u2102_/* $VF was: spr㈫⃡ℂ */(
      sprdmba axis,
      int direction,
      double step,
      double calculateMinValue,
      double calculateMaxValue,
      sprwvn scales,
      double originalMaxValue,
      double originalMinValue,
      boolean originalIsAutoMax,
      boolean originalIsAutoMin,
      boolean isPercentChart
   ) {
      scales.clear();
      if (direction == 1) {
         double a;
         double var10000 = a = calculateMaxValue;

         while (var10000 >= calculateMinValue || sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(calculateMinValue, a) < step) {
            if (!axis.spr_u2510__u2026_/* $VF was: spr┐… */() && a < axis.spr_u2446__u3004_/* $VF was: spr⑆〄 */()) {
               var10000 = a;
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axis.spr_u2446__u3004_/* $VF was: spr⑆〄 */());
            } else {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, a);
               var10000 = a;
            }

            var10000 = a = var10000 - step;
         }
      } else {
         if (direction == 2) {
            if (step <= 0.0 && calculateMaxValue > calculateMinValue) {
               step = 1.0;
            }

            double var20;
            double var26 = var20 = calculateMinValue;

            while (var26 <= calculateMaxValue || var20 < calculateMaxValue + step) {
               if (!axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && var20 > axis.spr_u2536__u3004_/* $VF was: spr┶〄 */()) {
                  var26 = var20;
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axis.spr_u2536__u3004_/* $VF was: spr┶〄 */());
               } else {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, var20);
                  var26 = var20;
               }

               var26 = var20 = var26 + step;
            }

            scales.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
            return;
         }

         double var18;
         double var22 = var18 = 0.0;

         while (var22 <= calculateMaxValue || sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(var18, calculateMaxValue) < step) {
            if (!axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && var18 > axis.spr_u2536__u3004_/* $VF was: spr┶〄 */()) {
               var22 = var18;
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axis.spr_u2536__u3004_/* $VF was: spr┶〄 */());
            } else {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, var18);
               var22 = var18;
            }

            var22 = var18 = var22 + step;
         }

         scales.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
         var22 = var18 = 0.0 - step;

         while (var22 >= calculateMinValue || sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(calculateMinValue, var18) < step) {
            if (!axis.spr_u2510__u2026_/* $VF was: spr┐… */() && var18 < axis.spr_u2446__u3004_/* $VF was: spr⑆〄 */()) {
               var22 = var18;
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axis.spr_u2446__u3004_/* $VF was: spr⑆〄 */());
            } else {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, var18);
               var22 = var18;
            }

            var22 = var18 = var22 - step;
         }
      }
   }

   private static void spr_u2528__u2103_/* $VF was: spr┨℃ */(
      double[] step,
      sprdmba axis,
      sprqrba firstSeries,
      float axisWidth,
      int direction,
      double calculateMinValue,
      double calculateMaxValue,
      double originalMaxValue,
      double originalMinValue,
      boolean originalIsAutoMax,
      boolean originalIsAutoMin,
      boolean isPercentChart
   ) {
      sprlmba a = axis.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      sprwvn ax = axis.spr_u00AC_;
      if (axis.spr_u2512__u2026_/* $VF was: spr┒… */() != sprhhba.spr_u2020_) {
         if (ax.size() > 2) {
            float axx = 0.0F;
            int axxx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(originalMaxValue);
            int axxxx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(originalMinValue);
            int axxxxx = axxx > axxxx ? axxx : axxxx;
            axx = axis.spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u3028__u3180_();
            float axxxxxx;
            if (!((axxxxxx = axisWidth / (axis.spr_u00AC_.size() - 1)) / axx > 9.0F) || !spr_u257D__u2103_/* $VF was: spr╽℃ */(a) && originalIsAutoMax && originalIsAutoMin) {
               if (axxxxxx / axx < 3.0F || Math.abs(axis.spr_u00AC_.size() - 6) > 3 && axxxxx < 6 && axxxxxx / axx < axxxxx) {
                  spr_u2590__u2102_/* $VF was: spr▐ℂ */(step);
                  double var26 = step[0];
                  spr_u00B6__u2103_/* $VF was: spr¶℃ */(
                     axis,
                     direction,
                     var26,
                     calculateMinValue,
                     calculateMaxValue,
                     ax,
                     originalMaxValue,
                     originalMinValue,
                     (boolean)originalIsAutoMax,
                     (boolean)originalIsAutoMin,
                     (boolean)isPercentChart
                  );
                  spr_u2528__u2103_/* $VF was: spr┨℃ */(
                     step,
                     axis,
                     firstSeries,
                     axisWidth,
                     direction,
                     calculateMinValue,
                     calculateMaxValue,
                     originalMaxValue,
                     originalMinValue,
                     (boolean)originalIsAutoMax,
                     (boolean)originalIsAutoMin,
                     (boolean)isPercentChart
                  );
               }
            } else {
               spr_u2504__u2103_/* $VF was: spr┄℃ */(step);
               if ((Double)ax.get(0) - (Double)ax.get(ax.size() - 1) > 11.0 * step[0]) {
                  spr_u2590__u2102_/* $VF was: spr▐ℂ */(step);
               } else {
                  double axxxxxxx = step[0];
                  spr_u00B6__u2103_/* $VF was: spr¶℃ */(
                     axis,
                     direction,
                     axxxxxxx,
                     calculateMinValue,
                     calculateMaxValue,
                     ax,
                     originalMaxValue,
                     originalMinValue,
                     (boolean)originalIsAutoMax,
                     (boolean)originalIsAutoMin,
                     (boolean)isPercentChart
                  );
               }
            }
         }
      }
   }


   private static sprfvja spr_u2512__u2109_/* $VF was: spr┒℉ */(sprfvja parampen, sprsnba leaderLine) {
      sprfvja a = parampen;
      spreiba ax = spreiba.spr_u00B6_;
      spreiba axx = spreiba.spr_u00B6_;
      sprhdba axxx = sprhdba.spr_u2031_;
      sprhdba axxxx = sprhdba.spr_u2031_;
      sprqiba axxxxx = sprqiba.spr_u201C_;
      sprqiba axxxxxx = sprqiba.spr_u201C_;
      switch (sprjvba.spr_u201C_[leaderLine.spr_u253F__u00A7_/* $VF was: spr┿§ */().spr_u253B__u00B6_/* $VF was: spr┻¶ */().ordinal()]) {
         case 1:
            ax = spreiba.spr_u201D_;
            break;
         case 2:
            ax = spreiba.spr_u2019_;
            break;
         case 3:
            ax = spreiba.spr_u2018_;
            break;
         case 4:
            ax = spreiba.spr_u2031_;
            break;
         case 5:
            ax = spreiba.spr_u2026_;
      }

      switch (sprjvba.spr_u201C_[leaderLine.spr_u253F__u00A7_/* $VF was: spr┿§ */().spr_u2590__u00B6_/* $VF was: spr▐¶ */().ordinal()]) {
         case 1:
            axx = spreiba.spr_u201D_;
            break;
         case 2:
            axx = spreiba.spr_u2019_;
            break;
         case 3:
            axx = spreiba.spr_u2018_;
            break;
         case 4:
            axx = spreiba.spr_u2031_;
            break;
         case 5:
            axx = spreiba.spr_u2026_;
      }

      switch (sprjvba.spr_u201D_[leaderLine.spr_u253F__u00A7_/* $VF was: spr┿§ */().spr_u2581__u00A7_/* $VF was: spr▁§ */().ordinal()]) {
         case 1:
            axxx = sprhdba.spr_u2020_;
            break;
         case 2:
            axxx = sprhdba.spr_u203C_;
            break;
         case 3:
            axxx = sprhdba.spr_u201D_;
      }

      switch (sprjvba.spr_u201D_[leaderLine.spr_u253F__u00A7_/* $VF was: spr┿§ */().spr_u2516__u00B6_/* $VF was: spr┖¶ */().ordinal()]) {
         case 1:
            axxxx = sprhdba.spr_u2020_;
            break;
         case 2:
            axxxx = sprhdba.spr_u203C_;
            break;
         case 3:
            axxxx = sprhdba.spr_u201D_;
      }

      switch (sprjvba.spr_u2020_[leaderLine.spr_u253F__u00A7_/* $VF was: spr┿§ */().spr_u2509__u00B6_/* $VF was: spr┉¶ */().ordinal()]) {
         case 1:
            axxxxx = sprqiba.spr_u2020_;
            break;
         case 2:
            axxxxx = sprqiba.spr_u203C_;
            break;
         case 3:
            axxxxx = sprqiba.spr_u203C_;
      }

      spreiba var10000;
      switch (sprjvba.spr_u2020_[leaderLine.spr_u253F__u00A7_/* $VF was: spr┿§ */().spr_u2582__u00B6_/* $VF was: spr▂¶ */().ordinal()]) {
         case 1:
            axxxxxx = sprqiba.spr_u2020_;
            var10000 = ax;
            break;
         case 2:
            axxxxxx = sprqiba.spr_u203C_;
            var10000 = ax;
            break;
         case 3:
            axxxxxx = sprqiba.spr_u203C_;
         default:
            var10000 = ax;
      }

      sprdvja firstColor = sprmgba.spr_u25D1__u322D__u20DF_/* $VF was: spr◑㈭⃟ */(var10000, axxx, axxxxx);
      sprdvja secondColor = sprmgba.spr_u25D1__u322D__u20DF_/* $VF was: spr◑㈭⃟ */(axx, axxxx, axxxxxx);
      if (firstColor != null) {
         a.spr_u2504__u2527_/* $VF was: spr┄┧ */(255);
         a.spr_u2507__u233A__uFEFF__u2014_/* $VF was: spr┇⌺﻿— */(firstColor);
      } else {
         a.spr_u2504__u2527_/* $VF was: spr┄┧ */(16);
      }

      if (secondColor != null) {
         a.spr_u257C__u2520_/* $VF was: spr╼┠ */(255);
         a.spr_u253A__u2339__uFEFF__u2014_/* $VF was: spr┺⌹﻿— */(secondColor);
      } else {
         a.spr_u257C__u2520_/* $VF was: spr╼┠ */(16);
      }
      return a;
   }

   private static boolean spr_u257D__u2103_/* $VF was: spr╽℃ */(sprlmba chart) {
      return chart.spr_u2585__u3004_/* $VF was: spr▅〄 */()
         || chart.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2020_
         || chart.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u222B_
         || chart.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_uFE3B_;
   }


   private static boolean spr_u222D__u2102_/* $VF was: spr∭ℂ */(sprwvn list, double[] minValue, double[] maxValue) {
      int a = 0;
      sprjnba ax = new sprjnba();
      list.sort(ax);
      minValue[0] = 0.0;
      maxValue[0] = 0.0;
      sprqrba axx;
      if ((axx = (sprqrba)list.get(0)).spr_u224C__u2109_/* $VF was: spr≌℉ */()) {
         if (axx.spr_u233A__u2109_/* $VF was: spr⌺℉ */()) {
            int axxx = spr_u251A__u2102_/* $VF was: spr┚ℂ */(list);
            int axxxx = 1;

            int axxxxx;
            for (int var10000 = axxxxx = 0; var10000 < axxx; var10000 = ++axxxxx) {
               double axxxxxx = 0.0;

               int axxxxxxx;
               sprqrba axxxxxxxx;
               for (int var56 = axxxxxxx = 0; var56 < list.size() && (axxxxxxxx = (sprqrba)list.get(axxxxxxx)).spr_u224C__u2109_/* $VF was: spr≌℉ */(); var56 = ++axxxxxxx) {
                  sprloba axxxxxxxxx;
                  if ((axxxxxxxxx = axxxxxxxx.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(axxxxx)) != null
                     && !axxxxxxxxx.spr_u2476__u2026_/* $VF was: spr⑶… */()
                     && axxxxxxxxx != null) {
                     double axxxxxxxxxx = axxxxxxxxx.spr_u215F__u2026_/* $VF was: spr⅟… */();
                     axxxxxx += axxxxxxxxxx;
                     if (axxxx != 0) {
                        axxxx = 0;
                        a = 1;
                        minValue[0] = axxxxxx;
                        maxValue[0] = axxxxxx;
                     } else {
                        if (axxxxxx < minValue[0]) {
                           minValue[0] = axxxxxx;
                        }

                        if (axxxxxx > maxValue[0]) {
                           maxValue[0] = axxxxxx;
                        }
                     }
                  }
               }
            }
         } else {
            int axxx = spr_uFE3C__u2102_/* $VF was: spr︼ℂ */(list);
            new sprruba();
            int axxxx = spr_u251A__u2102_/* $VF was: spr┚ℂ */(list);
            int axxxxx = 1;

            int axxxxxx;
            for (int var57 = axxxxxx = 0; var57 < axxxx; var57 = ++axxxxxx) {
               double axxxxxxx = 0.0;
               double axxxxxxxx = 0.0;
               int axxxxxxxxx = 0;
               int axxxxxxxxxx = 0;
               int axxxxxxxxxxx = 1;
               int axxxxxxxxxxxx;
               var57 = axxxxxxxxxxxx = 0;

               while (true) {
                  if (var57 >= list.size()) {
                     var57 = axxxxxxxxxx;
                     break;
                  }

                  sprqrba axxxxxxxxxxxxx;
                  if (!(axxxxxxxxxxxxx = (sprqrba)list.get(axxxxxxxxxxxx)).spr_u224C__u2109_/* $VF was: spr≌℉ */()) {
                     var57 = axxxxxxxxxx;
                     break;
                  }

                  sprloba axxxxxxxxxxxxxx;
                  if ((axxxxxxxxxxxxxx = axxxxxxxxxxxxx.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(axxxxxx)) != null
                     && !axxxxxxxxxxxxxx.spr_u2476__u2026_/* $VF was: spr⑶… */()
                     && axxxxxxxxxxxxxx != null) {
                     double axxxxxxxxxxxxxxx;
                     label236: {
                        axxxxxxxxxxxxxxx = axxxxxxxxxxxxxx.spr_u215F__u2026_/* $VF was: spr⅟… */();
                        if (axxxxx != 0) {
                           axxxxx = 0;
                           axxxxxxxxxxx = 0;
                           a = 1;
                           if (axxx == 1) {
                              minValue[0] = axxxxxxxxxxxxxxx;
                              break label236;
                           }

                           if (axxx == 2) {
                              maxValue[0] = axxxxxxxxxxxxxxx;
                              break label236;
                           }
                        } else if (axxxxxxxxxxx != 0) {
                           axxxxxxxxxxx = 0;
                           if (axxx == 1 && axxxxxxxxxxxxxxx < minValue[0]) {
                              minValue[0] = axxxxxxxxxxxxxxx;
                              break label236;
                           }

                           if (axxx == 2 && axxxxxxxxxxxxxxx > maxValue[0]) {
                              maxValue[0] = axxxxxxxxxxxxxxx;
                           }
                        }

                     }

                     if (axxxxxxxxxxxxxxx < 0.0) {
                        axxxxxxxxxx = 1;
                        axxxxxxxx += axxxxxxxxxxxxxxx;
                     }

                     if (axxxxxxxxxxxxxxx > 0.0) {
                        axxxxxxxxx = 1;
                        axxxxxxx += axxxxxxxxxxxxxxx;
                     }
                  }

                  var57 = ++axxxxxxxxxxxx;
               }

               if (var57 != 0 && axxxxxxxx < minValue[0]) {
                  minValue[0] = axxxxxxxx;
               }

               if (axxxxxxxxx != 0 && axxxxxxx > maxValue[0]) {
                  maxValue[0] = axxxxxxx;
               }
            }
         }
      } else if (axx.spr_u2530__u2109_/* $VF was: spr┰℉ */()) {
         a = 1;
         if (axx.spr_u2042__u2109_/* $VF was: spr⁂℉ */()) {
            int axxx = spr_u251A__u2102_/* $VF was: spr┚ℂ */(list);

            int var29;
            for (int var61 = var29 = 0; var61 < axxx; var61 = ++var29) {
               double axxxx = 0.0;
               double axxxxx = 0.0;
               double axxxxxx = 0.0;
               double axxxxxxx = 0.0;
               int var48;
               var61 = var48 = 0;

               while (true) {
                  if (var61 >= list.size()) {
                     break;
                  }

                  sprqrba var52;
                  if (!(var52 = (sprqrba)list.get(var48)).spr_u2530__u2109_/* $VF was: spr┰℉ */()) {
                     break;
                  }

                  sprloba var54;
                  if ((var54 = var52.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(var29)) != null) {
                     double axxxxxxxx = var54.spr_u215F__u2026_/* $VF was: spr⅟… */();
                     axxxx += axxxxxxxx;
                     axxxxx += Math.abs(axxxxxxxx);
                     if (axxxx < axxxxxx) {
                        axxxxxx = axxxx;
                     }

                     if (axxxx > axxxxxxx) {
                        axxxxxxx = axxxx;
                     }
                  }

                  var61 = ++var48;
               }

               if (axxxxx != 0.0) {
                  if ((var48 = (int)(100.0 * axxxxxx / axxxxx)) < minValue[0]) {
                     minValue[0] = var48;
                  }

                  if ((var48 = (int)(100.0 * axxxxxxx / axxxxx)) > maxValue[0]) {
                     maxValue[0] = var48;
                  }
               }
            }
         } else {
            int axxx = spr_u251A__u2102_/* $VF was: spr┚ℂ */(list);

            int var30;
            for (int var64 = var30 = 0; var64 < axxx; var64 = ++var30) {
               double axxxx = 0.0;
               double axxxxx = 0.0;
               double axxxxxx = 0.0;
               int var46;
               var64 = var46 = 0;

               while (true) {
                  if (var64 >= list.size()) {
                     break;
                  }

                  sprqrba var47;
                  if (!(var47 = (sprqrba)list.get(var46)).spr_u2530__u2109_/* $VF was: spr┰℉ */()) {
                     break;
                  }

                  sprloba var51;
                  if ((var51 = var47.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(var30)) != null) {
                     double axxxxxxx = var51.spr_u215F__u2026_/* $VF was: spr⅟… */();
                     axxxx += Math.abs(axxxxxxx);
                     if (axxxxxxx < 0.0) {
                        axxxxxx += axxxxxxx;
                     }

                     if (axxxxxxx > 0.0) {
                        axxxxx += axxxxxxx;
                     }
                  }

                  var64 = ++var46;
               }

               if (axxxx != 0.0) {
                  if ((int)(100.0 * axxxxxx / axxxx) < minValue[0]) {
                     minValue[0] = (int)(100.0 * axxxxxx / axxxx);
                  }

                  if ((int)(100.0 * axxxxx / axxxx) > maxValue[0]) {
                     maxValue[0] = (int)(100.0 * axxxxx / axxxx);
                  }
               }
            }
         }
      } else {
         if (axx.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2447_
            || axx.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2046_
            || axx.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u2504_
            || axx.spr_u258D__u2103_/* $VF was: spr▍℃ */() == sprxaba.spr_u251D_) {
            boolean var23 = true;
            sprdmba var28 = ((sprqrba)list.get(0)).spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2156__u3004_/* $VF was: spr⅖〄 */();
            minValue[0] = var28.spr_u2551__u00A9_/* $VF was: spr║© */();
            maxValue[0] = var28.spr_u2510__u00A9_/* $VF was: spr┐© */();
            return var23;
         }

         int axxx = 1;

         int var31;
         for (int var67 = var31 = 0; var67 < list.size(); var67 = ++var31) {
            sprvuba axxxx = ((sprqrba)list.get(var31)).spr_u2550__u2109_/* $VF was: spr═℉ */();

            int var37;
            for (int var68 = var37 = 0; var68 < axxxx.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); var68 = ++var37) {
               if (axxxx.spr_u2534_/* $VF was: spr┴ */(var37) == null || !axxxx.spr_u2534_/* $VF was: spr┴ */(var37).spr_u2476__u2026_/* $VF was: spr⑶… */()) {
                  double axxxxx = axxxx.spr_u2534_/* $VF was: spr┴ */(var37) == null ? 0.0 : axxxx.spr_u2534_/* $VF was: spr┴ */(var37).spr_u215F__u2026_/* $VF was: spr⅟… */();
                  if (axxx != 0) {
                     minValue[0] = axxxxx;
                     maxValue[0] = axxxxx;
                     a = 1;
                     axxx = 0;
                  } else {
                     if (axxxxx < minValue[0]) {
                        minValue[0] = axxxxx;
                     }

                     if (axxxxx > maxValue[0]) {
                        maxValue[0] = axxxxx;
                     }
                  }
               }
            }
         }
      }

      return a != 0;
   }

   private static void spr_u253C__u2109_/* $VF was: spr┼℉ */(
      double[] calculateMaxValue,
      double[] calculateMinValue,
      double[] minValue,
      double[] maxValue,
      double[] step,
      int[] direction,
      sprdmba axis,
      boolean isDisplayAxisSameAsBar,
      double originalMaxValue,
      double originalMinValue,
      boolean originalIsAutoMax,
      boolean originalIsAutoMin
   ) {
      double a = 0.0;
      double ax = 0.0;
      double axx = 0.0;
      double axxx = 0.0;
      if (axis.spr_u2592__u2026_/* $VF was: spr▒… */()) {
         int axxxx = 1;
         double[] var10000 = new double[1];
         boolean var10002 = true;
         var10000[0] = axx;
         double[] axxxxx = var10000;
         var10000 = new double[1];
         var10002 = true;
         var10000[0] = a;
         double[] axxxxxx = var10000;
         spr_u2500__u2102_/* $VF was: spr─ℂ */(minValue[0], axxxxx, axxxxxx);
         axx = axxxxx[0];
         a = var10000[0];
         var10000 = new double[1];
         var10002 = true;
         var10000[0] = axxx;
         double[] axxxxxxx = var10000;
         var10000 = new double[1];
         var10002 = true;
         var10000[0] = ax;
         double[] axxxxxxxx = var10000;
         spr_u2500__u2102_/* $VF was: spr─ℂ */(maxValue[0], axxxxxxx, axxxxxxxx);
         axxx = axxxxxxx[0];
         ax = axxxxxxxx[0];
         calculateMinValue[0] = minValue[0] < a ? minValue[0] : a;
         calculateMaxValue[0] = maxValue[0] > ax ? maxValue[0] : ax;
         if (Math.abs(axxx) > Math.abs(axx)) {
            step[0] = Math.abs(axxx);
            var10000 = maxValue;
         } else {
            step[0] = Math.abs(axx);
            var10000 = maxValue;
         }

         if (var10000[0] != minValue[0] && maxValue[0] > 0.0 && minValue[0] > 0.0) {
            double axxxxxxxxx = sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(maxValue[0], minValue[0]);
            double axxxxxxxxxx = 0.0;
            double axxxxxxxxxxx = 0.0;
            var10000 = new double[1];
            var10002 = true;
            var10000[0] = axxxxxxxxxx;
            double[] axxxxxxxxxxxx = var10000;
            var10000 = new double[1];
            var10002 = true;
            var10000[0] = axxxxxxxxxxx;
            double[] axxxxxxxxxxxxx = var10000;
            spr_u2500__u2102_/* $VF was: spr─ℂ */(axxxxxxxxx, axxxxxxxxxxxx, axxxxxxxxxxxxx);
            axxxxxxxxxx = axxxxxxxxxxxx[0];
            axxxxxxxxxxx = axxxxxxxxxxxxx[0];
            if (minValue[0] / axxxxxxxxx >= 5.0) {
               calculateMinValue[0] = sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(minValue[0], axxxxxxxxxxx) / 2.0;
               calculateMaxValue[0] = minValue[0] + axxxxxxxxxxx;
               step[0] = Math.abs(axxxxxxxxxx);
               if (sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(maxValue[0], minValue[0]) / step[0] >= 8.0) {
                  spr_u2590__u2102_/* $VF was: spr▐ℂ */(step);
               }

               int axxxxxxxxxxxxxx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(step[0]);
               double axxxxxxxxxxxxxxx = 0.0;
               axxxxxxxxxxxxxxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(Math.floor((3.0 * minValue[0] - maxValue[0]) / (2.0 * step[0])) * step[0], axxxxxxxxxxxxxx);
               if (axis.spr_u2510__u2026_/* $VF was: spr┐… */() && axis.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
                  axis.spr_u201C__u2018_/* $VF was: spr“‘ */(axxxxxxxxxxxxxxx);
                  calculateMinValue[0] = axxxxxxxxxxxxxxx;
               }
            } else {
               if (axis.spr_u2510__u2026_/* $VF was: spr┐… */() && axis.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
                  axis.spr_u201C__u2018_/* $VF was: spr“‘ */(0.0);
               }

               calculateMinValue[0] = 0.0;
            }
         } else if (maxValue[0] != minValue[0] && maxValue[0] < 0.0 && minValue[0] < 0.0) {
            double axxxxxxxxx = minValue[0] - maxValue[0];
            double axxxxxxxxxx = 0.0;
            double axxxxxxxxxxx = 0.0;
            double[] var106 = new double[1];
            boolean var120 = true;
            var106[0] = axxxxxxxxxx;
            double[] axxxxxxxxxxxx = var106;
            var106 = new double[1];
            var120 = true;
            var106[0] = axxxxxxxxxxx;
            double[] axxxxxxxxxxxxx = var106;
            spr_u2500__u2102_/* $VF was: spr─ℂ */(axxxxxxxxx, axxxxxxxxxxxx, axxxxxxxxxxxxx);
            axxxxxxxxxx = axxxxxxxxxxxx[0];
            axxxxxxxxxxx = axxxxxxxxxxxxx[0];
            if (!(minValue[0] / axxxxxxxxx >= 5.0)) {
               if (axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
                  axis.spr_u2524__u2026_/* $VF was: spr┤… */(0.0);
               }

               calculateMaxValue[0] = 0.0;
            } else {
               calculateMaxValue[0] = maxValue[0] - axxxxxxxxxxx / 2.0;
               calculateMinValue[0] = maxValue[0] + axxxxxxxxxxx;
               step[0] = Math.abs(axxxxxxxxxx);
               if ((maxValue[0] - minValue[0]) / step[0] >= 8.0) {
                  spr_u2590__u2102_/* $VF was: spr▐ℂ */(step);
               }

               int axxxxxxxxxxxxxx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(step[0]);
               double axxxxxxxxxxxxxxx;
               double var93 = axxxxxxxxxxxxxxx = 0.0;

               while (var93 - 3.0 * step[0] > maxValue[0]) {
                  var93 = axxxxxxxxxxxxxxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxxxxxxxxxxxx, axxxxxxxxxxxxxx) - step[0];
               }

               if (axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
                  axis.spr_u2524__u2026_/* $VF was: spr┤… */(axxxxxxxxxxxxxxx);
                  calculateMaxValue[0] = axxxxxxxxxxxxxxx;
               }
            }
         } else if (maxValue[0] != minValue[0] && maxValue[0] > 0.0 && minValue[0] < 0.0) {
            double axxxxxxxxx = maxValue[0] - minValue[0];
            double axxxxxxxxxx = 0.0;
            double axxxxxxxxxxx = 0.0;
            double[] var10001 = new double[1];
            boolean var10003 = true;
            var10001[0] = axxxxxxxxxx;
            double[] axxxxxxxxxxxx = var10001;
            var10001 = new double[1];
            var10003 = true;
            var10001[0] = axxxxxxxxxxx;
            double[] axxxxxxxxxxxxx = var10001;
            spr_u2500__u2102_/* $VF was: spr─ℂ */(axxxxxxxxx, axxxxxxxxxxxx, axxxxxxxxxxxxx);
            axxxxxxxxxx = axxxxxxxxxxxx[0];
            axxxxxxxxxxx = axxxxxxxxxxxxx[0];
            step[0] = Math.abs(axxxxxxxxxx);
            if ((maxValue[0] - minValue[0]) / step[0] > 8.5) {
               spr_u2590__u2102_/* $VF was: spr▐ℂ */(step);
            }
         }

         label286: {
            if (axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
               direction[0] = 3;
               if (minValue[0] == 0.0 || maxValue[0] == minValue[0] && maxValue[0] > 0.0) {
                  axis.spr_u201C__u2018_/* $VF was: spr“‘ */(0.0);
                  direction[0] = 2;
                  calculateMinValue[0] = 0.0;
               }

               if (maxValue[0] == 0.0 || maxValue[0] == minValue[0] && maxValue[0] < 0.0) {
                  axis.spr_u2524__u2026_/* $VF was: spr┤… */(0.0);
                                    direction[0] = 1;
                  calculateMaxValue[0] = 0.0;
                  break label286;
               }
            } else {
               if (!axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
                                    direction[0] = 1;
                  calculateMaxValue[0] = axis.spr_u2510__u00A9_/* $VF was: spr┐© */();
                  maxValue[0] = axis.spr_u2510__u00A9_/* $VF was: spr┐© */();
                  break label286;
               }

               if (axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && !axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
                                    direction[0] = 2;
                  calculateMinValue[0] = axis.spr_u2551__u00A9_/* $VF was: spr║© */();
                  minValue[0] = axis.spr_u2551__u00A9_/* $VF was: spr║© */();
                  break label286;
               }

               direction[0] = 2;
               calculateMinValue[0] = axis.spr_u2551__u00A9_/* $VF was: spr║© */();
               calculateMaxValue[0] = axis.spr_u2510__u00A9_/* $VF was: spr┐© */();
               minValue[0] = axis.spr_u2551__u00A9_/* $VF was: spr║© */();
               maxValue[0] = axis.spr_u2510__u00A9_/* $VF was: spr┐© */();
               double axxxxxxxxx = sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(maxValue[0], minValue[0]);
               double axxxxxxxxxx = 0.0;
               double axxxxxxxxxxx = 0.0;
               var10000 = new double[1];
               var10002 = true;
               var10000[0] = axxxxxxxxxx;
               double[] axxxxxxxxxxxx = var10000;
               var10000 = new double[1];
               var10002 = true;
               var10000[0] = axxxxxxxxxxx;
               double[] axxxxxxxxxxxxx = var10000;
               spr_u2500__u2102_/* $VF was: spr─ℂ */(axxxxxxxxx, axxxxxxxxxxxx, axxxxxxxxxxxxx);
               axxxxxxxxxx = axxxxxxxxxxxx[0];
               axxxxxxxxxxx = axxxxxxxxxxxxx[0];
               step[0] = axxxxxxxxxx;
            }

                     }

         if ((!isDisplayAxisSameAsBar || spr_u2547__u2103_/* $VF was: spr╇℃ */(axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2583_/* $VF was: spr▃ */())) && axxxx != 0) {
            spr_u2553__u2103_/* $VF was: spr╓℃ */(
               axis,
               calculateMinValue[0],
               calculateMaxValue[0],
               step,
               direction[0],
               originalMaxValue,
               originalMinValue,
               (boolean)originalIsAutoMax,
               (boolean)originalIsAutoMin
            );
            return;
         }
      } else {
         step[0] = axis.spr_u2154__u2026_/* $VF was: spr⅔… */();
         if (spr_u2447__u2103_/* $VF was: spr⑇℃ */(axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2583_/* $VF was: spr▃ */())) {
            step[0] *= 100.0;
            axis.spr_u2021__u2018_/* $VF was: spr‡‘ */(step[0]);
         }

         calculateMinValue[0] = minValue[0];
         calculateMaxValue[0] = maxValue[0];
         if (maxValue[0] != minValue[0] && maxValue[0] > 0.0 && minValue[0] > 0.0) {
            double axxxx = maxValue[0] - minValue[0];
            double axxxxx = 0.0;
            double axxxxxx = 0.0;
            double[] var101 = new double[1];
            boolean var117 = true;
            var101[0] = axxxxx;
            double[] axxxxxxx = var101;
            var101 = new double[1];
            var117 = true;
            var101[0] = axxxxxx;
            double[] axxxxxxxx = var101;
            spr_u2500__u2102_/* $VF was: spr─ℂ */(axxxx, axxxxxxx, axxxxxxxx);
            axxxxx = axxxxxxx[0];
            axxxxxx = axxxxxxxx[0];
            if (!(minValue[0] / axxxx >= 5.0)) {
               if (axis.spr_u2510__u2026_/* $VF was: spr┐… */() && axis.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
                  axis.spr_u201C__u2018_/* $VF was: spr“‘ */(0.0);
                  minValue[0] = axis.spr_u2551__u00A9_/* $VF was: spr║© */();
               }

               calculateMinValue[0] = 0.0;
            } else {
               calculateMinValue[0] = minValue[0] - axxxxxx / 2.0;
               calculateMaxValue[0] = minValue[0] + axxxxxx;
               double var65;
               int axxxxxxxxx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(var65 = Math.abs(axxxxx));
               double var80;
               double var103 = var80 = 0.0;

               while (var103 < calculateMinValue[0]) {
                  var103 = var80 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(var80, axxxxxxxxx) + var65;
               }

               if (axis.spr_u2510__u2026_/* $VF was: spr┐… */() && axis.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
                  axxxxxxxxx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(step[0]);
                  double var86;
                  double var104 = var86 = 0.0;

                  while (var104 <= var80) {
                     var104 = var86 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(var86, axxxxxxxxx) + step[0];
                  }

                  axis.spr_u201C__u2018_/* $VF was: spr“‘ */(var86 - step[0]);
                  minValue[0] = axis.spr_u2551__u00A9_/* $VF was: spr║© */();
                  calculateMinValue[0] = axis.spr_u2551__u00A9_/* $VF was: spr║© */();
               }
            }
         } else if (maxValue[0] != minValue[0] && maxValue[0] < 0.0 && minValue[0] < 0.0) {
            double axxxx = minValue[0] - maxValue[0];
            double axxxxx = 0.0;
            double axxxxxx = 0.0;
            double[] var108 = new double[1];
            boolean var122 = true;
            var108[0] = axxxxx;
            double[] axxxxxxx = var108;
            var108 = new double[1];
            var122 = true;
            var108[0] = axxxxxx;
            double[] axxxxxxxx = var108;
            spr_u2500__u2102_/* $VF was: spr─ℂ */(axxxx, axxxxxxx, axxxxxxxx);
            axxxxx = axxxxxxx[0];
            axxxxxx = axxxxxxxx[0];
            if (!(minValue[0] / axxxx >= 5.0)) {
               if (axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
                  axis.spr_u2524__u2026_/* $VF was: spr┤… */(0.0);
                  maxValue[0] = axis.spr_u2510__u00A9_/* $VF was: spr┐© */();
               }

               calculateMaxValue[0] = 0.0;
            } else {
               calculateMaxValue[0] = maxValue[0] - axxxxxx / 2.0;
               calculateMinValue[0] = maxValue[0] + axxxxxx;
               double axxxxxxxxx;
               int axxxxxxxxxx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(axxxxxxxxx = Math.abs(axxxxx));
               double var79;
               double var99 = var79 = 0.0;

               while (var99 > calculateMaxValue[0]) {
                  var99 = var79 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(var79, axxxxxxxxxx) - axxxxxxxxx;
               }

               if (axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
                  axxxxxxxxxx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(step[0]);
                  double var85;
                  var99 = var85 = 0.0;

                  while (var99 >= var79) {
                     var99 = var85 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(var85, axxxxxxxxxx) - step[0];
                  }

                  axis.spr_u2524__u2026_/* $VF was: spr┤… */(var85 + step[0]);
                  maxValue[0] = axis.spr_u2510__u00A9_/* $VF was: spr┐© */();
                  calculateMaxValue[0] = axis.spr_u2510__u00A9_/* $VF was: spr┐© */();
               }
            }
         }

         if (axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
            direction[0] = 3;
            if (minValue[0] == 0.0) {
               axis.spr_u201C__u2018_/* $VF was: spr“‘ */(0.0);
               direction[0] = 2;
               calculateMinValue[0] = 0.0;
            }

            if (maxValue[0] == 0.0) {
               axis.spr_u2524__u2026_/* $VF was: spr┤… */(0.0);
               direction[0] = 1;
               calculateMaxValue[0] = 0.0;
               return;
            }
         } else {
            if (!axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
               direction[0] = 1;
               calculateMaxValue[0] = axis.spr_u2510__u00A9_/* $VF was: spr┐© */();
               maxValue[0] = axis.spr_u2510__u00A9_/* $VF was: spr┐© */();
               return;
            }

            if (axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && !axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
               direction[0] = 2;
               calculateMinValue[0] = axis.spr_u2551__u00A9_/* $VF was: spr║© */();
               minValue[0] = axis.spr_u2551__u00A9_/* $VF was: spr║© */();
               return;
            }

            direction[0] = 2;
            calculateMinValue[0] = axis.spr_u2551__u00A9_/* $VF was: spr║© */();
            calculateMaxValue[0] = axis.spr_u2510__u00A9_/* $VF was: spr┐© */();
            minValue[0] = axis.spr_u2551__u00A9_/* $VF was: spr║© */();
            maxValue[0] = axis.spr_u2510__u00A9_/* $VF was: spr┐© */();
         }
      }
   }

   private static void spr_u2013__u2109_/* $VF was: spr–℉ */(
      sprdmba axis,
      int direction,
      double step,
      double calculateMinValue,
      double calculateMaxValue,
      sprwvn scales,
      double originalMaxValue,
      double originalMinValue,
      boolean originalIsAutoMax,
      boolean originalIsAutoMin,
      boolean isPercentChart
   ) {
      sprlmba a;
      sprwvn var56;
      label253: {
         a = axis.spr_u252C__u2103_/* $VF was: spr┬℃ */();
         boolean ax = spr_u257D__u2103_/* $VF was: spr╽℃ */(axis.spr_u252C__u2103_/* $VF was: spr┬℃ */());
         char axx = sprpkja.spr_u2103__u2022__uFEFF__u2014_/* $VF was: spr℃•﻿— */(sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */().spr_u233C__u232C__uFEFF__u2014_/* $VF was: spr⌼⌬﻿— */());
         scales.clear();
         if (direction == 1) {
            double axxx = calculateMaxValue;
            int axxxx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(step);
            double var10000 = axxx;

            while (var10000 >= calculateMinValue || sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(calculateMinValue, axxx) < step) {
               axxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxx, axxxx);
               double var50;
               if (!axis.spr_u2510__u2026_/* $VF was: spr┐… */() && axxx < axis.spr_u2551__u00A9_/* $VF was: spr║© */()) {
                  var50 = axxx;
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axis.spr_u2551__u00A9_/* $VF was: spr║© */());
               } else {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axxx);
                  var50 = axxx;
               }

               var10000 = axxx = var50 - step;
            }

            if (originalIsAutoMin) {
               double axxxxx = 2.147483647E9;
               if (scales.size() > 0) {
                  axxxxx = (Double)scales.get(scales.size() - 1);
               }

               if (sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(originalMinValue, axxxxx) > step && sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxx, 5) != 0.0) {
                  axxxxx += step;
                  if ((originalMinValue - calculateMaxValue) / (axxxxx - calculateMaxValue) <= 0.9523809523809523) {
                     scales.remove(scales.size() - 1);
                  }
               } else if ((originalMinValue - calculateMaxValue) / (axxxxx - calculateMaxValue) > 0.9523809523809523
                  && sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxx, 5) != 0.0) {
                  axxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxx - step, axxxx);
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axxx);
               }
            }
         } else {
            if (direction == 2) {
               double axxx = calculateMinValue;
               int axxxx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(step);
               double var57 = axxx;

               while (var57 <= calculateMaxValue || axxx < calculateMaxValue + step) {
                  axxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxx, axxxx);
                  double var58;
                  if (!axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && axxx > axis.spr_u2510__u00A9_/* $VF was: spr┐© */()) {
                     var58 = axxx;
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axis.spr_u2510__u00A9_/* $VF was: spr┐© */());
                  } else {
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axxx);
                     var58 = axxx;
                  }

                  var57 = axxx = var58 + step;
               }

               label170: {
                  if (originalIsAutoMax) {
                     double axxxxx = -2.1474836E9F;
                     if (scales.size() > 0) {
                        axxxxx = (Double)scales.get(scales.size() - 1);
                     }

                     if (sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(axxxxx, originalMaxValue) > step && axxxxx != 0.0) {
                        axxxxx -= step;
                        if ((originalMaxValue - calculateMinValue) / (axxxxx - calculateMinValue) <= 0.9523809523809523) {
                           var56 = scales;
                           scales.remove(scales.size() - 1);
                           break label170;
                        }
                     } else if ((originalMaxValue - calculateMinValue) / (axxxxx - calculateMinValue) > 0.9523809523809523 && axxxxx != 0.0) {
                        axxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxx + step, axxxx);
                        sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axxx);
                     }
                  }

                  var56 = scales;
               }

               if ((Double)var56.get(scales.size() - 1) > originalMaxValue + step && a.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2447_) {
                  scales.removeAt(scales.size() - 1);
               }

               var56 = scales;
               scales.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
               break label253;
            }

            double axxx = 0.0;
            int axxxx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(step);
            double var51 = axxx;

            while (var51 <= calculateMaxValue || sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(axxx, calculateMaxValue) < step) {
               axxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxx, axxxx);
               double var52;
               if (!axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && axxx > axis.spr_u2510__u00A9_/* $VF was: spr┐© */()) {
                  var52 = axxx;
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axis.spr_u2510__u00A9_/* $VF was: spr┐© */());
               } else {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axxx);
                  var52 = axxx;
               }

               var51 = axxx = var52 + step;
            }

            label226: {
               if (originalIsAutoMax) {
                  double axxxxx = -2.1474836E9F;
                  if (scales.size() > 0) {
                     axxxxx = (Double)scales.get(scales.size() - 1);
                  }

                  if (axxxxx - originalMaxValue > step) {
                     axxxxx -= step;
                     if ((originalMaxValue - originalMinValue) / (axxxxx - originalMinValue) <= 0.9523809523809523) {
                        var56 = scales;
                        scales.remove(scales.size() - 1);
                        break label226;
                     }
                  } else if ((originalMaxValue - originalMinValue) / (axxxxx - originalMinValue) > 0.9523809523809523) {
                     axxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxx + step, axxxx);
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axxx);
                  }
               }

               var56 = scales;
            }

            var56.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
            double var54 = axxx = 0.0 - step;

            while (var54 >= calculateMinValue || sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(calculateMinValue, axxx) < step) {
               axxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxx, axxxx);
               double var55;
               if (!axis.spr_u2510__u2026_/* $VF was: spr┐… */() && axxx < axis.spr_u2551__u00A9_/* $VF was: spr║© */()) {
                  var55 = axxx;
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axis.spr_u2551__u00A9_/* $VF was: spr║© */());
               } else {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axxx);
                  var55 = axxx;
               }

               var54 = axxx = var55 - step;
            }

            if (originalIsAutoMin) {
               double axxxxx = 2.147483647E9;
               if (scales.size() > 0) {
                  axxxxx = (Double)scales.get(scales.size() - 1);
               }

               if (originalMinValue - axxxxx > step) {
                  axxxxx += step;
                  if ((originalMinValue - originalMaxValue) / (axxxxx - originalMaxValue) <= 0.9523809523809523) {
                     var56 = scales;
                     scales.remove(scales.size() - 1);
                     break label253;
                  }
               } else if ((originalMinValue - originalMaxValue) / (axxxxx - originalMaxValue) > 0.9523809523809523) {
                  axxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxx - step, axxxx);
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axxx);
               }
            }
         }

         var56 = scales;
      }

      if (var56.size() >= 2) {
         if ((isPercentChart || spr_u257D__u2103_/* $VF was: spr╽℃ */(a))
            && (Double)scales.get(0) >= originalMaxValue + step
            && (Double)scales.get(0) != 0.0
            && originalIsAutoMax
            && scales.size() >= 3) {
            scales.remove(0);
         }

         if ((isPercentChart || spr_u257D__u2103_/* $VF was: spr╽℃ */(a))
            && (Double)scales.get(scales.size() - 1) <= sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(originalMinValue, step)
            && (Double)scales.get(scales.size() - 1) != 0.0
            && originalIsAutoMin
            && scales.size() >= 3) {
            scales.remove(scales.size() - 1);
         }
      }

      if (scales.size() > 0) {
         if (axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2534_/* $VF was: spr┴ */(0).spr_u2503__u00B6_/* $VF was: spr┃¶ */() != null
            && axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2534_/* $VF was: spr┴ */(0).spr_u2503__u00B6_/* $VF was: spr┃¶ */().spr_u2159__u00B6_/* $VF was: spr⅙¶ */()
               > 0.0
            && (axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u00B6_ || axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u2020_)) {
            double ax = 0.0;
            int axx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(step);
            ax = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(sprpkja.spr_u250A__u2019_/* $VF was: spr┊’ */(scales.get(0)) + step, axx);
            scales.add(0, ax);
         }

         if (axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2534_/* $VF was: spr┴ */(0).spr_u2536__u00B6_/* $VF was: spr┶¶ */() != null
            && axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2534_/* $VF was: spr┴ */(0).spr_u2536__u00B6_/* $VF was: spr┶¶ */().spr_u2159__u00B6_/* $VF was: spr⅙¶ */()
               > 0.0
            && (axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u203C_ || axis.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u2026_)) {
            double ax = 0.0;
            int axx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(step);
            ax = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(sprpkja.spr_u250A__u2019_/* $VF was: spr┊’ */(scales.get(0)) + step, axx);
            if (originalIsAutoMax) {
               scales.add(0, ax);
            }
         }
      }
   }

   private static void spr_u00B6__u2103_/* $VF was: spr¶℃ */(
      sprdmba axis,
      int direction,
      double step,
      double calculateMinValue,
      double calculateMaxValue,
      sprwvn scales,
      double originalMaxValue,
      double originalMinValue,
      boolean originalIsAutoMax,
      boolean originalIsAutoMin,
      boolean isPercentChart
   ) {
      sprlmba a;
      sprwvn var48;
      label197: {
         a = axis.spr_u252C__u2103_/* $VF was: spr┬℃ */();
         boolean ax = spr_u257D__u2103_/* $VF was: spr╽℃ */(axis.spr_u252C__u2103_/* $VF was: spr┬℃ */());
         char axx = sprpkja.spr_u2103__u2022__uFEFF__u2014_/* $VF was: spr℃•﻿— */(sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */().spr_u233C__u232C__uFEFF__u2014_/* $VF was: spr⌼⌬﻿— */());
         scales.clear();
         if (direction == 1) {
            double axxx = calculateMaxValue;
            int axxxx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(step);
            double var10000 = axxx;

            while (var10000 >= calculateMinValue || calculateMinValue - axxx < step) {
               axxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxx, axxxx);
               double var44;
               if (!originalIsAutoMin && axxx < axis.spr_u2551__u00A9_/* $VF was: spr║© */()) {
                  var44 = axxx;
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axis.spr_u2551__u00A9_/* $VF was: spr║© */());
               } else {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axxx);
                  var44 = axxx;
               }

               var10000 = axxx = var44 - step;
            }

            if (originalIsAutoMin) {
               double axxxxx = 2.147483647E9;
               if (scales.size() > 0) {
                  axxxxx = (Double)scales.get(scales.size() - 1);
               }

               if (originalMinValue - axxxxx > step && sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxx, 5) != 0.0) {
                  axxxxx += step;
                  if ((originalMinValue - calculateMaxValue) / (axxxxx - calculateMaxValue) <= 0.9523809523809523) {
                     scales.remove(scales.size() - 1);
                  }
               } else if ((originalMinValue - calculateMaxValue) / (axxxxx - calculateMaxValue) > 0.9523809523809523
                  && sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxx, 5) != 0.0) {
                  axxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxx - step, axxxx);
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axxx);
               }
            }
         } else {
            if (direction == 2) {
               double axxx = calculateMinValue;
               int axxxx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(step);
               double var49 = axxx;

               while (var49 <= calculateMaxValue || axxx < calculateMaxValue + step) {
                  axxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxx, axxxx);
                  double var50;
                  if (!originalIsAutoMax && axxx > axis.spr_u2510__u00A9_/* $VF was: spr┐© */()) {
                     var50 = axxx;
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axis.spr_u2510__u00A9_/* $VF was: spr┐© */());
                  } else {
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axxx);
                     var50 = axxx;
                  }

                  var49 = axxx = var50 + step;
               }

               label132: {
                  if (originalIsAutoMax) {
                     double axxxxx = -2.1474836E9F;
                     if (scales.size() > 0) {
                        axxxxx = (Double)scales.get(scales.size() - 1);
                     }

                     if (axxxxx - originalMaxValue > step && axxxxx != 0.0) {
                        axxxxx -= step;
                        if ((originalMaxValue - calculateMinValue) / (axxxxx - calculateMinValue) <= 0.9523809523809523) {
                           var48 = scales;
                           scales.remove(scales.size() - 1);
                           break label132;
                        }
                     } else if ((originalMaxValue - calculateMinValue) / (axxxxx - calculateMinValue) > 0.9523809523809523 && axxxxx != 0.0) {
                        axxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxx + step, axxxx);
                        sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axxx);
                     }
                  }

                  var48 = scales;
               }

               var48.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
               var48 = scales;
               break label197;
            }

            double axxx = 0.0;
            int axxxx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(step);

            for (double var45 = axxx; var45 <= calculateMaxValue || axxx - calculateMaxValue < step; var45 = axxx) {
               axxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxx, axxxx);
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axxx);
               axxx += step;
            }

            label170: {
               if (originalIsAutoMax) {
                  double axxxxx = -2.1474836E9F;
                  if (scales.size() > 0) {
                     axxxxx = (Double)scales.get(scales.size() - 1);
                  }

                  if (axxxxx - originalMaxValue > step) {
                     axxxxx -= step;
                     if ((originalMaxValue - originalMinValue) / (axxxxx - originalMinValue) <= 0.9523809523809523) {
                        var48 = scales;
                        scales.remove(scales.size() - 1);
                        break label170;
                     }
                  } else if ((originalMaxValue - originalMinValue) / (axxxxx - originalMinValue) > 0.9523809523809523) {
                     axxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxx + step, axxxx);
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axxx);
                  }
               }

               var48 = scales;
            }

            var48.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();

            for (double var47 = axxx = 0.0 - step; var47 >= calculateMinValue || calculateMinValue - axxx < step; var47 = axxx) {
               axxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxx, axxxx);
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axxx);
               axxx -= step;
            }

            if (originalIsAutoMin) {
               double axxxxx = 2.147483647E9;
               if (scales.size() > 0) {
                  axxxxx = (Double)scales.get(scales.size() - 1);
               }

               if (originalMinValue - axxxxx > step) {
                  axxxxx += step;
                  if ((originalMinValue - originalMaxValue) / (axxxxx - originalMaxValue) <= 0.9523809523809523) {
                     var48 = scales;
                     scales.remove(scales.size() - 1);
                     break label197;
                  }
               } else if ((originalMinValue - originalMaxValue) / (axxxxx - originalMaxValue) > 0.9523809523809523) {
                  axxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxx - step, axxxx);
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(scales, axxx);
               }
            }
         }

         var48 = scales;
      }

      if (var48.size() >= 2) {
         if ((isPercentChart || spr_u257D__u2103_/* $VF was: spr╽℃ */(a))
            && (Double)scales.get(0) >= originalMaxValue + step
            && (Double)scales.get(0) != 0.0
            && originalIsAutoMax
            && scales.size() > 3) {
            scales.remove(0);
         }

         if ((isPercentChart || spr_u257D__u2103_/* $VF was: spr╽℃ */(a))
            && (Double)scales.get(scales.size() - 1) <= originalMinValue - step
            && (Double)scales.get(scales.size() - 1) != 0.0
            && originalIsAutoMin
            && scales.size() > 3) {
            scales.remove(scales.size() - 1);
         }
      }
   }


   private static void spr_u2026__u2109_/* $VF was: spr…℉ */(sprdmba axis) {
      if (!axis.spr_u2510__u2026_/* $VF was: spr┐… */()) {
         if (axis.spr_u2551__u00A9_/* $VF was: spr║© */() < 0.0) {
            throw new IllegalArgumentException(
               sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u0004*;%\u00011\bd\u0002\"M\u001cM%\u0015-\u001ed\u000e%\u0003c\u0019d\u000f!M*\b#\f0\u00042\be")
            );
         }

         if (!axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && axis.spr_u2551__u00A9_/* $VF was: spr║© */() > axis.spr_u2510__u00A9_/* $VF was: spr┐© */()) {
            throw new IllegalArgumentException(
               sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "$O\u0011x\bB\u001cKI\u000e\u0006HIvIO\u0011G\u001a\u000e\u0004[\u001aZIL\f\u000e\u000e\\\fO\u001d\u000e\u001dF\b@Ic\u0000@?O\u0005[\f\u000eIA\u000f\u000e1\u000e\bV\u0000]H"
               )
            );
         }
      }

      if (!axis.spr_u244A__u2026_/* $VF was: spr⑊… */() && axis.spr_u2510__u00A9_/* $VF was: spr┐© */() < 0.0) {
         throw new IllegalArgumentException(
            sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */(" %\u0015\u0012\f(\u0018!Md\u0002\"M\u001cM%\u0015-\u001ed\u000e%\u0003c\u0019d\u000f!M*\b#\f0\u00042\be")
         );
      }

      if (axis.spr_u2154__u2026_/* $VF was: spr⅔… */() > 0.0
         && axis.spr_u233B__u2018_/* $VF was: spr⌻‘ */().spr_u2540_/* $VF was: spr╀ */() >= axis.spr_u203C__u2018_/* $VF was: spr‼‘ */().spr_u2540_/* $VF was: spr╀ */()) {
         axis.spr_u2022__u2026_/* $VF was: spr•… */(false);
      }

      if (axis.spr_u2505__u2026_/* $VF was: spr┅… */() > 0.0
         && axis.spr_u215B__u2026_/* $VF was: spr⅛… */().spr_u2540_/* $VF was: spr╀ */() >= axis.spr_u203C__u2018_/* $VF was: spr‼‘ */().spr_u2540_/* $VF was: spr╀ */()) {
         axis.spr_u201D__u2018_/* $VF was: spr”‘ */(false);
      }

      if (!axis.spr_u2592__u2026_/* $VF was: spr▒… */()) {
         if (axis.spr_u2154__u2026_/* $VF was: spr⅔… */() <= 0.0) {
            throw new IllegalArgumentException(
               sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\bD\u0006\\<@\u0000ZIC\u001c]\u001d\u000e\u000bKII\u001bK\bZIZ\u0001O\u0007\u000e\u0013K\u001bAH")
            );
         }

         if (axis.spr_u203C__u2018_/* $VF was: spr‼‘ */() == sprozaa.spr_u2026_ && axis.spr_u233B__u2018_/* $VF was: spr⌻‘ */() == sprozaa.spr_u201D_) {
            throw new IllegalArgumentException(
               sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\f.\u000268*\u00040>'\f(\bd\u000e%\u0003d\u0003+\u0019d\u000f!M\u0000\f=\u001ee")
            );
         }

         if (axis.spr_u203C__u2018_/* $VF was: spr‼‘ */() == sprozaa.spr_u2018_
            && (axis.spr_u233B__u2018_/* $VF was: spr⌻‘ */() == sprozaa.spr_u201D_ || axis.spr_u233B__u2018_/* $VF was: spr⌻‘ */() == sprozaa.spr_u2026_)) {
            throw new IllegalArgumentException(
               sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("$O\u0003A\u001b{\u0007G\u001d}\nO\u0005KIM\b@I@\u0006ZIL\f\u000e-O\u0010]IA\u001b\u000e$A\u0007Z\u0001]H")
            );
         }
      }

      if (!axis.spr_u2326__u2026_/* $VF was: spr⌦… */()) {
         if (axis.spr_u2505__u2026_/* $VF was: spr┅… */() <= 0.0) {
            throw new IllegalArgumentException(
               sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */(" -\u0003+\u001f\u0011\u0003-\u0019d\u00001\u001e0M&\bd\n6\b%\u0019d\u0019,\f*M>\b6\u0002e")
            );
         }

         if (axis.spr_u203C__u2018_/* $VF was: spr‼‘ */() == sprozaa.spr_u2026_ && axis.spr_u215B__u2026_/* $VF was: spr⅛… */() == sprozaa.spr_u201D_) {
            throw new IllegalArgumentException(sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("$G\u0007A\u001b{\u0007G\u001d}\nO\u0005KIM\b@I@\u0006ZIL\f\u000e-O\u0010]H"));
         }

         if (axis.spr_u203C__u2018_/* $VF was: spr‼‘ */() == sprozaa.spr_u2018_
            && (axis.spr_u215B__u2026_/* $VF was: spr⅛… */() == sprozaa.spr_u201D_ || axis.spr_u215B__u2026_/* $VF was: spr⅛… */() == sprozaa.spr_u2026_)) {
            throw new IllegalArgumentException(
               sprfxia.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\t\u0004*\u000268*\u00040>'\f(\bd\u000e%\u0003d\u0003+\u0019d\u000f!M\u0000\f=\u001ed\u00026M\t\u0002*\u0019,\u001ee"
               )
            );
         }
      }

      if (!axis.spr_u2592__u2026_/* $VF was: spr▒… */()
         && !axis.spr_u2326__u2026_/* $VF was: spr⌦… */()
         && sprquba.spr_u2514__u2103_/* $VF was: spr└℃ */(
               axis.spr_u203C__u2018_/* $VF was: spr‼‘ */(),
               axis.spr_u233B__u2018_/* $VF was: spr⌻‘ */(),
               (int)axis.spr_u2154__u2026_/* $VF was: spr⅔… */(),
               1,
               axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2503__u2026_/* $VF was: spr┃… */()
            )
            < sprquba.spr_u2514__u2103_/* $VF was: spr└℃ */(
               axis.spr_u203C__u2018_/* $VF was: spr‼‘ */(),
               axis.spr_u215B__u2026_/* $VF was: spr⅛… */(),
               (int)axis.spr_u2505__u2026_/* $VF was: spr┅… */(),
               1,
               axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2503__u2026_/* $VF was: spr┃… */()
            )) {
         throw new IllegalArgumentException(
            sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("$G\u0007A\u001b{\u0007G\u001d\u000e\nO\u0007\t\u001d\u000e\u000bKI[\u001aK\r\u000eH")
         );
      }
   }

   private static int spr_u2046__u2103_/* $VF was: spr⁆℃ */(double val) {
      return val >= 0.0 ? (int)Math.ceil(val) : -((int)Math.ceil(-val));
   }

   private static boolean spr_u2554__u2103_/* $VF was: spr╔℃ */(sprxaba type) {
      switch (sprjvba.spr_u203C_[type.ordinal()]) {
         case 16:
         case 17:
         case 18:
         case 19:
         case 24:
         case 36:
         case 40:
         case 43:
         case 46:
         case 49:
         case 55:
         case 56:
         case 57:
         case 58:
            return true;
         case 20:
         case 21:
         case 22:
         case 23:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 37:
         case 38:
         case 39:
         case 41:
         case 42:
         case 44:
         case 45:
         case 47:
         case 48:
         case 50:
         case 51:
         case 52:
         case 53:
         case 54:
         default:
            return false;
      }
   }

   private static float spr_uFE3C__u2103_/* $VF was: spr︼℃ */(sprdmba axis, sprqrba firstSeries, float axisWidth) {
      sprxaba a = firstSeries.spr_u258D__u2103_/* $VF was: spr▍℃ */();
      sprkqba ax = axis.spr_u2588__u3004_/* $VF was: spr█〄 */();
      sprloba axx;
      sprloba var10000 = axx = firstSeries.spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(0);
      String axxx = var10000.spr_u2579__u2026_/* $VF was: spr╹… */();
      boolean axxxx = var10000.spr_u2447__u2026_/* $VF was: spr⑇… */();
      int axxxxx = 0;
      if (ax.spr_u2158__u00A7_/* $VF was: spr⅘§ */() && axx != null) {
         axxxxx = 1;
      }

      float axxxxxx = 2.1474836E9F;

      int axxxxxxx;
      for (int var18 = axxxxxxx = 0; var18 < axis.spr_u00AC_.size(); var18 = ++axxxxxxx) {
         double axxxxxxxx = (Double)axis.spr_u00AC_.get(axxxxxxx);
         if (a == sprxaba.spr_u222E_ || a == sprxaba.spr_u2507_) {
            axxxxxxxx /= 100.0;
            axxx = sprceaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001eL");
         }

         String axxxxxxxxx = "";
         axxxxxxxx *= Math.pow(10.0, axis.spr_u2449__u3004_/* $VF was: spr⑉〄 */().spr_u322F__u20E0__u00B6_/* $VF was: spr㈯⃠¶ */().spr_u2540_/* $VF was: spr╀ */());
         if (axxxxx != 0) {
            axxxxxxxxx = sprilba.spr_u224B__u2102_/* $VF was: spr≋ℂ */(axxxxxxxx, axxx, axxxx);
         } else {
            axxxxxxxxx = sprquba.spr_u2513__u2103_/* $VF was: spr┓℃ */(axis, axxxxxxxx);
         }

         sprlfja axxxxxxxxxx = new sprlfja(
            axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(), axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         );
         sprlfja axxxxxxxxxxx;
         if ((axxxxxxxxxxx = sprzdba.spr_u322F__u20E0__u2102_/* $VF was: spr㈯⃠ℂ */(
                  axis.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2243__u2026_/* $VF was: spr≃… */(),
                  axxxxxxxxx,
                  ax.spr_u250C__u00B6_/* $VF was: spr┌¶ */(),
                  ax.spr_u250B__u00AC_/* $VF was: spr┋¬ */(),
                  axxxxxxxxxx,
                  sprwjba.spr_u2021_,
                  sprwjba.spr_u2021_
               ))
               .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
            < axxxxxx) {
            axxxxxx = axxxxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         }
      }

      return axxxxxx;
   }
}
