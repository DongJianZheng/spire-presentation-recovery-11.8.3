package com.spire.presentation.packages;

public class sprltaa extends sprvyaa {
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public void spr_u2504__u00A7_/* $VF was: spr┄§ */(int i) {
      this.spr_u201D_ = i;
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u232C__u2585_/* $VF was: spr⌬▅ */(sprfgja sprfgja) throws Exception {
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2026_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2031_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2026_ + this.spr_u201D_);
      sprfgja.spr_u2536__u2517_/* $VF was: spr┶┗ */(this.spr_u2031_ + this.spr_u203C_);
   }

   public int spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() {
      return this.spr_u2026_;
   }

   @Override
   public void spr_u2590__u2584_/* $VF was: spr▐▄ */(sprujo sprujo) throws Exception {
      this.spr_u2026_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u2031_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */();
      this.spr_u201D_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */() - this.spr_u2026_;
      this.spr_u203C_ = sprujo.spr_u232C__u2503_/* $VF was: spr⌬┃ */() - this.spr_u2031_;
   }

   public void spr_u253E__u2122_/* $VF was: spr┾™ */(int i) {
      this.spr_u2026_ = i;
   }

   public void spr_u2519__u00A7_/* $VF was: spr┙§ */(int i) {
      this.spr_u203C_ = i;
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u2122__u00A7_/* $VF was: spr™§ */(int i) {
      this.spr_u2031_ = i;
   }

   public sprltaa() {
      super(sprcyaa.spr_uFE3B_.spr_u2540_/* $VF was: spr╀ */(), 1);
   }

   public int spr_u3181_() {
      return this.spr_u2031_;
   }

   @Override
   public int spr_u222B__u2518_/* $VF was: spr∫┘ */() {
      return 24;
   }
}
