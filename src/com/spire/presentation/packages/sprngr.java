package com.spire.presentation.packages;

import com.spire.presentation.DocumentEditException;
import com.spire.presentation.diagrams.ISmartArtNode;
import com.spire.presentation.diagrams.ISmartArtNodeCollection;
import com.spire.presentation.diagrams.SmartArtLayoutType;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;

public class sprngr implements ISmartArtNodeCollection {
   public sprckr spr_u201D_;
   public sprwvn spr_u2031_ = new sprwvn();

   public int spr_u233E__u253F_/* $VF was: spr⌾┿ */(ISmartArtNode ismartartnode) {
      spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ismartartnode, sprckr.class).spr_u2019_ = this.spr_u201D_;
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2031_, ismartartnode);
   }

   @Override
   public ISmartArtNode addNodeByPosition(int i) throws IllegalAccessException, InstantiationException, InvocationTargetException, sprecr, sprpvaa, DocumentEditException {
      sprckr sprckr = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u2521__u253F_/* $VF was: spr┡┿ */(i), sprckr.class);
      sprckr.setPosition(i);
      return sprckr;
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   public ISmartArtNode spr_u2521__u253F_/* $VF was: spr┡┿ */(int i) throws IllegalAccessException, InvocationTargetException, InstantiationException, sprpvaa, DocumentEditException, sprecr {
      sprckr sprckr = new sprtrr((sprtrr)this.spr_u201D_, this.spr_u201D_.spr_u00A9_);
      sprair a = new sprair(null);
      a.spr_u2019_ = "{" + sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */().toString().toUpperCase() + "}";
      a.spr_u00A9_ = sprclr.spr_u2020_;
      a.spr_u201D_.spr_u00B6_ = "";
      a.spr_u203B_ = (sprecz)this.spr_u201D_.spr_u00A9_.spr_u224B_.createElement("dgm", "spPr", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
      a.spr_u203B_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
      a.spr_u203C_ = new sprxbca(null);
      sprckr.spr_u203B_ = a;
      String s = new StringBuilder().insert(0, "{").append(sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */().toString().toUpperCase()).append("}").toString();
      a = new sprair(null);
      a.spr_u2019_ = new StringBuilder().insert(0, "{").append(sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */().toString().toUpperCase()).append("}").toString();
      a.spr_u00A9_ = sprclr.spr_u00B6_;
      a.spr_u00A7_ = s;
      a.spr_u203B_ = (sprecz)this.spr_u201D_.spr_u00A9_.spr_u224B_.createElement("dgm", "spPr", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
      a.spr_u203B_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
      sprckr.spr_u201D_.spr_u2031_ = a;
      a = new sprair(null);
      a.spr_u2019_ = new StringBuilder().insert(0, "{").append(sprlzia.spr_u25A8__u2326__uFEFF__u2014_/* $VF was: spr▨⌦﻿— */().toString().toUpperCase()).append("}").toString();
      a.spr_u00A9_ = sprclr.spr_u201D_;
      a.spr_u00A7_ = s;
      a.spr_u203B_ = (sprecz)this.spr_u201D_.spr_u00A9_.spr_u224B_.createElement("dgm", "spPr", "http://schemas.openxmlformats.org/drawingml/2006/diagram");
      a.spr_u203B_.spr_u2157__u253B_/* $VF was: spr⅗┻ */();
      sprckr.spr_u00AE_.spr_u2031_ = a;
      sprckr.spr_u2020_ = this.spr_u201D_.spr_u2020_ + 1;
      sprckr sprckrx;
      if (i >= 0 && i < spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u201D_.getChildNodes(), sprngr.class).spr_u2031_.size()) {
         spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u201D_.getChildNodes(), sprngr.class).spr_u2031_.spr_u2328__u00A9_/* $VF was: spr⌨© */(i, sprckr);
         sprckrx = sprckr;
         sprckr.spr_u2122_ = i;
      } else {
         sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u201D_.getChildNodes(), sprngr.class).spr_u2031_, sprckr);
         sprckr.spr_u2122_ = this.spr_u201D_.getChildNodes().getCount();
         sprckrx = sprckr;
      }

      sprckrx.spr_u2122_ = this.spr_u201D_.getChildNodes().getCount();
      this.spr_u201D_.spr_u00A9_.spr_u2021__u2540_/* $VF was: spr‡╀ */();
      sprair ax = sprckr.spr_u203B_;
      sprair axx;
      if (this.spr_u201D_.spr_u00A9_.getLayoutType() == SmartArtLayoutType.PICTURE_ORGANIZATION_CHART
         && ax != null
         && (axx = this.spr_u201D_.spr_u00A9_.spr_u2444__u253F_/* $VF was: spr⑄┿ */(ax.spr_u2019_, sprclr.spr_u203C_, sprnqo.spr_u2156__u201C_/* $VF was: spr⅖“ */("}?`$_9l"), this.spr_u201D_.spr_u00A9_.spr_u2046_)) != null) {
         sprtrr axxx = new sprtrr((sprtrr)sprckr.spr_u2019_, this.spr_u201D_.spr_u00A9_);
         axxx.spr_u00AC_ = (axxx.spr_u203B_ = axx).spr_u2018_;
         axxx.spr_u2020_ = sprckr.spr_u2020_;
         if (axxx.spr_u203B_ != null) {
            axxx.setTextFrame(axxx.spr_u203B_.spr_u203C_);
            axxx.setFillFormat(axxx.spr_u203B_.spr_u2026_);
            axxx.getFillFormat().spr_u2554__u253A_/* $VF was: spr╔┺ */(this.spr_u201D_.spr_u00A9_);
         }

         spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprckr.getChildNodes(), sprngr.class).spr_u233E__u253F_/* $VF was: spr⌾┿ */(axxx);
      }

      return sprckr;
   }

   @Override
   public ISmartArtNode addNode() throws IllegalAccessException, InvocationTargetException, InstantiationException, sprpvaa, DocumentEditException, sprecr {
      return this.spr_u2521__u253F_/* $VF was: spr┡┿ */(-1);
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2031_.iterator();
   }

   public void spr_u224B__u253F_/* $VF was: spr≋┿ */(ISmartArtNode ismartartnode) {
      this.spr_u2031_.remove(ismartartnode);
   }

   @Override
   public void removeNode(ISmartArtNode ismartartnode) throws IllegalAccessException, sprpvaa, DocumentEditException, InstantiationException, InvocationTargetException, sprecr {
      sprckr sprckr = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ismartartnode, sprckr.class);
      sprckr sprckrx = null;
      if (sprckr.getChildNodes().getCount() > 0) {
         sprckrx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprckr.getChildNodes().get(0), sprckr.class);
         sprckrx.spr_u2019_ = sprckr.spr_u2019_;
         sprckrx.spr_u2122_ = sprckr.spr_u2122_;
         sprckrx.spr_u2020_ = sprckr.spr_u2020_;
      }

      sprngr a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprckr.spr_u2019_.getChildNodes(), sprngr.class);
      int ax = a.spr_u2031_.indexOf(sprckr);
      a.spr_u2031_.remove(sprckr);
      sprckr sprckrxx;
      if (sprckrx != null) {
         a.spr_u2031_.add(ax, sprckrx);
         int j = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprckr.getChildNodes(), sprngr.class).spr_u2031_.indexOf(sprckrx);
         spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprckr.getChildNodes(), sprngr.class).spr_u2031_.remove(j);
         sprckrxx = sprckrx;
      } else {
         Iterator iterator = sprckr.spr_u2019_.getChildNodes().iterator();

         while (iterator.hasNext()) {
            sprckr axx;
            if ((axx = (sprckr)iterator.next()).getPosition() > sprckr.getPosition()) {
               axx.spr_u2122_--;
            }
         }

         sprckrxx = sprckrx;
      }

      if (sprckrxx != null) {
         Iterator iterator1 = sprckr.getChildNodes().iterator();

         while (iterator1.hasNext()) {
            sprckr sprckrxxx;
            if ((sprckrxxx = (sprckr)iterator1.next()) != sprckrx) {
               sprckrxxx.spr_u2122_ = sprckrxxx.setPosition(sprckrxxx.getPosition() - 1);
               spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprckrx.getChildNodes(), sprngr.class).spr_u233E__u253F_/* $VF was: spr⌾┿ */(sprckrxxx);
               sprckrxxx.spr_u2019_ = sprckrx;
            }
         }
      }

      this.spr_u201D_.spr_u00A9_.spr_u2021__u2540_/* $VF was: spr‡╀ */();
   }

   @Override
   public int getCount() {
      return this.spr_u2031_.size();
   }

   @Override
   public boolean removeNodeByPosition(int i) throws IllegalAccessException, sprpvaa, DocumentEditException, InstantiationException, InvocationTargetException, sprecr {
      sprckr a;
      if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.getNodeByPosition(i), sprckr.class)) != null) {
         a.spr_u2042__u2540_/* $VF was: spr⁂╀ */();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public ISmartArtNode get(int i) {
      return (sprckr)this.spr_u2031_.get(i);
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public sprngr(sprckr sprckr) {
      this.spr_u201D_ = sprckr;
   }

   @Override
   public void copyTo(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */((ArrayList)sprwvn.spr_u233C__u2510_/* $VF was: spr⌼┐ */(this.spr_u2031_), aobject, i);
   }

   @Override
   public void removeNode(int i) throws sprftaa, InvocationTargetException, DocumentEditException, sprecr, InstantiationException, IllegalAccessException {
      if (i >= 0 && i <= this.spr_u2031_.size() - 1) {
         sprckr sprckr = (sprckr)this.spr_u2031_.get(i);
         this.removeNode(sprckr);
      } else {
         throw new sprftaa(sprlfo.spr_u2156__u201C_/* $VF was: spr⅖“ */("<|1w-2:g!2:tu`4|2w{"));
      }
   }

   @Override
   public ISmartArtNode getNodeByPosition(int i) {
      Iterator iterator = this.iterator();

      while (iterator.hasNext()) {
         sprckr a;
         if ((a = (sprckr)iterator.next()).getPosition() == i) {
            return a;
         }
      }

      return null;
   }
}
