package com.spire.presentation.packages;





import com.spire.presentation.packages.spralba;

import com.spire.presentation.packages.sprbgo;

import com.spire.presentation.packages.sprdmba;

import com.spire.presentation.packages.spregba;

import com.spire.presentation.packages.sprfnba;

import com.spire.presentation.packages.sprfoha;

import com.spire.presentation.packages.sprgeja;

import com.spire.presentation.packages.sprgtja;

import com.spire.presentation.packages.spricja;

import com.spire.presentation.packages.sprlfja;

import com.spire.presentation.packages.sprlmba;

import com.spire.presentation.packages.sprloba;

import com.spire.presentation.packages.sprmqja;

import com.spire.presentation.packages.sprnka;

import com.spire.presentation.packages.sproaba;

import com.spire.presentation.packages.sprovja;

import com.spire.presentation.packages.sprozaa;

import com.spire.presentation.packages.sprpeja;

import com.spire.presentation.packages.sprpgja;

import com.spire.presentation.packages.sprphja;

import com.spire.presentation.packages.sprpiba;

import com.spire.presentation.packages.sprpkja;

import com.spire.presentation.packages.sprqrba;

import com.spire.presentation.packages.sprraia;

import com.spire.presentation.packages.sprreha;

import com.spire.presentation.packages.sprrgga;

import com.spire.presentation.packages.sprrtba;

import com.spire.presentation.packages.sprsuja;

import com.spire.presentation.packages.sprumba;

import com.spire.presentation.packages.sprvuba;

import com.spire.presentation.packages.sprvz;

import com.spire.presentation.packages.sprwvn;

import com.spire.presentation.packages.sprxaa;

import com.spire.presentation.packages.sprxaba;

import com.spire.presentation.packages.sprxija;

import com.spire.presentation.packages.sprxmba;

import com.spire.presentation.packages.spryaba;

import java.text.NumberFormat;



public final class sprtkba {

   public static int spr_u2020_ = 10;

   public static float spr_u2026_ = 0.5F;

   public static int spr_u203C_ = 80;

   public static int spr_u201D_ = 4;

   public static int spr_u2031_ = 5;



   public static double spr_u2510__u2102_/* $VF was: spr┐ℂ */(double d0, double d1) {

      int i = spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(d0);

      int j = spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(d1);

      int k = i > j ? i : j;

      return sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d0 - d1, k);

   }



   public static int spr_u2449__u2102_/* $VF was: spr⑉ℂ */(double... adouble) {

      int i = 0;



      int a;

      for (int l = a = 0; l < adouble.length; l = ++a) {

         int ax;

         if ((ax = spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(adouble[a])) > i) {

            i = ax;

         }

      }



      return i;

   }



   public static boolean spr_u252F__u2102_/* $VF was: spr┯ℂ */(double[] adouble, double[] adouble1, sprvz sprvz, int i, int j, double d0, double d1) {

      adouble1[0] = 0.0;

      if (adouble[0] >= 0.0) {

         if (adouble[0] > 0.0 && d0 <= 0.0 || adouble[0] == 0.0 && d0 < 0.0) {

            adouble[0] = 0.0;

            adouble1[0] = 0.0;

            return false;

         }



         int a;

         for (int j1 = a = 0; j1 < i; j1 = ++a) {

            sprloba ax;

            double axx;

            if ((ax = ((sprqrba)sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(j)) != null

               && (axx = ax.spr_u215F__u2026_/* $VF was: spr⅟… */()) >= 0.0) {

               if (!(adouble1[0] + axx <= d0)) {

                  adouble1[0] = d0;

                  adouble[0] = 0.0;

                  return false;

               }



               adouble1[0] += axx;

            }

         }



         if (adouble[0] + adouble1[0] <= d0) {

            adouble1[0] += adouble[0];

         } else {

            adouble[0] = d0 - adouble1[0];

            adouble1[0] = d0;

         }

      } else {

         if (adouble[0] < 0.0 && d1 >= 0.0 || adouble[0] == 0.0 && d1 > 0.0) {

            adouble[0] = 0.0;

            adouble1[0] = 0.0;

            return false;

         }



         int l;

         for (int i1 = l = 0; i1 < i; i1 = ++l) {

            sprloba sprloba;

            double d3;

            if ((sprloba = ((sprqrba)sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(l)).spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(j)) != null

               && (d3 = sprloba.spr_u215F__u2026_/* $VF was: spr⅟… */()) < 0.0) {

               if (!(adouble1[0] + d3 >= d1)) {

                  adouble1[0] = d1;

                  adouble[0] = 0.0;

                  return false;

               }



               adouble1[0] += d3;

            }

         }



         if (adouble[0] + adouble1[0] >= d1) {

            adouble1[0] += adouble[0];

         } else {

            adouble[0] = d1 - adouble1[0];

            adouble1[0] = d1;

         }

      }



      return true;

   }



   public static void spr_u250F__u2102_/* $VF was: spr┏ℂ */(sprpeja[] asprpeja) {

      if (asprpeja[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() > asprpeja[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {

         asprpeja[0]

            .spr_u253E__u2122_/* $VF was: spr┾™ */(

               asprpeja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + (asprpeja[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() - asprpeja[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) / 2

            );

         asprpeja[0].spr_u2504__u00A7_/* $VF was: spr┄§ */(asprpeja[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());

      } else {

         if (asprpeja[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > asprpeja[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {

            asprpeja[0]

               .spr_u2122__u00A7_/* $VF was: spr™§ */(asprpeja[0].spr_u3181_() + (asprpeja[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - asprpeja[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */()) / 2);

            asprpeja[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(asprpeja[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */());

         }

      }

   }



   public static void spr_u253F__u2102_(com.spire.presentation.packages.sprlmba arg0) {
      com.spire.presentation.packages.sprumba recoveredValue0 = ((com.spire.presentation.packages.sprlmba)(arg0)).spr_u2026__u3004_();
      com.spire.presentation.packages.sprumba recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue2);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprumba)(recoveredValue1)).spr_u2593__u00AC_();
         if (recoveredValue4 >= recoveredValue6) {
            return;
         } else {
            com.spire.presentation.packages.sprqrba recoveredValue7 = ((com.spire.presentation.packages.sprumba)(recoveredValue1)).spr_u2519__u2109_((int)(recoveredValue3));
            com.spire.presentation.packages.sprqrba recoveredValue8 = recoveredValue7;
            com.spire.presentation.packages.sprvuba recoveredValue9 = ((com.spire.presentation.packages.sprqrba)(recoveredValue7)).spr_u2550__u2109_();
            com.spire.presentation.packages.sprvuba recoveredValue10 = recoveredValue9;
            int recoveredValue11 = 0;
            int recoveredValue12 = 0;
            int recoveredValue13 = (int)(recoveredValue11);
            int recoveredValue14 = (int)(recoveredValue12);
            int recoveredValue15 = (int)(0);
            looprecoveredValue16: while (true) {
               int recoveredValue17 = ((com.spire.presentation.packages.sprvuba)(recoveredValue10)).spr_u2593__u00AC_();
               if (recoveredValue15 >= recoveredValue17) {
                  int recoveredValue18 = recoveredValue3 + (1);
                  int recoveredValue19 = (int)(recoveredValue18);
                  int recoveredValue20 = (int)(recoveredValue18);
                  recoveredValue3 = recoveredValue19;
                  recoveredValue4 = recoveredValue20;
                  continue looprecoveredValue5;
               } else {
                  com.spire.presentation.packages.sprpiba recoveredValue21 = ((com.spire.presentation.packages.sprqrba)(recoveredValue8)).spr_u2517__u2103_();
                  com.spire.presentation.packages.sprpiba recoveredValue22 = com.spire.presentation.packages.sprpiba.spr_u201D_;
                  if (((java.lang.Object)(recoveredValue21)) != ((java.lang.Object)(recoveredValue22))) {
                     com.spire.presentation.packages.sprdmba recoveredValue23 = ((com.spire.presentation.packages.sprlmba)(arg0)).spr_u222B__u3004_();
                     com.spire.presentation.packages.sproaba recoveredValue24 = ((com.spire.presentation.packages.sprdmba)(recoveredValue23)).spr_u25A5__u2026_();
                     com.spire.presentation.packages.sproaba recoveredValue25 = com.spire.presentation.packages.sproaba.spr_u2031_;
                     if (((java.lang.Object)(recoveredValue24)) != ((java.lang.Object)(recoveredValue25))) {
                        int recoveredValue26 = recoveredValue13 + (1);
                        int recoveredValue27 = recoveredValue14 + (1);
                        int recoveredValue28 = (int)(recoveredValue26);
                        int recoveredValue29 = (int)(recoveredValue27);
                        int recoveredValue30 = (int)(recoveredValue27);
                        recoveredValue13 = recoveredValue28;
                        recoveredValue14 = recoveredValue29;
                        recoveredValue15 = recoveredValue30;
                        continue looprecoveredValue16;
                     } else {
                        int[] recoveredValue31 = new int[1];
                        recoveredValue31[0] = recoveredValue14;
                        int[] recoveredValue32 = recoveredValue31;
                        com.spire.presentation.packages.sprdmba recoveredValue33 = ((com.spire.presentation.packages.sprlmba)(arg0)).spr_u222B__u3004_();
                        com.spire.presentation.packages.sprumba recoveredValue34 = ((com.spire.presentation.packages.sprlmba)(arg0)).spr_u2026__u3004_();
                        com.spire.presentation.packages.sprwvn recoveredValue35 = ((com.spire.presentation.packages.sprumba)(recoveredValue34)).spr_u203B__u2109_();
                        com.spire.presentation.packages.sprtkba.spr_u258A__u322F__u20E0_((com.spire.presentation.packages.sprdmba)(recoveredValue33), (com.spire.presentation.packages.sprwvn)(recoveredValue35), (com.spire.presentation.packages.sprumba)(recoveredValue1), (int[])(recoveredValue32), (com.spire.presentation.packages.sprvuba)(recoveredValue10), (int)(recoveredValue13));
                        int recoveredValue36 = recoveredValue31[0];
                        int recoveredValue37 = recoveredValue36;
                        int recoveredValue38 = recoveredValue13 + (1);
                        int recoveredValue39 = recoveredValue37 + (1);
                        int recoveredValue40 = (int)(recoveredValue38);
                        int recoveredValue41 = (int)(recoveredValue39);
                        int recoveredValue42 = (int)(recoveredValue39);
                        recoveredValue13 = recoveredValue40;
                        recoveredValue14 = recoveredValue41;
                        recoveredValue15 = recoveredValue42;
                        continue looprecoveredValue16;
                     }
                  } else {
                     com.spire.presentation.packages.sprdmba recoveredValue43 = ((com.spire.presentation.packages.sprlmba)(arg0)).spr_u2247__u3004_();
                     com.spire.presentation.packages.sproaba recoveredValue44 = ((com.spire.presentation.packages.sprdmba)(recoveredValue43)).spr_u25A5__u2026_();
                     com.spire.presentation.packages.sproaba recoveredValue45 = com.spire.presentation.packages.sproaba.spr_u2031_;
                     if (((java.lang.Object)(recoveredValue44)) != ((java.lang.Object)(recoveredValue45))) {
                        int recoveredValue46 = recoveredValue13 + (1);
                        int recoveredValue47 = recoveredValue14 + (1);
                        int recoveredValue48 = (int)(recoveredValue46);
                        int recoveredValue49 = (int)(recoveredValue47);
                        int recoveredValue50 = (int)(recoveredValue47);
                        recoveredValue13 = recoveredValue48;
                        recoveredValue14 = recoveredValue49;
                        recoveredValue15 = recoveredValue50;
                        continue looprecoveredValue16;
                     } else {
                        int[] recoveredValue51 = new int[1];
                        recoveredValue51[0] = recoveredValue14;
                        int[] recoveredValue52 = recoveredValue51;
                        com.spire.presentation.packages.sprdmba recoveredValue53 = ((com.spire.presentation.packages.sprlmba)(arg0)).spr_u2247__u3004_();
                        com.spire.presentation.packages.sprumba recoveredValue54 = ((com.spire.presentation.packages.sprlmba)(arg0)).spr_u2026__u3004_();
                        com.spire.presentation.packages.sprwvn recoveredValue55 = ((com.spire.presentation.packages.sprumba)(recoveredValue54)).spr_u258B__u2103_();
                        com.spire.presentation.packages.sprtkba.spr_u258A__u322F__u20E0_((com.spire.presentation.packages.sprdmba)(recoveredValue53), (com.spire.presentation.packages.sprwvn)(recoveredValue55), (com.spire.presentation.packages.sprumba)(recoveredValue1), (int[])(recoveredValue52), (com.spire.presentation.packages.sprvuba)(recoveredValue10), (int)(recoveredValue13));
                        int recoveredValue56 = recoveredValue51[0];
                        int recoveredValue57 = recoveredValue56;
                        int recoveredValue58 = recoveredValue13 + (1);
                        int recoveredValue59 = recoveredValue57 + (1);
                        int recoveredValue60 = (int)(recoveredValue58);
                        int recoveredValue61 = (int)(recoveredValue59);
                        int recoveredValue62 = (int)(recoveredValue59);
                        recoveredValue13 = recoveredValue60;
                        recoveredValue14 = recoveredValue61;
                        recoveredValue15 = recoveredValue62;
                        continue looprecoveredValue16;
                     }
                  }
               }
            }
         }
      }
   }



   public static double spr_u2582__u322F__u20E0_/* $VF was: spr▂㈯⃠ */(sprvz sprvz, int i) {

      double d0 = 0.0;



      int a;

      for (int k = a = 0; k < sprvz.size(); k = ++a) {

         sprloba ax;

         if ((ax = ((sprqrba)sprvz.spr_u232C__u00A9_/* $VF was: spr⌬© */(a)).spr_u2550__u2109_/* $VF was: spr═℉ */().spr_u258A__u2109_/* $VF was: spr▊℉ */(i)) != null) {

            double d1 = ax.spr_u215F__u2026_/* $VF was: spr⅟… */();

            d0 += Math.abs(d1);

         }

      }



      return d0;

   }



   public static sprphja spr_u2585__u322B__u20E1_/* $VF was: spr▅㈫⃡ */(sprphja sprphja) {

      return new sprphja(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());

   }



   public static boolean spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(sprpeja sprpeja) {

      return sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() <= 0 || sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() <= 0;

   }



   public static int spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(double d0) {

      int i = sprpkja.spr_u2103__u2022__uFEFF__u2014_/* $VF was: spr℃•﻿— */(sprxija.spr_u2122__u232C__uFEFF__u2014_/* $VF was: spr™⌬﻿— */().spr_u233C__u232C__uFEFF__u2014_/* $VF was: spr⌼⌬﻿— */());

      int j = 1;

      String s = "";

      NumberFormat a = NumberFormat.getInstance();

      a.setMaximumFractionDigits(8);

      String ax;

      String s2 = ax = a.format(d0);

      int axx = s2.indexOf(sprbgo.spr_u2156__u201C_/* $VF was: spr⅖“ */("|"));

      int l = s2.indexOf("e");

      if (axx > 0 || l > 0) {

         String[] astring;

         if ((axx > 0 ? (astring = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(ax, 'E')) : (astring = sprraia.spr_u224C__u201D_/* $VF was: spr≌” */(ax, 'e')))[0].charAt(0) == '-') {

            astring[0] = astring[0].substring(1);

         }



         int axxx = astring[0].indexOf(i);

         int j1 = Math.abs(sprpkja.spr_u244A__u06E9__uFEFF__u2014_/* $VF was: spr⑊۩﻿— */(astring[1]));

         if (axxx > 0) {

            s = new StringBuilder().insert(0, astring[0].substring(0, 0 + axxx)).append(astring[0].substring(axxx + 1)).toString();

            if (astring[1].charAt(0) != '-') {

               for (int j3 = j1; j3 > 0; j3 = j1) {

                  StringBuilder stringbuilder3 = new StringBuilder().insert(0, s);

                  j1--;

                  s = stringbuilder3.append("0").toString();

               }

            } else {

               int j2;

               if ((j2 = j1 - (axxx - 1)) <= 0) {

                  if (j2 < 0) {

                     s = new StringBuilder().insert(0, s.substring(0, 0 + axxx + j2)).append((char)i).append(s.substring(axxx + j2)).toString();

                  }

               } else {

                  for (int i3 = j2; i3 > 0; i3 = j2) {

                     StringBuilder stringbuilder2 = new StringBuilder().insert(0, "0");

                     j2--;

                     s = stringbuilder2.append(s).toString();

                  }



                  s = new StringBuilder().insert(0, Character.toString(s.charAt(0))).append((char)i).append(s.substring(1)).toString();

               }

            }

         } else {

            s = astring[0];

            if (astring[1].charAt(0) != '-') {

               for (int l2 = j1; l2 > 0; l2 = j1) {

                  StringBuilder stringbuilder1 = new StringBuilder().insert(0, s);

                  j1--;

                  s = stringbuilder1.append("0").toString();

               }

            } else {

               int axxxx;

               if ((axxxx = j1 - (s.length() - 1)) <= 0) {

                  if (axxxx < 0) {

                     s = new StringBuilder()

                        .insert(0, s.substring(0, 0 + s.length() + axxxx))

                        .append((char)i)

                        .append(s.substring(s.length() + axxxx))

                        .toString();

                  }

               } else {

                  for (int k2 = axxxx; k2 > 0; k2 = axxxx) {

                     StringBuilder stringbuilder = new StringBuilder().insert(0, "0");

                     axxxx--;

                     s = stringbuilder.append(s).toString();

                  }



                  s = new StringBuilder().insert(0, Character.toString(s.charAt(0))).append((char)i).append(s.substring(1)).toString();

               }

            }

         }



         ax = s;

      }



      int l1;

      if ((l1 = ax.indexOf(i, 0)) > 0) {

         int i2;

         for (int k3 = i2 = l1 + 1; k3 < ax.length(); j++) {

            k3 = ++i2;

         }

      }



      return j > 15 ? 15 : j;

   }



   public static void spr_u2556__u322F__u20E0_/* $VF was: spr╖㈯⃠ */(sprpeja[] asprpeja) {

      if (asprpeja[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */() < 0) {

         asprpeja[0].spr_u2504__u00A7_/* $VF was: spr┄§ */(0);

      }



      if (asprpeja[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() < 0) {

         asprpeja[0].spr_u2519__u00A7_/* $VF was: spr┙§ */(0);

      }

   }



   public static boolean spr_u257F__u322F__u20E0_/* $VF was: spr╿㈯⃠ */(sprsuja[] asprsuja) {

      return true;

   }



   public static void spr_u203C__u322B__u20E1_/* $VF was: spr‼㈫⃡ */(sprxaa sprxaa, sprrtba sprrtba, sprxaba sprxaba, sprpeja sprpeja) {

      if (!spr_u2155__u322F__u20E0_/* $VF was: spr⅕㈯⃠ */(sprpeja)) {

         if (sprrtba != null) {

            int a;

            for (int j = a = 0; j < sprrtba.spr_u2026_.size(); j = ++a) {

               spralba spralba = (spralba)sprrtba.spr_u2026_.spr_u232C__u00A9_/* $VF was: spr⌬© */(a);

               sprsuja ax = spralba.spr_u2031_;

               float axx = spralba.spr_u201D_;

               float f5 = spralba.spr_u203C_;

               if (!ax.spr_u250A__u2013_/* $VF was: spr┊– */() && sprrtba.spr_u3020__u2026_/* $VF was: spr〠… */() != spryaba.spr_u2020_) {

                  byte axxx = 3;

                  boolean axxxx = sprrtba.spr_u2023__u2018_/* $VF was: spr‣‘ */();
                  if (sprxmba.spr_u2154__u322B__u20E1_/* $VF was: spr⅔㈫⃡ */(sprxaba)) {

                     axxxx = false;

                  }



                  float axxxxx = ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();

                  float f1 = ax.spr_u3181_();

                  if (axxxx) {

                     if (!(axxxxx < sprpeja.spr_u2580__u2509_/* $VF was: spr▀┉ */()) && !(axxxxx > sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */())) {

                        if (f1 < sprpeja.spr_u250E__u250A_/* $VF was: spr┎┊ */()) {

                           f1 = sprpeja.spr_u250E__u250A_/* $VF was: spr┎┊ */();

                        }



                        if (f1 > sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */()) {

                           f1 = sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */();

                        }



                        if (sprrtba.spr_u3020__u2026_/* $VF was: spr〠… */() == spryaba.spr_u2031_ || sprrtba.spr_u3020__u2026_/* $VF was: spr〠… */() == spryaba.spr_u201C_) {

                           float axxxxxx = ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();

                           float axxxxxxx;

                           if ((axxxxxxx = ax.spr_u3181_() - f5) < sprpeja.spr_u250E__u250A_/* $VF was: spr┎┊ */()) {

                              axxxxxxx = sprpeja.spr_u250E__u250A_/* $VF was: spr┎┊ */();

                           }



                           if (axxxxxxx > sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */()) {

                              axxxxxxx = sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */();

                           }



                           if (f5 != 0.0F) {

                              sprrtba.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2158__u2109_/* $VF was: spr⅘℉ */(axxxxx, f1, axxxxxx, axxxxxxx);

                           }



                           if (sprrtba.spr_u2504__u00B6_/* $VF was: spr┄¶ */()

                              && ax.spr_u3181_() - f5 >= sprpeja.spr_u250E__u250A_/* $VF was: spr┎┊ */()

                              && ax.spr_u3181_() - f5 <= sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */()) {

                              sprrtba.spr_u251C__u2109_/* $VF was: spr├℉ */()

                                 .spr_u2158__u2109_/* $VF was: spr⅘℉ */(

                                    ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axxx, ax.spr_u3181_() - f5, ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxx, ax.spr_u3181_() - f5

                                 );

                           }

                        }



                        if (sprrtba.spr_u3020__u2026_/* $VF was: spr〠… */() == spryaba.spr_u2031_ || sprrtba.spr_u3020__u2026_/* $VF was: spr〠… */() == spryaba.spr_u2018_) {

                           float f6 = ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();

                           float f9;

                           if ((f9 = ax.spr_u3181_() + axx) < sprpeja.spr_u250E__u250A_/* $VF was: spr┎┊ */()) {

                              f9 = sprpeja.spr_u250E__u250A_/* $VF was: spr┎┊ */();

                           }



                           if (f9 > sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */()) {

                              f9 = sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */();

                           }



                           if (axx != 0.0F) {

                              sprrtba.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2158__u2109_/* $VF was: spr⅘℉ */(axxxxx, f1, f6, f9);

                           }



                           if (sprrtba.spr_u2504__u00B6_/* $VF was: spr┄¶ */()

                              && ax.spr_u3181_() + axx >= sprpeja.spr_u250E__u250A_/* $VF was: spr┎┊ */()

                              && ax.spr_u3181_() + axx <= sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */()) {

                              sprrtba.spr_u251C__u2109_/* $VF was: spr├℉ */()

                                 .spr_u2158__u2109_/* $VF was: spr⅘℉ */(

                                    ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axxx, ax.spr_u3181_() + axx, ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + axxx, ax.spr_u3181_() + axx

                                 );

                           }

                        }

                     }

                  } else {

                     if (axxxxx < sprpeja.spr_u2580__u2509_/* $VF was: spr▀┉ */()) {

                        axxxxx = sprpeja.spr_u2580__u2509_/* $VF was: spr▀┉ */();

                     }



                     if (axxxxx > sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */()) {

                        axxxxx = sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */();

                     }



                     if (!(f1 < sprpeja.spr_u250E__u250A_/* $VF was: spr┎┊ */()) && !(f1 > sprpeja.spr_u2518__u250A_/* $VF was: spr┘┊ */())) {

                        if (sprrtba.spr_u3020__u2026_/* $VF was: spr〠… */() == spryaba.spr_u2031_ || sprrtba.spr_u3020__u2026_/* $VF was: spr〠… */() == spryaba.spr_u201C_) {

                           float f7 = ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f5;

                           float f10 = ax.spr_u3181_();

                           if (f7 < sprpeja.spr_u2580__u2509_/* $VF was: spr▀┉ */()) {

                              f7 = sprpeja.spr_u2580__u2509_/* $VF was: spr▀┉ */();

                           }



                           if (f7 > sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */()) {

                              f7 = sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */();

                           }



                           if (f5 != 0.0F) {

                              sprrtba.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2158__u2109_/* $VF was: spr⅘℉ */(axxxxx, f1, f7, f10);

                           }



                           if (sprrtba.spr_u2504__u00B6_/* $VF was: spr┄¶ */()

                              && ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f5 >= sprpeja.spr_u2580__u2509_/* $VF was: spr▀┉ */()

                              && ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f5 <= sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */()) {

                              sprrtba.spr_u251C__u2109_/* $VF was: spr├℉ */()

                                 .spr_u2158__u2109_/* $VF was: spr⅘℉ */(

                                    ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f5, ax.spr_u3181_() - axxx, ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + f5, ax.spr_u3181_() + axxx

                                 );

                           }

                        }



                        if (sprrtba.spr_u3020__u2026_/* $VF was: spr〠… */() == spryaba.spr_u2031_ || sprrtba.spr_u3020__u2026_/* $VF was: spr〠… */() == spryaba.spr_u2018_) {

                           float f8 = ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axx;

                           float f11 = ax.spr_u3181_();

                           if (f8 < sprpeja.spr_u2580__u2509_/* $VF was: spr▀┉ */()) {

                              f8 = sprpeja.spr_u2580__u2509_/* $VF was: spr▀┉ */();

                           }



                           if (f8 > sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */()) {

                              f8 = sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */();

                           }



                           if (axx != 0.0F) {

                              sprrtba.spr_u251C__u2109_/* $VF was: spr├℉ */().spr_u2158__u2109_/* $VF was: spr⅘℉ */(axxxxx, f1, f8, f11);

                           }



                           if (sprrtba.spr_u2504__u00B6_/* $VF was: spr┄¶ */()

                              && ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axx >= sprpeja.spr_u2580__u2509_/* $VF was: spr▀┉ */()

                              && ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axx <= sprpeja.spr_u2109__u2513_/* $VF was: spr℉┓ */()) {

                              sprrtba.spr_u251C__u2109_/* $VF was: spr├℉ */()

                                 .spr_u2158__u2109_/* $VF was: spr⅘℉ */(

                                    ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axx, ax.spr_u3181_() - axxx, ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - axx, ax.spr_u3181_() + axxx

                                 );

                           }

                        }

                     }

                  }

               }

            }

         }

      }

   }



   public static float spr_u251D__u322B__u20E1_/* $VF was: spr┝㈫⃡ */(sprlmba sprlmba, boolean i) {

      float f;

      float f1;

      label20: {

         sprphja sprphja = new sprphja(480.0F, 288.0F);

         f = 250.0F;

         if (i) {

            if (sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() > sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {

               f1 = f -= (sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) / sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * 100.0F;

               break label20;

            }

         } else if (sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {

            f -= (sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) / sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * 100.0F;

         }



         f1 = f;

      }



      if (f1 < 100.0F) {

         f = 100.0F;

      }



      return f;

   }



   public static void spr_u2520__u322B__u20E1_/* $VF was: spr┠㈫⃡ */(sprdmba sprdmba, sprwvn sprwvn, sprumba sprumba) {

      if (sprdmba.spr_u25A5__u2026_/* $VF was: spr▥… */() == sproaba.spr_u2031_) {

         if (sprwvn.size() > 0) {

            if (sprumba.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {

               if (!sprdmba.spr_u244A__u2026_/* $VF was: spr⑊… */() || !sprdmba.spr_u2510__u2026_/* $VF was: spr┐… */()) {

                  int a;

                  for (int k = a = 0; k < sprwvn.size(); k = ++a) {

                     double d0 = sprxmba.spr_u2505__u2102_/* $VF was: spr┅ℂ */(

                        ((sprfnba)sprwvn.get(a)).spr_u00A9__u2018_/* $VF was: spr©‘ */(), sprdmba.spr_u252C__u2103_/* $VF was: spr┬℃ */().spr_u2503__u2026_/* $VF was: spr┃… */()

                     );

                     if (!sprdmba.spr_u244A__u2026_/* $VF was: spr⑊… */() && d0 > sprdmba.spr_u2510__u00A9_/* $VF was: spr┐© */()) {

                        int l = a--;

                        spr_u2556__u2102_/* $VF was: spr╖ℂ */(sprumba, l);

                        sprwvn.remove(l);

                     }



                     if (!sprdmba.spr_u2510__u2026_/* $VF was: spr┐… */() && d0 < sprdmba.spr_u2551__u00A9_/* $VF was: spr║© */()) {

                        int j = a--;

                        spr_u2556__u2102_/* $VF was: spr╖ℂ */(sprumba, j);

                        sprwvn.remove(j);

                     }

                  }

               }

            }

         }

      }

   }



   public static sprphja spr_u25A9__u322B__u20E1_/* $VF was: spr▩㈫⃡ */(sprlfja sprlfja) {

      return new sprphja(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());

   }



   public static sprgtja spr_u257D__u322B__u20E1_/* $VF was: spr╽㈫⃡ */(double d0, boolean i) {

      if (d0 > 2958465.99) {

         return sprgtja.spr_u250C_;

      }



      if (i) {

         d0 += 1462.0;

      }



      if (d0 < 60.0) {

         d0++;

      }



      return sprgtja.spr_u2551__u2440__uFEFF__u2014_/* $VF was: spr║⑀﻿— */(d0);

   }



   public static void spr_u252F__u322B__u20E1_/* $VF was: spr┯㈫⃡ */(sprxaa sprxaa, float f, float f1, sprmqja sprmqja, int i) {

      sprxaa.spr_u251A__u00B6_/* $VF was: spr┚¶ */(new sprpgja(sprmqja), f - i / 2, f1 - i / 2, i, i);

   }



   public static sprsuja[] spr_u3180__u322F__u20E0_/* $VF was: sprㆀ㈯⃠ */(sprwvn sprwvn) {

      int a;

      for (int i1 = a = 0; i1 < sprwvn.size(); i1 = ++a) {

         if (sprwvn.get(a) == null) {

            sprwvn.remove(a--);

         }

      }



      sprsuja[] asprsuja1 = new sprsuja[sprwvn.size()];

      boolean flag = true;

      sprsuja[] asprsuja = asprsuja1;

      int k = 0;

      spregba.spr_u258E__u322B__u20E1_/* $VF was: spr▎㈫⃡ */(asprsuja);



      for (int ax = 0; k < sprwvn.size(); k = ax) {

         int l = ax;

         sprsuja sprsuja = (sprsuja)sprwvn.get(ax);

         ax++;

         asprsuja[l] = sprsuja;

      }



      return asprsuja;

   }



   public static sprlfja spr_u2533__u322F__u20E0_/* $VF was: spr┳㈯⃠ */(sprlfja sprlfja) {

      return new sprlfja(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());

   }



   public static boolean spr_u250E__u322B__u20E1_/* $VF was: spr┎㈫⃡ */(double[] adouble, double[] adouble1, sprvz sprvz, int i, int j, sprdmba sprdmba, double d0) {

      double a = sprdmba.spr_u2510__u00A9_/* $VF was: spr┐© */() * d0 / 100.0;

      double ax = sprdmba.spr_u2551__u00A9_/* $VF was: spr║© */() * d0 / 100.0;

      return spr_u252F__u2102_/* $VF was: spr┯ℂ */(adouble, adouble1, sprvz, i, j, a, ax);

   }



   public static sprpeja spr_u2585__u322F__u20E0_/* $VF was: spr▅㈯⃠ */(sprpeja sprpeja) {

      return new sprpeja(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());

   }



   public static sprgeja spr_u2156__u322F__u20E0_/* $VF was: spr⅖㈯⃠ */(sprgeja sprgeja) {

      return new sprgeja(sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprgeja.spr_u3181_(), sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());

   }



      public static void spr_u2554__u322F__u20E0_(com.spire.presentation.packages.sprdmba arg0, com.spire.presentation.packages.sprdmba arg1, com.spire.presentation.packages.sprumba arg2, com.spire.presentation.packages.sprqrba arg3) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprqrba)(arg3)).spr_u224C__u2109_();
      if ((recoveredValue0 ? 1 : 0) != 0) {
         return;
      } else {
         boolean recoveredValue1 = ((com.spire.presentation.packages.sprqrba)(arg3)).spr_u2530__u2109_();
         if (!((recoveredValue1 ? 1 : 0) == 0)) {
            return;
         }
         boolean recoveredValue2 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u232E__u2018_();
         if ((recoveredValue2 ? 1 : 0) == 0) {
            boolean recoveredValue3 = ((com.spire.presentation.packages.sprdmba)(arg1)).spr_u232E__u2018_();
            if ((recoveredValue3 ? 1 : 0) == 0) {
               return;
            } else {
               int recoveredValue4 = 0;
               int recoveredValue5 = (int)(recoveredValue4);
               int recoveredValue6 = (int)(0);
               looprecoveredValue7: while (true) {
                  int recoveredValue8 = ((com.spire.presentation.packages.sprumba)(arg2)).spr_u2593__u00AC_();
                  if (recoveredValue6 >= recoveredValue8) {
                     return;
                  } else {
                     int recoveredValue9 = 0;
                     int recoveredValue10 = (int)(recoveredValue9);
                     int recoveredValue11 = (int)(0);
                     looprecoveredValue12: while (true) {
                        com.spire.presentation.packages.sprxja recoveredValue13 = ((com.spire.presentation.packages.sprumba)(arg2)).spr_u2534_((int)(recoveredValue5));
                        com.spire.presentation.packages.sprrja recoveredValue14 = ((com.spire.presentation.packages.sprxja)(recoveredValue13)).spr_u2593__u00A7_();
                        int recoveredValue15 = ((com.spire.presentation.packages.sprrja)(recoveredValue14)).spr_u2593__u00AC_();
                        if (recoveredValue11 >= recoveredValue15) {
                           int recoveredValue16 = recoveredValue5 + (1);
                           int recoveredValue17 = (int)(recoveredValue16);
                           int recoveredValue18 = (int)(recoveredValue16);
                           recoveredValue5 = recoveredValue17;
                           recoveredValue6 = recoveredValue18;
                           continue looprecoveredValue7;
                        } else {
                           com.spire.presentation.packages.sprqrba recoveredValue19 = ((com.spire.presentation.packages.sprumba)(arg2)).spr_u2519__u2109_((int)(recoveredValue5));
                           com.spire.presentation.packages.sprvuba recoveredValue20 = ((com.spire.presentation.packages.sprqrba)(recoveredValue19)).spr_u2550__u2109_();
                           com.spire.presentation.packages.sprloba recoveredValue21 = ((com.spire.presentation.packages.sprvuba)(recoveredValue20)).spr_u258A__u2109_((int)(recoveredValue10));
                           com.spire.presentation.packages.sprloba recoveredValue22 = recoveredValue21;
                           joinrecoveredValue23: {
                     if (recoveredValue21 == null) {
                              
                              break joinrecoveredValue23;
                           } else {
                              double recoveredValue25 = ((com.spire.presentation.packages.sprloba)(recoveredValue22)).spr_u215F__u2026_();
                              int recoveredValue26 = (recoveredValue25 > 0.0D ? 1 : recoveredValue25 == 0.0D ? 0 : -1);
                              if (recoveredValue26 <= 0) {
                                 ((com.spire.presentation.packages.sprloba)(recoveredValue22)).spr_u2535__u2026_((boolean)(((1 & 1) != 0)));
                                 
                                 break joinrecoveredValue23;
                              } else {
                                 double recoveredValue28 = ((com.spire.presentation.packages.sprloba)(recoveredValue22)).spr_u215F__u2026_();
                                 double recoveredValue29 = ((com.spire.presentation.packages.sprdmba)(arg1)).spr_u2042__u2026_();
                                 double recoveredValue30 = com.spire.presentation.packages.sprrgga.spr_u201D__u2042__uFEFF__u2014_((double)(recoveredValue28), (double)(recoveredValue29));
                                 ((com.spire.presentation.packages.sprloba)(recoveredValue22)).spr_u2501__u2026_((double)(recoveredValue30));
                                 
                                 break joinrecoveredValue23;
                              }
                           }
                           }
                           int recoveredValue32 = recoveredValue10 + (1);
                           int recoveredValue33 = (int)(recoveredValue32);
                           int recoveredValue34 = (int)(recoveredValue32);
                           recoveredValue10 = recoveredValue33;
                           recoveredValue11 = recoveredValue34;
                           continue looprecoveredValue12;
                        }
                     }
                  }
               }
            }
         } else {
            boolean recoveredValue35 = ((com.spire.presentation.packages.sprqrba)(arg3)).spr_u25A8__u2103_();
            if ((recoveredValue35 ? 1 : 0) == 0) {
               boolean recoveredValue36 = ((com.spire.presentation.packages.sprdmba)(arg1)).spr_u232E__u2018_();
               if ((recoveredValue36 ? 1 : 0) == 0) {
                  return;
               } else {
                  int recoveredValue37 = 0;
                  int recoveredValue38 = (int)(recoveredValue37);
                  int recoveredValue39 = (int)(0);
                  looprecoveredValue40: while (true) {
                     int recoveredValue41 = ((com.spire.presentation.packages.sprumba)(arg2)).spr_u2593__u00AC_();
                     if (recoveredValue39 >= recoveredValue41) {
                        return;
                     } else {
                        int recoveredValue42 = 0;
                        int recoveredValue43 = (int)(recoveredValue42);
                        int recoveredValue44 = (int)(0);
                        looprecoveredValue45: while (true) {
                           com.spire.presentation.packages.sprxja recoveredValue46 = ((com.spire.presentation.packages.sprumba)(arg2)).spr_u2534_((int)(recoveredValue38));
                           com.spire.presentation.packages.sprrja recoveredValue47 = ((com.spire.presentation.packages.sprxja)(recoveredValue46)).spr_u2593__u00A7_();
                           int recoveredValue48 = ((com.spire.presentation.packages.sprrja)(recoveredValue47)).spr_u2593__u00AC_();
                           if (recoveredValue44 >= recoveredValue48) {
                              int recoveredValue49 = recoveredValue38 + (1);
                              int recoveredValue50 = (int)(recoveredValue49);
                              int recoveredValue51 = (int)(recoveredValue49);
                              recoveredValue38 = recoveredValue50;
                              recoveredValue39 = recoveredValue51;
                              continue looprecoveredValue40;
                           } else {
                              com.spire.presentation.packages.sprqrba recoveredValue52 = ((com.spire.presentation.packages.sprumba)(arg2)).spr_u2519__u2109_((int)(recoveredValue38));
                              com.spire.presentation.packages.sprvuba recoveredValue53 = ((com.spire.presentation.packages.sprqrba)(recoveredValue52)).spr_u2550__u2109_();
                              com.spire.presentation.packages.sprloba recoveredValue54 = ((com.spire.presentation.packages.sprvuba)(recoveredValue53)).spr_u258A__u2109_((int)(recoveredValue43));
                              com.spire.presentation.packages.sprloba recoveredValue55 = recoveredValue54;
                              joinrecoveredValue56: {
                        if (recoveredValue54 == null) {
                                 
                                 break joinrecoveredValue56;
                              } else {
                                 double recoveredValue58 = ((com.spire.presentation.packages.sprloba)(recoveredValue55)).spr_u215F__u2026_();
                                 int recoveredValue59 = (recoveredValue58 > 0.0D ? 1 : recoveredValue58 == 0.0D ? 0 : -1);
                                 if (recoveredValue59 <= 0) {
                                    ((com.spire.presentation.packages.sprloba)(recoveredValue55)).spr_u2535__u2026_((boolean)(((1 & 1) != 0)));
                                    
                                    break joinrecoveredValue56;
                                 } else {
                                    double recoveredValue61 = ((com.spire.presentation.packages.sprloba)(recoveredValue55)).spr_u215F__u2026_();
                                    double recoveredValue62 = ((com.spire.presentation.packages.sprdmba)(arg1)).spr_u2042__u2026_();
                                    double recoveredValue63 = com.spire.presentation.packages.sprrgga.spr_u201D__u2042__uFEFF__u2014_((double)(recoveredValue61), (double)(recoveredValue62));
                                    ((com.spire.presentation.packages.sprloba)(recoveredValue55)).spr_u2501__u2026_((double)(recoveredValue63));
                                    
                                    break joinrecoveredValue56;
                                 }
                              }
                              }
                              int recoveredValue65 = recoveredValue43 + (1);
                              int recoveredValue66 = (int)(recoveredValue65);
                              int recoveredValue67 = (int)(recoveredValue65);
                              recoveredValue43 = recoveredValue66;
                              recoveredValue44 = recoveredValue67;
                              continue looprecoveredValue45;
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue68 = 0;
               int recoveredValue69 = (int)(recoveredValue68);
               int recoveredValue70 = (int)(0);
               looprecoveredValue71: while (true) {
                  int recoveredValue72 = ((com.spire.presentation.packages.sprumba)(arg2)).spr_u2593__u00AC_();
                  if (recoveredValue70 >= recoveredValue72) {
                     boolean recoveredValue73 = ((com.spire.presentation.packages.sprdmba)(arg1)).spr_u232E__u2018_();
                     if ((recoveredValue73 ? 1 : 0) == 0) {
                        return;
                     } else {
                        int recoveredValue74 = 0;
                        int recoveredValue75 = (int)(recoveredValue74);
                        int recoveredValue76 = (int)(0);
                        looprecoveredValue77: while (true) {
                           int recoveredValue78 = ((com.spire.presentation.packages.sprumba)(arg2)).spr_u2593__u00AC_();
                           if (recoveredValue76 >= recoveredValue78) {
                              return;
                           } else {
                              int recoveredValue79 = 0;
                              int recoveredValue80 = (int)(recoveredValue79);
                              int recoveredValue81 = (int)(0);
                              looprecoveredValue82: while (true) {
                                 com.spire.presentation.packages.sprxja recoveredValue83 = ((com.spire.presentation.packages.sprumba)(arg2)).spr_u2534_((int)(recoveredValue75));
                                 com.spire.presentation.packages.sprrja recoveredValue84 = ((com.spire.presentation.packages.sprxja)(recoveredValue83)).spr_u2593__u00A7_();
                                 int recoveredValue85 = ((com.spire.presentation.packages.sprrja)(recoveredValue84)).spr_u2593__u00AC_();
                                 if (recoveredValue81 >= recoveredValue85) {
                                    int recoveredValue86 = recoveredValue75 + (1);
                                    int recoveredValue87 = (int)(recoveredValue86);
                                    int recoveredValue88 = (int)(recoveredValue86);
                                    recoveredValue75 = recoveredValue87;
                                    recoveredValue76 = recoveredValue88;
                                    continue looprecoveredValue77;
                                 } else {
                                    com.spire.presentation.packages.sprqrba recoveredValue89 = ((com.spire.presentation.packages.sprumba)(arg2)).spr_u2519__u2109_((int)(recoveredValue75));
                                    com.spire.presentation.packages.sprvuba recoveredValue90 = ((com.spire.presentation.packages.sprqrba)(recoveredValue89)).spr_u2550__u2109_();
                                    com.spire.presentation.packages.sprloba recoveredValue91 = ((com.spire.presentation.packages.sprvuba)(recoveredValue90)).spr_u258A__u2109_((int)(recoveredValue80));
                                    com.spire.presentation.packages.sprloba recoveredValue92 = recoveredValue91;
                                    joinrecoveredValue93: {
                              if (recoveredValue91 == null) {
                                       
                                       break joinrecoveredValue93;
                                    } else {
                                       double recoveredValue95 = ((com.spire.presentation.packages.sprloba)(recoveredValue92)).spr_u215F__u2026_();
                                       int recoveredValue96 = (recoveredValue95 > 0.0D ? 1 : recoveredValue95 == 0.0D ? 0 : -1);
                                       if (recoveredValue96 <= 0) {
                                          ((com.spire.presentation.packages.sprloba)(recoveredValue92)).spr_u2535__u2026_((boolean)(((1 & 1) != 0)));
                                          
                                          break joinrecoveredValue93;
                                       } else {
                                          double recoveredValue98 = ((com.spire.presentation.packages.sprloba)(recoveredValue92)).spr_u215F__u2026_();
                                          double recoveredValue99 = ((com.spire.presentation.packages.sprdmba)(arg1)).spr_u2042__u2026_();
                                          double recoveredValue100 = com.spire.presentation.packages.sprrgga.spr_u201D__u2042__uFEFF__u2014_((double)(recoveredValue98), (double)(recoveredValue99));
                                          ((com.spire.presentation.packages.sprloba)(recoveredValue92)).spr_u2501__u2026_((double)(recoveredValue100));
                                          
                                          break joinrecoveredValue93;
                                       }
                                    }
                                    }
                                    int recoveredValue102 = recoveredValue80 + (1);
                                    int recoveredValue103 = (int)(recoveredValue102);
                                    int recoveredValue104 = (int)(recoveredValue102);
                                    recoveredValue80 = recoveredValue103;
                                    recoveredValue81 = recoveredValue104;
                                    continue looprecoveredValue82;
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue105 = 0;
                     int recoveredValue106 = (int)(recoveredValue105);
                     int recoveredValue107 = (int)(0);
                     looprecoveredValue108: while (true) {
                        com.spire.presentation.packages.sprxja recoveredValue109 = ((com.spire.presentation.packages.sprumba)(arg2)).spr_u2534_((int)(recoveredValue69));
                        com.spire.presentation.packages.sprrja recoveredValue110 = ((com.spire.presentation.packages.sprxja)(recoveredValue109)).spr_u2593__u00A7_();
                        int recoveredValue111 = ((com.spire.presentation.packages.sprrja)(recoveredValue110)).spr_u2593__u00AC_();
                        if (recoveredValue107 >= recoveredValue111) {
                           int recoveredValue112 = recoveredValue69 + (1);
                           int recoveredValue113 = (int)(recoveredValue112);
                           int recoveredValue114 = (int)(recoveredValue112);
                           recoveredValue69 = recoveredValue113;
                           recoveredValue70 = recoveredValue114;
                           continue looprecoveredValue71;
                        } else {
                           com.spire.presentation.packages.sprqrba recoveredValue115 = ((com.spire.presentation.packages.sprumba)(arg2)).spr_u2519__u2109_((int)(recoveredValue69));
                           com.spire.presentation.packages.sprvuba recoveredValue116 = ((com.spire.presentation.packages.sprqrba)(recoveredValue115)).spr_u2550__u2109_();
                           com.spire.presentation.packages.sprloba recoveredValue117 = ((com.spire.presentation.packages.sprvuba)(recoveredValue116)).spr_u258A__u2109_((int)(recoveredValue106));
                           com.spire.presentation.packages.sprloba recoveredValue118 = recoveredValue117;
                           joinrecoveredValue119: {
                     if (recoveredValue117 == null) {
                              
                              break joinrecoveredValue119;
                           } else {
                              double recoveredValue121 = ((com.spire.presentation.packages.sprloba)(recoveredValue118)).spr_u222E__u2018_();
                              int recoveredValue122 = (recoveredValue121 > 0.0D ? 1 : recoveredValue121 == 0.0D ? 0 : -1);
                              if (recoveredValue122 <= 0) {
                                 ((com.spire.presentation.packages.sprloba)(recoveredValue118)).spr_u2535__u2026_((boolean)(((1 & 1) != 0)));
                                 
                                 break joinrecoveredValue119;
                              } else {
                                 double recoveredValue124 = ((com.spire.presentation.packages.sprloba)(recoveredValue118)).spr_u222E__u2018_();
                                 double recoveredValue125 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2042__u2026_();
                                 double recoveredValue126 = com.spire.presentation.packages.sprrgga.spr_u201D__u2042__uFEFF__u2014_((double)(recoveredValue124), (double)(recoveredValue125));
                                 ((com.spire.presentation.packages.sprloba)(recoveredValue118)).spr_u2514__u2026_((double)(recoveredValue126));
                                 
                                 break joinrecoveredValue119;
                              }
                           }
                           }
                           int recoveredValue128 = recoveredValue106 + (1);
                           int recoveredValue129 = (int)(recoveredValue128);
                           int recoveredValue130 = (int)(recoveredValue128);
                           recoveredValue106 = recoveredValue129;
                           recoveredValue107 = recoveredValue130;
                           continue looprecoveredValue108;
                        }
                     }
                  }
               }
            }
         }
      }
   }




   public static void spr_u251A__u322B__u20E1_/* $VF was: spr┚㈫⃡ */(sprlmba sprlmba, sprgeja[] asprgeja) {

      if (asprgeja[0].spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < 0.0F) {

         asprgeja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(0.0F);

      }



      if (asprgeja[0].spr_u2109__u2513_/* $VF was: spr℉┓ */() > sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {

         asprgeja[0].spr_u25A0__u253F_/* $VF was: spr■┿ */(sprlmba.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - asprgeja[0].spr_u222B__u00AC_/* $VF was: spr∫¬ */());

      }



      if (asprgeja[0].spr_u3181_() < 0.0F) {

         asprgeja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(0.0F);

      }



      if (asprgeja[0].spr_u2518__u250A_/* $VF was: spr┘┊ */() > sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {

         asprgeja[0].spr_u2514__u253F_/* $VF was: spr└┿ */(sprlmba.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - asprgeja[0].spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());

      }

   }



   public static int spr_uFE34__u322B__u20E1_/* $VF was: spr︴㈫⃡ */(double d0) {

      return (int)Math.ceil(d0);

   }



   public static int spr_u2531__u322F__u20E0_/* $VF was: spr┱㈯⃠ */(double d0) {

      double d1 = Math.log10(d0);

      int i = 1;

      if (d1 < 0.0) {

         i = 0;

      }



      int a;

      if ((a = spr_u2020__u322B__u20E1_/* $VF was: spr†㈫⃡ */(d1 = Math.abs(d1))) != d1) {

         a++;

      }



      if (i == 0) {

         a = -a;

      }



      return a;

   }



   public static double spr_u2557__u322B__u20E1_/* $VF was: spr╗㈫⃡ */(sprgtja sprgtja, boolean i) {

      if (i) {

         double a;

         return (a = sprgtja.spr_u2511__u2440__uFEFF__u2014_/* $VF was: spr┑⑀﻿— */(new sprgtja(1904, 1, 1)).spr_u203C__u21C6__uFEFF__u2014_/* $VF was: spr‼⇆﻿— */()) < 0.0 ? -1.0 : a;

      }



      sprgtja sprgtjax = new sprgtja(1900, 3, 1);

      double d2;

      int j = (d2 = sprgtja.spr_u2511__u2440__uFEFF__u2014_/* $VF was: spr┑⑀﻿— */(sprgtjax).spr_u203C__u21C6__uFEFF__u2014_/* $VF was: spr‼⇆﻿— */() - 0.0) == 0.0 ? 0 : (d2 < 0.0 ? -1 : 1);

      sprgtja sprgtjaxx = new sprgtja();

      sprgtja sprgtjaxx__local631_15;

      if (j > 0) {

         sprgtjaxx__local631_15 = new sprgtja(1899, 12, 30);

         sprgtjaxx__local631_15 = sprgtjaxx__local631_15;

      } else {

         sprgtjaxx__local631_15 = new sprgtja(1899, 12, 31);

         sprgtjaxx__local631_15 = sprgtjaxx__local631_15;

      }



      if (new sprgtja(9999, 12, 31, 23, 59, 59, 999).spr_u2511__u2440__uFEFF__u2014_/* $VF was: spr┑⑀﻿— */(sprgtja).spr_u203C__u21C6__uFEFF__u2014_/* $VF was: spr‼⇆﻿— */() < 0.0) {

         return -1.0;

      }



      sprfoha a;

      if ((a = sprgtja.spr_u2511__u2440__uFEFF__u2014_/* $VF was: spr┑⑀﻿— */(sprgtjaxx__local631_15)).spr_u203C__u21C6__uFEFF__u2014_/* $VF was: spr‼⇆﻿— */() < 0.0) {

         return -1.0;

      }



      double d1 = a.spr_u203C__u21C6__uFEFF__u2014_/* $VF was: spr‼⇆﻿— */();

      if (sprgtja.spr_u2580__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▀﻿—﻿— */() == 1900 && sprgtja.spr_u2122__u233E__uFEFF__u2014_/* $VF was: spr™⌾﻿— */() == 3 && sprgtja.spr_u2541__u2013__uFEFF__u2014_/* $VF was: spr╁–﻿— */() == 1) {

         d1++;

      }



      return d1;

   }



   public static double spr_u2595__u322F__u20E0_/* $VF was: spr▕㈯⃠ */(double d0, double d1) {

      int i = spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(d0);

      int j = spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(d1);

      int k = i > j ? i : j;

      if (k > 15) {

         k = 15;

      }



      if (k < 0) {

         k = 0;

      }



      return sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d0 + d1, k);

   }



   public static int spr_u2020__u322B__u20E1_/* $VF was: spr†㈫⃡ */(double d0) {

      return (int)Math.floor(d0);

   }



   public static int spr_u2542__u322F__u20E0_/* $VF was: spr╂㈯⃠ */(double d0) {

      return (int)(d0 + 0.5);

   }



   public static sprgeja spr_u232E__u322B__u20E1_/* $VF was: spr⌮㈫⃡ */(sprpeja sprpeja) {

      return new sprgeja(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());

   }




   private static void spr_u2556__u2102_(com.spire.presentation.packages.sprumba arg0, int arg1) {
      int recoveredValue0 = 0;
      int recoveredValue1 = (int)(recoveredValue0);
      int recoveredValue2 = (int)(0);
      looprecoveredValue3: while (true) {
         int recoveredValue4 = ((com.spire.presentation.packages.sprumba)(arg0)).spr_u2593__u00AC_();
         if (recoveredValue2 >= recoveredValue4) {
            return;
         } else {
            com.spire.presentation.packages.sprqrba recoveredValue5 = ((com.spire.presentation.packages.sprumba)(arg0)).spr_u2519__u2109_((int)(recoveredValue1));
            com.spire.presentation.packages.sprvuba recoveredValue6 = ((com.spire.presentation.packages.sprqrba)(recoveredValue5)).spr_u2550__u2109_();
            com.spire.presentation.packages.sprvuba recoveredValue7 = recoveredValue6;
            int recoveredValue8 = ((com.spire.presentation.packages.sprvuba)(recoveredValue6)).spr_u2593__u00AC_();
            int recoveredValue9 = (recoveredValue8 - 1);
            if (recoveredValue9 <= arg1) {
               int recoveredValue10 = recoveredValue1 + (1);
               int recoveredValue11 = (int)(recoveredValue10);
               int recoveredValue12 = (int)(recoveredValue10);
               recoveredValue1 = recoveredValue11;
               recoveredValue2 = recoveredValue12;
               continue looprecoveredValue3;
            } else {
               ((com.spire.presentation.packages.sprvuba)(recoveredValue7)).removeAt((int)(arg1));
               int recoveredValue13 = recoveredValue1 + (1);
               int recoveredValue14 = (int)(recoveredValue13);
               int recoveredValue15 = (int)(recoveredValue13);
               recoveredValue1 = recoveredValue14;
               recoveredValue2 = recoveredValue15;
               continue looprecoveredValue3;
            }
         }
      }
   }

   private static void spr_u258A__u322F__u20E0_(com.spire.presentation.packages.sprdmba arg0, com.spire.presentation.packages.sprwvn arg1, com.spire.presentation.packages.sprumba arg2, int[] arg3, com.spire.presentation.packages.sprvuba arg4, int arg5) {
      com.spire.presentation.packages.sprlmba recoveredValue0 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u252C__u2103_();
      com.spire.presentation.packages.sprlmba recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u244A__u2026_();
      joinrecoveredValue3: {
if ((recoveredValue2 ? 1 : 0) != 0) {
         
         break joinrecoveredValue3;
      } else {
         int recoveredValue5 = ((com.spire.presentation.packages.sprwvn)(arg1)).size();
         int recoveredValue6 = arg3[0];
         double recoveredValue46;
         double recoveredValue47;
         joinrecoveredValue7: {
   if (recoveredValue5 <= recoveredValue6) {
            java.lang.String recoveredValue8 = "";
            java.lang.String recoveredValue9 = recoveredValue8;
            com.spire.presentation.packages.sprozaa recoveredValue10 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u203C__u2018_();
            com.spire.presentation.packages.sprozaa recoveredValue11 = com.spire.presentation.packages.sprozaa.spr_u201D_;
            java.lang.String recoveredValue27;
            joinrecoveredValue12: {
      if (((java.lang.Object)(recoveredValue10)) != ((java.lang.Object)(recoveredValue11))) {
               com.spire.presentation.packages.sprozaa recoveredValue13 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u203C__u2018_();
               com.spire.presentation.packages.sprozaa recoveredValue14 = com.spire.presentation.packages.sprozaa.spr_u2026_;
               if (((java.lang.Object)(recoveredValue13)) != ((java.lang.Object)(recoveredValue14))) {
                  java.lang.String recoveredValue15 = "\u0015 \u0015 ";
                  java.lang.String recoveredValue16 = com.spire.presentation.packages.sprreha.spr_u2156__u201C_((java.lang.String)(recoveredValue15));
                  java.lang.String recoveredValue17 = recoveredValue16;
                  recoveredValue27 = (java.lang.String)(recoveredValue17);
                  break joinrecoveredValue12;
               } else {
                  java.lang.String recoveredValue19 = "\u0010t\u0010\u0014$@";
                  java.lang.String recoveredValue20 = com.spire.presentation.packages.sprbgo.spr_u2156__u201C_((java.lang.String)(recoveredValue19));
                  java.lang.String recoveredValue21 = recoveredValue20;
                  recoveredValue27 = (java.lang.String)(recoveredValue21);
                  break joinrecoveredValue12;
               }
            } else {
               java.lang.String recoveredValue23 = "!v\bv\u0015 ";
               java.lang.String recoveredValue24 = com.spire.presentation.packages.sprreha.spr_u2156__u201C_((java.lang.String)(recoveredValue23));
               java.lang.String recoveredValue25 = recoveredValue24;
               recoveredValue27 = (java.lang.String)(recoveredValue25);
               break joinrecoveredValue12;
            }
            }
            int recoveredValue28 = (arg5 + 1);
            double recoveredValue29 = (double)(recoveredValue28);
            double recoveredValue30 = recoveredValue29;
            com.spire.presentation.packages.sprfnba recoveredValue33 = new com.spire.presentation.packages.sprfnba((com.spire.presentation.packages.sprfnba)(null), (java.lang.Object)((java.lang.Double.valueOf((double)(recoveredValue30)))));
            com.spire.presentation.packages.sprfnba recoveredValue34 = recoveredValue33;
            ((com.spire.presentation.packages.sprfnba)(recoveredValue34)).spr_u233E__u2026_((java.lang.String)(recoveredValue27));
            int recoveredValue35 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(arg1), (java.lang.Object)(recoveredValue34));
            recoveredValue46 = (double)(recoveredValue30);
   recoveredValue47 = (double)(recoveredValue30);
            break joinrecoveredValue7;
         } else {
            int recoveredValue37 = arg3[0];
            java.lang.Object recoveredValue38 = ((com.spire.presentation.packages.sprwvn)(arg1)).get((int)(recoveredValue37));
            com.spire.presentation.packages.sprnka recoveredValue39 = (com.spire.presentation.packages.sprnka)((java.lang.Object)(recoveredValue38));
            java.lang.Object recoveredValue40 = ((com.spire.presentation.packages.sprnka)(recoveredValue39)).spr_u00A9__u2018_();
            boolean recoveredValue41 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u2503__u2026_();
            int recoveredValue42 = com.spire.presentation.packages.sprxmba.spr_u2505__u2102_((java.lang.Object)(recoveredValue40), (boolean)(recoveredValue41));
            double recoveredValue43 = (double)(recoveredValue42);
            double recoveredValue44 = recoveredValue43;
            recoveredValue46 = (double)(recoveredValue44);
   recoveredValue47 = (double)(recoveredValue43);
            break joinrecoveredValue7;
         }
         }
         double recoveredValue48 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2510__u00A9_();
         int recoveredValue49 = (recoveredValue47 > recoveredValue48 ? 1 : recoveredValue47 == recoveredValue48 ? 0 : -1);
         if (recoveredValue49 <= 0) {
            
            break joinrecoveredValue3;
         } else {
            int recoveredValue51 = arg3[0];
            ((com.spire.presentation.packages.sprvuba)(arg4)).removeAt((int)(recoveredValue51));
            int recoveredValue52 = arg3[0];
            java.lang.Object recoveredValue53 = ((com.spire.presentation.packages.sprwvn)(arg1)).remove((int)(recoveredValue52));
            int recoveredValue54 = arg3[0];
            int recoveredValue55 = (recoveredValue54 - 1);
            arg3[0] = recoveredValue55;
            
            break joinrecoveredValue3;
         }
      }
      }
      boolean recoveredValue57 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2510__u2026_();
      joinrecoveredValue58: {
if ((recoveredValue57 ? 1 : 0) != 0) {
         
         break joinrecoveredValue58;
      } else {
         int recoveredValue60 = ((com.spire.presentation.packages.sprwvn)(arg1)).size();
         int recoveredValue61 = arg3[0];
         double recoveredValue101;
         double recoveredValue102;
         joinrecoveredValue62: {
   if (recoveredValue60 <= recoveredValue61) {
            java.lang.String recoveredValue63 = "";
            java.lang.String recoveredValue64 = recoveredValue63;
            com.spire.presentation.packages.sprozaa recoveredValue65 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u203C__u2018_();
            com.spire.presentation.packages.sprozaa recoveredValue66 = com.spire.presentation.packages.sprozaa.spr_u201D_;
            java.lang.String recoveredValue82;
            joinrecoveredValue67: {
      if (((java.lang.Object)(recoveredValue65)) != ((java.lang.Object)(recoveredValue66))) {
               com.spire.presentation.packages.sprozaa recoveredValue68 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u203C__u2018_();
               com.spire.presentation.packages.sprozaa recoveredValue69 = com.spire.presentation.packages.sprozaa.spr_u2026_;
               if (((java.lang.Object)(recoveredValue68)) != ((java.lang.Object)(recoveredValue69))) {
                  java.lang.String recoveredValue70 = "$@$@";
                  java.lang.String recoveredValue71 = com.spire.presentation.packages.sprbgo.spr_u2156__u201C_((java.lang.String)(recoveredValue70));
                  java.lang.String recoveredValue72 = recoveredValue71;
                  recoveredValue82 = (java.lang.String)(recoveredValue72);
                  break joinrecoveredValue67;
               } else {
                  java.lang.String recoveredValue74 = "!\u0014!t\u0015 ";
                  java.lang.String recoveredValue75 = com.spire.presentation.packages.sprreha.spr_u2156__u201C_((java.lang.String)(recoveredValue74));
                  java.lang.String recoveredValue76 = recoveredValue75;
                  recoveredValue82 = (java.lang.String)(recoveredValue76);
                  break joinrecoveredValue67;
               }
            } else {
               java.lang.String recoveredValue78 = "\u0010\u00169\u0016$@";
               java.lang.String recoveredValue79 = com.spire.presentation.packages.sprbgo.spr_u2156__u201C_((java.lang.String)(recoveredValue78));
               java.lang.String recoveredValue80 = recoveredValue79;
               recoveredValue82 = (java.lang.String)(recoveredValue80);
               break joinrecoveredValue67;
            }
            }
            int recoveredValue83 = (arg5 + 1);
            double recoveredValue84 = (double)(recoveredValue83);
            double recoveredValue85 = recoveredValue84;
            com.spire.presentation.packages.sprfnba recoveredValue88 = new com.spire.presentation.packages.sprfnba((com.spire.presentation.packages.sprfnba)(null), (java.lang.Object)((java.lang.Double.valueOf((double)(recoveredValue85)))));
            com.spire.presentation.packages.sprfnba recoveredValue89 = recoveredValue88;
            ((com.spire.presentation.packages.sprfnba)(recoveredValue89)).spr_u233E__u2026_((java.lang.String)(recoveredValue82));
            int recoveredValue90 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(arg1), (java.lang.Object)(recoveredValue89));
            recoveredValue101 = (double)(recoveredValue85);
   recoveredValue102 = (double)(recoveredValue85);
            break joinrecoveredValue62;
         } else {
            int recoveredValue92 = arg3[0];
            java.lang.Object recoveredValue93 = ((com.spire.presentation.packages.sprwvn)(arg1)).get((int)(recoveredValue92));
            com.spire.presentation.packages.sprfnba recoveredValue94 = (com.spire.presentation.packages.sprfnba)((java.lang.Object)(recoveredValue93));
            java.lang.Object recoveredValue95 = ((com.spire.presentation.packages.sprfnba)(recoveredValue94)).spr_u00A9__u2018_();
            boolean recoveredValue96 = ((com.spire.presentation.packages.sprlmba)(recoveredValue1)).spr_u2503__u2026_();
            int recoveredValue97 = com.spire.presentation.packages.sprxmba.spr_u2505__u2102_((java.lang.Object)(recoveredValue95), (boolean)(recoveredValue96));
            double recoveredValue98 = (double)(recoveredValue97);
            double recoveredValue99 = recoveredValue98;
            recoveredValue101 = (double)(recoveredValue99);
   recoveredValue102 = (double)(recoveredValue98);
            break joinrecoveredValue62;
         }
         }
         double recoveredValue103 = ((com.spire.presentation.packages.sprdmba)(arg0)).spr_u2551__u00A9_();
         int recoveredValue104 = (recoveredValue102 < recoveredValue103 ? -1 : recoveredValue102 == recoveredValue103 ? 0 : 1);
         if (recoveredValue104 >= 0) {
            
            break joinrecoveredValue58;
         } else {
            int recoveredValue106 = arg3[0];
            ((com.spire.presentation.packages.sprvuba)(arg4)).removeAt((int)(recoveredValue106));
            int recoveredValue107 = arg3[0];
            java.lang.Object recoveredValue108 = ((com.spire.presentation.packages.sprwvn)(arg1)).remove((int)(recoveredValue107));
            int recoveredValue109 = arg3[0];
            int recoveredValue110 = (recoveredValue109 - 1);
            arg3[0] = recoveredValue110;
            
            break joinrecoveredValue58;
         }
      }
      }
      return;
   }
}
