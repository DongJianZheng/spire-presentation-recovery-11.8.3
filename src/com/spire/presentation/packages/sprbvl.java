package com.spire.presentation.packages;

import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;

public class sprbvl {
   private List spr_u203C_ = new ArrayList();
   private sprhgm spr_u201D_ = null;
   private sprool spr_u2031_;

   public sprbvl spr_u2519__u2476_/* $VF was: spr┙⑶ */(sprhgm sprhgm) {
      this.spr_u201D_ = sprhgm;
      return this;
   }

   public sprbvl spr_u224C__u2500_/* $VF was: spr≌─ */(spriol spriol, sprvw sprvw) {
      this.spr_u2512__u2476_/* $VF was: spr┒⑶ */(spriol, sprvw, new Date(), null, null);
      return this;
   }

   public sprbvl spr_u2512__u2476_/* $VF was: spr┒⑶ */(spriol spriol, sprvw sprvw, Date date, Date date1, sprhgm sprhgm) {
      this.spr_u203C_.add(new sprdol(spriol, sprvw, date, date1, sprhgm));
      return this;
   }

   public sprrtl spr_u2539__u2476_/* $VF was: spr┹⑶ */(sprcf sprcf, sprtpl[] asprtpl, Date date) throws sprzwl {
      Iterator iterator = this.spr_u203C_.iterator();
      sprrvm sprrvmx = new sprrvm();

      for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
         try {
            sprrvmx.spr_u2153__u2502_/* $VF was: spr⅓│ */(((sprdol)iterator.next()).spr_u2583__u21AE_/* $VF was: spr▃↮ */());
         } catch (Exception exception1) {
            throw new sprzwl(
               sprveda.spr_u2156__u201C_/* $VF was: spr⅖“ */("B\u0018D\u0005W\u0014N\u000fI@D\u0012B\u0001S\tI\u0007\u00072B\u0011R\u0005T\u0014"), exception1
            );
         }
      }

      sprxsm sprxsm = new sprxsm(this.spr_u2031_.spr_u201C_/* $VF was: spr“ */(), new sprjfn(date), new sprcen(sprrvmx), this.spr_u201D_);

      sprdye sprdye;
      try {
         OutputStream outputstream = sprcf.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(sprxsm.spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
         sprdye = new sprdye(sprcf.spr_u2046_/* $VF was: spr⁆ */());
      } catch (Exception exception) {
         throw new sprzwl(
            new StringBuilder()
               .insert(
                  0,
                  sprycga.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "\u0010D\u0016Y\u0005H\u001cS\u001b\u001c\u0005N\u001a_\u0010O\u0006U\u001b[Uh\u0017O'Y\u0004I\u0010O\u0001\u0006U"
                  )
               )
               .append(exception.getMessage())
               .toString(),
            exception
         );
      }

      sprddm sprddm = sprcf.spr_u250C_/* $VF was: spr┌ */();
      sprcen sprcen = null;
      if (asprtpl != null && asprtpl.length > 0) {
         sprrvm sprrvmx__local69_17 = new sprrvm();

         int i;
         for (int j = i = 0; j != asprtpl.length; j = i) {
            sprrvmx__local69_17.spr_u2153__u2502_/* $VF was: spr⅓│ */(asprtpl[i++].spr_u2509__u201D_/* $VF was: spr┉” */());
         }

         sprcen = new sprcen(sprrvmx__local69_17);
      }

      return new sprrtl(new sprzmm(sprxsm, sprddm, sprdye, sprcen));
   }

   public sprbvl(sprvhm sprvhm, sprjj sprjj) throws sprzwl {
      this.spr_u2031_ = new sprool(sprvhm, sprjj);
   }

   public sprbvl spr_u253E__u2476_/* $VF was: spr┾⑶ */(spriol spriol, sprvw sprvw, sprhgm sprhgm) {
      this.spr_u2512__u2476_/* $VF was: spr┒⑶ */(spriol, sprvw, new Date(), null, sprhgm);
      return this;
   }

   public sprbvl spr_u2541__u2476_/* $VF was: spr╁⑶ */(spriol spriol, sprvw sprvw, Date date, Date date1) {
      this.spr_u2512__u2476_/* $VF was: spr┒⑶ */(spriol, sprvw, date, date1, null);
      return this;
   }

   public sprbvl spr_u232C__u2476_/* $VF was: spr⌬⑶ */(spriol spriol, sprvw sprvw, Date date, sprhgm sprhgm) {
      this.spr_u2512__u2476_/* $VF was: spr┒⑶ */(spriol, sprvw, new Date(), date, sprhgm);
      return this;
   }

   public sprbvl(sprool sprool) {
      this.spr_u2031_ = sprool;
   }
}
