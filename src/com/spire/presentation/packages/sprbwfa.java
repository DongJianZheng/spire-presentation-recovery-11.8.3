package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.io.IOException;

public final class sprbwfa extends spridga {
   public Color spr_u2584_;
   public sproxfa spr_u258F__uFEFF__u2014_;
   public Point spr_u2538_;
   public Rectangle spr_u222B__uFEFF__u2014_;
   public int spr_u2544__uFEFF__u2014_;
   public AffineTransform spr_u2506__uFEFF__u2014_;
   public sproxfa spr_u215F_;
   public int spr_u00B6__uFEFF__u2014_;
   public Point spr_u2525__uFEFF__u2014_;
   public int spr_u252E__uFEFF__u2014_;
   public Rectangle spr_u2031_;

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 78;
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i - 8;
      int l2 = i + 16;
      this.spr_u2031_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      i = l2 + 8;
      Point point = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, l2);
      Dimension dimension = sprjsfa.spr_u2506__u2020__uFEFF__u2014_/* $VF was: spr┆†﻿— */(abyte, i);
      i += 8;
      this.spr_u222B__uFEFF__u2014_ = new Rectangle(point, dimension);
      int i3 = i + 4;
      this.spr_u00B6__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = i3 + 8;
      this.spr_u2538_ = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, i3);
      int j3 = i + 24;
      this.spr_u2506__uFEFF__u2014_ = sprjsfa.spr_u2446__u2021__uFEFF__u2014_/* $VF was: spr⑆‡﻿— */(abyte, i);
      i = j3 + 4;
      this.spr_u2584_ = sprjsfa.spr_u252B__u2020__uFEFF__u2014_/* $VF was: spr┫†﻿— */(abyte, j3);
      this.spr_u2544__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i += 4;
      int k3 = i + 4;
      int l = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = k3 + 4;
      int i1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k3);
      int l3 = i + 4;
      int j1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = l3 + 4;
      int k1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, l3);
      int i4 = i + 8;
      this.spr_u2525__uFEFF__u2014_ = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, i);
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i4);
      i = i4 + 4;
      int j4 = i + 4;
      int l1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = j4 + 4;
      int i2 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, j4);
      int k4 = i + 4;
      int j2 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      int k2 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k4);
      int l4 = k + l;
      i = k4 + 4;
      i = l4;
      this.spr_u258F__uFEFF__u2014_ = new sproxfa();
      this.spr_u258F__uFEFF__u2014_.spr_u2447__u2046__uFEFF__u2014_/* $VF was: spr⑇⁆﻿— */(abyte, i, i1, k + j1, k1);
      i = k + l1;
      this.spr_u215F_ = new sproxfa();
      this.spr_u215F_.spr_u2447__u2046__uFEFF__u2014_/* $VF was: spr⑇⁆﻿— */(abyte, i, i2, k + j2, k2);
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 120 + (this.spr_u258F__uFEFF__u2014_ != null ? this.spr_u258F__uFEFF__u2014_.spr_u252F__u2013_/* $VF was: spr┯– */() : 0) + (this.spr_u215F_ != null ? this.spr_u215F_.spr_u252F__u2013_/* $VF was: spr┯– */() : 0);
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i - 8;
      int j2 = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u2031_);
      i = j2 + 8;
      sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, j2, this.spr_u222B__uFEFF__u2014_.getLocation());
      int k2 = i + 8;
      sprjsfa.spr_u2510__u2020__uFEFF__u2014_/* $VF was: spr┐†﻿— */(abyte, i, this.spr_u222B__uFEFF__u2014_.getSize());
      i = k2 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, k2, this.spr_u00B6__uFEFF__u2014_);
      int l2 = i + 8;
      sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, i, this.spr_u2538_);
      i = l2 + 24;
      sprjsfa.spr_u2522__u2020__uFEFF__u2014_/* $VF was: spr┢†﻿— */(abyte, l2, this.spr_u2506__uFEFF__u2014_);
      int i3 = i + 4;
      sprjsfa.spr_u253F__u2021__uFEFF__u2014_/* $VF was: spr┿‡﻿— */(abyte, i, this.spr_u2584_);
      i = i3 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i3, this.spr_u2544__uFEFF__u2014_);
      short short1 = 0;
      int k = 0;
      int l = 0;
      int i1 = 0;
      if (this.spr_u258F__uFEFF__u2014_ != null) {
         short1 = 128;
         k = this.spr_u258F__uFEFF__u2014_.spr_u252F__u2013_/* $VF was: spr┯– */();
         l = short1 + k;
         i1 = this.spr_u258F__uFEFF__u2014_.spr_u2042__u2046__uFEFF__u2014_/* $VF was: spr⁂⁆﻿— */();
      }

      int j1 = 0;
      int k1 = 0;
      int l1 = 0;
      int i2 = 0;
      if (this.spr_u215F_ != null) {
         j1 = 128 + k + i1;
         k1 = this.spr_u215F_.spr_u252F__u2013_/* $VF was: spr┯– */();
         l1 = j1 + k1;
         i2 = this.spr_u215F_.spr_u2042__u2046__uFEFF__u2014_/* $VF was: spr⁂⁆﻿— */();
      }

      int j3 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, short1);
      i = j3 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j3, k);
      int k3 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, l);
      i = k3 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, k3, i1);
      int l3 = i + 8;
      sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, i, this.spr_u2525__uFEFF__u2014_);
      i = l3 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, l3, this.spr_u252E__uFEFF__u2014_);
      int i4 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, j1);
      i = i4 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i4, k1);
      int j4 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, l1);
      i = j4 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j4, i2);
      if (this.spr_u258F__uFEFF__u2014_ != null) {
         i = this.spr_u258F__uFEFF__u2014_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, i);
      }

      if (this.spr_u215F_ != null) {
         i = this.spr_u215F_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, i);
      }

      return i;
   }
}
