package com.spire.presentation.packages;


import com.spire.presentation.packages.spraqaa;
import com.spire.presentation.packages.sprbnba;
import com.spire.presentation.packages.sprdmba;
import com.spire.presentation.packages.sprdrja;
import com.spire.presentation.packages.sprfrja;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprgmja;
import com.spire.presentation.packages.spricja;
import com.spire.presentation.packages.sprjpba;
import com.spire.presentation.packages.sprloba;
import com.spire.presentation.packages.sprmmba;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprokba;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprpbba;
import com.spire.presentation.packages.sprpeja;
import com.spire.presentation.packages.sprpgja;
import com.spire.presentation.packages.sprpiba;
import com.spire.presentation.packages.sprpkja;
import com.spire.presentation.packages.sprqrba;
import com.spire.presentation.packages.sprquba;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.sprtkba;
import com.spire.presentation.packages.sprugba;
import com.spire.presentation.packages.sprumba;
import com.spire.presentation.packages.sprvkja;
import com.spire.presentation.packages.sprvuba;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxaa;
import com.spire.presentation.packages.sprxaba;
import com.spire.presentation.packages.spryar;
import com.spire.presentation.drawing.EffectDag;

public final class sprouba {
   public static void spr_u2021__u2109_/* $VF was: spr‡℉ */(
      sprxaa sprxaa, sprumba sprumba, sprpeja sprpeja, int i, boolean j, boolean k, boolean l, boolean i1, boolean j1, boolean k1, boolean l1, boolean i2
   ) {
      sprlmba sprlmba = sprumba.spr_u2519__u2109_/* $VF was: spr┙℉ */(0).spr_u252C__u2103_/* $VF was: spr┬℃ */();
      sprdmba a = sprlmba.spr_u2247__u3004_/* $VF was: spr≇〄 */();
      sprdmba ax;
      sprdmba sprdmbaxx = ax = sprlmba.spr_u2156__u3004_/* $VF was: spr⅖〄 */();
      double axx = sprdmbaxx.spr_u2551__u00A9_/* $VF was: spr║© */();
      double axxx = sprdmbaxx.spr_u2510__u00A9_/* $VF was: spr┐© */();
      double d2 = sprdmbaxx.spr_u2154__u2026_/* $VF was: spr⅔… */();
      double axxxx = a.spr_u2551__u00A9_/* $VF was: spr║© */();
      double axxxxx = a.spr_u2510__u00A9_/* $VF was: spr┐© */();
      double d5 = a.spr_u2154__u2026_/* $VF was: spr⅔… */();
      double axxxxxx;
      double d7 = axxxxxx = (axxxxx - axxxx) / 2.0;
      double axxxxxxx;
      double d9 = axxxxxxx = (axxx - axx) / 2.0;
      double[] adouble4 = new double[1];
      boolean flag = true;
      adouble4[0] = axxxxxx;
      double[] adouble = adouble4;
      double[] adouble5 = new double[1];
      flag = true;
      adouble5[0] = d7;
      double[] adouble1 = adouble5;
      double[] adouble6 = new double[1];
      flag = true;
      adouble6[0] = axxxxxxx;
      double[] adouble2 = adouble6;
      double[] adouble7 = new double[1];
      flag = true;
      adouble7[0] = d9;
      double[] axxxxxxxx = adouble7;
      spr_u2557__u2103_/* $VF was: spr╗℃ */(sprumba, i, adouble, adouble1, adouble2, axxxxxxxx);
      axxxxxx = adouble[0];
      d7 = adouble1[0];
      axxxxxxx = adouble2[0];
      d9 = axxxxxxxx[0];
      double axxxxxxxxx;
      double d11 = (axxxxxxxxx = spr_u252B__u2103_/* $VF was: spr┫℃ */(sprpeja)) * (axxxxx - axxxx) / sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      double axxxxxxxxxx = axxxxxxxxx * (axxx - axx) / sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      if (!ax.spr_u232E__u2018_/* $VF was: spr⌮‘ */()) {
         sprwvn sprwvn = ax.spr_u00AC_;
         int j2 = 0;
         if (i2 && d9 - axxxxxxxxxx <= axx) {
            axx = sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(axx, d2);
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, axx);
            axxxxxxxxxx = axxxxxxxxx * (axxx - axx) / sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
            j2 = 1;
         }

         if (l1 && axxxxxxx + axxxxxxxxxx >= axxx) {
            axxx = sprtkba.spr_u2595__u322F__u20E0_/* $VF was: spr▕㈯⃠ */(axxx, d2);
            sprwvn.add(0, axxx);
            axxxxxxxxxx = axxxxxxxxx * (axxx - axx) / sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
            j2 = 1;
         }

         int j4;
         label215: {
            if (j1 && ax.spr_u00AC_.size() > 11) {
               double d13 = d2 * 0.35;
               if (d9 - axxxxxxxxxx - (Double)sprwvn.get(sprwvn.size() - 1) < d13 || (Double)sprwvn.get(0) - (axxxxxxx + axxxxxxxxxx) < d13) {
                  j2 = 1;
                  d2 *= 2.0;
                  double d15 = (Double)sprwvn.get(0);
                  double d16 = (Double)sprwvn.get(sprwvn.size() - 1);
                  double axxxxxxxxxxx = d2;
                  int axxxxxxxxxxxx = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(d2);
                  sprwvn.clear();
                  int axxxxxxxxxxxxx;
                  double axxxxxxxxxxxxxx;
                  if ((axxxxxxxxxxxxx = spr_u2502__u2109_/* $VF was: spr│℉ */((boolean)l1, (boolean)i2, d15, d16)) == 1) {
                     for (double d31 = axxxxxxxxxxxxxx = d15;
                        d31 > d16 || sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(d16, axxxxxxxxxxxxxx) < axxxxxxxxxxx;
                        d31 = axxxxxxxxxxxxxx
                     ) {
                        axxxxxxxxxxxxxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxxxxxxxxxxx, axxxxxxxxxxxx);
                        sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, axxxxxxxxxxxxxx);
                        axxxxxxxxxxxxxx -= axxxxxxxxxxx;
                     }
                  } else {
                     if (axxxxxxxxxxxxx == 2) {
                        for (double d26 = axxxxxxxxxxxxxx = d16;
                           d26 <= d15 || sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(axxxxxxxxxxxxxx, d15) < axxxxxxxxxxx;
                           d26 = axxxxxxxxxxxxxx
                        ) {
                           axxxxxxxxxxxxxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxxxxxxxxxxx, axxxxxxxxxxxx);
                           sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, axxxxxxxxxxxxxx);
                           axxxxxxxxxxxxxx += axxxxxxxxxxx;
                        }

                        sprwvn.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
                        j4 = j2;
                        break label215;
                     }

                     for (double d24 = axxxxxxxxxxxxxx = 0.0;
                        d24 <= d15 || sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(axxxxxxxxxxxxxx, d15) < axxxxxxxxxxx;
                        d24 = axxxxxxxxxxxxxx
                     ) {
                        axxxxxxxxxxxxxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxxxxxxxxxxx, axxxxxxxxxxxx);
                        sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, axxxxxxxxxxxxxx);
                        axxxxxxxxxxxxxx += axxxxxxxxxxx;
                     }

                     sprwvn.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();

                     for (double d25 = axxxxxxxxxxxxxx = 0.0;
                        d25 > d16 || sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(d16, axxxxxxxxxxxxxx) < axxxxxxxxxxx;
                        d25 = axxxxxxxxxxxxxx
                     ) {
                        axxxxxxxxxxxxxx = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxxxxxxxxxxx, axxxxxxxxxxxx);
                        sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, axxxxxxxxxxxxxx);
                        axxxxxxxxxxxxxx -= axxxxxxxxxxx;
                     }
                  }
               }
            }

            j4 = j2;
         }

         if (j4 != 0) {
            if (sprwvn.size() >= 2) {
               if (l1) {
                  ax.spr_u2524__u2026_/* $VF was: spr┤… */((Double)sprwvn.get(0));
               }

               if (i2) {
                  ax.spr_u201C__u2018_/* $VF was: spr“‘ */((Double)sprwvn.get(sprwvn.size() - 1));
               }

               if (j1) {
                  ax.spr_u2021__u2018_/* $VF was: spr‡‘ */(d2);
               }

               if (k1) {
                  ax.spr_u222D__u2026_/* $VF was: spr∭… */(d2 / 5.0);
               }
            }

            sprquba.spr_u25A9__u2103_/* $VF was: spr▩℃ */(sprxaa, ax, sprumba.spr_u2519__u2109_/* $VF was: spr┙℉ */(0), false);
         }
      }

      if (!a.spr_u232E__u2018_/* $VF was: spr⌮‘ */()) {
         sprwvn sprwvn = a.spr_u00AC_;
         int j3 = 0;
         if (i1 && d7 - d11 <= axxxx) {
            axxxx = sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(axxxx, d5);
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, axxxx);
            d11 = axxxxxxxxx * (axxxxx - axxxx) / sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            j3 = 1;
         }

         if (l && axxxxxx + d11 >= axxxxx) {
            axxxxx = sprtkba.spr_u2595__u322F__u20E0_/* $VF was: spr▕㈯⃠ */(axxxxx, d5);
            sprwvn.add(0, axxxxx);
            d11 = axxxxxxxxx * (axxxxx - axxxx) / sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            j3 = 1;
         }

         if (i1) {
            int k3 = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(d5);
            if ((d7 - d11 - (axxxxxx + d11)) / (axxxx - (axxxxxx + d11)) > 0.9523809523809523) {
               double d14 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxx - d5, k3);
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, d14);
               axxxx = d14;
               d11 = axxxxxxxxx * (axxxxx - axxxx) / sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               j3 = 1;
            }
         }

         if (l) {
            int l3 = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(d5);
            if ((axxxxxx + d11 - (d7 - d11)) / (axxxxx - (d7 - d11)) > 0.9523809523809523) {
               double d20 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(axxxxx + d5, l3);
               sprwvn.add(0, d20);
               axxxxx = d20;
               d11 = axxxxxxxxx * (axxxxx - axxxx) / sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
               j3 = 1;
            }
         }

         int k4;
         label163: {
            if (j && sprwvn.size() > 11) {
               j3 = 1;
               d5 *= 2.0;
               double d19 = (Double)sprwvn.get(0);
               double d21 = (Double)sprwvn.get(sprwvn.size() - 1);
               double d22 = d5;
               int i4 = sprtkba.spr_u2534__u322B__u20E1_/* $VF was: spr┴㈫⃡ */(d5);
               sprwvn.clear();
               int axxxxxxxxxxx;
               double d23;
               if ((axxxxxxxxxxx = spr_u2502__u2109_/* $VF was: spr│℉ */((boolean)l, (boolean)i1, d19, d21)) == 1) {
                  for (double d27 = d23 = d19; d27 > d21 || sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(d21, d23) < d22; d27 = d23) {
                     d23 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d23, i4);
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, d23);
                     d23 -= d22;
                  }
               } else {
                  if (axxxxxxxxxxx == 2) {
                     for (double d30 = d23 = d21; d30 <= d19 || sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(d23, d19) < d22; d30 = d23) {
                        d23 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d23, i4);
                        sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, d23);
                        d23 += d22;
                     }

                     sprwvn.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();
                     k4 = j3;
                     break label163;
                  }

                  for (double d28 = d23 = 0.0; d28 <= d19 || sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(d23, d19) < d22; d28 = d23) {
                     d23 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d23, i4);
                     sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, d23);
                     d23 += d22;
                  }

                  sprwvn.spr_u25A4__u2444_/* $VF was: spr▤⑄ */();

                  for (double d29 = d23 = 0.0; d29 > d21 || sprtkba.spr_u2510__u2102_/* $VF was: spr┐ℂ */(d21, d23) < d22; d29 = d23) {
                     d23 = sprrgga.spr_u2513__u2102_/* $VF was: spr┓ℂ */(d23, i4);
                     sprwvn.add(d23);
                     d23 -= d22;
                  }
               }
            }

            k4 = j3;
         }

         if (k4 != 0) {
            if (sprwvn.size() >= 2) {
               if (l) {
                  a.spr_u2524__u2026_/* $VF was: spr┤… */((Double)sprwvn.get(0));
               }

               if (i1) {
                  a.spr_u201C__u2018_/* $VF was: spr“‘ */((Double)sprwvn.get(sprwvn.size() - 1));
               }

               if (j) {
                  a.spr_u2021__u2018_/* $VF was: spr‡‘ */(d5);
               }

               if (k) {
                  a.spr_u222D__u2026_/* $VF was: spr∭… */(d5 / 5.0);
               }
            }

            sprquba.spr_u2529__u2109_/* $VF was: spr┩℉ */(sprxaa, a, sprpeja, i, false, sprumba.spr_u2519__u2109_/* $VF was: spr┙℉ */(0));
         }
      }
   }

   public static void spr_u2156__u2103_/* $VF was: spr⅖℃ */(EffectDag effectdag, sprgeja sprgeja, sprxaa sprxaa, sprdrja sprdrja) {
      float a = (float)effectdag.getOuterShadowEffect().getDistance();
      float ax = (float)effectdag.getOuterShadowEffect().getBlurRadius();
      double d0 = effectdag.getOuterShadowEffect().getDirection() * Math.PI / 180.0;
      float f2 = a * (float)Math.cos(d0);
      float axx = a * (float)Math.sin(d0);
      float axxx = effectdag.getOuterShadowEffect().spr_u201D_;
      float f5 = effectdag.getOuterShadowEffect().spr_u2031_;
      float axxxx = sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * (axxx / 100.0F);
      float axxxxx = sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * (f5 / 100.0F);
      float axxxxxx = sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */() - sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * (axxx / 100.0F - 1.0F) / 2.0F;
      float f9 = sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */() - sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * (f5 / 100.0F - 1.0F) / 2.0F;
      float f10 = axxxxxx - ax / 2.0F;
      float f11 = f9 - ax / 2.0F;
      if (ax < 3.2) {
         sprxaa.spr_u2535__u00B6_/* $VF was: spr┵¶ */(f2, axx);
         sprxaa.spr_u2546__u00B6_/* $VF was: spr╆¶ */(new sprpgja(effectdag.getOuterShadowEffect().getColorFormat().spr_u2121__u2539_/* $VF was: spr℡┹ */()), sprdrja);
         sprxaa.spr_u2535__u00B6_/* $VF was: spr┵¶ */(-f2, -axx);
      } else {
         int i = (int)(axxxx + ax);
         int j = (int)(axxxxx + ax);
         sprvkja axxxxxxx;
         sprfrja sprfrja = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(axxxxxxx = new sprvkja(i, j));
         sprfrja.spr_u2535__u00B6_/* $VF was: spr┵¶ */(-f10, -f11);
         sprfrja.spr_u2546__u00B6_/* $VF was: spr╆¶ */(new sprpgja(effectdag.getOuterShadowEffect().getColorFormat().spr_u2121__u2539_/* $VF was: spr℡┹ */()), sprdrja);
         axxxxxxx = new spryar((int)ax).spr_u25A0__u2539_/* $VF was: spr■┹ */(axxxxxxx);
         sprxaa.spr_u2020__u00B6_/* $VF was: spr†¶ */(axxxxxxx, (int)(axxxxxx - ax * 0.4F + f2), (int)(f9 - ax * 0.4F + axx));
      }
   }

   public static float spr_u252B__u2103_/* $VF was: spr┫℃ */(sprpeja sprpeja) {
      return spr_u2526__u2109_/* $VF was: spr┦℉ */(
         new sprgeja(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
      );
   }

   public static float spr_u2526__u2109_/* $VF was: spr┦℉ */(sprgeja sprgeja) {
      float f = sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() > sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         ? sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         : sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      return f / 8.0F;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static com.spire.presentation.packages.sprwvn spr_u254B__u2109_(com.spire.presentation.packages.sprxaa arg0, com.spire.presentation.packages.sprqrba arg1, com.spire.presentation.packages.sprpeja arg2, float arg3, double arg4, int arg5) {
      com.spire.presentation.packages.sprcuja recoveredValue0 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2513__u00A9_();
      com.spire.presentation.packages.sprcuja recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprgeja recoveredValue2 = ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u258C__u00B6_();
      com.spire.presentation.packages.sprgeja recoveredValue3 = recoveredValue2;
      ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u251C__u00B6_((com.spire.presentation.packages.sprpeja)(arg2));
      com.spire.presentation.packages.sprlmba recoveredValue4 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u252C__u2103_();
      com.spire.presentation.packages.sprlmba recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprpiba recoveredValue6 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2517__u2103_();
      com.spire.presentation.packages.sprpiba recoveredValue7 = com.spire.presentation.packages.sprpiba.spr_u201D_;
      com.spire.presentation.packages.sprdmba recoveredValue19;
      com.spire.presentation.packages.sprdmba recoveredValue20;
      joinrecoveredValue8: {
if (((java.lang.Object)(recoveredValue6)) != ((java.lang.Object)(recoveredValue7))) {
         com.spire.presentation.packages.sprdmba recoveredValue9 = ((com.spire.presentation.packages.sprlmba)(recoveredValue5)).spr_u222B__u3004_();
         com.spire.presentation.packages.sprdmba recoveredValue10 = recoveredValue9;
         com.spire.presentation.packages.sprdmba recoveredValue11 = ((com.spire.presentation.packages.sprlmba)(recoveredValue5)).spr_u222C__u3004_();
         com.spire.presentation.packages.sprdmba recoveredValue12 = recoveredValue11;
         recoveredValue19 = (com.spire.presentation.packages.sprdmba)(recoveredValue12);
recoveredValue20 = (com.spire.presentation.packages.sprdmba)(recoveredValue10);
         break joinrecoveredValue8;
      } else {
         com.spire.presentation.packages.sprdmba recoveredValue14 = ((com.spire.presentation.packages.sprlmba)(recoveredValue5)).spr_u2247__u3004_();
         com.spire.presentation.packages.sprdmba recoveredValue15 = recoveredValue14;
         com.spire.presentation.packages.sprdmba recoveredValue16 = ((com.spire.presentation.packages.sprlmba)(recoveredValue5)).spr_u2156__u3004_();
         com.spire.presentation.packages.sprdmba recoveredValue17 = recoveredValue16;
         recoveredValue19 = (com.spire.presentation.packages.sprdmba)(recoveredValue17);
recoveredValue20 = (com.spire.presentation.packages.sprdmba)(recoveredValue15);
         break joinrecoveredValue8;
      }
      }
      com.spire.presentation.packages.sprumba recoveredValue21 = ((com.spire.presentation.packages.sprlmba)(recoveredValue5)).spr_u2026__u3004_();
      com.spire.presentation.packages.sprumba recoveredValue22 = recoveredValue21;
      int recoveredValue23 = ((com.spire.presentation.packages.sprumba)(recoveredValue22)).spr_u2593__u00AC_();
      int recoveredValue24 = recoveredValue23;
      boolean recoveredValue25 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u232E__u2018_();
      double recoveredValue32;
      joinrecoveredValue26: {
if ((recoveredValue25 ? 1 : 0) == 0) {
         double recoveredValue27 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2551__u00A9_();
         recoveredValue32 = (double)(recoveredValue27);
         break joinrecoveredValue26;
      } else {
         double recoveredValue29 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2551__u00A9_();
         double recoveredValue30 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2021__u3004_((double)(recoveredValue29));
         recoveredValue32 = (double)(recoveredValue30);
         break joinrecoveredValue26;
      }
      }
      double recoveredValue33 = recoveredValue32;
      boolean recoveredValue34 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u232E__u2018_();
      double recoveredValue41;
      joinrecoveredValue35: {
if ((recoveredValue34 ? 1 : 0) == 0) {
         double recoveredValue36 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2510__u00A9_();
         recoveredValue41 = (double)(recoveredValue36);
         break joinrecoveredValue35;
      } else {
         double recoveredValue38 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2510__u00A9_();
         double recoveredValue39 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2021__u3004_((double)(recoveredValue38));
         recoveredValue41 = (double)(recoveredValue39);
         break joinrecoveredValue35;
      }
      }
      double recoveredValue42 = recoveredValue41;
      boolean recoveredValue43 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u232E__u2018_();
      double recoveredValue48;
      joinrecoveredValue44: {
if ((recoveredValue43 ? 1 : 0) == 0) {
         recoveredValue48 = (double)(arg4);
         break joinrecoveredValue44;
      } else {
         double recoveredValue46 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2021__u3004_((double)(arg4));
         recoveredValue48 = (double)(recoveredValue46);
         break joinrecoveredValue44;
      }
      }
      double recoveredValue49 = recoveredValue48;
      boolean recoveredValue50 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u232E__u2018_();
      double recoveredValue57;
      joinrecoveredValue51: {
if ((recoveredValue50 ? 1 : 0) == 0) {
         double recoveredValue52 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u2551__u00A9_();
         recoveredValue57 = (double)(recoveredValue52);
         break joinrecoveredValue51;
      } else {
         double recoveredValue54 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u2551__u00A9_();
         double recoveredValue55 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u2021__u3004_((double)(recoveredValue54));
         recoveredValue57 = (double)(recoveredValue55);
         break joinrecoveredValue51;
      }
      }
      double recoveredValue58 = recoveredValue57;
      boolean recoveredValue59 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u232E__u2018_();
      double recoveredValue66;
      joinrecoveredValue60: {
if ((recoveredValue59 ? 1 : 0) == 0) {
         double recoveredValue61 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u2510__u00A9_();
         recoveredValue66 = (double)(recoveredValue61);
         break joinrecoveredValue60;
      } else {
         double recoveredValue63 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u2510__u00A9_();
         double recoveredValue64 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u2021__u3004_((double)(recoveredValue63));
         recoveredValue66 = (double)(recoveredValue64);
         break joinrecoveredValue60;
      }
      }
      double recoveredValue67 = recoveredValue66;
      boolean recoveredValue68 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u232E__u2018_();
      double recoveredValue75;
      joinrecoveredValue69: {
if ((recoveredValue68 ? 1 : 0) == 0) {
         double recoveredValue70 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u2154__u2026_();
         recoveredValue75 = (double)(recoveredValue70);
         break joinrecoveredValue69;
      } else {
         double recoveredValue72 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u2154__u2026_();
         double recoveredValue73 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u2021__u3004_((double)(recoveredValue72));
         recoveredValue75 = (double)(recoveredValue73);
         break joinrecoveredValue69;
      }
      }
      double recoveredValue76 = recoveredValue75;
      com.spire.presentation.packages.sprbnba recoveredValue78 = new com.spire.presentation.packages.sprbnba();
      com.spire.presentation.packages.sprbnba recoveredValue79 = recoveredValue78;
      int recoveredValue80 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
      double recoveredValue81 = (double)(recoveredValue80);
      double recoveredValue82 = (recoveredValue67 - recoveredValue58);
      double recoveredValue83 = (recoveredValue81 / recoveredValue82);
      double recoveredValue84 = recoveredValue83;
      double recoveredValue85 = com.spire.presentation.packages.sprouba.spr_u2031__u2109_((com.spire.presentation.packages.sprumba)(recoveredValue22), (double)(recoveredValue33), (double)(recoveredValue42), (double)(recoveredValue58), (double)(recoveredValue67));
      double recoveredValue86 = recoveredValue85;
      int recoveredValue87 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u250D__uFEFF__u2014_();
      int recoveredValue88 = recoveredValue87;
      com.spire.presentation.packages.sprmmba recoveredValue90 = new com.spire.presentation.packages.sprmmba();
      com.spire.presentation.packages.sprmmba recoveredValue91 = recoveredValue90;
      com.spire.presentation.packages.sprvuba recoveredValue92 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2550__u2109_();
      com.spire.presentation.packages.sprvuba recoveredValue93 = recoveredValue92;
      double recoveredValue94 = 0.0D;
      double recoveredValue95 = 0.0D;
      int recoveredValue96 = 0;
      double recoveredValue97 = (double)(recoveredValue94);
      double recoveredValue98 = (double)(recoveredValue95);
      int recoveredValue99 = (int)(recoveredValue96);
      int recoveredValue100 = (int)(0);
      looprecoveredValue101: while (true) {
         if (recoveredValue100 >= arg5) {
            double recoveredValue102 = (double)(arg5);
            double recoveredValue103 = (recoveredValue97 / recoveredValue102);
            double recoveredValue104 = recoveredValue103;
            double recoveredValue105 = (double)(arg5);
            double recoveredValue106 = (recoveredValue98 / recoveredValue105);
            double recoveredValue107 = recoveredValue106;
            int recoveredValue108 = 0;
            int recoveredValue109 = (int)(recoveredValue108);
            int recoveredValue110 = (int)(0);
            looprecoveredValue111: while (true) {
               if (recoveredValue110 >= arg5) {
                  ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u2583__u00B6_((com.spire.presentation.packages.sprgeja)(recoveredValue3));
                  return (com.spire.presentation.packages.sprwvn)(recoveredValue79);
               } else {
                  com.spire.presentation.packages.sprloba recoveredValue112 = ((com.spire.presentation.packages.sprvuba)(recoveredValue93)).spr_u258A__u2109_((int)(recoveredValue109));
                  com.spire.presentation.packages.sprloba recoveredValue113 = recoveredValue112;
                  if (recoveredValue112 == null) {
                     int recoveredValue114 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue91), (java.lang.Object)(null));
                     int recoveredValue115 = recoveredValue109 + (1);
                     int recoveredValue116 = (int)(recoveredValue115);
                     int recoveredValue117 = (int)(recoveredValue115);
                     recoveredValue109 = recoveredValue116;
                     recoveredValue110 = recoveredValue117;
                     continue looprecoveredValue111;
                  } else {
                     boolean recoveredValue118 = ((com.spire.presentation.packages.sprloba)(recoveredValue113)).spr_u2476__u2026_();
                     if ((recoveredValue118 ? 1 : 0) != 0) {
                        int recoveredValue119 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue91), (java.lang.Object)(null));
                        int recoveredValue120 = recoveredValue109 + (1);
                        int recoveredValue121 = (int)(recoveredValue120);
                        int recoveredValue122 = (int)(recoveredValue120);
                        recoveredValue109 = recoveredValue121;
                        recoveredValue110 = recoveredValue122;
                        continue looprecoveredValue111;
                     } else {
                        boolean recoveredValue123 = ((com.spire.presentation.packages.sprloba)(recoveredValue113)).spr_u2586__u2026_();
                        if ((recoveredValue123 ? 1 : 0) != 0) {
                           int recoveredValue124 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue91), (java.lang.Object)(null));
                           int recoveredValue125 = recoveredValue109 + (1);
                           int recoveredValue126 = (int)(recoveredValue125);
                           int recoveredValue127 = (int)(recoveredValue125);
                           recoveredValue109 = recoveredValue126;
                           recoveredValue110 = recoveredValue127;
                           continue looprecoveredValue111;
                        } else {
                           double recoveredValue128 = ((com.spire.presentation.packages.sprloba)(recoveredValue113)).spr_u215F__u2026_();
                           int recoveredValue129 = (recoveredValue128 > recoveredValue42 ? 1 : recoveredValue128 == recoveredValue42 ? 0 : -1);
                           if (recoveredValue129 > 0) {
                              int recoveredValue130 = recoveredValue109 + (1);
                              int recoveredValue131 = (int)(recoveredValue130);
                              int recoveredValue132 = (int)(recoveredValue130);
                              recoveredValue109 = recoveredValue131;
                              recoveredValue110 = recoveredValue132;
                              continue looprecoveredValue111;
                           } else {
                              double recoveredValue133 = ((com.spire.presentation.packages.sprloba)(recoveredValue113)).spr_u215F__u2026_();
                              int recoveredValue134 = (recoveredValue133 < recoveredValue33 ? -1 : recoveredValue133 == recoveredValue33 ? 0 : 1);
                              if (recoveredValue134 >= 0) {
                                 double recoveredValue135 = ((com.spire.presentation.packages.sprloba)(recoveredValue113)).spr_u222E__u2018_();
                                 int recoveredValue136 = (recoveredValue135 > recoveredValue67 ? 1 : recoveredValue135 == recoveredValue67 ? 0 : -1);
                                 if (recoveredValue136 > 0) {
                                    int recoveredValue137 = recoveredValue109 + (1);
                                    int recoveredValue138 = (int)(recoveredValue137);
                                    int recoveredValue139 = (int)(recoveredValue137);
                                    recoveredValue109 = recoveredValue138;
                                    recoveredValue110 = recoveredValue139;
                                    continue looprecoveredValue111;
                                 } else {
                                    double recoveredValue140 = ((com.spire.presentation.packages.sprloba)(recoveredValue113)).spr_u222E__u2018_();
                                    int recoveredValue141 = (recoveredValue140 < recoveredValue58 ? -1 : recoveredValue140 == recoveredValue58 ? 0 : 1);
                                    if (recoveredValue141 >= 0) {
                                       float recoveredValue142 = (float)(recoveredValue84);
                                       double recoveredValue143 = (double)(recoveredValue142);
                                       double recoveredValue144 = ((com.spire.presentation.packages.sprloba)(recoveredValue113)).spr_u222E__u2018_();
                                       double recoveredValue145 = (recoveredValue144 - recoveredValue58);
                                       double recoveredValue146 = (recoveredValue143 * recoveredValue145);
                                       double recoveredValue147 = recoveredValue146;
                                       boolean recoveredValue148 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u2022__u2018_();
                                       double recoveredValue162;
                                       joinrecoveredValue149: {
                                 if ((recoveredValue148 ? 1 : 0) == 0) {
                                          int recoveredValue150 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2546__uFEFF__u2014_();
                                          double recoveredValue151 = (double)(recoveredValue150);
                                          double recoveredValue152 = (recoveredValue151 + recoveredValue147);
                                          double recoveredValue153 = recoveredValue152;
                                          recoveredValue162 = (double)(recoveredValue153);
                                          break joinrecoveredValue149;
                                       } else {
                                          int recoveredValue155 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2546__uFEFF__u2014_();
                                          int recoveredValue156 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
                                          int recoveredValue157 = (recoveredValue155 + recoveredValue156);
                                          double recoveredValue158 = (double)(recoveredValue157);
                                          double recoveredValue159 = (recoveredValue158 - recoveredValue147);
                                          double recoveredValue160 = recoveredValue159;
                                          recoveredValue162 = (double)(recoveredValue160);
                                          break joinrecoveredValue149;
                                       }
                                       }
                                       double recoveredValue163 = (double)(arg3);
                                       double recoveredValue164 = recoveredValue163;
                                       double recoveredValue165 = ((com.spire.presentation.packages.sprloba)(recoveredValue113)).spr_u215F__u2026_();
                                       double recoveredValue166 = (recoveredValue165 - recoveredValue49);
                                       double recoveredValue167 = (recoveredValue42 - recoveredValue33);
                                       double recoveredValue168 = (recoveredValue166 / recoveredValue167);
                                       int recoveredValue169 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                       double recoveredValue170 = (double)(recoveredValue169);
                                       double recoveredValue171 = (recoveredValue168 * recoveredValue170);
                                       double recoveredValue172 = recoveredValue171;
                                       com.spire.presentation.packages.sprrtba recoveredValue173 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2523__u2103_();
                                       com.spire.presentation.packages.sprrtba recoveredValue174 = recoveredValue173;
                                       com.spire.presentation.packages.sprsuja recoveredValue177 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(arg3));
                                       com.spire.presentation.packages.sprsuja recoveredValue178 = recoveredValue177;
                                       float recoveredValue179 = 0.0F;
                                       float recoveredValue180 = 0.0F;
                                       if (recoveredValue174 == null) {
                                          com.spire.presentation.packages.sprokba recoveredValue181 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u2583_();
                                          com.spire.presentation.packages.sprokba recoveredValue182 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                          joinrecoveredValue183: {
                                    if (((java.lang.Object)(recoveredValue181)) == ((java.lang.Object)(recoveredValue182))) {
                                             
                                             break joinrecoveredValue183;
                                          } else {
                                             ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue179), (float)(recoveredValue180));
                                             
                                             break joinrecoveredValue183;
                                          }
                                          }
                                          com.spire.presentation.packages.sprrtba recoveredValue186 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2514__u2109_();
                                          com.spire.presentation.packages.sprrtba recoveredValue187 = recoveredValue186;
                                          float recoveredValue188 = 0.0F;
                                          float recoveredValue189 = 0.0F;
                                          if (recoveredValue187 == null) {
                                             com.spire.presentation.packages.sprokba recoveredValue190 = ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u2583_();
                                             com.spire.presentation.packages.sprokba recoveredValue191 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                             joinrecoveredValue192: {
                                       if (((java.lang.Object)(recoveredValue190)) == ((java.lang.Object)(recoveredValue191))) {
                                                
                                                break joinrecoveredValue192;
                                             } else {
                                                ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue188), (float)(recoveredValue189));
                                                
                                                break joinrecoveredValue192;
                                             }
                                             }
                                             boolean recoveredValue195 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                             double recoveredValue203;
                                             joinrecoveredValue196: {
                                       if ((recoveredValue195 ? 1 : 0) != 0) {
                                                double recoveredValue197 = (recoveredValue164 + recoveredValue172);
                                                double recoveredValue198 = recoveredValue197;
                                                recoveredValue203 = (double)(recoveredValue198);
                                                break joinrecoveredValue196;
                                             } else {
                                                double recoveredValue200 = (recoveredValue164 - recoveredValue172);
                                                double recoveredValue201 = recoveredValue200;
                                                recoveredValue203 = (double)(recoveredValue201);
                                                break joinrecoveredValue196;
                                             }
                                             }
                                             com.spire.presentation.packages.sprsuja recoveredValue207 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue203))));
                                             com.spire.presentation.packages.sprsuja recoveredValue208 = recoveredValue207;
                                             float recoveredValue209 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                             int recoveredValue210 = (int)(recoveredValue209);
                                             boolean recoveredValue211 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue208), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue210));
                                             joinrecoveredValue212: {
                                       if ((recoveredValue211 ? 1 : 0) == 0) {
                                                
                                                break joinrecoveredValue212;
                                             } else {
                                                java.lang.Object[] recoveredValue214 = new java.lang.Object[4];
                                                java.lang.Object[] recoveredValue215 = recoveredValue214;
                                                java.lang.Integer recoveredValue216 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                ((java.lang.Object[])(recoveredValue215))[0] = recoveredValue216;
                                                java.lang.Integer recoveredValue217 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                ((java.lang.Object[])(recoveredValue215))[1] = recoveredValue217;
                                                ((java.lang.Object[])(recoveredValue215))[2] = recoveredValue208;
                                                ((java.lang.Object[])(recoveredValue215))[3] = recoveredValue20;
                                                int recoveredValue218 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue215));
                                                
                                                break joinrecoveredValue212;
                                             }
                                             }
                                             int recoveredValue220 = recoveredValue109 + (1);
                                             int recoveredValue221 = (int)(recoveredValue220);
                                             int recoveredValue222 = (int)(recoveredValue220);
                                             recoveredValue109 = recoveredValue221;
                                             recoveredValue110 = recoveredValue222;
                                             continue looprecoveredValue111;
                                          } else {
                                             int[] recoveredValue223 = com.spire.presentation.packages.sprjpba.spr_u2031_;
                                             com.spire.presentation.packages.sprokba recoveredValue224 = ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u2583_();
                                             int recoveredValue225 = ((com.spire.presentation.packages.sprokba)(recoveredValue224)).ordinal();
                                             int recoveredValue226 = recoveredValue223[recoveredValue225];
                                             switch ((int)(recoveredValue226)) {
                                                case 1: {
                                                float recoveredValue227 = (float)(recoveredValue188);
                                                float recoveredValue228 = (float)(recoveredValue189);
                                                com.spire.presentation.packages.sprpeja recoveredValue229 = (com.spire.presentation.packages.sprpeja)(arg2);
                                                looprecoveredValue230: while (true) {
                                                   if (0 != 0) {
                                                      float recoveredValue231 = (float)(recoveredValue227);
                                                      float recoveredValue232 = (float)(recoveredValue228);
                                                      com.spire.presentation.packages.sprpeja recoveredValue233 = (com.spire.presentation.packages.sprpeja)(recoveredValue229);
                                                      recoveredValue227 = recoveredValue231;
                                                      recoveredValue228 = recoveredValue232;
                                                      recoveredValue229 = recoveredValue233;
                                                      continue looprecoveredValue230;
                                                   } else {
                                                      int recoveredValue234 = ((com.spire.presentation.packages.sprpeja)(recoveredValue229)).spr_u2525__uFEFF__u2014_();
                                                      com.spire.presentation.packages.sprwvn recoveredValue235 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                      int recoveredValue236 = ((com.spire.presentation.packages.sprwvn)(recoveredValue235)).size();
                                                      int recoveredValue237 = (recoveredValue236 - 1);
                                                      int recoveredValue238 = (recoveredValue234 / recoveredValue237);
                                                      double recoveredValue239 = (double)(recoveredValue238);
                                                      double recoveredValue240 = ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_uFE3C__u2026_();
                                                      double recoveredValue241 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                      double recoveredValue242 = (recoveredValue240 / recoveredValue241);
                                                      double recoveredValue243 = (recoveredValue239 * recoveredValue242);
                                                      java.lang.String recoveredValue244 = java.lang.String.valueOf((double)(recoveredValue243));
                                                      float recoveredValue245 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue244));
                                                      float recoveredValue246 = recoveredValue245;
                                                      float recoveredValue247 = recoveredValue245;
                                                      com.spire.presentation.packages.sprokba recoveredValue248 = ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u2583_();
                                                      com.spire.presentation.packages.sprokba recoveredValue249 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                      joinrecoveredValue250: {
                                                if (((java.lang.Object)(recoveredValue248)) == ((java.lang.Object)(recoveredValue249))) {
                                                         
                                                         break joinrecoveredValue250;
                                                      } else {
                                                         ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue246), (float)(recoveredValue247));
                                                         
                                                         break joinrecoveredValue250;
                                                      }
                                                      }
                                                      boolean recoveredValue253 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                      double recoveredValue261;
                                                      joinrecoveredValue254: {
                                                if ((recoveredValue253 ? 1 : 0) != 0) {
                                                         double recoveredValue255 = (recoveredValue164 + recoveredValue172);
                                                         double recoveredValue256 = recoveredValue255;
                                                         recoveredValue261 = (double)(recoveredValue256);
                                                         break joinrecoveredValue254;
                                                      } else {
                                                         double recoveredValue258 = (recoveredValue164 - recoveredValue172);
                                                         double recoveredValue259 = recoveredValue258;
                                                         recoveredValue261 = (double)(recoveredValue259);
                                                         break joinrecoveredValue254;
                                                      }
                                                      }
                                                      com.spire.presentation.packages.sprsuja recoveredValue265 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue261))));
                                                      com.spire.presentation.packages.sprsuja recoveredValue266 = recoveredValue265;
                                                      float recoveredValue267 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                      int recoveredValue268 = (int)(recoveredValue267);
                                                      boolean recoveredValue269 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue266), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue268));
                                                      joinrecoveredValue270: {
                                                if ((recoveredValue269 ? 1 : 0) == 0) {
                                                         
                                                         break joinrecoveredValue270;
                                                      } else {
                                                         java.lang.Object[] recoveredValue272 = new java.lang.Object[4];
                                                         java.lang.Object[] recoveredValue273 = recoveredValue272;
                                                         java.lang.Integer recoveredValue274 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                         ((java.lang.Object[])(recoveredValue273))[0] = recoveredValue274;
                                                         java.lang.Integer recoveredValue275 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                         ((java.lang.Object[])(recoveredValue273))[1] = recoveredValue275;
                                                         ((java.lang.Object[])(recoveredValue273))[2] = recoveredValue266;
                                                         ((java.lang.Object[])(recoveredValue273))[3] = recoveredValue20;
                                                         int recoveredValue276 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue273));
                                                         
                                                         break joinrecoveredValue270;
                                                      }
                                                      }
                                                      int recoveredValue278 = recoveredValue109 + (1);
                                                      int recoveredValue279 = (int)(recoveredValue278);
                                                      int recoveredValue280 = (int)(recoveredValue278);
                                                      recoveredValue109 = recoveredValue279;
                                                      recoveredValue110 = recoveredValue280;
                                                      continue looprecoveredValue111;
                                                   }
                                                }
                                                }
                                                case 2: {
                                                int recoveredValue281 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                com.spire.presentation.packages.sprwvn recoveredValue282 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                int recoveredValue283 = ((com.spire.presentation.packages.sprwvn)(recoveredValue282)).size();
                                                int recoveredValue284 = (recoveredValue283 - 1);
                                                int recoveredValue285 = (recoveredValue281 / recoveredValue284);
                                                double recoveredValue286 = (double)(recoveredValue285);
                                                double recoveredValue287 = ((com.spire.presentation.packages.sprloba)(recoveredValue113)).spr_u215F__u2026_();
                                                double recoveredValue288 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                double recoveredValue289 = (recoveredValue287 / recoveredValue288);
                                                double recoveredValue290 = ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_uFE3C__u2026_();
                                                double recoveredValue291 = (recoveredValue290 / 100.0D);
                                                double recoveredValue292 = (recoveredValue289 * recoveredValue291);
                                                double recoveredValue293 = (recoveredValue286 * recoveredValue292);
                                                java.lang.String recoveredValue294 = java.lang.String.valueOf((double)(recoveredValue293));
                                                float recoveredValue295 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue294));
                                                float recoveredValue296 = recoveredValue295;
                                                float recoveredValue297 = recoveredValue295;
                                                com.spire.presentation.packages.sprokba recoveredValue298 = ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u2583_();
                                                com.spire.presentation.packages.sprokba recoveredValue299 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                joinrecoveredValue300: {
                                          if (((java.lang.Object)(recoveredValue298)) == ((java.lang.Object)(recoveredValue299))) {
                                                   
                                                   break joinrecoveredValue300;
                                                } else {
                                                   ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue296), (float)(recoveredValue297));
                                                   
                                                   break joinrecoveredValue300;
                                                }
                                                }
                                                boolean recoveredValue303 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                double recoveredValue311;
                                                joinrecoveredValue304: {
                                          if ((recoveredValue303 ? 1 : 0) != 0) {
                                                   double recoveredValue305 = (recoveredValue164 + recoveredValue172);
                                                   double recoveredValue306 = recoveredValue305;
                                                   recoveredValue311 = (double)(recoveredValue306);
                                                   break joinrecoveredValue304;
                                                } else {
                                                   double recoveredValue308 = (recoveredValue164 - recoveredValue172);
                                                   double recoveredValue309 = recoveredValue308;
                                                   recoveredValue311 = (double)(recoveredValue309);
                                                   break joinrecoveredValue304;
                                                }
                                                }
                                                com.spire.presentation.packages.sprsuja recoveredValue315 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue311))));
                                                com.spire.presentation.packages.sprsuja recoveredValue316 = recoveredValue315;
                                                float recoveredValue317 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                int recoveredValue318 = (int)(recoveredValue317);
                                                boolean recoveredValue319 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue316), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue318));
                                                joinrecoveredValue320: {
                                          if ((recoveredValue319 ? 1 : 0) == 0) {
                                                   
                                                   break joinrecoveredValue320;
                                                } else {
                                                   java.lang.Object[] recoveredValue322 = new java.lang.Object[4];
                                                   java.lang.Object[] recoveredValue323 = recoveredValue322;
                                                   java.lang.Integer recoveredValue324 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                   ((java.lang.Object[])(recoveredValue323))[0] = recoveredValue324;
                                                   java.lang.Integer recoveredValue325 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                   ((java.lang.Object[])(recoveredValue323))[1] = recoveredValue325;
                                                   ((java.lang.Object[])(recoveredValue323))[2] = recoveredValue316;
                                                   ((java.lang.Object[])(recoveredValue323))[3] = recoveredValue20;
                                                   int recoveredValue326 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue323));
                                                   
                                                   break joinrecoveredValue320;
                                                }
                                                }
                                                int recoveredValue328 = recoveredValue109 + (1);
                                                int recoveredValue329 = (int)(recoveredValue328);
                                                int recoveredValue330 = (int)(recoveredValue328);
                                                recoveredValue109 = recoveredValue329;
                                                recoveredValue110 = recoveredValue330;
                                                continue looprecoveredValue111;
                                                }
                                                case 3: {
                                                double recoveredValue331 = 0.0D;
                                                double recoveredValue332 = (double)(recoveredValue331);
                                                double recoveredValue348;
                                                tryExitrecoveredValue333: {
                                          try {
                                                   com.spire.presentation.packages.sprvz recoveredValue334 = ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u2156__u2026_();
                                                   int recoveredValue335 = ((com.spire.presentation.packages.sprvz)(recoveredValue334)).size();
                                                   double recoveredValue342;
                                                   joinrecoveredValue336: {
                                             if (recoveredValue335 <= recoveredValue109) {
                                                      recoveredValue342 = (double)(0.0D);
                                                      break joinrecoveredValue336;
                                                   } else {
                                                      com.spire.presentation.packages.sprvz recoveredValue338 = ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u2156__u2026_();
                                                      java.lang.Object recoveredValue339 = ((com.spire.presentation.packages.sprvz)(recoveredValue338)).spr_u232C__u00A9_((int)(recoveredValue109));
                                                      double recoveredValue340 = com.spire.presentation.packages.sprpkja.spr_u250A__u2019_((java.lang.Object)(recoveredValue339));
                                                      recoveredValue342 = (double)(recoveredValue340);
                                                      break joinrecoveredValue336;
                                                   }
                                                   }
                                                   double recoveredValue343 = recoveredValue342;
                                                   recoveredValue332 = (double)(recoveredValue343);
                                                   recoveredValue348 = (double)(recoveredValue343);
                                                   break tryExitrecoveredValue333;
                                                } catch (java.lang.Exception recoveredValue345) {
                                                   double recoveredValue346 = recoveredValue332;
                                                   com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue345));
                                                   recoveredValue348 = (double)(recoveredValue346);
                                                   break tryExitrecoveredValue333;
                                                }
                                                }
                                                int recoveredValue349 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                com.spire.presentation.packages.sprwvn recoveredValue350 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                int recoveredValue351 = ((com.spire.presentation.packages.sprwvn)(recoveredValue350)).size();
                                                int recoveredValue352 = (recoveredValue351 - 1);
                                                int recoveredValue353 = (recoveredValue349 / recoveredValue352);
                                                double recoveredValue354 = (double)(recoveredValue353);
                                                double recoveredValue355 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                double recoveredValue356 = (recoveredValue348 / recoveredValue355);
                                                double recoveredValue357 = (recoveredValue354 * recoveredValue356);
                                                java.lang.String recoveredValue358 = java.lang.String.valueOf((double)(recoveredValue357));
                                                float recoveredValue359 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue358));
                                                float recoveredValue360 = recoveredValue359;
                                                double recoveredValue361 = (double)(recoveredValue348);
                                                double recoveredValue377;
                                                tryExitrecoveredValue362: {
                                          try {
                                                   com.spire.presentation.packages.sprvz recoveredValue363 = ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u233E__u2018_();
                                                   int recoveredValue364 = ((com.spire.presentation.packages.sprvz)(recoveredValue363)).size();
                                                   double recoveredValue371;
                                                   joinrecoveredValue365: {
                                             if (recoveredValue364 <= recoveredValue109) {
                                                      recoveredValue371 = (double)(0.0D);
                                                      break joinrecoveredValue365;
                                                   } else {
                                                      com.spire.presentation.packages.sprvz recoveredValue367 = ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u233E__u2018_();
                                                      java.lang.Object recoveredValue368 = ((com.spire.presentation.packages.sprvz)(recoveredValue367)).spr_u232C__u00A9_((int)(recoveredValue109));
                                                      double recoveredValue369 = com.spire.presentation.packages.sprpkja.spr_u250A__u2019_((java.lang.Object)(recoveredValue368));
                                                      recoveredValue371 = (double)(recoveredValue369);
                                                      break joinrecoveredValue365;
                                                   }
                                                   }
                                                   double recoveredValue372 = recoveredValue371;
                                                   recoveredValue361 = (double)(recoveredValue372);
                                                   recoveredValue377 = (double)(recoveredValue372);
                                                   break tryExitrecoveredValue362;
                                                } catch (java.lang.Exception recoveredValue374) {
                                                   double recoveredValue375 = recoveredValue361;
                                                   com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue374));
                                                   recoveredValue377 = (double)(recoveredValue375);
                                                   break tryExitrecoveredValue362;
                                                }
                                                }
                                                int recoveredValue378 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                com.spire.presentation.packages.sprwvn recoveredValue379 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                int recoveredValue380 = ((com.spire.presentation.packages.sprwvn)(recoveredValue379)).size();
                                                int recoveredValue381 = (recoveredValue380 - 1);
                                                int recoveredValue382 = (recoveredValue378 / recoveredValue381);
                                                double recoveredValue383 = (double)(recoveredValue382);
                                                double recoveredValue384 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                double recoveredValue385 = (recoveredValue377 / recoveredValue384);
                                                double recoveredValue386 = (recoveredValue383 * recoveredValue385);
                                                java.lang.String recoveredValue387 = java.lang.String.valueOf((double)(recoveredValue386));
                                                float recoveredValue388 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue387));
                                                float recoveredValue389 = recoveredValue388;
                                                com.spire.presentation.packages.sprokba recoveredValue390 = ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u2583_();
                                                com.spire.presentation.packages.sprokba recoveredValue391 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                joinrecoveredValue392: {
                                          if (((java.lang.Object)(recoveredValue390)) == ((java.lang.Object)(recoveredValue391))) {
                                                   
                                                   break joinrecoveredValue392;
                                                } else {
                                                   ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue360), (float)(recoveredValue389));
                                                   
                                                   break joinrecoveredValue392;
                                                }
                                                }
                                                boolean recoveredValue395 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                double recoveredValue403;
                                                joinrecoveredValue396: {
                                          if ((recoveredValue395 ? 1 : 0) != 0) {
                                                   double recoveredValue397 = (recoveredValue164 + recoveredValue172);
                                                   double recoveredValue398 = recoveredValue397;
                                                   recoveredValue403 = (double)(recoveredValue398);
                                                   break joinrecoveredValue396;
                                                } else {
                                                   double recoveredValue400 = (recoveredValue164 - recoveredValue172);
                                                   double recoveredValue401 = recoveredValue400;
                                                   recoveredValue403 = (double)(recoveredValue401);
                                                   break joinrecoveredValue396;
                                                }
                                                }
                                                com.spire.presentation.packages.sprsuja recoveredValue407 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue403))));
                                                com.spire.presentation.packages.sprsuja recoveredValue408 = recoveredValue407;
                                                float recoveredValue409 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                int recoveredValue410 = (int)(recoveredValue409);
                                                boolean recoveredValue411 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue408), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue410));
                                                joinrecoveredValue412: {
                                          if ((recoveredValue411 ? 1 : 0) == 0) {
                                                   
                                                   break joinrecoveredValue412;
                                                } else {
                                                   java.lang.Object[] recoveredValue414 = new java.lang.Object[4];
                                                   java.lang.Object[] recoveredValue415 = recoveredValue414;
                                                   java.lang.Integer recoveredValue416 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                   ((java.lang.Object[])(recoveredValue415))[0] = recoveredValue416;
                                                   java.lang.Integer recoveredValue417 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                   ((java.lang.Object[])(recoveredValue415))[1] = recoveredValue417;
                                                   ((java.lang.Object[])(recoveredValue415))[2] = recoveredValue408;
                                                   ((java.lang.Object[])(recoveredValue415))[3] = recoveredValue20;
                                                   int recoveredValue418 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue415));
                                                   
                                                   break joinrecoveredValue412;
                                                }
                                                }
                                                int recoveredValue420 = recoveredValue109 + (1);
                                                int recoveredValue421 = (int)(recoveredValue420);
                                                int recoveredValue422 = (int)(recoveredValue420);
                                                recoveredValue109 = recoveredValue421;
                                                recoveredValue110 = recoveredValue422;
                                                continue looprecoveredValue111;
                                                }
                                                case 4: {
                                                int recoveredValue423 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                com.spire.presentation.packages.sprwvn recoveredValue424 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                int recoveredValue425 = ((com.spire.presentation.packages.sprwvn)(recoveredValue424)).size();
                                                int recoveredValue426 = (recoveredValue425 - 1);
                                                int recoveredValue427 = (recoveredValue423 / recoveredValue426);
                                                double recoveredValue428 = (double)(recoveredValue427);
                                                double recoveredValue429 = (recoveredValue428 * recoveredValue107);
                                                double recoveredValue430 = ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_uFE3C__u2026_();
                                                double recoveredValue431 = (recoveredValue429 * recoveredValue430);
                                                java.lang.String recoveredValue432 = java.lang.String.valueOf((double)(recoveredValue431));
                                                float recoveredValue433 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue432));
                                                float recoveredValue434 = recoveredValue433;
                                                float recoveredValue435 = recoveredValue433;
                                                double recoveredValue436 = (recoveredValue107 - recoveredValue49);
                                                double recoveredValue437 = (recoveredValue42 - recoveredValue33);
                                                double recoveredValue438 = (recoveredValue436 / recoveredValue437);
                                                int recoveredValue439 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                double recoveredValue440 = (double)(recoveredValue439);
                                                double recoveredValue441 = (recoveredValue438 * recoveredValue440);
                                                float recoveredValue442 = (float)(recoveredValue441);
                                                int recoveredValue443 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u3181_();
                                                int recoveredValue444 = (recoveredValue443 / arg5);
                                                float recoveredValue445 = (float)(recoveredValue444);
                                                float recoveredValue446 = (recoveredValue442 - recoveredValue445);
                                                float recoveredValue447 = recoveredValue446;
                                                com.spire.presentation.packages.sprsuja recoveredValue450 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2546__uFEFF__u2014_())), (float)(recoveredValue447));
                                                com.spire.presentation.packages.sprsuja recoveredValue451 = recoveredValue450;
                                                ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue451), (float)(recoveredValue434), (float)(recoveredValue435));
                                                com.spire.presentation.packages.sprokba recoveredValue452 = ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u2583_();
                                                com.spire.presentation.packages.sprokba recoveredValue453 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                joinrecoveredValue454: {
                                          if (((java.lang.Object)(recoveredValue452)) == ((java.lang.Object)(recoveredValue453))) {
                                                   
                                                   break joinrecoveredValue454;
                                                } else {
                                                   ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue434), (float)(recoveredValue435));
                                                   
                                                   break joinrecoveredValue454;
                                                }
                                                }
                                                boolean recoveredValue457 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                double recoveredValue465;
                                                joinrecoveredValue458: {
                                          if ((recoveredValue457 ? 1 : 0) != 0) {
                                                   double recoveredValue459 = (recoveredValue164 + recoveredValue172);
                                                   double recoveredValue460 = recoveredValue459;
                                                   recoveredValue465 = (double)(recoveredValue460);
                                                   break joinrecoveredValue458;
                                                } else {
                                                   double recoveredValue462 = (recoveredValue164 - recoveredValue172);
                                                   double recoveredValue463 = recoveredValue462;
                                                   recoveredValue465 = (double)(recoveredValue463);
                                                   break joinrecoveredValue458;
                                                }
                                                }
                                                com.spire.presentation.packages.sprsuja recoveredValue469 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue465))));
                                                com.spire.presentation.packages.sprsuja recoveredValue470 = recoveredValue469;
                                                float recoveredValue471 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                int recoveredValue472 = (int)(recoveredValue471);
                                                boolean recoveredValue473 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue470), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue472));
                                                joinrecoveredValue474: {
                                          if ((recoveredValue473 ? 1 : 0) == 0) {
                                                   
                                                   break joinrecoveredValue474;
                                                } else {
                                                   java.lang.Object[] recoveredValue476 = new java.lang.Object[4];
                                                   java.lang.Object[] recoveredValue477 = recoveredValue476;
                                                   java.lang.Integer recoveredValue478 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                   ((java.lang.Object[])(recoveredValue477))[0] = recoveredValue478;
                                                   java.lang.Integer recoveredValue479 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                   ((java.lang.Object[])(recoveredValue477))[1] = recoveredValue479;
                                                   ((java.lang.Object[])(recoveredValue477))[2] = recoveredValue470;
                                                   ((java.lang.Object[])(recoveredValue477))[3] = recoveredValue20;
                                                   int recoveredValue480 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue477));
                                                   
                                                   break joinrecoveredValue474;
                                                }
                                                }
                                                int recoveredValue482 = recoveredValue109 + (1);
                                                int recoveredValue483 = (int)(recoveredValue482);
                                                int recoveredValue484 = (int)(recoveredValue482);
                                                recoveredValue109 = recoveredValue483;
                                                recoveredValue110 = recoveredValue484;
                                                continue looprecoveredValue111;
                                                }
                                                case 5: {
                                                int recoveredValue485 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                int recoveredValue486 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
                                                float recoveredValue508;
                                                float recoveredValue509;
                                                joinrecoveredValue487: {
                                          if (recoveredValue485 <= recoveredValue486) {
                                                   int recoveredValue488 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue489 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue490 = ((com.spire.presentation.packages.sprwvn)(recoveredValue489)).size();
                                                   int recoveredValue491 = (recoveredValue490 - 1);
                                                   int recoveredValue492 = (recoveredValue488 / recoveredValue491);
                                                   double recoveredValue493 = (double)(recoveredValue492);
                                                   double recoveredValue494 = (recoveredValue493 * 1.2D);
                                                   float recoveredValue495 = (float)(recoveredValue494);
                                                   float recoveredValue496 = recoveredValue495;
                                                   recoveredValue508 = (float)(recoveredValue496);
                                          recoveredValue509 = (float)(recoveredValue495);
                                                   break joinrecoveredValue487;
                                                } else {
                                                   int recoveredValue498 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue499 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue500 = ((com.spire.presentation.packages.sprwvn)(recoveredValue499)).size();
                                                   int recoveredValue501 = (recoveredValue500 - 1);
                                                   int recoveredValue502 = (recoveredValue498 / recoveredValue501);
                                                   double recoveredValue503 = (double)(recoveredValue502);
                                                   double recoveredValue504 = (recoveredValue503 * 0.8D);
                                                   float recoveredValue505 = (float)(recoveredValue504);
                                                   float recoveredValue506 = recoveredValue505;
                                                   recoveredValue508 = (float)(recoveredValue506);
                                          recoveredValue509 = (float)(recoveredValue505);
                                                   break joinrecoveredValue487;
                                                }
                                                }
                                                float recoveredValue510 = recoveredValue509;
                                                com.spire.presentation.packages.sprokba recoveredValue511 = ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u2583_();
                                                com.spire.presentation.packages.sprokba recoveredValue512 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                joinrecoveredValue513: {
                                          if (((java.lang.Object)(recoveredValue511)) == ((java.lang.Object)(recoveredValue512))) {
                                                   
                                                   break joinrecoveredValue513;
                                                } else {
                                                   ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue508), (float)(recoveredValue510));
                                                   
                                                   break joinrecoveredValue513;
                                                }
                                                }
                                                boolean recoveredValue516 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                double recoveredValue524;
                                                joinrecoveredValue517: {
                                          if ((recoveredValue516 ? 1 : 0) != 0) {
                                                   double recoveredValue518 = (recoveredValue164 + recoveredValue172);
                                                   double recoveredValue519 = recoveredValue518;
                                                   recoveredValue524 = (double)(recoveredValue519);
                                                   break joinrecoveredValue517;
                                                } else {
                                                   double recoveredValue521 = (recoveredValue164 - recoveredValue172);
                                                   double recoveredValue522 = recoveredValue521;
                                                   recoveredValue524 = (double)(recoveredValue522);
                                                   break joinrecoveredValue517;
                                                }
                                                }
                                                com.spire.presentation.packages.sprsuja recoveredValue528 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue524))));
                                                com.spire.presentation.packages.sprsuja recoveredValue529 = recoveredValue528;
                                                float recoveredValue530 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                int recoveredValue531 = (int)(recoveredValue530);
                                                boolean recoveredValue532 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue529), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue531));
                                                joinrecoveredValue533: {
                                          if ((recoveredValue532 ? 1 : 0) == 0) {
                                                   
                                                   break joinrecoveredValue533;
                                                } else {
                                                   java.lang.Object[] recoveredValue535 = new java.lang.Object[4];
                                                   java.lang.Object[] recoveredValue536 = recoveredValue535;
                                                   java.lang.Integer recoveredValue537 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                   ((java.lang.Object[])(recoveredValue536))[0] = recoveredValue537;
                                                   java.lang.Integer recoveredValue538 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                   ((java.lang.Object[])(recoveredValue536))[1] = recoveredValue538;
                                                   ((java.lang.Object[])(recoveredValue536))[2] = recoveredValue529;
                                                   ((java.lang.Object[])(recoveredValue536))[3] = recoveredValue20;
                                                   int recoveredValue539 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue536));
                                                   
                                                   break joinrecoveredValue533;
                                                }
                                                }
                                                int recoveredValue541 = recoveredValue109 + (1);
                                                int recoveredValue542 = (int)(recoveredValue541);
                                                int recoveredValue543 = (int)(recoveredValue541);
                                                recoveredValue109 = recoveredValue542;
                                                recoveredValue110 = recoveredValue543;
                                                continue looprecoveredValue111;
                                                }
                                                default: {
                                                com.spire.presentation.packages.sprokba recoveredValue544 = ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u2583_();
                                                com.spire.presentation.packages.sprokba recoveredValue545 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                joinrecoveredValue546: {
                                          if (((java.lang.Object)(recoveredValue544)) == ((java.lang.Object)(recoveredValue545))) {
                                                   
                                                   break joinrecoveredValue546;
                                                } else {
                                                   ((com.spire.presentation.packages.sprrtba)(recoveredValue187)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue188), (float)(recoveredValue189));
                                                   
                                                   break joinrecoveredValue546;
                                                }
                                                }
                                                boolean recoveredValue549 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                double recoveredValue557;
                                                joinrecoveredValue550: {
                                          if ((recoveredValue549 ? 1 : 0) != 0) {
                                                   double recoveredValue551 = (recoveredValue164 + recoveredValue172);
                                                   double recoveredValue552 = recoveredValue551;
                                                   recoveredValue557 = (double)(recoveredValue552);
                                                   break joinrecoveredValue550;
                                                } else {
                                                   double recoveredValue554 = (recoveredValue164 - recoveredValue172);
                                                   double recoveredValue555 = recoveredValue554;
                                                   recoveredValue557 = (double)(recoveredValue555);
                                                   break joinrecoveredValue550;
                                                }
                                                }
                                                com.spire.presentation.packages.sprsuja recoveredValue561 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue557))));
                                                com.spire.presentation.packages.sprsuja recoveredValue562 = recoveredValue561;
                                                float recoveredValue563 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                int recoveredValue564 = (int)(recoveredValue563);
                                                boolean recoveredValue565 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue562), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue564));
                                                joinrecoveredValue566: {
                                          if ((recoveredValue565 ? 1 : 0) == 0) {
                                                   
                                                   break joinrecoveredValue566;
                                                } else {
                                                   java.lang.Object[] recoveredValue568 = new java.lang.Object[4];
                                                   java.lang.Object[] recoveredValue569 = recoveredValue568;
                                                   java.lang.Integer recoveredValue570 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                   ((java.lang.Object[])(recoveredValue569))[0] = recoveredValue570;
                                                   java.lang.Integer recoveredValue571 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                   ((java.lang.Object[])(recoveredValue569))[1] = recoveredValue571;
                                                   ((java.lang.Object[])(recoveredValue569))[2] = recoveredValue562;
                                                   ((java.lang.Object[])(recoveredValue569))[3] = recoveredValue20;
                                                   int recoveredValue572 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue569));
                                                   
                                                   break joinrecoveredValue566;
                                                }
                                                }
                                                int recoveredValue574 = recoveredValue109 + (1);
                                                int recoveredValue575 = (int)(recoveredValue574);
                                                int recoveredValue576 = (int)(recoveredValue574);
                                                recoveredValue109 = recoveredValue575;
                                                recoveredValue110 = recoveredValue576;
                                                continue looprecoveredValue111;
                                                }
                                             }
                                          }
                                       } else {
                                          int[] recoveredValue577 = com.spire.presentation.packages.sprjpba.spr_u2031_;
                                          com.spire.presentation.packages.sprokba recoveredValue578 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u2583_();
                                          int recoveredValue579 = ((com.spire.presentation.packages.sprokba)(recoveredValue578)).ordinal();
                                          int recoveredValue580 = recoveredValue577[recoveredValue579];
                                          switch ((int)(recoveredValue580)) {
                                             case 1: {
                                             float recoveredValue581 = (float)(recoveredValue179);
                                             float recoveredValue582 = (float)(recoveredValue180);
                                             com.spire.presentation.packages.sprpeja recoveredValue583 = (com.spire.presentation.packages.sprpeja)(arg2);
                                             looprecoveredValue584: while (true) {
                                                if (0 != 0) {
                                                   float recoveredValue585 = (float)(recoveredValue581);
                                                   float recoveredValue586 = (float)(recoveredValue582);
                                                   com.spire.presentation.packages.sprpeja recoveredValue587 = (com.spire.presentation.packages.sprpeja)(recoveredValue583);
                                                   recoveredValue581 = recoveredValue585;
                                                   recoveredValue582 = recoveredValue586;
                                                   recoveredValue583 = recoveredValue587;
                                                   continue looprecoveredValue584;
                                                } else {
                                                   int recoveredValue588 = ((com.spire.presentation.packages.sprpeja)(recoveredValue583)).spr_u222B__u00AC_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue589 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u00AC_;
                                                   int recoveredValue590 = ((com.spire.presentation.packages.sprwvn)(recoveredValue589)).size();
                                                   int recoveredValue591 = (recoveredValue590 - 1);
                                                   int recoveredValue592 = (recoveredValue588 / recoveredValue591);
                                                   double recoveredValue593 = (double)(recoveredValue592);
                                                   double recoveredValue594 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_uFE3C__u2026_();
                                                   double recoveredValue595 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u2154__u2026_();
                                                   double recoveredValue596 = (recoveredValue594 / recoveredValue595);
                                                   double recoveredValue597 = (recoveredValue593 * recoveredValue596);
                                                   java.lang.String recoveredValue598 = java.lang.String.valueOf((double)(recoveredValue597));
                                                   float recoveredValue599 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue598));
                                                   float recoveredValue600 = recoveredValue599;
                                                   float recoveredValue601 = recoveredValue599;
                                                   com.spire.presentation.packages.sprokba recoveredValue602 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue603 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue604: {
                                             if (((java.lang.Object)(recoveredValue602)) == ((java.lang.Object)(recoveredValue603))) {
                                                      
                                                      break joinrecoveredValue604;
                                                   } else {
                                                      boolean recoveredValue606 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                      if ((recoveredValue606 ? 1 : 0) != 0) {
                                                         float recoveredValue607 = ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u3181_();
                                                         float recoveredValue608 = (float)(recoveredValue172);
                                                         float recoveredValue609 = (recoveredValue607 + recoveredValue608);
                                                         ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2514__u253F_((float)(recoveredValue609));
                                                         
                                                         break joinrecoveredValue604;
                                                      } else {
                                                         float recoveredValue611 = ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u3181_();
                                                         float recoveredValue612 = (float)(recoveredValue172);
                                                         float recoveredValue613 = (recoveredValue611 - recoveredValue612);
                                                         ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2514__u253F_((float)(recoveredValue613));
                                                         
                                                         break joinrecoveredValue604;
                                                      }
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprokba recoveredValue615 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue616 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue617: {
                                             if (((java.lang.Object)(recoveredValue615)) == ((java.lang.Object)(recoveredValue616))) {
                                                      
                                                      break joinrecoveredValue617;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue600), (float)(recoveredValue601));
                                                      
                                                      break joinrecoveredValue617;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprrtba recoveredValue620 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2514__u2109_();
                                                   com.spire.presentation.packages.sprrtba recoveredValue621 = recoveredValue620;
                                                   float recoveredValue622 = 0.0F;
                                                   float recoveredValue623 = 0.0F;
                                                   if (recoveredValue621 == null) {
                                                      com.spire.presentation.packages.sprokba recoveredValue624 = ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u2583_();
                                                      com.spire.presentation.packages.sprokba recoveredValue625 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                      joinrecoveredValue626: {
                                                if (((java.lang.Object)(recoveredValue624)) == ((java.lang.Object)(recoveredValue625))) {
                                                         
                                                         break joinrecoveredValue626;
                                                      } else {
                                                         ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue622), (float)(recoveredValue623));
                                                         
                                                         break joinrecoveredValue626;
                                                      }
                                                      }
                                                      boolean recoveredValue629 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                      double recoveredValue637;
                                                      joinrecoveredValue630: {
                                                if ((recoveredValue629 ? 1 : 0) != 0) {
                                                         double recoveredValue631 = (recoveredValue164 + recoveredValue172);
                                                         double recoveredValue632 = recoveredValue631;
                                                         recoveredValue637 = (double)(recoveredValue632);
                                                         break joinrecoveredValue630;
                                                      } else {
                                                         double recoveredValue634 = (recoveredValue164 - recoveredValue172);
                                                         double recoveredValue635 = recoveredValue634;
                                                         recoveredValue637 = (double)(recoveredValue635);
                                                         break joinrecoveredValue630;
                                                      }
                                                      }
                                                      com.spire.presentation.packages.sprsuja recoveredValue641 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue637))));
                                                      com.spire.presentation.packages.sprsuja recoveredValue642 = recoveredValue641;
                                                      float recoveredValue643 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                      int recoveredValue644 = (int)(recoveredValue643);
                                                      boolean recoveredValue645 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue642), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue644));
                                                      joinrecoveredValue646: {
                                                if ((recoveredValue645 ? 1 : 0) == 0) {
                                                         
                                                         break joinrecoveredValue646;
                                                      } else {
                                                         java.lang.Object[] recoveredValue648 = new java.lang.Object[4];
                                                         java.lang.Object[] recoveredValue649 = recoveredValue648;
                                                         java.lang.Integer recoveredValue650 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                         ((java.lang.Object[])(recoveredValue649))[0] = recoveredValue650;
                                                         java.lang.Integer recoveredValue651 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                         ((java.lang.Object[])(recoveredValue649))[1] = recoveredValue651;
                                                         ((java.lang.Object[])(recoveredValue649))[2] = recoveredValue642;
                                                         ((java.lang.Object[])(recoveredValue649))[3] = recoveredValue20;
                                                         int recoveredValue652 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue649));
                                                         
                                                         break joinrecoveredValue646;
                                                      }
                                                      }
                                                      int recoveredValue654 = recoveredValue109 + (1);
                                                      int recoveredValue655 = (int)(recoveredValue654);
                                                      int recoveredValue656 = (int)(recoveredValue654);
                                                      recoveredValue109 = recoveredValue655;
                                                      recoveredValue110 = recoveredValue656;
                                                      continue looprecoveredValue111;
                                                   } else {
                                                      int[] recoveredValue657 = com.spire.presentation.packages.sprjpba.spr_u2031_;
                                                      com.spire.presentation.packages.sprokba recoveredValue658 = ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u2583_();
                                                      int recoveredValue659 = ((com.spire.presentation.packages.sprokba)(recoveredValue658)).ordinal();
                                                      int recoveredValue660 = recoveredValue657[recoveredValue659];
                                                      switch ((int)(recoveredValue660)) {
                                                         case 1: {
                                                         float recoveredValue661 = (float)(recoveredValue622);
                                                         float recoveredValue662 = (float)(recoveredValue623);
                                                         com.spire.presentation.packages.sprpeja recoveredValue663 = (com.spire.presentation.packages.sprpeja)(arg2);
                                                         looprecoveredValue664: while (true) {
                                                            if (0 != 0) {
                                                               float recoveredValue665 = (float)(recoveredValue661);
                                                               float recoveredValue666 = (float)(recoveredValue662);
                                                               com.spire.presentation.packages.sprpeja recoveredValue667 = (com.spire.presentation.packages.sprpeja)(recoveredValue663);
                                                               recoveredValue661 = recoveredValue665;
                                                               recoveredValue662 = recoveredValue666;
                                                               recoveredValue663 = recoveredValue667;
                                                               continue looprecoveredValue664;
                                                            } else {
                                                               int recoveredValue668 = ((com.spire.presentation.packages.sprpeja)(recoveredValue663)).spr_u2525__uFEFF__u2014_();
                                                               com.spire.presentation.packages.sprwvn recoveredValue669 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                               int recoveredValue670 = ((com.spire.presentation.packages.sprwvn)(recoveredValue669)).size();
                                                               int recoveredValue671 = (recoveredValue670 - 1);
                                                               int recoveredValue672 = (recoveredValue668 / recoveredValue671);
                                                               double recoveredValue673 = (double)(recoveredValue672);
                                                               double recoveredValue674 = ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_uFE3C__u2026_();
                                                               double recoveredValue675 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                               double recoveredValue676 = (recoveredValue674 / recoveredValue675);
                                                               double recoveredValue677 = (recoveredValue673 * recoveredValue676);
                                                               java.lang.String recoveredValue678 = java.lang.String.valueOf((double)(recoveredValue677));
                                                               float recoveredValue679 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue678));
                                                               float recoveredValue680 = recoveredValue679;
                                                               float recoveredValue681 = recoveredValue679;
                                                               com.spire.presentation.packages.sprokba recoveredValue682 = ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u2583_();
                                                               com.spire.presentation.packages.sprokba recoveredValue683 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                               joinrecoveredValue684: {
                                                         if (((java.lang.Object)(recoveredValue682)) == ((java.lang.Object)(recoveredValue683))) {
                                                                  
                                                                  break joinrecoveredValue684;
                                                               } else {
                                                                  ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue680), (float)(recoveredValue681));
                                                                  
                                                                  break joinrecoveredValue684;
                                                               }
                                                               }
                                                               boolean recoveredValue687 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                               double recoveredValue695;
                                                               joinrecoveredValue688: {
                                                         if ((recoveredValue687 ? 1 : 0) != 0) {
                                                                  double recoveredValue689 = (recoveredValue164 + recoveredValue172);
                                                                  double recoveredValue690 = recoveredValue689;
                                                                  recoveredValue695 = (double)(recoveredValue690);
                                                                  break joinrecoveredValue688;
                                                               } else {
                                                                  double recoveredValue692 = (recoveredValue164 - recoveredValue172);
                                                                  double recoveredValue693 = recoveredValue692;
                                                                  recoveredValue695 = (double)(recoveredValue693);
                                                                  break joinrecoveredValue688;
                                                               }
                                                               }
                                                               com.spire.presentation.packages.sprsuja recoveredValue699 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue695))));
                                                               com.spire.presentation.packages.sprsuja recoveredValue700 = recoveredValue699;
                                                               float recoveredValue701 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                               int recoveredValue702 = (int)(recoveredValue701);
                                                               boolean recoveredValue703 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue700), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue702));
                                                               joinrecoveredValue704: {
                                                         if ((recoveredValue703 ? 1 : 0) == 0) {
                                                                  
                                                                  break joinrecoveredValue704;
                                                               } else {
                                                                  java.lang.Object[] recoveredValue706 = new java.lang.Object[4];
                                                                  java.lang.Object[] recoveredValue707 = recoveredValue706;
                                                                  java.lang.Integer recoveredValue708 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                                  ((java.lang.Object[])(recoveredValue707))[0] = recoveredValue708;
                                                                  java.lang.Integer recoveredValue709 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                                  ((java.lang.Object[])(recoveredValue707))[1] = recoveredValue709;
                                                                  ((java.lang.Object[])(recoveredValue707))[2] = recoveredValue700;
                                                                  ((java.lang.Object[])(recoveredValue707))[3] = recoveredValue20;
                                                                  int recoveredValue710 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue707));
                                                                  
                                                                  break joinrecoveredValue704;
                                                               }
                                                               }
                                                               int recoveredValue712 = recoveredValue109 + (1);
                                                               int recoveredValue713 = (int)(recoveredValue712);
                                                               int recoveredValue714 = (int)(recoveredValue712);
                                                               recoveredValue109 = recoveredValue713;
                                                               recoveredValue110 = recoveredValue714;
                                                               continue looprecoveredValue111;
                                                            }
                                                         }
                                                         }
                                                         case 2: {
                                                         int recoveredValue715 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                         com.spire.presentation.packages.sprwvn recoveredValue716 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                         int recoveredValue717 = ((com.spire.presentation.packages.sprwvn)(recoveredValue716)).size();
                                                         int recoveredValue718 = (recoveredValue717 - 1);
                                                         int recoveredValue719 = (recoveredValue715 / recoveredValue718);
                                                         double recoveredValue720 = (double)(recoveredValue719);
                                                         double recoveredValue721 = ((com.spire.presentation.packages.sprloba)(recoveredValue113)).spr_u215F__u2026_();
                                                         double recoveredValue722 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                         double recoveredValue723 = (recoveredValue721 / recoveredValue722);
                                                         double recoveredValue724 = ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_uFE3C__u2026_();
                                                         double recoveredValue725 = (recoveredValue724 / 100.0D);
                                                         double recoveredValue726 = (recoveredValue723 * recoveredValue725);
                                                         double recoveredValue727 = (recoveredValue720 * recoveredValue726);
                                                         java.lang.String recoveredValue728 = java.lang.String.valueOf((double)(recoveredValue727));
                                                         float recoveredValue729 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue728));
                                                         float recoveredValue730 = recoveredValue729;
                                                         float recoveredValue731 = recoveredValue729;
                                                         com.spire.presentation.packages.sprokba recoveredValue732 = ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u2583_();
                                                         com.spire.presentation.packages.sprokba recoveredValue733 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                         joinrecoveredValue734: {
                                                   if (((java.lang.Object)(recoveredValue732)) == ((java.lang.Object)(recoveredValue733))) {
                                                            
                                                            break joinrecoveredValue734;
                                                         } else {
                                                            ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue730), (float)(recoveredValue731));
                                                            
                                                            break joinrecoveredValue734;
                                                         }
                                                         }
                                                         boolean recoveredValue737 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                         double recoveredValue745;
                                                         joinrecoveredValue738: {
                                                   if ((recoveredValue737 ? 1 : 0) != 0) {
                                                            double recoveredValue739 = (recoveredValue164 + recoveredValue172);
                                                            double recoveredValue740 = recoveredValue739;
                                                            recoveredValue745 = (double)(recoveredValue740);
                                                            break joinrecoveredValue738;
                                                         } else {
                                                            double recoveredValue742 = (recoveredValue164 - recoveredValue172);
                                                            double recoveredValue743 = recoveredValue742;
                                                            recoveredValue745 = (double)(recoveredValue743);
                                                            break joinrecoveredValue738;
                                                         }
                                                         }
                                                         com.spire.presentation.packages.sprsuja recoveredValue749 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue745))));
                                                         com.spire.presentation.packages.sprsuja recoveredValue750 = recoveredValue749;
                                                         float recoveredValue751 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                         int recoveredValue752 = (int)(recoveredValue751);
                                                         boolean recoveredValue753 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue750), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue752));
                                                         joinrecoveredValue754: {
                                                   if ((recoveredValue753 ? 1 : 0) == 0) {
                                                            
                                                            break joinrecoveredValue754;
                                                         } else {
                                                            java.lang.Object[] recoveredValue756 = new java.lang.Object[4];
                                                            java.lang.Object[] recoveredValue757 = recoveredValue756;
                                                            java.lang.Integer recoveredValue758 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                            ((java.lang.Object[])(recoveredValue757))[0] = recoveredValue758;
                                                            java.lang.Integer recoveredValue759 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                            ((java.lang.Object[])(recoveredValue757))[1] = recoveredValue759;
                                                            ((java.lang.Object[])(recoveredValue757))[2] = recoveredValue750;
                                                            ((java.lang.Object[])(recoveredValue757))[3] = recoveredValue20;
                                                            int recoveredValue760 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue757));
                                                            
                                                            break joinrecoveredValue754;
                                                         }
                                                         }
                                                         int recoveredValue762 = recoveredValue109 + (1);
                                                         int recoveredValue763 = (int)(recoveredValue762);
                                                         int recoveredValue764 = (int)(recoveredValue762);
                                                         recoveredValue109 = recoveredValue763;
                                                         recoveredValue110 = recoveredValue764;
                                                         continue looprecoveredValue111;
                                                         }
                                                         case 3: {
                                                         double recoveredValue765 = 0.0D;
                                                         double recoveredValue766 = (double)(recoveredValue765);
                                                         double recoveredValue782;
                                                         tryExitrecoveredValue767: {
                                                   try {
                                                            com.spire.presentation.packages.sprvz recoveredValue768 = ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u2156__u2026_();
                                                            int recoveredValue769 = ((com.spire.presentation.packages.sprvz)(recoveredValue768)).size();
                                                            double recoveredValue776;
                                                            joinrecoveredValue770: {
                                                      if (recoveredValue769 <= recoveredValue109) {
                                                               recoveredValue776 = (double)(0.0D);
                                                               break joinrecoveredValue770;
                                                            } else {
                                                               com.spire.presentation.packages.sprvz recoveredValue772 = ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u2156__u2026_();
                                                               java.lang.Object recoveredValue773 = ((com.spire.presentation.packages.sprvz)(recoveredValue772)).spr_u232C__u00A9_((int)(recoveredValue109));
                                                               double recoveredValue774 = com.spire.presentation.packages.sprpkja.spr_u250A__u2019_((java.lang.Object)(recoveredValue773));
                                                               recoveredValue776 = (double)(recoveredValue774);
                                                               break joinrecoveredValue770;
                                                            }
                                                            }
                                                            double recoveredValue777 = recoveredValue776;
                                                            recoveredValue766 = (double)(recoveredValue777);
                                                            recoveredValue782 = (double)(recoveredValue777);
                                                            break tryExitrecoveredValue767;
                                                         } catch (java.lang.Exception recoveredValue779) {
                                                            double recoveredValue780 = recoveredValue766;
                                                            com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue779));
                                                            recoveredValue782 = (double)(recoveredValue780);
                                                            break tryExitrecoveredValue767;
                                                         }
                                                         }
                                                         int recoveredValue783 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                         com.spire.presentation.packages.sprwvn recoveredValue784 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                         int recoveredValue785 = ((com.spire.presentation.packages.sprwvn)(recoveredValue784)).size();
                                                         int recoveredValue786 = (recoveredValue785 - 1);
                                                         int recoveredValue787 = (recoveredValue783 / recoveredValue786);
                                                         double recoveredValue788 = (double)(recoveredValue787);
                                                         double recoveredValue789 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                         double recoveredValue790 = (recoveredValue782 / recoveredValue789);
                                                         double recoveredValue791 = (recoveredValue788 * recoveredValue790);
                                                         java.lang.String recoveredValue792 = java.lang.String.valueOf((double)(recoveredValue791));
                                                         float recoveredValue793 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue792));
                                                         float recoveredValue794 = recoveredValue793;
                                                         double recoveredValue795 = (double)(recoveredValue782);
                                                         double recoveredValue811;
                                                         tryExitrecoveredValue796: {
                                                   try {
                                                            com.spire.presentation.packages.sprvz recoveredValue797 = ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u233E__u2018_();
                                                            int recoveredValue798 = ((com.spire.presentation.packages.sprvz)(recoveredValue797)).size();
                                                            double recoveredValue805;
                                                            joinrecoveredValue799: {
                                                      if (recoveredValue798 <= recoveredValue109) {
                                                               recoveredValue805 = (double)(0.0D);
                                                               break joinrecoveredValue799;
                                                            } else {
                                                               com.spire.presentation.packages.sprvz recoveredValue801 = ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u233E__u2018_();
                                                               java.lang.Object recoveredValue802 = ((com.spire.presentation.packages.sprvz)(recoveredValue801)).spr_u232C__u00A9_((int)(recoveredValue109));
                                                               double recoveredValue803 = com.spire.presentation.packages.sprpkja.spr_u250A__u2019_((java.lang.Object)(recoveredValue802));
                                                               recoveredValue805 = (double)(recoveredValue803);
                                                               break joinrecoveredValue799;
                                                            }
                                                            }
                                                            double recoveredValue806 = recoveredValue805;
                                                            recoveredValue795 = (double)(recoveredValue806);
                                                            recoveredValue811 = (double)(recoveredValue806);
                                                            break tryExitrecoveredValue796;
                                                         } catch (java.lang.Exception recoveredValue808) {
                                                            double recoveredValue809 = recoveredValue795;
                                                            com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue808));
                                                            recoveredValue811 = (double)(recoveredValue809);
                                                            break tryExitrecoveredValue796;
                                                         }
                                                         }
                                                         int recoveredValue812 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                         com.spire.presentation.packages.sprwvn recoveredValue813 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                         int recoveredValue814 = ((com.spire.presentation.packages.sprwvn)(recoveredValue813)).size();
                                                         int recoveredValue815 = (recoveredValue814 - 1);
                                                         int recoveredValue816 = (recoveredValue812 / recoveredValue815);
                                                         double recoveredValue817 = (double)(recoveredValue816);
                                                         double recoveredValue818 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                         double recoveredValue819 = (recoveredValue811 / recoveredValue818);
                                                         double recoveredValue820 = (recoveredValue817 * recoveredValue819);
                                                         java.lang.String recoveredValue821 = java.lang.String.valueOf((double)(recoveredValue820));
                                                         float recoveredValue822 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue821));
                                                         float recoveredValue823 = recoveredValue822;
                                                         com.spire.presentation.packages.sprokba recoveredValue824 = ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u2583_();
                                                         com.spire.presentation.packages.sprokba recoveredValue825 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                         joinrecoveredValue826: {
                                                   if (((java.lang.Object)(recoveredValue824)) == ((java.lang.Object)(recoveredValue825))) {
                                                            
                                                            break joinrecoveredValue826;
                                                         } else {
                                                            ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue794), (float)(recoveredValue823));
                                                            
                                                            break joinrecoveredValue826;
                                                         }
                                                         }
                                                         boolean recoveredValue829 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                         double recoveredValue837;
                                                         joinrecoveredValue830: {
                                                   if ((recoveredValue829 ? 1 : 0) != 0) {
                                                            double recoveredValue831 = (recoveredValue164 + recoveredValue172);
                                                            double recoveredValue832 = recoveredValue831;
                                                            recoveredValue837 = (double)(recoveredValue832);
                                                            break joinrecoveredValue830;
                                                         } else {
                                                            double recoveredValue834 = (recoveredValue164 - recoveredValue172);
                                                            double recoveredValue835 = recoveredValue834;
                                                            recoveredValue837 = (double)(recoveredValue835);
                                                            break joinrecoveredValue830;
                                                         }
                                                         }
                                                         com.spire.presentation.packages.sprsuja recoveredValue841 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue837))));
                                                         com.spire.presentation.packages.sprsuja recoveredValue842 = recoveredValue841;
                                                         float recoveredValue843 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                         int recoveredValue844 = (int)(recoveredValue843);
                                                         boolean recoveredValue845 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue842), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue844));
                                                         joinrecoveredValue846: {
                                                   if ((recoveredValue845 ? 1 : 0) == 0) {
                                                            
                                                            break joinrecoveredValue846;
                                                         } else {
                                                            java.lang.Object[] recoveredValue848 = new java.lang.Object[4];
                                                            java.lang.Object[] recoveredValue849 = recoveredValue848;
                                                            java.lang.Integer recoveredValue850 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                            ((java.lang.Object[])(recoveredValue849))[0] = recoveredValue850;
                                                            java.lang.Integer recoveredValue851 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                            ((java.lang.Object[])(recoveredValue849))[1] = recoveredValue851;
                                                            ((java.lang.Object[])(recoveredValue849))[2] = recoveredValue842;
                                                            ((java.lang.Object[])(recoveredValue849))[3] = recoveredValue20;
                                                            int recoveredValue852 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue849));
                                                            
                                                            break joinrecoveredValue846;
                                                         }
                                                         }
                                                         int recoveredValue854 = recoveredValue109 + (1);
                                                         int recoveredValue855 = (int)(recoveredValue854);
                                                         int recoveredValue856 = (int)(recoveredValue854);
                                                         recoveredValue109 = recoveredValue855;
                                                         recoveredValue110 = recoveredValue856;
                                                         continue looprecoveredValue111;
                                                         }
                                                         case 4: {
                                                         int recoveredValue857 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                         com.spire.presentation.packages.sprwvn recoveredValue858 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                         int recoveredValue859 = ((com.spire.presentation.packages.sprwvn)(recoveredValue858)).size();
                                                         int recoveredValue860 = (recoveredValue859 - 1);
                                                         int recoveredValue861 = (recoveredValue857 / recoveredValue860);
                                                         double recoveredValue862 = (double)(recoveredValue861);
                                                         double recoveredValue863 = (recoveredValue862 * recoveredValue107);
                                                         double recoveredValue864 = ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_uFE3C__u2026_();
                                                         double recoveredValue865 = (recoveredValue863 * recoveredValue864);
                                                         java.lang.String recoveredValue866 = java.lang.String.valueOf((double)(recoveredValue865));
                                                         float recoveredValue867 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue866));
                                                         float recoveredValue868 = recoveredValue867;
                                                         float recoveredValue869 = recoveredValue867;
                                                         double recoveredValue870 = (recoveredValue107 - recoveredValue49);
                                                         double recoveredValue871 = (recoveredValue42 - recoveredValue33);
                                                         double recoveredValue872 = (recoveredValue870 / recoveredValue871);
                                                         int recoveredValue873 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                         double recoveredValue874 = (double)(recoveredValue873);
                                                         double recoveredValue875 = (recoveredValue872 * recoveredValue874);
                                                         float recoveredValue876 = (float)(recoveredValue875);
                                                         int recoveredValue877 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u3181_();
                                                         int recoveredValue878 = (recoveredValue877 / arg5);
                                                         float recoveredValue879 = (float)(recoveredValue878);
                                                         float recoveredValue880 = (recoveredValue876 - recoveredValue879);
                                                         float recoveredValue881 = recoveredValue880;
                                                         com.spire.presentation.packages.sprsuja recoveredValue884 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2546__uFEFF__u2014_())), (float)(recoveredValue881));
                                                         com.spire.presentation.packages.sprsuja recoveredValue885 = recoveredValue884;
                                                         ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue885), (float)(recoveredValue868), (float)(recoveredValue869));
                                                         com.spire.presentation.packages.sprokba recoveredValue886 = ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u2583_();
                                                         com.spire.presentation.packages.sprokba recoveredValue887 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                         joinrecoveredValue888: {
                                                   if (((java.lang.Object)(recoveredValue886)) == ((java.lang.Object)(recoveredValue887))) {
                                                            
                                                            break joinrecoveredValue888;
                                                         } else {
                                                            ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue868), (float)(recoveredValue869));
                                                            
                                                            break joinrecoveredValue888;
                                                         }
                                                         }
                                                         boolean recoveredValue891 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                         double recoveredValue899;
                                                         joinrecoveredValue892: {
                                                   if ((recoveredValue891 ? 1 : 0) != 0) {
                                                            double recoveredValue893 = (recoveredValue164 + recoveredValue172);
                                                            double recoveredValue894 = recoveredValue893;
                                                            recoveredValue899 = (double)(recoveredValue894);
                                                            break joinrecoveredValue892;
                                                         } else {
                                                            double recoveredValue896 = (recoveredValue164 - recoveredValue172);
                                                            double recoveredValue897 = recoveredValue896;
                                                            recoveredValue899 = (double)(recoveredValue897);
                                                            break joinrecoveredValue892;
                                                         }
                                                         }
                                                         com.spire.presentation.packages.sprsuja recoveredValue903 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue899))));
                                                         com.spire.presentation.packages.sprsuja recoveredValue904 = recoveredValue903;
                                                         float recoveredValue905 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                         int recoveredValue906 = (int)(recoveredValue905);
                                                         boolean recoveredValue907 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue904), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue906));
                                                         joinrecoveredValue908: {
                                                   if ((recoveredValue907 ? 1 : 0) == 0) {
                                                            
                                                            break joinrecoveredValue908;
                                                         } else {
                                                            java.lang.Object[] recoveredValue910 = new java.lang.Object[4];
                                                            java.lang.Object[] recoveredValue911 = recoveredValue910;
                                                            java.lang.Integer recoveredValue912 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                            ((java.lang.Object[])(recoveredValue911))[0] = recoveredValue912;
                                                            java.lang.Integer recoveredValue913 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                            ((java.lang.Object[])(recoveredValue911))[1] = recoveredValue913;
                                                            ((java.lang.Object[])(recoveredValue911))[2] = recoveredValue904;
                                                            ((java.lang.Object[])(recoveredValue911))[3] = recoveredValue20;
                                                            int recoveredValue914 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue911));
                                                            
                                                            break joinrecoveredValue908;
                                                         }
                                                         }
                                                         int recoveredValue916 = recoveredValue109 + (1);
                                                         int recoveredValue917 = (int)(recoveredValue916);
                                                         int recoveredValue918 = (int)(recoveredValue916);
                                                         recoveredValue109 = recoveredValue917;
                                                         recoveredValue110 = recoveredValue918;
                                                         continue looprecoveredValue111;
                                                         }
                                                         case 5: {
                                                         int recoveredValue919 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                         int recoveredValue920 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
                                                         float recoveredValue942;
                                                         float recoveredValue943;
                                                         joinrecoveredValue921: {
                                                   if (recoveredValue919 <= recoveredValue920) {
                                                            int recoveredValue922 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                            com.spire.presentation.packages.sprwvn recoveredValue923 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                            int recoveredValue924 = ((com.spire.presentation.packages.sprwvn)(recoveredValue923)).size();
                                                            int recoveredValue925 = (recoveredValue924 - 1);
                                                            int recoveredValue926 = (recoveredValue922 / recoveredValue925);
                                                            double recoveredValue927 = (double)(recoveredValue926);
                                                            double recoveredValue928 = (recoveredValue927 * 1.2D);
                                                            float recoveredValue929 = (float)(recoveredValue928);
                                                            float recoveredValue930 = recoveredValue929;
                                                            recoveredValue942 = (float)(recoveredValue930);
                                                   recoveredValue943 = (float)(recoveredValue929);
                                                            break joinrecoveredValue921;
                                                         } else {
                                                            int recoveredValue932 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                            com.spire.presentation.packages.sprwvn recoveredValue933 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                            int recoveredValue934 = ((com.spire.presentation.packages.sprwvn)(recoveredValue933)).size();
                                                            int recoveredValue935 = (recoveredValue934 - 1);
                                                            int recoveredValue936 = (recoveredValue932 / recoveredValue935);
                                                            double recoveredValue937 = (double)(recoveredValue936);
                                                            double recoveredValue938 = (recoveredValue937 * 0.8D);
                                                            float recoveredValue939 = (float)(recoveredValue938);
                                                            float recoveredValue940 = recoveredValue939;
                                                            recoveredValue942 = (float)(recoveredValue940);
                                                   recoveredValue943 = (float)(recoveredValue939);
                                                            break joinrecoveredValue921;
                                                         }
                                                         }
                                                         float recoveredValue944 = recoveredValue943;
                                                         com.spire.presentation.packages.sprokba recoveredValue945 = ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u2583_();
                                                         com.spire.presentation.packages.sprokba recoveredValue946 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                         joinrecoveredValue947: {
                                                   if (((java.lang.Object)(recoveredValue945)) == ((java.lang.Object)(recoveredValue946))) {
                                                            
                                                            break joinrecoveredValue947;
                                                         } else {
                                                            ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue942), (float)(recoveredValue944));
                                                            
                                                            break joinrecoveredValue947;
                                                         }
                                                         }
                                                         boolean recoveredValue950 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                         double recoveredValue958;
                                                         joinrecoveredValue951: {
                                                   if ((recoveredValue950 ? 1 : 0) != 0) {
                                                            double recoveredValue952 = (recoveredValue164 + recoveredValue172);
                                                            double recoveredValue953 = recoveredValue952;
                                                            recoveredValue958 = (double)(recoveredValue953);
                                                            break joinrecoveredValue951;
                                                         } else {
                                                            double recoveredValue955 = (recoveredValue164 - recoveredValue172);
                                                            double recoveredValue956 = recoveredValue955;
                                                            recoveredValue958 = (double)(recoveredValue956);
                                                            break joinrecoveredValue951;
                                                         }
                                                         }
                                                         com.spire.presentation.packages.sprsuja recoveredValue962 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue958))));
                                                         com.spire.presentation.packages.sprsuja recoveredValue963 = recoveredValue962;
                                                         float recoveredValue964 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                         int recoveredValue965 = (int)(recoveredValue964);
                                                         boolean recoveredValue966 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue963), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue965));
                                                         joinrecoveredValue967: {
                                                   if ((recoveredValue966 ? 1 : 0) == 0) {
                                                            
                                                            break joinrecoveredValue967;
                                                         } else {
                                                            java.lang.Object[] recoveredValue969 = new java.lang.Object[4];
                                                            java.lang.Object[] recoveredValue970 = recoveredValue969;
                                                            java.lang.Integer recoveredValue971 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                            ((java.lang.Object[])(recoveredValue970))[0] = recoveredValue971;
                                                            java.lang.Integer recoveredValue972 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                            ((java.lang.Object[])(recoveredValue970))[1] = recoveredValue972;
                                                            ((java.lang.Object[])(recoveredValue970))[2] = recoveredValue963;
                                                            ((java.lang.Object[])(recoveredValue970))[3] = recoveredValue20;
                                                            int recoveredValue973 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue970));
                                                            
                                                            break joinrecoveredValue967;
                                                         }
                                                         }
                                                         int recoveredValue975 = recoveredValue109 + (1);
                                                         int recoveredValue976 = (int)(recoveredValue975);
                                                         int recoveredValue977 = (int)(recoveredValue975);
                                                         recoveredValue109 = recoveredValue976;
                                                         recoveredValue110 = recoveredValue977;
                                                         continue looprecoveredValue111;
                                                         }
                                                         default: {
                                                         com.spire.presentation.packages.sprokba recoveredValue978 = ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u2583_();
                                                         com.spire.presentation.packages.sprokba recoveredValue979 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                         joinrecoveredValue980: {
                                                   if (((java.lang.Object)(recoveredValue978)) == ((java.lang.Object)(recoveredValue979))) {
                                                            
                                                            break joinrecoveredValue980;
                                                         } else {
                                                            ((com.spire.presentation.packages.sprrtba)(recoveredValue621)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue622), (float)(recoveredValue623));
                                                            
                                                            break joinrecoveredValue980;
                                                         }
                                                         }
                                                         boolean recoveredValue983 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                         double recoveredValue991;
                                                         joinrecoveredValue984: {
                                                   if ((recoveredValue983 ? 1 : 0) != 0) {
                                                            double recoveredValue985 = (recoveredValue164 + recoveredValue172);
                                                            double recoveredValue986 = recoveredValue985;
                                                            recoveredValue991 = (double)(recoveredValue986);
                                                            break joinrecoveredValue984;
                                                         } else {
                                                            double recoveredValue988 = (recoveredValue164 - recoveredValue172);
                                                            double recoveredValue989 = recoveredValue988;
                                                            recoveredValue991 = (double)(recoveredValue989);
                                                            break joinrecoveredValue984;
                                                         }
                                                         }
                                                         com.spire.presentation.packages.sprsuja recoveredValue995 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue991))));
                                                         com.spire.presentation.packages.sprsuja recoveredValue996 = recoveredValue995;
                                                         float recoveredValue997 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                         int recoveredValue998 = (int)(recoveredValue997);
                                                         boolean recoveredValue999 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue996), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue998));
                                                         joinrecoveredValue1000: {
                                                   if ((recoveredValue999 ? 1 : 0) == 0) {
                                                            
                                                            break joinrecoveredValue1000;
                                                         } else {
                                                            java.lang.Object[] recoveredValue1002 = new java.lang.Object[4];
                                                            java.lang.Object[] recoveredValue1003 = recoveredValue1002;
                                                            java.lang.Integer recoveredValue1004 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                            ((java.lang.Object[])(recoveredValue1003))[0] = recoveredValue1004;
                                                            java.lang.Integer recoveredValue1005 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                            ((java.lang.Object[])(recoveredValue1003))[1] = recoveredValue1005;
                                                            ((java.lang.Object[])(recoveredValue1003))[2] = recoveredValue996;
                                                            ((java.lang.Object[])(recoveredValue1003))[3] = recoveredValue20;
                                                            int recoveredValue1006 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue1003));
                                                            
                                                            break joinrecoveredValue1000;
                                                         }
                                                         }
                                                         int recoveredValue1008 = recoveredValue109 + (1);
                                                         int recoveredValue1009 = (int)(recoveredValue1008);
                                                         int recoveredValue1010 = (int)(recoveredValue1008);
                                                         recoveredValue109 = recoveredValue1009;
                                                         recoveredValue110 = recoveredValue1010;
                                                         continue looprecoveredValue111;
                                                         }
                                                      }
                                                   }
                                                }
                                             }
                                             }
                                             case 2: {
                                             int recoveredValue1011 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
                                             com.spire.presentation.packages.sprwvn recoveredValue1012 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u00AC_;
                                             int recoveredValue1013 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1012)).size();
                                             int recoveredValue1014 = (recoveredValue1013 - 1);
                                             int recoveredValue1015 = (recoveredValue1011 / recoveredValue1014);
                                             double recoveredValue1016 = (double)(recoveredValue1015);
                                             double recoveredValue1017 = ((com.spire.presentation.packages.sprloba)(recoveredValue113)).spr_u222E__u2018_();
                                             double recoveredValue1018 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u2154__u2026_();
                                             double recoveredValue1019 = (recoveredValue1017 / recoveredValue1018);
                                             double recoveredValue1020 = (recoveredValue1016 * recoveredValue1019);
                                             double recoveredValue1021 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_uFE3C__u2026_();
                                             double recoveredValue1022 = (recoveredValue1021 / 100.0D);
                                             double recoveredValue1023 = (recoveredValue1020 * recoveredValue1022);
                                             java.lang.String recoveredValue1024 = java.lang.String.valueOf((double)(recoveredValue1023));
                                             float recoveredValue1025 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue1024));
                                             float recoveredValue1026 = recoveredValue1025;
                                             float recoveredValue1027 = recoveredValue1025;
                                             com.spire.presentation.packages.sprokba recoveredValue1028 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u2583_();
                                             com.spire.presentation.packages.sprokba recoveredValue1029 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                             joinrecoveredValue1030: {
                                       if (((java.lang.Object)(recoveredValue1028)) == ((java.lang.Object)(recoveredValue1029))) {
                                                
                                                break joinrecoveredValue1030;
                                             } else {
                                                boolean recoveredValue1032 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                if ((recoveredValue1032 ? 1 : 0) != 0) {
                                                   float recoveredValue1033 = ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u3181_();
                                                   float recoveredValue1034 = (float)(recoveredValue172);
                                                   float recoveredValue1035 = (recoveredValue1033 + recoveredValue1034);
                                                   ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2514__u253F_((float)(recoveredValue1035));
                                                   
                                                   break joinrecoveredValue1030;
                                                } else {
                                                   float recoveredValue1037 = ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u3181_();
                                                   float recoveredValue1038 = (float)(recoveredValue172);
                                                   float recoveredValue1039 = (recoveredValue1037 - recoveredValue1038);
                                                   ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2514__u253F_((float)(recoveredValue1039));
                                                   
                                                   break joinrecoveredValue1030;
                                                }
                                             }
                                             }
                                             com.spire.presentation.packages.sprokba recoveredValue1041 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u2583_();
                                             com.spire.presentation.packages.sprokba recoveredValue1042 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                             joinrecoveredValue1043: {
                                       if (((java.lang.Object)(recoveredValue1041)) == ((java.lang.Object)(recoveredValue1042))) {
                                                
                                                break joinrecoveredValue1043;
                                             } else {
                                                ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1026), (float)(recoveredValue1027));
                                                
                                                break joinrecoveredValue1043;
                                             }
                                             }
                                             com.spire.presentation.packages.sprrtba recoveredValue1046 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2514__u2109_();
                                             com.spire.presentation.packages.sprrtba recoveredValue1047 = recoveredValue1046;
                                             float recoveredValue1048 = 0.0F;
                                             float recoveredValue1049 = 0.0F;
                                             if (recoveredValue1047 == null) {
                                                com.spire.presentation.packages.sprokba recoveredValue1050 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u2583_();
                                                com.spire.presentation.packages.sprokba recoveredValue1051 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                joinrecoveredValue1052: {
                                          if (((java.lang.Object)(recoveredValue1050)) == ((java.lang.Object)(recoveredValue1051))) {
                                                   
                                                   break joinrecoveredValue1052;
                                                } else {
                                                   ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1048), (float)(recoveredValue1049));
                                                   
                                                   break joinrecoveredValue1052;
                                                }
                                                }
                                                boolean recoveredValue1055 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                double recoveredValue1063;
                                                joinrecoveredValue1056: {
                                          if ((recoveredValue1055 ? 1 : 0) != 0) {
                                                   double recoveredValue1057 = (recoveredValue164 + recoveredValue172);
                                                   double recoveredValue1058 = recoveredValue1057;
                                                   recoveredValue1063 = (double)(recoveredValue1058);
                                                   break joinrecoveredValue1056;
                                                } else {
                                                   double recoveredValue1060 = (recoveredValue164 - recoveredValue172);
                                                   double recoveredValue1061 = recoveredValue1060;
                                                   recoveredValue1063 = (double)(recoveredValue1061);
                                                   break joinrecoveredValue1056;
                                                }
                                                }
                                                com.spire.presentation.packages.sprsuja recoveredValue1067 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue1063))));
                                                com.spire.presentation.packages.sprsuja recoveredValue1068 = recoveredValue1067;
                                                float recoveredValue1069 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                int recoveredValue1070 = (int)(recoveredValue1069);
                                                boolean recoveredValue1071 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue1068), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue1070));
                                                joinrecoveredValue1072: {
                                          if ((recoveredValue1071 ? 1 : 0) == 0) {
                                                   
                                                   break joinrecoveredValue1072;
                                                } else {
                                                   java.lang.Object[] recoveredValue1074 = new java.lang.Object[4];
                                                   java.lang.Object[] recoveredValue1075 = recoveredValue1074;
                                                   java.lang.Integer recoveredValue1076 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                   ((java.lang.Object[])(recoveredValue1075))[0] = recoveredValue1076;
                                                   java.lang.Integer recoveredValue1077 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                   ((java.lang.Object[])(recoveredValue1075))[1] = recoveredValue1077;
                                                   ((java.lang.Object[])(recoveredValue1075))[2] = recoveredValue1068;
                                                   ((java.lang.Object[])(recoveredValue1075))[3] = recoveredValue20;
                                                   int recoveredValue1078 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue1075));
                                                   
                                                   break joinrecoveredValue1072;
                                                }
                                                }
                                                int recoveredValue1080 = recoveredValue109 + (1);
                                                int recoveredValue1081 = (int)(recoveredValue1080);
                                                int recoveredValue1082 = (int)(recoveredValue1080);
                                                recoveredValue109 = recoveredValue1081;
                                                recoveredValue110 = recoveredValue1082;
                                                continue looprecoveredValue111;
                                             } else {
                                                int[] recoveredValue1083 = com.spire.presentation.packages.sprjpba.spr_u2031_;
                                                com.spire.presentation.packages.sprokba recoveredValue1084 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u2583_();
                                                int recoveredValue1085 = ((com.spire.presentation.packages.sprokba)(recoveredValue1084)).ordinal();
                                                int recoveredValue1086 = recoveredValue1083[recoveredValue1085];
                                                switch ((int)(recoveredValue1086)) {
                                                   case 1: {
                                                   float recoveredValue1087 = (float)(recoveredValue1048);
                                                   float recoveredValue1088 = (float)(recoveredValue1049);
                                                   com.spire.presentation.packages.sprpeja recoveredValue1089 = (com.spire.presentation.packages.sprpeja)(arg2);
                                                   looprecoveredValue1090: while (true) {
                                                      if (0 != 0) {
                                                         float recoveredValue1091 = (float)(recoveredValue1087);
                                                         float recoveredValue1092 = (float)(recoveredValue1088);
                                                         com.spire.presentation.packages.sprpeja recoveredValue1093 = (com.spire.presentation.packages.sprpeja)(recoveredValue1089);
                                                         recoveredValue1087 = recoveredValue1091;
                                                         recoveredValue1088 = recoveredValue1092;
                                                         recoveredValue1089 = recoveredValue1093;
                                                         continue looprecoveredValue1090;
                                                      } else {
                                                         int recoveredValue1094 = ((com.spire.presentation.packages.sprpeja)(recoveredValue1089)).spr_u2525__uFEFF__u2014_();
                                                         com.spire.presentation.packages.sprwvn recoveredValue1095 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                         int recoveredValue1096 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1095)).size();
                                                         int recoveredValue1097 = (recoveredValue1096 - 1);
                                                         int recoveredValue1098 = (recoveredValue1094 / recoveredValue1097);
                                                         double recoveredValue1099 = (double)(recoveredValue1098);
                                                         double recoveredValue1100 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_uFE3C__u2026_();
                                                         double recoveredValue1101 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                         double recoveredValue1102 = (recoveredValue1100 / recoveredValue1101);
                                                         double recoveredValue1103 = (recoveredValue1099 * recoveredValue1102);
                                                         java.lang.String recoveredValue1104 = java.lang.String.valueOf((double)(recoveredValue1103));
                                                         float recoveredValue1105 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue1104));
                                                         float recoveredValue1106 = recoveredValue1105;
                                                         float recoveredValue1107 = recoveredValue1105;
                                                         com.spire.presentation.packages.sprokba recoveredValue1108 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u2583_();
                                                         com.spire.presentation.packages.sprokba recoveredValue1109 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                         joinrecoveredValue1110: {
                                                   if (((java.lang.Object)(recoveredValue1108)) == ((java.lang.Object)(recoveredValue1109))) {
                                                            
                                                            break joinrecoveredValue1110;
                                                         } else {
                                                            ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1106), (float)(recoveredValue1107));
                                                            
                                                            break joinrecoveredValue1110;
                                                         }
                                                         }
                                                         boolean recoveredValue1113 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                         double recoveredValue1121;
                                                         joinrecoveredValue1114: {
                                                   if ((recoveredValue1113 ? 1 : 0) != 0) {
                                                            double recoveredValue1115 = (recoveredValue164 + recoveredValue172);
                                                            double recoveredValue1116 = recoveredValue1115;
                                                            recoveredValue1121 = (double)(recoveredValue1116);
                                                            break joinrecoveredValue1114;
                                                         } else {
                                                            double recoveredValue1118 = (recoveredValue164 - recoveredValue172);
                                                            double recoveredValue1119 = recoveredValue1118;
                                                            recoveredValue1121 = (double)(recoveredValue1119);
                                                            break joinrecoveredValue1114;
                                                         }
                                                         }
                                                         com.spire.presentation.packages.sprsuja recoveredValue1125 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue1121))));
                                                         com.spire.presentation.packages.sprsuja recoveredValue1126 = recoveredValue1125;
                                                         float recoveredValue1127 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                         int recoveredValue1128 = (int)(recoveredValue1127);
                                                         boolean recoveredValue1129 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue1126), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue1128));
                                                         joinrecoveredValue1130: {
                                                   if ((recoveredValue1129 ? 1 : 0) == 0) {
                                                            
                                                            break joinrecoveredValue1130;
                                                         } else {
                                                            java.lang.Object[] recoveredValue1132 = new java.lang.Object[4];
                                                            java.lang.Object[] recoveredValue1133 = recoveredValue1132;
                                                            java.lang.Integer recoveredValue1134 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                            ((java.lang.Object[])(recoveredValue1133))[0] = recoveredValue1134;
                                                            java.lang.Integer recoveredValue1135 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                            ((java.lang.Object[])(recoveredValue1133))[1] = recoveredValue1135;
                                                            ((java.lang.Object[])(recoveredValue1133))[2] = recoveredValue1126;
                                                            ((java.lang.Object[])(recoveredValue1133))[3] = recoveredValue20;
                                                            int recoveredValue1136 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue1133));
                                                            
                                                            break joinrecoveredValue1130;
                                                         }
                                                         }
                                                         int recoveredValue1138 = recoveredValue109 + (1);
                                                         int recoveredValue1139 = (int)(recoveredValue1138);
                                                         int recoveredValue1140 = (int)(recoveredValue1138);
                                                         recoveredValue109 = recoveredValue1139;
                                                         recoveredValue110 = recoveredValue1140;
                                                         continue looprecoveredValue111;
                                                      }
                                                   }
                                                   }
                                                   case 2: {
                                                   int recoveredValue1141 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue1142 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue1143 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1142)).size();
                                                   int recoveredValue1144 = (recoveredValue1143 - 1);
                                                   int recoveredValue1145 = (recoveredValue1141 / recoveredValue1144);
                                                   double recoveredValue1146 = (double)(recoveredValue1145);
                                                   double recoveredValue1147 = ((com.spire.presentation.packages.sprloba)(recoveredValue113)).spr_u215F__u2026_();
                                                   double recoveredValue1148 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                   double recoveredValue1149 = (recoveredValue1147 / recoveredValue1148);
                                                   double recoveredValue1150 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_uFE3C__u2026_();
                                                   double recoveredValue1151 = (recoveredValue1150 / 100.0D);
                                                   double recoveredValue1152 = (recoveredValue1149 * recoveredValue1151);
                                                   double recoveredValue1153 = (recoveredValue1146 * recoveredValue1152);
                                                   java.lang.String recoveredValue1154 = java.lang.String.valueOf((double)(recoveredValue1153));
                                                   float recoveredValue1155 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue1154));
                                                   float recoveredValue1156 = recoveredValue1155;
                                                   float recoveredValue1157 = recoveredValue1155;
                                                   com.spire.presentation.packages.sprokba recoveredValue1158 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue1159 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue1160: {
                                             if (((java.lang.Object)(recoveredValue1158)) == ((java.lang.Object)(recoveredValue1159))) {
                                                      
                                                      break joinrecoveredValue1160;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1156), (float)(recoveredValue1157));
                                                      
                                                      break joinrecoveredValue1160;
                                                   }
                                                   }
                                                   boolean recoveredValue1163 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue1171;
                                                   joinrecoveredValue1164: {
                                             if ((recoveredValue1163 ? 1 : 0) != 0) {
                                                      double recoveredValue1165 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue1166 = recoveredValue1165;
                                                      recoveredValue1171 = (double)(recoveredValue1166);
                                                      break joinrecoveredValue1164;
                                                   } else {
                                                      double recoveredValue1168 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue1169 = recoveredValue1168;
                                                      recoveredValue1171 = (double)(recoveredValue1169);
                                                      break joinrecoveredValue1164;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue1175 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue1171))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue1176 = recoveredValue1175;
                                                   float recoveredValue1177 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue1178 = (int)(recoveredValue1177);
                                                   boolean recoveredValue1179 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue1176), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue1178));
                                                   joinrecoveredValue1180: {
                                             if ((recoveredValue1179 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue1180;
                                                   } else {
                                                      java.lang.Object[] recoveredValue1182 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue1183 = recoveredValue1182;
                                                      java.lang.Integer recoveredValue1184 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue1183))[0] = recoveredValue1184;
                                                      java.lang.Integer recoveredValue1185 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue1183))[1] = recoveredValue1185;
                                                      ((java.lang.Object[])(recoveredValue1183))[2] = recoveredValue1176;
                                                      ((java.lang.Object[])(recoveredValue1183))[3] = recoveredValue20;
                                                      int recoveredValue1186 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue1183));
                                                      
                                                      break joinrecoveredValue1180;
                                                   }
                                                   }
                                                   int recoveredValue1188 = recoveredValue109 + (1);
                                                   int recoveredValue1189 = (int)(recoveredValue1188);
                                                   int recoveredValue1190 = (int)(recoveredValue1188);
                                                   recoveredValue109 = recoveredValue1189;
                                                   recoveredValue110 = recoveredValue1190;
                                                   continue looprecoveredValue111;
                                                   }
                                                   case 3: {
                                                   double recoveredValue1191 = 0.0D;
                                                   double recoveredValue1192 = (double)(recoveredValue1191);
                                                   double recoveredValue1208;
                                                   tryExitrecoveredValue1193: {
                                             try {
                                                      com.spire.presentation.packages.sprvz recoveredValue1194 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u2156__u2026_();
                                                      int recoveredValue1195 = ((com.spire.presentation.packages.sprvz)(recoveredValue1194)).size();
                                                      double recoveredValue1202;
                                                      joinrecoveredValue1196: {
                                                if (recoveredValue1195 <= recoveredValue109) {
                                                         recoveredValue1202 = (double)(0.0D);
                                                         break joinrecoveredValue1196;
                                                      } else {
                                                         com.spire.presentation.packages.sprvz recoveredValue1198 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u2156__u2026_();
                                                         java.lang.Object recoveredValue1199 = ((com.spire.presentation.packages.sprvz)(recoveredValue1198)).spr_u232C__u00A9_((int)(recoveredValue109));
                                                         double recoveredValue1200 = com.spire.presentation.packages.sprpkja.spr_u250A__u2019_((java.lang.Object)(recoveredValue1199));
                                                         recoveredValue1202 = (double)(recoveredValue1200);
                                                         break joinrecoveredValue1196;
                                                      }
                                                      }
                                                      double recoveredValue1203 = recoveredValue1202;
                                                      recoveredValue1192 = (double)(recoveredValue1203);
                                                      recoveredValue1208 = (double)(recoveredValue1203);
                                                      break tryExitrecoveredValue1193;
                                                   } catch (java.lang.Exception recoveredValue1205) {
                                                      double recoveredValue1206 = recoveredValue1192;
                                                      com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1205));
                                                      recoveredValue1208 = (double)(recoveredValue1206);
                                                      break tryExitrecoveredValue1193;
                                                   }
                                                   }
                                                   int recoveredValue1209 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue1210 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue1211 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1210)).size();
                                                   int recoveredValue1212 = (recoveredValue1211 - 1);
                                                   int recoveredValue1213 = (recoveredValue1209 / recoveredValue1212);
                                                   double recoveredValue1214 = (double)(recoveredValue1213);
                                                   double recoveredValue1215 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                   double recoveredValue1216 = (recoveredValue1208 / recoveredValue1215);
                                                   double recoveredValue1217 = (recoveredValue1214 * recoveredValue1216);
                                                   java.lang.String recoveredValue1218 = java.lang.String.valueOf((double)(recoveredValue1217));
                                                   float recoveredValue1219 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue1218));
                                                   float recoveredValue1220 = recoveredValue1219;
                                                   double recoveredValue1221 = (double)(recoveredValue1208);
                                                   double recoveredValue1237;
                                                   tryExitrecoveredValue1222: {
                                             try {
                                                      com.spire.presentation.packages.sprvz recoveredValue1223 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u233E__u2018_();
                                                      int recoveredValue1224 = ((com.spire.presentation.packages.sprvz)(recoveredValue1223)).size();
                                                      double recoveredValue1231;
                                                      joinrecoveredValue1225: {
                                                if (recoveredValue1224 <= recoveredValue109) {
                                                         recoveredValue1231 = (double)(0.0D);
                                                         break joinrecoveredValue1225;
                                                      } else {
                                                         com.spire.presentation.packages.sprvz recoveredValue1227 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u233E__u2018_();
                                                         java.lang.Object recoveredValue1228 = ((com.spire.presentation.packages.sprvz)(recoveredValue1227)).spr_u232C__u00A9_((int)(recoveredValue109));
                                                         double recoveredValue1229 = com.spire.presentation.packages.sprpkja.spr_u250A__u2019_((java.lang.Object)(recoveredValue1228));
                                                         recoveredValue1231 = (double)(recoveredValue1229);
                                                         break joinrecoveredValue1225;
                                                      }
                                                      }
                                                      double recoveredValue1232 = recoveredValue1231;
                                                      recoveredValue1221 = (double)(recoveredValue1232);
                                                      recoveredValue1237 = (double)(recoveredValue1232);
                                                      break tryExitrecoveredValue1222;
                                                   } catch (java.lang.Exception recoveredValue1234) {
                                                      double recoveredValue1235 = recoveredValue1221;
                                                      com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1234));
                                                      recoveredValue1237 = (double)(recoveredValue1235);
                                                      break tryExitrecoveredValue1222;
                                                   }
                                                   }
                                                   int recoveredValue1238 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue1239 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue1240 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1239)).size();
                                                   int recoveredValue1241 = (recoveredValue1240 - 1);
                                                   int recoveredValue1242 = (recoveredValue1238 / recoveredValue1241);
                                                   double recoveredValue1243 = (double)(recoveredValue1242);
                                                   double recoveredValue1244 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                   double recoveredValue1245 = (recoveredValue1237 / recoveredValue1244);
                                                   double recoveredValue1246 = (recoveredValue1243 * recoveredValue1245);
                                                   java.lang.String recoveredValue1247 = java.lang.String.valueOf((double)(recoveredValue1246));
                                                   float recoveredValue1248 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue1247));
                                                   float recoveredValue1249 = recoveredValue1248;
                                                   com.spire.presentation.packages.sprokba recoveredValue1250 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue1251 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue1252: {
                                             if (((java.lang.Object)(recoveredValue1250)) == ((java.lang.Object)(recoveredValue1251))) {
                                                      
                                                      break joinrecoveredValue1252;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1220), (float)(recoveredValue1249));
                                                      
                                                      break joinrecoveredValue1252;
                                                   }
                                                   }
                                                   boolean recoveredValue1255 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue1263;
                                                   joinrecoveredValue1256: {
                                             if ((recoveredValue1255 ? 1 : 0) != 0) {
                                                      double recoveredValue1257 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue1258 = recoveredValue1257;
                                                      recoveredValue1263 = (double)(recoveredValue1258);
                                                      break joinrecoveredValue1256;
                                                   } else {
                                                      double recoveredValue1260 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue1261 = recoveredValue1260;
                                                      recoveredValue1263 = (double)(recoveredValue1261);
                                                      break joinrecoveredValue1256;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue1267 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue1263))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue1268 = recoveredValue1267;
                                                   float recoveredValue1269 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue1270 = (int)(recoveredValue1269);
                                                   boolean recoveredValue1271 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue1268), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue1270));
                                                   joinrecoveredValue1272: {
                                             if ((recoveredValue1271 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue1272;
                                                   } else {
                                                      java.lang.Object[] recoveredValue1274 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue1275 = recoveredValue1274;
                                                      java.lang.Integer recoveredValue1276 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue1275))[0] = recoveredValue1276;
                                                      java.lang.Integer recoveredValue1277 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue1275))[1] = recoveredValue1277;
                                                      ((java.lang.Object[])(recoveredValue1275))[2] = recoveredValue1268;
                                                      ((java.lang.Object[])(recoveredValue1275))[3] = recoveredValue20;
                                                      int recoveredValue1278 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue1275));
                                                      
                                                      break joinrecoveredValue1272;
                                                   }
                                                   }
                                                   int recoveredValue1280 = recoveredValue109 + (1);
                                                   int recoveredValue1281 = (int)(recoveredValue1280);
                                                   int recoveredValue1282 = (int)(recoveredValue1280);
                                                   recoveredValue109 = recoveredValue1281;
                                                   recoveredValue110 = recoveredValue1282;
                                                   continue looprecoveredValue111;
                                                   }
                                                   case 4: {
                                                   int recoveredValue1283 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue1284 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue1285 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1284)).size();
                                                   int recoveredValue1286 = (recoveredValue1285 - 1);
                                                   int recoveredValue1287 = (recoveredValue1283 / recoveredValue1286);
                                                   double recoveredValue1288 = (double)(recoveredValue1287);
                                                   double recoveredValue1289 = (recoveredValue1288 * recoveredValue107);
                                                   double recoveredValue1290 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_uFE3C__u2026_();
                                                   double recoveredValue1291 = (recoveredValue1289 * recoveredValue1290);
                                                   java.lang.String recoveredValue1292 = java.lang.String.valueOf((double)(recoveredValue1291));
                                                   float recoveredValue1293 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue1292));
                                                   float recoveredValue1294 = recoveredValue1293;
                                                   float recoveredValue1295 = recoveredValue1293;
                                                   double recoveredValue1296 = (recoveredValue107 - recoveredValue49);
                                                   double recoveredValue1297 = (recoveredValue42 - recoveredValue33);
                                                   double recoveredValue1298 = (recoveredValue1296 / recoveredValue1297);
                                                   int recoveredValue1299 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   double recoveredValue1300 = (double)(recoveredValue1299);
                                                   double recoveredValue1301 = (recoveredValue1298 * recoveredValue1300);
                                                   float recoveredValue1302 = (float)(recoveredValue1301);
                                                   int recoveredValue1303 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u3181_();
                                                   int recoveredValue1304 = (recoveredValue1303 / arg5);
                                                   float recoveredValue1305 = (float)(recoveredValue1304);
                                                   float recoveredValue1306 = (recoveredValue1302 - recoveredValue1305);
                                                   float recoveredValue1307 = recoveredValue1306;
                                                   com.spire.presentation.packages.sprsuja recoveredValue1310 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2546__uFEFF__u2014_())), (float)(recoveredValue1307));
                                                   com.spire.presentation.packages.sprsuja recoveredValue1311 = recoveredValue1310;
                                                   ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue1311), (float)(recoveredValue1294), (float)(recoveredValue1295));
                                                   com.spire.presentation.packages.sprokba recoveredValue1312 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue1313 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue1314: {
                                             if (((java.lang.Object)(recoveredValue1312)) == ((java.lang.Object)(recoveredValue1313))) {
                                                      
                                                      break joinrecoveredValue1314;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1294), (float)(recoveredValue1295));
                                                      
                                                      break joinrecoveredValue1314;
                                                   }
                                                   }
                                                   boolean recoveredValue1317 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue1325;
                                                   joinrecoveredValue1318: {
                                             if ((recoveredValue1317 ? 1 : 0) != 0) {
                                                      double recoveredValue1319 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue1320 = recoveredValue1319;
                                                      recoveredValue1325 = (double)(recoveredValue1320);
                                                      break joinrecoveredValue1318;
                                                   } else {
                                                      double recoveredValue1322 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue1323 = recoveredValue1322;
                                                      recoveredValue1325 = (double)(recoveredValue1323);
                                                      break joinrecoveredValue1318;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue1329 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue1325))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue1330 = recoveredValue1329;
                                                   float recoveredValue1331 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue1332 = (int)(recoveredValue1331);
                                                   boolean recoveredValue1333 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue1330), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue1332));
                                                   joinrecoveredValue1334: {
                                             if ((recoveredValue1333 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue1334;
                                                   } else {
                                                      java.lang.Object[] recoveredValue1336 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue1337 = recoveredValue1336;
                                                      java.lang.Integer recoveredValue1338 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue1337))[0] = recoveredValue1338;
                                                      java.lang.Integer recoveredValue1339 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue1337))[1] = recoveredValue1339;
                                                      ((java.lang.Object[])(recoveredValue1337))[2] = recoveredValue1330;
                                                      ((java.lang.Object[])(recoveredValue1337))[3] = recoveredValue20;
                                                      int recoveredValue1340 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue1337));
                                                      
                                                      break joinrecoveredValue1334;
                                                   }
                                                   }
                                                   int recoveredValue1342 = recoveredValue109 + (1);
                                                   int recoveredValue1343 = (int)(recoveredValue1342);
                                                   int recoveredValue1344 = (int)(recoveredValue1342);
                                                   recoveredValue109 = recoveredValue1343;
                                                   recoveredValue110 = recoveredValue1344;
                                                   continue looprecoveredValue111;
                                                   }
                                                   case 5: {
                                                   int recoveredValue1345 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   int recoveredValue1346 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
                                                   float recoveredValue1368;
                                                   float recoveredValue1369;
                                                   joinrecoveredValue1347: {
                                             if (recoveredValue1345 <= recoveredValue1346) {
                                                      int recoveredValue1348 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                      com.spire.presentation.packages.sprwvn recoveredValue1349 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                      int recoveredValue1350 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1349)).size();
                                                      int recoveredValue1351 = (recoveredValue1350 - 1);
                                                      int recoveredValue1352 = (recoveredValue1348 / recoveredValue1351);
                                                      double recoveredValue1353 = (double)(recoveredValue1352);
                                                      double recoveredValue1354 = (recoveredValue1353 * 1.2D);
                                                      float recoveredValue1355 = (float)(recoveredValue1354);
                                                      float recoveredValue1356 = recoveredValue1355;
                                                      recoveredValue1368 = (float)(recoveredValue1356);
                                             recoveredValue1369 = (float)(recoveredValue1355);
                                                      break joinrecoveredValue1347;
                                                   } else {
                                                      int recoveredValue1358 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                      com.spire.presentation.packages.sprwvn recoveredValue1359 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                      int recoveredValue1360 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1359)).size();
                                                      int recoveredValue1361 = (recoveredValue1360 - 1);
                                                      int recoveredValue1362 = (recoveredValue1358 / recoveredValue1361);
                                                      double recoveredValue1363 = (double)(recoveredValue1362);
                                                      double recoveredValue1364 = (recoveredValue1363 * 0.8D);
                                                      float recoveredValue1365 = (float)(recoveredValue1364);
                                                      float recoveredValue1366 = recoveredValue1365;
                                                      recoveredValue1368 = (float)(recoveredValue1366);
                                             recoveredValue1369 = (float)(recoveredValue1365);
                                                      break joinrecoveredValue1347;
                                                   }
                                                   }
                                                   float recoveredValue1370 = recoveredValue1369;
                                                   com.spire.presentation.packages.sprokba recoveredValue1371 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue1372 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue1373: {
                                             if (((java.lang.Object)(recoveredValue1371)) == ((java.lang.Object)(recoveredValue1372))) {
                                                      
                                                      break joinrecoveredValue1373;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1368), (float)(recoveredValue1370));
                                                      
                                                      break joinrecoveredValue1373;
                                                   }
                                                   }
                                                   boolean recoveredValue1376 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue1384;
                                                   joinrecoveredValue1377: {
                                             if ((recoveredValue1376 ? 1 : 0) != 0) {
                                                      double recoveredValue1378 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue1379 = recoveredValue1378;
                                                      recoveredValue1384 = (double)(recoveredValue1379);
                                                      break joinrecoveredValue1377;
                                                   } else {
                                                      double recoveredValue1381 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue1382 = recoveredValue1381;
                                                      recoveredValue1384 = (double)(recoveredValue1382);
                                                      break joinrecoveredValue1377;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue1388 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue1384))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue1389 = recoveredValue1388;
                                                   float recoveredValue1390 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue1391 = (int)(recoveredValue1390);
                                                   boolean recoveredValue1392 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue1389), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue1391));
                                                   joinrecoveredValue1393: {
                                             if ((recoveredValue1392 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue1393;
                                                   } else {
                                                      java.lang.Object[] recoveredValue1395 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue1396 = recoveredValue1395;
                                                      java.lang.Integer recoveredValue1397 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue1396))[0] = recoveredValue1397;
                                                      java.lang.Integer recoveredValue1398 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue1396))[1] = recoveredValue1398;
                                                      ((java.lang.Object[])(recoveredValue1396))[2] = recoveredValue1389;
                                                      ((java.lang.Object[])(recoveredValue1396))[3] = recoveredValue20;
                                                      int recoveredValue1399 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue1396));
                                                      
                                                      break joinrecoveredValue1393;
                                                   }
                                                   }
                                                   int recoveredValue1401 = recoveredValue109 + (1);
                                                   int recoveredValue1402 = (int)(recoveredValue1401);
                                                   int recoveredValue1403 = (int)(recoveredValue1401);
                                                   recoveredValue109 = recoveredValue1402;
                                                   recoveredValue110 = recoveredValue1403;
                                                   continue looprecoveredValue111;
                                                   }
                                                   default: {
                                                   com.spire.presentation.packages.sprokba recoveredValue1404 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue1405 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue1406: {
                                             if (((java.lang.Object)(recoveredValue1404)) == ((java.lang.Object)(recoveredValue1405))) {
                                                      
                                                      break joinrecoveredValue1406;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue1047)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1048), (float)(recoveredValue1049));
                                                      
                                                      break joinrecoveredValue1406;
                                                   }
                                                   }
                                                   boolean recoveredValue1409 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue1417;
                                                   joinrecoveredValue1410: {
                                             if ((recoveredValue1409 ? 1 : 0) != 0) {
                                                      double recoveredValue1411 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue1412 = recoveredValue1411;
                                                      recoveredValue1417 = (double)(recoveredValue1412);
                                                      break joinrecoveredValue1410;
                                                   } else {
                                                      double recoveredValue1414 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue1415 = recoveredValue1414;
                                                      recoveredValue1417 = (double)(recoveredValue1415);
                                                      break joinrecoveredValue1410;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue1421 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue1417))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue1422 = recoveredValue1421;
                                                   float recoveredValue1423 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue1424 = (int)(recoveredValue1423);
                                                   boolean recoveredValue1425 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue1422), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue1424));
                                                   joinrecoveredValue1426: {
                                             if ((recoveredValue1425 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue1426;
                                                   } else {
                                                      java.lang.Object[] recoveredValue1428 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue1429 = recoveredValue1428;
                                                      java.lang.Integer recoveredValue1430 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue1429))[0] = recoveredValue1430;
                                                      java.lang.Integer recoveredValue1431 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue1429))[1] = recoveredValue1431;
                                                      ((java.lang.Object[])(recoveredValue1429))[2] = recoveredValue1422;
                                                      ((java.lang.Object[])(recoveredValue1429))[3] = recoveredValue20;
                                                      int recoveredValue1432 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue1429));
                                                      
                                                      break joinrecoveredValue1426;
                                                   }
                                                   }
                                                   int recoveredValue1434 = recoveredValue109 + (1);
                                                   int recoveredValue1435 = (int)(recoveredValue1434);
                                                   int recoveredValue1436 = (int)(recoveredValue1434);
                                                   recoveredValue109 = recoveredValue1435;
                                                   recoveredValue110 = recoveredValue1436;
                                                   continue looprecoveredValue111;
                                                   }
                                                }
                                             }
                                             }
                                             case 3: {
                                             double recoveredValue1437 = 0.0D;
                                             double recoveredValue1438 = (double)(recoveredValue1437);
                                             double recoveredValue1454;
                                             tryExitrecoveredValue1439: {
                                       try {
                                                com.spire.presentation.packages.sprvz recoveredValue1440 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u2156__u2026_();
                                                int recoveredValue1441 = ((com.spire.presentation.packages.sprvz)(recoveredValue1440)).size();
                                                double recoveredValue1448;
                                                joinrecoveredValue1442: {
                                          if (recoveredValue1441 <= recoveredValue109) {
                                                   recoveredValue1448 = (double)(0.0D);
                                                   break joinrecoveredValue1442;
                                                } else {
                                                   com.spire.presentation.packages.sprvz recoveredValue1444 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u2156__u2026_();
                                                   java.lang.Object recoveredValue1445 = ((com.spire.presentation.packages.sprvz)(recoveredValue1444)).spr_u232C__u00A9_((int)(recoveredValue109));
                                                   double recoveredValue1446 = com.spire.presentation.packages.sprpkja.spr_u250A__u2019_((java.lang.Object)(recoveredValue1445));
                                                   recoveredValue1448 = (double)(recoveredValue1446);
                                                   break joinrecoveredValue1442;
                                                }
                                                }
                                                double recoveredValue1449 = recoveredValue1448;
                                                recoveredValue1438 = (double)(recoveredValue1449);
                                                recoveredValue1454 = (double)(recoveredValue1449);
                                                break tryExitrecoveredValue1439;
                                             } catch (java.lang.Exception recoveredValue1451) {
                                                double recoveredValue1452 = recoveredValue1438;
                                                com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1451));
                                                recoveredValue1454 = (double)(recoveredValue1452);
                                                break tryExitrecoveredValue1439;
                                             }
                                             }
                                             int recoveredValue1455 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
                                             com.spire.presentation.packages.sprwvn recoveredValue1456 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u00AC_;
                                             int recoveredValue1457 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1456)).size();
                                             int recoveredValue1458 = (recoveredValue1457 - 1);
                                             int recoveredValue1459 = (recoveredValue1455 / recoveredValue1458);
                                             double recoveredValue1460 = (double)(recoveredValue1459);
                                             double recoveredValue1461 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u2154__u2026_();
                                             double recoveredValue1462 = (recoveredValue1454 / recoveredValue1461);
                                             double recoveredValue1463 = (recoveredValue1460 * recoveredValue1462);
                                             java.lang.String recoveredValue1464 = java.lang.String.valueOf((double)(recoveredValue1463));
                                             float recoveredValue1465 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue1464));
                                             float recoveredValue1466 = recoveredValue1465;
                                             double recoveredValue1467 = (double)(recoveredValue1454);
                                             double recoveredValue1483;
                                             tryExitrecoveredValue1468: {
                                       try {
                                                com.spire.presentation.packages.sprvz recoveredValue1469 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u233E__u2018_();
                                                int recoveredValue1470 = ((com.spire.presentation.packages.sprvz)(recoveredValue1469)).size();
                                                double recoveredValue1477;
                                                joinrecoveredValue1471: {
                                          if (recoveredValue1470 <= recoveredValue109) {
                                                   recoveredValue1477 = (double)(0.0D);
                                                   break joinrecoveredValue1471;
                                                } else {
                                                   com.spire.presentation.packages.sprvz recoveredValue1473 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u233E__u2018_();
                                                   java.lang.Object recoveredValue1474 = ((com.spire.presentation.packages.sprvz)(recoveredValue1473)).spr_u232C__u00A9_((int)(recoveredValue109));
                                                   double recoveredValue1475 = com.spire.presentation.packages.sprpkja.spr_u250A__u2019_((java.lang.Object)(recoveredValue1474));
                                                   recoveredValue1477 = (double)(recoveredValue1475);
                                                   break joinrecoveredValue1471;
                                                }
                                                }
                                                double recoveredValue1478 = recoveredValue1477;
                                                recoveredValue1467 = (double)(recoveredValue1478);
                                                recoveredValue1483 = (double)(recoveredValue1478);
                                                break tryExitrecoveredValue1468;
                                             } catch (java.lang.Exception recoveredValue1480) {
                                                double recoveredValue1481 = recoveredValue1467;
                                                com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1480));
                                                recoveredValue1483 = (double)(recoveredValue1481);
                                                break tryExitrecoveredValue1468;
                                             }
                                             }
                                             int recoveredValue1484 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
                                             com.spire.presentation.packages.sprwvn recoveredValue1485 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u00AC_;
                                             int recoveredValue1486 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1485)).size();
                                             int recoveredValue1487 = (recoveredValue1486 - 1);
                                             int recoveredValue1488 = (recoveredValue1484 / recoveredValue1487);
                                             double recoveredValue1489 = (double)(recoveredValue1488);
                                             double recoveredValue1490 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u2154__u2026_();
                                             double recoveredValue1491 = (recoveredValue1483 / recoveredValue1490);
                                             double recoveredValue1492 = (recoveredValue1489 * recoveredValue1491);
                                             java.lang.String recoveredValue1493 = java.lang.String.valueOf((double)(recoveredValue1492));
                                             float recoveredValue1494 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue1493));
                                             float recoveredValue1495 = recoveredValue1494;
                                             com.spire.presentation.packages.sprokba recoveredValue1496 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u2583_();
                                             com.spire.presentation.packages.sprokba recoveredValue1497 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                             joinrecoveredValue1498: {
                                       if (((java.lang.Object)(recoveredValue1496)) == ((java.lang.Object)(recoveredValue1497))) {
                                                
                                                break joinrecoveredValue1498;
                                             } else {
                                                boolean recoveredValue1500 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                if ((recoveredValue1500 ? 1 : 0) != 0) {
                                                   float recoveredValue1501 = ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u3181_();
                                                   float recoveredValue1502 = (float)(recoveredValue172);
                                                   float recoveredValue1503 = (recoveredValue1501 + recoveredValue1502);
                                                   ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2514__u253F_((float)(recoveredValue1503));
                                                   
                                                   break joinrecoveredValue1498;
                                                } else {
                                                   float recoveredValue1505 = ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u3181_();
                                                   float recoveredValue1506 = (float)(recoveredValue172);
                                                   float recoveredValue1507 = (recoveredValue1505 - recoveredValue1506);
                                                   ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2514__u253F_((float)(recoveredValue1507));
                                                   
                                                   break joinrecoveredValue1498;
                                                }
                                             }
                                             }
                                             com.spire.presentation.packages.sprokba recoveredValue1509 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u2583_();
                                             com.spire.presentation.packages.sprokba recoveredValue1510 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                             joinrecoveredValue1511: {
                                       if (((java.lang.Object)(recoveredValue1509)) == ((java.lang.Object)(recoveredValue1510))) {
                                                
                                                break joinrecoveredValue1511;
                                             } else {
                                                ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1466), (float)(recoveredValue1495));
                                                
                                                break joinrecoveredValue1511;
                                             }
                                             }
                                             com.spire.presentation.packages.sprrtba recoveredValue1514 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2514__u2109_();
                                             com.spire.presentation.packages.sprrtba recoveredValue1515 = recoveredValue1514;
                                             float recoveredValue1516 = 0.0F;
                                             float recoveredValue1517 = 0.0F;
                                             if (recoveredValue1515 == null) {
                                                com.spire.presentation.packages.sprokba recoveredValue1518 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u2583_();
                                                com.spire.presentation.packages.sprokba recoveredValue1519 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                joinrecoveredValue1520: {
                                          if (((java.lang.Object)(recoveredValue1518)) == ((java.lang.Object)(recoveredValue1519))) {
                                                   
                                                   break joinrecoveredValue1520;
                                                } else {
                                                   ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1516), (float)(recoveredValue1517));
                                                   
                                                   break joinrecoveredValue1520;
                                                }
                                                }
                                                boolean recoveredValue1523 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                double recoveredValue1531;
                                                joinrecoveredValue1524: {
                                          if ((recoveredValue1523 ? 1 : 0) != 0) {
                                                   double recoveredValue1525 = (recoveredValue164 + recoveredValue172);
                                                   double recoveredValue1526 = recoveredValue1525;
                                                   recoveredValue1531 = (double)(recoveredValue1526);
                                                   break joinrecoveredValue1524;
                                                } else {
                                                   double recoveredValue1528 = (recoveredValue164 - recoveredValue172);
                                                   double recoveredValue1529 = recoveredValue1528;
                                                   recoveredValue1531 = (double)(recoveredValue1529);
                                                   break joinrecoveredValue1524;
                                                }
                                                }
                                                com.spire.presentation.packages.sprsuja recoveredValue1535 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue1531))));
                                                com.spire.presentation.packages.sprsuja recoveredValue1536 = recoveredValue1535;
                                                float recoveredValue1537 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                int recoveredValue1538 = (int)(recoveredValue1537);
                                                boolean recoveredValue1539 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue1536), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue1538));
                                                joinrecoveredValue1540: {
                                          if ((recoveredValue1539 ? 1 : 0) == 0) {
                                                   
                                                   break joinrecoveredValue1540;
                                                } else {
                                                   java.lang.Object[] recoveredValue1542 = new java.lang.Object[4];
                                                   java.lang.Object[] recoveredValue1543 = recoveredValue1542;
                                                   java.lang.Integer recoveredValue1544 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                   ((java.lang.Object[])(recoveredValue1543))[0] = recoveredValue1544;
                                                   java.lang.Integer recoveredValue1545 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                   ((java.lang.Object[])(recoveredValue1543))[1] = recoveredValue1545;
                                                   ((java.lang.Object[])(recoveredValue1543))[2] = recoveredValue1536;
                                                   ((java.lang.Object[])(recoveredValue1543))[3] = recoveredValue20;
                                                   int recoveredValue1546 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue1543));
                                                   
                                                   break joinrecoveredValue1540;
                                                }
                                                }
                                                int recoveredValue1548 = recoveredValue109 + (1);
                                                int recoveredValue1549 = (int)(recoveredValue1548);
                                                int recoveredValue1550 = (int)(recoveredValue1548);
                                                recoveredValue109 = recoveredValue1549;
                                                recoveredValue110 = recoveredValue1550;
                                                continue looprecoveredValue111;
                                             } else {
                                                int[] recoveredValue1551 = com.spire.presentation.packages.sprjpba.spr_u2031_;
                                                com.spire.presentation.packages.sprokba recoveredValue1552 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u2583_();
                                                int recoveredValue1553 = ((com.spire.presentation.packages.sprokba)(recoveredValue1552)).ordinal();
                                                int recoveredValue1554 = recoveredValue1551[recoveredValue1553];
                                                switch ((int)(recoveredValue1554)) {
                                                   case 1: {
                                                   float recoveredValue1555 = (float)(recoveredValue1516);
                                                   float recoveredValue1556 = (float)(recoveredValue1517);
                                                   com.spire.presentation.packages.sprpeja recoveredValue1557 = (com.spire.presentation.packages.sprpeja)(arg2);
                                                   looprecoveredValue1558: while (true) {
                                                      if (0 != 0) {
                                                         float recoveredValue1559 = (float)(recoveredValue1555);
                                                         float recoveredValue1560 = (float)(recoveredValue1556);
                                                         com.spire.presentation.packages.sprpeja recoveredValue1561 = (com.spire.presentation.packages.sprpeja)(recoveredValue1557);
                                                         recoveredValue1555 = recoveredValue1559;
                                                         recoveredValue1556 = recoveredValue1560;
                                                         recoveredValue1557 = recoveredValue1561;
                                                         continue looprecoveredValue1558;
                                                      } else {
                                                         int recoveredValue1562 = ((com.spire.presentation.packages.sprpeja)(recoveredValue1557)).spr_u2525__uFEFF__u2014_();
                                                         com.spire.presentation.packages.sprwvn recoveredValue1563 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                         int recoveredValue1564 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1563)).size();
                                                         int recoveredValue1565 = (recoveredValue1564 - 1);
                                                         int recoveredValue1566 = (recoveredValue1562 / recoveredValue1565);
                                                         double recoveredValue1567 = (double)(recoveredValue1566);
                                                         double recoveredValue1568 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_uFE3C__u2026_();
                                                         double recoveredValue1569 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                         double recoveredValue1570 = (recoveredValue1568 / recoveredValue1569);
                                                         double recoveredValue1571 = (recoveredValue1567 * recoveredValue1570);
                                                         java.lang.String recoveredValue1572 = java.lang.String.valueOf((double)(recoveredValue1571));
                                                         float recoveredValue1573 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue1572));
                                                         float recoveredValue1574 = recoveredValue1573;
                                                         float recoveredValue1575 = recoveredValue1573;
                                                         com.spire.presentation.packages.sprokba recoveredValue1576 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u2583_();
                                                         com.spire.presentation.packages.sprokba recoveredValue1577 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                         joinrecoveredValue1578: {
                                                   if (((java.lang.Object)(recoveredValue1576)) == ((java.lang.Object)(recoveredValue1577))) {
                                                            
                                                            break joinrecoveredValue1578;
                                                         } else {
                                                            ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1574), (float)(recoveredValue1575));
                                                            
                                                            break joinrecoveredValue1578;
                                                         }
                                                         }
                                                         boolean recoveredValue1581 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                         double recoveredValue1589;
                                                         joinrecoveredValue1582: {
                                                   if ((recoveredValue1581 ? 1 : 0) != 0) {
                                                            double recoveredValue1583 = (recoveredValue164 + recoveredValue172);
                                                            double recoveredValue1584 = recoveredValue1583;
                                                            recoveredValue1589 = (double)(recoveredValue1584);
                                                            break joinrecoveredValue1582;
                                                         } else {
                                                            double recoveredValue1586 = (recoveredValue164 - recoveredValue172);
                                                            double recoveredValue1587 = recoveredValue1586;
                                                            recoveredValue1589 = (double)(recoveredValue1587);
                                                            break joinrecoveredValue1582;
                                                         }
                                                         }
                                                         com.spire.presentation.packages.sprsuja recoveredValue1593 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue1589))));
                                                         com.spire.presentation.packages.sprsuja recoveredValue1594 = recoveredValue1593;
                                                         float recoveredValue1595 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                         int recoveredValue1596 = (int)(recoveredValue1595);
                                                         boolean recoveredValue1597 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue1594), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue1596));
                                                         joinrecoveredValue1598: {
                                                   if ((recoveredValue1597 ? 1 : 0) == 0) {
                                                            
                                                            break joinrecoveredValue1598;
                                                         } else {
                                                            java.lang.Object[] recoveredValue1600 = new java.lang.Object[4];
                                                            java.lang.Object[] recoveredValue1601 = recoveredValue1600;
                                                            java.lang.Integer recoveredValue1602 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                            ((java.lang.Object[])(recoveredValue1601))[0] = recoveredValue1602;
                                                            java.lang.Integer recoveredValue1603 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                            ((java.lang.Object[])(recoveredValue1601))[1] = recoveredValue1603;
                                                            ((java.lang.Object[])(recoveredValue1601))[2] = recoveredValue1594;
                                                            ((java.lang.Object[])(recoveredValue1601))[3] = recoveredValue20;
                                                            int recoveredValue1604 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue1601));
                                                            
                                                            break joinrecoveredValue1598;
                                                         }
                                                         }
                                                         int recoveredValue1606 = recoveredValue109 + (1);
                                                         int recoveredValue1607 = (int)(recoveredValue1606);
                                                         int recoveredValue1608 = (int)(recoveredValue1606);
                                                         recoveredValue109 = recoveredValue1607;
                                                         recoveredValue110 = recoveredValue1608;
                                                         continue looprecoveredValue111;
                                                      }
                                                   }
                                                   }
                                                   case 2: {
                                                   int recoveredValue1609 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue1610 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue1611 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1610)).size();
                                                   int recoveredValue1612 = (recoveredValue1611 - 1);
                                                   int recoveredValue1613 = (recoveredValue1609 / recoveredValue1612);
                                                   double recoveredValue1614 = (double)(recoveredValue1613);
                                                   double recoveredValue1615 = ((com.spire.presentation.packages.sprloba)(recoveredValue113)).spr_u215F__u2026_();
                                                   double recoveredValue1616 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                   double recoveredValue1617 = (recoveredValue1615 / recoveredValue1616);
                                                   double recoveredValue1618 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_uFE3C__u2026_();
                                                   double recoveredValue1619 = (recoveredValue1618 / 100.0D);
                                                   double recoveredValue1620 = (recoveredValue1617 * recoveredValue1619);
                                                   double recoveredValue1621 = (recoveredValue1614 * recoveredValue1620);
                                                   java.lang.String recoveredValue1622 = java.lang.String.valueOf((double)(recoveredValue1621));
                                                   float recoveredValue1623 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue1622));
                                                   float recoveredValue1624 = recoveredValue1623;
                                                   float recoveredValue1625 = recoveredValue1623;
                                                   com.spire.presentation.packages.sprokba recoveredValue1626 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue1627 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue1628: {
                                             if (((java.lang.Object)(recoveredValue1626)) == ((java.lang.Object)(recoveredValue1627))) {
                                                      
                                                      break joinrecoveredValue1628;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1624), (float)(recoveredValue1625));
                                                      
                                                      break joinrecoveredValue1628;
                                                   }
                                                   }
                                                   boolean recoveredValue1631 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue1639;
                                                   joinrecoveredValue1632: {
                                             if ((recoveredValue1631 ? 1 : 0) != 0) {
                                                      double recoveredValue1633 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue1634 = recoveredValue1633;
                                                      recoveredValue1639 = (double)(recoveredValue1634);
                                                      break joinrecoveredValue1632;
                                                   } else {
                                                      double recoveredValue1636 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue1637 = recoveredValue1636;
                                                      recoveredValue1639 = (double)(recoveredValue1637);
                                                      break joinrecoveredValue1632;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue1643 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue1639))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue1644 = recoveredValue1643;
                                                   float recoveredValue1645 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue1646 = (int)(recoveredValue1645);
                                                   boolean recoveredValue1647 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue1644), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue1646));
                                                   joinrecoveredValue1648: {
                                             if ((recoveredValue1647 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue1648;
                                                   } else {
                                                      java.lang.Object[] recoveredValue1650 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue1651 = recoveredValue1650;
                                                      java.lang.Integer recoveredValue1652 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue1651))[0] = recoveredValue1652;
                                                      java.lang.Integer recoveredValue1653 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue1651))[1] = recoveredValue1653;
                                                      ((java.lang.Object[])(recoveredValue1651))[2] = recoveredValue1644;
                                                      ((java.lang.Object[])(recoveredValue1651))[3] = recoveredValue20;
                                                      int recoveredValue1654 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue1651));
                                                      
                                                      break joinrecoveredValue1648;
                                                   }
                                                   }
                                                   int recoveredValue1656 = recoveredValue109 + (1);
                                                   int recoveredValue1657 = (int)(recoveredValue1656);
                                                   int recoveredValue1658 = (int)(recoveredValue1656);
                                                   recoveredValue109 = recoveredValue1657;
                                                   recoveredValue110 = recoveredValue1658;
                                                   continue looprecoveredValue111;
                                                   }
                                                   case 3: {
                                                   double recoveredValue1659 = 0.0D;
                                                   double recoveredValue1660 = (double)(recoveredValue1659);
                                                   double recoveredValue1676;
                                                   tryExitrecoveredValue1661: {
                                             try {
                                                      com.spire.presentation.packages.sprvz recoveredValue1662 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u2156__u2026_();
                                                      int recoveredValue1663 = ((com.spire.presentation.packages.sprvz)(recoveredValue1662)).size();
                                                      double recoveredValue1670;
                                                      joinrecoveredValue1664: {
                                                if (recoveredValue1663 <= recoveredValue109) {
                                                         recoveredValue1670 = (double)(0.0D);
                                                         break joinrecoveredValue1664;
                                                      } else {
                                                         com.spire.presentation.packages.sprvz recoveredValue1666 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u2156__u2026_();
                                                         java.lang.Object recoveredValue1667 = ((com.spire.presentation.packages.sprvz)(recoveredValue1666)).spr_u232C__u00A9_((int)(recoveredValue109));
                                                         double recoveredValue1668 = com.spire.presentation.packages.sprpkja.spr_u250A__u2019_((java.lang.Object)(recoveredValue1667));
                                                         recoveredValue1670 = (double)(recoveredValue1668);
                                                         break joinrecoveredValue1664;
                                                      }
                                                      }
                                                      double recoveredValue1671 = recoveredValue1670;
                                                      recoveredValue1660 = (double)(recoveredValue1671);
                                                      recoveredValue1676 = (double)(recoveredValue1671);
                                                      break tryExitrecoveredValue1661;
                                                   } catch (java.lang.Exception recoveredValue1673) {
                                                      double recoveredValue1674 = recoveredValue1660;
                                                      com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1673));
                                                      recoveredValue1676 = (double)(recoveredValue1674);
                                                      break tryExitrecoveredValue1661;
                                                   }
                                                   }
                                                   int recoveredValue1677 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue1678 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue1679 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1678)).size();
                                                   int recoveredValue1680 = (recoveredValue1679 - 1);
                                                   int recoveredValue1681 = (recoveredValue1677 / recoveredValue1680);
                                                   double recoveredValue1682 = (double)(recoveredValue1681);
                                                   double recoveredValue1683 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                   double recoveredValue1684 = (recoveredValue1676 / recoveredValue1683);
                                                   double recoveredValue1685 = (recoveredValue1682 * recoveredValue1684);
                                                   java.lang.String recoveredValue1686 = java.lang.String.valueOf((double)(recoveredValue1685));
                                                   float recoveredValue1687 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue1686));
                                                   float recoveredValue1688 = recoveredValue1687;
                                                   double recoveredValue1689 = (double)(recoveredValue1676);
                                                   double recoveredValue1705;
                                                   tryExitrecoveredValue1690: {
                                             try {
                                                      com.spire.presentation.packages.sprvz recoveredValue1691 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u233E__u2018_();
                                                      int recoveredValue1692 = ((com.spire.presentation.packages.sprvz)(recoveredValue1691)).size();
                                                      double recoveredValue1699;
                                                      joinrecoveredValue1693: {
                                                if (recoveredValue1692 <= recoveredValue109) {
                                                         recoveredValue1699 = (double)(0.0D);
                                                         break joinrecoveredValue1693;
                                                      } else {
                                                         com.spire.presentation.packages.sprvz recoveredValue1695 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u233E__u2018_();
                                                         java.lang.Object recoveredValue1696 = ((com.spire.presentation.packages.sprvz)(recoveredValue1695)).spr_u232C__u00A9_((int)(recoveredValue109));
                                                         double recoveredValue1697 = com.spire.presentation.packages.sprpkja.spr_u250A__u2019_((java.lang.Object)(recoveredValue1696));
                                                         recoveredValue1699 = (double)(recoveredValue1697);
                                                         break joinrecoveredValue1693;
                                                      }
                                                      }
                                                      double recoveredValue1700 = recoveredValue1699;
                                                      recoveredValue1689 = (double)(recoveredValue1700);
                                                      recoveredValue1705 = (double)(recoveredValue1700);
                                                      break tryExitrecoveredValue1690;
                                                   } catch (java.lang.Exception recoveredValue1702) {
                                                      double recoveredValue1703 = recoveredValue1689;
                                                      com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue1702));
                                                      recoveredValue1705 = (double)(recoveredValue1703);
                                                      break tryExitrecoveredValue1690;
                                                   }
                                                   }
                                                   int recoveredValue1706 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue1707 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue1708 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1707)).size();
                                                   int recoveredValue1709 = (recoveredValue1708 - 1);
                                                   int recoveredValue1710 = (recoveredValue1706 / recoveredValue1709);
                                                   double recoveredValue1711 = (double)(recoveredValue1710);
                                                   double recoveredValue1712 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                   double recoveredValue1713 = (recoveredValue1705 / recoveredValue1712);
                                                   double recoveredValue1714 = (recoveredValue1711 * recoveredValue1713);
                                                   java.lang.String recoveredValue1715 = java.lang.String.valueOf((double)(recoveredValue1714));
                                                   float recoveredValue1716 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue1715));
                                                   float recoveredValue1717 = recoveredValue1716;
                                                   com.spire.presentation.packages.sprokba recoveredValue1718 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue1719 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue1720: {
                                             if (((java.lang.Object)(recoveredValue1718)) == ((java.lang.Object)(recoveredValue1719))) {
                                                      
                                                      break joinrecoveredValue1720;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1688), (float)(recoveredValue1717));
                                                      
                                                      break joinrecoveredValue1720;
                                                   }
                                                   }
                                                   boolean recoveredValue1723 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue1731;
                                                   joinrecoveredValue1724: {
                                             if ((recoveredValue1723 ? 1 : 0) != 0) {
                                                      double recoveredValue1725 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue1726 = recoveredValue1725;
                                                      recoveredValue1731 = (double)(recoveredValue1726);
                                                      break joinrecoveredValue1724;
                                                   } else {
                                                      double recoveredValue1728 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue1729 = recoveredValue1728;
                                                      recoveredValue1731 = (double)(recoveredValue1729);
                                                      break joinrecoveredValue1724;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue1735 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue1731))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue1736 = recoveredValue1735;
                                                   float recoveredValue1737 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue1738 = (int)(recoveredValue1737);
                                                   boolean recoveredValue1739 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue1736), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue1738));
                                                   joinrecoveredValue1740: {
                                             if ((recoveredValue1739 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue1740;
                                                   } else {
                                                      java.lang.Object[] recoveredValue1742 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue1743 = recoveredValue1742;
                                                      java.lang.Integer recoveredValue1744 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue1743))[0] = recoveredValue1744;
                                                      java.lang.Integer recoveredValue1745 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue1743))[1] = recoveredValue1745;
                                                      ((java.lang.Object[])(recoveredValue1743))[2] = recoveredValue1736;
                                                      ((java.lang.Object[])(recoveredValue1743))[3] = recoveredValue20;
                                                      int recoveredValue1746 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue1743));
                                                      
                                                      break joinrecoveredValue1740;
                                                   }
                                                   }
                                                   int recoveredValue1748 = recoveredValue109 + (1);
                                                   int recoveredValue1749 = (int)(recoveredValue1748);
                                                   int recoveredValue1750 = (int)(recoveredValue1748);
                                                   recoveredValue109 = recoveredValue1749;
                                                   recoveredValue110 = recoveredValue1750;
                                                   continue looprecoveredValue111;
                                                   }
                                                   case 4: {
                                                   int recoveredValue1751 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue1752 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue1753 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1752)).size();
                                                   int recoveredValue1754 = (recoveredValue1753 - 1);
                                                   int recoveredValue1755 = (recoveredValue1751 / recoveredValue1754);
                                                   double recoveredValue1756 = (double)(recoveredValue1755);
                                                   double recoveredValue1757 = (recoveredValue1756 * recoveredValue107);
                                                   double recoveredValue1758 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_uFE3C__u2026_();
                                                   double recoveredValue1759 = (recoveredValue1757 * recoveredValue1758);
                                                   java.lang.String recoveredValue1760 = java.lang.String.valueOf((double)(recoveredValue1759));
                                                   float recoveredValue1761 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue1760));
                                                   float recoveredValue1762 = recoveredValue1761;
                                                   float recoveredValue1763 = recoveredValue1761;
                                                   double recoveredValue1764 = (recoveredValue107 - recoveredValue49);
                                                   double recoveredValue1765 = (recoveredValue42 - recoveredValue33);
                                                   double recoveredValue1766 = (recoveredValue1764 / recoveredValue1765);
                                                   int recoveredValue1767 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   double recoveredValue1768 = (double)(recoveredValue1767);
                                                   double recoveredValue1769 = (recoveredValue1766 * recoveredValue1768);
                                                   float recoveredValue1770 = (float)(recoveredValue1769);
                                                   int recoveredValue1771 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u3181_();
                                                   int recoveredValue1772 = (recoveredValue1771 / arg5);
                                                   float recoveredValue1773 = (float)(recoveredValue1772);
                                                   float recoveredValue1774 = (recoveredValue1770 - recoveredValue1773);
                                                   float recoveredValue1775 = recoveredValue1774;
                                                   com.spire.presentation.packages.sprsuja recoveredValue1778 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2546__uFEFF__u2014_())), (float)(recoveredValue1775));
                                                   com.spire.presentation.packages.sprsuja recoveredValue1779 = recoveredValue1778;
                                                   ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue1779), (float)(recoveredValue1762), (float)(recoveredValue1763));
                                                   com.spire.presentation.packages.sprokba recoveredValue1780 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue1781 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue1782: {
                                             if (((java.lang.Object)(recoveredValue1780)) == ((java.lang.Object)(recoveredValue1781))) {
                                                      
                                                      break joinrecoveredValue1782;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1762), (float)(recoveredValue1763));
                                                      
                                                      break joinrecoveredValue1782;
                                                   }
                                                   }
                                                   boolean recoveredValue1785 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue1793;
                                                   joinrecoveredValue1786: {
                                             if ((recoveredValue1785 ? 1 : 0) != 0) {
                                                      double recoveredValue1787 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue1788 = recoveredValue1787;
                                                      recoveredValue1793 = (double)(recoveredValue1788);
                                                      break joinrecoveredValue1786;
                                                   } else {
                                                      double recoveredValue1790 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue1791 = recoveredValue1790;
                                                      recoveredValue1793 = (double)(recoveredValue1791);
                                                      break joinrecoveredValue1786;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue1797 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue1793))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue1798 = recoveredValue1797;
                                                   float recoveredValue1799 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue1800 = (int)(recoveredValue1799);
                                                   boolean recoveredValue1801 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue1798), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue1800));
                                                   joinrecoveredValue1802: {
                                             if ((recoveredValue1801 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue1802;
                                                   } else {
                                                      java.lang.Object[] recoveredValue1804 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue1805 = recoveredValue1804;
                                                      java.lang.Integer recoveredValue1806 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue1805))[0] = recoveredValue1806;
                                                      java.lang.Integer recoveredValue1807 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue1805))[1] = recoveredValue1807;
                                                      ((java.lang.Object[])(recoveredValue1805))[2] = recoveredValue1798;
                                                      ((java.lang.Object[])(recoveredValue1805))[3] = recoveredValue20;
                                                      int recoveredValue1808 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue1805));
                                                      
                                                      break joinrecoveredValue1802;
                                                   }
                                                   }
                                                   int recoveredValue1810 = recoveredValue109 + (1);
                                                   int recoveredValue1811 = (int)(recoveredValue1810);
                                                   int recoveredValue1812 = (int)(recoveredValue1810);
                                                   recoveredValue109 = recoveredValue1811;
                                                   recoveredValue110 = recoveredValue1812;
                                                   continue looprecoveredValue111;
                                                   }
                                                   case 5: {
                                                   int recoveredValue1813 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   int recoveredValue1814 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
                                                   float recoveredValue1836;
                                                   float recoveredValue1837;
                                                   joinrecoveredValue1815: {
                                             if (recoveredValue1813 <= recoveredValue1814) {
                                                      int recoveredValue1816 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                      com.spire.presentation.packages.sprwvn recoveredValue1817 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                      int recoveredValue1818 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1817)).size();
                                                      int recoveredValue1819 = (recoveredValue1818 - 1);
                                                      int recoveredValue1820 = (recoveredValue1816 / recoveredValue1819);
                                                      double recoveredValue1821 = (double)(recoveredValue1820);
                                                      double recoveredValue1822 = (recoveredValue1821 * 1.2D);
                                                      float recoveredValue1823 = (float)(recoveredValue1822);
                                                      float recoveredValue1824 = recoveredValue1823;
                                                      recoveredValue1836 = (float)(recoveredValue1824);
                                             recoveredValue1837 = (float)(recoveredValue1823);
                                                      break joinrecoveredValue1815;
                                                   } else {
                                                      int recoveredValue1826 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                      com.spire.presentation.packages.sprwvn recoveredValue1827 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                      int recoveredValue1828 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1827)).size();
                                                      int recoveredValue1829 = (recoveredValue1828 - 1);
                                                      int recoveredValue1830 = (recoveredValue1826 / recoveredValue1829);
                                                      double recoveredValue1831 = (double)(recoveredValue1830);
                                                      double recoveredValue1832 = (recoveredValue1831 * 0.8D);
                                                      float recoveredValue1833 = (float)(recoveredValue1832);
                                                      float recoveredValue1834 = recoveredValue1833;
                                                      recoveredValue1836 = (float)(recoveredValue1834);
                                             recoveredValue1837 = (float)(recoveredValue1833);
                                                      break joinrecoveredValue1815;
                                                   }
                                                   }
                                                   float recoveredValue1838 = recoveredValue1837;
                                                   com.spire.presentation.packages.sprokba recoveredValue1839 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue1840 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue1841: {
                                             if (((java.lang.Object)(recoveredValue1839)) == ((java.lang.Object)(recoveredValue1840))) {
                                                      
                                                      break joinrecoveredValue1841;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1836), (float)(recoveredValue1838));
                                                      
                                                      break joinrecoveredValue1841;
                                                   }
                                                   }
                                                   boolean recoveredValue1844 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue1852;
                                                   joinrecoveredValue1845: {
                                             if ((recoveredValue1844 ? 1 : 0) != 0) {
                                                      double recoveredValue1846 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue1847 = recoveredValue1846;
                                                      recoveredValue1852 = (double)(recoveredValue1847);
                                                      break joinrecoveredValue1845;
                                                   } else {
                                                      double recoveredValue1849 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue1850 = recoveredValue1849;
                                                      recoveredValue1852 = (double)(recoveredValue1850);
                                                      break joinrecoveredValue1845;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue1856 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue1852))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue1857 = recoveredValue1856;
                                                   float recoveredValue1858 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue1859 = (int)(recoveredValue1858);
                                                   boolean recoveredValue1860 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue1857), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue1859));
                                                   joinrecoveredValue1861: {
                                             if ((recoveredValue1860 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue1861;
                                                   } else {
                                                      java.lang.Object[] recoveredValue1863 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue1864 = recoveredValue1863;
                                                      java.lang.Integer recoveredValue1865 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue1864))[0] = recoveredValue1865;
                                                      java.lang.Integer recoveredValue1866 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue1864))[1] = recoveredValue1866;
                                                      ((java.lang.Object[])(recoveredValue1864))[2] = recoveredValue1857;
                                                      ((java.lang.Object[])(recoveredValue1864))[3] = recoveredValue20;
                                                      int recoveredValue1867 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue1864));
                                                      
                                                      break joinrecoveredValue1861;
                                                   }
                                                   }
                                                   int recoveredValue1869 = recoveredValue109 + (1);
                                                   int recoveredValue1870 = (int)(recoveredValue1869);
                                                   int recoveredValue1871 = (int)(recoveredValue1869);
                                                   recoveredValue109 = recoveredValue1870;
                                                   recoveredValue110 = recoveredValue1871;
                                                   continue looprecoveredValue111;
                                                   }
                                                   default: {
                                                   com.spire.presentation.packages.sprokba recoveredValue1872 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue1873 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue1874: {
                                             if (((java.lang.Object)(recoveredValue1872)) == ((java.lang.Object)(recoveredValue1873))) {
                                                      
                                                      break joinrecoveredValue1874;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue1515)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1516), (float)(recoveredValue1517));
                                                      
                                                      break joinrecoveredValue1874;
                                                   }
                                                   }
                                                   boolean recoveredValue1877 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue1885;
                                                   joinrecoveredValue1878: {
                                             if ((recoveredValue1877 ? 1 : 0) != 0) {
                                                      double recoveredValue1879 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue1880 = recoveredValue1879;
                                                      recoveredValue1885 = (double)(recoveredValue1880);
                                                      break joinrecoveredValue1878;
                                                   } else {
                                                      double recoveredValue1882 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue1883 = recoveredValue1882;
                                                      recoveredValue1885 = (double)(recoveredValue1883);
                                                      break joinrecoveredValue1878;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue1889 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue1885))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue1890 = recoveredValue1889;
                                                   float recoveredValue1891 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue1892 = (int)(recoveredValue1891);
                                                   boolean recoveredValue1893 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue1890), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue1892));
                                                   joinrecoveredValue1894: {
                                             if ((recoveredValue1893 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue1894;
                                                   } else {
                                                      java.lang.Object[] recoveredValue1896 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue1897 = recoveredValue1896;
                                                      java.lang.Integer recoveredValue1898 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue1897))[0] = recoveredValue1898;
                                                      java.lang.Integer recoveredValue1899 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue1897))[1] = recoveredValue1899;
                                                      ((java.lang.Object[])(recoveredValue1897))[2] = recoveredValue1890;
                                                      ((java.lang.Object[])(recoveredValue1897))[3] = recoveredValue20;
                                                      int recoveredValue1900 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue1897));
                                                      
                                                      break joinrecoveredValue1894;
                                                   }
                                                   }
                                                   int recoveredValue1902 = recoveredValue109 + (1);
                                                   int recoveredValue1903 = (int)(recoveredValue1902);
                                                   int recoveredValue1904 = (int)(recoveredValue1902);
                                                   recoveredValue109 = recoveredValue1903;
                                                   recoveredValue110 = recoveredValue1904;
                                                   continue looprecoveredValue111;
                                                   }
                                                }
                                             }
                                             }
                                             case 4: {
                                             int recoveredValue1905 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
                                             com.spire.presentation.packages.sprwvn recoveredValue1906 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u00AC_;
                                             int recoveredValue1907 = ((com.spire.presentation.packages.sprwvn)(recoveredValue1906)).size();
                                             int recoveredValue1908 = (recoveredValue1907 - 1);
                                             int recoveredValue1909 = (recoveredValue1905 / recoveredValue1908);
                                             double recoveredValue1910 = (double)(recoveredValue1909);
                                             double recoveredValue1911 = (recoveredValue1910 * recoveredValue104);
                                             double recoveredValue1912 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_uFE3C__u2026_();
                                             double recoveredValue1913 = (recoveredValue1911 * recoveredValue1912);
                                             java.lang.String recoveredValue1914 = java.lang.String.valueOf((double)(recoveredValue1913));
                                             float recoveredValue1915 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue1914));
                                             float recoveredValue1916 = recoveredValue1915;
                                             float recoveredValue1917 = recoveredValue1915;
                                             boolean recoveredValue1918 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                             joinrecoveredValue1919: {
                                       if ((recoveredValue1918 ? 1 : 0) != 0) {
                                                float recoveredValue1920 = ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u3181_();
                                                float recoveredValue1921 = (float)(recoveredValue172);
                                                float recoveredValue1922 = (recoveredValue1920 + recoveredValue1921);
                                                ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2514__u253F_((float)(recoveredValue1922));
                                                
                                                break joinrecoveredValue1919;
                                             } else {
                                                float recoveredValue1924 = ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u3181_();
                                                float recoveredValue1925 = (float)(recoveredValue172);
                                                float recoveredValue1926 = (recoveredValue1924 - recoveredValue1925);
                                                ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2514__u253F_((float)(recoveredValue1926));
                                                
                                                break joinrecoveredValue1919;
                                             }
                                             }
                                             float recoveredValue1928 = (float)(recoveredValue84);
                                             double recoveredValue1929 = (double)(recoveredValue1928);
                                             double recoveredValue1930 = (recoveredValue104 - recoveredValue58);
                                             double recoveredValue1931 = (recoveredValue1929 * recoveredValue1930);
                                             double recoveredValue1932 = recoveredValue1931;
                                             boolean recoveredValue1933 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u215A__u00B6_();
                                             double recoveredValue1949;
                                             joinrecoveredValue1934: {
                                       if ((recoveredValue1933 ? 1 : 0) != 0) {
                                                double recoveredValue1935 = (recoveredValue84 / 2.0D);
                                                float recoveredValue1936 = (float)(recoveredValue1935);
                                                double recoveredValue1937 = (double)(recoveredValue1936);
                                                double recoveredValue1938 = (recoveredValue1932 - recoveredValue1937);
                                                double recoveredValue1939 = recoveredValue1938;
                                                recoveredValue1949 = (double)(recoveredValue1939);
                                                break joinrecoveredValue1934;
                                             } else {
                                                boolean recoveredValue1941 = ((com.spire.presentation.packages.sprlmba)(recoveredValue5)).spr_u322F__u20E0__u2026_();
                                                if ((recoveredValue1941 ? 1 : 0) == 0) {
                                                   recoveredValue1949 = (double)(recoveredValue1932);
                                                   break joinrecoveredValue1934;
                                                } else {
                                                   double recoveredValue1943 = (recoveredValue84 / 2.0D);
                                                   float recoveredValue1944 = (float)(recoveredValue1943);
                                                   double recoveredValue1945 = (double)(recoveredValue1944);
                                                   double recoveredValue1946 = (recoveredValue1932 - recoveredValue1945);
                                                   double recoveredValue1947 = recoveredValue1946;
                                                   recoveredValue1949 = (double)(recoveredValue1947);
                                                   break joinrecoveredValue1934;
                                                }
                                             }
                                             }
                                             boolean recoveredValue1950 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u2022__u2018_();
                                             double recoveredValue1964;
                                             joinrecoveredValue1951: {
                                       if ((recoveredValue1950 ? 1 : 0) == 0) {
                                                int recoveredValue1952 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2546__uFEFF__u2014_();
                                                double recoveredValue1953 = (double)(recoveredValue1952);
                                                double recoveredValue1954 = (recoveredValue1953 + recoveredValue1949);
                                                double recoveredValue1955 = recoveredValue1954;
                                                recoveredValue1964 = (double)(recoveredValue1955);
                                                break joinrecoveredValue1951;
                                             } else {
                                                int recoveredValue1957 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2546__uFEFF__u2014_();
                                                int recoveredValue1958 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
                                                int recoveredValue1959 = (recoveredValue1957 + recoveredValue1958);
                                                double recoveredValue1960 = (double)(recoveredValue1959);
                                                double recoveredValue1961 = (recoveredValue1960 - recoveredValue1949);
                                                double recoveredValue1962 = recoveredValue1961;
                                                recoveredValue1964 = (double)(recoveredValue1962);
                                                break joinrecoveredValue1951;
                                             }
                                             }
                                             com.spire.presentation.packages.sprsuja recoveredValue1968 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue1964))), (float)((((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u3181_())));
                                             com.spire.presentation.packages.sprsuja recoveredValue1969 = recoveredValue1968;
                                             ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue1969), (float)(recoveredValue1916), (float)(recoveredValue1917));
                                             com.spire.presentation.packages.sprokba recoveredValue1970 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u2583_();
                                             com.spire.presentation.packages.sprokba recoveredValue1971 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                             joinrecoveredValue1972: {
                                       if (((java.lang.Object)(recoveredValue1970)) == ((java.lang.Object)(recoveredValue1971))) {
                                                
                                                break joinrecoveredValue1972;
                                             } else {
                                                boolean recoveredValue1974 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                if ((recoveredValue1974 ? 1 : 0) != 0) {
                                                   float recoveredValue1975 = ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u3181_();
                                                   float recoveredValue1976 = (float)(recoveredValue172);
                                                   float recoveredValue1977 = (recoveredValue1975 + recoveredValue1976);
                                                   ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2514__u253F_((float)(recoveredValue1977));
                                                   
                                                   break joinrecoveredValue1972;
                                                } else {
                                                   float recoveredValue1979 = ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u3181_();
                                                   float recoveredValue1980 = (float)(recoveredValue172);
                                                   float recoveredValue1981 = (recoveredValue1979 - recoveredValue1980);
                                                   ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2514__u253F_((float)(recoveredValue1981));
                                                   
                                                   break joinrecoveredValue1972;
                                                }
                                             }
                                             }
                                             com.spire.presentation.packages.sprokba recoveredValue1983 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u2583_();
                                             com.spire.presentation.packages.sprokba recoveredValue1984 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                             joinrecoveredValue1985: {
                                       if (((java.lang.Object)(recoveredValue1983)) == ((java.lang.Object)(recoveredValue1984))) {
                                                
                                                break joinrecoveredValue1985;
                                             } else {
                                                ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1916), (float)(recoveredValue1917));
                                                
                                                break joinrecoveredValue1985;
                                             }
                                             }
                                             com.spire.presentation.packages.sprrtba recoveredValue1988 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2514__u2109_();
                                             com.spire.presentation.packages.sprrtba recoveredValue1989 = recoveredValue1988;
                                             float recoveredValue1990 = 0.0F;
                                             float recoveredValue1991 = 0.0F;
                                             if (recoveredValue1989 == null) {
                                                com.spire.presentation.packages.sprokba recoveredValue1992 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u2583_();
                                                com.spire.presentation.packages.sprokba recoveredValue1993 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                joinrecoveredValue1994: {
                                          if (((java.lang.Object)(recoveredValue1992)) == ((java.lang.Object)(recoveredValue1993))) {
                                                   
                                                   break joinrecoveredValue1994;
                                                } else {
                                                   ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1990), (float)(recoveredValue1991));
                                                   
                                                   break joinrecoveredValue1994;
                                                }
                                                }
                                                boolean recoveredValue1997 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                double recoveredValue2005;
                                                joinrecoveredValue1998: {
                                          if ((recoveredValue1997 ? 1 : 0) != 0) {
                                                   double recoveredValue1999 = (recoveredValue164 + recoveredValue172);
                                                   double recoveredValue2000 = recoveredValue1999;
                                                   recoveredValue2005 = (double)(recoveredValue2000);
                                                   break joinrecoveredValue1998;
                                                } else {
                                                   double recoveredValue2002 = (recoveredValue164 - recoveredValue172);
                                                   double recoveredValue2003 = recoveredValue2002;
                                                   recoveredValue2005 = (double)(recoveredValue2003);
                                                   break joinrecoveredValue1998;
                                                }
                                                }
                                                com.spire.presentation.packages.sprsuja recoveredValue2009 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2005))));
                                                com.spire.presentation.packages.sprsuja recoveredValue2010 = recoveredValue2009;
                                                float recoveredValue2011 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                int recoveredValue2012 = (int)(recoveredValue2011);
                                                boolean recoveredValue2013 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2010), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2012));
                                                joinrecoveredValue2014: {
                                          if ((recoveredValue2013 ? 1 : 0) == 0) {
                                                   
                                                   break joinrecoveredValue2014;
                                                } else {
                                                   java.lang.Object[] recoveredValue2016 = new java.lang.Object[4];
                                                   java.lang.Object[] recoveredValue2017 = recoveredValue2016;
                                                   java.lang.Integer recoveredValue2018 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                   ((java.lang.Object[])(recoveredValue2017))[0] = recoveredValue2018;
                                                   java.lang.Integer recoveredValue2019 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                   ((java.lang.Object[])(recoveredValue2017))[1] = recoveredValue2019;
                                                   ((java.lang.Object[])(recoveredValue2017))[2] = recoveredValue2010;
                                                   ((java.lang.Object[])(recoveredValue2017))[3] = recoveredValue20;
                                                   int recoveredValue2020 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2017));
                                                   
                                                   break joinrecoveredValue2014;
                                                }
                                                }
                                                int recoveredValue2022 = recoveredValue109 + (1);
                                                int recoveredValue2023 = (int)(recoveredValue2022);
                                                int recoveredValue2024 = (int)(recoveredValue2022);
                                                recoveredValue109 = recoveredValue2023;
                                                recoveredValue110 = recoveredValue2024;
                                                continue looprecoveredValue111;
                                             } else {
                                                int[] recoveredValue2025 = com.spire.presentation.packages.sprjpba.spr_u2031_;
                                                com.spire.presentation.packages.sprokba recoveredValue2026 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u2583_();
                                                int recoveredValue2027 = ((com.spire.presentation.packages.sprokba)(recoveredValue2026)).ordinal();
                                                int recoveredValue2028 = recoveredValue2025[recoveredValue2027];
                                                switch ((int)(recoveredValue2028)) {
                                                   case 1: {
                                                   float recoveredValue2029 = (float)(recoveredValue1990);
                                                   float recoveredValue2030 = (float)(recoveredValue1991);
                                                   com.spire.presentation.packages.sprpeja recoveredValue2031 = (com.spire.presentation.packages.sprpeja)(arg2);
                                                   looprecoveredValue2032: while (true) {
                                                      if (0 != 0) {
                                                         float recoveredValue2033 = (float)(recoveredValue2029);
                                                         float recoveredValue2034 = (float)(recoveredValue2030);
                                                         com.spire.presentation.packages.sprpeja recoveredValue2035 = (com.spire.presentation.packages.sprpeja)(recoveredValue2031);
                                                         recoveredValue2029 = recoveredValue2033;
                                                         recoveredValue2030 = recoveredValue2034;
                                                         recoveredValue2031 = recoveredValue2035;
                                                         continue looprecoveredValue2032;
                                                      } else {
                                                         int recoveredValue2036 = ((com.spire.presentation.packages.sprpeja)(recoveredValue2031)).spr_u2525__uFEFF__u2014_();
                                                         com.spire.presentation.packages.sprwvn recoveredValue2037 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                         int recoveredValue2038 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2037)).size();
                                                         int recoveredValue2039 = (recoveredValue2038 - 1);
                                                         int recoveredValue2040 = (recoveredValue2036 / recoveredValue2039);
                                                         double recoveredValue2041 = (double)(recoveredValue2040);
                                                         double recoveredValue2042 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_uFE3C__u2026_();
                                                         double recoveredValue2043 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                         double recoveredValue2044 = (recoveredValue2042 / recoveredValue2043);
                                                         double recoveredValue2045 = (recoveredValue2041 * recoveredValue2044);
                                                         java.lang.String recoveredValue2046 = java.lang.String.valueOf((double)(recoveredValue2045));
                                                         float recoveredValue2047 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue2046));
                                                         float recoveredValue2048 = recoveredValue2047;
                                                         float recoveredValue2049 = recoveredValue2047;
                                                         com.spire.presentation.packages.sprokba recoveredValue2050 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u2583_();
                                                         com.spire.presentation.packages.sprokba recoveredValue2051 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                         joinrecoveredValue2052: {
                                                   if (((java.lang.Object)(recoveredValue2050)) == ((java.lang.Object)(recoveredValue2051))) {
                                                            
                                                            break joinrecoveredValue2052;
                                                         } else {
                                                            ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2048), (float)(recoveredValue2049));
                                                            
                                                            break joinrecoveredValue2052;
                                                         }
                                                         }
                                                         boolean recoveredValue2055 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                         double recoveredValue2063;
                                                         joinrecoveredValue2056: {
                                                   if ((recoveredValue2055 ? 1 : 0) != 0) {
                                                            double recoveredValue2057 = (recoveredValue164 + recoveredValue172);
                                                            double recoveredValue2058 = recoveredValue2057;
                                                            recoveredValue2063 = (double)(recoveredValue2058);
                                                            break joinrecoveredValue2056;
                                                         } else {
                                                            double recoveredValue2060 = (recoveredValue164 - recoveredValue172);
                                                            double recoveredValue2061 = recoveredValue2060;
                                                            recoveredValue2063 = (double)(recoveredValue2061);
                                                            break joinrecoveredValue2056;
                                                         }
                                                         }
                                                         com.spire.presentation.packages.sprsuja recoveredValue2067 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2063))));
                                                         com.spire.presentation.packages.sprsuja recoveredValue2068 = recoveredValue2067;
                                                         float recoveredValue2069 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                         int recoveredValue2070 = (int)(recoveredValue2069);
                                                         boolean recoveredValue2071 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2068), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2070));
                                                         joinrecoveredValue2072: {
                                                   if ((recoveredValue2071 ? 1 : 0) == 0) {
                                                            
                                                            break joinrecoveredValue2072;
                                                         } else {
                                                            java.lang.Object[] recoveredValue2074 = new java.lang.Object[4];
                                                            java.lang.Object[] recoveredValue2075 = recoveredValue2074;
                                                            java.lang.Integer recoveredValue2076 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                            ((java.lang.Object[])(recoveredValue2075))[0] = recoveredValue2076;
                                                            java.lang.Integer recoveredValue2077 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                            ((java.lang.Object[])(recoveredValue2075))[1] = recoveredValue2077;
                                                            ((java.lang.Object[])(recoveredValue2075))[2] = recoveredValue2068;
                                                            ((java.lang.Object[])(recoveredValue2075))[3] = recoveredValue20;
                                                            int recoveredValue2078 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2075));
                                                            
                                                            break joinrecoveredValue2072;
                                                         }
                                                         }
                                                         int recoveredValue2080 = recoveredValue109 + (1);
                                                         int recoveredValue2081 = (int)(recoveredValue2080);
                                                         int recoveredValue2082 = (int)(recoveredValue2080);
                                                         recoveredValue109 = recoveredValue2081;
                                                         recoveredValue110 = recoveredValue2082;
                                                         continue looprecoveredValue111;
                                                      }
                                                   }
                                                   }
                                                   case 2: {
                                                   int recoveredValue2083 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue2084 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue2085 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2084)).size();
                                                   int recoveredValue2086 = (recoveredValue2085 - 1);
                                                   int recoveredValue2087 = (recoveredValue2083 / recoveredValue2086);
                                                   double recoveredValue2088 = (double)(recoveredValue2087);
                                                   double recoveredValue2089 = ((com.spire.presentation.packages.sprloba)(recoveredValue113)).spr_u215F__u2026_();
                                                   double recoveredValue2090 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                   double recoveredValue2091 = (recoveredValue2089 / recoveredValue2090);
                                                   double recoveredValue2092 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_uFE3C__u2026_();
                                                   double recoveredValue2093 = (recoveredValue2092 / 100.0D);
                                                   double recoveredValue2094 = (recoveredValue2091 * recoveredValue2093);
                                                   double recoveredValue2095 = (recoveredValue2088 * recoveredValue2094);
                                                   java.lang.String recoveredValue2096 = java.lang.String.valueOf((double)(recoveredValue2095));
                                                   float recoveredValue2097 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue2096));
                                                   float recoveredValue2098 = recoveredValue2097;
                                                   float recoveredValue2099 = recoveredValue2097;
                                                   com.spire.presentation.packages.sprokba recoveredValue2100 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue2101 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue2102: {
                                             if (((java.lang.Object)(recoveredValue2100)) == ((java.lang.Object)(recoveredValue2101))) {
                                                      
                                                      break joinrecoveredValue2102;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2098), (float)(recoveredValue2099));
                                                      
                                                      break joinrecoveredValue2102;
                                                   }
                                                   }
                                                   boolean recoveredValue2105 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue2113;
                                                   joinrecoveredValue2106: {
                                             if ((recoveredValue2105 ? 1 : 0) != 0) {
                                                      double recoveredValue2107 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue2108 = recoveredValue2107;
                                                      recoveredValue2113 = (double)(recoveredValue2108);
                                                      break joinrecoveredValue2106;
                                                   } else {
                                                      double recoveredValue2110 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue2111 = recoveredValue2110;
                                                      recoveredValue2113 = (double)(recoveredValue2111);
                                                      break joinrecoveredValue2106;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue2117 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2113))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2118 = recoveredValue2117;
                                                   float recoveredValue2119 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue2120 = (int)(recoveredValue2119);
                                                   boolean recoveredValue2121 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2118), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2120));
                                                   joinrecoveredValue2122: {
                                             if ((recoveredValue2121 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue2122;
                                                   } else {
                                                      java.lang.Object[] recoveredValue2124 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue2125 = recoveredValue2124;
                                                      java.lang.Integer recoveredValue2126 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue2125))[0] = recoveredValue2126;
                                                      java.lang.Integer recoveredValue2127 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue2125))[1] = recoveredValue2127;
                                                      ((java.lang.Object[])(recoveredValue2125))[2] = recoveredValue2118;
                                                      ((java.lang.Object[])(recoveredValue2125))[3] = recoveredValue20;
                                                      int recoveredValue2128 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2125));
                                                      
                                                      break joinrecoveredValue2122;
                                                   }
                                                   }
                                                   int recoveredValue2130 = recoveredValue109 + (1);
                                                   int recoveredValue2131 = (int)(recoveredValue2130);
                                                   int recoveredValue2132 = (int)(recoveredValue2130);
                                                   recoveredValue109 = recoveredValue2131;
                                                   recoveredValue110 = recoveredValue2132;
                                                   continue looprecoveredValue111;
                                                   }
                                                   case 3: {
                                                   double recoveredValue2133 = 0.0D;
                                                   double recoveredValue2134 = (double)(recoveredValue2133);
                                                   double recoveredValue2150;
                                                   tryExitrecoveredValue2135: {
                                             try {
                                                      com.spire.presentation.packages.sprvz recoveredValue2136 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u2156__u2026_();
                                                      int recoveredValue2137 = ((com.spire.presentation.packages.sprvz)(recoveredValue2136)).size();
                                                      double recoveredValue2144;
                                                      joinrecoveredValue2138: {
                                                if (recoveredValue2137 <= recoveredValue109) {
                                                         recoveredValue2144 = (double)(0.0D);
                                                         break joinrecoveredValue2138;
                                                      } else {
                                                         com.spire.presentation.packages.sprvz recoveredValue2140 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u2156__u2026_();
                                                         java.lang.Object recoveredValue2141 = ((com.spire.presentation.packages.sprvz)(recoveredValue2140)).spr_u232C__u00A9_((int)(recoveredValue109));
                                                         double recoveredValue2142 = com.spire.presentation.packages.sprpkja.spr_u250A__u2019_((java.lang.Object)(recoveredValue2141));
                                                         recoveredValue2144 = (double)(recoveredValue2142);
                                                         break joinrecoveredValue2138;
                                                      }
                                                      }
                                                      double recoveredValue2145 = recoveredValue2144;
                                                      recoveredValue2134 = (double)(recoveredValue2145);
                                                      recoveredValue2150 = (double)(recoveredValue2145);
                                                      break tryExitrecoveredValue2135;
                                                   } catch (java.lang.Exception recoveredValue2147) {
                                                      double recoveredValue2148 = recoveredValue2134;
                                                      com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue2147));
                                                      recoveredValue2150 = (double)(recoveredValue2148);
                                                      break tryExitrecoveredValue2135;
                                                   }
                                                   }
                                                   int recoveredValue2151 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue2152 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue2153 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2152)).size();
                                                   int recoveredValue2154 = (recoveredValue2153 - 1);
                                                   int recoveredValue2155 = (recoveredValue2151 / recoveredValue2154);
                                                   double recoveredValue2156 = (double)(recoveredValue2155);
                                                   double recoveredValue2157 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                   double recoveredValue2158 = (recoveredValue2150 / recoveredValue2157);
                                                   double recoveredValue2159 = (recoveredValue2156 * recoveredValue2158);
                                                   java.lang.String recoveredValue2160 = java.lang.String.valueOf((double)(recoveredValue2159));
                                                   float recoveredValue2161 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue2160));
                                                   float recoveredValue2162 = recoveredValue2161;
                                                   double recoveredValue2163 = (double)(recoveredValue2150);
                                                   double recoveredValue2179;
                                                   tryExitrecoveredValue2164: {
                                             try {
                                                      com.spire.presentation.packages.sprvz recoveredValue2165 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u233E__u2018_();
                                                      int recoveredValue2166 = ((com.spire.presentation.packages.sprvz)(recoveredValue2165)).size();
                                                      double recoveredValue2173;
                                                      joinrecoveredValue2167: {
                                                if (recoveredValue2166 <= recoveredValue109) {
                                                         recoveredValue2173 = (double)(0.0D);
                                                         break joinrecoveredValue2167;
                                                      } else {
                                                         com.spire.presentation.packages.sprvz recoveredValue2169 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u233E__u2018_();
                                                         java.lang.Object recoveredValue2170 = ((com.spire.presentation.packages.sprvz)(recoveredValue2169)).spr_u232C__u00A9_((int)(recoveredValue109));
                                                         double recoveredValue2171 = com.spire.presentation.packages.sprpkja.spr_u250A__u2019_((java.lang.Object)(recoveredValue2170));
                                                         recoveredValue2173 = (double)(recoveredValue2171);
                                                         break joinrecoveredValue2167;
                                                      }
                                                      }
                                                      double recoveredValue2174 = recoveredValue2173;
                                                      recoveredValue2163 = (double)(recoveredValue2174);
                                                      recoveredValue2179 = (double)(recoveredValue2174);
                                                      break tryExitrecoveredValue2164;
                                                   } catch (java.lang.Exception recoveredValue2176) {
                                                      double recoveredValue2177 = recoveredValue2163;
                                                      com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue2176));
                                                      recoveredValue2179 = (double)(recoveredValue2177);
                                                      break tryExitrecoveredValue2164;
                                                   }
                                                   }
                                                   int recoveredValue2180 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue2181 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue2182 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2181)).size();
                                                   int recoveredValue2183 = (recoveredValue2182 - 1);
                                                   int recoveredValue2184 = (recoveredValue2180 / recoveredValue2183);
                                                   double recoveredValue2185 = (double)(recoveredValue2184);
                                                   double recoveredValue2186 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                   double recoveredValue2187 = (recoveredValue2179 / recoveredValue2186);
                                                   double recoveredValue2188 = (recoveredValue2185 * recoveredValue2187);
                                                   java.lang.String recoveredValue2189 = java.lang.String.valueOf((double)(recoveredValue2188));
                                                   float recoveredValue2190 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue2189));
                                                   float recoveredValue2191 = recoveredValue2190;
                                                   com.spire.presentation.packages.sprokba recoveredValue2192 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue2193 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue2194: {
                                             if (((java.lang.Object)(recoveredValue2192)) == ((java.lang.Object)(recoveredValue2193))) {
                                                      
                                                      break joinrecoveredValue2194;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2162), (float)(recoveredValue2191));
                                                      
                                                      break joinrecoveredValue2194;
                                                   }
                                                   }
                                                   boolean recoveredValue2197 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue2205;
                                                   joinrecoveredValue2198: {
                                             if ((recoveredValue2197 ? 1 : 0) != 0) {
                                                      double recoveredValue2199 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue2200 = recoveredValue2199;
                                                      recoveredValue2205 = (double)(recoveredValue2200);
                                                      break joinrecoveredValue2198;
                                                   } else {
                                                      double recoveredValue2202 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue2203 = recoveredValue2202;
                                                      recoveredValue2205 = (double)(recoveredValue2203);
                                                      break joinrecoveredValue2198;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue2209 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2205))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2210 = recoveredValue2209;
                                                   float recoveredValue2211 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue2212 = (int)(recoveredValue2211);
                                                   boolean recoveredValue2213 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2210), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2212));
                                                   joinrecoveredValue2214: {
                                             if ((recoveredValue2213 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue2214;
                                                   } else {
                                                      java.lang.Object[] recoveredValue2216 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue2217 = recoveredValue2216;
                                                      java.lang.Integer recoveredValue2218 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue2217))[0] = recoveredValue2218;
                                                      java.lang.Integer recoveredValue2219 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue2217))[1] = recoveredValue2219;
                                                      ((java.lang.Object[])(recoveredValue2217))[2] = recoveredValue2210;
                                                      ((java.lang.Object[])(recoveredValue2217))[3] = recoveredValue20;
                                                      int recoveredValue2220 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2217));
                                                      
                                                      break joinrecoveredValue2214;
                                                   }
                                                   }
                                                   int recoveredValue2222 = recoveredValue109 + (1);
                                                   int recoveredValue2223 = (int)(recoveredValue2222);
                                                   int recoveredValue2224 = (int)(recoveredValue2222);
                                                   recoveredValue109 = recoveredValue2223;
                                                   recoveredValue110 = recoveredValue2224;
                                                   continue looprecoveredValue111;
                                                   }
                                                   case 4: {
                                                   int recoveredValue2225 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue2226 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue2227 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2226)).size();
                                                   int recoveredValue2228 = (recoveredValue2227 - 1);
                                                   int recoveredValue2229 = (recoveredValue2225 / recoveredValue2228);
                                                   double recoveredValue2230 = (double)(recoveredValue2229);
                                                   double recoveredValue2231 = (recoveredValue2230 * recoveredValue107);
                                                   double recoveredValue2232 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_uFE3C__u2026_();
                                                   double recoveredValue2233 = (recoveredValue2231 * recoveredValue2232);
                                                   java.lang.String recoveredValue2234 = java.lang.String.valueOf((double)(recoveredValue2233));
                                                   float recoveredValue2235 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue2234));
                                                   float recoveredValue2236 = recoveredValue2235;
                                                   float recoveredValue2237 = recoveredValue2235;
                                                   double recoveredValue2238 = (recoveredValue107 - recoveredValue49);
                                                   double recoveredValue2239 = (recoveredValue42 - recoveredValue33);
                                                   double recoveredValue2240 = (recoveredValue2238 / recoveredValue2239);
                                                   int recoveredValue2241 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   double recoveredValue2242 = (double)(recoveredValue2241);
                                                   double recoveredValue2243 = (recoveredValue2240 * recoveredValue2242);
                                                   float recoveredValue2244 = (float)(recoveredValue2243);
                                                   int recoveredValue2245 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u3181_();
                                                   int recoveredValue2246 = (recoveredValue2245 / arg5);
                                                   float recoveredValue2247 = (float)(recoveredValue2246);
                                                   float recoveredValue2248 = (recoveredValue2244 - recoveredValue2247);
                                                   float recoveredValue2249 = recoveredValue2248;
                                                   com.spire.presentation.packages.sprsuja recoveredValue2252 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2546__uFEFF__u2014_())), (float)(recoveredValue2249));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2253 = recoveredValue2252;
                                                   ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue2253), (float)(recoveredValue2236), (float)(recoveredValue2237));
                                                   com.spire.presentation.packages.sprokba recoveredValue2254 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue2255 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue2256: {
                                             if (((java.lang.Object)(recoveredValue2254)) == ((java.lang.Object)(recoveredValue2255))) {
                                                      
                                                      break joinrecoveredValue2256;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2236), (float)(recoveredValue2237));
                                                      
                                                      break joinrecoveredValue2256;
                                                   }
                                                   }
                                                   boolean recoveredValue2259 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue2267;
                                                   joinrecoveredValue2260: {
                                             if ((recoveredValue2259 ? 1 : 0) != 0) {
                                                      double recoveredValue2261 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue2262 = recoveredValue2261;
                                                      recoveredValue2267 = (double)(recoveredValue2262);
                                                      break joinrecoveredValue2260;
                                                   } else {
                                                      double recoveredValue2264 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue2265 = recoveredValue2264;
                                                      recoveredValue2267 = (double)(recoveredValue2265);
                                                      break joinrecoveredValue2260;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue2271 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2267))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2272 = recoveredValue2271;
                                                   float recoveredValue2273 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue2274 = (int)(recoveredValue2273);
                                                   boolean recoveredValue2275 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2272), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2274));
                                                   joinrecoveredValue2276: {
                                             if ((recoveredValue2275 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue2276;
                                                   } else {
                                                      java.lang.Object[] recoveredValue2278 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue2279 = recoveredValue2278;
                                                      java.lang.Integer recoveredValue2280 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue2279))[0] = recoveredValue2280;
                                                      java.lang.Integer recoveredValue2281 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue2279))[1] = recoveredValue2281;
                                                      ((java.lang.Object[])(recoveredValue2279))[2] = recoveredValue2272;
                                                      ((java.lang.Object[])(recoveredValue2279))[3] = recoveredValue20;
                                                      int recoveredValue2282 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2279));
                                                      
                                                      break joinrecoveredValue2276;
                                                   }
                                                   }
                                                   int recoveredValue2284 = recoveredValue109 + (1);
                                                   int recoveredValue2285 = (int)(recoveredValue2284);
                                                   int recoveredValue2286 = (int)(recoveredValue2284);
                                                   recoveredValue109 = recoveredValue2285;
                                                   recoveredValue110 = recoveredValue2286;
                                                   continue looprecoveredValue111;
                                                   }
                                                   case 5: {
                                                   int recoveredValue2287 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   int recoveredValue2288 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
                                                   float recoveredValue2310;
                                                   float recoveredValue2311;
                                                   joinrecoveredValue2289: {
                                             if (recoveredValue2287 <= recoveredValue2288) {
                                                      int recoveredValue2290 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                      com.spire.presentation.packages.sprwvn recoveredValue2291 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                      int recoveredValue2292 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2291)).size();
                                                      int recoveredValue2293 = (recoveredValue2292 - 1);
                                                      int recoveredValue2294 = (recoveredValue2290 / recoveredValue2293);
                                                      double recoveredValue2295 = (double)(recoveredValue2294);
                                                      double recoveredValue2296 = (recoveredValue2295 * 1.2D);
                                                      float recoveredValue2297 = (float)(recoveredValue2296);
                                                      float recoveredValue2298 = recoveredValue2297;
                                                      recoveredValue2310 = (float)(recoveredValue2298);
                                             recoveredValue2311 = (float)(recoveredValue2297);
                                                      break joinrecoveredValue2289;
                                                   } else {
                                                      int recoveredValue2300 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                      com.spire.presentation.packages.sprwvn recoveredValue2301 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                      int recoveredValue2302 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2301)).size();
                                                      int recoveredValue2303 = (recoveredValue2302 - 1);
                                                      int recoveredValue2304 = (recoveredValue2300 / recoveredValue2303);
                                                      double recoveredValue2305 = (double)(recoveredValue2304);
                                                      double recoveredValue2306 = (recoveredValue2305 * 0.8D);
                                                      float recoveredValue2307 = (float)(recoveredValue2306);
                                                      float recoveredValue2308 = recoveredValue2307;
                                                      recoveredValue2310 = (float)(recoveredValue2308);
                                             recoveredValue2311 = (float)(recoveredValue2307);
                                                      break joinrecoveredValue2289;
                                                   }
                                                   }
                                                   float recoveredValue2312 = recoveredValue2311;
                                                   com.spire.presentation.packages.sprokba recoveredValue2313 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue2314 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue2315: {
                                             if (((java.lang.Object)(recoveredValue2313)) == ((java.lang.Object)(recoveredValue2314))) {
                                                      
                                                      break joinrecoveredValue2315;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2310), (float)(recoveredValue2312));
                                                      
                                                      break joinrecoveredValue2315;
                                                   }
                                                   }
                                                   boolean recoveredValue2318 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue2326;
                                                   joinrecoveredValue2319: {
                                             if ((recoveredValue2318 ? 1 : 0) != 0) {
                                                      double recoveredValue2320 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue2321 = recoveredValue2320;
                                                      recoveredValue2326 = (double)(recoveredValue2321);
                                                      break joinrecoveredValue2319;
                                                   } else {
                                                      double recoveredValue2323 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue2324 = recoveredValue2323;
                                                      recoveredValue2326 = (double)(recoveredValue2324);
                                                      break joinrecoveredValue2319;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue2330 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2326))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2331 = recoveredValue2330;
                                                   float recoveredValue2332 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue2333 = (int)(recoveredValue2332);
                                                   boolean recoveredValue2334 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2331), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2333));
                                                   joinrecoveredValue2335: {
                                             if ((recoveredValue2334 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue2335;
                                                   } else {
                                                      java.lang.Object[] recoveredValue2337 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue2338 = recoveredValue2337;
                                                      java.lang.Integer recoveredValue2339 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue2338))[0] = recoveredValue2339;
                                                      java.lang.Integer recoveredValue2340 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue2338))[1] = recoveredValue2340;
                                                      ((java.lang.Object[])(recoveredValue2338))[2] = recoveredValue2331;
                                                      ((java.lang.Object[])(recoveredValue2338))[3] = recoveredValue20;
                                                      int recoveredValue2341 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2338));
                                                      
                                                      break joinrecoveredValue2335;
                                                   }
                                                   }
                                                   int recoveredValue2343 = recoveredValue109 + (1);
                                                   int recoveredValue2344 = (int)(recoveredValue2343);
                                                   int recoveredValue2345 = (int)(recoveredValue2343);
                                                   recoveredValue109 = recoveredValue2344;
                                                   recoveredValue110 = recoveredValue2345;
                                                   continue looprecoveredValue111;
                                                   }
                                                   default: {
                                                   com.spire.presentation.packages.sprokba recoveredValue2346 = ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue2347 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue2348: {
                                             if (((java.lang.Object)(recoveredValue2346)) == ((java.lang.Object)(recoveredValue2347))) {
                                                      
                                                      break joinrecoveredValue2348;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue1989)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue1990), (float)(recoveredValue1991));
                                                      
                                                      break joinrecoveredValue2348;
                                                   }
                                                   }
                                                   boolean recoveredValue2351 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue2359;
                                                   joinrecoveredValue2352: {
                                             if ((recoveredValue2351 ? 1 : 0) != 0) {
                                                      double recoveredValue2353 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue2354 = recoveredValue2353;
                                                      recoveredValue2359 = (double)(recoveredValue2354);
                                                      break joinrecoveredValue2352;
                                                   } else {
                                                      double recoveredValue2356 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue2357 = recoveredValue2356;
                                                      recoveredValue2359 = (double)(recoveredValue2357);
                                                      break joinrecoveredValue2352;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue2363 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2359))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2364 = recoveredValue2363;
                                                   float recoveredValue2365 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue2366 = (int)(recoveredValue2365);
                                                   boolean recoveredValue2367 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2364), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2366));
                                                   joinrecoveredValue2368: {
                                             if ((recoveredValue2367 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue2368;
                                                   } else {
                                                      java.lang.Object[] recoveredValue2370 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue2371 = recoveredValue2370;
                                                      java.lang.Integer recoveredValue2372 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue2371))[0] = recoveredValue2372;
                                                      java.lang.Integer recoveredValue2373 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue2371))[1] = recoveredValue2373;
                                                      ((java.lang.Object[])(recoveredValue2371))[2] = recoveredValue2364;
                                                      ((java.lang.Object[])(recoveredValue2371))[3] = recoveredValue20;
                                                      int recoveredValue2374 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2371));
                                                      
                                                      break joinrecoveredValue2368;
                                                   }
                                                   }
                                                   int recoveredValue2376 = recoveredValue109 + (1);
                                                   int recoveredValue2377 = (int)(recoveredValue2376);
                                                   int recoveredValue2378 = (int)(recoveredValue2376);
                                                   recoveredValue109 = recoveredValue2377;
                                                   recoveredValue110 = recoveredValue2378;
                                                   continue looprecoveredValue111;
                                                   }
                                                }
                                             }
                                             }
                                             case 5: {
                                             int recoveredValue2379 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
                                             int recoveredValue2380 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                             float recoveredValue2402;
                                             float recoveredValue2403;
                                             joinrecoveredValue2381: {
                                       if (recoveredValue2379 <= recoveredValue2380) {
                                                int recoveredValue2382 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
                                                com.spire.presentation.packages.sprwvn recoveredValue2383 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u00AC_;
                                                int recoveredValue2384 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2383)).size();
                                                int recoveredValue2385 = (recoveredValue2384 - 1);
                                                int recoveredValue2386 = (recoveredValue2382 / recoveredValue2385);
                                                double recoveredValue2387 = (double)(recoveredValue2386);
                                                double recoveredValue2388 = (recoveredValue2387 * 1.2D);
                                                float recoveredValue2389 = (float)(recoveredValue2388);
                                                float recoveredValue2390 = recoveredValue2389;
                                                recoveredValue2402 = (float)(recoveredValue2390);
                                       recoveredValue2403 = (float)(recoveredValue2389);
                                                break joinrecoveredValue2381;
                                             } else {
                                                int recoveredValue2392 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
                                                com.spire.presentation.packages.sprwvn recoveredValue2393 = ((com.spire.presentation.packages.sprdmba)(recoveredValue20)).spr_u00AC_;
                                                int recoveredValue2394 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2393)).size();
                                                int recoveredValue2395 = (recoveredValue2394 - 1);
                                                int recoveredValue2396 = (recoveredValue2392 / recoveredValue2395);
                                                double recoveredValue2397 = (double)(recoveredValue2396);
                                                double recoveredValue2398 = (recoveredValue2397 * 0.8D);
                                                float recoveredValue2399 = (float)(recoveredValue2398);
                                                float recoveredValue2400 = recoveredValue2399;
                                                recoveredValue2402 = (float)(recoveredValue2400);
                                       recoveredValue2403 = (float)(recoveredValue2399);
                                                break joinrecoveredValue2381;
                                             }
                                             }
                                             float recoveredValue2404 = recoveredValue2403;
                                             com.spire.presentation.packages.sprokba recoveredValue2405 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u2583_();
                                             com.spire.presentation.packages.sprokba recoveredValue2406 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                             joinrecoveredValue2407: {
                                       if (((java.lang.Object)(recoveredValue2405)) == ((java.lang.Object)(recoveredValue2406))) {
                                                
                                                break joinrecoveredValue2407;
                                             } else {
                                                boolean recoveredValue2409 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                if ((recoveredValue2409 ? 1 : 0) != 0) {
                                                   float recoveredValue2410 = ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u3181_();
                                                   float recoveredValue2411 = (float)(recoveredValue172);
                                                   float recoveredValue2412 = (recoveredValue2410 + recoveredValue2411);
                                                   ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2514__u253F_((float)(recoveredValue2412));
                                                   
                                                   break joinrecoveredValue2407;
                                                } else {
                                                   float recoveredValue2414 = ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u3181_();
                                                   float recoveredValue2415 = (float)(recoveredValue172);
                                                   float recoveredValue2416 = (recoveredValue2414 - recoveredValue2415);
                                                   ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2514__u253F_((float)(recoveredValue2416));
                                                   
                                                   break joinrecoveredValue2407;
                                                }
                                             }
                                             }
                                             com.spire.presentation.packages.sprokba recoveredValue2418 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u2583_();
                                             com.spire.presentation.packages.sprokba recoveredValue2419 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                             joinrecoveredValue2420: {
                                       if (((java.lang.Object)(recoveredValue2418)) == ((java.lang.Object)(recoveredValue2419))) {
                                                
                                                break joinrecoveredValue2420;
                                             } else {
                                                ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2402), (float)(recoveredValue2404));
                                                
                                                break joinrecoveredValue2420;
                                             }
                                             }
                                             com.spire.presentation.packages.sprrtba recoveredValue2423 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2514__u2109_();
                                             com.spire.presentation.packages.sprrtba recoveredValue2424 = recoveredValue2423;
                                             float recoveredValue2425 = 0.0F;
                                             float recoveredValue2426 = 0.0F;
                                             if (recoveredValue2424 == null) {
                                                com.spire.presentation.packages.sprokba recoveredValue2427 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u2583_();
                                                com.spire.presentation.packages.sprokba recoveredValue2428 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                joinrecoveredValue2429: {
                                          if (((java.lang.Object)(recoveredValue2427)) == ((java.lang.Object)(recoveredValue2428))) {
                                                   
                                                   break joinrecoveredValue2429;
                                                } else {
                                                   ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2425), (float)(recoveredValue2426));
                                                   
                                                   break joinrecoveredValue2429;
                                                }
                                                }
                                                boolean recoveredValue2432 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                double recoveredValue2440;
                                                joinrecoveredValue2433: {
                                          if ((recoveredValue2432 ? 1 : 0) != 0) {
                                                   double recoveredValue2434 = (recoveredValue164 + recoveredValue172);
                                                   double recoveredValue2435 = recoveredValue2434;
                                                   recoveredValue2440 = (double)(recoveredValue2435);
                                                   break joinrecoveredValue2433;
                                                } else {
                                                   double recoveredValue2437 = (recoveredValue164 - recoveredValue172);
                                                   double recoveredValue2438 = recoveredValue2437;
                                                   recoveredValue2440 = (double)(recoveredValue2438);
                                                   break joinrecoveredValue2433;
                                                }
                                                }
                                                com.spire.presentation.packages.sprsuja recoveredValue2444 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2440))));
                                                com.spire.presentation.packages.sprsuja recoveredValue2445 = recoveredValue2444;
                                                float recoveredValue2446 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                int recoveredValue2447 = (int)(recoveredValue2446);
                                                boolean recoveredValue2448 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2445), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2447));
                                                joinrecoveredValue2449: {
                                          if ((recoveredValue2448 ? 1 : 0) == 0) {
                                                   
                                                   break joinrecoveredValue2449;
                                                } else {
                                                   java.lang.Object[] recoveredValue2451 = new java.lang.Object[4];
                                                   java.lang.Object[] recoveredValue2452 = recoveredValue2451;
                                                   java.lang.Integer recoveredValue2453 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                   ((java.lang.Object[])(recoveredValue2452))[0] = recoveredValue2453;
                                                   java.lang.Integer recoveredValue2454 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                   ((java.lang.Object[])(recoveredValue2452))[1] = recoveredValue2454;
                                                   ((java.lang.Object[])(recoveredValue2452))[2] = recoveredValue2445;
                                                   ((java.lang.Object[])(recoveredValue2452))[3] = recoveredValue20;
                                                   int recoveredValue2455 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2452));
                                                   
                                                   break joinrecoveredValue2449;
                                                }
                                                }
                                                int recoveredValue2457 = recoveredValue109 + (1);
                                                int recoveredValue2458 = (int)(recoveredValue2457);
                                                int recoveredValue2459 = (int)(recoveredValue2457);
                                                recoveredValue109 = recoveredValue2458;
                                                recoveredValue110 = recoveredValue2459;
                                                continue looprecoveredValue111;
                                             } else {
                                                int[] recoveredValue2460 = com.spire.presentation.packages.sprjpba.spr_u2031_;
                                                com.spire.presentation.packages.sprokba recoveredValue2461 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u2583_();
                                                int recoveredValue2462 = ((com.spire.presentation.packages.sprokba)(recoveredValue2461)).ordinal();
                                                int recoveredValue2463 = recoveredValue2460[recoveredValue2462];
                                                switch ((int)(recoveredValue2463)) {
                                                   case 1: {
                                                   float recoveredValue2464 = (float)(recoveredValue2425);
                                                   float recoveredValue2465 = (float)(recoveredValue2426);
                                                   com.spire.presentation.packages.sprpeja recoveredValue2466 = (com.spire.presentation.packages.sprpeja)(arg2);
                                                   looprecoveredValue2467: while (true) {
                                                      if (0 != 0) {
                                                         float recoveredValue2468 = (float)(recoveredValue2464);
                                                         float recoveredValue2469 = (float)(recoveredValue2465);
                                                         com.spire.presentation.packages.sprpeja recoveredValue2470 = (com.spire.presentation.packages.sprpeja)(recoveredValue2466);
                                                         recoveredValue2464 = recoveredValue2468;
                                                         recoveredValue2465 = recoveredValue2469;
                                                         recoveredValue2466 = recoveredValue2470;
                                                         continue looprecoveredValue2467;
                                                      } else {
                                                         int recoveredValue2471 = ((com.spire.presentation.packages.sprpeja)(recoveredValue2466)).spr_u2525__uFEFF__u2014_();
                                                         com.spire.presentation.packages.sprwvn recoveredValue2472 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                         int recoveredValue2473 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2472)).size();
                                                         int recoveredValue2474 = (recoveredValue2473 - 1);
                                                         int recoveredValue2475 = (recoveredValue2471 / recoveredValue2474);
                                                         double recoveredValue2476 = (double)(recoveredValue2475);
                                                         double recoveredValue2477 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_uFE3C__u2026_();
                                                         double recoveredValue2478 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                         double recoveredValue2479 = (recoveredValue2477 / recoveredValue2478);
                                                         double recoveredValue2480 = (recoveredValue2476 * recoveredValue2479);
                                                         java.lang.String recoveredValue2481 = java.lang.String.valueOf((double)(recoveredValue2480));
                                                         float recoveredValue2482 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue2481));
                                                         float recoveredValue2483 = recoveredValue2482;
                                                         float recoveredValue2484 = recoveredValue2482;
                                                         com.spire.presentation.packages.sprokba recoveredValue2485 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u2583_();
                                                         com.spire.presentation.packages.sprokba recoveredValue2486 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                         joinrecoveredValue2487: {
                                                   if (((java.lang.Object)(recoveredValue2485)) == ((java.lang.Object)(recoveredValue2486))) {
                                                            
                                                            break joinrecoveredValue2487;
                                                         } else {
                                                            ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2483), (float)(recoveredValue2484));
                                                            
                                                            break joinrecoveredValue2487;
                                                         }
                                                         }
                                                         boolean recoveredValue2490 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                         double recoveredValue2498;
                                                         joinrecoveredValue2491: {
                                                   if ((recoveredValue2490 ? 1 : 0) != 0) {
                                                            double recoveredValue2492 = (recoveredValue164 + recoveredValue172);
                                                            double recoveredValue2493 = recoveredValue2492;
                                                            recoveredValue2498 = (double)(recoveredValue2493);
                                                            break joinrecoveredValue2491;
                                                         } else {
                                                            double recoveredValue2495 = (recoveredValue164 - recoveredValue172);
                                                            double recoveredValue2496 = recoveredValue2495;
                                                            recoveredValue2498 = (double)(recoveredValue2496);
                                                            break joinrecoveredValue2491;
                                                         }
                                                         }
                                                         com.spire.presentation.packages.sprsuja recoveredValue2502 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2498))));
                                                         com.spire.presentation.packages.sprsuja recoveredValue2503 = recoveredValue2502;
                                                         float recoveredValue2504 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                         int recoveredValue2505 = (int)(recoveredValue2504);
                                                         boolean recoveredValue2506 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2503), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2505));
                                                         joinrecoveredValue2507: {
                                                   if ((recoveredValue2506 ? 1 : 0) == 0) {
                                                            
                                                            break joinrecoveredValue2507;
                                                         } else {
                                                            java.lang.Object[] recoveredValue2509 = new java.lang.Object[4];
                                                            java.lang.Object[] recoveredValue2510 = recoveredValue2509;
                                                            java.lang.Integer recoveredValue2511 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                            ((java.lang.Object[])(recoveredValue2510))[0] = recoveredValue2511;
                                                            java.lang.Integer recoveredValue2512 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                            ((java.lang.Object[])(recoveredValue2510))[1] = recoveredValue2512;
                                                            ((java.lang.Object[])(recoveredValue2510))[2] = recoveredValue2503;
                                                            ((java.lang.Object[])(recoveredValue2510))[3] = recoveredValue20;
                                                            int recoveredValue2513 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2510));
                                                            
                                                            break joinrecoveredValue2507;
                                                         }
                                                         }
                                                         int recoveredValue2515 = recoveredValue109 + (1);
                                                         int recoveredValue2516 = (int)(recoveredValue2515);
                                                         int recoveredValue2517 = (int)(recoveredValue2515);
                                                         recoveredValue109 = recoveredValue2516;
                                                         recoveredValue110 = recoveredValue2517;
                                                         continue looprecoveredValue111;
                                                      }
                                                   }
                                                   }
                                                   case 2: {
                                                   int recoveredValue2518 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue2519 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue2520 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2519)).size();
                                                   int recoveredValue2521 = (recoveredValue2520 - 1);
                                                   int recoveredValue2522 = (recoveredValue2518 / recoveredValue2521);
                                                   double recoveredValue2523 = (double)(recoveredValue2522);
                                                   double recoveredValue2524 = ((com.spire.presentation.packages.sprloba)(recoveredValue113)).spr_u215F__u2026_();
                                                   double recoveredValue2525 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                   double recoveredValue2526 = (recoveredValue2524 / recoveredValue2525);
                                                   double recoveredValue2527 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_uFE3C__u2026_();
                                                   double recoveredValue2528 = (recoveredValue2527 / 100.0D);
                                                   double recoveredValue2529 = (recoveredValue2526 * recoveredValue2528);
                                                   double recoveredValue2530 = (recoveredValue2523 * recoveredValue2529);
                                                   java.lang.String recoveredValue2531 = java.lang.String.valueOf((double)(recoveredValue2530));
                                                   float recoveredValue2532 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue2531));
                                                   float recoveredValue2533 = recoveredValue2532;
                                                   float recoveredValue2534 = recoveredValue2532;
                                                   com.spire.presentation.packages.sprokba recoveredValue2535 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue2536 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue2537: {
                                             if (((java.lang.Object)(recoveredValue2535)) == ((java.lang.Object)(recoveredValue2536))) {
                                                      
                                                      break joinrecoveredValue2537;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2533), (float)(recoveredValue2534));
                                                      
                                                      break joinrecoveredValue2537;
                                                   }
                                                   }
                                                   boolean recoveredValue2540 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue2548;
                                                   joinrecoveredValue2541: {
                                             if ((recoveredValue2540 ? 1 : 0) != 0) {
                                                      double recoveredValue2542 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue2543 = recoveredValue2542;
                                                      recoveredValue2548 = (double)(recoveredValue2543);
                                                      break joinrecoveredValue2541;
                                                   } else {
                                                      double recoveredValue2545 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue2546 = recoveredValue2545;
                                                      recoveredValue2548 = (double)(recoveredValue2546);
                                                      break joinrecoveredValue2541;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue2552 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2548))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2553 = recoveredValue2552;
                                                   float recoveredValue2554 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue2555 = (int)(recoveredValue2554);
                                                   boolean recoveredValue2556 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2553), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2555));
                                                   joinrecoveredValue2557: {
                                             if ((recoveredValue2556 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue2557;
                                                   } else {
                                                      java.lang.Object[] recoveredValue2559 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue2560 = recoveredValue2559;
                                                      java.lang.Integer recoveredValue2561 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue2560))[0] = recoveredValue2561;
                                                      java.lang.Integer recoveredValue2562 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue2560))[1] = recoveredValue2562;
                                                      ((java.lang.Object[])(recoveredValue2560))[2] = recoveredValue2553;
                                                      ((java.lang.Object[])(recoveredValue2560))[3] = recoveredValue20;
                                                      int recoveredValue2563 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2560));
                                                      
                                                      break joinrecoveredValue2557;
                                                   }
                                                   }
                                                   int recoveredValue2565 = recoveredValue109 + (1);
                                                   int recoveredValue2566 = (int)(recoveredValue2565);
                                                   int recoveredValue2567 = (int)(recoveredValue2565);
                                                   recoveredValue109 = recoveredValue2566;
                                                   recoveredValue110 = recoveredValue2567;
                                                   continue looprecoveredValue111;
                                                   }
                                                   case 3: {
                                                   double recoveredValue2568 = 0.0D;
                                                   double recoveredValue2569 = (double)(recoveredValue2568);
                                                   double recoveredValue2585;
                                                   tryExitrecoveredValue2570: {
                                             try {
                                                      com.spire.presentation.packages.sprvz recoveredValue2571 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u2156__u2026_();
                                                      int recoveredValue2572 = ((com.spire.presentation.packages.sprvz)(recoveredValue2571)).size();
                                                      double recoveredValue2579;
                                                      joinrecoveredValue2573: {
                                                if (recoveredValue2572 <= recoveredValue109) {
                                                         recoveredValue2579 = (double)(0.0D);
                                                         break joinrecoveredValue2573;
                                                      } else {
                                                         com.spire.presentation.packages.sprvz recoveredValue2575 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u2156__u2026_();
                                                         java.lang.Object recoveredValue2576 = ((com.spire.presentation.packages.sprvz)(recoveredValue2575)).spr_u232C__u00A9_((int)(recoveredValue109));
                                                         double recoveredValue2577 = com.spire.presentation.packages.sprpkja.spr_u250A__u2019_((java.lang.Object)(recoveredValue2576));
                                                         recoveredValue2579 = (double)(recoveredValue2577);
                                                         break joinrecoveredValue2573;
                                                      }
                                                      }
                                                      double recoveredValue2580 = recoveredValue2579;
                                                      recoveredValue2569 = (double)(recoveredValue2580);
                                                      recoveredValue2585 = (double)(recoveredValue2580);
                                                      break tryExitrecoveredValue2570;
                                                   } catch (java.lang.Exception recoveredValue2582) {
                                                      double recoveredValue2583 = recoveredValue2569;
                                                      com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue2582));
                                                      recoveredValue2585 = (double)(recoveredValue2583);
                                                      break tryExitrecoveredValue2570;
                                                   }
                                                   }
                                                   int recoveredValue2586 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue2587 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue2588 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2587)).size();
                                                   int recoveredValue2589 = (recoveredValue2588 - 1);
                                                   int recoveredValue2590 = (recoveredValue2586 / recoveredValue2589);
                                                   double recoveredValue2591 = (double)(recoveredValue2590);
                                                   double recoveredValue2592 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                   double recoveredValue2593 = (recoveredValue2585 / recoveredValue2592);
                                                   double recoveredValue2594 = (recoveredValue2591 * recoveredValue2593);
                                                   java.lang.String recoveredValue2595 = java.lang.String.valueOf((double)(recoveredValue2594));
                                                   float recoveredValue2596 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue2595));
                                                   float recoveredValue2597 = recoveredValue2596;
                                                   double recoveredValue2598 = (double)(recoveredValue2585);
                                                   double recoveredValue2614;
                                                   tryExitrecoveredValue2599: {
                                             try {
                                                      com.spire.presentation.packages.sprvz recoveredValue2600 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u233E__u2018_();
                                                      int recoveredValue2601 = ((com.spire.presentation.packages.sprvz)(recoveredValue2600)).size();
                                                      double recoveredValue2608;
                                                      joinrecoveredValue2602: {
                                                if (recoveredValue2601 <= recoveredValue109) {
                                                         recoveredValue2608 = (double)(0.0D);
                                                         break joinrecoveredValue2602;
                                                      } else {
                                                         com.spire.presentation.packages.sprvz recoveredValue2604 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u233E__u2018_();
                                                         java.lang.Object recoveredValue2605 = ((com.spire.presentation.packages.sprvz)(recoveredValue2604)).spr_u232C__u00A9_((int)(recoveredValue109));
                                                         double recoveredValue2606 = com.spire.presentation.packages.sprpkja.spr_u250A__u2019_((java.lang.Object)(recoveredValue2605));
                                                         recoveredValue2608 = (double)(recoveredValue2606);
                                                         break joinrecoveredValue2602;
                                                      }
                                                      }
                                                      double recoveredValue2609 = recoveredValue2608;
                                                      recoveredValue2598 = (double)(recoveredValue2609);
                                                      recoveredValue2614 = (double)(recoveredValue2609);
                                                      break tryExitrecoveredValue2599;
                                                   } catch (java.lang.Exception recoveredValue2611) {
                                                      double recoveredValue2612 = recoveredValue2598;
                                                      com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue2611));
                                                      recoveredValue2614 = (double)(recoveredValue2612);
                                                      break tryExitrecoveredValue2599;
                                                   }
                                                   }
                                                   int recoveredValue2615 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue2616 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue2617 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2616)).size();
                                                   int recoveredValue2618 = (recoveredValue2617 - 1);
                                                   int recoveredValue2619 = (recoveredValue2615 / recoveredValue2618);
                                                   double recoveredValue2620 = (double)(recoveredValue2619);
                                                   double recoveredValue2621 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                   double recoveredValue2622 = (recoveredValue2614 / recoveredValue2621);
                                                   double recoveredValue2623 = (recoveredValue2620 * recoveredValue2622);
                                                   java.lang.String recoveredValue2624 = java.lang.String.valueOf((double)(recoveredValue2623));
                                                   float recoveredValue2625 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue2624));
                                                   float recoveredValue2626 = recoveredValue2625;
                                                   com.spire.presentation.packages.sprokba recoveredValue2627 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue2628 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue2629: {
                                             if (((java.lang.Object)(recoveredValue2627)) == ((java.lang.Object)(recoveredValue2628))) {
                                                      
                                                      break joinrecoveredValue2629;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2597), (float)(recoveredValue2626));
                                                      
                                                      break joinrecoveredValue2629;
                                                   }
                                                   }
                                                   boolean recoveredValue2632 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue2640;
                                                   joinrecoveredValue2633: {
                                             if ((recoveredValue2632 ? 1 : 0) != 0) {
                                                      double recoveredValue2634 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue2635 = recoveredValue2634;
                                                      recoveredValue2640 = (double)(recoveredValue2635);
                                                      break joinrecoveredValue2633;
                                                   } else {
                                                      double recoveredValue2637 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue2638 = recoveredValue2637;
                                                      recoveredValue2640 = (double)(recoveredValue2638);
                                                      break joinrecoveredValue2633;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue2644 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2640))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2645 = recoveredValue2644;
                                                   float recoveredValue2646 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue2647 = (int)(recoveredValue2646);
                                                   boolean recoveredValue2648 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2645), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2647));
                                                   joinrecoveredValue2649: {
                                             if ((recoveredValue2648 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue2649;
                                                   } else {
                                                      java.lang.Object[] recoveredValue2651 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue2652 = recoveredValue2651;
                                                      java.lang.Integer recoveredValue2653 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue2652))[0] = recoveredValue2653;
                                                      java.lang.Integer recoveredValue2654 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue2652))[1] = recoveredValue2654;
                                                      ((java.lang.Object[])(recoveredValue2652))[2] = recoveredValue2645;
                                                      ((java.lang.Object[])(recoveredValue2652))[3] = recoveredValue20;
                                                      int recoveredValue2655 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2652));
                                                      
                                                      break joinrecoveredValue2649;
                                                   }
                                                   }
                                                   int recoveredValue2657 = recoveredValue109 + (1);
                                                   int recoveredValue2658 = (int)(recoveredValue2657);
                                                   int recoveredValue2659 = (int)(recoveredValue2657);
                                                   recoveredValue109 = recoveredValue2658;
                                                   recoveredValue110 = recoveredValue2659;
                                                   continue looprecoveredValue111;
                                                   }
                                                   case 4: {
                                                   int recoveredValue2660 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue2661 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue2662 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2661)).size();
                                                   int recoveredValue2663 = (recoveredValue2662 - 1);
                                                   int recoveredValue2664 = (recoveredValue2660 / recoveredValue2663);
                                                   double recoveredValue2665 = (double)(recoveredValue2664);
                                                   double recoveredValue2666 = (recoveredValue2665 * recoveredValue107);
                                                   double recoveredValue2667 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_uFE3C__u2026_();
                                                   double recoveredValue2668 = (recoveredValue2666 * recoveredValue2667);
                                                   java.lang.String recoveredValue2669 = java.lang.String.valueOf((double)(recoveredValue2668));
                                                   float recoveredValue2670 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue2669));
                                                   float recoveredValue2671 = recoveredValue2670;
                                                   float recoveredValue2672 = recoveredValue2670;
                                                   double recoveredValue2673 = (recoveredValue107 - recoveredValue49);
                                                   double recoveredValue2674 = (recoveredValue42 - recoveredValue33);
                                                   double recoveredValue2675 = (recoveredValue2673 / recoveredValue2674);
                                                   int recoveredValue2676 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   double recoveredValue2677 = (double)(recoveredValue2676);
                                                   double recoveredValue2678 = (recoveredValue2675 * recoveredValue2677);
                                                   float recoveredValue2679 = (float)(recoveredValue2678);
                                                   int recoveredValue2680 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u3181_();
                                                   int recoveredValue2681 = (recoveredValue2680 / arg5);
                                                   float recoveredValue2682 = (float)(recoveredValue2681);
                                                   float recoveredValue2683 = (recoveredValue2679 - recoveredValue2682);
                                                   float recoveredValue2684 = recoveredValue2683;
                                                   com.spire.presentation.packages.sprsuja recoveredValue2687 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2546__uFEFF__u2014_())), (float)(recoveredValue2684));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2688 = recoveredValue2687;
                                                   ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue2688), (float)(recoveredValue2671), (float)(recoveredValue2672));
                                                   com.spire.presentation.packages.sprokba recoveredValue2689 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue2690 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue2691: {
                                             if (((java.lang.Object)(recoveredValue2689)) == ((java.lang.Object)(recoveredValue2690))) {
                                                      
                                                      break joinrecoveredValue2691;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2671), (float)(recoveredValue2672));
                                                      
                                                      break joinrecoveredValue2691;
                                                   }
                                                   }
                                                   boolean recoveredValue2694 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue2702;
                                                   joinrecoveredValue2695: {
                                             if ((recoveredValue2694 ? 1 : 0) != 0) {
                                                      double recoveredValue2696 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue2697 = recoveredValue2696;
                                                      recoveredValue2702 = (double)(recoveredValue2697);
                                                      break joinrecoveredValue2695;
                                                   } else {
                                                      double recoveredValue2699 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue2700 = recoveredValue2699;
                                                      recoveredValue2702 = (double)(recoveredValue2700);
                                                      break joinrecoveredValue2695;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue2706 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2702))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2707 = recoveredValue2706;
                                                   float recoveredValue2708 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue2709 = (int)(recoveredValue2708);
                                                   boolean recoveredValue2710 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2707), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2709));
                                                   joinrecoveredValue2711: {
                                             if ((recoveredValue2710 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue2711;
                                                   } else {
                                                      java.lang.Object[] recoveredValue2713 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue2714 = recoveredValue2713;
                                                      java.lang.Integer recoveredValue2715 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue2714))[0] = recoveredValue2715;
                                                      java.lang.Integer recoveredValue2716 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue2714))[1] = recoveredValue2716;
                                                      ((java.lang.Object[])(recoveredValue2714))[2] = recoveredValue2707;
                                                      ((java.lang.Object[])(recoveredValue2714))[3] = recoveredValue20;
                                                      int recoveredValue2717 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2714));
                                                      
                                                      break joinrecoveredValue2711;
                                                   }
                                                   }
                                                   int recoveredValue2719 = recoveredValue109 + (1);
                                                   int recoveredValue2720 = (int)(recoveredValue2719);
                                                   int recoveredValue2721 = (int)(recoveredValue2719);
                                                   recoveredValue109 = recoveredValue2720;
                                                   recoveredValue110 = recoveredValue2721;
                                                   continue looprecoveredValue111;
                                                   }
                                                   case 5: {
                                                   int recoveredValue2722 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   int recoveredValue2723 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
                                                   float recoveredValue2745;
                                                   float recoveredValue2746;
                                                   joinrecoveredValue2724: {
                                             if (recoveredValue2722 <= recoveredValue2723) {
                                                      int recoveredValue2725 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                      com.spire.presentation.packages.sprwvn recoveredValue2726 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                      int recoveredValue2727 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2726)).size();
                                                      int recoveredValue2728 = (recoveredValue2727 - 1);
                                                      int recoveredValue2729 = (recoveredValue2725 / recoveredValue2728);
                                                      double recoveredValue2730 = (double)(recoveredValue2729);
                                                      double recoveredValue2731 = (recoveredValue2730 * 1.2D);
                                                      float recoveredValue2732 = (float)(recoveredValue2731);
                                                      float recoveredValue2733 = recoveredValue2732;
                                                      recoveredValue2745 = (float)(recoveredValue2733);
                                             recoveredValue2746 = (float)(recoveredValue2732);
                                                      break joinrecoveredValue2724;
                                                   } else {
                                                      int recoveredValue2735 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                      com.spire.presentation.packages.sprwvn recoveredValue2736 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                      int recoveredValue2737 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2736)).size();
                                                      int recoveredValue2738 = (recoveredValue2737 - 1);
                                                      int recoveredValue2739 = (recoveredValue2735 / recoveredValue2738);
                                                      double recoveredValue2740 = (double)(recoveredValue2739);
                                                      double recoveredValue2741 = (recoveredValue2740 * 0.8D);
                                                      float recoveredValue2742 = (float)(recoveredValue2741);
                                                      float recoveredValue2743 = recoveredValue2742;
                                                      recoveredValue2745 = (float)(recoveredValue2743);
                                             recoveredValue2746 = (float)(recoveredValue2742);
                                                      break joinrecoveredValue2724;
                                                   }
                                                   }
                                                   float recoveredValue2747 = recoveredValue2746;
                                                   com.spire.presentation.packages.sprokba recoveredValue2748 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue2749 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue2750: {
                                             if (((java.lang.Object)(recoveredValue2748)) == ((java.lang.Object)(recoveredValue2749))) {
                                                      
                                                      break joinrecoveredValue2750;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2745), (float)(recoveredValue2747));
                                                      
                                                      break joinrecoveredValue2750;
                                                   }
                                                   }
                                                   boolean recoveredValue2753 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue2761;
                                                   joinrecoveredValue2754: {
                                             if ((recoveredValue2753 ? 1 : 0) != 0) {
                                                      double recoveredValue2755 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue2756 = recoveredValue2755;
                                                      recoveredValue2761 = (double)(recoveredValue2756);
                                                      break joinrecoveredValue2754;
                                                   } else {
                                                      double recoveredValue2758 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue2759 = recoveredValue2758;
                                                      recoveredValue2761 = (double)(recoveredValue2759);
                                                      break joinrecoveredValue2754;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue2765 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2761))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2766 = recoveredValue2765;
                                                   float recoveredValue2767 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue2768 = (int)(recoveredValue2767);
                                                   boolean recoveredValue2769 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2766), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2768));
                                                   joinrecoveredValue2770: {
                                             if ((recoveredValue2769 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue2770;
                                                   } else {
                                                      java.lang.Object[] recoveredValue2772 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue2773 = recoveredValue2772;
                                                      java.lang.Integer recoveredValue2774 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue2773))[0] = recoveredValue2774;
                                                      java.lang.Integer recoveredValue2775 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue2773))[1] = recoveredValue2775;
                                                      ((java.lang.Object[])(recoveredValue2773))[2] = recoveredValue2766;
                                                      ((java.lang.Object[])(recoveredValue2773))[3] = recoveredValue20;
                                                      int recoveredValue2776 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2773));
                                                      
                                                      break joinrecoveredValue2770;
                                                   }
                                                   }
                                                   int recoveredValue2778 = recoveredValue109 + (1);
                                                   int recoveredValue2779 = (int)(recoveredValue2778);
                                                   int recoveredValue2780 = (int)(recoveredValue2778);
                                                   recoveredValue109 = recoveredValue2779;
                                                   recoveredValue110 = recoveredValue2780;
                                                   continue looprecoveredValue111;
                                                   }
                                                   default: {
                                                   com.spire.presentation.packages.sprokba recoveredValue2781 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue2782 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue2783: {
                                             if (((java.lang.Object)(recoveredValue2781)) == ((java.lang.Object)(recoveredValue2782))) {
                                                      
                                                      break joinrecoveredValue2783;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue2424)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2425), (float)(recoveredValue2426));
                                                      
                                                      break joinrecoveredValue2783;
                                                   }
                                                   }
                                                   boolean recoveredValue2786 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue2794;
                                                   joinrecoveredValue2787: {
                                             if ((recoveredValue2786 ? 1 : 0) != 0) {
                                                      double recoveredValue2788 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue2789 = recoveredValue2788;
                                                      recoveredValue2794 = (double)(recoveredValue2789);
                                                      break joinrecoveredValue2787;
                                                   } else {
                                                      double recoveredValue2791 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue2792 = recoveredValue2791;
                                                      recoveredValue2794 = (double)(recoveredValue2792);
                                                      break joinrecoveredValue2787;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue2798 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2794))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2799 = recoveredValue2798;
                                                   float recoveredValue2800 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue2801 = (int)(recoveredValue2800);
                                                   boolean recoveredValue2802 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2799), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2801));
                                                   joinrecoveredValue2803: {
                                             if ((recoveredValue2802 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue2803;
                                                   } else {
                                                      java.lang.Object[] recoveredValue2805 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue2806 = recoveredValue2805;
                                                      java.lang.Integer recoveredValue2807 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue2806))[0] = recoveredValue2807;
                                                      java.lang.Integer recoveredValue2808 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue2806))[1] = recoveredValue2808;
                                                      ((java.lang.Object[])(recoveredValue2806))[2] = recoveredValue2799;
                                                      ((java.lang.Object[])(recoveredValue2806))[3] = recoveredValue20;
                                                      int recoveredValue2809 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2806));
                                                      
                                                      break joinrecoveredValue2803;
                                                   }
                                                   }
                                                   int recoveredValue2811 = recoveredValue109 + (1);
                                                   int recoveredValue2812 = (int)(recoveredValue2811);
                                                   int recoveredValue2813 = (int)(recoveredValue2811);
                                                   recoveredValue109 = recoveredValue2812;
                                                   recoveredValue110 = recoveredValue2813;
                                                   continue looprecoveredValue111;
                                                   }
                                                }
                                             }
                                             }
                                             default: {
                                             com.spire.presentation.packages.sprokba recoveredValue2814 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u2583_();
                                             com.spire.presentation.packages.sprokba recoveredValue2815 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                             joinrecoveredValue2816: {
                                       if (((java.lang.Object)(recoveredValue2814)) == ((java.lang.Object)(recoveredValue2815))) {
                                                
                                                break joinrecoveredValue2816;
                                             } else {
                                                boolean recoveredValue2818 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                if ((recoveredValue2818 ? 1 : 0) != 0) {
                                                   float recoveredValue2819 = ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u3181_();
                                                   float recoveredValue2820 = (float)(recoveredValue172);
                                                   float recoveredValue2821 = (recoveredValue2819 + recoveredValue2820);
                                                   ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2514__u253F_((float)(recoveredValue2821));
                                                   
                                                   break joinrecoveredValue2816;
                                                } else {
                                                   float recoveredValue2823 = ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u3181_();
                                                   float recoveredValue2824 = (float)(recoveredValue172);
                                                   float recoveredValue2825 = (recoveredValue2823 - recoveredValue2824);
                                                   ((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2514__u253F_((float)(recoveredValue2825));
                                                   
                                                   break joinrecoveredValue2816;
                                                }
                                             }
                                             }
                                             com.spire.presentation.packages.sprokba recoveredValue2827 = ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u2583_();
                                             com.spire.presentation.packages.sprokba recoveredValue2828 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                             joinrecoveredValue2829: {
                                       if (((java.lang.Object)(recoveredValue2827)) == ((java.lang.Object)(recoveredValue2828))) {
                                                
                                                break joinrecoveredValue2829;
                                             } else {
                                                ((com.spire.presentation.packages.sprrtba)(recoveredValue174)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue179), (float)(recoveredValue180));
                                                
                                                break joinrecoveredValue2829;
                                             }
                                             }
                                             com.spire.presentation.packages.sprrtba recoveredValue2832 = ((com.spire.presentation.packages.sprqrba)(arg1)).spr_u2514__u2109_();
                                             com.spire.presentation.packages.sprrtba recoveredValue2833 = recoveredValue2832;
                                             float recoveredValue2834 = 0.0F;
                                             float recoveredValue2835 = 0.0F;
                                             if (recoveredValue2833 == null) {
                                                com.spire.presentation.packages.sprokba recoveredValue2836 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u2583_();
                                                com.spire.presentation.packages.sprokba recoveredValue2837 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                joinrecoveredValue2838: {
                                          if (((java.lang.Object)(recoveredValue2836)) == ((java.lang.Object)(recoveredValue2837))) {
                                                   
                                                   break joinrecoveredValue2838;
                                                } else {
                                                   ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2834), (float)(recoveredValue2835));
                                                   
                                                   break joinrecoveredValue2838;
                                                }
                                                }
                                                boolean recoveredValue2841 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                double recoveredValue2849;
                                                joinrecoveredValue2842: {
                                          if ((recoveredValue2841 ? 1 : 0) != 0) {
                                                   double recoveredValue2843 = (recoveredValue164 + recoveredValue172);
                                                   double recoveredValue2844 = recoveredValue2843;
                                                   recoveredValue2849 = (double)(recoveredValue2844);
                                                   break joinrecoveredValue2842;
                                                } else {
                                                   double recoveredValue2846 = (recoveredValue164 - recoveredValue172);
                                                   double recoveredValue2847 = recoveredValue2846;
                                                   recoveredValue2849 = (double)(recoveredValue2847);
                                                   break joinrecoveredValue2842;
                                                }
                                                }
                                                com.spire.presentation.packages.sprsuja recoveredValue2853 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2849))));
                                                com.spire.presentation.packages.sprsuja recoveredValue2854 = recoveredValue2853;
                                                float recoveredValue2855 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                int recoveredValue2856 = (int)(recoveredValue2855);
                                                boolean recoveredValue2857 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2854), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2856));
                                                joinrecoveredValue2858: {
                                          if ((recoveredValue2857 ? 1 : 0) == 0) {
                                                   
                                                   break joinrecoveredValue2858;
                                                } else {
                                                   java.lang.Object[] recoveredValue2860 = new java.lang.Object[4];
                                                   java.lang.Object[] recoveredValue2861 = recoveredValue2860;
                                                   java.lang.Integer recoveredValue2862 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                   ((java.lang.Object[])(recoveredValue2861))[0] = recoveredValue2862;
                                                   java.lang.Integer recoveredValue2863 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                   ((java.lang.Object[])(recoveredValue2861))[1] = recoveredValue2863;
                                                   ((java.lang.Object[])(recoveredValue2861))[2] = recoveredValue2854;
                                                   ((java.lang.Object[])(recoveredValue2861))[3] = recoveredValue20;
                                                   int recoveredValue2864 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2861));
                                                   
                                                   break joinrecoveredValue2858;
                                                }
                                                }
                                                int recoveredValue2866 = recoveredValue109 + (1);
                                                int recoveredValue2867 = (int)(recoveredValue2866);
                                                int recoveredValue2868 = (int)(recoveredValue2866);
                                                recoveredValue109 = recoveredValue2867;
                                                recoveredValue110 = recoveredValue2868;
                                                continue looprecoveredValue111;
                                             } else {
                                                int[] recoveredValue2869 = com.spire.presentation.packages.sprjpba.spr_u2031_;
                                                com.spire.presentation.packages.sprokba recoveredValue2870 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u2583_();
                                                int recoveredValue2871 = ((com.spire.presentation.packages.sprokba)(recoveredValue2870)).ordinal();
                                                int recoveredValue2872 = recoveredValue2869[recoveredValue2871];
                                                switch ((int)(recoveredValue2872)) {
                                                   case 1: {
                                                   float recoveredValue2873 = (float)(recoveredValue2834);
                                                   float recoveredValue2874 = (float)(recoveredValue2835);
                                                   com.spire.presentation.packages.sprpeja recoveredValue2875 = (com.spire.presentation.packages.sprpeja)(arg2);
                                                   looprecoveredValue2876: while (true) {
                                                      if (0 != 0) {
                                                         float recoveredValue2877 = (float)(recoveredValue2873);
                                                         float recoveredValue2878 = (float)(recoveredValue2874);
                                                         com.spire.presentation.packages.sprpeja recoveredValue2879 = (com.spire.presentation.packages.sprpeja)(recoveredValue2875);
                                                         recoveredValue2873 = recoveredValue2877;
                                                         recoveredValue2874 = recoveredValue2878;
                                                         recoveredValue2875 = recoveredValue2879;
                                                         continue looprecoveredValue2876;
                                                      } else {
                                                         int recoveredValue2880 = ((com.spire.presentation.packages.sprpeja)(recoveredValue2875)).spr_u2525__uFEFF__u2014_();
                                                         com.spire.presentation.packages.sprwvn recoveredValue2881 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                         int recoveredValue2882 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2881)).size();
                                                         int recoveredValue2883 = (recoveredValue2882 - 1);
                                                         int recoveredValue2884 = (recoveredValue2880 / recoveredValue2883);
                                                         double recoveredValue2885 = (double)(recoveredValue2884);
                                                         double recoveredValue2886 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_uFE3C__u2026_();
                                                         double recoveredValue2887 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                         double recoveredValue2888 = (recoveredValue2886 / recoveredValue2887);
                                                         double recoveredValue2889 = (recoveredValue2885 * recoveredValue2888);
                                                         java.lang.String recoveredValue2890 = java.lang.String.valueOf((double)(recoveredValue2889));
                                                         float recoveredValue2891 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue2890));
                                                         float recoveredValue2892 = recoveredValue2891;
                                                         float recoveredValue2893 = recoveredValue2891;
                                                         com.spire.presentation.packages.sprokba recoveredValue2894 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u2583_();
                                                         com.spire.presentation.packages.sprokba recoveredValue2895 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                         joinrecoveredValue2896: {
                                                   if (((java.lang.Object)(recoveredValue2894)) == ((java.lang.Object)(recoveredValue2895))) {
                                                            
                                                            break joinrecoveredValue2896;
                                                         } else {
                                                            ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2892), (float)(recoveredValue2893));
                                                            
                                                            break joinrecoveredValue2896;
                                                         }
                                                         }
                                                         boolean recoveredValue2899 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                         double recoveredValue2907;
                                                         joinrecoveredValue2900: {
                                                   if ((recoveredValue2899 ? 1 : 0) != 0) {
                                                            double recoveredValue2901 = (recoveredValue164 + recoveredValue172);
                                                            double recoveredValue2902 = recoveredValue2901;
                                                            recoveredValue2907 = (double)(recoveredValue2902);
                                                            break joinrecoveredValue2900;
                                                         } else {
                                                            double recoveredValue2904 = (recoveredValue164 - recoveredValue172);
                                                            double recoveredValue2905 = recoveredValue2904;
                                                            recoveredValue2907 = (double)(recoveredValue2905);
                                                            break joinrecoveredValue2900;
                                                         }
                                                         }
                                                         com.spire.presentation.packages.sprsuja recoveredValue2911 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2907))));
                                                         com.spire.presentation.packages.sprsuja recoveredValue2912 = recoveredValue2911;
                                                         float recoveredValue2913 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                         int recoveredValue2914 = (int)(recoveredValue2913);
                                                         boolean recoveredValue2915 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2912), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2914));
                                                         joinrecoveredValue2916: {
                                                   if ((recoveredValue2915 ? 1 : 0) == 0) {
                                                            
                                                            break joinrecoveredValue2916;
                                                         } else {
                                                            java.lang.Object[] recoveredValue2918 = new java.lang.Object[4];
                                                            java.lang.Object[] recoveredValue2919 = recoveredValue2918;
                                                            java.lang.Integer recoveredValue2920 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                            ((java.lang.Object[])(recoveredValue2919))[0] = recoveredValue2920;
                                                            java.lang.Integer recoveredValue2921 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                            ((java.lang.Object[])(recoveredValue2919))[1] = recoveredValue2921;
                                                            ((java.lang.Object[])(recoveredValue2919))[2] = recoveredValue2912;
                                                            ((java.lang.Object[])(recoveredValue2919))[3] = recoveredValue20;
                                                            int recoveredValue2922 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2919));
                                                            
                                                            break joinrecoveredValue2916;
                                                         }
                                                         }
                                                         int recoveredValue2924 = recoveredValue109 + (1);
                                                         int recoveredValue2925 = (int)(recoveredValue2924);
                                                         int recoveredValue2926 = (int)(recoveredValue2924);
                                                         recoveredValue109 = recoveredValue2925;
                                                         recoveredValue110 = recoveredValue2926;
                                                         continue looprecoveredValue111;
                                                      }
                                                   }
                                                   }
                                                   case 2: {
                                                   int recoveredValue2927 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue2928 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue2929 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2928)).size();
                                                   int recoveredValue2930 = (recoveredValue2929 - 1);
                                                   int recoveredValue2931 = (recoveredValue2927 / recoveredValue2930);
                                                   double recoveredValue2932 = (double)(recoveredValue2931);
                                                   double recoveredValue2933 = ((com.spire.presentation.packages.sprloba)(recoveredValue113)).spr_u215F__u2026_();
                                                   double recoveredValue2934 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                   double recoveredValue2935 = (recoveredValue2933 / recoveredValue2934);
                                                   double recoveredValue2936 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_uFE3C__u2026_();
                                                   double recoveredValue2937 = (recoveredValue2936 / 100.0D);
                                                   double recoveredValue2938 = (recoveredValue2935 * recoveredValue2937);
                                                   double recoveredValue2939 = (recoveredValue2932 * recoveredValue2938);
                                                   java.lang.String recoveredValue2940 = java.lang.String.valueOf((double)(recoveredValue2939));
                                                   float recoveredValue2941 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue2940));
                                                   float recoveredValue2942 = recoveredValue2941;
                                                   float recoveredValue2943 = recoveredValue2941;
                                                   com.spire.presentation.packages.sprokba recoveredValue2944 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue2945 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue2946: {
                                             if (((java.lang.Object)(recoveredValue2944)) == ((java.lang.Object)(recoveredValue2945))) {
                                                      
                                                      break joinrecoveredValue2946;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2942), (float)(recoveredValue2943));
                                                      
                                                      break joinrecoveredValue2946;
                                                   }
                                                   }
                                                   boolean recoveredValue2949 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue2957;
                                                   joinrecoveredValue2950: {
                                             if ((recoveredValue2949 ? 1 : 0) != 0) {
                                                      double recoveredValue2951 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue2952 = recoveredValue2951;
                                                      recoveredValue2957 = (double)(recoveredValue2952);
                                                      break joinrecoveredValue2950;
                                                   } else {
                                                      double recoveredValue2954 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue2955 = recoveredValue2954;
                                                      recoveredValue2957 = (double)(recoveredValue2955);
                                                      break joinrecoveredValue2950;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue2961 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue2957))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue2962 = recoveredValue2961;
                                                   float recoveredValue2963 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue2964 = (int)(recoveredValue2963);
                                                   boolean recoveredValue2965 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue2962), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue2964));
                                                   joinrecoveredValue2966: {
                                             if ((recoveredValue2965 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue2966;
                                                   } else {
                                                      java.lang.Object[] recoveredValue2968 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue2969 = recoveredValue2968;
                                                      java.lang.Integer recoveredValue2970 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue2969))[0] = recoveredValue2970;
                                                      java.lang.Integer recoveredValue2971 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue2969))[1] = recoveredValue2971;
                                                      ((java.lang.Object[])(recoveredValue2969))[2] = recoveredValue2962;
                                                      ((java.lang.Object[])(recoveredValue2969))[3] = recoveredValue20;
                                                      int recoveredValue2972 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue2969));
                                                      
                                                      break joinrecoveredValue2966;
                                                   }
                                                   }
                                                   int recoveredValue2974 = recoveredValue109 + (1);
                                                   int recoveredValue2975 = (int)(recoveredValue2974);
                                                   int recoveredValue2976 = (int)(recoveredValue2974);
                                                   recoveredValue109 = recoveredValue2975;
                                                   recoveredValue110 = recoveredValue2976;
                                                   continue looprecoveredValue111;
                                                   }
                                                   case 3: {
                                                   double recoveredValue2977 = 0.0D;
                                                   double recoveredValue2978 = (double)(recoveredValue2977);
                                                   double recoveredValue2994;
                                                   tryExitrecoveredValue2979: {
                                             try {
                                                      com.spire.presentation.packages.sprvz recoveredValue2980 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u2156__u2026_();
                                                      int recoveredValue2981 = ((com.spire.presentation.packages.sprvz)(recoveredValue2980)).size();
                                                      double recoveredValue2988;
                                                      joinrecoveredValue2982: {
                                                if (recoveredValue2981 <= recoveredValue109) {
                                                         recoveredValue2988 = (double)(0.0D);
                                                         break joinrecoveredValue2982;
                                                      } else {
                                                         com.spire.presentation.packages.sprvz recoveredValue2984 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u2156__u2026_();
                                                         java.lang.Object recoveredValue2985 = ((com.spire.presentation.packages.sprvz)(recoveredValue2984)).spr_u232C__u00A9_((int)(recoveredValue109));
                                                         double recoveredValue2986 = com.spire.presentation.packages.sprpkja.spr_u250A__u2019_((java.lang.Object)(recoveredValue2985));
                                                         recoveredValue2988 = (double)(recoveredValue2986);
                                                         break joinrecoveredValue2982;
                                                      }
                                                      }
                                                      double recoveredValue2989 = recoveredValue2988;
                                                      recoveredValue2978 = (double)(recoveredValue2989);
                                                      recoveredValue2994 = (double)(recoveredValue2989);
                                                      break tryExitrecoveredValue2979;
                                                   } catch (java.lang.Exception recoveredValue2991) {
                                                      double recoveredValue2992 = recoveredValue2978;
                                                      com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue2991));
                                                      recoveredValue2994 = (double)(recoveredValue2992);
                                                      break tryExitrecoveredValue2979;
                                                   }
                                                   }
                                                   int recoveredValue2995 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue2996 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue2997 = ((com.spire.presentation.packages.sprwvn)(recoveredValue2996)).size();
                                                   int recoveredValue2998 = (recoveredValue2997 - 1);
                                                   int recoveredValue2999 = (recoveredValue2995 / recoveredValue2998);
                                                   double recoveredValue3000 = (double)(recoveredValue2999);
                                                   double recoveredValue3001 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                   double recoveredValue3002 = (recoveredValue2994 / recoveredValue3001);
                                                   double recoveredValue3003 = (recoveredValue3000 * recoveredValue3002);
                                                   java.lang.String recoveredValue3004 = java.lang.String.valueOf((double)(recoveredValue3003));
                                                   float recoveredValue3005 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue3004));
                                                   float recoveredValue3006 = recoveredValue3005;
                                                   double recoveredValue3007 = (double)(recoveredValue2994);
                                                   double recoveredValue3023;
                                                   tryExitrecoveredValue3008: {
                                             try {
                                                      com.spire.presentation.packages.sprvz recoveredValue3009 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u233E__u2018_();
                                                      int recoveredValue3010 = ((com.spire.presentation.packages.sprvz)(recoveredValue3009)).size();
                                                      double recoveredValue3017;
                                                      joinrecoveredValue3011: {
                                                if (recoveredValue3010 <= recoveredValue109) {
                                                         recoveredValue3017 = (double)(0.0D);
                                                         break joinrecoveredValue3011;
                                                      } else {
                                                         com.spire.presentation.packages.sprvz recoveredValue3013 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u233E__u2018_();
                                                         java.lang.Object recoveredValue3014 = ((com.spire.presentation.packages.sprvz)(recoveredValue3013)).spr_u232C__u00A9_((int)(recoveredValue109));
                                                         double recoveredValue3015 = com.spire.presentation.packages.sprpkja.spr_u250A__u2019_((java.lang.Object)(recoveredValue3014));
                                                         recoveredValue3017 = (double)(recoveredValue3015);
                                                         break joinrecoveredValue3011;
                                                      }
                                                      }
                                                      double recoveredValue3018 = recoveredValue3017;
                                                      recoveredValue3007 = (double)(recoveredValue3018);
                                                      recoveredValue3023 = (double)(recoveredValue3018);
                                                      break tryExitrecoveredValue3008;
                                                   } catch (java.lang.Exception recoveredValue3020) {
                                                      double recoveredValue3021 = recoveredValue3007;
                                                      com.spire.presentation.packages.spraqaa.spr_u232C__u25A4_((java.lang.Exception)(recoveredValue3020));
                                                      recoveredValue3023 = (double)(recoveredValue3021);
                                                      break tryExitrecoveredValue3008;
                                                   }
                                                   }
                                                   int recoveredValue3024 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue3025 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue3026 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3025)).size();
                                                   int recoveredValue3027 = (recoveredValue3026 - 1);
                                                   int recoveredValue3028 = (recoveredValue3024 / recoveredValue3027);
                                                   double recoveredValue3029 = (double)(recoveredValue3028);
                                                   double recoveredValue3030 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2154__u2026_();
                                                   double recoveredValue3031 = (recoveredValue3023 / recoveredValue3030);
                                                   double recoveredValue3032 = (recoveredValue3029 * recoveredValue3031);
                                                   java.lang.String recoveredValue3033 = java.lang.String.valueOf((double)(recoveredValue3032));
                                                   float recoveredValue3034 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue3033));
                                                   float recoveredValue3035 = recoveredValue3034;
                                                   com.spire.presentation.packages.sprokba recoveredValue3036 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue3037 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue3038: {
                                             if (((java.lang.Object)(recoveredValue3036)) == ((java.lang.Object)(recoveredValue3037))) {
                                                      
                                                      break joinrecoveredValue3038;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue3006), (float)(recoveredValue3035));
                                                      
                                                      break joinrecoveredValue3038;
                                                   }
                                                   }
                                                   boolean recoveredValue3041 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue3049;
                                                   joinrecoveredValue3042: {
                                             if ((recoveredValue3041 ? 1 : 0) != 0) {
                                                      double recoveredValue3043 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue3044 = recoveredValue3043;
                                                      recoveredValue3049 = (double)(recoveredValue3044);
                                                      break joinrecoveredValue3042;
                                                   } else {
                                                      double recoveredValue3046 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue3047 = recoveredValue3046;
                                                      recoveredValue3049 = (double)(recoveredValue3047);
                                                      break joinrecoveredValue3042;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue3053 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue3049))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue3054 = recoveredValue3053;
                                                   float recoveredValue3055 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue3056 = (int)(recoveredValue3055);
                                                   boolean recoveredValue3057 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue3054), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue3056));
                                                   joinrecoveredValue3058: {
                                             if ((recoveredValue3057 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue3058;
                                                   } else {
                                                      java.lang.Object[] recoveredValue3060 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue3061 = recoveredValue3060;
                                                      java.lang.Integer recoveredValue3062 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue3061))[0] = recoveredValue3062;
                                                      java.lang.Integer recoveredValue3063 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue3061))[1] = recoveredValue3063;
                                                      ((java.lang.Object[])(recoveredValue3061))[2] = recoveredValue3054;
                                                      ((java.lang.Object[])(recoveredValue3061))[3] = recoveredValue20;
                                                      int recoveredValue3064 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue3061));
                                                      
                                                      break joinrecoveredValue3058;
                                                   }
                                                   }
                                                   int recoveredValue3066 = recoveredValue109 + (1);
                                                   int recoveredValue3067 = (int)(recoveredValue3066);
                                                   int recoveredValue3068 = (int)(recoveredValue3066);
                                                   recoveredValue109 = recoveredValue3067;
                                                   recoveredValue110 = recoveredValue3068;
                                                   continue looprecoveredValue111;
                                                   }
                                                   case 4: {
                                                   int recoveredValue3069 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   com.spire.presentation.packages.sprwvn recoveredValue3070 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                   int recoveredValue3071 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3070)).size();
                                                   int recoveredValue3072 = (recoveredValue3071 - 1);
                                                   int recoveredValue3073 = (recoveredValue3069 / recoveredValue3072);
                                                   double recoveredValue3074 = (double)(recoveredValue3073);
                                                   double recoveredValue3075 = (recoveredValue3074 * recoveredValue107);
                                                   double recoveredValue3076 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_uFE3C__u2026_();
                                                   double recoveredValue3077 = (recoveredValue3075 * recoveredValue3076);
                                                   java.lang.String recoveredValue3078 = java.lang.String.valueOf((double)(recoveredValue3077));
                                                   float recoveredValue3079 = java.lang.Float.parseFloat((java.lang.String)(recoveredValue3078));
                                                   float recoveredValue3080 = recoveredValue3079;
                                                   float recoveredValue3081 = recoveredValue3079;
                                                   double recoveredValue3082 = (recoveredValue107 - recoveredValue49);
                                                   double recoveredValue3083 = (recoveredValue42 - recoveredValue33);
                                                   double recoveredValue3084 = (recoveredValue3082 / recoveredValue3083);
                                                   int recoveredValue3085 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   double recoveredValue3086 = (double)(recoveredValue3085);
                                                   double recoveredValue3087 = (recoveredValue3084 * recoveredValue3086);
                                                   float recoveredValue3088 = (float)(recoveredValue3087);
                                                   int recoveredValue3089 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u3181_();
                                                   int recoveredValue3090 = (recoveredValue3089 / arg5);
                                                   float recoveredValue3091 = (float)(recoveredValue3090);
                                                   float recoveredValue3092 = (recoveredValue3088 - recoveredValue3091);
                                                   float recoveredValue3093 = recoveredValue3092;
                                                   com.spire.presentation.packages.sprsuja recoveredValue3096 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.packages.sprsuja)(recoveredValue178)).spr_u2546__uFEFF__u2014_())), (float)(recoveredValue3093));
                                                   com.spire.presentation.packages.sprsuja recoveredValue3097 = recoveredValue3096;
                                                   ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue3097), (float)(recoveredValue3080), (float)(recoveredValue3081));
                                                   com.spire.presentation.packages.sprokba recoveredValue3098 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue3099 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue3100: {
                                             if (((java.lang.Object)(recoveredValue3098)) == ((java.lang.Object)(recoveredValue3099))) {
                                                      
                                                      break joinrecoveredValue3100;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue3080), (float)(recoveredValue3081));
                                                      
                                                      break joinrecoveredValue3100;
                                                   }
                                                   }
                                                   boolean recoveredValue3103 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue3111;
                                                   joinrecoveredValue3104: {
                                             if ((recoveredValue3103 ? 1 : 0) != 0) {
                                                      double recoveredValue3105 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue3106 = recoveredValue3105;
                                                      recoveredValue3111 = (double)(recoveredValue3106);
                                                      break joinrecoveredValue3104;
                                                   } else {
                                                      double recoveredValue3108 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue3109 = recoveredValue3108;
                                                      recoveredValue3111 = (double)(recoveredValue3109);
                                                      break joinrecoveredValue3104;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue3115 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue3111))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue3116 = recoveredValue3115;
                                                   float recoveredValue3117 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue3118 = (int)(recoveredValue3117);
                                                   boolean recoveredValue3119 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue3116), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue3118));
                                                   joinrecoveredValue3120: {
                                             if ((recoveredValue3119 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue3120;
                                                   } else {
                                                      java.lang.Object[] recoveredValue3122 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue3123 = recoveredValue3122;
                                                      java.lang.Integer recoveredValue3124 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue3123))[0] = recoveredValue3124;
                                                      java.lang.Integer recoveredValue3125 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue3123))[1] = recoveredValue3125;
                                                      ((java.lang.Object[])(recoveredValue3123))[2] = recoveredValue3116;
                                                      ((java.lang.Object[])(recoveredValue3123))[3] = recoveredValue20;
                                                      int recoveredValue3126 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue3123));
                                                      
                                                      break joinrecoveredValue3120;
                                                   }
                                                   }
                                                   int recoveredValue3128 = recoveredValue109 + (1);
                                                   int recoveredValue3129 = (int)(recoveredValue3128);
                                                   int recoveredValue3130 = (int)(recoveredValue3128);
                                                   recoveredValue109 = recoveredValue3129;
                                                   recoveredValue110 = recoveredValue3130;
                                                   continue looprecoveredValue111;
                                                   }
                                                   case 5: {
                                                   int recoveredValue3131 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                   int recoveredValue3132 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u222B__u00AC_();
                                                   float recoveredValue3154;
                                                   float recoveredValue3155;
                                                   joinrecoveredValue3133: {
                                             if (recoveredValue3131 <= recoveredValue3132) {
                                                      int recoveredValue3134 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                      com.spire.presentation.packages.sprwvn recoveredValue3135 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                      int recoveredValue3136 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3135)).size();
                                                      int recoveredValue3137 = (recoveredValue3136 - 1);
                                                      int recoveredValue3138 = (recoveredValue3134 / recoveredValue3137);
                                                      double recoveredValue3139 = (double)(recoveredValue3138);
                                                      double recoveredValue3140 = (recoveredValue3139 * 1.2D);
                                                      float recoveredValue3141 = (float)(recoveredValue3140);
                                                      float recoveredValue3142 = recoveredValue3141;
                                                      recoveredValue3154 = (float)(recoveredValue3142);
                                             recoveredValue3155 = (float)(recoveredValue3141);
                                                      break joinrecoveredValue3133;
                                                   } else {
                                                      int recoveredValue3144 = ((com.spire.presentation.packages.sprpeja)(arg2)).spr_u2525__uFEFF__u2014_();
                                                      com.spire.presentation.packages.sprwvn recoveredValue3145 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u00AC_;
                                                      int recoveredValue3146 = ((com.spire.presentation.packages.sprwvn)(recoveredValue3145)).size();
                                                      int recoveredValue3147 = (recoveredValue3146 - 1);
                                                      int recoveredValue3148 = (recoveredValue3144 / recoveredValue3147);
                                                      double recoveredValue3149 = (double)(recoveredValue3148);
                                                      double recoveredValue3150 = (recoveredValue3149 * 0.8D);
                                                      float recoveredValue3151 = (float)(recoveredValue3150);
                                                      float recoveredValue3152 = recoveredValue3151;
                                                      recoveredValue3154 = (float)(recoveredValue3152);
                                             recoveredValue3155 = (float)(recoveredValue3151);
                                                      break joinrecoveredValue3133;
                                                   }
                                                   }
                                                   float recoveredValue3156 = recoveredValue3155;
                                                   com.spire.presentation.packages.sprokba recoveredValue3157 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue3158 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue3159: {
                                             if (((java.lang.Object)(recoveredValue3157)) == ((java.lang.Object)(recoveredValue3158))) {
                                                      
                                                      break joinrecoveredValue3159;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue3154), (float)(recoveredValue3156));
                                                      
                                                      break joinrecoveredValue3159;
                                                   }
                                                   }
                                                   boolean recoveredValue3162 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue3170;
                                                   joinrecoveredValue3163: {
                                             if ((recoveredValue3162 ? 1 : 0) != 0) {
                                                      double recoveredValue3164 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue3165 = recoveredValue3164;
                                                      recoveredValue3170 = (double)(recoveredValue3165);
                                                      break joinrecoveredValue3163;
                                                   } else {
                                                      double recoveredValue3167 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue3168 = recoveredValue3167;
                                                      recoveredValue3170 = (double)(recoveredValue3168);
                                                      break joinrecoveredValue3163;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue3174 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue3170))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue3175 = recoveredValue3174;
                                                   float recoveredValue3176 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue3177 = (int)(recoveredValue3176);
                                                   boolean recoveredValue3178 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue3175), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue3177));
                                                   joinrecoveredValue3179: {
                                             if ((recoveredValue3178 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue3179;
                                                   } else {
                                                      java.lang.Object[] recoveredValue3181 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue3182 = recoveredValue3181;
                                                      java.lang.Integer recoveredValue3183 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue3182))[0] = recoveredValue3183;
                                                      java.lang.Integer recoveredValue3184 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue3182))[1] = recoveredValue3184;
                                                      ((java.lang.Object[])(recoveredValue3182))[2] = recoveredValue3175;
                                                      ((java.lang.Object[])(recoveredValue3182))[3] = recoveredValue20;
                                                      int recoveredValue3185 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue3182));
                                                      
                                                      break joinrecoveredValue3179;
                                                   }
                                                   }
                                                   int recoveredValue3187 = recoveredValue109 + (1);
                                                   int recoveredValue3188 = (int)(recoveredValue3187);
                                                   int recoveredValue3189 = (int)(recoveredValue3187);
                                                   recoveredValue109 = recoveredValue3188;
                                                   recoveredValue110 = recoveredValue3189;
                                                   continue looprecoveredValue111;
                                                   }
                                                   default: {
                                                   com.spire.presentation.packages.sprokba recoveredValue3190 = ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u2583_();
                                                   com.spire.presentation.packages.sprokba recoveredValue3191 = com.spire.presentation.packages.sprokba.spr_u2031_;
                                                   joinrecoveredValue3192: {
                                             if (((java.lang.Object)(recoveredValue3190)) == ((java.lang.Object)(recoveredValue3191))) {
                                                      
                                                      break joinrecoveredValue3192;
                                                   } else {
                                                      ((com.spire.presentation.packages.sprrtba)(recoveredValue2833)).spr_u3028__u3004_((com.spire.presentation.packages.sprsuja)(recoveredValue178), (float)(recoveredValue2834), (float)(recoveredValue2835));
                                                      
                                                      break joinrecoveredValue3192;
                                                   }
                                                   }
                                                   boolean recoveredValue3195 = ((com.spire.presentation.packages.sprdmba)(recoveredValue19)).spr_u2022__u2018_();
                                                   double recoveredValue3203;
                                                   joinrecoveredValue3196: {
                                             if ((recoveredValue3195 ? 1 : 0) != 0) {
                                                      double recoveredValue3197 = (recoveredValue164 + recoveredValue172);
                                                      double recoveredValue3198 = recoveredValue3197;
                                                      recoveredValue3203 = (double)(recoveredValue3198);
                                                      break joinrecoveredValue3196;
                                                   } else {
                                                      double recoveredValue3200 = (recoveredValue164 - recoveredValue172);
                                                      double recoveredValue3201 = recoveredValue3200;
                                                      recoveredValue3203 = (double)(recoveredValue3201);
                                                      break joinrecoveredValue3196;
                                                   }
                                                   }
                                                   com.spire.presentation.packages.sprsuja recoveredValue3207 = new com.spire.presentation.packages.sprsuja((float)(((float)(recoveredValue162))), (float)(((float)(recoveredValue3203))));
                                                   com.spire.presentation.packages.sprsuja recoveredValue3208 = recoveredValue3207;
                                                   float recoveredValue3209 = com.spire.presentation.packages.sprouba.spr_u252B__u2103_((com.spire.presentation.packages.sprpeja)(arg2));
                                                   int recoveredValue3210 = (int)(recoveredValue3209);
                                                   boolean recoveredValue3211 = com.spire.presentation.packages.sprouba.spr_u06E9__u2109_((com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprsuja)(recoveredValue3208), (com.spire.presentation.packages.sprqrba)(arg1), (com.spire.presentation.packages.sprloba)(recoveredValue113), (double)(recoveredValue86), (int)(recoveredValue3210));
                                                   joinrecoveredValue3212: {
                                             if ((recoveredValue3211 ? 1 : 0) == 0) {
                                                      
                                                      break joinrecoveredValue3212;
                                                   } else {
                                                      java.lang.Object[] recoveredValue3214 = new java.lang.Object[4];
                                                      java.lang.Object[] recoveredValue3215 = recoveredValue3214;
                                                      java.lang.Integer recoveredValue3216 = java.lang.Integer.valueOf((int)(recoveredValue88));
                                                      ((java.lang.Object[])(recoveredValue3215))[0] = recoveredValue3216;
                                                      java.lang.Integer recoveredValue3217 = java.lang.Integer.valueOf((int)(recoveredValue109));
                                                      ((java.lang.Object[])(recoveredValue3215))[1] = recoveredValue3217;
                                                      ((java.lang.Object[])(recoveredValue3215))[2] = recoveredValue3208;
                                                      ((java.lang.Object[])(recoveredValue3215))[3] = recoveredValue20;
                                                      int recoveredValue3218 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue79), (java.lang.Object)(recoveredValue3215));
                                                      
                                                      break joinrecoveredValue3212;
                                                   }
                                                   }
                                                   int recoveredValue3220 = recoveredValue109 + (1);
                                                   int recoveredValue3221 = (int)(recoveredValue3220);
                                                   int recoveredValue3222 = (int)(recoveredValue3220);
                                                   recoveredValue109 = recoveredValue3221;
                                                   recoveredValue110 = recoveredValue3222;
                                                   continue looprecoveredValue111;
                                                   }
                                                }
                                             }
                                             }
                                          }
                                       }
                                    } else {
                                       int recoveredValue3223 = recoveredValue109 + (1);
                                       int recoveredValue3224 = (int)(recoveredValue3223);
                                       int recoveredValue3225 = (int)(recoveredValue3223);
                                       recoveredValue109 = recoveredValue3224;
                                       recoveredValue110 = recoveredValue3225;
                                       continue looprecoveredValue111;
                                    }
                                 }
                              } else {
                                 int recoveredValue3226 = recoveredValue109 + (1);
                                 int recoveredValue3227 = (int)(recoveredValue3226);
                                 int recoveredValue3228 = (int)(recoveredValue3226);
                                 recoveredValue109 = recoveredValue3227;
                                 recoveredValue110 = recoveredValue3228;
                                 continue looprecoveredValue111;
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprloba recoveredValue3229 = ((com.spire.presentation.packages.sprvuba)(recoveredValue93)).spr_u258A__u2109_((int)(recoveredValue99));
            com.spire.presentation.packages.sprloba recoveredValue3230 = recoveredValue3229;
            double recoveredValue3244;
            double recoveredValue3245;
            joinrecoveredValue3231: {
      if (recoveredValue3229 == null) {
               recoveredValue3244 = (double)(recoveredValue97);
      recoveredValue3245 = (double)(recoveredValue98);
               break joinrecoveredValue3231;
            } else {
               boolean recoveredValue3233 = ((com.spire.presentation.packages.sprloba)(recoveredValue3230)).spr_u2476__u2026_();
               if ((recoveredValue3233 ? 1 : 0) != 0) {
                  recoveredValue3244 = (double)(recoveredValue97);
      recoveredValue3245 = (double)(recoveredValue98);
                  break joinrecoveredValue3231;
               } else {
                  boolean recoveredValue3235 = ((com.spire.presentation.packages.sprloba)(recoveredValue3230)).spr_u2586__u2026_();
                  if ((recoveredValue3235 ? 1 : 0) != 0) {
                     recoveredValue3244 = (double)(recoveredValue97);
      recoveredValue3245 = (double)(recoveredValue98);
                     break joinrecoveredValue3231;
                  } else {
                     double recoveredValue3237 = ((com.spire.presentation.packages.sprloba)(recoveredValue3230)).spr_u222E__u2018_();
                     double recoveredValue3238 = (recoveredValue97 + recoveredValue3237);
                     double recoveredValue3239 = recoveredValue3238;
                     double recoveredValue3240 = ((com.spire.presentation.packages.sprloba)(recoveredValue3230)).spr_u215F__u2026_();
                     double recoveredValue3241 = (recoveredValue98 + recoveredValue3240);
                     double recoveredValue3242 = recoveredValue3241;
                     recoveredValue3244 = (double)(recoveredValue3239);
      recoveredValue3245 = (double)(recoveredValue3242);
                     break joinrecoveredValue3231;
                  }
               }
            }
            }
            int recoveredValue3246 = recoveredValue99 + (1);
            double recoveredValue3247 = (double)(recoveredValue3244);
            double recoveredValue3248 = (double)(recoveredValue3245);
            int recoveredValue3249 = (int)(recoveredValue3246);
            int recoveredValue3250 = (int)(recoveredValue3246);
            recoveredValue97 = recoveredValue3247;
            recoveredValue98 = recoveredValue3248;
            recoveredValue99 = recoveredValue3249;
            recoveredValue100 = recoveredValue3250;
            continue looprecoveredValue101;
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ 2 << 2 ^ 1;
      int k1 = 1 << 3 ^ 3;
      int l1 = 3 << 3 ^ 4;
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

   private static /* synthetic */ int spr_u2502__u2109_(boolean isAutoMaximum, boolean isAutoMinimum, double minValue, double maxValue) {
        int a = 2;
        if (isAutoMaximum && isAutoMinimum) {
            a = 3;
            if (minValue == 0.0) {
                a = 2;
            }
            if (maxValue == 0.0) {
                a = 1;
                return 1;
            }
        } else {
            if (!isAutoMaximum && isAutoMinimum) {
                a = 1;
                return 1;
            }
            if (isAutoMaximum && !isAutoMinimum) {
                a = 2;
                return 2;
            }
            a = 2;
        }
        return a;
    }

   private static double spr_u2031__u2109_(com.spire.presentation.packages.sprumba arg0, double arg1, double arg2, double arg3, double arg4) {
      double recoveredValue0 = 0.0D;
      int recoveredValue1 = 0;
      double recoveredValue2 = (double)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      int recoveredValue4 = (int)(0);
      looprecoveredValue5: while (true) {
         int recoveredValue6 = ((com.spire.presentation.packages.sprumba)(arg0)).spr_u2593__u00AC_();
         if (recoveredValue4 >= recoveredValue6) {
            return (double)(recoveredValue2);
         } else {
            com.spire.presentation.packages.sprqrba recoveredValue7 = ((com.spire.presentation.packages.sprumba)(arg0)).spr_u2519__u2109_((int)(recoveredValue3));
            com.spire.presentation.packages.sprqrba recoveredValue8 = recoveredValue7;
            boolean recoveredValue9 = ((com.spire.presentation.packages.sprqrba)(recoveredValue7)).spr_u2514__u00B6_();
            boolean recoveredValue10 = recoveredValue9;
            com.spire.presentation.packages.sprxaba recoveredValue11 = ((com.spire.presentation.packages.sprqrba)(recoveredValue7)).spr_u2583_();
            com.spire.presentation.packages.sprxaba recoveredValue12 = com.spire.presentation.packages.sprxaba.spr_u21A1_;
            if (((java.lang.Object)(recoveredValue11)) == ((java.lang.Object)(recoveredValue12))) {
               com.spire.presentation.packages.sprvuba recoveredValue13 = ((com.spire.presentation.packages.sprqrba)(recoveredValue8)).spr_u2550__u2109_();
               com.spire.presentation.packages.sprvuba recoveredValue14 = recoveredValue13;
               int recoveredValue15 = 0;
               double recoveredValue16 = (double)(recoveredValue2);
               int recoveredValue17 = (int)(recoveredValue15);
               int recoveredValue18 = (int)(0);
               looprecoveredValue19: while (true) {
                  int recoveredValue20 = ((com.spire.presentation.packages.sprvuba)(recoveredValue14)).spr_u2593__u00AC_();
                  if (recoveredValue18 >= recoveredValue20) {
                     int recoveredValue21 = recoveredValue3 + (1);
                     double recoveredValue22 = (double)(recoveredValue16);
                     int recoveredValue23 = (int)(recoveredValue21);
                     int recoveredValue24 = (int)(recoveredValue21);
                     recoveredValue2 = recoveredValue22;
                     recoveredValue3 = recoveredValue23;
                     recoveredValue4 = recoveredValue24;
                     continue looprecoveredValue5;
                  } else {
                     com.spire.presentation.packages.sprloba recoveredValue25 = ((com.spire.presentation.packages.sprvuba)(recoveredValue14)).spr_u258A__u2109_((int)(recoveredValue17));
                     com.spire.presentation.packages.sprloba recoveredValue26 = recoveredValue25;
                     if (recoveredValue25 == null) {
                        int recoveredValue27 = recoveredValue17 + (1);
                        double recoveredValue28 = (double)(recoveredValue16);
                        int recoveredValue29 = (int)(recoveredValue27);
                        int recoveredValue30 = (int)(recoveredValue27);
                        recoveredValue16 = recoveredValue28;
                        recoveredValue17 = recoveredValue29;
                        recoveredValue18 = recoveredValue30;
                        continue looprecoveredValue19;
                     } else {
                        boolean recoveredValue31 = ((com.spire.presentation.packages.sprloba)(recoveredValue26)).spr_u2476__u2026_();
                        if ((recoveredValue31 ? 1 : 0) == 0) {
                           double recoveredValue32 = ((com.spire.presentation.packages.sprloba)(recoveredValue26)).spr_u2516__u2026_();
                           double recoveredValue33 = recoveredValue32;
                           if ((recoveredValue10 ? 1 : 0) == 0) {
                              int recoveredValue34 = (recoveredValue16 < recoveredValue33 ? -1 : recoveredValue16 == recoveredValue33 ? 0 : 1);
                              if (recoveredValue34 >= 0) {
                                 int recoveredValue35 = recoveredValue17 + (1);
                                 double recoveredValue36 = (double)(recoveredValue16);
                                 int recoveredValue37 = (int)(recoveredValue35);
                                 int recoveredValue38 = (int)(recoveredValue35);
                                 recoveredValue16 = recoveredValue36;
                                 recoveredValue17 = recoveredValue37;
                                 recoveredValue18 = recoveredValue38;
                                 continue looprecoveredValue19;
                              } else {
                                 double recoveredValue39 = recoveredValue33;
                                 int recoveredValue40 = recoveredValue17 + (1);
                                 double recoveredValue41 = (double)(recoveredValue39);
                                 int recoveredValue42 = (int)(recoveredValue40);
                                 int recoveredValue43 = (int)(recoveredValue40);
                                 recoveredValue16 = recoveredValue41;
                                 recoveredValue17 = recoveredValue42;
                                 recoveredValue18 = recoveredValue43;
                                 continue looprecoveredValue19;
                              }
                           } else {
                              double recoveredValue44 = java.lang.Math.abs((double)(recoveredValue33));
                              double recoveredValue45 = recoveredValue44;
                              int recoveredValue46 = (recoveredValue16 < recoveredValue45 ? -1 : recoveredValue16 == recoveredValue45 ? 0 : 1);
                              if (recoveredValue46 >= 0) {
                                 int recoveredValue47 = recoveredValue17 + (1);
                                 double recoveredValue48 = (double)(recoveredValue16);
                                 int recoveredValue49 = (int)(recoveredValue47);
                                 int recoveredValue50 = (int)(recoveredValue47);
                                 recoveredValue16 = recoveredValue48;
                                 recoveredValue17 = recoveredValue49;
                                 recoveredValue18 = recoveredValue50;
                                 continue looprecoveredValue19;
                              } else {
                                 double recoveredValue51 = recoveredValue45;
                                 int recoveredValue52 = recoveredValue17 + (1);
                                 double recoveredValue53 = (double)(recoveredValue51);
                                 int recoveredValue54 = (int)(recoveredValue52);
                                 int recoveredValue55 = (int)(recoveredValue52);
                                 recoveredValue16 = recoveredValue53;
                                 recoveredValue17 = recoveredValue54;
                                 recoveredValue18 = recoveredValue55;
                                 continue looprecoveredValue19;
                              }
                           }
                        } else {
                           int recoveredValue56 = recoveredValue17 + (1);
                           double recoveredValue57 = (double)(recoveredValue16);
                           int recoveredValue58 = (int)(recoveredValue56);
                           int recoveredValue59 = (int)(recoveredValue56);
                           recoveredValue16 = recoveredValue57;
                           recoveredValue17 = recoveredValue58;
                           recoveredValue18 = recoveredValue59;
                           continue looprecoveredValue19;
                        }
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprxaba recoveredValue60 = ((com.spire.presentation.packages.sprqrba)(recoveredValue8)).spr_u2583_();
               com.spire.presentation.packages.sprxaba recoveredValue61 = com.spire.presentation.packages.sprxaba.spr_u2031_;
               if (((java.lang.Object)(recoveredValue60)) == ((java.lang.Object)(recoveredValue61))) {
                  com.spire.presentation.packages.sprvuba recoveredValue62 = ((com.spire.presentation.packages.sprqrba)(recoveredValue8)).spr_u2550__u2109_();
                  com.spire.presentation.packages.sprvuba recoveredValue63 = recoveredValue62;
                  int recoveredValue64 = 0;
                  double recoveredValue65 = (double)(recoveredValue2);
                  int recoveredValue66 = (int)(recoveredValue64);
                  int recoveredValue67 = (int)(0);
                  looprecoveredValue68: while (true) {
                     int recoveredValue69 = ((com.spire.presentation.packages.sprvuba)(recoveredValue63)).spr_u2593__u00AC_();
                     if (recoveredValue67 >= recoveredValue69) {
                        int recoveredValue70 = recoveredValue3 + (1);
                        double recoveredValue71 = (double)(recoveredValue65);
                        int recoveredValue72 = (int)(recoveredValue70);
                        int recoveredValue73 = (int)(recoveredValue70);
                        recoveredValue2 = recoveredValue71;
                        recoveredValue3 = recoveredValue72;
                        recoveredValue4 = recoveredValue73;
                        continue looprecoveredValue5;
                     } else {
                        com.spire.presentation.packages.sprloba recoveredValue74 = ((com.spire.presentation.packages.sprvuba)(recoveredValue63)).spr_u258A__u2109_((int)(recoveredValue66));
                        com.spire.presentation.packages.sprloba recoveredValue75 = recoveredValue74;
                        if (recoveredValue74 == null) {
                           int recoveredValue76 = recoveredValue66 + (1);
                           double recoveredValue77 = (double)(recoveredValue65);
                           int recoveredValue78 = (int)(recoveredValue76);
                           int recoveredValue79 = (int)(recoveredValue76);
                           recoveredValue65 = recoveredValue77;
                           recoveredValue66 = recoveredValue78;
                           recoveredValue67 = recoveredValue79;
                           continue looprecoveredValue68;
                        } else {
                           boolean recoveredValue80 = ((com.spire.presentation.packages.sprloba)(recoveredValue75)).spr_u2476__u2026_();
                           if ((recoveredValue80 ? 1 : 0) == 0) {
                              double recoveredValue81 = ((com.spire.presentation.packages.sprloba)(recoveredValue75)).spr_u2516__u2026_();
                              double recoveredValue82 = recoveredValue81;
                              if ((recoveredValue10 ? 1 : 0) == 0) {
                                 int recoveredValue83 = (recoveredValue65 < recoveredValue82 ? -1 : recoveredValue65 == recoveredValue82 ? 0 : 1);
                                 if (recoveredValue83 >= 0) {
                                    int recoveredValue84 = recoveredValue66 + (1);
                                    double recoveredValue85 = (double)(recoveredValue65);
                                    int recoveredValue86 = (int)(recoveredValue84);
                                    int recoveredValue87 = (int)(recoveredValue84);
                                    recoveredValue65 = recoveredValue85;
                                    recoveredValue66 = recoveredValue86;
                                    recoveredValue67 = recoveredValue87;
                                    continue looprecoveredValue68;
                                 } else {
                                    double recoveredValue88 = recoveredValue82;
                                    int recoveredValue89 = recoveredValue66 + (1);
                                    double recoveredValue90 = (double)(recoveredValue88);
                                    int recoveredValue91 = (int)(recoveredValue89);
                                    int recoveredValue92 = (int)(recoveredValue89);
                                    recoveredValue65 = recoveredValue90;
                                    recoveredValue66 = recoveredValue91;
                                    recoveredValue67 = recoveredValue92;
                                    continue looprecoveredValue68;
                                 }
                              } else {
                                 double recoveredValue93 = java.lang.Math.abs((double)(recoveredValue82));
                                 double recoveredValue94 = recoveredValue93;
                                 int recoveredValue95 = (recoveredValue65 < recoveredValue94 ? -1 : recoveredValue65 == recoveredValue94 ? 0 : 1);
                                 if (recoveredValue95 >= 0) {
                                    int recoveredValue96 = recoveredValue66 + (1);
                                    double recoveredValue97 = (double)(recoveredValue65);
                                    int recoveredValue98 = (int)(recoveredValue96);
                                    int recoveredValue99 = (int)(recoveredValue96);
                                    recoveredValue65 = recoveredValue97;
                                    recoveredValue66 = recoveredValue98;
                                    recoveredValue67 = recoveredValue99;
                                    continue looprecoveredValue68;
                                 } else {
                                    double recoveredValue100 = recoveredValue94;
                                    int recoveredValue101 = recoveredValue66 + (1);
                                    double recoveredValue102 = (double)(recoveredValue100);
                                    int recoveredValue103 = (int)(recoveredValue101);
                                    int recoveredValue104 = (int)(recoveredValue101);
                                    recoveredValue65 = recoveredValue102;
                                    recoveredValue66 = recoveredValue103;
                                    recoveredValue67 = recoveredValue104;
                                    continue looprecoveredValue68;
                                 }
                              }
                           } else {
                              int recoveredValue105 = recoveredValue66 + (1);
                              double recoveredValue106 = (double)(recoveredValue65);
                              int recoveredValue107 = (int)(recoveredValue105);
                              int recoveredValue108 = (int)(recoveredValue105);
                              recoveredValue65 = recoveredValue106;
                              recoveredValue66 = recoveredValue107;
                              recoveredValue67 = recoveredValue108;
                              continue looprecoveredValue68;
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue109 = recoveredValue3 + (1);
                  double recoveredValue110 = (double)(recoveredValue2);
                  int recoveredValue111 = (int)(recoveredValue109);
                  int recoveredValue112 = (int)(recoveredValue109);
                  recoveredValue2 = recoveredValue110;
                  recoveredValue3 = recoveredValue111;
                  recoveredValue4 = recoveredValue112;
                  continue looprecoveredValue5;
               }
            }
         }
      }
   }

   private static boolean spr_u06E9__u2109_(com.spire.presentation.packages.sprxaa arg0, com.spire.presentation.packages.sprsuja arg1, com.spire.presentation.packages.sprqrba arg2, com.spire.presentation.packages.sprloba arg3, double arg4, int arg5) {
      double recoveredValue0 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u2516__u2026_();
      double recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.packages.sprqrba)(arg2)).spr_u2590__u00A7_();
      float recoveredValue3 = (float)(recoveredValue2);
      float recoveredValue4 = (recoveredValue3 / 100.0F);
      float recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprugba recoveredValue6 = ((com.spire.presentation.packages.sprqrba)(arg2)).spr_u233E__u00B6_();
      com.spire.presentation.packages.sprugba recoveredValue7 = recoveredValue6;
      boolean recoveredValue8 = ((com.spire.presentation.packages.sprqrba)(arg2)).spr_u2514__u00B6_();
      boolean recoveredValue9 = recoveredValue8;
      int recoveredValue10 = (recoveredValue1 > 0.0D ? 1 : recoveredValue1 == 0.0D ? 0 : -1);
      if (recoveredValue10 != 0) {
         if ((recoveredValue9 ? 1 : 0) == 0) {
            int recoveredValue11 = (recoveredValue1 < 0.0D ? -1 : recoveredValue1 == 0.0D ? 0 : 1);
            if (recoveredValue11 >= 0) {
               double recoveredValue12 = 0.0D;
               com.spire.presentation.packages.sprugba recoveredValue13 = com.spire.presentation.packages.sprugba.spr_u2026_;
               if (((java.lang.Object)(recoveredValue7)) != ((java.lang.Object)(recoveredValue13))) {
                  int recoveredValue14 = (2 * arg5);
                  double recoveredValue15 = (double)(recoveredValue14);
                  double recoveredValue16 = (recoveredValue15 / arg4);
                  double recoveredValue17 = recoveredValue16;
                  double recoveredValue18 = (recoveredValue1 * recoveredValue17);
                  double recoveredValue19 = (recoveredValue18 / 2.0D);
                  double recoveredValue20 = recoveredValue19;
                  double recoveredValue21 = (double)(recoveredValue5);
                  double recoveredValue22 = (recoveredValue19 * recoveredValue21);
                  double recoveredValue23 = recoveredValue22;
                  com.spire.presentation.packages.sprgeja recoveredValue41 = new com.spire.presentation.packages.sprgeja((float)((((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_()) - ((float)(recoveredValue23))))), (float)((((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_()) - ((float)(recoveredValue23))))), (float)(((float)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)(((2.0F * ((float)(recoveredValue23)))))))))))), (float)(((float)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)(((2.0F * ((float)(recoveredValue23)))))))))))));
                  com.spire.presentation.packages.sprgeja recoveredValue42 = recoveredValue41;
                  com.spire.presentation.packages.sprdrja recoveredValue44 = new com.spire.presentation.packages.sprdrja();
                  com.spire.presentation.packages.sprdrja recoveredValue45 = recoveredValue44;
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue45)).spr_u258B__u2515_((com.spire.presentation.packages.sprgeja)(recoveredValue42));
                  com.spire.presentation.packages.sprwoba recoveredValue46 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2103_();
                  com.spire.presentation.packages.sprpbba recoveredValue47 = ((com.spire.presentation.packages.sprwoba)(recoveredValue46)).spr_u2584__u00B6_();
                  com.spire.presentation.packages.sprpbba recoveredValue48 = com.spire.presentation.packages.sprpbba.spr_u00B6_;
                  if (((java.lang.Object)(recoveredValue47)) == ((java.lang.Object)(recoveredValue48))) {
                     com.spire.presentation.packages.sprsnba recoveredValue49 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                     ((com.spire.presentation.packages.sprsnba)(recoveredValue49)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue45));
                     return ((1 & 1) != 0);
                  } else {
                     double recoveredValue50 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u2516__u2026_();
                     int recoveredValue51 = (recoveredValue50 > 0.0D ? 1 : recoveredValue50 == 0.0D ? 0 : -1);
                     if (recoveredValue51 <= 0) {
                        com.spire.presentation.packages.sprpgja recoveredValue54 = new com.spire.presentation.packages.sprpgja((com.spire.presentation.packages.sprmqja)((com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_())));
                        ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u258E__u2122_((com.spire.presentation.packages.spricja)(recoveredValue54), (com.spire.presentation.packages.sprgeja)(recoveredValue42));
                        com.spire.presentation.packages.sprsnba recoveredValue55 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                        ((com.spire.presentation.packages.sprsnba)(recoveredValue55)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue45));
                        return ((1 & 1) != 0);
                     } else {
                        com.spire.presentation.drawing.EffectDag recoveredValue56 = ((com.spire.presentation.packages.sprqrba)(arg2)).spr_u201D_;
                        if (recoveredValue56 == null) {
                           com.spire.presentation.packages.sprwoba recoveredValue57 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2103_();
                           ((com.spire.presentation.packages.sprwoba)(recoveredValue57)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue45));
                           com.spire.presentation.packages.sprsnba recoveredValue58 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                           ((com.spire.presentation.packages.sprsnba)(recoveredValue58)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue45));
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.drawing.EffectDag recoveredValue59 = ((com.spire.presentation.packages.sprqrba)(arg2)).spr_u201D_;
                           com.spire.presentation.drawing.OuterShadowEffect recoveredValue60 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue59)).getOuterShadowEffect();
                           if (recoveredValue60 == null) {
                              com.spire.presentation.packages.sprwoba recoveredValue61 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2103_();
                              ((com.spire.presentation.packages.sprwoba)(recoveredValue61)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue45));
                              com.spire.presentation.packages.sprsnba recoveredValue62 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                              ((com.spire.presentation.packages.sprsnba)(recoveredValue62)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue45));
                              return ((1 & 1) != 0);
                           } else {
                              com.spire.presentation.drawing.EffectDag recoveredValue63 = ((com.spire.presentation.packages.sprqrba)(arg2)).spr_u201D_;
                              com.spire.presentation.packages.sprouba.spr_u2156__u2103_((com.spire.presentation.drawing.EffectDag)(recoveredValue63), (com.spire.presentation.packages.sprgeja)(recoveredValue42), (com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprdrja)(recoveredValue45));
                              com.spire.presentation.packages.sprwoba recoveredValue64 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2103_();
                              ((com.spire.presentation.packages.sprwoba)(recoveredValue64)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue45));
                              com.spire.presentation.packages.sprsnba recoveredValue65 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                              ((com.spire.presentation.packages.sprsnba)(recoveredValue65)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue45));
                              return ((1 & 1) != 0);
                           }
                        }
                     }
                  }
               } else {
                  double recoveredValue66 = (double)(arg5);
                  double recoveredValue67 = java.lang.Math.pow((double)(recoveredValue66), (double)(2.0D));
                  double recoveredValue68 = (3.141592653589793D * recoveredValue67);
                  double recoveredValue69 = (recoveredValue68 / arg4);
                  double recoveredValue70 = recoveredValue69;
                  double recoveredValue71 = (recoveredValue1 * recoveredValue70);
                  double recoveredValue72 = (recoveredValue71 / 3.141592653589793D);
                  double recoveredValue73 = java.lang.Math.sqrt((double)(recoveredValue72));
                  double recoveredValue74 = recoveredValue73;
                  double recoveredValue75 = (double)(recoveredValue5);
                  double recoveredValue76 = (recoveredValue73 * recoveredValue75);
                  double recoveredValue77 = recoveredValue76;
                  com.spire.presentation.packages.sprgeja recoveredValue95 = new com.spire.presentation.packages.sprgeja((float)((((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_()) - ((float)(recoveredValue77))))), (float)((((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_()) - ((float)(recoveredValue77))))), (float)(((float)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)(((2.0F * ((float)(recoveredValue77)))))))))))), (float)(((float)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)(((2.0F * ((float)(recoveredValue77)))))))))))));
                  com.spire.presentation.packages.sprgeja recoveredValue96 = recoveredValue95;
                  com.spire.presentation.packages.sprdrja recoveredValue98 = new com.spire.presentation.packages.sprdrja();
                  com.spire.presentation.packages.sprdrja recoveredValue99 = recoveredValue98;
                  ((com.spire.presentation.packages.sprdrja)(recoveredValue99)).spr_u258B__u2515_((com.spire.presentation.packages.sprgeja)(recoveredValue96));
                  com.spire.presentation.packages.sprwoba recoveredValue100 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2103_();
                  com.spire.presentation.packages.sprpbba recoveredValue101 = ((com.spire.presentation.packages.sprwoba)(recoveredValue100)).spr_u2584__u00B6_();
                  com.spire.presentation.packages.sprpbba recoveredValue102 = com.spire.presentation.packages.sprpbba.spr_u00B6_;
                  if (((java.lang.Object)(recoveredValue101)) == ((java.lang.Object)(recoveredValue102))) {
                     com.spire.presentation.packages.sprsnba recoveredValue103 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                     ((com.spire.presentation.packages.sprsnba)(recoveredValue103)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue99));
                     return ((1 & 1) != 0);
                  } else {
                     double recoveredValue104 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u2516__u2026_();
                     int recoveredValue105 = (recoveredValue104 > 0.0D ? 1 : recoveredValue104 == 0.0D ? 0 : -1);
                     if (recoveredValue105 <= 0) {
                        com.spire.presentation.packages.sprpgja recoveredValue108 = new com.spire.presentation.packages.sprpgja((com.spire.presentation.packages.sprmqja)((com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_())));
                        ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u258E__u2122_((com.spire.presentation.packages.spricja)(recoveredValue108), (com.spire.presentation.packages.sprgeja)(recoveredValue96));
                        com.spire.presentation.packages.sprsnba recoveredValue109 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                        ((com.spire.presentation.packages.sprsnba)(recoveredValue109)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue99));
                        return ((1 & 1) != 0);
                     } else {
                        com.spire.presentation.drawing.EffectDag recoveredValue110 = ((com.spire.presentation.packages.sprqrba)(arg2)).spr_u201D_;
                        if (recoveredValue110 == null) {
                           com.spire.presentation.packages.sprwoba recoveredValue111 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2103_();
                           ((com.spire.presentation.packages.sprwoba)(recoveredValue111)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue99));
                           com.spire.presentation.packages.sprsnba recoveredValue112 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                           ((com.spire.presentation.packages.sprsnba)(recoveredValue112)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue99));
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.drawing.EffectDag recoveredValue113 = ((com.spire.presentation.packages.sprqrba)(arg2)).spr_u201D_;
                           com.spire.presentation.drawing.OuterShadowEffect recoveredValue114 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue113)).getOuterShadowEffect();
                           if (recoveredValue114 == null) {
                              com.spire.presentation.packages.sprwoba recoveredValue115 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2103_();
                              ((com.spire.presentation.packages.sprwoba)(recoveredValue115)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue99));
                              com.spire.presentation.packages.sprsnba recoveredValue116 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                              ((com.spire.presentation.packages.sprsnba)(recoveredValue116)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue99));
                              return ((1 & 1) != 0);
                           } else {
                              com.spire.presentation.drawing.EffectDag recoveredValue117 = ((com.spire.presentation.packages.sprqrba)(arg2)).spr_u201D_;
                              com.spire.presentation.packages.sprouba.spr_u2156__u2103_((com.spire.presentation.drawing.EffectDag)(recoveredValue117), (com.spire.presentation.packages.sprgeja)(recoveredValue96), (com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprdrja)(recoveredValue99));
                              com.spire.presentation.packages.sprwoba recoveredValue118 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2103_();
                              ((com.spire.presentation.packages.sprwoba)(recoveredValue118)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue99));
                              com.spire.presentation.packages.sprsnba recoveredValue119 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                              ((com.spire.presentation.packages.sprsnba)(recoveredValue119)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue99));
                              return ((1 & 1) != 0);
                           }
                        }
                     }
                  }
               }
            } else {
               return ((0 & 1) != 0);
            }
         } else {
            double recoveredValue120 = java.lang.Math.abs((double)(recoveredValue1));
            double recoveredValue121 = recoveredValue120;
            double recoveredValue122 = 0.0D;
            com.spire.presentation.packages.sprugba recoveredValue123 = com.spire.presentation.packages.sprugba.spr_u2026_;
            if (((java.lang.Object)(recoveredValue7)) != ((java.lang.Object)(recoveredValue123))) {
               int recoveredValue124 = (2 * arg5);
               double recoveredValue125 = (double)(recoveredValue124);
               double recoveredValue126 = (recoveredValue125 / arg4);
               double recoveredValue127 = recoveredValue126;
               double recoveredValue128 = (recoveredValue121 * recoveredValue127);
               double recoveredValue129 = (recoveredValue128 / 2.0D);
               double recoveredValue130 = recoveredValue129;
               double recoveredValue131 = (double)(recoveredValue5);
               double recoveredValue132 = (recoveredValue129 * recoveredValue131);
               double recoveredValue133 = recoveredValue132;
               com.spire.presentation.packages.sprgeja recoveredValue151 = new com.spire.presentation.packages.sprgeja((float)((((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_()) - ((float)(recoveredValue133))))), (float)((((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_()) - ((float)(recoveredValue133))))), (float)(((float)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)(((2.0F * ((float)(recoveredValue133)))))))))))), (float)(((float)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)(((2.0F * ((float)(recoveredValue133)))))))))))));
               com.spire.presentation.packages.sprgeja recoveredValue152 = recoveredValue151;
               com.spire.presentation.packages.sprdrja recoveredValue154 = new com.spire.presentation.packages.sprdrja();
               com.spire.presentation.packages.sprdrja recoveredValue155 = recoveredValue154;
               ((com.spire.presentation.packages.sprdrja)(recoveredValue155)).spr_u258B__u2515_((com.spire.presentation.packages.sprgeja)(recoveredValue152));
               com.spire.presentation.packages.sprwoba recoveredValue156 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2103_();
               com.spire.presentation.packages.sprpbba recoveredValue157 = ((com.spire.presentation.packages.sprwoba)(recoveredValue156)).spr_u2584__u00B6_();
               com.spire.presentation.packages.sprpbba recoveredValue158 = com.spire.presentation.packages.sprpbba.spr_u00B6_;
               if (((java.lang.Object)(recoveredValue157)) == ((java.lang.Object)(recoveredValue158))) {
                  com.spire.presentation.packages.sprsnba recoveredValue159 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                  ((com.spire.presentation.packages.sprsnba)(recoveredValue159)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue155));
                  return ((1 & 1) != 0);
               } else {
                  double recoveredValue160 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u2516__u2026_();
                  int recoveredValue161 = (recoveredValue160 > 0.0D ? 1 : recoveredValue160 == 0.0D ? 0 : -1);
                  if (recoveredValue161 <= 0) {
                     com.spire.presentation.packages.sprpgja recoveredValue164 = new com.spire.presentation.packages.sprpgja((com.spire.presentation.packages.sprmqja)((com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_())));
                     ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u258E__u2122_((com.spire.presentation.packages.spricja)(recoveredValue164), (com.spire.presentation.packages.sprgeja)(recoveredValue152));
                     com.spire.presentation.packages.sprsnba recoveredValue165 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                     ((com.spire.presentation.packages.sprsnba)(recoveredValue165)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue155));
                     return ((1 & 1) != 0);
                  } else {
                     com.spire.presentation.drawing.EffectDag recoveredValue166 = ((com.spire.presentation.packages.sprqrba)(arg2)).spr_u201D_;
                     if (recoveredValue166 == null) {
                        com.spire.presentation.packages.sprwoba recoveredValue167 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2103_();
                        ((com.spire.presentation.packages.sprwoba)(recoveredValue167)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue155));
                        com.spire.presentation.packages.sprsnba recoveredValue168 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                        ((com.spire.presentation.packages.sprsnba)(recoveredValue168)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue155));
                        return ((1 & 1) != 0);
                     } else {
                        com.spire.presentation.drawing.EffectDag recoveredValue169 = ((com.spire.presentation.packages.sprqrba)(arg2)).spr_u201D_;
                        com.spire.presentation.drawing.OuterShadowEffect recoveredValue170 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue169)).getOuterShadowEffect();
                        if (recoveredValue170 == null) {
                           com.spire.presentation.packages.sprwoba recoveredValue171 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2103_();
                           ((com.spire.presentation.packages.sprwoba)(recoveredValue171)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue155));
                           com.spire.presentation.packages.sprsnba recoveredValue172 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                           ((com.spire.presentation.packages.sprsnba)(recoveredValue172)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue155));
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.drawing.EffectDag recoveredValue173 = ((com.spire.presentation.packages.sprqrba)(arg2)).spr_u201D_;
                           com.spire.presentation.packages.sprouba.spr_u2156__u2103_((com.spire.presentation.drawing.EffectDag)(recoveredValue173), (com.spire.presentation.packages.sprgeja)(recoveredValue152), (com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprdrja)(recoveredValue155));
                           com.spire.presentation.packages.sprwoba recoveredValue174 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2103_();
                           ((com.spire.presentation.packages.sprwoba)(recoveredValue174)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue155));
                           com.spire.presentation.packages.sprsnba recoveredValue175 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                           ((com.spire.presentation.packages.sprsnba)(recoveredValue175)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue155));
                           return ((1 & 1) != 0);
                        }
                     }
                  }
               }
            } else {
               double recoveredValue176 = (double)(arg5);
               double recoveredValue177 = java.lang.Math.pow((double)(recoveredValue176), (double)(2.0D));
               double recoveredValue178 = (3.141592653589793D * recoveredValue177);
               double recoveredValue179 = (recoveredValue178 / arg4);
               double recoveredValue180 = recoveredValue179;
               double recoveredValue181 = (recoveredValue121 * recoveredValue180);
               double recoveredValue182 = (recoveredValue181 / 3.141592653589793D);
               double recoveredValue183 = java.lang.Math.sqrt((double)(recoveredValue182));
               double recoveredValue184 = recoveredValue183;
               double recoveredValue185 = (double)(recoveredValue5);
               double recoveredValue186 = (recoveredValue183 * recoveredValue185);
               double recoveredValue187 = recoveredValue186;
               com.spire.presentation.packages.sprgeja recoveredValue205 = new com.spire.presentation.packages.sprgeja((float)((((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u2546__uFEFF__u2014_()) - ((float)(recoveredValue187))))), (float)((((((com.spire.presentation.packages.sprsuja)(arg1)).spr_u3181_()) - ((float)(recoveredValue187))))), (float)(((float)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)(((2.0F * ((float)(recoveredValue187)))))))))))), (float)(((float)((com.spire.presentation.packages.sprtkba.spr_uFE34__u322B__u20E1_((double)(((double)(((2.0F * ((float)(recoveredValue187)))))))))))));
               com.spire.presentation.packages.sprgeja recoveredValue206 = recoveredValue205;
               com.spire.presentation.packages.sprdrja recoveredValue208 = new com.spire.presentation.packages.sprdrja();
               com.spire.presentation.packages.sprdrja recoveredValue209 = recoveredValue208;
               ((com.spire.presentation.packages.sprdrja)(recoveredValue209)).spr_u258B__u2515_((com.spire.presentation.packages.sprgeja)(recoveredValue206));
               com.spire.presentation.packages.sprwoba recoveredValue210 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2103_();
               com.spire.presentation.packages.sprpbba recoveredValue211 = ((com.spire.presentation.packages.sprwoba)(recoveredValue210)).spr_u2584__u00B6_();
               com.spire.presentation.packages.sprpbba recoveredValue212 = com.spire.presentation.packages.sprpbba.spr_u00B6_;
               if (((java.lang.Object)(recoveredValue211)) == ((java.lang.Object)(recoveredValue212))) {
                  com.spire.presentation.packages.sprsnba recoveredValue213 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                  ((com.spire.presentation.packages.sprsnba)(recoveredValue213)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue209));
                  return ((1 & 1) != 0);
               } else {
                  double recoveredValue214 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u2516__u2026_();
                  int recoveredValue215 = (recoveredValue214 > 0.0D ? 1 : recoveredValue214 == 0.0D ? 0 : -1);
                  if (recoveredValue215 <= 0) {
                     com.spire.presentation.packages.sprpgja recoveredValue218 = new com.spire.presentation.packages.sprpgja((com.spire.presentation.packages.sprmqja)((com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_())));
                     ((com.spire.presentation.packages.sprxaa)(arg0)).spr_u258E__u2122_((com.spire.presentation.packages.spricja)(recoveredValue218), (com.spire.presentation.packages.sprgeja)(recoveredValue206));
                     com.spire.presentation.packages.sprsnba recoveredValue219 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                     ((com.spire.presentation.packages.sprsnba)(recoveredValue219)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue209));
                     return ((1 & 1) != 0);
                  } else {
                     com.spire.presentation.drawing.EffectDag recoveredValue220 = ((com.spire.presentation.packages.sprqrba)(arg2)).spr_u201D_;
                     if (recoveredValue220 == null) {
                        com.spire.presentation.packages.sprwoba recoveredValue221 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2103_();
                        ((com.spire.presentation.packages.sprwoba)(recoveredValue221)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue209));
                        com.spire.presentation.packages.sprsnba recoveredValue222 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                        ((com.spire.presentation.packages.sprsnba)(recoveredValue222)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue209));
                        return ((1 & 1) != 0);
                     } else {
                        com.spire.presentation.drawing.EffectDag recoveredValue223 = ((com.spire.presentation.packages.sprqrba)(arg2)).spr_u201D_;
                        com.spire.presentation.drawing.OuterShadowEffect recoveredValue224 = ((com.spire.presentation.drawing.EffectDag)(recoveredValue223)).getOuterShadowEffect();
                        if (recoveredValue224 == null) {
                           com.spire.presentation.packages.sprwoba recoveredValue225 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2103_();
                           ((com.spire.presentation.packages.sprwoba)(recoveredValue225)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue209));
                           com.spire.presentation.packages.sprsnba recoveredValue226 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                           ((com.spire.presentation.packages.sprsnba)(recoveredValue226)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue209));
                           return ((1 & 1) != 0);
                        } else {
                           com.spire.presentation.drawing.EffectDag recoveredValue227 = ((com.spire.presentation.packages.sprqrba)(arg2)).spr_u201D_;
                           com.spire.presentation.packages.sprouba.spr_u2156__u2103_((com.spire.presentation.drawing.EffectDag)(recoveredValue227), (com.spire.presentation.packages.sprgeja)(recoveredValue206), (com.spire.presentation.packages.sprxaa)(arg0), (com.spire.presentation.packages.sprdrja)(recoveredValue209));
                           com.spire.presentation.packages.sprwoba recoveredValue228 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2103_();
                           ((com.spire.presentation.packages.sprwoba)(recoveredValue228)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue209));
                           com.spire.presentation.packages.sprsnba recoveredValue229 = ((com.spire.presentation.packages.sprloba)(arg3)).spr_u251C__u2109_();
                           ((com.spire.presentation.packages.sprsnba)(recoveredValue229)).spr_u2023__u3004_((com.spire.presentation.packages.sprdrja)(recoveredValue209));
                           return ((1 & 1) != 0);
                        }
                     }
                  }
               }
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }

   private static void spr_u2557__u2103_(com.spire.presentation.packages.sprumba arg0, int arg1, double[] arg2, double[] arg3, double[] arg4, double[] arg5) {
      int recoveredValue0 = 0;
      int recoveredValue1 = 0;
      int recoveredValue2 = 0;
      int recoveredValue3 = (int)(recoveredValue0);
      int recoveredValue4 = (int)(recoveredValue1);
      int recoveredValue5 = (int)(recoveredValue2);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = ((com.spire.presentation.packages.sprumba)(arg0)).spr_u2593__u00AC_();
         if (recoveredValue6 >= recoveredValue8) {
            return;
         } else {
            com.spire.presentation.packages.sprqrba recoveredValue9 = ((com.spire.presentation.packages.sprumba)(arg0)).spr_u2519__u2109_((int)(recoveredValue5));
            com.spire.presentation.packages.sprvuba recoveredValue10 = ((com.spire.presentation.packages.sprqrba)(recoveredValue9)).spr_u2550__u2109_();
            com.spire.presentation.packages.sprvuba recoveredValue11 = recoveredValue10;
            int recoveredValue12 = 0;
            int recoveredValue13 = (int)(recoveredValue3);
            int recoveredValue14 = (int)(recoveredValue4);
            int recoveredValue15 = (int)(recoveredValue12);
            int recoveredValue16 = (int)(0);
            looprecoveredValue17: while (true) {
               if (recoveredValue16 >= arg1) {
                  int recoveredValue18 = recoveredValue5 + (1);
                  int recoveredValue19 = (int)(recoveredValue13);
                  int recoveredValue20 = (int)(recoveredValue14);
                  int recoveredValue21 = (int)(recoveredValue18);
                  int recoveredValue22 = (int)(recoveredValue18);
                  recoveredValue3 = recoveredValue19;
                  recoveredValue4 = recoveredValue20;
                  recoveredValue5 = recoveredValue21;
                  recoveredValue6 = recoveredValue22;
                  continue looprecoveredValue7;
               } else {
                  com.spire.presentation.packages.sprloba recoveredValue23 = ((com.spire.presentation.packages.sprvuba)(recoveredValue11)).spr_u258A__u2109_((int)(recoveredValue15));
                  com.spire.presentation.packages.sprloba recoveredValue24 = recoveredValue23;
                  int recoveredValue48;
                  joinrecoveredValue25: {
            if (recoveredValue23 == null) {
                     recoveredValue48 = (int)(recoveredValue13);
                     break joinrecoveredValue25;
                  } else {
                     boolean recoveredValue27 = ((com.spire.presentation.packages.sprloba)(recoveredValue24)).spr_u2586__u2026_();
                     if ((recoveredValue27 ? 1 : 0) != 0) {
                        recoveredValue48 = (int)(recoveredValue13);
                        break joinrecoveredValue25;
                     } else {
                        if (recoveredValue13 != 0) {
                           double recoveredValue29 = ((com.spire.presentation.packages.sprloba)(recoveredValue24)).spr_u222E__u2018_();
                           double recoveredValue30 = arg2[0];
                           int recoveredValue31 = (recoveredValue29 > recoveredValue30 ? 1 : recoveredValue29 == recoveredValue30 ? 0 : -1);
                           joinrecoveredValue32: {
                     if (recoveredValue31 <= 0) {
                              
                              break joinrecoveredValue32;
                           } else {
                              double recoveredValue34 = ((com.spire.presentation.packages.sprloba)(recoveredValue24)).spr_u222E__u2018_();
                              arg2[0] = recoveredValue34;
                              
                              break joinrecoveredValue32;
                           }
                           }
                           double recoveredValue36 = ((com.spire.presentation.packages.sprloba)(recoveredValue24)).spr_u222E__u2018_();
                           double recoveredValue37 = arg3[0];
                           int recoveredValue38 = (recoveredValue36 < recoveredValue37 ? -1 : recoveredValue36 == recoveredValue37 ? 0 : 1);
                           joinrecoveredValue39: {
                     if (recoveredValue38 >= 0) {
                              
                              break joinrecoveredValue39;
                           } else {
                              double recoveredValue41 = ((com.spire.presentation.packages.sprloba)(recoveredValue24)).spr_u222E__u2018_();
                              arg3[0] = recoveredValue41;
                              
                              break joinrecoveredValue39;
                           }
                           }
                           recoveredValue48 = (int)(recoveredValue13);
                           break joinrecoveredValue25;
                        } else {
                           double recoveredValue44 = ((com.spire.presentation.packages.sprloba)(recoveredValue24)).spr_u222E__u2018_();
                           arg2[0] = recoveredValue44;
                           double recoveredValue45 = arg2[0];
                           arg3[0] = recoveredValue45;
                           int recoveredValue46 = 1;
                           recoveredValue48 = (int)(recoveredValue46);
                           break joinrecoveredValue25;
                        }
                     }
                  }
                  }
                  int recoveredValue70;
                  joinrecoveredValue49: {
            if (recoveredValue24 == null) {
                     recoveredValue70 = (int)(recoveredValue14);
                     break joinrecoveredValue49;
                  } else {
                     boolean recoveredValue51 = ((com.spire.presentation.packages.sprloba)(recoveredValue24)).spr_u2476__u2026_();
                     if ((recoveredValue51 ? 1 : 0) != 0) {
                        recoveredValue70 = (int)(recoveredValue14);
                        break joinrecoveredValue49;
                     } else {
                        if (recoveredValue14 != 0) {
                           double recoveredValue53 = ((com.spire.presentation.packages.sprloba)(recoveredValue24)).spr_u215F__u2026_();
                           double recoveredValue54 = arg4[0];
                           int recoveredValue55 = (recoveredValue53 > recoveredValue54 ? 1 : recoveredValue53 == recoveredValue54 ? 0 : -1);
                           joinrecoveredValue56: {
                     if (recoveredValue55 <= 0) {
                              
                              break joinrecoveredValue56;
                           } else {
                              double recoveredValue58 = ((com.spire.presentation.packages.sprloba)(recoveredValue24)).spr_u215F__u2026_();
                              arg4[0] = recoveredValue58;
                              
                              break joinrecoveredValue56;
                           }
                           }
                           double recoveredValue60 = ((com.spire.presentation.packages.sprloba)(recoveredValue24)).spr_u215F__u2026_();
                           double recoveredValue61 = arg5[0];
                           int recoveredValue62 = (recoveredValue60 < recoveredValue61 ? -1 : recoveredValue60 == recoveredValue61 ? 0 : 1);
                           if (recoveredValue62 >= 0) {
                              recoveredValue70 = (int)(recoveredValue14);
                              break joinrecoveredValue49;
                           } else {
                              double recoveredValue64 = ((com.spire.presentation.packages.sprloba)(recoveredValue24)).spr_u215F__u2026_();
                              arg5[0] = recoveredValue64;
                              recoveredValue70 = (int)(recoveredValue14);
                              break joinrecoveredValue49;
                           }
                        } else {
                           double recoveredValue66 = ((com.spire.presentation.packages.sprloba)(recoveredValue24)).spr_u215F__u2026_();
                           arg4[0] = recoveredValue66;
                           double recoveredValue67 = arg4[0];
                           arg5[0] = recoveredValue67;
                           int recoveredValue68 = 1;
                           recoveredValue70 = (int)(recoveredValue68);
                           break joinrecoveredValue49;
                        }
                     }
                  }
                  }
                  int recoveredValue71 = recoveredValue15 + (1);
                  int recoveredValue72 = (int)(recoveredValue48);
                  int recoveredValue73 = (int)(recoveredValue70);
                  int recoveredValue74 = (int)(recoveredValue71);
                  int recoveredValue75 = (int)(recoveredValue71);
                  recoveredValue13 = recoveredValue72;
                  recoveredValue14 = recoveredValue73;
                  recoveredValue15 = recoveredValue74;
                  recoveredValue16 = recoveredValue75;
                  continue looprecoveredValue17;
               }
            }
         }
      }
   }


   public sprouba() {
      super();
      return;
   }
}
