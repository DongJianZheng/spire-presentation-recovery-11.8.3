package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.FontAlignmentType;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.KnownColors;
import com.spire.presentation.NumberedBulletStyle;
import com.spire.presentation.PictureShape;
import com.spire.presentation.PortionFormatEx;
import com.spire.presentation.Presentation;
import com.spire.presentation.TabAlignmentType;
import com.spire.presentation.TabStop;
import com.spire.presentation.TextAlignmentType;
import com.spire.presentation.TextBulletType;
import com.spire.presentation.TextFont;
import com.spire.presentation.TriState;
import com.spire.presentation.collections.ParagraphCollection;
import com.spire.presentation.collections.TabStopCollection;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.ColorType;
import com.spire.presentation.drawing.FillFormatType;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprdmca implements ISlideComponent {
   public PortionFormatEx spr_u06E9_;
   public static String[] spr_u233A_;
   public short spr_u222C_;
   public ColorFormat spr_u2326_;
   public PictureShape spr_u2243_;
   public double spr_u2327_;
   public static String[] spr_u232B_;
   public static String[] spr_u2339_;
   public short spr_u21A0_;
   public TriState spr_u233B_;
   private static final sprusca spr_u224C_;
   public static String[] spr_u232D_;
   public static sprvqz spr_u222E_;
   public sprgpca spr_u232C_;
   public TriState spr_u224B_;
   public double spr_uFE34_;
   public boolean spr_u2042_;
   public static sprvqz spr_u2030_;
   public TextBulletType spr_uFE3C_;
   public FontAlignmentType spr_u2023_;
   public float spr_u2013_;
   public short spr_uFEFF__u2014_;
   public static final float spr_u00AC_ = 72.0F;
   public TriState spr_uFE3B_;
   public static String[] spr_u203B_;
   public static String[] spr_u00A7_;
   public static sprvqz spr_u2046_;
   public static String[] spr_u2122_;
   public double spr_u2021_;
   public TextFont spr_u2022_;
   public double spr_u00AE_;
   public TriState spr_u00A9_;
   public ISlideComponent spr_u2019_;
   public TextAlignmentType spr_u00B6_;
   public TriState spr_u201C_;
   public TriState spr_u2018_;
   public NumberedBulletStyle spr_u2020_;
   public TabStopCollection spr_u2026_ ;
   public float spr_u203C_;
   public float spr_u201D_;
   public float spr_u2031_;

   public void spr_u253B__u2156_/* $VF was: spr┻⅖ */(float f) {
      if (this.spr_u2031_ != f) {
         this.spr_u2031_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void spr_u2447__u3028_/* $VF was: spr⑇〨 */() {
      if (this.spr_u232C_ != null) {
         this.spr_u257E__u2155_/* $VF was: spr╾⅕ */(this);
      }
   }

   public void spr_u2509__u2156_/* $VF was: spr┉⅖ */(FontAlignmentType fontalignmenttype) {
      if (this.spr_u2023_ != fontalignmenttype) {
         this.spr_u2023_ = fontalignmenttype;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public ColorFormat spr_u2532__u2586_/* $VF was: spr┲▆ */() {
      return this.spr_u2326_;
   }

   

   public void spr_u2327__u2156_/* $VF was: spr⌧⅖ */(float f) {
      if (this.spr_u201D_ != f) {
         this.spr_u201D_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public PictureShape spr_u257A__u3027_/* $VF was: spr╺〧 */() {
      return this.spr_u2243_;
   }

   public void spr_u201D__u2156_/* $VF was: spr”⅖ */(short i) {
      if (this.spr_uFEFF__u2014_ != i) {
         this.spr_uFEFF__u2014_ = (short)i;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void spr_u215A__u2155_/* $VF was: spr⅚⅕ */(TriState tristate) {
      if (this.spr_u00A9_ != tristate) {
         this.spr_u00A9_ = tristate;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void spr_u2581__u3028_/* $VF was: spr▁〨 */() {
      this.spr_u2447__u3028_/* $VF was: spr⑇〨 */();
   }

   public float spr_u21AE__u00A9_/* $VF was: spr↮© */() {
      return (float)this.spr_uFE34_;
   }

   public FontAlignmentType spr_u2553__u2545_/* $VF was: spr╓╅ */() {
      return this.spr_u2023_;
   }

   public void spr_u215A__u2156_/* $VF was: spr⅚⅖ */(boolean i) {
      if (i) {
         this.spr_u224B_ = TriState.TRUE;
      } else {
         this.spr_u224B_ = TriState.FALSE;
      }
   }

   public TriState spr_u3028__u2544_/* $VF was: spr〨╄ */() {
      return this.spr_u201C_;
   }

   public sprdmca spr_u253D__u2156_/* $VF was: spr┽⅖ */(sprdmca sprdmca) throws Exception {
      sprdmca sprdmcax = new sprdmca(sprdmca);

      try {
         this.spr_u3180__u2155_/* $VF was: sprㆀ⅕ */(sprdmcax);
         return sprdmcax;
      } catch (DocumentEditException documenteditexception) {
         documenteditexception.printStackTrace();
         return sprdmcax;
      }
   }

   public void spr_u2544__u3027_/* $VF was: spr╄〧 */(sprtmz sprtmz) throws Exception {
      if (sprtmz != null) {
         this.spr_uFE3C_ = sprtmz.spr_u2339_;
         this.spr_u224B_ = sprtmz.spr_u201D_;
         if (this.spr_u224B_.getValue() > 0) {
            this.spr_u2326_ = new ColorFormat(this, sprtmz.spr_u21A0_);
         }

         this.spr_u222C_ = (short)sprtmz.spr_u2122_;
         this.spr_u233B_ = sprtmz.spr_u2022_;
         this.spr_u2022_ = sprtmz.spr_u00B6_;
         this.spr_u201D_ = sprtmz.spr_u2042_;
         this.spr_u2020_ = sprtmz.spr_u2326_;
         this.spr_u21A0_ = sprtmz.spr_u2031_;
         if (sprtmz.spr_u00A9_ != null) {
            this.spr_u2243_ = new PictureShape(this, sprtmz.spr_u00A9_);
         }

         this.spr_u2023_ = sprtmz.spr_u2023_;
         this.spr_u00B6_ = sprtmz.spr_u2327_;
         this.spr_uFEFF__u2014_ = sprtmz.spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */();
         this.spr_uFE34_ = sprtmz.spr_uFE34_;
         this.spr_u00AE_ = sprtmz.spr_u232D_;
         this.spr_u2021_ = sprtmz.spr_u2019_;
         this.spr_u2327_ = sprtmz.spr_u00AC_;
         this.spr_u2013_ = sprtmz.spr_u2021_;
         this.spr_u203C_ = sprtmz.spr_u2026_;
         this.spr_u2031_ = sprtmz.spr_u00AE_;
         this.spr_uFE3B_ = sprtmz.spr_u2018_;
         this.spr_u2018_ = sprtmz.spr_u203B_;
         this.spr_u00A9_ = sprtmz.spr_u2013_;
         this.spr_u201C_ = sprtmz.spr_u224C_;
         this.spr_u2026_.spr_u2519__u3004_/* $VF was: spr┙〄 */(sprtmz.spr_u233B_);
         if (sprtmz.spr_u201C_ != null) {
            this.spr_u06E9_.spr_u2242__u2156_/* $VF was: spr≂⅖ */(sprtmz.spr_u201C_);
            return;
         }
      } else {
         this.spr_uFE3C_ = TextBulletType.UN_DEFINED;
         this.spr_u224B_ = TriState.NULL;
         this.spr_u2326_ = new ColorFormat(null);
         this.spr_u222C_ = -1;
         this.spr_u233B_ = TriState.NULL;
         this.spr_u2022_ = null;
         this.spr_u201D_ = Float.NaN;
         this.spr_u21A0_ = -1;
         this.spr_u2023_ = FontAlignmentType.NONE;
         this.spr_u00B6_ = TextAlignmentType.NONE;
         this.spr_uFE34_ = Double.NaN;
         this.spr_u00AE_ = Double.NaN;
         this.spr_u2021_ = Double.NaN;
         this.spr_u2327_ = Double.NaN;
         this.spr_u2013_ = Float.NaN;
         this.spr_u203C_ = Float.NaN;
         this.spr_u2031_ = Float.NaN;
         this.spr_uFE3B_ = TriState.NULL;
         this.spr_u2018_ = TriState.NULL;
         this.spr_u00A9_ = TriState.NULL;
         this.spr_u201C_ = TriState.NULL;
         this.spr_u2026_.clear();
      }
   }

   public void spr_u25A1__u2155_/* $VF was: spr□⅕ */(float f) {
      if (this.spr_u00AE_ != f) {
         this.spr_u00AE_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void spr_u2520__u2156_/* $VF was: spr┠⅖ */(TriState tristate) {
      if (this.spr_uFE3B_ != tristate) {
         this.spr_uFE3B_ = tristate;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public float spr_u2528__u2586_/* $VF was: spr┨▆ */() {
      return this.spr_u201D_;
   }

   public void spr_u2579__u322E__u20DE_/* $VF was: spr╹㈮⃞ */(short i) {
      if (this.spr_u21A0_ != i) {
         this.spr_u21A0_ = (short)i;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void spr_u215D__u3027_/* $VF was: spr⅝〧 */(TriState tristate) {
      this.spr_u224B_ = tristate;
      this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
   }

   public float spr_u2534__u00A9_/* $VF was: spr┴© */() {
      return (float)this.spr_u00AE_;
   }

   public float spr_u2595__u2544_/* $VF was: spr▕╄ */() {
      return (float)this.spr_u2021_;
   }

   public void spr_u246B__u2156_/* $VF was: spr⑫⅖ */(float f) {
      if (this.spr_u203C_ != f) {
         this.spr_u203C_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public TriState spr_u2515__u2545_/* $VF was: spr┕╅ */() {
      return this.spr_u00A9_;
   }

   public float spr_u2546__u3027_/* $VF was: spr╆〧 */() {
      return this.spr_u2031_;
   }

   

   public TextFont spr_u322F__u20E0__u2155_/* $VF was: spr㈯⃠⅕ */() {
      return this.spr_u2022_;
   }

   public TabStopCollection spr_u2046__u2156_/* $VF was: spr⁆⅖ */() {
      return this.spr_u2026_;
   }

   public void spr_u2447__u2156_/* $VF was: spr⑇⅖ */(char i) {
      if (this.spr_u222C_ != (short)i) {
         this.spr_u222C_ = (short)i;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u2019_ != null ? this.spr_u2019_.getPresentation() : null;
   }

   public void spr_u322E__u20DE__u2156_/* $VF was: spr㈮⃞⅖ */(NumberedBulletStyle numberedbulletstyle) {
      if (this.spr_u2020_ != numberedbulletstyle) {
         this.spr_u2020_ = numberedbulletstyle;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void spr_u25A9__u2156_/* $VF was: spr▩⅖ */(sprdmca sprdmca) throws DocumentEditException {
      this.spr_u00B6_ = sprdmca.spr_u00B6_;
      this.spr_u224B_ = sprdmca.spr_u224B_;
      this.spr_u233B_ = sprdmca.spr_u233B_;
      this.spr_u222C_ = sprdmca.spr_u222C_;
      this.spr_u2326_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(sprdmca.spr_u2326_);
      this.spr_u2022_ = sprdmca.spr_u2022_;
      this.spr_u201D_ = sprdmca.spr_u201D_;
      this.spr_u2243_ = new PictureShape(this, sprdmca.spr_u2243_);
      this.spr_uFE3C_ = sprdmca.spr_uFE3C_;
      this.spr_u06E9_.spr_u2242__u2156_/* $VF was: spr≂⅖ */(sprdmca.spr_u06E9_);
      this.spr_u2327_ = sprdmca.spr_u2327_;
      this.spr_uFEFF__u2014_ = sprdmca.spr_uFEFF__u2014_;
      this.spr_uFE3B_ = sprdmca.spr_uFE3B_;
      this.spr_u2023_ = sprdmca.spr_u2023_;
      this.spr_u2018_ = sprdmca.spr_u2018_;
      this.spr_u2021_ = sprdmca.spr_u2021_;
      this.spr_u00A9_ = sprdmca.spr_u00A9_;
      this.spr_u2031_ = sprdmca.spr_u2031_;
      this.spr_u2013_ = sprdmca.spr_u2013_;
      this.spr_uFE34_ = sprdmca.spr_uFE34_;
      this.spr_u00AE_ = sprdmca.spr_u00AE_;
      this.spr_u21A0_ = sprdmca.spr_u21A0_;
      this.spr_u2020_ = sprdmca.spr_u2020_;
      this.spr_u201C_ = sprdmca.spr_u201C_;
      this.spr_u2026_.spr_u2519__u3004_/* $VF was: spr┙〄 */(sprdmca.spr_u2026_);
      this.spr_u203C_ = sprdmca.spr_u203C_;
   }

   public TriState spr_u258D__u2545_/* $VF was: spr▍╅ */() {
      return this.spr_u2018_;
   }

   public ColorFormat spr_u257B__u3027_/* $VF was: spr╻〧 */() {
      return this.spr_u2326_;
   }

   @Override
   public ActiveSlide getSlide() throws Exception {
      return this.spr_u2019_ != null ? this.spr_u2019_.getSlide() : null;
   }

   public void spr_u257D__u2155_/* $VF was: spr╽⅕ */(TextBulletType textbullettype) {
      if (this.spr_uFE3C_ != textbullettype) {
         this.spr_uFE3C_ = textbullettype;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public TriState spr_u250B__u3028_/* $VF was: spr┋〨 */() {
      return this.spr_u224B_;
   }

   public void spr_u215B__u2155_/* $VF was: spr⅛⅕ */(float f) {
      if (this.spr_u2327_ != f) {
         this.spr_u2327_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public PortionFormatEx spr_u215D__u2156_/* $VF was: spr⅝⅖ */() {
      return this.spr_u06E9_;
   }

   public TextAlignmentType spr_u2526__u00AC_/* $VF was: spr┦¬ */() {
      return this.spr_u00B6_;
   }

   public void spr_u25A0__u3028_/* $VF was: spr■〨 */(sprhfr sprhfr, String s, String s1, boolean i) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      int j = !i
            && this.spr_uFE3C_ == TextBulletType.UN_DEFINED
            && this.spr_u224B_ == TriState.NULL
            && this.spr_u2326_.spr_u2522__u2547_/* $VF was: spr┢╇ */() == sprgfr.spr_u2018_
            && this.spr_u222C_ == -1
            && this.spr_u233B_ == TriState.NULL
            && this.spr_u2022_ == null
            && Float.isNaN(this.spr_u201D_)
            && this.spr_u21A0_ == -1
            && this.spr_u2023_ == FontAlignmentType.NONE
            && this.spr_u00B6_ == TextAlignmentType.NONE
            && this.spr_uFEFF__u2014_ == -1
            && Double.isNaN(this.spr_uFE34_)
            && Double.isNaN(this.spr_u00AE_)
            && Double.isNaN(this.spr_u2021_)
            && Double.isNaN(this.spr_u2327_)
            && Float.isNaN(this.spr_u2013_)
            && Float.isNaN(this.spr_u203C_)
            && Float.isNaN(this.spr_u2031_)
            && this.spr_uFE3B_ == TriState.NULL
            && this.spr_u2018_ == TriState.NULL
            && this.spr_u00A9_ == TriState.NULL
            && this.spr_u201C_ == TriState.NULL
            && this.spr_u2026_.getCount() == 0
            && !this.spr_u06E9_.spr_u251F__u3028_/* $VF was: spr┟〨 */()
         ? 0
         : 1;
      sprtmz sprtmz = null;
      sprtmz sprtmzx;
      if (j != 0) {
         sprtmzx = sprtmz = new sprtmz();
      } else {
         if (this.spr_u2042_) {
            sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1).spr_u25A1__u253B_/* $VF was: spr□┻ */("defRPr", s1);
         }

         sprtmzx = sprtmz;
      }

      if (sprtmzx != null) {
         sprtmz.spr_u2339_ = this.spr_uFE3C_;
         sprtmz.spr_u2022_ = this.spr_u233B_;
         sprtmz.spr_u00B6_ = this.spr_u2022_;
         sprtmz.spr_u201D_ = this.spr_u224B_;
         sprtmz.spr_u21A0_ = this.spr_u2326_;
         sprtmz.spr_u2122_ = (char)(this.spr_u222C_ == -1 ? 8226 : this.spr_u222C_);
         sprtmz.spr_u2326_ = this.spr_u2020_;
         sprtmz.spr_u2031_ = this.spr_u21A0_;
         sprtmz.spr_u00A9_ = this.spr_u2243_;
         sprtmz.spr_u2042_ = this.spr_u201D_;
         sprtmz.spr_u2023_ = this.spr_u2023_;
         sprtmz.spr_u2327_ = this.spr_u00B6_;
         sprtmz.spr_u252F__u2591_/* $VF was: spr┯░ */(this.spr_uFEFF__u2014_);
         sprtmz.spr_uFE34_ = this.spr_uFE34_;
         sprtmz.spr_u232D_ = this.spr_u00AE_;
         sprtmz.spr_u2019_ = this.spr_u2021_;
         sprtmz.spr_u00AC_ = this.spr_u2327_;
         sprtmz.spr_u2021_ = this.spr_u2013_;
         sprtmz.spr_u2026_ = this.spr_u203C_;
         sprtmz.spr_u00AE_ = this.spr_u2031_;
         sprtmz.spr_u2018_ = this.spr_uFE3B_;
         sprtmz.spr_u203B_ = this.spr_u2018_;
         sprtmz.spr_u2013_ = this.spr_u00A9_;
         sprtmz.spr_u224C_ = this.spr_u201C_;

         label57: {
            try {
               sprtmz.spr_u233B_.spr_u2519__u3004_/* $VF was: spr┙〄 */(this.spr_u2026_);
            } catch (DocumentEditException documenteditexception) {
               sprtmzx = sprtmz;
               documenteditexception.printStackTrace();
               break label57;
            }

            sprtmzx = sprtmz;
         }

         sprtmzx.spr_u201C_ = this.spr_u06E9_;
         sprtmz.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1));
      }
   }

   public float spr_u322F__u20E0__u00AC_/* $VF was: spr㈯⃠¬ */() {
      return this.spr_u2013_;
   }

   public void spr_u222B__u3028_/* $VF was: spr∫〨 */(float f) {
      if (this.spr_u2031_ != f) {
         this.spr_u2031_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public boolean spr_uFEFF__u2014__u2156_/* $VF was: spr﻿—⅖ */(sprdmca sprdmca) {
      return this.spr_uFEFF__u2014_ == sprdmca.spr_uFEFF__u2014_
         && this.spr_uFE3C_ == sprdmca.spr_uFE3C_
         && this.spr_u233B_ == sprdmca.spr_u233B_
         && this.spr_u224B_ == sprdmca.spr_u224B_
         && this.spr_u222C_ == sprdmca.spr_u222C_
         && this.spr_u2022_ == sprdmca.spr_u2022_
         && spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(this.spr_u201D_, sprdmca.spr_u201D_)
         && this.spr_u2326_ == sprdmca.spr_u2326_
         && this.spr_u21A0_ == sprdmca.spr_u21A0_
         && this.spr_u2020_ == sprdmca.spr_u2020_
         && this.spr_u00B6_ == sprdmca.spr_u00B6_
         && spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(this.spr_u2031_, sprdmca.spr_u2031_)
         && spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(this.spr_u203C_, sprdmca.spr_u203C_)
         && spraqaa.spr_u252E__u25A5_/* $VF was: spr┮▥ */(this.spr_u2013_, sprdmca.spr_u2013_)
         && this.spr_uFE3B_ == sprdmca.spr_uFE3B_
         && this.spr_u201C_ == sprdmca.spr_u201C_
         && this.spr_u00A9_ == sprdmca.spr_u00A9_
         && this.spr_u2018_ == sprdmca.spr_u2018_
         && spraqaa.spr_u2521__u25A5_/* $VF was: spr┡▥ */(this.spr_uFE34_, sprdmca.spr_uFE34_)
         && spraqaa.spr_u2521__u25A5_/* $VF was: spr┡▥ */(this.spr_u00AE_, sprdmca.spr_u00AE_)
         && spraqaa.spr_u2521__u25A5_/* $VF was: spr┡▥ */(this.spr_u2021_, sprdmca.spr_u2021_)
         && this.spr_u2023_ == sprdmca.spr_u2023_
         && spraqaa.spr_u2521__u25A5_/* $VF was: spr┡▥ */(this.spr_u2327_, sprdmca.spr_u2327_)
         && this.spr_u2026_.equals(sprdmca.spr_u2026_)
         && this.spr_u06E9_.spr_u25A2__u2155_/* $VF was: spr▢⅕ */(sprdmca.spr_u06E9_);
   }

   public TextBulletType spr_u2518__u2156_/* $VF was: spr┘⅖ */() {
      return this.spr_uFE3C_;
   }

   public boolean spr_u251C__u2156_/* $VF was: spr├⅖ */() {
      return this.spr_u224B_ == TriState.TRUE;
   }

   public float spr_u2508__u00AC_/* $VF was: spr┈¬ */() {
      return this.spr_u203C_;
   }

   public void spr_u2593__u2156_/* $VF was: spr▓⅖ */(float f) {
      if (this.spr_u2021_ != f) {
         this.spr_u2021_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void spr_u3180__u2155_/* $VF was: sprㆀ⅕ */(sprdmca sprdmca) throws DocumentEditException {
      if (this.spr_uFE3C_ != TextBulletType.UN_DEFINED) {
         sprdmca.spr_uFE3C_ = this.spr_uFE3C_;
      }

      if (this.spr_u233B_ != TriState.NULL) {
         sprdmca.spr_u233B_ = this.spr_u233B_;
      }

      if (this.spr_u224B_ != TriState.NULL) {
         sprdmca.spr_u224B_ = this.spr_u224B_;
      }

      if (this.spr_u222C_ != -1) {
         sprdmca.spr_u222C_ = this.spr_u222C_;
      }

      if (this.spr_u2022_ != null) {
         sprdmca.spr_u2022_ = this.spr_u2022_;
      }

      if (!Float.isNaN(this.spr_u201D_)) {
         sprdmca.spr_u201D_ = this.spr_u201D_;
      }

      if (this.spr_u2326_.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
         sprdmca.spr_u2326_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(this.spr_u2326_);
      }

      if (this.spr_u21A0_ != -1) {
         sprdmca.spr_u21A0_ = this.spr_u21A0_;
      }

      if (this.spr_u2020_ != NumberedBulletStyle.NONE) {
         sprdmca.spr_u2020_ = this.spr_u2020_;
      }

      if (this.spr_u00B6_ != TextAlignmentType.NONE) {
         sprdmca.spr_u00B6_ = this.spr_u00B6_;
      }

      if (!Float.isNaN(this.spr_u2031_)) {
         sprdmca.spr_u2031_ = this.spr_u2031_;
      }

      if (!Float.isNaN(this.spr_u203C_)) {
         sprdmca.spr_u203C_ = this.spr_u203C_;
      }

      if (!Float.isNaN(this.spr_u2013_)) {
         sprdmca.spr_u2013_ = this.spr_u2013_;
      }

      if (this.spr_uFE3B_ != TriState.NULL) {
         sprdmca.spr_uFE3B_ = this.spr_uFE3B_;
      }

      if (this.spr_u201C_ != TriState.NULL) {
         sprdmca.spr_u201C_ = this.spr_u201C_;
      }

      if (this.spr_u00A9_ != TriState.NULL) {
         sprdmca.spr_u00A9_ = this.spr_u00A9_;
      }

      if (this.spr_u2018_ != TriState.NULL) {
         sprdmca.spr_u2018_ = this.spr_u2018_;
      }

      if (!Double.isNaN(this.spr_uFE34_)) {
         sprdmca.spr_uFE34_ = this.spr_uFE34_;
      }

      if (!Double.isNaN(this.spr_u00AE_)) {
         sprdmca.spr_u00AE_ = this.spr_u00AE_;
      }

      if (!Double.isNaN(this.spr_u2021_)) {
         sprdmca.spr_u2021_ = this.spr_u2021_;
      }

      if (!Double.isNaN(this.spr_u2327_)) {
         sprdmca.spr_u2327_ = this.spr_u2327_;
      }

      if (this.spr_u2023_ != FontAlignmentType.NONE) {
         sprdmca.spr_u2023_ = this.spr_u2023_;
      }

      sprdmca.spr_u2019_ = this.spr_u2019_;
      if (this.spr_u2243_.getEmbedImage() != null) {
         sprdmca.spr_u2243_.spr_u2158__u2155_/* $VF was: spr⅘⅕ */(this.spr_u2243_);
      }

      if (this.spr_uFEFF__u2014_ != -1) {
         sprdmca.spr_uFEFF__u2014_ = this.spr_uFEFF__u2014_;
      }

      int a;
      for (int j = a = 0; j < this.spr_u2026_.getCount(); j = a) {
         TabStopCollection tabstopcollection = sprdmca.spr_u2026_;
         double d0 = this.spr_u2026_.get(a).getPosition();
         TabStop tabstop = this.spr_u2026_.get(a);
         a++;
         tabstopcollection.append(new TabStop(d0, tabstop.getAlignment()));
      }

      this.spr_u06E9_.spr_u253A__u2156_/* $VF was: spr┺⅖ */(sprdmca.spr_u06E9_);
   }

   public void spr_u258F__u2155_/* $VF was: spr▏⅕ */(TextAlignmentType textalignmenttype) {
      if (this.spr_u00B6_ != textalignmenttype) {
         this.spr_u00B6_ = textalignmenttype;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void spr_u2551__u2156_/* $VF was: spr║⅖ */(TextFont textfont) {
      this.spr_u2022_ = textfont;
      this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
   }

   public void spr_u2440__u2156_/* $VF was: spr⑀⅖ */(float f) {
      if (this.spr_uFE34_ != f) {
         this.spr_uFE34_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void spr_u222E__u2156_/* $VF was: spr∮⅖ */(sprdmca sprdmca) {
      if (this.spr_uFE3C_ == TextBulletType.UN_DEFINED) {
         this.spr_uFE3C_ = sprdmca.spr_uFE3C_;
      }

      if (this.spr_u233B_ == TriState.NULL) {
         this.spr_u233B_ = sprdmca.spr_u233B_;
      }

      if (this.spr_u224B_ == TriState.NULL) {
         this.spr_u224B_ = sprdmca.spr_u224B_;
      }

      if (this.spr_u222C_ == -1) {
         this.spr_u222C_ = sprdmca.spr_u222C_;
      }

      if (this.spr_u2022_ == null) {
         this.spr_u2022_ = sprdmca.spr_u2022_;
      }

      if (Float.isNaN(this.spr_u201D_)) {
         this.spr_u201D_ = sprdmca.spr_u201D_;
      }

      if (this.spr_u2326_.spr_u2522__u2547_/* $VF was: spr┢╇ */() == sprgfr.spr_u2018_) {
         this.spr_u2326_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(sprdmca.spr_u2326_);
      }

      if (this.spr_u21A0_ == -1) {
         this.spr_u21A0_ = sprdmca.spr_u21A0_;
      }

      if (this.spr_u2020_ == NumberedBulletStyle.NONE) {
         this.spr_u2020_ = sprdmca.spr_u2020_;
      }

      if (this.spr_u00B6_ == TextAlignmentType.NONE) {
         this.spr_u00B6_ = sprdmca.spr_u00B6_;
      }

      if (Float.isNaN(this.spr_u2031_)) {
         this.spr_u2031_ = sprdmca.spr_u2031_;
      }

      if (Float.isNaN(this.spr_u203C_)) {
         this.spr_u203C_ = sprdmca.spr_u203C_;
      }

      if (Float.isNaN(this.spr_u2013_)) {
         this.spr_u2013_ = sprdmca.spr_u2013_;
      }

      if (this.spr_uFE3B_ == TriState.NULL) {
         this.spr_uFE3B_ = sprdmca.spr_uFE3B_;
      }

      if (this.spr_u201C_ == TriState.NULL) {
         this.spr_u201C_ = sprdmca.spr_u201C_;
      }

      if (this.spr_u00A9_ == TriState.NULL) {
         this.spr_u00A9_ = sprdmca.spr_u00A9_;
      }

      if (this.spr_u2018_ == TriState.NULL) {
         this.spr_u2018_ = sprdmca.spr_u2018_;
      }

      if (Double.isNaN(this.spr_uFE34_)) {
         this.spr_uFE34_ = sprdmca.spr_uFE34_;
      }

      if (Double.isNaN(this.spr_u00AE_)) {
         this.spr_u00AE_ = sprdmca.spr_u00AE_;
      }

      if (Double.isNaN(this.spr_u2021_)) {
         this.spr_u2021_ = sprdmca.spr_u2021_;
      }

      if (Double.isNaN(this.spr_u2327_)) {
         this.spr_u2327_ = sprdmca.spr_u2327_;
      }

      if (this.spr_u2023_ == FontAlignmentType.NONE) {
         this.spr_u2023_ = sprdmca.spr_u2023_;
      }

      this.spr_u2019_ = sprdmca.spr_u2019_;
      if (this.spr_u2243_.getEmbedImage() == null) {
         this.spr_u2243_.spr_u2158__u2155_/* $VF was: spr⅘⅕ */(sprdmca.spr_u2243_);
      }

      if (this.spr_uFEFF__u2014_ == -1) {
         this.spr_uFEFF__u2014_ = sprdmca.spr_uFEFF__u2014_;
      }

      int a;
      for (int j = a = 0; j < sprdmca.spr_u2026_.getCount(); j = ++a) {
         try {
            this.spr_u2026_.append(new TabStop(sprdmca.spr_u2026_.get(a).getPosition(), sprdmca.spr_u2026_.get(a).getAlignment()));
         } catch (DocumentEditException documenteditexception) {
            documenteditexception.printStackTrace();
         }
      }

      this.spr_u06E9_.spr_u2586__u2155_/* $VF was: spr▆⅕ */(sprdmca.spr_u06E9_);
   }

   public float spr_u3004__u2544_/* $VF was: spr〄╄ */() {
      return (float)this.spr_u2327_;
   }

   public void spr_u2524__u2156_/* $VF was: spr┤⅖ */(float f) {
      if (this.spr_u2013_ != f) {
         this.spr_u2013_ = f;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public TriState spr_u3028__u2156_/* $VF was: spr〨⅖ */() {
      return this.spr_u233B_;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) throws Exception {
      if (sprhfr == null) {
         this.spr_u2326_ = new ColorFormat(null);
      } else {
         String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
         this.spr_uFEFF__u2014_ = (short)sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("lvl", "", -1);
         this.spr_u2031_ = this.spr_u21A1__u2591_/* $VF was: spr↡░ */(sprhfr, 0);
         this.spr_u203C_ = this.spr_u21A1__u2591_/* $VF was: spr↡░ */(sprhfr, 1);
         this.spr_u2013_ = this.spr_u21A1__u2591_/* $VF was: spr↡░ */(sprhfr, 2);
         sprhfr sprhfrx;
         sprhfr sprhfrxx;
         if ((sprhfrx = sprhfr.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u00A7_, s)) == null) {
            sprhfrxx = sprhfr;
            this.spr_u224B_ = TriState.NULL;
         } else if ("buClrTx".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            this.spr_u224B_ = TriState.FALSE;
            sprhfrxx = sprhfr;
         } else {
            this.spr_u224B_ = TriState.TRUE;
            sprhfrxx = sprhfr;
            this.spr_u2326_ = ColorFormat.spr_u2515__u2557_/* $VF was: spr┕╗ */(sprhfrx, null);
         }

         sprhfrxx = sprhfrx = sprhfrxx.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u2339_, s);
         this.spr_u2022_ = null;
         if (sprhfrxx == null) {
            sprhfrxx = sprhfr;
            this.spr_u233B_ = TriState.NULL;
         } else if ("buFont".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            this.spr_u233B_ = TriState.TRUE;
            this.spr_u2022_ = ((sprnkz)sprhfrx).spr_u2022__u250D_/* $VF was: spr•┍ */();
            sprhfrxx = sprhfr;
         } else {
            this.spr_u233B_ = TriState.FALSE;
            sprhfrxx = sprhfr;
         }

         sprdmca sprdmcax;
         if ((sprhfrx = sprhfrxx.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u233A_, s)) == null) {
            sprdmcax = this;
            this.spr_u201D_ = Float.NaN;
         } else if ("buSzPct".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            sprdmcax = this;
            this.spr_u201D_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("val", "", 100.0F);
         } else if ("buSzPts".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            this.spr_u201D_ = -sprhfrx.spr_u2588__u253B_/* $VF was: spr█┻ */("val", "", 10.0F);
            sprdmcax = this;
         } else {
            this.spr_u201D_ = 100.0F;
            sprdmcax = this;
         }

         sprdmcax.spr_u222C_ = -1;
         if ((sprhfrx = sprhfr.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u232B_, s)) == null) {
            sprhfrxx = sprhfr;
            this.spr_uFE3C_ = TextBulletType.UN_DEFINED;
         } else if ("buNone".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            sprhfrxx = sprhfr;
            this.spr_uFE3C_ = TextBulletType.NONE;
         } else {
            label93: {
               if ("buChar".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  this.spr_uFE3C_ = TextBulletType.SYMBOL;
                  if (sprhfrx.spr_u258B__u253B_/* $VF was: spr▋┻ */("char", "") != null && sprhfrx.spr_u258B__u253B_/* $VF was: spr▋┻ */("char", "").length() > 0) {
                     sprhfrxx = sprhfr;
                     this.spr_u222C_ = (short)sprhfrx.spr_u258B__u253B_/* $VF was: spr▋┻ */("char", "").charAt(0);
                     break label93;
                  }
               } else {
                  if ("buAutoNum".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                     sprhfrxx = sprhfr;
                     this.spr_uFE3C_ = TextBulletType.NUMBERED;
                     this.spr_u2020_ = NumberedBulletStyle.getNumberedBulletStyleFromValue(sprhfrx.spr_u2102__u253B_/* $VF was: sprℂ┻ */(spr_u222E_, "Type", "", "alphaLcPeriod"));
                     this.spr_u21A0_ = (short)sprhfrx.spr_u251F__u253B_/* $VF was: spr┟┻ */("startAt", "", -1);
                     break label93;
                  }

                  if ("buBlip".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                     this.spr_uFE3C_ = TextBulletType.PICTURE;
                     sprhfr ax = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("blip", s);
                     this.spr_u2243_ = new PictureShape(ax, this.spr_u2019_);
                  }
               }

               sprhfrxx = sprhfr;
            }
         }

         sprhfr sprhfrxxx;
         if ((sprhfrxxx = sprhfrxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("tabLst", s)) != null) {
            this.spr_u2026_.clear();
            Iterator iterator = sprhfrxxx.iterator();

            while (iterator.hasNext()) {
               sprhfr ax;
               if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) != null && "tab".equals(ax.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  this.spr_u2026_
                     .append(
                        new TabStop(
                           ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("pos", "", 0.0),
                           TabAlignmentType.getTabAlignmentTypeFromValue(ax.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2030_, "algn", "", 0))
                        )
                     );
               }
            }
         }

         if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("defRPr", s)) != null) {
            ParagraphCollection.spr_u215E__u3004_/* $VF was: spr⅞〄 */(sprhfrx, this.spr_u06E9_);
         }

         String s1;
         sprdmca sprdmcax__local918_18;
         if ((s1 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("algn", "", null)) == null) {
            sprdmcax__local918_18 = this;
            this.spr_u00B6_ = TextAlignmentType.NONE;
         } else {
            switch (spr_u224C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s1)) {
               case 0:
                  sprdmcax__local918_18 = this;


                  this.spr_u00B6_ = TextAlignmentType.CENTER;
                  break;
               case 1:
               default:
                  sprdmcax__local918_18 = this;
                  this.spr_u00B6_ = TextAlignmentType.LEFT;
                  break;
               case 2:
                  sprdmcax__local918_18 = this;
                  this.spr_u00B6_ = TextAlignmentType.RIGHT;
                  break;
               case 3:
                  sprdmcax__local918_18 = this;
                  this.spr_u00B6_ = TextAlignmentType.JUSTIFY;
                  break;
               case 4:
                  sprdmcax__local918_18 = this;
                  this.spr_u00B6_ = TextAlignmentType.DISTRIBUTED;
            }
         }

         sprdmcax__local918_18.spr_uFE34_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("marL", "", Double.NaN);
         this.spr_u00AE_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("marR", "", Double.NaN);
         this.spr_u2021_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("indent", "", Double.NaN);
         this.spr_u2327_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("defTabSz", "", Double.NaN);
         this.spr_u2023_ = FontAlignmentType.getFontAlignmentTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2046_, "fontAlgn", "", FontAlignmentType.NONE.getValue()));
         this.spr_u201C_ = sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("rtl", "");
         this.spr_uFE3B_ = sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("eaLnBrk", "");
         this.spr_u00A9_ = sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("latinLnBrk", "");
         this.spr_u2018_ = sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("hangingPunct", "");
      }
   }

   public short spr_u203C__u2508_/* $VF was: spr‼┈ */() {
      return this.spr_uFEFF__u2014_ < 0 ? 0 : this.spr_uFEFF__u2014_;
   }

   public void spr_u233A__u2156_/* $VF was: spr⌺⅖ */(TriState tristate) {
      if (this.spr_u201C_ != tristate) {
         this.spr_u201C_ = tristate;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public NumberedBulletStyle spr_u2020__u322E__u20DE_/* $VF was: spr†㈮⃞ */() {
      return this.spr_u2020_;
   }

   public void spr_u252F__u2591_/* $VF was: spr┯░ */(short i) {
      if (this.spr_uFEFF__u2014_ != i) {
         this.spr_uFEFF__u2014_ = (short)i;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void spr_u2446__u3028_/* $VF was: spr⑆〨 */(PortionFormatEx portionformatex) {
      this.spr_u2447__u3028_/* $VF was: spr⑇〨 */();
   }

   public void spr_u2553__u2156_/* $VF was: spr╓⅖ */(TriState tristate) {
      if (this.spr_u2018_ != tristate) {
         this.spr_u2018_ = tristate;
         this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
      }
   }

   public void spr_u2588__u2155_/* $VF was: spr█⅕ */(TriState tristate) {
      this.spr_u233B_ = tristate;
      this.spr_u2581__u3028_/* $VF was: spr▁〨 */();
   }

   public char spr_u2592__u2586_/* $VF was: spr▒▆ */() {
      return (char)this.spr_u222C_;
   }

   

   public TriState spr_u222D__u2545_/* $VF was: spr∭╅ */() {
      return this.spr_uFE3B_;
   }

   public void spr_u2531__u2156_/* $VF was: spr┱⅖ */(sprdmca sprdmca, sprdmca sprdmca2) throws Exception {
      sprdmca sprdmcax;
      label324: {
         if (this.spr_uFE3C_ == TextBulletType.UN_DEFINED) {
            if (sprdmca.spr_uFE3C_ != TextBulletType.UN_DEFINED) {
               sprdmcax = this;
               this.spr_uFE3C_ = sprdmca.spr_uFE3C_;
               break label324;
            }

            if (sprdmca.spr_uFE3C_ != TextBulletType.UN_DEFINED) {
               this.spr_uFE3C_ = TextBulletType.NONE;
            }
         }

         sprdmcax = this;
      }

      label318: {
         if (sprdmcax.spr_u233B_ == TriState.NULL) {
            if (sprdmca.spr_u233B_ != TriState.NULL) {
               sprdmcax = this;
               this.spr_u233B_ = sprdmca.spr_u233B_;
               break label318;
            }

            if (sprdmca.spr_u233B_ != TriState.NULL) {
               this.spr_u233B_ = TriState.FALSE;
            }
         }

         sprdmcax = this;
      }

      label312: {
         if (sprdmcax.spr_u224B_ == TriState.NULL) {
            if (sprdmca.spr_u224B_ != TriState.NULL) {
               sprdmcax = this;
               this.spr_u224B_ = sprdmca.spr_u224B_;
               break label312;
            }

            if (sprdmca.spr_u224B_ != TriState.NULL) {
               this.spr_u224B_ = TriState.FALSE;
            }
         }

         sprdmcax = this;
      }

      label306: {
         if (sprdmcax.spr_u222C_ == -1) {
            if (sprdmca.spr_u222C_ != -1) {
               sprdmcax = this;
               this.spr_u222C_ = sprdmca.spr_u222C_;
               break label306;
            }

            if (sprdmca.spr_u222C_ != -1) {
               this.spr_u222C_ = 8224;
            }
         }

         sprdmcax = this;
      }

      label300: {
         if (sprdmcax.spr_u2022_ == null) {
            if (sprdmca.spr_u2022_ != null) {
               sprdmcax = this;
               this.spr_u2022_ = sprdmca.spr_u2022_;
               break label300;
            }

            if (sprdmca.spr_u2022_ != null) {
               this.spr_u2022_ = TextFont.spr_u2031_;
            }
         }

         sprdmcax = this;
      }

      label294: {
         if (Float.isNaN(sprdmcax.spr_u201D_)) {
            if (!Float.isNaN(sprdmca.spr_u201D_)) {
               sprdmcax = this;
               this.spr_u201D_ = sprdmca.spr_u201D_;
               break label294;
            }

            if (!Float.isNaN(sprdmca.spr_u201D_)) {
               this.spr_u201D_ = 100.0F;
            }
         }

         sprdmcax = this;
      }

      label288: {
         if (sprdmcax.spr_u2326_.spr_u2522__u2547_/* $VF was: spr┢╇ */() == sprgfr.spr_u2018_) {
            if (sprdmca.spr_u2326_.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
               sprdmcax = this;
               this.spr_u2326_.spr_u25A4__u2547_/* $VF was: spr▤╇ */(sprdmca.spr_u2326_);
               break label288;
            }

            if (sprdmca.spr_u2326_.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
               this.spr_u2326_.setKnownColor(KnownColors.BLACK);
            }
         }

         sprdmcax = this;
      }

      label282: {
         if (sprdmcax.spr_u21A0_ == -1) {
            if (sprdmca.spr_u21A0_ != -1) {
               sprdmcax = this;
               this.spr_u21A0_ = sprdmca.spr_u21A0_;
               break label282;
            }

            if (sprdmca.spr_u21A0_ != -1) {
               this.spr_u21A0_ = 1;
            }
         }

         sprdmcax = this;
      }

      label276: {
         if (sprdmcax.spr_u00B6_ == TextAlignmentType.NONE) {
            if (sprdmca.spr_u00B6_ != TextAlignmentType.NONE) {
               sprdmcax = this;
               this.spr_u00B6_ = sprdmca.spr_u00B6_;
               break label276;
            }

            if (sprdmca.spr_u00B6_ != TextAlignmentType.NONE) {
               this.spr_u00B6_ = TextAlignmentType.LEFT;
            }
         }

         sprdmcax = this;
      }

      label270: {
         if (Float.isNaN(sprdmcax.spr_u2031_)) {
            if (!Float.isNaN(sprdmca.spr_u2031_)) {
               sprdmcax = this;
               this.spr_u2031_ = sprdmca.spr_u2031_;
               break label270;
            }

            if (!Float.isNaN(sprdmca.spr_u2031_)) {
               this.spr_u2031_ = 100.0F;
            }
         }

         sprdmcax = this;
      }

      label264: {
         if (Float.isNaN(sprdmcax.spr_u203C_)) {
            if (!Float.isNaN(sprdmca.spr_u203C_)) {
               sprdmcax = this;
               this.spr_u203C_ = sprdmca.spr_u203C_;
               break label264;
            }

            if (!Float.isNaN(sprdmca.spr_u203C_)) {
               this.spr_u203C_ = 0.0F;
            }
         }

         sprdmcax = this;
      }

      label258: {
         if (Float.isNaN(sprdmcax.spr_u2013_)) {
            if (!Float.isNaN(sprdmca.spr_u2013_)) {
               sprdmcax = this;
               this.spr_u2013_ = sprdmca.spr_u2013_;
               break label258;
            }

            if (!Float.isNaN(sprdmca.spr_u2013_)) {
               this.spr_u2013_ = 0.0F;
            }
         }

         sprdmcax = this;
      }

      label252: {
         if (sprdmcax.spr_uFE3B_ == TriState.NULL) {
            if (sprdmca.spr_uFE3B_ != TriState.NULL) {
               sprdmcax = this;
               this.spr_uFE3B_ = sprdmca.spr_uFE3B_;
               break label252;
            }

            if (sprdmca.spr_uFE3B_ != TriState.NULL) {
               this.spr_uFE3B_ = TriState.FALSE;
            }
         }

         sprdmcax = this;
      }

      label246: {
         if (sprdmcax.spr_u201C_ == TriState.NULL) {
            if (sprdmca.spr_u201C_ != TriState.NULL) {
               sprdmcax = this;
               this.spr_u201C_ = sprdmca.spr_u201C_;
               break label246;
            }

            if (sprdmca.spr_u201C_ != TriState.NULL) {
               this.spr_u201C_ = TriState.FALSE;
            }
         }

         sprdmcax = this;
      }

      label240: {
         if (sprdmcax.spr_u00A9_ == TriState.NULL) {
            if (sprdmca.spr_u00A9_ != TriState.NULL) {
               sprdmcax = this;
               this.spr_u00A9_ = sprdmca.spr_u00A9_;
               break label240;
            }

            if (sprdmca.spr_u00A9_ != TriState.NULL) {
               this.spr_u00A9_ = TriState.FALSE;
            }
         }

         sprdmcax = this;
      }

      label234: {
         if (sprdmcax.spr_u2018_ == TriState.NULL) {
            if (sprdmca.spr_u2018_ != TriState.NULL) {
               sprdmcax = this;
               this.spr_u2018_ = sprdmca.spr_u2018_;
               break label234;
            }

            if (sprdmca.spr_u2018_ != TriState.NULL) {
               this.spr_u2018_ = TriState.FALSE;
            }
         }

         sprdmcax = this;
      }

      label228: {
         if (Double.isNaN(sprdmcax.spr_uFE34_)) {
            if (!Double.isNaN(sprdmca.spr_uFE34_)) {
               sprdmcax = this;
               this.spr_uFE34_ = sprdmca.spr_uFE34_;
               break label228;
            }

            if (!Double.isNaN(sprdmca.spr_uFE34_)) {
               this.spr_uFE34_ = 0.0;
            }
         }

         sprdmcax = this;
      }

      label222: {
         if (Double.isNaN(sprdmcax.spr_u00AE_)) {
            if (!Double.isNaN(sprdmca.spr_u00AE_)) {
               sprdmcax = this;
               this.spr_u00AE_ = sprdmca.spr_u00AE_;
               break label222;
            }

            if (!Double.isNaN(sprdmca.spr_u00AE_)) {
               this.spr_u00AE_ = 0.0;
            }
         }

         sprdmcax = this;
      }

      label216: {
         if (Double.isNaN(sprdmcax.spr_u2021_)) {
            if (!Double.isNaN(sprdmca.spr_u2021_)) {
               sprdmcax = this;
               this.spr_u2021_ = sprdmca.spr_u2021_;
               break label216;
            }

            if (!Double.isNaN(sprdmca.spr_u2021_)) {
               this.spr_u2021_ = 0.0;
            }
         }

         sprdmcax = this;
      }

      label210: {
         if (Double.isNaN(sprdmcax.spr_u2327_)) {
            if (!Double.isNaN(sprdmca.spr_u2327_)) {
               sprdmcax = this;
               this.spr_u2327_ = sprdmca.spr_u2327_;
               break label210;
            }

            if (!Double.isNaN(sprdmca.spr_u2327_)) {
               this.spr_u2327_ = 72.0;
            }
         }

         sprdmcax = this;
      }

      label204: {
         if (sprdmcax.spr_u2023_ == FontAlignmentType.NONE) {
            if (sprdmca.spr_u2023_ != FontAlignmentType.NONE) {
               sprdmcax = this;
               this.spr_u2023_ = sprdmca.spr_u2023_;
               break label204;
            }

            if (sprdmca.spr_u2023_ != FontAlignmentType.NONE) {
               this.spr_u2023_ = FontAlignmentType.AUTO;
            }
         }

         sprdmcax = this;
      }

      label198: {
         if (sprdmcax.spr_u2243_.getEmbedImage() == null) {
            if (sprdmca.spr_u2243_.getEmbedImage() != null) {
               sprdmcax = this;
               this.spr_u2243_.spr_u2158__u2155_/* $VF was: spr⅘⅕ */(sprdmca.spr_u2243_);
               break label198;
            }

            if (sprdmca.spr_u2243_.getEmbedImage() != null) {
               this.spr_u2243_ = null;
            }
         }

         sprdmcax = this;
      }

      label192: {
         if (sprdmcax.spr_uFEFF__u2014_ == -1) {
            if (sprdmca.spr_uFEFF__u2014_ != -1) {
               sprdmcax = this;
               this.spr_uFEFF__u2014_ = sprdmca.spr_uFEFF__u2014_;
               break label192;
            }

            if (sprdmca.spr_uFEFF__u2014_ != -1) {
               this.spr_uFEFF__u2014_ = -1;
            }
         }

         sprdmcax = this;
      }

      int a;
      if (sprdmcax.spr_u2026_.getCount() == 0 && sprdmca.spr_u2026_.getCount() != 0) {
         for (int j = a = 0; j < sprdmca.spr_u2026_.getCount(); j = ++a) {
            try {
               this.spr_u2026_.append(new TabStop(sprdmca.spr_u2026_.get(a).getPosition(), sprdmca.spr_u2026_.get(a).getAlignment()));
            } catch (DocumentEditException documenteditexception) {
               documenteditexception.printStackTrace();
            }
         }
      }

      this.spr_u06E9_.spr_u2444__u2156_/* $VF was: spr⑄⅖ */(sprdmca.spr_u215D__u2156_/* $VF was: spr⅝⅖ */(), sprdmca.spr_u215D__u2156_/* $VF was: spr⅝⅖ */());
   }

   public short spr_u2158__u3181_/* $VF was: spr⅘ㆁ */() {
      return this.spr_u21A0_;
   }

   public float spr_u2542__u00AC_/* $VF was: spr╂¬ */() {
      return this.spr_u2031_;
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
      spr_u233A_ = astring4;
      astring4 = new String[4];
      flag = true;
      astring4[0] = "buNone";
      astring4[1] = "buAutoNum";
      astring4[2] = "buChar";
      astring4[3] = "buBlip";
      spr_u232B_ = astring4;
      astring4 = new String[2];
      flag = true;
      astring4[0] = "buFont";
      astring4[1] = "buFontTx";
      spr_u2339_ = astring4;
      astring4 = new String[3];
      flag = true;
      astring4[0] = "lnSpc";
      astring4[1] = "spcBef";
      astring4[2] = "spcAft";
      spr_u232D_ = astring4;
      astring4 = new String[2];
      flag = true;
      astring4[0] = "spcPct";
      astring4[1] = "spcPts";
      spr_u2122_ = astring4;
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
      spr_u222E_ = new sprvqz(astring);
      String[] astring1 = new String[5];
      flag1 = true;
      astring1[0] = "auto";
      astring1[1] = "t";
      astring1[2] = "ctr";
      astring1[3] = "b";
      astring1[4] = "base";
      spr_u2046_ = new sprvqz(astring1);
      String[] astring2 = new String[4];
      flag1 = true;
      astring2[0] = "l";
      astring2[1] = "ctr";
      astring2[2] = "r";
      astring2[3] = "dec";
      spr_u2030_ = new sprvqz(astring2);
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
      spr_u203B_ = astring4;
      String[] astring3 = new String[4];
      flag1 = true;
      astring3[0] = "ctr";
      astring3[1] = "l";
      astring3[2] = "r";
      astring3[3] = "just";
      spr_u224C_ = new sprusca(astring3);
   }

   private float spr_u21A1__u2591_(sprhfr source, int index) {
      sprhfr a;
      if ((a = source.spr_u2120__u253A_(spr_u232D_[index], source.spr_u25A0__u250E_())) == null) {
         return Float.NaN;
      } else {
         sprhfr a__local1702_17 = a.spr_u2501__u253B_(spr_u2122_, "http://schemas.openxmlformats.org/drawingml/2006/main");
         return "spcPts".equals(a__local1702_17.spr_u25A7__u253B_()) ? -a__local1702_17.spr_u2588__u253B_("val", "", 12.0F) : a__local1702_17.spr_u2511__u253B_("val", "", 100.0F);
      }
   }

   private void spr_u257E__u2155_(sprdmca value) { }


   public sprdmca(com.spire.presentation.packages.sprdmca arg0) throws java.lang.Exception {
      super();
      com.spire.presentation.collections.TabStopCollection recoveredValue1 = new com.spire.presentation.collections.TabStopCollection();
      this.spr_u2026_ = recoveredValue1;
      this.spr_u2019_ = null;
      this.spr_u2042_ = ((0 & 1) != 0);
      com.spire.presentation.collections.TabStopCollection recoveredValue3 = new com.spire.presentation.collections.TabStopCollection();
      this.spr_u2026_ = recoveredValue3;
      com.spire.presentation.drawing.ColorFormat recoveredValue5 = new com.spire.presentation.drawing.ColorFormat((com.spire.presentation.ISlideComponent)(this));
      this.spr_u2326_ = recoveredValue5;
      com.spire.presentation.PortionFormatEx recoveredValue7 = new com.spire.presentation.PortionFormatEx();
      this.spr_u06E9_ = recoveredValue7;
      com.spire.presentation.PortionFormatEx recoveredValue8 = ((com.spire.presentation.packages.sprdmca)(this)).spr_u06E9_;
      ((com.spire.presentation.PortionFormatEx)(recoveredValue8)).spr_u2554__u253A_((com.spire.presentation.ISlideComponent)(this));
      try {
         ((com.spire.presentation.packages.sprdmca)(this)).spr_u25A9__u2156_((com.spire.presentation.packages.sprdmca)(arg0));
         return;
      } catch (com.spire.presentation.DocumentEditException recoveredValue9) {
         ((com.spire.presentation.DocumentEditException)(recoveredValue9)).printStackTrace();
         return;
      }
   }

   public sprdmca() throws java.lang.Exception {
      super();
      com.spire.presentation.collections.TabStopCollection recoveredValue1 = new com.spire.presentation.collections.TabStopCollection();
      this.spr_u2026_ = recoveredValue1;
      this.spr_u2019_ = null;
      this.spr_u2042_ = ((0 & 1) != 0);
      this.spr_uFEFF__u2014_ = (short)(-1);
      com.spire.presentation.TriState recoveredValue2 = com.spire.presentation.TriState.NULL;
      this.spr_u233B_ = recoveredValue2;
      com.spire.presentation.TriState recoveredValue3 = com.spire.presentation.TriState.NULL;
      this.spr_u224B_ = recoveredValue3;
      this.spr_u222C_ = (short)(-1);
      this.spr_u2022_ = null;
      this.spr_u201D_ = java.lang.Float.intBitsToFloat(2143289344);
      com.spire.presentation.drawing.ColorFormat recoveredValue5 = new com.spire.presentation.drawing.ColorFormat((com.spire.presentation.ISlideComponent)(this));
      this.spr_u2326_ = recoveredValue5;
      com.spire.presentation.TextBulletType recoveredValue6 = com.spire.presentation.TextBulletType.UN_DEFINED;
      this.spr_uFE3C_ = recoveredValue6;
      this.spr_u21A0_ = (short)(-1);
      com.spire.presentation.TextAlignmentType recoveredValue7 = com.spire.presentation.TextAlignmentType.NONE;
      this.spr_u00B6_ = recoveredValue7;
      this.spr_u2031_ = java.lang.Float.intBitsToFloat(2143289344);
      this.spr_u203C_ = java.lang.Float.intBitsToFloat(2143289344);
      this.spr_u2013_ = java.lang.Float.intBitsToFloat(2143289344);
      com.spire.presentation.TriState recoveredValue8 = com.spire.presentation.TriState.NULL;
      this.spr_uFE3B_ = recoveredValue8;
      com.spire.presentation.TriState recoveredValue9 = com.spire.presentation.TriState.NULL;
      this.spr_u201C_ = recoveredValue9;
      com.spire.presentation.TriState recoveredValue10 = com.spire.presentation.TriState.NULL;
      this.spr_u00A9_ = recoveredValue10;
      com.spire.presentation.TriState recoveredValue11 = com.spire.presentation.TriState.NULL;
      this.spr_u2018_ = recoveredValue11;
      this.spr_uFE34_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
      this.spr_u00AE_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
      this.spr_u2021_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
      this.spr_u2327_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
      com.spire.presentation.collections.TabStopCollection recoveredValue13 = new com.spire.presentation.collections.TabStopCollection();
      this.spr_u2026_ = recoveredValue13;
      com.spire.presentation.FontAlignmentType recoveredValue14 = com.spire.presentation.FontAlignmentType.NONE;
      this.spr_u2023_ = recoveredValue14;
      com.spire.presentation.PictureShape recoveredValue16 = new com.spire.presentation.PictureShape((com.spire.presentation.ISlideComponent)(this));
      this.spr_u2243_ = recoveredValue16;
      com.spire.presentation.PortionFormatEx recoveredValue18 = new com.spire.presentation.PortionFormatEx();
      this.spr_u06E9_ = recoveredValue18;
      com.spire.presentation.PortionFormatEx recoveredValue19 = ((com.spire.presentation.packages.sprdmca)(this)).spr_u06E9_;
      ((com.spire.presentation.PortionFormatEx)(recoveredValue19)).spr_u2554__u253A_((com.spire.presentation.ISlideComponent)(this));
      return;
   }

   public sprdmca(com.spire.presentation.packages.sprozy arg0, com.spire.presentation.packages.sprtxba arg1) throws java.lang.Exception {
      super();
      com.spire.presentation.collections.TabStopCollection recoveredValue1 = new com.spire.presentation.collections.TabStopCollection();
      this.spr_u2026_ = recoveredValue1;
      this.spr_u2019_ = null;
      this.spr_u2042_ = ((0 & 1) != 0);
      com.spire.presentation.drawing.ColorFormat recoveredValue3 = new com.spire.presentation.drawing.ColorFormat((com.spire.presentation.ISlideComponent)(this));
      this.spr_u2326_ = recoveredValue3;
      com.spire.presentation.PictureShape recoveredValue5 = new com.spire.presentation.PictureShape((com.spire.presentation.ISlideComponent)(this));
      this.spr_u2243_ = recoveredValue5;
      com.spire.presentation.PortionFormatEx recoveredValue7 = new com.spire.presentation.PortionFormatEx();
      this.spr_u06E9_ = recoveredValue7;
      com.spire.presentation.PortionFormatEx recoveredValue8 = ((com.spire.presentation.packages.sprdmca)(this)).spr_u06E9_;
      ((com.spire.presentation.PortionFormatEx)(recoveredValue8)).spr_u2554__u253A_((com.spire.presentation.ISlideComponent)(this));
      com.spire.presentation.collections.TabStopCollection recoveredValue10 = new com.spire.presentation.collections.TabStopCollection();
      this.spr_u2026_ = recoveredValue10;
      com.spire.presentation.packages.sprtiy recoveredValue11 = ((com.spire.presentation.packages.sprozy)(arg0)).spr_u201D_;
      com.spire.presentation.packages.sprtiy recoveredValue12 = recoveredValue11;
      int recoveredValue13 = ((com.spire.presentation.packages.sprtiy)(recoveredValue11)).spr_u2019_;
      int recoveredValue14 = (recoveredValue13 & 65535);
      int recoveredValue15 = (recoveredValue14 & 1);
      int recoveredValue19;
      joinrecoveredValue16: {
if (recoveredValue15 != 1) {
         recoveredValue19 = (int)(0);
         break joinrecoveredValue16;
      } else {
         recoveredValue19 = (int)(1);
         break joinrecoveredValue16;
      }
      }
      int recoveredValue20 = recoveredValue19;
      long recoveredValue21 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2030_;
      long recoveredValue22 = (recoveredValue21 & 4294967295L);
      long recoveredValue23 = (recoveredValue22 & 256L);
      int recoveredValue24 = (recoveredValue23 > 0L ? 1 : recoveredValue23 == 0L ? 0 : -1);
      joinrecoveredValue25: {
if (recoveredValue24 == 0) {
         this.spr_uFE34_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
         
         break joinrecoveredValue25;
      } else {
         short recoveredValue27 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2020_;
         if (recoveredValue27 == -1) {
            this.spr_uFE34_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
            
            break joinrecoveredValue25;
         } else {
            short recoveredValue29 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2020_;
            float recoveredValue30 = (float)(recoveredValue29);
            float recoveredValue31 = (recoveredValue30 / 8.0F);
            double recoveredValue32 = (double)(recoveredValue31);
            this.spr_uFE34_ = recoveredValue32;
            
            break joinrecoveredValue25;
         }
      }
      }
      long recoveredValue34 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2030_;
      long recoveredValue35 = (recoveredValue34 & 4294967295L);
      long recoveredValue36 = (recoveredValue35 & 1024L);
      int recoveredValue37 = (recoveredValue36 > 0L ? 1 : recoveredValue36 == 0L ? 0 : -1);
      joinrecoveredValue38: {
if (recoveredValue37 == 0) {
         this.spr_u2021_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
         
         break joinrecoveredValue38;
      } else {
         short recoveredValue40 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2023_;
         if (recoveredValue40 == -1) {
            this.spr_u2021_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
            
            break joinrecoveredValue38;
         } else {
            short recoveredValue42 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2023_;
            float recoveredValue43 = (float)(recoveredValue42);
            float recoveredValue44 = (recoveredValue43 / 8.0F);
            double recoveredValue45 = (double)(recoveredValue44);
            this.spr_u2021_ = recoveredValue45;
            
            break joinrecoveredValue38;
         }
      }
      }
      double recoveredValue47 = ((com.spire.presentation.packages.sprdmca)(this)).spr_uFE34_;
      double recoveredValue48 = ((com.spire.presentation.packages.sprdmca)(this)).spr_u2021_;
      int recoveredValue49 = (recoveredValue47 > recoveredValue48 ? 1 : recoveredValue47 == recoveredValue48 ? 0 : -1);
      joinrecoveredValue50: {
if (recoveredValue49 != 0) {
         
         break joinrecoveredValue50;
      } else {
         this.spr_u2021_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
         
         break joinrecoveredValue50;
      }
      }
      double recoveredValue53 = ((com.spire.presentation.packages.sprdmca)(this)).spr_uFE34_;
      double recoveredValue54 = ((com.spire.presentation.packages.sprdmca)(this)).spr_u2021_;
      double recoveredValue55 = (recoveredValue53 + recoveredValue54);
      boolean recoveredValue56 = java.lang.Double.isNaN((double)(recoveredValue55));
      joinrecoveredValue57: {
if ((recoveredValue56 ? 1 : 0) != 0) {
         
         break joinrecoveredValue57;
      } else {
         double recoveredValue59 = ((com.spire.presentation.packages.sprdmca)(this)).spr_u2021_;
         double recoveredValue60 = ((com.spire.presentation.packages.sprdmca)(this)).spr_uFE34_;
         double recoveredValue61 = (recoveredValue59 - recoveredValue60);
         this.spr_u2021_ = recoveredValue61;
         
         break joinrecoveredValue57;
      }
      }
      long recoveredValue63 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2030_;
      long recoveredValue64 = (recoveredValue63 & 4294967295L);
      long recoveredValue65 = (recoveredValue64 & 2048L);
      int recoveredValue66 = (recoveredValue65 > 0L ? 1 : recoveredValue65 == 0L ? 0 : -1);
      joinrecoveredValue67: {
if (recoveredValue66 == 0) {
         com.spire.presentation.TextAlignmentType recoveredValue68 = com.spire.presentation.TextAlignmentType.NONE;
         this.spr_u00B6_ = recoveredValue68;
         
         break joinrecoveredValue67;
      } else {
         short recoveredValue70 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_uFE3B_;
         if (recoveredValue70 == -1) {
            com.spire.presentation.TextAlignmentType recoveredValue71 = com.spire.presentation.TextAlignmentType.NONE;
            this.spr_u00B6_ = recoveredValue71;
            
            break joinrecoveredValue67;
         } else {
            short recoveredValue73 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_uFE3B_;
            long recoveredValue74 = (long)(recoveredValue73);
            com.spire.presentation.TextAlignmentType recoveredValue75 = com.spire.presentation.TextAlignmentType.getTextAlignmentTypeFromValue((long)(recoveredValue74));
            this.spr_u00B6_ = recoveredValue75;
            
            break joinrecoveredValue67;
         }
      }
      }
      long recoveredValue77 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2030_;
      long recoveredValue78 = (recoveredValue77 & 4294967295L);
      long recoveredValue79 = (recoveredValue78 & 8192L);
      int recoveredValue80 = (recoveredValue79 > 0L ? 1 : recoveredValue79 == 0L ? 0 : -1);
      joinrecoveredValue81: {
if (recoveredValue80 == 0) {
         this.spr_u203C_ = java.lang.Float.intBitsToFloat(2143289344);
         
         break joinrecoveredValue81;
      } else {
         short recoveredValue83 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u201C_;
         if (recoveredValue83 == -1) {
            this.spr_u203C_ = java.lang.Float.intBitsToFloat(2143289344);
            
            break joinrecoveredValue81;
         } else {
            short recoveredValue85 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u201C_;
            float recoveredValue94;
            joinrecoveredValue86: {
      if (recoveredValue85 >= 0) {
               short recoveredValue87 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u201C_;
               float recoveredValue88 = (float)(recoveredValue87);
               recoveredValue94 = (float)(recoveredValue88);
               break joinrecoveredValue86;
            } else {
               short recoveredValue90 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u201C_;
               float recoveredValue91 = (float)(recoveredValue90);
               float recoveredValue92 = (recoveredValue91 / 8.0F);
               recoveredValue94 = (float)(recoveredValue92);
               break joinrecoveredValue86;
            }
            }
            this.spr_u203C_ = recoveredValue94;
            
            break joinrecoveredValue81;
         }
      }
      }
      long recoveredValue96 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2030_;
      long recoveredValue97 = (recoveredValue96 & 4294967295L);
      long recoveredValue98 = (recoveredValue97 & 4096L);
      int recoveredValue99 = (recoveredValue98 > 0L ? 1 : recoveredValue98 == 0L ? 0 : -1);
      joinrecoveredValue100: {
if (recoveredValue99 == 0) {
         this.spr_u2031_ = java.lang.Float.intBitsToFloat(2143289344);
         
         break joinrecoveredValue100;
      } else {
         short recoveredValue102 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u00AE_;
         if (recoveredValue102 == -1) {
            this.spr_u2031_ = java.lang.Float.intBitsToFloat(2143289344);
            
            break joinrecoveredValue100;
         } else {
            short recoveredValue104 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u00AE_;
            float recoveredValue113;
            joinrecoveredValue105: {
      if (recoveredValue104 >= 0) {
               short recoveredValue106 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u00AE_;
               float recoveredValue107 = (float)(recoveredValue106);
               recoveredValue113 = (float)(recoveredValue107);
               break joinrecoveredValue105;
            } else {
               short recoveredValue109 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u00AE_;
               float recoveredValue110 = (float)(recoveredValue109);
               float recoveredValue111 = (recoveredValue110 / 8.0F);
               recoveredValue113 = (float)(recoveredValue111);
               break joinrecoveredValue105;
            }
            }
            this.spr_u2031_ = recoveredValue113;
            
            break joinrecoveredValue100;
         }
      }
      }
      long recoveredValue115 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2030_;
      long recoveredValue116 = (recoveredValue115 & 4294967295L);
      long recoveredValue117 = (recoveredValue116 & 16384L);
      int recoveredValue118 = (recoveredValue117 > 0L ? 1 : recoveredValue117 == 0L ? 0 : -1);
      joinrecoveredValue119: {
if (recoveredValue118 == 0) {
         
         break joinrecoveredValue119;
      } else {
         short recoveredValue121 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_uFEFF__u2014_;
         if (recoveredValue121 == -1) {
            
            break joinrecoveredValue119;
         } else {
            short recoveredValue123 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_uFEFF__u2014_;
            float recoveredValue132;
            joinrecoveredValue124: {
      if (recoveredValue123 >= 0) {
               short recoveredValue125 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_uFEFF__u2014_;
               float recoveredValue126 = (float)(recoveredValue125);
               recoveredValue132 = (float)(recoveredValue126);
               break joinrecoveredValue124;
            } else {
               short recoveredValue128 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_uFEFF__u2014_;
               float recoveredValue129 = (float)(recoveredValue128);
               float recoveredValue130 = (recoveredValue129 / 8.0F);
               recoveredValue132 = (float)(recoveredValue130);
               break joinrecoveredValue124;
            }
            }
            this.spr_u2013_ = recoveredValue132;
            
            break joinrecoveredValue119;
         }
      }
      }
      this.spr_u2013_ = java.lang.Float.intBitsToFloat(2143289344);
      long recoveredValue134 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2030_;
      long recoveredValue135 = (recoveredValue134 & 4294967295L);
      long recoveredValue136 = (recoveredValue135 & 128L);
      int recoveredValue137 = (recoveredValue136 > 0L ? 1 : recoveredValue136 == 0L ? 0 : -1);
      joinrecoveredValue138: {
if (recoveredValue137 == 0) {
         this.spr_u222C_ = (short)(-1);
         
         break joinrecoveredValue138;
      } else {
         short recoveredValue140 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u203C_;
         if (recoveredValue140 == -1) {
            this.spr_u222C_ = (short)(-1);
            
            break joinrecoveredValue138;
         } else {
            short recoveredValue142 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u203C_;
            this.spr_u222C_ = recoveredValue142;
            
            break joinrecoveredValue138;
         }
      }
      }
      long recoveredValue144 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2030_;
      long recoveredValue145 = (recoveredValue144 & 4294967295L);
      long recoveredValue146 = (recoveredValue145 & 32L);
      int recoveredValue147 = (recoveredValue146 > 0L ? 1 : recoveredValue146 == 0L ? 0 : -1);
      joinrecoveredValue148: {
if (recoveredValue147 == 0) {
         
         break joinrecoveredValue148;
      } else {
         boolean recoveredValue150 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u00A7_;
         if ((recoveredValue150 ? 1 : 0) != 0) {
            
            break joinrecoveredValue148;
         } else {
            com.spire.presentation.drawing.ColorFormat recoveredValue152 = ((com.spire.presentation.packages.sprdmca)(this)).spr_u2326_;
            long recoveredValue153 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u00A9_;
            int recoveredValue154 = (int)(recoveredValue153);
            ((com.spire.presentation.drawing.ColorFormat)(recoveredValue152)).spr_u2503__u2557_((int)(recoveredValue154), (int)(255));
            com.spire.presentation.drawing.ColorFormat recoveredValue155 = ((com.spire.presentation.packages.sprdmca)(this)).spr_u2326_;
            com.spire.presentation.drawing.ColorType recoveredValue156 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue155)).getColorType();
            com.spire.presentation.drawing.ColorType recoveredValue157 = com.spire.presentation.drawing.ColorType.SCHEME;
            if (((java.lang.Object)(recoveredValue156)) != ((java.lang.Object)(recoveredValue157))) {
               
               break joinrecoveredValue148;
            } else {
               com.spire.presentation.TriState recoveredValue159 = com.spire.presentation.TriState.TRUE;
               this.spr_u224B_ = recoveredValue159;
               
               break joinrecoveredValue148;
            }
         }
      }
      }
      long recoveredValue161 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2030_;
      long recoveredValue162 = (recoveredValue161 & 4294967295L);
      long recoveredValue163 = (recoveredValue162 & 16L);
      int recoveredValue164 = (recoveredValue163 > 0L ? 1 : recoveredValue163 == 0L ? 0 : -1);
      joinrecoveredValue165: {
if (recoveredValue164 == 0) {
         
         break joinrecoveredValue165;
      } else {
         short recoveredValue167 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2031_;
         if (recoveredValue167 < 0) {
            
            break joinrecoveredValue165;
         } else {
            short recoveredValue169 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2031_;
            com.spire.presentation.TextFont[] recoveredValue170 = ((com.spire.presentation.packages.sprtxba)(arg1)).spr_u00A7_;
            int recoveredValue171 = recoveredValue170.length;
            if (recoveredValue169 >= recoveredValue171) {
               
               break joinrecoveredValue165;
            } else {
               com.spire.presentation.TextFont[] recoveredValue173 = ((com.spire.presentation.packages.sprtxba)(arg1)).spr_u00A7_;
               short recoveredValue174 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2031_;
               com.spire.presentation.TextFont recoveredValue175 = recoveredValue173[recoveredValue174];
               this.spr_u2022_ = recoveredValue175;
               com.spire.presentation.TriState recoveredValue176 = com.spire.presentation.TriState.TRUE;
               this.spr_u233B_ = recoveredValue176;
               
               break joinrecoveredValue165;
            }
         }
      }
      }
      long recoveredValue178 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2030_;
      long recoveredValue179 = (recoveredValue178 & 4294967295L);
      long recoveredValue180 = (recoveredValue179 & 64L);
      int recoveredValue181 = (recoveredValue180 > 0L ? 1 : recoveredValue180 == 0L ? 0 : -1);
      joinrecoveredValue182: {
if (recoveredValue181 == 0) {
         this.spr_u201D_ = java.lang.Float.intBitsToFloat(2143289344);
         
         break joinrecoveredValue182;
      } else {
         short recoveredValue184 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2013_;
         if (recoveredValue184 == -1) {
            this.spr_u201D_ = java.lang.Float.intBitsToFloat(2143289344);
            
            break joinrecoveredValue182;
         } else {
            short recoveredValue186 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2013_;
            float recoveredValue187 = (float)(recoveredValue186);
            this.spr_u201D_ = recoveredValue187;
            
            break joinrecoveredValue182;
         }
      }
      }
      short recoveredValue189 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2021_;
      joinrecoveredValue190: {
if (recoveredValue189 < 0) {
         
         break joinrecoveredValue190;
      } else {
         short recoveredValue192 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2021_;
         com.spire.presentation.TriState recoveredValue198;
         joinrecoveredValue193: {
   if (recoveredValue192 <= 0) {
            com.spire.presentation.TriState recoveredValue194 = com.spire.presentation.TriState.FALSE;
            recoveredValue198 = (com.spire.presentation.TriState)(recoveredValue194);
            break joinrecoveredValue193;
         } else {
            com.spire.presentation.TriState recoveredValue196 = com.spire.presentation.TriState.TRUE;
            recoveredValue198 = (com.spire.presentation.TriState)(recoveredValue196);
            break joinrecoveredValue193;
         }
         }
         this.spr_uFE3B_ = recoveredValue198;
         
         break joinrecoveredValue190;
      }
      }
      short recoveredValue200 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u00AC_;
      joinrecoveredValue201: {
if (recoveredValue200 < 0) {
         
         break joinrecoveredValue201;
      } else {
         short recoveredValue203 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u00AC_;
         com.spire.presentation.TriState recoveredValue209;
         joinrecoveredValue204: {
   if (recoveredValue203 <= 0) {
            com.spire.presentation.TriState recoveredValue205 = com.spire.presentation.TriState.FALSE;
            recoveredValue209 = (com.spire.presentation.TriState)(recoveredValue205);
            break joinrecoveredValue204;
         } else {
            com.spire.presentation.TriState recoveredValue207 = com.spire.presentation.TriState.TRUE;
            recoveredValue209 = (com.spire.presentation.TriState)(recoveredValue207);
            break joinrecoveredValue204;
         }
         }
         this.spr_u2018_ = recoveredValue209;
         
         break joinrecoveredValue201;
      }
      }
      long recoveredValue211 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2030_;
      long recoveredValue212 = (recoveredValue211 & 4294967295L);
      long recoveredValue213 = (recoveredValue212 & 1048576L);
      int recoveredValue214 = (recoveredValue213 > 0L ? 1 : recoveredValue213 == 0L ? 0 : -1);
      joinrecoveredValue215: {
if (recoveredValue214 == 0) {
         this.spr_u2327_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
         
         break joinrecoveredValue215;
      } else {
         short recoveredValue217 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u201D_;
         if (recoveredValue217 == -1) {
            this.spr_u2327_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
            
            break joinrecoveredValue215;
         } else {
            short recoveredValue219 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u201D_;
            float recoveredValue220 = (float)(recoveredValue219);
            float recoveredValue221 = (recoveredValue220 / 8.0F);
            double recoveredValue222 = (double)(recoveredValue221);
            this.spr_u2327_ = recoveredValue222;
            
            break joinrecoveredValue215;
         }
      }
      }
      long recoveredValue224 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2030_;
      long recoveredValue225 = (recoveredValue224 & 4294967295L);
      long recoveredValue226 = (recoveredValue225 & 2097152L);
      int recoveredValue227 = (recoveredValue226 > 0L ? 1 : recoveredValue226 == 0L ? 0 : -1);
      joinrecoveredValue228: {
if (recoveredValue227 == 0) {
         
         break joinrecoveredValue228;
      } else {
         short recoveredValue230 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2046_;
         if (recoveredValue230 == -1) {
            
            break joinrecoveredValue228;
         } else {
            
            break joinrecoveredValue228;
         }
      }
      }
      short recoveredValue233 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u203B_;
      joinrecoveredValue234: {
if (recoveredValue233 == -1) {
         
         break joinrecoveredValue234;
      } else {
         short recoveredValue236 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u203B_;
         this.spr_u21A0_ = recoveredValue236;
         
         break joinrecoveredValue234;
      }
      }
      short recoveredValue238 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_uFE3C_;
      joinrecoveredValue239: {
if (recoveredValue238 == -1) {
         
         break joinrecoveredValue239;
      } else {
         short recoveredValue241 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_uFE3C_;
         long recoveredValue242 = (long)(recoveredValue241);
         com.spire.presentation.NumberedBulletStyle recoveredValue243 = com.spire.presentation.NumberedBulletStyle.getNumberedBulletStyleFromValue((long)(recoveredValue242));
         com.spire.presentation.NumberedBulletStyle recoveredValue244 = com.spire.presentation.packages.spronca.spr_u257A__u2154_((com.spire.presentation.NumberedBulletStyle)(recoveredValue243));
         this.spr_u2020_ = recoveredValue244;
         
         break joinrecoveredValue239;
      }
      }
      joinrecoveredValue246: {
if (recoveredValue20 == 0) {
         
         break joinrecoveredValue246;
      } else {
         short recoveredValue248 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2026_;
         if (recoveredValue248 < 0) {
            short recoveredValue249 = ((com.spire.presentation.packages.sprdmca)(this)).spr_u21A0_;
            com.spire.presentation.TextBulletType recoveredValue255;
            joinrecoveredValue250: {
      if (recoveredValue249 <= 0) {
               com.spire.presentation.TextBulletType recoveredValue251 = com.spire.presentation.TextBulletType.SYMBOL;
               recoveredValue255 = (com.spire.presentation.TextBulletType)(recoveredValue251);
               break joinrecoveredValue250;
            } else {
               com.spire.presentation.TextBulletType recoveredValue253 = com.spire.presentation.TextBulletType.NUMBERED;
               recoveredValue255 = (com.spire.presentation.TextBulletType)(recoveredValue253);
               break joinrecoveredValue250;
            }
            }
            this.spr_uFE3C_ = recoveredValue255;
            
            break joinrecoveredValue246;
         } else {
            tryExitrecoveredValue257: {
      try {
               com.spire.presentation.PictureShape recoveredValue258 = ((com.spire.presentation.packages.sprdmca)(this)).spr_u2243_;
               com.spire.presentation.packages.sprmy recoveredValue259 = ((com.spire.presentation.packages.sprtxba)(arg1)).spr_u203C_;
               short recoveredValue260 = ((com.spire.presentation.packages.sprtiy)(recoveredValue12)).spr_u2026_;
               java.lang.Integer recoveredValue261 = java.lang.Integer.valueOf((int)(recoveredValue260));
               java.lang.Object recoveredValue262 = ((com.spire.presentation.packages.sprmy)(recoveredValue259)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue261));
               com.spire.presentation.packages.sprrar recoveredValue263 = (com.spire.presentation.packages.sprrar)((java.lang.Object)(recoveredValue262));
               ((com.spire.presentation.PictureShape)(recoveredValue258)).setEmbedImage((com.spire.presentation.drawing.IImageData)(recoveredValue263));
               
               break tryExitrecoveredValue257;
            } catch (com.spire.presentation.DocumentEditException recoveredValue265) {
               ((com.spire.presentation.DocumentEditException)(recoveredValue265)).printStackTrace();
               com.spire.presentation.TextBulletType recoveredValue266 = com.spire.presentation.TextBulletType.PICTURE;
               this.spr_uFE3C_ = recoveredValue266;
               
               break joinrecoveredValue246;
            }
            }
            com.spire.presentation.TextBulletType recoveredValue268 = com.spire.presentation.TextBulletType.PICTURE;
            this.spr_uFE3C_ = recoveredValue268;
            
            break joinrecoveredValue246;
         }
      }
      }
      com.spire.presentation.packages.sprmfz recoveredValue270 = ((com.spire.presentation.packages.sprozy)(arg0)).spr_u2031_;
      com.spire.presentation.packages.sprmfz recoveredValue271 = recoveredValue270;
      com.spire.presentation.PortionFormatEx recoveredValue272 = ((com.spire.presentation.packages.sprdmca)(this)).spr_u215D__u2156_();
      com.spire.presentation.PortionFormatEx recoveredValue273 = recoveredValue272;
      long recoveredValue274 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u00B6_;
      long recoveredValue275 = (recoveredValue274 & 4294967295L);
      long recoveredValue276 = (recoveredValue275 & 65536L);
      int recoveredValue277 = (recoveredValue276 > 0L ? 1 : recoveredValue276 == 0L ? 0 : -1);
      joinrecoveredValue278: {
if (recoveredValue277 == 0) {
         
         break joinrecoveredValue278;
      } else {
         short recoveredValue280 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u2022_;
         if (recoveredValue280 == -1) {
            
            break joinrecoveredValue278;
         } else {
            short recoveredValue282 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u2022_;
            com.spire.presentation.TextFont[] recoveredValue283 = ((com.spire.presentation.packages.sprtxba)(arg1)).spr_u00A7_;
            int recoveredValue284 = recoveredValue283.length;
            if (recoveredValue282 >= recoveredValue284) {
               
               break joinrecoveredValue278;
            } else {
               short recoveredValue286 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u2022_;
               if (recoveredValue286 < 0) {
                  
                  break joinrecoveredValue278;
               } else {
                  com.spire.presentation.TextFont[] recoveredValue288 = ((com.spire.presentation.packages.sprtxba)(arg1)).spr_u00A7_;
                  short recoveredValue289 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u2022_;
                  com.spire.presentation.TextFont recoveredValue290 = recoveredValue288[recoveredValue289];
                  ((com.spire.presentation.PortionFormatEx)(recoveredValue273)).spr_u2031_ = recoveredValue290;
                  
                  break joinrecoveredValue278;
               }
            }
         }
      }
      }
      long recoveredValue292 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u00B6_;
      long recoveredValue293 = (recoveredValue292 & 4294967295L);
      long recoveredValue294 = (recoveredValue293 & 131072L);
      int recoveredValue295 = (recoveredValue294 > 0L ? 1 : recoveredValue294 == 0L ? 0 : -1);
      joinrecoveredValue296: {
if (recoveredValue295 == 0) {
         
         break joinrecoveredValue296;
      } else {
         short recoveredValue298 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u203C_;
         if (recoveredValue298 == -1) {
            
            break joinrecoveredValue296;
         } else {
            short recoveredValue300 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u203C_;
            float recoveredValue301 = (float)(recoveredValue300);
            ((com.spire.presentation.PortionFormatEx)(recoveredValue273)).spr_u201C_ = recoveredValue301;
            float recoveredValue302 = ((com.spire.presentation.PortionFormatEx)(recoveredValue273)).spr_u201C_;
            int recoveredValue303 = (recoveredValue302 > 4000.0F ? 1 : recoveredValue302 == 4000.0F ? 0 : -1);
            if (recoveredValue303 > 0) {
               ((com.spire.presentation.PortionFormatEx)(recoveredValue273)).spr_u201C_ = 18.0F;
               
               break joinrecoveredValue296;
            } else {
               float recoveredValue305 = ((com.spire.presentation.PortionFormatEx)(recoveredValue273)).spr_u201C_;
               int recoveredValue306 = (recoveredValue305 > 0.0F ? 1 : recoveredValue305 == 0.0F ? 0 : -1);
               if (recoveredValue306 != 0) {
                  
                  break joinrecoveredValue296;
               } else {
                  ((com.spire.presentation.PortionFormatEx)(recoveredValue273)).spr_u201C_ = 18.0F;
                  
                  break joinrecoveredValue296;
               }
            }
         }
      }
      }
      long recoveredValue309 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u00B6_;
      long recoveredValue310 = (recoveredValue309 & 4294967295L);
      long recoveredValue311 = (recoveredValue310 & 262144L);
      int recoveredValue312 = (recoveredValue311 > 0L ? 1 : recoveredValue311 == 0L ? 0 : -1);
      joinrecoveredValue313: {
if (recoveredValue312 == 0) {
         
         break joinrecoveredValue313;
      } else {
         boolean recoveredValue315 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u2031_;
         if ((recoveredValue315 ? 1 : 0) != 0) {
            
            break joinrecoveredValue313;
         } else {
            com.spire.presentation.drawing.FillFormat recoveredValue317 = ((com.spire.presentation.PortionFormatEx)(recoveredValue273)).getFill();
            com.spire.presentation.drawing.FillFormatType recoveredValue318 = com.spire.presentation.drawing.FillFormatType.SOLID;
            ((com.spire.presentation.drawing.FillFormat)(recoveredValue317)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue318));
            com.spire.presentation.drawing.FillFormat recoveredValue319 = ((com.spire.presentation.PortionFormatEx)(recoveredValue273)).getFill();
            com.spire.presentation.drawing.ColorFormat recoveredValue320 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue319)).spr_u203C_;
            long recoveredValue321 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u2018_;
            int recoveredValue322 = (int)(recoveredValue321);
            ((com.spire.presentation.drawing.ColorFormat)(recoveredValue320)).spr_u2503__u2557_((int)(recoveredValue322), (int)(255));
            
            break joinrecoveredValue313;
         }
      }
      }
      long recoveredValue324 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u00B6_;
      long recoveredValue325 = (recoveredValue324 & 4294967295L);
      long recoveredValue326 = (recoveredValue325 & 524288L);
      int recoveredValue327 = (recoveredValue326 > 0L ? 1 : recoveredValue326 == 0L ? 0 : -1);
      joinrecoveredValue328: {
if (recoveredValue327 == 0) {
         
         break joinrecoveredValue328;
      } else {
         short recoveredValue330 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u00AE_;
         if (recoveredValue330 == -101) {
            
            break joinrecoveredValue328;
         } else {
            short recoveredValue332 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u00AE_;
            float recoveredValue333 = (float)(recoveredValue332);
            ((com.spire.presentation.PortionFormatEx)(recoveredValue273)).spr_u2046_ = recoveredValue333;
            
            break joinrecoveredValue328;
         }
      }
      }
      long recoveredValue335 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u00B6_;
      long recoveredValue336 = (recoveredValue335 & 4294967295L);
      long recoveredValue337 = (recoveredValue336 & 2097152L);
      int recoveredValue338 = (recoveredValue337 > 0L ? 1 : recoveredValue337 == 0L ? 0 : -1);
      joinrecoveredValue339: {
if (recoveredValue338 == 0) {
         
         break joinrecoveredValue339;
      } else {
         short recoveredValue341 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u201D_;
         if (recoveredValue341 == -1) {
            
            break joinrecoveredValue339;
         } else {
            short recoveredValue343 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u201D_;
            com.spire.presentation.TextFont[] recoveredValue344 = ((com.spire.presentation.packages.sprtxba)(arg1)).spr_u00A7_;
            int recoveredValue345 = recoveredValue344.length;
            if (recoveredValue343 >= recoveredValue345) {
               
               break joinrecoveredValue339;
            } else {
               com.spire.presentation.TextFont[] recoveredValue347 = ((com.spire.presentation.packages.sprtxba)(arg1)).spr_u00A7_;
               short recoveredValue348 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u201D_;
               com.spire.presentation.TextFont recoveredValue349 = recoveredValue347[recoveredValue348];
               ((com.spire.presentation.PortionFormatEx)(recoveredValue273)).spr_u2030_ = recoveredValue349;
               
               break joinrecoveredValue339;
            }
         }
      }
      }
      long recoveredValue351 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u00B6_;
      long recoveredValue352 = (recoveredValue351 & 4294967295L);
      long recoveredValue353 = (recoveredValue352 & 4194304L);
      int recoveredValue354 = (recoveredValue353 > 0L ? 1 : recoveredValue353 == 0L ? 0 : -1);
      joinrecoveredValue355: {
if (recoveredValue354 == 0) {
         
         break joinrecoveredValue355;
      } else {
         short recoveredValue357 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u201C_;
         if (recoveredValue357 == -1) {
            
            break joinrecoveredValue355;
         } else {
            
            break joinrecoveredValue355;
         }
      }
      }
      long recoveredValue360 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u00B6_;
      long recoveredValue361 = (recoveredValue360 & 8388608L);
      int recoveredValue362 = (recoveredValue361 > 0L ? 1 : recoveredValue361 == 0L ? 0 : -1);
      joinrecoveredValue363: {
if (recoveredValue362 == 0) {
         
         break joinrecoveredValue363;
      } else {
         short recoveredValue365 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u2026_;
         if (recoveredValue365 == -1) {
            
            break joinrecoveredValue363;
         } else {
            com.spire.presentation.TextFont[] recoveredValue367 = ((com.spire.presentation.packages.sprtxba)(arg1)).spr_u00A7_;
            int recoveredValue368 = recoveredValue367.length;
            short recoveredValue369 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u2026_;
            if (recoveredValue368 <= recoveredValue369) {
               
               break joinrecoveredValue363;
            } else {
               com.spire.presentation.TextFont[] recoveredValue371 = ((com.spire.presentation.packages.sprtxba)(arg1)).spr_u00A7_;
               short recoveredValue372 = ((com.spire.presentation.packages.sprmfz)(recoveredValue271)).spr_u2026_;
               com.spire.presentation.TextFont recoveredValue373 = recoveredValue371[recoveredValue372];
               ((com.spire.presentation.PortionFormatEx)(recoveredValue273)).spr_u2023_ = recoveredValue373;
               
               break joinrecoveredValue363;
            }
         }
      }
      }
      return;
   }
}
