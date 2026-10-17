package com.spire.presentation.packages;

public class sprmbfa extends sprshfa {
   private final int spr_u2046_;
   public final byte[] spr_u2019_;
   public static final int spr_u00B6_ = 256;
   private int spr_u201D_;

   @Override
   public void spr_u250B__u201C__uFEFF__u2014_/* $VF was: spr┋“﻿— */(byte[] abyte, int i, int j, int k, int l, byte[] abyte1, int i1, int j1) {
      int k1 = k * this.spr_u2018_;
      int l1 = (j + k1 - 1) / 8;
      int i2 = j / 8;
      int j2 = l1 - i2 + 1;
      int k2 = j * this.spr_u201D_ / 8;
      int l2 = ((k1 + j) * this.spr_u201D_ - 1) / 8 - k2 + 1;
      int i3 = j / this.spr_u2046_ % this.spr_u201D_;

      int j3;
      for (int i6 = j3 = 0; i6 < l; i6 = ++j3) {
         int k3 = i + this.spr_u00A9_ * j3;
         int l3 = j3 * j1 + i1;
         int i4 = i3 * 256;
         int j4 = 0;
         int k4 = i3;

         int l4;
         for (int k5 = l4 = 0; k5 < j2; k5 = l4) {
            byte b0 = abyte[k3];
            k3++;
            int i5 = sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(sprrgga.spr_u2023__u2042__uFEFF__u2014_/* $VF was: spr‣⁂﻿— */(this.spr_u201D_, this.spr_u201D_ - k4), l2 - j4);

            int j5;
            for (int l5 = j5 = 0; l5 < i5; l5 = ++j5) {
               byte b1 = this.spr_u2019_[i4 + (b0 & 255)];
               int j6 = l3 + j4;
               j4++;
               i4 += 256;
               abyte1[j6] = b1;
            }

            l4++;
            i4 = 0;
            k4 = 0;
         }
      }
   }

      public sprmbfa(int arg0, int arg1, int arg2, com.spire.presentation.packages.sprvna arg3, com.spire.presentation.packages.sprkmfa arg4, com.spire.presentation.packages.sprcrfa arg5, int arg6, com.spire.presentation.packages.sprvna arg7, com.spire.presentation.packages.sprkmfa arg8, int arg9, com.spire.presentation.packages.sprwaa arg10, int arg11) {
      com.spire.presentation.packages.sprcrfa recoveredValue0 = ((com.spire.presentation.packages.sprcrfa)(arg5)).spr_u215C__u2530_();
      super((int)(arg0), (int)(arg1), (int)(arg2), (com.spire.presentation.packages.sprkmfa)(arg4), (com.spire.presentation.packages.sprcrfa)(recoveredValue0), (com.spire.presentation.packages.sprkmfa)(arg8), (int)(arg6));
      if (!(arg3 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue4 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprbad.spr_u2156__u201C_((java.lang.String)(("/\u001f)\u0002?\u0015\f\u00110\u0015(\u00049"))))));
         throw recoveredValue4;
      }
      if (!(arg7 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue8 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprrio.spr_u2156__u201C_((java.lang.String)(("'$05*/\"5*.-\u0011\"-&57$"))))));
         throw recoveredValue8;
      }
      int recoveredValue9 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
      double recoveredValue10 = (double)(recoveredValue9);
      double recoveredValue11 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(2.0D), (double)(recoveredValue10));
      int recoveredValue12 = (int)(recoveredValue11);
      int recoveredValue13 = recoveredValue12;
      int recoveredValue14 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
      int recoveredValue15 = (8 / recoveredValue14);
      int recoveredValue16 = recoveredValue15;
      int recoveredValue17 = (recoveredValue13 - 1);
      int recoveredValue18 = recoveredValue17;
      int recoveredValue19 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
      double recoveredValue20 = (double)(recoveredValue19);
      double recoveredValue21 = com.spire.presentation.packages.sprrgga.spr_u258C__u2042__uFEFF__u2014_((double)(2.0D), (double)(recoveredValue20));
      int recoveredValue22 = (int)(recoveredValue21);
      int recoveredValue23 = recoveredValue22;
      int recoveredValue24 = (recoveredValue22 - 1);
      int recoveredValue25 = recoveredValue24;
      int recoveredValue26 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
      int recoveredValue27 = (8 / recoveredValue26);
      int recoveredValue28 = recoveredValue27;
      int recoveredValue29 = (recoveredValue16 / recoveredValue28);
      this.spr_u201D_ = recoveredValue29;
      int recoveredValue30 = recoveredValue27;
      int recoveredValue31 = ((com.spire.presentation.packages.sprmbfa)(this)).spr_u201D_;
      int recoveredValue36;
      joinrecoveredValue32: {
if (recoveredValue31 != 0) {
         recoveredValue36 = (int)(recoveredValue30);
         break joinrecoveredValue32;
      } else {
         this.spr_u201D_ = 1;
         int recoveredValue34 = recoveredValue16;
         recoveredValue36 = (int)(recoveredValue34);
         break joinrecoveredValue32;
      }
      }
      int recoveredValue37 = ((com.spire.presentation.packages.sprmbfa)(this)).spr_u201D_;
      int recoveredValue38 = (8 / recoveredValue37);
      this.spr_u2046_ = recoveredValue38;
      int recoveredValue39 = ((com.spire.presentation.packages.sprmbfa)(this)).spr_u201D_;
      int recoveredValue40 = (256 * recoveredValue39);
      byte[] recoveredValue41 = new byte[recoveredValue40];
      this.spr_u2019_ = recoveredValue41;
      if (arg9 != 1) {
         if (arg9 != 0) {
            byte[] recoveredValue42 = com.spire.presentation.packages.sprmbfa.spr_u2578__u201C__uFEFF__u2014_((com.spire.presentation.packages.sprwaa)(arg10), (com.spire.presentation.packages.sprkmfa)(arg4), (com.spire.presentation.packages.sprkmfa)(arg8), (int)(recoveredValue13), (int)(recoveredValue23));
            byte[] recoveredValue43 = recoveredValue42;
            int recoveredValue44 = 0;
            int recoveredValue45 = (int)(recoveredValue44);
            int recoveredValue46 = (int)(0);
            looprecoveredValue47: while (true) {
               if (recoveredValue46 >= 256) {
                  return;
               } else {
                  int recoveredValue48 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
                  int recoveredValue49 = (8 - recoveredValue48);
                  int recoveredValue50 = recoveredValue49;
                  int recoveredValue51 = 0;
                  int recoveredValue52 = 0;
                  int recoveredValue53 = (int)(recoveredValue50);
                  int recoveredValue54 = (int)(recoveredValue51);
                  int recoveredValue55 = (int)(recoveredValue52);
                  int recoveredValue56 = (int)(recoveredValue51);
                  looprecoveredValue57: while (true) {
                     if (recoveredValue56 >= recoveredValue16) {
                        int recoveredValue58 = recoveredValue45 + (1);
                        int recoveredValue59 = (int)(recoveredValue58);
                        int recoveredValue60 = (int)(recoveredValue58);
                        recoveredValue45 = recoveredValue59;
                        recoveredValue46 = recoveredValue60;
                        continue looprecoveredValue47;
                     } else {
                        int recoveredValue61 = 0;
                        int recoveredValue62 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
                        int recoveredValue63 = (8 - recoveredValue62);
                        int recoveredValue64 = recoveredValue63;
                        int recoveredValue65 = 0;
                        int recoveredValue66 = (int)(recoveredValue53);
                        int recoveredValue67 = (int)(recoveredValue61);
                        int recoveredValue68 = (int)(recoveredValue64);
                        int recoveredValue69 = (int)(recoveredValue65);
                        int recoveredValue70 = (int)(0);
                        looprecoveredValue71: while (true) {
                           if (recoveredValue70 >= recoveredValue36) {
                              byte[] recoveredValue72 = ((com.spire.presentation.packages.sprmbfa)(this)).spr_u2019_;
                              int recoveredValue73 = (recoveredValue45 + recoveredValue55);
                              recoveredValue72[recoveredValue73] = (byte)(recoveredValue67);
                              int recoveredValue74 = recoveredValue55 + (256);
                              int recoveredValue75 = (recoveredValue54 + recoveredValue36);
                              int recoveredValue76 = recoveredValue75;
                              int recoveredValue77 = (int)(recoveredValue66);
                              int recoveredValue78 = (int)(recoveredValue76);
                              int recoveredValue79 = (int)(recoveredValue74);
                              int recoveredValue80 = (int)(recoveredValue76);
                              recoveredValue53 = recoveredValue77;
                              recoveredValue54 = recoveredValue78;
                              recoveredValue55 = recoveredValue79;
                              recoveredValue56 = recoveredValue80;
                              continue looprecoveredValue57;
                           } else {
                              int recoveredValue81 = (recoveredValue45 >> recoveredValue66);
                              int recoveredValue82 = (recoveredValue81 & recoveredValue18);
                              int recoveredValue83 = recoveredValue82;
                              byte recoveredValue84 = recoveredValue43[recoveredValue83];
                              int recoveredValue85 = (recoveredValue84 & 255);
                              int recoveredValue86 = recoveredValue85;
                              int recoveredValue87 = (recoveredValue67 & 255);
                              int recoveredValue88 = (recoveredValue86 << recoveredValue68);
                              int recoveredValue89 = (recoveredValue88 & 255);
                              int recoveredValue90 = (recoveredValue87 | recoveredValue89);
                              byte recoveredValue91 = (byte)(recoveredValue90);
                              byte recoveredValue92 = recoveredValue91;
                              int recoveredValue93 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
                              int recoveredValue94 = (recoveredValue66 - recoveredValue93);
                              int recoveredValue95 = recoveredValue94;
                              int recoveredValue96 = recoveredValue69 + (1);
                              int recoveredValue97 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
                              int recoveredValue98 = (recoveredValue68 - recoveredValue97);
                              int recoveredValue99 = recoveredValue98;
                              int recoveredValue100 = (int)(recoveredValue95);
                              int recoveredValue101 = (int)(recoveredValue92);
                              int recoveredValue102 = (int)(recoveredValue99);
                              int recoveredValue103 = (int)(recoveredValue96);
                              int recoveredValue104 = (int)(recoveredValue96);
                              recoveredValue66 = recoveredValue100;
                              recoveredValue67 = recoveredValue101;
                              recoveredValue68 = recoveredValue102;
                              recoveredValue69 = recoveredValue103;
                              recoveredValue70 = recoveredValue104;
                              continue looprecoveredValue71;
                           }
                        }
                     }
                  }
               }
            }
         } else {
            int recoveredValue105 = 0;
            int recoveredValue106 = (int)(recoveredValue105);
            int recoveredValue107 = (int)(0);
            looprecoveredValue108: while (true) {
               if (recoveredValue107 >= 256) {
                  return;
               } else {
                  int recoveredValue109 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
                  int recoveredValue110 = (8 - recoveredValue109);
                  int recoveredValue111 = recoveredValue110;
                  int recoveredValue112 = 0;
                  int recoveredValue113 = 0;
                  int recoveredValue114 = (int)(recoveredValue111);
                  int recoveredValue115 = (int)(recoveredValue112);
                  int recoveredValue116 = (int)(recoveredValue113);
                  int recoveredValue117 = (int)(recoveredValue112);
                  looprecoveredValue118: while (true) {
                     if (recoveredValue117 >= recoveredValue16) {
                        int recoveredValue119 = recoveredValue106 + (1);
                        int recoveredValue120 = (int)(recoveredValue119);
                        int recoveredValue121 = (int)(recoveredValue119);
                        recoveredValue106 = recoveredValue120;
                        recoveredValue107 = recoveredValue121;
                        continue looprecoveredValue108;
                     } else {
                        int recoveredValue122 = 0;
                        int recoveredValue123 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
                        int recoveredValue124 = (8 - recoveredValue123);
                        int recoveredValue125 = recoveredValue124;
                        int recoveredValue126 = 0;
                        int recoveredValue127 = (int)(recoveredValue114);
                        int recoveredValue128 = (int)(recoveredValue122);
                        int recoveredValue129 = (int)(recoveredValue125);
                        int recoveredValue130 = (int)(recoveredValue126);
                        int recoveredValue131 = (int)(0);
                        looprecoveredValue132: while (true) {
                           if (recoveredValue131 >= recoveredValue36) {
                              byte[] recoveredValue133 = ((com.spire.presentation.packages.sprmbfa)(this)).spr_u2019_;
                              int recoveredValue134 = (recoveredValue106 + recoveredValue116);
                              recoveredValue133[recoveredValue134] = (byte)(recoveredValue128);
                              int recoveredValue135 = recoveredValue116 + (256);
                              int recoveredValue136 = (recoveredValue115 + recoveredValue36);
                              int recoveredValue137 = recoveredValue136;
                              int recoveredValue138 = (int)(recoveredValue127);
                              int recoveredValue139 = (int)(recoveredValue137);
                              int recoveredValue140 = (int)(recoveredValue135);
                              int recoveredValue141 = (int)(recoveredValue137);
                              recoveredValue114 = recoveredValue138;
                              recoveredValue115 = recoveredValue139;
                              recoveredValue116 = recoveredValue140;
                              recoveredValue117 = recoveredValue141;
                              continue looprecoveredValue118;
                           } else {
                              int recoveredValue142 = (recoveredValue106 >> recoveredValue127);
                              int recoveredValue143 = (recoveredValue142 & recoveredValue18);
                              int recoveredValue144 = recoveredValue143;
                              int recoveredValue145 = recoveredValue143;
                              int recoveredValue150;
                              joinrecoveredValue146: {
                        if (recoveredValue144 <= recoveredValue25) {
                                 recoveredValue150 = (int)(recoveredValue145);
                                 break joinrecoveredValue146;
                              } else {
                                 int recoveredValue148 = arg11;
                                 recoveredValue150 = (int)(recoveredValue148);
                                 break joinrecoveredValue146;
                              }
                              }
                              int recoveredValue151 = (recoveredValue128 & 255);
                              int recoveredValue152 = (recoveredValue150 << recoveredValue129);
                              int recoveredValue153 = (recoveredValue152 & 255);
                              int recoveredValue154 = (recoveredValue151 | recoveredValue153);
                              byte recoveredValue155 = (byte)(recoveredValue154);
                              byte recoveredValue156 = recoveredValue155;
                              int recoveredValue157 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
                              int recoveredValue158 = (recoveredValue127 - recoveredValue157);
                              int recoveredValue159 = recoveredValue158;
                              int recoveredValue160 = recoveredValue130 + (1);
                              int recoveredValue161 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
                              int recoveredValue162 = (recoveredValue129 - recoveredValue161);
                              int recoveredValue163 = recoveredValue162;
                              int recoveredValue164 = (int)(recoveredValue159);
                              int recoveredValue165 = (int)(recoveredValue156);
                              int recoveredValue166 = (int)(recoveredValue163);
                              int recoveredValue167 = (int)(recoveredValue160);
                              int recoveredValue168 = (int)(recoveredValue160);
                              recoveredValue127 = recoveredValue164;
                              recoveredValue128 = recoveredValue165;
                              recoveredValue129 = recoveredValue166;
                              recoveredValue130 = recoveredValue167;
                              recoveredValue131 = recoveredValue168;
                              continue looprecoveredValue132;
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         int recoveredValue169 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
         com.spire.presentation.packages.sprvna recoveredValue170 = com.spire.presentation.packages.sprmbfa.spr_u258D__u2019__uFEFF__u2014_((com.spire.presentation.packages.sprvna)(arg3), (int)(recoveredValue169));
         int[] recoveredValue171 = ((com.spire.presentation.packages.sprvna)(recoveredValue170)).spr_u2557__u2019_();
         int[] recoveredValue172 = recoveredValue171;
         int recoveredValue173 = 0;
         int recoveredValue174 = (int)(recoveredValue173);
         int recoveredValue175 = (int)(0);
         looprecoveredValue176: while (true) {
            if (recoveredValue175 >= 256) {
               return;
            } else {
               int recoveredValue177 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
               int recoveredValue178 = (8 - recoveredValue177);
               int recoveredValue179 = recoveredValue178;
               int recoveredValue180 = 0;
               int recoveredValue181 = 0;
               int recoveredValue182 = (int)(recoveredValue179);
               int recoveredValue183 = (int)(recoveredValue180);
               int recoveredValue184 = (int)(recoveredValue181);
               int recoveredValue185 = (int)(recoveredValue180);
               looprecoveredValue186: while (true) {
                  if (recoveredValue185 >= recoveredValue16) {
                     int recoveredValue187 = recoveredValue174 + (1);
                     int recoveredValue188 = (int)(recoveredValue187);
                     int recoveredValue189 = (int)(recoveredValue187);
                     recoveredValue174 = recoveredValue188;
                     recoveredValue175 = recoveredValue189;
                     continue looprecoveredValue176;
                  } else {
                     int recoveredValue190 = 0;
                     int recoveredValue191 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
                     int recoveredValue192 = (8 - recoveredValue191);
                     int recoveredValue193 = recoveredValue192;
                     int recoveredValue194 = 0;
                     int recoveredValue195 = (int)(recoveredValue182);
                     int recoveredValue196 = (int)(recoveredValue190);
                     int recoveredValue197 = (int)(recoveredValue193);
                     int recoveredValue198 = (int)(recoveredValue194);
                     int recoveredValue199 = (int)(0);
                     looprecoveredValue200: while (true) {
                        if (recoveredValue199 >= recoveredValue36) {
                           byte[] recoveredValue201 = ((com.spire.presentation.packages.sprmbfa)(this)).spr_u2019_;
                           int recoveredValue202 = (recoveredValue174 + recoveredValue184);
                           recoveredValue201[recoveredValue202] = (byte)(recoveredValue196);
                           int recoveredValue203 = recoveredValue184 + (256);
                           int recoveredValue204 = (recoveredValue183 + recoveredValue36);
                           int recoveredValue205 = recoveredValue204;
                           int recoveredValue206 = (int)(recoveredValue195);
                           int recoveredValue207 = (int)(recoveredValue205);
                           int recoveredValue208 = (int)(recoveredValue203);
                           int recoveredValue209 = (int)(recoveredValue205);
                           recoveredValue182 = recoveredValue206;
                           recoveredValue183 = recoveredValue207;
                           recoveredValue184 = recoveredValue208;
                           recoveredValue185 = recoveredValue209;
                           continue looprecoveredValue186;
                        } else {
                           int recoveredValue210 = (recoveredValue174 >> recoveredValue195);
                           int recoveredValue211 = (recoveredValue210 & recoveredValue18);
                           int recoveredValue212 = recoveredValue211;
                           int recoveredValue213 = recoveredValue172[recoveredValue212];
                           int recoveredValue214 = recoveredValue213;
                           int recoveredValue215 = ((com.spire.presentation.packages.sprvna)(arg7)).spr_u00A9__u2019_((int)(recoveredValue213));
                           int recoveredValue216 = recoveredValue215;
                           int recoveredValue221;
                           joinrecoveredValue217: {
                     if (recoveredValue215 <= recoveredValue25) {
                              recoveredValue221 = (int)(recoveredValue216);
                              break joinrecoveredValue217;
                           } else {
                              int recoveredValue219 = arg11;
                              recoveredValue221 = (int)(recoveredValue219);
                              break joinrecoveredValue217;
                           }
                           }
                           int recoveredValue222 = (recoveredValue196 & 255);
                           int recoveredValue223 = (recoveredValue221 << recoveredValue197);
                           int recoveredValue224 = (recoveredValue223 & 255);
                           int recoveredValue225 = (recoveredValue222 | recoveredValue224);
                           byte recoveredValue226 = (byte)(recoveredValue225);
                           byte recoveredValue227 = recoveredValue226;
                           int recoveredValue228 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2018_;
                           int recoveredValue229 = (recoveredValue195 - recoveredValue228);
                           int recoveredValue230 = recoveredValue229;
                           int recoveredValue231 = recoveredValue198 + (1);
                           int recoveredValue232 = ((com.spire.presentation.packages.sprshfa)(this)).spr_u2020_;
                           int recoveredValue233 = (recoveredValue197 - recoveredValue232);
                           int recoveredValue234 = recoveredValue233;
                           int recoveredValue235 = (int)(recoveredValue230);
                           int recoveredValue236 = (int)(recoveredValue227);
                           int recoveredValue237 = (int)(recoveredValue234);
                           int recoveredValue238 = (int)(recoveredValue231);
                           int recoveredValue239 = (int)(recoveredValue231);
                           recoveredValue195 = recoveredValue235;
                           recoveredValue196 = recoveredValue236;
                           recoveredValue197 = recoveredValue237;
                           recoveredValue198 = recoveredValue238;
                           recoveredValue199 = recoveredValue239;
                           continue looprecoveredValue200;
                        }
                     }
                  }
               }
            }
         }
      }
   }

}
