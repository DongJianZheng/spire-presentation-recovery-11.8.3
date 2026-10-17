package com.spire.presentation.packages;

public class sprfgka implements sprww, sproq {
   private String[] spr_u2031_;

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public int spr_u2518__uFEFF__u2014_/* $VF was: spr┘﻿— */(String s) {
      String[] astring1 = new String[this.size() + 1];
      boolean flag = true;
      String[] astring = astring1;
      this.copyTo(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(astring), 0);
      astring1[this.size()] = s;
      this.spr_u2031_ = astring1;
      return this.size();
   }

   public void spr_u251A__u2444__uFEFF__u2014_/* $VF was: spr┚⑄﻿— */(String[] astring, int i) {
      sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_), i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(astring), 0, this.spr_u2031_.length);
   }

   public sprfgka(String[] astring) {
      this.spr_u2031_ = astring;
   }

   @Override
   public sprtca iterator() {
      return sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_).iterator();
   }

   @Override
   public int size() {
      return this.spr_u2031_.length;
   }

   @Override
   public void copyTo(sprvvja sprvvja, int i) {
      sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u2031_).copyTo(sprvvja, i);
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public String spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      return this.spr_u2031_[i];
   }
}
