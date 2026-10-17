package com.spire.presentation.packages;

import com.spire.presentation.charts.entity.ChartTextArea;
import java.awt.Dimension;
import java.awt.Rectangle;
import java.io.IOException;
import java.io.UnsupportedEncodingException;

public class sprrcga extends spridga {
   public short spr_u253B_;
   public Dimension spr_u2584_;
   public String spr_u258F__uFEFF__u2014_;
   public int spr_u2538_;
   public byte[] spr_u222B__uFEFF__u2014_ = null;
   public Dimension spr_u2544__uFEFF__u2014_;
   public byte[] spr_u2506__uFEFF__u2014_ = null;
   public int spr_u215F_;
   public int spr_u00B6__uFEFF__u2014_;
   public String[] spr_u2525__uFEFF__u2014_;
   public int spr_u252E__uFEFF__u2014_;
   public Rectangle spr_u201D_;
   public Rectangle spr_u2031_;

   @Override
   public void spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga sprocga, sprgsfa sprgsfa, int i) throws sprrofa {
      sprocga.spr_u250C_.ensureCapacity(this.spr_u253B_);
      sprocga.spr_u21AE_.spr_u222D_ = new Rectangle(0, 0, this.spr_u2544__uFEFF__u2014_.width, this.spr_u2544__uFEFF__u2014_.height);
      sprocga.spr_u21AE_.spr_u00A7_ = (Rectangle)sprocga.spr_u21AE_.spr_u222D_.clone();
      sprocga.spr_u2500_ = this.spr_u2544__uFEFF__u2014_.getWidth() / this.spr_u2584_.getWidth();
      sprocga.spr_u244A_ = this.spr_u2544__uFEFF__u2014_.getHeight() / this.spr_u2584_.getHeight();
      sprocga.spr_uFE3B_ = this.spr_u2544__uFEFF__u2014_;
      sprocga.spr_u2501_ = this.spr_u2584_;
      super.spr_u2550__u2018_/* $VF was: spr═‘ */(sprocga, sprgsfa, i);
   }

   @Override
   public void spr_u2586__u00AC_/* $VF was: spr▆¬ */(byte[] abyte, int i, int j) throws sprrofa, IOException {
      int k = i - 8;
      if (j < 80) {
         throw new sprrofa(ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("V\u0013k\b\"\u0012q[l\u0014v[G6D[d\u0012n\u001e"));
      }

      int l = j;
      int i2 = i + 16;
      this.spr_u201D_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i);
      i = i2 + 16;
      this.spr_u2031_ = sprjsfa.spr_u252B__u2021__uFEFF__u2014_/* $VF was: spr┫‡﻿— */(abyte, i2);
      int j2 = i + 4;
      int i1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      if (i1 != 1179469088) {
         throw new sprrofa(sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("8S\u0005HLR\u001f\u001b\u0002T\u0018\u001b)v*\u001b\nR\u0000^"));
      }

      i = j2 + 4;
      this.spr_u00B6__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, j2);
      int k2 = i + 4;
      this.spr_u2538_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = k2 + 4;
      this.spr_u252E__uFEFF__u2014_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, k2);
      int l2 = i + 4;
      this.spr_u253B_ = sprjsfa.spr_u2531__u2020__uFEFF__u2014_/* $VF was: spr┱†﻿— */(abyte, i);
      i = l2 + 4;
      int j1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, l2);
      int k1 = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      int l1 = l;
      i += 4;
      if (j1 > 0 && k1 >= 88 && k1 + k + j1 * 2 <= j) {
         this.spr_u258F__uFEFF__u2014_ = new String(abyte, k1 + k, j1 * 2, ChartTextArea.spr_u2156__u201C_/* $VF was: spr⅖“ */("W/DV3MN>"));
         l = k1 + k;
         l1 = k1 + k + j1 * 2;
      }

      int i3 = i + 4;
      this.spr_u215F_ = sprjsfa.spr_u3004__u2021__uFEFF__u2014_/* $VF was: spr〄‡﻿— */(abyte, i);
      i = i3 + 8;
      this.spr_u2544__uFEFF__u2014_ = sprjsfa.spr_u2506__u2020__uFEFF__u2014_/* $VF was: spr┆†﻿— */(abyte, i3);
      int j3 = i + 8;
      this.spr_u2584_ = sprjsfa.spr_u2506__u2020__uFEFF__u2014_/* $VF was: spr┆†﻿— */(abyte, i);
      if (j3 < l) {
         byte[] abyte1 = new byte[l - j3];
         boolean flag = true;
         this.spr_u222B__uFEFF__u2014_ = abyte1;
         System.arraycopy(abyte, j3, this.spr_u222B__uFEFF__u2014_, 0, this.spr_u222B__uFEFF__u2014_.length);
      }

      if (l1 < j) {
         byte[] abyte2 = new byte[j - l1];
         boolean flag1 = true;
         this.spr_u2506__uFEFF__u2014_ = abyte2;
         System.arraycopy(abyte, l1, this.spr_u2506__uFEFF__u2014_, 0, this.spr_u2506__uFEFF__u2014_.length);
      }
   }

   @Override
   public int spr_u2528__u2018_/* $VF was: spr┨‘ */() {
      return 80
         + (this.spr_u222B__uFEFF__u2014_ != null ? this.spr_u222B__uFEFF__u2014_.length : 0)
         + (this.spr_u258F__uFEFF__u2014_ != null ? this.spr_u258F__uFEFF__u2014_.length() * 2 : 0)
         + (this.spr_u2506__uFEFF__u2014_ != null ? this.spr_u2506__uFEFF__u2014_.length : 0);
   }

   @Override
   public int spr_u2539__u2018_/* $VF was: spr┹‘ */() {
      return 1;
   }

   public sprrcga() {
      String[] astring = new String[3];
      boolean flag = true;
      this.spr_u2525__uFEFF__u2014_ = astring;
   }

   @Override
   public int spr_u2545__u2018_/* $VF was: spr╅‘ */(byte[] abyte, int i) {
      byte[] abyte1;
      byte[] abyte2;
      label46: {
         int k = i + 16;
         sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, i, this.spr_u201D_);
         i = k + 16;
         sprjsfa.spr_u2504__u2020__uFEFF__u2014_/* $VF was: spr┄†﻿— */(abyte, k, this.spr_u2031_);
         int l = i + 4;
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, 1179469088);
         i = l + 4;
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, l, this.spr_u00B6__uFEFF__u2014_);
         int i1 = i + 4;
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u2538_);
         i = i1 + 4;
         sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i1, this.spr_u252E__uFEFF__u2014_);
         int j1 = i + 2;
         sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, i, this.spr_u253B_);
         sprjsfa.spr_u2555__u2021__uFEFF__u2014_/* $VF was: spr╕‡﻿— */(abyte, j1, (short)0);
         abyte1 = null;
         i = j1 + 2;
         int j = 0;
         label45:
         if (this.spr_u258F__uFEFF__u2014_ != null) {
            try {
               abyte1 = this.spr_u258F__uFEFF__u2014_.getBytes(sprbrz.spr_u2156__u201C_/* $VF was: spr⅖“ */("9o*\u0016]\r ~"));
               j = 88 + (this.spr_u222B__uFEFF__u2014_ != null ? this.spr_u222B__uFEFF__u2014_.length : 0);
            } catch (UnsupportedEncodingException unsupportedencodingexception) {
               break label45;
            }

            abyte2 = abyte;
            break label46;
         }

         abyte2 = abyte;
      }

      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte2, i, abyte1 != null ? this.spr_u258F__uFEFF__u2014_.length() : 0);
      i += 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, abyte1 != null ? 88 : 0);
      i += 4;
      int k1 = i + 4;
      sprjsfa.spr_u2588__u2021__uFEFF__u2014_/* $VF was: spr█‡﻿— */(abyte, i, this.spr_u215F_);
      i = k1 + 8;
      sprjsfa.spr_u2510__u2020__uFEFF__u2014_/* $VF was: spr┐†﻿— */(abyte, k1, this.spr_u2544__uFEFF__u2014_);
      int l1 = i + 8;
      sprjsfa.spr_u2510__u2020__uFEFF__u2014_/* $VF was: spr┐†﻿— */(abyte, i, this.spr_u2584_);
      if (this.spr_u222B__uFEFF__u2014_ != null) {
         System.arraycopy(this.spr_u222B__uFEFF__u2014_, 0, abyte, l1, this.spr_u222B__uFEFF__u2014_.length);
         l1 += this.spr_u222B__uFEFF__u2014_.length;
      }

      if (this.spr_u258F__uFEFF__u2014_ != null) {
         System.arraycopy(abyte1, 0, abyte, l1, abyte1.length);
         l1 += abyte1.length;
      }

      if (this.spr_u2506__uFEFF__u2014_ != null) {
         System.arraycopy(this.spr_u2506__uFEFF__u2014_, 0, abyte, l1, this.spr_u2506__uFEFF__u2014_.length);
         l1 += this.spr_u2506__uFEFF__u2014_.length;
      }

      return l1;
   }
}
