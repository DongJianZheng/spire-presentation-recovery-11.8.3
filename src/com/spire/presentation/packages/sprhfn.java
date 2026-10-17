package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public class sprhfn extends sproen {
   @Override
   public sprhfn spr_u00A9__u222B_/* $VF was: spr©∫ */() {
      return this;
   }

   @Override
   public void spr_u2503__u2502_/* $VF was: spr┃│ */(sprxgf[] asprxgf) throws IOException {
      int i = asprxgf.length;

      int j;
      for (int k = j = 0; k < i; k = j) {
         sprxgf sprxgf = asprxgf[j].spr_u06E9__u201D_/* $VF was: spr۩” */();
         j++;
         sprxgf.spr_u25A2__u222D_/* $VF was: spr▢∭ */(this, true);
      }
   }

   @Override
   public void spr_u3180__u2501_/* $VF was: sprㆀ━ */(sprxgf sprxgf, boolean i) throws IOException {
      sprxgf.spr_u06E9__u201D_/* $VF was: spr۩” */().spr_u25A2__u222D_/* $VF was: spr▢∭ */(this, (boolean)i);
   }

   @Override
   public void spr_u2543__u2502_/* $VF was: spr╃│ */(sprco[] asprco) throws IOException {
      int i = 0;
      int j = asprco.length;

      for (int k = i; k < j; k = i) {
         sprxgf sprxgf = asprco[i].spr_u201C_/* $VF was: spr“ */().spr_u06E9__u201D_/* $VF was: spr۩” */();
         i++;
         sprxgf.spr_u25A2__u222D_/* $VF was: spr▢∭ */(this, true);
      }
   }

   public sprhfn(OutputStream outputstream) {
      super(outputstream);
   }
}
