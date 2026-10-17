package com.spire.presentation.packages;

import java.util.Collections;
import java.util.Set;

public class sprwll extends sprdgl {
   private final int spr_u2031_;

   public sprwll(int i) {
      super(Collections.EMPTY_SET);
      this.spr_u2031_ = i;
   }

   public sprwll(int i, Set<String> set) {
      super(set);
      this.spr_u2031_ = i;
   }

   @Override
   public void spr_u258C__u2013_/* $VF was: spr▌– */(sprxq sprxq) {
      if (!this.spr_u253E__u246B_/* $VF was: spr┾⑫ */(sprxq.spr_u2156__u2013_/* $VF was: spr⅖– */())) {
         if (sprxq.spr_u233E__u2013_/* $VF was: spr⌾– */() < this.spr_u2031_) {
            throw new sprndl(
               new StringBuilder()
                  .insert(0, sprhym.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\r+\u001e0\u000b<H=\u0007<\u001by\u00066\u001cy\u0018+\u0007/\u0001=\ry"))
                  .append(this.spr_u2031_)
                  .append(sprwxo.spr_u2156__u201C_/* $VF was: spr⅖“ */("'\u001bn\rtYh\u001f'\nb\u001ar\u000bn\r~Yh\u0017k\u0000'"))
                  .append(sprxq.spr_u233E__u2013_/* $VF was: spr⌾– */())
                  .toString()
            );
         }
      }
   }
}
