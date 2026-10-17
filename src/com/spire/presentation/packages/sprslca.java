package com.spire.presentation.packages;

import java.util.Set;
import org.w3c.dom.Element;

public final class sprslca implements sprcja {
   public final sprhqca spr_u2031_;

   public sprslca(sprhqca sprhqca) {
      this.spr_u2031_ = sprhqca;
   }

   @Override
   public void spr_u222B__u2026_/* $VF was: spr∫… */(Element element) {
      String s = element.getNodeName();
      String[] astring = new String[2];
      boolean flag1 = true;
      astring[0] = sprksy.spr_u2156__u201C_/* $VF was: spr⅖“ */("o\u001bZ\u001dG\r[\u001bK\u001c");
      astring[1] = sprnzha.spr_u2156__u201C_/* $VF was: spr⅖“ */("U\u0015w\u0015h\u0011q\u0011w\u0007");
      switch (sprzica.spr_u2022__u2157_/* $VF was: spr•⅗ */(s, astring)) {
         case 0:

            Set set = sprzica.spr_u233A__u2157_/* $VF was: spr⌺⅗ */(element);
            sprhqca sprhqca = this.spr_u2031_;
            sprcmca[] asprcmca = new sprcmca[set.size()];
            boolean flag = true;
            sprhqca.spr_u201D_ = (com.spire.presentation.packages.sprcmca[]) set.toArray(asprcmca);
            return;
         case 1:
            Set set1 = sprzica.spr_u253A__u2158_/* $VF was: spr┺⅘ */(element, this.spr_u2031_);
            sprhqca sprhqcax = this.spr_u2031_;
            sprpqca[] asprpqca = new sprpqca[set1.size()];
            boolean flag2 = true;
            sprhqcax.spr_u2031_ = (com.spire.presentation.packages.sprpqca[]) set1.toArray(asprpqca);
            return;
         default:
            sprzica.spr_u2506__u2158_/* $VF was: spr┆⅘ */(element);
      }
   }
}
