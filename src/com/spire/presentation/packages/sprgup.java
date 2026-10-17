package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public final class sprgup implements sprwda {
   public final java.io.OutputStream spr_u201D_;
   public final spratp spr_u2031_;

   public sprgup(spratp spratp, OutputStream outputstream) {
      this.spr_u2031_ = spratp;
      this.spr_u201D_ = outputstream;
   }

   @Override
   public void spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp sprhrp, long i) throws IOException {
      sprdtp.spr_u232D__u252B_/* $VF was: spr⌭┫ */(sprhrp.spr_u2031_, 0L, i);

      while (i > 0L) {
         this.spr_u2031_.spr_u2243__u2536_/* $VF was: spr≃┶ */();
         sprdwp sprdwp = sprhrp.spr_u201D_;
         int j = (int)Math.min(i, sprdwp.spr_u201C_ - sprdwp.spr_u2020_);
         this.spr_u201D_.write(sprdwp.spr_u2026_, sprdwp.spr_u2020_, j);
         sprdwp.spr_u2020_ += j;
         i -= j;
         sprhrp.spr_u2031_ -= j;
         if (sprdwp.spr_u2020_ == sprdwp.spr_u201C_) {
            sprhrp.spr_u201D_ = sprdwp.spr_u2153__u2506_/* $VF was: spr⅓┆ */();
            sprgvp.spr_u258A__u252B_/* $VF was: spr▊┫ */(sprdwp);
         }
      }
   }

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, sprhql.spr_u2156__u201C_/* $VF was: spr⅖“ */("TlIn\u000f")).append(this.spr_u201D_).append(")").toString();
   }

   @Override
   public void close() throws IOException {
      this.spr_u201D_.close();
   }

   @Override
   public void flush() throws IOException {
      this.spr_u201D_.flush();
   }
}
