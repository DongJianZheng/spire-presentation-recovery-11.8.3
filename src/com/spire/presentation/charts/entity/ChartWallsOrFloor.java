package com.spire.presentation.charts.entity;

import com.spire.presentation.PptObject;
import com.spire.presentation.charts.IChartGridLine;
import com.spire.presentation.charts.PictureType;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.packages.sprebca;
import com.spire.presentation.packages.sprecz;
import com.spire.presentation.packages.sprflba;
import com.spire.presentation.packages.sprfpz;
import com.spire.presentation.packages.sprllba;
import com.spire.presentation.packages.sprovba;
import com.spire.presentation.packages.sprstba;
import com.spire.presentation.packages.sprvnba;
import com.spire.presentation.packages.sprzvba;
import java.lang.reflect.InvocationTargetException;

public class ChartWallsOrFloor extends PptObject {
   public PictureType spr_u2020_;
   public int spr_u2026_;
   public sprebca spr_u203C_;
   public int spr_u201D_ = -1;
   public ChartEffectFormat spr_u2031_;

   public EffectDag getEffect() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getEffect();
   }

   public int getThickness() {
      return this.spr_u201D_;
   }

   public FillFormat getFill() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getFill();
   }

   public boolean spr_u2158__u2539_/* $VF was: spr⅘┹ */() {
      return this.spr_u201D_ > 0 || this.spr_u2031_.spr_u2158__u2539_/* $VF was: spr⅘┹ */() || this.spr_u2020_ != PictureType.NONE;
   }

   public void spr_u252E__u3020_/* $VF was: spr┮〠 */(sprstba sprstba) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      if (this.spr_u201D_ > 0) {
         sprstba.spr_u2026_ = new sprovba();
         sprstba.spr_u2026_.spr_u201D_ = this.spr_u201D_;
      }

      if (this.spr_u2020_ != PictureType.NONE) {
         sprstba.spr_u203C_ = new sprflba();
         sprstba.spr_u203C_.spr_u203C_ = new sprvnba();
         sprstba.spr_u203C_.spr_u203C_.spr_u201D_ = sprzvba.spr_u2510__u3027_/* $VF was: spr┐〧 */(this.spr_u2020_.getValue());
         if (this.spr_u2026_ >= 0) {
            sprstba.spr_u203C_.spr_u2020_ = new sprllba();
            sprstba.spr_u203C_.spr_u2020_.spr_u2031_ = this.spr_u2026_;
         }
      }

      if (this.spr_u2031_.spr_u2158__u2539_/* $VF was: spr⅘┹ */()) {
         sprfpz sprfpz = this.spr_u203C_.spr_uFEFF__u2014_;
         String s = "http://schemas.openxmlformats.org/drawingml/2006/chart";
         String s1 = sprfpz.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
         sprstba.spr_u2020_ = (sprecz)sprfpz.createElement(s1, "spPr", s);
         sprstba.spr_u2020_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         this.spr_u2031_.spr_u2520__u3020_/* $VF was: spr┠〠 */(sprstba.spr_u2020_);
      }
   }

   public FormatThreeD getEffect3D() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getEffect3D();
   }

   public ChartWallsOrFloor(sprstba sprstba, sprebca sprebca) {
      this.spr_u2020_ = PictureType.NONE;
      this.spr_u2026_ = -1;
      this.spr_u203C_ = sprebca;

      sprstba sprstbax;
      label41: {
         try {
            this.spr_u2031_ = new ChartEffectFormat(null, this.spr_u203C_);
         } catch (Exception exception1) {
            sprstbax = sprstba;
            exception1.printStackTrace();
            break label41;
         }

         sprstbax = sprstba;
      }

      if (sprstbax != null) {
         if (sprstba.spr_u2026_ != null) {
            this.spr_u201D_ = sprstba.spr_u2026_.spr_u201D_;
         }

         if (sprstba.spr_u203C_ != null) {
            if (sprstba.spr_u203C_.spr_u203C_ != null) {
               this.spr_u2020_ = PictureType.getPictureTypeFromValue(sprstba.spr_u203C_.spr_u203C_.spr_u201D_.spr_u2540_/* $VF was: spr╀ */());
            }

            if (sprstba.spr_u203C_.spr_u2020_ != null) {
               this.spr_u2026_ = sprstba.spr_u203C_.spr_u2020_.spr_u2031_;
            }
         }

         try {
            this.spr_u2031_ = new ChartEffectFormat(sprstba.spr_u2020_, this.spr_u203C_);
            return;
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public PictureType getPictureType() {
      return this.spr_u2020_;
   }

   public void setPictureType(PictureType picturetype) {
      this.spr_u2020_ = picturetype;
   }

   public int spr_u2339__u3027_/* $VF was: spr⌹〧 */() {
      return this.spr_u2026_;
   }

   public void setThickness(int i) {
      this.spr_u201D_ = i;
   }

   public IChartGridLine spr_u25A0__u00A7_/* $VF was: spr■§ */() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getLine();
   }

   public void spr_u2545__u3020_/* $VF was: spr╅〠 */(int i) {
      this.spr_u2026_ = i;
   }

   public ChartEffectFormat spr_u215A__u3020_/* $VF was: spr⅚〠 */() {
      return this.spr_u2031_;
   }
}
