package com.spire.presentation.drawing;
import com.spire.presentation.packages.spresca;

import com.spire.presentation.TextLineFormat;
import com.spire.presentation.packages.sprkgr;

import java.util.Iterator;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.IActivePresentation;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.PptObject;
import com.spire.presentation.Presentation;
import com.spire.presentation.collections.EffectStyleCollection;
import com.spire.presentation.collections.LineStyleCollection;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprkez;
import com.spire.presentation.packages.sproho;
import com.spire.presentation.packages.sprqkz;
import java.lang.reflect.InvocationTargetException;

public class FormatScheme extends PptObject implements ISlideComponent {
   private IActivePresentation spr_u2018_;
   private String spr_u2020_;
   private LineStyleCollection spr_u2026_;
   private FillStyleCollection spr_u203C_ = new FillStyleCollection();
   private FillStyleCollection spr_u201D_;
   private EffectStyleCollection spr_u2031_;

   public EffectStyleCollection getEffectStyles() {
      return this.spr_u2031_;
   }

   public void spr_u2587__u2539_(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx = sprhfr.spr_u2120__u253A_(s, s1);
      this.spr_u2527__u2539_(sprhfrx);
   }

   public FillStyleCollection getFillStyles() {
      return this.spr_u203C_;
   }

   public FormatScheme(IActivePresentation iactivepresentation) {
      this.spr_u2026_ = new LineStyleCollection();
      this.spr_u2031_ = new EffectStyleCollection();
      this.spr_u201D_ = new FillStyleCollection();
      this.spr_u2018_ = iactivepresentation;
   }

   public LineStyleCollection getLineStyles() {
      return this.spr_u2026_;
   }

   public void spr_u25A6__u2539_(sprhfr sprhfr, String s, String s1) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      sprhfr sprhfrx = sprhfr.spr_u25A1__u253B_(s, s1);
      this.spr_u2120__u2539_(sprhfrx);
   }

   public void spr_u2533__u2539_() throws Exception {
      sprkez a = new sprkez(this.spr_u2018_.getPresentation().spr_u2547__u2154_().spr_u2595__uFEFF__u2014_);
      a.spr_u25D1__u251F_(sprqkz.spr_u2154__u2590_(sproho.spr_u2156__u201C_("\u00016\u00154\u0006-4:\u000f<\n<I!\n5")));
      this.spr_u2527__u2539_(a.spr_u252F__u253B_());
   }

   public FillStyleCollection getBackgroundFillStyles() {
      return this.spr_u201D_;
   }

   @Override
   public ActiveSlide getSlide() {
      return null;
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u2018_.getPresentation();
   }

   private void spr_u2527__u2539_(sprhfr source) {
      String namespace = "http://schemas.openxmlformats.org/drawingml/2006/main";
      this.spr_u203C_.spr_u222D_();
      Iterator iterator = source.spr_u2120__u253A_("fillStyleLst", namespace).iterator();
      while (iterator.hasNext()) {
         sprhfr element = (sprhfr)spresca.spr_u2527__u2158_((sprkgr)iterator.next(), sprhfr.class);
         if (element != null) {
            FillFormat format = new FillFormat(this);
            format.spr_u2527__u2539_(element);
            this.spr_u203C_.spr_u21C6__u253A_(format);
         }
      }

      this.spr_u2026_.spr_u222D_();
      iterator = source.spr_u2120__u253A_("lnStyleLst", namespace).iterator();
      while (iterator.hasNext()) {
         sprhfr element = (sprhfr)spresca.spr_u2527__u2158_((sprkgr)iterator.next(), sprhfr.class);
         if (element != null) {
            TextLineFormat format = new TextLineFormat(this);
            format.spr_u2504__u2538_(element);
            this.spr_u2026_.spr_u201C__u3020_(format);
         }
      }

      this.spr_u2031_.spr_u222D_();
      iterator = source.spr_u2120__u253A_("effectStyleLst", namespace).iterator();
      while (iterator.hasNext()) {
         sprhfr element = (sprhfr)spresca.spr_u2527__u2158_((sprkgr)iterator.next(), sprhfr.class);
         if (element != null) {
            EffectStyle format = new EffectStyle();
            format.spr_u2527__u2539_(element);
            this.spr_u2031_.spr_u25D0__u3020_(format);
         }
      }

      this.spr_u201D_.spr_u222D_();
      iterator = source.spr_u2120__u253A_("bgFillStyleLst", namespace).iterator();
      while (iterator.hasNext()) {
         sprhfr element = (sprhfr)spresca.spr_u2527__u2158_((sprkgr)iterator.next(), sprhfr.class);
         if (element != null) {
            FillFormat format = new FillFormat(this);
            format.spr_u2527__u2539_(element);
            this.spr_u201D_.spr_u21C6__u253A_(format);
         }
      }

      this.spr_u2020_ = source.spr_u258A__u253B_("name", "", "");
   }


   private void spr_u2120__u2539_(sprhfr target) throws IllegalAccessException, InstantiationException, InvocationTargetException {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr ax = target.spr_u25A1__u253B_("fillStyleLst", a);
      Iterator axx;
      Iterator var10000 = axx = this.spr_u203C_.iterator();

      while (var10000.hasNext()) {
         FillFormat axxx = (FillFormat)axx.next();
         var10000 = axx;
         axxx.spr_u203B__u253A_(ax);
      }

      ax = target.spr_u25A1__u253B_("lnStyleLst", a);
      var10000 = axx = this.spr_u2026_.iterator();

      while (var10000.hasNext()) {
         TextLineFormat var12 = (TextLineFormat)axx.next();
         var10000 = axx;
         var12.spr_u2153__u253B_(ax, "ln");
      }

      ax = target.spr_u25A1__u253B_("effectStyleLst", a);
      var10000 = axx = this.spr_u2031_.iterator();

      while (var10000.hasNext()) {
         EffectStyle var13 = (EffectStyle)axx.next();
         var10000 = axx;
         var13.spr_u25A6__u2539_(ax, "effectStyle", a);
      }

      ax = target.spr_u25A1__u253B_("bgFillStyleLst", a);
      var10000 = axx = this.spr_u201D_.iterator();

      while (var10000.hasNext()) {
         FillFormat var14 = (FillFormat)axx.next();
         var10000 = axx;
         var14.spr_u203B__u253A_(ax);
      }

      target.spr_u25D1__u253A_("name", "", this.spr_u2020_, "");
   }
}
