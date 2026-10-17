package com.spire.presentation;

import com.spire.presentation.packages.sprgmz;
import com.spire.presentation.packages.sprgoca;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprjmy;
import com.spire.presentation.packages.sprjpz;
import com.spire.presentation.packages.sprksaa;
import com.spire.presentation.packages.sprojca;
import com.spire.presentation.packages.spronca;
import com.spire.presentation.packages.sprqjy;
import com.spire.presentation.packages.spruuaa;
import com.spire.presentation.packages.sprvqz;
import java.lang.reflect.InvocationTargetException;

public class PlaceholderEx extends PptObject {
   private PlaceholderType spr_u00B6_;
   private boolean spr_u201C_;
   public static sprvqz spr_u2018_;
   private Direction spr_u2020_;
   public static sprvqz spr_u2026_;
   public static sprvqz spr_u203C_;
   private PlaceholderSize spr_u201D_;
   private long spr_u2031_;

   public PlaceholderType getType() {
      return this.spr_u00B6_;
   }

   public static PlaceholderEx spr_u21AE__u2156_/* $VF was: spr↮⅖ */(long i, ActiveSlide activeslide, sprqjy sprqjy, sprksaa sprksaa, sprgoca sprgoca) {
      sprjmy a;
      spruuaa spruuaa = ((i = (a = sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u2326__u25A2_/* $VF was: spr⌦▢ */()).spr_u2517__u258F_/* $VF was: spr┗▏ */()) & 4294967295L) < 8L
         ? com.spire.presentation.packages.spruuaa.spr_u2588__u3181_/* $VF was: spr█ㆁ */(sprgoca.spr_u2020_.spr_u2556__u258F_/* $VF was: spr╖▏ */((int)(i & 4294967295L)))
         : com.spire.presentation.packages.spruuaa.spr_u2588__u3181_/* $VF was: spr█ㆁ */(sprksaa.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u2326__u25A2_/* $VF was: spr⌦▢ */().spr_u2026__u2587_/* $VF was: spr…▇ */());
      if (spruuaa == spruuaa.spr_u2023_) {
         return null;
      }

      PlaceholderEx ax = new PlaceholderEx();
      ax.spr_u2031_ = i;
      PlaceholderType[] aplaceholdertype1 = new PlaceholderType[1];
      boolean flag = true;
      aplaceholdertype1[0] = ax.spr_u00B6_;
      PlaceholderType[] aplaceholdertype = aplaceholdertype1;
      Direction[] adirection1 = new Direction[1];
      flag = true;
      adirection1[0] = ax.spr_u2020_;
      Direction[] adirection = adirection1;
      spronca.spr_u2440__u2155_/* $VF was: spr⑀⅕ */(spruuaa, aplaceholdertype, adirection);
      ax.spr_u00B6_ = aplaceholdertype[0];
      ax.spr_u2020_ = adirection[0];
      ax.spr_u201D_ = PlaceholderSize.getPlaceholderSizeFromValue(a.spr_u2539__u2590_/* $VF was: spr┹▐ */() & 0xFF);
      return ax;
   }

   public void spr_u2122__u2156_/* $VF was: spr™⅖ */(PlaceholderEx placeholderex1) {
      this.spr_u2031_ = placeholderex1.spr_u2031_;
      this.spr_u201D_ = placeholderex1.spr_u201D_;
      this.spr_u00B6_ = placeholderex1.spr_u00B6_;
      this.spr_u2020_ = placeholderex1.spr_u2020_;
      this.spr_u201C_ = placeholderex1.spr_u201C_;
   }

   public PlaceholderEx(sprhfr sprhfr) {
      this.spr_u00B6_ = PlaceholderType.getPlaceholderTypeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2018_, "type", "", spruuaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */()));
      this.spr_u201D_ = PlaceholderSize.getPlaceholderSizeFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u2026_, "sz", "", PlaceholderSize.FULL.getValue()));
      this.spr_u2020_ = Direction.getDirectionFromValue(sprhfr.spr_u2534__u253B_/* $VF was: spr┴┻ */(spr_u203C_, "orient", "", Direction.HORIZONTAL.getValue()));
      this.spr_u2031_ = sprhfr.spr_u252D__u253B_/* $VF was: spr┭┻ */("idx", "", 0L);
      this.spr_u201C_ = sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("hasCustomPrompt", "", false);
   }

   public Direction getOrientation() {
      return this.spr_u2020_;
   }

   public long spr_u00A9__u2156_/* $VF was: spr©⅖ */() {
      return this.spr_u2031_;
   }

   public PlaceholderEx() {
   }

   public void spr_u25CF__u2155_/* $VF was: spr●⅕ */(PlaceholderSize placeholdersize) {
      this.spr_u201D_ = placeholdersize;
   }

   public void spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfr sprhfr) {
      sprhfr sprhfrx = null;

      PlaceholderEx placeholderex1;
      label27: {
         try {
            sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("ph", "http://schemas.openxmlformats.org/presentationml/2006/main");
         } catch (IllegalAccessException illegalaccessexception) {
            placeholderex1 = this;
            illegalaccessexception.printStackTrace();
            break label27;
         } catch (InvocationTargetException invocationtargetexception) {
            placeholderex1 = this;
            invocationtargetexception.printStackTrace();
            break label27;
         } catch (InstantiationException instantiationexception) {
            placeholderex1 = this;
            instantiationexception.printStackTrace();
            break label27;
         }

         placeholderex1 = this;
      }

      if (placeholderex1.spr_u201D_ == null) {
         this.spr_u201D_ = PlaceholderSize.FULL;
      }

      if (this.spr_u2020_ == null) {
         this.spr_u2020_ = Direction.HORIZONTAL;
      }

      sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2018_, "type", "", this.spr_u00B6_.getValue(), spruuaa.spr_u203B_.spr_u2540_/* $VF was: spr╀ */());
      sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u2026_, "sz", "", this.spr_u201D_.getValue(), PlaceholderSize.FULL.getValue());
      sprhfrx.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u203C_, "orient", "", this.spr_u2020_.getValue(), Direction.HORIZONTAL.getValue());
      sprhfrx.spr_u2512__u253B_/* $VF was: spr┒┻ */("idx", "", this.spr_u2031_ & 4294967295L, 0L);
      sprhfrx.spr_u258B__u253A_/* $VF was: spr▋┺ */("hasCustomPrompt", "", this.spr_u201C_, false);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public PlaceholderEx(sprjpz sprjpz, int i) {
      this.spr_u2020_ = Direction.HORIZONTAL;
      this.spr_u201D_ = PlaceholderSize.FULL;
      this.spr_u201C_ = false;
      this.spr_u2031_ = 4294967295L;
      switch (sprojca.spr_u2031_[sprjpz.spr_u253A__u2592_/* $VF was: spr┺▒ */().ordinal()]) {
         case 1:

            this.spr_u00B6_ = PlaceholderType.TITLE;
            return;
         case 2:
            this.spr_u00B6_ = PlaceholderType.BODY;
            return;
         case 3:
            this.spr_u00B6_ = PlaceholderType.SUBTITLE;
            return;
         case 4:
            this.spr_u00B6_ = PlaceholderType.SLIDE_NUMBER;
            return;
         case 5:
            this.spr_u00B6_ = PlaceholderType.PICTURE;
            return;
         case 6:
            this.spr_u00B6_ = PlaceholderType.OBJECT;
            return;
         case 7:
            this.spr_u00B6_ = PlaceholderType.HEADER;
            return;
         case 8:
            this.spr_u00B6_ = PlaceholderType.FOOTER;
            return;
         case 9:
            this.spr_u00B6_ = PlaceholderType.DATE_AND_TIME;
            return;
         case 10:
            this.spr_u00B6_ = PlaceholderType.CHART;
            return;
         case 11:
            this.spr_u00B6_ = PlaceholderType.SLIDE_IMAGE;
            return;
         case 12:
            this.spr_u00B6_ = PlaceholderType.TABLE;
            return;
      }
   }

   public void spr_u322D__u20DF__u2156_/* $VF was: spr㈭⃟⅖ */(long i) {
      this.spr_u2031_ = i;
   }

   public PlaceholderSize getSize() {
      return this.spr_u201D_;
   }

   public void spr_u222D__u2156_/* $VF was: spr∭⅖ */(PlaceholderType placeholdertype) {
      this.spr_u00B6_ = placeholdertype;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprgmz spr_u222C__u2156_/* $VF was: spr∬⅖ */() {
      switch (sprojca.spr_u201D_[this.getType().ordinal()]) {
         case 1:

            return sprgmz.spr_uFEFF__u2014_;
         case 2:
            return sprgmz.spr_u2019_;
         case 3:
            return sprgmz.spr_u2026_;
         case 4:
            return sprgmz.spr_u00AC_;
         case 5:
            return sprgmz.spr_u2020_;
         case 6:
            return sprgmz.spr_u2019_;
         case 7:
            return sprgmz.spr_u2018_;
         case 8:
            return sprgmz.spr_u2046_;
         case 9:
            return sprgmz.spr_u00A9_;
         case 10:
            return sprgmz.spr_uFE3B_;
         case 11:
            return sprgmz.spr_u2022_;
         case 12:
            return sprgmz.spr_u00B6_;
         case 13:
            return sprgmz.spr_uFEFF__u2014_;
         default:
            return sprgmz.spr_u2019_;
      }
   }

   static {
      String[] astring = new String[16];
      boolean flag = true;
      astring[0] = "title";
      astring[1] = "body";
      astring[2] = "ctrTitle";
      astring[3] = "subTitle";
      astring[4] = "dt";
      astring[5] = "sldNum";
      astring[6] = "ftr";
      astring[7] = "hdr";
      astring[8] = "obj";
      astring[9] = "chart";
      astring[10] = "tbl";
      astring[11] = "clipArt";
      astring[12] = "dgm";
      astring[13] = "media";
      astring[14] = "sldImg";
      astring[15] = "pic";
      spr_u2018_ = new sprvqz(astring);
      astring = new String[3];
      flag = true;
      astring[0] = "full";
      astring[1] = "half";
      astring[2] = "quarter";
      spr_u2026_ = new sprvqz(astring);
      astring = new String[2];
      flag = true;
      astring[0] = "horz";
      astring[1] = "vert";
      spr_u203C_ = new sprvqz(astring);
   }

   public void spr_u2042__u2157_/* $VF was: spr⁂⅗ */(Direction direction) {
      this.spr_u2020_ = direction;
   }

   public long getIndex() {
      return this.spr_u2031_;
   }
}
