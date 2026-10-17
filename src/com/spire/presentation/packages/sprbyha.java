package com.spire.presentation.packages;

public abstract class sprbyha extends sprekha implements Cloneable {
   public sprbyha(sprmsha ignored) {
      this();
   }

   private sprbyha() {
      super(null);
   }

   public sprbyha spr_u2122__u2042_/* $VF was: spr™⁂ */() {
      try {
         return (sprbyha)super.clone();
      } catch (CloneNotSupportedException clonenotsupportedexception) {
         throw new AssertionError(clonenotsupportedexception);
      }
   }

   public java.lang.Object clone() throws java.lang.CloneNotSupportedException {
      com.spire.presentation.packages.sprbyha recoveredValue0 = ((com.spire.presentation.packages.sprbyha)(this)).spr_u2122__u2042_();
      return (java.lang.Object)(recoveredValue0);
   }

}
