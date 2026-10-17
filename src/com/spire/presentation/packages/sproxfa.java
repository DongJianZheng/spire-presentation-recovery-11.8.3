package com.spire.presentation.packages;

import java.awt.color.ColorSpace;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.ComponentColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.WritableRaster;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.Iterator;
import javax.imageio.ImageIO;
import javax.imageio.ImageReader;
import javax.imageio.stream.ImageInputStream;
import java.awt.Point;
import java.awt.image.DataBuffer;
import java.awt.image.DataBufferByte;
import java.awt.image.DataBufferInt;
import java.awt.image.DataBufferUShort;
import java.awt.image.DirectColorModel;
import java.util.Hashtable;

public final class sproxfa {
   private int spr_u2122_ = 0;
   public BufferedImage spr_u2021_;
   public static final int spr_u2022_ = 0;
   public static final int spr_u00AE_ = 14;
   public static final int spr_u00A9_ = 2;
   public static final int spr_u2019_ = 3;
   public static final int spr_u00B6_ = 544106839;
   public static final int spr_u201C_ = 1;
   public int spr_u2018_;
   public static final int spr_u2020_ = 4;
   public byte[] spr_u2026_;
   public static final int spr_u203C_ = 5;
   public static final int spr_u201D_ = 1111970419;
   public static final boolean spr_u2031_ = false;

   public int spr_u2042__u2046__uFEFF__u2014_/* $VF was: spr⁂⁆﻿— */() {
      if (this.spr_u2026_ == null) {
         return 0;
      }

      int i = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(this.spr_u2026_, 10);
      return this.spr_u2018_ - i + 14;
   }

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return this.spr_u2026_ == null ? 0 : this.spr_u2018_;
   }

   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      if (this.spr_u2026_ == null) {
         return i;
      }

      System.arraycopy(this.spr_u2026_, 14, abyte, i, this.spr_u2018_);
      return i + this.spr_u2018_;
   }

   public int spr_u2502__u2020__uFEFF__u2014_/* $VF was: spr│†﻿— */() {
      return this.spr_u2026_ == null ? 0 : this.spr_u2018_;
   }

   public int spr_u2030__u2046__uFEFF__u2014_(byte[] arg0, int arg1, int arg2) throws com.spire.presentation.packages.sprrofa {
      int recoveredValue0 = arg1;
      int recoveredValue1 = (arg2 - arg1);
      if (!(recoveredValue1 >= 16)) {
         ((com.spire.presentation.packages.sproxfa)(this)).spr_u2021_ = null;
         ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_ = 0;
         return (int)(0);
      }
      int recoveredValue2 = arg1 + (2);
      int recoveredValue3 = com.spire.presentation.packages.sprjsfa.spr_u2516__u2020__uFEFF__u2014_((byte[])(arg0), (int)(arg1));
      int recoveredValue4 = recoveredValue3;
      int recoveredValue5 = recoveredValue2 + (2);
      int recoveredValue6 = com.spire.presentation.packages.sprjsfa.spr_u2516__u2020__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue2));
      int recoveredValue7 = recoveredValue6;
      int recoveredValue8 = recoveredValue5 + (2);
      int recoveredValue9 = com.spire.presentation.packages.sprjsfa.spr_u2516__u2020__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue5));
      int recoveredValue10 = recoveredValue9;
      int recoveredValue11 = recoveredValue8 + (2);
      int recoveredValue12 = com.spire.presentation.packages.sprjsfa.spr_u2516__u2020__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue8));
      int recoveredValue13 = recoveredValue12;
      if (!(recoveredValue10 == 1)) {
         com.spire.presentation.packages.sprrofa recoveredValue17 = new com.spire.presentation.packages.sprrofa((java.lang.String)((com.spire.presentation.packages.spraie.spr_u2156__u201C_((java.lang.String)(("\u000f)848{8>+?#5-{(2>6++d"))))));
         throw recoveredValue17;
      }
      int recoveredValue18 = (recoveredValue13 * recoveredValue4);
      int recoveredValue19 = (recoveredValue18 + 15);
      int recoveredValue20 = (recoveredValue19 / 16);
      int recoveredValue21 = (recoveredValue20 * 2);
      int recoveredValue22 = recoveredValue21;
      java.awt.image.BufferedImage recoveredValue24 = new java.awt.image.BufferedImage((int)(recoveredValue4), (int)(recoveredValue7), (int)(5));
      java.awt.image.BufferedImage recoveredValue25 = recoveredValue24;
      switch (recoveredValue13) {
         case 1: case 2: case 4: {
         int recoveredValue26 = (int)(recoveredValue11);
         int recoveredValue27 = (int)(8);
         looprecoveredValue28: while (true) {
            if (0 != 0) {
               int recoveredValue29 = (int)(recoveredValue26);
               int recoveredValue30 = (int)(recoveredValue27);
               recoveredValue26 = recoveredValue29;
               recoveredValue27 = recoveredValue30;
               continue looprecoveredValue28;
            } else {
               int recoveredValue31 = (recoveredValue27 / recoveredValue13);
               int recoveredValue32 = recoveredValue31;
               int recoveredValue33 = (1 << recoveredValue13);
               int recoveredValue34 = recoveredValue33;
               int[] recoveredValue35 = new int[recoveredValue33];
               int[] recoveredValue36 = recoveredValue35;
               int recoveredValue37 = 0;
               int recoveredValue38 = (int)(recoveredValue37);
               int recoveredValue39 = (int)(0);
               looprecoveredValue40: while (true) {
                  if (recoveredValue39 >= recoveredValue34) {
                     int recoveredValue41 = (8 - recoveredValue13);
                     int recoveredValue42 = recoveredValue41;
                     int recoveredValue43 = 0;
                     int recoveredValue44 = (int)(recoveredValue26);
                     int recoveredValue45 = (int)(recoveredValue43);
                     int recoveredValue46 = (int)(0);
                     looprecoveredValue47: while (true) {
                        if (recoveredValue46 >= recoveredValue7) {
                           ((com.spire.presentation.packages.sproxfa)(this)).spr_u2021_ = recoveredValue25;
                           int recoveredValue48 = (recoveredValue44 - recoveredValue0);
                           ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_ = recoveredValue48;
                           int recoveredValue49 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
                           byte[] recoveredValue50 = new byte[recoveredValue49];
                           ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_ = recoveredValue50;
                           int recoveredValue51 = 0;
                           int recoveredValue52 = (int)(recoveredValue0);
                           int recoveredValue53 = (int)(recoveredValue51);
                           int recoveredValue54 = (int)(0);
                           looprecoveredValue55: while (true) {
                              byte[] recoveredValue56 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                              int recoveredValue57 = recoveredValue56.length;
                              if (recoveredValue54 >= recoveredValue57) {
                                 int recoveredValue58 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
                                 return (int)(recoveredValue58);
                              } else {
                                 byte[] recoveredValue59 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                 byte recoveredValue60 = arg0[recoveredValue52];
                                 int recoveredValue61 = recoveredValue52 + (1);
                                 int recoveredValue62 = recoveredValue53 + (1);
                                 recoveredValue59[recoveredValue53] = recoveredValue60;
                                 int recoveredValue63 = (int)(recoveredValue61);
                                 int recoveredValue64 = (int)(recoveredValue62);
                                 int recoveredValue65 = (int)(recoveredValue62);
                                 recoveredValue52 = recoveredValue63;
                                 recoveredValue53 = recoveredValue64;
                                 recoveredValue54 = recoveredValue65;
                                 continue looprecoveredValue55;
                              }
                           }
                        } else {
                           int recoveredValue66 = 0;
                           int recoveredValue67 = recoveredValue44;
                           int recoveredValue68 = 0;
                           int recoveredValue69 = 0;
                           int recoveredValue70 = (int)(recoveredValue66);
                           int recoveredValue71 = (int)(recoveredValue67);
                           int recoveredValue72 = (int)(recoveredValue68);
                           int recoveredValue73 = (int)(recoveredValue69);
                           int recoveredValue74 = (int)(0);
                           looprecoveredValue75: while (true) {
                              if (recoveredValue74 >= recoveredValue4) {
                                 int recoveredValue76 = recoveredValue45 + (1);
                                 int recoveredValue77 = (recoveredValue44 + recoveredValue22);
                                 int recoveredValue78 = recoveredValue77;
                                 int recoveredValue79 = (int)(recoveredValue78);
                                 int recoveredValue80 = (int)(recoveredValue76);
                                 int recoveredValue81 = (int)(recoveredValue76);
                                 recoveredValue44 = recoveredValue79;
                                 recoveredValue45 = recoveredValue80;
                                 recoveredValue46 = recoveredValue81;
                                 continue looprecoveredValue47;
                              } else {
                                 if (recoveredValue70 != 0) {
                                    int recoveredValue82 = (recoveredValue72 >> recoveredValue42);
                                    int recoveredValue83 = recoveredValue36[recoveredValue82];
                                    ((java.awt.image.BufferedImage)(recoveredValue25)).setRGB((int)(recoveredValue73), (int)(recoveredValue45), (int)(recoveredValue83));
                                    int recoveredValue84 = recoveredValue70 + (-1);
                                    int recoveredValue85 = (recoveredValue72 << recoveredValue13);
                                    byte recoveredValue86 = (byte)(recoveredValue85);
                                    byte recoveredValue87 = recoveredValue86;
                                    int recoveredValue88 = recoveredValue73 + (1);
                                    int recoveredValue89 = (int)(recoveredValue84);
                                    int recoveredValue90 = (int)(recoveredValue71);
                                    int recoveredValue91 = (int)(recoveredValue87);
                                    int recoveredValue92 = (int)(recoveredValue88);
                                    int recoveredValue93 = (int)(recoveredValue88);
                                    recoveredValue70 = recoveredValue89;
                                    recoveredValue71 = recoveredValue90;
                                    recoveredValue72 = recoveredValue91;
                                    recoveredValue73 = recoveredValue92;
                                    recoveredValue74 = recoveredValue93;
                                    continue looprecoveredValue75;
                                 } else {
                                    int recoveredValue94 = recoveredValue32;
                                    byte recoveredValue95 = arg0[recoveredValue71];
                                    byte recoveredValue96 = recoveredValue95;
                                    int recoveredValue97 = recoveredValue71 + (1);
                                    int recoveredValue98 = (recoveredValue96 >> recoveredValue42);
                                    int recoveredValue99 = recoveredValue36[recoveredValue98];
                                    ((java.awt.image.BufferedImage)(recoveredValue25)).setRGB((int)(recoveredValue73), (int)(recoveredValue45), (int)(recoveredValue99));
                                    int recoveredValue100 = recoveredValue94 + (-1);
                                    int recoveredValue101 = (recoveredValue96 << recoveredValue13);
                                    byte recoveredValue102 = (byte)(recoveredValue101);
                                    byte recoveredValue103 = recoveredValue102;
                                    int recoveredValue104 = recoveredValue73 + (1);
                                    int recoveredValue105 = (int)(recoveredValue100);
                                    int recoveredValue106 = (int)(recoveredValue97);
                                    int recoveredValue107 = (int)(recoveredValue103);
                                    int recoveredValue108 = (int)(recoveredValue104);
                                    int recoveredValue109 = (int)(recoveredValue104);
                                    recoveredValue70 = recoveredValue105;
                                    recoveredValue71 = recoveredValue106;
                                    recoveredValue72 = recoveredValue107;
                                    recoveredValue73 = recoveredValue108;
                                    recoveredValue74 = recoveredValue109;
                                    continue looprecoveredValue75;
                                 }
                              }
                           }
                        }
                     }
                  } else {
                     double recoveredValue110 = (double)(recoveredValue38);
                     double recoveredValue111 = (255.0D * recoveredValue110);
                     double recoveredValue112 = (double)(recoveredValue34);
                     double recoveredValue113 = (recoveredValue111 / recoveredValue112);
                     double recoveredValue114 = (recoveredValue113 + 0.5D);
                     int recoveredValue115 = (int)(recoveredValue114);
                     int recoveredValue116 = recoveredValue115;
                     int recoveredValue117 = (recoveredValue116 << 8);
                     int recoveredValue118 = (recoveredValue116 | recoveredValue117);
                     int recoveredValue119 = (recoveredValue116 << 16);
                     int recoveredValue120 = (recoveredValue118 | recoveredValue119);
                     int recoveredValue121 = recoveredValue38 + (1);
                     recoveredValue36[recoveredValue38] = recoveredValue120;
                     int recoveredValue122 = (int)(recoveredValue121);
                     int recoveredValue123 = (int)(recoveredValue121);
                     recoveredValue38 = recoveredValue122;
                     recoveredValue39 = recoveredValue123;
                     continue looprecoveredValue40;
                  }
               }
            }
         }
         }
         case 8: {
         int recoveredValue124 = 0;
         int recoveredValue125 = (int)(recoveredValue11);
         int recoveredValue126 = (int)(recoveredValue124);
         int recoveredValue127 = (int)(0);
         looprecoveredValue128: while (true) {
            if (recoveredValue127 >= recoveredValue7) {
               ((com.spire.presentation.packages.sproxfa)(this)).spr_u2021_ = recoveredValue25;
               int recoveredValue129 = (recoveredValue125 - recoveredValue0);
               ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_ = recoveredValue129;
               int recoveredValue130 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
               byte[] recoveredValue131 = new byte[recoveredValue130];
               ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_ = recoveredValue131;
               int recoveredValue132 = 0;
               int recoveredValue133 = (int)(recoveredValue0);
               int recoveredValue134 = (int)(recoveredValue132);
               int recoveredValue135 = (int)(0);
               looprecoveredValue136: while (true) {
                  byte[] recoveredValue137 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                  int recoveredValue138 = recoveredValue137.length;
                  if (recoveredValue135 >= recoveredValue138) {
                     int recoveredValue139 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
                     return (int)(recoveredValue139);
                  } else {
                     byte[] recoveredValue140 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                     byte recoveredValue141 = arg0[recoveredValue133];
                     int recoveredValue142 = recoveredValue133 + (1);
                     int recoveredValue143 = recoveredValue134 + (1);
                     recoveredValue140[recoveredValue134] = recoveredValue141;
                     int recoveredValue144 = (int)(recoveredValue142);
                     int recoveredValue145 = (int)(recoveredValue143);
                     int recoveredValue146 = (int)(recoveredValue143);
                     recoveredValue133 = recoveredValue144;
                     recoveredValue134 = recoveredValue145;
                     recoveredValue135 = recoveredValue146;
                     continue looprecoveredValue136;
                  }
               }
            } else {
               int recoveredValue147 = recoveredValue125;
               int recoveredValue148 = 0;
               int recoveredValue149 = (int)(recoveredValue147);
               int recoveredValue150 = (int)(recoveredValue148);
               int recoveredValue151 = (int)(0);
               looprecoveredValue152: while (true) {
                  if (recoveredValue151 >= recoveredValue4) {
                     int recoveredValue153 = recoveredValue126 + (1);
                     int recoveredValue154 = (recoveredValue125 + recoveredValue22);
                     int recoveredValue155 = recoveredValue154;
                     int recoveredValue156 = (int)(recoveredValue155);
                     int recoveredValue157 = (int)(recoveredValue153);
                     int recoveredValue158 = (int)(recoveredValue153);
                     recoveredValue125 = recoveredValue156;
                     recoveredValue126 = recoveredValue157;
                     recoveredValue127 = recoveredValue158;
                     continue looprecoveredValue128;
                  } else {
                     byte recoveredValue159 = arg0[recoveredValue149];
                     byte recoveredValue160 = recoveredValue159;
                     int recoveredValue161 = (recoveredValue160 << 8);
                     int recoveredValue162 = (recoveredValue160 | recoveredValue161);
                     int recoveredValue163 = recoveredValue150 + (1);
                     int recoveredValue164 = (recoveredValue160 << 16);
                     int recoveredValue165 = (recoveredValue162 | recoveredValue164);
                     ((java.awt.image.BufferedImage)(recoveredValue25)).setRGB((int)(recoveredValue150), (int)(recoveredValue126), (int)(recoveredValue165));
                     int recoveredValue166 = recoveredValue149 + (1);
                     int recoveredValue167 = (int)(recoveredValue166);
                     int recoveredValue168 = (int)(recoveredValue163);
                     int recoveredValue169 = (int)(recoveredValue163);
                     recoveredValue149 = recoveredValue167;
                     recoveredValue150 = recoveredValue168;
                     recoveredValue151 = recoveredValue169;
                     continue looprecoveredValue152;
                  }
               }
            }
         }
         }
         case 16: {
         int recoveredValue170 = 0;
         int recoveredValue171 = (int)(recoveredValue11);
         int recoveredValue172 = (int)(recoveredValue170);
         int recoveredValue173 = (int)(0);
         looprecoveredValue174: while (true) {
            if (recoveredValue173 >= recoveredValue7) {
               ((com.spire.presentation.packages.sproxfa)(this)).spr_u2021_ = recoveredValue25;
               int recoveredValue175 = (recoveredValue171 - recoveredValue0);
               ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_ = recoveredValue175;
               int recoveredValue176 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
               byte[] recoveredValue177 = new byte[recoveredValue176];
               ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_ = recoveredValue177;
               int recoveredValue178 = 0;
               int recoveredValue179 = (int)(recoveredValue0);
               int recoveredValue180 = (int)(recoveredValue178);
               int recoveredValue181 = (int)(0);
               looprecoveredValue182: while (true) {
                  byte[] recoveredValue183 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                  int recoveredValue184 = recoveredValue183.length;
                  if (recoveredValue181 >= recoveredValue184) {
                     int recoveredValue185 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
                     return (int)(recoveredValue185);
                  } else {
                     byte[] recoveredValue186 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                     byte recoveredValue187 = arg0[recoveredValue179];
                     int recoveredValue188 = recoveredValue179 + (1);
                     int recoveredValue189 = recoveredValue180 + (1);
                     recoveredValue186[recoveredValue180] = recoveredValue187;
                     int recoveredValue190 = (int)(recoveredValue188);
                     int recoveredValue191 = (int)(recoveredValue189);
                     int recoveredValue192 = (int)(recoveredValue189);
                     recoveredValue179 = recoveredValue190;
                     recoveredValue180 = recoveredValue191;
                     recoveredValue181 = recoveredValue192;
                     continue looprecoveredValue182;
                  }
               }
            } else {
               int recoveredValue193 = recoveredValue171;
               int recoveredValue194 = 0;
               int recoveredValue195 = (int)(recoveredValue193);
               int recoveredValue196 = (int)(recoveredValue194);
               int recoveredValue197 = (int)(0);
               looprecoveredValue198: while (true) {
                  if (recoveredValue197 >= recoveredValue4) {
                     int recoveredValue199 = recoveredValue172 + (1);
                     int recoveredValue200 = (recoveredValue171 + recoveredValue22);
                     int recoveredValue201 = recoveredValue200;
                     int recoveredValue202 = (int)(recoveredValue201);
                     int recoveredValue203 = (int)(recoveredValue199);
                     int recoveredValue204 = (int)(recoveredValue199);
                     recoveredValue171 = recoveredValue202;
                     recoveredValue172 = recoveredValue203;
                     recoveredValue173 = recoveredValue204;
                     continue looprecoveredValue174;
                  } else {
                     short recoveredValue205 = com.spire.presentation.packages.sprjsfa.spr_u2531__u2020__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue195));
                     short recoveredValue206 = recoveredValue205;
                     int recoveredValue207 = (recoveredValue205 & 31);
                     double recoveredValue208 = (double)(recoveredValue207);
                     double recoveredValue209 = (recoveredValue208 / 31.0D);
                     double recoveredValue210 = (recoveredValue209 * 255.0D);
                     double recoveredValue211 = (recoveredValue210 + 0.5D);
                     int recoveredValue212 = (int)(recoveredValue211);
                     int recoveredValue213 = recoveredValue212;
                     int recoveredValue214 = (recoveredValue206 >> 5);
                     int recoveredValue215 = recoveredValue214;
                     int recoveredValue216 = (recoveredValue214 & 31);
                     double recoveredValue217 = (double)(recoveredValue216);
                     double recoveredValue218 = (recoveredValue217 / 31.0D);
                     double recoveredValue219 = (recoveredValue218 * 255.0D);
                     double recoveredValue220 = (recoveredValue219 + 0.5D);
                     int recoveredValue221 = (int)(recoveredValue220);
                     int recoveredValue222 = recoveredValue221;
                     int recoveredValue223 = (recoveredValue215 >> 5);
                     int recoveredValue224 = recoveredValue223;
                     int recoveredValue225 = (recoveredValue223 & 31);
                     double recoveredValue226 = (double)(recoveredValue225);
                     double recoveredValue227 = (recoveredValue226 / 31.0D);
                     double recoveredValue228 = (recoveredValue227 * 255.0D);
                     double recoveredValue229 = (recoveredValue228 + 0.5D);
                     int recoveredValue230 = (int)(recoveredValue229);
                     int recoveredValue231 = recoveredValue230;
                     int recoveredValue232 = (recoveredValue222 << 8);
                     int recoveredValue233 = (recoveredValue213 | recoveredValue232);
                     int recoveredValue234 = recoveredValue196 + (1);
                     int recoveredValue235 = (recoveredValue231 << 16);
                     int recoveredValue236 = (recoveredValue233 | recoveredValue235);
                     ((java.awt.image.BufferedImage)(recoveredValue25)).setRGB((int)(recoveredValue196), (int)(recoveredValue172), (int)(recoveredValue236));
                     int recoveredValue237 = recoveredValue195 + (2);
                     int recoveredValue238 = (int)(recoveredValue237);
                     int recoveredValue239 = (int)(recoveredValue234);
                     int recoveredValue240 = (int)(recoveredValue234);
                     recoveredValue195 = recoveredValue238;
                     recoveredValue196 = recoveredValue239;
                     recoveredValue197 = recoveredValue240;
                     continue looprecoveredValue198;
                  }
               }
            }
         }
         }
         case 24: case 32: {
         int recoveredValue241 = (recoveredValue13 / 8);
         int recoveredValue242 = recoveredValue241;
         int recoveredValue243 = 0;
         int recoveredValue244 = (int)(recoveredValue11);
         int recoveredValue245 = (int)(recoveredValue243);
         int recoveredValue246 = (int)(0);
         looprecoveredValue247: while (true) {
            if (recoveredValue246 >= recoveredValue7) {
               ((com.spire.presentation.packages.sproxfa)(this)).spr_u2021_ = recoveredValue25;
               int recoveredValue248 = (recoveredValue244 - recoveredValue0);
               ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_ = recoveredValue248;
               int recoveredValue249 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
               byte[] recoveredValue250 = new byte[recoveredValue249];
               ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_ = recoveredValue250;
               int recoveredValue251 = 0;
               int recoveredValue252 = (int)(recoveredValue0);
               int recoveredValue253 = (int)(recoveredValue251);
               int recoveredValue254 = (int)(0);
               looprecoveredValue255: while (true) {
                  byte[] recoveredValue256 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                  int recoveredValue257 = recoveredValue256.length;
                  if (recoveredValue254 >= recoveredValue257) {
                     int recoveredValue258 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
                     return (int)(recoveredValue258);
                  } else {
                     byte[] recoveredValue259 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                     byte recoveredValue260 = arg0[recoveredValue252];
                     int recoveredValue261 = recoveredValue252 + (1);
                     int recoveredValue262 = recoveredValue253 + (1);
                     recoveredValue259[recoveredValue253] = recoveredValue260;
                     int recoveredValue263 = (int)(recoveredValue261);
                     int recoveredValue264 = (int)(recoveredValue262);
                     int recoveredValue265 = (int)(recoveredValue262);
                     recoveredValue252 = recoveredValue263;
                     recoveredValue253 = recoveredValue264;
                     recoveredValue254 = recoveredValue265;
                     continue looprecoveredValue255;
                  }
               }
            } else {
               int recoveredValue266 = recoveredValue244;
               int recoveredValue267 = 0;
               int recoveredValue268 = (int)(recoveredValue244);
               int recoveredValue269 = (int)(recoveredValue266);
               int recoveredValue270 = (int)(recoveredValue267);
               int recoveredValue271 = (int)(0);
               looprecoveredValue272: while (true) {
                  if (recoveredValue271 >= recoveredValue4) {
                     int recoveredValue273 = recoveredValue245 + (1);
                     int recoveredValue274 = (recoveredValue268 + recoveredValue22);
                     int recoveredValue275 = recoveredValue274;
                     int recoveredValue276 = (int)(recoveredValue275);
                     int recoveredValue277 = (int)(recoveredValue273);
                     int recoveredValue278 = (int)(recoveredValue273);
                     recoveredValue244 = recoveredValue276;
                     recoveredValue245 = recoveredValue277;
                     recoveredValue246 = recoveredValue278;
                     continue looprecoveredValue247;
                  } else {
                     int recoveredValue279 = com.spire.presentation.packages.sprjsfa.spr_u3004__u2021__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue268));
                     int recoveredValue280 = (recoveredValue279 & 16777215);
                     ((java.awt.image.BufferedImage)(recoveredValue25)).setRGB((int)(recoveredValue270), (int)(recoveredValue245), (int)(recoveredValue280));
                     int recoveredValue281 = recoveredValue270 + (1);
                     int recoveredValue282 = (recoveredValue268 + recoveredValue242);
                     int recoveredValue283 = recoveredValue282;
                     int recoveredValue284 = recoveredValue269 + (2);
                     int recoveredValue285 = (int)(recoveredValue283);
                     int recoveredValue286 = (int)(recoveredValue284);
                     int recoveredValue287 = (int)(recoveredValue281);
                     int recoveredValue288 = (int)(recoveredValue281);
                     recoveredValue268 = recoveredValue285;
                     recoveredValue269 = recoveredValue286;
                     recoveredValue270 = recoveredValue287;
                     recoveredValue271 = recoveredValue288;
                     continue looprecoveredValue272;
                  }
               }
            }
         }
         }
         default: {
         com.spire.presentation.packages.sprrofa recoveredValue292 = new com.spire.presentation.packages.sprrofa((java.lang.String)((com.spire.presentation.packages.sprdmo.spr_u2156__u201C_((java.lang.String)(("x\u0005O\u0018OWO\u0012\\\u0013T\u0019ZW_\u001eI\u001a\\\u0007\u0007WH\u0019V\u0019R\u0000SWM\u001eE\u0012QW[\u0018O\u001a\\\u0003\u0013"))))));
         throw recoveredValue292;
         }
      }
   }

   @Override
   public int hashCode() {
      if (this.spr_u2122_ == 0) {
         int i = 0;

         int j;
         for (int k = j = 0; k < this.spr_u2018_; k = j) {
            i = i * 31 + this.spr_u2026_[j++];
         }

         this.spr_u2122_ = i;
      }

      return this.spr_u2122_;
   }

   public int spr_u2447__u2046__uFEFF__u2014_(byte[] arg0, int arg1, int arg2, int arg3, int arg4) throws java.io.IOException {
      int recoveredValue0 = (arg3 + arg4);
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (recoveredValue1 - arg1);
      ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_ = recoveredValue2;
      int recoveredValue3 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
      if (!(recoveredValue3 >= 40)) {
         ((com.spire.presentation.packages.sproxfa)(this)).spr_u2021_ = null;
         ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_ = 0;
         return (int)(arg1);
      }
      int recoveredValue4 = (arg1 + 14);
      int recoveredValue5 = com.spire.presentation.packages.sprjsfa.spr_u2516__u2020__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue4));
      int recoveredValue6 = recoveredValue5;
      int recoveredValue7 = com.spire.presentation.packages.sprjsfa.spr_u3004__u2021__uFEFF__u2014_((byte[])(arg0), (int)(arg1));
      int recoveredValue8 = recoveredValue7;
      int recoveredValue9 = 0;
      int recoveredValue10 = (arg1 + 16);
      int recoveredValue11 = com.spire.presentation.packages.sprjsfa.spr_u3004__u2021__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue10));
      int recoveredValue12 = recoveredValue11;
      int recoveredValue37;
      joinrecoveredValue13: {
if (recoveredValue6 >= 15) {
         int recoveredValue19;
         joinrecoveredValue14: {
   if (recoveredValue8 != 40) {
            recoveredValue19 = (int)(recoveredValue9);
            break joinrecoveredValue14;
         } else {
            if (recoveredValue12 != 3) {
               recoveredValue19 = (int)(recoveredValue9);
               break joinrecoveredValue14;
            } else {
               int recoveredValue17 = 12;
               recoveredValue19 = (int)(recoveredValue17);
               break joinrecoveredValue14;
            }
         }
         }
         recoveredValue37 = (int)(recoveredValue19);
         break joinrecoveredValue13;
      } else {
         int recoveredValue21 = (arg1 + 32);
         int recoveredValue22 = com.spire.presentation.packages.sprjsfa.spr_u3004__u2021__uFEFF__u2014_((byte[])(arg0), (int)(recoveredValue21));
         int recoveredValue23 = recoveredValue22;
         int recoveredValue33;
         joinrecoveredValue24: {
   if (recoveredValue22 == 0) {
            int recoveredValue25 = (1 << recoveredValue6);
            int recoveredValue26 = recoveredValue25;
            recoveredValue33 = (int)(recoveredValue26);
            break joinrecoveredValue24;
         } else {
            int recoveredValue28 = (1 << recoveredValue6);
            if (recoveredValue23 <= recoveredValue28) {
               recoveredValue33 = (int)(recoveredValue23);
               break joinrecoveredValue24;
            } else {
               int recoveredValue30 = (1 << recoveredValue6);
               int recoveredValue31 = recoveredValue30;
               recoveredValue33 = (int)(recoveredValue31);
               break joinrecoveredValue24;
            }
         }
         }
         int recoveredValue34 = (recoveredValue33 * 4);
         int recoveredValue35 = recoveredValue34;
         recoveredValue37 = (int)(recoveredValue35);
         break joinrecoveredValue13;
      }
      }
      int recoveredValue38 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
      int recoveredValue39 = (recoveredValue38 - recoveredValue8);
      int recoveredValue40 = (recoveredValue39 - arg4);
      joinrecoveredValue41: {
if (recoveredValue40 >= recoveredValue37) {
         
         break joinrecoveredValue41;
      } else {
         int recoveredValue43 = (recoveredValue8 + arg4);
         int recoveredValue44 = (recoveredValue43 + recoveredValue37);
         ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_ = recoveredValue44;
         
         break joinrecoveredValue41;
      }
      }
      int recoveredValue46 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
      int recoveredValue47 = (14 + recoveredValue46);
      int recoveredValue48 = recoveredValue47;
      int recoveredValue49 = (recoveredValue47 % 4);
      int recoveredValue57;
      joinrecoveredValue50: {
if (recoveredValue49 == 0) {
         recoveredValue57 = (int)(recoveredValue48);
         break joinrecoveredValue50;
      } else {
         int recoveredValue52 = (recoveredValue48 / 4);
         int recoveredValue53 = (recoveredValue52 + 1);
         int recoveredValue54 = (recoveredValue53 * 4);
         int recoveredValue55 = recoveredValue54;
         recoveredValue57 = (int)(recoveredValue55);
         break joinrecoveredValue50;
      }
      }
      byte[] recoveredValue58 = new byte[recoveredValue57];
      ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_ = recoveredValue58;
      int recoveredValue59 = 0;
      int recoveredValue60 = (int)(recoveredValue59);
      int recoveredValue61 = (int)(0);
      looprecoveredValue62: while (true) {
         if (recoveredValue61 >= recoveredValue8) {
            joinrecoveredValue63: {
      if (recoveredValue12 == 3) {
               
               break joinrecoveredValue63;
            } else {
               byte[] recoveredValue65 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
               int recoveredValue66 = (recoveredValue37 / 4);
               com.spire.presentation.packages.sprjsfa.spr_u2588__u2021__uFEFF__u2014_((byte[])(recoveredValue65), (int)(46), (int)(recoveredValue66));
               
               break joinrecoveredValue63;
            }
            }
            int recoveredValue68 = (arg2 - recoveredValue8);
            int recoveredValue69 = recoveredValue68;
            if (recoveredValue68 >= recoveredValue37) {
               int recoveredValue70 = recoveredValue37;
               int recoveredValue71 = (arg1 + recoveredValue8);
               int recoveredValue72 = recoveredValue71;
               int recoveredValue73 = (14 + recoveredValue8);
               int recoveredValue74 = recoveredValue73;
               int recoveredValue75 = 0;
               int recoveredValue76 = (int)(recoveredValue75);
               int recoveredValue77 = (int)(0);
               looprecoveredValue78: while (true) {
                  if (recoveredValue77 >= recoveredValue70) {
                     int recoveredValue79 = (14 + recoveredValue8);
                     int recoveredValue80 = (recoveredValue79 + recoveredValue37);
                     int recoveredValue81 = recoveredValue80;
                     int recoveredValue82 = 0;
                     int recoveredValue83 = (int)(recoveredValue82);
                     int recoveredValue84 = (int)(0);
                     looprecoveredValue85: while (true) {
                        if (recoveredValue84 >= arg4) {
                           int recoveredValue86 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
                           int recoveredValue87 = (recoveredValue86 + 14);
                           int recoveredValue88 = recoveredValue87;
                           int recoveredValue89 = (int)(recoveredValue88);
                           int recoveredValue90 = (int)(recoveredValue87);
                           looprecoveredValue91: while (true) {
                              if (recoveredValue90 >= recoveredValue57) {
                                 byte[] recoveredValue92 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                 recoveredValue92[0] = (byte)(66);
                                 byte[] recoveredValue93 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                 recoveredValue93[1] = (byte)(77);
                                 byte[] recoveredValue94 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                 byte[] recoveredValue95 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                 int recoveredValue96 = recoveredValue95.length;
                                 com.spire.presentation.packages.sprjsfa.spr_u2588__u2021__uFEFF__u2014_((byte[])(recoveredValue94), (int)(2), (int)(recoveredValue96));
                                 byte[] recoveredValue97 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                 com.spire.presentation.packages.sprjsfa.spr_u2588__u2021__uFEFF__u2014_((byte[])(recoveredValue97), (int)(6), (int)(0));
                                 byte[] recoveredValue98 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                 com.spire.presentation.packages.sprjsfa.spr_u2588__u2021__uFEFF__u2014_((byte[])(recoveredValue98), (int)(10), (int)(recoveredValue81));
                                 tryExitrecoveredValue99: {
                           try {
                                    java.io.ByteArrayInputStream recoveredValue102 = new java.io.ByteArrayInputStream((byte[])((((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_)));
                                    java.awt.image.BufferedImage recoveredValue103 = javax.imageio.ImageIO.read((java.io.InputStream)(recoveredValue102));
                                    ((com.spire.presentation.packages.sproxfa)(this)).spr_u2021_ = recoveredValue103;
                                    
                                    break tryExitrecoveredValue99;
                                 } catch (java.lang.Exception recoveredValue105) {
                                    java.awt.image.BufferedImage recoveredValue106 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2021_;
                                    joinrecoveredValue107: {
                              if (recoveredValue106 != null) {
                                       
                                       break joinrecoveredValue107;
                                    } else {
                                       byte[] recoveredValue109 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                       java.awt.image.BufferedImage recoveredValue110 = com.spire.presentation.packages.sproxfa.spr_u2505__u2046__uFEFF__u2014_((byte[])(recoveredValue109));
                                       ((com.spire.presentation.packages.sproxfa)(this)).spr_u2021_ = recoveredValue110;
                                       
                                       break joinrecoveredValue107;
                                    }
                                    }
                                    int recoveredValue112 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
                                    int recoveredValue113 = (arg1 + recoveredValue112);
                                    return (int)(recoveredValue113);
                                 }
                                 }
                                 java.awt.image.BufferedImage recoveredValue114 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2021_;
                                 joinrecoveredValue115: {
                           if (recoveredValue114 != null) {
                                    
                                    break joinrecoveredValue115;
                                 } else {
                                    byte[] recoveredValue117 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                    java.awt.image.BufferedImage recoveredValue118 = com.spire.presentation.packages.sproxfa.spr_u2505__u2046__uFEFF__u2014_((byte[])(recoveredValue117));
                                    ((com.spire.presentation.packages.sproxfa)(this)).spr_u2021_ = recoveredValue118;
                                    
                                    break joinrecoveredValue115;
                                 }
                                 }
                                 int recoveredValue120 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
                                 int recoveredValue121 = (arg1 + recoveredValue120);
                                 return (int)(recoveredValue121);
                              } else {
                                 byte[] recoveredValue122 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                 int recoveredValue123 = recoveredValue89 + (1);
                                 recoveredValue122[recoveredValue89] = (byte)(0);
                                 int recoveredValue124 = (int)(recoveredValue123);
                                 int recoveredValue125 = (int)(recoveredValue123);
                                 recoveredValue89 = recoveredValue124;
                                 recoveredValue90 = recoveredValue125;
                                 continue looprecoveredValue91;
                              }
                           }
                        } else {
                           byte[] recoveredValue126 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                           int recoveredValue127 = (recoveredValue81 + recoveredValue83);
                           int recoveredValue128 = (arg3 + recoveredValue83);
                           byte recoveredValue129 = arg0[recoveredValue128];
                           int recoveredValue130 = recoveredValue83 + (1);
                           recoveredValue126[recoveredValue127] = recoveredValue129;
                           int recoveredValue131 = (int)(recoveredValue130);
                           int recoveredValue132 = (int)(recoveredValue130);
                           recoveredValue83 = recoveredValue131;
                           recoveredValue84 = recoveredValue132;
                           continue looprecoveredValue85;
                        }
                     }
                  } else {
                     byte[] recoveredValue133 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                     int recoveredValue134 = (recoveredValue74 + recoveredValue76);
                     int recoveredValue135 = (recoveredValue72 + recoveredValue76);
                     byte recoveredValue136 = arg0[recoveredValue135];
                     int recoveredValue137 = recoveredValue76 + (1);
                     recoveredValue133[recoveredValue134] = recoveredValue136;
                     int recoveredValue138 = (int)(recoveredValue137);
                     int recoveredValue139 = (int)(recoveredValue137);
                     recoveredValue76 = recoveredValue138;
                     recoveredValue77 = recoveredValue139;
                     continue looprecoveredValue78;
                  }
               }
            } else {
               int recoveredValue140 = 0;
               int recoveredValue141 = (int)(recoveredValue140);
               int recoveredValue142 = (int)(0);
               looprecoveredValue143: while (true) {
                  if (recoveredValue142 >= recoveredValue37) {
                     int recoveredValue144 = (arg1 + recoveredValue8);
                     int recoveredValue145 = recoveredValue144;
                     int recoveredValue146 = (14 + recoveredValue8);
                     int recoveredValue147 = recoveredValue146;
                     int recoveredValue148 = 0;
                     int recoveredValue149 = (int)(recoveredValue148);
                     int recoveredValue150 = (int)(0);
                     looprecoveredValue151: while (true) {
                        if (recoveredValue150 >= recoveredValue69) {
                           int recoveredValue152 = (14 + recoveredValue8);
                           int recoveredValue153 = (recoveredValue152 + recoveredValue37);
                           int recoveredValue154 = recoveredValue153;
                           int recoveredValue155 = 0;
                           int recoveredValue156 = (int)(recoveredValue155);
                           int recoveredValue157 = (int)(0);
                           looprecoveredValue158: while (true) {
                              if (recoveredValue157 >= arg4) {
                                 int recoveredValue159 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
                                 int recoveredValue160 = (recoveredValue159 + 14);
                                 int recoveredValue161 = recoveredValue160;
                                 int recoveredValue162 = (int)(recoveredValue161);
                                 int recoveredValue163 = (int)(recoveredValue160);
                                 looprecoveredValue164: while (true) {
                                    if (recoveredValue163 >= recoveredValue57) {
                                       byte[] recoveredValue165 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                       recoveredValue165[0] = (byte)(66);
                                       byte[] recoveredValue166 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                       recoveredValue166[1] = (byte)(77);
                                       byte[] recoveredValue167 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                       byte[] recoveredValue168 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                       int recoveredValue169 = recoveredValue168.length;
                                       com.spire.presentation.packages.sprjsfa.spr_u2588__u2021__uFEFF__u2014_((byte[])(recoveredValue167), (int)(2), (int)(recoveredValue169));
                                       byte[] recoveredValue170 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                       com.spire.presentation.packages.sprjsfa.spr_u2588__u2021__uFEFF__u2014_((byte[])(recoveredValue170), (int)(6), (int)(0));
                                       byte[] recoveredValue171 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                       com.spire.presentation.packages.sprjsfa.spr_u2588__u2021__uFEFF__u2014_((byte[])(recoveredValue171), (int)(10), (int)(recoveredValue154));
                                       tryExitrecoveredValue172: {
                                 try {
                                          java.io.ByteArrayInputStream recoveredValue175 = new java.io.ByteArrayInputStream((byte[])((((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_)));
                                          java.awt.image.BufferedImage recoveredValue176 = javax.imageio.ImageIO.read((java.io.InputStream)(recoveredValue175));
                                          ((com.spire.presentation.packages.sproxfa)(this)).spr_u2021_ = recoveredValue176;
                                          
                                          break tryExitrecoveredValue172;
                                       } catch (java.lang.Exception recoveredValue178) {
                                          java.awt.image.BufferedImage recoveredValue179 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2021_;
                                          joinrecoveredValue180: {
                                    if (recoveredValue179 != null) {
                                             
                                             break joinrecoveredValue180;
                                          } else {
                                             byte[] recoveredValue182 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                             java.awt.image.BufferedImage recoveredValue183 = com.spire.presentation.packages.sproxfa.spr_u2505__u2046__uFEFF__u2014_((byte[])(recoveredValue182));
                                             ((com.spire.presentation.packages.sproxfa)(this)).spr_u2021_ = recoveredValue183;
                                             
                                             break joinrecoveredValue180;
                                          }
                                          }
                                          int recoveredValue185 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
                                          int recoveredValue186 = (arg1 + recoveredValue185);
                                          return (int)(recoveredValue186);
                                       }
                                       }
                                       java.awt.image.BufferedImage recoveredValue187 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2021_;
                                       joinrecoveredValue188: {
                                 if (recoveredValue187 != null) {
                                          
                                          break joinrecoveredValue188;
                                       } else {
                                          byte[] recoveredValue190 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                          java.awt.image.BufferedImage recoveredValue191 = com.spire.presentation.packages.sproxfa.spr_u2505__u2046__uFEFF__u2014_((byte[])(recoveredValue190));
                                          ((com.spire.presentation.packages.sproxfa)(this)).spr_u2021_ = recoveredValue191;
                                          
                                          break joinrecoveredValue188;
                                       }
                                       }
                                       int recoveredValue193 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2018_;
                                       int recoveredValue194 = (arg1 + recoveredValue193);
                                       return (int)(recoveredValue194);
                                    } else {
                                       byte[] recoveredValue195 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                       int recoveredValue196 = recoveredValue162 + (1);
                                       recoveredValue195[recoveredValue162] = (byte)(0);
                                       int recoveredValue197 = (int)(recoveredValue196);
                                       int recoveredValue198 = (int)(recoveredValue196);
                                       recoveredValue162 = recoveredValue197;
                                       recoveredValue163 = recoveredValue198;
                                       continue looprecoveredValue164;
                                    }
                                 }
                              } else {
                                 byte[] recoveredValue199 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                                 int recoveredValue200 = (recoveredValue154 + recoveredValue156);
                                 int recoveredValue201 = (arg3 + recoveredValue156);
                                 byte recoveredValue202 = arg0[recoveredValue201];
                                 int recoveredValue203 = recoveredValue156 + (1);
                                 recoveredValue199[recoveredValue200] = recoveredValue202;
                                 int recoveredValue204 = (int)(recoveredValue203);
                                 int recoveredValue205 = (int)(recoveredValue203);
                                 recoveredValue156 = recoveredValue204;
                                 recoveredValue157 = recoveredValue205;
                                 continue looprecoveredValue158;
                              }
                           }
                        } else {
                           byte[] recoveredValue206 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                           int recoveredValue207 = (recoveredValue147 + recoveredValue149);
                           int recoveredValue208 = (recoveredValue145 + recoveredValue149);
                           byte recoveredValue209 = arg0[recoveredValue208];
                           int recoveredValue210 = recoveredValue149 + (1);
                           recoveredValue206[recoveredValue207] = recoveredValue209;
                           int recoveredValue211 = (int)(recoveredValue210);
                           int recoveredValue212 = (int)(recoveredValue210);
                           recoveredValue149 = recoveredValue211;
                           recoveredValue150 = recoveredValue212;
                           continue looprecoveredValue151;
                        }
                     }
                  } else {
                     int recoveredValue213 = (255 * recoveredValue141);
                     int recoveredValue214 = (recoveredValue37 - 4);
                     int recoveredValue215 = (recoveredValue213 / recoveredValue214);
                     byte recoveredValue216 = (byte)(recoveredValue215);
                     byte recoveredValue217 = recoveredValue216;
                     int recoveredValue218 = (14 + arg2);
                     int recoveredValue219 = (recoveredValue218 + recoveredValue141);
                     int recoveredValue220 = recoveredValue219;
                     byte[] recoveredValue221 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                     recoveredValue221[recoveredValue220] = recoveredValue217;
                     byte[] recoveredValue222 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                     int recoveredValue223 = (recoveredValue220 + 1);
                     recoveredValue222[recoveredValue223] = recoveredValue217;
                     byte[] recoveredValue224 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                     int recoveredValue225 = (recoveredValue220 + 2);
                     recoveredValue224[recoveredValue225] = recoveredValue217;
                     byte[] recoveredValue226 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
                     int recoveredValue227 = (recoveredValue220 + 3);
                     int recoveredValue228 = recoveredValue141 + (4);
                     recoveredValue226[recoveredValue227] = (byte)(0);
                     int recoveredValue229 = (int)(recoveredValue228);
                     int recoveredValue230 = (int)(recoveredValue228);
                     recoveredValue141 = recoveredValue229;
                     recoveredValue142 = recoveredValue230;
                     continue looprecoveredValue143;
                  }
               }
            }
         } else {
            byte[] recoveredValue231 = ((com.spire.presentation.packages.sproxfa)(this)).spr_u2026_;
            int recoveredValue232 = (14 + recoveredValue60);
            int recoveredValue233 = (arg1 + recoveredValue60);
            byte recoveredValue234 = arg0[recoveredValue233];
            int recoveredValue235 = recoveredValue60 + (1);
            recoveredValue231[recoveredValue232] = recoveredValue234;
            int recoveredValue236 = (int)(recoveredValue235);
            int recoveredValue237 = (int)(recoveredValue235);
            recoveredValue60 = recoveredValue236;
            recoveredValue61 = recoveredValue237;
            continue looprecoveredValue62;
         }
      }
   }

   @Override
   public boolean equals(Object object) {
      if (object != null && object instanceof sproxfa) {
         sproxfa sproxfa = (sproxfa)object;
         if (this.spr_u2018_ != sproxfa.spr_u2018_) {
            return false;
         }

         int i;
         for (int j = i = 0; j < this.spr_u2018_; j = ++i) {
            if (this.spr_u2026_[i] != sproxfa.spr_u2026_[i]) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public sproxfa(byte[] abyte) {
      this.spr_u2026_ = abyte;

      sproxfa sproxfa;
      label18: {
         try {
            this.spr_u2021_ = ImageIO.read(new ByteArrayInputStream(this.spr_u2026_));
         } catch (Exception exception) {
            sproxfa = this;
            break label18;
         }

         sproxfa = this;
      }

      if (sproxfa.spr_u2021_ == null) {
         this.spr_u2021_ = spr_u2505__u2046__uFEFF__u2014_/* $VF was: spr┅⁆﻿— */(this.spr_u2026_);
      }
   }

   public void spr_u25A5__u2020__uFEFF__u2014_/* $VF was: spr▥†﻿— */(byte[] abyte, int i, int j, boolean k) throws IOException {
      this.spr_u2018_ = j;
      if (this.spr_u2018_ < 40) {
         this.spr_u2021_ = null;
         this.spr_u2018_ = 0;
      } else {
         int l;
         if ((l = 14 + this.spr_u2018_) % 4 != 0) {
            l = (l / 4 + 2) * 4;
         }

         byte[] abyte1 = new byte[l];
         boolean flag = true;
         this.spr_u2026_ = abyte1;

         int i1;
         for (int i2 = i1 = 0; i2 < this.spr_u2018_; i2 = i1) {
            int l1 = 14 + i1;
            byte b0 = abyte[i + i1];
            i1++;
            this.spr_u2026_[l1] = b0;
         }

         for (int k1 = i1 = this.spr_u2018_ + 14; k1 < l; k1 = i1) {
            this.spr_u2026_[i1++] = 0;
         }

         this.spr_u2026_[0] = 66;
         this.spr_u2026_[1] = 77;
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(this.spr_u2026_, 2, 14 + this.spr_u2018_);
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(this.spr_u2026_, 6, 0);
         i1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
         short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 14);
         int j1;
         if ((j1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i + 32)) == 0) {
            j1 = 1 << short1;
         }

         if (k && short1 > 8 || short1 > 16) {
            j1 = 0;
         }

         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(this.spr_u2026_, 10, 14 + i1 + j1 * (k ? 2 : 4));

         sproxfa sproxfa;
         label45: {
            try {
               this.spr_u2021_ = ImageIO.read(new ByteArrayInputStream(this.spr_u2026_));
            } catch (Exception exception) {
               sproxfa = this;
               break label45;
            }

            sproxfa = this;
         }

         if (sproxfa.spr_u2021_ == null) {
            this.spr_u2021_ = spr_u2505__u2046__uFEFF__u2014_/* $VF was: spr┅⁆﻿— */(this.spr_u2026_);
         }
      }
   }

   public static BufferedImage spr_u2102__u2020__uFEFF__u2014_/* $VF was: sprℂ†﻿— */(byte[] abyte, int[] aint) {
      BufferedImage bufferedimage = null;
      ColorModel colormodel = null;
      int i = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, 10);
      byte b0 = 14;
      int j = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, 14);
      int i1 = 0;
      int j1 = 0;
      int k1 = 0;
      int l1 = 0;
      int i2 = 0;
      int j2 = 0;
      boolean flag = false;
      int k;
      int l;
      short short1;
      int l5;
      if (j == 12) {
         k = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, b0 + 4);
         l = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, b0 + 6);
         short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, b0 + 10);
         i1 = 0;
         j1 = 0;
         l5 = l;
      } else {
         k = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, b0 + 4);
         l = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, b0 + 8);
         short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, b0 + 14);
         i1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, b0 + 16);
         j1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, b0 + 32);
         if (j > 40 || i1 == 3) {
            k1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, b0 + 40);
            l1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, b0 + 44);
            i2 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, b0 + 48);
            if (j > 52) {
               j2 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, b0 + 52);
            }
         }

         l5 = l;
      }

      int k2 = Math.abs(l5);
      if (aint != null) {
         aint[0] = i1;
      }

      ColorModel colormodel1;
      switch (i1) {
         case 0:

            int i4 = (k * short1 + 31) / 32 * 4;
            if (short1 == 1) {
               byte b1 = 2;
               byte[] abyte4 = new byte[2 * 3 + 3];
               byte b2 = 1;
               byte[] abyte2 = abyte4;
               int j4 = 0;

               int k4;
               for (int j5 = k4 = 0; j5 < 3; j5 = k4) {
                  int l4 = b0 + j + k4 * 4;
                  abyte2[j4++] = abyte[l4 + 2];
                  abyte2[j4++] = abyte[l4 + 1];
                  int k5 = j4++;
                  b2 = abyte[l4];
                  k4++;
                  abyte2[k5] = b2;
               }

               colormodel1 = colormodel = new IndexColorModel(short1, b1, abyte2, 0, false);
               bufferedimage = spr_u2013__u2046__uFEFF__u2014_/* $VF was: spr–⁆﻿— */(colormodel1, k, k2, abyte, i, short1, i4);
               break;
            } else if (short1 > 8) {
               if (short1 == 16) {
                  return spr_uFE34__u2046__uFEFF__u2014_/* $VF was: spr︴⁆﻿— */(spr_u2515__u2046__uFEFF__u2014_/* $VF was: spr┕⁆﻿— */(k, l, abyte, i, short1, 31744, 992, 31, j2, i4));
               }

               if (short1 != 24) {
                  return spr_uFE34__u2046__uFEFF__u2014_/* $VF was: spr︴⁆﻿— */(spr_u2515__u2046__uFEFF__u2014_/* $VF was: spr┕⁆﻿— */(k, k2, abyte, i, short1, 255, 65280, 16711680, 0, i4));
               }

               colormodel1 = colormodel = new ComponentColorModel(ColorSpace.getInstance(1000), false, false, 1, 0);
               break;
            } else {
               int i3;
               byte[] abyte3 = new byte[(i3 = (i - b0 - j) / 4) * 3 + 3];
               byte b3 = 1;
               byte[] abyte1 = abyte3;
               int j3 = 0;

               int k3;
               for (int i5 = k3 = 0; i5 < i3; i5 = k3) {
                  int l3 = b0 + j + k3 * 4;
                  abyte1[j3++] = abyte[l3 + 2];
                  abyte1[j3++] = abyte[l3 + 1];
                  int i6 = j3++;
                  b3 = abyte[l3];
                  k3++;
                  abyte1[i6] = b3;
               }

               if (short1 > 0 && i3 > 0 && k > 0) {
                  bufferedimage = spr_u2013__u2046__uFEFF__u2014_/* $VF was: spr–⁆﻿— */(colormodel = new IndexColorModel(short1, i3, abyte1, 0, false), k, k2, abyte, i, short1, i4);
               }
            }
         case 1:
         case 2:
         default:
            colormodel1 = colormodel;
            break;
         case 3:
            int l2 = (k * short1 * 4 + 31) / 32;
            return spr_uFE34__u2046__uFEFF__u2014_/* $VF was: spr︴⁆﻿— */(spr_u2515__u2046__uFEFF__u2014_/* $VF was: spr┕⁆﻿— */(k, k2, abyte, i, short1, k1, l1, i2, j2, l2));
         case 4:
         case 5:
            try {
               return ImageIO.read(new ByteArrayInputStream(abyte, i, abyte.length - i));
            } catch (IOException ioexception) {
               return bufferedimage;
            }
      }

      if (colormodel1 != null && colormodel instanceof IndexColorModel) {
         bufferedimage = spr_uFE34__u2046__uFEFF__u2014_/* $VF was: spr︴⁆﻿— */(bufferedimage);
      }

      return bufferedimage;
   }

   public int spr_u257A__u2046__uFEFF__u2014_/* $VF was: spr╺⁆﻿— */(byte[] abyte, int i, int j) throws sprrofa {
      int k = i;
      if (j - i < 16) {
         this.spr_u2021_ = null;
         this.spr_u2018_ = 0;
         this.spr_u2026_ = null;
         return 0;
      }

      int j2 = i + 2;
      short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i = j2 + 2;
      short short2 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, j2);
      int k2 = i + 2;
      short short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i = k2 + 2;
      int l = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k2);
      i++;
      byte b0;
      l = ((b0 = abyte[i]) * short2 + 15) / 16 * 2;
      int i1 = (b0 * short2 + 31) / 32 * 4;
      int j1 = 0;
      if (b0 < 16) {
         j1 = 2 << b0;
      }

      int k1 = 54 + j1 * 4;
      int l1 = i1 * short3;
      byte[] abyte1 = new byte[k1 + l1];
      boolean flag = true;
      this.spr_u2026_ = abyte1;
      this.spr_u2018_ = this.spr_u2026_.length - 14;
      int i3 = 0;
      this.spr_u25A8__u2046__uFEFF__u2014_/* $VF was: spr▨⁆﻿— */(k1);
      this.spr_u258C__u2020__uFEFF__u2014_/* $VF was: spr▌†﻿— */(40, b0, 0, l1, 0, 0);

      for (int i2 = 0; i3 < this.spr_u2021_.getHeight(); i3 = i2) {
         int j3 = i + l * i2;
         int l2 = i1 * i2;
         i2++;
         System.arraycopy(abyte, j3, this.spr_u2026_, k1 + l2, l);
      }

      label29: {
         try {
            this.spr_u2021_ = ImageIO.read(new ByteArrayInputStream(this.spr_u2026_));
         } catch (Exception exception) {
            break label29;
         }

      }

      if (this.spr_u2021_ == null) {
         this.spr_u2021_ = spr_u2505__u2046__uFEFF__u2014_/* $VF was: spr┅⁆﻿— */(this.spr_u2026_);
      }

      return i + l * short3 - k;
   }

   public int spr_u257F__u2046__uFEFF__u2014_/* $VF was: spr╿⁆﻿— */(byte[] abyte, int i) {
      int j1 = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)0);
      i = j1 + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j1, (short)this.spr_u2021_.getWidth());
      int k1 = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u2021_.getHeight());
      short short1;
      int j = ((short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(this.spr_u2026_, 28)) * this.spr_u2021_.getWidth() + 15) / 16 * 2;
      i = k1 + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k1, (short)j);
      int j2 = ++i;
      byte b0 = (byte)short1;
      i++;
      abyte[j2] = b0;
      int k = (short1 * this.spr_u2021_.getWidth() + 31) / 32 * 4;
      int l = this.spr_u258A__u2046__uFEFF__u2014_/* $VF was: spr▊⁆﻿— */() + 14;

      int i1;
      for (int l1 = i1 = 0; l1 < this.spr_u2021_.getHeight(); l1 = i1) {
         int i2 = l + k * i1;
         int k2 = j * i1;
         i1++;
         System.arraycopy(this.spr_u2026_, i2, abyte, i + k2, j);
      }

      return i;
   }

   public sproxfa(byte[] abyte, int[] aint) throws sprrofa {
      try {
         ImageInputStream imageinputstream;
         Iterator iterator = ImageIO.getImageReaders(imageinputstream = ImageIO.createImageInputStream(new ByteArrayInputStream(abyte)));
         boolean flag = false;
         if (iterator.hasNext()) {
            ImageReader imagereader;
            ImageReader imagereader1 = imagereader = (ImageReader)iterator.next();
            String s = imagereader1.getFormatName();
            imagereader1.setInput(imageinputstream);
            this.spr_u2021_ = imagereader.read(0);
            if (s.equalsIgnoreCase(spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u0016\u001a"))) {
               flag = true;
               this.spr_u2026_ = abyte;
               this.spr_u2018_ = this.spr_u2026_.length - 14;
            } else if (s.equalsIgnoreCase(sprdmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("m9z"))
               || s.equalsIgnoreCase(spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001a\u001e\r"))
               || s.equalsIgnoreCase(sprdmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("w'z"))) {
               int i = !s.equalsIgnoreCase(spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001a\u001e\r"))
                     && !s.equalsIgnoreCase(sprdmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("w'z"))
                  ? 5
                  : 4;
               if (aint != null) {
                  aint[0] = i;
               }

               byte b0 = 54;
               byte[] abyte1 = new byte[b0 + abyte.length];
               boolean flag4 = true;
               this.spr_u2026_ = abyte1;
               this.spr_u25A8__u2046__uFEFF__u2014_/* $VF was: spr▨⁆﻿— */(b0);
               this.spr_u258C__u2020__uFEFF__u2014_/* $VF was: spr▌†﻿— */(40, 0, i, abyte.length, 0, 0);
               int j = 0;
               int k = b0;

               for (int l = j; l < abyte.length; l = j) {
                  byte b1 = abyte[j];
                  j++;
                  this.spr_u2026_[k] = b1;
                  k++;
               }

               this.spr_u2018_ = this.spr_u2026_.length - 14;
            }
         } else {
            int[] aint2 = new int[1];
            boolean flag3 = true;
            int[] aint1 = aint2;
            this.spr_u2021_ = spr_u2102__u2020__uFEFF__u2014_/* $VF was: sprℂ†﻿— */(abyte, aint1);
            if (this.spr_u2021_ != null && aint1[0] != 4 && aint1[0] != 5) {
               boolean flag2 = true;
            } else {
               boolean flag1 = false;
            }

            this.spr_u2026_ = abyte;
            this.spr_u2018_ = this.spr_u2026_.length - 14;
         }
      } catch (IOException ioexception) {
         throw new sprrofa(spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018+5m/j)/:.{#6+</"));
      }
   }

   public sproxfa(BufferedImage bufferedimage, boolean i, int[] aint) throws sprrofa {
      this.spr_u2021_ = bufferedimage;
      ColorModel colormodel = bufferedimage.getColorModel();
      int j = 0;
      byte b0 = 0;
      int k = 0;
      int l = 0;
      if (colormodel.hasAlpha()) {
         if (colormodel instanceof IndexColorModel && ((IndexColorModel)colormodel).getPixelSize() <= 8) {
            IndexColorModel indexcolormodel;
            if ((k = (indexcolormodel = (IndexColorModel)colormodel).getPixelSize()) > 2) {
               if (k <= 4) {
                  k = 4;
               } else {
                  k = 8;
               }
            }

            int k4 = 1 << k;
            int l4;
            l = (l4 = (bufferedimage.getWidth() * k + 31) / 32 * 4) * bufferedimage.getHeight();
            int k1 = 54 + k4 * 4;
            byte[] abyte12 = new byte[k1 + l];
            boolean flag5 = true;
            this.spr_u2026_ = abyte12;
            this.spr_u25A8__u2046__uFEFF__u2014_/* $VF was: spr▨⁆﻿— */(k1);
            this.spr_u258C__u2020__uFEFF__u2014_/* $VF was: spr▌†﻿— */(40, 0, b0, l, 0, 0);
            int l1 = 0;
            int i2 = 54;

            for (int k9 = l1; k9 < k4; k9 = l1) {
               byte[] abyte11 = this.spr_u2026_;
               int l15 = i2;
               int i15 = indexcolormodel.getBlue(l1);
               i2++;
               abyte11[l15] = (byte)i15;
               byte[] abyte10 = this.spr_u2026_;
               int k13 = i2;
               l15 = indexcolormodel.getGreen(l1);
               i2++;
               abyte10[k13] = (byte)l15;
               byte[] abyte3 = this.spr_u2026_;
               int k12 = i2;
               int l13 = indexcolormodel.getRed(l1);
               i2++;
               abyte3[k12] = (byte)l13;
               byte[] abyte1 = this.spr_u2026_;
               int l11 = i2;
               int l12 = indexcolormodel.getAlpha(l1);
               i2++;
               byte b9 = (byte)l12;
               l1++;
               abyte1[l11] = b9;
            }

            WritableRaster writableraster = bufferedimage.getRaster();
            i2 = 8 / k;
            int j2 = bufferedimage.getWidth();
            int k2 = bufferedimage.getHeight();
            j = 54 + k4 * 4;

            int l2;
            for (int l9 = l2 = 0; l9 < k2; l9 = ++l2) {
               int i3 = 0;
               int j3 = j + l4 * l2;
               byte b2 = 0;

               int k3;
               for (int i10 = k3 = 0; i10 < j2; i10 = k3) {
                  int l3 = writableraster.getSample(k3, l2, 0);
                  if (i3 >= 8) {
                     this.spr_u2026_[j3++] = b2;
                     b2 = 0;
                     i3 = 0;
                  }

                  b2 = (byte)(b2 | l3 << i3);
                  k3++;
                  i3 += k;
               }

               if (i3 > 0) {
                  this.spr_u2026_[j3] = b2;
               }
            }
         } else {
            byte b7 = 32;
            byte b4 = 122;
            l = bufferedimage.getWidth() * bufferedimage.getHeight() * 4;
            byte[] abyte13 = new byte[b4 + l];
            boolean flag6 = true;
            this.spr_u2026_ = abyte13;
            this.spr_u25A8__u2046__uFEFF__u2014_/* $VF was: spr▨⁆﻿— */(b4);
            b0 = 3;
            this.spr_u258C__u2020__uFEFF__u2014_/* $VF was: spr▌†﻿— */(108, b7, b0, l, 0, 0);
            this.spr_u2578__u2046__uFEFF__u2014_/* $VF was: spr╸⁆﻿— */(-16777216, 16711680, 65280, 255);
            byte b1 = b4;

            int i1;
            int j1;
            for (int k15 = i1 = 0; k15 < bufferedimage.getHeight(); k15 = ++i1) {
               for (int j9 = j1 = 0; j9 < bufferedimage.getWidth(); j9 = ++j1) {
                  byte b13 = b1;
                  b1 += 4;
                  sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(this.spr_u2026_, b13, bufferedimage.getRGB(j1, i1));
               }
            }
         }
      } else {
         boolean flag = false;
         boolean flag1 = false;
         if (i) {
            flag = ImageIO.getImageWritersByFormatName(sprdmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("=m2z")).hasNext();
            flag1 = ImageIO.getImageWritersByFormatName(spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u0015\r")).hasNext();
         }

         byte[] abyte;
         byte[] abyte2;
         label206: {
            abyte = null;
            label153:
            if (flag || flag1) {
               try {
                  ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
                  ByteArrayOutputStream bytearrayoutputstream1;
                  if (!flag1 || !(colormodel instanceof IndexColorModel) && flag) {
                     b0 = 4;
                     String s1 = spraie.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u001a\u001e\r");
                     bytearrayoutputstream1 = bytearrayoutputstream;
                     ImageIO.write(bufferedimage, s1, bytearrayoutputstream);
                  } else {
                     b0 = 5;
                     String s = sprdmo.spr_u2156__u201C_/* $VF was: spr⅖“ */("m9z");
                     bytearrayoutputstream1 = bytearrayoutputstream;
                     ImageIO.write(bufferedimage, s, bytearrayoutputstream);
                  }

                  abyte = bytearrayoutputstream1.toByteArray();
                  bytearrayoutputstream.close();
               } catch (IOException ioexception) {
                  break label153;
               }

               abyte2 = abyte;
               break label206;
            }

            abyte2 = abyte;
         }

         if (abyte2 != null) {
            byte b5 = 54;
            byte[] abyte4 = new byte[b5 + abyte.length];
            boolean flag2 = true;
            this.spr_u2026_ = abyte4;
            this.spr_u25A8__u2046__uFEFF__u2014_/* $VF was: spr▨⁆﻿— */(b5);
            this.spr_u258C__u2020__uFEFF__u2014_/* $VF was: spr▌†﻿— */(40, 0, b0, abyte.length, 0, 0);
            int i5 = 0;
            int k5 = b5;

            for (int j10 = i5; j10 < abyte.length; j10 = i5) {
               byte b10 = abyte[i5];
               i5++;
               this.spr_u2026_[k5] = b10;
               k5++;
            }
         } else if (colormodel instanceof IndexColorModel && ((IndexColorModel)colormodel).getPixelSize() <= 8) {
            IndexColorModel indexcolormodel1;
            if ((k = (indexcolormodel1 = (IndexColorModel)colormodel).getPixelSize()) > 2) {
               if (k <= 4) {
                  k = 4;
               } else {
                  k = 8;
               }
            }

            int i6 = 1 << k;
            int k6;
            l = (k6 = (bufferedimage.getWidth() * k + 31) / 32 * 4) * bufferedimage.getHeight();
            int i7 = 54 + i6 * 4;
            byte[] abyte9 = new byte[i7 + l];
            boolean flag4 = true;
            this.spr_u2026_ = abyte9;
            this.spr_u25A8__u2046__uFEFF__u2014_/* $VF was: spr▨⁆﻿— */(i7);
            this.spr_u258C__u2020__uFEFF__u2014_/* $VF was: spr▌†﻿— */(40, k, b0, l, 0, 0);
            int k7 = 0;
            int l7 = 54;

            for (int i11 = k7; i11 < i6; i11 = k7) {
               byte[] abyte7 = this.spr_u2026_;
               int l14 = l7;
               int j15 = indexcolormodel1.getBlue(k7);
               l7++;
               abyte7[l14] = (byte)j15;
               byte[] abyte6 = this.spr_u2026_;
               int j14 = l7;
               l14 = indexcolormodel1.getGreen(k7);
               l7++;
               abyte6[j14] = (byte)l14;
               byte[] abyte5 = this.spr_u2026_;
               int j13 = l7;
               int k14 = indexcolormodel1.getRed(k7);
               l7++;
               abyte5[j13] = (byte)k14;
               int j12 = l7++;
               k7++;
               this.spr_u2026_[j12] = 0;
            }

            WritableRaster writableraster1 = bufferedimage.getRaster();
            l7 = 8 / k;
            int i8 = bufferedimage.getWidth();
            int j8 = bufferedimage.getHeight();
            j = 54 + i6 * 4;

            int k8;
            for (int j11 = k8 = 0; j11 < j8; j11 = ++k8) {
               int l8 = 0;
               int i9 = j + k6 * k8;
               byte b3 = 0;

               int i4;
               for (int k11 = i4 = 0; k11 < i8; k11 = i4) {
                  int j4 = writableraster1.getSample(i4, k8, 0);
                  if (l8 >= 8) {
                     this.spr_u2026_[i9++] = b3;
                     b3 = 0;
                     l8 = 0;
                  }

                  b3 = (byte)(b3 | j4 << l8);
                  i4++;
                  l8 += k;
               }

               if (l8 > 0) {
                  this.spr_u2026_[i9] = b3;
               }
            }
         } else {
            byte b8 = 24;
            byte b6 = 54;
            int j5;
            l = (j5 = (bufferedimage.getWidth() * b8 + 31) / 32 * 4) * bufferedimage.getHeight();
            byte[] abyte8 = new byte[b6 + l];
            boolean flag3 = true;
            this.spr_u2026_ = abyte8;
            this.spr_u25A8__u2046__uFEFF__u2014_/* $VF was: spr▨⁆﻿— */(b6);
            b0 = 0;
            this.spr_u258C__u2020__uFEFF__u2014_/* $VF was: spr▌†﻿— */(40, b8, b0, l, 0, 0);

            int l5;
            for (int k10 = l5 = 0; k10 < bufferedimage.getHeight(); k10 = ++l5) {
               int j6 = b6 + l5 * j5;

               int l6;
               for (int l10 = l6 = 0; l10 < bufferedimage.getWidth(); l10 = l6) {
                  int j7 = bufferedimage.getRGB(l6, l5);
                  int i14 = j6;
                  byte b12 = (byte)j7;
                  j6++;
                  this.spr_u2026_[i14] = b12;
                  int i13 = j6;
                  i14 = j7 >> 8;
                  j6++;
                  this.spr_u2026_[i13] = (byte)i14;
                  int i12 = j6;
                  i13 = j7 >> 16;
                  j6++;
                  byte b11 = (byte)i13;
                  l6++;
                  this.spr_u2026_[i12] = b11;
               }
            }
         }
      }

      if (aint != null) {
         aint[0] = b0;
      }

      this.spr_u2018_ = this.spr_u2026_.length - 14;
   }

   public int spr_u258A__u2046__uFEFF__u2014_/* $VF was: spr▊⁆﻿— */() {
      return this.spr_u2026_ == null ? 0 : sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(this.spr_u2026_, 10) - 14;
   }

   public static BufferedImage spr_u2505__u2046__uFEFF__u2014_/* $VF was: spr┅⁆﻿— */(byte[] abyte) {
      return spr_u2102__u2020__uFEFF__u2014_/* $VF was: sprℂ†﻿— */(abyte, null);
   }

   public int spr_u257D__u2020__uFEFF__u2014_/* $VF was: spr╽†﻿— */() {
      if (this.spr_u2026_ == null) {
         return 0;
      }

      short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(this.spr_u2026_, 28);
      return 10 + (short1 * this.spr_u2021_.getWidth() + 15) / 16 * 2 * this.spr_u2021_.getHeight();
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int i1 = (3 ^ 5) << 4 ^ 2 ^ 5;
      int j1 = 4 << 4 ^ (2 ^ 5) << 1;
      int l1 = s.length();
      char[] achar1 = new char[l1];
      boolean flag = true;
      int j;
      int k1 = j = l1 - 1;
      char[] achar = achar1;
      byte b0 = 3;
      int k = k1;
      int i = i1;

      while (k >= 0) {
         j1 = j;
         int l = s.charAt(j);
         j--;
         achar[j1] = (char)(l ^ i);
         if (j < 0) {
            break;
         }

         l = j--;
         achar[l] = (char)(s.charAt(l) ^ b0);
         k = j;
      }

      return new String(achar);
   }

   public int spr_u233A__u2021__uFEFF__u2014_/* $VF was: spr⌺‡﻿— */(byte[] abyte, int i) {
      if (this.spr_u2026_ == null) {
         return i;
      }

      System.arraycopy(this.spr_u2026_, 14, abyte, i, this.spr_u2018_);
      return i + this.spr_u2018_;
   }

   public sproxfa() {
   }

   private static BufferedImage spr_u2515__u2046__uFEFF__u2014_(int arg0, int arg1, byte[] arg2, int arg3, int arg4, int arg5, int arg6, int arg7, int arg8, int arg9) {
      boolean var10 = arg8 != 0;
      int var11 = Math.abs(arg1);
      Object var12 = null;
      int var13;
      int var14;
      boolean var10000;
      if (arg1 > 0) {
         var13 = arg3 + (var11 - 1) * arg9;
         var14 = -arg9;
         var10000 = var10;
      } else {
         var13 = arg3;
         var14 = arg9;
         var10000 = var10;
      }

      DirectColorModel var15 = var10000 ? new DirectColorModel(arg4, arg5, arg6, arg7, arg8) : new DirectColorModel(arg4, arg5, arg6, arg7);
      int var16 = arg4 / 8;
      DirectColorModel var42;
      if (arg4 <= 8) {
         int var17 = 0;
         byte[] var39 = new byte[arg0 * var11];
         boolean var10002 = true;
         byte[] var18 = var39;

         int var19;
         for(int var40 = var19 = 0; var40 < var11; var40 = var19) {
            int var20 = var13;

            int var21;
            for(int var41 = var21 = 0; var41 < arg0; var41 = var21) {
               var18[var17++] = arg2[var20];
               ++var21;
               var20 += var16;
            }

            ++var19;
            var13 += var14;
         }

         var12 = new DataBufferByte(var18, var18.length);
         var42 = var15;
      } else if (arg4 == 16) {
         int var23 = 0;
         short[] var43 = new short[arg0 * var11];
         short var55 = 1;
         short[] var27 = var43;

         int var30;
         for(int var44 = var30 = 0; var44 < var11; var44 = var30) {
            int var33 = var13;

            int var36;
            for(int var45 = var36 = 0; var45 < arg0; var45 = var36) {
               int var52 = var23;
               var55 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_(arg2, var33);
               ++var23;
               var27[var52] = var55;
               ++var36;
               var33 += var16;
            }

            ++var30;
            var13 += var14;
         }

         var12 = new DataBufferUShort(var27, var27.length);
         var42 = var15;
      } else if (arg4 == 24) {
         int var24 = 0;
         int[] var46 = new int[arg0 * var11];
         boolean var57 = true;
         int[] var28 = var46;

         int var31;
         for(int var47 = var31 = 0; var47 < var11; var47 = var31) {
            int var34 = var13;

            int var37;
            for(int var48 = var37 = 0; var48 < arg0; var48 = var37) {
               var28[var24++] = (arg2[var34 + 2] << 16) + (arg2[var34 + 1] << 8) + arg2[var34];
               ++var37;
               var34 += var16;
            }

            ++var31;
            var13 += var14;
         }

         var12 = new DataBufferInt(var28, var28.length);
         var42 = var15;
      } else {
         if (arg4 != 32) {
            return null;
         }

         int var25 = 0;
         int[] var49 = new int[arg0 * var11];
         int var58 = 1;
         int[] var29 = var49;

         int var32;
         for(int var50 = var32 = 0; var50 < var11; var50 = var32) {
            int var35 = var13;

            int var38;
            for(int var51 = var38 = 0; var51 < arg0; var51 = var38) {
               int var54 = var25;
               var58 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_(arg2, var35);
               ++var25;
               var29[var54] = var58;
               ++var38;
               var35 += var16;
            }

            ++var32;
            var13 += var14;
         }

         var12 = new DataBufferInt(var29, var29.length);
         var42 = var15;
      }

      WritableRaster var26 = WritableRaster.createWritableRaster(((ColorModel)var42).createCompatibleSampleModel(arg0, var11), (DataBuffer)var12, (Point)null);
      return new BufferedImage(var15, var26, false, (Hashtable)null);
   }

   private static BufferedImage spr_uFE34__u2046__uFEFF__u2014_(BufferedImage arg0) {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();

      try {
         ImageIO.write(arg0, "png", var1);
         var1.write(0);
         var1.write(0);
         var1.write(0);
         var1.write(0);
         arg0 = ImageIO.read(new ByteArrayInputStream(var1.toByteArray()));
         var1.close();
         return arg0;
      } catch (IOException var3) {
         return arg0;
      } catch (IndexOutOfBoundsException var4) {
         return arg0;
      }
   }

   private static BufferedImage spr_u2013__u2046__uFEFF__u2014_(ColorModel arg0, int arg1, int arg2, byte[] arg3, int arg4, int arg5, int arg6) {
      int var7 = Math.abs(arg2);
      int var8 = (arg1 * arg5 + 15) / 16 * 2;
      byte[] var10000 = new byte[(var7 * var8 * 4 + 3) / 4];
      byte var10002 = 1;
      byte[] var9 = var10000;
      int var10;
      int var11;
      int var37;
      if (arg2 > 0) {
         var10 = arg4 + (var7 - 1) * arg6;
         if (arg5 <= 8 && var10 + arg6 > arg3.length) {
            var10 -= var10 + arg6 - arg3.length;
         }

         var11 = -arg6;
         var37 = arg5;
      } else {
         var10 = arg4;
         var11 = arg6;
         var37 = arg5;
      }

      if (var37 <= 8) {
         int var12 = 0;
         int var13 = (arg1 * arg5 + 7) / 8;

         int var14;
         for(int var38 = var14 = 0; var38 < var7; var38 = var14) {
            int var15 = var10;

            int var16;
            for(int var39 = var16 = 0; var39 < var13; var39 = var16) {
               int var10001 = var12;
               int var10003 = var15++;
               ++var12;
               var10002 = arg3[var10003];
               ++var16;
               var9[var10001] = var10002;
            }

            ++var14;
            var10 += var11;
         }
      } else if (arg5 == 16) {
         int var17 = 0;

         int var27;
         for(int var40 = var27 = 0; var40 < var7; var40 = var27) {
            int var31 = var10;

            int var34;
            for(int var41 = var34 = 0; var41 < arg1; var41 = var34) {
               var9[var17++] = arg3[var31 + 1];
               int var46 = var17++;
               var10002 = arg3[var31];
               var31 += 2;
               var9[var46] = var10002;
               ++var34;
            }

            ++var27;
            var10 += var11;
         }
      } else if (arg5 == 24) {
         int var19 = 0;

         int var28;
         for(int var42 = var28 = 0; var42 < var7; var42 = var28) {
            int var32 = var10;

            int var35;
            for(int var43 = var35 = 0; var43 < arg1; var43 = var35) {
               var9[var19++] = arg3[var32 + 2];
               var9[var19++] = arg3[var32 + 1];
               int var47 = var19++;
               var10002 = arg3[var32];
               var32 += 3;
               var9[var47] = var10002;
               ++var35;
            }

            ++var28;
            var10 += var11;
         }
      } else if (arg5 == 32) {
         int var22 = 0;

         int var29;
         for(int var44 = var29 = 0; var44 < var7; var44 = var29) {
            int var33 = var10;

            int var36;
            for(int var45 = var36 = 0; var45 < arg1; var45 = var36) {
               var9[var22++] = arg3[var33 + 3];
               var9[var22++] = arg3[var33 + 2];
               var9[var22++] = arg3[var33 + 1];
               int var48 = var22++;
               var10002 = arg3[var33];
               var33 += 4;
               var9[var48] = var10002;
               ++var36;
            }

            ++var29;
            var10 += var11;
         }
      }

      DataBufferByte var26 = new DataBufferByte(var9, var9.length);
      WritableRaster var30 = WritableRaster.createWritableRaster(arg0.createCompatibleSampleModel(arg1, var7), var26, (Point)null);
      return new BufferedImage(arg0, var30, false, (Hashtable)null);
   }

   private void spr_u25A8__u2046__uFEFF__u2014_(int arg0) {
      this.spr_u2026_[0] = 66;
      this.spr_u2026_[1] = 77;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_(this.spr_u2026_, 2, this.spr_u2026_.length);
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_(this.spr_u2026_, 6, 0);
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_(this.spr_u2026_, 10, arg0);
   }

   private void spr_u258C__u2020__uFEFF__u2014_(int arg0, int arg1, int arg2, int arg3, int arg4, int arg5) {
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_(this.spr_u2026_, 14, arg0);
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_(this.spr_u2026_, 18, this.spr_u2021_.getWidth());
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_(this.spr_u2026_, 22, -this.spr_u2021_.getHeight());
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_(this.spr_u2026_, 26, (short)1);
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_(this.spr_u2026_, 28, (short)arg1);
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_(this.spr_u2026_, 30, arg2);
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_(this.spr_u2026_, 34, arg3);
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_(this.spr_u2026_, 38, arg4);
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_(this.spr_u2026_, 42, arg5);
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_(this.spr_u2026_, 46, 0);
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_(this.spr_u2026_, 50, 0);
   }

   private void spr_u2578__u2046__uFEFF__u2014_(int arg0, int arg1, int arg2, int arg3) {
      byte[] recoveredValue0 = this.spr_u2026_;
      com.spire.presentation.packages.sprjsfa.spr_u2588__u2021__uFEFF__u2014_((byte[])(recoveredValue0), (int)(54), (int)(arg1));
      byte[] recoveredValue2 = this.spr_u2026_;
      com.spire.presentation.packages.sprjsfa.spr_u2588__u2021__uFEFF__u2014_((byte[])(recoveredValue2), (int)(58), (int)(arg2));
      byte[] recoveredValue4 = this.spr_u2026_;
      com.spire.presentation.packages.sprjsfa.spr_u2588__u2021__uFEFF__u2014_((byte[])(recoveredValue4), (int)(62), (int)(arg3));
      byte[] recoveredValue6 = this.spr_u2026_;
      com.spire.presentation.packages.sprjsfa.spr_u2588__u2021__uFEFF__u2014_((byte[])(recoveredValue6), (int)(66), (int)(arg0));
      byte[] recoveredValue8 = this.spr_u2026_;
      com.spire.presentation.packages.sprjsfa.spr_u2588__u2021__uFEFF__u2014_((byte[])(recoveredValue8), (int)(70), (int)(544106839));
      byte[] recoveredValue10 = this.spr_u2026_;
      java.util.Arrays.fill((byte[])(recoveredValue10), (int)(74), (int)(108), (byte)((byte)0));
      return;
   }
}
