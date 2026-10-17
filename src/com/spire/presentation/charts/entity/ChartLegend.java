package com.spire.presentation.charts.entity;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PortionFormatEx;
import com.spire.presentation.TextCharacterProperties;
import com.spire.presentation.TextFont;
import com.spire.presentation.TriState;
import com.spire.presentation.charts.ChartLegendPositionType;
import com.spire.presentation.charts.ChartType;
import com.spire.presentation.charts.IChartGridLine;
import com.spire.presentation.charts.LegendEntry;
import com.spire.presentation.collections.CellRanges;
import com.spire.presentation.collections.LegendEntryCollection;
import com.spire.presentation.collections.ParagraphCollection;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.packages.sprbeea;
import com.spire.presentation.packages.sprdfca;
import com.spire.presentation.packages.spreaca;
import com.spire.presentation.packages.sprebca;
import com.spire.presentation.packages.sprecz;
import com.spire.presentation.packages.sprgnba;
import com.spire.presentation.packages.sprhhca;
import com.spire.presentation.packages.sprjyba;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprptba;
import com.spire.presentation.packages.sprqeca;
import com.spire.presentation.packages.sprqtp;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxbca;
import com.spire.presentation.packages.sprzgca;
import java.lang.reflect.InvocationTargetException;
import java.util.Dictionary;
import java.util.Iterator;

public class ChartLegend {
   public ChartEffectFormat spr_u00A9_;
   private float spr_u2019_;
   public sprxbca spr_u00B6_;
   private TriState spr_u201C_;
   public sprebca spr_u2018_;
   public ChartLegendPositionType spr_u2020_;
   private float spr_u2026_;
   private float spr_u203C_;
   private float spr_u201D_ = Float.NaN;
   public LegendEntryCollection spr_u2031_;

   public FormatThreeD getEffect3D() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getEffect3D();
   }

   public void spr_u258C__u3020_/* $VF was: spr▌〠 */(sprzgca sprzgca, sprebca sprebca) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprzgca sprzgcax;
      label126: {
         if (this.spr_u201C_ != TriState.NULL) {
            sprzgca.spr_u00B6_ = new sprgnba();
            if (this.spr_u201C_ == TriState.TRUE) {
               sprzgcax = sprzgca;
               sprzgca.spr_u00B6_.spr_u2031_ = true;
               break label126;
            }

            if (this.spr_u201C_ == TriState.FALSE) {
               sprzgca.spr_u00B6_.spr_u2031_ = false;
            }
         }

         sprzgcax = sprzgca;
      }

      sprzgcax.spr_u2018_ = new sprqeca();
      if (!Float.isNaN(this.spr_u201D_) || !Float.isNaN(this.spr_u2019_) || !Float.isNaN(this.spr_u2026_) || !Float.isNaN(this.spr_u203C_)) {
         sprzgca.spr_u2018_.spr_u201D_ = new sprptba();
         sprzgca.spr_u2018_.spr_u201D_.spr_u00AE_ = sprhhca.spr_u203C_;
         sprzgca.spr_u2018_.spr_u201D_.spr_u00B6_ = sprhhca.spr_u203C_;
      }

      if (!Float.isNaN(this.spr_u201D_)) {
         sprzgca.spr_u2018_.spr_u201D_.spr_u201C_.spr_u203C_ = !Float.isNaN(sprebca.getWidth()) && sprebca.getWidth() != 0.0F ? this.spr_u201D_ / sprebca.getWidth() : 0.0F;
      }

      if (!Float.isNaN(this.spr_u2019_)) {
         sprzgca.spr_u2018_.spr_u201D_.spr_u2019_.spr_u203C_ = !Float.isNaN(sprebca.getHeight()) && sprebca.getHeight() != 0.0F ? this.spr_u2019_ / sprebca.getHeight() : 0.0F;
      }

      if (!Float.isNaN(this.spr_u2026_)) {
         sprzgca.spr_u2018_.spr_u201D_.spr_u00A9_.spr_u203C_ = !Float.isNaN(sprebca.getWidth()) && sprebca.getWidth() != 0.0F ? this.spr_u2026_ / sprebca.getWidth() : 1.0F;
      }

      if (!Float.isNaN(this.spr_u203C_)) {
         sprzgca.spr_u2018_.spr_u201D_.spr_u2018_.spr_u203C_ = !Float.isNaN(sprebca.getHeight()) && sprebca.getHeight() != 0.0F ? this.spr_u203C_ / sprebca.getHeight() : 1.0F;
      }

      if (this.spr_u2020_ != ChartLegendPositionType.NONE) {
         sprzgca.spr_u2031_ = new spreaca();
         sprzgca.spr_u2031_.spr_u2031_ = this.spr_u2020_;
      }

      if (this.spr_u2031_ != null && this.spr_u2031_.size() > 0) {
         sprzgca.spr_u201D_ = new sprwvn();
         Iterator a;
         Iterator iterator1 = a = this.spr_u2031_.iterator();

         while (iterator1.hasNext()) {
            LegendEntry ax = (LegendEntry)a.next();
            iterator1 = a;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprzgca.spr_u201D_, ax);
         }
      }

      ChartLegend chartlegend1;
      if (this.spr_u00A9_.spr_u2158__u2539_/* $VF was: spr⅘┹ */()) {
         String s = "http://schemas.openxmlformats.org/drawingml/2006/chart";
         String s1 = sprebca.spr_uFEFF__u2014_.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
         sprzgca.spr_u203C_ = (sprecz)sprebca.spr_uFEFF__u2014_.createElement(s1, "spPr", s);
         chartlegend1 = this;
         sprzgca.spr_u203C_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         this.spr_u00A9_.spr_u2520__u3020_/* $VF was: spr┠〠 */(sprzgca.spr_u203C_);
      } else {
         sprzgca.spr_u203C_ = null;
         chartlegend1 = this;
      }

      if (chartlegend1.spr_u00B6_ != null) {
         PortionFormatEx portionformatex;
         if (!Float.isNaN((portionformatex = this.spr_u00B6_.getParagraphs().get(0).getParagraphProperties().getDefaultTextRangeProperties()).getFontHeight())
            || portionformatex.isBold() == TriState.TRUE
            || portionformatex.isItalic() == TriState.TRUE
            || portionformatex.getLatinFont() != null
            || portionformatex.getEastAsianFont() != null) {
            sprzgca.spr_u2020_ = this.spr_u00B6_;
            return;
         }
      } else {
         sprzgca.spr_u2020_ = null;
      }
   }

   public float getLeft() {
      return this.spr_u201D_;
   }

   public ChartLegend(sprzgca sprzgca, sprebca sprebca) {
      this.spr_u2019_ = Float.NaN;
      this.spr_u2026_ = Float.NaN;
      this.spr_u203C_ = Float.NaN;
      this.spr_u201C_ = TriState.FALSE;
      this.spr_u2020_ = ChartLegendPositionType.RIGHT;
      this.spr_u2018_ = sprebca;

      sprzgca sprzgcax;
      label125: {
         try {
            this.spr_u00A9_ = new ChartEffectFormat(null, sprebca);
         } catch (Exception exception4) {
            sprzgcax = sprzgca;
            exception4.printStackTrace();
            break label125;
         }

         sprzgcax = sprzgca;
      }

      if (sprzgcax != null) {
         if (sprzgca.spr_u00B6_ != null) {
            this.spr_u201C_ = sprzgca.spr_u00B6_.spr_u2031_ ? TriState.TRUE : TriState.FALSE;
         }

         label118: {
            label117:
            if (sprzgca.spr_u2018_ != null && sprzgca.spr_u2018_.spr_u201D_ != null) {
               try {
                  this.spr_u203C_ = Float.isNaN(sprebca.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
                     ? 0.0F
                     : sprzgca.spr_u2018_.spr_u201D_.spr_u2018_.spr_u203C_ * sprebca.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                  this.spr_u2026_ = Float.isNaN(sprebca.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */())
                     ? 0.0F
                     : sprzgca.spr_u2018_.spr_u201D_.spr_u00A9_.spr_u203C_ * sprebca.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  this.spr_u201D_ = Float.isNaN(sprebca.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */())
                     ? 0.0F
                     : sprzgca.spr_u2018_.spr_u201D_.spr_u201C_.spr_u203C_ * sprebca.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                  this.spr_u2019_ = Float.isNaN(sprebca.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
                     ? 0.0F
                     : sprzgca.spr_u2018_.spr_u201D_.spr_u2019_.spr_u203C_ * sprebca.spr_u25A5__u253E_/* $VF was: spr▥┾ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
               } catch (Exception exception3) {
                  exception3.printStackTrace();
                  break label117;
               }

               sprzgcax = sprzgca;
               break label118;
            }

            sprzgcax = sprzgca;
         }

         if (sprzgcax.spr_u2031_ != null) {
            this.spr_u2020_ = sprzgca.spr_u2031_.spr_u2031_;
         }

         if (sprzgca.spr_u201D_ != null && sprzgca.spr_u201D_.size() > 0) {
            this.spr_u2031_ = new LegendEntryCollection();

            for (Object __recoveredObject207 : sprzgca.spr_u201D_) { LegendEntry legendentry = (LegendEntry)__recoveredObject207;
               this.spr_u2031_.spr_u258F__u2109_/* $VF was: spr▏℉ */(legendentry);
               if (legendentry.spr_u2031_ != null) {
                  ParagraphCollection paragraphcollection = legendentry.spr_u2031_.spr_u21C6_;

                  int a;
                  for (int j = a = 0; j < paragraphcollection.getCount(); j = ++a) {
                     TextCharacterProperties ax;
                     if ((ax = paragraphcollection.get(a).getDefaultCharacterProperties()) != null) {
                        ax.spr_u2026_ = sprebca.getSlide();
                     }
                  }
               }
            }
         }

         label92: {
            try {
               this.spr_u00A9_ = new ChartEffectFormat(sprzgca.spr_u203C_, sprebca);
            } catch (Exception exception2) {
               sprzgcax = sprzgca;
               exception2.printStackTrace();
               break label92;
            }

            sprzgcax = sprzgca;
         }

         if (sprzgcax.spr_u2020_ != null) {
            this.spr_u00B6_ = sprzgca.spr_u2020_;
         } else {
            this.spr_u00B6_ = new sprxbca(sprebca);

            try {
               this.spr_u00B6_.getParagraphs().append(new ParagraphEx());
            } catch (DocumentEditException documenteditexception) {
               documenteditexception.printStackTrace();
            } catch (Exception exception) {
               exception.printStackTrace();
            }
         }
      } else {
         this.spr_u00B6_ = new sprxbca(sprebca);

         try {
            this.spr_u00B6_.getParagraphs().append(new ParagraphEx());
         } catch (DocumentEditException documenteditexception1) {
            documenteditexception1.printStackTrace();
         } catch (Exception exception1) {
            exception1.printStackTrace();
         }
      }
   }

   public TextCharacterProperties[] getEntryTextProperties() {
      if (this.spr_u2031_ != null && this.spr_u2031_.size() >= 1) {
         TextCharacterProperties[] atextcharacterproperties1 = new TextCharacterProperties[this.spr_u2031_.size()];
         boolean flag = true;
         TextCharacterProperties[] atextcharacterproperties = atextcharacterproperties1;
         int i = 0;

         Iterator a;
         for (Iterator iterator1 = a = this.spr_u2031_.iterator(); iterator1.hasNext(); iterator1 = a) {
            LegendEntry ax;
            if ((ax = (LegendEntry)a.next()).spr_u2031_ != null && ax.spr_u2031_.getParagraphs().getCount() > 0) {
               atextcharacterproperties[i] = ax.spr_u2031_.getParagraphs().get(0).getDefaultCharacterProperties();
            }

            i++;
         }

         return atextcharacterproperties;
      } else {
         return null;
      }
   }

   public boolean isOverlay() {
      return this.spr_u201C_ != TriState.FALSE;
   }

   public float getTop() {
      return this.spr_u2019_;
   }

   public EffectDag getEffect() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getEffect();
   }

   public void setWidth(float f) {
      this.spr_u2026_ = f;
   }

   public float getWidth() {
      return this.spr_u2026_;
   }

   public ChartEffectFormat spr_u215A__u3020_/* $VF was: spr⅚〠 */() {
      return this.spr_u00A9_;
   }

   public LegendEntryCollection getLegendEntrys() {
      return this.spr_u2031_;
   }

   public void setEntrys(CellRanges cellranges) {
      int a = 0;
      this.spr_u2031_ = new LegendEntryCollection();
      this.spr_u2031_.spr_u2031_ = this;
      Iterator ax;
      Iterator iterator1 = ax = cellranges.iterator();

      while (iterator1.hasNext()) {
         CellRange axx = (CellRange)ax.next();
         iterator1 = ax;
         this.spr_u2031_.spr_u25A9__u3004_/* $VF was: spr▩〄 */(axx.getText(), a++);
      }
   }

   public void isOverlay(boolean i) {
      this.spr_u201C_ = i ? TriState.TRUE : TriState.FALSE;
   }

   public ChartLegendPositionType getPosition() {
      return this.spr_u2020_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 4 << 4 ^ 2 ^ 5;
      int k1 = (3 ^ 5) << 3 ^ 1;
      int l1 = (2 ^ 5) << 4 ^ 5 << 1;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public void setPosition(ChartLegendPositionType chartlegendpositiontype) {
      this.spr_u2020_ = chartlegendpositiontype;
   }

   public float getHeight() {
      return this.spr_u203C_;
   }

   public void setLeft(float f) {
      this.spr_u201D_ = f;
   }

   public void setHeight(float f) {
      this.spr_u203C_ = f;
   }

   public ITextFrameProperties getTextProperties() {
      Dictionary a = this.spr_u2018_.spr_u2553__u3028_/* $VF was: spr╓〨 */();
      if (Float.isNaN(this.spr_u00B6_.spr_u257D__u3028_/* $VF was: spr╽〨 */().getDefaultCharacterProperties().spr_u2031_.getFontHeight())
         && a.get(sprqtp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b6\u0000-&<\u0007>\u0006-")) != null) {
         this.spr_u00B6_
            .spr_u257D__u3028_/* $VF was: spr╽〨 */()
            .getDefaultCharacterProperties()
            .setFontHeight(Float.valueOf(String.valueOf(a.get(sprbeea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fM\u0017V1G\u0010E\u0011V")))));
      }

      if (this.spr_u00B6_.spr_u257D__u3028_/* $VF was: spr╽〨 */().getDefaultCharacterProperties().getLatinFont() == null
         && a.get(sprqtp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b6\u0000- 8\u0003<")) != null) {
         this.spr_u00B6_
            .spr_u257D__u3028_/* $VF was: spr╽〨 */()
            .getDefaultCharacterProperties()
            .setLatinFont(new TextFont((String)a.get(sprbeea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001fM\u0017V7C\u0014G"))));
      }

      return this.spr_u00B6_;
   }

   public void setTop(float f) {
      this.spr_u2019_ = f;
   }

   public void deleteEntry(int i) throws Exception {
      int j;
      int l;
      label74: {
         j = 0;
         if (this.spr_u2018_.getSeries() != null) {
            if (this.spr_u2018_.getType() == ChartType.PIE
               || this.spr_u2018_.getType() == ChartType.PIE_3_D
               || this.spr_u2018_.getType() == ChartType.PIE_3_D_EXPLODED
               || this.spr_u2018_.getType() == ChartType.PIE_BAR
               || this.spr_u2018_.getType() == ChartType.PIE_OF_PIE
               || this.spr_u2018_.getType() == ChartType.PIE_EXPLODED
               || this.spr_u2018_.getType() == ChartType.DOUGHNUT
               || this.spr_u2018_.getType() == ChartType.DOUGHNUT_EXPLODED) {
               j = this.spr_u2018_.getCategories().size();
               l = i;
               break label74;
            }

            j = this.spr_u2018_.getSeries().size();

            int a;
            for (int i1 = a = 0; i1 < this.spr_u2018_.getSeries().size(); i1 = a) {
               Object[] aobject = this.spr_u2018_.getSeries().get(a).getTrendLines();
               a++;
               j += aobject.length;
            }
         }

         l = i;
      }

      if (l >= 0 && i < j) {
         LegendEntry legendentry1 = null;
         if (this.spr_u2031_ != null && this.spr_u2031_.size() > 0) {
            Iterator iterator = this.spr_u2031_.iterator();

            while (iterator.hasNext()) {
               LegendEntry a;
               if ((a = (LegendEntry)iterator.next()).spr_u203C_.spr_u201D_ == i) {
                  legendentry1 = a;
                  legendentry1.spr_u2026_ = new sprjyba();
                  legendentry1.spr_u2026_.spr_u201D_ = TriState.TRUE;
               }
            }
         } else {
            this.spr_u2031_ = new LegendEntryCollection();
         }

         if (legendentry1 == null) {
            legendentry1 = new LegendEntry();
            legendentry1.spr_u203C_ = new sprdfca();
            legendentry1.spr_u203C_.spr_u201D_ = i;
            legendentry1.spr_u2026_ = new sprjyba();
            legendentry1.spr_u2026_.spr_u201D_ = TriState.TRUE;
            this.spr_u2031_.spr_u258F__u2109_/* $VF was: spr▏℉ */(legendentry1);
         }
      } else {
         throw new IllegalArgumentException(
            sprqtp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\r\u0006<N0\u0000=\u000b!N4\u001b*\u001ay\f<N;\u000b-\u0019<\u000b7NiN8\u0000=N\u0015\u000b>\u000b7\n\u001a\u0001,\u0000-NtNh"
            )
         );
      }
   }

   public IChartGridLine getLine() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getLine();
   }

   public FillFormat getFill() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getFill();
   }
}
