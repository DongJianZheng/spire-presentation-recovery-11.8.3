package com.spire.presentation.packages;

import java.util.Arrays;

public class sprplh extends sprqqe {
   private final byte[] spr_u2031_;

   public sprplh(byte[] abyte) {
      this.spr_u2031_ = sproze.spr_u2592__u201D_/* $VF was: spr▒” */(abyte);
   }

   @Override
   public sprxgf spr_u201C_/* $VF was: spr“ */() {
      return new sprfvg(this.spr_u2031_);
   }

   @Override
   public int hashCode() {
      int i = super.hashCode();
      return 31 * i + Arrays.hashCode(this.spr_u2031_);
   }

   @Override
   public boolean equals(Object object) {
      if (this == object) {
         return true;
      }

      if (object == null || this.getClass() != object.getClass()) {
         return false;
      }

      if (!super.equals(object)) {
         return false;
      }

      sprplh sprplh = (sprplh)object;
      return Arrays.equals(this.spr_u2031_, sprplh.spr_u2031_);
   }

   public byte[] spr_u257C__u232D_/* $VF was: spr╼⌭ */() {
      return sproze.spr_u2592__u201D_/* $VF was: spr▒” */(this.spr_u2031_);
   }
}
