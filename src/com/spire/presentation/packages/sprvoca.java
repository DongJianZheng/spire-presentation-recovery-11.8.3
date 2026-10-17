package com.spire.presentation.packages;

import java.util.LinkedHashSet;
import java.util.Set;
import org.w3c.dom.Element;

public final class sprvoca implements sprcja {
   public final sprmqca spr_u203C_;
   public final spreoca spr_u201D_;
   public final java.util.LinkedHashSet spr_u2031_;

   @Override
   public void spr_u222B__u2026_/* $VF was: spr∫… */(Element element) {
      sprgnca sprgnca = null;
      String s = element.getNodeName();
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = sprqyh.spr_u2156__u201C_/* $VF was: spr⅖“ */("pDEBXRDDTC");
      astring[1] = sprpch.spr_u2156__u201C_/* $VF was: spr⅖“ */("G)~$e(");
      sprvoca sprvoca;
      switch (sprzica.spr_u2022__u2157_/* $VF was: spr•⅗ */(s, astring)) {
         case 0:

            Set set = sprzica.spr_u233A__u2157_/* $VF was: spr⌺⅗ */(element);
            sprmqca sprmqca = this.spr_u203C_;
            sprcmca[] asprcmca = new sprcmca[set.size()];
            boolean flag1 = true;
            sprmqca.spr_u201D_ = (com.spire.presentation.packages.sprcmca[]) set.toArray(asprcmca);
            sprvoca = this;
            break;
         case 1:
            sprgnca = sprzica.spr_u00AE__u2158_/* $VF was: spr®⅘ */(element, this.spr_u201D_);
            sprvoca = this;
            break;
         default:
            sprzica.spr_u2506__u2158_/* $VF was: spr┆⅘ */(element);
            sprvoca = this;
      }

      sprvoca.spr_u2031_.add(sprgnca);
   }

   public sprvoca(sprmqca sprmqca, spreoca spreoca, LinkedHashSet linkedhashset) {
      this.spr_u203C_ = sprmqca;
      this.spr_u201D_ = spreoca;
      this.spr_u2031_ = linkedhashset;
   }
}
