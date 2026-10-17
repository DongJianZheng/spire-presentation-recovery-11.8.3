package com.spire.presentation.packages;

@sprtea
public class sprtun extends sprbln {
   private spritn spr_u2031_ = new spritn();

   @sprtea
   public void spr_u2594__u2510_/* $VF was: spr▔┐ */(String s) {
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, s);
   }

   @sprtea
   public String spr_u2242__u2510_/* $VF was: spr≂┐ */() {
      return this.spr_u2031_.size() == 0 ? "" : (String)this.spr_u2031_.get(0);
   }

   @sprtea
   public sprtun(sprgdo sprgdo) {
      super(sprgdo);
   }

   @Override
   public void spr_u2582__u250C_/* $VF was: spr▂┌ */(spryjn spryjn) {
      spryjn.spr_u251B__u250A_/* $VF was: spr┛┊ */();
      spryjn.spr_u2544__u250A_/* $VF was: spr╄┊ */(sprknp.spr_u2156__u201C_/* $VF was: spr⅖“ */(";pmTq"), sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f>1\t5\u001d"));
      spryjn.spr_u2525__u250B_/* $VF was: spr┥┋ */(sprknp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bWKaJ`"), this.spr_u2031_.size());
      spryjn.spr_u251D__u250B_/* $VF was: spr┝┋ */(sprzuo.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\u001b\u00074\u001d"));
      this.spr_u2031_.spr_u2518__u2510_/* $VF was: spr┘┐ */(spryjn);
      spryjn.spr_u2502__u250B_/* $VF was: spr│┋ */();
   }

   public String spr_u258A__u2510_/* $VF was: spr▊┐ */(int i) {
      return i >= 0 && i < this.spr_u2031_.size() ? String.valueOf(this.spr_u2031_.get(i)) : "";
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }
}
