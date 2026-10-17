package com.spire.presentation.packages;

import java.util.Comparator;

public final class sprbxaa implements Comparator {
   private Comparator spr_u203C_;
   public static sprbxaa spr_u201D_ = new sprbxaa(sprhzja.spr_u203C_);
   public static sprbxaa spr_u2031_ = new sprbxaa(sprhzja.spr_u2031_);

   @Override
   public int compare(Object object, Object object1) {
      sprnyja sprnyja = (sprnyja)object;
      sprnyja sprnyjax = (sprnyja)object1;
      return this.spr_u203C_.compare(sprnyja.getKey(), sprnyjax.getKey());
   }

   private sprbxaa(java.util.Comparator arg0) {
      super();
      this.spr_u203C_ = arg0;
   }
}
