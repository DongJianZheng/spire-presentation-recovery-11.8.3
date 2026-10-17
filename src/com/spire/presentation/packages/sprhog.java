package com.spire.presentation.packages;

public class sprhog extends sprphg {
   @Override
   public void spr_u251B__u2327_/* $VF was: spr┛⌧ */(short[] ashort, byte[] abyte) {
      byte[][] abyte1 = new byte[this.spr_u2031_][(1 << this.spr_u2031_) / 8];

      int i;
      int j;
      for (int j2 = i = 0; j2 < this.spr_u2031_; j2 = ++i) {
         for (int k = j = 0; k < (1 << this.spr_u2031_) / 8; k = j) {
            abyte1[i][j++] = 0;
         }
      }

      for (int l = i = 0; l < 1 << this.spr_u2031_; l = ++i) {
         short short1 = sprbfg.spr_u224C__u2328_/* $VF was: spr≌⌨ */((short)i, this.spr_u2031_);

         for (int i1 = j = 0; i1 < this.spr_u2031_; i1 = j) {
            byte[] abyte2 = abyte1[j];
            int i2 = i / 8;
            byte b0 = (byte)(abyte2[i / 8] | (short1 >> j & 1) << i % 8);
            j++;
            abyte2[i2] = b0;
         }
      }

      for (int j1 = i = 0; j1 < this.spr_u2031_; j1 = i) {
         byte[] abyte3 = abyte1[i];
         i++;
         this.spr_u2553__u2327_/* $VF was: spr╓⌧ */(abyte3, abyte, 0);
      }

      for (int k1 = i = 0; k1 < this.spr_u2026_; k1 = ++i) {
         ashort[i] = 0;

         for (int l1 = j = this.spr_u2031_ - 1; l1 >= 0; l1 = j) {
            ashort[i] = (short)(ashort[i] << 1);
            short short2 = (short)(ashort[i] | abyte1[j][i / 8] >> i % 8 & 1);
            j--;
            ashort[i] = short2;
         }
      }
   }

   public sprhog(int i, int j, int k) {
      super(i, j, k);
   }

   public static void spr_u2514__u2327_/* $VF was: spr└⌧ */(long[] along, long[] along1, int i) {
      int i1 = 0;
      int l = 1 << i;

      int j;
      int k;
      for (int l1 = j = 0; l1 < 64; l1 = j += l * 2) {
         for (int k1 = k = j; k1 < j + l; k1 = k) {
            long j1 = (along[k + 0] ^ along[k + l]) & along1[i1];
            i1++;
            along[k + 0] = along[k + 0] ^ j1;
            int i2 = k + l;
            long j2 = along[k + l] ^ j1;
            k++;
            along[i2] = j2;
         }
      }
   }

   private void spr_u2553__u2327_(byte[] arg0, byte[] arg1, int arg2) {
      long[] recoveredValue0 = new long[64];
      long[] recoveredValue1 = recoveredValue0;
      long[] recoveredValue2 = new long[64];
      long[] recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= 64) {
            if (arg2 != 0) {
               int recoveredValue8 = -256;
               int recoveredValue9 = ((com.spire.presentation.packages.sprphg)(this)).spr_u203C_;
               int recoveredValue10 = (recoveredValue9 * 2);
               int recoveredValue11 = (recoveredValue10 + 40);
               int recoveredValue12 = ((com.spire.presentation.packages.sprphg)(this)).spr_u2031_;
               int recoveredValue13 = (2 * recoveredValue12);
               int recoveredValue14 = (recoveredValue13 - 2);
               int recoveredValue15 = (recoveredValue14 * 256);
               int recoveredValue16 = (recoveredValue11 + recoveredValue15);
               int recoveredValue17 = recoveredValue16;
               com.spire.presentation.packages.sprhog.spr_u2595__u2327_((long[])(recoveredValue1), (long[])(recoveredValue1));
               int recoveredValue18 = 0;
               int recoveredValue19 = (int)(recoveredValue5);
               int recoveredValue20 = (int)(recoveredValue17);
               int recoveredValue21 = (int)(recoveredValue18);
               int recoveredValue22 = (int)(0);
               looprecoveredValue23: while (true) {
                  if (recoveredValue22 > 5) {
                     com.spire.presentation.packages.sprhog.spr_u2595__u2327_((long[])(recoveredValue1), (long[])(recoveredValue1));
                     int recoveredValue24 = 0;
                     int recoveredValue25 = (int)(recoveredValue19);
                     int recoveredValue26 = (int)(recoveredValue20);
                     int recoveredValue27 = (int)(recoveredValue24);
                     int recoveredValue28 = (int)(0);
                     looprecoveredValue29: while (true) {
                        if (recoveredValue28 > 5) {
                           int recoveredValue30 = 4;
                           int recoveredValue31 = (int)(recoveredValue25);
                           int recoveredValue32 = (int)(recoveredValue26);
                           int recoveredValue33 = (int)(recoveredValue30);
                           int recoveredValue34 = (int)(4);
                           looprecoveredValue35: while (true) {
                              if (recoveredValue34 < 0) {
                                 com.spire.presentation.packages.sprhog.spr_u2595__u2327_((long[])(recoveredValue1), (long[])(recoveredValue1));
                                 int recoveredValue36 = 5;
                                 int recoveredValue37 = (int)(recoveredValue31);
                                 int recoveredValue38 = (int)(recoveredValue32);
                                 int recoveredValue39 = (int)(recoveredValue36);
                                 int recoveredValue40 = (int)(5);
                                 looprecoveredValue41: while (true) {
                                    if (recoveredValue40 < 0) {
                                       com.spire.presentation.packages.sprhog.spr_u2595__u2327_((long[])(recoveredValue1), (long[])(recoveredValue1));
                                       int recoveredValue42 = 0;
                                       int recoveredValue43 = (int)(recoveredValue42);
                                       int recoveredValue44 = (int)(0);
                                       looprecoveredValue45: while (true) {
                                          if (recoveredValue44 >= 64) {
                                             return;
                                          } else {
                                             int recoveredValue46 = (recoveredValue43 * 8);
                                             int recoveredValue47 = recoveredValue43 + (1);
                                             long recoveredValue48 = recoveredValue1[recoveredValue43];
                                             com.spire.presentation.packages.sprbfg.spr_u2120__u2247_((byte[])(arg0), (int)(recoveredValue46), (long)(recoveredValue48));
                                             int recoveredValue49 = (int)(recoveredValue47);
                                             int recoveredValue50 = (int)(recoveredValue47);
                                             recoveredValue43 = recoveredValue49;
                                             recoveredValue44 = recoveredValue50;
                                             continue looprecoveredValue45;
                                          }
                                       }
                                    } else {
                                       int recoveredValue51 = 0;
                                       int recoveredValue52 = (int)(recoveredValue51);
                                       int recoveredValue53 = (int)(0);
                                       looprecoveredValue54: while (true) {
                                          if (recoveredValue53 >= 64) {
                                             com.spire.presentation.packages.sprhog.spr_u2595__u2327_((long[])(recoveredValue3), (long[])(recoveredValue3));
                                             com.spire.presentation.packages.sprhog.spr_u2514__u2327_((long[])(recoveredValue1), (long[])(recoveredValue3), (int)(recoveredValue39));
                                             int recoveredValue55 = recoveredValue39 + (-1);
                                             int recoveredValue56 = (recoveredValue38 + recoveredValue8);
                                             int recoveredValue57 = recoveredValue56;
                                             int recoveredValue58 = (int)(recoveredValue52);
                                             int recoveredValue59 = (int)(recoveredValue57);
                                             int recoveredValue60 = (int)(recoveredValue55);
                                             int recoveredValue61 = (int)(recoveredValue55);
                                             recoveredValue37 = recoveredValue58;
                                             recoveredValue38 = recoveredValue59;
                                             recoveredValue39 = recoveredValue60;
                                             recoveredValue40 = recoveredValue61;
                                             continue looprecoveredValue41;
                                          } else {
                                             int recoveredValue62 = (recoveredValue52 * 4);
                                             int recoveredValue63 = (recoveredValue38 + recoveredValue62);
                                             int recoveredValue64 = com.spire.presentation.packages.sprbfg.spr_u251F__u2247_((byte[])(arg1), (int)(recoveredValue63));
                                             long recoveredValue65 = (long)(recoveredValue64);
                                             int recoveredValue66 = recoveredValue52 + (1);
                                             recoveredValue3[recoveredValue52] = recoveredValue65;
                                             int recoveredValue67 = (int)(recoveredValue66);
                                             int recoveredValue68 = (int)(recoveredValue66);
                                             recoveredValue52 = recoveredValue67;
                                             recoveredValue53 = recoveredValue68;
                                             continue looprecoveredValue54;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue69 = 0;
                                 int recoveredValue70 = (int)(recoveredValue69);
                                 int recoveredValue71 = (int)(0);
                                 looprecoveredValue72: while (true) {
                                    if (recoveredValue71 >= 32) {
                                       com.spire.presentation.packages.sprhog.spr_u2514__u2327_((long[])(recoveredValue1), (long[])(recoveredValue3), (int)(recoveredValue33));
                                       int recoveredValue73 = recoveredValue33 + (-1);
                                       int recoveredValue74 = (recoveredValue32 + recoveredValue8);
                                       int recoveredValue75 = recoveredValue74;
                                       int recoveredValue76 = (int)(recoveredValue70);
                                       int recoveredValue77 = (int)(recoveredValue75);
                                       int recoveredValue78 = (int)(recoveredValue73);
                                       int recoveredValue79 = (int)(recoveredValue73);
                                       recoveredValue31 = recoveredValue76;
                                       recoveredValue32 = recoveredValue77;
                                       recoveredValue33 = recoveredValue78;
                                       recoveredValue34 = recoveredValue79;
                                       continue looprecoveredValue35;
                                    } else {
                                       int recoveredValue80 = (recoveredValue70 * 8);
                                       int recoveredValue81 = (recoveredValue32 + recoveredValue80);
                                       long recoveredValue82 = com.spire.presentation.packages.sprbfg.spr_u2545__u2328_((byte[])(arg1), (int)(recoveredValue81));
                                       int recoveredValue83 = recoveredValue70 + (1);
                                       recoveredValue3[recoveredValue70] = recoveredValue82;
                                       int recoveredValue84 = (int)(recoveredValue83);
                                       int recoveredValue85 = (int)(recoveredValue83);
                                       recoveredValue70 = recoveredValue84;
                                       recoveredValue71 = recoveredValue85;
                                       continue looprecoveredValue72;
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue86 = 0;
                           int recoveredValue87 = (int)(recoveredValue86);
                           int recoveredValue88 = (int)(0);
                           looprecoveredValue89: while (true) {
                              if (recoveredValue88 >= 32) {
                                 com.spire.presentation.packages.sprhog.spr_u2514__u2327_((long[])(recoveredValue1), (long[])(recoveredValue3), (int)(recoveredValue27));
                                 int recoveredValue90 = recoveredValue27 + (1);
                                 int recoveredValue91 = (recoveredValue26 + recoveredValue8);
                                 int recoveredValue92 = recoveredValue91;
                                 int recoveredValue93 = (int)(recoveredValue87);
                                 int recoveredValue94 = (int)(recoveredValue92);
                                 int recoveredValue95 = (int)(recoveredValue90);
                                 int recoveredValue96 = (int)(recoveredValue90);
                                 recoveredValue25 = recoveredValue93;
                                 recoveredValue26 = recoveredValue94;
                                 recoveredValue27 = recoveredValue95;
                                 recoveredValue28 = recoveredValue96;
                                 continue looprecoveredValue29;
                              } else {
                                 int recoveredValue97 = (recoveredValue87 * 8);
                                 int recoveredValue98 = (recoveredValue26 + recoveredValue97);
                                 long recoveredValue99 = com.spire.presentation.packages.sprbfg.spr_u2545__u2328_((byte[])(arg1), (int)(recoveredValue98));
                                 int recoveredValue100 = recoveredValue87 + (1);
                                 recoveredValue3[recoveredValue87] = recoveredValue99;
                                 int recoveredValue101 = (int)(recoveredValue100);
                                 int recoveredValue102 = (int)(recoveredValue100);
                                 recoveredValue87 = recoveredValue101;
                                 recoveredValue88 = recoveredValue102;
                                 continue looprecoveredValue89;
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue103 = 0;
                     int recoveredValue104 = (int)(recoveredValue103);
                     int recoveredValue105 = (int)(0);
                     looprecoveredValue106: while (true) {
                        if (recoveredValue105 >= 64) {
                           com.spire.presentation.packages.sprhog.spr_u2595__u2327_((long[])(recoveredValue3), (long[])(recoveredValue3));
                           com.spire.presentation.packages.sprhog.spr_u2514__u2327_((long[])(recoveredValue1), (long[])(recoveredValue3), (int)(recoveredValue21));
                           int recoveredValue107 = recoveredValue21 + (1);
                           int recoveredValue108 = (recoveredValue20 + recoveredValue8);
                           int recoveredValue109 = recoveredValue108;
                           int recoveredValue110 = (int)(recoveredValue104);
                           int recoveredValue111 = (int)(recoveredValue109);
                           int recoveredValue112 = (int)(recoveredValue107);
                           int recoveredValue113 = (int)(recoveredValue107);
                           recoveredValue19 = recoveredValue110;
                           recoveredValue20 = recoveredValue111;
                           recoveredValue21 = recoveredValue112;
                           recoveredValue22 = recoveredValue113;
                           continue looprecoveredValue23;
                        } else {
                           int recoveredValue114 = (recoveredValue104 * 4);
                           int recoveredValue115 = (recoveredValue20 + recoveredValue114);
                           int recoveredValue116 = com.spire.presentation.packages.sprbfg.spr_u251F__u2247_((byte[])(arg1), (int)(recoveredValue115));
                           long recoveredValue117 = (long)(recoveredValue116);
                           int recoveredValue118 = recoveredValue104 + (1);
                           recoveredValue3[recoveredValue104] = recoveredValue117;
                           int recoveredValue119 = (int)(recoveredValue118);
                           int recoveredValue120 = (int)(recoveredValue118);
                           recoveredValue104 = recoveredValue119;
                           recoveredValue105 = recoveredValue120;
                           continue looprecoveredValue106;
                        }
                     }
                  }
               }
            } else {
               int recoveredValue121 = 256;
               int recoveredValue122 = ((com.spire.presentation.packages.sprphg)(this)).spr_u203C_;
               int recoveredValue123 = (recoveredValue122 * 2);
               int recoveredValue124 = (recoveredValue123 + 40);
               int recoveredValue125 = recoveredValue124;
               com.spire.presentation.packages.sprhog.spr_u2595__u2327_((long[])(recoveredValue1), (long[])(recoveredValue1));
               int recoveredValue126 = 0;
               int recoveredValue127 = (int)(recoveredValue5);
               int recoveredValue128 = (int)(recoveredValue125);
               int recoveredValue129 = (int)(recoveredValue126);
               int recoveredValue130 = (int)(0);
               looprecoveredValue131: while (true) {
                  if (recoveredValue130 > 5) {
                     com.spire.presentation.packages.sprhog.spr_u2595__u2327_((long[])(recoveredValue1), (long[])(recoveredValue1));
                     int recoveredValue132 = 0;
                     int recoveredValue133 = (int)(recoveredValue127);
                     int recoveredValue134 = (int)(recoveredValue128);
                     int recoveredValue135 = (int)(recoveredValue132);
                     int recoveredValue136 = (int)(0);
                     looprecoveredValue137: while (true) {
                        if (recoveredValue136 > 5) {
                           int recoveredValue138 = 4;
                           int recoveredValue139 = (int)(recoveredValue133);
                           int recoveredValue140 = (int)(recoveredValue134);
                           int recoveredValue141 = (int)(recoveredValue138);
                           int recoveredValue142 = (int)(4);
                           looprecoveredValue143: while (true) {
                              if (recoveredValue142 < 0) {
                                 com.spire.presentation.packages.sprhog.spr_u2595__u2327_((long[])(recoveredValue1), (long[])(recoveredValue1));
                                 int recoveredValue144 = 5;
                                 int recoveredValue145 = (int)(recoveredValue139);
                                 int recoveredValue146 = (int)(recoveredValue140);
                                 int recoveredValue147 = (int)(recoveredValue144);
                                 int recoveredValue148 = (int)(5);
                                 looprecoveredValue149: while (true) {
                                    if (recoveredValue148 < 0) {
                                       com.spire.presentation.packages.sprhog.spr_u2595__u2327_((long[])(recoveredValue1), (long[])(recoveredValue1));
                                       int recoveredValue150 = 0;
                                       int recoveredValue151 = (int)(recoveredValue150);
                                       int recoveredValue152 = (int)(0);
                                       looprecoveredValue153: while (true) {
                                          if (recoveredValue152 >= 64) {
                                             return;
                                          } else {
                                             int recoveredValue154 = (recoveredValue151 * 8);
                                             int recoveredValue155 = recoveredValue151 + (1);
                                             long recoveredValue156 = recoveredValue1[recoveredValue151];
                                             com.spire.presentation.packages.sprbfg.spr_u2120__u2247_((byte[])(arg0), (int)(recoveredValue154), (long)(recoveredValue156));
                                             int recoveredValue157 = (int)(recoveredValue155);
                                             int recoveredValue158 = (int)(recoveredValue155);
                                             recoveredValue151 = recoveredValue157;
                                             recoveredValue152 = recoveredValue158;
                                             continue looprecoveredValue153;
                                          }
                                       }
                                    } else {
                                       int recoveredValue159 = 0;
                                       int recoveredValue160 = (int)(recoveredValue159);
                                       int recoveredValue161 = (int)(0);
                                       looprecoveredValue162: while (true) {
                                          if (recoveredValue161 >= 64) {
                                             com.spire.presentation.packages.sprhog.spr_u2595__u2327_((long[])(recoveredValue3), (long[])(recoveredValue3));
                                             com.spire.presentation.packages.sprhog.spr_u2514__u2327_((long[])(recoveredValue1), (long[])(recoveredValue3), (int)(recoveredValue147));
                                             int recoveredValue163 = recoveredValue147 + (-1);
                                             int recoveredValue164 = (recoveredValue146 + recoveredValue121);
                                             int recoveredValue165 = recoveredValue164;
                                             int recoveredValue166 = (int)(recoveredValue160);
                                             int recoveredValue167 = (int)(recoveredValue165);
                                             int recoveredValue168 = (int)(recoveredValue163);
                                             int recoveredValue169 = (int)(recoveredValue163);
                                             recoveredValue145 = recoveredValue166;
                                             recoveredValue146 = recoveredValue167;
                                             recoveredValue147 = recoveredValue168;
                                             recoveredValue148 = recoveredValue169;
                                             continue looprecoveredValue149;
                                          } else {
                                             int recoveredValue170 = (recoveredValue160 * 4);
                                             int recoveredValue171 = (recoveredValue146 + recoveredValue170);
                                             int recoveredValue172 = com.spire.presentation.packages.sprbfg.spr_u251F__u2247_((byte[])(arg1), (int)(recoveredValue171));
                                             long recoveredValue173 = (long)(recoveredValue172);
                                             int recoveredValue174 = recoveredValue160 + (1);
                                             recoveredValue3[recoveredValue160] = recoveredValue173;
                                             int recoveredValue175 = (int)(recoveredValue174);
                                             int recoveredValue176 = (int)(recoveredValue174);
                                             recoveredValue160 = recoveredValue175;
                                             recoveredValue161 = recoveredValue176;
                                             continue looprecoveredValue162;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue177 = 0;
                                 int recoveredValue178 = (int)(recoveredValue177);
                                 int recoveredValue179 = (int)(0);
                                 looprecoveredValue180: while (true) {
                                    if (recoveredValue179 >= 32) {
                                       com.spire.presentation.packages.sprhog.spr_u2514__u2327_((long[])(recoveredValue1), (long[])(recoveredValue3), (int)(recoveredValue141));
                                       int recoveredValue181 = recoveredValue141 + (-1);
                                       int recoveredValue182 = (recoveredValue140 + recoveredValue121);
                                       int recoveredValue183 = recoveredValue182;
                                       int recoveredValue184 = (int)(recoveredValue178);
                                       int recoveredValue185 = (int)(recoveredValue183);
                                       int recoveredValue186 = (int)(recoveredValue181);
                                       int recoveredValue187 = (int)(recoveredValue181);
                                       recoveredValue139 = recoveredValue184;
                                       recoveredValue140 = recoveredValue185;
                                       recoveredValue141 = recoveredValue186;
                                       recoveredValue142 = recoveredValue187;
                                       continue looprecoveredValue143;
                                    } else {
                                       int recoveredValue188 = (recoveredValue178 * 8);
                                       int recoveredValue189 = (recoveredValue140 + recoveredValue188);
                                       long recoveredValue190 = com.spire.presentation.packages.sprbfg.spr_u2545__u2328_((byte[])(arg1), (int)(recoveredValue189));
                                       int recoveredValue191 = recoveredValue178 + (1);
                                       recoveredValue3[recoveredValue178] = recoveredValue190;
                                       int recoveredValue192 = (int)(recoveredValue191);
                                       int recoveredValue193 = (int)(recoveredValue191);
                                       recoveredValue178 = recoveredValue192;
                                       recoveredValue179 = recoveredValue193;
                                       continue looprecoveredValue180;
                                    }
                                 }
                              }
                           }
                        } else {
                           int recoveredValue194 = 0;
                           int recoveredValue195 = (int)(recoveredValue194);
                           int recoveredValue196 = (int)(0);
                           looprecoveredValue197: while (true) {
                              if (recoveredValue196 >= 32) {
                                 com.spire.presentation.packages.sprhog.spr_u2514__u2327_((long[])(recoveredValue1), (long[])(recoveredValue3), (int)(recoveredValue135));
                                 int recoveredValue198 = recoveredValue135 + (1);
                                 int recoveredValue199 = (recoveredValue134 + recoveredValue121);
                                 int recoveredValue200 = recoveredValue199;
                                 int recoveredValue201 = (int)(recoveredValue195);
                                 int recoveredValue202 = (int)(recoveredValue200);
                                 int recoveredValue203 = (int)(recoveredValue198);
                                 int recoveredValue204 = (int)(recoveredValue198);
                                 recoveredValue133 = recoveredValue201;
                                 recoveredValue134 = recoveredValue202;
                                 recoveredValue135 = recoveredValue203;
                                 recoveredValue136 = recoveredValue204;
                                 continue looprecoveredValue137;
                              } else {
                                 int recoveredValue205 = (recoveredValue195 * 8);
                                 int recoveredValue206 = (recoveredValue134 + recoveredValue205);
                                 long recoveredValue207 = com.spire.presentation.packages.sprbfg.spr_u2545__u2328_((byte[])(arg1), (int)(recoveredValue206));
                                 int recoveredValue208 = recoveredValue195 + (1);
                                 recoveredValue3[recoveredValue195] = recoveredValue207;
                                 int recoveredValue209 = (int)(recoveredValue208);
                                 int recoveredValue210 = (int)(recoveredValue208);
                                 recoveredValue195 = recoveredValue209;
                                 recoveredValue196 = recoveredValue210;
                                 continue looprecoveredValue197;
                              }
                           }
                        }
                     }
                  } else {
                     int recoveredValue211 = 0;
                     int recoveredValue212 = (int)(recoveredValue211);
                     int recoveredValue213 = (int)(0);
                     looprecoveredValue214: while (true) {
                        if (recoveredValue213 >= 64) {
                           com.spire.presentation.packages.sprhog.spr_u2595__u2327_((long[])(recoveredValue3), (long[])(recoveredValue3));
                           com.spire.presentation.packages.sprhog.spr_u2514__u2327_((long[])(recoveredValue1), (long[])(recoveredValue3), (int)(recoveredValue129));
                           int recoveredValue215 = recoveredValue129 + (1);
                           int recoveredValue216 = (recoveredValue128 + recoveredValue121);
                           int recoveredValue217 = recoveredValue216;
                           int recoveredValue218 = (int)(recoveredValue212);
                           int recoveredValue219 = (int)(recoveredValue217);
                           int recoveredValue220 = (int)(recoveredValue215);
                           int recoveredValue221 = (int)(recoveredValue215);
                           recoveredValue127 = recoveredValue218;
                           recoveredValue128 = recoveredValue219;
                           recoveredValue129 = recoveredValue220;
                           recoveredValue130 = recoveredValue221;
                           continue looprecoveredValue131;
                        } else {
                           int recoveredValue222 = (recoveredValue212 * 4);
                           int recoveredValue223 = (recoveredValue128 + recoveredValue222);
                           int recoveredValue224 = com.spire.presentation.packages.sprbfg.spr_u251F__u2247_((byte[])(arg1), (int)(recoveredValue223));
                           long recoveredValue225 = (long)(recoveredValue224);
                           int recoveredValue226 = recoveredValue212 + (1);
                           recoveredValue3[recoveredValue212] = recoveredValue225;
                           int recoveredValue227 = (int)(recoveredValue226);
                           int recoveredValue228 = (int)(recoveredValue226);
                           recoveredValue212 = recoveredValue227;
                           recoveredValue213 = recoveredValue228;
                           continue looprecoveredValue214;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue229 = (recoveredValue5 * 8);
            long recoveredValue230 = com.spire.presentation.packages.sprbfg.spr_u2545__u2328_((byte[])(arg0), (int)(recoveredValue229));
            int recoveredValue231 = recoveredValue5 + (1);
            recoveredValue1[recoveredValue5] = recoveredValue230;
            int recoveredValue232 = (int)(recoveredValue231);
            int recoveredValue233 = (int)(recoveredValue231);
            recoveredValue5 = recoveredValue232;
            recoveredValue6 = recoveredValue233;
            continue looprecoveredValue7;
         }
      }
   }
}
