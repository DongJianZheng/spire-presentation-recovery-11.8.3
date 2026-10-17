package com.spire.presentation.packages;

import java.awt.Point;
import java.awt.Rectangle;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;

public final class sprrlfa extends sprkqfa {
   public int spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa {
      int k = i;
      short short3 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i + 2);
      int i1 = i + 4;
      this.spr_u201D_ = new Point(short3, sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i));
      i = i1 + 2;
      short short1 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i1);
      this.spr_u2020_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      int j1 = this.spr_u2020_ & 6;
      i += 2;
      if (j1 != 0) {
         int l1 = i;
         i += 8;
         this.spr_u2018_ = sprjsfa.spr_u322C__u20DD__u2021__uFEFF__u2014_/* $VF was: spr㈬⃝‡﻿— */(abyte, l1);
      }

      this.spr_u2026_ = spr_u2546__u2020__uFEFF__u2014_/* $VF was: spr╆†﻿— */(abyte, i, short1);
      if ((i = i + (short1 + 1) / 2 * 2) < j - 1) {
         j1 = 0;
         int[] aint1 = new int[Math.min(short1, (j - i) / 2)];
         boolean flag = true;
         this.spr_u203C_ = aint1;

         for (int l = 0; j1 < this.spr_u203C_.length; j1 = l) {
            int[] aint = this.spr_u203C_;
            int k1 = l;
            short short2 = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
            l++;
            aint[k1] = short2;
            i += 2;
         }
      }

      return i - k;
   }

   public sprrlfa(String s, Charset charset, Point point) {
      ByteBuffer bytebuffer;
      byte[] abyte = new byte[(bytebuffer = charset.encode(s)).remaining()];
      boolean flag = true;
      this.spr_u2026_ = abyte;
      bytebuffer.get(this.spr_u2026_);
      this.spr_u201D_ = point;
      this.spr_u2031_ = s;
   }

   public int spr_u252F__u2013_/* $VF was: spr┯– */() {
      return 8 + ((this.spr_u2020_ & 6) != 0 ? 8 : 0) + sprjsfa.spr_u2592__u2021__uFEFF__u2014_/* $VF was: spr▒‡﻿— */(this.spr_u2026_.length) + (this.spr_u203C_ != null ? this.spr_u203C_.length * 2 : 0);
   }

   public sprrlfa(String s, Charset charset, Rectangle rectangle) {
      this(s, charset, rectangle, null);
   }

   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      int k = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u201D_.y);
      i = k + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, k, (short)this.spr_u201D_.x);
      int l = i + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u2026_.length);
      i = l + 2;
      sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, l, (short)this.spr_u2020_);
      if ((this.spr_u2020_ & 6) != 0) {
         int i1 = i;
         i += 8;
         sprjsfa.spr_u2544__u2020__uFEFF__u2014_/* $VF was: spr╄†﻿— */(abyte, i1, this.spr_u2018_);
      }

      System.arraycopy(this.spr_u2026_, 0, abyte, i, this.spr_u2026_.length);
      i += sprjsfa.spr_u2592__u2021__uFEFF__u2014_/* $VF was: spr▒‡﻿— */(this.spr_u2026_.length);
      int j;
      if (this.spr_u203C_ != null) {
         for (int j1 = j = 0; j1 < this.spr_u203C_.length; j1 = j) {
            sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, (short)this.spr_u203C_[j++]);
            i += 2;
         }
      }

      return i;
   }

   public sprrlfa(String s, Charset charset, Rectangle rectangle, int[] aint) {
      ByteBuffer bytebuffer;
      byte[] abyte = new byte[(bytebuffer = charset.encode(s)).remaining()];
      boolean flag = true;
      this.spr_u2026_ = abyte;
      bytebuffer.get(this.spr_u2026_);
      this.spr_u201D_ = rectangle.getLocation();
      this.spr_u2018_ = rectangle;
      this.spr_u2020_ = 4;
      this.spr_u2031_ = s;
      if (aint != null && s.toCharArray().length == aint.length) {
         this.spr_u203C_ = (int[])aint.clone();
      }
   }

   public sprrlfa() {
   }
}
