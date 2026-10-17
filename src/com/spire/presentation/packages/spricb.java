package com.spire.presentation.packages;

import java.io.OutputStream;

public class spricb implements sprga {
   public final sprebb spr_u203C_;

   private sprije spr_u201D_;
   private sprexa spr_u2031_;

   public spricb(sprebb sprebb, sprije sprije, sprexa sprexa) {
      this.spr_u203C_ = sprebb;
      this.spr_u201D_ = sprije;
      this.spr_u2031_ = sprexa;
   }

   @Override
   public boolean spr_u2519_/* $VF was: spr┙ */(byte[] abyte) {
      return this.spr_u2031_.spr_u2519_/* $VF was: spr┙ */(abyte);
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      if (this.spr_u2031_ == null) {
         throw new IllegalStateException(
            spryio.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0016Q\u001aE\u001aF\u0001\u0003\u001dL\u0007\u0003\u001aM\u001aW\u001aB\u001fJ\u0000F\u0017")
         );
      } else {
         return this.spr_u2031_;
      }
   }

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return this.spr_u201D_;
   }
}
