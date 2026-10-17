package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.Theme;
import com.spire.presentation.drawing.ColorFormat;
import java.lang.reflect.InvocationTargetException;

public class spruzba {
   public TextLineFormat spr_u2020_;
   public sprcyba spr_u2026_ = sprcyba.spr_u203C_;
   private static String[] spr_u203C_;
   public ColorFormat spr_u201D_;
   public long spr_u2031_ = 0L;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprvba spr_u253F__u3028_/* $VF was: spr┿〨 */(ActiveSlide activeslide, Theme theme) {
      switch (spracca.spr_u2031_[this.spr_u2026_.ordinal()]) {
         case 1:
         default:
            return null;
         case 2:

            return this.spr_u2020_;
         case 3:
            return theme.spr_u2533__u253A_/* $VF was: spr┳┺ */(activeslide, (int)(this.spr_u2031_ & 4294967295L), this.spr_u201D_);
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      switch (spracca.spr_u2031_[this.spr_u2026_.ordinal()]) {
         case 1:
            return;
         case 2:
            this.spr_u2020_.spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1), "ln");
            return;
         case 3:
            sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1).spr_u25A1__u253B_/* $VF was: spr□┻ */("lnRef", s1);
            this.spr_u201D_.spr_u2521__u2557_/* $VF was: spr┡╗ */(sprhfrx, null, false);
            sprhfrx.spr_u257C__u253A_/* $VF was: spr╼┺ */("idx", "", this.spr_u2031_ & 4294967295L);
      }
   }

   public void spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfr sprhfr) {
      if (sprhfr != null) {
         sprhfr sprhfrx;
         sprhfr sprhfrx__local51_17 = sprhfrx = sprhfr.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u203C_, "http://schemas.openxmlformats.org/drawingml/2006/main");
         this.spr_u2031_ = 0L;
         this.spr_u2026_ = sprcyba.spr_u203C_;
         if (sprhfrx__local51_17 != null) {
            if ("ln".equals(sprhfrx__local51_17.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
               this.spr_u2026_ = sprcyba.spr_u2018_;
               this.spr_u2020_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx__local51_17);
            } else {
               if ("lnRef".equals(sprhfrx__local51_17.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  this.spr_u2026_ = sprcyba.spr_u2020_;
                  this.spr_u201D_.spr_u252A__u2547_/* $VF was: spr┪╇ */(sprhfrx__local51_17, false);
                  this.spr_u2031_ = sprhfrx__local51_17.spr_u252D__u253B_/* $VF was: spr┭┻ */("idx", "", 0L);
               }
            }
         }
      }
   }

   public void spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr sprhfr, String s, String s1) {
      this.spr_u2527__u2539_/* $VF was: spr┧┹ */(sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1));
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "ln";
      astring[1] = "lnRef";
      spr_u203C_ = astring;
   }

   public spruzba(ISlideComponent islidecomponent) {
      this.spr_u2020_ = new TextLineFormat(islidecomponent);

      try {
         this.spr_u201D_ = new ColorFormat(islidecomponent);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }
}
