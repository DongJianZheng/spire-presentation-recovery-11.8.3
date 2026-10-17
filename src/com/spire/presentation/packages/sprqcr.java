package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;
import java.lang.reflect.InvocationTargetException;

public class sprqcr extends spragr {
   public float spr_u203C_ = Float.NaN;
   public float spr_u201D_;
   public float spr_u2031_ = Float.NaN;

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      this.spr_u252E__u2539_/* $VF was: spr┮┹ */(sprhfr, "cBhvr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("by", "", this.spr_u203C_, Float.NaN);
      sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("from", "", this.spr_u2031_, Float.NaN);
      sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("to", "", this.spr_u201D_, Float.NaN);
   }

   public sprqcr() {
      this.spr_u201D_ = Float.NaN;
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws InvocationTargetException, DocumentReadException, InstantiationException, IllegalAccessException {
      this.spr_u251F__u253A_/* $VF was: spr┟┺ */(sprhfr, "cBhvr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u203C_ = sprhfr.spr_u21A1__u253B_/* $VF was: spr↡┻ */("by", "", Float.NaN);
      this.spr_u2031_ = sprhfr.spr_u25A4__u253A_/* $VF was: spr▤┺ */("from", "", Float.NaN);
      this.spr_u201D_ = sprhfr.spr_u25A4__u253A_/* $VF was: spr▤┺ */("to", "", Float.NaN);
   }
}
