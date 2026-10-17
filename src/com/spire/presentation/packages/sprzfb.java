package com.spire.presentation.packages;

import java.io.OutputStream;

public class sprzfb implements sprqa {
   public final sprlya spr_u201D_;
   public final sprta spr_u2031_;

   private sprexa spr_u203C_;

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u203C_;
   }

   @Override
   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      try {
         return this.spr_u203C_.spr_u2046_/* $VF was: spr⁆ */();
      } catch (sprvmd sprvmd) {
         throw new sprzza(
            new StringBuilder().insert(0, sprcmn.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\"p?c.z5}z|8g;z4z4tz`3t4r.f(v`3")).append(sprvmd.getMessage()).toString(), sprvmd
         );
      }
   }

   @Override
   public sprije spr_u250C_/* $VF was: spr┌ */() {
      return sprlya.spr_u252C__u2042_/* $VF was: spr┬⁂ */(this.spr_u201D_);
   }

   public sprzfb(sprlya sprlya, sprta sprta) {
      this.spr_u201D_ = sprlya;
      this.spr_u2031_ = sprta;
      this.spr_u203C_ = new sprexa(this.spr_u2031_);
   }
}
