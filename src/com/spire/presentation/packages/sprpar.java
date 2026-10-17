package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;
import com.spire.presentation.drawing.timeline.TimeNodeMedia;
import java.lang.reflect.InvocationTargetException;

public class sprpar extends TimeNodeMedia {
   public boolean spr_u2031_ = false;

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      this.spr_u2517__u2539_/* $VF was: spr┗┹ */(sprhfr, "cMediaNode", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("fullScrn", "", this.spr_u2031_, false);
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws IllegalAccessException, DocumentReadException, InstantiationException, InvocationTargetException {
      this.spr_u2511__u2539_/* $VF was: spr┑┹ */(sprhfr, "cMediaNode", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2031_ = sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("fullScrn", "", false);
   }
}
