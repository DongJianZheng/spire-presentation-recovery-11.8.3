package com.spire.presentation.packages;

import java.awt.Point;
import java.awt.Rectangle;
import java.awt.geom.GeneralPath;

public abstract class sprfaga extends spridga {
   public Point[] spr_u201C_;
   public Rectangle spr_u2018_;
   public static final byte spr_u2020_ = 2;
   public static final byte spr_u2026_ = 1;
   public static final byte spr_u203C_ = 6;
   public static final byte spr_u201D_ = 4;
   public byte[] spr_u2031_;

   public GeneralPath spr_u250F__u2020__uFEFF__u2014_/* $VF was: spr┏†﻿— */(int i) {
      GeneralPath generalpath = this.spr_u2153__u2021__uFEFF__u2014_/* $VF was: spr⅓‡﻿— */();
      generalpath.setWindingRule(i);
      return generalpath;
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u251E__u2021__uFEFF__u2014_/* $VF was: spr┞‡﻿— */(this.spr_u2153__u2021__uFEFF__u2014_/* $VF was: spr⅓‡﻿— */());
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   public GeneralPath spr_u2153__u2021__uFEFF__u2014_/* $VF was: spr⅓‡﻿— */() {
      GeneralPath generalpath = new GeneralPath();
      int i = 0;

      label34:
      while (true) {
         int j = i;

         while (j < this.spr_u2031_.length) {
            sprfaga sprfaga;
            switch (this.spr_u2031_[i] & 6) {
               case 2:

                  float f1 = this.spr_u201C_[i].x;
                  Point point = this.spr_u201C_[i];
                  i++;
                  generalpath.lineTo(f1, point.y);
                  sprfaga = this;
                  break;
               case 4:
                  float f = this.spr_u201C_[i].x;
                  float f2 = this.spr_u201C_[i].y;
                  float f4 = this.spr_u201C_[i + 1].x;
                  float f5 = this.spr_u201C_[i + 1].y;
                  float f6 = this.spr_u201C_[i + 2].x;
                  Point point2 = this.spr_u201C_[i + 2];
                  i += 3;
                  generalpath.curveTo(f, f2, f4, f5, f6, point2.y);
               case 3:
               case 5:
               default:
                  sprfaga = this;
                  break;
               case 6:
                  float f3 = this.spr_u201C_[i].x;
                  Point point1 = this.spr_u201C_[i];
                  i++;
                  generalpath.moveTo(f3, point1.y);
                  sprfaga = this;
            }

            if ((sprfaga.spr_u2031_[i - 1] & 1) == 0) {
               continue label34;
            }

            j = i;
            generalpath.closePath();
         }

         return generalpath;
      }
   }
}
