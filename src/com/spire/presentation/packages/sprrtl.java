package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Date;
import java.util.List;
import java.util.Set;

public class sprrtl implements sprjn {
   private sprzmm spr_u203C_;
   private sprhgm spr_u201D_;
   private sprxsm spr_u2031_;

   public boolean spr_u233C__u2327_/* $VF was: spr⌼⌧ */(sprhk sprhk) throws sprzwl {
      try {
         sprge sprge = sprhk.spr_u2013__u00AC_/* $VF was: spr–¬ */(this.spr_u203C_.spr_u2518__u203B_/* $VF was: spr┘※ */());
         OutputStream outputstream = sprge.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(this.spr_u203C_.spr_u2446__u21C6_/* $VF was: spr⑆⇆ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
         return sprge.spr_u2519_/* $VF was: spr┙ */(this.spr_u2046_/* $VF was: spr⁆ */());
      } catch (Exception exception) {
         throw new sprzwl(
            new StringBuilder()
               .insert(0, sprsqaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015J\u0013W\u0000F\u0019]\u001e\u0012\u0000@\u001fQ\u0015A\u0003[\u001eUPA\u0019UJ\u0012"))
               .append(exception)
               .toString(),
            exception
         );
      }
   }

   public sprrdm spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem sprlem) {
      return this.spr_u201D_ != null ? this.spr_u201D_.spr_u2550__u222D_/* $VF was: spr═∭ */(sprlem) : null;
   }

   public boolean spr_u2536__u201D_/* $VF was: spr┶” */() {
      return this.spr_u201D_ != null;
   }

   public Set spr_uFEFF__u2014__u2021_/* $VF was: spr﻿—‡ */() {
      return sprntl.spr_u258E__u2476_/* $VF was: spr▎⑶ */(this.spr_u201D_);
   }

   public sprlem spr_u215C__u21AE_/* $VF was: spr⅜↮ */() {
      return this.spr_u203C_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u250F_/* $VF was: spr┏ */();
   }

   @Override
   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u203C_.spr_u2018_/* $VF was: spr‘ */();
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_.spr_u201D_/* $VF was: spr” */().spr_u2122__u232E_/* $VF was: spr™⌮ */() + 1;
   }

   @Override
   public int hashCode() {
      return this.spr_u203C_.hashCode();
   }

   public Date spr_u2586__u21AE_/* $VF was: spr▆↮ */() {
      return sprntl.spr_u215C__u246B_/* $VF was: spr⅜⑫ */(this.spr_u2031_.spr_u2586__u21AE_/* $VF was: spr▆↮ */());
   }

   public sprtpl[] spr_u2529__u2031_/* $VF was: spr┩‱ */() {
      if (this.spr_u203C_.spr_u2529__u2031_/* $VF was: spr┩‱ */() == null) {
         return sprntl.spr_u201D_;
      }

      sprszm sprszm;
      if ((sprszm = this.spr_u203C_.spr_u2529__u2031_/* $VF was: spr┩‱ */()) == null) {
         return sprntl.spr_u201D_;
      }

      sprtpl[] asprtpl1 = new sprtpl[sprszm.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprtpl[] asprtpl = asprtpl1;

      int i;
      for (int j = i = 0; j != asprtpl.length; j = i) {
         int k = i;
         sprtpl sprtpl = new sprtpl(sprndm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i)));
         i++;
         asprtpl[k] = sprtpl;
      }

      return asprtpl;
   }

   public List spr_u322E__u20DE__u201D_/* $VF was: spr㈮⃞” */() {
      return sprntl.spr_u258B__u222E_/* $VF was: spr▋∮ */(this.spr_u201D_);
   }

   public sprqsl[] spr_u251E__u21A1_/* $VF was: spr┞↡ */() {
      sprszm sprszm;
      sprqsl[] asprqsl1 = new sprqsl[(sprszm = this.spr_u2031_.spr_u251E__u21A1_/* $VF was: spr┞↡ */()).spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprqsl[] asprqsl = asprqsl1;

      int i;
      for (int j = i = 0; j != asprqsl.length; j = i) {
         int k = i;
         sprqsl sprqsl = new sprqsl(sprvqm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprszm.spr_u2026__u222B_/* $VF was: spr…∫ */(i)));
         i++;
         asprqsl[k] = sprqsl;
      }

      return asprqsl;
   }

   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u203C_.spr_u2046_/* $VF was: spr⁆ */().spr_u222D__u21C6_/* $VF was: spr∭⇆ */();
   }

   public sprddm spr_u2440__u2500_/* $VF was: spr⑀─ */() {
      return this.spr_u203C_.spr_u2518__u203B_/* $VF was: spr┘※ */();
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprrtl)) {
         return false;
      }

      sprrtl sprrtl = (sprrtl)object;
      return this.spr_u203C_.equals(sprrtl.spr_u203C_);
   }

   public sprrtl(sprzmm sprzmm) {
      this.spr_u203C_ = sprzmm;
      this.spr_u2031_ = sprzmm.spr_u2446__u21C6_/* $VF was: spr⑆⇆ */();
      this.spr_u201D_ = sprhgm.spr_u2531__u201C_/* $VF was: spr┱“ */(sprzmm.spr_u2446__u21C6_/* $VF was: spr⑆⇆ */().spr_u2530__u21AE_/* $VF was: spr┰↮ */());
   }

   public byte[] spr_u2103__u21A0_/* $VF was: spr℃↠ */() {
      try {
         return this.spr_u203C_.spr_u2446__u21C6_/* $VF was: spr⑆⇆ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         return null;
      }
   }

   public Set spr_u2515__u2021_/* $VF was: spr┕‡ */() {
      return sprntl.spr_u250A__u2476_/* $VF was: spr┊⑶ */(this.spr_u201D_);
   }

   public sprool spr_u00B6__u21AE_/* $VF was: spr¶↮ */() {
      return new sprool(this.spr_u2031_.spr_u322E__u20DE__u21C7_/* $VF was: spr㈮⃞⇇ */());
   }
}
