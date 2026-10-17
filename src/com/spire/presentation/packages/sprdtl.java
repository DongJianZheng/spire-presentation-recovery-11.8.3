package com.spire.presentation.packages;

import java.security.Provider;
import java.security.SecureRandom;

public class sprdtl {
   private static final sprni spr_u2020_ = sprlgg.spr_u201D_;
   private SecureRandom spr_u2026_;
   private sprpvl spr_u203C_ = new sprpvl(new sprrul());
   private final sprlem spr_u201D_;
   private final int spr_u2031_;

   public sprmh spr_u2535__u2013_/* $VF was: spr┵– */() throws sprcsl {
      return new sprfyl(this, this.spr_u201D_, this.spr_u2031_, this.spr_u2026_);
   }

   public sprdtl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u203C_ = new sprpvl(new sprxil(s));
      return this;
   }

   public sprdtl(sprlem sprlem) {
      this(sprlem, -1);
   }

   public sprdtl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u203C_ = new sprpvl(new sprkhi(provider));
      return this;
   }

   public sprdtl(sprlem sprlem, int i) {
      this.spr_u201D_ = sprlem;
      this.spr_u2031_ = i;
   }

   public sprdtl spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u2026_ = securerandom;
      return this;
   }


   public static sprni spr_u2587__uFE3B_() {
      return spr_u2020_;
   }

   public static sprpvl spr_u2476__u2476_(sprdtl arg0) {
      return arg0.spr_u203C_;
   }
}
