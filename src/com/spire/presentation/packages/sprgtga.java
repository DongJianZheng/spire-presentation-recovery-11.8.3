package com.spire.presentation.packages;

public final class sprgtga implements sprmba<Object> {
   public sprxxga spr_u203C_;
   public int spr_u201D_;
   public Object spr_u2031_;

   @Override
   public void dispose() {
      this.spr_u201D_ = -1;
   }

   @Override
   public boolean hasNext() {
      long i = this.spr_u201D_;
      this.spr_u201D_ = -1;
      switch ((int)i) {
         case 0:
         case 1:

            if (this.spr_u203C_.spr_u258A__u00AC_/* $VF was: spr▊¬ */()) {
               this.spr_u2031_ = this.spr_u203C_.spr_u2102__u2511_/* $VF was: sprℂ┑ */();
               this.spr_u201D_ = 1;
               return true;
            } else {
               this.spr_u201D_ = -1;
            }
         default:
            return false;
      }
   }

   @Override
   public Object next() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      throw new sprmmia();
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }

   private sprgtga() {
      super();
   }

   public sprgtga(com.spire.presentation.packages.sprjdha arg0) {
      this();
   }
}
