package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class sprjsfa {
   public static void spr_u322F__u20E0__u2021__uFEFF__u2014_/* $VF was: spr㈯⃠‡﻿— */(byte[] abyte, int i, Rectangle rectangle) {
      int j = i + 2;
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)(rectangle.y + rectangle.height));
      i = j + 2;
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, (short)(rectangle.x + rectangle.width));
      int k = i + 2;
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)rectangle.y);
      i = k + 2;
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k, (short)rectangle.x);
   }

   public static Dimension spr_u251F__u2021__uFEFF__u2014_/* $VF was: spr┟‡﻿— */(byte[] abyte, int i) {
      return new Dimension(spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i), spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 2));
   }

   public static long spr_u06E9__u2020__uFEFF__u2014_/* $VF was: spr۩†﻿— */(byte[] abyte, int i) {
      long j = spr_u2440__u2021__uFEFF__u2014_/* $VF was: spr⑀‡﻿— */(abyte, i);
      long k = spr_u2440__u2021__uFEFF__u2014_/* $VF was: spr⑀‡﻿— */(abyte, ++i);
      long l = spr_u2440__u2021__uFEFF__u2014_/* $VF was: spr⑀‡﻿— */(abyte, ++i);
      long i1 = spr_u2440__u2021__uFEFF__u2014_/* $VF was: spr⑀‡﻿— */(abyte, ++i);
      return j | k << 8 | l << 16 | i1 << 24;
   }

   public static Point spr_u2513__u2020__uFEFF__u2014_/* $VF was: spr┓†﻿— */(byte[] abyte, int i) {
      return new Point(spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i), spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 2));
   }

   public static void spr_u2536__u2021__uFEFF__u2014_/* $VF was: spr┶‡﻿— */(byte[] abyte, int i, Dimension dimension) {
      int j = i + 2;
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)dimension.height);
      i = j + 2;
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, (short)dimension.width);
   }

   public static Color spr_u252B__u2020__uFEFF__u2014_/* $VF was: spr┫†﻿— */(byte[] abyte, int i) {
      return new Color(spr_u2440__u2021__uFEFF__u2014_/* $VF was: spr⑀‡﻿— */(abyte, i), spr_u2440__u2021__uFEFF__u2014_/* $VF was: spr⑀‡﻿— */(abyte, i + 1), spr_u2440__u2021__uFEFF__u2014_/* $VF was: spr⑀‡﻿— */(abyte, i + 2), 255);
   }

   public static void spr_u2530__u2021__uFEFF__u2014_/* $VF was: spr┰‡﻿— */(byte[] abyte, int i, Point point) {
      int j = i + 2;
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)point.x);
      i = j + 2;
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, (short)point.y);
   }

   public static Dimension spr_u2506__u2020__uFEFF__u2014_/* $VF was: spr┆†﻿— */(byte[] abyte, int i) {
      return new Dimension(spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i), spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i + 4));
   }

   public static void spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(byte[] abyte, int i, short j) {
      abyte[i] = (byte)(j & 0xFF);
      abyte[i + 1] = (byte)(j >> 8);
   }

   public static void spr_u2522__u2020__uFEFF__u2014_/* $VF was: spr┢†﻿— */(byte[] abyte, int i, AffineTransform affinetransform) {
      ByteBuffer bytebuffer;
      (bytebuffer = ByteBuffer.wrap(abyte, i, 24).order(ByteOrder.LITTLE_ENDIAN)).putFloat((float)affinetransform.getScaleX());
      bytebuffer.putFloat((float)affinetransform.getShearY());
      bytebuffer.putFloat((float)affinetransform.getShearX());
      bytebuffer.putFloat((float)affinetransform.getScaleY());
      bytebuffer.putFloat((float)affinetransform.getTranslateX());
      bytebuffer.putFloat((float)affinetransform.getTranslateY());
   }

   public static void spr_u253F__u2021__uFEFF__u2014_/* $VF was: spr┿‡﻿— */(byte[] abyte, int i, Color color) {
      int l = i;
      byte b2 = (byte)color.getRed();
      i++;
      abyte[l] = b2;
      int k = i;
      byte b1 = (byte)color.getGreen();
      i++;
      abyte[k] = b1;
      int j = i;
      byte b0 = (byte)color.getBlue();
      i++;
      abyte[j] = b0;
      abyte[i] = 0;
   }

   public static int spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(byte[] abyte, int i) {
      int j = spr_u2440__u2021__uFEFF__u2014_/* $VF was: spr⑀‡﻿— */(abyte, i);
      int k = spr_u2440__u2021__uFEFF__u2014_/* $VF was: spr⑀‡﻿— */(abyte, ++i);
      int l = spr_u2440__u2021__uFEFF__u2014_/* $VF was: spr⑀‡﻿— */(abyte, ++i);
      int i1 = spr_u2440__u2021__uFEFF__u2014_/* $VF was: spr⑀‡﻿— */(abyte, ++i);
      return j | k << 8 | l << 16 | i1 << 24;
   }

   public static void spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(byte[] abyte, int i, Point point) {
      int j = i + 4;
      spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, point.x);
      i = j + 4;
      spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j, point.y);
   }

   public static void spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(byte[] abyte, int i, int j) {
      abyte[i] = (byte)(j & 0xFF);
      abyte[i + 1] = (byte)(j >> 8);
      abyte[i + 2] = (byte)(j >> 16);
      abyte[i + 3] = (byte)(j >> 24);
   }

   public static int spr_u2592__u2021__uFEFF__u2014_/* $VF was: spr▒‡﻿— */(int i) {
      int j = i & 1;
      return i + j;
   }

   public static void spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(byte[] abyte, int i, Rectangle rectangle) {
      int j = i + 4;
      spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, rectangle.x);
      i = j + 4;
      spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j, rectangle.y);
      int k = i + 4;
      spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, rectangle.x + rectangle.width);
      i = k + 4;
      spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, k, rectangle.y + rectangle.height);
   }

   public static int spr_u2440__u2021__uFEFF__u2014_/* $VF was: spr⑀‡﻿— */(byte[] abyte, int i) {
      short short1;
      if ((short1 = abyte[i]) < 0) {
         short1 += 256;
      }

      return short1;
   }

   public static void spr_u2510__u2020__uFEFF__u2014_/* $VF was: spr┐†﻿— */(byte[] abyte, int i, Dimension dimension) {
      int j = i + 4;
      spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, dimension.width);
      i = j + 4;
      spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j, dimension.height);
   }

   public static Rectangle spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(byte[] abyte, int i) {
      int j = spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      int k = spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i + 4);
      int l = spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i + 8);
      int i1 = spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i + 12);
      return new Rectangle(j, k, l - j, i1 - k);
   }

   public static int spr_u215F__u2021__uFEFF__u2014_/* $VF was: spr⅟‡﻿— */(int i) {
      int j;
      return (j = i & 3) == 0 ? i : i + 4 - j;
   }

   public static Point spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(byte[] abyte, int i) {
      return new Point(spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i), spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i + 4));
   }

   public static AffineTransform spr_u2446__u2021__uFEFF__u2014_/* $VF was: spr⑆‡﻿— */(byte[] abyte, int i) {
      ByteBuffer bytebuffer = ByteBuffer.wrap(abyte, i, 24).order(ByteOrder.LITTLE_ENDIAN);
      float f = bytebuffer.getFloat();
      float f1 = bytebuffer.getFloat();
      float f2 = bytebuffer.getFloat();
      float f3 = bytebuffer.getFloat();
      float f4 = bytebuffer.getFloat();
      float f5 = bytebuffer.getFloat();
      return new AffineTransform(f, f1, f2, f3, f4, f5);
   }

   public static short spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(byte[] abyte, int i) {
      int j = spr_u2440__u2021__uFEFF__u2014_/* $VF was: spr⑀‡﻿— */(abyte, i);
      int k = spr_u2440__u2021__uFEFF__u2014_/* $VF was: spr⑀‡﻿— */(abyte, ++i);
      return (short)(j | k << 8);
   }

   public static void spr_u2540__u2020__uFEFF__u2014_/* $VF was: spr╀†﻿— */(byte[] abyte, int i, Point point) {
      int j = i + 2;
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)point.y);
      i = j + 2;
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, (short)point.x);
   }

   public static void spr_u2544__u2020__uFEFF__u2014_/* $VF was: spr╄†﻿— */(byte[] abyte, int i, Rectangle rectangle) {
      int j = i + 2;
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)rectangle.x);
      i = j + 2;
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, (short)rectangle.y);
      int k = i + 2;
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)(rectangle.x + rectangle.width));
      i = k + 2;
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k, (short)(rectangle.y + rectangle.height));
   }

   public static void spr_u2022__u2020__uFEFF__u2014_/* $VF was: spr•†﻿— */(byte[] abyte, int i, Dimension dimension) {
      int j = i + 2;
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)dimension.width);
      i = j + 2;
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, (short)dimension.height);
   }

   public static int spr_u2516__u2020__uFEFF__u2014_/* $VF was: spr┖†﻿— */(byte[] abyte, int i) {
      int j = spr_u2440__u2021__uFEFF__u2014_/* $VF was: spr⑀‡﻿— */(abyte, i);
      int k = spr_u2440__u2021__uFEFF__u2014_/* $VF was: spr⑀‡﻿— */(abyte, ++i);
      return j | k << 8;
   }

   public static Rectangle spr_u322C__u20DD__u2021__uFEFF__u2014_/* $VF was: spr㈬⃝‡﻿— */(byte[] abyte, int i) {
      short short1 = spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      short short2 = spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 2);
      short short3 = spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 4);
      short short4 = spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 6);
      return new Rectangle(short1, short2, short3 - short1, short4 - short2);
   }

   public static void spr_u2544__u2021__uFEFF__u2014_/* $VF was: spr╄‡﻿— */(byte[] abyte, int i, char j) {
      spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)j);
   }

   public static char spr_u250A__u2020__uFEFF__u2014_/* $VF was: spr┊†﻿— */(byte[] abyte, int i) {
      return (char)spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
   }
}
