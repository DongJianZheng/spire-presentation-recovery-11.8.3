package com.spire.presentation.packages;

import com.spire.presentation.drawing.animation.AnimationEffect;

public class sprjqr extends spruqr {
   @Override
   public void spr_u322D__u20DF__u2536_/* $VF was: spr㈭⃟┶ */() throws Exception {
      this.spr_u201C_ = this.spr_u2020_;
      this.spr_u2026_ = this.spr_u201D_.spr_u3181_() * 0.75F;
   }

   @Override
   public float spr_u2541__u2541_/* $VF was: spr╁╁ */(int i, int j) {
      float f = (float)Math.min(1.0 * i / j, 1.0);
      float a = this.spr_u201C__u2541_/* $VF was: spr“╁ */(f);
      if (this.spr_u2031_ == sproxq.spr_u2031_) {
         return a;
      } else {
         return this.spr_u2031_ == sproxq.spr_u201D_ ? 1.0F - a : -1.0F;
      }
   }

   @Override
   public void spr_u2543__u2540_/* $VF was: spr╃╀ */() throws Exception {
      this.spr_u2020_ = this.spr_u201C_;
      this.spr_u203C_ = this.spr_u201D_.spr_u3181_() * 0.75F;
   }

   @Override
   public void spr_u233B__u2541_/* $VF was: spr⌻╁ */() throws Exception {
      this.spr_u201D_ = this.spr_u2018_.spr_u203C_;
      this.spr_u2031_ = this.spr_u2018_.spr_u2023_;
      if (this.spr_u2031_ == sproxq.spr_u2031_) {
         this.spr_u201C_ = this.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         this.spr_u2026_ = this.spr_u201D_.spr_u3181_();
         this.spr_u2543__u2540_/* $VF was: spr╃╀ */();
      } else if (this.spr_u2031_ == sproxq.spr_u201D_) {
         this.spr_u2020_ = this.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         this.spr_u203C_ = this.spr_u201D_.spr_u3181_();
         this.spr_u322D__u20DF__u2536_/* $VF was: spr㈭⃟┶ */();
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, spryxha.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f?N8Y$HjU9\u001c$S>\u001c9I:L%N>Y.\u001c"))
               .append(this.spr_u2018_.spr_u2023_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
               .toString()
         );
      }
   }

   @Override
   public float[] spr_u251C__u2541_/* $VF was: spr├╁ */(float f, int i) {
      float a = (float)Math.min(1.0 * f / i, 1.0);
      float ax = this.spr_u201C__u2541_/* $VF was: spr“╁ */(a);
      float axx = this.spr_u2020_ + (this.spr_u201C_ - this.spr_u2020_) * ax;
      float f4 = this.spr_u203C_ + (this.spr_u2026_ - this.spr_u203C_) * ax;
      float[] afloat = new float[2];
      boolean flag = true;
      afloat[0] = axx;
      afloat[1] = f4;
      return afloat;
   }

   public sprjqr(AnimationEffect animationeffect) {
      super(animationeffect);

      try {
         this.spr_u233B__u2541_/* $VF was: spr⌻╁ */();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }
}
