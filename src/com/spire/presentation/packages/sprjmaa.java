package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprjmaa implements sprqha {
   private static sprvrx<sprjmaa> spr_u00B6_ = new sprvrx<>();
   public int spr_u201C_;
   private String spr_u2018_;
   private static int spr_u2020_ = 0;
   private int spr_u2026_;
   private sprjmaa(String name, int value) {
      this.spr_u2018_ = name;
      spr_u2020_++;
      this.spr_u2026_ = spr_u2020_;
      this.spr_u201C_ = value;
   }

   public static sprjmaa spr_u203C_ = new sprjmaa(sprttn.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cv\r"), 1);
   public static sprjmaa spr_u201D_ = new sprjmaa(sprutf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f$\u001e"), 2);
   public static sprjmaa spr_u2031_ = new sprjmaa(sprutf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000f4\u001e"), 0);

   @Override
   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      return this.toString();
   }

   public int spr_u244A__u250E_/* $VF was: spr⑊┎ */() {
      return this.spr_u2026_;
   }

   @Override
   public sprtnaa spr_u2022__u2122_/* $VF was: spr•™ */() {
      return sprveaa.spr_u2022__u2122_/* $VF was: spr•™ */();
   }

   public static sprvrx spr_u2588__u250E_/* $VF was: spr█┎ */() {
      return spr_u00B6_;
   }

   public static sprjmaa spr_u215A__u2511_/* $VF was: spr⅚┑ */(String s) {
      Iterator iterator = spr_u00B6_.iterator();

      while (iterator.hasNext()) {
         sprjmaa a;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (sprjmaa)iterator.next()).spr_u2018_, s)) {
            return a;
         }
      }

      throw new IllegalArgumentException(s);
   }

   static {
      spr_u00B6_.add(spr_u2031_);
      spr_u00B6_.add(spr_u203C_);
      spr_u00B6_.add(spr_u201D_);
   }

   @Override
   public String toString() {
      return this.spr_u2018_;
   }
}
