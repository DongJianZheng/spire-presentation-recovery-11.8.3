package com.spire.presentation;

import com.spire.presentation.packages.sprcez;
import com.spire.presentation.packages.sprraja;
import com.spire.presentation.packages.sprrgga;

public class ShapeAdjust {
   private long spr_u203C_;
   public boolean spr_u201D_ ;
   public String spr_u2031_;

   

   public void setValue(float f) {
      this.spr_u2525__u2153_/* $VF was: spr┥⅓ */((long)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(f * 60000.0));
   }

   public void spr_u25CD__u2506_/* $VF was: spr◍┆ */(String s) throws DocumentReadException {
      if (s.startsWith(sprcez.spr_u2156__u201C_/* $VF was: spr⅖“ */("|\u0014fU"))) {
         int a;
         int j = a = 4;

         while (j < s.length() && s.charAt(a) == ' ') {
            j = ++a;
         }

         this.spr_u203C_ = sprraja.spr_u251E__u2512_/* $VF was: spr┞┒ */(s.substring(a));
      }
   }

   public String getName() {
      return this.spr_u2031_;
   }

   public void spr_u2525__u2153_/* $VF was: spr┥⅓ */(long i) {
      this.spr_u203C_ = i;
      this.spr_u201D_ = false;
   }

   

   public float getValue() {
      return (float)(this.spr_u203C_ / 60000.0);
   }

   public long spr_u2506__u2544_/* $VF was: spr┆╄ */() {
      return this.spr_u203C_;
   }

   


   public ShapeAdjust(com.spire.presentation.ShapeAdjust arg0) {
      super();
      this.spr_u201D_ = ((0 & 1) != 0);
      java.lang.String recoveredValue0 = ((com.spire.presentation.ShapeAdjust)(arg0)).spr_u2031_;
      this.spr_u2031_ = recoveredValue0;
      long recoveredValue1 = ((com.spire.presentation.ShapeAdjust)(arg0)).spr_u203C_;
      this.spr_u203C_ = recoveredValue1;
      this.spr_u201D_ = ((1 & 1) != 0);
      return;
   }

   public ShapeAdjust(java.lang.String arg0, long arg1) {
      super();
      this.spr_u201D_ = ((0 & 1) != 0);
      this.spr_u2031_ = arg0;
      this.spr_u203C_ = arg1;
      return;
   }

   public ShapeAdjust(java.lang.String arg0, java.lang.String arg1) {
      super();
      this.spr_u201D_ = ((0 & 1) != 0);
      this.spr_u2031_ = arg0;
      try {
         ((com.spire.presentation.ShapeAdjust)(this)).spr_u25CD__u2506_((java.lang.String)(arg1));
         return;
      } catch (com.spire.presentation.DocumentReadException recoveredValue0) {
         ((com.spire.presentation.DocumentReadException)(recoveredValue0)).printStackTrace();
         return;
      }
   }
}
