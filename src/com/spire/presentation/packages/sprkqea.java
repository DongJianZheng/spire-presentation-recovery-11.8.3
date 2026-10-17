package com.spire.presentation.packages;

public class sprkqea {
   private final sprfja spr_u2020_;
   private final int spr_u2026_;
   private int spr_u203C_;
   private byte[] spr_u201D_;
   private final int spr_u2031_;

   public void spr_u2021__u2122__uFEFF__u2014_/* $VF was: spr‡™﻿— */() {
      byte[] abyte = new byte[this.spr_u2031_];
      boolean flag = true;
      this.spr_u201D_ = abyte;
      this.spr_u203C_ = 0;
   }

   public void spr_u2587__u2444_(byte[] arg0, int arg1) {
      int recoveredValue0 = arg1;
      int recoveredValue1 = 0;
      int recoveredValue2 = (int)(recoveredValue0);
      int recoveredValue3 = (int)(recoveredValue1);
      looprecoveredValue4: while (true) {
         int recoveredValue5 = ((com.spire.presentation.packages.sprkqea)(this)).spr_u2026_;
         byte[] recoveredValue6 = ((com.spire.presentation.packages.sprkqea)(this)).spr_u201D_;
         int recoveredValue7 = ((com.spire.presentation.packages.sprkqea)(this)).spr_u203C_;
         int recoveredValue8 = com.spire.presentation.packages.sprkqea.spr_u2030__u2122__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue3), (int)(recoveredValue5), (byte[])(recoveredValue6), (int)(recoveredValue7));
         ((com.spire.presentation.packages.sprkqea)(this)).spr_u203C_ = recoveredValue8;
         int recoveredValue9 = ((com.spire.presentation.packages.sprkqea)(this)).spr_u2026_;
         int recoveredValue10 = (recoveredValue3 + recoveredValue9);
         int recoveredValue11 = recoveredValue10;
         int recoveredValue12 = ((com.spire.presentation.packages.sprkqea)(this)).spr_u2026_;
         int recoveredValue13 = (recoveredValue2 - recoveredValue12);
         int recoveredValue14 = recoveredValue13;
         int recoveredValue15 = ((com.spire.presentation.packages.sprkqea)(this)).spr_u2026_;
         if (recoveredValue13 >= recoveredValue15) {
            int recoveredValue16 = (int)(recoveredValue14);
            int recoveredValue17 = (int)(recoveredValue11);
            recoveredValue2 = recoveredValue16;
            recoveredValue3 = recoveredValue17;
            continue looprecoveredValue4;
         } else {
            if (!(recoveredValue14 == 0)) {
               com.spire.presentation.packages.sprkcfa recoveredValue21 = new com.spire.presentation.packages.sprkcfa((java.lang.String)((com.spire.presentation.packages.sprtada.spr_u2156__u201C_((java.lang.String)(("\u0014\\%\u00143@2]0\u0014(U3\u0014#[2F5D4\u0014$U4U`U.P`W!Z.[4\u0014\"Q`P%W/P%Pn"))))));
               throw recoveredValue21;
            }
            return;
         }
      }
   }

   public sprkqea(sprfja sprfja, int i, int j, int k) {
      this.spr_u2020_ = sprfja;
      int l;
      int i1 = l = (j * k + 7) / 8;
      this.spr_u2031_ = (i1 + (i1 + 127) / 128) * i;
      this.spr_u2026_ = l;
   }

   public void spr_u222F__u00A7__uFEFF__u2014_/* $VF was: spr∯§﻿— */(int i) {
      this.spr_u2020_.spr_u251B__u2019_/* $VF was: spr┛’ */(this.spr_u201D_, this.spr_u203C_);
      this.spr_u2020_.spr_u2518__u2018_/* $VF was: spr┘‘ */(i);
   }

   private static int spr_u2030__u2122__uFEFF__u2014_(byte[] arg0, int arg1, int arg2, byte[] arg3, int arg4) {
      int recoveredValue0 = (arg1 + arg2);
      int recoveredValue1 = (recoveredValue0 - 1);
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = (recoveredValue1 - 1);
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = (int)(arg1);
      int recoveredValue6 = (int)(arg4);
      looprecoveredValue7: while (true) {
         if (recoveredValue5 > recoveredValue2) {
            return (int)(recoveredValue6);
         } else {
            int recoveredValue8 = 1;
            byte recoveredValue9 = arg0[recoveredValue5];
            byte recoveredValue10 = recoveredValue9;
            int recoveredValue11 = (int)(recoveredValue5);
            int recoveredValue12 = (int)(recoveredValue8);
            int recoveredValue13 = (int)(recoveredValue8);
            looprecoveredValue14: while (true) {
               if (recoveredValue13 >= 127) {
                  int recoveredValue25;
                  int recoveredValue26;
                  joinrecoveredValue15: {
            if (recoveredValue12 <= 1) {
                     recoveredValue25 = (int)(recoveredValue11);
            recoveredValue26 = (int)(recoveredValue6);
                     break joinrecoveredValue15;
                  } else {
                     int recoveredValue17 = recoveredValue11 + (1);
                     int recoveredValue18 = (recoveredValue12 - 1);
                     int recoveredValue19 = recoveredValue6 + (1);
                     int recoveredValue20 = -(recoveredValue18);
                     int recoveredValue21 = (recoveredValue20 & 255);
                     byte recoveredValue22 = (byte)(recoveredValue21);
                     arg3[recoveredValue6] = recoveredValue22;
                     int recoveredValue23 = recoveredValue19 + (1);
                     arg3[recoveredValue19] = recoveredValue10;
                     recoveredValue25 = (int)(recoveredValue17);
            recoveredValue26 = (int)(recoveredValue23);
                     break joinrecoveredValue15;
                  }
                  }
                  int recoveredValue27 = 0;
                  int recoveredValue28 = recoveredValue26;
                  int recoveredValue29 = (int)(recoveredValue25);
                  int recoveredValue30 = (int)(recoveredValue26);
                  int recoveredValue31 = (int)(recoveredValue27);
                  int recoveredValue32 = (int)(recoveredValue27);
                  looprecoveredValue33: while (true) {
                     if (recoveredValue32 >= 128) {
                        int recoveredValue41;
                        joinrecoveredValue34: {
                  if (recoveredValue31 <= 0) {
                           recoveredValue41 = (int)(recoveredValue30);
                           break joinrecoveredValue34;
                        } else {
                           int recoveredValue36 = (recoveredValue31 - 1);
                           int recoveredValue37 = (recoveredValue36 & 255);
                           byte recoveredValue38 = (byte)(recoveredValue37);
                           int recoveredValue39 = recoveredValue30 + (1);
                           arg3[recoveredValue28] = recoveredValue38;
                           recoveredValue41 = (int)(recoveredValue39);
                           break joinrecoveredValue34;
                        }
                        }
                        if (recoveredValue29 != recoveredValue2) {
                           int recoveredValue42 = (int)(recoveredValue29);
                           int recoveredValue43 = (int)(recoveredValue41);
                           recoveredValue5 = recoveredValue42;
                           recoveredValue6 = recoveredValue43;
                           continue looprecoveredValue7;
                        } else {
                           if (recoveredValue31 <= 0) {
                              int recoveredValue44 = recoveredValue41 + (1);
                              arg3[recoveredValue41] = (byte)(0);
                              int recoveredValue45 = recoveredValue29 + (1);
                              int recoveredValue46 = recoveredValue44 + (1);
                              byte recoveredValue47 = arg0[recoveredValue29];
                              arg3[recoveredValue44] = recoveredValue47;
                              int recoveredValue48 = (int)(recoveredValue45);
                              int recoveredValue49 = (int)(recoveredValue46);
                              recoveredValue5 = recoveredValue48;
                              recoveredValue6 = recoveredValue49;
                              continue looprecoveredValue7;
                           } else {
                              if (recoveredValue31 >= 128) {
                                 int recoveredValue50 = recoveredValue41 + (1);
                                 arg3[recoveredValue41] = (byte)(0);
                                 int recoveredValue51 = recoveredValue29 + (1);
                                 int recoveredValue52 = recoveredValue50 + (1);
                                 byte recoveredValue53 = arg0[recoveredValue29];
                                 arg3[recoveredValue50] = recoveredValue53;
                                 int recoveredValue54 = (int)(recoveredValue51);
                                 int recoveredValue55 = (int)(recoveredValue52);
                                 recoveredValue5 = recoveredValue54;
                                 recoveredValue6 = recoveredValue55;
                                 continue looprecoveredValue7;
                              } else {
                                 byte recoveredValue56 = arg3[recoveredValue28];
                                 int recoveredValue57 = (recoveredValue56 + 1);
                                 byte recoveredValue58 = (byte)(recoveredValue57);
                                 int recoveredValue59 = recoveredValue41 + (1);
                                 arg3[recoveredValue28] = recoveredValue58;
                                 byte recoveredValue60 = arg0[recoveredValue29];
                                 int recoveredValue61 = recoveredValue29 + (1);
                                 arg3[recoveredValue41] = recoveredValue60;
                                 int recoveredValue62 = (int)(recoveredValue61);
                                 int recoveredValue63 = (int)(recoveredValue59);
                                 recoveredValue5 = recoveredValue62;
                                 recoveredValue6 = recoveredValue63;
                                 continue looprecoveredValue7;
                              }
                           }
                        }
                     } else {
                        if (recoveredValue29 >= recoveredValue2) {
                           if (recoveredValue29 >= recoveredValue4) {
                              int recoveredValue71;
                              joinrecoveredValue64: {
                        if (recoveredValue31 <= 0) {
                                 recoveredValue71 = (int)(recoveredValue30);
                                 break joinrecoveredValue64;
                              } else {
                                 int recoveredValue66 = (recoveredValue31 - 1);
                                 int recoveredValue67 = (recoveredValue66 & 255);
                                 byte recoveredValue68 = (byte)(recoveredValue67);
                                 int recoveredValue69 = recoveredValue30 + (1);
                                 arg3[recoveredValue28] = recoveredValue68;
                                 recoveredValue71 = (int)(recoveredValue69);
                                 break joinrecoveredValue64;
                              }
                              }
                              if (recoveredValue29 != recoveredValue2) {
                                 int recoveredValue72 = (int)(recoveredValue29);
                                 int recoveredValue73 = (int)(recoveredValue71);
                                 recoveredValue5 = recoveredValue72;
                                 recoveredValue6 = recoveredValue73;
                                 continue looprecoveredValue7;
                              } else {
                                 if (recoveredValue31 <= 0) {
                                    int recoveredValue74 = recoveredValue71 + (1);
                                    arg3[recoveredValue71] = (byte)(0);
                                    int recoveredValue75 = recoveredValue29 + (1);
                                    int recoveredValue76 = recoveredValue74 + (1);
                                    byte recoveredValue77 = arg0[recoveredValue29];
                                    arg3[recoveredValue74] = recoveredValue77;
                                    int recoveredValue78 = (int)(recoveredValue75);
                                    int recoveredValue79 = (int)(recoveredValue76);
                                    recoveredValue5 = recoveredValue78;
                                    recoveredValue6 = recoveredValue79;
                                    continue looprecoveredValue7;
                                 } else {
                                    if (recoveredValue31 >= 128) {
                                       int recoveredValue80 = recoveredValue71 + (1);
                                       arg3[recoveredValue71] = (byte)(0);
                                       int recoveredValue81 = recoveredValue29 + (1);
                                       int recoveredValue82 = recoveredValue80 + (1);
                                       byte recoveredValue83 = arg0[recoveredValue29];
                                       arg3[recoveredValue80] = recoveredValue83;
                                       int recoveredValue84 = (int)(recoveredValue81);
                                       int recoveredValue85 = (int)(recoveredValue82);
                                       recoveredValue5 = recoveredValue84;
                                       recoveredValue6 = recoveredValue85;
                                       continue looprecoveredValue7;
                                    } else {
                                       byte recoveredValue86 = arg3[recoveredValue28];
                                       int recoveredValue87 = (recoveredValue86 + 1);
                                       byte recoveredValue88 = (byte)(recoveredValue87);
                                       int recoveredValue89 = recoveredValue71 + (1);
                                       arg3[recoveredValue28] = recoveredValue88;
                                       byte recoveredValue90 = arg0[recoveredValue29];
                                       int recoveredValue91 = recoveredValue29 + (1);
                                       arg3[recoveredValue71] = recoveredValue90;
                                       int recoveredValue92 = (int)(recoveredValue91);
                                       int recoveredValue93 = (int)(recoveredValue89);
                                       recoveredValue5 = recoveredValue92;
                                       recoveredValue6 = recoveredValue93;
                                       continue looprecoveredValue7;
                                    }
                                 }
                              }
                           } else {
                              byte recoveredValue94 = arg0[recoveredValue29];
                              int recoveredValue95 = (recoveredValue94 & 255);
                              int recoveredValue96 = (recoveredValue29 + 2);
                              byte recoveredValue97 = arg0[recoveredValue96];
                              int recoveredValue98 = (recoveredValue97 & 255);
                              if (recoveredValue95 == recoveredValue98) {
                                 int recoveredValue106;
                                 joinrecoveredValue99: {
                           if (recoveredValue31 <= 0) {
                                    recoveredValue106 = (int)(recoveredValue30);
                                    break joinrecoveredValue99;
                                 } else {
                                    int recoveredValue101 = (recoveredValue31 - 1);
                                    int recoveredValue102 = (recoveredValue101 & 255);
                                    byte recoveredValue103 = (byte)(recoveredValue102);
                                    int recoveredValue104 = recoveredValue30 + (1);
                                    arg3[recoveredValue28] = recoveredValue103;
                                    recoveredValue106 = (int)(recoveredValue104);
                                    break joinrecoveredValue99;
                                 }
                                 }
                                 if (recoveredValue29 != recoveredValue2) {
                                    int recoveredValue107 = (int)(recoveredValue29);
                                    int recoveredValue108 = (int)(recoveredValue106);
                                    recoveredValue5 = recoveredValue107;
                                    recoveredValue6 = recoveredValue108;
                                    continue looprecoveredValue7;
                                 } else {
                                    if (recoveredValue31 <= 0) {
                                       int recoveredValue109 = recoveredValue106 + (1);
                                       arg3[recoveredValue106] = (byte)(0);
                                       int recoveredValue110 = recoveredValue29 + (1);
                                       int recoveredValue111 = recoveredValue109 + (1);
                                       byte recoveredValue112 = arg0[recoveredValue29];
                                       arg3[recoveredValue109] = recoveredValue112;
                                       int recoveredValue113 = (int)(recoveredValue110);
                                       int recoveredValue114 = (int)(recoveredValue111);
                                       recoveredValue5 = recoveredValue113;
                                       recoveredValue6 = recoveredValue114;
                                       continue looprecoveredValue7;
                                    } else {
                                       if (recoveredValue31 >= 128) {
                                          int recoveredValue115 = recoveredValue106 + (1);
                                          arg3[recoveredValue106] = (byte)(0);
                                          int recoveredValue116 = recoveredValue29 + (1);
                                          int recoveredValue117 = recoveredValue115 + (1);
                                          byte recoveredValue118 = arg0[recoveredValue29];
                                          arg3[recoveredValue115] = recoveredValue118;
                                          int recoveredValue119 = (int)(recoveredValue116);
                                          int recoveredValue120 = (int)(recoveredValue117);
                                          recoveredValue5 = recoveredValue119;
                                          recoveredValue6 = recoveredValue120;
                                          continue looprecoveredValue7;
                                       } else {
                                          byte recoveredValue121 = arg3[recoveredValue28];
                                          int recoveredValue122 = (recoveredValue121 + 1);
                                          byte recoveredValue123 = (byte)(recoveredValue122);
                                          int recoveredValue124 = recoveredValue106 + (1);
                                          arg3[recoveredValue28] = recoveredValue123;
                                          byte recoveredValue125 = arg0[recoveredValue29];
                                          int recoveredValue126 = recoveredValue29 + (1);
                                          arg3[recoveredValue106] = recoveredValue125;
                                          int recoveredValue127 = (int)(recoveredValue126);
                                          int recoveredValue128 = (int)(recoveredValue124);
                                          recoveredValue5 = recoveredValue127;
                                          recoveredValue6 = recoveredValue128;
                                          continue looprecoveredValue7;
                                       }
                                    }
                                 }
                              } else {
                                 int recoveredValue129 = recoveredValue31 + (1);
                                 int recoveredValue130 = recoveredValue30 + (1);
                                 byte recoveredValue131 = arg0[recoveredValue29];
                                 int recoveredValue132 = recoveredValue29 + (1);
                                 arg3[recoveredValue130] = recoveredValue131;
                                 int recoveredValue133 = (int)(recoveredValue132);
                                 int recoveredValue134 = (int)(recoveredValue130);
                                 int recoveredValue135 = (int)(recoveredValue129);
                                 int recoveredValue136 = (int)(recoveredValue129);
                                 recoveredValue29 = recoveredValue133;
                                 recoveredValue30 = recoveredValue134;
                                 recoveredValue31 = recoveredValue135;
                                 recoveredValue32 = recoveredValue136;
                                 continue looprecoveredValue33;
                              }
                           }
                        } else {
                           byte recoveredValue137 = arg0[recoveredValue29];
                           int recoveredValue138 = (recoveredValue137 & 255);
                           int recoveredValue139 = (recoveredValue29 + 1);
                           byte recoveredValue140 = arg0[recoveredValue139];
                           int recoveredValue141 = (recoveredValue140 & 255);
                           if (recoveredValue138 != recoveredValue141) {
                              int recoveredValue142 = recoveredValue31 + (1);
                              int recoveredValue143 = recoveredValue30 + (1);
                              byte recoveredValue144 = arg0[recoveredValue29];
                              int recoveredValue145 = recoveredValue29 + (1);
                              arg3[recoveredValue143] = recoveredValue144;
                              int recoveredValue146 = (int)(recoveredValue145);
                              int recoveredValue147 = (int)(recoveredValue143);
                              int recoveredValue148 = (int)(recoveredValue142);
                              int recoveredValue149 = (int)(recoveredValue142);
                              recoveredValue29 = recoveredValue146;
                              recoveredValue30 = recoveredValue147;
                              recoveredValue31 = recoveredValue148;
                              recoveredValue32 = recoveredValue149;
                              continue looprecoveredValue33;
                           } else {
                              if (recoveredValue29 >= recoveredValue4) {
                                 int recoveredValue157;
                                 joinrecoveredValue150: {
                           if (recoveredValue31 <= 0) {
                                    recoveredValue157 = (int)(recoveredValue30);
                                    break joinrecoveredValue150;
                                 } else {
                                    int recoveredValue152 = (recoveredValue31 - 1);
                                    int recoveredValue153 = (recoveredValue152 & 255);
                                    byte recoveredValue154 = (byte)(recoveredValue153);
                                    int recoveredValue155 = recoveredValue30 + (1);
                                    arg3[recoveredValue28] = recoveredValue154;
                                    recoveredValue157 = (int)(recoveredValue155);
                                    break joinrecoveredValue150;
                                 }
                                 }
                                 if (recoveredValue29 != recoveredValue2) {
                                    int recoveredValue158 = (int)(recoveredValue29);
                                    int recoveredValue159 = (int)(recoveredValue157);
                                    recoveredValue5 = recoveredValue158;
                                    recoveredValue6 = recoveredValue159;
                                    continue looprecoveredValue7;
                                 } else {
                                    if (recoveredValue31 <= 0) {
                                       int recoveredValue160 = recoveredValue157 + (1);
                                       arg3[recoveredValue157] = (byte)(0);
                                       int recoveredValue161 = recoveredValue29 + (1);
                                       int recoveredValue162 = recoveredValue160 + (1);
                                       byte recoveredValue163 = arg0[recoveredValue29];
                                       arg3[recoveredValue160] = recoveredValue163;
                                       int recoveredValue164 = (int)(recoveredValue161);
                                       int recoveredValue165 = (int)(recoveredValue162);
                                       recoveredValue5 = recoveredValue164;
                                       recoveredValue6 = recoveredValue165;
                                       continue looprecoveredValue7;
                                    } else {
                                       if (recoveredValue31 >= 128) {
                                          int recoveredValue166 = recoveredValue157 + (1);
                                          arg3[recoveredValue157] = (byte)(0);
                                          int recoveredValue167 = recoveredValue29 + (1);
                                          int recoveredValue168 = recoveredValue166 + (1);
                                          byte recoveredValue169 = arg0[recoveredValue29];
                                          arg3[recoveredValue166] = recoveredValue169;
                                          int recoveredValue170 = (int)(recoveredValue167);
                                          int recoveredValue171 = (int)(recoveredValue168);
                                          recoveredValue5 = recoveredValue170;
                                          recoveredValue6 = recoveredValue171;
                                          continue looprecoveredValue7;
                                       } else {
                                          byte recoveredValue172 = arg3[recoveredValue28];
                                          int recoveredValue173 = (recoveredValue172 + 1);
                                          byte recoveredValue174 = (byte)(recoveredValue173);
                                          int recoveredValue175 = recoveredValue157 + (1);
                                          arg3[recoveredValue28] = recoveredValue174;
                                          byte recoveredValue176 = arg0[recoveredValue29];
                                          int recoveredValue177 = recoveredValue29 + (1);
                                          arg3[recoveredValue157] = recoveredValue176;
                                          int recoveredValue178 = (int)(recoveredValue177);
                                          int recoveredValue179 = (int)(recoveredValue175);
                                          recoveredValue5 = recoveredValue178;
                                          recoveredValue6 = recoveredValue179;
                                          continue looprecoveredValue7;
                                       }
                                    }
                                 }
                              } else {
                                 byte recoveredValue180 = arg0[recoveredValue29];
                                 int recoveredValue181 = (recoveredValue180 & 255);
                                 int recoveredValue182 = (recoveredValue29 + 2);
                                 byte recoveredValue183 = arg0[recoveredValue182];
                                 int recoveredValue184 = (recoveredValue183 & 255);
                                 if (recoveredValue181 == recoveredValue184) {
                                    int recoveredValue192;
                                    joinrecoveredValue185: {
                              if (recoveredValue31 <= 0) {
                                       recoveredValue192 = (int)(recoveredValue30);
                                       break joinrecoveredValue185;
                                    } else {
                                       int recoveredValue187 = (recoveredValue31 - 1);
                                       int recoveredValue188 = (recoveredValue187 & 255);
                                       byte recoveredValue189 = (byte)(recoveredValue188);
                                       int recoveredValue190 = recoveredValue30 + (1);
                                       arg3[recoveredValue28] = recoveredValue189;
                                       recoveredValue192 = (int)(recoveredValue190);
                                       break joinrecoveredValue185;
                                    }
                                    }
                                    if (recoveredValue29 != recoveredValue2) {
                                       int recoveredValue193 = (int)(recoveredValue29);
                                       int recoveredValue194 = (int)(recoveredValue192);
                                       recoveredValue5 = recoveredValue193;
                                       recoveredValue6 = recoveredValue194;
                                       continue looprecoveredValue7;
                                    } else {
                                       if (recoveredValue31 <= 0) {
                                          int recoveredValue195 = recoveredValue192 + (1);
                                          arg3[recoveredValue192] = (byte)(0);
                                          int recoveredValue196 = recoveredValue29 + (1);
                                          int recoveredValue197 = recoveredValue195 + (1);
                                          byte recoveredValue198 = arg0[recoveredValue29];
                                          arg3[recoveredValue195] = recoveredValue198;
                                          int recoveredValue199 = (int)(recoveredValue196);
                                          int recoveredValue200 = (int)(recoveredValue197);
                                          recoveredValue5 = recoveredValue199;
                                          recoveredValue6 = recoveredValue200;
                                          continue looprecoveredValue7;
                                       } else {
                                          if (recoveredValue31 >= 128) {
                                             int recoveredValue201 = recoveredValue192 + (1);
                                             arg3[recoveredValue192] = (byte)(0);
                                             int recoveredValue202 = recoveredValue29 + (1);
                                             int recoveredValue203 = recoveredValue201 + (1);
                                             byte recoveredValue204 = arg0[recoveredValue29];
                                             arg3[recoveredValue201] = recoveredValue204;
                                             int recoveredValue205 = (int)(recoveredValue202);
                                             int recoveredValue206 = (int)(recoveredValue203);
                                             recoveredValue5 = recoveredValue205;
                                             recoveredValue6 = recoveredValue206;
                                             continue looprecoveredValue7;
                                          } else {
                                             byte recoveredValue207 = arg3[recoveredValue28];
                                             int recoveredValue208 = (recoveredValue207 + 1);
                                             byte recoveredValue209 = (byte)(recoveredValue208);
                                             int recoveredValue210 = recoveredValue192 + (1);
                                             arg3[recoveredValue28] = recoveredValue209;
                                             byte recoveredValue211 = arg0[recoveredValue29];
                                             int recoveredValue212 = recoveredValue29 + (1);
                                             arg3[recoveredValue192] = recoveredValue211;
                                             int recoveredValue213 = (int)(recoveredValue212);
                                             int recoveredValue214 = (int)(recoveredValue210);
                                             recoveredValue5 = recoveredValue213;
                                             recoveredValue6 = recoveredValue214;
                                             continue looprecoveredValue7;
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue215 = recoveredValue31 + (1);
                                    int recoveredValue216 = recoveredValue30 + (1);
                                    byte recoveredValue217 = arg0[recoveredValue29];
                                    int recoveredValue218 = recoveredValue29 + (1);
                                    arg3[recoveredValue216] = recoveredValue217;
                                    int recoveredValue219 = (int)(recoveredValue218);
                                    int recoveredValue220 = (int)(recoveredValue216);
                                    int recoveredValue221 = (int)(recoveredValue215);
                                    int recoveredValue222 = (int)(recoveredValue215);
                                    recoveredValue29 = recoveredValue219;
                                    recoveredValue30 = recoveredValue220;
                                    recoveredValue31 = recoveredValue221;
                                    recoveredValue32 = recoveredValue222;
                                    continue looprecoveredValue33;
                                 }
                              }
                           }
                        }
                     }
                  }
               } else {
                  if (recoveredValue11 >= recoveredValue2) {
                     int recoveredValue233;
                     int recoveredValue234;
                     joinrecoveredValue223: {
               if (recoveredValue12 <= 1) {
                        recoveredValue233 = (int)(recoveredValue11);
               recoveredValue234 = (int)(recoveredValue6);
                        break joinrecoveredValue223;
                     } else {
                        int recoveredValue225 = recoveredValue11 + (1);
                        int recoveredValue226 = (recoveredValue12 - 1);
                        int recoveredValue227 = recoveredValue6 + (1);
                        int recoveredValue228 = -(recoveredValue226);
                        int recoveredValue229 = (recoveredValue228 & 255);
                        byte recoveredValue230 = (byte)(recoveredValue229);
                        arg3[recoveredValue6] = recoveredValue230;
                        int recoveredValue231 = recoveredValue227 + (1);
                        arg3[recoveredValue227] = recoveredValue10;
                        recoveredValue233 = (int)(recoveredValue225);
               recoveredValue234 = (int)(recoveredValue231);
                        break joinrecoveredValue223;
                     }
                     }
                     int recoveredValue235 = 0;
                     int recoveredValue236 = recoveredValue234;
                     int recoveredValue237 = (int)(recoveredValue233);
                     int recoveredValue238 = (int)(recoveredValue234);
                     int recoveredValue239 = (int)(recoveredValue235);
                     int recoveredValue240 = (int)(recoveredValue235);
                     looprecoveredValue241: while (true) {
                        if (recoveredValue240 >= 128) {
                           int recoveredValue249;
                           joinrecoveredValue242: {
                     if (recoveredValue239 <= 0) {
                              recoveredValue249 = (int)(recoveredValue238);
                              break joinrecoveredValue242;
                           } else {
                              int recoveredValue244 = (recoveredValue239 - 1);
                              int recoveredValue245 = (recoveredValue244 & 255);
                              byte recoveredValue246 = (byte)(recoveredValue245);
                              int recoveredValue247 = recoveredValue238 + (1);
                              arg3[recoveredValue236] = recoveredValue246;
                              recoveredValue249 = (int)(recoveredValue247);
                              break joinrecoveredValue242;
                           }
                           }
                           if (recoveredValue237 != recoveredValue2) {
                              int recoveredValue250 = (int)(recoveredValue237);
                              int recoveredValue251 = (int)(recoveredValue249);
                              recoveredValue5 = recoveredValue250;
                              recoveredValue6 = recoveredValue251;
                              continue looprecoveredValue7;
                           } else {
                              if (recoveredValue239 <= 0) {
                                 int recoveredValue252 = recoveredValue249 + (1);
                                 arg3[recoveredValue249] = (byte)(0);
                                 int recoveredValue253 = recoveredValue237 + (1);
                                 int recoveredValue254 = recoveredValue252 + (1);
                                 byte recoveredValue255 = arg0[recoveredValue237];
                                 arg3[recoveredValue252] = recoveredValue255;
                                 int recoveredValue256 = (int)(recoveredValue253);
                                 int recoveredValue257 = (int)(recoveredValue254);
                                 recoveredValue5 = recoveredValue256;
                                 recoveredValue6 = recoveredValue257;
                                 continue looprecoveredValue7;
                              } else {
                                 if (recoveredValue239 >= 128) {
                                    int recoveredValue258 = recoveredValue249 + (1);
                                    arg3[recoveredValue249] = (byte)(0);
                                    int recoveredValue259 = recoveredValue237 + (1);
                                    int recoveredValue260 = recoveredValue258 + (1);
                                    byte recoveredValue261 = arg0[recoveredValue237];
                                    arg3[recoveredValue258] = recoveredValue261;
                                    int recoveredValue262 = (int)(recoveredValue259);
                                    int recoveredValue263 = (int)(recoveredValue260);
                                    recoveredValue5 = recoveredValue262;
                                    recoveredValue6 = recoveredValue263;
                                    continue looprecoveredValue7;
                                 } else {
                                    byte recoveredValue264 = arg3[recoveredValue236];
                                    int recoveredValue265 = (recoveredValue264 + 1);
                                    byte recoveredValue266 = (byte)(recoveredValue265);
                                    int recoveredValue267 = recoveredValue249 + (1);
                                    arg3[recoveredValue236] = recoveredValue266;
                                    byte recoveredValue268 = arg0[recoveredValue237];
                                    int recoveredValue269 = recoveredValue237 + (1);
                                    arg3[recoveredValue249] = recoveredValue268;
                                    int recoveredValue270 = (int)(recoveredValue269);
                                    int recoveredValue271 = (int)(recoveredValue267);
                                    recoveredValue5 = recoveredValue270;
                                    recoveredValue6 = recoveredValue271;
                                    continue looprecoveredValue7;
                                 }
                              }
                           }
                        } else {
                           if (recoveredValue237 >= recoveredValue2) {
                              if (recoveredValue237 >= recoveredValue4) {
                                 int recoveredValue279;
                                 joinrecoveredValue272: {
                           if (recoveredValue239 <= 0) {
                                    recoveredValue279 = (int)(recoveredValue238);
                                    break joinrecoveredValue272;
                                 } else {
                                    int recoveredValue274 = (recoveredValue239 - 1);
                                    int recoveredValue275 = (recoveredValue274 & 255);
                                    byte recoveredValue276 = (byte)(recoveredValue275);
                                    int recoveredValue277 = recoveredValue238 + (1);
                                    arg3[recoveredValue236] = recoveredValue276;
                                    recoveredValue279 = (int)(recoveredValue277);
                                    break joinrecoveredValue272;
                                 }
                                 }
                                 if (recoveredValue237 != recoveredValue2) {
                                    int recoveredValue280 = (int)(recoveredValue237);
                                    int recoveredValue281 = (int)(recoveredValue279);
                                    recoveredValue5 = recoveredValue280;
                                    recoveredValue6 = recoveredValue281;
                                    continue looprecoveredValue7;
                                 } else {
                                    if (recoveredValue239 <= 0) {
                                       int recoveredValue282 = recoveredValue279 + (1);
                                       arg3[recoveredValue279] = (byte)(0);
                                       int recoveredValue283 = recoveredValue237 + (1);
                                       int recoveredValue284 = recoveredValue282 + (1);
                                       byte recoveredValue285 = arg0[recoveredValue237];
                                       arg3[recoveredValue282] = recoveredValue285;
                                       int recoveredValue286 = (int)(recoveredValue283);
                                       int recoveredValue287 = (int)(recoveredValue284);
                                       recoveredValue5 = recoveredValue286;
                                       recoveredValue6 = recoveredValue287;
                                       continue looprecoveredValue7;
                                    } else {
                                       if (recoveredValue239 >= 128) {
                                          int recoveredValue288 = recoveredValue279 + (1);
                                          arg3[recoveredValue279] = (byte)(0);
                                          int recoveredValue289 = recoveredValue237 + (1);
                                          int recoveredValue290 = recoveredValue288 + (1);
                                          byte recoveredValue291 = arg0[recoveredValue237];
                                          arg3[recoveredValue288] = recoveredValue291;
                                          int recoveredValue292 = (int)(recoveredValue289);
                                          int recoveredValue293 = (int)(recoveredValue290);
                                          recoveredValue5 = recoveredValue292;
                                          recoveredValue6 = recoveredValue293;
                                          continue looprecoveredValue7;
                                       } else {
                                          byte recoveredValue294 = arg3[recoveredValue236];
                                          int recoveredValue295 = (recoveredValue294 + 1);
                                          byte recoveredValue296 = (byte)(recoveredValue295);
                                          int recoveredValue297 = recoveredValue279 + (1);
                                          arg3[recoveredValue236] = recoveredValue296;
                                          byte recoveredValue298 = arg0[recoveredValue237];
                                          int recoveredValue299 = recoveredValue237 + (1);
                                          arg3[recoveredValue279] = recoveredValue298;
                                          int recoveredValue300 = (int)(recoveredValue299);
                                          int recoveredValue301 = (int)(recoveredValue297);
                                          recoveredValue5 = recoveredValue300;
                                          recoveredValue6 = recoveredValue301;
                                          continue looprecoveredValue7;
                                       }
                                    }
                                 }
                              } else {
                                 byte recoveredValue302 = arg0[recoveredValue237];
                                 int recoveredValue303 = (recoveredValue302 & 255);
                                 int recoveredValue304 = (recoveredValue237 + 2);
                                 byte recoveredValue305 = arg0[recoveredValue304];
                                 int recoveredValue306 = (recoveredValue305 & 255);
                                 if (recoveredValue303 == recoveredValue306) {
                                    int recoveredValue314;
                                    joinrecoveredValue307: {
                              if (recoveredValue239 <= 0) {
                                       recoveredValue314 = (int)(recoveredValue238);
                                       break joinrecoveredValue307;
                                    } else {
                                       int recoveredValue309 = (recoveredValue239 - 1);
                                       int recoveredValue310 = (recoveredValue309 & 255);
                                       byte recoveredValue311 = (byte)(recoveredValue310);
                                       int recoveredValue312 = recoveredValue238 + (1);
                                       arg3[recoveredValue236] = recoveredValue311;
                                       recoveredValue314 = (int)(recoveredValue312);
                                       break joinrecoveredValue307;
                                    }
                                    }
                                    if (recoveredValue237 != recoveredValue2) {
                                       int recoveredValue315 = (int)(recoveredValue237);
                                       int recoveredValue316 = (int)(recoveredValue314);
                                       recoveredValue5 = recoveredValue315;
                                       recoveredValue6 = recoveredValue316;
                                       continue looprecoveredValue7;
                                    } else {
                                       if (recoveredValue239 <= 0) {
                                          int recoveredValue317 = recoveredValue314 + (1);
                                          arg3[recoveredValue314] = (byte)(0);
                                          int recoveredValue318 = recoveredValue237 + (1);
                                          int recoveredValue319 = recoveredValue317 + (1);
                                          byte recoveredValue320 = arg0[recoveredValue237];
                                          arg3[recoveredValue317] = recoveredValue320;
                                          int recoveredValue321 = (int)(recoveredValue318);
                                          int recoveredValue322 = (int)(recoveredValue319);
                                          recoveredValue5 = recoveredValue321;
                                          recoveredValue6 = recoveredValue322;
                                          continue looprecoveredValue7;
                                       } else {
                                          if (recoveredValue239 >= 128) {
                                             int recoveredValue323 = recoveredValue314 + (1);
                                             arg3[recoveredValue314] = (byte)(0);
                                             int recoveredValue324 = recoveredValue237 + (1);
                                             int recoveredValue325 = recoveredValue323 + (1);
                                             byte recoveredValue326 = arg0[recoveredValue237];
                                             arg3[recoveredValue323] = recoveredValue326;
                                             int recoveredValue327 = (int)(recoveredValue324);
                                             int recoveredValue328 = (int)(recoveredValue325);
                                             recoveredValue5 = recoveredValue327;
                                             recoveredValue6 = recoveredValue328;
                                             continue looprecoveredValue7;
                                          } else {
                                             byte recoveredValue329 = arg3[recoveredValue236];
                                             int recoveredValue330 = (recoveredValue329 + 1);
                                             byte recoveredValue331 = (byte)(recoveredValue330);
                                             int recoveredValue332 = recoveredValue314 + (1);
                                             arg3[recoveredValue236] = recoveredValue331;
                                             byte recoveredValue333 = arg0[recoveredValue237];
                                             int recoveredValue334 = recoveredValue237 + (1);
                                             arg3[recoveredValue314] = recoveredValue333;
                                             int recoveredValue335 = (int)(recoveredValue334);
                                             int recoveredValue336 = (int)(recoveredValue332);
                                             recoveredValue5 = recoveredValue335;
                                             recoveredValue6 = recoveredValue336;
                                             continue looprecoveredValue7;
                                          }
                                       }
                                    }
                                 } else {
                                    int recoveredValue337 = recoveredValue239 + (1);
                                    int recoveredValue338 = recoveredValue238 + (1);
                                    byte recoveredValue339 = arg0[recoveredValue237];
                                    int recoveredValue340 = recoveredValue237 + (1);
                                    arg3[recoveredValue338] = recoveredValue339;
                                    int recoveredValue341 = (int)(recoveredValue340);
                                    int recoveredValue342 = (int)(recoveredValue338);
                                    int recoveredValue343 = (int)(recoveredValue337);
                                    int recoveredValue344 = (int)(recoveredValue337);
                                    recoveredValue237 = recoveredValue341;
                                    recoveredValue238 = recoveredValue342;
                                    recoveredValue239 = recoveredValue343;
                                    recoveredValue240 = recoveredValue344;
                                    continue looprecoveredValue241;
                                 }
                              }
                           } else {
                              byte recoveredValue345 = arg0[recoveredValue237];
                              int recoveredValue346 = (recoveredValue345 & 255);
                              int recoveredValue347 = (recoveredValue237 + 1);
                              byte recoveredValue348 = arg0[recoveredValue347];
                              int recoveredValue349 = (recoveredValue348 & 255);
                              if (recoveredValue346 != recoveredValue349) {
                                 int recoveredValue350 = recoveredValue239 + (1);
                                 int recoveredValue351 = recoveredValue238 + (1);
                                 byte recoveredValue352 = arg0[recoveredValue237];
                                 int recoveredValue353 = recoveredValue237 + (1);
                                 arg3[recoveredValue351] = recoveredValue352;
                                 int recoveredValue354 = (int)(recoveredValue353);
                                 int recoveredValue355 = (int)(recoveredValue351);
                                 int recoveredValue356 = (int)(recoveredValue350);
                                 int recoveredValue357 = (int)(recoveredValue350);
                                 recoveredValue237 = recoveredValue354;
                                 recoveredValue238 = recoveredValue355;
                                 recoveredValue239 = recoveredValue356;
                                 recoveredValue240 = recoveredValue357;
                                 continue looprecoveredValue241;
                              } else {
                                 if (recoveredValue237 >= recoveredValue4) {
                                    int recoveredValue365;
                                    joinrecoveredValue358: {
                              if (recoveredValue239 <= 0) {
                                       recoveredValue365 = (int)(recoveredValue238);
                                       break joinrecoveredValue358;
                                    } else {
                                       int recoveredValue360 = (recoveredValue239 - 1);
                                       int recoveredValue361 = (recoveredValue360 & 255);
                                       byte recoveredValue362 = (byte)(recoveredValue361);
                                       int recoveredValue363 = recoveredValue238 + (1);
                                       arg3[recoveredValue236] = recoveredValue362;
                                       recoveredValue365 = (int)(recoveredValue363);
                                       break joinrecoveredValue358;
                                    }
                                    }
                                    if (recoveredValue237 != recoveredValue2) {
                                       int recoveredValue366 = (int)(recoveredValue237);
                                       int recoveredValue367 = (int)(recoveredValue365);
                                       recoveredValue5 = recoveredValue366;
                                       recoveredValue6 = recoveredValue367;
                                       continue looprecoveredValue7;
                                    } else {
                                       if (recoveredValue239 <= 0) {
                                          int recoveredValue368 = recoveredValue365 + (1);
                                          arg3[recoveredValue365] = (byte)(0);
                                          int recoveredValue369 = recoveredValue237 + (1);
                                          int recoveredValue370 = recoveredValue368 + (1);
                                          byte recoveredValue371 = arg0[recoveredValue237];
                                          arg3[recoveredValue368] = recoveredValue371;
                                          int recoveredValue372 = (int)(recoveredValue369);
                                          int recoveredValue373 = (int)(recoveredValue370);
                                          recoveredValue5 = recoveredValue372;
                                          recoveredValue6 = recoveredValue373;
                                          continue looprecoveredValue7;
                                       } else {
                                          if (recoveredValue239 >= 128) {
                                             int recoveredValue374 = recoveredValue365 + (1);
                                             arg3[recoveredValue365] = (byte)(0);
                                             int recoveredValue375 = recoveredValue237 + (1);
                                             int recoveredValue376 = recoveredValue374 + (1);
                                             byte recoveredValue377 = arg0[recoveredValue237];
                                             arg3[recoveredValue374] = recoveredValue377;
                                             int recoveredValue378 = (int)(recoveredValue375);
                                             int recoveredValue379 = (int)(recoveredValue376);
                                             recoveredValue5 = recoveredValue378;
                                             recoveredValue6 = recoveredValue379;
                                             continue looprecoveredValue7;
                                          } else {
                                             byte recoveredValue380 = arg3[recoveredValue236];
                                             int recoveredValue381 = (recoveredValue380 + 1);
                                             byte recoveredValue382 = (byte)(recoveredValue381);
                                             int recoveredValue383 = recoveredValue365 + (1);
                                             arg3[recoveredValue236] = recoveredValue382;
                                             byte recoveredValue384 = arg0[recoveredValue237];
                                             int recoveredValue385 = recoveredValue237 + (1);
                                             arg3[recoveredValue365] = recoveredValue384;
                                             int recoveredValue386 = (int)(recoveredValue385);
                                             int recoveredValue387 = (int)(recoveredValue383);
                                             recoveredValue5 = recoveredValue386;
                                             recoveredValue6 = recoveredValue387;
                                             continue looprecoveredValue7;
                                          }
                                       }
                                    }
                                 } else {
                                    byte recoveredValue388 = arg0[recoveredValue237];
                                    int recoveredValue389 = (recoveredValue388 & 255);
                                    int recoveredValue390 = (recoveredValue237 + 2);
                                    byte recoveredValue391 = arg0[recoveredValue390];
                                    int recoveredValue392 = (recoveredValue391 & 255);
                                    if (recoveredValue389 == recoveredValue392) {
                                       int recoveredValue400;
                                       joinrecoveredValue393: {
                                 if (recoveredValue239 <= 0) {
                                          recoveredValue400 = (int)(recoveredValue238);
                                          break joinrecoveredValue393;
                                       } else {
                                          int recoveredValue395 = (recoveredValue239 - 1);
                                          int recoveredValue396 = (recoveredValue395 & 255);
                                          byte recoveredValue397 = (byte)(recoveredValue396);
                                          int recoveredValue398 = recoveredValue238 + (1);
                                          arg3[recoveredValue236] = recoveredValue397;
                                          recoveredValue400 = (int)(recoveredValue398);
                                          break joinrecoveredValue393;
                                       }
                                       }
                                       if (recoveredValue237 != recoveredValue2) {
                                          int recoveredValue401 = (int)(recoveredValue237);
                                          int recoveredValue402 = (int)(recoveredValue400);
                                          recoveredValue5 = recoveredValue401;
                                          recoveredValue6 = recoveredValue402;
                                          continue looprecoveredValue7;
                                       } else {
                                          if (recoveredValue239 <= 0) {
                                             int recoveredValue403 = recoveredValue400 + (1);
                                             arg3[recoveredValue400] = (byte)(0);
                                             int recoveredValue404 = recoveredValue237 + (1);
                                             int recoveredValue405 = recoveredValue403 + (1);
                                             byte recoveredValue406 = arg0[recoveredValue237];
                                             arg3[recoveredValue403] = recoveredValue406;
                                             int recoveredValue407 = (int)(recoveredValue404);
                                             int recoveredValue408 = (int)(recoveredValue405);
                                             recoveredValue5 = recoveredValue407;
                                             recoveredValue6 = recoveredValue408;
                                             continue looprecoveredValue7;
                                          } else {
                                             if (recoveredValue239 >= 128) {
                                                int recoveredValue409 = recoveredValue400 + (1);
                                                arg3[recoveredValue400] = (byte)(0);
                                                int recoveredValue410 = recoveredValue237 + (1);
                                                int recoveredValue411 = recoveredValue409 + (1);
                                                byte recoveredValue412 = arg0[recoveredValue237];
                                                arg3[recoveredValue409] = recoveredValue412;
                                                int recoveredValue413 = (int)(recoveredValue410);
                                                int recoveredValue414 = (int)(recoveredValue411);
                                                recoveredValue5 = recoveredValue413;
                                                recoveredValue6 = recoveredValue414;
                                                continue looprecoveredValue7;
                                             } else {
                                                byte recoveredValue415 = arg3[recoveredValue236];
                                                int recoveredValue416 = (recoveredValue415 + 1);
                                                byte recoveredValue417 = (byte)(recoveredValue416);
                                                int recoveredValue418 = recoveredValue400 + (1);
                                                arg3[recoveredValue236] = recoveredValue417;
                                                byte recoveredValue419 = arg0[recoveredValue237];
                                                int recoveredValue420 = recoveredValue237 + (1);
                                                arg3[recoveredValue400] = recoveredValue419;
                                                int recoveredValue421 = (int)(recoveredValue420);
                                                int recoveredValue422 = (int)(recoveredValue418);
                                                recoveredValue5 = recoveredValue421;
                                                recoveredValue6 = recoveredValue422;
                                                continue looprecoveredValue7;
                                             }
                                          }
                                       }
                                    } else {
                                       int recoveredValue423 = recoveredValue239 + (1);
                                       int recoveredValue424 = recoveredValue238 + (1);
                                       byte recoveredValue425 = arg0[recoveredValue237];
                                       int recoveredValue426 = recoveredValue237 + (1);
                                       arg3[recoveredValue424] = recoveredValue425;
                                       int recoveredValue427 = (int)(recoveredValue426);
                                       int recoveredValue428 = (int)(recoveredValue424);
                                       int recoveredValue429 = (int)(recoveredValue423);
                                       int recoveredValue430 = (int)(recoveredValue423);
                                       recoveredValue237 = recoveredValue427;
                                       recoveredValue238 = recoveredValue428;
                                       recoveredValue239 = recoveredValue429;
                                       recoveredValue240 = recoveredValue430;
                                       continue looprecoveredValue241;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     byte recoveredValue431 = arg0[recoveredValue11];
                     int recoveredValue432 = (recoveredValue431 & 255);
                     int recoveredValue433 = (recoveredValue11 + 1);
                     byte recoveredValue434 = arg0[recoveredValue433];
                     int recoveredValue435 = (recoveredValue434 & 255);
                     if (recoveredValue432 != recoveredValue435) {
                        int recoveredValue446;
                        int recoveredValue447;
                        joinrecoveredValue436: {
                  if (recoveredValue12 <= 1) {
                           recoveredValue446 = (int)(recoveredValue11);
                  recoveredValue447 = (int)(recoveredValue6);
                           break joinrecoveredValue436;
                        } else {
                           int recoveredValue438 = recoveredValue11 + (1);
                           int recoveredValue439 = (recoveredValue12 - 1);
                           int recoveredValue440 = recoveredValue6 + (1);
                           int recoveredValue441 = -(recoveredValue439);
                           int recoveredValue442 = (recoveredValue441 & 255);
                           byte recoveredValue443 = (byte)(recoveredValue442);
                           arg3[recoveredValue6] = recoveredValue443;
                           int recoveredValue444 = recoveredValue440 + (1);
                           arg3[recoveredValue440] = recoveredValue10;
                           recoveredValue446 = (int)(recoveredValue438);
                  recoveredValue447 = (int)(recoveredValue444);
                           break joinrecoveredValue436;
                        }
                        }
                        int recoveredValue448 = 0;
                        int recoveredValue449 = recoveredValue447;
                        int recoveredValue450 = (int)(recoveredValue446);
                        int recoveredValue451 = (int)(recoveredValue447);
                        int recoveredValue452 = (int)(recoveredValue448);
                        int recoveredValue453 = (int)(recoveredValue448);
                        looprecoveredValue454: while (true) {
                           if (recoveredValue453 >= 128) {
                              int recoveredValue462;
                              joinrecoveredValue455: {
                        if (recoveredValue452 <= 0) {
                                 recoveredValue462 = (int)(recoveredValue451);
                                 break joinrecoveredValue455;
                              } else {
                                 int recoveredValue457 = (recoveredValue452 - 1);
                                 int recoveredValue458 = (recoveredValue457 & 255);
                                 byte recoveredValue459 = (byte)(recoveredValue458);
                                 int recoveredValue460 = recoveredValue451 + (1);
                                 arg3[recoveredValue449] = recoveredValue459;
                                 recoveredValue462 = (int)(recoveredValue460);
                                 break joinrecoveredValue455;
                              }
                              }
                              if (recoveredValue450 != recoveredValue2) {
                                 int recoveredValue463 = (int)(recoveredValue450);
                                 int recoveredValue464 = (int)(recoveredValue462);
                                 recoveredValue5 = recoveredValue463;
                                 recoveredValue6 = recoveredValue464;
                                 continue looprecoveredValue7;
                              } else {
                                 if (recoveredValue452 <= 0) {
                                    int recoveredValue465 = recoveredValue462 + (1);
                                    arg3[recoveredValue462] = (byte)(0);
                                    int recoveredValue466 = recoveredValue450 + (1);
                                    int recoveredValue467 = recoveredValue465 + (1);
                                    byte recoveredValue468 = arg0[recoveredValue450];
                                    arg3[recoveredValue465] = recoveredValue468;
                                    int recoveredValue469 = (int)(recoveredValue466);
                                    int recoveredValue470 = (int)(recoveredValue467);
                                    recoveredValue5 = recoveredValue469;
                                    recoveredValue6 = recoveredValue470;
                                    continue looprecoveredValue7;
                                 } else {
                                    if (recoveredValue452 >= 128) {
                                       int recoveredValue471 = recoveredValue462 + (1);
                                       arg3[recoveredValue462] = (byte)(0);
                                       int recoveredValue472 = recoveredValue450 + (1);
                                       int recoveredValue473 = recoveredValue471 + (1);
                                       byte recoveredValue474 = arg0[recoveredValue450];
                                       arg3[recoveredValue471] = recoveredValue474;
                                       int recoveredValue475 = (int)(recoveredValue472);
                                       int recoveredValue476 = (int)(recoveredValue473);
                                       recoveredValue5 = recoveredValue475;
                                       recoveredValue6 = recoveredValue476;
                                       continue looprecoveredValue7;
                                    } else {
                                       byte recoveredValue477 = arg3[recoveredValue449];
                                       int recoveredValue478 = (recoveredValue477 + 1);
                                       byte recoveredValue479 = (byte)(recoveredValue478);
                                       int recoveredValue480 = recoveredValue462 + (1);
                                       arg3[recoveredValue449] = recoveredValue479;
                                       byte recoveredValue481 = arg0[recoveredValue450];
                                       int recoveredValue482 = recoveredValue450 + (1);
                                       arg3[recoveredValue462] = recoveredValue481;
                                       int recoveredValue483 = (int)(recoveredValue482);
                                       int recoveredValue484 = (int)(recoveredValue480);
                                       recoveredValue5 = recoveredValue483;
                                       recoveredValue6 = recoveredValue484;
                                       continue looprecoveredValue7;
                                    }
                                 }
                              }
                           } else {
                              if (recoveredValue450 >= recoveredValue2) {
                                 if (recoveredValue450 >= recoveredValue4) {
                                    int recoveredValue492;
                                    joinrecoveredValue485: {
                              if (recoveredValue452 <= 0) {
                                       recoveredValue492 = (int)(recoveredValue451);
                                       break joinrecoveredValue485;
                                    } else {
                                       int recoveredValue487 = (recoveredValue452 - 1);
                                       int recoveredValue488 = (recoveredValue487 & 255);
                                       byte recoveredValue489 = (byte)(recoveredValue488);
                                       int recoveredValue490 = recoveredValue451 + (1);
                                       arg3[recoveredValue449] = recoveredValue489;
                                       recoveredValue492 = (int)(recoveredValue490);
                                       break joinrecoveredValue485;
                                    }
                                    }
                                    if (recoveredValue450 != recoveredValue2) {
                                       int recoveredValue493 = (int)(recoveredValue450);
                                       int recoveredValue494 = (int)(recoveredValue492);
                                       recoveredValue5 = recoveredValue493;
                                       recoveredValue6 = recoveredValue494;
                                       continue looprecoveredValue7;
                                    } else {
                                       if (recoveredValue452 <= 0) {
                                          int recoveredValue495 = recoveredValue492 + (1);
                                          arg3[recoveredValue492] = (byte)(0);
                                          int recoveredValue496 = recoveredValue450 + (1);
                                          int recoveredValue497 = recoveredValue495 + (1);
                                          byte recoveredValue498 = arg0[recoveredValue450];
                                          arg3[recoveredValue495] = recoveredValue498;
                                          int recoveredValue499 = (int)(recoveredValue496);
                                          int recoveredValue500 = (int)(recoveredValue497);
                                          recoveredValue5 = recoveredValue499;
                                          recoveredValue6 = recoveredValue500;
                                          continue looprecoveredValue7;
                                       } else {
                                          if (recoveredValue452 >= 128) {
                                             int recoveredValue501 = recoveredValue492 + (1);
                                             arg3[recoveredValue492] = (byte)(0);
                                             int recoveredValue502 = recoveredValue450 + (1);
                                             int recoveredValue503 = recoveredValue501 + (1);
                                             byte recoveredValue504 = arg0[recoveredValue450];
                                             arg3[recoveredValue501] = recoveredValue504;
                                             int recoveredValue505 = (int)(recoveredValue502);
                                             int recoveredValue506 = (int)(recoveredValue503);
                                             recoveredValue5 = recoveredValue505;
                                             recoveredValue6 = recoveredValue506;
                                             continue looprecoveredValue7;
                                          } else {
                                             byte recoveredValue507 = arg3[recoveredValue449];
                                             int recoveredValue508 = (recoveredValue507 + 1);
                                             byte recoveredValue509 = (byte)(recoveredValue508);
                                             int recoveredValue510 = recoveredValue492 + (1);
                                             arg3[recoveredValue449] = recoveredValue509;
                                             byte recoveredValue511 = arg0[recoveredValue450];
                                             int recoveredValue512 = recoveredValue450 + (1);
                                             arg3[recoveredValue492] = recoveredValue511;
                                             int recoveredValue513 = (int)(recoveredValue512);
                                             int recoveredValue514 = (int)(recoveredValue510);
                                             recoveredValue5 = recoveredValue513;
                                             recoveredValue6 = recoveredValue514;
                                             continue looprecoveredValue7;
                                          }
                                       }
                                    }
                                 } else {
                                    byte recoveredValue515 = arg0[recoveredValue450];
                                    int recoveredValue516 = (recoveredValue515 & 255);
                                    int recoveredValue517 = (recoveredValue450 + 2);
                                    byte recoveredValue518 = arg0[recoveredValue517];
                                    int recoveredValue519 = (recoveredValue518 & 255);
                                    if (recoveredValue516 == recoveredValue519) {
                                       int recoveredValue527;
                                       joinrecoveredValue520: {
                                 if (recoveredValue452 <= 0) {
                                          recoveredValue527 = (int)(recoveredValue451);
                                          break joinrecoveredValue520;
                                       } else {
                                          int recoveredValue522 = (recoveredValue452 - 1);
                                          int recoveredValue523 = (recoveredValue522 & 255);
                                          byte recoveredValue524 = (byte)(recoveredValue523);
                                          int recoveredValue525 = recoveredValue451 + (1);
                                          arg3[recoveredValue449] = recoveredValue524;
                                          recoveredValue527 = (int)(recoveredValue525);
                                          break joinrecoveredValue520;
                                       }
                                       }
                                       if (recoveredValue450 != recoveredValue2) {
                                          int recoveredValue528 = (int)(recoveredValue450);
                                          int recoveredValue529 = (int)(recoveredValue527);
                                          recoveredValue5 = recoveredValue528;
                                          recoveredValue6 = recoveredValue529;
                                          continue looprecoveredValue7;
                                       } else {
                                          if (recoveredValue452 <= 0) {
                                             int recoveredValue530 = recoveredValue527 + (1);
                                             arg3[recoveredValue527] = (byte)(0);
                                             int recoveredValue531 = recoveredValue450 + (1);
                                             int recoveredValue532 = recoveredValue530 + (1);
                                             byte recoveredValue533 = arg0[recoveredValue450];
                                             arg3[recoveredValue530] = recoveredValue533;
                                             int recoveredValue534 = (int)(recoveredValue531);
                                             int recoveredValue535 = (int)(recoveredValue532);
                                             recoveredValue5 = recoveredValue534;
                                             recoveredValue6 = recoveredValue535;
                                             continue looprecoveredValue7;
                                          } else {
                                             if (recoveredValue452 >= 128) {
                                                int recoveredValue536 = recoveredValue527 + (1);
                                                arg3[recoveredValue527] = (byte)(0);
                                                int recoveredValue537 = recoveredValue450 + (1);
                                                int recoveredValue538 = recoveredValue536 + (1);
                                                byte recoveredValue539 = arg0[recoveredValue450];
                                                arg3[recoveredValue536] = recoveredValue539;
                                                int recoveredValue540 = (int)(recoveredValue537);
                                                int recoveredValue541 = (int)(recoveredValue538);
                                                recoveredValue5 = recoveredValue540;
                                                recoveredValue6 = recoveredValue541;
                                                continue looprecoveredValue7;
                                             } else {
                                                byte recoveredValue542 = arg3[recoveredValue449];
                                                int recoveredValue543 = (recoveredValue542 + 1);
                                                byte recoveredValue544 = (byte)(recoveredValue543);
                                                int recoveredValue545 = recoveredValue527 + (1);
                                                arg3[recoveredValue449] = recoveredValue544;
                                                byte recoveredValue546 = arg0[recoveredValue450];
                                                int recoveredValue547 = recoveredValue450 + (1);
                                                arg3[recoveredValue527] = recoveredValue546;
                                                int recoveredValue548 = (int)(recoveredValue547);
                                                int recoveredValue549 = (int)(recoveredValue545);
                                                recoveredValue5 = recoveredValue548;
                                                recoveredValue6 = recoveredValue549;
                                                continue looprecoveredValue7;
                                             }
                                          }
                                       }
                                    } else {
                                       int recoveredValue550 = recoveredValue452 + (1);
                                       int recoveredValue551 = recoveredValue451 + (1);
                                       byte recoveredValue552 = arg0[recoveredValue450];
                                       int recoveredValue553 = recoveredValue450 + (1);
                                       arg3[recoveredValue551] = recoveredValue552;
                                       int recoveredValue554 = (int)(recoveredValue553);
                                       int recoveredValue555 = (int)(recoveredValue551);
                                       int recoveredValue556 = (int)(recoveredValue550);
                                       int recoveredValue557 = (int)(recoveredValue550);
                                       recoveredValue450 = recoveredValue554;
                                       recoveredValue451 = recoveredValue555;
                                       recoveredValue452 = recoveredValue556;
                                       recoveredValue453 = recoveredValue557;
                                       continue looprecoveredValue454;
                                    }
                                 }
                              } else {
                                 byte recoveredValue558 = arg0[recoveredValue450];
                                 int recoveredValue559 = (recoveredValue558 & 255);
                                 int recoveredValue560 = (recoveredValue450 + 1);
                                 byte recoveredValue561 = arg0[recoveredValue560];
                                 int recoveredValue562 = (recoveredValue561 & 255);
                                 if (recoveredValue559 != recoveredValue562) {
                                    int recoveredValue563 = recoveredValue452 + (1);
                                    int recoveredValue564 = recoveredValue451 + (1);
                                    byte recoveredValue565 = arg0[recoveredValue450];
                                    int recoveredValue566 = recoveredValue450 + (1);
                                    arg3[recoveredValue564] = recoveredValue565;
                                    int recoveredValue567 = (int)(recoveredValue566);
                                    int recoveredValue568 = (int)(recoveredValue564);
                                    int recoveredValue569 = (int)(recoveredValue563);
                                    int recoveredValue570 = (int)(recoveredValue563);
                                    recoveredValue450 = recoveredValue567;
                                    recoveredValue451 = recoveredValue568;
                                    recoveredValue452 = recoveredValue569;
                                    recoveredValue453 = recoveredValue570;
                                    continue looprecoveredValue454;
                                 } else {
                                    if (recoveredValue450 >= recoveredValue4) {
                                       int recoveredValue578;
                                       joinrecoveredValue571: {
                                 if (recoveredValue452 <= 0) {
                                          recoveredValue578 = (int)(recoveredValue451);
                                          break joinrecoveredValue571;
                                       } else {
                                          int recoveredValue573 = (recoveredValue452 - 1);
                                          int recoveredValue574 = (recoveredValue573 & 255);
                                          byte recoveredValue575 = (byte)(recoveredValue574);
                                          int recoveredValue576 = recoveredValue451 + (1);
                                          arg3[recoveredValue449] = recoveredValue575;
                                          recoveredValue578 = (int)(recoveredValue576);
                                          break joinrecoveredValue571;
                                       }
                                       }
                                       if (recoveredValue450 != recoveredValue2) {
                                          int recoveredValue579 = (int)(recoveredValue450);
                                          int recoveredValue580 = (int)(recoveredValue578);
                                          recoveredValue5 = recoveredValue579;
                                          recoveredValue6 = recoveredValue580;
                                          continue looprecoveredValue7;
                                       } else {
                                          if (recoveredValue452 <= 0) {
                                             int recoveredValue581 = recoveredValue578 + (1);
                                             arg3[recoveredValue578] = (byte)(0);
                                             int recoveredValue582 = recoveredValue450 + (1);
                                             int recoveredValue583 = recoveredValue581 + (1);
                                             byte recoveredValue584 = arg0[recoveredValue450];
                                             arg3[recoveredValue581] = recoveredValue584;
                                             int recoveredValue585 = (int)(recoveredValue582);
                                             int recoveredValue586 = (int)(recoveredValue583);
                                             recoveredValue5 = recoveredValue585;
                                             recoveredValue6 = recoveredValue586;
                                             continue looprecoveredValue7;
                                          } else {
                                             if (recoveredValue452 >= 128) {
                                                int recoveredValue587 = recoveredValue578 + (1);
                                                arg3[recoveredValue578] = (byte)(0);
                                                int recoveredValue588 = recoveredValue450 + (1);
                                                int recoveredValue589 = recoveredValue587 + (1);
                                                byte recoveredValue590 = arg0[recoveredValue450];
                                                arg3[recoveredValue587] = recoveredValue590;
                                                int recoveredValue591 = (int)(recoveredValue588);
                                                int recoveredValue592 = (int)(recoveredValue589);
                                                recoveredValue5 = recoveredValue591;
                                                recoveredValue6 = recoveredValue592;
                                                continue looprecoveredValue7;
                                             } else {
                                                byte recoveredValue593 = arg3[recoveredValue449];
                                                int recoveredValue594 = (recoveredValue593 + 1);
                                                byte recoveredValue595 = (byte)(recoveredValue594);
                                                int recoveredValue596 = recoveredValue578 + (1);
                                                arg3[recoveredValue449] = recoveredValue595;
                                                byte recoveredValue597 = arg0[recoveredValue450];
                                                int recoveredValue598 = recoveredValue450 + (1);
                                                arg3[recoveredValue578] = recoveredValue597;
                                                int recoveredValue599 = (int)(recoveredValue598);
                                                int recoveredValue600 = (int)(recoveredValue596);
                                                recoveredValue5 = recoveredValue599;
                                                recoveredValue6 = recoveredValue600;
                                                continue looprecoveredValue7;
                                             }
                                          }
                                       }
                                    } else {
                                       byte recoveredValue601 = arg0[recoveredValue450];
                                       int recoveredValue602 = (recoveredValue601 & 255);
                                       int recoveredValue603 = (recoveredValue450 + 2);
                                       byte recoveredValue604 = arg0[recoveredValue603];
                                       int recoveredValue605 = (recoveredValue604 & 255);
                                       if (recoveredValue602 == recoveredValue605) {
                                          int recoveredValue613;
                                          joinrecoveredValue606: {
                                    if (recoveredValue452 <= 0) {
                                             recoveredValue613 = (int)(recoveredValue451);
                                             break joinrecoveredValue606;
                                          } else {
                                             int recoveredValue608 = (recoveredValue452 - 1);
                                             int recoveredValue609 = (recoveredValue608 & 255);
                                             byte recoveredValue610 = (byte)(recoveredValue609);
                                             int recoveredValue611 = recoveredValue451 + (1);
                                             arg3[recoveredValue449] = recoveredValue610;
                                             recoveredValue613 = (int)(recoveredValue611);
                                             break joinrecoveredValue606;
                                          }
                                          }
                                          if (recoveredValue450 != recoveredValue2) {
                                             int recoveredValue614 = (int)(recoveredValue450);
                                             int recoveredValue615 = (int)(recoveredValue613);
                                             recoveredValue5 = recoveredValue614;
                                             recoveredValue6 = recoveredValue615;
                                             continue looprecoveredValue7;
                                          } else {
                                             if (recoveredValue452 <= 0) {
                                                int recoveredValue616 = recoveredValue613 + (1);
                                                arg3[recoveredValue613] = (byte)(0);
                                                int recoveredValue617 = recoveredValue450 + (1);
                                                int recoveredValue618 = recoveredValue616 + (1);
                                                byte recoveredValue619 = arg0[recoveredValue450];
                                                arg3[recoveredValue616] = recoveredValue619;
                                                int recoveredValue620 = (int)(recoveredValue617);
                                                int recoveredValue621 = (int)(recoveredValue618);
                                                recoveredValue5 = recoveredValue620;
                                                recoveredValue6 = recoveredValue621;
                                                continue looprecoveredValue7;
                                             } else {
                                                if (recoveredValue452 >= 128) {
                                                   int recoveredValue622 = recoveredValue613 + (1);
                                                   arg3[recoveredValue613] = (byte)(0);
                                                   int recoveredValue623 = recoveredValue450 + (1);
                                                   int recoveredValue624 = recoveredValue622 + (1);
                                                   byte recoveredValue625 = arg0[recoveredValue450];
                                                   arg3[recoveredValue622] = recoveredValue625;
                                                   int recoveredValue626 = (int)(recoveredValue623);
                                                   int recoveredValue627 = (int)(recoveredValue624);
                                                   recoveredValue5 = recoveredValue626;
                                                   recoveredValue6 = recoveredValue627;
                                                   continue looprecoveredValue7;
                                                } else {
                                                   byte recoveredValue628 = arg3[recoveredValue449];
                                                   int recoveredValue629 = (recoveredValue628 + 1);
                                                   byte recoveredValue630 = (byte)(recoveredValue629);
                                                   int recoveredValue631 = recoveredValue613 + (1);
                                                   arg3[recoveredValue449] = recoveredValue630;
                                                   byte recoveredValue632 = arg0[recoveredValue450];
                                                   int recoveredValue633 = recoveredValue450 + (1);
                                                   arg3[recoveredValue613] = recoveredValue632;
                                                   int recoveredValue634 = (int)(recoveredValue633);
                                                   int recoveredValue635 = (int)(recoveredValue631);
                                                   recoveredValue5 = recoveredValue634;
                                                   recoveredValue6 = recoveredValue635;
                                                   continue looprecoveredValue7;
                                                }
                                             }
                                          }
                                       } else {
                                          int recoveredValue636 = recoveredValue452 + (1);
                                          int recoveredValue637 = recoveredValue451 + (1);
                                          byte recoveredValue638 = arg0[recoveredValue450];
                                          int recoveredValue639 = recoveredValue450 + (1);
                                          arg3[recoveredValue637] = recoveredValue638;
                                          int recoveredValue640 = (int)(recoveredValue639);
                                          int recoveredValue641 = (int)(recoveredValue637);
                                          int recoveredValue642 = (int)(recoveredValue636);
                                          int recoveredValue643 = (int)(recoveredValue636);
                                          recoveredValue450 = recoveredValue640;
                                          recoveredValue451 = recoveredValue641;
                                          recoveredValue452 = recoveredValue642;
                                          recoveredValue453 = recoveredValue643;
                                          continue looprecoveredValue454;
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue644 = recoveredValue11 + (1);
                        int recoveredValue645 = recoveredValue12 + (1);
                        int recoveredValue646 = (int)(recoveredValue644);
                        int recoveredValue647 = (int)(recoveredValue645);
                        int recoveredValue648 = (int)(recoveredValue645);
                        recoveredValue11 = recoveredValue646;
                        recoveredValue12 = recoveredValue647;
                        recoveredValue13 = recoveredValue648;
                        continue looprecoveredValue14;
                     }
                  }
               }
            }
         }
      }
   }
}
