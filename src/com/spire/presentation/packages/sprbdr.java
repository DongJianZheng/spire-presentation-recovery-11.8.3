package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;
import java.lang.reflect.InvocationTargetException;

public class sprbdr extends spragr {
   public String spr_u2022_;
   public sprker spr_u00AE_;
   public sprfer spr_u00A9_ = sprfer.spr_u2031_;
   public String spr_u2019_;
   public String spr_u2026_;
   public sprhfr spr_u203C_;
   private static sprvqz spr_u201D_;
   private static sprvqz spr_u2031_;

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "discrete";
      astring[1] = "lin";
      astring[2] = "fmla";
      spr_u201D_ = new sprvqz(astring);
      astring = new String[3];
      flag = true;
      astring[0] = "str";
      astring[1] = "num";
      astring[2] = "clr";
      spr_u2031_ = new sprvqz(astring);
   }

   public sprbdr() {
      this.spr_u00AE_ = sprker.spr_u201D_;
   }

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws InvocationTargetException, DocumentReadException, InstantiationException, IllegalAccessException {
      this.spr_u251F__u253A_/* $VF was: spr┟┺ */(sprhfr, "cBhvr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u203C_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("tavLst", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2022_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("by", "", null);
      this.spr_u2026_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("from", "", null);
      this.spr_u2019_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("to", "", null);
      this.spr_u00AE_ = sprker.spr_u21A0__u253A_/* $VF was: spr↠┺ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u201D_, "calcmode", "", -1));
      this.spr_u00A9_ = sprfer.spr_u258E__u2539_/* $VF was: spr▎┹ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2031_, "valueType", "", -1));
   }

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      this.spr_u252E__u2539_/* $VF was: spr┮┹ */(sprhfr, "cBhvr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u203C_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u203C_);
      }

      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("by", "", this.spr_u2022_, "");
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("from", "", this.spr_u2026_, "");
      sprhfr.spr_u25D1__u253A_/* $VF was: spr◑┺ */("to", "", this.spr_u2019_, "");
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u201D_, "calcmode", "", this.spr_u00AE_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2031_, "valueType", "", this.spr_u00A9_.spr_u2540_/* $VF was: spr╀ */(), -1);
   }
}
