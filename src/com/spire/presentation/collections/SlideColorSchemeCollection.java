package com.spire.presentation.collections;

import com.spire.presentation.SlideColorScheme;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprww;
import java.util.ArrayList;

public class SlideColorSchemeCollection implements sprww {
   private sprwvn spr_u2031_ = new sprwvn();

   public void spr_u2153__u3004_/* $VF was: spr⅓〄 */(SlideColorScheme slidecolorscheme) {
      this.spr_u2031_.remove(slidecolorscheme);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.remove(i);
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public int spr_u2579__u3004_/* $VF was: spr╹〄 */(SlideColorScheme slidecolorscheme) {
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, slidecolorscheme);
   }

   public void spr_u232D__u3004_/* $VF was: spr⌭〄 */(int i, SlideColorScheme slidecolorscheme) {
      this.spr_u2031_.add(i, slidecolorscheme);
   }

   public int getCount() {
      return this.spr_u2031_.size();
   }

   @Override
   public int size() {
      return this.getCount();
   }

   public void copyTo(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u2031_), aobject, i);
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public SlideColorScheme get(int i) {
      return (SlideColorScheme)this.spr_u2031_.get(i);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }
}
