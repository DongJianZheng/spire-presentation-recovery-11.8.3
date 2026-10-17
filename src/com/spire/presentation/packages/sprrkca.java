package com.spire.presentation.packages;

import com.spire.presentation.AppException;
import java.util.Iterator;
import java.util.Set;
import org.w3c.dom.Element;

public final class sprrkca implements sprcja {
   public final sprnica spr_u2031_;

   @Override
   public void spr_u222B__u2026_/* $VF was: spr∫… */(Element element) {
      String s = element.getNodeName();
      String[] astring = new String[3];
      boolean flag1 = true;
      astring[0] = spratc.spr_u2156__u201C_/* $VF was: spr⅖“ */(" /\u00129\f>\r%/=\f9");
      astring[1] = AppException.spr_u2156__u201C_/* $VF was: spr⅖“ */("d4Q2L\"P4@3");
      astring[2] = spratc.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0011\u000e8\u00140\u0004/");
      switch (sprzica.spr_u2022__u2157_/* $VF was: spr•⅗ */(s, astring)) {
         case 0:

            this.spr_u2031_.spr_u203C_ = this.spr_u2042__u2158_/* $VF was: spr⁂⅘ */(element);
            return;
         case 1: {
            Set set = sprzica.spr_u233A__u2157_/* $VF was: spr⌺⅗ */(element);
            sprnica sprnica = this.spr_u2031_;
            sprcmca[] asprcmca = new sprcmca[set.size()];
            boolean flag = true;
            sprnica.spr_u201D_ = (com.spire.presentation.packages.sprcmca[]) set.toArray(asprcmca);
            return;
         }
         case 2: {
            Set set1;
            Iterator iterator;
            for (Iterator iterator1 = iterator = (set1 = sprzica.spr_u25D0__u2158_/* $VF was: spr◐⅘ */(element)).iterator(); iterator1.hasNext(); iterator1 = iterator) {
               ((sprjoca)iterator.next()).spr_u203C_ = this.spr_u2031_;
            }

            sprnica sprnicax = this.spr_u2031_;
            sprjoca[] asprjoca = new sprjoca[set1.size()];
            boolean flag2 = true;
            sprnicax.spr_u2031_ = (com.spire.presentation.packages.sprjoca[]) set1.toArray(asprjoca);
            return;
         }
         default:
            sprzica.spr_u2506__u2158_/* $VF was: spr┆⅘ */(element);
      }
   }

   public sprrkca(sprnica sprnica) {
      this.spr_u2031_ = sprnica;
   }

   private com.spire.presentation.packages.sprtmca spr_u2042__u2158_(org.w3c.dom.Element arg0) {
      java.lang.String recoveredValue0 = "d3V%H\"I9k!H%";
      java.lang.String recoveredValue1 = com.spire.presentation.AppException.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      com.spire.presentation.packages.sprzica.spr_u25A4__u2159_((org.w3c.dom.Element)(arg0), (java.lang.String)(recoveredValue1));
      com.spire.presentation.packages.sprtmca recoveredValue3 = new com.spire.presentation.packages.sprtmca();
      com.spire.presentation.packages.sprtmca recoveredValue4 = recoveredValue3;
      java.lang.String recoveredValue5 = "1)\u00030\b?*9\u0018\b\u000e7\u00042";
      java.lang.String recoveredValue6 = "Name";
      java.lang.String recoveredValue7 = com.spire.presentation.packages.sprzica.spr_u233A__u2159_((org.w3c.dom.Element)(arg0), (java.lang.String)(recoveredValue6));
      ((com.spire.presentation.packages.sprtmca)(recoveredValue4)).spr_u201D_ = recoveredValue7;
      java.lang.String recoveredValue8 = com.spire.presentation.packages.spratc.spr_u2156__u201C_((java.lang.String)(recoveredValue5));
      java.lang.String recoveredValue9 = com.spire.presentation.packages.sprzica.spr_u233A__u2159_((org.w3c.dom.Element)(arg0), (java.lang.String)(recoveredValue8));
      ((com.spire.presentation.packages.sprtmca)(recoveredValue3)).spr_u203C_ = recoveredValue9;
      org.w3c.dom.NodeList recoveredValue10 = ((org.w3c.dom.Element)(arg0)).getChildNodes();
      com.spire.presentation.packages.spryqca recoveredValue12 = new com.spire.presentation.packages.spryqca((com.spire.presentation.packages.sprrkca)(this), (com.spire.presentation.packages.sprtmca)(recoveredValue4));
      com.spire.presentation.packages.sprzica.spr_u257D__u2157_((org.w3c.dom.NodeList)(recoveredValue10), (com.spire.presentation.packages.sprcja)(recoveredValue12));
      return (com.spire.presentation.packages.sprtmca)(recoveredValue4);
   }
}
