package com.spire.presentation.packages;

import com.spire.presentation.drawing.animation.AnimationEffect;

public class spruor extends spruqr {
   private float spr_u201D_;
   private float spr_u2031_;

   public spruor(AnimationEffect animationeffect) {
      super(animationeffect);

      try {
         this.spr_u233B__u2541_/* $VF was: spr⌻╁ */();
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u322D__u20DF__u2536_/* $VF was: spr㈭⃟┶ */() throws Exception {
      switch (sprtir.spr_u2031_[this.spr_u2018_.spr_uFE34_.ordinal()]) {
         case 1:

            this.spr_u201C_ = super.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            this.spr_u2026_ = this.spr_u201D_;
            return;
         case 2:
            this.spr_u201C_ = super.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            this.spr_u2026_ = -super.spr_u201D_.getHeight();
            return;
         case 3:
            this.spr_u2026_ = super.spr_u201D_.spr_u3181_();
            this.spr_u201C_ = -super.spr_u201D_.getWidth();
            return;
         case 4:
            this.spr_u2026_ = super.spr_u201D_.spr_u3181_();
            this.spr_u201C_ = this.spr_u2031_;
            return;
         case 5:
            this.spr_u201C_ = -super.spr_u201D_.getWidth();
            this.spr_u2026_ = -super.spr_u201D_.getHeight();
            return;
         case 6:
            this.spr_u201C_ = this.spr_u2031_;
            this.spr_u2026_ = -super.spr_u201D_.getHeight();
            return;
         case 7:
            this.spr_u201C_ = -super.spr_u201D_.getWidth();
            this.spr_u2026_ = this.spr_u201D_;
            return;
         case 8:
            this.spr_u201C_ = this.spr_u2031_;
            this.spr_u2026_ = this.spr_u201D_;
            return;
         default:
            throw new sprmmia(this.spr_u2018_.spr_uFE34_.getName());
      }
   }

   @Override
   public float spr_u2541__u2541_/* $VF was: spr╁╁ */(int i, int j) {
      return 1.0F;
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
   public void spr_u233B__u2541_/* $VF was: spr⌻╁ */() throws Exception {
      super.spr_u201D_ = this.spr_u2018_.spr_u203C_;
      this.spr_u2031_ = (float)super.spr_u201D_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u203C_ / 12700.0F;
      this.spr_u201D_ = (float)super.spr_u201D_.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u201C_ / 12700.0F;
      super.spr_u2031_ = this.spr_u2018_.spr_u2023_;
      if (super.spr_u2031_ == sproxq.spr_u2031_) {
         this.spr_u201C_ = super.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         this.spr_u2026_ = super.spr_u201D_.spr_u3181_();
         this.spr_u2543__u2540_/* $VF was: spr╃╀ */();
      } else if (super.spr_u2031_ == sproxq.spr_u201D_) {
         this.spr_u2020_ = super.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
         this.spr_u203C_ = super.spr_u201D_.spr_u3181_();
         this.spr_u322D__u20DF__u2536_/* $VF was: spr㈭⃟┶ */();
      } else {
         throw new IllegalArgumentException(
            new StringBuilder()
               .insert(0, sprjsg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012Q#V4J%\u00048WqJ>PqW$T!K#P4@q"))
               .append(this.spr_u2018_.spr_u2023_.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */())
               .toString()
         );
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2543__u2540_/* $VF was: spr╃╀ */() throws Exception {
      switch (sprtir.spr_u2031_[this.spr_u2018_.spr_uFE34_.ordinal()]) {
         case 1:

            this.spr_u2020_ = super.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            this.spr_u203C_ = this.spr_u201D_;
            return;
         case 2:
            this.spr_u2020_ = super.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            this.spr_u203C_ = -super.spr_u201D_.getHeight();
            return;
         case 3:
            this.spr_u203C_ = super.spr_u201D_.spr_u3181_();
            this.spr_u2020_ = -super.spr_u201D_.getWidth();
            return;
         case 4:
            this.spr_u203C_ = super.spr_u201D_.spr_u3181_();
            this.spr_u2020_ = this.spr_u2031_;
            return;
         case 5:
            this.spr_u2020_ = -super.spr_u201D_.getWidth();
            this.spr_u203C_ = -super.spr_u201D_.getHeight();
            return;
         case 6:
            this.spr_u2020_ = this.spr_u2031_;
            this.spr_u203C_ = -super.spr_u201D_.getHeight();
            return;
         case 7:
            this.spr_u2020_ = -super.spr_u201D_.getWidth();
            this.spr_u203C_ = this.spr_u201D_;
            return;
         case 8:
            this.spr_u2020_ = this.spr_u2031_;
            this.spr_u203C_ = this.spr_u201D_;
            return;
         default:
            throw new sprmmia(this.spr_u2018_.spr_uFE34_.getName());
      }
   }
}
