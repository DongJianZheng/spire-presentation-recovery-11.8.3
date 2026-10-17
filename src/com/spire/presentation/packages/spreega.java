package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.geom.Point2D;
import java.awt.geom.Point2D.Float;
import java.io.IOException;

public final class spreega extends spridga {
   public int spr_u2506__uFEFF__u2014_;
   public Point2D[] spr_u215F_;
   public AffineTransform spr_u00B6__uFEFF__u2014_;
   public Point spr_u2525__uFEFF__u2014_;
   public int spr_u252E__uFEFF__u2014_;
   public Color spr_u2018_;
   public Rectangle spr_u2020_;
   public Rectangle spr_u2026_;
   public sproxfa spr_u203C_;
   public sproxfa spr_u201D_;
   public Point[] spr_u2031_;

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i - 8;
      this.spr_u2026_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      int l;
      int l4 = l = 0;
      i += 16;

      while (l4 < 3) {
         Point[] apoint = this.spr_u2031_;
         int i5 = l;
         Point point1 = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, i);
         l++;
         apoint[i5] = point1;
         i += 8;
         l4 = l;
      }

      int i3 = i + 8;
      Point point = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, i);
      Dimension dimension = sprjsfa.spr_u2506__u2020__uFEFF__u2014_/* $VF was: spr┆†﻿— */(abyte, i3);
      i = i3 + 8;
      Rectangle rectangle = new Rectangle(point, dimension);
      int j3 = i + 24;
      this.spr_u2020_ = rectangle;
      this.spr_u00B6__uFEFF__u2014_ = sprjsfa.spr_u2446__u2021__uFEFF__u2014_/* $VF was: spr⑆‡﻿— */(abyte, i);
      i = j3 + 4;
      this.spr_u2018_ = sprjsfa.spr_u252B__u2020__uFEFF__u2014_/* $VF was: spr┫†﻿— */(abyte, j3);
      int k3 = i + 4;
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = k3 + 4;
      int i1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k3);
      int l3 = i + 4;
      int j1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = l3 + 4;
      int k1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, l3);
      int l1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i += 4;
      int i4 = i + 8;
      this.spr_u2525__uFEFF__u2014_ = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, i);
      i = i4 + 4;
      this.spr_u2506__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i4);
      int j4 = i + 4;
      int i2 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = j4 + 4;
      int j2 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, j4);
      int k4 = i + 4;
      int k2 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      int l2 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k4);
      l4 = k + i1;
      i = k4 + 4;
      i = l4;
      this.spr_u201D_ = new sproxfa();
      this.spr_u201D_.spr_u2447__u2046__uFEFF__u2014_/* $VF was: spr⑇⁆﻿— */(abyte, i, j1, k + k1, l1);
      i = k + i2;
      this.spr_u203C_ = new sproxfa();
      this.spr_u203C_.spr_u2447__u2046__uFEFF__u2014_/* $VF was: spr⑇⁆﻿— */(abyte, i, j2, k + k2, l2);
      Point2D[] apoint2d = new Point2D[3];
      boolean flag = true;
      apoint2d[0] = new Float(this.spr_u2020_.x, this.spr_u2020_.y);
      apoint2d[1] = new Float(this.spr_u2020_.x + this.spr_u2020_.width, this.spr_u2020_.y);
      apoint2d[2] = new Float(this.spr_u2020_.x, this.spr_u2020_.y + this.spr_u2020_.height);
      this.spr_u215F_ = apoint2d;
      this.spr_u00B6__uFEFF__u2014_.transform(this.spr_u215F_, 0, this.spr_u215F_, 0, 3);
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i - 8;
      int k2 = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u2026_);

      int k;
      for (int k4 = k = 0; k4 < 3; k4 = k) {
         sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, k2, this.spr_u2031_[k++]);
         k2 += 8;
      }

      i = k2 + 8;
      sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, k2, this.spr_u2020_.getLocation());
      int l2 = i + 8;
      sprjsfa.spr_u2510__u2020__uFEFF__u2014_/* $VF was: spr┐†﻿— */(abyte, i, this.spr_u2020_.getSize());
      i = l2 + 24;
      sprjsfa.spr_u2522__u2020__uFEFF__u2014_/* $VF was: spr┢†﻿— */(abyte, l2, this.spr_u00B6__uFEFF__u2014_);
      int i3 = i + 4;
      sprjsfa.spr_u253F__u2021__uFEFF__u2014_/* $VF was: spr┿‡﻿— */(abyte, i, this.spr_u2018_);
      i = i3 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i3, this.spr_u252E__uFEFF__u2014_);
      short short1 = 0;
      int l = 0;
      int i1 = 0;
      int j1 = 0;
      if (this.spr_u201D_ != null) {
         short1 = 140;
         l = this.spr_u201D_.spr_u252F__u2013_/* $VF was: spr┯– */();
         i1 = short1 + l;
         j1 = this.spr_u201D_.spr_u2042__u2046__uFEFF__u2014_/* $VF was: spr⁂⁆﻿— */();
      }

      int k1 = 0;
      int l1 = 0;
      int i2 = 0;
      int j2 = 0;
      if (this.spr_u203C_ != null) {
         k1 = 140 + l + j1;
         l1 = this.spr_u203C_.spr_u252F__u2013_/* $VF was: spr┯– */();
         i2 = k1 + l1;
         j2 = this.spr_u203C_.spr_u2042__u2046__uFEFF__u2014_/* $VF was: spr⁂⁆﻿— */();
      }

      int j3 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, short1);
      i = j3 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j3, l);
      int k3 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, i1);
      i = k3 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, k3, j1);
      int l3 = i + 8;
      sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, i, this.spr_u2525__uFEFF__u2014_);
      i = l3 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, l3, this.spr_u2506__uFEFF__u2014_);
      int i4 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, k1);
      i = i4 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i4, l1);
      int j4 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, i2);
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j4, j2);
      i = j4 + 4;
      i = this.spr_u201D_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, i);
      return this.spr_u203C_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, i);
   }

   public spreega() {
      Point[] apoint = new Point[3];
      boolean flag = true;
      this.spr_u2031_ = apoint;
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 79;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 132 + (this.spr_u201D_ != null ? this.spr_u201D_.spr_u252F__u2013_/* $VF was: spr┯– */() : 0) + (this.spr_u203C_ != null ? this.spr_u203C_.spr_u252F__u2013_/* $VF was: spr┯– */() : 0);
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u253E__u2020__uFEFF__u2014_/* $VF was: spr┾†﻿— */(this.spr_u201D_.spr_u2021_, this.spr_u2031_, this.spr_u215F_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }
}
