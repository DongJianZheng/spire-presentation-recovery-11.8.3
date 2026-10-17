package com.spire.presentation;

import com.spire.presentation.collections.TabStopCollection;
import com.spire.presentation.packages.sprqvaa;
import com.spire.presentation.packages.sprssja;

public final class TabStop implements Comparable {
   private double spr_u203C_;
   public TabStopCollection spr_u201D_;
   private TabAlignmentType spr_u2031_;

   public TabAlignmentType getAlignment() {
      return this.spr_u2031_;
   }

   public void spr_u2122__u2154_/* $VF was: spr™⅔ */(TabAlignmentType tabalignmenttype) {
      this.spr_u2031_ = tabalignmenttype;
   }

   public double getPosition() {
      return this.spr_u203C_;
   }

   @Override
   public int compareTo(Object object) {
      return sprssja.spr_uFE34__u233E__uFEFF__u2014_/* $VF was: spr︴⌾﻿— */(this.getPosition(), ((sprqvaa)object).spr_u25A6_/* $VF was: spr▦ */());
   }

   public TabStop(double d0, TabAlignmentType tabalignmenttype) {
      this.spr_u203C_ = d0;
      this.spr_u2031_ = tabalignmenttype;
   }

   public void setAlignment(TabAlignmentType tabalignmenttype) {
      this.spr_u2031_ = tabalignmenttype;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void setPosition(double d0) {
      if (this.spr_u203C_ != d0) {
         TabStopCollection a = this.spr_u201D_;
         a.spr_u00A9__u3020_/* $VF was: spr©〠 */(this.spr_u203C_);
         this.spr_u203C_ = d0;

         try {
            a.append(this);
         } catch (DocumentEditException documenteditexception) {
            documenteditexception.printStackTrace();
         }
      }
   }

   private void spr_u2546__u253F_() {
      com.spire.presentation.collections.TabStopCollection recoveredValue0 = this.spr_u201D_;
      if (recoveredValue0 == null) {
         return;
      } else {
         com.spire.presentation.collections.TabStopCollection recoveredValue1 = this.spr_u201D_;
         ((com.spire.presentation.collections.TabStopCollection)(recoveredValue1)).spr_u2546__u253F_();
         return;
      }
   }
}
