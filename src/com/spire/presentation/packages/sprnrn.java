package com.spire.presentation.packages;

@sprtea
public class sprnrn {
   public float spr_u00A9_;
   public float spr_u2019_;
   public float spr_u00B6_;
   public sprru spr_u201C_ = sprbrn.spr_u2543__u2506_/* $VF was: spr╃┆ */(0);
   public float spr_u2018_;
   public static final float spr_u2020_ = 0.001F;
   public float spr_u2026_;
   public sprwbp spr_u203C_;
   public sprsuja[] spr_u201D_;
   public float spr_u2031_;

   public void spr_u2544__u2506_/* $VF was: spr╄┆ */(sprxqn sprxqn, float f, float f1, boolean i) {
      boolean flag;
      if (this.spr_u2026_ == 0.0F) {
         flag = (boolean)i;
         boolean flag1 = false;
         this.spr_u201D_[0] = new sprsuja(this.spr_u00B6_, 0.0F);
         this.spr_u201D_[1] = new sprsuja(this.spr_u00B6_, f1);
         this.spr_u201C_.spr_u250F__u2013_/* $VF was: spr┏– */(this.spr_u00B6_, 0.0F);
         this.spr_u201C_.spr_u2243__u00A9_/* $VF was: spr≃© */(this.spr_u00B6_, f1);
         this.spr_u201C_.spr_u2243__u00A9_/* $VF was: spr≃© */(this.spr_u00A9_, f1);
         this.spr_u201C_.spr_u2243__u00A9_/* $VF was: spr≃© */(this.spr_u00A9_, 0.0F);
      } else if (this.spr_u2018_ == 0.0F) {
         flag = (boolean)i;
         this.spr_u201D_[0] = new sprsuja(0.0F, this.spr_u2019_);
         this.spr_u201D_[1] = new sprsuja(f, this.spr_u2019_);
         this.spr_u201C_.spr_u250F__u2013_/* $VF was: spr┏– */(0.0F, this.spr_u2019_);
         this.spr_u201C_.spr_u2243__u00A9_/* $VF was: spr≃© */(f, this.spr_u2019_);
         this.spr_u201C_.spr_u2243__u00A9_/* $VF was: spr≃© */(f, this.spr_u2031_);
         this.spr_u201C_.spr_u2243__u00A9_/* $VF was: spr≃© */(0.0F, this.spr_u2031_);
      } else {
         float f2;
         float f3 = -(f2 = this.spr_u25D1__u2506_/* $VF was: spr◑┆ */(this.spr_u00B6_, this.spr_u2019_, this.spr_u2018_, this.spr_u2026_)) / this.spr_u2026_;
         float f4 = -(f2 + f * this.spr_u2018_) / this.spr_u2026_;
         this.spr_u201D_[0] = new sprsuja(0.0F, (float)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f3));
         this.spr_u201D_[1] = new sprsuja(f, (float)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f4));
         if (this.spr_u2031_ == 0.0F) {
            this.spr_u201C_.spr_u250F__u2013_/* $VF was: spr┏– */(0.0F, f3 + 1.0F);
            flag = (boolean)i;
            this.spr_u201C_.spr_u2243__u00A9_/* $VF was: spr≃© */(f, f4 + 1.0F);
            this.spr_u201C_.spr_u2243__u00A9_/* $VF was: spr≃© */(f, this.spr_u2031_);
            this.spr_u201C_.spr_u2243__u00A9_/* $VF was: spr≃© */(0.0F, this.spr_u2031_);
         } else {
            this.spr_u201C_.spr_u250F__u2013_/* $VF was: spr┏– */(0.0F, f3 - 1.0F);
            flag = (boolean)i;
            this.spr_u201C_.spr_u2243__u00A9_/* $VF was: spr≃© */(f, f4 - 1.0F);
            this.spr_u201C_.spr_u2243__u00A9_/* $VF was: spr≃© */(f, this.spr_u2031_);
            this.spr_u201C_.spr_u2243__u00A9_/* $VF was: spr≃© */(0.0F, this.spr_u2031_);
         }
      }

      if (flag) {
         sprghp sprghp = new sprghp(this.spr_u203C_);
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprxqn.spr_u2031_, this.spr_u201C_.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprxqn.spr_u2031_, sprghp);
      }
   }

   public float spr_u25D1__u2506_/* $VF was: spr◑┆ */(float f, float f1, float f2, float f3) {
      return -(f1 * f3 + f * f2);
   }

   public sprru spr_u215B__u2506_/* $VF was: spr⅛┆ */() {
      return this.spr_u201C_;
   }

   public sprnrn(float f, float f1, float f2, float f3, float f4, float f5, sprwbp sprwbp) {
      sprsuja[] asprsuja = new sprsuja[2];
      boolean flag = true;
      this.spr_u201D_ = asprsuja;
      this.spr_u00A9_ = f;
      this.spr_u2031_ = f1;
      this.spr_u00B6_ = f2;
      this.spr_u2019_ = f3;
      float f6;
      if (Math.abs(f4) < 0.001F) {
         f6 = f5;
         this.spr_u2018_ = 0.0F;
      } else {
         this.spr_u2018_ = f4;
         f6 = f5;
      }

      sprnrn sprnrn;
      if (Math.abs(f6) < 0.001F) {
         sprnrn = this;
         this.spr_u2026_ = 0.0F;
      } else {
         sprnrn = this;
         this.spr_u2026_ = f5;
      }

      sprnrn.spr_u203C_ = sprwbp;
   }
}
