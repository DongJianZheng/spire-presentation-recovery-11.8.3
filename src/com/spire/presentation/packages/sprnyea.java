package com.spire.presentation.packages;

import java.awt.Color;

public class sprnyea implements sprcca {
   private final sprbsea spr_u2122_;
   private final sprofea spr_u2021_;
   private final sprxpa spr_u2022_;
   private final long[] spr_u00AE_;
   private final int spr_u00A9_;
   private int spr_u2019_;
   private int spr_u00B6_;
   private final int spr_u201C_;
   private final sprhvea spr_u2018_;
   private int spr_u2020_ = Color.WHITE.getRGB();
   private final int spr_u2026_;
   private final int spr_u203C_;
   private final int spr_u201D_;
   private final sprhba spr_u2031_;

   public sprnyea(sprunea sprunea, sprbsea sprbsea, sprhba sprhba, sprcrfa sprcrfa) {
      this.spr_u201D_ = sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */();
      this.spr_u203C_ = sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */();
      this.spr_u2031_ = sprhba;
      this.spr_u2122_ = sprbsea;
      this.spr_u00AE_ = sprunea.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u201C__u00AE__uFEFF__u2014_/* $VF was: spr“®﻿— */();
      this.spr_u2018_ = new sprhvea(sprunea.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), this.spr_u00AE_.length, sprunea.spr_u252F__u00AE__uFEFF__u2014_/* $VF was: spr┯®﻿— */());
      int[][] aint = sprrtea.spr_uFEFF__u2014__u2122__uFEFF__u2014_/* $VF was: spr﻿—™﻿— */(sprunea.spr_u253E__u2508_/* $VF was: spr┾┈ */());
      this.spr_u2022_ = sprunea.spr_u2023__u2122__uFEFF__u2014_/* $VF was: spr‣™﻿— */(sprunea.spr_u253E__u2508_/* $VF was: spr┾┈ */(), aint, sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */());
      this.spr_u00A9_ = sprunea.spr_u253E__u2508_/* $VF was: spr┾┈ */().spr_u258F__u25A5_/* $VF was: spr▏▥ */();
      this.spr_u201C_ = (this.spr_u00A9_ * sprunea.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + 7) / 8;
      this.spr_u2021_ = sprunea.spr_u2120__u00AE__uFEFF__u2014_/* $VF was: spr℠®﻿— */(sprunea);
      this.spr_u2026_ = (this.spr_u00A9_ * sprunea.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - 1) / 8;
      if (this.spr_u2021_ != null && this.spr_u2021_.spr_u2534__u00AE__uFEFF__u2014_/* $VF was: spr┴®﻿— */() != 0) {
         this.spr_u2020_ = this.spr_u2021_.spr_u2587__u00A9__uFEFF__u2014_/* $VF was: spr▇©﻿— */();
      }
   }

   @Override
   public void spr_u2591__u2018_/* $VF was: spr░‘ */(sprcrfa sprcrfa) {
      int i = sprcrfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int j = sprcrfa.spr_u2580__u2509_/* $VF was: spr▀┉ */();
      int k = sprcrfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      int l = sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */();
      int i1 = sprcrfa.spr_u250E__u250A_/* $VF was: spr┎┊ */();
      int j1 = sprcrfa.spr_u2518__u250A_/* $VF was: spr┘┊ */();
      int k1 = i * k;
      if (sprunea.spr_u2587__uFE3B_/* $VF was: spr▇︻ */() > 0 && k1 > sprunea.spr_u2587__uFE3B_/* $VF was: spr▇︻ */()) {
         throw new sprxlia();
      }

      int l1 = 0;
      int[] aint = sprsmfa.spr_u2516__u201D__uFEFF__u2014_/* $VF was: spr┖”﻿— */(k1);
      if (this.spr_u2019_ == i1) {
         int[] aint7 = new int[1];
         boolean flag2 = true;
         aint7[0] = l1;
         int[] aint1 = aint7;
         this.spr_u2022_.spr_u25CF__u2018_/* $VF was: spr●‘ */(aint, aint1);
         l1 = aint7[0];
      }

      if (l1 < k1) {
         int k4 = this.spr_u00A9_ * (j + l1) / 8;
         int i2;
         int j2 = (i2 = (this.spr_u00A9_ * l - 1) / 8) - k4 + 1;
         int k2 = 0;
         if (i1 > 0) {
            k2 = this.spr_u2018_.spr_u2521__u2122__uFEFF__u2014_/* $VF was: spr┡™﻿— */(i1);
         }

         int l2 = i1;
         int l4 = l1;

         while (l4 < k1 && l2 < j1) {
            if (l2 == this.spr_u2018_.spr_u232C__u00A9_/* $VF was: spr⌬© */(k2 + 1) && this.spr_u203C_ == l) {
               k2++;
            }

            if (l2 < this.spr_u00B6_) {
               int[] aint6 = new int[1];
               boolean flag1 = true;
               aint6[0] = l1;
               int[] aint4 = aint6;
               this.spr_u258B__u2122__uFEFF__u2014_/* $VF was: spr▋™﻿— */(aint, i1, i, aint4);
               l2 = (l1 = aint6[0]) / i + i1;
               l4 = l1;
            } else {
               if (j == this.spr_u201D_) {
                  this.spr_u2022_.spr_u2023__u2019_/* $VF was: spr‣’ */(j, l2);
               }

               long i3 = this.spr_u00AE_[k2] & 4294967295L;
               long j3 = (l2 - this.spr_u2018_.spr_u232C__u00A9_/* $VF was: spr⌬© */(k2)) * this.spr_u201C_;
               long k3 = i3 + j3 + k4;
               int l3 = 1;
               if (k4 == 0 && i2 == this.spr_u2026_) {
                  l3 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u2018_.spr_u232C__u00A9_/* $VF was: spr⌬© */(k2 + 1) - l2, k);
               }

               long i4 = (l2 + l3 - i1) * i;
               long j4 = l3 * j2;
               sprorfa sprorfa = new sprorfa(this.spr_u2122_.spr_u25D1__u250D_/* $VF was: spr◑┍ */(), k3, j4);

               while (true) {
                  sprhtfa sprhtfa;
                  if ((sprhtfa = sprorfa.spr_u21C6__u201C__uFEFF__u2014_/* $VF was: spr⇆“﻿— */().spr_u215C__u2530_/* $VF was: spr⅜┰ */()).spr_u2031_ != 0) {
                     if (this.spr_u2021_ == null || this.spr_u2021_.spr_u2534__u00AE__uFEFF__u2014_/* $VF was: spr┴®﻿— */() == 0) {
                        String[] astring = new String[4];
                        boolean flag4 = true;
                        astring[0] = sprqry.spr_u2156__u201C_/* $VF was: spr⅖“ */("FLtC[HsBw`jFwUfL}K(\u0005TD{IwA2Q}\u0005v@qJv@2Qz@2L\u007fDu@2VfW{U2");
                        astring[1] = sprmija.spr_u2243_/* $VF was: spr≃ */(k2);
                        astring[2] = sprmrg.spr_u2156__u201C_/* $VF was: spr⅖“ */("f/\fj<n!c;5h");
                        astring[3] = sprhtfa.spr_u201D_;
                        throw new spreica(sprraia.spr_u2553__u222B__uFEFF__u2014_/* $VF was: spr╓∫﻿— */(astring));
                     }

                     this.spr_u00B6_ = this.spr_u2018_.spr_u232C__u00A9_/* $VF was: spr⌬© */(k2 + 1);
                     int[] aint8 = new int[1];
                     boolean flag3 = true;
                     aint8[0] = l1;
                     int[] aint3 = aint8;
                     this.spr_u258B__u2122__uFEFF__u2014_/* $VF was: spr▋™﻿— */(aint, i1, i, aint3);
                     l1 = aint3[0];
                     l4 = l2;
                     break;
                  }

                  int[] aint5 = new int[1];
                  boolean flag = true;
                  aint5[0] = l1;
                  int[] aint2 = aint5;
                  this.spr_u2022_.spr_u232E__u2019_/* $VF was: spr⌮’ */(sprhtfa.spr_u2026_, sprhtfa.spr_u203C_, aint, aint2);
                  if ((l1 = aint5[0]) >= i4) {
                     l4 = l2;
                     break;
                  }
               }

               l2 = l4 + l3;
               l4 = l1;
            }
         }
      }

      this.spr_u2019_ = i1;
      this.spr_u2031_
         .spr_u25A0__u2018_/* $VF was: spr■‘ */(
            sprcrfa.spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
            aint,
            sprcrfa.spr_u2528__u2502_/* $VF was: spr┨│ */().spr_u215C__u2530_/* $VF was: spr⅜┰ */(),
            new sprkrfa(sprcrfa.spr_u2109__u2513_/* $VF was: spr℉┓ */(), sprcrfa.spr_u2518__u250A_/* $VF was: spr┘┊ */())
         );
   }

   private void spr_u258B__u2122__uFEFF__u2014_(int[] arg0, int arg1, int arg2, int[] arg3) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprnyea)(this)).spr_u00B6_;
      int recoveredValue1 = (recoveredValue0 - arg1);
      int recoveredValue2 = (arg2 * recoveredValue1);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = arg0.length;
      int recoveredValue5 = arg3[0];
      int recoveredValue6 = (recoveredValue4 - recoveredValue5);
      int recoveredValue7 = arg3[0];
      int recoveredValue8 = (recoveredValue3 - recoveredValue7);
      int recoveredValue9 = com.spire.presentation.packages.sprrgga.spr_u2023__u2042__uFEFF__u2014_((int)(recoveredValue6), (int)(recoveredValue8));
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 0;
      int recoveredValue12 = (int)(recoveredValue11);
      int recoveredValue13 = (int)(0);
      looprecoveredValue14: while (true) {
         if (recoveredValue13 >= recoveredValue10) {
            return;
         } else {
            int recoveredValue15 = arg3[0];
            int recoveredValue16 = (recoveredValue15 + 1);
            arg3[0] = recoveredValue16;
            int recoveredValue17 = ((com.spire.presentation.packages.sprnyea)(this)).spr_u2020_;
            int recoveredValue18 = recoveredValue12 + (1);
            arg0[recoveredValue15] = recoveredValue17;
            int recoveredValue19 = (int)(recoveredValue18);
            int recoveredValue20 = (int)(recoveredValue18);
            recoveredValue12 = recoveredValue19;
            recoveredValue13 = recoveredValue20;
            continue looprecoveredValue14;
         }
      }
   }
}
