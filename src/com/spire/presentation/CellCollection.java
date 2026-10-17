package com.spire.presentation;

import com.spire.presentation.packages.sprdgca;
import com.spire.presentation.packages.sprfio;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprvfz;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprww;
import java.util.ArrayList;

public abstract class CellCollection extends PptObject implements ISlideComponent, sprww {
   public sprdgca spr_u2020_;
   public sprvfz spr_u2026_;
   public sprwvn spr_u203C_ = new sprwvn();
   public double spr_u201D_;
   public boolean spr_u2031_;

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public abstract int spr_u2589__u3028_/* $VF was: spr▉〨 */(double d0);

   public static boolean spr_u254B__u3028_/* $VF was: spr╋〨 */(Object object, Object object1) {
      return ((Cell)object).spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null;
   }

   public abstract int spr_u201D__u3028_/* $VF was: spr”〨 */(int i);

   public void copyTo(Object[] aobject, int i) {
      sprovja.spr_u251B__u2446__uFEFF__u2014_/* $VF was: spr┛⑆﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u203C_), 0, aobject, 0, this.spr_u203C_.size() - 1);
   }

   public CellCollection(sprdgca sprdgca) {
      this.spr_u2026_ = null;
      this.spr_u2020_ = sprdgca;
   }

   @Override
   public Presentation getPresentation() {
      return this.spr_u2020_.getPresentation();
   }

   @Override
   public int size() {
      return this.getCount();
   }

   @Override
   public ActiveSlide getSlide() {
      return this.spr_u2020_.getSlide();
   }

   public Cell get(int i) {
      if (i >= 0 && i < this.spr_u203C_.size()) {
         Cell a;
         return (a = (Cell)this.spr_u203C_.get(i)).spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null ? a : a.spr_u252C__u2157_/* $VF was: spr┬⅗ */();
      } else {
         String s = sprfio.spr_u2156__u201C_/* $VF was: spr⅖“ */("VmLyE,Oj\u0000eNhEt\u00001\u0000w\u0010q\u0000eS,OyT,Oj\u0000~AbGi\u0000<\u000e\"[=]");
         Object[] aobject = new Object[2];
         boolean flag = true;
         aobject[0] = i;
         aobject[1] = this.getCount();
         throw new IndexOutOfBoundsException(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      }
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public int getCount() {
      return this.spr_u203C_.size() - 1;
   }

   public Cell spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(int i) {
      return (Cell)this.spr_u203C_.get(i);
   }
}
