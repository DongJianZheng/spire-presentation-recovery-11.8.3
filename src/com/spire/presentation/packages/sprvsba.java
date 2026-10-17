package com.spire.presentation.packages;

import java.lang.reflect.InvocationTargetException;

public class sprvsba {
   public String spr_u2020_;
   public sprhfr spr_u2026_;
   public String spr_u203C_;
   public static String spr_u201D_ = "pt";
   public int spr_u2031_;

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      sprhfr.spr_u3027__u253B_/* $VF was: spr〧┻ */("idx", "", this.spr_u2031_);
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("formatCode", "", this.spr_u2020_, "");
      if (!sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(this.spr_u203C_)) {
         this.spr_u2026_ = new sprhfr("c", "v", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprhfr.spr_u25D0__u253A_/* $VF was: spr◐┺ */());
         this.spr_u2026_.spr_u2517__u253B_/* $VF was: spr┗┻ */(this.spr_u203C_);
      }

      if (this.spr_u2026_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2026_);
      }
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u201D_, sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */())) != null) {
         sprhfr = sprhfrx;
      }

      this.spr_u2031_ = sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("idx", "", 0);
      this.spr_u2020_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("formatCode");
      if (this.spr_u2020_.equals("")) {
         this.spr_u2020_ = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */(sprxmf.spr_u2156__u201C_/* $VF was: spr⅖“ */("n/kz\u007fxlaNzip"));
      }

      this.spr_u2026_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("v", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u203C_ = this.spr_u2026_.spr_u201D__u253B_/* $VF was: spr”┻ */();
   }
}
