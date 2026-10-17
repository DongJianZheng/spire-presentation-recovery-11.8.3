package com.spire.presentation.drawing;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.PictureShape;
import com.spire.presentation.Presentation;
import com.spire.presentation.collections.ImageTransformEffectCollection;
import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprasaa;
import com.spire.presentation.packages.sprauaa;
import com.spire.presentation.packages.sprbraa;
import com.spire.presentation.packages.sprbyaa;
import com.spire.presentation.packages.sprdoaa;
import com.spire.presentation.packages.spreiia;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfxaa;
import com.spire.presentation.packages.sprgmja;
import com.spire.presentation.packages.sprgsaa;
import com.spire.presentation.packages.sprgxaa;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprhzaa;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprkvaa;
import com.spire.presentation.packages.sprnpaa;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sproq;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprqsaa;
import com.spire.presentation.packages.sprtca;
import com.spire.presentation.packages.sprvfia;
import com.spire.presentation.packages.sprvkja;
import com.spire.presentation.packages.sprwtaa;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxuaa;
import com.spire.presentation.packages.sprywaa;
import com.spire.presentation.packages.sprzsaa;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class ImageTransformEx implements sproq, ISlideComponent {
   public sprwvn spr_u2020_ = new sprwvn();
   private static spralq spr_u2026_ = new spralq();
   private static sprvfia[] spr_u203C_;
   private PictureShape spr_u201D_;
   private static spralq spr_u2031_ = new spralq();

   public ImageTransformEx(PictureShape pictureshape) {
      this.spr_u201D_ = pictureshape;
   }

   public void removeAt(int i) {
      this.spr_u2020_.remove(i);
   }

   public sprgmja spr_u258E__u3004_/* $VF was: spr▎〄 */(ActiveSlide activeslide, sprodr sprodr, sprvkja sprvkja) {
      return this.spr_u00AE__u3020_/* $VF was: spr®〠 */(activeslide, sprodr, sprvkja, false);
   }

   @Override
   public Presentation getPresentation() {
      return null;
   }

   public ImageTransformOperationEx get(int i) {
      return (ImageTransformOperationEx)this.spr_u2020_.get(i);
   }

   public int getCount() {
      return this.spr_u2020_.size();
   }

   @Override
   public sprtca iterator() {
      return this.spr_u2020_.iterator();
   }

   @Override
   public ActiveSlide getSlide() {
      return this.spr_u201D_.getSlide();
   }

   public void spr_u2504__u2538_/* $VF was: spr┄┸ */(sprhfr sprhfr) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      Object[] aobject1 = new Object[1];
      boolean flag = true;
      Object[] aobject = aobject1;
      Iterator a;
      Iterator iterator1 = a = sprhfr.iterator();

      while (iterator1.hasNext()) {
         sprhfr ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)a.next(), sprhfr.class)) == null) {
            iterator1 = a;
         } else {
            spreiia axx;
            if ((axx = (spreiia)spr_u2031_.get(ax.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) == null) {
               iterator1 = a;
            } else {
               aobject[0] = ax;
               this.add((ImageTransformOperationEx)axx.spr_u222F__u2242__uFEFF__u2014_/* $VF was: spr∯≂﻿— */(aobject));
               iterator1 = a;
            }
         }
      }
   }

   private static void spr_u322F__u20E0__u2109_(sprvfia type, String elementName) {
      spr_u2031_.put(type, elementName);
   }

   static {
      sprvfia[] asprvfia = new sprvfia[1];
      boolean flag = true;
      asprvfia[0] = spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprhfr.class);
      spr_u203C_ = asprvfia;
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprywaa.class), "alphaBiLevel");
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprwtaa.class), "alphaCeiling");
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprasaa.class), "alphaFloor");
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprhzaa.class), "alphaInv");
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprxuaa.class), "alphaMod");
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprdoaa.class), "alphaModFix");
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprgxaa.class), "alphaRepl");
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprgsaa.class), "biLevel");
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(BlendEffect.class), "blur");
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprfxaa.class), "clrChange");
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprqsaa.class), "clrRepl");
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprkvaa.class), "duotone");
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(FillOverlayEffect.class), "fillOverlay");
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprauaa.class), "grayscl");
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprnpaa.class), "hsl");
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprbyaa.class), "lum");
      spr_u322F__u20E0__u2109_/* $VF was: spr㈯⃠℉ */(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(sprbraa.class), "tint");
   }

   public void clear() {
      this.spr_u2020_.clear();
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String s = "http://schemas.openxmlformats.org/drawingml/2006/main";

      Iterator a;
      for (Iterator iterator1 = a = this.iterator(); iterator1.hasNext(); iterator1 = a) {
         ImageTransformOperationEx ax = (ImageTransformOperationEx)a.next();
         ax.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */((String)spr_u2026_.get(spresca.spr_u258F__u2157_/* $VF was: spr▏⅗ */(ax.getClass())), s));
      }
   }

   public sprgmja spr_u00AE__u3020_/* $VF was: spr®〠 */(ActiveSlide activeslide, sprodr sprodr, sprvkja sprvkja, boolean i) {
      if (this.getCount() > 0 || i) {
         sprzsaa sprzsaa = null;

         sprvkja sprvkjax;
         label27: {
            try {
               sprzsaa = sprzsaa.spr_u2243__u25A2_/* $VF was: spr≃▢ */(sprvkja);
            } catch (Exception exception) {
               sprvkjax = sprvkja;
               exception.printStackTrace();
               break label27;
            }

            sprvkjax = sprvkja;
         }

         sprvkjax.dispose();

         Iterator a;
         for (Iterator iterator1 = a = this.iterator(); iterator1.hasNext(); iterator1 = a) {
            sprzsaa = ((ImageTransformOperationEx)a.next()).spr_u2514__u253A_/* $VF was: spr└┺ */(sprzsaa, activeslide, sprodr);
         }

         sprvkja = sprzsaa.spr_u2586__u25A2_/* $VF was: spr▆▢ */();
      }

      return sprvkja;
   }

   public int add(ImageTransformOperationEx imagetransformoperationex) {
      if (imagetransformoperationex.spr_u2031_ != null) {
         imagetransformoperationex = imagetransformoperationex.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();
      }

      imagetransformoperationex.spr_u2031_ = (ImageTransformEffectCollection)this;
      return sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u2020_, imagetransformoperationex);
   }
}
