package com.spire.presentation.drawing.timeline;

import com.spire.presentation.DocumentReadException;
import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprcyq;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprvqz;
import java.lang.reflect.InvocationTargetException;

public class TimeNodeMedia extends TimeNode {
   public float spr_u2018_;
   public sprcyq spr_u2020_ = new sprcyq();
   public boolean spr_u2026_;
   public static sprvqz spr_u203C_;
   public boolean spr_u201D_;
   public long spr_u2031_;

   public void spr_u2517__u2539_/* $VF was: spr┗┹ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);
      this.spr_u2514__u2539_/* $VF was: spr└┹ */(sprhfrx, "cTn", s1);
      this.spr_u2020_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx, "tgtEl", s1);
      sprhfrx.spr_u2013__u253C_/* $VF was: spr–┼ */("vol", "", this.spr_u2018_ * 100.0F, 50.0F);
      sprhfrx.spr_u258B__u253A_/* $VF was: spr▋┺ */("mute", "", this.spr_u2026_, false);
      sprhfrx.spr_u2512__u253B_/* $VF was: spr┒┻ */("numSld", "", this.spr_u2031_ & 4294967295L, 1L);
      sprhfrx.spr_u258B__u253A_/* $VF was: spr▋┺ */("showWhenStopped", "", this.spr_u201D_, true);
   }

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
   }

   public TimeNodeMedia() {
      this.spr_u2018_ = 0.5F;
      this.spr_u2026_ = false;
      this.spr_u2031_ = 1L;
      this.spr_u201D_ = true;
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws InvocationTargetException, DocumentReadException, InstantiationException, IllegalAccessException {
   }

   public void spr_u2511__u2539_/* $VF was: spr┑┹ */(sprhfr sprhfr, String s, String s1) throws InvocationTargetException, DocumentReadException, InstantiationException, IllegalAccessException {
      sprhfr sprhfrx;
      sprhfr sprhfrxx = sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1);
      this.spr_u250A__u253A_/* $VF was: spr┊┺ */(sprhfrx, "cTn", s1);
      this.spr_u2020_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("tgtEl", s1));
      this.spr_u2018_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("vol", "", 50.0F) / 100.0F;
      this.spr_u2026_ = sprhfrx.spr_u00AE__u253C_/* $VF was: spr®┼ */("mute", "", false);
      this.spr_u2031_ = sprhfrx.spr_u252D__u253B_/* $VF was: spr┭┻ */("numSld", "", 1L);
      this.spr_u201D_ = sprhfrxx.spr_u00AE__u253C_/* $VF was: spr®┼ */("showWhenStopped", "", true);
   }

   @Override
   public boolean spr_u250E__u253A_/* $VF was: spr┎┺ */(spralq spralq) {
      return this.spr_u2020_.spr_u2526__u253A_/* $VF was: spr┦┺ */(spralq) && super.spr_u250E__u253A_/* $VF was: spr┎┺ */(spralq);
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "none";
      astring[1] = "always";
      spr_u203C_ = new sprvqz(astring);
   }
}
