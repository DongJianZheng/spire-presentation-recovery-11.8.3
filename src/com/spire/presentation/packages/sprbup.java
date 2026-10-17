package com.spire.presentation.packages;

import java.io.IOException;
import java.io.InputStream;

public final class sprbup implements sprrca {
   public final spratp spr_u201D_;
   public final java.io.InputStream spr_u2031_;

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return this.spr_u201D_;
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, sprrsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("?\u00059\u0018/\u000fd")).append(this.spr_u2031_).append(")").toString();
   }

   @Override
   public void close() throws IOException {
      this.spr_u2031_.close();
   }

   public sprbup(spratp spratp, InputStream inputstream) {
      this.spr_u201D_ = spratp;
      this.spr_u2031_ = inputstream;
   }

   @Override
   public long spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp sprhrp, long i) throws IOException {
      if (i < 0L) {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprvsl.spr_u2156__u201C_/* $VF was: spr⅖“ */("\rV\u001bJ,@\u001aA\u001b\u000fS\u000f_\u0015O")).append(i).toString()
         );
      }

      if (i == 0L) {
         return 0L;
      }

      this.spr_u201D_.spr_u2243__u2536_/* $VF was: spr≃┶ */();
      sprdwp sprdwp = sprhrp.spr_u222C__u2536_/* $VF was: spr∬┶ */(1);
      int j = (int)Math.min(i, 2048 - sprdwp.spr_u201C_);
      int k;
      if ((k = this.spr_u2031_.read(sprdwp.spr_u2026_, sprdwp.spr_u201C_, j)) == -1) {
         return -1L;
      }

      sprdwp.spr_u201C_ += k;
      sprhrp.spr_u2031_ += k;
      return k;
   }
}
