package com.spire.presentation.packages;

import java.util.LinkedHashSet;
import org.w3c.dom.Element;

public final class sprukca implements sprcja {
   public final java.util.LinkedHashSet spr_u2031_;

   public sprukca(LinkedHashSet linkedhashset) {
      this.spr_u2031_ = linkedhashset;
   }

   @Override
   public void spr_u222B__u2026_/* $VF was: spr∫… */(Element element) {
      String s = null;
      String s1 = element.getNodeName();
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = sprobi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\t'\u0015\u0007\u0011%\u0011:\u0015#\u0015%");
      sprukca sprukca;
      switch (sprzica.spr_u2022__u2157_/* $VF was: spr•⅗ */(s1, astring)) {
         case 0:

            s = sprzica.spr_u233A__u2159_/* $VF was: spr⌺⅙ */(element, "Name");
            sprukca = this;
            break;
         default:
            sprzica.spr_u2506__u2158_/* $VF was: spr┆⅘ */(element);
            sprukca = this;
      }

      sprukca.spr_u2031_.add(s);
   }
}
