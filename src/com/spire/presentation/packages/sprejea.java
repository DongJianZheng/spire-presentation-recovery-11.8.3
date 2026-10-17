package com.spire.presentation.packages;

import java.awt.color.ColorSpace;

public class sprejea {
   private static ColorSpace spr_u203C_ = null;
   private static boolean spr_u201D_ = false;
   public static final ColorSpace spr_u2031_ = ColorSpace.getInstance(1000);

   public static ColorSpace spr_u251A__u00A9__uFEFF__u2014_/* $VF was: spr┚©﻿— */() {
      if (!spr_u201D_) {
         try {
            spr_u203C_ = ColorSpace.getInstance(1002);
         } catch (IllegalArgumentException illegalargumentexception) {
         } finally {
            spr_u201D_ = true;
         }
      }

      return spr_u203C_;
   }
}
