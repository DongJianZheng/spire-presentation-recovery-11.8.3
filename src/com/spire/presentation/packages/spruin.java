package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class spruin {
   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (3 ^ 5) << 4 ^ 5;
      int l1 = (3 ^ 5) << 4 ^ 4 << 1;
      int i2 = 3 << 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   @sprtea
   public static com.spire.presentation.packages.sprpon[][] spr_u2535__u2506_(com.spire.presentation.packages.sprrhn arg0, java.lang.String[] arg1, boolean arg2) {
      int recoveredValue0 = arg1.length;
      com.spire.presentation.packages.sprpon[][] recoveredValue1 = new com.spire.presentation.packages.sprpon[recoveredValue0][];
      com.spire.presentation.packages.sprpon[][] recoveredValue2 = recoveredValue1;
      int[] recoveredValue3 = ((com.spire.presentation.packages.sprrhn)(arg0)).spr_u25A4__u2506_();
      java.lang.Object recoveredValue4 = ((int[])(recoveredValue3)).clone();
      int[] recoveredValue5 = (int[])((java.lang.Object)(recoveredValue4));
      int[] recoveredValue6 = (int[])((java.lang.Object)(recoveredValue5));
      int[] recoveredValue7 = recoveredValue6;
      joinrecoveredValue8: {
if ((arg2 ? 1 : 0) == 0) {
         
         break joinrecoveredValue8;
      } else {
         int[] recoveredValue10 = ((com.spire.presentation.packages.sprrhn)(arg0)).spr_u25A4__u2506_();
         int recoveredValue11 = recoveredValue10.length;
         if (recoveredValue11 <= 1) {
            
            break joinrecoveredValue8;
         } else {
            
            break joinrecoveredValue8;
         }
      }
      }
      int recoveredValue14 = 0;
      int recoveredValue15 = 0;
      int recoveredValue16 = recoveredValue7.length;
      com.spire.presentation.packages.sprpon[] recoveredValue17 = new com.spire.presentation.packages.sprpon[recoveredValue16];
      com.spire.presentation.packages.sprpon[] recoveredValue18 = recoveredValue17;
      int recoveredValue19 = 0;
      int recoveredValue20 = 0;
      int recoveredValue21 = 0;
      int recoveredValue22 = recoveredValue7[recoveredValue20];
      int recoveredValue23 = recoveredValue22;
      int recoveredValue24 = 1;
      int recoveredValue25 = (int)(recoveredValue14);
      int recoveredValue26 = (int)(recoveredValue15);
      int recoveredValue27 = (int)(recoveredValue19);
      int recoveredValue28 = (int)(recoveredValue20);
      int recoveredValue29 = (int)(recoveredValue21);
      int recoveredValue30 = (int)(recoveredValue23);
      int recoveredValue31 = (int)(recoveredValue24);
      int recoveredValue32 = (int)(1);
      looprecoveredValue33: while (true) {
         int recoveredValue34 = recoveredValue7.length;
         if (recoveredValue32 > recoveredValue34) {
            return (com.spire.presentation.packages.sprpon[][])(recoveredValue2);
         } else {
            int recoveredValue35 = recoveredValue7.length;
            int recoveredValue39;
            joinrecoveredValue36: {
      if (recoveredValue31 < recoveredValue35) {
               recoveredValue39 = (int)(0);
               break joinrecoveredValue36;
            } else {
               recoveredValue39 = (int)(1);
               break joinrecoveredValue36;
            }
            }
            int recoveredValue40 = recoveredValue39;
            if (recoveredValue40 != 0) {
               int recoveredValue41 = 0;
               int recoveredValue50;
               int recoveredValue51;
               joinrecoveredValue42: {
         if (recoveredValue40 != 0) {
                  recoveredValue50 = (int)(recoveredValue30);
         recoveredValue51 = (int)(recoveredValue41);
                  break joinrecoveredValue42;
               } else {
                  int recoveredValue44 = recoveredValue7[recoveredValue31];
                  int recoveredValue45 = (recoveredValue44 - recoveredValue30);
                  int recoveredValue46 = recoveredValue45;
                  int recoveredValue47 = recoveredValue7[recoveredValue31];
                  int recoveredValue48 = recoveredValue47;
                  recoveredValue50 = (int)(recoveredValue48);
         recoveredValue51 = (int)(recoveredValue46);
                  break joinrecoveredValue42;
               }
               }
               int recoveredValue52 = recoveredValue25;
               java.lang.Object recoveredValue53 = null;
               int[] recoveredValue54 = new int[1];
               recoveredValue54[0] = recoveredValue25;
               int[] recoveredValue55 = recoveredValue54;
               int[] recoveredValue56 = new int[1];
               recoveredValue56[0] = recoveredValue26;
               int[] recoveredValue57 = recoveredValue56;
               com.spire.presentation.packages.sprvrx[] recoveredValue58 = new com.spire.presentation.packages.sprvrx[1];
               ((java.lang.Object[])(recoveredValue58))[0] = recoveredValue53;
               com.spire.presentation.packages.sprvrx[] recoveredValue59 = recoveredValue58;
               java.lang.Integer[] recoveredValue60 = com.spire.presentation.packages.spruin.spr_u2031__u2507_((java.lang.String[])(arg1), (int)(recoveredValue51), (int[])(recoveredValue55), (int[])(recoveredValue57), (com.spire.presentation.packages.sprvrx[])(recoveredValue59));
               java.lang.Integer[] recoveredValue61 = recoveredValue60;
               int recoveredValue62 = recoveredValue55[0];
               int recoveredValue63 = recoveredValue62;
               int recoveredValue64 = recoveredValue57[0];
               int recoveredValue65 = recoveredValue64;
               com.spire.presentation.packages.sprvrx recoveredValue66 = recoveredValue59[0];
               com.spire.presentation.packages.sprvrx recoveredValue67 = recoveredValue66;
               java.util.Iterator recoveredValue68 = ((java.lang.Iterable)(recoveredValue66)).iterator();
               java.util.Iterator recoveredValue69 = recoveredValue68;
               java.util.Iterator recoveredValue70 = (java.util.Iterator)(recoveredValue68);
               looprecoveredValue71: while (true) {
                  boolean recoveredValue72 = ((java.util.Iterator)(recoveredValue70)).hasNext();
                  if ((recoveredValue72 ? 1 : 0) == 0) {
                     int recoveredValue73 = (recoveredValue29 - recoveredValue28);
                     int recoveredValue74 = (recoveredValue73 + 1);
                     int recoveredValue75 = recoveredValue74;
                     com.spire.presentation.packages.sprqjn[] recoveredValue76 = new com.spire.presentation.packages.sprqjn[recoveredValue74];
                     com.spire.presentation.packages.sprqjn[] recoveredValue77 = recoveredValue76;
                     int recoveredValue85;
                     joinrecoveredValue78: {
               if ((arg2 ? 1 : 0) == 0) {
                        recoveredValue85 = (int)(recoveredValue28);
                        break joinrecoveredValue78;
                     } else {
                        int[] recoveredValue80 = ((com.spire.presentation.packages.sprrhn)(arg0)).spr_u25A4__u2506_();
                        int recoveredValue81 = recoveredValue80.length;
                        int recoveredValue82 = (recoveredValue81 - recoveredValue29);
                        int recoveredValue83 = (recoveredValue82 - 1);
                        recoveredValue85 = (int)(recoveredValue83);
                        break joinrecoveredValue78;
                     }
                     }
                     int recoveredValue86 = recoveredValue85;
                     int recoveredValue87 = 0;
                     int recoveredValue88 = (int)(recoveredValue87);
                     int recoveredValue89 = (int)(0);
                     looprecoveredValue90: while (true) {
                        if (recoveredValue89 >= recoveredValue75) {
                           int recoveredValue92;
                           com.spire.presentation.packages.sprpon recoveredValue93 = new com.spire.presentation.packages.sprpon((switch (0) { default -> {
                              recoveredValue92 = recoveredValue27 + (1);
                              yield (java.lang.Integer[])(recoveredValue61);
                           } }), (com.spire.presentation.packages.sprqjn[])(recoveredValue77));
                           ((java.lang.Object[])(recoveredValue18))[recoveredValue27] = recoveredValue93;
                           int recoveredValue101;
                           int recoveredValue102;
                           joinrecoveredValue94: {
                     if (recoveredValue52 == recoveredValue63) {
                              recoveredValue101 = (int)(recoveredValue92);
                     recoveredValue102 = (int)(recoveredValue88);
                              break joinrecoveredValue94;
                           } else {
                              int recoveredValue96 = recoveredValue92;
                              com.spire.presentation.packages.sprpon[] recoveredValue97 = new com.spire.presentation.packages.sprpon[recoveredValue92];
                              com.spire.presentation.packages.sprpon[] recoveredValue98 = recoveredValue97;
                              java.lang.System.arraycopy((java.lang.Object)(recoveredValue18), (int)(0), (java.lang.Object)(recoveredValue98), (int)(0), (int)(recoveredValue96));
                              ((java.lang.Object[])(recoveredValue2))[recoveredValue52] = recoveredValue98;
                              int recoveredValue99 = 0;
                              recoveredValue101 = (int)(recoveredValue99);
                     recoveredValue102 = (int)(recoveredValue96);
                              break joinrecoveredValue94;
                           }
                           }
                           int recoveredValue103 = recoveredValue31;
                           int recoveredValue104 = recoveredValue31 + (1);
                           int recoveredValue105 = recoveredValue31;
                           int recoveredValue106 = (int)(recoveredValue63);
                           int recoveredValue107 = (int)(recoveredValue65);
                           int recoveredValue108 = (int)(recoveredValue101);
                           int recoveredValue109 = (int)(recoveredValue103);
                           int recoveredValue110 = (int)(recoveredValue105);
                           int recoveredValue111 = (int)(recoveredValue50);
                           int recoveredValue112 = (int)(recoveredValue104);
                           int recoveredValue113 = (int)(recoveredValue104);
                           recoveredValue25 = recoveredValue106;
                           recoveredValue26 = recoveredValue107;
                           recoveredValue27 = recoveredValue108;
                           recoveredValue28 = recoveredValue109;
                           recoveredValue29 = recoveredValue110;
                           recoveredValue30 = recoveredValue111;
                           recoveredValue31 = recoveredValue112;
                           recoveredValue32 = recoveredValue113;
                           continue looprecoveredValue33;
                        } else {
                           com.spire.presentation.packages.sprqjn recoveredValue127 = new com.spire.presentation.packages.sprqjn((int)(((((com.spire.presentation.packages.sprrhn)(arg0)).spr_u2440__u2506_())[((recoveredValue88 + recoveredValue86))])), (short)(((((com.spire.presentation.packages.sprrhn)(arg0)).spr_u2508__u2507_())[((recoveredValue88 + recoveredValue86))])), (short)(((((com.spire.presentation.packages.sprrhn)(arg0)).spr_u2501__u2507_())[((recoveredValue88 + recoveredValue86))])), (short)(((((com.spire.presentation.packages.sprrhn)(arg0)).spr_u233A__u2506_())[((recoveredValue88 + recoveredValue86))])));
                           int recoveredValue128 = recoveredValue88 + (1);
                           ((java.lang.Object[])(recoveredValue77))[recoveredValue88] = recoveredValue127;
                           int recoveredValue129 = (int)(recoveredValue128);
                           int recoveredValue130 = (int)(recoveredValue128);
                           recoveredValue88 = recoveredValue129;
                           recoveredValue89 = recoveredValue130;
                           continue looprecoveredValue90;
                        }
                     }
                  } else {
                     java.lang.Object recoveredValue131 = ((java.util.Iterator)(recoveredValue69)).next();
                     java.lang.Integer recoveredValue132 = (java.lang.Integer)((java.lang.Object)(recoveredValue131));
                     int recoveredValue133 = ((java.lang.Integer)(recoveredValue132)).intValue();
                     int recoveredValue134 = recoveredValue133;
                     com.spire.presentation.packages.sprpon[] recoveredValue135 = new com.spire.presentation.packages.sprpon[0];
                     ((java.lang.Object[])(recoveredValue2))[recoveredValue134] = recoveredValue135;
                     java.util.Iterator recoveredValue136 = (java.util.Iterator)(recoveredValue69);
                     recoveredValue70 = recoveredValue136;
                     continue looprecoveredValue71;
                  }
               }
            } else {
               int recoveredValue137 = recoveredValue7[recoveredValue31];
               if (recoveredValue137 == recoveredValue30) {
                  int recoveredValue138 = recoveredValue31 + (1);
                  int recoveredValue139 = recoveredValue31;
                  int recoveredValue140 = (int)(recoveredValue25);
                  int recoveredValue141 = (int)(recoveredValue26);
                  int recoveredValue142 = (int)(recoveredValue27);
                  int recoveredValue143 = (int)(recoveredValue28);
                  int recoveredValue144 = (int)(recoveredValue139);
                  int recoveredValue145 = (int)(recoveredValue30);
                  int recoveredValue146 = (int)(recoveredValue138);
                  int recoveredValue147 = (int)(recoveredValue138);
                  recoveredValue25 = recoveredValue140;
                  recoveredValue26 = recoveredValue141;
                  recoveredValue27 = recoveredValue142;
                  recoveredValue28 = recoveredValue143;
                  recoveredValue29 = recoveredValue144;
                  recoveredValue30 = recoveredValue145;
                  recoveredValue31 = recoveredValue146;
                  recoveredValue32 = recoveredValue147;
                  continue looprecoveredValue33;
               } else {
                  int recoveredValue148 = 0;
                  int recoveredValue157;
                  int recoveredValue158;
                  joinrecoveredValue149: {
            if (recoveredValue40 != 0) {
                     recoveredValue157 = (int)(recoveredValue30);
            recoveredValue158 = (int)(recoveredValue148);
                     break joinrecoveredValue149;
                  } else {
                     int recoveredValue151 = recoveredValue7[recoveredValue31];
                     int recoveredValue152 = (recoveredValue151 - recoveredValue30);
                     int recoveredValue153 = recoveredValue152;
                     int recoveredValue154 = recoveredValue7[recoveredValue31];
                     int recoveredValue155 = recoveredValue154;
                     recoveredValue157 = (int)(recoveredValue155);
            recoveredValue158 = (int)(recoveredValue153);
                     break joinrecoveredValue149;
                  }
                  }
                  int recoveredValue159 = recoveredValue25;
                  java.lang.Object recoveredValue160 = null;
                  int[] recoveredValue161 = new int[1];
                  recoveredValue161[0] = recoveredValue25;
                  int[] recoveredValue162 = recoveredValue161;
                  int[] recoveredValue163 = new int[1];
                  recoveredValue163[0] = recoveredValue26;
                  int[] recoveredValue164 = recoveredValue163;
                  com.spire.presentation.packages.sprvrx[] recoveredValue165 = new com.spire.presentation.packages.sprvrx[1];
                  ((java.lang.Object[])(recoveredValue165))[0] = recoveredValue160;
                  com.spire.presentation.packages.sprvrx[] recoveredValue166 = recoveredValue165;
                  java.lang.Integer[] recoveredValue167 = com.spire.presentation.packages.spruin.spr_u2031__u2507_((java.lang.String[])(arg1), (int)(recoveredValue158), (int[])(recoveredValue162), (int[])(recoveredValue164), (com.spire.presentation.packages.sprvrx[])(recoveredValue166));
                  java.lang.Integer[] recoveredValue168 = recoveredValue167;
                  int recoveredValue169 = recoveredValue162[0];
                  int recoveredValue170 = recoveredValue169;
                  int recoveredValue171 = recoveredValue164[0];
                  int recoveredValue172 = recoveredValue171;
                  com.spire.presentation.packages.sprvrx recoveredValue173 = recoveredValue166[0];
                  com.spire.presentation.packages.sprvrx recoveredValue174 = recoveredValue173;
                  java.util.Iterator recoveredValue175 = ((java.lang.Iterable)(recoveredValue173)).iterator();
                  java.util.Iterator recoveredValue176 = recoveredValue175;
                  java.util.Iterator recoveredValue177 = (java.util.Iterator)(recoveredValue175);
                  looprecoveredValue178: while (true) {
                     boolean recoveredValue179 = ((java.util.Iterator)(recoveredValue177)).hasNext();
                     if ((recoveredValue179 ? 1 : 0) == 0) {
                        int recoveredValue180 = (recoveredValue29 - recoveredValue28);
                        int recoveredValue181 = (recoveredValue180 + 1);
                        int recoveredValue182 = recoveredValue181;
                        com.spire.presentation.packages.sprqjn[] recoveredValue183 = new com.spire.presentation.packages.sprqjn[recoveredValue181];
                        com.spire.presentation.packages.sprqjn[] recoveredValue184 = recoveredValue183;
                        int recoveredValue192;
                        joinrecoveredValue185: {
                  if ((arg2 ? 1 : 0) == 0) {
                           recoveredValue192 = (int)(recoveredValue28);
                           break joinrecoveredValue185;
                        } else {
                           int[] recoveredValue187 = ((com.spire.presentation.packages.sprrhn)(arg0)).spr_u25A4__u2506_();
                           int recoveredValue188 = recoveredValue187.length;
                           int recoveredValue189 = (recoveredValue188 - recoveredValue29);
                           int recoveredValue190 = (recoveredValue189 - 1);
                           recoveredValue192 = (int)(recoveredValue190);
                           break joinrecoveredValue185;
                        }
                        }
                        int recoveredValue193 = recoveredValue192;
                        int recoveredValue194 = 0;
                        int recoveredValue195 = (int)(recoveredValue194);
                        int recoveredValue196 = (int)(0);
                        looprecoveredValue197: while (true) {
                           if (recoveredValue196 >= recoveredValue182) {
                              int recoveredValue199;
                              com.spire.presentation.packages.sprpon recoveredValue200 = new com.spire.presentation.packages.sprpon((switch (0) { default -> {
                                 recoveredValue199 = recoveredValue27 + (1);
                                 yield (java.lang.Integer[])(recoveredValue168);
                              } }), (com.spire.presentation.packages.sprqjn[])(recoveredValue184));
                              ((java.lang.Object[])(recoveredValue18))[recoveredValue27] = recoveredValue200;
                              int recoveredValue208;
                              int recoveredValue209;
                              joinrecoveredValue201: {
                        if (recoveredValue159 == recoveredValue170) {
                                 recoveredValue208 = (int)(recoveredValue199);
                        recoveredValue209 = (int)(recoveredValue195);
                                 break joinrecoveredValue201;
                              } else {
                                 int recoveredValue203 = recoveredValue199;
                                 com.spire.presentation.packages.sprpon[] recoveredValue204 = new com.spire.presentation.packages.sprpon[recoveredValue199];
                                 com.spire.presentation.packages.sprpon[] recoveredValue205 = recoveredValue204;
                                 java.lang.System.arraycopy((java.lang.Object)(recoveredValue18), (int)(0), (java.lang.Object)(recoveredValue205), (int)(0), (int)(recoveredValue203));
                                 ((java.lang.Object[])(recoveredValue2))[recoveredValue159] = recoveredValue205;
                                 int recoveredValue206 = 0;
                                 recoveredValue208 = (int)(recoveredValue206);
                        recoveredValue209 = (int)(recoveredValue203);
                                 break joinrecoveredValue201;
                              }
                              }
                              int recoveredValue210 = recoveredValue31;
                              int recoveredValue211 = recoveredValue31 + (1);
                              int recoveredValue212 = recoveredValue31;
                              int recoveredValue213 = (int)(recoveredValue170);
                              int recoveredValue214 = (int)(recoveredValue172);
                              int recoveredValue215 = (int)(recoveredValue208);
                              int recoveredValue216 = (int)(recoveredValue210);
                              int recoveredValue217 = (int)(recoveredValue212);
                              int recoveredValue218 = (int)(recoveredValue157);
                              int recoveredValue219 = (int)(recoveredValue211);
                              int recoveredValue220 = (int)(recoveredValue211);
                              recoveredValue25 = recoveredValue213;
                              recoveredValue26 = recoveredValue214;
                              recoveredValue27 = recoveredValue215;
                              recoveredValue28 = recoveredValue216;
                              recoveredValue29 = recoveredValue217;
                              recoveredValue30 = recoveredValue218;
                              recoveredValue31 = recoveredValue219;
                              recoveredValue32 = recoveredValue220;
                              continue looprecoveredValue33;
                           } else {
                              com.spire.presentation.packages.sprqjn recoveredValue234 = new com.spire.presentation.packages.sprqjn((int)(((((com.spire.presentation.packages.sprrhn)(arg0)).spr_u2440__u2506_())[((recoveredValue195 + recoveredValue193))])), (short)(((((com.spire.presentation.packages.sprrhn)(arg0)).spr_u2508__u2507_())[((recoveredValue195 + recoveredValue193))])), (short)(((((com.spire.presentation.packages.sprrhn)(arg0)).spr_u2501__u2507_())[((recoveredValue195 + recoveredValue193))])), (short)(((((com.spire.presentation.packages.sprrhn)(arg0)).spr_u233A__u2506_())[((recoveredValue195 + recoveredValue193))])));
                              int recoveredValue235 = recoveredValue195 + (1);
                              ((java.lang.Object[])(recoveredValue184))[recoveredValue195] = recoveredValue234;
                              int recoveredValue236 = (int)(recoveredValue235);
                              int recoveredValue237 = (int)(recoveredValue235);
                              recoveredValue195 = recoveredValue236;
                              recoveredValue196 = recoveredValue237;
                              continue looprecoveredValue197;
                           }
                        }
                     } else {
                        java.lang.Object recoveredValue238 = ((java.util.Iterator)(recoveredValue176)).next();
                        java.lang.Integer recoveredValue239 = (java.lang.Integer)((java.lang.Object)(recoveredValue238));
                        int recoveredValue240 = ((java.lang.Integer)(recoveredValue239)).intValue();
                        int recoveredValue241 = recoveredValue240;
                        com.spire.presentation.packages.sprpon[] recoveredValue242 = new com.spire.presentation.packages.sprpon[0];
                        ((java.lang.Object[])(recoveredValue2))[recoveredValue241] = recoveredValue242;
                        java.util.Iterator recoveredValue243 = (java.util.Iterator)(recoveredValue176);
                        recoveredValue177 = recoveredValue243;
                        continue looprecoveredValue178;
                     }
                  }
               }
            }
         }
      }
   }

   private static java.lang.Integer[] spr_u2031__u2507_(java.lang.String[] arg0, int arg1, int[] arg2, int[] arg3, com.spire.presentation.packages.sprvrx[] arg4) {
      int recoveredValue3;
      joinrecoveredValue0: {
if (arg1 != 0) {
         recoveredValue3 = (int)(0);
         break joinrecoveredValue0;
      } else {
         recoveredValue3 = (int)(1);
         break joinrecoveredValue0;
      }
      }
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = arg2[0];
      int recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprvrx recoveredValue8 = new com.spire.presentation.packages.sprvrx((int)(2));
      ((java.lang.Object[])(arg4))[0] = recoveredValue8;
      int recoveredValue15;
      joinrecoveredValue9: {
if (recoveredValue4 == 0) {
         recoveredValue15 = (int)(arg1);
         break joinrecoveredValue9;
      } else {
         int recoveredValue11 = arg2[0];
         int recoveredValue12 = arg3[0];
         int recoveredValue13 = com.spire.presentation.packages.spruin.spr_u232E__u2507_((java.lang.String[])(arg0), (int)(recoveredValue11), (int)(recoveredValue12));
         recoveredValue15 = (int)(recoveredValue13);
         break joinrecoveredValue9;
      }
      }
      java.lang.Integer[] recoveredValue16 = new java.lang.Integer[recoveredValue15];
      java.lang.Integer[] recoveredValue17 = recoveredValue16;
      int recoveredValue18 = arg1;
      int recoveredValue19 = 0;
      int recoveredValue20 = (int)(recoveredValue18);
      int recoveredValue21 = (int)(recoveredValue19);
      looprecoveredValue22: while (true) {
         if (recoveredValue20 > 0) {
            int recoveredValue23 = arg2[0];
            java.lang.String recoveredValue24 = arg0[recoveredValue23];
            java.lang.String recoveredValue25 = recoveredValue24;
            int recoveredValue26 = arg3[0];
            int recoveredValue27 = com.spire.presentation.packages.sprmbka.spr_u2525__u252A_((java.lang.String)(recoveredValue25), (int)(recoveredValue26));
            int recoveredValue28 = recoveredValue27;
            java.lang.Integer recoveredValue29 = java.lang.Integer.valueOf((int)(recoveredValue28));
            int recoveredValue30 = recoveredValue21 + (1);
            ((java.lang.Object[])(recoveredValue17))[recoveredValue21] = recoveredValue29;
            int recoveredValue31 = arg3[0];
            int recoveredValue32 = arg3[0];
            boolean recoveredValue33 = com.spire.presentation.packages.sprmbka.spr_u233A__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue25), (int)(recoveredValue32));
            int recoveredValue37;
            joinrecoveredValue34: {
      if ((recoveredValue33 ? 1 : 0) == 0) {
               recoveredValue37 = (int)(1);
               break joinrecoveredValue34;
            } else {
               recoveredValue37 = (int)(2);
               break joinrecoveredValue34;
            }
            }
            int recoveredValue38 = (recoveredValue31 + recoveredValue37);
            arg3[0] = recoveredValue38;
            int recoveredValue39 = arg3[0];
            int recoveredValue40 = ((java.lang.String)(recoveredValue25)).length();
            if (recoveredValue39 >= recoveredValue40) {
               int recoveredValue41 = arg2[0];
               joinrecoveredValue42: {
         if (recoveredValue41 == recoveredValue6) {
                  
                  break joinrecoveredValue42;
               } else {
                  com.spire.presentation.packages.sprvrx recoveredValue44 = arg4[0];
                  int recoveredValue45 = arg2[0];
                  java.lang.Integer recoveredValue46 = java.lang.Integer.valueOf((int)(recoveredValue45));
                  boolean recoveredValue47 = ((com.spire.presentation.packages.sprvrx)(recoveredValue44)).add((java.lang.Object)(recoveredValue46));
                  
                  break joinrecoveredValue42;
               }
               }
               int recoveredValue49 = arg2[0];
               int recoveredValue50 = (recoveredValue49 + 1);
               arg2[0] = recoveredValue50;
               int recoveredValue51 = arg2[0];
               int recoveredValue52 = arg0.length;
               if (recoveredValue51 < recoveredValue52) {
                  arg3[0] = 0;
                  if (recoveredValue4 != 0) {
                     int recoveredValue53 = (int)(recoveredValue20);
                     int recoveredValue54 = (int)(recoveredValue30);
                     recoveredValue20 = recoveredValue53;
                     recoveredValue21 = recoveredValue54;
                     continue looprecoveredValue22;
                  } else {
                     if (recoveredValue28 > 65535) {
                        int recoveredValue55 = recoveredValue20 + (-2);
                        int recoveredValue56 = (int)(recoveredValue55);
                        int recoveredValue57 = (int)(recoveredValue30);
                        recoveredValue20 = recoveredValue56;
                        recoveredValue21 = recoveredValue57;
                        continue looprecoveredValue22;
                     } else {
                        int recoveredValue58 = recoveredValue20 + (-1);
                        int recoveredValue59 = (int)(recoveredValue58);
                        int recoveredValue60 = (int)(recoveredValue30);
                        recoveredValue20 = recoveredValue59;
                        recoveredValue21 = recoveredValue60;
                        continue looprecoveredValue22;
                     }
                  }
               } else {
                  int recoveredValue61 = recoveredValue17.length;
                  java.lang.Integer[] recoveredValue69;
                  joinrecoveredValue62: {
            if (recoveredValue30 >= recoveredValue61) {
                     recoveredValue69 = (java.lang.Integer[])(recoveredValue17);
                     break joinrecoveredValue62;
                  } else {
                     java.lang.Integer[][] recoveredValue64 = new java.lang.Integer[1][];
                     ((java.lang.Object[])(recoveredValue64))[0] = recoveredValue17;
                     java.lang.Integer[][] recoveredValue65 = recoveredValue64;
                     com.spire.presentation.packages.sprvvja.spr_u21A0__u2449__uFEFF__u2014_((java.lang.Object[][])(recoveredValue65), (int)(recoveredValue30));
                     java.lang.Integer[] recoveredValue66 = recoveredValue65[0];
                     java.lang.Integer[] recoveredValue67 = recoveredValue66;
                     recoveredValue69 = (java.lang.Integer[])(recoveredValue67);
                     break joinrecoveredValue62;
                  }
                  }
                  return (java.lang.Integer[])(recoveredValue69);
               }
            } else {
               int recoveredValue70 = arg3[0];
               if (recoveredValue70 != -1) {
                  if (recoveredValue4 != 0) {
                     int recoveredValue71 = (int)(recoveredValue20);
                     int recoveredValue72 = (int)(recoveredValue30);
                     recoveredValue20 = recoveredValue71;
                     recoveredValue21 = recoveredValue72;
                     continue looprecoveredValue22;
                  } else {
                     if (recoveredValue28 > 65535) {
                        int recoveredValue73 = recoveredValue20 + (-2);
                        int recoveredValue74 = (int)(recoveredValue73);
                        int recoveredValue75 = (int)(recoveredValue30);
                        recoveredValue20 = recoveredValue74;
                        recoveredValue21 = recoveredValue75;
                        continue looprecoveredValue22;
                     } else {
                        int recoveredValue76 = recoveredValue20 + (-1);
                        int recoveredValue77 = (int)(recoveredValue76);
                        int recoveredValue78 = (int)(recoveredValue30);
                        recoveredValue20 = recoveredValue77;
                        recoveredValue21 = recoveredValue78;
                        continue looprecoveredValue22;
                     }
                  }
               } else {
                  int recoveredValue79 = arg2[0];
                  joinrecoveredValue80: {
            if (recoveredValue79 == recoveredValue6) {
                     
                     break joinrecoveredValue80;
                  } else {
                     com.spire.presentation.packages.sprvrx recoveredValue82 = arg4[0];
                     int recoveredValue83 = arg2[0];
                     java.lang.Integer recoveredValue84 = java.lang.Integer.valueOf((int)(recoveredValue83));
                     boolean recoveredValue85 = ((com.spire.presentation.packages.sprvrx)(recoveredValue82)).add((java.lang.Object)(recoveredValue84));
                     
                     break joinrecoveredValue80;
                  }
                  }
                  int recoveredValue87 = arg2[0];
                  int recoveredValue88 = (recoveredValue87 + 1);
                  arg2[0] = recoveredValue88;
                  int recoveredValue89 = arg2[0];
                  int recoveredValue90 = arg0.length;
                  if (recoveredValue89 < recoveredValue90) {
                     arg3[0] = 0;
                     if (recoveredValue4 != 0) {
                        int recoveredValue91 = (int)(recoveredValue20);
                        int recoveredValue92 = (int)(recoveredValue30);
                        recoveredValue20 = recoveredValue91;
                        recoveredValue21 = recoveredValue92;
                        continue looprecoveredValue22;
                     } else {
                        if (recoveredValue28 > 65535) {
                           int recoveredValue93 = recoveredValue20 + (-2);
                           int recoveredValue94 = (int)(recoveredValue93);
                           int recoveredValue95 = (int)(recoveredValue30);
                           recoveredValue20 = recoveredValue94;
                           recoveredValue21 = recoveredValue95;
                           continue looprecoveredValue22;
                        } else {
                           int recoveredValue96 = recoveredValue20 + (-1);
                           int recoveredValue97 = (int)(recoveredValue96);
                           int recoveredValue98 = (int)(recoveredValue30);
                           recoveredValue20 = recoveredValue97;
                           recoveredValue21 = recoveredValue98;
                           continue looprecoveredValue22;
                        }
                     }
                  } else {
                     int recoveredValue99 = recoveredValue17.length;
                     java.lang.Integer[] recoveredValue107;
                     joinrecoveredValue100: {
               if (recoveredValue30 >= recoveredValue99) {
                        recoveredValue107 = (java.lang.Integer[])(recoveredValue17);
                        break joinrecoveredValue100;
                     } else {
                        java.lang.Integer[][] recoveredValue102 = new java.lang.Integer[1][];
                        ((java.lang.Object[])(recoveredValue102))[0] = recoveredValue17;
                        java.lang.Integer[][] recoveredValue103 = recoveredValue102;
                        com.spire.presentation.packages.sprvvja.spr_u21A0__u2449__uFEFF__u2014_((java.lang.Object[][])(recoveredValue103), (int)(recoveredValue30));
                        java.lang.Integer[] recoveredValue104 = recoveredValue103[0];
                        java.lang.Integer[] recoveredValue105 = recoveredValue104;
                        recoveredValue107 = (java.lang.Integer[])(recoveredValue105);
                        break joinrecoveredValue100;
                     }
                     }
                     return (java.lang.Integer[])(recoveredValue107);
                  }
               }
            }
         } else {
            if (recoveredValue4 == 0) {
               int recoveredValue108 = recoveredValue17.length;
               java.lang.Integer[] recoveredValue116;
               joinrecoveredValue109: {
         if (recoveredValue21 >= recoveredValue108) {
                  recoveredValue116 = (java.lang.Integer[])(recoveredValue17);
                  break joinrecoveredValue109;
               } else {
                  java.lang.Integer[][] recoveredValue111 = new java.lang.Integer[1][];
                  ((java.lang.Object[])(recoveredValue111))[0] = recoveredValue17;
                  java.lang.Integer[][] recoveredValue112 = recoveredValue111;
                  com.spire.presentation.packages.sprvvja.spr_u21A0__u2449__uFEFF__u2014_((java.lang.Object[][])(recoveredValue112), (int)(recoveredValue21));
                  java.lang.Integer[] recoveredValue113 = recoveredValue112[0];
                  java.lang.Integer[] recoveredValue114 = recoveredValue113;
                  recoveredValue116 = (java.lang.Integer[])(recoveredValue114);
                  break joinrecoveredValue109;
               }
               }
               return (java.lang.Integer[])(recoveredValue116);
            } else {
               int recoveredValue117 = arg2[0];
               java.lang.String recoveredValue118 = arg0[recoveredValue117];
               java.lang.String recoveredValue119 = recoveredValue118;
               int recoveredValue120 = arg3[0];
               int recoveredValue121 = com.spire.presentation.packages.sprmbka.spr_u2525__u252A_((java.lang.String)(recoveredValue119), (int)(recoveredValue120));
               int recoveredValue122 = recoveredValue121;
               java.lang.Integer recoveredValue123 = java.lang.Integer.valueOf((int)(recoveredValue122));
               int recoveredValue124 = recoveredValue21 + (1);
               ((java.lang.Object[])(recoveredValue17))[recoveredValue21] = recoveredValue123;
               int recoveredValue125 = arg3[0];
               int recoveredValue126 = arg3[0];
               boolean recoveredValue127 = com.spire.presentation.packages.sprmbka.spr_u233A__u2447__uFEFF__u2014_((java.lang.String)(recoveredValue119), (int)(recoveredValue126));
               int recoveredValue131;
               joinrecoveredValue128: {
         if ((recoveredValue127 ? 1 : 0) == 0) {
                  recoveredValue131 = (int)(1);
                  break joinrecoveredValue128;
               } else {
                  recoveredValue131 = (int)(2);
                  break joinrecoveredValue128;
               }
               }
               int recoveredValue132 = (recoveredValue125 + recoveredValue131);
               arg3[0] = recoveredValue132;
               int recoveredValue133 = arg3[0];
               int recoveredValue134 = ((java.lang.String)(recoveredValue119)).length();
               if (recoveredValue133 >= recoveredValue134) {
                  int recoveredValue135 = arg2[0];
                  joinrecoveredValue136: {
            if (recoveredValue135 == recoveredValue6) {
                     
                     break joinrecoveredValue136;
                  } else {
                     com.spire.presentation.packages.sprvrx recoveredValue138 = arg4[0];
                     int recoveredValue139 = arg2[0];
                     java.lang.Integer recoveredValue140 = java.lang.Integer.valueOf((int)(recoveredValue139));
                     boolean recoveredValue141 = ((com.spire.presentation.packages.sprvrx)(recoveredValue138)).add((java.lang.Object)(recoveredValue140));
                     
                     break joinrecoveredValue136;
                  }
                  }
                  int recoveredValue143 = arg2[0];
                  int recoveredValue144 = (recoveredValue143 + 1);
                  arg2[0] = recoveredValue144;
                  int recoveredValue145 = arg2[0];
                  int recoveredValue146 = arg0.length;
                  if (recoveredValue145 < recoveredValue146) {
                     arg3[0] = 0;
                     if (recoveredValue4 != 0) {
                        int recoveredValue147 = (int)(recoveredValue20);
                        int recoveredValue148 = (int)(recoveredValue124);
                        recoveredValue20 = recoveredValue147;
                        recoveredValue21 = recoveredValue148;
                        continue looprecoveredValue22;
                     } else {
                        if (recoveredValue122 > 65535) {
                           int recoveredValue149 = recoveredValue20 + (-2);
                           int recoveredValue150 = (int)(recoveredValue149);
                           int recoveredValue151 = (int)(recoveredValue124);
                           recoveredValue20 = recoveredValue150;
                           recoveredValue21 = recoveredValue151;
                           continue looprecoveredValue22;
                        } else {
                           int recoveredValue152 = recoveredValue20 + (-1);
                           int recoveredValue153 = (int)(recoveredValue152);
                           int recoveredValue154 = (int)(recoveredValue124);
                           recoveredValue20 = recoveredValue153;
                           recoveredValue21 = recoveredValue154;
                           continue looprecoveredValue22;
                        }
                     }
                  } else {
                     int recoveredValue155 = recoveredValue17.length;
                     java.lang.Integer[] recoveredValue163;
                     joinrecoveredValue156: {
               if (recoveredValue124 >= recoveredValue155) {
                        recoveredValue163 = (java.lang.Integer[])(recoveredValue17);
                        break joinrecoveredValue156;
                     } else {
                        java.lang.Integer[][] recoveredValue158 = new java.lang.Integer[1][];
                        ((java.lang.Object[])(recoveredValue158))[0] = recoveredValue17;
                        java.lang.Integer[][] recoveredValue159 = recoveredValue158;
                        com.spire.presentation.packages.sprvvja.spr_u21A0__u2449__uFEFF__u2014_((java.lang.Object[][])(recoveredValue159), (int)(recoveredValue124));
                        java.lang.Integer[] recoveredValue160 = recoveredValue159[0];
                        java.lang.Integer[] recoveredValue161 = recoveredValue160;
                        recoveredValue163 = (java.lang.Integer[])(recoveredValue161);
                        break joinrecoveredValue156;
                     }
                     }
                     return (java.lang.Integer[])(recoveredValue163);
                  }
               } else {
                  int recoveredValue164 = arg3[0];
                  if (recoveredValue164 != -1) {
                     if (recoveredValue4 != 0) {
                        int recoveredValue165 = (int)(recoveredValue20);
                        int recoveredValue166 = (int)(recoveredValue124);
                        recoveredValue20 = recoveredValue165;
                        recoveredValue21 = recoveredValue166;
                        continue looprecoveredValue22;
                     } else {
                        if (recoveredValue122 > 65535) {
                           int recoveredValue167 = recoveredValue20 + (-2);
                           int recoveredValue168 = (int)(recoveredValue167);
                           int recoveredValue169 = (int)(recoveredValue124);
                           recoveredValue20 = recoveredValue168;
                           recoveredValue21 = recoveredValue169;
                           continue looprecoveredValue22;
                        } else {
                           int recoveredValue170 = recoveredValue20 + (-1);
                           int recoveredValue171 = (int)(recoveredValue170);
                           int recoveredValue172 = (int)(recoveredValue124);
                           recoveredValue20 = recoveredValue171;
                           recoveredValue21 = recoveredValue172;
                           continue looprecoveredValue22;
                        }
                     }
                  } else {
                     int recoveredValue173 = arg2[0];
                     joinrecoveredValue174: {
               if (recoveredValue173 == recoveredValue6) {
                        
                        break joinrecoveredValue174;
                     } else {
                        com.spire.presentation.packages.sprvrx recoveredValue176 = arg4[0];
                        int recoveredValue177 = arg2[0];
                        java.lang.Integer recoveredValue178 = java.lang.Integer.valueOf((int)(recoveredValue177));
                        boolean recoveredValue179 = ((com.spire.presentation.packages.sprvrx)(recoveredValue176)).add((java.lang.Object)(recoveredValue178));
                        
                        break joinrecoveredValue174;
                     }
                     }
                     int recoveredValue181 = arg2[0];
                     int recoveredValue182 = (recoveredValue181 + 1);
                     arg2[0] = recoveredValue182;
                     int recoveredValue183 = arg2[0];
                     int recoveredValue184 = arg0.length;
                     if (recoveredValue183 < recoveredValue184) {
                        arg3[0] = 0;
                        if (recoveredValue4 != 0) {
                           int recoveredValue185 = (int)(recoveredValue20);
                           int recoveredValue186 = (int)(recoveredValue124);
                           recoveredValue20 = recoveredValue185;
                           recoveredValue21 = recoveredValue186;
                           continue looprecoveredValue22;
                        } else {
                           if (recoveredValue122 > 65535) {
                              int recoveredValue187 = recoveredValue20 + (-2);
                              int recoveredValue188 = (int)(recoveredValue187);
                              int recoveredValue189 = (int)(recoveredValue124);
                              recoveredValue20 = recoveredValue188;
                              recoveredValue21 = recoveredValue189;
                              continue looprecoveredValue22;
                           } else {
                              int recoveredValue190 = recoveredValue20 + (-1);
                              int recoveredValue191 = (int)(recoveredValue190);
                              int recoveredValue192 = (int)(recoveredValue124);
                              recoveredValue20 = recoveredValue191;
                              recoveredValue21 = recoveredValue192;
                              continue looprecoveredValue22;
                           }
                        }
                     } else {
                        int recoveredValue193 = recoveredValue17.length;
                        java.lang.Integer[] recoveredValue201;
                        joinrecoveredValue194: {
                  if (recoveredValue124 >= recoveredValue193) {
                           recoveredValue201 = (java.lang.Integer[])(recoveredValue17);
                           break joinrecoveredValue194;
                        } else {
                           java.lang.Integer[][] recoveredValue196 = new java.lang.Integer[1][];
                           ((java.lang.Object[])(recoveredValue196))[0] = recoveredValue17;
                           java.lang.Integer[][] recoveredValue197 = recoveredValue196;
                           com.spire.presentation.packages.sprvvja.spr_u21A0__u2449__uFEFF__u2014_((java.lang.Object[][])(recoveredValue197), (int)(recoveredValue124));
                           java.lang.Integer[] recoveredValue198 = recoveredValue197[0];
                           java.lang.Integer[] recoveredValue199 = recoveredValue198;
                           recoveredValue201 = (java.lang.Integer[])(recoveredValue199);
                           break joinrecoveredValue194;
                        }
                        }
                        return (java.lang.Integer[])(recoveredValue201);
                     }
                  }
               }
            }
         }
      }
   }

   private static int spr_u232E__u2507_(java.lang.String[] arg0, int arg1, int arg2) {
      java.lang.String recoveredValue0 = arg0[arg1];
      int recoveredValue1 = ((java.lang.String)(recoveredValue0)).length();
      int recoveredValue2 = (recoveredValue1 - arg2);
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = (int)(arg1);
      int recoveredValue5 = (int)(recoveredValue3);
      looprecoveredValue6: while (true) {
         int recoveredValue7 = recoveredValue4 + (1);
         int recoveredValue8 = arg0.length;
         if (recoveredValue7 >= recoveredValue8) {
            return (int)(recoveredValue5);
         } else {
            java.lang.String recoveredValue9 = arg0[recoveredValue7];
            int recoveredValue10 = ((java.lang.String)(recoveredValue9)).length();
            int recoveredValue11 = (recoveredValue5 + recoveredValue10);
            int recoveredValue12 = recoveredValue11;
            int recoveredValue13 = (int)(recoveredValue7);
            int recoveredValue14 = (int)(recoveredValue12);
            recoveredValue4 = recoveredValue13;
            recoveredValue5 = recoveredValue14;
            continue looprecoveredValue6;
         }
      }
   }
}
