package com.spire.presentation.packages;

import java.util.Iterator;

public class sprjwr implements Iterable {
   private spragp spr_u2026_ = new spragp();
   private spralq spr_u203C_ = new spralq();
   private String spr_u201D_;
   private sprcsr spr_u2031_;

   @Override
   public Iterator iterator() {
      return this.spr_u2026_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2026_.size();
   }

   public String spr_u252D__u2508_/* $VF was: spr┭┈ */(Object object) {
      String a;
      if ((a = (String)this.spr_u203C_.get(object)) != null) {
         return a;
      }

      String s1 = this.spr_u201D_;
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = this.spr_u2031_.spr_u2551__u2509_/* $VF was: spr║┉ */();
      a = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
      this.spr_u203C_.put(object, a);
      this.spr_u2026_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(a, object);
      return a;
   }

   public sprjwr(sprcsr sprcsr, String s) {
      this.spr_u2031_ = sprcsr;
      this.spr_u201D_ = s;
   }
}
