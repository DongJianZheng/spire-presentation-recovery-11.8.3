package com.spire.presentation.packages;

import java.security.PublicKey;
import java.security.Signature;

public class sprjza implements sprja {
   public final sprncb spr_u201D_;
   public final java.security.PublicKey spr_u2031_;

   @Override
   public sprcyd spr_u2514_/* $VF was: spr└ */() {
      return null;
   }

   @Override
   public sprga spr_u2446_/* $VF was: spr⑆ */(sprije sprije) throws sprfya {
      sprqxa sprqxa = sprncb.spr_u2023__u203B_/* $VF was: spr‣※ */(this.spr_u201D_, sprije, this.spr_u2031_);
      Signature signature;
      return (signature = sprncb.spr_u258B__u2042_/* $VF was: spr▋⁂ */(this.spr_u201D_, sprije, this.spr_u2031_)) != null
         ? new spraab(this.spr_u201D_, sprije, sprqxa, signature)
         : new sprxya(this.spr_u201D_, sprije, sprqxa);
   }

   @Override
   public boolean spr_u251E_/* $VF was: spr┞ */() {
      return false;
   }

   public sprjza(sprncb sprncb, PublicKey publickey) {
      this.spr_u201D_ = sprncb;
      this.spr_u2031_ = publickey;
   }
}
