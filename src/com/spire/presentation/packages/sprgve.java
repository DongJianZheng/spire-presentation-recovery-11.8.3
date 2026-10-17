package com.spire.presentation.packages;

import java.io.IOException;
import java.util.Enumeration;

public class sprgve extends sprere {
   public sprgve(sprlre sprlre) {
      super(sprlre, false);
   }

   @Override
   public int spr_u201D__u2021_/* $VF was: spr”‡ */() throws IOException {
      int i = 0;

      Enumeration enumeration;
      for (Enumeration enumeration1 = enumeration = this.spr_u2532__u222B_/* $VF was: spr┲∫ */(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
         i += ((spra)enumeration.nextElement()).spr_u201C_/* $VF was: spr“ */().spr_u201D__u2021_/* $VF was: spr”‡ */();
      }

      return 2 + i + 2;
   }

   public sprgve(spra[] aspra) {
      super(aspra, false);
   }

   @Override
   public void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException {
      sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(49);
      sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(128);

      Enumeration enumeration;
      for (Enumeration enumeration1 = enumeration = this.spr_u2532__u222B_/* $VF was: spr┲∫ */(); enumeration1.hasMoreElements(); enumeration1 = enumeration) {
         sprope.spr_u2158__u21C6_/* $VF was: spr⅘⇆ */((spra)enumeration.nextElement());
      }

      sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(0);
      sprope.spr_u2502__u222B_/* $VF was: spr│∫ */(0);
   }

   public sprgve() {
   }

   public sprgve(spra spra) {
      super(spra);
   }
}
