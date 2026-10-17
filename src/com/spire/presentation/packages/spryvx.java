package com.spire.presentation.packages;

import com.spire.presentation.IShape;
import java.util.Iterator;

public class spryvx {
   private sprjoy spr_u203C_;
   private sprtyo spr_u201D_;
   private sprtyo spr_u2031_;

      public spryvx(com.spire.presentation.packages.sprtyo arg0) {
      super();
      this.spr_u201D_ = arg0;
      return;
   }


      public spryvx(com.spire.presentation.packages.sprjoy arg0, com.spire.presentation.packages.sprtyo arg1, com.spire.presentation.packages.sprtyo arg2) {
      this((com.spire.presentation.packages.sprtyo)(arg1));
      this.spr_u203C_ = arg0;
      this.spr_u2031_ = arg2;
      return;
   }


   public boolean spr_u233C__u2585_/* $VF was: spr⌼▅ */(IShape ishape) {
      Iterator iterator = this.spr_u2534__u2584_/* $VF was: spr┴▄ */().spr_u257C__u00AC_/* $VF was: spr╼¬ */().iterator();

      while (iterator.hasNext()) {
         if ((IShape)iterator.next() == ishape) {
            return true;
         }
      }

      return false;
   }

   public sprtyo spr_u2018__u2585_/* $VF was: spr‘▅ */() {
      return this.spr_u2031_;
   }

   public sprtyo spr_u2534__u2584_/* $VF was: spr┴▄ */() {
      return this.spr_u201D_;
   }
}
