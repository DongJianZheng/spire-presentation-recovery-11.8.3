package com.spire.presentation.packages;

import java.security.SecureRandom;

public final class sprqra {
   public static sprroa spr_u2554__u2021_/* $VF was: spr╔‡ */(sprjta sprjta, SecureRandom securerandom) {
      int i = sprjta.spr_u21AE__u2046_/* $VF was: spr↮⁆ */();
      sprjta sprjtax = null;
      boolean flag = false;

      sprjta sprjtaxx;
      sprjta sprjtaxxx;
      sprkqa sprkqa;
      boolean flag1;
      do {
         sprkqa = new sprkqa(i, securerandom);
         sprjtaxxx = (sprjtaxx = (sprjta)sprjta.spr_u2590__u2020_/* $VF was: spr▐† */(sprkqa)).spr_u2159__u2046_/* $VF was: spr⅙⁆ */();

         try {
            flag = true;
            sprjtax = (sprjta)sprjtaxxx.spr_u2586__u2021_/* $VF was: spr▆‡ */();
         } catch (ArithmeticException arithmeticexception) {
            flag1 = flag = false;
            continue;
         }

         flag1 = flag;
      } while (!flag1);

      sprjta sprjtaxxxx = ((sprjta)sprjtax.spr_u257F__u2046_/* $VF was: spr╿⁆ */(sprjtaxx)).spr_u257C__u2046_/* $VF was: spr╼⁆ */();
      return new sprroa(sprjtaxxx, sprjtaxxxx, sprkqa);
   }

   public static sprsma spr_u2583__u2021_/* $VF was: spr▃‡ */(sprsma sprsma, sprmpa sprmpa, sprxta sprxta, sprxta[] asprxta) {
      int i = 1 << sprmpa.spr_u2528_/* $VF was: spr┨ */();
      sprsma sprsmax = new sprsma(i);
      if (!sprsma.spr_u21AE_/* $VF was: spr↮ */()) {
         sprxta[] asprxta1;
         sprxta sprxtax = (asprxta1 = new sprxta(sprsma.spr_u2013__u2046_/* $VF was: spr–⁆ */(sprmpa))
               .spr_u2525__u2020_/* $VF was: spr┥† */(sprxta)
               .spr_u2242__u2020_/* $VF was: spr≂† */(1)
               .spr_u2591__u2020_/* $VF was: spr░† */(asprxta)
               .spr_u322C__u20DD__u2021_/* $VF was: spr㈬⃝‡ */(sprxta))[0]
            .spr_u2540__u2020_/* $VF was: spr╀† */(asprxta1[0]);
         sprxta sprxtaxx = asprxta1[1].spr_u2540__u2020_/* $VF was: spr╀† */(asprxta1[1]).spr_u2592__u2021_/* $VF was: spr▒‡ */(1);
         sprxta sprxtaxxx = sprxtax.spr_u2538__u2021_/* $VF was: spr┸‡ */(sprxtaxx);
         sprxta sprxtaxxxx = sprxtaxxx.spr_u2588__u2020_/* $VF was: spr█† */(sprmpa.spr_u232C__u2042_/* $VF was: spr⌬⁂ */(sprxtaxxx.spr_u233C__u2020_/* $VF was: spr⌼† */()));

         int j;
         for (int k = j = 0; k < i; k = ++j) {
            if (sprxtaxxxx.spr_u2589__u2021_/* $VF was: spr▉‡ */(j) == 0) {
               sprsmax.spr_u233A__u2046_/* $VF was: spr⌺⁆ */(j);
            }
         }
      }

      return sprsmax;
   }

   public static sprjta spr_u2521__u2020_/* $VF was: spr┡† */(sprmpa sprmpa, sprxta sprxta) {
      int i = sprmpa.spr_u2528_/* $VF was: spr┨ */();
      int j = 1 << i;
      int k;
      int[][] aint = new int[k = sprxta.spr_u2528_/* $VF was: spr┨ */()][j];
      int[][] aint1 = new int[k][j];

      int l;
      for (int l5 = l = 0; l5 < j; l5 = l) {
         int[] aint3 = aint1[0];
         int i6 = l;
         int j6 = sprmpa.spr_u232C__u2042_/* $VF was: spr⌬⁂ */(sprxta.spr_u2589__u2021_/* $VF was: spr▉‡ */(l));
         l++;
         aint3[i6] = j6;
      }

      int i1;
      for (int i3 = l = 1; i3 < k; i3 = ++l) {
         for (int j3 = i1 = 0; j3 < j; j3 = i1) {
            int[] aint4 = aint1[l];
            int[] aint6 = aint1[l - 1];
            int i5 = i1;
            int j5 = sprmpa.spr_u253E__u2046_/* $VF was: spr┾⁆ */(aint6[i1], i1);
            i1++;
            aint4[i5] = j5;
         }
      }

      for (int k3 = l = 0; k3 < k; k3 = ++l) {
         int j1;
         for (int l3 = i1 = 0; l3 < j; l3 = ++i1) {
            for (int i4 = j1 = 0; i4 <= l; i4 = j1) {
               int[] aint5 = aint[l];
               int k5 = sprmpa.spr_u257D__u2020_/* $VF was: spr╽† */(
                  aint[l][i1], sprmpa.spr_u253E__u2046_/* $VF was: spr┾⁆ */(aint1[j1][i1], sprxta.spr_u2243__u2020_/* $VF was: spr≃† */(k + j1 - l))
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

      return new sprjta(j, aint2);
   }
}
