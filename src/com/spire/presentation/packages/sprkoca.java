package com.spire.presentation.packages;

import java.util.LinkedHashSet;
import org.w3c.dom.Element;

public final class sprkoca implements sprcja {
   public final java.util.LinkedHashSet spr_u2031_;

   public sprkoca(LinkedHashSet linkedhashset) {
      this.spr_u2031_ = linkedhashset;
   }

   @Override
   public void spr_u222B__u2026_/* $VF was: spr∫… */(Element element) {
      sprcmca sprcmca = null;
      String s = element.getNodeName();
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = sprgraa.spr_u2156__u201C_/* $VF was: spr⅖“ */("uu@s]cAuQ");
      sprkoca sprkoca;
      switch (sprzica.spr_u2022__u2157_/* $VF was: spr•⅗ */(s, astring)) {
         case 0:

            sprcmca = sprzica.spr_u25CD__u2159_/* $VF was: spr◍⅙ */(element);
            sprkoca = this;
            break;
         default:
            sprzica.spr_u2506__u2158_/* $VF was: spr┆⅘ */(element);
            sprkoca = this;
      }

      sprkoca.spr_u2031_.add(sprcmca);
   }
}
