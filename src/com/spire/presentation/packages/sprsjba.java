package com.spire.presentation.packages;

public class sprsjba implements sprvda {
   private spralq spr_u2031_;

   @Override
   public sprnjba spr_u2030__u00A7_/* $VF was: spr‰§ */(Object object, sprvz sprvz) {
      return this.spr_u2031_.containsKey(object) ? sprnjba.spr_u2026_ : sprnjba.spr_u201D_;
   }

   public sprsjba(sprww sprww) {
      this.spr_u2031_ = new spralq(sprww.size());
      sprtca a;
      sprtca sprtcax = a = sprww.iterator();

      while (sprtcax.hasNext()) {
         spralq spralq = this.spr_u2031_;
         Object object = a.next();
         sprtcax = a;
         spralq.put(object, a.next());
      }
   }
}
