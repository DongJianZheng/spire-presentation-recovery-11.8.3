package com.spire.presentation.packages;

@sprrsa
public class sprcdka implements sprtca, sprkq, Cloneable {
   private sprpgka spr_u2026_;
   private boolean spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   @Override
   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprcdka recoveredValue1 = new com.spire.presentation.packages.sprcdka();
      com.spire.presentation.packages.sprcdka recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprpgka recoveredValue3 = this.spr_u2026_;
      recoveredValue2.spr_u2026_ = recoveredValue3;
      boolean recoveredValue4 = this.spr_u203C_;
      recoveredValue2.spr_u203C_ = recoveredValue4;
      int recoveredValue5 = this.spr_u2031_;
      recoveredValue2.spr_u2031_ = recoveredValue5;
      int recoveredValue6 = this.spr_u201D_;
      recoveredValue2.spr_u201D_ = recoveredValue6;
      return (java.lang.Object)(recoveredValue2);
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   @Override
   public boolean hasNext() {
      this.spr_u2328__u2447__uFEFF__u2014_/* $VF was: spr⌨⑇﻿— */();
      if (this.spr_u2031_ < this.spr_u2026_.size() - 1) {
         this.spr_u203C_ = this.spr_u2026_.spr_u232C__u00A9_/* $VF was: spr⌬© */(++this.spr_u2031_);
         return true;
      } else {
         this.spr_u2031_ = this.spr_u2026_.size();
         return false;
      }
   }

   @Override
   public Object next() {
      if (this.spr_u2031_ == -1) {
         throw new spreica(sprkkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("i-Y.\f-C7\f0X\"^7I'"));
      } else if (this.spr_u2031_ >= this.spr_u2026_.size()) {
         throw new spreica(sprtck.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012z\"ywQ9p2p"));
      } else {
         return this.spr_u203C_;
      }
   }

   @Override
   public void remove() {
      throw new sprrdia();
   }

   

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2328__u2447__uFEFF__u2014_/* $VF was: spr⌨⑇﻿— */();
      this.spr_u2031_ = -1;
   }

   private void spr_u2328__u2447__uFEFF__u2014_() {
      int recoveredValue0 = this.spr_u201D_;
      com.spire.presentation.packages.sprpgka recoveredValue1 = this.spr_u2026_;
      int recoveredValue2 = com.spire.presentation.packages.sprpgka.spr_u253B__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprpgka)(recoveredValue1));
      if (recoveredValue0 == recoveredValue2) {
         return;
      } else {
         com.spire.presentation.packages.spreica recoveredValue4 = new com.spire.presentation.packages.spreica();
         throw recoveredValue4;
      }
   }


   private sprcdka() {
      super();
      return;
   }

   public sprcdka(com.spire.presentation.packages.sprpgka arg0) {
      super();
      this.spr_u2031_ = -1;
      this.spr_u2026_ = arg0;
      int recoveredValue0 = com.spire.presentation.packages.sprpgka.spr_u253B__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprpgka)(arg0));
      this.spr_u201D_ = recoveredValue0;
      return;
   }
}
