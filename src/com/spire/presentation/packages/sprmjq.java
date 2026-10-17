package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprmjq implements sprwda {
   private final sprwda spr_u2031_;

   public sprmjq(sprwda sprwda) {
      if (sprwda == null) {
         throw new IllegalArgumentException(sprrkp.spr_u2156__u201C_/* $VF was: spr⅖“ */("g\\o\\dXw\\#\u0004>\u0019mLoU"));
      }

      this.spr_u2031_ = sprwda;
   }

   @Override
   public void spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp sprhrp, long i) throws IOException {
      this.spr_u2031_.spr_u00A7__u2122_/* $VF was: spr§™ */(sprhrp, i);
   }

   @Override
   public void flush() throws IOException {
      this.spr_u2031_.flush();
   }

   public final sprwda spr_u2580__u252B_/* $VF was: spr▀┫ */() {
      return this.spr_u2031_;
   }

   @Override
   public String toString() {
      return new StringBuilder().insert(0, this.getClass().getSimpleName()).append("(").append(this.spr_u2031_.toString()).append(")").toString();
   }

   @Override
   public void close() throws IOException {
      this.spr_u2031_.close();
   }

   @Override
   public spratp spr_u2527__u00A9_/* $VF was: spr┧© */() {
      return this.spr_u2031_.spr_u2527__u00A9_/* $VF was: spr┧© */();
   }
}
