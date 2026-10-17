package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.FontAlignmentType;
import com.spire.presentation.NumberedBulletStyle;
import com.spire.presentation.PictureShape;
import com.spire.presentation.PortionFormatEx;
import com.spire.presentation.TabAlignmentType;
import com.spire.presentation.TabStop;
import com.spire.presentation.TextAlignmentType;
import com.spire.presentation.TextBulletType;
import com.spire.presentation.TextFont;
import com.spire.presentation.TriState;
import com.spire.presentation.collections.ParagraphCollection;
import com.spire.presentation.collections.TabStopCollection;
import com.spire.presentation.drawing.ColorFormat;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprtmz {
   public NumberedBulletStyle spr_u2326_;
   public static sprvqz spr_u2243_;
   public TextAlignmentType spr_u2327_;
   public static String[] spr_u232B_;
   public TextBulletType spr_u2339_;
   public ColorFormat spr_u21A0_;
   public TabStopCollection spr_u233B_;
   public TriState spr_u224C_;
   public double spr_u232D_;
   public static String[] spr_u222E_;
   public static String[] spr_u232C_;
   private static final sprusca spr_u224B_;
   public double spr_uFE34_;
   public float spr_u2042_;
   public short spr_u2030_ = -1;
   public static String[] spr_uFE3C_;
   public FontAlignmentType spr_u2023_;
   public TriState spr_u2013_;
   public static String[] spr_uFEFF__u2014_;
   public double spr_u00AC_;
   public static String[] spr_uFE3B_;
   public TriState spr_u203B_;
   public static sprvqz spr_u00A7_;
   public short spr_u2046_ = -1;
   public char spr_u2122_;
   public float spr_u2021_;
   public TriState spr_u2022_;
   public float spr_u00AE_;
   public PictureShape spr_u00A9_;
   public double spr_u2019_;
   public TextFont spr_u00B6_;
   public PortionFormatEx spr_u201C_;
   public TriState spr_u2018_;
   public static String[] spr_u2020_;
   public float spr_u2026_;
   public static sprvqz spr_u203C_;
   public TriState spr_u201D_ = TriState.NULL;
   public short spr_u2031_;

   public void spr_u252F__u2591_/* $VF was: spr┯░ */(short i) {
      this.spr_u2046_ = (short)i;
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) throws DocumentEditException {
      if (sprhfr == null) {
         try {
            this.spr_u21A0_ = new ColorFormat(null);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      } else {
         String s = "http://schemas.openxmlformats.org/drawingml/2006/main";
         sprtmz sprtmz;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprhfr.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), spr_u232B_[0])) {
            sprtmz = this;
            this.spr_u2030_ = 0;
         } else if (sprhfr.spr_u25A7__u253B_/* $VF was: spr▧┻ */().startsWith("lvl")) {
            this.spr_u2030_ = (short)(sprhfr.spr_u25A7__u253B_/* $VF was: spr▧┻ */().charAt(4) - '0');
            sprtmz = this;
         } else {
            this.spr_u2030_ = -1;
            sprtmz = this;
         }

         sprtmz.spr_u2046_ = (short)sprhfr.spr_u251F__u253B_/* $VF was: spr┟┻ */("lvl", "", -1);
         this.spr_u00AE_ = this.spr_u21A1__u2591_/* $VF was: spr↡░ */(sprhfr, 0);
         this.spr_u2026_ = this.spr_u21A1__u2591_/* $VF was: spr↡░ */(sprhfr, 1);
         this.spr_u2021_ = this.spr_u21A1__u2591_/* $VF was: spr↡░ */(sprhfr, 2);
         sprhfr sprhfrx;
         sprhfr sprhfrxx;
         if ((sprhfrx = sprhfr.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u2020_, s)) == null) {
            sprhfrxx = sprhfr;
            this.spr_u201D_ = TriState.NULL;
         } else if ("buClrTx".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            this.spr_u201D_ = TriState.FALSE;
            sprhfrxx = sprhfr;
         } else {
            label133: {
               this.spr_u201D_ = TriState.TRUE;

               try {
                  this.spr_u21A0_ = ColorFormat.spr_u2515__u2557_/* $VF was: spr┕╗ */(sprhfrx, null);
               } catch (Exception exception1) {
                  sprhfrxx = sprhfr;
                  exception1.printStackTrace();
                  break label133;
               }

               sprhfrxx = sprhfr;
            }
         }

         sprhfr sprhfrxxx;
         if ((sprhfrx = sprhfrxx.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_uFE3B_, s)) == null) {
            sprhfrxxx = sprhfr;
            this.spr_u2022_ = TriState.NULL;
         } else {
            if (!"buFont".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
               this.spr_u2022_ = TriState.FALSE;
            } else {
               this.spr_u2022_ = TriState.TRUE;
               sprnkz sprnkz = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprhfrx, sprnkz.class);
               sprntga sprntga = sprhfrx.spr_u2042_/* $VF was: spr⁂ */();
               if (sprnkz != null) {
                  this.spr_u00B6_ = sprnkz.spr_u2022__u250D_/* $VF was: spr•┍ */();
               } else {
                  Iterator ax;
                  Iterator iterator2 = ax = sprntga.iterator();

                  while (iterator2.hasNext()) {
                     sprsuga sprsuga = (sprsuga)ax.next();
                     sprnkz = new sprnkz(
                        sprhfrx.spr_u258D__u250F_/* $VF was: spr▍┏ */(),
                        sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */(),
                        sprhfrx.spr_u25A0__u250E_/* $VF was: spr■┎ */(),
                        sprhfrx.spr_u25D0__u253A_/* $VF was: spr◐┺ */()
                     );
                     iterator2 = ax;
                     sprnkz.spr_u252E__u253B_/* $VF was: spr┮┻ */(
                        sprsuga.spr_u25A7__u253B_/* $VF was: spr▧┻ */(), sprsuga.spr_u25A0__u250E_/* $VF was: spr■┎ */(), sprsuga.spr_u2540_/* $VF was: spr╀ */()
                     );
                  }

                  sprnkz.spr_u2515__u253B_/* $VF was: spr┕┻ */();
                  this.spr_u00B6_ = sprnkz.spr_u2022__u250D_/* $VF was: spr•┍ */();
               }
            }

            sprhfrxxx = sprhfr;
         }

         sprhfr sprhfrxxxx;
         if ((sprhfrx = sprhfrxxx.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_u222E_, s)) == null) {
            sprhfrxxxx = sprhfr;
            this.spr_u2042_ = Float.NaN;
         } else if ("buSzPct".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            sprhfrxxxx = sprhfr;
            this.spr_u2042_ = sprhfrx.spr_u2511__u253B_/* $VF was: spr┑┻ */("val", "", 100.0F);
         } else if ("buSzPts".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            this.spr_u2042_ = -sprhfrx.spr_u2588__u253B_/* $VF was: spr█┻ */("val", "", 10.0F);
            sprhfrxxxx = sprhfr;
         } else {
            this.spr_u2042_ = 100.0F;
            sprhfrxxxx = sprhfr;
         }

         sprhfr sprhfrxxxxx;
         if ((sprhfrx = sprhfrxxxx.spr_u2501__u253B_/* $VF was: spr━┻ */(spr_uFE3C_, s)) == null) {
            sprhfrxxxxx = sprhfr;
            this.spr_u2339_ = TextBulletType.UN_DEFINED;
         } else if ("buNone".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            sprhfrxxxxx = sprhfr;
            this.spr_u2339_ = TextBulletType.NONE;
         } else if ("buChar".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            sprhfrxxxxx = sprhfr;
            this.spr_u2339_ = TextBulletType.SYMBOL;
            this.spr_u2122_ = sprhfrx.spr_u258A__u253B_/* $VF was: spr▊┻ */("char", "", sprbzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("2qToTo")).charAt(0);
         } else if ("buAutoNum".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
            sprhfrxxxxx = sprhfr;
            this.spr_u2339_ = TextBulletType.NUMBERED;
            this.spr_u2326_ = NumberedBulletStyle.getNumberedBulletStyleFromValue(sprhfrx.spr_u2102__u253B_/* $VF was: sprℂ┻ */(spr_u203C_, "type", "", "alphaLcPeriod"));
            this.spr_u2031_ = (short)sprhfrx.spr_u251F__u253B_/* $VF was: spr┟┻ */("startAt", "", -1);
         } else {
            if ("buBlip".equals(sprhfrx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
               this.spr_u2339_ = TextBulletType.PICTURE;
               sprhfr sprhfrxxxxxx = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("blip", s);
               this.spr_u00A9_ = new PictureShape(sprhfrxxxxxx, null);
            }

            sprhfrxxxxx = sprhfr;
         }

         sprhfr sprhfrxxxxxx;
         if ((sprhfrxxxxxx = sprhfrxxxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("tabLst", s)) != null) {
            this.spr_u233B_.clear();
            Iterator iterator1 = sprhfrxxxxxx.iterator();

            while (iterator1.hasNext()) {
               sprhfr sprhfrxxxxxxx;
               if ((sprhfrxxxxxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator1.next(), sprhfr.class)) != null
                  && "tab".equals(sprhfrxxxxxxx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                  this.spr_u233B_
                     .append(
                        new TabStop(
                           sprhfrxxxxxxx.spr_u2023__u253B_/* $VF was: spr‣┻ */("pos", "", 0.0),
                           TabAlignmentType.getTabAlignmentTypeFromValue(sprhfrxxxxxxx.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u00A7_, "algn", "", 0))
                        )
                     );
               }
            }
         }

         if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("defRPr", s)) != null) {
            this.spr_u201C_ = new PortionFormatEx();
            ParagraphCollection.spr_u215E__u3004_/* $VF was: spr⅞〄 */(sprhfrx, this.spr_u201C_);
         }

         String s1;
         if ((s1 = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("algn", "", null)) == null) {
            sprtmz = this;
            this.spr_u2327_ = TextAlignmentType.NONE;
         } else {
            switch (spr_u224B_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(s1)) {
               case 0:
                  sprtmz = this;


                  this.spr_u2327_ = TextAlignmentType.CENTER;
                  break;
               case 1:
               default:
                  sprtmz = this;
                  this.spr_u2327_ = TextAlignmentType.LEFT;
                  break;
               case 2:
                  sprtmz = this;
                  this.spr_u2327_ = TextAlignmentType.RIGHT;
                  break;
               case 3:
                  sprtmz = this;
                  this.spr_u2327_ = TextAlignmentType.JUSTIFY;
                  break;
               case 4:
                  sprtmz = this;
                  this.spr_u2327_ = TextAlignmentType.DISTRIBUTED;
            }
         }

         sprtmz.spr_uFE34_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("marL", "", Double.NaN);
         this.spr_u232D_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("marR", "", Double.NaN);
         this.spr_u2019_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("indent", "", Double.NaN);
         this.spr_u00AC_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("defTabSz", "", Double.NaN);
         this.spr_u2023_ = FontAlignmentType.getFontAlignmentTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2243_, "fontAlgn", "", FontAlignmentType.NONE.getValue()));
         this.spr_u224C_ = sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("rtl", "");
         this.spr_u2018_ = sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("eaLnBrk", "");
         this.spr_u2013_ = sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("latinLnBrk", "");
         this.spr_u203B_ = sprhfr.spr_u251D__u253B_/* $VF was: spr┝┻ */("hangingPunct", "");
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String a;
      sprtmz sprtmz;
      label114: {
         sprhfr.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
         a = "http://schemas.openxmlformats.org/drawingml/2006/main";
         this.spr_u258D__u2590_/* $VF was: spr▍▐ */(sprhfr, 0, this.spr_u00AE_);
         this.spr_u258D__u2590_/* $VF was: spr▍▐ */(sprhfr, 1, this.spr_u2026_);
         this.spr_u258D__u2590_/* $VF was: spr▍▐ */(sprhfr, 2, this.spr_u2021_);
         if (this.spr_u201D_ == TriState.TRUE) {
            if (this.spr_u21A0_.spr_u2522__u2547_/* $VF was: spr┢╇ */() != sprgfr.spr_u2018_) {
               sprtmz = this;
               this.spr_u21A0_.spr_u2521__u2557_/* $VF was: spr┡╗ */(sprhfr, "buClr", true);
               break label114;
            }
         } else if (this.spr_u201D_ == TriState.FALSE) {
            sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("buClrTx", a);
         }

         sprtmz = this;
      }

      label109: {
         if (!Float.isNaN(sprtmz.spr_u2042_)) {
            String s1 = "buSzTx";
            sprhfr sprhfrx;
            if (this.spr_u2042_ >= 0.0F && this.spr_u2042_ != 100.0F) {
               s1 = "buSzPct";
               sprhfrx = sprhfr;
            } else {
               if (this.spr_u2042_ < 0.0F) {
                  s1 = "buSzPts";
               }

               sprhfrx = sprhfr;
            }

            sprhfr sprhfrxx = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */(s1, a);
            if (this.spr_u2042_ != 100.0F) {
               if (this.spr_u2042_ >= 0.0F) {
                  sprtmz = this;
                  sprhfrxx.spr_u258D__u253A_/* $VF was: spr▍┺ */("val", "", spraqaa.spr_u3027__u253A_/* $VF was: spr〧┺ */(this.spr_u2042_, 25.0F, 400.0F));
                  break label109;
               }

               if (this.spr_u2042_ < 0.0F) {
                  sprhfrxx.spr_u2159__u253A_/* $VF was: spr⅙┺ */("val", "", spraqaa.spr_u3027__u253A_/* $VF was: spr〧┺ */(-this.spr_u2042_, 1.0F, 1000.0F));
               }
            }
         }

         sprtmz = this;
      }

      if (sprtmz.spr_u2022_ == TriState.TRUE) {
         sprhfr sprhfrx;
         sprnkz sprnkz = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("buFont", a), sprnkz.class);
         if (this.spr_u00B6_ != null) {
            if (sprnkz != null) {
               sprnkz.spr_u250B__u2591_/* $VF was: spr┋░ */(this.spr_u00B6_);
            }

            this.spr_u00B6_.spr_u2120__u2539_/* $VF was: spr℠┹ */(sprhfrx);
         }
      } else if (this.spr_u2022_ == TriState.FALSE) {
         sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("buFontTx", a);
      }

      label96: {
         if (this.spr_u2339_ != TextBulletType.UN_DEFINED) {
            switch (sprrhz.spr_u201D_[this.spr_u2339_.ordinal()]) {
               case 1:

                  sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("buNone", a);
                  sprtmz = this;
                  break label96;
               case 2:
                  sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("buChar", a);
                  sprtmz = this;
                  sprhfrx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("char", Character.toString(this.spr_u2122_));
                  break label96;
               case 3:
                  sprhfr sprhfrxx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("buAutoNum", a);
                  sprtmz = this;
                  sprhfrxx.spr_u25CD__u253B_/* $VF was: spr◍┻ */(spr_u203C_, "type", "", this.spr_u2326_.getValue());
                  sprhfrxx.spr_u2593__u253A_/* $VF was: spr▓┺ */("startAt", "", this.spr_u2031_, -1);
                  break label96;
               case 4:
                  sprhfr sprhfrxxx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("buBlip", a);
                  if (this.spr_u00A9_ != null) {
                     this.spr_u00A9_.spr_u251C__u3020_/* $VF was: spr├〠 */(sprhfrxxx, "blip");
                  }
            }
         }

         sprtmz = this;
      }

      if (sprtmz.spr_u233B_.size() > 0) {
         sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("tabLst", a);
         int j = Math.min(this.spr_u233B_.getCount(), 32);

         int ax;
         for (int k = ax = 0; k < this.spr_u233B_.getCount(); k = ax) {
            sprhfr sprhfrxx = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("tab", a);
            sprhfrxx.spr_u322F__u20E0__u253A_/* $VF was: spr㈯⃠┺ */("pos", "", this.spr_u233B_.get(ax).getPosition());
            sprvqz sprvqz = spr_u00A7_;
            TabStop tabstop = this.spr_u233B_.get(ax);
            ax++;
            sprhfrxx.spr_u25CD__u253B_/* $VF was: spr◍┻ */(sprvqz, "algn", "", tabstop.getAlignment().getValue());
         }
      }

      if (this.spr_u201C_ != null) {
         ParagraphCollection.spr_u2102__u3004_/* $VF was: sprℂ〄 */(this.spr_u201C_, sprhfr, "defRPr", false);
      }

      sprhfr.spr_u2550__u253B_/* $VF was: spr═┻ */("marL", "", spraqaa.spr_u2327__u253B_/* $VF was: spr⌧┻ */(this.spr_uFE34_, 0.0, 4032.0), Double.NaN);
      sprhfr.spr_u2550__u253B_/* $VF was: spr═┻ */("marR", "", spraqaa.spr_u2327__u253B_/* $VF was: spr⌧┻ */(this.spr_u232D_, 0.0, 4032.0), Double.NaN);
      sprhfr.spr_u2593__u253A_/* $VF was: spr▓┺ */("lvl", "", spraqaa.spr_u2582__u253A_/* $VF was: spr▂┺ */(this.spr_u2046_, -1, 8), -1);
      sprhfr.spr_u2550__u253B_/* $VF was: spr═┻ */("indent", "", spraqaa.spr_u2327__u253B_/* $VF was: spr⌧┻ */(this.spr_u2019_, -4032.0, 4032.0), Double.NaN);
      String s2 = null;
      sprhfr sprhfrx;
      switch (sprrhz.spr_u2031_[this.spr_u2327_.ordinal()]) {
         case 2:

            s2 = "ctr";
            sprhfrx = sprhfr;
            break;
         case 3:
            s2 = "l";
            sprhfrx = sprhfr;
            break;
         case 4:
            s2 = "r";
            sprhfrx = sprhfr;
            break;
         case 5:
            s2 = "just";
            sprhfrx = sprhfr;
            break;
         case 6:
            s2 = "dist";
         case 1:
         default:
            sprhfrx = sprhfr;
      }

      sprhfrx.spr_u250F__u253B_/* $VF was: spr┏┻ */("algn", "", s2);
      sprhfr.spr_u2550__u253B_/* $VF was: spr═┻ */("defTabSz", "", spraqaa.spr_u2327__u253B_/* $VF was: spr⌧┻ */(this.spr_u00AC_, 0.0, 4032.0), Double.NaN);
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2243_, "fontAlgn", "", this.spr_u2023_.getValue(), FontAlignmentType.NONE.getValue());
      sprhfr.spr_u3004__u253B_/* $VF was: spr〄┻ */("rtl", "", this.spr_u224C_);
      sprhfr.spr_u3004__u253B_/* $VF was: spr〄┻ */("eaLnBrk", "", this.spr_u2018_);
      sprhfr.spr_u3004__u253B_/* $VF was: spr〄┻ */("latinLnBrk", "", this.spr_u2013_);
      sprhfr.spr_u3004__u253B_/* $VF was: spr〄┻ */("hangingPunct", "", this.spr_u203B_);
   }

   static {
      String[] astring4 = new String[2];
      boolean flag = true;
      astring4[0] = "buClrTx";
      astring4[1] = "buClr";
      spr_u2020_ = astring4;
      astring4 = new String[3];
      flag = true;
      astring4[0] = "buSzTx";
      astring4[1] = "buSzPct";
      astring4[2] = "buSzPts";
      spr_u222E_ = astring4;
      astring4 = new String[4];
      flag = true;
      astring4[0] = "buNone";
      astring4[1] = "buAutoNum";
      astring4[2] = "buChar";
      astring4[3] = "buBlip";
      spr_uFE3C_ = astring4;
      astring4 = new String[2];
      flag = true;
      astring4[0] = "buFont";
      astring4[1] = "buFontTx";
      spr_uFE3B_ = astring4;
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
      spr_uFEFF__u2014_ = astring4;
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
      spr_u203C_ = new sprvqz(astring);
      String[] astring1 = new String[5];
      flag1 = true;
      astring1[0] = "auto";
      astring1[1] = "t";
      astring1[2] = "ctr";
      astring1[3] = "b";
      astring1[4] = "base";
      spr_u2243_ = new sprvqz(astring1);
      String[] astring2 = new String[4];
      flag1 = true;
      astring2[0] = "l";
      astring2[1] = "ctr";
      astring2[2] = "r";
      astring2[3] = "dec";
      spr_u00A7_ = new sprvqz(astring2);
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
      spr_u232B_ = astring4;
      String[] astring3 = new String[5];
      flag1 = true;
      astring3[0] = "ctr";
      astring3[1] = "l";
      astring3[2] = "r";
      astring3[3] = "just";
      astring3[4] = "dist";
      spr_u224B_ = new sprusca(astring3);
   }

   public short spr_u322F__u20E0__u224B_/* $VF was: spr㈯⃠≋ */() {
      return this.spr_u2046_;
   }

   public sprtmz() {
      this.spr_u2022_ = TriState.NULL;
      this.spr_u00B6_ = null;
      this.spr_u2042_ = Float.NaN;
      this.spr_u2339_ = TextBulletType.UN_DEFINED;
      this.spr_u2122_ = '\uffff';
      this.spr_u2031_ = -1;
      this.spr_u233B_ = new TabStopCollection();
      this.spr_u2327_ = TextAlignmentType.NONE;
      this.spr_uFE34_ = Double.NaN;
      this.spr_u232D_ = Double.NaN;
      this.spr_u2019_ = Double.NaN;
      this.spr_u00AC_ = Double.NaN;
      this.spr_u2023_ = FontAlignmentType.NONE;
      this.spr_u224C_ = TriState.NULL;
      this.spr_u2018_ = TriState.NULL;
      this.spr_u2013_ = TriState.NULL;
      this.spr_u203B_ = TriState.NULL;
      this.spr_u00AE_ = Float.NaN;
      this.spr_u2026_ = Float.NaN;
      this.spr_u2021_ = Float.NaN;
      this.spr_u00A9_ = null;
      this.spr_u201C_ = new PortionFormatEx();
   }

   public sprtmz(sprhfr sprhfr) throws DocumentEditException {
      this.spr_u2022_ = TriState.NULL;
      this.spr_u00B6_ = null;
      this.spr_u2042_ = Float.NaN;
      this.spr_u2339_ = TextBulletType.UN_DEFINED;
      this.spr_u2122_ = '\uffff';
      this.spr_u2031_ = -1;
      this.spr_u233B_ = new TabStopCollection();
      this.spr_u2327_ = TextAlignmentType.NONE;
      this.spr_uFE34_ = Double.NaN;
      this.spr_u232D_ = Double.NaN;
      this.spr_u2019_ = Double.NaN;
      this.spr_u00AC_ = Double.NaN;
      this.spr_u2023_ = FontAlignmentType.NONE;
      this.spr_u224C_ = TriState.NULL;
      this.spr_u2018_ = TriState.NULL;
      this.spr_u2013_ = TriState.NULL;
      this.spr_u203B_ = TriState.NULL;
      this.spr_u00AE_ = Float.NaN;
      this.spr_u2026_ = Float.NaN;
      this.spr_u2021_ = Float.NaN;
      this.spr_u00A9_ = null;
      this.spr_u201C_ = new PortionFormatEx();
      this.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr);
   }

   private float spr_u21A1__u2591_(sprhfr source, int index) {
      sprhfr a;
      if ((a = source.spr_u2120__u253A_(spr_u232C_[index], source.spr_u25A0__u250E_())) == null) {
         return Float.NaN;
      } else {
         sprhfr a__local598_17 = a.spr_u2501__u253B_(spr_uFEFF__u2014_, "http://schemas.openxmlformats.org/drawingml/2006/main");
         return "spcPts".equals(a__local598_17.spr_u25A7__u253B_()) ? -a__local598_17.spr_u2588__u253B_("val", "", 12.0F) : a__local598_17.spr_u2511__u253B_("val", "", 100.0F);
      }
   }

   private void spr_u258D__u2590_(sprhfr target, int index, float value) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      if (!Float.isNaN(value)) {
         sprhfr a = target.spr_u25A1__u253B_(spr_u232C_[index], target.spr_u25A0__u250E_());
         if (value >= 24000.0F) {
            value = 0.0F;
         }

         if (value < 0.0F) {
            a.spr_u25A1__u253B_("spcPts", "http://schemas.openxmlformats.org/drawingml/2006/main").spr_u2159__u253A_("val", "", -value);
         } else {
            a.spr_u25A1__u253B_("spcPct", "http://schemas.openxmlformats.org/drawingml/2006/main").spr_u258D__u253A_("val", "", value);
         }
      }
   }
}
