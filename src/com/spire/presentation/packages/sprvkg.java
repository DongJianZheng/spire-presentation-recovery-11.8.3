package com.spire.presentation.packages;

import java.io.OutputStream;

public class sprvkg implements sprmh {
   public final sprqig spr_u203C_;
   public final sprqrm spr_u201D_;
   public final char[] spr_u2031_;

   @Override
   public OutputStream spr_u2440_/* $VF was: spr⑀ */(OutputStream outputstream) {
      return new sprxvk(outputstream, sprqig.spr_u2157__u2327_/* $VF was: spr⅗⌧ */(this.spr_u203C_));
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return new sprddm(sprqig.spr_u2580__u2327_/* $VF was: spr▀⌧ */(this.spr_u203C_), this.spr_u201D_);
   }

   public sprvkg(sprqig sprqig, sprqrm sprqrm, char[] achar) {
      this.spr_u203C_ = sprqig;
      this.spr_u201D_ = sprqrm;
      this.spr_u2031_ = achar;
   }

   @Override
   public sprnfg spr_u2447_/* $VF was: spr⑇ */() {
      return new sprnfg(new sprddm(sprqig.spr_u2580__u2327_/* $VF was: spr▀⌧ */(this.spr_u203C_), this.spr_u201D_), sprbvk.spr_u2042__u2030_/* $VF was: spr⁂‰ */(this.spr_u2031_));
   }
}
