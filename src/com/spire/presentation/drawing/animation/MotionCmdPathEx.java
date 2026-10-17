package com.spire.presentation.drawing.animation;

import com.spire.presentation.packages.sprsuja;
import java.awt.geom.Point2D;

public final class MotionCmdPathEx {
   public boolean spr_u2026_;
   public MotionPathPointsType spr_u203C_;
   public MotionCommandPathType spr_u201D_;
   public sprsuja[] spr_u2031_;

   public void spr_u250A__u2539_/* $VF was: spr┊┹ */(sprsuja[] asprsuja) {
      this.spr_u2031_ = (sprsuja[])asprsuja.clone();
   }

   public void spr_u2531__u2539_/* $VF was: spr┱┹ */(boolean i) {
      this.spr_u2026_ = (boolean)i;
   }

   public void spr_u2525__u2539_/* $VF was: spr┥┹ */(MotionCommandPathType motioncommandpathtype) {
      this.spr_u201D_ = motioncommandpathtype;
   }

   public MotionCmdPathEx() {
   }

   public Point2D[] getMotionPoints() {
      return this.spr_u2593__u00A7_/* $VF was: spr▓§ */() == null ? null : sprsuja.spr_u2530__u232E__uFEFF__u2014_/* $VF was: spr┰⌮﻿— */(this.spr_u2593__u00A7_/* $VF was: spr▓§ */());
   }

   public MotionCommandPathType getCommandType() {
      return this.spr_u201D_;
   }

   public sprsuja[] spr_u2593__u00A7_/* $VF was: spr▓§ */() {
      return this.spr_u2031_;
   }

   public MotionCmdPathEx(MotionCommandPathType motioncommandpathtype, sprsuja[] asprsuja, MotionPathPointsType motionpathpointstype, boolean i) {
      this.spr_u2026_ = (boolean)i;
      this.spr_u201D_ = motioncommandpathtype;
      this.spr_u203C_ = motionpathpointstype;
      this.spr_u2031_ = null;
      if (asprsuja != null) {
         this.spr_u2031_ = (sprsuja[])asprsuja.clone();
      }
   }

   public void spr_u2578__u2539_/* $VF was: spr╸┹ */(MotionPathPointsType motionpathpointstype) {
      this.spr_u203C_ = motionpathpointstype;
   }

   public MotionPathPointsType spr_u2521__u2539_/* $VF was: spr┡┹ */() {
      return this.spr_u203C_;
   }

   public boolean spr_u2109__u2539_/* $VF was: spr℉┹ */() {
      return this.spr_u2026_;
   }
}
