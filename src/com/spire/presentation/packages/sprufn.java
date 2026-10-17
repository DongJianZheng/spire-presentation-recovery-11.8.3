package com.spire.presentation.packages;

import java.io.IOException;

public class sprufn extends spridn {
   @Override
   public void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean i) throws IOException {
      sproen.spr_u25A1__u2502_/* $VF was: spr□│ */((boolean)i, 49, this.spr_u203C_);
   }

   @Override
   public int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean i) throws IOException {
      int j = i ? 4 : 3;
      int k = 0;
      int l = this.spr_u203C_.length;

      for (int i1 = k; i1 < l; i1 = k) {
         sprxgf sprxgf = this.spr_u203C_[k].spr_u201C_/* $VF was: spr“ */();
         k++;
         j += sprxgf.spr_u2578__u222E_/* $VF was: spr╸∮ */(true);
      }

      return j;
   }

   public sprufn(sprco sprco) {
      super(sprco);
   }

   public sprufn(boolean i, sprco[] asprco) {
      super((boolean)i, asprco);
   }

   public sprufn() {
   }

   public sprufn(sprco[] asprco) {
      super(asprco, false);
   }

   public sprufn(sprrvm sprrvm) {
      super(sprrvm, false);
   }
}
