package com.spire.presentation.packages;

import com.spire.presentation.drawing.animation.AnimationEffect;

public class sprnlr extends sprygr {
   public sprnlr(AnimationEffect animationeffect) {
      super(animationeffect);

      try {
         this.spr_u233B__u2541_/* $VF was: spr⌻╁ */();
      } catch (Exception exception) {
         exception.printStackTrace();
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

   @Override
   public float spr_u2541__u2541_/* $VF was: spr╁╁ */(int i, int j) {
      return i == j && ((spruqr)this).spr_u2031_ == sproxq.spr_u201D_ ? 0.0F : 1.0F;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public float[] spr_u2529__u2541_/* $VF was: spr┩╁ */(int i, int j) {
      float f = (float)Math.min(1.0 * i / j, 1.0);
      switch (sprzgr.spr_u2031_[((spruqr)this).spr_u2018_.spr_uFE34_.ordinal()]) {
         case 1:

            this.spr_u2031_ = (int)(this.spr_u2018_ / 2 * f);
            this.spr_u2020_ = this.spr_u2018_ - this.spr_u2031_;
            break;
         case 2:
            this.spr_u2031_ = (int)(this.spr_u2018_ / 2 * (1.0F - f));
            this.spr_u2020_ = (int)(this.spr_u2018_ / 2 * (1.0F + f));
            break;
         case 3:
            this.spr_u203C_ = (int)(this.spr_u201D_ / 2 * f);
            this.spr_u2026_ = this.spr_u201D_ - this.spr_u203C_;
            break;
         case 4:
            this.spr_u203C_ = (int)(this.spr_u201D_ / 2 * (1.0F - f));
            this.spr_u2026_ = (int)(this.spr_u201D_ / 2 * (1.0F + f));
      }

      float[] afloat = new float[4];
      boolean flag = true;
      afloat[0] = this.spr_u203C_;
      afloat[1] = this.spr_u2026_;
      afloat[2] = this.spr_u2031_;
      afloat[3] = this.spr_u2020_;
      return afloat;
   }

   @Override
   public void spr_u2543__u2540_/* $VF was: spr╃╀ */() throws Exception {
   }

   @Override
   public void spr_u322D__u20DF__u2536_/* $VF was: spr㈭⃟┶ */() throws Exception {
   }

   @Override
   public void spr_u233B__u2541_/* $VF was: spr⌻╁ */() throws Exception {
      ((spruqr)this).spr_u2031_ = ((spruqr)this).spr_u2018_.spr_u2023_;
      ((spruqr)this).spr_u2020_ = this.spr_u201C_ = ((spruqr)this).spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
      ((spruqr)this).spr_u203C_ = ((spruqr)this).spr_u2026_ = ((spruqr)this).spr_u201D_.spr_u3181_();
      if (((spruqr)this).spr_u2031_ == sproxq.spr_u2031_) {
         this.spr_u2543__u2540_/* $VF was: spr╃╀ */();
      } else if (((spruqr)this).spr_u2031_ == sproxq.spr_u201D_) {
         this.spr_u322D__u20DF__u2536_/* $VF was: spr㈭⃟┶ */();
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprtmha.spr_u2156__u201C_/* $VF was: spr⅖“ */("m\b\\\u000fK\u0013Z]G\u000e\u000e\u0013A\t\u000e\u000e[\r^\u0012\\\tK\u0019\u000e"))
               .append(((spruqr)this).spr_u2018_.spr_u2023_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
               .toString()
         );
      }
   }
}
