package com.spire.presentation.packages;

import java.io.IOException;

public class sprxiq implements sprpfa {
   public final sprmzp spr_u2031_;

   private final boolean spr_u2026_;
   private final int spr_u203C_;
   private final sprecq spr_u201D_;

   @Override
   public sprzba spr_u2447__u00AE_/* $VF was: spr⑇® */() {
      return null;
   }

   @Override
   public sprecq spr_u2120__u00AE_/* $VF was: spr℠® */() {
      return this.spr_u201D_;
   }

   @Override
   public sprkaq spr_u252D__u00AE_/* $VF was: spr┭® */(sprecq sprecq) throws IOException {
      if (this.spr_u203C_ < sprmzp.spr_u2476__u2533_/* $VF was: spr⑶┳ */(this.spr_u2031_).spr_u2121__u2534_/* $VF was: spr℡┴ */().size()) {
         sprxiq sprxiq = new sprxiq(this.spr_u2031_, this.spr_u203C_ + 1, sprecq, this.spr_u2026_);
         sprjga sprjga;
         sprkaq sprkaq;
         if ((sprkaq = (sprjga = sprmzp.spr_u2476__u2533_/* $VF was: spr⑶┳ */(this.spr_u2031_).spr_u2121__u2534_/* $VF was: spr℡┴ */().get(this.spr_u203C_)).spr_u2013__u00AE_/* $VF was: spr–® */(sprxiq))
            == null) {
            throw new NullPointerException(
               new StringBuilder()
                  .insert(0, sprtbq.spr_u2156__u201C_/* $VF was: spr⅖“ */("&o7s.|&k.p)?.q3z5|\"o3p5?"))
                  .append(sprjga)
                  .append(sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001b\u0014^\u0012N\u0014U\u0003_FU\u0013W\n"))
                  .toString()
            );
         } else {
            return sprkaq;
         }
      } else {
         return this.spr_u2031_.spr_u2155__u2534_/* $VF was: spr⅕┴ */(sprecq, this.spr_u2026_);
      }
   }

   public sprxiq(sprmzp sprmzp, int i, sprecq sprecq, boolean j) {
      this.spr_u2031_ = sprmzp;
      this.spr_u203C_ = i;
      this.spr_u201D_ = sprecq;
      this.spr_u2026_ = (boolean)j;
   }
}
