package com.spire.presentation.packages;

public class sprbpfa extends sprklfa {
   private final float spr_u201D_;
   private final int spr_u2031_;

   @Override
   public void spr_u25A0__u2018_/* $VF was: spr■‘ */(sprcrfa sprcrfa, int[] aint, sprkrfa sprkrfa, sprkrfa sprkrfa2) {
      int i = this.spr_u2536__u201C__uFEFF__u2014_/* $VF was: spr┶“﻿— */();
      int j = this.spr_u253F__u201C__uFEFF__u2014_/* $VF was: spr┿“﻿— */();
      int k = sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int l = sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      int[] aint1 = this.spr_u2020__u250D_/* $VF was: spr†┍ */();
      byte[] abyte = this.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
      int[] aint2 = spr_u2593__u201C__uFEFF__u2014_/* $VF was: spr▓“﻿— */(sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      int i1 = i / 2;
      int j1 = j / 2;
      int k1 = k / 2;
      int l1 = l / 2;
      double d0 = sprrgga.spr_u2023__u203B__uFEFF__u2014_/* $VF was: spr‣※﻿— */(-this.spr_u201D_);
      double d1 = sprrgga.spr_u2513__u2042__uFEFF__u2014_/* $VF was: spr┓⁂﻿— */(-this.spr_u201D_);
      if (aint1 != null) {
         int i2 = 0;

         int j2;
         for (int l8 = j2 = 0; l8 < j; l8 = ++j2) {
            int k2 = j2 - j1;

            int l2;
            for (int k7 = l2 = 0; k7 < i; k7 = ++l2) {
               int i3 = l2 - i1;
               int j3 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d1 * i3 - d0 * k2 + k1), 14);
               int k3 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0 * i3 + d1 * k2 + l1), 14);
               if (j3 >= 0 && j3 < k && k3 >= 0 && k3 < l) {
                  aint1[i2++] = aint[aint2[k3] + j3];
               } else {
                  aint1[i2++] = this.spr_u2031_;
               }
            }
         }
      } else if (abyte != null) {
         int j4 = 0;
         byte[] abyte1 = sprwofa.spr_uFEFF__u2014__u201D__uFEFF__u2014_/* $VF was: spr﻿—”﻿— */(this.spr_u2031_);

         int l4;
         for (int l7 = l4 = 0; l7 < j; l7 = ++l4) {
            int j5 = l4 - j1;

            int l5;
            for (int i8 = l5 = 0; i8 < i; i8 = ++l5) {
               int j6 = l5 - i1;
               int l6 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d1 * j6 - d0 * j5 + k1), 14);
               int l3 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0 * j6 + d1 * j5 + l1), 14);
               if (l6 >= 0 && l6 < k && l3 >= 0 && l3 < l) {
                  int i4;
                  sprwofa.spr_u2243__u201D__uFEFF__u2014_/* $VF was: spr≃”﻿— */(i4 = aint[aint2[l3] + l6], abyte, j4 << 2);
               } else {
                  sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), j4 << 2, 4);
               }

               j4++;
            }
         }
      } else {
         int k4 = 0;
         byte[] abyte2 = sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */(this.spr_u2031_);

         int i5;
         for (int j8 = i5 = 0; j8 < j; j8 = ++i5) {
            int k5 = i5 - j1;

            int i6;
            for (int k8 = i6 = 0; k8 < i; k8 = ++i6) {
               int k6 = i6 - i1;
               int i7 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d1 * k6 - d0 * k5 + k1), 14);
               int j7 = spresca.spr_u232E__u2158_/* $VF was: spr⌮⅘ */(sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0 * k6 + d1 * k5 + l1), 14);
               byte[] abyte3;
               sprbpfa sprbpfa;
               if (i7 >= 0 && i7 < k && j7 >= 0 && j7 < l) {
                  abyte3 = sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */(aint[aint2[j7] + i7]);
                  sprbpfa = this;
               } else {
                  abyte3 = abyte2;
                  sprbpfa = this;
               }

               sprbpfa.spr_u2120__u00AC__uFEFF__u2014_/* $VF was: spr℠¬﻿— */().spr_u2509__u2502_/* $VF was: spr┉│ */(k4 << 2, 0);
               sprvsea sprvsea = this.spr_u2120__u00AC__uFEFF__u2014_/* $VF was: spr℠¬﻿— */();
               k4++;
               sprvsea.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte3, 0, 4);
            }
         }
      }
   }

   public static float spr_u25CF__u201C__uFEFF__u2014_/* $VF was: spr●“﻿— */(float f) {
      if (f < 0.0F) {
         while ((f += 360.0F) < 0.0F) {
         }

         return f;
      } else {
         float f1 = f;

         while (f1 >= 360.0F) {
            f1 = f -= 360.0F;
         }

         return f;
      }
   }

   public static com.spire.presentation.packages.sprbpfa spr_u2103__u2019__uFEFF__u2014_(int arg0, int arg1, float arg2, boolean arg3, int arg4) {
      if ((arg3 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprbpfa recoveredValue2 = new com.spire.presentation.packages.sprbpfa((int)(arg0), (int)(arg1), (double)(((double)(arg2))), (int)(arg4));
         return (com.spire.presentation.packages.sprbpfa)(recoveredValue2);
      } else {
         com.spire.presentation.packages.sprbufa recoveredValue3 = com.spire.presentation.packages.sprbpfa.spr_u257D__u2019__uFEFF__u2014_((int)(arg0), (int)(arg1), (float)(arg2));
         com.spire.presentation.packages.sprbufa recoveredValue4 = ((com.spire.presentation.packages.sprbufa)(recoveredValue3)).spr_u215C__u2530_();
         com.spire.presentation.packages.sprbufa recoveredValue5 = recoveredValue4;
         com.spire.presentation.packages.sprbpfa recoveredValue10 = new com.spire.presentation.packages.sprbpfa((int)((((com.spire.presentation.packages.sprbufa)(recoveredValue5)).spr_u222B__u00AC_())), (int)((((com.spire.presentation.packages.sprbufa)(recoveredValue5)).spr_u2525__uFEFF__u2014_())), (double)(((double)(arg2))), (int)(arg4));
         return (com.spire.presentation.packages.sprbpfa)(recoveredValue10);
      }
   }

   private static com.spire.presentation.packages.sprbufa spr_u257D__u2019__uFEFF__u2014_(int arg0, int arg1, float arg2) {
      float recoveredValue0 = com.spire.presentation.packages.sprbpfa.spr_u257C__u2019__uFEFF__u2014_((float)(arg2));
      double recoveredValue1 = (double)(recoveredValue0);
      double recoveredValue2 = (recoveredValue1 * 3.141592653589793D);
      double recoveredValue3 = (recoveredValue2 / 180.0D);
      java.lang.Double recoveredValue4 = java.lang.Double.valueOf((double)(recoveredValue3));
      float recoveredValue5 = com.spire.presentation.packages.spresca.spr_u25A9__u2157_((java.lang.Object)(recoveredValue4), (int)(14));
      float recoveredValue6 = recoveredValue5;
      double recoveredValue7 = (double)(arg0);
      double recoveredValue8 = (double)(recoveredValue6);
      double recoveredValue9 = com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(recoveredValue8));
      double recoveredValue10 = (recoveredValue7 * recoveredValue9);
      double recoveredValue11 = (double)(arg1);
      double recoveredValue12 = (double)(recoveredValue6);
      double recoveredValue13 = com.spire.presentation.packages.sprrgga.spr_u2513__u2042__uFEFF__u2014_((double)(recoveredValue12));
      double recoveredValue14 = (recoveredValue11 * recoveredValue13);
      double recoveredValue15 = (recoveredValue10 + recoveredValue14);
      double recoveredValue16 = com.spire.presentation.packages.sprrgga.spr_u215F__u252D_((double)(recoveredValue15));
      java.lang.Double recoveredValue17 = java.lang.Double.valueOf((double)(recoveredValue16));
      int recoveredValue18 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue17), (int)(14));
      int recoveredValue19 = recoveredValue18;
      double recoveredValue20 = (double)(arg0);
      double recoveredValue21 = (double)(recoveredValue6);
      double recoveredValue22 = com.spire.presentation.packages.sprrgga.spr_u2513__u2042__uFEFF__u2014_((double)(recoveredValue21));
      double recoveredValue23 = (recoveredValue20 * recoveredValue22);
      double recoveredValue24 = (double)(arg1);
      double recoveredValue25 = (double)(recoveredValue6);
      double recoveredValue26 = com.spire.presentation.packages.sprrgga.spr_u2023__u203B__uFEFF__u2014_((double)(recoveredValue25));
      double recoveredValue27 = (recoveredValue24 * recoveredValue26);
      double recoveredValue28 = (recoveredValue23 + recoveredValue27);
      double recoveredValue29 = com.spire.presentation.packages.sprrgga.spr_u215F__u252D_((double)(recoveredValue28));
      java.lang.Double recoveredValue30 = java.lang.Double.valueOf((double)(recoveredValue29));
      int recoveredValue31 = com.spire.presentation.packages.spresca.spr_u232E__u2158_((java.lang.Object)(recoveredValue30), (int)(14));
      int recoveredValue32 = recoveredValue31;
      com.spire.presentation.packages.sprbufa recoveredValue34 = new com.spire.presentation.packages.sprbufa((int)(recoveredValue32), (int)(recoveredValue19));
      return (com.spire.presentation.packages.sprbufa)(recoveredValue34);
   }

   private static float spr_u257C__u2019__uFEFF__u2014_(float arg0) {
      int recoveredValue0 = (arg0 < 180.0F ? -1 : arg0 == 180.0F ? 0 : 1);
      if (recoveredValue0 > 0) {
         float recoveredValue1 = (360.0F - arg0);
         float recoveredValue2 = recoveredValue1;
         int recoveredValue3 = (recoveredValue1 > 90.0F ? 1 : recoveredValue1 == 90.0F ? 0 : -1);
         if (recoveredValue3 <= 0) {
            return (float)(recoveredValue2);
         } else {
            float recoveredValue4 = (180.0F - recoveredValue2);
            float recoveredValue5 = recoveredValue4;
            return (float)(recoveredValue5);
         }
      } else {
         float recoveredValue6 = arg0;
         int recoveredValue7 = (arg0 > 90.0F ? 1 : arg0 == 90.0F ? 0 : -1);
         if (recoveredValue7 <= 0) {
            return (float)(recoveredValue6);
         } else {
            float recoveredValue8 = (180.0F - recoveredValue6);
            float recoveredValue9 = recoveredValue8;
            return (float)(recoveredValue9);
         }
      }
   }


   private sprbpfa(int arg0, int arg1, double arg2, int arg3) {
      super((int)(arg0), (int)(arg1));
      double recoveredValue0 = (arg2 * 3.141592653589793D);
      double recoveredValue1 = (recoveredValue0 / 180.0D);
      java.lang.Double recoveredValue2 = java.lang.Double.valueOf((double)(recoveredValue1));
      float recoveredValue3 = com.spire.presentation.packages.spresca.spr_u25A9__u2157_((java.lang.Object)(recoveredValue2), (int)(14));
      this.spr_u201D_ = recoveredValue3;
      this.spr_u2031_ = arg3;
      return;
   }

   private static int[] spr_u2593__u201C__uFEFF__u2014_(int arg0, int arg1) {
      int[] recoveredValue0 = new int[arg1];
      int[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue2);
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = recoveredValue1.length;
         if (recoveredValue6 >= recoveredValue8) {
            return (int[])(recoveredValue1);
         } else {
            recoveredValue1[recoveredValue5] = recoveredValue4;
            int recoveredValue9 = recoveredValue5 + (1);
            int recoveredValue10 = (recoveredValue4 + arg0);
            int recoveredValue11 = recoveredValue10;
            int recoveredValue12 = (int)(recoveredValue11);
            int recoveredValue13 = (int)(recoveredValue9);
            int recoveredValue14 = (int)(recoveredValue9);
            recoveredValue4 = recoveredValue12;
            recoveredValue5 = recoveredValue13;
            recoveredValue6 = recoveredValue14;
            continue looprecoveredValue7;
         }
      }
   }
}
