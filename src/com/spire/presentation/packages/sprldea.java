package com.spire.presentation.packages;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public final class sprldea {
   private final List<int[]> spr_u2026_;
   private static final int[] spr_u203C_;
   private final int[] spr_u201D_;
   private static final int spr_u2031_ = 8;

   static {
      int[] aint = new int[19];
      boolean flag = true;
      aint[0] = 17;
      aint[1] = 18;
      aint[2] = 0;
      aint[3] = 1;
      aint[4] = 2;
      aint[5] = 3;
      aint[6] = 4;
      aint[7] = 5;
      aint[8] = 16;
      aint[9] = 6;
      aint[10] = 7;
      aint[11] = 8;
      aint[12] = 9;
      aint[13] = 10;
      aint[14] = 11;
      aint[15] = 12;
      aint[16] = 13;
      aint[17] = 14;
      aint[18] = 15;
      spr_u203C_ = aint;
   }

   public short spr_u2533__u2120_/* $VF was: spr┳℠ */(sprskea sprskea) throws IOException {
      int i = (int)sprskea.spr_u232D__u2504_/* $VF was: spr⌭┄ */(8);
      int j;
      int k;
      if ((k = (j = this.spr_u201D_[i]) >>> 16) > 8) {
         sprskea.spr_u21AE__u2504_/* $VF was: spr↮┄ */(8);
         int l = (int)sprskea.spr_u232D__u2504_/* $VF was: spr⌭┄ */(k - 8);
         k = (j = this.spr_u2026_.get(j & 65535)[l]) >>> 16;
      }

      sprskea.spr_u21AE__u2504_/* $VF was: spr↮┄ */(k);
      return (short)(j & 65535);
   }

   

   private void spr_u232B__uFEFF__u2014__uFEFF__u2014_(short[] arg0) {
      int recoveredValue0 = 0;
      short[] recoveredValue1 = arg0;
      int recoveredValue2 = arg0.length;
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue0);
      int recoveredValue6 = (int)(recoveredValue4);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         if (recoveredValue7 >= recoveredValue3) {
            this.spr_u2519__uFEFF__u2014__uFEFF__u2014_((short[])(arg0), (int)(recoveredValue5));
            return;
         } else {
            short recoveredValue9 = recoveredValue1[recoveredValue6];
            if (recoveredValue9 == 0) {
               int recoveredValue10 = recoveredValue6 + (1);
               int recoveredValue11 = (int)(recoveredValue5);
               int recoveredValue12 = (int)(recoveredValue10);
               int recoveredValue13 = (int)(recoveredValue10);
               recoveredValue5 = recoveredValue11;
               recoveredValue6 = recoveredValue12;
               recoveredValue7 = recoveredValue13;
               continue looprecoveredValue8;
            } else {
               int recoveredValue14 = recoveredValue5 + (1);
               int recoveredValue15 = recoveredValue6 + (1);
               int recoveredValue16 = (int)(recoveredValue14);
               int recoveredValue17 = (int)(recoveredValue15);
               int recoveredValue18 = (int)(recoveredValue15);
               recoveredValue5 = recoveredValue16;
               recoveredValue6 = recoveredValue17;
               recoveredValue7 = recoveredValue18;
               continue looprecoveredValue8;
            }
         }
      }
   }

   private void spr_u2519__uFEFF__u2014__uFEFF__u2014_(short[] arg0, int arg1) {
      int[] recoveredValue0 = new int[arg1];
      int[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = 0;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue2);
      int recoveredValue5 = (int)(recoveredValue3);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         int recoveredValue8 = arg0.length;
         if (recoveredValue6 >= recoveredValue8) {
            if (arg1 != 1) {
               java.util.Arrays.sort((int[])(recoveredValue1));
               int recoveredValue9 = 0;
               int recoveredValue10 = -1;
               java.lang.Object recoveredValue11 = null;
               int recoveredValue12 = 0;
               int recoveredValue13 = (int)(recoveredValue9);
               int recoveredValue14 = (int)(recoveredValue10);
               int[] recoveredValue15 = (int[])((int[])(recoveredValue11));
               int recoveredValue16 = (int)(recoveredValue12);
               int recoveredValue17 = (int)(0);
               looprecoveredValue18: while (true) {
                  int recoveredValue19 = recoveredValue1.length;
                  if (recoveredValue17 >= recoveredValue19) {
                     return;
                  } else {
                     int recoveredValue20 = recoveredValue1[recoveredValue16];
                     int recoveredValue21 = recoveredValue20;
                     int recoveredValue22 = (recoveredValue20 >>> 16);
                     int recoveredValue23 = recoveredValue22;
                     if (recoveredValue22 > 8) {
                        int recoveredValue24 = (recoveredValue13 & 255);
                        if (recoveredValue24 == recoveredValue14) {
                           int recoveredValue25 = (recoveredValue13 >>> 8);
                           int recoveredValue26 = recoveredValue25;
                           int recoveredValue27 = (int)(recoveredValue26);
                           int recoveredValue28 = (int)(recoveredValue25);
                           looprecoveredValue29: while (true) {
                              int recoveredValue30 = recoveredValue15.length;
                              if (recoveredValue28 >= recoveredValue30) {
                                 int recoveredValue31 = recoveredValue16 + (1);
                                 int recoveredValue32 = this.spr_u2447__u2120_((int)(recoveredValue13), (int)(recoveredValue23));
                                 int recoveredValue33 = recoveredValue32;
                                 int recoveredValue34 = (int)(recoveredValue33);
                                 int recoveredValue35 = (int)(recoveredValue14);
                                 int[] recoveredValue36 = (int[])(recoveredValue15);
                                 int recoveredValue37 = (int)(recoveredValue31);
                                 int recoveredValue38 = (int)(recoveredValue31);
                                 recoveredValue13 = recoveredValue34;
                                 recoveredValue14 = recoveredValue35;
                                 recoveredValue15 = recoveredValue36;
                                 recoveredValue16 = recoveredValue37;
                                 recoveredValue17 = recoveredValue38;
                                 continue looprecoveredValue18;
                              } else {
                                 int recoveredValue39 = (recoveredValue23 - 8);
                                 int recoveredValue40 = (recoveredValue39 << 16);
                                 int recoveredValue41 = (recoveredValue21 & 65535);
                                 int recoveredValue42 = (recoveredValue40 | recoveredValue41);
                                 recoveredValue15[recoveredValue27] = recoveredValue42;
                                 int recoveredValue43 = (recoveredValue23 - 8);
                                 int recoveredValue44 = (1 << recoveredValue43);
                                 int recoveredValue45 = (recoveredValue27 + recoveredValue44);
                                 int recoveredValue46 = recoveredValue45;
                                 int recoveredValue47 = (int)(recoveredValue46);
                                 int recoveredValue48 = (int)(recoveredValue45);
                                 recoveredValue27 = recoveredValue47;
                                 recoveredValue28 = recoveredValue48;
                                 continue looprecoveredValue29;
                              }
                           }
                        } else {
                           int recoveredValue49 = recoveredValue23;
                           int recoveredValue50 = recoveredValue16;
                           int recoveredValue51 = (recoveredValue23 - 8);
                           int recoveredValue52 = (1 << recoveredValue51);
                           int recoveredValue53 = recoveredValue52;
                           int recoveredValue54 = (int)(recoveredValue49);
                           int recoveredValue55 = (int)(recoveredValue50);
                           int recoveredValue56 = (int)(recoveredValue53);
                           int recoveredValue57 = (int)(recoveredValue50);
                           looprecoveredValue58: while (true) {
                              int recoveredValue59 = recoveredValue1.length;
                              if (recoveredValue57 >= recoveredValue59) {
                                 int recoveredValue60 = (recoveredValue54 - 8);
                                 int recoveredValue61 = recoveredValue60;
                                 int recoveredValue62 = (1 << recoveredValue61);
                                 int[] recoveredValue63 = new int[recoveredValue62];
                                 int[] recoveredValue64 = recoveredValue63;
                                 int recoveredValue65 = (recoveredValue13 & 255);
                                 int recoveredValue66 = recoveredValue65;
                                 java.util.List recoveredValue67 = ((com.spire.presentation.packages.sprldea)(this)).spr_u2026_;
                                 boolean recoveredValue68 = ((java.util.List)(recoveredValue67)).add((java.lang.Object)(recoveredValue64));
                                 int[] recoveredValue69 = ((com.spire.presentation.packages.sprldea)(this)).spr_u201D_;
                                 int recoveredValue70 = (8 + recoveredValue61);
                                 int recoveredValue71 = (recoveredValue70 << 16);
                                 java.util.List recoveredValue72 = ((com.spire.presentation.packages.sprldea)(this)).spr_u2026_;
                                 int recoveredValue73 = ((java.util.List)(recoveredValue72)).size();
                                 int recoveredValue74 = (recoveredValue73 - 1);
                                 int recoveredValue75 = (recoveredValue71 | recoveredValue74);
                                 recoveredValue69[recoveredValue66] = recoveredValue75;
                                 int recoveredValue76 = (recoveredValue13 >>> 8);
                                 int recoveredValue77 = recoveredValue76;
                                 int recoveredValue78 = (int)(recoveredValue77);
                                 int recoveredValue79 = (int)(recoveredValue76);
                                 looprecoveredValue80: while (true) {
                                    int recoveredValue81 = recoveredValue64.length;
                                    if (recoveredValue79 >= recoveredValue81) {
                                       int recoveredValue82 = recoveredValue16 + (1);
                                       int recoveredValue83 = this.spr_u2447__u2120_((int)(recoveredValue13), (int)(recoveredValue23));
                                       int recoveredValue84 = recoveredValue83;
                                       int recoveredValue85 = (int)(recoveredValue84);
                                       int recoveredValue86 = (int)(recoveredValue66);
                                       int[] recoveredValue87 = (int[])(recoveredValue64);
                                       int recoveredValue88 = (int)(recoveredValue82);
                                       int recoveredValue89 = (int)(recoveredValue82);
                                       recoveredValue13 = recoveredValue85;
                                       recoveredValue14 = recoveredValue86;
                                       recoveredValue15 = recoveredValue87;
                                       recoveredValue16 = recoveredValue88;
                                       recoveredValue17 = recoveredValue89;
                                       continue looprecoveredValue18;
                                    } else {
                                       int recoveredValue90 = (recoveredValue23 - 8);
                                       int recoveredValue91 = (recoveredValue90 << 16);
                                       int recoveredValue92 = (recoveredValue21 & 65535);
                                       int recoveredValue93 = (recoveredValue91 | recoveredValue92);
                                       recoveredValue64[recoveredValue78] = recoveredValue93;
                                       int recoveredValue94 = (recoveredValue23 - 8);
                                       int recoveredValue95 = (1 << recoveredValue94);
                                       int recoveredValue96 = (recoveredValue78 + recoveredValue95);
                                       int recoveredValue97 = recoveredValue96;
                                       int recoveredValue98 = (int)(recoveredValue97);
                                       int recoveredValue99 = (int)(recoveredValue96);
                                       recoveredValue78 = recoveredValue98;
                                       recoveredValue79 = recoveredValue99;
                                       continue looprecoveredValue80;
                                    }
                                 }
                              } else {
                                 if (recoveredValue56 <= 0) {
                                    int recoveredValue100 = (recoveredValue54 - 8);
                                    int recoveredValue101 = recoveredValue100;
                                    int recoveredValue102 = (1 << recoveredValue101);
                                    int[] recoveredValue103 = new int[recoveredValue102];
                                    int[] recoveredValue104 = recoveredValue103;
                                    int recoveredValue105 = (recoveredValue13 & 255);
                                    int recoveredValue106 = recoveredValue105;
                                    java.util.List recoveredValue107 = ((com.spire.presentation.packages.sprldea)(this)).spr_u2026_;
                                    boolean recoveredValue108 = ((java.util.List)(recoveredValue107)).add((java.lang.Object)(recoveredValue104));
                                    int[] recoveredValue109 = ((com.spire.presentation.packages.sprldea)(this)).spr_u201D_;
                                    int recoveredValue110 = (8 + recoveredValue101);
                                    int recoveredValue111 = (recoveredValue110 << 16);
                                    java.util.List recoveredValue112 = ((com.spire.presentation.packages.sprldea)(this)).spr_u2026_;
                                    int recoveredValue113 = ((java.util.List)(recoveredValue112)).size();
                                    int recoveredValue114 = (recoveredValue113 - 1);
                                    int recoveredValue115 = (recoveredValue111 | recoveredValue114);
                                    recoveredValue109[recoveredValue106] = recoveredValue115;
                                    int recoveredValue116 = (recoveredValue13 >>> 8);
                                    int recoveredValue117 = recoveredValue116;
                                    int recoveredValue118 = (int)(recoveredValue117);
                                    int recoveredValue119 = (int)(recoveredValue116);
                                    looprecoveredValue120: while (true) {
                                       int recoveredValue121 = recoveredValue104.length;
                                       if (recoveredValue119 >= recoveredValue121) {
                                          int recoveredValue122 = recoveredValue16 + (1);
                                          int recoveredValue123 = this.spr_u2447__u2120_((int)(recoveredValue13), (int)(recoveredValue23));
                                          int recoveredValue124 = recoveredValue123;
                                          int recoveredValue125 = (int)(recoveredValue124);
                                          int recoveredValue126 = (int)(recoveredValue106);
                                          int[] recoveredValue127 = (int[])(recoveredValue104);
                                          int recoveredValue128 = (int)(recoveredValue122);
                                          int recoveredValue129 = (int)(recoveredValue122);
                                          recoveredValue13 = recoveredValue125;
                                          recoveredValue14 = recoveredValue126;
                                          recoveredValue15 = recoveredValue127;
                                          recoveredValue16 = recoveredValue128;
                                          recoveredValue17 = recoveredValue129;
                                          continue looprecoveredValue18;
                                       } else {
                                          int recoveredValue130 = (recoveredValue23 - 8);
                                          int recoveredValue131 = (recoveredValue130 << 16);
                                          int recoveredValue132 = (recoveredValue21 & 65535);
                                          int recoveredValue133 = (recoveredValue131 | recoveredValue132);
                                          recoveredValue104[recoveredValue118] = recoveredValue133;
                                          int recoveredValue134 = (recoveredValue23 - 8);
                                          int recoveredValue135 = (1 << recoveredValue134);
                                          int recoveredValue136 = (recoveredValue118 + recoveredValue135);
                                          int recoveredValue137 = recoveredValue136;
                                          int recoveredValue138 = (int)(recoveredValue137);
                                          int recoveredValue139 = (int)(recoveredValue136);
                                          recoveredValue118 = recoveredValue138;
                                          recoveredValue119 = recoveredValue139;
                                          continue looprecoveredValue120;
                                       }
                                    }
                                 } else {
                                    int recoveredValue140 = recoveredValue1[recoveredValue55];
                                    int recoveredValue141 = (recoveredValue140 >>> 16);
                                    int recoveredValue142 = recoveredValue141;
                                    int recoveredValue143 = (int)(recoveredValue54);
                                    int recoveredValue144 = (int)(recoveredValue56);
                                    int recoveredValue145 = (int)(recoveredValue141);
                                    looprecoveredValue146: while (true) {
                                       if (recoveredValue145 == recoveredValue143) {
                                          int recoveredValue147 = recoveredValue55 + (1);
                                          int recoveredValue148 = recoveredValue144 + (-1);
                                          int recoveredValue149 = (int)(recoveredValue143);
                                          int recoveredValue150 = (int)(recoveredValue147);
                                          int recoveredValue151 = (int)(recoveredValue148);
                                          int recoveredValue152 = (int)(recoveredValue147);
                                          recoveredValue54 = recoveredValue149;
                                          recoveredValue55 = recoveredValue150;
                                          recoveredValue56 = recoveredValue151;
                                          recoveredValue57 = recoveredValue152;
                                          continue looprecoveredValue58;
                                       } else {
                                          int recoveredValue153 = (recoveredValue144 << 1);
                                          int recoveredValue154 = recoveredValue143 + (1);
                                          int recoveredValue155 = recoveredValue153;
                                          int recoveredValue156 = (int)(recoveredValue154);
                                          int recoveredValue157 = (int)(recoveredValue155);
                                          int recoveredValue158 = (int)(recoveredValue142);
                                          recoveredValue143 = recoveredValue156;
                                          recoveredValue144 = recoveredValue157;
                                          recoveredValue145 = recoveredValue158;
                                          continue looprecoveredValue146;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue159 = recoveredValue13;
                        int recoveredValue160 = (int)(recoveredValue159);
                        int recoveredValue161 = (int)(recoveredValue13);
                        looprecoveredValue162: while (true) {
                           int[] recoveredValue163 = ((com.spire.presentation.packages.sprldea)(this)).spr_u201D_;
                           int recoveredValue164 = recoveredValue163.length;
                           if (recoveredValue161 >= recoveredValue164) {
                              int recoveredValue165 = recoveredValue16 + (1);
                              int recoveredValue166 = this.spr_u2447__u2120_((int)(recoveredValue13), (int)(recoveredValue23));
                              int recoveredValue167 = recoveredValue166;
                              int recoveredValue168 = (int)(recoveredValue167);
                              int recoveredValue169 = (int)(recoveredValue14);
                              int[] recoveredValue170 = (int[])(recoveredValue15);
                              int recoveredValue171 = (int)(recoveredValue165);
                              int recoveredValue172 = (int)(recoveredValue165);
                              recoveredValue13 = recoveredValue168;
                              recoveredValue14 = recoveredValue169;
                              recoveredValue15 = recoveredValue170;
                              recoveredValue16 = recoveredValue171;
                              recoveredValue17 = recoveredValue172;
                              continue looprecoveredValue18;
                           } else {
                              int[] recoveredValue173 = ((com.spire.presentation.packages.sprldea)(this)).spr_u201D_;
                              recoveredValue173[recoveredValue160] = recoveredValue21;
                              int recoveredValue174 = (1 << recoveredValue23);
                              int recoveredValue175 = (recoveredValue160 + recoveredValue174);
                              int recoveredValue176 = recoveredValue175;
                              int recoveredValue177 = (int)(recoveredValue176);
                              int recoveredValue178 = (int)(recoveredValue175);
                              recoveredValue160 = recoveredValue177;
                              recoveredValue161 = recoveredValue178;
                              continue looprecoveredValue162;
                           }
                        }
                     }
                  }
               }
            } else {
               int[] recoveredValue179 = ((com.spire.presentation.packages.sprldea)(this)).spr_u201D_;
               int recoveredValue180 = recoveredValue1[0];
               int recoveredValue181 = (recoveredValue180 & 65535);
               java.util.Arrays.fill((int[])(recoveredValue179), (int)(recoveredValue181));
               java.util.Arrays.sort((int[])(recoveredValue1));
               int recoveredValue182 = 0;
               int recoveredValue183 = -1;
               java.lang.Object recoveredValue184 = null;
               int recoveredValue185 = 0;
               int recoveredValue186 = (int)(recoveredValue182);
               int recoveredValue187 = (int)(recoveredValue183);
               int[] recoveredValue188 = (int[])((int[])(recoveredValue184));
               int recoveredValue189 = (int)(recoveredValue185);
               int recoveredValue190 = (int)(0);
               looprecoveredValue191: while (true) {
                  int recoveredValue192 = recoveredValue1.length;
                  if (recoveredValue190 >= recoveredValue192) {
                     return;
                  } else {
                     int recoveredValue193 = recoveredValue1[recoveredValue189];
                     int recoveredValue194 = recoveredValue193;
                     int recoveredValue195 = (recoveredValue193 >>> 16);
                     int recoveredValue196 = recoveredValue195;
                     if (recoveredValue195 > 8) {
                        int recoveredValue197 = (recoveredValue186 & 255);
                        if (recoveredValue197 == recoveredValue187) {
                           int recoveredValue198 = (recoveredValue186 >>> 8);
                           int recoveredValue199 = recoveredValue198;
                           int recoveredValue200 = (int)(recoveredValue199);
                           int recoveredValue201 = (int)(recoveredValue198);
                           looprecoveredValue202: while (true) {
                              int recoveredValue203 = recoveredValue188.length;
                              if (recoveredValue201 >= recoveredValue203) {
                                 int recoveredValue204 = recoveredValue189 + (1);
                                 int recoveredValue205 = this.spr_u2447__u2120_((int)(recoveredValue186), (int)(recoveredValue196));
                                 int recoveredValue206 = recoveredValue205;
                                 int recoveredValue207 = (int)(recoveredValue206);
                                 int recoveredValue208 = (int)(recoveredValue187);
                                 int[] recoveredValue209 = (int[])(recoveredValue188);
                                 int recoveredValue210 = (int)(recoveredValue204);
                                 int recoveredValue211 = (int)(recoveredValue204);
                                 recoveredValue186 = recoveredValue207;
                                 recoveredValue187 = recoveredValue208;
                                 recoveredValue188 = recoveredValue209;
                                 recoveredValue189 = recoveredValue210;
                                 recoveredValue190 = recoveredValue211;
                                 continue looprecoveredValue191;
                              } else {
                                 int recoveredValue212 = (recoveredValue196 - 8);
                                 int recoveredValue213 = (recoveredValue212 << 16);
                                 int recoveredValue214 = (recoveredValue194 & 65535);
                                 int recoveredValue215 = (recoveredValue213 | recoveredValue214);
                                 recoveredValue188[recoveredValue200] = recoveredValue215;
                                 int recoveredValue216 = (recoveredValue196 - 8);
                                 int recoveredValue217 = (1 << recoveredValue216);
                                 int recoveredValue218 = (recoveredValue200 + recoveredValue217);
                                 int recoveredValue219 = recoveredValue218;
                                 int recoveredValue220 = (int)(recoveredValue219);
                                 int recoveredValue221 = (int)(recoveredValue218);
                                 recoveredValue200 = recoveredValue220;
                                 recoveredValue201 = recoveredValue221;
                                 continue looprecoveredValue202;
                              }
                           }
                        } else {
                           int recoveredValue222 = recoveredValue196;
                           int recoveredValue223 = recoveredValue189;
                           int recoveredValue224 = (recoveredValue196 - 8);
                           int recoveredValue225 = (1 << recoveredValue224);
                           int recoveredValue226 = recoveredValue225;
                           int recoveredValue227 = (int)(recoveredValue222);
                           int recoveredValue228 = (int)(recoveredValue223);
                           int recoveredValue229 = (int)(recoveredValue226);
                           int recoveredValue230 = (int)(recoveredValue223);
                           looprecoveredValue231: while (true) {
                              int recoveredValue232 = recoveredValue1.length;
                              if (recoveredValue230 >= recoveredValue232) {
                                 int recoveredValue233 = (recoveredValue227 - 8);
                                 int recoveredValue234 = recoveredValue233;
                                 int recoveredValue235 = (1 << recoveredValue234);
                                 int[] recoveredValue236 = new int[recoveredValue235];
                                 int[] recoveredValue237 = recoveredValue236;
                                 int recoveredValue238 = (recoveredValue186 & 255);
                                 int recoveredValue239 = recoveredValue238;
                                 java.util.List recoveredValue240 = ((com.spire.presentation.packages.sprldea)(this)).spr_u2026_;
                                 boolean recoveredValue241 = ((java.util.List)(recoveredValue240)).add((java.lang.Object)(recoveredValue237));
                                 int[] recoveredValue242 = ((com.spire.presentation.packages.sprldea)(this)).spr_u201D_;
                                 int recoveredValue243 = (8 + recoveredValue234);
                                 int recoveredValue244 = (recoveredValue243 << 16);
                                 java.util.List recoveredValue245 = ((com.spire.presentation.packages.sprldea)(this)).spr_u2026_;
                                 int recoveredValue246 = ((java.util.List)(recoveredValue245)).size();
                                 int recoveredValue247 = (recoveredValue246 - 1);
                                 int recoveredValue248 = (recoveredValue244 | recoveredValue247);
                                 recoveredValue242[recoveredValue239] = recoveredValue248;
                                 int recoveredValue249 = (recoveredValue186 >>> 8);
                                 int recoveredValue250 = recoveredValue249;
                                 int recoveredValue251 = (int)(recoveredValue250);
                                 int recoveredValue252 = (int)(recoveredValue249);
                                 looprecoveredValue253: while (true) {
                                    int recoveredValue254 = recoveredValue237.length;
                                    if (recoveredValue252 >= recoveredValue254) {
                                       int recoveredValue255 = recoveredValue189 + (1);
                                       int recoveredValue256 = this.spr_u2447__u2120_((int)(recoveredValue186), (int)(recoveredValue196));
                                       int recoveredValue257 = recoveredValue256;
                                       int recoveredValue258 = (int)(recoveredValue257);
                                       int recoveredValue259 = (int)(recoveredValue239);
                                       int[] recoveredValue260 = (int[])(recoveredValue237);
                                       int recoveredValue261 = (int)(recoveredValue255);
                                       int recoveredValue262 = (int)(recoveredValue255);
                                       recoveredValue186 = recoveredValue258;
                                       recoveredValue187 = recoveredValue259;
                                       recoveredValue188 = recoveredValue260;
                                       recoveredValue189 = recoveredValue261;
                                       recoveredValue190 = recoveredValue262;
                                       continue looprecoveredValue191;
                                    } else {
                                       int recoveredValue263 = (recoveredValue196 - 8);
                                       int recoveredValue264 = (recoveredValue263 << 16);
                                       int recoveredValue265 = (recoveredValue194 & 65535);
                                       int recoveredValue266 = (recoveredValue264 | recoveredValue265);
                                       recoveredValue237[recoveredValue251] = recoveredValue266;
                                       int recoveredValue267 = (recoveredValue196 - 8);
                                       int recoveredValue268 = (1 << recoveredValue267);
                                       int recoveredValue269 = (recoveredValue251 + recoveredValue268);
                                       int recoveredValue270 = recoveredValue269;
                                       int recoveredValue271 = (int)(recoveredValue270);
                                       int recoveredValue272 = (int)(recoveredValue269);
                                       recoveredValue251 = recoveredValue271;
                                       recoveredValue252 = recoveredValue272;
                                       continue looprecoveredValue253;
                                    }
                                 }
                              } else {
                                 if (recoveredValue229 <= 0) {
                                    int recoveredValue273 = (recoveredValue227 - 8);
                                    int recoveredValue274 = recoveredValue273;
                                    int recoveredValue275 = (1 << recoveredValue274);
                                    int[] recoveredValue276 = new int[recoveredValue275];
                                    int[] recoveredValue277 = recoveredValue276;
                                    int recoveredValue278 = (recoveredValue186 & 255);
                                    int recoveredValue279 = recoveredValue278;
                                    java.util.List recoveredValue280 = ((com.spire.presentation.packages.sprldea)(this)).spr_u2026_;
                                    boolean recoveredValue281 = ((java.util.List)(recoveredValue280)).add((java.lang.Object)(recoveredValue277));
                                    int[] recoveredValue282 = ((com.spire.presentation.packages.sprldea)(this)).spr_u201D_;
                                    int recoveredValue283 = (8 + recoveredValue274);
                                    int recoveredValue284 = (recoveredValue283 << 16);
                                    java.util.List recoveredValue285 = ((com.spire.presentation.packages.sprldea)(this)).spr_u2026_;
                                    int recoveredValue286 = ((java.util.List)(recoveredValue285)).size();
                                    int recoveredValue287 = (recoveredValue286 - 1);
                                    int recoveredValue288 = (recoveredValue284 | recoveredValue287);
                                    recoveredValue282[recoveredValue279] = recoveredValue288;
                                    int recoveredValue289 = (recoveredValue186 >>> 8);
                                    int recoveredValue290 = recoveredValue289;
                                    int recoveredValue291 = (int)(recoveredValue290);
                                    int recoveredValue292 = (int)(recoveredValue289);
                                    looprecoveredValue293: while (true) {
                                       int recoveredValue294 = recoveredValue277.length;
                                       if (recoveredValue292 >= recoveredValue294) {
                                          int recoveredValue295 = recoveredValue189 + (1);
                                          int recoveredValue296 = this.spr_u2447__u2120_((int)(recoveredValue186), (int)(recoveredValue196));
                                          int recoveredValue297 = recoveredValue296;
                                          int recoveredValue298 = (int)(recoveredValue297);
                                          int recoveredValue299 = (int)(recoveredValue279);
                                          int[] recoveredValue300 = (int[])(recoveredValue277);
                                          int recoveredValue301 = (int)(recoveredValue295);
                                          int recoveredValue302 = (int)(recoveredValue295);
                                          recoveredValue186 = recoveredValue298;
                                          recoveredValue187 = recoveredValue299;
                                          recoveredValue188 = recoveredValue300;
                                          recoveredValue189 = recoveredValue301;
                                          recoveredValue190 = recoveredValue302;
                                          continue looprecoveredValue191;
                                       } else {
                                          int recoveredValue303 = (recoveredValue196 - 8);
                                          int recoveredValue304 = (recoveredValue303 << 16);
                                          int recoveredValue305 = (recoveredValue194 & 65535);
                                          int recoveredValue306 = (recoveredValue304 | recoveredValue305);
                                          recoveredValue277[recoveredValue291] = recoveredValue306;
                                          int recoveredValue307 = (recoveredValue196 - 8);
                                          int recoveredValue308 = (1 << recoveredValue307);
                                          int recoveredValue309 = (recoveredValue291 + recoveredValue308);
                                          int recoveredValue310 = recoveredValue309;
                                          int recoveredValue311 = (int)(recoveredValue310);
                                          int recoveredValue312 = (int)(recoveredValue309);
                                          recoveredValue291 = recoveredValue311;
                                          recoveredValue292 = recoveredValue312;
                                          continue looprecoveredValue293;
                                       }
                                    }
                                 } else {
                                    int recoveredValue313 = recoveredValue1[recoveredValue228];
                                    int recoveredValue314 = (recoveredValue313 >>> 16);
                                    int recoveredValue315 = recoveredValue314;
                                    int recoveredValue316 = (int)(recoveredValue227);
                                    int recoveredValue317 = (int)(recoveredValue229);
                                    int recoveredValue318 = (int)(recoveredValue314);
                                    looprecoveredValue319: while (true) {
                                       if (recoveredValue318 == recoveredValue316) {
                                          int recoveredValue320 = recoveredValue228 + (1);
                                          int recoveredValue321 = recoveredValue317 + (-1);
                                          int recoveredValue322 = (int)(recoveredValue316);
                                          int recoveredValue323 = (int)(recoveredValue320);
                                          int recoveredValue324 = (int)(recoveredValue321);
                                          int recoveredValue325 = (int)(recoveredValue320);
                                          recoveredValue227 = recoveredValue322;
                                          recoveredValue228 = recoveredValue323;
                                          recoveredValue229 = recoveredValue324;
                                          recoveredValue230 = recoveredValue325;
                                          continue looprecoveredValue231;
                                       } else {
                                          int recoveredValue326 = (recoveredValue317 << 1);
                                          int recoveredValue327 = recoveredValue316 + (1);
                                          int recoveredValue328 = recoveredValue326;
                                          int recoveredValue329 = (int)(recoveredValue327);
                                          int recoveredValue330 = (int)(recoveredValue328);
                                          int recoveredValue331 = (int)(recoveredValue315);
                                          recoveredValue316 = recoveredValue329;
                                          recoveredValue317 = recoveredValue330;
                                          recoveredValue318 = recoveredValue331;
                                          continue looprecoveredValue319;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue332 = recoveredValue186;
                        int recoveredValue333 = (int)(recoveredValue332);
                        int recoveredValue334 = (int)(recoveredValue186);
                        looprecoveredValue335: while (true) {
                           int[] recoveredValue336 = ((com.spire.presentation.packages.sprldea)(this)).spr_u201D_;
                           int recoveredValue337 = recoveredValue336.length;
                           if (recoveredValue334 >= recoveredValue337) {
                              int recoveredValue338 = recoveredValue189 + (1);
                              int recoveredValue339 = this.spr_u2447__u2120_((int)(recoveredValue186), (int)(recoveredValue196));
                              int recoveredValue340 = recoveredValue339;
                              int recoveredValue341 = (int)(recoveredValue340);
                              int recoveredValue342 = (int)(recoveredValue187);
                              int[] recoveredValue343 = (int[])(recoveredValue188);
                              int recoveredValue344 = (int)(recoveredValue338);
                              int recoveredValue345 = (int)(recoveredValue338);
                              recoveredValue186 = recoveredValue341;
                              recoveredValue187 = recoveredValue342;
                              recoveredValue188 = recoveredValue343;
                              recoveredValue189 = recoveredValue344;
                              recoveredValue190 = recoveredValue345;
                              continue looprecoveredValue191;
                           } else {
                              int[] recoveredValue346 = ((com.spire.presentation.packages.sprldea)(this)).spr_u201D_;
                              recoveredValue346[recoveredValue333] = recoveredValue194;
                              int recoveredValue347 = (1 << recoveredValue196);
                              int recoveredValue348 = (recoveredValue333 + recoveredValue347);
                              int recoveredValue349 = recoveredValue348;
                              int recoveredValue350 = (int)(recoveredValue349);
                              int recoveredValue351 = (int)(recoveredValue348);
                              recoveredValue333 = recoveredValue350;
                              recoveredValue334 = recoveredValue351;
                              continue looprecoveredValue335;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            short recoveredValue352 = arg0[recoveredValue5];
            if (recoveredValue352 == 0) {
               int recoveredValue353 = recoveredValue5 + (1);
               int recoveredValue354 = (int)(recoveredValue4);
               int recoveredValue355 = (int)(recoveredValue353);
               int recoveredValue356 = (int)(recoveredValue353);
               recoveredValue4 = recoveredValue354;
               recoveredValue5 = recoveredValue355;
               recoveredValue6 = recoveredValue356;
               continue looprecoveredValue7;
            } else {
               int recoveredValue357 = recoveredValue4 + (1);
               short recoveredValue358 = arg0[recoveredValue5];
               int recoveredValue359 = (recoveredValue358 << 16);
               int recoveredValue360 = (recoveredValue359 | recoveredValue5);
               recoveredValue1[recoveredValue4] = recoveredValue360;
               int recoveredValue361 = recoveredValue5 + (1);
               int recoveredValue362 = (int)(recoveredValue357);
               int recoveredValue363 = (int)(recoveredValue361);
               int recoveredValue364 = (int)(recoveredValue361);
               recoveredValue4 = recoveredValue362;
               recoveredValue5 = recoveredValue363;
               recoveredValue6 = recoveredValue364;
               continue looprecoveredValue7;
            }
         }
      }
   }

   private int spr_u2447__u2120_(int arg0, int arg1) {
      int recoveredValue0 = (arg0 ^ -1);
      int recoveredValue1 = (1 << arg1);
      int recoveredValue2 = (recoveredValue1 - 1);
      int recoveredValue3 = (recoveredValue0 & recoveredValue2);
      int recoveredValue4 = java.lang.Integer.highestOneBit((int)(recoveredValue3));
      int recoveredValue5 = recoveredValue4;
      int recoveredValue6 = (recoveredValue5 - 1);
      int recoveredValue7 = (arg0 & recoveredValue6);
      int recoveredValue8 = (recoveredValue7 | recoveredValue5);
      return (int)(recoveredValue8);
   }

   private static short[] spr_u251F__u2120_(com.spire.presentation.packages.sprskea arg0, short[] arg1, int arg2, int arg3) throws java.io.IOException {
      com.spire.presentation.packages.sprldea recoveredValue1 = new com.spire.presentation.packages.sprldea((short[])(arg1), (int)(arg3));
      com.spire.presentation.packages.sprldea recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprskea)(arg0)).spr_u2018__u2517_();
      if (recoveredValue3 != 1) {
         int recoveredValue4 = arg2;
         short[] recoveredValue5 = new short[arg2];
         short[] recoveredValue6 = recoveredValue5;
         int recoveredValue7 = 8;
         int recoveredValue8 = 0;
         int recoveredValue9 = (int)(recoveredValue4);
         int recoveredValue10 = (int)(recoveredValue7);
         int recoveredValue11 = (int)(recoveredValue8);
         int recoveredValue12 = (int)(0);
         looprecoveredValue13: while (true) {
            if (recoveredValue12 >= arg2) {
               return (short[])(recoveredValue6);
            } else {
               if (recoveredValue9 <= 0) {
                  return (short[])(recoveredValue6);
               } else {
                  short recoveredValue14 = ((com.spire.presentation.packages.sprldea)(recoveredValue2)).spr_u2533__u2120_((com.spire.presentation.packages.sprskea)(arg0));
                  short recoveredValue15 = recoveredValue14;
                  if (recoveredValue14 >= 16) {
                     int recoveredValue16 = 0;
                     switch (recoveredValue15) {
                        case 16: {
                        int recoveredValue17 = (int)(recoveredValue16);
                        int recoveredValue18 = (int)(recoveredValue10);
                        looprecoveredValue19: while (true) {
                           if (0 != 0) {
                              int recoveredValue20 = (int)(recoveredValue17);
                              int recoveredValue21 = (int)(recoveredValue18);
                              recoveredValue17 = recoveredValue20;
                              recoveredValue18 = recoveredValue21;
                              continue looprecoveredValue19;
                           } else {
                              int recoveredValue22 = recoveredValue18;
                              int recoveredValue23 = 2;
                              int recoveredValue24 = 3;
                              long recoveredValue25 = ((com.spire.presentation.packages.sprskea)(arg0)).spr_u21AE__u2504_((int)(recoveredValue23));
                              long recoveredValue26 = (long)(recoveredValue24);
                              long recoveredValue27 = (recoveredValue25 + recoveredValue26);
                              int recoveredValue28 = (int)(recoveredValue27);
                              int recoveredValue29 = recoveredValue28;
                              int recoveredValue30 = (recoveredValue11 + recoveredValue29);
                              if (!(recoveredValue30 <= arg2)) {
                                 java.lang.String recoveredValue32;
                                 java.lang.String recoveredValue33;
                                 java.lang.Object[] recoveredValue34;
                                 java.lang.Integer recoveredValue35;
                                 java.lang.Integer recoveredValue36;
                                 java.lang.Integer recoveredValue37;
                                 java.lang.String recoveredValue38;
                                 javax.imageio.IIOException recoveredValue39 = new javax.imageio.IIOException((switch (0) { default -> {
                                    recoveredValue32 = "UN{]pZs\u0001=xr_x\u001bq^s\\iS=IxKxZi\u001b~ThUi\u001brMxI{WrLn\u001b|WmS|YxO'\u001bNO|Ii\u001btUy^e\u0001=\u001ey\u0017=XrNsO'\u001b8_1\u001b|WmS|YxO=HtAx\u0001=\u001ey";
                                    recoveredValue33 = com.spire.presentation.packages.sprnhn.spr_u2156__u201C_((java.lang.String)(recoveredValue32));
                                    recoveredValue34 = new java.lang.Object[3];
                                    recoveredValue35 = java.lang.Integer.valueOf((int)(recoveredValue11));
                                    ((java.lang.Object[])(recoveredValue34))[0] = recoveredValue35;
                                    recoveredValue36 = java.lang.Integer.valueOf((int)(recoveredValue29));
                                    ((java.lang.Object[])(recoveredValue34))[1] = recoveredValue36;
                                    recoveredValue37 = java.lang.Integer.valueOf((int)(arg2));
                                    ((java.lang.Object[])(recoveredValue34))[2] = recoveredValue37;
                                    recoveredValue38 = java.lang.String.format((java.lang.String)(recoveredValue33), (java.lang.Object[])(recoveredValue34));
                                    yield (java.lang.String)(recoveredValue38);
                                 } }));
                                 throw recoveredValue39;
                              }
                              int recoveredValue40 = (recoveredValue11 + recoveredValue29);
                              java.util.Arrays.fill((short[])(recoveredValue6), (int)(recoveredValue11), (int)(recoveredValue40), (short)((short)(recoveredValue22)));
                              int recoveredValue41 = (recoveredValue29 - 1);
                              int recoveredValue42 = (recoveredValue11 + recoveredValue41);
                              int recoveredValue43 = recoveredValue42;
                              int recoveredValue44 = recoveredValue43 + (1);
                              int recoveredValue45 = recoveredValue9 + (-1);
                              int recoveredValue46 = (int)(recoveredValue45);
                              int recoveredValue47 = (int)(recoveredValue10);
                              int recoveredValue48 = (int)(recoveredValue44);
                              int recoveredValue49 = (int)(recoveredValue44);
                              recoveredValue9 = recoveredValue46;
                              recoveredValue10 = recoveredValue47;
                              recoveredValue11 = recoveredValue48;
                              recoveredValue12 = recoveredValue49;
                              continue looprecoveredValue13;
                           }
                        }
                        }
                        case 17: {
                        int recoveredValue50 = 3;
                        int recoveredValue51 = 3;
                        long recoveredValue52 = ((com.spire.presentation.packages.sprskea)(arg0)).spr_u21AE__u2504_((int)(recoveredValue50));
                        long recoveredValue53 = (long)(recoveredValue51);
                        long recoveredValue54 = (recoveredValue52 + recoveredValue53);
                        int recoveredValue55 = (int)(recoveredValue54);
                        int recoveredValue56 = recoveredValue55;
                        int recoveredValue57 = (recoveredValue11 + recoveredValue56);
                        if (!(recoveredValue57 <= arg2)) {
                           java.lang.String recoveredValue59;
                           java.lang.String recoveredValue60;
                           java.lang.Object[] recoveredValue61;
                           java.lang.Integer recoveredValue62;
                           java.lang.Integer recoveredValue63;
                           java.lang.Integer recoveredValue64;
                           java.lang.String recoveredValue65;
                           javax.imageio.IIOException recoveredValue66 = new javax.imageio.IIOException((switch (0) { default -> {
                              recoveredValue59 = "UN{]pZs\u0001=xr_x\u001bq^s\\iS=IxKxZi\u001b~ThUi\u001brMxI{WrLn\u001b|WmS|YxO'\u001bNO|Ii\u001btUy^e\u0001=\u001ey\u0017=XrNsO'\u001b8_1\u001b|WmS|YxO=HtAx\u0001=\u001ey";
                              recoveredValue60 = com.spire.presentation.packages.sprnhn.spr_u2156__u201C_((java.lang.String)(recoveredValue59));
                              recoveredValue61 = new java.lang.Object[3];
                              recoveredValue62 = java.lang.Integer.valueOf((int)(recoveredValue11));
                              ((java.lang.Object[])(recoveredValue61))[0] = recoveredValue62;
                              recoveredValue63 = java.lang.Integer.valueOf((int)(recoveredValue56));
                              ((java.lang.Object[])(recoveredValue61))[1] = recoveredValue63;
                              recoveredValue64 = java.lang.Integer.valueOf((int)(arg2));
                              ((java.lang.Object[])(recoveredValue61))[2] = recoveredValue64;
                              recoveredValue65 = java.lang.String.format((java.lang.String)(recoveredValue60), (java.lang.Object[])(recoveredValue61));
                              yield (java.lang.String)(recoveredValue65);
                           } }));
                           throw recoveredValue66;
                        }
                        int recoveredValue67 = (recoveredValue11 + recoveredValue56);
                        java.util.Arrays.fill((short[])(recoveredValue6), (int)(recoveredValue11), (int)(recoveredValue67), (short)((short)(recoveredValue16)));
                        int recoveredValue68 = (recoveredValue56 - 1);
                        int recoveredValue69 = (recoveredValue11 + recoveredValue68);
                        int recoveredValue70 = recoveredValue69;
                        int recoveredValue71 = recoveredValue70 + (1);
                        int recoveredValue72 = recoveredValue9 + (-1);
                        int recoveredValue73 = (int)(recoveredValue72);
                        int recoveredValue74 = (int)(recoveredValue10);
                        int recoveredValue75 = (int)(recoveredValue71);
                        int recoveredValue76 = (int)(recoveredValue71);
                        recoveredValue9 = recoveredValue73;
                        recoveredValue10 = recoveredValue74;
                        recoveredValue11 = recoveredValue75;
                        recoveredValue12 = recoveredValue76;
                        continue looprecoveredValue13;
                        }
                        case 18: {
                        int recoveredValue77 = 7;
                        int recoveredValue78 = 11;
                        long recoveredValue79 = ((com.spire.presentation.packages.sprskea)(arg0)).spr_u21AE__u2504_((int)(recoveredValue77));
                        long recoveredValue80 = (long)(recoveredValue78);
                        long recoveredValue81 = (recoveredValue79 + recoveredValue80);
                        int recoveredValue82 = (int)(recoveredValue81);
                        int recoveredValue83 = recoveredValue82;
                        int recoveredValue84 = (recoveredValue11 + recoveredValue83);
                        if (!(recoveredValue84 <= arg2)) {
                           java.lang.String recoveredValue86;
                           java.lang.String recoveredValue87;
                           java.lang.Object[] recoveredValue88;
                           java.lang.Integer recoveredValue89;
                           java.lang.Integer recoveredValue90;
                           java.lang.Integer recoveredValue91;
                           java.lang.String recoveredValue92;
                           javax.imageio.IIOException recoveredValue93 = new javax.imageio.IIOException((switch (0) { default -> {
                              recoveredValue86 = "UN{]pZs\u0001=xr_x\u001bq^s\\iS=IxKxZi\u001b~ThUi\u001brMxI{WrLn\u001b|WmS|YxO'\u001bNO|Ii\u001btUy^e\u0001=\u001ey\u0017=XrNsO'\u001b8_1\u001b|WmS|YxO=HtAx\u0001=\u001ey";
                              recoveredValue87 = com.spire.presentation.packages.sprnhn.spr_u2156__u201C_((java.lang.String)(recoveredValue86));
                              recoveredValue88 = new java.lang.Object[3];
                              recoveredValue89 = java.lang.Integer.valueOf((int)(recoveredValue11));
                              ((java.lang.Object[])(recoveredValue88))[0] = recoveredValue89;
                              recoveredValue90 = java.lang.Integer.valueOf((int)(recoveredValue83));
                              ((java.lang.Object[])(recoveredValue88))[1] = recoveredValue90;
                              recoveredValue91 = java.lang.Integer.valueOf((int)(arg2));
                              ((java.lang.Object[])(recoveredValue88))[2] = recoveredValue91;
                              recoveredValue92 = java.lang.String.format((java.lang.String)(recoveredValue87), (java.lang.Object[])(recoveredValue88));
                              yield (java.lang.String)(recoveredValue92);
                           } }));
                           throw recoveredValue93;
                        }
                        int recoveredValue94 = (recoveredValue11 + recoveredValue83);
                        java.util.Arrays.fill((short[])(recoveredValue6), (int)(recoveredValue11), (int)(recoveredValue94), (short)((short)(recoveredValue16)));
                        int recoveredValue95 = (recoveredValue83 - 1);
                        int recoveredValue96 = (recoveredValue11 + recoveredValue95);
                        int recoveredValue97 = recoveredValue96;
                        int recoveredValue98 = recoveredValue97 + (1);
                        int recoveredValue99 = recoveredValue9 + (-1);
                        int recoveredValue100 = (int)(recoveredValue99);
                        int recoveredValue101 = (int)(recoveredValue10);
                        int recoveredValue102 = (int)(recoveredValue98);
                        int recoveredValue103 = (int)(recoveredValue98);
                        recoveredValue9 = recoveredValue100;
                        recoveredValue10 = recoveredValue101;
                        recoveredValue11 = recoveredValue102;
                        recoveredValue12 = recoveredValue103;
                        continue looprecoveredValue13;
                        }
                        default: {
                        javax.imageio.IIOException recoveredValue107 = new javax.imageio.IIOException((java.lang.String)((com.spire.presentation.packages.sprqed.spr_u2156__u201C_((java.lang.String)(("g\u001fI\fB\u000bAP\u000f?A\u0018J\u000bL\u0002N\bC\u000f\u0015Jk\u000fL\u0005K\u000fKJl\u0005K\u000f\u000f&J\u0004H\u001eGJ\u0011J\u001eR\u0001"))))));
                        throw recoveredValue107;
                        }
                     }
                  } else {
                     recoveredValue6[recoveredValue11] = recoveredValue15;
                     if (recoveredValue15 == 0) {
                        int recoveredValue108 = recoveredValue11 + (1);
                        int recoveredValue109 = recoveredValue9 + (-1);
                        int recoveredValue110 = (int)(recoveredValue109);
                        int recoveredValue111 = (int)(recoveredValue10);
                        int recoveredValue112 = (int)(recoveredValue108);
                        int recoveredValue113 = (int)(recoveredValue108);
                        recoveredValue9 = recoveredValue110;
                        recoveredValue10 = recoveredValue111;
                        recoveredValue11 = recoveredValue112;
                        recoveredValue12 = recoveredValue113;
                        continue looprecoveredValue13;
                     } else {
                        short recoveredValue114 = recoveredValue15;
                        int recoveredValue115 = recoveredValue11 + (1);
                        int recoveredValue116 = recoveredValue9 + (-1);
                        int recoveredValue117 = (int)(recoveredValue116);
                        int recoveredValue118 = (int)(recoveredValue114);
                        int recoveredValue119 = (int)(recoveredValue115);
                        int recoveredValue120 = (int)(recoveredValue115);
                        recoveredValue9 = recoveredValue117;
                        recoveredValue10 = recoveredValue118;
                        recoveredValue11 = recoveredValue119;
                        recoveredValue12 = recoveredValue120;
                        continue looprecoveredValue13;
                     }
                  }
               }
            }
         }
      } else {
         long recoveredValue121 = ((com.spire.presentation.packages.sprskea)(arg0)).spr_u21AE__u2504_((int)(3));
         long recoveredValue122 = (2L * recoveredValue121);
         long recoveredValue123 = (2L + recoveredValue122);
         int recoveredValue124 = (int)(recoveredValue123);
         int recoveredValue125 = recoveredValue124;
         long recoveredValue126 = ((com.spire.presentation.packages.sprskea)(arg0)).spr_u21AE__u2504_((int)(recoveredValue125));
         long recoveredValue127 = (2L + recoveredValue126);
         int recoveredValue128 = (int)(recoveredValue127);
         int recoveredValue129 = recoveredValue128;
         short[] recoveredValue130 = new short[arg2];
         short[] recoveredValue131 = recoveredValue130;
         int recoveredValue132 = 8;
         int recoveredValue133 = 0;
         int recoveredValue134 = (int)(recoveredValue129);
         int recoveredValue135 = (int)(recoveredValue132);
         int recoveredValue136 = (int)(recoveredValue133);
         int recoveredValue137 = (int)(0);
         looprecoveredValue138: while (true) {
            if (recoveredValue137 >= arg2) {
               return (short[])(recoveredValue131);
            } else {
               if (recoveredValue134 <= 0) {
                  return (short[])(recoveredValue131);
               } else {
                  short recoveredValue139 = ((com.spire.presentation.packages.sprldea)(recoveredValue2)).spr_u2533__u2120_((com.spire.presentation.packages.sprskea)(arg0));
                  short recoveredValue140 = recoveredValue139;
                  if (recoveredValue139 >= 16) {
                     int recoveredValue141 = 0;
                     switch (recoveredValue140) {
                        case 16: {
                        int recoveredValue142 = (int)(recoveredValue141);
                        int recoveredValue143 = (int)(recoveredValue135);
                        looprecoveredValue144: while (true) {
                           if (0 != 0) {
                              int recoveredValue145 = (int)(recoveredValue142);
                              int recoveredValue146 = (int)(recoveredValue143);
                              recoveredValue142 = recoveredValue145;
                              recoveredValue143 = recoveredValue146;
                              continue looprecoveredValue144;
                           } else {
                              int recoveredValue147 = recoveredValue143;
                              int recoveredValue148 = 2;
                              int recoveredValue149 = 3;
                              long recoveredValue150 = ((com.spire.presentation.packages.sprskea)(arg0)).spr_u21AE__u2504_((int)(recoveredValue148));
                              long recoveredValue151 = (long)(recoveredValue149);
                              long recoveredValue152 = (recoveredValue150 + recoveredValue151);
                              int recoveredValue153 = (int)(recoveredValue152);
                              int recoveredValue154 = recoveredValue153;
                              int recoveredValue155 = (recoveredValue136 + recoveredValue154);
                              if (!(recoveredValue155 <= arg2)) {
                                 java.lang.String recoveredValue157;
                                 java.lang.String recoveredValue158;
                                 java.lang.Object[] recoveredValue159;
                                 java.lang.Integer recoveredValue160;
                                 java.lang.Integer recoveredValue161;
                                 java.lang.Integer recoveredValue162;
                                 java.lang.String recoveredValue163;
                                 javax.imageio.IIOException recoveredValue164 = new javax.imageio.IIOException((switch (0) { default -> {
                                    recoveredValue157 = "UN{]pZs\u0001=xr_x\u001bq^s\\iS=IxKxZi\u001b~ThUi\u001brMxI{WrLn\u001b|WmS|YxO'\u001bNO|Ii\u001btUy^e\u0001=\u001ey\u0017=XrNsO'\u001b8_1\u001b|WmS|YxO=HtAx\u0001=\u001ey";
                                    recoveredValue158 = com.spire.presentation.packages.sprnhn.spr_u2156__u201C_((java.lang.String)(recoveredValue157));
                                    recoveredValue159 = new java.lang.Object[3];
                                    recoveredValue160 = java.lang.Integer.valueOf((int)(recoveredValue136));
                                    ((java.lang.Object[])(recoveredValue159))[0] = recoveredValue160;
                                    recoveredValue161 = java.lang.Integer.valueOf((int)(recoveredValue154));
                                    ((java.lang.Object[])(recoveredValue159))[1] = recoveredValue161;
                                    recoveredValue162 = java.lang.Integer.valueOf((int)(arg2));
                                    ((java.lang.Object[])(recoveredValue159))[2] = recoveredValue162;
                                    recoveredValue163 = java.lang.String.format((java.lang.String)(recoveredValue158), (java.lang.Object[])(recoveredValue159));
                                    yield (java.lang.String)(recoveredValue163);
                                 } }));
                                 throw recoveredValue164;
                              }
                              int recoveredValue165 = (recoveredValue136 + recoveredValue154);
                              java.util.Arrays.fill((short[])(recoveredValue131), (int)(recoveredValue136), (int)(recoveredValue165), (short)((short)(recoveredValue147)));
                              int recoveredValue166 = (recoveredValue154 - 1);
                              int recoveredValue167 = (recoveredValue136 + recoveredValue166);
                              int recoveredValue168 = recoveredValue167;
                              int recoveredValue169 = recoveredValue168 + (1);
                              int recoveredValue170 = recoveredValue134 + (-1);
                              int recoveredValue171 = (int)(recoveredValue170);
                              int recoveredValue172 = (int)(recoveredValue135);
                              int recoveredValue173 = (int)(recoveredValue169);
                              int recoveredValue174 = (int)(recoveredValue169);
                              recoveredValue134 = recoveredValue171;
                              recoveredValue135 = recoveredValue172;
                              recoveredValue136 = recoveredValue173;
                              recoveredValue137 = recoveredValue174;
                              continue looprecoveredValue138;
                           }
                        }
                        }
                        case 17: {
                        int recoveredValue175 = 3;
                        int recoveredValue176 = 3;
                        long recoveredValue177 = ((com.spire.presentation.packages.sprskea)(arg0)).spr_u21AE__u2504_((int)(recoveredValue175));
                        long recoveredValue178 = (long)(recoveredValue176);
                        long recoveredValue179 = (recoveredValue177 + recoveredValue178);
                        int recoveredValue180 = (int)(recoveredValue179);
                        int recoveredValue181 = recoveredValue180;
                        int recoveredValue182 = (recoveredValue136 + recoveredValue181);
                        if (!(recoveredValue182 <= arg2)) {
                           java.lang.String recoveredValue184;
                           java.lang.String recoveredValue185;
                           java.lang.Object[] recoveredValue186;
                           java.lang.Integer recoveredValue187;
                           java.lang.Integer recoveredValue188;
                           java.lang.Integer recoveredValue189;
                           java.lang.String recoveredValue190;
                           javax.imageio.IIOException recoveredValue191 = new javax.imageio.IIOException((switch (0) { default -> {
                              recoveredValue184 = "UN{]pZs\u0001=xr_x\u001bq^s\\iS=IxKxZi\u001b~ThUi\u001brMxI{WrLn\u001b|WmS|YxO'\u001bNO|Ii\u001btUy^e\u0001=\u001ey\u0017=XrNsO'\u001b8_1\u001b|WmS|YxO=HtAx\u0001=\u001ey";
                              recoveredValue185 = com.spire.presentation.packages.sprnhn.spr_u2156__u201C_((java.lang.String)(recoveredValue184));
                              recoveredValue186 = new java.lang.Object[3];
                              recoveredValue187 = java.lang.Integer.valueOf((int)(recoveredValue136));
                              ((java.lang.Object[])(recoveredValue186))[0] = recoveredValue187;
                              recoveredValue188 = java.lang.Integer.valueOf((int)(recoveredValue181));
                              ((java.lang.Object[])(recoveredValue186))[1] = recoveredValue188;
                              recoveredValue189 = java.lang.Integer.valueOf((int)(arg2));
                              ((java.lang.Object[])(recoveredValue186))[2] = recoveredValue189;
                              recoveredValue190 = java.lang.String.format((java.lang.String)(recoveredValue185), (java.lang.Object[])(recoveredValue186));
                              yield (java.lang.String)(recoveredValue190);
                           } }));
                           throw recoveredValue191;
                        }
                        int recoveredValue192 = (recoveredValue136 + recoveredValue181);
                        java.util.Arrays.fill((short[])(recoveredValue131), (int)(recoveredValue136), (int)(recoveredValue192), (short)((short)(recoveredValue141)));
                        int recoveredValue193 = (recoveredValue181 - 1);
                        int recoveredValue194 = (recoveredValue136 + recoveredValue193);
                        int recoveredValue195 = recoveredValue194;
                        int recoveredValue196 = recoveredValue195 + (1);
                        int recoveredValue197 = recoveredValue134 + (-1);
                        int recoveredValue198 = (int)(recoveredValue197);
                        int recoveredValue199 = (int)(recoveredValue135);
                        int recoveredValue200 = (int)(recoveredValue196);
                        int recoveredValue201 = (int)(recoveredValue196);
                        recoveredValue134 = recoveredValue198;
                        recoveredValue135 = recoveredValue199;
                        recoveredValue136 = recoveredValue200;
                        recoveredValue137 = recoveredValue201;
                        continue looprecoveredValue138;
                        }
                        case 18: {
                        int recoveredValue202 = 7;
                        int recoveredValue203 = 11;
                        long recoveredValue204 = ((com.spire.presentation.packages.sprskea)(arg0)).spr_u21AE__u2504_((int)(recoveredValue202));
                        long recoveredValue205 = (long)(recoveredValue203);
                        long recoveredValue206 = (recoveredValue204 + recoveredValue205);
                        int recoveredValue207 = (int)(recoveredValue206);
                        int recoveredValue208 = recoveredValue207;
                        int recoveredValue209 = (recoveredValue136 + recoveredValue208);
                        if (!(recoveredValue209 <= arg2)) {
                           java.lang.String recoveredValue211;
                           java.lang.String recoveredValue212;
                           java.lang.Object[] recoveredValue213;
                           java.lang.Integer recoveredValue214;
                           java.lang.Integer recoveredValue215;
                           java.lang.Integer recoveredValue216;
                           java.lang.String recoveredValue217;
                           javax.imageio.IIOException recoveredValue218 = new javax.imageio.IIOException((switch (0) { default -> {
                              recoveredValue211 = "UN{]pZs\u0001=xr_x\u001bq^s\\iS=IxKxZi\u001b~ThUi\u001brMxI{WrLn\u001b|WmS|YxO'\u001bNO|Ii\u001btUy^e\u0001=\u001ey\u0017=XrNsO'\u001b8_1\u001b|WmS|YxO=HtAx\u0001=\u001ey";
                              recoveredValue212 = com.spire.presentation.packages.sprnhn.spr_u2156__u201C_((java.lang.String)(recoveredValue211));
                              recoveredValue213 = new java.lang.Object[3];
                              recoveredValue214 = java.lang.Integer.valueOf((int)(recoveredValue136));
                              ((java.lang.Object[])(recoveredValue213))[0] = recoveredValue214;
                              recoveredValue215 = java.lang.Integer.valueOf((int)(recoveredValue208));
                              ((java.lang.Object[])(recoveredValue213))[1] = recoveredValue215;
                              recoveredValue216 = java.lang.Integer.valueOf((int)(arg2));
                              ((java.lang.Object[])(recoveredValue213))[2] = recoveredValue216;
                              recoveredValue217 = java.lang.String.format((java.lang.String)(recoveredValue212), (java.lang.Object[])(recoveredValue213));
                              yield (java.lang.String)(recoveredValue217);
                           } }));
                           throw recoveredValue218;
                        }
                        int recoveredValue219 = (recoveredValue136 + recoveredValue208);
                        java.util.Arrays.fill((short[])(recoveredValue131), (int)(recoveredValue136), (int)(recoveredValue219), (short)((short)(recoveredValue141)));
                        int recoveredValue220 = (recoveredValue208 - 1);
                        int recoveredValue221 = (recoveredValue136 + recoveredValue220);
                        int recoveredValue222 = recoveredValue221;
                        int recoveredValue223 = recoveredValue222 + (1);
                        int recoveredValue224 = recoveredValue134 + (-1);
                        int recoveredValue225 = (int)(recoveredValue224);
                        int recoveredValue226 = (int)(recoveredValue135);
                        int recoveredValue227 = (int)(recoveredValue223);
                        int recoveredValue228 = (int)(recoveredValue223);
                        recoveredValue134 = recoveredValue225;
                        recoveredValue135 = recoveredValue226;
                        recoveredValue136 = recoveredValue227;
                        recoveredValue137 = recoveredValue228;
                        continue looprecoveredValue138;
                        }
                        default: {
                        javax.imageio.IIOException recoveredValue232 = new javax.imageio.IIOException((java.lang.String)((com.spire.presentation.packages.sprqed.spr_u2156__u201C_((java.lang.String)(("g\u001fI\fB\u000bAP\u000f?A\u0018J\u000bL\u0002N\bC\u000f\u0015Jk\u000fL\u0005K\u000fKJl\u0005K\u000f\u000f&J\u0004H\u001eGJ\u0011J\u001eR\u0001"))))));
                        throw recoveredValue232;
                        }
                     }
                  } else {
                     recoveredValue131[recoveredValue136] = recoveredValue140;
                     if (recoveredValue140 == 0) {
                        int recoveredValue233 = recoveredValue136 + (1);
                        int recoveredValue234 = recoveredValue134 + (-1);
                        int recoveredValue235 = (int)(recoveredValue234);
                        int recoveredValue236 = (int)(recoveredValue135);
                        int recoveredValue237 = (int)(recoveredValue233);
                        int recoveredValue238 = (int)(recoveredValue233);
                        recoveredValue134 = recoveredValue235;
                        recoveredValue135 = recoveredValue236;
                        recoveredValue136 = recoveredValue237;
                        recoveredValue137 = recoveredValue238;
                        continue looprecoveredValue138;
                     } else {
                        short recoveredValue239 = recoveredValue140;
                        int recoveredValue240 = recoveredValue136 + (1);
                        int recoveredValue241 = recoveredValue134 + (-1);
                        int recoveredValue242 = (int)(recoveredValue241);
                        int recoveredValue243 = (int)(recoveredValue239);
                        int recoveredValue244 = (int)(recoveredValue240);
                        int recoveredValue245 = (int)(recoveredValue240);
                        recoveredValue134 = recoveredValue242;
                        recoveredValue135 = recoveredValue243;
                        recoveredValue136 = recoveredValue244;
                        recoveredValue137 = recoveredValue245;
                        continue looprecoveredValue138;
                     }
                  }
               }
            }
         }
      }
   }


   private sprldea(short[] arg0, int arg1) {
      super();
      int[] recoveredValue0 = new int[256];
      this.spr_u201D_ = recoveredValue0;
      java.util.ArrayList recoveredValue2 = new java.util.ArrayList();
      this.spr_u2026_ = (java.util.List<int[]>)(recoveredValue2);
      this.spr_u2519__uFEFF__u2014__uFEFF__u2014_((short[])(arg0), (int)(arg1));
      return;
   }

   public sprldea(com.spire.presentation.packages.sprskea arg0, int arg1) throws java.io.IOException {
      super();
      int[] recoveredValue0 = new int[256];
      this.spr_u201D_ = recoveredValue0;
      java.util.ArrayList recoveredValue2 = new java.util.ArrayList();
      this.spr_u2026_ = (java.util.List<int[]>)(recoveredValue2);
      int recoveredValue3 = ((com.spire.presentation.packages.sprskea)(arg0)).spr_u2018__u2517_();
      int recoveredValue7;
      joinrecoveredValue4: {
if (recoveredValue3 != 1) {
         recoveredValue7 = (int)(0);
         break joinrecoveredValue4;
      } else {
         recoveredValue7 = (int)(1);
         break joinrecoveredValue4;
      }
      }
      int recoveredValue8 = recoveredValue7;
      if (recoveredValue8 == 0) {
         long recoveredValue9 = ((com.spire.presentation.packages.sprskea)(arg0)).spr_u21AE__u2504_((int)(4));
         long recoveredValue10 = (recoveredValue9 + 4L);
         int recoveredValue11 = (int)(recoveredValue10);
         int recoveredValue12 = recoveredValue11;
         int[] recoveredValue13 = com.spire.presentation.packages.sprldea.spr_u203C_;
         int recoveredValue14 = recoveredValue13.length;
         short[] recoveredValue15 = new short[recoveredValue14];
         short[] recoveredValue16 = recoveredValue15;
         int recoveredValue17 = 0;
         int recoveredValue18 = 0;
         int recoveredValue19 = (int)(recoveredValue17);
         int recoveredValue20 = (int)(recoveredValue18);
         int recoveredValue21 = (int)(0);
         looprecoveredValue22: while (true) {
            if (recoveredValue21 >= recoveredValue12) {
               short[] recoveredValue23 = com.spire.presentation.packages.sprldea.spr_u251F__u2120_((com.spire.presentation.packages.sprskea)(arg0), (short[])(recoveredValue16), (int)(arg1), (int)(recoveredValue19));
               short[] recoveredValue24 = recoveredValue23;
               this.spr_u232B__uFEFF__u2014__uFEFF__u2014_((short[])(recoveredValue24));
               return;
            } else {
               long recoveredValue25 = ((com.spire.presentation.packages.sprskea)(arg0)).spr_u21AE__u2504_((int)(3));
               int recoveredValue26 = (int)(recoveredValue25);
               short recoveredValue27 = (short)(recoveredValue26);
               short recoveredValue28 = recoveredValue27;
               int[] recoveredValue29 = com.spire.presentation.packages.sprldea.spr_u203C_;
               int recoveredValue30 = recoveredValue29[recoveredValue20];
               recoveredValue16[recoveredValue30] = recoveredValue28;
               int recoveredValue35;
               joinrecoveredValue31: {
         if (recoveredValue28 <= 0) {
                  recoveredValue35 = (int)(recoveredValue19);
                  break joinrecoveredValue31;
               } else {
                  int recoveredValue33 = recoveredValue19 + (1);
                  recoveredValue35 = (int)(recoveredValue33);
                  break joinrecoveredValue31;
               }
               }
               int recoveredValue36 = recoveredValue20 + (1);
               int recoveredValue37 = (int)(recoveredValue35);
               int recoveredValue38 = (int)(recoveredValue36);
               int recoveredValue39 = (int)(recoveredValue36);
               recoveredValue19 = recoveredValue37;
               recoveredValue20 = recoveredValue38;
               recoveredValue21 = recoveredValue39;
               continue looprecoveredValue22;
            }
         }
      } else {
         int recoveredValue40 = ((com.spire.presentation.packages.sprskea)(arg0)).spr_u2018__u2517_();
         int recoveredValue41 = (recoveredValue40 + 1);
         int recoveredValue42 = recoveredValue41;
         int recoveredValue43 = ((com.spire.presentation.packages.sprskea)(arg0)).spr_u2018__u2517_();
         int recoveredValue47;
         joinrecoveredValue44: {
   if (recoveredValue43 != 1) {
            recoveredValue47 = (int)(0);
            break joinrecoveredValue44;
         } else {
            recoveredValue47 = (int)(1);
            break joinrecoveredValue44;
         }
         }
         int recoveredValue48 = recoveredValue47;
         int recoveredValue52;
         joinrecoveredValue49: {
   if (recoveredValue48 == 0) {
            recoveredValue52 = (int)(1);
            break joinrecoveredValue49;
         } else {
            recoveredValue52 = (int)(8);
            break joinrecoveredValue49;
         }
         }
         long recoveredValue53 = ((com.spire.presentation.packages.sprskea)(arg0)).spr_u21AE__u2504_((int)(recoveredValue52));
         int recoveredValue54 = (int)(recoveredValue53);
         short recoveredValue55 = (short)(recoveredValue54);
         short recoveredValue56 = recoveredValue55;
         if (recoveredValue42 != 2) {
            int[] recoveredValue57 = ((com.spire.presentation.packages.sprldea)(this)).spr_u201D_;
            java.util.Arrays.fill((int[])(recoveredValue57), (int)(recoveredValue56));
            return;
         } else {
            long recoveredValue58 = ((com.spire.presentation.packages.sprskea)(arg0)).spr_u21AE__u2504_((int)(8));
            int recoveredValue59 = (int)(recoveredValue58);
            short recoveredValue60 = (short)(recoveredValue59);
            short recoveredValue61 = recoveredValue60;
            int recoveredValue62 = 0;
            int recoveredValue63 = (int)(recoveredValue62);
            int recoveredValue64 = (int)(0);
            looprecoveredValue65: while (true) {
               if (recoveredValue64 >= 256) {
                  return;
               } else {
                  int[] recoveredValue66 = ((com.spire.presentation.packages.sprldea)(this)).spr_u201D_;
                  int recoveredValue67 = (65536 | recoveredValue56);
                  recoveredValue66[recoveredValue63] = recoveredValue67;
                  int[] recoveredValue68 = ((com.spire.presentation.packages.sprldea)(this)).spr_u201D_;
                  int recoveredValue69 = (recoveredValue63 + 1);
                  int recoveredValue70 = (65536 | recoveredValue61);
                  int recoveredValue71 = recoveredValue63 + (2);
                  recoveredValue68[recoveredValue69] = recoveredValue70;
                  int recoveredValue72 = (int)(recoveredValue71);
                  int recoveredValue73 = (int)(recoveredValue71);
                  recoveredValue63 = recoveredValue72;
                  recoveredValue64 = recoveredValue73;
                  continue looprecoveredValue65;
               }
            }
         }
      }
   }
}
