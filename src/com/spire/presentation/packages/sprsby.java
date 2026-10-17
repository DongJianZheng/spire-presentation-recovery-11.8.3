package com.spire.presentation.packages;

import java.awt.Color;

public class sprsby implements sprjha, sprkq {
   private long spr_u201D_;
   private Color spr_u2031_;

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprsby(this.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */(), this.spr_u224C__u00B6_/* $VF was: spr≌¶ */());
   }

   public void spr_u252A__u2588_/* $VF was: spr┪█ */(Color color) {
      this.spr_u2031_ = color;
   }

   public long spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() {
      return this.spr_u201D_;
   }

   public sprsby(long i) {
      this.spr_u252A__u2588_/* $VF was: spr┪█ */(sprmqja.spr_u3181__u233C__uFEFF__u2014_/* $VF was: sprㆁ⌼﻿— */(spraqaa.spr_u252D__u25A5_/* $VF was: spr┭▥ */(i & 4294967295L & 16777215L)));
      this.spr_u250F__u2589_/* $VF was: spr┏▉ */((i & 4294967295L) >> 24);
   }

   @Override
   public String toString() {
      String s = sprqlaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a]5]+{7V<J\nF+G:Fc\u0012\u001a]5]+\byIiOu\u0012\u0010\\=W!\byIhOu\u0012\nF+G:Fc\u0012iJ\"\u0000cj$");
      Object[] aobject = new Object[3];
      boolean flag = true;
      aobject[0] = this.spr_u224C__u00B6_/* $VF was: spr≌¶ */();
      aobject[1] = this.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
      aobject[2] = this.spr_u2579__u2588_/* $VF was: spr╹█ */();
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   public void spr_u250F__u2589_/* $VF was: spr┏▉ */(long i) {
      this.spr_u201D_ = i;
   }

   public Color spr_u224C__u00B6_/* $VF was: spr≌¶ */() {
      return this.spr_u2031_;
   }

   public long spr_u2579__u2588_/* $VF was: spr╹█ */() {
      return this.spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() << 24 & 4294967295L
         | spraqaa.spr_u253C__u25A5_/* $VF was: spr┼▥ */(sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(this.spr_u224C__u00B6_/* $VF was: spr≌¶ */())) & 4294967295L;
   }

   public sprsby(long i, Color color) {
      this.spr_u252A__u2588_/* $VF was: spr┪█ */(color);
      this.spr_u250F__u2589_/* $VF was: spr┏▉ */(i);
   }
}
