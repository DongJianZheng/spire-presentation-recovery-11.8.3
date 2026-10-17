package com.spire.presentation.packages;

import java.io.IOException;

public class sprwlg implements sprhk {
   public final sprwhg spr_u201D_;
   public final sprtpl spr_u2031_;

   @Override
   public boolean spr_u251E_/* $VF was: spr┞ */() {
      return true;
   }

   public sprwlg(sprwhg sprwhg, sprtpl sprtpl) {
      this.spr_u201D_ = sprwhg;
      this.spr_u2031_ = sprtpl;
   }

   @Override
   public sprge spr_u2013__u00AC_/* $VF was: spr–¬ */(sprddm sprddm) throws sprhjg {
      try {
         spryye spryye = this.spr_u201D_.spr_u21A0__u232B_/* $VF was: spr↠⌫ */(this.spr_u2031_.spr_u2503__u203B_/* $VF was: spr┃※ */());
         sprljg sprljg = sprwhg.spr_u252B__u232B_/* $VF was: spr┫⌫ */(this.spr_u201D_, sprddm, spryye);
         return new sprdhg(sprddm, sprljg);
      } catch (IOException ioexception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, spruab.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0016q\u0010l\u0003}\u001af\u001d)\u001cgSz\u0016}\u0006yI)"))
               .append(ioexception)
               .toString(),
            ioexception
         );
      }
   }

   @Override
   public sprtpl spr_u2514_/* $VF was: spr└ */() {
      return this.spr_u2031_;
   }
}
