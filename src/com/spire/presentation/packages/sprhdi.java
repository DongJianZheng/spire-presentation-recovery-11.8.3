package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;

public final class sprhdi {
   private sprddm spr_u2020_;
   private final String spr_u2026_;
   private final int spr_u203C_;
   private AlgorithmParameterSpec spr_u201D_;
   private byte[] spr_u2031_;

   public sprvei spr_u2535__u2013_/* $VF was: spr┵– */() {
      return new sprvei(this.spr_u2026_, this.spr_u203C_, this.spr_u201D_, this.spr_u2020_, this.spr_u2031_);
   }

   public sprhdi(String s, int i) {
      this(s, i, null);
   }

   public sprhdi spr_u257A__u233E_/* $VF was: spr╺⌾ */(AlgorithmParameterSpec algorithmparameterspec) {
      this.spr_u201D_ = algorithmparameterspec;
      return this;
   }

   public sprhdi(String s, int i, byte[] abyte) {
      this.spr_u2026_ = s;
      this.spr_u203C_ = i;
      this.spr_u2020_ = new sprddm(sprbr.spr_u250A_, new sprddm(sprwr.spr_u233B_));
      byte[] abyte1;
      if (abyte == null) {
         abyte1 = new byte[0];
         boolean flag = true;
      } else {
         abyte1 = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
      }

      this.spr_u2031_ = abyte1;
   }

   public sprhdi spr_u258A__u233E_/* $VF was: spr▊⌾ */(sprddm sprddm) {
      this.spr_u2020_ = sprddm;
      return this;
   }
}
