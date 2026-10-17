package com.spire.presentation.packages;

public final class sprwraa implements sprkq {
   private float[][] spr_u2031_;

   public void spr_u2528__u25A5_/* $VF was: spr┨▥ */(sprwraa sprwraa) {
      this.spr_u2102__u25A5_/* $VF was: sprℂ▥ */(sprwraa, 0);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      float[][] afloat3 = new float[3][];
      boolean flag = true;
      float[] afloat = new float[3];
      boolean flag1 = true;
      afloat[0] = 1.0F;
      afloat[1] = 0.0F;
      afloat[2] = 0.0F;
      afloat3[0] = afloat;
      float[] afloat1 = new float[3];
      flag1 = true;
      afloat1[0] = 0.0F;
      afloat1[1] = 1.0F;
      afloat1[2] = 0.0F;
      afloat3[1] = afloat1;
      float[] afloat2 = new float[3];
      flag1 = true;
      afloat2[0] = 0.0F;
      afloat2[1] = 0.0F;
      afloat2[2] = 1.0F;
      afloat3[2] = afloat2;
      this.spr_u2031_ = afloat3;
   }

   public sprwraa(sprwraa sprwraa) {
      float[][] afloat4 = new float[3][];
      boolean flag = true;
      float[] afloat1 = new float[3];
      boolean flag1 = true;
      afloat1[0] = 1.0F;
      afloat1[1] = 0.0F;
      afloat1[2] = 0.0F;
      afloat4[0] = afloat1;
      float[] afloat2 = new float[3];
      flag1 = true;
      afloat2[0] = 0.0F;
      afloat2[1] = 1.0F;
      afloat2[2] = 0.0F;
      afloat4[1] = afloat2;
      float[] afloat3 = new float[3];
      flag1 = true;
      afloat3[0] = 0.0F;
      afloat3[1] = 0.0F;
      afloat3[2] = 1.0F;
      afloat4[2] = afloat3;
      this.spr_u2031_ = afloat4;
      int a;
      if (sprwraa != null) {
         int ax;
         for (int i1 = a = 0; i1 < 3; i1 = ++a) {
            for (int k = ax = 0; k < 3; k = ax) {
               float[] afloat = this.spr_u2031_[a];
               float[] afloat5 = sprwraa.spr_u2031_[a];
               int l = ax;
               float f = afloat5[ax];
               ax++;
               afloat[l] = f;
            }
         }
      }
   }

   public void spr_u2518__u25A4_/* $VF was: spr┘▤ */(sprgvja[] asprgvja) {
      int a;
      for (int j = a = 0; j < asprgvja.length; j = a) {
         sprgvja ax;
         sprgvja sprgvjax = ax = asprgvja[a];
         float axx = sprgvjax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * this.spr_u2031_[0][0] + ax.spr_u3181_() * this.spr_u2031_[1][0] + this.spr_u2031_[2][0];
         float axxx = sprgvjax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * this.spr_u2031_[0][1] + ax.spr_u3181_() * this.spr_u2031_[1][1] + this.spr_u2031_[2][1];
         float axxxx = ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * this.spr_u2031_[0][2] + ax.spr_u3181_() * this.spr_u2031_[1][2] + this.spr_u2031_[2][2];
         asprgvja[a].spr_u253E__u2122_/* $VF was: spr┾™ */((int)(axx / axxxx + 0.5F));
         sprgvja sprgvjaxx = asprgvja[a];
         float f3 = axxx / axxxx;
         a++;
         sprgvjaxx.spr_u2122__u00A7_/* $VF was: spr™§ */((int)(f3 + 0.5F));
      }
   }

   public boolean spr_uFE3B__u25A4_/* $VF was: spr︻▤ */() {
      return Math.abs(this.spr_u2538__u2527_/* $VF was: spr┸┧ */()) > 1.0E-4;
   }

   public void spr_u2544__u2520_/* $VF was: spr╄┠ */(sprqgp sprqgp, int i) {
      this.spr_u2102__u25A5_/* $VF was: sprℂ▥ */(new sprwraa(sprqgp), i);
   }

   public sprfqja spr_u00A9__u25A4_/* $VF was: spr©▤ */() {
      return new sprfqja(this.spr_u2031_[0][0], this.spr_u2031_[1][0], this.spr_u2031_[0][1], this.spr_u2031_[1][1], this.spr_u2031_[2][0], this.spr_u2031_[2][1]);
   }

   public sprwraa(sprqgp sprqgp) {
      float[][] afloat3 = new float[3][];
      boolean flag = true;
      float[] afloat = new float[3];
      boolean flag1 = true;
      afloat[0] = 1.0F;
      afloat[1] = 0.0F;
      afloat[2] = 0.0F;
      afloat3[0] = afloat;
      float[] afloat1 = new float[3];
      flag1 = true;
      afloat1[0] = 0.0F;
      afloat1[1] = 1.0F;
      afloat1[2] = 0.0F;
      afloat3[1] = afloat1;
      float[] afloat2 = new float[3];
      flag1 = true;
      afloat2[0] = 0.0F;
      afloat2[1] = 0.0F;
      afloat2[2] = 1.0F;
      afloat3[2] = afloat2;
      this.spr_u2031_ = afloat3;
      this.spr_u2031_[0][0] = sprqgp.spr_u254B__u2527_/* $VF was: spr╋┧ */();
      this.spr_u2031_[0][1] = sprqgp.spr_u2534__u2520_/* $VF was: spr┴┠ */();
      this.spr_u2031_[1][0] = sprqgp.spr_u2578__u2520_/* $VF was: spr╸┠ */();
      this.spr_u2031_[1][1] = sprqgp.spr_u2539__u2527_/* $VF was: spr┹┧ */();
      this.spr_u2031_[2][0] = sprqgp.spr_u251F__u2520_/* $VF was: spr┟┠ */();
      this.spr_u2031_[2][1] = sprqgp.spr_u2505__u2527_/* $VF was: spr┅┧ */();
   }

   public void spr_u2102__u25A5_/* $VF was: sprℂ▥ */(sprwraa sprwraa, int i) {
      float[][] afloat = new float[3][3];
      float[][] afloat1;
      float[][] afloat2;
      if (i == 1) {
         afloat1 = this.spr_u2031_;
         afloat2 = sprwraa.spr_u2031_;
      } else {
         afloat1 = sprwraa.spr_u2031_;
         afloat2 = this.spr_u2031_;
      }

      int a;
      int ax;
      for (int j1 = a = 0; j1 < 3; j1 = ++a) {
         for (int l = ax = 0; l < 3; l = ax) {
            float[] afloat3 = afloat[a];
            float f1 = afloat1[a][0];
            float[] afloat4 = afloat2[0];
            int i1 = ax;
            float f = f1 * afloat4[ax] + afloat1[a][1] * afloat2[1][ax] + afloat1[a][2] * afloat2[2][ax];
            ax++;
            afloat3[i1] = f;
         }
      }

      this.spr_u2031_ = afloat;
   }

   public boolean spr_u2327__u25A5_/* $VF was: spr⌧▥ */() {
      return this.spr_u2031_[0][2] == 0.0F && this.spr_u2031_[1][2] == 0.0F;
   }

   public float[][] spr_u2247__u00A9_/* $VF was: spr≇© */() {
      return this.spr_u2031_;
   }

   public sprwraa() {
      float[][] afloat3 = new float[3][];
      boolean flag = true;
      float[] afloat = new float[3];
      boolean flag1 = true;
      afloat[0] = 1.0F;
      afloat[1] = 0.0F;
      afloat[2] = 0.0F;
      afloat3[0] = afloat;
      float[] afloat1 = new float[3];
      flag1 = true;
      afloat1[0] = 0.0F;
      afloat1[1] = 1.0F;
      afloat1[2] = 0.0F;
      afloat3[1] = afloat1;
      float[] afloat2 = new float[3];
      flag1 = true;
      afloat2[0] = 0.0F;
      afloat2[1] = 0.0F;
      afloat2[2] = 1.0F;
      afloat3[2] = afloat2;
      this.spr_u2031_ = afloat3;
   }

   public void spr_u2525__u2515_/* $VF was: spr┥┕ */(sprsuja[] asprsuja) {
      int a;
      for (int j = a = 0; j < asprsuja.length; j = a) {
         sprsuja ax;
         sprsuja sprsujax = ax = asprsuja[a];
         float axx = sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * this.spr_u2031_[0][0] + ax.spr_u3181_() * this.spr_u2031_[1][0] + this.spr_u2031_[2][0];
         float axxx = sprsujax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * this.spr_u2031_[0][1] + ax.spr_u3181_() * this.spr_u2031_[1][1] + this.spr_u2031_[2][1];
         float axxxx = ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * this.spr_u2031_[0][2] + ax.spr_u3181_() * this.spr_u2031_[1][2] + this.spr_u2031_[2][2];
         asprsuja[a].spr_u25A0__u253F_/* $VF was: spr■┿ */(axx / axxxx);
         sprsuja sprsujaxx = asprsuja[a];
         a++;
         sprsujaxx.spr_u2514__u253F_/* $VF was: spr└┿ */(axxx / axxxx);
      }
   }

   public void spr_u2551__u2527_/* $VF was: spr║┧ */(sprqgp sprqgp) {
      this.spr_u2102__u25A5_/* $VF was: sprℂ▥ */(new sprwraa(sprqgp), 0);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return new sprwraa(this);
   }

   public void spr_u233A_/* $VF was: spr⌺ */() {
      float a;
      if (!(Math.abs(a = this.spr_u2538__u2527_/* $VF was: spr┸┧ */()) < 1.0E-4)) {
         float ax = this.spr_u2031_[0][1];
         this.spr_u2031_[0][1] = this.spr_u2031_[1][0] / a;
         this.spr_u2031_[1][0] = ax / a;
         ax = this.spr_u2031_[0][2];
         this.spr_u2031_[0][2] = this.spr_u2031_[2][0] / a;
         this.spr_u2031_[2][0] = ax / a;
         ax = this.spr_u2031_[1][2];
         this.spr_u2031_[1][2] = this.spr_u2031_[2][1] / a;
         this.spr_u2031_[2][1] = ax / a;
         this.spr_u2031_[0][0] = this.spr_u2031_[0][0] / a;
         this.spr_u2031_[1][1] = this.spr_u2031_[1][1] / a;
         this.spr_u2031_[2][2] = this.spr_u2031_[2][2] / a;
      }
   }

   private float spr_u2538__u2527_() {
      return this.spr_u2031_[0][0] * this.spr_u2031_[1][1] * this.spr_u2031_[2][2] + this.spr_u2031_[0][1] * this.spr_u2031_[1][2] * this.spr_u2031_[2][0] + this.spr_u2031_[1][0] * this.spr_u2031_[2][1] * this.spr_u2031_[0][2] - this.spr_u2031_[2][0] * this.spr_u2031_[1][1] * this.spr_u2031_[0][2] - this.spr_u2031_[1][0] * this.spr_u2031_[0][1] * this.spr_u2031_[2][2] - this.spr_u2031_[0][0] * this.spr_u2031_[2][1] * this.spr_u2031_[1][2];
   }
}
