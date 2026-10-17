package com.spire.presentation.collections;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.KnownColors;
import com.spire.presentation.Presentation;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.GradientStop;
import com.spire.presentation.drawing.SchemeColor;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprqkz;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprwvn;
import java.awt.Color;

public class GradientStopList implements sproq, ISlideComponent {
   public sprqkz spr_u203C_ = null;
   private ISlideComponent spr_u201D_;
   public sprwvn spr_u2031_ = new sprwvn();

   public GradientStop get(int i) {
      return (GradientStop)this.spr_u2031_.get(i);
   }

   @Override
   public ActiveSlide getSlide() throws Exception {
      return this.spr_u201D_ != null ? this.spr_u201D_.getSlide() : null;
   }

   public boolean append(float f, Color color) throws Exception {
      return this.spr_u2501__u3027_/* $VF was: spr━〧 */(f, sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(color));
   }

   public void removeAt(int i) {
      this.spr_u2031_.remove(i);
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u201D_ != null ? this.spr_u201D_.getPresentation() : null;
   }

   public void spr_u2159__u3020_/* $VF was: spr⅙〠 */(int i, float f, sprmqja sprmqja) throws Exception {
      this.spr_u258F__u3020_/* $VF was: spr▏〠 */(i, f, new ColorFormat(this, sprmqja));
   }

   public GradientStop spr_u222C__u3020_/* $VF was: spr∬〠 */(float f) {
      for (Object __recoveredObject49 : this.spr_u2031_) { GradientStop gradientstop = (GradientStop)__recoveredObject49;
         if (f == gradientstop.getPosition()) {
            return gradientstop;
         }
      }

      return null;
   }

   public boolean spr_u2501__u3027_/* $VF was: spr━〧 */(float f, sprmqja sprmqja) throws Exception {
      return this.spr_u2508__u3020_/* $VF was: spr┈〠 */(f, new ColorFormat(this, sprmqja));
   }

   public GradientStopList(ISlideComponent islidecomponent) {
      this.spr_u201D_ = islidecomponent;
   }

   public void insert(int i, float f, SchemeColor schemecolor) {
      try {
         this.spr_u258F__u3020_/* $VF was: spr▏〠 */(i, f, new ColorFormat(this, schemecolor));
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public boolean append(float f, KnownColors knowncolors) throws Exception {
      return this.spr_u2508__u3020_/* $VF was: spr┈〠 */(f, new ColorFormat(this, knowncolors));
   }

   public boolean spr_u2508__u3020_/* $VF was: spr┈〠 */(float f, ColorFormat colorformat) {
      return this.spr_u2031_.add(new GradientStop(f, colorformat));
   }

   public int getCount() {
      return this.spr_u2031_.size();
   }

   public void spr_u258F__u3020_/* $VF was: spr▏〠 */(int i, float f, ColorFormat colorformat) {
      this.spr_u2031_.add(i, new GradientStop(f, colorformat));
   }

   public void removeAll() {
      this.spr_u2031_.clear();
   }

   public void insert(int i, float f, Color color) throws Exception {
      this.spr_u2159__u3020_/* $VF was: spr⅙〠 */(i, f, sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(color));
   }
}
