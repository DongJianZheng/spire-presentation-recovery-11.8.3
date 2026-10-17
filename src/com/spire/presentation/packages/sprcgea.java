package com.spire.presentation.packages;

import java.awt.Color;

public abstract class sprcgea {
   private int spr_u201C_;
   private float spr_u2018_;
   private boolean spr_u2020_;
   private float spr_u2026_;
   private float spr_u203C_;
   private float spr_u201D_;
   private int spr_u2031_ = Color.WHITE.getRGB();

   public void spr_u2046__u00AE__uFEFF__u2014_/* $VF was: spr⁆®﻿— */(sprjqfa sprjqfa) {
      this.spr_u2026_ = sprjqfa.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      this.spr_u201D_ = sprjqfa.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   public int spr_u253B__u2026_/* $VF was: spr┻… */() {
      return this.spr_u2031_;
   }

   public float spr_u2326__u2592_/* $VF was: spr⌦▒ */() {
      return this.spr_u201D_;
   }

   public sprcgea() {
      this.spr_u201C_ = Color.BLACK.getRGB();
   }

   public void spr_u2540__u00A9__uFEFF__u2014_/* $VF was: spr╀©﻿— */(int i) {
      this.spr_u201C_ = i;
   }

   public void spr_u2500__u00AE__uFEFF__u2014_/* $VF was: spr─®﻿— */(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   public void spr_u2509__u00AE__uFEFF__u2014_/* $VF was: spr┉®﻿— */(float f) {
      this.spr_u2018_ = f;
   }

   public void spr_u2584__u00AE__uFEFF__u2014_/* $VF was: spr▄®﻿— */(float f) {
      this.spr_u203C_ = f;
   }

   public void spr_u253F__u00AE__uFEFF__u2014_/* $VF was: spr┿®﻿— */(int i) {
      this.spr_u2031_ = i;
   }

   public float spr_u2026__u00AE__uFEFF__u2014_/* $VF was: spr…®﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_uFE3C__u00AE__uFEFF__u2014_/* $VF was: spr︼®﻿— */(float f) {
      this.spr_u201D_ = f;
   }

   public boolean spr_u215B__u00A9__uFEFF__u2014_/* $VF was: spr⅛©﻿— */() {
      return this.spr_u2020_;
   }

   public void spr_u2449__u00AE__uFEFF__u2014_/* $VF was: spr⑉®﻿— */(float f) {
      this.spr_u2026_ = f;
   }

   public sprjqfa spr_u2517__u2508_/* $VF was: spr┗┈ */() {
      return new sprjqfa(this.spr_u201D_, this.spr_u2026_);
   }

   public float spr_u25A4__u2594_/* $VF was: spr▤▔ */() {
      return this.spr_u2026_;
   }

   public float spr_u2154__u00A9__uFEFF__u2014_/* $VF was: spr⅔©﻿— */() {
      return this.spr_u2018_;
   }

   public int spr_u2527__u00AE__uFEFF__u2014_/* $VF was: spr┧®﻿— */() {
      return this.spr_u201C_;
   }
}
