package com.spire.presentation.packages;

import com.spire.presentation.DocumentReadException;
import com.spire.presentation.drawing.ColorFormat;
import java.lang.reflect.InvocationTargetException;

public class sprbar extends spragr {
   public sprhfr spr_u201C_;
   public ColorFormat spr_u2018_;
   private static sprvqz spr_u2020_;
   public sprhyq spr_u2026_ = sprhyq.spr_u2020_;
   private static sprvqz spr_u203C_;
   public ColorFormat spr_u201D_;
   public spraus spr_u2031_ = spraus.spr_u2026_;

   @Override
   public void spr_u250C__u253A_/* $VF was: spr┌┺ */(sprhfr sprhfr) throws InvocationTargetException, DocumentReadException, InstantiationException, IllegalAccessException {
      this.spr_u251F__u253A_/* $VF was: spr┟┺ */(sprhfr, "cBhvr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());

      sprbar sprbar;
      label14: {
         try {
            this.spr_u201D_ = new ColorFormat(null);
            this.spr_u201D_.spr_u2543__u2557_/* $VF was: spr╃╗ */(sprhfr, "from", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
            this.spr_u2018_ = new ColorFormat(null);
            this.spr_u2018_.spr_u2543__u2557_/* $VF was: spr╃╗ */(sprhfr, "to", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         } catch (Exception exception) {
            sprbar = this;
            exception.printStackTrace();
            break label14;
         }

         sprbar = this;
      }

      sprbar.spr_u201C_ = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("by", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u2026_ = sprhyq.spr_u2046__u253A_/* $VF was: spr⁆┺ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2020_, "clrSpc", "", -1));
      this.spr_u2031_ = spraus.spr_u2156__u2557_/* $VF was: spr⅖╗ */(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u203C_, "dir", "", -1));
   }

   @Override
   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      this.spr_u252E__u2539_/* $VF was: spr┮┹ */(sprhfr, "cBhvr", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (this.spr_u201D_ != null && this.spr_u201D_.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
         this.spr_u201D_.spr_u2521__u2557_/* $VF was: spr┡╗ */(sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("from", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()), null, true);
      }

      if (this.spr_u2018_ != null && this.spr_u2018_.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
         this.spr_u2018_.spr_u2521__u2557_/* $VF was: spr┡╗ */(sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("to", sprhfr.spr_u25A0__u250E_/* $VF was: spr■┎ */()), null, true);
      }

      if (this.spr_u201C_ != null) {
         sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u201C_);
      }

      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2020_, "clrSpc", "", this.spr_u2026_.spr_u2540_/* $VF was: spr╀ */(), -1);
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u203C_, "dir", "", this.spr_u2031_.spr_u2540_/* $VF was: spr╀ */(), -1);
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "rgb";
      astring[1] = "hsl";
      spr_u2020_ = new sprvqz(astring);
      astring = new String[2];
      flag = true;
      astring[0] = "cw";
      astring[1] = "ccw";
      spr_u203C_ = new sprvqz(astring);
   }
}
