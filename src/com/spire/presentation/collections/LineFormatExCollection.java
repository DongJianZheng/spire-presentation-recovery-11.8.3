package com.spire.presentation.collections;

import com.spire.presentation.packages.sprmrba;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprww;
import java.util.ArrayList;

public final class LineFormatExCollection extends sprmrba implements sprww {
   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public void copyTo(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u2031_), aobject, i);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public int size() {
      return this.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
   }
}
