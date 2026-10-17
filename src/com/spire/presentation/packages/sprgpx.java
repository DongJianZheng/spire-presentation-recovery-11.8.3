package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public final class sprgpx {
   private sprvrx spr_u203C_;
   private sprtyo spr_u201D_;
   private sprtyo spr_u2031_ = new sprtyo();

   public sprjqx spr_u2524_/* $VF was: spr┤ */(String s) {
      if (this.spr_u2031_ != null && this.spr_u2031_.size() != 0) {
         Iterator iterator = this.spr_u2031_.iterator();

         while (iterator.hasNext()) {
            sprnyja a;
            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (sprnyja)iterator.next()).getKey().toString(), s)) {
               return (sprjqx)a.getValue();
            }
         }

         return null;
      } else {
         return null;
      }
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
      this.spr_u201D_.clear();
      this.spr_u2031_.clear();
      this.spr_u203C_.clear();
   }

   public sprvrx spr_u2516__u2585_/* $VF was: spr┖▅ */() {
      return new sprvrx(this.spr_u203C_);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 1;
      int k1 = (3 ^ 5) << 4 ^ 3 << 1;
      int l1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprgpx() {
      this.spr_u201D_ = new sprtyo();
      this.spr_u203C_ = new sprvrx();
   }

   public sprklr spr_u2026__u2520_/* $VF was: spr…┠ */(String s, int i) {
      return this.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(s) ? ((sprjqx)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s)).spr_u2529__u2585_/* $VF was: spr┩▅ */(i) : null;
   }

   public String spr_u251A__u2584_/* $VF was: spr┚▄ */(int i) {
      for (Object __recoveredObject79 : this.spr_u2031_.spr_u2551__u00AC_/* $VF was: spr║¬ */()) { sprjqx sprjqx = (sprjqx)__recoveredObject79;
         int a;
         if ((a = i >> 4) > 5) {
            a = 0;
         }

         if (sprjqx.spr_u2515__u2519_/* $VF was: spr┕┙ */() == a) {
            return sprjqx.spr_uFEFF__u2014__u2544_/* $VF was: spr﻿—╄ */();
         }
      }

      return null;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   @sprtea
   public sprjqx spr_u2504__u2585_/* $VF was: spr┄▅ */(String s, int i, int j, int k, sprklr sprklr) {
      sprjqx sprjqxx;
      sprjqx sprjqx;
      if (this.spr_u2031_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(s)) {
         sprjqx = sprjqxx = (sprjqx)this.spr_u2031_.spr_u2447__u00A9_/* $VF was: spr⑇© */(s);
      } else {
         sprjqxx = new sprjqx(s, i, j);
         sprjqx = sprjqxx;
         this.spr_u2031_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(s, sprjqxx);
      }

      sprjqx.spr_u25D0__u2584_/* $VF was: spr◐▄ */(k, sprklr);
      this.spr_u203C_.add(sprklr);
      return sprjqxx;
   }
}
