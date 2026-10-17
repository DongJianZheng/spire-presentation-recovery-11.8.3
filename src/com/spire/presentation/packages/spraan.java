package com.spire.presentation.packages;

@sprtea
public class spraan implements sprvp {
   private sprqgp spr_u2031_;

   @Override
   public void spr_u2504__u00A9_/* $VF was: spr┄© */(sprvp sprvp) {
      this.spr_u2121__u00AC_/* $VF was: spr℡¬ */(
         sprvp.spr_u2026__u00A9_/* $VF was: spr…© */(),
         sprvp.spr_u2512__u00AC_/* $VF was: spr┒¬ */(),
         sprvp.spr_u2532__u00AC_/* $VF was: spr┲¬ */(),
         sprvp.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */(),
         sprvp.spr_u253C__u00A9_/* $VF was: spr┼© */(),
         sprvp.spr_u222B__u00A9_/* $VF was: spr∫© */()
      );
   }

   @Override
   public void spr_u2121__u00AC_/* $VF was: spr℡¬ */(float f, float f1, float f2, float f3, float f4, float f5) {
      this.spr_u2031_ = new sprqgp(f, f1, f2, f3, f4, f5);
   }

   public void spr_u2026__u2506_/* $VF was: spr…┆ */(Object object) {
      this.spr_u2031_ = (sprqgp)object;
   }

   @Override
   public float spr_u253C__u00A9_/* $VF was: spr┼© */() {
      return this.spr_u2031_.spr_u251F__u2520_/* $VF was: spr┟┠ */();
   }

   @Override
   public Object spr_u21A0__u00AC_/* $VF was: spr↠¬ */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u252F__u00A9_/* $VF was: spr┯© */(float f, float f1) {
      this.spr_u2031_.spr_u252F__u00A9_/* $VF was: spr┯© */(f, f1);
   }

   public spraan(float f, float f1, float f2, float f3, float f4, float f5) {
      this.spr_u2031_ = new sprqgp(f, f1, f2, f3, f4, f5);
   }

   @Override
   public float spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() {
      return this.spr_u2031_.spr_u2539__u2527_/* $VF was: spr┹┧ */();
   }

   @Override
   public void spr_u25D0__u00AC_/* $VF was: spr◐¬ */(sprvp sprvp) {
      this.spr_u2031_.spr_u2551__u2527_/* $VF was: spr║┧ */((sprqgp)sprvp.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
   }

   @Override
   public void spr_u322C__u20DD__u00AC_/* $VF was: spr㈬⃝¬ */(float f, float f1, float[] afloat, float[] afloat1) {
      afloat[0] = this.spr_u2026__u00A9_/* $VF was: spr…© */() * f + this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * f1 + this.spr_u253C__u00A9_/* $VF was: spr┼© */();
      afloat1[0] = this.spr_u2512__u00AC_/* $VF was: spr┒¬ */() * f + this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() * f1 + this.spr_u222B__u00A9_/* $VF was: spr∫© */();
   }

   @Override
   public float spr_u2512__u00AC_/* $VF was: spr┒¬ */() {
      return this.spr_u2031_.spr_u2534__u2520_/* $VF was: spr┴┠ */();
   }

   @Override
   public void spr_u25A6__u00AC_/* $VF was: spr▦¬ */(float f, float f1, float[] afloat, float[] afloat1) {
      afloat[0] = this.spr_u2026__u00A9_/* $VF was: spr…© */() * f + this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * f1;
      afloat1[0] = this.spr_u2512__u00AC_/* $VF was: spr┒¬ */() * f + this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() * f1;
   }

   @Override
   public void spr_u251D__u00A9_/* $VF was: spr┝© */(sprvp sprvp, int i) {
      this.spr_u2031_.spr_u2544__u2520_/* $VF was: spr╄┠ */((sprqgp)sprvp.spr_u21A0__u00AC_/* $VF was: spr↠¬ */(), i);
   }

   @Override
   public sprvp spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      spraan spraan = new spraan();
      spraan.spr_u2031_ = this.spr_u2031_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      return spraan;
   }

   public spraan() {
      this.spr_u2031_ = new sprqgp();
   }

   public float[] spr_u2247__u00A9_/* $VF was: spr≇© */() {
      float[] afloat = new float[6];
      boolean flag = true;
      afloat[0] = this.spr_u2026__u00A9_/* $VF was: spr…© */();
      afloat[1] = this.spr_u2512__u00AC_/* $VF was: spr┒¬ */();
      afloat[2] = this.spr_u2532__u00AC_/* $VF was: spr┲¬ */();
      afloat[3] = this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      afloat[4] = this.spr_u253C__u00A9_/* $VF was: spr┼© */();
      afloat[5] = this.spr_u222B__u00A9_/* $VF was: spr∫© */();
      return afloat;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public float spr_u222B__u00A9_/* $VF was: spr∫© */() {
      return this.spr_u2031_.spr_u2505__u2527_/* $VF was: spr┅┧ */();
   }

   @Override
   public float spr_u2532__u00AC_/* $VF was: spr┲¬ */() {
      return this.spr_u2031_.spr_u2578__u2520_/* $VF was: spr╸┠ */();
   }

   @Override
   public String toString() {
      String s = spryno.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d;=#;3=\";3v:nhtnfhunf#o;=';3=&;3v:\u001b");
      Object[] aobject = new Object[6];
      boolean flag = true;
      aobject[0] = this.spr_u2026__u00A9_/* $VF was: spr…© */();
      aobject[1] = this.spr_u2512__u00AC_/* $VF was: spr┒¬ */();
      aobject[2] = this.spr_u2532__u00AC_/* $VF was: spr┲¬ */();
      aobject[3] = this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */();
      aobject[4] = this.spr_u253C__u00A9_/* $VF was: spr┼© */();
      aobject[5] = this.spr_u222B__u00A9_/* $VF was: spr∫© */();
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   @Override
   public void spr_u253B__u00AC_/* $VF was: spr┻¬ */(float f, float f1, float[] afloat, float[] afloat1) {
      afloat[0] = (this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() * f - this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * f1)
         / (this.spr_u2026__u00A9_/* $VF was: spr…© */() * this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() - this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * this.spr_u2512__u00AC_/* $VF was: spr┒¬ */());
      afloat1[0] = (this.spr_u2026__u00A9_/* $VF was: spr…© */() * f1 - this.spr_u2512__u00AC_/* $VF was: spr┒¬ */() * f)
         / (this.spr_u2026__u00A9_/* $VF was: spr…© */() * this.spr_u2026__uFEFF__u2014_/* $VF was: spr…﻿— */() - this.spr_u2532__u00AC_/* $VF was: spr┲¬ */() * this.spr_u2512__u00AC_/* $VF was: spr┒¬ */());
   }

   public void spr_u215D__u2122_/* $VF was: spr⅝™ */() {
   }

   @Override
   public float spr_u2026__u00A9_/* $VF was: spr…© */() {
      return this.spr_u2031_.spr_u254B__u2527_/* $VF was: spr╋┧ */();
   }
}
