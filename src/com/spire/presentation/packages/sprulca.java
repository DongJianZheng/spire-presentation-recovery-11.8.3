package com.spire.presentation.packages;

import java.util.Iterator;
import java.util.Set;
import org.w3c.dom.Element;

public final class sprulca implements sprcja {
   public final sprjoca spr_u2031_;

   public sprulca(sprjoca sprjoca) {
      this.spr_u2031_ = sprjoca;
   }

   @Override
   public void spr_u222B__u2026_/* $VF was: spr∫… */(Element element) {
      String s = element.getNodeName();
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = sprczx.spr_u2156__u201C_/* $VF was: spr⅖“ */("4\u0010\u0017\u0014\t\u0001\u001b\u0012\u001f\u0002");
      switch (sprzica.spr_u2022__u2157_/* $VF was: spr•⅗ */(s, astring)) {
         case 0:

            Set set;
            Iterator iterator;
            for (Iterator iterator1 = iterator = (set = this.spr_u2543__u2157_/* $VF was: spr╃⅗ */(element)).iterator(); iterator1.hasNext(); iterator1 = iterator) {
               ((spreoca)iterator.next()).spr_u201C_ = this.spr_u2031_;
            }

            sprjoca sprjoca = this.spr_u2031_;
            spreoca[] aspreoca = new spreoca[set.size()];
            boolean flag1 = true;
            sprjoca.spr_u2031_ = (com.spire.presentation.packages.spreoca[]) set.toArray(aspreoca);
            return;
         default:
            sprzica.spr_u2506__u2158_/* $VF was: spr┆⅘ */(element);
      }
   }

   private java.util.Set<com.spire.presentation.packages.spreoca> spr_u2543__u2157_(org.w3c.dom.Element arg0) {
      java.lang.String recoveredValue0 = "Q\u0011r\u0015l\u0000~\u0013z\u0003";
      java.lang.String recoveredValue1 = com.spire.presentation.packages.sprgyz.spr_u2156__u201C_((java.lang.String)(recoveredValue0));
      com.spire.presentation.packages.sprzica.spr_u25A4__u2159_((org.w3c.dom.Element)(arg0), (java.lang.String)(recoveredValue1));
      java.util.LinkedHashSet recoveredValue3 = new java.util.LinkedHashSet();
      java.util.LinkedHashSet recoveredValue4 = recoveredValue3;
      org.w3c.dom.NodeList recoveredValue5 = ((org.w3c.dom.Element)(arg0)).getChildNodes();
      com.spire.presentation.packages.sprisca recoveredValue7 = new com.spire.presentation.packages.sprisca((com.spire.presentation.packages.sprulca)(this), (java.util.LinkedHashSet)(recoveredValue4));
      com.spire.presentation.packages.sprzica.spr_u257D__u2157_((org.w3c.dom.NodeList)(recoveredValue5), (com.spire.presentation.packages.sprcja)(recoveredValue7));
      return (java.util.Set<com.spire.presentation.packages.spreoca>)((java.util.Set)(recoveredValue4));
   }
}
