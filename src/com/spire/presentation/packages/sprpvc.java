package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class sprpvc extends sprazc {
   private List spr_u2031_;

   public List spr_u2529__u2031_/* $VF was: spr┩‱ */() {
      return Collections.unmodifiableList(this.spr_u2031_);
   }

   public sprpvc(spreue spreue) throws sprcbd {
      super(spreue);
      sprmpe[] asprmpe;
      if ((asprmpe = spreue.spr_u2529__u2031_/* $VF was: spr┩‱ */()) == null) {
         throw new sprcbd(sprjej.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\tX\fI:j*~,oq\u007f>o>5<~-o,;,s0n3\u007f\u007fy:;,k:x6}6~;;9t-;\tK\u0014X\u007fh:i)r<~"));
      }

      this.spr_u2031_ = new ArrayList(asprmpe.length);

      int i;
      for (int j = i = 0; j != asprmpe.length; j = i) {
         this.spr_u2031_.add(new sprrxc(asprmpe[i++]));
      }
   }
}
