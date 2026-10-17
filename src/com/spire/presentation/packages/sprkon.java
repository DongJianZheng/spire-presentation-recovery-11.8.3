package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public abstract class sprkon implements sprvq {
   private sprwvn spr_u201D_ = new sprwvn();
   private sprvq spr_u2031_;

   public int spr_u201C__u2509_/* $VF was: spr“┉ */(sprvq sprvq) {
      sprvq.spr_u2103__u00AC_/* $VF was: spr℃¬ */(this);
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u201D_, sprvq);
   }

   public sprvq spr_u2534_/* $VF was: spr┴ */(int i) {
      return (sprvq)this.spr_u201D_.get(i);
   }

   public int spr_u2155__u2508_/* $VF was: spr⅕┈ */(sprvq sprvq) {
      return this.spr_u201D_.indexOf(sprvq);
   }

   @Override
   public void spr_u2547__u00AC_/* $VF was: spr╇¬ */(sprgrn sprgrn) {
      Iterator iterator;
      for (Iterator iterator1 = iterator = this.spr_u201D_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
         ((sprvq)iterator.next()).spr_u2547__u00AC_/* $VF was: spr╇¬ */(sprgrn);
      }
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u201D_.clear();
   }

   @Override
   public sprvq spr_u253F__u00AC_/* $VF was: spr┿¬ */() {
      return this.spr_u2031_;
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      if (0 <= i && i < this.spr_u201D_.size()) {
         this.spr_u201D_.remove(i);
      } else {
         throw new IllegalArgumentException(spretc.spr_u2156__u201C_/* $VF was: spr⅖“ */("3x\u0011x\u000e|\u0017|\u00119\rx\u000e|Y9\nw\u0007|\u001b"));
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u201D_.size();
   }

   @Override
   public void spr_u2103__u00AC_/* $VF was: spr℃¬ */(sprvq sprvq) {
      this.spr_u2031_ = sprvq;
   }

   public void spr_u2585__u2509_/* $VF was: spr▅┉ */(int i, sprvq sprvq) {
      sprvq.spr_u2103__u00AC_/* $VF was: spr℃¬ */(this);
      this.spr_u201D_.add(i, sprvq);
   }
}
