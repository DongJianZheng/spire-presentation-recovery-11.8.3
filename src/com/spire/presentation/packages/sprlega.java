package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.image.BufferedImage;

public final class sprlega implements Cloneable {
   public int spr_u00A9_;
   public static final int spr_u2019_ = 1;
   public int spr_u00B6_;
   public sprvofa spr_u201C_;
   public Rectangle spr_u2018_;
   public static final int spr_u2020_ = 0;
   public BufferedImage spr_u2026_;
   public Point[] spr_u203C_;
   public Color spr_u201D_;
   public Color[] spr_u2031_;

   private sprlega(int type, Color color, sprvofa brush, BufferedImage image, Rectangle bounds) {
      this.spr_u00B6_ = 0;
      this.spr_u00A9_ = type;
      this.spr_u201D_ = color;
      this.spr_u201C_ = brush;
      this.spr_u2026_ = image;
      this.spr_u2018_ = bounds;
   }

   public static sprlega spr_u253A__u2046__uFEFF__u2014_/* $VF was: spr┺⁆﻿— */(BufferedImage bufferedimage, Rectangle rectangle) {
      if (bufferedimage == null) {
         throw new IllegalArgumentException(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("8y\u0010s\u00144\u0012u\u001f3\u00054\u0013qQz\u0004x\u001d"));
      } else if (rectangle == null) {
         throw new IllegalArgumentException(sprhmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bP3\\\u007fZ>WxM\u007f[:\u00191L3U"));
      } else {
         return new sprlega(5, null, null, bufferedimage, rectangle);
      }
   }

   public static sprlega spr_u25D0__u2020__uFEFF__u2014_/* $VF was: spr◐†﻿— */(int i, int j, Color color, int k, int l, Color color1) {
      sprlega sprlega = new sprlega(1, null, null, null, null);
      sprlega.spr_u00B6_ = 1;
      Point[] apoint = new Point[2];
      boolean flag = true;
      boolean flag1 = false;
      apoint[0] = new Point(i, j);
      apoint[1] = new Point(k, l);
      sprlega.spr_u203C_ = apoint;
      Color[] acolor = new Color[2];
      flag = true;
      acolor[0] = color;
      acolor[1] = color1;
      sprlega.spr_u2031_ = acolor;
      return sprlega;
   }

   public static sprlega spr_u2326__u2046__uFEFF__u2014_/* $VF was: spr⌦⁆﻿— */(Color color) {
      if (color == null) {
         throw new IllegalArgumentException(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("2{\u001d{\u00034\u0012u\u001f3\u00054\u0013qQz\u0004x\u001d"));
      } else {
         return new sprlega(0, color, null, null, null);
      }
   }

   public static sprlega spr_u25A7__u2020__uFEFF__u2014_/* $VF was: spr▧†﻿— */(Color color, sprvofa sprvofa) {
      if (sprvofa == null) {
         throw new IllegalArgumentException(sprhmy.spr_u2156__u201C_/* $VF was: spr⅖“ */("q>M<Q\u007fJ+@3\\\u007fZ>WxM\u007f[:\u00191L3U"));
      } else if (color == null) {
         throw new IllegalArgumentException(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("2{\u001d{\u00034\u0012u\u001f3\u00054\u0013qQz\u0004x\u001d"));
      } else {
         return new sprlega(2, color, sprvofa, null, null);
      }
   }

   public static sprlega spr_u2585__u2020__uFEFF__u2014_/* $VF was: spr▅†﻿— */() {
      return new sprlega(1, null, null, null, null);
   }
}
