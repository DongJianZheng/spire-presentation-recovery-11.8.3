package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public class sprslja {
   public String spr_u201D_;
   public String spr_u2031_;

   public static List<sprslja> spr_u251B__u2444__uFEFF__u2014_/* $VF was: spr┛⑄﻿— */(String... astring) {
      ArrayList arraylist = new ArrayList();
      String s = "";
      String s1 = "";

      byte b0;
      for (byte b1 = b0 = 0; b1 < astring.length; b1 = b0) {
         s = astring[b0];
         s1 = astring[b0 + 1];
         sprslja sprslja = new sprslja(s, s1);
         b0 += 2;
         arraylist.add(sprslja);
      }

      return arraylist;
   }

   public sprslja(String s, String s1) {
      this.spr_u2031_ = s;
      this.spr_u201D_ = s1;
   }

   public String spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u201D_;
   }

   public String spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u2031_;
   }
}
