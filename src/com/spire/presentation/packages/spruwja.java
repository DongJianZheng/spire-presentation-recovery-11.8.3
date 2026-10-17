package com.spire.presentation.packages;

public final class spruwja implements sprtca, sprkq, Cloneable {
   private int spr_u2026_;
   private sprtca spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   @Override
   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.spruwja recoveredValue1 = new com.spire.presentation.packages.spruwja();
      com.spire.presentation.packages.spruwja recoveredValue2 = recoveredValue1;
      int recoveredValue3 = this.spr_u2026_;
      recoveredValue2.spr_u2026_ = recoveredValue3;
      int recoveredValue4 = this.spr_u2031_;
      recoveredValue2.spr_u2031_ = recoveredValue4;
      int recoveredValue5 = this.spr_u201D_;
      recoveredValue2.spr_u201D_ = recoveredValue5;
      com.spire.presentation.packages.sprtca recoveredValue6 = this.spr_u203C_;
      recoveredValue2.spr_u203C_ = recoveredValue6;
      return (java.lang.Object)(recoveredValue2);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u2031_ >= this.spr_u201D_) {
         return false;
      }

      this.spr_u2031_++;
      return this.spr_u203C_.hasNext();
   }

   

   @Override
   public Object next() {
      return this.spr_u203C_.next();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      int j = this.spr_u2031_ = 0;
      this.spr_u203C_.spr_u2504_/* $VF was: spr┄ */();

      for (int i = j; j < this.spr_u2026_; j = i) {
         i++;
         this.spr_u203C_.hasNext();
      }
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }


   public spruwja(com.spire.presentation.packages.sprtca arg0, int arg1, int arg2) {
      super();
      this.spr_u2031_ = 0;
      this.spr_u2026_ = arg1;
      this.spr_u201D_ = arg2;
      this.spr_u203C_ = arg0;
      ((com.spire.presentation.packages.spruwja)(this)).spr_u2504_();
      return;
   }

   private spruwja() {
      super();
      return;
   }
}
