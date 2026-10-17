package com.spire.presentation.packages;

public final class sprkcaa {
   private static final int spr_u201D_ = 32768;
   private static final int spr_u2031_ = 32767;

   public static void spr_u252B__u25A1_/* $VF was: spr┫□ */(sprlsz sprlsz, spryrz spryrz, byte[] abyte, int i, int j, char[] achar, sprjcaa sprjcaa) {
      char[] achar1 = sprlsz.spr_u2023_;
      int k = 0;
      int l = j - i;

      int i1;
      do {
         i1 = achar[l];
         achar1[k++] = (char)i1;
      } while ((l -= i1) != 0);

      i1 = Math.max(i - 32768, 0);
      sprbyz a = sprlsz.spr_u2020_;
      a.spr_u2534__u25A1_/* $VF was: spr┴□ */(abyte, i1, i, j);
      int j1 = i;

      do {
         k--;
         a.spr_u2122__u2447_/* $VF was: spr™⑇ */(abyte, j1, j);
         char ax;
         if ((ax = achar1[k]) >= 3) {
            sprpuz.spr_u250C__u25A1_/* $VF was: spr┌□ */(sprlsz, spryrz, i, a, abyte, j1, j, ax, null);
            sprjcaa.spr_u2514__u25A0_/* $VF was: spr└■ */((char)ax, (char)sprlsz.spr_u222B_);
         } else {
            ax = 1;
            sprjcaa.spr_u2514__u25A0_/* $VF was: spr└■ */((char)(abyte[j1] & 0xFF), '\u0000');
         }

         int axx;
         for (int l1 = axx = 1; l1 < ax; l1 = axx) {
            a.spr_u2122__u2447_/* $VF was: spr™⑇ */(abyte, j1 + axx++, j);
         }

         j1 += ax;
      } while (k != 0);
   }

   public static com.spire.presentation.packages.sprjcaa spr_u2440__u25A1_(com.spire.presentation.packages.sprlsz arg0, int arg1, com.spire.presentation.packages.spryrz arg2, byte[] arg3, int arg4, int arg5) {
      com.spire.presentation.packages.sprjcaa recoveredValue0 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u233B_;
      com.spire.presentation.packages.sprjcaa recoveredValue1 = recoveredValue0;
      ((com.spire.presentation.packages.sprjcaa)(recoveredValue0)).spr_u2504_();
      com.spire.presentation.packages.sprjcaa recoveredValue2 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2018_;
      com.spire.presentation.packages.sprjcaa recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprpuz.spr_u2578__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.spryrz)(arg2), (byte[])(arg3), (int)(arg4), (int)(arg5), (com.spire.presentation.packages.sprjcaa)(recoveredValue1));
      com.spire.presentation.packages.sprjuz recoveredValue4 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2021_;
      com.spire.presentation.packages.sprjuz recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprjuz recoveredValue6 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2243_;
      com.spire.presentation.packages.sprjuz recoveredValue7 = recoveredValue6;
      com.spire.presentation.packages.sprjuz recoveredValue8 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u232E_;
      com.spire.presentation.packages.sprjuz recoveredValue9 = recoveredValue8;
      ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u21C7__u25A1_((com.spire.presentation.packages.sprjcaa)(recoveredValue1));
      char[] recoveredValue10 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u222D_;
      char[] recoveredValue11 = recoveredValue10;
      long[] recoveredValue12 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u224B_;
      long[] recoveredValue13 = recoveredValue12;
      int recoveredValue14 = 2147483647;
      int recoveredValue15 = 0;
      int recoveredValue16 = -1;
      int recoveredValue17 = 0;
      int recoveredValue18 = (int)(recoveredValue14);
      int recoveredValue19 = (int)(recoveredValue15);
      int recoveredValue20 = (int)(recoveredValue16);
      int recoveredValue21 = (int)(recoveredValue17);
      int recoveredValue22 = (int)(0);
      looprecoveredValue23: while (true) {
         if (recoveredValue22 >= arg1) {
            return (com.spire.presentation.packages.sprjcaa)(recoveredValue3);
         } else {
            ((com.spire.presentation.packages.sprjcaa)(recoveredValue1)).spr_u2504_();
            long recoveredValue24 = ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u232E__u25A1_();
            com.spire.presentation.packages.sprkcaa.spr_u2542__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.spryrz)(arg2), (int)(arg4), (byte[])(arg3), (int)(arg4), (int)(arg5), (long)(recoveredValue24), (com.spire.presentation.packages.sprjuz)(recoveredValue5), (char[])(recoveredValue11), (long[])(recoveredValue13));
            com.spire.presentation.packages.sprkcaa.spr_u252B__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.spryrz)(arg2), (byte[])(arg3), (int)(arg4), (int)(arg5), (char[])(recoveredValue11), (com.spire.presentation.packages.sprjcaa)(recoveredValue1));
            char[] recoveredValue25 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue1)).spr_u201D_;
            char[] recoveredValue26 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue1)).spr_u203C_;
            int recoveredValue27 = ((com.spire.presentation.packages.sprjcaa)(recoveredValue1)).spr_u2031_;
            int recoveredValue28 = com.spire.presentation.packages.sprpuz.spr_u252E__u25A0_((com.spire.presentation.packages.sprlsz)(arg0), (char[])(recoveredValue25), (char[])(recoveredValue26), (int)(0), (int)(recoveredValue27));
            int recoveredValue29 = recoveredValue28;
            if (recoveredValue28 >= recoveredValue18) {
               ((com.spire.presentation.packages.sprjuz)(recoveredValue9)).spr_u2155__u25A0_((com.spire.presentation.packages.sprjuz)(recoveredValue5));
               ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u21C7__u25A1_((com.spire.presentation.packages.sprjcaa)(recoveredValue1));
               if (recoveredValue20 == -1) {
                  if (recoveredValue21 <= 5) {
                     int recoveredValue30 = recoveredValue21 + (1);
                     int recoveredValue31 = recoveredValue29;
                     int recoveredValue32 = (int)(recoveredValue18);
                     int recoveredValue33 = (int)(recoveredValue31);
                     int recoveredValue34 = (int)(recoveredValue20);
                     int recoveredValue35 = (int)(recoveredValue30);
                     int recoveredValue36 = (int)(recoveredValue30);
                     recoveredValue18 = recoveredValue32;
                     recoveredValue19 = recoveredValue33;
                     recoveredValue20 = recoveredValue34;
                     recoveredValue21 = recoveredValue35;
                     recoveredValue22 = recoveredValue36;
                     continue looprecoveredValue23;
                  } else {
                     if (recoveredValue29 != recoveredValue19) {
                        int recoveredValue37 = recoveredValue21 + (1);
                        int recoveredValue38 = recoveredValue29;
                        int recoveredValue39 = (int)(recoveredValue18);
                        int recoveredValue40 = (int)(recoveredValue38);
                        int recoveredValue41 = (int)(recoveredValue20);
                        int recoveredValue42 = (int)(recoveredValue37);
                        int recoveredValue43 = (int)(recoveredValue37);
                        recoveredValue18 = recoveredValue39;
                        recoveredValue19 = recoveredValue40;
                        recoveredValue20 = recoveredValue41;
                        recoveredValue21 = recoveredValue42;
                        recoveredValue22 = recoveredValue43;
                        continue looprecoveredValue23;
                     } else {
                        ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u2155__u25A0_((com.spire.presentation.packages.sprjuz)(recoveredValue7));
                        int recoveredValue44 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u232C_;
                        int recoveredValue45 = ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u2013__u25A1_((int)(recoveredValue44));
                        ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u232C_ = recoveredValue45;
                        ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u215A__u2026_();
                        int recoveredValue46 = recoveredValue21;
                        int recoveredValue47 = recoveredValue21 + (1);
                        int recoveredValue48 = recoveredValue29;
                        int recoveredValue49 = (int)(recoveredValue18);
                        int recoveredValue50 = (int)(recoveredValue48);
                        int recoveredValue51 = (int)(recoveredValue46);
                        int recoveredValue52 = (int)(recoveredValue47);
                        int recoveredValue53 = (int)(recoveredValue47);
                        recoveredValue18 = recoveredValue49;
                        recoveredValue19 = recoveredValue50;
                        recoveredValue20 = recoveredValue51;
                        recoveredValue21 = recoveredValue52;
                        recoveredValue22 = recoveredValue53;
                        continue looprecoveredValue23;
                     }
                  }
               } else {
                  ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u25A6__u25A0_((com.spire.presentation.packages.sprjuz)(recoveredValue9));
                  ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u215A__u2026_();
                  if (recoveredValue21 <= 5) {
                     int recoveredValue54 = recoveredValue21 + (1);
                     int recoveredValue55 = recoveredValue29;
                     int recoveredValue56 = (int)(recoveredValue18);
                     int recoveredValue57 = (int)(recoveredValue55);
                     int recoveredValue58 = (int)(recoveredValue20);
                     int recoveredValue59 = (int)(recoveredValue54);
                     int recoveredValue60 = (int)(recoveredValue54);
                     recoveredValue18 = recoveredValue56;
                     recoveredValue19 = recoveredValue57;
                     recoveredValue20 = recoveredValue58;
                     recoveredValue21 = recoveredValue59;
                     recoveredValue22 = recoveredValue60;
                     continue looprecoveredValue23;
                  } else {
                     if (recoveredValue29 != recoveredValue19) {
                        int recoveredValue61 = recoveredValue21 + (1);
                        int recoveredValue62 = recoveredValue29;
                        int recoveredValue63 = (int)(recoveredValue18);
                        int recoveredValue64 = (int)(recoveredValue62);
                        int recoveredValue65 = (int)(recoveredValue20);
                        int recoveredValue66 = (int)(recoveredValue61);
                        int recoveredValue67 = (int)(recoveredValue61);
                        recoveredValue18 = recoveredValue63;
                        recoveredValue19 = recoveredValue64;
                        recoveredValue20 = recoveredValue65;
                        recoveredValue21 = recoveredValue66;
                        recoveredValue22 = recoveredValue67;
                        continue looprecoveredValue23;
                     } else {
                        ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u2155__u25A0_((com.spire.presentation.packages.sprjuz)(recoveredValue7));
                        int recoveredValue68 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u232C_;
                        int recoveredValue69 = ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u2013__u25A1_((int)(recoveredValue68));
                        ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u232C_ = recoveredValue69;
                        ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u215A__u2026_();
                        int recoveredValue70 = recoveredValue21;
                        int recoveredValue71 = recoveredValue21 + (1);
                        int recoveredValue72 = recoveredValue29;
                        int recoveredValue73 = (int)(recoveredValue18);
                        int recoveredValue74 = (int)(recoveredValue72);
                        int recoveredValue75 = (int)(recoveredValue70);
                        int recoveredValue76 = (int)(recoveredValue71);
                        int recoveredValue77 = (int)(recoveredValue71);
                        recoveredValue18 = recoveredValue73;
                        recoveredValue19 = recoveredValue74;
                        recoveredValue20 = recoveredValue75;
                        recoveredValue21 = recoveredValue76;
                        recoveredValue22 = recoveredValue77;
                        continue looprecoveredValue23;
                     }
                  }
               }
            } else {
               ((com.spire.presentation.packages.sprjcaa)(recoveredValue3)).spr_u3181__u25A0_((com.spire.presentation.packages.sprjcaa)(recoveredValue1));
               ((com.spire.presentation.packages.sprjuz)(recoveredValue7)).spr_u2155__u25A0_((com.spire.presentation.packages.sprjuz)(recoveredValue5));
               int recoveredValue78 = recoveredValue29;
               ((com.spire.presentation.packages.sprjuz)(recoveredValue9)).spr_u2155__u25A0_((com.spire.presentation.packages.sprjuz)(recoveredValue5));
               ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u21C7__u25A1_((com.spire.presentation.packages.sprjcaa)(recoveredValue1));
               if (recoveredValue20 == -1) {
                  if (recoveredValue21 <= 5) {
                     int recoveredValue79 = recoveredValue21 + (1);
                     int recoveredValue80 = recoveredValue29;
                     int recoveredValue81 = (int)(recoveredValue78);
                     int recoveredValue82 = (int)(recoveredValue80);
                     int recoveredValue83 = (int)(recoveredValue20);
                     int recoveredValue84 = (int)(recoveredValue79);
                     int recoveredValue85 = (int)(recoveredValue79);
                     recoveredValue18 = recoveredValue81;
                     recoveredValue19 = recoveredValue82;
                     recoveredValue20 = recoveredValue83;
                     recoveredValue21 = recoveredValue84;
                     recoveredValue22 = recoveredValue85;
                     continue looprecoveredValue23;
                  } else {
                     if (recoveredValue29 != recoveredValue19) {
                        int recoveredValue86 = recoveredValue21 + (1);
                        int recoveredValue87 = recoveredValue29;
                        int recoveredValue88 = (int)(recoveredValue78);
                        int recoveredValue89 = (int)(recoveredValue87);
                        int recoveredValue90 = (int)(recoveredValue20);
                        int recoveredValue91 = (int)(recoveredValue86);
                        int recoveredValue92 = (int)(recoveredValue86);
                        recoveredValue18 = recoveredValue88;
                        recoveredValue19 = recoveredValue89;
                        recoveredValue20 = recoveredValue90;
                        recoveredValue21 = recoveredValue91;
                        recoveredValue22 = recoveredValue92;
                        continue looprecoveredValue23;
                     } else {
                        ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u2155__u25A0_((com.spire.presentation.packages.sprjuz)(recoveredValue7));
                        int recoveredValue93 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u232C_;
                        int recoveredValue94 = ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u2013__u25A1_((int)(recoveredValue93));
                        ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u232C_ = recoveredValue94;
                        ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u215A__u2026_();
                        int recoveredValue95 = recoveredValue21;
                        int recoveredValue96 = recoveredValue21 + (1);
                        int recoveredValue97 = recoveredValue29;
                        int recoveredValue98 = (int)(recoveredValue78);
                        int recoveredValue99 = (int)(recoveredValue97);
                        int recoveredValue100 = (int)(recoveredValue95);
                        int recoveredValue101 = (int)(recoveredValue96);
                        int recoveredValue102 = (int)(recoveredValue96);
                        recoveredValue18 = recoveredValue98;
                        recoveredValue19 = recoveredValue99;
                        recoveredValue20 = recoveredValue100;
                        recoveredValue21 = recoveredValue101;
                        recoveredValue22 = recoveredValue102;
                        continue looprecoveredValue23;
                     }
                  }
               } else {
                  ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u25A6__u25A0_((com.spire.presentation.packages.sprjuz)(recoveredValue9));
                  ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u215A__u2026_();
                  if (recoveredValue21 <= 5) {
                     int recoveredValue103 = recoveredValue21 + (1);
                     int recoveredValue104 = recoveredValue29;
                     int recoveredValue105 = (int)(recoveredValue78);
                     int recoveredValue106 = (int)(recoveredValue104);
                     int recoveredValue107 = (int)(recoveredValue20);
                     int recoveredValue108 = (int)(recoveredValue103);
                     int recoveredValue109 = (int)(recoveredValue103);
                     recoveredValue18 = recoveredValue105;
                     recoveredValue19 = recoveredValue106;
                     recoveredValue20 = recoveredValue107;
                     recoveredValue21 = recoveredValue108;
                     recoveredValue22 = recoveredValue109;
                     continue looprecoveredValue23;
                  } else {
                     if (recoveredValue29 != recoveredValue19) {
                        int recoveredValue110 = recoveredValue21 + (1);
                        int recoveredValue111 = recoveredValue29;
                        int recoveredValue112 = (int)(recoveredValue78);
                        int recoveredValue113 = (int)(recoveredValue111);
                        int recoveredValue114 = (int)(recoveredValue20);
                        int recoveredValue115 = (int)(recoveredValue110);
                        int recoveredValue116 = (int)(recoveredValue110);
                        recoveredValue18 = recoveredValue112;
                        recoveredValue19 = recoveredValue113;
                        recoveredValue20 = recoveredValue114;
                        recoveredValue21 = recoveredValue115;
                        recoveredValue22 = recoveredValue116;
                        continue looprecoveredValue23;
                     } else {
                        ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u2155__u25A0_((com.spire.presentation.packages.sprjuz)(recoveredValue7));
                        int recoveredValue117 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u232C_;
                        int recoveredValue118 = ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u2013__u25A1_((int)(recoveredValue117));
                        ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u232C_ = recoveredValue118;
                        ((com.spire.presentation.packages.sprjuz)(recoveredValue5)).spr_u215A__u2026_();
                        int recoveredValue119 = recoveredValue21;
                        int recoveredValue120 = recoveredValue21 + (1);
                        int recoveredValue121 = recoveredValue29;
                        int recoveredValue122 = (int)(recoveredValue78);
                        int recoveredValue123 = (int)(recoveredValue121);
                        int recoveredValue124 = (int)(recoveredValue119);
                        int recoveredValue125 = (int)(recoveredValue120);
                        int recoveredValue126 = (int)(recoveredValue120);
                        recoveredValue18 = recoveredValue122;
                        recoveredValue19 = recoveredValue123;
                        recoveredValue20 = recoveredValue124;
                        recoveredValue21 = recoveredValue125;
                        recoveredValue22 = recoveredValue126;
                        continue looprecoveredValue23;
                     }
                  }
               }
            }
         }
      }
   }

   public static void spr_u2528__u25A0_/* $VF was: spr┨■ */(sprlsz sprlsz, spryrz spryrz, byte[] abyte, int i, int j, char[] achar, long[] along) {
      int k = Math.max(i - 32768, 0);
      sprbyz a = sprlsz.spr_u2020_;
      a.spr_u2534__u25A1_/* $VF was: spr┴□ */(abyte, k, i, j);
      sprlsz.spr_u2518__u25A1_/* $VF was: spr┘□ */(along, j - i + 1);
      along[0] = 0L;
      achar[0] = 0;
      char[] achar1 = sprlsz.spr_u00B6_;

      int ax;
      for (int l2 = ax = i; l2 < j; l2 = ++ax) {
         int i1 = ax - i;
         a.spr_u2122__u2447_/* $VF was: spr™⑇ */(abyte, ax, j);
         if (a.spr_u2031_[ax & 32767] > 516 && ax > i + 258 + 1 && ax + 516 + 1 < j && a.spr_u2031_[ax - 258 & 32767] > 258) {
            long j1 = spr_u25A5__u25A0_/* $VF was: spr▥■ */(258, 1);

            int axx;
            for (int k2 = axx = 0; k2 < 258; k2 = axx) {
               along[i1 + 258] = along[i1] + j1;
               int i3 = i1 + 258;
               ax++;
               achar[i3] = 258;
               i1++;
               axx++;
               a.spr_u2122__u2447_/* $VF was: spr™⑇ */(abyte, ax, j);
            }
         }

         sprpuz.spr_u250C__u25A1_/* $VF was: spr┌□ */(sprlsz, spryrz, i, a, abyte, ax, j, 258, achar1);
         long l1;
         if (ax + 1 <= j && (l1 = along[i1] + spr_u25A5__u25A0_/* $VF was: spr▥■ */(abyte[ax] & 255, 0)) < along[i1 + 1]) {
            along[i1 + 1] = l1;
            achar[i1 + 1] = 1;
         }

         int i2 = sprlsz.spr_u00AC_;
         char axx;
         char c1 = axx = 3;

         while (c1 <= i2 && ax + axx <= j) {
            if (along[i1 + axx] - along[i1] <= 12.0) {
               c1 = axx;
            } else {
               long j2;
               if ((j2 = along[i1] + spr_u25A5__u25A0_/* $VF was: spr▥■ */(axx, achar1[axx])) < along[i1 + axx]) {
                  along[i1 + axx] = j2;
                  achar[i1 + axx] = axx;
               }

               c1 = axx;
            }

            c1 = axx = (char)(c1 + 1);
         }
      }
   }

   private static long spr_u25A5__u25A0_(int litLen, int dist) {
      if (dist == 0) {
         return litLen <= 143 ? 8L : 9L;
      } else {
         long a = dist < 4097 ? (long)sprsuz.spr_u203C_[dist] : (long)(dist < 16385 ? (dist < 8193 ? 11 : 12) : 13);
         long a__local154_15 = 12L + a + (long)sprsuz.spr_u201D_[litLen];
         return sprsuz.spr_u2020_[litLen] > 279 ? a__local154_15 + 1L : a__local154_15;
      }
   }

   private static void spr_u2542__u25A0_(com.spire.presentation.packages.sprlsz arg0, com.spire.presentation.packages.spryrz arg1, int arg2, byte[] arg3, int arg4, int arg5, long arg6, com.spire.presentation.packages.sprjuz arg7, char[] arg8, long[] arg9) {
      int recoveredValue0 = (arg4 - 32768);
      int recoveredValue1 = java.lang.Math.max((int)(recoveredValue0), (int)(0));
      int recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprbyz recoveredValue3 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u2020_;
      com.spire.presentation.packages.sprbyz recoveredValue4 = recoveredValue3;
      ((com.spire.presentation.packages.sprbyz)(recoveredValue4)).spr_u2534__u25A1_((byte[])(arg3), (int)(recoveredValue2), (int)(arg4), (int)(arg5));
      int recoveredValue5 = (arg5 - arg4);
      int recoveredValue6 = (recoveredValue5 + 1);
      com.spire.presentation.packages.sprlsz.spr_u2518__u25A1_((long[])(arg9), (int)(recoveredValue6));
      arg9[0] = 0L;
      arg8[0] = (char)(0);
      int[] recoveredValue7 = ((com.spire.presentation.packages.sprbyz)(recoveredValue3)).spr_u2031_;
      int[] recoveredValue8 = recoveredValue7;
      char[] recoveredValue9 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u00B6_;
      char[] recoveredValue10 = recoveredValue9;
      char[] recoveredValue11 = com.spire.presentation.packages.sprlsz.spr_u2013_;
      java.lang.System.arraycopy((java.lang.Object)(recoveredValue11), (int)(0), (java.lang.Object)(recoveredValue10), (int)(0), (int)(259));
      long[] recoveredValue12 = ((com.spire.presentation.packages.sprjuz)(arg7)).spr_u2031_;
      long[] recoveredValue13 = recoveredValue12;
      long[] recoveredValue14 = ((com.spire.presentation.packages.sprjuz)(arg7)).spr_u203C_;
      long[] recoveredValue15 = recoveredValue14;
      long[] recoveredValue16 = ((com.spire.presentation.packages.sprjuz)(arg7)).spr_u2026_;
      long[] recoveredValue17 = recoveredValue16;
      long recoveredValue18 = recoveredValue15[258];
      long recoveredValue19 = recoveredValue17[0];
      long recoveredValue20 = (recoveredValue18 + recoveredValue19);
      long recoveredValue21 = recoveredValue20;
      int[] recoveredValue22 = com.spire.presentation.packages.sprsuz.spr_u2031_;
      int[] recoveredValue23 = recoveredValue22;
      int recoveredValue24 = arg4;
      int recoveredValue25 = 0;
      int recoveredValue26 = (int)(recoveredValue24);
      int recoveredValue27 = (int)(recoveredValue25);
      int recoveredValue28 = (int)(recoveredValue24);
      looprecoveredValue29: while (true) {
         if (recoveredValue28 >= arg5) {
            return;
         } else {
            ((com.spire.presentation.packages.sprbyz)(recoveredValue4)).spr_u2122__u2447_((byte[])(arg3), (int)(recoveredValue26), (int)(arg5));
            int recoveredValue30 = (recoveredValue26 & 32767);
            int recoveredValue31 = recoveredValue8[recoveredValue30];
            if (recoveredValue31 <= 516) {
               com.spire.presentation.packages.sprpuz.spr_u250C__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.spryrz)(arg1), (int)(arg2), (com.spire.presentation.packages.sprbyz)(recoveredValue4), (byte[])(arg3), (int)(recoveredValue26), (int)(arg5), (int)(258), (char[])(recoveredValue10));
               long recoveredValue32 = arg9[recoveredValue27];
               long recoveredValue33 = recoveredValue32;
               int recoveredValue34 = (recoveredValue26 + 1);
               joinrecoveredValue35: {
         if (recoveredValue34 > arg5) {
                  
                  break joinrecoveredValue35;
               } else {
                  byte recoveredValue37 = arg3[recoveredValue26];
                  int recoveredValue38 = (recoveredValue37 & 255);
                  long recoveredValue39 = recoveredValue13[recoveredValue38];
                  long recoveredValue40 = (recoveredValue33 + recoveredValue39);
                  long recoveredValue41 = recoveredValue40;
                  int recoveredValue42 = (recoveredValue27 + 1);
                  long recoveredValue43 = arg9[recoveredValue42];
                  int recoveredValue44 = (recoveredValue40 > recoveredValue43 ? 1 : recoveredValue40 == recoveredValue43 ? 0 : -1);
                  if (recoveredValue44 >= 0) {
                     
                     break joinrecoveredValue35;
                  } else {
                     int recoveredValue46 = (recoveredValue27 + 1);
                     arg9[recoveredValue46] = recoveredValue41;
                     int recoveredValue47 = (recoveredValue27 + 1);
                     arg8[recoveredValue47] = (char)(1);
                     
                     break joinrecoveredValue35;
                  }
               }
               }
               int recoveredValue49 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u00AC_;
               int recoveredValue50 = (arg5 - recoveredValue26);
               int recoveredValue51 = java.lang.Math.min((int)(recoveredValue49), (int)(recoveredValue50));
               int recoveredValue52 = recoveredValue51;
               long recoveredValue53 = (arg6 + recoveredValue33);
               long recoveredValue54 = recoveredValue53;
               int recoveredValue55 = (recoveredValue27 + 3);
               int recoveredValue56 = recoveredValue55;
               int recoveredValue57 = 3;
               int recoveredValue58 = (int)(recoveredValue56);
               int recoveredValue59 = (int)(recoveredValue57);
               int recoveredValue60 = (int)(3);
               looprecoveredValue61: while (true) {
                  if (recoveredValue60 > recoveredValue52) {
                     int recoveredValue62 = recoveredValue26 + (1);
                     int recoveredValue63 = recoveredValue27 + (1);
                     int recoveredValue64 = (int)(recoveredValue62);
                     int recoveredValue65 = (int)(recoveredValue63);
                     int recoveredValue66 = (int)(recoveredValue62);
                     recoveredValue26 = recoveredValue64;
                     recoveredValue27 = recoveredValue65;
                     recoveredValue28 = recoveredValue66;
                     continue looprecoveredValue29;
                  } else {
                     long recoveredValue67 = arg9[recoveredValue58];
                     int recoveredValue68 = (recoveredValue67 > recoveredValue54 ? 1 : recoveredValue67 == recoveredValue54 ? 0 : -1);
                     joinrecoveredValue69: {
               if (recoveredValue68 <= 0) {
                        
                        break joinrecoveredValue69;
                     } else {
                        long recoveredValue71 = recoveredValue15[recoveredValue59];
                        char recoveredValue72 = recoveredValue10[recoveredValue59];
                        int recoveredValue73 = recoveredValue23[recoveredValue72];
                        long recoveredValue74 = recoveredValue17[recoveredValue73];
                        long recoveredValue75 = (recoveredValue71 + recoveredValue74);
                        long recoveredValue76 = (recoveredValue33 + recoveredValue75);
                        long recoveredValue77 = recoveredValue76;
                        long recoveredValue78 = arg9[recoveredValue58];
                        int recoveredValue79 = (recoveredValue78 > recoveredValue77 ? 1 : recoveredValue78 == recoveredValue77 ? 0 : -1);
                        if (recoveredValue79 <= 0) {
                           
                           break joinrecoveredValue69;
                        } else {
                           arg9[recoveredValue58] = recoveredValue77;
                           arg8[recoveredValue58] = (char)(recoveredValue59);
                           
                           break joinrecoveredValue69;
                        }
                     }
                     }
                     int recoveredValue82 = recoveredValue58 + (1);
                     int recoveredValue83 = (recoveredValue59 + 1);
                     char recoveredValue84 = (char)(recoveredValue83);
                     char recoveredValue85 = recoveredValue84;
                     int recoveredValue86 = (int)(recoveredValue82);
                     int recoveredValue87 = (int)(recoveredValue85);
                     int recoveredValue88 = (int)(recoveredValue85);
                     recoveredValue58 = recoveredValue86;
                     recoveredValue59 = recoveredValue87;
                     recoveredValue60 = recoveredValue88;
                     continue looprecoveredValue61;
                  }
               }
            } else {
               int recoveredValue89 = (arg4 + 259);
               if (recoveredValue26 <= recoveredValue89) {
                  com.spire.presentation.packages.sprpuz.spr_u250C__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.spryrz)(arg1), (int)(arg2), (com.spire.presentation.packages.sprbyz)(recoveredValue4), (byte[])(arg3), (int)(recoveredValue26), (int)(arg5), (int)(258), (char[])(recoveredValue10));
                  long recoveredValue90 = arg9[recoveredValue27];
                  long recoveredValue91 = recoveredValue90;
                  int recoveredValue92 = (recoveredValue26 + 1);
                  joinrecoveredValue93: {
            if (recoveredValue92 > arg5) {
                     
                     break joinrecoveredValue93;
                  } else {
                     byte recoveredValue95 = arg3[recoveredValue26];
                     int recoveredValue96 = (recoveredValue95 & 255);
                     long recoveredValue97 = recoveredValue13[recoveredValue96];
                     long recoveredValue98 = (recoveredValue91 + recoveredValue97);
                     long recoveredValue99 = recoveredValue98;
                     int recoveredValue100 = (recoveredValue27 + 1);
                     long recoveredValue101 = arg9[recoveredValue100];
                     int recoveredValue102 = (recoveredValue98 > recoveredValue101 ? 1 : recoveredValue98 == recoveredValue101 ? 0 : -1);
                     if (recoveredValue102 >= 0) {
                        
                        break joinrecoveredValue93;
                     } else {
                        int recoveredValue104 = (recoveredValue27 + 1);
                        arg9[recoveredValue104] = recoveredValue99;
                        int recoveredValue105 = (recoveredValue27 + 1);
                        arg8[recoveredValue105] = (char)(1);
                        
                        break joinrecoveredValue93;
                     }
                  }
                  }
                  int recoveredValue107 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u00AC_;
                  int recoveredValue108 = (arg5 - recoveredValue26);
                  int recoveredValue109 = java.lang.Math.min((int)(recoveredValue107), (int)(recoveredValue108));
                  int recoveredValue110 = recoveredValue109;
                  long recoveredValue111 = (arg6 + recoveredValue91);
                  long recoveredValue112 = recoveredValue111;
                  int recoveredValue113 = (recoveredValue27 + 3);
                  int recoveredValue114 = recoveredValue113;
                  int recoveredValue115 = 3;
                  int recoveredValue116 = (int)(recoveredValue114);
                  int recoveredValue117 = (int)(recoveredValue115);
                  int recoveredValue118 = (int)(3);
                  looprecoveredValue119: while (true) {
                     if (recoveredValue118 > recoveredValue110) {
                        int recoveredValue120 = recoveredValue26 + (1);
                        int recoveredValue121 = recoveredValue27 + (1);
                        int recoveredValue122 = (int)(recoveredValue120);
                        int recoveredValue123 = (int)(recoveredValue121);
                        int recoveredValue124 = (int)(recoveredValue120);
                        recoveredValue26 = recoveredValue122;
                        recoveredValue27 = recoveredValue123;
                        recoveredValue28 = recoveredValue124;
                        continue looprecoveredValue29;
                     } else {
                        long recoveredValue125 = arg9[recoveredValue116];
                        int recoveredValue126 = (recoveredValue125 > recoveredValue112 ? 1 : recoveredValue125 == recoveredValue112 ? 0 : -1);
                        joinrecoveredValue127: {
                  if (recoveredValue126 <= 0) {
                           
                           break joinrecoveredValue127;
                        } else {
                           long recoveredValue129 = recoveredValue15[recoveredValue117];
                           char recoveredValue130 = recoveredValue10[recoveredValue117];
                           int recoveredValue131 = recoveredValue23[recoveredValue130];
                           long recoveredValue132 = recoveredValue17[recoveredValue131];
                           long recoveredValue133 = (recoveredValue129 + recoveredValue132);
                           long recoveredValue134 = (recoveredValue91 + recoveredValue133);
                           long recoveredValue135 = recoveredValue134;
                           long recoveredValue136 = arg9[recoveredValue116];
                           int recoveredValue137 = (recoveredValue136 > recoveredValue135 ? 1 : recoveredValue136 == recoveredValue135 ? 0 : -1);
                           if (recoveredValue137 <= 0) {
                              
                              break joinrecoveredValue127;
                           } else {
                              arg9[recoveredValue116] = recoveredValue135;
                              arg8[recoveredValue116] = (char)(recoveredValue117);
                              
                              break joinrecoveredValue127;
                           }
                        }
                        }
                        int recoveredValue140 = recoveredValue116 + (1);
                        int recoveredValue141 = (recoveredValue117 + 1);
                        char recoveredValue142 = (char)(recoveredValue141);
                        char recoveredValue143 = recoveredValue142;
                        int recoveredValue144 = (int)(recoveredValue140);
                        int recoveredValue145 = (int)(recoveredValue143);
                        int recoveredValue146 = (int)(recoveredValue143);
                        recoveredValue116 = recoveredValue144;
                        recoveredValue117 = recoveredValue145;
                        recoveredValue118 = recoveredValue146;
                        continue looprecoveredValue119;
                     }
                  }
               } else {
                  int recoveredValue147 = (recoveredValue26 + 517);
                  if (recoveredValue147 >= arg5) {
                     com.spire.presentation.packages.sprpuz.spr_u250C__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.spryrz)(arg1), (int)(arg2), (com.spire.presentation.packages.sprbyz)(recoveredValue4), (byte[])(arg3), (int)(recoveredValue26), (int)(arg5), (int)(258), (char[])(recoveredValue10));
                     long recoveredValue148 = arg9[recoveredValue27];
                     long recoveredValue149 = recoveredValue148;
                     int recoveredValue150 = (recoveredValue26 + 1);
                     joinrecoveredValue151: {
               if (recoveredValue150 > arg5) {
                        
                        break joinrecoveredValue151;
                     } else {
                        byte recoveredValue153 = arg3[recoveredValue26];
                        int recoveredValue154 = (recoveredValue153 & 255);
                        long recoveredValue155 = recoveredValue13[recoveredValue154];
                        long recoveredValue156 = (recoveredValue149 + recoveredValue155);
                        long recoveredValue157 = recoveredValue156;
                        int recoveredValue158 = (recoveredValue27 + 1);
                        long recoveredValue159 = arg9[recoveredValue158];
                        int recoveredValue160 = (recoveredValue156 > recoveredValue159 ? 1 : recoveredValue156 == recoveredValue159 ? 0 : -1);
                        if (recoveredValue160 >= 0) {
                           
                           break joinrecoveredValue151;
                        } else {
                           int recoveredValue162 = (recoveredValue27 + 1);
                           arg9[recoveredValue162] = recoveredValue157;
                           int recoveredValue163 = (recoveredValue27 + 1);
                           arg8[recoveredValue163] = (char)(1);
                           
                           break joinrecoveredValue151;
                        }
                     }
                     }
                     int recoveredValue165 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u00AC_;
                     int recoveredValue166 = (arg5 - recoveredValue26);
                     int recoveredValue167 = java.lang.Math.min((int)(recoveredValue165), (int)(recoveredValue166));
                     int recoveredValue168 = recoveredValue167;
                     long recoveredValue169 = (arg6 + recoveredValue149);
                     long recoveredValue170 = recoveredValue169;
                     int recoveredValue171 = (recoveredValue27 + 3);
                     int recoveredValue172 = recoveredValue171;
                     int recoveredValue173 = 3;
                     int recoveredValue174 = (int)(recoveredValue172);
                     int recoveredValue175 = (int)(recoveredValue173);
                     int recoveredValue176 = (int)(3);
                     looprecoveredValue177: while (true) {
                        if (recoveredValue176 > recoveredValue168) {
                           int recoveredValue178 = recoveredValue26 + (1);
                           int recoveredValue179 = recoveredValue27 + (1);
                           int recoveredValue180 = (int)(recoveredValue178);
                           int recoveredValue181 = (int)(recoveredValue179);
                           int recoveredValue182 = (int)(recoveredValue178);
                           recoveredValue26 = recoveredValue180;
                           recoveredValue27 = recoveredValue181;
                           recoveredValue28 = recoveredValue182;
                           continue looprecoveredValue29;
                        } else {
                           long recoveredValue183 = arg9[recoveredValue174];
                           int recoveredValue184 = (recoveredValue183 > recoveredValue170 ? 1 : recoveredValue183 == recoveredValue170 ? 0 : -1);
                           joinrecoveredValue185: {
                     if (recoveredValue184 <= 0) {
                              
                              break joinrecoveredValue185;
                           } else {
                              long recoveredValue187 = recoveredValue15[recoveredValue175];
                              char recoveredValue188 = recoveredValue10[recoveredValue175];
                              int recoveredValue189 = recoveredValue23[recoveredValue188];
                              long recoveredValue190 = recoveredValue17[recoveredValue189];
                              long recoveredValue191 = (recoveredValue187 + recoveredValue190);
                              long recoveredValue192 = (recoveredValue149 + recoveredValue191);
                              long recoveredValue193 = recoveredValue192;
                              long recoveredValue194 = arg9[recoveredValue174];
                              int recoveredValue195 = (recoveredValue194 > recoveredValue193 ? 1 : recoveredValue194 == recoveredValue193 ? 0 : -1);
                              if (recoveredValue195 <= 0) {
                                 
                                 break joinrecoveredValue185;
                              } else {
                                 arg9[recoveredValue174] = recoveredValue193;
                                 arg8[recoveredValue174] = (char)(recoveredValue175);
                                 
                                 break joinrecoveredValue185;
                              }
                           }
                           }
                           int recoveredValue198 = recoveredValue174 + (1);
                           int recoveredValue199 = (recoveredValue175 + 1);
                           char recoveredValue200 = (char)(recoveredValue199);
                           char recoveredValue201 = recoveredValue200;
                           int recoveredValue202 = (int)(recoveredValue198);
                           int recoveredValue203 = (int)(recoveredValue201);
                           int recoveredValue204 = (int)(recoveredValue201);
                           recoveredValue174 = recoveredValue202;
                           recoveredValue175 = recoveredValue203;
                           recoveredValue176 = recoveredValue204;
                           continue looprecoveredValue177;
                        }
                     }
                  } else {
                     int recoveredValue205 = (recoveredValue26 - 258);
                     int recoveredValue206 = (recoveredValue205 & 32767);
                     int recoveredValue207 = recoveredValue8[recoveredValue206];
                     if (recoveredValue207 <= 258) {
                        com.spire.presentation.packages.sprpuz.spr_u250C__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.spryrz)(arg1), (int)(arg2), (com.spire.presentation.packages.sprbyz)(recoveredValue4), (byte[])(arg3), (int)(recoveredValue26), (int)(arg5), (int)(258), (char[])(recoveredValue10));
                        long recoveredValue208 = arg9[recoveredValue27];
                        long recoveredValue209 = recoveredValue208;
                        int recoveredValue210 = (recoveredValue26 + 1);
                        joinrecoveredValue211: {
                  if (recoveredValue210 > arg5) {
                           
                           break joinrecoveredValue211;
                        } else {
                           byte recoveredValue213 = arg3[recoveredValue26];
                           int recoveredValue214 = (recoveredValue213 & 255);
                           long recoveredValue215 = recoveredValue13[recoveredValue214];
                           long recoveredValue216 = (recoveredValue209 + recoveredValue215);
                           long recoveredValue217 = recoveredValue216;
                           int recoveredValue218 = (recoveredValue27 + 1);
                           long recoveredValue219 = arg9[recoveredValue218];
                           int recoveredValue220 = (recoveredValue216 > recoveredValue219 ? 1 : recoveredValue216 == recoveredValue219 ? 0 : -1);
                           if (recoveredValue220 >= 0) {
                              
                              break joinrecoveredValue211;
                           } else {
                              int recoveredValue222 = (recoveredValue27 + 1);
                              arg9[recoveredValue222] = recoveredValue217;
                              int recoveredValue223 = (recoveredValue27 + 1);
                              arg8[recoveredValue223] = (char)(1);
                              
                              break joinrecoveredValue211;
                           }
                        }
                        }
                        int recoveredValue225 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u00AC_;
                        int recoveredValue226 = (arg5 - recoveredValue26);
                        int recoveredValue227 = java.lang.Math.min((int)(recoveredValue225), (int)(recoveredValue226));
                        int recoveredValue228 = recoveredValue227;
                        long recoveredValue229 = (arg6 + recoveredValue209);
                        long recoveredValue230 = recoveredValue229;
                        int recoveredValue231 = (recoveredValue27 + 3);
                        int recoveredValue232 = recoveredValue231;
                        int recoveredValue233 = 3;
                        int recoveredValue234 = (int)(recoveredValue232);
                        int recoveredValue235 = (int)(recoveredValue233);
                        int recoveredValue236 = (int)(3);
                        looprecoveredValue237: while (true) {
                           if (recoveredValue236 > recoveredValue228) {
                              int recoveredValue238 = recoveredValue26 + (1);
                              int recoveredValue239 = recoveredValue27 + (1);
                              int recoveredValue240 = (int)(recoveredValue238);
                              int recoveredValue241 = (int)(recoveredValue239);
                              int recoveredValue242 = (int)(recoveredValue238);
                              recoveredValue26 = recoveredValue240;
                              recoveredValue27 = recoveredValue241;
                              recoveredValue28 = recoveredValue242;
                              continue looprecoveredValue29;
                           } else {
                              long recoveredValue243 = arg9[recoveredValue234];
                              int recoveredValue244 = (recoveredValue243 > recoveredValue230 ? 1 : recoveredValue243 == recoveredValue230 ? 0 : -1);
                              joinrecoveredValue245: {
                        if (recoveredValue244 <= 0) {
                                 
                                 break joinrecoveredValue245;
                              } else {
                                 long recoveredValue247 = recoveredValue15[recoveredValue235];
                                 char recoveredValue248 = recoveredValue10[recoveredValue235];
                                 int recoveredValue249 = recoveredValue23[recoveredValue248];
                                 long recoveredValue250 = recoveredValue17[recoveredValue249];
                                 long recoveredValue251 = (recoveredValue247 + recoveredValue250);
                                 long recoveredValue252 = (recoveredValue209 + recoveredValue251);
                                 long recoveredValue253 = recoveredValue252;
                                 long recoveredValue254 = arg9[recoveredValue234];
                                 int recoveredValue255 = (recoveredValue254 > recoveredValue253 ? 1 : recoveredValue254 == recoveredValue253 ? 0 : -1);
                                 if (recoveredValue255 <= 0) {
                                    
                                    break joinrecoveredValue245;
                                 } else {
                                    arg9[recoveredValue234] = recoveredValue253;
                                    arg8[recoveredValue234] = (char)(recoveredValue235);
                                    
                                    break joinrecoveredValue245;
                                 }
                              }
                              }
                              int recoveredValue258 = recoveredValue234 + (1);
                              int recoveredValue259 = (recoveredValue235 + 1);
                              char recoveredValue260 = (char)(recoveredValue259);
                              char recoveredValue261 = recoveredValue260;
                              int recoveredValue262 = (int)(recoveredValue258);
                              int recoveredValue263 = (int)(recoveredValue261);
                              int recoveredValue264 = (int)(recoveredValue261);
                              recoveredValue234 = recoveredValue262;
                              recoveredValue235 = recoveredValue263;
                              recoveredValue236 = recoveredValue264;
                              continue looprecoveredValue237;
                           }
                        }
                     } else {
                        int recoveredValue265 = 0;
                        int recoveredValue266 = (int)(recoveredValue26);
                        int recoveredValue267 = (int)(recoveredValue27);
                        int recoveredValue268 = (int)(recoveredValue265);
                        int recoveredValue269 = (int)(0);
                        looprecoveredValue270: while (true) {
                           if (recoveredValue269 >= 258) {
                              com.spire.presentation.packages.sprpuz.spr_u250C__u25A1_((com.spire.presentation.packages.sprlsz)(arg0), (com.spire.presentation.packages.spryrz)(arg1), (int)(arg2), (com.spire.presentation.packages.sprbyz)(recoveredValue4), (byte[])(arg3), (int)(recoveredValue266), (int)(arg5), (int)(258), (char[])(recoveredValue10));
                              long recoveredValue271 = arg9[recoveredValue267];
                              long recoveredValue272 = recoveredValue271;
                              int recoveredValue273 = (recoveredValue266 + 1);
                              joinrecoveredValue274: {
                        if (recoveredValue273 > arg5) {
                                 
                                 break joinrecoveredValue274;
                              } else {
                                 byte recoveredValue276 = arg3[recoveredValue266];
                                 int recoveredValue277 = (recoveredValue276 & 255);
                                 long recoveredValue278 = recoveredValue13[recoveredValue277];
                                 long recoveredValue279 = (recoveredValue272 + recoveredValue278);
                                 long recoveredValue280 = recoveredValue279;
                                 int recoveredValue281 = (recoveredValue267 + 1);
                                 long recoveredValue282 = arg9[recoveredValue281];
                                 int recoveredValue283 = (recoveredValue279 > recoveredValue282 ? 1 : recoveredValue279 == recoveredValue282 ? 0 : -1);
                                 if (recoveredValue283 >= 0) {
                                    
                                    break joinrecoveredValue274;
                                 } else {
                                    int recoveredValue285 = (recoveredValue267 + 1);
                                    arg9[recoveredValue285] = recoveredValue280;
                                    int recoveredValue286 = (recoveredValue267 + 1);
                                    arg8[recoveredValue286] = (char)(1);
                                    
                                    break joinrecoveredValue274;
                                 }
                              }
                              }
                              int recoveredValue288 = ((com.spire.presentation.packages.sprlsz)(arg0)).spr_u00AC_;
                              int recoveredValue289 = (arg5 - recoveredValue266);
                              int recoveredValue290 = java.lang.Math.min((int)(recoveredValue288), (int)(recoveredValue289));
                              int recoveredValue291 = recoveredValue290;
                              long recoveredValue292 = (arg6 + recoveredValue272);
                              long recoveredValue293 = recoveredValue292;
                              int recoveredValue294 = (recoveredValue267 + 3);
                              int recoveredValue295 = recoveredValue294;
                              int recoveredValue296 = 3;
                              int recoveredValue297 = (int)(recoveredValue295);
                              int recoveredValue298 = (int)(recoveredValue296);
                              int recoveredValue299 = (int)(3);
                              looprecoveredValue300: while (true) {
                                 if (recoveredValue299 > recoveredValue291) {
                                    int recoveredValue301 = recoveredValue266 + (1);
                                    int recoveredValue302 = recoveredValue267 + (1);
                                    int recoveredValue303 = (int)(recoveredValue301);
                                    int recoveredValue304 = (int)(recoveredValue302);
                                    int recoveredValue305 = (int)(recoveredValue301);
                                    recoveredValue26 = recoveredValue303;
                                    recoveredValue27 = recoveredValue304;
                                    recoveredValue28 = recoveredValue305;
                                    continue looprecoveredValue29;
                                 } else {
                                    long recoveredValue306 = arg9[recoveredValue297];
                                    int recoveredValue307 = (recoveredValue306 > recoveredValue293 ? 1 : recoveredValue306 == recoveredValue293 ? 0 : -1);
                                    joinrecoveredValue308: {
                              if (recoveredValue307 <= 0) {
                                       
                                       break joinrecoveredValue308;
                                    } else {
                                       long recoveredValue310 = recoveredValue15[recoveredValue298];
                                       char recoveredValue311 = recoveredValue10[recoveredValue298];
                                       int recoveredValue312 = recoveredValue23[recoveredValue311];
                                       long recoveredValue313 = recoveredValue17[recoveredValue312];
                                       long recoveredValue314 = (recoveredValue310 + recoveredValue313);
                                       long recoveredValue315 = (recoveredValue272 + recoveredValue314);
                                       long recoveredValue316 = recoveredValue315;
                                       long recoveredValue317 = arg9[recoveredValue297];
                                       int recoveredValue318 = (recoveredValue317 > recoveredValue316 ? 1 : recoveredValue317 == recoveredValue316 ? 0 : -1);
                                       if (recoveredValue318 <= 0) {
                                          
                                          break joinrecoveredValue308;
                                       } else {
                                          arg9[recoveredValue297] = recoveredValue316;
                                          arg8[recoveredValue297] = (char)(recoveredValue298);
                                          
                                          break joinrecoveredValue308;
                                       }
                                    }
                                    }
                                    int recoveredValue321 = recoveredValue297 + (1);
                                    int recoveredValue322 = (recoveredValue298 + 1);
                                    char recoveredValue323 = (char)(recoveredValue322);
                                    char recoveredValue324 = recoveredValue323;
                                    int recoveredValue325 = (int)(recoveredValue321);
                                    int recoveredValue326 = (int)(recoveredValue324);
                                    int recoveredValue327 = (int)(recoveredValue324);
                                    recoveredValue297 = recoveredValue325;
                                    recoveredValue298 = recoveredValue326;
                                    recoveredValue299 = recoveredValue327;
                                    continue looprecoveredValue300;
                                 }
                              }
                           } else {
                              int recoveredValue328 = (recoveredValue267 + 258);
                              long recoveredValue329 = arg9[recoveredValue267];
                              long recoveredValue330 = (recoveredValue329 + recoveredValue21);
                              arg9[recoveredValue328] = recoveredValue330;
                              int recoveredValue331 = (recoveredValue267 + 258);
                              int recoveredValue332 = recoveredValue266 + (1);
                              arg8[recoveredValue331] = (char)(258);
                              int recoveredValue333 = recoveredValue267 + (1);
                              int recoveredValue334 = recoveredValue268 + (1);
                              ((com.spire.presentation.packages.sprbyz)(recoveredValue4)).spr_u2122__u2447_((byte[])(arg3), (int)(recoveredValue332), (int)(arg5));
                              int recoveredValue335 = (int)(recoveredValue332);
                              int recoveredValue336 = (int)(recoveredValue333);
                              int recoveredValue337 = (int)(recoveredValue334);
                              int recoveredValue338 = (int)(recoveredValue334);
                              recoveredValue266 = recoveredValue335;
                              recoveredValue267 = recoveredValue336;
                              recoveredValue268 = recoveredValue337;
                              recoveredValue269 = recoveredValue338;
                              continue looprecoveredValue270;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }
}
