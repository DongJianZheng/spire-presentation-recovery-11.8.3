package com.spire.presentation.packages;

public class sprmofa {
   public static sprkofa spr_u253E__u2019__uFEFF__u2014_/* $VF was: spr┾’﻿— */(sprvtfa sprvtfa) {
      return new sprkofa(
         (sprvtfa.spr_u2580__u2509_/* $VF was: spr▀┉ */() + sprvtfa.spr_u2109__u2513_/* $VF was: spr℉┓ */()) / 2.0F,
         (sprvtfa.spr_u250E__u250A_/* $VF was: spr┎┊ */() + sprvtfa.spr_u2518__u250A_/* $VF was: spr┘┊ */()) / 2.0F
      );
   }

   public static sprkofa spr_u252A__u201C__uFEFF__u2014_/* $VF was: spr┪“﻿— */(sprvtfa sprvtfa, double d0) {
      double d1 = sprvtfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0;
      double d2 = sprvtfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0;
      double d3 = spr_u2594__u2523_/* $VF was: spr▔┣ */(d0);
      return new sprkofa(
         spresca.spr_u25A9__u2157_/* $VF was: spr▩⅗ */(sprrgga.spr_u2513__u2042__uFEFF__u2014_/* $VF was: spr┓⁂﻿— */(d3) * d1, 14)
            + sprvtfa.spr_u2580__u2509_/* $VF was: spr▀┉ */()
            + sprvtfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0F,
         spresca.spr_u25A9__u2157_/* $VF was: spr▩⅗ */(sprrgga.spr_u2023__u203B__uFEFF__u2014_/* $VF was: spr‣※﻿— */(d3) * d2, 14)
            + sprvtfa.spr_u250E__u250A_/* $VF was: spr┎┊ */()
            + sprvtfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0F
      );
   }

      public static double spr_u222B__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprkofa arg0, com.spire.presentation.packages.sprkofa arg1, com.spire.presentation.packages.sprkofa arg2) {
      double recoveredValue0 = 0.0D;
      float recoveredValue1 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue2 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u2546__uFEFF__u2014_();
      int recoveredValue3 = (recoveredValue1 < recoveredValue2 ? -1 : recoveredValue1 == recoveredValue2 ? 0 : 1);
      if (recoveredValue3 >= 0) {
         com.spire.presentation.packages.sprkofa recoveredValue4 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u215C__u2530_();
         com.spire.presentation.packages.sprkofa recoveredValue5 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u215C__u2530_();
         double recoveredValue6 = com.spire.presentation.packages.sprmofa.spr_u21AE__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprkofa)(recoveredValue4), (com.spire.presentation.packages.sprkofa)(recoveredValue5));
         double recoveredValue7 = recoveredValue6;
         com.spire.presentation.packages.sprkofa recoveredValue8 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u215C__u2530_();
         com.spire.presentation.packages.sprkofa recoveredValue9 = ((com.spire.presentation.packages.sprkofa)(arg2)).spr_u215C__u2530_();
         double recoveredValue10 = com.spire.presentation.packages.sprmofa.spr_u21AE__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprkofa)(recoveredValue8), (com.spire.presentation.packages.sprkofa)(recoveredValue9));
         double recoveredValue11 = recoveredValue10;
         int recoveredValue12 = (recoveredValue7 > 0.0D ? 1 : recoveredValue7 == 0.0D ? 0 : -1);
         if (recoveredValue12 <= 0) {
            return (double)(recoveredValue0);
         } else {
            int recoveredValue13 = (recoveredValue11 > 0.0D ? 1 : recoveredValue11 == 0.0D ? 0 : -1);
            if (recoveredValue13 <= 0) {
               return (double)(recoveredValue0);
            } else {
               float recoveredValue14 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u3181_();
               float recoveredValue15 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u3181_();
               float recoveredValue16 = (recoveredValue14 - recoveredValue15);
               double recoveredValue17 = (double)(recoveredValue16);
               double recoveredValue18 = (recoveredValue17 / recoveredValue7);
               double recoveredValue19 = com.spire.presentation.packages.sprrgga.spr_u215D__u2042__uFEFF__u2014_((double)(recoveredValue18));
               double recoveredValue20 = recoveredValue19;
               float recoveredValue21 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u2546__uFEFF__u2014_();
               float recoveredValue22 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u2546__uFEFF__u2014_();
               int recoveredValue23 = (recoveredValue21 < recoveredValue22 ? -1 : recoveredValue21 == recoveredValue22 ? 0 : 1);
               if (recoveredValue23 >= 0) {
                  return (double)(recoveredValue20);
               } else {
                  double recoveredValue24 = (3.141592653589793D - recoveredValue20);
                  double recoveredValue25 = recoveredValue24;
                  return (double)(recoveredValue25);
               }
            }
         }
      } else {
         float recoveredValue26 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u3181_();
         float recoveredValue27 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u3181_();
         int recoveredValue28 = (recoveredValue26 > recoveredValue27 ? 1 : recoveredValue26 == recoveredValue27 ? 0 : -1);
         if (recoveredValue28 == 0) {
            return (double)(recoveredValue0);
         } else {
            com.spire.presentation.packages.sprkofa recoveredValue29 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u215C__u2530_();
            com.spire.presentation.packages.sprkofa recoveredValue30 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u215C__u2530_();
            double recoveredValue31 = com.spire.presentation.packages.sprmofa.spr_u21AE__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprkofa)(recoveredValue29), (com.spire.presentation.packages.sprkofa)(recoveredValue30));
            double recoveredValue32 = recoveredValue31;
            com.spire.presentation.packages.sprkofa recoveredValue33 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u215C__u2530_();
            com.spire.presentation.packages.sprkofa recoveredValue34 = ((com.spire.presentation.packages.sprkofa)(arg2)).spr_u215C__u2530_();
            double recoveredValue35 = com.spire.presentation.packages.sprmofa.spr_u21AE__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprkofa)(recoveredValue33), (com.spire.presentation.packages.sprkofa)(recoveredValue34));
            double recoveredValue36 = recoveredValue35;
            int recoveredValue37 = (recoveredValue32 > 0.0D ? 1 : recoveredValue32 == 0.0D ? 0 : -1);
            if (recoveredValue37 <= 0) {
               return (double)(recoveredValue0);
            } else {
               int recoveredValue38 = (recoveredValue36 > 0.0D ? 1 : recoveredValue36 == 0.0D ? 0 : -1);
               if (recoveredValue38 <= 0) {
                  return (double)(recoveredValue0);
               } else {
                  float recoveredValue39 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u3181_();
                  float recoveredValue40 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u3181_();
                  float recoveredValue41 = (recoveredValue39 - recoveredValue40);
                  double recoveredValue42 = (double)(recoveredValue41);
                  double recoveredValue43 = (recoveredValue42 / recoveredValue32);
                  double recoveredValue44 = com.spire.presentation.packages.sprrgga.spr_u215D__u2042__uFEFF__u2014_((double)(recoveredValue43));
                  double recoveredValue45 = recoveredValue44;
                  float recoveredValue46 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue47 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u2546__uFEFF__u2014_();
                  int recoveredValue48 = (recoveredValue46 < recoveredValue47 ? -1 : recoveredValue46 == recoveredValue47 ? 0 : 1);
                  if (recoveredValue48 >= 0) {
                     return (double)(recoveredValue45);
                  } else {
                     double recoveredValue49 = (3.141592653589793D - recoveredValue45);
                     double recoveredValue50 = recoveredValue49;
                     return (double)(recoveredValue50);
                  }
               }
            }
         }
      }
   }


   public static sprvtfa spr_u25D1__u201C__uFEFF__u2014_/* $VF was: spr◑“﻿— */(sprkofa[] asprkofa) {
      if (asprkofa == null) {
         throw new sprkyja("points");
      }

      if (asprkofa.length == 0) {
         return sprvtfa.spr_u2518__u25A0_/* $VF was: spr┘■ */();
      }

      float f = Float.MAX_VALUE;
      float f1 = -Float.MAX_VALUE;
      float f2 = Float.MAX_VALUE;
      float f3 = -Float.MAX_VALUE;
      sprkofa[] asprkofa1 = asprkofa;
      int i = asprkofa.length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         sprkofa sprkofa;
         if ((sprkofa = asprkofa1[j]).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < f) {
            f = sprkofa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         }

         if (sprkofa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() > f1) {
            f1 = sprkofa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         }

         if (sprkofa.spr_u3181_() > f3) {
            f3 = sprkofa.spr_u3181_();
         }

         if (sprkofa.spr_u3181_() < f2) {
            f2 = sprkofa.spr_u3181_();
         }
      }

      return sprvtfa.spr_u257F__u2019__uFEFF__u2014_/* $VF was: spr╿’﻿— */(f, f2, f1, f3);
   }

   public static sprkrfa spr_u322E__u20DE__u2019__uFEFF__u2014_/* $VF was: spr㈮⃞’﻿— */(sprcrfa sprcrfa) {
      return new sprkrfa(
         (sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */() + sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */()) / 2,
         (sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */() + sprcrfa.spr_u2518__u250A_/* $VF was: spr┘┊ */()) / 2
      );
   }

      public static com.spire.presentation.packages.sprcrfa spr_u322D__u20DF__u2019__uFEFF__u2014_(com.spire.presentation.packages.sprkrfa arg0, com.spire.presentation.packages.sprkrfa arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprkrfa)(arg0)).spr_u2546__uFEFF__u2014_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprkrfa)(arg1)).spr_u2546__uFEFF__u2014_();
      int recoveredValue2 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue0), (int)(recoveredValue1));
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = ((com.spire.presentation.packages.sprkrfa)(arg0)).spr_u3181_();
      int recoveredValue5 = ((com.spire.presentation.packages.sprkrfa)(arg1)).spr_u3181_();
      int recoveredValue6 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue4), (int)(recoveredValue5));
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = ((com.spire.presentation.packages.sprkrfa)(arg0)).spr_u2546__uFEFF__u2014_();
      int recoveredValue9 = ((com.spire.presentation.packages.sprkrfa)(arg1)).spr_u2546__uFEFF__u2014_();
      int recoveredValue10 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue8), (int)(recoveredValue9));
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = ((com.spire.presentation.packages.sprkrfa)(arg0)).spr_u3181_();
      int recoveredValue13 = ((com.spire.presentation.packages.sprkrfa)(arg1)).spr_u3181_();
      int recoveredValue14 = com.spire.presentation.packages.sprrgga.spr_u2042__u2022_((int)(recoveredValue12), (int)(recoveredValue13));
      int recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprcrfa recoveredValue16 = com.spire.presentation.packages.sprcrfa.spr_u215D__u2019__uFEFF__u2014_((int)(recoveredValue3), (int)(recoveredValue7), (int)(recoveredValue11), (int)(recoveredValue15));
      return (com.spire.presentation.packages.sprcrfa)(recoveredValue16);
   }


   public static sprvtfa spr_u2538__u201C__uFEFF__u2014_/* $VF was: spr┸“﻿— */(sprvtfa[] asprvtfa) {
      if (asprvtfa == null) {
         throw new sprkyja(sprtmca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004)\u00158\u0017\"\u0011 \u0013?"));
      }

      sprvtfa sprvtfax = sprvtfa.spr_u2518__u25A0_/* $VF was: spr┘■ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */();
      sprvtfa[] asprvtfa1 = asprvtfa;
      int i = asprvtfa.length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         sprvtfa sprvtfax__local106_18;
         if (!(sprvtfax__local106_18 = asprvtfa1[j]).spr_u250A__u2013_/* $VF was: spr┊– */()) {
            if (sprvtfax__local106_18.spr_u250A__u2013_/* $VF was: spr┊– */()) {
               sprvtfax__local106_18.spr_u252C__u201C__uFEFF__u2014_/* $VF was: spr┬“﻿— */(sprvtfax__local106_18);
            } else {
               sprvtfa.spr_uFE34__u201C__uFEFF__u2014_/* $VF was: spr︴“﻿— */(sprvtfax__local106_18.spr_u215C__u2530_/* $VF was: spr⅜┰ */(), sprvtfax__local106_18.spr_u215C__u2530_/* $VF was: spr⅜┰ */())
                  .spr_u252C__u201C__uFEFF__u2014_/* $VF was: spr┬“﻿— */(sprvtfax__local106_18);
            }
         }
      }

      return sprvtfax;
   }

      public static com.spire.presentation.packages.sprkrfa spr_u2550__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprkrfa arg0, com.spire.presentation.packages.sprkrfa arg1) {
      com.spire.presentation.packages.sprkrfa recoveredValue9 = new com.spire.presentation.packages.sprkrfa((int)((((((((com.spire.presentation.packages.sprkrfa)(arg0)).spr_u2546__uFEFF__u2014_()) + (((com.spire.presentation.packages.sprkrfa)(arg1)).spr_u2546__uFEFF__u2014_()))) / 2))), (int)((((((((com.spire.presentation.packages.sprkrfa)(arg0)).spr_u3181_()) + (((com.spire.presentation.packages.sprkrfa)(arg1)).spr_u3181_()))) / 2))));
      return (com.spire.presentation.packages.sprkrfa)(recoveredValue9);
   }


      public static double spr_u21AE__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprkofa arg0, com.spire.presentation.packages.sprkofa arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue2 = (recoveredValue0 - recoveredValue1);
      double recoveredValue3 = (double)(recoveredValue2);
      double recoveredValue4 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue3), (double)(2.0D));
      float recoveredValue5 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u3181_();
      float recoveredValue6 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u3181_();
      float recoveredValue7 = (recoveredValue5 - recoveredValue6);
      double recoveredValue8 = (double)(recoveredValue7);
      double recoveredValue9 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(recoveredValue8), (double)(2.0D));
      double recoveredValue10 = (recoveredValue4 + recoveredValue9);
      double recoveredValue11 = com.spire.presentation.packages.sprrgga.spr_u3004__u252D_((double)(recoveredValue10));
      return (double)(recoveredValue11);
   }


      public static com.spire.presentation.packages.sprkofa spr_u2511__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprkofa arg0, com.spire.presentation.packages.sprkofa arg1, com.spire.presentation.packages.sprkofa arg2, double arg3) {
      com.spire.presentation.packages.sprkofa recoveredValue0 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u215C__u2530_();
      com.spire.presentation.packages.sprkofa recoveredValue1 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u215C__u2530_();
      double recoveredValue2 = com.spire.presentation.packages.sprmofa.spr_u21AE__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprkofa)(recoveredValue0), (com.spire.presentation.packages.sprkofa)(recoveredValue1));
      double recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprkofa recoveredValue4 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u215C__u2530_();
      com.spire.presentation.packages.sprkofa recoveredValue5 = ((com.spire.presentation.packages.sprkofa)(arg2)).spr_u215C__u2530_();
      double recoveredValue6 = com.spire.presentation.packages.sprmofa.spr_u21AE__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprkofa)(recoveredValue4), (com.spire.presentation.packages.sprkofa)(recoveredValue5));
      double recoveredValue7 = recoveredValue6;
      double recoveredValue8 = (recoveredValue3 / 2.0D);
      double recoveredValue9 = recoveredValue8;
      double recoveredValue10 = (recoveredValue7 / 2.0D);
      double recoveredValue11 = recoveredValue10;
      com.spire.presentation.packages.sprkofa recoveredValue12 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u215C__u2530_();
      com.spire.presentation.packages.sprkofa recoveredValue13 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u215C__u2530_();
      double recoveredValue14 = com.spire.presentation.packages.sprmofa.spr_u215B__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprkofa)(recoveredValue12), (com.spire.presentation.packages.sprkofa)(recoveredValue13), (double)(recoveredValue3), (double)(recoveredValue7));
      double recoveredValue15 = recoveredValue14;
      double recoveredValue16 = com.spire.presentation.packages.sprmofa.spr_u2594__u2523_((double)(arg3));
      double recoveredValue17 = (recoveredValue16 + recoveredValue15);
      double recoveredValue18 = recoveredValue17;
      com.spire.presentation.packages.sprkofa recoveredValue19 = ((com.spire.presentation.packages.sprkofa)(arg2)).spr_u215C__u2530_();
      com.spire.presentation.packages.sprkofa recoveredValue20 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u215C__u2530_();
      com.spire.presentation.packages.sprkofa recoveredValue21 = com.spire.presentation.packages.sprmofa.spr_u2521__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprkofa)(recoveredValue19), (com.spire.presentation.packages.sprkofa)(recoveredValue20));
      com.spire.presentation.packages.sprkofa recoveredValue22 = ((com.spire.presentation.packages.sprkofa)(recoveredValue21)).spr_u215C__u2530_();
      com.spire.presentation.packages.sprkofa recoveredValue23 = recoveredValue22;
      com.spire.presentation.packages.sprkofa recoveredValue39 = new com.spire.presentation.packages.sprkofa((float)((com.spire.presentation.packages.spresca.spr_u25A9__u2157_((java.lang.Object)((java.lang.Double.valueOf((double)((((((com.spire.presentation.packages.sprrgga.spr_u2513__u2042__uFEFF__u2014_((double)(recoveredValue18))) * recoveredValue9)) + ((double)((((com.spire.presentation.packages.sprkofa)(recoveredValue23)).spr_u2546__uFEFF__u2014_()))))))))), (int)(14)))), (float)((com.spire.presentation.packages.spresca.spr_u25A9__u2157_((java.lang.Object)((java.lang.Double.valueOf((double)((((((com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(recoveredValue18))) * recoveredValue11)) + ((double)((((com.spire.presentation.packages.sprkofa)(recoveredValue23)).spr_u3181_()))))))))), (int)(14)))));
      return (com.spire.presentation.packages.sprkofa)(recoveredValue39);
   }


   public static long spr_u2590__u201C__uFEFF__u2014_/* $VF was: spr▐“﻿— */(long i) {
      long j = i;
      long k;
      if (spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(k = 4L - spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(i, 10) % 4L, 10), 10) != 4L) {
         j = spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(j, 10) + spresca.spr_u250C__u2158_/* $VF was: spr┌⅘ */(k, 10), 10);
      }

      return j;
   }

      public static com.spire.presentation.packages.sprvtfa spr_u2541__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprkofa arg0, com.spire.presentation.packages.sprkofa arg1) {
      float recoveredValue0 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue1 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue2 = com.spire.presentation.packages.sprrgga.spr_u2042__u2042__uFEFF__u2014_((float)(recoveredValue0), (float)(recoveredValue1));
      float recoveredValue3 = recoveredValue2;
      float recoveredValue4 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u3181_();
      float recoveredValue5 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u3181_();
      float recoveredValue6 = com.spire.presentation.packages.sprrgga.spr_u2042__u2042__uFEFF__u2014_((float)(recoveredValue4), (float)(recoveredValue5));
      float recoveredValue7 = recoveredValue6;
      float recoveredValue8 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue9 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u2546__uFEFF__u2014_();
      float recoveredValue10 = com.spire.presentation.packages.sprrgga.spr_u2019__u203B__uFEFF__u2014_((float)(recoveredValue8), (float)(recoveredValue9));
      float recoveredValue11 = recoveredValue10;
      float recoveredValue12 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u3181_();
      float recoveredValue13 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u3181_();
      float recoveredValue14 = com.spire.presentation.packages.sprrgga.spr_u2019__u203B__uFEFF__u2014_((float)(recoveredValue12), (float)(recoveredValue13));
      float recoveredValue15 = recoveredValue14;
      com.spire.presentation.packages.sprvtfa recoveredValue16 = com.spire.presentation.packages.sprvtfa.spr_u257F__u2019__uFEFF__u2014_((float)(recoveredValue3), (float)(recoveredValue7), (float)(recoveredValue11), (float)(recoveredValue15));
      return (com.spire.presentation.packages.sprvtfa)(recoveredValue16);
   }


   public static double spr_u258B__u2523_/* $VF was: spr▋┣ */(double d0) {
      return (180.0 / Math.PI) * d0;
   }

   public static double spr_u2594__u2523_/* $VF was: spr▔┣ */(double d0) {
      return (Math.PI / 180.0) * d0;
   }

      public static com.spire.presentation.packages.sprkofa spr_u2521__u201C__uFEFF__u2014_(com.spire.presentation.packages.sprkofa arg0, com.spire.presentation.packages.sprkofa arg1) {
      com.spire.presentation.packages.sprkofa recoveredValue9 = new com.spire.presentation.packages.sprkofa((float)((((((((com.spire.presentation.packages.sprkofa)(arg0)).spr_u2546__uFEFF__u2014_()) + (((com.spire.presentation.packages.sprkofa)(arg1)).spr_u2546__uFEFF__u2014_()))) / 2.0F))), (float)((((((((com.spire.presentation.packages.sprkofa)(arg0)).spr_u3181_()) + (((com.spire.presentation.packages.sprkofa)(arg1)).spr_u3181_()))) / 2.0F))));
      return (com.spire.presentation.packages.sprkofa)(recoveredValue9);
   }


   public static sprcrfa spr_u2042__u201C__uFEFF__u2014_/* $VF was: spr⁂“﻿— */(sprkrfa[] asprkrfa) {
      if (asprkrfa == null) {
         throw new sprkyja("points");
      }

      if (asprkrfa.length == 0) {
         return sprcrfa.spr_u2518__u25A0_/* $VF was: spr┘■ */();
      }

      int i = Integer.MAX_VALUE;
      int j = Integer.MIN_VALUE;
      int k = Integer.MAX_VALUE;
      int l = Integer.MIN_VALUE;
      sprkrfa[] asprkrfa1 = asprkrfa;
      int i1 = asprkrfa.length;

      int j1;
      for (int k1 = j1 = 0; k1 < i1; k1 = ++j1) {
         sprkrfa sprkrfa;
         if ((sprkrfa = asprkrfa1[j1]).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < i) {
            i = sprkrfa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         }

         if (sprkrfa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() > j) {
            j = sprkrfa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         }

         if (sprkrfa.spr_u3181_() > l) {
            l = sprkrfa.spr_u3181_();
         }

         if (sprkrfa.spr_u3181_() < k) {
            k = sprkrfa.spr_u3181_();
         }
      }

      return sprcrfa.spr_u215D__u2019__uFEFF__u2014_/* $VF was: spr⅝’﻿— */(i, k, j, l);
   }

   public static sprkofa spr_u25D0__u201C__uFEFF__u2014_/* $VF was: spr◐“﻿— */(sprkofa[] asprkofa) {
      if (asprkofa == null) {
         throw new sprkyja("points");
      }

      if (asprkofa.length <= 0) {
         return sprkofa.spr_u2518__u25A0_/* $VF was: spr┘■ */();
      }

      float f = 0.0F;
      float f1 = 0.0F;
      sprkofa[] asprkofa1 = asprkofa;
      int i = asprkofa.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         sprkofa sprkofa = asprkofa1[j];
         f += sprkofa.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         j++;
         f1 += sprkofa.spr_u3181_();
      }

      return new sprkofa(f / asprkofa.length, f1 / asprkofa.length);
   }

   private static double spr_u215B__u2019__uFEFF__u2014_(com.spire.presentation.packages.sprkofa arg0, com.spire.presentation.packages.sprkofa arg1, double arg2, double arg3) {
      double recoveredValue0 = 0.0D;
      float recoveredValue1 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u2546__uFEFF__u2014_();
      float recoveredValue2 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u2546__uFEFF__u2014_();
      int recoveredValue3 = (recoveredValue1 < recoveredValue2 ? -1 : recoveredValue1 == recoveredValue2 ? 0 : 1);
      if (recoveredValue3 >= 0) {
         int recoveredValue4 = (arg2 > 0.0D ? 1 : arg2 == 0.0D ? 0 : -1);
         if (recoveredValue4 <= 0) {
            return (double)(recoveredValue0);
         } else {
            int recoveredValue5 = (arg3 > 0.0D ? 1 : arg3 == 0.0D ? 0 : -1);
            if (recoveredValue5 <= 0) {
               return (double)(recoveredValue0);
            } else {
               float recoveredValue6 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u3181_();
               float recoveredValue7 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u3181_();
               float recoveredValue8 = (recoveredValue6 - recoveredValue7);
               double recoveredValue9 = (double)(recoveredValue8);
               double recoveredValue10 = (recoveredValue9 / arg2);
               double recoveredValue11 = com.spire.presentation.packages.sprrgga.spr_u215D__u2042__uFEFF__u2014_((double)(recoveredValue10));
               double recoveredValue12 = recoveredValue11;
               float recoveredValue13 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u2546__uFEFF__u2014_();
               float recoveredValue14 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u2546__uFEFF__u2014_();
               int recoveredValue15 = (recoveredValue13 < recoveredValue14 ? -1 : recoveredValue13 == recoveredValue14 ? 0 : 1);
               if (recoveredValue15 >= 0) {
                  return (double)(recoveredValue12);
               } else {
                  double recoveredValue16 = (3.141592653589793D - recoveredValue12);
                  double recoveredValue17 = recoveredValue16;
                  return (double)(recoveredValue17);
               }
            }
         }
      } else {
         float recoveredValue18 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u3181_();
         float recoveredValue19 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u3181_();
         int recoveredValue20 = (recoveredValue18 > recoveredValue19 ? 1 : recoveredValue18 == recoveredValue19 ? 0 : -1);
         if (recoveredValue20 == 0) {
            return (double)(recoveredValue0);
         } else {
            int recoveredValue21 = (arg2 > 0.0D ? 1 : arg2 == 0.0D ? 0 : -1);
            if (recoveredValue21 <= 0) {
               return (double)(recoveredValue0);
            } else {
               int recoveredValue22 = (arg3 > 0.0D ? 1 : arg3 == 0.0D ? 0 : -1);
               if (recoveredValue22 <= 0) {
                  return (double)(recoveredValue0);
               } else {
                  float recoveredValue23 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u3181_();
                  float recoveredValue24 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u3181_();
                  float recoveredValue25 = (recoveredValue23 - recoveredValue24);
                  double recoveredValue26 = (double)(recoveredValue25);
                  double recoveredValue27 = (recoveredValue26 / arg2);
                  double recoveredValue28 = com.spire.presentation.packages.sprrgga.spr_u215D__u2042__uFEFF__u2014_((double)(recoveredValue27));
                  double recoveredValue29 = recoveredValue28;
                  float recoveredValue30 = ((com.spire.presentation.packages.sprkofa)(arg1)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue31 = ((com.spire.presentation.packages.sprkofa)(arg0)).spr_u2546__uFEFF__u2014_();
                  int recoveredValue32 = (recoveredValue30 < recoveredValue31 ? -1 : recoveredValue30 == recoveredValue31 ? 0 : 1);
                  if (recoveredValue32 >= 0) {
                     return (double)(recoveredValue29);
                  } else {
                     double recoveredValue33 = (3.141592653589793D - recoveredValue29);
                     double recoveredValue34 = recoveredValue33;
                     return (double)(recoveredValue34);
                  }
               }
            }
         }
      }
   }
}
