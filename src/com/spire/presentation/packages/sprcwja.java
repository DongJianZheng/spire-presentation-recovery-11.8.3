package com.spire.presentation.packages;

public final class sprcwja implements sprtca, sprkq, Cloneable {
   private int spr_u2018_;
   private int spr_u2020_;
   private sprwvn spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private Object spr_u2031_;

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_ = null;
      this.spr_u2018_ = this.spr_u201D_ - 1;
   }

   @Override
   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprcwja recoveredValue1 = new com.spire.presentation.packages.sprcwja();
      com.spire.presentation.packages.sprcwja recoveredValue2 = recoveredValue1;
      java.lang.Object recoveredValue3 = this.spr_u2031_;
      recoveredValue2.spr_u2031_ = recoveredValue3;
      com.spire.presentation.packages.sprwvn recoveredValue4 = this.spr_u2026_;
      recoveredValue2.spr_u2026_ = recoveredValue4;
      int recoveredValue5 = this.spr_u2018_;
      recoveredValue2.spr_u2018_ = recoveredValue5;
      int recoveredValue6 = this.spr_u201D_;
      recoveredValue2.spr_u201D_ = recoveredValue6;
      int recoveredValue7 = this.spr_u203C_;
      recoveredValue2.spr_u203C_ = recoveredValue7;
      int recoveredValue8 = this.spr_u2020_;
      recoveredValue2.spr_u2020_ = recoveredValue8;
      return (java.lang.Object)(recoveredValue2);
   }

   

   @Override
   public Object next() {
      if (this.spr_u2018_ == this.spr_u201D_ - 1) {
         throw new IllegalStateException(
            sprtkh.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ",U\u001cV\fI\bO\u0006IIN\u0007N\u001aZ\u000bW\f\u001bAi\fH\fOIK\fU\rR\u0007\\E\u001b\u0006IIK\bH\u001d\u001b\fU\r\u001b\u0006]IZ\u001bI\bBG"
            )
         );
      } else {
         return this.spr_u2031_;
      }
   }

   

   @Override
   public boolean hasNext() {
      if (this.spr_u2026_.spr_u201D_/* $VF was: spr” */() != this.spr_u2020_) {
         throw new IllegalStateException(sprpjc.spr_u2156__u201C_/* $VF was: spr⅖“ */("4L\u000bQXM\u0019VXF\u0010D\u0016B\u001dAV"));
      } else {
         this.spr_u2018_++;
         if (this.spr_u2018_ - this.spr_u201D_ < this.spr_u203C_) {
            this.spr_u2031_ = this.spr_u2026_.spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u2018_);
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }


   public sprcwja(com.spire.presentation.packages.sprwvn arg0, int arg1, int arg2) {
      super();
      this.spr_u2026_ = arg0;
      this.spr_u201D_ = arg1;
      this.spr_u203C_ = arg2;
      int recoveredValue0 = ((com.spire.presentation.packages.sprcwja)(this)).spr_u201D_;
      int recoveredValue1 = (recoveredValue0 - 1);
      this.spr_u2018_ = recoveredValue1;
      this.spr_u2031_ = null;
      int recoveredValue2 = ((com.spire.presentation.packages.sprwvn)(arg0)).spr_u201D_();
      this.spr_u2020_ = recoveredValue2;
      return;
   }

   public sprcwja(com.spire.presentation.packages.sprwvn arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
      this((com.spire.presentation.packages.sprwvn)(arg0), (int)(0), (int)(recoveredValue0));
      return;
   }

   private sprcwja() {
      super();
      return;
   }
}
