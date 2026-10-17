package com.spire.presentation.packages;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class sprayg implements Iterator {
   public final sprqug spr_u2031_;

   private Object spr_u203C_;
   private boolean spr_u201D_;

   @Override
   public boolean hasNext() {
      boolean recoveredValue0 = this.spr_u201D_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         java.lang.Object recoveredValue1 = this.spr_u203C_;
         if (recoveredValue1 == null) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      } else {
         this.spr_u201D_ = ((1 & 1) != 0);
         java.lang.Object recoveredValue2 = this.spr_u2514__u2022_();
         this.spr_u203C_ = recoveredValue2;
         java.lang.Object recoveredValue3 = this.spr_u203C_;
         if (recoveredValue3 == null) {
            return ((0 & 1) != 0);
         } else {
            return ((1 & 1) != 0);
         }
      }
   }

   @Override
   public Object next() {
      if (!this.hasNext()) {
         throw new NoSuchElementException();
      }

      this.spr_u201D_ = false;
      return this.spr_u203C_;
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException(
         sprxro.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z\u0014w\u001bv\u00019\u0007|\u0018v\u0003|U|\u0019|\u0018|\u001bmU\u007f\u0007v\u00189\u0013x\u0016m\u001ak\f7")
      );
   }

   public sprayg(sprqug sprqug) {
      this.spr_u2031_ = sprqug;
      this.spr_u201D_ = false;
      this.spr_u203C_ = null;
   }

   private java.lang.Object spr_u2514__u2022_() {
      try {
         com.spire.presentation.packages.sprqug recoveredValue0 = ((com.spire.presentation.packages.sprayg)(this)).spr_u2031_;
         java.lang.Object recoveredValue1 = ((com.spire.presentation.packages.sprqug)(recoveredValue0)).spr_u203C__u232B_();
         return (java.lang.Object)(recoveredValue1);
      } catch (java.io.IOException recoveredValue2) {
         com.spire.presentation.packages.spreah recoveredValue12 = new com.spire.presentation.packages.spreah((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprfuy.spr_u2156__u201C_((java.lang.String)(("\u0012=>;:=4;{/: 7,?i/&{.>={'>1/i4+1,8=ai"))))))))).append((java.lang.String)((((java.io.IOException)(recoveredValue2)).getMessage())))))).toString())), (java.lang.Throwable)(recoveredValue2));
         throw recoveredValue12;
      }
   }
}
