package com.spire.presentation.packages;

public class sprwfda implements sprkja {
   private sprvrx<String> spr_u201D_ ;
   private sprvrx<String> spr_u2031_ ;

   @Override
   public String spr_u2557__u2018_/* $VF was: spr╗‘ */(int i) {
      return this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   @Override
   public String[] spr_u2551__u00AC_/* $VF was: spr║¬ */() {
      sprvrx sprvrx = this.spr_u2031_;
      String[] astring = new String[0];
      boolean flag = true;
      return (java.lang.String[])sprvrx.toArray(astring);
   }

   public void spr_u222D_/* $VF was: spr∭ */() {
      this.spr_u201D_.clear();
      this.spr_u2031_.clear();
   }

   @Override
   public boolean spr_u250A__u2013_/* $VF was: spr┊– */() {
      return this.spr_u201D_.size() == 0;
   }

   @Override
   public String spr_u253E__u2019_/* $VF was: spr┾’ */(int i) {
      return this.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
   }

   @Override
   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201D_.size();
   }

   @Override
   public String[] spr_u2542__u2019_/* $VF was: spr╂’ */() {
      sprvrx sprvrx = this.spr_u201D_;
      String[] astring = new String[0];
      boolean flag = true;
      return (java.lang.String[])sprvrx.toArray(astring);
   }

   @Override
   public String spr_u2502__u2019_/* $VF was: spr│’ */(String s) {
      int i;
      for (int j = i = 0; j < this.spr_u201D_.size(); j = ++i) {
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u201D_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i), s)) {
            return this.spr_u2031_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
         }
      }

      return null;
   }

   public void spr_u2533__u2444_/* $VF was: spr┳⑄ */(String s, String s1) {
      this.spr_u201D_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(s);
      this.spr_u2031_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(s1);
   }


   private sprwfda() {
      super();
      com.spire.presentation.packages.sprvrx recoveredValue1 = new com.spire.presentation.packages.sprvrx();
      this.spr_u201D_ = (com.spire.presentation.packages.sprvrx<java.lang.String>)(recoveredValue1);
      com.spire.presentation.packages.sprvrx recoveredValue3 = new com.spire.presentation.packages.sprvrx();
      this.spr_u2031_ = (com.spire.presentation.packages.sprvrx<java.lang.String>)(recoveredValue3);
      return;
   }

   public sprwfda(com.spire.presentation.packages.sprmnda arg0) {
      this();
      return;
   }
}
