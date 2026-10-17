package com.spire.presentation.packages;

import java.security.GeneralSecurityException;
import java.security.MessageDigest;

public class sprtjg implements sprlj {
   public final sprzlg spr_u2031_;

   public sprtjg(sprzlg sprzlg) {
      this.spr_u2031_ = sprzlg;
   }

   @Override
   public sprjj spr_u2013__u00AC_/* $VF was: spr–¬ */(sprddm sprddm) throws sprhjg {
      sprfog sprfog;
      try {
         MessageDigest messagedigest = sprzlg.spr_u203C__u2326_/* $VF was: spr‼⌦ */(this.spr_u2031_).spr_u2247__u2327_/* $VF was: spr≇⌧ */(sprddm);
         sprfog = new sprfog(messagedigest);
      } catch (GeneralSecurityException generalsecurityexception) {
         throw new sprhjg(
            new StringBuilder()
               .insert(0, sprvnd.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fE\tX\u001aI\u0003R\u0004\u001d\u0005SJN\u000fI\u001fMP\u001d"))
               .append(generalsecurityexception)
               .toString(),
            generalsecurityexception
         );
      }

      return new sprapg(this, sprddm, sprfog);
   }
}
