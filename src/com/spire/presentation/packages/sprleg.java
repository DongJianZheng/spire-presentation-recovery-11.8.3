package com.spire.presentation.packages;

public class sprleg {
   public static final int spr_u2018_ = 16;
   public static final int spr_u2020_ = 65536;
   public static final int spr_u2026_ = 32;
   public static final int spr_u203C_ = 13312;
   public static final int spr_u201D_ = 32;
   public static final int spr_u2031_ = 32;

   public static int spr_u2523__u2243_/* $VF was: spr┣≃ */(sprptf sprptf, byte[] abyte, int i, byte[] abyte1, byte[] abyte2, byte[] abyte3, byte[] abyte4) {
      byte[] abyte7 = new byte[2097152];
      int j6 = 1;
      byte[] abyte5 = abyte7;
      int j1 = i;
      abyte7 = new byte[4194272];
      j6 = 1;
      byte[] abyte6 = abyte7;
      int k2 = 0;
      spr_u322E__u20DE__u2242_/* $VF was: spr㈮⃞≂ */(abyte5, abyte2);

      for (int k = 0; k2 < 65536; k2 = k) {
         sprptf.spr_u2530__u2242_/* $VF was: spr┰≂ */(abyte6, (65535 + k) * 32, abyte5, k++ * 32);
      }

      int i2;
      for (int l2 = i2 = 0; l2 < 16; l2 = ++i2) {
         long k1 = (1 << 16 - i2) - 1;
         long l1 = (1 << 16 - i2 - 1) - 1;

         int l;
         for (int i3 = l = 0; i3 < 1 << 16 - i2 - 1; i3 = l) {
            j6 = (int)((l1 + l) * 32L);
            int l5 = (int)((k1 + 2 * l) * 32L);
            int k6 = 2 * i2;
            l++;
            sprptf.spr_u2503__u2242_/* $VF was: spr┃≂ */(abyte6, j6, abyte6, l5, abyte3, k6 * 32);
         }
      }

      int j2;
      for (int j3 = j2 = 2016; j3 < 4064; j3 = j2) {
         int i6 = j1++;
         byte b0 = abyte6[j2];
         j2++;
         abyte[i6] = b0;
      }

      for (int k3 = i2 = 0; k3 < 32; k3 = ++i2) {
         int j = (abyte4[2 * i2] & 255) + ((abyte4[2 * i2 + 1] & 255) << 8);

         int i1;
         for (int l3 = i1 = 0; l3 < 32; l3 = i1) {
            int i5 = j1++;
            byte b1 = abyte5[j * 32 + i1];
            i1++;
            abyte[i5] = b1;
         }

         j += 65535;

         for (int i4 = j2 = 0; i4 < 10; i4 = j2) {
            j = (j & 1) != 0 ? j + 1 : j - 1;

            for (int j4 = i1 = 0; j4 < 32; j4 = i1) {
               int j5 = j1++;
               byte b2 = abyte6[j * 32 + i1];
               i1++;
               abyte[j5] = b2;
            }

            int k4 = j - 1;
            j2++;
            j = k4 / 2;
         }
      }

      for (int l4 = i2 = 0; l4 < 32; l4 = i2) {
         int k5 = i2;
         byte b3 = abyte6[i2];
         i2++;
         abyte1[k5] = b3;
      }

      return 13312;
   }

   public static void spr_u322E__u20DE__u2242_/* $VF was: spr㈮⃞≂ */(byte[] abyte, byte[] abyte1) {
      sprvtf.spr_u257F__u2242_/* $VF was: spr╿≂ */(abyte, 0, 2097152L, abyte1, 0);
   }

   public static int spr_u2579__u2242_(com.spire.presentation.packages.sprptf arg0, byte[] arg1, byte[] arg2, int arg3, byte[] arg4, byte[] arg5) {
      byte[] recoveredValue0 = new byte[1024];
      byte[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg3 + 2048);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(recoveredValue3);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= 32) {
            int recoveredValue9 = 0;
            int recoveredValue10 = (int)(recoveredValue9);
            int recoveredValue11 = (int)(0);
            looprecoveredValue12: while (true) {
               if (recoveredValue11 >= 32) {
                  int recoveredValue13 = 0;
                  int recoveredValue14 = (int)(recoveredValue13);
                  int recoveredValue15 = (int)(0);
                  looprecoveredValue16: while (true) {
                     if (recoveredValue15 >= 16) {
                        int recoveredValue17 = 0;
                        int recoveredValue18 = (int)(recoveredValue17);
                        int recoveredValue19 = (int)(0);
                        looprecoveredValue20: while (true) {
                           if (recoveredValue19 >= 8) {
                              int recoveredValue21 = 0;
                              int recoveredValue22 = (int)(recoveredValue21);
                              int recoveredValue23 = (int)(0);
                              looprecoveredValue24: while (true) {
                                 if (recoveredValue23 >= 4) {
                                    int recoveredValue25 = 0;
                                    int recoveredValue26 = (int)(recoveredValue25);
                                    int recoveredValue27 = (int)(0);
                                    looprecoveredValue28: while (true) {
                                       if (recoveredValue27 >= 2) {
                                          int recoveredValue29 = ((com.spire.presentation.packages.sprptf)(arg0)).spr_u2503__u2242_((byte[])(arg1), (int)(0), (byte[])(recoveredValue1), (int)(0), (byte[])(arg4), (int)(960));
                                          return (int)(0);
                                       } else {
                                          int recoveredValue30 = (recoveredValue26 * 32);
                                          int recoveredValue31 = (2 * recoveredValue26);
                                          int recoveredValue32 = (recoveredValue31 * 32);
                                          int recoveredValue33 = recoveredValue26 + (1);
                                          int recoveredValue34 = ((com.spire.presentation.packages.sprptf)(arg0)).spr_u2503__u2242_((byte[])(recoveredValue1), (int)(recoveredValue30), (byte[])(recoveredValue1), (int)(recoveredValue32), (byte[])(arg4), (int)(896));
                                          int recoveredValue35 = (int)(recoveredValue33);
                                          int recoveredValue36 = (int)(recoveredValue33);
                                          recoveredValue26 = recoveredValue35;
                                          recoveredValue27 = recoveredValue36;
                                          continue looprecoveredValue28;
                                       }
                                    }
                                 } else {
                                    int recoveredValue37 = (recoveredValue22 * 32);
                                    int recoveredValue38 = (2 * recoveredValue22);
                                    int recoveredValue39 = (recoveredValue38 * 32);
                                    int recoveredValue40 = recoveredValue22 + (1);
                                    int recoveredValue41 = ((com.spire.presentation.packages.sprptf)(arg0)).spr_u2503__u2242_((byte[])(recoveredValue1), (int)(recoveredValue37), (byte[])(recoveredValue1), (int)(recoveredValue39), (byte[])(arg4), (int)(832));
                                    int recoveredValue42 = (int)(recoveredValue40);
                                    int recoveredValue43 = (int)(recoveredValue40);
                                    recoveredValue22 = recoveredValue42;
                                    recoveredValue23 = recoveredValue43;
                                    continue looprecoveredValue24;
                                 }
                              }
                           } else {
                              int recoveredValue44 = (recoveredValue18 * 32);
                              int recoveredValue45 = (2 * recoveredValue18);
                              int recoveredValue46 = (recoveredValue45 * 32);
                              int recoveredValue47 = recoveredValue18 + (1);
                              int recoveredValue48 = ((com.spire.presentation.packages.sprptf)(arg0)).spr_u2503__u2242_((byte[])(recoveredValue1), (int)(recoveredValue44), (byte[])(recoveredValue1), (int)(recoveredValue46), (byte[])(arg4), (int)(768));
                              int recoveredValue49 = (int)(recoveredValue47);
                              int recoveredValue50 = (int)(recoveredValue47);
                              recoveredValue18 = recoveredValue49;
                              recoveredValue19 = recoveredValue50;
                              continue looprecoveredValue20;
                           }
                        }
                     } else {
                        int recoveredValue51 = (recoveredValue14 * 32);
                        int recoveredValue52 = (2 * recoveredValue14);
                        int recoveredValue53 = (recoveredValue52 * 32);
                        int recoveredValue54 = recoveredValue14 + (1);
                        int recoveredValue55 = ((com.spire.presentation.packages.sprptf)(arg0)).spr_u2503__u2242_((byte[])(recoveredValue1), (int)(recoveredValue51), (byte[])(recoveredValue1), (int)(recoveredValue53), (byte[])(arg4), (int)(704));
                        int recoveredValue56 = (int)(recoveredValue54);
                        int recoveredValue57 = (int)(recoveredValue54);
                        recoveredValue14 = recoveredValue56;
                        recoveredValue15 = recoveredValue57;
                        continue looprecoveredValue16;
                     }
                  }
               } else {
                  int recoveredValue58 = (recoveredValue10 * 32);
                  int recoveredValue59 = (2 * recoveredValue10);
                  int recoveredValue60 = (recoveredValue59 * 32);
                  int recoveredValue61 = (arg3 + recoveredValue60);
                  int recoveredValue62 = recoveredValue10 + (1);
                  int recoveredValue63 = ((com.spire.presentation.packages.sprptf)(arg0)).spr_u2503__u2242_((byte[])(recoveredValue1), (int)(recoveredValue58), (byte[])(arg2), (int)(recoveredValue61), (byte[])(arg4), (int)(640));
                  int recoveredValue64 = (int)(recoveredValue62);
                  int recoveredValue65 = (int)(recoveredValue62);
                  recoveredValue10 = recoveredValue64;
                  recoveredValue11 = recoveredValue65;
                  continue looprecoveredValue12;
               }
            }
         } else {
            int recoveredValue66 = (2 * recoveredValue5);
            byte recoveredValue67 = arg5[recoveredValue66];
            int recoveredValue68 = (recoveredValue67 & 255);
            int recoveredValue69 = (2 * recoveredValue5);
            int recoveredValue70 = (recoveredValue69 + 1);
            byte recoveredValue71 = arg5[recoveredValue70];
            int recoveredValue72 = (recoveredValue71 & 255);
            int recoveredValue73 = (recoveredValue72 << 8);
            int recoveredValue74 = (recoveredValue68 + recoveredValue73);
            int recoveredValue75 = recoveredValue74;
            int recoveredValue76 = (recoveredValue74 & 1);
            if (recoveredValue76 != 0) {
               int recoveredValue77 = ((com.spire.presentation.packages.sprptf)(arg0)).spr_u2530__u2242_((byte[])(recoveredValue1), (int)(32), (byte[])(arg2), (int)(recoveredValue6));
               int recoveredValue78 = 0;
               int recoveredValue79 = (int)(recoveredValue78);
               int recoveredValue80 = (int)(recoveredValue78);
               looprecoveredValue81: while (true) {
                  if (recoveredValue80 >= 32) {
                     int recoveredValue82 = recoveredValue6 + (64);
                     int recoveredValue83 = 1;
                     int recoveredValue84 = (int)(recoveredValue75);
                     int recoveredValue85 = (int)(recoveredValue83);
                     int recoveredValue86 = (int)(recoveredValue79);
                     int recoveredValue87 = (int)(recoveredValue82);
                     int recoveredValue88 = (int)(1);
                     looprecoveredValue89: while (true) {
                        if (recoveredValue88 >= 10) {
                           int recoveredValue90 = (recoveredValue84 >>> 1);
                           int recoveredValue91 = recoveredValue90;
                           int recoveredValue92 = ((com.spire.presentation.packages.sprptf)(arg0)).spr_u2503__u2242_((byte[])(recoveredValue1), (int)(0), (byte[])(recoveredValue1), (int)(0), (byte[])(arg4), (int)(576));
                           int recoveredValue93 = 0;
                           int recoveredValue94 = (int)(recoveredValue93);
                           int recoveredValue95 = (int)(recoveredValue93);
                           looprecoveredValue96: while (true) {
                              if (recoveredValue95 >= 32) {
                                 int recoveredValue97 = recoveredValue5 + (1);
                                 int recoveredValue98 = (int)(recoveredValue97);
                                 int recoveredValue99 = (int)(recoveredValue87);
                                 int recoveredValue100 = (int)(recoveredValue97);
                                 recoveredValue5 = recoveredValue98;
                                 recoveredValue6 = recoveredValue99;
                                 recoveredValue7 = recoveredValue100;
                                 continue looprecoveredValue8;
                              } else {
                                 int recoveredValue101 = (recoveredValue91 * 32);
                                 int recoveredValue102 = (arg3 + recoveredValue101);
                                 int recoveredValue103 = (recoveredValue102 + recoveredValue94);
                                 byte recoveredValue104 = arg2[recoveredValue103];
                                 byte recoveredValue105 = recoveredValue1[recoveredValue94];
                                 if (recoveredValue104 == recoveredValue105) {
                                    int recoveredValue106 = recoveredValue94 + (1);
                                    int recoveredValue107 = (int)(recoveredValue106);
                                    int recoveredValue108 = (int)(recoveredValue106);
                                    recoveredValue94 = recoveredValue107;
                                    recoveredValue95 = recoveredValue108;
                                    continue looprecoveredValue96;
                                 } else {
                                    int recoveredValue109 = 0;
                                    int recoveredValue110 = (int)(recoveredValue109);
                                    int recoveredValue111 = (int)(0);
                                    looprecoveredValue112: while (true) {
                                       if (recoveredValue111 >= 32) {
                                          return (int)(-1);
                                       } else {
                                          int recoveredValue113 = recoveredValue110 + (1);
                                          arg1[recoveredValue110] = (byte)(0);
                                          int recoveredValue114 = (int)(recoveredValue113);
                                          int recoveredValue115 = (int)(recoveredValue113);
                                          recoveredValue110 = recoveredValue114;
                                          recoveredValue111 = recoveredValue115;
                                          continue looprecoveredValue112;
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue116 = (recoveredValue84 >>> 1);
                           int recoveredValue117 = recoveredValue116;
                           int recoveredValue118 = (recoveredValue116 & 1);
                           if (recoveredValue118 != 0) {
                              int recoveredValue119 = (recoveredValue85 - 1);
                              int recoveredValue120 = (2 * recoveredValue119);
                              int recoveredValue121 = (recoveredValue120 * 32);
                              int recoveredValue122 = ((com.spire.presentation.packages.sprptf)(arg0)).spr_u2503__u2242_((byte[])(recoveredValue1), (int)(32), (byte[])(recoveredValue1), (int)(0), (byte[])(arg4), (int)(recoveredValue121));
                              int recoveredValue123 = 0;
                              int recoveredValue124 = (int)(recoveredValue123);
                              int recoveredValue125 = (int)(recoveredValue123);
                              looprecoveredValue126: while (true) {
                                 if (recoveredValue125 >= 32) {
                                    int recoveredValue127 = recoveredValue87 + (32);
                                    int recoveredValue128 = recoveredValue85 + (1);
                                    int recoveredValue129 = (int)(recoveredValue117);
                                    int recoveredValue130 = (int)(recoveredValue128);
                                    int recoveredValue131 = (int)(recoveredValue124);
                                    int recoveredValue132 = (int)(recoveredValue127);
                                    int recoveredValue133 = (int)(recoveredValue128);
                                    recoveredValue84 = recoveredValue129;
                                    recoveredValue85 = recoveredValue130;
                                    recoveredValue86 = recoveredValue131;
                                    recoveredValue87 = recoveredValue132;
                                    recoveredValue88 = recoveredValue133;
                                    continue looprecoveredValue89;
                                 } else {
                                    int recoveredValue134 = (recoveredValue87 + recoveredValue124);
                                    byte recoveredValue135 = arg2[recoveredValue134];
                                    int recoveredValue136 = recoveredValue124 + (1);
                                    recoveredValue1[recoveredValue124] = recoveredValue135;
                                    int recoveredValue137 = (int)(recoveredValue136);
                                    int recoveredValue138 = (int)(recoveredValue136);
                                    recoveredValue124 = recoveredValue137;
                                    recoveredValue125 = recoveredValue138;
                                    continue looprecoveredValue126;
                                 }
                              }
                           } else {
                              int recoveredValue139 = (recoveredValue85 - 1);
                              int recoveredValue140 = (2 * recoveredValue139);
                              int recoveredValue141 = (recoveredValue140 * 32);
                              int recoveredValue142 = ((com.spire.presentation.packages.sprptf)(arg0)).spr_u2503__u2242_((byte[])(recoveredValue1), (int)(0), (byte[])(recoveredValue1), (int)(0), (byte[])(arg4), (int)(recoveredValue141));
                              int recoveredValue143 = 0;
                              int recoveredValue144 = (int)(recoveredValue143);
                              int recoveredValue145 = (int)(recoveredValue143);
                              looprecoveredValue146: while (true) {
                                 if (recoveredValue145 >= 32) {
                                    int recoveredValue147 = recoveredValue87 + (32);
                                    int recoveredValue148 = recoveredValue85 + (1);
                                    int recoveredValue149 = (int)(recoveredValue117);
                                    int recoveredValue150 = (int)(recoveredValue148);
                                    int recoveredValue151 = (int)(recoveredValue144);
                                    int recoveredValue152 = (int)(recoveredValue147);
                                    int recoveredValue153 = (int)(recoveredValue148);
                                    recoveredValue84 = recoveredValue149;
                                    recoveredValue85 = recoveredValue150;
                                    recoveredValue86 = recoveredValue151;
                                    recoveredValue87 = recoveredValue152;
                                    recoveredValue88 = recoveredValue153;
                                    continue looprecoveredValue89;
                                 } else {
                                    int recoveredValue154 = (32 + recoveredValue144);
                                    int recoveredValue155 = (recoveredValue87 + recoveredValue144);
                                    byte recoveredValue156 = arg2[recoveredValue155];
                                    int recoveredValue157 = recoveredValue144 + (1);
                                    recoveredValue1[recoveredValue154] = recoveredValue156;
                                    int recoveredValue158 = (int)(recoveredValue157);
                                    int recoveredValue159 = (int)(recoveredValue157);
                                    recoveredValue144 = recoveredValue158;
                                    recoveredValue145 = recoveredValue159;
                                    continue looprecoveredValue146;
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue160 = (recoveredValue6 + 32);
                     int recoveredValue161 = (recoveredValue160 + recoveredValue79);
                     byte recoveredValue162 = arg2[recoveredValue161];
                     int recoveredValue163 = recoveredValue79 + (1);
                     recoveredValue1[recoveredValue79] = recoveredValue162;
                     int recoveredValue164 = (int)(recoveredValue163);
                     int recoveredValue165 = (int)(recoveredValue163);
                     recoveredValue79 = recoveredValue164;
                     recoveredValue80 = recoveredValue165;
                     continue looprecoveredValue81;
                  }
               }
            } else {
               int recoveredValue166 = ((com.spire.presentation.packages.sprptf)(arg0)).spr_u2530__u2242_((byte[])(recoveredValue1), (int)(0), (byte[])(arg2), (int)(recoveredValue6));
               int recoveredValue167 = 0;
               int recoveredValue168 = (int)(recoveredValue167);
               int recoveredValue169 = (int)(recoveredValue167);
               looprecoveredValue170: while (true) {
                  if (recoveredValue169 >= 32) {
                     int recoveredValue171 = recoveredValue6 + (64);
                     int recoveredValue172 = 1;
                     int recoveredValue173 = (int)(recoveredValue75);
                     int recoveredValue174 = (int)(recoveredValue172);
                     int recoveredValue175 = (int)(recoveredValue168);
                     int recoveredValue176 = (int)(recoveredValue171);
                     int recoveredValue177 = (int)(1);
                     looprecoveredValue178: while (true) {
                        if (recoveredValue177 >= 10) {
                           int recoveredValue179 = (recoveredValue173 >>> 1);
                           int recoveredValue180 = recoveredValue179;
                           int recoveredValue181 = ((com.spire.presentation.packages.sprptf)(arg0)).spr_u2503__u2242_((byte[])(recoveredValue1), (int)(0), (byte[])(recoveredValue1), (int)(0), (byte[])(arg4), (int)(576));
                           int recoveredValue182 = 0;
                           int recoveredValue183 = (int)(recoveredValue182);
                           int recoveredValue184 = (int)(recoveredValue182);
                           looprecoveredValue185: while (true) {
                              if (recoveredValue184 >= 32) {
                                 int recoveredValue186 = recoveredValue5 + (1);
                                 int recoveredValue187 = (int)(recoveredValue186);
                                 int recoveredValue188 = (int)(recoveredValue176);
                                 int recoveredValue189 = (int)(recoveredValue186);
                                 recoveredValue5 = recoveredValue187;
                                 recoveredValue6 = recoveredValue188;
                                 recoveredValue7 = recoveredValue189;
                                 continue looprecoveredValue8;
                              } else {
                                 int recoveredValue190 = (recoveredValue180 * 32);
                                 int recoveredValue191 = (arg3 + recoveredValue190);
                                 int recoveredValue192 = (recoveredValue191 + recoveredValue183);
                                 byte recoveredValue193 = arg2[recoveredValue192];
                                 byte recoveredValue194 = recoveredValue1[recoveredValue183];
                                 if (recoveredValue193 == recoveredValue194) {
                                    int recoveredValue195 = recoveredValue183 + (1);
                                    int recoveredValue196 = (int)(recoveredValue195);
                                    int recoveredValue197 = (int)(recoveredValue195);
                                    recoveredValue183 = recoveredValue196;
                                    recoveredValue184 = recoveredValue197;
                                    continue looprecoveredValue185;
                                 } else {
                                    int recoveredValue198 = 0;
                                    int recoveredValue199 = (int)(recoveredValue198);
                                    int recoveredValue200 = (int)(0);
                                    looprecoveredValue201: while (true) {
                                       if (recoveredValue200 >= 32) {
                                          return (int)(-1);
                                       } else {
                                          int recoveredValue202 = recoveredValue199 + (1);
                                          arg1[recoveredValue199] = (byte)(0);
                                          int recoveredValue203 = (int)(recoveredValue202);
                                          int recoveredValue204 = (int)(recoveredValue202);
                                          recoveredValue199 = recoveredValue203;
                                          recoveredValue200 = recoveredValue204;
                                          continue looprecoveredValue201;
                                       }
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue205 = (recoveredValue173 >>> 1);
                           int recoveredValue206 = recoveredValue205;
                           int recoveredValue207 = (recoveredValue205 & 1);
                           if (recoveredValue207 != 0) {
                              int recoveredValue208 = (recoveredValue174 - 1);
                              int recoveredValue209 = (2 * recoveredValue208);
                              int recoveredValue210 = (recoveredValue209 * 32);
                              int recoveredValue211 = ((com.spire.presentation.packages.sprptf)(arg0)).spr_u2503__u2242_((byte[])(recoveredValue1), (int)(32), (byte[])(recoveredValue1), (int)(0), (byte[])(arg4), (int)(recoveredValue210));
                              int recoveredValue212 = 0;
                              int recoveredValue213 = (int)(recoveredValue212);
                              int recoveredValue214 = (int)(recoveredValue212);
                              looprecoveredValue215: while (true) {
                                 if (recoveredValue214 >= 32) {
                                    int recoveredValue216 = recoveredValue176 + (32);
                                    int recoveredValue217 = recoveredValue174 + (1);
                                    int recoveredValue218 = (int)(recoveredValue206);
                                    int recoveredValue219 = (int)(recoveredValue217);
                                    int recoveredValue220 = (int)(recoveredValue213);
                                    int recoveredValue221 = (int)(recoveredValue216);
                                    int recoveredValue222 = (int)(recoveredValue217);
                                    recoveredValue173 = recoveredValue218;
                                    recoveredValue174 = recoveredValue219;
                                    recoveredValue175 = recoveredValue220;
                                    recoveredValue176 = recoveredValue221;
                                    recoveredValue177 = recoveredValue222;
                                    continue looprecoveredValue178;
                                 } else {
                                    int recoveredValue223 = (recoveredValue176 + recoveredValue213);
                                    byte recoveredValue224 = arg2[recoveredValue223];
                                    int recoveredValue225 = recoveredValue213 + (1);
                                    recoveredValue1[recoveredValue213] = recoveredValue224;
                                    int recoveredValue226 = (int)(recoveredValue225);
                                    int recoveredValue227 = (int)(recoveredValue225);
                                    recoveredValue213 = recoveredValue226;
                                    recoveredValue214 = recoveredValue227;
                                    continue looprecoveredValue215;
                                 }
                              }
                           } else {
                              int recoveredValue228 = (recoveredValue174 - 1);
                              int recoveredValue229 = (2 * recoveredValue228);
                              int recoveredValue230 = (recoveredValue229 * 32);
                              int recoveredValue231 = ((com.spire.presentation.packages.sprptf)(arg0)).spr_u2503__u2242_((byte[])(recoveredValue1), (int)(0), (byte[])(recoveredValue1), (int)(0), (byte[])(arg4), (int)(recoveredValue230));
                              int recoveredValue232 = 0;
                              int recoveredValue233 = (int)(recoveredValue232);
                              int recoveredValue234 = (int)(recoveredValue232);
                              looprecoveredValue235: while (true) {
                                 if (recoveredValue234 >= 32) {
                                    int recoveredValue236 = recoveredValue176 + (32);
                                    int recoveredValue237 = recoveredValue174 + (1);
                                    int recoveredValue238 = (int)(recoveredValue206);
                                    int recoveredValue239 = (int)(recoveredValue237);
                                    int recoveredValue240 = (int)(recoveredValue233);
                                    int recoveredValue241 = (int)(recoveredValue236);
                                    int recoveredValue242 = (int)(recoveredValue237);
                                    recoveredValue173 = recoveredValue238;
                                    recoveredValue174 = recoveredValue239;
                                    recoveredValue175 = recoveredValue240;
                                    recoveredValue176 = recoveredValue241;
                                    recoveredValue177 = recoveredValue242;
                                    continue looprecoveredValue178;
                                 } else {
                                    int recoveredValue243 = (32 + recoveredValue233);
                                    int recoveredValue244 = (recoveredValue176 + recoveredValue233);
                                    byte recoveredValue245 = arg2[recoveredValue244];
                                    int recoveredValue246 = recoveredValue233 + (1);
                                    recoveredValue1[recoveredValue243] = recoveredValue245;
                                    int recoveredValue247 = (int)(recoveredValue246);
                                    int recoveredValue248 = (int)(recoveredValue246);
                                    recoveredValue233 = recoveredValue247;
                                    recoveredValue234 = recoveredValue248;
                                    continue looprecoveredValue235;
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue249 = (32 + recoveredValue168);
                     int recoveredValue250 = (recoveredValue6 + 32);
                     int recoveredValue251 = (recoveredValue250 + recoveredValue168);
                     byte recoveredValue252 = arg2[recoveredValue251];
                     int recoveredValue253 = recoveredValue168 + (1);
                     recoveredValue1[recoveredValue249] = recoveredValue252;
                     int recoveredValue254 = (int)(recoveredValue253);
                     int recoveredValue255 = (int)(recoveredValue253);
                     recoveredValue168 = recoveredValue254;
                     recoveredValue169 = recoveredValue255;
                     continue looprecoveredValue170;
                  }
               }
            }
         }
      }
   }
}
