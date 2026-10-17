package com.spire.presentation;

import com.spire.presentation.collections.ParagraphCollection;
import com.spire.presentation.collections.TabStopCollection;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.ColorType;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.packages.spraqaa;
import com.spire.presentation.packages.sprenr;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprgfr;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprmfz;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprnkz;
import com.spire.presentation.packages.sprnwba;
import com.spire.presentation.packages.spronca;
import com.spire.presentation.packages.sprozy;
import com.spire.presentation.packages.sprrar;
import com.spire.presentation.packages.sprsuga;
import com.spire.presentation.packages.sprsyba;
import com.spire.presentation.packages.sprtiy;
import com.spire.presentation.packages.sprtmz;
import com.spire.presentation.packages.sprtxba;
import com.spire.presentation.packages.sprusca;
import com.spire.presentation.packages.sprvqz;
import com.spire.presentation.packages.sprwmca;
import com.spire.presentation.packages.sprzlca;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class TextParagraphProperties implements ISlideComponent {
   public TriState spr_u21A1_;
   public TriState spr_u2328_;
   public boolean spr_u232E_;
   public boolean spr_u222B_;
   public TriState spr_u21C6_;
   public double spr_u06E9_;
   public short spr_u233A_;
   public static String[] spr_u222C_;
   public static String[] spr_u2326_;
   public short spr_u2243_;
   public static sprvqz spr_u2327_;
   public TriState spr_u232B_;
   public TextFont spr_u2339_;
   public PictureShape spr_u21A0_;
   public short spr_u233B_;
   public TriState spr_u224C_;
   public float spr_u232D_;
   public ISlideComponent spr_u222E_;
   public static String[] spr_u232C_;
   public boolean spr_u224B_;
   public NumberedBulletStyle spr_uFE34_;
   public ColorFormat spr_u2042_;
   public TriState spr_u2030_;
   public double spr_uFE3C_;
   public float spr_u2023_;
   public static String[] spr_u2013_;
   public float spr_uFEFF__u2014_;
   public float spr_u00AC_;
   public TriState spr_uFE3B_;
   public sprsyba spr_u203B_;
   public static String[] spr_u00A7_;
   public static String[] spr_u2046_;
   public static sprvqz spr_u2122_;
   public double spr_u2021_;
   public TabStopCollection spr_u2022_;
   public sprmqja spr_u00AE_;
   public TextBulletType spr_u00A9_ = TextBulletType.NONE;
   public static sprvqz spr_u2019_;
   public PortionFormatEx spr_u00B6_;
   private static final sprusca spr_u201C_;
   public double spr_u2018_;
   public FontAlignmentType spr_u2020_;
   public static String[] spr_u2026_;
   public TextAlignmentType spr_u203C_;
   public static final float spr_u201D_ = 72.0F;
   public boolean spr_u2031_;

   public void spr_u2447__u3028_/* $VF was: spr⑇〨 */() {
      if (this.spr_u203B_ != null) {
         this.spr_u2547__u3028_/* $VF was: spr╇〨 */(this);
      }
   }

   private void spr_u2547__u3028_/* $VF was: spr╇〨 */(TextParagraphProperties value) {
   }

   private float spr_u21A1__u2591_/* $VF was: spr↡░ */(sprhfr source, int index) {
      sprhfr node = source.spr_u2120__u253A_/* $VF was: spr℠┺ */(spr_u232C_[index], source.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      if (node == null) return Float.NaN;
      sprhfr value = node.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u2326_, "http://schemas.openxmlformats.org/drawingml/2006/main");
      if (value == null) return Float.NaN;
      return "spcPts".equals(value.spr_u25A7__u253B_/* $VF was: spr▧┻ */())
         ? -value.spr_u2588__u253B_/* $VF was: spr█┻ */("val", "", 12.0F)
         : value.spr_u2511__u253B_/* $VF was: spr┑┻ */("val", "", 100.0F);
   }

   public TriState getEastAsianLineBreak() {
      return this.spr_u21C6_;
   }

   public float getSpaceAfter() {
      return this.spr_u2023_;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public TextParagraphProperties(TextParagraphProperties textparagraphproperties1) {
      this.spr_u2328_ = TriState.FALSE;
      this.spr_u21A1_ = TriState.FALSE;
      this.spr_uFE34_ = NumberedBulletStyle.BULLET_ALPHA_LC_PERIOD;
      this.spr_u203C_ = TextAlignmentType.LEFT;
      this.spr_u2022_ = new TabStopCollection();
      this.spr_u2020_ = FontAlignmentType.AUTO;
      this.spr_u222E_ = null;
      this.spr_u00B6_ = null;
      this.spr_u232E_ = false;
      this.spr_u2030_ = TriState.TRUE;
      this.spr_u2022_ = new TabStopCollection();

      TextParagraphProperties textparagraphproperties2;
      label38: {
         label33: {
            try {
               this.spr_u2042_ = new ColorFormat(this);
            } catch (Exception exception2) {
               exception2.printStackTrace();

               try {
                  textparagraphproperties2 = this;
                  break label33;
               } catch (Exception exception1) {
                  textparagraphproperties2 = this;
                  exception1.printStackTrace();
                  break label38;
               }
            }

            textparagraphproperties2 = this;
         }

         try {
            textparagraphproperties2.spr_u00B6_ = new PortionFormatEx();
         } catch (Exception exception) {
            textparagraphproperties2 = this;
            exception.printStackTrace();
            break label38;
         }

         textparagraphproperties2 = this;
      }

      textparagraphproperties2.spr_u00B6_.spr_u2554__u253A_/* $VF was: spr╔┺ */(this);

      try {
         this.spr_u258E__u3027_/* $VF was: spr▎〧 */(textparagraphproperties1);
      } catch (DocumentEditException documenteditexception) {
         documenteditexception.printStackTrace();
      }
   }

   public void spr_u2446__u3028_/* $VF was: spr⑆〨 */(PortionFormatEx portionformatex) {
      this.spr_u2447__u3028_/* $VF was: spr⑇〨 */();
   }

   public float getIndent() {
      return (float)this.spr_u2021_;
   }

   public void spr_u215D__u3027_/* $VF was: spr⅝〧 */(TriState tristate) {
      this.spr_u21A1_ = tristate;
      this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
   }

   public void isBulletInheritFont(TriState tristate) {
      this.spr_u2328_ = tristate;
      this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
   }

   public TriState isBulletInheritFont() {
      return this.spr_u2328_;
   }

   public TriState getLatinLineBreak() {
      return this.spr_u224C_;
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u222E_ != null ? this.spr_u222E_.getPresentation() : null;
   }

   public void spr_u258E__u3027_/* $VF was: spr▎〧 */(TextParagraphProperties textparagraphproperties1) throws DocumentEditException {
      this.spr_u203C_ = textparagraphproperties1.spr_u203C_;
      this.spr_u21A1_ = textparagraphproperties1.spr_u21A1_;
      this.spr_u2328_ = textparagraphproperties1.spr_u2328_;
      this.spr_u2243_ = textparagraphproperties1.spr_u2243_;
      this.spr_u2042_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(textparagraphproperties1.spr_u2042_);
      this.spr_u2339_ = textparagraphproperties1.spr_u2339_;
      this.spr_u232D_ = textparagraphproperties1.spr_u232D_;
      this.spr_u21A0_ = new PictureShape(this, textparagraphproperties1.spr_u21A0_);
      this.spr_u00A9_ = textparagraphproperties1.spr_u00A9_;
      this.spr_u00B6_.spr_u2242__u2156_/* $VF was: spr≂⅖ */(textparagraphproperties1.spr_u00B6_);
      this.spr_u06E9_ = textparagraphproperties1.spr_u06E9_;
      this.spr_u233B_ = textparagraphproperties1.spr_u233B_;
      this.spr_u21C6_ = textparagraphproperties1.spr_u21C6_;
      this.spr_u2020_ = textparagraphproperties1.spr_u2020_;
      this.spr_uFE3B_ = textparagraphproperties1.spr_uFE3B_;
      this.spr_u2021_ = textparagraphproperties1.spr_u2021_;
      this.spr_u224C_ = textparagraphproperties1.spr_u224C_;
      this.spr_uFEFF__u2014_ = textparagraphproperties1.spr_uFEFF__u2014_;
      this.spr_u2023_ = textparagraphproperties1.spr_u2023_;
      this.spr_u2018_ = textparagraphproperties1.spr_u2018_;
      this.spr_uFE3C_ = textparagraphproperties1.spr_uFE3C_;
      this.spr_u233A_ = textparagraphproperties1.spr_u233A_;
      this.spr_uFE34_ = textparagraphproperties1.spr_uFE34_;
      this.spr_u232B_ = textparagraphproperties1.spr_u232B_;
      this.spr_u2022_.spr_u2519__u3004_/* $VF was: spr┙〄 */(textparagraphproperties1.spr_u2022_);
      this.spr_u00AC_ = textparagraphproperties1.spr_u00AC_;
   }

   public void setLevel(short i) {
      if (this.spr_u233B_ != i) {
         this.spr_u233B_ = (short)i;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void spr_u251C__u3028_/* $VF was: spr├〨 */(TextParagraphProperties textparagraphproperties1) {
      if (this.spr_u00A9_ == TextBulletType.UN_DEFINED) {
         this.spr_u00A9_ = textparagraphproperties1.spr_u00A9_;
      }

      if (this.spr_u2328_ == TriState.NULL) {
         this.spr_u2328_ = textparagraphproperties1.spr_u2328_;
      }

      if (this.spr_u21A1_ == TriState.NULL) {
         this.spr_u21A1_ = textparagraphproperties1.spr_u21A1_;
      }

      if (this.spr_u2243_ == -1) {
         this.spr_u2243_ = textparagraphproperties1.spr_u2243_;
      }

      if (this.spr_u2339_ == null) {
         this.spr_u2339_ = textparagraphproperties1.spr_u2339_;
      }

      if (Float.isNaN(this.spr_u232D_)) {
         this.spr_u232D_ = textparagraphproperties1.spr_u232D_;
      }

      if (this.spr_u2042_.spr_u2522__u2547_/* $VF was: spr┢╇ */() == sprgfr.spr_u2018_) {
         this.spr_u2042_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(textparagraphproperties1.spr_u2042_);
      }

      if (this.spr_u233A_ == -1) {
         this.spr_u233A_ = textparagraphproperties1.spr_u233A_;
      }

      if (this.spr_uFE34_ == NumberedBulletStyle.NONE) {
         this.spr_uFE34_ = textparagraphproperties1.spr_uFE34_;
      }

      if (this.spr_u203C_ == TextAlignmentType.NONE) {
         this.spr_u203C_ = textparagraphproperties1.spr_u203C_;
      }

      if (Float.isNaN(this.spr_uFEFF__u2014_)) {
         this.spr_uFEFF__u2014_ = textparagraphproperties1.spr_uFEFF__u2014_;
      }

      if (Float.isNaN(this.spr_u00AC_)) {
         this.spr_u00AC_ = textparagraphproperties1.spr_u00AC_;
      }

      if (Float.isNaN(this.spr_u2023_)) {
         this.spr_u2023_ = textparagraphproperties1.spr_u2023_;
      }

      if (this.spr_u21C6_ == TriState.NULL) {
         this.spr_u21C6_ = textparagraphproperties1.spr_u21C6_;
      }

      if (this.spr_u232B_ == TriState.NULL) {
         this.spr_u232B_ = textparagraphproperties1.spr_u232B_;
      }

      if (this.spr_u224C_ == TriState.NULL) {
         this.spr_u224C_ = textparagraphproperties1.spr_u224C_;
      }

      if (this.spr_uFE3B_ == TriState.NULL) {
         this.spr_uFE3B_ = textparagraphproperties1.spr_uFE3B_;
      }

      if (Double.isNaN(this.spr_u2018_)) {
         this.spr_u2018_ = textparagraphproperties1.spr_u2018_;
      }

      if (Double.isNaN(this.spr_uFE3C_)) {
         this.spr_uFE3C_ = textparagraphproperties1.spr_uFE3C_;
      }

      if (Double.isNaN(this.spr_u2021_)) {
         this.spr_u2021_ = textparagraphproperties1.spr_u2021_;
      }

      if (Double.isNaN(this.spr_u06E9_)) {
         this.spr_u06E9_ = textparagraphproperties1.spr_u06E9_;
      }

      if (this.spr_u2020_ == FontAlignmentType.NONE) {
         this.spr_u2020_ = textparagraphproperties1.spr_u2020_;
      }

      this.spr_u222E_ = textparagraphproperties1.spr_u222E_;
      if (this.spr_u21A0_.getEmbedImage() == null) {
         this.spr_u21A0_.spr_u2158__u2155_/* $VF was: spr⅘⅕ */(textparagraphproperties1.spr_u21A0_);
      }

      if (this.spr_u233B_ == -1) {
         this.spr_u233B_ = textparagraphproperties1.spr_u233B_;
      }

      int a;
      for (int j = a = 0; j < textparagraphproperties1.spr_u2022_.getCount(); j = ++a) {
         try {
            this.spr_u2022_.append(new TabStop(textparagraphproperties1.spr_u2022_.get(a).getPosition(), textparagraphproperties1.spr_u2022_.get(a).getAlignment()));
         } catch (DocumentEditException documenteditexception) {
            documenteditexception.printStackTrace();
         }
      }

      this.spr_u00B6_.spr_u2586__u2155_/* $VF was: spr▆⅕ */(textparagraphproperties1.spr_u00B6_);
   }

   public void spr_u252F__u2591_/* $VF was: spr┯░ */(short i) {
      if (this.spr_u233B_ != i) {
         this.spr_u233B_ = (short)i;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public short getNumberedBulletStartWith() {
      return this.spr_u233A_;
   }

   public NumberedBulletStyle getNumberedBulletStyle() {
      return this.spr_uFE34_;
   }

   public TextBulletType getTextTextBulletType() {
      return this.spr_u00A9_;
   }

   public TextAlignmentType getAlignment() {
      TextAlignmentType a = this.spr_u203C_;
      if (this.spr_u203C_ == TextAlignmentType.NONE) {
         try {
            sprenr sprenr;
            sprenr sprenrx = sprenr = (sprenr)((ParagraphCollection)(Object)((ParagraphEx)this.spr_u222E_).spr_u2031_).spr_u201C_.spr_u06E9_;
            int ax = this.getLevel();
            PlaceholderType axx = sprenr.getPlaceholder().getType();
            sprzlca sprzlca = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprenrx.getSlide(), sprnwba.class).getLayout(), sprzlca.class);

            int axxx;
            for (int j = axxx = 0; j < sprzlca.getShapes().getCount(); j = ++axxx) {
               sprenr sprenrxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprzlca.getShapes().get(axxx), sprenr.class);
               TextParagraphProperties[] axxxx;
               if (axx.equals(sprenrxx.getPlaceholder().getType())
                  && (axxxx = sprenrxx.getTextFrame().getTextStyle().spr_u2031_)[ax + 1].spr_u203C_ != TextAlignmentType.NONE) {
                  return axxxx[ax + 1].spr_u203C_;
               }
            }

            sprwmca sprwmca = sprzlca.spr_u2585__u2153_/* $VF was: spr▅⅓ */();
            if (axx.getName().toLowerCase().contains("title")) {
               a = sprwmca.getTitleStyle().spr_u2031_[ax + 1].spr_u203C_;
            } else if (axx.getName().toLowerCase().contains("body")) {
               a = sprwmca.getBodyStyle().spr_u2031_[ax + 1].spr_u203C_;
            } else {
               a = sprwmca.getOtherStyle().spr_u2031_[ax + 1].spr_u203C_;
            }
         } catch (Exception exception) {
            return TextAlignmentType.NONE;
         }
      }

      return a;
   }

   public void spr_u2544__u3027_/* $VF was: spr╄〧 */(sprtmz sprtmz) throws DocumentEditException {
      if (sprtmz != null) {
         TextParagraphProperties textparagraphproperties2;
         label33: {
            this.spr_u00A9_ = sprtmz.spr_u2339_;
            this.spr_u21A1_ = sprtmz.spr_u201D_;
            label32:
            if (this.spr_u21A1_.getValue() > 0) {
               try {
                  this.spr_u2042_ = new ColorFormat(this, sprtmz.spr_u21A0_);
               } catch (Exception exception) {
                  exception.printStackTrace();
                  break label32;
               }

               textparagraphproperties2 = this;
               break label33;
            }

            textparagraphproperties2 = this;
         }

         textparagraphproperties2.spr_u2243_ = (short)sprtmz.spr_u2122_;
         this.spr_u2328_ = sprtmz.spr_u2022_;
         this.spr_u2339_ = sprtmz.spr_u00B6_;
         this.spr_u232D_ = sprtmz.spr_u2042_;
         this.spr_uFE34_ = sprtmz.spr_u2326_;
         this.spr_u233A_ = sprtmz.spr_u2031_;
         if (sprtmz.spr_u00A9_ != null) {
            this.spr_u21A0_ = new PictureShape(this, sprtmz.spr_u00A9_);
         }

         this.spr_u2020_ = sprtmz.spr_u2023_;
         this.spr_u203C_ = sprtmz.spr_u2327_;
         this.spr_u233B_ = sprtmz.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
         this.spr_u2018_ = sprtmz.spr_uFE34_;
         this.spr_uFE3C_ = sprtmz.spr_u232D_;
         this.spr_u2021_ = sprtmz.spr_u2019_;
         this.spr_u06E9_ = sprtmz.spr_u00AC_;
         this.spr_u2023_ = sprtmz.spr_u2021_;
         this.spr_u00AC_ = sprtmz.spr_u2026_;
         this.spr_uFEFF__u2014_ = sprtmz.spr_u00AE_;
         this.spr_u21C6_ = sprtmz.spr_u2018_;
         this.spr_uFE3B_ = sprtmz.spr_u203B_;
         this.spr_u224C_ = sprtmz.spr_u2013_;
         this.spr_u232B_ = sprtmz.spr_u224C_;
         this.spr_u2022_.spr_u2519__u3004_/* $VF was: spr┙〄 */(sprtmz.spr_u233B_);
         if (sprtmz.spr_u201C_ != null) {
            this.spr_u00B6_.spr_u2242__u2156_/* $VF was: spr≂⅖ */(sprtmz.spr_u201C_);
            return;
         }
      } else {
         this.spr_u00A9_ = TextBulletType.UN_DEFINED;
         this.spr_u21A1_ = TriState.NULL;

         TextParagraphProperties textparagraphproperties1;
         label37: {
            try {
               this.spr_u2042_ = new ColorFormat(null);
            } catch (Exception exception1) {
               textparagraphproperties1 = this;
               exception1.printStackTrace();
               break label37;
            }

            textparagraphproperties1 = this;
         }

         textparagraphproperties1.spr_u2243_ = -1;
         this.spr_u2328_ = TriState.NULL;
         this.spr_u2339_ = null;
         this.spr_u232D_ = Float.NaN;
         this.spr_u233A_ = -1;
         this.spr_u2020_ = FontAlignmentType.NONE;
         this.spr_u203C_ = TextAlignmentType.NONE;
         this.spr_u2018_ = Double.NaN;
         this.spr_uFE3C_ = Double.NaN;
         this.spr_u2021_ = Double.NaN;
         this.spr_u06E9_ = Double.NaN;
         this.spr_u2023_ = Float.NaN;
         this.spr_u00AC_ = Float.NaN;
         this.spr_uFEFF__u2014_ = Float.NaN;
         this.spr_u21C6_ = TriState.NULL;
         this.spr_uFE3B_ = TriState.NULL;
         this.spr_u224C_ = TriState.NULL;
         this.spr_u232B_ = TriState.NULL;
         this.spr_u2022_.clear();
      }
   }

   public char getBulletChar() {
      return (char)this.spr_u2243_;
   }

   @Override
   public ActiveSlide getSlide() throws Exception {
      return this.spr_u222E_ != null ? this.spr_u222E_.getSlide() : null;
   }

   public boolean getCustomBulletColor() {
      return this.spr_u21A1_ == TriState.TRUE;
   }

   public void spr_u2581__u3028_/* $VF was: spr▁〨 */() {
      this.spr_u2447__u3028_/* $VF was: spr⑇〨 */();
   }

   public TextParagraphProperties() {
      this.spr_u2328_ = TriState.FALSE;
      this.spr_u21A1_ = TriState.FALSE;
      this.spr_uFE34_ = NumberedBulletStyle.BULLET_ALPHA_LC_PERIOD;
      this.spr_u203C_ = TextAlignmentType.LEFT;
      this.spr_u2022_ = new TabStopCollection();
      this.spr_u2020_ = FontAlignmentType.AUTO;
      this.spr_u222E_ = null;
      this.spr_u00B6_ = null;
      this.spr_u232E_ = false;
      this.spr_u2030_ = TriState.TRUE;
      this.spr_u233B_ = -1;
      this.spr_u2328_ = TriState.NULL;
      this.spr_u21A1_ = TriState.NULL;
      this.spr_u2243_ = -1;
      this.spr_u2339_ = null;
      this.spr_u232D_ = Float.NaN;

      TextParagraphProperties textparagraphproperties1;
      label25: {
         try {
            this.spr_u2042_ = new ColorFormat(this);
         } catch (Exception exception1) {
            textparagraphproperties1 = this;
            exception1.printStackTrace();
            break label25;
         }

         textparagraphproperties1 = this;
      }

      textparagraphproperties1.spr_u00A9_ = TextBulletType.UN_DEFINED;
      this.spr_u233A_ = -1;
      this.spr_u203C_ = TextAlignmentType.NONE;
      this.spr_uFEFF__u2014_ = Float.NaN;
      this.spr_u00AC_ = Float.NaN;
      this.spr_u2023_ = Float.NaN;
      this.spr_u21C6_ = TriState.NULL;
      this.spr_u232B_ = TriState.NULL;
      this.spr_u224C_ = TriState.NULL;
      this.spr_uFE3B_ = TriState.NULL;
      this.spr_u2018_ = Double.NaN;
      this.spr_uFE3C_ = Double.NaN;
      this.spr_u2021_ = Double.NaN;
      this.spr_u06E9_ = Double.NaN;
      this.spr_u2022_ = new TabStopCollection();
      this.spr_u2020_ = FontAlignmentType.NONE;
      this.spr_u21A0_ = new PictureShape(this);

      label20: {
         try {
            this.spr_u00B6_ = new PortionFormatEx();
         } catch (Exception exception) {
            textparagraphproperties1 = this;
            exception.printStackTrace();
            break label20;
         }

         textparagraphproperties1 = this;
      }

      textparagraphproperties1.spr_u00B6_.spr_u2554__u253A_/* $VF was: spr╔┺ */(this);
   }

   public void setLeftMargin(float f) {
      if (this.spr_u2018_ != f) {
         this.spr_u2018_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public float getSpaceBefore() {
      return this.spr_u00AC_;
   }

   public void spr_u2590__u3027_/* $VF was: spr▐〧 */(TextParagraphProperties textparagraphproperties1) throws DocumentEditException {
      if (this.spr_u00A9_ != TextBulletType.UN_DEFINED) {
         textparagraphproperties1.spr_u00A9_ = this.spr_u00A9_;
      }

      if (this.spr_u2328_ != TriState.NULL) {
         textparagraphproperties1.spr_u2328_ = this.spr_u2328_;
      }

      if (this.spr_u21A1_ != TriState.NULL) {
         textparagraphproperties1.spr_u21A1_ = this.spr_u21A1_;
      }

      if (this.spr_u2243_ != -1) {
         textparagraphproperties1.spr_u2243_ = this.spr_u2243_;
      }

      if (this.spr_u2339_ != null) {
         textparagraphproperties1.spr_u2339_ = this.spr_u2339_;
      }

      if (!Float.isNaN(this.spr_u232D_)) {
         textparagraphproperties1.spr_u232D_ = this.spr_u232D_;
      }

      if (this.spr_u2042_.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
         textparagraphproperties1.spr_u2042_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(this.spr_u2042_);
      }

      if (this.spr_u233A_ != -1) {
         textparagraphproperties1.spr_u233A_ = this.spr_u233A_;
      }

      if (this.spr_uFE34_ != NumberedBulletStyle.NONE && (this.spr_u224B_ || this.spr_uFE34_ != NumberedBulletStyle.BULLET_ALPHA_LC_PERIOD)) {
         textparagraphproperties1.spr_u224B_ = true;
         textparagraphproperties1.spr_uFE34_ = this.spr_uFE34_;
      }

      if (this.spr_u203C_ != TextAlignmentType.NONE) {
         textparagraphproperties1.spr_u203C_ = this.spr_u203C_;
      }

      if (!Float.isNaN(this.spr_uFEFF__u2014_)) {
         textparagraphproperties1.spr_uFEFF__u2014_ = this.spr_uFEFF__u2014_;
      }

      if (!Float.isNaN(this.spr_u00AC_)) {
         textparagraphproperties1.spr_u00AC_ = this.spr_u00AC_;
      }

      if (!Float.isNaN(this.spr_u2023_)) {
         textparagraphproperties1.spr_u2023_ = this.spr_u2023_;
      }

      if (this.spr_u21C6_ != TriState.NULL) {
         textparagraphproperties1.spr_u21C6_ = this.spr_u21C6_;
      }

      if (this.spr_u232B_ != TriState.NULL) {
         textparagraphproperties1.spr_u232B_ = this.spr_u232B_;
      }

      if (this.spr_u224C_ != TriState.NULL) {
         textparagraphproperties1.spr_u224C_ = this.spr_u224C_;
      }

      if (this.spr_uFE3B_ != TriState.NULL) {
         textparagraphproperties1.spr_uFE3B_ = this.spr_uFE3B_;
      }

      if (!Double.isNaN(this.spr_u2018_)) {
         textparagraphproperties1.spr_u2018_ = this.spr_u2018_;
      }

      if (!Double.isNaN(this.spr_uFE3C_)) {
         textparagraphproperties1.spr_uFE3C_ = this.spr_uFE3C_;
      }

      if (!Double.isNaN(this.spr_u2021_)) {
         textparagraphproperties1.spr_u2021_ = this.spr_u2021_;
      }

      if (!Double.isNaN(this.spr_u06E9_)) {
         textparagraphproperties1.spr_u06E9_ = this.spr_u06E9_;
      }

      if (this.spr_u2020_ != FontAlignmentType.NONE) {
         textparagraphproperties1.spr_u2020_ = this.spr_u2020_;
      }

      textparagraphproperties1.spr_u222E_ = this.spr_u222E_;
      if (this.spr_u21A0_.getEmbedImage() != null) {
         textparagraphproperties1.spr_u21A0_.spr_u2158__u2155_/* $VF was: spr⅘⅕ */(this.spr_u21A0_);
      }

      if (this.spr_u233B_ != -1) {
         textparagraphproperties1.spr_u233B_ = this.spr_u233B_;
      }

      if (this.spr_u00AE_ != null) {
         textparagraphproperties1.spr_u00AE_ = this.spr_u00AE_;
      }

      try {
         if (this.spr_u222E_ != null && this.spr_u222E_.getSlide() instanceof sprnwba && this.spr_u2022_ != null && this.spr_u2022_.getCount() > 0) {
            textparagraphproperties1.spr_u2022_ = this.spr_u2022_;
         } else {
            int i = 0;

            while (i < this.spr_u2022_.getCount()) {
               TabStopCollection tabstopcollection = textparagraphproperties1.spr_u2022_;
               double d0 = this.spr_u2022_.get(i).getPosition();
               TabStop tabstop = this.spr_u2022_.get(i);
               i++;
               tabstopcollection.append(new TabStop(d0, tabstop.getAlignment()));
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      this.spr_u00B6_.spr_u253A__u2156_/* $VF was: spr┺⅖ */(textparagraphproperties1.spr_u00B6_);
   }

   public float getRightMargin() {
      return (float)this.spr_uFE3C_;
   }

   public TriState getHangingPunctuation() {
      return this.spr_uFE3B_;
   }

   public TextParagraphProperties spr_u258D__u3027_/* $VF was: spr▍〧 */(TextParagraphProperties textparagraphproperties1) {
      TextParagraphProperties textparagraphproperties2 = new TextParagraphProperties(textparagraphproperties1);

      try {
         this.spr_u2590__u3027_/* $VF was: spr▐〧 */(textparagraphproperties2);
         return textparagraphproperties2;
      } catch (DocumentEditException documenteditexception) {
         documenteditexception.printStackTrace();
         return textparagraphproperties2;
      }
   }

   public void spr_u222B__u3028_/* $VF was: spr∫〨 */(float f) {
      if (this.spr_uFEFF__u2014_ != f) {
         this.spr_uFEFF__u2014_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public ColorFormat getBulletColor() {
      return this.spr_u2042_;
   }

   public void setNumberedBulletStartWith(short i) {
      if (this.spr_u233A_ != i) {
         this.spr_u233A_ = (short)i;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public float getLineSpacing() {
      return this.spr_uFEFF__u2014_;
   }

   public boolean spr_u215B__u3027_/* $VF was: spr⅛〧 */(TextParagraphProperties textparagraphproperties1) {
      return this.spr_u233B_ == textparagraphproperties1.spr_u233B_
         && this.spr_u00A9_ == textparagraphproperties1.spr_u00A9_
         && this.spr_u2328_ == textparagraphproperties1.spr_u2328_
         && this.spr_u21A1_ == textparagraphproperties1.spr_u21A1_
         && this.spr_u2243_ == textparagraphproperties1.spr_u2243_
         && this.spr_u2339_ == textparagraphproperties1.spr_u2339_
         && spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(this.spr_u232D_, textparagraphproperties1.spr_u232D_)
         && this.spr_u2042_ == textparagraphproperties1.spr_u2042_
         && this.spr_u233A_ == textparagraphproperties1.spr_u233A_
         && this.spr_uFE34_ == textparagraphproperties1.spr_uFE34_
         && this.spr_u203C_ == textparagraphproperties1.spr_u203C_
         && spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(this.spr_uFEFF__u2014_, textparagraphproperties1.spr_uFEFF__u2014_)
         && spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(this.spr_u00AC_, textparagraphproperties1.spr_u00AC_)
         && spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(this.spr_u2023_, textparagraphproperties1.spr_u2023_)
         && this.spr_u21C6_ == textparagraphproperties1.spr_u21C6_
         && this.spr_u232B_ == textparagraphproperties1.spr_u232B_
         && this.spr_u224C_ == textparagraphproperties1.spr_u224C_
         && this.spr_uFE3B_ == textparagraphproperties1.spr_uFE3B_
         && spraqaa.spr_u2521__u25A5_/* $VF was: spr┡▥ */(this.spr_u2018_, textparagraphproperties1.spr_u2018_)
         && spraqaa.spr_u2521__u25A5_/* $VF was: spr┡▥ */(this.spr_uFE3C_, textparagraphproperties1.spr_uFE3C_)
         && spraqaa.spr_u2521__u25A5_/* $VF was: spr┡▥ */(this.spr_u2021_, textparagraphproperties1.spr_u2021_)
         && this.spr_u2020_ == textparagraphproperties1.spr_u2020_
         && spraqaa.spr_u2521__u25A5_/* $VF was: spr┡▥ */(this.spr_u06E9_, textparagraphproperties1.spr_u06E9_)
         && this.spr_u2022_.equals(textparagraphproperties1.spr_u2022_)
         && this.spr_u00B6_.spr_u25A2__u2155_/* $VF was: spr▢⅕ */(textparagraphproperties1.spr_u00B6_);
   }

   public PortionFormatEx getDefaultTextRangeProperties() {
      return this.spr_u00B6_;
   }

   public void setIndent(float f) {
      if (this.spr_u2021_ != f) {
         this.spr_u2021_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public TextFont getBulletFont() {
      return this.spr_u2339_;
   }

   public TriState getRightToLeft() {
      return this.spr_u232B_;
   }

   public short getLevel() {
      return this.spr_u233B_ < 0 ? 0 : this.spr_u233B_;
   }

   public FontAlignmentType getFontAlignment() {
      return this.spr_u2020_;
   }

   public void setAlignment(TextAlignmentType textalignmenttype) {
      if (this.spr_u203C_ != textalignmenttype) {
         this.spr_u203C_ = textalignmenttype;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   static {
      String[] astring4 = new String[2];
      boolean flag = true;
      astring4[0] = "buClrTx";
      astring4[1] = "buClr";
      spr_u00A7_ = astring4;
      astring4 = new String[3];
      flag = true;
      astring4[0] = "buSzTx";
      astring4[1] = "buSzPct";
      astring4[2] = "buSzPts";
      spr_u2013_ = astring4;
      astring4 = new String[4];
      flag = true;
      astring4[0] = "buNone";
      astring4[1] = "buAutoNum";
      astring4[2] = "buChar";
      astring4[3] = "buBlip";
      spr_u2046_ = astring4;
      astring4 = new String[2];
      flag = true;
      astring4[0] = "buFont";
      astring4[1] = "buFontTx";
      spr_u2026_ = astring4;
      astring4 = new String[3];
      flag = true;
      astring4[0] = "lnSpc";
      astring4[1] = "spcBef";
      astring4[2] = "spcAft";
      spr_u232C_ = astring4;
      astring4 = new String[2];
      flag = true;
      astring4[0] = "spcPct";
      astring4[1] = "spcPts";
      spr_u2326_ = astring4;
      String[] astring = new String[41];
      boolean flag1 = true;
      astring[0] = "alphaLcPeriod";
      astring[1] = "alphaUcPeriod";
      astring[2] = "arabicParenR";
      astring[3] = "arabicPeriod";
      astring[4] = "romanLcParenBoth";
      astring[5] = "romanLcParenR";
      astring[6] = "romanLcPeriod";
      astring[7] = "romanUcPeriod";
      astring[8] = "alphaLcParenBoth";
      astring[9] = "alphaLcParenR";
      astring[10] = "alphaUcParenBoth";
      astring[11] = "alphaUcParenR";
      astring[12] = "arabicParenBoth";
      astring[13] = "arabicPlain";
      astring[14] = "romanUcParenBoth";
      astring[15] = "romanUcParenR";
      astring[16] = "ea1ChsPlain";
      astring[17] = "ea1ChsPeriod";
      astring[18] = "circleNumDbPlain";
      astring[19] = "circleNumWdWhitePlain";
      astring[20] = "circleNumWdBlackPlain";
      astring[21] = "ea1ChtPlain";
      astring[22] = "ea1ChtPeriod";
      astring[23] = "arabic1Minus";
      astring[24] = "arabic2Minus";
      astring[25] = "hebrew2Minus";
      astring[26] = "ea1JpnKorPlain";
      astring[27] = "ea1JpnKorPeriod";
      astring[28] = "arabicDbPlain";
      astring[29] = "arabicDbPeriod";
      astring[30] = "thaiAlphaPeriod";
      astring[31] = "thaiAlphaParenR";
      astring[32] = "thaiAlphaParenBoth";
      astring[33] = "thaiNumPeriod";
      astring[34] = "thaiNumParenR";
      astring[35] = "thaiNumParenBoth";
      astring[36] = "hindiAlphaPeriod";
      astring[37] = "hindiNumPeriod";
      astring[38] = "ea1JpnChsDbPeriod";
      astring[39] = "hindiNumParenR";
      astring[40] = "hindiAlpha1Period";
      spr_u2019_ = new sprvqz(astring);
      String[] astring1 = new String[5];
      flag1 = true;
      astring1[0] = "auto";
      astring1[1] = "t";
      astring1[2] = "ctr";
      astring1[3] = "b";
      astring1[4] = "base";
      spr_u2122_ = new sprvqz(astring1);
      String[] astring2 = new String[4];
      flag1 = true;
      astring2[0] = "l";
      astring2[1] = "ctr";
      astring2[2] = "r";
      astring2[3] = "dec";
      spr_u2327_ = new sprvqz(astring2);
      astring4 = new String[11];
      flag = true;
      astring4[0] = "pPr";
      astring4[1] = "defPPr";
      astring4[2] = "lvl1pPr";
      astring4[3] = "lvl2pPr";
      astring4[4] = "lvl3pPr";
      astring4[5] = "lvl4pPr";
      astring4[6] = "lvl5pPr";
      astring4[7] = "lvl6pPr";
      astring4[8] = "lvl7pPr";
      astring4[9] = "lvl8pPr";
      astring4[10] = "lvl9pPr";
      spr_u222C_ = astring4;
      String[] astring3 = new String[5];
      flag1 = true;
      astring3[0] = "ctr";
      astring3[1] = "l";
      astring3[2] = "r";
      astring3[3] = "just";
      astring3[4] = "dist";
      spr_u201C_ = new sprusca(astring3);
   }

   public ColorFormat spr_u257B__u3027_/* $VF was: spr╻〧 */() {
      return this.spr_u2042_;
   }

   public void setLineSpacing(float f) {
      if (this.spr_uFEFF__u2014_ != f) {
         this.spr_uFEFF__u2014_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void setCustomBulletColor(boolean i) {
      if (i) {
         this.spr_u21A1_ = TriState.TRUE;
      } else {
         this.spr_u21A1_ = TriState.FALSE;
      }
   }

   public void spr_u252C__u3027_/* $VF was: spr┬〧 */(TextParagraphProperties textparagraphproperties1, TextParagraphProperties textparagraphproperties2) {
      TextParagraphProperties textparagraphproperties3;
      label334: {
         if (this.spr_u00A9_ == TextBulletType.UN_DEFINED) {
            if (textparagraphproperties1.spr_u00A9_ != TextBulletType.UN_DEFINED) {
               textparagraphproperties3 = this;
               this.spr_u00A9_ = textparagraphproperties1.spr_u00A9_;
               break label334;
            }

            if (textparagraphproperties2.spr_u00A9_ != TextBulletType.UN_DEFINED) {
               this.spr_u00A9_ = TextBulletType.NONE;
            }
         }

         textparagraphproperties3 = this;
      }

      label328: {
         if (textparagraphproperties3.spr_u2328_ == TriState.NULL) {
            if (textparagraphproperties1.spr_u2328_ != TriState.NULL) {
               textparagraphproperties3 = this;
               this.spr_u2328_ = textparagraphproperties1.spr_u2328_;
               break label328;
            }

            if (textparagraphproperties2.spr_u2328_ != TriState.NULL) {
               this.spr_u2328_ = TriState.FALSE;
            }
         }

         textparagraphproperties3 = this;
      }

      label322: {
         if (textparagraphproperties3.spr_u21A1_ == TriState.NULL) {
            if (textparagraphproperties1.spr_u21A1_ != TriState.NULL) {
               textparagraphproperties3 = this;
               this.spr_u21A1_ = textparagraphproperties1.spr_u21A1_;
               break label322;
            }

            if (textparagraphproperties2.spr_u21A1_ != TriState.NULL) {
               this.spr_u21A1_ = TriState.FALSE;
            }
         }

         textparagraphproperties3 = this;
      }

      label316: {
         if (textparagraphproperties3.spr_u2243_ == -1) {
            if (textparagraphproperties1.spr_u2243_ != -1) {
               textparagraphproperties3 = this;
               this.spr_u2243_ = textparagraphproperties1.spr_u2243_;
               break label316;
            }

            if (textparagraphproperties2.spr_u2243_ != -1) {
               this.spr_u2243_ = 8224;
            }
         }

         textparagraphproperties3 = this;
      }

      label310: {
         if (textparagraphproperties3.spr_u2339_ == null) {
            if (textparagraphproperties1.spr_u2339_ != null) {
               textparagraphproperties3 = this;
               this.spr_u2339_ = textparagraphproperties1.spr_u2339_;
               break label310;
            }

            if (textparagraphproperties2.spr_u2339_ != null) {
               this.spr_u2339_ = TextFont.spr_u2031_;
            }
         }

         textparagraphproperties3 = this;
      }

      label304: {
         if (Float.isNaN(textparagraphproperties3.spr_u232D_)) {
            if (!Float.isNaN(textparagraphproperties1.spr_u232D_)) {
               textparagraphproperties3 = this;
               this.spr_u232D_ = textparagraphproperties1.spr_u232D_;
               break label304;
            }

            if (!Float.isNaN(textparagraphproperties2.spr_u232D_)) {
               this.spr_u232D_ = 100.0F;
            }
         }

         textparagraphproperties3 = this;
      }

      label298: {
         if (textparagraphproperties3.spr_u2042_.spr_u2522__u2547_/* $VF was: spr┢╇ */() == sprgfr.spr_u2018_) {
            if (textparagraphproperties1.spr_u2042_.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
               textparagraphproperties3 = this;
               this.spr_u2042_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(textparagraphproperties1.spr_u2042_);
               break label298;
            }

            label295:
            if (textparagraphproperties2.spr_u2042_.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
               try {
                  this.spr_u2042_.setKnownColor(KnownColors.BLACK);
               } catch (Exception exception1) {
                  exception1.printStackTrace();
                  break label295;
               }

               textparagraphproperties3 = this;
               break label298;
            }
         }

         textparagraphproperties3 = this;
      }

      label288: {
         if (textparagraphproperties3.spr_u233A_ == -1) {
            if (textparagraphproperties1.spr_u233A_ != -1) {
               textparagraphproperties3 = this;
               this.spr_u233A_ = textparagraphproperties1.spr_u233A_;
               break label288;
            }

            if (textparagraphproperties2.spr_u233A_ != -1) {
               this.spr_u233A_ = 1;
            }
         }

         textparagraphproperties3 = this;
      }

      label282: {
         if (textparagraphproperties3.spr_u203C_ == TextAlignmentType.NONE) {
            if (textparagraphproperties1.spr_u203C_ != TextAlignmentType.NONE) {
               textparagraphproperties3 = this;
               this.spr_u203C_ = textparagraphproperties1.spr_u203C_;
               break label282;
            }

            if (textparagraphproperties2.spr_u203C_ != TextAlignmentType.NONE) {
               this.spr_u203C_ = TextAlignmentType.LEFT;
            }
         }

         textparagraphproperties3 = this;
      }

      label276: {
         if (Float.isNaN(textparagraphproperties3.spr_uFEFF__u2014_)) {
            if (!Float.isNaN(textparagraphproperties1.spr_uFEFF__u2014_)) {
               textparagraphproperties3 = this;
               this.spr_uFEFF__u2014_ = textparagraphproperties1.spr_uFEFF__u2014_;
               break label276;
            }

            if (!Float.isNaN(textparagraphproperties2.spr_uFEFF__u2014_)) {
               this.spr_uFEFF__u2014_ = 100.0F;
            }
         }

         textparagraphproperties3 = this;
      }

      label270: {
         if (Float.isNaN(textparagraphproperties3.spr_u00AC_)) {
            if (!Float.isNaN(textparagraphproperties1.spr_u00AC_)) {
               textparagraphproperties3 = this;
               this.spr_u00AC_ = textparagraphproperties1.spr_u00AC_;
               break label270;
            }

            if (!Float.isNaN(textparagraphproperties2.spr_u00AC_)) {
               this.spr_u00AC_ = 0.0F;
            }
         }

         textparagraphproperties3 = this;
      }

      label264: {
         if (Float.isNaN(textparagraphproperties3.spr_u2023_)) {
            if (!Float.isNaN(textparagraphproperties1.spr_u2023_)) {
               textparagraphproperties3 = this;
               this.spr_u2023_ = textparagraphproperties1.spr_u2023_;
               break label264;
            }

            if (!Float.isNaN(textparagraphproperties2.spr_u2023_)) {
               this.spr_u2023_ = 0.0F;
            }
         }

         textparagraphproperties3 = this;
      }

      label258: {
         if (textparagraphproperties3.spr_u21C6_ == TriState.NULL) {
            if (textparagraphproperties1.spr_u21C6_ != TriState.NULL) {
               textparagraphproperties3 = this;
               this.spr_u21C6_ = textparagraphproperties1.spr_u21C6_;
               break label258;
            }

            if (textparagraphproperties2.spr_u21C6_ != TriState.NULL) {
               this.spr_u21C6_ = TriState.FALSE;
            }
         }

         textparagraphproperties3 = this;
      }

      label252: {
         if (textparagraphproperties3.spr_u232B_ == TriState.NULL) {
            if (textparagraphproperties1.spr_u232B_ != TriState.NULL) {
               textparagraphproperties3 = this;
               this.spr_u232B_ = textparagraphproperties1.spr_u232B_;
               break label252;
            }

            if (textparagraphproperties2.spr_u232B_ != TriState.NULL) {
               this.spr_u232B_ = TriState.FALSE;
            }
         }

         textparagraphproperties3 = this;
      }

      label246: {
         if (textparagraphproperties3.spr_u224C_ == TriState.NULL) {
            if (textparagraphproperties1.spr_u224C_ != TriState.NULL) {
               textparagraphproperties3 = this;
               this.spr_u224C_ = textparagraphproperties1.spr_u224C_;
               break label246;
            }

            if (textparagraphproperties2.spr_u224C_ != TriState.NULL) {
               this.spr_u224C_ = TriState.FALSE;
            }
         }

         textparagraphproperties3 = this;
      }

      label240: {
         if (textparagraphproperties3.spr_uFE3B_ == TriState.NULL) {
            if (textparagraphproperties1.spr_uFE3B_ != TriState.NULL) {
               textparagraphproperties3 = this;
               this.spr_uFE3B_ = textparagraphproperties1.spr_uFE3B_;
               break label240;
            }

            if (textparagraphproperties2.spr_uFE3B_ != TriState.NULL) {
               this.spr_uFE3B_ = TriState.FALSE;
            }
         }

         textparagraphproperties3 = this;
      }

      label234: {
         if (Double.isNaN(textparagraphproperties3.spr_u2018_)) {
            if (!Double.isNaN(textparagraphproperties1.spr_u2018_)) {
               textparagraphproperties3 = this;
               this.spr_u2018_ = textparagraphproperties1.spr_u2018_;
               break label234;
            }

            if (!Double.isNaN(textparagraphproperties2.spr_u2018_)) {
               this.spr_u2018_ = 0.0;
            }
         }

         textparagraphproperties3 = this;
      }

      label228: {
         if (Double.isNaN(textparagraphproperties3.spr_uFE3C_)) {
            if (!Double.isNaN(textparagraphproperties1.spr_uFE3C_)) {
               textparagraphproperties3 = this;
               this.spr_uFE3C_ = textparagraphproperties1.spr_uFE3C_;
               break label228;
            }

            if (!Double.isNaN(textparagraphproperties2.spr_uFE3C_)) {
               this.spr_uFE3C_ = 0.0;
            }
         }

         textparagraphproperties3 = this;
      }

      label222: {
         if (Double.isNaN(textparagraphproperties3.spr_u2021_)) {
            if (!Double.isNaN(textparagraphproperties1.spr_u2021_)) {
               textparagraphproperties3 = this;
               this.spr_u2021_ = textparagraphproperties1.spr_u2021_;
               break label222;
            }

            if (!Double.isNaN(textparagraphproperties2.spr_u2021_)) {
               this.spr_u2021_ = 0.0;
            }
         }

         textparagraphproperties3 = this;
      }

      label216: {
         if (Double.isNaN(textparagraphproperties3.spr_u06E9_)) {
            if (!Double.isNaN(textparagraphproperties1.spr_u06E9_)) {
               textparagraphproperties3 = this;
               this.spr_u06E9_ = textparagraphproperties1.spr_u06E9_;
               break label216;
            }

            if (!Double.isNaN(textparagraphproperties2.spr_u06E9_)) {
               this.spr_u06E9_ = 72.0;
            }
         }

         textparagraphproperties3 = this;
      }

      label210: {
         if (textparagraphproperties3.spr_u2020_ == FontAlignmentType.NONE) {
            if (textparagraphproperties1.spr_u2020_ != FontAlignmentType.NONE) {
               textparagraphproperties3 = this;
               this.spr_u2020_ = textparagraphproperties1.spr_u2020_;
               break label210;
            }

            if (textparagraphproperties2.spr_u2020_ != FontAlignmentType.NONE) {
               this.spr_u2020_ = FontAlignmentType.AUTO;
            }
         }

         textparagraphproperties3 = this;
      }

      label204: {
         if (textparagraphproperties3.spr_u21A0_.getEmbedImage() == null) {
            if (textparagraphproperties1.spr_u21A0_.getEmbedImage() != null) {
               textparagraphproperties3 = this;
               this.spr_u21A0_.spr_u2158__u2155_/* $VF was: spr⅘⅕ */(textparagraphproperties1.spr_u21A0_);
               break label204;
            }

            if (textparagraphproperties2.spr_u21A0_.getEmbedImage() != null) {
               this.spr_u21A0_ = null;
            }
         }

         textparagraphproperties3 = this;
      }

      label198: {
         if (textparagraphproperties3.spr_u233B_ == -1) {
            if (textparagraphproperties1.spr_u233B_ != -1) {
               textparagraphproperties3 = this;
               this.spr_u233B_ = textparagraphproperties1.spr_u233B_;
               break label198;
            }

            if (textparagraphproperties2.spr_u233B_ != -1) {
               this.spr_u233B_ = -1;
            }
         }

         textparagraphproperties3 = this;
      }

      int a;
      if (textparagraphproperties3.spr_u2022_.getCount() == 0 && textparagraphproperties1.spr_u2022_.getCount() != 0) {
         for (int j = a = 0; j < textparagraphproperties1.spr_u2022_.getCount(); j = ++a) {
            try {
               this.spr_u2022_.append(new TabStop(textparagraphproperties1.spr_u2022_.get(a).getPosition(), textparagraphproperties1.spr_u2022_.get(a).getAlignment()));
            } catch (DocumentEditException documenteditexception) {
               documenteditexception.printStackTrace();
            }
         }
      }

      try {
         this.spr_u00B6_
            .spr_u2444__u2156_/* $VF was: spr⑄⅖ */(textparagraphproperties1.getDefaultTextRangeProperties(), textparagraphproperties2.getDefaultTextRangeProperties());
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public float getBulletSize() {
      return this.spr_u232D_;
   }

   public PictureShape spr_u257A__u3027_/* $VF was: spr╺〧 */() {
      return this.spr_u21A0_;
   }

   public void setTextTextBulletType(TextBulletType textbullettype) {
      if (this.spr_u00A9_ != textbullettype) {
         this.spr_u00A9_ = textbullettype;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void setRightMargin(float f) {
      if (this.spr_uFE3C_ != f) {
         this.spr_uFE3C_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public TriState spr_u250B__u3028_/* $VF was: spr┋〨 */() {
      return this.spr_u21A1_;
   }

   public float getDefaultTabSize() {
      return (float)this.spr_u06E9_;
   }

   public void spr_u25A0__u3028_/* $VF was: spr■〨 */(sprhfr sprhfr, String s, String s1, boolean i) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      int j = !i
            && this.spr_u00A9_ == TextBulletType.UN_DEFINED
            && this.spr_u21A1_ == TriState.NULL
            && this.spr_u2042_.spr_u2522__u2547_/* $VF was: spr┢╇ */() == sprgfr.spr_u2018_
            && this.spr_u2243_ == -1
            && this.spr_u2328_ == TriState.NULL
            && this.spr_u2339_ == null
            && Float.isNaN(this.spr_u232D_)
            && this.spr_u233A_ == -1
            && this.spr_u2020_ == FontAlignmentType.NONE
            && this.spr_u203C_ == TextAlignmentType.NONE
            && this.spr_u233B_ == -1
            && Double.isNaN(this.spr_u2018_)
            && Double.isNaN(this.spr_uFE3C_)
            && Double.isNaN(this.spr_u2021_)
            && Double.isNaN(this.spr_u06E9_)
            && Float.isNaN(this.spr_u2023_)
            && Float.isNaN(this.spr_u00AC_)
            && Float.isNaN(this.spr_uFEFF__u2014_)
            && this.spr_u21C6_ == TriState.NULL
            && this.spr_uFE3B_ == TriState.NULL
            && this.spr_u224C_ == TriState.NULL
            && this.spr_u232B_ == TriState.NULL
            && this.spr_u2022_.getCount() == 0
            && !this.spr_u00B6_.spr_u251F__u3028_/* $VF was: spr┟〨 */()
         ? 0
         : 1;
      sprtmz sprtmz = null;
      sprtmz sprtmzx;
      if (j != 0) {
         sprtmzx = sprtmz = new sprtmz();
      } else {
         if (this.spr_u232E_) {
            sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1).spr_u25A1__u253B_/* $VF was: spr□┻ */("defRPr", s1);
         }

         sprtmzx = sprtmz;
      }

      if (sprtmzx != null) {
         sprtmz.spr_u2339_ = this.spr_u00A9_;
         sprtmz.spr_u2022_ = this.spr_u2328_;
         sprtmz.spr_u00B6_ = this.spr_u2339_;
         sprtmz.spr_u201D_ = this.spr_u21A1_;
         sprtmz.spr_u21A0_ = this.spr_u2042_;
         sprtmz.spr_u2122_ = (char)(this.spr_u2243_ == -1 ? 8226 : this.spr_u2243_);
         sprtmz.spr_u2326_ = this.spr_uFE34_;
         sprtmz.spr_u2031_ = this.spr_u233A_;
         sprtmz.spr_u00A9_ = this.spr_u21A0_;
         sprtmz.spr_u2042_ = this.spr_u232D_;
         sprtmz.spr_u2023_ = this.spr_u2020_;
         sprtmz.spr_u2327_ = this.spr_u203C_;
         sprtmz.spr_u252F__u2591_/* $VF was: spr┯░ */(this.spr_u233B_);
         sprtmz.spr_uFE34_ = this.spr_u2018_;
         sprtmz.spr_u232D_ = this.spr_uFE3C_;
         sprtmz.spr_u2019_ = this.spr_u2021_;
         sprtmz.spr_u00AC_ = this.spr_u06E9_;
         sprtmz.spr_u2021_ = this.spr_u2023_;
         sprtmz.spr_u2026_ = this.spr_u00AC_;
         sprtmz.spr_u00AE_ = this.spr_uFEFF__u2014_;
         sprtmz.spr_u2018_ = this.spr_u21C6_;
         sprtmz.spr_u203B_ = this.spr_uFE3B_;
         sprtmz.spr_u2013_ = this.spr_u224C_;
         sprtmz.spr_u224C_ = this.spr_u232B_;

         label57: {
            try {
               sprtmz.spr_u233B_.spr_u2519__u3004_/* $VF was: spr┙〄 */(this.spr_u2022_);
            } catch (DocumentEditException documenteditexception) {
               sprtmzx = sprtmz;
               documenteditexception.printStackTrace();
               break label57;
            }

            sprtmzx = sprtmz;
         }

         sprtmzx.spr_u201C_ = this.spr_u00B6_;
         sprtmz.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1));
      }
   }

   public void setSpaceAfter(float f) {
      if (this.spr_u2023_ != f) {
         this.spr_u2023_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public TabStopCollection getTabStopsList() {
      return this.spr_u2022_;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) throws DocumentEditException {
      if (sprhfr == null) {
         try {
            this.spr_u2042_ = new ColorFormat(null);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      } else {
         String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
         this.spr_u233B_ = (short)sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("lvl", "", -1);
         this.spr_uFEFF__u2014_ = this.spr_u21A1__u2591_/* $VF was: spr↡░ */(sprhfr, 0);
         this.spr_u00AC_ = this.spr_u21A1__u2591_/* $VF was: spr↡░ */(sprhfr, 1);
         this.spr_u2023_ = this.spr_u21A1__u2591_/* $VF was: spr↡░ */(sprhfr, 2);
         sprhfr sprhfrx;
         sprhfr sprhfrxx;
         if ((sprhfrx = sprhfr.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u00A7_, s)) == null) {
            sprhfrxx = sprhfr;
            this.spr_u21A1_ = TriState.NULL;
         } else if ("buClrTx".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            this.spr_u21A1_ = TriState.FALSE;
            sprhfrxx = sprhfr;
         } else {
            label140: {
               this.spr_u21A1_ = TriState.TRUE;

               try {
                  this.spr_u2042_ = ColorFormat.spr_u2515__u2557_/* $VF was: spr┕╗ */(sprhfrx, null);
               } catch (Exception exception1) {
                  sprhfrxx = sprhfr;
                  exception1.printStackTrace();
                  break label140;
               }

               sprhfrxx = sprhfr;
            }
         }

         sprhfrxx = sprhfrx = sprhfrxx.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u2026_, s);
         this.spr_u2339_ = null;
         if (sprhfrxx == null) {
            sprhfrxx = sprhfr;
            this.spr_u2328_ = TriState.NULL;
         } else {
            if (!"buFont".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
               this.spr_u2328_ = TriState.FALSE;
            } else {
               this.spr_u2328_ = TriState.TRUE;
               sprnkz ax;
               if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprhfrx, sprnkz.class)) != null) {
                  this.spr_u2339_ = ax.spr_u2022__u250D_/* $VF was: spr•┍ */();
               } else {
                  sprnkz sprnkzx = new sprnkz(
                     sprhfrx.spr_u258D__u250F_/* $VF was: spr▍┏ */(),
                     sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */(),
                     sprhfrx.spr_u25A0__u250E_/* $VF was: spr■┎ */(),
                     sprhfrx.spr_u25D0__u253A_/* $VF was: spr◐┺ */()
                  );
                  Iterator axx;
                  Iterator iterator2 = axx = sprhfrx.spr_u2042_/* $VF was: spr⁂ */().iterator();

                  while (iterator2.hasNext()) {
                     sprsuga axxx = (sprsuga)axx.next();
                     iterator2 = axx;
                     sprnkzx.spr_u252E__u253B_/* $VF was: spr┮┻ */(axxx.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), axxx.spr_u25A0__u250E_/* $VF was: spr■┎ */(), axxx.spr_u2540_/* $VF was: spr╀ */());
                  }

                  sprnkzx.spr_u2515__u253B_/* $VF was: spr┕┻ */();
                  this.spr_u2339_ = sprnkzx.spr_u2022__u250D_/* $VF was: spr•┍ */();
               }
            }

            sprhfrxx = sprhfr;
         }

         TextParagraphProperties textparagraphproperties1;
         if ((sprhfrx = sprhfrxx.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u2013_, s)) == null) {
            textparagraphproperties1 = this;
            this.spr_u232D_ = Float.NaN;
         } else if ("buSzPct".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            textparagraphproperties1 = this;
            this.spr_u232D_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("val", "", 100.0F);
         } else if ("buSzPts".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            this.spr_u232D_ = -sprhfrx.spr_u2588__u253B_/* $VF was: spr█┻ */("val", "", 10.0F);
            textparagraphproperties1 = this;
         } else {
            this.spr_u232D_ = 100.0F;
            textparagraphproperties1 = this;
         }

         textparagraphproperties1.spr_u2243_ = -1;
         if ((sprhfrx = sprhfr.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u2046_, s)) == null) {
            sprhfrxx = sprhfr;
            this.spr_u00A9_ = TextBulletType.UN_DEFINED;
         } else if ("buNone".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            sprhfrxx = sprhfr;
            this.spr_u00A9_ = TextBulletType.NONE;
         } else if ("buChar".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            sprhfrxx = sprhfr;
            this.spr_u00A9_ = TextBulletType.SYMBOL;
            this.spr_u2243_ = (short)sprhfrx.spr_u258B__u253B_/* $VF was: spr▋┻ */("char", "").charAt(0);
         } else if ("buAutoNum".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            this.spr_u00A9_ = TextBulletType.NUMBERED;
            this.spr_uFE34_ = NumberedBulletStyle.getNumberedBulletStyleFromValue(sprhfrx.spr_u2102__u253B_/* $VF was: sprℂ┻ */(spr_u2019_, "type", "", "alphaLcPeriod"));
            if (sprhfrx.spr_uFEFF__u2014__u253C_/* $VF was: spr﻿—┼ */("type", "")) {
               this.spr_u224B_ = true;
            }

            this.spr_u233A_ = (short)sprhfrx.spr_u251F__u253B_/* $VF was: spr┟┻ */("startAt", "", -1);
            sprhfrxx = sprhfr;
         } else {
            if ("buBlip".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
               this.spr_u00A9_ = TextBulletType.PICTURE;
               sprhfr sprhfrxxx = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("blip", s);
               this.spr_u21A0_ = new PictureShape(sprhfrxxx, this.spr_u222E_);
            }

            sprhfrxx = sprhfr;
         }

         sprhfr sprhfrxxx;
         if ((sprhfrxxx = sprhfrxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("tabLst", s)) != null) {
            this.spr_u2022_.clear();
            Iterator iterator1 = sprhfrxxx.iterator();

            while (iterator1.hasNext()) {
               sprhfr sprhfrxxxx;
               if ((sprhfrxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator1.next(), sprhfr.class)) != null
                  && "tab".equals(sprhfrxxxx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  this.spr_u2022_
                     .append(
                        new TabStop(
                           sprhfrxxxx.spr_u2023__u253B_/* $VF was: spr‣┻ */("pos", "", 0.0),
                           TabAlignmentType.getTabAlignmentTypeFromValue(sprhfrxxxx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2327_, "algn", "", 0))
                        )
                     );
               }
            }
         }

         label107: {
            if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("defRPr", s)) != null) {
               if (sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("solidFill", s) == null) {
                  this.spr_u2030_ = TriState.NULL;
                  sprhfrxx = sprhfrx;
                  break label107;
               }

               this.spr_u2030_ = TriState.TRUE;
            }

            sprhfrxx = sprhfrx;
         }

         if (sprhfrxx != null) {
            ParagraphCollection.spr_u215E__u3004_/* $VF was: spr⅞〄 */(sprhfrx, this.spr_u00B6_);
         }

         String s1;
         TextParagraphProperties textparagraphproperties2;
         if ((s1 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("algn", "", null)) == null) {
            textparagraphproperties2 = this;
            this.spr_u203C_ = TextAlignmentType.NONE;
         } else {
            switch (spr_u201C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s1)) {
               case 0:
                  textparagraphproperties2 = this;


                  this.spr_u203C_ = TextAlignmentType.CENTER;
                  break;
               case 1:
               default:
                  textparagraphproperties2 = this;
                  this.spr_u203C_ = TextAlignmentType.LEFT;
                  break;
               case 2:
                  textparagraphproperties2 = this;
                  this.spr_u203C_ = TextAlignmentType.RIGHT;
                  break;
               case 3:
                  textparagraphproperties2 = this;
                  this.spr_u203C_ = TextAlignmentType.JUSTIFY;
                  break;
               case 4:
                  textparagraphproperties2 = this;
                  this.spr_u203C_ = TextAlignmentType.DISTRIBUTED;
            }
         }

         textparagraphproperties2.spr_u2018_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("marL", "", Double.NaN);
         this.spr_uFE3C_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("marR", "", Double.NaN);
         this.spr_u2021_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("indent", "", Double.NaN);
         this.spr_u06E9_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("defTabSz", "", Double.NaN);
         this.spr_u2020_ = FontAlignmentType.getFontAlignmentTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2122_, "fontAlgn", "", FontAlignmentType.NONE.getValue()));
         this.spr_u232B_ = sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("rtl", "");
         this.spr_u21C6_ = sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("eaLnBrk", "");
         this.spr_u224C_ = sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("latinLnBrk", "");
         this.spr_uFE3B_ = sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("hangingPunct", "");
      }
   }

   public void setLatinLineBreak(TriState tristate) {
      if (this.spr_u224C_ != tristate) {
         this.spr_u224C_ = tristate;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void setNumberedBulletStyle(NumberedBulletStyle numberedbulletstyle) {
      if (this.spr_uFE34_ != numberedbulletstyle) {
         this.spr_uFE34_ = numberedbulletstyle;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public TextParagraphProperties(sprozy sprozy, sprtxba sprtxba) throws DocumentEditException {
      this.spr_u2328_ = TriState.FALSE;
      this.spr_u21A1_ = TriState.FALSE;
      this.spr_uFE34_ = NumberedBulletStyle.BULLET_ALPHA_LC_PERIOD;
      this.spr_u203C_ = TextAlignmentType.LEFT;
      this.spr_u2022_ = new TabStopCollection();
      this.spr_u2020_ = FontAlignmentType.AUTO;
      this.spr_u222E_ = null;
      this.spr_u00B6_ = null;
      this.spr_u232E_ = false;
      this.spr_u2030_ = TriState.TRUE;

      TextParagraphProperties textparagraphproperties1;
      label278: {
         try {
            this.spr_u2042_ = new ColorFormat(this);
         } catch (Exception exception3) {
            textparagraphproperties1 = this;
            exception3.printStackTrace();
            break label278;
         }

         textparagraphproperties1 = this;
      }

      textparagraphproperties1.spr_u21A0_ = new PictureShape(this);

      label273: {
         try {
            this.spr_u00B6_ = new PortionFormatEx();
         } catch (Exception exception2) {
            textparagraphproperties1 = this;
            exception2.printStackTrace();
            break label273;
         }

         textparagraphproperties1 = this;
      }

      textparagraphproperties1.spr_u00B6_.spr_u2554__u253A_/* $VF was: spr╔┺ */(this);
      this.spr_u2022_ = new TabStopCollection();
      sprozy sprozyx = sprozy;
      sprtiy a = sprozy.spr_u201D_;
      int i = (sprozy.spr_u201D_.spr_u2019_ & 65535 & 1) == 1 ? 1 : 0;
      sprtiy sprtiyx;
      if ((a.spr_u2030_ & 4294967295L & 256L) != 0L && a.spr_u2020_ != -1) {
         sprtiyx = a;
         this.spr_u2018_ = a.spr_u2020_ / 8.0F;
      } else {
         this.spr_u2018_ = Double.NaN;
         sprtiyx = a;
      }

      if ((sprtiyx.spr_u2030_ & 4294967295L & 1024L) != 0L && a.spr_u2023_ != -1) {
         textparagraphproperties1 = this;
         this.spr_u2021_ = a.spr_u2023_ / 8.0F;
      } else {
         textparagraphproperties1 = this;
         this.spr_u2021_ = Double.NaN;
      }

      if (textparagraphproperties1.spr_u2018_ == this.spr_u2021_) {
         this.spr_u2021_ = Double.NaN;
      }

      if (!Double.isNaN(this.spr_u2018_ + this.spr_u2021_)) {
         this.spr_u2021_ = this.spr_u2021_ - this.spr_u2018_;
      }

      sprtiy sprtiyxx;
      if ((a.spr_u2030_ & 4294967295L & 2048L) != 0L && a.spr_uFE3B_ != -1 && a.spr_uFE3B_ < 5) {
         sprtiyxx = a;
         this.spr_u203C_ = TextAlignmentType.getTextAlignmentTypeFromValue(a.spr_uFE3B_);
      } else {
         this.spr_u203C_ = TextAlignmentType.NONE;
         sprtiyxx = a;
      }

      sprtiy sprtiyxxx;
      if ((sprtiyxx.spr_u2030_ & 4294967295L & 8192L) != 0L && a.spr_u201C_ != -1) {
         this.spr_u00AC_ = a.spr_u201C_ < 0 ? a.spr_u201C_ / 8.0F : a.spr_u201C_;
         sprtiyxxx = a;
      } else {
         this.spr_u00AC_ = Float.NaN;
         sprtiyxxx = a;
      }

      sprtiy sprtiyxxxx;
      if ((sprtiyxxx.spr_u2030_ & 4294967295L & 4096L) != 0L && a.spr_u00AE_ != -1) {
         this.spr_uFEFF__u2014_ = a.spr_u00AE_ < 0 ? a.spr_u00AE_ / 8.0F : a.spr_u00AE_;
         sprtiyxxxx = a;
      } else {
         this.spr_uFEFF__u2014_ = Float.NaN;
         sprtiyxxxx = a;
      }

      if ((sprtiyxxxx.spr_u2030_ & 4294967295L & 16384L) != 0L && a.spr_uFEFF__u2014_ != -1) {
         this.spr_u2023_ = a.spr_uFEFF__u2014_ < 0 ? a.spr_uFEFF__u2014_ / 8.0F : a.spr_uFEFF__u2014_;
      }

      this.spr_u2023_ = Float.NaN;
      sprtiy sprtiyxxxxx;
      if ((a.spr_u2030_ & 4294967295L & 128L) != 0L && a.spr_u203C_ != -1) {
         sprtiyxxxxx = a;
         this.spr_u2243_ = a.spr_u203C_;
      } else {
         this.spr_u2243_ = -1;
         sprtiyxxxxx = a;
      }

      if ((sprtiyxxxxx.spr_u2030_ & 4294967295L & 32L) != 0L && !a.spr_u00A7_) {
         label230: {
            try {
               this.spr_u2042_.spr_u2503__u2557_/* $VF was: spr┃╗ */((int)a.spr_u00A9_, 255);
            } catch (Exception exception1) {
               textparagraphproperties1 = this;
               exception1.printStackTrace();
               break label230;
            }

            textparagraphproperties1 = this;
         }

         if (textparagraphproperties1.spr_u2042_.getColorType() == ColorType.SCHEME) {
            this.spr_u21A1_ = TriState.TRUE;
         }
      }

      if ((a.spr_u2030_ & 4294967295L & 16L) != 0L && a.spr_u2031_ >= 0 && a.spr_u2031_ < sprtxba.spr_u00A7_.length) {
         this.spr_u2339_ = sprtxba.spr_u00A7_[a.spr_u2031_];
         this.spr_u2328_ = TriState.TRUE;
      }

      sprtiy sprtiyxxxxxx;
      if ((a.spr_u2030_ & 4294967295L & 64L) != 0L && a.spr_u2013_ != -1) {
         sprtiyxxxxxx = a;
         this.spr_u232D_ = a.spr_u2013_;
      } else {
         this.spr_u232D_ = Float.NaN;
         sprtiyxxxxxx = a;
      }

      if (sprtiyxxxxxx.spr_u2021_ >= 0) {
         this.spr_u21C6_ = a.spr_u2021_ > 0 ? TriState.TRUE : TriState.FALSE;
      }

      if (a.spr_u00AC_ >= 0) {
         this.spr_uFE3B_ = a.spr_u00AC_ > 0 ? TriState.TRUE : TriState.FALSE;
      }

      sprtiy sprtiyxxxxxxx;
      if ((a.spr_u2030_ & 4294967295L & 1048576L) != 0L && a.spr_u201D_ != -1) {
         sprtiyxxxxxxx = a;
         this.spr_u06E9_ = a.spr_u201D_ / 8.0F;
      } else {
         this.spr_u06E9_ = Double.NaN;
         sprtiyxxxxxxx = a;
      }

      if ((sprtiyxxxxxxx.spr_u2030_ & 4294967295L & 2097152L) != 0L && a.spr_u2046_ != -1) {
      }

      if (a.spr_u203B_ != -1) {
         this.spr_u233A_ = a.spr_u203B_;
      }

      if (a.spr_uFE3C_ != -1) {
         this.spr_uFE34_ = spronca.spr_u257A__u2154_/* $VF was: spr╺⅔ */(NumberedBulletStyle.getNumberedBulletStyleFromValue(a.spr_uFE3C_));
         this.spr_u224B_ = true;
      }

      label208: {
         if (i != 0) {
            if (a.spr_u2026_ >= 0) {
               this.spr_u21A0_.setEmbedImage((sprrar)sprtxba.spr_u203C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(Integer.valueOf(a.spr_u2026_)));
               sprozyx = sprozy;
               this.spr_u00A9_ = TextBulletType.PICTURE;
               break label208;
            }

            this.spr_u00A9_ = this.spr_u233A_ > 0 ? TextBulletType.NUMBERED : TextBulletType.SYMBOL;
         }

         sprozyx = sprozy;
      }

      sprmfz sprmfz = sprozyx.spr_u2031_;
      PortionFormatEx portionformatex = this.getDefaultTextRangeProperties();
      if ((sprmfz.spr_u00B6_ & 4294967295L & 65536L) != 0L && sprmfz.spr_u2022_ != -1 && sprmfz.spr_u2022_ < sprtxba.spr_u00A7_.length && sprmfz.spr_u2022_ >= 0) {
         portionformatex.spr_u2031_ = sprtxba.spr_u00A7_[sprmfz.spr_u2022_];
      }

      if ((sprmfz.spr_u00B6_ & 4294967295L & 131072L) != 0L && sprmfz.spr_u203C_ != -1) {
         portionformatex.spr_u201C_ = sprmfz.spr_u203C_;
      }

      label199: {
         label198:
         if ((sprmfz.spr_u00B6_ & 4294967295L & 262144L) != 0L && !sprmfz.spr_u2031_) {
            portionformatex.getFill().setFillType(FillFormatType.SOLID);

            try {
               int j = (int)sprmfz.spr_u2018_;
               portionformatex.getFill().spr_u203C_.spr_u2503__u2557_/* $VF was: spr┃╗ */(j, 255);
            } catch (Exception exception) {
               exception.printStackTrace();
               break label198;
            }

            sprmfz = sprmfz;
            break label199;
         }

         sprmfz = sprmfz;
      }

      if ((sprmfz.spr_u00B6_ & 4294967295L & 524288L) != 0L && sprmfz.spr_u00AE_ != -101) {
         portionformatex.spr_u2046_ = sprmfz.spr_u00AE_;
      }

      if ((sprmfz.spr_u00B6_ & 4294967295L & 2097152L) != 0L && sprmfz.spr_u201D_ != -1 && sprmfz.spr_u201D_ >= 0 && sprmfz.spr_u201D_ < sprtxba.spr_u00A7_.length) {
         portionformatex.spr_u2030_ = sprtxba.spr_u00A7_[sprmfz.spr_u201D_];
      }

      if ((sprmfz.spr_u00B6_ & 4294967295L & 4194304L) != 0L && sprmfz.spr_u201C_ != -1) {
      }

      if ((sprmfz.spr_u00B6_ & 4294967295L & 8388608L) != 0L && sprmfz.spr_u2026_ != -1 && sprmfz.spr_u2026_ < sprtxba.spr_u00A7_.length && sprmfz.spr_u2026_ >= 0) {
         portionformatex.spr_u2023_ = sprtxba.spr_u00A7_[sprmfz.spr_u2026_];
      }

      if ((sprmfz.spr_u2020_ & 65535) != 0) {
         if ((sprmfz.spr_u2020_ & 65535 & 1) == 1) {
            portionformatex.isBold(TriState.TRUE);
         }

         if ((sprmfz.spr_u2020_ & 65535 & 2) == 2) {
            portionformatex.isItalic(TriState.TRUE);
         }
      }
   }

   public void setBulletChar(char i) {
      if (this.spr_u2243_ != (short)i) {
         this.spr_u2243_ = (short)i;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void setHangingPunctuation(TriState tristate) {
      if (this.spr_uFE3B_ != tristate) {
         this.spr_uFE3B_ = tristate;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void setFontAlignment(FontAlignmentType fontalignmenttype) {
      if (this.spr_u2020_ != fontalignmenttype) {
         this.spr_u2020_ = fontalignmenttype;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public float spr_u2546__u3027_/* $VF was: spr╆〧 */() {
      return this.spr_uFEFF__u2014_;
   }

   public void setBulletSize(float f) {
      if (this.spr_u232D_ != f) {
         this.spr_u232D_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void setEastAsianLineBreak(TriState tristate) {
      if (this.spr_u21C6_ != tristate) {
         this.spr_u21C6_ = tristate;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public float getLeftMargin() {
      return (float)this.spr_u2018_;
   }

   public void setSpaceBefore(float f) {
      if (this.spr_u00AC_ != f) {
         this.spr_u00AC_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void setDefaultTabSize(float f) {
      if (this.spr_u06E9_ != f) {
         this.spr_u06E9_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void setBulletFont(TextFont textfont) {
      this.spr_u2339_ = textfont;
      this.spr_u2328_ = TriState.TRUE;
      this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
   }

   public void setRightToLeft(TriState tristate) {
      if (this.spr_u232B_ != tristate) {
         this.spr_u232B_ = tristate;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }
}
