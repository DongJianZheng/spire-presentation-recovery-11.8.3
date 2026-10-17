package com.spire.presentation.packages;

public class sprvbka implements sprtca {
   private boolean spr_u201D_;
   private sprtca spr_u2031_;

   public sprvbka(sprtca sprtca, boolean i) {
      this.spr_u2031_ = sprtca;
      this.spr_u201D_ = (boolean)i;
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   @Override
   public Object next() {
      sprnyja sprnyja = spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(this.spr_u2031_.next(), sprnyja.class).spr_u215C__u2530_/* $VF was: spr⅜┰ */();
      return this.spr_u201D_ ? sprnyja.getKey() : sprnyja.getValue();
   }

   @Override
   public boolean hasNext() {
      return this.spr_u2031_.hasNext();
   }
}
