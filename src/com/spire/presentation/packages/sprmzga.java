package com.spire.presentation.packages;

public class sprmzga extends sprvuga {
   private boolean spr_u203C_;
   private int spr_u201D_;
   private sprtbja spr_u2031_;

   @Override
   public void spr_u21C6__u00A9_/* $VF was: spr⇆© */(String s) {
      this.spr_u25D0__u21A1__uFEFF__u2014_/* $VF was: spr◐↡﻿— */(s);
   }

   @Override
   public void spr_u2122__u21A1__uFEFF__u2014_/* $VF was: spr™↡﻿— */(boolean i) {
   }

   @Override
   public void spr_u2529__u25A7_/* $VF was: spr┩▧ */(String s, String s1, String s2) {
      if (this.spr_u203C_) {
         this.spr_u201D_++;
      }
   }

   @Override
   public void spr_u2546__u25A8_/* $VF was: spr╆▨ */() {
      if (this.spr_u203C_) {
         this.spr_u201D_--;
      }
   }

   @Override
   public void spr_u2532__u25A8_/* $VF was: spr┲▨ */(String s, String s1, String s2, String s3) {
   }

   @Override
   public void spr_u2023__u2508_/* $VF was: spr‣┈ */(String s, String s1) {
   }

   @Override
   public void spr_u2525__u00AC_/* $VF was: spr┥¬ */(String s) {
      this.spr_u25D0__u21A1__uFEFF__u2014_/* $VF was: spr◐↡﻿— */(s);
   }

   @Override
   public boolean spr_u244A__u21A1__uFEFF__u2014_/* $VF was: spr⑊↡﻿— */() {
      return false;
   }

   @Override
   public boolean spr_u252F__u21A1__uFEFF__u2014_/* $VF was: spr┯↡﻿— */() {
      return false;
   }

   public sprmzga(sprtbja sprtbja, boolean i) {
      this.spr_u2031_ = sprtbja;
      this.spr_u203C_ = (boolean)i;
   }

   @Override
   public void spr_u25CF__u25A8_/* $VF was: spr●▨ */(String s) {
      this.spr_u25D0__u21A1__uFEFF__u2014_/* $VF was: spr◐↡﻿— */(s);
   }

   @Override
   public void spr_u25A8__u203C__uFEFF__u2014_/* $VF was: spr▨‼﻿— */() {
      this.spr_u2031_.spr_u222D__u00AE_/* $VF was: spr∭® */();
   }

   @Override
   public void spr_u232D__u21A0__uFEFF__u2014_/* $VF was: spr⌭↠﻿— */(String s, String s1) {
   }

   @Override
   public void spr_u2541__u2508_/* $VF was: spr╁┈ */(String s) {
   }

   private void spr_u25D0__u21A1__uFEFF__u2014_(String arg0) {
      if (!this.spr_u203C_ || this.spr_u201D_ == 0) {
         this.spr_u2031_.spr_u251D__u250B_(arg0);
      }

   }
}
