package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class sprsjh {
   private List<sprlfh> spr_u2031_;

   public sproeh spr_u2509__u232D_/* $VF was: spr┉⌭ */() {
      return new sproeh(this.spr_u2031_);
   }

   public sprsjh spr_u322D__u20DF__u232D_/* $VF was: spr㈭⃟⌭ */(List<sprlfh> list) {
      this.spr_u2031_ = list;
      return this;
   }

   public sprsjh spr_u2595__u232D_/* $VF was: spr▕⌭ */(sprlfh... asprlfh) {
      if (this.spr_u2031_ == null) {
         this.spr_u2031_ = new ArrayList<>();
      }

      this.spr_u2031_.addAll(Arrays.asList(asprlfh));
      return this;
   }
}
