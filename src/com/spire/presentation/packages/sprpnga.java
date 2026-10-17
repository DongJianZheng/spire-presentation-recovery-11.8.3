package com.spire.presentation.packages;

public class sprpnga {
   private sprqeka spr_u2031_ = new sprqeka();

   public sprpnga() {
   }

   public void spr_u2533__u2444_/* $VF was: spr┳⑄ */(String s, String s1) {
      sprdtga sprdtga = new sprdtga(s, s1);
      this.spr_u2031_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(sprdtga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprdtga);
   }

   public sprqeka spr_u2535__u2505_/* $VF was: spr┵┅ */() {
      return this.spr_u2031_;
   }

   public sprpnga(sprdtga[] asprdtga) {
      this();
      sprdtga[] asprdtga1 = asprdtga;
      int i = asprdtga.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         sprdtga sprdtga = asprdtga1[j];
         j++;
         this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(sprdtga.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */(), sprdtga);
      }
   }

   public sprpnga(sprpnga sprpnga) {
      this(sprpnga.spr_u2584__u222B_/* $VF was: spr▄∫ */());
   }

   public sprdtga[] spr_u2584__u222B_/* $VF was: spr▄∫ */() {
      sprdtga[] asprdtga1 = new sprdtga[this.spr_u2031_.size()];
      boolean flag = true;
      sprdtga[] asprdtga = asprdtga1;
      this.spr_u2031_.spr_u2551__u00AC_/* $VF was: spr║¬ */().copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(asprdtga), 0);
      return asprdtga;
   }

   public String spr_u2513__u25A7_/* $VF was: spr┓▧ */(String s) {
      for (Object __recoveredObject44 : this.spr_u2031_.spr_u257C__u00AC_/* $VF was: spr╼¬ */()) { String s1 = (String)__recoveredObject44;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s, ((sprdtga)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s1)).spr_u257B__u2513_/* $VF was: spr╻┓ */())) {
            return s1;
         }
      }

      return null;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }
}
