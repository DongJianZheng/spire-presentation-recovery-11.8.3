package com.spire.presentation.packages;

public class sprbxja implements sprtca, spryra {
   private sprtca spr_u2031_;

   public sprbxja(sprtca sprtca) {
      this.spr_u2031_ = sprtca;
   }

   @Override
   public sprnyja spr_u2476__u2019_/* $VF was: spr⑶’ */() {
      return spresca.spr_u2517__u2158_/* $VF was: spr┗⅘ */(this.spr_u2031_.next(), sprnyja.class);
   }

   @Override
   public boolean hasNext() {
      return this.spr_u2031_.hasNext();
   }

   @Override
   public Object spr_u2447_/* $VF was: spr⑇ */() {
      return this.spr_u2476__u2019_/* $VF was: spr⑶’ */().getKey();
   }

   @Override
   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u2031_.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public Object spr_u2540_/* $VF was: spr╀ */() {
      return this.spr_u2476__u2019_/* $VF was: spr⑶’ */().getValue();
   }

   @Override
   public Object next() {
      return this.spr_u2031_.next();
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }
}
