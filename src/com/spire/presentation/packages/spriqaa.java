package com.spire.presentation.packages;

public class spriqaa implements sprtca {
   private sprtca spr_u203C_;
   private sprwyaa spr_u201D_;
   private Object spr_u2031_;

   @Override
   public boolean hasNext() {
      while (this.spr_u203C_.hasNext()) {
         if (this.spr_u201D_.spr_u2532__u201C_/* $VF was: spr┲“ */(this.spr_u203C_.next(), this.spr_u2031_)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
   }

   @Override
   public Object next() {
      return this.spr_u203C_.next();
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   public spriqaa(sprtca sprtca, sprwyaa sprwyaa, Object object) {
      this.spr_u203C_ = sprtca;
      this.spr_u201D_ = sprwyaa;
      this.spr_u2031_ = object;
   }
}
