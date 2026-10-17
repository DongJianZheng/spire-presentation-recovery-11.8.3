package com.spire.presentation.packages;

@sprtea
public class spruwo extends sprxpo {
   private int spr_u203C_;
   private int[][] spr_u2031_;

   @Override
   public void spr_u2326__u251B_(int arg0, byte[] arg1, int arg2) {
      int[][] recoveredValue0 = ((com.spire.presentation.packages.spruwo)(this)).spr_u2031_;
      int[] recoveredValue1 = recoveredValue0[0];
      int[] recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 1;
      int recoveredValue4 = 0;
      int recoveredValue5 = recoveredValue2.length;
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = (int)(recoveredValue3);
      int recoveredValue8 = (int)(recoveredValue4);
      int recoveredValue9 = (int)(recoveredValue4);
      looprecoveredValue10: while (true) {
         if (recoveredValue9 >= recoveredValue6) {
            int recoveredValue11 = 1;
            int[][] recoveredValue12 = ((com.spire.presentation.packages.spruwo)(this)).spr_u2031_;
            int recoveredValue13 = recoveredValue12.length;
            int recoveredValue14 = recoveredValue13;
            int recoveredValue15 = (int)(arg2);
            int[] recoveredValue16 = (int[])(recoveredValue2);
            int recoveredValue17 = (int)(recoveredValue11);
            int recoveredValue18 = (int)(recoveredValue6);
            int recoveredValue19 = (int)(recoveredValue11);
            looprecoveredValue20: while (true) {
               if (recoveredValue19 >= recoveredValue14) {
                  return;
               } else {
                  int recoveredValue21 = ((com.spire.presentation.packages.sprxpo)(this)).spr_u2026_;
                  int recoveredValue22 = (recoveredValue21 + recoveredValue17);
                  int recoveredValue23 = ((com.spire.presentation.packages.sprxpo)(this)).spr_u201C_;
                  if (!(recoveredValue22 < recoveredValue23)) {
                     return;
                  }
                  int recoveredValue24 = ((com.spire.presentation.packages.sprxpo)(this)).spr_u2031_;
                  int recoveredValue25 = (recoveredValue15 + recoveredValue24);
                  int recoveredValue26 = recoveredValue25;
                  int[][] recoveredValue27 = ((com.spire.presentation.packages.spruwo)(this)).spr_u2031_;
                  int[] recoveredValue28 = recoveredValue27[recoveredValue17];
                  int[] recoveredValue29 = recoveredValue28;
                  int recoveredValue30 = 0;
                  int recoveredValue31 = recoveredValue29.length;
                  int recoveredValue32 = recoveredValue31;
                  int recoveredValue33 = (recoveredValue31 >> 1);
                  int recoveredValue34 = -(recoveredValue33);
                  int recoveredValue35 = recoveredValue34;
                  int recoveredValue36 = (int)(recoveredValue30);
                  int recoveredValue37 = (int)(recoveredValue35);
                  int recoveredValue38 = (int)(recoveredValue30);
                  looprecoveredValue39: while (true) {
                     if (recoveredValue38 >= recoveredValue32) {
                        int recoveredValue40 = recoveredValue17 + (1);
                        int recoveredValue41 = (int)(recoveredValue26);
                        int[] recoveredValue42 = (int[])(recoveredValue29);
                        int recoveredValue43 = (int)(recoveredValue40);
                        int recoveredValue44 = (int)(recoveredValue36);
                        int recoveredValue45 = (int)(recoveredValue40);
                        recoveredValue15 = recoveredValue41;
                        recoveredValue16 = recoveredValue42;
                        recoveredValue17 = recoveredValue43;
                        recoveredValue18 = recoveredValue44;
                        recoveredValue19 = recoveredValue45;
                        continue looprecoveredValue20;
                     } else {
                        int recoveredValue46 = ((com.spire.presentation.packages.sprxpo)(this)).spr_u2018_;
                        int recoveredValue47 = (recoveredValue46 + recoveredValue37);
                        int recoveredValue48 = ((com.spire.presentation.packages.sprxpo)(this)).spr_u201D_;
                        if (recoveredValue47 < recoveredValue48) {
                           int recoveredValue49 = ((com.spire.presentation.packages.sprxpo)(this)).spr_u2018_;
                           int recoveredValue50 = (recoveredValue49 + recoveredValue37);
                           if (recoveredValue50 >= 0) {
                              int recoveredValue51 = (recoveredValue26 + recoveredValue37);
                              byte recoveredValue52 = arg1[recoveredValue51];
                              int recoveredValue53 = (recoveredValue52 & 255);
                              int recoveredValue54 = recoveredValue29[recoveredValue36];
                              int recoveredValue55 = (arg0 * recoveredValue54);
                              int recoveredValue56 = ((com.spire.presentation.packages.spruwo)(this)).spr_u203C_;
                              int recoveredValue57 = (recoveredValue55 / recoveredValue56);
                              int recoveredValue58 = (recoveredValue53 + recoveredValue57);
                              int recoveredValue59 = recoveredValue58;
                              if (recoveredValue58 >= 0) {
                                 if (recoveredValue59 <= 255) {
                                    int recoveredValue60 = recoveredValue59;
                                    int recoveredValue61 = (recoveredValue26 + recoveredValue37);
                                    byte recoveredValue62 = (byte)(recoveredValue60);
                                    arg1[recoveredValue61] = recoveredValue62;
                                    int recoveredValue63 = recoveredValue37 + (1);
                                    int recoveredValue64 = recoveredValue36 + (1);
                                    int recoveredValue65 = (int)(recoveredValue64);
                                    int recoveredValue66 = (int)(recoveredValue63);
                                    int recoveredValue67 = (int)(recoveredValue64);
                                    recoveredValue36 = recoveredValue65;
                                    recoveredValue37 = recoveredValue66;
                                    recoveredValue38 = recoveredValue67;
                                    continue looprecoveredValue39;
                                 } else {
                                    int recoveredValue68 = 255;
                                    int recoveredValue69 = (recoveredValue26 + recoveredValue37);
                                    byte recoveredValue70 = (byte)(recoveredValue68);
                                    arg1[recoveredValue69] = recoveredValue70;
                                    int recoveredValue71 = recoveredValue37 + (1);
                                    int recoveredValue72 = recoveredValue36 + (1);
                                    int recoveredValue73 = (int)(recoveredValue72);
                                    int recoveredValue74 = (int)(recoveredValue71);
                                    int recoveredValue75 = (int)(recoveredValue72);
                                    recoveredValue36 = recoveredValue73;
                                    recoveredValue37 = recoveredValue74;
                                    recoveredValue38 = recoveredValue75;
                                    continue looprecoveredValue39;
                                 }
                              } else {
                                 int recoveredValue76 = 0;
                                 int recoveredValue77 = (recoveredValue26 + recoveredValue37);
                                 byte recoveredValue78 = (byte)(recoveredValue76);
                                 arg1[recoveredValue77] = recoveredValue78;
                                 int recoveredValue79 = recoveredValue37 + (1);
                                 int recoveredValue80 = recoveredValue36 + (1);
                                 int recoveredValue81 = (int)(recoveredValue80);
                                 int recoveredValue82 = (int)(recoveredValue79);
                                 int recoveredValue83 = (int)(recoveredValue80);
                                 recoveredValue36 = recoveredValue81;
                                 recoveredValue37 = recoveredValue82;
                                 recoveredValue38 = recoveredValue83;
                                 continue looprecoveredValue39;
                              }
                           } else {
                              int recoveredValue84 = recoveredValue37 + (1);
                              int recoveredValue85 = recoveredValue36 + (1);
                              int recoveredValue86 = (int)(recoveredValue85);
                              int recoveredValue87 = (int)(recoveredValue84);
                              int recoveredValue88 = (int)(recoveredValue85);
                              recoveredValue36 = recoveredValue86;
                              recoveredValue37 = recoveredValue87;
                              recoveredValue38 = recoveredValue88;
                              continue looprecoveredValue39;
                           }
                        } else {
                           int recoveredValue89 = recoveredValue17 + (1);
                           int recoveredValue90 = (int)(recoveredValue26);
                           int[] recoveredValue91 = (int[])(recoveredValue29);
                           int recoveredValue92 = (int)(recoveredValue89);
                           int recoveredValue93 = (int)(recoveredValue36);
                           int recoveredValue94 = (int)(recoveredValue89);
                           recoveredValue15 = recoveredValue90;
                           recoveredValue16 = recoveredValue91;
                           recoveredValue17 = recoveredValue92;
                           recoveredValue18 = recoveredValue93;
                           recoveredValue19 = recoveredValue94;
                           continue looprecoveredValue20;
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue95 = ((com.spire.presentation.packages.sprxpo)(this)).spr_u2018_;
            int recoveredValue96 = (recoveredValue95 + recoveredValue7);
            int recoveredValue97 = ((com.spire.presentation.packages.sprxpo)(this)).spr_u201D_;
            if (recoveredValue96 < recoveredValue97) {
               int recoveredValue98 = (arg2 + recoveredValue7);
               byte recoveredValue99 = arg1[recoveredValue98];
               int recoveredValue100 = (recoveredValue99 & 255);
               int recoveredValue101 = recoveredValue2[recoveredValue8];
               int recoveredValue102 = (arg0 * recoveredValue101);
               int recoveredValue103 = ((com.spire.presentation.packages.spruwo)(this)).spr_u203C_;
               int recoveredValue104 = (recoveredValue102 / recoveredValue103);
               int recoveredValue105 = (recoveredValue100 + recoveredValue104);
               int recoveredValue106 = recoveredValue105;
               if (recoveredValue105 >= 0) {
                  if (recoveredValue106 <= 255) {
                     int recoveredValue107 = recoveredValue106;
                     int recoveredValue108 = (arg2 + recoveredValue7);
                     byte recoveredValue109 = (byte)(recoveredValue107);
                     int recoveredValue110 = recoveredValue7 + (1);
                     arg1[recoveredValue108] = recoveredValue109;
                     int recoveredValue111 = recoveredValue8 + (1);
                     int recoveredValue112 = (int)(recoveredValue110);
                     int recoveredValue113 = (int)(recoveredValue111);
                     int recoveredValue114 = (int)(recoveredValue111);
                     recoveredValue7 = recoveredValue112;
                     recoveredValue8 = recoveredValue113;
                     recoveredValue9 = recoveredValue114;
                     continue looprecoveredValue10;
                  } else {
                     int recoveredValue115 = 255;
                     int recoveredValue116 = (arg2 + recoveredValue7);
                     byte recoveredValue117 = (byte)(recoveredValue115);
                     int recoveredValue118 = recoveredValue7 + (1);
                     arg1[recoveredValue116] = recoveredValue117;
                     int recoveredValue119 = recoveredValue8 + (1);
                     int recoveredValue120 = (int)(recoveredValue118);
                     int recoveredValue121 = (int)(recoveredValue119);
                     int recoveredValue122 = (int)(recoveredValue119);
                     recoveredValue7 = recoveredValue120;
                     recoveredValue8 = recoveredValue121;
                     recoveredValue9 = recoveredValue122;
                     continue looprecoveredValue10;
                  }
               } else {
                  int recoveredValue123 = 0;
                  int recoveredValue124 = (arg2 + recoveredValue7);
                  byte recoveredValue125 = (byte)(recoveredValue123);
                  int recoveredValue126 = recoveredValue7 + (1);
                  arg1[recoveredValue124] = recoveredValue125;
                  int recoveredValue127 = recoveredValue8 + (1);
                  int recoveredValue128 = (int)(recoveredValue126);
                  int recoveredValue129 = (int)(recoveredValue127);
                  int recoveredValue130 = (int)(recoveredValue127);
                  recoveredValue7 = recoveredValue128;
                  recoveredValue8 = recoveredValue129;
                  recoveredValue9 = recoveredValue130;
                  continue looprecoveredValue10;
               }
            } else {
               int recoveredValue131 = 1;
               int[][] recoveredValue132 = ((com.spire.presentation.packages.spruwo)(this)).spr_u2031_;
               int recoveredValue133 = recoveredValue132.length;
               int recoveredValue134 = recoveredValue133;
               int recoveredValue135 = (int)(arg2);
               int[] recoveredValue136 = (int[])(recoveredValue2);
               int recoveredValue137 = (int)(recoveredValue131);
               int recoveredValue138 = (int)(recoveredValue6);
               int recoveredValue139 = (int)(recoveredValue131);
               looprecoveredValue140: while (true) {
                  if (recoveredValue139 >= recoveredValue134) {
                     return;
                  } else {
                     int recoveredValue141 = ((com.spire.presentation.packages.sprxpo)(this)).spr_u2026_;
                     int recoveredValue142 = (recoveredValue141 + recoveredValue137);
                     int recoveredValue143 = ((com.spire.presentation.packages.sprxpo)(this)).spr_u201C_;
                     if (!(recoveredValue142 < recoveredValue143)) {
                        return;
                     }
                     int recoveredValue144 = ((com.spire.presentation.packages.sprxpo)(this)).spr_u2031_;
                     int recoveredValue145 = (recoveredValue135 + recoveredValue144);
                     int recoveredValue146 = recoveredValue145;
                     int[][] recoveredValue147 = ((com.spire.presentation.packages.spruwo)(this)).spr_u2031_;
                     int[] recoveredValue148 = recoveredValue147[recoveredValue137];
                     int[] recoveredValue149 = recoveredValue148;
                     int recoveredValue150 = 0;
                     int recoveredValue151 = recoveredValue149.length;
                     int recoveredValue152 = recoveredValue151;
                     int recoveredValue153 = (recoveredValue151 >> 1);
                     int recoveredValue154 = -(recoveredValue153);
                     int recoveredValue155 = recoveredValue154;
                     int recoveredValue156 = (int)(recoveredValue150);
                     int recoveredValue157 = (int)(recoveredValue155);
                     int recoveredValue158 = (int)(recoveredValue150);
                     looprecoveredValue159: while (true) {
                        if (recoveredValue158 >= recoveredValue152) {
                           int recoveredValue160 = recoveredValue137 + (1);
                           int recoveredValue161 = (int)(recoveredValue146);
                           int[] recoveredValue162 = (int[])(recoveredValue149);
                           int recoveredValue163 = (int)(recoveredValue160);
                           int recoveredValue164 = (int)(recoveredValue156);
                           int recoveredValue165 = (int)(recoveredValue160);
                           recoveredValue135 = recoveredValue161;
                           recoveredValue136 = recoveredValue162;
                           recoveredValue137 = recoveredValue163;
                           recoveredValue138 = recoveredValue164;
                           recoveredValue139 = recoveredValue165;
                           continue looprecoveredValue140;
                        } else {
                           int recoveredValue166 = ((com.spire.presentation.packages.sprxpo)(this)).spr_u2018_;
                           int recoveredValue167 = (recoveredValue166 + recoveredValue157);
                           int recoveredValue168 = ((com.spire.presentation.packages.sprxpo)(this)).spr_u201D_;
                           if (recoveredValue167 < recoveredValue168) {
                              int recoveredValue169 = ((com.spire.presentation.packages.sprxpo)(this)).spr_u2018_;
                              int recoveredValue170 = (recoveredValue169 + recoveredValue157);
                              if (recoveredValue170 >= 0) {
                                 int recoveredValue171 = (recoveredValue146 + recoveredValue157);
                                 byte recoveredValue172 = arg1[recoveredValue171];
                                 int recoveredValue173 = (recoveredValue172 & 255);
                                 int recoveredValue174 = recoveredValue149[recoveredValue156];
                                 int recoveredValue175 = (arg0 * recoveredValue174);
                                 int recoveredValue176 = ((com.spire.presentation.packages.spruwo)(this)).spr_u203C_;
                                 int recoveredValue177 = (recoveredValue175 / recoveredValue176);
                                 int recoveredValue178 = (recoveredValue173 + recoveredValue177);
                                 int recoveredValue179 = recoveredValue178;
                                 if (recoveredValue178 >= 0) {
                                    if (recoveredValue179 <= 255) {
                                       int recoveredValue180 = recoveredValue179;
                                       int recoveredValue181 = (recoveredValue146 + recoveredValue157);
                                       byte recoveredValue182 = (byte)(recoveredValue180);
                                       arg1[recoveredValue181] = recoveredValue182;
                                       int recoveredValue183 = recoveredValue157 + (1);
                                       int recoveredValue184 = recoveredValue156 + (1);
                                       int recoveredValue185 = (int)(recoveredValue184);
                                       int recoveredValue186 = (int)(recoveredValue183);
                                       int recoveredValue187 = (int)(recoveredValue184);
                                       recoveredValue156 = recoveredValue185;
                                       recoveredValue157 = recoveredValue186;
                                       recoveredValue158 = recoveredValue187;
                                       continue looprecoveredValue159;
                                    } else {
                                       int recoveredValue188 = 255;
                                       int recoveredValue189 = (recoveredValue146 + recoveredValue157);
                                       byte recoveredValue190 = (byte)(recoveredValue188);
                                       arg1[recoveredValue189] = recoveredValue190;
                                       int recoveredValue191 = recoveredValue157 + (1);
                                       int recoveredValue192 = recoveredValue156 + (1);
                                       int recoveredValue193 = (int)(recoveredValue192);
                                       int recoveredValue194 = (int)(recoveredValue191);
                                       int recoveredValue195 = (int)(recoveredValue192);
                                       recoveredValue156 = recoveredValue193;
                                       recoveredValue157 = recoveredValue194;
                                       recoveredValue158 = recoveredValue195;
                                       continue looprecoveredValue159;
                                    }
                                 } else {
                                    int recoveredValue196 = 0;
                                    int recoveredValue197 = (recoveredValue146 + recoveredValue157);
                                    byte recoveredValue198 = (byte)(recoveredValue196);
                                    arg1[recoveredValue197] = recoveredValue198;
                                    int recoveredValue199 = recoveredValue157 + (1);
                                    int recoveredValue200 = recoveredValue156 + (1);
                                    int recoveredValue201 = (int)(recoveredValue200);
                                    int recoveredValue202 = (int)(recoveredValue199);
                                    int recoveredValue203 = (int)(recoveredValue200);
                                    recoveredValue156 = recoveredValue201;
                                    recoveredValue157 = recoveredValue202;
                                    recoveredValue158 = recoveredValue203;
                                    continue looprecoveredValue159;
                                 }
                              } else {
                                 int recoveredValue204 = recoveredValue157 + (1);
                                 int recoveredValue205 = recoveredValue156 + (1);
                                 int recoveredValue206 = (int)(recoveredValue205);
                                 int recoveredValue207 = (int)(recoveredValue204);
                                 int recoveredValue208 = (int)(recoveredValue205);
                                 recoveredValue156 = recoveredValue206;
                                 recoveredValue157 = recoveredValue207;
                                 recoveredValue158 = recoveredValue208;
                                 continue looprecoveredValue159;
                              }
                           } else {
                              int recoveredValue209 = recoveredValue137 + (1);
                              int recoveredValue210 = (int)(recoveredValue146);
                              int[] recoveredValue211 = (int[])(recoveredValue149);
                              int recoveredValue212 = (int)(recoveredValue209);
                              int recoveredValue213 = (int)(recoveredValue156);
                              int recoveredValue214 = (int)(recoveredValue209);
                              recoveredValue135 = recoveredValue210;
                              recoveredValue136 = recoveredValue211;
                              recoveredValue137 = recoveredValue212;
                              recoveredValue138 = recoveredValue213;
                              recoveredValue139 = recoveredValue214;
                              continue looprecoveredValue140;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public spruwo(int[][] aint) {
      this.spr_u2031_ = aint;
      this.spr_u2328__u251B_/* $VF was: spr⌨┛ */();
   }

   private void spr_u2328__u251B_() {
      ((com.spire.presentation.packages.spruwo)(this)).spr_u203C_ = 0;
      int recoveredValue0 = 0;
      int[][] recoveredValue1 = ((com.spire.presentation.packages.spruwo)(this)).spr_u2031_;
      int recoveredValue2 = recoveredValue1.length;
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(recoveredValue0);
      int recoveredValue5 = (int)(recoveredValue0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= recoveredValue3) {
            return;
         } else {
            int[][] recoveredValue7 = ((com.spire.presentation.packages.spruwo)(this)).spr_u2031_;
            int[] recoveredValue8 = recoveredValue7[recoveredValue4];
            int[] recoveredValue9 = recoveredValue8;
            int recoveredValue10 = 0;
            int recoveredValue11 = recoveredValue9.length;
            int recoveredValue12 = recoveredValue11;
            int recoveredValue13 = (int)(recoveredValue10);
            int recoveredValue14 = (int)(recoveredValue10);
            looprecoveredValue15: while (true) {
               if (recoveredValue14 >= recoveredValue12) {
                  int recoveredValue16 = recoveredValue4 + (1);
                  int recoveredValue17 = (int)(recoveredValue16);
                  int recoveredValue18 = (int)(recoveredValue16);
                  recoveredValue4 = recoveredValue17;
                  recoveredValue5 = recoveredValue18;
                  continue looprecoveredValue6;
               } else {
                  int recoveredValue19 = ((com.spire.presentation.packages.spruwo)(this)).spr_u203C_;
                  int recoveredValue20 = recoveredValue13 + (1);
                  int recoveredValue21 = recoveredValue9[recoveredValue13];
                  int recoveredValue22 = (recoveredValue19 + recoveredValue21);
                  ((com.spire.presentation.packages.spruwo)(this)).spr_u203C_ = recoveredValue22;
                  int recoveredValue23 = (int)(recoveredValue20);
                  int recoveredValue24 = (int)(recoveredValue20);
                  recoveredValue13 = recoveredValue23;
                  recoveredValue14 = recoveredValue24;
                  continue looprecoveredValue15;
               }
            }
         }
      }
   }
}
