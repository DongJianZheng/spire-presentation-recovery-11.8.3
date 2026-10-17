package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;
import java.util.Date;
import java.util.List;
import java.util.Set;

public class sprcwd {
   private sprszd spr_u203C_;
   private sprsce spr_u201D_;
   private sprige spr_u2031_;

   public spryyd spr_u00B6__u21AE_/* $VF was: spr¶↮ */() {
      return new spryyd(this.spr_u2031_.spr_u322E__u20DE__u21C7_/* $VF was: spr㈮⃞⇇ */());
   }

   public Set spr_uFEFF__u2014__u2021_/* $VF was: spr﻿—‡ */() {
      return sprlzd.spr_u2102__u21AE_/* $VF was: sprℂ↮ */(this.spr_u203C_);
   }

   public boolean spr_u2536__u201D_/* $VF was: spr┶” */() {
      return this.spr_u203C_ != null;
   }

   public Set spr_u2515__u2021_/* $VF was: spr┕‡ */() {
      return sprlzd.spr_u2446__u21AE_/* $VF was: spr⑆↮ */(this.spr_u203C_);
   }

   @Override
   public boolean equals(Object object) {
      if (object == this) {
         return true;
      }

      if (!(object instanceof sprcwd)) {
         return false;
      }

      sprcwd sprcwd = (sprcwd)object;
      return this.spr_u201D_.equals(sprcwd.spr_u201D_);
   }

   @Override
   public int hashCode() {
      return this.spr_u201D_.hashCode();
   }

   public byte[] spr_u2103__u21A0_/* $VF was: spr℃↠ */() {
      try {
         return this.spr_u201D_.spr_u2446__u21C6_/* $VF was: spr⑆⇆ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER");
      } catch (IOException ioexception) {
         return null;
      }
   }

   public sprspd[] spr_u251E__u21A1_/* $VF was: spr┞↡ */() {
      sprbne sprbne;
      sprspd[] asprspd1 = new sprspd[(sprbne = this.spr_u2031_.spr_u251E__u21A1_/* $VF was: spr┞↡ */()).spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprspd[] asprspd = asprspd1;

      int i;
      for (int j = i = 0; j != asprspd.length; j = i) {
         int k = i;
         sprspd sprspd = new sprspd(sprpje.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i)));
         i++;
         asprspd[k] = sprspd;
      }

      return asprspd;
   }

   public List spr_u322E__u20DE__u201D_/* $VF was: spr㈮⃞” */() {
      return sprlzd.spr_u244A__u201D_/* $VF was: spr⑊” */(this.spr_u203C_);
   }

   public boolean spr_u2557__u2042_/* $VF was: spr╗⁂ */(sprja sprja) throws sprbud {
      try {
         sprga sprga = sprja.spr_u2446_/* $VF was: spr⑆ */(this.spr_u201D_.spr_u2518__u203B_/* $VF was: spr┘※ */());
         OutputStream outputstream = sprga.spr_u233C_/* $VF was: spr⌼ */();
         outputstream.write(this.spr_u201D_.spr_u2446__u21C6_/* $VF was: spr⑆⇆ */().spr_u2339__u201C_/* $VF was: spr⌹“ */("DER"));
         outputstream.close();
         return sprga.spr_u2519_/* $VF was: spr┙ */(this.spr_u2046_/* $VF was: spr⁆ */());
      } catch (Exception exception) {
         throw new sprbud(
            new StringBuilder().insert(0, sprogb.spr_u2156__u201C_/* $VF was: spr⅖“ */("4m2p!a8z?5!g>v4f\"|?rqf8rk5")).append(exception).toString(), exception
         );
      }
   }

   public sprcyd[] spr_u2529__u2031_/* $VF was: spr┩‱ */() {
      if (this.spr_u201D_.spr_u2529__u2031_/* $VF was: spr┩‱ */() == null) {
         return sprlzd.spr_u203C_;
      }

      sprbne sprbne;
      if ((sprbne = this.spr_u201D_.spr_u2529__u2031_/* $VF was: spr┩‱ */()) == null) {
         return sprlzd.spr_u203C_;
      }

      sprcyd[] asprcyd1 = new sprcyd[sprbne.spr_u2339_/* $VF was: spr⌹ */()];
      boolean flag = true;
      sprcyd[] asprcyd = asprcyd1;

      int i;
      for (int j = i = 0; j != asprcyd.length; j = i) {
         int k = i;
         sprcyd sprcyd = new sprcyd(sprcge.spr_u2531__u201C_/* $VF was: spr┱“ */(sprbne.spr_u2026__u222B_/* $VF was: spr…∫ */(i)));
         i++;
         asprcyd[k] = sprcyd;
      }

      return asprcyd;
   }

   public int spr_u201D_/* $VF was: spr” */() {
      return this.spr_u2031_.spr_u201D_/* $VF was: spr” */().spr_u2540_/* $VF was: spr╀ */().intValue() + 1;
   }

   public Date spr_u2586__u21AE_/* $VF was: spr▆↮ */() {
      return sprlzd.spr_u2021__u21C7_/* $VF was: spr‡⇇ */(this.spr_u2031_.spr_u2586__u21AE_/* $VF was: spr▆↮ */());
   }

   public sprcwd(sprsce sprsce) {
      this.spr_u201D_ = sprsce;
      this.spr_u2031_ = sprsce.spr_u2446__u21C6_/* $VF was: spr⑆⇆ */();
      this.spr_u203C_ = sprszd.spr_u2531__u201C_/* $VF was: spr┱“ */(sprsce.spr_u2446__u21C6_/* $VF was: spr⑆⇆ */().spr_u2530__u21AE_/* $VF was: spr┰↮ */());
   }

   public sprtzd spr_u215C__u21AE_/* $VF was: spr⅜↮ */() {
      return this.spr_u201D_.spr_u2518__u203B_/* $VF was: spr┘※ */().spr_u250F_/* $VF was: spr┏ */();
   }

   public byte[] spr_u2018_/* $VF was: spr‘ */() throws IOException {
      return this.spr_u201D_.spr_u2018_/* $VF was: spr‘ */();
   }

   public sprtie spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd sprtzd) {
      return this.spr_u203C_ != null ? this.spr_u203C_.spr_u2530__u201D_/* $VF was: spr┰” */(sprtzd) : null;
   }

   public byte[] spr_u2046_/* $VF was: spr⁆ */() {
      return this.spr_u201D_.spr_u2046_/* $VF was: spr⁆ */().spr_u00A7__u00AC_/* $VF was: spr§¬ */();
   }
}
