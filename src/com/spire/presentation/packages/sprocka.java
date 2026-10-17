package com.spire.presentation.packages;

public final class sprocka implements sprtca, sprkq, Cloneable {
   private sprwvn spr_u2020_;
   private int spr_u2026_;
   private Object spr_u203C_;
   private int spr_u201D_;
   public static Object spr_u2031_ = new Object();

   @Override
   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprocka recoveredValue1 = new com.spire.presentation.packages.sprocka();
      com.spire.presentation.packages.sprocka recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprwvn recoveredValue3 = this.spr_u2020_;
      recoveredValue2.spr_u2020_ = recoveredValue3;
      java.lang.Object recoveredValue4 = this.spr_u203C_;
      recoveredValue2.spr_u203C_ = recoveredValue4;
      int recoveredValue5 = this.spr_u2026_;
      recoveredValue2.spr_u2026_ = recoveredValue5;
      int recoveredValue6 = this.spr_u201D_;
      recoveredValue2.spr_u201D_ = recoveredValue6;
      return (java.lang.Object)(recoveredValue2);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u201C__u2503_/* $VF was: spr“┃ */();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      if (this.spr_u201D_ != this.spr_u2020_.spr_u201D_/* $VF was: spr” */()) {
         throw new IllegalStateException(sprxyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("|JCW\u0010KQP\u0010@XB^DUG\u001e"));
      }

      this.spr_u203C_ = spr_u2031_;
      this.spr_u2026_ = -1;
   }

   @Override
   public boolean hasNext() {
      if (this.spr_u201D_ != this.spr_u2020_.spr_u201D_/* $VF was: spr” */()) {
         throw new IllegalStateException(spryxaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("q,N1\u001d-\\6\u001d&U$S\"X!\u0013"));
      } else if (++this.spr_u2026_ < this.spr_u2020_.size()) {
         this.spr_u203C_ = this.spr_u2020_.spr_u232C__u00A9_/* $VF was: spr⌬© */(this.spr_u2026_);
         return true;
      } else {
         this.spr_u203C_ = spr_u2031_;
         return false;
      }
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }

   @Override
   public Object next() {
      if (this.spr_u203C_ == spr_u2031_) {
         if (this.spr_u2026_ == -1) {
            throw new IllegalStateException(sprxyy.spr_u2156__u201C_/* $VF was: spr⅖“ */("f^V]FBBDLB\u0003^LD\u0003CWQQDFT"));
         } else {
            throw new IllegalStateException(spryxaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000S0P O$I*OeX+Y Y"));
         }
      } else {
         return this.spr_u203C_;
      }
   }

   

   public Object spr_u201C__u2503_/* $VF was: spr“┃ */() {
      try {
         return this.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new IllegalStateException(clonenotsupportedexception);
      }
   }


   public sprocka(com.spire.presentation.packages.sprwvn arg0) {
      super();
      this.spr_u2020_ = arg0;
      this.spr_u2026_ = -1;
      int recoveredValue0 = ((com.spire.presentation.packages.sprwvn)(arg0)).spr_u201D_();
      this.spr_u201D_ = recoveredValue0;
      java.lang.Object recoveredValue1 = com.spire.presentation.packages.sprocka.spr_u2031_;
      this.spr_u203C_ = recoveredValue1;
      return;
   }

   private sprocka() {
      super();
      return;
   }
}
