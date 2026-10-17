package com.spire.presentation.drawing.animation;

import com.spire.presentation.AppException;
import com.spire.presentation.packages.spragr;
import com.spire.presentation.packages.sprefr;
import com.spire.presentation.packages.sprenz;
import com.spire.presentation.packages.sprhbr;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprsuja;
import com.spire.presentation.packages.spryvq;
import java.awt.geom.Point2D;
import java.lang.reflect.InvocationTargetException;

public class AnimationMotion extends CommonBehavior {
   public sprsuja spr_u2019_;
   public sprsuja spr_u00B6_;
   public sprsuja spr_u201C_;
   public sprsuja spr_u2018_ = new sprsuja(Float.NaN, Float.NaN);
   public float spr_u2020_;
   public MotionPath spr_u2026_;
   public String spr_u203C_;
   public AnimationMotionPathEditMode spr_u201D_;
   public Timing spr_u201D__Timing_;
   public AnimationMotionOrigin spr_u2031_;

   public void spr_u2444__u2539_/* $VF was: spr⑄┹ */(sprsuja sprsuja) {
      this.spr_u2018_ = sprsuja;
   }

   public float getRelativeAngle() {
      return this.spr_u2020_;
   }

   public AnimationMotionOrigin getOrigin() {
      return this.spr_u2031_;
   }

   public void setFrom(Point2D point2d) {
      this.spr_u2444__u2539_/* $VF was: spr⑄┹ */(sprsuja.spr_u2550__u232E__uFEFF__u2014_/* $VF was: spr═⌮﻿— */(point2d));
   }

   public String getPointsType() {
      return this.spr_u203C_;
   }

   public Point2D getTo() {
      return sprsuja.spr_u2544__u232E__uFEFF__u2014_/* $VF was: spr╄⌮﻿— */(this.spr_u233B__u253A_/* $VF was: spr⌻┺ */());
   }

   public void setPath(MotionPath motionpath) {
      this.spr_u2026_ = motionpath;
   }

   public AnimationMotion() {
      this.spr_u00B6_ = new sprsuja(Float.NaN, Float.NaN);
      this.spr_u201C_ = new sprsuja(Float.NaN, Float.NaN);
      this.spr_u2019_ = new sprsuja(Float.NaN, Float.NaN);
   }

   public Point2D getBy() {
      return sprsuja.spr_u2544__u232E__uFEFF__u2014_/* $VF was: spr╄⌮﻿— */(this.spr_u2154__u2539_/* $VF was: spr⅔┹ */());
   }

   public sprsuja spr_u2539__u2539_/* $VF was: spr┹┹ */() {
      return this.spr_u2018_;
   }

   @Override
   public void spr_u2022__u253A_/* $VF was: spr•┺ */(spragr spragr) throws AppException {
      sprefr sprefr = (sprefr)spragr;
      this.setOrigin(AnimationMotionOrigin.getAnimationMotionOriginFromValue(sprefr.spr_u00A7_.spr_u2540_/* $VF was: spr╀ */()));
      this.setPathEditMode(AnimationMotionPathEditMode.getAnimationMotionPathEditModeFromValue(sprefr.spr_u2022_.spr_u2540_/* $VF was: spr╀ */()));
      this.setRelativeAngle(sprefr.spr_u2021_);
      this.spr_u203C_ = sprefr.spr_u2019_;
      this.setPath(MotionPath.spr_u25A9__u2539_/* $VF was: spr▩┹ */(sprefr.spr_u203C_, sprefr.spr_u2019_));
      if (sprefr.spr_u00AE_ != null) {
         this.spr_u2018_ = new sprsuja();
         this.spr_u2018_.spr_u25A0__u253F_/* $VF was: spr■┿ */(sprefr.spr_u00AE_.spr_u2511__u253B_/* $VF was: spr┑┻ */("x", "", 0.0F));
         this.spr_u2018_.spr_u2514__u253F_/* $VF was: spr└┿ */(sprefr.spr_u00AE_.spr_u2511__u253B_/* $VF was: spr┑┻ */("y", "", 0.0F));
      }

      if (sprefr.spr_u00A9_ != null) {
         this.spr_u00B6_ = new sprsuja();
         this.spr_u00B6_.spr_u25A0__u253F_/* $VF was: spr■┿ */(sprefr.spr_u00A9_.spr_u2511__u253B_/* $VF was: spr┑┻ */("x", "", 0.0F));
         this.spr_u00B6_.spr_u2514__u253F_/* $VF was: spr└┿ */(sprefr.spr_u00A9_.spr_u2511__u253B_/* $VF was: spr┑┻ */("y", "", 0.0F));
      }

      if (sprefr.spr_u2046_ != null) {
         this.spr_u201C_ = new sprsuja();
         this.spr_u201C_.spr_u25A0__u253F_/* $VF was: spr■┿ */(sprefr.spr_u2046_.spr_u2511__u253B_/* $VF was: spr┑┻ */("x", "", 0.0F));
         this.spr_u201C_.spr_u2514__u253F_/* $VF was: spr└┿ */(sprefr.spr_u2046_.spr_u2511__u253B_/* $VF was: spr┑┻ */("y", "", 0.0F));
      }

      if (sprefr.spr_u2031_ != null) {
         this.spr_u2019_ = new sprsuja();
         this.spr_u2019_.spr_u25A0__u253F_/* $VF was: spr■┿ */(sprefr.spr_u2031_.spr_u2511__u253B_/* $VF was: spr┑┻ */("x", "", 0.0F));
         this.spr_u2019_.spr_u2514__u253F_/* $VF was: spr└┿ */(sprefr.spr_u2031_.spr_u2511__u253B_/* $VF was: spr┑┻ */("y", "", 0.0F));
      }

      super.spr_u2022__u253A_/* $VF was: spr•┺ */(spragr);
   }

   public void setRotationCenter(Point2D point2d) {
      this.spr_u2527__u253A_/* $VF was: spr┧┺ */(sprsuja.spr_u2550__u232E__uFEFF__u2014_/* $VF was: spr═⌮﻿— */(point2d));
   }

   public Point2D getRotationCenter() {
      return sprsuja.spr_u2544__u232E__uFEFF__u2014_/* $VF was: spr╄⌮﻿— */(this.spr_u06E9__u253A_/* $VF was: spr۩┺ */());
   }

   public void setPathEditMode(AnimationMotionPathEditMode animationmotionpatheditmode) {
      this.spr_u201D_ = animationmotionpatheditmode;
   }

   public AnimationMotionPathEditMode getPathEditMode() {
      return this.spr_u201D_;
   }

   public sprsuja spr_u06E9__u253A_/* $VF was: spr۩┺ */() {
      return this.spr_u2019_;
   }

   public void setTo(Point2D point2d) {
      this.spr_u233E__u2539_/* $VF was: spr⌾┹ */(sprsuja.spr_u2550__u232E__uFEFF__u2014_/* $VF was: spr═⌮﻿— */(point2d));
   }

   public sprsuja spr_u233B__u253A_/* $VF was: spr⌻┺ */() {
      return this.spr_u00B6_;
   }

   public void spr_u233E__u2539_/* $VF was: spr⌾┹ */(sprsuja sprsuja) {
      this.spr_u00B6_ = sprsuja;
   }

   @Override
   public void spr_u253E__u253A_/* $VF was: spr┾┺ */(spragr[] aspragr) throws IllegalAccessException, InvocationTargetException, InstantiationException, AppException {
      boolean flag = false;
      aspragr[0] = new sprefr();
      sprefr a = (sprefr)aspragr[0];
      a.spr_u00A7_ = spryvq.spr_u2535__u2539_/* $VF was: spr┵┹ */(this.getOrigin().getValue());
      a.spr_u2022_ = sprhbr.spr_u2502__u2539_/* $VF was: spr│┹ */(this.getPathEditMode().getValue());
      a.spr_u2021_ = this.getRelativeAngle();
      a.spr_u203C_ = MotionPath.spr_u222E__u253A_/* $VF was: spr∮┺ */(this.spr_u2026_);
      a.spr_u2019_ = MotionPath.spr_u257F__u2539_/* $VF was: spr╿┹ */(this.spr_u2026_);
      sprnxy sprnxy = null;

      try {
         sprnxy = this.spr_u2022_.spr_uFE3B_.spr_u2026_.spr_u251D__u00AE_/* $VF was: spr┝® */().spr_u203B__u2591_/* $VF was: spr※░ */();
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      String s = sprenz.spr_u201C_;
      String s1 = sprnxy.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
      if (this.spr_u2018_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() != Float.NaN && this.spr_u2018_.spr_u3181_() != Float.NaN) {
         a.spr_u00AE_ = (sprhfr)sprnxy.createElement(s1, "from", s);
         a.spr_u00AE_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         a.spr_u00AE_.spr_u258D__u253A_/* $VF was: spr▍┺ */("x", "", this.spr_u2018_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         a.spr_u00AE_.spr_u258D__u253A_/* $VF was: spr▍┺ */("y", "", this.spr_u2018_.spr_u3181_());
      }

      if (this.spr_u00B6_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() != Float.NaN && this.spr_u00B6_.spr_u3181_() != Float.NaN) {
         a.spr_u00A9_ = (sprhfr)sprnxy.createElement(s1, "to", s);
         a.spr_u00A9_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         a.spr_u00A9_.spr_u258D__u253A_/* $VF was: spr▍┺ */("x", "", this.spr_u00B6_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         a.spr_u00A9_.spr_u258D__u253A_/* $VF was: spr▍┺ */("y", "", this.spr_u00B6_.spr_u3181_());
      }

      if (this.spr_u201C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() != Float.NaN && this.spr_u201C_.spr_u3181_() != Float.NaN) {
         a.spr_u2046_ = (sprhfr)sprnxy.createElement(s1, "by", s);
         a.spr_u2046_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         a.spr_u2046_.spr_u258D__u253A_/* $VF was: spr▍┺ */("x", "", this.spr_u201C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         a.spr_u2046_.spr_u258D__u253A_/* $VF was: spr▍┺ */("y", "", this.spr_u201C_.spr_u3181_());
      }

      if (this.spr_u2019_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() != Float.NaN && this.spr_u2019_.spr_u3181_() != Float.NaN) {
         a.spr_u2031_ = (sprhfr)sprnxy.createElement(s1, "rCtr", s);
         a.spr_u2031_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         a.spr_u2031_.spr_u258D__u253A_/* $VF was: spr▍┺ */("x", "", this.spr_u2019_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         a.spr_u2031_.spr_u258D__u253A_/* $VF was: spr▍┺ */("y", "", this.spr_u2019_.spr_u3181_());
      }

      super.spr_u253E__u253A_/* $VF was: spr┾┺ */(aspragr);
   }

   public void spr_u250D__u253A_/* $VF was: spr┍┺ */(sprsuja sprsuja) {
      this.spr_u201C_ = sprsuja;
   }

   public sprsuja spr_u2154__u2539_/* $VF was: spr⅔┹ */() {
      return this.spr_u201C_;
   }

   public void setRelativeAngle(float f) {
      this.spr_u2020_ = f;
   }

   public MotionPath getPath() {
      return this.spr_u2026_;
   }

   public void spr_u2527__u253A_/* $VF was: spr┧┺ */(sprsuja sprsuja) {
      this.spr_u2019_ = sprsuja;
   }

   public void setOrigin(AnimationMotionOrigin animationmotionorigin) {
      this.spr_u2031_ = animationmotionorigin;
   }

   public Point2D getFrom() {
      return sprsuja.spr_u2544__u232E__uFEFF__u2014_/* $VF was: spr╄⌮﻿— */(this.spr_u2539__u2539_/* $VF was: spr┹┹ */());
   }

   public void setBy(Point2D point2d) {
      this.spr_u250D__u253A_/* $VF was: spr┍┺ */(sprsuja.spr_u2550__u232E__uFEFF__u2014_/* $VF was: spr═⌮﻿— */(point2d));
   }
}
