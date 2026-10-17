package com.spire.presentation.packages;

public class sprtgba {
   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void spr_u2031__u2103_/* $VF was: spr‱℃ */(sprxaa sprxaa, sprlmba sprlmba, sprwvn sprwvn) {
      int a;
      for (int i1 = a = 0; i1 < sprwvn.size(); i1 = a) {
         Object[] ax;
         double d0 = (Double)(ax = (Object[])sprwvn.get(a))[0];
         sprgeja sprgeja = (sprgeja)ax[1];
         sprdmba sprdmba = (sprdmba)ax[2];
         sprqrba axx;
         sprloba axxx;
         sprctba axxxx;
         sprctba sprctbax = axxxx = (axxx = (axx = (sprqrba)ax[3]).spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(a)).spr_u251E__u2109_/* $VF was: spr┞℉ */();
         String axxxxx = sprctbax.spr_u2440__u00AC_/* $VF was: spr⑀¬ */();
         boolean axxxxxx = sprctbax.spr_u257C__u00B6_/* $VF was: spr╼¶ */();
         boolean j = sprctbax.spr_u2158__u00A7_/* $VF was: spr⅘§ */();
         String s1 = sprilba.spr_u224B__u2102_/* $VF was: spr≋ℂ */(d0, axxxxx, axxxxxx);
         if (j) {
            s1 = sprilba.spr_u224B__u2102_/* $VF was: spr≋ℂ */(d0, axxx.spr_u2579__u2026_/* $VF was: spr╹… */(), axxx.spr_u2447__u2026_/* $VF was: spr⑇… */());
         }

         String s2 = sprilba.spr_u2507__u2102_/* $VF was: spr┇ℂ */(axxxx.spr_u2528__u2026_/* $VF was: spr┨… */());
         String axxxxxxx = "";
         if (axxxx.spr_u2582__u2026_/* $VF was: spr▂… */()) {
            axxxxxxx = new StringBuilder().insert(0, axxxxxxx).append(axx.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */()).toString();
         }

         label36: {
            if (axxxx.spr_u25A1__u2026_/* $VF was: spr□… */()) {
               if (axxxxxxx != "") {
                  axxxxxxx = new StringBuilder().insert(0, axxxxxxx).append(",").append(s1).toString();
                  break label36;
               }

               axxxxxxx = new StringBuilder().insert(0, axxxxxxx).append(s1).toString();
            }

         }

         sprwjba sprwjba = axxxx.spr_u258A__u00A7_/* $VF was: spr▊§ */();
         sprwjba seriesWrapper = axxxx.spr_u2585__u00A7_/* $VF was: spr▅§ */();
         sprhhp axxxxxxxxx = axxxx.spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u224B__u2018_/* $VF was: spr≋‘ */();
         sprmqja axxxxxxxxxx = axxxx.spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u2592__u00A7_/* $VF was: spr▒§ */();
         int k = axxxx.spr_u250C__u00B6_/* $VF was: spr┌¶ */();
         int l = (int)(sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprtkba.spr_u2026_);
         sprphja sprphja = new sprphja(l, sprlmba.spr_u25A6_/* $VF was: spr▦ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 0.5F);
         sprlfja sprlfja = sprzdba.spr_u2515__u2102_/* $VF was: spr┕ℂ */(sprxaa, axxxxxxx, k, axxxxxxxxx, sprphja, sprwjba, seriesWrapper);
         float f = sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F - sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2;
         float axxxxxxxxxxx = 0.0F;
         sprdjba sprdjba = axxxx.spr_u258B__u2026_/* $VF was: spr▋… */();
         sprctba sprctbaxx;
         switch (sprnbba.spr_u2031_[sprdjba.ordinal()]) {
            case 1:

               axxxxxxxxxxx = sprgeja.spr_u3181_() + sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0F - sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2;
               sprctbaxx = axxxx;
               break;
            case 2:
               axxxxxxxxxxx = sprgeja.spr_u3181_() + 5.0F;
               sprctbaxx = axxxx;
               break;
            case 3:
               axxxxxxxxxxx = sprgeja.spr_u3181_() + sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - 1.0F;
               sprctbaxx = axxxx;
               break;
            default:
               axxxxxxxxxxx = sprgeja.spr_u3181_() - sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - 1.0F;
               sprctbaxx = axxxx;
         }

         sprctbaxx.spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u00AE_ = new sprpeja(
            sprtkba.spr_u2542__u322F__u20E0_/* $VF was: spr╂㈯⃠ */(f),
            sprtkba.spr_u2542__u322F__u20E0_/* $VF was: spr╂㈯⃠ */(axxxxxxxxxxx),
            sprtkba.spr_uFE34__u322B__u20E1_/* $VF was: spr︴㈫⃡ */(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()),
            sprtkba.spr_uFE34__u322B__u20E1_/* $VF was: spr︴㈫⃡ */(sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
         );
         axxxx.spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_u258A__u3004_/* $VF was: spr▊〄 */();
         sprgeja sprgejax = new sprgeja(
            axxxx.spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_uFE3C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            axxxx.spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_uFE3C_.spr_u3181_(),
            axxxx.spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_uFE3C_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
            axxxx.spr_u2503__u2109_/* $VF was: spr┃℉ */().spr_uFE3C_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         );
         sprgeja[] asprgeja1 = new sprgeja[1];
         boolean flag1 = true;
         asprgeja1[0] = sprgejax;
         sprgeja[] axxxxxxxx = asprgeja1;
         sprlmba.spr_u2582__u3004_/* $VF was: spr▂〄 */(axxxxxxxx);
         sprgejax = axxxxxxxx[0];
         sprpeja sprpeja = new sprpeja(
            (int)sprgejax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
            (int)sprgejax.spr_u3181_(),
            (int)sprgejax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
            (int)sprgejax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         );
         a++;
         sprilba.spr_u215C__u322B__u20E1_/* $VF was: spr⅜㈫⃡ */(sprxaa, axxxx, sprpeja, axxxxxxx, k, axxxxxxxxx, axxxxxxxxxx, sprwjba, seriesWrapper);
      }
   }

   public static sprwvn spr_u2533__u2102_/* $VF was: spr┳ℂ */(sprxaa sprxaa, sprqrba sprqrba, sprpeja sprpeja, float f) {
      if (sprqrba.spr_u2517__u2103_/* $VF was: spr┗℃ */() == sprpiba.spr_u2020_) {
         return new sprwvn();
      }

      sprwvn sprwvn = new sprwvn();
      sprlmba a = sprqrba.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      sprvuba sprvuba = sprqrba.spr_u2550__u2109_/* $VF was: spr═℉ */();
      sprdmba ax = a.spr_u2247__u3004_/* $VF was: spr≇〄 */();
      sprdmba sprdmbax = a.spr_u2156__u3004_/* $VF was: spr⅖〄 */();
      int i = sprvuba.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
      sprwvn sprwvnx = new sprwvn();
      double[] adouble3 = new double[i];
      boolean flag = true;
      double[] adouble = adouble3;

      int axx;
      for (int k2 = axx = 0; k2 < i; k2 = ++axx) {
         adouble[axx] = sprvuba.spr_u2534_/* $VF was: spr┴ */(axx).spr_u215F__u2026_/* $VF was: spr⅟… */();
         if (sprvuba.spr_u2534_/* $VF was: spr┴ */(axx).spr_u2554__u2026_/* $VF was: spr╔… */() == sprciba.spr_u203C_) {
            sprwvnx.add(axx);
         }
      }

      if (!ax.spr_u2122__u3004_/* $VF was: spr™〄 */()) {
         adouble3 = new double[i - sprwvnx.size()];
         flag = true;
         double[] adouble1 = adouble3;
         int k = 0;

         int axxx;
         for (int l2 = axxx = 0; l2 < i; l2 = ++axxx) {
            if (!sprwvnx.contains(axxx)) {
               int k4 = k;
               double d12 = adouble[axxx];
               k++;
               adouble1[k4] = d12;
            }
         }

         i = adouble1.length;
         adouble = adouble1;

         int axxxx;
         for (int i3 = axxx = 0; i3 < i; i3 = ++axxx) {
            for (int j3 = axxxx = axxx + 1; j3 < i; j3 = ++axxxx) {
               if (adouble[axxxx] < adouble[axxx]) {
                  double axxxxx = adouble[axxx];
                  adouble[axxx] = adouble[axxxx];
                  adouble[axxxx] = axxxxx;
               }
            }
         }
      }

      Double[] adouble2 = spr_u00A9__u2102_/* $VF was: spr©ℂ */(adouble, ax);
      int l1 = ax.spr_u00AC_.size();
      float f7 = 2.0F;
      int i2;
      if ((i2 = a.spr_u232E__u00B6_/* $VF was: spr⌮¶ */()) != 0) {
         f7 = sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / l1 * (i2 / 100.0F);
      }

      float f8 = (sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - f7 * (l1 > 1 ? l1 - 1 : 0)) / l1;
      double d1 = sprdmbax.spr_u232E__u2018_/* $VF was: spr⌮‘ */()
         ? sprdmbax.spr_u2021__u3004_/* $VF was: spr‡〄 */(sprdmbax.spr_u2510__u00A9_/* $VF was: spr┐© */())
         : sprdmbax.spr_u2510__u00A9_/* $VF was: spr┐© */();
      double d2 = sprdmbax.spr_u232E__u2018_/* $VF was: spr⌮‘ */()
         ? sprdmbax.spr_u2021__u3004_/* $VF was: spr‡〄 */(sprdmbax.spr_u2551__u00A9_/* $VF was: spr║© */())
         : sprdmbax.spr_u2551__u00A9_/* $VF was: spr║© */();
      float f1 = sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f7 / 2.0F;
      double d3 = 0.0;

      int axxx;
      for (int k3 = axxx = 0; k3 < adouble2.length; k3 = axxx) {
         double d4 = adouble2[axxx];
         d3 += d4;
         float axxxx;
         if ((axxxx = (float)(d4 - d2) / (float)(d1 - d2) * sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) < 0.0F) {
            axxxx = 0.0F;
         }

         if (axxxx > sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
            axxxx = sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         }

         float f3 = f;
         sprgeja sprgeja = new sprgeja(f1, f3 - axxxx, f8, axxxx);
         sprloba axxxxx = sprvuba.spr_u258A__u2109_/* $VF was: spr▊℉ */(axxx);
         axxxxx.spr_u251C__u2103_/* $VF was: spr├℃ */().spr_u257B__u3004_/* $VF was: spr╻〄 */(sprgeja);
         sprgeja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - axxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F);
         sprgeja.spr_u2581__u2539_/* $VF was: spr▁┹ */(sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - axxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F);
         axxxxx.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u257B__u3004_/* $VF was: spr╻〄 */(sprgeja);
         f1 += f8 + f7;
         Object[] seriesPoint = new Object[4];
         seriesPoint[0] = d4;
         seriesPoint[1] = sprgeja;
         seriesPoint[2] = ax;
         seriesPoint[3] = sprqrba;
         sprwvn.add(seriesPoint);
         axxx++;
      }

      if (a.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2046_) {
         sprwvn sprwvnxx;
         sprqrba sprqrbax = (sprqrba)sprqrba.spr_u233B__u2026_/* $VF was: spr⌻… */().spr_u2534_/* $VF was: spr┴ */(sprqrba.spr_u233B__u2026_/* $VF was: spr⌻… */().size() - 1);
         sprdmba secondaryAxis = a.spr_u222C__u3004_/* $VF was: spr∬〄 */();
         sprwvn axxxx = new sprwvn();
         f1 = sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f7 / 2.0F + f8 / 2.0F;
         double d9 = secondaryAxis.spr_u232E__u2018_/* $VF was: spr⌮‘ */()
            ? secondaryAxis.spr_u2021__u3004_/* $VF was: spr‡〄 */(secondaryAxis.spr_u2510__u00A9_/* $VF was: spr┐© */())
            : secondaryAxis.spr_u2510__u00A9_/* $VF was: spr┐© */();
         double d10 = secondaryAxis.spr_u232E__u2018_/* $VF was: spr⌮‘ */()
            ? secondaryAxis.spr_u2021__u3004_/* $VF was: spr‡〄 */(secondaryAxis.spr_u2551__u00A9_/* $VF was: spr║© */())
            : secondaryAxis.spr_u2551__u00A9_/* $VF was: spr║© */();
         double d11 = 0.0;
         int axxxxx;
         int l3 = axxxxx = 1;

         while (true) {
            if (l3 >= adouble2.length) {
               sprwvnxx = axxxx;
               break;
            }

            float f4 = f;
            double d5 = adouble2[axxxxx - 1];
            double axxxxxx = (d11 += d5) / d3;
            double d7 = adouble2[axxxxx];
            double d8 = (d11 + d7) / d3;
            if (axxxxxx < d10 && d8 < d10) {
               f1 += f8 + f7;
            } else {
               if (axxxxxx < d10 && d8 >= d10) {
                  float f9 = (float)((axxxxxx - d10) / (d9 - d10) * sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                  float f12 = (float)((d8 - d10) / (d9 - d10) * sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                  float f6 = f1 + f9 * (f8 + f7) / (f9 - f12);
                  sprsuja axxxxxxx = new sprsuja(f6, f4);
                  axxxx.add(axxxxxxx);
                  if (d8 > d9) {
                     f6 = f1 + (sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - f9) * (f8 + f7) / (f12 - f9);
                     axxxxxxx = new sprsuja(f6, f4 - sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                     sprwvnxx = axxxx;
                     axxxx.add(axxxxxxx);
                     break;
                  }
               } else {
                  if (axxxxxx > d9 && d8 > d9) {
                     sprwvnxx = axxxx;
                     break;
                  }

                  float f5 = (float)((axxxxxx - d10) / (d9 - d10) * sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                  sprsuja sprsuja = new sprsuja(f1, f4 - f5);
                  axxxx.add(sprsuja);
               }

               if (d8 > d9) {
                  float f11 = (float)((axxxxxx - d10) / (d9 - d10) * sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                  float f13 = (float)((d8 - d10) / (d9 - d10) * sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                  float f14 = f1 + (sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - f11) * (f8 + f7) / (f13 - f11);
                  sprsuja sprsuja = new sprsuja(f14, f4 - sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                  sprwvnxx = axxxx;
                  axxxx.add(sprsuja);
                  break;
               }

               if (axxxxx == adouble2.length - 1) {
                  f1 += f8 + f7;
                  float f10 = (float)((d8 - d10) / (d9 - d10) * sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
                  sprsuja sprsuja = new sprsuja(f1, f4 - f10);
                  axxxx.add(sprsuja);
               }

               f1 += f8 + f7;
            }

            l3 = ++axxxxx;
         }

         if (sprwvnxx.size() > 0) {
            sprdrja sprdrja = new sprdrja();
            sprsuja[] asprsuja1 = new sprsuja[axxxx.size()];
            flag = true;
            sprsuja[] asprsuja = asprsuja1;

            int j2;
            for (int i4 = j2 = 0; i4 < axxxx.size(); i4 = j2) {
               int j4 = j2;
               sprsuja sprsujaxxxx = (sprsuja)axxxx.get(j2);
               j2++;
               asprsuja[j4] = sprsujaxxxx;
            }

            sprdrja.spr_u257D__u2519_/* $VF was: spr╽┙ */(asprsuja);
            sprqrbax.spr_u2510__u2103_/* $VF was: spr┐℃ */().spr_u2023__u3004_/* $VF was: spr‣〄 */(sprdrja);
         }
      }

      return sprwvn;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 1 << 3 ^ 4;
      int k1 = (2 ^ 5) << 3 ^ 4;
      int l1 = 4 << 4 ^ 1;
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

   public static void spr_u253C__u2102_/* $VF was: spr┼ℂ */(sprvz sprvz, sprqrba sprqrba) {
      sprqrba sprqrbax = (sprqrba)sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(0);
      sprlmba a;
      sprlmba sprlmbax = a = sprqrbax.spr_u252C__u2103_/* $VF was: spr┬℃ */();
      sprdmba ax = sprlmbax.spr_u2247__u3004_/* $VF was: spr≇〄 */();
      sprdmba axx = sprlmbax.spr_u2156__u3004_/* $VF was: spr⅖〄 */();
      sprdmba axxx = sprlmbax.spr_u222C__u3004_/* $VF was: spr∬〄 */();
      sprvuba axxxx;
      int i = (axxxx = sprqrbax.spr_u2550__u2109_/* $VF was: spr═℉ */()).spr_u2593__u00AC_/* $VF was: spr▓¬ */();
      sprwvn sprwvn = new sprwvn();
      double[] adouble5 = new double[i];
      boolean flag = true;
      double[] adouble = adouble5;

      int axxxxx;
      for (int j4 = axxxxx = 0; j4 < i; j4 = ++axxxxx) {
         adouble[axxxxx] = axxxx.spr_u2534_/* $VF was: spr┴ */(axxxxx).spr_u215F__u2026_/* $VF was: spr⅟… */();
         if (axxxx.spr_u2534_/* $VF was: spr┴ */(axxxxx).spr_u2554__u2026_/* $VF was: spr╔… */() == sprciba.spr_u203C_) {
            sprwvn.add(axxxxx);
         }
      }

      ax.spr_u00AC_.clear();
      if (ax.spr_u2122__u3004_/* $VF was: spr™〄 */()) {
         spruba spruba;
         sprlmba sprlmbaxx;
         if (ax.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u00B6_) {
            sprlmbaxx = a;
            spruba = a.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u257C__u00A7_/* $VF was: spr╼§ */();
         } else {
            sprlmbaxx = a;
            spruba = a.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u25A9__u00B6_/* $VF was: spr▩¶ */();
         }

         int axxxxxx;
         if (sprlmbaxx.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2447_) {
            for (int k4 = axxxxxx = 0; k4 < spruba.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k4 = ++axxxxxx) {
               sprfnba axxxxxxx;
               String s = sprilba.spr_u224B__u2102_/* $VF was: spr≋ℂ */(
                  (axxxxxxx = (sprfnba)spruba.spr_u2534_/* $VF was: spr┴ */(axxxxxx)).spr_u00A9__u2018_/* $VF was: spr©‘ */(),
                  axxxxxxx.spr_u2591__u2026_/* $VF was: spr░… */(),
                  axxxxxxx.spr_u257C__u00B6_/* $VF was: spr╼¶ */()
               );
               if (!ax.spr_u00AC_.contains(s)) {
                  ax.spr_u00AC_.add(s);
               }
            }
         } else if (a.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2046_) {
            sprtyo sprtyo = new sprtyo();
            Double[] adouble2 = spr_u2540__u2102_/* $VF was: spr╀ℂ */(spruba, a, adouble, sprtyo);

            int k2;
            for (int l4 = k2 = 0; l4 < adouble2.length; l4 = ++k2) {
               sprrvja sprrvja = sprtyo.spr_u257C__u00AC_/* $VF was: spr╼¬ */().spr_u222D__u00AC_/* $VF was: spr∭¬ */();

               while (sprrvja.hasNext()) {
                  String s1 = (String)sprrvja.next();
                  if ((Double)sprtyo.spr_u2447__u00A9_/* $VF was: spr⑇© */(s1) == adouble2[k2] && !ax.spr_u00AC_.contains(s1)) {
                     ax.spr_u00AC_.add(s1);
                     break;
                  }
               }
            }
         }
      } else {
         double[] adouble6 = new double[i - sprwvn.size()];
         flag = true;
         double[] adouble1 = adouble6;
         int i2 = 0;

         int j2;
         for (int i5 = j2 = 0; i5 < i; i5 = ++j2) {
            if (!sprwvn.contains(j2)) {
               int l6 = i2;
               double d18 = adouble[j2];
               i2++;
               adouble1[l6] = d18;
            }
         }

         i = adouble1.length;
         adouble = adouble1;

         int l2;
         for (int j5 = j2 = 0; j5 < i; j5 = ++j2) {
            for (int k5 = l2 = j2 + 1; k5 < i; k5 = ++l2) {
               if (adouble[l2] < adouble[j2]) {
                  double d9 = adouble[j2];
                  adouble[j2] = adouble[l2];
                  adouble[l2] = d9;
               }
            }
         }

         double d7 = adouble[i - 1];
         double d10;
         double d0 = d10 = adouble[0];
         int l = 0;
         if (ax.spr_u2247__u2026_/* $VF was: spr≇… */() != -Double.MAX_VALUE && ax.spr_u2247__u2026_/* $VF was: spr≇… */() > d10 && ax.spr_u2247__u2026_/* $VF was: spr≇… */() <= d7) {
            l = 1;
            d0 = ax.spr_u2247__u2026_/* $VF was: spr≇… */();
         }

         double d1 = d7;
         int i1 = 0;
         if (ax.spr_u253E__u2026_/* $VF was: spr┾… */() != Double.MAX_VALUE && ax.spr_u253E__u2026_/* $VF was: spr┾… */() >= d10 && ax.spr_u253E__u2026_/* $VF was: spr┾… */() < d7) {
            i1 = 1;
            d1 = ax.spr_u253E__u2026_/* $VF was: spr┾… */();
         }

         sprdmba sprdmbaxxxx;
         label249: {
            if (ax.spr_u2247__u2018_/* $VF was: spr≇‘ */() > 0) {
               int j1 = ax.spr_u2247__u2018_/* $VF was: spr≇‘ */();
               if (l != 0) {
                  j1--;
               }

               if (i1 != 0) {
                  j1--;
               }

               if (j1 > 0) {
                  sprdmbaxxxx = ax;
                  ax.spr_u21A1__u2018_/* $VF was: spr↡‘ */((d1 - d0) / j1);
                  break label249;
               }
            } else {
               if (ax.spr_u25A9__u2026_/* $VF was: spr▩… */() != 0.0) {
                  int l3 = 0;
                  if (l != 0) {
                     l3++;
                  }

                  if (i1 != 0) {
                     l3++;
                  }

                  double d12;
                  double d14 = d12 = d0;

                  while (d14 <= d1) {
                     double d17 = ax.spr_u25A9__u2026_/* $VF was: spr▩… */();
                     l3++;
                     d14 = d12 += d17;
                  }

                  sprdmbaxxxx = ax;
                  ax.spr_u2109__u2026_/* $VF was: spr℉… */(l3);
                  break label249;
               }

               double axxxxxx = spr_u2519__u2102_/* $VF was: spr┙ℂ */(adouble);
               ax.spr_u21A1__u2018_/* $VF was: spr↡‘ */(axxxxxx);
               int k3 = 0;
               if (l != 0) {
                  k3++;
               }

               if (i1 != 0) {
                  k3++;
               }

               double axxxxxxx;
               double d13 = axxxxxxx = d0;

               while (d13 <= d1) {
                  double d16 = ax.spr_u25A9__u2026_/* $VF was: spr▩… */();
                  k3++;
                  d13 = axxxxxxx += d16;
               }

               ax.spr_u2109__u2026_/* $VF was: spr℉… */(k3);
            }

            sprdmbaxxxx = ax;
         }

         sprwvn sprwvnx;
         sprdmba sprdmbaxxx;
         if (sprdmbaxxxx.spr_u2121__u2109_/* $VF was: spr℡℉ */() == sprykba.spr_u00B6_) {
            sprwvnx = a.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u258B__u2103_/* $VF was: spr▋℃ */();
            sprdmbaxxx = ax;
         } else {
            sprwvnx = a.spr_u2026__u3004_/* $VF was: spr…〄 */().spr_u258B__u2103_/* $VF was: spr▋℃ */();
            sprdmbaxxx = ax;
         }

         sprkqba axxxxxx;
         boolean i4 = (axxxxxx = sprdmbaxxx.spr_u2588__u3004_/* $VF was: spr█〄 */()).spr_u2158__u00A7_/* $VF was: spr⅘§ */();
         String s2 = "";
         boolean k1 = false;
         double d15;
         if (!i4) {
            s2 = axxxxxx.spr_u2440__u00AC_/* $VF was: spr⑀¬ */();
            d15 = d0;
         } else {
            s2 = 0 < sprwvnx.size() ? ((sprfnba)sprwvnx.get(0)).spr_u2591__u2026_/* $VF was: spr░… */() : "";
            k1 = 0 < sprwvnx.size() ? ((sprfnba)sprwvnx.get(0)).spr_u257C__u00B6_/* $VF was: spr╼¶ */() : false;
            d15 = d0;
         }

         double d4 = d15;
         double d5 = d4 + ax.spr_u25A9__u2026_/* $VF was: spr▩… */();

         int axxxxxxx;
         for (int l5 = axxxxxxx = 0; l5 < ax.spr_u2247__u2018_/* $VF was: spr≇‘ */(); l5 = axxxxxxx) {
            String s4;
            String s5;
            int i6;
            if (!i4) {
               s4 = sprquba.spr_u2513__u2103_/* $VF was: spr┓℃ */(ax, d4);
               s5 = sprquba.spr_u2513__u2103_/* $VF was: spr┓℃ */(ax, d5);
               i6 = axxxxxxx;
            } else {
               s4 = sprilba.spr_u224B__u2102_/* $VF was: spr≋ℂ */(d4, s2, k1);
               s5 = sprilba.spr_u224B__u2102_/* $VF was: spr≋ℂ */(d5, s2, k1);
               i6 = axxxxxxx;
            }

            String s3;
            if (i6 == 0 && l != 0) {
               if (!i4) {
                  s4 = sprquba.spr_u2513__u2103_/* $VF was: spr┓℃ */(ax, ax.spr_u2247__u2026_/* $VF was: spr≇… */());
               } else {
                  s4 = sprilba.spr_u224B__u2102_/* $VF was: spr≋ℂ */(ax.spr_u2247__u2026_/* $VF was: spr≇… */(), s2, k1);
               }

               s3 = new StringBuilder().insert(0, sproho.spr_u2156__u201C_/* $VF was: spr⅖“ */("[d")).append(s4).toString();
               sprdmbaxxxx = ax;
            } else if (axxxxxxx == ax.spr_u2247__u2018_/* $VF was: spr≇‘ */() - 1 && i1 != 0) {
               if (!i4) {
                  s5 = sprquba.spr_u2513__u2103_/* $VF was: spr┓℃ */(ax, ax.spr_u253E__u2026_/* $VF was: spr┾… */());
               } else {
                  s5 = sprilba.spr_u224B__u2102_/* $VF was: spr≋ℂ */(ax.spr_u253E__u2026_/* $VF was: spr┾… */(), s2, k1);
               }

               s3 = new StringBuilder().insert(0, ">").append(s5).toString();
               sprdmbaxxxx = ax;
            } else {
               label322: {
                  if (axxxxxxx == 0 && l == 0) {
                     s3 = new StringBuilder().insert(0, "[").append(s4).append(",").append(s5).append("]").toString();
                     if ((d5 = (d4 += ax.spr_u25A9__u2026_/* $VF was: spr▩… */()) + ax.spr_u25A9__u2026_/* $VF was: spr▩… */()) > d1 && i1 != 0) {
                        d5 = d1;
                        sprdmbaxxxx = ax;
                        break label322;
                     }
                  } else {
                     s3 = new StringBuilder().insert(0, "(").append(s4).append(",").append(s5).append("]").toString();
                     if ((d5 = (d4 += ax.spr_u25A9__u2026_/* $VF was: spr▩… */()) + ax.spr_u25A9__u2026_/* $VF was: spr▩… */()) > d1 && i1 != 0) {
                        d5 = d1;
                     }
                  }

                  sprdmbaxxxx = ax;
               }
            }

            axxxxxxx++;
            sprdmbaxxxx.spr_u00AC_.add(s3);
         }
      }

      double d6 = -2.1474836E9F;
      Double[] adouble3 = spr_u00A9__u2102_/* $VF was: spr©ℂ */(adouble, ax);
      double d8 = 0.0;

      int i3;
      for (int j6 = i3 = 0; j6 < adouble3.length; j6 = ++i3) {
         if (d6 < adouble3[i3]) {
            d6 = adouble3[i3];
         }

         if (adouble3[i3] >= 0.0) {
            d8 += adouble3[i3];
         }
      }

      if (axx.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
         axx.spr_u2524__u2026_/* $VF was: spr┤… */(d6);
         axx.spr_u322D__u20DF__u2026_/* $VF was: spr㈭⃟… */(true);
      }

      if (axx.spr_u2510__u2026_/* $VF was: spr┐… */()) {
         axx.spr_u201C__u2018_/* $VF was: spr“‘ */(0.0);
         axx.spr_u322D__u20DF__u2026_/* $VF was: spr㈭⃟… */(true);
      }

      if (a.spr_u2583_/* $VF was: spr▃ */() == sprxaba.spr_u2046_ && axxx.spr_u2557__u00AC_/* $VF was: spr╗¬ */()) {
         if (axxx.spr_u244A__u2026_/* $VF was: spr⑊… */()) {
            a.spr_u06E9__u2018_/* $VF was: spr۩‘ */().spr_u2524__u2026_/* $VF was: spr┤… */(1.0);
         }

         if (axxx.spr_u2510__u2026_/* $VF was: spr┐… */()) {
            a.spr_u06E9__u2018_/* $VF was: spr۩‘ */().spr_u201C__u2018_/* $VF was: spr“‘ */(0.0);
         }

         sprqrba.spr_u2550__u2109_/* $VF was: spr═℉ */().clear();
         double[] adouble7 = new double[adouble3.length];
         flag = true;
         double[] adouble4 = adouble7;
         double d11 = 0.0;

         int j3;
         for (int k6 = j3 = 0; k6 < adouble3.length; k6 = j3) {
            d11 += adouble3[j3];
            int i7 = j3;
            double d19 = d11 / d8;
            j3++;
            adouble4[i7] = d19;
         }

         sprqrba.spr_u25A4__u00A7_/* $VF was: spr▤§ */(adouble4);
      }
   }

   public static double spr_u2513__u2102_/* $VF was: spr┓ℂ */(double d0, int i) {
      String[] a;
      if ((a = (d0 + "").split(sprnrj.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\\"))).length > 1) {
         char[] ax = a[1].toCharArray();
         char[] achar1 = a[0].toCharArray();
         String[] astring1;
         if (i == 0) {
            if (ax[i] >= '5') {
               achar1[achar1.length - 1]++;
            }

            astring1 = a;
            a[1] = "";
         } else {
            if (ax[i] >= '5') {
               ax[i - 1]++;
            }

            astring1 = a;
            boolean flag = true;
            a[1] = "." + new String(ax).substring(0, i);
         }

         astring1[0] = new String(achar1);
         return Double.parseDouble(new StringBuilder().insert(0, a[0]).append(a[1]).toString());
      } else {
         return d0;
      }
   }


private static /* synthetic */ double spr_u2519__u2102_(double[] yValues) {
        int a;
        int a2;
        double a3 = 1.0;
        double a4 = 0.0;
        int n = a2 = 0;
        while (n < yValues.length) {
            a4 += yValues[a2++];
            n = a2;
        }
        double a22 = a4 / (double)yValues.length;
        double a5 = 0.0;
        int n2 = a = 0;
        while (n2 < yValues.length) {
            double d = yValues[a] - a22;
            double d2 = yValues[a] - a22;
            a5 += d * d2;
            n2 = ++a;
        }
        double a32 = Math.pow(a5 / (double)yValues.length, 0.5);
        a3 = 3.5 * a32 / Math.pow(yValues.length, 0.3333333432674408);
        double a6 = yValues[yValues.length - 1];
        double a7 = yValues[0];
        double a8 = (a6 - a7) / (double)yValues.length;
        int a9 = 15;
        double a10 = Math.pow(0.1, a9);
        double d = a8;
        while (d / a10 > 1.0) {
            if (--a9 > 0) {
                a10 = Math.pow(0.1, a9);
                d = a8;
                continue;
            }
            if (a9 <= 0) {
                a10 = 1.0;
                d = a8;
                continue;
            }
            a10 = sprtgba.spr_u2513__u2102_(Math.pow(0.1, new Double(a9)), 0);
            d = a8;
        }
        if (++a9 >= 0) {
            a3 = sprtgba.spr_u2513__u2102_(a3 + Math.pow(0.1, a9 + 1), a9);
            return a3;
        }
        a10 = sprtgba.spr_u2513__u2102_(Math.pow(0.1, a9), 0);
        a3 = sprtgba.spr_u2513__u2102_(sprtgba.spr_u2513__u2102_((a3 + 5.0 * Math.pow(0.1, a9 + 1)) / a10, 0) * a10, 0);
        return a3;
    }

private static /* synthetic */ Double[] spr_u2540__u2102_(spruba categoryLabels, sprlmba chart, double[] yValues, sprtyo<String, Double> labelsAndValues) {
        if (labelsAndValues == null) labelsAndValues = new sprtyo<>();
        for (int i = 0; i < categoryLabels.spr_u2593__u00AC_(); i++) {
            sprfnba label = (sprfnba)categoryLabels.spr_u2534_(i);
            String key = sprilba.spr_u224B__u2102_(label.spr_u00A9__u2018_(), label.spr_u2591__u2026_(), label.spr_u257C__u00B6_());
            if (labelsAndValues.spr_u215F__u00AC_(key)) {
                labelsAndValues.spr_u257A__u00AC_(key, labelsAndValues.spr_u2447__u00A9_(key) + yValues[i]);
            } else {
                labelsAndValues.spr_u257A__u00AC_(key, yValues[i]);
            }
        }
        sprtyo<String, Double> positive = new sprtyo<>();
        sprrvja keys = ((spriaka)labelsAndValues.spr_u257C__u00AC_()).spr_u222D__u00AC_();
        while (keys.hasNext()) {
            String key = (String)keys.next();
            Double value = labelsAndValues.spr_u2447__u00A9_(key);
            if (value > 0.0) positive.spr_u257A__u00AC_(key, value);
        }
        Double[] sorted = new Double[positive.size()];
        ((sprpzja)positive.spr_u2551__u00AC_()).spr_u2521__u00AC_(sorted, 0);
        for (int i = 0; i < sorted.length; i++) {
            for (int j = i + 1; j < sorted.length; j++) {
                if (sorted[j].doubleValue() > sorted[i].doubleValue()) {
                    Double swap = sorted[i]; sorted[i] = sorted[j]; sorted[j] = swap;
                }
            }
        }
        return sorted;
    }

private static /* synthetic */ Double[] spr_u00A9__u2102_(double[] yValues, sprdmba categoryAxis) {
        Double[] a;
        block31: {
            int a2;
            double a3;
            block29: {
                spruba a4;
                block30: {
                    int a5;
                    sprdmba sprdmba2;
                    a = new Double[categoryAxis.spr_u00AC_.size()];
                    if (!categoryAxis.spr_u2122__u3004_()) break block29;
                    if (categoryAxis.spr_u2121__u2109_() == sprykba.spr_u00B6_) {
                        sprdmba sprdmba3 = categoryAxis;
                        sprdmba2 = sprdmba3;
                        a4 = sprdmba3.spr_u252C__u2103_().spr_u2026__u3004_().spr_u257C__u00A7_();
                    } else {
                        sprdmba sprdmba4 = categoryAxis;
                        sprdmba2 = sprdmba4;
                        a4 = sprdmba4.spr_u252C__u2103_().spr_u2026__u3004_().spr_u25A9__u00B6_();
                    }
                    if (sprdmba2.spr_u252C__u2103_().spr_u2583_() != sprxaba.spr_u2447_) break block30;
                    int a6 = 0;
                    double a7 = 0.0;
                    int n = a5 = 0;
                    while (n < categoryAxis.spr_u00AC_.size()) {
                        int a8;
                        int n2 = a8 = 0;
                        while (n2 < a4.spr_u2593__u00AC_()) {
                            sprfnba a9 = (sprfnba)a4.spr_u2534_(a8);
                            String a10 = sprilba.spr_u224B__u2102_(a9.spr_u00A9__u2018_(), a9.spr_u2591__u2026_(), a9.spr_u257C__u00B6_());
                            if (a10 == null && categoryAxis.spr_u00AC_.get(a5) == null || (String)categoryAxis.spr_u00AC_.get(a5) == a10) {
                                a7 += yValues[a8];
                            }
                            n2 = ++a8;
                        }
                        if (a7 >= 0.0) {
                            ++a6;
                        }
                        a[a5++] = a7;
                        a7 = 0.0;
                        n = a5;
                    }
                    if (a.length > a6) {
                        int a11;
                        a5 = 0;
                        Double[] a12 = new Double[a6];
                        int n3 = a11 = 0;
                        while (n3 < a.length) {
                            if (a[a11] < 0.0) {
                                categoryAxis.spr_u00AC_.removeAt(a5--);
                            } else {
                                a12[a5++] = a[a11];
                            }
                            n3 = ++a11;
                        }
                        a = a12;
                    }
                    break block31;
                }
                if (categoryAxis.spr_u252C__u2103_().spr_u2583_() != sprxaba.spr_u2046_) break block31;
                a = sprtgba.spr_u2540__u2102_(a4, categoryAxis.spr_u252C__u2103_(), yValues, null);
                break block31;
            }
            double a13 = yValues[yValues.length - 1];
            double a14 = a3 = yValues[0];
            boolean a15 = false;
            if (categoryAxis.spr_u2247__u2026_() != -1.7976931348623157E308 && categoryAxis.spr_u2247__u2026_() > a3 && categoryAxis.spr_u2247__u2026_() <= a13) {
                a15 = true;
                a14 = categoryAxis.spr_u2247__u2026_();
            }
            double a16 = a13;
            boolean a17 = false;
            if (categoryAxis.spr_u253E__u2026_() != Double.MAX_VALUE && categoryAxis.spr_u253E__u2026_() >= a3 && categoryAxis.spr_u253E__u2026_() < a13) {
                a17 = true;
                a16 = categoryAxis.spr_u253E__u2026_();
            }
            double a18 = a14;
            double a19 = a18 + categoryAxis.spr_u25A9__u2026_();
            int n = a2 = 0;
            while (n < categoryAxis.spr_u2247__u2018_()) {
                int a20;
                int a21 = 0;
                if (a2 == 0 && a15) {
                    int n4 = a20 = 0;
                    while (n4 < yValues.length) {
                        if (yValues[a20] <= a14) {
                            ++a21;
                        }
                        n4 = ++a20;
                    }
                    a[a2] = new Double(a21);
                } else if (a2 == categoryAxis.spr_u2247__u2018_() - 1 && a17) {
                    int n5 = a20 = 0;
                    while (n5 < yValues.length) {
                        if (yValues[a20] > a16) {
                            ++a21;
                        }
                        n5 = ++a20;
                    }
                    a[a2] = new Double(a21);
                } else if (a2 == 0 && !a15) {
                    double d;
                    int n6 = a20 = 0;
                    while (n6 < yValues.length) {
                        if (yValues[a20] >= a18 && yValues[a20] <= a19) {
                            ++a21;
                        }
                        n6 = ++a20;
                    }
                    a[a2] = new Double(a21);
                    a18 += categoryAxis.spr_u25A9__u2026_();
                    a19 += categoryAxis.spr_u25A9__u2026_();
                    if (a19 > a16 && a17) {
                        a19 = a16;
                    }
                } else {
                    double d;
                    int n7 = a20 = 0;
                    while (n7 < yValues.length) {
                        if (yValues[a20] > a18 && yValues[a20] <= a19) {
                            ++a21;
                        }
                        n7 = ++a20;
                    }
                    a[a2] = new Double(a21);
                    a18 += categoryAxis.spr_u25A9__u2026_();
                    a19 += categoryAxis.spr_u25A9__u2026_();
                    if (a19 > a16 && a17) {
                        a19 = a16;
                    }
                }
                n = ++a2;
            }
        }
        return a;
    }
}
