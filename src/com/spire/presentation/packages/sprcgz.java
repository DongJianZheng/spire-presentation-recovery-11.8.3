package com.spire.presentation.packages;

public class sprcgz {
   private long spr_u201D_;
   private long spr_u2031_;

   public sprcgz(long i, long j) {
      this.spr_u2031_ = i;
      this.spr_u201D_ = j;
   }

   public long spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean equals(Object object) {
      if (object instanceof sprcgz) {
         sprcgz sprcgz = (sprcgz)object;
         return this.spr_u2031_ == sprcgz.spr_u2031_ && this.spr_u201D_ == sprcgz.spr_u201D_;
      } else {
         return false;
      }
   }

   public long spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u201D_;
   }

   @Override
   public int hashCode() {
      int a = Long.valueOf(this.spr_u201D_).hashCode();
      return Long.valueOf(this.spr_u2031_).hashCode() ^ a >> 16 ^ a & 65535;
   }
}
