package com.spire.presentation.packages;

import java.util.Comparator;

public class spracha implements Comparator {
   private int spr_u2026_;
   private int spr_u203C_;
   private sprvfja spr_u201D_;
   private int spr_u2031_;

   public spracha(int i, int j, String s) {
      this.spr_u203C_ = j;
      this.spr_u2026_ = j == 1 ? -1 : 1;
      this.spr_u2031_ = i == 1 ? 1 : -1;
      if (s != null && !"".equals(s)) {
         this.spr_u201D_ = new sprvfja(s);
      } else {
         this.spr_u201D_ = sprvfja.spr_u25A9__u2528_/* $VF was: spr▩┨ */();
      }
   }

   @Override
   public int compare(Object object, Object object1) {
      String s = (String)object;
      String s1 = (String)object1;
      int i;
      return (i = sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(s, s1, true, this.spr_u201D_)) == 0 && this.spr_u203C_ != 0
         ? this.spr_u2031_ * this.spr_u2026_ * sprraia.spr_u322D__u20DF__u21C6__uFEFF__u2014_/* $VF was: spr㈭⃟⇆﻿— */(s, s1, false, this.spr_u201D_)
         : i * this.spr_u2031_;
   }
}
