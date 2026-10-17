package com.spire.presentation.packages;

import java.io.OutputStream;

public class spryyd {
   public static final sprije spr_u201D_ = new sprije(sprdh.spr_u00A9_, sprume.spr_u201D_);
   public sprkae spr_u2031_;

   @Override
   public int hashCode() {
      return this.spr_u2031_.hashCode();
   }

   public spryyd(spruhe spruhe) {
      this.spr_u2031_ = new sprkae(spruhe);
   }

   @Override
   public boolean equals(Object object) {
      if (!(object instanceof spryyd)) {
         return false;
      }

      spryyd spryyd = (spryyd)object;
      return this.spr_u2031_.equals(spryyd.spr_u2031_);
   }

   public sprkae spr_u222E__u201C_/* $VF was: spr∮“ */() {
      return this.spr_u2031_;
   }

   public spryyd(sprkae sprkae) {
      this.spr_u2031_ = sprkae;
   }

   public spryyd(sprdce sprdce, sprpa sprpa) throws sprbud {
      try {
         if (!sprpa.spr_u250C_/* $VF was: spr┌ */().equals(spr_u201D_)) {
            throw new IllegalArgumentException(sprnql.spr_u2156__u201C_/* $VF was: spr⅖“ */(")l*{fQ\u000eCk3fa'lf`#\"3q#ffu/v.\"\u0014g5r\u000fF"));
         }

         OutputStream outputstream = sprpa.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(sprdce.spr_u2153__u21A0_/* $VF was: spr⅓↠ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */());
         outputstream.close();
         this.spr_u2031_ = new sprkae(new sprlqe(sprpa.spr_u2525_/* $VF was: spr┥ */()));
      } catch (Exception exception) {
         throw new sprbud(
            new StringBuilder().insert(0, sprriq.spr_u2156__u201C_/* $VF was: spr⅖“ */("~DaTbSc\u0016mDkWz_`Q.\u007fJ\f.")).append(exception).toString(), exception
         );
      }
   }
}
