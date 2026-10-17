package com.spire.presentation.packages;

import java.awt.geom.AffineTransform;
import java.awt.geom.PathIterator;

public class sprmbga implements PathIterator {
   private int spr_u2020_;
   private static int[] spr_u2026_;
   private final AffineTransform spr_u203C_;
   private final spricga spr_u201D_;
   private int spr_u2031_ = 0;

   @Override
   public int currentSegment(double[] adouble) {
      byte[] abyte;
      int i = (abyte = this.spr_u201D_.spr_u215F__u253A_/* $VF was: spr⅟┺ */())[this.spr_u2031_] & 7;
      int j;
      byte[] abyte1;
      if ((j = spr_u2026_[i]) > 0 && this.spr_u203C_ != null) {
         abyte1 = abyte;
         this.spr_u203C_.transform(this.spr_u201D_.spr_u25A8__u2042__uFEFF__u2014_/* $VF was: spr▨⁂﻿— */(), this.spr_u2020_, adouble, 0, j / 2);
      } else {
         if (this.spr_u2020_ + j > this.spr_u201D_.spr_u2584__u2046__uFEFF__u2014_/* $VF was: spr▄⁆﻿— */()) {
            spramja.spr_u2536__u253D_/* $VF was: spr┶┽ */(
               new StringBuilder()
                  .insert(0, sprovja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000ev\u001bg\u0001v\u0006m\u0001\u0018oR K!V\u0006F7\u001f"))
                  .append(this.spr_u2020_)
                  .append(sprwmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e%\\p_F]j@aA8"))
                  .append(j)
                  .append(sprovja.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u0002,M P+QaN*L(V'\u001f"))
                  .append(adouble.length)
                  .toString()
            );
            spramja.spr_u2536__u253D_/* $VF was: spr┶┽ */(
               new StringBuilder()
                  .insert(0, sprwmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("bWqqj]wVvqjGkF-\u001b8"))
                  .append(this.spr_u201D_.spr_u2584__u2046__uFEFF__u2014_/* $VF was: spr▄⁆﻿— */())
                  .append(sprovja.spr_u2156__u201C_/* $VF was: spr⅖“ */("c\u0002(G;r K!V\fM:L;\nf\u001f"))
                  .append(this.spr_u201D_.spr_u2528__u2519_/* $VF was: spr┨┙ */())
                  .append(sprwmq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e%U`FQKuWvqjGkF-\u001b8"))
                  .append(this.spr_u201D_.spr_u246B__u203B__uFEFF__u2014_/* $VF was: spr⑫※﻿— */())
                  .toString()
            );
            spramja.spr_u2536__u253D_/* $VF was: spr┶┽ */(sprovja.spr_u2156__u201C_/* $VF was: spr⅖“ */(";[?G<\u0018"));
            sprjgga.spr_u2532__u2523_/* $VF was: spr┲┣ */(abyte, 0, abyte.length);
         }

         float[] afloat = this.spr_u201D_.spr_u25A8__u2042__uFEFF__u2014_/* $VF was: spr▨⁂﻿— */();

         int k;
         for (int l = k = 0; l < j; l = k) {
            int i1 = k;
            double d0 = afloat[this.spr_u2020_ + k];
            k++;
            adouble[i1] = d0;
         }

         abyte1 = abyte;
      }

      return abyte1[this.spr_u2031_ + j / 2 - 1];
   }

   public sprmbga(spricga spricga, AffineTransform affinetransform) {
      this.spr_u2020_ = 0;
      this.spr_u201D_ = spricga;
      this.spr_u203C_ = affinetransform;
   }

   @Override
   public int getWindingRule() {
      return this.spr_u201D_.spr_u257F__u2021__uFEFF__u2014_/* $VF was: spr╿‡﻿— */();
   }

   public sprmbga(spricga spricga) {
      this(spricga, null);
   }

   @Override
   public boolean isDone() {
      return this.spr_u2031_ >= this.spr_u201D_.spr_u246B__u203B__uFEFF__u2014_/* $VF was: spr⑫※﻿— */();
   }

   @Override
   public void next() {
      int i = this.spr_u201D_.spr_u215F__u253A_/* $VF was: spr⅟┺ */()[this.spr_u2031_] & 7;
      this.spr_u2031_ = this.spr_u2031_ + spr_u2026_[i] / 2;
      this.spr_u2020_ = this.spr_u2020_ + spr_u2026_[i];
   }

   static {
      int[] aint = new int[5];
      boolean flag = true;
      aint[0] = 2;
      aint[1] = 2;
      aint[2] = 4;
      aint[3] = 6;
      aint[4] = 2;
      spr_u2026_ = aint;
   }

   @Override
   public int currentSegment(float[] afloat) {
      double[] adouble = sprhbga.spr_u21A0__u2042__uFEFF__u2014_/* $VF was: spr↠⁂﻿— */(afloat, null);
      int i = this.currentSegment(adouble);
      sprhbga.spr_u2579__u2042__uFEFF__u2014_/* $VF was: spr╹⁂﻿— */(adouble, afloat);
      return i;
   }
}
