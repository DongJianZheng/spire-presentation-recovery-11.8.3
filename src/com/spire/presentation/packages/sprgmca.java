package com.spire.presentation.packages;

import java.util.LinkedHashSet;
import java.util.Set;
import org.w3c.dom.Element;

public final class sprgmca implements sprcja {
   public final java.util.LinkedHashSet spr_u201D_;
   public final sprhkca spr_u2031_;

   @Override
   public void spr_u222B__u2026_/* $VF was: spr∫… */(Element element) {
      sprgnca sprgnca = null;
      String s = element.getNodeName();
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = sprybo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cr)t4d(r8u");
      astring[1] = sprabz.spr_u2156__u201C_/* $VF was: spr⅖“ */("PPi]rQ");
      sprgmca sprgmca;
      switch (sprzica.spr_u2022__u2157_/* $VF was: spr•⅗ */(s, astring)) {
         case 0:

            Set set = sprzica.spr_u233A__u2157_/* $VF was: spr⌺⅗ */(element);
            sprhkca sprhkca = this.spr_u2031_;
            sprcmca[] asprcmca = new sprcmca[set.size()];
            boolean flag1 = true;
            sprhkca.spr_u2031_ = (com.spire.presentation.packages.sprcmca[]) set.toArray(asprcmca);
            sprgmca = this;
            break;
         case 1:
            sprgnca = sprzica.spr_u00AE__u2158_/* $VF was: spr®⅘ */(element, null);
            sprgmca = this;
            break;
         default:
            sprzica.spr_u2506__u2158_/* $VF was: spr┆⅘ */(element);
            sprgmca = this;
      }

      sprgmca.spr_u201D_.add(sprgnca);
   }

   public sprgmca(sprhkca sprhkca, LinkedHashSet linkedhashset) {
      this.spr_u2031_ = sprhkca;
      this.spr_u201D_ = linkedhashset;
   }
}
