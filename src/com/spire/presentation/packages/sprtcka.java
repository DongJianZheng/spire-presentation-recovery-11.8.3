package com.spire.presentation.packages;

@sprrsa
public class sprtcka implements sproq<String>, sprww<String> {
   private sprwvn spr_u2031_ = new sprwvn();

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public int spr_u2501__u2504_/* $VF was: spr━┄ */(String s) {
      return this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(s);
   }

   public void spr_u251A__u2444__uFEFF__u2014_/* $VF was: spr┚⑄﻿— */(String[] astring, int i) {
      this.copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(astring), i);
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public boolean spr_u2440__u2516_/* $VF was: spr⑀┖ */(String s) {
      return this.spr_u2031_.contains(s);
   }

   public int spr_u2586__u2521_/* $VF was: spr▆┡ */(String s) {
      return this.spr_u2031_.indexOf(s);
   }

   public String spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return (String)this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      if (this.spr_u2031_.size() != 0) {
         this.spr_u2031_.copyTo(sprvvja, i);
      }
   }

   public boolean spr_u232B__u00A9_/* $VF was: spr⌫© */() {
      return false;
   }

   public void spr_u25A5__u2521_/* $VF was: spr▥┡ */(String[] astring) {
      if (astring == null) {
         throw new sprkyja("value");
      }

      this.spr_u2031_.spr_u233A__u2510_/* $VF was: spr⌺┐ */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(astring));
   }

   public void spr_u2242__u2446__uFEFF__u2014_/* $VF was: spr≂⑆﻿— */(int i, String s) {
      this.spr_u2031_.spr_u2500__u00AC_/* $VF was: spr─¬ */(i, s);
   }

   public void spr_u233B__u00A9_/* $VF was: spr⌻© */(int i) {
      this.spr_u2031_.removeAt(i);
   }

   public void spr_u2440__u2444__uFEFF__u2014_/* $VF was: spr⑀⑄﻿— */(int i, String s) {
      this.spr_u2031_.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, s);
   }

   @Override
   public int size() {
      return this.spr_u2031_.size();
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u2031_.clear();
   }

   public void spr_u2587__u2503_/* $VF was: spr▇┃ */(String s) {
      this.spr_u2031_.spr_u2527__u00AC_/* $VF was: spr┧¬ */(s);
   }
}
