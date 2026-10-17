package com.spire.presentation.packages;

public class sprcgka implements sprtca, sprkq, Cloneable {
   private static final int spr_u2020_ = -1;
   private int spr_u2026_;
   private static final int spr_u203C_ = -2;
   private int spr_u201D_;
   private sprjeka spr_u2031_;

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   @Override
   public void remove() {
      throw new sprrdia();
   }

   @Override
   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprcgka recoveredValue1 = new com.spire.presentation.packages.sprcgka();
      com.spire.presentation.packages.sprcgka recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprjeka recoveredValue3 = this.spr_u2031_;
      recoveredValue2.spr_u2031_ = recoveredValue3;
      int recoveredValue4 = this.spr_u2026_;
      recoveredValue2.spr_u2026_ = recoveredValue4;
      int recoveredValue5 = this.spr_u201D_;
      recoveredValue2.spr_u201D_ = recoveredValue5;
      return (java.lang.Object)(recoveredValue2);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   

   @Override
   public Object next() {
      if (this.spr_u2026_ == sprjeka.spr_u00AE__u2446__uFEFF__u2014_/* $VF was: spr®⑆﻿— */(this.spr_u2031_)
         && this.spr_u201D_ != -2
         && this.spr_u201D_ != -1
         && this.spr_u201D_ <= sprjeka.spr_u232B__u2446__uFEFF__u2014_/* $VF was: spr⌫⑆﻿— */(this.spr_u2031_)) {
         return sprjeka.spr_u2585__u2444__uFEFF__u2014_/* $VF was: spr▅⑄﻿— */(this.spr_u2031_)[this.spr_u201D_];
      } else {
         throw new spreica();
      }
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u2026_ != sprjeka.spr_u00AE__u2446__uFEFF__u2014_/* $VF was: spr®⑆﻿— */(this.spr_u2031_)) {
         throw new spreica();
      }

      this.spr_u201D_ = -2;
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u2026_ != sprjeka.spr_u00AE__u2446__uFEFF__u2014_/* $VF was: spr®⑆﻿— */(this.spr_u2031_)) {
         throw new spreica();
      }

      switch (this.spr_u201D_) {
         case -2:

            this.spr_u201D_ = sprjeka.spr_u2023__u2446__uFEFF__u2014_/* $VF was: spr‣⑆﻿— */(this.spr_u2031_);
            return this.spr_u201D_ != -1;
         case -1:
            return false;
         default:
            this.spr_u201D_--;
            return this.spr_u201D_ != -1;
      }
   }


   public sprcgka(com.spire.presentation.packages.sprjeka arg0) {
      super();
      this.spr_u2031_ = arg0;
      int recoveredValue0 = com.spire.presentation.packages.sprjeka.spr_u00AE__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprjeka)(arg0));
      this.spr_u2026_ = recoveredValue0;
      this.spr_u201D_ = -2;
      return;
   }

   private sprcgka() {
      super();
      return;
   }
}
