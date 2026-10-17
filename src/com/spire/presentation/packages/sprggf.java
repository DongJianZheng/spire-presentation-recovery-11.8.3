package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;

public abstract class sprggf implements spren {
   private Map<sprtgf, byte[]> spr_u2031_ = new HashMap<>();

   public abstract byte[] spr_u2523__u222C_/* $VF was: spr┣∬ */(sprjj sprjj, byte[] abyte);

   @Override
   public byte[] spr_u2046__uFEFF__u2014_/* $VF was: spr⁆﻿— */(sprjj sprjj, byte[] abyte) {
      sprtgf sprtgf = new sprtgf(sprjj.spr_u250C_/* $VF was: spr┌ */(), abyte, null);
      if (this.spr_u2031_.containsKey(sprtgf)) {
         return this.spr_u2031_.get(sprtgf);
      }

      byte[] abyte1 = this.spr_u2523__u222C_/* $VF was: spr┣∬ */(sprjj, abyte);
      this.spr_u2031_.put(sprtgf, abyte1);
      return abyte1;
   }
}
