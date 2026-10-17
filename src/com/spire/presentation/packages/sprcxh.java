package com.spire.presentation.packages;

public final class sprcxh implements sprpk {
   public final byte spr_u201D_;
   public final sprdrh spr_u2031_;

   public sprcxh(sprdrh sprdrh, byte i) {
      this.spr_u2031_ = sprdrh;
      this.spr_u201D_ = (byte)i;
   }

   @Override
   public sprzi spr_u2521__u2013_/* $VF was: spr┡– */(sprzi sprzi) {
      if (sprzi instanceof sprnph) {
         return sprzi;
      }

      sprnph sprnph = new sprnph();
      sprnph.spr_u2510__u233C_/* $VF was: spr┐⌼ */(spravh.spr_u00B6__u233C_/* $VF was: spr¶⌼ */(this.spr_u2031_, this.spr_u201D_));
      return sprnph;
   }
}
