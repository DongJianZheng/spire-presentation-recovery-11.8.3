package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.List;

public class sprnsg {
   private List<sprfxg> spr_u2031_ = new ArrayList<>();

   public sprhwg spr_u06E9__u232D_/* $VF was: spr۩⌭ */() {
      return new sprhwg(this.spr_u2031_);
   }

   public sprnsg spr_u250A__u232E_/* $VF was: spr┊⌮ */(List<sprfxg> list) {
      this.spr_u2031_ = list;
      return this;
   }

   public sprnsg spr_u251A__u232D_/* $VF was: spr┚⌭ */(sprfxg... asprfxg) {
      int i;
      for (int j = i = 0; j != asprfxg.length; j = i) {
         sprfxg sprfxg = asprfxg[i];
         i++;
         this.spr_u2031_.add(sprfxg);
      }

      return this;
   }
}
