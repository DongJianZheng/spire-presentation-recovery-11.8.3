package com.spire.presentation.packages;

import java.util.Comparator;

@sprrsa
public class sprvgka implements Comparator {
   private sprndja spr_u2031_;

   @Override
   public int compare(Object object, Object object1) {
      return object instanceof String && object1 instanceof String
         ? this.spr_u2031_.spr_u2554__u232C__uFEFF__u2014_/* $VF was: spr╔⌬﻿— */((String)object, (String)object1, 1L)
         : sprhzja.spr_u203C_.compare(object, object1);
   }

   public sprvgka() {
      this.spr_u2031_ = sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */().spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */();
   }

   public static sprvgka spr_u25A6__u2446__uFEFF__u2014_/* $VF was: spr▦⑆﻿— */() {
      return new sprvgka(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
   }

   public static sprvgka spr_u2592__u2534_/* $VF was: spr▒┴ */() {
      return new sprvgka(sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   }

   public sprvgka(sprvfja sprvfja) {
      if (sprvfja == null) {
         throw new sprkyja("culture");
      }

      this.spr_u2031_ = sprvfja.spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */();
   }
}
