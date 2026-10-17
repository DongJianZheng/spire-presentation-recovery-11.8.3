package com.spire.presentation.packages;

public class spruxja implements sprasa {
   private int spr_u2020_;
   private int spr_u2026_;
   private final sprvvja spr_u203C_;
   private int spr_u201D_;
   private boolean spr_u2031_;

   @Override
   public void spr_u322E__u20DE__u2019_/* $VF was: spr㈮⃞’ */(Object object) {
      this.spr_u2557__uFE3C__uFEFF__u2014_/* $VF was: spr╗︼﻿— */();
      this.spr_u203C_.spr_u253A__u2449__uFEFF__u2014_/* $VF was: spr┺⑉﻿— */(object, this.spr_u201D_);
   }

   @Override
   public Object next() {
      this.spr_u2557__uFE3C__uFEFF__u2014_/* $VF was: spr╗︼﻿— */();
      return this.spr_u203C_.spr_u2440__u2449__uFEFF__u2014_/* $VF was: spr⑀⑉﻿— */(this.spr_u201D_);
   }

   @Override
   public void remove() {
      throw new sprmmia(spriqy.spr_u2156__u201C_/* $VF was: spr⅖“ */("*B\u0005A\fN\u001dD\u0006CIZ\b^IB\u000f\r\b\r\u000fD\u0011H\r\r\u001aD\u0013HG"));
   }

   @Override
   public Object clone() throws CloneNotSupportedException {
      return new spruxja(this);
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u2031_) {
         return false;
      }

      this.spr_u201C__u233A__uFEFF__u2014_/* $VF was: spr“⌺﻿— */();
      return !this.spr_u2031_;
   }

   private void spr_u2557__uFE3C__uFEFF__u2014_() {
      if (this.spr_u201D_ < this.spr_u2026_) {
         throw new spreica(sprkyp.spr_u2156__u201C_("1\u0018\u0001\u001b\u0011\u0004\u0015\u0002\u001d\u0019\u001aV\u001c\u0017\u0007V\u001a\u0019\u0000V\u0007\u0002\u0015\u0004\u0000\u0013\u0010X"));
      }
      if (this.spr_u2031_) {
         throw new spreica(spriqy.spr_u2156__u201C_(",C\u001c@\f_\bY\u0000B\u0007\r\u0001L\u001a\r\bA\u001bH\bI\u0010\r\fC\rH\r"));
      }
   }

   private void spr_u201C__u233A__uFEFF__u2014_() {
      ++this.spr_u201D_;
      this.spr_u2031_ = this.spr_u201D_ > this.spr_u2020_;
   }

   private spruxja(spruxja other) {
      this.spr_u203C_ = other.spr_u203C_;
      this.spr_u2026_ = other.spr_u2026_;
      this.spr_u201D_ = other.spr_u201D_;
      this.spr_u2020_ = other.spr_u2020_;
      this.spr_u2031_ = other.spr_u2031_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_ = this.spr_u2026_ - 1;
      this.spr_u2031_ = this.spr_u2026_ > this.spr_u2020_;
   }

   public spruxja(sprvvja sprvvja, int i, int j) {
      this.spr_u203C_ = sprvvja;
      this.spr_u2026_ = i;
      this.spr_u2020_ = i + j - 1;
      this.spr_u2504_/* $VF was: spr┄ */();
   }
}
