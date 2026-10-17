package com.spire.presentation.packages;

@sprtea
public class spryin {
   private String spr_u2020_;
   private sprwvn spr_u2026_;
   private sprnkn spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_ = 0;

   public spryin(String s, int i, sprnkn sprnkn) {
      this.spr_u2026_ = new sprwvn();
      this.spr_u2020_ = s;
      this.spr_u201D_ = i;
      this.spr_u203C_ = sprnkn;
   }

   public sprwvn spr_u2522__u250C_/* $VF was: spr┢┌ */() {
      return this.spr_u2026_;
   }

   public int spr_u2519__u250C_/* $VF was: spr┙┌ */(sprmsn sprmsn) {
      int i = this.spr_u2582__u250B_/* $VF was: spr▂┋ */();
      sprgmn sprgmn = new sprgmn(i, this.spr_u2020_, sprmsn.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2026_, sprgmn);
      this.spr_u203C_.spr_u2580__u250C_/* $VF was: spr▀┌ */(sprgmn);
      return i;
   }

   public int spr_u25A9__u250B_/* $VF was: spr▩┋ */() {
      return this.spr_u201D_;
   }

   public void spr_u2500__u250C_/* $VF was: spr─┌ */(sprtkn sprtkn, sprenn sprenn) {
      if (sprenn.spr_u2103__u2509_/* $VF was: spr℃┉ */() != 0) {
         sprgjn sprgjn = new sprgjn(this.spr_u2020_, sprtkn, sprenn.spr_u2103__u2509_/* $VF was: spr℃┉ */());
         this.spr_u203C_.spr_u2102__u250C_/* $VF was: sprℂ┌ */(sprgjn);
      }
   }

   private int spr_u2582__u250B_() {
      int recoveredValue0 = this.spr_u2031_;
      int recoveredValue1 = (recoveredValue0 + 1);
      this.spr_u2031_ = recoveredValue1;
      return (int)(recoveredValue0);
   }
}
