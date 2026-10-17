package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.ILayout;
import com.spire.presentation.ISlide;
import com.spire.presentation.PlaceholderEx;
import com.spire.presentation.Shape;
import com.spire.presentation.SlideColorScheme;
import com.spire.presentation.SlideLayoutType;
import com.spire.presentation.Theme;
import com.spire.presentation.collections.SlideCollection;
import com.spire.presentation.drawing.ExtensionList;
import java.util.ArrayList;

public final class sprzlca extends ActiveSlide implements ILayout {
   private boolean spr_u203B_;
   private SlideLayoutType spr_u00A7_ = SlideLayoutType.TITLE;
   private ExtensionList spr_u2046_;
   private String spr_u2122_;
   public sprhmca spr_u2021_;
   private sprlnca spr_u2022_;
   private boolean spr_u00AE_;
   private sprpyq spr_u00A9_;
   public boolean spr_u2019_;
   private boolean spr_u00B6_;
   private boolean spr_u201C_;
   public sprwmca spr_u2020_;
   public long spr_u2026_long = 0L;
   public static sprvqz spr_u203C_;
   private spredz spr_u201D_;
   public static spralq spr_u2031_;

   @Override
   public void applyTheme(SlideColorScheme slidecolorscheme) {
      this.spr_u2022_.spr_u2519__u2156_/* $VF was: spr┙⅖ */().spr_u2507__u253B_/* $VF was: spr┇┻ */(slidecolorscheme.getColorScheme());
      if (this.spr_u00A9_ == null && slidecolorscheme.spr_u2528__u2587_/* $VF was: spr┨▇ */() != null) {
         this.spr_u00A9_ = new sprpyq();
      }

      if (this.spr_u00A9_ != null) {
         this.spr_u00A9_.spr_u2578__u253A_/* $VF was: spr╸┺ */(slidecolorscheme.spr_u2528__u2587_/* $VF was: spr┨▇ */());
      }
   }

   @Override
   public sprpyq spr_u2528__u2587_/* $VF was: spr┨▇ */() {
      if (this.spr_u00A9_ != null) {
         return this.spr_u00A9_;
      }

      spredz[] a;
      if (this.spr_u2020_ == null
         && (
               a = this.spr_u203B__u2591_/* $VF was: spr※░ */()
                  .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                  .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideMaster")
            )
            != null
         && a.length > 0) {
         this.spr_u201D_ = a[0];
         spryfz ax;
         if ((ax = this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2046_.spr_u257B__u2591_/* $VF was: spr╻░ */(this.spr_u201D_.spr_u2504__u21C7_/* $VF was: spr┄⇇ */())) != null) {
            this.spr_u2020_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ax.spr_u201D_, sprwmca.class);
         }
      }

      return this.spr_u2020_.spr_u2528__u2587_/* $VF was: spr┨▇ */();
   }

   public sprwmca spr_u2585__u2153_/* $VF was: spr▅⅓ */() {
      return this.spr_u2020_;
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws Exception {
      sprhfr.spr_u2539__u253B_/* $VF was: spr┹┻ */();
      sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u25CF__u2153_/* $VF was: spr●⅓ */());
      sprpyq.spr_u00A7__u253B_/* $VF was: spr§┻ */(sprhfr, this.spr_u00A9_);
      this.getSlideShowTransition().spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      this.spr_u2042_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      this.spr_u2021_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      this.spr_u2046_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("showMasterSp", "", this.spr_u00B6_, true);
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("showMasterPhAnim", "", this.spr_u201C_, true);
      this.spr_u2122_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("matchingName", "", "");
      sprhfr.spr_u251E__u253B_/* $VF was: spr┞┻ */(spr_u203C_, "type", "", this.spr_u00A7_.getValue(), SlideLayoutType.CUSTOM.getValue());
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("preserve", "", this.spr_u203B_, false);
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("userDrawn", "", this.spr_u00AE_, false);
      if (!this.spr_u2022_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         this.spr_u203B__u2591_/* $VF was: spr※░ */()
            .spr_u2022_
            .spr_u2533__u2590_/* $VF was: spr┳▐ */(
               "http://schemas.openxmlformats.org/officeDocument/2006/relationships/themeOverride", this.spr_u2022_.spr_u232C__u2156_/* $VF was: spr⌬⅖ */()
            );
      } else {
         this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2022_.spr_u2444__u2590_/* $VF was: spr⑄▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/themeOverride");
      }
   }

   @Override
   public void spr_u232C__u2153_/* $VF was: spr⌬⅓ */(sprdpz sprdpz) throws Exception {
      this.spr_u2505__u2153_/* $VF was: spr┅⅓ */(
         sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("IK\u0016OIH\nR\u0002^*Z\u001fT\u0013O\u0015\u0014\u0015W\u000f_\u0003w\u0007B\tN\u0012\u0015\u001eV\n"), true
      );
      this.spr_u203B__u2591_/* $VF was: spr※░ */()
         .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
         .spr_u2444__u2590_/* $VF was: spr⑄▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideMaster");
      if (this.spr_u2585__u2153_/* $VF was: spr▅⅓ */() != null) {
         this.spr_u203B__u2591_/* $VF was: spr※░ */()
            .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
            .spr_u2533__u2590_/* $VF was: spr┳▐ */(
               "http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideMaster",
               this.spr_u2585__u2153_/* $VF was: spr▅⅓ */().spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_
            );
      }

      this.getTimeline().spr_u2557__u2539_/* $VF was: spr╗┹ */(this.spr_u2042_);
      super.spr_u232C__u2153_/* $VF was: spr⌬⅓ */(sprdpz);
      sprhfr a = this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2532__u253B_/* $VF was: spr┲┻ */(sprczy.spr_u2031_, "http://schemas.openxmlformats.org/presentationml/2006/main");
      this.spr_u2042_.spr_u201D__u253A_/* $VF was: spr”┺ */(this.spr_u2556__u322D__u20DF_/* $VF was: spr╖㈭⃟ */());
      this.spr_u2021__u2539_/* $VF was: spr‡┹ */(a);
   }

   @Override
   public Shape[] spr_u25D0__u2153_/* $VF was: spr◐⅓ */(PlaceholderEx placeholderex) {
      if (this.spr_u2020_ == null) {
         return ActiveSlide.spr_u2046_;
      }

      Shape a;
      if ((a = ((ActiveSlide)this.spr_u2020_).spr_u2031_.spr_u253E__u2156_/* $VF was: spr┾⅖ */(placeholderex, null)) == null) {
         return ActiveSlide.spr_u2046_;
      }

      Shape[] ashape = new Shape[1];
      boolean flag = true;
      ashape[0] = a;
      return ashape;
   }

   @Override
   public sprnxy spr_u25A7__u2153_/* $VF was: spr▧⅓ */() {
      try {
         return this.spr_u2505__u2153_/* $VF was: spr┅⅓ */(
            sprjmb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "K\t\u0014\rK\n\b\u0010\u0000\u001c(\u0018\u001d\u0016\u0011\r\u0017V\u0017\u0015\r\u001d\u00015\u0005\u0000\u000b\f\u0010W\u001c\u0014\b"
            ),
            true
         );
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public sprlnca spr_u2154__u3028_/* $VF was: spr⅔〨 */() {
      return this.spr_u2022_;
   }

   public sprzlca(sprrbca sprrbca, sprczy sprczy, sprtyba sprtyba) throws Exception {
      super(sprrbca, sprczy, sprtyba);
      this.spr_u2022_ = new sprlnca(this);
      this.spr_u251D__u2156_/* $VF was: spr┝⅖ */(sprczy);
   }

   public boolean spr_u257E__u2541_/* $VF was: spr╾╁ */() {
      return this.spr_u00B6_;
   }

   public void spr_u2521__u2156_/* $VF was: spr┡⅖ */(sprwmca sprwmca) throws DocumentEditException {
      if (this.spr_u2020_ != sprwmca) {
         if (sprwmca != null && sprwmca.spr_u222F__u2026_/* $VF was: spr∯… */() != this.spr_u222F__u2026_/* $VF was: spr∯… */()) {
            throw new DocumentEditException(
               sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("v\u0013H\u0012\u001b\u0004^FH\u0007V\u0003\u001b\u0016I\u0003H\u0003U\u0012Z\u0012R\tUH")
            );
         }

         if (this.spr_u2020_ != null) {
            ((ActiveSlide)this.spr_u2020_).spr_u2031_.spr_u201D_ = new sprfpca(this);
         }

         this.spr_u2020_ = sprwmca;
         if (sprwmca != null && ((ActiveSlide)sprwmca).spr_u2031_ != null) {
            ((ActiveSlide)this.spr_u2020_).spr_u2031_.spr_u201D_ = new sprqqca(this);
         }
      }
   }

   @Override
   public void spr_u2502__u2153_/* $VF was: spr│⅓ */(sprtyba sprtyba) throws Exception {
      super.spr_u2502__u2153_/* $VF was: spr│⅓ */(sprtyba);
      spredz[] a;
      if ((
               a = this.spr_u203B__u2591_/* $VF was: spr※░ */()
                  .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                  .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideMaster")
            )
            != null
         && a.length > 0) {
         this.spr_u201D_ = a[0];
         spryfz ax;
         if ((ax = this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2046_.spr_u257B__u2591_/* $VF was: spr╻░ */(this.spr_u201D_.spr_u2504__u21C7_/* $VF was: spr┄⇇ */())) != null) {
            this.spr_u2521__u2156_/* $VF was: spr┡⅖ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ax.spr_u201D_, sprwmca.class));
         }
      }
   }

   public sprzlca(sprrbca sprrbca, sprgly sprgly, sprtxba sprtxba, sprgoca[] asprgoca) throws Exception {
      super(sprrbca);
      this.spr_u2022_ = new sprlnca(this);
      this.spr_u253D__u2153_/* $VF was: spr┽⅓ */(sprgly, sprtxba, asprgoca);
   }

   static {
      byte b0 = SlideLayoutType.CUSTOM.getValue();
      String[] astring1 = new String[36];
      boolean flag1 = true;
      astring1[0] = "cust";
      astring1[1] = "title";
      astring1[2] = "tx";
      astring1[3] = "twoColTx";
      astring1[4] = "tbl";
      astring1[5] = "txAndChart";
      astring1[6] = "chartAndTx";
      astring1[7] = "dgm";
      astring1[8] = "chart";
      astring1[9] = "txAndClipArt";
      astring1[10] = "clipArtAndTx";
      astring1[11] = "titleOnly";
      astring1[12] = "blank";
      astring1[13] = "txAndObj";
      astring1[14] = "objAndTx";
      astring1[15] = "objOnly";
      astring1[16] = "obj";
      astring1[17] = "txAndMedia";
      astring1[18] = "mediaAndTx";
      astring1[19] = "objOverTx";
      astring1[20] = "txOverObj";
      astring1[21] = "txAndTwoObj";
      astring1[22] = "twoObjAndTx";
      astring1[23] = "twoObjOverTx";
      astring1[24] = "fourObj";
      astring1[25] = "vertTx";
      astring1[26] = "clipArtAndVertTx";
      astring1[27] = "vertTitleAndTx";
      astring1[28] = "vertTitleAndTxOverChart";
      astring1[29] = "twoObj";
      astring1[30] = "objAndTwoObj";
      astring1[31] = "twoObjAndObj";
      astring1[32] = "secHead";
      astring1[33] = "twoTxTwoObj";
      astring1[34] = "objTx";
      astring1[35] = "picTx";
      spr_u203C_ = new sprvqz(b0, astring1);
      String[] astring = new String[13];
      boolean flag = true;
      astring[0] = "audio";
      astring[1] = "chart";
      astring[2] = sprjmb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0010\u0005\u001e\u0016\u0018\t:\u000b\u0015\u000b\u000b\u0017");
      astring[3] = sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002R\u0007\\\u0014Z\u000b\u007f\u0007O\u0007");
      astring[4] = sprjmb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0000\u0010\u0005\u001e\u0016\u0018\t5\u0005\u0000\u000b\f\u0010");
      astring[5] = sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002R\u0007\\\u0014Z\u000bj\u0013R\u0005P5O\u001fW\u0003");
      astring[6] = "control";
      astring[7] = "oleObject";
      astring[8] = sprjmb.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0014\u0018\u0007\u0012\u0005\u001e\u0001");
      astring[9] = "hyperlink";
      astring[10] = "image";
      astring[11] = "tags";
      astring[12] = "video";
      spr_u2031_ = sprpcz.spr_u2326__u2590_/* $VF was: spr⌦▐ */(astring);
   }

   @Override
   public Theme getTheme() {
      if (this.spr_u2022_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         return this.spr_uFE3B__u2154_/* $VF was: spr︻⅔ */();
      }

      sprofr sprofr = new sprofr(this.spr_u222F__u2026_/* $VF was: spr∯… */(), this.spr_uFE3B__u2154_/* $VF was: spr︻⅔ */());
      sprofr.spr_u2530__u253A_/* $VF was: spr┰┺ */(this.spr_u2022_);
      return sprofr;
   }

   @Override
   public ISlide[] getDependingSlides() {
      sprwvn sprwvn = new sprwvn();
      int i = this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u250A__u3181_/* $VF was: spr┊ㆁ */().getCount();

      int a;
      for (int k = a = 0; k < i; k = ++a) {
         if (spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u250A__u3181_/* $VF was: spr┊ㆁ */().get(a), sprnwba.class)
               .spr_u250D__u2153_/* $VF was: spr┍⅓ */()
            == this) {
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u250A__u3181_/* $VF was: spr┊ㆁ */().get(a));
         }
      }

      return sprwvn.size() > 0
         ? (sprnwba[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(sprwvn), sprnwba.class)
         : SlideCollection.spr_u201D_;
   }

   @Override
   public SlideLayoutType getLayoutType() {
      return this.spr_u00A7_;
   }

   private void spr_u251D__u2156_(sprczy elem) throws Exception {
      this.spr_u203B__u2591_().spr_u322F__u20E0__u253B_().spr_u258E__u258F_(spr_u2031_);
      this.spr_u00A9_ = sprpyq.spr_u3028__u253A_(elem);
      this.spr_u2590__u2153_(elem);
      super.spr_u2042_ = new sprbyq(elem);
      this.getTimeline().spr_u254B__u2539_(super.spr_u2042_);
      this.spr_u2021_ = new sprhmca(elem);
      this.spr_u2046_ = new ExtensionList(elem);
      this.spr_u00B6_ = elem.spr_u00AE__u253C_("showMasterSp", "", true);
      this.spr_u201C_ = elem.spr_u00AE__u253C_("showMasterPhAnim", "", true);
      this.spr_u2122_ = elem.spr_u258A__u253B_("matchingName", "", "");
      this.spr_u00A7_ = SlideLayoutType.getPdfTextStyleFromValue((long)elem.spr_u2534__u253B_(spr_u203C_, "type", "", SlideLayoutType.CUSTOM.getValue()));
      this.spr_u203B_ = elem.spr_u00AE__u253C_("preserve", "", false);
      this.spr_u00AE_ = elem.spr_u00AE__u253C_("userDrawn", "", false);
      spredz[] relations = this.spr_u203B__u2591_().spr_u322F__u20E0__u253B_().spr_u253B__u2590_("http://schemas.openxmlformats.org/officeDocument/2006/relationships/themeOverride");
      if (relations.length > 0) {
         spryfz part = this.spr_u203B__u2591_().spr_u2046_.spr_u257B__u2591_(relations[0].spr_u2504__u21C7_());
         this.spr_u2022_.spr_u2503__u2156_(this.spr_u203B__u2591_().spr_u2046_, part);
      }
   }
   private Theme spr_uFE3B__u2154_() {
      return this.spr_u2020_ != null ? this.spr_u2020_.getTheme() : this.getPresentation().spr_u2547__u2154_().spr_u251F_;
   }
   private void spr_u253D__u2153_/* $VF was: spr┽⅓ */(sprgly slide, sprtxba ppt, sprgoca[] ppt2003Slide) throws Exception {
      sprnjy a;
      sprnjy var10000 = a = slide.spr_u250E__u2590_/* $VF was: spr┎▐ */();
      this.spr_u00A9_ = new sprpyq();
      super.spr_u2042_ = new sprbyq();
      this.spr_u2021_ = new sprhmca();
      this.spr_u2046_ = new ExtensionList();
      if (var10000 == null) {
         throw new sprpvaa(
            sprkqa.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "%Z\b\u001c\u0012\u001b\tK\u0003UFK\u0014^\u0015^\bO\u0007O\u000fT\b\u0015Fh\nR\u0002^FR\u0015\u001b\u0004I\tP\u0003UH"
            )
         );
      }

      sprupaa var9 = a.spr_u2030__u2590_/* $VF was: spr‰▐ */().spr_u21C7__u2018_/* $VF was: spr⇇‘ */();
      sprwvn ax = sprgoca.spr_u2579__u322D__u20DF_/* $VF was: spr╹㈭⃟ */(var9);
      sprwvn axx = sprgoca.spr_u250B__u3181_/* $VF was: spr┋ㆁ */(var9);
      ppt2003Slide[0] = new sprgoca(this, ppt, slide.spr_u258A__u2587_/* $VF was: spr▊▇ */(), a, slide.spr_u2521__u2543_/* $VF was: spr┡╃ */(), slide.spr_u250F__u2584_/* $VF was: spr┏▄ */());
      sprwmca axxx;
      if ((
               axxx = this.getPresentation()
                  .spr_u2547__u2154_/* $VF was: spr╇⅔ */()
                  .spr_u2511__u322E__u20DE_/* $VF was: spr┑㈮⃞ */()
                  .spr_u250D__u3004_/* $VF was: spr┍〄 */(slide.spr_u258A__u2587_/* $VF was: spr▊▇ */().spr_u2543__u258F_/* $VF was: spr╃▏ */())
            )
            != null
         && axxx.spr_u222F__u2026_/* $VF was: spr∯… */() != this.spr_u222F__u2026_/* $VF was: spr∯… */()) {
         throw new DocumentEditException(
            sprjmb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "4\u0011\n\u0010Y\u0006\u001cD\n\u0005\u0014\u0001Y\u0014\u000b\u0001\n\u0001\u0017\u0010\u0018\u0010\u0010\u000b\u0017J"
            )
         );
      }

      this.spr_u2020_ = axxx;
      if (this.spr_u2020_ != null) {
         this.spr_u2020_.spr_u2018_.spr_u3020__u2109_/* $VF was: spr〠℉ */(this);
      }

      this.spr_u232E__u2153_/* $VF was: spr⌮⅓ */(ax, axx, ppt2003Slide[0]);
      if (this.spr_u2020_ != null) {
         ((ActiveSlide)this.spr_u2020_).spr_u2031_.spr_u201D_ = new spruqca(this);
      }

      this.spr_u00B6_ = slide.spr_u258A__u2587_/* $VF was: spr▊▇ */().spr_u2547__u258F_/* $VF was: spr╇▏ */();
   }

}
