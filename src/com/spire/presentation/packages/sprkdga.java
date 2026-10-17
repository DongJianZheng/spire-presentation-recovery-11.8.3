package com.spire.presentation.packages;

import java.awt.BasicStroke;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.GeneralPath;
import java.awt.geom.PathIterator;
import java.io.IOException;

public final class sprkdga extends spridga {
   public int spr_u252E__uFEFF__u2014_;
   public Dimension spr_u203C_;
   public sprqlfa spr_u201D_;
   public Rectangle spr_u2031_;

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 16;
      this.spr_u2031_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      i = k + 4;
      int l = i + 4;
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      this.spr_u203C_ = sprjsfa.spr_u2506__u2020__uFEFF__u2014_/* $VF was: spr┆†﻿— */(abyte, l);
      i = l + 8;
      this.spr_u201D_ = new sprqlfa();
      i += this.spr_u201D_.spr_u2542__u2020__uFEFF__u2014_/* $VF was: spr╂†﻿— */(abyte, i);
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 72;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 32 + this.spr_u201D_.spr_u252F__u2013_/* $VF was: spr┯– */();
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      double d0;
      double d1;
      float f;
      if (this.spr_u203C_.width > this.spr_u203C_.height) {
         d0 = (float)this.spr_u203C_.width / this.spr_u203C_.height;
         d1 = 1.0;
         f = this.spr_u203C_.width;
      } else {
         d0 = 1.0;
         d1 = (float)this.spr_u203C_.height / this.spr_u203C_.width;
         f = this.spr_u203C_.height;
      }

      PathIterator pathiterator = new Area(this.spr_u201D_).getPathIterator(AffineTransform.getScaleInstance(d0, d1));
      BasicStroke basicstroke = new BasicStroke(f, 0, 0);
      GeneralPath generalpath = new GeneralPath(pathiterator.getWindingRule());
      generalpath.append(pathiterator, false);
      pathiterator = basicstroke.createStrokedShape(generalpath).getPathIterator(AffineTransform.getScaleInstance(1.0 / d0, 1.0 / d1));
      generalpath = new GeneralPath(pathiterator.getWindingRule());
      generalpath.append(pathiterator, false);
      sprocga.spr_u2501__u2514_/* $VF was: spr━└ */();
      sprocga.spr_u2545__u2515_/* $VF was: spr╅┕ */(this.spr_u252E__uFEFF__u2014_);
      sprocga.spr_u252A__u2020__uFEFF__u2014_/* $VF was: spr┪†﻿— */(generalpath);
      sprocga.spr_u252C__u2021__uFEFF__u2014_/* $VF was: spr┬‡﻿— */(-1);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u2031_);
      i = j + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j, this.spr_u201D_.spr_u252F__u2013_/* $VF was: spr┯– */());
      int k = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u252E__uFEFF__u2014_);
      i = k + 8;
      sprjsfa.spr_u2510__u2020__uFEFF__u2014_/* $VF was: spr┐†﻿— */(abyte, k, this.spr_u203C_);
      return this.spr_u201D_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, i);
   }
}
