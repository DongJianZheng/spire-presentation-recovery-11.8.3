package com.spire.presentation.collections;

import com.spire.presentation.drawing.GradientStopData;
import com.spire.presentation.packages.spragp;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprqkz;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvvja;
import com.spire.presentation.packages.sprww;

public class GradientStopDataCollection implements sprww {
   public spragp spr_u201D_;
   public sprqkz spr_u2031_ = null;

   public int getCount() {
      return this.spr_u201D_.size();
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u201D_.clear();
   }

   @Override
   public int size() {
      return this.getCount();
   }

   @Override
   public sprtca iterator() {
      return this.spr_u201D_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public GradientStopDataCollection() {
      this.spr_u201D_ = new spragp();
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public GradientStopData get(int i) {
      return (GradientStopData)this.spr_u201D_.spr_u253C__u250D_/* $VF was: spr┼┍ */(i);
   }

   public void spr_u2592__u3020_/* $VF was: spr▒〠 */(float f, sprmqja sprmqja) {
      this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(f, new GradientStopData(f, sprmqja));
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      this.spr_u201D_.spr_u2551__u00AC_/* $VF was: spr║¬ */().copyTo(sprvvja, i);
   }
}
