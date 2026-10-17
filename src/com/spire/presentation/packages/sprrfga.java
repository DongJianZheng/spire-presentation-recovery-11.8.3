package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.io.IOException;

public final class sprrfga extends spridga {
   public int spr_u215F_;
   public sproxfa spr_u00B6__uFEFF__u2014_;
   public Rectangle spr_u2525__uFEFF__u2014_;
   public int spr_u252E__uFEFF__u2014_;
   public Rectangle spr_u2026_;
   public Rectangle spr_u203C_;
   public Color spr_u201D_;
   public AffineTransform spr_u2031_;

   public sprrfga(sproxfa sproxfa, Rectangle rectangle, Rectangle rectangle1) {
      this.spr_u00B6__uFEFF__u2014_ = sproxfa;
      this.spr_u203C_ = this.spr_u2026_ = rectangle1;
      this.spr_u2525__uFEFF__u2014_ = rectangle;
      this.spr_u2031_ = new AffineTransform();
      this.spr_u252E__uFEFF__u2014_ = 13369376;
      this.spr_u201D_ = Color.BLACK;
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 77;
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u3027__u2021__uFEFF__u2014_/* $VF was: spr〧‡﻿— */(this.spr_u252E__uFEFF__u2014_, this.spr_u00B6__uFEFF__u2014_.spr_u2021_, this.spr_u2026_, this.spr_u2525__uFEFF__u2014_);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i - 8;
      int l1 = i + 16;
      this.spr_u203C_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      i = l1 + 8;
      Point point = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, l1);
      Dimension dimension = sprjsfa.spr_u2506__u2020__uFEFF__u2014_/* $VF was: spr┆†﻿— */(abyte, i);
      i += 8;
      this.spr_u2026_ = new Rectangle(point, dimension);
      int i2 = i + 4;
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = i2 + 8;
      Point point1 = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, i2);
      int j2 = i + 24;
      this.spr_u2031_ = sprjsfa.spr_u2446__u2021__uFEFF__u2014_/* $VF was: spr⑆‡﻿— */(abyte, i);
      i = j2 + 4;
      this.spr_u201D_ = sprjsfa.spr_u252B__u2020__uFEFF__u2014_/* $VF was: spr┫†﻿— */(abyte, j2);
      this.spr_u215F_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i += 4;
      int k2 = i + 4;
      int l = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = k2 + 4;
      int i1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k2);
      int l2 = i + 4;
      int j1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      int k1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, l2);
      i = l2 + 4;
      int i3 = i + 8;
      this.spr_u2525__uFEFF__u2014_ = new Rectangle(point1, sprjsfa.spr_u2506__u2020__uFEFF__u2014_/* $VF was: spr┆†﻿— */(abyte, i));
      i = k + l;
      this.spr_u00B6__uFEFF__u2014_ = new sproxfa();
      this.spr_u00B6__uFEFF__u2014_.spr_u2447__u2046__uFEFF__u2014_/* $VF was: spr⑇⁆﻿— */(abyte, i, i1, k + j1, k1);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 100 + (this.spr_u00B6__uFEFF__u2014_ != null ? this.spr_u00B6__uFEFF__u2014_.spr_u252F__u2013_/* $VF was: spr┯– */() : 0);
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i - 8;
      int j1 = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u203C_);
      i = j1 + 8;
      sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, j1, this.spr_u2026_.getLocation());
      int k1 = i + 8;
      sprjsfa.spr_u2510__u2020__uFEFF__u2014_/* $VF was: spr┐†﻿— */(abyte, i, this.spr_u2026_.getSize());
      i = k1 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, k1, this.spr_u252E__uFEFF__u2014_);
      int l1 = i + 8;
      sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, i, this.spr_u2525__uFEFF__u2014_.getLocation());
      i = l1 + 24;
      sprjsfa.spr_u2522__u2020__uFEFF__u2014_/* $VF was: spr┢†﻿— */(abyte, l1, this.spr_u2031_);
      int i2 = i + 4;
      sprjsfa.spr_u253F__u2021__uFEFF__u2014_/* $VF was: spr┿‡﻿— */(abyte, i, this.spr_u201D_);
      i = i2 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i2, this.spr_u215F_);
      byte b0 = 0;
      int k = 0;
      int l = 0;
      int i1 = 0;
      if (this.spr_u00B6__uFEFF__u2014_ != null) {
         b0 = 108;
         k = this.spr_u00B6__uFEFF__u2014_.spr_u258A__u2046__uFEFF__u2014_/* $VF was: spr▊⁆﻿— */();
         l = b0 + k;
         i1 = this.spr_u00B6__uFEFF__u2014_.spr_u2042__u2046__uFEFF__u2014_/* $VF was: spr⁂⁆﻿— */();
      }

      int j2 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, b0);
      i = j2 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j2, k);
      int k2 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, l);
      i = k2 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, k2, i1);
      int l2 = i + 8;
      sprjsfa.spr_u2510__u2020__uFEFF__u2014_/* $VF was: spr┐†﻿— */(abyte, i, this.spr_u2525__uFEFF__u2014_.getSize());
      return this.spr_u00B6__uFEFF__u2014_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, l2);
   }

   public sprrfga() {
   }
}
