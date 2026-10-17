package com.spire.presentation.drawing.animation;

import com.spire.presentation.AppException;
import com.spire.presentation.TriState;
import com.spire.presentation.packages.spragr;
import com.spire.presentation.packages.sprenz;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprigr;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprsuja;
import java.awt.geom.Point2D;
import java.lang.reflect.InvocationTargetException;

public class AnimationScale extends CommonBehavior {
   public TriState spr_u2026_;
   public sprsuja spr_u203C_ = new sprsuja(Float.NaN, Float.NaN);
   public sprsuja spr_u201D_;
   public sprsuja spr_u2031_ = new sprsuja(Float.NaN, Float.NaN);

   public void spr_u258A__u2539_/* $VF was: spr▊┹ */(sprsuja sprsuja) {
      this.spr_u203C_ = sprsuja;
   }

   public void setBy(Point2D point2d) {
      this.spr_u25A7__u2539_/* $VF was: spr▧┹ */(sprsuja.spr_u2550__u232E__uFEFF__u2014_/* $VF was: spr═⌮﻿— */(point2d));
   }

   public void spr_u25A7__u2539_/* $VF was: spr▧┹ */(sprsuja sprsuja) {
      this.spr_u201D_ = sprsuja;
   }

   public AnimationScale() {
      this.spr_u201D_ = new sprsuja(Float.NaN, Float.NaN);
      this.spr_u2026_ = TriState.NULL;
   }

   @Override
   public void spr_u2022__u253A_/* $VF was: spr•┺ */(spragr spragr) throws AppException {
      sprigr a;
      if ((a = (sprigr)spragr).spr_u2020_ != null) {
         this.spr_u203C_.spr_u25A0__u253F_/* $VF was: spr■┿ */(a.spr_u2020_.spr_u2511__u253B_/* $VF was: spr┑┻ */("x", "", 0.0F));
         this.spr_u203C_.spr_u2514__u253F_/* $VF was: spr└┿ */(a.spr_u2020_.spr_u2511__u253B_/* $VF was: spr┑┻ */("y", "", 0.0F));
      }

      if (a.spr_u203C_ != null) {
         this.spr_u2031_.spr_u25A0__u253F_/* $VF was: spr■┿ */(a.spr_u203C_.spr_u2511__u253B_/* $VF was: spr┑┻ */("x", "", 0.0F));
         this.spr_u2031_.spr_u2514__u253F_/* $VF was: spr└┿ */(a.spr_u203C_.spr_u2511__u253B_/* $VF was: spr┑┻ */("y", "", 0.0F));
      }

      if (a.spr_u2026_ != null) {
         this.spr_u201D_.spr_u25A0__u253F_/* $VF was: spr■┿ */(a.spr_u2026_.spr_u2511__u253B_/* $VF was: spr┑┻ */("x", "", 0.0F));
         this.spr_u201D_.spr_u2514__u253F_/* $VF was: spr└┿ */(a.spr_u2026_.spr_u2511__u253B_/* $VF was: spr┑┻ */("y", "", 0.0F));
      }

      this.spr_u2026_ = a.spr_u201D_;
      super.spr_u2022__u253A_/* $VF was: spr•┺ */(spragr);
   }

   public Point2D getBy() {
      return sprsuja.spr_u2544__u232E__uFEFF__u2014_/* $VF was: spr╄⌮﻿— */(this.spr_u2154__u2539_/* $VF was: spr⅔┹ */());
   }

   public sprsuja spr_u233B__u253A_/* $VF was: spr⌻┺ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u253E__u253A_/* $VF was: spr┾┺ */(spragr[] aspragr) throws IllegalAccessException, InvocationTargetException, InstantiationException, AppException {
      boolean flag = false;
      aspragr[0] = new sprigr();
      sprigr sprigr = (sprigr)aspragr[0];
      sprnxy sprnxy = null;

      try {
         sprnxy = this.spr_u2022_.spr_uFE3B_.spr_u2026_.spr_u251D__u00AE_/* $VF was: spr┝® */().spr_u203B__u2591_/* $VF was: spr※░ */();
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      String s = sprenz.spr_u201C_;
      String s1 = sprnxy.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
      if (!Float.isNaN(this.spr_u203C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) && !Float.isNaN(this.spr_u203C_.spr_u3181_())) {
         sprigr.spr_u2020_ = (sprhfr)sprnxy.createElement(s1, "from", s);
         sprigr.spr_u2020_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         sprigr.spr_u2020_.spr_u258D__u253A_/* $VF was: spr▍┺ */("x", "", this.spr_u203C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         sprigr.spr_u2020_.spr_u258D__u253A_/* $VF was: spr▍┺ */("y", "", this.spr_u203C_.spr_u3181_());
      }

      if (!Float.isNaN(this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) && !Float.isNaN(this.spr_u2031_.spr_u3181_())) {
         sprigr.spr_u203C_ = (sprhfr)sprnxy.createElement(s1, "to", s);
         sprigr.spr_u203C_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         sprigr.spr_u203C_.spr_u258D__u253A_/* $VF was: spr▍┺ */("x", "", this.spr_u2031_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         sprigr.spr_u203C_.spr_u258D__u253A_/* $VF was: spr▍┺ */("y", "", this.spr_u2031_.spr_u3181_());
      }

      if (!Float.isNaN(this.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) && !Float.isNaN(this.spr_u201D_.spr_u3181_())) {
         sprigr.spr_u2026_ = (sprhfr)sprnxy.createElement(s1, "by", s);
         sprigr.spr_u2026_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         sprigr.spr_u2026_.spr_u258D__u253A_/* $VF was: spr▍┺ */("x", "", this.spr_u201D_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         sprigr.spr_u2026_.spr_u258D__u253A_/* $VF was: spr▍┺ */("y", "", this.spr_u201D_.spr_u3181_());
      }

      sprigr.spr_u201D_ = this.spr_u2026_;
      super.spr_u253E__u253A_/* $VF was: spr┾┺ */(aspragr);
   }

   public void spr_u2593__u2539_/* $VF was: spr▓┹ */(sprsuja sprsuja) {
      this.spr_u2031_ = sprsuja;
   }

   public Point2D getTo() {
      return sprsuja.spr_u2544__u232E__uFEFF__u2014_/* $VF was: spr╄⌮﻿— */(this.spr_u233B__u253A_/* $VF was: spr⌻┺ */());
   }

   public void setFrom(Point2D point2d) {
      this.spr_u258A__u2539_/* $VF was: spr▊┹ */(sprsuja.spr_u2550__u232E__uFEFF__u2014_/* $VF was: spr═⌮﻿— */(point2d));
   }

   public sprsuja spr_u2539__u2539_/* $VF was: spr┹┹ */() {
      return this.spr_u203C_;
   }

   public void setZoomContent(TriState tristate) {
      this.spr_u2026_ = tristate;
   }

   public sprsuja spr_u2154__u2539_/* $VF was: spr⅔┹ */() {
      return this.spr_u201D_;
   }

   public Point2D getFrom() {
      return sprsuja.spr_u2544__u232E__uFEFF__u2014_/* $VF was: spr╄⌮﻿— */(this.spr_u2539__u2539_/* $VF was: spr┹┹ */());
   }

   public void setTo(Point2D point2d) {
      this.spr_u2593__u2539_/* $VF was: spr▓┹ */(sprsuja.spr_u2550__u232E__uFEFF__u2014_/* $VF was: spr═⌮﻿— */(point2d));
   }

   public TriState getZoomContent() {
      return this.spr_u2026_;
   }
}
