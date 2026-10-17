package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class sprhnh {
   private final List<sprwdh> spr_u2031_ = new ArrayList<>();

   public sprhnh spr_u2046__u232D_/* $VF was: spr⁆⌭ */(List<sprwdh> list) {
      this.spr_u2031_.addAll(list);
      return this;
   }

   public sprhnh spr_u2507__u232E_/* $VF was: spr┇⌮ */(sprwdh... asprwdh) {
      this.spr_u2031_.addAll(Arrays.asList(asprwdh));
      return this;
   }

   public sprzch spr_u21C6__u232E_/* $VF was: spr⇆⌮ */() {
      return new sprzch(this.spr_u2031_);
   }
}
