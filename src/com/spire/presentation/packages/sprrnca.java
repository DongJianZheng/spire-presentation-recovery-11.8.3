package com.spire.presentation.packages;

import java.util.LinkedHashSet;
import org.w3c.dom.Element;

public final class sprrnca implements sprcja {
   public final sprmjca spr_u203C_;
   public final int[] spr_u201D_;
   public final java.util.LinkedHashSet spr_u2031_;

   @Override
   public void spr_u222B__u2026_/* $VF was: spr∫… */(Element element) {
      sprpqca sprpqcax = null;
      String s = element.getNodeName();
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = sprdlg.spr_u2156__u201C_/* $VF was: spr⅖“ */("Vstskwrwt");
      sprrnca sprrnca;
      switch (sprzica.spr_u2022__u2157_/* $VF was: spr•⅗ */(s, astring)) {
         case 0:

            sprpqca sprpqcax__local22_21 = sprpqcax = sprzica.spr_u253D__u2158_/* $VF was: spr┽⅘ */(element);
            sprrnca = this;
            sprpqcax__local22_21.spr_u2020_ = this.spr_u201D_[0];
            this.spr_u201D_[0]++;
            sprpqcax__local22_21.spr_u203C_ = this.spr_u203C_;
            break;
         default:
            sprzica.spr_u2506__u2158_/* $VF was: spr┆⅘ */(element);
            sprrnca = this;
      }

      sprrnca.spr_u2031_.add(sprpqcax);
   }

   public sprrnca(int[] aint, sprmjca sprmjca, LinkedHashSet linkedhashset) {
      this.spr_u201D_ = aint;
      this.spr_u203C_ = sprmjca;
      this.spr_u2031_ = linkedhashset;
   }
}
