package com.spire.presentation.packages;

import java.util.Comparator;

@sprrsa
public final class sprhzja implements Comparator {
   public static final sprhzja spr_u203C_ = new sprhzja(sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */());
   private sprndja spr_u201D_;
   public static final sprhzja spr_u2031_ = new sprhzja(sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());

   @Override
   public int compare(Object object, Object object1) {
      if (object == object1) {
         return 0;
      }

      if (object == null) {
         return -1;
      }

      if (object1 == null) {
         return 1;
      }

      if (this.spr_u201D_ != null && object instanceof String && object1 instanceof String) {
         return this.spr_u201D_.spr_u3004__u252B_/* $VF was: spr〄┫ */((String)object, (String)object1);
      }

      try {
         if (object instanceof Comparable) {
            return ((Comparable)object).compareTo(object1);
         }
      } catch (ClassCastException classcastexception) {
         if (object1 instanceof Comparable) {
            return ((Comparable)object1).compareTo(object);
         }
      }

      throw new sprquha(sprgkj.spr_u2156__u201C_/* $VF was: spr⅖“ */("T55-p f55.{$5.w+p\"aax4f55(x1y$x${55\u0002z,e g w-po"));
   }

   public sprhzja(sprvfja sprvfja) {
      if (sprvfja == null) {
         throw new sprkyja("culture");
      }

      this.spr_u201D_ = sprvfja.spr_u201C__u232C__uFEFF__u2014_/* $VF was: spr“⌬﻿— */();
   }
}
