package com.spire.presentation.packages;

public class sprjnba extends sprqtq {
   @Override
   public int compare(Object object, Object object1) {
      sprqrba sprqrba = (sprqrba)object;
      sprqrba sprqrbax = (sprqrba)object1;
      if (sprqrba.spr_u2551__u00B6_/* $VF was: spr║¶ */() > sprqrbax.spr_u2551__u00B6_/* $VF was: spr║¶ */()) {
         return 1;
      }

      if (sprqrba.spr_u2551__u00B6_/* $VF was: spr║¶ */() == sprqrbax.spr_u2551__u00B6_/* $VF was: spr║¶ */()) {
         if (sprqrba.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() < sprqrbax.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */()) {
            return -1;
         } else {
            return sprqrba.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() > sprqrbax.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() ? 1 : 0;
         }
      } else {
         return -1;
      }
   }
}
