package com.spire.presentation.packages;

public class sprtwja<T> implements sprmba<T> {
   public sprtca spr_u201D_;
   public final com.spire.presentation.packages.sprmaka spr_u2031_;


      private sprtwja(com.spire.presentation.packages.sprmaka arg0) {
      this.spr_u2031_ = arg0;
      super();
      com.spire.presentation.packages.sprmaka recoveredValue0 = ((com.spire.presentation.packages.sprtwja)(this)).spr_u2031_;
      com.spire.presentation.packages.sprvvja recoveredValue1 = com.spire.presentation.packages.sprmaka.spr_u2519__u2449__uFEFF__u2014_((com.spire.presentation.packages.sprmaka)(recoveredValue0));
      com.spire.presentation.packages.sprtca recoveredValue2 = ((com.spire.presentation.packages.sprvvja)(recoveredValue1)).iterator();
      this.spr_u201D_ = recoveredValue2;
      return;
   }


      public sprtwja(com.spire.presentation.packages.sprmaka arg0, com.spire.presentation.packages.sprkeka arg1) {
      this((com.spire.presentation.packages.sprmaka)(arg0));
      return;
   }


   @Override
   public T next() {
      return (T)this.spr_u201D_.next();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u201D_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public boolean hasNext() {
      return this.spr_u201D_.hasNext();
   }

   @Override
   public void dispose() {
   }

   @Override
   public void remove() {
      this.spr_u201D_.remove();
   }
}
