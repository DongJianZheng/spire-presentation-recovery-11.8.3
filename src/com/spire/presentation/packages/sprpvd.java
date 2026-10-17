package com.spire.presentation.packages;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class sprpvd {
   private List spr_u203C_ = new ArrayList();
   private spryyd spr_u201D_;
   private sprszd spr_u2031_ = null;

   public sprpvd spr_u2519__u21A0_/* $VF was: spr┙↠ */(sprfzd sprfzd, sprdi sprdi, Date date, Date date1, sprszd sprszd) {
      this.spr_u203C_.add(new sprcod(this, sprfzd, sprdi, date, date1, sprszd));
      return this;
   }

   public sprpvd spr_u322C__u20DD__u21A1_/* $VF was: spr㈬⃝↡ */(sprfzd sprfzd, sprdi sprdi) {
      this.spr_u203C_.add(new sprcod(this, sprfzd, sprdi, new Date(), null, null));
      return this;
   }

   public sprcwd spr_u2504__u21A0_/* $VF was: spr┄↠ */(sprqa sprqa, sprcyd[] asprcyd, Date date) throws sprbud {
      Iterator iterator = this.spr_u203C_.iterator();
      sprlre sprlrex = new sprlre();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         try {
            sprlrex.spr_u2557__u222B_/* $VF was: spr╗∫ */(((sprcod)iterator.next()).spr_u2583__u21AE_/* $VF was: spr▃↮ */());
         } catch (Exception exception1) {
            throw new sprbud(sprhzo.spr_u2156__u201C_/* $VF was: spr⅖“ */(".\u000e(\u0013;\u0002\"\u0019%V(\u0004.\u0017?\u001f%\u0011k$.\u0007>\u00138\u0002"), exception1);
         }
      }

      sprige sprige = new sprige(this.spr_u201D_.spr_u222E__u201C_/* $VF was: spr∮“ */(), new sprrpe(date), new sprpse(sprlrex), this.spr_u2031_);

      sprmra sprmra;
      try {
         OutputStream outputstream = sprqa.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(sprige.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
         sprmra = new sprmra(sprqa.spr_u2046_/* $VF was: spr⁆ */());
      } catch (Exception exception) {
         throw new sprbud(
            new StringBuilder()
               .insert(0, sprkrl.spr_u2156__u201C_/* $VF was: spr⅖“ */("781%\"4;/<`\"2=#73!)<'r\u0014\u0010\u0013\u0000%#573&zr"))
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      sprije sprije = sprqa.spr_u250C_/* $VF was: spr┌ */();
      sprpse sprpse = null;
      if (asprcyd != null && asprcyd.length > 0) {
         sprlre sprlrex__local57_17 = new sprlre();

         int i;
         for (int j = i = 0; j != asprcyd.length; j = i) {
            sprlrex__local57_17.spr_u2557__u222B_/* $VF was: spr╗∫ */(asprcyd[i++].spr_u2509__u201D_/* $VF was: spr┉” */());
         }

         sprpse = new sprpse(sprlrex__local57_17);
      }

      return new sprcwd(new sprsce(sprige, sprije, sprmra, sprpse));
   }

   public sprpvd(spryyd spryyd) {
      this.spr_u201D_ = spryyd;
   }

   public sprpvd spr_u25A1__u21A0_/* $VF was: spr□↠ */(sprfzd sprfzd, sprdi sprdi, Date date, sprszd sprszd) {
      this.spr_u203C_.add(new sprcod(this, sprfzd, sprdi, new Date(), date, sprszd));
      return this;
   }

   public sprpvd spr_u3181__u21A1_/* $VF was: sprㆁ↡ */(sprfzd sprfzd, sprdi sprdi, sprszd sprszd) {
      this.spr_u203C_.add(new sprcod(this, sprfzd, sprdi, new Date(), null, sprszd));
      return this;
   }

   public sprpvd spr_u00B6__u21A0_/* $VF was: spr¶↠ */(sprszd sprszd) {
      this.spr_u2031_ = sprszd;
      return this;
   }

   public sprpvd(sprdce sprdce, sprpa sprpa) throws sprbud {
      this.spr_u201D_ = new spryyd(sprdce, sprpa);
   }
}
