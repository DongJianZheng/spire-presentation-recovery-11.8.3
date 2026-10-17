package com.spire.presentation.charts.entity;

import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PortionEx;
import com.spire.presentation.charts.IChartGridLine;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.packages.sprebca;
import com.spire.presentation.packages.sprecz;
import com.spire.presentation.packages.sprfpz;
import com.spire.presentation.packages.sprfwba;
import com.spire.presentation.packages.sprgnba;
import com.spire.presentation.packages.sprhhca;
import com.spire.presentation.packages.sprptba;
import com.spire.presentation.packages.sprqeca;
import com.spire.presentation.packages.sprrpba;
import com.spire.presentation.packages.sprxbca;
import com.spire.presentation.packages.sprzoba;
import java.lang.reflect.InvocationTargetException;

public class ChartTextArea {
   public sprxbca spr_u2022_;
   public String spr_u00AE_;
   private float spr_u00A9_;
   public sprxbca spr_u2019_;
   public sprrpba spr_u00B6_;
   public sprebca spr_u201C_;
   public String spr_u2018_;
   private float spr_u2020_;
   private float spr_u2026_;
   private boolean spr_u203C_;
   public ChartEffectFormat spr_u201D_;
   private float spr_u2031_ ;

   public float getLeft() {
      return this.spr_u2031_;
   }

   public float getTop() {
      return this.spr_u2020_;
   }

   public IChartGridLine getLine() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getLine();
   }

   public void setWidth(float f) {
      this.spr_u2026_ = f;
   }

   public void spr_u215B__u3020_/* $VF was: spr⅛〠 */(sprebca sprebca) {
      this.spr_u201C_ = sprebca;
   }

   

   public boolean spr_u2158__u2539_/* $VF was: spr⅘┹ */() {
      return true;
   }

   public EffectDag getEffect() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getEffect();
   }

   public void setLeft(float f) {
      this.spr_u2031_ = f;
   }

   public void spr_u2588__u3020_/* $VF was: spr█〠 */(sprzoba sprzoba) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      if (!this.spr_u203C_) {
         sprzoba.spr_u203C_ = new sprgnba();
         sprzoba.spr_u203C_.spr_u2031_ = false;
      }

      sprzoba.spr_u2031_ = new sprqeca();
      if (!Float.isNaN(this.spr_u2031_) || !Float.isNaN(this.spr_u2020_) || !Float.isNaN(this.spr_u2026_) || !Float.isNaN(this.spr_u00A9_)) {
         sprzoba.spr_u2031_.spr_u201D_ = new sprptba();
         sprzoba.spr_u2031_.spr_u201D_.spr_u00AE_ = sprhhca.spr_u203C_;
         sprzoba.spr_u2031_.spr_u201D_.spr_u00B6_ = sprhhca.spr_u203C_;
      }

      if (!Float.isNaN(this.spr_u2031_)) {
         sprzoba.spr_u2031_.spr_u201D_.spr_u201C_.spr_u203C_ = !Float.isNaN(this.spr_u201C_.getWidth()) && this.spr_u201C_.getWidth() != 0.0F ? this.spr_u2031_ / this.spr_u201C_.getWidth() : 0.0F;
      }

      if (!Float.isNaN(this.spr_u2020_)) {
         sprzoba.spr_u2031_.spr_u201D_.spr_u2019_.spr_u203C_ = !Float.isNaN(this.spr_u201C_.getHeight()) && this.spr_u201C_.getHeight() != 0.0F ? this.spr_u2020_ / this.spr_u201C_.getHeight() : 0.0F;
      }

      if (!Float.isNaN(this.spr_u2026_)) {
         sprzoba.spr_u2031_.spr_u201D_.spr_u00A9_.spr_u203C_ = !Float.isNaN(this.spr_u201C_.getWidth()) && this.spr_u201C_.getWidth() != 0.0F ? this.spr_u2026_ / this.spr_u201C_.getWidth() : 1.0F;
      }

      if (!Float.isNaN(this.spr_u00A9_)) {
         sprzoba.spr_u2031_.spr_u201D_.spr_u2018_.spr_u203C_ = !Float.isNaN(this.spr_u201C_.getHeight()) && this.spr_u201C_.getHeight() != 0.0F ? this.spr_u00A9_ / this.spr_u201C_.getHeight() : 1.0F;
      }

      ChartTextArea charttextarea1;
      if ("".equals(this.spr_u2022_.getText()) && this.spr_u00B6_ == null) {
         charttextarea1 = this;
         sprzoba.spr_u2026_ = null;
      } else {
         sprzoba.spr_u2026_ = new sprfwba();
         if ("".equals(this.spr_u2022_.getText())) {
            sprzoba.spr_u2026_.spr_u2031_ = null;
            charttextarea1 = this;
         } else {
            sprzoba.spr_u2026_.spr_u2031_ = this.spr_u2022_;
            charttextarea1 = this;
            sprzoba.spr_u2026_.spr_u2031_.getParagraphs().get(0).getParagraphProperties().spr_u232E_ = true;
         }

         if (charttextarea1.spr_u00B6_ == null) {
            sprzoba.spr_u2026_.spr_u201D_ = null;
            charttextarea1 = this;
         } else {
            sprzoba.spr_u2026_.spr_u201D_ = this.spr_u00B6_;
            charttextarea1 = this;
         }
      }

      if (charttextarea1.spr_u2019_ != null) {
         sprzoba.spr_u201C_ = this.spr_u2019_;
         charttextarea1 = this;
      } else {
         if (sprzoba.spr_u2026_ == null && !Float.isNaN(this.spr_u2022_.getRotationAngle())) {
            sprzoba.spr_u201C_ = this.spr_u2022_;
            sprzoba.spr_u201C_.getParagraphs().get(0).getParagraphProperties().spr_u232E_ = true;
         }

         charttextarea1 = this;
      }

      sprzoba sprzobax;
      if (charttextarea1.spr_u201D_.spr_u2158__u2539_/* $VF was: spr⅘┹ */()) {
         sprfpz sprfpz = this.spr_u201C_.spr_uFEFF__u2014_;
         String s = "http://schemas.openxmlformats.org/drawingml/2006/chart";
         String s1 = sprfpz.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u233E__u253B_/* $VF was: spr⌾┻ */(s);
         sprzoba.spr_u2019_ = (sprecz)sprfpz.createElement(s1, "spPr", s);
         sprzoba.spr_u2019_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
         sprzobax = sprzoba;
         this.spr_u201D_.spr_u2520__u3020_/* $VF was: spr┠〠 */(sprzoba.spr_u2019_);
      } else {
         sprzobax = sprzoba;
         sprzoba.spr_u2019_ = null;
      }

      sprzobax.spr_u2018_ = this.spr_u2018_;
      sprzoba.spr_u00A9_ = this.spr_u00AE_;
   }

   public FillFormat getFill() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getFill();
   }

   public float getWidth() {
      return this.spr_u2026_;
   }

   public void setTop(float f) {
      this.spr_u2020_ = f;
   }

   public void isOverlay(boolean i) {
      this.spr_u203C_ = (boolean)i;
   }

   public FormatThreeD getEffect3D() {
      return this.spr_u215A__u3020_/* $VF was: spr⅚〠 */().getEffect3D();
   }

   public float getHeight() {
      return this.spr_u00A9_;
   }

   public ITextFrameProperties getTextProperties() {
      return this.spr_u2022_;
   }

   public ChartEffectFormat spr_u215A__u3020_/* $VF was: spr⅚〠 */() {
      return this.spr_u201D_;
   }

   public boolean isOverlay() {
      return this.spr_u203C_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int l = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
      int i1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 3;
      int k1 = s.length();
      char[] achar1 = new char[k1];
      boolean flag = true;
      int j;
      int j1 = j = k1 - 1;
      char[] achar = achar1;
      byte b0 = 2;
      l = j1;
      int i = i1;

      while (l >= 0) {
         i1 = j;
         int k = s.charAt(j);
         j--;
         achar[i1] = (char)(k ^ i);
         if (j < 0) {
            break;
         }

         k = j--;
         achar[k] = (char)(s.charAt(k) ^ b0);
         l = j;
      }

      return new String(achar);
   }

   public void setHeight(float f) {
      this.spr_u00A9_ = f;
   }


   public ChartTextArea(com.spire.presentation.packages.sprzoba arg0, com.spire.presentation.packages.sprebca arg1) throws java.lang.Exception {
      super();
      this.spr_u2031_ = java.lang.Float.intBitsToFloat(2143289344);
      this.spr_u2020_ = java.lang.Float.intBitsToFloat(2143289344);
      this.spr_u2026_ = java.lang.Float.intBitsToFloat(2143289344);
      this.spr_u00A9_ = java.lang.Float.intBitsToFloat(2143289344);
      com.spire.presentation.packages.sprxbca recoveredValue1 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)(null));
      this.spr_u2022_ = recoveredValue1;
      this.spr_u201C_ = arg1;
      com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue3 = new com.spire.presentation.charts.entity.ChartEffectFormat((com.spire.presentation.packages.sprhfr)(null), (com.spire.presentation.packages.sprebca)(arg1));
      this.spr_u201D_ = recoveredValue3;
      com.spire.presentation.packages.sprxbca recoveredValue4 = ((com.spire.presentation.charts.entity.ChartTextArea)(this)).spr_u2022_;
      com.spire.presentation.packages.sprebca recoveredValue5 = ((com.spire.presentation.charts.entity.ChartTextArea)(this)).spr_u201C_;
      com.spire.presentation.ActiveSlide recoveredValue6 = ((com.spire.presentation.Shape)(recoveredValue5)).spr_u203B_;
      ((com.spire.presentation.packages.sprxbca)(recoveredValue4)).spr_u06E9_ = recoveredValue6;
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprxbca recoveredValue7 = ((com.spire.presentation.charts.entity.ChartTextArea)(this)).spr_u2022_;
         com.spire.presentation.collections.ParagraphCollection recoveredValue8 = ((com.spire.presentation.packages.sprxbca)(recoveredValue7)).getParagraphs();
         com.spire.presentation.ParagraphEx recoveredValue10 = new com.spire.presentation.ParagraphEx();
         int recoveredValue11 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue8)).append((com.spire.presentation.ParagraphEx)(recoveredValue10));
         int recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprxbca recoveredValue13 = ((com.spire.presentation.charts.entity.ChartTextArea)(this)).spr_u2022_;
         com.spire.presentation.collections.ParagraphCollection recoveredValue14 = ((com.spire.presentation.packages.sprxbca)(recoveredValue13)).getParagraphs();
         com.spire.presentation.ParagraphEx recoveredValue15 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue14)).get((int)(recoveredValue12));
         com.spire.presentation.collections.TextRangeCollection recoveredValue16 = ((com.spire.presentation.ParagraphEx)(recoveredValue15)).getTextRanges();
         com.spire.presentation.PortionEx recoveredValue18 = new com.spire.presentation.PortionEx();
         int recoveredValue19 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue16)).append((com.spire.presentation.PortionEx)(recoveredValue18));
         return;
      }
      com.spire.presentation.packages.sprgnba recoveredValue20 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u203C_;
      joinrecoveredValue21: {
if (recoveredValue20 == null) {
         
         break joinrecoveredValue21;
      } else {
         com.spire.presentation.packages.sprgnba recoveredValue23 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u203C_;
         boolean recoveredValue24 = ((com.spire.presentation.packages.sprgnba)(recoveredValue23)).spr_u2031_;
         this.spr_u203C_ = recoveredValue24;
         
         break joinrecoveredValue21;
      }
      }
      com.spire.presentation.packages.sprqeca recoveredValue26 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u2031_;
      joinrecoveredValue27: {
if (recoveredValue26 == null) {
         
         break joinrecoveredValue27;
      } else {
         com.spire.presentation.packages.sprqeca recoveredValue29 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u2031_;
         com.spire.presentation.packages.sprptba recoveredValue30 = ((com.spire.presentation.packages.sprqeca)(recoveredValue29)).spr_u201D_;
         if (recoveredValue30 == null) {
            
            break joinrecoveredValue27;
         } else {
            com.spire.presentation.packages.sprgeja recoveredValue32 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_u25A5__u253E_();
            float recoveredValue33 = ((com.spire.presentation.packages.sprgeja)(recoveredValue32)).spr_u222B__u00AC_();
            boolean recoveredValue34 = java.lang.Float.isNaN((float)(recoveredValue33));
            float recoveredValue45;
            joinrecoveredValue35: {
      if ((recoveredValue34 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprqeca recoveredValue36 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u2031_;
               com.spire.presentation.packages.sprptba recoveredValue37 = ((com.spire.presentation.packages.sprqeca)(recoveredValue36)).spr_u201D_;
               com.spire.presentation.packages.sprzhca recoveredValue38 = ((com.spire.presentation.packages.sprptba)(recoveredValue37)).spr_u00A9_;
               float recoveredValue39 = ((com.spire.presentation.packages.sprzhca)(recoveredValue38)).spr_u203C_;
               com.spire.presentation.packages.sprgeja recoveredValue40 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_u25A5__u253E_();
               float recoveredValue41 = ((com.spire.presentation.packages.sprgeja)(recoveredValue40)).spr_u222B__u00AC_();
               float recoveredValue42 = (recoveredValue39 * recoveredValue41);
               recoveredValue45 = (float)(recoveredValue42);
               break joinrecoveredValue35;
            } else {
               recoveredValue45 = (float)(0.0F);
               break joinrecoveredValue35;
            }
            }
            this.spr_u2026_ = recoveredValue45;
            com.spire.presentation.packages.sprgeja recoveredValue46 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_u25A5__u253E_();
            float recoveredValue47 = ((com.spire.presentation.packages.sprgeja)(recoveredValue46)).spr_u2525__uFEFF__u2014_();
            boolean recoveredValue48 = java.lang.Float.isNaN((float)(recoveredValue47));
            float recoveredValue59;
            joinrecoveredValue49: {
      if ((recoveredValue48 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprqeca recoveredValue50 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u2031_;
               com.spire.presentation.packages.sprptba recoveredValue51 = ((com.spire.presentation.packages.sprqeca)(recoveredValue50)).spr_u201D_;
               com.spire.presentation.packages.sprzhca recoveredValue52 = ((com.spire.presentation.packages.sprptba)(recoveredValue51)).spr_u2018_;
               float recoveredValue53 = ((com.spire.presentation.packages.sprzhca)(recoveredValue52)).spr_u203C_;
               com.spire.presentation.packages.sprgeja recoveredValue54 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_u25A5__u253E_();
               float recoveredValue55 = ((com.spire.presentation.packages.sprgeja)(recoveredValue54)).spr_u2525__uFEFF__u2014_();
               float recoveredValue56 = (recoveredValue53 * recoveredValue55);
               recoveredValue59 = (float)(recoveredValue56);
               break joinrecoveredValue49;
            } else {
               recoveredValue59 = (float)(0.0F);
               break joinrecoveredValue49;
            }
            }
            this.spr_u00A9_ = recoveredValue59;
            com.spire.presentation.packages.sprgeja recoveredValue60 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_u25A5__u253E_();
            float recoveredValue61 = ((com.spire.presentation.packages.sprgeja)(recoveredValue60)).spr_u222B__u00AC_();
            boolean recoveredValue62 = java.lang.Float.isNaN((float)(recoveredValue61));
            float recoveredValue73;
            joinrecoveredValue63: {
      if ((recoveredValue62 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprqeca recoveredValue64 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u2031_;
               com.spire.presentation.packages.sprptba recoveredValue65 = ((com.spire.presentation.packages.sprqeca)(recoveredValue64)).spr_u201D_;
               com.spire.presentation.packages.sprzhca recoveredValue66 = ((com.spire.presentation.packages.sprptba)(recoveredValue65)).spr_u201C_;
               float recoveredValue67 = ((com.spire.presentation.packages.sprzhca)(recoveredValue66)).spr_u203C_;
               com.spire.presentation.packages.sprgeja recoveredValue68 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_u25A5__u253E_();
               float recoveredValue69 = ((com.spire.presentation.packages.sprgeja)(recoveredValue68)).spr_u222B__u00AC_();
               float recoveredValue70 = (recoveredValue67 * recoveredValue69);
               recoveredValue73 = (float)(recoveredValue70);
               break joinrecoveredValue63;
            } else {
               recoveredValue73 = (float)(0.0F);
               break joinrecoveredValue63;
            }
            }
            this.spr_u2031_ = recoveredValue73;
            com.spire.presentation.packages.sprgeja recoveredValue74 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_u25A5__u253E_();
            float recoveredValue75 = ((com.spire.presentation.packages.sprgeja)(recoveredValue74)).spr_u2525__uFEFF__u2014_();
            boolean recoveredValue76 = java.lang.Float.isNaN((float)(recoveredValue75));
            float recoveredValue87;
            joinrecoveredValue77: {
      if ((recoveredValue76 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprqeca recoveredValue78 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u2031_;
               com.spire.presentation.packages.sprptba recoveredValue79 = ((com.spire.presentation.packages.sprqeca)(recoveredValue78)).spr_u201D_;
               com.spire.presentation.packages.sprzhca recoveredValue80 = ((com.spire.presentation.packages.sprptba)(recoveredValue79)).spr_u2019_;
               float recoveredValue81 = ((com.spire.presentation.packages.sprzhca)(recoveredValue80)).spr_u203C_;
               com.spire.presentation.packages.sprgeja recoveredValue82 = ((com.spire.presentation.packages.sprebca)(arg1)).spr_u25A5__u253E_();
               float recoveredValue83 = ((com.spire.presentation.packages.sprgeja)(recoveredValue82)).spr_u2525__uFEFF__u2014_();
               float recoveredValue84 = (recoveredValue81 * recoveredValue83);
               recoveredValue87 = (float)(recoveredValue84);
               break joinrecoveredValue77;
            } else {
               recoveredValue87 = (float)(0.0F);
               break joinrecoveredValue77;
            }
            }
            this.spr_u2020_ = recoveredValue87;
            
            break joinrecoveredValue27;
         }
      }
      }
      com.spire.presentation.packages.sprecz recoveredValue89 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u2019_;
      joinrecoveredValue90: {
if (recoveredValue89 == null) {
         
         break joinrecoveredValue90;
      } else {
         com.spire.presentation.charts.entity.ChartEffectFormat recoveredValue94 = new com.spire.presentation.charts.entity.ChartEffectFormat((com.spire.presentation.packages.sprhfr)((((com.spire.presentation.packages.sprzoba)(arg0)).spr_u2019_)), (com.spire.presentation.packages.sprebca)(arg1));
         this.spr_u201D_ = recoveredValue94;
         
         break joinrecoveredValue90;
      }
      }
      com.spire.presentation.packages.sprfwba recoveredValue96 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u2026_;
      joinrecoveredValue97: {
if (recoveredValue96 == null) {
         
         break joinrecoveredValue97;
      } else {
         com.spire.presentation.packages.sprfwba recoveredValue99 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u2026_;
         com.spire.presentation.packages.sprxbca recoveredValue100 = ((com.spire.presentation.packages.sprfwba)(recoveredValue99)).spr_u2031_;
         this.spr_u2022_ = recoveredValue100;
         com.spire.presentation.packages.sprxbca recoveredValue101 = ((com.spire.presentation.charts.entity.ChartTextArea)(this)).spr_u2022_;
         com.spire.presentation.packages.sprebca recoveredValue102 = ((com.spire.presentation.charts.entity.ChartTextArea)(this)).spr_u201C_;
         com.spire.presentation.ActiveSlide recoveredValue103 = ((com.spire.presentation.Shape)(recoveredValue102)).spr_u203B_;
         ((com.spire.presentation.packages.sprxbca)(recoveredValue101)).spr_u06E9_ = recoveredValue103;
         com.spire.presentation.packages.sprfwba recoveredValue104 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u2026_;
         com.spire.presentation.packages.sprrpba recoveredValue105 = ((com.spire.presentation.packages.sprfwba)(recoveredValue104)).spr_u201D_;
         this.spr_u00B6_ = recoveredValue105;
         
         break joinrecoveredValue97;
      }
      }
      com.spire.presentation.packages.sprxbca recoveredValue107 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u201C_;
      joinrecoveredValue108: {
if (recoveredValue107 == null) {
         
         break joinrecoveredValue108;
      } else {
         com.spire.presentation.packages.sprxbca recoveredValue110 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u201C_;
         this.spr_u2019_ = recoveredValue110;
         com.spire.presentation.packages.sprxbca recoveredValue111 = ((com.spire.presentation.charts.entity.ChartTextArea)(this)).spr_u2019_;
         com.spire.presentation.packages.sprebca recoveredValue112 = ((com.spire.presentation.charts.entity.ChartTextArea)(this)).spr_u201C_;
         com.spire.presentation.ActiveSlide recoveredValue113 = ((com.spire.presentation.Shape)(recoveredValue112)).spr_u203B_;
         ((com.spire.presentation.packages.sprxbca)(recoveredValue111)).spr_u06E9_ = recoveredValue113;
         com.spire.presentation.packages.sprfwba recoveredValue114 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u2026_;
         if (recoveredValue114 != null) {
            
            break joinrecoveredValue108;
         } else {
            com.spire.presentation.packages.sprxbca recoveredValue116 = ((com.spire.presentation.charts.entity.ChartTextArea)(this)).spr_u2019_;
            this.spr_u2022_ = recoveredValue116;
            
            break joinrecoveredValue108;
         }
      }
      }
      com.spire.presentation.packages.sprxbca recoveredValue118 = ((com.spire.presentation.charts.entity.ChartTextArea)(this)).spr_u2022_;
      joinrecoveredValue119: {
if (recoveredValue118 == null) {
         
         break joinrecoveredValue119;
      } else {
         com.spire.presentation.packages.sprxbca recoveredValue121 = ((com.spire.presentation.charts.entity.ChartTextArea)(this)).spr_u2022_;
         com.spire.presentation.collections.ParagraphCollection recoveredValue122 = ((com.spire.presentation.packages.sprxbca)(recoveredValue121)).getParagraphs();
         int recoveredValue123 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue122)).getCount();
         if (recoveredValue123 != 0) {
            
            break joinrecoveredValue119;
         } else {
            com.spire.presentation.packages.sprxbca recoveredValue125 = ((com.spire.presentation.charts.entity.ChartTextArea)(this)).spr_u2022_;
            com.spire.presentation.collections.ParagraphCollection recoveredValue126 = ((com.spire.presentation.packages.sprxbca)(recoveredValue125)).getParagraphs();
            com.spire.presentation.ParagraphEx recoveredValue128 = new com.spire.presentation.ParagraphEx();
            int recoveredValue129 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue126)).append((com.spire.presentation.ParagraphEx)(recoveredValue128));
            int recoveredValue130 = recoveredValue129;
            com.spire.presentation.packages.sprxbca recoveredValue131 = ((com.spire.presentation.charts.entity.ChartTextArea)(this)).spr_u2022_;
            com.spire.presentation.collections.ParagraphCollection recoveredValue132 = ((com.spire.presentation.packages.sprxbca)(recoveredValue131)).getParagraphs();
            com.spire.presentation.ParagraphEx recoveredValue133 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue132)).get((int)(recoveredValue130));
            com.spire.presentation.collections.TextRangeCollection recoveredValue134 = ((com.spire.presentation.ParagraphEx)(recoveredValue133)).getTextRanges();
            com.spire.presentation.PortionEx recoveredValue136 = new com.spire.presentation.PortionEx();
            int recoveredValue137 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue134)).append((com.spire.presentation.PortionEx)(recoveredValue136));
            
            break joinrecoveredValue119;
         }
      }
      }
      java.lang.String recoveredValue139 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u00A9_;
      this.spr_u00AE_ = recoveredValue139;
      java.lang.String recoveredValue140 = ((com.spire.presentation.packages.sprzoba)(arg0)).spr_u2018_;
      this.spr_u2018_ = recoveredValue140;
      return;
   }
}
