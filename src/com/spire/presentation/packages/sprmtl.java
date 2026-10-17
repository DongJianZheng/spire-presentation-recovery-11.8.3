package com.spire.presentation.packages;

import java.io.InputStream;
import java.io.OutputStream;

public class sprmtl {
   private final Object spr_u2031_;

   public sprmtl(sprsf sprsf) {
      this.spr_u2031_ = sprsf;
   }

   public boolean spr_u3181__u246B_/* $VF was: sprㆁ⑫ */() {
      return this.spr_u2031_ instanceof sprnp;
   }

   public boolean spr_u322D__u20DF__u21A1_/* $VF was: spr㈭⃟↡ */() {
      return this.spr_u2031_ instanceof sprsf;
   }

   public sprmtl(sprfj sprfj) {
      this.spr_u2031_ = sprfj;
   }

   public byte[] spr_u2444_/* $VF was: spr⑄ */() {
      return ((sprsf)this.spr_u2031_).spr_u2444_/* $VF was: spr⑄ */();
   }

   public InputStream spr_u2508_/* $VF was: spr┈ */(InputStream inputstream) {
      return this.spr_u2031_ instanceof sprfj
         ? ((sprfj)this.spr_u2031_).spr_u2508_/* $VF was: spr┈ */(inputstream)
         : new sprdoe(inputstream, ((sprsf)this.spr_u2031_).spr_u233C_/* $VF was: spr⌼ */());
   }

   public OutputStream spr_u21C7__u2013_/* $VF was: spr⇇– */() {
      return ((sprnp)this.spr_u2031_).spr_u21C7__u2013_/* $VF was: spr⇇– */();
   }
}
