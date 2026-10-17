package com.spire.presentation.packages;

import java.util.Comparator;

@sprrsa
public class sprzcka implements sprhwa {
   private Comparator spr_u201D_;
   private sprrla spr_u2031_;

   public int spr_u25A1__u2030__uFEFF__u2014_/* $VF was: spr□‰﻿— */(Object object, Object object1) {
      if (object == object1) {
         return 0;
      } else if (object == null) {
         return -1;
      } else if (object1 == null) {
         return 1;
      } else if (this.spr_u201D_ != null) {
         return this.spr_u201D_.compare(object, object1);
      } else {
         Comparable comparable;
         if ((comparable = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(object, Comparable.class)) == null) {
            throw new sprquha(
               sprevc.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "+|Jd\u000fi\u0019|Jg\u0004mJg\bb\u000fk\u001e(\u0007}\u0019|Ja\u0007x\u0006m\u0007m\u0004|Jb\u000b~\u000b&\u0006i\u0004oDK\u0005e\u001ai\u0018i\bd\u000f"
               )
            );
         } else {
            return comparable.compareTo(object1);
         }
      }
   }

   public sprrla spr_u252C__u2242__uFEFF__u2014_/* $VF was: spr┬≂﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u252B__u2018_/* $VF was: spr┫‘ */(Object object) {
      if (object == null) {
         throw new sprkyja("obj");
      } else {
         return this.spr_u2031_ != null ? this.spr_u2031_.spr_u252B__u2018_/* $VF was: spr┫‘ */(object) : object.hashCode();
      }
   }

   public Comparator spr_u2109__u2525_/* $VF was: spr℉┥ */() {
      return this.spr_u201D_;
   }

   public sprzcka(Comparator comparator, sprrla sprrla) {
      this.spr_u201D_ = comparator;
      this.spr_u2031_ = sprrla;
   }

   @Override
   public boolean spr_u2533__u2019_/* $VF was: spr┳’ */(Object object, Object object1) {
      return this.spr_u25A1__u2030__uFEFF__u2014_/* $VF was: spr□‰﻿— */(object, object1) == 0;
   }
}
