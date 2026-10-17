package com.spire.presentation.packages;

import java.util.LinkedHashSet;
import org.w3c.dom.Element;

public final class sprtqca implements sprcja {
   public final java.util.LinkedHashSet spr_u201D_;
   public final spreoca spr_u2031_;

   public sprtqca(spreoca spreoca, LinkedHashSet linkedhashset) {
      this.spr_u2031_ = spreoca;
      this.spr_u201D_ = linkedhashset;
   }

   @Override
   public void spr_u222B__u2026_/* $VF was: spr∫… */(Element element) {
      sprdrca sprdrca = null;
      String s = element.getNodeName();
      String[] astring = new String[5];
      boolean flag = true;
      astring[0] = sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("`uLs");
      astring[1] = sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u007f5\\0]");
      astring[2] = sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("ndWiLe");
      astring[3] = sprucq.spr_u2156__u201C_/* $VF was: spr⅖“ */("\fK3I9K(@");
      astring[4] = sprawc.spr_u2156__u201C_/* $VF was: spr⅖“ */("DUdMu");
      sprtqca sprtqca;
      switch (sprzica.spr_u2022__u2157_/* $VF was: spr•⅗ */(s, astring)) {
         case 0:

            sprdrca = sprzica.spr_u2545__u2157_/* $VF was: spr╅⅗ */(element, this.spr_u2031_);
            sprtqca = this;
            break;
         case 1:
            sprdrca = sprzica.spr_u252D__u2159_/* $VF was: spr┭⅙ */(element, this.spr_u2031_);
            sprtqca = this;
            break;
         case 2:
            sprdrca = sprzica.spr_u00AE__u2158_/* $VF was: spr®⅘ */(element, this.spr_u2031_);
            sprtqca = this;
            break;
         case 3:
            sprdrca = sprzica.spr_u2583__u2159_/* $VF was: spr▃⅙ */(element, this.spr_u2031_);
            sprtqca = this;
            break;
         case 4:
            sprdrca = sprzica.spr_u2543__u2158_/* $VF was: spr╃⅘ */(element, this.spr_u2031_);
            sprtqca = this;
            break;
         default:
            sprzica.spr_u2506__u2158_/* $VF was: spr┆⅘ */(element);
            sprtqca = this;
      }

      sprtqca.spr_u201D_.add(sprdrca);
   }
}
