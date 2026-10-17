package com.spire.presentation.packages;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Point;
import java.awt.Rectangle;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.util.Arrays;

public final class sprmzfa extends spridga {
   public int spr_u00B6__uFEFF__u2014_;
   public sproxfa spr_u2525__uFEFF__u2014_;
   public int spr_u252E__uFEFF__u2014_;
   public Point spr_u2020_;
   public AffineTransform spr_u2026_;
   public Rectangle spr_u203C_;
   public Rectangle spr_u201D_;
   public Color spr_u2031_;

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int j = i - 8;
      int j1 = i + 16;
      sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u201D_);
      i = j1 + 8;
      sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, j1, this.spr_u203C_.getLocation());
      int k1 = i + 8;
      sprjsfa.spr_u2510__u2020__uFEFF__u2014_/* $VF was: spr┐†﻿— */(abyte, i, this.spr_u203C_.getSize());
      i = k1 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, k1, this.spr_u252E__uFEFF__u2014_);
      int l1 = i + 8;
      sprjsfa.spr_u2155__u2021__uFEFF__u2014_/* $VF was: spr⅕‡﻿— */(abyte, i, this.spr_u2020_);
      i = l1 + 24;
      sprjsfa.spr_u2522__u2020__uFEFF__u2014_/* $VF was: spr┢†﻿— */(abyte, l1, this.spr_u2026_);
      int i2 = i + 4;
      sprjsfa.spr_u253F__u2021__uFEFF__u2014_/* $VF was: spr┿‡﻿— */(abyte, i, this.spr_u2031_);
      i = i2 + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i2, this.spr_u00B6__uFEFF__u2014_);
      if (this.spr_u2525__uFEFF__u2014_ == null) {
         int l2 = i + 16;
         Arrays.fill(abyte, i, i + 16, (byte)0);
         return l2;
      } else {
         byte b0 = 100;
         int k = this.spr_u2525__uFEFF__u2014_.spr_u258A__u2046__uFEFF__u2014_/* $VF was: spr▊⁆﻿— */();
         int l = b0 + k;
         int i1 = this.spr_u2525__uFEFF__u2014_.spr_u2042__u2046__uFEFF__u2014_/* $VF was: spr⁂⁆﻿— */();
         int j2 = i + 4;
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, b0 - j);
         i = j2 + 4;
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, j2, k);
         int k2 = i + 4;
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, l - j);
         i = k2 + 4;
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, k2, i1);
         return this.spr_u2525__uFEFF__u2014_.spr_u2545__u2018_/* $VF was: spr╅‘ */(abyte, i);
      }
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i - 8;
      int l1 = i + 16;
      this.spr_u201D_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      i = l1 + 8;
      Point point = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, l1);
      Dimension dimension = sprjsfa.spr_u2506__u2020__uFEFF__u2014_/* $VF was: spr┆†﻿— */(abyte, i);
      i += 8;
      this.spr_u203C_ = new Rectangle(point, dimension);
      int i2 = i + 4;
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = i2 + 8;
      this.spr_u2020_ = sprjsfa.spr_u2030__u2020__uFEFF__u2014_/* $VF was: spr‰†﻿— */(abyte, i2);
      int j2 = i + 24;
      this.spr_u2026_ = sprjsfa.spr_u2446__u2021__uFEFF__u2014_/* $VF was: spr⑆‡﻿— */(abyte, i);
      i = j2 + 4;
      this.spr_u2031_ = sprjsfa.spr_u252B__u2020__uFEFF__u2014_/* $VF was: spr┫†﻿— */(abyte, j2);
      this.spr_u00B6__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i += 4;
      int k2 = i + 4;
      int l = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = k2 + 4;
      int i1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k2);
      int l2 = i + 4;
      int j1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      int k1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, l2);
      int i3 = k + l;
      i = l2 + 4;
      i = i3;
      if (l != 0) {
         this.spr_u2525__uFEFF__u2014_ = new sproxfa();
         this.spr_u2525__uFEFF__u2014_.spr_u2447__u2046__uFEFF__u2014_/* $VF was: spr⑇⁆﻿— */(abyte, i, i1, k + j1, k1);
      }
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 92 + (this.spr_u2525__uFEFF__u2014_ != null ? this.spr_u2525__uFEFF__u2014_.spr_u252F__u2013_/* $VF was: spr┯– */() : 0);
   }

      public void spr_u2550__u2018_(com.spire.presentation.packages.sprocga arg0, com.spire.presentation.packages.sprgsfa arg1, int arg2) throws com.spire.presentation.packages.sprrofa {
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.packages.sproxfa recoveredValue1 = ((com.spire.presentation.packages.sprmzfa)(this)).spr_u2525__uFEFF__u2014_;
      if (recoveredValue1 == null) {
         int recoveredValue2 = ((com.spire.presentation.packages.sprmzfa)(this)).spr_u252E__uFEFF__u2014_;
         if (recoveredValue2 != 15728673) {
            int recoveredValue3 = ((com.spire.presentation.packages.sprmzfa)(this)).spr_u252E__uFEFF__u2014_;
            if (recoveredValue3 != 5898313) {
               int recoveredValue4 = ((com.spire.presentation.packages.sprmzfa)(this)).spr_u252E__uFEFF__u2014_;
               if (recoveredValue4 != 10485961) {
                  int recoveredValue5 = ((com.spire.presentation.packages.sprmzfa)(this)).spr_u252E__uFEFF__u2014_;
                  if (recoveredValue5 != 11141161) {
                     super.spr_u2550__u2018_((com.spire.presentation.packages.sprocga)(arg0), (com.spire.presentation.packages.sprgsfa)(arg1), (int)(arg2));
                     return;
                  } else {
                     java.awt.Composite recoveredValue6 = com.spire.presentation.packages.sprocga.spr_u2444_;
                     java.awt.Rectangle recoveredValue7 = ((com.spire.presentation.packages.sprmzfa)(this)).spr_u203C_;
                     ((com.spire.presentation.packages.sprocga)(arg0)).spr_u2023__u2020__uFEFF__u2014_((java.awt.Composite)(recoveredValue6), (java.awt.Shape)(recoveredValue7));
                     super.spr_u2550__u2018_((com.spire.presentation.packages.sprocga)(arg0), (com.spire.presentation.packages.sprgsfa)(arg1), (int)(arg2));
                     return;
                  }
               } else {
                  java.awt.Composite recoveredValue8 = com.spire.presentation.packages.sprocga.spr_u00A7_;
                  java.awt.Rectangle recoveredValue9 = ((com.spire.presentation.packages.sprmzfa)(this)).spr_u203C_;
                  ((com.spire.presentation.packages.sprocga)(arg0)).spr_u2023__u2020__uFEFF__u2014_((java.awt.Composite)(recoveredValue8), (java.awt.Shape)(recoveredValue9));
                  super.spr_u2550__u2018_((com.spire.presentation.packages.sprocga)(arg0), (com.spire.presentation.packages.sprgsfa)(arg1), (int)(arg2));
                  return;
               }
            } else {
               java.awt.Rectangle recoveredValue10 = ((com.spire.presentation.packages.sprmzfa)(this)).spr_u203C_;
               ((com.spire.presentation.packages.sprocga)(arg0)).spr_u252A__u2020__uFEFF__u2014_((java.awt.Shape)(recoveredValue10));
               super.spr_u2550__u2018_((com.spire.presentation.packages.sprocga)(arg0), (com.spire.presentation.packages.sprgsfa)(arg1), (int)(arg2));
               return;
            }
         } else {
            java.awt.Rectangle recoveredValue11 = ((com.spire.presentation.packages.sprmzfa)(this)).spr_u203C_;
            ((com.spire.presentation.packages.sprocga)(arg0)).spr_u252A__u2020__uFEFF__u2014_((java.awt.Shape)(recoveredValue11));
            super.spr_u2550__u2018_((com.spire.presentation.packages.sprocga)(arg0), (com.spire.presentation.packages.sprgsfa)(arg1), (int)(arg2));
            return;
         }
      } else {
         com.spire.presentation.packages.sproxfa recoveredValue12 = ((com.spire.presentation.packages.sprmzfa)(this)).spr_u2525__uFEFF__u2014_;
         java.awt.image.BufferedImage recoveredValue13 = ((com.spire.presentation.packages.sproxfa)(recoveredValue12)).spr_u2021_;
         java.awt.image.BufferedImage recoveredValue14 = recoveredValue13;
         java.awt.Rectangle recoveredValue15 = ((com.spire.presentation.packages.sprmzfa)(this)).spr_u203C_;
         java.awt.Rectangle recoveredValue16 = this.spr_u257C__u2046__uFEFF__u2014_((java.awt.Rectangle)(recoveredValue15));
         java.awt.Rectangle recoveredValue17 = recoveredValue16;
         int recoveredValue18 = ((com.spire.presentation.packages.sprmzfa)(this)).spr_u252E__uFEFF__u2014_;
         ((com.spire.presentation.packages.sprocga)(arg0)).spr_u3027__u2021__uFEFF__u2014_((int)(recoveredValue18), (java.awt.image.BufferedImage)(recoveredValue14), (java.awt.Rectangle)(recoveredValue17), (java.awt.Rectangle)(null));
         super.spr_u2550__u2018_((com.spire.presentation.packages.sprocga)(arg0), (com.spire.presentation.packages.sprgsfa)(arg1), (int)(arg2));
         return;
      }
   }


   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 76;
   }

   private java.awt.Rectangle spr_u257C__u2046__uFEFF__u2014_(java.awt.Rectangle arg0) {
      int recoveredValue0 = ((java.awt.Rectangle)(arg0)).height;
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.awt.Rectangle)(arg0)).width;
      int recoveredValue3 = recoveredValue2;
      if (recoveredValue1 < 0) {
         int recoveredValue4 = ((java.awt.Rectangle)(arg0)).x;
         int recoveredValue5 = recoveredValue4;
         int recoveredValue6 = ((java.awt.Rectangle)(arg0)).y;
         int recoveredValue7 = recoveredValue6;
         if (recoveredValue1 >= 0) {
            if (recoveredValue3 >= 0) {
               java.awt.Rectangle recoveredValue9 = new java.awt.Rectangle((int)(recoveredValue5), (int)(recoveredValue7), (int)(recoveredValue3), (int)(recoveredValue1));
               return (java.awt.Rectangle)(recoveredValue9);
            } else {
               int recoveredValue10 = -(recoveredValue3);
               int recoveredValue11 = recoveredValue10;
               int recoveredValue12 = (recoveredValue5 - recoveredValue11);
               int recoveredValue13 = recoveredValue12;
               java.awt.Rectangle recoveredValue15 = new java.awt.Rectangle((int)(recoveredValue13), (int)(recoveredValue7), (int)(recoveredValue11), (int)(recoveredValue1));
               return (java.awt.Rectangle)(recoveredValue15);
            }
         } else {
            int recoveredValue16 = -(recoveredValue1);
            int recoveredValue17 = recoveredValue16;
            int recoveredValue18 = (recoveredValue7 - recoveredValue17);
            int recoveredValue19 = recoveredValue18;
            if (recoveredValue3 >= 0) {
               java.awt.Rectangle recoveredValue21 = new java.awt.Rectangle((int)(recoveredValue5), (int)(recoveredValue19), (int)(recoveredValue3), (int)(recoveredValue17));
               return (java.awt.Rectangle)(recoveredValue21);
            } else {
               int recoveredValue22 = -(recoveredValue3);
               int recoveredValue23 = recoveredValue22;
               int recoveredValue24 = (recoveredValue5 - recoveredValue23);
               int recoveredValue25 = recoveredValue24;
               java.awt.Rectangle recoveredValue27 = new java.awt.Rectangle((int)(recoveredValue25), (int)(recoveredValue19), (int)(recoveredValue23), (int)(recoveredValue17));
               return (java.awt.Rectangle)(recoveredValue27);
            }
         }
      } else {
         if (recoveredValue3 < 0) {
            int recoveredValue28 = ((java.awt.Rectangle)(arg0)).x;
            int recoveredValue29 = recoveredValue28;
            int recoveredValue30 = ((java.awt.Rectangle)(arg0)).y;
            int recoveredValue31 = recoveredValue30;
            if (recoveredValue1 >= 0) {
               if (recoveredValue3 >= 0) {
                  java.awt.Rectangle recoveredValue33 = new java.awt.Rectangle((int)(recoveredValue29), (int)(recoveredValue31), (int)(recoveredValue3), (int)(recoveredValue1));
                  return (java.awt.Rectangle)(recoveredValue33);
               } else {
                  int recoveredValue34 = -(recoveredValue3);
                  int recoveredValue35 = recoveredValue34;
                  int recoveredValue36 = (recoveredValue29 - recoveredValue35);
                  int recoveredValue37 = recoveredValue36;
                  java.awt.Rectangle recoveredValue39 = new java.awt.Rectangle((int)(recoveredValue37), (int)(recoveredValue31), (int)(recoveredValue35), (int)(recoveredValue1));
                  return (java.awt.Rectangle)(recoveredValue39);
               }
            } else {
               int recoveredValue40 = -(recoveredValue1);
               int recoveredValue41 = recoveredValue40;
               int recoveredValue42 = (recoveredValue31 - recoveredValue41);
               int recoveredValue43 = recoveredValue42;
               if (recoveredValue3 >= 0) {
                  java.awt.Rectangle recoveredValue45 = new java.awt.Rectangle((int)(recoveredValue29), (int)(recoveredValue43), (int)(recoveredValue3), (int)(recoveredValue41));
                  return (java.awt.Rectangle)(recoveredValue45);
               } else {
                  int recoveredValue46 = -(recoveredValue3);
                  int recoveredValue47 = recoveredValue46;
                  int recoveredValue48 = (recoveredValue29 - recoveredValue47);
                  int recoveredValue49 = recoveredValue48;
                  java.awt.Rectangle recoveredValue51 = new java.awt.Rectangle((int)(recoveredValue49), (int)(recoveredValue43), (int)(recoveredValue47), (int)(recoveredValue41));
                  return (java.awt.Rectangle)(recoveredValue51);
               }
            }
         } else {
            return (java.awt.Rectangle)(arg0);
         }
      }
   }
}
