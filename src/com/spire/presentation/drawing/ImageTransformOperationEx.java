package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.Presentation;
import com.spire.presentation.collections.ImageTransformEffectCollection;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprzsaa;
import java.lang.reflect.InvocationTargetException;

public abstract class ImageTransformOperationEx implements ISlideComponent, Cloneable {
   public ImageTransformEffectCollection spr_u2031_;

   public abstract sprzsaa spr_u2514__u253A_/* $VF was: spr└┺ */(sprzsaa sprzsaa, ActiveSlide activeslide, sprodr sprodr);

   @Override
   public ActiveSlide getSlide() {
      return this.spr_u2031_ != null ? this.spr_u2031_.getSlide() : null;
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   public ImageTransformOperationEx spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return (ImageTransformOperationEx)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   public abstract void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException;

   public String spr_u233E__u253A_/* $VF was: spr⌾┺ */(ActiveSlide activeslide, sprodr sprodr) {
      return spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(this.getClass()).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */();
   }

   @Override
   public Presentation getPresentation() {
      return this.spr_u2031_ != null ? this.spr_u2031_.getPresentation() : null;
   }
}
