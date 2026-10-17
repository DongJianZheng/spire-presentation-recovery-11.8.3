package com.spire.presentation.packages;


import com.spire.presentation.packages.sprdmba;
import com.spire.presentation.packages.sprdrja;
import com.spire.presentation.packages.spregba;
import com.spire.presentation.packages.sprijba;
import com.spire.presentation.packages.sprlmba;
import com.spire.presentation.packages.sprlrba;
import com.spire.presentation.packages.sproaba;
import com.spire.presentation.packages.sprozaa;
import com.spire.presentation.packages.sprpeja;
import com.spire.presentation.packages.sprquba;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprxaa;
import com.spire.presentation.packages.sprxaba;
import com.spire.presentation.packages.sprykba;
public final class sprwaba {
   public static void spr_u2504__u2102_/* $VF was: spr┄ℂ */(sprlmba sprlmba, sprpeja sprpeja, boolean i) {
      if (!spr_u2503__u2102_/* $VF was: spr┃ℂ */(sprlmba)) {
         double a = sprlmba.spr_u222D__u2018_/* $VF was: spr∭‘ */() / 100.0;
         double ax = sprlmba.spr_u232E__u2026_/* $VF was: spr⌮… */() / 100.0;
         double d2 = sprlmba.spr_u232E__u00B6_/* $VF was: spr⌮¶ */() / 100.0;
         int axx = 0;
         int axxx = sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u251A__u2109_/* $VF was: spr┚℉ */();
         int axxxx = sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2593__u00AC_/* $VF was: spr▓¬ */();
         if (spr_u2532__u2102_/* $VF was: spr┲ℂ */(sprlmba.spr_u2583_/* $VF was: spr▃ */())) {
            axxxx = 1;
         }

         if (sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u25A5__u2026_/* $VF was: spr▥… */() == sproaba.spr_u2031_) {
            if (spr_u252C__u2102_/* $VF was: spr┬ℂ */(sprlmba.spr_u2583_/* $VF was: spr▃ */())) {
               if (!sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u215A__u00B6_/* $VF was: spr⅚¶ */() && !sprlmba.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
                  if ((
                        axx = sprquba.spr_u2512__u2103_/* $VF was: spr┒℃ */(
                           sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u203C__u2018_/* $VF was: spr‼‘ */(),
                           (int)sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2510__u00A9_/* $VF was: spr┐© */(),
                           (int)sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2551__u00A9_/* $VF was: spr║© */(),
                           sprlmba.spr_u2503__u2026_/* $VF was: spr┃… */()
                        )
                     )
                     == 0) {
                     axx = 1;
                  }
               } else {
                  axx = sprquba.spr_u2512__u2103_/* $VF was: spr┒℃ */(
                        sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u203C__u2018_/* $VF was: spr‼‘ */(),
                        (int)sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2510__u00A9_/* $VF was: spr┐© */(),
                        (int)sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2551__u00A9_/* $VF was: spr║© */(),
                        sprlmba.spr_u2503__u2026_/* $VF was: spr┃… */()
                     )
                     + 1;
               }
            } else {
               axx = sprquba.spr_u2512__u2103_/* $VF was: spr┒℃ */(
                     sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u203C__u2018_/* $VF was: spr‼‘ */(),
                     (int)sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2510__u00A9_/* $VF was: spr┐© */(),
                     (int)sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2551__u00A9_/* $VF was: spr║© */(),
                     sprlmba.spr_u2503__u2026_/* $VF was: spr┃… */()
                  )
                  + 1;
            }
         } else if (spr_u252C__u2102_/* $VF was: spr┬ℂ */(sprlmba.spr_u2583_/* $VF was: spr▃ */())) {
            if (!sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u215A__u00B6_/* $VF was: spr⅚¶ */() && !sprlmba.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
               if ((axx = axxx - 1) == 0) {
                  axx = 1;
               }
            } else {
               axx = axxx;
            }
         } else {
            axx = axxx;
         }

         double d3 = 0.0;
         sprlmba sprlmbax;
         if (!spr_u2019__u2103_/* $VF was: spr’℃ */(sprlmba)) {
            d3 = axx * (axxxx + d2) / (a + ax * a);
            sprlmbax = sprlmba;
         } else {
            d3 = axx / (axxxx * a);
            sprlmbax = sprlmba;
         }

         double d4 = Math.abs(Math.sin(sprlmbax.spr_u2545__u2026_/* $VF was: spr╅… */() * Math.PI / 180.0));
         int axxxxx;
         if ((axxxxx = sprlmba.spr_u250C__u00B6_/* $VF was: spr┌¶ */() % 90) >= 45) {
            axxxxx = 90 - axxxxx;
         }

         double d5 = Math.sin(axxxxx * Math.PI / 180.0);
         int axxxxxx = sprlmba.spr_u250C__u00B6_/* $VF was: spr┌¶ */() / 45;
         if (sprlmba.spr_u215B__u00B6_/* $VF was: spr⅛¶ */()) {
            float f1 = 1.0F;
            if (sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 1
               && (
                  sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u21A0_
                     || sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u246B_
                     || sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2021_
                     || sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u21C7_
               )) {
               f1 = 0.67F;
            }

            double d7 = 0.0;
            double d8 = 0.0;
            double d10 = 0.0;
            double d12 = 0.0;
            double d16;
            switch (axxxxxx) {
               case 0:
               case 3:
               case 4:
               case 7:
               case 8:

                  if (!i) {
                     d7 = sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / (1.0 + d5 / d3);
                     d10 = sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                        / (sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * d4 / d3 + sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                     d16 = d7;
                  } else {
                     d7 = sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                        / (sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * d5 / d3 + sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     d10 = sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / (1.0 + d4 / d3);
                     d16 = d7;
                  }
                  break;
               case 1:
               case 2:
               case 5:
               case 6:
                  d7 = sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / (1.0 / d3 + d5);
                  d10 = sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                     / (sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * d4 + sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
               default:
                  d16 = d7;
            }

            d8 = d16 * sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            d12 = d10 * sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            if (d8 < d12) {
               sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2339__u00AC_/* $VF was: spr⌹¬ */((float)d7);
               sprlmbax = sprlmba;
               sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2581__u2539_/* $VF was: spr▁┹ */((float)d8);
            } else {
               sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2339__u00AC_/* $VF was: spr⌹¬ */((float)d10);
               sprlmbax = sprlmba;
               sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2581__u2539_/* $VF was: spr▁┹ */((float)d12);
            }

            sprlmbax.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2581__u2539_/* $VF was: spr▁┹ */(sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * f1);
            sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */()
               .spr_u2578__u25A2_/* $VF was: spr╸▢ */(
                  !i
                     ? (float)(sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / d3)
                     : (float)(sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / d3)
               );
            sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */()
               .spr_u25A0__u253F_/* $VF was: spr■┿ */(
                  sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                     + (sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()) / 2.0F
               );
            sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */()
               .spr_u2514__u253F_/* $VF was: spr└┿ */(
                  sprpeja.spr_u3181_() + sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                     - (sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) / 2.0F
               );
         } else {
            double axxxxxxx = sprlmba.spr_u253D__u2026_/* $VF was: spr┽… */() / 100.0;
            if (sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 1
               && (
                  sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u21A0_
                     || sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u246B_
                     || sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2021_
                     || sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u21C7_
               )) {
               float f = 0.67F;
               axxxxxxx *= f;
            }

            double d14 = 0.0;
            double d9 = 0.0;
            double d11 = 0.0;
            double d13 = 0.0;
            boolean flag;
            switch (axxxxxx) {
               case 0:
               case 3:
               case 4:
               case 7:
               case 8:

                  if (!i) {
                     d14 = sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / (1.0 + d5 / d3);
                     d11 = sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / (axxxxxxx + d4 / d3);
                     flag = (boolean)i;
                  } else {
                     d14 = sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / (1.0 + d5 / d3 / axxxxxxx);
                     d11 = sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * axxxxxxx / (1.0 + d4 / d3);
                     flag = (boolean)i;
                  }
                  break;
               case 1:
               case 2:
               case 5:
               case 6:
                  d14 = sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / (1.0 / d3 + d5);
                  d11 = sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / (d4 + axxxxxxx);
               default:
                  flag = (boolean)i;
            }

            double d15;
            if (!flag) {
               d9 = d14 * axxxxxxx;
               d13 = d11 * axxxxxxx;
               d15 = d9;
            } else {
               d9 = d14 / axxxxxxx;
               d13 = d11 / axxxxxxx;
               d15 = d9;
            }

            if (d15 < d13) {
               sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2339__u00AC_/* $VF was: spr⌹¬ */((float)d14);
               sprlmbax = sprlmba;
               sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2581__u2539_/* $VF was: spr▁┹ */((float)d9);
            } else {
               sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2339__u00AC_/* $VF was: spr⌹¬ */((float)d11);
               sprlmbax = sprlmba;
               sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2581__u2539_/* $VF was: spr▁┹ */((float)d13);
            }

            sprlmbax.spr_u201C__u3004_/* $VF was: spr“〄 */()
               .spr_u2578__u25A2_/* $VF was: spr╸▢ */(
                  !i
                     ? (float)(sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / d3)
                     : (float)(sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / d3)
               );
            sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */()
               .spr_u25A0__u253F_/* $VF was: spr■┿ */(
                  sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                     + (sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()) / 2.0F
               );
            sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */()
               .spr_u2514__u253F_/* $VF was: spr└┿ */(
                  sprpeja.spr_u3181_() + sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                     - (sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) / 2.0F
               );
         }
      }
   }

   public static void spr_u2042__u2103_/* $VF was: spr⁂℃ */(sprxaa sprxaa, sprlmba sprlmba, boolean i) {
      if (!spr_u2503__u2102_/* $VF was: spr┃ℂ */(sprlmba) && !sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u25A5__u3004_/* $VF was: spr▥〄 */()) {
         float a = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u253D__u2103_/* $VF was: spr┽℃ */();
         float f1 = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u3181_();
         sprsuja ax = new sprsuja(a, f1);
         int axx;
         if ((axx = sprlmba.spr_u250C__u00B6_/* $VF was: spr┌¶ */() % 90) >= 45) {
            axx = 90 - axx;
         }

         float axxx;
         float f3;
         int axxxx;
         float f8;
         switch (axxxx = sprlmba.spr_u250C__u00B6_/* $VF was: spr┌¶ */() / 45) {
            case 0:
            case 3:
            case 4:
            case 7:
            case 8:

               axxx = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               f8 = f3 = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
               break;
            case 1:
            case 2:
            case 5:
            case 6:
            default:
               axxx = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
               f8 = f3 = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         }

         float f4 = f8 * (float)Math.sin(axx * Math.PI / 180.0);
         float f5 = f3 * (float)Math.sin(sprlmba.spr_u2545__u2026_/* $VF was: spr╅… */() * Math.PI / 180.0);
         sprsuja[] asprsuja3 = new sprsuja[8];
         boolean flag6 = true;
         sprsuja[] axxx__local277_20 = asprsuja3;
         spregba.spr_u258E__u322B__u20E1_/* $VF was: spr▎㈫⃡ */(axxx__local277_20);
         sprsuja[] asprsuja4;
         switch (axxxx) {
            case 0:
            case 8:
               asprsuja4 = axxx__local277_20;


               axxx__local277_20[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (axxx + f4) / 2.0F);
               axxx__local277_20[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxx);
               axxx__local277_20[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f4);
               axxx__local277_20[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f4);
               axxx__local277_20[0].spr_u2514__u253F_/* $VF was: spr└┿ */(ax.spr_u3181_() + f5 / 2.0F);
               axxx__local277_20[1].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[0].spr_u3181_());
               axxx__local277_20[2].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[1].spr_u3181_() - f5);
               axxx__local277_20[3].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[2].spr_u3181_());
               break;
            case 1:
               asprsuja4 = axxx__local277_20;
               axxx__local277_20[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (axxx + f4) / 2.0F);
               axxx__local277_20[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f4);
               axxx__local277_20[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxx);
               axxx__local277_20[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxx);
               axxx__local277_20[0].spr_u2514__u253F_/* $VF was: spr└┿ */(ax.spr_u3181_() - f5 / 2.0F);
               axxx__local277_20[1].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[0].spr_u3181_() + f5);
               axxx__local277_20[2].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[1].spr_u3181_());
               axxx__local277_20[3].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[0].spr_u3181_());
               break;
            case 2:
               asprsuja4 = axxx__local277_20;
               axxx__local277_20[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (axxx + f4) / 2.0F);
               axxx__local277_20[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f4);
               axxx__local277_20[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxx);
               axxx__local277_20[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxx);
               axxx__local277_20[0].spr_u2514__u253F_/* $VF was: spr└┿ */(ax.spr_u3181_() - f5 / 2.0F);
               axxx__local277_20[1].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[0].spr_u3181_() + f5);
               axxx__local277_20[2].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[1].spr_u3181_());
               axxx__local277_20[3].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[0].spr_u3181_());
               break;
            case 3:
               asprsuja4 = axxx__local277_20;
               axxx__local277_20[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (axxx + f4) / 2.0F);
               axxx__local277_20[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxx);
               axxx__local277_20[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f4);
               axxx__local277_20[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxx);
               axxx__local277_20[0].spr_u2514__u253F_/* $VF was: spr└┿ */(ax.spr_u3181_() - f5 / 2.0F);
               axxx__local277_20[1].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[0].spr_u3181_());
               axxx__local277_20[2].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[1].spr_u3181_() + f5);
               axxx__local277_20[3].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[2].spr_u3181_());
               break;
            case 4:
               asprsuja4 = axxx__local277_20;
               axxx__local277_20[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (axxx + f4) / 2.0F);
               axxx__local277_20[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axxx);
               axxx__local277_20[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f4);
               axxx__local277_20[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxx);
               axxx__local277_20[0].spr_u2514__u253F_/* $VF was: spr└┿ */(ax.spr_u3181_() - f5 / 2.0F);
               axxx__local277_20[1].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[0].spr_u3181_());
               axxx__local277_20[2].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[1].spr_u3181_() + f5);
               axxx__local277_20[3].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[2].spr_u3181_());
               break;
            case 5:
               asprsuja4 = axxx__local277_20;
               axxx__local277_20[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (axxx + f4) / 2.0F);
               axxx__local277_20[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f4);
               axxx__local277_20[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axxx);
               axxx__local277_20[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axxx);
               axxx__local277_20[0].spr_u2514__u253F_/* $VF was: spr└┿ */(ax.spr_u3181_() + f5 / 2.0F);
               axxx__local277_20[1].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[0].spr_u3181_() - f5);
               axxx__local277_20[2].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[1].spr_u3181_());
               axxx__local277_20[3].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[0].spr_u3181_());
               break;
            case 6:
               asprsuja4 = axxx__local277_20;
               axxx__local277_20[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (axxx + f4) / 2.0F);
               axxx__local277_20[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f4);
               axxx__local277_20[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axxx);
               axxx__local277_20[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axxx);
               axxx__local277_20[0].spr_u2514__u253F_/* $VF was: spr└┿ */(ax.spr_u3181_() + f5 / 2.0F);
               axxx__local277_20[1].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[0].spr_u3181_() - f5);
               axxx__local277_20[2].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[1].spr_u3181_());
               axxx__local277_20[3].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[0].spr_u3181_());
               break;
            case 7:
               axxx__local277_20[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (axxx + f4) / 2.0F);
               axxx__local277_20[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axxx);
               axxx__local277_20[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f4);
               axxx__local277_20[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axxx);
               axxx__local277_20[0].spr_u2514__u253F_/* $VF was: spr└┿ */(ax.spr_u3181_() + f5 / 2.0F);
               axxx__local277_20[1].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[0].spr_u3181_());
               axxx__local277_20[2].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[1].spr_u3181_() - f5);
               axxx__local277_20[3].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[2].spr_u3181_());
            default:
               asprsuja4 = axxx__local277_20;
         }

         asprsuja4[4].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         axxx__local277_20[5].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         axxx__local277_20[6].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         axxx__local277_20[7].spr_u25A0__u253F_/* $VF was: spr■┿ */(axxx__local277_20[3].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         axxx__local277_20[4].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[0].spr_u3181_() - sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
         axxx__local277_20[5].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[1].spr_u3181_() - sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
         axxx__local277_20[6].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[2].spr_u3181_() - sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
         axxx__local277_20[7].spr_u2514__u253F_/* $VF was: spr└┿ */(axxx__local277_20[3].spr_u3181_() - sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
         sprsuja[] asprsuja5 = new sprsuja[6];
         flag6 = true;
         sprsuja[] axxx__local384_20 = asprsuja5;
         spregba.spr_u258E__u322B__u20E1_/* $VF was: spr▎㈫⃡ */(axxx__local384_20);
         float f6 = 0.7F;
         sprlmba sprlmbax;
         if (i) {
            if (sprlmba.spr_u2545__u2026_/* $VF was: spr╅… */() >= 0) {
               sprdrja axxxx__local390_24;
               sprdrja sprdrjax = axxxx__local390_24 = new sprdrja();
               sprsuja[] asprsuja12 = new sprsuja[4];
               boolean flag7 = true;
               asprsuja12[0] = axxx__local384_20[0];
               asprsuja12[1] = axxx__local384_20[3];
               asprsuja12[2] = axxx__local384_20[7];
               asprsuja12[3] = axxx__local384_20[4];
               sprdrjax.spr_u3020__u2519_/* $VF was: spr〠┙ */(asprsuja12);
               sprlmba.spr_u233A__u3004_/* $VF was: spr⌺〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A9__u2109_/* $VF was: spr▩℉ */(axxxx__local390_24, f6);
            }

            sprdrja sprdrjaxxxxxx;
            sprdrja sprdrjax = sprdrjaxxxxxx = new sprdrja();
            sprsuja[] asprsuja6 = new sprsuja[4];
            boolean flag = true;
            asprsuja6[0] = axxx__local384_20[0];
            asprsuja6[1] = axxx__local384_20[1];
            asprsuja6[2] = axxx__local384_20[2];
            asprsuja6[3] = axxx__local384_20[3];
            sprdrjax.spr_u3020__u2519_/* $VF was: spr〠┙ */(asprsuja6);
            sprlmba.spr_u2594__u2109_/* $VF was: spr▔℉ */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A9__u2109_/* $VF was: spr▩℉ */(sprdrjaxxxxxx, f6);
            sprdrja axxxx__local412_21;
            sprdrja sprdrjaxxx = axxxx__local412_21 = new sprdrja();
            asprsuja6 = new sprsuja[4];
            flag = true;
            asprsuja6[0] = axxx__local384_20[2];
            asprsuja6[1] = axxx__local384_20[3];
            asprsuja6[2] = axxx__local384_20[7];
            asprsuja6[3] = axxx__local384_20[6];
            sprdrjaxxx.spr_u3020__u2519_/* $VF was: spr〠┙ */(asprsuja6);
            sprlmba.spr_u25A0__u3004_/* $VF was: spr■〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(axxxx__local412_21);
            sprxaa sprxaax;
            if (!sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
               axxx__local384_20[0] = axxx__local384_20[0];
               sprxaax = sprxaa;
               axxx__local384_20[1] = axxx__local384_20[1];
               axxx__local384_20[2] = axxx__local384_20[3];
               axxx__local384_20[3] = axxx__local384_20[2];
               axxx__local384_20[4] = axxx__local384_20[7];
               axxx__local384_20[5] = axxx__local384_20[6];
            } else {
               axxx__local384_20[0] = axxx__local384_20[1];
               sprxaax = sprxaa;
               axxx__local384_20[1] = axxx__local384_20[0];
               axxx__local384_20[2] = axxx__local384_20[2];
               axxx__local384_20[3] = axxx__local384_20[3];
               axxx__local384_20[4] = axxx__local384_20[6];
               axxx__local384_20[5] = axxx__local384_20[7];
            }

            spr_uFEFF__u2014__u2103_/* $VF was: spr﻿—℃ */(sprxaax, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axxx__local384_20);
            sprxaa sprxaaxx;
            if (!sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
               axxx__local384_20[0] = axxx__local384_20[0];
               sprxaaxx = sprxaa;
               axxx__local384_20[1] = axxx__local384_20[4];
               axxx__local384_20[2] = axxx__local384_20[3];
               axxx__local384_20[3] = axxx__local384_20[7];
               axxx__local384_20[4] = axxx__local384_20[2];
               axxx__local384_20[5] = axxx__local384_20[6];
            } else {
               axxx__local384_20[0] = axxx__local384_20[4];
               sprxaaxx = sprxaa;
               axxx__local384_20[1] = axxx__local384_20[0];
               axxx__local384_20[2] = axxx__local384_20[7];
               axxx__local384_20[3] = axxx__local384_20[3];
               axxx__local384_20[4] = axxx__local384_20[6];
               axxx__local384_20[5] = axxx__local384_20[2];
            }

            spr_uFEFF__u2014__u2103_/* $VF was: spr﻿—℃ */(sprxaaxx, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxx__local384_20);
            sprlmbax = sprlmba;
            spr_u250C__u2102_/* $VF was: spr┌ℂ */(sprxaa, sprlmba, axxx__local384_20, (boolean)i);
            sprlmba.spr_u25A0__u3004_/* $VF was: spr■〄 */().spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(axxxx__local412_21);
            sprlmba.spr_u2594__u2109_/* $VF was: spr▔℉ */().spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrjaxxxxxx);
         } else {
            sprdrja sprdrja = null;
            sprdrja sprdrjax = null;
            if (sprlmba.spr_u2545__u2026_/* $VF was: spr╅… */() > 0) {
               sprdrja axxxx__local470_24;
               sprdrja sprdrjaxxx = axxxx__local470_24 = new sprdrja();
               sprsuja[] asprsuja7 = new sprsuja[4];
               boolean flag1 = true;
               asprsuja7[0] = axxx__local384_20[0];
               asprsuja7[1] = axxx__local384_20[1];
               asprsuja7[2] = axxx__local384_20[2];
               asprsuja7[3] = axxx__local384_20[3];
               sprdrjaxxx.spr_u3020__u2519_/* $VF was: spr〠┙ */(asprsuja7);
               sprlmba.spr_u233A__u3004_/* $VF was: spr⌺〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A9__u2109_/* $VF was: spr▩℉ */(axxxx__local470_24, f6);
            }

            switch (axxxx) {
               case 0:
               case 1:
               case 8:
                  sprdrja sprdrjaxx = sprdrjax = new sprdrja();
                  sprsuja[] asprsuja11 = new sprsuja[4];
                  boolean flag5 = true;
                  asprsuja11[0] = axxx__local384_20[0];
                  asprsuja11[1] = axxx__local384_20[3];
                  asprsuja11[2] = axxx__local384_20[7];
                  asprsuja11[3] = axxx__local384_20[4];
                  sprdrjaxx.spr_u3020__u2519_/* $VF was: spr〠┙ */(asprsuja11);
                  sprlmba.spr_u2594__u2109_/* $VF was: spr▔℉ */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A9__u2109_/* $VF was: spr▩℉ */(sprdrjax, f6);
                  sprdrja sprdrjaxxx = sprdrja = new sprdrja();
                  asprsuja11 = new sprsuja[4];
                  flag5 = true;
                  asprsuja11[0] = axxx__local384_20[2];
                  asprsuja11[1] = axxx__local384_20[3];
                  asprsuja11[2] = axxx__local384_20[7];
                  asprsuja11[3] = axxx__local384_20[6];
                  sprdrjaxxx.spr_u3020__u2519_/* $VF was: spr〠┙ */(asprsuja11);
                  sprlmba.spr_u25A0__u3004_/* $VF was: spr■〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
                  spr_u250C__u2102_/* $VF was: spr┌ℂ */(sprxaa, sprlmba, axxx__local384_20, (boolean)i);
                  sprlmba.spr_u25A0__u3004_/* $VF was: spr■〄 */().spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
                  sprlmba.spr_u2594__u2109_/* $VF was: spr▔℉ */().spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrjax);
                  sprxaa sprxaax;
                  if (!sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                     axxx__local384_20[0] = axxx__local384_20[0];
                     sprxaax = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[4];
                     axxx__local384_20[2] = axxx__local384_20[3];
                     axxx__local384_20[3] = axxx__local384_20[7];
                     axxx__local384_20[4] = axxx__local384_20[2];
                     axxx__local384_20[5] = axxx__local384_20[6];
                  } else {
                     axxx__local384_20[0] = axxx__local384_20[4];
                     sprxaax = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[0];
                     axxx__local384_20[2] = axxx__local384_20[7];
                     axxx__local384_20[3] = axxx__local384_20[3];
                     axxx__local384_20[4] = axxx__local384_20[6];
                     axxx__local384_20[5] = axxx__local384_20[2];
                  }

                  spr_uFEFF__u2014__u2103_/* $VF was: spr﻿—℃ */(sprxaax, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axxx__local384_20);
                  sprxaa sprxaaxx;
                  if (!sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                     axxx__local384_20[0] = axxx__local384_20[0];
                     sprxaaxx = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[1];
                     axxx__local384_20[2] = axxx__local384_20[3];
                     axxx__local384_20[3] = axxx__local384_20[2];
                     axxx__local384_20[4] = axxx__local384_20[7];
                     axxx__local384_20[5] = axxx__local384_20[6];
                  } else {
                     axxx__local384_20[0] = axxx__local384_20[1];
                     sprxaaxx = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[0];
                     axxx__local384_20[2] = axxx__local384_20[2];
                     axxx__local384_20[3] = axxx__local384_20[3];
                     axxx__local384_20[4] = axxx__local384_20[6];
                     axxx__local384_20[5] = axxx__local384_20[7];
                  }

                  spr_uFEFF__u2014__u2103_/* $VF was: spr﻿—℃ */(sprxaaxx, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxx__local384_20);
                  sprxaa sprxaaxxx;
                  if (!sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                     axxx__local384_20[0] = axxx__local384_20[1];
                     sprxaaxxx = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[2];
                     axxx__local384_20[2] = axxx__local384_20[0];
                     axxx__local384_20[3] = axxx__local384_20[3];
                     axxx__local384_20[4] = axxx__local384_20[4];
                     axxx__local384_20[5] = axxx__local384_20[7];
                  } else {
                     axxx__local384_20[0] = axxx__local384_20[2];
                     sprxaaxxx = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[1];
                     axxx__local384_20[2] = axxx__local384_20[3];
                     axxx__local384_20[3] = axxx__local384_20[0];
                     axxx__local384_20[4] = axxx__local384_20[7];
                     axxx__local384_20[5] = axxx__local384_20[4];
                  }

                  spr_uFEFF__u2014__u2103_/* $VF was: spr﻿—℃ */(sprxaaxxx, sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */(), axxx__local384_20);
                  sprlmbax = sprlmba;
                  break;
               case 2:
               case 3:
                  sprdrja sprdrjaxx__local571_27 = sprdrjax = new sprdrja();
                  sprsuja[] asprsuja10 = new sprsuja[4];
                  boolean flag4 = true;
                  asprsuja10[0] = axxx__local384_20[0];
                  asprsuja10[1] = axxx__local384_20[3];
                  asprsuja10[2] = axxx__local384_20[7];
                  asprsuja10[3] = axxx__local384_20[4];
                  sprdrjaxx__local571_27.spr_u3020__u2519_/* $VF was: spr〠┙ */(asprsuja10);
                  sprlmba.spr_u2594__u2109_/* $VF was: spr▔℉ */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A9__u2109_/* $VF was: spr▩℉ */(sprdrjax, f6);
                  sprdrja sprdrjaxxx__local580_27 = sprdrja = new sprdrja();
                  asprsuja10 = new sprsuja[4];
                  flag4 = true;
                  asprsuja10[0] = axxx__local384_20[0];
                  asprsuja10[1] = axxx__local384_20[1];
                  asprsuja10[2] = axxx__local384_20[5];
                  asprsuja10[3] = axxx__local384_20[4];
                  sprdrjaxxx__local580_27.spr_u3020__u2519_/* $VF was: spr〠┙ */(asprsuja10);
                  sprlmba.spr_u25A0__u3004_/* $VF was: spr■〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
                  sprxaa sprxaax__local589_26;
                  if (!sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                     axxx__local384_20[0] = axxx__local384_20[1];
                     sprxaax__local589_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[5];
                     axxx__local384_20[2] = axxx__local384_20[0];
                     axxx__local384_20[3] = axxx__local384_20[4];
                     axxx__local384_20[4] = axxx__local384_20[3];
                     axxx__local384_20[5] = axxx__local384_20[7];
                  } else {
                     axxx__local384_20[0] = axxx__local384_20[5];
                     sprxaax__local589_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[1];
                     axxx__local384_20[2] = axxx__local384_20[4];
                     axxx__local384_20[3] = axxx__local384_20[0];
                     axxx__local384_20[4] = axxx__local384_20[7];
                     axxx__local384_20[5] = axxx__local384_20[3];
                  }

                  spr_uFEFF__u2014__u2103_/* $VF was: spr﻿—℃ */(sprxaax__local589_26, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axxx__local384_20);
                  sprxaa sprxaaxx__local609_26;
                  if (!sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                     axxx__local384_20[0] = axxx__local384_20[3];
                     sprxaaxx__local609_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[2];
                     axxx__local384_20[2] = axxx__local384_20[0];
                     axxx__local384_20[3] = axxx__local384_20[1];
                     axxx__local384_20[4] = axxx__local384_20[4];
                     axxx__local384_20[5] = axxx__local384_20[5];
                  } else {
                     axxx__local384_20[0] = axxx__local384_20[2];
                     sprxaaxx__local609_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[3];
                     axxx__local384_20[2] = axxx__local384_20[1];
                     axxx__local384_20[3] = axxx__local384_20[0];
                     axxx__local384_20[4] = axxx__local384_20[5];
                     axxx__local384_20[5] = axxx__local384_20[4];
                  }

                  spr_uFEFF__u2014__u2103_/* $VF was: spr﻿—℃ */(sprxaaxx__local609_26, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxx__local384_20);
                  sprxaa sprxaaxxx__local629_26;
                  if (!sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                     axxx__local384_20[0] = axxx__local384_20[1];
                     sprxaaxxx__local629_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[2];
                     axxx__local384_20[2] = axxx__local384_20[0];
                     axxx__local384_20[3] = axxx__local384_20[3];
                     axxx__local384_20[4] = axxx__local384_20[4];
                     axxx__local384_20[5] = axxx__local384_20[7];
                  } else {
                     axxx__local384_20[0] = axxx__local384_20[2];
                     sprxaaxxx__local629_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[1];
                     axxx__local384_20[2] = axxx__local384_20[3];
                     axxx__local384_20[3] = axxx__local384_20[0];
                     axxx__local384_20[4] = axxx__local384_20[7];
                     axxx__local384_20[5] = axxx__local384_20[4];
                  }

                  spr_uFEFF__u2014__u2103_/* $VF was: spr﻿—℃ */(sprxaaxxx__local629_26, sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */(), axxx__local384_20);
                  sprlmbax = sprlmba;
                  spr_u250C__u2102_/* $VF was: spr┌ℂ */(sprxaa, sprlmba, axxx__local384_20, (boolean)i);
                  sprlmba.spr_u25A0__u3004_/* $VF was: spr■〄 */().spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
                  sprlmba.spr_u2594__u2109_/* $VF was: spr▔℉ */().spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrjax);
                  break;
               case 4:
               case 5:
                  sprdrja sprdrjaxx__local656_27 = sprdrja = new sprdrja();
                  sprsuja[] asprsuja9 = new sprsuja[4];
                  boolean flag3 = true;
                  asprsuja9[0] = axxx__local384_20[0];
                  asprsuja9[1] = axxx__local384_20[1];
                  asprsuja9[2] = axxx__local384_20[5];
                  asprsuja9[3] = axxx__local384_20[4];
                  sprdrjaxx__local656_27.spr_u3020__u2519_/* $VF was: spr〠┙ */(asprsuja9);
                  sprlmba.spr_u25A0__u3004_/* $VF was: spr■〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
                  sprdrja sprdrjaxxx__local665_27 = sprdrjax = new sprdrja();
                  asprsuja9 = new sprsuja[4];
                  flag3 = true;
                  asprsuja9[0] = axxx__local384_20[1];
                  asprsuja9[1] = axxx__local384_20[2];
                  asprsuja9[2] = axxx__local384_20[6];
                  asprsuja9[3] = axxx__local384_20[5];
                  sprdrjaxxx__local665_27.spr_u3020__u2519_/* $VF was: spr〠┙ */(asprsuja9);
                  sprlmba.spr_u2594__u2109_/* $VF was: spr▔℉ */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A9__u2109_/* $VF was: spr▩℉ */(sprdrjax, f6);
                  sprxaa sprxaax__local674_26;
                  if (!sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                     axxx__local384_20[0] = axxx__local384_20[0];
                     sprxaax__local674_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[4];
                     axxx__local384_20[2] = axxx__local384_20[1];
                     axxx__local384_20[3] = axxx__local384_20[5];
                     axxx__local384_20[4] = axxx__local384_20[2];
                     axxx__local384_20[5] = axxx__local384_20[6];
                  } else {
                     axxx__local384_20[0] = axxx__local384_20[4];
                     sprxaax__local674_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[0];
                     axxx__local384_20[2] = axxx__local384_20[5];
                     axxx__local384_20[3] = axxx__local384_20[1];
                     axxx__local384_20[4] = axxx__local384_20[6];
                     axxx__local384_20[5] = axxx__local384_20[2];
                  }

                  spr_uFEFF__u2014__u2103_/* $VF was: spr﻿—℃ */(sprxaax__local674_26, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axxx__local384_20);
                  sprxaa sprxaaxx__local694_26;
                  if (!sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                     axxx__local384_20[0] = axxx__local384_20[3];
                     sprxaaxx__local694_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[2];
                     axxx__local384_20[2] = axxx__local384_20[0];
                     axxx__local384_20[3] = axxx__local384_20[1];
                     axxx__local384_20[4] = axxx__local384_20[4];
                     axxx__local384_20[5] = axxx__local384_20[5];
                  } else {
                     axxx__local384_20[0] = axxx__local384_20[2];
                     sprxaaxx__local694_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[3];
                     axxx__local384_20[2] = axxx__local384_20[1];
                     axxx__local384_20[3] = axxx__local384_20[0];
                     axxx__local384_20[4] = axxx__local384_20[5];
                     axxx__local384_20[5] = axxx__local384_20[4];
                  }

                  spr_uFEFF__u2014__u2103_/* $VF was: spr﻿—℃ */(sprxaaxx__local694_26, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxx__local384_20);
                  sprxaa sprxaaxxx__local714_26;
                  if (!sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                     axxx__local384_20[0] = axxx__local384_20[3];
                     sprxaaxxx__local714_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[0];
                     axxx__local384_20[2] = axxx__local384_20[2];
                     axxx__local384_20[3] = axxx__local384_20[1];
                     axxx__local384_20[4] = axxx__local384_20[6];
                     axxx__local384_20[5] = axxx__local384_20[5];
                  } else {
                     axxx__local384_20[0] = axxx__local384_20[0];
                     sprxaaxxx__local714_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[3];
                     axxx__local384_20[2] = axxx__local384_20[1];
                     axxx__local384_20[3] = axxx__local384_20[2];
                     axxx__local384_20[4] = axxx__local384_20[5];
                     axxx__local384_20[5] = axxx__local384_20[6];
                  }

                  spr_uFEFF__u2014__u2103_/* $VF was: spr﻿—℃ */(sprxaaxxx__local714_26, sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */(), axxx__local384_20);
                  sprlmbax = sprlmba;
                  spr_u250C__u2102_/* $VF was: spr┌ℂ */(sprxaa, sprlmba, axxx__local384_20, (boolean)i);
                  sprlmba.spr_u25A0__u3004_/* $VF was: spr■〄 */().spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
                  sprlmba.spr_u2594__u2109_/* $VF was: spr▔℉ */().spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrjax);
                  break;
               case 6:
               case 7:
                  sprdrja sprdrjaxx__local741_27 = sprdrjax = new sprdrja();
                  sprsuja[] asprsuja8 = new sprsuja[4];
                  boolean flag2 = true;
                  asprsuja8[0] = axxx__local384_20[1];
                  asprsuja8[1] = axxx__local384_20[2];
                  asprsuja8[2] = axxx__local384_20[6];
                  asprsuja8[3] = axxx__local384_20[5];
                  sprdrjaxx__local741_27.spr_u3020__u2519_/* $VF was: spr〠┙ */(asprsuja8);
                  sprlmba.spr_u2594__u2109_/* $VF was: spr▔℉ */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u25A9__u2109_/* $VF was: spr▩℉ */(sprdrjax, f6);
                  sprdrja sprdrjaxxx__local750_27 = sprdrja = new sprdrja();
                  asprsuja8 = new sprsuja[4];
                  flag2 = true;
                  asprsuja8[0] = axxx__local384_20[2];
                  asprsuja8[1] = axxx__local384_20[3];
                  asprsuja8[2] = axxx__local384_20[7];
                  asprsuja8[3] = axxx__local384_20[6];
                  sprdrjaxxx__local750_27.spr_u3020__u2519_/* $VF was: spr〠┙ */(asprsuja8);
                  sprlmba.spr_u25A0__u3004_/* $VF was: spr■〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
                  sprxaa sprxaax__local759_26;
                  if (!sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                     axxx__local384_20[0] = axxx__local384_20[3];
                     sprxaax__local759_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[7];
                     axxx__local384_20[2] = axxx__local384_20[2];
                     axxx__local384_20[3] = axxx__local384_20[6];
                     axxx__local384_20[4] = axxx__local384_20[1];
                     axxx__local384_20[5] = axxx__local384_20[5];
                  } else {
                     axxx__local384_20[0] = axxx__local384_20[7];
                     sprxaax__local759_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[3];
                     axxx__local384_20[2] = axxx__local384_20[6];
                     axxx__local384_20[3] = axxx__local384_20[2];
                     axxx__local384_20[4] = axxx__local384_20[5];
                     axxx__local384_20[5] = axxx__local384_20[1];
                  }

                  spr_uFEFF__u2014__u2103_/* $VF was: spr﻿—℃ */(sprxaax__local759_26, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axxx__local384_20);
                  sprxaa sprxaaxx__local779_26;
                  if (!sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                     axxx__local384_20[0] = axxx__local384_20[0];
                     sprxaaxx__local779_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[1];
                     axxx__local384_20[2] = axxx__local384_20[3];
                     axxx__local384_20[3] = axxx__local384_20[2];
                     axxx__local384_20[4] = axxx__local384_20[7];
                     axxx__local384_20[5] = axxx__local384_20[6];
                  } else {
                     axxx__local384_20[0] = axxx__local384_20[1];
                     sprxaaxx__local779_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[0];
                     axxx__local384_20[2] = axxx__local384_20[2];
                     axxx__local384_20[3] = axxx__local384_20[3];
                     axxx__local384_20[4] = axxx__local384_20[6];
                     axxx__local384_20[5] = axxx__local384_20[7];
                  }

                  spr_uFEFF__u2014__u2103_/* $VF was: spr﻿—℃ */(sprxaaxx__local779_26, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxx__local384_20);
                  sprxaa sprxaaxxx__local799_26;
                  if (!sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u2022__u2018_/* $VF was: spr•‘ */()) {
                     axxx__local384_20[0] = axxx__local384_20[3];
                     sprxaaxxx__local799_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[0];
                     axxx__local384_20[2] = axxx__local384_20[2];
                     axxx__local384_20[3] = axxx__local384_20[1];
                     axxx__local384_20[4] = axxx__local384_20[6];
                     axxx__local384_20[5] = axxx__local384_20[5];
                  } else {
                     axxx__local384_20[0] = axxx__local384_20[0];
                     sprxaaxxx__local799_26 = sprxaa;
                     axxx__local384_20[1] = axxx__local384_20[3];
                     axxx__local384_20[2] = axxx__local384_20[1];
                     axxx__local384_20[3] = axxx__local384_20[2];
                     axxx__local384_20[4] = axxx__local384_20[5];
                     axxx__local384_20[5] = axxx__local384_20[6];
                  }

                  spr_uFEFF__u2014__u2103_/* $VF was: spr﻿—℃ */(sprxaaxxx__local799_26, sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */(), axxx__local384_20);
                  spr_u250C__u2102_/* $VF was: spr┌ℂ */(sprxaa, sprlmba, axxx__local384_20, (boolean)i);
                  sprlmba.spr_u25A0__u3004_/* $VF was: spr■〄 */().spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
                  sprlmba.spr_u2594__u2109_/* $VF was: spr▔℉ */().spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrjax);
               default:
                  sprlmbax = sprlmba;
            }
         }

         float f7;
         if ((f7 = spr_u257C__u2102_/* $VF was: spr╼ℂ */(sprlmbax.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), (boolean)i)) != 0.0F) {
            sprsuja[] asprsuja2 = sprlrba.spr_uFE34__u2103_/* $VF was: spr︴℃ */(sprlmba);
            if (i) {
               sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */()
                  .spr_u253F__u3004_/* $VF was: spr┿〄 */()
                  .spr_u2158__u2109_/* $VF was: spr⅘℉ */(
                     asprsuja2[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f7,
                     asprsuja2[2].spr_u3181_(),
                     asprsuja2[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f7,
                     asprsuja2[2].spr_u3181_() - sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                  );
               return;
            }

            sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */()
               .spr_u253F__u3004_/* $VF was: spr┿〄 */()
               .spr_u2158__u2109_/* $VF was: spr⅘℉ */(
                  asprsuja2[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprsuja2[2].spr_u3181_() - f7, asprsuja2[3].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), asprsuja2[3].spr_u3181_() - f7
               );
         }
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean spr_u2019__u2103_/* $VF was: spr’℃ */(sprlmba sprlmba) {
      switch (sprijba.spr_u2031_[sprlmba.spr_u2583_/* $VF was: spr▃ */().ordinal()]) {
         case 17:
         case 18:
         case 23:
         case 24:
         case 25:
         case 26:

            return true;
         case 19:
         case 20:
         case 21:
         case 22:
         default:
            return false;
      }
   }

    private static void spr_uFEFF__u2014__u2103_(sprxaa g, sprdmba axis, sprsuja[] points) {
        double a;
        double a2;
        sprsuja a3;
        sprsuja a4;
        sprsuja a5;
        double a6;
        double a7;
        sprsuja[] sprsujaArray;
        double a8;
        double d;
        sprdmba sprdmba2 = axis;
        sprlmba a10 = sprdmba2.spr_u252C__u2103_();
        sprozaa a11 = sprdmba2.spr_u203C__u2018_();
        double a9 = axis.spr_u2510__u00A9_();
        if (axis.spr_u232E__u2018_()) {
            a9 = axis.spr_u2021__u3004_(a9);
        }
        if (axis.spr_u232E__u2018_()) {
            sprdmba sprdmba4 = axis;
            d = sprdmba4.spr_u2021__u3004_(sprdmba4.spr_u2551__u00A9_());
        } else {
            d = axis.spr_u2551__u00A9_();
        }
        double a12 = d;
        sprdmba sprdmba5 = axis;
        double a13 = axis.spr_u232E__u2018_() ? sprdmba5.spr_u2021__u3004_(axis.spr_u2154__u2026_()) : sprdmba5.spr_u2154__u2026_();
        sprdmba sprdmba6 = axis;
        double d3 = a8 = axis.spr_u232E__u2018_() ? sprdmba6.spr_u2021__u3004_(axis.spr_u2505__u2026_()) : sprdmba6.spr_u2505__u2026_();
        if (axis.spr_u2121__u2109_() == sprykba.spr_u00B6_ && axis.spr_u25A5__u2026_() == sproaba.spr_u2031_) {
            sprsujaArray = points;
            a7 = sprquba.spr_u2512__u2103_((sprozaa)a11, (int)((int)a9), (int)((int)a12), (boolean)a10.spr_u2503__u2026_()) + 1;
        } else {
            a7 = a9 - a12;
            sprsujaArray = points;
        }
        double d4 = (double)(sprsujaArray[1].spr_u2546__uFEFF__u2014_() - points[0].spr_u2546__uFEFF__u2014_()) / a7;
        a = d4;
        double a14 = (double)(points[1].spr_u3181_() - points[0].spr_u3181_()) / a7;
        if (axis.spr_u2543__u3004_().spr_u2557__u00AC_() && a13 > 0.0) {
            sprsuja[] sprsujaArray2;
            if (axis.spr_u2121__u2109_() == sprykba.spr_u00B6_ && axis.spr_u25A5__u2026_() == sproaba.spr_u2031_) {
                sprsujaArray2 = points;
                a6 = sprquba.spr_u2514__u2103_((sprozaa)axis.spr_u203C__u2018_(), (sprozaa)axis.spr_u233B__u2018_(), (int)((int)a13), (int)((int)a12), (boolean)a10.spr_u2503__u2026_());
            } else {
                a6 = a12;
                sprsujaArray2 = points;
            }
            a5 = spregba.spr_u322E__u20DE__u322B__u20E1_((sprsuja)sprsujaArray2[0]);
            a4 = spregba.spr_u322E__u20DE__u322B__u20E1_((sprsuja)points[2]);
            a3 = spregba.spr_u322E__u20DE__u322B__u20E1_((sprsuja)points[4]);
            while (a6 <= a9 + Math.pow(10.0, -10.0) || axis.spr_u2121__u2109_() == sprykba.spr_u00B6_ && axis.spr_u25A5__u2026_() == sproaba.spr_u2031_ && a6 <= a9) {
                sprsuja sprsuja2;
                if (axis.spr_u2121__u2109_() == sprykba.spr_u00B6_ && axis.spr_u25A5__u2026_() == sproaba.spr_u2031_) {
                    sprsuja2 = a5;
                    a2 = sprquba.spr_u2512__u2103_((sprozaa)a11, (int)((int)a6), (int)((int)a12), (boolean)a10.spr_u2503__u2026_());
                } else {
                    a2 = a6 - a12;
                    sprsuja2 = a5;
                }
                sprsuja2.spr_u25A0__u253F_(points[0].spr_u2546__uFEFF__u2014_() + (float)(a * a2));
                a5.spr_u2514__u253F_(points[0].spr_u3181_() + (float)(a14 * a2));
                sprsuja sprsuja3 = a4;
                sprsuja3.spr_u25A0__u253F_(points[2].spr_u2546__uFEFF__u2014_() + (float)(a * a2));
                sprsuja3.spr_u2514__u253F_(points[2].spr_u3181_() + (float)(a14 * a2));
                sprsuja sprsuja4 = a3;
                sprsuja4.spr_u25A0__u253F_(points[4].spr_u2546__uFEFF__u2014_() + (float)(a * a2));
                sprsuja4.spr_u2514__u253F_(points[4].spr_u3181_() + (float)(a14 * a2));
                sprdmba sprdmba7 = axis;
                sprdmba7.spr_u2543__u3004_().spr_u2440__u3004_(a5, a4);
                axis.spr_u2543__u3004_().spr_u2440__u3004_(a4, a3);
                if (sprdmba7.spr_u2121__u2109_() == sprykba.spr_u00B6_ && axis.spr_u25A5__u2026_() == sproaba.spr_u2031_) {
                    a6 = sprquba.spr_u2514__u2103_((sprozaa)axis.spr_u203C__u2018_(), (sprozaa)axis.spr_u233B__u2018_(), (int)((int)a13), (int)((int)a6), (boolean)a10.spr_u2503__u2026_());
                    continue;
                }
                a6 += a13;
            }
        }
        if (axis.spr_u322D__u20DF__u3004_().spr_u2557__u00AC_() && a8 > 0.0) {
            sprsuja[] sprsujaArray3;
            if (axis.spr_u2121__u2109_() == sprykba.spr_u00B6_ && axis.spr_u25A5__u2026_() == sproaba.spr_u2031_) {
                sprsujaArray3 = points;
                a6 = sprquba.spr_u2514__u2103_((sprozaa)axis.spr_u203C__u2018_(), (sprozaa)axis.spr_u215B__u2026_(), (int)((int)a8), (int)((int)a12), (boolean)a10.spr_u2503__u2026_());
            } else {
                a6 = a12 + a8;
                sprsujaArray3 = points;
            }
            a5 = spregba.spr_u322E__u20DE__u322B__u20E1_((sprsuja)sprsujaArray3[0]);
            a4 = spregba.spr_u322E__u20DE__u322B__u20E1_((sprsuja)points[2]);
            a3 = spregba.spr_u322E__u20DE__u322B__u20E1_((sprsuja)points[4]);
            while (a6 <= a9 || axis.spr_u2121__u2109_() == sprykba.spr_u00B6_ && axis.spr_u25A5__u2026_() == sproaba.spr_u2031_ && a6 <= a9) {
                sprsuja sprsuja5;
                if (axis.spr_u2121__u2109_() == sprykba.spr_u00B6_ && axis.spr_u25A5__u2026_() == sproaba.spr_u2031_) {
                    sprsuja5 = a5;
                    a2 = sprquba.spr_u2512__u2103_((sprozaa)a11, (int)((int)a6), (int)((int)a12), (boolean)a10.spr_u2503__u2026_());
                } else {
                    a2 = a6 - a12;
                    sprsuja5 = a5;
                }
                sprsuja5.spr_u25A0__u253F_(points[0].spr_u2546__uFEFF__u2014_() + (float)(a * a2));
                a5.spr_u2514__u253F_(points[0].spr_u3181_() + (float)(a14 * a2));
                sprsuja sprsuja6 = a4;
                sprsuja6.spr_u25A0__u253F_(points[2].spr_u2546__uFEFF__u2014_() + (float)(a * a2));
                sprsuja6.spr_u2514__u253F_(points[2].spr_u3181_() + (float)(a14 * a2));
                sprsuja sprsuja7 = a3;
                sprsuja7.spr_u25A0__u253F_(points[4].spr_u2546__uFEFF__u2014_() + (float)(a * a2));
                sprsuja7.spr_u2514__u253F_(points[4].spr_u3181_() + (float)(a14 * a2));
                sprdmba sprdmba8 = axis;
                sprdmba8.spr_u322D__u20DF__u3004_().spr_u2440__u3004_(a5, a4);
                axis.spr_u322D__u20DF__u3004_().spr_u2440__u3004_(a4, a3);
                if (sprdmba8.spr_u2121__u2109_() == sprykba.spr_u00B6_ && axis.spr_u25A5__u2026_() == sproaba.spr_u2031_) {
                    a6 = sprquba.spr_u2514__u2103_((sprozaa)axis.spr_u203C__u2018_(), (sprozaa)axis.spr_u215B__u2026_(), (int)((int)a8), (int)((int)a6), (boolean)axis.spr_u252C__u2103_().spr_u2503__u2026_());
                    continue;
                }
                a6 += a8;
            }
        }
    }
   private static void spr_u250C__u2102_(sprxaa g, sprlmba chart, sprsuja[] points, boolean isDisplayAxisSameAsBar) {
      if (chart.spr_u2545__u2026_() > 0) {
         sprdrja a = new sprdrja();
         sprlmba var10000;
         if (isDisplayAxisSameAsBar) {
            var10000 = chart;
            a.spr_u2157__u2508_(points[0], points[3]);
            a.spr_u2157__u2508_(points[3], points[7]);
            a.spr_u2157__u2508_(points[7], points[4]);
            a.spr_u2157__u2508_(points[4], points[0]);
         } else {
            a.spr_u2157__u2508_(points[0], points[1]);
            a.spr_u2157__u2508_(points[1], points[2]);
            a.spr_u2157__u2508_(points[2], points[3]);
            a.spr_u2157__u2508_(points[3], points[0]);
            var10000 = chart;
         }

         var10000.spr_u233A__u3004_().spr_u251C__u2109_().spr_u2023__u3004_(a);
      }

   }

   private static /* synthetic */ boolean spr_u2503__u2102_(sprlmba chart) {
        switch (sprijba.spr_u2031_[chart.spr_u2583_().ordinal()]) {
            case 21: 
            case 22: {
                return true;
            }
        }
        return false;
    }

   private static /* synthetic */ boolean spr_u252C__u2102_(sprxaba type) {
        switch (sprijba.spr_u2031_[type.ordinal()]) {
            case 17: 
            case 18: 
            case 19: 
            case 20: {
                return true;
            }
        }
        return false;
    }
    private static /* synthetic */ boolean spr_u2532__u2102_(sprxaba type) {
        return type == sprxaba.spr_u2019_ || type == sprxaba.spr_u2023_
            || type == sprxaba.spr_u2243_ || type == sprxaba.spr_u2328_
            || type == sprxaba.spr_u2518_ || type == sprxaba.spr_u2030_
            || type == sprxaba.spr_u222C_ || type == sprxaba.spr_u21C6_
            || type == sprxaba.spr_u2026_ || type == sprxaba.spr_u250D_
            || type == sprxaba.spr_u2476_ || type == sprxaba.spr_u00AC_
            || type == sprxaba.spr_u2326_ || type == sprxaba.spr_u2446_
            || type == sprxaba.spr_u222D_ || type == sprxaba.spr_u2327_;
    }


    private static float spr_u257C__u2102_(com.spire.presentation.packages.sprdmba arg0, boolean arg1) {
      com.spire.presentation.packages.sprlmba recoveredValue0 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u252C__u2103_();
      com.spire.presentation.packages.sprlmba recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u232E__u2018_();
      if ((recoveredValue2 ? 1 : 0) == 0) {
         double recoveredValue3 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u246B__u2026_();
         double recoveredValue4 = recoveredValue3;
         boolean recoveredValue5 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u232E__u2018_();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            double recoveredValue6 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2510__u00A9_();
            double recoveredValue7 = recoveredValue6;
            boolean recoveredValue8 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u232E__u2018_();
            if ((recoveredValue8 ? 1 : 0) == 0) {
               double recoveredValue9 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2551__u00A9_();
               double recoveredValue10 = recoveredValue9;
               boolean recoveredValue11 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2022__u2018_();
               if ((recoveredValue11 ? 1 : 0) == 0) {
                  double recoveredValue12 = (recoveredValue4 - recoveredValue10);
                  double recoveredValue13 = recoveredValue12;
                  com.spire.presentation.packages.sprvpba recoveredValue14 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                  float recoveredValue15 = ((com.spire.presentation.packages.sprvpba)(recoveredValue14)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue16 = recoveredValue15;
                  if ((arg1 ? 1 : 0) == 0) {
                     double recoveredValue17 = (recoveredValue7 - recoveredValue10);
                     double recoveredValue18 = (recoveredValue13 / recoveredValue17);
                     double recoveredValue19 = (double)(recoveredValue16);
                     double recoveredValue20 = (recoveredValue18 * recoveredValue19);
                     float recoveredValue21 = (float)(recoveredValue20);
                     return (float)(recoveredValue21);
                  } else {
                     com.spire.presentation.packages.sprvpba recoveredValue22 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                     float recoveredValue23 = ((com.spire.presentation.packages.sprvpba)(recoveredValue22)).spr_u222B__u00AC_();
                     float recoveredValue24 = recoveredValue23;
                     double recoveredValue25 = (recoveredValue7 - recoveredValue10);
                     double recoveredValue26 = (recoveredValue13 / recoveredValue25);
                     double recoveredValue27 = (double)(recoveredValue24);
                     double recoveredValue28 = (recoveredValue26 * recoveredValue27);
                     float recoveredValue29 = (float)(recoveredValue28);
                     return (float)(recoveredValue29);
                  }
               } else {
                  double recoveredValue30 = (recoveredValue7 - recoveredValue4);
                  double recoveredValue31 = recoveredValue30;
                  com.spire.presentation.packages.sprvpba recoveredValue32 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                  float recoveredValue33 = ((com.spire.presentation.packages.sprvpba)(recoveredValue32)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue34 = recoveredValue33;
                  if ((arg1 ? 1 : 0) == 0) {
                     double recoveredValue35 = (recoveredValue7 - recoveredValue10);
                     double recoveredValue36 = (recoveredValue31 / recoveredValue35);
                     double recoveredValue37 = (double)(recoveredValue34);
                     double recoveredValue38 = (recoveredValue36 * recoveredValue37);
                     float recoveredValue39 = (float)(recoveredValue38);
                     return (float)(recoveredValue39);
                  } else {
                     com.spire.presentation.packages.sprvpba recoveredValue40 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                     float recoveredValue41 = ((com.spire.presentation.packages.sprvpba)(recoveredValue40)).spr_u222B__u00AC_();
                     float recoveredValue42 = recoveredValue41;
                     double recoveredValue43 = (recoveredValue7 - recoveredValue10);
                     double recoveredValue44 = (recoveredValue31 / recoveredValue43);
                     double recoveredValue45 = (double)(recoveredValue42);
                     double recoveredValue46 = (recoveredValue44 * recoveredValue45);
                     float recoveredValue47 = (float)(recoveredValue46);
                     return (float)(recoveredValue47);
                  }
               }
            } else {
               double recoveredValue48 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2551__u00A9_();
               double recoveredValue49 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2021__u3004_((double)(recoveredValue48));
               double recoveredValue50 = recoveredValue49;
               boolean recoveredValue51 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2022__u2018_();
               if ((recoveredValue51 ? 1 : 0) == 0) {
                  double recoveredValue52 = (recoveredValue4 - recoveredValue50);
                  double recoveredValue53 = recoveredValue52;
                  com.spire.presentation.packages.sprvpba recoveredValue54 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                  float recoveredValue55 = ((com.spire.presentation.packages.sprvpba)(recoveredValue54)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue56 = recoveredValue55;
                  if ((arg1 ? 1 : 0) == 0) {
                     double recoveredValue57 = (recoveredValue7 - recoveredValue50);
                     double recoveredValue58 = (recoveredValue53 / recoveredValue57);
                     double recoveredValue59 = (double)(recoveredValue56);
                     double recoveredValue60 = (recoveredValue58 * recoveredValue59);
                     float recoveredValue61 = (float)(recoveredValue60);
                     return (float)(recoveredValue61);
                  } else {
                     com.spire.presentation.packages.sprvpba recoveredValue62 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                     float recoveredValue63 = ((com.spire.presentation.packages.sprvpba)(recoveredValue62)).spr_u222B__u00AC_();
                     float recoveredValue64 = recoveredValue63;
                     double recoveredValue65 = (recoveredValue7 - recoveredValue50);
                     double recoveredValue66 = (recoveredValue53 / recoveredValue65);
                     double recoveredValue67 = (double)(recoveredValue64);
                     double recoveredValue68 = (recoveredValue66 * recoveredValue67);
                     float recoveredValue69 = (float)(recoveredValue68);
                     return (float)(recoveredValue69);
                  }
               } else {
                  double recoveredValue70 = (recoveredValue7 - recoveredValue4);
                  double recoveredValue71 = recoveredValue70;
                  com.spire.presentation.packages.sprvpba recoveredValue72 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                  float recoveredValue73 = ((com.spire.presentation.packages.sprvpba)(recoveredValue72)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue74 = recoveredValue73;
                  if ((arg1 ? 1 : 0) == 0) {
                     double recoveredValue75 = (recoveredValue7 - recoveredValue50);
                     double recoveredValue76 = (recoveredValue71 / recoveredValue75);
                     double recoveredValue77 = (double)(recoveredValue74);
                     double recoveredValue78 = (recoveredValue76 * recoveredValue77);
                     float recoveredValue79 = (float)(recoveredValue78);
                     return (float)(recoveredValue79);
                  } else {
                     com.spire.presentation.packages.sprvpba recoveredValue80 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                     float recoveredValue81 = ((com.spire.presentation.packages.sprvpba)(recoveredValue80)).spr_u222B__u00AC_();
                     float recoveredValue82 = recoveredValue81;
                     double recoveredValue83 = (recoveredValue7 - recoveredValue50);
                     double recoveredValue84 = (recoveredValue71 / recoveredValue83);
                     double recoveredValue85 = (double)(recoveredValue82);
                     double recoveredValue86 = (recoveredValue84 * recoveredValue85);
                     float recoveredValue87 = (float)(recoveredValue86);
                     return (float)(recoveredValue87);
                  }
               }
            }
         } else {
            double recoveredValue88 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2510__u00A9_();
            double recoveredValue89 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2021__u3004_((double)(recoveredValue88));
            double recoveredValue90 = recoveredValue89;
            boolean recoveredValue91 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u232E__u2018_();
            if ((recoveredValue91 ? 1 : 0) == 0) {
               double recoveredValue92 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2551__u00A9_();
               double recoveredValue93 = recoveredValue92;
               boolean recoveredValue94 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2022__u2018_();
               if ((recoveredValue94 ? 1 : 0) == 0) {
                  double recoveredValue95 = (recoveredValue4 - recoveredValue93);
                  double recoveredValue96 = recoveredValue95;
                  com.spire.presentation.packages.sprvpba recoveredValue97 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                  float recoveredValue98 = ((com.spire.presentation.packages.sprvpba)(recoveredValue97)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue99 = recoveredValue98;
                  if ((arg1 ? 1 : 0) == 0) {
                     double recoveredValue100 = (recoveredValue90 - recoveredValue93);
                     double recoveredValue101 = (recoveredValue96 / recoveredValue100);
                     double recoveredValue102 = (double)(recoveredValue99);
                     double recoveredValue103 = (recoveredValue101 * recoveredValue102);
                     float recoveredValue104 = (float)(recoveredValue103);
                     return (float)(recoveredValue104);
                  } else {
                     com.spire.presentation.packages.sprvpba recoveredValue105 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                     float recoveredValue106 = ((com.spire.presentation.packages.sprvpba)(recoveredValue105)).spr_u222B__u00AC_();
                     float recoveredValue107 = recoveredValue106;
                     double recoveredValue108 = (recoveredValue90 - recoveredValue93);
                     double recoveredValue109 = (recoveredValue96 / recoveredValue108);
                     double recoveredValue110 = (double)(recoveredValue107);
                     double recoveredValue111 = (recoveredValue109 * recoveredValue110);
                     float recoveredValue112 = (float)(recoveredValue111);
                     return (float)(recoveredValue112);
                  }
               } else {
                  double recoveredValue113 = (recoveredValue90 - recoveredValue4);
                  double recoveredValue114 = recoveredValue113;
                  com.spire.presentation.packages.sprvpba recoveredValue115 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                  float recoveredValue116 = ((com.spire.presentation.packages.sprvpba)(recoveredValue115)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue117 = recoveredValue116;
                  if ((arg1 ? 1 : 0) == 0) {
                     double recoveredValue118 = (recoveredValue90 - recoveredValue93);
                     double recoveredValue119 = (recoveredValue114 / recoveredValue118);
                     double recoveredValue120 = (double)(recoveredValue117);
                     double recoveredValue121 = (recoveredValue119 * recoveredValue120);
                     float recoveredValue122 = (float)(recoveredValue121);
                     return (float)(recoveredValue122);
                  } else {
                     com.spire.presentation.packages.sprvpba recoveredValue123 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                     float recoveredValue124 = ((com.spire.presentation.packages.sprvpba)(recoveredValue123)).spr_u222B__u00AC_();
                     float recoveredValue125 = recoveredValue124;
                     double recoveredValue126 = (recoveredValue90 - recoveredValue93);
                     double recoveredValue127 = (recoveredValue114 / recoveredValue126);
                     double recoveredValue128 = (double)(recoveredValue125);
                     double recoveredValue129 = (recoveredValue127 * recoveredValue128);
                     float recoveredValue130 = (float)(recoveredValue129);
                     return (float)(recoveredValue130);
                  }
               }
            } else {
               double recoveredValue131 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2551__u00A9_();
               double recoveredValue132 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2021__u3004_((double)(recoveredValue131));
               double recoveredValue133 = recoveredValue132;
               boolean recoveredValue134 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2022__u2018_();
               if ((recoveredValue134 ? 1 : 0) == 0) {
                  double recoveredValue135 = (recoveredValue4 - recoveredValue133);
                  double recoveredValue136 = recoveredValue135;
                  com.spire.presentation.packages.sprvpba recoveredValue137 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                  float recoveredValue138 = ((com.spire.presentation.packages.sprvpba)(recoveredValue137)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue139 = recoveredValue138;
                  if ((arg1 ? 1 : 0) == 0) {
                     double recoveredValue140 = (recoveredValue90 - recoveredValue133);
                     double recoveredValue141 = (recoveredValue136 / recoveredValue140);
                     double recoveredValue142 = (double)(recoveredValue139);
                     double recoveredValue143 = (recoveredValue141 * recoveredValue142);
                     float recoveredValue144 = (float)(recoveredValue143);
                     return (float)(recoveredValue144);
                  } else {
                     com.spire.presentation.packages.sprvpba recoveredValue145 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                     float recoveredValue146 = ((com.spire.presentation.packages.sprvpba)(recoveredValue145)).spr_u222B__u00AC_();
                     float recoveredValue147 = recoveredValue146;
                     double recoveredValue148 = (recoveredValue90 - recoveredValue133);
                     double recoveredValue149 = (recoveredValue136 / recoveredValue148);
                     double recoveredValue150 = (double)(recoveredValue147);
                     double recoveredValue151 = (recoveredValue149 * recoveredValue150);
                     float recoveredValue152 = (float)(recoveredValue151);
                     return (float)(recoveredValue152);
                  }
               } else {
                  double recoveredValue153 = (recoveredValue90 - recoveredValue4);
                  double recoveredValue154 = recoveredValue153;
                  com.spire.presentation.packages.sprvpba recoveredValue155 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                  float recoveredValue156 = ((com.spire.presentation.packages.sprvpba)(recoveredValue155)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue157 = recoveredValue156;
                  if ((arg1 ? 1 : 0) == 0) {
                     double recoveredValue158 = (recoveredValue90 - recoveredValue133);
                     double recoveredValue159 = (recoveredValue154 / recoveredValue158);
                     double recoveredValue160 = (double)(recoveredValue157);
                     double recoveredValue161 = (recoveredValue159 * recoveredValue160);
                     float recoveredValue162 = (float)(recoveredValue161);
                     return (float)(recoveredValue162);
                  } else {
                     com.spire.presentation.packages.sprvpba recoveredValue163 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                     float recoveredValue164 = ((com.spire.presentation.packages.sprvpba)(recoveredValue163)).spr_u222B__u00AC_();
                     float recoveredValue165 = recoveredValue164;
                     double recoveredValue166 = (recoveredValue90 - recoveredValue133);
                     double recoveredValue167 = (recoveredValue154 / recoveredValue166);
                     double recoveredValue168 = (double)(recoveredValue165);
                     double recoveredValue169 = (recoveredValue167 * recoveredValue168);
                     float recoveredValue170 = (float)(recoveredValue169);
                     return (float)(recoveredValue170);
                  }
               }
            }
         }
      } else {
         double recoveredValue171 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u246B__u2026_();
         double recoveredValue172 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2021__u3004_((double)(recoveredValue171));
         double recoveredValue173 = recoveredValue172;
         boolean recoveredValue174 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u232E__u2018_();
         if ((recoveredValue174 ? 1 : 0) == 0) {
            double recoveredValue175 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2510__u00A9_();
            double recoveredValue176 = recoveredValue175;
            boolean recoveredValue177 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u232E__u2018_();
            if ((recoveredValue177 ? 1 : 0) == 0) {
               double recoveredValue178 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2551__u00A9_();
               double recoveredValue179 = recoveredValue178;
               boolean recoveredValue180 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2022__u2018_();
               if ((recoveredValue180 ? 1 : 0) == 0) {
                  double recoveredValue181 = (recoveredValue173 - recoveredValue179);
                  double recoveredValue182 = recoveredValue181;
                  com.spire.presentation.packages.sprvpba recoveredValue183 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                  float recoveredValue184 = ((com.spire.presentation.packages.sprvpba)(recoveredValue183)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue185 = recoveredValue184;
                  if ((arg1 ? 1 : 0) == 0) {
                     double recoveredValue186 = (recoveredValue176 - recoveredValue179);
                     double recoveredValue187 = (recoveredValue182 / recoveredValue186);
                     double recoveredValue188 = (double)(recoveredValue185);
                     double recoveredValue189 = (recoveredValue187 * recoveredValue188);
                     float recoveredValue190 = (float)(recoveredValue189);
                     return (float)(recoveredValue190);
                  } else {
                     com.spire.presentation.packages.sprvpba recoveredValue191 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                     float recoveredValue192 = ((com.spire.presentation.packages.sprvpba)(recoveredValue191)).spr_u222B__u00AC_();
                     float recoveredValue193 = recoveredValue192;
                     double recoveredValue194 = (recoveredValue176 - recoveredValue179);
                     double recoveredValue195 = (recoveredValue182 / recoveredValue194);
                     double recoveredValue196 = (double)(recoveredValue193);
                     double recoveredValue197 = (recoveredValue195 * recoveredValue196);
                     float recoveredValue198 = (float)(recoveredValue197);
                     return (float)(recoveredValue198);
                  }
               } else {
                  double recoveredValue199 = (recoveredValue176 - recoveredValue173);
                  double recoveredValue200 = recoveredValue199;
                  com.spire.presentation.packages.sprvpba recoveredValue201 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                  float recoveredValue202 = ((com.spire.presentation.packages.sprvpba)(recoveredValue201)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue203 = recoveredValue202;
                  if ((arg1 ? 1 : 0) == 0) {
                     double recoveredValue204 = (recoveredValue176 - recoveredValue179);
                     double recoveredValue205 = (recoveredValue200 / recoveredValue204);
                     double recoveredValue206 = (double)(recoveredValue203);
                     double recoveredValue207 = (recoveredValue205 * recoveredValue206);
                     float recoveredValue208 = (float)(recoveredValue207);
                     return (float)(recoveredValue208);
                  } else {
                     com.spire.presentation.packages.sprvpba recoveredValue209 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                     float recoveredValue210 = ((com.spire.presentation.packages.sprvpba)(recoveredValue209)).spr_u222B__u00AC_();
                     float recoveredValue211 = recoveredValue210;
                     double recoveredValue212 = (recoveredValue176 - recoveredValue179);
                     double recoveredValue213 = (recoveredValue200 / recoveredValue212);
                     double recoveredValue214 = (double)(recoveredValue211);
                     double recoveredValue215 = (recoveredValue213 * recoveredValue214);
                     float recoveredValue216 = (float)(recoveredValue215);
                     return (float)(recoveredValue216);
                  }
               }
            } else {
               double recoveredValue217 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2551__u00A9_();
               double recoveredValue218 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2021__u3004_((double)(recoveredValue217));
               double recoveredValue219 = recoveredValue218;
               boolean recoveredValue220 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2022__u2018_();
               if ((recoveredValue220 ? 1 : 0) == 0) {
                  double recoveredValue221 = (recoveredValue173 - recoveredValue219);
                  double recoveredValue222 = recoveredValue221;
                  com.spire.presentation.packages.sprvpba recoveredValue223 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                  float recoveredValue224 = ((com.spire.presentation.packages.sprvpba)(recoveredValue223)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue225 = recoveredValue224;
                  if ((arg1 ? 1 : 0) == 0) {
                     double recoveredValue226 = (recoveredValue176 - recoveredValue219);
                     double recoveredValue227 = (recoveredValue222 / recoveredValue226);
                     double recoveredValue228 = (double)(recoveredValue225);
                     double recoveredValue229 = (recoveredValue227 * recoveredValue228);
                     float recoveredValue230 = (float)(recoveredValue229);
                     return (float)(recoveredValue230);
                  } else {
                     com.spire.presentation.packages.sprvpba recoveredValue231 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                     float recoveredValue232 = ((com.spire.presentation.packages.sprvpba)(recoveredValue231)).spr_u222B__u00AC_();
                     float recoveredValue233 = recoveredValue232;
                     double recoveredValue234 = (recoveredValue176 - recoveredValue219);
                     double recoveredValue235 = (recoveredValue222 / recoveredValue234);
                     double recoveredValue236 = (double)(recoveredValue233);
                     double recoveredValue237 = (recoveredValue235 * recoveredValue236);
                     float recoveredValue238 = (float)(recoveredValue237);
                     return (float)(recoveredValue238);
                  }
               } else {
                  double recoveredValue239 = (recoveredValue176 - recoveredValue173);
                  double recoveredValue240 = recoveredValue239;
                  com.spire.presentation.packages.sprvpba recoveredValue241 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                  float recoveredValue242 = ((com.spire.presentation.packages.sprvpba)(recoveredValue241)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue243 = recoveredValue242;
                  if ((arg1 ? 1 : 0) == 0) {
                     double recoveredValue244 = (recoveredValue176 - recoveredValue219);
                     double recoveredValue245 = (recoveredValue240 / recoveredValue244);
                     double recoveredValue246 = (double)(recoveredValue243);
                     double recoveredValue247 = (recoveredValue245 * recoveredValue246);
                     float recoveredValue248 = (float)(recoveredValue247);
                     return (float)(recoveredValue248);
                  } else {
                     com.spire.presentation.packages.sprvpba recoveredValue249 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                     float recoveredValue250 = ((com.spire.presentation.packages.sprvpba)(recoveredValue249)).spr_u222B__u00AC_();
                     float recoveredValue251 = recoveredValue250;
                     double recoveredValue252 = (recoveredValue176 - recoveredValue219);
                     double recoveredValue253 = (recoveredValue240 / recoveredValue252);
                     double recoveredValue254 = (double)(recoveredValue251);
                     double recoveredValue255 = (recoveredValue253 * recoveredValue254);
                     float recoveredValue256 = (float)(recoveredValue255);
                     return (float)(recoveredValue256);
                  }
               }
            }
         } else {
            double recoveredValue257 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2510__u00A9_();
            double recoveredValue258 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2021__u3004_((double)(recoveredValue257));
            double recoveredValue259 = recoveredValue258;
            boolean recoveredValue260 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u232E__u2018_();
            if ((recoveredValue260 ? 1 : 0) == 0) {
               double recoveredValue261 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2551__u00A9_();
               double recoveredValue262 = recoveredValue261;
               boolean recoveredValue263 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2022__u2018_();
               if ((recoveredValue263 ? 1 : 0) == 0) {
                  double recoveredValue264 = (recoveredValue173 - recoveredValue262);
                  double recoveredValue265 = recoveredValue264;
                  com.spire.presentation.packages.sprvpba recoveredValue266 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                  float recoveredValue267 = ((com.spire.presentation.packages.sprvpba)(recoveredValue266)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue268 = recoveredValue267;
                  if ((arg1 ? 1 : 0) == 0) {
                     double recoveredValue269 = (recoveredValue259 - recoveredValue262);
                     double recoveredValue270 = (recoveredValue265 / recoveredValue269);
                     double recoveredValue271 = (double)(recoveredValue268);
                     double recoveredValue272 = (recoveredValue270 * recoveredValue271);
                     float recoveredValue273 = (float)(recoveredValue272);
                     return (float)(recoveredValue273);
                  } else {
                     com.spire.presentation.packages.sprvpba recoveredValue274 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                     float recoveredValue275 = ((com.spire.presentation.packages.sprvpba)(recoveredValue274)).spr_u222B__u00AC_();
                     float recoveredValue276 = recoveredValue275;
                     double recoveredValue277 = (recoveredValue259 - recoveredValue262);
                     double recoveredValue278 = (recoveredValue265 / recoveredValue277);
                     double recoveredValue279 = (double)(recoveredValue276);
                     double recoveredValue280 = (recoveredValue278 * recoveredValue279);
                     float recoveredValue281 = (float)(recoveredValue280);
                     return (float)(recoveredValue281);
                  }
               } else {
                  double recoveredValue282 = (recoveredValue259 - recoveredValue173);
                  double recoveredValue283 = recoveredValue282;
                  com.spire.presentation.packages.sprvpba recoveredValue284 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                  float recoveredValue285 = ((com.spire.presentation.packages.sprvpba)(recoveredValue284)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue286 = recoveredValue285;
                  if ((arg1 ? 1 : 0) == 0) {
                     double recoveredValue287 = (recoveredValue259 - recoveredValue262);
                     double recoveredValue288 = (recoveredValue283 / recoveredValue287);
                     double recoveredValue289 = (double)(recoveredValue286);
                     double recoveredValue290 = (recoveredValue288 * recoveredValue289);
                     float recoveredValue291 = (float)(recoveredValue290);
                     return (float)(recoveredValue291);
                  } else {
                     com.spire.presentation.packages.sprvpba recoveredValue292 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                     float recoveredValue293 = ((com.spire.presentation.packages.sprvpba)(recoveredValue292)).spr_u222B__u00AC_();
                     float recoveredValue294 = recoveredValue293;
                     double recoveredValue295 = (recoveredValue259 - recoveredValue262);
                     double recoveredValue296 = (recoveredValue283 / recoveredValue295);
                     double recoveredValue297 = (double)(recoveredValue294);
                     double recoveredValue298 = (recoveredValue296 * recoveredValue297);
                     float recoveredValue299 = (float)(recoveredValue298);
                     return (float)(recoveredValue299);
                  }
               }
            } else {
               double recoveredValue300 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2551__u00A9_();
               double recoveredValue301 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2021__u3004_((double)(recoveredValue300));
               double recoveredValue302 = recoveredValue301;
               boolean recoveredValue303 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2022__u2018_();
               if ((recoveredValue303 ? 1 : 0) == 0) {
                  double recoveredValue304 = (recoveredValue173 - recoveredValue302);
                  double recoveredValue305 = recoveredValue304;
                  com.spire.presentation.packages.sprvpba recoveredValue306 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                  float recoveredValue307 = ((com.spire.presentation.packages.sprvpba)(recoveredValue306)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue308 = recoveredValue307;
                  if ((arg1 ? 1 : 0) == 0) {
                     double recoveredValue309 = (recoveredValue259 - recoveredValue302);
                     double recoveredValue310 = (recoveredValue305 / recoveredValue309);
                     double recoveredValue311 = (double)(recoveredValue308);
                     double recoveredValue312 = (recoveredValue310 * recoveredValue311);
                     float recoveredValue313 = (float)(recoveredValue312);
                     return (float)(recoveredValue313);
                  } else {
                     com.spire.presentation.packages.sprvpba recoveredValue314 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                     float recoveredValue315 = ((com.spire.presentation.packages.sprvpba)(recoveredValue314)).spr_u222B__u00AC_();
                     float recoveredValue316 = recoveredValue315;
                     double recoveredValue317 = (recoveredValue259 - recoveredValue302);
                     double recoveredValue318 = (recoveredValue305 / recoveredValue317);
                     double recoveredValue319 = (double)(recoveredValue316);
                     double recoveredValue320 = (recoveredValue318 * recoveredValue319);
                     float recoveredValue321 = (float)(recoveredValue320);
                     return (float)(recoveredValue321);
                  }
               } else {
                  double recoveredValue322 = (recoveredValue259 - recoveredValue173);
                  double recoveredValue323 = recoveredValue322;
                  com.spire.presentation.packages.sprvpba recoveredValue324 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                  float recoveredValue325 = ((com.spire.presentation.packages.sprvpba)(recoveredValue324)).spr_u2525__uFEFF__u2014_();
                  float recoveredValue326 = recoveredValue325;
                  if ((arg1 ? 1 : 0) == 0) {
                     double recoveredValue327 = (recoveredValue259 - recoveredValue302);
                     double recoveredValue328 = (recoveredValue323 / recoveredValue327);
                     double recoveredValue329 = (double)(recoveredValue326);
                     double recoveredValue330 = (recoveredValue328 * recoveredValue329);
                     float recoveredValue331 = (float)(recoveredValue330);
                     return (float)(recoveredValue331);
                  } else {
                     com.spire.presentation.packages.sprvpba recoveredValue332 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u201C__u3004_();
                     float recoveredValue333 = ((com.spire.presentation.packages.sprvpba)(recoveredValue332)).spr_u222B__u00AC_();
                     float recoveredValue334 = recoveredValue333;
                     double recoveredValue335 = (recoveredValue259 - recoveredValue302);
                     double recoveredValue336 = (recoveredValue323 / recoveredValue335);
                     double recoveredValue337 = (double)(recoveredValue334);
                     double recoveredValue338 = (recoveredValue336 * recoveredValue337);
                     float recoveredValue339 = (float)(recoveredValue338);
                     return (float)(recoveredValue339);
                  }
               }
            }
         }
      }
   }


    private static com.spire.presentation.packages.sprpeja spr_u2514__u2102_(com.spire.presentation.packages.sprsuja[] arg0) {
      float recoveredValue0 = 2147483648.0F;
      float recoveredValue1 = 0.0F;
      float recoveredValue2 = 2147483648.0F;
      float recoveredValue3 = 0.0F;
      int recoveredValue4 = 0;
      float recoveredValue5 = (float)(recoveredValue0);
      float recoveredValue6 = (float)(recoveredValue1);
      float recoveredValue7 = (float)(recoveredValue2);
      float recoveredValue8 = (float)(recoveredValue3);
      int recoveredValue9 = (int)(recoveredValue4);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         int recoveredValue12 = arg0.length;
         if (recoveredValue10 >= recoveredValue12) {
            com.spire.presentation.packages.sprpeja recoveredValue20 = new com.spire.presentation.packages.sprpeja((int)(((int)(recoveredValue7))), (int)(((int)(recoveredValue5))), (int)(((int)(((recoveredValue8 - recoveredValue7))))), (int)(((int)(((recoveredValue6 - recoveredValue5))))));
            return (com.spire.presentation.packages.sprpeja)(recoveredValue20);
         } else {
            com.spire.presentation.packages.sprsuja recoveredValue21 = arg0[recoveredValue9];
            com.spire.presentation.packages.sprsuja recoveredValue22 = recoveredValue21;
            float recoveredValue23 = ((com.spire.presentation.packages.sprsuja)(recoveredValue21)).spr_u2546__uFEFF__u2014_();
            int recoveredValue24 = (recoveredValue23 < recoveredValue7 ? -1 : recoveredValue23 == recoveredValue7 ? 0 : 1);
            if (recoveredValue24 >= 0) {
               float recoveredValue25 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u2546__uFEFF__u2014_();
               int recoveredValue26 = (recoveredValue25 > recoveredValue8 ? 1 : recoveredValue25 == recoveredValue8 ? 0 : -1);
               if (recoveredValue26 <= 0) {
                  float recoveredValue27 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                  int recoveredValue28 = (recoveredValue27 < recoveredValue5 ? -1 : recoveredValue27 == recoveredValue5 ? 0 : 1);
                  if (recoveredValue28 >= 0) {
                     float recoveredValue29 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                     int recoveredValue30 = (recoveredValue29 > recoveredValue6 ? 1 : recoveredValue29 == recoveredValue6 ? 0 : -1);
                     if (recoveredValue30 <= 0) {
                        int recoveredValue31 = recoveredValue9 + (1);
                        float recoveredValue32 = (float)(recoveredValue5);
                        float recoveredValue33 = (float)(recoveredValue6);
                        float recoveredValue34 = (float)(recoveredValue7);
                        float recoveredValue35 = (float)(recoveredValue8);
                        int recoveredValue36 = (int)(recoveredValue31);
                        int recoveredValue37 = (int)(recoveredValue31);
                        recoveredValue5 = recoveredValue32;
                        recoveredValue6 = recoveredValue33;
                        recoveredValue7 = recoveredValue34;
                        recoveredValue8 = recoveredValue35;
                        recoveredValue9 = recoveredValue36;
                        recoveredValue10 = recoveredValue37;
                        continue looprecoveredValue11;
                     } else {
                        float recoveredValue38 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                        float recoveredValue39 = recoveredValue38;
                        int recoveredValue40 = recoveredValue9 + (1);
                        float recoveredValue41 = (float)(recoveredValue5);
                        float recoveredValue42 = (float)(recoveredValue39);
                        float recoveredValue43 = (float)(recoveredValue7);
                        float recoveredValue44 = (float)(recoveredValue8);
                        int recoveredValue45 = (int)(recoveredValue40);
                        int recoveredValue46 = (int)(recoveredValue40);
                        recoveredValue5 = recoveredValue41;
                        recoveredValue6 = recoveredValue42;
                        recoveredValue7 = recoveredValue43;
                        recoveredValue8 = recoveredValue44;
                        recoveredValue9 = recoveredValue45;
                        recoveredValue10 = recoveredValue46;
                        continue looprecoveredValue11;
                     }
                  } else {
                     float recoveredValue47 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                     float recoveredValue48 = recoveredValue47;
                     float recoveredValue49 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                     int recoveredValue50 = (recoveredValue49 > recoveredValue6 ? 1 : recoveredValue49 == recoveredValue6 ? 0 : -1);
                     if (recoveredValue50 <= 0) {
                        int recoveredValue51 = recoveredValue9 + (1);
                        float recoveredValue52 = (float)(recoveredValue48);
                        float recoveredValue53 = (float)(recoveredValue6);
                        float recoveredValue54 = (float)(recoveredValue7);
                        float recoveredValue55 = (float)(recoveredValue8);
                        int recoveredValue56 = (int)(recoveredValue51);
                        int recoveredValue57 = (int)(recoveredValue51);
                        recoveredValue5 = recoveredValue52;
                        recoveredValue6 = recoveredValue53;
                        recoveredValue7 = recoveredValue54;
                        recoveredValue8 = recoveredValue55;
                        recoveredValue9 = recoveredValue56;
                        recoveredValue10 = recoveredValue57;
                        continue looprecoveredValue11;
                     } else {
                        float recoveredValue58 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                        float recoveredValue59 = recoveredValue58;
                        int recoveredValue60 = recoveredValue9 + (1);
                        float recoveredValue61 = (float)(recoveredValue48);
                        float recoveredValue62 = (float)(recoveredValue59);
                        float recoveredValue63 = (float)(recoveredValue7);
                        float recoveredValue64 = (float)(recoveredValue8);
                        int recoveredValue65 = (int)(recoveredValue60);
                        int recoveredValue66 = (int)(recoveredValue60);
                        recoveredValue5 = recoveredValue61;
                        recoveredValue6 = recoveredValue62;
                        recoveredValue7 = recoveredValue63;
                        recoveredValue8 = recoveredValue64;
                        recoveredValue9 = recoveredValue65;
                        recoveredValue10 = recoveredValue66;
                        continue looprecoveredValue11;
                     }
                  }
               } else {
                  float recoveredValue67 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue68 = recoveredValue67;
                  float recoveredValue69 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                  int recoveredValue70 = (recoveredValue69 < recoveredValue5 ? -1 : recoveredValue69 == recoveredValue5 ? 0 : 1);
                  if (recoveredValue70 >= 0) {
                     float recoveredValue71 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                     int recoveredValue72 = (recoveredValue71 > recoveredValue6 ? 1 : recoveredValue71 == recoveredValue6 ? 0 : -1);
                     if (recoveredValue72 <= 0) {
                        int recoveredValue73 = recoveredValue9 + (1);
                        float recoveredValue74 = (float)(recoveredValue5);
                        float recoveredValue75 = (float)(recoveredValue6);
                        float recoveredValue76 = (float)(recoveredValue7);
                        float recoveredValue77 = (float)(recoveredValue68);
                        int recoveredValue78 = (int)(recoveredValue73);
                        int recoveredValue79 = (int)(recoveredValue73);
                        recoveredValue5 = recoveredValue74;
                        recoveredValue6 = recoveredValue75;
                        recoveredValue7 = recoveredValue76;
                        recoveredValue8 = recoveredValue77;
                        recoveredValue9 = recoveredValue78;
                        recoveredValue10 = recoveredValue79;
                        continue looprecoveredValue11;
                     } else {
                        float recoveredValue80 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                        float recoveredValue81 = recoveredValue80;
                        int recoveredValue82 = recoveredValue9 + (1);
                        float recoveredValue83 = (float)(recoveredValue5);
                        float recoveredValue84 = (float)(recoveredValue81);
                        float recoveredValue85 = (float)(recoveredValue7);
                        float recoveredValue86 = (float)(recoveredValue68);
                        int recoveredValue87 = (int)(recoveredValue82);
                        int recoveredValue88 = (int)(recoveredValue82);
                        recoveredValue5 = recoveredValue83;
                        recoveredValue6 = recoveredValue84;
                        recoveredValue7 = recoveredValue85;
                        recoveredValue8 = recoveredValue86;
                        recoveredValue9 = recoveredValue87;
                        recoveredValue10 = recoveredValue88;
                        continue looprecoveredValue11;
                     }
                  } else {
                     float recoveredValue89 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                     float recoveredValue90 = recoveredValue89;
                     float recoveredValue91 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                     int recoveredValue92 = (recoveredValue91 > recoveredValue6 ? 1 : recoveredValue91 == recoveredValue6 ? 0 : -1);
                     if (recoveredValue92 <= 0) {
                        int recoveredValue93 = recoveredValue9 + (1);
                        float recoveredValue94 = (float)(recoveredValue90);
                        float recoveredValue95 = (float)(recoveredValue6);
                        float recoveredValue96 = (float)(recoveredValue7);
                        float recoveredValue97 = (float)(recoveredValue68);
                        int recoveredValue98 = (int)(recoveredValue93);
                        int recoveredValue99 = (int)(recoveredValue93);
                        recoveredValue5 = recoveredValue94;
                        recoveredValue6 = recoveredValue95;
                        recoveredValue7 = recoveredValue96;
                        recoveredValue8 = recoveredValue97;
                        recoveredValue9 = recoveredValue98;
                        recoveredValue10 = recoveredValue99;
                        continue looprecoveredValue11;
                     } else {
                        float recoveredValue100 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                        float recoveredValue101 = recoveredValue100;
                        int recoveredValue102 = recoveredValue9 + (1);
                        float recoveredValue103 = (float)(recoveredValue90);
                        float recoveredValue104 = (float)(recoveredValue101);
                        float recoveredValue105 = (float)(recoveredValue7);
                        float recoveredValue106 = (float)(recoveredValue68);
                        int recoveredValue107 = (int)(recoveredValue102);
                        int recoveredValue108 = (int)(recoveredValue102);
                        recoveredValue5 = recoveredValue103;
                        recoveredValue6 = recoveredValue104;
                        recoveredValue7 = recoveredValue105;
                        recoveredValue8 = recoveredValue106;
                        recoveredValue9 = recoveredValue107;
                        recoveredValue10 = recoveredValue108;
                        continue looprecoveredValue11;
                     }
                  }
               }
            } else {
               float recoveredValue109 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u2546__uFEFF__u2014_();
               float recoveredValue110 = recoveredValue109;
               float recoveredValue111 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u2546__uFEFF__u2014_();
               int recoveredValue112 = (recoveredValue111 > recoveredValue8 ? 1 : recoveredValue111 == recoveredValue8 ? 0 : -1);
               if (recoveredValue112 <= 0) {
                  float recoveredValue113 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                  int recoveredValue114 = (recoveredValue113 < recoveredValue5 ? -1 : recoveredValue113 == recoveredValue5 ? 0 : 1);
                  if (recoveredValue114 >= 0) {
                     float recoveredValue115 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                     int recoveredValue116 = (recoveredValue115 > recoveredValue6 ? 1 : recoveredValue115 == recoveredValue6 ? 0 : -1);
                     if (recoveredValue116 <= 0) {
                        int recoveredValue117 = recoveredValue9 + (1);
                        float recoveredValue118 = (float)(recoveredValue5);
                        float recoveredValue119 = (float)(recoveredValue6);
                        float recoveredValue120 = (float)(recoveredValue110);
                        float recoveredValue121 = (float)(recoveredValue8);
                        int recoveredValue122 = (int)(recoveredValue117);
                        int recoveredValue123 = (int)(recoveredValue117);
                        recoveredValue5 = recoveredValue118;
                        recoveredValue6 = recoveredValue119;
                        recoveredValue7 = recoveredValue120;
                        recoveredValue8 = recoveredValue121;
                        recoveredValue9 = recoveredValue122;
                        recoveredValue10 = recoveredValue123;
                        continue looprecoveredValue11;
                     } else {
                        float recoveredValue124 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                        float recoveredValue125 = recoveredValue124;
                        int recoveredValue126 = recoveredValue9 + (1);
                        float recoveredValue127 = (float)(recoveredValue5);
                        float recoveredValue128 = (float)(recoveredValue125);
                        float recoveredValue129 = (float)(recoveredValue110);
                        float recoveredValue130 = (float)(recoveredValue8);
                        int recoveredValue131 = (int)(recoveredValue126);
                        int recoveredValue132 = (int)(recoveredValue126);
                        recoveredValue5 = recoveredValue127;
                        recoveredValue6 = recoveredValue128;
                        recoveredValue7 = recoveredValue129;
                        recoveredValue8 = recoveredValue130;
                        recoveredValue9 = recoveredValue131;
                        recoveredValue10 = recoveredValue132;
                        continue looprecoveredValue11;
                     }
                  } else {
                     float recoveredValue133 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                     float recoveredValue134 = recoveredValue133;
                     float recoveredValue135 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                     int recoveredValue136 = (recoveredValue135 > recoveredValue6 ? 1 : recoveredValue135 == recoveredValue6 ? 0 : -1);
                     if (recoveredValue136 <= 0) {
                        int recoveredValue137 = recoveredValue9 + (1);
                        float recoveredValue138 = (float)(recoveredValue134);
                        float recoveredValue139 = (float)(recoveredValue6);
                        float recoveredValue140 = (float)(recoveredValue110);
                        float recoveredValue141 = (float)(recoveredValue8);
                        int recoveredValue142 = (int)(recoveredValue137);
                        int recoveredValue143 = (int)(recoveredValue137);
                        recoveredValue5 = recoveredValue138;
                        recoveredValue6 = recoveredValue139;
                        recoveredValue7 = recoveredValue140;
                        recoveredValue8 = recoveredValue141;
                        recoveredValue9 = recoveredValue142;
                        recoveredValue10 = recoveredValue143;
                        continue looprecoveredValue11;
                     } else {
                        float recoveredValue144 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                        float recoveredValue145 = recoveredValue144;
                        int recoveredValue146 = recoveredValue9 + (1);
                        float recoveredValue147 = (float)(recoveredValue134);
                        float recoveredValue148 = (float)(recoveredValue145);
                        float recoveredValue149 = (float)(recoveredValue110);
                        float recoveredValue150 = (float)(recoveredValue8);
                        int recoveredValue151 = (int)(recoveredValue146);
                        int recoveredValue152 = (int)(recoveredValue146);
                        recoveredValue5 = recoveredValue147;
                        recoveredValue6 = recoveredValue148;
                        recoveredValue7 = recoveredValue149;
                        recoveredValue8 = recoveredValue150;
                        recoveredValue9 = recoveredValue151;
                        recoveredValue10 = recoveredValue152;
                        continue looprecoveredValue11;
                     }
                  }
               } else {
                  float recoveredValue153 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue154 = recoveredValue153;
                  float recoveredValue155 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                  int recoveredValue156 = (recoveredValue155 < recoveredValue5 ? -1 : recoveredValue155 == recoveredValue5 ? 0 : 1);
                  if (recoveredValue156 >= 0) {
                     float recoveredValue157 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                     int recoveredValue158 = (recoveredValue157 > recoveredValue6 ? 1 : recoveredValue157 == recoveredValue6 ? 0 : -1);
                     if (recoveredValue158 <= 0) {
                        int recoveredValue159 = recoveredValue9 + (1);
                        float recoveredValue160 = (float)(recoveredValue5);
                        float recoveredValue161 = (float)(recoveredValue6);
                        float recoveredValue162 = (float)(recoveredValue110);
                        float recoveredValue163 = (float)(recoveredValue154);
                        int recoveredValue164 = (int)(recoveredValue159);
                        int recoveredValue165 = (int)(recoveredValue159);
                        recoveredValue5 = recoveredValue160;
                        recoveredValue6 = recoveredValue161;
                        recoveredValue7 = recoveredValue162;
                        recoveredValue8 = recoveredValue163;
                        recoveredValue9 = recoveredValue164;
                        recoveredValue10 = recoveredValue165;
                        continue looprecoveredValue11;
                     } else {
                        float recoveredValue166 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                        float recoveredValue167 = recoveredValue166;
                        int recoveredValue168 = recoveredValue9 + (1);
                        float recoveredValue169 = (float)(recoveredValue5);
                        float recoveredValue170 = (float)(recoveredValue167);
                        float recoveredValue171 = (float)(recoveredValue110);
                        float recoveredValue172 = (float)(recoveredValue154);
                        int recoveredValue173 = (int)(recoveredValue168);
                        int recoveredValue174 = (int)(recoveredValue168);
                        recoveredValue5 = recoveredValue169;
                        recoveredValue6 = recoveredValue170;
                        recoveredValue7 = recoveredValue171;
                        recoveredValue8 = recoveredValue172;
                        recoveredValue9 = recoveredValue173;
                        recoveredValue10 = recoveredValue174;
                        continue looprecoveredValue11;
                     }
                  } else {
                     float recoveredValue175 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                     float recoveredValue176 = recoveredValue175;
                     float recoveredValue177 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                     int recoveredValue178 = (recoveredValue177 > recoveredValue6 ? 1 : recoveredValue177 == recoveredValue6 ? 0 : -1);
                     if (recoveredValue178 <= 0) {
                        int recoveredValue179 = recoveredValue9 + (1);
                        float recoveredValue180 = (float)(recoveredValue176);
                        float recoveredValue181 = (float)(recoveredValue6);
                        float recoveredValue182 = (float)(recoveredValue110);
                        float recoveredValue183 = (float)(recoveredValue154);
                        int recoveredValue184 = (int)(recoveredValue179);
                        int recoveredValue185 = (int)(recoveredValue179);
                        recoveredValue5 = recoveredValue180;
                        recoveredValue6 = recoveredValue181;
                        recoveredValue7 = recoveredValue182;
                        recoveredValue8 = recoveredValue183;
                        recoveredValue9 = recoveredValue184;
                        recoveredValue10 = recoveredValue185;
                        continue looprecoveredValue11;
                     } else {
                        float recoveredValue186 = ((com.spire.presentation.packages.sprsuja)(recoveredValue22)).spr_u3181_();
                        float recoveredValue187 = recoveredValue186;
                        int recoveredValue188 = recoveredValue9 + (1);
                        float recoveredValue189 = (float)(recoveredValue176);
                        float recoveredValue190 = (float)(recoveredValue187);
                        float recoveredValue191 = (float)(recoveredValue110);
                        float recoveredValue192 = (float)(recoveredValue154);
                        int recoveredValue193 = (int)(recoveredValue188);
                        int recoveredValue194 = (int)(recoveredValue188);
                        recoveredValue5 = recoveredValue189;
                        recoveredValue6 = recoveredValue190;
                        recoveredValue7 = recoveredValue191;
                        recoveredValue8 = recoveredValue192;
                        recoveredValue9 = recoveredValue193;
                        recoveredValue10 = recoveredValue194;
                        continue looprecoveredValue11;
                     }
                  }
               }
            }
         }
      }
   }
}
