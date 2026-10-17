package com.spire.presentation.packages;

@sprtea
public abstract class sprjxm implements sprkz {
   public int spr_u2020_;
   private sprvyo spr_u2026_;
   public int spr_u203C_;
   private spray spr_u201D_;
   private boolean spr_u2031_;

   public sprjxm(sprvyo sprvyo, spray spray, int i, int j) {
      if (sprvyo == null) {
         throw new NullPointerException(sprtjp.spr_u2156__u201C_/* $VF was: spr⅖“ */("C\u0006K\fO)C\u001fG\nZ"));
      }

      this.spr_u2026_ = sprvyo;
      this.spr_u201D_ = spray;
      this.spr_u2020_ = j;
      this.spr_u203C_ = i;
   }

   public sprjxm() {
   }

   @Override
   public spray spr_u2588__u00AC_/* $VF was: spr█¬ */() {
      return this.spr_u201D_;
   }

   public sprjxm(int i, int j) {
      this.spr_u203C_ = i;
      this.spr_u2020_ = j;
   }

   @Override
   public abstract Object spr_u21A0__u00AC_/* $VF was: spr↠¬ */();

   @Override
   public sprvyo spr_u3020__u00AC_/* $VF was: spr〠¬ */() {
      return this.spr_u2026_;
   }

   public sprjxm(sprvyo sprvyo, spray spray, boolean i) {
      if (sprvyo == null) {
         throw new NullPointerException(sprsva.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015\n\u001d\u0000\u0019%\u0015\u0013\u0011\u0006\f"));
      }

      this.spr_u2026_ = sprvyo;
      this.spr_u201D_ = spray;
      this.spr_u2020_ = sprvyo.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      this.spr_u203C_ = sprvyo.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      this.spr_u2031_ = (boolean)i;
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      if (this.spr_u2026_ != null) {
         this.spr_u2026_.spr_u215D__u2122_/* $VF was: spr⅝™ */();
         this.spr_u2026_ = null;
      }
   }

   @Override
   public boolean spr_u2046__u00A9_/* $VF was: spr⁆© */() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u203C_;
   }

   @Override
   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u2020_;
   }

   public sprvyo spr_u2582__u2506_/* $VF was: spr▂┆ */() {
      return this.spr_u2026_;
   }
}
