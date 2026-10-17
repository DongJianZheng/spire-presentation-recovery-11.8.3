package com.spire.presentation.packages;

import java.util.Set;
import org.w3c.dom.Element;

public final class sprumca implements sprcja {
   public final spreoca spr_u2031_;

   public sprumca(spreoca spreoca) {
      this.spr_u2031_ = spreoca;
   }

   @Override
   public void spr_u222B__u2026_/* $VF was: spr∫… */(Element element) {
      String s = element.getNodeName();
      String[] astring1 = new String[4];
      boolean flag2 = true;
      astring1[0] = sprkki.spr_u2156__u201C_/* $VF was: spr⅖“ */(";*\u001f6?2\u001d2\u00026\u001b6\u001d ");
      astring1[1] = sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */(")\u0012\u0014\u0019\u0012\u001a\u0001\u001f\u0005\u000f");
      astring1[2] = sprkki.spr_u2156__u201C_/* $VF was: spr⅖“ */(".'\u001b!\u00061\u001a'\n ");
      astring1[3] = sprafja.spr_u2156__u201C_/* $VF was: spr⅖“ */("1\u0005\u0011\u0002\u0019\u0012\u000f");
      switch (sprzica.spr_u2022__u2157_/* $VF was: spr•⅗ */(s, astring1)) {
         case 0:

            Set set = sprzica.spr_u322B__u20E1__u2157_/* $VF was: spr㈫⃡⅗ */(element);
            spreoca spreoca = this.spr_u2031_;
            String[] astring = new String[set.size()];
            boolean flag1 = true;
            spreoca.spr_u201D_ = (java.lang.String[]) set.toArray(astring);
            return;
         case 1:
            return;
         case 2: {
            Set set1 = sprzica.spr_u233A__u2157_/* $VF was: spr⌺⅗ */(element);
            spreoca spreocax = this.spr_u2031_;
            sprcmca[] asprcmca = new sprcmca[set1.size()];
            boolean flag = true;
            spreocax.spr_u00AE_ = (com.spire.presentation.packages.sprcmca[]) set1.toArray(asprcmca);
            return;
         }
         case 3: {
            Set set2 = sprzica.spr_uFE34__u2157_/* $VF was: spr︴⅗ */(element, this.spr_u2031_);
            spreoca spreocaxx = this.spr_u2031_;
            sprdrca[] asprdrca = new sprdrca[set2.size()];
            boolean flag3 = true;
            spreocaxx.spr_u2022_ = (com.spire.presentation.packages.sprdrca[]) set2.toArray(asprdrca);
            return;
         }
         default:
            sprzica.spr_u2506__u2158_/* $VF was: spr┆⅘ */(element);
      }
   }
}
