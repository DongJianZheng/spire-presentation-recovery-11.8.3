package com.spire.presentation.packages;

import java.io.IOException;

public class spryop extends sprynp {
   public final int spr_u203C_;
   public final sprmrp spr_u201D_;
   public final sprxvp spr_u2031_;

   @Override
   public void spr_u2513__u2534_/* $VF was: spr┓┴ */() {
      try {
         this.spr_u2031_.spr_u224B__u2534_/* $VF was: spr≋┴ */(this.spr_u203C_, this.spr_u201D_);
      } catch (IOException ioexception) {
      }
   }

   public spryop(sprxvp sprxvp, String s, Object[] aobject, int i, sprmrp sprmrp) {
      super(s, aobject);
      this.spr_u2031_ = sprxvp;
      this.spr_u203C_ = i;
      this.spr_u201D_ = sprmrp;
   }
}
