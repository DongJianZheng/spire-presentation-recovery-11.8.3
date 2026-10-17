package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprnon implements Iterable {
   private sprdqn spr_u2026_;
   private spralq spr_u203C_;
   private spragp spr_u201D_ = new spragp();
   private String spr_u2031_;

   @sprtea
   public String spr_u252D__u2508_/* $VF was: spr┭┈ */(Object object) {
      String s;
      if ((s = (String)this.spr_u203C_.get(object)) != null) {
         return s;
      }

      String s1 = this.spr_u2031_;
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = this.spr_u2026_.spr_u2551__u2509_/* $VF was: spr║┉ */();
      s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
      this.spr_u203C_.put(object, s);
      this.spr_u201D_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(s, object);
      return s;
   }

   @Override
   public Iterator iterator() {
      return this.spr_u201D_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();
   }

   @sprtea
   public sprnon(sprdqn sprdqn, String s) {
      this.spr_u203C_ = new spralq();
      this.spr_u2026_ = sprdqn;
      this.spr_u2031_ = s;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_.size();
   }
}
