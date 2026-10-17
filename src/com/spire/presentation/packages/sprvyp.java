package com.spire.presentation.packages;

public final class sprvyp implements sprvaa {
   private final Class<?> spr_u2020_;
   private final sprwiq<?> spr_u2026_;
   private final boolean spr_u203C_;
   private final sprpja<?> spr_u201D_;
   private final sprnja<?> spr_u2031_;

   public sprvyp(Object object, sprwiq<?> sprwiq, boolean i, Class<?> oclass) {
      this.spr_u201D_ = object instanceof sprpja ? (sprpja)object : null;
      this.spr_u2031_ = object instanceof sprnja ? (sprnja)object : null;
      sprthq.spr_u232B__u2530_/* $VF was: spr⌫┰ */(this.spr_u201D_ != null || this.spr_u2031_ != null);
      this.spr_u2026_ = sprwiq;
      this.spr_u203C_ = (boolean)i;
      this.spr_u2020_ = oclass;
   }

   @Override
   public <T> sprhfq<T> spr_u2327__u00AE_/* $VF was: spr⌧® */(sprxdq sprxdq, sprwiq<T> sprwiq) {
      boolean flag = this.spr_u2026_ != null
         ? this.spr_u2026_.equals(sprwiq) || this.spr_u203C_ && this.spr_u2026_.spr_u2583_/* $VF was: spr▃ */() == sprwiq.spr_u253B__u2530_/* $VF was: spr┻┰ */()
         : this.spr_u2020_.isAssignableFrom(sprwiq.spr_u253B__u2530_/* $VF was: spr┻┰ */());
      return flag ? new sprmhq<>((sprpja<T>)this.spr_u201D_, (sprnja<T>)this.spr_u2031_, sprxdq, sprwiq, this) : null;
   }
}
