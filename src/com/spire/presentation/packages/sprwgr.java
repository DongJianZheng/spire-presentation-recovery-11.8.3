package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.GroupShape;
import com.spire.presentation.IShape;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.Shape;
import com.spire.presentation.ShapeNode;
import com.spire.presentation.ShapeType;
import com.spire.presentation.TriState;
import com.spire.presentation.diagrams.ISmartArt;
import com.spire.presentation.diagrams.ISmartArtNode;
import com.spire.presentation.diagrams.ISmartArtNodeCollection;
import com.spire.presentation.diagrams.SmartArtColorType;
import com.spire.presentation.diagrams.SmartArtLayoutType;
import com.spire.presentation.diagrams.SmartArtStyleType;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.ColorType;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.drawing.SchemeColor;
import java.awt.Color;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.Iterator;

public class sprwgr extends sprjnr implements ISmartArt {
   public sprgvq spr_u232C_;
   public sprdyq spr_u224B_;
   private sprmer spr_uFE34_;
   public sprnhr spr_u2042_;
   private String spr_u2030_;
   private sprwvn spr_uFE3C_;
   public boolean spr_u2023_;
   private sprhfr spr_uFEFF__u2014_;
   private static final String spr_u00AC_ = "[Text]";
   public GroupShape spr_uFE3B_;
   public sprbmr spr_u203B_;
   private sprjlr spr_u00A7_;
   public sprtgr spr_u2046_;
   private static sprjrr spr_u2122_ = new sprjrr();
   private sproqr spr_u2021_;
   private static sprfir spr_u2022_ = new sprfir();
   public sprckr spr_u00AE_;
   private static spreqr spr_u00A9_ = new spreqr();
   private static sprbir spr_u2019_ = new sprbir();
   private sprvar spr_u00B6_;
   private spranr spr_u201C_;
   private sprfhr spr_u2018_;
   private sprngr spr_u2020_ = new sprxjr(null);
   private sprmkr spr_u2026_;
   private static final sprusca spr_u203C_;
   public sprvor spr_u201D_;
   public sprrwq spr_u2031_;

   public sprwgr(ActiveSlide activeslide, sprohz sprohz, sprtyba sprtyba) throws Exception {
      super(activeslide, sprohz, sprtyba);
      this.spr_uFE3C_ = new sprwvn();
      this.spr_u2030_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships";
      this.spr_u2023_ = true;
      this.spr_uFEFF__u2014_ = sprohz.spr_u2594__u2557_/* $VF was: spr▔╗ */().spr_u2120__u253A_/* $VF was: spr℠┺ */("relIds", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
      if (this.spr_uFEFF__u2014_ == null) {
         this.spr_uFEFF__u2014_ = sprohz.spr_u2594__u2557_/* $VF was: spr▔╗ */().spr_u2120__u253A_/* $VF was: spr℠┺ */("relIds", "http://schemas.openxmlformats.org/drawingml/2006/main");
      }

      String a = this.spr_uFEFF__u2014_.spr_u258B__u253B_/* $VF was: spr▋┻ */(sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ys"), this.spr_u2030_);
      String ax = this.spr_uFEFF__u2014_.spr_u258B__u253B_/* $VF was: spr▋┻ */(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("d/"), this.spr_u2030_);
      String axx = this.spr_uFEFF__u2014_.spr_u258B__u253B_/* $VF was: spr▋┻ */(sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("Lm"), this.spr_u2030_);
      String s3 = this.spr_uFEFF__u2014_.spr_u258B__u253B_/* $VF was: spr▋┻ */("cs", this.spr_u2030_);
      if (!"".equals(a)) {
         Iterator iterator = super.spr_u203B_.spr_u25A7__u2153_/* $VF was: spr▧⅓ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u2018_.spr_u222D__u00AC_/* $VF was: spr∭¬ */();

         label95:
         while (true) {
            for (Iterator iterator2 = iterator; iterator2.hasNext(); iterator2 = iterator) {
               spredz spredz = (spredz)((sprnyja)iterator.next()).getValue();
               if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a, spredz.spr_u2539__u2018_/* $VF was: spr┹‘ */())
                  || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(ax, spredz.spr_u2539__u2018_/* $VF was: spr┹‘ */())
                  || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(axx, spredz.spr_u2539__u2018_/* $VF was: spr┹‘ */())
                  || sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(s3, spredz.spr_u2539__u2018_/* $VF was: spr┹‘ */())) {
                  spryfz spryfz = this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2509_.get(spredz.spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
                  switch (spr_u203C_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(spredz.spr_u2583_/* $VF was: spr▃ */())) {
                     case 0:

                        this.spr_u224B_ = (sprdyq)spryfz.spr_u00B6_;
                        continue label95;
                     case 1:
                        this.spr_uFE34_ = (sprmer)spryfz.spr_u00B6_;
                        continue label95;
                     case 2:
                        this.spr_u2031_ = (sprrwq)spryfz.spr_u00B6_;
                        continue label95;
                     case 3:
                        this.spr_u232C_ = (sprgvq)spryfz.spr_u00B6_;
                     default:
                        continue label95;
                  }
               }
            }

            this.spr_u2018_ = (sprfhr)this.spr_u224B_.spr_u2026_.spr_u201D_.spr_u203C_.spr_u215C__u253E_/* $VF was: spr⅜┾ */(sprfhr.class, null);
            sprnnr sprnnr;
            if (this.spr_u2018_ != null && (sprnnr = (sprnnr)this.spr_u2018_.spr_u203C_.spr_u215C__u253E_/* $VF was: spr⅜┾ */(sprnnr.class, null)) != null) {
               this.getParent().spr_u203B__u2591_/* $VF was: spr※░ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */();
               sprsyy sprsyyx = sprnnr.spr_u2527__u253F_/* $VF was: spr┧┿ */(
                  this.getPresentation(), this.getParent().spr_u203B__u2591_/* $VF was: spr※░ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
               );
               GroupShape groupshape1;
               if (sprsyyx != null) {
                  groupshape1 = new GroupShape(this.getParent(), this, sprsyyx, sprtyba);
               } else {
                  groupshape1 = new GroupShape(this.getParent());
               }

               this.spr_uFE3B_ = groupshape1;
            }

            sprwgr sprwgr;
            label66: {
               sprhfr sprhfr;
               if ((sprhfr = this.spr_u224B_.spr_u2532__u253B_/* $VF was: spr┲┻ */("dataModelExt", "http://schemas.microsoft.com/office/drawing/2008/diagram")) != null) {
                  String s4 = sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("relId");
                  sprsyy sprsyy = sprhfr.spr_u2154__u253A_/* $VF was: spr⅔┺ */(
                     this.getPresentation(), this.getParent().spr_u203B__u2591_/* $VF was: spr※░ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */(), s4
                  );
                  GroupShape groupshape;
                  if (sprsyy != null) {
                     groupshape = new GroupShape(this.getParent(), this, sprsyy, sprtyba);
                  } else {
                     groupshape = new GroupShape(this.getParent());
                  }

                  this.spr_uFE3B_ = groupshape;
                  Iterator iterator1 = this.getParent().spr_u203B__u2591_/* $VF was: spr※░ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().iterator();

                  while (iterator.hasNext()) {
                     spredz axxx;
                     if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((axxx = (spredz)((sprnyja)iterator.next()).getValue()).spr_u2539__u2018_/* $VF was: spr┹‘ */(), s4)) {
                        spryfz axxxx;
                        if ((axxxx = this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2509_.get(axxx.spr_u2504__u21C7_/* $VF was: spr┄⇇ */())) != null
                           && axxxx.spr_u00B6_ instanceof sprwvq) {
                           sprwvq axxxxx = (sprwvq)axxxx.spr_u00B6_;
                           this.spr_uFE3B_ = new GroupShape(
                              this.getParent(),
                              this,
                              (sprsyy)axxxxx.spr_u2532__u253B_/* $VF was: spr┲┻ */("spTree", "http://schemas.microsoft.com/office/drawing/2008/diagram"),
                              sprtyba
                           );
                           sprwgr = this;
                           break label66;
                        }

                        sprwgr = this;
                        this.spr_uFE3B_ = new GroupShape(this.getParent());
                        break label66;
                     }
                  }
               }

               sprwgr = this;
            }

            sprwgr.spr_u252A__u253F_/* $VF was: spr┪┿ */();
            break;
         }
      }
   }

   @Override
   public SmartArtLayoutType getLayoutType() {
      return this.spr_u2042_.spr_u2583_/* $VF was: spr▃ */();
   }

   static {
      String[] astring = new String[12];
      boolean flag = true;
      astring[0] = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/diagramData";
      astring[1] = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/diagramLayout";
      astring[2] = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/diagramQuickStyle";
      astring[3] = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/diagramColors";
      astring[4] = "layoutNode";
      astring[5] = "choose";
      astring[6] = "forEach";
      astring[7] = "alg";
      astring[8] = "constrLst";
      astring[9] = "presOf";
      astring[10] = "ruleLst";
      astring[11] = "shape";
      spr_u203C_ = new sprusca(astring);
   }

   @Override
   public SmartArtColorType getColorStyle() {
      return this.spr_u201C_.spr_u2583_/* $VF was: spr▃ */();
   }

   @Override
   public void reset() throws Exception {
      sprppr a;
      if ((a = spr_u2122_.spr_u2531__u253F_/* $VF was: spr┱┿ */(this.spr_u2042_.spr_u203C_)) == null) {
         throw new sprftaa(sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("ns\\lI_Oj\u001dz\\j\\>PqY{Q>SqI>TsMrXsXpI0"));
      }

      this.spr_u224B_.spr_u3181__u253A_/* $VF was: sprㆁ┺ */(new sprniga(new sprihja(a.spr_u201D_)));
      this.spr_u224B_.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u252A__u253F_/* $VF was: spr┪┿ */();
      String s1 = this.spr_u00A7_.spr_u2031_;
      Object[] aobject = new Object[3];
      boolean flag = true;
      aobject[0] = "a";
      aobject[1] = "r";
      aobject[2] = "dgm";
      String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
      this.spr_u2031_.spr_u3181__u253A_/* $VF was: sprㆁ┺ */(new sprniga(new sprihja(s)));
      this.spr_u2031_.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_uFE34_ = this.spr_u00A7_.spr_u2026_;
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_u203C_ = this.spr_u00A7_.spr_u203C_;
      s1 = this.spr_u201C_.spr_u2031_;
      aobject = new Object[3];
      flag = true;
      aobject[0] = "a";
      aobject[1] = "r";
      aobject[2] = "dgm";
      s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
      this.spr_u232C_.spr_u3181__u253A_/* $VF was: sprㆁ┺ */(new sprniga(new sprihja(s)));
      this.spr_u232C_.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_uFE3B_ = this.spr_u201C_.spr_u203C_;
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_u2018_ = this.spr_u201C_.spr_u2026_;
      this.spr_u2021__u2540_/* $VF was: spr‡╀ */();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean spr_u2507__u253F_/* $VF was: spr┇┿ */(sprclr sprclr, sprjkr sprjkr) {
      switch (sprwhr.spr_u2031_[sprjkr.ordinal()]) {
         case 1:

            return true;
         case 2:
            if (sprclr == sprclr.spr_u201C_) {
               return true;
            }

            return false;
         case 3:
            if (sprclr == sprclr.spr_u2031_) {
               return true;
            }

            return false;
         case 4:
            if (sprclr == sprclr.spr_u2020_) {
               return true;
            }

            return false;
         case 5:
            if (sprclr == sprclr.spr_u00B6_) {
               return true;
            }

            return false;
         case 6:
            if (sprclr == sprclr.spr_u201D_) {
               return true;
            }

            return false;
         case 7:
            if (sprclr == sprclr.spr_u203C_) {
               return true;
            }

            return false;
         default:
            return false;
      }
   }

   @Override
   public ISmartArtNodeCollection getNodes() {
      sprxjr a = new sprxjr(null);
      a.spr_u201D_ = this.spr_u00AE_;
      a.spr_u2031_ = new sprwvn();
      this.spr_u2155__u253E_/* $VF was: spr⅕┾ */(this.spr_u00AE_, a);
      return a;
   }

   public sprair spr_u2444__u253F_/* $VF was: spr⑄┿ */(String s, sprclr sprclr, String s1, sprtgr sprtgr) {
      Iterator iterator = sprtgr.iterator();

      while (iterator.hasNext()) {
         sprair a;
         if ((a = (sprair)iterator.next()).spr_u00A9_ == sprclr
            && a.spr_u201D_ != null
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u201D_.spr_u2013_, s)
            && a.spr_u201D_.spr_u00AE_.contains(s1)) {
            return a;
         }
      }

      return null;
   }

   public sprair spr_u2543__u253F_/* $VF was: spr╃┿ */(String s, sprclr sprclr, sprtgr sprtgr) {
      Iterator iterator = sprtgr.iterator();

      while (iterator.hasNext()) {
         sprair a;
         if ((a = (sprair)iterator.next()).spr_u00A9_ == sprclr && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(a.spr_u2019_, s)) {
            return a;
         }
      }

      return null;
   }

   @Override
   public SmartArtStyleType getStyle() {
      return this.spr_u00A7_.spr_u2583_/* $VF was: spr▃ */();
   }

   @Override
   public void spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz sprdpz) throws Exception {
      this.spr_u2021__u2540_/* $VF was: spr‡╀ */();
      Iterator iterator = this.getNodes().iterator();

      while (iterator.hasNext()) {
         sprckr a;
         Iterator ax;
         for (Iterator iterator2 = ax = (a = (sprckr)iterator.next()).spr_u00AC__u00AE_/* $VF was: spr¬® */().iterator(); iterator2.hasNext(); iterator2 = ax) {
            ((spremr)ax.next()).spr_u252D__u253F_/* $VF was: spr┭┿ */();
         }

         if ("".equals(a.getTextFrame().getText())) {
            a.spr_u203B_.spr_u201D_.spr_u2023_ = true;
         } else {
            a.spr_u203B_.spr_u201D_.spr_u2023_ = false;
         }
      }

      super.spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz);
   }

   @Override
   public void setColorStyle(SmartArtColorType smartartcolortype) throws Exception {
      this.spr_u201C_ = spr_u00A9_.spr_u252F__u253F_/* $VF was: spr┯┿ */(smartartcolortype);
      String s1 = this.spr_u201C_.spr_u2031_;
      Object[] aobject = new Object[3];
      boolean flag = true;
      aobject[0] = "a";
      aobject[1] = "r";
      aobject[2] = "dgm";
      String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
      sprihja sprihja = new sprihja(s);
      this.spr_u232C_.spr_u3181__u253A_/* $VF was: sprㆁ┺ */(new sprniga(sprihja));
      this.spr_u232C_.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_uFE3B_ = this.spr_u201C_.spr_u203C_;
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_u2018_ = this.spr_u201C_.spr_u2026_;
   }

   public String spr_u2018__u2540_/* $VF was: spr‘╀ */() {
      return this.spr_u2042_.spr_u2026_;
   }

   @Override
   public void spr_u2551__u253F_/* $VF was: spr║┿ */(spragp spragp) throws Exception {
      if (this.spr_u2023_) {
         int a;
         if (this.spr_uFE3B_ != null) {
            for (int k2 = a = 0; k2 < this.spr_uFE3B_.getShapes().getCount(); k2 = ++a) {
               sprenr ax;
               if ((ax = (sprenr)this.spr_uFE3B_.getShapes().get(a)).getShapeStyle() != null
                  && ax.getShapeStyle().getFontColor().spr_u2522__u2547_/* $VF was: spr┢╇ */() == sprgfr.spr_u2018_) {
                  ax.getShapeStyle().getFontColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(Color.BLACK));
               }
            }
         }

         String s1 = "http://schemas.openxmlformats.org/drawingml/2006/diagram";
         sprhfr[] asprhfr1 = this.spr_u232C_.spr_u252F__u253B_/* $VF was: spr┯┻ */().spr_u2122__u253C_/* $VF was: spr™┼ */("styleLbl", s1);
         HashMap hashmap = new HashMap();
         sprhfr[] ax = asprhfr1;
         int j = asprhfr1.length;

         int axx;
         for (int l1 = axx = 0; l1 < j; l1 = ++axx) {
            sprhfr sprhfr = ax[axx];
            if (!hashmap.containsKey(sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("name"))) {
               hashmap.put(sprhfr.spr_u251B__u253B_/* $VF was: spr┛┻ */("name"), sprhfr);
            }
         }

         int j1;
         if (this.spr_uFE3B_ != null) {
            for (int i2 = j1 = 0; i2 < this.spr_uFE3B_.getShapes().getCount(); i2 = ++j1) {
               Shape shape = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_uFE3B_.getShapes().get(j1), Shape.class);
               sprnpz sprnpz = null;
               if (shape instanceof sprenr) {
                  sprenr sprenr = (sprenr)shape;
                  sprhfr axxx;
                  if ((axxx = shape.spr_uFE3B_.spr_u2120__u253A_/* $VF was: spr℠┺ */("txXfrm", "http://schemas.microsoft.com/office/drawing/2008/diagram")) != null) {
                     sprnpz = new sprnpz(axxx);
                  }

                  GraphicFrame graphicframe = shape.spr_u00AE__u2540_/* $VF was: spr®╀ */();
                  if (sprenr.getTextFrame() != null && !"".equals(sprenr.getTextFrame().getText())) {
                     j1++;
                     String axxxx = shape.spr_uFE3B_.spr_u258B__u253B_/* $VF was: spr▋┻ */("modelId", "");
                     sprenr.spr_u2550__u253F_/* $VF was: spr═┿ */(axxxx);
                     sprair sprairx = null;
                     int axxxxx;
                     i2 = axxxxx = 0;

                     while (true) {
                        if (i2 >= this.spr_u2046_.spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
                           sprairx = null;
                           break;
                        }

                        if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(this.spr_u2046_.spr_u2534_/* $VF was: spr┴ */(axxxxx).spr_u2019_, axxxx)) {
                           sprairx = this.spr_u2046_.spr_u2534_/* $VF was: spr┴ */(axxxxx);
                           break;
                        }

                        i2 = ++axxxxx;
                     }

                     sprzmr sprzmr = sprairx != null ? sprairx.spr_u201D_ : null;
                     float f = 0.0F;
                     if (sprzmr != null && sprzmr.spr_u00A7_ != Integer.MAX_VALUE) {
                        f = sprzmr.spr_u00A7_;
                     }

                     sprwgr sprwgr;
                     if (sprnpz == null
                        || graphicframe.getRotation() == sprnpz.spr_u250C__u00B6_/* $VF was: spr┌¶ */()
                           && graphicframe.getLeft() == sprnpz.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                           && graphicframe.getTop() == sprnpz.spr_u3181_()
                           && graphicframe.getWidth() == sprnpz.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                           && graphicframe.getHeight() == sprnpz.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                           && graphicframe.isFlipX() == sprnpz.spr_u2590__u2578_/* $VF was: spr▐╸ */()
                           && graphicframe.isFlipY() == sprnpz.spr_u2534__u2578_/* $VF was: spr┴╸ */()) {
                        sprgeja sprgeja;
                        sprenr sprenrx;
                        if (this.getLayoutType() == SmartArtLayoutType.SEGMENTED_CYCLE) {
                           sprenrx = sprenr;
                           sprgeja = ((ShapeNode)sprenr).spr_u2031_
                                 .spr_u258D__u253E_/* $VF was: spr▍┾ */(
                                    sprenr, graphicframe.getLeft(), graphicframe.getTop(), graphicframe.getWidth(), graphicframe.getHeight()
                                 )[0]
                              .spr_u201D_
                              .spr_u251C__u233C__uFEFF__u2014_/* $VF was: spr├⌼﻿— */();
                        } else {
                           sprenrx = sprenr;
                           sprgeja = ((ShapeNode)sprenr).spr_u2031_
                              .spr_u251F__u253D_/* $VF was: spr┟┽ */(
                                 sprenr, graphicframe.getLeft(), graphicframe.getTop(), graphicframe.getWidth(), graphicframe.getHeight()
                              );
                        }

                        float f1 = sprenrx.getShapeType() == ShapeType.RECTANGLE ? sprnpz.spr_u250C__u00B6_/* $VF was: spr┌¶ */() : f;
                        float axxxxxx;
                        if ((axxxxxx = (f1 - graphicframe.getRotation()) % 360.0F) < 0.0F) {
                           axxxxxx += 360.0F;
                        }

                        if (axxxxxx <= 45.0F || axxxxxx > 315.0F) {
                           graphicframe = new GraphicFrame(
                              sprgeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
                              sprgeja.spr_u3181_(),
                              sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
                              sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
                              graphicframe.isFlipX(),
                              graphicframe.isFlipY(),
                              f1
                           );
                           sprwgr = this;
                        } else if (axxxxxx > 45.0F && axxxxxx <= 135.0F) {
                           graphicframe = new GraphicFrame(
                              graphicframe.getCenterX() - sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */() + graphicframe.getCenterY(),
                              graphicframe.getCenterY() - sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */() + graphicframe.getCenterX(),
                              sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
                              sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
                              graphicframe.isFlipY(),
                              graphicframe.isFlipX(),
                              f1
                           );
                           sprwgr = this;
                        } else if (axxxxxx > 135.0F && axxxxxx <= 225.0F) {
                           graphicframe = new GraphicFrame(
                              graphicframe.getLeft() * 2.0F + graphicframe.getWidth() - sprgeja.spr_u2109__u2513_/* $VF was: spr℉┓ */(),
                              graphicframe.getTop() * 2.0F + graphicframe.getHeight() - sprgeja.spr_u2518__u250A_/* $VF was: spr┘┊ */(),
                              sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
                              sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
                              graphicframe.isFlipX(),
                              graphicframe.isFlipY(),
                              f1
                           );
                           sprwgr = this;
                        } else {
                           graphicframe = new GraphicFrame(
                              graphicframe.getCenterX() - graphicframe.getCenterY() + sprgeja.spr_u250E__u250A_/* $VF was: spr┎┊ */(),
                              graphicframe.getCenterY() - graphicframe.getCenterX() + sprgeja.spr_u2580__u2509_/* $VF was: spr▀┉ */(),
                              sprgeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
                              sprgeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
                              graphicframe.isFlipY(),
                              graphicframe.isFlipX(),
                              f1
                           );
                           sprwgr = this;
                        }
                     } else {
                        GraphicFrame graphicframe1 = new GraphicFrame();
                        float f3 = sprnpz.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
                        float f4 = sprnpz.spr_u3181_();
                        float f5 = sprnpz.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                        float f6 = sprnpz.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
                        boolean flag = sprnpz.spr_u2590__u2578_/* $VF was: spr▐╸ */();
                        boolean flag1 = sprnpz.spr_u2534__u2578_/* $VF was: spr┴╸ */();
                        float f7;
                        GraphicFrame graphicframe2;
                        if (spr_u2584__u253F_/* $VF was: spr▄┿ */(sprenr)) {
                           f7 = sprnpz.spr_u250C__u00B6_/* $VF was: spr┌¶ */();
                           graphicframe2 = graphicframe;
                        } else {
                           f7 = f;
                           graphicframe2 = graphicframe;
                        }

                        graphicframe1 = new GraphicFrame(f3, f4, f5, f6, flag, flag1, f7 + graphicframe2.getRotation());
                        graphicframe = graphicframe1;
                        sprwgr = this;
                     }

                     sprwgr.spr_uFE3B_
                        .getShapes()
                        .spr_u00AC__u2154_/* $VF was: spr¬⅔ */(
                           j1,
                           ShapeType.RECTANGLE,
                           new sprgeja(graphicframe.getLeft(), graphicframe.getTop(), graphicframe.getWidth(), graphicframe.getHeight())
                        );
                     sprenr sprenrx = (sprenr)this.spr_uFE3B_.getShapes().get(j1);
                     this.spr_uFE3B_.spr_uFE3B_.spr_u2538__u253B_/* $VF was: spr┸┻ */(sprenrx.spr_uFE3B_);
                     sprenr sprenrxx = (sprenr)this.spr_uFE3B_.getShapes().get(j1);
                     sprenrxx.getShapeStyle().setFontCollectionIndex(sprenr.getShapeStyle().getFontCollectionIndex());
                     sprenrxx.getShapeStyle().getFontColor().spr_u25A4__u2547_/* $VF was: spr▤╇ */(sprenr.getShapeStyle().getFontColor());
                     sprenrxx.setFrame(graphicframe);
                     sprenrxx.spr_u2021_ = axxxx;
                     sprenrxx.getTextFrame().getParagraphs().clear();
                     if (sprenr.getTextFrame() != null) {
                        spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprenrxx.getTextFrame(), sprxbca.class)
                           .spr_u2578__u3027_/* $VF was: spr╸〧 */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprenr.getTextFrame(), sprxbca.class));
                        if (sprenr.getShapeType() == ShapeType.TWO_SAMESIDE_ROUND_CORNER_RECTANGLE && sprenr.getTextFrame().getRotationAngle() == -90.0F) {
                           sprenrxx.getTextFrame().setRotationAngle(Float.NaN);
                        }

                        int k1;
                        for (int j2 = k1 = 0; j2 < sprenrxx.getTextFrame().getParagraphs().getCount(); j2 = ++k1) {
                           if (sprenrxx.getTextFrame().getParagraphs().get(k1).getHangingPunctuation() == TriState.NULL) {
                              sprenrxx.getTextFrame().getParagraphs().get(k1).setHangingPunctuation(TriState.TRUE);
                           }
                        }

                        sprenr.spr_u2021_ = "";
                        sprenr.getTextFrame().getParagraphs().clear();
                     }

                     sprenrxx.getFill().setFillType(FillFormatType.NONE);
                     sprenrxx.getLine().getFillFormat().setFillType(FillFormatType.NONE);
                     String s2 = "";
                     ColorFormat colorformat = new ColorFormat(this);
                     if (sprzmr != null && sprzmr.spr_u2122_ != null && sprzmr.spr_u2122_ != "") {
                        s2 = sprzmr.spr_u2122_;
                     }

                     sprhfr axxxxxx;
                     if (!"".equals(s2)
                        && hashmap.containsKey(s2)
                        && (axxxxxx = ((sprhfr)hashmap.get(s2)).spr_u2120__u253A_/* $VF was: spr℠┺ */("txFillClrLst", s1)).spr_u2581__u253B_/* $VF was: spr▁┻ */()) {
                        i2 = 0;
                        colorformat.spr_u252A__u2547_/* $VF was: spr┪╇ */(axxxxxx, false);

                        for (int axxxxxxx = 0; i2 < sprenrxx.spr_u201C_.getParagraphs().getCount(); i2 = ++axxxxxxx) {
                           if (sprenrxx.spr_u201C_.getParagraphs().get(axxxxxxx).getDefaultCharacterProperties().getFill().getFillType() == FillFormatType.UN_DEFINED
                              )
                            {
                              sprenrxx.spr_u201C_.getParagraphs().get(axxxxxxx).getDefaultCharacterProperties().getFill().setFillType(FillFormatType.SOLID);
                              sprenrxx.spr_u201C_
                                 .getParagraphs()
                                 .get(axxxxxxx)
                                 .getDefaultCharacterProperties()
                                 .getFill()
                                 .getSolidColor()
                                 .spr_u25A4__u2547_/* $VF was: spr▤╇ */(colorformat);
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      this.spr_u2021__u2540_/* $VF was: spr‡╀ */();
   }

   public sprckr spr_u252B__u253F_/* $VF was: spr┫┿ */(sprair sprair) {
      if (this.spr_u00AE_.spr_u203B_ == sprair) {
         return this.spr_u00AE_;
      }

      Iterator iterator = this.getNodes().iterator();

      while (iterator.hasNext()) {
         sprckr a;
         if ((a = (sprckr)iterator.next()).spr_u203B_ == sprair) {
            return a;
         }

         if (a.spr_u00AE_.spr_u2031_ == sprair) {
            return a;
         }

         if (a.spr_u201D_.spr_u2031_ == sprair) {
            return a;
         }
      }

      return null;
   }

   @Override
   public void setStyle(SmartArtStyleType smartartstyletype) throws Exception {
      this.spr_u00A7_ = spr_u2019_.spr_u215E__u253E_/* $VF was: spr⅞┾ */(smartartstyletype);
      String s1 = this.spr_u00A7_.spr_u2031_;
      Object[] aobject = new Object[3];
      boolean flag = true;
      aobject[0] = "a";
      aobject[1] = "r";
      aobject[2] = "dgm";
      String s = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s1, aobject);
      sprihja sprihja = new sprihja(s);
      this.spr_u2031_.spr_u3181__u253A_/* $VF was: sprㆁ┺ */(new sprniga(sprihja));
      this.spr_u2031_.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_uFE34_ = this.spr_u00A7_.spr_u2026_;
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_u203C_ = this.spr_u00A7_.spr_u203C_;
   }

   public void spr_u25D0__u253F_/* $VF was: spr◐┿ */(SmartArtLayoutType smartartlayouttype) throws Exception {
      sprppr a;
      if ((a = spr_u2122_.spr_u2531__u253F_/* $VF was: spr┱┿ */(smartartlayouttype)) == null) {
         throw new sprftaa(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("{-i2|`l!|!(){`f5d,(n"));
      }

      String ax = this.spr_u254B__u253F_/* $VF was: spr╋┿ */(
         sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012nMj\u0012zT\u007fZl\\sN1Y\u007fI\u007f"), sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("&8e,")
      );
      this.spr_u224B_ = new sprdyq(this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_);
      this.spr_u224B_.spr_u3181__u253A_/* $VF was: sprㆁ┺ */(new sprniga(new sprihja(a.spr_u201D_)));
      this.spr_u224B_.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      spryfz axx = new spryfz(ax);
      axx.spr_u201C_ = "application/vnd.openxmlformats-officedocument.drawingml.diagramData+xml";
      axx.spr_u00B6_ = this.spr_u224B_;
      axx.spr_u00B6_.spr_u00AE_ = axx;
      this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2586__u2591_/* $VF was: spr▆░ */(axx);
      String axxx = sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(super.spr_u203B_.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_);
      spryfz axxxx;
      spredz axxxxx = (axxxx = this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2509_.get(axxx))
         .spr_u2020_
         .spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/diagramData", ax);
      axxxxx.spr_u2588__u2590_/* $VF was: spr█▐ */(true);
      this.spr_uFEFF__u2014_.spr_u252E__u253B_/* $VF was: spr┮┻ */(sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("Ys"), this.spr_u2030_, axxxxx.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      sprnhr axxxxxx = spr_u2022_.spr_u2531__u253F_/* $VF was: spr┱┿ */(smartartlayouttype);
      if (axxxxxx == null) {
         throw new sprftaa(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("[-i2|\u0001z4(,i9g5|`e/l%d`f/|`a-x,m-m.|n"));
      }

      this.spr_u2042_ = axxxxxx;
      this.spr_u252A__u253F_/* $VF was: spr┪┿ */();
      String axxxxxxx = this.spr_u254B__u253F_/* $VF was: spr╋┿ */(
         sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012nMj\u0012zT\u007fZl\\sN1Q\u007fDqHj"), sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("&8e,")
      );
      this.spr_uFE34_ = new sprmer(this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_);
      String s6 = axxxxxx.spr_u201D_;
      Object[] aobject = new Object[3];
      boolean flag = true;
      aobject[0] = "a";
      aobject[1] = "r";
      aobject[2] = "dgm";
      String s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s6, aobject);
      this.spr_uFE34_.spr_u3181__u253A_/* $VF was: sprㆁ┺ */(new sprniga(new sprihja(s1)));
      this.spr_uFE34_.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      spryfz axxxxxxxx;
      spryfz spryfzxxx = axxxxxxxx = new spryfz(axxxxxxx);
      axxxxxxxx.spr_u201C_ = "application/vnd.openxmlformats-officedocument.drawingml.diagramLayout+xml";
      spryfzxxx.spr_u00B6_ = this.spr_uFE34_;
      this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2586__u2591_/* $VF was: spr▆░ */(axxxxxxxx);
      (axxxxx = axxxx.spr_u2020_.spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/diagramLayout", axxxxxxx))
         .spr_u2588__u2590_/* $VF was: spr█▐ */(true);
      this.spr_uFEFF__u2014_.spr_u252E__u253B_/* $VF was: spr┮┻ */(sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("Qq"), this.spr_u2030_, axxxxx.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      this.spr_u00A7_ = spr_u2019_.spr_u215E__u253E_/* $VF was: spr⅞┾ */(SmartArtStyleType.SIMPLE_FILL);
      String axxxxxxxxx = this.spr_u254B__u253F_/* $VF was: spr╋┿ */(
         sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("'0x4'$a!o2i-{oy5a#c\u0013|9d%"), sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0013fPr")
      );
      this.spr_u2031_ = new sprrwq(this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_);
      s6 = this.spr_u00A7_.spr_u2031_;
      aobject = new Object[3];
      flag = true;
      aobject[0] = "a";
      aobject[1] = "r";
      aobject[2] = "dgm";
      s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s6, aobject);
      this.spr_u2031_.spr_u3181__u253A_/* $VF was: sprㆁ┺ */(new sprniga(new sprihja(s1)));
      this.spr_u2031_.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_uFE34_ = this.spr_u00A7_.spr_u2026_;
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_u203C_ = this.spr_u00A7_.spr_u203C_;
      spryfz axxxxxxxxxx = new spryfz(axxxxxxxxx);
      axxxxxxxxxx.spr_u201C_ = "application/vnd.openxmlformats-officedocument.drawingml.diagramStyle+xml";
      axxxxxxxxxx.spr_u00B6_ = this.spr_u2031_;
      this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2586__u2591_/* $VF was: spr▆░ */(axxxxxxxxxx);
      (axxxxx = axxxx.spr_u2020_.spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/diagramQuickStyle", axxxxxxxxx))
         .spr_u2588__u2590_/* $VF was: spr█▐ */(true);
      this.spr_uFEFF__u2014_.spr_u252E__u253B_/* $VF was: spr┮┻ */(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("y3"), this.spr_u2030_, axxxxx.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      this.spr_u201C_ = spr_u00A9_.spr_u252F__u253F_/* $VF was: spr┯┿ */(SmartArtColorType.COLORED_FILL_ACCENT_1);
      String axxxxxxxxxxx = this.spr_u254B__u253F_/* $VF was: spr╋┿ */(
         sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012nMj\u0012zT\u007fZl\\sN1^qQqOm"), sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("&8e,")
      );
      this.spr_u232C_ = new sprgvq(this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_);
      s6 = this.spr_u201C_.spr_u2031_;
      aobject = new Object[3];
      flag = true;
      aobject[0] = "a";
      aobject[1] = "r";
      aobject[2] = "dgm";
      s1 = sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s6, aobject);
      this.spr_u232C_.spr_u3181__u253A_/* $VF was: sprㆁ┺ */(new sprniga(new sprihja(s1)));
      this.spr_u232C_.spr_u2515__u253B_/* $VF was: spr┕┻ */();
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_uFE3B_ = this.spr_u201C_.spr_u203C_;
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_u2018_ = this.spr_u201C_.spr_u2026_;
      spryfz axxxxxxxxxxxx = new spryfz(axxxxxxxxxxx);
      axxxxxxxxxxxx.spr_u201C_ = "application/vnd.openxmlformats-officedocument.drawingml.diagramColors+xml";
      axxxxxxxxxxxx.spr_u00B6_ = this.spr_u232C_;
      this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2595__uFEFF__u2014_.spr_u2586__u2591_/* $VF was: spr▆░ */(axxxxxxxxxxxx);
      (axxxxx = axxxx.spr_u2020_.spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/diagramColors", axxxxxxxxxxx))
         .spr_u2588__u2590_/* $VF was: spr█▐ */(true);
      this.spr_uFEFF__u2014_.spr_u252E__u253B_/* $VF was: spr┮┻ */("cs", this.spr_u2030_, axxxxx.spr_u2539__u2018_/* $VF was: spr┹‘ */());
      this.spr_u2021__u2540_/* $VF was: spr‡╀ */();
   }

   @Override
   public void spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz sprdtz, spraeca spraeca) throws Exception {
      if (!this.isHidden()) {
         if (this.getClick() != null) {
            sprdtz.spr_u2516__u25A0_/* $VF was: spr┖■ */(this.getClick());
            this.getClick().spr_u2013_ = this.getSlide();
         }

         GraphicFrame a;
         if (!Float.isNaN((a = this.spr_u2440__u253F_/* $VF was: spr⑀┿ */()).getLeft())
            && !Float.isNaN(a.getTop())
            && !Float.isNaN(a.getWidth())
            && !Float.isNaN(a.getHeight())) {
            sprdtz.spr_u2523__u250B_/* $VF was: spr┣┋ */(spr_u25A2__u253F_/* $VF was: spr▢┿ */(a));
            sprdrja ax;
            (ax = new sprdrja()).spr_u2023__u250A_/* $VF was: spr‣┊ */(a.spr_u2524__u253A_/* $VF was: spr┤┺ */());
            sprfcba axx = new sprfcba(a, sprdtz.spr_u203B__u2122_/* $VF was: spr※™ */(), ax, this.getParent(), spraeca);
            sprgeja sprgeja = a.spr_u2524__u253A_/* $VF was: spr┤┺ */();
            sprvba[] asprvba = new sprvba[1];
            boolean flag = true;
            asprvba[0] = this.spr_u232B_;
            sprmgba sprmgba = new sprmgba(axx, asprvba);
            sprefa[] asprefa = new sprefa[1];
            boolean flag1 = true;
            asprefa[0] = this.spr_u233B_;
            sprdtz.spr_u2513__u25A0_/* $VF was: spr┓■ */(sprgeja, sprmgba, new sprybba(axx, asprefa));
         }

         this.spr_u2518__u253F_/* $VF was: spr┘┿ */(a);
         if (this.spr_u2023_ && this.spr_uFE3B_ != null && this.spr_uFE3B_.getShapes().getCount() > 0) {
            ColorFormat colorformat = null;
            int k = 0;
            Iterator iterator = this.spr_uFE3B_.getShapes().iterator();

            while (iterator.hasNext()) {
               sprenr ax;
               if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprenr)iterator.next(), sprenr.class)).spr_u201C_ != null
                  && !"".equals(ax.spr_u201C_.getText())
                  && this.getLayoutType() == SmartArtLayoutType.VERTICAL_CHEVRON_LIST
                  && !Float.isNaN(ax.getRotation())
                  && ax.getRotation() == 90.0F) {
                  ax.spr_u2557__u253F_/* $VF was: spr╗┿ */().spr_u2021_ = -90.0F;
               }

               sprhor axx;
               if ((axx = this.spr_u2021_.spr_u257E__u253C_/* $VF was: spr╾┼ */(ax.spr_u00A7__u2540_/* $VF was: spr§╀ */())) != null && ax != null) {
                  sprair sprair = axx.spr_u2103__u253D_/* $VF was: spr℃┽ */().size() > 0
                     ? ((sprmpr)axx.spr_u2103__u253D_/* $VF was: spr℃┽ */().spr_u232C__u00A9_/* $VF was: spr⌬© */(0)).spr_u25D0__u253C_/* $VF was: spr◐┼ */()
                     : axx.spr_u25D0__u253C_/* $VF was: spr◐┼ */();
                  sprair.spr_u258C__u253F_/* $VF was: spr▌┿ */(ax, axx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_uFE3C__u253F_/* $VF was: spr︼┿ */());
                  colorformat = axx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_uFE3C__u253F_/* $VF was: spr︼┿ */().spr_u2533__u253F_/* $VF was: spr┳┿ */().spr_u203C_;
                  if (axx.spr_u2593__u253E_/* $VF was: spr▓┾ */().spr_uFE3C__u253F_/* $VF was: spr︼┿ */().spr_u2533__u253F_/* $VF was: spr┳┿ */().getFillType() == FillFormatType.SOLID) {
                     k = 1;
                  }
               } else if (colorformat != null && ax != null && k != 0) {
                  ((ShapeNode)ax).spr_u203C_.getFillColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(colorformat.spr_u2121__u2539_/* $VF was: spr℡┹ */());
                  k = 0;
               }

               if (ax.spr_u201C_ != null && ax.spr_u201C_.getText() != "" && ax.getTextFrame().getParagraphs().size() > 0) {
                  int l1;
                  for (int j4 = l1 = 0; j4 < ax.getTextFrame().getParagraphs().size(); j4 = ++l1) {
                     ParagraphEx axxx;
                     if ((axxx = ax.getTextFrame().getParagraphs().get(l1)).getFirstTextRange() != null && axxx.getFirstTextRange().getFormat() != null) {
                        boolean i = sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("dU3~P").equals(axxx.getFirstTextRange().getFormat().getLanguage());
                        if (axxx.getFirstTextRange().getFormat().getLanguage() == null
                           && axxx.getText().matches(sprzkaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\"\u001bT5<%8p%\u001c}yn!=\u001d&j"))) {
                           i = true;
                        }

                        if (i
                           && axxx.getFirstTextRange().getFormat().getEastAsianFont() != null
                           && sprdlca.spr_u2156__u201C_/* $VF was: spr⅖“ */("従轱雸黏").equals(axxx.getFirstTextRange().getFormat().getEastAsianFont().getFontName())) {
                           if (axxx.getLineSpacing() > 0.0F) {
                              axxx.setLineSpacing((float)(axxx.getLineSpacing() * 1.43));
                           }

                           if (axxx.getSpaceAfter() > 0.0F) {
                              axxx.setSpaceAfter((float)(axxx.getSpaceAfter() * 1.43));
                           }
                        }
                     }
                  }

                  if (!Float.isNaN(ax.spr_u201C_.getRotationAngle())
                     && (
                        ax.spr_u201C_ == null
                           || "".equals(ax.spr_u201C_.getText())
                           || this.getLayoutType() != SmartArtLayoutType.VERTICAL_CHEVRON_LIST
                           || Float.isNaN(ax.getRotation())
                           || ax.getRotation() != 90.0F
                     )) {
                     ax.spr_u201C_.setRotationAngle(ax.spr_u222F__u2540_/* $VF was: spr∯╀ */().spr_u250C__u00B6_/* $VF was: spr┌¶ */());
                  }
               }
            }
         }

         if (this.spr_uFE3B_ != null && this.spr_uFE3B_.getShapes().getCount() > 0) {
            int j;
            for (int j2 = j = 0; j2 < this.spr_uFE3B_.getShapes().getCount(); j2 = j) {
               if (this.spr_uFE3B_.getShapes().get(j) instanceof sprenr) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_uFE3B_.getShapes().get(j), sprenr.class).spr_u215F__u253E_/* $VF was: spr⅟┾ */(true);
               }

               if (this.getDrawIndicatedShape()) {
                  ((Shape)this.spr_uFE3B_.getShapes().get(j))
                     .spr_u00B6_
                     .spr_u25A0__u253F_/* $VF was: spr■┿ */(
                        ((Shape)this.spr_uFE3B_.getShapes().get(j)).spr_u00B6_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() - ((sprnpz)(Object)this.spr_u00B6_).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                     );
                  ((Shape)this.spr_uFE3B_.getShapes().get(j)).spr_u00B6_.spr_u2514__u253F_/* $VF was: spr└┿ */(((Shape)this.spr_uFE3B_.getShapes().get(j)).spr_u00B6_.spr_u3181_() - ((sprnpz)(Object)this.spr_u00B6_).spr_u3181_());
               }

               IShape ishape1 = this.spr_uFE3B_.getShapes().get(j);
               j++;
               ((Shape)ishape1).spr_u2013_ = true;
            }

            if (this instanceof sprolr) {
               sprolr sprolr = (sprolr)this;
               sprwvn sprwvn = new sprwvn();

               int l;
               for (int k2 = l = 0; k2 < sprolr.spr_u2023__u2541_/* $VF was: spr‣╁ */().getCount(); k2 = ++l) {
                  sprtrr ax;
                  if ((ax = sprolr.spr_u2023__u2541_/* $VF was: spr‣╁ */().spr_u2534_/* $VF was: spr┴ */(l)).getCustomText()) {
                     int i1;
                     if (sprwvn.size() == 0) {
                        for (int l2 = i1 = 0; l2 < this.spr_uFE3B_.getShapes().getCount() && this.spr_uFE3B_.getShapes().get(i1) instanceof sprenr; l2 = ++i1) {
                           sprenr sprenr;
                           if ((sprenr = (sprenr)this.spr_uFE3B_.getShapes().get(i1)).getTextFrame() != null && sprenr.getTextFrame().getText() != "") {
                              sprwvn.add(sprenr);
                           }
                        }
                     }

                     sprenr sprenrx;
                     int j1;
                     if (l < sprwvn.size()
                        && (sprenrx = (sprenr)sprwvn.get(l)).getTextFrame().getParagraphs() != null
                        && ax.getTextFrame() != null
                        && ax.getTextFrame().getParagraphs() != null) {
                        for (int i3 = j1 = 0; i3 < ax.getTextFrame().getParagraphs().getCount(); i3 = ++j1) {
                           int i2;
                           if (ax.getTextFrame().getParagraphs().get(j1).getTextRanges() != null
                              && sprenrx.getTextFrame().getParagraphs().get(j1).getTextRanges() != null) {
                              for (int j3 = i2 = 0; j3 < ax.getTextFrame().getParagraphs().get(j1).getTextRanges().getCount(); j3 = ++i2) {
                                 sprenrx.getTextFrame()
                                    .getParagraphs()
                                    .get(j1)
                                    .getTextRanges()
                                    .get(i2)
                                    .setLatinFont(ax.getTextFrame().getParagraphs().get(j1).getTextRanges().get(i2).getLatinFont());
                                 sprenrx.getTextFrame()
                                    .getParagraphs()
                                    .get(j1)
                                    .getTextRanges()
                                    .get(i2)
                                    .setFontHeight(ax.getTextFrame().getParagraphs().get(j1).getTextRanges().get(i2).spr_u2022__u2156_/* $VF was: spr•⅖ */());
                                 sprenrx.getTextFrame()
                                    .getParagraphs()
                                    .get(j1)
                                    .getTextRanges()
                                    .get(i2)
                                    .setText(ax.getTextFrame().getParagraphs().get(j1).getTextRanges().get(i2).getText());
                                 if (sprenrx.getTextFrame().getParagraphs().get(j1).getTextRanges().get(i2).getFill() != null
                                    && ax.getTextFrame().getParagraphs().get(j1).getTextRanges().get(i2).getFill() != null
                                    && ax.getTextFrame().getParagraphs().get(j1).getTextRanges().get(i2).getFill().getFillType() == FillFormatType.SOLID) {
                                    sprenrx.getTextFrame().getParagraphs().get(j1).getTextRanges().get(i2).getFill().setFillType(FillFormatType.SOLID);
                                    sprenrx.getTextFrame()
                                       .getParagraphs()
                                       .get(j1)
                                       .getTextRanges()
                                       .get(i2)
                                       .getFill()
                                       .getSolidColor()
                                       .setColor(ax.getTextFrame().getParagraphs().get(j1).getTextRanges().get(i2).getFill().getSolidColor().getColor());
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               for (int k3 = l = 0; k3 < sprolr.spr_u2023__u2541_/* $VF was: spr‣╁ */().getCount(); k3 = ++l) {
                  sprtrr sprtrr = sprolr.spr_u2023__u2541_/* $VF was: spr‣╁ */().spr_u2534_/* $VF was: spr┴ */(l);
                  sprkkr sprkkr;
                  int k1;
                  if ((sprkkr = this.spr_u201D_.spr_u25A6__u253F_/* $VF was: spr▦┿ */(sprtrr.spr_u203B_.spr_u2019_, -1, -1, sprvgr.spr_u2018_)) != null) {
                     for (int l3 = k1 = 0; l3 < this.spr_uFE3B_.getShapes().getCount(); l3 = ++k1) {
                        IShape ishape;
                        if ((ishape = this.spr_uFE3B_.getShapes().get(k1)) instanceof sprenr
                           && ((sprenr)ishape).spr_u00A7__u2540_/* $VF was: spr§╀ */() != null
                           && ((sprenr)ishape).spr_u00A7__u2540_/* $VF was: spr§╀ */().equals(sprkkr.spr_u2018_)) {
                           if (((sprenr)ishape).getFill().getFillType() == FillFormatType.UN_DEFINED
                              && sprtrr.getFillFormat() != null
                              && sprtrr.getFillFormat().getFillType() != FillFormatType.UN_DEFINED
                              && sprtrr.getFillFormat().getFillType() != ((sprenr)ishape).getFill().getFillType()) {
                              ((sprenr)ishape).getFill().setFillType(sprtrr.getFillFormat().getFillType());
                           }

                           ColorType colortype = sprtrr.spr_u203B_.spr_u2026_.spr_u203C_.getColorType();
                           if (sprtrr.getFillFormat() != null && sprtrr.getFillFormat().getFillType() == FillFormatType.SOLID) {
                              if (colortype == ColorType.SCHEME) {
                                 sprodr sprodr = ishape.getParent()
                                    .spr_u2592__u2153_/* $VF was: spr▒⅓ */(SchemeColor.getSchemeColorFromValue(sprtrr.spr_u203B_.spr_u2026_.spr_u203C_.spr_u2018_))
                                    .spr_u2554__u2547_/* $VF was: spr╔╇ */();
                                 sprtrr.spr_u203B_.spr_u2026_.getSolidColor().spr_u2122__u2557_/* $VF was: spr™╗ */().spr_u257D__u253B_/* $VF was: spr╽┻ */(sprodr);
                                 ((sprenr)ishape).getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprodr.spr_u224C__u00B6_/* $VF was: spr≌¶ */());
                              } else {
                                 ((sprenr)ishape)
                                    .getFill()
                                    .getSolidColor()
                                    .spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprtrr.spr_u203B_.spr_u2026_.getSolidColor().spr_u2121__u2539_/* $VF was: spr℡┹ */());
                              }
                           }
                        }
                     }
                  }
               }
            }

            this.spr_uFE3B_.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
            if (this.spr_uFE3B_ != null && this.spr_uFE3B_.getShapes().getCount() > 0) {
               for (int i4 = j = 0; i4 < this.spr_uFE3B_.getShapes().getCount(); i4 = j) {
                  if (this.getDrawIndicatedShape()) {
                     ((Shape)this.spr_uFE3B_.getShapes().get(j))
                        .spr_u00B6_
                        .spr_u25A0__u253F_/* $VF was: spr■┿ */(
                           ((Shape)this.spr_uFE3B_.getShapes().get(j)).spr_u00B6_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + ((sprnpz)(Object)this.spr_u00B6_).spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                        );
                     ((Shape)this.spr_uFE3B_.getShapes().get(j)).spr_u00B6_.spr_u2514__u253F_/* $VF was: spr└┿ */(((Shape)this.spr_uFE3B_.getShapes().get(j)).spr_u00B6_.spr_u3181_() + ((sprnpz)(Object)this.spr_u00B6_).spr_u3181_());
                  }

                  IShape ishape2 = this.spr_uFE3B_.getShapes().get(j);
                  j++;
                  ((Shape)ishape2).spr_u2013_ = false;
               }
            }
         } else {
            this.spr_u2021_.spr_u251A__u253C_/* $VF was: spr┚┼ */().spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
         }

         if (this.getClick() != null) {
            sprdtz.spr_u253F__u25A1_/* $VF was: spr┿□ */();
         }
      }
   }

   public sprair spr_u2581__u253F_/* $VF was: spr▁┿ */(String s, sprjkr sprjkr, sprtgr sprtgr) {
      for (Object __recoveredObject1002 : sprtgr) { sprair sprair = (sprair)__recoveredObject1002;
         if (this.spr_u2507__u253F_/* $VF was: spr┇┿ */(sprair.spr_u00A9_, sprjkr) && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprair.spr_u2019_, s)) {
            return sprair;
         }
      }

      return null;
   }

   @Override
   public String spr_u2242__u253F_/* $VF was: spr≂┿ */() {
      StringBuilder stringbuilder = new StringBuilder();
      Iterator a;
      Iterator iterator1 = a = this.getNodes().iterator();

      while (iterator1.hasNext()) {
         sprckr ax = (sprckr)a.next();
         iterator1 = a;
         stringbuilder.append(ax.spr_u2242__u253F_/* $VF was: spr≂┿ */());
      }

      return stringbuilder.toString();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public com.spire.presentation.packages.sprwvn spr_u2247__u253F_(com.spire.presentation.packages.sprwvn arg0, com.spire.presentation.packages.sprwvn arg1, com.spire.presentation.packages.sprwvn arg2, com.spire.presentation.packages.sprwvn arg3, com.spire.presentation.packages.sprwvn arg4, com.spire.presentation.packages.sprckr arg5) {
      com.spire.presentation.packages.sprwvn recoveredValue1 = new com.spire.presentation.packages.sprwvn();
      com.spire.presentation.packages.sprwvn recoveredValue2 = recoveredValue1;
      int recoveredValue3 = ((com.spire.presentation.packages.sprwvn)(arg1)).size();
      joinrecoveredValue4: {
if (recoveredValue3 != 0) {
         
         break joinrecoveredValue4;
      } else {
         int recoveredValue6 = 0;
         int recoveredValue8 = (int)(recoveredValue6);
         int recoveredValue9 = (int)(0);
         loopExitrecoveredValue7: {
   looprecoveredValue10: while (true) {
            int recoveredValue11 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
            if (recoveredValue9 >= recoveredValue11) {
               
               break loopExitrecoveredValue7;
            } else {
               int recoveredValue13 = recoveredValue8 + (1);
               com.spire.presentation.packages.sprjkr recoveredValue14 = com.spire.presentation.packages.sprjkr.spr_u2018_;
               int recoveredValue15 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(arg1), (java.lang.Object)(recoveredValue14));
               int recoveredValue16 = (int)(recoveredValue13);
               int recoveredValue17 = (int)(recoveredValue13);
               recoveredValue8 = recoveredValue16;
               recoveredValue9 = recoveredValue17;
               continue looprecoveredValue10;
            }
         }
         }
         
         break joinrecoveredValue4;
      }
      }
      int recoveredValue19 = 1;
      int recoveredValue20 = 0;
      com.spire.presentation.packages.sprckr recoveredValue22 = (com.spire.presentation.packages.sprckr)(arg5);
      int recoveredValue23 = (int)(recoveredValue19);
      int recoveredValue24 = (int)(recoveredValue20);
      int recoveredValue25 = (int)(0);
      com.spire.presentation.packages.sprckr recoveredValue1702;
      int recoveredValue1703;
      int recoveredValue1704;
      loopExitrecoveredValue21: {
looprecoveredValue26: while (true) {
         int recoveredValue27 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
         if (recoveredValue25 >= recoveredValue27) {
            recoveredValue1702 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
recoveredValue1703 = (int)(recoveredValue23);
recoveredValue1704 = (int)(recoveredValue24);
            break loopExitrecoveredValue21;
         } else {
            int recoveredValue29 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
            int recoveredValue34;
            joinrecoveredValue30: {
      if (recoveredValue29 <= 1) {
               recoveredValue34 = (int)(recoveredValue23);
               break joinrecoveredValue30;
            } else {
               if (!(recoveredValue23 != 0)) {
                  return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
               }
               int recoveredValue32 = 0;
               recoveredValue34 = (int)(recoveredValue32);
               break joinrecoveredValue30;
            }
            }
            java.lang.Object recoveredValue35 = ((com.spire.presentation.packages.sprwvn)(arg0)).get((int)(recoveredValue24));
            com.spire.presentation.packages.sprojr recoveredValue36 = (com.spire.presentation.packages.sprojr)((java.lang.Object)(recoveredValue35));
            com.spire.presentation.packages.sprojr recoveredValue37 = recoveredValue36;
            java.lang.Object recoveredValue38 = ((com.spire.presentation.packages.sprwvn)(arg1)).get((int)(recoveredValue24));
            com.spire.presentation.packages.sprjkr recoveredValue39 = (com.spire.presentation.packages.sprjkr)((java.lang.Object)(recoveredValue38));
            com.spire.presentation.packages.sprjkr recoveredValue40 = recoveredValue39;
            int recoveredValue41 = 0;
            int recoveredValue42 = ((com.spire.presentation.packages.sprwvn)(arg3)).size();
            int recoveredValue51;
            joinrecoveredValue43: {
      if (recoveredValue42 == 0) {
               recoveredValue51 = (int)(recoveredValue41);
               break joinrecoveredValue43;
            } else {
               java.lang.Object recoveredValue45 = ((com.spire.presentation.packages.sprwvn)(arg3)).get((int)(recoveredValue24));
               java.lang.Integer recoveredValue46 = (java.lang.Integer)((java.lang.Object)(recoveredValue45));
               int recoveredValue47 = ((java.lang.Integer)(recoveredValue46)).intValue();
               int recoveredValue48 = (recoveredValue47 - 1);
               int recoveredValue49 = recoveredValue48;
               recoveredValue51 = (int)(recoveredValue49);
               break joinrecoveredValue43;
            }
            }
            int recoveredValue52 = 0;
            int recoveredValue53 = ((com.spire.presentation.packages.sprwvn)(arg2)).size();
            int recoveredValue61;
            joinrecoveredValue54: {
      if (recoveredValue53 == 0) {
               recoveredValue61 = (int)(recoveredValue52);
               break joinrecoveredValue54;
            } else {
               java.lang.Object recoveredValue56 = ((com.spire.presentation.packages.sprwvn)(arg2)).get((int)(recoveredValue24));
               java.lang.Integer recoveredValue57 = (java.lang.Integer)((java.lang.Object)(recoveredValue56));
               int recoveredValue58 = ((java.lang.Integer)(recoveredValue57)).intValue();
               int recoveredValue59 = recoveredValue58;
               recoveredValue61 = (int)(recoveredValue59);
               break joinrecoveredValue54;
            }
            }
            int recoveredValue62 = 1;
            int recoveredValue63 = ((com.spire.presentation.packages.sprwvn)(arg4)).size();
            int recoveredValue71;
            joinrecoveredValue64: {
      if (recoveredValue63 == 0) {
               recoveredValue71 = (int)(recoveredValue62);
               break joinrecoveredValue64;
            } else {
               java.lang.Object recoveredValue66 = ((com.spire.presentation.packages.sprwvn)(arg4)).get((int)(recoveredValue24));
               java.lang.Integer recoveredValue67 = (java.lang.Integer)((java.lang.Object)(recoveredValue66));
               int recoveredValue68 = ((java.lang.Integer)(recoveredValue67)).intValue();
               int recoveredValue69 = recoveredValue68;
               recoveredValue71 = (int)(recoveredValue69);
               break joinrecoveredValue64;
            }
            }
            int recoveredValue72 = 0;
            int recoveredValue73 = 0;
            int[] recoveredValue74 = com.spire.presentation.packages.sprwhr.spr_u203C_;
            int recoveredValue75 = ((com.spire.presentation.packages.sprojr)(recoveredValue37)).ordinal();
            int recoveredValue76 = recoveredValue74[recoveredValue75];
            com.spire.presentation.packages.sprckr recoveredValue1693;
            int recoveredValue1694;
            int recoveredValue1695;
            int recoveredValue1696;
            joinrecoveredValue77: {
      switch ((int)(recoveredValue76)) {
               case 1: {
               com.spire.presentation.packages.sprckr recoveredValue78 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
               int recoveredValue79 = (int)(recoveredValue34);
               int recoveredValue80 = (int)(recoveredValue72);
               int recoveredValue81 = (int)(recoveredValue73);
               com.spire.presentation.packages.sprckr recoveredValue82 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
               looprecoveredValue83: while (true) {
                  com.spire.presentation.packages.sprckr recoveredValue84 = recoveredValue82;
                  com.spire.presentation.packages.sprckr recoveredValue85 = (com.spire.presentation.packages.sprckr)(recoveredValue78);
                  int recoveredValue86 = (int)(recoveredValue79);
                  int recoveredValue87 = (int)(recoveredValue80);
                  int recoveredValue88 = (int)(recoveredValue81);
                  com.spire.presentation.packages.sprckr recoveredValue89 = (com.spire.presentation.packages.sprckr)(recoveredValue82);
                  looprecoveredValue90: while (true) {
                     com.spire.presentation.packages.sprckr recoveredValue91 = ((com.spire.presentation.packages.sprckr)(recoveredValue89)).spr_u2019_;
                     if (recoveredValue91 == null) {
                        recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue85);
      recoveredValue1694 = (int)(recoveredValue86);
      recoveredValue1695 = (int)(recoveredValue87);
      recoveredValue1696 = (int)(recoveredValue88);
                        break joinrecoveredValue77;
                     } else {
                        com.spire.presentation.packages.sprckr recoveredValue93 = ((com.spire.presentation.packages.sprckr)(recoveredValue85)).spr_u2019_;
                        com.spire.presentation.packages.sprckr recoveredValue94 = recoveredValue93;
                        com.spire.presentation.packages.sprair recoveredValue95 = ((com.spire.presentation.packages.sprckr)(recoveredValue93)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                        com.spire.presentation.packages.sprair recoveredValue96 = recoveredValue95;
                        if (recoveredValue95 != null) {
                           if (recoveredValue88 < recoveredValue61) {
                              if (recoveredValue87 < recoveredValue51) {
                                 int recoveredValue97 = recoveredValue87 + (1);
                                 com.spire.presentation.packages.sprckr recoveredValue98 = (com.spire.presentation.packages.sprckr)(recoveredValue85);
                                 int recoveredValue99 = (int)(recoveredValue86);
                                 int recoveredValue100 = (int)(recoveredValue97);
                                 int recoveredValue101 = (int)(recoveredValue88);
                                 com.spire.presentation.packages.sprckr recoveredValue102 = (com.spire.presentation.packages.sprckr)(recoveredValue94);
                                 recoveredValue85 = recoveredValue98;
                                 recoveredValue86 = recoveredValue99;
                                 recoveredValue87 = recoveredValue100;
                                 recoveredValue88 = recoveredValue101;
                                 recoveredValue89 = recoveredValue102;
                                 continue looprecoveredValue90;
                              } else {
                                 int recoveredValue103 = (recoveredValue87 % recoveredValue71);
                                 if (recoveredValue103 != 0) {
                                    int recoveredValue104 = recoveredValue87 + (1);
                                    com.spire.presentation.packages.sprckr recoveredValue105 = (com.spire.presentation.packages.sprckr)(recoveredValue85);
                                    int recoveredValue106 = (int)(recoveredValue86);
                                    int recoveredValue107 = (int)(recoveredValue104);
                                    int recoveredValue108 = (int)(recoveredValue88);
                                    com.spire.presentation.packages.sprckr recoveredValue109 = (com.spire.presentation.packages.sprckr)(recoveredValue94);
                                    recoveredValue85 = recoveredValue105;
                                    recoveredValue86 = recoveredValue106;
                                    recoveredValue87 = recoveredValue107;
                                    recoveredValue88 = recoveredValue108;
                                    recoveredValue89 = recoveredValue109;
                                    continue looprecoveredValue90;
                                 } else {
                                    int recoveredValue110 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                    int recoveredValue111 = recoveredValue88 + (1);
                                    if (recoveredValue110 <= 1) {
                                       int recoveredValue112 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue96));
                                       int recoveredValue113 = recoveredValue87 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue114 = (com.spire.presentation.packages.sprckr)(recoveredValue85);
                                       int recoveredValue115 = (int)(recoveredValue86);
                                       int recoveredValue116 = (int)(recoveredValue113);
                                       int recoveredValue117 = (int)(recoveredValue111);
                                       com.spire.presentation.packages.sprckr recoveredValue118 = (com.spire.presentation.packages.sprckr)(recoveredValue94);
                                       recoveredValue85 = recoveredValue114;
                                       recoveredValue86 = recoveredValue115;
                                       recoveredValue87 = recoveredValue116;
                                       recoveredValue88 = recoveredValue117;
                                       recoveredValue89 = recoveredValue118;
                                       continue looprecoveredValue90;
                                    } else {
                                       int recoveredValue119 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                       int recoveredValue120 = (recoveredValue119 - 1);
                                       if (recoveredValue24 >= recoveredValue120) {
                                          int recoveredValue121 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue96));
                                          int recoveredValue122 = recoveredValue87 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue123 = (com.spire.presentation.packages.sprckr)(recoveredValue85);
                                          int recoveredValue124 = (int)(recoveredValue86);
                                          int recoveredValue125 = (int)(recoveredValue122);
                                          int recoveredValue126 = (int)(recoveredValue111);
                                          com.spire.presentation.packages.sprckr recoveredValue127 = (com.spire.presentation.packages.sprckr)(recoveredValue94);
                                          recoveredValue85 = recoveredValue123;
                                          recoveredValue86 = recoveredValue124;
                                          recoveredValue87 = recoveredValue125;
                                          recoveredValue88 = recoveredValue126;
                                          recoveredValue89 = recoveredValue127;
                                          continue looprecoveredValue90;
                                       } else {
                                          com.spire.presentation.packages.sprckr recoveredValue128 = recoveredValue94;
                                          int recoveredValue129 = 1;
                                          recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue128);
      recoveredValue1694 = (int)(recoveredValue129);
      recoveredValue1695 = (int)(recoveredValue87);
      recoveredValue1696 = (int)(recoveredValue111);
                                          break joinrecoveredValue77;
                                       }
                                    }
                                 }
                              }
                           } else {
                              if (recoveredValue61 <= 0) {
                                 if (recoveredValue87 < recoveredValue51) {
                                    int recoveredValue131 = recoveredValue87 + (1);
                                    com.spire.presentation.packages.sprckr recoveredValue132 = (com.spire.presentation.packages.sprckr)(recoveredValue85);
                                    int recoveredValue133 = (int)(recoveredValue86);
                                    int recoveredValue134 = (int)(recoveredValue131);
                                    int recoveredValue135 = (int)(recoveredValue88);
                                    com.spire.presentation.packages.sprckr recoveredValue136 = (com.spire.presentation.packages.sprckr)(recoveredValue94);
                                    recoveredValue85 = recoveredValue132;
                                    recoveredValue86 = recoveredValue133;
                                    recoveredValue87 = recoveredValue134;
                                    recoveredValue88 = recoveredValue135;
                                    recoveredValue89 = recoveredValue136;
                                    continue looprecoveredValue90;
                                 } else {
                                    int recoveredValue137 = (recoveredValue87 % recoveredValue71);
                                    if (recoveredValue137 != 0) {
                                       int recoveredValue138 = recoveredValue87 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue139 = (com.spire.presentation.packages.sprckr)(recoveredValue85);
                                       int recoveredValue140 = (int)(recoveredValue86);
                                       int recoveredValue141 = (int)(recoveredValue138);
                                       int recoveredValue142 = (int)(recoveredValue88);
                                       com.spire.presentation.packages.sprckr recoveredValue143 = (com.spire.presentation.packages.sprckr)(recoveredValue94);
                                       recoveredValue85 = recoveredValue139;
                                       recoveredValue86 = recoveredValue140;
                                       recoveredValue87 = recoveredValue141;
                                       recoveredValue88 = recoveredValue142;
                                       recoveredValue89 = recoveredValue143;
                                       continue looprecoveredValue90;
                                    } else {
                                       int recoveredValue144 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                       int recoveredValue145 = recoveredValue88 + (1);
                                       if (recoveredValue144 <= 1) {
                                          int recoveredValue146 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue96));
                                          int recoveredValue147 = recoveredValue87 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue148 = (com.spire.presentation.packages.sprckr)(recoveredValue85);
                                          int recoveredValue149 = (int)(recoveredValue86);
                                          int recoveredValue150 = (int)(recoveredValue147);
                                          int recoveredValue151 = (int)(recoveredValue145);
                                          com.spire.presentation.packages.sprckr recoveredValue152 = (com.spire.presentation.packages.sprckr)(recoveredValue94);
                                          recoveredValue85 = recoveredValue148;
                                          recoveredValue86 = recoveredValue149;
                                          recoveredValue87 = recoveredValue150;
                                          recoveredValue88 = recoveredValue151;
                                          recoveredValue89 = recoveredValue152;
                                          continue looprecoveredValue90;
                                       } else {
                                          int recoveredValue153 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                          int recoveredValue154 = (recoveredValue153 - 1);
                                          if (recoveredValue24 >= recoveredValue154) {
                                             int recoveredValue155 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue96));
                                             int recoveredValue156 = recoveredValue87 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue157 = (com.spire.presentation.packages.sprckr)(recoveredValue85);
                                             int recoveredValue158 = (int)(recoveredValue86);
                                             int recoveredValue159 = (int)(recoveredValue156);
                                             int recoveredValue160 = (int)(recoveredValue145);
                                             com.spire.presentation.packages.sprckr recoveredValue161 = (com.spire.presentation.packages.sprckr)(recoveredValue94);
                                             recoveredValue85 = recoveredValue157;
                                             recoveredValue86 = recoveredValue158;
                                             recoveredValue87 = recoveredValue159;
                                             recoveredValue88 = recoveredValue160;
                                             recoveredValue89 = recoveredValue161;
                                             continue looprecoveredValue90;
                                          } else {
                                             com.spire.presentation.packages.sprckr recoveredValue162 = recoveredValue94;
                                             int recoveredValue163 = 1;
                                             recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue162);
      recoveredValue1694 = (int)(recoveredValue163);
      recoveredValue1695 = (int)(recoveredValue87);
      recoveredValue1696 = (int)(recoveredValue145);
                                             break joinrecoveredValue77;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue85);
      recoveredValue1694 = (int)(recoveredValue86);
      recoveredValue1695 = (int)(recoveredValue87);
      recoveredValue1696 = (int)(recoveredValue88);
                                 break joinrecoveredValue77;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprckr recoveredValue166 = (com.spire.presentation.packages.sprckr)(recoveredValue85);
                           int recoveredValue167 = (int)(recoveredValue86);
                           int recoveredValue168 = (int)(recoveredValue87);
                           int recoveredValue169 = (int)(recoveredValue88);
                           com.spire.presentation.packages.sprckr recoveredValue170 = (com.spire.presentation.packages.sprckr)(recoveredValue94);
                           recoveredValue85 = recoveredValue166;
                           recoveredValue86 = recoveredValue167;
                           recoveredValue87 = recoveredValue168;
                           recoveredValue88 = recoveredValue169;
                           recoveredValue89 = recoveredValue170;
                           continue looprecoveredValue90;
                        }
                     }
                  }
               }
               }
               case 2: {
               com.spire.presentation.packages.sprckr recoveredValue171 = recoveredValue22;
               com.spire.presentation.packages.sprair recoveredValue172 = ((com.spire.presentation.packages.sprckr)(recoveredValue22)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
               com.spire.presentation.packages.sprair recoveredValue173 = recoveredValue172;
               if (recoveredValue172 == null) {
                  com.spire.presentation.packages.sprckr recoveredValue174 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
                  int recoveredValue175 = (int)(recoveredValue34);
                  int recoveredValue176 = (int)(recoveredValue72);
                  int recoveredValue177 = (int)(recoveredValue73);
                  com.spire.presentation.packages.sprckr recoveredValue178 = (com.spire.presentation.packages.sprckr)(recoveredValue171);
                  looprecoveredValue179: while (true) {
                     com.spire.presentation.packages.sprckr recoveredValue180 = ((com.spire.presentation.packages.sprckr)(recoveredValue178)).spr_u2019_;
                     if (recoveredValue180 == null) {
                        recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue174);
      recoveredValue1694 = (int)(recoveredValue175);
      recoveredValue1695 = (int)(recoveredValue176);
      recoveredValue1696 = (int)(recoveredValue177);
                        break joinrecoveredValue77;
                     } else {
                        com.spire.presentation.packages.sprckr recoveredValue182 = ((com.spire.presentation.packages.sprckr)(recoveredValue174)).spr_u2019_;
                        com.spire.presentation.packages.sprckr recoveredValue183 = recoveredValue182;
                        com.spire.presentation.packages.sprair recoveredValue184 = ((com.spire.presentation.packages.sprckr)(recoveredValue182)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                        com.spire.presentation.packages.sprair recoveredValue185 = recoveredValue184;
                        if (recoveredValue184 != null) {
                           if (recoveredValue177 < recoveredValue61) {
                              if (recoveredValue176 < recoveredValue51) {
                                 int recoveredValue186 = recoveredValue176 + (1);
                                 com.spire.presentation.packages.sprckr recoveredValue187 = (com.spire.presentation.packages.sprckr)(recoveredValue174);
                                 int recoveredValue188 = (int)(recoveredValue175);
                                 int recoveredValue189 = (int)(recoveredValue186);
                                 int recoveredValue190 = (int)(recoveredValue177);
                                 com.spire.presentation.packages.sprckr recoveredValue191 = (com.spire.presentation.packages.sprckr)(recoveredValue183);
                                 recoveredValue174 = recoveredValue187;
                                 recoveredValue175 = recoveredValue188;
                                 recoveredValue176 = recoveredValue189;
                                 recoveredValue177 = recoveredValue190;
                                 recoveredValue178 = recoveredValue191;
                                 continue looprecoveredValue179;
                              } else {
                                 int recoveredValue192 = (recoveredValue176 % recoveredValue71);
                                 if (recoveredValue192 != 0) {
                                    int recoveredValue193 = recoveredValue176 + (1);
                                    com.spire.presentation.packages.sprckr recoveredValue194 = (com.spire.presentation.packages.sprckr)(recoveredValue174);
                                    int recoveredValue195 = (int)(recoveredValue175);
                                    int recoveredValue196 = (int)(recoveredValue193);
                                    int recoveredValue197 = (int)(recoveredValue177);
                                    com.spire.presentation.packages.sprckr recoveredValue198 = (com.spire.presentation.packages.sprckr)(recoveredValue183);
                                    recoveredValue174 = recoveredValue194;
                                    recoveredValue175 = recoveredValue195;
                                    recoveredValue176 = recoveredValue196;
                                    recoveredValue177 = recoveredValue197;
                                    recoveredValue178 = recoveredValue198;
                                    continue looprecoveredValue179;
                                 } else {
                                    int recoveredValue199 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                    int recoveredValue200 = recoveredValue177 + (1);
                                    if (recoveredValue199 <= 1) {
                                       int recoveredValue201 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue185));
                                       int recoveredValue202 = recoveredValue176 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue203 = (com.spire.presentation.packages.sprckr)(recoveredValue174);
                                       int recoveredValue204 = (int)(recoveredValue175);
                                       int recoveredValue205 = (int)(recoveredValue202);
                                       int recoveredValue206 = (int)(recoveredValue200);
                                       com.spire.presentation.packages.sprckr recoveredValue207 = (com.spire.presentation.packages.sprckr)(recoveredValue183);
                                       recoveredValue174 = recoveredValue203;
                                       recoveredValue175 = recoveredValue204;
                                       recoveredValue176 = recoveredValue205;
                                       recoveredValue177 = recoveredValue206;
                                       recoveredValue178 = recoveredValue207;
                                       continue looprecoveredValue179;
                                    } else {
                                       int recoveredValue208 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                       int recoveredValue209 = (recoveredValue208 - 1);
                                       if (recoveredValue24 >= recoveredValue209) {
                                          int recoveredValue210 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue185));
                                          int recoveredValue211 = recoveredValue176 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue212 = (com.spire.presentation.packages.sprckr)(recoveredValue174);
                                          int recoveredValue213 = (int)(recoveredValue175);
                                          int recoveredValue214 = (int)(recoveredValue211);
                                          int recoveredValue215 = (int)(recoveredValue200);
                                          com.spire.presentation.packages.sprckr recoveredValue216 = (com.spire.presentation.packages.sprckr)(recoveredValue183);
                                          recoveredValue174 = recoveredValue212;
                                          recoveredValue175 = recoveredValue213;
                                          recoveredValue176 = recoveredValue214;
                                          recoveredValue177 = recoveredValue215;
                                          recoveredValue178 = recoveredValue216;
                                          continue looprecoveredValue179;
                                       } else {
                                          com.spire.presentation.packages.sprckr recoveredValue217 = recoveredValue183;
                                          int recoveredValue218 = 1;
                                          recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue217);
      recoveredValue1694 = (int)(recoveredValue218);
      recoveredValue1695 = (int)(recoveredValue176);
      recoveredValue1696 = (int)(recoveredValue200);
                                          break joinrecoveredValue77;
                                       }
                                    }
                                 }
                              }
                           } else {
                              if (recoveredValue61 <= 0) {
                                 if (recoveredValue176 < recoveredValue51) {
                                    int recoveredValue220 = recoveredValue176 + (1);
                                    com.spire.presentation.packages.sprckr recoveredValue221 = (com.spire.presentation.packages.sprckr)(recoveredValue174);
                                    int recoveredValue222 = (int)(recoveredValue175);
                                    int recoveredValue223 = (int)(recoveredValue220);
                                    int recoveredValue224 = (int)(recoveredValue177);
                                    com.spire.presentation.packages.sprckr recoveredValue225 = (com.spire.presentation.packages.sprckr)(recoveredValue183);
                                    recoveredValue174 = recoveredValue221;
                                    recoveredValue175 = recoveredValue222;
                                    recoveredValue176 = recoveredValue223;
                                    recoveredValue177 = recoveredValue224;
                                    recoveredValue178 = recoveredValue225;
                                    continue looprecoveredValue179;
                                 } else {
                                    int recoveredValue226 = (recoveredValue176 % recoveredValue71);
                                    if (recoveredValue226 != 0) {
                                       int recoveredValue227 = recoveredValue176 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue228 = (com.spire.presentation.packages.sprckr)(recoveredValue174);
                                       int recoveredValue229 = (int)(recoveredValue175);
                                       int recoveredValue230 = (int)(recoveredValue227);
                                       int recoveredValue231 = (int)(recoveredValue177);
                                       com.spire.presentation.packages.sprckr recoveredValue232 = (com.spire.presentation.packages.sprckr)(recoveredValue183);
                                       recoveredValue174 = recoveredValue228;
                                       recoveredValue175 = recoveredValue229;
                                       recoveredValue176 = recoveredValue230;
                                       recoveredValue177 = recoveredValue231;
                                       recoveredValue178 = recoveredValue232;
                                       continue looprecoveredValue179;
                                    } else {
                                       int recoveredValue233 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                       int recoveredValue234 = recoveredValue177 + (1);
                                       if (recoveredValue233 <= 1) {
                                          int recoveredValue235 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue185));
                                          int recoveredValue236 = recoveredValue176 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue237 = (com.spire.presentation.packages.sprckr)(recoveredValue174);
                                          int recoveredValue238 = (int)(recoveredValue175);
                                          int recoveredValue239 = (int)(recoveredValue236);
                                          int recoveredValue240 = (int)(recoveredValue234);
                                          com.spire.presentation.packages.sprckr recoveredValue241 = (com.spire.presentation.packages.sprckr)(recoveredValue183);
                                          recoveredValue174 = recoveredValue237;
                                          recoveredValue175 = recoveredValue238;
                                          recoveredValue176 = recoveredValue239;
                                          recoveredValue177 = recoveredValue240;
                                          recoveredValue178 = recoveredValue241;
                                          continue looprecoveredValue179;
                                       } else {
                                          int recoveredValue242 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                          int recoveredValue243 = (recoveredValue242 - 1);
                                          if (recoveredValue24 >= recoveredValue243) {
                                             int recoveredValue244 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue185));
                                             int recoveredValue245 = recoveredValue176 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue246 = (com.spire.presentation.packages.sprckr)(recoveredValue174);
                                             int recoveredValue247 = (int)(recoveredValue175);
                                             int recoveredValue248 = (int)(recoveredValue245);
                                             int recoveredValue249 = (int)(recoveredValue234);
                                             com.spire.presentation.packages.sprckr recoveredValue250 = (com.spire.presentation.packages.sprckr)(recoveredValue183);
                                             recoveredValue174 = recoveredValue246;
                                             recoveredValue175 = recoveredValue247;
                                             recoveredValue176 = recoveredValue248;
                                             recoveredValue177 = recoveredValue249;
                                             recoveredValue178 = recoveredValue250;
                                             continue looprecoveredValue179;
                                          } else {
                                             com.spire.presentation.packages.sprckr recoveredValue251 = recoveredValue183;
                                             int recoveredValue252 = 1;
                                             recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue251);
      recoveredValue1694 = (int)(recoveredValue252);
      recoveredValue1695 = (int)(recoveredValue176);
      recoveredValue1696 = (int)(recoveredValue234);
                                             break joinrecoveredValue77;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue174);
      recoveredValue1694 = (int)(recoveredValue175);
      recoveredValue1695 = (int)(recoveredValue176);
      recoveredValue1696 = (int)(recoveredValue177);
                                 break joinrecoveredValue77;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprckr recoveredValue255 = (com.spire.presentation.packages.sprckr)(recoveredValue174);
                           int recoveredValue256 = (int)(recoveredValue175);
                           int recoveredValue257 = (int)(recoveredValue176);
                           int recoveredValue258 = (int)(recoveredValue177);
                           com.spire.presentation.packages.sprckr recoveredValue259 = (com.spire.presentation.packages.sprckr)(recoveredValue183);
                           recoveredValue174 = recoveredValue255;
                           recoveredValue175 = recoveredValue256;
                           recoveredValue176 = recoveredValue257;
                           recoveredValue177 = recoveredValue258;
                           recoveredValue178 = recoveredValue259;
                           continue looprecoveredValue179;
                        }
                     }
                  }
               } else {
                  if (recoveredValue72 < recoveredValue51) {
                     int recoveredValue260 = recoveredValue72 + (1);
                     com.spire.presentation.packages.sprckr recoveredValue261 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
                     int recoveredValue262 = (int)(recoveredValue34);
                     int recoveredValue263 = (int)(recoveredValue260);
                     int recoveredValue264 = (int)(recoveredValue73);
                     com.spire.presentation.packages.sprckr recoveredValue265 = (com.spire.presentation.packages.sprckr)(recoveredValue171);
                     looprecoveredValue266: while (true) {
                        com.spire.presentation.packages.sprckr recoveredValue267 = ((com.spire.presentation.packages.sprckr)(recoveredValue265)).spr_u2019_;
                        if (recoveredValue267 == null) {
                           recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue261);
      recoveredValue1694 = (int)(recoveredValue262);
      recoveredValue1695 = (int)(recoveredValue263);
      recoveredValue1696 = (int)(recoveredValue264);
                           break joinrecoveredValue77;
                        } else {
                           com.spire.presentation.packages.sprckr recoveredValue269 = ((com.spire.presentation.packages.sprckr)(recoveredValue261)).spr_u2019_;
                           com.spire.presentation.packages.sprckr recoveredValue270 = recoveredValue269;
                           com.spire.presentation.packages.sprair recoveredValue271 = ((com.spire.presentation.packages.sprckr)(recoveredValue269)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                           com.spire.presentation.packages.sprair recoveredValue272 = recoveredValue271;
                           if (recoveredValue271 != null) {
                              if (recoveredValue264 < recoveredValue61) {
                                 if (recoveredValue263 < recoveredValue51) {
                                    int recoveredValue273 = recoveredValue263 + (1);
                                    com.spire.presentation.packages.sprckr recoveredValue274 = (com.spire.presentation.packages.sprckr)(recoveredValue261);
                                    int recoveredValue275 = (int)(recoveredValue262);
                                    int recoveredValue276 = (int)(recoveredValue273);
                                    int recoveredValue277 = (int)(recoveredValue264);
                                    com.spire.presentation.packages.sprckr recoveredValue278 = (com.spire.presentation.packages.sprckr)(recoveredValue270);
                                    recoveredValue261 = recoveredValue274;
                                    recoveredValue262 = recoveredValue275;
                                    recoveredValue263 = recoveredValue276;
                                    recoveredValue264 = recoveredValue277;
                                    recoveredValue265 = recoveredValue278;
                                    continue looprecoveredValue266;
                                 } else {
                                    int recoveredValue279 = (recoveredValue263 % recoveredValue71);
                                    if (recoveredValue279 != 0) {
                                       int recoveredValue280 = recoveredValue263 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue281 = (com.spire.presentation.packages.sprckr)(recoveredValue261);
                                       int recoveredValue282 = (int)(recoveredValue262);
                                       int recoveredValue283 = (int)(recoveredValue280);
                                       int recoveredValue284 = (int)(recoveredValue264);
                                       com.spire.presentation.packages.sprckr recoveredValue285 = (com.spire.presentation.packages.sprckr)(recoveredValue270);
                                       recoveredValue261 = recoveredValue281;
                                       recoveredValue262 = recoveredValue282;
                                       recoveredValue263 = recoveredValue283;
                                       recoveredValue264 = recoveredValue284;
                                       recoveredValue265 = recoveredValue285;
                                       continue looprecoveredValue266;
                                    } else {
                                       int recoveredValue286 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                       int recoveredValue287 = recoveredValue264 + (1);
                                       if (recoveredValue286 <= 1) {
                                          int recoveredValue288 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue272));
                                          int recoveredValue289 = recoveredValue263 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue290 = (com.spire.presentation.packages.sprckr)(recoveredValue261);
                                          int recoveredValue291 = (int)(recoveredValue262);
                                          int recoveredValue292 = (int)(recoveredValue289);
                                          int recoveredValue293 = (int)(recoveredValue287);
                                          com.spire.presentation.packages.sprckr recoveredValue294 = (com.spire.presentation.packages.sprckr)(recoveredValue270);
                                          recoveredValue261 = recoveredValue290;
                                          recoveredValue262 = recoveredValue291;
                                          recoveredValue263 = recoveredValue292;
                                          recoveredValue264 = recoveredValue293;
                                          recoveredValue265 = recoveredValue294;
                                          continue looprecoveredValue266;
                                       } else {
                                          int recoveredValue295 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                          int recoveredValue296 = (recoveredValue295 - 1);
                                          if (recoveredValue24 >= recoveredValue296) {
                                             int recoveredValue297 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue272));
                                             int recoveredValue298 = recoveredValue263 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue299 = (com.spire.presentation.packages.sprckr)(recoveredValue261);
                                             int recoveredValue300 = (int)(recoveredValue262);
                                             int recoveredValue301 = (int)(recoveredValue298);
                                             int recoveredValue302 = (int)(recoveredValue287);
                                             com.spire.presentation.packages.sprckr recoveredValue303 = (com.spire.presentation.packages.sprckr)(recoveredValue270);
                                             recoveredValue261 = recoveredValue299;
                                             recoveredValue262 = recoveredValue300;
                                             recoveredValue263 = recoveredValue301;
                                             recoveredValue264 = recoveredValue302;
                                             recoveredValue265 = recoveredValue303;
                                             continue looprecoveredValue266;
                                          } else {
                                             com.spire.presentation.packages.sprckr recoveredValue304 = recoveredValue270;
                                             int recoveredValue305 = 1;
                                             recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue304);
      recoveredValue1694 = (int)(recoveredValue305);
      recoveredValue1695 = (int)(recoveredValue263);
      recoveredValue1696 = (int)(recoveredValue287);
                                             break joinrecoveredValue77;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 if (recoveredValue61 <= 0) {
                                    if (recoveredValue263 < recoveredValue51) {
                                       int recoveredValue307 = recoveredValue263 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue308 = (com.spire.presentation.packages.sprckr)(recoveredValue261);
                                       int recoveredValue309 = (int)(recoveredValue262);
                                       int recoveredValue310 = (int)(recoveredValue307);
                                       int recoveredValue311 = (int)(recoveredValue264);
                                       com.spire.presentation.packages.sprckr recoveredValue312 = (com.spire.presentation.packages.sprckr)(recoveredValue270);
                                       recoveredValue261 = recoveredValue308;
                                       recoveredValue262 = recoveredValue309;
                                       recoveredValue263 = recoveredValue310;
                                       recoveredValue264 = recoveredValue311;
                                       recoveredValue265 = recoveredValue312;
                                       continue looprecoveredValue266;
                                    } else {
                                       int recoveredValue313 = (recoveredValue263 % recoveredValue71);
                                       if (recoveredValue313 != 0) {
                                          int recoveredValue314 = recoveredValue263 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue315 = (com.spire.presentation.packages.sprckr)(recoveredValue261);
                                          int recoveredValue316 = (int)(recoveredValue262);
                                          int recoveredValue317 = (int)(recoveredValue314);
                                          int recoveredValue318 = (int)(recoveredValue264);
                                          com.spire.presentation.packages.sprckr recoveredValue319 = (com.spire.presentation.packages.sprckr)(recoveredValue270);
                                          recoveredValue261 = recoveredValue315;
                                          recoveredValue262 = recoveredValue316;
                                          recoveredValue263 = recoveredValue317;
                                          recoveredValue264 = recoveredValue318;
                                          recoveredValue265 = recoveredValue319;
                                          continue looprecoveredValue266;
                                       } else {
                                          int recoveredValue320 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                          int recoveredValue321 = recoveredValue264 + (1);
                                          if (recoveredValue320 <= 1) {
                                             int recoveredValue322 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue272));
                                             int recoveredValue323 = recoveredValue263 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue324 = (com.spire.presentation.packages.sprckr)(recoveredValue261);
                                             int recoveredValue325 = (int)(recoveredValue262);
                                             int recoveredValue326 = (int)(recoveredValue323);
                                             int recoveredValue327 = (int)(recoveredValue321);
                                             com.spire.presentation.packages.sprckr recoveredValue328 = (com.spire.presentation.packages.sprckr)(recoveredValue270);
                                             recoveredValue261 = recoveredValue324;
                                             recoveredValue262 = recoveredValue325;
                                             recoveredValue263 = recoveredValue326;
                                             recoveredValue264 = recoveredValue327;
                                             recoveredValue265 = recoveredValue328;
                                             continue looprecoveredValue266;
                                          } else {
                                             int recoveredValue329 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                             int recoveredValue330 = (recoveredValue329 - 1);
                                             if (recoveredValue24 >= recoveredValue330) {
                                                int recoveredValue331 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue272));
                                                int recoveredValue332 = recoveredValue263 + (1);
                                                com.spire.presentation.packages.sprckr recoveredValue333 = (com.spire.presentation.packages.sprckr)(recoveredValue261);
                                                int recoveredValue334 = (int)(recoveredValue262);
                                                int recoveredValue335 = (int)(recoveredValue332);
                                                int recoveredValue336 = (int)(recoveredValue321);
                                                com.spire.presentation.packages.sprckr recoveredValue337 = (com.spire.presentation.packages.sprckr)(recoveredValue270);
                                                recoveredValue261 = recoveredValue333;
                                                recoveredValue262 = recoveredValue334;
                                                recoveredValue263 = recoveredValue335;
                                                recoveredValue264 = recoveredValue336;
                                                recoveredValue265 = recoveredValue337;
                                                continue looprecoveredValue266;
                                             } else {
                                                com.spire.presentation.packages.sprckr recoveredValue338 = recoveredValue270;
                                                int recoveredValue339 = 1;
                                                recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue338);
      recoveredValue1694 = (int)(recoveredValue339);
      recoveredValue1695 = (int)(recoveredValue263);
      recoveredValue1696 = (int)(recoveredValue321);
                                                break joinrecoveredValue77;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue261);
      recoveredValue1694 = (int)(recoveredValue262);
      recoveredValue1695 = (int)(recoveredValue263);
      recoveredValue1696 = (int)(recoveredValue264);
                                    break joinrecoveredValue77;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprckr recoveredValue342 = (com.spire.presentation.packages.sprckr)(recoveredValue261);
                              int recoveredValue343 = (int)(recoveredValue262);
                              int recoveredValue344 = (int)(recoveredValue263);
                              int recoveredValue345 = (int)(recoveredValue264);
                              com.spire.presentation.packages.sprckr recoveredValue346 = (com.spire.presentation.packages.sprckr)(recoveredValue270);
                              recoveredValue261 = recoveredValue342;
                              recoveredValue262 = recoveredValue343;
                              recoveredValue263 = recoveredValue344;
                              recoveredValue264 = recoveredValue345;
                              recoveredValue265 = recoveredValue346;
                              continue looprecoveredValue266;
                           }
                        }
                     }
                  } else {
                     int recoveredValue347 = (recoveredValue72 % recoveredValue71);
                     if (recoveredValue347 != 0) {
                        int recoveredValue348 = recoveredValue72 + (1);
                        com.spire.presentation.packages.sprckr recoveredValue349 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
                        int recoveredValue350 = (int)(recoveredValue34);
                        int recoveredValue351 = (int)(recoveredValue348);
                        int recoveredValue352 = (int)(recoveredValue73);
                        com.spire.presentation.packages.sprckr recoveredValue353 = (com.spire.presentation.packages.sprckr)(recoveredValue171);
                        looprecoveredValue354: while (true) {
                           com.spire.presentation.packages.sprckr recoveredValue355 = ((com.spire.presentation.packages.sprckr)(recoveredValue353)).spr_u2019_;
                           if (recoveredValue355 == null) {
                              recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue349);
      recoveredValue1694 = (int)(recoveredValue350);
      recoveredValue1695 = (int)(recoveredValue351);
      recoveredValue1696 = (int)(recoveredValue352);
                              break joinrecoveredValue77;
                           } else {
                              com.spire.presentation.packages.sprckr recoveredValue357 = ((com.spire.presentation.packages.sprckr)(recoveredValue349)).spr_u2019_;
                              com.spire.presentation.packages.sprckr recoveredValue358 = recoveredValue357;
                              com.spire.presentation.packages.sprair recoveredValue359 = ((com.spire.presentation.packages.sprckr)(recoveredValue357)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                              com.spire.presentation.packages.sprair recoveredValue360 = recoveredValue359;
                              if (recoveredValue359 != null) {
                                 if (recoveredValue352 < recoveredValue61) {
                                    if (recoveredValue351 < recoveredValue51) {
                                       int recoveredValue361 = recoveredValue351 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue362 = (com.spire.presentation.packages.sprckr)(recoveredValue349);
                                       int recoveredValue363 = (int)(recoveredValue350);
                                       int recoveredValue364 = (int)(recoveredValue361);
                                       int recoveredValue365 = (int)(recoveredValue352);
                                       com.spire.presentation.packages.sprckr recoveredValue366 = (com.spire.presentation.packages.sprckr)(recoveredValue358);
                                       recoveredValue349 = recoveredValue362;
                                       recoveredValue350 = recoveredValue363;
                                       recoveredValue351 = recoveredValue364;
                                       recoveredValue352 = recoveredValue365;
                                       recoveredValue353 = recoveredValue366;
                                       continue looprecoveredValue354;
                                    } else {
                                       int recoveredValue367 = (recoveredValue351 % recoveredValue71);
                                       if (recoveredValue367 != 0) {
                                          int recoveredValue368 = recoveredValue351 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue369 = (com.spire.presentation.packages.sprckr)(recoveredValue349);
                                          int recoveredValue370 = (int)(recoveredValue350);
                                          int recoveredValue371 = (int)(recoveredValue368);
                                          int recoveredValue372 = (int)(recoveredValue352);
                                          com.spire.presentation.packages.sprckr recoveredValue373 = (com.spire.presentation.packages.sprckr)(recoveredValue358);
                                          recoveredValue349 = recoveredValue369;
                                          recoveredValue350 = recoveredValue370;
                                          recoveredValue351 = recoveredValue371;
                                          recoveredValue352 = recoveredValue372;
                                          recoveredValue353 = recoveredValue373;
                                          continue looprecoveredValue354;
                                       } else {
                                          int recoveredValue374 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                          int recoveredValue375 = recoveredValue352 + (1);
                                          if (recoveredValue374 <= 1) {
                                             int recoveredValue376 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue360));
                                             int recoveredValue377 = recoveredValue351 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue378 = (com.spire.presentation.packages.sprckr)(recoveredValue349);
                                             int recoveredValue379 = (int)(recoveredValue350);
                                             int recoveredValue380 = (int)(recoveredValue377);
                                             int recoveredValue381 = (int)(recoveredValue375);
                                             com.spire.presentation.packages.sprckr recoveredValue382 = (com.spire.presentation.packages.sprckr)(recoveredValue358);
                                             recoveredValue349 = recoveredValue378;
                                             recoveredValue350 = recoveredValue379;
                                             recoveredValue351 = recoveredValue380;
                                             recoveredValue352 = recoveredValue381;
                                             recoveredValue353 = recoveredValue382;
                                             continue looprecoveredValue354;
                                          } else {
                                             int recoveredValue383 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                             int recoveredValue384 = (recoveredValue383 - 1);
                                             if (recoveredValue24 >= recoveredValue384) {
                                                int recoveredValue385 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue360));
                                                int recoveredValue386 = recoveredValue351 + (1);
                                                com.spire.presentation.packages.sprckr recoveredValue387 = (com.spire.presentation.packages.sprckr)(recoveredValue349);
                                                int recoveredValue388 = (int)(recoveredValue350);
                                                int recoveredValue389 = (int)(recoveredValue386);
                                                int recoveredValue390 = (int)(recoveredValue375);
                                                com.spire.presentation.packages.sprckr recoveredValue391 = (com.spire.presentation.packages.sprckr)(recoveredValue358);
                                                recoveredValue349 = recoveredValue387;
                                                recoveredValue350 = recoveredValue388;
                                                recoveredValue351 = recoveredValue389;
                                                recoveredValue352 = recoveredValue390;
                                                recoveredValue353 = recoveredValue391;
                                                continue looprecoveredValue354;
                                             } else {
                                                com.spire.presentation.packages.sprckr recoveredValue392 = recoveredValue358;
                                                int recoveredValue393 = 1;
                                                recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue392);
      recoveredValue1694 = (int)(recoveredValue393);
      recoveredValue1695 = (int)(recoveredValue351);
      recoveredValue1696 = (int)(recoveredValue375);
                                                break joinrecoveredValue77;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    if (recoveredValue61 <= 0) {
                                       if (recoveredValue351 < recoveredValue51) {
                                          int recoveredValue395 = recoveredValue351 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue396 = (com.spire.presentation.packages.sprckr)(recoveredValue349);
                                          int recoveredValue397 = (int)(recoveredValue350);
                                          int recoveredValue398 = (int)(recoveredValue395);
                                          int recoveredValue399 = (int)(recoveredValue352);
                                          com.spire.presentation.packages.sprckr recoveredValue400 = (com.spire.presentation.packages.sprckr)(recoveredValue358);
                                          recoveredValue349 = recoveredValue396;
                                          recoveredValue350 = recoveredValue397;
                                          recoveredValue351 = recoveredValue398;
                                          recoveredValue352 = recoveredValue399;
                                          recoveredValue353 = recoveredValue400;
                                          continue looprecoveredValue354;
                                       } else {
                                          int recoveredValue401 = (recoveredValue351 % recoveredValue71);
                                          if (recoveredValue401 != 0) {
                                             int recoveredValue402 = recoveredValue351 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue403 = (com.spire.presentation.packages.sprckr)(recoveredValue349);
                                             int recoveredValue404 = (int)(recoveredValue350);
                                             int recoveredValue405 = (int)(recoveredValue402);
                                             int recoveredValue406 = (int)(recoveredValue352);
                                             com.spire.presentation.packages.sprckr recoveredValue407 = (com.spire.presentation.packages.sprckr)(recoveredValue358);
                                             recoveredValue349 = recoveredValue403;
                                             recoveredValue350 = recoveredValue404;
                                             recoveredValue351 = recoveredValue405;
                                             recoveredValue352 = recoveredValue406;
                                             recoveredValue353 = recoveredValue407;
                                             continue looprecoveredValue354;
                                          } else {
                                             int recoveredValue408 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                             int recoveredValue409 = recoveredValue352 + (1);
                                             if (recoveredValue408 <= 1) {
                                                int recoveredValue410 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue360));
                                                int recoveredValue411 = recoveredValue351 + (1);
                                                com.spire.presentation.packages.sprckr recoveredValue412 = (com.spire.presentation.packages.sprckr)(recoveredValue349);
                                                int recoveredValue413 = (int)(recoveredValue350);
                                                int recoveredValue414 = (int)(recoveredValue411);
                                                int recoveredValue415 = (int)(recoveredValue409);
                                                com.spire.presentation.packages.sprckr recoveredValue416 = (com.spire.presentation.packages.sprckr)(recoveredValue358);
                                                recoveredValue349 = recoveredValue412;
                                                recoveredValue350 = recoveredValue413;
                                                recoveredValue351 = recoveredValue414;
                                                recoveredValue352 = recoveredValue415;
                                                recoveredValue353 = recoveredValue416;
                                                continue looprecoveredValue354;
                                             } else {
                                                int recoveredValue417 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                                int recoveredValue418 = (recoveredValue417 - 1);
                                                if (recoveredValue24 >= recoveredValue418) {
                                                   int recoveredValue419 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue360));
                                                   int recoveredValue420 = recoveredValue351 + (1);
                                                   com.spire.presentation.packages.sprckr recoveredValue421 = (com.spire.presentation.packages.sprckr)(recoveredValue349);
                                                   int recoveredValue422 = (int)(recoveredValue350);
                                                   int recoveredValue423 = (int)(recoveredValue420);
                                                   int recoveredValue424 = (int)(recoveredValue409);
                                                   com.spire.presentation.packages.sprckr recoveredValue425 = (com.spire.presentation.packages.sprckr)(recoveredValue358);
                                                   recoveredValue349 = recoveredValue421;
                                                   recoveredValue350 = recoveredValue422;
                                                   recoveredValue351 = recoveredValue423;
                                                   recoveredValue352 = recoveredValue424;
                                                   recoveredValue353 = recoveredValue425;
                                                   continue looprecoveredValue354;
                                                } else {
                                                   com.spire.presentation.packages.sprckr recoveredValue426 = recoveredValue358;
                                                   int recoveredValue427 = 1;
                                                   recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue426);
      recoveredValue1694 = (int)(recoveredValue427);
      recoveredValue1695 = (int)(recoveredValue351);
      recoveredValue1696 = (int)(recoveredValue409);
                                                   break joinrecoveredValue77;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue349);
      recoveredValue1694 = (int)(recoveredValue350);
      recoveredValue1695 = (int)(recoveredValue351);
      recoveredValue1696 = (int)(recoveredValue352);
                                       break joinrecoveredValue77;
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprckr recoveredValue430 = (com.spire.presentation.packages.sprckr)(recoveredValue349);
                                 int recoveredValue431 = (int)(recoveredValue350);
                                 int recoveredValue432 = (int)(recoveredValue351);
                                 int recoveredValue433 = (int)(recoveredValue352);
                                 com.spire.presentation.packages.sprckr recoveredValue434 = (com.spire.presentation.packages.sprckr)(recoveredValue358);
                                 recoveredValue349 = recoveredValue430;
                                 recoveredValue350 = recoveredValue431;
                                 recoveredValue351 = recoveredValue432;
                                 recoveredValue352 = recoveredValue433;
                                 recoveredValue353 = recoveredValue434;
                                 continue looprecoveredValue354;
                              }
                           }
                        }
                     } else {
                        int recoveredValue435 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                        int recoveredValue436 = recoveredValue73 + (1);
                        if (recoveredValue435 <= 1) {
                           int recoveredValue437 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue173));
                           int recoveredValue438 = recoveredValue72 + (1);
                           com.spire.presentation.packages.sprckr recoveredValue439 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
                           int recoveredValue440 = (int)(recoveredValue34);
                           int recoveredValue441 = (int)(recoveredValue438);
                           int recoveredValue442 = (int)(recoveredValue436);
                           com.spire.presentation.packages.sprckr recoveredValue443 = (com.spire.presentation.packages.sprckr)(recoveredValue171);
                           looprecoveredValue444: while (true) {
                              com.spire.presentation.packages.sprckr recoveredValue445 = ((com.spire.presentation.packages.sprckr)(recoveredValue443)).spr_u2019_;
                              if (recoveredValue445 == null) {
                                 recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue439);
      recoveredValue1694 = (int)(recoveredValue440);
      recoveredValue1695 = (int)(recoveredValue441);
      recoveredValue1696 = (int)(recoveredValue442);
                                 break joinrecoveredValue77;
                              } else {
                                 com.spire.presentation.packages.sprckr recoveredValue447 = ((com.spire.presentation.packages.sprckr)(recoveredValue439)).spr_u2019_;
                                 com.spire.presentation.packages.sprckr recoveredValue448 = recoveredValue447;
                                 com.spire.presentation.packages.sprair recoveredValue449 = ((com.spire.presentation.packages.sprckr)(recoveredValue447)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                                 com.spire.presentation.packages.sprair recoveredValue450 = recoveredValue449;
                                 if (recoveredValue449 != null) {
                                    if (recoveredValue442 < recoveredValue61) {
                                       if (recoveredValue441 < recoveredValue51) {
                                          int recoveredValue451 = recoveredValue441 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue452 = (com.spire.presentation.packages.sprckr)(recoveredValue439);
                                          int recoveredValue453 = (int)(recoveredValue440);
                                          int recoveredValue454 = (int)(recoveredValue451);
                                          int recoveredValue455 = (int)(recoveredValue442);
                                          com.spire.presentation.packages.sprckr recoveredValue456 = (com.spire.presentation.packages.sprckr)(recoveredValue448);
                                          recoveredValue439 = recoveredValue452;
                                          recoveredValue440 = recoveredValue453;
                                          recoveredValue441 = recoveredValue454;
                                          recoveredValue442 = recoveredValue455;
                                          recoveredValue443 = recoveredValue456;
                                          continue looprecoveredValue444;
                                       } else {
                                          int recoveredValue457 = (recoveredValue441 % recoveredValue71);
                                          if (recoveredValue457 != 0) {
                                             int recoveredValue458 = recoveredValue441 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue459 = (com.spire.presentation.packages.sprckr)(recoveredValue439);
                                             int recoveredValue460 = (int)(recoveredValue440);
                                             int recoveredValue461 = (int)(recoveredValue458);
                                             int recoveredValue462 = (int)(recoveredValue442);
                                             com.spire.presentation.packages.sprckr recoveredValue463 = (com.spire.presentation.packages.sprckr)(recoveredValue448);
                                             recoveredValue439 = recoveredValue459;
                                             recoveredValue440 = recoveredValue460;
                                             recoveredValue441 = recoveredValue461;
                                             recoveredValue442 = recoveredValue462;
                                             recoveredValue443 = recoveredValue463;
                                             continue looprecoveredValue444;
                                          } else {
                                             int recoveredValue464 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                             int recoveredValue465 = recoveredValue442 + (1);
                                             if (recoveredValue464 <= 1) {
                                                int recoveredValue466 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue450));
                                                int recoveredValue467 = recoveredValue441 + (1);
                                                com.spire.presentation.packages.sprckr recoveredValue468 = (com.spire.presentation.packages.sprckr)(recoveredValue439);
                                                int recoveredValue469 = (int)(recoveredValue440);
                                                int recoveredValue470 = (int)(recoveredValue467);
                                                int recoveredValue471 = (int)(recoveredValue465);
                                                com.spire.presentation.packages.sprckr recoveredValue472 = (com.spire.presentation.packages.sprckr)(recoveredValue448);
                                                recoveredValue439 = recoveredValue468;
                                                recoveredValue440 = recoveredValue469;
                                                recoveredValue441 = recoveredValue470;
                                                recoveredValue442 = recoveredValue471;
                                                recoveredValue443 = recoveredValue472;
                                                continue looprecoveredValue444;
                                             } else {
                                                int recoveredValue473 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                                int recoveredValue474 = (recoveredValue473 - 1);
                                                if (recoveredValue24 >= recoveredValue474) {
                                                   int recoveredValue475 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue450));
                                                   int recoveredValue476 = recoveredValue441 + (1);
                                                   com.spire.presentation.packages.sprckr recoveredValue477 = (com.spire.presentation.packages.sprckr)(recoveredValue439);
                                                   int recoveredValue478 = (int)(recoveredValue440);
                                                   int recoveredValue479 = (int)(recoveredValue476);
                                                   int recoveredValue480 = (int)(recoveredValue465);
                                                   com.spire.presentation.packages.sprckr recoveredValue481 = (com.spire.presentation.packages.sprckr)(recoveredValue448);
                                                   recoveredValue439 = recoveredValue477;
                                                   recoveredValue440 = recoveredValue478;
                                                   recoveredValue441 = recoveredValue479;
                                                   recoveredValue442 = recoveredValue480;
                                                   recoveredValue443 = recoveredValue481;
                                                   continue looprecoveredValue444;
                                                } else {
                                                   com.spire.presentation.packages.sprckr recoveredValue482 = recoveredValue448;
                                                   int recoveredValue483 = 1;
                                                   recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue482);
      recoveredValue1694 = (int)(recoveredValue483);
      recoveredValue1695 = (int)(recoveredValue441);
      recoveredValue1696 = (int)(recoveredValue465);
                                                   break joinrecoveredValue77;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       if (recoveredValue61 <= 0) {
                                          if (recoveredValue441 < recoveredValue51) {
                                             int recoveredValue485 = recoveredValue441 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue486 = (com.spire.presentation.packages.sprckr)(recoveredValue439);
                                             int recoveredValue487 = (int)(recoveredValue440);
                                             int recoveredValue488 = (int)(recoveredValue485);
                                             int recoveredValue489 = (int)(recoveredValue442);
                                             com.spire.presentation.packages.sprckr recoveredValue490 = (com.spire.presentation.packages.sprckr)(recoveredValue448);
                                             recoveredValue439 = recoveredValue486;
                                             recoveredValue440 = recoveredValue487;
                                             recoveredValue441 = recoveredValue488;
                                             recoveredValue442 = recoveredValue489;
                                             recoveredValue443 = recoveredValue490;
                                             continue looprecoveredValue444;
                                          } else {
                                             int recoveredValue491 = (recoveredValue441 % recoveredValue71);
                                             if (recoveredValue491 != 0) {
                                                int recoveredValue492 = recoveredValue441 + (1);
                                                com.spire.presentation.packages.sprckr recoveredValue493 = (com.spire.presentation.packages.sprckr)(recoveredValue439);
                                                int recoveredValue494 = (int)(recoveredValue440);
                                                int recoveredValue495 = (int)(recoveredValue492);
                                                int recoveredValue496 = (int)(recoveredValue442);
                                                com.spire.presentation.packages.sprckr recoveredValue497 = (com.spire.presentation.packages.sprckr)(recoveredValue448);
                                                recoveredValue439 = recoveredValue493;
                                                recoveredValue440 = recoveredValue494;
                                                recoveredValue441 = recoveredValue495;
                                                recoveredValue442 = recoveredValue496;
                                                recoveredValue443 = recoveredValue497;
                                                continue looprecoveredValue444;
                                             } else {
                                                int recoveredValue498 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                                int recoveredValue499 = recoveredValue442 + (1);
                                                if (recoveredValue498 <= 1) {
                                                   int recoveredValue500 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue450));
                                                   int recoveredValue501 = recoveredValue441 + (1);
                                                   com.spire.presentation.packages.sprckr recoveredValue502 = (com.spire.presentation.packages.sprckr)(recoveredValue439);
                                                   int recoveredValue503 = (int)(recoveredValue440);
                                                   int recoveredValue504 = (int)(recoveredValue501);
                                                   int recoveredValue505 = (int)(recoveredValue499);
                                                   com.spire.presentation.packages.sprckr recoveredValue506 = (com.spire.presentation.packages.sprckr)(recoveredValue448);
                                                   recoveredValue439 = recoveredValue502;
                                                   recoveredValue440 = recoveredValue503;
                                                   recoveredValue441 = recoveredValue504;
                                                   recoveredValue442 = recoveredValue505;
                                                   recoveredValue443 = recoveredValue506;
                                                   continue looprecoveredValue444;
                                                } else {
                                                   int recoveredValue507 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                                   int recoveredValue508 = (recoveredValue507 - 1);
                                                   if (recoveredValue24 >= recoveredValue508) {
                                                      int recoveredValue509 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue450));
                                                      int recoveredValue510 = recoveredValue441 + (1);
                                                      com.spire.presentation.packages.sprckr recoveredValue511 = (com.spire.presentation.packages.sprckr)(recoveredValue439);
                                                      int recoveredValue512 = (int)(recoveredValue440);
                                                      int recoveredValue513 = (int)(recoveredValue510);
                                                      int recoveredValue514 = (int)(recoveredValue499);
                                                      com.spire.presentation.packages.sprckr recoveredValue515 = (com.spire.presentation.packages.sprckr)(recoveredValue448);
                                                      recoveredValue439 = recoveredValue511;
                                                      recoveredValue440 = recoveredValue512;
                                                      recoveredValue441 = recoveredValue513;
                                                      recoveredValue442 = recoveredValue514;
                                                      recoveredValue443 = recoveredValue515;
                                                      continue looprecoveredValue444;
                                                   } else {
                                                      com.spire.presentation.packages.sprckr recoveredValue516 = recoveredValue448;
                                                      int recoveredValue517 = 1;
                                                      recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue516);
      recoveredValue1694 = (int)(recoveredValue517);
      recoveredValue1695 = (int)(recoveredValue441);
      recoveredValue1696 = (int)(recoveredValue499);
                                                      break joinrecoveredValue77;
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue439);
      recoveredValue1694 = (int)(recoveredValue440);
      recoveredValue1695 = (int)(recoveredValue441);
      recoveredValue1696 = (int)(recoveredValue442);
                                          break joinrecoveredValue77;
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprckr recoveredValue520 = (com.spire.presentation.packages.sprckr)(recoveredValue439);
                                    int recoveredValue521 = (int)(recoveredValue440);
                                    int recoveredValue522 = (int)(recoveredValue441);
                                    int recoveredValue523 = (int)(recoveredValue442);
                                    com.spire.presentation.packages.sprckr recoveredValue524 = (com.spire.presentation.packages.sprckr)(recoveredValue448);
                                    recoveredValue439 = recoveredValue520;
                                    recoveredValue440 = recoveredValue521;
                                    recoveredValue441 = recoveredValue522;
                                    recoveredValue442 = recoveredValue523;
                                    recoveredValue443 = recoveredValue524;
                                    continue looprecoveredValue444;
                                 }
                              }
                           }
                        } else {
                           int recoveredValue525 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                           int recoveredValue526 = (recoveredValue525 - 1);
                           if (recoveredValue24 >= recoveredValue526) {
                              int recoveredValue527 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue173));
                              int recoveredValue528 = recoveredValue72 + (1);
                              com.spire.presentation.packages.sprckr recoveredValue529 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
                              int recoveredValue530 = (int)(recoveredValue34);
                              int recoveredValue531 = (int)(recoveredValue528);
                              int recoveredValue532 = (int)(recoveredValue436);
                              com.spire.presentation.packages.sprckr recoveredValue533 = (com.spire.presentation.packages.sprckr)(recoveredValue171);
                              looprecoveredValue534: while (true) {
                                 com.spire.presentation.packages.sprckr recoveredValue535 = ((com.spire.presentation.packages.sprckr)(recoveredValue533)).spr_u2019_;
                                 if (recoveredValue535 == null) {
                                    recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue529);
      recoveredValue1694 = (int)(recoveredValue530);
      recoveredValue1695 = (int)(recoveredValue531);
      recoveredValue1696 = (int)(recoveredValue532);
                                    break joinrecoveredValue77;
                                 } else {
                                    com.spire.presentation.packages.sprckr recoveredValue537 = ((com.spire.presentation.packages.sprckr)(recoveredValue529)).spr_u2019_;
                                    com.spire.presentation.packages.sprckr recoveredValue538 = recoveredValue537;
                                    com.spire.presentation.packages.sprair recoveredValue539 = ((com.spire.presentation.packages.sprckr)(recoveredValue537)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                                    com.spire.presentation.packages.sprair recoveredValue540 = recoveredValue539;
                                    if (recoveredValue539 != null) {
                                       if (recoveredValue532 < recoveredValue61) {
                                          if (recoveredValue531 < recoveredValue51) {
                                             int recoveredValue541 = recoveredValue531 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue542 = (com.spire.presentation.packages.sprckr)(recoveredValue529);
                                             int recoveredValue543 = (int)(recoveredValue530);
                                             int recoveredValue544 = (int)(recoveredValue541);
                                             int recoveredValue545 = (int)(recoveredValue532);
                                             com.spire.presentation.packages.sprckr recoveredValue546 = (com.spire.presentation.packages.sprckr)(recoveredValue538);
                                             recoveredValue529 = recoveredValue542;
                                             recoveredValue530 = recoveredValue543;
                                             recoveredValue531 = recoveredValue544;
                                             recoveredValue532 = recoveredValue545;
                                             recoveredValue533 = recoveredValue546;
                                             continue looprecoveredValue534;
                                          } else {
                                             int recoveredValue547 = (recoveredValue531 % recoveredValue71);
                                             if (recoveredValue547 != 0) {
                                                int recoveredValue548 = recoveredValue531 + (1);
                                                com.spire.presentation.packages.sprckr recoveredValue549 = (com.spire.presentation.packages.sprckr)(recoveredValue529);
                                                int recoveredValue550 = (int)(recoveredValue530);
                                                int recoveredValue551 = (int)(recoveredValue548);
                                                int recoveredValue552 = (int)(recoveredValue532);
                                                com.spire.presentation.packages.sprckr recoveredValue553 = (com.spire.presentation.packages.sprckr)(recoveredValue538);
                                                recoveredValue529 = recoveredValue549;
                                                recoveredValue530 = recoveredValue550;
                                                recoveredValue531 = recoveredValue551;
                                                recoveredValue532 = recoveredValue552;
                                                recoveredValue533 = recoveredValue553;
                                                continue looprecoveredValue534;
                                             } else {
                                                int recoveredValue554 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                                int recoveredValue555 = recoveredValue532 + (1);
                                                if (recoveredValue554 <= 1) {
                                                   int recoveredValue556 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue540));
                                                   int recoveredValue557 = recoveredValue531 + (1);
                                                   com.spire.presentation.packages.sprckr recoveredValue558 = (com.spire.presentation.packages.sprckr)(recoveredValue529);
                                                   int recoveredValue559 = (int)(recoveredValue530);
                                                   int recoveredValue560 = (int)(recoveredValue557);
                                                   int recoveredValue561 = (int)(recoveredValue555);
                                                   com.spire.presentation.packages.sprckr recoveredValue562 = (com.spire.presentation.packages.sprckr)(recoveredValue538);
                                                   recoveredValue529 = recoveredValue558;
                                                   recoveredValue530 = recoveredValue559;
                                                   recoveredValue531 = recoveredValue560;
                                                   recoveredValue532 = recoveredValue561;
                                                   recoveredValue533 = recoveredValue562;
                                                   continue looprecoveredValue534;
                                                } else {
                                                   int recoveredValue563 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                                   int recoveredValue564 = (recoveredValue563 - 1);
                                                   if (recoveredValue24 >= recoveredValue564) {
                                                      int recoveredValue565 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue540));
                                                      int recoveredValue566 = recoveredValue531 + (1);
                                                      com.spire.presentation.packages.sprckr recoveredValue567 = (com.spire.presentation.packages.sprckr)(recoveredValue529);
                                                      int recoveredValue568 = (int)(recoveredValue530);
                                                      int recoveredValue569 = (int)(recoveredValue566);
                                                      int recoveredValue570 = (int)(recoveredValue555);
                                                      com.spire.presentation.packages.sprckr recoveredValue571 = (com.spire.presentation.packages.sprckr)(recoveredValue538);
                                                      recoveredValue529 = recoveredValue567;
                                                      recoveredValue530 = recoveredValue568;
                                                      recoveredValue531 = recoveredValue569;
                                                      recoveredValue532 = recoveredValue570;
                                                      recoveredValue533 = recoveredValue571;
                                                      continue looprecoveredValue534;
                                                   } else {
                                                      com.spire.presentation.packages.sprckr recoveredValue572 = recoveredValue538;
                                                      int recoveredValue573 = 1;
                                                      recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue572);
      recoveredValue1694 = (int)(recoveredValue573);
      recoveredValue1695 = (int)(recoveredValue531);
      recoveredValue1696 = (int)(recoveredValue555);
                                                      break joinrecoveredValue77;
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          if (recoveredValue61 <= 0) {
                                             if (recoveredValue531 < recoveredValue51) {
                                                int recoveredValue575 = recoveredValue531 + (1);
                                                com.spire.presentation.packages.sprckr recoveredValue576 = (com.spire.presentation.packages.sprckr)(recoveredValue529);
                                                int recoveredValue577 = (int)(recoveredValue530);
                                                int recoveredValue578 = (int)(recoveredValue575);
                                                int recoveredValue579 = (int)(recoveredValue532);
                                                com.spire.presentation.packages.sprckr recoveredValue580 = (com.spire.presentation.packages.sprckr)(recoveredValue538);
                                                recoveredValue529 = recoveredValue576;
                                                recoveredValue530 = recoveredValue577;
                                                recoveredValue531 = recoveredValue578;
                                                recoveredValue532 = recoveredValue579;
                                                recoveredValue533 = recoveredValue580;
                                                continue looprecoveredValue534;
                                             } else {
                                                int recoveredValue581 = (recoveredValue531 % recoveredValue71);
                                                if (recoveredValue581 != 0) {
                                                   int recoveredValue582 = recoveredValue531 + (1);
                                                   com.spire.presentation.packages.sprckr recoveredValue583 = (com.spire.presentation.packages.sprckr)(recoveredValue529);
                                                   int recoveredValue584 = (int)(recoveredValue530);
                                                   int recoveredValue585 = (int)(recoveredValue582);
                                                   int recoveredValue586 = (int)(recoveredValue532);
                                                   com.spire.presentation.packages.sprckr recoveredValue587 = (com.spire.presentation.packages.sprckr)(recoveredValue538);
                                                   recoveredValue529 = recoveredValue583;
                                                   recoveredValue530 = recoveredValue584;
                                                   recoveredValue531 = recoveredValue585;
                                                   recoveredValue532 = recoveredValue586;
                                                   recoveredValue533 = recoveredValue587;
                                                   continue looprecoveredValue534;
                                                } else {
                                                   int recoveredValue588 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                                   int recoveredValue589 = recoveredValue532 + (1);
                                                   if (recoveredValue588 <= 1) {
                                                      int recoveredValue590 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue540));
                                                      int recoveredValue591 = recoveredValue531 + (1);
                                                      com.spire.presentation.packages.sprckr recoveredValue592 = (com.spire.presentation.packages.sprckr)(recoveredValue529);
                                                      int recoveredValue593 = (int)(recoveredValue530);
                                                      int recoveredValue594 = (int)(recoveredValue591);
                                                      int recoveredValue595 = (int)(recoveredValue589);
                                                      com.spire.presentation.packages.sprckr recoveredValue596 = (com.spire.presentation.packages.sprckr)(recoveredValue538);
                                                      recoveredValue529 = recoveredValue592;
                                                      recoveredValue530 = recoveredValue593;
                                                      recoveredValue531 = recoveredValue594;
                                                      recoveredValue532 = recoveredValue595;
                                                      recoveredValue533 = recoveredValue596;
                                                      continue looprecoveredValue534;
                                                   } else {
                                                      int recoveredValue597 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                                      int recoveredValue598 = (recoveredValue597 - 1);
                                                      if (recoveredValue24 >= recoveredValue598) {
                                                         int recoveredValue599 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue540));
                                                         int recoveredValue600 = recoveredValue531 + (1);
                                                         com.spire.presentation.packages.sprckr recoveredValue601 = (com.spire.presentation.packages.sprckr)(recoveredValue529);
                                                         int recoveredValue602 = (int)(recoveredValue530);
                                                         int recoveredValue603 = (int)(recoveredValue600);
                                                         int recoveredValue604 = (int)(recoveredValue589);
                                                         com.spire.presentation.packages.sprckr recoveredValue605 = (com.spire.presentation.packages.sprckr)(recoveredValue538);
                                                         recoveredValue529 = recoveredValue601;
                                                         recoveredValue530 = recoveredValue602;
                                                         recoveredValue531 = recoveredValue603;
                                                         recoveredValue532 = recoveredValue604;
                                                         recoveredValue533 = recoveredValue605;
                                                         continue looprecoveredValue534;
                                                      } else {
                                                         com.spire.presentation.packages.sprckr recoveredValue606 = recoveredValue538;
                                                         int recoveredValue607 = 1;
                                                         recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue606);
      recoveredValue1694 = (int)(recoveredValue607);
      recoveredValue1695 = (int)(recoveredValue531);
      recoveredValue1696 = (int)(recoveredValue589);
                                                         break joinrecoveredValue77;
                                                      }
                                                   }
                                                }
                                             }
                                          } else {
                                             recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue529);
      recoveredValue1694 = (int)(recoveredValue530);
      recoveredValue1695 = (int)(recoveredValue531);
      recoveredValue1696 = (int)(recoveredValue532);
                                             break joinrecoveredValue77;
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprckr recoveredValue610 = (com.spire.presentation.packages.sprckr)(recoveredValue529);
                                       int recoveredValue611 = (int)(recoveredValue530);
                                       int recoveredValue612 = (int)(recoveredValue531);
                                       int recoveredValue613 = (int)(recoveredValue532);
                                       com.spire.presentation.packages.sprckr recoveredValue614 = (com.spire.presentation.packages.sprckr)(recoveredValue538);
                                       recoveredValue529 = recoveredValue610;
                                       recoveredValue530 = recoveredValue611;
                                       recoveredValue531 = recoveredValue612;
                                       recoveredValue532 = recoveredValue613;
                                       recoveredValue533 = recoveredValue614;
                                       continue looprecoveredValue534;
                                    }
                                 }
                              }
                           } else {
                              int recoveredValue615 = 1;
                              recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue615);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue436);
                              break joinrecoveredValue77;
                           }
                        }
                     }
                  }
               }
               }
               case 3: {
               com.spire.presentation.diagrams.ISmartArtNodeCollection recoveredValue617 = ((com.spire.presentation.packages.sprckr)(recoveredValue22)).getChildNodes();
               java.util.Iterator recoveredValue618 = ((java.lang.Iterable)(recoveredValue617)).iterator();
               java.util.Iterator recoveredValue619 = recoveredValue618;
               com.spire.presentation.packages.sprckr recoveredValue620 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
               int recoveredValue621 = (int)(recoveredValue34);
               int recoveredValue622 = (int)(recoveredValue72);
               int recoveredValue623 = (int)(recoveredValue73);
               java.util.Iterator recoveredValue624 = (java.util.Iterator)(recoveredValue618);
               looprecoveredValue625: while (true) {
                  boolean recoveredValue626 = ((java.util.Iterator)(recoveredValue624)).hasNext();
                  if ((recoveredValue626 ? 1 : 0) == 0) {
                     recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue620);
      recoveredValue1694 = (int)(recoveredValue621);
      recoveredValue1695 = (int)(recoveredValue622);
      recoveredValue1696 = (int)(recoveredValue623);
                     break joinrecoveredValue77;
                  } else {
                     java.lang.Object recoveredValue628 = ((java.util.Iterator)(recoveredValue619)).next();
                     com.spire.presentation.packages.sprckr recoveredValue629 = (com.spire.presentation.packages.sprckr)((java.lang.Object)(recoveredValue628));
                     com.spire.presentation.packages.sprckr recoveredValue630 = recoveredValue629;
                     com.spire.presentation.packages.sprair recoveredValue631 = ((com.spire.presentation.packages.sprckr)(recoveredValue629)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                     com.spire.presentation.packages.sprair recoveredValue632 = recoveredValue631;
                     if (recoveredValue631 != null) {
                        if (recoveredValue623 < recoveredValue61) {
                           if (recoveredValue622 < recoveredValue51) {
                              int recoveredValue633 = recoveredValue622 + (1);
                              com.spire.presentation.packages.sprckr recoveredValue634 = (com.spire.presentation.packages.sprckr)(recoveredValue620);
                              int recoveredValue635 = (int)(recoveredValue621);
                              int recoveredValue636 = (int)(recoveredValue633);
                              int recoveredValue637 = (int)(recoveredValue623);
                              java.util.Iterator recoveredValue638 = (java.util.Iterator)(recoveredValue619);
                              recoveredValue620 = recoveredValue634;
                              recoveredValue621 = recoveredValue635;
                              recoveredValue622 = recoveredValue636;
                              recoveredValue623 = recoveredValue637;
                              recoveredValue624 = recoveredValue638;
                              continue looprecoveredValue625;
                           } else {
                              int recoveredValue639 = (recoveredValue622 % recoveredValue71);
                              if (recoveredValue639 != 0) {
                                 int recoveredValue640 = recoveredValue622 + (1);
                                 com.spire.presentation.packages.sprckr recoveredValue641 = (com.spire.presentation.packages.sprckr)(recoveredValue620);
                                 int recoveredValue642 = (int)(recoveredValue621);
                                 int recoveredValue643 = (int)(recoveredValue640);
                                 int recoveredValue644 = (int)(recoveredValue623);
                                 java.util.Iterator recoveredValue645 = (java.util.Iterator)(recoveredValue619);
                                 recoveredValue620 = recoveredValue641;
                                 recoveredValue621 = recoveredValue642;
                                 recoveredValue622 = recoveredValue643;
                                 recoveredValue623 = recoveredValue644;
                                 recoveredValue624 = recoveredValue645;
                                 continue looprecoveredValue625;
                              } else {
                                 int recoveredValue646 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                 int recoveredValue647 = recoveredValue623 + (1);
                                 if (recoveredValue646 <= 1) {
                                    int recoveredValue648 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue632));
                                    int recoveredValue649 = recoveredValue622 + (1);
                                    com.spire.presentation.packages.sprckr recoveredValue650 = (com.spire.presentation.packages.sprckr)(recoveredValue620);
                                    int recoveredValue651 = (int)(recoveredValue621);
                                    int recoveredValue652 = (int)(recoveredValue649);
                                    int recoveredValue653 = (int)(recoveredValue647);
                                    java.util.Iterator recoveredValue654 = (java.util.Iterator)(recoveredValue619);
                                    recoveredValue620 = recoveredValue650;
                                    recoveredValue621 = recoveredValue651;
                                    recoveredValue622 = recoveredValue652;
                                    recoveredValue623 = recoveredValue653;
                                    recoveredValue624 = recoveredValue654;
                                    continue looprecoveredValue625;
                                 } else {
                                    int recoveredValue655 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                    int recoveredValue656 = (recoveredValue655 - 1);
                                    if (recoveredValue24 >= recoveredValue656) {
                                       int recoveredValue657 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue632));
                                       int recoveredValue658 = recoveredValue622 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue659 = (com.spire.presentation.packages.sprckr)(recoveredValue620);
                                       int recoveredValue660 = (int)(recoveredValue621);
                                       int recoveredValue661 = (int)(recoveredValue658);
                                       int recoveredValue662 = (int)(recoveredValue647);
                                       java.util.Iterator recoveredValue663 = (java.util.Iterator)(recoveredValue619);
                                       recoveredValue620 = recoveredValue659;
                                       recoveredValue621 = recoveredValue660;
                                       recoveredValue622 = recoveredValue661;
                                       recoveredValue623 = recoveredValue662;
                                       recoveredValue624 = recoveredValue663;
                                       continue looprecoveredValue625;
                                    } else {
                                       com.spire.presentation.packages.sprckr recoveredValue664 = recoveredValue630;
                                       int recoveredValue665 = 1;
                                       recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue664);
      recoveredValue1694 = (int)(recoveredValue665);
      recoveredValue1695 = (int)(recoveredValue622);
      recoveredValue1696 = (int)(recoveredValue647);
                                       break joinrecoveredValue77;
                                    }
                                 }
                              }
                           }
                        } else {
                           if (recoveredValue61 <= 0) {
                              if (recoveredValue622 < recoveredValue51) {
                                 int recoveredValue667 = recoveredValue622 + (1);
                                 com.spire.presentation.packages.sprckr recoveredValue668 = (com.spire.presentation.packages.sprckr)(recoveredValue620);
                                 int recoveredValue669 = (int)(recoveredValue621);
                                 int recoveredValue670 = (int)(recoveredValue667);
                                 int recoveredValue671 = (int)(recoveredValue623);
                                 java.util.Iterator recoveredValue672 = (java.util.Iterator)(recoveredValue619);
                                 recoveredValue620 = recoveredValue668;
                                 recoveredValue621 = recoveredValue669;
                                 recoveredValue622 = recoveredValue670;
                                 recoveredValue623 = recoveredValue671;
                                 recoveredValue624 = recoveredValue672;
                                 continue looprecoveredValue625;
                              } else {
                                 int recoveredValue673 = (recoveredValue622 % recoveredValue71);
                                 if (recoveredValue673 != 0) {
                                    int recoveredValue674 = recoveredValue622 + (1);
                                    com.spire.presentation.packages.sprckr recoveredValue675 = (com.spire.presentation.packages.sprckr)(recoveredValue620);
                                    int recoveredValue676 = (int)(recoveredValue621);
                                    int recoveredValue677 = (int)(recoveredValue674);
                                    int recoveredValue678 = (int)(recoveredValue623);
                                    java.util.Iterator recoveredValue679 = (java.util.Iterator)(recoveredValue619);
                                    recoveredValue620 = recoveredValue675;
                                    recoveredValue621 = recoveredValue676;
                                    recoveredValue622 = recoveredValue677;
                                    recoveredValue623 = recoveredValue678;
                                    recoveredValue624 = recoveredValue679;
                                    continue looprecoveredValue625;
                                 } else {
                                    int recoveredValue680 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                    int recoveredValue681 = recoveredValue623 + (1);
                                    if (recoveredValue680 <= 1) {
                                       int recoveredValue682 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue632));
                                       int recoveredValue683 = recoveredValue622 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue684 = (com.spire.presentation.packages.sprckr)(recoveredValue620);
                                       int recoveredValue685 = (int)(recoveredValue621);
                                       int recoveredValue686 = (int)(recoveredValue683);
                                       int recoveredValue687 = (int)(recoveredValue681);
                                       java.util.Iterator recoveredValue688 = (java.util.Iterator)(recoveredValue619);
                                       recoveredValue620 = recoveredValue684;
                                       recoveredValue621 = recoveredValue685;
                                       recoveredValue622 = recoveredValue686;
                                       recoveredValue623 = recoveredValue687;
                                       recoveredValue624 = recoveredValue688;
                                       continue looprecoveredValue625;
                                    } else {
                                       int recoveredValue689 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                       int recoveredValue690 = (recoveredValue689 - 1);
                                       if (recoveredValue24 >= recoveredValue690) {
                                          int recoveredValue691 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue632));
                                          int recoveredValue692 = recoveredValue622 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue693 = (com.spire.presentation.packages.sprckr)(recoveredValue620);
                                          int recoveredValue694 = (int)(recoveredValue621);
                                          int recoveredValue695 = (int)(recoveredValue692);
                                          int recoveredValue696 = (int)(recoveredValue681);
                                          java.util.Iterator recoveredValue697 = (java.util.Iterator)(recoveredValue619);
                                          recoveredValue620 = recoveredValue693;
                                          recoveredValue621 = recoveredValue694;
                                          recoveredValue622 = recoveredValue695;
                                          recoveredValue623 = recoveredValue696;
                                          recoveredValue624 = recoveredValue697;
                                          continue looprecoveredValue625;
                                       } else {
                                          com.spire.presentation.packages.sprckr recoveredValue698 = recoveredValue630;
                                          int recoveredValue699 = 1;
                                          recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue698);
      recoveredValue1694 = (int)(recoveredValue699);
      recoveredValue1695 = (int)(recoveredValue622);
      recoveredValue1696 = (int)(recoveredValue681);
                                          break joinrecoveredValue77;
                                       }
                                    }
                                 }
                              }
                           } else {
                              recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue620);
      recoveredValue1694 = (int)(recoveredValue621);
      recoveredValue1695 = (int)(recoveredValue622);
      recoveredValue1696 = (int)(recoveredValue623);
                              break joinrecoveredValue77;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprckr recoveredValue702 = (com.spire.presentation.packages.sprckr)(recoveredValue620);
                        int recoveredValue703 = (int)(recoveredValue621);
                        int recoveredValue704 = (int)(recoveredValue622);
                        int recoveredValue705 = (int)(recoveredValue623);
                        java.util.Iterator recoveredValue706 = (java.util.Iterator)(recoveredValue619);
                        recoveredValue620 = recoveredValue702;
                        recoveredValue621 = recoveredValue703;
                        recoveredValue622 = recoveredValue704;
                        recoveredValue623 = recoveredValue705;
                        recoveredValue624 = recoveredValue706;
                        continue looprecoveredValue625;
                     }
                  }
               }
               }
               case 4: {
               com.spire.presentation.packages.sprwvn recoveredValue708 = new com.spire.presentation.packages.sprwvn();
               com.spire.presentation.packages.sprwvn recoveredValue709 = recoveredValue708;
               ((com.spire.presentation.packages.sprckr)(recoveredValue22)).spr_u2578__u253F_((com.spire.presentation.packages.sprwvn)(recoveredValue709));
               java.util.Iterator recoveredValue710 = ((java.lang.Iterable)(recoveredValue709)).iterator();
               java.util.Iterator recoveredValue711 = recoveredValue710;
               com.spire.presentation.packages.sprckr recoveredValue712 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
               int recoveredValue713 = (int)(recoveredValue34);
               int recoveredValue714 = (int)(recoveredValue72);
               int recoveredValue715 = (int)(recoveredValue73);
               java.util.Iterator recoveredValue716 = (java.util.Iterator)(recoveredValue710);
               looprecoveredValue717: while (true) {
                  boolean recoveredValue718 = ((java.util.Iterator)(recoveredValue716)).hasNext();
                  if ((recoveredValue718 ? 1 : 0) == 0) {
                     recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue712);
      recoveredValue1694 = (int)(recoveredValue713);
      recoveredValue1695 = (int)(recoveredValue714);
      recoveredValue1696 = (int)(recoveredValue715);
                     break joinrecoveredValue77;
                  } else {
                     java.lang.Object recoveredValue720 = ((java.util.Iterator)(recoveredValue711)).next();
                     com.spire.presentation.packages.sprckr recoveredValue721 = (com.spire.presentation.packages.sprckr)((java.lang.Object)(recoveredValue720));
                     com.spire.presentation.packages.sprckr recoveredValue722 = recoveredValue721;
                     com.spire.presentation.packages.sprair recoveredValue723 = ((com.spire.presentation.packages.sprckr)(recoveredValue721)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                     com.spire.presentation.packages.sprair recoveredValue724 = recoveredValue723;
                     if (recoveredValue723 != null) {
                        if (recoveredValue715 < recoveredValue61) {
                           if (recoveredValue714 < recoveredValue51) {
                              int recoveredValue725 = recoveredValue714 + (1);
                              com.spire.presentation.packages.sprckr recoveredValue726 = (com.spire.presentation.packages.sprckr)(recoveredValue712);
                              int recoveredValue727 = (int)(recoveredValue713);
                              int recoveredValue728 = (int)(recoveredValue725);
                              int recoveredValue729 = (int)(recoveredValue715);
                              java.util.Iterator recoveredValue730 = (java.util.Iterator)(recoveredValue711);
                              recoveredValue712 = recoveredValue726;
                              recoveredValue713 = recoveredValue727;
                              recoveredValue714 = recoveredValue728;
                              recoveredValue715 = recoveredValue729;
                              recoveredValue716 = recoveredValue730;
                              continue looprecoveredValue717;
                           } else {
                              int recoveredValue731 = (recoveredValue714 % recoveredValue71);
                              if (recoveredValue731 != 0) {
                                 int recoveredValue732 = recoveredValue714 + (1);
                                 com.spire.presentation.packages.sprckr recoveredValue733 = (com.spire.presentation.packages.sprckr)(recoveredValue712);
                                 int recoveredValue734 = (int)(recoveredValue713);
                                 int recoveredValue735 = (int)(recoveredValue732);
                                 int recoveredValue736 = (int)(recoveredValue715);
                                 java.util.Iterator recoveredValue737 = (java.util.Iterator)(recoveredValue711);
                                 recoveredValue712 = recoveredValue733;
                                 recoveredValue713 = recoveredValue734;
                                 recoveredValue714 = recoveredValue735;
                                 recoveredValue715 = recoveredValue736;
                                 recoveredValue716 = recoveredValue737;
                                 continue looprecoveredValue717;
                              } else {
                                 int recoveredValue738 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                 int recoveredValue739 = recoveredValue715 + (1);
                                 if (recoveredValue738 <= 1) {
                                    int recoveredValue740 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue724));
                                    int recoveredValue741 = recoveredValue714 + (1);
                                    com.spire.presentation.packages.sprckr recoveredValue742 = (com.spire.presentation.packages.sprckr)(recoveredValue712);
                                    int recoveredValue743 = (int)(recoveredValue713);
                                    int recoveredValue744 = (int)(recoveredValue741);
                                    int recoveredValue745 = (int)(recoveredValue739);
                                    java.util.Iterator recoveredValue746 = (java.util.Iterator)(recoveredValue711);
                                    recoveredValue712 = recoveredValue742;
                                    recoveredValue713 = recoveredValue743;
                                    recoveredValue714 = recoveredValue744;
                                    recoveredValue715 = recoveredValue745;
                                    recoveredValue716 = recoveredValue746;
                                    continue looprecoveredValue717;
                                 } else {
                                    int recoveredValue747 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                    int recoveredValue748 = (recoveredValue747 - 1);
                                    if (recoveredValue24 >= recoveredValue748) {
                                       int recoveredValue749 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue724));
                                       int recoveredValue750 = recoveredValue714 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue751 = (com.spire.presentation.packages.sprckr)(recoveredValue712);
                                       int recoveredValue752 = (int)(recoveredValue713);
                                       int recoveredValue753 = (int)(recoveredValue750);
                                       int recoveredValue754 = (int)(recoveredValue739);
                                       java.util.Iterator recoveredValue755 = (java.util.Iterator)(recoveredValue711);
                                       recoveredValue712 = recoveredValue751;
                                       recoveredValue713 = recoveredValue752;
                                       recoveredValue714 = recoveredValue753;
                                       recoveredValue715 = recoveredValue754;
                                       recoveredValue716 = recoveredValue755;
                                       continue looprecoveredValue717;
                                    } else {
                                       com.spire.presentation.packages.sprckr recoveredValue756 = recoveredValue722;
                                       int recoveredValue757 = 1;
                                       recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue756);
      recoveredValue1694 = (int)(recoveredValue757);
      recoveredValue1695 = (int)(recoveredValue714);
      recoveredValue1696 = (int)(recoveredValue739);
                                       break joinrecoveredValue77;
                                    }
                                 }
                              }
                           }
                        } else {
                           if (recoveredValue61 <= 0) {
                              if (recoveredValue714 < recoveredValue51) {
                                 int recoveredValue759 = recoveredValue714 + (1);
                                 com.spire.presentation.packages.sprckr recoveredValue760 = (com.spire.presentation.packages.sprckr)(recoveredValue712);
                                 int recoveredValue761 = (int)(recoveredValue713);
                                 int recoveredValue762 = (int)(recoveredValue759);
                                 int recoveredValue763 = (int)(recoveredValue715);
                                 java.util.Iterator recoveredValue764 = (java.util.Iterator)(recoveredValue711);
                                 recoveredValue712 = recoveredValue760;
                                 recoveredValue713 = recoveredValue761;
                                 recoveredValue714 = recoveredValue762;
                                 recoveredValue715 = recoveredValue763;
                                 recoveredValue716 = recoveredValue764;
                                 continue looprecoveredValue717;
                              } else {
                                 int recoveredValue765 = (recoveredValue714 % recoveredValue71);
                                 if (recoveredValue765 != 0) {
                                    int recoveredValue766 = recoveredValue714 + (1);
                                    com.spire.presentation.packages.sprckr recoveredValue767 = (com.spire.presentation.packages.sprckr)(recoveredValue712);
                                    int recoveredValue768 = (int)(recoveredValue713);
                                    int recoveredValue769 = (int)(recoveredValue766);
                                    int recoveredValue770 = (int)(recoveredValue715);
                                    java.util.Iterator recoveredValue771 = (java.util.Iterator)(recoveredValue711);
                                    recoveredValue712 = recoveredValue767;
                                    recoveredValue713 = recoveredValue768;
                                    recoveredValue714 = recoveredValue769;
                                    recoveredValue715 = recoveredValue770;
                                    recoveredValue716 = recoveredValue771;
                                    continue looprecoveredValue717;
                                 } else {
                                    int recoveredValue772 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                    int recoveredValue773 = recoveredValue715 + (1);
                                    if (recoveredValue772 <= 1) {
                                       int recoveredValue774 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue724));
                                       int recoveredValue775 = recoveredValue714 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue776 = (com.spire.presentation.packages.sprckr)(recoveredValue712);
                                       int recoveredValue777 = (int)(recoveredValue713);
                                       int recoveredValue778 = (int)(recoveredValue775);
                                       int recoveredValue779 = (int)(recoveredValue773);
                                       java.util.Iterator recoveredValue780 = (java.util.Iterator)(recoveredValue711);
                                       recoveredValue712 = recoveredValue776;
                                       recoveredValue713 = recoveredValue777;
                                       recoveredValue714 = recoveredValue778;
                                       recoveredValue715 = recoveredValue779;
                                       recoveredValue716 = recoveredValue780;
                                       continue looprecoveredValue717;
                                    } else {
                                       int recoveredValue781 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                       int recoveredValue782 = (recoveredValue781 - 1);
                                       if (recoveredValue24 >= recoveredValue782) {
                                          int recoveredValue783 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue724));
                                          int recoveredValue784 = recoveredValue714 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue785 = (com.spire.presentation.packages.sprckr)(recoveredValue712);
                                          int recoveredValue786 = (int)(recoveredValue713);
                                          int recoveredValue787 = (int)(recoveredValue784);
                                          int recoveredValue788 = (int)(recoveredValue773);
                                          java.util.Iterator recoveredValue789 = (java.util.Iterator)(recoveredValue711);
                                          recoveredValue712 = recoveredValue785;
                                          recoveredValue713 = recoveredValue786;
                                          recoveredValue714 = recoveredValue787;
                                          recoveredValue715 = recoveredValue788;
                                          recoveredValue716 = recoveredValue789;
                                          continue looprecoveredValue717;
                                       } else {
                                          com.spire.presentation.packages.sprckr recoveredValue790 = recoveredValue722;
                                          int recoveredValue791 = 1;
                                          recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue790);
      recoveredValue1694 = (int)(recoveredValue791);
      recoveredValue1695 = (int)(recoveredValue714);
      recoveredValue1696 = (int)(recoveredValue773);
                                          break joinrecoveredValue77;
                                       }
                                    }
                                 }
                              }
                           } else {
                              recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue712);
      recoveredValue1694 = (int)(recoveredValue713);
      recoveredValue1695 = (int)(recoveredValue714);
      recoveredValue1696 = (int)(recoveredValue715);
                              break joinrecoveredValue77;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprckr recoveredValue794 = (com.spire.presentation.packages.sprckr)(recoveredValue712);
                        int recoveredValue795 = (int)(recoveredValue713);
                        int recoveredValue796 = (int)(recoveredValue714);
                        int recoveredValue797 = (int)(recoveredValue715);
                        java.util.Iterator recoveredValue798 = (java.util.Iterator)(recoveredValue711);
                        recoveredValue712 = recoveredValue794;
                        recoveredValue713 = recoveredValue795;
                        recoveredValue714 = recoveredValue796;
                        recoveredValue715 = recoveredValue797;
                        recoveredValue716 = recoveredValue798;
                        continue looprecoveredValue717;
                     }
                  }
               }
               }
               case 5: {
               com.spire.presentation.packages.sprwvn recoveredValue800 = new com.spire.presentation.packages.sprwvn();
               com.spire.presentation.packages.sprwvn recoveredValue801 = recoveredValue800;
               ((com.spire.presentation.packages.sprckr)(recoveredValue22)).spr_u2578__u253F_((com.spire.presentation.packages.sprwvn)(recoveredValue801));
               com.spire.presentation.packages.sprair recoveredValue802 = ((com.spire.presentation.packages.sprckr)(recoveredValue22)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
               com.spire.presentation.packages.sprair recoveredValue803 = recoveredValue802;
               if (recoveredValue802 == null) {
                  java.util.Iterator recoveredValue804 = ((java.lang.Iterable)(recoveredValue801)).iterator();
                  java.util.Iterator recoveredValue805 = recoveredValue804;
                  com.spire.presentation.packages.sprckr recoveredValue807 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
                  int recoveredValue808 = (int)(recoveredValue34);
                  int recoveredValue809 = (int)(recoveredValue72);
                  int recoveredValue810 = (int)(recoveredValue73);
                  java.util.Iterator recoveredValue811 = (java.util.Iterator)(recoveredValue804);
                  com.spire.presentation.packages.sprckr recoveredValue894;
                  int recoveredValue895;
                  int recoveredValue896;
                  int recoveredValue897;
                  loopExitrecoveredValue806: {
            looprecoveredValue812: while (true) {
                     boolean recoveredValue813 = ((java.util.Iterator)(recoveredValue811)).hasNext();
                     if ((recoveredValue813 ? 1 : 0) == 0) {
                        recoveredValue894 = (com.spire.presentation.packages.sprckr)(recoveredValue807);
            recoveredValue895 = (int)(recoveredValue808);
            recoveredValue896 = (int)(recoveredValue809);
            recoveredValue897 = (int)(recoveredValue810);
                        break loopExitrecoveredValue806;
                     } else {
                        java.lang.Object recoveredValue815 = ((java.util.Iterator)(recoveredValue805)).next();
                        com.spire.presentation.packages.sprckr recoveredValue816 = (com.spire.presentation.packages.sprckr)((java.lang.Object)(recoveredValue815));
                        com.spire.presentation.packages.sprckr recoveredValue817 = recoveredValue816;
                        com.spire.presentation.packages.sprair recoveredValue818 = ((com.spire.presentation.packages.sprckr)(recoveredValue816)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                        com.spire.presentation.packages.sprair recoveredValue819 = recoveredValue818;
                        if (recoveredValue818 != null) {
                           if (recoveredValue810 < recoveredValue61) {
                              if (recoveredValue809 < recoveredValue51) {
                                 int recoveredValue820 = recoveredValue809 + (1);
                                 com.spire.presentation.packages.sprckr recoveredValue821 = (com.spire.presentation.packages.sprckr)(recoveredValue807);
                                 int recoveredValue822 = (int)(recoveredValue808);
                                 int recoveredValue823 = (int)(recoveredValue820);
                                 int recoveredValue824 = (int)(recoveredValue810);
                                 java.util.Iterator recoveredValue825 = (java.util.Iterator)(recoveredValue805);
                                 recoveredValue807 = recoveredValue821;
                                 recoveredValue808 = recoveredValue822;
                                 recoveredValue809 = recoveredValue823;
                                 recoveredValue810 = recoveredValue824;
                                 recoveredValue811 = recoveredValue825;
                                 continue looprecoveredValue812;
                              } else {
                                 int recoveredValue826 = (recoveredValue809 % recoveredValue71);
                                 if (recoveredValue826 != 0) {
                                    int recoveredValue827 = recoveredValue809 + (1);
                                    com.spire.presentation.packages.sprckr recoveredValue828 = (com.spire.presentation.packages.sprckr)(recoveredValue807);
                                    int recoveredValue829 = (int)(recoveredValue808);
                                    int recoveredValue830 = (int)(recoveredValue827);
                                    int recoveredValue831 = (int)(recoveredValue810);
                                    java.util.Iterator recoveredValue832 = (java.util.Iterator)(recoveredValue805);
                                    recoveredValue807 = recoveredValue828;
                                    recoveredValue808 = recoveredValue829;
                                    recoveredValue809 = recoveredValue830;
                                    recoveredValue810 = recoveredValue831;
                                    recoveredValue811 = recoveredValue832;
                                    continue looprecoveredValue812;
                                 } else {
                                    int recoveredValue833 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                    int recoveredValue834 = recoveredValue810 + (1);
                                    if (recoveredValue833 <= 1) {
                                       int recoveredValue835 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue819));
                                       int recoveredValue836 = recoveredValue809 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue837 = (com.spire.presentation.packages.sprckr)(recoveredValue807);
                                       int recoveredValue838 = (int)(recoveredValue808);
                                       int recoveredValue839 = (int)(recoveredValue836);
                                       int recoveredValue840 = (int)(recoveredValue834);
                                       java.util.Iterator recoveredValue841 = (java.util.Iterator)(recoveredValue805);
                                       recoveredValue807 = recoveredValue837;
                                       recoveredValue808 = recoveredValue838;
                                       recoveredValue809 = recoveredValue839;
                                       recoveredValue810 = recoveredValue840;
                                       recoveredValue811 = recoveredValue841;
                                       continue looprecoveredValue812;
                                    } else {
                                       int recoveredValue842 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                       int recoveredValue843 = (recoveredValue842 - 1);
                                       if (recoveredValue24 >= recoveredValue843) {
                                          int recoveredValue844 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue819));
                                          int recoveredValue845 = recoveredValue809 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue846 = (com.spire.presentation.packages.sprckr)(recoveredValue807);
                                          int recoveredValue847 = (int)(recoveredValue808);
                                          int recoveredValue848 = (int)(recoveredValue845);
                                          int recoveredValue849 = (int)(recoveredValue834);
                                          java.util.Iterator recoveredValue850 = (java.util.Iterator)(recoveredValue805);
                                          recoveredValue807 = recoveredValue846;
                                          recoveredValue808 = recoveredValue847;
                                          recoveredValue809 = recoveredValue848;
                                          recoveredValue810 = recoveredValue849;
                                          recoveredValue811 = recoveredValue850;
                                          continue looprecoveredValue812;
                                       } else {
                                          com.spire.presentation.packages.sprckr recoveredValue851 = recoveredValue817;
                                          int recoveredValue852 = 1;
                                          recoveredValue894 = (com.spire.presentation.packages.sprckr)(recoveredValue851);
            recoveredValue895 = (int)(recoveredValue852);
            recoveredValue896 = (int)(recoveredValue809);
            recoveredValue897 = (int)(recoveredValue834);
                                          break loopExitrecoveredValue806;
                                       }
                                    }
                                 }
                              }
                           } else {
                              if (recoveredValue61 <= 0) {
                                 if (recoveredValue809 < recoveredValue51) {
                                    int recoveredValue854 = recoveredValue809 + (1);
                                    com.spire.presentation.packages.sprckr recoveredValue855 = (com.spire.presentation.packages.sprckr)(recoveredValue807);
                                    int recoveredValue856 = (int)(recoveredValue808);
                                    int recoveredValue857 = (int)(recoveredValue854);
                                    int recoveredValue858 = (int)(recoveredValue810);
                                    java.util.Iterator recoveredValue859 = (java.util.Iterator)(recoveredValue805);
                                    recoveredValue807 = recoveredValue855;
                                    recoveredValue808 = recoveredValue856;
                                    recoveredValue809 = recoveredValue857;
                                    recoveredValue810 = recoveredValue858;
                                    recoveredValue811 = recoveredValue859;
                                    continue looprecoveredValue812;
                                 } else {
                                    int recoveredValue860 = (recoveredValue809 % recoveredValue71);
                                    if (recoveredValue860 != 0) {
                                       int recoveredValue861 = recoveredValue809 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue862 = (com.spire.presentation.packages.sprckr)(recoveredValue807);
                                       int recoveredValue863 = (int)(recoveredValue808);
                                       int recoveredValue864 = (int)(recoveredValue861);
                                       int recoveredValue865 = (int)(recoveredValue810);
                                       java.util.Iterator recoveredValue866 = (java.util.Iterator)(recoveredValue805);
                                       recoveredValue807 = recoveredValue862;
                                       recoveredValue808 = recoveredValue863;
                                       recoveredValue809 = recoveredValue864;
                                       recoveredValue810 = recoveredValue865;
                                       recoveredValue811 = recoveredValue866;
                                       continue looprecoveredValue812;
                                    } else {
                                       int recoveredValue867 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                       int recoveredValue868 = recoveredValue810 + (1);
                                       if (recoveredValue867 <= 1) {
                                          int recoveredValue869 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue819));
                                          int recoveredValue870 = recoveredValue809 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue871 = (com.spire.presentation.packages.sprckr)(recoveredValue807);
                                          int recoveredValue872 = (int)(recoveredValue808);
                                          int recoveredValue873 = (int)(recoveredValue870);
                                          int recoveredValue874 = (int)(recoveredValue868);
                                          java.util.Iterator recoveredValue875 = (java.util.Iterator)(recoveredValue805);
                                          recoveredValue807 = recoveredValue871;
                                          recoveredValue808 = recoveredValue872;
                                          recoveredValue809 = recoveredValue873;
                                          recoveredValue810 = recoveredValue874;
                                          recoveredValue811 = recoveredValue875;
                                          continue looprecoveredValue812;
                                       } else {
                                          int recoveredValue876 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                          int recoveredValue877 = (recoveredValue876 - 1);
                                          if (recoveredValue24 >= recoveredValue877) {
                                             int recoveredValue878 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue819));
                                             int recoveredValue879 = recoveredValue809 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue880 = (com.spire.presentation.packages.sprckr)(recoveredValue807);
                                             int recoveredValue881 = (int)(recoveredValue808);
                                             int recoveredValue882 = (int)(recoveredValue879);
                                             int recoveredValue883 = (int)(recoveredValue868);
                                             java.util.Iterator recoveredValue884 = (java.util.Iterator)(recoveredValue805);
                                             recoveredValue807 = recoveredValue880;
                                             recoveredValue808 = recoveredValue881;
                                             recoveredValue809 = recoveredValue882;
                                             recoveredValue810 = recoveredValue883;
                                             recoveredValue811 = recoveredValue884;
                                             continue looprecoveredValue812;
                                          } else {
                                             com.spire.presentation.packages.sprckr recoveredValue885 = recoveredValue817;
                                             int recoveredValue886 = 1;
                                             recoveredValue894 = (com.spire.presentation.packages.sprckr)(recoveredValue885);
            recoveredValue895 = (int)(recoveredValue886);
            recoveredValue896 = (int)(recoveredValue809);
            recoveredValue897 = (int)(recoveredValue868);
                                             break loopExitrecoveredValue806;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 recoveredValue894 = (com.spire.presentation.packages.sprckr)(recoveredValue807);
            recoveredValue895 = (int)(recoveredValue808);
            recoveredValue896 = (int)(recoveredValue809);
            recoveredValue897 = (int)(recoveredValue810);
                                 break loopExitrecoveredValue806;
                              }
                           }
                        } else {
                           com.spire.presentation.packages.sprckr recoveredValue889 = (com.spire.presentation.packages.sprckr)(recoveredValue807);
                           int recoveredValue890 = (int)(recoveredValue808);
                           int recoveredValue891 = (int)(recoveredValue809);
                           int recoveredValue892 = (int)(recoveredValue810);
                           java.util.Iterator recoveredValue893 = (java.util.Iterator)(recoveredValue805);
                           recoveredValue807 = recoveredValue889;
                           recoveredValue808 = recoveredValue890;
                           recoveredValue809 = recoveredValue891;
                           recoveredValue810 = recoveredValue892;
                           recoveredValue811 = recoveredValue893;
                           continue looprecoveredValue812;
                        }
                     }
                  }
                  }
                  recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue894);
      recoveredValue1694 = (int)(recoveredValue895);
      recoveredValue1695 = (int)(recoveredValue896);
      recoveredValue1696 = (int)(recoveredValue897);
                  break joinrecoveredValue77;
               } else {
                  if (recoveredValue72 < recoveredValue51) {
                     int recoveredValue899 = recoveredValue72 + (1);
                     java.util.Iterator recoveredValue900 = ((java.lang.Iterable)(recoveredValue801)).iterator();
                     java.util.Iterator recoveredValue901 = recoveredValue900;
                     com.spire.presentation.packages.sprckr recoveredValue903 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
                     int recoveredValue904 = (int)(recoveredValue34);
                     int recoveredValue905 = (int)(recoveredValue899);
                     int recoveredValue906 = (int)(recoveredValue73);
                     java.util.Iterator recoveredValue907 = (java.util.Iterator)(recoveredValue900);
                     com.spire.presentation.packages.sprckr recoveredValue990;
                     int recoveredValue991;
                     int recoveredValue992;
                     int recoveredValue993;
                     loopExitrecoveredValue902: {
               looprecoveredValue908: while (true) {
                        boolean recoveredValue909 = ((java.util.Iterator)(recoveredValue907)).hasNext();
                        if ((recoveredValue909 ? 1 : 0) == 0) {
                           recoveredValue990 = (com.spire.presentation.packages.sprckr)(recoveredValue903);
               recoveredValue991 = (int)(recoveredValue904);
               recoveredValue992 = (int)(recoveredValue905);
               recoveredValue993 = (int)(recoveredValue906);
                           break loopExitrecoveredValue902;
                        } else {
                           java.lang.Object recoveredValue911 = ((java.util.Iterator)(recoveredValue901)).next();
                           com.spire.presentation.packages.sprckr recoveredValue912 = (com.spire.presentation.packages.sprckr)((java.lang.Object)(recoveredValue911));
                           com.spire.presentation.packages.sprckr recoveredValue913 = recoveredValue912;
                           com.spire.presentation.packages.sprair recoveredValue914 = ((com.spire.presentation.packages.sprckr)(recoveredValue912)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                           com.spire.presentation.packages.sprair recoveredValue915 = recoveredValue914;
                           if (recoveredValue914 != null) {
                              if (recoveredValue906 < recoveredValue61) {
                                 if (recoveredValue905 < recoveredValue51) {
                                    int recoveredValue916 = recoveredValue905 + (1);
                                    com.spire.presentation.packages.sprckr recoveredValue917 = (com.spire.presentation.packages.sprckr)(recoveredValue903);
                                    int recoveredValue918 = (int)(recoveredValue904);
                                    int recoveredValue919 = (int)(recoveredValue916);
                                    int recoveredValue920 = (int)(recoveredValue906);
                                    java.util.Iterator recoveredValue921 = (java.util.Iterator)(recoveredValue901);
                                    recoveredValue903 = recoveredValue917;
                                    recoveredValue904 = recoveredValue918;
                                    recoveredValue905 = recoveredValue919;
                                    recoveredValue906 = recoveredValue920;
                                    recoveredValue907 = recoveredValue921;
                                    continue looprecoveredValue908;
                                 } else {
                                    int recoveredValue922 = (recoveredValue905 % recoveredValue71);
                                    if (recoveredValue922 != 0) {
                                       int recoveredValue923 = recoveredValue905 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue924 = (com.spire.presentation.packages.sprckr)(recoveredValue903);
                                       int recoveredValue925 = (int)(recoveredValue904);
                                       int recoveredValue926 = (int)(recoveredValue923);
                                       int recoveredValue927 = (int)(recoveredValue906);
                                       java.util.Iterator recoveredValue928 = (java.util.Iterator)(recoveredValue901);
                                       recoveredValue903 = recoveredValue924;
                                       recoveredValue904 = recoveredValue925;
                                       recoveredValue905 = recoveredValue926;
                                       recoveredValue906 = recoveredValue927;
                                       recoveredValue907 = recoveredValue928;
                                       continue looprecoveredValue908;
                                    } else {
                                       int recoveredValue929 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                       int recoveredValue930 = recoveredValue906 + (1);
                                       if (recoveredValue929 <= 1) {
                                          int recoveredValue931 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue915));
                                          int recoveredValue932 = recoveredValue905 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue933 = (com.spire.presentation.packages.sprckr)(recoveredValue903);
                                          int recoveredValue934 = (int)(recoveredValue904);
                                          int recoveredValue935 = (int)(recoveredValue932);
                                          int recoveredValue936 = (int)(recoveredValue930);
                                          java.util.Iterator recoveredValue937 = (java.util.Iterator)(recoveredValue901);
                                          recoveredValue903 = recoveredValue933;
                                          recoveredValue904 = recoveredValue934;
                                          recoveredValue905 = recoveredValue935;
                                          recoveredValue906 = recoveredValue936;
                                          recoveredValue907 = recoveredValue937;
                                          continue looprecoveredValue908;
                                       } else {
                                          int recoveredValue938 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                          int recoveredValue939 = (recoveredValue938 - 1);
                                          if (recoveredValue24 >= recoveredValue939) {
                                             int recoveredValue940 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue915));
                                             int recoveredValue941 = recoveredValue905 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue942 = (com.spire.presentation.packages.sprckr)(recoveredValue903);
                                             int recoveredValue943 = (int)(recoveredValue904);
                                             int recoveredValue944 = (int)(recoveredValue941);
                                             int recoveredValue945 = (int)(recoveredValue930);
                                             java.util.Iterator recoveredValue946 = (java.util.Iterator)(recoveredValue901);
                                             recoveredValue903 = recoveredValue942;
                                             recoveredValue904 = recoveredValue943;
                                             recoveredValue905 = recoveredValue944;
                                             recoveredValue906 = recoveredValue945;
                                             recoveredValue907 = recoveredValue946;
                                             continue looprecoveredValue908;
                                          } else {
                                             com.spire.presentation.packages.sprckr recoveredValue947 = recoveredValue913;
                                             int recoveredValue948 = 1;
                                             recoveredValue990 = (com.spire.presentation.packages.sprckr)(recoveredValue947);
               recoveredValue991 = (int)(recoveredValue948);
               recoveredValue992 = (int)(recoveredValue905);
               recoveredValue993 = (int)(recoveredValue930);
                                             break loopExitrecoveredValue902;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 if (recoveredValue61 <= 0) {
                                    if (recoveredValue905 < recoveredValue51) {
                                       int recoveredValue950 = recoveredValue905 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue951 = (com.spire.presentation.packages.sprckr)(recoveredValue903);
                                       int recoveredValue952 = (int)(recoveredValue904);
                                       int recoveredValue953 = (int)(recoveredValue950);
                                       int recoveredValue954 = (int)(recoveredValue906);
                                       java.util.Iterator recoveredValue955 = (java.util.Iterator)(recoveredValue901);
                                       recoveredValue903 = recoveredValue951;
                                       recoveredValue904 = recoveredValue952;
                                       recoveredValue905 = recoveredValue953;
                                       recoveredValue906 = recoveredValue954;
                                       recoveredValue907 = recoveredValue955;
                                       continue looprecoveredValue908;
                                    } else {
                                       int recoveredValue956 = (recoveredValue905 % recoveredValue71);
                                       if (recoveredValue956 != 0) {
                                          int recoveredValue957 = recoveredValue905 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue958 = (com.spire.presentation.packages.sprckr)(recoveredValue903);
                                          int recoveredValue959 = (int)(recoveredValue904);
                                          int recoveredValue960 = (int)(recoveredValue957);
                                          int recoveredValue961 = (int)(recoveredValue906);
                                          java.util.Iterator recoveredValue962 = (java.util.Iterator)(recoveredValue901);
                                          recoveredValue903 = recoveredValue958;
                                          recoveredValue904 = recoveredValue959;
                                          recoveredValue905 = recoveredValue960;
                                          recoveredValue906 = recoveredValue961;
                                          recoveredValue907 = recoveredValue962;
                                          continue looprecoveredValue908;
                                       } else {
                                          int recoveredValue963 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                          int recoveredValue964 = recoveredValue906 + (1);
                                          if (recoveredValue963 <= 1) {
                                             int recoveredValue965 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue915));
                                             int recoveredValue966 = recoveredValue905 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue967 = (com.spire.presentation.packages.sprckr)(recoveredValue903);
                                             int recoveredValue968 = (int)(recoveredValue904);
                                             int recoveredValue969 = (int)(recoveredValue966);
                                             int recoveredValue970 = (int)(recoveredValue964);
                                             java.util.Iterator recoveredValue971 = (java.util.Iterator)(recoveredValue901);
                                             recoveredValue903 = recoveredValue967;
                                             recoveredValue904 = recoveredValue968;
                                             recoveredValue905 = recoveredValue969;
                                             recoveredValue906 = recoveredValue970;
                                             recoveredValue907 = recoveredValue971;
                                             continue looprecoveredValue908;
                                          } else {
                                             int recoveredValue972 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                             int recoveredValue973 = (recoveredValue972 - 1);
                                             if (recoveredValue24 >= recoveredValue973) {
                                                int recoveredValue974 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue915));
                                                int recoveredValue975 = recoveredValue905 + (1);
                                                com.spire.presentation.packages.sprckr recoveredValue976 = (com.spire.presentation.packages.sprckr)(recoveredValue903);
                                                int recoveredValue977 = (int)(recoveredValue904);
                                                int recoveredValue978 = (int)(recoveredValue975);
                                                int recoveredValue979 = (int)(recoveredValue964);
                                                java.util.Iterator recoveredValue980 = (java.util.Iterator)(recoveredValue901);
                                                recoveredValue903 = recoveredValue976;
                                                recoveredValue904 = recoveredValue977;
                                                recoveredValue905 = recoveredValue978;
                                                recoveredValue906 = recoveredValue979;
                                                recoveredValue907 = recoveredValue980;
                                                continue looprecoveredValue908;
                                             } else {
                                                com.spire.presentation.packages.sprckr recoveredValue981 = recoveredValue913;
                                                int recoveredValue982 = 1;
                                                recoveredValue990 = (com.spire.presentation.packages.sprckr)(recoveredValue981);
               recoveredValue991 = (int)(recoveredValue982);
               recoveredValue992 = (int)(recoveredValue905);
               recoveredValue993 = (int)(recoveredValue964);
                                                break loopExitrecoveredValue902;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    recoveredValue990 = (com.spire.presentation.packages.sprckr)(recoveredValue903);
               recoveredValue991 = (int)(recoveredValue904);
               recoveredValue992 = (int)(recoveredValue905);
               recoveredValue993 = (int)(recoveredValue906);
                                    break loopExitrecoveredValue902;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprckr recoveredValue985 = (com.spire.presentation.packages.sprckr)(recoveredValue903);
                              int recoveredValue986 = (int)(recoveredValue904);
                              int recoveredValue987 = (int)(recoveredValue905);
                              int recoveredValue988 = (int)(recoveredValue906);
                              java.util.Iterator recoveredValue989 = (java.util.Iterator)(recoveredValue901);
                              recoveredValue903 = recoveredValue985;
                              recoveredValue904 = recoveredValue986;
                              recoveredValue905 = recoveredValue987;
                              recoveredValue906 = recoveredValue988;
                              recoveredValue907 = recoveredValue989;
                              continue looprecoveredValue908;
                           }
                        }
                     }
                     }
                     recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue990);
      recoveredValue1694 = (int)(recoveredValue991);
      recoveredValue1695 = (int)(recoveredValue992);
      recoveredValue1696 = (int)(recoveredValue993);
                     break joinrecoveredValue77;
                  } else {
                     int recoveredValue995 = (recoveredValue72 % recoveredValue71);
                     if (recoveredValue995 != 0) {
                        int recoveredValue996 = recoveredValue72 + (1);
                        java.util.Iterator recoveredValue997 = ((java.lang.Iterable)(recoveredValue801)).iterator();
                        java.util.Iterator recoveredValue998 = recoveredValue997;
                        com.spire.presentation.packages.sprckr recoveredValue1000 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
                        int recoveredValue1001 = (int)(recoveredValue34);
                        int recoveredValue1002 = (int)(recoveredValue996);
                        int recoveredValue1003 = (int)(recoveredValue73);
                        java.util.Iterator recoveredValue1004 = (java.util.Iterator)(recoveredValue997);
                        com.spire.presentation.packages.sprckr recoveredValue1087;
                        int recoveredValue1088;
                        int recoveredValue1089;
                        int recoveredValue1090;
                        loopExitrecoveredValue999: {
                  looprecoveredValue1005: while (true) {
                           boolean recoveredValue1006 = ((java.util.Iterator)(recoveredValue1004)).hasNext();
                           if ((recoveredValue1006 ? 1 : 0) == 0) {
                              recoveredValue1087 = (com.spire.presentation.packages.sprckr)(recoveredValue1000);
                  recoveredValue1088 = (int)(recoveredValue1001);
                  recoveredValue1089 = (int)(recoveredValue1002);
                  recoveredValue1090 = (int)(recoveredValue1003);
                              break loopExitrecoveredValue999;
                           } else {
                              java.lang.Object recoveredValue1008 = ((java.util.Iterator)(recoveredValue998)).next();
                              com.spire.presentation.packages.sprckr recoveredValue1009 = (com.spire.presentation.packages.sprckr)((java.lang.Object)(recoveredValue1008));
                              com.spire.presentation.packages.sprckr recoveredValue1010 = recoveredValue1009;
                              com.spire.presentation.packages.sprair recoveredValue1011 = ((com.spire.presentation.packages.sprckr)(recoveredValue1009)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                              com.spire.presentation.packages.sprair recoveredValue1012 = recoveredValue1011;
                              if (recoveredValue1011 != null) {
                                 if (recoveredValue1003 < recoveredValue61) {
                                    if (recoveredValue1002 < recoveredValue51) {
                                       int recoveredValue1013 = recoveredValue1002 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue1014 = (com.spire.presentation.packages.sprckr)(recoveredValue1000);
                                       int recoveredValue1015 = (int)(recoveredValue1001);
                                       int recoveredValue1016 = (int)(recoveredValue1013);
                                       int recoveredValue1017 = (int)(recoveredValue1003);
                                       java.util.Iterator recoveredValue1018 = (java.util.Iterator)(recoveredValue998);
                                       recoveredValue1000 = recoveredValue1014;
                                       recoveredValue1001 = recoveredValue1015;
                                       recoveredValue1002 = recoveredValue1016;
                                       recoveredValue1003 = recoveredValue1017;
                                       recoveredValue1004 = recoveredValue1018;
                                       continue looprecoveredValue1005;
                                    } else {
                                       int recoveredValue1019 = (recoveredValue1002 % recoveredValue71);
                                       if (recoveredValue1019 != 0) {
                                          int recoveredValue1020 = recoveredValue1002 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue1021 = (com.spire.presentation.packages.sprckr)(recoveredValue1000);
                                          int recoveredValue1022 = (int)(recoveredValue1001);
                                          int recoveredValue1023 = (int)(recoveredValue1020);
                                          int recoveredValue1024 = (int)(recoveredValue1003);
                                          java.util.Iterator recoveredValue1025 = (java.util.Iterator)(recoveredValue998);
                                          recoveredValue1000 = recoveredValue1021;
                                          recoveredValue1001 = recoveredValue1022;
                                          recoveredValue1002 = recoveredValue1023;
                                          recoveredValue1003 = recoveredValue1024;
                                          recoveredValue1004 = recoveredValue1025;
                                          continue looprecoveredValue1005;
                                       } else {
                                          int recoveredValue1026 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                          int recoveredValue1027 = recoveredValue1003 + (1);
                                          if (recoveredValue1026 <= 1) {
                                             int recoveredValue1028 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1012));
                                             int recoveredValue1029 = recoveredValue1002 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue1030 = (com.spire.presentation.packages.sprckr)(recoveredValue1000);
                                             int recoveredValue1031 = (int)(recoveredValue1001);
                                             int recoveredValue1032 = (int)(recoveredValue1029);
                                             int recoveredValue1033 = (int)(recoveredValue1027);
                                             java.util.Iterator recoveredValue1034 = (java.util.Iterator)(recoveredValue998);
                                             recoveredValue1000 = recoveredValue1030;
                                             recoveredValue1001 = recoveredValue1031;
                                             recoveredValue1002 = recoveredValue1032;
                                             recoveredValue1003 = recoveredValue1033;
                                             recoveredValue1004 = recoveredValue1034;
                                             continue looprecoveredValue1005;
                                          } else {
                                             int recoveredValue1035 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                             int recoveredValue1036 = (recoveredValue1035 - 1);
                                             if (recoveredValue24 >= recoveredValue1036) {
                                                int recoveredValue1037 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1012));
                                                int recoveredValue1038 = recoveredValue1002 + (1);
                                                com.spire.presentation.packages.sprckr recoveredValue1039 = (com.spire.presentation.packages.sprckr)(recoveredValue1000);
                                                int recoveredValue1040 = (int)(recoveredValue1001);
                                                int recoveredValue1041 = (int)(recoveredValue1038);
                                                int recoveredValue1042 = (int)(recoveredValue1027);
                                                java.util.Iterator recoveredValue1043 = (java.util.Iterator)(recoveredValue998);
                                                recoveredValue1000 = recoveredValue1039;
                                                recoveredValue1001 = recoveredValue1040;
                                                recoveredValue1002 = recoveredValue1041;
                                                recoveredValue1003 = recoveredValue1042;
                                                recoveredValue1004 = recoveredValue1043;
                                                continue looprecoveredValue1005;
                                             } else {
                                                com.spire.presentation.packages.sprckr recoveredValue1044 = recoveredValue1010;
                                                int recoveredValue1045 = 1;
                                                recoveredValue1087 = (com.spire.presentation.packages.sprckr)(recoveredValue1044);
                  recoveredValue1088 = (int)(recoveredValue1045);
                  recoveredValue1089 = (int)(recoveredValue1002);
                  recoveredValue1090 = (int)(recoveredValue1027);
                                                break loopExitrecoveredValue999;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    if (recoveredValue61 <= 0) {
                                       if (recoveredValue1002 < recoveredValue51) {
                                          int recoveredValue1047 = recoveredValue1002 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue1048 = (com.spire.presentation.packages.sprckr)(recoveredValue1000);
                                          int recoveredValue1049 = (int)(recoveredValue1001);
                                          int recoveredValue1050 = (int)(recoveredValue1047);
                                          int recoveredValue1051 = (int)(recoveredValue1003);
                                          java.util.Iterator recoveredValue1052 = (java.util.Iterator)(recoveredValue998);
                                          recoveredValue1000 = recoveredValue1048;
                                          recoveredValue1001 = recoveredValue1049;
                                          recoveredValue1002 = recoveredValue1050;
                                          recoveredValue1003 = recoveredValue1051;
                                          recoveredValue1004 = recoveredValue1052;
                                          continue looprecoveredValue1005;
                                       } else {
                                          int recoveredValue1053 = (recoveredValue1002 % recoveredValue71);
                                          if (recoveredValue1053 != 0) {
                                             int recoveredValue1054 = recoveredValue1002 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue1055 = (com.spire.presentation.packages.sprckr)(recoveredValue1000);
                                             int recoveredValue1056 = (int)(recoveredValue1001);
                                             int recoveredValue1057 = (int)(recoveredValue1054);
                                             int recoveredValue1058 = (int)(recoveredValue1003);
                                             java.util.Iterator recoveredValue1059 = (java.util.Iterator)(recoveredValue998);
                                             recoveredValue1000 = recoveredValue1055;
                                             recoveredValue1001 = recoveredValue1056;
                                             recoveredValue1002 = recoveredValue1057;
                                             recoveredValue1003 = recoveredValue1058;
                                             recoveredValue1004 = recoveredValue1059;
                                             continue looprecoveredValue1005;
                                          } else {
                                             int recoveredValue1060 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                             int recoveredValue1061 = recoveredValue1003 + (1);
                                             if (recoveredValue1060 <= 1) {
                                                int recoveredValue1062 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1012));
                                                int recoveredValue1063 = recoveredValue1002 + (1);
                                                com.spire.presentation.packages.sprckr recoveredValue1064 = (com.spire.presentation.packages.sprckr)(recoveredValue1000);
                                                int recoveredValue1065 = (int)(recoveredValue1001);
                                                int recoveredValue1066 = (int)(recoveredValue1063);
                                                int recoveredValue1067 = (int)(recoveredValue1061);
                                                java.util.Iterator recoveredValue1068 = (java.util.Iterator)(recoveredValue998);
                                                recoveredValue1000 = recoveredValue1064;
                                                recoveredValue1001 = recoveredValue1065;
                                                recoveredValue1002 = recoveredValue1066;
                                                recoveredValue1003 = recoveredValue1067;
                                                recoveredValue1004 = recoveredValue1068;
                                                continue looprecoveredValue1005;
                                             } else {
                                                int recoveredValue1069 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                                int recoveredValue1070 = (recoveredValue1069 - 1);
                                                if (recoveredValue24 >= recoveredValue1070) {
                                                   int recoveredValue1071 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1012));
                                                   int recoveredValue1072 = recoveredValue1002 + (1);
                                                   com.spire.presentation.packages.sprckr recoveredValue1073 = (com.spire.presentation.packages.sprckr)(recoveredValue1000);
                                                   int recoveredValue1074 = (int)(recoveredValue1001);
                                                   int recoveredValue1075 = (int)(recoveredValue1072);
                                                   int recoveredValue1076 = (int)(recoveredValue1061);
                                                   java.util.Iterator recoveredValue1077 = (java.util.Iterator)(recoveredValue998);
                                                   recoveredValue1000 = recoveredValue1073;
                                                   recoveredValue1001 = recoveredValue1074;
                                                   recoveredValue1002 = recoveredValue1075;
                                                   recoveredValue1003 = recoveredValue1076;
                                                   recoveredValue1004 = recoveredValue1077;
                                                   continue looprecoveredValue1005;
                                                } else {
                                                   com.spire.presentation.packages.sprckr recoveredValue1078 = recoveredValue1010;
                                                   int recoveredValue1079 = 1;
                                                   recoveredValue1087 = (com.spire.presentation.packages.sprckr)(recoveredValue1078);
                  recoveredValue1088 = (int)(recoveredValue1079);
                  recoveredValue1089 = (int)(recoveredValue1002);
                  recoveredValue1090 = (int)(recoveredValue1061);
                                                   break loopExitrecoveredValue999;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       recoveredValue1087 = (com.spire.presentation.packages.sprckr)(recoveredValue1000);
                  recoveredValue1088 = (int)(recoveredValue1001);
                  recoveredValue1089 = (int)(recoveredValue1002);
                  recoveredValue1090 = (int)(recoveredValue1003);
                                       break loopExitrecoveredValue999;
                                    }
                                 }
                              } else {
                                 com.spire.presentation.packages.sprckr recoveredValue1082 = (com.spire.presentation.packages.sprckr)(recoveredValue1000);
                                 int recoveredValue1083 = (int)(recoveredValue1001);
                                 int recoveredValue1084 = (int)(recoveredValue1002);
                                 int recoveredValue1085 = (int)(recoveredValue1003);
                                 java.util.Iterator recoveredValue1086 = (java.util.Iterator)(recoveredValue998);
                                 recoveredValue1000 = recoveredValue1082;
                                 recoveredValue1001 = recoveredValue1083;
                                 recoveredValue1002 = recoveredValue1084;
                                 recoveredValue1003 = recoveredValue1085;
                                 recoveredValue1004 = recoveredValue1086;
                                 continue looprecoveredValue1005;
                              }
                           }
                        }
                        }
                        recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue1087);
      recoveredValue1694 = (int)(recoveredValue1088);
      recoveredValue1695 = (int)(recoveredValue1089);
      recoveredValue1696 = (int)(recoveredValue1090);
                        break joinrecoveredValue77;
                     } else {
                        int recoveredValue1092 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                        int recoveredValue1093 = recoveredValue73 + (1);
                        if (recoveredValue1092 <= 1) {
                           int recoveredValue1094 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue803));
                           int recoveredValue1095 = recoveredValue72 + (1);
                           java.util.Iterator recoveredValue1096 = ((java.lang.Iterable)(recoveredValue801)).iterator();
                           java.util.Iterator recoveredValue1097 = recoveredValue1096;
                           com.spire.presentation.packages.sprckr recoveredValue1099 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
                           int recoveredValue1100 = (int)(recoveredValue34);
                           int recoveredValue1101 = (int)(recoveredValue1095);
                           int recoveredValue1102 = (int)(recoveredValue1093);
                           java.util.Iterator recoveredValue1103 = (java.util.Iterator)(recoveredValue1096);
                           com.spire.presentation.packages.sprckr recoveredValue1186;
                           int recoveredValue1187;
                           int recoveredValue1188;
                           int recoveredValue1189;
                           loopExitrecoveredValue1098: {
                     looprecoveredValue1104: while (true) {
                              boolean recoveredValue1105 = ((java.util.Iterator)(recoveredValue1103)).hasNext();
                              if ((recoveredValue1105 ? 1 : 0) == 0) {
                                 recoveredValue1186 = (com.spire.presentation.packages.sprckr)(recoveredValue1099);
                     recoveredValue1187 = (int)(recoveredValue1100);
                     recoveredValue1188 = (int)(recoveredValue1101);
                     recoveredValue1189 = (int)(recoveredValue1102);
                                 break loopExitrecoveredValue1098;
                              } else {
                                 java.lang.Object recoveredValue1107 = ((java.util.Iterator)(recoveredValue1097)).next();
                                 com.spire.presentation.packages.sprckr recoveredValue1108 = (com.spire.presentation.packages.sprckr)((java.lang.Object)(recoveredValue1107));
                                 com.spire.presentation.packages.sprckr recoveredValue1109 = recoveredValue1108;
                                 com.spire.presentation.packages.sprair recoveredValue1110 = ((com.spire.presentation.packages.sprckr)(recoveredValue1108)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                                 com.spire.presentation.packages.sprair recoveredValue1111 = recoveredValue1110;
                                 if (recoveredValue1110 != null) {
                                    if (recoveredValue1102 < recoveredValue61) {
                                       if (recoveredValue1101 < recoveredValue51) {
                                          int recoveredValue1112 = recoveredValue1101 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue1113 = (com.spire.presentation.packages.sprckr)(recoveredValue1099);
                                          int recoveredValue1114 = (int)(recoveredValue1100);
                                          int recoveredValue1115 = (int)(recoveredValue1112);
                                          int recoveredValue1116 = (int)(recoveredValue1102);
                                          java.util.Iterator recoveredValue1117 = (java.util.Iterator)(recoveredValue1097);
                                          recoveredValue1099 = recoveredValue1113;
                                          recoveredValue1100 = recoveredValue1114;
                                          recoveredValue1101 = recoveredValue1115;
                                          recoveredValue1102 = recoveredValue1116;
                                          recoveredValue1103 = recoveredValue1117;
                                          continue looprecoveredValue1104;
                                       } else {
                                          int recoveredValue1118 = (recoveredValue1101 % recoveredValue71);
                                          if (recoveredValue1118 != 0) {
                                             int recoveredValue1119 = recoveredValue1101 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue1120 = (com.spire.presentation.packages.sprckr)(recoveredValue1099);
                                             int recoveredValue1121 = (int)(recoveredValue1100);
                                             int recoveredValue1122 = (int)(recoveredValue1119);
                                             int recoveredValue1123 = (int)(recoveredValue1102);
                                             java.util.Iterator recoveredValue1124 = (java.util.Iterator)(recoveredValue1097);
                                             recoveredValue1099 = recoveredValue1120;
                                             recoveredValue1100 = recoveredValue1121;
                                             recoveredValue1101 = recoveredValue1122;
                                             recoveredValue1102 = recoveredValue1123;
                                             recoveredValue1103 = recoveredValue1124;
                                             continue looprecoveredValue1104;
                                          } else {
                                             int recoveredValue1125 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                             int recoveredValue1126 = recoveredValue1102 + (1);
                                             if (recoveredValue1125 <= 1) {
                                                int recoveredValue1127 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1111));
                                                int recoveredValue1128 = recoveredValue1101 + (1);
                                                com.spire.presentation.packages.sprckr recoveredValue1129 = (com.spire.presentation.packages.sprckr)(recoveredValue1099);
                                                int recoveredValue1130 = (int)(recoveredValue1100);
                                                int recoveredValue1131 = (int)(recoveredValue1128);
                                                int recoveredValue1132 = (int)(recoveredValue1126);
                                                java.util.Iterator recoveredValue1133 = (java.util.Iterator)(recoveredValue1097);
                                                recoveredValue1099 = recoveredValue1129;
                                                recoveredValue1100 = recoveredValue1130;
                                                recoveredValue1101 = recoveredValue1131;
                                                recoveredValue1102 = recoveredValue1132;
                                                recoveredValue1103 = recoveredValue1133;
                                                continue looprecoveredValue1104;
                                             } else {
                                                int recoveredValue1134 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                                int recoveredValue1135 = (recoveredValue1134 - 1);
                                                if (recoveredValue24 >= recoveredValue1135) {
                                                   int recoveredValue1136 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1111));
                                                   int recoveredValue1137 = recoveredValue1101 + (1);
                                                   com.spire.presentation.packages.sprckr recoveredValue1138 = (com.spire.presentation.packages.sprckr)(recoveredValue1099);
                                                   int recoveredValue1139 = (int)(recoveredValue1100);
                                                   int recoveredValue1140 = (int)(recoveredValue1137);
                                                   int recoveredValue1141 = (int)(recoveredValue1126);
                                                   java.util.Iterator recoveredValue1142 = (java.util.Iterator)(recoveredValue1097);
                                                   recoveredValue1099 = recoveredValue1138;
                                                   recoveredValue1100 = recoveredValue1139;
                                                   recoveredValue1101 = recoveredValue1140;
                                                   recoveredValue1102 = recoveredValue1141;
                                                   recoveredValue1103 = recoveredValue1142;
                                                   continue looprecoveredValue1104;
                                                } else {
                                                   com.spire.presentation.packages.sprckr recoveredValue1143 = recoveredValue1109;
                                                   int recoveredValue1144 = 1;
                                                   recoveredValue1186 = (com.spire.presentation.packages.sprckr)(recoveredValue1143);
                     recoveredValue1187 = (int)(recoveredValue1144);
                     recoveredValue1188 = (int)(recoveredValue1101);
                     recoveredValue1189 = (int)(recoveredValue1126);
                                                   break loopExitrecoveredValue1098;
                                                }
                                             }
                                          }
                                       }
                                    } else {
                                       if (recoveredValue61 <= 0) {
                                          if (recoveredValue1101 < recoveredValue51) {
                                             int recoveredValue1146 = recoveredValue1101 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue1147 = (com.spire.presentation.packages.sprckr)(recoveredValue1099);
                                             int recoveredValue1148 = (int)(recoveredValue1100);
                                             int recoveredValue1149 = (int)(recoveredValue1146);
                                             int recoveredValue1150 = (int)(recoveredValue1102);
                                             java.util.Iterator recoveredValue1151 = (java.util.Iterator)(recoveredValue1097);
                                             recoveredValue1099 = recoveredValue1147;
                                             recoveredValue1100 = recoveredValue1148;
                                             recoveredValue1101 = recoveredValue1149;
                                             recoveredValue1102 = recoveredValue1150;
                                             recoveredValue1103 = recoveredValue1151;
                                             continue looprecoveredValue1104;
                                          } else {
                                             int recoveredValue1152 = (recoveredValue1101 % recoveredValue71);
                                             if (recoveredValue1152 != 0) {
                                                int recoveredValue1153 = recoveredValue1101 + (1);
                                                com.spire.presentation.packages.sprckr recoveredValue1154 = (com.spire.presentation.packages.sprckr)(recoveredValue1099);
                                                int recoveredValue1155 = (int)(recoveredValue1100);
                                                int recoveredValue1156 = (int)(recoveredValue1153);
                                                int recoveredValue1157 = (int)(recoveredValue1102);
                                                java.util.Iterator recoveredValue1158 = (java.util.Iterator)(recoveredValue1097);
                                                recoveredValue1099 = recoveredValue1154;
                                                recoveredValue1100 = recoveredValue1155;
                                                recoveredValue1101 = recoveredValue1156;
                                                recoveredValue1102 = recoveredValue1157;
                                                recoveredValue1103 = recoveredValue1158;
                                                continue looprecoveredValue1104;
                                             } else {
                                                int recoveredValue1159 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                                int recoveredValue1160 = recoveredValue1102 + (1);
                                                if (recoveredValue1159 <= 1) {
                                                   int recoveredValue1161 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1111));
                                                   int recoveredValue1162 = recoveredValue1101 + (1);
                                                   com.spire.presentation.packages.sprckr recoveredValue1163 = (com.spire.presentation.packages.sprckr)(recoveredValue1099);
                                                   int recoveredValue1164 = (int)(recoveredValue1100);
                                                   int recoveredValue1165 = (int)(recoveredValue1162);
                                                   int recoveredValue1166 = (int)(recoveredValue1160);
                                                   java.util.Iterator recoveredValue1167 = (java.util.Iterator)(recoveredValue1097);
                                                   recoveredValue1099 = recoveredValue1163;
                                                   recoveredValue1100 = recoveredValue1164;
                                                   recoveredValue1101 = recoveredValue1165;
                                                   recoveredValue1102 = recoveredValue1166;
                                                   recoveredValue1103 = recoveredValue1167;
                                                   continue looprecoveredValue1104;
                                                } else {
                                                   int recoveredValue1168 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                                   int recoveredValue1169 = (recoveredValue1168 - 1);
                                                   if (recoveredValue24 >= recoveredValue1169) {
                                                      int recoveredValue1170 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1111));
                                                      int recoveredValue1171 = recoveredValue1101 + (1);
                                                      com.spire.presentation.packages.sprckr recoveredValue1172 = (com.spire.presentation.packages.sprckr)(recoveredValue1099);
                                                      int recoveredValue1173 = (int)(recoveredValue1100);
                                                      int recoveredValue1174 = (int)(recoveredValue1171);
                                                      int recoveredValue1175 = (int)(recoveredValue1160);
                                                      java.util.Iterator recoveredValue1176 = (java.util.Iterator)(recoveredValue1097);
                                                      recoveredValue1099 = recoveredValue1172;
                                                      recoveredValue1100 = recoveredValue1173;
                                                      recoveredValue1101 = recoveredValue1174;
                                                      recoveredValue1102 = recoveredValue1175;
                                                      recoveredValue1103 = recoveredValue1176;
                                                      continue looprecoveredValue1104;
                                                   } else {
                                                      com.spire.presentation.packages.sprckr recoveredValue1177 = recoveredValue1109;
                                                      int recoveredValue1178 = 1;
                                                      recoveredValue1186 = (com.spire.presentation.packages.sprckr)(recoveredValue1177);
                     recoveredValue1187 = (int)(recoveredValue1178);
                     recoveredValue1188 = (int)(recoveredValue1101);
                     recoveredValue1189 = (int)(recoveredValue1160);
                                                      break loopExitrecoveredValue1098;
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          recoveredValue1186 = (com.spire.presentation.packages.sprckr)(recoveredValue1099);
                     recoveredValue1187 = (int)(recoveredValue1100);
                     recoveredValue1188 = (int)(recoveredValue1101);
                     recoveredValue1189 = (int)(recoveredValue1102);
                                          break loopExitrecoveredValue1098;
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprckr recoveredValue1181 = (com.spire.presentation.packages.sprckr)(recoveredValue1099);
                                    int recoveredValue1182 = (int)(recoveredValue1100);
                                    int recoveredValue1183 = (int)(recoveredValue1101);
                                    int recoveredValue1184 = (int)(recoveredValue1102);
                                    java.util.Iterator recoveredValue1185 = (java.util.Iterator)(recoveredValue1097);
                                    recoveredValue1099 = recoveredValue1181;
                                    recoveredValue1100 = recoveredValue1182;
                                    recoveredValue1101 = recoveredValue1183;
                                    recoveredValue1102 = recoveredValue1184;
                                    recoveredValue1103 = recoveredValue1185;
                                    continue looprecoveredValue1104;
                                 }
                              }
                           }
                           }
                           recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue1186);
      recoveredValue1694 = (int)(recoveredValue1187);
      recoveredValue1695 = (int)(recoveredValue1188);
      recoveredValue1696 = (int)(recoveredValue1189);
                           break joinrecoveredValue77;
                        } else {
                           int recoveredValue1191 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                           int recoveredValue1192 = (recoveredValue1191 - 1);
                           if (recoveredValue24 >= recoveredValue1192) {
                              int recoveredValue1193 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue803));
                              int recoveredValue1194 = recoveredValue72 + (1);
                              java.util.Iterator recoveredValue1195 = ((java.lang.Iterable)(recoveredValue801)).iterator();
                              java.util.Iterator recoveredValue1196 = recoveredValue1195;
                              com.spire.presentation.packages.sprckr recoveredValue1198 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
                              int recoveredValue1199 = (int)(recoveredValue34);
                              int recoveredValue1200 = (int)(recoveredValue1194);
                              int recoveredValue1201 = (int)(recoveredValue1093);
                              java.util.Iterator recoveredValue1202 = (java.util.Iterator)(recoveredValue1195);
                              com.spire.presentation.packages.sprckr recoveredValue1285;
                              int recoveredValue1286;
                              int recoveredValue1287;
                              int recoveredValue1288;
                              loopExitrecoveredValue1197: {
                        looprecoveredValue1203: while (true) {
                                 boolean recoveredValue1204 = ((java.util.Iterator)(recoveredValue1202)).hasNext();
                                 if ((recoveredValue1204 ? 1 : 0) == 0) {
                                    recoveredValue1285 = (com.spire.presentation.packages.sprckr)(recoveredValue1198);
                        recoveredValue1286 = (int)(recoveredValue1199);
                        recoveredValue1287 = (int)(recoveredValue1200);
                        recoveredValue1288 = (int)(recoveredValue1201);
                                    break loopExitrecoveredValue1197;
                                 } else {
                                    java.lang.Object recoveredValue1206 = ((java.util.Iterator)(recoveredValue1196)).next();
                                    com.spire.presentation.packages.sprckr recoveredValue1207 = (com.spire.presentation.packages.sprckr)((java.lang.Object)(recoveredValue1206));
                                    com.spire.presentation.packages.sprckr recoveredValue1208 = recoveredValue1207;
                                    com.spire.presentation.packages.sprair recoveredValue1209 = ((com.spire.presentation.packages.sprckr)(recoveredValue1207)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                                    com.spire.presentation.packages.sprair recoveredValue1210 = recoveredValue1209;
                                    if (recoveredValue1209 != null) {
                                       if (recoveredValue1201 < recoveredValue61) {
                                          if (recoveredValue1200 < recoveredValue51) {
                                             int recoveredValue1211 = recoveredValue1200 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue1212 = (com.spire.presentation.packages.sprckr)(recoveredValue1198);
                                             int recoveredValue1213 = (int)(recoveredValue1199);
                                             int recoveredValue1214 = (int)(recoveredValue1211);
                                             int recoveredValue1215 = (int)(recoveredValue1201);
                                             java.util.Iterator recoveredValue1216 = (java.util.Iterator)(recoveredValue1196);
                                             recoveredValue1198 = recoveredValue1212;
                                             recoveredValue1199 = recoveredValue1213;
                                             recoveredValue1200 = recoveredValue1214;
                                             recoveredValue1201 = recoveredValue1215;
                                             recoveredValue1202 = recoveredValue1216;
                                             continue looprecoveredValue1203;
                                          } else {
                                             int recoveredValue1217 = (recoveredValue1200 % recoveredValue71);
                                             if (recoveredValue1217 != 0) {
                                                int recoveredValue1218 = recoveredValue1200 + (1);
                                                com.spire.presentation.packages.sprckr recoveredValue1219 = (com.spire.presentation.packages.sprckr)(recoveredValue1198);
                                                int recoveredValue1220 = (int)(recoveredValue1199);
                                                int recoveredValue1221 = (int)(recoveredValue1218);
                                                int recoveredValue1222 = (int)(recoveredValue1201);
                                                java.util.Iterator recoveredValue1223 = (java.util.Iterator)(recoveredValue1196);
                                                recoveredValue1198 = recoveredValue1219;
                                                recoveredValue1199 = recoveredValue1220;
                                                recoveredValue1200 = recoveredValue1221;
                                                recoveredValue1201 = recoveredValue1222;
                                                recoveredValue1202 = recoveredValue1223;
                                                continue looprecoveredValue1203;
                                             } else {
                                                int recoveredValue1224 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                                int recoveredValue1225 = recoveredValue1201 + (1);
                                                if (recoveredValue1224 <= 1) {
                                                   int recoveredValue1226 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1210));
                                                   int recoveredValue1227 = recoveredValue1200 + (1);
                                                   com.spire.presentation.packages.sprckr recoveredValue1228 = (com.spire.presentation.packages.sprckr)(recoveredValue1198);
                                                   int recoveredValue1229 = (int)(recoveredValue1199);
                                                   int recoveredValue1230 = (int)(recoveredValue1227);
                                                   int recoveredValue1231 = (int)(recoveredValue1225);
                                                   java.util.Iterator recoveredValue1232 = (java.util.Iterator)(recoveredValue1196);
                                                   recoveredValue1198 = recoveredValue1228;
                                                   recoveredValue1199 = recoveredValue1229;
                                                   recoveredValue1200 = recoveredValue1230;
                                                   recoveredValue1201 = recoveredValue1231;
                                                   recoveredValue1202 = recoveredValue1232;
                                                   continue looprecoveredValue1203;
                                                } else {
                                                   int recoveredValue1233 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                                   int recoveredValue1234 = (recoveredValue1233 - 1);
                                                   if (recoveredValue24 >= recoveredValue1234) {
                                                      int recoveredValue1235 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1210));
                                                      int recoveredValue1236 = recoveredValue1200 + (1);
                                                      com.spire.presentation.packages.sprckr recoveredValue1237 = (com.spire.presentation.packages.sprckr)(recoveredValue1198);
                                                      int recoveredValue1238 = (int)(recoveredValue1199);
                                                      int recoveredValue1239 = (int)(recoveredValue1236);
                                                      int recoveredValue1240 = (int)(recoveredValue1225);
                                                      java.util.Iterator recoveredValue1241 = (java.util.Iterator)(recoveredValue1196);
                                                      recoveredValue1198 = recoveredValue1237;
                                                      recoveredValue1199 = recoveredValue1238;
                                                      recoveredValue1200 = recoveredValue1239;
                                                      recoveredValue1201 = recoveredValue1240;
                                                      recoveredValue1202 = recoveredValue1241;
                                                      continue looprecoveredValue1203;
                                                   } else {
                                                      com.spire.presentation.packages.sprckr recoveredValue1242 = recoveredValue1208;
                                                      int recoveredValue1243 = 1;
                                                      recoveredValue1285 = (com.spire.presentation.packages.sprckr)(recoveredValue1242);
                        recoveredValue1286 = (int)(recoveredValue1243);
                        recoveredValue1287 = (int)(recoveredValue1200);
                        recoveredValue1288 = (int)(recoveredValue1225);
                                                      break loopExitrecoveredValue1197;
                                                   }
                                                }
                                             }
                                          }
                                       } else {
                                          if (recoveredValue61 <= 0) {
                                             if (recoveredValue1200 < recoveredValue51) {
                                                int recoveredValue1245 = recoveredValue1200 + (1);
                                                com.spire.presentation.packages.sprckr recoveredValue1246 = (com.spire.presentation.packages.sprckr)(recoveredValue1198);
                                                int recoveredValue1247 = (int)(recoveredValue1199);
                                                int recoveredValue1248 = (int)(recoveredValue1245);
                                                int recoveredValue1249 = (int)(recoveredValue1201);
                                                java.util.Iterator recoveredValue1250 = (java.util.Iterator)(recoveredValue1196);
                                                recoveredValue1198 = recoveredValue1246;
                                                recoveredValue1199 = recoveredValue1247;
                                                recoveredValue1200 = recoveredValue1248;
                                                recoveredValue1201 = recoveredValue1249;
                                                recoveredValue1202 = recoveredValue1250;
                                                continue looprecoveredValue1203;
                                             } else {
                                                int recoveredValue1251 = (recoveredValue1200 % recoveredValue71);
                                                if (recoveredValue1251 != 0) {
                                                   int recoveredValue1252 = recoveredValue1200 + (1);
                                                   com.spire.presentation.packages.sprckr recoveredValue1253 = (com.spire.presentation.packages.sprckr)(recoveredValue1198);
                                                   int recoveredValue1254 = (int)(recoveredValue1199);
                                                   int recoveredValue1255 = (int)(recoveredValue1252);
                                                   int recoveredValue1256 = (int)(recoveredValue1201);
                                                   java.util.Iterator recoveredValue1257 = (java.util.Iterator)(recoveredValue1196);
                                                   recoveredValue1198 = recoveredValue1253;
                                                   recoveredValue1199 = recoveredValue1254;
                                                   recoveredValue1200 = recoveredValue1255;
                                                   recoveredValue1201 = recoveredValue1256;
                                                   recoveredValue1202 = recoveredValue1257;
                                                   continue looprecoveredValue1203;
                                                } else {
                                                   int recoveredValue1258 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                                   int recoveredValue1259 = recoveredValue1201 + (1);
                                                   if (recoveredValue1258 <= 1) {
                                                      int recoveredValue1260 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1210));
                                                      int recoveredValue1261 = recoveredValue1200 + (1);
                                                      com.spire.presentation.packages.sprckr recoveredValue1262 = (com.spire.presentation.packages.sprckr)(recoveredValue1198);
                                                      int recoveredValue1263 = (int)(recoveredValue1199);
                                                      int recoveredValue1264 = (int)(recoveredValue1261);
                                                      int recoveredValue1265 = (int)(recoveredValue1259);
                                                      java.util.Iterator recoveredValue1266 = (java.util.Iterator)(recoveredValue1196);
                                                      recoveredValue1198 = recoveredValue1262;
                                                      recoveredValue1199 = recoveredValue1263;
                                                      recoveredValue1200 = recoveredValue1264;
                                                      recoveredValue1201 = recoveredValue1265;
                                                      recoveredValue1202 = recoveredValue1266;
                                                      continue looprecoveredValue1203;
                                                   } else {
                                                      int recoveredValue1267 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                                      int recoveredValue1268 = (recoveredValue1267 - 1);
                                                      if (recoveredValue24 >= recoveredValue1268) {
                                                         int recoveredValue1269 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1210));
                                                         int recoveredValue1270 = recoveredValue1200 + (1);
                                                         com.spire.presentation.packages.sprckr recoveredValue1271 = (com.spire.presentation.packages.sprckr)(recoveredValue1198);
                                                         int recoveredValue1272 = (int)(recoveredValue1199);
                                                         int recoveredValue1273 = (int)(recoveredValue1270);
                                                         int recoveredValue1274 = (int)(recoveredValue1259);
                                                         java.util.Iterator recoveredValue1275 = (java.util.Iterator)(recoveredValue1196);
                                                         recoveredValue1198 = recoveredValue1271;
                                                         recoveredValue1199 = recoveredValue1272;
                                                         recoveredValue1200 = recoveredValue1273;
                                                         recoveredValue1201 = recoveredValue1274;
                                                         recoveredValue1202 = recoveredValue1275;
                                                         continue looprecoveredValue1203;
                                                      } else {
                                                         com.spire.presentation.packages.sprckr recoveredValue1276 = recoveredValue1208;
                                                         int recoveredValue1277 = 1;
                                                         recoveredValue1285 = (com.spire.presentation.packages.sprckr)(recoveredValue1276);
                        recoveredValue1286 = (int)(recoveredValue1277);
                        recoveredValue1287 = (int)(recoveredValue1200);
                        recoveredValue1288 = (int)(recoveredValue1259);
                                                         break loopExitrecoveredValue1197;
                                                      }
                                                   }
                                                }
                                             }
                                          } else {
                                             recoveredValue1285 = (com.spire.presentation.packages.sprckr)(recoveredValue1198);
                        recoveredValue1286 = (int)(recoveredValue1199);
                        recoveredValue1287 = (int)(recoveredValue1200);
                        recoveredValue1288 = (int)(recoveredValue1201);
                                             break loopExitrecoveredValue1197;
                                          }
                                       }
                                    } else {
                                       com.spire.presentation.packages.sprckr recoveredValue1280 = (com.spire.presentation.packages.sprckr)(recoveredValue1198);
                                       int recoveredValue1281 = (int)(recoveredValue1199);
                                       int recoveredValue1282 = (int)(recoveredValue1200);
                                       int recoveredValue1283 = (int)(recoveredValue1201);
                                       java.util.Iterator recoveredValue1284 = (java.util.Iterator)(recoveredValue1196);
                                       recoveredValue1198 = recoveredValue1280;
                                       recoveredValue1199 = recoveredValue1281;
                                       recoveredValue1200 = recoveredValue1282;
                                       recoveredValue1201 = recoveredValue1283;
                                       recoveredValue1202 = recoveredValue1284;
                                       continue looprecoveredValue1203;
                                    }
                                 }
                              }
                              }
                              recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue1285);
      recoveredValue1694 = (int)(recoveredValue1286);
      recoveredValue1695 = (int)(recoveredValue1287);
      recoveredValue1696 = (int)(recoveredValue1288);
                              break joinrecoveredValue77;
                           } else {
                              int recoveredValue1290 = 1;
                              recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue1290);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue1093);
                              break joinrecoveredValue77;
                           }
                        }
                     }
                  }
               }
               }
               case 6: {
               com.spire.presentation.packages.sprwvn recoveredValue1292 = ((com.spire.presentation.packages.sprckr)(recoveredValue22)).spr_u251A__u253F_((int)(1));
               com.spire.presentation.packages.sprwvn recoveredValue1293 = recoveredValue1292;
               java.util.Iterator recoveredValue1294 = ((java.lang.Iterable)(recoveredValue1292)).iterator();
               java.util.Iterator recoveredValue1295 = recoveredValue1294;
               com.spire.presentation.packages.sprckr recoveredValue1296 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
               int recoveredValue1297 = (int)(recoveredValue34);
               int recoveredValue1298 = (int)(recoveredValue73);
               looprecoveredValue1299: while (true) {
                  boolean recoveredValue1300 = ((java.util.Iterator)(recoveredValue1295)).hasNext();
                  if ((recoveredValue1300 ? 1 : 0) == 0) {
                     recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue1296);
      recoveredValue1694 = (int)(recoveredValue1297);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue1298);
                     break joinrecoveredValue77;
                  } else {
                     java.lang.Object recoveredValue1302 = ((java.util.Iterator)(recoveredValue1295)).next();
                     com.spire.presentation.packages.sprckr recoveredValue1303 = (com.spire.presentation.packages.sprckr)((java.lang.Object)(recoveredValue1302));
                     com.spire.presentation.packages.sprckr recoveredValue1304 = recoveredValue1303;
                     com.spire.presentation.packages.sprwvn recoveredValue1306 = new com.spire.presentation.packages.sprwvn();
                     com.spire.presentation.packages.sprwvn recoveredValue1307 = recoveredValue1306;
                     ((com.spire.presentation.packages.sprckr)(recoveredValue1304)).spr_u2578__u253F_((com.spire.presentation.packages.sprwvn)(recoveredValue1307));
                     java.util.Iterator recoveredValue1308 = ((java.lang.Iterable)(recoveredValue1307)).iterator();
                     java.util.Iterator recoveredValue1309 = recoveredValue1308;
                     com.spire.presentation.packages.sprckr recoveredValue1310 = (com.spire.presentation.packages.sprckr)(recoveredValue1296);
                     int recoveredValue1311 = (int)(recoveredValue1297);
                     int recoveredValue1312 = (int)(recoveredValue72);
                     int recoveredValue1313 = (int)(recoveredValue1298);
                     java.util.Iterator recoveredValue1314 = (java.util.Iterator)(recoveredValue1308);
                     looprecoveredValue1315: while (true) {
                        boolean recoveredValue1316 = ((java.util.Iterator)(recoveredValue1314)).hasNext();
                        if ((recoveredValue1316 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprckr recoveredValue1317 = (com.spire.presentation.packages.sprckr)(recoveredValue1310);
                           int recoveredValue1318 = (int)(recoveredValue1311);
                           int recoveredValue1319 = (int)(recoveredValue1313);
                           recoveredValue1296 = recoveredValue1317;
                           recoveredValue1297 = recoveredValue1318;
                           recoveredValue1298 = recoveredValue1319;
                           continue looprecoveredValue1299;
                        } else {
                           java.lang.Object recoveredValue1320 = ((java.util.Iterator)(recoveredValue1309)).next();
                           com.spire.presentation.packages.sprckr recoveredValue1321 = (com.spire.presentation.packages.sprckr)((java.lang.Object)(recoveredValue1320));
                           com.spire.presentation.packages.sprckr recoveredValue1322 = recoveredValue1321;
                           com.spire.presentation.packages.sprair recoveredValue1323 = ((com.spire.presentation.packages.sprckr)(recoveredValue1321)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                           com.spire.presentation.packages.sprair recoveredValue1324 = recoveredValue1323;
                           if (recoveredValue1323 != null) {
                              if (recoveredValue1313 < recoveredValue61) {
                                 if (recoveredValue1312 < recoveredValue51) {
                                    int recoveredValue1325 = recoveredValue1312 + (1);
                                    com.spire.presentation.packages.sprckr recoveredValue1326 = (com.spire.presentation.packages.sprckr)(recoveredValue1310);
                                    int recoveredValue1327 = (int)(recoveredValue1311);
                                    int recoveredValue1328 = (int)(recoveredValue1325);
                                    int recoveredValue1329 = (int)(recoveredValue1313);
                                    java.util.Iterator recoveredValue1330 = (java.util.Iterator)(recoveredValue1309);
                                    recoveredValue1310 = recoveredValue1326;
                                    recoveredValue1311 = recoveredValue1327;
                                    recoveredValue1312 = recoveredValue1328;
                                    recoveredValue1313 = recoveredValue1329;
                                    recoveredValue1314 = recoveredValue1330;
                                    continue looprecoveredValue1315;
                                 } else {
                                    int recoveredValue1331 = (recoveredValue1312 % recoveredValue71);
                                    if (recoveredValue1331 != 0) {
                                       int recoveredValue1332 = recoveredValue1312 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue1333 = (com.spire.presentation.packages.sprckr)(recoveredValue1310);
                                       int recoveredValue1334 = (int)(recoveredValue1311);
                                       int recoveredValue1335 = (int)(recoveredValue1332);
                                       int recoveredValue1336 = (int)(recoveredValue1313);
                                       java.util.Iterator recoveredValue1337 = (java.util.Iterator)(recoveredValue1309);
                                       recoveredValue1310 = recoveredValue1333;
                                       recoveredValue1311 = recoveredValue1334;
                                       recoveredValue1312 = recoveredValue1335;
                                       recoveredValue1313 = recoveredValue1336;
                                       recoveredValue1314 = recoveredValue1337;
                                       continue looprecoveredValue1315;
                                    } else {
                                       int recoveredValue1338 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                       int recoveredValue1339 = recoveredValue1313 + (1);
                                       if (recoveredValue1338 <= 1) {
                                          int recoveredValue1340 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1324));
                                          int recoveredValue1341 = recoveredValue1312 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue1342 = (com.spire.presentation.packages.sprckr)(recoveredValue1310);
                                          int recoveredValue1343 = (int)(recoveredValue1311);
                                          int recoveredValue1344 = (int)(recoveredValue1341);
                                          int recoveredValue1345 = (int)(recoveredValue1339);
                                          java.util.Iterator recoveredValue1346 = (java.util.Iterator)(recoveredValue1309);
                                          recoveredValue1310 = recoveredValue1342;
                                          recoveredValue1311 = recoveredValue1343;
                                          recoveredValue1312 = recoveredValue1344;
                                          recoveredValue1313 = recoveredValue1345;
                                          recoveredValue1314 = recoveredValue1346;
                                          continue looprecoveredValue1315;
                                       } else {
                                          int recoveredValue1347 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                          int recoveredValue1348 = (recoveredValue1347 - 1);
                                          if (recoveredValue24 >= recoveredValue1348) {
                                             int recoveredValue1349 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1324));
                                             int recoveredValue1350 = recoveredValue1312 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue1351 = (com.spire.presentation.packages.sprckr)(recoveredValue1310);
                                             int recoveredValue1352 = (int)(recoveredValue1311);
                                             int recoveredValue1353 = (int)(recoveredValue1350);
                                             int recoveredValue1354 = (int)(recoveredValue1339);
                                             java.util.Iterator recoveredValue1355 = (java.util.Iterator)(recoveredValue1309);
                                             recoveredValue1310 = recoveredValue1351;
                                             recoveredValue1311 = recoveredValue1352;
                                             recoveredValue1312 = recoveredValue1353;
                                             recoveredValue1313 = recoveredValue1354;
                                             recoveredValue1314 = recoveredValue1355;
                                             continue looprecoveredValue1315;
                                          } else {
                                             com.spire.presentation.packages.sprckr recoveredValue1356 = recoveredValue1322;
                                             int recoveredValue1357 = 1;
                                             com.spire.presentation.packages.sprckr recoveredValue1358 = (com.spire.presentation.packages.sprckr)(recoveredValue1356);
                                             int recoveredValue1359 = (int)(recoveredValue1357);
                                             int recoveredValue1360 = (int)(recoveredValue1339);
                                             recoveredValue1296 = recoveredValue1358;
                                             recoveredValue1297 = recoveredValue1359;
                                             recoveredValue1298 = recoveredValue1360;
                                             continue looprecoveredValue1299;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 if (recoveredValue61 <= 0) {
                                    if (recoveredValue1312 < recoveredValue51) {
                                       int recoveredValue1361 = recoveredValue1312 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue1362 = (com.spire.presentation.packages.sprckr)(recoveredValue1310);
                                       int recoveredValue1363 = (int)(recoveredValue1311);
                                       int recoveredValue1364 = (int)(recoveredValue1361);
                                       int recoveredValue1365 = (int)(recoveredValue1313);
                                       java.util.Iterator recoveredValue1366 = (java.util.Iterator)(recoveredValue1309);
                                       recoveredValue1310 = recoveredValue1362;
                                       recoveredValue1311 = recoveredValue1363;
                                       recoveredValue1312 = recoveredValue1364;
                                       recoveredValue1313 = recoveredValue1365;
                                       recoveredValue1314 = recoveredValue1366;
                                       continue looprecoveredValue1315;
                                    } else {
                                       int recoveredValue1367 = (recoveredValue1312 % recoveredValue71);
                                       if (recoveredValue1367 != 0) {
                                          int recoveredValue1368 = recoveredValue1312 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue1369 = (com.spire.presentation.packages.sprckr)(recoveredValue1310);
                                          int recoveredValue1370 = (int)(recoveredValue1311);
                                          int recoveredValue1371 = (int)(recoveredValue1368);
                                          int recoveredValue1372 = (int)(recoveredValue1313);
                                          java.util.Iterator recoveredValue1373 = (java.util.Iterator)(recoveredValue1309);
                                          recoveredValue1310 = recoveredValue1369;
                                          recoveredValue1311 = recoveredValue1370;
                                          recoveredValue1312 = recoveredValue1371;
                                          recoveredValue1313 = recoveredValue1372;
                                          recoveredValue1314 = recoveredValue1373;
                                          continue looprecoveredValue1315;
                                       } else {
                                          int recoveredValue1374 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                          int recoveredValue1375 = recoveredValue1313 + (1);
                                          if (recoveredValue1374 <= 1) {
                                             int recoveredValue1376 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1324));
                                             int recoveredValue1377 = recoveredValue1312 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue1378 = (com.spire.presentation.packages.sprckr)(recoveredValue1310);
                                             int recoveredValue1379 = (int)(recoveredValue1311);
                                             int recoveredValue1380 = (int)(recoveredValue1377);
                                             int recoveredValue1381 = (int)(recoveredValue1375);
                                             java.util.Iterator recoveredValue1382 = (java.util.Iterator)(recoveredValue1309);
                                             recoveredValue1310 = recoveredValue1378;
                                             recoveredValue1311 = recoveredValue1379;
                                             recoveredValue1312 = recoveredValue1380;
                                             recoveredValue1313 = recoveredValue1381;
                                             recoveredValue1314 = recoveredValue1382;
                                             continue looprecoveredValue1315;
                                          } else {
                                             int recoveredValue1383 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                             int recoveredValue1384 = (recoveredValue1383 - 1);
                                             if (recoveredValue24 >= recoveredValue1384) {
                                                int recoveredValue1385 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1324));
                                                int recoveredValue1386 = recoveredValue1312 + (1);
                                                com.spire.presentation.packages.sprckr recoveredValue1387 = (com.spire.presentation.packages.sprckr)(recoveredValue1310);
                                                int recoveredValue1388 = (int)(recoveredValue1311);
                                                int recoveredValue1389 = (int)(recoveredValue1386);
                                                int recoveredValue1390 = (int)(recoveredValue1375);
                                                java.util.Iterator recoveredValue1391 = (java.util.Iterator)(recoveredValue1309);
                                                recoveredValue1310 = recoveredValue1387;
                                                recoveredValue1311 = recoveredValue1388;
                                                recoveredValue1312 = recoveredValue1389;
                                                recoveredValue1313 = recoveredValue1390;
                                                recoveredValue1314 = recoveredValue1391;
                                                continue looprecoveredValue1315;
                                             } else {
                                                com.spire.presentation.packages.sprckr recoveredValue1392 = recoveredValue1322;
                                                int recoveredValue1393 = 1;
                                                com.spire.presentation.packages.sprckr recoveredValue1394 = (com.spire.presentation.packages.sprckr)(recoveredValue1392);
                                                int recoveredValue1395 = (int)(recoveredValue1393);
                                                int recoveredValue1396 = (int)(recoveredValue1375);
                                                recoveredValue1296 = recoveredValue1394;
                                                recoveredValue1297 = recoveredValue1395;
                                                recoveredValue1298 = recoveredValue1396;
                                                continue looprecoveredValue1299;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprckr recoveredValue1397 = (com.spire.presentation.packages.sprckr)(recoveredValue1310);
                                    int recoveredValue1398 = (int)(recoveredValue1311);
                                    int recoveredValue1399 = (int)(recoveredValue1313);
                                    recoveredValue1296 = recoveredValue1397;
                                    recoveredValue1297 = recoveredValue1398;
                                    recoveredValue1298 = recoveredValue1399;
                                    continue looprecoveredValue1299;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprckr recoveredValue1400 = (com.spire.presentation.packages.sprckr)(recoveredValue1310);
                              int recoveredValue1401 = (int)(recoveredValue1311);
                              int recoveredValue1402 = (int)(recoveredValue1312);
                              int recoveredValue1403 = (int)(recoveredValue1313);
                              java.util.Iterator recoveredValue1404 = (java.util.Iterator)(recoveredValue1309);
                              recoveredValue1310 = recoveredValue1400;
                              recoveredValue1311 = recoveredValue1401;
                              recoveredValue1312 = recoveredValue1402;
                              recoveredValue1313 = recoveredValue1403;
                              recoveredValue1314 = recoveredValue1404;
                              continue looprecoveredValue1315;
                           }
                        }
                     }
                  }
               }
               }
               case 7: {
               com.spire.presentation.packages.sprair recoveredValue1405 = ((com.spire.presentation.packages.sprckr)(recoveredValue22)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
               com.spire.presentation.packages.sprair recoveredValue1406 = recoveredValue1405;
               if (recoveredValue1405 != null) {
                  if (recoveredValue73 < recoveredValue61) {
                     if (recoveredValue72 < recoveredValue51) {
                        int recoveredValue1407 = recoveredValue72 + (1);
                        recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue1407);
      recoveredValue1696 = (int)(recoveredValue73);
                        break joinrecoveredValue77;
                     } else {
                        int recoveredValue1409 = (recoveredValue72 % recoveredValue71);
                        if (recoveredValue1409 != 0) {
                           int recoveredValue1410 = recoveredValue72 + (1);
                           recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue1410);
      recoveredValue1696 = (int)(recoveredValue73);
                           break joinrecoveredValue77;
                        } else {
                           int recoveredValue1412 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                           int recoveredValue1413 = recoveredValue73 + (1);
                           if (recoveredValue1412 <= 1) {
                              int recoveredValue1414 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1406));
                              int recoveredValue1415 = recoveredValue72 + (1);
                              recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue1415);
      recoveredValue1696 = (int)(recoveredValue1413);
                              break joinrecoveredValue77;
                           } else {
                              int recoveredValue1417 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                              int recoveredValue1418 = (recoveredValue1417 - 1);
                              if (recoveredValue24 >= recoveredValue1418) {
                                 int recoveredValue1419 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1406));
                                 int recoveredValue1420 = recoveredValue72 + (1);
                                 recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue1420);
      recoveredValue1696 = (int)(recoveredValue1413);
                                 break joinrecoveredValue77;
                              } else {
                                 int recoveredValue1422 = 1;
                                 recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue1422);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue1413);
                                 break joinrecoveredValue77;
                              }
                           }
                        }
                     }
                  } else {
                     if (recoveredValue61 <= 0) {
                        if (recoveredValue72 < recoveredValue51) {
                           int recoveredValue1424 = recoveredValue72 + (1);
                           recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue1424);
      recoveredValue1696 = (int)(recoveredValue73);
                           break joinrecoveredValue77;
                        } else {
                           int recoveredValue1426 = (recoveredValue72 % recoveredValue71);
                           if (recoveredValue1426 != 0) {
                              int recoveredValue1427 = recoveredValue72 + (1);
                              recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue1427);
      recoveredValue1696 = (int)(recoveredValue73);
                              break joinrecoveredValue77;
                           } else {
                              int recoveredValue1429 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                              int recoveredValue1430 = recoveredValue73 + (1);
                              if (recoveredValue1429 <= 1) {
                                 int recoveredValue1431 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1406));
                                 int recoveredValue1432 = recoveredValue72 + (1);
                                 recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue1432);
      recoveredValue1696 = (int)(recoveredValue1430);
                                 break joinrecoveredValue77;
                              } else {
                                 int recoveredValue1434 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                 int recoveredValue1435 = (recoveredValue1434 - 1);
                                 if (recoveredValue24 >= recoveredValue1435) {
                                    int recoveredValue1436 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1406));
                                    int recoveredValue1437 = recoveredValue72 + (1);
                                    recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue1437);
      recoveredValue1696 = (int)(recoveredValue1430);
                                    break joinrecoveredValue77;
                                 } else {
                                    int recoveredValue1439 = 1;
                                    recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue1439);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue1430);
                                    break joinrecoveredValue77;
                                 }
                              }
                           }
                        }
                     } else {
                        recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue73);
                        break joinrecoveredValue77;
                     }
                  }
               } else {
                  recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue73);
                  break joinrecoveredValue77;
               }
               }
               case 8: {
               recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue73);
               break joinrecoveredValue77;
               }
               case 9: {
               com.spire.presentation.packages.sprckr recoveredValue1444 = ((com.spire.presentation.packages.sprckr)(recoveredValue22)).spr_u2019_;
               if (recoveredValue1444 == null) {
                  recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue73);
                  break joinrecoveredValue77;
               } else {
                  com.spire.presentation.packages.sprckr recoveredValue1446 = ((com.spire.presentation.packages.sprckr)(recoveredValue22)).spr_u2019_;
                  com.spire.presentation.packages.sprair recoveredValue1447 = ((com.spire.presentation.packages.sprckr)(recoveredValue1446)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                  com.spire.presentation.packages.sprair recoveredValue1448 = recoveredValue1447;
                  if (recoveredValue1447 == null) {
                     recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue73);
                     break joinrecoveredValue77;
                  } else {
                     int recoveredValue1450 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                     if (recoveredValue1450 <= 1) {
                        int recoveredValue1451 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1448));
                        recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue73);
                        break joinrecoveredValue77;
                     } else {
                        int recoveredValue1453 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                        int recoveredValue1454 = (recoveredValue1453 - 1);
                        if (recoveredValue24 >= recoveredValue1454) {
                           int recoveredValue1455 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1448));
                           recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue73);
                           break joinrecoveredValue77;
                        } else {
                           com.spire.presentation.packages.sprckr recoveredValue1457 = ((com.spire.presentation.packages.sprckr)(recoveredValue22)).spr_u2019_;
                           com.spire.presentation.packages.sprckr recoveredValue1458 = recoveredValue1457;
                           int recoveredValue1459 = 1;
                           recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue1458);
      recoveredValue1694 = (int)(recoveredValue1459);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue73);
                           break joinrecoveredValue77;
                        }
                     }
                  }
               }
               }
               case 10: {
               com.spire.presentation.packages.sprwvn recoveredValue1461 = ((com.spire.presentation.packages.sprckr)(recoveredValue22)).spr_u251A__u253F_((int)(-1));
               com.spire.presentation.packages.sprwvn recoveredValue1462 = recoveredValue1461;
               java.util.Iterator recoveredValue1463 = ((java.lang.Iterable)(recoveredValue1461)).iterator();
               java.util.Iterator recoveredValue1464 = recoveredValue1463;
               com.spire.presentation.packages.sprckr recoveredValue1465 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
               int recoveredValue1466 = (int)(recoveredValue34);
               int recoveredValue1467 = (int)(recoveredValue73);
               looprecoveredValue1468: while (true) {
                  boolean recoveredValue1469 = ((java.util.Iterator)(recoveredValue1464)).hasNext();
                  if ((recoveredValue1469 ? 1 : 0) == 0) {
                     recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue1465);
      recoveredValue1694 = (int)(recoveredValue1466);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue1467);
                     break joinrecoveredValue77;
                  } else {
                     java.lang.Object recoveredValue1471 = ((java.util.Iterator)(recoveredValue1464)).next();
                     com.spire.presentation.packages.sprckr recoveredValue1472 = (com.spire.presentation.packages.sprckr)((java.lang.Object)(recoveredValue1471));
                     com.spire.presentation.packages.sprckr recoveredValue1473 = recoveredValue1472;
                     com.spire.presentation.packages.sprwvn recoveredValue1475 = new com.spire.presentation.packages.sprwvn();
                     com.spire.presentation.packages.sprwvn recoveredValue1476 = recoveredValue1475;
                     ((com.spire.presentation.packages.sprckr)(recoveredValue1473)).spr_u2578__u253F_((com.spire.presentation.packages.sprwvn)(recoveredValue1476));
                     java.util.Iterator recoveredValue1477 = ((java.lang.Iterable)(recoveredValue1476)).iterator();
                     java.util.Iterator recoveredValue1478 = recoveredValue1477;
                     com.spire.presentation.packages.sprckr recoveredValue1479 = (com.spire.presentation.packages.sprckr)(recoveredValue1465);
                     int recoveredValue1480 = (int)(recoveredValue1466);
                     int recoveredValue1481 = (int)(recoveredValue72);
                     int recoveredValue1482 = (int)(recoveredValue1467);
                     java.util.Iterator recoveredValue1483 = (java.util.Iterator)(recoveredValue1477);
                     looprecoveredValue1484: while (true) {
                        boolean recoveredValue1485 = ((java.util.Iterator)(recoveredValue1483)).hasNext();
                        if ((recoveredValue1485 ? 1 : 0) == 0) {
                           com.spire.presentation.packages.sprckr recoveredValue1486 = (com.spire.presentation.packages.sprckr)(recoveredValue1479);
                           int recoveredValue1487 = (int)(recoveredValue1480);
                           int recoveredValue1488 = (int)(recoveredValue1482);
                           recoveredValue1465 = recoveredValue1486;
                           recoveredValue1466 = recoveredValue1487;
                           recoveredValue1467 = recoveredValue1488;
                           continue looprecoveredValue1468;
                        } else {
                           java.lang.Object recoveredValue1489 = ((java.util.Iterator)(recoveredValue1478)).next();
                           com.spire.presentation.packages.sprckr recoveredValue1490 = (com.spire.presentation.packages.sprckr)((java.lang.Object)(recoveredValue1489));
                           com.spire.presentation.packages.sprckr recoveredValue1491 = recoveredValue1490;
                           com.spire.presentation.packages.sprair recoveredValue1492 = ((com.spire.presentation.packages.sprckr)(recoveredValue1490)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                           com.spire.presentation.packages.sprair recoveredValue1493 = recoveredValue1492;
                           if (recoveredValue1492 != null) {
                              if (recoveredValue1482 < recoveredValue61) {
                                 if (recoveredValue1481 < recoveredValue51) {
                                    int recoveredValue1494 = recoveredValue1481 + (1);
                                    com.spire.presentation.packages.sprckr recoveredValue1495 = (com.spire.presentation.packages.sprckr)(recoveredValue1479);
                                    int recoveredValue1496 = (int)(recoveredValue1480);
                                    int recoveredValue1497 = (int)(recoveredValue1494);
                                    int recoveredValue1498 = (int)(recoveredValue1482);
                                    java.util.Iterator recoveredValue1499 = (java.util.Iterator)(recoveredValue1478);
                                    recoveredValue1479 = recoveredValue1495;
                                    recoveredValue1480 = recoveredValue1496;
                                    recoveredValue1481 = recoveredValue1497;
                                    recoveredValue1482 = recoveredValue1498;
                                    recoveredValue1483 = recoveredValue1499;
                                    continue looprecoveredValue1484;
                                 } else {
                                    int recoveredValue1500 = (recoveredValue1481 % recoveredValue71);
                                    if (recoveredValue1500 != 0) {
                                       int recoveredValue1501 = recoveredValue1481 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue1502 = (com.spire.presentation.packages.sprckr)(recoveredValue1479);
                                       int recoveredValue1503 = (int)(recoveredValue1480);
                                       int recoveredValue1504 = (int)(recoveredValue1501);
                                       int recoveredValue1505 = (int)(recoveredValue1482);
                                       java.util.Iterator recoveredValue1506 = (java.util.Iterator)(recoveredValue1478);
                                       recoveredValue1479 = recoveredValue1502;
                                       recoveredValue1480 = recoveredValue1503;
                                       recoveredValue1481 = recoveredValue1504;
                                       recoveredValue1482 = recoveredValue1505;
                                       recoveredValue1483 = recoveredValue1506;
                                       continue looprecoveredValue1484;
                                    } else {
                                       int recoveredValue1507 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                       int recoveredValue1508 = recoveredValue1482 + (1);
                                       if (recoveredValue1507 <= 1) {
                                          int recoveredValue1509 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1493));
                                          int recoveredValue1510 = recoveredValue1481 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue1511 = (com.spire.presentation.packages.sprckr)(recoveredValue1479);
                                          int recoveredValue1512 = (int)(recoveredValue1480);
                                          int recoveredValue1513 = (int)(recoveredValue1510);
                                          int recoveredValue1514 = (int)(recoveredValue1508);
                                          java.util.Iterator recoveredValue1515 = (java.util.Iterator)(recoveredValue1478);
                                          recoveredValue1479 = recoveredValue1511;
                                          recoveredValue1480 = recoveredValue1512;
                                          recoveredValue1481 = recoveredValue1513;
                                          recoveredValue1482 = recoveredValue1514;
                                          recoveredValue1483 = recoveredValue1515;
                                          continue looprecoveredValue1484;
                                       } else {
                                          int recoveredValue1516 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                          int recoveredValue1517 = (recoveredValue1516 - 1);
                                          if (recoveredValue24 >= recoveredValue1517) {
                                             int recoveredValue1518 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1493));
                                             int recoveredValue1519 = recoveredValue1481 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue1520 = (com.spire.presentation.packages.sprckr)(recoveredValue1479);
                                             int recoveredValue1521 = (int)(recoveredValue1480);
                                             int recoveredValue1522 = (int)(recoveredValue1519);
                                             int recoveredValue1523 = (int)(recoveredValue1508);
                                             java.util.Iterator recoveredValue1524 = (java.util.Iterator)(recoveredValue1478);
                                             recoveredValue1479 = recoveredValue1520;
                                             recoveredValue1480 = recoveredValue1521;
                                             recoveredValue1481 = recoveredValue1522;
                                             recoveredValue1482 = recoveredValue1523;
                                             recoveredValue1483 = recoveredValue1524;
                                             continue looprecoveredValue1484;
                                          } else {
                                             com.spire.presentation.packages.sprckr recoveredValue1525 = recoveredValue1491;
                                             int recoveredValue1526 = 1;
                                             com.spire.presentation.packages.sprckr recoveredValue1527 = (com.spire.presentation.packages.sprckr)(recoveredValue1525);
                                             int recoveredValue1528 = (int)(recoveredValue1526);
                                             int recoveredValue1529 = (int)(recoveredValue1508);
                                             recoveredValue1465 = recoveredValue1527;
                                             recoveredValue1466 = recoveredValue1528;
                                             recoveredValue1467 = recoveredValue1529;
                                             continue looprecoveredValue1468;
                                          }
                                       }
                                    }
                                 }
                              } else {
                                 if (recoveredValue61 <= 0) {
                                    if (recoveredValue1481 < recoveredValue51) {
                                       int recoveredValue1530 = recoveredValue1481 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue1531 = (com.spire.presentation.packages.sprckr)(recoveredValue1479);
                                       int recoveredValue1532 = (int)(recoveredValue1480);
                                       int recoveredValue1533 = (int)(recoveredValue1530);
                                       int recoveredValue1534 = (int)(recoveredValue1482);
                                       java.util.Iterator recoveredValue1535 = (java.util.Iterator)(recoveredValue1478);
                                       recoveredValue1479 = recoveredValue1531;
                                       recoveredValue1480 = recoveredValue1532;
                                       recoveredValue1481 = recoveredValue1533;
                                       recoveredValue1482 = recoveredValue1534;
                                       recoveredValue1483 = recoveredValue1535;
                                       continue looprecoveredValue1484;
                                    } else {
                                       int recoveredValue1536 = (recoveredValue1481 % recoveredValue71);
                                       if (recoveredValue1536 != 0) {
                                          int recoveredValue1537 = recoveredValue1481 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue1538 = (com.spire.presentation.packages.sprckr)(recoveredValue1479);
                                          int recoveredValue1539 = (int)(recoveredValue1480);
                                          int recoveredValue1540 = (int)(recoveredValue1537);
                                          int recoveredValue1541 = (int)(recoveredValue1482);
                                          java.util.Iterator recoveredValue1542 = (java.util.Iterator)(recoveredValue1478);
                                          recoveredValue1479 = recoveredValue1538;
                                          recoveredValue1480 = recoveredValue1539;
                                          recoveredValue1481 = recoveredValue1540;
                                          recoveredValue1482 = recoveredValue1541;
                                          recoveredValue1483 = recoveredValue1542;
                                          continue looprecoveredValue1484;
                                       } else {
                                          int recoveredValue1543 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                          int recoveredValue1544 = recoveredValue1482 + (1);
                                          if (recoveredValue1543 <= 1) {
                                             int recoveredValue1545 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1493));
                                             int recoveredValue1546 = recoveredValue1481 + (1);
                                             com.spire.presentation.packages.sprckr recoveredValue1547 = (com.spire.presentation.packages.sprckr)(recoveredValue1479);
                                             int recoveredValue1548 = (int)(recoveredValue1480);
                                             int recoveredValue1549 = (int)(recoveredValue1546);
                                             int recoveredValue1550 = (int)(recoveredValue1544);
                                             java.util.Iterator recoveredValue1551 = (java.util.Iterator)(recoveredValue1478);
                                             recoveredValue1479 = recoveredValue1547;
                                             recoveredValue1480 = recoveredValue1548;
                                             recoveredValue1481 = recoveredValue1549;
                                             recoveredValue1482 = recoveredValue1550;
                                             recoveredValue1483 = recoveredValue1551;
                                             continue looprecoveredValue1484;
                                          } else {
                                             int recoveredValue1552 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                             int recoveredValue1553 = (recoveredValue1552 - 1);
                                             if (recoveredValue24 >= recoveredValue1553) {
                                                int recoveredValue1554 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1493));
                                                int recoveredValue1555 = recoveredValue1481 + (1);
                                                com.spire.presentation.packages.sprckr recoveredValue1556 = (com.spire.presentation.packages.sprckr)(recoveredValue1479);
                                                int recoveredValue1557 = (int)(recoveredValue1480);
                                                int recoveredValue1558 = (int)(recoveredValue1555);
                                                int recoveredValue1559 = (int)(recoveredValue1544);
                                                java.util.Iterator recoveredValue1560 = (java.util.Iterator)(recoveredValue1478);
                                                recoveredValue1479 = recoveredValue1556;
                                                recoveredValue1480 = recoveredValue1557;
                                                recoveredValue1481 = recoveredValue1558;
                                                recoveredValue1482 = recoveredValue1559;
                                                recoveredValue1483 = recoveredValue1560;
                                                continue looprecoveredValue1484;
                                             } else {
                                                com.spire.presentation.packages.sprckr recoveredValue1561 = recoveredValue1491;
                                                int recoveredValue1562 = 1;
                                                com.spire.presentation.packages.sprckr recoveredValue1563 = (com.spire.presentation.packages.sprckr)(recoveredValue1561);
                                                int recoveredValue1564 = (int)(recoveredValue1562);
                                                int recoveredValue1565 = (int)(recoveredValue1544);
                                                recoveredValue1465 = recoveredValue1563;
                                                recoveredValue1466 = recoveredValue1564;
                                                recoveredValue1467 = recoveredValue1565;
                                                continue looprecoveredValue1468;
                                             }
                                          }
                                       }
                                    }
                                 } else {
                                    com.spire.presentation.packages.sprckr recoveredValue1566 = (com.spire.presentation.packages.sprckr)(recoveredValue1479);
                                    int recoveredValue1567 = (int)(recoveredValue1480);
                                    int recoveredValue1568 = (int)(recoveredValue1482);
                                    recoveredValue1465 = recoveredValue1566;
                                    recoveredValue1466 = recoveredValue1567;
                                    recoveredValue1467 = recoveredValue1568;
                                    continue looprecoveredValue1468;
                                 }
                              }
                           } else {
                              com.spire.presentation.packages.sprckr recoveredValue1569 = (com.spire.presentation.packages.sprckr)(recoveredValue1479);
                              int recoveredValue1570 = (int)(recoveredValue1480);
                              int recoveredValue1571 = (int)(recoveredValue1481);
                              int recoveredValue1572 = (int)(recoveredValue1482);
                              java.util.Iterator recoveredValue1573 = (java.util.Iterator)(recoveredValue1478);
                              recoveredValue1479 = recoveredValue1569;
                              recoveredValue1480 = recoveredValue1570;
                              recoveredValue1481 = recoveredValue1571;
                              recoveredValue1482 = recoveredValue1572;
                              recoveredValue1483 = recoveredValue1573;
                              continue looprecoveredValue1484;
                           }
                        }
                     }
                  }
               }
               }
               case 11: {
               com.spire.presentation.packages.sprwvn recoveredValue1574 = ((com.spire.presentation.packages.sprckr)(recoveredValue22)).spr_u251A__u253F_((int)(-1));
               com.spire.presentation.packages.sprwvn recoveredValue1575 = recoveredValue1574;
               java.util.Iterator recoveredValue1576 = ((java.lang.Iterable)(recoveredValue1574)).iterator();
               java.util.Iterator recoveredValue1577 = recoveredValue1576;
               com.spire.presentation.packages.sprckr recoveredValue1578 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
               int recoveredValue1579 = (int)(recoveredValue34);
               int recoveredValue1580 = (int)(recoveredValue72);
               int recoveredValue1581 = (int)(recoveredValue73);
               java.util.Iterator recoveredValue1582 = (java.util.Iterator)(recoveredValue1576);
               looprecoveredValue1583: while (true) {
                  boolean recoveredValue1584 = ((java.util.Iterator)(recoveredValue1582)).hasNext();
                  if ((recoveredValue1584 ? 1 : 0) == 0) {
                     recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue1578);
      recoveredValue1694 = (int)(recoveredValue1579);
      recoveredValue1695 = (int)(recoveredValue1580);
      recoveredValue1696 = (int)(recoveredValue1581);
                     break joinrecoveredValue77;
                  } else {
                     java.lang.Object recoveredValue1586 = ((java.util.Iterator)(recoveredValue1577)).next();
                     com.spire.presentation.packages.sprckr recoveredValue1587 = (com.spire.presentation.packages.sprckr)((java.lang.Object)(recoveredValue1586));
                     com.spire.presentation.packages.sprckr recoveredValue1588 = recoveredValue1587;
                     com.spire.presentation.packages.sprair recoveredValue1589 = ((com.spire.presentation.packages.sprckr)(recoveredValue1587)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
                     com.spire.presentation.packages.sprair recoveredValue1590 = recoveredValue1589;
                     if (recoveredValue1589 != null) {
                        if (recoveredValue1581 < recoveredValue61) {
                           if (recoveredValue1580 < recoveredValue51) {
                              int recoveredValue1591 = recoveredValue1580 + (1);
                              com.spire.presentation.packages.sprckr recoveredValue1592 = (com.spire.presentation.packages.sprckr)(recoveredValue1578);
                              int recoveredValue1593 = (int)(recoveredValue1579);
                              int recoveredValue1594 = (int)(recoveredValue1591);
                              int recoveredValue1595 = (int)(recoveredValue1581);
                              java.util.Iterator recoveredValue1596 = (java.util.Iterator)(recoveredValue1577);
                              recoveredValue1578 = recoveredValue1592;
                              recoveredValue1579 = recoveredValue1593;
                              recoveredValue1580 = recoveredValue1594;
                              recoveredValue1581 = recoveredValue1595;
                              recoveredValue1582 = recoveredValue1596;
                              continue looprecoveredValue1583;
                           } else {
                              int recoveredValue1597 = (recoveredValue1580 % recoveredValue71);
                              if (recoveredValue1597 != 0) {
                                 int recoveredValue1598 = recoveredValue1580 + (1);
                                 com.spire.presentation.packages.sprckr recoveredValue1599 = (com.spire.presentation.packages.sprckr)(recoveredValue1578);
                                 int recoveredValue1600 = (int)(recoveredValue1579);
                                 int recoveredValue1601 = (int)(recoveredValue1598);
                                 int recoveredValue1602 = (int)(recoveredValue1581);
                                 java.util.Iterator recoveredValue1603 = (java.util.Iterator)(recoveredValue1577);
                                 recoveredValue1578 = recoveredValue1599;
                                 recoveredValue1579 = recoveredValue1600;
                                 recoveredValue1580 = recoveredValue1601;
                                 recoveredValue1581 = recoveredValue1602;
                                 recoveredValue1582 = recoveredValue1603;
                                 continue looprecoveredValue1583;
                              } else {
                                 int recoveredValue1604 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                 int recoveredValue1605 = recoveredValue1581 + (1);
                                 if (recoveredValue1604 <= 1) {
                                    int recoveredValue1606 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1590));
                                    int recoveredValue1607 = recoveredValue1580 + (1);
                                    com.spire.presentation.packages.sprckr recoveredValue1608 = (com.spire.presentation.packages.sprckr)(recoveredValue1578);
                                    int recoveredValue1609 = (int)(recoveredValue1579);
                                    int recoveredValue1610 = (int)(recoveredValue1607);
                                    int recoveredValue1611 = (int)(recoveredValue1605);
                                    java.util.Iterator recoveredValue1612 = (java.util.Iterator)(recoveredValue1577);
                                    recoveredValue1578 = recoveredValue1608;
                                    recoveredValue1579 = recoveredValue1609;
                                    recoveredValue1580 = recoveredValue1610;
                                    recoveredValue1581 = recoveredValue1611;
                                    recoveredValue1582 = recoveredValue1612;
                                    continue looprecoveredValue1583;
                                 } else {
                                    int recoveredValue1613 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                    int recoveredValue1614 = (recoveredValue1613 - 1);
                                    if (recoveredValue24 >= recoveredValue1614) {
                                       int recoveredValue1615 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1590));
                                       int recoveredValue1616 = recoveredValue1580 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue1617 = (com.spire.presentation.packages.sprckr)(recoveredValue1578);
                                       int recoveredValue1618 = (int)(recoveredValue1579);
                                       int recoveredValue1619 = (int)(recoveredValue1616);
                                       int recoveredValue1620 = (int)(recoveredValue1605);
                                       java.util.Iterator recoveredValue1621 = (java.util.Iterator)(recoveredValue1577);
                                       recoveredValue1578 = recoveredValue1617;
                                       recoveredValue1579 = recoveredValue1618;
                                       recoveredValue1580 = recoveredValue1619;
                                       recoveredValue1581 = recoveredValue1620;
                                       recoveredValue1582 = recoveredValue1621;
                                       continue looprecoveredValue1583;
                                    } else {
                                       com.spire.presentation.packages.sprckr recoveredValue1622 = recoveredValue1588;
                                       int recoveredValue1623 = 1;
                                       recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue1622);
      recoveredValue1694 = (int)(recoveredValue1623);
      recoveredValue1695 = (int)(recoveredValue1580);
      recoveredValue1696 = (int)(recoveredValue1605);
                                       break joinrecoveredValue77;
                                    }
                                 }
                              }
                           }
                        } else {
                           if (recoveredValue61 <= 0) {
                              if (recoveredValue1580 < recoveredValue51) {
                                 int recoveredValue1625 = recoveredValue1580 + (1);
                                 com.spire.presentation.packages.sprckr recoveredValue1626 = (com.spire.presentation.packages.sprckr)(recoveredValue1578);
                                 int recoveredValue1627 = (int)(recoveredValue1579);
                                 int recoveredValue1628 = (int)(recoveredValue1625);
                                 int recoveredValue1629 = (int)(recoveredValue1581);
                                 java.util.Iterator recoveredValue1630 = (java.util.Iterator)(recoveredValue1577);
                                 recoveredValue1578 = recoveredValue1626;
                                 recoveredValue1579 = recoveredValue1627;
                                 recoveredValue1580 = recoveredValue1628;
                                 recoveredValue1581 = recoveredValue1629;
                                 recoveredValue1582 = recoveredValue1630;
                                 continue looprecoveredValue1583;
                              } else {
                                 int recoveredValue1631 = (recoveredValue1580 % recoveredValue71);
                                 if (recoveredValue1631 != 0) {
                                    int recoveredValue1632 = recoveredValue1580 + (1);
                                    com.spire.presentation.packages.sprckr recoveredValue1633 = (com.spire.presentation.packages.sprckr)(recoveredValue1578);
                                    int recoveredValue1634 = (int)(recoveredValue1579);
                                    int recoveredValue1635 = (int)(recoveredValue1632);
                                    int recoveredValue1636 = (int)(recoveredValue1581);
                                    java.util.Iterator recoveredValue1637 = (java.util.Iterator)(recoveredValue1577);
                                    recoveredValue1578 = recoveredValue1633;
                                    recoveredValue1579 = recoveredValue1634;
                                    recoveredValue1580 = recoveredValue1635;
                                    recoveredValue1581 = recoveredValue1636;
                                    recoveredValue1582 = recoveredValue1637;
                                    continue looprecoveredValue1583;
                                 } else {
                                    int recoveredValue1638 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                    int recoveredValue1639 = recoveredValue1581 + (1);
                                    if (recoveredValue1638 <= 1) {
                                       int recoveredValue1640 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1590));
                                       int recoveredValue1641 = recoveredValue1580 + (1);
                                       com.spire.presentation.packages.sprckr recoveredValue1642 = (com.spire.presentation.packages.sprckr)(recoveredValue1578);
                                       int recoveredValue1643 = (int)(recoveredValue1579);
                                       int recoveredValue1644 = (int)(recoveredValue1641);
                                       int recoveredValue1645 = (int)(recoveredValue1639);
                                       java.util.Iterator recoveredValue1646 = (java.util.Iterator)(recoveredValue1577);
                                       recoveredValue1578 = recoveredValue1642;
                                       recoveredValue1579 = recoveredValue1643;
                                       recoveredValue1580 = recoveredValue1644;
                                       recoveredValue1581 = recoveredValue1645;
                                       recoveredValue1582 = recoveredValue1646;
                                       continue looprecoveredValue1583;
                                    } else {
                                       int recoveredValue1647 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                                       int recoveredValue1648 = (recoveredValue1647 - 1);
                                       if (recoveredValue24 >= recoveredValue1648) {
                                          int recoveredValue1649 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1590));
                                          int recoveredValue1650 = recoveredValue1580 + (1);
                                          com.spire.presentation.packages.sprckr recoveredValue1651 = (com.spire.presentation.packages.sprckr)(recoveredValue1578);
                                          int recoveredValue1652 = (int)(recoveredValue1579);
                                          int recoveredValue1653 = (int)(recoveredValue1650);
                                          int recoveredValue1654 = (int)(recoveredValue1639);
                                          java.util.Iterator recoveredValue1655 = (java.util.Iterator)(recoveredValue1577);
                                          recoveredValue1578 = recoveredValue1651;
                                          recoveredValue1579 = recoveredValue1652;
                                          recoveredValue1580 = recoveredValue1653;
                                          recoveredValue1581 = recoveredValue1654;
                                          recoveredValue1582 = recoveredValue1655;
                                          continue looprecoveredValue1583;
                                       } else {
                                          com.spire.presentation.packages.sprckr recoveredValue1656 = recoveredValue1588;
                                          int recoveredValue1657 = 1;
                                          recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue1656);
      recoveredValue1694 = (int)(recoveredValue1657);
      recoveredValue1695 = (int)(recoveredValue1580);
      recoveredValue1696 = (int)(recoveredValue1639);
                                          break joinrecoveredValue77;
                                       }
                                    }
                                 }
                              }
                           } else {
                              recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue1578);
      recoveredValue1694 = (int)(recoveredValue1579);
      recoveredValue1695 = (int)(recoveredValue1580);
      recoveredValue1696 = (int)(recoveredValue1581);
                              break joinrecoveredValue77;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprckr recoveredValue1660 = (com.spire.presentation.packages.sprckr)(recoveredValue1578);
                        int recoveredValue1661 = (int)(recoveredValue1579);
                        int recoveredValue1662 = (int)(recoveredValue1580);
                        int recoveredValue1663 = (int)(recoveredValue1581);
                        java.util.Iterator recoveredValue1664 = (java.util.Iterator)(recoveredValue1577);
                        recoveredValue1578 = recoveredValue1660;
                        recoveredValue1579 = recoveredValue1661;
                        recoveredValue1580 = recoveredValue1662;
                        recoveredValue1581 = recoveredValue1663;
                        recoveredValue1582 = recoveredValue1664;
                        continue looprecoveredValue1583;
                     }
                  }
               }
               }
               case 12: {
               int recoveredValue1665 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
               if (recoveredValue1665 <= 1) {
                  com.spire.presentation.packages.sprckr recoveredValue1666 = ((com.spire.presentation.packages.sprwgr)(this)).spr_u00AE_;
                  com.spire.presentation.packages.sprair recoveredValue1667 = ((com.spire.presentation.packages.sprckr)(recoveredValue1666)).spr_u203B_;
                  int recoveredValue1668 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1667));
                  recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue73);
                  break joinrecoveredValue77;
               } else {
                  int recoveredValue1670 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                  int recoveredValue1671 = (recoveredValue1670 - 1);
                  if (recoveredValue24 >= recoveredValue1671) {
                     com.spire.presentation.packages.sprckr recoveredValue1672 = ((com.spire.presentation.packages.sprwgr)(this)).spr_u00AE_;
                     com.spire.presentation.packages.sprair recoveredValue1673 = ((com.spire.presentation.packages.sprckr)(recoveredValue1672)).spr_u203B_;
                     int recoveredValue1674 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1673));
                     recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue73);
                     break joinrecoveredValue77;
                  } else {
                     com.spire.presentation.packages.sprckr recoveredValue1676 = ((com.spire.presentation.packages.sprwgr)(this)).spr_u00AE_;
                     com.spire.presentation.packages.sprckr recoveredValue1677 = recoveredValue1676;
                     int recoveredValue1678 = 1;
                     recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue1677);
      recoveredValue1694 = (int)(recoveredValue1678);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue73);
                     break joinrecoveredValue77;
                  }
               }
               }
               case 13: {
               com.spire.presentation.packages.sprair recoveredValue1680 = ((com.spire.presentation.packages.sprckr)(recoveredValue22)).spr_u203B__u253F_((com.spire.presentation.packages.sprjkr)(recoveredValue40));
               com.spire.presentation.packages.sprair recoveredValue1681 = recoveredValue1680;
               if (recoveredValue1680 == null) {
                  recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue73);
                  break joinrecoveredValue77;
               } else {
                  int recoveredValue1683 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                  if (recoveredValue1683 <= 1) {
                     int recoveredValue1684 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1681));
                     recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue73);
                     break joinrecoveredValue77;
                  } else {
                     int recoveredValue1686 = ((com.spire.presentation.packages.sprwvn)(arg0)).size();
                     int recoveredValue1687 = (recoveredValue1686 - 1);
                     if (recoveredValue24 >= recoveredValue1687) {
                        int recoveredValue1688 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(recoveredValue2), (java.lang.Object)(recoveredValue1681));
                        recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue73);
                        break joinrecoveredValue77;
                     } else {
                        int recoveredValue1690 = 1;
                        recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue1690);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue73);
                        break joinrecoveredValue77;
                     }
                  }
               }
               }
               default: {
               recoveredValue1693 = (com.spire.presentation.packages.sprckr)(recoveredValue22);
      recoveredValue1694 = (int)(recoveredValue34);
      recoveredValue1695 = (int)(recoveredValue72);
      recoveredValue1696 = (int)(recoveredValue73);
               break joinrecoveredValue77;
               }
            }
            }
            int recoveredValue1697 = recoveredValue24 + (1);
            com.spire.presentation.packages.sprckr recoveredValue1698 = (com.spire.presentation.packages.sprckr)(recoveredValue1693);
            int recoveredValue1699 = (int)(recoveredValue1694);
            int recoveredValue1700 = (int)(recoveredValue1697);
            int recoveredValue1701 = (int)(recoveredValue1697);
            recoveredValue22 = recoveredValue1698;
            recoveredValue23 = recoveredValue1699;
            recoveredValue24 = recoveredValue1700;
            recoveredValue25 = recoveredValue1701;
            continue looprecoveredValue26;
         }
      }
      }
      return (com.spire.presentation.packages.sprwvn)(recoveredValue2);
   }

   public sprdyq spr_u2022__u2540_/* $VF was: spr•╀ */() {
      return this.spr_u224B_;
   }

   public void spr_u2021__u2540_/* $VF was: spr‡╀ */() throws IllegalAccessException, InvocationTargetException, DocumentEditException, InstantiationException, sprpvaa, sprecr {
      sprtgr sprtgr = new sprtgr();
      sprvor sprvor = new sprvor();
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_u2022_ = this.spr_u2042_.spr_u2026_;
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_u224C_ = this.spr_u2042_.spr_u2031_;
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_uFE34_ = this.spr_u00A7_.spr_u2026_;
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_u203C_ = this.spr_u00A7_.spr_u203C_;
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_uFE3B_ = this.spr_u201C_.spr_u203C_;
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_u2018_ = this.spr_u201C_.spr_u2026_;
      this.spr_u00AE_.spr_u203B_.spr_u201D_.spr_u2023_ = true;
      sprmpr a = new sprmpr(null, this.spr_u00AE_);
      a.spr_u215D__u253D_/* $VF was: spr⅝┽ */(sprtgr);
      a.spr_u253F__u253E_/* $VF was: spr┿┾ */(sprvor);
      sprcxq sprcxq = (sprcxq)((sprbgr)this.spr_uFE34_.spr_u2022_.spr_u2031_).spr_u203C_.spr_u215C__u253E_/* $VF was: spr⅜┾ */(sprcxq.class, null);
      this.spr_u2021_ = new sproqr(this, sprcxq, a);
      this.spr_u2021_.spr_u2587__u253C_/* $VF was: spr▇┼ */(sprtgr);
      this.spr_u2021_.spr_u254B__u253C_/* $VF was: spr╋┼ */(sprvor);
      sprpjr ax = this.spr_u224B_.spr_u2026_.spr_u201D_.spr_u203C_;
      ax.spr_u222D_/* $VF was: spr∭ */();
      ax.spr_u2013__u253D_/* $VF was: spr–┽ */(sprtgr);
      ax.spr_u2013__u253D_/* $VF was: spr–┽ */(sprvor);
      ax.spr_u2013__u253D_/* $VF was: spr–┽ */(this.spr_u203B_);
      ax.spr_u2013__u253D_/* $VF was: spr–┽ */(this.spr_u2026_);
      if (this.spr_u2018_ != null) {
         ax.spr_u2013__u253D_/* $VF was: spr–┽ */(this.spr_u2018_);
      }

      this.spr_u201D_ = sprvor;
      this.spr_u2046_ = sprtgr;
   }

   private String spr_u254B__u253F_(String s1, String ext) {
      int a = 1;

      while(true) {
         String a__local1456_17 = (new StringBuilder()).insert(0, s1).append(a).append(ext).toString();
         if (this.getPresentation().spr_u2547__u2154_().spr_u2595__uFEFF__u2014_.spr_u2509_.get(a__local1456_17) == null) {
            return a__local1456_17;
         }

         ++a;
      }
   }

   private void spr_u252A__u253F_() {
      this.spr_u2020_.spr_u2031_ = new sprwvn();
      sprpjr a;
      this.spr_u2046_ = (sprtgr)(a = this.spr_u224B_.spr_u2026_.spr_u201D_.spr_u203C_).spr_u215C__u253E_(sprtgr.class, (sprbgr)null);
      this.spr_u201D_ = (sprvor)a.spr_u215C__u253E_(sprvor.class, (sprbgr)null);
      this.spr_uFE3C_.clear();
      if (this.spr_u233B_ == null) {
         this.spr_u203B_ = (sprbmr)a.spr_u215C__u253E_(sprbmr.class, (sprbgr)null);
         if (this.spr_u203B_ == null) {
            this.spr_u203B_ = new sprbmr();
            a.spr_u2013__u253D_(this.spr_u203B_);
         }

         this.spr_u233B_ = this.spr_u203B_.spr_u2031_;
      }

      if (this.spr_u232B_ == null) {
         this.spr_u2026_ = (sprmkr)a.spr_u215C__u253E_(sprmkr.class, (sprbgr)null);
         if (this.spr_u2026_ == null) {
            this.spr_u2026_ = new sprmkr();
            a.spr_u2013__u253D_(this.spr_u2026_);
         }

         this.spr_u232B_ = this.spr_u2026_.spr_u2031_;
      }

      Iterator a__local1491_16 = this.spr_u2046_.iterator();

      label66:
      while(true) {
         for(Iterator var10000 = a__local1491_16; var10000.hasNext(); var10000 = a__local1491_16) {
            sprair a__local1496_20 = (sprair)a__local1491_16.next();
            if (!this.spr_u2541__u253F_(a__local1496_20)) {
               switch (sprwhr.spr_u2026_[a__local1496_20.spr_u00A9_.ordinal()]) {
                  case 1:

                     this.spr_u2042_ = spr_u2022_.spr_u25A7__u253E_(a__local1496_20.spr_u201D_.spr_u2022_);
                     if (this.spr_u2042_ == null) {
                        this.spr_u2042_ = new sprnhr(a__local1496_20.spr_u201D_.spr_u2022_);
                     }

                     this.spr_u2042_.spr_u2031_ = a__local1496_20.spr_u201D_.spr_u224C_;
                     this.spr_u00A7_ = spr_u2019_.spr_u3004__u253E_(a__local1496_20.spr_u201D_.spr_uFE34_);
                     if (this.spr_u00A7_ == null) {
                        this.spr_u00A7_ = spr_u2019_.spr_u2534_(0);
                     }

                     this.spr_u00A7_.spr_u203C_ = a__local1496_20.spr_u201D_.spr_u203C_;
                     this.spr_u201C_ = spr_u00A9_.spr_u2026__u2540_(a__local1496_20.spr_u201D_.spr_uFE3B_);
                     if (this.spr_u201C_ == null) {
                        this.spr_u201C_ = spr_u00A9_.spr_u2534_(0);
                     }

                     this.spr_u201C_.spr_u2026_ = a__local1496_20.spr_u201D_.spr_u2018_;
                     this.spr_u00AE_ = new sprtrr((sprtrr)null, this);
                     this.spr_u00AE_.spr_u203B_ = a__local1496_20;
                     this.spr_u2542__u2541_(this.spr_u00AE_, a__local1496_20, this.spr_u201D_, 1);
                  default:
                     continue label66;
               }
            }
         }

         this.spr_u2020_.spr_u201D_ = this.spr_u00AE_;
         return;
      }
   }


    private static /* synthetic */ boolean spr_u2584__u253F_(sprenr ashape) {
        return ashape.getShapeType() == ShapeType.RECTANGLE || ashape.getShapeType() == ShapeType.ROUND_CORNER_RECTANGLE || ashape.getShapeType() == ShapeType.TWO_SAMESIDE_ROUND_CORNER_RECTANGLE || ashape.getShapeType() == ShapeType.MANUAL_OPERATION_FLOW || ashape.getShapeType() == ShapeType.HEXAGON;
    }

    private /* synthetic */ void spr_u2518__u253F_(GraphicFrame frame) throws Exception {
        sprwgr sprwgr2 = this;
        sprwgr2.spr_u2021_.spr_u251A__u253C_().setFrame(frame);
        sprwgr2.spr_u2021_.spr_u251A__u253C_().spr_u222F__u2540_().spr_u25A0__u2591_(0.0, 0.0, frame.getWidth(), frame.getHeight());
        sprwgr2.spr_u2021_.spr_u00A7__u253D_();
    }

    private /* synthetic */ boolean spr_u2541__u253F_(sprair pt) {
        Iterator iterator = this.spr_uFE3C_.iterator();
        while (iterator.hasNext()) {
            sprair a = (sprair)iterator.next();
            if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_(pt.spr_u2019_, a.spr_u2019_)) {
                return true;
            }
        }
        return false;
    }

    private void spr_u2155__u253E_(sprckr node, sprngr nodes) {
        Iterator iterator = node.getChildNodes().iterator();
        while (iterator.hasNext()) {
            sprckr child = (sprckr)iterator.next();
            sprovja.spr_u2122__u2446__uFEFF__u2014_(nodes.spr_u2031_, child);
            this.spr_u2155__u253E_(child, nodes);
        }
    }

   private void spr_u2542__u2541_(sprckr parentNode, sprair point, sprvor connections, int level) {
      sprovja.spr_u2122__u2446__uFEFF__u2014_(this.spr_uFE3C_, point);
      int index = 0;
      while (index < connections.spr_u2593__u00AC_()) {
         sprkkr connection = connections.spr_u25A6__u253F_(point.spr_u2019_, index, -1, sprvgr.spr_u201C_);
         if (connection != null) {
            sprair target = this.spr_u2581__u253F_(connection.spr_u2018_, sprjkr.spr_u2021_, this.spr_u2046_);
            if (target == null) {
               target = this.spr_u2543__u253F_(connection.spr_u2018_, sprclr.spr_u201C_, this.spr_u2046_);
            }
            sprtrr child = new sprtrr((sprtrr)parentNode, this);
            child.spr_u2122_ = connection.spr_u00A9_;
            child.spr_u203B_ = target;
            child.spr_u201D_.spr_u2031_ = this.spr_u2581__u253F_(connection.spr_u2020_, sprjkr.spr_u00AE_, this.spr_u2046_);
            child.spr_u00AE_.spr_u2031_ = this.spr_u2581__u253F_(connection.spr_u2019_, sprjkr.spr_u2019_, this.spr_u2046_);
            child.spr_u00AC_ = target.spr_u2018_;
            child.spr_u2020_ = level;
            if (target != null) {
               child.setTextFrame(target.spr_u203C_);
               child.setFillFormat(target.spr_u2026_);
               child.getFillFormat().spr_u2554__u253A_(this);
            }
            if (target.spr_u201C_ != null) {
               sprhfr[] extensions = target.spr_u201C_.spr_u2122__u253C_("ext", "http://schemas.openxmlformats.org/drawingml/2006/main");
               for (int i = 0; i < extensions.length; i++) {
                  sprhfr extension = extensions[i];
                  sprhfr nonVisualProperties = extension.spr_u2120__u253A_("cNvPr", "http://schemas.microsoft.com/office/drawing/2010/diagram");
                  if (nonVisualProperties != null) {
                     child.spr_u2022_ = new sprukz(nonVisualProperties);
                     if (child.spr_u2022_.spr_u2020_ != null) {
                        child.setClick(child.spr_u2022_.spr_u2020_);
                     }
                  }
               }
            }
            spresca.spr_u2527__u2158_(this.getNodes(), sprngr.class).spr_u233E__u253F_((ISmartArtNode)child);
            spresca.spr_u2527__u2158_(parentNode.getChildNodes(), sprngr.class).spr_u233E__u253F_((ISmartArtNode)child);
            if (this.getLayoutType() == SmartArtLayoutType.PICTURE_ORGANIZATION_CHART && target != null) {
               sprair pictureTarget = this.spr_u2444__u253F_(target.spr_u2019_, sprclr.spr_u203C_, sprzkaa.spr_u2156__u201C_("2g/|\u0010a#"), this.spr_u2046_);
               if (pictureTarget != null) {
                  sprtrr pictureChild = new sprtrr((sprtrr)parentNode, this);
                  pictureChild.spr_u2122_ = connection.spr_u00A9_;
                  pictureChild.spr_u203B_ = pictureTarget;
                  pictureChild.spr_u00AC_ = pictureTarget.spr_u2018_;
                  pictureChild.spr_u2020_ = level;
                  if (pictureChild.spr_u203B_ != null) {
                     pictureChild.setTextFrame(pictureChild.spr_u203B_.spr_u203C_);
                     pictureChild.setFillFormat(pictureChild.spr_u203B_.spr_u2026_);
                     pictureChild.getFillFormat().spr_u2554__u253A_(this);
                  }
                  spresca.spr_u2527__u2158_(child.getChildNodes(), sprngr.class).spr_u233E__u253F_((ISmartArtNode)pictureChild);
               }
            }
            this.spr_u2542__u2541_(child, target, connections, level + 1);
         }
         index++;
      }
   }
}
