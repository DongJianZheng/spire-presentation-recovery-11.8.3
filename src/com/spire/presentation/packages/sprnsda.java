package com.spire.presentation.packages;

public abstract class sprnsda extends sprgrda {
   public sprnsda(sprvkja sprvkja, sprehea sprehea, sprbnja sprbnja) {
      super(sprvkja, sprehea, sprbnja);
   }

   @Override
   public int spr_u2533__u2121_/* $VF was: spr┳℡ */(sprdrda sprdrda) {
      byte b0 = sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */();
      return (sprdrda.spr_u3020__u2122_/* $VF was: spr〠™ */() & 0xFF) << 8 | b0 & 0xFF;
   }

   @Override
   public spriaa spr_u00AC__u2121_/* $VF was: spr¬℡ */() {
      return new sprifea(this);
   }
}
