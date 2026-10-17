package com.spire.presentation.packages;

import java.io.OutputStream;

public class sprqfg implements sprcf {
   public final sprvm spr_u203C_;
   public final spropg spr_u2031_;

   private sprljg spr_u201D_;

   @Override
   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      try {
         return this.spr_u201D_.spr_u2046_/* $VF was: spr⁆ */();
      } catch (sprmml sprmml) {
         throw new sprtig(
            new StringBuilder()
               .insert(
                  0, sprvwja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00075\u0001(\u00129\u000b\"\fm\r/\u0016,\u000b#\u000b#\u0005m\u0011$\u0005#\u00039\u0017?\u0007wB")
               )
               .append(sprmml.getMessage())
               .toString(),
            sprmml
         );
      }
   }

   @Override
   public sprddm spr_u250C_/* $VF was: spr┌ */() {
      return spropg.spr_u2593__u2326_/* $VF was: spr▓⌦ */(this.spr_u2031_);
   }

   public sprqfg(spropg spropg, sprvm sprvm) {
      this.spr_u2031_ = spropg;
      this.spr_u203C_ = sprvm;
      this.spr_u201D_ = new sprljg(this.spr_u203C_);
   }

   @Override
   public OutputStream spr_u233C_/* $VF was: spr⌼ */() {
      return this.spr_u201D_;
   }
}
