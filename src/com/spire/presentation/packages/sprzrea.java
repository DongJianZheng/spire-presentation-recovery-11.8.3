package com.spire.presentation.packages;

public class sprzrea extends sprivea {
   private int spr_u00B6_;
   private sprhsea spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private boolean spr_u2026_;
   private final boolean spr_u203C_;
   private sprbvea spr_u201D_;
   private int spr_u2031_ = 6;

   @Override
   public void spr_u203B__u00A7__uFEFF__u2014_/* $VF was: spr※§﻿— */(int[] aint, sprcrfa sprcrfa, sprfja sprfja) {
      if (this.spr_u201C_ == null) {
         int i = this.spr_u252F__u00AE__uFEFF__u2014_/* $VF was: spr┯®﻿— */();
         this.spr_u201C_ = sprivea.spr_u2513__u2122__uFEFF__u2014_/* $VF was: spr┓™﻿— */(
            this.spr_u253E__u2508_/* $VF was: spr┾┈ */(), this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), i
         );
         sprnrea sprnrea;
         (sprnrea = new sprnrea(i, sprfja, this.spr_u2031_, this.spr_u203C_)).spr_u2021__u2122__uFEFF__u2014_/* $VF was: spr‡™﻿— */();
         this.spr_u201D_ = new sprbvea(sprnrea, this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), this.spr_u252F__u00AE__uFEFF__u2014_/* $VF was: spr┯®﻿— */());
      }

      this.spr_u201C_.spr_u2539__u2122__uFEFF__u2014_/* $VF was: spr┹™﻿— */(aint, this.spr_u201D_);
   }

   public void spr_u2030__u00A7__uFEFF__u2014_/* $VF was: spr‰§﻿— */(int i) {
      this.spr_u2020_ = i;
   }

   public int spr_uFE3B__u2122__uFEFF__u2014_/* $VF was: spr︻™﻿— */() {
      return this.spr_u2018_;
   }

   public sprzrea(sprxhea sprxhea, int i, int j, boolean k) {
      super(sprxhea, i, j);
      this.spr_u203C_ = (boolean)k;
   }

   public void spr_u322B__u20E1__u00AE__uFEFF__u2014_/* $VF was: spr㈫⃡®﻿— */(int i) {
      this.spr_u2018_ = i;
   }

   public int spr_u215A__u250A_/* $VF was: spr⅚┊ */() {
      return this.spr_u2020_;
   }

   public void spr_u2158__u00AE__uFEFF__u2014_/* $VF was: spr⅘®﻿— */(int i) {
      this.spr_u00B6_ = i;
   }

   public int spr_u2557__u00AE__uFEFF__u2014_/* $VF was: spr╗®﻿— */() {
      return this.spr_u00B6_;
   }
}
