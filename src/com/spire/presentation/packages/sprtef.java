package com.spire.presentation.packages;

import java.security.SecureRandom;

public final class sprtef {
   public static sprmef spr_uFE34__u222E_/* $VF was: spr︴∮ */(spraye spraye, SecureRandom securerandom) {
      int i = spraye.spr_u21AE__u2046_/* $VF was: spr↮⁆ */();
      spraye sprayex = null;
      boolean flag = false;

      spraye sprayexx;
      spraye sprayexxx;
      sprwff sprwff;
      boolean flag1;
      do {
         sprwff = new sprwff(i, securerandom);
         sprayexxx = (sprayexx = (spraye)spraye.spr_u2578__u222D_/* $VF was: spr╸∭ */(sprwff)).spr_u2159__u2046_/* $VF was: spr⅙⁆ */();

         try {
            flag = true;
            sprayex = (spraye)sprayexxx.spr_u2586__u2021_/* $VF was: spr▆‡ */();
         } catch (ArithmeticException arithmeticexception) {
            flag1 = flag = false;
            continue;
         }

         flag1 = flag;
      } while (!flag1);

      spraye sprayexxxx = ((spraye)sprayex.spr_u215D__u222D_/* $VF was: spr⅝∭ */(sprayexx)).spr_u257C__u2046_/* $VF was: spr╼⁆ */();
      return new sprmef(sprayexxx, sprayexxxx, sprwff);
   }

   public static spraye spr_u258F__u222E_/* $VF was: spr▏∮ */(sprnhf sprnhf, spricf spricf) {
      int i = sprnhf.spr_u2528_/* $VF was: spr┨ */();
      int j = 1 << i;
      int k;
      int[][] aint = new int[k = spricf.spr_u2528_/* $VF was: spr┨ */()][j];
      int[][] aint1 = new int[k][j];

      int l;
      for (int l5 = l = 0; l5 < j; l5 = l) {
         int[] aint3 = aint1[0];
         int i6 = l;
         int j6 = sprnhf.spr_u232C__u2042_/* $VF was: spr⌬⁂ */(spricf.spr_u2589__u2021_/* $VF was: spr▉‡ */(l));
         l++;
         aint3[i6] = j6;
      }

      int i1;
      for (int i3 = l = 1; i3 < k; i3 = ++l) {
         for (int j3 = i1 = 0; j3 < j; j3 = i1) {
            int[] aint4 = aint1[l];
            int[] aint6 = aint1[l - 1];
            int i5 = i1;
            int j5 = sprnhf.spr_u253E__u2046_/* $VF was: spr┾⁆ */(aint6[i1], i1);
            i1++;
            aint4[i5] = j5;
         }
      }

      for (int k3 = l = 0; k3 < k; k3 = ++l) {
         int j1;
         for (int l3 = i1 = 0; l3 < j; l3 = ++i1) {
            for (int i4 = j1 = 0; i4 <= l; i4 = j1) {
               int[] aint5 = aint[l];
               int k5 = sprnhf.spr_u257D__u2020_/* $VF was: spr╽† */(
                  aint[l][i1], sprnhf.spr_u253E__u2046_/* $VF was: spr┾⁆ */(aint1[j1][i1], spricf.spr_u2243__u2020_/* $VF was: spr≃† */(k + j1 - l))
               );
               j1++;
               aint5[i1] = k5;
            }
         }
      }

      int[][] aint2 = new int[k * i][j + 31 >>> 5];

      for (int j4 = i1 = 0; j4 < j; j4 = ++i1) {
         int l2 = i1 >>> 5;
         int k1 = 1 << (i1 & 31);

         int l1;
         for (int k4 = l1 = 0; k4 < k; k4 = ++l1) {
            int i2 = aint[l1][i1];

            int j2;
            for (int l4 = j2 = 0; l4 < i; l4 = ++j2) {
               if ((i2 >>> j2 & 1) != 0) {
                  int k2 = (l1 + 1) * i - j2 - 1;
                  aint2[k2][l2] = aint2[k2][l2] ^ k1;
               }
            }
         }
      }

      return new spraye(j, aint2);
   }

   public static spradf spr_u253F__u222D_/* $VF was: spr┿∭ */(spradf spradf, sprnhf sprnhf, spricf spricf, spricf[] aspricf) {
      int i = 1 << sprnhf.spr_u2528_/* $VF was: spr┨ */();
      spradf spradfx = new spradf(i);
      if (!spradf.spr_u21AE_/* $VF was: spr↮ */()) {
         spricf[] aspricf1;
         spricf spricfx = (aspricf1 = new spricf(spradf.spr_u252B__u222D_/* $VF was: spr┫∭ */(sprnhf))
               .spr_u2594__u222D_/* $VF was: spr▔∭ */(spricf)
               .spr_u2242__u2020_/* $VF was: spr≂† */(1)
               .spr_u244A__u222E_/* $VF was: spr⑊∮ */(aspricf)
               .spr_u2586__u222E_/* $VF was: spr▆∮ */(spricf))[0]
            .spr_u25A9__u222D_/* $VF was: spr▩∭ */(aspricf1[0]);
         spricf spricfxx = aspricf1[1].spr_u25A9__u222D_/* $VF was: spr▩∭ */(aspricf1[1]).spr_u2592__u2021_/* $VF was: spr▒‡ */(1);
         spricf spricfxxx = spricfx.spr_u258D__u222D_/* $VF was: spr▍∭ */(spricfxx);
         spricf spricfxxxx = spricfxxx.spr_u2588__u2020_/* $VF was: spr█† */(sprnhf.spr_u232C__u2042_/* $VF was: spr⌬⁂ */(spricfxxx.spr_u233C__u2020_/* $VF was: spr⌼† */()));

         int j;
         for (int k = j = 0; k < i; k = ++j) {
            if (spricfxxxx.spr_u2589__u2021_/* $VF was: spr▉‡ */(j) == 0) {
               spradfx.spr_u233A__u2046_/* $VF was: spr⌺⁆ */(j);
            }
         }
      }

      return spradfx;
   }
}
