package com.spire.presentation.packages;

import com.spire.presentation.ClickHyperlink;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.GroupShape;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PortionEx;
import com.spire.presentation.ShapeCollection;
import com.spire.presentation.ShapeNode;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.diagrams.ISmartArtNode;
import com.spire.presentation.diagrams.ISmartArtNodeCollection;
import com.spire.presentation.diagrams.SmartArtLayoutType;
import com.spire.presentation.drawing.FillFormat;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class sprckr extends ShapeNode implements ISmartArtNode {
   private sprngr spr_uFEFF__u2014_;
   public TextLineFormat spr_u00AC_;
   public sprwvn spr_uFE3B_;
   public sprair spr_u203B_;
   public sprxbca spr_u00A7_;
   public ShapeCollection spr_u2046_;
   public int spr_u2122_ ;
   private FillFormat spr_u2021_;
   public sprukz spr_u2022_;
   public sprrqr spr_u00AE_;
   public sprwgr spr_u00A9_;
   public sprckr spr_u2019_;
   public spruxq spr_u00B6_;
   private boolean spr_u201C_;
   public sprwvn spr_u2018_;
   public int spr_u2020_;
   public sprwvn spr_u203C_;
   public sprrqr spr_u201D_;
   private sprair spr_u2031_;

   @Override
   public String spr_u2242__u253F_/* $VF was: spr≂┿ */() {
      ITextFrameProperties a;
      return (a = this.getTextFrame()) != null ? ((sprxbca)a).spr_u2242__u253F_/* $VF was: spr≂┿ */() : "";
   }

   @Override
   public void setNodeX(int i) {
      this.spr_u2328__u253F_/* $VF was: spr⌨┿ */().spr_u201D_.spr_uFEFF__u2014_ = i;
   }

   @Override
   public int getNodeHeight() {
      return this.spr_u2328__u253F_/* $VF was: spr⌨┿ */().spr_u201D_.spr_u2026_;
   }

   @Override
   public int setPosition(int i) {
      int j = this.spr_u2122_;
      int a = i;
      if (this.spr_u2019_.getChildNodes().getCount() - 1 < i) {
         a = this.spr_u2019_.getChildNodes().getCount() - 1;
      }

      Iterator iterator = this.spr_u2019_.getChildNodes().iterator();

      while (iterator.hasNext()) {
         sprckr ax;
         if ((ax = (sprckr)iterator.next()).getPosition() >= a && ax.getPosition() < j) {
            ax.spr_u2122_++;
         }
      }

      this.spr_u2122_ = a;
      return j;
   }

   @Override
   public ClickHyperlink getClick() {
      return this.spr_uFE34_;
   }

   @Override
   public void setClick(ClickHyperlink clickhyperlink) {
      this.spr_uFE34_ = clickhyperlink;
      sprhfr a = this.spr_u203B_.spr_u201C_;
      if (this.spr_u203B_.spr_u201C_ == null) {
         a = new sprhfr("dgm", "extLst", "http://schemas.openxmlformats.org/drawingml/2006/diagram", this.spr_u203B_.spr_u203B_.spr_u25D0__u253A_/* $VF was: spr◐┺ */());
      }

      sprhfr ax = new sprhfr("a", "ext", "http://schemas.openxmlformats.org/drawingml/2006/main", a.spr_u25D0__u253A_/* $VF was: spr◐┺ */());
      ax.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("uri", "{E40237B7-FDA0-4F09-8148-C483321AD2D9}");
      String s = "http://schemas.microsoft.com/office/drawing/2010/diagram";
      sprhfr axx = new sprhfr(sprrxj.spr_u2156__u201C_/* $VF was: spr⅖“ */("qVx\u0000!"), "cNvPr", s, ax.spr_u25D0__u253A_/* $VF was: spr◐┺ */());
      axx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("id", "0");
      axx.spr_uFE3C__u253B_/* $VF was: spr︼┻ */("name", "");
      sprhfr sprhfrxxx = null;

      sprckr sprckr;
      label21: {
         try {
            sprhfrxxx = axx.spr_u25A1__u253B_/* $VF was: spr□┻ */("hlinkClick", "http://schemas.openxmlformats.org/drawingml/2006/main");
         } catch (IllegalAccessException illegalaccessexception) {
            sprckr = this;
            illegalaccessexception.printStackTrace();
            break label21;
         } catch (InvocationTargetException invocationtargetexception) {
            sprckr = this;
            invocationtargetexception.printStackTrace();
            break label21;
         } catch (InstantiationException instantiationexception) {
            sprckr = this;
            instantiationexception.printStackTrace();
            break label21;
         }

         sprckr = this;
      }

      sprckr.spr_uFE34_.spr_u203B__u253A_/* $VF was: spr※┺ */(sprhfrxxx);
      ax.spr_u2554__u253B_/* $VF was: spr╔┻ */(axx);
      a.spr_u2554__u253B_/* $VF was: spr╔┻ */(ax);
      this.spr_u203B_.spr_u201C_ = a;
   }

   @Override
   public void spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz sprdtz, spraeca spraeca) throws Exception {
      sprqor sprqor = this.spr_u00AC__u00AE_/* $VF was: spr¬® */();

      int a;
      for (int j = a = 0; j < sprqor.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); j = a) {
         spremr spremr = sprqor.spr_u2534_/* $VF was: spr┴ */(a);
         a++;
         spremr.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
      }

      this.spr_uFEFF__u2014__u2540_/* $VF was: spr﻿—╀ */(sprdtz, spraeca);
   }

   @Override
   public void setNodeHeight(int i) {
      this.spr_u2328__u253F_/* $VF was: spr⌨┿ */().spr_u201D_.spr_u2026_ = i;
   }

   @Override
   public int getNodeX() {
      return this.spr_u2328__u253F_/* $VF was: spr⌨┿ */().spr_u201D_.spr_uFEFF__u2014_;
   }

   @Override
   public boolean isAssistant() {
      return this.spr_u203B_.spr_u00A9_ == sprclr.spr_u201C_;
   }

   public void spr_u2578__u253F_/* $VF was: spr╸┿ */(sprwvn sprwvn) {
      if (sprwvn != null) {
         Iterator a;
         Iterator iterator1 = a = this.getChildNodes().iterator();

         while (iterator1.hasNext()) {
            sprckr ax = (sprckr)a.next();
            iterator1 = a;
            sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, ax);
         }

         iterator1 = a = this.getChildNodes().iterator();

         while (iterator1.hasNext()) {
            sprckr sprckr = (sprckr)a.next();
            iterator1 = a;
            sprckr.spr_u2578__u253F_/* $VF was: spr╸┿ */(sprwvn);
         }
      }
   }

   public void spr_u215A__u253E_/* $VF was: spr⅚┾ */(float f) {
      Iterator iterator = this.getTextFrame().getParagraphs().iterator();

      Iterator a;
      while (iterator.hasNext()) {
         for (Iterator iterator2 = a = ((ParagraphEx)iterator.next()).getTextRanges().iterator(); iterator2.hasNext(); iterator2 = a) {
            ((PortionEx)a.next()).getFormat().setFontHeight(f);
         }
      }
   }

   @Override
   public void setFillFormat(FillFormat fillformat) {
      this.spr_u2021_ = this.spr_u203B_.spr_u2026_ = fillformat;
   }

   public void spr_uFEFF__u2014__u2540_/* $VF was: spr﻿—╀ */(sprdtz sprdtz, spraeca spraeca) {
   }

   @Override
   public com.spire.presentation.ITextFrameProperties getTextFrame() {
      com.spire.presentation.packages.sprair recoveredValue0 = ((com.spire.presentation.packages.sprckr)(this)).spr_u203B_;
      com.spire.presentation.packages.sprxbca recoveredValue1 = ((com.spire.presentation.packages.sprair)(recoveredValue0)).spr_u203C_;
      ((com.spire.presentation.packages.sprxbca)(recoveredValue1)).spr_u06E9_ = this;
      com.spire.presentation.packages.sprair recoveredValue2 = ((com.spire.presentation.packages.sprckr)(this)).spr_u203B_;
      com.spire.presentation.packages.sprxbca recoveredValue3 = ((com.spire.presentation.packages.sprair)(recoveredValue2)).spr_u203C_;
      return (com.spire.presentation.ITextFrameProperties)(recoveredValue3);
   }

   public sprqor spr_u00AC__u00AE_/* $VF was: spr¬® */() {
      sprwvn sprwvn = new sprwvn();
      Iterator a;
      Iterator iterator1 = a = this.spr_uFE3B_.iterator();

      while (iterator1.hasNext()) {
         spremr ax = (spremr)a.next();
         iterator1 = a;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, ax);
      }

      iterator1 = a = this.spr_u201D_.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         spremr spremrx = (spremr)a.next();
         iterator1 = a;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, spremrx);
      }

      iterator1 = a = this.spr_u00AE_.spr_u201D_.iterator();

      while (iterator1.hasNext()) {
         spremr spremr = (spremr)a.next();
         iterator1 = a;
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, spremr);
      }

      return new sprqor(sprwvn);
   }

   @Override
   public int getPosition() {
      return this.spr_u2122_;
   }

   @Override
   public void setTextFrame(ITextFrameProperties itextframeproperties) {
      this.spr_u203B_.spr_u203C_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(itextframeproperties, sprxbca.class);
   }

   @Override
   public int getNodeWidth() {
      return this.spr_u2328__u253F_/* $VF was: spr⌨┿ */().spr_u201D_.spr_u201C_;
   }

   @Override
   public FillFormat getFillFormat() {
      if (this.spr_u2021_ == null) {
         this.spr_u2021_ = this.spr_u203B_.spr_u2026_ = new FillFormat(this);
      }

      return this.spr_u2021_;
   }

   public sprair spr_u203B__u253F_/* $VF was: spr※┿ */(sprjkr sprjkr) {
      if (sprjkr == sprjkr.spr_u2018_) {
         return this.spr_u203B_;
      } else if (this.spr_u00A9_.spr_u2507__u253F_/* $VF was: spr┇┿ */(this.spr_u203B_.spr_u00A9_, sprjkr)) {
         return this.spr_u203B_;
      } else if (this.spr_u00AE_.spr_u2031_ == null) {
         return null;
      } else if (this.spr_u00A9_.spr_u2507__u253F_/* $VF was: spr┇┿ */(this.spr_u00AE_.spr_u2031_.spr_u00A9_, sprjkr)) {
         return this.spr_u00AE_.spr_u2031_;
      } else {
         return this.spr_u00A9_.spr_u2507__u253F_/* $VF was: spr┇┿ */(this.spr_u201D_.spr_u2031_.spr_u00A9_, sprjkr) ? this.spr_u201D_.spr_u2031_ : null;
      }
   }

   @Override
   public boolean getCustomText() {
      return this.spr_u201C_;
   }

   public boolean spr_u2042__u2540_/* $VF was: spr⁂╀ */() throws IllegalAccessException, InvocationTargetException, DocumentEditException, InstantiationException, sprpvaa, sprecr {
      if (this.spr_u2019_ != null) {
         this.spr_u2019_.getChildNodes().removeNode(this);
         return true;
      } else {
         return false;
      }
   }

   @Override
   public ISmartArtNodeCollection getChildNodes() {
      return this.spr_uFEFF__u2014_;
   }

   @Override
   public void isAssistant(boolean i) {
      if (this.spr_u00A9_.getLayoutType() != SmartArtLayoutType.ORGANIZATION_CHART) {
         new Exception(spradi.spr_u2156__u201C_/* $VF was: spr⅖“ */("T$f>f#t9aw{8q2fwv6{paww25\"f2qwb>a?5#}>fwy6l8`#5#l'p"));
      }

      if (i) {
         this.spr_u203B_.spr_u00A9_ = sprclr.spr_u201C_;
      } else {
         this.spr_u203B_.spr_u00A9_ = sprclr.spr_u2020_;
      }
   }

   

   

   @Override
   public TextLineFormat getLinkLine() {
      if (this.spr_u201D_.spr_u2031_.spr_u2018_ != null) {
         return this.spr_u201D_.spr_u2031_.spr_u2018_;
      }

      if (this.spr_u00AE_.spr_u2031_.spr_u2018_ != null) {
         return this.spr_u00AE_.spr_u2031_.spr_u2018_;
      }

      this.spr_u00AE_.spr_u2031_.spr_u2018_ = new TextLineFormat(null);
      this.spr_u201D_.spr_u2031_.spr_u2018_ = this.spr_u00AE_.spr_u2031_.spr_u2018_;
      return this.spr_u201D_.spr_u2031_.spr_u2018_;
   }

   @Override
   public void setCustomText(boolean i) {
      this.spr_u201C_ = this.spr_u203B_.spr_u201D_.spr_u232D_ = (boolean)i;
   }

   @Override
   public void setNodeWidth(int i) {
      this.spr_u2328__u253F_/* $VF was: spr⌨┿ */().spr_u201D_.spr_u201C_ = i;
   }

   public boolean spr_u21C7__u2540_/* $VF was: spr⇇╀ */(sprlir sprlir) {
      Iterator iterator = this.spr_u203C_.iterator();

      while (iterator.hasNext()) {
         sprlir sprlirx;
         if ((sprlirx = (sprlir)iterator.next()).spr_u2019_ == sprlir.spr_u2019_
            && sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(sprlirx.spr_u2031_, sprlir.spr_u2031_)
            && sprlirx.spr_u2046_ == sprlir.spr_u2046_
            && sprlirx.spr_u201D_ == sprlir.spr_u201D_) {
            return true;
         }
      }

      return false;
   }

   @Override
   public int getLevel() {
      return this.spr_u2020_ - 1;
   }

   public sprair spr_u2328__u253F_/* $VF was: spr⌨┿ */() {
      int a;
      for (int l = a = 0; l < this.spr_u00A9_.spr_u201D_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); l = ++a) {
         if (this.spr_u203B_ != null && this.spr_u203B_.spr_u2019_ != null && this.spr_u203B_.spr_u2019_.equals(this.spr_u00A9_.spr_u201D_.spr_u2534_/* $VF was: spr┴ */(a).spr_u2026_)) {
            String s = this.spr_u00A9_.spr_u201D_.spr_u2534_/* $VF was: spr┴ */(a).spr_u2018_;

            int ax;
            for (int k = ax = 0; k < this.spr_u00A9_.spr_u2046_.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = ++ax) {
               if (s.equals(this.spr_u00A9_.spr_u2046_.spr_u2534_/* $VF was: spr┴ */(ax).spr_u2019_)) {
                  this.spr_u2031_ = this.spr_u00A9_.spr_u2046_.spr_u2534_/* $VF was: spr┴ */(ax);
               }
            }
         }
      }

      return this.spr_u2031_;
   }

   @Override
   public void setNodeY(int i) {
      this.spr_u2328__u253F_/* $VF was: spr⌨┿ */().spr_u201D_.spr_u00AC_ = i;
   }

   @Override
   public int getNodeY() {
      return this.spr_u2328__u253F_/* $VF was: spr⌨┿ */().spr_u201D_.spr_u00AC_;
   }

   @Override
   public TextLineFormat getLine() {
      if (this.spr_u00AC_ == null) {
         this.spr_u00AC_ = this.spr_u203B_.spr_u2018_ = new TextLineFormat(null);
      }

      return this.spr_u00AC_;
   }

   public void spr_u21C6__u2540_(com.spire.presentation.packages.sprtmr arg0, java.lang.String arg1, com.spire.presentation.packages.sprjkr arg2, com.spire.presentation.packages.sprrjr arg3) {
      com.spire.presentation.packages.sprlir recoveredValue0 = this.spr_u2520__u253F_((com.spire.presentation.packages.sprtmr)(arg0), (java.lang.String)(arg1), (com.spire.presentation.packages.sprjkr)(arg2), (com.spire.presentation.packages.sprrjr)(arg3));
      com.spire.presentation.packages.sprlir recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         boolean recoveredValue2 = ((com.spire.presentation.packages.sprckr)(this)).spr_u21C7__u2540_((com.spire.presentation.packages.sprlir)(recoveredValue1));
         if ((recoveredValue2 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprwgr recoveredValue3 = this.spr_u00A9_;
            ((com.spire.presentation.packages.sprlir)(recoveredValue1)).spr_u2159__u253B_((com.spire.presentation.packages.sprckr)(this), (com.spire.presentation.packages.sprwgr)(recoveredValue3));
            return;
         } else {
            return;
         }
      } else {
         return;
      }
   }

   public float spr_u25A1__u253F_/* $VF was: spr□┿ */() {
      float f = -Float.MAX_VALUE;
      Iterator iterator = this.getTextFrame().getParagraphs().iterator();

      Iterator a;
      while (iterator.hasNext()) {
         for (Iterator iterator2 = a = ((ParagraphEx)iterator.next()).getTextRanges().iterator(); iterator2.hasNext(); iterator2 = a) {
            PortionEx portionex = (PortionEx)a.next();
            f = Math.max(f, portionex.getFormat().getFontHeight());
         }
      }

      return f;
   }

   public sprwvn spr_u251A__u253F_/* $VF was: spr┚┿ */(int i) {
      if (this.spr_u2019_ == null) {
         return null;
      }

      sprwvn sprwvn = new sprwvn();
      int j = 0;
      int a;
      int j1 = a = 0;

      while (true) {
         if (j1 >= this.spr_u2019_.getChildNodes().getCount()) {
            j1 = i;
            break;
         }

         if (this == this.spr_u2019_.getChildNodes().get(a)) {
            j = a;
            j1 = i;
            break;
         }

         j1 = ++a;
      }

      switch (j1) {
         case -1:

            for (int i1 = a = j - 1; i1 >= 0; i1 = a) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, this.spr_u2019_.getChildNodes().get(a--));
            }
            break;
         case 0:
            for (Object __recoveredObject465 : this.spr_u2019_.getChildNodes()) { sprckr sprckr = (sprckr)__recoveredObject465;
               if (this != sprckr) {
                  sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, sprckr);
               }
            }
            break;
         case 1:
            for (int l = a = j + 1; l < this.spr_u2019_.getChildNodes().getCount(); l = a) {
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(sprwvn, this.spr_u2019_.getChildNodes().get(a++));
            }
      }

      return sprwvn;
   }

   private com.spire.presentation.packages.sprlir spr_u2520__u253F_(com.spire.presentation.packages.sprtmr arg0, java.lang.String arg1, com.spire.presentation.packages.sprjkr arg2, com.spire.presentation.packages.sprrjr arg3) {
      com.spire.presentation.packages.spruxq recoveredValue0 = ((com.spire.presentation.packages.sprckr)(this)).spr_u00B6_;
      java.util.Iterator recoveredValue1 = ((java.lang.Iterable)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      looprecoveredValue3: while (true) {
         boolean recoveredValue4 = ((java.util.Iterator)(recoveredValue2)).hasNext();
         if ((recoveredValue4 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.sprlir)(null);
         } else {
            java.lang.Object recoveredValue5 = ((java.util.Iterator)(recoveredValue2)).next();
            com.spire.presentation.packages.sprlir recoveredValue6 = (com.spire.presentation.packages.sprlir)(recoveredValue5);
            com.spire.presentation.packages.sprlir recoveredValue7 = recoveredValue6;
            com.spire.presentation.packages.sprtmr recoveredValue8 = ((com.spire.presentation.packages.sprlir)(recoveredValue7)).spr_u2019_;
            if (((java.lang.Object)(arg0)) != ((java.lang.Object)(recoveredValue8))) {
               continue looprecoveredValue3;
            } else {
               java.lang.String recoveredValue9 = ((com.spire.presentation.packages.sprlir)(recoveredValue7)).spr_u2031_;
               boolean recoveredValue10 = com.spire.presentation.packages.sprraia.spr_u25A5__u21C6__uFEFF__u2014_((java.lang.String)(arg1), (java.lang.String)(recoveredValue9));
               if ((recoveredValue10 ? 1 : 0) == 0) {
                  continue looprecoveredValue3;
               } else {
                  com.spire.presentation.packages.sprjkr recoveredValue11 = ((com.spire.presentation.packages.sprlir)(recoveredValue7)).spr_u2046_;
                  if (((java.lang.Object)(arg2)) != ((java.lang.Object)(recoveredValue11))) {
                     continue looprecoveredValue3;
                  } else {
                     com.spire.presentation.packages.sprrjr recoveredValue12 = ((com.spire.presentation.packages.sprlir)(recoveredValue7)).spr_u201D_;
                     if (((java.lang.Object)(arg3)) != ((java.lang.Object)(recoveredValue12))) {
                        continue looprecoveredValue3;
                     } else {
                        return (com.spire.presentation.packages.sprlir)(recoveredValue7);
                     }
                  }
               }
            }
         }
      }
   }


   public sprckr(com.spire.presentation.packages.sprckr arg0, com.spire.presentation.packages.sprwgr arg1) {
      super();
      this.spr_u2122_ = 0;
      com.spire.presentation.packages.sprxbca recoveredValue1 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)(null));
      this.spr_u00A7_ = recoveredValue1;
      com.spire.presentation.packages.sprwvn recoveredValue3 = new com.spire.presentation.packages.sprwvn();
      this.spr_uFE3B_ = recoveredValue3;
      com.spire.presentation.ShapeCollection recoveredValue5 = new com.spire.presentation.ShapeCollection();
      this.spr_u2046_ = recoveredValue5;
      com.spire.presentation.packages.spruxq recoveredValue7 = new com.spire.presentation.packages.spruxq();
      this.spr_u00B6_ = recoveredValue7;
      com.spire.presentation.packages.sprwvn recoveredValue9 = new com.spire.presentation.packages.sprwvn();
      this.spr_u2018_ = recoveredValue9;
      com.spire.presentation.packages.sprwvn recoveredValue11 = new com.spire.presentation.packages.sprwvn();
      this.spr_u203C_ = recoveredValue11;
      this.spr_u2031_ = null;
      this.spr_u00A9_ = arg1;
      this.spr_u2019_ = arg0;
      com.spire.presentation.packages.sprrqr recoveredValue13 = new com.spire.presentation.packages.sprrqr((com.spire.presentation.packages.sprckr)(this));
      this.spr_u201D_ = recoveredValue13;
      com.spire.presentation.packages.sprrqr recoveredValue15 = new com.spire.presentation.packages.sprrqr((com.spire.presentation.packages.sprckr)(this));
      this.spr_u00AE_ = recoveredValue15;
      com.spire.presentation.packages.sprxjr recoveredValue18 = new com.spire.presentation.packages.sprxjr((com.spire.presentation.packages.sprtrr)(((com.spire.presentation.packages.sprtrr)((java.lang.Object)(this)))));
      this.spr_uFEFF__u2014_ = recoveredValue18;
      com.spire.presentation.ShapeCollection recoveredValue19 = ((com.spire.presentation.packages.sprckr)(this)).spr_u2046_;
      com.spire.presentation.GroupShape recoveredValue23 = new com.spire.presentation.GroupShape((com.spire.presentation.ActiveSlide)((((com.spire.presentation.Shape)((((com.spire.presentation.packages.sprckr)(this)).spr_u00A9_))).spr_u203B_)));
      ((com.spire.presentation.collections.ShapeList)(recoveredValue19)).spr_u2023_ = recoveredValue23;
      return;
   }

   public sprckr() {
      super();
      this.spr_u2122_ = 0;
      com.spire.presentation.packages.sprxbca recoveredValue1 = new com.spire.presentation.packages.sprxbca((com.spire.presentation.ISlideComponent)(null));
      this.spr_u00A7_ = recoveredValue1;
      com.spire.presentation.packages.sprwvn recoveredValue3 = new com.spire.presentation.packages.sprwvn();
      this.spr_uFE3B_ = recoveredValue3;
      com.spire.presentation.ShapeCollection recoveredValue5 = new com.spire.presentation.ShapeCollection();
      this.spr_u2046_ = recoveredValue5;
      com.spire.presentation.packages.spruxq recoveredValue7 = new com.spire.presentation.packages.spruxq();
      this.spr_u00B6_ = recoveredValue7;
      com.spire.presentation.packages.sprwvn recoveredValue9 = new com.spire.presentation.packages.sprwvn();
      this.spr_u2018_ = recoveredValue9;
      com.spire.presentation.packages.sprwvn recoveredValue11 = new com.spire.presentation.packages.sprwvn();
      this.spr_u203C_ = recoveredValue11;
      this.spr_u2031_ = null;
      return;
   }
}
