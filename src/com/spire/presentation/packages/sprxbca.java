package com.spire.presentation.packages;

import com.spire.presentation.TextFont;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.AppException;
import com.spire.presentation.Cell;
import com.spire.presentation.ClickHyperlink;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.Field;
import com.spire.presentation.FontCollectionIndex;
import com.spire.presentation.GroupShape;
import com.spire.presentation.ISlide;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.LocaleFonts;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.ParagraphPropertiesEx;
import com.spire.presentation.PlaceholderEx;
import com.spire.presentation.PlaceholderType;
import com.spire.presentation.PortionEx;
import com.spire.presentation.PortionFormatEx;
import com.spire.presentation.PptObject;
import com.spire.presentation.Presentation;
import com.spire.presentation.Shape;
import com.spire.presentation.ShapeCollection;
import com.spire.presentation.ShapeNode;
import com.spire.presentation.ShapeStyleEx;
import com.spire.presentation.TextAnchorType;
import com.spire.presentation.TextAutofitType;
import com.spire.presentation.TextHighLightingOptions;
import com.spire.presentation.TextHorizontalOverflowType;
import com.spire.presentation.TextParagraphProperties;
import com.spire.presentation.TextShapeType;
import com.spire.presentation.ShapeType;
import com.spire.presentation.TextStyle;
import com.spire.presentation.TextBulletType;
import com.spire.presentation.NumberedBulletStyle;
import com.spire.presentation.TextVerticalOverflowType;
import com.spire.presentation.TriState;
import com.spire.presentation.VerticalTextType;
import com.spire.presentation.collections.ParagraphCollection;
import com.spire.presentation.diagrams.SmartArtLayoutType;
import com.spire.presentation.drawing.ColorType;
import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.drawing.SchemeColor;
import java.awt.Color;
import java.awt.geom.Point2D;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprxbca extends PptObject implements ISlideComponent, ITextFrameProperties {
   public sprnoca spr_u2247_;
   public TextStyle spr_u222D_;
   public TriState spr_u21A1_;
   public double spr_u2328_;
   private static sprvqz spr_u232E_;
   public double spr_u222B_;
   public ParagraphCollection spr_u21C6_;
   public ISlideComponent spr_u06E9_;
   public FormatThreeD spr_u233A_;
   public int spr_u222C_;
   public sprnhca spr_u2326_;
   public static sprooaa spr_u2243_;
   public ExtensionList spr_u2327_;
   public TextAnchorType spr_u232B_;
   public sprsuja spr_u2339_;
   public float spr_u21A0_;
   public static sprvqz spr_u233B_;
   public TextVerticalOverflowType spr_u224C_;
   public double spr_u232D_;
   public sprieca spr_u222E_ ;
   public static sprvqz spr_u232C_;
   private static final double spr_u224B_ = 0.025;
   private static sprvqz spr_uFE34_;
   private TextParagraphProperties[] spr_u2042_;
   public double spr_u2030_;
   public sprugca spr_uFE3C_;
   public TextHorizontalOverflowType spr_u2023_;
   public boolean spr_u2013_;
   public sprodr spr_uFEFF__u2014_;
   public VerticalTextType spr_u00AC_;
   private static final sprusca spr_uFE3B_;
   private String spr_u203B_;
   public TriState spr_u00A7_;
   public TextAutofitType spr_u2046_ ;
   private static String[] spr_u2122_;
   public Float spr_u2021_;
   public TriState spr_u2022_;
   public sprqica spr_u00AE_;
   private static sprvqz spr_u00A9_;
   public float spr_u2019_;
   private long spr_u00B6_;
   public TriState spr_u201C_;
   public TriState spr_u2018_;
   public TriState spr_u2020_;
   public sprgeja spr_u2026_;
   public double spr_u203C_;
   public TriState spr_u201D_;
   private int spr_u2031_;

   public void spr_u2523__u3180_/* $VF was: spr┣ㆀ */(String s) throws DocumentEditException {
      try {
         this.getParagraphs().spr_u2511__u00A7_/* $VF was: spr┑§ */(s);
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   @Override
   public void setTextShapeType(TextShapeType textshapetype) {
      this.spr_u222E_.spr_u251C__u2153_/* $VF was: spr├⅓ */(textshapetype);
   }

   @Override
   public void setMarginTop(double d0) throws AppException {
      if (d0 < 0.0) {
         throw new AppException(
            sprqrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("8j\u0007l\u001ce\u0006+\u0018~\u0006\u007fUl\u0007n\u0014\u007f\u0010yU\u007f\u001dj\u001b+E%")
         );
      }

      this.spr_u222B_ = d0;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   @Override
   public void setAnchoringType(TextAnchorType textanchortype) {
      this.spr_u232B_ = textanchortype;
   }

   @Override
   public boolean getRightToLeftColumns() {
      return this.spr_u2018_ == TriState.TRUE;
   }

   public static sprxbca spr_u2538__u3028_/* $VF was: spr┸〨 */(ISlideComponent islidecomponent, sprhfr sprhfr, String s, String s1) throws DocumentEditException {
      return sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1) != null ? new sprxbca(islidecomponent, sprhfr, s, s1) : null;
   }

   @Override
   public VerticalTextType getVerticalTextType() throws Exception {
      VerticalTextType verticaltexttype = VerticalTextType.NONE;
      if (this.spr_u00AC_ != VerticalTextType.NONE) {
         verticaltexttype = this.spr_u00AC_;
         return this.spr_u00AC_;
      }

      if (this.getSlide().spr_u2327__u2154_/* $VF was: spr⌧⅔ */().length == 2 && this.spr_u06E9_ != null && this.spr_u06E9_ instanceof sprenr) {
         PlaceholderEx placeholderex = ((sprenr)this.spr_u06E9_).spr_u2042_;
         Iterator iterator = ((sprzlca)this.getSlide().spr_u2327__u2154_/* $VF was: spr⌧⅔ */()[0]).getShapes().iterator();

         while (iterator.hasNext()) {
            Object a;
            if ((a = iterator.next()) instanceof sprenr
               && placeholderex != null
               && ((sprenr)a).getPlaceholder() != null
               && placeholderex.getType() == ((sprenr)a).getPlaceholder().getType()
               && placeholderex.getIndex() == ((sprenr)a).getPlaceholder().getIndex()) {
               return ((sprenr)a).getTextFrame().getVerticalTextType();
            }
         }

         Iterator iterator1 = ((sprwmca)this.getSlide().spr_u2327__u2154_/* $VF was: spr⌧⅔ */()[1]).getShapes().iterator();

         while (iterator1.hasNext()) {
            Object a;
            if ((a = iterator1.next()) instanceof sprenr
               && placeholderex != null
               && ((sprenr)a).getPlaceholder() != null
               && placeholderex.getType() == ((sprenr)a).getPlaceholder().getType()
               && placeholderex.getIndex() == ((sprenr)a).getPlaceholder().getIndex()) {
               return ((sprenr)a).getTextFrame().getVerticalTextType();
            }
         }
      }

      return verticaltexttype;
   }

   @Override
   public void isCentered(boolean i) {
      this.spr_u00A7_ = i ? TriState.TRUE : TriState.FALSE;
   }

   @Override
   public int getColumnCount() {
      return this.spr_u222C_ < 0 ? 1 : this.spr_u222C_;
   }

   @Override
   public void setMarginLeft(double d0) throws AppException {
      if (d0 < 0.0) {
         throw new AppException(sprurr.spr_u2156__u201C_/* $VF was: spr⅖“ */("BZ}\\fU|\u001bbN|O/\\}^nOjI/OgZa\u001b?\u0015"));
      }

      this.spr_u203C_ = d0;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public TriState spr_u2515__u3028_/* $VF was: spr┕〨 */() {
      return this.spr_u00A7_;
   }

   public void spr_u2447__u25D1_/* $VF was: spr⑇◑ */(float f) {
      this.spr_u232D_ = f;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   @Override
   public ParagraphCollection getParagraphs() {
      return this.spr_u21C6_;
   }

   public static sprqgp spr_u2511__u3028_/* $VF was: spr┑〨 */(
      GraphicFrame graphicframe, sprgeja sprgeja, float f, float f1, float f2, float f3, VerticalTextType verticaltexttype, float f4, sprenr sprenr
   ) {
      return spr_u253E__u3028_/* $VF was: spr┾〨 */(graphicframe, sprgeja, f, f1, f2, f3, verticaltexttype, f4, sprenr, false);
   }

   @Override
   public double getMarginBottom() {
      if (Double.isNaN(this.spr_u2328_) && this.spr_u06E9_ instanceof sprenr) {
         Shape[] ashape = ((ShapeNode)this.spr_u06E9_).spr_u2510__u253F_/* $VF was: spr┐┿ */();
         sprxbca[] asprxbca = null;
         sprxbca[][] asprxbca2 = new sprxbca[1][];
         boolean flag = true;
         asprxbca2[0] = asprxbca;
         sprxbca[][] asprxbca1 = asprxbca2;
         this.spr_u2328_ = this.spr_u2580__u3028_/* $VF was: spr▀〨 */(ashape, asprxbca1)[3];
      }

      return this.spr_u2328_;
   }

   public float[] spr_u2580__u3028_/* $VF was: spr▀〨 */(Shape[] ashape, sprxbca[][] asprxbca) {
      float f = Float.NaN;
      float f1 = Float.NaN;
      float f2 = Float.NaN;
      float f3 = Float.NaN;
      sprxbca[] asprxbca1;
      if (ashape.length == 0) {
         asprxbca1 = null;
      } else {
         asprxbca1 = new sprxbca[ashape.length];
         boolean flag1 = true;
      }

      asprxbca[0] = asprxbca1;

      int a;
      for (int j = a = 0; j < ashape.length; j = ++a) {
         sprxbca sprxbca = null;
         ShapeNode ax;
         sprxbca sprxbcax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ashape[a], ShapeNode.class)) instanceof sprenr) {
            sprxbcax = sprxbca = ((sprenr)ax).spr_u2557__u253F_/* $VF was: spr╗┿ */();
         } else {
            if (ax instanceof spremr) {
               sprxbca = ((spremr)ax).spr_u2030__u2540_/* $VF was: spr‰╀ */();
            }

            sprxbcax = sprxbca;
         }

         if (sprxbcax != null) {
            asprxbca[0][a] = sprxbca;
            if (Float.isNaN(f)) {
               f = (float)sprxbca.spr_u203C_;
            }

            if (Float.isNaN(f1)) {
               f1 = (float)sprxbca.spr_u222B_;
            }

            if (Float.isNaN(f2)) {
               f2 = (float)sprxbca.spr_u2030_;
            }

            if (Float.isNaN(f3)) {
               f3 = (float)sprxbca.spr_u2328_;
            }
         }
      }

      if (Float.isNaN(f + f1 + f2 + f3)) {
         if (Float.isNaN(f)) {
            f = 7.2F;
         }

         if (Float.isNaN(f1)) {
            f1 = 3.6F;
         }

         if (Float.isNaN(f2)) {
            f2 = 7.2F;
         }

         if (Float.isNaN(f3)) {
            f3 = 3.6F;
         }
      }

      float[] afloat = new float[4];
      boolean flag = true;
      afloat[0] = f;
      afloat[1] = f1;
      afloat[2] = f2;
      afloat[3] = f3;
      return afloat;
   }

   public void spr_u2515__u253B_/* $VF was: spr┕┻ */() {
   }

   @Override
   public void setColumnCount(int i) {
      this.spr_u222C_ = i;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   @Override
   public PortionEx getTextRange() {
      return this.spr_u257D__u3028_/* $VF was: spr╽〨 */() != null && this.spr_u257D__u3028_/* $VF was: spr╽〨 */().getFirstTextRange() != null
         ? this.spr_u257D__u3028_/* $VF was: spr╽〨 */().getFirstTextRange()
         : null;
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u06E9_ != null ? this.spr_u06E9_.getPresentation() : null;
   }

   public void spr_u257F__u322E__u20DE_/* $VF was: spr╿㈮⃞ */(sprqjy sprqjy) throws Exception {
      if (sprqjy != null && sprqjy.spr_u201D_.size() > 0) {
         int[] aint13 = new int[this.getParagraphs().getCount()];
         int j5 = 1;
         int[] aint = aint13;

         int a;
         for (int l4 = a = 0; l4 < aint.length; l4 = a) {
            ParagraphCollection paragraphcollection = this.getParagraphs();
            int i5 = a;
            j5 = paragraphcollection.get(a).spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length() + 1;
            a++;
            aint[i5] = j5;
         }

         Iterator iterator = sprqjy.spr_u201D_.iterator();

         while (iterator.hasNext()) {
            sprtwr ax;
            switch ((ax = (sprtwr)iterator.next()).spr_u2339__u2543_/* $VF was: spr⌹╃ */()) {
               case 4056:

                  int i2 = ((sprnry)ax).spr_u25A6_/* $VF was: spr▦ */();
                  int j3 = 0;
                  int k4 = 0;
                  aint13 = new int[1];
                  boolean flag5 = true;
                  aint13[0] = j3;
                  int[] aint7 = aint13;
                  aint13 = new int[1];
                  flag5 = true;
                  aint13[0] = k4;
                  int[] aint12 = aint13;
                  this.spr_u00AE__u322E__u20DE_/* $VF was: spr®㈮⃞ */(aint, i2 + 1, aint7, aint12);
                  j3 = aint7[0];
                  k4 = aint12[0];
                  aint7[0] = j3;
                  aint12[0] = k4;
                  this.spr_u00AE__u322E__u20DE_/* $VF was: spr®㈮⃞ */(aint, i2, aint7, aint12);
                  j3 = aint7[0];
                  k4 = aint13[0];
                  this.getParagraphs().get(j3).getTextRanges().get(k4).spr_u251F__u2156_/* $VF was: spr┟⅖ */(Field.spr_u00B6_);
                  break;
               case 4087:
                  int l1 = ((sprhdz)ax).spr_u25A6_/* $VF was: spr▦ */();
                  int i3 = 0;
                  int j4 = 0;
                  aint13 = new int[1];
                  boolean flag4 = true;
                  aint13[0] = i3;
                  int[] aint6 = aint13;
                  aint13 = new int[1];
                  flag4 = true;
                  aint13[0] = j4;
                  int[] aint11 = aint13;
                  this.spr_u00AE__u322E__u20DE_/* $VF was: spr®㈮⃞ */(aint, l1 + 1, aint6, aint11);
                  i3 = aint6[0];
                  j4 = aint11[0];
                  aint6[0] = i3;
                  aint11[0] = j4;
                  this.spr_u00AE__u322E__u20DE_/* $VF was: spr®㈮⃞ */(aint, l1, aint6, aint11);
                  i3 = aint6[0];
                  j4 = aint13[0];
                  this.getParagraphs()
                     .get(i3)
                     .getTextRanges()
                     .get(j4)
                     .spr_u251F__u2156_/* $VF was: spr┟⅖ */(Field.spr_u2042__u322C__u20DD_/* $VF was: spr⁂㈬⃝ */(((sprhdz)ax).spr_u233B__u2590_/* $VF was: spr⌻▐ */() & 255));
                  break;
               case 4088:
                  int k1 = ((sprwvy)ax).spr_u25A6_/* $VF was: spr▦ */();
                  int l2 = 0;
                  int i4 = 0;
                  aint13 = new int[1];
                  boolean flag3 = true;
                  aint13[0] = l2;
                  int[] aint5 = aint13;
                  aint13 = new int[1];
                  flag3 = true;
                  aint13[0] = i4;
                  int[] aint10 = aint13;
                  this.spr_u00AE__u322E__u20DE_/* $VF was: spr®㈮⃞ */(aint, k1 + 1, aint5, aint10);
                  l2 = aint5[0];
                  i4 = aint10[0];
                  aint5[0] = l2;
                  aint10[0] = i4;
                  this.spr_u00AE__u322E__u20DE_/* $VF was: spr®㈮⃞ */(aint, k1, aint5, aint10);
                  l2 = aint5[0];
                  i4 = aint13[0];
                  this.getParagraphs().get(l2).getTextRanges().get(i4).spr_u251F__u2156_/* $VF was: spr┟⅖ */(Field.spr_u201C_);
                  break;
               case 4089:
                  int j1 = ((sprfez)ax).spr_u25A6_/* $VF was: spr▦ */();
                  int k2 = 0;
                  int l3 = 0;
                  aint13 = new int[1];
                  boolean flag2 = true;
                  aint13[0] = k2;
                  int[] aint4 = aint13;
                  aint13 = new int[1];
                  flag2 = true;
                  aint13[0] = l3;
                  int[] aint9 = aint13;
                  this.spr_u00AE__u322E__u20DE_/* $VF was: spr®㈮⃞ */(aint, j1 + 1, aint4, aint9);
                  k2 = aint4[0];
                  l3 = aint9[0];
                  aint4[0] = k2;
                  aint9[0] = l3;
                  this.spr_u00AE__u322E__u20DE_/* $VF was: spr®㈮⃞ */(aint, j1, aint4, aint9);
                  k2 = aint4[0];
                  l3 = aint13[0];
                  this.getParagraphs().get(k2).getTextRanges().get(l3).spr_u251F__u2156_/* $VF was: spr┟⅖ */(Field.spr_u2026_);
                  break;
               case 4090:
                  int i1 = ((sprfdz)ax).spr_u25A6_/* $VF was: spr▦ */();
                  int j2 = 0;
                  int k3 = 0;
                  aint13 = new int[1];
                  boolean flag1 = true;
                  aint13[0] = j2;
                  int[] aint3 = aint13;
                  aint13 = new int[1];
                  flag1 = true;
                  aint13[0] = k3;
                  int[] aint8 = aint13;
                  this.spr_u00AE__u322E__u20DE_/* $VF was: spr®㈮⃞ */(aint, i1 + 1, aint3, aint8);
                  j2 = aint3[0];
                  k3 = aint8[0];
                  aint3[0] = j2;
                  aint8[0] = k3;
                  this.spr_u00AE__u322E__u20DE_/* $VF was: spr®㈮⃞ */(aint, i1, aint3, aint8);
                  j2 = aint3[0];
                  k3 = aint13[0];
                  this.getParagraphs().get(j2).getTextRanges().get(k3).spr_u251F__u2156_/* $VF was: spr┟⅖ */(Field.spr_u2031_);
                  break;
               case 4117:
                  int j = ((sprzly)ax).spr_u25A6_/* $VF was: spr▦ */();
                  int k = 0;
                  int l = 0;
                  aint13 = new int[1];
                  boolean flag = true;
                  aint13[0] = k;
                  int[] aint1 = aint13;
                  aint13 = new int[1];
                  flag = true;
                  aint13[0] = l;
                  int[] axx = aint13;
                  this.spr_u00AE__u322E__u20DE_/* $VF was: spr®㈮⃞ */(aint, j + 1, aint1, axx);
                  k = aint1[0];
                  l = axx[0];
                  aint1[0] = k;
                  axx[0] = l;
                  this.spr_u00AE__u322E__u20DE_/* $VF was: spr®㈮⃞ */(aint, j, aint1, axx);
                  k = aint1[0];
                  l = aint13[0];
                  this.getParagraphs().get(k).getTextRanges().get(l).spr_u251F__u2156_/* $VF was: spr┟⅖ */(Field.spr_u2523__u322D__u20DF_/* $VF was: spr┣㈭⃟ */(((sprzly)ax).spr_u2026_));
            }
         }
      }
   }

   static {
      String[] astring6 = new String[3];
      boolean flag = true;
      astring6[0] = "noAutofit";
      astring6[1] = "normAutofit";
      astring6[2] = "spAutoFit";
      spr_u2122_ = astring6;
      String[] astring = new String[3];
      boolean flag1 = true;
      astring[0] = "overflow";
      astring[1] = "ellipsis";
      astring[2] = "clip";
      spr_u232E_ = new sprvqz(astring);
      String[] astring1 = new String[2];
      flag1 = true;
      astring1[0] = "overflow";
      astring1[1] = "clip";
      spr_uFE34_ = new sprvqz(astring1);
      String[] astring2 = new String[2];
      flag1 = true;
      astring2[0] = "none";
      astring2[1] = "square";
      spr_u00A9_ = new sprvqz(astring2);
      String[] astring3 = new String[5];
      flag1 = true;
      astring3[0] = "t";
      astring3[1] = "ctr";
      astring3[2] = "b";
      astring3[3] = "just";
      astring3[4] = "dist";
      spr_u233B_ = new sprvqz(astring3);
      String[] astring4 = new String[7];
      flag1 = true;
      astring4[0] = "horz";
      astring4[1] = "vert";
      astring4[2] = "vert270";
      astring4[3] = "wordArtVert";
      astring4[4] = "eaVert";
      astring4[5] = "mongolianVert";
      astring4[6] = "wordArtVertRtl";
      spr_u232C_ = new sprvqz(astring4);
      recovery.build.EnumBase[] aenum = new recovery.build.EnumBase[34];
      flag1 = true;
      aenum[0] = PlaceholderType.TITLE;
      aenum[1] = sprmdca.spr_u2031_;
      aenum[2] = PlaceholderType.CENTERED_TITLE;
      aenum[3] = sprmdca.spr_u2031_;
      aenum[4] = PlaceholderType.BODY;
      aenum[5] = sprmdca.spr_u2020_;
      aenum[6] = PlaceholderType.SUBTITLE;
      aenum[7] = sprmdca.spr_u2020_;
      aenum[8] = PlaceholderType.OBJECT;
      aenum[9] = sprmdca.spr_u2020_;
      aenum[10] = PlaceholderType.CHART;
      aenum[11] = sprmdca.spr_u2020_;
      aenum[12] = PlaceholderType.TABLE;
      aenum[13] = sprmdca.spr_u2020_;
      aenum[14] = PlaceholderType.CLIP_ART;
      aenum[15] = sprmdca.spr_u2020_;
      aenum[16] = PlaceholderType.DIAGRAM;
      aenum[17] = sprmdca.spr_u2020_;
      aenum[18] = PlaceholderType.MEDIA;
      aenum[19] = sprmdca.spr_u2020_;
      aenum[20] = PlaceholderType.SLIDE_IMAGE;
      aenum[21] = sprmdca.spr_u2020_;
      aenum[22] = PlaceholderType.PICTURE;
      aenum[23] = sprmdca.spr_u2020_;
      aenum[24] = PlaceholderType.DATE_AND_TIME;
      aenum[25] = sprmdca.spr_u2018_;
      aenum[26] = PlaceholderType.SLIDE_NUMBER;
      aenum[27] = sprmdca.spr_u2018_;
      aenum[28] = PlaceholderType.FOOTER;
      aenum[29] = sprmdca.spr_u2018_;
      aenum[30] = PlaceholderType.HEADER;
      aenum[31] = sprmdca.spr_u2018_;
      aenum[32] = PlaceholderType.NONE;
      aenum[33] = sprmdca.spr_u2018_;
      spr_u2243_ = new sprooaa(aenum);
      String[] astring5 = new String[3];
      flag1 = true;
      astring5[0] = "noAutofit";
      astring5[1] = "normAutofit";
      astring5[2] = "spAutoFit";
      spr_uFE3B_ = new sprusca(astring5);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void spr_u2510__u3028_(com.spire.presentation.packages.sprzmz arg0, com.spire.presentation.packages.sprokz arg1, com.spire.presentation.packages.sprokz arg2) throws com.spire.presentation.AppException, java.lang.IllegalAccessException, java.lang.InstantiationException, java.lang.reflect.InvocationTargetException {
      com.spire.presentation.TextAnchorType recoveredValue0 = com.spire.presentation.TextAnchorType.NONE;
      ((com.spire.presentation.packages.sprxbca)(this)).setAnchoringType((com.spire.presentation.TextAnchorType)(recoveredValue0));
      ((com.spire.presentation.packages.sprxbca)(this)).isCentered((boolean)(((1 & 1) != 0)));
      com.spire.presentation.TriState recoveredValue1 = com.spire.presentation.TriState.TRUE;
      ((com.spire.presentation.packages.sprxbca)(this)).spr_u00A7_ = recoveredValue1;
      com.spire.presentation.TriState recoveredValue2 = com.spire.presentation.TriState.NULL;
      ((com.spire.presentation.packages.sprxbca)(this)).spr_u2020_ = recoveredValue2;
      com.spire.presentation.TriState recoveredValue3 = com.spire.presentation.TriState.NULL;
      ((com.spire.presentation.packages.sprxbca)(this)).spr_u2018_ = recoveredValue3;
      com.spire.presentation.collections.ParagraphCollection recoveredValue4 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
      ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue4)).clear();
      com.spire.presentation.packages.sprwvn recoveredValue6 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue7 = recoveredValue6;
      joinrecoveredValue8: {
if (arg1 == null) {
         
         break joinrecoveredValue8;
      } else {
         com.spire.presentation.packages.sprokz recoveredValue10 = ((com.spire.presentation.packages.sprokz)(arg1)).spr_u246B__u2592_();
         joinrecoveredValue11: {
   if (recoveredValue10 == null) {
            
            break joinrecoveredValue11;
         } else {
            com.spire.presentation.packages.sprokz recoveredValue13 = ((com.spire.presentation.packages.sprokz)(arg1)).spr_u246B__u2592_();
            int recoveredValue14 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue7), (java.lang.Object)(recoveredValue13));
            
            break joinrecoveredValue11;
         }
         }
         int recoveredValue16 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue7), (java.lang.Object)(arg1));
         
         break joinrecoveredValue8;
      }
      }
      joinrecoveredValue18: {
if (arg2 == null) {
         
         break joinrecoveredValue18;
      } else {
         com.spire.presentation.packages.sprokz recoveredValue20 = ((com.spire.presentation.packages.sprokz)(arg2)).spr_u246B__u2592_();
         joinrecoveredValue21: {
   if (recoveredValue20 == null) {
            
            break joinrecoveredValue21;
         } else {
            com.spire.presentation.packages.sprokz recoveredValue23 = ((com.spire.presentation.packages.sprokz)(arg2)).spr_u246B__u2592_();
            int recoveredValue24 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue7), (java.lang.Object)(recoveredValue23));
            
            break joinrecoveredValue21;
         }
         }
         int recoveredValue26 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue7), (java.lang.Object)(arg2));
         
         break joinrecoveredValue18;
      }
      }
      java.util.Iterator recoveredValue28 = ((java.lang.Iterable)(recoveredValue7)).iterator();
      java.util.Iterator recoveredValue29 = recoveredValue28;
      looprecoveredValue30: while (true) {
         boolean recoveredValue31 = ((java.util.Iterator)(recoveredValue29)).hasNext();
         if ((recoveredValue31 ? 1 : 0) == 0) {
            try {
               ((com.spire.presentation.packages.sprxbca)(this)).spr_u253C__u3027_((com.spire.presentation.packages.sprzmz)(arg0), (com.spire.presentation.packages.sprwvn)(recoveredValue7), (int)(0));
               return;
            } catch (com.spire.presentation.DocumentEditException recoveredValue32) {
               ((com.spire.presentation.DocumentEditException)(recoveredValue32)).printStackTrace();
               return;
            }
         } else {
            java.lang.Object recoveredValue33 = ((java.util.Iterator)(recoveredValue29)).next();
            com.spire.presentation.packages.sprokz recoveredValue34 = (com.spire.presentation.packages.sprokz)((java.lang.Object)(recoveredValue33));
            com.spire.presentation.packages.sprokz recoveredValue35 = recoveredValue34;
            com.spire.presentation.packages.sprioz recoveredValue36 = ((com.spire.presentation.packages.sprokz)(recoveredValue34)).spr_u2582__u2592_();
            if (recoveredValue36 == null) {
               com.spire.presentation.packages.sprsnz recoveredValue37 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
               if (recoveredValue37 == null) {
                  continue looprecoveredValue30;
               } else {
                  com.spire.presentation.packages.sprsnz recoveredValue38 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                  com.spire.presentation.TriState recoveredValue39 = ((com.spire.presentation.packages.sprsnz)(recoveredValue38)).spr_u2542__u2592_();
                  com.spire.presentation.TriState recoveredValue40 = com.spire.presentation.TriState.NULL;
                  if (((java.lang.Object)(recoveredValue39)) == ((java.lang.Object)(recoveredValue40))) {
                     continue looprecoveredValue30;
                  } else {
                     com.spire.presentation.packages.sprsnz recoveredValue41 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                     com.spire.presentation.TriState recoveredValue42 = ((com.spire.presentation.packages.sprsnz)(recoveredValue41)).spr_u2542__u2592_();
                     ((com.spire.presentation.packages.sprxbca)(this)).spr_u2020_ = recoveredValue42;
                     continue looprecoveredValue30;
                  }
               }
            } else {
               com.spire.presentation.packages.sprioz recoveredValue43 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u2582__u2592_();
               double recoveredValue44 = ((com.spire.presentation.packages.sprioz)(recoveredValue43)).spr_u2584__u2592_();
               boolean recoveredValue45 = java.lang.Double.isNaN((double)(recoveredValue44));
               joinrecoveredValue46: {
         if ((recoveredValue45 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue46;
               } else {
                  com.spire.presentation.packages.sprioz recoveredValue48 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u2582__u2592_();
                  double recoveredValue49 = ((com.spire.presentation.packages.sprioz)(recoveredValue48)).spr_u2584__u2592_();
                  float recoveredValue50 = (float)(recoveredValue49);
                  double recoveredValue51 = (double)(recoveredValue50);
                  ((com.spire.presentation.packages.sprxbca)(this)).setMarginBottom((double)(recoveredValue51));
                  
                  break joinrecoveredValue46;
               }
               }
               com.spire.presentation.packages.sprioz recoveredValue53 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u2582__u2592_();
               double recoveredValue54 = ((com.spire.presentation.packages.sprioz)(recoveredValue53)).spr_u2533__u2593_();
               boolean recoveredValue55 = java.lang.Double.isNaN((double)(recoveredValue54));
               joinrecoveredValue56: {
         if ((recoveredValue55 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue56;
               } else {
                  com.spire.presentation.packages.sprioz recoveredValue58 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u2582__u2592_();
                  double recoveredValue59 = ((com.spire.presentation.packages.sprioz)(recoveredValue58)).spr_u2533__u2593_();
                  float recoveredValue60 = (float)(recoveredValue59);
                  double recoveredValue61 = (double)(recoveredValue60);
                  ((com.spire.presentation.packages.sprxbca)(this)).setMarginTop((double)(recoveredValue61));
                  
                  break joinrecoveredValue56;
               }
               }
               com.spire.presentation.packages.sprioz recoveredValue63 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u2582__u2592_();
               double recoveredValue64 = ((com.spire.presentation.packages.sprioz)(recoveredValue63)).spr_u2543__u2592_();
               boolean recoveredValue65 = java.lang.Double.isNaN((double)(recoveredValue64));
               joinrecoveredValue66: {
         if ((recoveredValue65 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue66;
               } else {
                  com.spire.presentation.packages.sprioz recoveredValue68 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u2582__u2592_();
                  double recoveredValue69 = ((com.spire.presentation.packages.sprioz)(recoveredValue68)).spr_u2543__u2592_();
                  float recoveredValue70 = (float)(recoveredValue69);
                  double recoveredValue71 = (double)(recoveredValue70);
                  ((com.spire.presentation.packages.sprxbca)(this)).setMarginLeft((double)(recoveredValue71));
                  
                  break joinrecoveredValue66;
               }
               }
               com.spire.presentation.packages.sprioz recoveredValue73 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u2582__u2592_();
               double recoveredValue74 = ((com.spire.presentation.packages.sprioz)(recoveredValue73)).spr_u252A__u2592_();
               boolean recoveredValue75 = java.lang.Double.isNaN((double)(recoveredValue74));
               joinrecoveredValue76: {
         if ((recoveredValue75 ? 1 : 0) != 0) {
                  
                  break joinrecoveredValue76;
               } else {
                  com.spire.presentation.packages.sprioz recoveredValue78 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u2582__u2592_();
                  double recoveredValue79 = ((com.spire.presentation.packages.sprioz)(recoveredValue78)).spr_u252A__u2592_();
                  float recoveredValue80 = (float)(recoveredValue79);
                  double recoveredValue81 = (double)(recoveredValue80);
                  ((com.spire.presentation.packages.sprxbca)(this)).setMarginRight((double)(recoveredValue81));
                  
                  break joinrecoveredValue76;
               }
               }
               int[] recoveredValue83 = com.spire.presentation.packages.sprlaca.spr_u2018_;
               com.spire.presentation.packages.sprioz recoveredValue84 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u2582__u2592_();
               com.spire.presentation.packages.sprfqz recoveredValue85 = ((com.spire.presentation.packages.sprioz)(recoveredValue84)).spr_u2476__u2594_();
               int recoveredValue86 = ((com.spire.presentation.packages.sprfqz)(recoveredValue85)).ordinal();
               int recoveredValue87 = recoveredValue83[recoveredValue86];
               switch ((int)(recoveredValue87)) {
                  case 1: {
                  com.spire.presentation.packages.sprxbca recoveredValue88 = (com.spire.presentation.packages.sprxbca)(this);
                  looprecoveredValue89: while (true) {
                     if (0 != 0) {
                        com.spire.presentation.packages.sprxbca recoveredValue90 = (com.spire.presentation.packages.sprxbca)(recoveredValue88);
                        recoveredValue88 = recoveredValue90;
                        continue looprecoveredValue89;
                     } else {
                        com.spire.presentation.TextAnchorType recoveredValue91 = com.spire.presentation.TextAnchorType.BOTTOM;
                        ((com.spire.presentation.packages.sprxbca)(recoveredValue88)).setAnchoringType((com.spire.presentation.TextAnchorType)(recoveredValue91));
                        com.spire.presentation.packages.sprsnz recoveredValue92 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                        if (recoveredValue92 == null) {
                           continue looprecoveredValue30;
                        } else {
                           com.spire.presentation.packages.sprsnz recoveredValue93 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                           com.spire.presentation.TriState recoveredValue94 = ((com.spire.presentation.packages.sprsnz)(recoveredValue93)).spr_u2542__u2592_();
                           com.spire.presentation.TriState recoveredValue95 = com.spire.presentation.TriState.NULL;
                           if (((java.lang.Object)(recoveredValue94)) == ((java.lang.Object)(recoveredValue95))) {
                              continue looprecoveredValue30;
                           } else {
                              com.spire.presentation.packages.sprsnz recoveredValue96 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                              com.spire.presentation.TriState recoveredValue97 = ((com.spire.presentation.packages.sprsnz)(recoveredValue96)).spr_u2542__u2592_();
                              ((com.spire.presentation.packages.sprxbca)(this)).spr_u2020_ = recoveredValue97;
                              continue looprecoveredValue30;
                           }
                        }
                     }
                  }
                  }
                  case 2: {
                  com.spire.presentation.TextAnchorType recoveredValue98 = com.spire.presentation.TextAnchorType.TOP;
                  ((com.spire.presentation.packages.sprxbca)(this)).setAnchoringType((com.spire.presentation.TextAnchorType)(recoveredValue98));
                  com.spire.presentation.packages.sprsnz recoveredValue99 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                  if (recoveredValue99 == null) {
                     continue looprecoveredValue30;
                  } else {
                     com.spire.presentation.packages.sprsnz recoveredValue100 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                     com.spire.presentation.TriState recoveredValue101 = ((com.spire.presentation.packages.sprsnz)(recoveredValue100)).spr_u2542__u2592_();
                     com.spire.presentation.TriState recoveredValue102 = com.spire.presentation.TriState.NULL;
                     if (((java.lang.Object)(recoveredValue101)) == ((java.lang.Object)(recoveredValue102))) {
                        continue looprecoveredValue30;
                     } else {
                        com.spire.presentation.packages.sprsnz recoveredValue103 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                        com.spire.presentation.TriState recoveredValue104 = ((com.spire.presentation.packages.sprsnz)(recoveredValue103)).spr_u2542__u2592_();
                        ((com.spire.presentation.packages.sprxbca)(this)).spr_u2020_ = recoveredValue104;
                        continue looprecoveredValue30;
                     }
                  }
                  }
                  case 3: {
                  com.spire.presentation.TextAnchorType recoveredValue105 = com.spire.presentation.TextAnchorType.JUSTIFIED;
                  ((com.spire.presentation.packages.sprxbca)(this)).setAnchoringType((com.spire.presentation.TextAnchorType)(recoveredValue105));
                  com.spire.presentation.packages.sprsnz recoveredValue106 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                  if (recoveredValue106 == null) {
                     continue looprecoveredValue30;
                  } else {
                     com.spire.presentation.packages.sprsnz recoveredValue107 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                     com.spire.presentation.TriState recoveredValue108 = ((com.spire.presentation.packages.sprsnz)(recoveredValue107)).spr_u2542__u2592_();
                     com.spire.presentation.TriState recoveredValue109 = com.spire.presentation.TriState.NULL;
                     if (((java.lang.Object)(recoveredValue108)) == ((java.lang.Object)(recoveredValue109))) {
                        continue looprecoveredValue30;
                     } else {
                        com.spire.presentation.packages.sprsnz recoveredValue110 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                        com.spire.presentation.TriState recoveredValue111 = ((com.spire.presentation.packages.sprsnz)(recoveredValue110)).spr_u2542__u2592_();
                        ((com.spire.presentation.packages.sprxbca)(this)).spr_u2020_ = recoveredValue111;
                        continue looprecoveredValue30;
                     }
                  }
                  }
                  case 4: {
                  com.spire.presentation.TextAnchorType recoveredValue112 = com.spire.presentation.TextAnchorType.CENTER;
                  ((com.spire.presentation.packages.sprxbca)(this)).setAnchoringType((com.spire.presentation.TextAnchorType)(recoveredValue112));
                  com.spire.presentation.packages.sprsnz recoveredValue113 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                  if (recoveredValue113 == null) {
                     continue looprecoveredValue30;
                  } else {
                     com.spire.presentation.packages.sprsnz recoveredValue114 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                     com.spire.presentation.TriState recoveredValue115 = ((com.spire.presentation.packages.sprsnz)(recoveredValue114)).spr_u2542__u2592_();
                     com.spire.presentation.TriState recoveredValue116 = com.spire.presentation.TriState.NULL;
                     if (((java.lang.Object)(recoveredValue115)) == ((java.lang.Object)(recoveredValue116))) {
                        continue looprecoveredValue30;
                     } else {
                        com.spire.presentation.packages.sprsnz recoveredValue117 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                        com.spire.presentation.TriState recoveredValue118 = ((com.spire.presentation.packages.sprsnz)(recoveredValue117)).spr_u2542__u2592_();
                        ((com.spire.presentation.packages.sprxbca)(this)).spr_u2020_ = recoveredValue118;
                        continue looprecoveredValue30;
                     }
                  }
                  }
                  default: {
                  com.spire.presentation.packages.sprsnz recoveredValue119 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                  if (recoveredValue119 == null) {
                     continue looprecoveredValue30;
                  } else {
                     com.spire.presentation.packages.sprsnz recoveredValue120 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                     com.spire.presentation.TriState recoveredValue121 = ((com.spire.presentation.packages.sprsnz)(recoveredValue120)).spr_u2542__u2592_();
                     com.spire.presentation.TriState recoveredValue122 = com.spire.presentation.TriState.NULL;
                     if (((java.lang.Object)(recoveredValue121)) == ((java.lang.Object)(recoveredValue122))) {
                        continue looprecoveredValue30;
                     } else {
                        com.spire.presentation.packages.sprsnz recoveredValue123 = ((com.spire.presentation.packages.sprokz)(recoveredValue35)).spr_u25A5__u253A_();
                        com.spire.presentation.TriState recoveredValue124 = ((com.spire.presentation.packages.sprsnz)(recoveredValue123)).spr_u2542__u2592_();
                        ((com.spire.presentation.packages.sprxbca)(this)).spr_u2020_ = recoveredValue124;
                        continue looprecoveredValue30;
                     }
                  }
                  }
               }
            }
         }
      }
   }


   public void spr_u2578__u3027_/* $VF was: spr╸〧 */(sprxbca sprxbca) throws DocumentEditException {
      this.spr_u2517__u3028_/* $VF was: spr┗〨 */(sprxbca);
      this.spr_u250E__u3028_/* $VF was: spr┎〨 */(sprxbca);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u25A8__u3028_(float arg0, float arg1, com.spire.presentation.packages.sprsxba arg2, com.spire.presentation.packages.spraeca arg3) throws java.lang.Exception {
      com.spire.presentation.VerticalTextType recoveredValue0 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u2520__u3028_();
      com.spire.presentation.VerticalTextType recoveredValue1 = recoveredValue0;
      com.spire.presentation.VerticalTextType recoveredValue2 = com.spire.presentation.VerticalTextType.VERTICAL;
      float recoveredValue20;
      float recoveredValue21;
      joinrecoveredValue3: {
if (((java.lang.Object)(recoveredValue0)) == ((java.lang.Object)(recoveredValue2))) {
         float recoveredValue4 = arg1;
         float recoveredValue5 = arg0;
         recoveredValue20 = (float)(recoveredValue4);
recoveredValue21 = (float)(recoveredValue5);
         break joinrecoveredValue3;
      } else {
         com.spire.presentation.VerticalTextType recoveredValue7 = com.spire.presentation.VerticalTextType.VERTICAL_270;
         if (((java.lang.Object)(recoveredValue1)) == ((java.lang.Object)(recoveredValue7))) {
            float recoveredValue8 = arg1;
            float recoveredValue9 = arg0;
            recoveredValue20 = (float)(recoveredValue8);
recoveredValue21 = (float)(recoveredValue9);
            break joinrecoveredValue3;
         } else {
            com.spire.presentation.VerticalTextType recoveredValue11 = com.spire.presentation.VerticalTextType.EAST_ASIAN_VERTICAL;
            if (((java.lang.Object)(recoveredValue1)) == ((java.lang.Object)(recoveredValue11))) {
               float recoveredValue12 = arg1;
               float recoveredValue13 = arg0;
               recoveredValue20 = (float)(recoveredValue12);
recoveredValue21 = (float)(recoveredValue13);
               break joinrecoveredValue3;
            } else {
               com.spire.presentation.VerticalTextType recoveredValue15 = com.spire.presentation.VerticalTextType.MONGOLIAN_VERTICAL;
               if (((java.lang.Object)(recoveredValue1)) != ((java.lang.Object)(recoveredValue15))) {
                  recoveredValue20 = (float)(arg0);
recoveredValue21 = (float)(arg1);
                  break joinrecoveredValue3;
               } else {
                  float recoveredValue17 = arg1;
                  float recoveredValue18 = arg0;
                  recoveredValue20 = (float)(recoveredValue17);
recoveredValue21 = (float)(recoveredValue18);
                  break joinrecoveredValue3;
               }
            }
         }
      }
      }
      java.lang.Object recoveredValue22 = null;
      java.lang.Object recoveredValue23 = null;
      com.spire.presentation.FontCollectionIndex recoveredValue24 = com.spire.presentation.FontCollectionIndex.NONE;
      com.spire.presentation.FontCollectionIndex recoveredValue25 = recoveredValue24;
      com.spire.presentation.ActiveSlide recoveredValue26 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
      com.spire.presentation.ActiveSlide recoveredValue27 = recoveredValue26;
      int recoveredValue28 = 0;
      boolean recoveredValue29 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.sprnwba);
      int recoveredValue44;
      joinrecoveredValue30: {
if ((recoveredValue29 ? 1 : 0) == 0) {
         recoveredValue44 = (int)(recoveredValue28);
         break joinrecoveredValue30;
      } else {
         int recoveredValue41;
         joinrecoveredValue32: {
   if (recoveredValue27 != null) {
            com.spire.presentation.packages.sprnwba recoveredValue33 = (com.spire.presentation.packages.sprnwba)((java.lang.Object)(recoveredValue27));
            int recoveredValue34 = ((com.spire.presentation.packages.sprnwba)(recoveredValue33)).getSlideNumber();
            recoveredValue41 = (int)(recoveredValue34);
            break joinrecoveredValue32;
         } else {
            boolean recoveredValue36 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.sprnwba);
            if ((recoveredValue36 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprnwba recoveredValue37 = (com.spire.presentation.packages.sprnwba)((java.lang.Object)(recoveredValue27));
               int recoveredValue38 = ((com.spire.presentation.packages.sprnwba)(recoveredValue37)).getSlideNumber();
               recoveredValue41 = (int)(recoveredValue38);
               break joinrecoveredValue32;
            } else {
               recoveredValue41 = (int)(0);
               break joinrecoveredValue32;
            }
         }
         }
         int recoveredValue42 = recoveredValue41;
         recoveredValue44 = (int)(recoveredValue42);
         break joinrecoveredValue30;
      }
      }
      java.lang.Object recoveredValue45 = null;
      com.spire.presentation.ISlideComponent recoveredValue46 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
      com.spire.presentation.Cell recoveredValue47 = (com.spire.presentation.Cell)((java.lang.Object)(recoveredValue46));
      com.spire.presentation.Cell recoveredValue48 = recoveredValue47;
      boolean recoveredValue49 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.sprnwba);
      com.spire.presentation.packages.sprwmca recoveredValue65;
      joinrecoveredValue50: {
if ((recoveredValue49 ? 1 : 0) == 0) {
         boolean recoveredValue51 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.sprzlca);
         if ((recoveredValue51 ? 1 : 0) == 0) {
            boolean recoveredValue52 = ((java.lang.Object)(recoveredValue27) instanceof com.spire.presentation.packages.sprwmca);
            if ((recoveredValue52 ? 1 : 0) == 0) {
               recoveredValue65 = (com.spire.presentation.packages.sprwmca)((com.spire.presentation.packages.sprwmca)(recoveredValue45));
               break joinrecoveredValue50;
            } else {
               com.spire.presentation.packages.sprwmca recoveredValue54 = (com.spire.presentation.packages.sprwmca)((java.lang.Object)(recoveredValue27));
               com.spire.presentation.packages.sprwmca recoveredValue55 = recoveredValue54;
               recoveredValue65 = (com.spire.presentation.packages.sprwmca)(recoveredValue55);
               break joinrecoveredValue50;
            }
         } else {
            com.spire.presentation.packages.sprzlca recoveredValue57 = (com.spire.presentation.packages.sprzlca)((java.lang.Object)(recoveredValue27));
            com.spire.presentation.packages.sprwmca recoveredValue58 = ((com.spire.presentation.packages.sprzlca)(recoveredValue57)).spr_u2585__u2153_();
            com.spire.presentation.packages.sprwmca recoveredValue59 = recoveredValue58;
            recoveredValue65 = (com.spire.presentation.packages.sprwmca)(recoveredValue59);
            break joinrecoveredValue50;
         }
      } else {
         com.spire.presentation.packages.sprnwba recoveredValue61 = (com.spire.presentation.packages.sprnwba)((java.lang.Object)(recoveredValue27));
         com.spire.presentation.packages.sprwmca recoveredValue62 = ((com.spire.presentation.packages.sprnwba)(recoveredValue61)).spr_u2585__u2153_();
         com.spire.presentation.packages.sprwmca recoveredValue63 = recoveredValue62;
         recoveredValue65 = (com.spire.presentation.packages.sprwmca)(recoveredValue63);
         break joinrecoveredValue50;
      }
      }
      com.spire.presentation.TextParagraphProperties[] recoveredValue66 = new com.spire.presentation.TextParagraphProperties[9];
      com.spire.presentation.TextParagraphProperties[] recoveredValue67 = recoveredValue66;
      com.spire.presentation.packages.sprrbca recoveredValue68 = ((com.spire.presentation.ActiveSlide)(recoveredValue27)).spr_u222F__u2026_();
      com.spire.presentation.TextStyle recoveredValue69 = ((com.spire.presentation.packages.sprrbca)(recoveredValue68)).spr_u2509_;
      com.spire.presentation.TextStyle recoveredValue70 = recoveredValue69;
      com.spire.presentation.TextStyle recoveredValue76;
      joinrecoveredValue71: {
if (recoveredValue65 == null) {
         recoveredValue76 = (com.spire.presentation.TextStyle)(recoveredValue70);
         break joinrecoveredValue71;
      } else {
         com.spire.presentation.TextStyle recoveredValue73 = ((com.spire.presentation.packages.sprwmca)(recoveredValue65)).getOtherStyle();
         com.spire.presentation.TextStyle recoveredValue74 = recoveredValue73;
         recoveredValue76 = (com.spire.presentation.TextStyle)(recoveredValue74);
         break joinrecoveredValue71;
      }
      }
      int recoveredValue77 = 0;
      int recoveredValue78 = (int)(recoveredValue77);
      int recoveredValue79 = (int)(0);
      looprecoveredValue80: while (true) {
         int recoveredValue81 = recoveredValue67.length;
         if (recoveredValue79 >= recoveredValue81) {
            if (arg2 == null) {
               com.spire.presentation.TextStyle recoveredValue82 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
               if (recoveredValue82 == null) {
                  com.spire.presentation.LocaleFonts recoveredValue91;
                  joinrecoveredValue83: {
            if (recoveredValue23 != null) {
                     recoveredValue91 = (com.spire.presentation.LocaleFonts)((com.spire.presentation.LocaleFonts)(recoveredValue23));
                     break joinrecoveredValue83;
                  } else {
                     com.spire.presentation.ActiveSlide recoveredValue85 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                     com.spire.presentation.Theme recoveredValue86 = ((com.spire.presentation.ActiveSlide)(recoveredValue85)).getTheme();
                     com.spire.presentation.FontScheme recoveredValue87 = ((com.spire.presentation.Theme)(recoveredValue86)).getFontScheme();
                     com.spire.presentation.LocaleFonts recoveredValue88 = ((com.spire.presentation.FontScheme)(recoveredValue87)).getMinorFont();
                     com.spire.presentation.LocaleFonts recoveredValue89 = recoveredValue88;
                     recoveredValue91 = (com.spire.presentation.LocaleFonts)(recoveredValue89);
                     break joinrecoveredValue83;
                  }
                  }
                  com.spire.presentation.collections.ParagraphCollection recoveredValue93;
                  int recoveredValue94;
                  double recoveredValue95;
                  float recoveredValue96;
                  com.spire.presentation.TriState recoveredValue97;
                  com.spire.presentation.TriState recoveredValue98;
                  int recoveredValue102;
                  com.spire.presentation.TextAnchorType recoveredValue103;
                  com.spire.presentation.TextAnchorType recoveredValue104;
                  com.spire.presentation.TextAnchorType recoveredValue110;
                  com.spire.presentation.TriState recoveredValue111;
                  com.spire.presentation.TriState recoveredValue112;
                  int recoveredValue116;
                  com.spire.presentation.ISlideComponent recoveredValue117;
                  com.spire.presentation.packages.sprnhca recoveredValue118 = new com.spire.presentation.packages.sprnhca((switch (0) { default -> {
                     recoveredValue93 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
                     recoveredValue94 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222C_;
                     recoveredValue95 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232D_;
                     recoveredValue96 = (float)(recoveredValue95);
                     recoveredValue97 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u201C_;
                     recoveredValue98 = com.spire.presentation.TriState.FALSE;
                     joinrecoveredValue99: {
            if (((java.lang.Object)(recoveredValue97)) == ((java.lang.Object)(recoveredValue98))) {
                     recoveredValue102 = (int)(0);
                     break joinrecoveredValue99;
                  } else {
                     recoveredValue102 = (int)(1);
                     break joinrecoveredValue99;
                  }
                  }
                     recoveredValue103 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                     recoveredValue104 = com.spire.presentation.TextAnchorType.NONE;
                     joinrecoveredValue105: {
            if (((java.lang.Object)(recoveredValue103)) != ((java.lang.Object)(recoveredValue104))) {
                     com.spire.presentation.TextAnchorType recoveredValue106 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                     recoveredValue110 = (com.spire.presentation.TextAnchorType)(recoveredValue106);
                     break joinrecoveredValue105;
                  } else {
                     com.spire.presentation.TextAnchorType recoveredValue108 = ((com.spire.presentation.Cell)(recoveredValue48)).getTextAnchorType();
                     recoveredValue110 = (com.spire.presentation.TextAnchorType)(recoveredValue108);
                     break joinrecoveredValue105;
                  }
                  }
                     recoveredValue111 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u00A7_;
                     recoveredValue112 = com.spire.presentation.TriState.TRUE;
                     joinrecoveredValue113: {
            if (((java.lang.Object)(recoveredValue111)) != ((java.lang.Object)(recoveredValue112))) {
                     recoveredValue116 = (int)(0);
                     break joinrecoveredValue113;
                  } else {
                     recoveredValue116 = (int)(1);
                     break joinrecoveredValue113;
                  }
                  }
                     recoveredValue117 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                     yield (com.spire.presentation.TextParagraphProperties[])(recoveredValue67);
                  } }), (com.spire.presentation.collections.ParagraphCollection)(recoveredValue93), (float)(recoveredValue20), (float)(recoveredValue21), (int)(recoveredValue94), (float)(recoveredValue96), (boolean)(((recoveredValue102 & 1) != 0)), (com.spire.presentation.TextAnchorType)(recoveredValue110), (boolean)(((recoveredValue116 & 1) != 0)), (com.spire.presentation.ActiveSlide)(recoveredValue27), (com.spire.presentation.packages.sprodr)((com.spire.presentation.packages.sprodr)(recoveredValue22)), (com.spire.presentation.LocaleFonts)(recoveredValue91), (com.spire.presentation.FontCollectionIndex)(recoveredValue25), (float)(1.0F), (float)(0.0F), (int)(recoveredValue44), (java.lang.Object)(recoveredValue117), (com.spire.presentation.VerticalTextType)(recoveredValue1), (com.spire.presentation.packages.spraeca)(arg3));
                  ((com.spire.presentation.packages.sprxbca)(this)).spr_u2326_ = recoveredValue118;
                  return;
               } else {
                  int recoveredValue119 = 0;
                  int recoveredValue120 = (int)(recoveredValue119);
                  int recoveredValue121 = (int)(0);
                  looprecoveredValue122: while (true) {
                     int recoveredValue123 = recoveredValue67.length;
                     if (recoveredValue121 >= recoveredValue123) {
                        com.spire.presentation.LocaleFonts recoveredValue132;
                        joinrecoveredValue124: {
                  if (recoveredValue23 != null) {
                           recoveredValue132 = (com.spire.presentation.LocaleFonts)((com.spire.presentation.LocaleFonts)(recoveredValue23));
                           break joinrecoveredValue124;
                        } else {
                           com.spire.presentation.ActiveSlide recoveredValue126 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                           com.spire.presentation.Theme recoveredValue127 = ((com.spire.presentation.ActiveSlide)(recoveredValue126)).getTheme();
                           com.spire.presentation.FontScheme recoveredValue128 = ((com.spire.presentation.Theme)(recoveredValue127)).getFontScheme();
                           com.spire.presentation.LocaleFonts recoveredValue129 = ((com.spire.presentation.FontScheme)(recoveredValue128)).getMinorFont();
                           com.spire.presentation.LocaleFonts recoveredValue130 = recoveredValue129;
                           recoveredValue132 = (com.spire.presentation.LocaleFonts)(recoveredValue130);
                           break joinrecoveredValue124;
                        }
                        }
                        com.spire.presentation.collections.ParagraphCollection recoveredValue134;
                        int recoveredValue135;
                        double recoveredValue136;
                        float recoveredValue137;
                        com.spire.presentation.TriState recoveredValue138;
                        com.spire.presentation.TriState recoveredValue139;
                        int recoveredValue143;
                        com.spire.presentation.TextAnchorType recoveredValue144;
                        com.spire.presentation.TextAnchorType recoveredValue145;
                        com.spire.presentation.TextAnchorType recoveredValue151;
                        com.spire.presentation.TriState recoveredValue152;
                        com.spire.presentation.TriState recoveredValue153;
                        int recoveredValue157;
                        com.spire.presentation.ISlideComponent recoveredValue158;
                        com.spire.presentation.packages.sprnhca recoveredValue159 = new com.spire.presentation.packages.sprnhca((switch (0) { default -> {
                           recoveredValue134 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
                           recoveredValue135 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222C_;
                           recoveredValue136 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232D_;
                           recoveredValue137 = (float)(recoveredValue136);
                           recoveredValue138 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u201C_;
                           recoveredValue139 = com.spire.presentation.TriState.FALSE;
                           joinrecoveredValue140: {
                  if (((java.lang.Object)(recoveredValue138)) == ((java.lang.Object)(recoveredValue139))) {
                           recoveredValue143 = (int)(0);
                           break joinrecoveredValue140;
                        } else {
                           recoveredValue143 = (int)(1);
                           break joinrecoveredValue140;
                        }
                        }
                           recoveredValue144 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                           recoveredValue145 = com.spire.presentation.TextAnchorType.NONE;
                           joinrecoveredValue146: {
                  if (((java.lang.Object)(recoveredValue144)) != ((java.lang.Object)(recoveredValue145))) {
                           com.spire.presentation.TextAnchorType recoveredValue147 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                           recoveredValue151 = (com.spire.presentation.TextAnchorType)(recoveredValue147);
                           break joinrecoveredValue146;
                        } else {
                           com.spire.presentation.TextAnchorType recoveredValue149 = ((com.spire.presentation.Cell)(recoveredValue48)).getTextAnchorType();
                           recoveredValue151 = (com.spire.presentation.TextAnchorType)(recoveredValue149);
                           break joinrecoveredValue146;
                        }
                        }
                           recoveredValue152 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u00A7_;
                           recoveredValue153 = com.spire.presentation.TriState.TRUE;
                           joinrecoveredValue154: {
                  if (((java.lang.Object)(recoveredValue152)) != ((java.lang.Object)(recoveredValue153))) {
                           recoveredValue157 = (int)(0);
                           break joinrecoveredValue154;
                        } else {
                           recoveredValue157 = (int)(1);
                           break joinrecoveredValue154;
                        }
                        }
                           recoveredValue158 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                           yield (com.spire.presentation.TextParagraphProperties[])(recoveredValue67);
                        } }), (com.spire.presentation.collections.ParagraphCollection)(recoveredValue134), (float)(recoveredValue20), (float)(recoveredValue21), (int)(recoveredValue135), (float)(recoveredValue137), (boolean)(((recoveredValue143 & 1) != 0)), (com.spire.presentation.TextAnchorType)(recoveredValue151), (boolean)(((recoveredValue157 & 1) != 0)), (com.spire.presentation.ActiveSlide)(recoveredValue27), (com.spire.presentation.packages.sprodr)((com.spire.presentation.packages.sprodr)(recoveredValue22)), (com.spire.presentation.LocaleFonts)(recoveredValue132), (com.spire.presentation.FontCollectionIndex)(recoveredValue25), (float)(1.0F), (float)(0.0F), (int)(recoveredValue44), (java.lang.Object)(recoveredValue158), (com.spire.presentation.VerticalTextType)(recoveredValue1), (com.spire.presentation.packages.spraeca)(arg3));
                        ((com.spire.presentation.packages.sprxbca)(this)).spr_u2326_ = recoveredValue159;
                        return;
                     } else {
                        com.spire.presentation.TextStyle recoveredValue160 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                        com.spire.presentation.TextParagraphProperties recoveredValue161 = recoveredValue67[recoveredValue120];
                        com.spire.presentation.TextParagraphProperties recoveredValue162 = ((com.spire.presentation.TextStyle)(recoveredValue160)).spr_u203B__u3028_((int)(recoveredValue120), (com.spire.presentation.TextParagraphProperties)(recoveredValue161));
                        int recoveredValue163 = recoveredValue120 + (1);
                        ((java.lang.Object[])(recoveredValue67))[recoveredValue120] = recoveredValue162;
                        int recoveredValue164 = (int)(recoveredValue163);
                        int recoveredValue165 = (int)(recoveredValue163);
                        recoveredValue120 = recoveredValue164;
                        recoveredValue121 = recoveredValue165;
                        continue looprecoveredValue122;
                     }
                  }
               }
            } else {
               com.spire.presentation.drawing.ColorFormat recoveredValue166 = ((com.spire.presentation.packages.sprsxba)(arg2)).spr_u2018_;
               com.spire.presentation.packages.sprodr recoveredValue167 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue166)).spr_u2528__u2557_((com.spire.presentation.ActiveSlide)(recoveredValue27), (com.spire.presentation.packages.sprodr)(null));
               com.spire.presentation.packages.sprodr recoveredValue168 = recoveredValue167;
               int[] recoveredValue169 = com.spire.presentation.packages.sprlaca.spr_u2026_;
               com.spire.presentation.packages.sprxeca recoveredValue170 = ((com.spire.presentation.packages.sprsxba)(arg2)).spr_u2019_;
               int recoveredValue171 = ((com.spire.presentation.packages.sprxeca)(recoveredValue170)).ordinal();
               int recoveredValue172 = recoveredValue169[recoveredValue171];
               switch ((int)(recoveredValue172)) {
                  case 1: {
                  java.lang.Object recoveredValue173 = (java.lang.Object)((java.lang.Object)(recoveredValue23));
                  java.lang.Object recoveredValue174 = (java.lang.Object)(null);
                  looprecoveredValue175: while (true) {
                     if (0 != 0) {
                        java.lang.Object recoveredValue176 = (java.lang.Object)((java.lang.Object)(recoveredValue173));
                        java.lang.Object recoveredValue177 = (java.lang.Object)((java.lang.Object)(recoveredValue174));
                        recoveredValue173 = recoveredValue176;
                        recoveredValue174 = recoveredValue177;
                        continue looprecoveredValue175;
                     } else {
                        java.lang.Object recoveredValue178 = recoveredValue174;
                        int recoveredValue179 = 0;
                        int recoveredValue180 = (int)(recoveredValue179);
                        int recoveredValue181 = (int)(0);
                        looprecoveredValue182: while (true) {
                           int recoveredValue183 = recoveredValue67.length;
                           if (recoveredValue181 >= recoveredValue183) {
                              com.spire.presentation.TextStyle recoveredValue184 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                              if (recoveredValue184 == null) {
                                 com.spire.presentation.LocaleFonts recoveredValue193;
                                 joinrecoveredValue185: {
                           if (recoveredValue178 != null) {
                                    recoveredValue193 = (com.spire.presentation.LocaleFonts)((com.spire.presentation.LocaleFonts)(recoveredValue178));
                                    break joinrecoveredValue185;
                                 } else {
                                    com.spire.presentation.ActiveSlide recoveredValue187 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                                    com.spire.presentation.Theme recoveredValue188 = ((com.spire.presentation.ActiveSlide)(recoveredValue187)).getTheme();
                                    com.spire.presentation.FontScheme recoveredValue189 = ((com.spire.presentation.Theme)(recoveredValue188)).getFontScheme();
                                    com.spire.presentation.LocaleFonts recoveredValue190 = ((com.spire.presentation.FontScheme)(recoveredValue189)).getMinorFont();
                                    com.spire.presentation.LocaleFonts recoveredValue191 = recoveredValue190;
                                    recoveredValue193 = (com.spire.presentation.LocaleFonts)(recoveredValue191);
                                    break joinrecoveredValue185;
                                 }
                                 }
                                 com.spire.presentation.collections.ParagraphCollection recoveredValue195;
                                 int recoveredValue196;
                                 double recoveredValue197;
                                 float recoveredValue198;
                                 com.spire.presentation.TriState recoveredValue199;
                                 com.spire.presentation.TriState recoveredValue200;
                                 int recoveredValue204;
                                 com.spire.presentation.TextAnchorType recoveredValue205;
                                 com.spire.presentation.TextAnchorType recoveredValue206;
                                 com.spire.presentation.TextAnchorType recoveredValue212;
                                 com.spire.presentation.TriState recoveredValue213;
                                 com.spire.presentation.TriState recoveredValue214;
                                 int recoveredValue218;
                                 com.spire.presentation.ISlideComponent recoveredValue219;
                                 com.spire.presentation.packages.sprnhca recoveredValue220 = new com.spire.presentation.packages.sprnhca((switch (0) { default -> {
                                    recoveredValue195 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
                                    recoveredValue196 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222C_;
                                    recoveredValue197 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232D_;
                                    recoveredValue198 = (float)(recoveredValue197);
                                    recoveredValue199 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u201C_;
                                    recoveredValue200 = com.spire.presentation.TriState.FALSE;
                                    joinrecoveredValue201: {
                           if (((java.lang.Object)(recoveredValue199)) == ((java.lang.Object)(recoveredValue200))) {
                                    recoveredValue204 = (int)(0);
                                    break joinrecoveredValue201;
                                 } else {
                                    recoveredValue204 = (int)(1);
                                    break joinrecoveredValue201;
                                 }
                                 }
                                    recoveredValue205 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                    recoveredValue206 = com.spire.presentation.TextAnchorType.NONE;
                                    joinrecoveredValue207: {
                           if (((java.lang.Object)(recoveredValue205)) != ((java.lang.Object)(recoveredValue206))) {
                                    com.spire.presentation.TextAnchorType recoveredValue208 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                    recoveredValue212 = (com.spire.presentation.TextAnchorType)(recoveredValue208);
                                    break joinrecoveredValue207;
                                 } else {
                                    com.spire.presentation.TextAnchorType recoveredValue210 = ((com.spire.presentation.Cell)(recoveredValue48)).getTextAnchorType();
                                    recoveredValue212 = (com.spire.presentation.TextAnchorType)(recoveredValue210);
                                    break joinrecoveredValue207;
                                 }
                                 }
                                    recoveredValue213 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u00A7_;
                                    recoveredValue214 = com.spire.presentation.TriState.TRUE;
                                    joinrecoveredValue215: {
                           if (((java.lang.Object)(recoveredValue213)) != ((java.lang.Object)(recoveredValue214))) {
                                    recoveredValue218 = (int)(0);
                                    break joinrecoveredValue215;
                                 } else {
                                    recoveredValue218 = (int)(1);
                                    break joinrecoveredValue215;
                                 }
                                 }
                                    recoveredValue219 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                                    yield (com.spire.presentation.TextParagraphProperties[])(recoveredValue67);
                                 } }), (com.spire.presentation.collections.ParagraphCollection)(recoveredValue195), (float)(recoveredValue20), (float)(recoveredValue21), (int)(recoveredValue196), (float)(recoveredValue198), (boolean)(((recoveredValue204 & 1) != 0)), (com.spire.presentation.TextAnchorType)(recoveredValue212), (boolean)(((recoveredValue218 & 1) != 0)), (com.spire.presentation.ActiveSlide)(recoveredValue27), (com.spire.presentation.packages.sprodr)(recoveredValue168), (com.spire.presentation.LocaleFonts)(recoveredValue193), (com.spire.presentation.FontCollectionIndex)(recoveredValue25), (float)(1.0F), (float)(0.0F), (int)(recoveredValue44), (java.lang.Object)(recoveredValue219), (com.spire.presentation.VerticalTextType)(recoveredValue1), (com.spire.presentation.packages.spraeca)(arg3));
                                 ((com.spire.presentation.packages.sprxbca)(this)).spr_u2326_ = recoveredValue220;
                                 return;
                              } else {
                                 int recoveredValue221 = 0;
                                 int recoveredValue222 = (int)(recoveredValue221);
                                 int recoveredValue223 = (int)(0);
                                 looprecoveredValue224: while (true) {
                                    int recoveredValue225 = recoveredValue67.length;
                                    if (recoveredValue223 >= recoveredValue225) {
                                       com.spire.presentation.LocaleFonts recoveredValue234;
                                       joinrecoveredValue226: {
                                 if (recoveredValue178 != null) {
                                          recoveredValue234 = (com.spire.presentation.LocaleFonts)((com.spire.presentation.LocaleFonts)(recoveredValue178));
                                          break joinrecoveredValue226;
                                       } else {
                                          com.spire.presentation.ActiveSlide recoveredValue228 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                                          com.spire.presentation.Theme recoveredValue229 = ((com.spire.presentation.ActiveSlide)(recoveredValue228)).getTheme();
                                          com.spire.presentation.FontScheme recoveredValue230 = ((com.spire.presentation.Theme)(recoveredValue229)).getFontScheme();
                                          com.spire.presentation.LocaleFonts recoveredValue231 = ((com.spire.presentation.FontScheme)(recoveredValue230)).getMinorFont();
                                          com.spire.presentation.LocaleFonts recoveredValue232 = recoveredValue231;
                                          recoveredValue234 = (com.spire.presentation.LocaleFonts)(recoveredValue232);
                                          break joinrecoveredValue226;
                                       }
                                       }
                                       com.spire.presentation.collections.ParagraphCollection recoveredValue236;
                                       int recoveredValue237;
                                       double recoveredValue238;
                                       float recoveredValue239;
                                       com.spire.presentation.TriState recoveredValue240;
                                       com.spire.presentation.TriState recoveredValue241;
                                       int recoveredValue245;
                                       com.spire.presentation.TextAnchorType recoveredValue246;
                                       com.spire.presentation.TextAnchorType recoveredValue247;
                                       com.spire.presentation.TextAnchorType recoveredValue253;
                                       com.spire.presentation.TriState recoveredValue254;
                                       com.spire.presentation.TriState recoveredValue255;
                                       int recoveredValue259;
                                       com.spire.presentation.ISlideComponent recoveredValue260;
                                       com.spire.presentation.packages.sprnhca recoveredValue261 = new com.spire.presentation.packages.sprnhca((switch (0) { default -> {
                                          recoveredValue236 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
                                          recoveredValue237 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222C_;
                                          recoveredValue238 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232D_;
                                          recoveredValue239 = (float)(recoveredValue238);
                                          recoveredValue240 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u201C_;
                                          recoveredValue241 = com.spire.presentation.TriState.FALSE;
                                          joinrecoveredValue242: {
                                 if (((java.lang.Object)(recoveredValue240)) == ((java.lang.Object)(recoveredValue241))) {
                                          recoveredValue245 = (int)(0);
                                          break joinrecoveredValue242;
                                       } else {
                                          recoveredValue245 = (int)(1);
                                          break joinrecoveredValue242;
                                       }
                                       }
                                          recoveredValue246 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                          recoveredValue247 = com.spire.presentation.TextAnchorType.NONE;
                                          joinrecoveredValue248: {
                                 if (((java.lang.Object)(recoveredValue246)) != ((java.lang.Object)(recoveredValue247))) {
                                          com.spire.presentation.TextAnchorType recoveredValue249 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                          recoveredValue253 = (com.spire.presentation.TextAnchorType)(recoveredValue249);
                                          break joinrecoveredValue248;
                                       } else {
                                          com.spire.presentation.TextAnchorType recoveredValue251 = ((com.spire.presentation.Cell)(recoveredValue48)).getTextAnchorType();
                                          recoveredValue253 = (com.spire.presentation.TextAnchorType)(recoveredValue251);
                                          break joinrecoveredValue248;
                                       }
                                       }
                                          recoveredValue254 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u00A7_;
                                          recoveredValue255 = com.spire.presentation.TriState.TRUE;
                                          joinrecoveredValue256: {
                                 if (((java.lang.Object)(recoveredValue254)) != ((java.lang.Object)(recoveredValue255))) {
                                          recoveredValue259 = (int)(0);
                                          break joinrecoveredValue256;
                                       } else {
                                          recoveredValue259 = (int)(1);
                                          break joinrecoveredValue256;
                                       }
                                       }
                                          recoveredValue260 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                                          yield (com.spire.presentation.TextParagraphProperties[])(recoveredValue67);
                                       } }), (com.spire.presentation.collections.ParagraphCollection)(recoveredValue236), (float)(recoveredValue20), (float)(recoveredValue21), (int)(recoveredValue237), (float)(recoveredValue239), (boolean)(((recoveredValue245 & 1) != 0)), (com.spire.presentation.TextAnchorType)(recoveredValue253), (boolean)(((recoveredValue259 & 1) != 0)), (com.spire.presentation.ActiveSlide)(recoveredValue27), (com.spire.presentation.packages.sprodr)(recoveredValue168), (com.spire.presentation.LocaleFonts)(recoveredValue234), (com.spire.presentation.FontCollectionIndex)(recoveredValue25), (float)(1.0F), (float)(0.0F), (int)(recoveredValue44), (java.lang.Object)(recoveredValue260), (com.spire.presentation.VerticalTextType)(recoveredValue1), (com.spire.presentation.packages.spraeca)(arg3));
                                       ((com.spire.presentation.packages.sprxbca)(this)).spr_u2326_ = recoveredValue261;
                                       return;
                                    } else {
                                       com.spire.presentation.TextStyle recoveredValue262 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                                       com.spire.presentation.TextParagraphProperties recoveredValue263 = recoveredValue67[recoveredValue222];
                                       com.spire.presentation.TextParagraphProperties recoveredValue264 = ((com.spire.presentation.TextStyle)(recoveredValue262)).spr_u203B__u3028_((int)(recoveredValue222), (com.spire.presentation.TextParagraphProperties)(recoveredValue263));
                                       int recoveredValue265 = recoveredValue222 + (1);
                                       ((java.lang.Object[])(recoveredValue67))[recoveredValue222] = recoveredValue264;
                                       int recoveredValue266 = (int)(recoveredValue265);
                                       int recoveredValue267 = (int)(recoveredValue265);
                                       recoveredValue222 = recoveredValue266;
                                       recoveredValue223 = recoveredValue267;
                                       continue looprecoveredValue224;
                                    }
                                 }
                              }
                           } else {
                              com.spire.presentation.TextParagraphProperties recoveredValue268 = recoveredValue67[recoveredValue180];
                              com.spire.presentation.PortionFormatEx recoveredValue269 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue268)).getDefaultTextRangeProperties();
                              com.spire.presentation.TriState recoveredValue270 = ((com.spire.presentation.packages.sprsxba)(arg2)).spr_u2031_;
                              ((com.spire.presentation.PortionFormatEx)(recoveredValue269)).isBold((com.spire.presentation.TriState)(recoveredValue270));
                              com.spire.presentation.TextParagraphProperties recoveredValue271 = recoveredValue67[recoveredValue180];
                              com.spire.presentation.PortionFormatEx recoveredValue272 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue271)).getDefaultTextRangeProperties();
                              com.spire.presentation.TriState recoveredValue273 = ((com.spire.presentation.packages.sprsxba)(arg2)).spr_u00A9_;
                              ((com.spire.presentation.PortionFormatEx)(recoveredValue272)).isItalic((com.spire.presentation.TriState)(recoveredValue273));
                              joinrecoveredValue274: {
                        if (recoveredValue168 == null) {
                                 
                                 break joinrecoveredValue274;
                              } else {
                                 com.spire.presentation.TextParagraphProperties recoveredValue276 = recoveredValue67[recoveredValue180];
                                 com.spire.presentation.PortionFormatEx recoveredValue277 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue276)).getDefaultTextRangeProperties();
                                 com.spire.presentation.drawing.FillFormat recoveredValue278 = ((com.spire.presentation.PortionFormatEx)(recoveredValue277)).getFill();
                                 com.spire.presentation.drawing.FillFormatType recoveredValue279 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                 ((com.spire.presentation.drawing.FillFormat)(recoveredValue278)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue279));
                                 com.spire.presentation.TextParagraphProperties recoveredValue280 = recoveredValue67[recoveredValue180];
                                 com.spire.presentation.PortionFormatEx recoveredValue281 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue280)).getDefaultTextRangeProperties();
                                 com.spire.presentation.drawing.FillFormat recoveredValue282 = ((com.spire.presentation.PortionFormatEx)(recoveredValue281)).getFill();
                                 com.spire.presentation.drawing.ColorFormat recoveredValue283 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue282)).getSolidColor();
                                 com.spire.presentation.drawing.SchemeColor recoveredValue284 = com.spire.presentation.drawing.SchemeColor.STYLE_COLOR;
                                 ((com.spire.presentation.drawing.ColorFormat)(recoveredValue283)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue284));
                                 
                                 break joinrecoveredValue274;
                              }
                              }
                              int recoveredValue286 = recoveredValue180 + (1);
                              int recoveredValue287 = (int)(recoveredValue286);
                              int recoveredValue288 = (int)(recoveredValue286);
                              recoveredValue180 = recoveredValue287;
                              recoveredValue181 = recoveredValue288;
                              continue looprecoveredValue182;
                           }
                        }
                     }
                  }
                  }
                  case 2: {
                  com.spire.presentation.LocaleFonts recoveredValue289 = ((com.spire.presentation.packages.sprsxba)(arg2)).spr_u2026_;
                  com.spire.presentation.LocaleFonts recoveredValue290 = recoveredValue289;
                  int recoveredValue291 = 0;
                  int recoveredValue292 = (int)(recoveredValue291);
                  int recoveredValue293 = (int)(0);
                  looprecoveredValue294: while (true) {
                     int recoveredValue295 = recoveredValue67.length;
                     if (recoveredValue293 >= recoveredValue295) {
                        com.spire.presentation.TextStyle recoveredValue296 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                        if (recoveredValue296 == null) {
                           com.spire.presentation.LocaleFonts recoveredValue305;
                           joinrecoveredValue297: {
                     if (recoveredValue290 != null) {
                              recoveredValue305 = (com.spire.presentation.LocaleFonts)(recoveredValue290);
                              break joinrecoveredValue297;
                           } else {
                              com.spire.presentation.ActiveSlide recoveredValue299 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                              com.spire.presentation.Theme recoveredValue300 = ((com.spire.presentation.ActiveSlide)(recoveredValue299)).getTheme();
                              com.spire.presentation.FontScheme recoveredValue301 = ((com.spire.presentation.Theme)(recoveredValue300)).getFontScheme();
                              com.spire.presentation.LocaleFonts recoveredValue302 = ((com.spire.presentation.FontScheme)(recoveredValue301)).getMinorFont();
                              com.spire.presentation.LocaleFonts recoveredValue303 = recoveredValue302;
                              recoveredValue305 = (com.spire.presentation.LocaleFonts)(recoveredValue303);
                              break joinrecoveredValue297;
                           }
                           }
                           com.spire.presentation.collections.ParagraphCollection recoveredValue307;
                           int recoveredValue308;
                           double recoveredValue309;
                           float recoveredValue310;
                           com.spire.presentation.TriState recoveredValue311;
                           com.spire.presentation.TriState recoveredValue312;
                           int recoveredValue316;
                           com.spire.presentation.TextAnchorType recoveredValue317;
                           com.spire.presentation.TextAnchorType recoveredValue318;
                           com.spire.presentation.TextAnchorType recoveredValue324;
                           com.spire.presentation.TriState recoveredValue325;
                           com.spire.presentation.TriState recoveredValue326;
                           int recoveredValue330;
                           com.spire.presentation.ISlideComponent recoveredValue331;
                           com.spire.presentation.packages.sprnhca recoveredValue332 = new com.spire.presentation.packages.sprnhca((switch (0) { default -> {
                              recoveredValue307 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
                              recoveredValue308 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222C_;
                              recoveredValue309 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232D_;
                              recoveredValue310 = (float)(recoveredValue309);
                              recoveredValue311 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u201C_;
                              recoveredValue312 = com.spire.presentation.TriState.FALSE;
                              joinrecoveredValue313: {
                     if (((java.lang.Object)(recoveredValue311)) == ((java.lang.Object)(recoveredValue312))) {
                              recoveredValue316 = (int)(0);
                              break joinrecoveredValue313;
                           } else {
                              recoveredValue316 = (int)(1);
                              break joinrecoveredValue313;
                           }
                           }
                              recoveredValue317 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                              recoveredValue318 = com.spire.presentation.TextAnchorType.NONE;
                              joinrecoveredValue319: {
                     if (((java.lang.Object)(recoveredValue317)) != ((java.lang.Object)(recoveredValue318))) {
                              com.spire.presentation.TextAnchorType recoveredValue320 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                              recoveredValue324 = (com.spire.presentation.TextAnchorType)(recoveredValue320);
                              break joinrecoveredValue319;
                           } else {
                              com.spire.presentation.TextAnchorType recoveredValue322 = ((com.spire.presentation.Cell)(recoveredValue48)).getTextAnchorType();
                              recoveredValue324 = (com.spire.presentation.TextAnchorType)(recoveredValue322);
                              break joinrecoveredValue319;
                           }
                           }
                              recoveredValue325 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u00A7_;
                              recoveredValue326 = com.spire.presentation.TriState.TRUE;
                              joinrecoveredValue327: {
                     if (((java.lang.Object)(recoveredValue325)) != ((java.lang.Object)(recoveredValue326))) {
                              recoveredValue330 = (int)(0);
                              break joinrecoveredValue327;
                           } else {
                              recoveredValue330 = (int)(1);
                              break joinrecoveredValue327;
                           }
                           }
                              recoveredValue331 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                              yield (com.spire.presentation.TextParagraphProperties[])(recoveredValue67);
                           } }), (com.spire.presentation.collections.ParagraphCollection)(recoveredValue307), (float)(recoveredValue20), (float)(recoveredValue21), (int)(recoveredValue308), (float)(recoveredValue310), (boolean)(((recoveredValue316 & 1) != 0)), (com.spire.presentation.TextAnchorType)(recoveredValue324), (boolean)(((recoveredValue330 & 1) != 0)), (com.spire.presentation.ActiveSlide)(recoveredValue27), (com.spire.presentation.packages.sprodr)(recoveredValue168), (com.spire.presentation.LocaleFonts)(recoveredValue305), (com.spire.presentation.FontCollectionIndex)(recoveredValue25), (float)(1.0F), (float)(0.0F), (int)(recoveredValue44), (java.lang.Object)(recoveredValue331), (com.spire.presentation.VerticalTextType)(recoveredValue1), (com.spire.presentation.packages.spraeca)(arg3));
                           ((com.spire.presentation.packages.sprxbca)(this)).spr_u2326_ = recoveredValue332;
                           return;
                        } else {
                           int recoveredValue333 = 0;
                           int recoveredValue334 = (int)(recoveredValue333);
                           int recoveredValue335 = (int)(0);
                           looprecoveredValue336: while (true) {
                              int recoveredValue337 = recoveredValue67.length;
                              if (recoveredValue335 >= recoveredValue337) {
                                 com.spire.presentation.LocaleFonts recoveredValue346;
                                 joinrecoveredValue338: {
                           if (recoveredValue290 != null) {
                                    recoveredValue346 = (com.spire.presentation.LocaleFonts)(recoveredValue290);
                                    break joinrecoveredValue338;
                                 } else {
                                    com.spire.presentation.ActiveSlide recoveredValue340 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                                    com.spire.presentation.Theme recoveredValue341 = ((com.spire.presentation.ActiveSlide)(recoveredValue340)).getTheme();
                                    com.spire.presentation.FontScheme recoveredValue342 = ((com.spire.presentation.Theme)(recoveredValue341)).getFontScheme();
                                    com.spire.presentation.LocaleFonts recoveredValue343 = ((com.spire.presentation.FontScheme)(recoveredValue342)).getMinorFont();
                                    com.spire.presentation.LocaleFonts recoveredValue344 = recoveredValue343;
                                    recoveredValue346 = (com.spire.presentation.LocaleFonts)(recoveredValue344);
                                    break joinrecoveredValue338;
                                 }
                                 }
                                 com.spire.presentation.collections.ParagraphCollection recoveredValue348;
                                 int recoveredValue349;
                                 double recoveredValue350;
                                 float recoveredValue351;
                                 com.spire.presentation.TriState recoveredValue352;
                                 com.spire.presentation.TriState recoveredValue353;
                                 int recoveredValue357;
                                 com.spire.presentation.TextAnchorType recoveredValue358;
                                 com.spire.presentation.TextAnchorType recoveredValue359;
                                 com.spire.presentation.TextAnchorType recoveredValue365;
                                 com.spire.presentation.TriState recoveredValue366;
                                 com.spire.presentation.TriState recoveredValue367;
                                 int recoveredValue371;
                                 com.spire.presentation.ISlideComponent recoveredValue372;
                                 com.spire.presentation.packages.sprnhca recoveredValue373 = new com.spire.presentation.packages.sprnhca((switch (0) { default -> {
                                    recoveredValue348 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
                                    recoveredValue349 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222C_;
                                    recoveredValue350 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232D_;
                                    recoveredValue351 = (float)(recoveredValue350);
                                    recoveredValue352 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u201C_;
                                    recoveredValue353 = com.spire.presentation.TriState.FALSE;
                                    joinrecoveredValue354: {
                           if (((java.lang.Object)(recoveredValue352)) == ((java.lang.Object)(recoveredValue353))) {
                                    recoveredValue357 = (int)(0);
                                    break joinrecoveredValue354;
                                 } else {
                                    recoveredValue357 = (int)(1);
                                    break joinrecoveredValue354;
                                 }
                                 }
                                    recoveredValue358 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                    recoveredValue359 = com.spire.presentation.TextAnchorType.NONE;
                                    joinrecoveredValue360: {
                           if (((java.lang.Object)(recoveredValue358)) != ((java.lang.Object)(recoveredValue359))) {
                                    com.spire.presentation.TextAnchorType recoveredValue361 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                    recoveredValue365 = (com.spire.presentation.TextAnchorType)(recoveredValue361);
                                    break joinrecoveredValue360;
                                 } else {
                                    com.spire.presentation.TextAnchorType recoveredValue363 = ((com.spire.presentation.Cell)(recoveredValue48)).getTextAnchorType();
                                    recoveredValue365 = (com.spire.presentation.TextAnchorType)(recoveredValue363);
                                    break joinrecoveredValue360;
                                 }
                                 }
                                    recoveredValue366 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u00A7_;
                                    recoveredValue367 = com.spire.presentation.TriState.TRUE;
                                    joinrecoveredValue368: {
                           if (((java.lang.Object)(recoveredValue366)) != ((java.lang.Object)(recoveredValue367))) {
                                    recoveredValue371 = (int)(0);
                                    break joinrecoveredValue368;
                                 } else {
                                    recoveredValue371 = (int)(1);
                                    break joinrecoveredValue368;
                                 }
                                 }
                                    recoveredValue372 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                                    yield (com.spire.presentation.TextParagraphProperties[])(recoveredValue67);
                                 } }), (com.spire.presentation.collections.ParagraphCollection)(recoveredValue348), (float)(recoveredValue20), (float)(recoveredValue21), (int)(recoveredValue349), (float)(recoveredValue351), (boolean)(((recoveredValue357 & 1) != 0)), (com.spire.presentation.TextAnchorType)(recoveredValue365), (boolean)(((recoveredValue371 & 1) != 0)), (com.spire.presentation.ActiveSlide)(recoveredValue27), (com.spire.presentation.packages.sprodr)(recoveredValue168), (com.spire.presentation.LocaleFonts)(recoveredValue346), (com.spire.presentation.FontCollectionIndex)(recoveredValue25), (float)(1.0F), (float)(0.0F), (int)(recoveredValue44), (java.lang.Object)(recoveredValue372), (com.spire.presentation.VerticalTextType)(recoveredValue1), (com.spire.presentation.packages.spraeca)(arg3));
                                 ((com.spire.presentation.packages.sprxbca)(this)).spr_u2326_ = recoveredValue373;
                                 return;
                              } else {
                                 com.spire.presentation.TextStyle recoveredValue374 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                                 com.spire.presentation.TextParagraphProperties recoveredValue375 = recoveredValue67[recoveredValue334];
                                 com.spire.presentation.TextParagraphProperties recoveredValue376 = ((com.spire.presentation.TextStyle)(recoveredValue374)).spr_u203B__u3028_((int)(recoveredValue334), (com.spire.presentation.TextParagraphProperties)(recoveredValue375));
                                 int recoveredValue377 = recoveredValue334 + (1);
                                 ((java.lang.Object[])(recoveredValue67))[recoveredValue334] = recoveredValue376;
                                 int recoveredValue378 = (int)(recoveredValue377);
                                 int recoveredValue379 = (int)(recoveredValue377);
                                 recoveredValue334 = recoveredValue378;
                                 recoveredValue335 = recoveredValue379;
                                 continue looprecoveredValue336;
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.TextParagraphProperties recoveredValue380 = recoveredValue67[recoveredValue292];
                        com.spire.presentation.PortionFormatEx recoveredValue381 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue380)).getDefaultTextRangeProperties();
                        com.spire.presentation.TriState recoveredValue382 = ((com.spire.presentation.packages.sprsxba)(arg2)).spr_u2031_;
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue381)).isBold((com.spire.presentation.TriState)(recoveredValue382));
                        com.spire.presentation.TextParagraphProperties recoveredValue383 = recoveredValue67[recoveredValue292];
                        com.spire.presentation.PortionFormatEx recoveredValue384 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue383)).getDefaultTextRangeProperties();
                        com.spire.presentation.TriState recoveredValue385 = ((com.spire.presentation.packages.sprsxba)(arg2)).spr_u00A9_;
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue384)).isItalic((com.spire.presentation.TriState)(recoveredValue385));
                        joinrecoveredValue386: {
                  if (recoveredValue168 == null) {
                           
                           break joinrecoveredValue386;
                        } else {
                           com.spire.presentation.TextParagraphProperties recoveredValue388 = recoveredValue67[recoveredValue292];
                           com.spire.presentation.PortionFormatEx recoveredValue389 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue388)).getDefaultTextRangeProperties();
                           com.spire.presentation.drawing.FillFormat recoveredValue390 = ((com.spire.presentation.PortionFormatEx)(recoveredValue389)).getFill();
                           com.spire.presentation.drawing.FillFormatType recoveredValue391 = com.spire.presentation.drawing.FillFormatType.SOLID;
                           ((com.spire.presentation.drawing.FillFormat)(recoveredValue390)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue391));
                           com.spire.presentation.TextParagraphProperties recoveredValue392 = recoveredValue67[recoveredValue292];
                           com.spire.presentation.PortionFormatEx recoveredValue393 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue392)).getDefaultTextRangeProperties();
                           com.spire.presentation.drawing.FillFormat recoveredValue394 = ((com.spire.presentation.PortionFormatEx)(recoveredValue393)).getFill();
                           com.spire.presentation.drawing.ColorFormat recoveredValue395 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue394)).getSolidColor();
                           com.spire.presentation.drawing.SchemeColor recoveredValue396 = com.spire.presentation.drawing.SchemeColor.STYLE_COLOR;
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue395)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue396));
                           
                           break joinrecoveredValue386;
                        }
                        }
                        int recoveredValue398 = recoveredValue292 + (1);
                        int recoveredValue399 = (int)(recoveredValue398);
                        int recoveredValue400 = (int)(recoveredValue398);
                        recoveredValue292 = recoveredValue399;
                        recoveredValue293 = recoveredValue400;
                        continue looprecoveredValue294;
                     }
                  }
                  }
                  case 3: {
                  com.spire.presentation.FontCollectionIndex recoveredValue401 = ((com.spire.presentation.packages.sprsxba)(arg2)).spr_u00B6_;
                  com.spire.presentation.FontCollectionIndex recoveredValue402 = recoveredValue401;
                  int[] recoveredValue403 = com.spire.presentation.packages.sprlaca.spr_u2031_;
                  int recoveredValue404 = ((com.spire.presentation.FontCollectionIndex)(recoveredValue402)).ordinal();
                  int recoveredValue405 = recoveredValue403[recoveredValue404];
                  switch ((int)(recoveredValue405)) {
                     case 1: default: {
                     com.spire.presentation.ActiveSlide recoveredValue406 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                     com.spire.presentation.Theme recoveredValue407 = ((com.spire.presentation.ActiveSlide)(recoveredValue406)).getTheme();
                     com.spire.presentation.FontScheme recoveredValue408 = ((com.spire.presentation.Theme)(recoveredValue407)).getFontScheme();
                     com.spire.presentation.LocaleFonts recoveredValue409 = ((com.spire.presentation.FontScheme)(recoveredValue408)).getMinorFont();
                     com.spire.presentation.LocaleFonts recoveredValue410 = recoveredValue409;
                     int recoveredValue411 = 0;
                     int recoveredValue412 = (int)(recoveredValue411);
                     int recoveredValue413 = (int)(0);
                     looprecoveredValue414: while (true) {
                        int recoveredValue415 = recoveredValue67.length;
                        if (recoveredValue413 >= recoveredValue415) {
                           com.spire.presentation.TextStyle recoveredValue416 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                           if (recoveredValue416 == null) {
                              com.spire.presentation.LocaleFonts recoveredValue425;
                              joinrecoveredValue417: {
                        if (recoveredValue410 != null) {
                                 recoveredValue425 = (com.spire.presentation.LocaleFonts)(recoveredValue410);
                                 break joinrecoveredValue417;
                              } else {
                                 com.spire.presentation.ActiveSlide recoveredValue419 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                                 com.spire.presentation.Theme recoveredValue420 = ((com.spire.presentation.ActiveSlide)(recoveredValue419)).getTheme();
                                 com.spire.presentation.FontScheme recoveredValue421 = ((com.spire.presentation.Theme)(recoveredValue420)).getFontScheme();
                                 com.spire.presentation.LocaleFonts recoveredValue422 = ((com.spire.presentation.FontScheme)(recoveredValue421)).getMinorFont();
                                 com.spire.presentation.LocaleFonts recoveredValue423 = recoveredValue422;
                                 recoveredValue425 = (com.spire.presentation.LocaleFonts)(recoveredValue423);
                                 break joinrecoveredValue417;
                              }
                              }
                              com.spire.presentation.collections.ParagraphCollection recoveredValue427;
                              int recoveredValue428;
                              double recoveredValue429;
                              float recoveredValue430;
                              com.spire.presentation.TriState recoveredValue431;
                              com.spire.presentation.TriState recoveredValue432;
                              int recoveredValue436;
                              com.spire.presentation.TextAnchorType recoveredValue437;
                              com.spire.presentation.TextAnchorType recoveredValue438;
                              com.spire.presentation.TextAnchorType recoveredValue444;
                              com.spire.presentation.TriState recoveredValue445;
                              com.spire.presentation.TriState recoveredValue446;
                              int recoveredValue450;
                              com.spire.presentation.ISlideComponent recoveredValue451;
                              com.spire.presentation.packages.sprnhca recoveredValue452 = new com.spire.presentation.packages.sprnhca((switch (0) { default -> {
                                 recoveredValue427 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
                                 recoveredValue428 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222C_;
                                 recoveredValue429 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232D_;
                                 recoveredValue430 = (float)(recoveredValue429);
                                 recoveredValue431 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u201C_;
                                 recoveredValue432 = com.spire.presentation.TriState.FALSE;
                                 joinrecoveredValue433: {
                        if (((java.lang.Object)(recoveredValue431)) == ((java.lang.Object)(recoveredValue432))) {
                                 recoveredValue436 = (int)(0);
                                 break joinrecoveredValue433;
                              } else {
                                 recoveredValue436 = (int)(1);
                                 break joinrecoveredValue433;
                              }
                              }
                                 recoveredValue437 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                 recoveredValue438 = com.spire.presentation.TextAnchorType.NONE;
                                 joinrecoveredValue439: {
                        if (((java.lang.Object)(recoveredValue437)) != ((java.lang.Object)(recoveredValue438))) {
                                 com.spire.presentation.TextAnchorType recoveredValue440 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                 recoveredValue444 = (com.spire.presentation.TextAnchorType)(recoveredValue440);
                                 break joinrecoveredValue439;
                              } else {
                                 com.spire.presentation.TextAnchorType recoveredValue442 = ((com.spire.presentation.Cell)(recoveredValue48)).getTextAnchorType();
                                 recoveredValue444 = (com.spire.presentation.TextAnchorType)(recoveredValue442);
                                 break joinrecoveredValue439;
                              }
                              }
                                 recoveredValue445 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u00A7_;
                                 recoveredValue446 = com.spire.presentation.TriState.TRUE;
                                 joinrecoveredValue447: {
                        if (((java.lang.Object)(recoveredValue445)) != ((java.lang.Object)(recoveredValue446))) {
                                 recoveredValue450 = (int)(0);
                                 break joinrecoveredValue447;
                              } else {
                                 recoveredValue450 = (int)(1);
                                 break joinrecoveredValue447;
                              }
                              }
                                 recoveredValue451 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                                 yield (com.spire.presentation.TextParagraphProperties[])(recoveredValue67);
                              } }), (com.spire.presentation.collections.ParagraphCollection)(recoveredValue427), (float)(recoveredValue20), (float)(recoveredValue21), (int)(recoveredValue428), (float)(recoveredValue430), (boolean)(((recoveredValue436 & 1) != 0)), (com.spire.presentation.TextAnchorType)(recoveredValue444), (boolean)(((recoveredValue450 & 1) != 0)), (com.spire.presentation.ActiveSlide)(recoveredValue27), (com.spire.presentation.packages.sprodr)(recoveredValue168), (com.spire.presentation.LocaleFonts)(recoveredValue425), (com.spire.presentation.FontCollectionIndex)(recoveredValue402), (float)(1.0F), (float)(0.0F), (int)(recoveredValue44), (java.lang.Object)(recoveredValue451), (com.spire.presentation.VerticalTextType)(recoveredValue1), (com.spire.presentation.packages.spraeca)(arg3));
                              ((com.spire.presentation.packages.sprxbca)(this)).spr_u2326_ = recoveredValue452;
                              return;
                           } else {
                              int recoveredValue453 = 0;
                              int recoveredValue454 = (int)(recoveredValue453);
                              int recoveredValue455 = (int)(0);
                              looprecoveredValue456: while (true) {
                                 int recoveredValue457 = recoveredValue67.length;
                                 if (recoveredValue455 >= recoveredValue457) {
                                    com.spire.presentation.LocaleFonts recoveredValue466;
                                    joinrecoveredValue458: {
                              if (recoveredValue410 != null) {
                                       recoveredValue466 = (com.spire.presentation.LocaleFonts)(recoveredValue410);
                                       break joinrecoveredValue458;
                                    } else {
                                       com.spire.presentation.ActiveSlide recoveredValue460 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                                       com.spire.presentation.Theme recoveredValue461 = ((com.spire.presentation.ActiveSlide)(recoveredValue460)).getTheme();
                                       com.spire.presentation.FontScheme recoveredValue462 = ((com.spire.presentation.Theme)(recoveredValue461)).getFontScheme();
                                       com.spire.presentation.LocaleFonts recoveredValue463 = ((com.spire.presentation.FontScheme)(recoveredValue462)).getMinorFont();
                                       com.spire.presentation.LocaleFonts recoveredValue464 = recoveredValue463;
                                       recoveredValue466 = (com.spire.presentation.LocaleFonts)(recoveredValue464);
                                       break joinrecoveredValue458;
                                    }
                                    }
                                    com.spire.presentation.collections.ParagraphCollection recoveredValue468;
                                    int recoveredValue469;
                                    double recoveredValue470;
                                    float recoveredValue471;
                                    com.spire.presentation.TriState recoveredValue472;
                                    com.spire.presentation.TriState recoveredValue473;
                                    int recoveredValue477;
                                    com.spire.presentation.TextAnchorType recoveredValue478;
                                    com.spire.presentation.TextAnchorType recoveredValue479;
                                    com.spire.presentation.TextAnchorType recoveredValue485;
                                    com.spire.presentation.TriState recoveredValue486;
                                    com.spire.presentation.TriState recoveredValue487;
                                    int recoveredValue491;
                                    com.spire.presentation.ISlideComponent recoveredValue492;
                                    com.spire.presentation.packages.sprnhca recoveredValue493 = new com.spire.presentation.packages.sprnhca((switch (0) { default -> {
                                       recoveredValue468 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
                                       recoveredValue469 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222C_;
                                       recoveredValue470 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232D_;
                                       recoveredValue471 = (float)(recoveredValue470);
                                       recoveredValue472 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u201C_;
                                       recoveredValue473 = com.spire.presentation.TriState.FALSE;
                                       joinrecoveredValue474: {
                              if (((java.lang.Object)(recoveredValue472)) == ((java.lang.Object)(recoveredValue473))) {
                                       recoveredValue477 = (int)(0);
                                       break joinrecoveredValue474;
                                    } else {
                                       recoveredValue477 = (int)(1);
                                       break joinrecoveredValue474;
                                    }
                                    }
                                       recoveredValue478 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                       recoveredValue479 = com.spire.presentation.TextAnchorType.NONE;
                                       joinrecoveredValue480: {
                              if (((java.lang.Object)(recoveredValue478)) != ((java.lang.Object)(recoveredValue479))) {
                                       com.spire.presentation.TextAnchorType recoveredValue481 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                       recoveredValue485 = (com.spire.presentation.TextAnchorType)(recoveredValue481);
                                       break joinrecoveredValue480;
                                    } else {
                                       com.spire.presentation.TextAnchorType recoveredValue483 = ((com.spire.presentation.Cell)(recoveredValue48)).getTextAnchorType();
                                       recoveredValue485 = (com.spire.presentation.TextAnchorType)(recoveredValue483);
                                       break joinrecoveredValue480;
                                    }
                                    }
                                       recoveredValue486 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u00A7_;
                                       recoveredValue487 = com.spire.presentation.TriState.TRUE;
                                       joinrecoveredValue488: {
                              if (((java.lang.Object)(recoveredValue486)) != ((java.lang.Object)(recoveredValue487))) {
                                       recoveredValue491 = (int)(0);
                                       break joinrecoveredValue488;
                                    } else {
                                       recoveredValue491 = (int)(1);
                                       break joinrecoveredValue488;
                                    }
                                    }
                                       recoveredValue492 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                                       yield (com.spire.presentation.TextParagraphProperties[])(recoveredValue67);
                                    } }), (com.spire.presentation.collections.ParagraphCollection)(recoveredValue468), (float)(recoveredValue20), (float)(recoveredValue21), (int)(recoveredValue469), (float)(recoveredValue471), (boolean)(((recoveredValue477 & 1) != 0)), (com.spire.presentation.TextAnchorType)(recoveredValue485), (boolean)(((recoveredValue491 & 1) != 0)), (com.spire.presentation.ActiveSlide)(recoveredValue27), (com.spire.presentation.packages.sprodr)(recoveredValue168), (com.spire.presentation.LocaleFonts)(recoveredValue466), (com.spire.presentation.FontCollectionIndex)(recoveredValue402), (float)(1.0F), (float)(0.0F), (int)(recoveredValue44), (java.lang.Object)(recoveredValue492), (com.spire.presentation.VerticalTextType)(recoveredValue1), (com.spire.presentation.packages.spraeca)(arg3));
                                    ((com.spire.presentation.packages.sprxbca)(this)).spr_u2326_ = recoveredValue493;
                                    return;
                                 } else {
                                    com.spire.presentation.TextStyle recoveredValue494 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                                    com.spire.presentation.TextParagraphProperties recoveredValue495 = recoveredValue67[recoveredValue454];
                                    com.spire.presentation.TextParagraphProperties recoveredValue496 = ((com.spire.presentation.TextStyle)(recoveredValue494)).spr_u203B__u3028_((int)(recoveredValue454), (com.spire.presentation.TextParagraphProperties)(recoveredValue495));
                                    int recoveredValue497 = recoveredValue454 + (1);
                                    ((java.lang.Object[])(recoveredValue67))[recoveredValue454] = recoveredValue496;
                                    int recoveredValue498 = (int)(recoveredValue497);
                                    int recoveredValue499 = (int)(recoveredValue497);
                                    recoveredValue454 = recoveredValue498;
                                    recoveredValue455 = recoveredValue499;
                                    continue looprecoveredValue456;
                                 }
                              }
                           }
                        } else {
                           com.spire.presentation.TextParagraphProperties recoveredValue500 = recoveredValue67[recoveredValue412];
                           com.spire.presentation.PortionFormatEx recoveredValue501 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue500)).getDefaultTextRangeProperties();
                           com.spire.presentation.TriState recoveredValue502 = ((com.spire.presentation.packages.sprsxba)(arg2)).spr_u2031_;
                           ((com.spire.presentation.PortionFormatEx)(recoveredValue501)).isBold((com.spire.presentation.TriState)(recoveredValue502));
                           com.spire.presentation.TextParagraphProperties recoveredValue503 = recoveredValue67[recoveredValue412];
                           com.spire.presentation.PortionFormatEx recoveredValue504 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue503)).getDefaultTextRangeProperties();
                           com.spire.presentation.TriState recoveredValue505 = ((com.spire.presentation.packages.sprsxba)(arg2)).spr_u00A9_;
                           ((com.spire.presentation.PortionFormatEx)(recoveredValue504)).isItalic((com.spire.presentation.TriState)(recoveredValue505));
                           joinrecoveredValue506: {
                     if (recoveredValue168 == null) {
                              
                              break joinrecoveredValue506;
                           } else {
                              com.spire.presentation.TextParagraphProperties recoveredValue508 = recoveredValue67[recoveredValue412];
                              com.spire.presentation.PortionFormatEx recoveredValue509 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue508)).getDefaultTextRangeProperties();
                              com.spire.presentation.drawing.FillFormat recoveredValue510 = ((com.spire.presentation.PortionFormatEx)(recoveredValue509)).getFill();
                              com.spire.presentation.drawing.FillFormatType recoveredValue511 = com.spire.presentation.drawing.FillFormatType.SOLID;
                              ((com.spire.presentation.drawing.FillFormat)(recoveredValue510)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue511));
                              com.spire.presentation.TextParagraphProperties recoveredValue512 = recoveredValue67[recoveredValue412];
                              com.spire.presentation.PortionFormatEx recoveredValue513 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue512)).getDefaultTextRangeProperties();
                              com.spire.presentation.drawing.FillFormat recoveredValue514 = ((com.spire.presentation.PortionFormatEx)(recoveredValue513)).getFill();
                              com.spire.presentation.drawing.ColorFormat recoveredValue515 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue514)).getSolidColor();
                              com.spire.presentation.drawing.SchemeColor recoveredValue516 = com.spire.presentation.drawing.SchemeColor.STYLE_COLOR;
                              ((com.spire.presentation.drawing.ColorFormat)(recoveredValue515)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue516));
                              
                              break joinrecoveredValue506;
                           }
                           }
                           int recoveredValue518 = recoveredValue412 + (1);
                           int recoveredValue519 = (int)(recoveredValue518);
                           int recoveredValue520 = (int)(recoveredValue518);
                           recoveredValue412 = recoveredValue519;
                           recoveredValue413 = recoveredValue520;
                           continue looprecoveredValue414;
                        }
                     }
                     }
                     case 2: {
                     if (0 != 0) {
                        com.spire.presentation.packages.sprxbca recoveredValue521 = (com.spire.presentation.packages.sprxbca)(this);
                        looprecoveredValue522: while (true) {
                           if (0 != 0) {
                              com.spire.presentation.packages.sprxbca recoveredValue523 = (com.spire.presentation.packages.sprxbca)(recoveredValue521);
                              recoveredValue521 = recoveredValue523;
                              continue looprecoveredValue522;
                           } else {
                              com.spire.presentation.ActiveSlide recoveredValue524 = ((com.spire.presentation.packages.sprxbca)(recoveredValue521)).getSlide();
                              com.spire.presentation.Theme recoveredValue525 = ((com.spire.presentation.ActiveSlide)(recoveredValue524)).getTheme();
                              com.spire.presentation.FontScheme recoveredValue526 = ((com.spire.presentation.Theme)(recoveredValue525)).getFontScheme();
                              com.spire.presentation.LocaleFonts recoveredValue527 = ((com.spire.presentation.FontScheme)(recoveredValue526)).getMajorFont();
                              com.spire.presentation.LocaleFonts recoveredValue528 = recoveredValue527;
                              int recoveredValue529 = 0;
                              int recoveredValue530 = (int)(recoveredValue529);
                              int recoveredValue531 = (int)(0);
                              looprecoveredValue532: while (true) {
                                 int recoveredValue533 = recoveredValue67.length;
                                 if (recoveredValue531 >= recoveredValue533) {
                                    com.spire.presentation.TextStyle recoveredValue534 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                                    if (recoveredValue534 == null) {
                                       com.spire.presentation.LocaleFonts recoveredValue543;
                                       joinrecoveredValue535: {
                                 if (recoveredValue528 != null) {
                                          recoveredValue543 = (com.spire.presentation.LocaleFonts)(recoveredValue528);
                                          break joinrecoveredValue535;
                                       } else {
                                          com.spire.presentation.ActiveSlide recoveredValue537 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                                          com.spire.presentation.Theme recoveredValue538 = ((com.spire.presentation.ActiveSlide)(recoveredValue537)).getTheme();
                                          com.spire.presentation.FontScheme recoveredValue539 = ((com.spire.presentation.Theme)(recoveredValue538)).getFontScheme();
                                          com.spire.presentation.LocaleFonts recoveredValue540 = ((com.spire.presentation.FontScheme)(recoveredValue539)).getMinorFont();
                                          com.spire.presentation.LocaleFonts recoveredValue541 = recoveredValue540;
                                          recoveredValue543 = (com.spire.presentation.LocaleFonts)(recoveredValue541);
                                          break joinrecoveredValue535;
                                       }
                                       }
                                       com.spire.presentation.collections.ParagraphCollection recoveredValue545;
                                       int recoveredValue546;
                                       double recoveredValue547;
                                       float recoveredValue548;
                                       com.spire.presentation.TriState recoveredValue549;
                                       com.spire.presentation.TriState recoveredValue550;
                                       int recoveredValue554;
                                       com.spire.presentation.TextAnchorType recoveredValue555;
                                       com.spire.presentation.TextAnchorType recoveredValue556;
                                       com.spire.presentation.TextAnchorType recoveredValue562;
                                       com.spire.presentation.TriState recoveredValue563;
                                       com.spire.presentation.TriState recoveredValue564;
                                       int recoveredValue568;
                                       com.spire.presentation.ISlideComponent recoveredValue569;
                                       com.spire.presentation.packages.sprnhca recoveredValue570 = new com.spire.presentation.packages.sprnhca((switch (0) { default -> {
                                          recoveredValue545 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
                                          recoveredValue546 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222C_;
                                          recoveredValue547 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232D_;
                                          recoveredValue548 = (float)(recoveredValue547);
                                          recoveredValue549 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u201C_;
                                          recoveredValue550 = com.spire.presentation.TriState.FALSE;
                                          joinrecoveredValue551: {
                                 if (((java.lang.Object)(recoveredValue549)) == ((java.lang.Object)(recoveredValue550))) {
                                          recoveredValue554 = (int)(0);
                                          break joinrecoveredValue551;
                                       } else {
                                          recoveredValue554 = (int)(1);
                                          break joinrecoveredValue551;
                                       }
                                       }
                                          recoveredValue555 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                          recoveredValue556 = com.spire.presentation.TextAnchorType.NONE;
                                          joinrecoveredValue557: {
                                 if (((java.lang.Object)(recoveredValue555)) != ((java.lang.Object)(recoveredValue556))) {
                                          com.spire.presentation.TextAnchorType recoveredValue558 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                          recoveredValue562 = (com.spire.presentation.TextAnchorType)(recoveredValue558);
                                          break joinrecoveredValue557;
                                       } else {
                                          com.spire.presentation.TextAnchorType recoveredValue560 = ((com.spire.presentation.Cell)(recoveredValue48)).getTextAnchorType();
                                          recoveredValue562 = (com.spire.presentation.TextAnchorType)(recoveredValue560);
                                          break joinrecoveredValue557;
                                       }
                                       }
                                          recoveredValue563 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u00A7_;
                                          recoveredValue564 = com.spire.presentation.TriState.TRUE;
                                          joinrecoveredValue565: {
                                 if (((java.lang.Object)(recoveredValue563)) != ((java.lang.Object)(recoveredValue564))) {
                                          recoveredValue568 = (int)(0);
                                          break joinrecoveredValue565;
                                       } else {
                                          recoveredValue568 = (int)(1);
                                          break joinrecoveredValue565;
                                       }
                                       }
                                          recoveredValue569 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                                          yield (com.spire.presentation.TextParagraphProperties[])(recoveredValue67);
                                       } }), (com.spire.presentation.collections.ParagraphCollection)(recoveredValue545), (float)(recoveredValue20), (float)(recoveredValue21), (int)(recoveredValue546), (float)(recoveredValue548), (boolean)(((recoveredValue554 & 1) != 0)), (com.spire.presentation.TextAnchorType)(recoveredValue562), (boolean)(((recoveredValue568 & 1) != 0)), (com.spire.presentation.ActiveSlide)(recoveredValue27), (com.spire.presentation.packages.sprodr)(recoveredValue168), (com.spire.presentation.LocaleFonts)(recoveredValue543), (com.spire.presentation.FontCollectionIndex)(recoveredValue402), (float)(1.0F), (float)(0.0F), (int)(recoveredValue44), (java.lang.Object)(recoveredValue569), (com.spire.presentation.VerticalTextType)(recoveredValue1), (com.spire.presentation.packages.spraeca)(arg3));
                                       ((com.spire.presentation.packages.sprxbca)(this)).spr_u2326_ = recoveredValue570;
                                       return;
                                    } else {
                                       int recoveredValue571 = 0;
                                       int recoveredValue572 = (int)(recoveredValue571);
                                       int recoveredValue573 = (int)(0);
                                       looprecoveredValue574: while (true) {
                                          int recoveredValue575 = recoveredValue67.length;
                                          if (recoveredValue573 >= recoveredValue575) {
                                             com.spire.presentation.LocaleFonts recoveredValue584;
                                             joinrecoveredValue576: {
                                       if (recoveredValue528 != null) {
                                                recoveredValue584 = (com.spire.presentation.LocaleFonts)(recoveredValue528);
                                                break joinrecoveredValue576;
                                             } else {
                                                com.spire.presentation.ActiveSlide recoveredValue578 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                                                com.spire.presentation.Theme recoveredValue579 = ((com.spire.presentation.ActiveSlide)(recoveredValue578)).getTheme();
                                                com.spire.presentation.FontScheme recoveredValue580 = ((com.spire.presentation.Theme)(recoveredValue579)).getFontScheme();
                                                com.spire.presentation.LocaleFonts recoveredValue581 = ((com.spire.presentation.FontScheme)(recoveredValue580)).getMinorFont();
                                                com.spire.presentation.LocaleFonts recoveredValue582 = recoveredValue581;
                                                recoveredValue584 = (com.spire.presentation.LocaleFonts)(recoveredValue582);
                                                break joinrecoveredValue576;
                                             }
                                             }
                                             com.spire.presentation.collections.ParagraphCollection recoveredValue586;
                                             int recoveredValue587;
                                             double recoveredValue588;
                                             float recoveredValue589;
                                             com.spire.presentation.TriState recoveredValue590;
                                             com.spire.presentation.TriState recoveredValue591;
                                             int recoveredValue595;
                                             com.spire.presentation.TextAnchorType recoveredValue596;
                                             com.spire.presentation.TextAnchorType recoveredValue597;
                                             com.spire.presentation.TextAnchorType recoveredValue603;
                                             com.spire.presentation.TriState recoveredValue604;
                                             com.spire.presentation.TriState recoveredValue605;
                                             int recoveredValue609;
                                             com.spire.presentation.ISlideComponent recoveredValue610;
                                             com.spire.presentation.packages.sprnhca recoveredValue611 = new com.spire.presentation.packages.sprnhca((switch (0) { default -> {
                                                recoveredValue586 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
                                                recoveredValue587 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222C_;
                                                recoveredValue588 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232D_;
                                                recoveredValue589 = (float)(recoveredValue588);
                                                recoveredValue590 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u201C_;
                                                recoveredValue591 = com.spire.presentation.TriState.FALSE;
                                                joinrecoveredValue592: {
                                       if (((java.lang.Object)(recoveredValue590)) == ((java.lang.Object)(recoveredValue591))) {
                                                recoveredValue595 = (int)(0);
                                                break joinrecoveredValue592;
                                             } else {
                                                recoveredValue595 = (int)(1);
                                                break joinrecoveredValue592;
                                             }
                                             }
                                                recoveredValue596 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                                recoveredValue597 = com.spire.presentation.TextAnchorType.NONE;
                                                joinrecoveredValue598: {
                                       if (((java.lang.Object)(recoveredValue596)) != ((java.lang.Object)(recoveredValue597))) {
                                                com.spire.presentation.TextAnchorType recoveredValue599 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                                recoveredValue603 = (com.spire.presentation.TextAnchorType)(recoveredValue599);
                                                break joinrecoveredValue598;
                                             } else {
                                                com.spire.presentation.TextAnchorType recoveredValue601 = ((com.spire.presentation.Cell)(recoveredValue48)).getTextAnchorType();
                                                recoveredValue603 = (com.spire.presentation.TextAnchorType)(recoveredValue601);
                                                break joinrecoveredValue598;
                                             }
                                             }
                                                recoveredValue604 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u00A7_;
                                                recoveredValue605 = com.spire.presentation.TriState.TRUE;
                                                joinrecoveredValue606: {
                                       if (((java.lang.Object)(recoveredValue604)) != ((java.lang.Object)(recoveredValue605))) {
                                                recoveredValue609 = (int)(0);
                                                break joinrecoveredValue606;
                                             } else {
                                                recoveredValue609 = (int)(1);
                                                break joinrecoveredValue606;
                                             }
                                             }
                                                recoveredValue610 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                                                yield (com.spire.presentation.TextParagraphProperties[])(recoveredValue67);
                                             } }), (com.spire.presentation.collections.ParagraphCollection)(recoveredValue586), (float)(recoveredValue20), (float)(recoveredValue21), (int)(recoveredValue587), (float)(recoveredValue589), (boolean)(((recoveredValue595 & 1) != 0)), (com.spire.presentation.TextAnchorType)(recoveredValue603), (boolean)(((recoveredValue609 & 1) != 0)), (com.spire.presentation.ActiveSlide)(recoveredValue27), (com.spire.presentation.packages.sprodr)(recoveredValue168), (com.spire.presentation.LocaleFonts)(recoveredValue584), (com.spire.presentation.FontCollectionIndex)(recoveredValue402), (float)(1.0F), (float)(0.0F), (int)(recoveredValue44), (java.lang.Object)(recoveredValue610), (com.spire.presentation.VerticalTextType)(recoveredValue1), (com.spire.presentation.packages.spraeca)(arg3));
                                             ((com.spire.presentation.packages.sprxbca)(this)).spr_u2326_ = recoveredValue611;
                                             return;
                                          } else {
                                             com.spire.presentation.TextStyle recoveredValue612 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                                             com.spire.presentation.TextParagraphProperties recoveredValue613 = recoveredValue67[recoveredValue572];
                                             com.spire.presentation.TextParagraphProperties recoveredValue614 = ((com.spire.presentation.TextStyle)(recoveredValue612)).spr_u203B__u3028_((int)(recoveredValue572), (com.spire.presentation.TextParagraphProperties)(recoveredValue613));
                                             int recoveredValue615 = recoveredValue572 + (1);
                                             ((java.lang.Object[])(recoveredValue67))[recoveredValue572] = recoveredValue614;
                                             int recoveredValue616 = (int)(recoveredValue615);
                                             int recoveredValue617 = (int)(recoveredValue615);
                                             recoveredValue572 = recoveredValue616;
                                             recoveredValue573 = recoveredValue617;
                                             continue looprecoveredValue574;
                                          }
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.TextParagraphProperties recoveredValue618 = recoveredValue67[recoveredValue530];
                                    com.spire.presentation.PortionFormatEx recoveredValue619 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue618)).getDefaultTextRangeProperties();
                                    com.spire.presentation.TriState recoveredValue620 = ((com.spire.presentation.packages.sprsxba)(arg2)).spr_u2031_;
                                    ((com.spire.presentation.PortionFormatEx)(recoveredValue619)).isBold((com.spire.presentation.TriState)(recoveredValue620));
                                    com.spire.presentation.TextParagraphProperties recoveredValue621 = recoveredValue67[recoveredValue530];
                                    com.spire.presentation.PortionFormatEx recoveredValue622 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue621)).getDefaultTextRangeProperties();
                                    com.spire.presentation.TriState recoveredValue623 = ((com.spire.presentation.packages.sprsxba)(arg2)).spr_u00A9_;
                                    ((com.spire.presentation.PortionFormatEx)(recoveredValue622)).isItalic((com.spire.presentation.TriState)(recoveredValue623));
                                    joinrecoveredValue624: {
                              if (recoveredValue168 == null) {
                                       
                                       break joinrecoveredValue624;
                                    } else {
                                       com.spire.presentation.TextParagraphProperties recoveredValue626 = recoveredValue67[recoveredValue530];
                                       com.spire.presentation.PortionFormatEx recoveredValue627 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue626)).getDefaultTextRangeProperties();
                                       com.spire.presentation.drawing.FillFormat recoveredValue628 = ((com.spire.presentation.PortionFormatEx)(recoveredValue627)).getFill();
                                       com.spire.presentation.drawing.FillFormatType recoveredValue629 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                       ((com.spire.presentation.drawing.FillFormat)(recoveredValue628)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue629));
                                       com.spire.presentation.TextParagraphProperties recoveredValue630 = recoveredValue67[recoveredValue530];
                                       com.spire.presentation.PortionFormatEx recoveredValue631 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue630)).getDefaultTextRangeProperties();
                                       com.spire.presentation.drawing.FillFormat recoveredValue632 = ((com.spire.presentation.PortionFormatEx)(recoveredValue631)).getFill();
                                       com.spire.presentation.drawing.ColorFormat recoveredValue633 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue632)).getSolidColor();
                                       com.spire.presentation.drawing.SchemeColor recoveredValue634 = com.spire.presentation.drawing.SchemeColor.STYLE_COLOR;
                                       ((com.spire.presentation.drawing.ColorFormat)(recoveredValue633)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue634));
                                       
                                       break joinrecoveredValue624;
                                    }
                                    }
                                    int recoveredValue636 = recoveredValue530 + (1);
                                    int recoveredValue637 = (int)(recoveredValue636);
                                    int recoveredValue638 = (int)(recoveredValue636);
                                    recoveredValue530 = recoveredValue637;
                                    recoveredValue531 = recoveredValue638;
                                    continue looprecoveredValue532;
                                 }
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.ActiveSlide recoveredValue639 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                        com.spire.presentation.Theme recoveredValue640 = ((com.spire.presentation.ActiveSlide)(recoveredValue639)).getTheme();
                        com.spire.presentation.FontScheme recoveredValue641 = ((com.spire.presentation.Theme)(recoveredValue640)).getFontScheme();
                        com.spire.presentation.LocaleFonts recoveredValue642 = ((com.spire.presentation.FontScheme)(recoveredValue641)).getMajorFont();
                        com.spire.presentation.LocaleFonts recoveredValue643 = recoveredValue642;
                        int recoveredValue644 = 0;
                        int recoveredValue645 = (int)(recoveredValue644);
                        int recoveredValue646 = (int)(0);
                        looprecoveredValue647: while (true) {
                           int recoveredValue648 = recoveredValue67.length;
                           if (recoveredValue646 >= recoveredValue648) {
                              com.spire.presentation.TextStyle recoveredValue649 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                              if (recoveredValue649 == null) {
                                 com.spire.presentation.LocaleFonts recoveredValue658;
                                 joinrecoveredValue650: {
                           if (recoveredValue643 != null) {
                                    recoveredValue658 = (com.spire.presentation.LocaleFonts)(recoveredValue643);
                                    break joinrecoveredValue650;
                                 } else {
                                    com.spire.presentation.ActiveSlide recoveredValue652 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                                    com.spire.presentation.Theme recoveredValue653 = ((com.spire.presentation.ActiveSlide)(recoveredValue652)).getTheme();
                                    com.spire.presentation.FontScheme recoveredValue654 = ((com.spire.presentation.Theme)(recoveredValue653)).getFontScheme();
                                    com.spire.presentation.LocaleFonts recoveredValue655 = ((com.spire.presentation.FontScheme)(recoveredValue654)).getMinorFont();
                                    com.spire.presentation.LocaleFonts recoveredValue656 = recoveredValue655;
                                    recoveredValue658 = (com.spire.presentation.LocaleFonts)(recoveredValue656);
                                    break joinrecoveredValue650;
                                 }
                                 }
                                 com.spire.presentation.collections.ParagraphCollection recoveredValue660;
                                 int recoveredValue661;
                                 double recoveredValue662;
                                 float recoveredValue663;
                                 com.spire.presentation.TriState recoveredValue664;
                                 com.spire.presentation.TriState recoveredValue665;
                                 int recoveredValue669;
                                 com.spire.presentation.TextAnchorType recoveredValue670;
                                 com.spire.presentation.TextAnchorType recoveredValue671;
                                 com.spire.presentation.TextAnchorType recoveredValue677;
                                 com.spire.presentation.TriState recoveredValue678;
                                 com.spire.presentation.TriState recoveredValue679;
                                 int recoveredValue683;
                                 com.spire.presentation.ISlideComponent recoveredValue684;
                                 com.spire.presentation.packages.sprnhca recoveredValue685 = new com.spire.presentation.packages.sprnhca((switch (0) { default -> {
                                    recoveredValue660 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
                                    recoveredValue661 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222C_;
                                    recoveredValue662 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232D_;
                                    recoveredValue663 = (float)(recoveredValue662);
                                    recoveredValue664 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u201C_;
                                    recoveredValue665 = com.spire.presentation.TriState.FALSE;
                                    joinrecoveredValue666: {
                           if (((java.lang.Object)(recoveredValue664)) == ((java.lang.Object)(recoveredValue665))) {
                                    recoveredValue669 = (int)(0);
                                    break joinrecoveredValue666;
                                 } else {
                                    recoveredValue669 = (int)(1);
                                    break joinrecoveredValue666;
                                 }
                                 }
                                    recoveredValue670 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                    recoveredValue671 = com.spire.presentation.TextAnchorType.NONE;
                                    joinrecoveredValue672: {
                           if (((java.lang.Object)(recoveredValue670)) != ((java.lang.Object)(recoveredValue671))) {
                                    com.spire.presentation.TextAnchorType recoveredValue673 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                    recoveredValue677 = (com.spire.presentation.TextAnchorType)(recoveredValue673);
                                    break joinrecoveredValue672;
                                 } else {
                                    com.spire.presentation.TextAnchorType recoveredValue675 = ((com.spire.presentation.Cell)(recoveredValue48)).getTextAnchorType();
                                    recoveredValue677 = (com.spire.presentation.TextAnchorType)(recoveredValue675);
                                    break joinrecoveredValue672;
                                 }
                                 }
                                    recoveredValue678 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u00A7_;
                                    recoveredValue679 = com.spire.presentation.TriState.TRUE;
                                    joinrecoveredValue680: {
                           if (((java.lang.Object)(recoveredValue678)) != ((java.lang.Object)(recoveredValue679))) {
                                    recoveredValue683 = (int)(0);
                                    break joinrecoveredValue680;
                                 } else {
                                    recoveredValue683 = (int)(1);
                                    break joinrecoveredValue680;
                                 }
                                 }
                                    recoveredValue684 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                                    yield (com.spire.presentation.TextParagraphProperties[])(recoveredValue67);
                                 } }), (com.spire.presentation.collections.ParagraphCollection)(recoveredValue660), (float)(recoveredValue20), (float)(recoveredValue21), (int)(recoveredValue661), (float)(recoveredValue663), (boolean)(((recoveredValue669 & 1) != 0)), (com.spire.presentation.TextAnchorType)(recoveredValue677), (boolean)(((recoveredValue683 & 1) != 0)), (com.spire.presentation.ActiveSlide)(recoveredValue27), (com.spire.presentation.packages.sprodr)(recoveredValue168), (com.spire.presentation.LocaleFonts)(recoveredValue658), (com.spire.presentation.FontCollectionIndex)(recoveredValue402), (float)(1.0F), (float)(0.0F), (int)(recoveredValue44), (java.lang.Object)(recoveredValue684), (com.spire.presentation.VerticalTextType)(recoveredValue1), (com.spire.presentation.packages.spraeca)(arg3));
                                 ((com.spire.presentation.packages.sprxbca)(this)).spr_u2326_ = recoveredValue685;
                                 return;
                              } else {
                                 int recoveredValue686 = 0;
                                 int recoveredValue687 = (int)(recoveredValue686);
                                 int recoveredValue688 = (int)(0);
                                 looprecoveredValue689: while (true) {
                                    int recoveredValue690 = recoveredValue67.length;
                                    if (recoveredValue688 >= recoveredValue690) {
                                       com.spire.presentation.LocaleFonts recoveredValue699;
                                       joinrecoveredValue691: {
                                 if (recoveredValue643 != null) {
                                          recoveredValue699 = (com.spire.presentation.LocaleFonts)(recoveredValue643);
                                          break joinrecoveredValue691;
                                       } else {
                                          com.spire.presentation.ActiveSlide recoveredValue693 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                                          com.spire.presentation.Theme recoveredValue694 = ((com.spire.presentation.ActiveSlide)(recoveredValue693)).getTheme();
                                          com.spire.presentation.FontScheme recoveredValue695 = ((com.spire.presentation.Theme)(recoveredValue694)).getFontScheme();
                                          com.spire.presentation.LocaleFonts recoveredValue696 = ((com.spire.presentation.FontScheme)(recoveredValue695)).getMinorFont();
                                          com.spire.presentation.LocaleFonts recoveredValue697 = recoveredValue696;
                                          recoveredValue699 = (com.spire.presentation.LocaleFonts)(recoveredValue697);
                                          break joinrecoveredValue691;
                                       }
                                       }
                                       com.spire.presentation.collections.ParagraphCollection recoveredValue701;
                                       int recoveredValue702;
                                       double recoveredValue703;
                                       float recoveredValue704;
                                       com.spire.presentation.TriState recoveredValue705;
                                       com.spire.presentation.TriState recoveredValue706;
                                       int recoveredValue710;
                                       com.spire.presentation.TextAnchorType recoveredValue711;
                                       com.spire.presentation.TextAnchorType recoveredValue712;
                                       com.spire.presentation.TextAnchorType recoveredValue718;
                                       com.spire.presentation.TriState recoveredValue719;
                                       com.spire.presentation.TriState recoveredValue720;
                                       int recoveredValue724;
                                       com.spire.presentation.ISlideComponent recoveredValue725;
                                       com.spire.presentation.packages.sprnhca recoveredValue726 = new com.spire.presentation.packages.sprnhca((switch (0) { default -> {
                                          recoveredValue701 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
                                          recoveredValue702 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222C_;
                                          recoveredValue703 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232D_;
                                          recoveredValue704 = (float)(recoveredValue703);
                                          recoveredValue705 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u201C_;
                                          recoveredValue706 = com.spire.presentation.TriState.FALSE;
                                          joinrecoveredValue707: {
                                 if (((java.lang.Object)(recoveredValue705)) == ((java.lang.Object)(recoveredValue706))) {
                                          recoveredValue710 = (int)(0);
                                          break joinrecoveredValue707;
                                       } else {
                                          recoveredValue710 = (int)(1);
                                          break joinrecoveredValue707;
                                       }
                                       }
                                          recoveredValue711 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                          recoveredValue712 = com.spire.presentation.TextAnchorType.NONE;
                                          joinrecoveredValue713: {
                                 if (((java.lang.Object)(recoveredValue711)) != ((java.lang.Object)(recoveredValue712))) {
                                          com.spire.presentation.TextAnchorType recoveredValue714 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                          recoveredValue718 = (com.spire.presentation.TextAnchorType)(recoveredValue714);
                                          break joinrecoveredValue713;
                                       } else {
                                          com.spire.presentation.TextAnchorType recoveredValue716 = ((com.spire.presentation.Cell)(recoveredValue48)).getTextAnchorType();
                                          recoveredValue718 = (com.spire.presentation.TextAnchorType)(recoveredValue716);
                                          break joinrecoveredValue713;
                                       }
                                       }
                                          recoveredValue719 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u00A7_;
                                          recoveredValue720 = com.spire.presentation.TriState.TRUE;
                                          joinrecoveredValue721: {
                                 if (((java.lang.Object)(recoveredValue719)) != ((java.lang.Object)(recoveredValue720))) {
                                          recoveredValue724 = (int)(0);
                                          break joinrecoveredValue721;
                                       } else {
                                          recoveredValue724 = (int)(1);
                                          break joinrecoveredValue721;
                                       }
                                       }
                                          recoveredValue725 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                                          yield (com.spire.presentation.TextParagraphProperties[])(recoveredValue67);
                                       } }), (com.spire.presentation.collections.ParagraphCollection)(recoveredValue701), (float)(recoveredValue20), (float)(recoveredValue21), (int)(recoveredValue702), (float)(recoveredValue704), (boolean)(((recoveredValue710 & 1) != 0)), (com.spire.presentation.TextAnchorType)(recoveredValue718), (boolean)(((recoveredValue724 & 1) != 0)), (com.spire.presentation.ActiveSlide)(recoveredValue27), (com.spire.presentation.packages.sprodr)(recoveredValue168), (com.spire.presentation.LocaleFonts)(recoveredValue699), (com.spire.presentation.FontCollectionIndex)(recoveredValue402), (float)(1.0F), (float)(0.0F), (int)(recoveredValue44), (java.lang.Object)(recoveredValue725), (com.spire.presentation.VerticalTextType)(recoveredValue1), (com.spire.presentation.packages.spraeca)(arg3));
                                       ((com.spire.presentation.packages.sprxbca)(this)).spr_u2326_ = recoveredValue726;
                                       return;
                                    } else {
                                       com.spire.presentation.TextStyle recoveredValue727 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                                       com.spire.presentation.TextParagraphProperties recoveredValue728 = recoveredValue67[recoveredValue687];
                                       com.spire.presentation.TextParagraphProperties recoveredValue729 = ((com.spire.presentation.TextStyle)(recoveredValue727)).spr_u203B__u3028_((int)(recoveredValue687), (com.spire.presentation.TextParagraphProperties)(recoveredValue728));
                                       int recoveredValue730 = recoveredValue687 + (1);
                                       ((java.lang.Object[])(recoveredValue67))[recoveredValue687] = recoveredValue729;
                                       int recoveredValue731 = (int)(recoveredValue730);
                                       int recoveredValue732 = (int)(recoveredValue730);
                                       recoveredValue687 = recoveredValue731;
                                       recoveredValue688 = recoveredValue732;
                                       continue looprecoveredValue689;
                                    }
                                 }
                              }
                           } else {
                              com.spire.presentation.TextParagraphProperties recoveredValue733 = recoveredValue67[recoveredValue645];
                              com.spire.presentation.PortionFormatEx recoveredValue734 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue733)).getDefaultTextRangeProperties();
                              com.spire.presentation.TriState recoveredValue735 = ((com.spire.presentation.packages.sprsxba)(arg2)).spr_u2031_;
                              ((com.spire.presentation.PortionFormatEx)(recoveredValue734)).isBold((com.spire.presentation.TriState)(recoveredValue735));
                              com.spire.presentation.TextParagraphProperties recoveredValue736 = recoveredValue67[recoveredValue645];
                              com.spire.presentation.PortionFormatEx recoveredValue737 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue736)).getDefaultTextRangeProperties();
                              com.spire.presentation.TriState recoveredValue738 = ((com.spire.presentation.packages.sprsxba)(arg2)).spr_u00A9_;
                              ((com.spire.presentation.PortionFormatEx)(recoveredValue737)).isItalic((com.spire.presentation.TriState)(recoveredValue738));
                              joinrecoveredValue739: {
                        if (recoveredValue168 == null) {
                                 
                                 break joinrecoveredValue739;
                              } else {
                                 com.spire.presentation.TextParagraphProperties recoveredValue741 = recoveredValue67[recoveredValue645];
                                 com.spire.presentation.PortionFormatEx recoveredValue742 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue741)).getDefaultTextRangeProperties();
                                 com.spire.presentation.drawing.FillFormat recoveredValue743 = ((com.spire.presentation.PortionFormatEx)(recoveredValue742)).getFill();
                                 com.spire.presentation.drawing.FillFormatType recoveredValue744 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                 ((com.spire.presentation.drawing.FillFormat)(recoveredValue743)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue744));
                                 com.spire.presentation.TextParagraphProperties recoveredValue745 = recoveredValue67[recoveredValue645];
                                 com.spire.presentation.PortionFormatEx recoveredValue746 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue745)).getDefaultTextRangeProperties();
                                 com.spire.presentation.drawing.FillFormat recoveredValue747 = ((com.spire.presentation.PortionFormatEx)(recoveredValue746)).getFill();
                                 com.spire.presentation.drawing.ColorFormat recoveredValue748 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue747)).getSolidColor();
                                 com.spire.presentation.drawing.SchemeColor recoveredValue749 = com.spire.presentation.drawing.SchemeColor.STYLE_COLOR;
                                 ((com.spire.presentation.drawing.ColorFormat)(recoveredValue748)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue749));
                                 
                                 break joinrecoveredValue739;
                              }
                              }
                              int recoveredValue751 = recoveredValue645 + (1);
                              int recoveredValue752 = (int)(recoveredValue751);
                              int recoveredValue753 = (int)(recoveredValue751);
                              recoveredValue645 = recoveredValue752;
                              recoveredValue646 = recoveredValue753;
                              continue looprecoveredValue647;
                           }
                        }
                     }
                     }
                  }
                  }
                  default: {
                  int recoveredValue754 = 0;
                  int recoveredValue755 = (int)(recoveredValue754);
                  int recoveredValue756 = (int)(0);
                  looprecoveredValue757: while (true) {
                     int recoveredValue758 = recoveredValue67.length;
                     if (recoveredValue756 >= recoveredValue758) {
                        com.spire.presentation.TextStyle recoveredValue759 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                        if (recoveredValue759 == null) {
                           com.spire.presentation.LocaleFonts recoveredValue768;
                           joinrecoveredValue760: {
                     if (recoveredValue23 != null) {
                              recoveredValue768 = (com.spire.presentation.LocaleFonts)((com.spire.presentation.LocaleFonts)(recoveredValue23));
                              break joinrecoveredValue760;
                           } else {
                              com.spire.presentation.ActiveSlide recoveredValue762 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                              com.spire.presentation.Theme recoveredValue763 = ((com.spire.presentation.ActiveSlide)(recoveredValue762)).getTheme();
                              com.spire.presentation.FontScheme recoveredValue764 = ((com.spire.presentation.Theme)(recoveredValue763)).getFontScheme();
                              com.spire.presentation.LocaleFonts recoveredValue765 = ((com.spire.presentation.FontScheme)(recoveredValue764)).getMinorFont();
                              com.spire.presentation.LocaleFonts recoveredValue766 = recoveredValue765;
                              recoveredValue768 = (com.spire.presentation.LocaleFonts)(recoveredValue766);
                              break joinrecoveredValue760;
                           }
                           }
                           com.spire.presentation.collections.ParagraphCollection recoveredValue770;
                           int recoveredValue771;
                           double recoveredValue772;
                           float recoveredValue773;
                           com.spire.presentation.TriState recoveredValue774;
                           com.spire.presentation.TriState recoveredValue775;
                           int recoveredValue779;
                           com.spire.presentation.TextAnchorType recoveredValue780;
                           com.spire.presentation.TextAnchorType recoveredValue781;
                           com.spire.presentation.TextAnchorType recoveredValue787;
                           com.spire.presentation.TriState recoveredValue788;
                           com.spire.presentation.TriState recoveredValue789;
                           int recoveredValue793;
                           com.spire.presentation.ISlideComponent recoveredValue794;
                           com.spire.presentation.packages.sprnhca recoveredValue795 = new com.spire.presentation.packages.sprnhca((switch (0) { default -> {
                              recoveredValue770 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
                              recoveredValue771 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222C_;
                              recoveredValue772 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232D_;
                              recoveredValue773 = (float)(recoveredValue772);
                              recoveredValue774 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u201C_;
                              recoveredValue775 = com.spire.presentation.TriState.FALSE;
                              joinrecoveredValue776: {
                     if (((java.lang.Object)(recoveredValue774)) == ((java.lang.Object)(recoveredValue775))) {
                              recoveredValue779 = (int)(0);
                              break joinrecoveredValue776;
                           } else {
                              recoveredValue779 = (int)(1);
                              break joinrecoveredValue776;
                           }
                           }
                              recoveredValue780 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                              recoveredValue781 = com.spire.presentation.TextAnchorType.NONE;
                              joinrecoveredValue782: {
                     if (((java.lang.Object)(recoveredValue780)) != ((java.lang.Object)(recoveredValue781))) {
                              com.spire.presentation.TextAnchorType recoveredValue783 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                              recoveredValue787 = (com.spire.presentation.TextAnchorType)(recoveredValue783);
                              break joinrecoveredValue782;
                           } else {
                              com.spire.presentation.TextAnchorType recoveredValue785 = ((com.spire.presentation.Cell)(recoveredValue48)).getTextAnchorType();
                              recoveredValue787 = (com.spire.presentation.TextAnchorType)(recoveredValue785);
                              break joinrecoveredValue782;
                           }
                           }
                              recoveredValue788 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u00A7_;
                              recoveredValue789 = com.spire.presentation.TriState.TRUE;
                              joinrecoveredValue790: {
                     if (((java.lang.Object)(recoveredValue788)) != ((java.lang.Object)(recoveredValue789))) {
                              recoveredValue793 = (int)(0);
                              break joinrecoveredValue790;
                           } else {
                              recoveredValue793 = (int)(1);
                              break joinrecoveredValue790;
                           }
                           }
                              recoveredValue794 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                              yield (com.spire.presentation.TextParagraphProperties[])(recoveredValue67);
                           } }), (com.spire.presentation.collections.ParagraphCollection)(recoveredValue770), (float)(recoveredValue20), (float)(recoveredValue21), (int)(recoveredValue771), (float)(recoveredValue773), (boolean)(((recoveredValue779 & 1) != 0)), (com.spire.presentation.TextAnchorType)(recoveredValue787), (boolean)(((recoveredValue793 & 1) != 0)), (com.spire.presentation.ActiveSlide)(recoveredValue27), (com.spire.presentation.packages.sprodr)(recoveredValue168), (com.spire.presentation.LocaleFonts)(recoveredValue768), (com.spire.presentation.FontCollectionIndex)(recoveredValue25), (float)(1.0F), (float)(0.0F), (int)(recoveredValue44), (java.lang.Object)(recoveredValue794), (com.spire.presentation.VerticalTextType)(recoveredValue1), (com.spire.presentation.packages.spraeca)(arg3));
                           ((com.spire.presentation.packages.sprxbca)(this)).spr_u2326_ = recoveredValue795;
                           return;
                        } else {
                           int recoveredValue796 = 0;
                           int recoveredValue797 = (int)(recoveredValue796);
                           int recoveredValue798 = (int)(0);
                           looprecoveredValue799: while (true) {
                              int recoveredValue800 = recoveredValue67.length;
                              if (recoveredValue798 >= recoveredValue800) {
                                 com.spire.presentation.LocaleFonts recoveredValue809;
                                 joinrecoveredValue801: {
                           if (recoveredValue23 != null) {
                                    recoveredValue809 = (com.spire.presentation.LocaleFonts)((com.spire.presentation.LocaleFonts)(recoveredValue23));
                                    break joinrecoveredValue801;
                                 } else {
                                    com.spire.presentation.ActiveSlide recoveredValue803 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                                    com.spire.presentation.Theme recoveredValue804 = ((com.spire.presentation.ActiveSlide)(recoveredValue803)).getTheme();
                                    com.spire.presentation.FontScheme recoveredValue805 = ((com.spire.presentation.Theme)(recoveredValue804)).getFontScheme();
                                    com.spire.presentation.LocaleFonts recoveredValue806 = ((com.spire.presentation.FontScheme)(recoveredValue805)).getMinorFont();
                                    com.spire.presentation.LocaleFonts recoveredValue807 = recoveredValue806;
                                    recoveredValue809 = (com.spire.presentation.LocaleFonts)(recoveredValue807);
                                    break joinrecoveredValue801;
                                 }
                                 }
                                 com.spire.presentation.collections.ParagraphCollection recoveredValue811;
                                 int recoveredValue812;
                                 double recoveredValue813;
                                 float recoveredValue814;
                                 com.spire.presentation.TriState recoveredValue815;
                                 com.spire.presentation.TriState recoveredValue816;
                                 int recoveredValue820;
                                 com.spire.presentation.TextAnchorType recoveredValue821;
                                 com.spire.presentation.TextAnchorType recoveredValue822;
                                 com.spire.presentation.TextAnchorType recoveredValue828;
                                 com.spire.presentation.TriState recoveredValue829;
                                 com.spire.presentation.TriState recoveredValue830;
                                 int recoveredValue834;
                                 com.spire.presentation.ISlideComponent recoveredValue835;
                                 com.spire.presentation.packages.sprnhca recoveredValue836 = new com.spire.presentation.packages.sprnhca((switch (0) { default -> {
                                    recoveredValue811 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
                                    recoveredValue812 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222C_;
                                    recoveredValue813 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232D_;
                                    recoveredValue814 = (float)(recoveredValue813);
                                    recoveredValue815 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u201C_;
                                    recoveredValue816 = com.spire.presentation.TriState.FALSE;
                                    joinrecoveredValue817: {
                           if (((java.lang.Object)(recoveredValue815)) == ((java.lang.Object)(recoveredValue816))) {
                                    recoveredValue820 = (int)(0);
                                    break joinrecoveredValue817;
                                 } else {
                                    recoveredValue820 = (int)(1);
                                    break joinrecoveredValue817;
                                 }
                                 }
                                    recoveredValue821 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                    recoveredValue822 = com.spire.presentation.TextAnchorType.NONE;
                                    joinrecoveredValue823: {
                           if (((java.lang.Object)(recoveredValue821)) != ((java.lang.Object)(recoveredValue822))) {
                                    com.spire.presentation.TextAnchorType recoveredValue824 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u232B_;
                                    recoveredValue828 = (com.spire.presentation.TextAnchorType)(recoveredValue824);
                                    break joinrecoveredValue823;
                                 } else {
                                    com.spire.presentation.TextAnchorType recoveredValue826 = ((com.spire.presentation.Cell)(recoveredValue48)).getTextAnchorType();
                                    recoveredValue828 = (com.spire.presentation.TextAnchorType)(recoveredValue826);
                                    break joinrecoveredValue823;
                                 }
                                 }
                                    recoveredValue829 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u00A7_;
                                    recoveredValue830 = com.spire.presentation.TriState.TRUE;
                                    joinrecoveredValue831: {
                           if (((java.lang.Object)(recoveredValue829)) != ((java.lang.Object)(recoveredValue830))) {
                                    recoveredValue834 = (int)(0);
                                    break joinrecoveredValue831;
                                 } else {
                                    recoveredValue834 = (int)(1);
                                    break joinrecoveredValue831;
                                 }
                                 }
                                    recoveredValue835 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                                    yield (com.spire.presentation.TextParagraphProperties[])(recoveredValue67);
                                 } }), (com.spire.presentation.collections.ParagraphCollection)(recoveredValue811), (float)(recoveredValue20), (float)(recoveredValue21), (int)(recoveredValue812), (float)(recoveredValue814), (boolean)(((recoveredValue820 & 1) != 0)), (com.spire.presentation.TextAnchorType)(recoveredValue828), (boolean)(((recoveredValue834 & 1) != 0)), (com.spire.presentation.ActiveSlide)(recoveredValue27), (com.spire.presentation.packages.sprodr)(recoveredValue168), (com.spire.presentation.LocaleFonts)(recoveredValue809), (com.spire.presentation.FontCollectionIndex)(recoveredValue25), (float)(1.0F), (float)(0.0F), (int)(recoveredValue44), (java.lang.Object)(recoveredValue835), (com.spire.presentation.VerticalTextType)(recoveredValue1), (com.spire.presentation.packages.spraeca)(arg3));
                                 ((com.spire.presentation.packages.sprxbca)(this)).spr_u2326_ = recoveredValue836;
                                 return;
                              } else {
                                 com.spire.presentation.TextStyle recoveredValue837 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                                 com.spire.presentation.TextParagraphProperties recoveredValue838 = recoveredValue67[recoveredValue797];
                                 com.spire.presentation.TextParagraphProperties recoveredValue839 = ((com.spire.presentation.TextStyle)(recoveredValue837)).spr_u203B__u3028_((int)(recoveredValue797), (com.spire.presentation.TextParagraphProperties)(recoveredValue838));
                                 int recoveredValue840 = recoveredValue797 + (1);
                                 ((java.lang.Object[])(recoveredValue67))[recoveredValue797] = recoveredValue839;
                                 int recoveredValue841 = (int)(recoveredValue840);
                                 int recoveredValue842 = (int)(recoveredValue840);
                                 recoveredValue797 = recoveredValue841;
                                 recoveredValue798 = recoveredValue842;
                                 continue looprecoveredValue799;
                              }
                           }
                        }
                     } else {
                        com.spire.presentation.TextParagraphProperties recoveredValue843 = recoveredValue67[recoveredValue755];
                        com.spire.presentation.PortionFormatEx recoveredValue844 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue843)).getDefaultTextRangeProperties();
                        com.spire.presentation.TriState recoveredValue845 = ((com.spire.presentation.packages.sprsxba)(arg2)).spr_u2031_;
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue844)).isBold((com.spire.presentation.TriState)(recoveredValue845));
                        com.spire.presentation.TextParagraphProperties recoveredValue846 = recoveredValue67[recoveredValue755];
                        com.spire.presentation.PortionFormatEx recoveredValue847 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue846)).getDefaultTextRangeProperties();
                        com.spire.presentation.TriState recoveredValue848 = ((com.spire.presentation.packages.sprsxba)(arg2)).spr_u00A9_;
                        ((com.spire.presentation.PortionFormatEx)(recoveredValue847)).isItalic((com.spire.presentation.TriState)(recoveredValue848));
                        joinrecoveredValue849: {
                  if (recoveredValue168 == null) {
                           
                           break joinrecoveredValue849;
                        } else {
                           com.spire.presentation.TextParagraphProperties recoveredValue851 = recoveredValue67[recoveredValue755];
                           com.spire.presentation.PortionFormatEx recoveredValue852 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue851)).getDefaultTextRangeProperties();
                           com.spire.presentation.drawing.FillFormat recoveredValue853 = ((com.spire.presentation.PortionFormatEx)(recoveredValue852)).getFill();
                           com.spire.presentation.drawing.FillFormatType recoveredValue854 = com.spire.presentation.drawing.FillFormatType.SOLID;
                           ((com.spire.presentation.drawing.FillFormat)(recoveredValue853)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue854));
                           com.spire.presentation.TextParagraphProperties recoveredValue855 = recoveredValue67[recoveredValue755];
                           com.spire.presentation.PortionFormatEx recoveredValue856 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue855)).getDefaultTextRangeProperties();
                           com.spire.presentation.drawing.FillFormat recoveredValue857 = ((com.spire.presentation.PortionFormatEx)(recoveredValue856)).getFill();
                           com.spire.presentation.drawing.ColorFormat recoveredValue858 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue857)).getSolidColor();
                           com.spire.presentation.drawing.SchemeColor recoveredValue859 = com.spire.presentation.drawing.SchemeColor.STYLE_COLOR;
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue858)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue859));
                           
                           break joinrecoveredValue849;
                        }
                        }
                        int recoveredValue861 = recoveredValue755 + (1);
                        int recoveredValue862 = (int)(recoveredValue861);
                        int recoveredValue863 = (int)(recoveredValue861);
                        recoveredValue755 = recoveredValue862;
                        recoveredValue756 = recoveredValue863;
                        continue looprecoveredValue757;
                     }
                  }
                  }
               }
            }
         } else {
            joinrecoveredValue864: {
      if (recoveredValue76 == null) {
               
               break joinrecoveredValue864;
            } else {
               com.spire.presentation.TextParagraphProperties recoveredValue866 = ((com.spire.presentation.TextStyle)(recoveredValue76)).getListLevelTextStyle((int)(recoveredValue78));
               ((java.lang.Object[])(recoveredValue67))[recoveredValue78] = recoveredValue866;
               
               break joinrecoveredValue864;
            }
            }
            com.spire.presentation.TextParagraphProperties recoveredValue868 = recoveredValue67[recoveredValue78];
            joinrecoveredValue869: {
      if (recoveredValue868 != null) {
               com.spire.presentation.TextParagraphProperties recoveredValue870 = recoveredValue67[recoveredValue78];
               com.spire.presentation.TextParagraphProperties recoveredValue871 = com.spire.presentation.packages.sprrbca.spr_u2326_;
               com.spire.presentation.TextParagraphProperties recoveredValue872 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue870)).spr_u258D__u3027_((com.spire.presentation.TextParagraphProperties)(recoveredValue871));
               ((java.lang.Object[])(recoveredValue67))[recoveredValue78] = recoveredValue872;
               
               break joinrecoveredValue869;
            } else {
               com.spire.presentation.TextParagraphProperties recoveredValue876 = new com.spire.presentation.TextParagraphProperties((com.spire.presentation.TextParagraphProperties)((com.spire.presentation.packages.sprrbca.spr_u2326_)));
               ((java.lang.Object[])(recoveredValue67))[recoveredValue78] = recoveredValue876;
               
               break joinrecoveredValue869;
            }
            }
            int recoveredValue878 = recoveredValue78 + (1);
            int recoveredValue879 = (int)(recoveredValue878);
            int recoveredValue880 = (int)(recoveredValue878);
            recoveredValue78 = recoveredValue879;
            recoveredValue79 = recoveredValue880;
            continue looprecoveredValue80;
         }
      }
   }

   @Override
   public FormatThreeD getTextThreeD() {
      return this.spr_u233A_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public TextParagraphProperties[] spr_u2247__u3028_/* $VF was: spr≇〨 */(sprodr[] asprodr, boolean i) throws Exception {
      TextParagraphProperties[] atextparagraphproperties1 = new TextParagraphProperties[9];
      boolean flag1 = true;
      TextParagraphProperties[] a = atextparagraphproperties1;
      asprodr[0] = null;
      sprrbca ax = this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */();
      if (!(this.spr_u06E9_ instanceof sprenr)) {
         return null;
      }

      sprenr sprenr = (sprenr)this.spr_u06E9_;
      sprwmca sprwmca = null;
      ActiveSlide activeslide = null;

      label212: {
         try {
            activeslide = this.spr_u06E9_.getSlide();
         } catch (Exception exception) {
            exception.printStackTrace();
            break label212;
         }
      }

      boolean flag;
      if (activeslide instanceof sprnwba) {
         sprwmca = ((sprnwba)activeslide).spr_u2585__u2153_/* $VF was: spr▅⅓ */();
         flag = (boolean)i;
      } else if (activeslide instanceof sprzlca) {
         sprwmca = ((sprzlca)activeslide).spr_u2585__u2153_/* $VF was: spr▅⅓ */();
         flag = (boolean)i;
      } else {
         if (activeslide instanceof sprwmca) {
            sprwmca = (sprwmca)activeslide;
         }

         flag = (boolean)i;
      }

      TextStyle textstyle;
      sprwmca sprwmcax;
      if (flag) {
         textstyle = ax.spr_u00A9_;
         sprwmcax = sprwmca;
      } else {
         textstyle = ax.spr_u2509_;
         sprwmcax = sprwmca;
      }

      if (sprwmcax != null && sprenr.getPlaceholder() != null && sprenr.getPlaceholder().getType().getValue() < spr_u2243_.spr_u2031_.size()) {
         int j = 0;
         PlaceholderType axx;
         if (sprenr.getPlaceholder().getType() == PlaceholderType.BODY
            && activeslide instanceof sprnwba
            && sprenr.spr_u2510__u253F_/* $VF was: spr┐┿ */().length > 0
            && (axx = sprenr.spr_u2510__u253F_/* $VF was: spr┐┿ */()[0].spr_u2042_.getType()).getValue() > 3
            && axx.getValue() != 8) {
            j = 1;
         }

         if (j == 0) {
            sprmdca sprmdca = (sprmdca)spr_u2243_.spr_u2580__u2521_/* $VF was: spr▀┡ */(sprenr.getPlaceholder().getType());
            switch (sprlaca.spr_u201C_[sprmdca.ordinal()]) {
               case 1:
               default:
                  break;
               case 2:

                  textstyle = sprwmca.spr_u201C_;
                  break;
               case 3:
                  textstyle = sprwmca.spr_u201D_;
                  break;
               case 4:
                  textstyle = sprwmca.spr_u00A9_;
            }
         }
      }

      int l;
      for (int l1 = l = 0; l1 < a.length; l1 = ++l) {
         try {
            a[l] = textstyle.getListLevelTextStyle(l);
         } catch (NullPointerException nullpointerexception) {
            a[l] = null;
         }
      }

      TextParagraphProperties textparagraphproperties1 = new TextParagraphProperties();
      if (textstyle == null) {
         textparagraphproperties1 = new TextParagraphProperties();
      } else {
         textparagraphproperties1 = new TextParagraphProperties(textstyle.getDefaultParagraphStyle());
      }

      TextParagraphProperties textparagraphproperties = textparagraphproperties1;
      if (((ShapeNode)sprenr).spr_u203C_ != null) {
         if (((ShapeNode)sprenr).spr_u203C_.getFontColor().spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
            FillFormat fillformat = textparagraphproperties.getDefaultTextRangeProperties().getFill();
            int i2 = 0;
            asprodr[0] = ((ShapeNode)sprenr).spr_u203C_.getFontColor().spr_u2554__u2547_/* $VF was: spr╔╇ */();
            fillformat.setFillType(FillFormatType.SOLID);
            fillformat.getSolidColor().setSchemeColor(SchemeColor.STYLE_COLOR);

            for (int i1 = 0; i2 < a.length; i2 = ++i1) {
               if (a[i1] != null) {
                  a[i1] = new TextParagraphProperties(textstyle.getListLevelTextStyle(i1));
                  a[i1].spr_u00AE_ = asprodr[0].spr_u224C__u00B6_/* $VF was: spr≌¶ */();
                  FillFormat fillformat1 = a[i1].getDefaultTextRangeProperties().getFill();
                  fillformat1.setFillType(FillFormatType.SOLID);
                  fillformat1.getSolidColor().setSchemeColor(SchemeColor.STYLE_COLOR);
               }
            }
         }

         LocaleFonts localefonts = null;
         LocaleFonts localefonts1;
         switch (sprlaca.spr_u2031_[((ShapeNode)sprenr).spr_u203C_.getFontCollectionIndex().ordinal()]) {
            case 1:

               localefonts1 = localefonts = activeslide.getTheme().getFontScheme().getMinorFont();
               break;
            case 2:
               localefonts = activeslide.getTheme().getFontScheme().getMajorFont();
            default:
               localefonts1 = localefonts;
         }

         if (localefonts1 != null) {
            int j2 = 0;
            textparagraphproperties.getDefaultTextRangeProperties().setLatinFont(localefonts.getLatinFont());
            textparagraphproperties.getDefaultTextRangeProperties().setEastAsianFont(localefonts.getEastAsianFont());

            for (int j1 = 0; j2 < a.length; j2 = ++j1) {
               if (a[j1] != null) {
                  if (!a[j1].spr_u2031_ || !(this.spr_u06E9_ instanceof spremr)) {
                     a[j1].getDefaultTextRangeProperties().setLatinFont(localefonts.getLatinFont());
                  }

                  if (!a[j1].spr_u222B_ || !(this.spr_u06E9_ instanceof spremr)) {
                     a[j1].getDefaultTextRangeProperties().setEastAsianFont(localefonts.getEastAsianFont());
                  }
               }
            }
         }
      }

      Shape[] ashape = sprenr.spr_u2510__u253F_/* $VF was: spr┐┿ */();
      int k1;
      for (int k2 = k1 = ashape.length - 1; k2 >= 0; k2 = --k1) {
         sprenr axx;
         if ((axx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ashape[k1], sprenr.class)) != null && axx.getTextFrame() != null) {
            int axxx;
            for (int l2 = axxx = 0; l2 < a.length; l2 = ++axxx) {
               TextStyle textstyle1 = ((sprxbca)axx.getTextFrame()).spr_u222D_;
               a[axxx] = textstyle1.spr_u203B__u3028_/* $VF was: spr※〨 */(axxx, a[axxx]);
               if (textstyle1.spr_u2031_[axxx + 1] != null && textstyle1.spr_u2031_[axxx + 1].spr_u2022_ != null && textstyle1.spr_u2031_[axxx + 1].spr_u2022_.getCount() > 0) {
                  a[axxx].spr_u2022_ = textstyle1.spr_u2031_[axxx + 1].spr_u2022_;
               }
            }

            textparagraphproperties = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axx.getTextFrame(), sprxbca.class)
               .spr_u222D_
               .spr_u25CF__u3028_/* $VF was: spr●〨 */(textparagraphproperties);
         }
      }

      if (sprenr.getTextFrame() != null) {
         for (int i3 = k1 = 0; i3 < a.length; i3 = k1) {
            int k3 = k1;
            TextParagraphProperties textparagraphproperties2 = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprenr.getTextFrame(), sprxbca.class)
               .spr_u222D_
               .spr_u203B__u3028_/* $VF was: spr※〨 */(k1, a[k1]);
            k1++;
            a[k3] = textparagraphproperties2;
         }

         textparagraphproperties = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprenr.getTextFrame(), sprxbca.class)
            .spr_u222D_
            .spr_u25CF__u3028_/* $VF was: spr●〨 */(textparagraphproperties);
      }

      textparagraphproperties = textparagraphproperties.spr_u258D__u3027_/* $VF was: spr▍〧 */(sprrbca.spr_u2326_);

      for (int j3 = k1 = 0; j3 < a.length; j3 = ++k1) {
         if (a[k1] == null) {
            a[k1] = textparagraphproperties;
         } else {
            a[k1] = a[k1].spr_u258D__u3027_/* $VF was: spr▍〧 */(sprrbca.spr_u2326_);
         }
      }

      return a;
   }

   public static sprxbca spr_u21A0__u3028_/* $VF was: spr↠〨 */(ISlideComponent islidecomponent, sprksaa sprksaa, sprgoca sprgoca) throws Exception {
      sprxbca sprxbca = null;
      sprrtaa a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprksaa.spr_u2555__u25A2_/* $VF was: spr╕▢ */(sprcyaa.spr_u21A0_), sprrtaa.class)) != null
         && a.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u250F__u2543_/* $VF was: spr┏╃ */()) {
         sprxbca sprxbcax = new sprxbca(islidecomponent, sprksaa, sprgoca);
         sprxbcax.spr_u258A__u3028_/* $VF was: spr▊〨 */(sprksaa, sprgoca);
         return sprxbcax;
      }

      if (sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */() != null
         && spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprksaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(192), sprtqaa.class)
            != null) {
         (sprxbca = new sprxbca(islidecomponent, sprksaa, sprgoca)).spr_u258A__u3028_/* $VF was: spr▊〨 */(sprksaa, sprgoca);
      }

      return sprxbca;
   }

   public void spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz sprdtz, spraeca spraeca) throws Exception {
      this.spr_u2326_.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u222D__u3028_/* $VF was: spr∭〨 */(sprcjz sprcjz, sprzmz sprzmz, sprfoz sprfoz, sprokz sprokz) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprokz.spr_u244A__u2593_/* $VF was: spr⑊▓ */();
      if (this.spr_u2020_ != TriState.NULL) {
         sprokz.spr_u2504__u2593_/* $VF was: spr┄▓ */();
         sprokz.spr_u25A5__u253A_/* $VF was: spr▥┺ */().spr_u233C__u2592_/* $VF was: spr⌼▒ */(this.spr_u2020_);
      }

      sprxbca sprxbca;
      switch (sprlaca.spr_u203C_[this.getAnchoringType().ordinal()]) {
         case 1:

            sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2155__u2593_/* $VF was: spr⅕▓ */(sprfqz.spr_u00B6_);
            sprxbca = this;
            break;
         case 2:
            sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2155__u2593_/* $VF was: spr⅕▓ */(sprfqz.spr_u203C_);
            sprxbca = this;
            break;
         case 3:
            sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2155__u2593_/* $VF was: spr⅕▓ */(sprfqz.spr_u201C_);
            sprxbca = this;
            break;
         case 4:
            sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2155__u2593_/* $VF was: spr⅕▓ */(sprfqz.spr_u2018_);
         default:
            sprxbca = this;
      }

      if (!Double.isNaN(sprxbca.spr_u203C_)) {
         sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u25CF__u2593_/* $VF was: spr●▓ */(this.getMarginLeft());
      }

      if (!Double.isNaN(this.spr_u2030_)) {
         sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2103__u2594_/* $VF was: spr℃▔ */(this.getMarginRight());
      }

      if (!Double.isNaN(this.spr_u222B_)) {
         sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u215F__u2593_/* $VF was: spr⅟▓ */(this.getMarginTop());
      }

      if (!Double.isNaN(this.spr_u2328_)) {
         sprokz.spr_u2582__u2592_/* $VF was: spr▂▒ */().spr_u2122__u2593_/* $VF was: spr™▓ */(this.getMarginBottom());
      }

      Iterator a;
      for (Iterator iterator1 = a = this.getParagraphs().iterator(); iterator1.hasNext(); iterator1 = a) {
         ((ParagraphEx)a.next()).spr_u2030__u2156_/* $VF was: spr‰⅖ */(sprcjz, sprfoz, sprzmz);
      }
   }

   public sprieca spr_u2022__u3028_/* $VF was: spr•〨 */() {
      return this.spr_u222E_;
   }

   public void spr_u2546__u253F_/* $VF was: spr╆┿ */() {
      this.spr_u00B6_++;
      if (this.spr_u00AE_ != null) {
         this.spr_u00AE_.spr_u322F__u20E0__u00AE_/* $VF was: spr㈯⃠® */();
      }
   }

   public void spr_u06E9__u3028_/* $VF was: spr۩〨 */(ParagraphEx paragraphex, PortionEx portionex, String s, int[] aint) throws Exception {
      int i = 0;
      int a;
      int k = a = 0;

      while (true) {
         if (k >= s.length()) {
            k = i;
            break;
         }

         if (s.charAt(a) > 19968 && s.charAt(a) < '龥' || s.charAt(a) == '？') {
            if (a == 0) {
               portionex.setText(s.substring(0, 0 + a + 1));
               portionex.spr_u2511__u2156_/* $VF was: spr┑⅖ */(true);
               if (a < s.length() - 1 && s.charAt(a + 1) > 19968 && s.charAt(a + 1) < '龥') {
                  aint[0]++;
                  PortionEx portionex2 = new PortionEx();
                  portionex2.spr_u2578__u2156_/* $VF was: spr╸⅖ */(portionex);
                  portionex2.setText(s.substring(a + 1));
                  s = portionex2.getText();
                  paragraphex.getTextRanges().insert(aint[0], portionex2);
                  int b1 = 1;
                  this.spr_u06E9__u3028_/* $VF was: spr۩〨 */(paragraphex, portionex2, s, aint);
                  k = b1;
               } else {
                  PortionEx ax = new PortionEx();
                  ax.spr_u2578__u2156_/* $VF was: spr╸⅖ */(portionex);
                  ax.setText(s.substring(a + 1));
                  s = ax.getText();
                  aint[0]++;
                  paragraphex.getTextRanges().insert(aint[0], ax);
                  int b0 = 1;
                  this.spr_u06E9__u3028_/* $VF was: spr۩〨 */(paragraphex, ax, s, aint);
                  k = b0;
               }
            } else {
               portionex.setText(s.substring(0, 0 + a));
               aint[0]++;
               PortionEx portionex3 = new PortionEx();
               portionex3.spr_u2578__u2156_/* $VF was: spr╸⅖ */(portionex);
               portionex3.setText(s.substring(a));
               s = portionex3.getText();
               paragraphex.getTextRanges().insert(aint[0], portionex3);
               int b2 = 1;
               this.spr_u06E9__u3028_/* $VF was: spr۩〨 */(paragraphex, portionex3, s, aint);
               k = b2;
            }
            break;
         }

         k = ++a;
      }

      if (k == 0) {
         portionex.setText(s);
      }
   }

   public String spr_u2242__u253F_/* $VF was: spr≂┿ */() {
      StringBuilder stringbuilder = new StringBuilder();
      Iterator a;
      Iterator iterator1 = a = this.spr_u21C6_.iterator();

      while (iterator1.hasNext()) {
         ParagraphEx ax = (ParagraphEx)a.next();
         iterator1 = a;
         stringbuilder.append(ax.spr_u2242__u253F_/* $VF was: spr≂┿ */());
      }

      return stringbuilder.toString();
   }

   public TriState spr_u2521__u3028_/* $VF was: spr┡〨 */() {
      return this.spr_u201D_;
   }

   public TextParagraphProperties[] spr_u258C__u3028_/* $VF was: spr▌〨 */(sprodr[] asprodr) throws Exception {
      return this.spr_u2247__u3028_/* $VF was: spr≇〨 */(asprodr, false);
   }

   public void spr_u224B__u3028_/* $VF was: spr≋〨 */(sprzmz sprzmz, sprwvn sprwvn, int i) throws InvocationTargetException, InstantiationException, IllegalAccessException, DocumentEditException {
      sprmmz[] a;
      int j = (a = (sprmmz[])sprzmz.spr_u2122__u253C_/* $VF was: spr™┼ */("p", this.spr_u203B_)).length;

      int ax;
      for (int i1 = ax = 0; i1 < j; i1 = ++ax) {
         sprmmz sprmmz = a[ax];
         int l = 0;

         label31: {
            try {
               l = this.getParagraphs().append(new ParagraphEx());
            } catch (Exception exception1) {
               sprmmz = sprmmz;
               exception1.printStackTrace();
               break label31;
            }

            sprmmz = sprmmz;
         }

         if (sprmmz.spr_u2155__u2516_/* $VF was: spr⅕┖ */() != null) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprmmz.spr_u2155__u2516_/* $VF was: spr⅕┖ */());
         }

         try {
            this.getParagraphs().get(l).spr_u2019__u2156_/* $VF was: spr’⅖ */(sprmmz, sprwvn, i);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   

   public void spr_u2530__u3027_/* $VF was: spr┰〧 */(sprqjy sprqjy, sprtxba sprtxba) throws DocumentEditException {
      if (sprqjy != null) {
         int[] aint = null;
         int i = 0;
         sprrcz sprrcz = null;

         int a;
         for (int j3 = a = 0; j3 < sprqjy.spr_u201D_.size(); j3 = ++a) {
            if (sprqjy.spr_u201D_.get(a) instanceof sprfwy) {
               if ((sprrcz = ((sprfwy)sprqjy.spr_u201D_.get(a)).spr_u2584__u2587_/* $VF was: spr▄▇ */()) != null && (sprrcz.spr_u2528__u258F_/* $VF was: spr┨▏ */() & 4294967295L) > 0L) {
                  i = 1;
               }
            } else if (sprqjy.spr_u201D_.get(a) instanceof sprvmy && i != 0) {
               sprvmy sprvmy = (sprvmy)sprqjy.spr_u201D_.get(a);
               i = 0;
               if (aint == null) {
                  int[] aint5 = new int[this.spr_u21C6_.getCount()];
                  int k3 = 1;
                  aint = aint5;

                  int ax;
                  for (j3 = ax = 0; j3 < this.spr_u21C6_.getCount(); j3 = ++ax) {
                     ParagraphEx axx = this.spr_u21C6_.get(ax);
                     j3 = 0;
                     aint[ax] = 1;

                     for (int axxx = 0; j3 < axx.getTextRanges().getCount(); j3 = axxx) {
                        k3 = aint[ax] + axx.getTextRanges().get(axxx).spr_u2531__u3180_/* $VF was: spr┱ㆀ */().length();
                        axxx++;
                        aint[ax] = k3;
                     }
                  }
               }

               int j2 = (int)(sprvmy.spr_u2578__u2545_/* $VF was: spr╸╅ */() & 4294967295L);
               int k2 = (int)(sprvmy.spr_u2503__uFE34_/* $VF was: spr┃︴ */() & 4294967295L);
               if (j2 < k2) {
                  ClickHyperlink clickhyperlink = ClickHyperlink.spr_u2547__u2157_/* $VF was: spr╇⅗ */(sprrcz, sprtxba);
                  int i1 = 0;
                  int j1 = 0;
                  int k1 = 0;
                  int l1 = 0;
                  int[] aint6 = new int[1];
                  boolean flag = true;
                  aint6[0] = i1;
                  int[] aint1 = aint6;
                  int[] aint7 = new int[1];
                  flag = true;
                  aint7[0] = j1;
                  int[] aint2 = aint7;
                  this.spr_u00AE__u322E__u20DE_/* $VF was: spr®㈮⃞ */(aint, j2, aint1, aint2);
                  i1 = aint1[0];
                  j1 = aint2[0];
                  int[] aint8 = new int[1];
                  boolean flag1 = true;
                  aint8[0] = k1;
                  int[] aint3 = aint8;
                  aint8 = new int[1];
                  flag1 = true;
                  aint8[0] = l1;
                  int[] ax = aint8;
                  this.spr_u00AE__u322E__u20DE_/* $VF was: spr®㈮⃞ */(aint, k2, aint3, ax);
                  k1 = aint3[0];
                  l1 = ax[0];

                  for (int l2 = i1; l2 <= k1 && i1 < this.spr_u21C6_.getCount(); l2 = i1) {
                     ParagraphEx paragraphex1;
                     int i2 = (paragraphex1 = this.spr_u21C6_.get(i1)).getTextRanges().getCount();
                     if (i1 == k1) {
                        i2 = l1;
                     }

                     for (int i3 = j1; i3 < i2; i3 = j1) {
                        PortionFormatEx portionformatex = paragraphex1.getTextRanges().get(j1).getFormat();
                        j1++;
                        portionformatex.setClick(clickhyperlink);
                     }

                     i1++;
                     j1 = 0;
                  }
               }
            }
         }
      }
   }

   

   public VerticalTextType spr_u2520__u3028_/* $VF was: spr┠〨 */() throws Exception {
      if (this.spr_u00AC_ == VerticalTextType.NONE) {
         ActiveSlide a = this.spr_u06E9_.getSlide();
         Shape shape = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u06E9_, Shape.class);
         Shape[] ax;
         sprenr axx;
         if (a != null
            && shape != null
            && shape.getPlaceholder() != null
            && (ax = a.spr_u25D0__u2153_/* $VF was: spr◐⅓ */(shape.getPlaceholder())).length > 0
            && (axx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ax[0], sprenr.class)) != null
            && axx.getTextFrame() != null) {
            return spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axx.getTextFrame(), sprxbca.class).spr_u2520__u3028_/* $VF was: spr┠〨 */();
         }
      }

      return this.spr_u00AC_;
   }

   @Override
   public TextShapeType getTextShapeType() {
      return this.spr_u222E_.spr_u201D__u253C_/* $VF was: spr”┼ */();
   }

   public void spr_u2517__u3028_/* $VF was: spr┗〨 */(sprxbca sprxbca) {
      this.spr_u222E_.spr_u258F__u2153_/* $VF was: spr▏⅓ */(sprxbca.spr_u222E_);
      this.spr_u2046_ = sprxbca.spr_u2046_;
      this.spr_uFE3C_.spr_u2502__u3028_/* $VF was: spr│〨 */(sprxbca.spr_uFE3C_);
      this.spr_u2327_.spr_u253A__u2539_/* $VF was: spr┺┹ */(sprxbca.spr_u2327_);
      this.spr_u21A0_ = sprxbca.spr_u21A0_;
      this.spr_u2019_ = sprxbca.spr_u2019_;
      this.spr_u2021_ = sprxbca.spr_u2021_;
      this.spr_u201D_ = sprxbca.spr_u201D_;
      this.spr_u224C_ = sprxbca.spr_u224C_;
      this.spr_u2023_ = sprxbca.spr_u2023_;
      this.spr_u00AC_ = sprxbca.spr_u00AC_;
      this.spr_u201C_ = sprxbca.spr_u201C_;
      this.spr_u203C_ = sprxbca.spr_u203C_;
      this.spr_u222B_ = sprxbca.spr_u222B_;
      this.spr_u2030_ = sprxbca.spr_u2030_;
      this.spr_u2328_ = sprxbca.spr_u2328_;
      this.spr_u222C_ = sprxbca.spr_u222C_;
      this.spr_u232D_ = sprxbca.spr_u232D_;
      this.spr_u2018_ = sprxbca.spr_u2018_;
      this.spr_u21A1_ = sprxbca.spr_u21A1_;
      this.spr_u232B_ = sprxbca.spr_u232B_;
      this.spr_u00A7_ = sprxbca.spr_u00A7_;
      this.spr_u2022_ = sprxbca.spr_u2022_;
      this.spr_u2013_ = sprxbca.spr_u2013_;
      this.spr_u2020_ = sprxbca.spr_u2020_;
      this.spr_u222D_.spr_u2540__u3027_/* $VF was: spr╀〧 */(sprxbca.spr_u222D_);
   }

   public static sprqgp spr_u253E__u3028_/* $VF was: spr┾〨 */(
      GraphicFrame graphicframe, sprgeja sprgeja, float f, float f1, float f2, float f3, VerticalTextType verticaltexttype, float f4, sprenr sprenr, boolean i
   ) {
      float a;
      if (Float.isNaN(a = graphicframe.getRotation()) || sprenr != null && sprenr.spr_u2023__u2540_/* $VF was: spr‣╀ */() && a == 180.0F) {
         a = 0.0F;
      }

      sprolr sprolr = null;
      if (sprenr.spr_u2023__u2540_/* $VF was: spr‣╀ */()) {
         sprolr = (sprolr)((GroupShape)((com.spire.presentation.collections.ShapeList)sprenr.spr_u00AC_).spr_u2122_).spr_u00B6_shape_;
      }

      if (sprenr != null && sprenr.spr_u2023__u2540_/* $VF was: spr‣╀ */() && sprolr != null && sprolr.getLayoutType() == SmartArtLayoutType.CYCLE_MATRIX) {
         a = 0.0F;
      }

      if (!Float.isNaN(f4)) {
         a += f4;
      }

      if (graphicframe.isFlipX() || graphicframe.isFlipY()) {
         float f8;
         GraphicFrame graphicframe1;
         if (graphicframe.isFlipX()) {
            f8 = (graphicframe.getCenterX() - sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) * 2.0F - sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            graphicframe1 = graphicframe;
         } else {
            f8 = 0.0F;
            graphicframe1 = graphicframe;
         }

         sprgeja.spr_u2530__u201C__uFEFF__u2014_/* $VF was: spr┰“﻿— */(
            f8, graphicframe1.isFlipY() ? (graphicframe.getCenterY() - sprgeja.spr_u3181_()) * 2.0F - sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() : 0.0F
         );
      }

      if ((f4 = f4 % 360.0F) < 0.0F) {
         f4 += 360.0F;
      }

      if (f4 >= 135.0F && f4 < 225.0F) {
         sprgeja.spr_u2530__u201C__uFEFF__u2014_/* $VF was: spr┰“﻿— */(
            (graphicframe.getCenterX() - sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()) * 2.0F - sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
            (graphicframe.getCenterY() - sprgeja.spr_u3181_()) * 2.0F - sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
         );
      }

      float f6;
      float f7;
      if (verticaltexttype != VerticalTextType.VERTICAL
         && verticaltexttype != VerticalTextType.EAST_ASIAN_VERTICAL
         && verticaltexttype != VerticalTextType.MONGOLIAN_VERTICAL) {
         if (verticaltexttype == VerticalTextType.VERTICAL_270) {
            a -= 90.0F;
            f6 = graphicframe.getCenterY() - sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() + f3;
            f7 = sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - graphicframe.getCenterX() + f;
         } else {
            f6 = sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - graphicframe.getCenterX() + f;
            f7 = sprgeja.spr_u3181_() - graphicframe.getCenterY() + f1;
         }
      } else {
         sprgeja sprgejax;
         if (i && verticaltexttype == VerticalTextType.EAST_ASIAN_VERTICAL) {
            a -= 90.0F;
            sprgejax = sprgeja;
         } else {
            a += 90.0F;
            sprgejax = sprgeja;
         }

         f6 = sprgejax.spr_u3181_() - graphicframe.getCenterY() + f1;
         f7 = graphicframe.getCenterX() - sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */() + f2;
      }

      sprqgp ax;
      (ax = new sprqgp())
         .spr_u250D__u2520_/* $VF was: spr┍┠ */(graphicframe.isFlipY() ? a + 180.0F : a, new sprsuja(graphicframe.getCenterX(), graphicframe.getCenterY()), 0);
      ax.spr_u2444__u2520_/* $VF was: spr⑄┠ */(graphicframe.getCenterX() + f6, graphicframe.getCenterY() + f7, 0);
      return ax;
   }

   @Override
   public boolean getWordWrap() {
      return this.spr_u201C_ != TriState.FALSE;
   }

   @Override
   public void setText(String s) throws DocumentEditException {
      this.spr_u2523__u3180_/* $VF was: spr┣ㆀ */(s);
      if (this.spr_u06E9_ instanceof sprckr) {
         sprckr a;
         sprckr sprckrx = a = (sprckr)this.spr_u06E9_;
         sprair ax = sprckrx.spr_u2328__u253F_/* $VF was: spr⌨┿ */();
         if (sprckrx.spr_u00A9_ != null && a.spr_u00A9_.spr_uFE3B_ != null && a.spr_u00A9_.spr_uFE3B_.getShapes() != null) {
            ShapeCollection shapecollection = a.spr_u00A9_.spr_uFE3B_.getShapes();
            if (ax != null) {
               String s1 = ax.spr_u2557__u253D_/* $VF was: spr╗┽ */();
               if ("".equals(s1)) {
                  return;
               }

               for (Object item : shapecollection) {
                  sprenr sprenr = (sprenr)item;
                  if (s1.equals(sprenr.spr_u2021_)) {
                     sprenr.getTextFrame().setText(s);
                     return;
                  }
               }
            }
         }
      }
   }

   @Override
   public void setVerticalTextType(VerticalTextType verticaltexttype) {
      this.spr_u00AC_ = verticaltexttype;
   }

   @Override
   public TextStyle getTextStyle() {
      return this.spr_u222D_;
   }

   public void spr_u322E__u20DE__u3028_/* $VF was: spr㈮⃞〨 */(TriState tristate) {
      this.spr_u00A7_ = tristate;
   }

   @Override
   public Point2D getTextLocation() {
      if (this.spr_u2339_ == null && this.spr_u06E9_ instanceof sprenr) {
         ((ISlide)((sprenr)this.spr_u06E9_).getSlide()).saveAsImage();
      }

      return sprsuja.spr_u2544__u232E__uFEFF__u2014_/* $VF was: spr╄⌮﻿— */(this.spr_u2339_);
   }

   public sprnhca spr_u2551__u3027_/* $VF was: spr║〧 */(ShapeNode shapenode) throws Exception {
      this.spr_u251D__u3028_/* $VF was: spr┝〨 */(shapenode);
      return this.spr_u2326_;
   }

   private void spr_u2516__u3028_(sprhfr elem) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String ns = "http://schemas.openxmlformats.org/drawingml/2006/main";
      elem.spr_u25A9__u250E_();
      sprhfr bodyPr = elem.spr_u25A1__u253B_("bodyPr", ns);
      this.spr_u222E_.spr_u25A6__u2539_(bodyPr, "prstTxWarp", ns);
      switch (sprlaca.spr_u2020_[this.spr_u2046_.ordinal()]) {
         case 1:
            bodyPr.spr_u25A1__u253B_("noAutofit", ns);
            break;
         case 2:
            sprhfr normAutofit = bodyPr.spr_u25A1__u253B_("normAutofit", ns);
            normAutofit.spr_u2013__u253C_("fontScale", "", this.spr_u21A0_ * 100.0F, 100.0F);
            normAutofit.spr_u2013__u253C_("lnSpcReduction", "", this.spr_u2019_ * 100.0F, 0.0F);
            break;
         case 3:
            bodyPr.spr_u25A1__u253B_("spAutoFit", ns);
            break;
      }
      if (this.spr_u233A_ != null) {
         this.spr_u233A_.spr_u2512__u253A_(bodyPr, true);
      } else {
         this.spr_uFE3C_.spr_u2021__u2539_(bodyPr);
      }
      this.spr_u2327_.spr_u2021__u2539_(bodyPr);
      bodyPr.spr_u257A__u253B_("rot", "", this.spr_u2021_.floatValue(), Float.NaN);
      bodyPr.spr_u3004__u253B_("spcFirstLastPara", "", this.spr_u201D_);
      bodyPr.spr_u251E__u253B_(spr_u232E_, "vertOverflow", "", this.spr_u224C_.getValue(), -1);
      bodyPr.spr_u251E__u253B_(spr_uFE34_, "horzOverflow", "", this.spr_u2023_.getValue(), -1);
      bodyPr.spr_u251E__u253B_(spr_u232C_, "vert", "", this.spr_u00AC_.getValue(), -1);
      bodyPr.spr_u251E__u253B_(spr_u00A9_, "wrap", "", this.spr_u201C_.getValue(), -1);
      bodyPr.spr_u2550__u253B_("lIns", "", this.spr_u203C_, Double.NaN);
      bodyPr.spr_u2550__u253B_("tIns", "", this.spr_u222B_, Double.NaN);
      bodyPr.spr_u2550__u253B_("rIns", "", this.spr_u2030_, Double.NaN);
      bodyPr.spr_u2550__u253B_("bIns", "", this.spr_u2328_, Double.NaN);
      bodyPr.spr_u2593__u253A_("numCol", "", this.spr_u222C_, -1);
      bodyPr.spr_u2550__u253B_("spcCol", "", this.spr_u232D_, Double.NaN);
      bodyPr.spr_u3004__u253B_("rtlCol", "", this.spr_u2018_);
      bodyPr.spr_u3004__u253B_("fromWordArt", "", this.spr_u21A1_);
      bodyPr.spr_u251E__u253B_(spr_u233B_, "anchor", "", this.spr_u232B_.getValue(), -1);
      bodyPr.spr_u3004__u253B_("anchorCtr", "", this.spr_u00A7_);
      bodyPr.spr_u3004__u253B_("forceAA", "", this.spr_u2022_);
      bodyPr.spr_u258B__u253A_("upright", "", this.spr_u2013_, false);
      bodyPr.spr_u3004__u253B_("compatLnSpc", "", this.spr_u2020_);
      this.spr_u222D_.spr_u21C6__u3028_(elem, "lstStyle", ns);
      this.spr_u21C6_.spr_u257E__u3004_(elem);
   }

   public void spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);
      this.spr_u2516__u3028_/* $VF was: spr┖〨 */(sprhfrx);
   }

   public void spr_u250E__u3028_/* $VF was: spr┎〨 */(sprxbca sprxbca) throws DocumentEditException {
      this.spr_u21C6_.clear();

      for (Object item : sprxbca.getParagraphs()) {
         ParagraphEx paragraphex = (ParagraphEx)item;
         try {
            this.spr_u21C6_.append(new ParagraphEx(paragraphex));
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   @Override
   public void highLightText(String s, Color color, TextHighLightingOptions texthighlightingoptions) {
      try {
         String a = s;
         s = s.replace("(", sprurr.spr_u2156__u201C_/* $VF was: spr⅖“ */("`'f")).replace(")", sprqrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("P\\V"));

         for (int i = 0; i < this.getParagraphs().getCount(); i++) {
            ParagraphEx ax;
            String s2 = (ax = this.getParagraphs().get(i)).getText();
            if (!texthighlightingoptions.getCaseSensitive()) {
               s2 = s2.toLowerCase();
               s = a = s.toLowerCase();
            }

            if (sprruha.spr_u257B__u21C6__uFEFF__u2014_/* $VF was: spr╻⇆﻿— */(s2, s)) {
               sprawha sprawha = sprruha.spr_u2540__u21C6__uFEFF__u2014_/* $VF was: spr╀⇆﻿— */(s2, s);
               boolean j = new sprruha(sprurr.spr_u2156__u201C_/* $VF was: spr⅖“ */("`丏\u0016龪f")).spr_u2046__u3181_/* $VF was: spr⁆ㆁ */(a);
               if (texthighlightingoptions.getWholeWordsOnly() && !j) {
                  sprawha = sprruha.spr_u2540__u21C6__uFEFF__u2014_/* $VF was: spr╀⇆﻿— */(s2, sprqrq.spr_u2156__u201C_/* $VF was: spr⅖“ */(")i") + s + sprurr.spr_u2156__u201C_/* $VF was: spr⅖“ */("SY"));
               }

               int axx;
               for (int l1 = axx = 0; l1 < sprawha.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l1 = ++axx) {
                  int axxx = sprawha.spr_u2534_/* $VF was: spr┴ */(axx).spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */();
                  s = a;

                  int axxxx;
                  for (int k1 = axxxx = 0; k1 < ax.getTextRanges().getCount(); k1 = ++axxxx) {
                     PortionEx portionex = ax.getTextRanges().get(axxxx);
                     if (axxx >= portionex.getText().length()) {
                        axxx -= portionex.getText().length();
                     } else {
                        if (axxx < portionex.getText().length() && axxx + s.length() <= portionex.getText().length()) {
                           int j1 = axxxx;
                           ax.getTextRanges().removeAt(axxxx);
                           if (axxx > 0) {
                              String s6 = portionex.getText().substring(0, axxx);
                              PortionEx portionex3 = new PortionEx(s6);
                              portionex3.spr_u2578__u2156_/* $VF was: spr╸⅖ */(portionex);
                              ax.getTextRanges().insert(j1++, portionex3);
                           }

                           String s7 = portionex.getText().substring(axxx, s.length() + axxx);
                           PortionEx portionex4 = new PortionEx(s7);
                           portionex4.spr_u2578__u2156_/* $VF was: spr╸⅖ */(portionex);
                           portionex4.getFormat().getHighlightColor().setColorType(ColorType.RGB);
                           portionex4.getFormat().getHighlightColor().setColor(color);
                           ax.getTextRanges().insert(j1, portionex4);
                           if (axxx + s.length() < portionex.getText().length()) {
                              String s5 = portionex.getText().substring(axxx + s.length());
                              PortionEx axxxxx = new PortionEx(s5);
                              axxxxx.spr_u2578__u2156_/* $VF was: spr╸⅖ */(portionex);
                              ax.getTextRanges().insert(j1 + 1, axxxxx);
                           }
                           break;
                        }

                        if (axxx < portionex.getText().length() && axxx + s.length() > portionex.getText().length()) {
                           String s3 = portionex.getText().substring(0, axxx);
                           PortionEx axxxxx = new PortionEx(s3);
                           axxxxx.spr_u2578__u2156_/* $VF was: spr╸⅖ */(portionex);
                           ax.getTextRanges().insert(axxxx, axxxxx);
                           String s8 = portionex.getText().substring(axxx);
                           axxxx++;
                           String axxxxxx = s8;
                           portionex.setText(s8);
                           portionex.getHighlightColor().setColorType(ColorType.RGB);
                           portionex.getHighlightColor().setColor(color);
                           s = s.substring(axxxxxx.length());
                           axxx = 0;
                        }
                     }
                  }
               }
            }
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public String spr_u2531__u3180_/* $VF was: spr┱ㆀ */() {
      return this.spr_u21C6_.spr_u2523__u00AC_/* $VF was: spr┣¬ */();
   }

   public sprphja spr_u2440__u3028_/* $VF was: spr⑀〨 */() throws Exception {
      sprphja sprphja = new sprphja(0.0F, 0.0F);
      float f = this.spr_u2326_.spr_u246B__u3181_/* $VF was: spr⑫ㆁ */() ? this.spr_u2326_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() : this.spr_u2326_.spr_u322D__u20DF__u2013_/* $VF was: spr㈭⃟– */();
      VerticalTextType verticaltexttype = this.spr_u2520__u3028_/* $VF was: spr┠〨 */();
      sprphja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + f);
      sprphja.spr_u2581__u2539_/* $VF was: spr▁┹ */(sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + this.spr_u2326_.spr_u201C__u3028_/* $VF was: spr“〨 */());
      return sprphja;
   }

   @Override
   public void setWordWrap(boolean i) {
      this.spr_u201C_ = i ? TriState.TRUE : TriState.FALSE;
   }

   public void spr_u222F__u3028_/* $VF was: spr∯〨 */(VerticalTextType verticaltexttype) {
      this.spr_u00AC_ = verticaltexttype;
   }

   @Override
   public void setRotationAngle(float f) {
      this.spr_u2021_ = f;
   }

   @Override
   public float getRotationAngle() {
      return this.spr_u2021_;
   }

   @Override
   public ActiveSlide getSlide() throws Exception {
      return this.spr_u06E9_ != null ? this.spr_u06E9_.getSlide() : null;
   }

   public boolean spr_u25A5__u3027_/* $VF was: spr▥〧 */() {
      sprieca sprieca = this.spr_u222E_;
      int i = 0;
      if (sprieca != null) {
         i = sprieca.spr_u201D__u253C_/* $VF was: spr”┼ */() != TextShapeType.UN_DEFINED
               && sprieca.spr_u201D__u253C_/* $VF was: spr”┼ */() != TextShapeType.CUSTOM
               && sprieca.spr_u201D__u253C_/* $VF was: spr”┼ */() != TextShapeType.NONE
            ? 1
            : 0;
      }

      return i != 0;
   }

   public sprgeja spr_u2030__u3028_/* $VF was: spr‰〨 */(ShapeNode shapenode) throws Exception {
      float f = 0.0F;
      float f1 = 0.0F;
      float f2 = 0.0F;
      float f3 = 0.0F;
      Shape[] a;
      GraphicFrame graphicframe = shapenode.spr_u246B__u253F_/* $VF was: spr⑫┿ */(a = shapenode.spr_u2510__u253F_/* $VF was: spr┐┿ */());
      sprxbca[] asprxbca = null;
      float[] afloat4 = new float[1];
      boolean flag = true;
      afloat4[0] = f;
      float[] afloat = afloat4;
      afloat4 = new float[1];
      flag = true;
      afloat4[0] = f1;
      float[] afloat1 = afloat4;
      afloat4 = new float[1];
      flag = true;
      afloat4[0] = f3;
      float[] afloat2 = afloat4;
      afloat4 = new float[1];
      flag = true;
      afloat4[0] = f2;
      float[] afloat3 = afloat4;
      sprxbca[][] asprxbca2 = new sprxbca[1][];
      flag = true;
      asprxbca2[0] = asprxbca;
      sprxbca[][] asprxbca1 = asprxbca2;
      sprgeja ax = this.spr_u2589__u253F_/* $VF was: spr▉┿ */(graphicframe, a, afloat, afloat1, afloat2, afloat3, asprxbca1);
      f = afloat[0];
      f1 = afloat1[0];
      f3 = afloat2[0];
      f2 = afloat3[0];
      asprxbca = asprxbca1[0];
      return ax;
   }

   public sprqgp spr_u2594__u3027_/* $VF was: spr▔〧 */(ShapeNode shapenode, spraeca spraeca) throws Exception {
      float f = 0.0F;
      float f1 = 0.0F;
      float f2 = 0.0F;
      float f3 = 0.0F;
      GraphicFrame graphicframe = null;
      sprgeja sprgeja = null;
      GraphicFrame[] agraphicframe1 = new GraphicFrame[1];
      boolean flag = true;
      agraphicframe1[0] = graphicframe;
      GraphicFrame[] agraphicframe = agraphicframe1;
      sprgeja[] asprgeja1 = new sprgeja[1];
      flag = true;
      asprgeja1[0] = sprgeja;
      sprgeja[] asprgeja = asprgeja1;
      float[] afloat4 = new float[1];
      flag = true;
      afloat4[0] = f;
      float[] afloat = afloat4;
      float[] afloat5 = new float[1];
      flag = true;
      afloat5[0] = f1;
      float[] afloat1 = afloat5;
      float[] afloat6 = new float[1];
      flag = true;
      afloat6[0] = f3;
      float[] afloat2 = afloat6;
      float[] afloat7 = new float[1];
      flag = true;
      afloat7[0] = f2;
      float[] a = afloat7;
      this.spr_u2531__u3027_/* $VF was: spr┱〧 */(shapenode, agraphicframe, asprgeja, afloat, afloat1, afloat2, a, spraeca);
      graphicframe = agraphicframe[0];
      sprgeja = asprgeja[0];
      f = afloat[0];
      f1 = afloat1[0];
      f3 = afloat2[0];
      f2 = a[0];
      return shapenode instanceof sprenr
         ? spr_u253E__u3028_/* $VF was: spr┾〨 */(
            graphicframe, sprgeja, f, f1, f3, f2, this.spr_u2520__u3028_/* $VF was: spr┠〨 */(), this.spr_u2021_, (sprenr)shapenode, this.spr_u25A5__u3027_/* $VF was: spr▥〧 */()
         )
         : spr_u258B__u253F_/* $VF was: spr▋┿ */(graphicframe, sprgeja, f, f1, f3, f2, this.spr_u2520__u3028_/* $VF was: spr┠〨 */(), this.spr_u2021_);
   }

   @Override
   public float getMaxWidth() {
      if (this.spr_u2026_ == null) {
         ((ISlide)((sprenr)this.spr_u06E9_).getSlide()).saveAsImage();
      }

      return this.spr_u2026_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void spr_u253C__u3027_/* $VF was: spr┼〧 */(sprzmz sprzmz, sprwvn sprwvn, int i) throws DocumentEditException, IllegalAccessException, InvocationTargetException, InstantiationException {
      for (Object item : sprzmz.spr_u25CF__u253A_/* $VF was: spr●┺ */()) {
         sprkgr sprkgr = (sprkgr)item;
         sprwvn sprwvnx = sprwvn.spr_u2503__u2510_/* $VF was: spr┃┐ */(sprovja.spr_u2545__u2444__uFEFF__u2014_/* $VF was: spr╅⑄﻿— */(sprwvn));
         if (sprkgr instanceof sprmmz) {
            sprmmz sprmmz = (sprmmz)sprkgr;
            int k1 = 0;

            sprmmz sprmmzx;
            label87: {
               try {
                  k1 = this.getParagraphs().append(new ParagraphEx());
               } catch (Exception exception5) {
                  sprmmzx = sprmmz;
                  exception5.printStackTrace();
                  break label87;
               }

               sprmmzx = sprmmz;
            }

            if (sprmmzx.spr_u2155__u2516_/* $VF was: spr⅕┖ */() != null) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvnx, sprmmz.spr_u2155__u2516_/* $VF was: spr⅕┖ */());
            }

            try {
               this.getParagraphs().get(k1).spr_u2019__u2156_/* $VF was: spr’⅖ */(sprmmz, sprwvnx, i);
            } catch (Exception exception1) {
               exception1.printStackTrace();
            }
         } else if (sprkgr instanceof sprpoz) {
            sprpoz sprpoz = (sprpoz)sprkgr;
            int j = i + 1;
            if (sprpoz.spr_u251C__u2591_/* $VF was: spr├░ */() != null) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvnx, sprpoz.spr_u251C__u2591_/* $VF was: spr├░ */());
            }

            sprzmz[] asprzmz = sprpoz.spr_u2122__u253C_/* $VF was: spr™┼ */("list-item", this.spr_u203B_);
            int k = asprzmz.length;

            int a;
            for (int l1 = a = 0; l1 < k; l1 = a) {
               sprzmz sprzmzx = asprzmz[a];
               a++;
               this.spr_u253C__u3027_/* $VF was: spr┼〧 */(sprzmzx, sprwvnx, j);
            }
         }
      }

      if (this.getParagraphs().getCount() == 0 && spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprzmz.spr_u00A9__u253B_/* $VF was: spr©┻ */(), sprzmz.class) instanceof sprjpz) {
         sprmmz sprmmz = (sprmmz)sprzmz.spr_u25A1__u253B_/* $VF was: spr□┻ */("p", this.spr_u203B_);
         int i1 = 0;

         label65: {
            sprxbca sprxbcax;
            label64: {
               try {
                  i1 = this.getParagraphs().append(new ParagraphEx());
               } catch (Exception exception4) {
                  exception4.printStackTrace();

                  try {
                     sprxbcax = this;
                     break label64;
                  } catch (Exception exception3) {
                     exception3.printStackTrace();
                     break label65;
                  }
               }

               sprxbcax = this;
            }

            try {
               sprxbcax.getParagraphs().get(i1).spr_u2019__u2156_/* $VF was: spr’⅖ */(sprmmz, sprwvn, i);
            } catch (Exception exception) {
               exception.printStackTrace();
            }
         }

         int j1 = 0;

         sprxbca sprxbca;
         label56: {
            try {
               j1 = this.getParagraphs().get(i1).getTextRanges().append(new PortionEx());
            } catch (Exception exception2) {
               sprxbca = this;
               exception2.printStackTrace();
               break label56;
            }

            sprxbca = this;
         }

         sprxbca.getParagraphs()
            .get(i1)
            .getTextRanges()
            .get(j1)
            .spr_u2595__u2155_/* $VF was: spr▕⅕ */("", sprwvn.spr_u2503__u2510_/* $VF was: spr┃┐ */(sprovja.spr_u2545__u2444__uFEFF__u2014_/* $VF was: spr╅⑄﻿— */(sprwvn)), null);
      }
   }

   public long spr_u201D_/* $VF was: spr” */() {
      return (this.spr_u00B6_ & 4294967295L)
         + (this.spr_u06E9_ == null && this.spr_u06E9_ instanceof Shape ? ((Shape)this.spr_u06E9_).spr_u201D_ & 4294967295L : 0L)
         + (this.spr_u2247_.spr_u201D_ & 4294967295L);
   }

   

   @Override
   public TextParagraphProperties[] getTextStyleCache() throws Exception {
      if (this.spr_u2042_ == null || this.spr_u2031_ != this.spr_u2247_.spr_u201D_) {
         if (this.spr_u06E9_ instanceof Cell) {
            new ParagraphPropertiesEx();
            ActiveSlide activeslide = this.getSlide();
            sprwmca a = null;
            Cell cell = (Cell)this.spr_u06E9_;
            if (activeslide instanceof sprnwba) {
               a = ((sprnwba)activeslide).spr_u2585__u2153_/* $VF was: spr▅⅓ */();
            } else if (activeslide instanceof sprzlca) {
               a = ((sprzlca)activeslide).spr_u2585__u2153_/* $VF was: spr▅⅓ */();
            } else if (activeslide instanceof sprwmca) {
               a = (sprwmca)activeslide;
            }

            sprodr[] asprodr2 = new sprodr[1];
            boolean flag = true;
            asprodr2[0] = this.spr_uFEFF__u2014_;
            sprodr[] asprodr1 = asprodr2;
            this.spr_u2042_ = this.spr_u3028__u3027_(activeslide, a, cell.spr_u2018__u2158_/* $VF was: spr‘⅘ */(), asprodr1);
            this.spr_uFEFF__u2014_ = asprodr1[0];
            this.spr_u2031_ = this.spr_u2247_.spr_u201D_;
            return this.spr_u2042_;
         }

         sprodr[] asprodr3 = new sprodr[1];
         boolean flag1 = true;
         asprodr3[0] = this.spr_uFEFF__u2014_;
         sprodr[] asprodr = asprodr3;
         this.spr_u2042_ = this.spr_u258C__u3028_/* $VF was: spr▌〨 */(asprodr);
         this.spr_uFEFF__u2014_ = asprodr[0];
         this.spr_u2031_ = this.spr_u2247_.spr_u201D_;
      }

      return this.spr_u2042_;
   }

   public sprphja spr_u2339__u3180_/* $VF was: spr⌹ㆀ */() throws Exception {
      sprphja sprphja = new sprphja(0.0F, 0.0F);
      float f = this.spr_u2326_.spr_u246B__u3181_/* $VF was: spr⑫ㆁ */() ? this.spr_u2326_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() : this.spr_u2326_.spr_u322D__u20DF__u2013_/* $VF was: spr㈭⃟– */();
      VerticalTextType a;
      if ((a = this.spr_u2520__u3028_/* $VF was: spr┠〨 */()) != VerticalTextType.VERTICAL
         && a != VerticalTextType.VERTICAL_270
         && a != VerticalTextType.EAST_ASIAN_VERTICAL
         && a != VerticalTextType.MONGOLIAN_VERTICAL) {
         sprphja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + f);
         sprphja.spr_u2581__u2539_/* $VF was: spr▁┹ */(sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + this.spr_u2326_.spr_u232E__u2013_/* $VF was: spr⌮– */());
         return sprphja;
      } else {
         sprphja.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + this.spr_u2326_.spr_u232E__u2013_/* $VF was: spr⌮– */());
         sprphja.spr_u2581__u2539_/* $VF was: spr▁┹ */(sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + f);
         return sprphja;
      }
   }

   public void spr_u2121__u3027_/* $VF was: spr℡〧 */(sprzmz sprzmz, sprwvn sprwvn, int i) throws DocumentEditException, InstantiationException, IllegalAccessException, InvocationTargetException {
      sprpoz[] asprpoz = (sprpoz[])sprzmz.spr_u2122__u253C_/* $VF was: spr™┼ */("list", this.spr_u203B_);
      int j = i + 1;
      sprpoz[] a = asprpoz;
      int k = asprpoz.length;

      int ax;
      for (int l1 = ax = 0; l1 < k; l1 = ++ax) {
         sprpoz axx;
         if ((axx = a[ax]).spr_u251C__u2591_/* $VF was: spr├░ */() != null) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, axx.spr_u251C__u2591_/* $VF was: spr├░ */());
         }

         sprzmz[] axxx;
         int i1 = (axxx = axx.spr_u2122__u253C_/* $VF was: spr™┼ */("list-item", this.spr_u203B_)).length;

         int axxxx;
         for (int k1 = axxxx = 0; k1 < i1; k1 = axxxx) {
            sprzmz axxxxx;
            sprzmz sprzmzxx = axxxxx = axxx[axxxx];
            axxxx++;
            this.spr_u2121__u3027_/* $VF was: spr℡〧 */(axxxxx, sprwvn, j);
            this.spr_u224B__u3028_/* $VF was: spr≋〨 */(sprzmzxx, sprwvn, j);
         }
      }
   }

   public void spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr sprhfr, String s, String s1) throws DocumentEditException {
      String s2 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1)) != null) {
         sprhfr sprhfrxx = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("bodyPr", s2);
         this.spr_u222E_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfrxx, "prstTxWarp", s2);
         sprhfr ax;
         sprxbca sprxbca;
         if ((ax = sprhfrxx.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u2122_, s2)) == null) {
            sprxbca = this;
            this.spr_u2046_ = TextAutofitType.UN_DEFINED;
         } else {
            switch (spr_uFE3B_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(ax.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
               case 0:
               default:
                  sprxbca = this;
                  this.spr_u2046_ = TextAutofitType.NONE;
                  break;
               case 1:
                  sprxbca = this;


                  this.spr_u2046_ = TextAutofitType.NORMAL;
                  this.spr_u21A0_ = ax.spr_u2511__u253B_/* $VF was: spr┑┻ */("fontScale", "", 100.0F) / 100.0F;
                  this.spr_u2019_ = ax.spr_u2511__u253B_/* $VF was: spr┑┻ */("lnSpcReduction", "", 0.0F) / 100.0F;
                  break;
               case 2:
                  sprxbca = this;
                  this.spr_u2046_ = TextAutofitType.SHAPE;
            }
         }

         sprxbca.spr_uFE3C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrxx);
         this.spr_u233A_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrxx);
         this.spr_u2327_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrxx);
         this.spr_u2021_ = sprhfrxx.spr_u25A4__u253A_/* $VF was: spr▤┺ */("rot", "", Float.NaN);
         this.spr_u201D_ = sprhfrxx.spr_u251D__u253B_/* $VF was: spr┝┻ */("spcFirstLastPara", "");
         this.spr_u224C_ = TextVerticalOverflowType.getTextVerticalOverflowTypeFromValue(sprhfrxx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u232E_, "vertOverflow", "", -1));
         this.spr_u2023_ = TextHorizontalOverflowType.getTextHorizontalOverflowTypeFromValue(sprhfrxx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_uFE34_, "horzOverflow", "", -1));
         this.spr_u00AC_ = VerticalTextType.getVerticalTextTypeValue(sprhfrxx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u232C_, "vert", "", -1));
         this.spr_u201C_ = TriState.getTriStateFromValue(sprhfrxx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u00A9_, "wrap", "", -1));
         this.spr_u203C_ = sprhfrxx.spr_u2023__u253B_/* $VF was: spr‣┻ */("lIns", "", Double.NaN);
         this.spr_u222B_ = sprhfrxx.spr_u2023__u253B_/* $VF was: spr‣┻ */("tIns", "", Double.NaN);
         this.spr_u2030_ = sprhfrxx.spr_u2023__u253B_/* $VF was: spr‣┻ */("rIns", "", Double.NaN);
         this.spr_u2328_ = sprhfrxx.spr_u2023__u253B_/* $VF was: spr‣┻ */("bIns", "", Double.NaN);
         this.spr_u222C_ = sprhfrxx.spr_u251F__u253B_/* $VF was: spr┟┻ */("numCol", "", -1);
         this.spr_u232D_ = sprhfrxx.spr_u2023__u253B_/* $VF was: spr‣┻ */("spcCol", "", Double.NaN);
         this.spr_u2018_ = sprhfrxx.spr_u251D__u253B_/* $VF was: spr┝┻ */("rtlCol", "");
         this.spr_u21A1_ = sprhfrxx.spr_u251D__u253B_/* $VF was: spr┝┻ */("fromWordArt", "");
         this.spr_u232B_ = TextAnchorType.getBarCodeTypeFromValue(sprhfrxx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u233B_, "anchor", "", -1));
         this.spr_u00A7_ = sprhfrxx.spr_u251D__u253B_/* $VF was: spr┝┻ */("anchorCtr", "");
         this.spr_u2022_ = sprhfrxx.spr_u251D__u253B_/* $VF was: spr┝┻ */("forceAA", "");
         this.spr_u2013_ = sprhfrxx.spr_u00AE__u253C_/* $VF was: spr®┼ */("upright", "", false);
         this.spr_u2020_ = sprhfrxx.spr_u251D__u253B_/* $VF was: spr┝┻ */("compatLnSpc", "");
         this.spr_u222D_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfrx, "lstStyle", s2);

         try {
            this.spr_u21C6_.spr_u2122__u3004_/* $VF was: spr™〄 */(sprhfrx);
            return;
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   @Override
   public String getText() {
      return this.spr_u2531__u3180_/* $VF was: spr┱ㆀ */();
   }

   

   private TextAnchorType spr_u2326__u3028_() throws Exception {
      if (this.spr_u232B_ == TextAnchorType.NONE && this.spr_u06E9_ instanceof sprenr) {
         TextAnchorType anchor = TextAnchorType.NONE;
         Shape[] shapes = ((sprenr)this.spr_u06E9_).spr_u2510__u253F_();
         for (int i = 0; i < shapes.length; i++) {
            if (shapes[i] instanceof sprenr) {
               sprenr shape = (sprenr)shapes[i];
               if (shape.getTextFrame() != null && anchor == TextAnchorType.NONE) {
                  anchor = ((sprxbca)shape.getTextFrame()).spr_u232B_;
               }
            }
         }
         if (anchor != TextAnchorType.NONE) {
            return anchor;
         }
         return TextAnchorType.TOP;
      }
      return this.spr_u232B_;
   }

   @Override
   public TextAnchorType getAnchoringType() {
      if (this.spr_u232B_ == TextAnchorType.NONE) {
         try {
            return this.spr_u2326__u3028_/* $VF was: spr⌦〨 */();
         } catch (Exception exception) {
            return this.spr_u232B_;
         }
      } else {
         return this.spr_u232B_;
      }
   }

   private TextParagraphProperties[] spr_u3028__u3027_(ActiveSlide slide, sprwmca master, sprsxba cellTextStyle, sprodr[] styleColor) throws Exception {
      TextParagraphProperties[] paragraphs = new TextParagraphProperties[9];
      styleColor[0] = null;
      TextStyle baseStyle = slide.spr_u222F__u2026_().spr_u2509_;
      if (master != null) {
         baseStyle = master.getOtherStyle();
      }

      for (int i = 0; i < paragraphs.length; i++) {
         TextParagraphProperties levelStyle = cellTextStyle == null ? null : baseStyle.getListLevelTextStyle(i);
         paragraphs[i] = levelStyle == null
            ? new TextParagraphProperties(sprrbca.spr_u2326_)
            : levelStyle.spr_u258D__u3027_(sprrbca.spr_u2326_);
      }

      if (cellTextStyle != null) {
         styleColor[0] = cellTextStyle.spr_u2018_.spr_u2528__u2557_(slide, null);
         for (TextParagraphProperties paragraph : paragraphs) {
            PortionFormatEx range = paragraph.getDefaultTextRangeProperties();
            range.isBold(cellTextStyle.spr_u2031_);
            range.isItalic(cellTextStyle.spr_u00A9_);
            if (styleColor[0] != null) {
               range.getFill().setFillType(FillFormatType.SOLID);
               paragraph.spr_u00AE_ = styleColor[0].spr_u224C__u00B6_();
               range.getFill().getSolidColor().setSchemeColor(SchemeColor.STYLE_COLOR);
            }
         }
      }

      if (this.spr_u222D_ != null) {
         for (int i = 0; i < paragraphs.length; i++) {
            paragraphs[i] = this.spr_u222D_.spr_u203B__u3028_(i, paragraphs[i]);
         }
      }
      return paragraphs;
   }

   @Override
   public void setRightToLeftColumns(boolean i) {
      if (i) {
         this.spr_u2018_ = TriState.TRUE;
      } else {
         this.spr_u2018_ = TriState.FALSE;
      }
   }

   @Override
   public boolean isCentered() {
      return this.spr_u00A7_ == TriState.TRUE;
   }

   @Override
   public TextAutofitType getAutofitType() {
      return this.spr_u2046_;
   }

   public ParagraphEx spr_u257D__u3028_/* $VF was: spr╽〨 */() {
      return this.spr_u21C6_.getCount() > 0 ? this.spr_u21C6_.get(0) : null;
   }

   public void spr_u2595__u3028_/* $VF was: spr▕〨 */(TriState tristate) {
      this.spr_u201D_ = tristate;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void spr_u251D__u3028_/* $VF was: spr┝〨 */(ShapeNode shapenode) throws Exception {
      float f = 0.0F;
      float f1 = 0.0F;
      float f2 = 0.0F;
      float f3 = 0.0F;
      GraphicFrame graphicframe = null;
      sprgeja sprgeja = null;
      GraphicFrame[] agraphicframe1 = new GraphicFrame[1];
      boolean flag = true;
      agraphicframe1[0] = graphicframe;
      GraphicFrame[] agraphicframe = agraphicframe1;
      sprgeja[] asprgeja1 = new sprgeja[1];
      flag = true;
      asprgeja1[0] = sprgeja;
      sprgeja[] asprgeja = asprgeja1;
      float[] afloat4 = new float[1];
      flag = true;
      afloat4[0] = f;
      float[] afloat = afloat4;
      float[] afloat5 = new float[1];
      flag = true;
      afloat5[0] = f1;
      float[] afloat1 = afloat5;
      float[] afloat6 = new float[1];
      flag = true;
      afloat6[0] = f3;
      float[] afloat2 = afloat6;
      float[] afloat7 = new float[1];
      flag = true;
      afloat7[0] = f2;
      float[] a = afloat7;
      this.spr_u2531__u3027_/* $VF was: spr┱〧 */(shapenode, agraphicframe, asprgeja, afloat, afloat1, afloat2, a, null);
      graphicframe = agraphicframe[0];
      sprgeja = asprgeja[0];
      f = afloat[0];
      f1 = afloat1[0];
      f3 = afloat2[0];
      f2 = a[0];
   }

   @Override
   public void setMarginRight(double d0) throws AppException {
      if (d0 < 0.0) {
         throw new AppException(sprurr.spr_u2156__u201C_/* $VF was: spr⅖“ */("BZ}\\fU|\u001bbN|O/\\}^nOjI/OgZa\u001b?\u0015"));
      }

      this.spr_u2030_ = d0;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   @Override
   public double getMarginTop() {
      if (Double.isNaN(this.spr_u222B_) && this.spr_u06E9_ instanceof sprenr) {
         Shape[] ashape = ((ShapeNode)this.spr_u06E9_).spr_u2510__u253F_/* $VF was: spr┐┿ */();
         sprxbca[] asprxbca = null;
         sprxbca[][] asprxbca2 = new sprxbca[1][];
         boolean flag = true;
         asprxbca2[0] = asprxbca;
         sprxbca[][] asprxbca1 = asprxbca2;
         this.spr_u222B_ = this.spr_u2580__u3028_/* $VF was: spr▀〨 */(ashape, asprxbca1)[1];
      }

      return this.spr_u222B_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2158__u3027_/* $VF was: spr⅘〧 */(float f, float f1, ShapeStyleEx shapestyleex, sprxbca[] asprxbca, spraeca spraeca) throws Exception {
      sprenr sprenr = (sprenr)this.spr_u06E9_;
      sprnwba sprnwba = spraeca != null ? spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spraeca.spr_u3004__u2153_/* $VF was: spr〄⅓ */(), sprnwba.class) : null;
      int i = sprnwba == null ? 0 : sprnwba.spr_u2553__u2153_/* $VF was: spr╓⅓ */();
      VerticalTextType a;
      if ((a = this.spr_u2520__u3028_/* $VF was: spr┠〨 */()) == VerticalTextType.VERTICAL
         || a == VerticalTextType.VERTICAL_270
         || a == VerticalTextType.EAST_ASIAN_VERTICAL
         || a == VerticalTextType.MONGOLIAN_VERTICAL) {
         int ax;
         if ((a == VerticalTextType.EAST_ASIAN_VERTICAL || a == VerticalTextType.VERTICAL || a == VerticalTextType.MONGOLIAN_VERTICAL)
            && sprenr.getFrame().getRotation() != 270.0) {
            for (int j2 = ax = 0; j2 < this.spr_u21C6_.getCount(); j2 = ++ax) {
               ParagraphEx paragraphex = this.spr_u21C6_.get(ax);

               int j1;
               for (int l1 = j1 = 0; l1 < paragraphex.getTextRanges().getCount(); l1 = ++j1) {
                  PortionEx axx;
                  String s = (axx = paragraphex.getTextRanges().get(j1)).getText();
                  int[] aint1 = new int[1];
                  boolean flag4 = true;
                  aint1[0] = j1;
                  int[] axxx = aint1;
                  this.spr_u06E9__u3028_/* $VF was: spr۩〨 */(paragraphex, axx, s, axxx);
                  j1 = aint1[0];
               }
            }
         }

         float f6 = f;
         f = f1;
         f1 = f6;
      }

      if (this.spr_u2326_ == null || sprenr.spr_u201D_/* $VF was: spr” */() != this.spr_u2326_.spr_u201C_ || this.spr_u2326_.spr_u2511_ != i) {
         sprodr sprodr;
         LocaleFonts localefonts;
         FontCollectionIndex fontcollectionindex;
         sprxbca sprxbca;
         label224: {
            sprodr = null;
            localefonts = null;
            fontcollectionindex = FontCollectionIndex.NONE;
            if (shapestyleex != null) {
               sprodr sprodrx = sprodr = shapestyleex.getFontColor().spr_u2554__u2547_/* $VF was: spr╔╇ */();
               if (Float.isNaN(sprodrx.spr_u2020_ + sprodrx.spr_u203C_ + sprodr.spr_u2026_ + sprodr.spr_u2031_)) {
                  sprodr = new sprodr(0.0F, 0.0F, 0.0F);
               }

               fontcollectionindex = shapestyleex.getFontCollectionIndex();
               switch (sprlaca.spr_u2031_[shapestyleex.getFontCollectionIndex().ordinal()]) {
                  case 1:
                     sprxbca = this;


                     localefonts = this.getSlide().getTheme().getFontScheme().getMinorFont();
                     break label224;
                  case 2:
                     localefonts = this.getSlide().getTheme().getFontScheme().getMajorFont();
                     break;
                  default:
                     localefonts = null;
                     sprxbca = this;
                     break label224;
               }
            }

            sprxbca = this;
         }

         int k1 = sprxbca.spr_u222C_;
         double d0 = this.spr_u232D_;
         TriState ax = this.spr_u201C_;
         TextAnchorType axx = this.spr_u232B_;
         TriState tristate1 = this.spr_u00A7_;
         int axxx;
         if (asprxbca != null) {
            for (int i2 = axxx = 0; i2 < asprxbca.length; i2 = ++axxx) {
               if (asprxbca[axxx] != null) {
                  if (k1 < 0) {
                     k1 = asprxbca[axxx].spr_u222C_;
                  }

                  if (Double.isNaN(d0)) {
                     d0 = asprxbca[axxx].spr_u232D_;
                  }

                  if (ax == TriState.NULL) {
                     ax = asprxbca[axxx].spr_u201C_;
                  }

                  if (axx == TextAnchorType.NONE) {
                     axx = asprxbca[axxx].spr_u232B_;
                  }

                  if (tristate1 == TriState.NULL) {
                     tristate1 = asprxbca[axxx].spr_u00A7_;
                  }
               }
            }
         }

         if (fontcollectionindex == FontCollectionIndex.NONE) {
            if (sprenr.getPlaceholder() != null && sprenr.getPlaceholder().getType().getValue() < spr_u2243_.spr_u2031_.size()) {
               sprmdca sprmdca = (sprmdca)spr_u2243_.spr_u2580__u2521_/* $VF was: spr▀┡ */(sprenr.getPlaceholder().getType());
               switch (sprlaca.spr_u201C_[sprmdca.ordinal()]) {
                  case 2:

                     fontcollectionindex = FontCollectionIndex.MAJOR;
                     localefonts = this.getSlide().getTheme().getFontScheme().getMajorFont();
                     break;
                  default:
                     fontcollectionindex = FontCollectionIndex.MINOR;
                     localefonts = this.getSlide().getTheme().getFontScheme().getMinorFont();
               }
            } else {
               fontcollectionindex = FontCollectionIndex.MINOR;
               localefonts = this.getSlide().getTheme().getFontScheme().getMinorFont();
            }
         }

         TextParagraphProperties[] atextparagraphproperties = this.getTextStyleCache();
         if (this.spr_u2046_ != TextAutofitType.NORMAL) {
            sprnhca sprnhcaxx;
            ParagraphCollection paragraphcollection1 = this.getParagraphs();
            float f9 = (float)d0;
            boolean flag1;
            TextAnchorType textanchortype2;
            if (ax != TriState.FALSE) {
               flag1 = true;
               textanchortype2 = axx;
            } else {
               flag1 = false;
               textanchortype2 = axx;
            }

            boolean flag3;
            sprxbca sprxbcax;
            if (tristate1 == TriState.TRUE) {
               flag3 = true;
               sprxbcax = this;
            } else {
               flag3 = false;
               sprxbcax = this;
            }

            sprnhcaxx = new sprnhca(
               atextparagraphproperties,
               paragraphcollection1,
               f,
               f1,
               k1,
               f9,
               flag1,
               textanchortype2,
               flag3,
               sprxbcax.getSlide(),
               sprodr,
               localefonts,
               fontcollectionindex,
               1.0F,
               0.0F,
               i,
               sprenr,
               a,
               spraeca
            );
            this.spr_u2326_ = sprnhcaxx;
            sprxbca = this;
         } else if (sprenr.spr_u201D_/* $VF was: spr” */() != sprenr.spr_uFE3C_) {
            float f2 = 1.0F;
            float axxxx = 0.0F;
            sprnhca sprnhcax;
            ParagraphCollection paragraphcollection = this.getParagraphs();
            float f8 = (float)d0;
            boolean flag;
            TextAnchorType textanchortype1;
            if (ax != TriState.FALSE) {
               flag = true;
               textanchortype1 = axx;
            } else {
               flag = false;
               textanchortype1 = axx;
            }

            boolean flag2;
            sprxbca sprxbcax;
            if (tristate1 == TriState.TRUE) {
               flag2 = true;
               sprxbcax = this;
            } else {
               flag2 = false;
               sprxbcax = this;
            }

            sprnhcax = new sprnhca(
               atextparagraphproperties,
               paragraphcollection,
               f,
               f1,
               k1,
               f8,
               flag,
               textanchortype1,
               flag2,
               sprxbcax.getSlide(),
               sprodr,
               localefonts,
               fontcollectionindex,
               f2,
               axxxx,
               i,
               sprenr,
               a,
               spraeca
            );
            this.spr_u2326_ = sprnhcax;
            int l = 0;
            if (this.spr_u2440__u3028_/* $VF was: spr⑀〨 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > f1) {
               l = 1;
            }

            if ((a == VerticalTextType.EAST_ASIAN_VERTICAL || a == VerticalTextType.VERTICAL_270)
               && this.spr_u2440__u3028_/* $VF was: spr⑀〨 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() < f1) {
               l = 0;
            }

            if (a == VerticalTextType.EAST_ASIAN_VERTICAL
               && this.spr_u2440__u3028_/* $VF was: spr⑀〨 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() > f1
               && this.spr_u21A0_ < 1.0F
               && this.spr_u2440__u3028_/* $VF was: spr⑀〨 */().spr_u222B__u00AC_/* $VF was: spr∫¬ */() * this.spr_u21A0_ < f1) {
               this.spr_u2326_.spr_u257C__u3028_/* $VF was: spr╼〨 */(this.spr_u21A0_, axxxx);
               f2 = this.spr_u21A0_;
               l = 0;
            }

            label181: {
               if (l != 0) {
                  int i1 = 0;
                  if (sprenr.getPlaceholder() != null) {
                     i1 = (sprmdca)spr_u2243_.spr_u2580__u2521_/* $VF was: spr▀┡ */(sprenr.getPlaceholder().getType()) == sprmdca.spr_u2031_ ? 1 : 0;
                  }

                  if (i1 != 0) {
                     f2 = 0.9F;
                     sprxbca = this;
                     this.spr_u2326_.spr_u257C__u3028_/* $VF was: spr╼〨 */(f2, axxxx);
                     break label181;
                  }

                  this.spr_u2326_.spr_uFE34__u3028_(f1, 0.2F);
                  float f4 = 0.25F;
                  float axxxxx;
                  float f7 = axxxxx = 1.0F;

                  while (f7 - f4 > 0.0251) {
                     f2 = (float)(f4 + sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */((axxxxx - f4) / 0.025 / 2.0) * 0.025);
                     this.spr_u2326_.spr_u257C__u3028_/* $VF was: spr╼〨 */(f2, 0.2F);
                     if (this.spr_u2440__u3028_/* $VF was: spr⑀〨 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > f1) {
                        f7 = axxxxx = f2;
                     } else {
                        f4 = f2;
                        f7 = axxxxx;
                     }
                  }

                  if (this.spr_u2440__u3028_/* $VF was: spr⑀〨 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > f1 && f2 > 0.25F) {
                     f2 -= 0.025F;
                     this.spr_u2326_.spr_u257C__u3028_/* $VF was: spr╼〨 */(f2, 0.2F);
                  }

                  if (this.spr_u2440__u3028_/* $VF was: spr⑀〨 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() < f1) {
                     this.spr_u2326_.spr_uFE34__u3028_(f1, 0.1F);
                     if (this.spr_u2440__u3028_/* $VF was: spr⑀〨 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() < f1) {
                        this.spr_u2326_.spr_uFE34__u3028_(f1, 0.0F);
                        if (this.spr_u2440__u3028_/* $VF was: spr⑀〨 */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > f1) {
                           axxxx = 0.1F;
                           sprxbca = this;
                           this.spr_u2326_.spr_uFE34__u3028_(f1, axxxx);
                        } else {
                           axxxx = 0.0F;
                           sprxbca = this;
                        }
                        break label181;
                     }

                     axxxx = 0.2F;
                     this.spr_u2326_.spr_uFE34__u3028_(f1, axxxx);
                  }
               }

               sprxbca = this;
            }

            sprxbca.spr_u21A0_ = f2;
            sprxbca = this;
            this.spr_u2019_ = axxxx;
         } else {
            sprnhca sprnhca;
            ParagraphCollection paragraphcollection2 = this.getParagraphs();
            float f10 = (float)d0;
            boolean flag5;
            TextAnchorType textanchortype3;
            if (ax != TriState.FALSE) {
               flag5 = true;
               textanchortype3 = axx;
            } else {
               flag5 = false;
               textanchortype3 = axx;
            }

            boolean flag6;
            sprxbca sprxbcax;
            if (tristate1 == TriState.TRUE) {
               flag6 = true;
               sprxbcax = this;
            } else {
               flag6 = false;
               sprxbcax = this;
            }

            sprnhca = new sprnhca(
               atextparagraphproperties,
               paragraphcollection2,
               f,
               f1,
               k1,
               f10,
               flag5,
               textanchortype3,
               flag6,
               sprxbcax.getSlide(),
               sprodr,
               localefonts,
               fontcollectionindex,
               this.spr_u21A0_,
               this.spr_u2019_,
               i,
               sprenr,
               a,
               spraeca
            );
            this.spr_u2326_ = sprnhca;
            sprxbca = this;
         }

         sprxbca.spr_u2326_.spr_u201C_ = sprenr.spr_u201D_/* $VF was: spr” */();
      }
   }

   @Override
   public Point2D getStartLocationAtMaxWidth() {
      sprenr sprenr = (sprenr)this.spr_u06E9_;
      if (this.spr_u2026_ == null || this.spr_u2339_ == null) {
         ((ISlide)sprenr.getSlide()).saveAsImage();
      }

      return new java.awt.geom.Point2D.Float(this.spr_u2026_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - sprenr.getLeft(), this.spr_u2339_.spr_u3181_() - sprenr.getTop());
   }

   public static sprqgp spr_u258B__u253F_/* $VF was: spr▋┿ */(
      GraphicFrame graphicframe, sprgeja sprgeja, float f, float f1, float f2, float f3, VerticalTextType verticaltexttype, float f4
   ) {
      return spr_u253E__u3028_/* $VF was: spr┾〨 */(graphicframe, sprgeja, f, f1, f2, f3, verticaltexttype, f4, null, false);
   }

   private sprgeja spr_u2046__u2540_(float x, float y, float width, float height, Shape[] prototypes, float[] lm, float[] tm, float[] rm, float[] bm, sprxbca[][] protoFrames) {
      lm[0] = (float)this.spr_u203C_;
      tm[0] = (float)this.spr_u222B_;
      rm[0] = (float)this.spr_u2030_;
      bm[0] = (float)this.spr_u2328_;
      protoFrames[0] = prototypes.length == 0 ? null : new sprxbca[prototypes.length];
      for (int i = 0; i < prototypes.length; i++) {
         ShapeNode node = spresca.spr_u2527__u2158_(prototypes[i], ShapeNode.class);
         sprxbca textFrame = null;
         if (node instanceof sprenr) {
            textFrame = ((sprenr)node).spr_u2557__u253F_();
         } else if (node instanceof spremr) {
            textFrame = ((spremr)node).spr_u2030__u2540_();
         }
         if (textFrame != null) {
            protoFrames[0][i] = textFrame;
            if (Float.isNaN(lm[0])) lm[0] = (float)textFrame.spr_u203C_;
            if (Float.isNaN(tm[0])) tm[0] = (float)textFrame.spr_u222B_;
            if (Float.isNaN(rm[0])) rm[0] = (float)textFrame.spr_u2030_;
            if (Float.isNaN(bm[0])) bm[0] = (float)textFrame.spr_u2328_;
         }
      }
      if (Float.isNaN(lm[0] + tm[0] + rm[0] + bm[0])) {
         if (Float.isNaN(lm[0])) lm[0] = 7.2F;
         if (Float.isNaN(tm[0])) tm[0] = 3.6F;
         if (Float.isNaN(rm[0])) rm[0] = 7.2F;
         if (Float.isNaN(bm[0])) bm[0] = 3.6F;
      }
      sprepr preset = ((ShapeNode)spresca.spr_u2527__u2158_(this.spr_u06E9_, ShapeNode.class)).spr_u2031_;
      if (preset.spr_u2584__u253D_() == ShapeType.NONE) {
         for (Shape prototype : prototypes) {
            ShapeNode node = spresca.spr_u2527__u2158_(prototype, ShapeNode.class);
            if (node != null && node.spr_u2031_.spr_u2584__u253D_() != ShapeType.NONE) {
               preset = node.spr_u2031_;
               break;
            }
         }
      }
      return preset.spr_u251F__u253D_((Shape)this.getParent(), x, y, width, height);
   }

   @Override
   public double getMarginLeft() {
      if (Double.isNaN(this.spr_u203C_) && this.spr_u06E9_ instanceof sprenr) {
         Shape[] ashape = ((ShapeNode)this.spr_u06E9_).spr_u2510__u253F_/* $VF was: spr┐┿ */();
         sprxbca[] asprxbca = null;
         sprxbca[][] asprxbca2 = new sprxbca[1][];
         boolean flag = true;
         asprxbca2[0] = asprxbca;
         sprxbca[][] asprxbca1 = asprxbca2;
         this.spr_u203C_ = this.spr_u2580__u3028_/* $VF was: spr▀〨 */(ashape, asprxbca1)[0];
      }

      return this.spr_u203C_;
   }

   @Override
   public void setAutofitType(TextAutofitType textautofittype) {
      TextAutofitType textautofittype1 = this.spr_u2046_ = textautofittype;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
      if (textautofittype1 == TextAutofitType.SHAPE) {
         this.spr_u2578__u3028_/* $VF was: spr╸〨 */();
      }
   }

   @Override
   public double getMarginRight() {
      if (Double.isNaN(this.spr_u2030_) && this.spr_u06E9_ instanceof sprenr) {
         Shape[] ashape = ((ShapeNode)this.spr_u06E9_).spr_u2510__u253F_/* $VF was: spr┐┿ */();
         sprxbca[] asprxbca = null;
         sprxbca[][] asprxbca2 = new sprxbca[1][];
         boolean flag = true;
         asprxbca2[0] = asprxbca;
         sprxbca[][] asprxbca1 = asprxbca2;
         this.spr_u2030_ = this.spr_u2580__u3028_/* $VF was: spr▀〨 */(ashape, asprxbca1)[2];
      }

      return this.spr_u2030_;
   }

   @Override
   public void setMarginBottom(double d0) throws AppException {
      if (d0 < 0.0) {
         throw new AppException(
            sprqrq.spr_u2156__u201C_/* $VF was: spr⅖“ */("8j\u0007l\u001ce\u0006+\u0018~\u0006\u007fUl\u0007n\u0014\u007f\u0010yU\u007f\u001dj\u001b+E%")
         );
      }

      this.spr_u2328_ = d0;
      this.spr_u2546__u253F_/* $VF was: spr╆┿ */();
   }

   public void spr_u2578__u3028_/* $VF was: spr╸〨 */() {
      if (this.spr_u06E9_ instanceof sprenr) {
         sprenr a;
         ActiveSlide activeslide = (a = (sprenr)this.spr_u06E9_).getSlide();

         int ax;
         for (int l = ax = 0; l < activeslide.getShapes().getCount(); l = ++ax) {
            if (activeslide.getShapes().get(ax) instanceof sprmsca) {
               sprmsca axx = (sprmsca)activeslide.getShapes().get(ax);
               int axxx = (int)axx.spr_u203C_.getId();
               int axxxx = (int)axx.spr_u201D_.getId();
               if (a.getId() == axxx || a.getId() == axxxx) {
                  a.spr_u2018_ = true;
               }
            }
         }
      }
   }

   public float spr_u258B__u25D1_/* $VF was: spr▋◑ */() {
      return (float)this.spr_u232D_;
   }

   private void spr_u00AE__u322E__u20DE_(int[] paragraphLengths, int position, int[] paragraphIndex, int[] portionIndex) throws DocumentEditException {
      paragraphIndex[0] = 0;
      portionIndex[0] = 0;
      while (paragraphIndex[0] < paragraphLengths.length && position >= paragraphLengths[paragraphIndex[0]]) {
         position -= paragraphLengths[paragraphIndex[0]];
         ++paragraphIndex[0];
      }
      if (paragraphIndex[0] == paragraphLengths.length) {
         portionIndex[0] = 0;
         return;
      }
      ParagraphEx paragraph = this.spr_u21C6_.get(paragraphIndex[0]);
      while (portionIndex[0] < paragraph.getTextRanges().getCount() && position > paragraph.getTextRanges().get(portionIndex[0]).spr_u2531__u3180_().length()) {
         position -= paragraph.getTextRanges().get(portionIndex[0]).spr_u2531__u3180_().length();
         ++portionIndex[0];
      }
      if (portionIndex[0] == paragraph.getTextRanges().getCount()) {
         --portionIndex[0];
         return;
      }
      if (position > 0) {
         PortionEx original = paragraph.getTextRanges().get(portionIndex[0]);
         PortionEx copy = null;
         try {
            copy = new PortionEx(original);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
         copy.spr_u2523__u3180_(original.spr_u2531__u3180_().substring(position));
         original.spr_u2523__u3180_(original.spr_u2531__u3180_().substring(0, 0 + position));
         ++portionIndex[0];
         paragraph.getTextRanges().insert(portionIndex[0], copy);
      }
   }

   private /* synthetic */ void spr_u222E__u3028_(sprgoca pptSlide) {
           if (this.spr_u06E9_ instanceof Shape && ((Shape)this.spr_u06E9_).spr_u2042_ != null) {
               Shape[] a = ((Shape)this.spr_u06E9_).spr_u2510__u253F_();
               boolean a2 = false;
               if (a.length > 0) {
                   sprgoca sprgoca2;
                   Shape a3;
                   block17: {
                       int a4;
                       int n = a4 = 0;
                       while (n < a.length) {
                           a3 = a[a4];
                           if (((sprenr)a3).getTextFrame().getTextStyle() != null && ((sprenr)a3).getTextFrame().getTextStyle().spr_u2031_.length > 1 && ((sprenr)a3).getTextFrame().getTextStyle().spr_u2031_[1] != null) {
                               a2 = true;
                               sprgoca2 = pptSlide;
                               break block17;
                           }
                           n = ++a4;
                       }
                       sprgoca2 = pptSlide;
                   }
                   sprgoca a5 = sprgoca2.spr_u00B6_.spr_u2327__u2153_(pptSlide.spr_u2020_.spr_u2543__u258F_());
                   if (!a2 && a5 != null && a5.spr_u2026_ instanceof sprwmca) {
                       if (((Shape)this.spr_u06E9_).spr_u2042_.getType() == PlaceholderType.BODY) {
                           int a6;
                           TextStyle bodyStyle = ((sprwmca)a5.spr_u2026_).getBodyStyle();
                           int n = a6 = 0;
                           while (n < this.spr_u21C6_.getCount()) {
                               ParagraphEx a7 = this.spr_u21C6_.get(a6);
                               TextParagraphProperties a8 = bodyStyle.getListLevelTextStyle((int)(a7.getDepth() < 0 ? (short)0 : a7.getDepth()));
                               if (a8 != null) {
                                   if (a7.getParagraphProperties().spr_u00A9_ == TextBulletType.UN_DEFINED) {
                                       a7.getParagraphProperties().spr_u00A9_ = a8.spr_u00A9_;
                                   }
                                   if (a7.getParagraphProperties().spr_u2328_ == TriState.NULL) {
                                       a7.getParagraphProperties().spr_u2328_ = a8.spr_u2328_;
                                   }
                                   if (a7.getParagraphProperties().spr_u21A1_ == TriState.NULL) {
                                       a7.getParagraphProperties().spr_u21A1_ = a8.spr_u21A1_;
                                   }
                                   if (a7.getParagraphProperties().spr_u2243_ == -1) {
                                       a7.getParagraphProperties().spr_u2243_ = a8.spr_u2243_;
                                   }
                                   if (a7.getParagraphProperties().spr_u2339_ == null) {
                                       a7.getParagraphProperties().spr_u2339_ = a8.spr_u2339_;
                                   }
                                   if (Float.isNaN(a7.getParagraphProperties().spr_u232D_)) {
                                       a7.getParagraphProperties().spr_u232D_ = a8.spr_u232D_;
                                   }
                                   if (a7.getParagraphProperties().spr_u2042_.spr_u2522__u2547_() == sprgfr.spr_u2018_) {
                                       a7.getParagraphProperties().spr_u2042_.spr_u25A4__u2547_(a8.spr_u2042_);
                                   }
                                   if (a7.getParagraphProperties().spr_u233A_ == -1) {
                                       a7.getParagraphProperties().spr_u233A_ = a8.spr_u233A_;
                                   }
                                   if (a7.getParagraphProperties().spr_uFE34_ == NumberedBulletStyle.NONE) {
                                       a7.getParagraphProperties().spr_uFE34_ = a8.spr_uFE34_;
                                   }
                               }
                               n = ++a6;
                           }
                       }
                   }
               }
           }
       }

   private void spr_u258A__u3028_(sprksaa frame, sprgoca pptSlide) throws Exception {
      sprotaa a;
      sprksaa var10000;
      if ((a = (sprotaa)frame.spr_u215E__u25A4_().spr_u25A5__u251F_().spr_u2447__u00A9_(129)) != null) {
         var10000 = frame;
         this.spr_u203C_ = (double)(a.spr_u2540_() & 4294967295L) / (double)12700.0F;
      } else {
         this.spr_u203C_ = Double.NaN;
         var10000 = frame;
      }

      if ((a = (sprotaa)var10000.spr_u215E__u25A4_().spr_u25A5__u251F_().spr_u2447__u00A9_(130)) != null) {
         var10000 = frame;
         this.spr_u222B_ = (double)(a.spr_u2540_() & 4294967295L) / (double)12700.0F;
      } else {
         this.spr_u222B_ = Double.NaN;
         var10000 = frame;
      }

      if ((a = (sprotaa)var10000.spr_u215E__u25A4_().spr_u25A5__u251F_().spr_u2447__u00A9_(131)) != null) {
         this.spr_u2030_ = (double)(a.spr_u2540_() & 4294967295L) / (double)12700.0F;
         var10000 = frame;
      } else {
         this.spr_u2030_ = Double.NaN;
         var10000 = frame;
      }

      if ((a = (sprotaa)var10000.spr_u215E__u25A4_().spr_u25A5__u251F_().spr_u2447__u00A9_(132)) != null) {
         this.spr_u2328_ = (double)(a.spr_u2540_() & 4294967295L) / (double)12700.0F;
         var10000 = frame;
      } else {
         this.spr_u2328_ = Double.NaN;
         var10000 = frame;
      }

      if ((a = (sprotaa)var10000.spr_u215E__u25A4_().spr_u25A5__u251F_().spr_u2447__u00A9_(133)) != null) {
         this.spr_u201C_ = (a.spr_u2540_() & 4294967295L) == 2L ? TriState.FALSE : TriState.TRUE;
         var10000 = frame;
      } else {
         this.spr_u201C_ = TriState.NULL;
         var10000 = frame;
      }

      if ((a = (sprotaa)var10000.spr_u215E__u25A4_().spr_u25A5__u251F_().spr_u2447__u00A9_(135)) != null) {
         TriState[] var27 = new TriState[1];
         boolean var10002 = true;
         var27[0] = this.spr_u00A7_;
         TriState[] a__local2775_21 = var27;
         var10000 = frame;
         this.spr_u232B_ = spronca.spr_u257C__u2156_(sprtiba.spr_u00A9__u322F__u20E0_(a.spr_u2540_() & 4294967295L), a__local2775_21);
         this.spr_u00A7_ = a__local2775_21[0];
      } else {
         this.spr_u232B_ = TextAnchorType.NONE;
         this.spr_u00A7_ = TriState.NULL;
         var10000 = frame;
      }

      if ((a = (sprotaa)var10000.spr_u215E__u25A4_().spr_u25A5__u251F_().spr_u2447__u00A9_(136)) != null) {
         this.spr_u00AC_ = (a.spr_u2540_() & 4294967295L & 1L) != 0L ? VerticalTextType.VERTICAL : VerticalTextType.HORIZONTAL;
         var10000 = frame;
      } else {
         this.spr_u00AC_ = VerticalTextType.NONE;
         var10000 = frame;
      }

      if ((a = (sprotaa)var10000.spr_u215E__u25A4_().spr_u25A5__u251F_().spr_u2447__u00A9_(137)) != null) {
         this.spr_u2021_ = Float.valueOf(String.valueOf((a.spr_u2540_() & 4294967295L) % 4L)) * 90.0F;
         var10000 = frame;
      } else {
         this.spr_u2021_ = Float.NaN;
         var10000 = frame;
      }

      if ((a = (sprotaa)var10000.spr_u215E__u25A4_().spr_u25A5__u251F_().spr_u2447__u00A9_(191)) != null && (a.spr_u2540_() & 4294967295L & 131072L) != 0L) {
         this.spr_u2046_ = (a.spr_u2540_() & 4294967295L & 2L) == 2L ? TextAutofitType.SHAPE : TextAutofitType.NONE;
         var10000 = frame;
      } else {
         this.spr_u2046_ = TextAutofitType.UN_DEFINED;
         var10000 = frame;
      }

      if (var10000.spr_u2156__u25A4_() != null && frame.spr_u2156__u25A4_().spr_u21C7__u2018_() != null) {
         int var19 = frame.spr_u2156__u25A4_().spr_u21C7__u2018_().spr_u2019__u2588_();
      }

      sprgoca rootSlide = pptSlide;
      while ((rootSlide.spr_u2020_.spr_u2543__u258F_() & 4294967295L) != 0L) {
         rootSlide = pptSlide.spr_u00B6_.spr_u2327__u2153_(rootSlide.spr_u2020_.spr_u2543__u258F_());
      }
      this.spr_u222E__u3028_(pptSlide);
      TextStyle slideStyle = null;
      if (rootSlide.spr_u201C_ != null && frame.spr_u2156__u25A4_() != null) {
         slideStyle = (TextStyle)rootSlide.spr_u201C_.spr_u2447__u00A9_(frame.spr_u2156__u25A4_().spr_u21C7__u2018_().spr_u2019__u2588_());
      }
      if (slideStyle == null) {
         return;
      }
      for (int paragraphIndex = 0; paragraphIndex < this.spr_u21C6_.getCount(); paragraphIndex++) {
         ParagraphEx paragraph = this.spr_u21C6_.get(paragraphIndex);
         TextParagraphProperties levelStyle = slideStyle.getListLevelTextStyle(paragraph.getDepth());
         if (levelStyle != null) {
            if (this.getSlide() instanceof sprnwba && this.spr_u222D_ != null && this.spr_u21C6_.getCount() == 1 && paragraph.getParagraphProperties().spr_u00A9_ == TextBulletType.NONE) {
               int depth = paragraph.getDepth() < 0 ? 0 : paragraph.getDepth();
               TextParagraphProperties bodyLevel = this.spr_u222D_.getListLevelTextStyle(depth);
               if (bodyLevel != null && Double.isNaN(paragraph.getParagraphProperties().getLeftMargin())) {
                  paragraph.getParagraphProperties().setLeftMargin(bodyLevel.getLeftMargin());
               }
            }
            paragraph.getParagraphProperties().spr_u251C__u3028_(levelStyle);
            if (this.spr_u222D_ != null && this.getSlide() instanceof sprzlca) {
               TextParagraphProperties masterLevel = this.spr_u222D_.spr_u215F__u3027_(paragraph.getDepth());
               masterLevel.spr_u251C__u3028_(levelStyle);
            }
         } else {
            paragraph.getParagraphProperties().spr_u251C__u3028_(slideStyle.getDefaultParagraphStyle());
         }
         if (frame.spr_u2156__u25A4_().spr_u21C7__u2018_().spr_u203C_.size() > 0
            && frame.spr_u2156__u25A4_().spr_u21C7__u2018_().spr_u203C_.get(0) instanceof sprqjy
            && ((sprqjy)frame.spr_u2156__u25A4_().spr_u21C7__u2018_().spr_u203C_.get(0)).spr_u201D_.size() > 4) {
            sprqjy shapeProperties = (sprqjy)frame.spr_u2156__u25A4_().spr_u21C7__u2018_().spr_u203C_.get(0);
            for (int bulletIndex = 0; bulletIndex < shapeProperties.spr_u201D_.size(); bulletIndex++) {
               Object bulletProperty = shapeProperties.spr_u201D_.get(bulletIndex);
               if (paragraph.getLeftMargin() == 0.0F && bulletProperty instanceof sprfqy) {
                  short indent = ((sprfqy)bulletProperty).spr_u2511__u258F_()[0];
                  if (indent != -1) {
                     paragraph.setIndent((float)(indent / 8));
                  }
               } else if (bulletProperty instanceof sprdqy) {
                  byte[] textData = ((sprdqy)bulletProperty).spr_u2020_;
                  if (textData != null && textData.length == 24 && textData[22] == 0 && textData[23] == 0) {
                     ((ParagraphPropertiesEx)paragraph).spr_u201D_.spr_u00B6_.setLatinFont(new TextFont("Arial"));
                  }
               }
            }
         }
      }
   }

   private void spr_u258B__u3028_(com.spire.presentation.packages.sprtxba arg0, com.spire.presentation.packages.sprmy arg1, com.spire.presentation.packages.sprnty arg2, com.spire.presentation.packages.spridz arg3) throws java.lang.Exception {
      java.lang.Class recoveredValue0 = com.spire.presentation.packages.sprsqy.class;
      com.spire.presentation.packages.sprtwr recoveredValue1 = ((com.spire.presentation.packages.sprnty)(arg2)).spr_u2502__u2590_((java.lang.Class)(recoveredValue0));
      com.spire.presentation.packages.sprsqy recoveredValue2 = (com.spire.presentation.packages.sprsqy)((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprsqy recoveredValue3 = recoveredValue2;
      java.lang.Class recoveredValue4 = com.spire.presentation.packages.sprdqy.class;
      com.spire.presentation.packages.sprtwr recoveredValue5 = ((com.spire.presentation.packages.sprnty)(arg2)).spr_u2502__u2590_((java.lang.Class)(recoveredValue4));
      com.spire.presentation.packages.sprdqy recoveredValue6 = (com.spire.presentation.packages.sprdqy)((java.lang.Object)(recoveredValue5));
      com.spire.presentation.packages.sprdqy recoveredValue7 = recoveredValue6;
      java.lang.Class recoveredValue8 = com.spire.presentation.packages.sprfqy.class;
      com.spire.presentation.packages.sprtwr recoveredValue9 = ((com.spire.presentation.packages.sprnty)(arg2)).spr_u2502__u2590_((java.lang.Class)(recoveredValue8));
      com.spire.presentation.packages.sprfqy recoveredValue10 = (com.spire.presentation.packages.sprfqy)((java.lang.Object)(recoveredValue9));
      com.spire.presentation.packages.sprfqy recoveredValue11 = recoveredValue10;
      tryExitrecoveredValue12: {
try {
         com.spire.presentation.TextFont[] recoveredValue13 = ((com.spire.presentation.packages.sprtxba)(arg0)).spr_u00A7_;
         this.spr_u322D__u20DF__u3028_((com.spire.presentation.TextFont[])(recoveredValue13), (com.spire.presentation.packages.sprmy)(arg1), (com.spire.presentation.packages.sprsqy)(recoveredValue3), (com.spire.presentation.packages.spridz)(arg3), (com.spire.presentation.packages.sprdqy)(recoveredValue7), (com.spire.presentation.packages.sprfqy)(recoveredValue11));
         
         break tryExitrecoveredValue12;
      } catch (com.spire.presentation.DocumentEditException recoveredValue15) {
         ((com.spire.presentation.DocumentEditException)(recoveredValue15)).printStackTrace();
         com.spire.presentation.packages.sprqjy recoveredValue16 = ((com.spire.presentation.packages.sprnty)(arg2)).spr_u232D__u2590_();
         com.spire.presentation.packages.sprqjy recoveredValue17 = recoveredValue16;
         joinrecoveredValue18: {
   if (recoveredValue16 == null) {
            
            break joinrecoveredValue18;
         } else {
            ((com.spire.presentation.packages.sprxbca)(this)).spr_u257F__u322E__u20DE_((com.spire.presentation.packages.sprqjy)(recoveredValue17));
            
            break joinrecoveredValue18;
         }
         }
         try {
            ((com.spire.presentation.packages.sprxbca)(this)).spr_u2530__u3027_((com.spire.presentation.packages.sprqjy)(recoveredValue17), (com.spire.presentation.packages.sprtxba)(arg0));
            return;
         } catch (com.spire.presentation.DocumentEditException recoveredValue21) {
            ((com.spire.presentation.DocumentEditException)(recoveredValue21)).printStackTrace();
            return;
         }
      }
      }
      com.spire.presentation.packages.sprqjy recoveredValue22 = ((com.spire.presentation.packages.sprnty)(arg2)).spr_u232D__u2590_();
      com.spire.presentation.packages.sprqjy recoveredValue23 = recoveredValue22;
      joinrecoveredValue24: {
if (recoveredValue22 == null) {
         
         break joinrecoveredValue24;
      } else {
         ((com.spire.presentation.packages.sprxbca)(this)).spr_u257F__u322E__u20DE_((com.spire.presentation.packages.sprqjy)(recoveredValue23));
         
         break joinrecoveredValue24;
      }
      }
      try {
         ((com.spire.presentation.packages.sprxbca)(this)).spr_u2530__u3027_((com.spire.presentation.packages.sprqjy)(recoveredValue23), (com.spire.presentation.packages.sprtxba)(arg0));
         return;
      } catch (com.spire.presentation.DocumentEditException recoveredValue27) {
         ((com.spire.presentation.DocumentEditException)(recoveredValue27)).printStackTrace();
         return;
      }
   }

   private void spr_u2531__u3027_(ShapeNode parent, GraphicFrame[] frame, sprgeja[] textRect, float[] lm, float[] tm, float[] rm, float[] bm, spraeca rc) throws Exception {
      Shape[] a = parent.spr_u2510__u253F_();
      frame[0] = parent.spr_u246B__u253F_(a);
      sprxbca[][] protoFrames = new sprxbca[1][];
      textRect[0] = this.spr_u2589__u253F_(frame[0], a, lm, tm, rm, bm, protoFrames);
      this.spr_u2026_ = textRect[0];
      this.spr_u2158__u3027_(textRect[0].spr_u222B__u00AC_() - lm[0] - rm[0], textRect[0].spr_u2525__uFEFF__u2014_() - tm[0] - bm[0], parent.spr_u203C_, protoFrames[0], rc);
   }

   private sprgeja spr_u2589__u253F_(GraphicFrame frame, Shape[] prototypes, float[] lm, float[] tm, float[] rm, float[] bm, sprxbca[][] protoFrames) {
      return this.spr_u2046__u2540_(frame.getLeft(), frame.getTop(), frame.getWidth(), frame.getHeight(), prototypes, lm, tm, rm, bm, protoFrames);
   }


   public sprxbca(com.spire.presentation.ISlideComponent arg0, com.spire.presentation.packages.sprhfr arg1, java.lang.String arg2, java.lang.String arg3) throws com.spire.presentation.DocumentEditException {
      this((com.spire.presentation.ISlideComponent)(arg0));
      ((com.spire.presentation.packages.sprxbca)(this)).spr_u2587__u2539_((com.spire.presentation.packages.sprhfr)(arg1), (java.lang.String)(arg2), (java.lang.String)(arg3));
      return;
   }

   public sprxbca(com.spire.presentation.ISlideComponent arg0, com.spire.presentation.packages.sprksaa arg1, com.spire.presentation.packages.sprgoca arg2) throws java.lang.Exception {
      this((com.spire.presentation.ISlideComponent)(arg0));
      com.spire.presentation.collections.ParagraphCollection recoveredValue0 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
      ((com.spire.presentation.collections.ParagraphList)(recoveredValue0)).spr_u201C_ = this;
      if (arg1 == null) {
         com.spire.presentation.packages.sprnty recoveredValue2 = new com.spire.presentation.packages.sprnty();
         com.spire.presentation.packages.sprnty recoveredValue3 = recoveredValue2;
         com.spire.presentation.packages.sprvqaa recoveredValue4 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u215E__u25A4_();
         com.spire.presentation.packages.sprfuaa recoveredValue5 = ((com.spire.presentation.packages.sprvqaa)(recoveredValue4)).spr_u25A5__u251F_();
         java.lang.Integer recoveredValue6 = java.lang.Integer.valueOf((int)(192));
         java.lang.Object recoveredValue7 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue5)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue6));
         java.lang.Class recoveredValue8 = com.spire.presentation.packages.sprtqaa.class;
         java.lang.Object recoveredValue9 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue7), (java.lang.Class)(recoveredValue8));
         com.spire.presentation.packages.sprtqaa recoveredValue10 = (com.spire.presentation.packages.sprtqaa)((java.lang.Object)(recoveredValue9));
         byte[] recoveredValue11 = ((com.spire.presentation.packages.sprtqaa)(recoveredValue10)).spr_u2540_();
         int recoveredValue12 = ((com.spire.presentation.packages.sprnty)(recoveredValue2)).spr_u2449__u2543_((int)(0), (byte[])(recoveredValue11));
         com.spire.presentation.packages.sprtxba recoveredValue13 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u00B6_;
         com.spire.presentation.packages.sprtxba recoveredValue14 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u00B6_;
         com.spire.presentation.packages.sprmy recoveredValue15 = ((com.spire.presentation.packages.sprtxba)(recoveredValue14)).spr_u203C_;
         this.spr_u258B__u3028_((com.spire.presentation.packages.sprtxba)(recoveredValue13), (com.spire.presentation.packages.sprmy)(recoveredValue15), (com.spire.presentation.packages.sprnty)(recoveredValue3), (com.spire.presentation.packages.spridz)(null));
         this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
         return;
      } else {
         com.spire.presentation.packages.sprrtaa recoveredValue16 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u2156__u25A4_();
         if (recoveredValue16 == null) {
            com.spire.presentation.packages.sprnty recoveredValue18 = new com.spire.presentation.packages.sprnty();
            com.spire.presentation.packages.sprnty recoveredValue19 = recoveredValue18;
            com.spire.presentation.packages.sprvqaa recoveredValue20 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u215E__u25A4_();
            com.spire.presentation.packages.sprfuaa recoveredValue21 = ((com.spire.presentation.packages.sprvqaa)(recoveredValue20)).spr_u25A5__u251F_();
            java.lang.Integer recoveredValue22 = java.lang.Integer.valueOf((int)(192));
            java.lang.Object recoveredValue23 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue21)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue22));
            java.lang.Class recoveredValue24 = com.spire.presentation.packages.sprtqaa.class;
            java.lang.Object recoveredValue25 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue23), (java.lang.Class)(recoveredValue24));
            com.spire.presentation.packages.sprtqaa recoveredValue26 = (com.spire.presentation.packages.sprtqaa)((java.lang.Object)(recoveredValue25));
            byte[] recoveredValue27 = ((com.spire.presentation.packages.sprtqaa)(recoveredValue26)).spr_u2540_();
            int recoveredValue28 = ((com.spire.presentation.packages.sprnty)(recoveredValue18)).spr_u2449__u2543_((int)(0), (byte[])(recoveredValue27));
            com.spire.presentation.packages.sprtxba recoveredValue29 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u00B6_;
            com.spire.presentation.packages.sprtxba recoveredValue30 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u00B6_;
            com.spire.presentation.packages.sprmy recoveredValue31 = ((com.spire.presentation.packages.sprtxba)(recoveredValue30)).spr_u203C_;
            this.spr_u258B__u3028_((com.spire.presentation.packages.sprtxba)(recoveredValue29), (com.spire.presentation.packages.sprmy)(recoveredValue31), (com.spire.presentation.packages.sprnty)(recoveredValue19), (com.spire.presentation.packages.spridz)(null));
            this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
            return;
         } else {
            com.spire.presentation.packages.sprrtaa recoveredValue32 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u2156__u25A4_();
            com.spire.presentation.packages.sprnty recoveredValue33 = ((com.spire.presentation.packages.sprrtaa)(recoveredValue32)).spr_u21C7__u2018_();
            if (!(recoveredValue33 == null)) {
               com.spire.presentation.packages.sprrtaa recoveredValue34 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u2156__u25A4_();
               com.spire.presentation.packages.sprnty recoveredValue35 = ((com.spire.presentation.packages.sprrtaa)(recoveredValue34)).spr_u21C7__u2018_();
               com.spire.presentation.packages.sprnty recoveredValue36 = recoveredValue35;
               com.spire.presentation.packages.sprjoaa recoveredValue37 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u25CF__u258A_();
               com.spire.presentation.packages.sprjoaa recoveredValue38 = recoveredValue37;
               java.lang.Object recoveredValue39 = null;
               if (recoveredValue38 == null) {
                  com.spire.presentation.packages.sprtxba recoveredValue40 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u00B6_;
                  com.spire.presentation.packages.sprtxba recoveredValue41 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u00B6_;
                  com.spire.presentation.packages.sprmy recoveredValue42 = ((com.spire.presentation.packages.sprtxba)(recoveredValue41)).spr_u203C_;
                  this.spr_u258B__u3028_((com.spire.presentation.packages.sprtxba)(recoveredValue40), (com.spire.presentation.packages.sprmy)(recoveredValue42), (com.spire.presentation.packages.sprnty)(recoveredValue36), (com.spire.presentation.packages.spridz)((com.spire.presentation.packages.spridz)(recoveredValue39)));
                  this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                  return;
               } else {
                  com.spire.presentation.packages.sprusy recoveredValue43 = ((com.spire.presentation.packages.sprjoaa)(recoveredValue38)).spr_u250F__u2584_();
                  com.spire.presentation.packages.sprusy recoveredValue44 = recoveredValue43;
                  if (recoveredValue43 == null) {
                     com.spire.presentation.packages.sprtxba recoveredValue45 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u00B6_;
                     com.spire.presentation.packages.sprtxba recoveredValue46 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u00B6_;
                     com.spire.presentation.packages.sprmy recoveredValue47 = ((com.spire.presentation.packages.sprtxba)(recoveredValue46)).spr_u203C_;
                     this.spr_u258B__u3028_((com.spire.presentation.packages.sprtxba)(recoveredValue45), (com.spire.presentation.packages.sprmy)(recoveredValue47), (com.spire.presentation.packages.sprnty)(recoveredValue36), (com.spire.presentation.packages.spridz)((com.spire.presentation.packages.spridz)(recoveredValue39)));
                     this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                     return;
                  } else {
                     java.lang.String recoveredValue48 = "T*T%[!2";
                     java.lang.String recoveredValue49 = com.spire.presentation.packages.sprqrq.spr_u2156__u201C_((java.lang.String)(recoveredValue48));
                     com.spire.presentation.packages.sprqpy recoveredValue50 = ((com.spire.presentation.packages.sprusy)(recoveredValue44)).spr_u258D__u2587_((java.lang.String)(recoveredValue49));
                     com.spire.presentation.packages.sprqpy recoveredValue51 = recoveredValue50;
                     if (recoveredValue50 == null) {
                        com.spire.presentation.packages.sprtxba recoveredValue52 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u00B6_;
                        com.spire.presentation.packages.sprtxba recoveredValue53 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u00B6_;
                        com.spire.presentation.packages.sprmy recoveredValue54 = ((com.spire.presentation.packages.sprtxba)(recoveredValue53)).spr_u203C_;
                        this.spr_u258B__u3028_((com.spire.presentation.packages.sprtxba)(recoveredValue52), (com.spire.presentation.packages.sprmy)(recoveredValue54), (com.spire.presentation.packages.sprnty)(recoveredValue36), (com.spire.presentation.packages.spridz)((com.spire.presentation.packages.spridz)(recoveredValue39)));
                        this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                        return;
                     } else {
                        com.spire.presentation.packages.sprets recoveredValue55 = ((com.spire.presentation.packages.sprqpy)(recoveredValue51)).spr_u2530__u258F_();
                        com.spire.presentation.packages.spridz recoveredValue56 = ((com.spire.presentation.packages.sprets)(recoveredValue55)).spr_u322B__u20E1__u2557_();
                        com.spire.presentation.packages.spridz recoveredValue57 = recoveredValue56;
                        com.spire.presentation.packages.sprtxba recoveredValue58 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u00B6_;
                        com.spire.presentation.packages.sprtxba recoveredValue59 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u00B6_;
                        com.spire.presentation.packages.sprmy recoveredValue60 = ((com.spire.presentation.packages.sprtxba)(recoveredValue59)).spr_u203C_;
                        this.spr_u258B__u3028_((com.spire.presentation.packages.sprtxba)(recoveredValue58), (com.spire.presentation.packages.sprmy)(recoveredValue60), (com.spire.presentation.packages.sprnty)(recoveredValue36), (com.spire.presentation.packages.spridz)(recoveredValue57));
                        this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
                        return;
                     }
                  }
               }
            }
            com.spire.presentation.packages.sprnty recoveredValue62 = new com.spire.presentation.packages.sprnty();
            com.spire.presentation.packages.sprnty recoveredValue63 = recoveredValue62;
            com.spire.presentation.packages.sprvqaa recoveredValue64 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u215E__u25A4_();
            com.spire.presentation.packages.sprfuaa recoveredValue65 = ((com.spire.presentation.packages.sprvqaa)(recoveredValue64)).spr_u25A5__u251F_();
            java.lang.Integer recoveredValue66 = java.lang.Integer.valueOf((int)(192));
            java.lang.Object recoveredValue67 = ((com.spire.presentation.packages.sprfuaa)(recoveredValue65)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue66));
            java.lang.Class recoveredValue68 = com.spire.presentation.packages.sprtqaa.class;
            java.lang.Object recoveredValue69 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue67), (java.lang.Class)(recoveredValue68));
            com.spire.presentation.packages.sprtqaa recoveredValue70 = (com.spire.presentation.packages.sprtqaa)((java.lang.Object)(recoveredValue69));
            byte[] recoveredValue71 = ((com.spire.presentation.packages.sprtqaa)(recoveredValue70)).spr_u2540_();
            int recoveredValue72 = ((com.spire.presentation.packages.sprnty)(recoveredValue62)).spr_u2449__u2543_((int)(0), (byte[])(recoveredValue71));
            com.spire.presentation.packages.sprtxba recoveredValue73 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u00B6_;
            com.spire.presentation.packages.sprtxba recoveredValue74 = ((com.spire.presentation.packages.sprgoca)(arg2)).spr_u00B6_;
            com.spire.presentation.packages.sprmy recoveredValue75 = ((com.spire.presentation.packages.sprtxba)(recoveredValue74)).spr_u203C_;
            this.spr_u258B__u3028_((com.spire.presentation.packages.sprtxba)(recoveredValue73), (com.spire.presentation.packages.sprmy)(recoveredValue75), (com.spire.presentation.packages.sprnty)(recoveredValue63), (com.spire.presentation.packages.spridz)(null));
            this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg2));
            return;
         }
      }
   }

   public sprxbca(com.spire.presentation.ISlideComponent arg0, com.spire.presentation.packages.sprksaa arg1, com.spire.presentation.packages.sprlrca arg2, com.spire.presentation.packages.sprgoca arg3) throws java.lang.Exception {
      this((com.spire.presentation.ISlideComponent)(arg0));
      com.spire.presentation.collections.ParagraphCollection recoveredValue0 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
      ((com.spire.presentation.collections.ParagraphList)(recoveredValue0)).spr_u201C_ = this;
      java.lang.Object recoveredValue1 = null;
      com.spire.presentation.packages.sprrtaa recoveredValue2 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u2156__u25A4_();
      if (recoveredValue2 == null) {
         java.lang.Object recoveredValue3 = null;
         com.spire.presentation.packages.sprtxba recoveredValue4 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
         com.spire.presentation.packages.sprvky recoveredValue5 = ((com.spire.presentation.packages.sprtxba)(recoveredValue4)).spr_u2019_;
         com.spire.presentation.packages.spryaz recoveredValue6 = ((com.spire.presentation.packages.sprvky)(recoveredValue5)).spr_u232B__u2122_();
         com.spire.presentation.packages.sprjsy recoveredValue7 = ((com.spire.presentation.packages.spryaz)(recoveredValue6)).spr_u2532__u2590_();
         com.spire.presentation.packages.sprtwr recoveredValue8 = ((com.spire.presentation.packages.sprjsy)(recoveredValue7)).spr_u232D__u2556_((int)(5000));
         java.lang.Class recoveredValue9 = com.spire.presentation.packages.sprusy.class;
         java.lang.Object recoveredValue10 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue8), (java.lang.Class)(recoveredValue9));
         com.spire.presentation.packages.sprusy recoveredValue11 = (com.spire.presentation.packages.sprusy)((java.lang.Object)(recoveredValue10));
         com.spire.presentation.packages.sprusy recoveredValue12 = recoveredValue11;
         if (recoveredValue11 == null) {
            com.spire.presentation.packages.sprtxba recoveredValue13 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
            com.spire.presentation.packages.sprtxba recoveredValue14 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
            com.spire.presentation.packages.sprmy recoveredValue15 = ((com.spire.presentation.packages.sprtxba)(recoveredValue14)).spr_u203C_;
            com.spire.presentation.packages.sprqjy recoveredValue16 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
            this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue13), (com.spire.presentation.packages.sprmy)(recoveredValue15), (com.spire.presentation.packages.sprqjy)(recoveredValue16), (com.spire.presentation.packages.spridz)((com.spire.presentation.packages.spridz)(recoveredValue3)), (com.spire.presentation.packages.sprfqy)((com.spire.presentation.packages.sprfqy)(recoveredValue1)));
            this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
            return;
         } else {
            java.lang.Object recoveredValue17 = null;
            java.lang.String recoveredValue18 = "T*T%[!2";
            java.lang.String recoveredValue19 = com.spire.presentation.packages.sprqrq.spr_u2156__u201C_((java.lang.String)(recoveredValue18));
            com.spire.presentation.packages.sprqpy recoveredValue20 = ((com.spire.presentation.packages.sprusy)(recoveredValue12)).spr_u258D__u2587_((java.lang.String)(recoveredValue19));
            com.spire.presentation.packages.sprqpy recoveredValue21 = recoveredValue20;
            if (recoveredValue20 == null) {
               if (recoveredValue17 == null) {
                  com.spire.presentation.packages.sprtxba recoveredValue22 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                  com.spire.presentation.packages.sprtxba recoveredValue23 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                  com.spire.presentation.packages.sprmy recoveredValue24 = ((com.spire.presentation.packages.sprtxba)(recoveredValue23)).spr_u203C_;
                  com.spire.presentation.packages.sprqjy recoveredValue25 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                  this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue22), (com.spire.presentation.packages.sprmy)(recoveredValue24), (com.spire.presentation.packages.sprqjy)(recoveredValue25), (com.spire.presentation.packages.spridz)((com.spire.presentation.packages.spridz)(recoveredValue3)), (com.spire.presentation.packages.sprfqy)((com.spire.presentation.packages.sprfqy)(recoveredValue1)));
                  this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                  return;
               } else {
                  com.spire.presentation.ActiveSlide recoveredValue26 = ((com.spire.presentation.ISlideComponent)(arg0)).getSlide();
                  long recoveredValue27 = ((com.spire.presentation.ActiveSlide)(recoveredValue26)).getSlideID();
                  long recoveredValue28 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u203C_;
                  long recoveredValue29 = (recoveredValue28 & 4294967295L);
                  int recoveredValue30 = (int)(recoveredValue29);
                  int recoveredValue31 = (recoveredValue30 << 4);
                  short recoveredValue32 = (short)(recoveredValue31);
                  com.spire.presentation.packages.spridz recoveredValue33 = ((com.spire.presentation.packages.sprjez)(recoveredValue17)).spr_u2518__u2587_((long)(recoveredValue27), (short)(recoveredValue32));
                  com.spire.presentation.packages.spridz recoveredValue34 = recoveredValue33;
                  com.spire.presentation.packages.sprtxba recoveredValue35 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                  com.spire.presentation.packages.sprtxba recoveredValue36 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                  com.spire.presentation.packages.sprmy recoveredValue37 = ((com.spire.presentation.packages.sprtxba)(recoveredValue36)).spr_u203C_;
                  com.spire.presentation.packages.sprqjy recoveredValue38 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                  this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue35), (com.spire.presentation.packages.sprmy)(recoveredValue37), (com.spire.presentation.packages.sprqjy)(recoveredValue38), (com.spire.presentation.packages.spridz)(recoveredValue34), (com.spire.presentation.packages.sprfqy)((com.spire.presentation.packages.sprfqy)(recoveredValue1)));
                  this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                  return;
               }
            } else {
               com.spire.presentation.packages.sprets recoveredValue39 = ((com.spire.presentation.packages.sprqpy)(recoveredValue21)).spr_u2530__u258F_();
               if (recoveredValue39 == null) {
                  if (recoveredValue17 == null) {
                     com.spire.presentation.packages.sprtxba recoveredValue40 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                     com.spire.presentation.packages.sprtxba recoveredValue41 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                     com.spire.presentation.packages.sprmy recoveredValue42 = ((com.spire.presentation.packages.sprtxba)(recoveredValue41)).spr_u203C_;
                     com.spire.presentation.packages.sprqjy recoveredValue43 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                     this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue40), (com.spire.presentation.packages.sprmy)(recoveredValue42), (com.spire.presentation.packages.sprqjy)(recoveredValue43), (com.spire.presentation.packages.spridz)((com.spire.presentation.packages.spridz)(recoveredValue3)), (com.spire.presentation.packages.sprfqy)((com.spire.presentation.packages.sprfqy)(recoveredValue1)));
                     this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                     return;
                  } else {
                     com.spire.presentation.ActiveSlide recoveredValue44 = ((com.spire.presentation.ISlideComponent)(arg0)).getSlide();
                     long recoveredValue45 = ((com.spire.presentation.ActiveSlide)(recoveredValue44)).getSlideID();
                     long recoveredValue46 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u203C_;
                     long recoveredValue47 = (recoveredValue46 & 4294967295L);
                     int recoveredValue48 = (int)(recoveredValue47);
                     int recoveredValue49 = (recoveredValue48 << 4);
                     short recoveredValue50 = (short)(recoveredValue49);
                     com.spire.presentation.packages.spridz recoveredValue51 = ((com.spire.presentation.packages.sprjez)(recoveredValue17)).spr_u2518__u2587_((long)(recoveredValue45), (short)(recoveredValue50));
                     com.spire.presentation.packages.spridz recoveredValue52 = recoveredValue51;
                     com.spire.presentation.packages.sprtxba recoveredValue53 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                     com.spire.presentation.packages.sprtxba recoveredValue54 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                     com.spire.presentation.packages.sprmy recoveredValue55 = ((com.spire.presentation.packages.sprtxba)(recoveredValue54)).spr_u203C_;
                     com.spire.presentation.packages.sprqjy recoveredValue56 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                     this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue53), (com.spire.presentation.packages.sprmy)(recoveredValue55), (com.spire.presentation.packages.sprqjy)(recoveredValue56), (com.spire.presentation.packages.spridz)(recoveredValue52), (com.spire.presentation.packages.sprfqy)((com.spire.presentation.packages.sprfqy)(recoveredValue1)));
                     this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprets recoveredValue57 = ((com.spire.presentation.packages.sprqpy)(recoveredValue21)).spr_u2530__u258F_();
                  com.spire.presentation.packages.sprtwr recoveredValue58 = ((com.spire.presentation.packages.sprets)(recoveredValue57)).spr_u232D__u2556_((int)(4014));
                  java.lang.Class recoveredValue59 = com.spire.presentation.packages.sprjez.class;
                  java.lang.Object recoveredValue60 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue58), (java.lang.Class)(recoveredValue59));
                  com.spire.presentation.packages.sprjez recoveredValue61 = (com.spire.presentation.packages.sprjez)((java.lang.Object)(recoveredValue60));
                  com.spire.presentation.packages.sprjez recoveredValue62 = recoveredValue61;
                  if (recoveredValue62 == null) {
                     com.spire.presentation.packages.sprtxba recoveredValue63 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                     com.spire.presentation.packages.sprtxba recoveredValue64 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                     com.spire.presentation.packages.sprmy recoveredValue65 = ((com.spire.presentation.packages.sprtxba)(recoveredValue64)).spr_u203C_;
                     com.spire.presentation.packages.sprqjy recoveredValue66 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                     this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue63), (com.spire.presentation.packages.sprmy)(recoveredValue65), (com.spire.presentation.packages.sprqjy)(recoveredValue66), (com.spire.presentation.packages.spridz)((com.spire.presentation.packages.spridz)(recoveredValue3)), (com.spire.presentation.packages.sprfqy)((com.spire.presentation.packages.sprfqy)(recoveredValue1)));
                     this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                     return;
                  } else {
                     com.spire.presentation.ActiveSlide recoveredValue67 = ((com.spire.presentation.ISlideComponent)(arg0)).getSlide();
                     long recoveredValue68 = ((com.spire.presentation.ActiveSlide)(recoveredValue67)).getSlideID();
                     long recoveredValue69 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u203C_;
                     long recoveredValue70 = (recoveredValue69 & 4294967295L);
                     int recoveredValue71 = (int)(recoveredValue70);
                     int recoveredValue72 = (recoveredValue71 << 4);
                     short recoveredValue73 = (short)(recoveredValue72);
                     com.spire.presentation.packages.spridz recoveredValue74 = ((com.spire.presentation.packages.sprjez)(recoveredValue62)).spr_u2518__u2587_((long)(recoveredValue68), (short)(recoveredValue73));
                     com.spire.presentation.packages.spridz recoveredValue75 = recoveredValue74;
                     com.spire.presentation.packages.sprtxba recoveredValue76 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                     com.spire.presentation.packages.sprtxba recoveredValue77 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                     com.spire.presentation.packages.sprmy recoveredValue78 = ((com.spire.presentation.packages.sprtxba)(recoveredValue77)).spr_u203C_;
                     com.spire.presentation.packages.sprqjy recoveredValue79 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                     this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue76), (com.spire.presentation.packages.sprmy)(recoveredValue78), (com.spire.presentation.packages.sprqjy)(recoveredValue79), (com.spire.presentation.packages.spridz)(recoveredValue75), (com.spire.presentation.packages.sprfqy)((com.spire.presentation.packages.sprfqy)(recoveredValue1)));
                     this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                     return;
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprrtaa recoveredValue80 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u2156__u25A4_();
         com.spire.presentation.packages.sprnty recoveredValue81 = ((com.spire.presentation.packages.sprrtaa)(recoveredValue80)).spr_u21C7__u2018_();
         if (recoveredValue81 == null) {
            java.lang.Object recoveredValue82 = null;
            com.spire.presentation.packages.sprtxba recoveredValue83 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
            com.spire.presentation.packages.sprvky recoveredValue84 = ((com.spire.presentation.packages.sprtxba)(recoveredValue83)).spr_u2019_;
            com.spire.presentation.packages.spryaz recoveredValue85 = ((com.spire.presentation.packages.sprvky)(recoveredValue84)).spr_u232B__u2122_();
            com.spire.presentation.packages.sprjsy recoveredValue86 = ((com.spire.presentation.packages.spryaz)(recoveredValue85)).spr_u2532__u2590_();
            com.spire.presentation.packages.sprtwr recoveredValue87 = ((com.spire.presentation.packages.sprjsy)(recoveredValue86)).spr_u232D__u2556_((int)(5000));
            java.lang.Class recoveredValue88 = com.spire.presentation.packages.sprusy.class;
            java.lang.Object recoveredValue89 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue87), (java.lang.Class)(recoveredValue88));
            com.spire.presentation.packages.sprusy recoveredValue90 = (com.spire.presentation.packages.sprusy)((java.lang.Object)(recoveredValue89));
            com.spire.presentation.packages.sprusy recoveredValue91 = recoveredValue90;
            if (recoveredValue90 == null) {
               com.spire.presentation.packages.sprtxba recoveredValue92 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
               com.spire.presentation.packages.sprtxba recoveredValue93 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
               com.spire.presentation.packages.sprmy recoveredValue94 = ((com.spire.presentation.packages.sprtxba)(recoveredValue93)).spr_u203C_;
               com.spire.presentation.packages.sprqjy recoveredValue95 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
               this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue92), (com.spire.presentation.packages.sprmy)(recoveredValue94), (com.spire.presentation.packages.sprqjy)(recoveredValue95), (com.spire.presentation.packages.spridz)((com.spire.presentation.packages.spridz)(recoveredValue82)), (com.spire.presentation.packages.sprfqy)((com.spire.presentation.packages.sprfqy)(recoveredValue1)));
               this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
               return;
            } else {
               java.lang.Object recoveredValue96 = null;
               java.lang.String recoveredValue97 = "T*T%[!2";
               java.lang.String recoveredValue98 = com.spire.presentation.packages.sprqrq.spr_u2156__u201C_((java.lang.String)(recoveredValue97));
               com.spire.presentation.packages.sprqpy recoveredValue99 = ((com.spire.presentation.packages.sprusy)(recoveredValue91)).spr_u258D__u2587_((java.lang.String)(recoveredValue98));
               com.spire.presentation.packages.sprqpy recoveredValue100 = recoveredValue99;
               if (recoveredValue99 == null) {
                  if (recoveredValue96 == null) {
                     com.spire.presentation.packages.sprtxba recoveredValue101 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                     com.spire.presentation.packages.sprtxba recoveredValue102 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                     com.spire.presentation.packages.sprmy recoveredValue103 = ((com.spire.presentation.packages.sprtxba)(recoveredValue102)).spr_u203C_;
                     com.spire.presentation.packages.sprqjy recoveredValue104 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                     this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue101), (com.spire.presentation.packages.sprmy)(recoveredValue103), (com.spire.presentation.packages.sprqjy)(recoveredValue104), (com.spire.presentation.packages.spridz)((com.spire.presentation.packages.spridz)(recoveredValue82)), (com.spire.presentation.packages.sprfqy)((com.spire.presentation.packages.sprfqy)(recoveredValue1)));
                     this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                     return;
                  } else {
                     com.spire.presentation.ActiveSlide recoveredValue105 = ((com.spire.presentation.ISlideComponent)(arg0)).getSlide();
                     long recoveredValue106 = ((com.spire.presentation.ActiveSlide)(recoveredValue105)).getSlideID();
                     long recoveredValue107 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u203C_;
                     long recoveredValue108 = (recoveredValue107 & 4294967295L);
                     int recoveredValue109 = (int)(recoveredValue108);
                     int recoveredValue110 = (recoveredValue109 << 4);
                     short recoveredValue111 = (short)(recoveredValue110);
                     com.spire.presentation.packages.spridz recoveredValue112 = ((com.spire.presentation.packages.sprjez)(recoveredValue96)).spr_u2518__u2587_((long)(recoveredValue106), (short)(recoveredValue111));
                     com.spire.presentation.packages.spridz recoveredValue113 = recoveredValue112;
                     com.spire.presentation.packages.sprtxba recoveredValue114 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                     com.spire.presentation.packages.sprtxba recoveredValue115 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                     com.spire.presentation.packages.sprmy recoveredValue116 = ((com.spire.presentation.packages.sprtxba)(recoveredValue115)).spr_u203C_;
                     com.spire.presentation.packages.sprqjy recoveredValue117 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                     this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue114), (com.spire.presentation.packages.sprmy)(recoveredValue116), (com.spire.presentation.packages.sprqjy)(recoveredValue117), (com.spire.presentation.packages.spridz)(recoveredValue113), (com.spire.presentation.packages.sprfqy)((com.spire.presentation.packages.sprfqy)(recoveredValue1)));
                     this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprets recoveredValue118 = ((com.spire.presentation.packages.sprqpy)(recoveredValue100)).spr_u2530__u258F_();
                  if (recoveredValue118 == null) {
                     if (recoveredValue96 == null) {
                        com.spire.presentation.packages.sprtxba recoveredValue119 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                        com.spire.presentation.packages.sprtxba recoveredValue120 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                        com.spire.presentation.packages.sprmy recoveredValue121 = ((com.spire.presentation.packages.sprtxba)(recoveredValue120)).spr_u203C_;
                        com.spire.presentation.packages.sprqjy recoveredValue122 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                        this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue119), (com.spire.presentation.packages.sprmy)(recoveredValue121), (com.spire.presentation.packages.sprqjy)(recoveredValue122), (com.spire.presentation.packages.spridz)((com.spire.presentation.packages.spridz)(recoveredValue82)), (com.spire.presentation.packages.sprfqy)((com.spire.presentation.packages.sprfqy)(recoveredValue1)));
                        this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                        return;
                     } else {
                        com.spire.presentation.ActiveSlide recoveredValue123 = ((com.spire.presentation.ISlideComponent)(arg0)).getSlide();
                        long recoveredValue124 = ((com.spire.presentation.ActiveSlide)(recoveredValue123)).getSlideID();
                        long recoveredValue125 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u203C_;
                        long recoveredValue126 = (recoveredValue125 & 4294967295L);
                        int recoveredValue127 = (int)(recoveredValue126);
                        int recoveredValue128 = (recoveredValue127 << 4);
                        short recoveredValue129 = (short)(recoveredValue128);
                        com.spire.presentation.packages.spridz recoveredValue130 = ((com.spire.presentation.packages.sprjez)(recoveredValue96)).spr_u2518__u2587_((long)(recoveredValue124), (short)(recoveredValue129));
                        com.spire.presentation.packages.spridz recoveredValue131 = recoveredValue130;
                        com.spire.presentation.packages.sprtxba recoveredValue132 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                        com.spire.presentation.packages.sprtxba recoveredValue133 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                        com.spire.presentation.packages.sprmy recoveredValue134 = ((com.spire.presentation.packages.sprtxba)(recoveredValue133)).spr_u203C_;
                        com.spire.presentation.packages.sprqjy recoveredValue135 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                        this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue132), (com.spire.presentation.packages.sprmy)(recoveredValue134), (com.spire.presentation.packages.sprqjy)(recoveredValue135), (com.spire.presentation.packages.spridz)(recoveredValue131), (com.spire.presentation.packages.sprfqy)((com.spire.presentation.packages.sprfqy)(recoveredValue1)));
                        this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprets recoveredValue136 = ((com.spire.presentation.packages.sprqpy)(recoveredValue100)).spr_u2530__u258F_();
                     com.spire.presentation.packages.sprtwr recoveredValue137 = ((com.spire.presentation.packages.sprets)(recoveredValue136)).spr_u232D__u2556_((int)(4014));
                     java.lang.Class recoveredValue138 = com.spire.presentation.packages.sprjez.class;
                     java.lang.Object recoveredValue139 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue137), (java.lang.Class)(recoveredValue138));
                     com.spire.presentation.packages.sprjez recoveredValue140 = (com.spire.presentation.packages.sprjez)((java.lang.Object)(recoveredValue139));
                     com.spire.presentation.packages.sprjez recoveredValue141 = recoveredValue140;
                     if (recoveredValue141 == null) {
                        com.spire.presentation.packages.sprtxba recoveredValue142 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                        com.spire.presentation.packages.sprtxba recoveredValue143 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                        com.spire.presentation.packages.sprmy recoveredValue144 = ((com.spire.presentation.packages.sprtxba)(recoveredValue143)).spr_u203C_;
                        com.spire.presentation.packages.sprqjy recoveredValue145 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                        this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue142), (com.spire.presentation.packages.sprmy)(recoveredValue144), (com.spire.presentation.packages.sprqjy)(recoveredValue145), (com.spire.presentation.packages.spridz)((com.spire.presentation.packages.spridz)(recoveredValue82)), (com.spire.presentation.packages.sprfqy)((com.spire.presentation.packages.sprfqy)(recoveredValue1)));
                        this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                        return;
                     } else {
                        com.spire.presentation.ActiveSlide recoveredValue146 = ((com.spire.presentation.ISlideComponent)(arg0)).getSlide();
                        long recoveredValue147 = ((com.spire.presentation.ActiveSlide)(recoveredValue146)).getSlideID();
                        long recoveredValue148 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u203C_;
                        long recoveredValue149 = (recoveredValue148 & 4294967295L);
                        int recoveredValue150 = (int)(recoveredValue149);
                        int recoveredValue151 = (recoveredValue150 << 4);
                        short recoveredValue152 = (short)(recoveredValue151);
                        com.spire.presentation.packages.spridz recoveredValue153 = ((com.spire.presentation.packages.sprjez)(recoveredValue141)).spr_u2518__u2587_((long)(recoveredValue147), (short)(recoveredValue152));
                        com.spire.presentation.packages.spridz recoveredValue154 = recoveredValue153;
                        com.spire.presentation.packages.sprtxba recoveredValue155 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                        com.spire.presentation.packages.sprtxba recoveredValue156 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                        com.spire.presentation.packages.sprmy recoveredValue157 = ((com.spire.presentation.packages.sprtxba)(recoveredValue156)).spr_u203C_;
                        com.spire.presentation.packages.sprqjy recoveredValue158 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                        this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue155), (com.spire.presentation.packages.sprmy)(recoveredValue157), (com.spire.presentation.packages.sprqjy)(recoveredValue158), (com.spire.presentation.packages.spridz)(recoveredValue154), (com.spire.presentation.packages.sprfqy)((com.spire.presentation.packages.sprfqy)(recoveredValue1)));
                        this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                        return;
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprrtaa recoveredValue159 = ((com.spire.presentation.packages.sprksaa)(arg1)).spr_u2156__u25A4_();
            com.spire.presentation.packages.sprnty recoveredValue160 = ((com.spire.presentation.packages.sprrtaa)(recoveredValue159)).spr_u21C7__u2018_();
            java.lang.Class recoveredValue161 = com.spire.presentation.packages.sprfqy.class;
            com.spire.presentation.packages.sprtwr recoveredValue162 = ((com.spire.presentation.packages.sprnty)(recoveredValue160)).spr_u2502__u2590_((java.lang.Class)(recoveredValue161));
            java.lang.Class recoveredValue163 = com.spire.presentation.packages.sprfqy.class;
            java.lang.Object recoveredValue164 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue162), (java.lang.Class)(recoveredValue163));
            com.spire.presentation.packages.sprfqy recoveredValue165 = (com.spire.presentation.packages.sprfqy)((java.lang.Object)(recoveredValue164));
            com.spire.presentation.packages.sprfqy recoveredValue166 = recoveredValue165;
            java.lang.Object recoveredValue167 = null;
            com.spire.presentation.packages.sprtxba recoveredValue168 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
            com.spire.presentation.packages.sprvky recoveredValue169 = ((com.spire.presentation.packages.sprtxba)(recoveredValue168)).spr_u2019_;
            com.spire.presentation.packages.spryaz recoveredValue170 = ((com.spire.presentation.packages.sprvky)(recoveredValue169)).spr_u232B__u2122_();
            com.spire.presentation.packages.sprjsy recoveredValue171 = ((com.spire.presentation.packages.spryaz)(recoveredValue170)).spr_u2532__u2590_();
            com.spire.presentation.packages.sprtwr recoveredValue172 = ((com.spire.presentation.packages.sprjsy)(recoveredValue171)).spr_u232D__u2556_((int)(5000));
            java.lang.Class recoveredValue173 = com.spire.presentation.packages.sprusy.class;
            java.lang.Object recoveredValue174 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue172), (java.lang.Class)(recoveredValue173));
            com.spire.presentation.packages.sprusy recoveredValue175 = (com.spire.presentation.packages.sprusy)((java.lang.Object)(recoveredValue174));
            com.spire.presentation.packages.sprusy recoveredValue176 = recoveredValue175;
            if (recoveredValue175 == null) {
               com.spire.presentation.packages.sprtxba recoveredValue177 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
               com.spire.presentation.packages.sprtxba recoveredValue178 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
               com.spire.presentation.packages.sprmy recoveredValue179 = ((com.spire.presentation.packages.sprtxba)(recoveredValue178)).spr_u203C_;
               com.spire.presentation.packages.sprqjy recoveredValue180 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
               this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue177), (com.spire.presentation.packages.sprmy)(recoveredValue179), (com.spire.presentation.packages.sprqjy)(recoveredValue180), (com.spire.presentation.packages.spridz)((com.spire.presentation.packages.spridz)(recoveredValue167)), (com.spire.presentation.packages.sprfqy)(recoveredValue166));
               this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
               return;
            } else {
               java.lang.Object recoveredValue181 = null;
               java.lang.String recoveredValue182 = "T*T%[!2";
               java.lang.String recoveredValue183 = com.spire.presentation.packages.sprqrq.spr_u2156__u201C_((java.lang.String)(recoveredValue182));
               com.spire.presentation.packages.sprqpy recoveredValue184 = ((com.spire.presentation.packages.sprusy)(recoveredValue176)).spr_u258D__u2587_((java.lang.String)(recoveredValue183));
               com.spire.presentation.packages.sprqpy recoveredValue185 = recoveredValue184;
               if (recoveredValue184 == null) {
                  if (recoveredValue181 == null) {
                     com.spire.presentation.packages.sprtxba recoveredValue186 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                     com.spire.presentation.packages.sprtxba recoveredValue187 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                     com.spire.presentation.packages.sprmy recoveredValue188 = ((com.spire.presentation.packages.sprtxba)(recoveredValue187)).spr_u203C_;
                     com.spire.presentation.packages.sprqjy recoveredValue189 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                     this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue186), (com.spire.presentation.packages.sprmy)(recoveredValue188), (com.spire.presentation.packages.sprqjy)(recoveredValue189), (com.spire.presentation.packages.spridz)((com.spire.presentation.packages.spridz)(recoveredValue167)), (com.spire.presentation.packages.sprfqy)(recoveredValue166));
                     this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                     return;
                  } else {
                     com.spire.presentation.ActiveSlide recoveredValue190 = ((com.spire.presentation.ISlideComponent)(arg0)).getSlide();
                     long recoveredValue191 = ((com.spire.presentation.ActiveSlide)(recoveredValue190)).getSlideID();
                     long recoveredValue192 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u203C_;
                     long recoveredValue193 = (recoveredValue192 & 4294967295L);
                     int recoveredValue194 = (int)(recoveredValue193);
                     int recoveredValue195 = (recoveredValue194 << 4);
                     short recoveredValue196 = (short)(recoveredValue195);
                     com.spire.presentation.packages.spridz recoveredValue197 = ((com.spire.presentation.packages.sprjez)(recoveredValue181)).spr_u2518__u2587_((long)(recoveredValue191), (short)(recoveredValue196));
                     com.spire.presentation.packages.spridz recoveredValue198 = recoveredValue197;
                     com.spire.presentation.packages.sprtxba recoveredValue199 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                     com.spire.presentation.packages.sprtxba recoveredValue200 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                     com.spire.presentation.packages.sprmy recoveredValue201 = ((com.spire.presentation.packages.sprtxba)(recoveredValue200)).spr_u203C_;
                     com.spire.presentation.packages.sprqjy recoveredValue202 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                     this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue199), (com.spire.presentation.packages.sprmy)(recoveredValue201), (com.spire.presentation.packages.sprqjy)(recoveredValue202), (com.spire.presentation.packages.spridz)(recoveredValue198), (com.spire.presentation.packages.sprfqy)(recoveredValue166));
                     this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                     return;
                  }
               } else {
                  com.spire.presentation.packages.sprets recoveredValue203 = ((com.spire.presentation.packages.sprqpy)(recoveredValue185)).spr_u2530__u258F_();
                  if (recoveredValue203 == null) {
                     if (recoveredValue181 == null) {
                        com.spire.presentation.packages.sprtxba recoveredValue204 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                        com.spire.presentation.packages.sprtxba recoveredValue205 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                        com.spire.presentation.packages.sprmy recoveredValue206 = ((com.spire.presentation.packages.sprtxba)(recoveredValue205)).spr_u203C_;
                        com.spire.presentation.packages.sprqjy recoveredValue207 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                        this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue204), (com.spire.presentation.packages.sprmy)(recoveredValue206), (com.spire.presentation.packages.sprqjy)(recoveredValue207), (com.spire.presentation.packages.spridz)((com.spire.presentation.packages.spridz)(recoveredValue167)), (com.spire.presentation.packages.sprfqy)(recoveredValue166));
                        this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                        return;
                     } else {
                        com.spire.presentation.ActiveSlide recoveredValue208 = ((com.spire.presentation.ISlideComponent)(arg0)).getSlide();
                        long recoveredValue209 = ((com.spire.presentation.ActiveSlide)(recoveredValue208)).getSlideID();
                        long recoveredValue210 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u203C_;
                        long recoveredValue211 = (recoveredValue210 & 4294967295L);
                        int recoveredValue212 = (int)(recoveredValue211);
                        int recoveredValue213 = (recoveredValue212 << 4);
                        short recoveredValue214 = (short)(recoveredValue213);
                        com.spire.presentation.packages.spridz recoveredValue215 = ((com.spire.presentation.packages.sprjez)(recoveredValue181)).spr_u2518__u2587_((long)(recoveredValue209), (short)(recoveredValue214));
                        com.spire.presentation.packages.spridz recoveredValue216 = recoveredValue215;
                        com.spire.presentation.packages.sprtxba recoveredValue217 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                        com.spire.presentation.packages.sprtxba recoveredValue218 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                        com.spire.presentation.packages.sprmy recoveredValue219 = ((com.spire.presentation.packages.sprtxba)(recoveredValue218)).spr_u203C_;
                        com.spire.presentation.packages.sprqjy recoveredValue220 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                        this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue217), (com.spire.presentation.packages.sprmy)(recoveredValue219), (com.spire.presentation.packages.sprqjy)(recoveredValue220), (com.spire.presentation.packages.spridz)(recoveredValue216), (com.spire.presentation.packages.sprfqy)(recoveredValue166));
                        this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                        return;
                     }
                  } else {
                     com.spire.presentation.packages.sprets recoveredValue221 = ((com.spire.presentation.packages.sprqpy)(recoveredValue185)).spr_u2530__u258F_();
                     com.spire.presentation.packages.sprtwr recoveredValue222 = ((com.spire.presentation.packages.sprets)(recoveredValue221)).spr_u232D__u2556_((int)(4014));
                     java.lang.Class recoveredValue223 = com.spire.presentation.packages.sprjez.class;
                     java.lang.Object recoveredValue224 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue222), (java.lang.Class)(recoveredValue223));
                     com.spire.presentation.packages.sprjez recoveredValue225 = (com.spire.presentation.packages.sprjez)((java.lang.Object)(recoveredValue224));
                     com.spire.presentation.packages.sprjez recoveredValue226 = recoveredValue225;
                     if (recoveredValue226 == null) {
                        com.spire.presentation.packages.sprtxba recoveredValue227 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                        com.spire.presentation.packages.sprtxba recoveredValue228 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                        com.spire.presentation.packages.sprmy recoveredValue229 = ((com.spire.presentation.packages.sprtxba)(recoveredValue228)).spr_u203C_;
                        com.spire.presentation.packages.sprqjy recoveredValue230 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                        this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue227), (com.spire.presentation.packages.sprmy)(recoveredValue229), (com.spire.presentation.packages.sprqjy)(recoveredValue230), (com.spire.presentation.packages.spridz)((com.spire.presentation.packages.spridz)(recoveredValue167)), (com.spire.presentation.packages.sprfqy)(recoveredValue166));
                        this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                        return;
                     } else {
                        com.spire.presentation.ActiveSlide recoveredValue231 = ((com.spire.presentation.ISlideComponent)(arg0)).getSlide();
                        long recoveredValue232 = ((com.spire.presentation.ActiveSlide)(recoveredValue231)).getSlideID();
                        long recoveredValue233 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u203C_;
                        long recoveredValue234 = (recoveredValue233 & 4294967295L);
                        int recoveredValue235 = (int)(recoveredValue234);
                        int recoveredValue236 = (recoveredValue235 << 4);
                        short recoveredValue237 = (short)(recoveredValue236);
                        com.spire.presentation.packages.spridz recoveredValue238 = ((com.spire.presentation.packages.sprjez)(recoveredValue226)).spr_u2518__u2587_((long)(recoveredValue232), (short)(recoveredValue237));
                        com.spire.presentation.packages.spridz recoveredValue239 = recoveredValue238;
                        com.spire.presentation.packages.sprtxba recoveredValue240 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                        com.spire.presentation.packages.sprtxba recoveredValue241 = ((com.spire.presentation.packages.sprgoca)(arg3)).spr_u00B6_;
                        com.spire.presentation.packages.sprmy recoveredValue242 = ((com.spire.presentation.packages.sprtxba)(recoveredValue241)).spr_u203C_;
                        com.spire.presentation.packages.sprqjy recoveredValue243 = ((com.spire.presentation.packages.sprlrca)(arg2)).spr_u2031_;
                        this.spr_u258B__u3027_((com.spire.presentation.packages.sprtxba)(recoveredValue240), (com.spire.presentation.packages.sprmy)(recoveredValue242), (com.spire.presentation.packages.sprqjy)(recoveredValue243), (com.spire.presentation.packages.spridz)(recoveredValue239), (com.spire.presentation.packages.sprfqy)(recoveredValue166));
                        this.spr_u258A__u3028_((com.spire.presentation.packages.sprksaa)(arg1), (com.spire.presentation.packages.sprgoca)(arg3));
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   public sprxbca(com.spire.presentation.ISlideComponent arg0) {
      java.lang.String recoveredValue0 = "urn:oasis:names:tc:opendocument:xmlns:text:1.0";
      super();
      com.spire.presentation.packages.sprieca recoveredValue2 = new com.spire.presentation.packages.sprieca();
      this.spr_u222E_ = recoveredValue2;
      com.spire.presentation.TextAutofitType recoveredValue3 = com.spire.presentation.TextAutofitType.UN_DEFINED;
      this.spr_u2046_ = recoveredValue3;
      com.spire.presentation.packages.sprugca recoveredValue5 = new com.spire.presentation.packages.sprugca();
      this.spr_uFE3C_ = recoveredValue5;
      com.spire.presentation.drawing.ExtensionList recoveredValue7 = new com.spire.presentation.drawing.ExtensionList();
      this.spr_u2327_ = recoveredValue7;
      this.spr_u21A0_ = 1.0F;
      this.spr_u2019_ = 0.0F;
      java.lang.Float recoveredValue8 = java.lang.Float.valueOf((float)(java.lang.Float.intBitsToFloat(2143289344)));
      this.spr_u2021_ = recoveredValue8;
      com.spire.presentation.TriState recoveredValue9 = com.spire.presentation.TriState.NULL;
      this.spr_u201D_ = recoveredValue9;
      com.spire.presentation.TextVerticalOverflowType recoveredValue10 = com.spire.presentation.TextVerticalOverflowType.NONE;
      this.spr_u224C_ = recoveredValue10;
      com.spire.presentation.TextHorizontalOverflowType recoveredValue11 = com.spire.presentation.TextHorizontalOverflowType.NONE;
      this.spr_u2023_ = recoveredValue11;
      com.spire.presentation.VerticalTextType recoveredValue12 = com.spire.presentation.VerticalTextType.NONE;
      this.spr_u00AC_ = recoveredValue12;
      com.spire.presentation.TriState recoveredValue13 = com.spire.presentation.TriState.NULL;
      this.spr_u201C_ = recoveredValue13;
      this.spr_u203C_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
      this.spr_u2030_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
      this.spr_u222B_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
      this.spr_u2328_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
      this.spr_u222C_ = -1;
      this.spr_u232D_ = java.lang.Double.longBitsToDouble(9221120237041090560L);
      com.spire.presentation.TriState recoveredValue14 = com.spire.presentation.TriState.NULL;
      this.spr_u2018_ = recoveredValue14;
      com.spire.presentation.TriState recoveredValue15 = com.spire.presentation.TriState.NULL;
      this.spr_u21A1_ = recoveredValue15;
      com.spire.presentation.TextAnchorType recoveredValue16 = com.spire.presentation.TextAnchorType.NONE;
      this.spr_u232B_ = recoveredValue16;
      com.spire.presentation.TriState recoveredValue17 = com.spire.presentation.TriState.NULL;
      this.spr_u00A7_ = recoveredValue17;
      com.spire.presentation.TriState recoveredValue18 = com.spire.presentation.TriState.NULL;
      this.spr_u2022_ = recoveredValue18;
      this.spr_u2013_ = ((0 & 1) != 0);
      com.spire.presentation.TriState recoveredValue19 = com.spire.presentation.TriState.NULL;
      this.spr_u2020_ = recoveredValue19;
      com.spire.presentation.drawing.FormatThreeD recoveredValue21 = new com.spire.presentation.drawing.FormatThreeD();
      this.spr_u233A_ = recoveredValue21;
      this.spr_u00B6_ = 0L;
      this.spr_u06E9_ = null;
      com.spire.presentation.packages.sprnoca recoveredValue23 = new com.spire.presentation.packages.sprnoca();
      this.spr_u2247_ = recoveredValue23;
      this.spr_u2031_ = -1;
      this.spr_u203B_ = recoveredValue0;
      this.spr_u06E9_ = arg0;
      com.spire.presentation.collections.ParagraphCollection recoveredValue25 = new com.spire.presentation.collections.ParagraphCollection();
      this.spr_u21C6_ = recoveredValue25;
      com.spire.presentation.collections.ParagraphCollection recoveredValue26 = ((com.spire.presentation.packages.sprxbca)(this)).getParagraphs();
      ((com.spire.presentation.collections.ParagraphList)(recoveredValue26)).spr_u201C_ = this;
      com.spire.presentation.TextStyle recoveredValue28 = new com.spire.presentation.TextStyle((com.spire.presentation.ISlideComponent)(this));
      this.spr_u222D_ = recoveredValue28;
      boolean recoveredValue29 = ((java.lang.Object)(arg0) instanceof com.spire.presentation.Cell);
      if ((recoveredValue29 ? 1 : 0) == 0) {
         com.spire.presentation.TextStyle recoveredValue30 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
         com.spire.presentation.packages.sprshca recoveredValue32 = new com.spire.presentation.packages.sprshca((com.spire.presentation.packages.sprxbca)(this));
         ((com.spire.presentation.TextStyle)(recoveredValue30)).spr_u2019_ = recoveredValue32;
         if (!(arg0 == null)) {
            try {
               com.spire.presentation.TextStyle recoveredValue33 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
               com.spire.presentation.packages.sprpaca recoveredValue35 = new com.spire.presentation.packages.sprpaca((com.spire.presentation.packages.sprxbca)(this));
               ((com.spire.presentation.TextStyle)(recoveredValue33)).spr_u2019_ = recoveredValue35;
               return;
            } catch (java.lang.Exception recoveredValue36) {
               ((java.lang.Exception)(recoveredValue36)).printStackTrace();
               return;
            }
         }
         return;
      } else {
         com.spire.presentation.Cell recoveredValue37 = (com.spire.presentation.Cell)((java.lang.Object)(arg0));
         com.spire.presentation.packages.sprdgca recoveredValue38 = ((com.spire.presentation.Cell)(recoveredValue37)).spr_u3004__u2557_();
         com.spire.presentation.packages.sprnoca recoveredValue39 = ((com.spire.presentation.packages.sprdgca)(recoveredValue38)).spr_u2018_;
         this.spr_u2247_ = recoveredValue39;
         com.spire.presentation.TextStyle recoveredValue40 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
         com.spire.presentation.packages.sprshca recoveredValue42 = new com.spire.presentation.packages.sprshca((com.spire.presentation.packages.sprxbca)(this));
         ((com.spire.presentation.TextStyle)(recoveredValue40)).spr_u2019_ = recoveredValue42;
         if (!(arg0 == null)) {
            try {
               com.spire.presentation.TextStyle recoveredValue43 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
               com.spire.presentation.packages.sprpaca recoveredValue45 = new com.spire.presentation.packages.sprpaca((com.spire.presentation.packages.sprxbca)(this));
               ((com.spire.presentation.TextStyle)(recoveredValue43)).spr_u2019_ = recoveredValue45;
               return;
            } catch (java.lang.Exception recoveredValue46) {
               ((java.lang.Exception)(recoveredValue46)).printStackTrace();
               return;
            }
         }
         return;
      }
   }

   private void spr_u258B__u3027_(com.spire.presentation.packages.sprtxba arg0, com.spire.presentation.packages.sprmy arg1, com.spire.presentation.packages.sprqjy arg2, com.spire.presentation.packages.spridz arg3, com.spire.presentation.packages.sprfqy arg4) throws java.lang.Exception {
      java.lang.Class recoveredValue0 = com.spire.presentation.packages.sprsqy.class;
      com.spire.presentation.packages.sprtwr recoveredValue1 = ((com.spire.presentation.packages.sprqjy)(arg2)).spr_u2519__u2590_((java.lang.Class)(recoveredValue0));
      com.spire.presentation.packages.sprsqy recoveredValue2 = (com.spire.presentation.packages.sprsqy)((java.lang.Object)(recoveredValue1));
      com.spire.presentation.packages.sprsqy recoveredValue3 = recoveredValue2;
      java.lang.Class recoveredValue4 = com.spire.presentation.packages.sprdqy.class;
      com.spire.presentation.packages.sprtwr recoveredValue5 = ((com.spire.presentation.packages.sprqjy)(arg2)).spr_u2519__u2590_((java.lang.Class)(recoveredValue4));
      com.spire.presentation.packages.sprdqy recoveredValue6 = (com.spire.presentation.packages.sprdqy)((java.lang.Object)(recoveredValue5));
      com.spire.presentation.packages.sprdqy recoveredValue7 = recoveredValue6;
      tryExitrecoveredValue8: {
try {
         com.spire.presentation.TextFont[] recoveredValue9 = ((com.spire.presentation.packages.sprtxba)(arg0)).spr_u00A7_;
         this.spr_u322D__u20DF__u3028_((com.spire.presentation.TextFont[])(recoveredValue9), (com.spire.presentation.packages.sprmy)(arg1), (com.spire.presentation.packages.sprsqy)(recoveredValue3), (com.spire.presentation.packages.spridz)(arg3), (com.spire.presentation.packages.sprdqy)(recoveredValue7), (com.spire.presentation.packages.sprfqy)(arg4));
         
         break tryExitrecoveredValue8;
      } catch (com.spire.presentation.DocumentEditException recoveredValue11) {
         ((com.spire.presentation.DocumentEditException)(recoveredValue11)).printStackTrace();
         try {
            ((com.spire.presentation.packages.sprxbca)(this)).spr_u2530__u3027_((com.spire.presentation.packages.sprqjy)(arg2), (com.spire.presentation.packages.sprtxba)(arg0));
            return;
         } catch (com.spire.presentation.DocumentEditException recoveredValue12) {
            ((com.spire.presentation.DocumentEditException)(recoveredValue12)).printStackTrace();
            return;
         }
      }
      }
      try {
         ((com.spire.presentation.packages.sprxbca)(this)).spr_u2530__u3027_((com.spire.presentation.packages.sprqjy)(arg2), (com.spire.presentation.packages.sprtxba)(arg0));
         return;
      } catch (com.spire.presentation.DocumentEditException recoveredValue13) {
         ((com.spire.presentation.DocumentEditException)(recoveredValue13)).printStackTrace();
         return;
      }
   }

   private void spr_u322D__u20DF__u3028_(com.spire.presentation.TextFont[] arg0, com.spire.presentation.packages.sprmy arg1, com.spire.presentation.packages.sprsqy arg2, com.spire.presentation.packages.spridz arg3, com.spire.presentation.packages.sprdqy arg4, com.spire.presentation.packages.sprfqy arg5) throws java.lang.Exception {
      if (!(arg2 != null)) {
         return;
      }
      int recoveredValue0 = 0;
      char[] recoveredValue1 = new char[1];
      recoveredValue1[0] = (char)(13);
      char[] recoveredValue2 = recoveredValue1;
      if (arg4 == null) {
         if (arg2 == null) {
            com.spire.presentation.collections.ParagraphCollection recoveredValue3 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u21C6_;
            java.lang.String recoveredValue4 = "";
            ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue3)).spr_u2511__u00A7_((java.lang.String)(recoveredValue4));
            com.spire.presentation.TextStyle recoveredValue5 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
            ((com.spire.presentation.TextStyle)(recoveredValue5)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
            return;
         } else {
            com.spire.presentation.collections.ParagraphCollection recoveredValue6 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u21C6_;
            java.lang.String recoveredValue7 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u215B__u258F_();
            ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue6)).spr_u2511__u00A7_((java.lang.String)(recoveredValue7));
            com.spire.presentation.ActiveSlide recoveredValue8 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
            if (recoveredValue8 == null) {
               com.spire.presentation.TextStyle recoveredValue9 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
               ((com.spire.presentation.TextStyle)(recoveredValue9)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
               return;
            } else {
               com.spire.presentation.ActiveSlide recoveredValue10 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
               boolean recoveredValue11 = ((java.lang.Object)(recoveredValue10) instanceof com.spire.presentation.packages.sprwmca);
               if ((recoveredValue11 ? 1 : 0) == 0) {
                  com.spire.presentation.TextStyle recoveredValue12 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                  ((com.spire.presentation.TextStyle)(recoveredValue12)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
                  return;
               } else {
                  com.spire.presentation.ISlideComponent recoveredValue13 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                  if (recoveredValue13 == null) {
                     com.spire.presentation.TextStyle recoveredValue14 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                     ((com.spire.presentation.TextStyle)(recoveredValue14)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
                     return;
                  } else {
                     com.spire.presentation.ISlideComponent recoveredValue15 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                     java.lang.Class recoveredValue16 = com.spire.presentation.Shape.class;
                     java.lang.Object recoveredValue17 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue15), (java.lang.Class)(recoveredValue16));
                     com.spire.presentation.Shape recoveredValue18 = (com.spire.presentation.Shape)((java.lang.Object)(recoveredValue17));
                     com.spire.presentation.Shape recoveredValue19 = recoveredValue18;
                     if (recoveredValue18 == null) {
                        com.spire.presentation.TextStyle recoveredValue20 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                        ((com.spire.presentation.TextStyle)(recoveredValue20)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
                        return;
                     } else {
                        com.spire.presentation.PlaceholderEx recoveredValue21 = ((com.spire.presentation.Shape)(recoveredValue19)).getPlaceholder();
                        if (recoveredValue21 == null) {
                           com.spire.presentation.TextStyle recoveredValue22 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                           ((com.spire.presentation.TextStyle)(recoveredValue22)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
                           return;
                        } else {
                           com.spire.presentation.PlaceholderEx recoveredValue23 = ((com.spire.presentation.Shape)(recoveredValue19)).getPlaceholder();
                           com.spire.presentation.PlaceholderType recoveredValue24 = ((com.spire.presentation.PlaceholderEx)(recoveredValue23)).getType();
                           com.spire.presentation.PlaceholderType recoveredValue25 = com.spire.presentation.PlaceholderType.BODY;
                           if (((java.lang.Object)(recoveredValue24)) != ((java.lang.Object)(recoveredValue25))) {
                              com.spire.presentation.TextStyle recoveredValue26 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                              ((com.spire.presentation.TextStyle)(recoveredValue26)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
                              return;
                           } else {
                              int recoveredValue27 = 0;
                              int recoveredValue28 = (int)(recoveredValue27);
                              int recoveredValue29 = (int)(0);
                              looprecoveredValue30: while (true) {
                                 com.spire.presentation.collections.ParagraphCollection recoveredValue31 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u21C6_;
                                 int recoveredValue32 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue31)).getCount();
                                 if (recoveredValue29 >= recoveredValue32) {
                                    com.spire.presentation.TextStyle recoveredValue33 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                                    ((com.spire.presentation.TextStyle)(recoveredValue33)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
                                    return;
                                 } else {
                                    com.spire.presentation.collections.ParagraphCollection recoveredValue34 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u21C6_;
                                    com.spire.presentation.ParagraphEx recoveredValue35 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue34)).get((int)(recoveredValue28));
                                    joinrecoveredValue36: {
                              if (recoveredValue35 == null) {
                                       
                                       break joinrecoveredValue36;
                                    } else {
                                       com.spire.presentation.collections.ParagraphCollection recoveredValue38 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u21C6_;
                                       com.spire.presentation.ParagraphEx recoveredValue39 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue38)).get((int)(recoveredValue28));
                                       int recoveredValue43;
                                       joinrecoveredValue40: {
                                 if (recoveredValue28 <= 8) {
                                          recoveredValue43 = (int)(recoveredValue28);
                                          break joinrecoveredValue40;
                                       } else {
                                          recoveredValue43 = (int)(0);
                                          break joinrecoveredValue40;
                                       }
                                       }
                                       short recoveredValue44 = (short)(recoveredValue43);
                                       ((com.spire.presentation.ParagraphEx)(recoveredValue39)).setDepth((short)(recoveredValue44));
                                       
                                       break joinrecoveredValue36;
                                    }
                                    }
                                    int recoveredValue46 = recoveredValue28 + (1);
                                    int recoveredValue47 = (int)(recoveredValue46);
                                    int recoveredValue48 = (int)(recoveredValue46);
                                    recoveredValue28 = recoveredValue47;
                                    recoveredValue29 = recoveredValue48;
                                    continue looprecoveredValue30;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      } else {
         byte[] recoveredValue49 = ((com.spire.presentation.packages.sprdqy)(arg4)).spr_u2020_;
         if (recoveredValue49 == null) {
            if (arg2 == null) {
               com.spire.presentation.collections.ParagraphCollection recoveredValue50 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u21C6_;
               java.lang.String recoveredValue51 = "";
               ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue50)).spr_u2511__u00A7_((java.lang.String)(recoveredValue51));
               com.spire.presentation.TextStyle recoveredValue52 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
               ((com.spire.presentation.TextStyle)(recoveredValue52)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
               return;
            } else {
               com.spire.presentation.collections.ParagraphCollection recoveredValue53 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u21C6_;
               java.lang.String recoveredValue54 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u215B__u258F_();
               ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue53)).spr_u2511__u00A7_((java.lang.String)(recoveredValue54));
               com.spire.presentation.ActiveSlide recoveredValue55 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
               if (recoveredValue55 == null) {
                  com.spire.presentation.TextStyle recoveredValue56 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                  ((com.spire.presentation.TextStyle)(recoveredValue56)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
                  return;
               } else {
                  com.spire.presentation.ActiveSlide recoveredValue57 = ((com.spire.presentation.packages.sprxbca)(this)).getSlide();
                  boolean recoveredValue58 = ((java.lang.Object)(recoveredValue57) instanceof com.spire.presentation.packages.sprwmca);
                  if ((recoveredValue58 ? 1 : 0) == 0) {
                     com.spire.presentation.TextStyle recoveredValue59 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                     ((com.spire.presentation.TextStyle)(recoveredValue59)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
                     return;
                  } else {
                     com.spire.presentation.ISlideComponent recoveredValue60 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                     if (recoveredValue60 == null) {
                        com.spire.presentation.TextStyle recoveredValue61 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                        ((com.spire.presentation.TextStyle)(recoveredValue61)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
                        return;
                     } else {
                        com.spire.presentation.ISlideComponent recoveredValue62 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u06E9_;
                        java.lang.Class recoveredValue63 = com.spire.presentation.Shape.class;
                        java.lang.Object recoveredValue64 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue62), (java.lang.Class)(recoveredValue63));
                        com.spire.presentation.Shape recoveredValue65 = (com.spire.presentation.Shape)((java.lang.Object)(recoveredValue64));
                        com.spire.presentation.Shape recoveredValue66 = recoveredValue65;
                        if (recoveredValue65 == null) {
                           com.spire.presentation.TextStyle recoveredValue67 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                           ((com.spire.presentation.TextStyle)(recoveredValue67)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
                           return;
                        } else {
                           com.spire.presentation.PlaceholderEx recoveredValue68 = ((com.spire.presentation.Shape)(recoveredValue66)).getPlaceholder();
                           if (recoveredValue68 == null) {
                              com.spire.presentation.TextStyle recoveredValue69 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                              ((com.spire.presentation.TextStyle)(recoveredValue69)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
                              return;
                           } else {
                              com.spire.presentation.PlaceholderEx recoveredValue70 = ((com.spire.presentation.Shape)(recoveredValue66)).getPlaceholder();
                              com.spire.presentation.PlaceholderType recoveredValue71 = ((com.spire.presentation.PlaceholderEx)(recoveredValue70)).getType();
                              com.spire.presentation.PlaceholderType recoveredValue72 = com.spire.presentation.PlaceholderType.BODY;
                              if (((java.lang.Object)(recoveredValue71)) != ((java.lang.Object)(recoveredValue72))) {
                                 com.spire.presentation.TextStyle recoveredValue73 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                                 ((com.spire.presentation.TextStyle)(recoveredValue73)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
                                 return;
                              } else {
                                 int recoveredValue74 = 0;
                                 int recoveredValue75 = (int)(recoveredValue74);
                                 int recoveredValue76 = (int)(0);
                                 looprecoveredValue77: while (true) {
                                    com.spire.presentation.collections.ParagraphCollection recoveredValue78 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u21C6_;
                                    int recoveredValue79 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue78)).getCount();
                                    if (recoveredValue76 >= recoveredValue79) {
                                       com.spire.presentation.TextStyle recoveredValue80 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                                       ((com.spire.presentation.TextStyle)(recoveredValue80)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
                                       return;
                                    } else {
                                       com.spire.presentation.collections.ParagraphCollection recoveredValue81 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u21C6_;
                                       com.spire.presentation.ParagraphEx recoveredValue82 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue81)).get((int)(recoveredValue75));
                                       joinrecoveredValue83: {
                                 if (recoveredValue82 == null) {
                                          
                                          break joinrecoveredValue83;
                                       } else {
                                          com.spire.presentation.collections.ParagraphCollection recoveredValue85 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u21C6_;
                                          com.spire.presentation.ParagraphEx recoveredValue86 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue85)).get((int)(recoveredValue75));
                                          int recoveredValue90;
                                          joinrecoveredValue87: {
                                    if (recoveredValue75 <= 8) {
                                             recoveredValue90 = (int)(recoveredValue75);
                                             break joinrecoveredValue87;
                                          } else {
                                             recoveredValue90 = (int)(0);
                                             break joinrecoveredValue87;
                                          }
                                          }
                                          short recoveredValue91 = (short)(recoveredValue90);
                                          ((com.spire.presentation.ParagraphEx)(recoveredValue86)).setDepth((short)(recoveredValue91));
                                          
                                          break joinrecoveredValue83;
                                       }
                                       }
                                       int recoveredValue93 = recoveredValue75 + (1);
                                       int recoveredValue94 = (int)(recoveredValue93);
                                       int recoveredValue95 = (int)(recoveredValue93);
                                       recoveredValue75 = recoveredValue94;
                                       recoveredValue76 = recoveredValue95;
                                       continue looprecoveredValue77;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         } else {
            byte[] recoveredValue96 = ((com.spire.presentation.packages.sprdqy)(arg4)).spr_u2020_;
            byte[] recoveredValue97 = recoveredValue96;
            int recoveredValue98 = 0;
            int recoveredValue99 = ((com.spire.presentation.packages.sprdqy)(arg4)).spr_u201C_;
            int recoveredValue100 = recoveredValue99;
            int recoveredValue101 = 0;
            int recoveredValue102 = 0;
            java.lang.String recoveredValue103 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
            int recoveredValue104 = ((java.lang.String)(recoveredValue103)).length();
            int recoveredValue105 = recoveredValue104;
            com.spire.presentation.packages.sprwvn recoveredValue107 = new com.spire.presentation.packages.sprwvn();
            com.spire.presentation.packages.sprwvn recoveredValue108 = recoveredValue107;
            com.spire.presentation.packages.sprwvn recoveredValue110 = new com.spire.presentation.packages.sprwvn();
            com.spire.presentation.packages.sprwvn recoveredValue111 = recoveredValue110;
            int recoveredValue113 = (int)(recoveredValue0);
            int recoveredValue114 = (int)(recoveredValue101);
            int recoveredValue115 = (int)(recoveredValue101);
            int recoveredValue424;
            int recoveredValue425;
            loopExitrecoveredValue112: {
      looprecoveredValue116: while (true) {
               if (recoveredValue115 > recoveredValue105) {
                  recoveredValue424 = (int)(recoveredValue113);
      recoveredValue425 = (int)(recoveredValue114);
                  break loopExitrecoveredValue112;
               } else {
                  com.spire.presentation.ParagraphEx recoveredValue119 = new com.spire.presentation.ParagraphEx();
                  com.spire.presentation.ParagraphEx recoveredValue120 = recoveredValue119;
                  com.spire.presentation.TextParagraphProperties recoveredValue121 = ((com.spire.presentation.ParagraphPropertiesEx)(recoveredValue119)).spr_u201D_;
                  com.spire.presentation.TextParagraphProperties recoveredValue122 = recoveredValue121;
                  int recoveredValue123 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue108), (java.lang.Object)(recoveredValue120));
                  int recoveredValue124 = recoveredValue113 + (4);
                  int recoveredValue125 = (recoveredValue98 + recoveredValue113);
                  int recoveredValue126 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue125));
                  int recoveredValue127 = recoveredValue126;
                  int recoveredValue128 = recoveredValue124 + (2);
                  int recoveredValue129 = (recoveredValue98 + recoveredValue124);
                  short recoveredValue130 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue129));
                  ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).setLevel((short)(recoveredValue130));
                  int recoveredValue131 = recoveredValue127 + (-1);
                  int recoveredValue132 = recoveredValue131;
                  int recoveredValue133 = recoveredValue128 + (4);
                  int recoveredValue134 = (recoveredValue98 + recoveredValue128);
                  int recoveredValue135 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue134));
                  int recoveredValue136 = recoveredValue135;
                  com.spire.presentation.TriState recoveredValue137 = com.spire.presentation.TriState.NULL;
                  com.spire.presentation.TriState recoveredValue138 = recoveredValue137;
                  int recoveredValue139 = (recoveredValue136 & 15);
                  int recoveredValue157;
                  com.spire.presentation.TriState recoveredValue158;
                  joinrecoveredValue140: {
            if (recoveredValue139 == 0) {
                     com.spire.presentation.TriState recoveredValue141 = com.spire.presentation.TriState.NULL;
                     ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).spr_u21A1_ = recoveredValue141;
                     recoveredValue157 = (int)(recoveredValue133);
            recoveredValue158 = (com.spire.presentation.TriState)(recoveredValue138);
                     break joinrecoveredValue140;
                  } else {
                     int recoveredValue143 = recoveredValue133 + (2);
                     int recoveredValue144 = (recoveredValue98 + recoveredValue133);
                     short recoveredValue145 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue144));
                     short recoveredValue146 = recoveredValue145;
                     com.spire.presentation.TriState recoveredValue147 = com.spire.presentation.packages.sprxbca.spr_u2555__u3028_((int)(recoveredValue136), (int)(recoveredValue146), (int)(4));
                     ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).spr_u21A1_ = recoveredValue147;
                     int recoveredValue148 = (recoveredValue146 & 4);
                     joinrecoveredValue149: {
               if (recoveredValue148 == 0) {
                        com.spire.presentation.TriState recoveredValue150 = com.spire.presentation.TriState.FALSE;
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).spr_u21A1_ = recoveredValue150;
                        
                        break joinrecoveredValue149;
                     } else {
                        com.spire.presentation.TriState recoveredValue152 = com.spire.presentation.TriState.TRUE;
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).spr_u21A1_ = recoveredValue152;
                        
                        break joinrecoveredValue149;
                     }
                     }
                     com.spire.presentation.TriState recoveredValue154 = com.spire.presentation.packages.sprxbca.spr_u2555__u3028_((int)(recoveredValue136), (int)(recoveredValue146), (int)(1));
                     com.spire.presentation.TriState recoveredValue155 = recoveredValue154;
                     recoveredValue157 = (int)(recoveredValue143);
            recoveredValue158 = (com.spire.presentation.TriState)(recoveredValue155);
                     break joinrecoveredValue140;
                  }
                  }
                  int recoveredValue159 = (recoveredValue136 & 128);
                  int recoveredValue167;
                  joinrecoveredValue160: {
            if (recoveredValue159 == 0) {
                     recoveredValue167 = (int)(recoveredValue157);
                     break joinrecoveredValue160;
                  } else {
                     int recoveredValue162 = (recoveredValue98 + recoveredValue157);
                     int recoveredValue163 = recoveredValue157 + (2);
                     short recoveredValue164 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue162));
                     char recoveredValue165 = (char)(recoveredValue164);
                     ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).setBulletChar((char)(recoveredValue165));
                     recoveredValue167 = (int)(recoveredValue163);
                     break joinrecoveredValue160;
                  }
                  }
                  com.spire.presentation.TriState recoveredValue168 = com.spire.presentation.TriState.TRUE;
                  joinrecoveredValue169: {
            if (((java.lang.Object)(recoveredValue158)) != ((java.lang.Object)(recoveredValue168))) {
                     com.spire.presentation.TriState recoveredValue170 = com.spire.presentation.TriState.FALSE;
                     joinrecoveredValue171: {
               if (((java.lang.Object)(recoveredValue158)) != ((java.lang.Object)(recoveredValue170))) {
                        
                        break joinrecoveredValue171;
                     } else {
                        com.spire.presentation.TextBulletType recoveredValue173 = com.spire.presentation.TextBulletType.NONE;
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).spr_u00A9_ = recoveredValue173;
                        
                        break joinrecoveredValue171;
                     }
                     }
                     
                     break joinrecoveredValue169;
                  } else {
                     com.spire.presentation.TextBulletType recoveredValue176 = com.spire.presentation.TextBulletType.SYMBOL;
                     ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).spr_u00A9_ = recoveredValue176;
                     
                     break joinrecoveredValue169;
                  }
                  }
                  int recoveredValue178 = (recoveredValue136 & 16);
                  int recoveredValue192;
                  joinrecoveredValue179: {
            if (recoveredValue178 == 0) {
                     recoveredValue192 = (int)(recoveredValue167);
                     break joinrecoveredValue179;
                  } else {
                     int recoveredValue181 = (recoveredValue98 + recoveredValue167);
                     short recoveredValue182 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue181));
                     com.spire.presentation.TextFont recoveredValue183 = this.spr_u215A__u3027_((com.spire.presentation.TextFont[])(arg0), (short)(recoveredValue182));
                     ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).setBulletFont((com.spire.presentation.TextFont)(recoveredValue183));
                     com.spire.presentation.TextFont recoveredValue184 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).getBulletFont();
                     joinrecoveredValue185: {
               if (recoveredValue184 == null) {
                        com.spire.presentation.TriState recoveredValue186 = com.spire.presentation.TriState.FALSE;
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).spr_u2328_ = recoveredValue186;
                        
                        break joinrecoveredValue185;
                     } else {
                        com.spire.presentation.TriState recoveredValue188 = com.spire.presentation.TriState.TRUE;
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).spr_u2328_ = recoveredValue188;
                        
                        break joinrecoveredValue185;
                     }
                     }
                     int recoveredValue190 = recoveredValue167 + (2);
                     recoveredValue192 = (int)(recoveredValue190);
                     break joinrecoveredValue179;
                  }
                  }
                  int recoveredValue193 = (recoveredValue136 & 64);
                  int recoveredValue201;
                  joinrecoveredValue194: {
            if (recoveredValue193 == 0) {
                     recoveredValue201 = (int)(recoveredValue192);
                     break joinrecoveredValue194;
                  } else {
                     int recoveredValue196 = (recoveredValue98 + recoveredValue192);
                     int recoveredValue197 = recoveredValue192 + (2);
                     short recoveredValue198 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue196));
                     float recoveredValue199 = (float)(recoveredValue198);
                     ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).setBulletSize((float)(recoveredValue199));
                     recoveredValue201 = (int)(recoveredValue197);
                     break joinrecoveredValue194;
                  }
                  }
                  int recoveredValue202 = (recoveredValue136 & 32);
                  int recoveredValue242;
                  joinrecoveredValue203: {
            if (recoveredValue202 == 0) {
                     recoveredValue242 = (int)(recoveredValue201);
                     break joinrecoveredValue203;
                  } else {
                     int recoveredValue205 = recoveredValue201 + (4);
                     int recoveredValue206 = (recoveredValue98 + recoveredValue201);
                     int recoveredValue207 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue206));
                     int recoveredValue208 = recoveredValue207;
                     long recoveredValue209 = (long)(recoveredValue208);
                     long recoveredValue210 = recoveredValue209;
                     long recoveredValue211 = (recoveredValue209 & 4294967295L);
                     int recoveredValue212 = (recoveredValue211 > 4294967295L ? 1 : recoveredValue211 == 4294967295L ? 0 : -1);
                     if (recoveredValue212 != 0) {
                        long recoveredValue213 = (recoveredValue210 & 4294967295L);
                        long recoveredValue214 = (recoveredValue213 & 4261412864L);
                        int recoveredValue215 = (recoveredValue214 > 4261412864L ? 1 : recoveredValue214 == 4261412864L ? 0 : -1);
                        if (recoveredValue215 != 0) {
                           long recoveredValue216 = (recoveredValue210 & 4294967295L);
                           long recoveredValue217 = (recoveredValue216 >> 24);
                           int recoveredValue218 = (int)(recoveredValue217);
                           byte recoveredValue219 = (byte)(recoveredValue218);
                           byte recoveredValue220 = recoveredValue219;
                           com.spire.presentation.drawing.ColorFormat recoveredValue221 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).getBulletColor();
                           int recoveredValue222 = (recoveredValue220 & 255);
                           int recoveredValue223 = (recoveredValue222 & 8);
                           int recoveredValue231;
                           joinrecoveredValue224: {
                     if (recoveredValue223 == 0) {
                              int recoveredValue225 = (recoveredValue220 & 255);
                              recoveredValue231 = (int)(recoveredValue225);
                              break joinrecoveredValue224;
                           } else {
                              long recoveredValue227 = (recoveredValue210 & 4294967295L);
                              long recoveredValue228 = (recoveredValue227 & 65535L);
                              int recoveredValue229 = (int)(recoveredValue228);
                              recoveredValue231 = (int)(recoveredValue229);
                              break joinrecoveredValue224;
                           }
                           }
                           com.spire.presentation.drawing.SchemeColor recoveredValue232 = com.spire.presentation.packages.spronca.spr_u25A5__u2156_((int)(recoveredValue231));
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue221)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue232));
                           recoveredValue242 = (int)(recoveredValue205);
                           break joinrecoveredValue203;
                        } else {
                           long recoveredValue234 = (recoveredValue210 & 16777215L);
                           long recoveredValue235 = recoveredValue234;
                           com.spire.presentation.drawing.ColorFormat recoveredValue236 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).getBulletColor();
                           com.spire.presentation.packages.sprmqja recoveredValue237 = com.spire.presentation.packages.spraqaa.spr_u252D__u25A5_((long)(recoveredValue235));
                           ((com.spire.presentation.drawing.ColorFormat)(recoveredValue236)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue237));
                           recoveredValue242 = (int)(recoveredValue205);
                           break joinrecoveredValue203;
                        }
                     } else {
                        com.spire.presentation.drawing.ColorFormat recoveredValue239 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).getBulletColor();
                        com.spire.presentation.packages.sprgfr recoveredValue240 = com.spire.presentation.packages.sprgfr.spr_u2018_;
                        ((com.spire.presentation.drawing.ColorFormat)(recoveredValue239)).spr_u2522__u2557_((com.spire.presentation.packages.sprgfr)(recoveredValue240));
                        recoveredValue242 = (int)(recoveredValue205);
                        break joinrecoveredValue203;
                     }
                  }
                  }
                  int recoveredValue243 = (recoveredValue136 & 3840);
                  int recoveredValue256;
                  joinrecoveredValue244: {
            if (recoveredValue243 == 0) {
                     recoveredValue256 = (int)(recoveredValue242);
                     break joinrecoveredValue244;
                  } else {
                     int recoveredValue246 = (recoveredValue136 & 2048);
                     if (recoveredValue246 == 0) {
                        recoveredValue256 = (int)(recoveredValue242);
                        break joinrecoveredValue244;
                     } else {
                        int recoveredValue248 = recoveredValue242 + (2);
                        int recoveredValue249 = (recoveredValue98 + recoveredValue242);
                        short recoveredValue250 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue249));
                        short recoveredValue251 = recoveredValue250;
                        int recoveredValue252 = (recoveredValue251 & 3);
                        long recoveredValue253 = (long)(recoveredValue252);
                        com.spire.presentation.TextAlignmentType recoveredValue254 = com.spire.presentation.TextAlignmentType.getTextAlignmentTypeFromValue((long)(recoveredValue253));
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).setAlignment((com.spire.presentation.TextAlignmentType)(recoveredValue254));
                        recoveredValue256 = (int)(recoveredValue248);
                        break joinrecoveredValue244;
                     }
                  }
                  }
                  int recoveredValue257 = (recoveredValue136 & 4096);
                  int recoveredValue274;
                  joinrecoveredValue258: {
            if (recoveredValue257 == 0) {
                     recoveredValue274 = (int)(recoveredValue256);
                     break joinrecoveredValue258;
                  } else {
                     int recoveredValue260 = (recoveredValue98 + recoveredValue256);
                     short recoveredValue261 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue260));
                     float recoveredValue262 = (float)(recoveredValue261);
                     ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).setLineSpacing((float)(recoveredValue262));
                     float recoveredValue263 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).getLineSpacing();
                     int recoveredValue264 = (recoveredValue263 < 0.0F ? -1 : recoveredValue263 == 0.0F ? 0 : 1);
                     joinrecoveredValue265: {
               if (recoveredValue264 >= 0) {
                        
                        break joinrecoveredValue265;
                     } else {
                        float recoveredValue267 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).getLineSpacing();
                        double recoveredValue268 = (double)(recoveredValue267);
                        double recoveredValue269 = com.spire.presentation.packages.sprtxaa.spr_u3020__u25A5_((double)(recoveredValue268));
                        float recoveredValue270 = (float)(recoveredValue269);
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).setLineSpacing((float)(recoveredValue270));
                        
                        break joinrecoveredValue265;
                     }
                     }
                     int recoveredValue272 = recoveredValue256 + (2);
                     recoveredValue274 = (int)(recoveredValue272);
                     break joinrecoveredValue258;
                  }
                  }
                  int recoveredValue275 = (recoveredValue136 & 8192);
                  int recoveredValue292;
                  joinrecoveredValue276: {
            if (recoveredValue275 == 0) {
                     recoveredValue292 = (int)(recoveredValue274);
                     break joinrecoveredValue276;
                  } else {
                     int recoveredValue278 = (recoveredValue98 + recoveredValue274);
                     short recoveredValue279 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue278));
                     float recoveredValue280 = (float)(recoveredValue279);
                     ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).setSpaceBefore((float)(recoveredValue280));
                     float recoveredValue281 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).getSpaceBefore();
                     int recoveredValue282 = (recoveredValue281 < 0.0F ? -1 : recoveredValue281 == 0.0F ? 0 : 1);
                     joinrecoveredValue283: {
               if (recoveredValue282 >= 0) {
                        
                        break joinrecoveredValue283;
                     } else {
                        float recoveredValue285 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).getSpaceBefore();
                        double recoveredValue286 = (double)(recoveredValue285);
                        double recoveredValue287 = com.spire.presentation.packages.sprtxaa.spr_u3020__u25A5_((double)(recoveredValue286));
                        float recoveredValue288 = (float)(recoveredValue287);
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).setSpaceBefore((float)(recoveredValue288));
                        
                        break joinrecoveredValue283;
                     }
                     }
                     int recoveredValue290 = recoveredValue274 + (2);
                     recoveredValue292 = (int)(recoveredValue290);
                     break joinrecoveredValue276;
                  }
                  }
                  int recoveredValue293 = (recoveredValue136 & 16384);
                  int recoveredValue310;
                  joinrecoveredValue294: {
            if (recoveredValue293 == 0) {
                     recoveredValue310 = (int)(recoveredValue292);
                     break joinrecoveredValue294;
                  } else {
                     int recoveredValue296 = (recoveredValue98 + recoveredValue292);
                     short recoveredValue297 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue296));
                     float recoveredValue298 = (float)(recoveredValue297);
                     ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).setSpaceAfter((float)(recoveredValue298));
                     float recoveredValue299 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).getSpaceAfter();
                     int recoveredValue300 = (recoveredValue299 < 0.0F ? -1 : recoveredValue299 == 0.0F ? 0 : 1);
                     joinrecoveredValue301: {
               if (recoveredValue300 >= 0) {
                        
                        break joinrecoveredValue301;
                     } else {
                        float recoveredValue303 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).getSpaceAfter();
                        double recoveredValue304 = (double)(recoveredValue303);
                        double recoveredValue305 = com.spire.presentation.packages.sprtxaa.spr_u3020__u25A5_((double)(recoveredValue304));
                        float recoveredValue306 = (float)(recoveredValue305);
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).setSpaceAfter((float)(recoveredValue306));
                        
                        break joinrecoveredValue301;
                     }
                     }
                     int recoveredValue308 = recoveredValue292 + (2);
                     recoveredValue310 = (int)(recoveredValue308);
                     break joinrecoveredValue294;
                  }
                  }
                  boolean recoveredValue311 = com.spire.presentation.packages.spruwca.spr_u00AE_;
                  int recoveredValue333;
                  joinrecoveredValue312: {
            if ((recoveredValue311 ? 1 : 0) != 0) {
                     int recoveredValue313 = (recoveredValue136 & 256);
                     if (recoveredValue313 == 0) {
                        recoveredValue333 = (int)(recoveredValue310);
                        break joinrecoveredValue312;
                     } else {
                        int recoveredValue315 = recoveredValue310 + (2);
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).setLeftMargin((float)(0.0F));
                        recoveredValue333 = (int)(recoveredValue315);
                        break joinrecoveredValue312;
                     }
                  } else {
                     boolean recoveredValue317 = com.spire.presentation.packages.spruwca.spr_u233B_;
                     if ((recoveredValue317 ? 1 : 0) == 0) {
                        int recoveredValue318 = (recoveredValue136 & 256);
                        int recoveredValue327;
                        joinrecoveredValue319: {
                  if (recoveredValue318 == 0) {
                           recoveredValue327 = (int)(recoveredValue310);
                           break joinrecoveredValue319;
                        } else {
                           int recoveredValue321 = (recoveredValue98 + recoveredValue310);
                           short recoveredValue322 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue321));
                           float recoveredValue323 = (float)(recoveredValue322);
                           int recoveredValue324 = recoveredValue310 + (2);
                           float recoveredValue325 = (recoveredValue323 / 8.0F);
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).setLeftMargin((float)(recoveredValue325));
                           recoveredValue327 = (int)(recoveredValue324);
                           break joinrecoveredValue319;
                        }
                        }
                        recoveredValue333 = (int)(recoveredValue327);
                        break joinrecoveredValue312;
                     } else {
                        int recoveredValue329 = (recoveredValue136 & 256);
                        if (recoveredValue329 == 0) {
                           recoveredValue333 = (int)(recoveredValue310);
                           break joinrecoveredValue312;
                        } else {
                           int recoveredValue331 = recoveredValue310 + (2);
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).setLeftMargin((float)(0.0F));
                           recoveredValue333 = (int)(recoveredValue331);
                           break joinrecoveredValue312;
                        }
                     }
                  }
                  }
                  int recoveredValue334 = (recoveredValue136 & 1024);
                  int recoveredValue345;
                  joinrecoveredValue335: {
            if (recoveredValue334 == 0) {
                     recoveredValue345 = (int)(recoveredValue333);
                     break joinrecoveredValue335;
                  } else {
                     int recoveredValue337 = (recoveredValue98 + recoveredValue333);
                     short recoveredValue338 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue337));
                     float recoveredValue339 = (float)(recoveredValue338);
                     float recoveredValue340 = (recoveredValue339 / 8.0F);
                     int recoveredValue341 = recoveredValue333 + (2);
                     float recoveredValue342 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).getLeftMargin();
                     float recoveredValue343 = (recoveredValue340 - recoveredValue342);
                     ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).setIndent((float)(recoveredValue343));
                     recoveredValue345 = (int)(recoveredValue341);
                     break joinrecoveredValue335;
                  }
                  }
                  int recoveredValue346 = (recoveredValue136 & 1048576);
                  int recoveredValue354;
                  joinrecoveredValue347: {
            if (recoveredValue346 == 0) {
                     recoveredValue354 = (int)(recoveredValue345);
                     break joinrecoveredValue347;
                  } else {
                     int recoveredValue349 = (recoveredValue98 + recoveredValue345);
                     int recoveredValue350 = recoveredValue345 + (2);
                     short recoveredValue351 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue349));
                     float recoveredValue352 = (float)(recoveredValue351);
                     ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).setDefaultTabSize((float)(recoveredValue352));
                     recoveredValue354 = (int)(recoveredValue350);
                     break joinrecoveredValue347;
                  }
                  }
                  int recoveredValue355 = (recoveredValue136 & 32768);
                  int recoveredValue360;
                  joinrecoveredValue356: {
            if (recoveredValue355 == 0) {
                     recoveredValue360 = (int)(recoveredValue354);
                     break joinrecoveredValue356;
                  } else {
                     int recoveredValue358 = recoveredValue354 + (2);
                     recoveredValue360 = (int)(recoveredValue358);
                     break joinrecoveredValue356;
                  }
                  }
                  int recoveredValue361 = (recoveredValue136 & 65536);
                  int recoveredValue366;
                  joinrecoveredValue362: {
            if (recoveredValue361 == 0) {
                     recoveredValue366 = (int)(recoveredValue360);
                     break joinrecoveredValue362;
                  } else {
                     int recoveredValue364 = recoveredValue360 + (2);
                     recoveredValue366 = (int)(recoveredValue364);
                     break joinrecoveredValue362;
                  }
                  }
                  int recoveredValue367 = (recoveredValue136 & 917504);
                  int recoveredValue408;
                  joinrecoveredValue368: {
            if (recoveredValue367 == 0) {
                     recoveredValue408 = (int)(recoveredValue366);
                     break joinrecoveredValue368;
                  } else {
                     int recoveredValue370 = recoveredValue366 + (2);
                     int recoveredValue371 = (recoveredValue98 + recoveredValue366);
                     short recoveredValue372 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue371));
                     short recoveredValue373 = recoveredValue372;
                     int recoveredValue374 = (recoveredValue136 & 131072);
                     joinrecoveredValue375: {
               if (recoveredValue374 == 0) {
                        
                        break joinrecoveredValue375;
                     } else {
                        int recoveredValue377 = (recoveredValue373 & 1);
                        com.spire.presentation.TriState recoveredValue383;
                        joinrecoveredValue378: {
                  if (recoveredValue377 != 1) {
                           com.spire.presentation.TriState recoveredValue379 = com.spire.presentation.TriState.FALSE;
                           recoveredValue383 = (com.spire.presentation.TriState)(recoveredValue379);
                           break joinrecoveredValue378;
                        } else {
                           com.spire.presentation.TriState recoveredValue381 = com.spire.presentation.TriState.TRUE;
                           recoveredValue383 = (com.spire.presentation.TriState)(recoveredValue381);
                           break joinrecoveredValue378;
                        }
                        }
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).spr_u21C6_ = recoveredValue383;
                        
                        break joinrecoveredValue375;
                     }
                     }
                     int recoveredValue385 = (recoveredValue136 & 262144);
                     joinrecoveredValue386: {
               if (recoveredValue385 == 0) {
                        
                        break joinrecoveredValue386;
                     } else {
                        int recoveredValue388 = (recoveredValue373 >> 1);
                        int recoveredValue389 = (recoveredValue388 & 1);
                        com.spire.presentation.TriState recoveredValue395;
                        joinrecoveredValue390: {
                  if (recoveredValue389 != 1) {
                           com.spire.presentation.TriState recoveredValue391 = com.spire.presentation.TriState.FALSE;
                           recoveredValue395 = (com.spire.presentation.TriState)(recoveredValue391);
                           break joinrecoveredValue390;
                        } else {
                           com.spire.presentation.TriState recoveredValue393 = com.spire.presentation.TriState.TRUE;
                           recoveredValue395 = (com.spire.presentation.TriState)(recoveredValue393);
                           break joinrecoveredValue390;
                        }
                        }
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).spr_u21C6_ = recoveredValue395;
                        
                        break joinrecoveredValue386;
                     }
                     }
                     int recoveredValue397 = (recoveredValue136 & 524288);
                     if (recoveredValue397 == 0) {
                        recoveredValue408 = (int)(recoveredValue370);
                        break joinrecoveredValue368;
                     } else {
                        int recoveredValue399 = (recoveredValue373 >> 2);
                        int recoveredValue400 = (recoveredValue399 & 1);
                        com.spire.presentation.TriState recoveredValue406;
                        joinrecoveredValue401: {
                  if (recoveredValue400 != 1) {
                           com.spire.presentation.TriState recoveredValue402 = com.spire.presentation.TriState.FALSE;
                           recoveredValue406 = (com.spire.presentation.TriState)(recoveredValue402);
                           break joinrecoveredValue401;
                        } else {
                           com.spire.presentation.TriState recoveredValue404 = com.spire.presentation.TriState.TRUE;
                           recoveredValue406 = (com.spire.presentation.TriState)(recoveredValue404);
                           break joinrecoveredValue401;
                        }
                        }
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue122)).spr_u21C6_ = recoveredValue406;
                        recoveredValue408 = (int)(recoveredValue370);
                        break joinrecoveredValue368;
                     }
                  }
                  }
                  int recoveredValue409 = (recoveredValue136 & 2097152);
                  int recoveredValue414;
                  joinrecoveredValue410: {
            if (recoveredValue409 == 0) {
                     recoveredValue414 = (int)(recoveredValue408);
                     break joinrecoveredValue410;
                  } else {
                     int recoveredValue412 = recoveredValue408 + (2);
                     recoveredValue414 = (int)(recoveredValue412);
                     break joinrecoveredValue410;
                  }
                  }
                  int recoveredValue415 = (recoveredValue132 + 1);
                  java.lang.Integer recoveredValue416 = java.lang.Integer.valueOf((int)(recoveredValue415));
                  int recoveredValue417 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue111), (java.lang.Object)(recoveredValue416));
                  int recoveredValue418 = (recoveredValue131 + 1);
                  int recoveredValue419 = (recoveredValue114 + recoveredValue418);
                  int recoveredValue420 = recoveredValue419;
                  int recoveredValue421 = (int)(recoveredValue414);
                  int recoveredValue422 = (int)(recoveredValue420);
                  int recoveredValue423 = (int)(recoveredValue420);
                  recoveredValue113 = recoveredValue421;
                  recoveredValue114 = recoveredValue422;
                  recoveredValue115 = recoveredValue423;
                  continue looprecoveredValue116;
               }
            }
            }
            int recoveredValue426 = 0;
            int recoveredValue427 = 0;
            com.spire.presentation.packages.sprwvn recoveredValue429 = new com.spire.presentation.packages.sprwvn();
            com.spire.presentation.packages.sprwvn recoveredValue430 = recoveredValue429;
            com.spire.presentation.packages.sprwvn recoveredValue432 = new com.spire.presentation.packages.sprwvn();
            com.spire.presentation.packages.sprwvn recoveredValue433 = recoveredValue432;
            com.spire.presentation.packages.sprwvn recoveredValue435 = new com.spire.presentation.packages.sprwvn();
            com.spire.presentation.packages.sprwvn recoveredValue436 = recoveredValue435;
            int recoveredValue438 = (int)(recoveredValue424);
            int recoveredValue439 = (int)(recoveredValue426);
            int recoveredValue440 = (int)(recoveredValue102);
            int recoveredValue441 = (int)(recoveredValue427);
            int recoveredValue1413;
            int recoveredValue1414;
            int recoveredValue1415;
            int recoveredValue1416;
            int recoveredValue1417;
            int recoveredValue1418;
            com.spire.presentation.PortionEx recoveredValue1419;
            com.spire.presentation.PortionFormatEx recoveredValue1420;
            int recoveredValue1421;
            int recoveredValue1422;
            int recoveredValue1423;
            int recoveredValue1424;
            short[] recoveredValue1425;
            loopExitrecoveredValue437: {
      looprecoveredValue442: while (true) {
               com.spire.presentation.PortionEx recoveredValue444 = new com.spire.presentation.PortionEx();
               com.spire.presentation.PortionEx recoveredValue445 = recoveredValue444;
               com.spire.presentation.PortionFormatEx recoveredValue446 = ((com.spire.presentation.PortionEx)(recoveredValue444)).getFormat();
               com.spire.presentation.PortionFormatEx recoveredValue447 = recoveredValue446;
               int recoveredValue448 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue430), (java.lang.Object)(recoveredValue445));
               int recoveredValue449 = recoveredValue438 + (4);
               int recoveredValue450 = (recoveredValue98 + recoveredValue438);
               int recoveredValue451 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue450));
               int recoveredValue452 = recoveredValue451;
               int recoveredValue458;
               int recoveredValue459;
               joinrecoveredValue453: {
         if (recoveredValue441 == 0) {
                  recoveredValue458 = (int)(recoveredValue452);
         recoveredValue459 = (int)(recoveredValue441);
                  break joinrecoveredValue453;
               } else {
                  int recoveredValue455 = 0;
                  int recoveredValue456 = recoveredValue452 + (-1);
                  recoveredValue458 = (int)(recoveredValue456);
         recoveredValue459 = (int)(recoveredValue455);
                  break joinrecoveredValue453;
               }
               }
               int recoveredValue460 = (recoveredValue439 + recoveredValue458);
               int recoveredValue461 = (recoveredValue105 - recoveredValue460);
               int recoveredValue467;
               joinrecoveredValue462: {
         if (recoveredValue461 >= 0) {
                  recoveredValue467 = (int)(recoveredValue458);
                  break joinrecoveredValue462;
               } else {
                  int recoveredValue464 = (recoveredValue105 - recoveredValue439);
                  int recoveredValue465 = recoveredValue464;
                  recoveredValue467 = (int)(recoveredValue465);
                  break joinrecoveredValue462;
               }
               }
               int recoveredValue468 = recoveredValue467;
               java.lang.Integer recoveredValue469 = java.lang.Integer.valueOf((int)(recoveredValue468));
               int recoveredValue470 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue433), (java.lang.Object)(recoveredValue469));
               int recoveredValue471 = (recoveredValue98 + recoveredValue449);
               int recoveredValue472 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue471));
               int recoveredValue473 = recoveredValue449 + (4);
               int recoveredValue474 = recoveredValue472;
               int recoveredValue475 = 0;
               int recoveredValue476 = 0;
               int recoveredValue477 = 0;
               int recoveredValue478 = (recoveredValue474 & 65535);
               if (recoveredValue478 == 0) {
                  java.lang.Integer recoveredValue479 = java.lang.Integer.valueOf((int)(recoveredValue475));
                  int recoveredValue480 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue436), (java.lang.Object)(recoveredValue479));
                  short[] recoveredValue481 = new short[16];
                  recoveredValue481[0] = (short)(16);
                  recoveredValue481[1] = (short)(21);
                  recoveredValue481[2] = (short)(22);
                  recoveredValue481[3] = (short)(23);
                  recoveredValue481[4] = (short)(17);
                  recoveredValue481[5] = (short)(18);
                  recoveredValue481[6] = (short)(19);
                  recoveredValue481[7] = (short)(20);
                  recoveredValue481[8] = (short)(24);
                  recoveredValue481[9] = (short)(25);
                  recoveredValue481[10] = (short)(26);
                  recoveredValue481[11] = (short)(27);
                  recoveredValue481[12] = (short)(28);
                  recoveredValue481[13] = (short)(29);
                  recoveredValue481[14] = (short)(30);
                  recoveredValue481[15] = (short)(31);
                  short[] recoveredValue482 = recoveredValue481;
                  int recoveredValue483 = 0;
                  int recoveredValue485 = (int)(recoveredValue473);
                  int recoveredValue486 = (int)(recoveredValue483);
                  int recoveredValue487 = (int)(recoveredValue483);
                  int recoveredValue622;
                  int recoveredValue623;
                  loopExitrecoveredValue484: {
            looprecoveredValue488: while (true) {
                     if (recoveredValue487 >= 16) {
                        recoveredValue622 = (int)(recoveredValue485);
            recoveredValue623 = (int)(recoveredValue486);
                        break loopExitrecoveredValue484;
                     } else {
                        short recoveredValue490 = recoveredValue482[recoveredValue486];
                        short recoveredValue491 = recoveredValue490;
                        int recoveredValue492 = (1 << recoveredValue491);
                        int recoveredValue493 = (recoveredValue474 & recoveredValue492);
                        if (recoveredValue493 == 0) {
                           int recoveredValue494 = (recoveredValue486 + 1);
                           short recoveredValue495 = (short)(recoveredValue494);
                           short recoveredValue496 = recoveredValue495;
                           int recoveredValue497 = (int)(recoveredValue485);
                           int recoveredValue498 = (int)(recoveredValue496);
                           int recoveredValue499 = (int)(recoveredValue495);
                           recoveredValue485 = recoveredValue497;
                           recoveredValue486 = recoveredValue498;
                           recoveredValue487 = recoveredValue499;
                           continue looprecoveredValue488;
                        } else {
                           switch ((int)(recoveredValue491)) {
                              case 16: {
                              int recoveredValue500 = (int)(recoveredValue485);
                              com.spire.presentation.PortionFormatEx recoveredValue501 = (com.spire.presentation.PortionFormatEx)(recoveredValue447);
                              looprecoveredValue502: while (true) {
                                 if (0 != 0) {
                                    int recoveredValue503 = (int)(recoveredValue500);
                                    com.spire.presentation.PortionFormatEx recoveredValue504 = (com.spire.presentation.PortionFormatEx)(recoveredValue501);
                                    recoveredValue500 = recoveredValue503;
                                    recoveredValue501 = recoveredValue504;
                                    continue looprecoveredValue502;
                                 } else {
                                    int recoveredValue505 = (recoveredValue98 + recoveredValue500);
                                    int recoveredValue506 = recoveredValue500 + (2);
                                    short recoveredValue507 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue505));
                                    com.spire.presentation.TextFont recoveredValue508 = this.spr_u215A__u3027_((com.spire.presentation.TextFont[])(arg0), (short)(recoveredValue507));
                                    ((com.spire.presentation.PortionFormatEx)(recoveredValue501)).setLatinFont((com.spire.presentation.TextFont)(recoveredValue508));
                                    int recoveredValue509 = (recoveredValue486 + 1);
                                    short recoveredValue510 = (short)(recoveredValue509);
                                    short recoveredValue511 = recoveredValue510;
                                    int recoveredValue512 = (int)(recoveredValue506);
                                    int recoveredValue513 = (int)(recoveredValue511);
                                    int recoveredValue514 = (int)(recoveredValue510);
                                    recoveredValue485 = recoveredValue512;
                                    recoveredValue486 = recoveredValue513;
                                    recoveredValue487 = recoveredValue514;
                                    continue looprecoveredValue488;
                                 }
                              }
                              }
                              case 17: {
                              int recoveredValue515 = (recoveredValue98 + recoveredValue485);
                              int recoveredValue516 = recoveredValue485 + (2);
                              short recoveredValue517 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue515));
                              float recoveredValue518 = (float)(recoveredValue517);
                              ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setFontHeight((float)(recoveredValue518));
                              int recoveredValue519 = (recoveredValue486 + 1);
                              short recoveredValue520 = (short)(recoveredValue519);
                              short recoveredValue521 = recoveredValue520;
                              int recoveredValue522 = (int)(recoveredValue516);
                              int recoveredValue523 = (int)(recoveredValue521);
                              int recoveredValue524 = (int)(recoveredValue520);
                              recoveredValue485 = recoveredValue522;
                              recoveredValue486 = recoveredValue523;
                              recoveredValue487 = recoveredValue524;
                              continue looprecoveredValue488;
                              }
                              case 18: {
                              int recoveredValue525 = recoveredValue485 + (4);
                              int recoveredValue526 = (recoveredValue98 + recoveredValue485);
                              int recoveredValue527 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue526));
                              int recoveredValue528 = recoveredValue527;
                              long recoveredValue529 = (long)(recoveredValue528);
                              long recoveredValue530 = recoveredValue529;
                              long recoveredValue531 = (recoveredValue529 & 4294967295L);
                              int recoveredValue532 = (recoveredValue531 > 4294967295L ? 1 : recoveredValue531 == 4294967295L ? 0 : -1);
                              joinrecoveredValue533: {
                        if (recoveredValue532 != 0) {
                                 long recoveredValue534 = (recoveredValue530 & 4294967295L);
                                 long recoveredValue535 = (recoveredValue534 & 4261412864L);
                                 int recoveredValue536 = (recoveredValue535 > 4261412864L ? 1 : recoveredValue535 == 4261412864L ? 0 : -1);
                                 if (recoveredValue536 != 0) {
                                    long recoveredValue537 = (recoveredValue530 & 4294967295L);
                                    long recoveredValue538 = (recoveredValue537 >> 24);
                                    int recoveredValue539 = (int)(recoveredValue538);
                                    byte recoveredValue540 = (byte)(recoveredValue539);
                                    byte recoveredValue541 = recoveredValue540;
                                    com.spire.presentation.drawing.FillFormat recoveredValue542 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                    com.spire.presentation.drawing.FillFormatType recoveredValue543 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                    ((com.spire.presentation.drawing.FillFormat)(recoveredValue542)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue543));
                                    com.spire.presentation.drawing.FillFormat recoveredValue544 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                    com.spire.presentation.drawing.ColorFormat recoveredValue545 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue544)).getSolidColor();
                                    int recoveredValue546 = (recoveredValue541 & 255);
                                    int recoveredValue547 = (recoveredValue546 & 8);
                                    int recoveredValue555;
                                    joinrecoveredValue548: {
                              if (recoveredValue547 == 0) {
                                       int recoveredValue549 = (recoveredValue541 & 255);
                                       recoveredValue555 = (int)(recoveredValue549);
                                       break joinrecoveredValue548;
                                    } else {
                                       long recoveredValue551 = (recoveredValue530 & 4294967295L);
                                       long recoveredValue552 = (recoveredValue551 & 65535L);
                                       int recoveredValue553 = (int)(recoveredValue552);
                                       recoveredValue555 = (int)(recoveredValue553);
                                       break joinrecoveredValue548;
                                    }
                                    }
                                    com.spire.presentation.drawing.SchemeColor recoveredValue556 = com.spire.presentation.packages.spronca.spr_u25A5__u2156_((int)(recoveredValue555));
                                    ((com.spire.presentation.drawing.ColorFormat)(recoveredValue545)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue556));
                                    
                                    break joinrecoveredValue533;
                                 } else {
                                    long recoveredValue558 = (recoveredValue530 & 16777215L);
                                    long recoveredValue559 = recoveredValue558;
                                    com.spire.presentation.drawing.FillFormat recoveredValue560 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                    com.spire.presentation.drawing.FillFormatType recoveredValue561 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                    ((com.spire.presentation.drawing.FillFormat)(recoveredValue560)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue561));
                                    com.spire.presentation.drawing.FillFormat recoveredValue562 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                    com.spire.presentation.drawing.ColorFormat recoveredValue563 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue562)).getSolidColor();
                                    com.spire.presentation.packages.sprmqja recoveredValue564 = com.spire.presentation.packages.spraqaa.spr_u252D__u25A5_((long)(recoveredValue559));
                                    ((com.spire.presentation.drawing.ColorFormat)(recoveredValue563)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue564));
                                    
                                    break joinrecoveredValue533;
                                 }
                              } else {
                                 com.spire.presentation.drawing.FillFormat recoveredValue566 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                 com.spire.presentation.drawing.FillFormatType recoveredValue567 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                 ((com.spire.presentation.drawing.FillFormat)(recoveredValue566)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue567));
                                 com.spire.presentation.drawing.FillFormat recoveredValue568 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                 com.spire.presentation.drawing.ColorFormat recoveredValue569 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue568)).getSolidColor();
                                 com.spire.presentation.drawing.SchemeColor recoveredValue570 = com.spire.presentation.packages.spronca.spr_u25A5__u2156_((int)(3));
                                 ((com.spire.presentation.drawing.ColorFormat)(recoveredValue569)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue570));
                                 
                                 break joinrecoveredValue533;
                              }
                              }
                              int recoveredValue572 = (recoveredValue486 + 1);
                              short recoveredValue573 = (short)(recoveredValue572);
                              short recoveredValue574 = recoveredValue573;
                              int recoveredValue575 = (int)(recoveredValue525);
                              int recoveredValue576 = (int)(recoveredValue574);
                              int recoveredValue577 = (int)(recoveredValue573);
                              recoveredValue485 = recoveredValue575;
                              recoveredValue486 = recoveredValue576;
                              recoveredValue487 = recoveredValue577;
                              continue looprecoveredValue488;
                              }
                              case 19: {
                              int recoveredValue578 = (recoveredValue98 + recoveredValue485);
                              int recoveredValue579 = recoveredValue485 + (2);
                              short recoveredValue580 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue578));
                              float recoveredValue581 = (float)(recoveredValue580);
                              ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setScriptDistance((float)(recoveredValue581));
                              int recoveredValue582 = (recoveredValue486 + 1);
                              short recoveredValue583 = (short)(recoveredValue582);
                              short recoveredValue584 = recoveredValue583;
                              int recoveredValue585 = (int)(recoveredValue579);
                              int recoveredValue586 = (int)(recoveredValue584);
                              int recoveredValue587 = (int)(recoveredValue583);
                              recoveredValue485 = recoveredValue585;
                              recoveredValue486 = recoveredValue586;
                              recoveredValue487 = recoveredValue587;
                              continue looprecoveredValue488;
                              }
                              case 20: default: {
                              int recoveredValue588 = recoveredValue485 + (2);
                              int recoveredValue589 = (recoveredValue486 + 1);
                              short recoveredValue590 = (short)(recoveredValue589);
                              short recoveredValue591 = recoveredValue590;
                              int recoveredValue592 = (int)(recoveredValue588);
                              int recoveredValue593 = (int)(recoveredValue591);
                              int recoveredValue594 = (int)(recoveredValue590);
                              recoveredValue485 = recoveredValue592;
                              recoveredValue486 = recoveredValue593;
                              recoveredValue487 = recoveredValue594;
                              continue looprecoveredValue488;
                              }
                              case 21: {
                              int recoveredValue595 = (recoveredValue98 + recoveredValue485);
                              int recoveredValue596 = recoveredValue485 + (2);
                              short recoveredValue597 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue595));
                              com.spire.presentation.TextFont recoveredValue598 = this.spr_u215A__u3027_((com.spire.presentation.TextFont[])(arg0), (short)(recoveredValue597));
                              ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setEastAsianFont((com.spire.presentation.TextFont)(recoveredValue598));
                              int recoveredValue599 = (recoveredValue486 + 1);
                              short recoveredValue600 = (short)(recoveredValue599);
                              short recoveredValue601 = recoveredValue600;
                              int recoveredValue602 = (int)(recoveredValue596);
                              int recoveredValue603 = (int)(recoveredValue601);
                              int recoveredValue604 = (int)(recoveredValue600);
                              recoveredValue485 = recoveredValue602;
                              recoveredValue486 = recoveredValue603;
                              recoveredValue487 = recoveredValue604;
                              continue looprecoveredValue488;
                              }
                              case 22: {
                              int recoveredValue605 = recoveredValue485 + (2);
                              int recoveredValue606 = (recoveredValue486 + 1);
                              short recoveredValue607 = (short)(recoveredValue606);
                              short recoveredValue608 = recoveredValue607;
                              int recoveredValue609 = (int)(recoveredValue605);
                              int recoveredValue610 = (int)(recoveredValue608);
                              int recoveredValue611 = (int)(recoveredValue607);
                              recoveredValue485 = recoveredValue609;
                              recoveredValue486 = recoveredValue610;
                              recoveredValue487 = recoveredValue611;
                              continue looprecoveredValue488;
                              }
                              case 23: {
                              int recoveredValue612 = (recoveredValue98 + recoveredValue485);
                              int recoveredValue613 = recoveredValue485 + (2);
                              short recoveredValue614 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue612));
                              com.spire.presentation.TextFont recoveredValue615 = this.spr_u215A__u3027_((com.spire.presentation.TextFont[])(arg0), (short)(recoveredValue614));
                              ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setSymbolFont((com.spire.presentation.TextFont)(recoveredValue615));
                              int recoveredValue616 = (recoveredValue486 + 1);
                              short recoveredValue617 = (short)(recoveredValue616);
                              short recoveredValue618 = recoveredValue617;
                              int recoveredValue619 = (int)(recoveredValue613);
                              int recoveredValue620 = (int)(recoveredValue618);
                              int recoveredValue621 = (int)(recoveredValue617);
                              recoveredValue485 = recoveredValue619;
                              recoveredValue486 = recoveredValue620;
                              recoveredValue487 = recoveredValue621;
                              continue looprecoveredValue488;
                              }
                           }
                        }
                     }
                  }
                  }
                  int recoveredValue624 = (recoveredValue439 + recoveredValue467);
                  int recoveredValue625 = recoveredValue624;
                  joinrecoveredValue626: {
            if (recoveredValue476 == 0) {
                     joinrecoveredValue627: {
               if (recoveredValue477 == 0) {
                        
                        break joinrecoveredValue627;
                     } else {
                        
                        break joinrecoveredValue627;
                     }
                     }
                     
                     break joinrecoveredValue626;
                  } else {
                     com.spire.presentation.drawing.OuterShadowEffect recoveredValue632 = new com.spire.presentation.drawing.OuterShadowEffect();
                     com.spire.presentation.drawing.OuterShadowEffect recoveredValue633 = recoveredValue632;
                     ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue633)).setBlurRadius((double)(3.0D));
                     ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue633)).setDistance((double)(3.0D));
                     ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue632)).setDirection((float)(45.0F));
                     com.spire.presentation.RectangleAlignment recoveredValue634 = com.spire.presentation.RectangleAlignment.TOP_LEFT;
                     ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue633)).setRectangleAlign((com.spire.presentation.RectangleAlignment)(recoveredValue634));
                     com.spire.presentation.drawing.ColorFormat recoveredValue635 = ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue632)).getColorFormat();
                     com.spire.presentation.drawing.FillFormat recoveredValue636 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                     com.spire.presentation.drawing.FillFormatType recoveredValue637 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue636)).spr_u00B6_;
                     com.spire.presentation.drawing.FillFormatType recoveredValue638 = com.spire.presentation.drawing.FillFormatType.SOLID;
                     com.spire.presentation.packages.sprmqja recoveredValue652;
                     joinrecoveredValue639: {
               if (((java.lang.Object)(recoveredValue637)) != ((java.lang.Object)(recoveredValue638))) {
                        com.spire.presentation.packages.sprmqja recoveredValue640 = com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_();
                        recoveredValue652 = (com.spire.presentation.packages.sprmqja)(recoveredValue640);
                        break joinrecoveredValue639;
                     } else {
                        com.spire.presentation.drawing.FillFormat recoveredValue642 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                        com.spire.presentation.drawing.ColorFormat recoveredValue643 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue642)).getSolidColor();
                        com.spire.presentation.packages.sprmqja recoveredValue644 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue643)).spr_u2121__u2539_();
                        float recoveredValue645 = ((com.spire.presentation.packages.sprmqja)(recoveredValue644)).spr_u25D1__u2508_();
                        double recoveredValue646 = (double)(recoveredValue645);
                        int recoveredValue647 = (recoveredValue646 > 0.5D ? 1 : recoveredValue646 == 0.5D ? 0 : -1);
                        if (recoveredValue647 <= 0) {
                           com.spire.presentation.packages.sprmqja recoveredValue648 = com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_();
                           recoveredValue652 = (com.spire.presentation.packages.sprmqja)(recoveredValue648);
                           break joinrecoveredValue639;
                        } else {
                           com.spire.presentation.packages.sprmqja recoveredValue650 = com.spire.presentation.packages.sprmqja.spr_u254B__u25A1_();
                           recoveredValue652 = (com.spire.presentation.packages.sprmqja)(recoveredValue650);
                           break joinrecoveredValue639;
                        }
                     }
                     }
                     ((com.spire.presentation.drawing.ColorFormat)(recoveredValue635)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue652));
                     com.spire.presentation.drawing.EffectDag recoveredValue653 = ((com.spire.presentation.PortionEx)(recoveredValue445)).getEffectDag();
                     ((com.spire.presentation.drawing.EffectDag)(recoveredValue653)).setOuterShadowEffect((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue633));
                     
                     break joinrecoveredValue626;
                  }
                  }
                  if (recoveredValue625 < recoveredValue105) {
                     int recoveredValue655 = (int)(recoveredValue622);
                     int recoveredValue656 = (int)(recoveredValue625);
                     int recoveredValue657 = (int)(recoveredValue475);
                     int recoveredValue658 = (int)(recoveredValue459);
                     recoveredValue438 = recoveredValue655;
                     recoveredValue439 = recoveredValue656;
                     recoveredValue440 = recoveredValue657;
                     recoveredValue441 = recoveredValue658;
                     continue looprecoveredValue442;
                  } else {
                     recoveredValue1413 = (int)(recoveredValue622);
      recoveredValue1414 = (int)(recoveredValue467);
      recoveredValue1415 = (int)(recoveredValue625);
      recoveredValue1416 = (int)(recoveredValue475);
      recoveredValue1417 = (int)(recoveredValue623);
      recoveredValue1418 = (int)(recoveredValue459);
      recoveredValue1419 = (com.spire.presentation.PortionEx)(recoveredValue445);
      recoveredValue1420 = (com.spire.presentation.PortionFormatEx)(recoveredValue447);
      recoveredValue1421 = (int)(recoveredValue468);
      recoveredValue1422 = (int)(recoveredValue474);
      recoveredValue1423 = (int)(recoveredValue476);
      recoveredValue1424 = (int)(recoveredValue477);
      recoveredValue1425 = (short[])(recoveredValue482);
                     break loopExitrecoveredValue437;
                  }
               } else {
                  int recoveredValue660 = (recoveredValue98 + recoveredValue473);
                  short recoveredValue661 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue660));
                  int recoveredValue662 = recoveredValue473 + (2);
                  int recoveredValue663 = (recoveredValue661 & 65535);
                  int recoveredValue664 = recoveredValue663;
                  com.spire.presentation.TriState recoveredValue665 = com.spire.presentation.packages.sprxbca.spr_u2555__u3028_((int)(recoveredValue474), (int)(recoveredValue664), (int)(1));
                  ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).isBold((com.spire.presentation.TriState)(recoveredValue665));
                  com.spire.presentation.TriState recoveredValue666 = com.spire.presentation.packages.sprxbca.spr_u2555__u3028_((int)(recoveredValue474), (int)(recoveredValue664), (int)(2));
                  ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).isItalic((com.spire.presentation.TriState)(recoveredValue666));
                  int recoveredValue667 = (recoveredValue474 & 16);
                  int recoveredValue671;
                  joinrecoveredValue668: {
            if (recoveredValue667 == 0) {
                     recoveredValue671 = (int)(0);
                     break joinrecoveredValue668;
                  } else {
                     recoveredValue671 = (int)(1);
                     break joinrecoveredValue668;
                  }
                  }
                  int recoveredValue672 = recoveredValue671;
                  int recoveredValue673 = (recoveredValue474 & 512);
                  int recoveredValue677;
                  joinrecoveredValue674: {
            if (recoveredValue673 == 0) {
                     recoveredValue677 = (int)(0);
                     break joinrecoveredValue674;
                  } else {
                     recoveredValue677 = (int)(1);
                     break joinrecoveredValue674;
                  }
                  }
                  int recoveredValue678 = recoveredValue677;
                  int[] recoveredValue679 = com.spire.presentation.packages.sprlaca.spr_u201D_;
                  com.spire.presentation.TriState recoveredValue680 = com.spire.presentation.packages.sprxbca.spr_u2555__u3028_((int)(recoveredValue474), (int)(recoveredValue664), (int)(4));
                  int recoveredValue681 = ((com.spire.presentation.TriState)(recoveredValue680)).ordinal();
                  int recoveredValue682 = recoveredValue679[recoveredValue681];
                  switch ((int)(recoveredValue682)) {
                     case 1: {
                     com.spire.presentation.PortionFormatEx recoveredValue683 = (com.spire.presentation.PortionFormatEx)(recoveredValue447);
                     looprecoveredValue684: while (true) {
                        if (0 != 0) {
                           com.spire.presentation.PortionFormatEx recoveredValue685 = (com.spire.presentation.PortionFormatEx)(recoveredValue683);
                           recoveredValue683 = recoveredValue685;
                           continue looprecoveredValue684;
                        } else {
                           com.spire.presentation.TextUnderlineType recoveredValue686 = com.spire.presentation.TextUnderlineType.UN_DEFINED;
                           ((com.spire.presentation.PortionFormatEx)(recoveredValue683)).setTextUnderlineType((com.spire.presentation.TextUnderlineType)(recoveredValue686));
                           java.lang.Integer recoveredValue687 = java.lang.Integer.valueOf((int)(recoveredValue664));
                           int recoveredValue688 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue436), (java.lang.Object)(recoveredValue687));
                           short[] recoveredValue689 = new short[16];
                           recoveredValue689[0] = (short)(16);
                           recoveredValue689[1] = (short)(21);
                           recoveredValue689[2] = (short)(22);
                           recoveredValue689[3] = (short)(23);
                           recoveredValue689[4] = (short)(17);
                           recoveredValue689[5] = (short)(18);
                           recoveredValue689[6] = (short)(19);
                           recoveredValue689[7] = (short)(20);
                           recoveredValue689[8] = (short)(24);
                           recoveredValue689[9] = (short)(25);
                           recoveredValue689[10] = (short)(26);
                           recoveredValue689[11] = (short)(27);
                           recoveredValue689[12] = (short)(28);
                           recoveredValue689[13] = (short)(29);
                           recoveredValue689[14] = (short)(30);
                           recoveredValue689[15] = (short)(31);
                           short[] recoveredValue690 = recoveredValue689;
                           int recoveredValue691 = 0;
                           int recoveredValue693 = (int)(recoveredValue662);
                           int recoveredValue694 = (int)(recoveredValue691);
                           int recoveredValue695 = (int)(recoveredValue691);
                           int recoveredValue830;
                           int recoveredValue831;
                           loopExitrecoveredValue692: {
                     looprecoveredValue696: while (true) {
                              if (recoveredValue695 >= 16) {
                                 recoveredValue830 = (int)(recoveredValue693);
                     recoveredValue831 = (int)(recoveredValue694);
                                 break loopExitrecoveredValue692;
                              } else {
                                 short recoveredValue698 = recoveredValue690[recoveredValue694];
                                 short recoveredValue699 = recoveredValue698;
                                 int recoveredValue700 = (1 << recoveredValue699);
                                 int recoveredValue701 = (recoveredValue474 & recoveredValue700);
                                 if (recoveredValue701 == 0) {
                                    int recoveredValue702 = (recoveredValue694 + 1);
                                    short recoveredValue703 = (short)(recoveredValue702);
                                    short recoveredValue704 = recoveredValue703;
                                    int recoveredValue705 = (int)(recoveredValue693);
                                    int recoveredValue706 = (int)(recoveredValue704);
                                    int recoveredValue707 = (int)(recoveredValue703);
                                    recoveredValue693 = recoveredValue705;
                                    recoveredValue694 = recoveredValue706;
                                    recoveredValue695 = recoveredValue707;
                                    continue looprecoveredValue696;
                                 } else {
                                    switch ((int)(recoveredValue699)) {
                                       case 16: {
                                       int recoveredValue708 = (int)(recoveredValue693);
                                       com.spire.presentation.PortionFormatEx recoveredValue709 = (com.spire.presentation.PortionFormatEx)(recoveredValue447);
                                       looprecoveredValue710: while (true) {
                                          if (0 != 0) {
                                             int recoveredValue711 = (int)(recoveredValue708);
                                             com.spire.presentation.PortionFormatEx recoveredValue712 = (com.spire.presentation.PortionFormatEx)(recoveredValue709);
                                             recoveredValue708 = recoveredValue711;
                                             recoveredValue709 = recoveredValue712;
                                             continue looprecoveredValue710;
                                          } else {
                                             int recoveredValue713 = (recoveredValue98 + recoveredValue708);
                                             int recoveredValue714 = recoveredValue708 + (2);
                                             short recoveredValue715 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue713));
                                             com.spire.presentation.TextFont recoveredValue716 = this.spr_u215A__u3027_((com.spire.presentation.TextFont[])(arg0), (short)(recoveredValue715));
                                             ((com.spire.presentation.PortionFormatEx)(recoveredValue709)).setLatinFont((com.spire.presentation.TextFont)(recoveredValue716));
                                             int recoveredValue717 = (recoveredValue694 + 1);
                                             short recoveredValue718 = (short)(recoveredValue717);
                                             short recoveredValue719 = recoveredValue718;
                                             int recoveredValue720 = (int)(recoveredValue714);
                                             int recoveredValue721 = (int)(recoveredValue719);
                                             int recoveredValue722 = (int)(recoveredValue718);
                                             recoveredValue693 = recoveredValue720;
                                             recoveredValue694 = recoveredValue721;
                                             recoveredValue695 = recoveredValue722;
                                             continue looprecoveredValue696;
                                          }
                                       }
                                       }
                                       case 17: {
                                       int recoveredValue723 = (recoveredValue98 + recoveredValue693);
                                       int recoveredValue724 = recoveredValue693 + (2);
                                       short recoveredValue725 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue723));
                                       float recoveredValue726 = (float)(recoveredValue725);
                                       ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setFontHeight((float)(recoveredValue726));
                                       int recoveredValue727 = (recoveredValue694 + 1);
                                       short recoveredValue728 = (short)(recoveredValue727);
                                       short recoveredValue729 = recoveredValue728;
                                       int recoveredValue730 = (int)(recoveredValue724);
                                       int recoveredValue731 = (int)(recoveredValue729);
                                       int recoveredValue732 = (int)(recoveredValue728);
                                       recoveredValue693 = recoveredValue730;
                                       recoveredValue694 = recoveredValue731;
                                       recoveredValue695 = recoveredValue732;
                                       continue looprecoveredValue696;
                                       }
                                       case 18: {
                                       int recoveredValue733 = recoveredValue693 + (4);
                                       int recoveredValue734 = (recoveredValue98 + recoveredValue693);
                                       int recoveredValue735 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue734));
                                       int recoveredValue736 = recoveredValue735;
                                       long recoveredValue737 = (long)(recoveredValue736);
                                       long recoveredValue738 = recoveredValue737;
                                       long recoveredValue739 = (recoveredValue737 & 4294967295L);
                                       int recoveredValue740 = (recoveredValue739 > 4294967295L ? 1 : recoveredValue739 == 4294967295L ? 0 : -1);
                                       joinrecoveredValue741: {
                                 if (recoveredValue740 != 0) {
                                          long recoveredValue742 = (recoveredValue738 & 4294967295L);
                                          long recoveredValue743 = (recoveredValue742 & 4261412864L);
                                          int recoveredValue744 = (recoveredValue743 > 4261412864L ? 1 : recoveredValue743 == 4261412864L ? 0 : -1);
                                          if (recoveredValue744 != 0) {
                                             long recoveredValue745 = (recoveredValue738 & 4294967295L);
                                             long recoveredValue746 = (recoveredValue745 >> 24);
                                             int recoveredValue747 = (int)(recoveredValue746);
                                             byte recoveredValue748 = (byte)(recoveredValue747);
                                             byte recoveredValue749 = recoveredValue748;
                                             com.spire.presentation.drawing.FillFormat recoveredValue750 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                             com.spire.presentation.drawing.FillFormatType recoveredValue751 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                             ((com.spire.presentation.drawing.FillFormat)(recoveredValue750)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue751));
                                             com.spire.presentation.drawing.FillFormat recoveredValue752 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                             com.spire.presentation.drawing.ColorFormat recoveredValue753 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue752)).getSolidColor();
                                             int recoveredValue754 = (recoveredValue749 & 255);
                                             int recoveredValue755 = (recoveredValue754 & 8);
                                             int recoveredValue763;
                                             joinrecoveredValue756: {
                                       if (recoveredValue755 == 0) {
                                                int recoveredValue757 = (recoveredValue749 & 255);
                                                recoveredValue763 = (int)(recoveredValue757);
                                                break joinrecoveredValue756;
                                             } else {
                                                long recoveredValue759 = (recoveredValue738 & 4294967295L);
                                                long recoveredValue760 = (recoveredValue759 & 65535L);
                                                int recoveredValue761 = (int)(recoveredValue760);
                                                recoveredValue763 = (int)(recoveredValue761);
                                                break joinrecoveredValue756;
                                             }
                                             }
                                             com.spire.presentation.drawing.SchemeColor recoveredValue764 = com.spire.presentation.packages.spronca.spr_u25A5__u2156_((int)(recoveredValue763));
                                             ((com.spire.presentation.drawing.ColorFormat)(recoveredValue753)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue764));
                                             
                                             break joinrecoveredValue741;
                                          } else {
                                             long recoveredValue766 = (recoveredValue738 & 16777215L);
                                             long recoveredValue767 = recoveredValue766;
                                             com.spire.presentation.drawing.FillFormat recoveredValue768 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                             com.spire.presentation.drawing.FillFormatType recoveredValue769 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                             ((com.spire.presentation.drawing.FillFormat)(recoveredValue768)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue769));
                                             com.spire.presentation.drawing.FillFormat recoveredValue770 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                             com.spire.presentation.drawing.ColorFormat recoveredValue771 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue770)).getSolidColor();
                                             com.spire.presentation.packages.sprmqja recoveredValue772 = com.spire.presentation.packages.spraqaa.spr_u252D__u25A5_((long)(recoveredValue767));
                                             ((com.spire.presentation.drawing.ColorFormat)(recoveredValue771)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue772));
                                             
                                             break joinrecoveredValue741;
                                          }
                                       } else {
                                          com.spire.presentation.drawing.FillFormat recoveredValue774 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                          com.spire.presentation.drawing.FillFormatType recoveredValue775 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                          ((com.spire.presentation.drawing.FillFormat)(recoveredValue774)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue775));
                                          com.spire.presentation.drawing.FillFormat recoveredValue776 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                          com.spire.presentation.drawing.ColorFormat recoveredValue777 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue776)).getSolidColor();
                                          com.spire.presentation.drawing.SchemeColor recoveredValue778 = com.spire.presentation.packages.spronca.spr_u25A5__u2156_((int)(3));
                                          ((com.spire.presentation.drawing.ColorFormat)(recoveredValue777)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue778));
                                          
                                          break joinrecoveredValue741;
                                       }
                                       }
                                       int recoveredValue780 = (recoveredValue694 + 1);
                                       short recoveredValue781 = (short)(recoveredValue780);
                                       short recoveredValue782 = recoveredValue781;
                                       int recoveredValue783 = (int)(recoveredValue733);
                                       int recoveredValue784 = (int)(recoveredValue782);
                                       int recoveredValue785 = (int)(recoveredValue781);
                                       recoveredValue693 = recoveredValue783;
                                       recoveredValue694 = recoveredValue784;
                                       recoveredValue695 = recoveredValue785;
                                       continue looprecoveredValue696;
                                       }
                                       case 19: {
                                       int recoveredValue786 = (recoveredValue98 + recoveredValue693);
                                       int recoveredValue787 = recoveredValue693 + (2);
                                       short recoveredValue788 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue786));
                                       float recoveredValue789 = (float)(recoveredValue788);
                                       ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setScriptDistance((float)(recoveredValue789));
                                       int recoveredValue790 = (recoveredValue694 + 1);
                                       short recoveredValue791 = (short)(recoveredValue790);
                                       short recoveredValue792 = recoveredValue791;
                                       int recoveredValue793 = (int)(recoveredValue787);
                                       int recoveredValue794 = (int)(recoveredValue792);
                                       int recoveredValue795 = (int)(recoveredValue791);
                                       recoveredValue693 = recoveredValue793;
                                       recoveredValue694 = recoveredValue794;
                                       recoveredValue695 = recoveredValue795;
                                       continue looprecoveredValue696;
                                       }
                                       case 20: default: {
                                       int recoveredValue796 = recoveredValue693 + (2);
                                       int recoveredValue797 = (recoveredValue694 + 1);
                                       short recoveredValue798 = (short)(recoveredValue797);
                                       short recoveredValue799 = recoveredValue798;
                                       int recoveredValue800 = (int)(recoveredValue796);
                                       int recoveredValue801 = (int)(recoveredValue799);
                                       int recoveredValue802 = (int)(recoveredValue798);
                                       recoveredValue693 = recoveredValue800;
                                       recoveredValue694 = recoveredValue801;
                                       recoveredValue695 = recoveredValue802;
                                       continue looprecoveredValue696;
                                       }
                                       case 21: {
                                       int recoveredValue803 = (recoveredValue98 + recoveredValue693);
                                       int recoveredValue804 = recoveredValue693 + (2);
                                       short recoveredValue805 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue803));
                                       com.spire.presentation.TextFont recoveredValue806 = this.spr_u215A__u3027_((com.spire.presentation.TextFont[])(arg0), (short)(recoveredValue805));
                                       ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setEastAsianFont((com.spire.presentation.TextFont)(recoveredValue806));
                                       int recoveredValue807 = (recoveredValue694 + 1);
                                       short recoveredValue808 = (short)(recoveredValue807);
                                       short recoveredValue809 = recoveredValue808;
                                       int recoveredValue810 = (int)(recoveredValue804);
                                       int recoveredValue811 = (int)(recoveredValue809);
                                       int recoveredValue812 = (int)(recoveredValue808);
                                       recoveredValue693 = recoveredValue810;
                                       recoveredValue694 = recoveredValue811;
                                       recoveredValue695 = recoveredValue812;
                                       continue looprecoveredValue696;
                                       }
                                       case 22: {
                                       int recoveredValue813 = recoveredValue693 + (2);
                                       int recoveredValue814 = (recoveredValue694 + 1);
                                       short recoveredValue815 = (short)(recoveredValue814);
                                       short recoveredValue816 = recoveredValue815;
                                       int recoveredValue817 = (int)(recoveredValue813);
                                       int recoveredValue818 = (int)(recoveredValue816);
                                       int recoveredValue819 = (int)(recoveredValue815);
                                       recoveredValue693 = recoveredValue817;
                                       recoveredValue694 = recoveredValue818;
                                       recoveredValue695 = recoveredValue819;
                                       continue looprecoveredValue696;
                                       }
                                       case 23: {
                                       int recoveredValue820 = (recoveredValue98 + recoveredValue693);
                                       int recoveredValue821 = recoveredValue693 + (2);
                                       short recoveredValue822 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue820));
                                       com.spire.presentation.TextFont recoveredValue823 = this.spr_u215A__u3027_((com.spire.presentation.TextFont[])(arg0), (short)(recoveredValue822));
                                       ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setSymbolFont((com.spire.presentation.TextFont)(recoveredValue823));
                                       int recoveredValue824 = (recoveredValue694 + 1);
                                       short recoveredValue825 = (short)(recoveredValue824);
                                       short recoveredValue826 = recoveredValue825;
                                       int recoveredValue827 = (int)(recoveredValue821);
                                       int recoveredValue828 = (int)(recoveredValue826);
                                       int recoveredValue829 = (int)(recoveredValue825);
                                       recoveredValue693 = recoveredValue827;
                                       recoveredValue694 = recoveredValue828;
                                       recoveredValue695 = recoveredValue829;
                                       continue looprecoveredValue696;
                                       }
                                    }
                                 }
                              }
                           }
                           }
                           int recoveredValue832 = (recoveredValue439 + recoveredValue467);
                           int recoveredValue833 = recoveredValue832;
                           joinrecoveredValue834: {
                     if (recoveredValue672 == 0) {
                              joinrecoveredValue835: {
                        if (recoveredValue678 == 0) {
                                 
                                 break joinrecoveredValue835;
                              } else {
                                 
                                 break joinrecoveredValue835;
                              }
                              }
                              
                              break joinrecoveredValue834;
                           } else {
                              com.spire.presentation.drawing.OuterShadowEffect recoveredValue840 = new com.spire.presentation.drawing.OuterShadowEffect();
                              com.spire.presentation.drawing.OuterShadowEffect recoveredValue841 = recoveredValue840;
                              ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue841)).setBlurRadius((double)(3.0D));
                              ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue841)).setDistance((double)(3.0D));
                              ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue840)).setDirection((float)(45.0F));
                              com.spire.presentation.RectangleAlignment recoveredValue842 = com.spire.presentation.RectangleAlignment.TOP_LEFT;
                              ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue841)).setRectangleAlign((com.spire.presentation.RectangleAlignment)(recoveredValue842));
                              com.spire.presentation.drawing.ColorFormat recoveredValue843 = ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue840)).getColorFormat();
                              com.spire.presentation.drawing.FillFormat recoveredValue844 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                              com.spire.presentation.drawing.FillFormatType recoveredValue845 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue844)).spr_u00B6_;
                              com.spire.presentation.drawing.FillFormatType recoveredValue846 = com.spire.presentation.drawing.FillFormatType.SOLID;
                              com.spire.presentation.packages.sprmqja recoveredValue860;
                              joinrecoveredValue847: {
                        if (((java.lang.Object)(recoveredValue845)) != ((java.lang.Object)(recoveredValue846))) {
                                 com.spire.presentation.packages.sprmqja recoveredValue848 = com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_();
                                 recoveredValue860 = (com.spire.presentation.packages.sprmqja)(recoveredValue848);
                                 break joinrecoveredValue847;
                              } else {
                                 com.spire.presentation.drawing.FillFormat recoveredValue850 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                 com.spire.presentation.drawing.ColorFormat recoveredValue851 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue850)).getSolidColor();
                                 com.spire.presentation.packages.sprmqja recoveredValue852 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue851)).spr_u2121__u2539_();
                                 float recoveredValue853 = ((com.spire.presentation.packages.sprmqja)(recoveredValue852)).spr_u25D1__u2508_();
                                 double recoveredValue854 = (double)(recoveredValue853);
                                 int recoveredValue855 = (recoveredValue854 > 0.5D ? 1 : recoveredValue854 == 0.5D ? 0 : -1);
                                 if (recoveredValue855 <= 0) {
                                    com.spire.presentation.packages.sprmqja recoveredValue856 = com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_();
                                    recoveredValue860 = (com.spire.presentation.packages.sprmqja)(recoveredValue856);
                                    break joinrecoveredValue847;
                                 } else {
                                    com.spire.presentation.packages.sprmqja recoveredValue858 = com.spire.presentation.packages.sprmqja.spr_u254B__u25A1_();
                                    recoveredValue860 = (com.spire.presentation.packages.sprmqja)(recoveredValue858);
                                    break joinrecoveredValue847;
                                 }
                              }
                              }
                              ((com.spire.presentation.drawing.ColorFormat)(recoveredValue843)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue860));
                              com.spire.presentation.drawing.EffectDag recoveredValue861 = ((com.spire.presentation.PortionEx)(recoveredValue445)).getEffectDag();
                              ((com.spire.presentation.drawing.EffectDag)(recoveredValue861)).setOuterShadowEffect((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue841));
                              
                              break joinrecoveredValue834;
                           }
                           }
                           if (recoveredValue833 < recoveredValue105) {
                              int recoveredValue863 = (int)(recoveredValue830);
                              int recoveredValue864 = (int)(recoveredValue833);
                              int recoveredValue865 = (int)(recoveredValue664);
                              int recoveredValue866 = (int)(recoveredValue459);
                              recoveredValue438 = recoveredValue863;
                              recoveredValue439 = recoveredValue864;
                              recoveredValue440 = recoveredValue865;
                              recoveredValue441 = recoveredValue866;
                              continue looprecoveredValue442;
                           } else {
                              recoveredValue1413 = (int)(recoveredValue830);
      recoveredValue1414 = (int)(recoveredValue467);
      recoveredValue1415 = (int)(recoveredValue833);
      recoveredValue1416 = (int)(recoveredValue664);
      recoveredValue1417 = (int)(recoveredValue831);
      recoveredValue1418 = (int)(recoveredValue459);
      recoveredValue1419 = (com.spire.presentation.PortionEx)(recoveredValue445);
      recoveredValue1420 = (com.spire.presentation.PortionFormatEx)(recoveredValue447);
      recoveredValue1421 = (int)(recoveredValue468);
      recoveredValue1422 = (int)(recoveredValue474);
      recoveredValue1423 = (int)(recoveredValue672);
      recoveredValue1424 = (int)(recoveredValue678);
      recoveredValue1425 = (short[])(recoveredValue690);
                              break loopExitrecoveredValue437;
                           }
                        }
                     }
                     }
                     case 2: {
                     com.spire.presentation.TextUnderlineType recoveredValue868 = com.spire.presentation.TextUnderlineType.NONE;
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setTextUnderlineType((com.spire.presentation.TextUnderlineType)(recoveredValue868));
                     java.lang.Integer recoveredValue869 = java.lang.Integer.valueOf((int)(recoveredValue664));
                     int recoveredValue870 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue436), (java.lang.Object)(recoveredValue869));
                     short[] recoveredValue871 = new short[16];
                     recoveredValue871[0] = (short)(16);
                     recoveredValue871[1] = (short)(21);
                     recoveredValue871[2] = (short)(22);
                     recoveredValue871[3] = (short)(23);
                     recoveredValue871[4] = (short)(17);
                     recoveredValue871[5] = (short)(18);
                     recoveredValue871[6] = (short)(19);
                     recoveredValue871[7] = (short)(20);
                     recoveredValue871[8] = (short)(24);
                     recoveredValue871[9] = (short)(25);
                     recoveredValue871[10] = (short)(26);
                     recoveredValue871[11] = (short)(27);
                     recoveredValue871[12] = (short)(28);
                     recoveredValue871[13] = (short)(29);
                     recoveredValue871[14] = (short)(30);
                     recoveredValue871[15] = (short)(31);
                     short[] recoveredValue872 = recoveredValue871;
                     int recoveredValue873 = 0;
                     int recoveredValue875 = (int)(recoveredValue662);
                     int recoveredValue876 = (int)(recoveredValue873);
                     int recoveredValue877 = (int)(recoveredValue873);
                     int recoveredValue1012;
                     int recoveredValue1013;
                     loopExitrecoveredValue874: {
               looprecoveredValue878: while (true) {
                        if (recoveredValue877 >= 16) {
                           recoveredValue1012 = (int)(recoveredValue875);
               recoveredValue1013 = (int)(recoveredValue876);
                           break loopExitrecoveredValue874;
                        } else {
                           short recoveredValue880 = recoveredValue872[recoveredValue876];
                           short recoveredValue881 = recoveredValue880;
                           int recoveredValue882 = (1 << recoveredValue881);
                           int recoveredValue883 = (recoveredValue474 & recoveredValue882);
                           if (recoveredValue883 == 0) {
                              int recoveredValue884 = (recoveredValue876 + 1);
                              short recoveredValue885 = (short)(recoveredValue884);
                              short recoveredValue886 = recoveredValue885;
                              int recoveredValue887 = (int)(recoveredValue875);
                              int recoveredValue888 = (int)(recoveredValue886);
                              int recoveredValue889 = (int)(recoveredValue885);
                              recoveredValue875 = recoveredValue887;
                              recoveredValue876 = recoveredValue888;
                              recoveredValue877 = recoveredValue889;
                              continue looprecoveredValue878;
                           } else {
                              switch ((int)(recoveredValue881)) {
                                 case 16: {
                                 int recoveredValue890 = (int)(recoveredValue875);
                                 com.spire.presentation.PortionFormatEx recoveredValue891 = (com.spire.presentation.PortionFormatEx)(recoveredValue447);
                                 looprecoveredValue892: while (true) {
                                    if (0 != 0) {
                                       int recoveredValue893 = (int)(recoveredValue890);
                                       com.spire.presentation.PortionFormatEx recoveredValue894 = (com.spire.presentation.PortionFormatEx)(recoveredValue891);
                                       recoveredValue890 = recoveredValue893;
                                       recoveredValue891 = recoveredValue894;
                                       continue looprecoveredValue892;
                                    } else {
                                       int recoveredValue895 = (recoveredValue98 + recoveredValue890);
                                       int recoveredValue896 = recoveredValue890 + (2);
                                       short recoveredValue897 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue895));
                                       com.spire.presentation.TextFont recoveredValue898 = this.spr_u215A__u3027_((com.spire.presentation.TextFont[])(arg0), (short)(recoveredValue897));
                                       ((com.spire.presentation.PortionFormatEx)(recoveredValue891)).setLatinFont((com.spire.presentation.TextFont)(recoveredValue898));
                                       int recoveredValue899 = (recoveredValue876 + 1);
                                       short recoveredValue900 = (short)(recoveredValue899);
                                       short recoveredValue901 = recoveredValue900;
                                       int recoveredValue902 = (int)(recoveredValue896);
                                       int recoveredValue903 = (int)(recoveredValue901);
                                       int recoveredValue904 = (int)(recoveredValue900);
                                       recoveredValue875 = recoveredValue902;
                                       recoveredValue876 = recoveredValue903;
                                       recoveredValue877 = recoveredValue904;
                                       continue looprecoveredValue878;
                                    }
                                 }
                                 }
                                 case 17: {
                                 int recoveredValue905 = (recoveredValue98 + recoveredValue875);
                                 int recoveredValue906 = recoveredValue875 + (2);
                                 short recoveredValue907 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue905));
                                 float recoveredValue908 = (float)(recoveredValue907);
                                 ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setFontHeight((float)(recoveredValue908));
                                 int recoveredValue909 = (recoveredValue876 + 1);
                                 short recoveredValue910 = (short)(recoveredValue909);
                                 short recoveredValue911 = recoveredValue910;
                                 int recoveredValue912 = (int)(recoveredValue906);
                                 int recoveredValue913 = (int)(recoveredValue911);
                                 int recoveredValue914 = (int)(recoveredValue910);
                                 recoveredValue875 = recoveredValue912;
                                 recoveredValue876 = recoveredValue913;
                                 recoveredValue877 = recoveredValue914;
                                 continue looprecoveredValue878;
                                 }
                                 case 18: {
                                 int recoveredValue915 = recoveredValue875 + (4);
                                 int recoveredValue916 = (recoveredValue98 + recoveredValue875);
                                 int recoveredValue917 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue916));
                                 int recoveredValue918 = recoveredValue917;
                                 long recoveredValue919 = (long)(recoveredValue918);
                                 long recoveredValue920 = recoveredValue919;
                                 long recoveredValue921 = (recoveredValue919 & 4294967295L);
                                 int recoveredValue922 = (recoveredValue921 > 4294967295L ? 1 : recoveredValue921 == 4294967295L ? 0 : -1);
                                 joinrecoveredValue923: {
                           if (recoveredValue922 != 0) {
                                    long recoveredValue924 = (recoveredValue920 & 4294967295L);
                                    long recoveredValue925 = (recoveredValue924 & 4261412864L);
                                    int recoveredValue926 = (recoveredValue925 > 4261412864L ? 1 : recoveredValue925 == 4261412864L ? 0 : -1);
                                    if (recoveredValue926 != 0) {
                                       long recoveredValue927 = (recoveredValue920 & 4294967295L);
                                       long recoveredValue928 = (recoveredValue927 >> 24);
                                       int recoveredValue929 = (int)(recoveredValue928);
                                       byte recoveredValue930 = (byte)(recoveredValue929);
                                       byte recoveredValue931 = recoveredValue930;
                                       com.spire.presentation.drawing.FillFormat recoveredValue932 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                       com.spire.presentation.drawing.FillFormatType recoveredValue933 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                       ((com.spire.presentation.drawing.FillFormat)(recoveredValue932)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue933));
                                       com.spire.presentation.drawing.FillFormat recoveredValue934 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                       com.spire.presentation.drawing.ColorFormat recoveredValue935 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue934)).getSolidColor();
                                       int recoveredValue936 = (recoveredValue931 & 255);
                                       int recoveredValue937 = (recoveredValue936 & 8);
                                       int recoveredValue945;
                                       joinrecoveredValue938: {
                                 if (recoveredValue937 == 0) {
                                          int recoveredValue939 = (recoveredValue931 & 255);
                                          recoveredValue945 = (int)(recoveredValue939);
                                          break joinrecoveredValue938;
                                       } else {
                                          long recoveredValue941 = (recoveredValue920 & 4294967295L);
                                          long recoveredValue942 = (recoveredValue941 & 65535L);
                                          int recoveredValue943 = (int)(recoveredValue942);
                                          recoveredValue945 = (int)(recoveredValue943);
                                          break joinrecoveredValue938;
                                       }
                                       }
                                       com.spire.presentation.drawing.SchemeColor recoveredValue946 = com.spire.presentation.packages.spronca.spr_u25A5__u2156_((int)(recoveredValue945));
                                       ((com.spire.presentation.drawing.ColorFormat)(recoveredValue935)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue946));
                                       
                                       break joinrecoveredValue923;
                                    } else {
                                       long recoveredValue948 = (recoveredValue920 & 16777215L);
                                       long recoveredValue949 = recoveredValue948;
                                       com.spire.presentation.drawing.FillFormat recoveredValue950 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                       com.spire.presentation.drawing.FillFormatType recoveredValue951 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                       ((com.spire.presentation.drawing.FillFormat)(recoveredValue950)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue951));
                                       com.spire.presentation.drawing.FillFormat recoveredValue952 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                       com.spire.presentation.drawing.ColorFormat recoveredValue953 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue952)).getSolidColor();
                                       com.spire.presentation.packages.sprmqja recoveredValue954 = com.spire.presentation.packages.spraqaa.spr_u252D__u25A5_((long)(recoveredValue949));
                                       ((com.spire.presentation.drawing.ColorFormat)(recoveredValue953)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue954));
                                       
                                       break joinrecoveredValue923;
                                    }
                                 } else {
                                    com.spire.presentation.drawing.FillFormat recoveredValue956 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                    com.spire.presentation.drawing.FillFormatType recoveredValue957 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                    ((com.spire.presentation.drawing.FillFormat)(recoveredValue956)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue957));
                                    com.spire.presentation.drawing.FillFormat recoveredValue958 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                    com.spire.presentation.drawing.ColorFormat recoveredValue959 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue958)).getSolidColor();
                                    com.spire.presentation.drawing.SchemeColor recoveredValue960 = com.spire.presentation.packages.spronca.spr_u25A5__u2156_((int)(3));
                                    ((com.spire.presentation.drawing.ColorFormat)(recoveredValue959)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue960));
                                    
                                    break joinrecoveredValue923;
                                 }
                                 }
                                 int recoveredValue962 = (recoveredValue876 + 1);
                                 short recoveredValue963 = (short)(recoveredValue962);
                                 short recoveredValue964 = recoveredValue963;
                                 int recoveredValue965 = (int)(recoveredValue915);
                                 int recoveredValue966 = (int)(recoveredValue964);
                                 int recoveredValue967 = (int)(recoveredValue963);
                                 recoveredValue875 = recoveredValue965;
                                 recoveredValue876 = recoveredValue966;
                                 recoveredValue877 = recoveredValue967;
                                 continue looprecoveredValue878;
                                 }
                                 case 19: {
                                 int recoveredValue968 = (recoveredValue98 + recoveredValue875);
                                 int recoveredValue969 = recoveredValue875 + (2);
                                 short recoveredValue970 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue968));
                                 float recoveredValue971 = (float)(recoveredValue970);
                                 ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setScriptDistance((float)(recoveredValue971));
                                 int recoveredValue972 = (recoveredValue876 + 1);
                                 short recoveredValue973 = (short)(recoveredValue972);
                                 short recoveredValue974 = recoveredValue973;
                                 int recoveredValue975 = (int)(recoveredValue969);
                                 int recoveredValue976 = (int)(recoveredValue974);
                                 int recoveredValue977 = (int)(recoveredValue973);
                                 recoveredValue875 = recoveredValue975;
                                 recoveredValue876 = recoveredValue976;
                                 recoveredValue877 = recoveredValue977;
                                 continue looprecoveredValue878;
                                 }
                                 case 20: default: {
                                 int recoveredValue978 = recoveredValue875 + (2);
                                 int recoveredValue979 = (recoveredValue876 + 1);
                                 short recoveredValue980 = (short)(recoveredValue979);
                                 short recoveredValue981 = recoveredValue980;
                                 int recoveredValue982 = (int)(recoveredValue978);
                                 int recoveredValue983 = (int)(recoveredValue981);
                                 int recoveredValue984 = (int)(recoveredValue980);
                                 recoveredValue875 = recoveredValue982;
                                 recoveredValue876 = recoveredValue983;
                                 recoveredValue877 = recoveredValue984;
                                 continue looprecoveredValue878;
                                 }
                                 case 21: {
                                 int recoveredValue985 = (recoveredValue98 + recoveredValue875);
                                 int recoveredValue986 = recoveredValue875 + (2);
                                 short recoveredValue987 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue985));
                                 com.spire.presentation.TextFont recoveredValue988 = this.spr_u215A__u3027_((com.spire.presentation.TextFont[])(arg0), (short)(recoveredValue987));
                                 ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setEastAsianFont((com.spire.presentation.TextFont)(recoveredValue988));
                                 int recoveredValue989 = (recoveredValue876 + 1);
                                 short recoveredValue990 = (short)(recoveredValue989);
                                 short recoveredValue991 = recoveredValue990;
                                 int recoveredValue992 = (int)(recoveredValue986);
                                 int recoveredValue993 = (int)(recoveredValue991);
                                 int recoveredValue994 = (int)(recoveredValue990);
                                 recoveredValue875 = recoveredValue992;
                                 recoveredValue876 = recoveredValue993;
                                 recoveredValue877 = recoveredValue994;
                                 continue looprecoveredValue878;
                                 }
                                 case 22: {
                                 int recoveredValue995 = recoveredValue875 + (2);
                                 int recoveredValue996 = (recoveredValue876 + 1);
                                 short recoveredValue997 = (short)(recoveredValue996);
                                 short recoveredValue998 = recoveredValue997;
                                 int recoveredValue999 = (int)(recoveredValue995);
                                 int recoveredValue1000 = (int)(recoveredValue998);
                                 int recoveredValue1001 = (int)(recoveredValue997);
                                 recoveredValue875 = recoveredValue999;
                                 recoveredValue876 = recoveredValue1000;
                                 recoveredValue877 = recoveredValue1001;
                                 continue looprecoveredValue878;
                                 }
                                 case 23: {
                                 int recoveredValue1002 = (recoveredValue98 + recoveredValue875);
                                 int recoveredValue1003 = recoveredValue875 + (2);
                                 short recoveredValue1004 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue1002));
                                 com.spire.presentation.TextFont recoveredValue1005 = this.spr_u215A__u3027_((com.spire.presentation.TextFont[])(arg0), (short)(recoveredValue1004));
                                 ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setSymbolFont((com.spire.presentation.TextFont)(recoveredValue1005));
                                 int recoveredValue1006 = (recoveredValue876 + 1);
                                 short recoveredValue1007 = (short)(recoveredValue1006);
                                 short recoveredValue1008 = recoveredValue1007;
                                 int recoveredValue1009 = (int)(recoveredValue1003);
                                 int recoveredValue1010 = (int)(recoveredValue1008);
                                 int recoveredValue1011 = (int)(recoveredValue1007);
                                 recoveredValue875 = recoveredValue1009;
                                 recoveredValue876 = recoveredValue1010;
                                 recoveredValue877 = recoveredValue1011;
                                 continue looprecoveredValue878;
                                 }
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue1014 = (recoveredValue439 + recoveredValue467);
                     int recoveredValue1015 = recoveredValue1014;
                     joinrecoveredValue1016: {
               if (recoveredValue672 == 0) {
                        joinrecoveredValue1017: {
                  if (recoveredValue678 == 0) {
                           
                           break joinrecoveredValue1017;
                        } else {
                           
                           break joinrecoveredValue1017;
                        }
                        }
                        
                        break joinrecoveredValue1016;
                     } else {
                        com.spire.presentation.drawing.OuterShadowEffect recoveredValue1022 = new com.spire.presentation.drawing.OuterShadowEffect();
                        com.spire.presentation.drawing.OuterShadowEffect recoveredValue1023 = recoveredValue1022;
                        ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1023)).setBlurRadius((double)(3.0D));
                        ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1023)).setDistance((double)(3.0D));
                        ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1022)).setDirection((float)(45.0F));
                        com.spire.presentation.RectangleAlignment recoveredValue1024 = com.spire.presentation.RectangleAlignment.TOP_LEFT;
                        ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1023)).setRectangleAlign((com.spire.presentation.RectangleAlignment)(recoveredValue1024));
                        com.spire.presentation.drawing.ColorFormat recoveredValue1025 = ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1022)).getColorFormat();
                        com.spire.presentation.drawing.FillFormat recoveredValue1026 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                        com.spire.presentation.drawing.FillFormatType recoveredValue1027 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1026)).spr_u00B6_;
                        com.spire.presentation.drawing.FillFormatType recoveredValue1028 = com.spire.presentation.drawing.FillFormatType.SOLID;
                        com.spire.presentation.packages.sprmqja recoveredValue1042;
                        joinrecoveredValue1029: {
                  if (((java.lang.Object)(recoveredValue1027)) != ((java.lang.Object)(recoveredValue1028))) {
                           com.spire.presentation.packages.sprmqja recoveredValue1030 = com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_();
                           recoveredValue1042 = (com.spire.presentation.packages.sprmqja)(recoveredValue1030);
                           break joinrecoveredValue1029;
                        } else {
                           com.spire.presentation.drawing.FillFormat recoveredValue1032 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                           com.spire.presentation.drawing.ColorFormat recoveredValue1033 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1032)).getSolidColor();
                           com.spire.presentation.packages.sprmqja recoveredValue1034 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1033)).spr_u2121__u2539_();
                           float recoveredValue1035 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1034)).spr_u25D1__u2508_();
                           double recoveredValue1036 = (double)(recoveredValue1035);
                           int recoveredValue1037 = (recoveredValue1036 > 0.5D ? 1 : recoveredValue1036 == 0.5D ? 0 : -1);
                           if (recoveredValue1037 <= 0) {
                              com.spire.presentation.packages.sprmqja recoveredValue1038 = com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_();
                              recoveredValue1042 = (com.spire.presentation.packages.sprmqja)(recoveredValue1038);
                              break joinrecoveredValue1029;
                           } else {
                              com.spire.presentation.packages.sprmqja recoveredValue1040 = com.spire.presentation.packages.sprmqja.spr_u254B__u25A1_();
                              recoveredValue1042 = (com.spire.presentation.packages.sprmqja)(recoveredValue1040);
                              break joinrecoveredValue1029;
                           }
                        }
                        }
                        ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1025)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue1042));
                        com.spire.presentation.drawing.EffectDag recoveredValue1043 = ((com.spire.presentation.PortionEx)(recoveredValue445)).getEffectDag();
                        ((com.spire.presentation.drawing.EffectDag)(recoveredValue1043)).setOuterShadowEffect((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1023));
                        
                        break joinrecoveredValue1016;
                     }
                     }
                     if (recoveredValue1015 < recoveredValue105) {
                        int recoveredValue1045 = (int)(recoveredValue1012);
                        int recoveredValue1046 = (int)(recoveredValue1015);
                        int recoveredValue1047 = (int)(recoveredValue664);
                        int recoveredValue1048 = (int)(recoveredValue459);
                        recoveredValue438 = recoveredValue1045;
                        recoveredValue439 = recoveredValue1046;
                        recoveredValue440 = recoveredValue1047;
                        recoveredValue441 = recoveredValue1048;
                        continue looprecoveredValue442;
                     } else {
                        recoveredValue1413 = (int)(recoveredValue1012);
      recoveredValue1414 = (int)(recoveredValue467);
      recoveredValue1415 = (int)(recoveredValue1015);
      recoveredValue1416 = (int)(recoveredValue664);
      recoveredValue1417 = (int)(recoveredValue1013);
      recoveredValue1418 = (int)(recoveredValue459);
      recoveredValue1419 = (com.spire.presentation.PortionEx)(recoveredValue445);
      recoveredValue1420 = (com.spire.presentation.PortionFormatEx)(recoveredValue447);
      recoveredValue1421 = (int)(recoveredValue468);
      recoveredValue1422 = (int)(recoveredValue474);
      recoveredValue1423 = (int)(recoveredValue672);
      recoveredValue1424 = (int)(recoveredValue678);
      recoveredValue1425 = (short[])(recoveredValue872);
                        break loopExitrecoveredValue437;
                     }
                     }
                     case 3: {
                     com.spire.presentation.TextUnderlineType recoveredValue1050 = com.spire.presentation.TextUnderlineType.SINGLE;
                     ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setTextUnderlineType((com.spire.presentation.TextUnderlineType)(recoveredValue1050));
                     java.lang.Integer recoveredValue1051 = java.lang.Integer.valueOf((int)(recoveredValue664));
                     int recoveredValue1052 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue436), (java.lang.Object)(recoveredValue1051));
                     short[] recoveredValue1053 = new short[16];
                     recoveredValue1053[0] = (short)(16);
                     recoveredValue1053[1] = (short)(21);
                     recoveredValue1053[2] = (short)(22);
                     recoveredValue1053[3] = (short)(23);
                     recoveredValue1053[4] = (short)(17);
                     recoveredValue1053[5] = (short)(18);
                     recoveredValue1053[6] = (short)(19);
                     recoveredValue1053[7] = (short)(20);
                     recoveredValue1053[8] = (short)(24);
                     recoveredValue1053[9] = (short)(25);
                     recoveredValue1053[10] = (short)(26);
                     recoveredValue1053[11] = (short)(27);
                     recoveredValue1053[12] = (short)(28);
                     recoveredValue1053[13] = (short)(29);
                     recoveredValue1053[14] = (short)(30);
                     recoveredValue1053[15] = (short)(31);
                     short[] recoveredValue1054 = recoveredValue1053;
                     int recoveredValue1055 = 0;
                     int recoveredValue1057 = (int)(recoveredValue662);
                     int recoveredValue1058 = (int)(recoveredValue1055);
                     int recoveredValue1059 = (int)(recoveredValue1055);
                     int recoveredValue1194;
                     int recoveredValue1195;
                     loopExitrecoveredValue1056: {
               looprecoveredValue1060: while (true) {
                        if (recoveredValue1059 >= 16) {
                           recoveredValue1194 = (int)(recoveredValue1057);
               recoveredValue1195 = (int)(recoveredValue1058);
                           break loopExitrecoveredValue1056;
                        } else {
                           short recoveredValue1062 = recoveredValue1054[recoveredValue1058];
                           short recoveredValue1063 = recoveredValue1062;
                           int recoveredValue1064 = (1 << recoveredValue1063);
                           int recoveredValue1065 = (recoveredValue474 & recoveredValue1064);
                           if (recoveredValue1065 == 0) {
                              int recoveredValue1066 = (recoveredValue1058 + 1);
                              short recoveredValue1067 = (short)(recoveredValue1066);
                              short recoveredValue1068 = recoveredValue1067;
                              int recoveredValue1069 = (int)(recoveredValue1057);
                              int recoveredValue1070 = (int)(recoveredValue1068);
                              int recoveredValue1071 = (int)(recoveredValue1067);
                              recoveredValue1057 = recoveredValue1069;
                              recoveredValue1058 = recoveredValue1070;
                              recoveredValue1059 = recoveredValue1071;
                              continue looprecoveredValue1060;
                           } else {
                              switch ((int)(recoveredValue1063)) {
                                 case 16: {
                                 int recoveredValue1072 = (int)(recoveredValue1057);
                                 com.spire.presentation.PortionFormatEx recoveredValue1073 = (com.spire.presentation.PortionFormatEx)(recoveredValue447);
                                 looprecoveredValue1074: while (true) {
                                    if (0 != 0) {
                                       int recoveredValue1075 = (int)(recoveredValue1072);
                                       com.spire.presentation.PortionFormatEx recoveredValue1076 = (com.spire.presentation.PortionFormatEx)(recoveredValue1073);
                                       recoveredValue1072 = recoveredValue1075;
                                       recoveredValue1073 = recoveredValue1076;
                                       continue looprecoveredValue1074;
                                    } else {
                                       int recoveredValue1077 = (recoveredValue98 + recoveredValue1072);
                                       int recoveredValue1078 = recoveredValue1072 + (2);
                                       short recoveredValue1079 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue1077));
                                       com.spire.presentation.TextFont recoveredValue1080 = this.spr_u215A__u3027_((com.spire.presentation.TextFont[])(arg0), (short)(recoveredValue1079));
                                       ((com.spire.presentation.PortionFormatEx)(recoveredValue1073)).setLatinFont((com.spire.presentation.TextFont)(recoveredValue1080));
                                       int recoveredValue1081 = (recoveredValue1058 + 1);
                                       short recoveredValue1082 = (short)(recoveredValue1081);
                                       short recoveredValue1083 = recoveredValue1082;
                                       int recoveredValue1084 = (int)(recoveredValue1078);
                                       int recoveredValue1085 = (int)(recoveredValue1083);
                                       int recoveredValue1086 = (int)(recoveredValue1082);
                                       recoveredValue1057 = recoveredValue1084;
                                       recoveredValue1058 = recoveredValue1085;
                                       recoveredValue1059 = recoveredValue1086;
                                       continue looprecoveredValue1060;
                                    }
                                 }
                                 }
                                 case 17: {
                                 int recoveredValue1087 = (recoveredValue98 + recoveredValue1057);
                                 int recoveredValue1088 = recoveredValue1057 + (2);
                                 short recoveredValue1089 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue1087));
                                 float recoveredValue1090 = (float)(recoveredValue1089);
                                 ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setFontHeight((float)(recoveredValue1090));
                                 int recoveredValue1091 = (recoveredValue1058 + 1);
                                 short recoveredValue1092 = (short)(recoveredValue1091);
                                 short recoveredValue1093 = recoveredValue1092;
                                 int recoveredValue1094 = (int)(recoveredValue1088);
                                 int recoveredValue1095 = (int)(recoveredValue1093);
                                 int recoveredValue1096 = (int)(recoveredValue1092);
                                 recoveredValue1057 = recoveredValue1094;
                                 recoveredValue1058 = recoveredValue1095;
                                 recoveredValue1059 = recoveredValue1096;
                                 continue looprecoveredValue1060;
                                 }
                                 case 18: {
                                 int recoveredValue1097 = recoveredValue1057 + (4);
                                 int recoveredValue1098 = (recoveredValue98 + recoveredValue1057);
                                 int recoveredValue1099 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue1098));
                                 int recoveredValue1100 = recoveredValue1099;
                                 long recoveredValue1101 = (long)(recoveredValue1100);
                                 long recoveredValue1102 = recoveredValue1101;
                                 long recoveredValue1103 = (recoveredValue1101 & 4294967295L);
                                 int recoveredValue1104 = (recoveredValue1103 > 4294967295L ? 1 : recoveredValue1103 == 4294967295L ? 0 : -1);
                                 joinrecoveredValue1105: {
                           if (recoveredValue1104 != 0) {
                                    long recoveredValue1106 = (recoveredValue1102 & 4294967295L);
                                    long recoveredValue1107 = (recoveredValue1106 & 4261412864L);
                                    int recoveredValue1108 = (recoveredValue1107 > 4261412864L ? 1 : recoveredValue1107 == 4261412864L ? 0 : -1);
                                    if (recoveredValue1108 != 0) {
                                       long recoveredValue1109 = (recoveredValue1102 & 4294967295L);
                                       long recoveredValue1110 = (recoveredValue1109 >> 24);
                                       int recoveredValue1111 = (int)(recoveredValue1110);
                                       byte recoveredValue1112 = (byte)(recoveredValue1111);
                                       byte recoveredValue1113 = recoveredValue1112;
                                       com.spire.presentation.drawing.FillFormat recoveredValue1114 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                       com.spire.presentation.drawing.FillFormatType recoveredValue1115 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                       ((com.spire.presentation.drawing.FillFormat)(recoveredValue1114)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1115));
                                       com.spire.presentation.drawing.FillFormat recoveredValue1116 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                       com.spire.presentation.drawing.ColorFormat recoveredValue1117 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1116)).getSolidColor();
                                       int recoveredValue1118 = (recoveredValue1113 & 255);
                                       int recoveredValue1119 = (recoveredValue1118 & 8);
                                       int recoveredValue1127;
                                       joinrecoveredValue1120: {
                                 if (recoveredValue1119 == 0) {
                                          int recoveredValue1121 = (recoveredValue1113 & 255);
                                          recoveredValue1127 = (int)(recoveredValue1121);
                                          break joinrecoveredValue1120;
                                       } else {
                                          long recoveredValue1123 = (recoveredValue1102 & 4294967295L);
                                          long recoveredValue1124 = (recoveredValue1123 & 65535L);
                                          int recoveredValue1125 = (int)(recoveredValue1124);
                                          recoveredValue1127 = (int)(recoveredValue1125);
                                          break joinrecoveredValue1120;
                                       }
                                       }
                                       com.spire.presentation.drawing.SchemeColor recoveredValue1128 = com.spire.presentation.packages.spronca.spr_u25A5__u2156_((int)(recoveredValue1127));
                                       ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1117)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue1128));
                                       
                                       break joinrecoveredValue1105;
                                    } else {
                                       long recoveredValue1130 = (recoveredValue1102 & 16777215L);
                                       long recoveredValue1131 = recoveredValue1130;
                                       com.spire.presentation.drawing.FillFormat recoveredValue1132 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                       com.spire.presentation.drawing.FillFormatType recoveredValue1133 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                       ((com.spire.presentation.drawing.FillFormat)(recoveredValue1132)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1133));
                                       com.spire.presentation.drawing.FillFormat recoveredValue1134 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                       com.spire.presentation.drawing.ColorFormat recoveredValue1135 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1134)).getSolidColor();
                                       com.spire.presentation.packages.sprmqja recoveredValue1136 = com.spire.presentation.packages.spraqaa.spr_u252D__u25A5_((long)(recoveredValue1131));
                                       ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1135)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue1136));
                                       
                                       break joinrecoveredValue1105;
                                    }
                                 } else {
                                    com.spire.presentation.drawing.FillFormat recoveredValue1138 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                    com.spire.presentation.drawing.FillFormatType recoveredValue1139 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                    ((com.spire.presentation.drawing.FillFormat)(recoveredValue1138)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1139));
                                    com.spire.presentation.drawing.FillFormat recoveredValue1140 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                    com.spire.presentation.drawing.ColorFormat recoveredValue1141 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1140)).getSolidColor();
                                    com.spire.presentation.drawing.SchemeColor recoveredValue1142 = com.spire.presentation.packages.spronca.spr_u25A5__u2156_((int)(3));
                                    ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1141)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue1142));
                                    
                                    break joinrecoveredValue1105;
                                 }
                                 }
                                 int recoveredValue1144 = (recoveredValue1058 + 1);
                                 short recoveredValue1145 = (short)(recoveredValue1144);
                                 short recoveredValue1146 = recoveredValue1145;
                                 int recoveredValue1147 = (int)(recoveredValue1097);
                                 int recoveredValue1148 = (int)(recoveredValue1146);
                                 int recoveredValue1149 = (int)(recoveredValue1145);
                                 recoveredValue1057 = recoveredValue1147;
                                 recoveredValue1058 = recoveredValue1148;
                                 recoveredValue1059 = recoveredValue1149;
                                 continue looprecoveredValue1060;
                                 }
                                 case 19: {
                                 int recoveredValue1150 = (recoveredValue98 + recoveredValue1057);
                                 int recoveredValue1151 = recoveredValue1057 + (2);
                                 short recoveredValue1152 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue1150));
                                 float recoveredValue1153 = (float)(recoveredValue1152);
                                 ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setScriptDistance((float)(recoveredValue1153));
                                 int recoveredValue1154 = (recoveredValue1058 + 1);
                                 short recoveredValue1155 = (short)(recoveredValue1154);
                                 short recoveredValue1156 = recoveredValue1155;
                                 int recoveredValue1157 = (int)(recoveredValue1151);
                                 int recoveredValue1158 = (int)(recoveredValue1156);
                                 int recoveredValue1159 = (int)(recoveredValue1155);
                                 recoveredValue1057 = recoveredValue1157;
                                 recoveredValue1058 = recoveredValue1158;
                                 recoveredValue1059 = recoveredValue1159;
                                 continue looprecoveredValue1060;
                                 }
                                 case 20: default: {
                                 int recoveredValue1160 = recoveredValue1057 + (2);
                                 int recoveredValue1161 = (recoveredValue1058 + 1);
                                 short recoveredValue1162 = (short)(recoveredValue1161);
                                 short recoveredValue1163 = recoveredValue1162;
                                 int recoveredValue1164 = (int)(recoveredValue1160);
                                 int recoveredValue1165 = (int)(recoveredValue1163);
                                 int recoveredValue1166 = (int)(recoveredValue1162);
                                 recoveredValue1057 = recoveredValue1164;
                                 recoveredValue1058 = recoveredValue1165;
                                 recoveredValue1059 = recoveredValue1166;
                                 continue looprecoveredValue1060;
                                 }
                                 case 21: {
                                 int recoveredValue1167 = (recoveredValue98 + recoveredValue1057);
                                 int recoveredValue1168 = recoveredValue1057 + (2);
                                 short recoveredValue1169 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue1167));
                                 com.spire.presentation.TextFont recoveredValue1170 = this.spr_u215A__u3027_((com.spire.presentation.TextFont[])(arg0), (short)(recoveredValue1169));
                                 ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setEastAsianFont((com.spire.presentation.TextFont)(recoveredValue1170));
                                 int recoveredValue1171 = (recoveredValue1058 + 1);
                                 short recoveredValue1172 = (short)(recoveredValue1171);
                                 short recoveredValue1173 = recoveredValue1172;
                                 int recoveredValue1174 = (int)(recoveredValue1168);
                                 int recoveredValue1175 = (int)(recoveredValue1173);
                                 int recoveredValue1176 = (int)(recoveredValue1172);
                                 recoveredValue1057 = recoveredValue1174;
                                 recoveredValue1058 = recoveredValue1175;
                                 recoveredValue1059 = recoveredValue1176;
                                 continue looprecoveredValue1060;
                                 }
                                 case 22: {
                                 int recoveredValue1177 = recoveredValue1057 + (2);
                                 int recoveredValue1178 = (recoveredValue1058 + 1);
                                 short recoveredValue1179 = (short)(recoveredValue1178);
                                 short recoveredValue1180 = recoveredValue1179;
                                 int recoveredValue1181 = (int)(recoveredValue1177);
                                 int recoveredValue1182 = (int)(recoveredValue1180);
                                 int recoveredValue1183 = (int)(recoveredValue1179);
                                 recoveredValue1057 = recoveredValue1181;
                                 recoveredValue1058 = recoveredValue1182;
                                 recoveredValue1059 = recoveredValue1183;
                                 continue looprecoveredValue1060;
                                 }
                                 case 23: {
                                 int recoveredValue1184 = (recoveredValue98 + recoveredValue1057);
                                 int recoveredValue1185 = recoveredValue1057 + (2);
                                 short recoveredValue1186 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue1184));
                                 com.spire.presentation.TextFont recoveredValue1187 = this.spr_u215A__u3027_((com.spire.presentation.TextFont[])(arg0), (short)(recoveredValue1186));
                                 ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setSymbolFont((com.spire.presentation.TextFont)(recoveredValue1187));
                                 int recoveredValue1188 = (recoveredValue1058 + 1);
                                 short recoveredValue1189 = (short)(recoveredValue1188);
                                 short recoveredValue1190 = recoveredValue1189;
                                 int recoveredValue1191 = (int)(recoveredValue1185);
                                 int recoveredValue1192 = (int)(recoveredValue1190);
                                 int recoveredValue1193 = (int)(recoveredValue1189);
                                 recoveredValue1057 = recoveredValue1191;
                                 recoveredValue1058 = recoveredValue1192;
                                 recoveredValue1059 = recoveredValue1193;
                                 continue looprecoveredValue1060;
                                 }
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue1196 = (recoveredValue439 + recoveredValue467);
                     int recoveredValue1197 = recoveredValue1196;
                     joinrecoveredValue1198: {
               if (recoveredValue672 == 0) {
                        joinrecoveredValue1199: {
                  if (recoveredValue678 == 0) {
                           
                           break joinrecoveredValue1199;
                        } else {
                           
                           break joinrecoveredValue1199;
                        }
                        }
                        
                        break joinrecoveredValue1198;
                     } else {
                        com.spire.presentation.drawing.OuterShadowEffect recoveredValue1204 = new com.spire.presentation.drawing.OuterShadowEffect();
                        com.spire.presentation.drawing.OuterShadowEffect recoveredValue1205 = recoveredValue1204;
                        ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1205)).setBlurRadius((double)(3.0D));
                        ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1205)).setDistance((double)(3.0D));
                        ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1204)).setDirection((float)(45.0F));
                        com.spire.presentation.RectangleAlignment recoveredValue1206 = com.spire.presentation.RectangleAlignment.TOP_LEFT;
                        ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1205)).setRectangleAlign((com.spire.presentation.RectangleAlignment)(recoveredValue1206));
                        com.spire.presentation.drawing.ColorFormat recoveredValue1207 = ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1204)).getColorFormat();
                        com.spire.presentation.drawing.FillFormat recoveredValue1208 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                        com.spire.presentation.drawing.FillFormatType recoveredValue1209 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1208)).spr_u00B6_;
                        com.spire.presentation.drawing.FillFormatType recoveredValue1210 = com.spire.presentation.drawing.FillFormatType.SOLID;
                        com.spire.presentation.packages.sprmqja recoveredValue1224;
                        joinrecoveredValue1211: {
                  if (((java.lang.Object)(recoveredValue1209)) != ((java.lang.Object)(recoveredValue1210))) {
                           com.spire.presentation.packages.sprmqja recoveredValue1212 = com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_();
                           recoveredValue1224 = (com.spire.presentation.packages.sprmqja)(recoveredValue1212);
                           break joinrecoveredValue1211;
                        } else {
                           com.spire.presentation.drawing.FillFormat recoveredValue1214 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                           com.spire.presentation.drawing.ColorFormat recoveredValue1215 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1214)).getSolidColor();
                           com.spire.presentation.packages.sprmqja recoveredValue1216 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1215)).spr_u2121__u2539_();
                           float recoveredValue1217 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1216)).spr_u25D1__u2508_();
                           double recoveredValue1218 = (double)(recoveredValue1217);
                           int recoveredValue1219 = (recoveredValue1218 > 0.5D ? 1 : recoveredValue1218 == 0.5D ? 0 : -1);
                           if (recoveredValue1219 <= 0) {
                              com.spire.presentation.packages.sprmqja recoveredValue1220 = com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_();
                              recoveredValue1224 = (com.spire.presentation.packages.sprmqja)(recoveredValue1220);
                              break joinrecoveredValue1211;
                           } else {
                              com.spire.presentation.packages.sprmqja recoveredValue1222 = com.spire.presentation.packages.sprmqja.spr_u254B__u25A1_();
                              recoveredValue1224 = (com.spire.presentation.packages.sprmqja)(recoveredValue1222);
                              break joinrecoveredValue1211;
                           }
                        }
                        }
                        ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1207)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue1224));
                        com.spire.presentation.drawing.EffectDag recoveredValue1225 = ((com.spire.presentation.PortionEx)(recoveredValue445)).getEffectDag();
                        ((com.spire.presentation.drawing.EffectDag)(recoveredValue1225)).setOuterShadowEffect((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1205));
                        
                        break joinrecoveredValue1198;
                     }
                     }
                     if (recoveredValue1197 < recoveredValue105) {
                        int recoveredValue1227 = (int)(recoveredValue1194);
                        int recoveredValue1228 = (int)(recoveredValue1197);
                        int recoveredValue1229 = (int)(recoveredValue664);
                        int recoveredValue1230 = (int)(recoveredValue459);
                        recoveredValue438 = recoveredValue1227;
                        recoveredValue439 = recoveredValue1228;
                        recoveredValue440 = recoveredValue1229;
                        recoveredValue441 = recoveredValue1230;
                        continue looprecoveredValue442;
                     } else {
                        recoveredValue1413 = (int)(recoveredValue1194);
      recoveredValue1414 = (int)(recoveredValue467);
      recoveredValue1415 = (int)(recoveredValue1197);
      recoveredValue1416 = (int)(recoveredValue664);
      recoveredValue1417 = (int)(recoveredValue1195);
      recoveredValue1418 = (int)(recoveredValue459);
      recoveredValue1419 = (com.spire.presentation.PortionEx)(recoveredValue445);
      recoveredValue1420 = (com.spire.presentation.PortionFormatEx)(recoveredValue447);
      recoveredValue1421 = (int)(recoveredValue468);
      recoveredValue1422 = (int)(recoveredValue474);
      recoveredValue1423 = (int)(recoveredValue672);
      recoveredValue1424 = (int)(recoveredValue678);
      recoveredValue1425 = (short[])(recoveredValue1054);
                        break loopExitrecoveredValue437;
                     }
                     }
                     default: {
                     java.lang.Integer recoveredValue1232 = java.lang.Integer.valueOf((int)(recoveredValue664));
                     int recoveredValue1233 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue436), (java.lang.Object)(recoveredValue1232));
                     short[] recoveredValue1234 = new short[16];
                     recoveredValue1234[0] = (short)(16);
                     recoveredValue1234[1] = (short)(21);
                     recoveredValue1234[2] = (short)(22);
                     recoveredValue1234[3] = (short)(23);
                     recoveredValue1234[4] = (short)(17);
                     recoveredValue1234[5] = (short)(18);
                     recoveredValue1234[6] = (short)(19);
                     recoveredValue1234[7] = (short)(20);
                     recoveredValue1234[8] = (short)(24);
                     recoveredValue1234[9] = (short)(25);
                     recoveredValue1234[10] = (short)(26);
                     recoveredValue1234[11] = (short)(27);
                     recoveredValue1234[12] = (short)(28);
                     recoveredValue1234[13] = (short)(29);
                     recoveredValue1234[14] = (short)(30);
                     recoveredValue1234[15] = (short)(31);
                     short[] recoveredValue1235 = recoveredValue1234;
                     int recoveredValue1236 = 0;
                     int recoveredValue1238 = (int)(recoveredValue662);
                     int recoveredValue1239 = (int)(recoveredValue1236);
                     int recoveredValue1240 = (int)(recoveredValue1236);
                     int recoveredValue1375;
                     int recoveredValue1376;
                     loopExitrecoveredValue1237: {
               looprecoveredValue1241: while (true) {
                        if (recoveredValue1240 >= 16) {
                           recoveredValue1375 = (int)(recoveredValue1238);
               recoveredValue1376 = (int)(recoveredValue1239);
                           break loopExitrecoveredValue1237;
                        } else {
                           short recoveredValue1243 = recoveredValue1235[recoveredValue1239];
                           short recoveredValue1244 = recoveredValue1243;
                           int recoveredValue1245 = (1 << recoveredValue1244);
                           int recoveredValue1246 = (recoveredValue474 & recoveredValue1245);
                           if (recoveredValue1246 == 0) {
                              int recoveredValue1247 = (recoveredValue1239 + 1);
                              short recoveredValue1248 = (short)(recoveredValue1247);
                              short recoveredValue1249 = recoveredValue1248;
                              int recoveredValue1250 = (int)(recoveredValue1238);
                              int recoveredValue1251 = (int)(recoveredValue1249);
                              int recoveredValue1252 = (int)(recoveredValue1248);
                              recoveredValue1238 = recoveredValue1250;
                              recoveredValue1239 = recoveredValue1251;
                              recoveredValue1240 = recoveredValue1252;
                              continue looprecoveredValue1241;
                           } else {
                              switch ((int)(recoveredValue1244)) {
                                 case 16: {
                                 int recoveredValue1253 = (int)(recoveredValue1238);
                                 com.spire.presentation.PortionFormatEx recoveredValue1254 = (com.spire.presentation.PortionFormatEx)(recoveredValue447);
                                 looprecoveredValue1255: while (true) {
                                    if (0 != 0) {
                                       int recoveredValue1256 = (int)(recoveredValue1253);
                                       com.spire.presentation.PortionFormatEx recoveredValue1257 = (com.spire.presentation.PortionFormatEx)(recoveredValue1254);
                                       recoveredValue1253 = recoveredValue1256;
                                       recoveredValue1254 = recoveredValue1257;
                                       continue looprecoveredValue1255;
                                    } else {
                                       int recoveredValue1258 = (recoveredValue98 + recoveredValue1253);
                                       int recoveredValue1259 = recoveredValue1253 + (2);
                                       short recoveredValue1260 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue1258));
                                       com.spire.presentation.TextFont recoveredValue1261 = this.spr_u215A__u3027_((com.spire.presentation.TextFont[])(arg0), (short)(recoveredValue1260));
                                       ((com.spire.presentation.PortionFormatEx)(recoveredValue1254)).setLatinFont((com.spire.presentation.TextFont)(recoveredValue1261));
                                       int recoveredValue1262 = (recoveredValue1239 + 1);
                                       short recoveredValue1263 = (short)(recoveredValue1262);
                                       short recoveredValue1264 = recoveredValue1263;
                                       int recoveredValue1265 = (int)(recoveredValue1259);
                                       int recoveredValue1266 = (int)(recoveredValue1264);
                                       int recoveredValue1267 = (int)(recoveredValue1263);
                                       recoveredValue1238 = recoveredValue1265;
                                       recoveredValue1239 = recoveredValue1266;
                                       recoveredValue1240 = recoveredValue1267;
                                       continue looprecoveredValue1241;
                                    }
                                 }
                                 }
                                 case 17: {
                                 int recoveredValue1268 = (recoveredValue98 + recoveredValue1238);
                                 int recoveredValue1269 = recoveredValue1238 + (2);
                                 short recoveredValue1270 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue1268));
                                 float recoveredValue1271 = (float)(recoveredValue1270);
                                 ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setFontHeight((float)(recoveredValue1271));
                                 int recoveredValue1272 = (recoveredValue1239 + 1);
                                 short recoveredValue1273 = (short)(recoveredValue1272);
                                 short recoveredValue1274 = recoveredValue1273;
                                 int recoveredValue1275 = (int)(recoveredValue1269);
                                 int recoveredValue1276 = (int)(recoveredValue1274);
                                 int recoveredValue1277 = (int)(recoveredValue1273);
                                 recoveredValue1238 = recoveredValue1275;
                                 recoveredValue1239 = recoveredValue1276;
                                 recoveredValue1240 = recoveredValue1277;
                                 continue looprecoveredValue1241;
                                 }
                                 case 18: {
                                 int recoveredValue1278 = recoveredValue1238 + (4);
                                 int recoveredValue1279 = (recoveredValue98 + recoveredValue1238);
                                 int recoveredValue1280 = com.spire.presentation.packages.sprtxaa.spr_u251C__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue1279));
                                 int recoveredValue1281 = recoveredValue1280;
                                 long recoveredValue1282 = (long)(recoveredValue1281);
                                 long recoveredValue1283 = recoveredValue1282;
                                 long recoveredValue1284 = (recoveredValue1282 & 4294967295L);
                                 int recoveredValue1285 = (recoveredValue1284 > 4294967295L ? 1 : recoveredValue1284 == 4294967295L ? 0 : -1);
                                 joinrecoveredValue1286: {
                           if (recoveredValue1285 != 0) {
                                    long recoveredValue1287 = (recoveredValue1283 & 4294967295L);
                                    long recoveredValue1288 = (recoveredValue1287 & 4261412864L);
                                    int recoveredValue1289 = (recoveredValue1288 > 4261412864L ? 1 : recoveredValue1288 == 4261412864L ? 0 : -1);
                                    if (recoveredValue1289 != 0) {
                                       long recoveredValue1290 = (recoveredValue1283 & 4294967295L);
                                       long recoveredValue1291 = (recoveredValue1290 >> 24);
                                       int recoveredValue1292 = (int)(recoveredValue1291);
                                       byte recoveredValue1293 = (byte)(recoveredValue1292);
                                       byte recoveredValue1294 = recoveredValue1293;
                                       com.spire.presentation.drawing.FillFormat recoveredValue1295 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                       com.spire.presentation.drawing.FillFormatType recoveredValue1296 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                       ((com.spire.presentation.drawing.FillFormat)(recoveredValue1295)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1296));
                                       com.spire.presentation.drawing.FillFormat recoveredValue1297 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                       com.spire.presentation.drawing.ColorFormat recoveredValue1298 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1297)).getSolidColor();
                                       int recoveredValue1299 = (recoveredValue1294 & 255);
                                       int recoveredValue1300 = (recoveredValue1299 & 8);
                                       int recoveredValue1308;
                                       joinrecoveredValue1301: {
                                 if (recoveredValue1300 == 0) {
                                          int recoveredValue1302 = (recoveredValue1294 & 255);
                                          recoveredValue1308 = (int)(recoveredValue1302);
                                          break joinrecoveredValue1301;
                                       } else {
                                          long recoveredValue1304 = (recoveredValue1283 & 4294967295L);
                                          long recoveredValue1305 = (recoveredValue1304 & 65535L);
                                          int recoveredValue1306 = (int)(recoveredValue1305);
                                          recoveredValue1308 = (int)(recoveredValue1306);
                                          break joinrecoveredValue1301;
                                       }
                                       }
                                       com.spire.presentation.drawing.SchemeColor recoveredValue1309 = com.spire.presentation.packages.spronca.spr_u25A5__u2156_((int)(recoveredValue1308));
                                       ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1298)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue1309));
                                       
                                       break joinrecoveredValue1286;
                                    } else {
                                       long recoveredValue1311 = (recoveredValue1283 & 16777215L);
                                       long recoveredValue1312 = recoveredValue1311;
                                       com.spire.presentation.drawing.FillFormat recoveredValue1313 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                       com.spire.presentation.drawing.FillFormatType recoveredValue1314 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                       ((com.spire.presentation.drawing.FillFormat)(recoveredValue1313)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1314));
                                       com.spire.presentation.drawing.FillFormat recoveredValue1315 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                       com.spire.presentation.drawing.ColorFormat recoveredValue1316 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1315)).getSolidColor();
                                       com.spire.presentation.packages.sprmqja recoveredValue1317 = com.spire.presentation.packages.spraqaa.spr_u252D__u25A5_((long)(recoveredValue1312));
                                       ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1316)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue1317));
                                       
                                       break joinrecoveredValue1286;
                                    }
                                 } else {
                                    com.spire.presentation.drawing.FillFormat recoveredValue1319 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                    com.spire.presentation.drawing.FillFormatType recoveredValue1320 = com.spire.presentation.drawing.FillFormatType.SOLID;
                                    ((com.spire.presentation.drawing.FillFormat)(recoveredValue1319)).setFillType((com.spire.presentation.drawing.FillFormatType)(recoveredValue1320));
                                    com.spire.presentation.drawing.FillFormat recoveredValue1321 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                                    com.spire.presentation.drawing.ColorFormat recoveredValue1322 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1321)).getSolidColor();
                                    com.spire.presentation.drawing.SchemeColor recoveredValue1323 = com.spire.presentation.packages.spronca.spr_u25A5__u2156_((int)(3));
                                    ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1322)).setSchemeColor((com.spire.presentation.drawing.SchemeColor)(recoveredValue1323));
                                    
                                    break joinrecoveredValue1286;
                                 }
                                 }
                                 int recoveredValue1325 = (recoveredValue1239 + 1);
                                 short recoveredValue1326 = (short)(recoveredValue1325);
                                 short recoveredValue1327 = recoveredValue1326;
                                 int recoveredValue1328 = (int)(recoveredValue1278);
                                 int recoveredValue1329 = (int)(recoveredValue1327);
                                 int recoveredValue1330 = (int)(recoveredValue1326);
                                 recoveredValue1238 = recoveredValue1328;
                                 recoveredValue1239 = recoveredValue1329;
                                 recoveredValue1240 = recoveredValue1330;
                                 continue looprecoveredValue1241;
                                 }
                                 case 19: {
                                 int recoveredValue1331 = (recoveredValue98 + recoveredValue1238);
                                 int recoveredValue1332 = recoveredValue1238 + (2);
                                 short recoveredValue1333 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue1331));
                                 float recoveredValue1334 = (float)(recoveredValue1333);
                                 ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setScriptDistance((float)(recoveredValue1334));
                                 int recoveredValue1335 = (recoveredValue1239 + 1);
                                 short recoveredValue1336 = (short)(recoveredValue1335);
                                 short recoveredValue1337 = recoveredValue1336;
                                 int recoveredValue1338 = (int)(recoveredValue1332);
                                 int recoveredValue1339 = (int)(recoveredValue1337);
                                 int recoveredValue1340 = (int)(recoveredValue1336);
                                 recoveredValue1238 = recoveredValue1338;
                                 recoveredValue1239 = recoveredValue1339;
                                 recoveredValue1240 = recoveredValue1340;
                                 continue looprecoveredValue1241;
                                 }
                                 case 20: default: {
                                 int recoveredValue1341 = recoveredValue1238 + (2);
                                 int recoveredValue1342 = (recoveredValue1239 + 1);
                                 short recoveredValue1343 = (short)(recoveredValue1342);
                                 short recoveredValue1344 = recoveredValue1343;
                                 int recoveredValue1345 = (int)(recoveredValue1341);
                                 int recoveredValue1346 = (int)(recoveredValue1344);
                                 int recoveredValue1347 = (int)(recoveredValue1343);
                                 recoveredValue1238 = recoveredValue1345;
                                 recoveredValue1239 = recoveredValue1346;
                                 recoveredValue1240 = recoveredValue1347;
                                 continue looprecoveredValue1241;
                                 }
                                 case 21: {
                                 int recoveredValue1348 = (recoveredValue98 + recoveredValue1238);
                                 int recoveredValue1349 = recoveredValue1238 + (2);
                                 short recoveredValue1350 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue1348));
                                 com.spire.presentation.TextFont recoveredValue1351 = this.spr_u215A__u3027_((com.spire.presentation.TextFont[])(arg0), (short)(recoveredValue1350));
                                 ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setEastAsianFont((com.spire.presentation.TextFont)(recoveredValue1351));
                                 int recoveredValue1352 = (recoveredValue1239 + 1);
                                 short recoveredValue1353 = (short)(recoveredValue1352);
                                 short recoveredValue1354 = recoveredValue1353;
                                 int recoveredValue1355 = (int)(recoveredValue1349);
                                 int recoveredValue1356 = (int)(recoveredValue1354);
                                 int recoveredValue1357 = (int)(recoveredValue1353);
                                 recoveredValue1238 = recoveredValue1355;
                                 recoveredValue1239 = recoveredValue1356;
                                 recoveredValue1240 = recoveredValue1357;
                                 continue looprecoveredValue1241;
                                 }
                                 case 22: {
                                 int recoveredValue1358 = recoveredValue1238 + (2);
                                 int recoveredValue1359 = (recoveredValue1239 + 1);
                                 short recoveredValue1360 = (short)(recoveredValue1359);
                                 short recoveredValue1361 = recoveredValue1360;
                                 int recoveredValue1362 = (int)(recoveredValue1358);
                                 int recoveredValue1363 = (int)(recoveredValue1361);
                                 int recoveredValue1364 = (int)(recoveredValue1360);
                                 recoveredValue1238 = recoveredValue1362;
                                 recoveredValue1239 = recoveredValue1363;
                                 recoveredValue1240 = recoveredValue1364;
                                 continue looprecoveredValue1241;
                                 }
                                 case 23: {
                                 int recoveredValue1365 = (recoveredValue98 + recoveredValue1238);
                                 int recoveredValue1366 = recoveredValue1238 + (2);
                                 short recoveredValue1367 = com.spire.presentation.packages.sprtxaa.spr_u21C6__u25A5_((byte[])(recoveredValue97), (int)(recoveredValue1365));
                                 com.spire.presentation.TextFont recoveredValue1368 = this.spr_u215A__u3027_((com.spire.presentation.TextFont[])(arg0), (short)(recoveredValue1367));
                                 ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).setSymbolFont((com.spire.presentation.TextFont)(recoveredValue1368));
                                 int recoveredValue1369 = (recoveredValue1239 + 1);
                                 short recoveredValue1370 = (short)(recoveredValue1369);
                                 short recoveredValue1371 = recoveredValue1370;
                                 int recoveredValue1372 = (int)(recoveredValue1366);
                                 int recoveredValue1373 = (int)(recoveredValue1371);
                                 int recoveredValue1374 = (int)(recoveredValue1370);
                                 recoveredValue1238 = recoveredValue1372;
                                 recoveredValue1239 = recoveredValue1373;
                                 recoveredValue1240 = recoveredValue1374;
                                 continue looprecoveredValue1241;
                                 }
                              }
                           }
                        }
                     }
                     }
                     int recoveredValue1377 = (recoveredValue439 + recoveredValue467);
                     int recoveredValue1378 = recoveredValue1377;
                     joinrecoveredValue1379: {
               if (recoveredValue672 == 0) {
                        joinrecoveredValue1380: {
                  if (recoveredValue678 == 0) {
                           
                           break joinrecoveredValue1380;
                        } else {
                           
                           break joinrecoveredValue1380;
                        }
                        }
                        
                        break joinrecoveredValue1379;
                     } else {
                        com.spire.presentation.drawing.OuterShadowEffect recoveredValue1385 = new com.spire.presentation.drawing.OuterShadowEffect();
                        com.spire.presentation.drawing.OuterShadowEffect recoveredValue1386 = recoveredValue1385;
                        ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1386)).setBlurRadius((double)(3.0D));
                        ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1386)).setDistance((double)(3.0D));
                        ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1385)).setDirection((float)(45.0F));
                        com.spire.presentation.RectangleAlignment recoveredValue1387 = com.spire.presentation.RectangleAlignment.TOP_LEFT;
                        ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1386)).setRectangleAlign((com.spire.presentation.RectangleAlignment)(recoveredValue1387));
                        com.spire.presentation.drawing.ColorFormat recoveredValue1388 = ((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1385)).getColorFormat();
                        com.spire.presentation.drawing.FillFormat recoveredValue1389 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                        com.spire.presentation.drawing.FillFormatType recoveredValue1390 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1389)).spr_u00B6_;
                        com.spire.presentation.drawing.FillFormatType recoveredValue1391 = com.spire.presentation.drawing.FillFormatType.SOLID;
                        com.spire.presentation.packages.sprmqja recoveredValue1405;
                        joinrecoveredValue1392: {
                  if (((java.lang.Object)(recoveredValue1390)) != ((java.lang.Object)(recoveredValue1391))) {
                           com.spire.presentation.packages.sprmqja recoveredValue1393 = com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_();
                           recoveredValue1405 = (com.spire.presentation.packages.sprmqja)(recoveredValue1393);
                           break joinrecoveredValue1392;
                        } else {
                           com.spire.presentation.drawing.FillFormat recoveredValue1395 = ((com.spire.presentation.PortionFormatEx)(recoveredValue447)).getFill();
                           com.spire.presentation.drawing.ColorFormat recoveredValue1396 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1395)).getSolidColor();
                           com.spire.presentation.packages.sprmqja recoveredValue1397 = ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1396)).spr_u2121__u2539_();
                           float recoveredValue1398 = ((com.spire.presentation.packages.sprmqja)(recoveredValue1397)).spr_u25D1__u2508_();
                           double recoveredValue1399 = (double)(recoveredValue1398);
                           int recoveredValue1400 = (recoveredValue1399 > 0.5D ? 1 : recoveredValue1399 == 0.5D ? 0 : -1);
                           if (recoveredValue1400 <= 0) {
                              com.spire.presentation.packages.sprmqja recoveredValue1401 = com.spire.presentation.packages.sprmqja.spr_u252C__u25A1_();
                              recoveredValue1405 = (com.spire.presentation.packages.sprmqja)(recoveredValue1401);
                              break joinrecoveredValue1392;
                           } else {
                              com.spire.presentation.packages.sprmqja recoveredValue1403 = com.spire.presentation.packages.sprmqja.spr_u254B__u25A1_();
                              recoveredValue1405 = (com.spire.presentation.packages.sprmqja)(recoveredValue1403);
                              break joinrecoveredValue1392;
                           }
                        }
                        }
                        ((com.spire.presentation.drawing.ColorFormat)(recoveredValue1388)).spr_u25A9__u00A7_((com.spire.presentation.packages.sprmqja)(recoveredValue1405));
                        com.spire.presentation.drawing.EffectDag recoveredValue1406 = ((com.spire.presentation.PortionEx)(recoveredValue445)).getEffectDag();
                        ((com.spire.presentation.drawing.EffectDag)(recoveredValue1406)).setOuterShadowEffect((com.spire.presentation.drawing.OuterShadowEffect)(recoveredValue1386));
                        
                        break joinrecoveredValue1379;
                     }
                     }
                     if (recoveredValue1378 < recoveredValue105) {
                        int recoveredValue1408 = (int)(recoveredValue1375);
                        int recoveredValue1409 = (int)(recoveredValue1378);
                        int recoveredValue1410 = (int)(recoveredValue664);
                        int recoveredValue1411 = (int)(recoveredValue459);
                        recoveredValue438 = recoveredValue1408;
                        recoveredValue439 = recoveredValue1409;
                        recoveredValue440 = recoveredValue1410;
                        recoveredValue441 = recoveredValue1411;
                        continue looprecoveredValue442;
                     } else {
                        recoveredValue1413 = (int)(recoveredValue1375);
      recoveredValue1414 = (int)(recoveredValue467);
      recoveredValue1415 = (int)(recoveredValue1378);
      recoveredValue1416 = (int)(recoveredValue664);
      recoveredValue1417 = (int)(recoveredValue1376);
      recoveredValue1418 = (int)(recoveredValue459);
      recoveredValue1419 = (com.spire.presentation.PortionEx)(recoveredValue445);
      recoveredValue1420 = (com.spire.presentation.PortionFormatEx)(recoveredValue447);
      recoveredValue1421 = (int)(recoveredValue468);
      recoveredValue1422 = (int)(recoveredValue474);
      recoveredValue1423 = (int)(recoveredValue672);
      recoveredValue1424 = (int)(recoveredValue678);
      recoveredValue1425 = (short[])(recoveredValue1235);
                        break loopExitrecoveredValue437;
                     }
                     }
                  }
               }
            }
            }
            int recoveredValue1426 = 0;
            int recoveredValue1427 = 0;
            int recoveredValue1428 = 0;
            java.lang.Object recoveredValue1429 = ((com.spire.presentation.packages.sprwvn)(recoveredValue111)).get((int)(recoveredValue1427));
            java.lang.Integer recoveredValue1430 = (java.lang.Integer)((java.lang.Object)(recoveredValue1429));
            int recoveredValue1431 = ((java.lang.Integer)(recoveredValue1430)).intValue();
            int recoveredValue1432 = recoveredValue1431;
            java.lang.Object recoveredValue1433 = ((com.spire.presentation.packages.sprwvn)(recoveredValue433)).get((int)(recoveredValue1428));
            java.lang.Integer recoveredValue1434 = (java.lang.Integer)((java.lang.Object)(recoveredValue1433));
            int recoveredValue1435 = ((java.lang.Integer)(recoveredValue1434)).intValue();
            int recoveredValue1436 = recoveredValue1435;
            java.lang.String recoveredValue1437 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
            int recoveredValue1438 = com.spire.presentation.packages.sprraia.spr_u2521__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue1437), (char[])(recoveredValue2));
            int recoveredValue1439 = recoveredValue1438;
            int recoveredValue1440 = 0;
            int recoveredValue1448;
            int recoveredValue1449;
            joinrecoveredValue1441: {
      if (recoveredValue1439 >= 0) {
               recoveredValue1448 = (int)(recoveredValue1439);
      recoveredValue1449 = (int)(recoveredValue1440);
               break joinrecoveredValue1441;
            } else {
               java.lang.String recoveredValue1443 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
               int recoveredValue1444 = ((java.lang.String)(recoveredValue1443)).length();
               int recoveredValue1445 = recoveredValue1444;
               int recoveredValue1446 = 1;
               recoveredValue1448 = (int)(recoveredValue1445);
      recoveredValue1449 = (int)(recoveredValue1446);
               break joinrecoveredValue1441;
            }
            }
            java.lang.Object recoveredValue1450 = ((com.spire.presentation.packages.sprwvn)(recoveredValue430)).get((int)(recoveredValue1428));
            com.spire.presentation.PortionEx recoveredValue1451 = (com.spire.presentation.PortionEx)((java.lang.Object)(recoveredValue1450));
            com.spire.presentation.PortionEx recoveredValue1452 = recoveredValue1451;
            com.spire.presentation.drawing.FillFormat recoveredValue1453 = ((com.spire.presentation.PortionEx)(recoveredValue1451)).getFill();
            boolean recoveredValue1454 = ((com.spire.presentation.drawing.FillFormat)(recoveredValue1453)).spr_u00AE_;
            joinrecoveredValue1455: {
      if ((recoveredValue1454 ? 1 : 0) != 1) {
               
               break joinrecoveredValue1455;
            } else {
               com.spire.presentation.drawing.FillFormat recoveredValue1457 = ((com.spire.presentation.PortionEx)(recoveredValue1452)).getFill();
               ((com.spire.presentation.drawing.FillFormat)(recoveredValue1457)).spr_u00AE_ = ((0 & 1) != 0);
               
               break joinrecoveredValue1455;
            }
            }
            java.lang.Object recoveredValue1459 = ((com.spire.presentation.packages.sprwvn)(recoveredValue436)).get((int)(recoveredValue1428));
            java.lang.Integer recoveredValue1460 = (java.lang.Integer)((java.lang.Object)(recoveredValue1459));
            int recoveredValue1461 = ((java.lang.Integer)(recoveredValue1460)).intValue();
            int recoveredValue1462 = recoveredValue1461;
            java.lang.Object recoveredValue1463 = ((com.spire.presentation.packages.sprwvn)(recoveredValue108)).get((int)(recoveredValue1427));
            com.spire.presentation.ParagraphEx recoveredValue1464 = (com.spire.presentation.ParagraphEx)((java.lang.Object)(recoveredValue1463));
            com.spire.presentation.ParagraphEx recoveredValue1465 = recoveredValue1464;
            int recoveredValue1466 = (int)(recoveredValue1462);
            int recoveredValue1467 = (int)(recoveredValue1426);
            int recoveredValue1468 = (int)(recoveredValue1427);
            int recoveredValue1469 = (int)(recoveredValue1428);
            int recoveredValue1470 = (int)(recoveredValue1432);
            int recoveredValue1471 = (int)(recoveredValue1436);
            int recoveredValue1472 = (int)(recoveredValue1448);
            com.spire.presentation.PortionEx recoveredValue1473 = (com.spire.presentation.PortionEx)(recoveredValue1452);
            com.spire.presentation.ParagraphEx recoveredValue1474 = (com.spire.presentation.ParagraphEx)(recoveredValue1465);
            looprecoveredValue1475: while (true) {
               int recoveredValue1476 = (int)(recoveredValue1466);
               int recoveredValue1477 = (int)(recoveredValue1467);
               int recoveredValue1478 = (int)(recoveredValue1468);
               int recoveredValue1479 = (int)(recoveredValue1469);
               int recoveredValue1480 = (int)(recoveredValue1470);
               int recoveredValue1481 = (int)(recoveredValue1471);
               int recoveredValue1482 = (int)(recoveredValue1472);
               int recoveredValue1483 = (int)(recoveredValue1449);
               com.spire.presentation.PortionEx recoveredValue1484 = (com.spire.presentation.PortionEx)(recoveredValue1473);
               com.spire.presentation.ParagraphEx recoveredValue1485 = (com.spire.presentation.ParagraphEx)(recoveredValue1474);
               int recoveredValue1486 = (int)(recoveredValue1470);
               looprecoveredValue1487: while (true) {
                  if (recoveredValue1486 != 2147483647) {
                     if (recoveredValue1481 > recoveredValue1480) {
                        if (recoveredValue1480 > recoveredValue1482) {
                           joinrecoveredValue1488: {
                     if (recoveredValue1477 >= recoveredValue1482) {
                              
                              break joinrecoveredValue1488;
                           } else {
                              com.spire.presentation.PortionEx recoveredValue1491 = new com.spire.presentation.PortionEx((com.spire.presentation.PortionEx)(recoveredValue1484));
                              com.spire.presentation.PortionEx recoveredValue1492 = recoveredValue1491;
                              java.lang.String recoveredValue1493 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                              int recoveredValue1494 = (recoveredValue1482 - recoveredValue1477);
                              java.lang.String recoveredValue1495 = com.spire.presentation.packages.sprxbca.spr_u252A__u2590_((java.lang.String)(recoveredValue1493), (int)(recoveredValue1477), (int)(recoveredValue1494));
                              ((com.spire.presentation.PortionEx)(recoveredValue1492)).spr_u2523__u3180_((java.lang.String)(recoveredValue1495));
                              com.spire.presentation.collections.TextRangeCollection recoveredValue1496 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                              int recoveredValue1497 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1496)).append((com.spire.presentation.PortionEx)(recoveredValue1492));
                              
                              break joinrecoveredValue1488;
                           }
                           }
                           int recoveredValue1499 = (recoveredValue1482 + 1);
                           int recoveredValue1500 = recoveredValue1499;
                           com.spire.presentation.collections.TextRangeCollection recoveredValue1501 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                           int recoveredValue1502 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1501)).getCount();
                           joinrecoveredValue1503: {
                     if (recoveredValue1502 != 0) {
                              
                              break joinrecoveredValue1503;
                           } else {
                              com.spire.presentation.PortionEx recoveredValue1506 = new com.spire.presentation.PortionEx((com.spire.presentation.PortionEx)(recoveredValue1484));
                              com.spire.presentation.PortionEx recoveredValue1507 = recoveredValue1506;
                              com.spire.presentation.collections.TextRangeCollection recoveredValue1508 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                              int recoveredValue1509 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1508)).append((com.spire.presentation.PortionEx)(recoveredValue1507));
                              
                              break joinrecoveredValue1503;
                           }
                           }
                           com.spire.presentation.collections.ParagraphCollection recoveredValue1511 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u21C6_;
                           int recoveredValue1512 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue1511)).append((com.spire.presentation.ParagraphEx)(recoveredValue1485));
                           com.spire.presentation.packages.sprxbca.spr_u2476__u3028_((com.spire.presentation.ParagraphEx)(recoveredValue1485), (int)(recoveredValue1476), (com.spire.presentation.packages.sprmy)(arg1), (com.spire.presentation.packages.spridz)(arg3));
                           com.spire.presentation.TextParagraphProperties recoveredValue1513 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                           com.spire.presentation.TextBulletType recoveredValue1514 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue1513)).getTextTextBulletType();
                           com.spire.presentation.TextBulletType recoveredValue1515 = com.spire.presentation.TextBulletType.SYMBOL;
                           joinrecoveredValue1516: {
                     if (((java.lang.Object)(recoveredValue1514)) != ((java.lang.Object)(recoveredValue1515))) {
                              
                              break joinrecoveredValue1516;
                           } else {
                              com.spire.presentation.TextParagraphProperties recoveredValue1518 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                              char recoveredValue1519 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue1518)).getBulletChar();
                              if (recoveredValue1519 != 65535) {
                                 
                                 break joinrecoveredValue1516;
                              } else {
                                 com.spire.presentation.TextParagraphProperties recoveredValue1521 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                                 ((com.spire.presentation.TextParagraphProperties)(recoveredValue1521)).setBulletChar((char)((char)(8226)));
                                 
                                 break joinrecoveredValue1516;
                              }
                           }
                           }
                           com.spire.presentation.ParagraphEx recoveredValue1524 = new com.spire.presentation.ParagraphEx((com.spire.presentation.ParagraphEx)(recoveredValue1485));
                           com.spire.presentation.ParagraphEx recoveredValue1525 = recoveredValue1524;
                           com.spire.presentation.collections.TextRangeCollection recoveredValue1526 = ((com.spire.presentation.ParagraphEx)(recoveredValue1525)).getTextRanges();
                           ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1526)).clear();
                           if (recoveredValue1483 != 0) {
                              int recoveredValue1527 = 2147483647;
                              int recoveredValue1528 = (int)(recoveredValue1476);
                              int recoveredValue1529 = (int)(recoveredValue1500);
                              int recoveredValue1530 = (int)(recoveredValue1478);
                              int recoveredValue1531 = (int)(recoveredValue1479);
                              int recoveredValue1532 = (int)(recoveredValue1480);
                              int recoveredValue1533 = (int)(recoveredValue1481);
                              int recoveredValue1534 = (int)(recoveredValue1527);
                              int recoveredValue1535 = (int)(recoveredValue1483);
                              com.spire.presentation.PortionEx recoveredValue1536 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                              com.spire.presentation.ParagraphEx recoveredValue1537 = (com.spire.presentation.ParagraphEx)(recoveredValue1525);
                              int recoveredValue1538 = (int)(recoveredValue1480);
                              recoveredValue1476 = recoveredValue1528;
                              recoveredValue1477 = recoveredValue1529;
                              recoveredValue1478 = recoveredValue1530;
                              recoveredValue1479 = recoveredValue1531;
                              recoveredValue1480 = recoveredValue1532;
                              recoveredValue1481 = recoveredValue1533;
                              recoveredValue1482 = recoveredValue1534;
                              recoveredValue1483 = recoveredValue1535;
                              recoveredValue1484 = recoveredValue1536;
                              recoveredValue1485 = recoveredValue1537;
                              recoveredValue1486 = recoveredValue1538;
                              continue looprecoveredValue1487;
                           } else {
                              java.lang.String recoveredValue1539 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                              int recoveredValue1540 = ((java.lang.String)(recoveredValue1539)).length();
                              int recoveredValue1546;
                              joinrecoveredValue1541: {
                        if (recoveredValue1500 >= recoveredValue1540) {
                                 recoveredValue1546 = (int)(-1);
                                 break joinrecoveredValue1541;
                              } else {
                                 java.lang.String recoveredValue1543 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                 int recoveredValue1544 = com.spire.presentation.packages.sprraia.spr_u2516__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue1543), (char[])(recoveredValue2), (int)(recoveredValue1500));
                                 recoveredValue1546 = (int)(recoveredValue1544);
                                 break joinrecoveredValue1541;
                              }
                              }
                              int recoveredValue1547 = recoveredValue1546;
                              if (recoveredValue1547 >= 0) {
                                 int recoveredValue1548 = (int)(recoveredValue1476);
                                 int recoveredValue1549 = (int)(recoveredValue1500);
                                 int recoveredValue1550 = (int)(recoveredValue1478);
                                 int recoveredValue1551 = (int)(recoveredValue1479);
                                 int recoveredValue1552 = (int)(recoveredValue1480);
                                 int recoveredValue1553 = (int)(recoveredValue1481);
                                 int recoveredValue1554 = (int)(recoveredValue1547);
                                 com.spire.presentation.PortionEx recoveredValue1555 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                 com.spire.presentation.ParagraphEx recoveredValue1556 = (com.spire.presentation.ParagraphEx)(recoveredValue1525);
                                 recoveredValue1466 = recoveredValue1548;
                                 recoveredValue1467 = recoveredValue1549;
                                 recoveredValue1468 = recoveredValue1550;
                                 recoveredValue1469 = recoveredValue1551;
                                 recoveredValue1470 = recoveredValue1552;
                                 recoveredValue1471 = recoveredValue1553;
                                 recoveredValue1472 = recoveredValue1554;
                                 recoveredValue1473 = recoveredValue1555;
                                 recoveredValue1474 = recoveredValue1556;
                                 continue looprecoveredValue1475;
                              } else {
                                 java.lang.String recoveredValue1557 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                 int recoveredValue1558 = ((java.lang.String)(recoveredValue1557)).length();
                                 int recoveredValue1559 = recoveredValue1558;
                                 int recoveredValue1560 = 1;
                                 int recoveredValue1561 = (int)(recoveredValue1476);
                                 int recoveredValue1562 = (int)(recoveredValue1500);
                                 int recoveredValue1563 = (int)(recoveredValue1478);
                                 int recoveredValue1564 = (int)(recoveredValue1479);
                                 int recoveredValue1565 = (int)(recoveredValue1480);
                                 int recoveredValue1566 = (int)(recoveredValue1481);
                                 int recoveredValue1567 = (int)(recoveredValue1559);
                                 int recoveredValue1568 = (int)(recoveredValue1560);
                                 com.spire.presentation.PortionEx recoveredValue1569 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                 com.spire.presentation.ParagraphEx recoveredValue1570 = (com.spire.presentation.ParagraphEx)(recoveredValue1525);
                                 int recoveredValue1571 = (int)(recoveredValue1480);
                                 recoveredValue1476 = recoveredValue1561;
                                 recoveredValue1477 = recoveredValue1562;
                                 recoveredValue1478 = recoveredValue1563;
                                 recoveredValue1479 = recoveredValue1564;
                                 recoveredValue1480 = recoveredValue1565;
                                 recoveredValue1481 = recoveredValue1566;
                                 recoveredValue1482 = recoveredValue1567;
                                 recoveredValue1483 = recoveredValue1568;
                                 recoveredValue1484 = recoveredValue1569;
                                 recoveredValue1485 = recoveredValue1570;
                                 recoveredValue1486 = recoveredValue1571;
                                 continue looprecoveredValue1487;
                              }
                           }
                        } else {
                           int recoveredValue1572 = recoveredValue1478 + (1);
                           int recoveredValue1573 = ((com.spire.presentation.packages.sprwvn)(recoveredValue108)).size();
                           if (recoveredValue1572 >= recoveredValue1573) {
                              int recoveredValue1574 = 2147483647;
                              com.spire.presentation.ParagraphEx recoveredValue1576 = new com.spire.presentation.ParagraphEx((com.spire.presentation.ParagraphEx)(recoveredValue1485));
                              com.spire.presentation.ParagraphEx recoveredValue1577 = recoveredValue1576;
                              com.spire.presentation.collections.TextRangeCollection recoveredValue1578 = ((com.spire.presentation.ParagraphEx)(recoveredValue1577)).getTextRanges();
                              ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1578)).clear();
                              int recoveredValue1579 = (int)(recoveredValue1476);
                              int recoveredValue1580 = (int)(recoveredValue1477);
                              int recoveredValue1581 = (int)(recoveredValue1572);
                              int recoveredValue1582 = (int)(recoveredValue1479);
                              int recoveredValue1583 = (int)(recoveredValue1574);
                              int recoveredValue1584 = (int)(recoveredValue1481);
                              int recoveredValue1585 = (int)(recoveredValue1482);
                              int recoveredValue1586 = (int)(recoveredValue1483);
                              com.spire.presentation.PortionEx recoveredValue1587 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                              com.spire.presentation.ParagraphEx recoveredValue1588 = (com.spire.presentation.ParagraphEx)(recoveredValue1577);
                              int recoveredValue1589 = (int)(recoveredValue1574);
                              recoveredValue1476 = recoveredValue1579;
                              recoveredValue1477 = recoveredValue1580;
                              recoveredValue1478 = recoveredValue1581;
                              recoveredValue1479 = recoveredValue1582;
                              recoveredValue1480 = recoveredValue1583;
                              recoveredValue1481 = recoveredValue1584;
                              recoveredValue1482 = recoveredValue1585;
                              recoveredValue1483 = recoveredValue1586;
                              recoveredValue1484 = recoveredValue1587;
                              recoveredValue1485 = recoveredValue1588;
                              recoveredValue1486 = recoveredValue1589;
                              continue looprecoveredValue1487;
                           } else {
                              java.lang.Object recoveredValue1590 = ((com.spire.presentation.packages.sprwvn)(recoveredValue108)).get((int)(recoveredValue1572));
                              com.spire.presentation.ParagraphEx recoveredValue1591 = (com.spire.presentation.ParagraphEx)((java.lang.Object)(recoveredValue1590));
                              com.spire.presentation.ParagraphEx recoveredValue1592 = recoveredValue1591;
                              java.lang.Object recoveredValue1593 = ((com.spire.presentation.packages.sprwvn)(recoveredValue111)).get((int)(recoveredValue1572));
                              java.lang.Integer recoveredValue1594 = (java.lang.Integer)((java.lang.Object)(recoveredValue1593));
                              int recoveredValue1595 = ((java.lang.Integer)(recoveredValue1594)).intValue();
                              int recoveredValue1596 = (recoveredValue1480 + recoveredValue1595);
                              int recoveredValue1597 = recoveredValue1596;
                              int recoveredValue1598 = (int)(recoveredValue1476);
                              int recoveredValue1599 = (int)(recoveredValue1477);
                              int recoveredValue1600 = (int)(recoveredValue1572);
                              int recoveredValue1601 = (int)(recoveredValue1479);
                              int recoveredValue1602 = (int)(recoveredValue1597);
                              int recoveredValue1603 = (int)(recoveredValue1481);
                              int recoveredValue1604 = (int)(recoveredValue1482);
                              int recoveredValue1605 = (int)(recoveredValue1483);
                              com.spire.presentation.PortionEx recoveredValue1606 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                              com.spire.presentation.ParagraphEx recoveredValue1607 = (com.spire.presentation.ParagraphEx)(recoveredValue1592);
                              int recoveredValue1608 = (int)(recoveredValue1596);
                              recoveredValue1476 = recoveredValue1598;
                              recoveredValue1477 = recoveredValue1599;
                              recoveredValue1478 = recoveredValue1600;
                              recoveredValue1479 = recoveredValue1601;
                              recoveredValue1480 = recoveredValue1602;
                              recoveredValue1481 = recoveredValue1603;
                              recoveredValue1482 = recoveredValue1604;
                              recoveredValue1483 = recoveredValue1605;
                              recoveredValue1484 = recoveredValue1606;
                              recoveredValue1485 = recoveredValue1607;
                              recoveredValue1486 = recoveredValue1608;
                              continue looprecoveredValue1487;
                           }
                        }
                     } else {
                        if (recoveredValue1481 > recoveredValue1482) {
                           joinrecoveredValue1609: {
                     if (recoveredValue1477 >= recoveredValue1482) {
                              
                              break joinrecoveredValue1609;
                           } else {
                              com.spire.presentation.PortionEx recoveredValue1612 = new com.spire.presentation.PortionEx((com.spire.presentation.PortionEx)(recoveredValue1484));
                              com.spire.presentation.PortionEx recoveredValue1613 = recoveredValue1612;
                              java.lang.String recoveredValue1614 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                              int recoveredValue1615 = (recoveredValue1482 - recoveredValue1477);
                              java.lang.String recoveredValue1616 = com.spire.presentation.packages.sprxbca.spr_u252A__u2590_((java.lang.String)(recoveredValue1614), (int)(recoveredValue1477), (int)(recoveredValue1615));
                              ((com.spire.presentation.PortionEx)(recoveredValue1613)).spr_u2523__u3180_((java.lang.String)(recoveredValue1616));
                              com.spire.presentation.collections.TextRangeCollection recoveredValue1617 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                              int recoveredValue1618 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1617)).append((com.spire.presentation.PortionEx)(recoveredValue1613));
                              
                              break joinrecoveredValue1609;
                           }
                           }
                           int recoveredValue1620 = (recoveredValue1482 + 1);
                           int recoveredValue1621 = recoveredValue1620;
                           com.spire.presentation.collections.TextRangeCollection recoveredValue1622 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                           int recoveredValue1623 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1622)).getCount();
                           joinrecoveredValue1624: {
                     if (recoveredValue1623 != 0) {
                              
                              break joinrecoveredValue1624;
                           } else {
                              com.spire.presentation.PortionEx recoveredValue1627 = new com.spire.presentation.PortionEx((com.spire.presentation.PortionEx)(recoveredValue1484));
                              com.spire.presentation.PortionEx recoveredValue1628 = recoveredValue1627;
                              com.spire.presentation.collections.TextRangeCollection recoveredValue1629 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                              int recoveredValue1630 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1629)).append((com.spire.presentation.PortionEx)(recoveredValue1628));
                              
                              break joinrecoveredValue1624;
                           }
                           }
                           com.spire.presentation.collections.ParagraphCollection recoveredValue1632 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u21C6_;
                           int recoveredValue1633 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue1632)).append((com.spire.presentation.ParagraphEx)(recoveredValue1485));
                           com.spire.presentation.packages.sprxbca.spr_u2476__u3028_((com.spire.presentation.ParagraphEx)(recoveredValue1485), (int)(recoveredValue1476), (com.spire.presentation.packages.sprmy)(arg1), (com.spire.presentation.packages.spridz)(arg3));
                           com.spire.presentation.TextParagraphProperties recoveredValue1634 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                           com.spire.presentation.TextBulletType recoveredValue1635 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue1634)).getTextTextBulletType();
                           com.spire.presentation.TextBulletType recoveredValue1636 = com.spire.presentation.TextBulletType.SYMBOL;
                           joinrecoveredValue1637: {
                     if (((java.lang.Object)(recoveredValue1635)) != ((java.lang.Object)(recoveredValue1636))) {
                              
                              break joinrecoveredValue1637;
                           } else {
                              com.spire.presentation.TextParagraphProperties recoveredValue1639 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                              char recoveredValue1640 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue1639)).getBulletChar();
                              if (recoveredValue1640 != 65535) {
                                 
                                 break joinrecoveredValue1637;
                              } else {
                                 com.spire.presentation.TextParagraphProperties recoveredValue1642 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                                 ((com.spire.presentation.TextParagraphProperties)(recoveredValue1642)).setBulletChar((char)((char)(8226)));
                                 
                                 break joinrecoveredValue1637;
                              }
                           }
                           }
                           com.spire.presentation.ParagraphEx recoveredValue1645 = new com.spire.presentation.ParagraphEx((com.spire.presentation.ParagraphEx)(recoveredValue1485));
                           com.spire.presentation.ParagraphEx recoveredValue1646 = recoveredValue1645;
                           com.spire.presentation.collections.TextRangeCollection recoveredValue1647 = ((com.spire.presentation.ParagraphEx)(recoveredValue1646)).getTextRanges();
                           ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1647)).clear();
                           if (recoveredValue1483 != 0) {
                              int recoveredValue1648 = 2147483647;
                              int recoveredValue1649 = (int)(recoveredValue1476);
                              int recoveredValue1650 = (int)(recoveredValue1621);
                              int recoveredValue1651 = (int)(recoveredValue1478);
                              int recoveredValue1652 = (int)(recoveredValue1479);
                              int recoveredValue1653 = (int)(recoveredValue1480);
                              int recoveredValue1654 = (int)(recoveredValue1481);
                              int recoveredValue1655 = (int)(recoveredValue1648);
                              int recoveredValue1656 = (int)(recoveredValue1483);
                              com.spire.presentation.PortionEx recoveredValue1657 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                              com.spire.presentation.ParagraphEx recoveredValue1658 = (com.spire.presentation.ParagraphEx)(recoveredValue1646);
                              int recoveredValue1659 = (int)(recoveredValue1480);
                              recoveredValue1476 = recoveredValue1649;
                              recoveredValue1477 = recoveredValue1650;
                              recoveredValue1478 = recoveredValue1651;
                              recoveredValue1479 = recoveredValue1652;
                              recoveredValue1480 = recoveredValue1653;
                              recoveredValue1481 = recoveredValue1654;
                              recoveredValue1482 = recoveredValue1655;
                              recoveredValue1483 = recoveredValue1656;
                              recoveredValue1484 = recoveredValue1657;
                              recoveredValue1485 = recoveredValue1658;
                              recoveredValue1486 = recoveredValue1659;
                              continue looprecoveredValue1487;
                           } else {
                              java.lang.String recoveredValue1660 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                              int recoveredValue1661 = ((java.lang.String)(recoveredValue1660)).length();
                              int recoveredValue1667;
                              joinrecoveredValue1662: {
                        if (recoveredValue1621 >= recoveredValue1661) {
                                 recoveredValue1667 = (int)(-1);
                                 break joinrecoveredValue1662;
                              } else {
                                 java.lang.String recoveredValue1664 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                 int recoveredValue1665 = com.spire.presentation.packages.sprraia.spr_u2516__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue1664), (char[])(recoveredValue2), (int)(recoveredValue1621));
                                 recoveredValue1667 = (int)(recoveredValue1665);
                                 break joinrecoveredValue1662;
                              }
                              }
                              int recoveredValue1668 = recoveredValue1667;
                              if (recoveredValue1668 >= 0) {
                                 int recoveredValue1669 = (int)(recoveredValue1476);
                                 int recoveredValue1670 = (int)(recoveredValue1621);
                                 int recoveredValue1671 = (int)(recoveredValue1478);
                                 int recoveredValue1672 = (int)(recoveredValue1479);
                                 int recoveredValue1673 = (int)(recoveredValue1480);
                                 int recoveredValue1674 = (int)(recoveredValue1481);
                                 int recoveredValue1675 = (int)(recoveredValue1668);
                                 com.spire.presentation.PortionEx recoveredValue1676 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                 com.spire.presentation.ParagraphEx recoveredValue1677 = (com.spire.presentation.ParagraphEx)(recoveredValue1646);
                                 recoveredValue1466 = recoveredValue1669;
                                 recoveredValue1467 = recoveredValue1670;
                                 recoveredValue1468 = recoveredValue1671;
                                 recoveredValue1469 = recoveredValue1672;
                                 recoveredValue1470 = recoveredValue1673;
                                 recoveredValue1471 = recoveredValue1674;
                                 recoveredValue1472 = recoveredValue1675;
                                 recoveredValue1473 = recoveredValue1676;
                                 recoveredValue1474 = recoveredValue1677;
                                 continue looprecoveredValue1475;
                              } else {
                                 java.lang.String recoveredValue1678 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                 int recoveredValue1679 = ((java.lang.String)(recoveredValue1678)).length();
                                 int recoveredValue1680 = recoveredValue1679;
                                 int recoveredValue1681 = 1;
                                 int recoveredValue1682 = (int)(recoveredValue1476);
                                 int recoveredValue1683 = (int)(recoveredValue1621);
                                 int recoveredValue1684 = (int)(recoveredValue1478);
                                 int recoveredValue1685 = (int)(recoveredValue1479);
                                 int recoveredValue1686 = (int)(recoveredValue1480);
                                 int recoveredValue1687 = (int)(recoveredValue1481);
                                 int recoveredValue1688 = (int)(recoveredValue1680);
                                 int recoveredValue1689 = (int)(recoveredValue1681);
                                 com.spire.presentation.PortionEx recoveredValue1690 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                 com.spire.presentation.ParagraphEx recoveredValue1691 = (com.spire.presentation.ParagraphEx)(recoveredValue1646);
                                 int recoveredValue1692 = (int)(recoveredValue1480);
                                 recoveredValue1476 = recoveredValue1682;
                                 recoveredValue1477 = recoveredValue1683;
                                 recoveredValue1478 = recoveredValue1684;
                                 recoveredValue1479 = recoveredValue1685;
                                 recoveredValue1480 = recoveredValue1686;
                                 recoveredValue1481 = recoveredValue1687;
                                 recoveredValue1482 = recoveredValue1688;
                                 recoveredValue1483 = recoveredValue1689;
                                 recoveredValue1484 = recoveredValue1690;
                                 recoveredValue1485 = recoveredValue1691;
                                 recoveredValue1486 = recoveredValue1692;
                                 continue looprecoveredValue1487;
                              }
                           }
                        } else {
                           int recoveredValue1693 = (recoveredValue1481 - recoveredValue1477);
                           int recoveredValue1694 = recoveredValue1693;
                           joinrecoveredValue1695: {
                     if (recoveredValue1693 <= 0) {
                              
                              break joinrecoveredValue1695;
                           } else {
                              java.lang.String recoveredValue1697 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                              java.lang.String recoveredValue1698 = com.spire.presentation.packages.sprxbca.spr_u252A__u2590_((java.lang.String)(recoveredValue1697), (int)(recoveredValue1477), (int)(recoveredValue1694));
                              ((com.spire.presentation.PortionEx)(recoveredValue1484)).spr_u2523__u3180_((java.lang.String)(recoveredValue1698));
                              
                              break joinrecoveredValue1695;
                           }
                           }
                           int recoveredValue1700 = recoveredValue1479 + (1);
                           int recoveredValue1701 = recoveredValue1481;
                           java.lang.String recoveredValue1702 = ((com.spire.presentation.PortionEx)(recoveredValue1484)).spr_u2531__u3180_();
                           int recoveredValue1703 = ((java.lang.String)(recoveredValue1702)).length();
                           joinrecoveredValue1704: {
                     if (recoveredValue1703 <= 0) {
                              
                              break joinrecoveredValue1704;
                           } else {
                              com.spire.presentation.collections.TextRangeCollection recoveredValue1706 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                              int recoveredValue1707 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1706)).append((com.spire.presentation.PortionEx)(recoveredValue1484));
                              
                              break joinrecoveredValue1704;
                           }
                           }
                           int recoveredValue1709 = ((com.spire.presentation.packages.sprwvn)(recoveredValue430)).size();
                           if (recoveredValue1700 >= recoveredValue1709) {
                              int recoveredValue1710 = 2147483647;
                              int recoveredValue1711 = (int)(recoveredValue1476);
                              int recoveredValue1712 = (int)(recoveredValue1701);
                              int recoveredValue1713 = (int)(recoveredValue1478);
                              int recoveredValue1714 = (int)(recoveredValue1700);
                              int recoveredValue1715 = (int)(recoveredValue1480);
                              int recoveredValue1716 = (int)(recoveredValue1710);
                              int recoveredValue1717 = (int)(recoveredValue1482);
                              int recoveredValue1718 = (int)(recoveredValue1483);
                              com.spire.presentation.PortionEx recoveredValue1719 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                              com.spire.presentation.ParagraphEx recoveredValue1720 = (com.spire.presentation.ParagraphEx)(recoveredValue1485);
                              int recoveredValue1721 = (int)(recoveredValue1480);
                              recoveredValue1476 = recoveredValue1711;
                              recoveredValue1477 = recoveredValue1712;
                              recoveredValue1478 = recoveredValue1713;
                              recoveredValue1479 = recoveredValue1714;
                              recoveredValue1480 = recoveredValue1715;
                              recoveredValue1481 = recoveredValue1716;
                              recoveredValue1482 = recoveredValue1717;
                              recoveredValue1483 = recoveredValue1718;
                              recoveredValue1484 = recoveredValue1719;
                              recoveredValue1485 = recoveredValue1720;
                              recoveredValue1486 = recoveredValue1721;
                              continue looprecoveredValue1487;
                           } else {
                              java.lang.Object recoveredValue1722 = ((com.spire.presentation.packages.sprwvn)(recoveredValue433)).get((int)(recoveredValue1700));
                              java.lang.Integer recoveredValue1723 = (java.lang.Integer)((java.lang.Object)(recoveredValue1722));
                              int recoveredValue1724 = ((java.lang.Integer)(recoveredValue1723)).intValue();
                              int recoveredValue1725 = (recoveredValue1481 + recoveredValue1724);
                              int recoveredValue1726 = recoveredValue1725;
                              java.lang.Object recoveredValue1727 = ((com.spire.presentation.packages.sprwvn)(recoveredValue430)).get((int)(recoveredValue1700));
                              com.spire.presentation.PortionEx recoveredValue1728 = (com.spire.presentation.PortionEx)((java.lang.Object)(recoveredValue1727));
                              com.spire.presentation.PortionEx recoveredValue1729 = recoveredValue1728;
                              java.lang.Object recoveredValue1730 = ((com.spire.presentation.packages.sprwvn)(recoveredValue436)).get((int)(recoveredValue1700));
                              java.lang.Integer recoveredValue1731 = (java.lang.Integer)((java.lang.Object)(recoveredValue1730));
                              int recoveredValue1732 = ((java.lang.Integer)(recoveredValue1731)).intValue();
                              int recoveredValue1733 = recoveredValue1732;
                              int recoveredValue1734 = (int)(recoveredValue1733);
                              int recoveredValue1735 = (int)(recoveredValue1701);
                              int recoveredValue1736 = (int)(recoveredValue1478);
                              int recoveredValue1737 = (int)(recoveredValue1700);
                              int recoveredValue1738 = (int)(recoveredValue1480);
                              int recoveredValue1739 = (int)(recoveredValue1726);
                              int recoveredValue1740 = (int)(recoveredValue1482);
                              int recoveredValue1741 = (int)(recoveredValue1483);
                              com.spire.presentation.PortionEx recoveredValue1742 = (com.spire.presentation.PortionEx)(recoveredValue1729);
                              com.spire.presentation.ParagraphEx recoveredValue1743 = (com.spire.presentation.ParagraphEx)(recoveredValue1485);
                              int recoveredValue1744 = (int)(recoveredValue1480);
                              recoveredValue1476 = recoveredValue1734;
                              recoveredValue1477 = recoveredValue1735;
                              recoveredValue1478 = recoveredValue1736;
                              recoveredValue1479 = recoveredValue1737;
                              recoveredValue1480 = recoveredValue1738;
                              recoveredValue1481 = recoveredValue1739;
                              recoveredValue1482 = recoveredValue1740;
                              recoveredValue1483 = recoveredValue1741;
                              recoveredValue1484 = recoveredValue1742;
                              recoveredValue1485 = recoveredValue1743;
                              recoveredValue1486 = recoveredValue1744;
                              continue looprecoveredValue1487;
                           }
                        }
                     }
                  } else {
                     if (recoveredValue1481 != 2147483647) {
                        if (recoveredValue1481 > recoveredValue1480) {
                           if (recoveredValue1480 > recoveredValue1482) {
                              joinrecoveredValue1745: {
                        if (recoveredValue1477 >= recoveredValue1482) {
                                 
                                 break joinrecoveredValue1745;
                              } else {
                                 com.spire.presentation.PortionEx recoveredValue1748 = new com.spire.presentation.PortionEx((com.spire.presentation.PortionEx)(recoveredValue1484));
                                 com.spire.presentation.PortionEx recoveredValue1749 = recoveredValue1748;
                                 java.lang.String recoveredValue1750 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                 int recoveredValue1751 = (recoveredValue1482 - recoveredValue1477);
                                 java.lang.String recoveredValue1752 = com.spire.presentation.packages.sprxbca.spr_u252A__u2590_((java.lang.String)(recoveredValue1750), (int)(recoveredValue1477), (int)(recoveredValue1751));
                                 ((com.spire.presentation.PortionEx)(recoveredValue1749)).spr_u2523__u3180_((java.lang.String)(recoveredValue1752));
                                 com.spire.presentation.collections.TextRangeCollection recoveredValue1753 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                                 int recoveredValue1754 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1753)).append((com.spire.presentation.PortionEx)(recoveredValue1749));
                                 
                                 break joinrecoveredValue1745;
                              }
                              }
                              int recoveredValue1756 = (recoveredValue1482 + 1);
                              int recoveredValue1757 = recoveredValue1756;
                              com.spire.presentation.collections.TextRangeCollection recoveredValue1758 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                              int recoveredValue1759 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1758)).getCount();
                              joinrecoveredValue1760: {
                        if (recoveredValue1759 != 0) {
                                 
                                 break joinrecoveredValue1760;
                              } else {
                                 com.spire.presentation.PortionEx recoveredValue1763 = new com.spire.presentation.PortionEx((com.spire.presentation.PortionEx)(recoveredValue1484));
                                 com.spire.presentation.PortionEx recoveredValue1764 = recoveredValue1763;
                                 com.spire.presentation.collections.TextRangeCollection recoveredValue1765 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                                 int recoveredValue1766 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1765)).append((com.spire.presentation.PortionEx)(recoveredValue1764));
                                 
                                 break joinrecoveredValue1760;
                              }
                              }
                              com.spire.presentation.collections.ParagraphCollection recoveredValue1768 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u21C6_;
                              int recoveredValue1769 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue1768)).append((com.spire.presentation.ParagraphEx)(recoveredValue1485));
                              com.spire.presentation.packages.sprxbca.spr_u2476__u3028_((com.spire.presentation.ParagraphEx)(recoveredValue1485), (int)(recoveredValue1476), (com.spire.presentation.packages.sprmy)(arg1), (com.spire.presentation.packages.spridz)(arg3));
                              com.spire.presentation.TextParagraphProperties recoveredValue1770 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                              com.spire.presentation.TextBulletType recoveredValue1771 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue1770)).getTextTextBulletType();
                              com.spire.presentation.TextBulletType recoveredValue1772 = com.spire.presentation.TextBulletType.SYMBOL;
                              joinrecoveredValue1773: {
                        if (((java.lang.Object)(recoveredValue1771)) != ((java.lang.Object)(recoveredValue1772))) {
                                 
                                 break joinrecoveredValue1773;
                              } else {
                                 com.spire.presentation.TextParagraphProperties recoveredValue1775 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                                 char recoveredValue1776 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue1775)).getBulletChar();
                                 if (recoveredValue1776 != 65535) {
                                    
                                    break joinrecoveredValue1773;
                                 } else {
                                    com.spire.presentation.TextParagraphProperties recoveredValue1778 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                                    ((com.spire.presentation.TextParagraphProperties)(recoveredValue1778)).setBulletChar((char)((char)(8226)));
                                    
                                    break joinrecoveredValue1773;
                                 }
                              }
                              }
                              com.spire.presentation.ParagraphEx recoveredValue1781 = new com.spire.presentation.ParagraphEx((com.spire.presentation.ParagraphEx)(recoveredValue1485));
                              com.spire.presentation.ParagraphEx recoveredValue1782 = recoveredValue1781;
                              com.spire.presentation.collections.TextRangeCollection recoveredValue1783 = ((com.spire.presentation.ParagraphEx)(recoveredValue1782)).getTextRanges();
                              ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1783)).clear();
                              if (recoveredValue1483 != 0) {
                                 int recoveredValue1784 = 2147483647;
                                 int recoveredValue1785 = (int)(recoveredValue1476);
                                 int recoveredValue1786 = (int)(recoveredValue1757);
                                 int recoveredValue1787 = (int)(recoveredValue1478);
                                 int recoveredValue1788 = (int)(recoveredValue1479);
                                 int recoveredValue1789 = (int)(recoveredValue1480);
                                 int recoveredValue1790 = (int)(recoveredValue1481);
                                 int recoveredValue1791 = (int)(recoveredValue1784);
                                 int recoveredValue1792 = (int)(recoveredValue1483);
                                 com.spire.presentation.PortionEx recoveredValue1793 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                 com.spire.presentation.ParagraphEx recoveredValue1794 = (com.spire.presentation.ParagraphEx)(recoveredValue1782);
                                 int recoveredValue1795 = (int)(recoveredValue1480);
                                 recoveredValue1476 = recoveredValue1785;
                                 recoveredValue1477 = recoveredValue1786;
                                 recoveredValue1478 = recoveredValue1787;
                                 recoveredValue1479 = recoveredValue1788;
                                 recoveredValue1480 = recoveredValue1789;
                                 recoveredValue1481 = recoveredValue1790;
                                 recoveredValue1482 = recoveredValue1791;
                                 recoveredValue1483 = recoveredValue1792;
                                 recoveredValue1484 = recoveredValue1793;
                                 recoveredValue1485 = recoveredValue1794;
                                 recoveredValue1486 = recoveredValue1795;
                                 continue looprecoveredValue1487;
                              } else {
                                 java.lang.String recoveredValue1796 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                 int recoveredValue1797 = ((java.lang.String)(recoveredValue1796)).length();
                                 int recoveredValue1803;
                                 joinrecoveredValue1798: {
                           if (recoveredValue1757 >= recoveredValue1797) {
                                    recoveredValue1803 = (int)(-1);
                                    break joinrecoveredValue1798;
                                 } else {
                                    java.lang.String recoveredValue1800 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                    int recoveredValue1801 = com.spire.presentation.packages.sprraia.spr_u2516__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue1800), (char[])(recoveredValue2), (int)(recoveredValue1757));
                                    recoveredValue1803 = (int)(recoveredValue1801);
                                    break joinrecoveredValue1798;
                                 }
                                 }
                                 int recoveredValue1804 = recoveredValue1803;
                                 if (recoveredValue1804 >= 0) {
                                    int recoveredValue1805 = (int)(recoveredValue1476);
                                    int recoveredValue1806 = (int)(recoveredValue1757);
                                    int recoveredValue1807 = (int)(recoveredValue1478);
                                    int recoveredValue1808 = (int)(recoveredValue1479);
                                    int recoveredValue1809 = (int)(recoveredValue1480);
                                    int recoveredValue1810 = (int)(recoveredValue1481);
                                    int recoveredValue1811 = (int)(recoveredValue1804);
                                    com.spire.presentation.PortionEx recoveredValue1812 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                    com.spire.presentation.ParagraphEx recoveredValue1813 = (com.spire.presentation.ParagraphEx)(recoveredValue1782);
                                    recoveredValue1466 = recoveredValue1805;
                                    recoveredValue1467 = recoveredValue1806;
                                    recoveredValue1468 = recoveredValue1807;
                                    recoveredValue1469 = recoveredValue1808;
                                    recoveredValue1470 = recoveredValue1809;
                                    recoveredValue1471 = recoveredValue1810;
                                    recoveredValue1472 = recoveredValue1811;
                                    recoveredValue1473 = recoveredValue1812;
                                    recoveredValue1474 = recoveredValue1813;
                                    continue looprecoveredValue1475;
                                 } else {
                                    java.lang.String recoveredValue1814 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                    int recoveredValue1815 = ((java.lang.String)(recoveredValue1814)).length();
                                    int recoveredValue1816 = recoveredValue1815;
                                    int recoveredValue1817 = 1;
                                    int recoveredValue1818 = (int)(recoveredValue1476);
                                    int recoveredValue1819 = (int)(recoveredValue1757);
                                    int recoveredValue1820 = (int)(recoveredValue1478);
                                    int recoveredValue1821 = (int)(recoveredValue1479);
                                    int recoveredValue1822 = (int)(recoveredValue1480);
                                    int recoveredValue1823 = (int)(recoveredValue1481);
                                    int recoveredValue1824 = (int)(recoveredValue1816);
                                    int recoveredValue1825 = (int)(recoveredValue1817);
                                    com.spire.presentation.PortionEx recoveredValue1826 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                    com.spire.presentation.ParagraphEx recoveredValue1827 = (com.spire.presentation.ParagraphEx)(recoveredValue1782);
                                    int recoveredValue1828 = (int)(recoveredValue1480);
                                    recoveredValue1476 = recoveredValue1818;
                                    recoveredValue1477 = recoveredValue1819;
                                    recoveredValue1478 = recoveredValue1820;
                                    recoveredValue1479 = recoveredValue1821;
                                    recoveredValue1480 = recoveredValue1822;
                                    recoveredValue1481 = recoveredValue1823;
                                    recoveredValue1482 = recoveredValue1824;
                                    recoveredValue1483 = recoveredValue1825;
                                    recoveredValue1484 = recoveredValue1826;
                                    recoveredValue1485 = recoveredValue1827;
                                    recoveredValue1486 = recoveredValue1828;
                                    continue looprecoveredValue1487;
                                 }
                              }
                           } else {
                              int recoveredValue1829 = recoveredValue1478 + (1);
                              int recoveredValue1830 = ((com.spire.presentation.packages.sprwvn)(recoveredValue108)).size();
                              if (recoveredValue1829 >= recoveredValue1830) {
                                 int recoveredValue1831 = 2147483647;
                                 com.spire.presentation.ParagraphEx recoveredValue1833 = new com.spire.presentation.ParagraphEx((com.spire.presentation.ParagraphEx)(recoveredValue1485));
                                 com.spire.presentation.ParagraphEx recoveredValue1834 = recoveredValue1833;
                                 com.spire.presentation.collections.TextRangeCollection recoveredValue1835 = ((com.spire.presentation.ParagraphEx)(recoveredValue1834)).getTextRanges();
                                 ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1835)).clear();
                                 int recoveredValue1836 = (int)(recoveredValue1476);
                                 int recoveredValue1837 = (int)(recoveredValue1477);
                                 int recoveredValue1838 = (int)(recoveredValue1829);
                                 int recoveredValue1839 = (int)(recoveredValue1479);
                                 int recoveredValue1840 = (int)(recoveredValue1831);
                                 int recoveredValue1841 = (int)(recoveredValue1481);
                                 int recoveredValue1842 = (int)(recoveredValue1482);
                                 int recoveredValue1843 = (int)(recoveredValue1483);
                                 com.spire.presentation.PortionEx recoveredValue1844 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                 com.spire.presentation.ParagraphEx recoveredValue1845 = (com.spire.presentation.ParagraphEx)(recoveredValue1834);
                                 int recoveredValue1846 = (int)(recoveredValue1831);
                                 recoveredValue1476 = recoveredValue1836;
                                 recoveredValue1477 = recoveredValue1837;
                                 recoveredValue1478 = recoveredValue1838;
                                 recoveredValue1479 = recoveredValue1839;
                                 recoveredValue1480 = recoveredValue1840;
                                 recoveredValue1481 = recoveredValue1841;
                                 recoveredValue1482 = recoveredValue1842;
                                 recoveredValue1483 = recoveredValue1843;
                                 recoveredValue1484 = recoveredValue1844;
                                 recoveredValue1485 = recoveredValue1845;
                                 recoveredValue1486 = recoveredValue1846;
                                 continue looprecoveredValue1487;
                              } else {
                                 java.lang.Object recoveredValue1847 = ((com.spire.presentation.packages.sprwvn)(recoveredValue108)).get((int)(recoveredValue1829));
                                 com.spire.presentation.ParagraphEx recoveredValue1848 = (com.spire.presentation.ParagraphEx)((java.lang.Object)(recoveredValue1847));
                                 com.spire.presentation.ParagraphEx recoveredValue1849 = recoveredValue1848;
                                 java.lang.Object recoveredValue1850 = ((com.spire.presentation.packages.sprwvn)(recoveredValue111)).get((int)(recoveredValue1829));
                                 java.lang.Integer recoveredValue1851 = (java.lang.Integer)((java.lang.Object)(recoveredValue1850));
                                 int recoveredValue1852 = ((java.lang.Integer)(recoveredValue1851)).intValue();
                                 int recoveredValue1853 = (recoveredValue1480 + recoveredValue1852);
                                 int recoveredValue1854 = recoveredValue1853;
                                 int recoveredValue1855 = (int)(recoveredValue1476);
                                 int recoveredValue1856 = (int)(recoveredValue1477);
                                 int recoveredValue1857 = (int)(recoveredValue1829);
                                 int recoveredValue1858 = (int)(recoveredValue1479);
                                 int recoveredValue1859 = (int)(recoveredValue1854);
                                 int recoveredValue1860 = (int)(recoveredValue1481);
                                 int recoveredValue1861 = (int)(recoveredValue1482);
                                 int recoveredValue1862 = (int)(recoveredValue1483);
                                 com.spire.presentation.PortionEx recoveredValue1863 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                 com.spire.presentation.ParagraphEx recoveredValue1864 = (com.spire.presentation.ParagraphEx)(recoveredValue1849);
                                 int recoveredValue1865 = (int)(recoveredValue1853);
                                 recoveredValue1476 = recoveredValue1855;
                                 recoveredValue1477 = recoveredValue1856;
                                 recoveredValue1478 = recoveredValue1857;
                                 recoveredValue1479 = recoveredValue1858;
                                 recoveredValue1480 = recoveredValue1859;
                                 recoveredValue1481 = recoveredValue1860;
                                 recoveredValue1482 = recoveredValue1861;
                                 recoveredValue1483 = recoveredValue1862;
                                 recoveredValue1484 = recoveredValue1863;
                                 recoveredValue1485 = recoveredValue1864;
                                 recoveredValue1486 = recoveredValue1865;
                                 continue looprecoveredValue1487;
                              }
                           }
                        } else {
                           if (recoveredValue1481 > recoveredValue1482) {
                              joinrecoveredValue1866: {
                        if (recoveredValue1477 >= recoveredValue1482) {
                                 
                                 break joinrecoveredValue1866;
                              } else {
                                 com.spire.presentation.PortionEx recoveredValue1869 = new com.spire.presentation.PortionEx((com.spire.presentation.PortionEx)(recoveredValue1484));
                                 com.spire.presentation.PortionEx recoveredValue1870 = recoveredValue1869;
                                 java.lang.String recoveredValue1871 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                 int recoveredValue1872 = (recoveredValue1482 - recoveredValue1477);
                                 java.lang.String recoveredValue1873 = com.spire.presentation.packages.sprxbca.spr_u252A__u2590_((java.lang.String)(recoveredValue1871), (int)(recoveredValue1477), (int)(recoveredValue1872));
                                 ((com.spire.presentation.PortionEx)(recoveredValue1870)).spr_u2523__u3180_((java.lang.String)(recoveredValue1873));
                                 com.spire.presentation.collections.TextRangeCollection recoveredValue1874 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                                 int recoveredValue1875 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1874)).append((com.spire.presentation.PortionEx)(recoveredValue1870));
                                 
                                 break joinrecoveredValue1866;
                              }
                              }
                              int recoveredValue1877 = (recoveredValue1482 + 1);
                              int recoveredValue1878 = recoveredValue1877;
                              com.spire.presentation.collections.TextRangeCollection recoveredValue1879 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                              int recoveredValue1880 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1879)).getCount();
                              joinrecoveredValue1881: {
                        if (recoveredValue1880 != 0) {
                                 
                                 break joinrecoveredValue1881;
                              } else {
                                 com.spire.presentation.PortionEx recoveredValue1884 = new com.spire.presentation.PortionEx((com.spire.presentation.PortionEx)(recoveredValue1484));
                                 com.spire.presentation.PortionEx recoveredValue1885 = recoveredValue1884;
                                 com.spire.presentation.collections.TextRangeCollection recoveredValue1886 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                                 int recoveredValue1887 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1886)).append((com.spire.presentation.PortionEx)(recoveredValue1885));
                                 
                                 break joinrecoveredValue1881;
                              }
                              }
                              com.spire.presentation.collections.ParagraphCollection recoveredValue1889 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u21C6_;
                              int recoveredValue1890 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue1889)).append((com.spire.presentation.ParagraphEx)(recoveredValue1485));
                              com.spire.presentation.packages.sprxbca.spr_u2476__u3028_((com.spire.presentation.ParagraphEx)(recoveredValue1485), (int)(recoveredValue1476), (com.spire.presentation.packages.sprmy)(arg1), (com.spire.presentation.packages.spridz)(arg3));
                              com.spire.presentation.TextParagraphProperties recoveredValue1891 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                              com.spire.presentation.TextBulletType recoveredValue1892 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue1891)).getTextTextBulletType();
                              com.spire.presentation.TextBulletType recoveredValue1893 = com.spire.presentation.TextBulletType.SYMBOL;
                              joinrecoveredValue1894: {
                        if (((java.lang.Object)(recoveredValue1892)) != ((java.lang.Object)(recoveredValue1893))) {
                                 
                                 break joinrecoveredValue1894;
                              } else {
                                 com.spire.presentation.TextParagraphProperties recoveredValue1896 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                                 char recoveredValue1897 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue1896)).getBulletChar();
                                 if (recoveredValue1897 != 65535) {
                                    
                                    break joinrecoveredValue1894;
                                 } else {
                                    com.spire.presentation.TextParagraphProperties recoveredValue1899 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                                    ((com.spire.presentation.TextParagraphProperties)(recoveredValue1899)).setBulletChar((char)((char)(8226)));
                                    
                                    break joinrecoveredValue1894;
                                 }
                              }
                              }
                              com.spire.presentation.ParagraphEx recoveredValue1902 = new com.spire.presentation.ParagraphEx((com.spire.presentation.ParagraphEx)(recoveredValue1485));
                              com.spire.presentation.ParagraphEx recoveredValue1903 = recoveredValue1902;
                              com.spire.presentation.collections.TextRangeCollection recoveredValue1904 = ((com.spire.presentation.ParagraphEx)(recoveredValue1903)).getTextRanges();
                              ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1904)).clear();
                              if (recoveredValue1483 != 0) {
                                 int recoveredValue1905 = 2147483647;
                                 int recoveredValue1906 = (int)(recoveredValue1476);
                                 int recoveredValue1907 = (int)(recoveredValue1878);
                                 int recoveredValue1908 = (int)(recoveredValue1478);
                                 int recoveredValue1909 = (int)(recoveredValue1479);
                                 int recoveredValue1910 = (int)(recoveredValue1480);
                                 int recoveredValue1911 = (int)(recoveredValue1481);
                                 int recoveredValue1912 = (int)(recoveredValue1905);
                                 int recoveredValue1913 = (int)(recoveredValue1483);
                                 com.spire.presentation.PortionEx recoveredValue1914 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                 com.spire.presentation.ParagraphEx recoveredValue1915 = (com.spire.presentation.ParagraphEx)(recoveredValue1903);
                                 int recoveredValue1916 = (int)(recoveredValue1480);
                                 recoveredValue1476 = recoveredValue1906;
                                 recoveredValue1477 = recoveredValue1907;
                                 recoveredValue1478 = recoveredValue1908;
                                 recoveredValue1479 = recoveredValue1909;
                                 recoveredValue1480 = recoveredValue1910;
                                 recoveredValue1481 = recoveredValue1911;
                                 recoveredValue1482 = recoveredValue1912;
                                 recoveredValue1483 = recoveredValue1913;
                                 recoveredValue1484 = recoveredValue1914;
                                 recoveredValue1485 = recoveredValue1915;
                                 recoveredValue1486 = recoveredValue1916;
                                 continue looprecoveredValue1487;
                              } else {
                                 java.lang.String recoveredValue1917 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                 int recoveredValue1918 = ((java.lang.String)(recoveredValue1917)).length();
                                 int recoveredValue1924;
                                 joinrecoveredValue1919: {
                           if (recoveredValue1878 >= recoveredValue1918) {
                                    recoveredValue1924 = (int)(-1);
                                    break joinrecoveredValue1919;
                                 } else {
                                    java.lang.String recoveredValue1921 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                    int recoveredValue1922 = com.spire.presentation.packages.sprraia.spr_u2516__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue1921), (char[])(recoveredValue2), (int)(recoveredValue1878));
                                    recoveredValue1924 = (int)(recoveredValue1922);
                                    break joinrecoveredValue1919;
                                 }
                                 }
                                 int recoveredValue1925 = recoveredValue1924;
                                 if (recoveredValue1925 >= 0) {
                                    int recoveredValue1926 = (int)(recoveredValue1476);
                                    int recoveredValue1927 = (int)(recoveredValue1878);
                                    int recoveredValue1928 = (int)(recoveredValue1478);
                                    int recoveredValue1929 = (int)(recoveredValue1479);
                                    int recoveredValue1930 = (int)(recoveredValue1480);
                                    int recoveredValue1931 = (int)(recoveredValue1481);
                                    int recoveredValue1932 = (int)(recoveredValue1925);
                                    com.spire.presentation.PortionEx recoveredValue1933 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                    com.spire.presentation.ParagraphEx recoveredValue1934 = (com.spire.presentation.ParagraphEx)(recoveredValue1903);
                                    recoveredValue1466 = recoveredValue1926;
                                    recoveredValue1467 = recoveredValue1927;
                                    recoveredValue1468 = recoveredValue1928;
                                    recoveredValue1469 = recoveredValue1929;
                                    recoveredValue1470 = recoveredValue1930;
                                    recoveredValue1471 = recoveredValue1931;
                                    recoveredValue1472 = recoveredValue1932;
                                    recoveredValue1473 = recoveredValue1933;
                                    recoveredValue1474 = recoveredValue1934;
                                    continue looprecoveredValue1475;
                                 } else {
                                    java.lang.String recoveredValue1935 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                    int recoveredValue1936 = ((java.lang.String)(recoveredValue1935)).length();
                                    int recoveredValue1937 = recoveredValue1936;
                                    int recoveredValue1938 = 1;
                                    int recoveredValue1939 = (int)(recoveredValue1476);
                                    int recoveredValue1940 = (int)(recoveredValue1878);
                                    int recoveredValue1941 = (int)(recoveredValue1478);
                                    int recoveredValue1942 = (int)(recoveredValue1479);
                                    int recoveredValue1943 = (int)(recoveredValue1480);
                                    int recoveredValue1944 = (int)(recoveredValue1481);
                                    int recoveredValue1945 = (int)(recoveredValue1937);
                                    int recoveredValue1946 = (int)(recoveredValue1938);
                                    com.spire.presentation.PortionEx recoveredValue1947 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                    com.spire.presentation.ParagraphEx recoveredValue1948 = (com.spire.presentation.ParagraphEx)(recoveredValue1903);
                                    int recoveredValue1949 = (int)(recoveredValue1480);
                                    recoveredValue1476 = recoveredValue1939;
                                    recoveredValue1477 = recoveredValue1940;
                                    recoveredValue1478 = recoveredValue1941;
                                    recoveredValue1479 = recoveredValue1942;
                                    recoveredValue1480 = recoveredValue1943;
                                    recoveredValue1481 = recoveredValue1944;
                                    recoveredValue1482 = recoveredValue1945;
                                    recoveredValue1483 = recoveredValue1946;
                                    recoveredValue1484 = recoveredValue1947;
                                    recoveredValue1485 = recoveredValue1948;
                                    recoveredValue1486 = recoveredValue1949;
                                    continue looprecoveredValue1487;
                                 }
                              }
                           } else {
                              int recoveredValue1950 = (recoveredValue1481 - recoveredValue1477);
                              int recoveredValue1951 = recoveredValue1950;
                              joinrecoveredValue1952: {
                        if (recoveredValue1950 <= 0) {
                                 
                                 break joinrecoveredValue1952;
                              } else {
                                 java.lang.String recoveredValue1954 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                 java.lang.String recoveredValue1955 = com.spire.presentation.packages.sprxbca.spr_u252A__u2590_((java.lang.String)(recoveredValue1954), (int)(recoveredValue1477), (int)(recoveredValue1951));
                                 ((com.spire.presentation.PortionEx)(recoveredValue1484)).spr_u2523__u3180_((java.lang.String)(recoveredValue1955));
                                 
                                 break joinrecoveredValue1952;
                              }
                              }
                              int recoveredValue1957 = recoveredValue1479 + (1);
                              int recoveredValue1958 = recoveredValue1481;
                              java.lang.String recoveredValue1959 = ((com.spire.presentation.PortionEx)(recoveredValue1484)).spr_u2531__u3180_();
                              int recoveredValue1960 = ((java.lang.String)(recoveredValue1959)).length();
                              joinrecoveredValue1961: {
                        if (recoveredValue1960 <= 0) {
                                 
                                 break joinrecoveredValue1961;
                              } else {
                                 com.spire.presentation.collections.TextRangeCollection recoveredValue1963 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                                 int recoveredValue1964 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue1963)).append((com.spire.presentation.PortionEx)(recoveredValue1484));
                                 
                                 break joinrecoveredValue1961;
                              }
                              }
                              int recoveredValue1966 = ((com.spire.presentation.packages.sprwvn)(recoveredValue430)).size();
                              if (recoveredValue1957 >= recoveredValue1966) {
                                 int recoveredValue1967 = 2147483647;
                                 int recoveredValue1968 = (int)(recoveredValue1476);
                                 int recoveredValue1969 = (int)(recoveredValue1958);
                                 int recoveredValue1970 = (int)(recoveredValue1478);
                                 int recoveredValue1971 = (int)(recoveredValue1957);
                                 int recoveredValue1972 = (int)(recoveredValue1480);
                                 int recoveredValue1973 = (int)(recoveredValue1967);
                                 int recoveredValue1974 = (int)(recoveredValue1482);
                                 int recoveredValue1975 = (int)(recoveredValue1483);
                                 com.spire.presentation.PortionEx recoveredValue1976 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                 com.spire.presentation.ParagraphEx recoveredValue1977 = (com.spire.presentation.ParagraphEx)(recoveredValue1485);
                                 int recoveredValue1978 = (int)(recoveredValue1480);
                                 recoveredValue1476 = recoveredValue1968;
                                 recoveredValue1477 = recoveredValue1969;
                                 recoveredValue1478 = recoveredValue1970;
                                 recoveredValue1479 = recoveredValue1971;
                                 recoveredValue1480 = recoveredValue1972;
                                 recoveredValue1481 = recoveredValue1973;
                                 recoveredValue1482 = recoveredValue1974;
                                 recoveredValue1483 = recoveredValue1975;
                                 recoveredValue1484 = recoveredValue1976;
                                 recoveredValue1485 = recoveredValue1977;
                                 recoveredValue1486 = recoveredValue1978;
                                 continue looprecoveredValue1487;
                              } else {
                                 java.lang.Object recoveredValue1979 = ((com.spire.presentation.packages.sprwvn)(recoveredValue433)).get((int)(recoveredValue1957));
                                 java.lang.Integer recoveredValue1980 = (java.lang.Integer)((java.lang.Object)(recoveredValue1979));
                                 int recoveredValue1981 = ((java.lang.Integer)(recoveredValue1980)).intValue();
                                 int recoveredValue1982 = (recoveredValue1481 + recoveredValue1981);
                                 int recoveredValue1983 = recoveredValue1982;
                                 java.lang.Object recoveredValue1984 = ((com.spire.presentation.packages.sprwvn)(recoveredValue430)).get((int)(recoveredValue1957));
                                 com.spire.presentation.PortionEx recoveredValue1985 = (com.spire.presentation.PortionEx)((java.lang.Object)(recoveredValue1984));
                                 com.spire.presentation.PortionEx recoveredValue1986 = recoveredValue1985;
                                 java.lang.Object recoveredValue1987 = ((com.spire.presentation.packages.sprwvn)(recoveredValue436)).get((int)(recoveredValue1957));
                                 java.lang.Integer recoveredValue1988 = (java.lang.Integer)((java.lang.Object)(recoveredValue1987));
                                 int recoveredValue1989 = ((java.lang.Integer)(recoveredValue1988)).intValue();
                                 int recoveredValue1990 = recoveredValue1989;
                                 int recoveredValue1991 = (int)(recoveredValue1990);
                                 int recoveredValue1992 = (int)(recoveredValue1958);
                                 int recoveredValue1993 = (int)(recoveredValue1478);
                                 int recoveredValue1994 = (int)(recoveredValue1957);
                                 int recoveredValue1995 = (int)(recoveredValue1480);
                                 int recoveredValue1996 = (int)(recoveredValue1983);
                                 int recoveredValue1997 = (int)(recoveredValue1482);
                                 int recoveredValue1998 = (int)(recoveredValue1483);
                                 com.spire.presentation.PortionEx recoveredValue1999 = (com.spire.presentation.PortionEx)(recoveredValue1986);
                                 com.spire.presentation.ParagraphEx recoveredValue2000 = (com.spire.presentation.ParagraphEx)(recoveredValue1485);
                                 int recoveredValue2001 = (int)(recoveredValue1480);
                                 recoveredValue1476 = recoveredValue1991;
                                 recoveredValue1477 = recoveredValue1992;
                                 recoveredValue1478 = recoveredValue1993;
                                 recoveredValue1479 = recoveredValue1994;
                                 recoveredValue1480 = recoveredValue1995;
                                 recoveredValue1481 = recoveredValue1996;
                                 recoveredValue1482 = recoveredValue1997;
                                 recoveredValue1483 = recoveredValue1998;
                                 recoveredValue1484 = recoveredValue1999;
                                 recoveredValue1485 = recoveredValue2000;
                                 recoveredValue1486 = recoveredValue2001;
                                 continue looprecoveredValue1487;
                              }
                           }
                        }
                     } else {
                        if (recoveredValue1482 == 2147483647) {
                           com.spire.presentation.TextStyle recoveredValue2002 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u222D_;
                           ((com.spire.presentation.TextStyle)(recoveredValue2002)).spr_u233C__u3028_((com.spire.presentation.packages.sprfqy)(arg5));
                           return;
                        } else {
                           if (recoveredValue1481 > recoveredValue1480) {
                              if (recoveredValue1480 > recoveredValue1482) {
                                 joinrecoveredValue2003: {
                           if (recoveredValue1477 >= recoveredValue1482) {
                                    
                                    break joinrecoveredValue2003;
                                 } else {
                                    com.spire.presentation.PortionEx recoveredValue2006 = new com.spire.presentation.PortionEx((com.spire.presentation.PortionEx)(recoveredValue1484));
                                    com.spire.presentation.PortionEx recoveredValue2007 = recoveredValue2006;
                                    java.lang.String recoveredValue2008 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                    int recoveredValue2009 = (recoveredValue1482 - recoveredValue1477);
                                    java.lang.String recoveredValue2010 = com.spire.presentation.packages.sprxbca.spr_u252A__u2590_((java.lang.String)(recoveredValue2008), (int)(recoveredValue1477), (int)(recoveredValue2009));
                                    ((com.spire.presentation.PortionEx)(recoveredValue2007)).spr_u2523__u3180_((java.lang.String)(recoveredValue2010));
                                    com.spire.presentation.collections.TextRangeCollection recoveredValue2011 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                                    int recoveredValue2012 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue2011)).append((com.spire.presentation.PortionEx)(recoveredValue2007));
                                    
                                    break joinrecoveredValue2003;
                                 }
                                 }
                                 int recoveredValue2014 = (recoveredValue1482 + 1);
                                 int recoveredValue2015 = recoveredValue2014;
                                 com.spire.presentation.collections.TextRangeCollection recoveredValue2016 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                                 int recoveredValue2017 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue2016)).getCount();
                                 joinrecoveredValue2018: {
                           if (recoveredValue2017 != 0) {
                                    
                                    break joinrecoveredValue2018;
                                 } else {
                                    com.spire.presentation.PortionEx recoveredValue2021 = new com.spire.presentation.PortionEx((com.spire.presentation.PortionEx)(recoveredValue1484));
                                    com.spire.presentation.PortionEx recoveredValue2022 = recoveredValue2021;
                                    com.spire.presentation.collections.TextRangeCollection recoveredValue2023 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                                    int recoveredValue2024 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue2023)).append((com.spire.presentation.PortionEx)(recoveredValue2022));
                                    
                                    break joinrecoveredValue2018;
                                 }
                                 }
                                 com.spire.presentation.collections.ParagraphCollection recoveredValue2026 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u21C6_;
                                 int recoveredValue2027 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue2026)).append((com.spire.presentation.ParagraphEx)(recoveredValue1485));
                                 com.spire.presentation.packages.sprxbca.spr_u2476__u3028_((com.spire.presentation.ParagraphEx)(recoveredValue1485), (int)(recoveredValue1476), (com.spire.presentation.packages.sprmy)(arg1), (com.spire.presentation.packages.spridz)(arg3));
                                 com.spire.presentation.TextParagraphProperties recoveredValue2028 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                                 com.spire.presentation.TextBulletType recoveredValue2029 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue2028)).getTextTextBulletType();
                                 com.spire.presentation.TextBulletType recoveredValue2030 = com.spire.presentation.TextBulletType.SYMBOL;
                                 joinrecoveredValue2031: {
                           if (((java.lang.Object)(recoveredValue2029)) != ((java.lang.Object)(recoveredValue2030))) {
                                    
                                    break joinrecoveredValue2031;
                                 } else {
                                    com.spire.presentation.TextParagraphProperties recoveredValue2033 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                                    char recoveredValue2034 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue2033)).getBulletChar();
                                    if (recoveredValue2034 != 65535) {
                                       
                                       break joinrecoveredValue2031;
                                    } else {
                                       com.spire.presentation.TextParagraphProperties recoveredValue2036 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                                       ((com.spire.presentation.TextParagraphProperties)(recoveredValue2036)).setBulletChar((char)((char)(8226)));
                                       
                                       break joinrecoveredValue2031;
                                    }
                                 }
                                 }
                                 com.spire.presentation.ParagraphEx recoveredValue2039 = new com.spire.presentation.ParagraphEx((com.spire.presentation.ParagraphEx)(recoveredValue1485));
                                 com.spire.presentation.ParagraphEx recoveredValue2040 = recoveredValue2039;
                                 com.spire.presentation.collections.TextRangeCollection recoveredValue2041 = ((com.spire.presentation.ParagraphEx)(recoveredValue2040)).getTextRanges();
                                 ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue2041)).clear();
                                 if (recoveredValue1483 != 0) {
                                    int recoveredValue2042 = 2147483647;
                                    int recoveredValue2043 = (int)(recoveredValue1476);
                                    int recoveredValue2044 = (int)(recoveredValue2015);
                                    int recoveredValue2045 = (int)(recoveredValue1478);
                                    int recoveredValue2046 = (int)(recoveredValue1479);
                                    int recoveredValue2047 = (int)(recoveredValue1480);
                                    int recoveredValue2048 = (int)(recoveredValue1481);
                                    int recoveredValue2049 = (int)(recoveredValue2042);
                                    int recoveredValue2050 = (int)(recoveredValue1483);
                                    com.spire.presentation.PortionEx recoveredValue2051 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                    com.spire.presentation.ParagraphEx recoveredValue2052 = (com.spire.presentation.ParagraphEx)(recoveredValue2040);
                                    int recoveredValue2053 = (int)(recoveredValue1480);
                                    recoveredValue1476 = recoveredValue2043;
                                    recoveredValue1477 = recoveredValue2044;
                                    recoveredValue1478 = recoveredValue2045;
                                    recoveredValue1479 = recoveredValue2046;
                                    recoveredValue1480 = recoveredValue2047;
                                    recoveredValue1481 = recoveredValue2048;
                                    recoveredValue1482 = recoveredValue2049;
                                    recoveredValue1483 = recoveredValue2050;
                                    recoveredValue1484 = recoveredValue2051;
                                    recoveredValue1485 = recoveredValue2052;
                                    recoveredValue1486 = recoveredValue2053;
                                    continue looprecoveredValue1487;
                                 } else {
                                    java.lang.String recoveredValue2054 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                    int recoveredValue2055 = ((java.lang.String)(recoveredValue2054)).length();
                                    int recoveredValue2061;
                                    joinrecoveredValue2056: {
                              if (recoveredValue2015 >= recoveredValue2055) {
                                       recoveredValue2061 = (int)(-1);
                                       break joinrecoveredValue2056;
                                    } else {
                                       java.lang.String recoveredValue2058 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                       int recoveredValue2059 = com.spire.presentation.packages.sprraia.spr_u2516__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue2058), (char[])(recoveredValue2), (int)(recoveredValue2015));
                                       recoveredValue2061 = (int)(recoveredValue2059);
                                       break joinrecoveredValue2056;
                                    }
                                    }
                                    int recoveredValue2062 = recoveredValue2061;
                                    if (recoveredValue2062 >= 0) {
                                       int recoveredValue2063 = (int)(recoveredValue1476);
                                       int recoveredValue2064 = (int)(recoveredValue2015);
                                       int recoveredValue2065 = (int)(recoveredValue1478);
                                       int recoveredValue2066 = (int)(recoveredValue1479);
                                       int recoveredValue2067 = (int)(recoveredValue1480);
                                       int recoveredValue2068 = (int)(recoveredValue1481);
                                       int recoveredValue2069 = (int)(recoveredValue2062);
                                       com.spire.presentation.PortionEx recoveredValue2070 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                       com.spire.presentation.ParagraphEx recoveredValue2071 = (com.spire.presentation.ParagraphEx)(recoveredValue2040);
                                       recoveredValue1466 = recoveredValue2063;
                                       recoveredValue1467 = recoveredValue2064;
                                       recoveredValue1468 = recoveredValue2065;
                                       recoveredValue1469 = recoveredValue2066;
                                       recoveredValue1470 = recoveredValue2067;
                                       recoveredValue1471 = recoveredValue2068;
                                       recoveredValue1472 = recoveredValue2069;
                                       recoveredValue1473 = recoveredValue2070;
                                       recoveredValue1474 = recoveredValue2071;
                                       continue looprecoveredValue1475;
                                    } else {
                                       java.lang.String recoveredValue2072 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                       int recoveredValue2073 = ((java.lang.String)(recoveredValue2072)).length();
                                       int recoveredValue2074 = recoveredValue2073;
                                       int recoveredValue2075 = 1;
                                       int recoveredValue2076 = (int)(recoveredValue1476);
                                       int recoveredValue2077 = (int)(recoveredValue2015);
                                       int recoveredValue2078 = (int)(recoveredValue1478);
                                       int recoveredValue2079 = (int)(recoveredValue1479);
                                       int recoveredValue2080 = (int)(recoveredValue1480);
                                       int recoveredValue2081 = (int)(recoveredValue1481);
                                       int recoveredValue2082 = (int)(recoveredValue2074);
                                       int recoveredValue2083 = (int)(recoveredValue2075);
                                       com.spire.presentation.PortionEx recoveredValue2084 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                       com.spire.presentation.ParagraphEx recoveredValue2085 = (com.spire.presentation.ParagraphEx)(recoveredValue2040);
                                       int recoveredValue2086 = (int)(recoveredValue1480);
                                       recoveredValue1476 = recoveredValue2076;
                                       recoveredValue1477 = recoveredValue2077;
                                       recoveredValue1478 = recoveredValue2078;
                                       recoveredValue1479 = recoveredValue2079;
                                       recoveredValue1480 = recoveredValue2080;
                                       recoveredValue1481 = recoveredValue2081;
                                       recoveredValue1482 = recoveredValue2082;
                                       recoveredValue1483 = recoveredValue2083;
                                       recoveredValue1484 = recoveredValue2084;
                                       recoveredValue1485 = recoveredValue2085;
                                       recoveredValue1486 = recoveredValue2086;
                                       continue looprecoveredValue1487;
                                    }
                                 }
                              } else {
                                 int recoveredValue2087 = recoveredValue1478 + (1);
                                 int recoveredValue2088 = ((com.spire.presentation.packages.sprwvn)(recoveredValue108)).size();
                                 if (recoveredValue2087 >= recoveredValue2088) {
                                    int recoveredValue2089 = 2147483647;
                                    com.spire.presentation.ParagraphEx recoveredValue2091 = new com.spire.presentation.ParagraphEx((com.spire.presentation.ParagraphEx)(recoveredValue1485));
                                    com.spire.presentation.ParagraphEx recoveredValue2092 = recoveredValue2091;
                                    com.spire.presentation.collections.TextRangeCollection recoveredValue2093 = ((com.spire.presentation.ParagraphEx)(recoveredValue2092)).getTextRanges();
                                    ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue2093)).clear();
                                    int recoveredValue2094 = (int)(recoveredValue1476);
                                    int recoveredValue2095 = (int)(recoveredValue1477);
                                    int recoveredValue2096 = (int)(recoveredValue2087);
                                    int recoveredValue2097 = (int)(recoveredValue1479);
                                    int recoveredValue2098 = (int)(recoveredValue2089);
                                    int recoveredValue2099 = (int)(recoveredValue1481);
                                    int recoveredValue2100 = (int)(recoveredValue1482);
                                    int recoveredValue2101 = (int)(recoveredValue1483);
                                    com.spire.presentation.PortionEx recoveredValue2102 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                    com.spire.presentation.ParagraphEx recoveredValue2103 = (com.spire.presentation.ParagraphEx)(recoveredValue2092);
                                    int recoveredValue2104 = (int)(recoveredValue2089);
                                    recoveredValue1476 = recoveredValue2094;
                                    recoveredValue1477 = recoveredValue2095;
                                    recoveredValue1478 = recoveredValue2096;
                                    recoveredValue1479 = recoveredValue2097;
                                    recoveredValue1480 = recoveredValue2098;
                                    recoveredValue1481 = recoveredValue2099;
                                    recoveredValue1482 = recoveredValue2100;
                                    recoveredValue1483 = recoveredValue2101;
                                    recoveredValue1484 = recoveredValue2102;
                                    recoveredValue1485 = recoveredValue2103;
                                    recoveredValue1486 = recoveredValue2104;
                                    continue looprecoveredValue1487;
                                 } else {
                                    java.lang.Object recoveredValue2105 = ((com.spire.presentation.packages.sprwvn)(recoveredValue108)).get((int)(recoveredValue2087));
                                    com.spire.presentation.ParagraphEx recoveredValue2106 = (com.spire.presentation.ParagraphEx)((java.lang.Object)(recoveredValue2105));
                                    com.spire.presentation.ParagraphEx recoveredValue2107 = recoveredValue2106;
                                    java.lang.Object recoveredValue2108 = ((com.spire.presentation.packages.sprwvn)(recoveredValue111)).get((int)(recoveredValue2087));
                                    java.lang.Integer recoveredValue2109 = (java.lang.Integer)((java.lang.Object)(recoveredValue2108));
                                    int recoveredValue2110 = ((java.lang.Integer)(recoveredValue2109)).intValue();
                                    int recoveredValue2111 = (recoveredValue1480 + recoveredValue2110);
                                    int recoveredValue2112 = recoveredValue2111;
                                    int recoveredValue2113 = (int)(recoveredValue1476);
                                    int recoveredValue2114 = (int)(recoveredValue1477);
                                    int recoveredValue2115 = (int)(recoveredValue2087);
                                    int recoveredValue2116 = (int)(recoveredValue1479);
                                    int recoveredValue2117 = (int)(recoveredValue2112);
                                    int recoveredValue2118 = (int)(recoveredValue1481);
                                    int recoveredValue2119 = (int)(recoveredValue1482);
                                    int recoveredValue2120 = (int)(recoveredValue1483);
                                    com.spire.presentation.PortionEx recoveredValue2121 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                    com.spire.presentation.ParagraphEx recoveredValue2122 = (com.spire.presentation.ParagraphEx)(recoveredValue2107);
                                    int recoveredValue2123 = (int)(recoveredValue2111);
                                    recoveredValue1476 = recoveredValue2113;
                                    recoveredValue1477 = recoveredValue2114;
                                    recoveredValue1478 = recoveredValue2115;
                                    recoveredValue1479 = recoveredValue2116;
                                    recoveredValue1480 = recoveredValue2117;
                                    recoveredValue1481 = recoveredValue2118;
                                    recoveredValue1482 = recoveredValue2119;
                                    recoveredValue1483 = recoveredValue2120;
                                    recoveredValue1484 = recoveredValue2121;
                                    recoveredValue1485 = recoveredValue2122;
                                    recoveredValue1486 = recoveredValue2123;
                                    continue looprecoveredValue1487;
                                 }
                              }
                           } else {
                              if (recoveredValue1481 > recoveredValue1482) {
                                 joinrecoveredValue2124: {
                           if (recoveredValue1477 >= recoveredValue1482) {
                                    
                                    break joinrecoveredValue2124;
                                 } else {
                                    com.spire.presentation.PortionEx recoveredValue2127 = new com.spire.presentation.PortionEx((com.spire.presentation.PortionEx)(recoveredValue1484));
                                    com.spire.presentation.PortionEx recoveredValue2128 = recoveredValue2127;
                                    java.lang.String recoveredValue2129 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                    int recoveredValue2130 = (recoveredValue1482 - recoveredValue1477);
                                    java.lang.String recoveredValue2131 = com.spire.presentation.packages.sprxbca.spr_u252A__u2590_((java.lang.String)(recoveredValue2129), (int)(recoveredValue1477), (int)(recoveredValue2130));
                                    ((com.spire.presentation.PortionEx)(recoveredValue2128)).spr_u2523__u3180_((java.lang.String)(recoveredValue2131));
                                    com.spire.presentation.collections.TextRangeCollection recoveredValue2132 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                                    int recoveredValue2133 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue2132)).append((com.spire.presentation.PortionEx)(recoveredValue2128));
                                    
                                    break joinrecoveredValue2124;
                                 }
                                 }
                                 int recoveredValue2135 = (recoveredValue1482 + 1);
                                 int recoveredValue2136 = recoveredValue2135;
                                 com.spire.presentation.collections.TextRangeCollection recoveredValue2137 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                                 int recoveredValue2138 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue2137)).getCount();
                                 joinrecoveredValue2139: {
                           if (recoveredValue2138 != 0) {
                                    
                                    break joinrecoveredValue2139;
                                 } else {
                                    com.spire.presentation.PortionEx recoveredValue2142 = new com.spire.presentation.PortionEx((com.spire.presentation.PortionEx)(recoveredValue1484));
                                    com.spire.presentation.PortionEx recoveredValue2143 = recoveredValue2142;
                                    com.spire.presentation.collections.TextRangeCollection recoveredValue2144 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                                    int recoveredValue2145 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue2144)).append((com.spire.presentation.PortionEx)(recoveredValue2143));
                                    
                                    break joinrecoveredValue2139;
                                 }
                                 }
                                 com.spire.presentation.collections.ParagraphCollection recoveredValue2147 = ((com.spire.presentation.packages.sprxbca)(this)).spr_u21C6_;
                                 int recoveredValue2148 = ((com.spire.presentation.collections.ParagraphCollection)(recoveredValue2147)).append((com.spire.presentation.ParagraphEx)(recoveredValue1485));
                                 com.spire.presentation.packages.sprxbca.spr_u2476__u3028_((com.spire.presentation.ParagraphEx)(recoveredValue1485), (int)(recoveredValue1476), (com.spire.presentation.packages.sprmy)(arg1), (com.spire.presentation.packages.spridz)(arg3));
                                 com.spire.presentation.TextParagraphProperties recoveredValue2149 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                                 com.spire.presentation.TextBulletType recoveredValue2150 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue2149)).getTextTextBulletType();
                                 com.spire.presentation.TextBulletType recoveredValue2151 = com.spire.presentation.TextBulletType.SYMBOL;
                                 joinrecoveredValue2152: {
                           if (((java.lang.Object)(recoveredValue2150)) != ((java.lang.Object)(recoveredValue2151))) {
                                    
                                    break joinrecoveredValue2152;
                                 } else {
                                    com.spire.presentation.TextParagraphProperties recoveredValue2154 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                                    char recoveredValue2155 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue2154)).getBulletChar();
                                    if (recoveredValue2155 != 65535) {
                                       
                                       break joinrecoveredValue2152;
                                    } else {
                                       com.spire.presentation.TextParagraphProperties recoveredValue2157 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getParagraphProperties();
                                       ((com.spire.presentation.TextParagraphProperties)(recoveredValue2157)).setBulletChar((char)((char)(8226)));
                                       
                                       break joinrecoveredValue2152;
                                    }
                                 }
                                 }
                                 com.spire.presentation.ParagraphEx recoveredValue2160 = new com.spire.presentation.ParagraphEx((com.spire.presentation.ParagraphEx)(recoveredValue1485));
                                 com.spire.presentation.ParagraphEx recoveredValue2161 = recoveredValue2160;
                                 com.spire.presentation.collections.TextRangeCollection recoveredValue2162 = ((com.spire.presentation.ParagraphEx)(recoveredValue2161)).getTextRanges();
                                 ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue2162)).clear();
                                 if (recoveredValue1483 != 0) {
                                    int recoveredValue2163 = 2147483647;
                                    int recoveredValue2164 = (int)(recoveredValue1476);
                                    int recoveredValue2165 = (int)(recoveredValue2136);
                                    int recoveredValue2166 = (int)(recoveredValue1478);
                                    int recoveredValue2167 = (int)(recoveredValue1479);
                                    int recoveredValue2168 = (int)(recoveredValue1480);
                                    int recoveredValue2169 = (int)(recoveredValue1481);
                                    int recoveredValue2170 = (int)(recoveredValue2163);
                                    int recoveredValue2171 = (int)(recoveredValue1483);
                                    com.spire.presentation.PortionEx recoveredValue2172 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                    com.spire.presentation.ParagraphEx recoveredValue2173 = (com.spire.presentation.ParagraphEx)(recoveredValue2161);
                                    int recoveredValue2174 = (int)(recoveredValue1480);
                                    recoveredValue1476 = recoveredValue2164;
                                    recoveredValue1477 = recoveredValue2165;
                                    recoveredValue1478 = recoveredValue2166;
                                    recoveredValue1479 = recoveredValue2167;
                                    recoveredValue1480 = recoveredValue2168;
                                    recoveredValue1481 = recoveredValue2169;
                                    recoveredValue1482 = recoveredValue2170;
                                    recoveredValue1483 = recoveredValue2171;
                                    recoveredValue1484 = recoveredValue2172;
                                    recoveredValue1485 = recoveredValue2173;
                                    recoveredValue1486 = recoveredValue2174;
                                    continue looprecoveredValue1487;
                                 } else {
                                    java.lang.String recoveredValue2175 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                    int recoveredValue2176 = ((java.lang.String)(recoveredValue2175)).length();
                                    int recoveredValue2182;
                                    joinrecoveredValue2177: {
                              if (recoveredValue2136 >= recoveredValue2176) {
                                       recoveredValue2182 = (int)(-1);
                                       break joinrecoveredValue2177;
                                    } else {
                                       java.lang.String recoveredValue2179 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                       int recoveredValue2180 = com.spire.presentation.packages.sprraia.spr_u2516__u222B__uFEFF__u2014_((java.lang.String)(recoveredValue2179), (char[])(recoveredValue2), (int)(recoveredValue2136));
                                       recoveredValue2182 = (int)(recoveredValue2180);
                                       break joinrecoveredValue2177;
                                    }
                                    }
                                    int recoveredValue2183 = recoveredValue2182;
                                    if (recoveredValue2183 >= 0) {
                                       int recoveredValue2184 = (int)(recoveredValue1476);
                                       int recoveredValue2185 = (int)(recoveredValue2136);
                                       int recoveredValue2186 = (int)(recoveredValue1478);
                                       int recoveredValue2187 = (int)(recoveredValue1479);
                                       int recoveredValue2188 = (int)(recoveredValue1480);
                                       int recoveredValue2189 = (int)(recoveredValue1481);
                                       int recoveredValue2190 = (int)(recoveredValue2183);
                                       com.spire.presentation.PortionEx recoveredValue2191 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                       com.spire.presentation.ParagraphEx recoveredValue2192 = (com.spire.presentation.ParagraphEx)(recoveredValue2161);
                                       recoveredValue1466 = recoveredValue2184;
                                       recoveredValue1467 = recoveredValue2185;
                                       recoveredValue1468 = recoveredValue2186;
                                       recoveredValue1469 = recoveredValue2187;
                                       recoveredValue1470 = recoveredValue2188;
                                       recoveredValue1471 = recoveredValue2189;
                                       recoveredValue1472 = recoveredValue2190;
                                       recoveredValue1473 = recoveredValue2191;
                                       recoveredValue1474 = recoveredValue2192;
                                       continue looprecoveredValue1475;
                                    } else {
                                       java.lang.String recoveredValue2193 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                       int recoveredValue2194 = ((java.lang.String)(recoveredValue2193)).length();
                                       int recoveredValue2195 = recoveredValue2194;
                                       int recoveredValue2196 = 1;
                                       int recoveredValue2197 = (int)(recoveredValue1476);
                                       int recoveredValue2198 = (int)(recoveredValue2136);
                                       int recoveredValue2199 = (int)(recoveredValue1478);
                                       int recoveredValue2200 = (int)(recoveredValue1479);
                                       int recoveredValue2201 = (int)(recoveredValue1480);
                                       int recoveredValue2202 = (int)(recoveredValue1481);
                                       int recoveredValue2203 = (int)(recoveredValue2195);
                                       int recoveredValue2204 = (int)(recoveredValue2196);
                                       com.spire.presentation.PortionEx recoveredValue2205 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                       com.spire.presentation.ParagraphEx recoveredValue2206 = (com.spire.presentation.ParagraphEx)(recoveredValue2161);
                                       int recoveredValue2207 = (int)(recoveredValue1480);
                                       recoveredValue1476 = recoveredValue2197;
                                       recoveredValue1477 = recoveredValue2198;
                                       recoveredValue1478 = recoveredValue2199;
                                       recoveredValue1479 = recoveredValue2200;
                                       recoveredValue1480 = recoveredValue2201;
                                       recoveredValue1481 = recoveredValue2202;
                                       recoveredValue1482 = recoveredValue2203;
                                       recoveredValue1483 = recoveredValue2204;
                                       recoveredValue1484 = recoveredValue2205;
                                       recoveredValue1485 = recoveredValue2206;
                                       recoveredValue1486 = recoveredValue2207;
                                       continue looprecoveredValue1487;
                                    }
                                 }
                              } else {
                                 int recoveredValue2208 = (recoveredValue1481 - recoveredValue1477);
                                 int recoveredValue2209 = recoveredValue2208;
                                 joinrecoveredValue2210: {
                           if (recoveredValue2208 <= 0) {
                                    
                                    break joinrecoveredValue2210;
                                 } else {
                                    java.lang.String recoveredValue2212 = ((com.spire.presentation.packages.sprsqy)(arg2)).spr_u2513__u258F_();
                                    java.lang.String recoveredValue2213 = com.spire.presentation.packages.sprxbca.spr_u252A__u2590_((java.lang.String)(recoveredValue2212), (int)(recoveredValue1477), (int)(recoveredValue2209));
                                    ((com.spire.presentation.PortionEx)(recoveredValue1484)).spr_u2523__u3180_((java.lang.String)(recoveredValue2213));
                                    
                                    break joinrecoveredValue2210;
                                 }
                                 }
                                 int recoveredValue2215 = recoveredValue1479 + (1);
                                 int recoveredValue2216 = recoveredValue1481;
                                 java.lang.String recoveredValue2217 = ((com.spire.presentation.PortionEx)(recoveredValue1484)).spr_u2531__u3180_();
                                 int recoveredValue2218 = ((java.lang.String)(recoveredValue2217)).length();
                                 joinrecoveredValue2219: {
                           if (recoveredValue2218 <= 0) {
                                    
                                    break joinrecoveredValue2219;
                                 } else {
                                    com.spire.presentation.collections.TextRangeCollection recoveredValue2221 = ((com.spire.presentation.ParagraphEx)(recoveredValue1485)).getTextRanges();
                                    int recoveredValue2222 = ((com.spire.presentation.collections.TextRangeCollection)(recoveredValue2221)).append((com.spire.presentation.PortionEx)(recoveredValue1484));
                                    
                                    break joinrecoveredValue2219;
                                 }
                                 }
                                 int recoveredValue2224 = ((com.spire.presentation.packages.sprwvn)(recoveredValue430)).size();
                                 if (recoveredValue2215 >= recoveredValue2224) {
                                    int recoveredValue2225 = 2147483647;
                                    int recoveredValue2226 = (int)(recoveredValue1476);
                                    int recoveredValue2227 = (int)(recoveredValue2216);
                                    int recoveredValue2228 = (int)(recoveredValue1478);
                                    int recoveredValue2229 = (int)(recoveredValue2215);
                                    int recoveredValue2230 = (int)(recoveredValue1480);
                                    int recoveredValue2231 = (int)(recoveredValue2225);
                                    int recoveredValue2232 = (int)(recoveredValue1482);
                                    int recoveredValue2233 = (int)(recoveredValue1483);
                                    com.spire.presentation.PortionEx recoveredValue2234 = (com.spire.presentation.PortionEx)(recoveredValue1484);
                                    com.spire.presentation.ParagraphEx recoveredValue2235 = (com.spire.presentation.ParagraphEx)(recoveredValue1485);
                                    int recoveredValue2236 = (int)(recoveredValue1480);
                                    recoveredValue1476 = recoveredValue2226;
                                    recoveredValue1477 = recoveredValue2227;
                                    recoveredValue1478 = recoveredValue2228;
                                    recoveredValue1479 = recoveredValue2229;
                                    recoveredValue1480 = recoveredValue2230;
                                    recoveredValue1481 = recoveredValue2231;
                                    recoveredValue1482 = recoveredValue2232;
                                    recoveredValue1483 = recoveredValue2233;
                                    recoveredValue1484 = recoveredValue2234;
                                    recoveredValue1485 = recoveredValue2235;
                                    recoveredValue1486 = recoveredValue2236;
                                    continue looprecoveredValue1487;
                                 } else {
                                    java.lang.Object recoveredValue2237 = ((com.spire.presentation.packages.sprwvn)(recoveredValue433)).get((int)(recoveredValue2215));
                                    java.lang.Integer recoveredValue2238 = (java.lang.Integer)((java.lang.Object)(recoveredValue2237));
                                    int recoveredValue2239 = ((java.lang.Integer)(recoveredValue2238)).intValue();
                                    int recoveredValue2240 = (recoveredValue1481 + recoveredValue2239);
                                    int recoveredValue2241 = recoveredValue2240;
                                    java.lang.Object recoveredValue2242 = ((com.spire.presentation.packages.sprwvn)(recoveredValue430)).get((int)(recoveredValue2215));
                                    com.spire.presentation.PortionEx recoveredValue2243 = (com.spire.presentation.PortionEx)((java.lang.Object)(recoveredValue2242));
                                    com.spire.presentation.PortionEx recoveredValue2244 = recoveredValue2243;
                                    java.lang.Object recoveredValue2245 = ((com.spire.presentation.packages.sprwvn)(recoveredValue436)).get((int)(recoveredValue2215));
                                    java.lang.Integer recoveredValue2246 = (java.lang.Integer)((java.lang.Object)(recoveredValue2245));
                                    int recoveredValue2247 = ((java.lang.Integer)(recoveredValue2246)).intValue();
                                    int recoveredValue2248 = recoveredValue2247;
                                    int recoveredValue2249 = (int)(recoveredValue2248);
                                    int recoveredValue2250 = (int)(recoveredValue2216);
                                    int recoveredValue2251 = (int)(recoveredValue1478);
                                    int recoveredValue2252 = (int)(recoveredValue2215);
                                    int recoveredValue2253 = (int)(recoveredValue1480);
                                    int recoveredValue2254 = (int)(recoveredValue2241);
                                    int recoveredValue2255 = (int)(recoveredValue1482);
                                    int recoveredValue2256 = (int)(recoveredValue1483);
                                    com.spire.presentation.PortionEx recoveredValue2257 = (com.spire.presentation.PortionEx)(recoveredValue2244);
                                    com.spire.presentation.ParagraphEx recoveredValue2258 = (com.spire.presentation.ParagraphEx)(recoveredValue1485);
                                    int recoveredValue2259 = (int)(recoveredValue1480);
                                    recoveredValue1476 = recoveredValue2249;
                                    recoveredValue1477 = recoveredValue2250;
                                    recoveredValue1478 = recoveredValue2251;
                                    recoveredValue1479 = recoveredValue2252;
                                    recoveredValue1480 = recoveredValue2253;
                                    recoveredValue1481 = recoveredValue2254;
                                    recoveredValue1482 = recoveredValue2255;
                                    recoveredValue1483 = recoveredValue2256;
                                    recoveredValue1484 = recoveredValue2257;
                                    recoveredValue1485 = recoveredValue2258;
                                    recoveredValue1486 = recoveredValue2259;
                                    continue looprecoveredValue1487;
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static void spr_u2476__u3028_(com.spire.presentation.ParagraphEx arg0, int arg1, com.spire.presentation.packages.sprmy arg2, com.spire.presentation.packages.spridz arg3) throws com.spire.presentation.DocumentEditException {
      if (!(arg3 != null)) {
         return;
      }
      com.spire.presentation.TextParagraphProperties recoveredValue0 = ((com.spire.presentation.ParagraphPropertiesEx)(arg0)).spr_u201D_;
      com.spire.presentation.TextParagraphProperties recoveredValue1 = recoveredValue0;
      int recoveredValue2 = (arg1 >> 10);
      int recoveredValue3 = (recoveredValue2 & 15);
      int recoveredValue4 = recoveredValue3;
      com.spire.presentation.packages.sprwvn recoveredValue5 = ((com.spire.presentation.packages.spridz)(arg3)).spr_u203C_;
      int recoveredValue6 = ((com.spire.presentation.packages.sprwvn)(recoveredValue5)).size();
      if (recoveredValue3 >= recoveredValue6) {
         return;
      } else {
         com.spire.presentation.packages.sprwvn recoveredValue7 = ((com.spire.presentation.packages.spridz)(arg3)).spr_u203C_;
         java.lang.Object recoveredValue8 = ((com.spire.presentation.packages.sprwvn)(recoveredValue7)).get((int)(recoveredValue4));
         com.spire.presentation.packages.sprnwy recoveredValue9 = (com.spire.presentation.packages.sprnwy)((java.lang.Object)(recoveredValue8));
         com.spire.presentation.packages.sprnwy recoveredValue10 = recoveredValue9;
         int recoveredValue11 = ((com.spire.presentation.packages.sprnwy)(recoveredValue9)).spr_u2586__u2590_();
         if (recoveredValue11 == 0) {
            return;
         } else {
            com.spire.presentation.TextBulletType recoveredValue12 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).getTextTextBulletType();
            com.spire.presentation.TextBulletType recoveredValue13 = com.spire.presentation.TextBulletType.NONE;
            if (((java.lang.Object)(recoveredValue12)) == ((java.lang.Object)(recoveredValue13))) {
               return;
            } else {
               int recoveredValue14 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2586__u2590_();
               int recoveredValue15 = (recoveredValue14 & 8388608);
               if (recoveredValue15 == 0) {
                  int recoveredValue16 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2586__u2590_();
                  int recoveredValue17 = (recoveredValue16 & 33554432);
                  if (recoveredValue17 == 0) {
                     int recoveredValue18 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2586__u2590_();
                     int recoveredValue19 = (recoveredValue18 & 16777216);
                     if (recoveredValue19 == 0) {
                        return;
                     } else {
                        short recoveredValue20 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u250F__u2590_();
                        int recoveredValue21 = (recoveredValue20 & 255);
                        long recoveredValue22 = (long)(recoveredValue21);
                        com.spire.presentation.NumberedBulletStyle recoveredValue23 = com.spire.presentation.NumberedBulletStyle.getNumberedBulletStyleFromValue((long)(recoveredValue22));
                        com.spire.presentation.NumberedBulletStyle recoveredValue24 = com.spire.presentation.packages.spronca.spr_u257A__u2154_((com.spire.presentation.NumberedBulletStyle)(recoveredValue23));
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStyle((com.spire.presentation.NumberedBulletStyle)(recoveredValue24));
                        short recoveredValue25 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2157__u258F_();
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStartWith((short)(recoveredValue25));
                        com.spire.presentation.TextBulletType recoveredValue26 = com.spire.presentation.TextBulletType.NUMBERED;
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).spr_u00A9_ = recoveredValue26;
                        return;
                     }
                  } else {
                     short recoveredValue27 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2243__u2590_();
                     if (recoveredValue27 <= 0) {
                        int recoveredValue28 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2586__u2590_();
                        int recoveredValue29 = (recoveredValue28 & 16777216);
                        if (recoveredValue29 == 0) {
                           return;
                        } else {
                           short recoveredValue30 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u250F__u2590_();
                           int recoveredValue31 = (recoveredValue30 & 255);
                           long recoveredValue32 = (long)(recoveredValue31);
                           com.spire.presentation.NumberedBulletStyle recoveredValue33 = com.spire.presentation.NumberedBulletStyle.getNumberedBulletStyleFromValue((long)(recoveredValue32));
                           com.spire.presentation.NumberedBulletStyle recoveredValue34 = com.spire.presentation.packages.spronca.spr_u257A__u2154_((com.spire.presentation.NumberedBulletStyle)(recoveredValue33));
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStyle((com.spire.presentation.NumberedBulletStyle)(recoveredValue34));
                           short recoveredValue35 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2157__u258F_();
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStartWith((short)(recoveredValue35));
                           com.spire.presentation.TextBulletType recoveredValue36 = com.spire.presentation.TextBulletType.NUMBERED;
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).spr_u00A9_ = recoveredValue36;
                           return;
                        }
                     } else {
                        com.spire.presentation.TextBulletType recoveredValue37 = com.spire.presentation.TextBulletType.NUMBERED;
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).spr_u00A9_ = recoveredValue37;
                        com.spire.presentation.NumberedBulletStyle recoveredValue38 = com.spire.presentation.NumberedBulletStyle.BULLET_ARABIC_PERIOD;
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStyle((com.spire.presentation.NumberedBulletStyle)(recoveredValue38));
                        ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStartWith((short)((short)(1)));
                        int recoveredValue39 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2586__u2590_();
                        int recoveredValue40 = (recoveredValue39 & 16777216);
                        if (recoveredValue40 == 0) {
                           return;
                        } else {
                           short recoveredValue41 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u250F__u2590_();
                           int recoveredValue42 = (recoveredValue41 & 255);
                           long recoveredValue43 = (long)(recoveredValue42);
                           com.spire.presentation.NumberedBulletStyle recoveredValue44 = com.spire.presentation.NumberedBulletStyle.getNumberedBulletStyleFromValue((long)(recoveredValue43));
                           com.spire.presentation.NumberedBulletStyle recoveredValue45 = com.spire.presentation.packages.spronca.spr_u257A__u2154_((com.spire.presentation.NumberedBulletStyle)(recoveredValue44));
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStyle((com.spire.presentation.NumberedBulletStyle)(recoveredValue45));
                           short recoveredValue46 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2157__u258F_();
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStartWith((short)(recoveredValue46));
                           com.spire.presentation.TextBulletType recoveredValue47 = com.spire.presentation.TextBulletType.NUMBERED;
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).spr_u00A9_ = recoveredValue47;
                           return;
                        }
                     }
                  }
               } else {
                  com.spire.presentation.PictureShape recoveredValue48 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).spr_u257A__u3027_();
                  short recoveredValue49 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u246B__u2586_();
                  java.lang.Integer recoveredValue50 = java.lang.Integer.valueOf((int)(recoveredValue49));
                  java.lang.Object recoveredValue51 = ((com.spire.presentation.packages.sprmy)(arg2)).spr_u2447__u00A9_((java.lang.Object)(recoveredValue50));
                  com.spire.presentation.packages.sprrar recoveredValue52 = (com.spire.presentation.packages.sprrar)((java.lang.Object)(recoveredValue51));
                  ((com.spire.presentation.PictureShape)(recoveredValue48)).setEmbedImage((com.spire.presentation.drawing.IImageData)(recoveredValue52));
                  com.spire.presentation.PictureShape recoveredValue53 = ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).spr_u257A__u3027_();
                  com.spire.presentation.drawing.IImageData recoveredValue54 = ((com.spire.presentation.PictureShape)(recoveredValue53)).getEmbedImage();
                  if (recoveredValue54 == null) {
                     int recoveredValue55 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2586__u2590_();
                     int recoveredValue56 = (recoveredValue55 & 33554432);
                     if (recoveredValue56 == 0) {
                        int recoveredValue57 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2586__u2590_();
                        int recoveredValue58 = (recoveredValue57 & 16777216);
                        if (recoveredValue58 == 0) {
                           return;
                        } else {
                           short recoveredValue59 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u250F__u2590_();
                           int recoveredValue60 = (recoveredValue59 & 255);
                           long recoveredValue61 = (long)(recoveredValue60);
                           com.spire.presentation.NumberedBulletStyle recoveredValue62 = com.spire.presentation.NumberedBulletStyle.getNumberedBulletStyleFromValue((long)(recoveredValue61));
                           com.spire.presentation.NumberedBulletStyle recoveredValue63 = com.spire.presentation.packages.spronca.spr_u257A__u2154_((com.spire.presentation.NumberedBulletStyle)(recoveredValue62));
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStyle((com.spire.presentation.NumberedBulletStyle)(recoveredValue63));
                           short recoveredValue64 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2157__u258F_();
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStartWith((short)(recoveredValue64));
                           com.spire.presentation.TextBulletType recoveredValue65 = com.spire.presentation.TextBulletType.NUMBERED;
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).spr_u00A9_ = recoveredValue65;
                           return;
                        }
                     } else {
                        short recoveredValue66 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2243__u2590_();
                        if (recoveredValue66 <= 0) {
                           int recoveredValue67 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2586__u2590_();
                           int recoveredValue68 = (recoveredValue67 & 16777216);
                           if (recoveredValue68 == 0) {
                              return;
                           } else {
                              short recoveredValue69 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u250F__u2590_();
                              int recoveredValue70 = (recoveredValue69 & 255);
                              long recoveredValue71 = (long)(recoveredValue70);
                              com.spire.presentation.NumberedBulletStyle recoveredValue72 = com.spire.presentation.NumberedBulletStyle.getNumberedBulletStyleFromValue((long)(recoveredValue71));
                              com.spire.presentation.NumberedBulletStyle recoveredValue73 = com.spire.presentation.packages.spronca.spr_u257A__u2154_((com.spire.presentation.NumberedBulletStyle)(recoveredValue72));
                              ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStyle((com.spire.presentation.NumberedBulletStyle)(recoveredValue73));
                              short recoveredValue74 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2157__u258F_();
                              ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStartWith((short)(recoveredValue74));
                              com.spire.presentation.TextBulletType recoveredValue75 = com.spire.presentation.TextBulletType.NUMBERED;
                              ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).spr_u00A9_ = recoveredValue75;
                              return;
                           }
                        } else {
                           com.spire.presentation.TextBulletType recoveredValue76 = com.spire.presentation.TextBulletType.NUMBERED;
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).spr_u00A9_ = recoveredValue76;
                           com.spire.presentation.NumberedBulletStyle recoveredValue77 = com.spire.presentation.NumberedBulletStyle.BULLET_ARABIC_PERIOD;
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStyle((com.spire.presentation.NumberedBulletStyle)(recoveredValue77));
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStartWith((short)((short)(1)));
                           int recoveredValue78 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2586__u2590_();
                           int recoveredValue79 = (recoveredValue78 & 16777216);
                           if (recoveredValue79 == 0) {
                              return;
                           } else {
                              short recoveredValue80 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u250F__u2590_();
                              int recoveredValue81 = (recoveredValue80 & 255);
                              long recoveredValue82 = (long)(recoveredValue81);
                              com.spire.presentation.NumberedBulletStyle recoveredValue83 = com.spire.presentation.NumberedBulletStyle.getNumberedBulletStyleFromValue((long)(recoveredValue82));
                              com.spire.presentation.NumberedBulletStyle recoveredValue84 = com.spire.presentation.packages.spronca.spr_u257A__u2154_((com.spire.presentation.NumberedBulletStyle)(recoveredValue83));
                              ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStyle((com.spire.presentation.NumberedBulletStyle)(recoveredValue84));
                              short recoveredValue85 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2157__u258F_();
                              ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStartWith((short)(recoveredValue85));
                              com.spire.presentation.TextBulletType recoveredValue86 = com.spire.presentation.TextBulletType.NUMBERED;
                              ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).spr_u00A9_ = recoveredValue86;
                              return;
                           }
                        }
                     }
                  } else {
                     com.spire.presentation.TextBulletType recoveredValue87 = com.spire.presentation.TextBulletType.PICTURE;
                     ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).spr_u00A9_ = recoveredValue87;
                     int recoveredValue88 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2586__u2590_();
                     int recoveredValue89 = (recoveredValue88 & 33554432);
                     if (recoveredValue89 == 0) {
                        int recoveredValue90 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2586__u2590_();
                        int recoveredValue91 = (recoveredValue90 & 16777216);
                        if (recoveredValue91 == 0) {
                           return;
                        } else {
                           short recoveredValue92 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u250F__u2590_();
                           int recoveredValue93 = (recoveredValue92 & 255);
                           long recoveredValue94 = (long)(recoveredValue93);
                           com.spire.presentation.NumberedBulletStyle recoveredValue95 = com.spire.presentation.NumberedBulletStyle.getNumberedBulletStyleFromValue((long)(recoveredValue94));
                           com.spire.presentation.NumberedBulletStyle recoveredValue96 = com.spire.presentation.packages.spronca.spr_u257A__u2154_((com.spire.presentation.NumberedBulletStyle)(recoveredValue95));
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStyle((com.spire.presentation.NumberedBulletStyle)(recoveredValue96));
                           short recoveredValue97 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2157__u258F_();
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStartWith((short)(recoveredValue97));
                           com.spire.presentation.TextBulletType recoveredValue98 = com.spire.presentation.TextBulletType.NUMBERED;
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).spr_u00A9_ = recoveredValue98;
                           return;
                        }
                     } else {
                        short recoveredValue99 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2243__u2590_();
                        if (recoveredValue99 <= 0) {
                           int recoveredValue100 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2586__u2590_();
                           int recoveredValue101 = (recoveredValue100 & 16777216);
                           if (recoveredValue101 == 0) {
                              return;
                           } else {
                              short recoveredValue102 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u250F__u2590_();
                              int recoveredValue103 = (recoveredValue102 & 255);
                              long recoveredValue104 = (long)(recoveredValue103);
                              com.spire.presentation.NumberedBulletStyle recoveredValue105 = com.spire.presentation.NumberedBulletStyle.getNumberedBulletStyleFromValue((long)(recoveredValue104));
                              com.spire.presentation.NumberedBulletStyle recoveredValue106 = com.spire.presentation.packages.spronca.spr_u257A__u2154_((com.spire.presentation.NumberedBulletStyle)(recoveredValue105));
                              ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStyle((com.spire.presentation.NumberedBulletStyle)(recoveredValue106));
                              short recoveredValue107 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2157__u258F_();
                              ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStartWith((short)(recoveredValue107));
                              com.spire.presentation.TextBulletType recoveredValue108 = com.spire.presentation.TextBulletType.NUMBERED;
                              ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).spr_u00A9_ = recoveredValue108;
                              return;
                           }
                        } else {
                           com.spire.presentation.TextBulletType recoveredValue109 = com.spire.presentation.TextBulletType.NUMBERED;
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).spr_u00A9_ = recoveredValue109;
                           com.spire.presentation.NumberedBulletStyle recoveredValue110 = com.spire.presentation.NumberedBulletStyle.BULLET_ARABIC_PERIOD;
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStyle((com.spire.presentation.NumberedBulletStyle)(recoveredValue110));
                           ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStartWith((short)((short)(1)));
                           int recoveredValue111 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2586__u2590_();
                           int recoveredValue112 = (recoveredValue111 & 16777216);
                           if (recoveredValue112 == 0) {
                              return;
                           } else {
                              short recoveredValue113 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u250F__u2590_();
                              int recoveredValue114 = (recoveredValue113 & 255);
                              long recoveredValue115 = (long)(recoveredValue114);
                              com.spire.presentation.NumberedBulletStyle recoveredValue116 = com.spire.presentation.NumberedBulletStyle.getNumberedBulletStyleFromValue((long)(recoveredValue115));
                              com.spire.presentation.NumberedBulletStyle recoveredValue117 = com.spire.presentation.packages.spronca.spr_u257A__u2154_((com.spire.presentation.NumberedBulletStyle)(recoveredValue116));
                              ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStyle((com.spire.presentation.NumberedBulletStyle)(recoveredValue117));
                              short recoveredValue118 = ((com.spire.presentation.packages.sprnwy)(recoveredValue10)).spr_u2157__u258F_();
                              ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).setNumberedBulletStartWith((short)(recoveredValue118));
                              com.spire.presentation.TextBulletType recoveredValue119 = com.spire.presentation.TextBulletType.NUMBERED;
                              ((com.spire.presentation.TextParagraphProperties)(recoveredValue1)).spr_u00A9_ = recoveredValue119;
                              return;
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private static java.lang.String spr_u252A__u2590_(java.lang.String arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg1 + arg2);
      int recoveredValue1 = ((java.lang.String)(arg0)).length();
      if (recoveredValue0 < recoveredValue1) {
         if (!(arg2 <= 0)) {
            int recoveredValue2 = (arg1 + arg2);
            java.lang.String recoveredValue3 = ((java.lang.String)(arg0)).substring((int)(arg1), (int)(recoveredValue2));
            return (java.lang.String)(recoveredValue3);
         }
         java.lang.String recoveredValue4 = "";
         return (java.lang.String)(recoveredValue4);
      } else {
         int recoveredValue5 = ((java.lang.String)(arg0)).length();
         int recoveredValue6 = (recoveredValue5 - arg1);
         int recoveredValue7 = recoveredValue6;
         if (!(recoveredValue7 <= 0)) {
            int recoveredValue8 = (arg1 + recoveredValue7);
            java.lang.String recoveredValue9 = ((java.lang.String)(arg0)).substring((int)(arg1), (int)(recoveredValue8));
            return (java.lang.String)(recoveredValue9);
         }
         java.lang.String recoveredValue10 = "";
         return (java.lang.String)(recoveredValue10);
      }
   }

   private static com.spire.presentation.TriState spr_u2555__u3028_(int arg0, int arg1, int arg2) {
      int recoveredValue0 = (arg0 & arg2);
      if (!(recoveredValue0 == 0)) {
         int recoveredValue1 = (arg1 & arg2);
         if (!(recoveredValue1 == 0)) {
            com.spire.presentation.TriState recoveredValue2 = com.spire.presentation.TriState.TRUE;
            return (com.spire.presentation.TriState)(recoveredValue2);
         }
         com.spire.presentation.TriState recoveredValue3 = com.spire.presentation.TriState.FALSE;
         return (com.spire.presentation.TriState)(recoveredValue3);
      }
      com.spire.presentation.TriState recoveredValue4 = com.spire.presentation.TriState.NULL;
      return (com.spire.presentation.TriState)(recoveredValue4);
   }

   private com.spire.presentation.TextFont spr_u215A__u3027_(com.spire.presentation.TextFont[] arg0, short arg1) {
      if (!(arg1 >= 0)) {
         return (com.spire.presentation.TextFont)(null);
      }
      com.spire.presentation.TextFont recoveredValue0 = arg0[arg1];
      return (com.spire.presentation.TextFont)(recoveredValue0);
   }
}
