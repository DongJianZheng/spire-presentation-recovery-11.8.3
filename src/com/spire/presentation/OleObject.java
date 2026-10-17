package com.spire.presentation;

import com.spire.presentation.collections.OleObjectCollection;
import com.spire.presentation.collections.OleObjectProperties;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.drawing.PictureFillFormat;
import com.spire.presentation.drawing.PictureFillType;
import com.spire.presentation.packages.spraeca;
import com.spire.presentation.packages.sprdpz;
import com.spire.presentation.packages.sprdtz;
import com.spire.presentation.packages.sprefa;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfcba;
import com.spire.presentation.packages.sprfeq;
import com.spire.presentation.packages.sprgeja;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprkez;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprkyq;
import com.spire.presentation.packages.sprkyy;
import com.spire.presentation.packages.sprlzia;
import com.spire.presentation.packages.sprnpz;
import com.spire.presentation.packages.sprqgp;
import com.spire.presentation.packages.sprqkz;
import com.spire.presentation.packages.sprtea;
import com.spire.presentation.packages.sprtyba;
import com.spire.presentation.packages.spruzo;
import com.spire.presentation.packages.sprybba;
import com.spire.presentation.packages.spryfz;
import com.spire.presentation.packages.sprzgp;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class OleObject implements ISlideComponent {
   private static final String spr_u00AE_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/control";
   private boolean spr_u00A9_;
   public GraphicFrame spr_u2019_;
   private spryfz spr_u00B6_;
   public String spr_u201C_;
   private double spr_u2018_;
   private double spr_u2020_;
   private OleObjectCollection spr_u2026_;
   private sprlzia spr_u203C_;
   public PictureFillFormat spr_u201D_;
   private OleObjectProperties spr_u2031_ = null;

   public void spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz sprdtz, spraeca spraeca) throws Exception {
      if (!Float.isNaN(this.spr_u2019_.getLeft()) && !Float.isNaN(this.spr_u2019_.getTop()) && !Float.isNaN(this.spr_u2019_.getWidth()) && !Float.isNaN(this.spr_u2019_.getHeight())) {
         sprdtz.spr_u2523__u250B_/* $VF was: spr┣┋ */(Shape.spr_u25A2__u253F_/* $VF was: spr▢┿ */(this.spr_u2019_));
         sprfcba sprfcba = new sprfcba(this.spr_u2019_, new sprqgp(), null, this.getSlide(), spraeca);
         sprgeja sprgeja = this.spr_u2019_.spr_u2524__u253A_/* $VF was: spr┤┺ */();
         Object object = null;
         sprefa[] asprefa = new sprefa[1];
         boolean flag = true;
         asprefa[0] = this.spr_u201D_;
         sprdtz.spr_u2513__u25A0_/* $VF was: spr┓■ */(sprgeja, null, new sprybba(sprfcba, asprefa));
      }
   }

   public void setFrame(GraphicFrame graphicframe) {
      this.spr_u2019_ = graphicframe;
   }

   public GraphicFrame getFrame() {
      return this.spr_u2019_;
   }

   public String getName() {
      return this.spr_u201C_;
   }

   public void spr_u2590__u3004_/* $VF was: spr▐〄 */(sprhfr sprhfr, sprtyba sprtyba) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      sprkyq a = sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */();
      sprtyba.spr_u2542__u2154_/* $VF was: spr╂⅔ */(sprhfr.spr_u258B__u253B_/* $VF was: spr▋┻ */("spid", ""), this);
      this.spr_u201C_ = sprhfr.spr_u258A__u253B_/* $VF was: spr▊┻ */("name", "", "");
      this.spr_u00A9_ = sprhfr.spr_u00AE__u253C_/* $VF was: spr®┼ */("showAsIcon", "", false);
      String ax;
      if ((ax = sprhfr.spr_u258B__u253B_/* $VF was: spr▋┻ */("id", "http://schemas.openxmlformats.org/officeDocument/2006/relationships")) != null && ax.length() > 0) {
         String s1 = a.spr_u2022_.spr_u251A_/* $VF was: spr┚ */(ax).spr_u2504__u21C7_/* $VF was: spr┄⇇ */();
         this.spr_u00B6_ = a.spr_u2046_.spr_u257B__u2591_/* $VF was: spr╻░ */(s1);
         String s2 = this.spr_u00B6_.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u258B__u253B_/* $VF was: spr▋┻ */("persistence", "http://schemas.microsoft.com/office/2006/activeX");
         if ("persistPropertyBag".equals(s2) || spruzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("Bp@f[fFFFz@tUp").equals(s2)) {
            this.spr_u2031_ = new OleObjectProperties();
            this.spr_u00B6_.spr_u201D_ = this.spr_u2031_;
            sprkyq axx = this.spr_u00B6_.spr_u00B6_;
            this.spr_u203C_ = this.spr_u00B6_
               .spr_u00B6_
               .spr_u252F__u253B_/* $VF was: spr┯┻ */()
               .spr_u322E__u20DE__u253A_/* $VF was: spr㈮⃞┺ */("classid", "http://schemas.microsoft.com/office/2006/activeX", sprlzia.spr_u2026_);
            Iterator iterator = axx.spr_u252F__u253B_/* $VF was: spr┯┻ */().iterator();

            label37:
            while (true) {
               Iterator iterator1 = iterator;

               while (true) {
                  if (!iterator1.hasNext()) {
                     break label37;
                  }

                  sprhfr axxx;
                  if ((axxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) == null) {
                     break;
                  }

                  if (!"ocxPr".equals(axxx.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
                     iterator1 = iterator;
                  } else {
                     this.spr_u2031_
                        .add(
                           axxx.spr_u258B__u253B_/* $VF was: spr▋┻ */("name", "http://schemas.microsoft.com/office/2006/activeX"),
                           axxx.spr_u258B__u253B_/* $VF was: spr▋┻ */("value", "http://schemas.microsoft.com/office/2006/activeX")
                        );
                     iterator1 = iterator;
                  }
               }
            }
         }
      }

      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */("pic", "http://schemas.openxmlformats.org/presentationml/2006/main")) != null) {
         sprhfr sprhfrxx;
         if ((sprhfrxx = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("blipFill", "http://schemas.openxmlformats.org/presentationml/2006/main")) != null) {
            this.spr_u201D_.spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfrxx);
         }

         sprhfr sprhfrxxx;
         if ((sprhfrxxx = sprhfrx.spr_u2120__u253A_/* $VF was: spr℠┺ */("spPr", "http://schemas.openxmlformats.org/presentationml/2006/main")) != null) {
            sprhfrxx = sprhfrxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("xfrm", "http://schemas.openxmlformats.org/drawingml/2006/main");
            sprnpz sprnpz = new sprnpz(sprhfrxx);
            this.spr_u2019_ = new GraphicFrame(
               sprnpz.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
               sprnpz.spr_u3181_(),
               sprnpz.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
               sprnpz.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
               sprnpz.spr_u2590__u2578_/* $VF was: spr▐╸ */(),
               sprnpz.spr_u2534__u2578_/* $VF was: spr┴╸ */(),
               sprnpz.spr_u250C__u00B6_/* $VF was: spr┌¶ */()
            );
         }
      }

      this.spr_u2020_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("imgH", "", 0.0);
      this.spr_u2018_ = sprhfr.spr_u2023__u253B_/* $VF was: spr‣┻ */("imgW", "", 0.0);
   }

   public void spr_u00AC__u3004_/* $VF was: spr¬〄 */(sprhfr sprhfr, sprdpz sprdpz) throws Exception {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */("AlternateContent", "http://schemas.openxmlformats.org/markup-compatibility/2006");
      sprhfr sprhfrxx = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("Choice", "http://schemas.openxmlformats.org/markup-compatibility/2006");
      sprhfrxx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */(sprzgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("@FTEK\u0011N"), "urn:schemas-microsoft-com:vml");
      sprhfrxx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("Requires", "v");
      sprhfr sprhfrxxx = sprhfrxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("control", "http://schemas.openxmlformats.org/presentationml/2006/main");
      this.spr_u2501__u2153_/* $VF was: spr━⅓ */(sprhfrxxx);
      sprkyq ax = this.getSlide().spr_u00AE__u2153_/* $VF was: spr®⅓ */();
      sprhfrxxx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("spid", sprfeq.spr_u2506__u2531_/* $VF was: spr┆┱ */(ax, this, sprdpz));
      sprhfrxxx = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("Fallback", "http://schemas.openxmlformats.org/markup-compatibility/2006")
         .spr_u25A1__u253B_/* $VF was: spr□┻ */("control", "http://schemas.openxmlformats.org/presentationml/2006/main");
      this.spr_u2501__u2153_/* $VF was: spr━⅓ */(sprhfrxxx);
      sprhfr axx;
      sprkyy axxx = (sprkyy)(axx = sprhfrxxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("pic", "http://schemas.openxmlformats.org/presentationml/2006/main"))
         .spr_u25A1__u253B_/* $VF was: spr□┻ */("nvPicPr", "http://schemas.openxmlformats.org/presentationml/2006/main");
      axxx.spr_u2506__u2591_/* $VF was: spr┆░ */().spr_u2026_ = 0L;
      axxx.spr_u2506__u2591_/* $VF was: spr┆░ */().spr_u201C_ = this.spr_u201C_;
      this.spr_u201D_.spr_u2021__u2539_/* $VF was: spr‡┹ */(axx.spr_u25A1__u253B_/* $VF was: spr□┻ */("blipFill", "http://schemas.openxmlformats.org/presentationml/2006/main"));
      sprhfr sprhfrxx__local166_14 = axx.spr_u25A1__u253B_/* $VF was: spr□┻ */("spPr", "http://schemas.openxmlformats.org/presentationml/2006/main");
      sprnpz axxxx = new sprnpz();
      axxxx.spr_u25A0__u253F_/* $VF was: spr■┿ */(this.spr_u2019_.getLeft());
      axxxx.spr_u2514__u253F_/* $VF was: spr└┿ */(this.spr_u2019_.getTop());
      axxxx.spr_u2339__u00AC_/* $VF was: spr⌹¬ */(this.spr_u2019_.getWidth());
      axxxx.spr_u2581__u2539_/* $VF was: spr▁┹ */(this.spr_u2019_.getHeight());
      axxxx.spr_u257B__u2540_/* $VF was: spr╻╀ */(this.spr_u2019_.getRotation());
      axxxx.spr_u250A__u2578_/* $VF was: spr┊╸ */(this.spr_u2019_.isFlipX());
      axxxx.spr_u2159__u254B_/* $VF was: spr⅙╋ */(this.spr_u2019_.isFlipY());
      axxxx.spr_u2153__u253B_/* $VF was: spr⅓┻ */(sprhfrxx__local166_14, "xfrm");
      sprhfrxx__local166_14.spr_u25A1__u253B_/* $VF was: spr□┻ */("prstGeom", "http://schemas.openxmlformats.org/drawingml/2006/main").spr_u252E__u253B_/* $VF was: spr┮┻ */("prst", "", "rect");
      sprhfrxx__local166_14.spr_u25A1__u253B_/* $VF was: spr□┻ */("noFill", "http://schemas.openxmlformats.org/drawingml/2006/main");
      sprhfrxx__local166_14.spr_u25A1__u253B_/* $VF was: spr□┻ */("ln", "http://schemas.openxmlformats.org/drawingml/2006/main");
      if (this.spr_u00B6_ != null || this.spr_u2031_ != null && this.spr_u2031_.getCount() > 0 || this.spr_u203C_ != sprlzia.spr_u2026_) {
         if (this.spr_u00B6_ == null) {
            sprqkz axxxxx;
            String s = (axxxxx = sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */().spr_u2046_)
               .spr_u2510__u2591_/* $VF was: spr┐░ */(spruzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("eBa\u001dtQa[cWM\u001dtQa[cWM"), sprzgp.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005@FT"));
            sprkez sprkez = new sprkez(axxxxx);
            this.spr_u00B6_ = sprhfr.spr_u2326__u253B_/* $VF was: spr⌦┻ */()
               .spr_u2046_
               .spr_u2155__u2590_/* $VF was: spr⅕▐ */(sprkez, null, "empty", spruzo.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001deBa\u001dtQa[cWM\u001dtQa[cWM\u001cm_y"), s);
            this.spr_u00B6_.spr_u201D_ = this.spr_u2031_;
         }

         this.spr_u00B6_.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u00AC__u253B_/* $VF was: spr¬┻ */("ocxPr", "http://schemas.microsoft.com/office/2006/activeX");
         this.spr_u00B6_.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u2026__u253C_/* $VF was: spr…┼ */("classid", "http://schemas.microsoft.com/office/2006/activeX", this.spr_u203C_);
         Iterator iterator;
         if (this.spr_u2031_ != null) {
            for (Iterator iterator1 = iterator = this.spr_u2031_.spr_u2031_.spr_u257C__u00AC_/* $VF was: spr╼¬ */().iterator(); iterator1.hasNext(); iterator1 = iterator) {
               Object object = iterator.next();
               sprhfr sprhfrxxx__local197_23;
               (sprhfrxxx__local197_23 = this.spr_u00B6_.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u25A1__u253B_/* $VF was: spr□┻ */("ocxPr", "http://schemas.microsoft.com/office/2006/activeX"))
                  .spr_u252E__u253B_/* $VF was: spr┮┻ */("name", "http://schemas.microsoft.com/office/2006/activeX", (String)object);
               sprhfrxxx__local197_23.spr_u252E__u253B_/* $VF was: spr┮┻ */("value", "http://schemas.microsoft.com/office/2006/activeX", (String)object);
            }
         }
      }
   }

   public PictureFillFormat getPictureFill() {
      return this.spr_u201D_;
   }

   @sprtea
   @Deprecated
   @Override
   public Presentation getPresentation() {
      return new Presentation(this.spr_u2026_.spr_u2031_.spr_u222F__u2026_/* $VF was: spr∯… */());
   }

   public OleObject(OleObjectCollection oleobjectcollection) {
      this.spr_u203C_ = sprlzia.spr_u2026_;
      this.spr_u2026_ = oleobjectcollection;
      this.spr_u201D_ = new PictureFillFormat(this);
      this.spr_u201D_.setFillType(PictureFillType.STRETCH);
   }

   public Presentation spr_u250B__u322E__u20DE_/* $VF was: spr┋㈮⃞ */() {
      return new Presentation(this.spr_u2026_.spr_u2031_.spr_u222F__u2026_/* $VF was: spr∯… */());
   }

   public OleObjectProperties getProperties() {
      return this.spr_u2031_;
   }

   public OleObject(OleObjectCollection oleobjectcollection, sprhfr sprhfr, sprtyba sprtyba) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      this(oleobjectcollection);
      this.spr_u2590__u3004_/* $VF was: spr▐〄 */(sprhfr, sprtyba);
   }

   @sprtea
   @Deprecated
   @Override
   public ActiveSlide getSlide() {
      return this.spr_u2026_.spr_u2031_;
   }

   public ActiveSlide spr_u25A6__u25A2_/* $VF was: spr▦▢ */() {
      return this.spr_u2026_.spr_u2031_;
   }

   private void spr_u2501__u2153_(sprhfr elemControl) {
      elemControl.spr_u25D1__u253A_("name", "", this.spr_u201C_, "");
      elemControl.spr_u2550__u253B_("imgH", "", this.spr_u2020_, (double)0.0F);
      elemControl.spr_u2550__u253B_("imgW", "", this.spr_u2018_, (double)0.0F);
      elemControl.spr_u25A2__u253A_(elemControl.spr_u2326__u253B_().spr_u322F__u20E0__u253B_().spr_u2109__u258F_("http://schemas.openxmlformats.org/officeDocument/2006/relationships/control", this.spr_u00B6_.spr_u2018_, TriState.FALSE).spr_u2539__u2018_());
   }
}
