package com.spire.presentation.packages;

import java.util.Collections;
import java.util.Comparator;

@sprtea
public abstract class sprmhp extends spregp implements Cloneable {
   private sprwvn spr_u2031_ = new sprwvn();

   @Override
   public spregp spr_u2547__u2509_/* $VF was: spr╇┉ */() {
      sprmhp sprmhp = (sprmhp)this.spr_u201C__u2503_/* $VF was: spr“┃ */();
      sprwvn sprwvn = new sprwvn();

      int i;
      for (int j = i = 0; j < this.spr_u2031_.size(); j = i) {
         spregp spregp = (spregp)this.spr_u2031_.get(i);
         sprwvn.add(i++, spregp.spr_u2547__u2509_/* $VF was: spr╇┉ */());
      }

      sprmhp.spr_u2031_ = sprwvn;
      return sprmhp;
   }

   public void spr_u258E__u2520_/* $VF was: spr▎┠ */() {
      Collections.reverse(this.spr_u2031_);
   }

   public int spr_u253C__u2528_/* $VF was: spr┼┨ */(spregp spregp) {
      return spregp == null ? -1 : sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, spregp);
   }

   public spregp spr_u2534_/* $VF was: spr┴ */(int i) {
      return (spregp)this.spr_u2031_.get(i);
   }

   @Override
   public void spr_u3004__u2520_/* $VF was: spr〄┠ */(sprnjp sprnjp) {
      int i;
      for (int j = i = 0; j < this.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = i) {
         this.spr_u2534_/* $VF was: spr┴ */(i++).spr_u3004__u2520_/* $VF was: spr〄┠ */(sprnjp);
      }
   }

   public sprwvn spr_u21C7__u2018_/* $VF was: spr⇇‘ */() {
      return this.spr_u2031_;
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u2031_.size();
   }

   public void spr_u250B__u2528_/* $VF was: spr┋┨ */(Comparator comparator) {
      Collections.sort(this.spr_u2031_, comparator);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.remove(i);
   }

   @Override
   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }
}
