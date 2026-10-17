package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprlnba {
   public String spr_u201D_;
   public int spr_u2031_;

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      this.spr_u2031_ = sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("numFmtId", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */(), 0);
      if (this.spr_u2031_ == 0) {
         this.spr_u2031_ = Integer.parseInt(sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("numFmtId"));
      }

      this.spr_u201D_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("formatCode");
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("numFmt", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      sprhfr.spr_u3027__u253B_/* $VF was: spr〧┻ */("numFmtId", "", this.spr_u2031_);
      sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("formatCode", this.spr_u201D_);
   }
}
