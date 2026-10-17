package com.spire.presentation.packages;

import java.security.spec.AlgorithmParameterSpec;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class sprpzh implements AlgorithmParameterSpec {
   private final List<String> spr_u201D_;
   private final List<AlgorithmParameterSpec> spr_u2031_;

   public sprpzh(sprkci sprkci) {
      this.spr_u201D_ = Collections.unmodifiableList(new ArrayList<>(sprkci.spr_u2589__u233E_/* $VF was: spr▉⌾ */(sprkci)));
      this.spr_u2031_ = Collections.unmodifiableList(new ArrayList<>(sprkci.spr_u251E__u233E_/* $VF was: spr┞⌾ */(sprkci)));
   }

   public List<AlgorithmParameterSpec> spr_u2530__u233E_/* $VF was: spr┰⌾ */() {
      return this.spr_u2031_;
   }

   public List<String> spr_u2588__u233C_/* $VF was: spr█⌼ */() {
      return this.spr_u201D_;
   }
}
