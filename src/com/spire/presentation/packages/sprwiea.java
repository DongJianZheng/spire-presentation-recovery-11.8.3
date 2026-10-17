package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.imageio.stream.ImageInputStream;

public class sprwiea {
   private static final int spr_u2018_ = -1991225785;
   private static final int spr_u2020_ = 218765834;
   private static final int spr_u2026_ = 218765834;
   private static final int spr_u203C_ = 169478669;
   private static final int spr_u201D_ = -1991225785;
   private static final int spr_u2031_ = 1196314761;

   public static java.util.List<java.awt.image.BufferedImage> spr_u232B__u00AC__uFEFF__u2014_(javax.imageio.stream.ImageInputStream arg0) throws java.io.IOException {
      java.util.List recoveredValue0 = com.spire.presentation.packages.sprwiea.spr_u232C__u00AC__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(arg0));
      java.util.List recoveredValue1 = recoveredValue0;
      java.util.ArrayList recoveredValue4 = new java.util.ArrayList((int)((((java.util.List)(recoveredValue1)).size())));
      java.util.ArrayList recoveredValue5 = recoveredValue4;
      int recoveredValue6 = 0;
      int recoveredValue7 = (int)(recoveredValue6);
      int recoveredValue8 = (int)(0);
      looprecoveredValue9: while (true) {
         int recoveredValue10 = ((java.util.List)(recoveredValue1)).size();
         if (recoveredValue8 >= recoveredValue10) {
            return (java.util.List<java.awt.image.BufferedImage>)((java.util.List)(recoveredValue5));
         } else {
            java.lang.Object recoveredValue11 = ((java.util.List)(recoveredValue1)).get((int)(recoveredValue7));
            com.spire.presentation.packages.sprelea recoveredValue12 = (com.spire.presentation.packages.sprelea)((java.lang.Object)(recoveredValue11));
            java.awt.image.BufferedImage recoveredValue13 = ((com.spire.presentation.packages.sprelea)(recoveredValue12)).spr_u2523__u00A7_();
            java.awt.image.BufferedImage recoveredValue14 = recoveredValue13;
            int recoveredValue15 = recoveredValue7 + (1);
            boolean recoveredValue16 = ((java.util.List)(recoveredValue5)).add((java.lang.Object)(recoveredValue14));
            int recoveredValue17 = (int)(recoveredValue15);
            int recoveredValue18 = (int)(recoveredValue15);
            recoveredValue7 = recoveredValue17;
            recoveredValue8 = recoveredValue18;
            continue looprecoveredValue9;
         }
      }
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int l1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int i2 = 4 << 4 ^ (2 ^ 5) << 1;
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

   private static java.util.List<com.spire.presentation.packages.sprelea> spr_u232C__u00AC__uFEFF__u2014_(javax.imageio.stream.ImageInputStream arg0) throws java.io.IOException {
      short recoveredValue0 = ((javax.imageio.stream.ImageInputStream)(arg0)).readShort();
      short recoveredValue1 = recoveredValue0;
      short recoveredValue2 = ((javax.imageio.stream.ImageInputStream)(arg0)).readShort();
      short recoveredValue3 = recoveredValue2;
      short recoveredValue4 = ((javax.imageio.stream.ImageInputStream)(arg0)).readShort();
      short recoveredValue5 = recoveredValue4;
      com.spire.presentation.packages.sprreea[] recoveredValue6 = new com.spire.presentation.packages.sprreea[recoveredValue4];
      com.spire.presentation.packages.sprreea[] recoveredValue7 = recoveredValue6;
      int recoveredValue8 = 0;
      int recoveredValue9 = (int)(recoveredValue8);
      int recoveredValue10 = (int)(0);
      looprecoveredValue11: while (true) {
         if (recoveredValue10 >= recoveredValue5) {
            int recoveredValue12 = 0;
            java.util.ArrayList recoveredValue14 = new java.util.ArrayList((int)(recoveredValue5));
            java.util.ArrayList recoveredValue15 = recoveredValue14;
            int recoveredValue16 = (int)(recoveredValue12);
            try {
               int recoveredValue17 = 0;
               recoveredValue16 = (int)(recoveredValue17);
               int recoveredValue18 = (int)(recoveredValue17);
               looprecoveredValue19: while (true) {
                  if (recoveredValue18 >= recoveredValue5) {
                     return (java.util.List<com.spire.presentation.packages.sprelea>)((java.util.List)(recoveredValue15));
                  } else {
                     int recoveredValue20 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
                     int recoveredValue21 = recoveredValue20;
                     if (recoveredValue20 != 40) {
                        if (recoveredValue21 == 1196314761) {
                           int recoveredValue22 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
                           int recoveredValue23 = recoveredValue22;
                           if (recoveredValue22 == 169478669) {
                              com.spire.presentation.packages.sprreea recoveredValue24 = recoveredValue7[recoveredValue18];
                              com.spire.presentation.packages.sprreea recoveredValue25 = recoveredValue24;
                              int recoveredValue26 = ((com.spire.presentation.packages.sprreea)(recoveredValue24)).spr_u201C_;
                              int recoveredValue27 = (recoveredValue26 - 8);
                              byte[] recoveredValue28 = new byte[recoveredValue27];
                              byte[] recoveredValue29 = recoveredValue28;
                              int recoveredValue30 = ((javax.imageio.stream.ImageInputStream)(arg0)).read((byte[])(recoveredValue29));
                              int recoveredValue31 = recoveredValue30;
                              int recoveredValue32 = recoveredValue29.length;
                              if (!(recoveredValue30 == recoveredValue32)) {
                                 java.io.IOException recoveredValue44 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprftaa.spr_u2156__u201C_((java.lang.String)((")N\u001dB\u0010E\\T\u0013\u0000\u000eE\u001dD\\I\u0011A\u001bE\\\u0003"))))))))).append((int)(recoveredValue18))))).append((java.lang.String)((com.spire.presentation.packages.sprbjy.spr_u2156__u201C_((java.lang.String)(("m\u0017mS#Y\"W=V(N(\u001a\u001dt\n\u001a.U J?_>I(^m^,N,"))))))))).toString())));
                                 throw recoveredValue44;
                              }
                              java.io.ByteArrayOutputStream recoveredValue46 = new java.io.ByteArrayOutputStream();
                              java.io.ByteArrayOutputStream recoveredValue47 = recoveredValue46;
                              java.io.DataOutputStream recoveredValue49 = new java.io.DataOutputStream((java.io.OutputStream)(recoveredValue47));
                              java.io.DataOutputStream recoveredValue50 = recoveredValue49;
                              ((java.io.DataOutputStream)(recoveredValue50)).writeInt((int)(-1991225785));
                              ((java.io.DataOutputStream)(recoveredValue50)).writeInt((int)(218765834));
                              ((java.io.DataOutputStream)(recoveredValue50)).write((byte[])(recoveredValue29));
                              byte[] recoveredValue51 = ((java.io.ByteArrayOutputStream)(recoveredValue47)).toByteArray();
                              byte[] recoveredValue52 = recoveredValue51;
                              ((java.io.DataOutputStream)(recoveredValue50)).close();
                              ((java.io.ByteArrayOutputStream)(recoveredValue47)).close();
                              java.io.ByteArrayInputStream recoveredValue54 = new java.io.ByteArrayInputStream((byte[])(recoveredValue52));
                              java.io.ByteArrayInputStream recoveredValue55 = recoveredValue54;
                              javax.imageio.stream.ImageInputStream recoveredValue56 = javax.imageio.ImageIO.createImageInputStream((java.lang.Object)(recoveredValue54));
                              javax.imageio.stream.ImageInputStream recoveredValue57 = recoveredValue56;
                              javax.imageio.ImageReader recoveredValue58 = com.spire.presentation.packages.sprwiea.spr_u2503__u00AC__uFEFF__u2014_();
                              javax.imageio.ImageReader recoveredValue59 = recoveredValue58;
                              ((javax.imageio.ImageReader)(recoveredValue59)).setInput((java.lang.Object)(recoveredValue57));
                              java.awt.image.BufferedImage recoveredValue60 = ((javax.imageio.ImageReader)(recoveredValue59)).read((int)(0));
                              java.awt.image.BufferedImage recoveredValue61 = recoveredValue60;
                              com.spire.presentation.packages.sprreea recoveredValue62 = recoveredValue7[recoveredValue18];
                              com.spire.presentation.packages.sprreea recoveredValue63 = recoveredValue62;
                              com.spire.presentation.packages.sprelea recoveredValue65 = new com.spire.presentation.packages.sprelea((java.awt.image.BufferedImage)(recoveredValue61), (com.spire.presentation.packages.sprheea)(null), (com.spire.presentation.packages.sprreea)(recoveredValue63));
                              com.spire.presentation.packages.sprelea recoveredValue66 = recoveredValue65;
                              ((com.spire.presentation.packages.sprelea)(recoveredValue66)).spr_u2520__u00AC__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                              ((com.spire.presentation.packages.sprelea)(recoveredValue66)).spr_u2594__u00AC__uFEFF__u2014_((int)(recoveredValue18));
                              boolean recoveredValue67 = ((java.util.List)(recoveredValue15)).add((java.lang.Object)(recoveredValue66));
                              ((javax.imageio.stream.ImageInputStream)(recoveredValue57)).close();
                              ((java.io.ByteArrayInputStream)(recoveredValue55)).close();
                              int recoveredValue68 = recoveredValue18 + (1);
                              recoveredValue16 = (int)(recoveredValue68);
                              int recoveredValue69 = (int)(recoveredValue68);
                              recoveredValue18 = recoveredValue69;
                              continue looprecoveredValue19;
                           } else {
                              if (!(recoveredValue23 == 218765834)) {
                                 java.io.IOException recoveredValue78 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbjy.spr_u2156__u201C_((java.lang.String)(("o#H(Y\"]#S7_)\u001a$Y\"Tm\\\"H [9\u001a+U?\u001a$W,](\u001an"))))))))).append((int)(recoveredValue18))))).toString())));
                                 throw recoveredValue78;
                              }
                              com.spire.presentation.packages.sprreea recoveredValue79 = recoveredValue7[recoveredValue18];
                              com.spire.presentation.packages.sprreea recoveredValue80 = recoveredValue79;
                              int recoveredValue81 = ((com.spire.presentation.packages.sprreea)(recoveredValue79)).spr_u201C_;
                              int recoveredValue82 = (recoveredValue81 - 8);
                              byte[] recoveredValue83 = new byte[recoveredValue82];
                              byte[] recoveredValue84 = recoveredValue83;
                              int recoveredValue85 = ((javax.imageio.stream.ImageInputStream)(arg0)).read((byte[])(recoveredValue84));
                              int recoveredValue86 = recoveredValue85;
                              int recoveredValue87 = recoveredValue84.length;
                              if (!(recoveredValue85 == recoveredValue87)) {
                                 java.io.IOException recoveredValue99 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprftaa.spr_u2156__u201C_((java.lang.String)((")N\u001dB\u0010E\\T\u0013\u0000\u000eE\u001dD\\I\u0011A\u001bE\\\u0003"))))))))).append((int)(recoveredValue18))))).append((java.lang.String)((com.spire.presentation.packages.sprbjy.spr_u2156__u201C_((java.lang.String)(("m\u0017mS#Y\"W=V(N(\u001a\u001dt\n\u001a.U J?_>I(^m^,N,"))))))))).toString())));
                                 throw recoveredValue99;
                              }
                              java.io.ByteArrayOutputStream recoveredValue101 = new java.io.ByteArrayOutputStream();
                              java.io.ByteArrayOutputStream recoveredValue102 = recoveredValue101;
                              java.io.DataOutputStream recoveredValue104 = new java.io.DataOutputStream((java.io.OutputStream)(recoveredValue102));
                              java.io.DataOutputStream recoveredValue105 = recoveredValue104;
                              ((java.io.DataOutputStream)(recoveredValue105)).writeInt((int)(-1991225785));
                              ((java.io.DataOutputStream)(recoveredValue105)).writeInt((int)(218765834));
                              ((java.io.DataOutputStream)(recoveredValue105)).write((byte[])(recoveredValue84));
                              byte[] recoveredValue106 = ((java.io.ByteArrayOutputStream)(recoveredValue102)).toByteArray();
                              byte[] recoveredValue107 = recoveredValue106;
                              ((java.io.DataOutputStream)(recoveredValue105)).close();
                              ((java.io.ByteArrayOutputStream)(recoveredValue102)).close();
                              java.io.ByteArrayInputStream recoveredValue109 = new java.io.ByteArrayInputStream((byte[])(recoveredValue107));
                              java.io.ByteArrayInputStream recoveredValue110 = recoveredValue109;
                              javax.imageio.stream.ImageInputStream recoveredValue111 = javax.imageio.ImageIO.createImageInputStream((java.lang.Object)(recoveredValue109));
                              javax.imageio.stream.ImageInputStream recoveredValue112 = recoveredValue111;
                              javax.imageio.ImageReader recoveredValue113 = com.spire.presentation.packages.sprwiea.spr_u2503__u00AC__uFEFF__u2014_();
                              javax.imageio.ImageReader recoveredValue114 = recoveredValue113;
                              ((javax.imageio.ImageReader)(recoveredValue114)).setInput((java.lang.Object)(recoveredValue112));
                              java.awt.image.BufferedImage recoveredValue115 = ((javax.imageio.ImageReader)(recoveredValue114)).read((int)(0));
                              java.awt.image.BufferedImage recoveredValue116 = recoveredValue115;
                              com.spire.presentation.packages.sprreea recoveredValue117 = recoveredValue7[recoveredValue18];
                              com.spire.presentation.packages.sprreea recoveredValue118 = recoveredValue117;
                              com.spire.presentation.packages.sprelea recoveredValue120 = new com.spire.presentation.packages.sprelea((java.awt.image.BufferedImage)(recoveredValue116), (com.spire.presentation.packages.sprheea)(null), (com.spire.presentation.packages.sprreea)(recoveredValue118));
                              com.spire.presentation.packages.sprelea recoveredValue121 = recoveredValue120;
                              ((com.spire.presentation.packages.sprelea)(recoveredValue121)).spr_u2520__u00AC__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                              ((com.spire.presentation.packages.sprelea)(recoveredValue121)).spr_u2594__u00AC__uFEFF__u2014_((int)(recoveredValue18));
                              boolean recoveredValue122 = ((java.util.List)(recoveredValue15)).add((java.lang.Object)(recoveredValue121));
                              ((javax.imageio.stream.ImageInputStream)(recoveredValue112)).close();
                              ((java.io.ByteArrayInputStream)(recoveredValue110)).close();
                              int recoveredValue123 = recoveredValue18 + (1);
                              recoveredValue16 = (int)(recoveredValue123);
                              int recoveredValue124 = (int)(recoveredValue123);
                              recoveredValue18 = recoveredValue124;
                              continue looprecoveredValue19;
                           }
                        } else {
                           if (recoveredValue21 != -1991225785) {
                              java.io.IOException recoveredValue135 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprftaa.spr_u2156__u201C_((java.lang.String)(("u\u0012K\u0012O\u000bN\\I\u001fO\u0012\u0000\u001aO\u000eM\u001dT\\F\u0013R\\I\u0011A\u001bE\\{"))))))))).append((int)(recoveredValue18))))).append((java.lang.String)(("]")))))).toString())));
                              throw recoveredValue135;
                           } else {
                              int recoveredValue136 = ((javax.imageio.stream.ImageInputStream)(arg0)).readInt();
                              int recoveredValue137 = recoveredValue136;
                              if (recoveredValue136 == 169478669) {
                                 com.spire.presentation.packages.sprreea recoveredValue138 = recoveredValue7[recoveredValue18];
                                 com.spire.presentation.packages.sprreea recoveredValue139 = recoveredValue138;
                                 int recoveredValue140 = ((com.spire.presentation.packages.sprreea)(recoveredValue138)).spr_u201C_;
                                 int recoveredValue141 = (recoveredValue140 - 8);
                                 byte[] recoveredValue142 = new byte[recoveredValue141];
                                 byte[] recoveredValue143 = recoveredValue142;
                                 int recoveredValue144 = ((javax.imageio.stream.ImageInputStream)(arg0)).read((byte[])(recoveredValue143));
                                 int recoveredValue145 = recoveredValue144;
                                 int recoveredValue146 = recoveredValue143.length;
                                 if (!(recoveredValue144 == recoveredValue146)) {
                                    java.io.IOException recoveredValue158 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprftaa.spr_u2156__u201C_((java.lang.String)((")N\u001dB\u0010E\\T\u0013\u0000\u000eE\u001dD\\I\u0011A\u001bE\\\u0003"))))))))).append((int)(recoveredValue18))))).append((java.lang.String)((com.spire.presentation.packages.sprbjy.spr_u2156__u201C_((java.lang.String)(("m\u0017mS#Y\"W=V(N(\u001a\u001dt\n\u001a.U J?_>I(^m^,N,"))))))))).toString())));
                                    throw recoveredValue158;
                                 }
                                 java.io.ByteArrayOutputStream recoveredValue160 = new java.io.ByteArrayOutputStream();
                                 java.io.ByteArrayOutputStream recoveredValue161 = recoveredValue160;
                                 java.io.DataOutputStream recoveredValue163 = new java.io.DataOutputStream((java.io.OutputStream)(recoveredValue161));
                                 java.io.DataOutputStream recoveredValue164 = recoveredValue163;
                                 ((java.io.DataOutputStream)(recoveredValue164)).writeInt((int)(-1991225785));
                                 ((java.io.DataOutputStream)(recoveredValue164)).writeInt((int)(218765834));
                                 ((java.io.DataOutputStream)(recoveredValue164)).write((byte[])(recoveredValue143));
                                 byte[] recoveredValue165 = ((java.io.ByteArrayOutputStream)(recoveredValue161)).toByteArray();
                                 byte[] recoveredValue166 = recoveredValue165;
                                 ((java.io.DataOutputStream)(recoveredValue164)).close();
                                 ((java.io.ByteArrayOutputStream)(recoveredValue161)).close();
                                 java.io.ByteArrayInputStream recoveredValue168 = new java.io.ByteArrayInputStream((byte[])(recoveredValue166));
                                 java.io.ByteArrayInputStream recoveredValue169 = recoveredValue168;
                                 javax.imageio.stream.ImageInputStream recoveredValue170 = javax.imageio.ImageIO.createImageInputStream((java.lang.Object)(recoveredValue168));
                                 javax.imageio.stream.ImageInputStream recoveredValue171 = recoveredValue170;
                                 javax.imageio.ImageReader recoveredValue172 = com.spire.presentation.packages.sprwiea.spr_u2503__u00AC__uFEFF__u2014_();
                                 javax.imageio.ImageReader recoveredValue173 = recoveredValue172;
                                 ((javax.imageio.ImageReader)(recoveredValue173)).setInput((java.lang.Object)(recoveredValue171));
                                 java.awt.image.BufferedImage recoveredValue174 = ((javax.imageio.ImageReader)(recoveredValue173)).read((int)(0));
                                 java.awt.image.BufferedImage recoveredValue175 = recoveredValue174;
                                 com.spire.presentation.packages.sprreea recoveredValue176 = recoveredValue7[recoveredValue18];
                                 com.spire.presentation.packages.sprreea recoveredValue177 = recoveredValue176;
                                 com.spire.presentation.packages.sprelea recoveredValue179 = new com.spire.presentation.packages.sprelea((java.awt.image.BufferedImage)(recoveredValue175), (com.spire.presentation.packages.sprheea)(null), (com.spire.presentation.packages.sprreea)(recoveredValue177));
                                 com.spire.presentation.packages.sprelea recoveredValue180 = recoveredValue179;
                                 ((com.spire.presentation.packages.sprelea)(recoveredValue180)).spr_u2520__u00AC__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                 ((com.spire.presentation.packages.sprelea)(recoveredValue180)).spr_u2594__u00AC__uFEFF__u2014_((int)(recoveredValue18));
                                 boolean recoveredValue181 = ((java.util.List)(recoveredValue15)).add((java.lang.Object)(recoveredValue180));
                                 ((javax.imageio.stream.ImageInputStream)(recoveredValue171)).close();
                                 ((java.io.ByteArrayInputStream)(recoveredValue169)).close();
                                 int recoveredValue182 = recoveredValue18 + (1);
                                 recoveredValue16 = (int)(recoveredValue182);
                                 int recoveredValue183 = (int)(recoveredValue182);
                                 recoveredValue18 = recoveredValue183;
                                 continue looprecoveredValue19;
                              } else {
                                 if (!(recoveredValue137 == 218765834)) {
                                    java.io.IOException recoveredValue192 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbjy.spr_u2156__u201C_((java.lang.String)(("o#H(Y\"]#S7_)\u001a$Y\"Tm\\\"H [9\u001a+U?\u001a$W,](\u001an"))))))))).append((int)(recoveredValue18))))).toString())));
                                    throw recoveredValue192;
                                 }
                                 com.spire.presentation.packages.sprreea recoveredValue193 = recoveredValue7[recoveredValue18];
                                 com.spire.presentation.packages.sprreea recoveredValue194 = recoveredValue193;
                                 int recoveredValue195 = ((com.spire.presentation.packages.sprreea)(recoveredValue193)).spr_u201C_;
                                 int recoveredValue196 = (recoveredValue195 - 8);
                                 byte[] recoveredValue197 = new byte[recoveredValue196];
                                 byte[] recoveredValue198 = recoveredValue197;
                                 int recoveredValue199 = ((javax.imageio.stream.ImageInputStream)(arg0)).read((byte[])(recoveredValue198));
                                 int recoveredValue200 = recoveredValue199;
                                 int recoveredValue201 = recoveredValue198.length;
                                 if (!(recoveredValue199 == recoveredValue201)) {
                                    java.io.IOException recoveredValue213 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprftaa.spr_u2156__u201C_((java.lang.String)((")N\u001dB\u0010E\\T\u0013\u0000\u000eE\u001dD\\I\u0011A\u001bE\\\u0003"))))))))).append((int)(recoveredValue18))))).append((java.lang.String)((com.spire.presentation.packages.sprbjy.spr_u2156__u201C_((java.lang.String)(("m\u0017mS#Y\"W=V(N(\u001a\u001dt\n\u001a.U J?_>I(^m^,N,"))))))))).toString())));
                                    throw recoveredValue213;
                                 }
                                 java.io.ByteArrayOutputStream recoveredValue215 = new java.io.ByteArrayOutputStream();
                                 java.io.ByteArrayOutputStream recoveredValue216 = recoveredValue215;
                                 java.io.DataOutputStream recoveredValue218 = new java.io.DataOutputStream((java.io.OutputStream)(recoveredValue216));
                                 java.io.DataOutputStream recoveredValue219 = recoveredValue218;
                                 ((java.io.DataOutputStream)(recoveredValue219)).writeInt((int)(-1991225785));
                                 ((java.io.DataOutputStream)(recoveredValue219)).writeInt((int)(218765834));
                                 ((java.io.DataOutputStream)(recoveredValue219)).write((byte[])(recoveredValue198));
                                 byte[] recoveredValue220 = ((java.io.ByteArrayOutputStream)(recoveredValue216)).toByteArray();
                                 byte[] recoveredValue221 = recoveredValue220;
                                 ((java.io.DataOutputStream)(recoveredValue219)).close();
                                 ((java.io.ByteArrayOutputStream)(recoveredValue216)).close();
                                 java.io.ByteArrayInputStream recoveredValue223 = new java.io.ByteArrayInputStream((byte[])(recoveredValue221));
                                 java.io.ByteArrayInputStream recoveredValue224 = recoveredValue223;
                                 javax.imageio.stream.ImageInputStream recoveredValue225 = javax.imageio.ImageIO.createImageInputStream((java.lang.Object)(recoveredValue223));
                                 javax.imageio.stream.ImageInputStream recoveredValue226 = recoveredValue225;
                                 javax.imageio.ImageReader recoveredValue227 = com.spire.presentation.packages.sprwiea.spr_u2503__u00AC__uFEFF__u2014_();
                                 javax.imageio.ImageReader recoveredValue228 = recoveredValue227;
                                 ((javax.imageio.ImageReader)(recoveredValue228)).setInput((java.lang.Object)(recoveredValue226));
                                 java.awt.image.BufferedImage recoveredValue229 = ((javax.imageio.ImageReader)(recoveredValue228)).read((int)(0));
                                 java.awt.image.BufferedImage recoveredValue230 = recoveredValue229;
                                 com.spire.presentation.packages.sprreea recoveredValue231 = recoveredValue7[recoveredValue18];
                                 com.spire.presentation.packages.sprreea recoveredValue232 = recoveredValue231;
                                 com.spire.presentation.packages.sprelea recoveredValue234 = new com.spire.presentation.packages.sprelea((java.awt.image.BufferedImage)(recoveredValue230), (com.spire.presentation.packages.sprheea)(null), (com.spire.presentation.packages.sprreea)(recoveredValue232));
                                 com.spire.presentation.packages.sprelea recoveredValue235 = recoveredValue234;
                                 ((com.spire.presentation.packages.sprelea)(recoveredValue235)).spr_u2520__u00AC__uFEFF__u2014_((boolean)(((1 & 1) != 0)));
                                 ((com.spire.presentation.packages.sprelea)(recoveredValue235)).spr_u2594__u00AC__uFEFF__u2014_((int)(recoveredValue18));
                                 boolean recoveredValue236 = ((java.util.List)(recoveredValue15)).add((java.lang.Object)(recoveredValue235));
                                 ((javax.imageio.stream.ImageInputStream)(recoveredValue226)).close();
                                 ((java.io.ByteArrayInputStream)(recoveredValue224)).close();
                                 int recoveredValue237 = recoveredValue18 + (1);
                                 recoveredValue16 = (int)(recoveredValue237);
                                 int recoveredValue238 = (int)(recoveredValue237);
                                 recoveredValue18 = recoveredValue238;
                                 continue looprecoveredValue19;
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprheea recoveredValue239 = com.spire.presentation.packages.spraeea.spr_u2509__u00A9__uFEFF__u2014_((javax.imageio.stream.ImageInputStream)(arg0), (int)(recoveredValue21));
                        com.spire.presentation.packages.sprheea recoveredValue240 = recoveredValue239;
                        com.spire.presentation.packages.sprheea recoveredValue241 = ((com.spire.presentation.packages.sprheea)(recoveredValue239)).spr_u322E__u20DE__u2013_();
                        com.spire.presentation.packages.sprheea recoveredValue242 = recoveredValue241;
                        int recoveredValue243 = ((com.spire.presentation.packages.sprheea)(recoveredValue240)).spr_u2020_;
                        int recoveredValue244 = (recoveredValue243 / 2);
                        ((com.spire.presentation.packages.sprheea)(recoveredValue241)).spr_u2020_ = recoveredValue244;
                        com.spire.presentation.packages.sprheea recoveredValue245 = ((com.spire.presentation.packages.sprheea)(recoveredValue240)).spr_u322E__u20DE__u2013_();
                        com.spire.presentation.packages.sprheea recoveredValue246 = recoveredValue245;
                        int recoveredValue247 = ((com.spire.presentation.packages.sprheea)(recoveredValue242)).spr_u2020_;
                        ((com.spire.presentation.packages.sprheea)(recoveredValue246)).spr_u2020_ = recoveredValue247;
                        ((com.spire.presentation.packages.sprheea)(recoveredValue242)).spr_u2022_ = (short)(1);
                        ((com.spire.presentation.packages.sprheea)(recoveredValue242)).spr_u203C_ = 2;
                        java.awt.image.BufferedImage recoveredValue248 = com.spire.presentation.packages.spraeea.spr_u2588__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprheea)(recoveredValue245), (javax.imageio.stream.ImageInputStream)(arg0), (boolean)(((1 & 1) != 0)));
                        java.awt.image.BufferedImage recoveredValue249 = recoveredValue248;
                        java.awt.image.BufferedImage recoveredValue253 = new java.awt.image.BufferedImage((int)((((com.spire.presentation.packages.sprheea)(recoveredValue246)).spr_u201C_)), (int)((((com.spire.presentation.packages.sprheea)(recoveredValue246)).spr_u2020_)), (int)(2));
                        java.awt.image.BufferedImage recoveredValue254 = recoveredValue253;
                        com.spire.presentation.packages.sprenea[] recoveredValue255 = new com.spire.presentation.packages.sprenea[2];
                        com.spire.presentation.packages.sprenea recoveredValue257 = new com.spire.presentation.packages.sprenea((int)(255), (int)(255), (int)(255), (int)(255));
                        ((java.lang.Object[])(recoveredValue255))[0] = recoveredValue257;
                        com.spire.presentation.packages.sprenea recoveredValue259 = new com.spire.presentation.packages.sprenea((int)(0), (int)(0), (int)(0), (int)(0));
                        ((java.lang.Object[])(recoveredValue255))[1] = recoveredValue259;
                        com.spire.presentation.packages.sprenea[] recoveredValue260 = recoveredValue255;
                        short recoveredValue261 = ((com.spire.presentation.packages.sprheea)(recoveredValue240)).spr_u2022_;
                        if (recoveredValue261 != 32) {
                           java.awt.image.BufferedImage recoveredValue262 = com.spire.presentation.packages.spraeea.spr_u233A__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprheea)(recoveredValue242), (javax.imageio.stream.ImageInputStream)(arg0), (com.spire.presentation.packages.sprenea[])(recoveredValue260), (boolean)(((1 & 1) != 0)));
                           java.awt.image.BufferedImage recoveredValue263 = recoveredValue262;
                           java.awt.image.WritableRaster recoveredValue264 = ((java.awt.image.BufferedImage)(recoveredValue249)).getRaster();
                           java.awt.image.WritableRaster recoveredValue265 = recoveredValue264;
                           java.awt.image.WritableRaster recoveredValue266 = ((java.awt.image.BufferedImage)(recoveredValue254)).getRaster();
                           java.awt.image.WritableRaster recoveredValue267 = recoveredValue266;
                           java.awt.image.WritableRaster recoveredValue268 = ((java.awt.image.BufferedImage)(recoveredValue254)).getAlphaRaster();
                           java.awt.image.WritableRaster recoveredValue269 = recoveredValue268;
                           java.awt.image.WritableRaster recoveredValue270 = ((java.awt.image.BufferedImage)(recoveredValue263)).getRaster();
                           java.awt.image.WritableRaster recoveredValue271 = recoveredValue270;
                           int recoveredValue272 = 0;
                           int recoveredValue273 = (int)(recoveredValue272);
                           int recoveredValue274 = (int)(0);
                           looprecoveredValue275: while (true) {
                              int recoveredValue276 = ((com.spire.presentation.packages.sprheea)(recoveredValue246)).spr_u2020_;
                              if (recoveredValue274 >= recoveredValue276) {
                                 com.spire.presentation.packages.sprreea recoveredValue277 = recoveredValue7[recoveredValue18];
                                 com.spire.presentation.packages.sprreea recoveredValue278 = recoveredValue277;
                                 com.spire.presentation.packages.sprelea recoveredValue280 = new com.spire.presentation.packages.sprelea((java.awt.image.BufferedImage)(recoveredValue254), (com.spire.presentation.packages.sprheea)(recoveredValue240), (com.spire.presentation.packages.sprreea)(recoveredValue278));
                                 com.spire.presentation.packages.sprelea recoveredValue281 = recoveredValue280;
                                 ((com.spire.presentation.packages.sprelea)(recoveredValue281)).spr_u2520__u00AC__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
                                 ((com.spire.presentation.packages.sprelea)(recoveredValue281)).spr_u2594__u00AC__uFEFF__u2014_((int)(recoveredValue18));
                                 boolean recoveredValue282 = ((java.util.List)(recoveredValue15)).add((java.lang.Object)(recoveredValue281));
                                 int recoveredValue283 = recoveredValue18 + (1);
                                 recoveredValue16 = (int)(recoveredValue283);
                                 int recoveredValue284 = (int)(recoveredValue283);
                                 recoveredValue18 = recoveredValue284;
                                 continue looprecoveredValue19;
                              } else {
                                 int recoveredValue285 = 0;
                                 int recoveredValue286 = (int)(recoveredValue285);
                                 int recoveredValue287 = (int)(0);
                                 looprecoveredValue288: while (true) {
                                    int recoveredValue289 = ((com.spire.presentation.packages.sprheea)(recoveredValue246)).spr_u201C_;
                                    if (recoveredValue287 >= recoveredValue289) {
                                       int recoveredValue290 = recoveredValue273 + (1);
                                       int recoveredValue291 = (int)(recoveredValue290);
                                       int recoveredValue292 = (int)(recoveredValue290);
                                       recoveredValue273 = recoveredValue291;
                                       recoveredValue274 = recoveredValue292;
                                       continue looprecoveredValue275;
                                    } else {
                                       int recoveredValue293 = ((java.awt.image.BufferedImage)(recoveredValue249)).getRGB((int)(recoveredValue286), (int)(recoveredValue273));
                                       int recoveredValue294 = recoveredValue293;
                                       int recoveredValue295 = (recoveredValue293 >> 16);
                                       int recoveredValue296 = (recoveredValue295 & 255);
                                       int recoveredValue297 = recoveredValue296;
                                       int recoveredValue298 = (recoveredValue294 >> 8);
                                       int recoveredValue299 = (recoveredValue298 & 255);
                                       int recoveredValue300 = recoveredValue299;
                                       int recoveredValue301 = (recoveredValue294 & 255);
                                       int recoveredValue302 = recoveredValue301;
                                       ((java.awt.image.WritableRaster)(recoveredValue267)).setSample((int)(recoveredValue286), (int)(recoveredValue273), (int)(0), (int)(recoveredValue297));
                                       ((java.awt.image.WritableRaster)(recoveredValue267)).setSample((int)(recoveredValue286), (int)(recoveredValue273), (int)(1), (int)(recoveredValue300));
                                       ((java.awt.image.WritableRaster)(recoveredValue267)).setSample((int)(recoveredValue286), (int)(recoveredValue273), (int)(2), (int)(recoveredValue302));
                                       int recoveredValue303 = ((java.awt.image.BufferedImage)(recoveredValue263)).getRGB((int)(recoveredValue286), (int)(recoveredValue273));
                                       int recoveredValue304 = recoveredValue303;
                                       int recoveredValue305 = recoveredValue286 + (1);
                                       ((java.awt.image.WritableRaster)(recoveredValue269)).setSample((int)(recoveredValue286), (int)(recoveredValue273), (int)(0), (int)(recoveredValue304));
                                       int recoveredValue306 = (int)(recoveredValue305);
                                       int recoveredValue307 = (int)(recoveredValue305);
                                       recoveredValue286 = recoveredValue306;
                                       recoveredValue287 = recoveredValue307;
                                       continue looprecoveredValue288;
                                    }
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprreea recoveredValue308 = recoveredValue7[recoveredValue18];
                           int recoveredValue309 = ((com.spire.presentation.packages.sprreea)(recoveredValue308)).spr_u201C_;
                           int recoveredValue310 = recoveredValue309;
                           int recoveredValue311 = ((com.spire.presentation.packages.sprheea)(recoveredValue240)).spr_u00A9_;
                           int recoveredValue312 = recoveredValue311;
                           int recoveredValue313 = ((com.spire.presentation.packages.sprheea)(recoveredValue246)).spr_u201C_;
                           int recoveredValue314 = ((com.spire.presentation.packages.sprheea)(recoveredValue246)).spr_u2020_;
                           int recoveredValue315 = (recoveredValue313 * recoveredValue314);
                           int recoveredValue316 = (recoveredValue315 * 4);
                           int recoveredValue317 = recoveredValue316;
                           int recoveredValue318 = (recoveredValue310 - recoveredValue312);
                           int recoveredValue319 = (recoveredValue318 - recoveredValue317);
                           int recoveredValue320 = recoveredValue319;
                           int recoveredValue321 = ((javax.imageio.stream.ImageInputStream)(arg0)).skipBytes((int)(recoveredValue319));
                           int recoveredValue322 = recoveredValue321;
                           int recoveredValue323 = recoveredValue320;
                           int recoveredValue324 = (int)(recoveredValue322);
                           int recoveredValue325 = (int)(recoveredValue323);
                           int recoveredValue326 = (int)(recoveredValue322);
                           looprecoveredValue327: while (true) {
                              if (recoveredValue326 >= recoveredValue325) {
                                 java.awt.image.WritableRaster recoveredValue328 = ((java.awt.image.BufferedImage)(recoveredValue249)).getRaster();
                                 java.awt.image.WritableRaster recoveredValue329 = recoveredValue328;
                                 java.awt.image.WritableRaster recoveredValue330 = ((java.awt.image.BufferedImage)(recoveredValue249)).getAlphaRaster();
                                 java.awt.image.WritableRaster recoveredValue331 = recoveredValue330;
                                 java.awt.image.WritableRaster recoveredValue332 = ((java.awt.image.BufferedImage)(recoveredValue254)).getRaster();
                                 java.awt.image.WritableRaster recoveredValue333 = recoveredValue332;
                                 java.awt.image.WritableRaster recoveredValue334 = ((java.awt.image.BufferedImage)(recoveredValue254)).getAlphaRaster();
                                 java.awt.image.WritableRaster recoveredValue335 = recoveredValue334;
                                 int recoveredValue336 = ((com.spire.presentation.packages.sprheea)(recoveredValue246)).spr_u2020_;
                                 int recoveredValue337 = (recoveredValue336 - 1);
                                 int recoveredValue338 = recoveredValue337;
                                 int recoveredValue339 = (int)(recoveredValue338);
                                 int recoveredValue340 = (int)(recoveredValue337);
                                 looprecoveredValue341: while (true) {
                                    if (recoveredValue340 < 0) {
                                       com.spire.presentation.packages.sprreea recoveredValue342 = recoveredValue7[recoveredValue18];
                                       com.spire.presentation.packages.sprreea recoveredValue343 = recoveredValue342;
                                       com.spire.presentation.packages.sprelea recoveredValue345 = new com.spire.presentation.packages.sprelea((java.awt.image.BufferedImage)(recoveredValue254), (com.spire.presentation.packages.sprheea)(recoveredValue240), (com.spire.presentation.packages.sprreea)(recoveredValue343));
                                       com.spire.presentation.packages.sprelea recoveredValue346 = recoveredValue345;
                                       ((com.spire.presentation.packages.sprelea)(recoveredValue346)).spr_u2520__u00AC__uFEFF__u2014_((boolean)(((0 & 1) != 0)));
                                       ((com.spire.presentation.packages.sprelea)(recoveredValue346)).spr_u2594__u00AC__uFEFF__u2014_((int)(recoveredValue18));
                                       boolean recoveredValue347 = ((java.util.List)(recoveredValue15)).add((java.lang.Object)(recoveredValue346));
                                       int recoveredValue348 = recoveredValue18 + (1);
                                       recoveredValue16 = (int)(recoveredValue348);
                                       int recoveredValue349 = (int)(recoveredValue348);
                                       recoveredValue18 = recoveredValue349;
                                       continue looprecoveredValue19;
                                    } else {
                                       int recoveredValue350 = 0;
                                       int recoveredValue351 = (int)(recoveredValue350);
                                       int recoveredValue352 = (int)(0);
                                       looprecoveredValue353: while (true) {
                                          int recoveredValue354 = ((com.spire.presentation.packages.sprheea)(recoveredValue246)).spr_u201C_;
                                          if (recoveredValue352 >= recoveredValue354) {
                                             int recoveredValue355 = recoveredValue339 + (-1);
                                             int recoveredValue356 = (int)(recoveredValue355);
                                             int recoveredValue357 = (int)(recoveredValue355);
                                             recoveredValue339 = recoveredValue356;
                                             recoveredValue340 = recoveredValue357;
                                             continue looprecoveredValue341;
                                          } else {
                                             int recoveredValue358 = ((java.awt.image.WritableRaster)(recoveredValue329)).getSample((int)(recoveredValue351), (int)(recoveredValue339), (int)(0));
                                             int recoveredValue359 = recoveredValue358;
                                             int recoveredValue360 = ((java.awt.image.WritableRaster)(recoveredValue329)).getSample((int)(recoveredValue351), (int)(recoveredValue339), (int)(1));
                                             int recoveredValue361 = recoveredValue360;
                                             int recoveredValue362 = ((java.awt.image.WritableRaster)(recoveredValue329)).getSample((int)(recoveredValue351), (int)(recoveredValue339), (int)(2));
                                             int recoveredValue363 = recoveredValue362;
                                             if (recoveredValue331 == null) {
                                                int recoveredValue364 = 0;
                                                ((java.awt.image.WritableRaster)(recoveredValue333)).setSample((int)(recoveredValue351), (int)(recoveredValue339), (int)(0), (int)(recoveredValue359));
                                                ((java.awt.image.WritableRaster)(recoveredValue333)).setSample((int)(recoveredValue351), (int)(recoveredValue339), (int)(1), (int)(recoveredValue361));
                                                ((java.awt.image.WritableRaster)(recoveredValue333)).setSample((int)(recoveredValue351), (int)(recoveredValue339), (int)(2), (int)(recoveredValue363));
                                                if (recoveredValue335 == null) {
                                                   int recoveredValue365 = recoveredValue351 + (1);
                                                   int recoveredValue366 = (int)(recoveredValue365);
                                                   int recoveredValue367 = (int)(recoveredValue365);
                                                   recoveredValue351 = recoveredValue366;
                                                   recoveredValue352 = recoveredValue367;
                                                   continue looprecoveredValue353;
                                                } else {
                                                   ((java.awt.image.WritableRaster)(recoveredValue335)).setSample((int)(recoveredValue351), (int)(recoveredValue339), (int)(0), (int)(recoveredValue364));
                                                   int recoveredValue368 = recoveredValue351 + (1);
                                                   int recoveredValue369 = (int)(recoveredValue368);
                                                   int recoveredValue370 = (int)(recoveredValue368);
                                                   recoveredValue351 = recoveredValue369;
                                                   recoveredValue352 = recoveredValue370;
                                                   continue looprecoveredValue353;
                                                }
                                             } else {
                                                int recoveredValue371 = ((java.awt.image.WritableRaster)(recoveredValue331)).getSample((int)(recoveredValue351), (int)(recoveredValue339), (int)(0));
                                                int recoveredValue372 = recoveredValue371;
                                                ((java.awt.image.WritableRaster)(recoveredValue333)).setSample((int)(recoveredValue351), (int)(recoveredValue339), (int)(0), (int)(recoveredValue359));
                                                ((java.awt.image.WritableRaster)(recoveredValue333)).setSample((int)(recoveredValue351), (int)(recoveredValue339), (int)(1), (int)(recoveredValue361));
                                                ((java.awt.image.WritableRaster)(recoveredValue333)).setSample((int)(recoveredValue351), (int)(recoveredValue339), (int)(2), (int)(recoveredValue363));
                                                if (recoveredValue335 == null) {
                                                   int recoveredValue373 = recoveredValue351 + (1);
                                                   int recoveredValue374 = (int)(recoveredValue373);
                                                   int recoveredValue375 = (int)(recoveredValue373);
                                                   recoveredValue351 = recoveredValue374;
                                                   recoveredValue352 = recoveredValue375;
                                                   continue looprecoveredValue353;
                                                } else {
                                                   ((java.awt.image.WritableRaster)(recoveredValue335)).setSample((int)(recoveredValue351), (int)(recoveredValue339), (int)(0), (int)(recoveredValue372));
                                                   int recoveredValue376 = recoveredValue351 + (1);
                                                   int recoveredValue377 = (int)(recoveredValue376);
                                                   int recoveredValue378 = (int)(recoveredValue376);
                                                   recoveredValue351 = recoveredValue377;
                                                   recoveredValue352 = recoveredValue378;
                                                   continue looprecoveredValue353;
                                                }
                                             }
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 if (!(recoveredValue324 >= 0)) {
                                    java.io.IOException recoveredValue382 = new java.io.IOException((java.lang.String)((com.spire.presentation.packages.sprftaa.spr_u2156__u201C_((java.lang.String)(("f\u001dI\u0010E\u0018\u0000\bO\\R\u0019A\u0018\u0000'S\u0017I\f}"))))));
                                    throw recoveredValue382;
                                 }
                                 int recoveredValue383 = (recoveredValue320 - recoveredValue324);
                                 int recoveredValue384 = recoveredValue383;
                                 int recoveredValue385 = ((javax.imageio.stream.ImageInputStream)(arg0)).skipBytes((int)(recoveredValue384));
                                 int recoveredValue386 = recoveredValue385;
                                 int recoveredValue387 = (int)(recoveredValue386);
                                 int recoveredValue388 = (int)(recoveredValue384);
                                 int recoveredValue389 = (int)(recoveredValue385);
                                 recoveredValue324 = recoveredValue387;
                                 recoveredValue325 = recoveredValue388;
                                 recoveredValue326 = recoveredValue389;
                                 continue looprecoveredValue327;
                              }
                           }
                        }
                     }
                  }
               }
            } catch (java.io.IOException recoveredValue390) {
               int recoveredValue391 = recoveredValue16;
               java.io.IOException recoveredValue402 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprbjy.spr_u2156__u201C_((java.lang.String)(("\u000e[#T\"NmH([)\u001a$W,](\u001a\u0016"))))))))).append((int)(recoveredValue391))))).append((java.lang.String)(("]")))))).toString())));
               throw recoveredValue402;
            }
         } else {
            com.spire.presentation.packages.sprreea recoveredValue404 = new com.spire.presentation.packages.sprreea((javax.imageio.stream.ImageInputStream)(arg0));
            ((java.lang.Object[])(recoveredValue7))[recoveredValue9] = recoveredValue404;
            int recoveredValue405 = (recoveredValue9 + 1);
            short recoveredValue406 = (short)(recoveredValue405);
            short recoveredValue407 = recoveredValue406;
            int recoveredValue408 = (int)(recoveredValue407);
            int recoveredValue409 = (int)(recoveredValue406);
            recoveredValue9 = recoveredValue408;
            recoveredValue10 = recoveredValue409;
            continue looprecoveredValue11;
         }
      }
   }

   private static javax.imageio.ImageReader spr_u2503__u00AC__uFEFF__u2014_() {
      java.lang.Object recoveredValue0 = null;
      java.lang.String recoveredValue1 = "png";
      java.util.Iterator recoveredValue2 = javax.imageio.ImageIO.getImageReadersByFormatName((java.lang.String)(recoveredValue1));
      java.util.Iterator recoveredValue3 = recoveredValue2;
      boolean recoveredValue4 = ((java.util.Iterator)(recoveredValue2)).hasNext();
      if ((recoveredValue4 ? 1 : 0) == 0) {
         return (javax.imageio.ImageReader)((javax.imageio.ImageReader)(recoveredValue0));
      } else {
         java.lang.Object recoveredValue5 = ((java.util.Iterator)(recoveredValue3)).next();
         javax.imageio.ImageReader recoveredValue6 = (javax.imageio.ImageReader)((java.lang.Object)(recoveredValue5));
         javax.imageio.ImageReader recoveredValue7 = recoveredValue6;
         return (javax.imageio.ImageReader)(recoveredValue7);
      }
   }
}
