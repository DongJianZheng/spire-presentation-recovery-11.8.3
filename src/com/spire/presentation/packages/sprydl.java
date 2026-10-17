package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.Provider;
import java.security.SecureRandom;

public class sprydl {
   private final int spr_u2020_;
   private sprdul spr_u2026_ = new sprdul(new sprjrl());
   private final sprlem spr_u203C_;
   private AlgorithmParameters spr_u201D_;
   private SecureRandom spr_u2031_;

   public sprydl spr_u3180__u2042_/* $VF was: sprㆀ⁂ */(Provider provider) {
      this.spr_u2026_ = new sprdul(new sprdhl(provider));
      return this;
   }

   public sprydl(sprlem sprlem) {
      this(sprlem, -1);
   }

   public sprydl spr_u253B__u2042_/* $VF was: spr┻⁂ */(String s) {
      this.spr_u2026_ = new sprdul(new sprpfl(s));
      return this;
   }

   public sprydl spr_u215C__u244A_/* $VF was: spr⅜⑊ */(AlgorithmParameters algorithmparameters) {
      this.spr_u201D_ = algorithmparameters;
      return this;
   }

   public sprsf spr_u2535__u2013_/* $VF was: spr┵– */() throws sprlyl {
      return new sprqhl(this, this.spr_u203C_, this.spr_u2020_, this.spr_u201D_, this.spr_u2031_);
   }

   public sprydl(sprlem sprlem, int i) {
      this.spr_u203C_ = sprlem;
      this.spr_u2020_ = i;
   }

   public sprydl spr_u2159__u2042_/* $VF was: spr⅙⁂ */(SecureRandom securerandom) {
      this.spr_u2031_ = securerandom;
      return this;
   }

   public static sprdul spr_u2578__u246B_(sprydl arg0) {
      return arg0.spr_u2026_;
   }
}
