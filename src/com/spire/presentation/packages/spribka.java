package com.spire.presentation.packages;

public class spribka implements sprtca {
   private boolean spr_u201D_;
   private spryra spr_u2031_;

   @Override
   public Object next() {
      return this.spr_u201D_ ? this.spr_u2031_.spr_u2447_/* $VF was: spr⑇ */() : this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */();
   }

   @Override
   public boolean hasNext() {
      return this.spr_u2031_.hasNext();
   }

   @Override
   public void remove() {
      throw new sprmmia();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   public spribka(spryra spryra, boolean i) {
      this.spr_u2031_ = spryra;
      this.spr_u201D_ = (boolean)i;
   }
}
