package com.spire.presentation.packages;

public class sprivha implements sprqoa {
   private sprena spr_u201D_;
   private String[] spr_u2031_;

   public sprivha(sprena sprena, String[] astring) {
      if (sprena == null) {
         throw new sprkyja(sprefd.spr_u2156__u201C_/* $VF was: spr⅖“ */("OnCdRcRs"));
      }

      this.spr_u201D_ = sprena;
      if (astring != null) {
         String[] astring1 = new String[astring.length];
         boolean flag = true;
         this.spr_u2031_ = astring1;

         int i;
         for (int k = i = 0; k < astring.length; k = i) {
            int j = i;
            String s = astring[i];
            i++;
            this.spr_u2031_[j] = s;
         }
      }
   }

   @Override
   public sprena spr_u2526__u2018_/* $VF was: spr┦‘ */() {
      return this.spr_u201D_;
   }

   public String[] spr_u252C__u222C__uFEFF__u2014_/* $VF was: spr┬∬﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public boolean spr_u2519__u2019_/* $VF was: spr┙’ */(String s) {
      if (this.spr_u2031_ == null) {
         return false;
      }

      int i = s.length();
      String[] astring = this.spr_u2031_;
      int j = this.spr_u2031_.length;

      int k;
      for (int l = k = 0; l < j; l = ++k) {
         String s1;
         if ((s1 = astring[k]) != null && i == s1.length() && sprraia.spr_u253E__u21C6__uFEFF__u2014_/* $VF was: spr┾⇆﻿— */(s, 0, s1, 0, i, true) == 0) {
            return true;
         }
      }

      return false;
   }
}
