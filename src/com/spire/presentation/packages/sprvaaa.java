package com.spire.presentation.packages;

public final class sprvaaa {
   public static int spr_u2514__u25A1_/* $VF was: spr└□ */(sprlsz sprlsz, byte[] abyte, int i, int j) {
      sprjcaa a = sprlsz.spr_u233B_;
      a.spr_u2504_/* $VF was: spr┄ */();
      sprpuz.spr_u2578__u25A0_/* $VF was: spr╸■ */(sprlsz, null, abyte, i, j, a);
      int k = spr_u25A7__u25A0_/* $VF was: spr▧■ */(sprlsz, a.spr_u201D_, a.spr_u203C_, a.spr_u2031_);
      int l = i;
      char[] ax = a.spr_u203C_;
      char[] axx = a.spr_u201D_;
      int[] axxx = sprlsz.spr_u2042_;
      sprlsz.spr_u2042_[0] = l;
      int i1 = 0;

      int axxxx;
      for (int l1 = axxxx = 1; l1 <= k; l1 = axxxx) {
         int k1 = axxx[axxxx];

         for (l1 = i1; l1 < k1; l1 = i1) {
            l1 = l + (ax[i1] == 0 ? '\u0001' : axx[i1]);
            i1++;
            l = l1;
         }

         axxx[axxxx++] = l;
      }

      return k;
   }

   public static int spr_u25A7__u25A0_/* $VF was: spr▧■ */(sprlsz sprlsz, char[] achar, char[] achar1, int i) {
      int[] a = sprlsz.spr_u2042_;
      int[] ax = sprlsz.spr_u224C_;
      int[] aint2 = sprlsz.spr_u224C_;
      ax[a[0] = 0] = sprpuz.spr_u252E__u25A0_/* $VF was: spr┮■ */(sprlsz, achar, achar1, 0, i);
      a[1] = i;
      aint2[1] = -1;
      int axx = 1;
      sprlsz.getClass();
      byte axxx = 15;
      if (i < 10) {
         return axx;
      }

      int k = 0;
      int l = i;
      int i1 = 0;

      while (axx < axxx) {
         int axxxx = spr_u257C__u25A0_/* $VF was: spr╼■ */(sprlsz, achar, achar1, k, l);
         int axxxxx = sprpuz.spr_u252E__u25A0_/* $VF was: spr┮■ */(sprlsz, achar, achar1, k, axxxx);
         int l1 = sprpuz.spr_u252E__u25A0_/* $VF was: spr┮■ */(sprlsz, achar, achar1, axxxx, l);
         if (axxxxx + l1 <= ax[i1] && axxxx != k + 1 && axxxx != l) {
            axx++;
            ax[i1] = axxxxx;
            System.arraycopy(a, ++i1, a, i1 + 1, axx - i1);
            System.arraycopy(ax, i1, ax, i1 + 1, axx - i1);
            a[i1] = axxxx;
            ax[i1] = l1;
         } else {
            ax[i1] = -1;
         }

         int i2 = 0;
         int j2 = 0;

         int axxxxxx;
         for (int j3 = axxxxxx = 0; j3 < axx; j3 = ++axxxxxx) {
            int axxxxxxx = a[axxxxxx];
            int axxxxxxxx = a[axxxxxx + 1];
            if (ax[axxxxxx] != -1 && axxxxxxxx - axxxxxxx > i2) {
               k = axxxxxxx;
               l = axxxxxxxx;
               j2 = 1;
               i2 = axxxxxxxx - axxxxxxx;
               i1 = axxxxxx;
            }
         }

         if (j2 == 0) {
            return axx;
         }

         if (l - k < 10) {
            return axx;
         }
      }

      return axx;
   }

   private static int spr_u257C__u25A0_(com.spire.presentation.packages.sprlsz arg0, char[] arg1, char[] arg2, int arg3, int arg4) {
      int recoveredValue0 = (arg3 + 1);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = arg4;
      int recoveredValue3 = (arg4 - recoveredValue1);
      if (recoveredValue3 >= 1024) {
         int recoveredValue4 = 9;
         int[] recoveredValue5 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2031_;
         int[] recoveredValue6 = recoveredValue5;
         int[] recoveredValue7 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u203C_;
         int[] recoveredValue8 = recoveredValue7;
         int recoveredValue9 = 2147483647;
         int recoveredValue10 = recoveredValue1;
         int recoveredValue11 = (int)(recoveredValue1);
         int recoveredValue12 = (int)(recoveredValue2);
         int recoveredValue13 = (int)(recoveredValue9);
         int recoveredValue14 = (int)(recoveredValue10);
         int recoveredValue15 = (int)(recoveredValue2);
         looprecoveredValue16: while (true) {
            int recoveredValue17 = (recoveredValue15 - recoveredValue11);
            if (recoveredValue17 > recoveredValue4) {
               int recoveredValue18 = 0;
               int recoveredValue19 = (int)(recoveredValue18);
               int recoveredValue20 = (int)(0);
               looprecoveredValue21: while (true) {
                  if (recoveredValue20 >= recoveredValue4) {
                     int recoveredValue22 = 0;
                     int recoveredValue23 = recoveredValue8[0];
                     int recoveredValue24 = recoveredValue23;
                     int recoveredValue25 = 1;
                     int recoveredValue26 = (int)(recoveredValue22);
                     int recoveredValue27 = (int)(recoveredValue24);
                     int recoveredValue28 = (int)(recoveredValue25);
                     int recoveredValue29 = (int)(1);
                     looprecoveredValue30: while (true) {
                        if (recoveredValue29 >= recoveredValue4) {
                           if (recoveredValue27 <= recoveredValue13) {
                              if (recoveredValue26 != 0) {
                                 int recoveredValue31 = (recoveredValue26 - 1);
                                 int recoveredValue32 = recoveredValue6[recoveredValue31];
                                 int recoveredValue33 = recoveredValue32;
                                 int recoveredValue34 = (recoveredValue4 - 1);
                                 if (recoveredValue26 != recoveredValue34) {
                                    int recoveredValue35 = (recoveredValue26 + 1);
                                    int recoveredValue36 = recoveredValue6[recoveredValue35];
                                    int recoveredValue37 = recoveredValue36;
                                    int recoveredValue38 = recoveredValue6[recoveredValue26];
                                    int recoveredValue39 = recoveredValue38;
                                    int recoveredValue40 = recoveredValue27;
                                    int recoveredValue41 = (int)(recoveredValue33);
                                    int recoveredValue42 = (int)(recoveredValue37);
                                    int recoveredValue43 = (int)(recoveredValue40);
                                    int recoveredValue44 = (int)(recoveredValue39);
                                    int recoveredValue45 = (int)(recoveredValue37);
                                    recoveredValue11 = recoveredValue41;
                                    recoveredValue12 = recoveredValue42;
                                    recoveredValue13 = recoveredValue43;
                                    recoveredValue14 = recoveredValue44;
                                    recoveredValue15 = recoveredValue45;
                                    continue looprecoveredValue16;
                                 } else {
                                    int recoveredValue46 = recoveredValue12;
                                    int recoveredValue47 = recoveredValue6[recoveredValue26];
                                    int recoveredValue48 = recoveredValue47;
                                    int recoveredValue49 = recoveredValue27;
                                    int recoveredValue50 = (int)(recoveredValue33);
                                    int recoveredValue51 = (int)(recoveredValue46);
                                    int recoveredValue52 = (int)(recoveredValue49);
                                    int recoveredValue53 = (int)(recoveredValue48);
                                    int recoveredValue54 = (int)(recoveredValue46);
                                    recoveredValue11 = recoveredValue50;
                                    recoveredValue12 = recoveredValue51;
                                    recoveredValue13 = recoveredValue52;
                                    recoveredValue14 = recoveredValue53;
                                    recoveredValue15 = recoveredValue54;
                                    continue looprecoveredValue16;
                                 }
                              } else {
                                 int recoveredValue55 = recoveredValue11;
                                 int recoveredValue56 = (recoveredValue4 - 1);
                                 if (recoveredValue26 != recoveredValue56) {
                                    int recoveredValue57 = (recoveredValue26 + 1);
                                    int recoveredValue58 = recoveredValue6[recoveredValue57];
                                    int recoveredValue59 = recoveredValue58;
                                    int recoveredValue60 = recoveredValue6[recoveredValue26];
                                    int recoveredValue61 = recoveredValue60;
                                    int recoveredValue62 = recoveredValue27;
                                    int recoveredValue63 = (int)(recoveredValue55);
                                    int recoveredValue64 = (int)(recoveredValue59);
                                    int recoveredValue65 = (int)(recoveredValue62);
                                    int recoveredValue66 = (int)(recoveredValue61);
                                    int recoveredValue67 = (int)(recoveredValue59);
                                    recoveredValue11 = recoveredValue63;
                                    recoveredValue12 = recoveredValue64;
                                    recoveredValue13 = recoveredValue65;
                                    recoveredValue14 = recoveredValue66;
                                    recoveredValue15 = recoveredValue67;
                                    continue looprecoveredValue16;
                                 } else {
                                    int recoveredValue68 = recoveredValue12;
                                    int recoveredValue69 = recoveredValue6[recoveredValue26];
                                    int recoveredValue70 = recoveredValue69;
                                    int recoveredValue71 = recoveredValue27;
                                    int recoveredValue72 = (int)(recoveredValue55);
                                    int recoveredValue73 = (int)(recoveredValue68);
                                    int recoveredValue74 = (int)(recoveredValue71);
                                    int recoveredValue75 = (int)(recoveredValue70);
                                    int recoveredValue76 = (int)(recoveredValue68);
                                    recoveredValue11 = recoveredValue72;
                                    recoveredValue12 = recoveredValue73;
                                    recoveredValue13 = recoveredValue74;
                                    recoveredValue14 = recoveredValue75;
                                    recoveredValue15 = recoveredValue76;
                                    continue looprecoveredValue16;
                                 }
                              }
                           } else {
                              return (int)(recoveredValue14);
                           }
                        } else {
                           int recoveredValue77 = recoveredValue8[recoveredValue28];
                           if (recoveredValue77 >= recoveredValue27) {
                              int recoveredValue78 = recoveredValue28 + (1);
                              int recoveredValue79 = (int)(recoveredValue26);
                              int recoveredValue80 = (int)(recoveredValue27);
                              int recoveredValue81 = (int)(recoveredValue78);
                              int recoveredValue82 = (int)(recoveredValue78);
                              recoveredValue26 = recoveredValue79;
                              recoveredValue27 = recoveredValue80;
                              recoveredValue28 = recoveredValue81;
                              recoveredValue29 = recoveredValue82;
                              continue looprecoveredValue30;
                           } else {
                              int recoveredValue83 = recoveredValue8[recoveredValue28];
                              int recoveredValue84 = recoveredValue83;
                              int recoveredValue85 = recoveredValue28;
                              int recoveredValue86 = recoveredValue28 + (1);
                              int recoveredValue87 = (int)(recoveredValue85);
                              int recoveredValue88 = (int)(recoveredValue84);
                              int recoveredValue89 = (int)(recoveredValue86);
                              int recoveredValue90 = (int)(recoveredValue86);
                              recoveredValue26 = recoveredValue87;
                              recoveredValue27 = recoveredValue88;
                              recoveredValue28 = recoveredValue89;
                              recoveredValue29 = recoveredValue90;
                              continue looprecoveredValue30;
                           }
                        }
                     }
                  } else {
                     int recoveredValue91 = (recoveredValue19 + 1);
                     int recoveredValue92 = (recoveredValue12 - recoveredValue11);
                     int recoveredValue93 = (recoveredValue4 + 1);
                     int recoveredValue94 = (recoveredValue92 / recoveredValue93);
                     int recoveredValue95 = (recoveredValue91 * recoveredValue94);
                     int recoveredValue96 = (recoveredValue11 + recoveredValue95);
                     recoveredValue6[recoveredValue19] = recoveredValue96;
                     int recoveredValue97 = recoveredValue6[recoveredValue19];
                     int recoveredValue98 = com.spire.presentation.packages.sprpuz.spr_u252E__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (char[])(arg1), (char[])(arg2), (int)(arg3), (int)(recoveredValue97));
                     int recoveredValue99 = recoveredValue6[recoveredValue19];
                     int recoveredValue100 = com.spire.presentation.packages.sprpuz.spr_u252E__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (char[])(arg1), (char[])(arg2), (int)(recoveredValue99), (int)(arg4));
                     int recoveredValue101 = (recoveredValue98 + recoveredValue100);
                     int recoveredValue102 = recoveredValue19 + (1);
                     recoveredValue8[recoveredValue19] = recoveredValue101;
                     int recoveredValue103 = (int)(recoveredValue102);
                     int recoveredValue104 = (int)(recoveredValue102);
                     recoveredValue19 = recoveredValue103;
                     recoveredValue20 = recoveredValue104;
                     continue looprecoveredValue21;
                  }
               }
            } else {
               return (int)(recoveredValue14);
            }
         }
      } else {
         int recoveredValue105 = 2147483647;
         int recoveredValue106 = recoveredValue1;
         int recoveredValue107 = recoveredValue1;
         int recoveredValue108 = (int)(recoveredValue105);
         int recoveredValue109 = (int)(recoveredValue106);
         int recoveredValue110 = (int)(recoveredValue107);
         int recoveredValue111 = (int)(recoveredValue1);
         looprecoveredValue112: while (true) {
            if (recoveredValue111 >= recoveredValue2) {
               return (int)(recoveredValue109);
            } else {
               int recoveredValue113 = com.spire.presentation.packages.sprpuz.spr_u252E__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (char[])(arg1), (char[])(arg2), (int)(arg3), (int)(recoveredValue110));
               int recoveredValue114 = com.spire.presentation.packages.sprpuz.spr_u252E__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (char[])(arg1), (char[])(arg2), (int)(recoveredValue110), (int)(arg4));
               int recoveredValue115 = (recoveredValue113 + recoveredValue114);
               int recoveredValue116 = recoveredValue115;
               if (recoveredValue115 >= recoveredValue108) {
                  int recoveredValue117 = recoveredValue110 + (1);
                  int recoveredValue118 = (int)(recoveredValue108);
                  int recoveredValue119 = (int)(recoveredValue109);
                  int recoveredValue120 = (int)(recoveredValue117);
                  int recoveredValue121 = (int)(recoveredValue117);
                  recoveredValue108 = recoveredValue118;
                  recoveredValue109 = recoveredValue119;
                  recoveredValue110 = recoveredValue120;
                  recoveredValue111 = recoveredValue121;
                  continue looprecoveredValue112;
               } else {
                  int recoveredValue122 = recoveredValue116;
                  int recoveredValue123 = recoveredValue110;
                  int recoveredValue124 = recoveredValue110 + (1);
                  int recoveredValue125 = (int)(recoveredValue122);
                  int recoveredValue126 = (int)(recoveredValue123);
                  int recoveredValue127 = (int)(recoveredValue124);
                  int recoveredValue128 = (int)(recoveredValue124);
                  recoveredValue108 = recoveredValue125;
                  recoveredValue109 = recoveredValue126;
                  recoveredValue110 = recoveredValue127;
                  recoveredValue111 = recoveredValue128;
                  continue looprecoveredValue112;
               }
            }
         }
      }
   }
}
