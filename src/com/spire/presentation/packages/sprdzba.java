package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprdzba {
   public static String spr_u2020_ = "geography";
   private String spr_u2026_;
   private String spr_u203C_;
   private String spr_u201D_;
   private sprtaca spr_u2031_;

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u2020_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u203C_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("cultureLanguage");
      this.spr_u201D_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("cultureRegion");
      this.spr_u2026_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("attribution");
      if (sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("geoCache", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()) != null) {
         this.spr_u2031_ = new sprtaca();
         this.spr_u2031_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u2020_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("cultureLanguage", this.spr_u203C_);
      sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("cultureRegion", this.spr_u201D_);
      sprhfr.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("attribution", this.spr_u2026_);
      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      }
   }
}
