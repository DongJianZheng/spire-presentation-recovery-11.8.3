package com.spire.presentation.packages;

import java.io.IOException;
import java.util.concurrent.TimeUnit;

public class sprnqp implements sprrca {
   public final sproaa spr_u2020_;
   public final sprvqp spr_u203C_;
   public final sprhla spr_u201D_;
   public final sprsia spr_u2031_;

   public boolean spr_u2026_;

   @Override
   public long spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp sprhrp, long i) throws IOException {
      long j;
      try {
         j = this.spr_u2031_.spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp, i);
      } catch (IOException ioexception) {
         if (!this.spr_u2026_) {
            this.spr_u2026_ = true;
            this.spr_u2020_.spr_u2109__u00AE_/* $VF was: spr℉® */();
         }

         throw ioexception;
      }

      if (j == -1L) {
         if (!this.spr_u2026_) {
            this.spr_u2026_ = true;
            this.spr_u201D_.close();
         }

         return -1L;
      } else {
         sprhrp.spr_u258F__u2536_/* $VF was: spr▏┶ */(this.spr_u201D_.spr_u2476__u00AC_/* $VF was: spr⑶¬ */(), sprhrp.spr_u2339_/* $VF was: spr⌹ */() - j, j);
         this.spr_u201D_.spr_u2500__u00AE_/* $VF was: spr─® */();
         return j;
      }
   }

   public sprnqp(sprvqp sprvqp, sprsia sprsia, sproaa sproaa, sprhla sprhla) {
      this.spr_u203C_ = sprvqp;
      this.spr_u2031_ = sprsia;
      this.spr_u2020_ = sproaa;
      this.spr_u201D_ = sprhla;
   }

   @Override
   public void close() throws IOException {
      if (!this.spr_u2026_ && !sprtpp.spr_u2444__u2535_/* $VF was: spr⑄┵ */(this, 100, TimeUnit.MILLISECONDS)) {
         this.spr_u2026_ = true;
         this.spr_u2020_.spr_u2109__u00AE_/* $VF was: spr℉® */();
      }

      this.spr_u2031_.close();
   }

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return this.spr_u2031_.spr_u2527__u00A9_/* $VF was: spr┧© */();
   }
}
