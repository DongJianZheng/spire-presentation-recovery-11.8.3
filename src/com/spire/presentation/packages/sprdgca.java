package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.AppException;
import com.spire.presentation.Cell;
import com.spire.presentation.CellCollection;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.DocumentReadException;
import com.spire.presentation.ITable;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.LineJoinType;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PlaceholderEx;
import com.spire.presentation.PortionEx;
import com.spire.presentation.Shape;
import com.spire.presentation.ShapeCollection;
import com.spire.presentation.TableBorderType;
import com.spire.presentation.TableColumn;
import com.spire.presentation.TableRow;
import com.spire.presentation.TableStylePreset;
import com.spire.presentation.TextAlignmentType;
import com.spire.presentation.TextAnchorType;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.TextStyle;
import com.spire.presentation.Theme;
import com.spire.presentation.TriState;
import com.spire.presentation.VerticalTextType;
import com.spire.presentation.collections.ColumnCollection;
import com.spire.presentation.collections.TableRowCollection;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.GraphicFrame;
import java.awt.Color;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

public final class sprdgca extends sprjnr implements ITable {
   public sprigca spr_u00A7_;
   private static final String spr_u2046_ = "Can not break merged cells";
   private static final double spr_u2122_ = 1.0;
   private boolean spr_u2021_;
   private TableRowCollection spr_u2022_;
   private boolean spr_u00AE_;
   private ColumnCollection spr_u00A9_;
   public sprlzia spr_u2019_;
   public static final double spr_u00B6_ = 3.937007874015748E-5;
   private sprtyo spr_u201C_;
   public sprnoca spr_u2018_;
   private byte spr_u2020_ = 0;
   private boolean spr_u2026_;
   private sprsxba[][] spr_u201D_;
   public static String[] spr_u2031_;

   @Override
   public boolean getFirstCol() {
      return (this.spr_u2020_ & 255 & 4) != 0;
   }

   public void spr_u244A__u2153_/* $VF was: spr⑊⅓ */(sprsxba[][] asprsxba, spraeca spraeca) throws Exception {
      int a = this.spr_u2022_.getCount();
      int j = this.spr_u00A9_.getCount();
      double d0 = 0.0;

      int ax;
      for (int l1 = ax = 0; l1 < a; l1 = ++ax) {
         TableRow axx;
         d0 = ((axx = this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(ax)).spr_u201D_ = d0) + Math.max(axx.spr_u2019__u3028_/* $VF was: spr’〨 */(), 1.0);

         int axxx;
         for (l1 = axxx = 0; l1 < j; l1 = ++axxx) {
            Cell axxxx;
            if ((axxxx = axx.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxx)).spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null) {
               Cell cell2;
               if (axxxx.getVerticalTextType() != VerticalTextType.VERTICAL
                  && axxxx.getVerticalTextType() != VerticalTextType.VERTICAL_270
                  && axxxx.getVerticalTextType() != VerticalTextType.EAST_ASIAN_VERTICAL
                  && axxxx.getVerticalTextType() != VerticalTextType.MONGOLIAN_VERTICAL) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axxxx.getTextFrame(), sprxbca.class)
                     .spr_u25A8__u3028_/* $VF was: spr▨〨 */((float)(axxxx.getWidth() - axxxx.getMarginLeft() - axxxx.getMarginRight()), 0.0F, asprsxba[ax][axxx], spraeca);
                  cell2 = axxxx;
               } else {
                  ((sprxbca)axxxx.getTextFrame()).spr_u00AC_ = axxxx.getVerticalTextType();
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axxxx.getTextFrame(), sprxbca.class)
                     .spr_u25A8__u3028_/* $VF was: spr▨〨 */(
                        (float)(axxxx.getWidth() - axxxx.getMarginLeft() - axxxx.getMarginRight()),
                        (float)(axxxx.getHeight() - axxxx.getMarginTop() - axxxx.getMarginBottom()),
                        asprsxba[ax][axxx],
                        spraeca
                     );
                  cell2 = axxxx;
               }

               cell2.getTextFrame().isCentered(axxxx.getAnchorCenter());
               l1 = ax;
            } else {
               axxxx = axxxx.spr_u252C__u2157_/* $VF was: spr┬⅗ */();
               l1 = ax;
            }

            int axxxxx;
            if ((axxxxx = l1 - axxxx.getRowSpan() + 1) >= 0 && axxxx.spr_u322E__u20DE__u2157_/* $VF was: spr㈮⃞⅗ */() == this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxxxx)) {
               double d1 = axxxx.spr_u322E__u20DE__u2157_/* $VF was: spr㈮⃞⅗ */().spr_u201D_
                  + spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axxxx.getTextFrame(), sprxbca.class).spr_u2326_.spr_u232E__u2013_/* $VF was: spr⌮– */()
                  + axxxx.getMarginTop()
                  + axxxx.getMarginBottom();
               if (this.spr_u00AE_ && this.spr_u201C_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(ax)) {
                  d1 += Double.valueOf(String.valueOf(this.spr_u201C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(ax)));
               }

               if (d1 > d0) {
                  d0 = d1;
               }
            }
         }
      }

      this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(a).spr_u201D_ = d0;

      for (int k1 = ax = 0; k1 < a; k1 = ++ax) {
         TableRow tablerow1 = this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(ax);
         int j1 = 0;

         while (j1 < j) {
            Cell cell1;
            if ((cell1 = tablerow1.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(j1)).spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null) {
               if (cell1.getVerticalTextType() != VerticalTextType.VERTICAL
                  && cell1.getVerticalTextType() != VerticalTextType.VERTICAL_270
                  && cell1.getVerticalTextType() != VerticalTextType.EAST_ASIAN_VERTICAL
                  && cell1.getVerticalTextType() != VerticalTextType.MONGOLIAN_VERTICAL) {
                  if (((sprxbca)cell1.getTextFrame()).spr_u2326_.spr_u21AE_ == TextAnchorType.DISTRIBUTED
                     || ((sprxbca)cell1.getTextFrame()).spr_u2326_.spr_u21AE_ == TextAnchorType.JUSTIFIED) {
                     ((sprxbca)cell1.getTextFrame()).spr_u2326_.spr_u21AE_ = TextAnchorType.BOTTOM;
                  }

                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(cell1.getTextFrame(), sprxbca.class)
                     .spr_u2326_
                     .spr_uFE34__u3028_(
                        (float)(
                           this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(ax + cell1.getRowSpan()).spr_u201D_
                              - tablerow1.spr_u201D_
                              - cell1.getMarginTop()
                              - cell1.getMarginBottom()
                        ),
                        0.0F
                     );
                  k1 = j1;
               } else {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(cell1.getTextFrame(), sprxbca.class)
                     .spr_u2326_
                     .spr_uFE34__u3028_(
                        (float)(
                           this.spr_u00A9_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(j1 + cell1.getColSpan()).spr_u201D_
                              - this.spr_u00A9_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(j1).spr_u201D_
                              - cell1.getMarginTop()
                              - cell1.getMarginBottom()
                        ),
                        0.0F
                     );
                  k1 = j1;
               }

               j1 = k1 + cell1.getColSpan();
            } else {
               j1 += cell1.spr_u252C__u2157_/* $VF was: spr┬⅗ */().getColSpan();
            }
         }
      }
   }

   @Override
   public void setHorizontalBanding(boolean i) {
      sprdgca sprdgca;
      if (i) {
         sprdgca = this;
         this.spr_u2020_ = (byte)(this.spr_u2020_ | 32);
      } else {
         sprdgca = this;
         this.spr_u2020_ = (byte)(this.spr_u2020_ & -33);
      }

      sprdgca.spr_u2541__u2153_/* $VF was: spr╁⅓ */();
   }

   @Override
   public void spr_u06E9__u2540_/* $VF was: spr۩╀ */() throws Exception {
      if (!this.spr_u2026_ && !this.spr_u2021_) {
         this.spr_u2021_ = true;
         this.spr_u244A__u2153_/* $VF was: spr⑊⅓ */(this.spr_u2247__u2153_/* $VF was: spr≇⅓ */(), null);
         GraphicFrame a = this.spr_u2440__u253F_/* $VF was: spr⑀┿ */();
         this.spr_u322E__u20DE__u253F_/* $VF was: spr㈮⃞┿ */(
            new GraphicFrame(
               a.getLeft(),
               a.getTop(),
               this.spr_u00A9_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(this.spr_u00A9_.getCount()).spr_u201D_,
               this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(this.spr_u2022_.getCount()).spr_u201D_,
               a.isFlipX(),
               a.isFlipY(),
               a.getRotation()
            )
         );
         this.spr_u2026_ = true;
         this.spr_u2021_ = false;
      }
   }

   @Override
   public void setRightToLeft(boolean i) {
      if (i) {
         this.spr_u2020_ = (byte)(this.spr_u2020_ | 1);
      } else {
         this.spr_u2020_ = (byte)(this.spr_u2020_ & -2);
      }
   }

   @Override
   public void setLastCol(boolean i) {
      sprdgca sprdgca;
      if (i) {
         sprdgca = this;
         this.spr_u2020_ = (byte)(this.spr_u2020_ | 16);
      } else {
         sprdgca = this;
         this.spr_u2020_ = (byte)(this.spr_u2020_ & -17);
      }

      sprdgca.spr_u2541__u2153_/* $VF was: spr╁⅓ */();
   }

   @Override
   public void distributeColumns(int i, int j) throws Exception {
      if (i < 0 || j >= this.getColumnsList().getCount()) {
         throw new Exception(
            sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ",.>(+\u001906*71\u00131>:\"\u007f5-z:4;\u001906*71\u00131>:\"\u007f3,z3?,)\u007f.7;1zoz0(\u007f5*.\u007f59z-;1=:t"
            )
         );
      }

      if (i > j) {
         throw new Exception(
            sprtsq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001b\u0006\t\u0000\u001c1\u0007\u001e\u001d\u001f\u0006;\u0006\u0016\r\nH\u001f\u001d\u0001\u001cR\n\u0017H\u001e\r\u0001\u001bR\u001c\u001a\t\u001cH\u0017\u0006\u0016+\u001d\u0004\u0007\u0005\u001c!\u001c\f\u0017\u0010RI"
            )
         );
      }

      if (i != j) {
         this.spr_u06E9__u2540_/* $VF was: spr۩╀ */();
         double d0 = (this.getColumnsList().get(j + 1).spr_u201D_ - this.getColumnsList().get(i).spr_u201D_) / (j - i + 1);

         int a;
         for (int l = a = j; l >= i; l = a) {
            this.getColumnsList().get(a--).setWidth(d0);
         }
      }
   }

   @Override
   public void spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz sprdpz) throws Exception {
      if (this.spr_uFE3B_ == null) {
         sprnxy a = this.getParent().spr_u203B__u2591_/* $VF was: spr※░ */();
         this.spr_uFE3B_ = this.spr_u00AC_.spr_u2023_.spr_uFE3B_.spr_u25A1__u253B_/* $VF was: spr□┻ */("graphicFrame", "http://schemas.openxmlformats.org/presentationml/2006/main");
         this.spr_u2587__u253F_/* $VF was: spr▇┿ */("nvGraphicFramePr", null);
         sprunz ax = ((sprohz)this.spr_uFE3B_).spr_u2594__u2557_/* $VF was: spr▔╗ */();
         ax.spr_u257B__u250F_/* $VF was: spr╻┏ */("http://schemas.openxmlformats.org/drawingml/2006/table");
         ax.spr_u25A1__u253B_/* $VF was: spr□┻ */("tbl", ax.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      }

      sprhfr a;
      sprhfr ax;
      sprhfr axx;
      String s;
      sprhfr sprhfrxxx;
      label62: {
         sprohz sprohz = (sprohz)this.spr_uFE3B_;
         s = "http://schemas.openxmlformats.org/drawingml/2006/main";
         sprhfrxxx = a = sprohz.spr_u2594__u2557_/* $VF was: spr▔╗ */().spr_u2120__u253A_/* $VF was: spr℠┺ */("tbl", s);
         ax = sprhfrxxx.spr_u232D__u253B_/* $VF was: spr⌭┻ */("tblPr", s);
         sprhfrxxx.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
         sprhfrxxx.spr_u2554__u253B_/* $VF was: spr╔┻ */(ax);
         axx = ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", s);
         ax.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
         this.spr_u233B_.spr_u2021__u2539_/* $VF was: spr‡┹ */(ax);
         this.spr_u203C_.spr_u2021__u2539_/* $VF was: spr‡┹ */(ax);
         if (this.spr_u25A8__u2153_/* $VF was: spr▨⅓ */()) {
            if (this.spr_u00A7_ != null) {
               sprhfrxxx = axx;
               this.spr_u00A7_.spr_u203B__u253A_/* $VF was: spr※┺ */(ax);
               break label62;
            }
         } else if (!sprlzia.spr_u215C__u2327__uFEFF__u2014_/* $VF was: spr⅜⌧﻿— */(this.spr_u2019_, sprlzia.spr_u2026_)) {
            sprhfr axxx = ax.spr_u25A1__u253B_/* $VF was: spr□┻ */("tableStyleId", s);
            axxx.spr_u2517__u253B_/* $VF was: spr┗┻ */("{" + this.spr_u2019_.toString().toUpperCase() + "}");
            sprdpz.spr_u201D_.put(this.spr_u2019_, this.spr_u2019_);
         }

         sprhfrxxx = axx;
      }

      if (sprhfrxxx != null) {
         ax.spr_u2554__u253B_/* $VF was: spr╔┻ */(axx);
      }

      ax.spr_u258B__u253A_/* $VF was: spr▋┺ */("rtl", "", this.getRightToLeft(), false);
      ax.spr_u258B__u253A_/* $VF was: spr▋┺ */("firstRow", "", this.getFirstRow(), false);
      ax.spr_u258B__u253A_/* $VF was: spr▋┺ */("firstCol", "", this.getFirstCol(), false);
      ax.spr_u258B__u253A_/* $VF was: spr▋┺ */("lastRow", "", this.getLastRow(), false);
      ax.spr_u258B__u253A_/* $VF was: spr▋┺ */("lastCol", "", this.getLastCol(), false);
      ax.spr_u258B__u253A_/* $VF was: spr▋┺ */("bandRow", "", this.getHorizontalBanding(), false);
      ax.spr_u258B__u253A_/* $VF was: spr▋┺ */("bandCol", "", this.getVerticalBanding(), false);
      sprhfr sprhfrx = a.spr_u25A1__u253B_/* $VF was: spr□┻ */("tblGrid", s);
      TableRow tablerow = (TableRow)this.spr_u2022_.spr_u2031_.get(0);

      int axxx;
      for (int k = axxx = 0; k < this.spr_u00A9_.getCount(); k = ++axxx) {
         TableColumn tablecolumn = this.spr_u00A9_.get(axxx);
         sprhfr sprhfrxx = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("gridCol", s);
         Cell axxxx = tablerow.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxx);
         double axxxxx = tablerow.spr_u2533__u3028_/* $VF was: spr┳〨 */(axxx + 1) - tablerow.spr_u2533__u3028_/* $VF was: spr┳〨 */(axxx);
         double axxxxxx = axxxx.getMarginLeft() + axxxx.getMarginRight() + 2.0;
         sprhfrxx.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("w", "", ((CellCollection)tablecolumn).spr_u2031_ ? axxxxx : Math.max(axxxxx, axxxxxx));
         if (this.spr_u00A9_.get(axxx).spr_u2026_ != null) {
            this.spr_u00A9_.get(axxx).spr_u2026_.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfrxx);
         }
      }

      for (int l = axxx = 0; l < this.spr_u2022_.getCount(); l = ++axxx) {
         tablerow = this.spr_u2022_.get(axxx);
         sprhfr sprhfrxx = a.spr_u25A1__u253B_/* $VF was: spr□┻ */("tr", s);
         int i1 = 0;
         sprhfrxx.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("h", "", tablerow.spr_u2019__u3028_/* $VF was: spr’〨 */());

         for (int j = 0; i1 < tablerow.getCount(); i1 = j) {
            Cell cell1 = tablerow.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(j);
            j++;
            cell1.spr_u21C6__u3028_/* $VF was: spr⇆〨 */(sprhfrxx, "tc", s);
         }

         if (tablerow.spr_u2026_ != null) {
            tablerow.spr_u2026_.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfrxx);
         }
      }

      super.spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz);
   }

   @Override
   public boolean getLastCol() {
      return (this.spr_u2020_ & 255 & 16) != 0;
   }

   public void spr_u2541__u2153_/* $VF was: spr╁⅓ */() {
      this.spr_u201D_ = (sprsxba[][])null;
      this.spr_u2026_ = false;
   }

   public Cell spr_u2327__u3180_/* $VF was: spr⌧ㆀ */(int i, int j) {
      return this.spr_u00A9_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i).spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(j);
   }

   @Override
   public void setTableBorder(TableBorderType tablebordertype, double d0, Color color) {
      this.spr_u2018__u2018_/* $VF was: spr‘‘ */(tablebordertype, d0, sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(color));
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "tableStyle";
      astring[1] = "tableStyleId";
      spr_u2031_ = astring;
   }

   @Override
   public void setStylePreset(TableStylePreset tablestylepreset) {
      sprdgca sprdgca;
      if (tablestylepreset == TableStylePreset.NONE) {
         sprdgca = this;
         this.spr_u00A7_ = null;
         this.spr_u2019_ = sprlzia.spr_u2026_;
      } else {
         sprlzia a;
         if (sprlzia.spr_u215C__u2327__uFEFF__u2014_/* $VF was: spr⅜⌧﻿— */(a = sprmzba.spr_u2339__u3028_/* $VF was: spr⌹〨 */(tablestylepreset), sprlzia.spr_u2026_)) {
            return;
         }

         sprdgca = this;
         this.spr_u2019_ = a;
         this.spr_u00A7_ = this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u233B_.spr_u233A__u3028_/* $VF was: spr⌺〨 */(a);
      }

      sprdgca.spr_u2541__u2153_/* $VF was: spr╁⅓ */();
   }

   @Override
   public void distributeRows(int i, int j) throws Exception {
      if (i < 0 || j >= this.getTableRows().getCount()) {
         throw new Exception(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */(")+;-.\r5(\u00131>:\"\u007f5-z:4;\b0-\u00164;?'z6)\u007f6:),zoz0(\u007f5*.\u007f59z-;1=:t"));
      }

      if (i > j) {
         throw new Exception(
            sprtsq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u001b\u0006\t\u0000\u001c \u0007\u0005!\u001c\f\u0017\u0010R\u0005\u0007\u001b\u0006H\u0010\rR\u0004\u0017\u001b\u0001H\u0006\u0000\u0013\u0006R\r\u001c\f \u0007\u0005!\u001c\f\u0017\u0010"
            )
         );
      }

      if (i != j) {
         this.spr_u06E9__u2540_/* $VF was: spr۩╀ */();
         double d0 = (this.getTableRows().get(j + 1).spr_u201D_ - this.getTableRows().get(i).spr_u201D_) / (j - i + 1);

         int a;
         for (int l = a = j; l >= i; l = a) {
            this.getTableRows().get(a--).setHeight(d0);
         }
      }
   }

   @Override
   public void spr_u2551__u253F_/* $VF was: spr║┿ */(spragp spragp) throws Exception {
      if (!this.spr_u25A8__u2153_/* $VF was: spr▨⅓ */() && !sprlzia.spr_u215C__u2327__uFEFF__u2014_/* $VF was: spr⅜⌧﻿— */(this.spr_u2019_, sprlzia.spr_u2026_)) {
         this.spr_u00A7_ = this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u233B_.spr_u233A__u3028_/* $VF was: spr⌺〨 */(this.spr_u2019_);
      }

      super.spr_u2551__u253F_/* $VF was: spr║┿ */(spragp);
   }

   public sprsxba[][] spr_u2247__u2153_/* $VF was: spr≇⅓ */() {
      sprsxba[][] a = this.spr_u201D_;
      if (this.spr_u201D_ == null) {
         sprmgba[][][] asprmgba = (sprmgba[][][])null;
         sprybba[][] asprybba = (sprybba[][])null;
         sprmgba[][][][] asprmgba2 = new sprmgba[1][][][];
         boolean flag = true;
         asprmgba2[0] = asprmgba;
         sprmgba[][][][] asprmgba1 = asprmgba2;
         sprybba[][][] asprybba2 = new sprybba[1][][];
         flag = true;
         asprybba2[0] = asprybba;
         sprybba[][][] asprybba1 = asprybba2;
         sprsxba[][][] asprsxba2 = new sprsxba[1][][];
         flag = true;
         asprsxba2[0] = a;
         sprsxba[][][] asprsxba1 = asprsxba2;

         label16: {
            try {
               this.spr_u233C__u2153_/* $VF was: spr⌼⅓ */(new sprqgp(), null, asprmgba1, asprybba1, asprsxba1);
            } catch (Exception exception) {
               asprmgba2 = asprmgba1;
               exception.printStackTrace();
               break label16;
            }

            asprmgba2 = asprmgba1;
         }

         asprmgba = asprmgba2[0];
         asprybba = asprybba1[0];
         a = asprsxba1[0];
         this.spr_u201D_ = a;
      }

      return a;
   }

   @Override
   public void setVerticalBanding(boolean i) {
      sprdgca sprdgca;
      if (i) {
         sprdgca = this;
         this.spr_u2020_ = (byte)(this.spr_u2020_ | 64);
      } else {
         sprdgca = this;
         this.spr_u2020_ = (byte)(this.spr_u2020_ & -65);
      }

      sprdgca.spr_u2541__u2153_/* $VF was: spr╁⅓ */();
   }

   public void spr_u250E__u2153_/* $VF was: spr┎⅓ */(boolean i) {
      if (i) {
         this.spr_u2020_ = (byte)(this.spr_u2020_ | 128);
      } else {
         this.spr_u2020_ = (byte)(this.spr_u2020_ & 127);
      }
   }

   @Override
   public boolean getVerticalBanding() {
      return (this.spr_u2020_ & 255 & 64) != 0;
   }

   @Override
   public TableRowCollection getTableRows() {
      return this.spr_u2022_;
   }

   public void spr_u233C__u2153_/* $VF was: spr⌼⅓ */(sprqgp sprqgp, spraeca spraeca, sprmgba[][][][] asprmgba, sprybba[][][] asprybba, sprsxba[][][] asprsxba) throws Exception {
      int a = this.spr_u2022_.getCount();
      int ax = this.spr_u00A9_.getCount();
      asprmgba[0] = new sprmgba[a + 1][ax + 1][sprogca.spr_u203C_.spr_u2540_/* $VF was: spr╀ */()];
      asprybba[0] = new sprybba[a][ax];
      asprsxba[0] = new sprsxba[a][ax];
      ActiveSlide axx;
      Theme theme = (axx = this.getSlide()).getTheme();
      sprybba sprybba = null;
      sprsxba sprsxba = null;
      sprmgba sprmgba = null;
      sprmgba sprmgbax = null;
      sprmgba sprmgbaxx = null;
      sprmgba sprmgbaxxx = null;
      sprmgba sprmgbaxxxx = null;
      sprmgba sprmgbaxxxxx = null;
      sprmgba sprmgbaxxxxxx = null;
      sprmgba sprmgbaxxxxxxx = null;
      GraphicFrame axxx = new GraphicFrame(0.0F, 0.0F, 72.0F, 72.0F, false, false, 0.0F);
      if (this.spr_u00A7_ != null) {
         sprybba[] asprybba3 = new sprybba[1];
         int k27 = 1;
         asprybba3[0] = sprybba;
         sprybba[] asprybba1 = asprybba3;
         sprsxba[] asprsxba2 = new sprsxba[1];
         boolean arrayPresent1 = true;
         asprsxba2[0] = sprsxba;
         sprsxba[] asprsxba1 = asprsxba2;
         sprmgba[] asprmgba9 = new sprmgba[1];
         boolean arrayPresent2 = true;
         asprmgba9[0] = sprmgba;
         sprmgba[] asprmgba1 = asprmgba9;
         sprmgba[] asprmgba10 = new sprmgba[1];
         boolean arrayPresent3 = true;
         asprmgba10[0] = sprmgbax;
         sprmgba[] asprmgba2 = asprmgba10;
         sprmgba[] asprmgba11 = new sprmgba[1];
         boolean arrayPresent4 = true;
         asprmgba11[0] = sprmgbaxx;
         sprmgba[] asprmgba3 = asprmgba11;
         sprmgba[] asprmgba12 = new sprmgba[1];
         boolean arrayPresent5 = true;
         asprmgba12[0] = sprmgbaxxx;
         sprmgba[] asprmgba4 = asprmgba12;
         sprmgba[] asprmgba13 = new sprmgba[1];
         boolean arrayPresent6 = true;
         asprmgba13[0] = sprmgbaxxxx;
         sprmgba[] asprmgba5 = asprmgba13;
         sprmgba[] asprmgba14 = new sprmgba[1];
         boolean arrayPresent7 = true;
         asprmgba14[0] = sprmgbaxxxxx;
         sprmgba[] asprmgba6 = asprmgba14;
         sprmgba[] asprmgba15 = new sprmgba[1];
         boolean arrayPresent8 = true;
         asprmgba15[0] = sprmgbaxxxxxx;
         sprmgba[] asprmgba7 = asprmgba15;
         sprmgba[] asprmgba16 = new sprmgba[1];
         boolean arrayPresent9 = true;
         asprmgba16[0] = sprmgbaxxxxxxx;
         sprmgba[] axxxx = asprmgba16;
         boolean axxxxx = spr_u2109__u3027_/* $VF was: spr℉〧 */(
            this.spr_u00A7_.spr_u2018_,
            this.spr_u00A7_.spr_u00A9_,
            axx,
            spraeca,
            theme,
            axxx,
            asprybba1,
            asprsxba1,
            asprmgba1,
            asprmgba2,
            asprmgba3,
            asprmgba4,
            asprmgba5,
            asprmgba6,
            asprmgba7,
            axxxx
         );
         sprybba = asprybba1[0];
         sprsxba = asprsxba1[0];
         sprmgba = asprmgba1[0];
         sprmgbax = asprmgba2[0];
         sprmgbaxx = asprmgba3[0];
         sprmgbaxxx = asprmgba4[0];
         sprmgbaxxxx = asprmgba5[0];
         sprmgbaxxxxx = asprmgba6[0];
         sprmgbaxxxxxx = asprmgba7[0];
         sprmgbaxxxxxxx = axxxx[0];
         if (axxxxx) {
            sprmgba sprmgbaxxxxxxxx = sprmgbax;

            int axxxxxx;
            for (int i12 = axxxxxx = 0; i12 < a; i12 = axxxxxx) {
               sprmgba sprmgbaxxxxxxxxx = sprmgba;

               int axxxxxxx;
               for (int j12 = axxxxxxx = 0; j12 < ax; j12 = axxxxxxx) {
                  asprybba[0][axxxxxx][axxxxxxx] = sprybba;
                  asprsxba[0][axxxxxx][axxxxxxx] = sprsxba;
                  asprmgba[0][axxxxxx][axxxxxxx][sprogca.spr_u201C_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxxxxxx;
                  asprmgba[0][axxxxxx][axxxxxxx][sprogca.spr_u2018_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxxxxxxx;
                  asprmgba[0][axxxxxx][axxxxxxx][sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxxxxxxxxx;
                  sprmgba[] asprmgba45 = asprmgba[0][axxxxxx][axxxxxxx];
                  k27 = sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
                  axxxxxxx++;
                  asprmgba45[k27] = sprmgbaxxxxxxxx;
                  sprmgbaxxxxxxxxx = sprmgbaxxxxx;
               }

               sprmgba[] asprmgba17 = asprmgba[0][axxxxxx][ax];
               int k20 = sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */();
               axxxxxx++;
               asprmgba17[k20] = sprmgbaxx;
               sprmgbaxxxxxxxx = sprmgbaxxxx;
            }

            for (int k12 = axxxxxx = 0; k12 < ax; k12 = axxxxxx) {
               sprmgba[] asprmgba18 = asprmgba[0][a][axxxxxx];
               int l20 = sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
               axxxxxx++;
               asprmgba18[l20] = sprmgbaxxx;
            }
         }

         int j4 = this.getFirstRow() ? 1 : 0;
         int k4 = this.getLastRow() ? a - 1 : a;
         int i1 = this.getFirstCol() ? 1 : 0;
         int j1 = this.getLastCol() ? ax - 1 : ax;
         if (this.getHorizontalBanding()) {
            asprybba1[0] = sprybba;
            asprsxba1[0] = sprsxba;
            asprmgba1[0] = sprmgba;
            asprmgba2[0] = sprmgbax;
            asprmgba3[0] = sprmgbaxx;
            asprmgba4[0] = sprmgbaxxx;
            asprmgba5[0] = sprmgbaxxxx;
            asprmgba6[0] = sprmgbaxxxxx;
            asprmgba7[0] = sprmgbaxxxxxx;
            axxxx[0] = sprmgbaxxxxxxx;
            axxxxx = spr_u2109__u3027_/* $VF was: spr℉〧 */(
               this.spr_u00A7_.spr_u00B6_,
               this.spr_u00A7_.spr_u232C_,
               axx,
               spraeca,
               theme,
               axxx,
               asprybba1,
               asprsxba1,
               asprmgba1,
               asprmgba2,
               asprmgba3,
               asprmgba4,
               asprmgba5,
               asprmgba6,
               asprmgba7,
               axxxx
            );
            sprybba = asprybba1[0];
            sprsxba = asprsxba1[0];
            sprmgba = asprmgba1[0];
            sprmgbax = asprmgba2[0];
            sprmgbaxx = asprmgba3[0];
            sprmgbaxxx = asprmgba4[0];
            sprmgbaxxxx = asprmgba5[0];
            sprmgbaxxxxx = asprmgba6[0];
            sprmgbaxxxxxx = asprmgba7[0];
            sprmgbaxxxxxxx = axxxx[0];
            if (axxxxx) {
               this.spr_u25A2__u2153_/* $VF was: spr▢⅓ */(
                  j4,
                  k4,
                  asprybba[0],
                  asprsxba[0],
                  asprmgba[0],
                  sprybba,
                  sprsxba,
                  sprmgba,
                  sprmgbax,
                  sprmgbaxx,
                  sprmgbaxxx,
                  sprmgbaxxxx,
                  sprmgbaxxxxx,
                  sprmgbaxxxxxx,
                  sprmgbaxxxxxxx
               );
            }

            asprybba1[0] = sprybba;
            asprsxba1[0] = sprsxba;
            asprmgba1[0] = sprmgba;
            asprmgba2[0] = sprmgbax;
            asprmgba3[0] = sprmgbaxx;
            asprmgba4[0] = sprmgbaxxx;
            asprmgba5[0] = sprmgbaxxxx;
            asprmgba6[0] = sprmgbaxxxxx;
            asprmgba7[0] = sprmgbaxxxxxx;
            axxxx[0] = sprmgbaxxxxxxx;
            axxxxx = spr_u2109__u3027_/* $VF was: spr℉〧 */(
               this.spr_u00A7_.spr_u00AC_,
               this.spr_u00A7_.spr_u00AE_,
               axx,
               spraeca,
               theme,
               axxx,
               asprybba1,
               asprsxba1,
               asprmgba1,
               asprmgba2,
               asprmgba3,
               asprmgba4,
               asprmgba5,
               asprmgba6,
               asprmgba7,
               axxxx
            );
            sprybba = asprybba1[0];
            sprsxba = asprsxba1[0];
            sprmgba = asprmgba1[0];
            sprmgbax = asprmgba2[0];
            sprmgbaxx = asprmgba3[0];
            sprmgbaxxx = asprmgba4[0];
            sprmgbaxxxx = asprmgba5[0];
            sprmgbaxxxxx = asprmgba6[0];
            sprmgbaxxxxxx = asprmgba7[0];
            sprmgbaxxxxxxx = axxxx[0];
            if (axxxxx) {
               this.spr_u25A2__u2153_/* $VF was: spr▢⅓ */(
                  j4 + 1,
                  k4,
                  asprybba[0],
                  asprsxba[0],
                  asprmgba[0],
                  sprybba,
                  sprsxba,
                  sprmgba,
                  sprmgbax,
                  sprmgbaxx,
                  sprmgbaxxx,
                  sprmgbaxxxx,
                  sprmgbaxxxxx,
                  sprmgbaxxxxxx,
                  sprmgbaxxxxxxx
               );
            }
         }

         if (this.getVerticalBanding()) {
            asprybba1[0] = sprybba;
            asprsxba1[0] = sprsxba;
            asprmgba1[0] = sprmgba;
            asprmgba2[0] = sprmgbax;
            asprmgba3[0] = sprmgbaxx;
            asprmgba4[0] = sprmgbaxxx;
            asprmgba5[0] = sprmgbaxxxx;
            asprmgba6[0] = sprmgbaxxxxx;
            asprmgba7[0] = sprmgbaxxxxxx;
            axxxx[0] = sprmgbaxxxxxxx;
            axxxxx = spr_u2109__u3027_/* $VF was: spr℉〧 */(
               this.spr_u00A7_.spr_u224C_,
               this.spr_u00A7_.spr_u232D_,
               axx,
               spraeca,
               theme,
               axxx,
               asprybba1,
               asprsxba1,
               asprmgba1,
               asprmgba2,
               asprmgba3,
               asprmgba4,
               asprmgba5,
               asprmgba6,
               asprmgba7,
               axxxx
            );
            sprybba = asprybba1[0];
            sprsxba = asprsxba1[0];
            sprmgba = asprmgba1[0];
            sprmgbax = asprmgba2[0];
            sprmgbaxx = asprmgba3[0];
            sprmgbaxxx = asprmgba4[0];
            sprmgbaxxxx = asprmgba5[0];
            sprmgbaxxxxx = asprmgba6[0];
            sprmgbaxxxxxx = asprmgba7[0];
            sprmgbaxxxxxxx = axxxx[0];
            if (axxxxx) {
               this.spr_u322E__u20DE__u2153_/* $VF was: spr㈮⃞⅓ */(
                  i1,
                  j1,
                  asprybba[0],
                  asprsxba[0],
                  asprmgba[0],
                  sprybba,
                  sprsxba,
                  sprmgba,
                  sprmgbax,
                  sprmgbaxx,
                  sprmgbaxxx,
                  sprmgbaxxxx,
                  sprmgbaxxxxx,
                  sprmgbaxxxxxx,
                  sprmgbaxxxxxxx
               );
            }

            asprybba1[0] = sprybba;
            asprsxba1[0] = sprsxba;
            asprmgba1[0] = sprmgba;
            asprmgba2[0] = sprmgbax;
            asprmgba3[0] = sprmgbaxx;
            asprmgba4[0] = sprmgbaxxx;
            asprmgba5[0] = sprmgbaxxxx;
            asprmgba6[0] = sprmgbaxxxxx;
            asprmgba7[0] = sprmgbaxxxxxx;
            axxxx[0] = sprmgbaxxxxxxx;
            axxxxx = spr_u2109__u3027_/* $VF was: spr℉〧 */(
               this.spr_u00A7_.spr_u2020_,
               this.spr_u00A7_.spr_uFE34_,
               axx,
               spraeca,
               theme,
               axxx,
               asprybba1,
               asprsxba1,
               asprmgba1,
               asprmgba2,
               asprmgba3,
               asprmgba4,
               asprmgba5,
               asprmgba6,
               asprmgba7,
               axxxx
            );
            sprybba = asprybba1[0];
            sprsxba = asprsxba1[0];
            sprmgba = asprmgba1[0];
            sprmgbax = asprmgba2[0];
            sprmgbaxx = asprmgba3[0];
            sprmgbaxxx = asprmgba4[0];
            sprmgbaxxxx = asprmgba5[0];
            sprmgbaxxxxx = asprmgba6[0];
            sprmgbaxxxxxx = asprmgba7[0];
            sprmgbaxxxxxxx = axxxx[0];
            if (axxxxx) {
               this.spr_u322E__u20DE__u2153_/* $VF was: spr㈮⃞⅓ */(
                  i1 + 1,
                  j1,
                  asprybba[0],
                  asprsxba[0],
                  asprmgba[0],
                  sprybba,
                  sprsxba,
                  sprmgba,
                  sprmgbax,
                  sprmgbaxx,
                  sprmgbaxxx,
                  sprmgbaxxxx,
                  sprmgbaxxxxx,
                  sprmgbaxxxxxx,
                  sprmgbaxxxxxxx
               );
            }
         }

         if (this.getLastCol()) {
            asprybba1[0] = sprybba;
            asprsxba1[0] = sprsxba;
            asprmgba1[0] = sprmgba;
            asprmgba2[0] = sprmgbax;
            asprmgba3[0] = sprmgbaxx;
            asprmgba4[0] = sprmgbaxxx;
            asprmgba5[0] = sprmgbaxxxx;
            asprmgba6[0] = sprmgbaxxxxx;
            asprmgba7[0] = sprmgbaxxxxxx;
            axxxx[0] = sprmgbaxxxxxxx;
            axxxxx = spr_u2109__u3027_/* $VF was: spr℉〧 */(
               this.spr_u00A7_.spr_uFEFF__u2014_,
               this.spr_u00A7_.spr_u203B_,
               axx,
               spraeca,
               theme,
               axxx,
               asprybba1,
               asprsxba1,
               asprmgba1,
               asprmgba2,
               asprmgba3,
               asprmgba4,
               asprmgba5,
               asprmgba6,
               asprmgba7,
               axxxx
            );
            sprybba = asprybba1[0];
            sprsxba = asprsxba1[0];
            sprmgba = asprmgba1[0];
            sprmgbax = asprmgba2[0];
            sprmgbaxx = asprmgba3[0];
            sprmgbaxxx = asprmgba4[0];
            sprmgbaxxxx = asprmgba5[0];
            sprmgbaxxxxx = asprmgba6[0];
            sprmgbaxxxxxx = asprmgba7[0];
            sprmgbaxxxxxxx = axxxx[0];
            if (axxxxx) {
               TableColumn axxxxxx = this.spr_u00A9_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(ax - 1);
               int axxxxxxx = axxxxxx.get(0).getColSpan();
               sprmgba sprmgbaxxxxxxxx = sprmgbax;
               int axxxxxxxx;
               int l12 = axxxxxxxx = 0;

               while (l12 < a) {
                  Cell axxxxxxxxx;
                  Cell cell15 = axxxxxxxxx = axxxxxx.get(axxxxxxxx);
                  int axxxxxxxxxx = cell15.getColSpan();
                  int j2 = cell15.getFirstColumnIndex();

                  int k2;
                  for (int i13 = k2 = 0; i13 < axxxxxxxxx.getRowSpan(); i13 = ++k2) {
                     if (sprmgba != null) {
                        asprmgba[0][axxxxxxxx + k2][j2][sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()] = sprmgba;
                     }

                     if (sprmgbaxxx != null) {
                        asprmgba[0][axxxxxxxx + k2][ax][sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxx;
                     }
                  }

                  if (sprybba != null) {
                     asprybba[0][axxxxxxxx][j2] = sprybba;
                  }

                  if (sprsxba != null) {
                     asprsxba[0][axxxxxxxx][j2] = sprsxba;
                  }

                  if (sprmgbaxxxxxx != null) {
                     asprmgba[0][axxxxxxxx][j2][sprogca.spr_u201C_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxxxxxx;
                  }

                  if (sprmgbaxxxxxxx != null) {
                     asprmgba[0][axxxxxxxx][j2][sprogca.spr_u2018_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxxxxxxx;
                  }

                  k2 = axxxxxxxx + axxxxxxxxx.getRowSpan();
                  int l2 = Math.min(axxxxxxx, axxxxxxxxxx);
                  int i3 = Math.max(axxxxxxx, axxxxxxxxxx);
                  int axxxxxxxxxxx;
                  if (sprmgba != null) {
                     for (int j13 = axxxxxxxxxxx = ax - i3; j13 < ax - l2; j13 = axxxxxxxxxxx) {
                        sprmgba[] asprmgba19 = asprmgba[0][axxxxxxxx][axxxxxxxxxxx];
                        int i21 = sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
                        axxxxxxxxxxx++;
                        asprmgba19[i21] = sprmgbax;
                     }
                  }

                  if (sprmgbaxxxxxxxx != null) {
                     for (int k13 = axxxxxxxxxxx = ax - l2; k13 < ax; k13 = axxxxxxxxxxx) {
                        sprmgba[] asprmgba20 = asprmgba[0][axxxxxxxx][axxxxxxxxxxx];
                        int j21 = sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */();
                        axxxxxxxxxxx++;
                        asprmgba20[j21] = sprmgbaxxxxxxxx;
                     }
                  }

                  sprmgbaxxxxxxxx = sprmgbaxxxx;
                  axxxxxxx = axxxxxxxxxx;
                  l12 = axxxxxxxx = k2;
               }

               if (sprmgbaxxx != null) {
                  Cell cell1 = axxxxxx.get(a - 1);

                  for (int l13 = axxxxxxxx = ax - cell1.getColSpan(); l13 < ax; l13 = axxxxxxxx) {
                     sprmgba[] asprmgba21 = asprmgba[0][a][axxxxxxxx];
                     int k21 = sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
                     axxxxxxxx++;
                     asprmgba21[k21] = sprmgbaxxx;
                  }
               }
            }
         }

         if (this.getFirstCol()) {
            asprybba1[0] = sprybba;
            asprsxba1[0] = sprsxba;
            asprmgba1[0] = sprmgba;
            asprmgba2[0] = sprmgbax;
            asprmgba3[0] = sprmgbaxx;
            asprmgba4[0] = sprmgbaxxx;
            asprmgba5[0] = sprmgbaxxxx;
            asprmgba6[0] = sprmgbaxxxxx;
            asprmgba7[0] = sprmgbaxxxxxx;
            axxxx[0] = sprmgbaxxxxxxx;
            axxxxx = spr_u2109__u3027_/* $VF was: spr℉〧 */(
               this.spr_u00A7_.spr_u2122_,
               this.spr_u00A7_.spr_u222E_,
               axx,
               spraeca,
               theme,
               axxx,
               asprybba1,
               asprsxba1,
               asprmgba1,
               asprmgba2,
               asprmgba3,
               asprmgba4,
               asprmgba5,
               asprmgba6,
               asprmgba7,
               axxxx
            );
            sprybba = asprybba1[0];
            sprsxba = asprsxba1[0];
            sprmgba = asprmgba1[0];
            sprmgbax = asprmgba2[0];
            sprmgbaxx = asprmgba3[0];
            sprmgbaxxx = asprmgba4[0];
            sprmgbaxxxx = asprmgba5[0];
            sprmgbaxxxxx = asprmgba6[0];
            sprmgbaxxxxxx = asprmgba7[0];
            sprmgbaxxxxxxx = axxxx[0];
            if (axxxxx) {
               TableColumn tablecolumn2 = this.spr_u00A9_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(0);
               int i7 = tablecolumn2.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(0).getColSpan();
               sprmgba sprmgbaxxxxxxxx = sprmgbax;
               int l7;
               int i14 = l7 = 0;

               while (i14 < a) {
                  Cell cell2;
                  int k8 = (cell2 = tablecolumn2.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(l7)).getColSpan();

                  int j9;
                  for (int j14 = j9 = 0; j14 < cell2.getRowSpan(); j14 = ++j9) {
                     if (sprmgba != null) {
                        asprmgba[0][l7 + j9][0][sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()] = sprmgba;
                     }

                     if (sprmgbaxx != null) {
                        asprmgba[0][l7 + j9][k8][sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxx;
                     }
                  }

                  if (sprybba != null) {
                     asprybba[0][l7][0] = sprybba;
                  }

                  if (sprsxba != null) {
                     asprsxba[0][l7][0] = sprsxba;
                  }

                  if (sprmgbaxxxxxx != null) {
                     asprmgba[0][l7][0][sprogca.spr_u201C_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxxxxxx;
                  }

                  if (sprmgbaxxxxxxx != null) {
                     asprmgba[0][l7][0][sprogca.spr_u2018_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxxxxxxx;
                  }

                  j9 = l7 + cell2.getRowSpan();
                  int i10 = Math.min(i7, k8);
                  int l10 = Math.max(i7, k8);
                  int k11;
                  if (sprmgbaxxxxxxxx != null) {
                     for (int k14 = k11 = 0; k14 < i10; k14 = k11) {
                        sprmgba[] asprmgba22 = asprmgba[0][l7][k11];
                        int l21 = sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
                        k11++;
                        asprmgba22[l21] = sprmgbaxxxxxxxx;
                     }
                  }

                  if (sprmgbaxx != null) {
                     for (int l14 = k11 = i10; l14 < l10; l14 = k11) {
                        sprmgba[] asprmgba23 = asprmgba[0][l7][k11];
                        int i22 = sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
                        k11++;
                        asprmgba23[i22] = sprmgbaxx;
                     }
                  }

                  sprmgbaxxxxxxxx = sprmgbaxxxx;
                  i7 = k8;
                  i14 = l7 = j9;
               }

               if (sprmgbaxxx != null) {
                  Cell cell3 = tablecolumn2.get(a - 1);

                  for (int i15 = l7 = 0; i15 < cell3.getColSpan(); i15 = l7) {
                     sprmgba[] asprmgba24 = asprmgba[0][a][l7];
                     int j22 = sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
                     l7++;
                     asprmgba24[j22] = sprmgbaxxx;
                  }
               }
            }
         }

         if (this.getLastRow()) {
            asprybba1[0] = sprybba;
            asprsxba1[0] = sprsxba;
            asprmgba1[0] = sprmgba;
            asprmgba2[0] = sprmgbax;
            asprmgba3[0] = sprmgbaxx;
            asprmgba4[0] = sprmgbaxxx;
            asprmgba5[0] = sprmgbaxxxx;
            asprmgba6[0] = sprmgbaxxxxx;
            asprmgba7[0] = sprmgbaxxxxxx;
            axxxx[0] = sprmgbaxxxxxxx;
            axxxxx = spr_u2109__u3027_/* $VF was: spr℉〧 */(
               this.spr_u00A7_.spr_u2022_,
               this.spr_u00A7_.spr_u2021_,
               axx,
               spraeca,
               theme,
               axxx,
               asprybba1,
               asprsxba1,
               asprmgba1,
               asprmgba2,
               asprmgba3,
               asprmgba4,
               asprmgba5,
               asprmgba6,
               asprmgba7,
               axxxx
            );
            sprybba = asprybba1[0];
            sprsxba = asprsxba1[0];
            sprmgba = asprmgba1[0];
            sprmgbax = asprmgba2[0];
            sprmgbaxx = asprmgba3[0];
            sprmgbaxxx = asprmgba4[0];
            sprmgbaxxxx = asprmgba5[0];
            sprmgbaxxxxx = asprmgba6[0];
            sprmgbaxxxxxx = asprmgba7[0];
            sprmgbaxxxxxxx = axxxx[0];
            if (axxxxx) {
               TableRow axxxxxx = this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(a - 1);
               int l5 = axxxxxx.get(0).getRowSpan();
               sprmgba sprmgbaxxxxxxxx = sprmgba;
               int j7;
               int j15 = j7 = 0;

               while (j15 < ax) {
                  Cell cell4;
                  Cell cell16 = cell4 = axxxxxx.get(j7);
                  int i8 = cell16.getRowSpan();
                  int l8 = cell16.getFirstRowIndex();

                  int k9;
                  for (int k15 = k9 = 0; k15 < cell4.getColSpan(); k15 = ++k9) {
                     if (sprmgbax != null) {
                        asprmgba[0][l8][j7 + k9][sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbax;
                     }

                     if (sprmgbaxxx != null) {
                        asprmgba[0][a][j7 + k9][sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxxx;
                     }
                  }

                  if (sprybba != null) {
                     asprybba[0][l8][j7] = sprybba;
                  }

                  if (sprsxba != null) {
                     asprsxba[0][l8][j7] = sprsxba;
                  }

                  if (sprmgbaxxxxxx != null) {
                     asprmgba[0][l8][j7][sprogca.spr_u201C_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxxxxxx;
                  }

                  if (sprmgbaxxxxxxx != null) {
                     asprmgba[0][l8][j7][sprogca.spr_u2018_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxxxxxxx;
                  }

                  k9 = j7 + cell4.getColSpan();
                  int j10 = Math.min(l5, i8);
                  int i11 = Math.max(l5, i8);
                  int l11;
                  if (sprmgbax != null) {
                     for (int l15 = l11 = a - i11; l15 < a - j10; l15 = l11) {
                        sprmgba[] asprmgba25 = asprmgba[0][l11][j7];
                        int k22 = sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */();
                        l11++;
                        asprmgba25[k22] = sprmgbax;
                     }
                  }

                  if (sprmgbaxxxxxxxx != null) {
                     for (int i16 = l11 = a - j10; i16 < a; i16 = l11) {
                        sprmgba[] asprmgba26 = asprmgba[0][l11][j7];
                        int l22 = sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */();
                        l11++;
                        asprmgba26[l22] = sprmgbaxxxxxxxx;
                     }
                  }

                  sprmgbaxxxxxxxx = sprmgbaxxxxx;
                  l5 = i8;
                  j15 = j7 = k9;
               }

               if (sprmgbaxx != null) {
                  Cell cell5 = axxxxxx.get(ax - 1);

                  for (int j16 = j7 = a - cell5.getRowSpan(); j16 < a; j16 = j7) {
                     sprmgba[] asprmgba27 = asprmgba[0][j7][ax];
                     int i23 = sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */();
                     j7++;
                     asprmgba27[i23] = sprmgbaxx;
                  }
               }
            }
         }

         if (this.getFirstRow()) {
            asprybba1[0] = sprybba;
            asprsxba1[0] = sprsxba;
            asprmgba1[0] = sprmgba;
            asprmgba2[0] = sprmgbax;
            asprmgba3[0] = sprmgbaxx;
            asprmgba4[0] = sprmgbaxxx;
            asprmgba5[0] = sprmgbaxxxx;
            asprmgba6[0] = sprmgbaxxxxx;
            asprmgba7[0] = sprmgbaxxxxxx;
            axxxx[0] = sprmgbaxxxxxxx;
            axxxxx = spr_u2109__u3027_/* $VF was: spr℉〧 */(
               this.spr_u00A7_.spr_u2013_,
               this.spr_u00A7_.spr_u224B_,
               axx,
               spraeca,
               theme,
               axxx,
               asprybba1,
               asprsxba1,
               asprmgba1,
               asprmgba2,
               asprmgba3,
               asprmgba4,
               asprmgba5,
               asprmgba6,
               asprmgba7,
               axxxx
            );
            sprybba = asprybba1[0];
            sprsxba = asprsxba1[0];
            sprmgba = asprmgba1[0];
            sprmgbax = asprmgba2[0];
            sprmgbaxx = asprmgba3[0];
            sprmgbaxxx = asprmgba4[0];
            sprmgbaxxxx = asprmgba5[0];
            sprmgbaxxxxx = asprmgba6[0];
            sprmgbaxxxxxx = asprmgba7[0];
            sprmgbaxxxxxxx = axxxx[0];
            if (axxxxx) {
               TableRow tablerow1 = this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(0);
               int i6 = tablerow1.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(0).getRowSpan();
               sprmgba sprmgbaxxxxxxxx = sprmgba;
               int k7;
               int k16 = k7 = 0;

               while (k16 < ax) {
                  Cell cell6;
                  int j8 = (cell6 = tablerow1.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(k7)).getRowSpan();

                  int i9;
                  for (int l16 = i9 = 0; l16 < cell6.getColSpan(); l16 = ++i9) {
                     if (sprmgbax != null) {
                        asprmgba[0][0][k7 + i9][sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbax;
                     }

                     if (sprmgbaxxx != null) {
                        asprmgba[0][j8][k7 + i9][sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxxx;
                     }
                  }

                  if (sprybba != null) {
                     asprybba[0][0][k7] = sprybba;
                  }

                  if (sprsxba != null) {
                     asprsxba[0][0][k7] = sprsxba;
                  }

                  if (sprmgbaxxxxxx != null) {
                     asprmgba[0][0][k7][sprogca.spr_u201C_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxxxxxx;
                  }

                  if (sprmgbaxxxxxxx != null) {
                     asprmgba[0][0][k7][sprogca.spr_u2018_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxxxxxxx;
                  }

                  i9 = k7 + cell6.getColSpan();
                  int l9 = Math.min(i6, j8);
                  int k10 = Math.max(i6, j8);
                  int j11;
                  if (sprmgbaxxxxxxxx != null) {
                     for (int i17 = j11 = 0; i17 < l9; i17 = j11) {
                        sprmgba[] asprmgba28 = asprmgba[0][j11][k7];
                        int j23 = sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */();
                        j11++;
                        asprmgba28[j23] = sprmgbaxxxxxxxx;
                     }
                  }

                  if (sprmgbaxxx != null) {
                     for (int j17 = j11 = l9; j17 < k10; j17 = j11) {
                        sprmgba[] asprmgba29 = asprmgba[0][j11][k7];
                        int k23 = sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */();
                        j11++;
                        asprmgba29[k23] = sprmgbaxxx;
                     }
                  }

                  sprmgbaxxxxxxxx = sprmgbaxxxxx;
                  i6 = j8;
                  k16 = k7 = i9;
               }

               if (sprmgbaxx != null) {
                  Cell cell7 = tablerow1.get(ax - 1);

                  for (int k17 = k7 = 0; k17 < cell7.getRowSpan(); k17 = k7) {
                     sprmgba[] asprmgba30 = asprmgba[0][k7][ax];
                     int l23 = sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */();
                     k7++;
                     asprmgba30[l23] = sprmgbaxx;
                  }
               }
            }
         }

         if (this.getFirstRow() && this.getFirstCol()) {
            this.spr_u215B__u3028_/* $VF was: spr⅛〨 */(0, 0, asprybba[0], asprsxba[0], asprmgba[0], this.spr_u00A7_.spr_u2023_, this.spr_u00A7_.spr_u201C_, axx, spraeca, theme, axxx);
         }

         if (this.getFirstRow() && this.getLastCol()) {
            this.spr_u215B__u3028_/* $VF was: spr⅛〨 */(0, ax - 1, asprybba[0], asprsxba[0], asprmgba[0], this.spr_u00A7_.spr_u203C_, this.spr_u00A7_.spr_u2046_, axx, spraeca, theme, axxx);
         }

         if (this.getLastRow() && this.getFirstCol()) {
            this.spr_u215B__u3028_/* $VF was: spr⅛〨 */(a - 1, 0, asprybba[0], asprsxba[0], asprmgba[0], this.spr_u00A7_.spr_uFE3C_, this.spr_u00A7_.spr_u2042_, axx, spraeca, theme, axxx);
         }

         if (this.getLastRow() && this.getLastCol()) {
            this.spr_u215B__u3028_/* $VF was: spr⅛〨 */(a - 1, ax - 1, asprybba[0], asprsxba[0], asprmgba[0], this.spr_u00A7_.spr_u201D_, this.spr_u00A7_.spr_u2026_, axx, spraeca, theme, axxx);
         }
      }

      Boolean obool = this.getPresentation() != null
            && this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */() != null
            && this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u224B_ != null
         || this.spr_u00A7_ != null;
      TableRow tablerow4 = null;

      int k3;
      for (int l17 = k3 = 0; l17 < a; l17 = ++k3) {
         TableRow tablerow2 = this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(k3);
         TableColumn tablecolumn1 = null;
         int l3 = 0;

         while (l3 < ax) {
            Cell cell8 = tablerow2.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(l3);
            TextLineFormat textlineformat2 = new TextLineFormat(cell8);
            textlineformat2.setFillType(FillFormatType.SOLID);
            if (cell8.spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null) {
               boolean flag1 = false;
               float f = axxx.getWidth();
               float f1 = axxx.getHeight();
               if (cell8.getFillFormat().spr_u00B6_ != FillFormatType.UN_DEFINED) {
                  if (cell8.getFillFormat().getFillType() == FillFormatType.PICTURE && cell8.getFillFormat().getPictureFill().getFillType() == null) {
                     cell8.spr_u2595__u2157_/* $VF was: spr▕⅗ */();
                     axxx.setWidth(this.getWidth());
                     axxx.spr_u2581__u2539_/* $VF was: spr▁┹ */(this.getHeight());
                     flag1 = true;
                  }

                  sprybba[] asprybba2 = asprybba[0][k3];
                  sprfcba sprfcbaxxxxxxxxxxxxxx = new sprfcba(axxx, sprqgp, null, axx, spraeca);
                  sprefa[] asprefa = new sprefa[1];
                  boolean flag19 = true;
                  asprefa[0] = cell8.getFillFormat();
                  asprybba2[l3] = new sprybba(sprfcbaxxxxxxxxxxxxxx, asprefa);
                  if (flag1) {
                     cell8.spr_u2516__u2158_/* $VF was: spr┖⅘ */();
                     axxx.setWidth(f);
                     axxx.spr_u2581__u2539_/* $VF was: spr▁┹ */(f1);
                  }
               }

               if (cell8.getBorderDiagonalDown().getFillFormat().getFillType() != FillFormatType.UN_DEFINED) {
                  sprmgba[] asprmgba31 = asprmgba[0][k3][l3];
                  int i24 = sprogca.spr_u201C_.spr_u2540_/* $VF was: spr╀ */();
                  sprfcba sprfcba = new sprfcba(axxx, sprqgp, null, axx, spraeca);
                  sprvba[] asprvba6 = new sprvba[1];
                  boolean flag9 = true;
                  asprvba6[0] = cell8.getBorderDiagonalDown();
                  asprmgba31[i24] = new sprmgba(sprfcba, asprvba6);
               }

               if (cell8.getBorderDiagonalUp().getFillFormat().getFillType() != FillFormatType.UN_DEFINED) {
                  sprmgba[] asprmgba32 = asprmgba[0][k3][l3];
                  int j24 = sprogca.spr_u2018_.spr_u2540_/* $VF was: spr╀ */();
                  sprfcba sprfcbax = new sprfcba(axxx, sprqgp, null, axx, spraeca);
                  sprvba[] asprvba7 = new sprvba[1];
                  boolean flag10 = true;
                  asprvba7[0] = cell8.getBorderDiagonalUp();
                  asprmgba32[j24] = new sprmgba(sprfcbax, asprvba7);
               }

               TableRow tablerow5;
               if (cell8.getBorderTop().getFillFormat().getFillType() != FillFormatType.UN_DEFINED) {
                  sprmgba[] asprmgba33 = asprmgba[0][k3][l3];
                  int k24 = sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
                  sprfcba sprfcbaxx = new sprfcba(axxx, sprqgp, null, axx, spraeca);
                  sprvba[] asprvba8 = new sprvba[1];
                  boolean flag11 = true;
                  asprvba8[0] = cell8.getBorderTop();
                  asprmgba33[k24] = new sprmgba(sprfcbaxx, asprvba8);
                  tablerow5 = tablerow4;
               } else {
                  if (!obool
                     && cell8.getBorderTop().getFillFormat().getFillType() == FillFormatType.UN_DEFINED
                     && asprmgba[0][k3][l3][sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()] == null) {
                     sprmgba[] asprmgba34 = asprmgba[0][k3][l3];
                     int l24 = sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
                     sprfcba sprfcbaxxx = new sprfcba(axxx, sprqgp, null, axx, spraeca);
                     sprvba[] asprvba9 = new sprvba[1];
                     boolean flag12 = true;
                     asprvba9[0] = textlineformat2;
                     asprmgba34[l24] = new sprmgba(sprfcbaxxx, asprvba9);
                  }

                  tablerow5 = tablerow4;
               }

               int i4;
               if (tablerow5 != null && cell8.getColSpan() > 1) {
                  for (int k18 = i4 = 0; k18 < cell8.getColSpan(); k18 = i4) {
                     Cell cell13;
                     int l4 = (cell13 = tablerow4.get(l3 + i4)).getFirstColumnIndex() + cell13.getColSpan();
                     int j5 = Math.min(l3 + cell8.getColSpan(), l4);
                     if (cell8.getBorderTop().getFillFormat().getFillType() != FillFormatType.UN_DEFINED) {
                        sprfcba sprfcbaxxxxxxxxxx = new sprfcba(axxx, sprqgp, null, axx, spraeca);
                        sprvba[] asprvba2 = new sprvba[1];
                        boolean flag5 = true;
                        asprvba2[0] = cell8.getBorderTop();
                        sprmgba sprmgbaxxxxxxxx = new sprmgba(sprfcbaxxxxxxxxxx, asprvba2);

                        int k6;
                        for (int i19 = k6 = l3 + i4; i19 < j5; i19 = k6) {
                           sprmgba[] asprmgba36 = asprmgba[0][k3][k6];
                           int j25 = sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
                           k6++;
                           asprmgba36[j25] = sprmgbaxxxxxxxx;
                        }
                     } else if (!obool) {
                        sprfcba sprfcbaxxxxxxxx = new sprfcba(axxx, sprqgp, null, axx, spraeca);
                        sprvba[] asprvba1 = new sprvba[1];
                        boolean flag4 = true;
                        asprvba1[0] = textlineformat2;
                        sprmgba sprmgbaxxxxxxxx = new sprmgba(sprfcbaxxxxxxxx, asprvba1);

                        int j6;
                        for (int l18 = j6 = l3 + i4; l18 < j5; l18 = ++j6) {
                           if (asprmgba[0][k3][j6][sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()] == null) {
                              asprmgba[0][k3][j6][sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxxxxxxxx;
                           }
                        }
                     }

                     i4 = j5 - l3;
                     Cell cell11 = tablerow2.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(j5);
                  }
               } else if (cell8.getBorderTop().getFillFormat().getFillType() != FillFormatType.UN_DEFINED) {
                  sprfcba sprfcbaxxxxxx = new sprfcba(axxx, sprqgp, null, axx, spraeca);
                  sprvba[] asprvba = new sprvba[1];
                  boolean flag3 = true;
                  asprvba[0] = cell8.getBorderTop();
                  sprmgba sprmgbaxxxxxxxx = new sprmgba(sprfcbaxxxxxx, asprvba);

                  for (int j18 = i4 = 0; j18 < cell8.getColSpan() - 1; j18 = i4) {
                     sprmgba[] asprmgba35 = asprmgba[0][k3][l3 + 1];
                     int i25 = sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
                     i4++;
                     asprmgba35[i25] = sprmgbaxxxxxxxx;
                  }
               } else if (!obool && cell8.getBorderTop().getFillFormat().getFillType() == FillFormatType.UN_DEFINED) {
                  sprfcba sprfcbaxxxx = new sprfcba(axxx, sprqgp, null, axx, spraeca);
                  sprvba[] asprvba16 = new sprvba[1];
                  boolean flag2 = true;
                  asprvba16[0] = textlineformat2;
                  sprmgba sprmgbaxxxxxxxx = new sprmgba(sprfcbaxxxx, asprvba16);

                  for (int i18 = i4 = 0; i18 < cell8.getColSpan(); i18 = ++i4) {
                     if (asprmgba[0][k3][l3 + 1][sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()] == null) {
                        asprmgba[0][k3][l3 + 1][sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxxxxxxxx;
                     }
                  }
               }

               if (tablecolumn1 != null && cell8.getRowSpan() > 1) {
                  Cell cell12 = cell8;

                  for (int l19 = i4 = 0; l19 < cell8.getRowSpan(); l19 = i4) {
                     Cell cell14;
                     int i5 = (cell14 = tablecolumn1.get(k3 + i4)).getFirstRowIndex() + cell14.getRowSpan();
                     int k5 = Math.min(k3 + cell8.getRowSpan(), i5);
                     if (cell8.getBorderLeft().getFillFormat().getFillType() != FillFormatType.UN_DEFINED) {
                        sprfcba sprfcbaxxxxxxxxxxxxxxxxx = new sprfcba(axxx, sprqgp, null, axx, spraeca);
                        sprvba[] asprvba5 = new sprvba[1];
                        boolean flag8 = true;
                        asprvba5[0] = cell12.getBorderLeft();
                        sprmgba sprmgbaxxxxxxxx = new sprmgba(sprfcbaxxxxxxxxxxxxxxxxx, asprvba5);

                        int l6;
                        for (int i20 = l6 = k3 + i4; i20 < k5; i20 = l6) {
                           sprmgba[] asprmgba38 = asprmgba[0][l6][l3];
                           int l25 = sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */();
                           l6++;
                           asprmgba38[l25] = sprmgbaxxxxxxxx;
                        }
                     }

                     i4 = k5 - k3;
                     cell12 = cell8.spr_u2155__u2157_/* $VF was: spr⅕⅗ */().spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(k5);
                  }
               } else if (cell8.getBorderLeft().getFillFormat().getFillType() != FillFormatType.UN_DEFINED) {
                  sprfcba sprfcbaxxxxxxxxxxxxxxx = new sprfcba(axxx, sprqgp, null, axx, spraeca);
                  sprvba[] asprvba4 = new sprvba[1];
                  boolean flag7 = true;
                  asprvba4[0] = cell8.getBorderLeft();
                  sprmgba sprmgbaxxxxxxxx = new sprmgba(sprfcbaxxxxxxxxxxxxxxx, asprvba4);

                  for (int k19 = i4 = 0; k19 < cell8.getRowSpan(); k19 = i4) {
                     sprmgba[] asprmgba37 = asprmgba[0][k3 + i4][l3];
                     int k25 = sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */();
                     i4++;
                     asprmgba37[k25] = sprmgbaxxxxxxxx;
                  }
               } else if (!obool
                  && cell8.spr_u322E__u20DE__u2157_/* $VF was: spr㈮⃞⅗ */() != this.getTableRows().spr_u2031_.get(this.getTableRows().spr_u2031_.size() - 1)
                  && cell8.getBorderLeft().getFillFormat().getFillType() == FillFormatType.UN_DEFINED) {
                  sprfcba sprfcbaxxxxxxxxxxxx = new sprfcba(axxx, sprqgp, null, axx, spraeca);
                  sprvba[] asprvba3 = new sprvba[1];
                  boolean flag6 = true;
                  asprvba3[0] = textlineformat2;
                  sprmgba sprmgbaxxxxxxxx = new sprmgba(sprfcbaxxxxxxxxxxxx, asprvba3);

                  for (int j19 = i4 = 0; j19 < cell8.getRowSpan(); j19 = ++i4) {
                     if (asprmgba[0][k3 + i4][l3][sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()] == null) {
                        asprmgba[0][k3 + i4][l3][sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()] = sprmgbaxxxxxxxx;
                     }
                  }
               }

               l3 += cell8.getColSpan();
               tablecolumn1 = cell8.spr_u2155__u2157_/* $VF was: spr⅕⅗ */();
            } else {
               l3 = cell8.spr_u252C__u2157_/* $VF was: spr┬⅗ */().getFirstColumnIndex() + cell8.spr_u252C__u2157_/* $VF was: spr┬⅗ */().getColSpan();
               tablecolumn1 = cell8.spr_u252C__u2157_/* $VF was: spr┬⅗ */().spr_u2155__u2157_/* $VF was: spr⅕⅗ */();
            }
         }

         Cell cell9 = tablerow2.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(ax);
         TextLineFormat textlineformat1 = new TextLineFormat(cell9);
         textlineformat1.setFillType(FillFormatType.SOLID);
         Cell cell17;
         if (cell9.getBorderLeft().getFillFormat().getFillType() != FillFormatType.UN_DEFINED) {
            sprmgba[] asprmgba39 = asprmgba[0][k3][ax];
            int i26 = sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */();
            sprfcba sprfcbaxxxxx = new sprfcba(axxx, sprqgp, null, axx, spraeca);
            sprvba[] asprvba10 = new sprvba[1];
            boolean flag13 = true;
            asprvba10[0] = cell9.getBorderLeft();
            asprmgba39[i26] = new sprmgba(sprfcbaxxxxx, asprvba10);
            cell17 = cell9;
         } else {
            if (!obool
               && cell9.getBorderLeft().getFillFormat().getFillType() == FillFormatType.UN_DEFINED
               && asprmgba[0][k3][ax][sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()] == null) {
               sprmgba[] asprmgba40 = asprmgba[0][k3][ax];
               int j26 = sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */();
               sprfcba sprfcbaxxxxxxx = new sprfcba(axxx, sprqgp, null, axx, spraeca);
               sprvba[] asprvba11 = new sprvba[1];
               boolean flag14 = true;
               asprvba11[0] = textlineformat1;
               asprmgba40[j26] = new sprmgba(sprfcbaxxxxxxx, asprvba11);
            }

            cell17 = cell9;
         }

         TableRow tablerow6;
         if (cell17.getBorderTop().getFillFormat().getFillType() != FillFormatType.UN_DEFINED) {
            sprmgba[] asprmgba41 = asprmgba[0][k3][ax];
            int k26 = sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
            sprfcba sprfcbaxxxxxxxxx = new sprfcba(axxx, sprqgp, null, axx, spraeca);
            sprvba[] asprvba12 = new sprvba[1];
            boolean flag15 = true;
            asprvba12[0] = cell9.getBorderTop();
            asprmgba41[k26] = new sprmgba(sprfcbaxxxxxxxxx, asprvba12);
            tablerow6 = tablerow2;
         } else {
            if (!obool
               && cell9.getBorderTop().getFillFormat().getFillType() == FillFormatType.UN_DEFINED
               && asprmgba[0][k3][ax][sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()] == null) {
               sprmgba[] asprmgba42 = asprmgba[0][k3][ax];
               int l26 = sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
               sprfcba sprfcbaxxxxxxxxxxx = new sprfcba(axxx, sprqgp, null, axx, spraeca);
               sprvba[] asprvba13 = new sprvba[1];
               boolean flag16 = true;
               asprvba13[0] = textlineformat1;
               asprmgba42[l26] = new sprmgba(sprfcbaxxxxxxxxxxx, asprvba13);
            }

            tablerow6 = tablerow2;
         }

         tablerow4 = tablerow6;
      }

      if (a >= 1) {
         TableRow tablerow3 = this.getTableRows().spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(a - 1);
         int j20 = k3 = 0;

         while (j20 < ax) {
            Cell cell10;
            if ((cell10 = tablerow3.get(k3)).getBorderBottom().getFillFormat().getFillType() != FillFormatType.UN_DEFINED) {
               sprmgba[] asprmgba43 = asprmgba[0][a][k3];
               int i27 = sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
               sprfcba sprfcbaxxxxxxxxxxxxx = new sprfcba(axxx, sprqgp, null, axx, spraeca);
               sprvba[] asprvba14 = new sprvba[1];
               boolean flag17 = true;
               asprvba14[0] = cell10.getBorderBottom();
               asprmgba43[i27] = new sprmgba(sprfcbaxxxxxxxxxxxxx, asprvba14);
               j20 = k3;
            } else {
               if (!obool
                  && cell10.getBorderBottom().getFillFormat().getFillType() == FillFormatType.UN_DEFINED
                  && asprmgba[0][a][k3][sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()] == null) {
                  TextLineFormat textlineformat = new TextLineFormat(cell10);
                  textlineformat.setFillType(FillFormatType.SOLID);
                  sprmgba[] asprmgba44 = asprmgba[0][a][k3];
                  int j27 = sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */();
                  sprfcba sprfcbaxxxxxxxxxxxxxxxx = new sprfcba(axxx, sprqgp, null, axx, spraeca);
                  sprvba[] asprvba15 = new sprvba[1];
                  boolean flag18 = true;
                  asprvba15[0] = textlineformat;
                  asprmgba44[j27] = new sprmgba(sprfcbaxxxxxxxxxxxxxxxx, asprvba15);
               }

               j20 = k3;
            }

            j20 = k3 = j20 + cell10.getColSpan();
         }
      }
   }

   @Override
   public ColumnCollection getColumnsList() {
      return this.spr_u00A9_;
   }

   @Override
   public void spr_u00AC__u253F_/* $VF was: spr¬┿ */(GraphicFrame graphicframe) {
      super.spr_u00AC__u253F_/* $VF was: spr¬┿ */(graphicframe);
      this.spr_u2026_ = false;
   }

   public int spr_u2524__u2153_/* $VF was: spr┤⅓ */(double d0) throws DocumentEditException {
      d0 = sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0 * 12700.0) / 12700.0;
      TableRow a;
      int ax;
      if ((ax = (a = this.spr_u2022_.get(0)).spr_u2589__u3028_/* $VF was: spr▉〨 */(d0)) < 0) {
         throw new DocumentEditException(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00164);33;z0<9):."));
      }

      if (Math.abs(a.spr_u2533__u3028_/* $VF was: spr┳〨 */(ax) - d0) < 3.937007874015748E-5) {
         return ax;
      }

      if (a.spr_u2533__u3028_/* $VF was: spr┳〨 */(ax) > d0) {
         ax--;
      }

      TableColumn axx = this.spr_u00A9_.get(ax);
      this.spr_u257C__u2153_/* $VF was: spr╼⅓ */(ax + 1, 0.0);
      TableColumn axxx = this.spr_u00A9_.get(ax + 1);
      int k = 0;
      axxx.spr_u201D_ = d0;

      for (int axxxx = 0; k < axx.getCount(); k = axxxx) {
         Cell cell = axx.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxxx);
         Cell cell1 = null;
         TableColumn tablecolumn2;
         if (cell.spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null) {
            cell1 = cell;
            tablecolumn2 = axxx;
            cell1.spr_u2031_++;
         } else {
            if ((cell1 = cell.spr_u252C__u2157_/* $VF was: spr┬⅗ */()).spr_u322E__u20DE__u2157_/* $VF was: spr㈮⃞⅗ */() == cell.spr_u322E__u20DE__u2157_/* $VF was: spr㈮⃞⅗ */()) {
               cell1.spr_u2031_++;
            }

            tablecolumn2 = axxx;
         }

         tablecolumn2.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxxx++).spr_u2042_ = cell1;
      }

      this.spr_u2541__u2153_/* $VF was: spr╁⅓ */();
      return ax + 1;
   }

   public void spr_u2510__u2153_/* $VF was: spr┐⅓ */(int[] aint, int i, int j, int[] aint1, int k, int l) throws DocumentEditException {
      int i1 = i + j;
      int j1 = k + l;
      int k1 = aint[i];

      int a;
      for (int k4 = a = i + 1; k4 < i1; k4 = a) {
         int ax = aint[a];
         int j2 = aint1[k];

         int axx;
         for (int k3 = axx = k + 1; k3 < j1; k3 = ++axx) {
            int axxx = aint1[axx];
            Cell axxxx = this.spr_u2327__u3180_/* $VF was: spr⌧ㆀ */(k1, j2);
            axxxx.spr_u2031_ = ax - k1;
            axxxx.spr_u00AE_ = axxx - j2;

            int axxxxx;
            for (int l3 = axxxxx = k1 + 1; l3 < ax; l3 = axxxxx) {
               this.spr_u25A1__u2153_/* $VF was: spr□⅓ */(this.spr_u2327__u3180_/* $VF was: spr⌧ㆀ */(axxxxx++, j2), axxxx);
            }

            int axxxxxx;
            for (int i4 = axxxxx = j2 + 1; i4 < axxx; i4 = ++axxxxx) {
               for (int j4 = axxxxxx = k1; j4 < ax; j4 = axxxxxx) {
                  Cell cell1 = this.spr_u2327__u3180_/* $VF was: spr⌧ㆀ */(axxxxxx, axxxxx);
                  axxxxxx++;
                  this.spr_u25A1__u2153_/* $VF was: spr□⅓ */(cell1.spr_u2042_, axxxx);
               }
            }
         }

         a++;
         k1 = ax;
      }

      this.spr_u2543__u2153_/* $VF was: spr╃⅓ */(aint[i], aint[i1 - 1]);
      this.spr_u00A9__u2153_/* $VF was: spr©⅓ */(aint[i], aint[i1 - 1]);
   }

   public sprdgca(ShapeCollection shapecollection, sprpoaa sprpoaa, sprgoca sprgoca) throws Exception {
      super(shapecollection, sprpoaa, sprgoca);
      this.spr_u2022_ = new TableRowCollection();
      this.spr_u00A9_ = new ColumnCollection();
      this.spr_u00A7_ = null;
      this.spr_u2019_ = sprlzia.spr_u2026_;
      this.spr_u2018_ = new sprnoca();
      this.spr_u2026_ = false;
      this.spr_u2021_ = false;
      this.spr_u00AE_ = false;
      this.spr_u233B_ = new FillFormat(this);
      this.spr_u203C_ = new EffectDag(this);
      ((Shape)this).spr_u00B6_ = new sprnpz();
      this.spr_u2031__u2153_/* $VF was: spr‱⅓ */(sprpoaa, sprgoca);
   }

   public void spr_u2444__u2153_/* $VF was: spr⑄⅓ */(sprohz sprohz) throws IllegalAccessException, InvocationTargetException, InstantiationException, DocumentReadException {
      String s;
      Cell cell5;
      sprhfr a;
      sprhfr sprhfrx;
      label146: {
         s = "http://schemas.openxmlformats.org/drawingml/2006/main";
         sprhfr ax;
         if ((ax = (a = sprohz.spr_u2594__u2557_/* $VF was: spr▔╗ */().spr_u2120__u253A_/* $VF was: spr℠┺ */("tbl", s)).spr_u2120__u253A_/* $VF was: spr℠┺ */("tblPr", s)) != null) {
            this.spr_u233B_.spr_u2504__u2538_/* $VF was: spr┄┸ */(ax);
            this.spr_u203C_.spr_u2504__u2538_/* $VF was: spr┄┸ */(ax);
            this.setRightToLeft(ax.spr_u00AE__u253C_/* $VF was: spr®┼ */("rtl", "", false));
            this.setFirstRow(ax.spr_u00AE__u253C_/* $VF was: spr®┼ */("firstRow", "", false));
            this.spr_u252C__u2026_/* $VF was: spr┬… */(ax.spr_u00AE__u253C_/* $VF was: spr®┼ */("firstCol", "", false));
            this.setLastRow(ax.spr_u00AE__u253C_/* $VF was: spr®┼ */("lastRow", "", false));
            this.setLastCol(ax.spr_u00AE__u253C_/* $VF was: spr®┼ */("lastCol", "", false));
            this.setHorizontalBanding(ax.spr_u00AE__u253C_/* $VF was: spr®┼ */("bandRow", "", false));
            this.setVerticalBanding(ax.spr_u00AE__u253C_/* $VF was: spr®┼ */("bandCol", "", false));
            sprhfr axx;
            if ((axx = ax.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u2031_, s)) != null) {
               if ("tableStyle".equals(axx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  sprhfrx = a;
                  this.spr_u250E__u2153_/* $VF was: spr┎⅓ */(true);
                  this.spr_u00A7_ = new sprigca(this, axx);
                  break label146;
               }

               this.spr_u2019_ = new sprlzia(axx.spr_u201D__u253B_/* $VF was: spr”┻ */());
            }
         }

         sprhfrx = a;
      }

      sprhfr[] asprhfr2 = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("tblGrid", s).spr_u2122__u253C_/* $VF was: spr™┼ */("gridCol", s);
      if (this.spr_u00A9_.spr_u2031_.spr_u232D__u2507_/* $VF was: spr⌭┇ */() < asprhfr2.length + 1) {
         this.spr_u00A9_.spr_u2031_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(asprhfr2.length + 1);
      }

      int i = asprhfr2.length + 1;
      double d0 = 0.0;
      sprhfr[] asprhfr = asprhfr2;
      int j = asprhfr2.length;

      int ax;
      for (int l2 = ax = 0; l2 < j; l2 = ++ax) {
         sprhfr sprhfrxx = asprhfr[ax];
         TableColumn tablecolumn = new TableColumn(this);
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00A9_.spr_u2031_, tablecolumn);
         d0 = (tablecolumn.spr_u201D_ = d0)
            + (sprhfrxx.spr_u2023__u253B_/* $VF was: spr‣┻ */("w", "", Double.NaN) == 0.0 ? 1.0 : sprhfrxx.spr_u2023__u253B_/* $VF was: spr‣┻ */("w", "", Double.NaN));
         if (sprhfrxx.spr_u2023__u253B_/* $VF was: spr‣┻ */("w", "", Double.NaN) != Double.NaN) {
            ((CellCollection)tablecolumn).spr_u2031_ = true;
         }

         sprhfr axx;
         if ((axx = sprhfrxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", s)) != null) {
            tablecolumn.spr_u2026_ = new sprvfz(axx);
         }
      }

      TableColumn tablecolumn1 = new TableColumn(this);
      tablecolumn1.spr_u201D_ = d0;
      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00A9_.spr_u2031_, tablecolumn1);
      asprhfr = a.spr_u2122__u253C_/* $VF was: spr™┼ */("tr", s);
      d0 = 0.0;
      if (this.spr_u2022_.spr_u2031_.size() < asprhfr.length + 1) {
         this.spr_u2022_.spr_u2031_.ensureCapacity(asprhfr.length + 1);
      }

      int i2;
      for (int i3 = i2 = 0; i3 < asprhfr.length; i3 = ++i2) {
         TableRow tablerow = new TableRow(this);
         sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(this.spr_u2022_.spr_u2031_, tablerow);
         double d1 = asprhfr[i2].spr_u2023__u253B_/* $VF was: spr‣┻ */("h", "", Double.NaN);
         tablerow.spr_u2584__u3028_/* $VF was: spr▄〨 */(d1);
         tablerow.spr_u201D_ = d0;
         d0 += Math.max(d1, 1.0);
         sprhfr axx = asprhfr[i2].spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", s);
         if (axx != null) {
            tablerow.spr_u2026_ = new sprvfz(axx);
         }

         int axxx;
         for (int j3 = axxx = 0; j3 < i; j3 = axxx) {
            Cell cell1 = new Cell(tablerow, this.spr_u00A9_.get(axxx));
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(((com.spire.presentation.CellCollection)tablerow).spr_u203C_, cell1);
            TableColumn tablecolumn3 = this.spr_u00A9_.get(axxx);
            axxx++;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(tablecolumn3.spr_u203C_, cell1);
         }
      }

      TableRow tablerow1 = new TableRow(this);
      sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(this.spr_u2022_.spr_u2031_, tablerow1);
      tablerow1.spr_u201D_ = d0;
      i2 = 0;

      for (int k3 = i2; k3 < i; k3 = i2) {
         Cell cell2 = new Cell(tablerow1, this.spr_u00A9_.get(i2));
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(((com.spire.presentation.CellCollection)tablerow1).spr_u203C_, cell2);
         TableColumn tablecolumn2 = this.spr_u00A9_.get(i2);
         i2++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(tablecolumn2.spr_u203C_, cell2);
      }

      FillFormatType fillformattype = FillFormatType.UN_DEFINED;
      FillFormatType fillformattype1 = FillFormatType.UN_DEFINED;
      int l = 1;
      int j2 = 1;
      int k2 = 0;
      int j1 = 0;
      sprwvn sprwvn = new sprwvn();

      int axx;
      for (int l3 = axx = 0; l3 < asprhfr.length; l3 = ++axx) {
         TableRow tablerow2 = this.spr_u2022_.get(axx);
         sprhfr[] axxx;
         if ((axxx = asprhfr[axx].spr_u2122__u253C_/* $VF was: spr™┼ */("tc", s)).length != this.spr_u00A9_.getCount()) {
            throw new DocumentReadException(
               sprtsq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "-\u0000\u001a\u001d\u001aR\u001a\u0017\t\u0016\u0001\u001c\u000fR\u001c\u0013\n\u001e\rHH\u001c\u001d\u001f\n\u0017\u001aR\u0007\u0014H\u0011\r\u001e\u0004\u0001H\u001b\u0006R\tR\u001a\u001d\u001fR\u0001\u0001\u0006U\u001cR\r\u0003\u001d\u0013\u0004R\u001c\u001dH\u001c\u001d\u001f\n\u0017\u001aR\u0007\u0014H\u0011\u0007\u001e\u001d\u001f\u0006\u0001F"
               )
            );
         }

         int axxxx;
         for (int i4 = axxxx = 0; i4 < axxx.length; i4 = ++axxxx) {
            Cell cell3 = this.spr_u2022_.get(axx).spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxxx);

            label105: {
               try {
                  cell3.spr_u2509__u2157_/* $VF was: spr┉⅗ */(axxx[axxxx], axx, this.spr_u2022_.getCount(), axxxx, this.spr_u00A9_.getCount());
               } catch (DocumentEditException documenteditexception) {
                  cell5 = cell3;
                  documenteditexception.printStackTrace();
                  break label105;
               }

               cell5 = cell3;
            }

            if (cell5.getRowSpan() > 1 || cell3.getColSpan() > 1) {
               fillformattype = cell3.getBorderBottom().getFillType();
               fillformattype1 = cell3.getBorderRight().getFillType();
               l = cell3.getRowSpan();
               j2 = cell3.getColSpan();
               k2 = axx;
               j1 = axxxx;
            }

            if (cell3.getRowSpan() > 1 && cell3.getBorderBottom().getFillType() == FillFormatType.SOLID) {
               sprwvn.add(cell3);
            }

            if (axx + 1 == l + k2 && axxxx + 1 == j2 + j1) {
               Cell cell = this.spr_u2022_.get(k2).spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(j1);
               if (fillformattype != FillFormatType.UN_DEFINED) {
                  cell.getBorderBottom().setFillType(fillformattype);
               }

               if (fillformattype1 != FillFormatType.UN_DEFINED) {
                  cell.getBorderRight().setFillType(fillformattype1);
               }

               l = 1;
               j2 = 1;
               k2 = 0;
               j1 = 0;
            }
         }
      }

      Iterator iterator = sprwvn.iterator();

      while (iterator.hasNext()) {
         Object object;
         if ((object = iterator.next()) instanceof Cell) {
            Cell cell4;
            (cell4 = (Cell)object).getBorderBottom().setFillType(FillFormatType.SOLID);
         }
      }

      this.spr_u2339__u2153_/* $VF was: spr⌹⅓ */();
   }

   public boolean spr_u25A8__u2153_/* $VF was: spr▨⅓ */() {
      return (this.spr_u2020_ & 255 & 128) != 0;
   }

   public void spr_u2339__u2153_/* $VF was: spr⌹⅓ */() {
      int a;
      int ax;
      for (int k2 = a = 0; k2 < this.spr_u2022_.getCount(); k2 = ++a) {
         for (int k1 = ax = 0; k1 < this.spr_u00A9_.getCount(); k1 = ++ax) {
            Cell cell = this.spr_u2022_.get(a).spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(ax);
            int k = ax + cell.spr_u2031_;
            int l = a + cell.spr_u00AE_;

            int axx;
            for (int l1 = axx = a + 1; l1 < l; l1 = axx) {
               Cell axxx = this.spr_u2022_.get(axx).spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(ax);
               axx++;
               axxx.spr_u2042_ = cell;
               axxx.spr_u2031_ = 1;
               axxx.spr_u00AE_ = 1;
            }

            int j1;
            for (int i2 = axx = a; i2 < l; i2 = ++axx) {
               for (int j2 = j1 = ax + 1; j2 < k; j2 = j1) {
                  Cell axxx = this.spr_u2022_.get(axx).spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(j1);
                  j1++;
                  axxx.spr_u2042_ = cell;
                  axxx.spr_u2031_ = 1;
                  axxx.spr_u00AE_ = 1;
               }
            }
         }
      }
   }

   @Override
   public void setFirstRow(boolean i) {
      sprdgca sprdgca;
      if (i) {
         sprdgca = this;
         this.spr_u2020_ = (byte)(this.spr_u2020_ | 2);
      } else {
         sprdgca = this;
         this.spr_u2020_ = (byte)(this.spr_u2020_ & -3);
      }

      sprdgca.spr_u2541__u2153_/* $VF was: spr╁⅓ */();
   }

   @Override
   public void setLastRow(boolean i) {
      sprdgca sprdgca;
      if (i) {
         sprdgca = this;
         this.spr_u2020_ = (byte)(this.spr_u2020_ | 8);
      } else {
         sprdgca = this;
         this.spr_u2020_ = (byte)(this.spr_u2020_ & -9);
      }

      sprdgca.spr_u2541__u2153_/* $VF was: spr╁⅓ */();
   }

   @Override
   public boolean getRightToLeft() {
      return (this.spr_u2020_ & 255 & 1) != 0;
   }

   @Override
   public void spr_u2508__u253F_/* $VF was: spr┈┿ */(sprgoca sprgoca, spragp spragp) throws Exception {
      super.spr_u2508__u253F_/* $VF was: spr┈┿ */(sprgoca, spragp);
      TextStyle textstyle = this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2509_;
      sprwmca a = null;
      if (this.spr_u203B_ instanceof sprnwba) {
         if ((a = ((sprnwba)this.spr_u203B_).spr_u2585__u2153_/* $VF was: spr▅⅓ */()) != null && a.getOtherStyle() != null) {
            textstyle = a.getOtherStyle();
         }
      } else if (this.spr_u203B_ instanceof sprzlca) {
         if ((a = ((sprzlca)this.spr_u203B_).spr_u2585__u2153_/* $VF was: spr▅⅓ */()) != null && a.getOtherStyle() != null) {
            textstyle = a.getOtherStyle();
         }
      } else if (this.spr_u203B_ instanceof sprwmca && (a = (sprwmca)this.spr_u203B_) != null && a.getOtherStyle() != null) {
         textstyle = a.getOtherStyle();
      }

      TextStyle textstyle1 = null;
      sprgoca sprgocax = a != null ? sprgoca.spr_u00B6_.spr_u2327__u2153_/* $VF was: spr⌧⅓ */(a.getSlideID()) : null;
      if (sprgocax != null) {
         textstyle1 = (TextStyle)sprgocax.spr_u201C_.spr_u2447__u00A9_/* $VF was: spr⑇© */(7);
      }

      TextStyle[] atextstyle1;
      if (textstyle1 == null) {
         atextstyle1 = TextStyle.spr_u201D_;
      } else {
         atextstyle1 = new TextStyle[1];
         boolean flag = true;
         atextstyle1[0] = textstyle1;
      }

      TextStyle[] atextstyle = atextstyle1;

      int ax;
      for (int k = ax = 0; k < this.spr_u2022_.getCount(); k = ++ax) {
         TableRow tablerow = this.spr_u2022_.get(ax);

         int axx;
         for (int l = axx = 0; l < tablerow.getCount(); l = ++axx) {
            Cell axxx;
            if ((axxx = tablerow.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axx)).spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null) {
               spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axxx.getTextFrame(), sprxbca.class).spr_u222D_.spr_u252D__u3028_/* $VF was: spr┭〨 */(atextstyle);
               if (textstyle1 != null) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axxx.getTextFrame(), sprxbca.class).spr_u222D_.spr_u2504__u3028_/* $VF was: spr┄〨 */(textstyle1, textstyle);
               }
            }
         }
      }
   }

   @Override
   public Cell get(int i, int j) {
      return this.spr_u00A9_.get(i).get(j);
   }

   @sprtea
   public static TextLineFormat spr_u2513__u2153_/* $VF was: spr┓⅓ */(Cell cell, Cell cell1, boolean i) {
      if (cell == null && cell1 == null) {
         return null;
      }

      if (cell == null) {
         TextLineFormat textlineformat3 = cell1.getBorderTop();
         if (i) {
            textlineformat3 = cell1.getBorderLeft();
         }

         if (textlineformat3.spr_u2582__u3027_/* $VF was: spr▂〧 */()) {
            textlineformat3 = cell1.spr_u2550__u2157_/* $VF was: spr═⅗ */().getBorderTop();
            if (i) {
               textlineformat3 = cell1.spr_u2550__u2157_/* $VF was: spr═⅗ */().getBorderLeft();
            }
         }

         return textlineformat3;
      } else if (cell1 == null) {
         TextLineFormat textlineformat = cell.getBorderBottom();
         if (i) {
            textlineformat = cell.getBorderRight();
         }

         if (textlineformat.spr_u2582__u3027_/* $VF was: spr▂〧 */()) {
            textlineformat = cell.spr_u2550__u2157_/* $VF was: spr═⅗ */().getBorderBottom();
            if (i) {
               textlineformat = cell.spr_u2550__u2157_/* $VF was: spr═⅗ */().getBorderRight();
            }
         }

         return textlineformat;
      } else {
         if (cell1.spr_u252C__u2157_/* $VF was: spr┬⅗ */() != null && cell1.spr_u2550__u2157_/* $VF was: spr═⅗ */() == cell.spr_u2550__u2157_/* $VF was: spr═⅗ */()) {
            return null;
         }

         TextLineFormat textlineformat1 = cell.getBorderBottom();
         if (i) {
            textlineformat1 = cell.getBorderRight();
         }

         TextLineFormat textlineformat2 = cell1.getBorderTop();
         if (i) {
            textlineformat2 = cell1.getBorderLeft();
         }

         boolean j = textlineformat1.spr_u2582__u3027_/* $VF was: spr▂〧 */();
         boolean k = textlineformat2.spr_u2582__u3027_/* $VF was: spr▂〧 */();
         if (j && k) {
            textlineformat1 = cell.spr_u2550__u2157_/* $VF was: spr═⅗ */().getBorderBottom();
            if (i) {
               textlineformat1 = cell.spr_u2550__u2157_/* $VF was: spr═⅗ */().getBorderRight();
            }

            textlineformat2 = cell1.spr_u2550__u2157_/* $VF was: spr═⅗ */().getBorderTop();
            return (i ? (textlineformat2 = cell1.spr_u2550__u2157_/* $VF was: spr═⅗ */().getBorderLeft()) : textlineformat2).spr_u2582__u3027_/* $VF was: spr▂〧 */()
               ? textlineformat1
               : textlineformat2;
         } else {
            return k ? textlineformat1 : textlineformat2;
         }
      }
   }

   @Override
   public void spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz sprdtz, spraeca spraeca) throws Exception {
      if (!this.isHidden()) {
         GraphicFrame a;
         GraphicFrame graphicframe2 = a = this.spr_u2440__u253F_/* $VF was: spr⑀┿ */();
         float ax = graphicframe2.getLeft();
         float axx = graphicframe2.getTop();
         float axxx = graphicframe2.getWidth();
         float f3 = graphicframe2.getHeight();
         if (!Float.isNaN(ax) && !Float.isNaN(axx) && !Float.isNaN(axxx) && !Float.isNaN(f3)) {
            sprqgp axxxx = spr_u25A2__u253F_/* $VF was: spr▢┿ */(a);
            axxxx.spr_u252F__u00A9_/* $VF was: spr┯© */(ax, axx);
            sprdtz.spr_u2523__u250B_/* $VF was: spr┣┋ */(axxxx);
            int axxxxx = this.spr_u2022_.getCount();
            int axxxxxx = this.spr_u00A9_.getCount();
            ActiveSlide axxxxxxx;
            Theme theme = (axxxxxxx = this.getSlide()).getTheme();
            new sprodr(1.0F, 1.0F, 1.0F);
            new sprodr(0.0F, 0.0F, 0.0F);
            sprigca sprigca = this.spr_u00A7_;
            sprybba sprybba = null;
            if (sprigca != null && sprigca.spr_u2030_ != null && sprigca.spr_u2030_.spr_u2031_.spr_u2020_ != sprjxba.spr_u2018_) {
               sprfcba sprfcba = new sprfcba(
                  new GraphicFrame(0.0F, 0.0F, a.getWidth(), a.getHeight(), a.isFlipX(), a.isFlipY(), a.getRotation()), null, null, axxxxxxx, spraeca
               );
               sprefa[] asprefa = new sprefa[1];
               boolean flag10 = true;
               asprefa[0] = sprigca.spr_u2030_.spr_u2031_.spr_u2539__u3027_/* $VF was: spr┹〧 */(axxxxxxx, theme);
               sprybba = new sprybba(sprfcba, asprefa);
            }

            sprdtz.spr_u2513__u25A0_/* $VF was: spr┓■ */(new sprgeja(0.0F, 0.0F, a.getWidth(), a.getHeight()), null, sprybba);
            sprmgba[][][] asprmgba = (sprmgba[][][])null;
            sprybba[][] asprybba = (sprybba[][])null;
            sprsxba[][] asprsxba = (sprsxba[][])null;
            sprmgba[][][][] asprmgba2 = new sprmgba[1][][][];
            boolean flag = true;
            asprmgba2[0] = asprmgba;
            sprmgba[][][][] asprmgba1 = asprmgba2;
            sprybba[][][] asprybba2 = new sprybba[1][][];
            flag = true;
            asprybba2[0] = asprybba;
            sprybba[][][] asprybba1 = asprybba2;
            sprsxba[][][] asprsxba2 = new sprsxba[1][][];
            flag = true;
            asprsxba2[0] = asprsxba;
            sprsxba[][][] axxxxxxxx = asprsxba2;
            this.spr_u233C__u2153_/* $VF was: spr⌼⅓ */(sprdtz.spr_u203B__u2122_/* $VF was: spr※™ */(), spraeca, asprmgba1, asprybba1, axxxxxxxx);
            asprmgba = asprmgba1[0];
            asprybba = asprybba1[0];
            asprsxba = axxxxxxxx[0];

            int axxxxxxxxx;
            for (int j5 = axxxxxxxxx = 0; j5 < axxxxx; j5 = ++axxxxxxxxx) {
               TableRow tablerow = this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxxxxxxxx);

               int axxxxxxxxxx;
               for (int k5 = axxxxxxxxxx = 0; k5 < axxxxxx; k5 = ++axxxxxxxxxx) {
                  Cell axxxxxxxxxxx;
                  if ((axxxxxxxxxxx = tablerow.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxxxxxxxxx)).getTextFrame().getParagraphs().getCount() > 0
                     && axxxxxxxxxxx.getTextFrame().getParagraphs().get(0).getAlignment() == TextAlignmentType.RIGHT
                     && axxxxxxxxxxx.getTextFrame().getText().startsWith(" ")) {
                     float axxxxxxxxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axxxxxxxxxxx.getTextFrame(), sprxbca.class).spr_u2326_.spr_u232E__u2013_/* $VF was: spr⌮– */();
                     ITextFrameProperties itextframeproperties1 = axxxxxxxxxxx.getTextFrame();
                     String s1 = axxxxxxxxxxx.getTextFrame().getText();
                     char[] achar = new char[1];
                     boolean flag8 = true;
                     achar[0] = ' ';
                     itextframeproperties1.setText(sprraia.spr_u257F__u21C6__uFEFF__u2014_/* $VF was: spr╿⇆﻿— */(s1, achar));
                     spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axxxxxxxxxxx.getTextFrame(), sprxbca.class)
                        .spr_u25A8__u3028_/* $VF was: spr▨〨 */(
                           (float)(axxxxxxxxxxx.getWidth() - axxxxxxxxxxx.getMarginLeft() - axxxxxxxxxxx.getMarginRight()),
                           0.0F,
                           asprsxba[axxxxxxxxx][axxxxxxxxxx],
                           spraeca
                        );
                     float axxxxxxxxxxxxx;
                     int axxxxxxxxxxxxxx;
                     if ((axxxxxxxxxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axxxxxxxxxxx.getTextFrame(), sprxbca.class).spr_u2326_.spr_u232E__u2013_/* $VF was: spr⌮– */())
                        != axxxxxxxxxxxx) {
                        for (int l5 = axxxxxxxxxxxxxx = 0; l5 < axxxxxxxxxxxx / axxxxxxxxxxxxx - 1.0F; l5 = axxxxxxxxxxxxxx) {
                           ITextFrameProperties itextframeproperties = axxxxxxxxxxx.getTextFrame();
                           StringBuilder stringbuilder = new StringBuilder().insert(0, "\n");
                           String s2 = axxxxxxxxxxx.getTextFrame().getText();
                           axxxxxxxxxxxxxx++;
                           itextframeproperties.setText(stringbuilder.append(s2).toString());
                        }
                     }
                  }
               }
            }

            if (axxxxx > 0 && this.getFirstRow()) {
               TableRow tablerow1 = this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(0);

               int l1;
               for (int i6 = l1 = 0; i6 < axxxxxx; i6 = ++l1) {
                  Cell cell1 = tablerow1.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(l1);
                  if (this.spr_u00A7_ != null
                     && this.spr_u00A7_.spr_u224B_ != null
                     && cell1.getTextFrame().getTextRange() != null
                     && cell1.getTextFrame().getTextRange().isBold() == TriState.NULL) {
                     cell1.getTextFrame().getTextRange().isBold(this.spr_u00A7_.spr_u224B_.spr_u2031_);
                  }
               }
            }

            this.spr_u244A__u2153_/* $VF was: spr⑊⅓ */(asprsxba, spraeca);

            for (int j6 = axxxxxxxxx = 0; j6 < axxxxx; j6 = ++axxxxxxxxx) {
               TableRow tablerow2 = this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxxxxxxxx);

               int k2;
               for (int k6 = k2 = 0; k6 < axxxxxx; k6 = ++k2) {
                  Cell cell2;
                  if ((cell2 = tablerow2.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(k2)).spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null) {
                     GraphicFrame graphicframe1;
                     sprgeja sprgeja = (graphicframe1 = new GraphicFrame(
                           cell2.spr_u2242__u2158_/* $VF was: spr≂⅘ */(), cell2.spr_u250B__u2157_/* $VF was: spr┋⅗ */(), cell2.getWidth(), cell2.getHeight(), false, false, 0.0F
                        ))
                        .spr_u2524__u253A_/* $VF was: spr┤┺ */();
                     sprybba sprybbax;
                     sprdtz sprdtzx;
                     if ((sprybbax = asprybba[axxxxxxxxx][k2]) != null) {
                        sprybbax = sprybbax.spr_u2013__u322D__u20DF_/* $VF was: spr–㈭⃟ */(graphicframe1);
                        sprdtzx = sprdtz;
                     } else {
                        sprybbax = sprybba;
                        sprdtzx = sprdtz;
                     }

                     sprdtzx.spr_u2513__u25A0_/* $VF was: spr┓■ */(sprgeja, null, sprybbax);
                     sprmgba axxxxxxxxxx;
                     if ((axxxxxxxxxx = asprmgba[axxxxxxxxx][k2][sprogca.spr_u201C_.spr_u2540_/* $VF was: spr╀ */()]) != null) {
                        sprsuja[] asprsuja = new sprsuja[2];
                        boolean flag9 = true;
                        boolean flag11 = false;
                        asprsuja[0] = new sprsuja(sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */(), sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */());
                        asprsuja[1] = new sprsuja(sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */(), sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */());
                        sprdtz.spr_u3028__u25A0_/* $VF was: spr〨■ */(axxxxxxxxxx, asprsuja);
                     }

                     if ((axxxxxxxxxx = asprmgba[axxxxxxxxx][k2][sprogca.spr_u2018_.spr_u2540_/* $VF was: spr╀ */()]) != null) {
                        sprsuja[] asprsuja1 = new sprsuja[2];
                        boolean flag1 = true;
                        asprsuja1[0] = new sprsuja(sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */(), sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */());
                        asprsuja1[1] = new sprsuja(sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */(), sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */());
                        sprdtz.spr_u3028__u25A0_/* $VF was: spr〨■ */(axxxxxxxxxx, asprsuja1);
                     }
                  }
               }
            }

            int[] aint2 = new int[Math.max(axxxxx, axxxxxx) + 1];
            flag = true;
            int[] aint1 = aint2;
            int l6 = 0;
            aint2[0] = axxxxxx;

            for (int i2 = 0; l6 < axxxxx; l6 = ++i2) {
               TableRow tablerow3 = this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i2);
               int l2 = 0;
               int j3 = aint1[0];
               int l3 = 0;
               sprmgba sprmgba = tablerow3.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(l2).spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null
                  ? asprmgba[i2][0][sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()]
                  : null;

               while (l2 < axxxxxx) {
                  Cell cell4 = tablerow3.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(l2);
                  int j1 = l2;
                  if (cell4.spr_u252C__u2157_/* $VF was: spr┬⅗ */() != null) {
                     aint1[l2] = tablerow3.get(l2).getColSpan();
                     l2 += aint1[l2];
                     sprmgba = null;
                     j3 = l2;
                  } else {
                     int k1 = l2 + cell4.getColSpan();

                     for (int i7 = j3; i7 < k1; i7 = j3 += aint1[j3]) {
                        l2 = j3;
                        sprmgba axxxxxxxxxx;
                        if ((axxxxxxxxxx = asprmgba[i2][l2][sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()]) != sprmgba) {
                           if (sprmgba != null) {
                              float axxxxxxxxxxx = (float)this.spr_u00A9_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(l3).spr_u201D_;
                              float axxxxxxxxxxxx = (float)this.spr_u00A9_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(l2).spr_u201D_;
                              sprsuja[] asprsuja2 = new sprsuja[2];
                              boolean flag2 = true;
                              asprsuja2[0] = new sprsuja(axxxxxxxxxxx, (float)tablerow3.spr_u201D_);
                              asprsuja2[1] = new sprsuja(axxxxxxxxxxxx, (float)tablerow3.spr_u201D_);
                              sprdtz.spr_u3028__u25A0_/* $VF was: spr〨■ */(sprmgba, asprsuja2);
                           }

                           l3 = l2;
                           sprmgba = axxxxxxxxxx;
                        }
                     }

                     l2 = k1;
                     aint1[j1] = cell4.getColSpan();
                     sprmgba sprmgbax;
                     if ((sprmgbax = asprmgba[i2][l2][sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()]) != sprmgba) {
                        if (sprmgba != null) {
                           float f13 = (float)this.spr_u00A9_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(l3).spr_u201D_;
                           float f15 = (float)this.spr_u00A9_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(l2).spr_u201D_;
                           sprsuja[] asprsuja3 = new sprsuja[2];
                           boolean flag3 = true;
                           asprsuja3[0] = new sprsuja(f13, (float)tablerow3.spr_u201D_);
                           asprsuja3[1] = new sprsuja(f15, (float)tablerow3.spr_u201D_);
                           sprdtz.spr_u3028__u25A0_/* $VF was: spr〨■ */(sprmgba, asprsuja3);
                        }

                        l3 = l2;
                        sprmgba = sprmgbax;
                     }
                  }
               }
            }

            aint1[axxxxxx] = 1;
            int j2 = axxxxx;
            TableRow tablerow4 = this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(j2);
            int i3 = 0;
            int k3 = 0;
            sprmgba sprmgba = asprmgba[j2][0][sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()];

            for (int j7 = i3; j7 <= axxxxxx; j7 = i3 += aint1[i3]) {
               sprmgba sprmgbax;
               if ((sprmgbax = asprmgba[j2][i3][sprogca.spr_u00B6_.spr_u2540_/* $VF was: spr╀ */()]) != sprmgba) {
                  if (sprmgba != null) {
                     float f9 = (float)this.spr_u00A9_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(k3).spr_u201D_;
                     float f11 = (float)this.spr_u00A9_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i3).spr_u201D_;
                     sprsuja[] asprsuja4 = new sprsuja[2];
                     boolean flag4 = true;
                     asprsuja4[0] = new sprsuja(f9, (float)tablerow4.spr_u201D_);
                     asprsuja4[1] = new sprsuja(f11, (float)tablerow4.spr_u201D_);
                     sprdtz.spr_u3028__u25A0_/* $VF was: spr〨■ */(sprmgba, asprsuja4);
                  }

                  k3 = i3;
                  sprmgba = sprmgbax;
               }
            }

            aint1[0] = axxxxx;

            for (int k7 = j2 = 0; k7 < axxxxxx; k7 = ++j2) {
               TableColumn tablecolumn = this.spr_u00A9_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(j2);
               i3 = 0;
               k3 = aint1[0];
               int i4 = 0;
               sprmgba sprmgbax = tablecolumn.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i3).spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null
                  ? asprmgba[0][j2][sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()]
                  : null;

               while (i3 < axxxxx) {
                  Cell cell5 = tablecolumn.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i3);
                  int j4 = i3;
                  if (cell5.spr_u252C__u2157_/* $VF was: spr┬⅗ */() != null) {
                     aint1[i3] = tablecolumn.get(i3).getRowSpan();
                     i3 += aint1[i3];
                     sprmgbax = null;
                     k3 = i3;
                  } else {
                     int k4 = i3 + cell5.getRowSpan();

                     for (int l7 = k3; l7 < k4; l7 = k3 += aint1[k3]) {
                        i3 = k3;
                        sprmgba sprmgbaxx;
                        if ((sprmgbaxx = asprmgba[i3][j2][sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()]) != sprmgbax) {
                           if (sprmgbax != null) {
                              float f14 = (float)this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i4).spr_u201D_;
                              float f16 = (float)this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i3).spr_u201D_;
                              sprsuja[] asprsuja5 = new sprsuja[2];
                              boolean flag5 = true;
                              asprsuja5[0] = new sprsuja((float)tablecolumn.spr_u201D_, f14);
                              asprsuja5[1] = new sprsuja((float)tablecolumn.spr_u201D_, f16);
                              sprdtz.spr_u3028__u25A0_/* $VF was: spr〨■ */(sprmgbax, asprsuja5);
                           }

                           i4 = i3;
                           sprmgbax = sprmgbaxx;
                        }
                     }

                     i3 = k4;
                     aint1[j4] = cell5.getRowSpan();
                     sprmgba sprmgbaxx = asprmgba[i3][j2][sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()];
                     Cell cell6 = cell5;
                     if (i3 < axxxxx - 1) {
                        cell6 = tablecolumn.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i3 + 1);
                     }

                     if (sprmgbaxx != sprmgbax || cell6.spr_u252C__u2157_/* $VF was: spr┬⅗ */() != null) {
                        if (sprmgbax != null) {
                           float f17 = (float)this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i4).spr_u201D_;
                           float axxxxxxxxxx = (float)this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i3).spr_u201D_;
                           sprsuja[] asprsuja6 = new sprsuja[2];
                           boolean flag6 = true;
                           asprsuja6[0] = new sprsuja((float)tablecolumn.spr_u201D_, f17);
                           asprsuja6[1] = new sprsuja((float)tablecolumn.spr_u201D_, axxxxxxxxxx);
                           sprdtz.spr_u3028__u25A0_/* $VF was: spr〨■ */(sprmgbax, asprsuja6);
                        }

                        i4 = i3;
                        sprmgbax = sprmgbaxx;
                     }
                  }
               }
            }

            aint1[axxxxx] = 1;
            j2 = axxxxxx;
            TableColumn tablecolumn1 = this.spr_u00A9_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(j2);
            i3 = 0;
            k3 = 0;
            sprmgba = asprmgba[0][j2][sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()];

            for (int i8 = i3; i8 <= axxxxx; i8 = i3 += aint1[i3]) {
               sprmgba sprmgbax;
               if ((sprmgbax = asprmgba[i3][j2][sprogca.spr_u2020_.spr_u2540_/* $VF was: spr╀ */()]) != sprmgba) {
                  if (sprmgba != null) {
                     float f10 = (float)this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(k3).spr_u201D_;
                     float f12 = (float)this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i3).spr_u201D_;
                     sprsuja[] asprsuja7 = new sprsuja[2];
                     boolean flag7 = true;
                     asprsuja7[0] = new sprsuja((float)tablecolumn1.spr_u201D_, f10);
                     asprsuja7[1] = new sprsuja((float)tablecolumn1.spr_u201D_, f12);
                     sprdtz.spr_u3028__u25A0_/* $VF was: spr〨■ */(sprmgba, asprsuja7);
                  }

                  k3 = i3;
                  sprmgba = sprmgbax;
               }
            }

            for (int j8 = j2 = 0; j8 < axxxxx; j8 = ++j2) {
               tablerow4 = this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(j2);

               for (int k8 = i3 = 0; k8 < axxxxxx; k8 = ++i3) {
                  Cell cell3;
                  if ((cell3 = tablerow4.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i3)).spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null) {
                     graphicframe2 = new GraphicFrame(cell3.getOffsetX(), cell3.getOffsetY(), cell3.getWidth(), cell3.getHeight(), false, false, 0.0F);
                     sprqgp sprqgpx = spr_u2593__u2153_/* $VF was: spr▓⅓ */(
                        graphicframe2,
                        graphicframe2.spr_u2524__u253A_/* $VF was: spr┤┺ */(),
                        (float)cell3.getMarginLeft(),
                        (float)cell3.getMarginTop(),
                        0.0F,
                        0.0F,
                        cell3.getVerticalTextType(),
                        spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(cell3.getTextFrame(), sprxbca.class).spr_u2021_,
                        sprdtz.spr_u203B__u2122_/* $VF was: spr※™ */()
                     );
                     sprdtz.spr_u2523__u250B_/* $VF was: spr┣┋ */(sprqgpx);
                     sprdtz sprdtzx;
                     if (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(cell3.getTextFrame(), sprxbca.class).spr_u2520__u3028_/* $VF was: spr┠〨 */().getValue()
                        == VerticalTextType.EAST_ASIAN_VERTICAL.getValue()) {
                        sprxbca sprxbca;
                        (sprxbca = new sprxbca(cell3)).spr_u2578__u3027_/* $VF was: spr╸〧 */((sprxbca)cell3.getTextFrame());

                        int l4;
                        for (int l8 = l4 = 0; l8 < sprxbca.getParagraphs().getCount(); l8 = ++l4) {
                           ParagraphEx paragraphex = sprxbca.getParagraphs().get(l4);

                           int i5;
                           for (int i9 = i5 = 0; i9 < paragraphex.getTextRanges().getCount(); i9 = ++i5) {
                              PortionEx portionex;
                              String s = (portionex = paragraphex.getTextRanges().get(i5)).getText();
                              int[] aint3 = new int[1];
                              flag = true;
                              aint3[0] = i5;
                              int[] axxxxxxxxxx = aint3;
                              sprxbca.spr_u06E9__u3028_/* $VF was: spr۩〨 */(paragraphex, portionex, s, axxxxxxxxxx);
                              i5 = aint3[0];
                           }
                        }

                        sprxbca.spr_u25A8__u3028_/* $VF was: spr▨〨 */(
                           (float)(cell3.getWidth() - cell3.getMarginTop() - cell3.getMarginBottom()),
                           (float)(cell3.getHeight() - cell3.getMarginLeft() - cell3.getMarginRight()),
                           asprsxba[j2][i3],
                           spraeca
                        );
                        sprxbca.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
                        sprdtzx = sprdtz;
                     } else {
                        spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(cell3.getTextFrame(), sprxbca.class).spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
                        sprdtzx = sprdtz;
                     }

                     sprdtzx.spr_u2523__u250B_/* $VF was: spr┣┋ */(axxxx);
                  }
               }
            }
         }
      }
   }

   @Override
   public void spr_u2018__u2018_/* $VF was: spr‘‘ */(TableBorderType tablebordertype, double d0, sprmqja sprmqja) {
      int a;
      int ax;
      TableBorderType tablebordertype1;
      TableBorderType tablebordertype2;
      TableBorderType tablebordertype3;
      TableBorderType tablebordertype4;
      for (int l = a = 0; l < this.getTableRows().getCount(); l = ++a) {
         for (int k = ax = 0; k < this.getColumnsList().getCount(); k = ++ax) {
            this.getTableRows().get(a).get(ax).getBorderTop().setFillType(FillFormatType.NONE);
            this.getTableRows().get(a).get(ax).getBorderLeft().setFillType(FillFormatType.NONE);
            this.getTableRows().get(a).get(ax).getBorderBottom().setFillType(FillFormatType.NONE);
            this.getTableRows().get(a).get(ax).getBorderRight().setFillType(FillFormatType.NONE);
            if ((tablebordertype.getValue() & TableBorderType.None.getValue()) != TableBorderType.None.getValue()) {
               if ((tablebordertype.getValue() & TableBorderType.All.getValue()) == TableBorderType.All.getValue()) {
                  this.getTableRows().get(a).get(ax).getBorderTop().setFillType(FillFormatType.SOLID);
                  this.getTableRows().get(a).get(ax).getBorderLeft().setFillType(FillFormatType.SOLID);
                  this.getTableRows().get(a).get(ax).getBorderBottom().setFillType(FillFormatType.SOLID);
                  this.getTableRows().get(a).get(ax).getBorderRight().setFillType(FillFormatType.SOLID);
                  this.getTableRows().get(a).get(ax).getBorderTop().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                  this.getTableRows().get(a).get(ax).getBorderLeft().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                  this.getTableRows().get(a).get(ax).getBorderBottom().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                  this.getTableRows().get(a).get(ax).getBorderRight().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                  this.getTableRows().get(a).get(ax).getBorderTop().setWidth(d0);
                  this.getTableRows().get(a).get(ax).getBorderLeft().setWidth(d0);
                  this.getTableRows().get(a).get(ax).getBorderBottom().setWidth(d0);
                  this.getTableRows().get(a).get(ax).getBorderRight().setWidth(d0);
               }

               label139: {
                  if ((tablebordertype.getValue() & TableBorderType.Inside.getValue()) == TableBorderType.Inside.getValue()) {
                     if (a == 0) {
                        this.getTableRows().get(a).get(ax).getBorderBottom().setFillType(FillFormatType.SOLID);
                        this.getTableRows().get(a).get(ax).getBorderBottom().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                        this.getTableRows().get(a).get(ax).getBorderBottom().setWidth(d0);
                        if (ax == 0) {
                           tablebordertype1 = tablebordertype;
                           this.getTableRows().get(a).get(ax).getBorderRight().setFillType(FillFormatType.SOLID);
                           this.getTableRows().get(a).get(ax).getBorderRight().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                           this.getTableRows().get(a).get(ax).getBorderRight().setWidth(d0);
                        } else if (ax == this.getColumnsList().getCount() - 1) {
                           tablebordertype1 = tablebordertype;
                           this.getTableRows().get(a).get(ax).getBorderLeft().setFillType(FillFormatType.SOLID);
                           this.getTableRows().get(a).get(ax).getBorderLeft().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                           this.getTableRows().get(a).get(ax).getBorderLeft().setWidth(d0);
                        } else {
                           this.getTableRows().get(a).get(ax).getBorderLeft().setFillType(FillFormatType.SOLID);
                           this.getTableRows().get(a).get(ax).getBorderRight().setFillType(FillFormatType.SOLID);
                           this.getTableRows().get(a).get(ax).getBorderLeft().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                           this.getTableRows().get(a).get(ax).getBorderLeft().setWidth(d0);
                           this.getTableRows().get(a).get(ax).getBorderRight().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                           this.getTableRows().get(a).get(ax).getBorderRight().setWidth(d0);
                           tablebordertype1 = tablebordertype;
                        }
                        break label139;
                     }

                     if (a == this.getTableRows().getCount() - 1) {
                        this.getTableRows().get(a).get(ax).getBorderTop().setFillType(FillFormatType.SOLID);
                        this.getTableRows().get(a).get(ax).getBorderTop().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                        this.getTableRows().get(a).get(ax).getBorderTop().setWidth(d0);
                        if (ax == 0) {
                           tablebordertype1 = tablebordertype;
                           this.getTableRows().get(a).get(ax).getBorderRight().setFillType(FillFormatType.SOLID);
                           this.getTableRows().get(a).get(ax).getBorderRight().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                           this.getTableRows().get(a).get(ax).getBorderRight().setWidth(d0);
                        } else if (ax == this.getColumnsList().getCount() - 1) {
                           tablebordertype1 = tablebordertype;
                           this.getTableRows().get(a).get(ax).getBorderLeft().setFillType(FillFormatType.SOLID);
                           this.getTableRows().get(a).get(ax).getBorderLeft().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                           this.getTableRows().get(a).get(ax).getBorderLeft().setWidth(d0);
                        } else {
                           this.getTableRows().get(a).get(ax).getBorderLeft().setFillType(FillFormatType.SOLID);
                           this.getTableRows().get(a).get(ax).getBorderRight().setFillType(FillFormatType.SOLID);
                           this.getTableRows().get(a).get(ax).getBorderLeft().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                           this.getTableRows().get(a).get(ax).getBorderLeft().setWidth(d0);
                           this.getTableRows().get(a).get(ax).getBorderRight().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                           this.getTableRows().get(a).get(ax).getBorderRight().setWidth(d0);
                           tablebordertype1 = tablebordertype;
                        }
                        break label139;
                     }

                     if (ax == 0) {
                        tablebordertype1 = tablebordertype;
                        this.getTableRows().get(a).get(ax).getBorderTop().setFillType(FillFormatType.SOLID);
                        this.getTableRows().get(a).get(ax).getBorderTop().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                        this.getTableRows().get(a).get(ax).getBorderTop().setWidth(d0);
                        this.getTableRows().get(a).get(ax).getBorderBottom().setFillType(FillFormatType.SOLID);
                        this.getTableRows().get(a).get(ax).getBorderBottom().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                        this.getTableRows().get(a).get(ax).getBorderBottom().setWidth(d0);
                        this.getTableRows().get(a).get(ax).getBorderRight().setFillType(FillFormatType.SOLID);
                        this.getTableRows().get(a).get(ax).getBorderRight().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                        this.getTableRows().get(a).get(ax).getBorderRight().setWidth(d0);
                        break label139;
                     }

                     if (ax == this.getColumnsList().getCount() - 1) {
                        tablebordertype1 = tablebordertype;
                        this.getTableRows().get(a).get(ax).getBorderTop().setFillType(FillFormatType.SOLID);
                        this.getTableRows().get(a).get(ax).getBorderTop().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                        this.getTableRows().get(a).get(ax).getBorderTop().setWidth(d0);
                        this.getTableRows().get(a).get(ax).getBorderBottom().setFillType(FillFormatType.SOLID);
                        this.getTableRows().get(a).get(ax).getBorderBottom().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                        this.getTableRows().get(a).get(ax).getBorderBottom().setWidth(d0);
                        this.getTableRows().get(a).get(ax).getBorderLeft().setFillType(FillFormatType.SOLID);
                        this.getTableRows().get(a).get(ax).getBorderLeft().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                        this.getTableRows().get(a).get(ax).getBorderLeft().setWidth(d0);
                        break label139;
                     }

                     this.getTableRows().get(a).get(ax).getBorderRight().setFillType(FillFormatType.SOLID);
                     this.getTableRows().get(a).get(ax).getBorderRight().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                     this.getTableRows().get(a).get(ax).getBorderRight().setWidth(d0);
                     this.getTableRows().get(a).get(ax).getBorderTop().setFillType(FillFormatType.SOLID);
                     this.getTableRows().get(a).get(ax).getBorderTop().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                     this.getTableRows().get(a).get(ax).getBorderTop().setWidth(d0);
                     this.getTableRows().get(a).get(ax).getBorderBottom().setFillType(FillFormatType.SOLID);
                     this.getTableRows().get(a).get(ax).getBorderBottom().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                     this.getTableRows().get(a).get(ax).getBorderBottom().setWidth(d0);
                     this.getTableRows().get(a).get(ax).getBorderLeft().setFillType(FillFormatType.SOLID);
                     this.getTableRows().get(a).get(ax).getBorderLeft().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                     this.getTableRows().get(a).get(ax).getBorderLeft().setWidth(d0);
                  }

                  tablebordertype1 = tablebordertype;
               }

               label127: {
                  if ((tablebordertype1.getValue() & TableBorderType.Outside.getValue()) == TableBorderType.Outside.getValue()) {
                     if (a == 0) {
                        this.getTableRows().get(a).get(ax).getBorderTop().setFillType(FillFormatType.SOLID);
                        this.getTableRows().get(a).get(ax).getBorderTop().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                        this.getTableRows().get(a).get(ax).getBorderTop().setWidth(d0);
                        if (ax == 0) {
                           tablebordertype2 = tablebordertype;
                           this.getTableRows().get(a).get(ax).getBorderLeft().setFillType(FillFormatType.SOLID);
                           this.getTableRows().get(a).get(ax).getBorderLeft().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                           this.getTableRows().get(a).get(ax).getBorderLeft().setWidth(d0);
                           break label127;
                        }

                        if (ax == this.getColumnsList().getCount() - 1) {
                           tablebordertype2 = tablebordertype;
                           this.getTableRows().get(a).get(ax).getBorderRight().setFillType(FillFormatType.SOLID);
                           this.getTableRows().get(a).get(ax).getBorderRight().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                           this.getTableRows().get(a).get(ax).getBorderRight().setWidth(d0);
                           break label127;
                        }
                     } else if (a == this.getTableRows().getCount() - 1) {
                        this.getTableRows().get(a).get(ax).getBorderBottom().setFillType(FillFormatType.SOLID);
                        this.getTableRows().get(a).get(ax).getBorderBottom().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                        this.getTableRows().get(a).get(ax).getBorderBottom().setWidth(d0);
                        if (ax == 0) {
                           tablebordertype2 = tablebordertype;
                           this.getTableRows().get(a).get(ax).getBorderLeft().setFillType(FillFormatType.SOLID);
                           this.getTableRows().get(a).get(ax).getBorderLeft().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                           this.getTableRows().get(a).get(ax).getBorderLeft().setWidth(d0);
                           break label127;
                        }

                        if (ax == this.getColumnsList().getCount() - 1) {
                           tablebordertype2 = tablebordertype;
                           this.getTableRows().get(a).get(ax).getBorderRight().setFillType(FillFormatType.SOLID);
                           this.getTableRows().get(a).get(ax).getBorderRight().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                           this.getTableRows().get(a).get(ax).getBorderRight().setWidth(d0);
                           break label127;
                        }
                     } else {
                        if (ax == 0) {
                           tablebordertype2 = tablebordertype;
                           this.getTableRows().get(a).get(ax).getBorderLeft().setFillType(FillFormatType.SOLID);
                           this.getTableRows().get(a).get(ax).getBorderLeft().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                           this.getTableRows().get(a).get(ax).getBorderLeft().setWidth(d0);
                           break label127;
                        }

                        if (ax == this.getColumnsList().getCount() - 1) {
                           this.getTableRows().get(a).get(ax).getBorderRight().setFillType(FillFormatType.SOLID);
                           this.getTableRows().get(a).get(ax).getBorderRight().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                           this.getTableRows().get(a).get(ax).getBorderRight().setWidth(d0);
                        }
                     }
                  }

                  tablebordertype2 = tablebordertype;
               }

               if ((tablebordertype2.getValue() & TableBorderType.Toggle_Top.getValue()) == TableBorderType.Toggle_Top.getValue()) {
                  this.getTableRows().get(0).get(ax).getBorderTop().setFillType(FillFormatType.SOLID);
                  this.getTableRows().get(0).get(ax).getBorderTop().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                  this.getTableRows().get(0).get(ax).getBorderTop().setWidth(d0);
               }

               if ((tablebordertype.getValue() & TableBorderType.Toggle_Bottom.getValue()) == TableBorderType.Toggle_Bottom.getValue()) {
                  this.getTableRows().get(this.getTableRows().getCount() - 1).get(ax).getBorderBottom().setFillType(FillFormatType.SOLID);
                  this.getTableRows().get(this.getTableRows().getCount() - 1).get(ax).getBorderBottom().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                  this.getTableRows().get(this.getTableRows().getCount() - 1).get(ax).getBorderBottom().setWidth(d0);
               }

               if ((tablebordertype.getValue() & TableBorderType.Toggle_Left.getValue()) == TableBorderType.Toggle_Left.getValue()) {
                  this.getTableRows().get(a).get(0).getBorderLeft().setFillType(FillFormatType.SOLID);
                  this.getTableRows().get(a).get(0).getBorderLeft().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                  this.getTableRows().get(a).get(0).getBorderLeft().setWidth(d0);
               }

               if ((tablebordertype.getValue() & TableBorderType.Toggle_Right.getValue()) == TableBorderType.Toggle_Right.getValue()) {
                  this.getTableRows().get(a).get(this.getColumnsList().getCount() - 1).getBorderRight().setFillType(FillFormatType.SOLID);
                  this.getTableRows().get(a).get(this.getColumnsList().getCount() - 1).getBorderRight().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                  this.getTableRows().get(a).get(this.getColumnsList().getCount() - 1).getBorderRight().setWidth(d0);
               }

               label107: {
                  if ((tablebordertype.getValue() & TableBorderType.Inside_Horizontal.getValue()) == TableBorderType.Inside_Horizontal.getValue()) {
                     if (a == 0) {
                        tablebordertype3 = tablebordertype;
                        this.getTableRows().get(a).get(ax).getBorderBottom().setFillType(FillFormatType.SOLID);
                        this.getTableRows().get(a).get(ax).getBorderBottom().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                        this.getTableRows().get(a).get(ax).getBorderBottom().setWidth(d0);
                        break label107;
                     }

                     if (a == this.getTableRows().getCount() - 1) {
                        tablebordertype3 = tablebordertype;
                        this.getTableRows().get(a).get(ax).getBorderTop().setFillType(FillFormatType.SOLID);
                        this.getTableRows().get(a).get(ax).getBorderTop().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                        this.getTableRows().get(a).get(ax).getBorderTop().setWidth(d0);
                        break label107;
                     }

                     this.getTableRows().get(a).get(ax).getBorderTop().setFillType(FillFormatType.SOLID);
                     this.getTableRows().get(a).get(ax).getBorderTop().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                     this.getTableRows().get(a).get(ax).getBorderTop().setWidth(d0);
                     this.getTableRows().get(a).get(ax).getBorderBottom().setFillType(FillFormatType.SOLID);
                     this.getTableRows().get(a).get(ax).getBorderBottom().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                     this.getTableRows().get(a).get(ax).getBorderBottom().setWidth(d0);
                  }

                  tablebordertype3 = tablebordertype;
               }

               label99: {
                  if ((tablebordertype3.getValue() & TableBorderType.Inside_Vertical.getValue()) == TableBorderType.Inside_Vertical.getValue()) {
                     if (ax == 0) {
                        tablebordertype4 = tablebordertype;
                        this.getTableRows().get(a).get(ax).getBorderRight().setFillType(FillFormatType.SOLID);
                        this.getTableRows().get(a).get(ax).getBorderRight().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                        this.getTableRows().get(a).get(ax).getBorderRight().setWidth(d0);
                        break label99;
                     }

                     if (ax == this.getColumnsList().getCount() - 1) {
                        tablebordertype4 = tablebordertype;
                        this.getTableRows().get(a).get(ax).getBorderLeft().setFillType(FillFormatType.SOLID);
                        this.getTableRows().get(a).get(ax).getBorderLeft().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                        this.getTableRows().get(a).get(ax).getBorderLeft().setWidth(d0);
                        break label99;
                     }

                     this.getTableRows().get(a).get(ax).getBorderLeft().setFillType(FillFormatType.SOLID);
                     this.getTableRows().get(a).get(ax).getBorderLeft().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                     this.getTableRows().get(a).get(ax).getBorderLeft().setWidth(d0);
                     this.getTableRows().get(a).get(ax).getBorderRight().setFillType(FillFormatType.SOLID);
                     this.getTableRows().get(a).get(ax).getBorderRight().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                     this.getTableRows().get(a).get(ax).getBorderRight().setWidth(d0);
                  }

                  tablebordertype4 = tablebordertype;
               }

               if ((tablebordertype4.getValue() & TableBorderType.Diagonal_Down.getValue()) == TableBorderType.Diagonal_Down.getValue()) {
                  this.getTableRows().get(a).get(ax).getBorderDiagonalDown().setFillType(FillFormatType.SOLID);
                  this.getTableRows().get(a).get(ax).getBorderDiagonalDown().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                  this.getTableRows().get(a).get(ax).getBorderDiagonalDown().setWidth(d0);
               }

               if ((tablebordertype.getValue() & TableBorderType.Diagonal_Up.getValue()) == TableBorderType.Diagonal_Up.getValue()) {
                  this.getTableRows().get(a).get(ax).getBorderDiagonalUp().setFillType(FillFormatType.SOLID);
                  this.getTableRows().get(a).get(ax).getBorderDiagonalUp().getSolidFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja);
                  this.getTableRows().get(a).get(ax).getBorderDiagonalUp().setWidth(d0);
               }
            }
         }
      }
   }

   public void spr_u2031__u2153_/* $VF was: spr‱⅓ */(sprpoaa sprpoaa, sprgoca sprgoca) throws Exception {
      int i = 0;
      if (sprpoaa.spr_u2556__u25A4_/* $VF was: spr╖▤ */() != null && sprpoaa.spr_u2556__u25A4_/* $VF was: spr╖▤ */().spr_u2507__u258A_/* $VF was: spr┇▊ */()) {
         sprupaa a;
         int j = (a = sprpoaa.spr_u21C7__u2018_/* $VF was: spr⇇‘ */()).size();
         spragp spragp = new spragp();
         spragp spragpx = new spragp();

         int ax;
         for (int j7 = ax = 1; j7 < j; j7 = ++ax) {
            Object axx;
            if ((axx = a.get(ax)) instanceof sprksaa) {
               sprksaa axxx;
               double d0 = (
                     (axxx = (sprksaa)axx).spr_u2026__u258B_/* $VF was: spr…▋ */() != null
                        ? axxx.spr_u2026__u258B_/* $VF was: spr…▋ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                        : axxx.spr_u3028__u258A_/* $VF was: spr〨▊ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                  )
                  / 8.0;
               double d1 = (axxx.spr_u2026__u258B_/* $VF was: spr…▋ */() != null ? axxx.spr_u2026__u258B_/* $VF was: spr…▋ */().spr_u3181_() : axxx.spr_u3028__u258A_/* $VF was: spr〨▊ */().spr_u3181_()) / 8.0;
               double d2 = (
                     axxx.spr_u2026__u258B_/* $VF was: spr…▋ */() != null
                        ? axxx.spr_u2026__u258B_/* $VF was: spr…▋ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                        : axxx.spr_u3028__u258A_/* $VF was: spr〨▊ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                  )
                  / 8.0;
               double axxxx = (
                     axxx.spr_u2026__u258B_/* $VF was: spr…▋ */() != null
                        ? axxx.spr_u2026__u258B_/* $VF was: spr…▋ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                        : axxx.spr_u3028__u258A_/* $VF was: spr〨▊ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                  )
                  / 8.0;
               spragp.spr_u257A__u00AC_/* $VF was: spr╺¬ */(d0, null);
               spragpx.spr_u257A__u00AC_/* $VF was: spr╺¬ */(d1, null);
               spragp.spr_u257A__u00AC_/* $VF was: spr╺¬ */(d0 + d2, null);
               spragpx.spr_u257A__u00AC_/* $VF was: spr╺¬ */(d1 + axxxx, null);
            }
         }

         double d8 = (Double)spragp.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(0);
         double d9 = (Double)spragpx.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(0);
         ((Shape)this).spr_u00B6_.spr_u25A0__u253F_/* $VF was: spr■┿ */((float)d8);
         ((Shape)this).spr_u00B6_.spr_u2514__u253F_/* $VF was: spr└┿ */((float)d9);
         ((Shape)this).spr_u00B6_.spr_u2339__u00AC_/* $VF was: spr⌹¬ */((float)((Double)spragp.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(spragp.size() - 1) - d8));
         ((Shape)this).spr_u00B6_.spr_u2581__u2539_/* $VF was: spr▁┹ */((float)((Double)spragpx.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(spragpx.size() - 1) - d9));
         if (a.get(0) instanceof sprksaa) {
            sprksaa axx;
            double d10 = (
                  (axx = (sprksaa)a.get(0)).spr_u2026__u258B_/* $VF was: spr…▋ */() != null
                     ? axx.spr_u2026__u258B_/* $VF was: spr…▋ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                     : axx.spr_u3028__u258A_/* $VF was: spr〨▊ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
               )
               / 8.0;
            double d11 = (axx.spr_u2026__u258B_/* $VF was: spr…▋ */() != null ? axx.spr_u2026__u258B_/* $VF was: spr…▋ */().spr_u3181_() : axx.spr_u3028__u258A_/* $VF was: spr〨▊ */().spr_u3181_()) / 8.0;
            if (d10 != 0.0 || d11 != 0.0) {
               ((Shape)this).spr_u00B6_.spr_u25A0__u253F_/* $VF was: spr■┿ */((float)d10);
               ((Shape)this).spr_u00B6_.spr_u2514__u253F_/* $VF was: spr└┿ */((float)d11);
            }
         }

         int l1 = spragpx.size();
         int i2 = spragp.size();
         this.spr_u2022_ = new TableRowCollection();
         this.spr_u2022_.spr_u2031_.ensureCapacity(l1);
         this.spr_u00A9_ = new ColumnCollection();
         this.spr_u00A9_.spr_u2031_.spr_u233E__u2507_/* $VF was: spr⌾┇ */(i2);

         int axx;
         for (int i5 = axx = 0; i5 < spragp.size(); i5 = axx) {
            sprwvn sprwvn = this.spr_u00A9_.spr_u2031_;
            double d14 = (Double)spragp.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(axx);
            axx++;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, new TableColumn(this, d14 - d8));
         }

         for (int j5 = axx = 0; j5 < spragpx.size(); j5 = axx) {
            ArrayList arraylist = this.spr_u2022_.spr_u2031_;
            double d13 = (Double)spragpx.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(axx) - d9;
            axx++;
            sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, new TableRow(this, d13, 0.1));
         }

         for (int k5 = axx = 1; k5 < j; k5 = ++axx) {
            sprgvaa axxx;
            sprksaa sprksaax;
            if ((sprksaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a.get(axx), sprksaa.class)) != null
               && (axxx = sprksaax.spr_u2582__u2520_/* $VF was: spr▂┠ */().spr_u201D__u253C_/* $VF was: spr”┼ */()) != sprgvaa.spr_u2026_
               && axxx != sprgvaa.spr_u00A9_
               && axxx != sprgvaa.spr_u2031_) {
               throw new AppException(
                  sprtsq.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "?\u0000\u0007\u001c\u000fR\u001b\u001a\t\u0002\rR\u0001\u001c\u001b\u001b\f\u0017H\u0013H\u0006\t\u0010\u0004\u0017F"
                  )
               );
            }
         }

         this.spr_u258B__u2153_/* $VF was: spr▋⅓ */(l1, i2);

         for (int l5 = axx = 1; l5 < j; l5 = ++axx) {
            Object object1;
            if ((object1 = a.get(axx)) instanceof sprksaa) {
               sprksaa sprksaa;
               sprksaa sprksaax = sprksaa = (sprksaa)object1;
               sprgvaa sprgvaa = sprksaax.spr_u2582__u2520_/* $VF was: spr▂┠ */().spr_u201D__u253C_/* $VF was: spr”┼ */();
               double d4 = (
                        sprksaax.spr_u2026__u258B_/* $VF was: spr…▋ */() != null
                           ? sprksaa.spr_u2026__u258B_/* $VF was: spr…▋ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                           : sprksaa.spr_u3028__u258A_/* $VF was: spr〨▊ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                     )
                     / 8.0
                  - d8;
               double d5 = (
                        sprksaa.spr_u2026__u258B_/* $VF was: spr…▋ */() != null ? sprksaa.spr_u2026__u258B_/* $VF was: spr…▋ */().spr_u3181_() : sprksaa.spr_u3028__u258A_/* $VF was: spr〨▊ */().spr_u3181_()
                     )
                     / 8.0
                  - d9;
               double d6 = (
                     sprksaa.spr_u2026__u258B_/* $VF was: spr…▋ */() != null
                        ? sprksaa.spr_u2026__u258B_/* $VF was: spr…▋ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                        : sprksaa.spr_u3028__u258A_/* $VF was: spr〨▊ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                  )
                  / 8.0;
               double d7 = (
                     sprksaa.spr_u2026__u258B_/* $VF was: spr…▋ */() != null
                        ? sprksaa.spr_u2026__u258B_/* $VF was: spr…▋ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                        : sprksaa.spr_u3028__u258A_/* $VF was: spr〨▊ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                  )
                  / 8.0;
               int axxx = this.spr_u00A9_.get(0).spr_u2589__u3028_/* $VF was: spr▉〨 */(d5);
               int axxxx = this.spr_u2022_.get(0).spr_u2589__u3028_/* $VF was: spr▉〨 */(d4);
               Cell cell = this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxx).spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxxx);
               if (sprgvaa == sprgvaa.spr_u2026_) {
                  TextLineFormat textlineformat = null;
                  int j3 = 0;
                  int l3 = 0;
                  TextLineFormat textlineformat1;
                  if (d6 == 0.0) {
                     textlineformat = cell.getBorderLeft();
                     l3 = 1;
                     textlineformat1 = textlineformat;
                  } else if (d7 == 0.0) {
                     textlineformat = cell.getBorderTop();
                     j3 = 1;
                     textlineformat1 = textlineformat;
                  } else {
                     textlineformat1 = sprksaa.spr_u2582__u2520_/* $VF was: spr▂┠ */().spr_u2542__u25A2_/* $VF was: spr╂▢ */()
                           == sprksaa.spr_u2582__u2520_/* $VF was: spr▂┠ */().spr_u25A1__u25A4_/* $VF was: spr□▤ */()
                        ? cell.getBorderDiagonalDown()
                        : cell.getBorderDiagonalUp();
                  }

                  textlineformat1.spr_u2592__u3028_/* $VF was: spr▒〨 */(sprksaa, sprgoca, true, LineJoinType.MITER, false);
                  if (l3 != 0) {
                     int i4 = axxx + 1;

                     for (Cell cell3 = cell; cell3.spr_u2155__u2157_/* $VF was: spr⅕⅗ */().spr_u2533__u3028_/* $VF was: spr┳〨 */(i4) < d5 + d7; i4++) {
                        cell3 = cell;
                     }

                     int k4;
                     for (int k6 = k4 = axxx + 1; k6 < i4; k6 = k4) {
                        TextLineFormat textlineformat2 = cell.spr_u2155__u2157_/* $VF was: spr⅕⅗ */().spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(k4).getBorderLeft();
                        k4++;
                        textlineformat2.spr_u232C__u3028_/* $VF was: spr⌬〨 */(cell.getBorderLeft());
                     }
                  }

                  if (j3 != 0) {
                     int j4 = axxxx + 1;

                     for (Cell cell4 = cell; cell4.spr_u322E__u20DE__u2157_/* $VF was: spr㈮⃞⅗ */().spr_u2533__u3028_/* $VF was: spr┳〨 */(j4) < d4 + d6; j4++) {
                        cell4 = cell;
                     }

                     int l4;
                     for (int l6 = l4 = axxxx + 1; l6 < j4; l6 = l4) {
                        TextLineFormat textlineformat3 = cell.spr_u322E__u20DE__u2157_/* $VF was: spr㈮⃞⅗ */().spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(l4).getBorderTop();
                        l4++;
                        textlineformat3.spr_u232C__u3028_/* $VF was: spr⌬〨 */(cell.getBorderTop());
                     }
                  }
               } else {
                  if (sprgvaa != sprgvaa.spr_u00A9_ && sprgvaa != sprgvaa.spr_u2031_) {
                     throw new AppException(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r-51=\u007f)7;/?\u007f31)6>:z>z+;=6:t"));
                  }

                  cell.getFillFormat().spr_u215D__u2539_/* $VF was: spr⅝┹ */(sprksaa, sprgoca);
                  sprrtaa axxxxx;
                  if ((axxxxx = sprksaa.spr_u2156__u25A4_/* $VF was: spr⅖▤ */()) != null && axxxxx.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u250F__u2543_/* $VF was: spr┏╃ */()) {
                     cell.spr_uFE3C_ = new sprxbca(cell, sprksaa, sprgoca);
                     if (axxxxx.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().spr_u2019__u2588_/* $VF was: spr’█ */() != 7) {
                     }

                     ActiveSlide activeslide = this.getParent();
                     sprwmca sprwmca = null;
                     sprdgca sprdgca;
                     if (activeslide instanceof sprnwba) {
                        sprwmca = ((sprnwba)activeslide).spr_u2585__u2153_/* $VF was: spr▅⅓ */();
                        sprdgca = this;
                     } else if (activeslide instanceof sprzlca) {
                        sprwmca = ((sprzlca)activeslide).spr_u2585__u2153_/* $VF was: spr▅⅓ */();
                        sprdgca = this;
                     } else {
                        if (activeslide instanceof sprwmca) {
                           sprwmca = (sprwmca)activeslide;
                        }

                        sprdgca = this;
                     }

                     if (sprdgca.getPresentation().getDefaultTextStyle() != null) {
                        cell.spr_uFE3C_.getTextStyle().spr_u2540__u3027_/* $VF was: spr╀〧 */(this.getPresentation().getDefaultTextStyle());
                     } else if (sprwmca != null) {
                        cell.spr_uFE3C_.getTextStyle().spr_u2540__u3027_/* $VF was: spr╀〧 */(sprwmca.getBodyStyle());
                     }

                     i = 1;
                     if (!Double.isNaN(cell.spr_uFE3C_.spr_u203C_)) {
                        cell.setMarginLeft(cell.spr_uFE3C_.getMarginLeft());
                     }

                     if (!Double.isNaN(cell.spr_uFE3C_.spr_u222B_)) {
                        cell.setMarginTop(cell.spr_uFE3C_.getMarginTop());
                     }

                     if (!Double.isNaN(cell.spr_uFE3C_.spr_u2030_)) {
                        cell.setMarginRight(cell.spr_uFE3C_.getMarginRight());
                     }

                     if (!Double.isNaN(cell.spr_uFE3C_.spr_u2328_)) {
                        cell.setMarginBottom(cell.spr_uFE3C_.getMarginBottom());
                     }

                     cell.setTextAnchorType(cell.spr_uFE3C_.getAnchoringType());
                     cell.setVerticalTextType(cell.getVerticalTextType());
                  }

                  int l2 = axxxx + 1;

                  for (Cell cell1 = cell; cell1.spr_u322E__u20DE__u2157_/* $VF was: spr㈮⃞⅗ */().spr_u2533__u3028_/* $VF was: spr┳〨 */(l2) < d4 + d6; l2++) {
                     cell1 = cell;
                  }

                  int i3 = axxx + 1;

                  for (Cell cell2 = cell; cell2.spr_u2155__u2157_/* $VF was: spr⅕⅗ */().spr_u2533__u3028_/* $VF was: spr┳〨 */(i3) < d5 + d7; i3++) {
                     cell2 = cell;
                  }

                  cell.spr_u2031_ = l2 - axxxx;
                  cell.spr_u00AE_ = i3 - axxx;

                  int k3;
                  for (int i6 = k3 = axxx; i6 < i3; i6 = ++k3) {
                     TableRow tablerow = this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(k3);

                     int axxxxxx;
                     for (int j6 = axxxxxx = axxxx; j6 < l2; j6 = axxxxxx) {
                        tablerow.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxxxxx++).spr_u2042_ = cell;
                     }
                  }

                  cell.spr_u2042_ = null;
               }
            }
         }

         if (i == 0) {
            throw new AppException(sprtsq.spr_u2156__u201C_/* $VF was: spr⅖“ */("+\u0013\u0006U\u001cR\n\u0017H\u0013H\u0006\t\u0010\u0004\u0017F"));
         }

         this.setAlternativeText("");
         this.spr_u253E__u253F_/* $VF was: spr┾┿ */(sprpoaa.spr_u2582__u2520_/* $VF was: spr▂┠ */().spr_u2120__u253E_/* $VF was: spr℠┾ */());
         if (sprpoaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */() != null) {
            sprpoaa sprpoaax;
            label242: {
               sprtqaa sprtqaa;
               char[] achar;
               if ((
                        sprtqaa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                           sprpoaa.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(897), sprtqaa.class
                        )
                     )
                     != null
                  && (achar = new sprfkha().spr_u2449__u215C_/* $VF was: spr⑉⅜ */(sprtqaa.spr_u2540_/* $VF was: spr╀ */())) != null
                  && achar.length > 0) {
                  if (achar[achar.length - 1] == 0) {
                     this.setAlternativeText(new String(achar, 0, achar.length - 1));
                     sprpoaax = sprpoaa;
                     break label242;
                  }

                  this.setAlternativeText(new String(achar));
               }

               sprpoaax = sprpoaa;
            }

            label234: {
               sprtqaa sprtqaax;
               char[] achar1;
               if ((
                        sprtqaax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                           sprpoaax.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(896), sprtqaa.class
                        )
                     )
                     != null
                  && (achar1 = new sprfkha().spr_u2449__u215C_/* $VF was: spr⑉⅜ */(sprtqaax.spr_u2540_/* $VF was: spr╀ */())) != null
                  && achar1.length > 0) {
                  if (achar1[achar1.length - 1] == 0) {
                     this.setName(new String(achar1, 0, achar1.length - 1));
                     sprpoaax = sprpoaa;
                     break label234;
                  }

                  this.setName(new String(achar1));
               }

               sprpoaax = sprpoaa;
            }

            sprotaa sprotaa;
            if ((
                  sprotaa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
                     sprpoaax.spr_u215E__u25A4_/* $VF was: spr⅞▤ */().spr_u25A5__u251F_/* $VF was: spr▥┟ */().spr_u2447__u00A9_/* $VF was: spr⑇© */(959), sprotaa.class
                  )
               )
               != null) {
               this.isHidden((sprotaa.spr_u2540_/* $VF was: spr╀ */() & 4294967295L & 2L) != 0L);
            }

            sprlrca sprlrca;
            if (sprpoaa.spr_u25CF__u258A_/* $VF was: spr●▊ */() != null
               && sprpoaa.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u2326__u25A2_/* $VF was: spr⌦▢ */() != null
               && (sprlrca = (sprlrca)sprgoca.spr_u201D_.spr_u2447__u00A9_/* $VF was: spr⑇© */(sprpoaa)) != null) {
               this.spr_u2042_ = PlaceholderEx.spr_u21AE__u2156_/* $VF was: spr↮⅖ */(sprlrca.spr_u203C_, this.getParent(), sprlrca.spr_u2031_, sprlrca.spr_u201D_, sprgoca);
            }
         }

         sprrvaa sprrvaa;
         sprmyaa sprmyaa;
         if ((sprrvaa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprpoaa.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(0), sprrvaa.class)) != null
            && (sprmyaa = (sprmyaa)sprrvaa.spr_u2555__u25A2_/* $VF was: spr╕▢ */(sprcyaa.spr_u203B_)) != null) {
            int[] aint = sprmyaa.spr_u233C__u258A_/* $VF was: spr⌼▊ */();
            int j2 = Math.min(this.spr_u2022_.getCount(), aint.length);

            int k2;
            for (int i7 = k2 = 0; i7 < j2; i7 = k2) {
               TableRow tablerow1 = this.spr_u2022_.get(k2);
               double d12 = aint[k2];
               k2++;
               tablerow1.spr_u2584__u3028_/* $VF was: spr▄〨 */(d12 / 8.0);
            }
         }
      } else {
         throw new AppException(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019>4x.\u007f8:z>z+;=6:t"));
      }
   }

   public sprdgca(ActiveSlide activeslide, sprohz sprohz, sprtyba sprtyba) throws InvocationTargetException, InstantiationException, DocumentReadException, IllegalAccessException {
      super(activeslide, sprohz, sprtyba);
      this.spr_u2022_ = new TableRowCollection();
      this.spr_u00A9_ = new ColumnCollection();
      this.spr_u00A7_ = null;
      this.spr_u2019_ = sprlzia.spr_u2026_;
      this.spr_u2018_ = new sprnoca();
      this.spr_u2026_ = false;
      this.spr_u2021_ = false;
      this.spr_u00AE_ = false;
      this.spr_u233B_ = new FillFormat(this);
      this.spr_u203C_ = new EffectDag(this);
      this.spr_u2444__u2153_/* $VF was: spr⑄⅓ */(sprohz);
   }

   @Override
   public GraphicFrame spr_u2532__u253F_/* $VF was: spr┲┿ */() {
      return super.spr_u2532__u253F_/* $VF was: spr┲┿ */();
   }

   public void spr_u2527__u2153_/* $VF was: spr┧⅓ */() {
      this.spr_u00A9__u2153_/* $VF was: spr©⅓ */(0, this.spr_u2022_.getCount());
   }

   public void spr_u00B6__u2154_/* $VF was: spr¶⅔ */(Double[] adouble, Double[] adouble1) throws DocumentEditException {
      Cell a = this.get(0, 0);
      this.spr_u00A9_.spr_u2031_.clear();
      this.spr_u2022_.spr_u2031_.clear();
      double d0 = 0.0;

      int ax;
      for (int j1 = ax = 0; j1 < adouble.length; j1 = ax) {
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00A9_.spr_u2031_, new TableColumn(this, d0));
         Double d2 = adouble[ax];
         ax++;
         d0 += d2;
      }

      sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u00A9_.spr_u2031_, new TableColumn(this, d0));
      d0 = 0.0;
      ax = 0;

      for (int k = ax; k < adouble1.length; k = ax) {
         sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(this.spr_u2022_.spr_u2031_, new TableRow(this, d0, adouble1[ax]));
         Double d1 = adouble1[ax];
         ax++;
         d0 += d1;
      }

      sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(this.spr_u2022_.spr_u2031_, new TableRow(this, d0, 0.0));
      ax = 0;

      for (int l = ax; l <= adouble.length; l = ++ax) {
         TableColumn tablecolumn = this.spr_u00A9_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(ax);

         int axx;
         for (int i1 = axx = 0; i1 <= adouble1.length; i1 = axx) {
            TableRow tablerow = this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axx);
            Cell axxx = new Cell(tablerow, tablecolumn);
            axxx.spr_u2046__u2158_/* $VF was: spr⁆⅘ */(a);
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(((com.spire.presentation.CellCollection)tablerow).spr_u203C_, axxx);
            axx++;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(tablecolumn.spr_u203C_, axxx);
         }
      }

      this.spr_u2541__u2153_/* $VF was: spr╁⅓ */();
   }

   @Override
   public void spr_u252C__u2026_/* $VF was: spr┬… */(boolean i) {
      sprdgca sprdgca;
      if (i) {
         sprdgca = this;
         this.spr_u2020_ = (byte)(this.spr_u2020_ | 4);
      } else {
         sprdgca = this;
         this.spr_u2020_ = (byte)(this.spr_u2020_ & -5);
      }

      sprdgca.spr_u2541__u2153_/* $VF was: spr╁⅓ */();
   }

   public void spr_u3027__u3028_(Cell cell, Cell cell1) throws DocumentEditException {
      this.mergeCells(cell, cell1, false);
   }

   @Override
   public boolean getLastRow() {
      return (this.spr_u2020_ & 255 & 8) != 0;
   }

   @Override
   public boolean getHorizontalBanding() {
      return (this.spr_u2020_ & 255 & 32) != 0;
   }

   public int spr_u2579__u3027_/* $VF was: spr╹〧 */(double d0) throws DocumentEditException {
      d0 = sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0 * 12700.0) / 12700.0;
      TableColumn a;
      int ax;
      if ((ax = (a = this.spr_u00A9_.get(0)).spr_u2589__u3028_/* $VF was: spr▉〨 */(d0)) < 0) {
         throw new DocumentEditException(sprahe.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00164);33;z0<9):."));
      }

      if (Math.abs(a.spr_u2533__u3028_/* $VF was: spr┳〨 */(ax) - d0) < 3.937007874015748E-5) {
         return ax;
      }

      if (a.spr_u2533__u3028_/* $VF was: spr┳〨 */(ax) > d0) {
         ax--;
      }

      TableRow axx = this.spr_u2022_.get(ax);
      this.spr_u21C7__u3028_/* $VF was: spr⇇〨 */(ax + 1, 0.0);
      TableRow axxx = this.spr_u2022_.get(ax + 1);
      int k = 0;
      axxx.spr_u2584__u3028_/* $VF was: spr▄〨 */(axx.spr_u2019__u3028_/* $VF was: spr’〨 */());
      axxx.spr_u201D_ = d0;

      for (int axxxx = 0; k < axx.getCount(); k = axxxx) {
         Cell cell = axx.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxxx);
         Cell cell1 = null;
         TableRow tablerow2;
         if (cell.spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null) {
            cell1 = cell;
            tablerow2 = axxx;
            cell1.spr_u00AE_++;
         } else {
            if ((cell1 = cell.spr_u252C__u2157_/* $VF was: spr┬⅗ */()).spr_u2155__u2157_/* $VF was: spr⅕⅗ */() == cell.spr_u2155__u2157_/* $VF was: spr⅕⅗ */()) {
               cell1.spr_u00AE_++;
            }

            tablerow2 = axxx;
         }

         tablerow2.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxxx++).spr_u2042_ = cell1;
      }

      this.spr_u2541__u2153_/* $VF was: spr╁⅓ */();
      return ax + 1;
   }

   public void spr_u257F__u3028_/* $VF was: spr╿〨 */(int i, float f) {
      this.spr_u201D_ = (sprsxba[][])null;
      this.spr_u2026_ = false;
      this.spr_u00AE_ = true;
      if (this.spr_u201C_ == null) {
         this.spr_u201C_ = new sprtyo();
      }

      if (!this.spr_u201C_.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(i)) {
         this.spr_u201C_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(i, f);
      } else {
         this.spr_u201C_.spr_u257A__u00AC_/* $VF was: spr╺¬ */(i, f);
      }
   }

   public void spr_u21C7__u3028_/* $VF was: spr⇇〨 */(int i, double d0) {
      TableRow a = new TableRow(this);
      a.spr_u2584__u3028_/* $VF was: spr▄〨 */(d0);
      a.spr_u201D_ = this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i).spr_u201D_;
      this.spr_u2022_.spr_u2031_.add(i, a);
      int ax;
      if (d0 > 0.0) {
         for (int l = ax = i + 1; l < this.spr_u2022_.spr_u2031_.size(); l = ax) {
            TableRow tablerow1 = this.spr_u2022_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(ax);
            ax++;
            tablerow1.spr_u201D_ += d0;
         }
      }

      for (int k = ax = 0; k < this.spr_u00A9_.spr_u2031_.size(); k = ax) {
         TableColumn tablecolumn = this.spr_u00A9_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(ax);
         Cell axx = new Cell(a, tablecolumn);
         tablecolumn.spr_u203C_.add(i, axx);
         ax++;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(((com.spire.presentation.CellCollection)a).spr_u203C_, axx);
      }

      this.spr_u2541__u2153_/* $VF was: spr╁⅓ */();
   }

   public static boolean spr_u2109__u3027_/* $VF was: spr℉〧 */(
      sprodca sprodca,
      sprsxba sprsxba,
      ActiveSlide activeslide,
      spraeca spraeca,
      Theme theme,
      GraphicFrame graphicframe,
      sprybba[] asprybba,
      sprsxba[] asprsxba,
      sprmgba[] asprmgba,
      sprmgba[] asprmgba1,
      sprmgba[] asprmgba2,
      sprmgba[] asprmgba3,
      sprmgba[] asprmgba4,
      sprmgba[] asprmgba5,
      sprmgba[] asprmgba6,
      sprmgba[] asprmgba7
   ) throws Exception {
      int i = 0;
      if (sprodca == null) {
         return i != 0;
      }

      sprodca sprodcax;
      if (sprodca.spr_u2019_.spr_u2020_ == sprjxba.spr_u2018_) {
         sprodcax = sprodca;
         asprybba[0] = null;
      } else {
         boolean flag9 = false;
         sprfcba sprfcbaxxx = new sprfcba(graphicframe, null, null, activeslide, spraeca);
         sprefa[] asprefa = new sprefa[1];
         boolean flag10 = true;
         asprefa[0] = sprodca.spr_u2019_.spr_u2539__u3027_/* $VF was: spr┹〧 */(activeslide, theme);
         asprybba[0] = new sprybba(sprfcbaxxx, asprefa);
         i = 1;
         sprodcax = sprodca;
      }

      if (sprodcax.spr_u2020_.spr_u2026_ == sprcyba.spr_u203C_) {
         sprodcax = sprodca;
         asprmgba[0] = null;
      } else {
         sprfcba sprfcbaxxxxx = new sprfcba(graphicframe, null, null, activeslide, spraeca);
         sprvba[] asprvba = new sprvba[1];
         boolean flag1 = true;
         asprvba[0] = sprodca.spr_u2020_.spr_u253F__u3028_/* $VF was: spr┿〨 */(activeslide, theme);
         asprmgba[0] = new sprmgba(sprfcbaxxxxx, asprvba);
         i = 1;
         sprodcax = sprodca;
      }

      if (sprodcax.spr_u201C_.spr_u2026_ == sprcyba.spr_u203C_) {
         sprodcax = sprodca;
         asprmgba1[0] = null;
      } else {
         sprfcba sprfcbaxxxxxxx = new sprfcba(graphicframe, null, null, activeslide, spraeca);
         sprvba[] asprvba1 = new sprvba[1];
         boolean flag2 = true;
         asprvba1[0] = sprodca.spr_u201C_.spr_u253F__u3028_/* $VF was: spr┿〨 */(activeslide, theme);
         asprmgba1[0] = new sprmgba(sprfcbaxxxxxxx, asprvba1);
         i = 1;
         sprodcax = sprodca;
      }

      if (sprodcax.spr_u2026_.spr_u2026_ == sprcyba.spr_u203C_) {
         sprodcax = sprodca;
         asprmgba2[0] = null;
      } else {
         sprfcba sprfcba = new sprfcba(graphicframe, null, null, activeslide, spraeca);
         sprvba[] asprvba2 = new sprvba[1];
         boolean flag3 = true;
         asprvba2[0] = sprodca.spr_u2026_.spr_u253F__u3028_/* $VF was: spr┿〨 */(activeslide, theme);
         asprmgba2[0] = new sprmgba(sprfcba, asprvba2);
         i = 1;
         sprodcax = sprodca;
      }

      if (sprodcax.spr_u00AE_.spr_u2026_ == sprcyba.spr_u203C_) {
         sprodcax = sprodca;
         asprmgba3[0] = null;
      } else {
         sprfcba sprfcbaxx = new sprfcba(graphicframe, null, null, activeslide, spraeca);
         sprvba[] asprvba3 = new sprvba[1];
         boolean flag4 = true;
         asprvba3[0] = sprodca.spr_u00AE_.spr_u253F__u3028_/* $VF was: spr┿〨 */(activeslide, theme);
         asprmgba3[0] = new sprmgba(sprfcbaxx, asprvba3);
         i = 1;
         sprodcax = sprodca;
      }

      if (sprodcax.spr_u2031_.spr_u2026_ == sprcyba.spr_u203C_) {
         sprodcax = sprodca;
         asprmgba4[0] = null;
      } else {
         sprfcba sprfcbaxxxx = new sprfcba(graphicframe, null, null, activeslide, spraeca);
         sprvba[] asprvba4 = new sprvba[1];
         boolean flag5 = true;
         asprvba4[0] = sprodca.spr_u2031_.spr_u253F__u3028_/* $VF was: spr┿〨 */(activeslide, theme);
         asprmgba4[0] = new sprmgba(sprfcbaxxxx, asprvba4);
         i = 1;
         sprodcax = sprodca;
      }

      if (sprodcax.spr_u201D_.spr_u2026_ == sprcyba.spr_u203C_) {
         sprodcax = sprodca;
         asprmgba5[0] = null;
      } else {
         sprfcba sprfcbaxxxxxx = new sprfcba(graphicframe, null, null, activeslide, spraeca);
         sprvba[] asprvba5 = new sprvba[1];
         boolean flag6 = true;
         asprvba5[0] = sprodca.spr_u201D_.spr_u253F__u3028_/* $VF was: spr┿〨 */(activeslide, theme);
         asprmgba5[0] = new sprmgba(sprfcbaxxxxxx, asprvba5);
         i = 1;
         sprodcax = sprodca;
      }

      if (sprodcax.spr_u2018_.spr_u2026_ == sprcyba.spr_u203C_) {
         sprodcax = sprodca;
         asprmgba6[0] = null;
      } else {
         sprfcba sprfcbaxxxxxxxx = new sprfcba(graphicframe, null, null, activeslide, spraeca);
         sprvba[] asprvba6 = new sprvba[1];
         boolean flag7 = true;
         asprvba6[0] = sprodca.spr_u2018_.spr_u253F__u3028_/* $VF was: spr┿〨 */(activeslide, theme);
         asprmgba6[0] = new sprmgba(sprfcbaxxxxxxxx, asprvba6);
         i = 1;
         sprodcax = sprodca;
      }

      sprsxba sprsxbax;
      if (sprodcax.spr_u00A9_.spr_u2026_ == sprcyba.spr_u203C_) {
         sprsxbax = sprsxba;
         asprmgba7[0] = null;
      } else {
         sprfcba sprfcbax = new sprfcba(graphicframe, null, null, activeslide, spraeca);
         sprvba[] asprvba7 = new sprvba[1];
         boolean flag8 = true;
         asprvba7[0] = sprodca.spr_u00A9_.spr_u253F__u3028_/* $VF was: spr┿〨 */(activeslide, theme);
         asprmgba7[0] = new sprmgba(sprfcbax, asprvba7);
         i = 1;
         sprsxbax = sprsxba;
      }

      if (sprsxbax.spr_u2019_ != sprxeca.spr_u203C_) {
         asprsxba[0] = sprsxba;
         boolean flag = true;
         return true;
      } else {
         asprsxba[0] = null;
         return i != 0;
      }
   }

   @Override
   public boolean getFirstRow() {
      return (this.spr_u2020_ & 255 & 2) != 0;
   }

   @Override
   public TableStylePreset getStylePreset() {
      if (sprlzia.spr_u215C__u2327__uFEFF__u2014_/* $VF was: spr⅜⌧﻿— */(this.spr_u2019_, sprlzia.spr_u2026_)) {
         return this.spr_u00A7_ == null ? TableStylePreset.NONE : TableStylePreset.CUSTOM;
      } else {
         return sprmzba.spr_u2595__u3027_/* $VF was: spr▕〧 */(this.spr_u2019_);
      }
   }

   @Override
   public void mergeCells(Cell cell, Cell cell1, boolean i) throws DocumentEditException {
      if (cell != cell1) {
         int a = Math.min(cell.getFirstColumnIndex(), cell1.getFirstColumnIndex());
         int ax = Math.min(cell.getFirstRowIndex(), cell1.getFirstRowIndex());
         int axx = Math.max(cell.spr_u2327__u2158_/* $VF was: spr⌧⅘ */().getFirstColumnIndex(), cell1.spr_u2327__u2158_/* $VF was: spr⌧⅘ */().getFirstColumnIndex());
         int i1 = Math.max(cell.spr_u253C__u2157_/* $VF was: spr┼⅗ */().getFirstRowIndex(), cell1.spr_u253C__u2157_/* $VF was: spr┼⅗ */().getFirstRowIndex());
         int axxx;
         int k3 = axxx = a;

         while (k3 < axx) {
            Cell axxxx;
            TableColumn axxxxx;
            int axxxxxx;
            TableColumn tablecolumn1;
            if ((axxxxxx = (axxxx = (axxxxx = this.spr_u00A9_.get(axxx)).get(ax)).getFirstRowIndex()) < ax) {
               if (!i) {
                  throw new DocumentEditException("Can not break merged cells");
               }

               tablecolumn1 = axxxxx;
               axxxx.spr_u257F__u2157_/* $VF was: spr╿⅗ */(ax - axxxxxx);
            } else {
               tablecolumn1 = axxxxx;
            }

            int axxxxxxx;
            if ((axxxxxxx = (axxxx = tablecolumn1.get(i1 - 1)).getFirstRowIndex()) + axxxx.getRowSpan() > i1) {
               if (!i) {
                  throw new DocumentEditException("Can not break merged cells");
               }

               k3 = axxx;
               axxxx.spr_u257F__u2157_/* $VF was: spr╿⅗ */(i1 - axxxxxxx);
            } else {
               k3 = axxx;
            }

            k3 = axxx = k3 + axxxx.getColSpan();
         }

         k3 = axxx = ax;

         while (k3 < i1) {
            Cell cell3;
            TableRow tablerow;
            int i2;
            TableRow tablerow2;
            if ((i2 = (cell3 = (tablerow = this.spr_u2022_.get(axxx)).get(a)).getFirstColumnIndex()) < a) {
               if (!i) {
                  throw new DocumentEditException("Can not break merged cells");
               }

               tablerow2 = tablerow;
               cell3.spr_u2247__u2158_/* $VF was: spr≇⅘ */(a - i2);
            } else {
               tablerow2 = tablerow;
            }

            int k2;
            if ((k2 = (cell3 = tablerow2.get(axx - 1)).getFirstColumnIndex()) + cell3.getColSpan() > axx) {
               if (!i) {
                  throw new DocumentEditException("Can not break merged cells");
               }

               k3 = axxx;
               cell3.spr_u2247__u2158_/* $VF was: spr≇⅘ */(i1 - k2);
            } else {
               k3 = axxx;
            }

            k3 = axxx = k3 + cell3.getRowSpan();
         }

         Cell cell4 = this.spr_u2327__u3180_/* $VF was: spr⌧ㆀ */(a, ax);

         for (int l2 = axxx = a + 1; l2 < axx; l2 = axxx) {
            this.spr_u25A1__u2153_/* $VF was: spr□⅓ */(this.spr_u2022_.get(ax).spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(axxx++), cell4);
         }

         for (int i3 = axxx = ax + 1; i3 < i1; i3 = ++axxx) {
            TableRow tablerow1 = this.spr_u2022_.get(axxx);

            int j2;
            for (int j3 = j2 = a; j3 < axx; j3 = j2) {
               this.spr_u25A1__u2153_/* $VF was: spr□⅓ */(tablerow1.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(j2++), cell4);
            }
         }

         cell4.spr_u2042_ = null;
         cell4.spr_u2031_ = axx - a;
         cell4.spr_u00AE_ = i1 - ax;
         this.spr_u2543__u2153_/* $VF was: spr╃⅓ */(a, axx);
         this.spr_u00A9__u2153_/* $VF was: spr©⅓ */(ax, i1);
         this.spr_u2541__u2153_/* $VF was: spr╁⅓ */();
      }
   }

   @Override
   public String spr_u2242__u253F_/* $VF was: spr≂┿ */() {
      StringBuilder stringbuilder = new StringBuilder();

      int a;
      for (int l = a = 0; l < this.spr_u2022_.getCount(); l = ++a) {
         TableRow tablerow = this.spr_u2022_.get(a);

         int ax;
         for (int k = ax = 0; k < ((CellCollection)tablerow).spr_u203C_.size(); k = ax) {
            Cell cell = (Cell)((CellCollection)tablerow).spr_u203C_.get(ax);
            ax++;
            stringbuilder.append(cell.spr_u2242__u253F_/* $VF was: spr≂┿ */());
         }
      }

      return stringbuilder.toString();
   }

   private void spr_u215B__u3028_(int rowIndex, int columnIndex, sprybba[][] cellFills, sprsxba[][] cellTextStyles, sprmgba[][][] borders, sprodca cellStyle, sprsxba cellTextStyle, ActiveSlide slide, spraeca rc, Theme theme, GraphicFrame frame) {
      sprybba[] fillResult = new sprybba[1];
      sprsxba[] textResult = new sprsxba[1];
      sprmgba[] leftResult = new sprmgba[1];
      sprmgba[] topResult = new sprmgba[1];
      sprmgba[] rightResult = new sprmgba[1];
      sprmgba[] bottomResult = new sprmgba[1];
      sprmgba[] extraResult1 = new sprmgba[1];
      sprmgba[] extraResult2 = new sprmgba[1];
      sprmgba[] diagonalResult1 = new sprmgba[1];
      sprmgba[] diagonalResult2 = new sprmgba[1];

      boolean fallback;
      try {
         fallback = !spr_u2109__u3027_(cellStyle, cellTextStyle, slide, rc, theme, frame,
            fillResult, textResult, leftResult, topResult, rightResult, bottomResult,
            extraResult1, extraResult2, diagonalResult1, diagonalResult2);
      } catch (Exception exception) {
         exception.printStackTrace();
         return;
      }

      if (!fallback) {
         return;
      }

      sprybba fill = fillResult[0];
      sprsxba textStyle = textResult[0];
      sprmgba left = leftResult[0];
      sprmgba top = topResult[0];
      sprmgba right = rightResult[0];
      sprmgba bottom = bottomResult[0];
      sprmgba diagonal1 = diagonalResult1[0];
      sprmgba diagonal2 = diagonalResult2[0];
      Cell cell = this.get(columnIndex, rowIndex);
      columnIndex = cell.getFirstColumnIndex();
      rowIndex = cell.getFirstRowIndex();

      for (int offset = 0; offset < cell.getColSpan(); offset++) {
         if (top != null) {
            borders[rowIndex][columnIndex + offset][sprogca.spr_u00B6_.spr_u2540_()] = top;
         }
         if (bottom != null) {
            borders[rowIndex + cell.getRowSpan()][columnIndex + offset][sprogca.spr_u00B6_.spr_u2540_()] = bottom;
         }
      }

      for (int offset = 0; offset < cell.getRowSpan(); offset++) {
         if (left != null) {
            borders[rowIndex + offset][columnIndex][sprogca.spr_u2020_.spr_u2540_()] = left;
         }
         if (right != null) {
            borders[rowIndex + offset][columnIndex + cell.getColSpan()][sprogca.spr_u2020_.spr_u2540_()] = right;
         }
      }

      if (fill != null) {
         cellFills[rowIndex][columnIndex] = fill;
      }
      if (textStyle != null) {
         cellTextStyles[rowIndex][columnIndex] = textStyle;
      }
      if (diagonal1 != null) {
         borders[rowIndex][columnIndex][sprogca.spr_u201C_.spr_u2540_()] = diagonal1;
      }
      if (diagonal2 != null) {
         borders[rowIndex][columnIndex][sprogca.spr_u2018_.spr_u2540_()] = diagonal2;
      }
   }

   private void spr_u25A1__u2153_(Cell cell1, Cell cell2) throws DocumentEditException {
      cell2.getTextFrame().getParagraphs().append(cell1.getTextFrame().getParagraphs());
      ((sprxbca)spresca.spr_u2527__u2158_(cell1.getTextFrame(), sprxbca.class)).spr_u2523__u3180_("");
      cell1.spr_u2042_ = cell2;
      this.spr_u2541__u2153_();
   }

   private void spr_u00A9__u2153_(int rowStartIndex, int rowEndIndex) {
      for (int rowIndex = rowStartIndex; rowIndex < rowEndIndex; rowIndex++) {
         TableRow row = this.spr_u2022_.get(rowIndex);
         boolean allCellsMerged = true;
         for (int cellIndex = 0; cellIndex < row.getCount(); cellIndex++) {
            if (row.spr_u322C__u20DD__u3004_(cellIndex).spr_u252C__u2157_() == null) {
               allCellsMerged = false;
               break;
            }
         }
         if (allCellsMerged) {
            rowEndIndex--;
            this.spr_u233E__u2154_(rowIndex);
            rowIndex--;
         }
      }
      this.spr_u2541__u2153_();
   }

   private void spr_u257C__u2153_(int columnIndex, double widthDelta) {
      TableColumn column = new TableColumn(this);
      column.spr_u201D_ = this.spr_u00A9_.get(columnIndex).spr_u201D_;
      this.spr_u00A9_.spr_u2031_.add(columnIndex, column);
      if (widthDelta > 0.0) {
         for (int i = columnIndex + 1; i < this.spr_u00A9_.spr_u2031_.size(); i++) {
            ((TableColumn)this.spr_u00A9_.spr_u2031_.get(i)).spr_u201D_ += widthDelta;
         }
      }
      for (int rowIndex = 0; rowIndex < this.spr_u2022_.spr_u2031_.size(); rowIndex++) {
         TableRow row = this.spr_u2022_.get(rowIndex);
         Cell cell = new Cell(row, column);
         ((CellCollection)row).spr_u203C_.add(columnIndex, cell);
         column.spr_u203C_.add(cell);
      }
      this.spr_u2541__u2153_();
   }

   private void spr_u258B__u2153_(int rowCount, int columnCount) {
      for (int rowIndex = 0; rowIndex < rowCount; rowIndex++) {
         for (int columnIndex = 0; columnIndex < columnCount; columnIndex++) {
            TableRow row = this.spr_u2022_.get(rowIndex);
            TableColumn column = this.spr_u00A9_.get(columnIndex);
            Cell cell = new Cell(row, column);
            sprovja.spr_u2122__u2446__uFEFF__u2014_(((CellCollection)row).spr_u203C_, cell);
            sprovja.spr_u2122__u2446__uFEFF__u2014_(column.spr_u203C_, cell);
         }
      }
   }

   private void spr_u233E__u2154_(int arg0) {
      com.spire.presentation.collections.ColumnCollection recoveredValue0 = ((com.spire.presentation.packages.sprdgca)(this)).spr_u00A9_;
      com.spire.presentation.packages.sprwvn recoveredValue1 = ((com.spire.presentation.collections.ColumnList)(recoveredValue0)).spr_u2031_;
      java.util.Iterator recoveredValue2 = ((java.lang.Iterable)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      java.util.Iterator recoveredValue4 = (java.util.Iterator)(recoveredValue2);
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue4)).hasNext();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            com.spire.presentation.collections.TableRowCollection recoveredValue7 = ((com.spire.presentation.packages.sprdgca)(this)).spr_u2022_;
            java.util.ArrayList recoveredValue8 = ((com.spire.presentation.collections.RowList)(recoveredValue7)).spr_u2031_;
            java.lang.Object recoveredValue9 = ((java.util.ArrayList)(recoveredValue8)).remove((int)(arg0));
            ((com.spire.presentation.packages.sprdgca)(this)).spr_u2541__u2153_();
            return;
         } else {
            java.lang.Object recoveredValue10 = ((java.util.Iterator)(recoveredValue3)).next();
            com.spire.presentation.TableColumn recoveredValue11 = (com.spire.presentation.TableColumn)((java.lang.Object)(recoveredValue10));
            com.spire.presentation.TableColumn recoveredValue12 = recoveredValue11;
            com.spire.presentation.Cell recoveredValue13 = ((com.spire.presentation.TableColumn)(recoveredValue11)).spr_u322C__u20DD__u3004_((int)(arg0));
            com.spire.presentation.Cell recoveredValue14 = recoveredValue13;
            com.spire.presentation.Cell recoveredValue15 = ((com.spire.presentation.Cell)(recoveredValue13)).spr_u252C__u2157_();
            if (recoveredValue15 == null) {
               int recoveredValue16 = ((com.spire.presentation.Cell)(recoveredValue14)).getRowSpan();
               if (recoveredValue16 <= 1) {
                  com.spire.presentation.packages.sprwvn recoveredValue17 = ((com.spire.presentation.CellCollection)(recoveredValue12)).spr_u203C_;
                  java.lang.Object recoveredValue18 = ((com.spire.presentation.packages.sprwvn)(recoveredValue17)).remove((int)(arg0));
                  java.util.Iterator recoveredValue19 = (java.util.Iterator)(recoveredValue3);
                  recoveredValue4 = recoveredValue19;
                  continue looprecoveredValue5;
               } else {
                  ((com.spire.presentation.Cell)(recoveredValue14)).spr_u257F__u2157_((int)(1));
                  com.spire.presentation.packages.sprwvn recoveredValue20 = ((com.spire.presentation.CellCollection)(recoveredValue12)).spr_u203C_;
                  java.lang.Object recoveredValue21 = ((com.spire.presentation.packages.sprwvn)(recoveredValue20)).remove((int)(arg0));
                  java.util.Iterator recoveredValue22 = (java.util.Iterator)(recoveredValue3);
                  recoveredValue4 = recoveredValue22;
                  continue looprecoveredValue5;
               }
            } else {
               com.spire.presentation.Cell recoveredValue23 = ((com.spire.presentation.Cell)(recoveredValue14)).spr_u252C__u2157_();
               com.spire.presentation.TableColumn recoveredValue24 = ((com.spire.presentation.Cell)(recoveredValue23)).spr_u2155__u2157_();
               if (((java.lang.Object)(recoveredValue24)) != ((java.lang.Object)(recoveredValue12))) {
                  int recoveredValue25 = ((com.spire.presentation.Cell)(recoveredValue14)).getRowSpan();
                  if (recoveredValue25 <= 1) {
                     com.spire.presentation.packages.sprwvn recoveredValue26 = ((com.spire.presentation.CellCollection)(recoveredValue12)).spr_u203C_;
                     java.lang.Object recoveredValue27 = ((com.spire.presentation.packages.sprwvn)(recoveredValue26)).remove((int)(arg0));
                     java.util.Iterator recoveredValue28 = (java.util.Iterator)(recoveredValue3);
                     recoveredValue4 = recoveredValue28;
                     continue looprecoveredValue5;
                  } else {
                     ((com.spire.presentation.Cell)(recoveredValue14)).spr_u257F__u2157_((int)(1));
                     com.spire.presentation.packages.sprwvn recoveredValue29 = ((com.spire.presentation.CellCollection)(recoveredValue12)).spr_u203C_;
                     java.lang.Object recoveredValue30 = ((com.spire.presentation.packages.sprwvn)(recoveredValue29)).remove((int)(arg0));
                     java.util.Iterator recoveredValue31 = (java.util.Iterator)(recoveredValue3);
                     recoveredValue4 = recoveredValue31;
                     continue looprecoveredValue5;
                  }
               } else {
                  com.spire.presentation.Cell recoveredValue32 = ((com.spire.presentation.Cell)(recoveredValue14)).spr_u252C__u2157_();
                  int recoveredValue33 = ((com.spire.presentation.Cell)(recoveredValue32)).spr_u00AE_;
                  int recoveredValue34 = (recoveredValue33 - 1);
                  ((com.spire.presentation.Cell)(recoveredValue32)).spr_u00AE_ = recoveredValue34;
                  int recoveredValue35 = ((com.spire.presentation.Cell)(recoveredValue14)).getRowSpan();
                  if (recoveredValue35 <= 1) {
                     com.spire.presentation.packages.sprwvn recoveredValue36 = ((com.spire.presentation.CellCollection)(recoveredValue12)).spr_u203C_;
                     java.lang.Object recoveredValue37 = ((com.spire.presentation.packages.sprwvn)(recoveredValue36)).remove((int)(arg0));
                     java.util.Iterator recoveredValue38 = (java.util.Iterator)(recoveredValue3);
                     recoveredValue4 = recoveredValue38;
                     continue looprecoveredValue5;
                  } else {
                     ((com.spire.presentation.Cell)(recoveredValue14)).spr_u257F__u2157_((int)(1));
                     com.spire.presentation.packages.sprwvn recoveredValue39 = ((com.spire.presentation.CellCollection)(recoveredValue12)).spr_u203C_;
                     java.lang.Object recoveredValue40 = ((com.spire.presentation.packages.sprwvn)(recoveredValue39)).remove((int)(arg0));
                     java.util.Iterator recoveredValue41 = (java.util.Iterator)(recoveredValue3);
                     recoveredValue4 = recoveredValue41;
                     continue looprecoveredValue5;
                  }
               }
            }
         }
      }
   }

   private void spr_u25A2__u2153_(int startRow, int endRow, sprybba[][] cellFills, sprsxba[][] cellTextStyles, sprmgba[][][] borders, sprybba fp, sprsxba textStyle, sprmgba left, sprmgba top, sprmgba right, sprmgba bottom, sprmgba insideH, sprmgba insideV, sprmgba tl2rb, sprmgba tr2lb) {
      int columnCount = this.getColumnsList().getCount();
      int rowParity = startRow & 1;
      TableRow previousRow = null;

      for (int rowIndex = startRow; rowIndex < endRow; rowIndex += 2) {
         TableRow row = this.spr_u2022_.get(rowIndex);
         for (int columnIndex = 0; columnIndex < columnCount; ) {
            Cell cell = row.get(columnIndex);
            Cell mergedParent = cell.spr_u252C__u2157_();
            if (mergedParent != null || rowIndex + cell.getRowSpan() > endRow) {
               columnIndex += mergedParent == null ? cell.getColSpan() : mergedParent.getColSpan();
               continue;
            }

            int rowSpan = cell.getRowSpan();
            int columnSpan = cell.getColSpan();
            for (int offset = 0; offset < columnSpan; offset++) {
               if (previousRow == null || (previousRow.get(columnIndex + offset).getRowSpan() & 1) == 1) {
                  if (top != null) {
                     borders[rowIndex][columnIndex + offset][sprogca.spr_u00B6_.spr_u2540_()] = top;
                  }
               } else if (insideH != null) {
                  borders[rowIndex][columnIndex + offset][sprogca.spr_u00B6_.spr_u2540_()] = insideH;
               }

               if (bottom != null && (rowSpan & 1) == 1) {
                  borders[rowIndex + rowSpan][columnIndex + offset][sprogca.spr_u00B6_.spr_u2540_()] = bottom;
               }
            }

            TableColumn previousColumn = columnIndex > 0 ? this.spr_u00A9_.get(columnIndex - 1) : null;
            TableColumn nextColumn = columnIndex + columnSpan < columnCount ? this.spr_u00A9_.get(columnIndex + columnSpan) : null;
            for (int offset = 0; offset < rowSpan; offset++) {
               if (previousColumn == null || (previousColumn.get(rowIndex + offset).getFirstRowIndex() & 1) != rowParity) {
                  if (left != null) {
                     borders[rowIndex + offset][columnIndex][sprogca.spr_u2020_.spr_u2540_()] = left;
                  }
               } else if (insideV != null) {
                  borders[rowIndex + offset][columnIndex][sprogca.spr_u2020_.spr_u2540_()] = insideV;
               }

               if (right != null && (nextColumn == null || (nextColumn.get(rowIndex + offset).getFirstRowIndex() & 1) != rowParity)) {
                  borders[rowIndex + offset][columnIndex + columnSpan][sprogca.spr_u2020_.spr_u2540_()] = right;
               }
            }

            if (fp != null) {
               cellFills[rowIndex][columnIndex] = fp;
            }
            if (textStyle != null) {
               cellTextStyles[rowIndex][columnIndex] = textStyle;
            }
            if (tl2rb != null) {
               borders[rowIndex][columnIndex][sprogca.spr_u201C_.spr_u2540_()] = tl2rb;
            }
            if (tr2lb != null) {
               borders[rowIndex][columnIndex][sprogca.spr_u2018_.spr_u2540_()] = tr2lb;
            }
            columnIndex += columnSpan;
         }
         previousRow = row;
      }
   }

   private void spr_u322E__u20DE__u2153_(int startColumn, int endColumn, sprybba[][] cellFills, sprsxba[][] cellTextStyles, sprmgba[][][] borders, sprybba fp, sprsxba textStyle, sprmgba left, sprmgba top, sprmgba right, sprmgba bottom, sprmgba insideH, sprmgba insideV, sprmgba tl2rb, sprmgba tr2lb) {
      int rowCount = this.getTableRows().getCount();
      int columnCount = this.getColumnsList().getCount();
      int columnParity = startColumn & 1;
      TableColumn previousColumn = null;
      for (int columnIndex = startColumn; columnIndex < endColumn; columnIndex += 2) {
         TableColumn column = this.spr_u00A9_.get(columnIndex);
         for (int rowIndex = 0; rowIndex < rowCount;) {
            Cell cell = column.get(rowIndex);
            Cell mergedParent = cell.spr_u252C__u2157_();
            if (mergedParent != null || columnIndex + cell.getColSpan() > endColumn) {
               rowIndex += mergedParent == null ? cell.getRowSpan() : mergedParent.getRowSpan();
               continue;
            }
            int colSpan = cell.getColSpan();
            int rowSpan = cell.getRowSpan();
            for (int rowOffset = 0; rowOffset < rowSpan; rowOffset++) {
               if (previousColumn != null && ((previousColumn.get(rowIndex + rowOffset).getColSpan() & 1) != 1)) {
                  if (insideV != null) borders[rowIndex + rowOffset][columnIndex][sprogca.spr_u2020_.spr_u2540_()] = insideV;
               } else if (left != null) {
                  borders[rowIndex + rowOffset][columnIndex][sprogca.spr_u2020_.spr_u2540_()] = left;
               }
               if (right != null && (colSpan & 1) == 1) {
                  borders[rowIndex + rowOffset][columnIndex + colSpan][sprogca.spr_u2020_.spr_u2540_()] = right;
               }
            }
            TableRow previousRow = rowIndex > 0 ? this.spr_u2022_.get(rowIndex - 1) : null;
            TableRow nextRow = rowIndex + rowSpan < rowCount ? this.spr_u2022_.get(rowIndex + rowSpan) : null;
            for (int columnOffset = 0; columnOffset < colSpan; columnOffset++) {
               if (previousRow != null && ((previousRow.get(columnIndex + columnOffset).getFirstColumnIndex() & 1) == columnParity)) {
                  if (insideH != null) borders[rowIndex][columnIndex + columnOffset][sprogca.spr_u00B6_.spr_u2540_()] = insideH;
               } else if (top != null) {
                  borders[rowIndex][columnIndex + columnOffset][sprogca.spr_u00B6_.spr_u2540_()] = top;
               }
               if (bottom != null && (nextRow == null || (nextRow.get(columnIndex + columnOffset).getFirstColumnIndex() & 1) != columnParity)) {
                  borders[rowIndex + rowSpan][columnIndex + columnOffset][sprogca.spr_u00B6_.spr_u2540_()] = bottom;
               }
            }
            if (fp != null) cellFills[rowIndex][columnIndex] = fp;
            if (textStyle != null) cellTextStyles[rowIndex][columnIndex] = textStyle;
            if (tl2rb != null) borders[rowIndex][columnIndex][sprogca.spr_u201C_.spr_u2540_()] = tl2rb;
            if (tr2lb != null) borders[rowIndex][columnIndex][sprogca.spr_u2018_.spr_u2540_()] = tr2lb;
            rowIndex += rowSpan;
         }
         previousColumn = column;
      }
   }

   private void spr_u2543__u2153_(int columnStartIndex, int columnEndIndex) throws DocumentEditException {
      for (int columnIndex = columnStartIndex; columnIndex < columnEndIndex; columnIndex++) {
         TableColumn column = this.spr_u00A9_.get(columnIndex);
         boolean allCellsMerged = true;
         for (int rowIndex = 0; rowIndex < column.getCount(); rowIndex++) {
            if (column.spr_u322C__u20DD__u3004_(rowIndex).spr_u252C__u2157_() == null) {
               allCellsMerged = false;
               break;
            }
         }
         if (allCellsMerged) {
            columnEndIndex--;
            this.spr_u00B6__u2153_(columnIndex);
            columnIndex--;
         }
      }
      this.spr_u2541__u2153_();
   }

   private void spr_u00B6__u2153_(int columnIndex) throws DocumentEditException {
      for (Object rowObject : this.spr_u2022_.spr_u2031_) {
         TableRow row = (TableRow)rowObject;
         Cell cell = row.spr_u322C__u20DD__u3004_(columnIndex);
         Cell mergedCell = cell.spr_u252C__u2157_();
         if (mergedCell != null && mergedCell.spr_u2155__u2157_() == this.spr_u00A9_.get(columnIndex)) {
            mergedCell.spr_u00AE_--;
         }
         if (cell.getRowSpan() > 1) {
            cell.spr_u257F__u2157_(1);
         }
         ((CellCollection)row).spr_u203C_.remove(columnIndex);
      }
      this.spr_u00A9_.spr_u2031_.remove(columnIndex);
      this.spr_u2541__u2153_();
   }


    private static com.spire.presentation.packages.sprqgp spr_u2593__u2153_(com.spire.presentation.drawing.GraphicFrame arg0, com.spire.presentation.packages.sprgeja arg1, float arg2, float arg3, float arg4, float arg5, com.spire.presentation.VerticalTextType arg6, float arg7, com.spire.presentation.packages.sprqgp arg8) {
      float recoveredValue0 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getRotation();
      float recoveredValue1 = recoveredValue0;
      boolean recoveredValue2 = java.lang.Float.isNaN((float)(recoveredValue0));
      float recoveredValue7;
      joinrecoveredValue3: {
if ((recoveredValue2 ? 1 : 0) == 0) {
         recoveredValue7 = (float)(recoveredValue1);
         break joinrecoveredValue3;
      } else {
         float recoveredValue5 = 0.0F;
         recoveredValue7 = (float)(recoveredValue5);
         break joinrecoveredValue3;
      }
      }
      boolean recoveredValue8 = java.lang.Float.isNaN((float)(arg7));
      float recoveredValue14;
      joinrecoveredValue9: {
if ((recoveredValue8 ? 1 : 0) != 0) {
         recoveredValue14 = (float)(recoveredValue7);
         break joinrecoveredValue9;
      } else {
         float recoveredValue11 = (recoveredValue7 + arg7);
         float recoveredValue12 = recoveredValue11;
         recoveredValue14 = (float)(recoveredValue12);
         break joinrecoveredValue9;
      }
      }
      boolean recoveredValue15 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).isFlipX();
      joinrecoveredValue16: {
if ((recoveredValue15 ? 1 : 0) != 0) {
         boolean recoveredValue17 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).isFlipX();
         float recoveredValue27;
         joinrecoveredValue18: {
   if ((recoveredValue17 ? 1 : 0) == 0) {
            recoveredValue27 = (float)(0.0F);
            break joinrecoveredValue18;
         } else {
            float recoveredValue20 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterX();
            float recoveredValue21 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2546__uFEFF__u2014_();
            float recoveredValue22 = (recoveredValue20 - recoveredValue21);
            float recoveredValue23 = (recoveredValue22 * 2.0F);
            float recoveredValue24 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u222B__u00AC_();
            float recoveredValue25 = (recoveredValue23 - recoveredValue24);
            recoveredValue27 = (float)(recoveredValue25);
            break joinrecoveredValue18;
         }
         }
         boolean recoveredValue28 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).isFlipY();
         float recoveredValue38;
         joinrecoveredValue29: {
   if ((recoveredValue28 ? 1 : 0) == 0) {
            recoveredValue38 = (float)(0.0F);
            break joinrecoveredValue29;
         } else {
            float recoveredValue31 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterY();
            float recoveredValue32 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u3181_();
            float recoveredValue33 = (recoveredValue31 - recoveredValue32);
            float recoveredValue34 = (recoveredValue33 * 2.0F);
            float recoveredValue35 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2525__uFEFF__u2014_();
            float recoveredValue36 = (recoveredValue34 - recoveredValue35);
            recoveredValue38 = (float)(recoveredValue36);
            break joinrecoveredValue29;
         }
         }
         ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2530__u201C__uFEFF__u2014_((float)(recoveredValue27), (float)(recoveredValue38));
         
         break joinrecoveredValue16;
      } else {
         boolean recoveredValue40 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).isFlipY();
         if ((recoveredValue40 ? 1 : 0) == 0) {
            
            break joinrecoveredValue16;
         } else {
            boolean recoveredValue42 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).isFlipX();
            float recoveredValue52;
            joinrecoveredValue43: {
      if ((recoveredValue42 ? 1 : 0) == 0) {
               recoveredValue52 = (float)(0.0F);
               break joinrecoveredValue43;
            } else {
               float recoveredValue45 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterX();
               float recoveredValue46 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2546__uFEFF__u2014_();
               float recoveredValue47 = (recoveredValue45 - recoveredValue46);
               float recoveredValue48 = (recoveredValue47 * 2.0F);
               float recoveredValue49 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u222B__u00AC_();
               float recoveredValue50 = (recoveredValue48 - recoveredValue49);
               recoveredValue52 = (float)(recoveredValue50);
               break joinrecoveredValue43;
            }
            }
            boolean recoveredValue53 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).isFlipY();
            float recoveredValue63;
            joinrecoveredValue54: {
      if ((recoveredValue53 ? 1 : 0) == 0) {
               recoveredValue63 = (float)(0.0F);
               break joinrecoveredValue54;
            } else {
               float recoveredValue56 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterY();
               float recoveredValue57 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u3181_();
               float recoveredValue58 = (recoveredValue56 - recoveredValue57);
               float recoveredValue59 = (recoveredValue58 * 2.0F);
               float recoveredValue60 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2525__uFEFF__u2014_();
               float recoveredValue61 = (recoveredValue59 - recoveredValue60);
               recoveredValue63 = (float)(recoveredValue61);
               break joinrecoveredValue54;
            }
            }
            ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2530__u201C__uFEFF__u2014_((float)(recoveredValue52), (float)(recoveredValue63));
            
            break joinrecoveredValue16;
         }
      }
      }
      float recoveredValue65 = (arg7 % 360.0F);
      float recoveredValue66 = recoveredValue65;
      int recoveredValue67 = (recoveredValue65 < 0.0F ? -1 : recoveredValue65 == 0.0F ? 0 : 1);
      float recoveredValue73;
      joinrecoveredValue68: {
if (recoveredValue67 >= 0) {
         recoveredValue73 = (float)(recoveredValue66);
         break joinrecoveredValue68;
      } else {
         float recoveredValue70 = (recoveredValue66 + 360.0F);
         float recoveredValue71 = recoveredValue70;
         recoveredValue73 = (float)(recoveredValue71);
         break joinrecoveredValue68;
      }
      }
      int recoveredValue74 = (recoveredValue73 > 135.0F ? 1 : recoveredValue73 == 135.0F ? 0 : -1);
      joinrecoveredValue75: {
if (recoveredValue74 < 0) {
         
         break joinrecoveredValue75;
      } else {
         int recoveredValue77 = (recoveredValue73 < 225.0F ? -1 : recoveredValue73 == 225.0F ? 0 : 1);
         if (recoveredValue77 >= 0) {
            
            break joinrecoveredValue75;
         } else {
            float recoveredValue79 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterX();
            float recoveredValue80 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2546__uFEFF__u2014_();
            float recoveredValue81 = (recoveredValue79 - recoveredValue80);
            float recoveredValue82 = (recoveredValue81 * 2.0F);
            float recoveredValue83 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u222B__u00AC_();
            float recoveredValue84 = (recoveredValue82 - recoveredValue83);
            float recoveredValue85 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterY();
            float recoveredValue86 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u3181_();
            float recoveredValue87 = (recoveredValue85 - recoveredValue86);
            float recoveredValue88 = (recoveredValue87 * 2.0F);
            float recoveredValue89 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2525__uFEFF__u2014_();
            float recoveredValue90 = (recoveredValue88 - recoveredValue89);
            ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2530__u201C__uFEFF__u2014_((float)(recoveredValue84), (float)(recoveredValue90));
            
            break joinrecoveredValue75;
         }
      }
      }
      float recoveredValue92 = 0.0F;
      float recoveredValue93 = 0.0F;
      com.spire.presentation.VerticalTextType recoveredValue94 = com.spire.presentation.VerticalTextType.VERTICAL;
      float recoveredValue162;
      float recoveredValue163;
      float recoveredValue164;
      joinrecoveredValue95: {
if (((java.lang.Object)(arg6)) == ((java.lang.Object)(recoveredValue94))) {
         float recoveredValue96 = (recoveredValue14 + 90.0F);
         float recoveredValue97 = recoveredValue96;
         float recoveredValue98 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u3181_();
         float recoveredValue99 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterY();
         float recoveredValue100 = (recoveredValue98 - recoveredValue99);
         float recoveredValue101 = (recoveredValue100 + arg3);
         float recoveredValue102 = recoveredValue101;
         float recoveredValue103 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterX();
         float recoveredValue104 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2109__u2513_();
         float recoveredValue105 = (recoveredValue103 - recoveredValue104);
         float recoveredValue106 = (recoveredValue105 + arg4);
         float recoveredValue107 = recoveredValue106;
         recoveredValue162 = (float)(recoveredValue97);
recoveredValue163 = (float)(recoveredValue102);
recoveredValue164 = (float)(recoveredValue107);
         break joinrecoveredValue95;
      } else {
         com.spire.presentation.VerticalTextType recoveredValue109 = com.spire.presentation.VerticalTextType.EAST_ASIAN_VERTICAL;
         if (((java.lang.Object)(arg6)) == ((java.lang.Object)(recoveredValue109))) {
            float recoveredValue110 = (recoveredValue14 + 90.0F);
            float recoveredValue111 = recoveredValue110;
            float recoveredValue112 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u3181_();
            float recoveredValue113 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterY();
            float recoveredValue114 = (recoveredValue112 - recoveredValue113);
            float recoveredValue115 = (recoveredValue114 + arg3);
            float recoveredValue116 = recoveredValue115;
            float recoveredValue117 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterX();
            float recoveredValue118 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2109__u2513_();
            float recoveredValue119 = (recoveredValue117 - recoveredValue118);
            float recoveredValue120 = (recoveredValue119 + arg4);
            float recoveredValue121 = recoveredValue120;
            recoveredValue162 = (float)(recoveredValue111);
recoveredValue163 = (float)(recoveredValue116);
recoveredValue164 = (float)(recoveredValue121);
            break joinrecoveredValue95;
         } else {
            com.spire.presentation.VerticalTextType recoveredValue123 = com.spire.presentation.VerticalTextType.MONGOLIAN_VERTICAL;
            if (((java.lang.Object)(arg6)) != ((java.lang.Object)(recoveredValue123))) {
               com.spire.presentation.VerticalTextType recoveredValue124 = com.spire.presentation.VerticalTextType.VERTICAL_270;
               if (((java.lang.Object)(arg6)) != ((java.lang.Object)(recoveredValue124))) {
                  float recoveredValue125 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue126 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterX();
                  float recoveredValue127 = (recoveredValue125 - recoveredValue126);
                  float recoveredValue128 = (recoveredValue127 + arg2);
                  float recoveredValue129 = recoveredValue128;
                  float recoveredValue130 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u3181_();
                  float recoveredValue131 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterY();
                  float recoveredValue132 = (recoveredValue130 - recoveredValue131);
                  float recoveredValue133 = (recoveredValue132 + arg3);
                  float recoveredValue134 = recoveredValue133;
                  recoveredValue162 = (float)(recoveredValue14);
recoveredValue163 = (float)(recoveredValue129);
recoveredValue164 = (float)(recoveredValue134);
                  break joinrecoveredValue95;
               } else {
                  float recoveredValue136 = (recoveredValue14 - 90.0F);
                  float recoveredValue137 = recoveredValue136;
                  float recoveredValue138 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterY();
                  float recoveredValue139 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2518__u250A_();
                  float recoveredValue140 = (recoveredValue138 - recoveredValue139);
                  float recoveredValue141 = (recoveredValue140 + arg5);
                  float recoveredValue142 = recoveredValue141;
                  float recoveredValue143 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2546__uFEFF__u2014_();
                  float recoveredValue144 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterX();
                  float recoveredValue145 = (recoveredValue143 - recoveredValue144);
                  float recoveredValue146 = (recoveredValue145 + arg2);
                  float recoveredValue147 = recoveredValue146;
                  recoveredValue162 = (float)(recoveredValue137);
recoveredValue163 = (float)(recoveredValue142);
recoveredValue164 = (float)(recoveredValue147);
                  break joinrecoveredValue95;
               }
            } else {
               float recoveredValue149 = (recoveredValue14 + 90.0F);
               float recoveredValue150 = recoveredValue149;
               float recoveredValue151 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u3181_();
               float recoveredValue152 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterY();
               float recoveredValue153 = (recoveredValue151 - recoveredValue152);
               float recoveredValue154 = (recoveredValue153 + arg3);
               float recoveredValue155 = recoveredValue154;
               float recoveredValue156 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterX();
               float recoveredValue157 = ((com.spire.presentation.packages.sprgeja)(arg1)).spr_u2109__u2513_();
               float recoveredValue158 = (recoveredValue156 - recoveredValue157);
               float recoveredValue159 = (recoveredValue158 + arg4);
               float recoveredValue160 = recoveredValue159;
               recoveredValue162 = (float)(recoveredValue150);
recoveredValue163 = (float)(recoveredValue155);
recoveredValue164 = (float)(recoveredValue160);
               break joinrecoveredValue95;
            }
         }
      }
      }
      com.spire.presentation.packages.sprqgp recoveredValue165 = arg8;
      boolean recoveredValue166 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).isFlipY();
      float recoveredValue171;
      joinrecoveredValue167: {
if ((recoveredValue166 ? 1 : 0) == 0) {
         recoveredValue171 = (float)(recoveredValue162);
         break joinrecoveredValue167;
      } else {
         float recoveredValue169 = (recoveredValue162 + 180.0F);
         recoveredValue171 = (float)(recoveredValue169);
         break joinrecoveredValue167;
      }
      }
      com.spire.presentation.packages.sprsuja recoveredValue175 = new com.spire.presentation.packages.sprsuja((float)((((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterX())), (float)((((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterY())));
      ((com.spire.presentation.packages.sprqgp)(recoveredValue165)).spr_u250D__u2520_((float)(recoveredValue171), (com.spire.presentation.packages.sprsuja)(recoveredValue175), (int)(0));
      float recoveredValue176 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterX();
      float recoveredValue177 = (recoveredValue176 + recoveredValue163);
      float recoveredValue178 = ((com.spire.presentation.drawing.GraphicFrame)(arg0)).getCenterY();
      float recoveredValue179 = (recoveredValue178 + recoveredValue164);
      ((com.spire.presentation.packages.sprqgp)(recoveredValue165)).spr_u2444__u2520_((float)(recoveredValue177), (float)(recoveredValue179), (int)(0));
      return (com.spire.presentation.packages.sprqgp)(recoveredValue165);
   }
}
