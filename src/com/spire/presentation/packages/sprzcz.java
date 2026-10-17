package com.spire.presentation.packages;

public class sprzcz extends sprrys {
   public static final int spr_u201D_ = 1041;

   @Override
   public int spr_u2339__u2543_/* $VF was: spr⌹╃ */() {
      return 1041;
   }

   public void spr_u2503__u00AC_/* $VF was: spr┃¬ */(String s) {
      sprxez sprxez = null;
      int a;
      int j = a = 0;

      while (true) {
         if (j >= this.spr_u2031_.size()) {
            sprxez = sprxez;
            break;
         }

         if (this.spr_u2031_.get(a) instanceof sprxez && ((sprxez)this.spr_u2031_.get(a)).spr_u2591__u2543_/* $VF was: spr░╃ */() == 0) {
            sprxez = sprxez = (sprxez)this.spr_u2031_.get(a);
            break;
         }

         j = ++a;
      }

      if (sprxez == null || s != null && s.length() != 0) {
         if (sprxez == null) {
            boolean flag = false;
            this.spr_u2031_.add(0, new sprxez(s, (short)0));
         } else {
            sprxez.spr_u25A2__u2530_/* $VF was: spr▢┰ */(s);
         }
      } else {
         this.spr_u2031_.remove(sprxez);
      }
   }

   public void spr_u2509__u2590_/* $VF was: spr┉▐ */(long[] along) {
      spryxy spryxy = null;
      int a;
      int j = a = 0;

      while (true) {
         if (j >= this.spr_u2031_.size()) {
            spryxy = spryxy;
            break;
         }

         if (this.spr_u2031_.get(a) instanceof spryxy) {
            spryxy = spryxy = (spryxy)this.spr_u2031_.get(a);
            break;
         }

         j = ++a;
      }

      if (spryxy == null) {
         spryxy = new spryxy();
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, spryxy);
      }

      spryxy.spr_u2031_ = (long[])along.clone();
   }

   public sprzcz(Object object, int i, int j, int k, byte[] abyte) throws Exception {
      super(object, i, j, k, abyte);
   }

   public long[] spr_u250E__u258F_/* $VF was: spr┎▏ */() {
      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         if (this.spr_u2031_.get(a) instanceof spryxy) {
            return (long[])((spryxy)this.spr_u2031_.get(a)).spr_u2031_.clone();
         }
      }

      long[] along = new long[0];
      boolean flag = true;
      return along;
   }

   public sprzcz() {
      this.spr_u2026_ = 1041;
      this.spr_u250A__u2544_/* $VF was: spr┊╄ */(true);
   }

   public String spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */() {
      int a;
      for (int j = a = 0; j < this.spr_u2031_.size(); j = ++a) {
         sprxez ax;
         if (this.spr_u2031_.get(a) instanceof sprxez && (ax = (sprxez)this.spr_u2031_.get(a)).spr_u2591__u2543_/* $VF was: spr░╃ */() == 0) {
            return ax.spr_u2327_/* $VF was: spr⌧ */();
         }
      }

      return "";
   }
}
