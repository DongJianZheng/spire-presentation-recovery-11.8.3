package com.spire.presentation.packages;

import java.util.Arrays;

public final class sprmcea {
   private final byte[] spr_u2031_;

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, this.getClass().getSimpleName())
         .append(sprywc.spr_u2156__u201C_/* $VF was: spr⅖“ */("6"))
         .append(Integer.toHexString(this.hashCode()))
         .toString();
   }

   @Override
   public boolean equals(Object object) {
      return object instanceof sprmcea && Arrays.equals(this.spr_u2031_, ((sprmcea)object).spr_u2031_);
   }

   public sprmcea(byte[] abyte) {
      this.spr_u2031_ = abyte;
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.spr_u2031_);
   }
}
