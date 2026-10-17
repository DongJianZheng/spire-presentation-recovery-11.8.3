package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprcqp implements sprrca {
   private final sprrca spr_u2031_;

   public sprcqp(sprrca sprrca) {
      if (sprrca == null) {
         throw new IllegalArgumentException(sprlpb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001e\u001f\u0016\u001f\u001d\u001b\u000e\u001fZGGZ\u0014\u000f\u0016\u0016"));
      }

      this.spr_u2031_ = sprrca;
   }

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return this.spr_u2031_.spr_u2527__u00A9_/* $VF was: spr┧© */();
   }

   @Override
   public void close() throws IOException {
      this.spr_u2031_.close();
   }

   @Override
   public long spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp sprhrp, long i) throws IOException {
      return this.spr_u2031_.spr_u251F__u00A9_/* $VF was: spr┟© */(sprhrp, i);
   }

   public final sprrca spr_u2580__u252B_/* $VF was: spr▀┫ */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, this.getClass().getSimpleName()).append("(").append(this.spr_u2031_.toString()).append(")").toString();
   }
}
