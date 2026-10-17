package com.spire.presentation.packages;

public class sprkaha {
   private int spr_u2018_;
   public int spr_u2020_;
   public spriez spr_u2026_;
   public boolean spr_u203C_;
   private int spr_u201D_;
   public String spr_u2031_;

   public sprkaha(spriez spriez, String s, boolean i, int j, int k) {
      this.spr_u2031_ = s;
      this.spr_u2026_ = spriez;
      this.spr_u203C_ = (boolean)i;
      this.spr_u2018_ = j;
      this.spr_u201D_ = k;
   }

   public int spr_u2579__u2018_/* $VF was: spr╹‘ */() {
      return this.spr_u2018_;
   }

   public void spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */() {
      this.spr_u2026_.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public int spr_u253D__u2019_/* $VF was: spr┽’ */() {
      return this.spr_u201D_;
   }

   public int spr_u00A7_/* $VF was: spr§ */() {
      if (this.spr_u2020_ == 2) {
         return -1;
      }

      if (this.spr_u203C_ && this.spr_u2020_ == 0) {
         this.spr_u2020_ = 1;
         return 32;
      }

      int i;
      int j;
      if ((i = this.spr_u2026_.spr_u00A7_/* $VF was: spr§ */()) == 10) {
         j = i;
         this.spr_u2018_++;
         this.spr_u201D_ = 1;
      } else {
         if (i >= 0) {
            this.spr_u201D_++;
         }

         j = i;
      }

      if (j < 0 && this.spr_u2020_ == 1) {
         this.spr_u2020_ = 2;
         return 32;
      } else {
         return i;
      }
   }
}
