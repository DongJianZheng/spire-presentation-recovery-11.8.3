package com.spire.presentation.collections;

import com.spire.presentation.IShape;
import com.spire.presentation.drawing.animation.TextAnimation;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprww;
import java.util.ArrayList;
import java.util.Iterator;

public class TextAnimationCollection implements sprww {
   private sprwvn spr_u2031_ = new sprwvn();

   public void copyTo(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u2031_), aobject, i);
   }

   public TextAnimation[] get(IShape ishape) {
      sprwvn sprwvn = new sprwvn();
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         TextAnimation a;
         if ((a = (TextAnimation)iterator.next()).spr_u2031_ == ishape) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, a);
         }
      }

      return (TextAnimation[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(sprwvn), TextAnimation.class);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   @Override
   public int size() {
      return this.getCount();
   }

   public TextAnimation spr_u252A__u2538_/* $VF was: spr┪┸ */() {
      TextAnimation textanimation = new TextAnimation();
      this.spr_u2021__u3020_/* $VF was: spr‡〠 */(textanimation);
      return textanimation;
   }

   public int getCount() {
      return this.spr_u2031_.size();
   }

   public TextAnimation get(int i) {
      return (TextAnimation)this.spr_u2031_.get(i);
   }

   public boolean remove(TextAnimation textanimation) {
      Boolean obool = false;

      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         if (this.spr_u2031_.get(a) == textanimation) {
            this.spr_u2031_.remove(a);
            obool = true;
         }
      }

      return obool;
   }

   public sprwvn spr_u21A1__u2593_/* $VF was: spr↡▓ */() {
      return this.spr_u2031_;
   }

   public int spr_u2021__u3020_/* $VF was: spr‡〠 */(TextAnimation textanimation) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, textanimation);
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }
}
