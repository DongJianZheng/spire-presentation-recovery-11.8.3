package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;
import com.spire.presentation.TriState;
import com.spire.presentation.drawing.timeline.TimeNode;
import java.lang.reflect.InvocationTargetException;

public class sprcfr extends TimeNode {
   public static sprvqz spr_u00B6_;
   public static sprvqz spr_u201C_;
   public sprcdr spr_u201C__sprcdr_;
   public spriwq spr_u2018_;
   public String spr_u2018__String_;
   public sprvfr spr_u2020_;
   public TriState spr_u2026_;
   public sprvfr spr_u201D_ = new sprvfr();
   public sprfyq spr_u2031_;

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "none";
      astring[1] = "skipTimed";
      spr_u00B6_ = new sprvqz(astring);
      astring = new String[2];
      flag = true;
      astring[0] = "none";
      astring[1] = "seek";
      spr_u201C_ = new sprvqz(astring);
   }

   @Override
   public boolean spr_u250E__u253A_/* $VF was: spr┎┺ */(spralq spralq) {
      return this.spr_u201D_.spr_u250E__u253A_/* $VF was: spr┎┺ */(spralq) && this.spr_u2020_.spr_u250E__u253A_/* $VF was: spr┎┺ */(spralq) && super.spr_u250E__u253A_/* $VF was: spr┎┺ */(spralq);
   }

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      this.spr_u2514__u2539_/* $VF was: spr└┹ */(sprhfr, "cTn", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr, "prevCondLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2020_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr, "nextCondLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      sprhfr.spr_u3004__u253B_/* $VF was: spr〄┻ */("concurrent", "", this.spr_u2026_);
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u00B6_, "prevAc", "", this.spr_u2018_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u201C_, "nextAc", "", this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */(), -1);
   }

   public sprcfr() {
      this.spr_u2020_ = new sprvfr();
      this.spr_u2026_ = TriState.NULL;
      this.spr_u2018_ = spriwq.spr_u2020_;
      this.spr_u2031_ = sprfyq.spr_u2020_;
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws InvocationTargetException, DocumentReadException, InstantiationException, IllegalAccessException {
      this.spr_u250A__u253A_/* $VF was: spr┊┺ */(sprhfr, "cTn", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr, "prevCondLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2020_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr, "nextCondLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2026_ = sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("concurrent", "");
      this.spr_u2018_ = spriwq.spr_u3180__u2539_/* $VF was: sprㆀ┹ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u00B6_, "prevAc", "", -1));
      this.spr_u2031_ = sprfyq.spr_u3181__u2539_/* $VF was: sprㆁ┹ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201C_, "nextAc", "", -1));
   }
}
