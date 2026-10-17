package com.spire.presentation.packages;


import com.spire.presentation.packages.spranba;
import com.spire.presentation.packages.sprdfba;
import com.spire.presentation.packages.sprdmba;
import com.spire.presentation.packages.spregba;
import com.spire.presentation.packages.sprfym;
import com.spire.presentation.packages.sprgaba;
import com.spire.presentation.packages.sprhhba;
import com.spire.presentation.packages.sprikba;
import com.spire.presentation.packages.sprioba;
import com.spire.presentation.packages.sprlfja;
import com.spire.presentation.packages.sprlmba;
import com.spire.presentation.packages.sprlwba;
import com.spire.presentation.packages.sprmpba;
import com.spire.presentation.packages.sprnoba;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprpbba;
import com.spire.presentation.packages.sprpeja;
import com.spire.presentation.packages.sprphja;
import com.spire.presentation.packages.sprqrba;
import com.spire.presentation.packages.sprquba;
import com.spire.presentation.packages.sprspba;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprtkba;
import com.spire.presentation.packages.sprtoba;
import com.spire.presentation.packages.spruba;
import com.spire.presentation.packages.sprumba;
import com.spire.presentation.packages.sprvz;
import com.spire.presentation.packages.sprwaba;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxaa;
import com.spire.presentation.packages.sprxaba;
import com.spire.presentation.packages.sprxmba;
import com.spire.presentation.packages.sprykba;
import java.util.Iterator;
public final class sprlrba {
   private static int spr_u201D_ = sprxmba.spr_u201D_;
   private static int spr_u2031_ = 3;

   public static sprsuja[] spr_uFE34__u2103_/* $VF was: spr︴℃ */(sprlmba sprlmba) {
      sprsuja sprsuja = new sprsuja(sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u253D__u2103_/* $VF was: spr┽℃ */(), sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u3181_());
      int a;
      if ((a = sprlmba.spr_u250C__u00B6_/* $VF was: spr┌¶ */() % 90) >= 45) {
         a = 90 - a;
      }

      float ax;
      float f1;
      int axx;
      float f4;
      switch (axx = sprlmba.spr_u250C__u00B6_/* $VF was: spr┌¶ */() / 45) {
         case 0:
         case 3:
         case 4:
         case 7:
         case 8:

            ax = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            f4 = f1 = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
            break;
         case 1:
         case 2:
         case 5:
         case 6:
         default:
            ax = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
            f4 = f1 = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      }

      float f2 = f4 * (float)Math.sin(a * Math.PI / 180.0);
      float f3 = f1 * (float)Math.sin(sprlmba.spr_u2545__u2026_/* $VF was: spr╅… */() * Math.PI / 180.0);
      sprsuja[] asprsuja2 = new sprsuja[4];
      boolean flag = true;
      sprsuja[] asprsuja = asprsuja2;
      sprsuja[] asprsuja3 = new sprsuja[4];
      flag = true;
      sprsuja[] asprsuja1 = asprsuja3;
      spregba.spr_u258E__u322B__u20E1_/* $VF was: spr▎㈫⃡ */(asprsuja);
      spregba.spr_u258E__u322B__u20E1_/* $VF was: spr▎㈫⃡ */(asprsuja1);
      switch (axx) {
         case 0:
         case 8:

            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (ax + f2) / 2.0F);
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f2);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f2);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() + f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_() - f3);
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[2].spr_u3181_());
            asprsuja1[0] = asprsuja[0];
            asprsuja1[1] = asprsuja[1];
            asprsuja1[2] = asprsuja[3];
            asprsuja1[3] = asprsuja[2];
            return asprsuja1;
         case 1:
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (ax + f2) / 2.0F);
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f2);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() - f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_() + f3);
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_());
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja1[0] = asprsuja[0];
            asprsuja1[1] = asprsuja[1];
            asprsuja1[2] = asprsuja[3];
            asprsuja1[3] = asprsuja[2];
            return asprsuja1;
         case 2:
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (ax + f2) / 2.0F);
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f2);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() - f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_() + f3);
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_());
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja1[0] = asprsuja[3];
            asprsuja1[1] = asprsuja[2];
            asprsuja1[2] = asprsuja[0];
            asprsuja1[3] = asprsuja[1];
            return asprsuja1;
         case 3:
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (ax + f2) / 2.0F);
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f2);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() - f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_() + f3);
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[2].spr_u3181_());
            asprsuja1[0] = asprsuja[3];
            asprsuja1[1] = asprsuja[2];
            asprsuja1[2] = asprsuja[0];
            asprsuja1[3] = asprsuja[1];
            return asprsuja1;
         case 4:
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (ax + f2) / 2.0F);
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f2);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() - f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_() + f3);
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[2].spr_u3181_());
            asprsuja1[0] = asprsuja[3];
            asprsuja1[1] = asprsuja[2];
            asprsuja1[2] = asprsuja[0];
            asprsuja1[3] = asprsuja[1];
            return asprsuja1;
         case 5:
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (ax + f2) / 2.0F);
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f2);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() + f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_() - f3);
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_());
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja1[0] = asprsuja[3];
            asprsuja1[1] = asprsuja[2];
            asprsuja1[2] = asprsuja[0];
            asprsuja1[3] = asprsuja[1];
            return asprsuja1;
         case 6:
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (ax + f2) / 2.0F);
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f2);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() + f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_() - f3);
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_());
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja1[0] = asprsuja[0];
            asprsuja1[1] = asprsuja[1];
            asprsuja1[2] = asprsuja[3];
            asprsuja1[3] = asprsuja[2];
            return asprsuja1;
         case 7:
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (ax + f2) / 2.0F);
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f2);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() + f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_() - f3);
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[2].spr_u3181_());
            asprsuja1[0] = asprsuja[0];
            asprsuja1[1] = asprsuja[1];
            asprsuja1[2] = asprsuja[3];
            asprsuja1[3] = asprsuja[2];
         default:
            return asprsuja1;
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u3004__u322B__u20E1_/* $VF was: spr〄㈫⃡ */(sprlmba sprlmba) {
      spr_u2501__u2103_/* $VF was: spr━℃ */(sprlmba);
      sprxaa a = sprlmba.spr_u2243__u2026_/* $VF was: spr≃… */();
      int ax = sprlmba.spr_u2243__u2026_/* $VF was: spr≃… */().spr_u322F__u20E0__u00A7_/* $VF was: spr㈯⃠§ */();
      sprumba axx = sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */();
      if (sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0
         && sprxmba.spr_u251A__u2102_/* $VF was: spr┚ℂ */(sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u222C__u2109_/* $VF was: spr∬℉ */()) != 0) {
         boolean axxx;
         int axxxx;
         sprpeja sprpeja;
         sprqrba sprqrba;
         sprlmba sprlmbax;
         label126: {
            axxx = sprxmba.spr_u2154__u322B__u20E1_/* $VF was: spr⅔㈫⃡ */(sprlmba.spr_u2583_/* $VF was: spr▃ */());
            boolean axxxxx = sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u25A5__u3004_/* $VF was: spr▥〄 */();
            axxxx = sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u251A__u2109_/* $VF was: spr┚℉ */();
            float axxxxxx = sprxmba.spr_u2503__u2103_/* $VF was: spr┃℃ */(
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(),
               (int)sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
               (int)sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
               axxx
            );
            double axxxxxxx = sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u246B__u2026_/* $VF was: spr⑫… */();
            float axxxxxxxx = sprxmba.spr_u2503__u2103_/* $VF was: spr┃℃ */(
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(),
               (int)(sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u3181_() - sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()),
               (int)sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
               axxx
            );
            float axxxxxxxxx = sprxmba.spr_u201C__u2102_/* $VF was: spr“ℂ */(
               sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(),
               (int)(sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u3181_() - sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()),
               (int)sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
               axxx,
               sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */()
            );
            float axxxxxxxxxx = sprxmba.spr_u201C__u2102_/* $VF was: spr“ℂ */(
               sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(),
               (int)sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
               (int)sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
               axxx,
               sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */()
            );
            sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2013__u3020_/* $VF was: spr–〠 */();
            sprpeja = sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_uFE3C_;
            sprwaba.spr_u2042__u2103_/* $VF was: spr⁂℃ */(a, sprlmba, axxx);
            sprqrba = (sprqrba)sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u250C__u2109_/* $VF was: spr┌℉ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
            if (!axxxxx) {
               switch (sprmpba.spr_u2031_[sprlmba.spr_u2583_/* $VF was: spr▃ */().ordinal()]) {
                  case 1:
                  case 2:
                  case 3:
                  case 4:

                     sprioba.spr_u25A6__u2102_/* $VF was: spr▦ℂ */(a, sprlmba, axxxxxxxx, axxxxxxx, axxxx);
                     sprlmbax = sprlmba;
                     break label126;
                  case 5:
                  case 6:
                  case 7:
                  case 8:
                     sprioba.spr_uFE34__u2102_(a, sprlmba, axxxxxxxx, axxxxxxx, axxxx);
                     sprlmbax = sprlmba;
                     break label126;
                  case 9:
                  case 10:
                  case 11:
                  case 12:
                     sprioba.spr_u250B__u2102_/* $VF was: spr┋ℂ */(a, sprlmba, axxxxxxx, axxxx);
                     sprlmbax = sprlmba;
                     break label126;
                  case 13:
                  case 14:
                  case 15:
                  case 16:
                     sprioba.spr_u244A__u2102_/* $VF was: spr⑊ℂ */(a, sprlmba, axxxxxxx, axxxx);
                     sprlmbax = sprlmba;
                     break label126;
                  case 17:
                  case 18:
                  case 19:
                  case 20:
                     sprtoba.spr_u21A1__u2109_/* $VF was: spr↡℉ */(a, sprlmba, axxxxxx, axxxxxxx, axxxx);
                     sprlmbax = sprlmba;
                     break label126;
                  case 21:
                  case 22:
                  case 23:
                  case 24:
                     sprtoba.spr_u2578__u2103_/* $VF was: spr╸℃ */(a, sprlmba, axxxxxxx, axxxx);
                     sprlmbax = sprlmba;
                     break label126;
                  case 25:
                  case 26:
                  case 27:
                  case 28:
                     sprtoba.spr_u2510__u2109_/* $VF was: spr┐℉ */(a, sprlmba, axxxxxxx, axxxx);
                     sprlmbax = sprlmba;
                     break label126;
                  case 29:
                     sprioba.spr_u233B__u2103_/* $VF was: spr⌻℃ */(a, sprlmba, axxxxxxxx, axxxxxxx, axxxx);
                     sprlmbax = sprlmba;
                     break label126;
                  case 30:
                  case 31:
                     sprdfba.spr_u2031__u322B__u20E1_/* $VF was: spr‱㈫⃡ */(a, sprlmba);
                     sprlmbax = sprlmba;
                     break label126;
                  case 32:
                     spranba.spr_u2507__u2103_/* $VF was: spr┇℃ */(a, sprlmba, axxxxxxxx, axxxxxxx, axxxx);
                     sprlmbax = sprlmba;
                     break label126;
                  case 33:
                     spranba.spr_u2595__u2103_/* $VF was: spr▕℃ */(a, sprlmba, axxxxxxxx, axxxxxxx, axxxx, false);
                     sprlmbax = sprlmba;
                     break label126;
                  case 34:
                     spranba.spr_u2595__u2103_/* $VF was: spr▕℃ */(a, sprlmba, axxxxxxxx, axxxxxxx, axxxx, true);
               }
            }

            sprlmbax = sprlmba;
         }

         if (sprlmbax.spr_u2120__u3004_/* $VF was: spr℠〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()
            && sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()) {
            sprlmba.spr_u2243__u2026_/* $VF was: spr≃… */().spr_u251F__u00B6_/* $VF was: spr┟¶ */(4);
         }

         label114: {
            if (sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
               if (axxx) {
                  sprquba.spr_u2476__u2109_/* $VF was: spr⑶℉ */(a, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */());
                  sprlmbax = sprlmba;
                  break label114;
               }

               sprquba.spr_uFE3B__u2109_/* $VF was: spr︻℉ */(a, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */());
            }

            sprlmbax = sprlmba;
         }

         label108: {
            if (sprlmbax.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
               if (axxx) {
                  sprquba.spr_u2546__u2103_/* $VF was: spr╆℃ */(a, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxxx, sprpeja);
                  sprlmbax = sprlmba;
                  break label108;
               }

               sprquba.spr_u253F__u2109_/* $VF was: spr┿℉ */(a, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), axxxx, sprpeja, axxx);
            }

            sprlmbax = sprlmba;
         }

         if (sprlmbax.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            sprquba.spr_u322D__u20DF__u2103_/* $VF was: spr㈭⃟℃ */(a, sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */());
         }

         if (sprlmba.spr_u2120__u3004_/* $VF was: spr℠〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()
            && sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()) {
            sprlmba.spr_u2243__u2026_/* $VF was: spr≃… */().spr_u251F__u00B6_/* $VF was: spr┟¶ */(ax);
         }

         if (sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
            && sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            spr_u00B6__u2102_/* $VF was: spr¶ℂ */(sprlmba, a, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */());
         }

         if (sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
            && sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            spr_u00B6__u2102_/* $VF was: spr¶ℂ */(sprlmba, a, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */());
         }

         if (sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
            && sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            spr_u00B6__u2102_/* $VF was: spr¶ℂ */(sprlmba, a, sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */());
         }

         if (sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u215C__u00AC_/* $VF was: spr⅜¬ */();
         }

         if (sprlmba.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
            sprlwba.spr_u233A__u2103_/* $VF was: spr⌺℃ */(
               a,
               sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */(),
               sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
               sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u3181_(),
               sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
               axxx
            );
         }

         if (sprlmba.spr_u258F__u2026_/* $VF was: spr▏… */()) {
            if (sprlmba.spr_u2120__u3004_/* $VF was: spr℠〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()
               && sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()) {
               sprlmba.spr_u2243__u2026_/* $VF was: spr≃… */().spr_u251F__u00B6_/* $VF was: spr┟¶ */(4);
            }

            if (sprlmba.spr_u2583_/* $VF was: spr▃ */() != sprxaba.spr_u2440_
               && sprlmba.spr_u2583_/* $VF was: spr▃ */() != sprxaba.spr_u2502_
               && !sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */().spr_u2020_) {
               sprgaba.spr_u3004__u2102_/* $VF was: spr〄ℂ */(a, sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */(), axxx, sprqrba);
               sprlmbax = sprlmba;
            } else {
               sprgaba.spr_u25A2__u2102_/* $VF was: spr▢ℂ */(a, sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */(), sprqrba);
               sprlmbax = sprlmba;
            }

            if (sprlmbax.spr_u2120__u3004_/* $VF was: spr℠〄 */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()
               && sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u2506__u25D0_/* $VF was: spr┆◐ */()) {
               sprlmba.spr_u2243__u2026_/* $VF was: spr≃… */().spr_u251F__u00B6_/* $VF was: spr┟¶ */(ax);
            }
         }
      }
   }

   public static void spr_u2501__u2103_/* $VF was: spr━℃ */(sprlmba sprlmba) {
      sprxaa a = sprlmba.spr_u2243__u2026_/* $VF was: spr≃… */();
      sprumba ax = sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */();
      if (sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0
         && sprxmba.spr_u251A__u2102_/* $VF was: spr┚ℂ */(sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u222C__u2109_/* $VF was: spr∬℉ */()) != 0) {
         if (sprlmba.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u257C__u00A7_/* $VF was: spr╼§ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
            sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2019_ = true;
         }

         if (sprlmba.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u25A9__u00B6_/* $VF was: spr▩¶ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
            sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u00B6_ = true;
         }

         sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */()
            .spr_u2530__u2103_/* $VF was: spr┰℃ */(sprxmba.spr_u215F__u322B__u20E1_/* $VF was: spr⅟㈫⃡ */(sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u257C__u00A7_/* $VF was: spr╼§ */()));
         sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */()
            .spr_u253E__u2109_/* $VF was: spr┾℉ */(sprxmba.spr_u215F__u322B__u20E1_/* $VF was: spr⅟㈫⃡ */(sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u25A9__u00B6_/* $VF was: spr▩¶ */()));
         sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */()
            .spr_u00A7__u2109_/* $VF was: spr§℉ */(sprxmba.spr_u2544__u2109_/* $VF was: spr╄℉ */(sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u257C__u00A7_/* $VF was: spr╼§ */()));
         sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */()
            .spr_u25D0__u2103_/* $VF was: spr◐℃ */(sprxmba.spr_u2544__u2109_/* $VF was: spr╄℉ */(sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u25A9__u00B6_/* $VF was: spr▩¶ */()));
         String s = sprxmba.spr_u257B__u2109_/* $VF was: spr╻℉ */(sprlmba);
         if (!"".equals(s)) {
            throw new IllegalArgumentException(s);
         }

         spr_u25A7__u2102_/* $VF was: spr▧ℂ */(sprlmba);
         spr_u00AE__u2102_/* $VF was: spr®ℂ */(sprlmba);
         sprtkba.spr_u2554__u322F__u20E0_/* $VF was: spr╔㈯⃠ */(
            sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(),
            sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(),
            sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */(),
            sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2519__u2109_/* $VF was: spr┙℉ */(0)
         );
         boolean axx = sprxmba.spr_u2154__u322B__u20E1_/* $VF was: spr⅔㈫⃡ */(sprlmba.spr_u2583_/* $VF was: spr▃ */());
         boolean axxx = sprwaba.spr_u2019__u2103_/* $VF was: spr’℃ */(sprlmba);
         sprqrba sprqrba = (sprqrba)sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u250C__u2109_/* $VF was: spr┌℉ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
         if (axx) {
            if (sprlmba.spr_u2545__u2026_/* $VF was: spr╅… */() < 0) {
               sprlmba.spr_u2515__u2026_/* $VF was: spr┕… */(0);
            }

            if (sprlmba.spr_u2545__u2026_/* $VF was: spr╅… */() > 44) {
               sprlmba.spr_u2515__u2026_/* $VF was: spr┕… */(44);
            }

            if (sprlmba.spr_u250C__u00B6_/* $VF was: spr┌¶ */() < 0) {
               sprlmba.spr_u258D__u00B6_/* $VF was: spr▍¶ */(0);
            }

            if (sprlmba.spr_u250C__u00B6_/* $VF was: spr┌¶ */() > 44) {
               sprlmba.spr_u258D__u00B6_/* $VF was: spr▍¶ */(44);
            }
         }

         if (!axxx) {
            sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2511__u00A7_/* $VF was: spr┑§ */("");
            sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u251B__u00A9_/* $VF was: spr┛© */(false);
         }

         int i = sprxmba.spr_u2031_;
         sprpeja sprpeja = new sprpeja(
            spr_u201D_ + sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            spr_u201D_ + sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u3181_(),
            sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() - spr_u201D_ * 2,
            sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - spr_u201D_ * 2
         );
         if (sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            if (sprfym.spr_u2156__u201C_/* $VF was: spr⅖“ */("ZT\u001e_\u001f\u001a\t_\u000bV\u001aY\u001e\u001a\u0019_\u001dU\t_[H\u001eT\u001f_\t\u001b")
               .equals(sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2523__u00AC_/* $VF was: spr┣¬ */())) {
               if (sprlmba.spr_u258F__u2026_/* $VF was: spr▏… */()
                  && sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */().spr_u2159__u2109_/* $VF was: spr⅙℉ */().size() > 0
                  && sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */().spr_u2159__u2109_/* $VF was: spr⅙℉ */().spr_u2534_/* $VF was: spr┴ */(0).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() != null
                  && !"".equals(sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */().spr_u2159__u2109_/* $VF was: spr⅙℉ */().spr_u2534_/* $VF was: spr┴ */(0).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
                  sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */()
                     .spr_u2511__u00A7_/* $VF was: spr┑§ */(
                        sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */().spr_u2159__u2109_/* $VF was: spr⅙℉ */().spr_u2534_/* $VF was: spr┴ */(0).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()
                     );
               } else if (sprlmba.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() == 1
                  && sprlmba.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2534_/* $VF was: spr┴ */(0).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() != null
                  && !"".equals(sprlmba.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2534_/* $VF was: spr┴ */(0).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())) {
                  sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */()
                     .spr_u2511__u00A7_/* $VF was: spr┑§ */(sprlmba.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2534_/* $VF was: spr┴ */(0).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
               } else {
                  sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2511__u00A7_/* $VF was: spr┑§ */("");
               }
            }

            sprphja sprphja = new sprphja(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 0.8F, sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 0.8F);
            sprlfja axxxx = sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u251A__u2103_/* $VF was: spr┚℃ */(sprphja);
            sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */()
               .spr_u2503__u2109_/* $VF was: spr┃℉ */()
               .spr_u00AE_
               .spr_u253E__u2122_/* $VF was: spr┾™ */((sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() - axxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) / 2);
            sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u2122__u00A7_/* $VF was: spr™§ */(spr_u201D_);
            sprlmba.spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u25D1__u232E__uFEFF__u2014_/* $VF was: spr◑⌮﻿— */(axxxx);
            sprpeja.spr_u2122__u00A7_/* $VF was: spr™§ */(sprpeja.spr_u3181_() + axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + i);
            sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (axxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + i));
         }

         sprlmba sprlmbax;
         label643: {
            boolean flag5 = sprgaba.spr_u222E__u2103_/* $VF was: spr∮℃ */(sprlmba);
            sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */().spr_u2020_ = flag5;
            sprxmba.spr_u21A1__u2102_/* $VF was: spr↡ℂ */(sprlmba);
            if (sprlmba.spr_u258F__u2026_/* $VF was: spr▏… */()) {
               if (sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2440_ || sprlmba.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2502_ || flag5) {
                  sprqrba sprqrbax = (sprqrba)sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u250C__u2109_/* $VF was: spr┌℉ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
                  sprpeja[] asprpeja6 = new sprpeja[1];
                  boolean flag8 = true;
                  asprpeja6[0] = sprpeja;
                  sprpeja[] asprpeja = asprpeja6;
                  sprgaba.spr_u3028__u2102_(a, sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */(), sprqrbax, asprpeja);
                  sprpeja = asprpeja[0];
                  sprlmbax = sprlmba;
                  break label643;
               }

               sprxmba.spr_u215D__u2102_/* $VF was: spr⅝ℂ */(sprlmba);
               sprpeja[] asprpeja11 = new sprpeja[1];
               boolean flag12 = true;
               asprpeja11[0] = sprpeja;
               sprpeja[] asprpeja2 = asprpeja11;
               sprgaba.spr_u2326__u2103_/* $VF was: spr⌦℃ */(a, sprlmba.spr_u203C__u3004_/* $VF was: spr‼〄 */(), asprpeja2);
               sprpeja = asprpeja2[0];
            }

            sprlmbax = sprlmba;
         }

         sprwaba.spr_u2504__u2102_/* $VF was: spr┄ℂ */(sprlmbax, sprpeja, axx);
         sprpeja sprpejax = new sprpeja(
            sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         );
         if (sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
            && sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            sprpeja[] asprpeja7 = new sprpeja[1];
            boolean flag9 = true;
            asprpeja7[0] = sprpeja;
            sprpeja[] asprpeja3 = asprpeja7;
            spr_u2502__u2102_/* $VF was: spr│ℂ */(a, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), sprpejax, asprpeja3, axx);
            sprpeja = asprpeja7[0];
         }

         if (sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
            && sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            sprpeja[] asprpeja8 = new sprpeja[1];
            boolean flag10 = true;
            asprpeja8[0] = sprpeja;
            sprpeja[] asprpeja4 = asprpeja8;
            spr_u2502__u2102_/* $VF was: spr│ℂ */(a, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), sprpejax, asprpeja4, axx);
            sprpeja = asprpeja8[0];
         }

         sprpeja[] asprpeja9 = new sprpeja[1];
         boolean flag11 = true;
         asprpeja9[0] = sprpeja;
         sprpeja[] asprpeja5 = asprpeja9;
         sprdfba.spr_u257C__u322F__u20E0_/* $VF was: spr╼㈯⃠ */(sprlmba, asprpeja5, sprqrba);
         sprpeja = asprpeja9[0];
         sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u00AE_ = new sprpeja(
            sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         );
         if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */()) {
            if (sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() + sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() > 4000) {
               sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2504__u00A7_/* $VF was: spr┄§ */(4000 - sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
            }

            if (sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u3181_() > 4000) {
               sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2519__u00A7_/* $VF was: spr┙§ */(4000 - sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u3181_());
            }

            sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */(sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u25A0__u2109_/* $VF was: spr■℉ */());
            sprpeja.spr_u2122__u00A7_/* $VF was: spr™§ */(sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2595__u3004_/* $VF was: spr▕〄 */());
            sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u2109__u2109_/* $VF was: spr℉℉ */());
            sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u253D__u3004_/* $VF was: spr┽〄 */());
            if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(sprpeja) && sprlmba.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
               sprlfja sprlfja = sprlwba.spr_u2153__u322B__u20E1_/* $VF was: spr⅓㈫⃡ */(a, sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */());
               if (sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
                  int j = sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                  sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                  sprpeja.spr_u2122__u00A7_/* $VF was: spr™§ */(sprpeja.spr_u3181_() + j);
                  sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - j);
                  sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - j);
               }
            }

            if (sprlmba.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
               float f1 = (float)(sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) / sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               int j3 = (int)((sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) * f1);
               sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - j3);
            }

            if (sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */() > sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
               sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
            }

            if (sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() > sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
               sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - sprpeja.spr_u3181_());
            }
         }

         sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u00AE_ = new sprpeja(
            sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         );
         double d1 = 0.0;
         double d0 = 0.0;
         double[] adouble2 = new double[1];
         boolean flag13 = true;
         adouble2[0] = d1;
         double[] adouble = adouble2;
         adouble2 = new double[1];
         flag13 = true;
         adouble2[0] = d0;
         double[] axxxx = adouble2;
         sprxmba.spr_u257B__u2102_/* $VF was: spr╻ℂ */(ax.spr_u222C__u2109_/* $VF was: spr∬℉ */(), adouble, axxxx, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */());
         double d2 = adouble[0];
         d0 = adouble2[0];
         boolean axxxxx = sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2592__u2026_/* $VF was: spr▒… */();
         boolean axxxxxx = sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2326__u2026_/* $VF was: spr⌦… */();
         boolean axxxxxxx = sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u244A__u2026_/* $VF was: spr⑊… */();
         boolean k = sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2510__u2026_/* $VF was: spr┐… */();
         sprxmba.spr_u2242__u2103_/* $VF was: spr≂℃ */(
            a,
            sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(),
            d0,
            d2,
            sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00AC_,
            sprlmba.spr_u2583_/* $VF was: spr▃ */(),
            sprpeja,
            axx,
            ax.spr_u2519__u2109_/* $VF was: spr┙℉ */(0)
         );
         sprxmba.spr_u2157__u2103_/* $VF was: spr⅗℃ */(
            a, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u00AC_, sprpeja, sprlmba.spr_u2583_/* $VF was: spr▃ */(), ax, axx
         );
         if (axxx) {
            spr_u2020__u2103_/* $VF was: spr†℃ */(sprlmba);
         }

         if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(sprpeja)) {
            sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + spr_u2031_);
            sprpeja.spr_u2122__u00A7_/* $VF was: spr™§ */(sprpeja.spr_u3181_() + spr_u2031_);
            sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - 2 * spr_u2031_);
            sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - 2 * spr_u2031_);
            sprwaba.spr_u2504__u2102_/* $VF was: spr┄ℂ */(sprlmba, sprpeja, axx);
         }

         sprquba.spr_u2525__u2103_/* $VF was: spr┥℃ */(sprlmba);
         if (axxx
            && sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
            && sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            sprpeja[] asprpeja10 = new sprpeja[1];
            flag11 = true;
            asprpeja10[0] = sprpeja;
            sprpeja[] axxxxxxxx = asprpeja10;
            spr_u25A9__u2102_/* $VF was: spr▩ℂ */(a, sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */(), axxxxxxxx);
            sprpeja = asprpeja10[0];
         }

         boolean flag6 = false;
         int axxxxxxxx = sprlmba.spr_u250C__u00B6_/* $VF was: spr┌¶ */() / 45;
         if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(sprpeja) && sprlmba.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
            sprxmba.spr_u2120__u2103_/* $VF was: spr℠℃ */(sprlmba);
            sprlfja axxxxxxxxx = sprlwba.spr_u2153__u322B__u20E1_/* $VF was: spr⅓㈫⃡ */(a, sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */());
            sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2527__u3004_/* $VF was: spr┧〄 */(axxxxxxxxx);
            int axxxxxxxxxx = sprlwba.spr_u2154__u2102_/* $VF was: spr⅔ℂ */(a, sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */(), sprpeja);
            sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2542__u3004_/* $VF was: spr╂〄 */(axxxxxxxxxx);
            int axxxxxxxxxxx = axxxxxxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + axxxxxxxxxx;
            sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2519__u00A7_/* $VF was: spr┙§ */(axxxxxxxxxxx);
            sprsuja[] axxxxxxxxxxxx = spr_uFE34__u2103_/* $VF was: spr︴℃ */(sprlmba);
            if (sprlmba.spr_u2545__u2026_/* $VF was: spr╅… */() > 0 && !axx) {
               switch (axxxxxxxx) {
                  case 0:
                  case 3:
                  case 4:
                  case 7:
                  case 8:

                     if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                        sprlmbax = sprlmba;
                        sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + axxxxxxxxxxx + spr_u2031_);
                        sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                        sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + axxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     } else {
                        sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (axxxxxxxxxxx + spr_u2031_));
                        sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                        sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - axxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                        sprlmbax = sprlmba;
                     }

                     sprlmbax.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21C6__u2026_/* $VF was: spr⇆… */(sprhhba.spr_u2020_);
                     sprlmbax = sprlmba;
                     sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u250D__u2026_/* $VF was: spr┍… */(sprikba.spr_u201D_);
                     sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_uFE34__u2026_/* $VF was: spr︴… */(sprikba.spr_u201D_);
                     break;
                  case 1:
                  case 2:
                  case 5:
                  case 6:
                     if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                        sprlmbax = sprlmba;
                        sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */()
                           .spr_u2031_
                           .spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                        sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2122__u00A7_/* $VF was: spr™§ */(sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */());
                        sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */()
                           .spr_u2031_
                           .spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - axxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                        sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + axxxxxxxxxxx);
                        break;
                     } else {
                        sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - axxxxxxxxxxx);
                        sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */()
                           .spr_u2031_
                           .spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                        sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2122__u00A7_/* $VF was: spr™§ */(sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */());
                        sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */()
                           .spr_u2031_
                           .spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - axxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     }
                  default:
                     sprlmbax = sprlmba;
               }
            } else if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
               sprlmbax = sprlmba;
               sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */()
                  .spr_u2031_
                  .spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
               sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2122__u00A7_/* $VF was: spr™§ */(sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */());
               sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - axxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
               sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + axxxxxxxxxxx);
            } else {
               sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - axxxxxxxxxxx);
               sprlmbax = sprlmba;
               sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */()
                  .spr_u2031_
                  .spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
               sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2122__u00A7_/* $VF was: spr™§ */(sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */());
               sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - axxxxxxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
            }

            if (sprlmbax.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() || !sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
               sprwaba.spr_u2504__u2102_/* $VF was: spr┄ℂ */(sprlmba, sprpeja, axx);
            }
         }

         int k3 = sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u251A__u2109_/* $VF was: spr┚℉ */();
         sprlfja sprlfja = sprquba.spr_u253B__u2109_/* $VF was: spr┻℉ */(a, sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */(), sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u00AC_, sprpeja);
         int l3 = sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u257B__u00A7_/* $VF was: spr╻§ */()
            * sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            / 4000;
         if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(sprpeja)
            && sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u2512__u2026_/* $VF was: spr┒… */() != sprhhba.spr_u2020_
            && sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            sprlfja sprlfjax = new sprlfja(0, 0);
            if (sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
               sprlfjax = sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u252F__u2013_/* $VF was: spr┯– */();
            }

            label589: {
               if (!axx) {
                  sprsuja[] asprsuja1 = spr_u232C__u2102_/* $VF was: spr⌬ℂ */(sprlmba);
                  int k1 = 0;
                  if (asprsuja1[0].spr_u3181_() < asprsuja1[1].spr_u3181_()) {
                     k1 = 1;
                  }

                  float axxxxxxxxx = Math.abs((asprsuja1[1].spr_u3181_() - asprsuja1[0].spr_u3181_()) / k3);
                  float f7 = axxxxxxxxx;
                  int axxxxxxxxxx = sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + l3;
                  if (sprlmba.spr_u2545__u2026_/* $VF was: spr╅… */() > 0) {
                     if (asprsuja1[0].spr_u3181_() == asprsuja1[1].spr_u3181_()) {
                        if (sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (int)asprsuja1[0].spr_u3181_() < axxxxxxxxxx) {
                           if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                              sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(
                                 sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                                    + (axxxxxxxxxx - (sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (int)asprsuja1[0].spr_u3181_()))
                              );
                           } else {
                              sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(
                                 sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                                    - (axxxxxxxxxx - (sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (int)asprsuja1[0].spr_u3181_()))
                              );
                           }
                        }
                     } else {
                        sprlfja sprlfjaxx = sprlfja;
                        if (sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2512__u2026_/* $VF was: spr┒… */() != sprhhba.spr_u2020_) {
                           sprlfjaxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprlfjaxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + l3);
                        }

                        label577: {
                           int i2 = sprlfjax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + spr_u00A9__u2103_/* $VF was: spr©℃ */(sprlmba, sprlfjaxx);
                           switch (axxxxxxxx) {
                              case 0:
                              case 4:
                              case 8:

                                 if (sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */()
                                       - (int)Math.abs(asprsuja1[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + asprsuja1[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / 2
                                    < i2) {
                                    int l6 = i2
                                       - (
                                          sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */()
                                             - (int)Math.abs(asprsuja1[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + asprsuja1[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / 2
                                       );
                                    if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                                       sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + l6);
                                    } else {
                                       sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - l6);
                                    }
                                 }
                              case 1:
                              case 2:
                              case 5:
                              case 6:
                              default:
                                 break;
                              case 3:
                              case 7:
                                 if ((int)Math.abs(asprsuja1[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + asprsuja1[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / 2
                                       - sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                                    < i2) {
                                    int j2 = i2
                                       - (
                                          (int)Math.abs(asprsuja1[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + asprsuja1[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / 2
                                             - sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                                       );
                                    if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                                       f7 = axxxxxxxxx;
                                       sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - j2);
                                       sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + j2);
                                       break label577;
                                    }

                                    sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + j2);
                                    sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - j2);
                                 }
                           }

                           f7 = axxxxxxxxx;
                        }

                        float f4 = f7 * (float)Math.sin(sprlmba.spr_u2545__u2026_/* $VF was: spr╅… */() * Math.PI / 180.0);
                        if ((int)(sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - asprsuja1[k1].spr_u3181_() + f4) < sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
                           if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                              sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(
                                 sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                                    + (sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (int)(sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - asprsuja1[k1].spr_u3181_() + f4))
                              );
                           } else {
                              sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(
                                 sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                                    - (sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (int)(sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - asprsuja1[k1].spr_u3181_() + f4))
                              );
                           }
                        }
                     }
                  }
               } else {
                  sprsuja sprsuja = spr_uFE3B__u2103_/* $VF was: spr︻℃ */(sprlmba);
                  int i4 = sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + l3;
                  if ((int)(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) < i4) {
                     if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                        sprlmbax = sprlmba;
                        sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - i4);
                        sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + i4);
                        break label589;
                     }

                     sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + i4);
                     sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - i4);
                  }
               }

               sprlmbax = sprlmba;
            }

            if (sprlmbax.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() || !sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
               sprwaba.spr_u2504__u2102_/* $VF was: spr┄ℂ */(sprlmba, sprpeja, false);
            }
         }

         sprlfja sprlfjax = sprquba.spr_u25A9__u2103_/* $VF was: spr▩℃ */(a, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), ax.spr_u2519__u2109_/* $VF was: spr┙℉ */(0), axx);
         if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(sprpeja)
            && sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2512__u2026_/* $VF was: spr┒… */() != sprhhba.spr_u2020_
            && sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            label540: {
               if (!axx) {
                  sprsuja sprsujax;
                  label537: {
                     if ((sprsujax = spr_uFE3B__u2103_/* $VF was: spr︻℃ */(sprlmba)).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                        < sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u253D__u2103_/* $VF was: spr┽℃ */()) {
                        int j4 = (int)(sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
                        if (!flag6) {
                           j4 -= sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */()
                              .spr_u21AE__u3004_/* $VF was: spr↮〄 */()
                              .spr_u2503__u2109_/* $VF was: spr┃℉ */()
                              .spr_u00AE_
                              .spr_u252F__u2013_/* $VF was: spr┯– */()
                              .spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                        }

                        int l4 = sprlfjax.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                        if (sprlmba.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()) {
                           l4 -= sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u215F__u2109_/* $VF was: spr⅟℉ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                        }

                        if (j4 < l4) {
                           if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                              sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - l4);
                              sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + l4);
                           } else {
                              sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + l4);
                              sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - l4);
                           }
                        }
                     } else if ((int)(sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */() - sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) < sprlfjax.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
                        if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                           sprlmbax = sprlmba;
                           sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + sprlfjax.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                           break label537;
                        }

                        sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - sprlfjax.spr_u222B__u00AC_/* $VF was: spr∫¬ */());
                     }

                     sprlmbax = sprlmba;
                  }

                  if (sprlmbax.spr_u2545__u2026_/* $VF was: spr╅… */() >= 0) {
                     switch (axxxxxxxx) {
                        case 1:
                        case 2:
                        case 5:
                        case 6:

                           if (sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - sprsujax.spr_u3181_() < sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2) {
                              if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                                 sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2);
                              } else {
                                 sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2);
                              }
                           }
                        case 3:
                        case 4:
                     }
                  } else {
                     label508: {
                        if (sprsujax.spr_u3181_() - sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - sprpeja.spr_u3181_()
                           < sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2) {
                           if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                              sprlmbax = sprlmba;
                              sprpeja.spr_u2122__u00A7_/* $VF was: spr™§ */(sprpeja.spr_u3181_() - sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2);
                              break label508;
                           }

                           sprpeja.spr_u2122__u00A7_/* $VF was: spr™§ */(sprpeja.spr_u3181_() + sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2);
                        }

                        sprlmbax = sprlmba;
                     }

                     if (!sprlmbax.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                        sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2);
                     } else {
                        sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2);
                     }
                  }
               } else {
                  sprsuja[] asprsuja2 = spr_uFE34__u2103_/* $VF was: spr︴℃ */(sprlmba);
                  int k4 = sprlfjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                  if (sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - (int)asprsuja2[0].spr_u3181_() < k4) {
                     if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                        sprlmbax = sprlmba;
                        sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(
                           sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + (k4 - (sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - (int)asprsuja2[0].spr_u3181_()))
                        );
                        break label540;
                     }

                     sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(
                        sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (k4 - (sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - (int)asprsuja2[0].spr_u3181_()))
                     );
                  }
               }

               sprlmbax = sprlmba;
            }

            if (sprlmbax.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() || !sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
               sprwaba.spr_u2504__u2102_/* $VF was: spr┄ℂ */(sprlmba, sprpeja, axx);
            }
         }

         sprlfja sprlfjaxx = sprquba.spr_u2529__u2109_/* $VF was: spr┩℉ */(a, sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), sprpeja, k3, axx, ax.spr_u2519__u2109_/* $VF was: spr┙℉ */(0));
         float f2 = sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250B__u00AC_/* $VF was: spr┋¬ */().spr_u252F__u2013_/* $VF was: spr┯– */();
         int i5 = (int)(
            sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2588__u3004_/* $VF was: spr█〄 */().spr_u250E__u2103_/* $VF was: spr┎℃ */()
                  + sprquba.spr_u2506__u2103_/* $VF was: spr┆℃ */(f2)
                  + sprquba.spr_u00AE__u2109_/* $VF was: spr®℉ */(f2)
               + 0.5
         );
         if (sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2020__u2109_/* $VF was: spr†℉ */() != null) {
            i5 += i5 * sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2020__u2109_/* $VF was: spr†℉ */().length;
         }

         if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(sprpeja)
            && sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2512__u2026_/* $VF was: spr┒… */() != sprhhba.spr_u2020_
            && sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            sprlfja sprlfjaxxx = new sprlfja(0, 0);
            if (sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
               sprlfjaxxx = sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u252F__u2013_/* $VF was: spr┯– */();
            }

            label482: {
               if (!axx) {
                  sprsuja[] asprsuja4 = spr_uFE34__u2103_/* $VF was: spr︴℃ */(sprlmba);
                  int j6 = 0;
                  if (asprsuja4[0].spr_u3181_() < asprsuja4[1].spr_u3181_()) {
                     j6 = 1;
                  }

                  float f5 = Math.abs((asprsuja4[1].spr_u3181_() - asprsuja4[0].spr_u3181_()) / k3);
                  float f8 = f5;
                  int axxxxxxxxx = sprlfjaxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + i5;
                  if (sprlmba.spr_u2545__u2026_/* $VF was: spr╅… */() >= 0) {
                     if (asprsuja4[0].spr_u3181_() == asprsuja4[1].spr_u3181_()) {
                        if (sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - sprlfjaxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (int)asprsuja4[0].spr_u3181_() < axxxxxxxxx) {
                           if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                              sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(
                                 sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                                    + (axxxxxxxxx - (sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - sprlfjaxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (int)asprsuja4[0].spr_u3181_()))
                              );
                           } else {
                              sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(
                                 sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                                    - (axxxxxxxxx - (sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - sprlfjaxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (int)asprsuja4[0].spr_u3181_()))
                              );
                           }
                        }
                     } else {
                        sprlfja sprlfjaxxxx = sprlfjaxx;
                        if (sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2512__u2026_/* $VF was: spr┒… */() != sprhhba.spr_u2020_) {
                           sprlfjaxxxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprlfjaxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + i5);
                        }

                        label470: {
                           int l2 = sprlfjaxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + spr_u00A9__u2103_/* $VF was: spr©℃ */(sprlmba, sprlfjaxxxx);
                           switch (axxxxxxxx) {
                              case 1:
                              case 5:

                                 if ((int)Math.abs(asprsuja4[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + asprsuja4[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / 2
                                       - sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                                    < l2) {
                                    int i7 = l2
                                       - (
                                          (int)Math.abs(asprsuja4[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + asprsuja4[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / 2
                                             - sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                                       );
                                    if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                                       f8 = f5;
                                       sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - i7);
                                       sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + i7);
                                       break label470;
                                    }

                                    sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + i7);
                                    sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - i7);
                                 }
                                 break;
                              case 2:
                              case 6:
                                 if (sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */()
                                       - (int)Math.abs(asprsuja4[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + asprsuja4[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / 2
                                    < l2) {
                                    int i3 = l2
                                       - (
                                          sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */()
                                             - (int)Math.abs(asprsuja4[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + asprsuja4[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / 2
                                       );
                                    if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                                       sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + i3);
                                    } else {
                                       sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - i3);
                                    }
                                 }
                              case 3:
                              case 4:
                           }

                           f8 = f5;
                        }

                        float f6 = f8 * (float)Math.sin(sprlmba.spr_u2545__u2026_/* $VF was: spr╅… */() * Math.PI / 180.0);
                        if ((int)(sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - asprsuja4[j6].spr_u3181_() + f6) < sprlfjaxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
                           if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                              sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(
                                 sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                                    + (sprlfjaxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (int)(sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - asprsuja4[j6].spr_u3181_() + f6))
                              );
                           } else {
                              sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(
                                 sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                                    - (sprlfjaxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (int)(sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() - asprsuja4[j6].spr_u3181_() + f6))
                              );
                           }
                        }
                     }
                  }
               } else {
                  sprsuja sprsuja = spr_uFE3B__u2103_/* $VF was: spr︻℃ */(sprlmba);
                  int k6 = sprlfjaxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + i5;
                  if ((int)(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) < k6) {
                     if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                        sprlmbax = sprlmba;
                        sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - k6);
                        sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + k6);
                        break label482;
                     }

                     sprpeja.spr_u253E__u2122_/* $VF was: spr┾™ */(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + k6);
                     sprpeja.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - k6);
                  }
               }

               sprlmbax = sprlmba;
            }

            if (sprlmbax.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() || !sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
               sprwaba.spr_u2504__u2102_/* $VF was: spr┄ℂ */(sprlmba, sprpeja, axx);
            }
         }

         int j5;
         if (!sprtkba.spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(sprpeja)
            && sprlmba.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */()
            && (j5 = sprlwba.spr_u2154__u2102_/* $VF was: spr⅔ℂ */(a, sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */(), sprpeja))
               > sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u258E__u2109_/* $VF was: spr▎℉ */()) {
            sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2542__u3004_/* $VF was: spr╂〄 */(j5);
            int k5 = j5 - sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u258E__u2109_/* $VF was: spr▎℉ */();
            sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + k5);
            sprsuja[] asprsuja6 = spr_uFE34__u2103_/* $VF was: spr︴℃ */(sprlmba);
            if (sprlmba.spr_u2545__u2026_/* $VF was: spr╅… */() > 0 && !axx) {
               switch (axxxxxxxx) {
                  case 0:
                  case 3:
                  case 4:
                  case 7:
                  case 8:

                     if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                        sprlmbax = sprlmba;
                        sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + k5 + spr_u2031_);
                     } else {
                        sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - (k5 + spr_u2031_));
                        sprlmbax = sprlmba;
                     }

                     sprlmbax.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21C6__u2026_/* $VF was: spr⇆… */(sprhhba.spr_u2020_);
                     sprlmbax = sprlmba;
                     sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u250D__u2026_/* $VF was: spr┍… */(sprikba.spr_u201D_);
                     sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_uFE34__u2026_/* $VF was: spr︴… */(sprikba.spr_u201D_);
                     break;
                  case 1:
                  case 2:
                  case 5:
                  case 6:
                     if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
                        sprlmbax = sprlmba;
                        sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2122__u00A7_/* $VF was: spr™§ */(sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u3181_() + k5);
                        sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + k5);
                        break;
                     } else {
                        sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - k5);
                        sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2122__u00A7_/* $VF was: spr™§ */(sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u3181_() - k5);
                     }
                  default:
                     sprlmbax = sprlmba;
               }
            } else if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
               sprlmbax = sprlmba;
               sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2122__u00A7_/* $VF was: spr™§ */(sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u3181_() + k5);
               sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + k5);
            } else {
               sprpeja.spr_u2519__u00A7_/* $VF was: spr┙§ */(sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - k5);
               sprlmbax = sprlmba;
               sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2122__u00A7_/* $VF was: spr™§ */(sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u3181_() - k5);
            }

            if (sprlmbax.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() || !sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
               sprwaba.spr_u2504__u2102_/* $VF was: spr┄ℂ */(sprlmba, sprpeja, axx);
            }
         }

         if (sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            float f3 = sprxmba.spr_uFEFF__u2014__u2109_/* $VF was: spr﻿—℉ */(
               a, sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), axx, sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2519__u2109_/* $VF was: spr┙℉ */(0), sprpeja
            );
            int l5 = 0;
            boolean flag7;
            if (axx) {
               l5 = sprtkba.spr_uFE34__u322B__u20E1_/* $VF was: spr︴㈫⃡ */(sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */());
               flag7 = axxxxx;
            } else {
               l5 = sprtkba.spr_uFE34__u322B__u20E1_/* $VF was: spr︴㈫⃡ */(sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
               flag7 = axxxxx;
            }

            if (flag7 && sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00AC_.size() > 3 && f3 > l5 && l5 != 0) {
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00AC_.clear();
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2022__u2026_/* $VF was: spr•… */(axxxxx);
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u201D__u2018_/* $VF was: spr”‘ */(axxxxxx);
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u322D__u20DF__u2026_/* $VF was: spr㈭⃟… */(axxxxxxx);
               sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2529__u2026_/* $VF was: spr┩… */((boolean)k);
               sprxmba.spr_u2242__u2103_/* $VF was: spr≂℃ */(
                  a,
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(),
                  d0,
                  d2,
                  sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u00AC_,
                  sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2519__u2109_/* $VF was: spr┙℉ */(0).spr_u258D__u2103_/* $VF was: spr▍℃ */(),
                  sprpeja,
                  axx,
                  sprlmba.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u2519__u2109_/* $VF was: spr┙℉ */(0)
               );
            }
         }

         if (!sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u257A__u2026_/* $VF was: spr╺… */() && sprlmba.spr_u2154__u00B6_/* $VF was: spr⅔¶ */()) {
            sprpeja sprpejaxx = new sprpeja(
               sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            );
            sprpeja = new sprpeja(
               sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u00AE_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
               sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u00AE_.spr_u3181_(),
               sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u00AE_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
               sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u00AE_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            );
            sprlmba.spr_u25CD__u3004_/* $VF was: spr◍〄 */().spr_u00AE_ = new sprpeja(
               sprpejaxx.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpejaxx.spr_u3181_(), sprpejaxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpejaxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            );
         }

         if (sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
            && sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            spr_u2583__u2102_/* $VF was: spr▃ℂ */(sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */(), sprpeja, axx, sprlfjax, sprlfjaxx, i5);
         }

         if (sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
            && sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
            spr_u2583__u2102_/* $VF was: spr▃ℂ */(sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */(), sprpeja, axx, sprlfjax, sprlfjaxx, i5);
         }

         label401: {
            if (sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()
               && sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
               sprlfja sprlfjaxxx = sprlfja;
               if (sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u2512__u2026_/* $VF was: spr┒… */() != sprhhba.spr_u2020_) {
                  sprlfjaxxx.spr_u2504__u00A7_/* $VF was: spr┄§ */(sprlfjaxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + l3);
               }

               sprsuja[] asprsuja5;
               if ((asprsuja5 = spr_u232C__u2102_/* $VF was: spr⌬ℂ */(sprlmba))[0].spr_u3181_() == asprsuja5[1].spr_u3181_()) {
                  if (sprlmba.spr_u2545__u2026_/* $VF was: spr╅… */() >= 0) {
                     sprpeja sprpejaxx = sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_;
                     float f9 = (asprsuja5[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + asprsuja5[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / 2.0F;
                     sprlmbax = sprlmba;
                     sprpejaxx.spr_u253E__u2122_/* $VF was: spr┾™ */(
                        (int)(
                           f9
                              - sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */().spr_u21AE__u3004_/* $VF was: spr↮〄 */().spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                 / 2
                        )
                     );
                     break label401;
                  }
               } else {
                  if (asprsuja5[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() >= asprsuja5[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) {
                     asprsuja5[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                  } else {
                     asprsuja5[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                  }

                  if (asprsuja5[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() >= asprsuja5[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) {
                     asprsuja5[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                  } else {
                     asprsuja5[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                  }

                  switch (axxxxxxxx) {
                     case 0:
                     case 4:
                     case 8:
                        sprlmbax = sprlmba;


                        sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */()
                           .spr_u21AE__u3004_/* $VF was: spr↮〄 */()
                           .spr_u2503__u2109_/* $VF was: spr┃℉ */()
                           .spr_u00AE_
                           .spr_u253E__u2122_/* $VF was: spr┾™ */(
                              (int)(
                                 Math.abs(asprsuja5[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + asprsuja5[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / 2.0F
                                    + spr_u00A9__u2103_/* $VF was: spr©℃ */(sprlmba, sprlfjaxxx)
                              )
                           );
                        break;
                     case 3:
                     case 7:
                        sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */()
                           .spr_u21AE__u3004_/* $VF was: spr↮〄 */()
                           .spr_u2503__u2109_/* $VF was: spr┃℉ */()
                           .spr_u00AE_
                           .spr_u253E__u2122_/* $VF was: spr┾™ */(
                              (int)(
                                 Math.abs(asprsuja5[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + asprsuja5[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) / 2.0F
                                    - sprlmba.spr_uFE34__u3004_/* $VF was: spr︴〄 */()
                                       .spr_u21AE__u3004_/* $VF was: spr↮〄 */()
                                       .spr_u2503__u2109_/* $VF was: spr┃℉ */()
                                       .spr_u00AE_
                                       .spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                    - spr_u00A9__u2103_/* $VF was: spr©℃ */(sprlmba, sprlfjaxxx)
                              )
                           );
                     case 1:
                     case 2:
                     case 5:
                     case 6:
                     default:
                        sprlmbax = sprlmba;
                  }

                  sprlmbax.spr_uFE34__u3004_/* $VF was: spr︴〄 */()
                     .spr_u21AE__u3004_/* $VF was: spr↮〄 */()
                     .spr_u2503__u2109_/* $VF was: spr┃℉ */()
                     .spr_u00AE_
                     .spr_u2122__u00A7_/* $VF was: spr™§ */((int)(Math.abs(asprsuja5[0].spr_u3181_() + asprsuja5[1].spr_u3181_()) / 2.0F));
               }
            }

            sprlmbax = sprlmba;
         }

         if (sprlmbax.spr_u322F__u20E0__u2026_/* $VF was: spr㈯⃠… */() && !axx) {
            sprsuja[] asprsuja3 = spr_uFE34__u2103_/* $VF was: spr︴℃ */(sprlmba);
            if (sprlmba.spr_u2545__u2026_/* $VF was: spr╅… */() > 0) {
               switch (axxxxxxxx) {
                  case 0:
                  case 3:
                  case 4:
                  case 7:
                  case 8:

                     int i6 = asprsuja3[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < asprsuja3[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() ? 0 : 1;
                     sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u253E__u2122_/* $VF was: spr┾™ */((int)asprsuja3[i6].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
                     sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */().spr_u2031_.spr_u2122__u00A7_/* $VF was: spr™§ */((int)asprsuja3[i6].spr_u3181_());
                     sprlmba.spr_u2587__u2109_/* $VF was: spr▇℉ */()
                        .spr_u2031_
                        .spr_u2504__u00A7_/* $VF was: spr┄§ */((int)Math.abs(asprsuja3[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - asprsuja3[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()));
                  case 1:
                  case 2:
                  case 5:
                  case 6:
               }
            }
         }
      }
   }

   public static sprsuja[] spr_u232C__u2102_/* $VF was: spr⌬ℂ */(sprlmba sprlmba) {
      sprsuja sprsuja = new sprsuja(sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u253D__u2103_/* $VF was: spr┽℃ */(), sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u3181_());
      int a;
      if ((a = sprlmba.spr_u250C__u00B6_/* $VF was: spr┌¶ */() % 90) >= 45) {
         a = 90 - a;
      }

      float ax;
      float f1;
      int axx;
      float f4;
      switch (axx = sprlmba.spr_u250C__u00B6_/* $VF was: spr┌¶ */() / 45) {
         case 0:
         case 3:
         case 4:
         case 7:
         case 8:

            ax = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            f4 = f1 = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
            break;
         case 1:
         case 2:
         case 5:
         case 6:
         default:
            ax = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
            f4 = f1 = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      }

      float f2 = f4 * (float)Math.sin(a * Math.PI / 180.0);
      float f3 = f1 * (float)Math.sin(sprlmba.spr_u2545__u2026_/* $VF was: spr╅… */() * Math.PI / 180.0);
      sprsuja[] asprsuja2 = new sprsuja[4];
      boolean flag = true;
      sprsuja[] asprsuja = asprsuja2;
      sprsuja[] asprsuja3 = new sprsuja[2];
      flag = true;
      sprsuja[] asprsuja1 = asprsuja3;
      spregba.spr_u258E__u322B__u20E1_/* $VF was: spr▎㈫⃡ */(asprsuja);
      spregba.spr_u258E__u322B__u20E1_/* $VF was: spr▎㈫⃡ */(asprsuja1);
      switch (axx) {
         case 0:
         case 8:

            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (ax + f2) / 2.0F);
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f2);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f2);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() + f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_() - f3);
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[2].spr_u3181_());
            asprsuja1[0] = asprsuja[1];
            asprsuja1[1] = asprsuja[2];
            return asprsuja1;
         case 1:
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (ax + f2) / 2.0F);
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f2);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() - f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_() + f3);
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_());
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja1[0] = asprsuja[1];
            asprsuja1[1] = asprsuja[2];
            return asprsuja1;
         case 2:
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (ax + f2) / 2.0F);
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f2);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() - f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_() + f3);
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_());
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja1[0] = asprsuja[1];
            asprsuja1[1] = asprsuja[2];
            return asprsuja1;
         case 3:
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (ax + f2) / 2.0F);
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f2);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() - f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_() + f3);
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[2].spr_u3181_());
            asprsuja1[0] = asprsuja[1];
            asprsuja1[1] = asprsuja[2];
            return asprsuja1;
         case 4:
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (ax + f2) / 2.0F);
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f2);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() - f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_() + f3);
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[2].spr_u3181_());
            asprsuja1[0] = asprsuja[0];
            asprsuja1[1] = asprsuja[3];
            return asprsuja1;
         case 5:
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (ax + f2) / 2.0F);
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f2);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() + f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_() - f3);
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_());
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja1[0] = asprsuja[0];
            asprsuja1[1] = asprsuja[3];
            return asprsuja1;
         case 6:
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (ax + f2) / 2.0F);
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f2);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() + f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_() - f3);
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_());
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja1[0] = asprsuja[0];
            asprsuja1[1] = asprsuja[3];
            return asprsuja1;
         case 7:
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (ax + f2) / 2.0F);
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f2);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() + f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_() - f3);
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[2].spr_u3181_());
            asprsuja1[0] = asprsuja[0];
            asprsuja1[1] = asprsuja[3];
         default:
            return asprsuja1;
      }
   }

   public static sprsuja spr_uFE3B__u2103_/* $VF was: spr︻℃ */(sprlmba sprlmba) {
      sprsuja sprsuja = new sprsuja(sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u253D__u2103_/* $VF was: spr┽℃ */(), sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u3181_());
      int a;
      if ((a = sprlmba.spr_u250C__u00B6_/* $VF was: spr┌¶ */() % 90) >= 45) {
         a = 90 - a;
      }

      float ax;
      float f1;
      int axx;
      float f4;
      switch (axx = sprlmba.spr_u250C__u00B6_/* $VF was: spr┌¶ */() / 45) {
         case 0:
         case 3:
         case 4:
         case 7:
         case 8:

            ax = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            f4 = f1 = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
            break;
         case 1:
         case 2:
         case 5:
         case 6:
         default:
            ax = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
            f4 = f1 = sprlmba.spr_u201C__u3004_/* $VF was: spr“〄 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      }

      float f2 = f4 * (float)Math.sin(a * Math.PI / 180.0);
      float f3 = f1 * (float)Math.sin(sprlmba.spr_u2545__u2026_/* $VF was: spr╅… */() * Math.PI / 180.0);
      sprsuja[] asprsuja1 = new sprsuja[4];
      boolean flag = true;
      sprsuja[] asprsuja = asprsuja1;
      sprsuja ax__local1536_15 = sprsuja.spr_u2518__u25A0_/* $VF was: spr┘■ */();
      spregba.spr_u258E__u322B__u20E1_/* $VF was: spr▎㈫⃡ */(asprsuja);
      switch (axx) {
         case 0:
         case 8:

            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (ax + f2) / 2.0F);
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f2);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f2);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() + f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_() - f3);
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[2].spr_u3181_());
            return ax__local1536_15 = asprsuja[0];
         case 1:
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (ax + f2) / 2.0F);
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f2);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() - f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_() + f3);
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_());
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            return ax__local1536_15 = asprsuja[2];
         case 2:
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (ax + f2) / 2.0F);
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f2);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() - f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_() + f3);
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_());
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            return ax__local1536_15 = asprsuja[1];
         case 3:
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - (ax + f2) / 2.0F);
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f2);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() - f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_() + f3);
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[2].spr_u3181_());
            return ax__local1536_15 = asprsuja[3];
         case 4:
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (ax + f2) / 2.0F);
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f2);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() - f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_() + f3);
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[2].spr_u3181_());
            return ax__local1536_15 = asprsuja[2];
         case 5:
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (ax + f2) / 2.0F);
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f2);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() + f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_() - f3);
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_());
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            return ax__local1536_15 = asprsuja[0];
         case 6:
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (ax + f2) / 2.0F);
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f2);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() + f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_() - f3);
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_());
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            return ax__local1536_15 = asprsuja[3];
         case 7:
            asprsuja[1].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprsuja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (ax + f2) / 2.0F);
            asprsuja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[2].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[1].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - f2);
            asprsuja[3].spr_u25A0__u253F_/* $VF was: spr■┿ */(asprsuja[2].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ax);
            asprsuja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprsuja.spr_u3181_() + f3 / 2.0F);
            asprsuja[1].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[0].spr_u3181_());
            asprsuja[2].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[1].spr_u3181_() - f3);
            asprsuja[3].spr_u2514__u253F_/* $VF was: spr└┿ */(asprsuja[2].spr_u3181_());
            ax__local1536_15 = asprsuja[1];
         default:
            return ax__local1536_15;
      }
   }
   private static int spr_u00A9__u2103_(sprlmba chart, sprlfja size) {
      int a;
      if ((a = chart.spr_u250C__u00B6_() % 90) >= 45) {
         a = 90 - a;
      }

      int a__local1632_11;
      int var10000;
      switch (chart.spr_u250C__u00B6_() / 45) {
         case 0:
         case 3:
         case 4:
         case 7:
         case 8:

            a__local1632_11 = size.spr_u222B__u00AC_();
            var10000 = size.spr_u2525__uFEFF__u2014_();
            break;
         case 1:
         case 2:
         case 5:
         case 6:
         default:
            a__local1632_11 = size.spr_u2525__uFEFF__u2014_();
            var10000 = size.spr_u222B__u00AC_();
      }

      int a__local1655_11 = (int)((double)var10000 * Math.sin((double)a__local1632_11 * Math.PI / (double)180.0F));
      return a__local1655_11 + a__local1655_11;
   }

   private static void spr_u00B6__u2102_(sprlmba chart, sprxaa g, sprdmba axis) {
      if (!chart.spr_u25CD__u3004_().spr_u25A5__u3004_()) {
         axis.spr_u21AE__u3004_().spr_u215C__u00AC_();
      }
   }

    private static /* synthetic */ void spr_u25A7__u2102_(sprlmba chart) {
        if (chart.spr_u2583_() == sprxaba.spr_u2502_ || chart.spr_u2583_() == sprxaba.spr_u2440_) {
                Iterator a;
                Iterator iterator = a = chart.spr_u2026__u3004_().iterator();
                while (iterator.hasNext()) {
                    sprqrba a2 = (sprqrba)a.next();
                    if (a2.spr_u2509__u2103_()) {
                        a2.spr_u2510__u00B6_(true);
                    }
                    sprlmba sprlmba2 = chart;
                    sprlmba2.spr_u2511__u2026_(false);
                    sprlmba2.spr_u2247__u3004_().spr_u251B__u00A9_(false);
                    sprlmba2.spr_u2247__u3004_().spr_u21AE__u3004_().spr_u2511__u00A7_("");
                    sprlmba2.spr_u2156__u3004_().spr_u251B__u00A9_(false);
                    sprlmba2.spr_u2156__u3004_().spr_u21AE__u3004_().spr_u2511__u00A7_("");
                    sprlmba2.spr_u2247__u3004_().spr_u2543__u3004_().spr_u2531__u00B6_(sprpbba.spr_u00B6_);
                    sprlmba2.spr_u2247__u3004_().spr_u322D__u20DF__u3004_().spr_u2531__u00B6_(sprpbba.spr_u00B6_);
                    sprlmba2.spr_u2156__u3004_().spr_u2543__u3004_().spr_u2531__u00B6_(sprpbba.spr_u00B6_);
                    sprlmba2.spr_u2156__u3004_().spr_u322D__u20DF__u3004_().spr_u2531__u00B6_(sprpbba.spr_u00B6_);
                    iterator = a;
                }
                if (chart.spr_u2545__u2026_() < 1) {
                    chart.spr_u2515__u2026_(1);
                }
                if (chart.spr_u2545__u2026_() <= 90) return;
                chart.spr_u2515__u2026_(90);
                return;
        }

    }

    private static /* synthetic */ void spr_u00AE__u2102_(sprlmba chart) {
        if (chart.spr_u2583_() == sprxaba.spr_uFE3C_ || chart.spr_u2583_() == sprxaba.spr_u2501_) {
            chart.spr_u253E__u00A7_(20);
        }

    }

    private static /* synthetic */ void spr_u2020__u2103_(sprlmba chart) {
        int a;
        sprlmba sprlmba2 = chart;
        sprdmba a2 = sprlmba2.spr_uFE34__u3004_();
        sprwvn a3 = sprlmba2.spr_uFE34__u3004_().spr_u00AC_;
        sprvz a4 = sprlmba2.spr_u2026__u3004_().spr_u250C__u2109_();
        int n = a = 0;
        while (n < a4.size()) {
            sprqrba a5 = (sprqrba)a4.spr_u232C__u00A9_(a);
            sprovja.spr_u2122__u2446__uFEFF__u2014_(a3, a5.spr_u2581__u2103_());
            n = ++a;
        }
    }


private static void spr_u2502__u2102_(sprxaa g, sprdmba axis, sprpeja rectOriginal, sprpeja[] rect, boolean isDisplayAxisSameAsBar) {
      boolean a = isDisplayAxisSameAsBar;
      sprlfja ax = sprlfja.spr_u203C_;
      sprlmba axx = axis.spr_u252C__u2103_();
      if (axis.spr_u2121__u2109_() == sprykba.spr_u203C_) {
         isDisplayAxisSameAsBar = !isDisplayAxisSameAsBar;
      }

      if (isDisplayAxisSameAsBar) {
         sprphja axxx = new sprphja(rect[0].spr_u222B__u00AC_() * 0.8F, rect[0].spr_u2525__uFEFF__u2014_() * 0.8F);
         ax = axis.spr_u21AE__u3004_().spr_u251A__u2103_(axxx);
         axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u25D1__u232E__uFEFF__u2014_(ax);
         sprsuja var19;
         if ((var19 = spr_uFE3B__u2103_(axx)).spr_u2546__uFEFF__u2014_() < axx.spr_u201C__u3004_().spr_u253D__u2103_()) {
            if ((int)(var19.spr_u2546__uFEFF__u2014_() - rectOriginal.spr_u2546__uFEFF__u2014_()) < ax.spr_u222B__u00AC_()) {
               rect[0].spr_u253E__u2122_(rect[0].spr_u2546__uFEFF__u2014_() + ax.spr_u222B__u00AC_());
               rect[0].spr_u2504__u00A7_(rect[0].spr_u222B__u00AC_() - ax.spr_u222B__u00AC_());
            }
         } else if ((int)(rect[0].spr_u2109__u2513_() - var19.spr_u2546__uFEFF__u2014_()) < ax.spr_u222B__u00AC_()) {
            axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u253E__u2122_(rect[0].spr_u2109__u2513_() - ax.spr_u222B__u00AC_());
            axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u2122__u00A7_(rect[0].spr_u3181_() + (rect[0].spr_u2525__uFEFF__u2014_() - ax.spr_u2525__uFEFF__u2014_()) / 2);
            rect[0].spr_u2504__u00A7_(rect[0].spr_u222B__u00AC_() - ax.spr_u222B__u00AC_());
         }

         sprwaba.spr_u2504__u2102_(axx, rect[0], isDisplayAxisSameAsBar);
      } else {
         sprsuja[] axxx = spr_uFE34__u2103_(axx);
         if (axx.spr_u2545__u2026_() == 0) {
            sprphja axxxx = new sprphja(rect[0].spr_u222B__u00AC_() * 0.8F, rect[0].spr_u2525__uFEFF__u2014_() * 0.7F);
            ax = axis.spr_u21AE__u3004_().spr_u251A__u2103_(axxxx);
            axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u25D1__u232E__uFEFF__u2014_(ax);
            axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u2122__u00A7_(rect[0].spr_u2518__u250A_() - ax.spr_u2525__uFEFF__u2014_() - spr_u2031_);
            int axxxxx;
            if ((axxxxx = rect[0].spr_u2518__u250A_() - (int)axxx[0].spr_u3181_()) < ax.spr_u2525__uFEFF__u2014_() + spr_u2031_) {
               rect[0].spr_u2519__u00A7_(rect[0].spr_u2525__uFEFF__u2014_() - (ax.spr_u2525__uFEFF__u2014_() + spr_u2031_ - axxxxx));
            }
         } else if (axx.spr_u2545__u2026_() > 0) {
            if (axxx[0].spr_u3181_() == axxx[1].spr_u3181_()) {
               sprphja axxxx = new sprphja(rect[0].spr_u222B__u00AC_() * 0.8F, rect[0].spr_u2525__uFEFF__u2014_() * 0.7F);
               ax = axis.spr_u21AE__u3004_().spr_u251A__u2103_(axxxx);
               axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u25D1__u232E__uFEFF__u2014_(ax);
               int axxxxx = 0;
               sprpeja[] var10000;
               if (a) {
                  axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u2122__u00A7_(rect[0].spr_u2518__u250A_() - ax.spr_u2525__uFEFF__u2014_() - spr_u2031_);
                  var10000 = rect;
               } else {
                  axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u2122__u00A7_(rectOriginal.spr_u2518__u250A_() - ax.spr_u2525__uFEFF__u2014_() - spr_u2031_ * 4);
                  var10000 = rect;
               }

               if ((axxxxx = var10000[0].spr_u2518__u250A_() - (int)axxx[0].spr_u3181_()) < ax.spr_u2525__uFEFF__u2014_() + spr_u2031_) {
                  rect[0].spr_u2519__u00A7_(rect[0].spr_u2525__uFEFF__u2014_() - (ax.spr_u2525__uFEFF__u2014_() + spr_u2031_ - axxxxx));
               }
            } else {
               sprpeja[] var23;
               label62: {
                  sprphja axxxxxx = new sprphja(rect[0].spr_u222B__u00AC_() * 0.3F, rect[0].spr_u2525__uFEFF__u2014_() * 0.3F);
                  ax = axis.spr_u21AE__u3004_().spr_u251A__u2103_(axxxxxx);
                  axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u25D1__u232E__uFEFF__u2014_(ax);
                  switch (axx.spr_u250C__u00B6_() / 45) {
                     case 1:
                     case 5:

                        if ((int)Math.abs(axxx[0].spr_u2546__uFEFF__u2014_() + axxx[1].spr_u2546__uFEFF__u2014_()) / 2 - rect[0].spr_u2546__uFEFF__u2014_() < ax.spr_u222B__u00AC_()) {
                           int var22 = ax.spr_u222B__u00AC_() - ((int)Math.abs(axxx[0].spr_u2546__uFEFF__u2014_() + axxx[1].spr_u2546__uFEFF__u2014_()) / 2 - rect[0].spr_u2546__uFEFF__u2014_());
                           rect[0].spr_u253E__u2122_(rect[0].spr_u2546__uFEFF__u2014_() + var22);
                           rect[0].spr_u2504__u00A7_(rect[0].spr_u222B__u00AC_() - var22);
                        }
                        break;
                     case 2:
                     case 6:
                        if (rect[0].spr_u2109__u2513_() - (int)Math.abs(axxx[0].spr_u2546__uFEFF__u2014_() + axxx[1].spr_u2546__uFEFF__u2014_()) / 2 < ax.spr_u222B__u00AC_()) {
                           int axxxxxxx = ax.spr_u222B__u00AC_() - (rect[0].spr_u2109__u2513_() - (int)Math.abs(axxx[0].spr_u2546__uFEFF__u2014_() + axxx[1].spr_u2546__uFEFF__u2014_()) / 2);
                           sprpeja var10001 = rect[0];
                           var23 = rect;
                           var10001.spr_u2504__u00A7_(rect[0].spr_u222B__u00AC_() - axxxxxxx);
                           break label62;
                        }
                     case 3:
                     case 4:
                  }

                  var23 = rect;
               }

               if (var23[0].spr_u2518__u250A_() - (int)Math.abs(axxx[0].spr_u3181_() + axxx[1].spr_u3181_()) / 2 < ax.spr_u2525__uFEFF__u2014_()) {
                  rect[0].spr_u2519__u00A7_(rect[0].spr_u2525__uFEFF__u2014_() - (ax.spr_u2525__uFEFF__u2014_() + spr_u2031_ - (rect[0].spr_u2518__u250A_() - (int)Math.abs(axxx[0].spr_u3181_() + axxx[1].spr_u3181_()) / 2)));
               }
            }
         }

         sprwaba.spr_u2504__u2102_(axx, rect[0], isDisplayAxisSameAsBar);
      }
   }


private static void spr_u2583__u2102_(
      sprdmba axis, sprpeja rect, boolean isDisplayAxisSameAsBar, sprlfja yLabelSize, sprlfja xLabelSize, int xLabelOffset
   ) {
      sprlfja a = sprlfja.spr_u203C_;
      sprlmba ax = axis.spr_u252C__u2103_();
      boolean var10000;
      if (axis.spr_u2121__u2109_() == sprykba.spr_u203C_) {
         a = yLabelSize;
         boolean axx = !isDisplayAxisSameAsBar;
         var10000 = axx;
      } else {
         a = xLabelSize;
         if (axis.spr_u2512__u2026_() != sprhhba.spr_u2020_) {
            xLabelSize.spr_u2504__u00A7_(xLabelSize.spr_u222B__u00AC_() + xLabelOffset);
         }

         var10000 = isDisplayAxisSameAsBar;
      }

      if (var10000) {
         sprlfja axx = axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u252F__u2013_();
         sprsuja axxx;
         if ((axxx = spr_uFE3B__u2103_(ax)).spr_u2546__uFEFF__u2014_() < ax.spr_u201C__u3004_().spr_u253D__u2103_()) {
            axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u253E__u2122_(axis.spr_u2512__u2026_() == sprhhba.spr_u2020_ ? (int)(axxx.spr_u2546__uFEFF__u2014_() - axx.spr_u222B__u00AC_()) : (int)(axxx.spr_u2546__uFEFF__u2014_() - a.spr_u222B__u00AC_() - axx.spr_u222B__u00AC_()));
            axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u2122__u00A7_((int)(axxx.spr_u3181_() - ax.spr_u201C__u3004_().spr_u2525__uFEFF__u2014_() / 2.0F - axx.spr_u2525__uFEFF__u2014_() / 2));
            return;
         }

         if ((int)(rect.spr_u2109__u2513_() - axxx.spr_u2546__uFEFF__u2014_()) >= axx.spr_u222B__u00AC_()) {
            axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u253E__u2122_(axis.spr_u2512__u2026_() == sprhhba.spr_u2020_ ? (int)axxx.spr_u2546__uFEFF__u2014_() : (int)(axxx.spr_u2546__uFEFF__u2014_() + a.spr_u222B__u00AC_()));
            axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u2122__u00A7_((int)(axxx.spr_u3181_() - ax.spr_u201C__u3004_().spr_u2525__uFEFF__u2014_() / 2.0F - axx.spr_u2525__uFEFF__u2014_() / 2));
            return;
         }
      } else {
         sprsuja[] var13;
         if ((var13 = spr_uFE34__u2103_(ax))[0].spr_u3181_() == var13[1].spr_u3181_()) {
            if (ax.spr_u2545__u2026_() >= 0) {
               axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u253E__u2122_((int)((var13[0].spr_u2546__uFEFF__u2014_() + var13[1].spr_u2546__uFEFF__u2014_()) / 2.0F - axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u222B__u00AC_() / 2));
               return;
            }
         } else {
            if (var13[0].spr_u2546__uFEFF__u2014_() >= var13[1].spr_u2546__uFEFF__u2014_()) {
               var13[1].spr_u2546__uFEFF__u2014_();
            } else {
               var13[0].spr_u2546__uFEFF__u2014_();
            }

            if (var13[0].spr_u2546__uFEFF__u2014_() >= var13[1].spr_u2546__uFEFF__u2014_()) {
               var13[0].spr_u2546__uFEFF__u2014_();
            } else {
               var13[1].spr_u2546__uFEFF__u2014_();
            }

            sprdmba var14;
            if ((ax.spr_u250C__u00B6_() < 45 || ax.spr_u250C__u00B6_() >= 90) && (ax.spr_u250C__u00B6_() < 225 || ax.spr_u250C__u00B6_() >= 270)) {
               var14 = axis;
               axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u253E__u2122_((int)(Math.abs(var13[0].spr_u2546__uFEFF__u2014_() + var13[1].spr_u2546__uFEFF__u2014_()) / 2.0F + spr_u00A9__u2103_(ax, a)));
            } else {
               var14 = axis;
               axis.spr_u21AE__u3004_()
                  .spr_u2503__u2109_()
                  .spr_u00AE_
                  .spr_u253E__u2122_((int)(Math.abs(var13[0].spr_u2546__uFEFF__u2014_() + var13[1].spr_u2546__uFEFF__u2014_()) / 2.0F - axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u222B__u00AC_() - spr_u00A9__u2103_(ax, a)));
            }

            var14.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u2122__u00A7_((int)(Math.abs(var13[0].spr_u3181_() + var13[1].spr_u3181_()) / 2.0F));
         }
      }
   }


private static void spr_u25A9__u2102_(sprxaa g, sprdmba axis, sprpeja[] rect) {
      if (!sprtkba.spr_u2155__u322F__u20E0_(rect[0])) {
         sprlfja a = sprlfja.spr_u203C_;
         sprlmba ax;
         sprlmba var10000 = ax = axis.spr_u252C__u2103_();
         sprsuja[] axx = spr_u232C__u2102_(var10000);
         if (var10000.spr_u2545__u2026_() == 0) {
            sprphja axxx = new sprphja(rect[0].spr_u222B__u00AC_() * 0.8F, rect[0].spr_u2525__uFEFF__u2014_() * 0.7F);
            a = axis.spr_u21AE__u3004_().spr_u251A__u2103_(axxx);
            axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u25D1__u232E__uFEFF__u2014_(a);
            axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u2122__u00A7_(rect[0].spr_u2518__u250A_() - a.spr_u2525__uFEFF__u2014_() - spr_u2031_);
            if (!ax.spr_u25CD__u3004_().spr_u257A__u2026_() && ax.spr_u2154__u00B6_()) {
               int var14;
               if ((var14 = rect[0].spr_u2518__u250A_() - (int)axx[0].spr_u3181_()) < a.spr_u2525__uFEFF__u2014_() + spr_u2031_) {
                  rect[0].spr_u2519__u00A7_(rect[0].spr_u2525__uFEFF__u2014_() + (a.spr_u2525__uFEFF__u2014_() + spr_u2031_ - var14));
               }
            } else {
               int axxxx;
               if ((axxxx = rect[0].spr_u2518__u250A_() - (int)axx[0].spr_u3181_()) < a.spr_u2525__uFEFF__u2014_() + spr_u2031_) {
                  rect[0].spr_u2519__u00A7_(rect[0].spr_u2525__uFEFF__u2014_() - (a.spr_u2525__uFEFF__u2014_() + spr_u2031_ - axxxx));
               }
            }
         }

         if (ax.spr_u2545__u2026_() <= 0) {
            axis.spr_u21AE__u3004_().spr_u2511__u00A7_("");
         } else {
            label91: {
               if (axx[0].spr_u3181_() == axx[1].spr_u3181_()) {
                  sprphja axxx = new sprphja(rect[0].spr_u222B__u00AC_() * 0.8F, rect[0].spr_u2525__uFEFF__u2014_() * 0.7F);
                  a = axis.spr_u21AE__u3004_().spr_u251A__u2103_(axxx);
                  axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u25D1__u232E__uFEFF__u2014_(a);
                  int var15 = 0;
                  axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u2122__u00A7_(rect[0].spr_u2518__u250A_() - a.spr_u2525__uFEFF__u2014_() - spr_u2031_);
                  if (!ax.spr_u25CD__u3004_().spr_u257A__u2026_() && ax.spr_u2154__u00B6_()) {
                     if ((var15 = rect[0].spr_u2518__u250A_() - (int)axx[0].spr_u3181_()) < a.spr_u2525__uFEFF__u2014_() + spr_u2031_) {
                        rect[0].spr_u2519__u00A7_(rect[0].spr_u2525__uFEFF__u2014_() + (a.spr_u2525__uFEFF__u2014_() + spr_u2031_ - var15));
                     }
                  } else if ((var15 = rect[0].spr_u2518__u250A_() - (int)axx[0].spr_u3181_()) < a.spr_u2525__uFEFF__u2014_() + spr_u2031_) {
                     rect[0].spr_u2519__u00A7_(rect[0].spr_u2525__uFEFF__u2014_() - (a.spr_u2525__uFEFF__u2014_() + spr_u2031_ - var15));
                  }
               } else {
                  sprpeja[] var19;
                  label84: {
                     sprphja axxx = new sprphja(rect[0].spr_u222B__u00AC_() * 0.3F, rect[0].spr_u2525__uFEFF__u2014_() * 0.3F);
                     a = axis.spr_u21AE__u3004_().spr_u251A__u2103_(axxx);
                     axis.spr_u21AE__u3004_().spr_u2503__u2109_().spr_u00AE_.spr_u25D1__u232E__uFEFF__u2014_(a);
                     switch (ax.spr_u250C__u00B6_() / 45) {
                        case 0:
                        case 4:
                        case 8:

                           if (rect[0].spr_u2109__u2513_() - (int)Math.abs(axx[0].spr_u2546__uFEFF__u2014_() + axx[1].spr_u2546__uFEFF__u2014_()) / 2 < a.spr_u222B__u00AC_()) {
                              int var18 = a.spr_u222B__u00AC_() - (rect[0].spr_u2109__u2513_() - (int)Math.abs(axx[0].spr_u2546__uFEFF__u2014_() + axx[1].spr_u2546__uFEFF__u2014_()) / 2);
                              if (!ax.spr_u25CD__u3004_().spr_u257A__u2026_() && ax.spr_u2154__u00B6_()) {
                                 rect[0].spr_u2504__u00A7_(rect[0].spr_u222B__u00AC_() + var18);
                              } else {
                                 rect[0].spr_u2504__u00A7_(rect[0].spr_u222B__u00AC_() - var18);
                              }
                           }
                        case 1:
                        case 2:
                        case 5:
                        case 6:
                        default:
                           break;
                        case 3:
                        case 7:
                           if ((int)Math.abs(axx[0].spr_u2546__uFEFF__u2014_() + axx[1].spr_u2546__uFEFF__u2014_()) / 2 - rect[0].spr_u2546__uFEFF__u2014_() < a.spr_u222B__u00AC_()) {
                              int axxxx = a.spr_u222B__u00AC_() - ((int)Math.abs(axx[0].spr_u2546__uFEFF__u2014_() + axx[1].spr_u2546__uFEFF__u2014_()) / 2 - rect[0].spr_u2546__uFEFF__u2014_());
                              if (!ax.spr_u25CD__u3004_().spr_u257A__u2026_() && ax.spr_u2154__u00B6_()) {
                                 var19 = rect;
                                 rect[0].spr_u253E__u2122_(rect[0].spr_u2546__uFEFF__u2014_() - axxxx);
                                 rect[0].spr_u2504__u00A7_(rect[0].spr_u222B__u00AC_() + axxxx);
                                 break label84;
                              }

                              rect[0].spr_u253E__u2122_(rect[0].spr_u2546__uFEFF__u2014_() + axxxx);
                              rect[0].spr_u2504__u00A7_(rect[0].spr_u222B__u00AC_() - axxxx);
                           }
                     }

                     var19 = rect;
                  }

                  if (var19[0].spr_u2518__u250A_() - (int)Math.abs(axx[0].spr_u3181_() + axx[1].spr_u3181_()) / 2 < a.spr_u2525__uFEFF__u2014_()) {
                     if (!ax.spr_u25CD__u3004_().spr_u257A__u2026_() && ax.spr_u2154__u00B6_()) {
                        var10000 = ax;
                        rect[0].spr_u2519__u00A7_(rect[0].spr_u2525__uFEFF__u2014_() + (a.spr_u2525__uFEFF__u2014_() + spr_u2031_ - (rect[0].spr_u2518__u250A_() - (int)Math.abs(axx[0].spr_u3181_() + axx[1].spr_u3181_()) / 2)));
                        break label91;
                     }

                     rect[0].spr_u2519__u00A7_(rect[0].spr_u2525__uFEFF__u2014_() - (a.spr_u2525__uFEFF__u2014_() + spr_u2031_ - (rect[0].spr_u2518__u250A_() - (int)Math.abs(axx[0].spr_u3181_() + axx[1].spr_u3181_()) / 2)));
                  }
               }

               var10000 = ax;
            }

            if (var10000.spr_u25CD__u3004_().spr_u257A__u2026_() || !ax.spr_u2154__u00B6_()) {
               sprwaba.spr_u2504__u2102_(ax, rect[0], false);
               return;
            }
         }
      }
   }
}
