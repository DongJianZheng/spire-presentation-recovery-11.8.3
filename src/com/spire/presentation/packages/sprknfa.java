package com.spire.presentation.packages;

import java.awt.BasicStroke;
import java.awt.Dimension;
import java.awt.geom.AffineTransform;
import java.awt.geom.Area;
import java.awt.geom.GeneralPath;
import java.awt.geom.PathIterator;
import java.io.IOException;

public final class sprknfa extends sprpofa {
   public short spr_u246B_;
   public Dimension spr_u222E_;
   public short spr_u232C_;

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u222E_.height);
      i = j + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j, (short)this.spr_u222E_.width);
      int k = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, this.spr_u232C_);
      i = k + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k, this.spr_u246B_);
      return i;
   }

   @Override
   public void spr_u232B__u201D__uFEFF__u2014_/* $VF was: spr⌫”﻿— */(int[] aint) {
      this.spr_u246B_ = this.spr_u2507__u201D__uFEFF__u2014_/* $VF was: spr┇”﻿— */(aint, this.spr_u246B_);
      this.spr_u232C_ = this.spr_u2507__u201D__uFEFF__u2014_/* $VF was: spr┇”﻿— */(aint, this.spr_u232C_);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i + 2;
      short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      short short2 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, k);
      i = k + 2;
      Dimension dimension = new Dimension(short2, short1);
      int l = i + 2;
      this.spr_u222E_ = dimension;
      this.spr_u232C_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i = l + 2;
      this.spr_u246B_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, l);
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprqlfa sprqlfa = sprocga.spr_u2515__u2020__uFEFF__u2014_/* $VF was: spr┕†﻿— */(this.spr_u246B_);
      double d0;
      double d1;
      float f;
      if (this.spr_u222E_.width > this.spr_u222E_.height) {
         d0 = (float)this.spr_u222E_.width / this.spr_u222E_.height;
         d1 = 1.0;
         f = this.spr_u222E_.width;
      } else {
         d0 = 1.0;
         d1 = (float)this.spr_u222E_.height / this.spr_u222E_.width;
         f = this.spr_u222E_.height;
      }

      PathIterator pathiterator = new Area(sprqlfa).getPathIterator(AffineTransform.getScaleInstance(d0, d1));
      BasicStroke basicstroke = new BasicStroke(f, 0, 0);
      GeneralPath generalpath = new GeneralPath(pathiterator.getWindingRule());
      generalpath.append(pathiterator, false);
      pathiterator = basicstroke.createStrokedShape(generalpath).getPathIterator(AffineTransform.getScaleInstance(1.0 / d0, 1.0 / d1));
      generalpath = new GeneralPath(pathiterator.getWindingRule());
      generalpath.append(pathiterator, false);
      sprocga.spr_u2501__u2514_/* $VF was: spr━└ */();
      sprocga.spr_u2545__u2515_/* $VF was: spr╅┕ */(this.spr_u232C_);
      sprocga.spr_u252A__u2020__uFEFF__u2014_/* $VF was: spr┪†﻿— */(generalpath);
      sprocga.spr_u252C__u2021__uFEFF__u2014_/* $VF was: spr┬‡﻿— */(-1);
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 1065;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 8;
   }
}
