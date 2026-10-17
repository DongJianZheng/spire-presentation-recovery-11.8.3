package com.spire.presentation.packages;


import com.spire.presentation.packages.spra;
import com.spire.presentation.packages.sprage;
import com.spire.presentation.packages.sprald;
import com.spire.presentation.packages.sprard;
import com.spire.presentation.packages.sprbne;
import com.spire.presentation.packages.sprca;
import com.spire.presentation.packages.sprfdb;
import com.spire.presentation.packages.sprffb;
import com.spire.presentation.packages.sprfxa;
import com.spire.presentation.packages.sprgde;
import com.spire.presentation.packages.sprhle;
import com.spire.presentation.packages.sprlqd;
import com.spire.presentation.packages.sprlqe;
import com.spire.presentation.packages.sprlre;
import com.spire.presentation.packages.sprm;
import com.spire.presentation.packages.sproa;
import com.spire.presentation.packages.sproce;
import com.spire.presentation.packages.sprpcb;
import com.spire.presentation.packages.sprpgb;
import com.spire.presentation.packages.sprpse;
import com.spire.presentation.packages.sprql;
import com.spire.presentation.packages.sprsyd;
import com.spire.presentation.packages.sprzie;
import java.io.IOException;

public class sprjxa {
   private sprlre spr_u2031_ = new sprlre();

   public sprjxa spr_u2031__u203B_/* $VF was: spr‱※ */(sprfdb sprfdb) throws IOException {
      this.spr_u2031_.spr_u2557__u222B_/* $VF was: spr╗∫ */(new sproce(sprm.spr_u2503_, new sprlqe(new sprhle(sprfdb.spr_u2509__u201D_/* $VF was: spr┉” */()).spr_u2018_/* $VF was: spr‘ */())));
      return this;
   }

   public sprffb spr_u253D__u203B_/* $VF was: spr┽※ */(sprca sprca, char[] achar) throws sprfxa {
      sprzie sprzie = com.spire.presentation.packages.sprzie.spr_u2531__u201C_/* $VF was: spr┱“ */(new sprhle(this.spr_u2031_));

      byte[] abyte;
      try {
         abyte = sprzie.spr_u2018_/* $VF was: spr‘ */();
      } catch (IOException ioexception) {
         throw new sprfxa(
            new StringBuilder()
               .insert(0, sprald.spr_u2156__u201C_/* $VF was: spr⅖“ */("Z)N%C\"\u000f3@gJ)L(K\"\u000f\u0006Z3G\"A3F$N3J#|&I\"\u0015g"))
               .append(ioexception.getMessage())
               .toString(),
            ioexception
         );
      }

      sproce sproce = new sproce(sprm.spr_u2503_, new sprlqe(abyte));
      sprage sprage = null;
      if (sprca != null) {
         sprage = new sprpgb(sprca).spr_u2516__u2042_/* $VF was: spr┖⁂ */(achar, abyte);
      }

      sprgde sprgde = new sprgde(sproce, sprage);
      return new sprffb(sprgde);
   }

   public sprjxa spr_u251A__u2042_/* $VF was: spr┚⁂ */(sproa sproa, sprfdb[] asprfdb) throws IOException {
      sprlre sprlre = new sprlre();

      int i;
      for (int j = i = 0; j != asprfdb.length; j = i) {
         sprlre.spr_u2557__u222B_/* $VF was: spr╗∫ */(asprfdb[i++].spr_u2509__u201D_/* $VF was: spr┉” */());
      }

      return this.spr_u222B__u203B_/* $VF was: spr∫※ */(sproa, new sprhle(sprlre));
   }

   public sprjxa spr_u25D0__u2042_/* $VF was: spr◐⁂ */(sproa sproa, sprfdb sprfdb) throws IOException {
      return this.spr_u222B__u203B_/* $VF was: spr∫※ */(sproa, new sprpse(sprfdb.spr_u2509__u201D_/* $VF was: spr┉” */()));
   }

   private /* synthetic */ sprjxa spr_u222B__u203B_(sproa arg0, sprbne arg1) throws IOException {
        sprsyd sprsyd2 = new sprsyd();
        try {
            this.spr_u2031_.spr_u2557__u222B_((spra)sprsyd2.spr_u2585__u21A1_((sprql)new sprard(arg1.spr_u2018_()), arg0).spr_u2509__u201D_());
            return this;
        }
        catch (sprlqd sprlqd2) {
            throw new sprpcb(sprlqd2.getMessage(), sprlqd2.getCause());
        }
    }
}
