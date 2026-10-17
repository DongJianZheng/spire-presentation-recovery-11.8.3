package com.spire.presentation.packages;

import java.awt.Shape;
import java.awt.geom.GeneralPath;

public class sprxaga {
   public static GeneralPath spr_u2013__u2042__uFEFF__u2014_/* $VF was: spr–⁂﻿— */(spricga spricga) {
      return spricga.spr_u21A0__u00AC_/* $VF was: spr↠¬ */();
   }

   public static sprdrja spr_u2500__u2046__uFEFF__u2014_/* $VF was: spr─⁆﻿— */(Shape shape) {
      spricga spricga = spr_u203C__u2046__uFEFF__u2014_/* $VF was: spr‼⁆﻿— */(shape);
      sprmvja sprmvja = new sprmvja(spricga);
      return new sprdrja(sprmvja.spr_u2593__u00A7_/* $VF was: spr▓§ */(), sprmvja.spr_u215F__u253A_/* $VF was: spr⅟┺ */());
   }

   public static spricga spr_u203C__u2046__uFEFF__u2014_/* $VF was: spr‼⁆﻿— */(Shape shape) {
      if (shape == null) {
         return null;
      } else if (shape instanceof GeneralPath) {
         return new spricga((GeneralPath)shape);
      } else if (shape.getClass().getPackage().getName().startsWith(sprvfk.spr_u2156__u201C_/* $VF was: spr⅖“ */("tGhG0GiR0A{Is"))) {
         return (spricga)new spricga(shape).spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      } else if (shape instanceof spricga) {
         return (spricga)shape;
      } else if (shape instanceof sprdrja) {
         return ((sprdrja)shape).spr_u21A0__u00AC_/* $VF was: spr↠¬ */();
      } else {
         throw new sprquha(
            new StringBuilder()
               .insert(0, sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007.9.=7<`5230:)13r034:zr"))
               .append(shape.getClass().getCanonicalName())
               .toString()
         );
      }
   }

   public static Shape spr_u2583__u2046__uFEFF__u2014_/* $VF was: spr▃⁆﻿— */(Shape shape) {
      if (shape instanceof spricga) {
         return spr_u2013__u2042__uFEFF__u2014_/* $VF was: spr–⁂﻿— */((spricga)shape);
      } else if (shape instanceof GeneralPath || shape.getClass().getPackage().getName().startsWith(sprvfk.spr_u2156__u201C_/* $VF was: spr⅖“ */("tGhG0GiR0A{Is"))) {
         return shape;
      } else {
         return shape instanceof sprdrja ? spr_u2013__u2042__uFEFF__u2014_/* $VF was: spr–⁂﻿— */(((sprdrja)shape).spr_u21A0__u00AC_/* $VF was: spr↠¬ */()) : shape;
      }
   }
}
