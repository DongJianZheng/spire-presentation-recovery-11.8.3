package com.spire.presentation.packages;

import java.util.Comparator;

public class sprbfka implements Comparator, sprhwa {
   private Comparator spr_u2031_;

   public sprbfka(Comparator comparator) {
      this.spr_u2031_ = comparator;
   }

   @Override
   public int spr_u252B__u2018_/* $VF was: spr┫‘ */(Object object) {
      if (object == null) {
         throw new sprkyja("obj");
      } else {
         return object.hashCode();
      }
   }

   @Override
   public boolean spr_u2533__u2019_/* $VF was: spr┳’ */(Object object, Object object1) {
      return this.compare(object, object1) == 0;
   }

   @Override
   public int compare(Object object, Object object1) {
      if (object == object1) {
         return 0;
      } else if (object == null) {
         return -1;
      } else if (object1 == null) {
         return 1;
      } else if (this.spr_u2031_ != null) {
         return this.spr_u2031_.compare(object, object1);
      } else if (Comparable.class.isAssignableFrom(object.getClass())) {
         return ((Comparable)object).compareTo(object1);
      } else {
         throw new sprquha(sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("9W\u001fP\u0015@\u0016Q'l\u0015U\u0014@\u0015@\u0016Q1f\u0017H\bD\nD\u001aI\u001d"));
      }
   }

   public Comparator spr_u2109__u2525_/* $VF was: spr℉┥ */() {
      return this.spr_u2031_;
   }
}
