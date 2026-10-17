package com.spire.presentation.packages;

import java.awt.RenderingHints.Key;
import java.util.Map;

public final class sprnufa extends Key {
   private String spr_u2031_;

   @Override
   public boolean isCompatibleValue(Object object) {
      if (this.intKey() != 1 || !(object instanceof Map) && !(object instanceof sprxdga)) {
         return this.intKey() == 1 && object instanceof sprdqfa ? true : this.intKey() == 3 && object instanceof Boolean;
      } else {
         return true;
      }
   }

   public sprnufa(int i, String s) {
      super(i);
      this.spr_u2031_ = s;
   }

   public String spr_u2517__u00A9_/* $VF was: spr┗© */() {
      return this.spr_u2031_;
   }
}
