package com.spire.presentation;

import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.ColorType;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.PictureFillType;
import com.spire.presentation.packages.sprbme;
import com.spire.presentation.packages.sprdgca;
import com.spire.presentation.packages.sprdwaa;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprigca;
import com.spire.presentation.packages.sprjzba;
import com.spire.presentation.packages.sprknca;
import com.spire.presentation.packages.sprmgba;
import com.spire.presentation.packages.sprmln;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprlzia;
import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprjhca;
import com.spire.presentation.packages.sprnhca;
import com.spire.presentation.packages.sprqgp;
import com.spire.presentation.packages.spraeca;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sprybba;
import com.spire.presentation.packages.sprquha;
import com.spire.presentation.packages.sprrgga;
import com.spire.presentation.packages.sprsuga;
import com.spire.presentation.packages.sprsxba;
import com.spire.presentation.packages.sprvfz;
import com.spire.presentation.packages.sprvqz;
import com.spire.presentation.packages.sprxbca;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;

public class Cell implements ISlideComponent {
   public sprhfr spr_uFE34_;
   public Cell spr_u2042_;
   public FillFormat spr_u2030_;
   public sprxbca spr_uFE3C_;
   private static sprvqz spr_u2023_;
   private ColorFormat spr_u2013_;
   public TableRow spr_uFEFF__u2014_;
   private TableColumn spr_u00AC_;
   private VerticalTextType spr_uFE3B_;
   private sprmqja spr_u203B_;
   public sprvfz spr_u00A7_;
   private TextLineFormat spr_u2046_;
   private boolean spr_u2122_;
   public double spr_u2021_;
   private boolean spr_u2022_;
   public int spr_u00AE_ = 1;
   public double spr_u00A9_;
   private TextLineFormat spr_u2019_;
   private TextAnchorType spr_u00B6_;
   public double spr_u201C_;
   private TextLineFormat spr_u2018_;
   private TextHorizontalOverflowType spr_u2020_;
   public sprvfz spr_u2026_;
   private TextLineFormat spr_u203C_;
   public double spr_u201D_;
   public int spr_u2031_ = 1;

   public void spr_u2526__u2157_/* $VF was: spr┦⅗ */(int i) {
      if (i >= 1 && i < this.spr_u2031_) {
         this.spr_u257F__u2157_/* $VF was: spr╿⅗ */(i);
      } else {
         throw new IllegalArgumentException(
            sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "?+\u001d+\u0002/\u001b/\u001dj\u0001+\u0002/Uj9+\u0003?\nj\u0002?\u001c>O(\nj\b8\u000e>\n8O>\u0007+\u0001j_j\u000e$\u000bj\u0003/\u001c9O>\u0007+\u0001j=%\u0018d"
            )
         );
      }
   }

   public void setMarginLeft(double d0) {
      this.spr_u00A9_ = d0;
   }

   public int getFirstRowIndex() {
      return this.spr_u00AC_.spr_u2589__u3028_/* $VF was: spr▉〨 */(this.spr_u250B__u2157_/* $VF was: spr┋⅗ */());
   }

   public void spr_u2242__u2157_/* $VF was: spr≂⅗ */(TextHorizontalOverflowType texthorizontaloverflowtype) {
      this.spr_u2020_ = texthorizontaloverflowtype;
   }

   public String spr_u2242__u253F_/* $VF was: spr≂┿ */() {
      return this.spr_uFE3C_ != null ? this.spr_uFE3C_.spr_u2242__u253F_/* $VF was: spr≂┿ */() : "";
   }

   public double getOffsetY() {
      try {
         this.spr_u3004__u2557_/* $VF was: spr〄╗ */().spr_u06E9__u2540_/* $VF was: spr۩╀ */();
      } catch (Exception exception) {
         exception.printStackTrace();
         return this.spr_uFEFF__u2014_.spr_u201D_;
      }

      return this.spr_uFEFF__u2014_.spr_u201D_;
   }

   public boolean getAnchorCenter() {
      return this.spr_u2122_;
   }

   public void setTextAnchorType(TextAnchorType textanchortype) {
      this.spr_u00B6_ = textanchortype;
   }

   public TextLineFormat getBorderTop() {
      return this.spr_u203C_;
   }

   public double getMarginLeft() {
      return this.spr_u00A9_;
   }

   public sprmqja getBorderLeftDisplayColor() {
      sprmgba a;
      return (a = this.spr_u203B__u2157_/* $VF was: spr※⅗ */(this.getFirstRowIndex(), this.getFirstColumnIndex(), 0)) == null ? null : a.spr_u25A9__u322D__u20DF_/* $VF was: spr▩㈭⃟ */();
   }

   public double spr_u2242__u2158_/* $VF was: spr≂⅘ */() {
      return this.spr_u00AC_.spr_u201D_;
   }

   public Cell(TableRow tablerow, TableColumn tablecolumn) {
      this.spr_uFE34_ = null;
      this.spr_u00A7_ = null;
      this.spr_u2026_ = null;
      this.spr_u00A9_ = 7.2;
      this.spr_u201C_ = 7.2;
      this.spr_u201D_ = 3.6;
      this.spr_u2021_ = 3.6;
      this.spr_u2042_ = null;
      this.spr_uFE3B_ = VerticalTextType.HORIZONTAL;
      this.spr_u00B6_ = TextAnchorType.TOP;
      this.spr_u2020_ = TextHorizontalOverflowType.CLIP;
      this.spr_u2122_ = false;
      this.spr_u2022_ = true;
      this.spr_uFEFF__u2014_ = tablerow;
      this.spr_u00AC_ = tablecolumn;
      this.spr_uFE3C_ = new sprxbca(this);
      this.spr_uFE3C_.spr_u00AE_ = new sprknca(this);
      this.spr_u2018_ = new TextLineFormat(this);
      this.spr_u203C_ = new TextLineFormat(this);
      this.spr_u2046_ = new TextLineFormat(this);
      this.spr_u2019_ = new TextLineFormat(this);
      this.spr_u2030_ = new FillFormat(this);
   }

   public VerticalTextType getVerticalTextType() {
      return this.spr_uFE3B_;
   }

   public double getMarginTop() {
      return this.spr_u201D_;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void spr_u257F__u2157_(int arg0) {
      int recoveredValue0 = ((com.spire.presentation.Cell)(this)).getFirstColumnIndex();
      int recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((com.spire.presentation.Cell)(this)).getFirstRowIndex();
      int recoveredValue3 = (recoveredValue2 + arg0);
      int recoveredValue4 = recoveredValue3;
      com.spire.presentation.TableColumn recoveredValue5 = ((com.spire.presentation.Cell)(this)).spr_u00AC_;
      com.spire.presentation.Cell recoveredValue6 = ((com.spire.presentation.TableColumn)(recoveredValue5)).spr_u322C__u20DD__u3004_((int)(recoveredValue4));
      com.spire.presentation.Cell recoveredValue7 = recoveredValue6;
      int recoveredValue8 = ((com.spire.presentation.Cell)(this)).spr_u2031_;
      ((com.spire.presentation.Cell)(recoveredValue7)).spr_u2031_ = recoveredValue8;
      int recoveredValue9 = ((com.spire.presentation.Cell)(this)).spr_u00AE_;
      int recoveredValue10 = (recoveredValue9 - arg0);
      ((com.spire.presentation.Cell)(recoveredValue7)).spr_u00AE_ = recoveredValue10;
      ((com.spire.presentation.Cell)(recoveredValue7)).spr_u2042_ = null;
      com.spire.presentation.TableRow recoveredValue11 = ((com.spire.presentation.Cell)(recoveredValue7)).spr_uFEFF__u2014_;
      com.spire.presentation.TableRow recoveredValue12 = recoveredValue11;
      int recoveredValue13 = 1;
      int recoveredValue14 = (int)(recoveredValue13);
      int recoveredValue15 = (int)(1);
      looprecoveredValue16: while (true) {
         int recoveredValue17 = ((com.spire.presentation.Cell)(this)).spr_u2031_;
         if (recoveredValue15 >= recoveredValue17) {
            int recoveredValue18 = 1;
            com.spire.presentation.TableRow recoveredValue19 = (com.spire.presentation.TableRow)(recoveredValue12);
            int recoveredValue20 = (int)(recoveredValue18);
            int recoveredValue21 = (int)(1);
            looprecoveredValue22: while (true) {
               int recoveredValue23 = ((com.spire.presentation.Cell)(recoveredValue7)).spr_u00AE_;
               if (recoveredValue21 >= recoveredValue23) {
                  tryExitrecoveredValue24: {
            try {
                     ((com.spire.presentation.Cell)(recoveredValue7)).spr_u2046__u2158_((com.spire.presentation.Cell)(this));
                     
                     break tryExitrecoveredValue24;
                  } catch (com.spire.presentation.DocumentEditException recoveredValue26) {
                     ((com.spire.presentation.DocumentEditException)(recoveredValue26)).printStackTrace();
                     tryExitrecoveredValue27: {
               try {
                        com.spire.presentation.ITextFrameProperties recoveredValue28 = ((com.spire.presentation.Cell)(recoveredValue7)).getTextFrame();
                        java.lang.Class recoveredValue29 = com.spire.presentation.packages.sprxbca.class;
                        java.lang.Object recoveredValue30 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue28), (java.lang.Class)(recoveredValue29));
                        com.spire.presentation.packages.sprxbca recoveredValue31 = (com.spire.presentation.packages.sprxbca)((java.lang.Object)(recoveredValue30));
                        java.lang.String recoveredValue32 = "";
                        ((com.spire.presentation.packages.sprxbca)(recoveredValue31)).spr_u2523__u3180_((java.lang.String)(recoveredValue32));
                        
                        break tryExitrecoveredValue27;
                     } catch (com.spire.presentation.DocumentEditException recoveredValue34) {
                        ((com.spire.presentation.DocumentEditException)(recoveredValue34)).printStackTrace();
                        ((com.spire.presentation.Cell)(this)).spr_u00AE_ = arg0;
                        com.spire.presentation.TableRow recoveredValue35 = ((com.spire.presentation.Cell)(this)).spr_uFEFF__u2014_;
                        com.spire.presentation.packages.sprdgca recoveredValue36 = ((com.spire.presentation.CellCollection)(recoveredValue35)).spr_u2020_;
                        ((com.spire.presentation.packages.sprdgca)(recoveredValue36)).spr_u2541__u2153_();
                        return;
                     }
                     }
                     ((com.spire.presentation.Cell)(this)).spr_u00AE_ = arg0;
                     com.spire.presentation.TableRow recoveredValue37 = ((com.spire.presentation.Cell)(this)).spr_uFEFF__u2014_;
                     com.spire.presentation.packages.sprdgca recoveredValue38 = ((com.spire.presentation.CellCollection)(recoveredValue37)).spr_u2020_;
                     ((com.spire.presentation.packages.sprdgca)(recoveredValue38)).spr_u2541__u2153_();
                     return;
                  }
                  }
                  tryExitrecoveredValue39: {
            try {
                     com.spire.presentation.ITextFrameProperties recoveredValue40 = ((com.spire.presentation.Cell)(recoveredValue7)).getTextFrame();
                     java.lang.Class recoveredValue41 = com.spire.presentation.packages.sprxbca.class;
                     java.lang.Object recoveredValue42 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue40), (java.lang.Class)(recoveredValue41));
                     com.spire.presentation.packages.sprxbca recoveredValue43 = (com.spire.presentation.packages.sprxbca)((java.lang.Object)(recoveredValue42));
                     java.lang.String recoveredValue44 = "";
                     ((com.spire.presentation.packages.sprxbca)(recoveredValue43)).spr_u2523__u3180_((java.lang.String)(recoveredValue44));
                     
                     break tryExitrecoveredValue39;
                  } catch (com.spire.presentation.DocumentEditException recoveredValue46) {
                     ((com.spire.presentation.DocumentEditException)(recoveredValue46)).printStackTrace();
                     ((com.spire.presentation.Cell)(this)).spr_u00AE_ = arg0;
                     com.spire.presentation.TableRow recoveredValue47 = ((com.spire.presentation.Cell)(this)).spr_uFEFF__u2014_;
                     com.spire.presentation.packages.sprdgca recoveredValue48 = ((com.spire.presentation.CellCollection)(recoveredValue47)).spr_u2020_;
                     ((com.spire.presentation.packages.sprdgca)(recoveredValue48)).spr_u2541__u2153_();
                     return;
                  }
                  }
                  ((com.spire.presentation.Cell)(this)).spr_u00AE_ = arg0;
                  com.spire.presentation.TableRow recoveredValue49 = ((com.spire.presentation.Cell)(this)).spr_uFEFF__u2014_;
                  com.spire.presentation.packages.sprdgca recoveredValue50 = ((com.spire.presentation.CellCollection)(recoveredValue49)).spr_u2020_;
                  ((com.spire.presentation.packages.sprdgca)(recoveredValue50)).spr_u2541__u2153_();
                  return;
               } else {
                  com.spire.presentation.TableColumn recoveredValue51 = ((com.spire.presentation.Cell)(this)).spr_u00AC_;
                  int recoveredValue52 = (recoveredValue4 + recoveredValue20);
                  com.spire.presentation.Cell recoveredValue53 = ((com.spire.presentation.TableColumn)(recoveredValue51)).spr_u322C__u20DD__u3004_((int)(recoveredValue52));
                  com.spire.presentation.TableRow recoveredValue54 = ((com.spire.presentation.Cell)(recoveredValue53)).spr_uFEFF__u2014_;
                  com.spire.presentation.TableRow recoveredValue55 = recoveredValue54;
                  int recoveredValue56 = 0;
                  int recoveredValue57 = (int)(recoveredValue56);
                  int recoveredValue58 = (int)(0);
                  looprecoveredValue59: while (true) {
                     int recoveredValue60 = ((com.spire.presentation.Cell)(recoveredValue7)).spr_u2031_;
                     if (recoveredValue58 >= recoveredValue60) {
                        int recoveredValue61 = recoveredValue20 + (1);
                        com.spire.presentation.TableRow recoveredValue62 = (com.spire.presentation.TableRow)(recoveredValue55);
                        int recoveredValue63 = (int)(recoveredValue61);
                        int recoveredValue64 = (int)(recoveredValue61);
                        recoveredValue19 = recoveredValue62;
                        recoveredValue20 = recoveredValue63;
                        recoveredValue21 = recoveredValue64;
                        continue looprecoveredValue22;
                     } else {
                        int recoveredValue65 = (recoveredValue1 + recoveredValue57);
                        int recoveredValue66 = recoveredValue57 + (1);
                        com.spire.presentation.Cell recoveredValue67 = ((com.spire.presentation.TableRow)(recoveredValue55)).spr_u322C__u20DD__u3004_((int)(recoveredValue65));
                        ((com.spire.presentation.Cell)(recoveredValue67)).spr_u2042_ = recoveredValue7;
                        int recoveredValue68 = (int)(recoveredValue66);
                        int recoveredValue69 = (int)(recoveredValue66);
                        recoveredValue57 = recoveredValue68;
                        recoveredValue58 = recoveredValue69;
                        continue looprecoveredValue59;
                     }
                  }
               }
            }
         } else {
            int recoveredValue70 = (recoveredValue1 + recoveredValue14);
            int recoveredValue71 = recoveredValue14 + (1);
            com.spire.presentation.Cell recoveredValue72 = ((com.spire.presentation.TableRow)(recoveredValue12)).spr_u322C__u20DD__u3004_((int)(recoveredValue70));
            ((com.spire.presentation.Cell)(recoveredValue72)).spr_u2042_ = recoveredValue7;
            int recoveredValue73 = (int)(recoveredValue71);
            int recoveredValue74 = (int)(recoveredValue71);
            recoveredValue14 = recoveredValue73;
            recoveredValue15 = recoveredValue74;
            continue looprecoveredValue16;
         }
      }
   }

   public double spr_u250B__u2157_/* $VF was: spr┋⅗ */() {
      return this.spr_uFEFF__u2014_.spr_u201D_;
   }

   public void setAnchorCenter(boolean i) {
      this.spr_u2122_ = (boolean)i;
   }

   public sprmqja getBorderTopDisplayColor() {
      sprmgba a;
      return (a = this.spr_u203B__u2157_/* $VF was: spr※⅗ */(this.getFirstRowIndex(), this.getFirstColumnIndex(), 1)) == null ? null : a.spr_u25A9__u322D__u20DF_/* $VF was: spr▩㈭⃟ */();
   }

   public void spr_u25CD__u2157_/* $VF was: spr◍⅗ */(double d0) throws DocumentEditException {
      double d1 = this.getWidth();
      if (!(d0 <= 0.0) && !(d0 >= d1)) {
         double a = this.spr_u2242__u2158_/* $VF was: spr≂⅘ */() + d0;
         int i = this.spr_uFEFF__u2014_.spr_u2020_.spr_u2524__u2153_/* $VF was: spr┤⅓ */(a);

         try {
            this.spr_u2247__u2158_/* $VF was: spr≇⅘ */(i - this.getFirstColumnIndex());
         } catch (DocumentEditException documenteditexception) {
            documenteditexception.printStackTrace();
         }
      } else {
         throw new IllegalArgumentException(
            sprmln.spr_u2156__u201C_/* $VF was: spr⅖“ */("R=p=o9v9p|l=o98|T=n)g|o)q(\">g|k2\";p9c(g.\"(j=l|2|c2f|n9q/\"(j=l|o5l5o=n|j9k;j(")
         );
      }
   }

   public void setVerticalTextType(VerticalTextType verticaltexttype) {
      this.spr_uFE3B_ = verticaltexttype;
   }

   public FillFormat getFillFormat() {
      return this.spr_u2030_;
   }

   public ArrayList<ArrayList<Integer>> spr_u253F__u2157_/* $VF was: spr┿⅗ */(int i) throws Exception {
      ArrayList arraylist = new ArrayList();

      int a;
      for (int i3 = a = 0; i3 < this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().getCount(); i3 = a) {
         ArrayList arraylist1 = new ArrayList();

         int ax;
         for (int l1 = ax = 0; l1 < this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getColumnsList().getCount(); l1 = ax) {
            Cell cell1 = (Cell)((CellCollection)this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().get(a)).spr_u203C_.get(ax);
            arraylist1.add(cell1.getRowSpan());
            ax++;
            cell1.spr_u00AE_ = 1;
         }

         a++;
         arraylist.add(arraylist1);
      }

      if (i <= 0) {
         throw new sprquha(sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d%\u0018j\f%\u001a$\u001bj\u0002?\u001c>O(\nj\b8\n+\u001b/\u001dj\u001b\"\u000e$Oz"));
      }

      if (i == 1) {
         return arraylist;
      }

      a = this.getFirstRowIndex();
      int i1 = this.getFirstColumnIndex();
      double ax = this.spr_uFEFF__u2014_.getHeight() / i;
      this.spr_uFEFF__u2014_.setHeight(ax);

      int axx;
      for (int i2 = axx = 0; i2 < this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getColumnsList().getCount(); i2 = ++axx) {
         Cell axxx;
         Cell cell3 = (axxx = (Cell)((CellCollection)this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().get(a)).spr_u203C_.get(axx)).spr_u252C__u2157_/* $VF was: spr┬⅗ */();
         if (axx != i1
            && cell3 != null
            && (Integer)((ArrayList)arraylist.get(cell3.getFirstRowIndex())).get(cell3.getFirstColumnIndex()) + cell3.getFirstRowIndex()
               > axxx.getFirstRowIndex()
            && cell3.getColSpan() + cell3.getFirstColumnIndex() > axxx.getFirstColumnIndex()) {
            if (cell3.getFirstRowIndex() != this.getFirstRowIndex()) {
               ((ArrayList)arraylist.get(cell3.getFirstRowIndex()))
                  .set(cell3.getFirstColumnIndex(), (Integer)((ArrayList)arraylist.get(cell3.getFirstRowIndex())).get(cell3.getFirstColumnIndex()) + (i - 1));
            }
         } else if (axx != i1) {
            ((ArrayList)arraylist.get(a)).set(axx, (Integer)((ArrayList)arraylist.get(a)).get(axx) + (i - 1));
         }
      }

      for (int j2 = axx = 0; j2 < i - 1; j2 = axx) {
         TableRow tablerow = new TableRow(this.spr_u3004__u2557_/* $VF was: spr〄╗ */());

         int j1;
         for (int k2 = j1 = 0; k2 < ((CellCollection)this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().get(0)).spr_u203C_.size(); k2 = j1) {
            Cell cell4 = new Cell(tablerow, this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getColumnsList().get(j1));
            j1++;
            ((CellCollection)tablerow).spr_u203C_.add(cell4);
         }

         this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().spr_u3181__u3004_/* $VF was: sprㆁ〄 */(a + 1, tablerow, false);
         this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().get(a + 1).setHeight(ax);
         ArrayList arraylist2 = new ArrayList();

         int k1;
         for (int l2 = k1 = 0; l2 < ((CellCollection)this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().get(a + 1)).spr_u203C_.size() - 1; l2 = k1) {
            Cell axxx = (Cell)((CellCollection)this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().get(a + 1)).spr_u203C_.get(k1);
            axxx.getTextFrame().setText("");
            axxx.spr_u00AE_ = 1;
            axxx.spr_u2031_ = 1;
            k1++;
            axxx.spr_u2042_ = null;
            arraylist2.add(1);
         }

         axx++;
         arraylist.add(a + 1, arraylist2);
      }

      return arraylist;
   }

   public Cell spr_u2327__u2158_/* $VF was: spr⌧⅘ */() {
      Cell a;
      return (a = this.spr_uFEFF__u2014_
                  .spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(this.spr_uFEFF__u2014_.spr_u201D__u3028_/* $VF was: spr”〨 */(this.spr_uFEFF__u2014_.spr_u2589__u3028_/* $VF was: spr▉〨 */(this.spr_u2242__u2158_/* $VF was: spr≂⅘ */()))))
               .spr_u2042_
            == null
         ? a
         : a.spr_u2042_;
   }

   public sprmqja getDisplayColor() {
      FillFormat a = this.getFillFormat();
      Cell cell1;
      if (this.getFillFormat().getFillType() == FillFormatType.SOLID) {
         cell1 = this;
         this.spr_u203B_ = this.getFillFormat().getSolidColor().spr_u2121__u2539_/* $VF was: spr℡┹ */();
      } else {
         if (this.getFillFormat().getFillType() == FillFormatType.UN_DEFINED) {
            this.spr_u2515__u2158_/* $VF was: spr┕⅘ */();
         }

         cell1 = this;
      }

      return cell1.spr_u203B_;
   }

   public TextLineFormat getBorderBottom() {
      return this.spr_u3028__u2157_/* $VF was: spr〨⅗ */().spr_u203C_;
   }

   public void spr_u2527__u2157_/* $VF was: spr┧⅗ */(double d0) {
      d0 = sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(d0 * 12700.0) / 12700.0;
      double d1 = this.getMinimalHeight();
      if (!(d0 <= 0.0) && !(d0 >= d1)) {
         sprdgca a = this.spr_uFEFF__u2014_.spr_u2020_;
         int ax;
         int j = ax = this.getFirstRowIndex();

         for (sprdgca sprdgcax = a; sprdgcax.getTableRows().get(j).spr_u2019__u3028_/* $VF was: spr’〨 */() <= d0; sprdgcax = a) {
            TableRow tablerow = a.getTableRows().get(j);
            j++;
            d0 -= tablerow.spr_u2019__u3028_/* $VF was: spr’〨 */();
         }

         if (d0 > 3.937007874015748E-5) {
            a.getTableRows().get(j++).spr_u2579__u3027_/* $VF was: spr╹〧 */(d0);
         }

         this.spr_u257F__u2157_/* $VF was: spr╿⅗ */(j - ax);
      } else {
         throw new IllegalArgumentException(
            sprmln.spr_u2156__u201C_/* $VF was: spr⅖“ */("R=p=o9v9p|l=o98|T=n)g|o)q(\">g|k2\";p9c(g.\"(j=l|2|c2f|n9q/\"(j=l|o5l5o=n|j9k;j(")
         );
      }
   }

   public void spr_u2516__u2158_/* $VF was: spr┖⅘ */() {
      this.getFillFormat().getPictureFill().setFillType(null);
      this.getFillFormat().getPictureFill().setHorizontalOffset(0.0);
      this.getFillFormat().getPictureFill().setVerticalOffset(0.0);
   }

   public double getMarginBottom() {
      return this.spr_u2021_;
   }

   public sprdgca spr_u3004__u2557_/* $VF was: spr〄╗ */() {
      return this.spr_uFEFF__u2014_.spr_u2020_;
   }

   public void spr_u2509__u2157_/* $VF was: spr┉⅗ */(sprhfr sprhfr, int i, int j, int k, int l) throws DocumentEditException {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      this.spr_uFE3C_.spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr, "txBody", a);
      sprhfr ax = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("tcPr", a);
      sprsuga sprsuga = sprhfr.spr_u2595__u253A_/* $VF was: spr▕┺ */("hMerge");
      String axx = "";
      this.spr_u2031_ = sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("gridSpan", "", 1);
      this.spr_u00AE_ = sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("rowSpan", "", 1);
      if (ax != null) {
         if (k == 0 || !axx.equals("1")) {
            this.getBorderLeft().spr_u2504__u2538_/* $VF was: spr┄┸ */(ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("lnL", a));
         }

         if (k == 0 || !axx.equals("1")) {
            this.getBorderRight().spr_u2504__u2538_/* $VF was: spr┄┸ */(ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("lnR", a));
         }

         this.getBorderTop().spr_u2504__u2538_/* $VF was: spr┄┸ */(ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("lnT", a));
         this.getBorderBottom().spr_u2504__u2538_/* $VF was: spr┄┸ */(ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("lnB", a));
         this.getBorderDiagonalDown().spr_u2504__u2538_/* $VF was: spr┄┸ */(ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("lnTlToBr", a));
         this.getBorderDiagonalUp().spr_u2504__u2538_/* $VF was: spr┄┸ */(ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("lnBlToTr", a));
         this.spr_uFE34_ = ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("cell3D", a);
         this.getFillFormat().spr_u2504__u2538_/* $VF was: spr┄┸ */(ax);
         sprhfr axxx;
         if ((axxx = ax.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", a)) != null) {
            this.spr_u2026_ = new sprvfz(axxx);
         }

         this.setMarginLeft(ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("marL", "", 7.2));
         this.setMarginRight(ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("marR", "", 7.2));
         this.setMarginTop(ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("marT", "", 3.6));
         this.setMarginBottom(ax.spr_u2023__u253B_/* $VF was: spr‣┻ */("marB", "", 3.6));
         this.spr_u2242__u2157_/* $VF was: spr≂⅗ */(
            TextHorizontalOverflowType.getTextHorizontalOverflowTypeFromValue(
               ax.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2023_, "horzOverflow", "", TextHorizontalOverflowType.CLIP.getValue())
            )
         );
         this.setVerticalTextType(
            VerticalTextType.getVerticalTextTypeValue(ax.spr_u2534__u253B_/* $VF was: spr┴┻ */(sprxbca.spr_u232C_, "vert", "", VerticalTextType.HORIZONTAL.getValue()))
         );
         this.setTextAnchorType(TextAnchorType.getBarCodeTypeFromValue(ax.spr_u2534__u253B_/* $VF was: spr┴┻ */(sprxbca.spr_u233B_, "anchor", "", TextAnchorType.TOP.getValue())));
         this.setAnchorCenter(ax.spr_u00AE__u253C_/* $VF was: spr®┼ */("anchorCtr", "", false));
      }

      sprhfr sprhfrxx;
      if ((sprhfrxx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("extLst", a)) != null) {
         this.spr_u00A7_ = new sprvfz(sprhfrxx);
      }
   }

   public int getRowSpan() {
      return this.spr_u00AE_;
   }

   public TextAnchorType getTextAnchorType() {
      return this.spr_u00B6_;
   }

   public TextLineFormat getBorderDiagonalUp() {
      return this.spr_u2019_;
   }

   public void split(int i, int j) throws Exception {
      if (this.getColSpan() <= 1 && this.getRowSpan() <= 1 && this.spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null) {
         ArrayList arraylist = this.spr_u253F__u2157_/* $VF was: spr┿⅗ */(i);

         int a;
         int ax;
         for (int i2 = a = 0; i2 < this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().getCount(); i2 = ++a) {
            for (int j1 = ax = 0; j1 < this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getColumnsList().getCount(); j1 = ax) {
               Cell cell1 = (Cell)((CellCollection)this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().get(a)).spr_u203C_.get(ax);
               Object object1 = ((ArrayList)arraylist.get(a)).get(ax);
               ax++;
               cell1.spr_u00AE_ = (Integer)object1;
            }
         }

         ArrayList arraylist1 = this.spr_u253B__u2157_/* $VF was: spr┻⅗ */(j, i);

         int axx;
         for (int k1 = ax = 0; k1 < this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().getCount(); k1 = ++ax) {
            for (int l1 = axx = 0; l1 < this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getColumnsList().getCount(); l1 = axx) {
               Cell cell2 = (Cell)((CellCollection)this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().get(ax)).spr_u203C_.get(axx);
               Object object = ((ArrayList)arraylist1.get(ax)).get(axx);
               axx++;
               cell2.spr_u2031_ = (Integer)object;
            }
         }
      } else {
         throw new sprdwaa(sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0007\n8\b/\u000bj\f/\u0003&\u001cj\t%\u001a$\u000bd"));
      }
   }

   public TextLineFormat getBorderRight() {
      int a;
      if (this.spr_u00AC_.getWidth() == 0.0) {
         for (int j = a = 0; j < this.spr_uFEFF__u2014_.getCount(); j = ++a) {
            if (this.spr_uFEFF__u2014_.get(a) == this && a + 1 < ((CellCollection)this.spr_uFEFF__u2014_).spr_u203C_.size()) {
               return ((Cell)((CellCollection)this.spr_uFEFF__u2014_).spr_u203C_.get(a + 1)).getBorderLeft();
            }
         }
      }

      return this.spr_u250D__u2157_/* $VF was: spr┍⅗ */().spr_u2018_;
   }

   public int getColSpan() {
      return this.spr_u2031_;
   }

   public Cell spr_u250D__u2157_/* $VF was: spr┍⅗ */() {
      return this.spr_uFEFF__u2014_
         .spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(this.spr_uFEFF__u2014_.spr_u201D__u3028_/* $VF was: spr”〨 */(this.spr_uFEFF__u2014_.spr_u2589__u3028_/* $VF was: spr▉〨 */(this.spr_u2242__u2158_/* $VF was: spr≂⅘ */())));
   }

   public void splitBySpan() {
      int a;
      int ax;
      for (int l = a = 0; l < this.spr_u00AE_; l = ++a) {
         for (int k = ax = 0; k < this.spr_u2031_; k = ++ax) {
            if (a != 0 || ax != 0) {
               Cell cell1 = (Cell)((CellCollection)this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().get(this.getFirstRowIndex() + a)).spr_u203C_.get(this.getFirstColumnIndex() + ax);
               if (this.getFirstColumnIndex() + this.getColSpan() > cell1.getFirstColumnIndex()
                  || this.getFirstRowIndex() + this.getRowSpan() > cell1.getFirstRowIndex()) {
                  cell1.spr_u2042_ = null;
               }
            }
         }
      }

      this.spr_u00AE_ = this.spr_u2031_ = 1;
   }

   public void spr_u21C6__u3028_/* $VF was: spr⇆〨 */(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String s2 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);
      if (this.spr_uFE3C_ != null) {
         this.spr_uFE3C_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(sprhfrx, "txBody", s2);
      }

      if (this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getFill().getTransparency() != 0.0F) {
         this.getFillFormat().getSolidColor().setTransparency(this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getFill().getTransparency());
         this.getFillFormat().setFillType(FillFormatType.SOLID);
      }

      Cell cell1;
      if (this.spr_u252C__u2157_/* $VF was: spr┬⅗ */() == null
         && (
            this.getBorderLeft().spr_u2582__u3027_/* $VF was: spr▂〧 */()
               || this.getBorderRight().spr_u2582__u3027_/* $VF was: spr▂〧 */()
               || this.getBorderTop().spr_u2582__u3027_/* $VF was: spr▂〧 */()
               || this.getBorderBottom().spr_u2582__u3027_/* $VF was: spr▂〧 */()
               || this.getBorderDiagonalDown().spr_u2582__u3027_/* $VF was: spr▂〧 */()
               || this.getBorderDiagonalUp().spr_u2582__u3027_/* $VF was: spr▂〧 */()
               || this.getFillFormat().getFillType() != FillFormatType.UN_DEFINED
               || this.getMarginLeft() != 7.2
               || this.getMarginRight() != 7.2
               || this.getMarginTop() != 3.6
               || this.getMarginBottom() != 3.6
               || this.getVerticalTextType() != VerticalTextType.HORIZONTAL
               || this.getTextAnchorType() != TextAnchorType.TOP
               || this.getAnchorCenter()
         )) {
         sprhfr sprhfrx__local571_17 = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("tcPr", s2);
         this.getBorderLeft().spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfrx__local571_17, "lnL");
         this.getBorderRight().spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfrx__local571_17, "lnR");
         this.getBorderTop().spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfrx__local571_17, "lnT");
         this.getBorderBottom().spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfrx__local571_17, "lnB");
         this.getBorderDiagonalDown().spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfrx__local571_17, "lnTlToBr");
         this.getBorderDiagonalUp().spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfrx__local571_17, "lnBlToTr");
         if (this.spr_uFE34_ != null) {
            sprhfrx__local571_17.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_uFE34_);
         }

         this.getFillFormat().spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrx__local571_17);
         if (this.spr_u2026_ != null) {
            this.spr_u2026_.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfrx__local571_17);
         }

         label112: {
            sprhfrx__local571_17.spr_u2550__u253B_/* $VF was: spr═┻ */("marL", "", this.getMarginLeft(), 7.2);
            sprhfrx__local571_17.spr_u2550__u253B_/* $VF was: spr═┻ */("marR", "", this.getMarginRight(), 7.2);
            sprhfrx__local571_17.spr_u2550__u253B_/* $VF was: spr═┻ */("marT", "", this.getMarginTop(), 3.6);
            sprhfrx__local571_17.spr_u2550__u253B_/* $VF was: spr═┻ */("marB", "", this.getMarginBottom(), 3.6);
            sprhfrx__local571_17.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2023_, "horzOverflow", "", this.spr_u2020_.getValue(), TextHorizontalOverflowType.CLIP.getValue());
            sprhfrx__local571_17.spr_u251E__u253B_/* $VF was: spr┞┻ */(sprxbca.spr_u232C_, "vert", "", this.getVerticalTextType().getValue(), VerticalTextType.HORIZONTAL.getValue());
            if (this.getVerticalTextType() != VerticalTextType.VERTICAL_270
               && this.getVerticalTextType() != VerticalTextType.WORD_ART_VERTICAL
               && this.getVerticalTextType() != VerticalTextType.MONGOLIAN_VERTICAL) {
               if (this.getTextAnchorType() == TextAnchorType.LEFT) {
                  sprhfr = sprhfrx__local571_17;
                  this.setTextAnchorType(TextAnchorType.BOTTOM);
                  break label112;
               }

               if (this.getTextAnchorType() == TextAnchorType.RIGHT) {
                  this.setTextAnchorType(TextAnchorType.TOP);
               }
            } else {
               if (this.getTextAnchorType() == TextAnchorType.LEFT) {
                  sprhfr = sprhfrx__local571_17;
                  this.setTextAnchorType(TextAnchorType.TOP);
                  break label112;
               }

               if (this.getTextAnchorType() == TextAnchorType.RIGHT) {
                  sprhfr = sprhfrx__local571_17;
                  this.setTextAnchorType(TextAnchorType.BOTTOM);
                  break label112;
               }
            }

            sprhfr = sprhfrx__local571_17;
         }

         sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(sprxbca.spr_u233B_, "anchor", "", this.getTextAnchorType().getValue(), TextAnchorType.TOP.getValue());
         cell1 = this;
         sprhfrx__local571_17.spr_u258B__u253A_/* $VF was: spr▋┺ */("anchorCtr", "", this.getAnchorCenter(), false);
      } else {
         sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("tcPr", s2);
         cell1 = this;
      }

      if (cell1.spr_u00A7_ != null) {
         this.spr_u00A7_.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfrx);
      }

      if (this.spr_u252C__u2157_/* $VF was: spr┬⅗ */() != null) {
         if (this.spr_u252C__u2157_/* $VF was: spr┬⅗ */().spr_u00AC_ != this.spr_u00AC_) {
            cell1 = this;
            sprhfrx.spr_u215B__u253B_/* $VF was: spr⅛┻ */("hMerge", "", true);
         } else {
            sprhfrx.spr_u3027__u253B_/* $VF was: spr〧┻ */("gridSpan", "", this.spr_u252C__u2157_/* $VF was: spr┬⅗ */().spr_u2031_);
            cell1 = this;
         }

         if (cell1.spr_u252C__u2157_/* $VF was: spr┬⅗ */().spr_uFEFF__u2014_ != this.spr_uFEFF__u2014_) {
            sprhfrx.spr_u215B__u253B_/* $VF was: spr⅛┻ */("vMerge", "", true);
         } else {
            sprhfrx.spr_u3027__u253B_/* $VF was: spr〧┻ */("rowSpan", "", this.spr_u252C__u2157_/* $VF was: spr┬⅗ */().spr_u00AE_);
         }
      } else {
         sprhfrx.spr_u2593__u253A_/* $VF was: spr▓┺ */("gridSpan", "", this.spr_u2031_, 1);
         sprhfrx.spr_u2593__u253A_/* $VF was: spr▓┺ */("rowSpan", "", this.spr_u00AE_, 1);
      }
   }

   public sprmqja getBorderBottomDisplayColor() {
      sprmgba a;
      return (a = this.spr_u203B__u2157_/* $VF was: spr※⅗ */(this.getFirstRowIndex() + 1, this.getFirstColumnIndex(), 1)) == null ? null : a.spr_u25A9__u322D__u20DF_/* $VF was: spr▩㈭⃟ */();
   }

   public TableColumn spr_u2155__u2157_/* $VF was: spr⅕⅗ */() {
      return this.spr_u00AC_;
   }

   public void spr_u2157__u2157_/* $VF was: spr⅗⅗ */(int i) {
      if (i >= 1 && i < this.spr_u2031_) {
         try {
            this.spr_u2247__u2158_/* $VF was: spr≇⅘ */(i);
         } catch (DocumentEditException documenteditexception) {
            documenteditexception.printStackTrace();
         }
      } else {
         throw new IllegalArgumentException(sprmln.spr_u2156__u201C_/* $VF was: spr⅖“ */("R=p=o9v9p|l=o98|T=n)g|o)q(\">g|e.c(g.\"(j=l|2|c2f|n9q/\"(j=l|A3nr"));
      }
   }

   public double getOffsetX() {
      try {
         this.spr_u3004__u2557_/* $VF was: spr〄╗ */().spr_u06E9__u2540_/* $VF was: spr۩╀ */();
      } catch (Exception exception) {
         exception.printStackTrace();
         return this.spr_u00AC_.spr_u201D_;
      }

      return this.spr_u00AC_.spr_u201D_;
   }

   public sprsxba spr_u2018__u2158_/* $VF was: spr‘⅘ */() {
      return this.spr_uFEFF__u2014_.spr_u2020_.spr_u2247__u2153_/* $VF was: spr≇⅓ */()[this.getFirstRowIndex()][this.getFirstColumnIndex()];
   }

   public double getMarginRight() {
      return this.spr_u201C_;
   }

   public void spr_u2247__u2158_/* $VF was: spr≇⅘ */(int i) throws DocumentEditException {
      int a = this.getFirstColumnIndex() + i;
      int ax = this.getFirstRowIndex();
      Cell axx = this.spr_uFEFF__u2014_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(a);
      int j2 = 1;
      axx.spr_u2031_ = this.spr_u2031_ - i;
      axx.spr_u00AE_ = this.spr_u00AE_;
      axx.spr_u2042_ = null;

      for (int axxx = 1; j2 < axx.spr_u2031_; j2 = axxx) {
         int k2 = a + axxx;
         axxx++;
         this.spr_uFEFF__u2014_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(k2).spr_u2042_ = axx;
      }

      int j1;
      for (int k1 = j1 = 1; k1 < this.spr_u00AE_; k1 = ++j1) {
         TableRow tablerow = this.spr_u00AC_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(ax + j1).spr_uFEFF__u2014_;

         int axxx;
         for (int l1 = axxx = 0; l1 < axx.spr_u2031_; l1 = axxx) {
            int i2 = a + axxx;
            axxx++;
            tablerow.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(i2).spr_u2042_ = axx;
         }
      }

      axx.spr_u2046__u2158_/* $VF was: spr⁆⅘ */(this);
      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(axx.getTextFrame(), sprxbca.class).spr_u2523__u3180_/* $VF was: spr┣ㆀ */("");
      this.spr_u2031_ = i;
      this.spr_uFEFF__u2014_.spr_u2020_.spr_u2541__u2153_/* $VF was: spr╁⅓ */();
   }

   public void spr_u2046__u2158_/* $VF was: spr⁆⅘ */(Cell cell1) throws DocumentEditException {
      this.spr_uFE3C_.spr_u2578__u3027_/* $VF was: spr╸〧 */(cell1.spr_uFE3C_);
      this.spr_u2018_.spr_u232C__u3028_/* $VF was: spr⌬〨 */(cell1.spr_u2018_);
      this.spr_u203C_.spr_u232C__u3028_/* $VF was: spr⌬〨 */(cell1.spr_u203C_);
      this.spr_u2046_.spr_u232C__u3028_/* $VF was: spr⌬〨 */(cell1.spr_u2046_);
      this.spr_u2019_.spr_u232C__u3028_/* $VF was: spr⌬〨 */(cell1.spr_u2019_);
      this.spr_u2030_.spr_u2589__u2539_/* $VF was: spr▉┹ */(cell1.spr_u2030_);
      this.spr_uFE34_ = cell1.spr_uFE34_;
      this.spr_u00A7_ = cell1.spr_u00A7_;
      this.spr_u2026_ = cell1.spr_u2026_;
      this.spr_u00A9_ = cell1.spr_u00A9_;
      this.spr_u201C_ = cell1.spr_u201C_;
      this.spr_u201D_ = cell1.spr_u201D_;
      this.spr_u2021_ = cell1.spr_u2021_;
      this.spr_uFE3B_ = cell1.spr_uFE3B_;
      this.spr_u00B6_ = cell1.spr_u00B6_;
      this.spr_u2122_ = cell1.spr_u2122_;
   }

   @Override
   public ActiveSlide getSlide() {
      return this.spr_uFEFF__u2014_.getSlide();
   }

   public Cell spr_u3028__u2157_/* $VF was: spr〨⅗ */() {
      return this.spr_u00AC_.spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(this.spr_u00AC_.spr_u201D__u3028_/* $VF was: spr”〨 */(this.spr_u00AC_.spr_u2589__u3028_/* $VF was: spr▉〨 */(this.spr_u250B__u2157_/* $VF was: spr┋⅗ */())));
   }

   public double getWidth() {
      try {
         this.spr_u3004__u2557_/* $VF was: spr〄╗ */().spr_u06E9__u2540_/* $VF was: spr۩╀ */();
      } catch (Exception exception) {
         exception.printStackTrace();
         return this.spr_u250D__u2157_/* $VF was: spr┍⅗ */().spr_u2242__u2158_/* $VF was: spr≂⅘ */() - this.spr_u2242__u2158_/* $VF was: spr≂⅘ */();
      }

      return this.spr_u250D__u2157_/* $VF was: spr┍⅗ */().spr_u2242__u2158_/* $VF was: spr≂⅘ */() - this.spr_u2242__u2158_/* $VF was: spr≂⅘ */();
   }

   public void setMarginRight(double d0) {
      this.spr_u201C_ = d0;
   }

   public Cell spr_u2550__u2157_/* $VF was: spr═⅗ */() {
      return this.spr_u2042_ != null ? this.spr_u2042_ : this;
   }

   public sprmqja getBorderRightDisplayColor() {
      sprmgba a;
      return (a = this.spr_u203B__u2157_/* $VF was: spr※⅗ */(this.getFirstRowIndex(), this.getFirstColumnIndex() + 1, 0)) == null ? null : a.spr_u25A9__u322D__u20DF_/* $VF was: spr▩㈭⃟ */();
   }

   public Cell spr_u253C__u2157_/* $VF was: spr┼⅗ */() {
      Cell a;
      return (a = this.spr_u00AC_
                  .spr_u322C__u20DD__u3004_/* $VF was: spr㈬⃝〄 */(this.spr_u00AC_.spr_u201D__u3028_/* $VF was: spr”〨 */(this.spr_u00AC_.spr_u2589__u3028_/* $VF was: spr▉〨 */(this.spr_u250B__u2157_/* $VF was: spr┋⅗ */()))))
               .spr_u2042_
            == null
         ? a
         : a.spr_u2042_;
   }

   public double getMinimalHeight() {
      int a = this.getFirstRowIndex();
      sprdgca sprdgca = this.spr_uFEFF__u2014_.spr_u2020_;
      double d0 = 0.0;

      int ax;
      for (int k = ax = 0; k < this.spr_u00AE_; k = ax) {
         TableRow tablerow = sprdgca.getTableRows().get(a + ax);
         ax++;
         d0 += tablerow.spr_u2019__u3028_/* $VF was: spr’〨 */();
      }

      return d0;
   }

   public double getHeight() {
      try {
         this.spr_u3004__u2557_/* $VF was: spr〄╗ */().spr_u06E9__u2540_/* $VF was: spr۩╀ */();
      } catch (Exception exception) {
         exception.printStackTrace();
         return this.spr_u3028__u2157_/* $VF was: spr〨⅗ */().spr_u250B__u2157_/* $VF was: spr┋⅗ */() - this.spr_u250B__u2157_/* $VF was: spr┋⅗ */();
      }

      return this.spr_u3028__u2157_/* $VF was: spr〨⅗ */().spr_u250B__u2157_/* $VF was: spr┋⅗ */() - this.spr_u250B__u2157_/* $VF was: spr┋⅗ */();
   }

   public ArrayList<ArrayList<Integer>> spr_u253B__u2157_/* $VF was: spr┻⅗ */(int i, int j) throws Exception {
      ArrayList arraylist = new ArrayList();

      int a;
      for (int i4 = a = 0; i4 < this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().getCount(); i4 = a) {
         ArrayList arraylist1 = new ArrayList();

         int ax;
         for (int j2 = ax = 0; j2 < this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getColumnsList().getCount(); j2 = ax) {
            Cell cell1 = (Cell)((CellCollection)this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().get(a)).spr_u203C_.get(ax);
            arraylist1.add(cell1.spr_u2031_);
            ax++;
            cell1.spr_u2031_ = 1;
         }

         a++;
         arraylist.add(arraylist1);
      }

      if (i <= 0) {
         throw new sprquha(sprbme.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001d%\u0018j\f%\u001a$\u001bj\u0002?\u001c>O(\nj\b8\n+\u001b/\u001dj\u001b\"\u000e$Oz"));
      }

      if (i == 1) {
         return arraylist;
      }

      a = this.getFirstRowIndex();
      int i1 = this.getFirstColumnIndex();

      int j1;
      for (int k2 = j1 = 0; k2 < this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().getCount(); k2 = ++j1) {
         Cell cell5;
         Cell cell2 = (cell5 = (Cell)this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getColumnsList().get(i1).spr_u203C_.get(j1)).spr_u252C__u2157_/* $VF was: spr┬⅗ */();
         if (j1 < a || j1 > a + j - 1) {
            if (cell2 == null
               || (Integer)((ArrayList)arraylist.get(cell2.getFirstRowIndex())).get(cell2.getFirstColumnIndex()) + cell2.getFirstColumnIndex()
                  <= cell5.getFirstColumnIndex()
               || cell2.getFirstRowIndex() + cell2.getRowSpan() <= cell5.getFirstRowIndex()) {
               ((ArrayList)arraylist.get(j1)).set(i1, (Integer)((ArrayList)arraylist.get(j1)).get(i1) + (i - 1));
            } else if (cell2.getFirstColumnIndex() != this.getFirstColumnIndex()) {
               ((ArrayList)arraylist.get(cell2.getFirstRowIndex()))
                  .set(cell2.getFirstColumnIndex(), (Integer)((ArrayList)arraylist.get(cell2.getFirstRowIndex())).get(cell2.getFirstColumnIndex()) + (i - 1));
            }
         }
      }

      for (int l2 = j1 = 0; l2 < i - 1; l2 = ++j1) {
         TableColumn tablecolumn = new TableColumn(this.spr_u3004__u2557_/* $VF was: spr〄╗ */());

         int k1;
         for (int i3 = k1 = 0; i3 < this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getColumnsList().get(0).spr_u203C_.size(); i3 = k1) {
            Cell cell3 = new Cell(this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().get(k1), tablecolumn);
            k1++;
            tablecolumn.spr_u203C_.add(cell3);
         }

         if (i1 + 1 < this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getColumnsList().getCount()) {
            this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getColumnsList().spr_u2503__u3027_/* $VF was: spr┃〧 */(i1 + 1, tablecolumn, false);
         } else {
            this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getColumnsList().add(tablecolumn);
         }

         new ArrayList();

         int i2;
         for (int j3 = i2 = 0; j3 < this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getTableRows().getCount(); j3 = i2) {
            ArrayList arraylist2 = (ArrayList)arraylist.get(i2);
            int j4 = i1 + 1;
            i2++;
            arraylist2.add(j4, 1);
         }

         for (int k3 = i2 = 0; k3 < this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getColumnsList().get(i1 + 1).spr_u203C_.size(); k3 = i2) {
            Cell ax = (Cell)this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getColumnsList().get(i1 + 1).spr_u203C_.get(i2);
            ax.spr_u2031_ = ax.spr_u00AE_ = 1;
            ax.spr_u2042_ = null;
            i2++;
            ax.getTextFrame().setText("");
         }
      }

      double d0 = this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getColumnsList().get(this.getFirstColumnIndex()).getWidth();

      int l1;
      for (int l3 = l1 = 0; l3 < i; l3 = l1) {
         TableColumn tablecolumn1 = this.spr_u3004__u2557_/* $VF was: spr〄╗ */().getColumnsList().get(l1 + this.getFirstColumnIndex());
         l1++;
         tablecolumn1.setWidth(d0 / i);
      }

      return arraylist;
   }

   public void setMarginTop(double d0) {
      this.spr_u201D_ = d0;
   }

   public TableRow spr_u322E__u20DE__u2157_/* $VF was: spr㈮⃞⅗ */() {
      return this.spr_uFEFF__u2014_;
   }

   public ColorFormat spr_u2551__u2157_/* $VF was: spr║⅗ */() {
      if (this.getTextFrame().getTextRange().getFill().getFillType() == FillFormatType.UN_DEFINED) {
         this.spr_u2515__u2158_/* $VF was: spr┕⅘ */();
      }

      return this.spr_u2013_;
   }

   public TextLineFormat getBorderDiagonalDown() {
      return this.spr_u2046_;
   }

   public TextHorizontalOverflowType spr_u2582__u2543_/* $VF was: spr▂╃ */() {
      return this.spr_u2020_;
   }

   static {
      String[] astring = new String[2];
      boolean flag = true;
      astring[0] = "overflow";
      astring[1] = "clip";
      spr_u2023_ = new sprvqz(astring);
   }

   public void setMarginBottom(double d0) {
      this.spr_u2021_ = d0;
   }

   public void spr_u2595__u2157_/* $VF was: spr▕⅗ */() {
      this.getFillFormat().getPictureFill().setFillType(PictureFillType.TILE);
      this.getFillFormat().getPictureFill().setHorizontalOffset(-this.spr_u2242__u2158_/* $VF was: spr≂⅘ */());
      this.getFillFormat().getPictureFill().setVerticalOffset(-this.spr_u250B__u2157_/* $VF was: spr┋⅗ */());
   }

   public TextLineFormat getBorderLeft() {
      return this.spr_u2018_;
   }

   private void spr_u2505__u2157_(sprxbca textFrame) {
      String fontName = "";
      byte[] fontFlags = new byte[1];
      spraeca context = new spraeca(this.getSlide(), new spralq(), new sprjhca());
      if (textFrame.spr_u2326_ == null) {
         try {
            textFrame.spr_u25A8__u3028_(0.0F, 0.0F, null, context);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      sprnhca fontResolver = this.spr_uFE3C_.spr_u2326_;
      if (fontResolver != null) {
         fontName = fontResolver.spr_u2540__u3028_(textFrame.getTextRange(), fontFlags);
         textFrame.getTextRange().setDefaultLatinFont(new TextFont(fontName));
      }
   }

   public ITextFrameProperties getTextFrame() {
      if (this.spr_uFE3C_.getTextRange() != null && this.spr_uFE3C_.getTextRange().getLatinFont() == null) {
         this.spr_u2505__u2157_/* $VF was: spr┅⅗ */(this.spr_uFE3C_);
      }

      return this.spr_uFE3C_;
   }

   public Cell spr_u252C__u2157_/* $VF was: spr┬⅗ */() {
      return this.spr_u2042_;
   }

   public int getFirstColumnIndex() {
      return this.spr_uFEFF__u2014_.spr_u2589__u3028_/* $VF was: spr▉〨 */(this.spr_u2242__u2158_/* $VF was: spr≂⅘ */());
   }

   @Override
   public Presentation getPresentation() {
      return this.spr_uFEFF__u2014_.getPresentation();
   }

   private sprmgba spr_u203B__u2157_(int i, int j, int k) {
      sprmgba[][][][] records = new sprmgba[1][][][];
      sprybba[][][] rows = new sprybba[1][][];
      sprsxba[][][] cells = new sprsxba[1][][];
      try {
         this.spr_u3004__u2557_().spr_u233C__u2153_(new sprqgp(), (spraeca)null, records, rows, cells);
         return records[0][i][j][k];
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   private void spr_u2515__u2158_() {
      FillFormat a = this.getFillFormat();
      boolean active = true;
      sprigca style;
      if (this.spr_u3004__u2557_().spr_u2019_ != sprlzia.spr_u2026_ && (style = ((_Presentation)this.getPresentation()).spr_u2031_.spr_u233B_.spr_u233A__u3028_(this.spr_u3004__u2557_().spr_u2019_)) != null) {
         int rowOffset = 0;
         int columnOffset = 0;
         a = style.spr_u2018_.spr_u2019_.spr_u2031_;
         this.spr_u2013_ = style.spr_u00A9_.spr_u2018_;
         if (this.spr_u3004__u2557_().getFirstRow()) {
            int var10000 = this.getFirstRowIndex();
            ++rowOffset;
            if (var10000 == 0 && active) {
               if (this.getFillFormat().getFillType() == FillFormatType.UN_DEFINED && style.spr_u2013_.spr_u2019_.spr_u2031_.getFillType() != FillFormatType.UN_DEFINED) {
                  a = style.spr_u2013_.spr_u2019_.spr_u2031_;
                  this.spr_u203B_ = this.spr_u224C__u2158_(a, style);
               }

               if (this.getTextFrame().getTextRange().getFill().getFillType() == FillFormatType.UN_DEFINED && style.spr_u224B_.spr_u2018_.getColorType() != ColorType.NONE) {
                  this.spr_u2013_ = style.spr_u224B_.spr_u2018_;
               }

               active = false;
            }
         }

         if (this.spr_u3004__u2557_().getHorizontalBanding() && this.getFirstRowIndex() >= rowOffset && this.getFirstRowIndex() < this.spr_u00AC_.getCount() && active) {
            Cell var10;
            label169: {
               if ((this.getFirstRowIndex() + 1 + rowOffset) % 2 == 1) {
                  if (this.getFillFormat().getFillType() == FillFormatType.UN_DEFINED && style.spr_u00B6_.spr_u2019_.spr_u2031_.getFillType() != FillFormatType.UN_DEFINED) {
                     a = style.spr_u00B6_.spr_u2019_.spr_u2031_;
                  }

                  if (this.getTextFrame().getTextRange().getFill().getFillType() == FillFormatType.UN_DEFINED && style.spr_u232C_.spr_u2018_.getColorType() != ColorType.NONE) {
                     var10 = this;
                     this.spr_u2013_ = style.spr_u232C_.spr_u2018_;
                     break label169;
                  }
               } else {
                  if (this.getFillFormat().getFillType() == FillFormatType.UN_DEFINED && style.spr_u00AC_.spr_u2019_.spr_u2031_.getFillType() != FillFormatType.UN_DEFINED) {
                     a = style.spr_u00AC_.spr_u2019_.spr_u2031_;
                  }

                  if (this.getTextFrame().getTextRange().getFill().getFillType() == FillFormatType.UN_DEFINED && style.spr_u00AE_.spr_u2018_.getColorType() != ColorType.NONE) {
                     this.spr_u2013_ = style.spr_u00AE_.spr_u2018_;
                  }
               }

               var10 = this;
            }

            var10.spr_u203B_ = this.spr_u224C__u2158_(a, style);
            active = false;
         }

         if (this.spr_u3004__u2557_().getFirstCol()) {
            int var11 = this.getFirstColumnIndex();
            ++columnOffset;
            if (var11 == 0 && active) {
               if (this.getFillFormat().getFillType() == FillFormatType.UN_DEFINED && style.spr_u2122_.spr_u2019_.spr_u2031_.getFillType() != FillFormatType.UN_DEFINED) {
                  a = style.spr_u2122_.spr_u2019_.spr_u2031_;
                  this.spr_u203B_ = this.spr_u224C__u2158_(a, style);
               }

               if (this.getTextFrame().getTextRange().getFill().getFillType() == FillFormatType.UN_DEFINED && style.spr_u222E_.spr_u2018_.getColorType() != ColorType.NONE) {
                  this.spr_u2013_ = style.spr_u222E_.spr_u2018_;
               }

               active = false;
            }
         }

         if (this.spr_u3004__u2557_().getVerticalBanding() && this.getFirstColumnIndex() >= columnOffset && this.getFirstColumnIndex() < this.spr_uFEFF__u2014_.getCount() && active) {
            Cell var12;
            label151: {
               if ((this.getFirstColumnIndex() + 1 + columnOffset) % 2 == 1) {
                  if (this.getFillFormat().getFillType() == FillFormatType.UN_DEFINED && style.spr_u224C_.spr_u2019_.spr_u2031_.getFillType() != FillFormatType.UN_DEFINED) {
                     a = style.spr_u224C_.spr_u2019_.spr_u2031_;
                  }

                  if (this.getTextFrame().getTextRange().getFill().getFillType() == FillFormatType.UN_DEFINED && style.spr_u232D_.spr_u2018_.getColorType() != ColorType.NONE) {
                     var12 = this;
                     this.spr_u2013_ = style.spr_u232D_.spr_u2018_;
                     break label151;
                  }
               } else {
                  if (this.getFillFormat().getFillType() == FillFormatType.UN_DEFINED && style.spr_u2020_.spr_u2019_.spr_u2031_.getFillType() != FillFormatType.UN_DEFINED) {
                     a = style.spr_u2020_.spr_u2019_.spr_u2031_;
                  }

                  if (this.getTextFrame().getTextRange().getFill().getFillType() == FillFormatType.UN_DEFINED && style.spr_uFE34_.spr_u2018_.getColorType() != ColorType.NONE) {
                     this.spr_u2013_ = style.spr_uFE34_.spr_u2018_;
                  }
               }

               var12 = this;
            }

            var12.spr_u203B_ = this.spr_u224C__u2158_(a, style);
            active = false;
         }

         if (this.spr_u3004__u2557_().getLastRow() && this.getFirstRowIndex() == this.spr_u00AC_.getCount() - 1 && active) {
            if (this.getFillFormat().getFillType() == FillFormatType.UN_DEFINED && style.spr_u2022_.spr_u2019_.spr_u2031_.getFillType() != FillFormatType.UN_DEFINED) {
               a = style.spr_u2022_.spr_u2019_.spr_u2031_;
               this.spr_u203B_ = this.spr_u224C__u2158_(a, style);
            }

            if (this.getTextFrame().getTextRange().getFill().getFillType() == FillFormatType.UN_DEFINED && style.spr_u2021_.spr_u2018_.getColorType() != ColorType.NONE) {
               this.spr_u2013_ = style.spr_u2021_.spr_u2018_;
            }

            active = false;
         }

         if (this.spr_u3004__u2557_().getLastCol() && this.getFirstColumnIndex() == this.spr_uFEFF__u2014_.getCount() - 1 && active) {
            if (this.getFillFormat().getFillType() == FillFormatType.UN_DEFINED && style.spr_uFEFF__u2014_.spr_u2019_.spr_u2031_.getFillType() != FillFormatType.UN_DEFINED) {
               a = style.spr_uFEFF__u2014_.spr_u2019_.spr_u2031_;
               this.spr_u203B_ = this.spr_u224C__u2158_(a, style);
            }

            if (this.getTextFrame().getTextRange().getFill().getFillType() == FillFormatType.UN_DEFINED && style.spr_u203B_.spr_u2018_.getColorType() != ColorType.NONE) {
               this.spr_u2013_ = style.spr_u203B_.spr_u2018_;
            }

            active = false;
         }
      }

   }
   private sprmqja spr_u224C__u2158_(FillFormat fillFormat, sprigca tableStyle) {
      sprmqja baseColor = sprmqja.spr_u2020__u233E__uFEFF__u2014_(0, sprmqja.spr_u252C__u25A1_());
      sprmqja backgroundColor = sprmqja.spr_u2020__u233E__uFEFF__u2014_(0, sprmqja.spr_u252C__u25A1_());
      if (fillFormat.getFillType() == FillFormatType.SOLID) {
         if (fillFormat.getSolidColor().getColorType() == ColorType.RGB) {
            baseColor = fillFormat.getSolidColor().spr_u2121__u2539_();
         } else if (fillFormat.getSolidColor().getColorType() == ColorType.SCHEME) {
            baseColor = this.getSlide().getTheme().getColorScheme()
               .spr_u21C6__u253B_(fillFormat.getSolidColor().getSchemeColor().toString().toLowerCase().replaceAll("_", ""))
               .spr_u2121__u2539_();
         }

         sprodr modifier = new sprodr(baseColor);
         fillFormat.getSolidColor().spr_u2122__u2557_().spr_u257D__u253B_(modifier);
         baseColor = modifier.spr_u224C__u00B6_();
      }

      sprjzba styleColor = tableStyle.spr_u2030_.spr_u2031_;
      if (styleColor.spr_u2026_.getColorType() != ColorType.NONE) {
         if (styleColor.spr_u2026_.getColorType() == ColorType.SCHEME) {
            backgroundColor = this.getSlide().getTheme().getColorScheme()
               .spr_u21C6__u253B_(styleColor.spr_u2026_.getSchemeColor().toString().toLowerCase())
               .spr_u2121__u2539_();
         } else if (styleColor.spr_u2026_.getColorType() == ColorType.RGB) {
            backgroundColor = styleColor.spr_u2026_.spr_u2121__u2539_();
         }

         int red = baseColor.spr_u2557__uFE3C_() * baseColor.spr_u2026__u00A9_() / 255
            + backgroundColor.spr_u2557__uFE3C_() * (255 - baseColor.spr_u2026__u00A9_()) / 255;
         int green = baseColor.spr_u2584__u2020_() * baseColor.spr_u2026__u00A9_() / 255
            + backgroundColor.spr_u2584__u2020_() * (255 - baseColor.spr_u2026__u00A9_()) / 255;
         int blue = baseColor.spr_u2512__u00AC_() * baseColor.spr_u2026__u00A9_() / 255
            + backgroundColor.spr_u2512__u00AC_() * (255 - baseColor.spr_u2026__u00A9_()) / 255;
         baseColor = sprmqja.spr_u2581__u2528_(red, green, blue);
      }

      return baseColor;
   }

}
