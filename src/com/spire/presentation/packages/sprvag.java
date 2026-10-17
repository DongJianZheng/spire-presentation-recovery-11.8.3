package com.spire.presentation.packages;

import java.security.SecureRandom;

public class sprvag extends spruwf {
   private sprsil spr_u201D_;
   private sproh spr_u2031_;

   public spramk spr_u2154__u222F_/* $VF was: spr⅔∯ */(byte[] arg0) {
      this.spr_u203C_.spr_u2579__u2446_/* $VF was: spr╹⑆ */(this.spr_u2031_.spr_u00AC__u00AC_/* $VF was: spr¬¬ */(arg0));
      return this.spr_u203C_.spr_u2535__u2013_/* $VF was: spr┵– */();
   }

   public spruwf spr_u2476__u222F_/* $VF was: spr⑶∯ */(byte[] arg0) {
      this.spr_u203C_.spr_u2476__u222F_/* $VF was: spr⑶∯ */(arg0);
      return this;
   }

   public sprvag(sprih arg0, sprddm arg1, byte[] arg2, byte[] arg3, SecureRandom arg4) {
      super(arg1, arg2, arg3, arg4);
      if (arg0 instanceof sprwuf) {
         spredg var7 = new spredg();
         var7.spr_u253A_/* $VF was: spr┺ */(new sprjbg(arg4, (sprwuf)arg0));
         this.spr_u201D_ = var7.spr_u2503_/* $VF was: spr┃ */();
         this.spr_u2031_ = new sprwjg((sprneg)this.spr_u201D_.spr_u252B_/* $VF was: spr┫ */());
      } else if (arg0 instanceof sprvuf) {
         sprnbg var6;
         (var6 = new sprnbg()).spr_u253A_/* $VF was: spr┺ */(new sprnag(arg4, (sprvuf)arg0));
         this.spr_u201D_ = var6.spr_u2503_/* $VF was: spr┃ */();
         this.spr_u2031_ = new sprlcg((sprczf)this.spr_u201D_.spr_u252B_/* $VF was: spr┫ */());
      } else {
         throw new IllegalArgumentException(sprnjb.spr_u2156__u201C_/* $VF was: spr⅖“ */("(\u000e6\u000e2\u00173@\u0016%\u00100<\u0012<\r8\u00148\u0012."));
      }
   }

   public byte[] spr_u2155__u222F_/* $VF was: spr⅕∯ */() {
      return spruwf.spr_u2581__u222F_/* $VF was: spr▁∯ */(this.spr_u201D_.spr_u2155_/* $VF was: spr⅕ */());
   }
}
