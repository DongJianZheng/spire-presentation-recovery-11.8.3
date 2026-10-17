package com.spire.presentation.packages;

public class sprdtba implements Comparable {
   private String spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public void spr_u2021__u2102_/* $VF was: spr‡ℂ */(int i) {
      this.spr_u2031_ = i;
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      this.spr_u203C_ = s;
   }

   public int spr_u224C__u2102_/* $VF was: spr≌ℂ */() {
      return this.spr_u2031_;
   }

   public sprdtba(String s, int i) {
      this.spr_u203C_ = s;
      this.spr_u201D_ = i;
   }

   public void spr_u252B__u2555_/* $VF was: spr┫╕ */(int i) {
      this.spr_u201D_ = i;
   }

   @Override
   public int compareTo(Object object) {
      sprdtba a;
      if ((a = (sprdtba)object).spr_u2157__u2555_/* $VF was: spr⅗╕ */() == this.spr_u2157__u2555_/* $VF was: spr⅗╕ */()) {
         return 0;
      } else {
         return a.spr_u2157__u2555_/* $VF was: spr⅗╕ */() > this.spr_u2157__u2555_/* $VF was: spr⅗╕ */() ? 1 : -1;
      }
   }

   @Override
   public int hashCode() {
      return this.spr_u203C_.hashCode();
   }

   @Override
   public boolean equals(Object object) {
      sprdtba sprdtba = (sprdtba)object;
      return this.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().equals(sprdtba.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
   }

   public int spr_u2157__u2555_/* $VF was: spr⅗╕ */() {
      return this.spr_u201D_;
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.spr_u203C_;
   }
}
