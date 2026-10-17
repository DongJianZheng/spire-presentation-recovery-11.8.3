package com.spire.presentation;

import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprvqz;
import java.lang.reflect.InvocationTargetException;

public class ShapeStyleEx implements ISlideComponent {
   private FontCollectionIndex spr_u00A9_ = FontCollectionIndex.NONE;
   private long spr_u2019_;
   private ColorFormat spr_u00B6_;
   public static sprvqz spr_u201C_;
   private ColorFormat spr_u2018_;
   private ISlideComponent spr_u2020_;
   private ColorFormat spr_u2026_;
   private long spr_u203C_;
   private ColorFormat spr_u201D_ = new ColorFormat(this);
   private long spr_u2031_;

   @Override
   public ActiveSlide getSlide() throws Exception {
      return this.spr_u2020_ == null ? null : this.spr_u2020_.getSlide();
   }

   public void spr_u2554__u253A_/* $VF was: spr╔┺ */(ISlideComponent islidecomponent) {
      this.spr_u2020_ = islidecomponent;
   }

   public int getLineStyleIndex() {
      return (int)(this.spr_u203C_ & 4294967295L);
   }

   static {
      String[] astring = new String[3];
      boolean flag = true;
      astring[0] = "none";
      astring[1] = "minor";
      astring[2] = "major";
      spr_u201C_ = new sprvqz(astring);
   }

   public void spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr sprhfr, String s, String s1) {
      try {
         this.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1));
      } catch (IllegalAccessException illegalaccessexception) {
         illegalaccessexception.printStackTrace();
      } catch (InvocationTargetException invocationtargetexception) {
         invocationtargetexception.printStackTrace();
      } catch (InstantiationException instantiationexception) {
         instantiationexception.printStackTrace();
      }
   }

   public void setFontCollectionIndex(FontCollectionIndex fontcollectionindex) {
      this.spr_u00A9_ = fontcollectionindex;
   }

   public static ShapeStyleEx spr_u2538__u3028_/* $VF was: spr┸〨 */(ISlideComponent islidecomponent, sprhfr sprhfr, String s, String s1) throws Exception {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1)) == null) {
         return null;
      }

      ShapeStyleEx shapestyleex = new ShapeStyleEx(islidecomponent);
      shapestyleex.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrx);
      return shapestyleex;
   }

   public void setLineStyleIndex(int i) {
      this.spr_u203C_ = i & 65535;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      long[] along4 = new long[1];
      boolean flag1 = true;
      along4[0] = this.spr_u203C_;
      long[] along = along4;
      this.spr_u2022__u2154_/* $VF was: spr•⅔ */(sprhfr, "lnRef", s, this.spr_u201D_, along);
      this.spr_u203C_ = along[0];
      long[] along5 = new long[1];
      boolean flag2 = true;
      along5[0] = this.spr_u2031_;
      long[] a = along5;
      this.spr_u2022__u2154_/* $VF was: spr•⅔ */(sprhfr, "fillRef", s, this.spr_u2018_, a);
      this.spr_u2031_ = a[0];
      long[] along3 = new long[1];
      boolean flag = true;
      along3[0] = this.spr_u2019_;
      long[] ax = along3;
      this.spr_u2022__u2154_/* $VF was: spr•⅔ */(sprhfr, "effectRef", s, this.spr_u00B6_, ax);
      this.spr_u2019_ = ax[0];
      FontCollectionIndex[] afontcollectionindex1 = new FontCollectionIndex[1];
      flag1 = true;
      afontcollectionindex1[0] = this.spr_u00A9_;
      FontCollectionIndex[] axx = afontcollectionindex1;
      this.spr_u2023__u2153_/* $VF was: spr‣⅓ */(sprhfr, "fontRef", s, this.spr_u2026_, axx);
      this.spr_u00A9_ = afontcollectionindex1[0];
   }

   public void setEffectStyleIndex(long i) {
      this.spr_u2019_ = i;
   }

   public ColorFormat getFontColor() {
      return this.spr_u2026_;
   }

   public ShapeStyleEx() throws Exception {
      this.spr_u2018_ = new ColorFormat(this);
      this.spr_u00B6_ = new ColorFormat(this);
      this.spr_u2026_ = new ColorFormat(this);
   }

   public ColorFormat getEffectColor() {
      return this.spr_u00B6_;
   }

   public ColorFormat getLineColor() {
      return this.spr_u201D_;
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u2020_ == null ? null : this.spr_u2020_.getPresentation();
   }

   public ShapeStyleEx(ISlideComponent islidecomponent) throws Exception {
      this();
      this.spr_u2020_ = islidecomponent;
   }

   public short getFillStyleIndex() {
      int a = (short)((this.spr_u2031_ & 4294967295L) % 1000L);
      return (this.spr_u2031_ & 4294967295L) < 1000L ? (short)a : (short)(-a);
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
      this.spr_u250F__u2153_/* $VF was: spr┏⅓ */(sprhfr, "lnRef", s, this.spr_u201D_, this.spr_u203C_);
      this.spr_u250F__u2153_/* $VF was: spr┏⅓ */(sprhfr, "fillRef", s, this.spr_u2018_, this.spr_u2031_);
      this.spr_u250F__u2153_/* $VF was: spr┏⅓ */(sprhfr, "effectRef", s, this.spr_u00B6_, this.spr_u2019_);
      this.spr_u2529__u3028_/* $VF was: spr┩〨 */(sprhfr, "fontRef", s, this.spr_u2026_, this.spr_u00A9_);
   }

   public ColorFormat getFillColor() {
      return this.spr_u2018_;
   }

   public FontCollectionIndex getFontCollectionIndex() {
      return this.spr_u00A9_;
   }

   public void setFillStyleIndex(short i) {
      if (i < 0) {
         this.spr_u2031_ = 1000 - i;
      } else {
         this.spr_u2031_ = i;
      }
   }

   public long getEffectStyleIndex() {
      return this.spr_u2019_;
   }

   private void spr_u2529__u3028_(sprhfr targetContainer, String localName, String namespaceUri, ColorFormat colorFormat, FontCollectionIndex index) {
      sprhfr element = null;
      try {
         element = targetContainer.spr_u25A1__u253B_(localName, namespaceUri);
      } catch (IllegalAccessException exception) {
         exception.printStackTrace();
      } catch (InvocationTargetException exception) {
         exception.printStackTrace();
      } catch (InstantiationException exception) {
         exception.printStackTrace();
      }

      try {
         colorFormat.spr_u2521__u2557_(element, (String)null, false);
      } catch (IllegalAccessException exception) {
         exception.printStackTrace();
      } catch (InvocationTargetException exception) {
         exception.printStackTrace();
      } catch (InstantiationException exception) {
         exception.printStackTrace();
      }
      element.spr_u257C__u253A_("idx", "", index.getValue());
   }

   private void spr_u2023__u2153_(sprhfr sourceContainer, String localName, String namespaceUri, ColorFormat colorFormat, FontCollectionIndex[] index) {
      sprhfr element = sourceContainer.spr_u2120__u253A_(localName, namespaceUri);
      colorFormat.spr_u252A__u2547_(element, false);
      index[0] = FontCollectionIndex.getFontCollectionIndexFromValue(element.spr_u2534__u253B_(spr_u201C_, "idx", "", 0));
   }

   private void spr_u2022__u2154_(sprhfr sourceContainer, String localName, String namespaceUri, ColorFormat colorFormat, long[] index) {
      sprhfr a = sourceContainer.spr_u2120__u253A_(localName, namespaceUri);
      colorFormat.spr_u252A__u2547_(a, false);
      index[0] = a.spr_u252D__u253B_("idx", "", 0L);
   }

   private void spr_u250F__u2153_(sprhfr targetContainer, String localName, String namespaceUri, ColorFormat colorFormat, long index) {
      sprhfr element = null;
      try {
         element = targetContainer.spr_u25A1__u253B_(localName, namespaceUri);
      } catch (IllegalAccessException exception) {
         exception.printStackTrace();
      } catch (InvocationTargetException exception) {
         exception.printStackTrace();
      } catch (InstantiationException exception) {
         exception.printStackTrace();
      }

      try {
         colorFormat.spr_u2521__u2557_(element, (String)null, false);
      } catch (IllegalAccessException exception) {
         exception.printStackTrace();
      } catch (InvocationTargetException exception) {
         exception.printStackTrace();
      } catch (InstantiationException exception) {
         exception.printStackTrace();
      }
      element.spr_u257C__u253A_("idx", "", index & 4294967295L);
   }
}
