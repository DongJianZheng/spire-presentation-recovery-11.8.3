package com.spire.presentation.collections;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.drawing.EffectNode;
import com.spire.presentation.drawing.ImageTransformOperationEx;
import com.spire.presentation.packages.sprica;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprww;
import java.util.ArrayList;

public class EffectDataCollection implements sprww {
   private sprwvn spr_u2031_ = new sprwvn();

   public void copyTo(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u2031_), aobject, i);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   public int spr_u322C__u20DD__u3020_/* $VF was: spr㈬⃝〠 */(ImageTransformOperationEx imagetransformoperationex, ActiveSlide activeslide, sprodr sprodr) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, ((sprica)imagetransformoperationex).spr_u322D__u20DF__u00A9_/* $VF was: spr㈭⃟© */(activeslide, sprodr));
   }

   @Override
   public int size() {
      return this.getCount();
   }

   public EffectNode get(int i) {
      return (EffectNode)this.spr_u2031_.get(i);
   }

   public int getCount() {
      return this.spr_u2031_.size();
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }
}
