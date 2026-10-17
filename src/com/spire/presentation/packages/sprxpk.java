package com.spire.presentation.packages;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class sprxpk extends sprblk {
   private List spr_u2031_;

   public sprxpk(sprirm sprirm) throws sprpfk {
      super(sprirm);
      sprfqm[] asprfqm;
      if ((asprfqm = sprirm.spr_u2529__u2031_/* $VF was: spr┩‱ */()) == null) {
         throw new sprpfk(
            sprboc.spr_u2156__u201C_/* $VF was: spr⅖“ */("xl\u007fin_MOYIH\u0014X[H[\u0012YYHHI\u001cITUIVX\u001a^_\u001cIL__SZSY^\u001c\\SH\u001cllq\u007f\u001aO_NLUYY")
         );
      }

      this.spr_u2031_ = new ArrayList(asprfqm.length);

      int i;
      for (int j = i = 0; j != asprfqm.length; j = i) {
         this.spr_u2031_.add(new sprcik(asprfqm[i++]));
      }
   }

   public List spr_u2529__u2031_/* $VF was: spr┩‱ */() {
      return Collections.unmodifiableList(this.spr_u2031_);
   }
}
