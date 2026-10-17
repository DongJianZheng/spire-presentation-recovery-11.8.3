package com.spire.presentation.packages;

public final class sprubaa {
   public static void spr_u2242__u25A1_/* $VF was: spr≂□ */(sprlsz sprlsz, int[] aint, int i, int[] aint1) {
      sprlsz.spr_u2525__u25A0_/* $VF was: spr┥■ */();
      int j = aint.length;
      int k = 0;
      sprbuz[] asprbuz = sprlsz.spr_u2019_;

      int a;
      for (int k3 = a = 0; k3 < j; k3 = ++a) {
         if (aint[a] != 0) {
            int l3 = k;
            sprbuz sprbuzxxxx = sprlsz.spr_u2535__u25A0_/* $VF was: spr┵■ */(aint[a], a, null);
            k++;
            asprbuz[l3] = sprbuzxxxx;
         }
      }

      if (k != 0) {
         if (k == 1) {
            aint1[asprbuz[0].spr_u203C_] = 1;
         } else {
            sprbuz[] asprbuz3;
            sprbuz[] asprbuz4 = asprbuz3 = sprlsz.spr_u21A0_;
            System.arraycopy(asprbuz, 0, asprbuz3, 0, k);
            spr_u257F__u25A0_/* $VF was: spr╿■ */(asprbuz4, asprbuz, 0, k);
            sprbuz[] ax = sprlsz.spr_u2339_;
            sprbuz axx = sprlsz.spr_u2535__u25A0_/* $VF was: spr┵■ */(asprbuz[0].spr_u2031_, 1, null);
            sprbuz[] axxx = sprlsz.spr_u222C_;
            sprbuz sprbuzx = sprlsz.spr_u2535__u25A0_/* $VF was: spr┵■ */(asprbuz[1].spr_u2031_, 2, null);

            int i1;
            for (int i2 = i1 = 0; i2 < i; i2 = i1) {
               int l2 = i1;
               ax[i1] = axx;
               i1++;
               axxx[l2] = sprbuzx;
            }

            i1 = 2 * k - 4;

            int axxxx;
            for (int j2 = axxxx = 0; j2 < i1; j2 = axxxx) {
               int k1 = axxxx == i1 - 1 ? 1 : 0;
               axxxx++;
               spr_u2583__u25A1_/* $VF was: spr▃□ */(sprlsz, asprbuz, ax, axxx, k, i - 1, k1 != 0);
            }

            int l1;
            for (sprbuz sprbuzx__local51_25 = sprbuzx = axxx[i - 1]; sprbuzx__local51_25 != null; sprbuzx__local51_25 = sprbuzx__local51_25 = sprbuzx__local51_25.spr_u201D_) {
               for (int k2 = l1 = sprbuzx__local51_25.spr_u203C_ - 1; k2 >= 0; k2 = l1) {
                  int i3 = asprbuz[l1].spr_u203C_;
                  int j3 = aint1[asprbuz[l1].spr_u203C_] + 1;
                  l1--;
                  aint1[i3] = j3;
               }
            }
         }
      }
   }
    private static /* synthetic */ void spr_u2583__u25A1_(sprlsz cookie, sprbuz[] leaves, sprbuz[] list0, sprbuz[] list1, int numSymbols, int index, boolean last) {
        int a = list1[index].spr_u203C_;
        if (index == 0 && a >= numSymbols) {
            return;
        }
        int n = index;
        list0[n] = list1[n];
        if (index == 0) {
            list1[index] = cookie.spr_u2535__u25A0_(leaves[a].spr_u2031_, a + 1, null);
            return;
        }
        int a2 = list0[index - 1].spr_u2031_ + list1[index - 1].spr_u2031_;
        if (a < numSymbols && a2 > leaves[a].spr_u2031_) {
            list1[index] = cookie.spr_u2535__u25A0_(leaves[a].spr_u2031_, a + 1, list1[index].spr_u201D_);
            return;
        }
        list1[index] = cookie.spr_u2535__u25A0_(a2, a, list1[index - 1]);
        if (!last) {
            sprlsz sprlsz2 = cookie;
            sprubaa.spr_u2583__u25A1_(sprlsz2, leaves, list0, list1, numSymbols, index - 1, false);
            sprubaa.spr_u2583__u25A1_(sprlsz2, leaves, list0, list1, numSymbols, index - 1, false);
        }
    }

   private static void spr_u257F__u25A0_(com.spire.presentation.packages.sprbuz[] arg0, com.spire.presentation.packages.sprbuz[] arg1, int arg2, int arg3) {
      int recoveredValue0 = (arg3 - arg2);
      if (recoveredValue0 >= 7) {
         int recoveredValue1 = (arg2 + arg3);
         int recoveredValue2 = (recoveredValue1 >>> 1);
         int recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.sprubaa.spr_u257F__u25A0_((com.spire.presentation.packages.sprbuz[])(arg1), (com.spire.presentation.packages.sprbuz[])(arg0), (int)(arg2), (int)(recoveredValue3));
         com.spire.presentation.packages.sprubaa.spr_u257F__u25A0_((com.spire.presentation.packages.sprbuz[])(arg1), (com.spire.presentation.packages.sprbuz[])(arg0), (int)(recoveredValue3), (int)(arg3));
         int recoveredValue4 = arg2;
         int recoveredValue5 = arg2;
         int recoveredValue6 = recoveredValue3;
         int recoveredValue7 = (int)(recoveredValue4);
         int recoveredValue8 = (int)(recoveredValue5);
         int recoveredValue9 = (int)(recoveredValue6);
         int recoveredValue10 = (int)(recoveredValue4);
         looprecoveredValue11: while (true) {
            if (recoveredValue10 >= arg3) {
               return;
            } else {
               if (recoveredValue9 >= arg3) {
                  com.spire.presentation.packages.sprbuz recoveredValue12 = arg0[recoveredValue8];
                  int recoveredValue13 = recoveredValue8 + (1);
                  ((java.lang.Object[])(arg1))[recoveredValue7] = recoveredValue12;
                  int recoveredValue14 = recoveredValue7 + (1);
                  int recoveredValue15 = (int)(recoveredValue14);
                  int recoveredValue16 = (int)(recoveredValue13);
                  int recoveredValue17 = (int)(recoveredValue9);
                  int recoveredValue18 = (int)(recoveredValue14);
                  recoveredValue7 = recoveredValue15;
                  recoveredValue8 = recoveredValue16;
                  recoveredValue9 = recoveredValue17;
                  recoveredValue10 = recoveredValue18;
                  continue looprecoveredValue11;
               } else {
                  if (recoveredValue8 >= recoveredValue3) {
                     com.spire.presentation.packages.sprbuz recoveredValue19 = arg0[recoveredValue9];
                     int recoveredValue20 = recoveredValue9 + (1);
                     ((java.lang.Object[])(arg1))[recoveredValue7] = recoveredValue19;
                     int recoveredValue21 = recoveredValue7 + (1);
                     int recoveredValue22 = (int)(recoveredValue21);
                     int recoveredValue23 = (int)(recoveredValue8);
                     int recoveredValue24 = (int)(recoveredValue20);
                     int recoveredValue25 = (int)(recoveredValue21);
                     recoveredValue7 = recoveredValue22;
                     recoveredValue8 = recoveredValue23;
                     recoveredValue9 = recoveredValue24;
                     recoveredValue10 = recoveredValue25;
                     continue looprecoveredValue11;
                  } else {
                     com.spire.presentation.packages.sprbuz recoveredValue26 = arg0[recoveredValue8];
                     int recoveredValue27 = ((com.spire.presentation.packages.sprbuz)(recoveredValue26)).spr_u2031_;
                     com.spire.presentation.packages.sprbuz recoveredValue28 = arg0[recoveredValue9];
                     int recoveredValue29 = ((com.spire.presentation.packages.sprbuz)(recoveredValue28)).spr_u2031_;
                     if (recoveredValue27 > recoveredValue29) {
                        com.spire.presentation.packages.sprbuz recoveredValue30 = arg0[recoveredValue9];
                        int recoveredValue31 = recoveredValue9 + (1);
                        ((java.lang.Object[])(arg1))[recoveredValue7] = recoveredValue30;
                        int recoveredValue32 = recoveredValue7 + (1);
                        int recoveredValue33 = (int)(recoveredValue32);
                        int recoveredValue34 = (int)(recoveredValue8);
                        int recoveredValue35 = (int)(recoveredValue31);
                        int recoveredValue36 = (int)(recoveredValue32);
                        recoveredValue7 = recoveredValue33;
                        recoveredValue8 = recoveredValue34;
                        recoveredValue9 = recoveredValue35;
                        recoveredValue10 = recoveredValue36;
                        continue looprecoveredValue11;
                     } else {
                        com.spire.presentation.packages.sprbuz recoveredValue37 = arg0[recoveredValue8];
                        int recoveredValue38 = recoveredValue8 + (1);
                        ((java.lang.Object[])(arg1))[recoveredValue7] = recoveredValue37;
                        int recoveredValue39 = recoveredValue7 + (1);
                        int recoveredValue40 = (int)(recoveredValue39);
                        int recoveredValue41 = (int)(recoveredValue38);
                        int recoveredValue42 = (int)(recoveredValue9);
                        int recoveredValue43 = (int)(recoveredValue39);
                        recoveredValue7 = recoveredValue40;
                        recoveredValue8 = recoveredValue41;
                        recoveredValue9 = recoveredValue42;
                        recoveredValue10 = recoveredValue43;
                        continue looprecoveredValue11;
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue44 = (arg2 + 1);
         int recoveredValue45 = recoveredValue44;
         int recoveredValue46 = (int)(recoveredValue45);
         int recoveredValue47 = (int)(recoveredValue44);
         looprecoveredValue48: while (true) {
            if (recoveredValue47 >= arg3) {
               return;
            } else {
               int recoveredValue49 = recoveredValue46;
               int recoveredValue50 = (recoveredValue46 - 1);
               int recoveredValue51 = recoveredValue50;
               int recoveredValue52 = (int)(recoveredValue49);
               int recoveredValue53 = (int)(recoveredValue51);
               int recoveredValue54 = (int)(recoveredValue49);
               looprecoveredValue55: while (true) {
                  if (recoveredValue54 <= arg2) {
                     int recoveredValue56 = recoveredValue46 + (1);
                     int recoveredValue57 = (int)(recoveredValue56);
                     int recoveredValue58 = (int)(recoveredValue56);
                     recoveredValue46 = recoveredValue57;
                     recoveredValue47 = recoveredValue58;
                     continue looprecoveredValue48;
                  } else {
                     com.spire.presentation.packages.sprbuz recoveredValue59 = arg1[recoveredValue53];
                     int recoveredValue60 = ((com.spire.presentation.packages.sprbuz)(recoveredValue59)).spr_u2031_;
                     com.spire.presentation.packages.sprbuz recoveredValue61 = arg1[recoveredValue52];
                     int recoveredValue62 = ((com.spire.presentation.packages.sprbuz)(recoveredValue61)).spr_u2031_;
                     if (recoveredValue60 <= recoveredValue62) {
                        int recoveredValue63 = recoveredValue46 + (1);
                        int recoveredValue64 = (int)(recoveredValue63);
                        int recoveredValue65 = (int)(recoveredValue63);
                        recoveredValue46 = recoveredValue64;
                        recoveredValue47 = recoveredValue65;
                        continue looprecoveredValue48;
                     } else {
                        com.spire.presentation.packages.sprbuz recoveredValue66 = arg1[recoveredValue52];
                        com.spire.presentation.packages.sprbuz recoveredValue67 = recoveredValue66;
                        com.spire.presentation.packages.sprbuz recoveredValue68 = arg1[recoveredValue53];
                        ((java.lang.Object[])(arg1))[recoveredValue52] = recoveredValue68;
                        int recoveredValue69 = recoveredValue52 + (-1);
                        ((java.lang.Object[])(arg1))[recoveredValue53] = recoveredValue67;
                        int recoveredValue70 = recoveredValue53 + (-1);
                        int recoveredValue71 = (int)(recoveredValue69);
                        int recoveredValue72 = (int)(recoveredValue70);
                        int recoveredValue73 = (int)(recoveredValue69);
                        recoveredValue52 = recoveredValue71;
                        recoveredValue53 = recoveredValue72;
                        recoveredValue54 = recoveredValue73;
                        continue looprecoveredValue55;
                     }
                  }
               }
            }
         }
      }
   }
}
