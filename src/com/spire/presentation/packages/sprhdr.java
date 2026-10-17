package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;
import java.lang.reflect.InvocationTargetException;

public class sprhdr extends spragr {
   public sprtdr spr_u2020_ = sprtdr.spr_u2018_;
   public String spr_u2026_;
   public String spr_u203C_;
   private sprhfr spr_u201D_;
   private static sprvqz spr_u2031_;

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws InvocationTargetException, DocumentReadException, InstantiationException, IllegalAccessException {
      this.spr_u251F__u253A_/* $VF was: spr┟┺ */(sprhfr, "cBhvr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u201D_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("progress", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2020_ = sprtdr.spr_u2247__u253A_/* $VF was: spr≇┺ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2031_, "transition", "", -1));
      this.spr_u203C_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("filter", "", null);
      this.spr_u2026_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("prLst", "", null);
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "none";
      astring[1] = "in";
      astring[2] = "out";
      spr_u2031_ = new sprvqz(astring);
   }

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      this.spr_u252E__u2539_/* $VF was: spr┮┹ */(sprhfr, "cBhvr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u201D_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u201D_);
      }

      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2031_, "transition", "", this.spr_u2020_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfr.spr_u252E__u253B_/* $VF was: spr┮┻ */("filter", "", this.spr_u203C_);
      sprhfr.spr_u252E__u253B_/* $VF was: spr┮┻ */("prLst", "", this.spr_u2026_);
   }
}
