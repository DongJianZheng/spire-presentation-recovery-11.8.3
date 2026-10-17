package com.spire.presentation.packages;

public abstract class sprtnha implements sprepa {
   private sprvoha spr_u2020_;
   private String spr_u2026_;
   private boolean spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprvoha spr_u2531__u2042_/* $VF was: spr┱⁂ */() {
      return this.spr_u2020_;
   }

   @Override
   public int spr_u253D__u2019_/* $VF was: spr┽’ */() {
      return this.spr_u201D_;
   }

   @Override
   public int spr_u2579__u2018_/* $VF was: spr╹‘ */() {
      return this.spr_u2031_;
   }

   public void spr_u215A__u21AE__uFEFF__u2014_/* $VF was: spr⅚↮﻿— */(sprvoha sprvoha) {
      this.spr_u2020_ = sprvoha;
      if (this.spr_u2026_ == null) {
         this.spr_u2531__uFE3B__uFEFF__u2014_/* $VF was: spr┱︻﻿— */(sprvoha.spr_u222E__u253B_/* $VF was: spr∮┻ */());
      }
   }

   public spryyga spr_uFEFF__u2014__u2022__uFEFF__u2014_/* $VF was: spr﻿—•﻿— */(String s) {
      return new spryyga(this, this.spr_u222E__u253B_/* $VF was: spr∮┻ */(), s);
   }

   @Override
   public boolean spr_u2546__u2019_/* $VF was: spr╆’ */() {
      return this.spr_u2031_ != 0;
   }

   public void spr_u2531__uFE3B__uFEFF__u2014_/* $VF was: spr┱︻﻿— */(String s) {
      this.spr_u2026_ = s;
   }

   public void spr_u257C__u21A0__uFEFF__u2014_/* $VF was: spr╼↠﻿— */(sprwkga sprwkga) {
      sprwkga.spr_u2476__u2023__uFEFF__u2014_/* $VF was: spr⑶‣﻿— */(this.spr_u222E__u253B_/* $VF was: spr∮┻ */());
      sprwkga.spr_u2536__u2592_/* $VF was: spr┶▒ */(this.spr_u2579__u2018_/* $VF was: spr╹‘ */());
      sprwkga.spr_u215E__u2022__uFEFF__u2014_/* $VF was: spr⅞•﻿— */(this.spr_u253D__u2019_/* $VF was: spr┽’ */());
   }

   public void spr_u215E__u2022__uFEFF__u2014_/* $VF was: spr⅞•﻿— */(int i) {
      this.spr_u201D_ = i;
   }

   public String spr_u222E__u253B_/* $VF was: spr∮┻ */() {
      return this.spr_u2026_;
   }

   public boolean spr_u25D1__u21AE__uFEFF__u2014_/* $VF was: spr◑↮﻿— */() {
      return this.spr_u203C_;
   }

   public void spr_u3020__u21AE__uFEFF__u2014_/* $VF was: spr〠↮﻿— */(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public void spr_u2536__u2592_/* $VF was: spr┶▒ */(int i) {
      this.spr_u2031_ = i;
   }
}
