package com.spire.presentation.packages;

import com.spire.presentation.ISlideComponent;
import com.spire.presentation.drawing.ExtensionList;
import java.lang.reflect.InvocationTargetException;

public class sprodca {
   public spruzba spr_u00AE_;
   public spruzba spr_u00A9_;
   public sprjzba spr_u2019_;
   private ExtensionList spr_u00B6_;
   public spruzba spr_u201C_;
   public spruzba spr_u2018_;
   public spruzba spr_u2020_;
   public spruzba spr_u2026_;
   public sprohca spr_u203C_;
   public spruzba spr_u201D_;
   public spruzba spr_u2031_;

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("tcStyle", s)) != null) {
         sprhfr ax;
         if ((ax = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("tcBdr", s)) != null) {
            this.spr_u2020_.spr_u2587__u2539_/* $VF was: spr▇┹ */(ax, "left", s);
            this.spr_u2026_.spr_u2587__u2539_/* $VF was: spr▇┹ */(ax, "right", s);
            this.spr_u201C_.spr_u2587__u2539_/* $VF was: spr▇┹ */(ax, "top", s);
            this.spr_u00AE_.spr_u2587__u2539_/* $VF was: spr▇┹ */(ax, "bottom", s);
            this.spr_u2031_.spr_u2587__u2539_/* $VF was: spr▇┹ */(ax, "insideH", s);
            this.spr_u201D_.spr_u2587__u2539_/* $VF was: spr▇┹ */(ax, "insideV", s);
            this.spr_u2018_.spr_u2587__u2539_/* $VF was: spr▇┹ */(ax, "tl2br", s);
            this.spr_u00A9_.spr_u2587__u2539_/* $VF was: spr▇┹ */(ax, "tr2bl", s);
            this.spr_u00B6_.spr_u2504__u2538_/* $VF was: spr┄┸ */(ax);
         }

         this.spr_u2019_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
         this.spr_u203C_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfrx, "cell3D", s);
      }
   }

   public sprodca(ISlideComponent islidecomponent, sprhfr sprhfr) {
      this.spr_u2020_ = new spruzba(islidecomponent);
      this.spr_u2026_ = new spruzba(islidecomponent);
      this.spr_u201C_ = new spruzba(islidecomponent);
      this.spr_u00AE_ = new spruzba(islidecomponent);
      this.spr_u2031_ = new spruzba(islidecomponent);
      this.spr_u201D_ = new spruzba(islidecomponent);
      this.spr_u2018_ = new spruzba(islidecomponent);
      this.spr_u00A9_ = new spruzba(islidecomponent);
      this.spr_u2019_ = new sprjzba(islidecomponent);
      this.spr_u203C_ = new sprohca();
      this.spr_u00B6_ = new ExtensionList();
      if (sprhfr != null) {
         this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
      }
   }

   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      if (this.spr_u251F__u3028_/* $VF was: spr┟〨 */()) {
         sprhfr sprhfrx = null;

         sprodca sprodca;
         label72: {
            try {
               sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("tcStyle", s);
            } catch (IllegalAccessException illegalaccessexception2) {
               sprodca = this;
               illegalaccessexception2.printStackTrace();
               break label72;
            } catch (InvocationTargetException invocationtargetexception2) {
               sprodca = this;
               invocationtargetexception2.printStackTrace();
               break label72;
            } catch (InstantiationException instantiationexception2) {
               sprodca = this;
               instantiationexception2.printStackTrace();
               break label72;
            }

            sprodca = this;
         }

         label81: {
            label66:
            if (sprodca.spr_u2020_.spr_u2026_ != sprcyba.spr_u203C_
               || this.spr_u2026_.spr_u2026_ != sprcyba.spr_u203C_
               || this.spr_u201C_.spr_u2026_ != sprcyba.spr_u203C_
               || this.spr_u00AE_.spr_u2026_ != sprcyba.spr_u203C_
               || this.spr_u2031_.spr_u2026_ != sprcyba.spr_u203C_
               || this.spr_u201D_.spr_u2026_ != sprcyba.spr_u203C_
               || this.spr_u2018_.spr_u2026_ != sprcyba.spr_u203C_
               || this.spr_u00A9_.spr_u2026_ != sprcyba.spr_u203C_
               || !this.spr_u00B6_.isEmpty()) {
               sprhfr sprhfrx__local96_23 = null;

               label49: {
                  try {
                     sprhfrx__local96_23 = sprhfrx__local96_23.spr_u25A1__u253B_/* $VF was: spr□┻ */("tcBdr", "http://schemas.openxmlformats.org/drawingml/2006/main");
                  } catch (IllegalAccessException illegalaccessexception) {
                     sprodca = this;
                     illegalaccessexception.printStackTrace();
                     break label49;
                  } catch (InvocationTargetException invocationtargetexception) {
                     sprodca = this;
                     invocationtargetexception.printStackTrace();
                     break label49;
                  } catch (InstantiationException instantiationexception) {
                     sprodca = this;
                     instantiationexception.printStackTrace();
                     break label49;
                  }

                  sprodca = this;
               }

               sprodca.spr_u2020_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx__local96_23, "left", s);
               this.spr_u2026_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx__local96_23, "right", s);
               this.spr_u201C_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx__local96_23, "top", s);
               this.spr_u00AE_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx__local96_23, "bottom", s);
               this.spr_u2031_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx__local96_23, "insideH", s);
               this.spr_u201D_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx__local96_23, "insideV", s);
               this.spr_u2018_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx__local96_23, "tl2br", s);
               this.spr_u00A9_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx__local96_23, "tr2bl", s);

               try {
                  this.spr_u00B6_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx__local96_23);
               } catch (IllegalAccessException illegalaccessexception1) {
                  sprodca = this;
                  illegalaccessexception1.printStackTrace();
                  break label81;
               } catch (InstantiationException instantiationexception1) {
                  sprodca = this;
                  instantiationexception1.printStackTrace();
                  break label81;
               } catch (InvocationTargetException invocationtargetexception1) {
                  invocationtargetexception1.printStackTrace();
                  break label66;
               }

               sprodca = this;
               break label81;
            }

            sprodca = this;
         }

         sprodca.spr_u2019_.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfrx);
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx);
      }
   }

   public boolean spr_u251F__u3028_/* $VF was: spr┟〨 */() {
      return this.spr_u2020_.spr_u2026_ != sprcyba.spr_u203C_
         || this.spr_u2026_.spr_u2026_ != sprcyba.spr_u203C_
         || this.spr_u201C_.spr_u2026_ != sprcyba.spr_u203C_
         || this.spr_u00AE_.spr_u2026_ != sprcyba.spr_u203C_
         || this.spr_u2031_.spr_u2026_ != sprcyba.spr_u203C_
         || this.spr_u201D_.spr_u2026_ != sprcyba.spr_u203C_
         || this.spr_u2018_.spr_u2026_ != sprcyba.spr_u203C_
         || this.spr_u00A9_.spr_u2026_ != sprcyba.spr_u203C_
         || !this.spr_u00B6_.isEmpty()
         || this.spr_u2019_.spr_u2020_ != sprjxba.spr_u2018_
         || !this.spr_u203C_.spr_u250A__u2013_/* $VF was: spr┊– */();
   }
}
