package com.spire.presentation.packages;

import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.ColorType;
import java.awt.Color;

@sprtea
public class sprmny {
   @sprtea
   public static sprsby spr_u06E9__u258E_/* $VF was: spr۩▎ */(ColorFormat colorformat) {
      sprsby sprsby;
      if (colorformat != null && colorformat.getColorType() != ColorType.NONE) {
         if (colorformat.getColorType() != ColorType.SCHEME || colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */() != 0) {
            return new sprsby(254L, colorformat.getColor());
         }

         long a;
         if ((a = spr_u215D__u258E_/* $VF was: spr⅝▎ */(colorformat.getSchemeColor().getValue())) < 254L) {
            sprsby = new sprsby(a, Color.BLACK);
         } else {
            sprsby = new sprsby(254L, colorformat.getColor());
         }
      } else {
         sprsby = new sprsby(255L, sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(sprmqja.spr_u2031_));
      }

      return sprsby;
   }

   @sprtea
   public static long spr_u215E__u258D_(com.spire.presentation.drawing.ColorFormat arg0, com.spire.presentation.packages.sprjoy arg1) {
      com.spire.presentation.drawing.ColorType recoveredValue0 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColorType();
      com.spire.presentation.drawing.ColorType recoveredValue1 = com.spire.presentation.drawing.ColorType.NONE;
      if (((java.lang.Object)(recoveredValue0)) == ((java.lang.Object)(recoveredValue1))) {
         com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
         int[] recoveredValue2 = com.spire.presentation.packages.sprmoy.spr_u201D_;
         com.spire.presentation.drawing.ColorType recoveredValue3 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColorType();
         int recoveredValue4 = ((com.spire.presentation.drawing.ColorType)(recoveredValue3)).ordinal();
         int recoveredValue5 = recoveredValue2[recoveredValue4];
         switch (recoveredValue5) {
            case 1: case 2: default: {
            java.awt.Color recoveredValue6 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
            int recoveredValue7 = ((java.awt.Color)(recoveredValue6)).getRed();
            int recoveredValue8 = (recoveredValue7 & 255);
            java.awt.Color recoveredValue9 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
            int recoveredValue10 = ((java.awt.Color)(recoveredValue9)).getGreen();
            int recoveredValue11 = (recoveredValue10 & 255);
            int recoveredValue12 = (recoveredValue11 << 8);
            int recoveredValue13 = (recoveredValue8 | recoveredValue12);
            java.awt.Color recoveredValue14 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
            int recoveredValue15 = ((java.awt.Color)(recoveredValue14)).getBlue();
            int recoveredValue16 = (recoveredValue15 & 255);
            int recoveredValue17 = (recoveredValue16 << 16);
            int recoveredValue18 = (recoveredValue13 | recoveredValue17);
            java.lang.Integer recoveredValue19 = java.lang.Integer.valueOf((int)(recoveredValue18));
            long recoveredValue20 = com.spire.presentation.packages.sprpkja.spr_u2555__u2444__uFEFF__u2014_((java.lang.Integer)(recoveredValue19));
            long recoveredValue21 = recoveredValue20;
            return (long)(recoveredValue20);
            }
            case 3: {
            int recoveredValue22 = (int)(8355711);
            looprecoveredValue23: while (true) {
               if (!(0 != 0)) {
                  java.lang.Integer recoveredValue24 = java.lang.Integer.valueOf((int)(recoveredValue22));
                  long recoveredValue25 = com.spire.presentation.packages.sprpkja.spr_u2555__u2444__uFEFF__u2014_((java.lang.Integer)(recoveredValue24));
                  long recoveredValue26 = recoveredValue25;
                  return (long)(recoveredValue25);
               }
               int recoveredValue27 = (int)(recoveredValue22);
               recoveredValue22 = recoveredValue27;
               continue looprecoveredValue23;
            }
            }
            case 4: {
            com.spire.presentation.drawing.SchemeColor recoveredValue28 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getSchemeColor();
            int recoveredValue29 = ((com.spire.presentation.drawing.SchemeColor)(recoveredValue28)).getValue();
            long recoveredValue30 = com.spire.presentation.packages.sprmny.spr_u215D__u258E_((int)(recoveredValue29));
            long recoveredValue31 = recoveredValue30;
            int recoveredValue32 = (recoveredValue30 > 254L ? 1 : recoveredValue30 == 254L ? 0 : -1);
            if (recoveredValue32 == 0) {
               java.awt.Color recoveredValue33 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
               int recoveredValue34 = ((java.awt.Color)(recoveredValue33)).getRed();
               int recoveredValue35 = (recoveredValue34 & 255);
               java.awt.Color recoveredValue36 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
               int recoveredValue37 = ((java.awt.Color)(recoveredValue36)).getGreen();
               int recoveredValue38 = (recoveredValue37 & 255);
               int recoveredValue39 = (recoveredValue38 << 8);
               int recoveredValue40 = (recoveredValue35 | recoveredValue39);
               java.awt.Color recoveredValue41 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
               int recoveredValue42 = ((java.awt.Color)(recoveredValue41)).getBlue();
               int recoveredValue43 = (recoveredValue42 & 255);
               int recoveredValue44 = (recoveredValue43 << 16);
               int recoveredValue45 = (recoveredValue40 | recoveredValue44);
               java.lang.Integer recoveredValue46 = java.lang.Integer.valueOf((int)(recoveredValue45));
               long recoveredValue47 = com.spire.presentation.packages.sprpkja.spr_u2555__u2444__uFEFF__u2014_((java.lang.Integer)(recoveredValue46));
               long recoveredValue48 = recoveredValue47;
               return (long)(recoveredValue47);
            } else {
               com.spire.presentation.packages.spricr recoveredValue49 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).spr_u2122__u2557_();
               int recoveredValue50 = ((com.spire.presentation.packages.spricr)(recoveredValue49)).spr_u2593__u00AC_();
               if (recoveredValue50 == 0) {
                  int recoveredValue51 = (int)(recoveredValue31);
                  byte recoveredValue52 = (byte)(recoveredValue51);
                  int recoveredValue53 = (recoveredValue52 & 255);
                  int recoveredValue54 = (recoveredValue53 | 0);
                  int recoveredValue55 = (recoveredValue54 | 0);
                  int recoveredValue56 = (recoveredValue55 | 134217728);
                  java.lang.Integer recoveredValue57 = java.lang.Integer.valueOf((int)(recoveredValue56));
                  long recoveredValue58 = com.spire.presentation.packages.sprpkja.spr_u2555__u2444__uFEFF__u2014_((java.lang.Integer)(recoveredValue57));
                  long recoveredValue59 = recoveredValue58;
                  return (long)(recoveredValue58);
               } else {
                  com.spire.presentation.packages.spricr recoveredValue60 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).spr_u2122__u2557_();
                  int recoveredValue61 = ((com.spire.presentation.packages.spricr)(recoveredValue60)).spr_u2593__u00AC_();
                  if (recoveredValue61 != 1) {
                     java.awt.Color recoveredValue62 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
                     int recoveredValue63 = ((java.awt.Color)(recoveredValue62)).getRed();
                     int recoveredValue64 = (recoveredValue63 & 255);
                     java.awt.Color recoveredValue65 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
                     int recoveredValue66 = ((java.awt.Color)(recoveredValue65)).getGreen();
                     int recoveredValue67 = (recoveredValue66 & 255);
                     int recoveredValue68 = (recoveredValue67 << 8);
                     int recoveredValue69 = (recoveredValue64 | recoveredValue68);
                     java.awt.Color recoveredValue70 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
                     int recoveredValue71 = ((java.awt.Color)(recoveredValue70)).getBlue();
                     int recoveredValue72 = (recoveredValue71 & 255);
                     int recoveredValue73 = (recoveredValue72 << 16);
                     int recoveredValue74 = (recoveredValue69 | recoveredValue73);
                     java.lang.Integer recoveredValue75 = java.lang.Integer.valueOf((int)(recoveredValue74));
                     long recoveredValue76 = com.spire.presentation.packages.sprpkja.spr_u2555__u2444__uFEFF__u2014_((java.lang.Integer)(recoveredValue75));
                     long recoveredValue77 = recoveredValue76;
                     return (long)(recoveredValue76);
                  } else {
                     com.spire.presentation.packages.spricr recoveredValue78 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).spr_u2122__u2557_();
                     com.spire.presentation.packages.spradr recoveredValue79 = ((com.spire.presentation.packages.spricr)(recoveredValue78)).spr_u2534_((int)(0));
                     boolean recoveredValue80 = ((com.spire.presentation.packages.spradr)(recoveredValue79)).spr_u215E__u253A_();
                     if (!((recoveredValue80 ? 1 : 0) == 0)) {
                        int recoveredValue81 = (int)(recoveredValue31);
                        byte recoveredValue82 = (byte)(recoveredValue81);
                        int recoveredValue83 = (recoveredValue82 & 255);
                        int recoveredValue84 = (recoveredValue83 | 0);
                        int recoveredValue85 = (recoveredValue84 | 0);
                        int recoveredValue86 = (recoveredValue85 | 134217728);
                        java.lang.Integer recoveredValue87 = java.lang.Integer.valueOf((int)(recoveredValue86));
                        long recoveredValue88 = com.spire.presentation.packages.sprpkja.spr_u2555__u2444__uFEFF__u2014_((java.lang.Integer)(recoveredValue87));
                        long recoveredValue89 = recoveredValue88;
                        return (long)(recoveredValue88);
                     }
                     java.awt.Color recoveredValue90 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
                     int recoveredValue91 = ((java.awt.Color)(recoveredValue90)).getRed();
                     int recoveredValue92 = (recoveredValue91 & 255);
                     java.awt.Color recoveredValue93 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
                     int recoveredValue94 = ((java.awt.Color)(recoveredValue93)).getGreen();
                     int recoveredValue95 = (recoveredValue94 & 255);
                     int recoveredValue96 = (recoveredValue95 << 8);
                     int recoveredValue97 = (recoveredValue92 | recoveredValue96);
                     java.awt.Color recoveredValue98 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
                     int recoveredValue99 = ((java.awt.Color)(recoveredValue98)).getBlue();
                     int recoveredValue100 = (recoveredValue99 & 255);
                     int recoveredValue101 = (recoveredValue100 << 16);
                     int recoveredValue102 = (recoveredValue97 | recoveredValue101);
                     java.lang.Integer recoveredValue103 = java.lang.Integer.valueOf((int)(recoveredValue102));
                     long recoveredValue104 = com.spire.presentation.packages.sprpkja.spr_u2555__u2444__uFEFF__u2014_((java.lang.Integer)(recoveredValue103));
                     long recoveredValue105 = recoveredValue104;
                     return (long)(recoveredValue104);
                  }
               }
            }
            }
         }
      } else {
         com.spire.presentation.packages.spramja.spr_u251F__u233E__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
         int[] recoveredValue106 = com.spire.presentation.packages.sprmoy.spr_u201D_;
         com.spire.presentation.drawing.ColorType recoveredValue107 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColorType();
         int recoveredValue108 = ((com.spire.presentation.drawing.ColorType)(recoveredValue107)).ordinal();
         int recoveredValue109 = recoveredValue106[recoveredValue108];
         switch (recoveredValue109) {
            case 1: case 2: default: {
            java.awt.Color recoveredValue110 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
            int recoveredValue111 = ((java.awt.Color)(recoveredValue110)).getRed();
            int recoveredValue112 = (recoveredValue111 & 255);
            java.awt.Color recoveredValue113 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
            int recoveredValue114 = ((java.awt.Color)(recoveredValue113)).getGreen();
            int recoveredValue115 = (recoveredValue114 & 255);
            int recoveredValue116 = (recoveredValue115 << 8);
            int recoveredValue117 = (recoveredValue112 | recoveredValue116);
            java.awt.Color recoveredValue118 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
            int recoveredValue119 = ((java.awt.Color)(recoveredValue118)).getBlue();
            int recoveredValue120 = (recoveredValue119 & 255);
            int recoveredValue121 = (recoveredValue120 << 16);
            int recoveredValue122 = (recoveredValue117 | recoveredValue121);
            java.lang.Integer recoveredValue123 = java.lang.Integer.valueOf((int)(recoveredValue122));
            long recoveredValue124 = com.spire.presentation.packages.sprpkja.spr_u2555__u2444__uFEFF__u2014_((java.lang.Integer)(recoveredValue123));
            long recoveredValue125 = recoveredValue124;
            return (long)(recoveredValue124);
            }
            case 3: {
            int recoveredValue126 = (int)(8355711);
            looprecoveredValue127: while (true) {
               if (!(0 != 0)) {
                  java.lang.Integer recoveredValue128 = java.lang.Integer.valueOf((int)(recoveredValue126));
                  long recoveredValue129 = com.spire.presentation.packages.sprpkja.spr_u2555__u2444__uFEFF__u2014_((java.lang.Integer)(recoveredValue128));
                  long recoveredValue130 = recoveredValue129;
                  return (long)(recoveredValue129);
               }
               int recoveredValue131 = (int)(recoveredValue126);
               recoveredValue126 = recoveredValue131;
               continue looprecoveredValue127;
            }
            }
            case 4: {
            com.spire.presentation.drawing.SchemeColor recoveredValue132 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getSchemeColor();
            int recoveredValue133 = ((com.spire.presentation.drawing.SchemeColor)(recoveredValue132)).getValue();
            long recoveredValue134 = com.spire.presentation.packages.sprmny.spr_u215D__u258E_((int)(recoveredValue133));
            long recoveredValue135 = recoveredValue134;
            int recoveredValue136 = (recoveredValue134 > 254L ? 1 : recoveredValue134 == 254L ? 0 : -1);
            if (recoveredValue136 == 0) {
               java.awt.Color recoveredValue137 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
               int recoveredValue138 = ((java.awt.Color)(recoveredValue137)).getRed();
               int recoveredValue139 = (recoveredValue138 & 255);
               java.awt.Color recoveredValue140 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
               int recoveredValue141 = ((java.awt.Color)(recoveredValue140)).getGreen();
               int recoveredValue142 = (recoveredValue141 & 255);
               int recoveredValue143 = (recoveredValue142 << 8);
               int recoveredValue144 = (recoveredValue139 | recoveredValue143);
               java.awt.Color recoveredValue145 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
               int recoveredValue146 = ((java.awt.Color)(recoveredValue145)).getBlue();
               int recoveredValue147 = (recoveredValue146 & 255);
               int recoveredValue148 = (recoveredValue147 << 16);
               int recoveredValue149 = (recoveredValue144 | recoveredValue148);
               java.lang.Integer recoveredValue150 = java.lang.Integer.valueOf((int)(recoveredValue149));
               long recoveredValue151 = com.spire.presentation.packages.sprpkja.spr_u2555__u2444__uFEFF__u2014_((java.lang.Integer)(recoveredValue150));
               long recoveredValue152 = recoveredValue151;
               return (long)(recoveredValue151);
            } else {
               com.spire.presentation.packages.spricr recoveredValue153 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).spr_u2122__u2557_();
               int recoveredValue154 = ((com.spire.presentation.packages.spricr)(recoveredValue153)).spr_u2593__u00AC_();
               if (recoveredValue154 == 0) {
                  int recoveredValue155 = (int)(recoveredValue135);
                  byte recoveredValue156 = (byte)(recoveredValue155);
                  int recoveredValue157 = (recoveredValue156 & 255);
                  int recoveredValue158 = (recoveredValue157 | 0);
                  int recoveredValue159 = (recoveredValue158 | 0);
                  int recoveredValue160 = (recoveredValue159 | 134217728);
                  java.lang.Integer recoveredValue161 = java.lang.Integer.valueOf((int)(recoveredValue160));
                  long recoveredValue162 = com.spire.presentation.packages.sprpkja.spr_u2555__u2444__uFEFF__u2014_((java.lang.Integer)(recoveredValue161));
                  long recoveredValue163 = recoveredValue162;
                  return (long)(recoveredValue162);
               } else {
                  com.spire.presentation.packages.spricr recoveredValue164 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).spr_u2122__u2557_();
                  int recoveredValue165 = ((com.spire.presentation.packages.spricr)(recoveredValue164)).spr_u2593__u00AC_();
                  if (recoveredValue165 != 1) {
                     java.awt.Color recoveredValue166 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
                     int recoveredValue167 = ((java.awt.Color)(recoveredValue166)).getRed();
                     int recoveredValue168 = (recoveredValue167 & 255);
                     java.awt.Color recoveredValue169 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
                     int recoveredValue170 = ((java.awt.Color)(recoveredValue169)).getGreen();
                     int recoveredValue171 = (recoveredValue170 & 255);
                     int recoveredValue172 = (recoveredValue171 << 8);
                     int recoveredValue173 = (recoveredValue168 | recoveredValue172);
                     java.awt.Color recoveredValue174 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
                     int recoveredValue175 = ((java.awt.Color)(recoveredValue174)).getBlue();
                     int recoveredValue176 = (recoveredValue175 & 255);
                     int recoveredValue177 = (recoveredValue176 << 16);
                     int recoveredValue178 = (recoveredValue173 | recoveredValue177);
                     java.lang.Integer recoveredValue179 = java.lang.Integer.valueOf((int)(recoveredValue178));
                     long recoveredValue180 = com.spire.presentation.packages.sprpkja.spr_u2555__u2444__uFEFF__u2014_((java.lang.Integer)(recoveredValue179));
                     long recoveredValue181 = recoveredValue180;
                     return (long)(recoveredValue180);
                  } else {
                     com.spire.presentation.packages.spricr recoveredValue182 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).spr_u2122__u2557_();
                     com.spire.presentation.packages.spradr recoveredValue183 = ((com.spire.presentation.packages.spricr)(recoveredValue182)).spr_u2534_((int)(0));
                     boolean recoveredValue184 = ((com.spire.presentation.packages.spradr)(recoveredValue183)).spr_u215E__u253A_();
                     if (!((recoveredValue184 ? 1 : 0) == 0)) {
                        int recoveredValue185 = (int)(recoveredValue135);
                        byte recoveredValue186 = (byte)(recoveredValue185);
                        int recoveredValue187 = (recoveredValue186 & 255);
                        int recoveredValue188 = (recoveredValue187 | 0);
                        int recoveredValue189 = (recoveredValue188 | 0);
                        int recoveredValue190 = (recoveredValue189 | 134217728);
                        java.lang.Integer recoveredValue191 = java.lang.Integer.valueOf((int)(recoveredValue190));
                        long recoveredValue192 = com.spire.presentation.packages.sprpkja.spr_u2555__u2444__uFEFF__u2014_((java.lang.Integer)(recoveredValue191));
                        long recoveredValue193 = recoveredValue192;
                        return (long)(recoveredValue192);
                     }
                     java.awt.Color recoveredValue194 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
                     int recoveredValue195 = ((java.awt.Color)(recoveredValue194)).getRed();
                     int recoveredValue196 = (recoveredValue195 & 255);
                     java.awt.Color recoveredValue197 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
                     int recoveredValue198 = ((java.awt.Color)(recoveredValue197)).getGreen();
                     int recoveredValue199 = (recoveredValue198 & 255);
                     int recoveredValue200 = (recoveredValue199 << 8);
                     int recoveredValue201 = (recoveredValue196 | recoveredValue200);
                     java.awt.Color recoveredValue202 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColor();
                     int recoveredValue203 = ((java.awt.Color)(recoveredValue202)).getBlue();
                     int recoveredValue204 = (recoveredValue203 & 255);
                     int recoveredValue205 = (recoveredValue204 << 16);
                     int recoveredValue206 = (recoveredValue201 | recoveredValue205);
                     java.lang.Integer recoveredValue207 = java.lang.Integer.valueOf((int)(recoveredValue206));
                     long recoveredValue208 = com.spire.presentation.packages.sprpkja.spr_u2555__u2444__uFEFF__u2014_((java.lang.Integer)(recoveredValue207));
                     long recoveredValue209 = recoveredValue208;
                     return (long)(recoveredValue208);
                  }
               }
            }
            }
         }
      }
   }

      public static boolean spr_u2447__u258E_(com.spire.presentation.packages.sprqiy arg0, com.spire.presentation.packages.sprqiy arg1) {
      long recoveredValue0 = 12L;
      com.spire.presentation.packages.sprany recoveredValue1 = com.spire.presentation.packages.sprtqy.spr_u2534__u258C_((com.spire.presentation.packages.sprqiy)(arg0), (int)(447));
      java.lang.Class recoveredValue2 = com.spire.presentation.packages.sprnqy.class;
      java.lang.Object recoveredValue3 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue1), (java.lang.Class)(recoveredValue2));
      com.spire.presentation.packages.sprnqy recoveredValue4 = (com.spire.presentation.packages.sprnqy)((java.lang.Object)(recoveredValue3));
      com.spire.presentation.packages.sprnqy recoveredValue5 = recoveredValue4;
      java.lang.Object recoveredValue6 = null;
      if (arg1 == null) {
         if (recoveredValue6 == null) {
            if (recoveredValue5 == null) {
               long recoveredValue7 = (recoveredValue0 & 4294967295L);
               long recoveredValue8 = (recoveredValue7 & 16L);
               int recoveredValue9 = (recoveredValue8 > 0L ? 1 : recoveredValue8 == 0L ? 0 : -1);
               if (!(recoveredValue9 == 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            } else {
               long recoveredValue10 = ((com.spire.presentation.packages.sprnqy)(recoveredValue5)).spr_u2540_();
               long recoveredValue11 = (recoveredValue10 & 4294967295L);
               long recoveredValue12 = (recoveredValue11 >> 16);
               long recoveredValue13 = (recoveredValue12 & 65535L);
               long recoveredValue14 = recoveredValue13;
               long recoveredValue15 = (recoveredValue0 & 4294967295L);
               long recoveredValue16 = (recoveredValue14 & 4294967295L);
               long recoveredValue17 = (recoveredValue16 ^ -1L);
               long recoveredValue18 = (recoveredValue15 & recoveredValue17);
               long recoveredValue19 = ((com.spire.presentation.packages.sprnqy)(recoveredValue5)).spr_u2540_();
               long recoveredValue20 = (recoveredValue19 & 4294967295L);
               long recoveredValue21 = (recoveredValue14 & 4294967295L);
               long recoveredValue22 = (recoveredValue20 & recoveredValue21);
               long recoveredValue23 = (recoveredValue18 | recoveredValue22);
               long recoveredValue24 = (recoveredValue23 & 65535L);
               long recoveredValue25 = recoveredValue24;
               long recoveredValue26 = (recoveredValue25 & 4294967295L);
               long recoveredValue27 = (recoveredValue26 & 16L);
               int recoveredValue28 = (recoveredValue27 > 0L ? 1 : recoveredValue27 == 0L ? 0 : -1);
               if (!(recoveredValue28 == 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            }
         } else {
            long recoveredValue29 = ((com.spire.presentation.packages.sprnqy)(recoveredValue6)).spr_u2540_();
            long recoveredValue30 = (recoveredValue29 & 4294967295L);
            long recoveredValue31 = (recoveredValue30 >> 16);
            long recoveredValue32 = (recoveredValue31 & 65535L);
            long recoveredValue33 = recoveredValue32;
            long recoveredValue34 = (recoveredValue0 & 4294967295L);
            long recoveredValue35 = (recoveredValue33 & 4294967295L);
            long recoveredValue36 = (recoveredValue35 ^ -1L);
            long recoveredValue37 = (recoveredValue34 & recoveredValue36);
            long recoveredValue38 = ((com.spire.presentation.packages.sprnqy)(recoveredValue6)).spr_u2540_();
            long recoveredValue39 = (recoveredValue38 & 4294967295L);
            long recoveredValue40 = (recoveredValue33 & 4294967295L);
            long recoveredValue41 = (recoveredValue39 & recoveredValue40);
            long recoveredValue42 = (recoveredValue37 | recoveredValue41);
            long recoveredValue43 = (recoveredValue42 & 65535L);
            long recoveredValue44 = recoveredValue43;
            if (recoveredValue5 == null) {
               long recoveredValue45 = (recoveredValue44 & 4294967295L);
               long recoveredValue46 = (recoveredValue45 & 16L);
               int recoveredValue47 = (recoveredValue46 > 0L ? 1 : recoveredValue46 == 0L ? 0 : -1);
               if (!(recoveredValue47 == 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            } else {
               long recoveredValue48 = ((com.spire.presentation.packages.sprnqy)(recoveredValue5)).spr_u2540_();
               long recoveredValue49 = (recoveredValue48 & 4294967295L);
               long recoveredValue50 = (recoveredValue49 >> 16);
               long recoveredValue51 = (recoveredValue50 & 65535L);
               long recoveredValue52 = recoveredValue51;
               long recoveredValue53 = (recoveredValue44 & 4294967295L);
               long recoveredValue54 = (recoveredValue52 & 4294967295L);
               long recoveredValue55 = (recoveredValue54 ^ -1L);
               long recoveredValue56 = (recoveredValue53 & recoveredValue55);
               long recoveredValue57 = ((com.spire.presentation.packages.sprnqy)(recoveredValue5)).spr_u2540_();
               long recoveredValue58 = (recoveredValue57 & 4294967295L);
               long recoveredValue59 = (recoveredValue52 & 4294967295L);
               long recoveredValue60 = (recoveredValue58 & recoveredValue59);
               long recoveredValue61 = (recoveredValue56 | recoveredValue60);
               long recoveredValue62 = (recoveredValue61 & 65535L);
               long recoveredValue63 = recoveredValue62;
               long recoveredValue64 = (recoveredValue63 & 4294967295L);
               long recoveredValue65 = (recoveredValue64 & 16L);
               int recoveredValue66 = (recoveredValue65 > 0L ? 1 : recoveredValue65 == 0L ? 0 : -1);
               if (!(recoveredValue66 == 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            }
         }
      } else {
         com.spire.presentation.packages.sprnqy recoveredValue67 = com.spire.presentation.packages.sprtqy.spr_u2030__u258C_((com.spire.presentation.packages.sprqiy)(arg1), (int)(447));
         com.spire.presentation.packages.sprnqy recoveredValue68 = recoveredValue67;
         if (recoveredValue68 == null) {
            if (recoveredValue5 == null) {
               long recoveredValue69 = (recoveredValue0 & 4294967295L);
               long recoveredValue70 = (recoveredValue69 & 16L);
               int recoveredValue71 = (recoveredValue70 > 0L ? 1 : recoveredValue70 == 0L ? 0 : -1);
               if (!(recoveredValue71 == 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            } else {
               long recoveredValue72 = ((com.spire.presentation.packages.sprnqy)(recoveredValue5)).spr_u2540_();
               long recoveredValue73 = (recoveredValue72 & 4294967295L);
               long recoveredValue74 = (recoveredValue73 >> 16);
               long recoveredValue75 = (recoveredValue74 & 65535L);
               long recoveredValue76 = recoveredValue75;
               long recoveredValue77 = (recoveredValue0 & 4294967295L);
               long recoveredValue78 = (recoveredValue76 & 4294967295L);
               long recoveredValue79 = (recoveredValue78 ^ -1L);
               long recoveredValue80 = (recoveredValue77 & recoveredValue79);
               long recoveredValue81 = ((com.spire.presentation.packages.sprnqy)(recoveredValue5)).spr_u2540_();
               long recoveredValue82 = (recoveredValue81 & 4294967295L);
               long recoveredValue83 = (recoveredValue76 & 4294967295L);
               long recoveredValue84 = (recoveredValue82 & recoveredValue83);
               long recoveredValue85 = (recoveredValue80 | recoveredValue84);
               long recoveredValue86 = (recoveredValue85 & 65535L);
               long recoveredValue87 = recoveredValue86;
               long recoveredValue88 = (recoveredValue87 & 4294967295L);
               long recoveredValue89 = (recoveredValue88 & 16L);
               int recoveredValue90 = (recoveredValue89 > 0L ? 1 : recoveredValue89 == 0L ? 0 : -1);
               if (!(recoveredValue90 == 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            }
         } else {
            long recoveredValue91 = ((com.spire.presentation.packages.sprnqy)(recoveredValue68)).spr_u2540_();
            long recoveredValue92 = (recoveredValue91 & 4294967295L);
            long recoveredValue93 = (recoveredValue92 >> 16);
            long recoveredValue94 = (recoveredValue93 & 65535L);
            long recoveredValue95 = recoveredValue94;
            long recoveredValue96 = (recoveredValue0 & 4294967295L);
            long recoveredValue97 = (recoveredValue95 & 4294967295L);
            long recoveredValue98 = (recoveredValue97 ^ -1L);
            long recoveredValue99 = (recoveredValue96 & recoveredValue98);
            long recoveredValue100 = ((com.spire.presentation.packages.sprnqy)(recoveredValue68)).spr_u2540_();
            long recoveredValue101 = (recoveredValue100 & 4294967295L);
            long recoveredValue102 = (recoveredValue95 & 4294967295L);
            long recoveredValue103 = (recoveredValue101 & recoveredValue102);
            long recoveredValue104 = (recoveredValue99 | recoveredValue103);
            long recoveredValue105 = (recoveredValue104 & 65535L);
            long recoveredValue106 = recoveredValue105;
            if (recoveredValue5 == null) {
               long recoveredValue107 = (recoveredValue106 & 4294967295L);
               long recoveredValue108 = (recoveredValue107 & 16L);
               int recoveredValue109 = (recoveredValue108 > 0L ? 1 : recoveredValue108 == 0L ? 0 : -1);
               if (!(recoveredValue109 == 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            } else {
               long recoveredValue110 = ((com.spire.presentation.packages.sprnqy)(recoveredValue5)).spr_u2540_();
               long recoveredValue111 = (recoveredValue110 & 4294967295L);
               long recoveredValue112 = (recoveredValue111 >> 16);
               long recoveredValue113 = (recoveredValue112 & 65535L);
               long recoveredValue114 = recoveredValue113;
               long recoveredValue115 = (recoveredValue106 & 4294967295L);
               long recoveredValue116 = (recoveredValue114 & 4294967295L);
               long recoveredValue117 = (recoveredValue116 ^ -1L);
               long recoveredValue118 = (recoveredValue115 & recoveredValue117);
               long recoveredValue119 = ((com.spire.presentation.packages.sprnqy)(recoveredValue5)).spr_u2540_();
               long recoveredValue120 = (recoveredValue119 & 4294967295L);
               long recoveredValue121 = (recoveredValue114 & 4294967295L);
               long recoveredValue122 = (recoveredValue120 & recoveredValue121);
               long recoveredValue123 = (recoveredValue118 | recoveredValue122);
               long recoveredValue124 = (recoveredValue123 & 65535L);
               long recoveredValue125 = recoveredValue124;
               long recoveredValue126 = (recoveredValue125 & 4294967295L);
               long recoveredValue127 = (recoveredValue126 & 16L);
               int recoveredValue128 = (recoveredValue127 > 0L ? 1 : recoveredValue127 == 0L ? 0 : -1);
               if (!(recoveredValue128 == 0)) {
                  return ((1 & 1) != 0);
               }
               return ((0 & 1) != 0);
            }
         }
      }
   }


   @sprtea
   public static void spr_u253B__u258E_(com.spire.presentation.drawing.ColorFormat arg0, com.spire.presentation.packages.sprfly arg1, int arg2, int arg3, com.spire.presentation.packages.sprjoy arg4) {
      if (arg0 == null) {
         return;
      } else {
         com.spire.presentation.drawing.ColorType recoveredValue0 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).getColorType();
         com.spire.presentation.drawing.ColorType recoveredValue1 = com.spire.presentation.drawing.ColorType.NONE;
         if (((java.lang.Object)(recoveredValue0)) != ((java.lang.Object)(recoveredValue1))) {
            com.spire.presentation.packages.sprnqy recoveredValue4 = new com.spire.presentation.packages.sprnqy((int)(arg2), (long)((com.spire.presentation.packages.sprmny.spr_u215E__u258D_((com.spire.presentation.drawing.ColorFormat)(arg0), (com.spire.presentation.packages.sprjoy)(arg4)))));
            com.spire.presentation.packages.sprnqy recoveredValue5 = recoveredValue4;
            ((com.spire.presentation.packages.sprfly)(arg1)).spr_u2505__u258C_((com.spire.presentation.packages.sprany)(recoveredValue5));
            com.spire.presentation.packages.spricr recoveredValue6 = ((com.spire.presentation.drawing.ColorFormat)(arg0)).spr_u2122__u2557_();
            java.util.Iterator recoveredValue7 = ((java.lang.Iterable)(recoveredValue6)).iterator();
            java.util.Iterator recoveredValue8 = recoveredValue7;
            looprecoveredValue9: while (true) {
               boolean recoveredValue10 = ((java.util.Iterator)(recoveredValue8)).hasNext();
               if ((recoveredValue10 ? 1 : 0) == 0) {
                  return;
               } else {
                  java.lang.Object recoveredValue11 = ((java.util.Iterator)(recoveredValue8)).next();
                  com.spire.presentation.packages.spradr recoveredValue12 = (com.spire.presentation.packages.spradr)((java.lang.Object)(recoveredValue11));
                  com.spire.presentation.packages.spradr recoveredValue13 = recoveredValue12;
                  int[] recoveredValue14 = com.spire.presentation.packages.sprmoy.spr_u2031_;
                  com.spire.presentation.packages.sprydr recoveredValue15 = ((com.spire.presentation.packages.spradr)(recoveredValue13)).spr_u00AC__u253C_();
                  int recoveredValue16 = ((com.spire.presentation.packages.sprydr)(recoveredValue15)).ordinal();
                  int recoveredValue17 = recoveredValue14[recoveredValue16];
                  switch (recoveredValue17) {
                     case 1: {
                     com.spire.presentation.packages.spradr recoveredValue18 = (com.spire.presentation.packages.spradr)(recoveredValue13);
                     looprecoveredValue19: while (true) {
                        if (0 != 0) {
                           com.spire.presentation.packages.spradr recoveredValue20 = (com.spire.presentation.packages.spradr)(recoveredValue18);
                           recoveredValue18 = recoveredValue20;
                           continue looprecoveredValue19;
                        } else {
                           float recoveredValue21 = ((com.spire.presentation.packages.spradr)(recoveredValue18)).spr_u322D__u20DF__u224B_();
                           float recoveredValue22 = (recoveredValue21 * 65536.0F);
                           long recoveredValue23 = (long)(recoveredValue22);
                           long recoveredValue24 = (recoveredValue23 & 4294967295L);
                           long recoveredValue25 = recoveredValue24;
                           com.spire.presentation.packages.sprnqy recoveredValue27 = new com.spire.presentation.packages.sprnqy((int)(arg3), (long)(recoveredValue25));
                           com.spire.presentation.packages.sprnqy recoveredValue28 = recoveredValue27;
                           ((com.spire.presentation.packages.sprfly)(arg1)).spr_u2505__u258C_((com.spire.presentation.packages.sprany)(recoveredValue28));
                           continue looprecoveredValue9;
                        }
                     }
                     }
                     default: {
                     continue looprecoveredValue9;
                     }
                  }
               }
            }
         } else {
            return;
         }
      }
   }

   @sprtea
   public static long spr_u215D__u258E_/* $VF was: spr⅝▎ */(int i) {
      switch (i) {
         case 0:

            return 0L;
         case 1:
            return 1L;
         case 2:
            return 2L;
         case 3:
            return 3L;
         case 4:
            return 4L;
         case 5:
            return 5L;
         case 6:
         case 7:
         case 8:
         case 9:
         default:
            return 254L;
         case 10:
            return 6L;
         case 11:
            return 7L;
      }
   }

   @sprtea
   public static void spr_u00AE__u258F_/* $VF was: spr®▏ */(Color color, int i, ColorFormat colorformat) throws Exception {
      colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u222D_/* $VF was: spr∭ */();
      if ((color.getAlpha() & 0xFF) < 255) {
         colorformat.spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u2551__u2539_/* $VF was: spr║┹ */(sprydr.spr_u2022_, (color.getAlpha() & 0xFF) / 255.0F);
      }

      if (i < 0) {
         colorformat.setColor(color);
      } else {
         colorformat.setSchemeColor(spronca.spr_u2156__u2154_/* $VF was: spr⅖⅔ */(i));
      }
   }
}
