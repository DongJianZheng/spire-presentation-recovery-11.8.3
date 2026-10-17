package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.geom.NoninvertibleTransformException;
import java.awt.image.BufferedImage;
import java.io.IOException;

public final class sprdxfa extends spridga {
   public byte spr_u00B6__uFEFF__u2014_;
   public Rectangle spr_u2525__uFEFF__u2014_;
   public int spr_u252E__uFEFF__u2014_;
   public BufferedImage spr_u2019_ = null;
   public sproxfa spr_u00B6_;
   public Rectangle spr_u201C_;
   public AffineTransform spr_u2018_;
   public Color spr_u2020_;
   public Rectangle spr_u2026_;
   public byte spr_u203C_;
   public byte spr_u201D_;
   public byte spr_u2031_;

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i;
      this.spr_u2026_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      i += 16;
      Point point1 = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, i);
      int j3 = i + 8;
      i += 16;
      this.spr_u2525__uFEFF__u2014_ = new Rectangle(point1, sprjsfa.spr_u2506__u2020__uFEFF__u2014_/* $VF was: spr┆†﻿— */(abyte, j3));
      this.spr_u2031_ = abyte[i];
      this.spr_u203C_ = abyte[++i];
      this.spr_u00B6__uFEFF__u2014_ = abyte[++i];
      this.spr_u201D_ = abyte[++i];
      int i3 = ++i;
      i += 8;
      Point point = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, i3);
      int l1 = i + 24;
      this.spr_u2018_ = sprjsfa.spr_u2446__u2021__uFEFF__u2014_/* $VF was: spr⑆‡﻿— */(abyte, i);
      i = l1 + 4;
      this.spr_u2020_ = sprjsfa.spr_u252B__u2020__uFEFF__u2014_/* $VF was: spr┫†﻿— */(abyte, l1);
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i += 4;
      int k2 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i += 4;
      int l = k2 - 8;
      int i2 = i + 4;
      int i1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      int l2 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i2);
      i = i2 + 4;
      int j1 = l2 - 8;
      int j2 = i + 4;
      int k1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      Dimension dimension = sprjsfa.spr_u2506__u2020__uFEFF__u2014_/* $VF was: spr┆†﻿— */(abyte, j2);
      i = j2 + 8;
      this.spr_u201C_ = new Rectangle(point, dimension);
      i = k + l;
      this.spr_u00B6_ = new sproxfa();
      this.spr_u00B6_.spr_u2447__u2046__uFEFF__u2014_/* $VF was: spr⑇⁆﻿— */(abyte, i, i1, k + j1, k1);
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i - 8;
      int j1 = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u2026_);
      i = j1 + 8;
      sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, j1, this.spr_u2525__uFEFF__u2014_.getLocation());
      int k1 = i + 8;
      sprjsfa.spr_u2510__u2020__uFEFF__u2014_/* $VF was: spr┐†﻿— */(abyte, i, this.spr_u2525__uFEFF__u2014_.getSize());
      abyte[k1++] = this.spr_u2031_;
      abyte[k1++] = this.spr_u203C_;
      abyte[k1++] = this.spr_u00B6__uFEFF__u2014_;
      abyte[k1++] = this.spr_u201D_;
      i = k1 + 8;
      sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, k1, this.spr_u201C_.getLocation());
      int l1 = i + 24;
      sprjsfa.spr_u2522__u2020__uFEFF__u2014_/* $VF was: spr┢†﻿— */(abyte, i, this.spr_u2018_);
      i = l1 + 4;
      sprjsfa.spr_u253F__u2021__uFEFF__u2014_/* $VF was: spr┿‡﻿— */(abyte, l1, this.spr_u2020_);
      int i2 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u252E__uFEFF__u2014_);
      byte b0 = 0;
      int k = 0;
      int l = 0;
      int i1 = 0;
      if (this.spr_u00B6_ != null) {
         b0 = 108;
         k = this.spr_u00B6_.spr_u258A__u2046__uFEFF__u2014_/* $VF was: spr▊⁆﻿— */();
         l = b0 + k;
         i1 = this.spr_u00B6_.spr_u2042__u2046__uFEFF__u2014_/* $VF was: spr⁂⁆﻿— */();
      }

      i = i2 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i2, b0);
      int j2 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, k);
      i = j2 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j2, l);
      int k2 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, i1);
      i = k2 + 8;
      sprjsfa.spr_u2510__u2020__uFEFF__u2014_/* $VF was: spr┐†﻿— */(abyte, k2, this.spr_u201C_.getSize());
      if (this.spr_u00B6_ != null) {
         i = this.spr_u00B6_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, i);
      }

      return i;
   }

   public sprdxfa(sproxfa sproxfa, Rectangle rectangle, Rectangle rectangle1, byte i) {
      this.spr_u203C_ = 0;
      this.spr_u2031_ = 0;
      this.spr_u201D_ = 1;
      this.spr_u201C_ = rectangle;
      this.spr_u2525__uFEFF__u2014_ = rectangle1;
      this.spr_u2026_ = rectangle1;
      this.spr_u00B6__uFEFF__u2014_ = (byte)i;
      this.spr_u00B6_ = sproxfa;
      this.spr_u2018_ = new AffineTransform();
      this.spr_u2020_ = Color.WHITE;
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 100 + (this.spr_u00B6_ != null ? this.spr_u00B6_.spr_u252F__u2013_/* $VF was: spr┯– */() : 0);
   }

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprdxfa sprdxfa;
      label58: {
         if (this.spr_u2019_ == null && this.spr_u00B6_.spr_u2021_ != null) {
            if (this.spr_u201D_ == 0) {
               if (this.spr_u00B6__uFEFF__u2014_ != -1) {
                  int j1 = this.spr_u00B6_.spr_u2021_.getWidth();
                  int k1 = this.spr_u00B6_.spr_u2021_.getHeight();
                  int[] aint2 = new int[j1 * k1];
                  boolean flag = true;
                  int[] aint1 = aint2;
                  this.spr_u00B6_.spr_u2021_.getRGB(0, 0, j1, k1, aint1, 0, j1);
                  int l1 = this.spr_u00B6__uFEFF__u2014_ << 24;
                  int i2 = 0;

                  for (int k2 = i2; k2 < aint1.length; k2 = i2) {
                     int i3 = i2;
                     int j3 = aint1[i2] & 16777215 | l1;
                     i2++;
                     aint1[i3] = j3;
                  }

                  BufferedImage bufferedimage1 = new BufferedImage(j1, k1, 6);
                  sprdxfa = this;
                  bufferedimage1.setRGB(0, 0, j1, k1, aint1, 0, j1);
                  this.spr_u2019_ = bufferedimage1;
               } else {
                  sprdxfa = this;
                  this.spr_u2019_ = this.spr_u00B6_.spr_u2021_;
               }
               break label58;
            }

            if (this.spr_u00B6__uFEFF__u2014_ != -1) {
               int j = this.spr_u00B6_.spr_u2021_.getWidth();
               int k = this.spr_u00B6_.spr_u2021_.getHeight();
               int[] aint3 = new int[j * k];
               boolean flag1 = true;
               int[] aint = aint3;
               this.spr_u00B6_.spr_u2021_.getRGB(0, 0, j, k, aint, 0, j);
               float f = (this.spr_u00B6__uFEFF__u2014_ & 0xFF) / 255.0F;
               int l = 0;

               for (int j2 = l; j2 < aint.length; j2 = l) {
                  int i1 = Math.round((aint[l] >> 24 & 0xFF) * f);
                  int l2 = l;
                  int k3 = aint[l] & 16777215 | i1 << 24;
                  l++;
                  aint[l2] = k3;
               }

               BufferedImage bufferedimage = new BufferedImage(j, k, 6);
               sprdxfa = this;
               bufferedimage.setRGB(0, 0, j, k, aint, 0, j);
               this.spr_u2019_ = bufferedimage;
               break label58;
            }

            this.spr_u2019_ = this.spr_u00B6_.spr_u2021_;
         }

         sprdxfa = this;
      }

      if (sprdxfa.spr_u2019_ != null) {
         AffineTransform affinetransform = new AffineTransform(
            this.spr_u2525__uFEFF__u2014_.getWidth() / this.spr_u201C_.width,
            0.0,
            0.0,
            this.spr_u2525__uFEFF__u2014_.getHeight() / this.spr_u201C_.height,
            this.spr_u2525__uFEFF__u2014_.x - this.spr_u201C_.x,
            this.spr_u2525__uFEFF__u2014_.y - this.spr_u201C_.y
         );

         label33: {
            try {
               affinetransform.concatenate(this.spr_u2018_.createInverse());
            } catch (NoninvertibleTransformException noninvertibletransformexception) {
               sprocga = sprocga;
               break label33;
            }

            sprocga = sprocga;
         }

         sprocga.spr_u2501__u2514_/* $VF was: spr━└ */();
         sprocga.spr_u2013__u2020__uFEFF__u2014_/* $VF was: spr–†﻿— */(this.spr_u2525__uFEFF__u2014_, 1);
         sprocga.spr_u2444__u2021__uFEFF__u2014_/* $VF was: spr⑄‡﻿— */(this.spr_u2019_, affinetransform);
         sprocga.spr_u252C__u2021__uFEFF__u2014_/* $VF was: spr┬‡﻿— */(-1);
      }

      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   public sprdxfa() {
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 114;
   }
}
