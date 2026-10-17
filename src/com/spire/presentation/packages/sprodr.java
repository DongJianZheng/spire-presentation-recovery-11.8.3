package com.spire.presentation.packages;

import com.spire.presentation.drawing.ColorFormat;

public class sprodr implements sprefa {
   private static float spr_u2540__u253B_(float value) {
      if (value < 0.0F) return 0.0F;
      if (value > 1.0F) return 1.0F;
      return value;
   }

   public static sprodr spr_u2018_ = new sprodr(1.0F, 1.0F, 1.0F);
   public float spr_u2020_ = 1.0F;
   public float spr_u2026_;
   public float spr_u203C_;
   public static sprodr spr_u201D_ = new sprodr(0.0F, 0.0F, 0.0F);
   public float spr_u2031_;

   public boolean spr_u2121__u253B_/* $VF was: spr℡┻ */(sprodr sprodr) {
      return sprodr != null && this.spr_u2020_ == sprodr.spr_u2020_ && this.spr_u203C_ == sprodr.spr_u203C_ && this.spr_u2026_ == sprodr.spr_u2026_ && this.spr_u2031_ == sprodr.spr_u2031_;
   }

   public sprodr(sprmqja sprmqja) {
      this.spr_u2020_ = sprmqja.spr_u2589__u233C__uFEFF__u2014_/* $VF was: spr▉⌼﻿— */() / 255.0F;
      this.spr_u203C_ = sprmqja.spr_u201D__u233E__uFEFF__u2014_/* $VF was: spr”⌾﻿— */() / 255.0F;
      this.spr_u2026_ = sprmqja.spr_u2156__u233C__uFEFF__u2014_/* $VF was: spr⅖⌼﻿— */() / 255.0F;
      this.spr_u2031_ = sprmqja.spr_u2018__u233E__uFEFF__u2014_/* $VF was: spr‘⌾﻿— */() / 255.0F;
   }

   public sprodr(sprodr sprodr) {
      if (sprodr != null) {
         this.spr_u2020_ = sprodr.spr_u2020_;
         this.spr_u203C_ = sprodr.spr_u203C_;
         this.spr_u2026_ = sprodr.spr_u2026_;
         this.spr_u2031_ = sprodr.spr_u2031_;
      } else {
         this.spr_u203C_ = this.spr_u2026_ = this.spr_u2031_ = 0.0F;
         this.spr_u2020_ = 1.0F;
      }
   }

   public static sprodr spr_u25A5__u253B_/* $VF was: spr▥┻ */(float f, float f1, float f2) {
      sprodr sprodr = new sprodr(0.0F, 0.0F, 0.0F);
      sprodr.spr_u3180__u253A_/* $VF was: sprㆀ┺ */(f, f1, f2);
      return sprodr;
   }

   @Override
   public boolean equals(Object object) {
      return object != null && this.getClass() == object.getClass() ? this.spr_u2121__u253B_/* $VF was: spr℡┻ */((sprodr)object) : false;
   }

   public sprodr(float f, float f1, float f2) {
      this.spr_u203C_ = f;
      this.spr_u2026_ = f1;
      this.spr_u2031_ = f2;
   }

   public sprmqja spr_u224C__u00B6_/* $VF was: spr≌¶ */() {
      return sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(
         (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(spr_u2540__u253B_/* $VF was: spr╀┻ */(this.spr_u2020_) * 255.0F) & 0xFF,
         (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(spr_u2540__u253B_/* $VF was: spr╀┻ */(this.spr_u203C_) * 255.0F) & 0xFF,
         (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(spr_u2540__u253B_/* $VF was: spr╀┻ */(this.spr_u2026_) * 255.0F) & 0xFF,
         (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(spr_u2540__u253B_/* $VF was: spr╀┻ */(this.spr_u2031_) * 255.0F) & 0xFF
      );
   }

   @Override
   public int hashCode() {
      return Float.floatToIntBits(this.spr_u2020_) ^ Float.floatToIntBits(this.spr_u203C_) ^ Float.floatToIntBits(this.spr_u2026_) ^ Float.floatToIntBits(this.spr_u2031_);
   }

   public void spr_u3180__u253A_/* $VF was: sprㆀ┺ */(float f, float f1, float f2) {
      if (f1 < 1.0E-4) {
         this.spr_u203C_ = this.spr_u2026_ = this.spr_u2031_ = f2;
      } else {
         float f3 = f2 < 0.5 ? f2 * (1.0F + f1) : f2 * (1.0F - f1) + f1;
         float f4;
         float f5 = f4 = 2.0F * f2 - f3;
         this.spr_u203C_ = ColorFormat.spr_u3027__u253A_/* $VF was: spr〧┺ */(ColorFormat.spr_u253E__u2547_/* $VF was: spr┾╇ */(f4, f3, f + 120.0F), 0.0F, 1.0F);
         this.spr_u2026_ = ColorFormat.spr_u3027__u253A_/* $VF was: spr〧┺ */(ColorFormat.spr_u253E__u2547_/* $VF was: spr┾╇ */(f4, f3, f), 0.0F, 1.0F);
         this.spr_u2031_ = ColorFormat.spr_u3027__u253A_/* $VF was: spr〧┺ */(ColorFormat.spr_u253E__u2547_/* $VF was: spr┾╇ */(f5, f3, f - 120.0F), 0.0F, 1.0F);
      }
   }

   public sprodr(float f, float f1, float f2, float f3) {
      this.spr_u2020_ = f;
      this.spr_u203C_ = f1;
      this.spr_u2026_ = f2;
      this.spr_u2031_ = f3;
   }
}
