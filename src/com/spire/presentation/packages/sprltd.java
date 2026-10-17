package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collection;

public class sprltd implements spro {
   private Collection spr_u2031_;

   public sprltd(Collection collection) {
      this.spr_u2031_ = new ArrayList(collection);
   }

   @Override
   public Collection spr_u2019_/* $VF was: spr’ */(sprb sprb) {
      if (sprb == null) {
         return new ArrayList(this.spr_u2031_);
      }

      ArrayList arraylist = new ArrayList();

      for (Object object : this.spr_u2031_) {
         if (sprb.spr_u2021_/* $VF was: spr‡ */(object)) {
            arraylist.add(object);
         }
      }

      return arraylist;
   }
}
