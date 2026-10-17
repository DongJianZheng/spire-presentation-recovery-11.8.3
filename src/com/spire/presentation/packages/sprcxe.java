package com.spire.presentation.packages;

public class sprcxe {
   private long[] spr_u201D_;
   private int spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 3 << 2 ^ 1;
      int l1 = (3 ^ 5) << 3;
      int i2 = (3 ^ 5) << 3 ^ 3;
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

   public sprhgf spr_u2247_/* $VF was: spr≇ */() {
      int[] aint1 = new int[this.spr_u2031_];
      int l = 1;
      int[] aint = aint1;
      int i = 0;
      byte b0 = 0;

      int j;
      for (int k = j = 0; k < this.spr_u2031_; k = ++j) {
         l = (int)(this.spr_u201D_[i] >> b0 & 2047L);
         b0 += 12;
         aint[j] = l;
         if (b0 >= 60) {
            i++;
            b0 = 0;
         }
      }

      return new sprhgf(aint);
   }

   public com.spire.presentation.packages.sprcxe spr_u257B__u222D_(com.spire.presentation.packages.spral arg0) {
      long[] recoveredValue0 = ((com.spire.presentation.packages.sprcxe)(this)).spr_u201D_;
      int recoveredValue1 = recoveredValue0.length;
      int recoveredValue2 = ((com.spire.presentation.packages.spral)(arg0)).spr_u2339_();
      int recoveredValue3 = (recoveredValue2 + 4);
      int recoveredValue4 = (recoveredValue3 / 5);
      int recoveredValue5 = (recoveredValue1 + recoveredValue4);
      int recoveredValue6 = (recoveredValue5 - 1);
      long[][] recoveredValue7 = new long[5][recoveredValue6];
      long[][] recoveredValue8 = recoveredValue7;
      int[] recoveredValue9 = ((com.spire.presentation.packages.spral)(arg0)).spr_u232D_();
      int[] recoveredValue10 = recoveredValue9;
      int recoveredValue11 = 0;
      int recoveredValue12 = (int)(recoveredValue11);
      int recoveredValue13 = (int)(0);
      looprecoveredValue14: while (true) {
         int recoveredValue15 = recoveredValue10.length;
         if (recoveredValue13 == recoveredValue15) {
            int[] recoveredValue16 = ((com.spire.presentation.packages.spral)(arg0)).spr_u224B_();
            int[] recoveredValue17 = recoveredValue16;
            int recoveredValue18 = 0;
            int recoveredValue19 = (int)(recoveredValue18);
            int recoveredValue20 = (int)(0);
            looprecoveredValue21: while (true) {
               int recoveredValue22 = recoveredValue17.length;
               if (recoveredValue20 == recoveredValue22) {
                  long[] recoveredValue23 = recoveredValue8[0];
                  long[] recoveredValue24 = recoveredValue8[0];
                  int recoveredValue25 = recoveredValue24.length;
                  int recoveredValue26 = (recoveredValue25 + 1);
                  long[] recoveredValue27 = com.spire.presentation.packages.sproze.spr_u244A__u2021_((long[])(recoveredValue23), (int)(recoveredValue26));
                  long[] recoveredValue28 = recoveredValue27;
                  int recoveredValue29 = 1;
                  int recoveredValue30 = (int)(recoveredValue29);
                  int recoveredValue31 = (int)(1);
                  looprecoveredValue32: while (true) {
                     if (recoveredValue31 > 4) {
                        int recoveredValue33 = ((com.spire.presentation.packages.sprcxe)(this)).spr_u2031_;
                        int recoveredValue34 = (recoveredValue33 % 5);
                        int recoveredValue35 = (12 * recoveredValue34);
                        int recoveredValue36 = recoveredValue35;
                        long[] recoveredValue37 = ((com.spire.presentation.packages.sprcxe)(this)).spr_u201D_;
                        int recoveredValue38 = recoveredValue37.length;
                        int recoveredValue39 = (recoveredValue38 - 1);
                        int recoveredValue40 = recoveredValue39;
                        int recoveredValue41 = (int)(recoveredValue40);
                        int recoveredValue42 = (int)(recoveredValue39);
                        looprecoveredValue43: while (true) {
                           int recoveredValue44 = recoveredValue28.length;
                           if (recoveredValue42 >= recoveredValue44) {
                              com.spire.presentation.packages.sprcxe recoveredValue47 = new com.spire.presentation.packages.sprcxe((long[])(recoveredValue28), (int)((((com.spire.presentation.packages.sprcxe)(this)).spr_u2031_)));
                              return (com.spire.presentation.packages.sprcxe)(recoveredValue47);
                           } else {
                              long[] recoveredValue48 = ((com.spire.presentation.packages.sprcxe)(this)).spr_u201D_;
                              int recoveredValue49 = recoveredValue48.length;
                              int recoveredValue50 = (recoveredValue49 - 1);
                              if (recoveredValue41 != recoveredValue50) {
                                 long recoveredValue51 = recoveredValue28[recoveredValue41];
                                 long recoveredValue52 = recoveredValue51;
                                 int recoveredValue53 = (recoveredValue41 * 5);
                                 int recoveredValue54 = ((com.spire.presentation.packages.sprcxe)(this)).spr_u2031_;
                                 int recoveredValue55 = (recoveredValue53 - recoveredValue54);
                                 int recoveredValue56 = recoveredValue55;
                                 int recoveredValue57 = (recoveredValue55 / 5);
                                 int recoveredValue58 = recoveredValue57;
                                 int recoveredValue59 = (recoveredValue58 * 5);
                                 int recoveredValue60 = (recoveredValue56 - recoveredValue59);
                                 int recoveredValue61 = recoveredValue60;
                                 int recoveredValue62 = (12 * recoveredValue61);
                                 long recoveredValue63 = (recoveredValue52 << recoveredValue62);
                                 long recoveredValue64 = recoveredValue63;
                                 int recoveredValue65 = (5 - recoveredValue61);
                                 int recoveredValue66 = (12 * recoveredValue65);
                                 long recoveredValue67 = (recoveredValue52 >> recoveredValue66);
                                 long recoveredValue68 = recoveredValue67;
                                 long recoveredValue69 = recoveredValue28[recoveredValue58];
                                 long recoveredValue70 = (recoveredValue69 + recoveredValue64);
                                 long recoveredValue71 = (recoveredValue70 & 576319980446939135L);
                                 recoveredValue28[recoveredValue58] = recoveredValue71;
                                 int recoveredValue72 = (recoveredValue58 + 1);
                                 int recoveredValue73 = recoveredValue72;
                                 long[] recoveredValue74 = ((com.spire.presentation.packages.sprcxe)(this)).spr_u201D_;
                                 int recoveredValue75 = recoveredValue74.length;
                                 if (recoveredValue72 >= recoveredValue75) {
                                    int recoveredValue76 = recoveredValue41 + (1);
                                    int recoveredValue77 = (int)(recoveredValue76);
                                    int recoveredValue78 = (int)(recoveredValue76);
                                    recoveredValue41 = recoveredValue77;
                                    recoveredValue42 = recoveredValue78;
                                    continue looprecoveredValue43;
                                 } else {
                                    long recoveredValue79 = recoveredValue28[recoveredValue73];
                                    long recoveredValue80 = (recoveredValue79 + recoveredValue68);
                                    long recoveredValue81 = (recoveredValue80 & 576319980446939135L);
                                    recoveredValue28[recoveredValue73] = recoveredValue81;
                                    int recoveredValue82 = recoveredValue41 + (1);
                                    int recoveredValue83 = (int)(recoveredValue82);
                                    int recoveredValue84 = (int)(recoveredValue82);
                                    recoveredValue41 = recoveredValue83;
                                    recoveredValue42 = recoveredValue84;
                                    continue looprecoveredValue43;
                                 }
                              } else {
                                 int recoveredValue85 = ((com.spire.presentation.packages.sprcxe)(this)).spr_u2031_;
                                 if (recoveredValue85 != 5) {
                                    long recoveredValue86 = recoveredValue28[recoveredValue41];
                                    long recoveredValue87 = (recoveredValue86 >> recoveredValue36);
                                    long recoveredValue88 = recoveredValue87;
                                    int recoveredValue89 = 0;
                                    int recoveredValue90 = (0 / 5);
                                    int recoveredValue91 = recoveredValue90;
                                    int recoveredValue92 = (recoveredValue91 * 5);
                                    int recoveredValue93 = (recoveredValue89 - recoveredValue92);
                                    int recoveredValue94 = recoveredValue93;
                                    int recoveredValue95 = (12 * recoveredValue94);
                                    long recoveredValue96 = (recoveredValue88 << recoveredValue95);
                                    long recoveredValue97 = recoveredValue96;
                                    int recoveredValue98 = (5 - recoveredValue94);
                                    int recoveredValue99 = (12 * recoveredValue98);
                                    long recoveredValue100 = (recoveredValue88 >> recoveredValue99);
                                    long recoveredValue101 = recoveredValue100;
                                    long recoveredValue102 = recoveredValue28[recoveredValue91];
                                    long recoveredValue103 = (recoveredValue102 + recoveredValue97);
                                    long recoveredValue104 = (recoveredValue103 & 576319980446939135L);
                                    recoveredValue28[recoveredValue91] = recoveredValue104;
                                    int recoveredValue105 = (recoveredValue91 + 1);
                                    int recoveredValue106 = recoveredValue105;
                                    long[] recoveredValue107 = ((com.spire.presentation.packages.sprcxe)(this)).spr_u201D_;
                                    int recoveredValue108 = recoveredValue107.length;
                                    if (recoveredValue105 >= recoveredValue108) {
                                       int recoveredValue109 = recoveredValue41 + (1);
                                       int recoveredValue110 = (int)(recoveredValue109);
                                       int recoveredValue111 = (int)(recoveredValue109);
                                       recoveredValue41 = recoveredValue110;
                                       recoveredValue42 = recoveredValue111;
                                       continue looprecoveredValue43;
                                    } else {
                                       long recoveredValue112 = recoveredValue28[recoveredValue106];
                                       long recoveredValue113 = (recoveredValue112 + recoveredValue101);
                                       long recoveredValue114 = (recoveredValue113 & 576319980446939135L);
                                       recoveredValue28[recoveredValue106] = recoveredValue114;
                                       int recoveredValue115 = recoveredValue41 + (1);
                                       int recoveredValue116 = (int)(recoveredValue115);
                                       int recoveredValue117 = (int)(recoveredValue115);
                                       recoveredValue41 = recoveredValue116;
                                       recoveredValue42 = recoveredValue117;
                                       continue looprecoveredValue43;
                                    }
                                 } else {
                                    long recoveredValue118 = 0L;
                                    int recoveredValue119 = 0;
                                    int recoveredValue120 = (0 / 5);
                                    int recoveredValue121 = recoveredValue120;
                                    int recoveredValue122 = (recoveredValue121 * 5);
                                    int recoveredValue123 = (recoveredValue119 - recoveredValue122);
                                    int recoveredValue124 = recoveredValue123;
                                    int recoveredValue125 = (12 * recoveredValue124);
                                    long recoveredValue126 = (recoveredValue118 << recoveredValue125);
                                    long recoveredValue127 = recoveredValue126;
                                    int recoveredValue128 = (5 - recoveredValue124);
                                    int recoveredValue129 = (12 * recoveredValue128);
                                    long recoveredValue130 = (recoveredValue118 >> recoveredValue129);
                                    long recoveredValue131 = recoveredValue130;
                                    long recoveredValue132 = recoveredValue28[recoveredValue121];
                                    long recoveredValue133 = (recoveredValue132 + recoveredValue127);
                                    long recoveredValue134 = (recoveredValue133 & 576319980446939135L);
                                    recoveredValue28[recoveredValue121] = recoveredValue134;
                                    int recoveredValue135 = (recoveredValue121 + 1);
                                    int recoveredValue136 = recoveredValue135;
                                    long[] recoveredValue137 = ((com.spire.presentation.packages.sprcxe)(this)).spr_u201D_;
                                    int recoveredValue138 = recoveredValue137.length;
                                    if (recoveredValue135 >= recoveredValue138) {
                                       int recoveredValue139 = recoveredValue41 + (1);
                                       int recoveredValue140 = (int)(recoveredValue139);
                                       int recoveredValue141 = (int)(recoveredValue139);
                                       recoveredValue41 = recoveredValue140;
                                       recoveredValue42 = recoveredValue141;
                                       continue looprecoveredValue43;
                                    } else {
                                       long recoveredValue142 = recoveredValue28[recoveredValue136];
                                       long recoveredValue143 = (recoveredValue142 + recoveredValue131);
                                       long recoveredValue144 = (recoveredValue143 & 576319980446939135L);
                                       recoveredValue28[recoveredValue136] = recoveredValue144;
                                       int recoveredValue145 = recoveredValue41 + (1);
                                       int recoveredValue146 = (int)(recoveredValue145);
                                       int recoveredValue147 = (int)(recoveredValue145);
                                       recoveredValue41 = recoveredValue146;
                                       recoveredValue42 = recoveredValue147;
                                       continue looprecoveredValue43;
                                    }
                                 }
                              }
                           }
                        }
                     } else {
                        int recoveredValue148 = (recoveredValue30 * 12);
                        int recoveredValue149 = recoveredValue148;
                        int recoveredValue150 = (60 - recoveredValue149);
                        int recoveredValue151 = recoveredValue150;
                        long recoveredValue152 = (1L << recoveredValue151);
                        long recoveredValue153 = (recoveredValue152 - 1L);
                        long recoveredValue154 = recoveredValue153;
                        long[] recoveredValue155 = recoveredValue8[recoveredValue30];
                        int recoveredValue156 = recoveredValue155.length;
                        int recoveredValue157 = recoveredValue156;
                        int recoveredValue158 = 0;
                        int recoveredValue159 = (int)(recoveredValue158);
                        int recoveredValue160 = (int)(0);
                        looprecoveredValue161: while (true) {
                           if (recoveredValue160 >= recoveredValue157) {
                              int recoveredValue162 = recoveredValue30 + (1);
                              int recoveredValue163 = (int)(recoveredValue162);
                              int recoveredValue164 = (int)(recoveredValue162);
                              recoveredValue30 = recoveredValue163;
                              recoveredValue31 = recoveredValue164;
                              continue looprecoveredValue32;
                           } else {
                              long[] recoveredValue165 = recoveredValue8[recoveredValue30];
                              long recoveredValue166 = recoveredValue165[recoveredValue159];
                              long recoveredValue167 = (recoveredValue166 >> recoveredValue151);
                              long recoveredValue168 = recoveredValue167;
                              long[] recoveredValue169 = recoveredValue8[recoveredValue30];
                              long recoveredValue170 = recoveredValue169[recoveredValue159];
                              long recoveredValue171 = (recoveredValue170 & recoveredValue154);
                              long recoveredValue172 = recoveredValue171;
                              long recoveredValue173 = recoveredValue28[recoveredValue159];
                              long recoveredValue174 = (recoveredValue172 << recoveredValue149);
                              long recoveredValue175 = (recoveredValue173 + recoveredValue174);
                              long recoveredValue176 = (recoveredValue175 & 576319980446939135L);
                              recoveredValue28[recoveredValue159] = recoveredValue176;
                              int recoveredValue177 = (recoveredValue159 + 1);
                              int recoveredValue178 = recoveredValue177;
                              long recoveredValue179 = recoveredValue28[recoveredValue178];
                              long recoveredValue180 = (recoveredValue179 + recoveredValue168);
                              long recoveredValue181 = (recoveredValue180 & 576319980446939135L);
                              int recoveredValue182 = recoveredValue159 + (1);
                              recoveredValue28[recoveredValue177] = recoveredValue181;
                              int recoveredValue183 = (int)(recoveredValue182);
                              int recoveredValue184 = (int)(recoveredValue182);
                              recoveredValue159 = recoveredValue183;
                              recoveredValue160 = recoveredValue184;
                              continue looprecoveredValue161;
                           }
                        }
                     }
                  }
               } else {
                  int recoveredValue185 = recoveredValue17[recoveredValue19];
                  int recoveredValue186 = recoveredValue185;
                  int recoveredValue187 = (recoveredValue185 / 5);
                  int recoveredValue188 = recoveredValue187;
                  int recoveredValue189 = (recoveredValue188 * 5);
                  int recoveredValue190 = (recoveredValue186 - recoveredValue189);
                  int recoveredValue191 = recoveredValue190;
                  int recoveredValue192 = 0;
                  int recoveredValue193 = (int)(recoveredValue188);
                  int recoveredValue194 = (int)(recoveredValue192);
                  int recoveredValue195 = (int)(0);
                  looprecoveredValue196: while (true) {
                     long[] recoveredValue197 = ((com.spire.presentation.packages.sprcxe)(this)).spr_u201D_;
                     int recoveredValue198 = recoveredValue197.length;
                     if (recoveredValue195 >= recoveredValue198) {
                        int recoveredValue199 = recoveredValue19 + (1);
                        int recoveredValue200 = (int)(recoveredValue199);
                        int recoveredValue201 = (int)(recoveredValue199);
                        recoveredValue19 = recoveredValue200;
                        recoveredValue20 = recoveredValue201;
                        continue looprecoveredValue21;
                     } else {
                        long[] recoveredValue202 = recoveredValue8[recoveredValue191];
                        long[] recoveredValue203 = recoveredValue8[recoveredValue191];
                        long recoveredValue204 = recoveredValue203[recoveredValue193];
                        long recoveredValue205 = (576601524159907840L + recoveredValue204);
                        long[] recoveredValue206 = ((com.spire.presentation.packages.sprcxe)(this)).spr_u201D_;
                        long recoveredValue207 = recoveredValue206[recoveredValue194];
                        long recoveredValue208 = (recoveredValue205 - recoveredValue207);
                        long recoveredValue209 = (recoveredValue208 & 576319980446939135L);
                        int recoveredValue210 = recoveredValue193 + (1);
                        recoveredValue202[recoveredValue193] = recoveredValue209;
                        int recoveredValue211 = recoveredValue194 + (1);
                        int recoveredValue212 = (int)(recoveredValue210);
                        int recoveredValue213 = (int)(recoveredValue211);
                        int recoveredValue214 = (int)(recoveredValue211);
                        recoveredValue193 = recoveredValue212;
                        recoveredValue194 = recoveredValue213;
                        recoveredValue195 = recoveredValue214;
                        continue looprecoveredValue196;
                     }
                  }
               }
            }
         } else {
            int recoveredValue215 = recoveredValue10[recoveredValue12];
            int recoveredValue216 = recoveredValue215;
            int recoveredValue217 = (recoveredValue215 / 5);
            int recoveredValue218 = recoveredValue217;
            int recoveredValue219 = (recoveredValue218 * 5);
            int recoveredValue220 = (recoveredValue216 - recoveredValue219);
            int recoveredValue221 = recoveredValue220;
            int recoveredValue222 = 0;
            int recoveredValue223 = (int)(recoveredValue218);
            int recoveredValue224 = (int)(recoveredValue222);
            int recoveredValue225 = (int)(0);
            looprecoveredValue226: while (true) {
               long[] recoveredValue227 = ((com.spire.presentation.packages.sprcxe)(this)).spr_u201D_;
               int recoveredValue228 = recoveredValue227.length;
               if (recoveredValue225 >= recoveredValue228) {
                  int recoveredValue229 = recoveredValue12 + (1);
                  int recoveredValue230 = (int)(recoveredValue229);
                  int recoveredValue231 = (int)(recoveredValue229);
                  recoveredValue12 = recoveredValue230;
                  recoveredValue13 = recoveredValue231;
                  continue looprecoveredValue14;
               } else {
                  long[] recoveredValue232 = recoveredValue8[recoveredValue221];
                  long[] recoveredValue233 = recoveredValue8[recoveredValue221];
                  long recoveredValue234 = recoveredValue233[recoveredValue223];
                  long[] recoveredValue235 = ((com.spire.presentation.packages.sprcxe)(this)).spr_u201D_;
                  long recoveredValue236 = recoveredValue235[recoveredValue224];
                  long recoveredValue237 = (recoveredValue234 + recoveredValue236);
                  long recoveredValue238 = (recoveredValue237 & 576319980446939135L);
                  int recoveredValue239 = recoveredValue223 + (1);
                  recoveredValue232[recoveredValue223] = recoveredValue238;
                  int recoveredValue240 = recoveredValue224 + (1);
                  int recoveredValue241 = (int)(recoveredValue239);
                  int recoveredValue242 = (int)(recoveredValue240);
                  int recoveredValue243 = (int)(recoveredValue240);
                  recoveredValue223 = recoveredValue241;
                  recoveredValue224 = recoveredValue242;
                  recoveredValue225 = recoveredValue243;
                  continue looprecoveredValue226;
               }
            }
         }
      }
   }

   


   private sprcxe(long[] arg0, int arg1) {
      super();
      this.spr_u201D_ = arg0;
      this.spr_u2031_ = arg1;
      return;
   }

   public sprcxe(com.spire.presentation.packages.sprhgf arg0) {
      super();
      int[] recoveredValue0 = ((com.spire.presentation.packages.sprhgf)(arg0)).spr_u201D_;
      int recoveredValue1 = recoveredValue0.length;
      this.spr_u2031_ = recoveredValue1;
      int recoveredValue2 = ((com.spire.presentation.packages.sprcxe)(this)).spr_u2031_;
      int recoveredValue3 = (recoveredValue2 + 4);
      int recoveredValue4 = (recoveredValue3 / 5);
      long[] recoveredValue5 = new long[recoveredValue4];
      this.spr_u201D_ = recoveredValue5;
      int recoveredValue6 = 0;
      int recoveredValue7 = 0;
      int recoveredValue8 = 0;
      int recoveredValue9 = (int)(recoveredValue6);
      int recoveredValue10 = (int)(recoveredValue7);
      int recoveredValue11 = (int)(recoveredValue8);
      int recoveredValue12 = (int)(0);
      looprecoveredValue13: while (true) {
         int recoveredValue14 = ((com.spire.presentation.packages.sprcxe)(this)).spr_u2031_;
         if (recoveredValue12 >= recoveredValue14) {
            return;
         } else {
            long[] recoveredValue15 = ((com.spire.presentation.packages.sprcxe)(this)).spr_u201D_;
            long recoveredValue16 = recoveredValue15[recoveredValue9];
            int[] recoveredValue17 = ((com.spire.presentation.packages.sprhgf)(arg0)).spr_u201D_;
            int recoveredValue18 = recoveredValue17[recoveredValue11];
            long recoveredValue19 = (long)(recoveredValue18);
            long recoveredValue20 = (recoveredValue19 << recoveredValue10);
            long recoveredValue21 = (recoveredValue16 | recoveredValue20);
            int recoveredValue22 = recoveredValue10 + (12);
            recoveredValue15[recoveredValue9] = recoveredValue21;
            if (recoveredValue22 < 60) {
               int recoveredValue23 = recoveredValue11 + (1);
               int recoveredValue24 = (int)(recoveredValue9);
               int recoveredValue25 = (int)(recoveredValue22);
               int recoveredValue26 = (int)(recoveredValue23);
               int recoveredValue27 = (int)(recoveredValue23);
               recoveredValue9 = recoveredValue24;
               recoveredValue10 = recoveredValue25;
               recoveredValue11 = recoveredValue26;
               recoveredValue12 = recoveredValue27;
               continue looprecoveredValue13;
            } else {
               int recoveredValue28 = recoveredValue9 + (1);
               int recoveredValue29 = 0;
               int recoveredValue30 = recoveredValue11 + (1);
               int recoveredValue31 = (int)(recoveredValue28);
               int recoveredValue32 = (int)(recoveredValue29);
               int recoveredValue33 = (int)(recoveredValue30);
               int recoveredValue34 = (int)(recoveredValue30);
               recoveredValue9 = recoveredValue31;
               recoveredValue10 = recoveredValue32;
               recoveredValue11 = recoveredValue33;
               recoveredValue12 = recoveredValue34;
               continue looprecoveredValue13;
            }
         }
      }
   }
}
