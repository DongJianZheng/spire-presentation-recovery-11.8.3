package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;
import java.lang.reflect.InvocationTargetException;

public class sprefr extends spragr {
   public spryvq spr_u00A7_ = spryvq.spr_u201D_;
   public sprhfr spr_u2046_;
   public static sprvqz spr_u2122_;
   public float spr_u2021_;
   public sprhbr spr_u2022_ = sprhbr.spr_u201D_;
   public sprhfr spr_u00AE_;
   public sprhfr spr_u00A9_;
   public String spr_u2019_;
   public static sprvqz spr_u2026_;
   public String spr_u203C_;
   public sprhfr spr_u2031_;

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "parent";
      astring[1] = "layout";
      spr_u2122_ = new sprvqz(astring);
      astring = new String[2];
      flag = true;
      astring[0] = "relative";
      astring[1] = "fixed";
      spr_u2026_ = new sprvqz(astring);
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws InvocationTargetException, DocumentReadException, InstantiationException, IllegalAccessException {
      this.spr_u251F__u253A_/* $VF was: spr┟┺ */(sprhfr, "cBhvr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2046_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("by", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u00AE_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("from", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u00A9_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("to", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2031_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("rCtr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u00A7_ = spryvq.spr_u2535__u2539_/* $VF was: spr┵┹ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2122_, "origin", "", -1));
      this.spr_u203C_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("path", "", null);
      this.spr_u2022_ = sprhbr.spr_u2502__u2539_/* $VF was: spr│┹ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2026_, "pathEditMode", "", -1));
      this.spr_u2021_ = sprhfr.spr_u25A4__u253A_/* $VF was: spr▤┺ */("rAng", "", Float.NaN);
      this.spr_u2019_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("ptsTypes", "", null);
   }

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      this.spr_u252E__u2539_/* $VF was: spr┮┹ */(sprhfr, "cBhvr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u2046_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2046_);
      }

      if (this.spr_u00AE_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u00AE_);
      }

      if (this.spr_u00A9_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u00A9_);
      }

      if (this.spr_u2031_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u2031_);
      }

      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2122_, "origin", "", this.spr_u00A7_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfr.spr_u252E__u253B_/* $VF was: spr┮┻ */("path", "", this.spr_u203C_);
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2026_, "pathEditMode", "", this.spr_u2022_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfr.spr_u257A__u253B_/* $VF was: spr╺┻ */("rAng", "", this.spr_u2021_, Float.NaN);
      sprhfr.spr_u252E__u253B_/* $VF was: spr┮┻ */("ptsTypes", "", this.spr_u2019_);
   }

   public sprefr() {
      this.spr_u2021_ = Float.NaN;
   }
}
