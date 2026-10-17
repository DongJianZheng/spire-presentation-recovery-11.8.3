package com.spire.presentation;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprimba;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.spresca;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

import com.spire.presentation.collections.SlideColorSchemeCollection;
import com.spire.presentation.drawing.ColorScheme;
import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.drawing.FormatScheme;
import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprdrba;
import com.spire.presentation.packages.sprfmca;
import com.spire.presentation.packages.sprhfd;
import com.spire.presentation.packages.sprhoca;
import com.spire.presentation.packages.sprkez;
import com.spire.presentation.packages.sprkyq;
import com.spire.presentation.packages.sprljy;
import com.spire.presentation.packages.sproyh;
import com.spire.presentation.packages.sprpcz;
import com.spire.presentation.packages.sprpyq;
import com.spire.presentation.packages.sprqkz;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.spryfz;
import com.spire.presentation.packages.sprzvy;

public class MasterTheme extends Theme {
   private ExtensionList spr_u201C_;
   private spryfz spr_u2018_;
   private SlideColorSchemeCollection spr_u2020_;
   public sprfmca spr_u2026_ = new sprfmca(this);
   private sprhoca spr_u203C_ = new sprhoca();
   private static spralq spr_u201D_;
   private sprdrba spr_u2031_;

   public MasterTheme(sprrbca sprrbca) {
      super(sprrbca);
      this.spr_u2020_ = new SlideColorSchemeCollection();
      this.spr_u2031_ = new sprdrba(this);
      this.spr_u201C_ = new ExtensionList();
   }

   public SlideColorSchemeCollection getSlideColorSchemes() {
      return this.spr_u2020_;
   }

   @Override
   public FormatScheme getFormatScheme() {
      return this.spr_u2026_.spr_u203C_;
   }

   public void spr_u232C__u2156_() throws Exception {
      if (this.spr_u2018_ == null) {
         sprqkz sprqkz = this.getPresentation().spr_u2547__u2154_().spr_u2595__uFEFF__u2014_;
         sprkez sprkez = new sprkez(sprqkz);
         String s = null;

         while (
            sprqkz.spr_u257B__u2591_(
                  s = sprqkz.spr_u2510__u2591_(sprhfd.spr_u2156__u201C_("\u0003\u0018\\\u001c\u0003\u001cD\rA\r\u0003\u001cD\rA\r"), "xml")
               )
               != null
         ) {
         }

         this.spr_u2018_ = sprqkz.spr_u2155__u2590_(
            sprkez, null, "empty", sproyh.spr_u2156__u201C_("9\nf\u000e9\u000e~\u001f{\u001f9\u000e~\u001f{\u001f8\u0002{\u0016"), s
         );
         ((MasterTheme)(this.spr_u2018_.spr_u201D_ = this)).spr_u2018_.spr_u00B6_.spr_u2022_.spr_u258E__u258F_(spr_u201D_);
      }

      this.spr_u2018_.spr_u00B6_.spr_u252F__u253B_().spr_u25A9__u250E_();
      this.spr_u2120__u2539_(this.spr_u2018_.spr_u00B6_.spr_u252F__u253B_());
   }

   public String spr_u252C__u2516_() {
      return this.spr_u2018_.spr_u2018_;
   }

   static {
      String[] astring = new String[1];
      boolean flag = true;
      astring[0] = "image";
      spr_u201D_ = sprpcz.spr_u2326__u2590_(astring);
   }

   @Override
   public FontScheme getFontScheme() {
      return this.spr_u2026_.spr_u2026_;
   }

   @Override
   public ColorScheme getColorScheme() {
      return this.spr_u2026_.spr_u2031_;
   }

   public void spr_u2247__u2156_(sprljy sprljy, sprpyq sprpyq) throws Exception {
      if (sprljy.spr_u232B__u2590_() != null) {
         this.spr_u2026_.spr_u2031_.spr_u2578__u253B_(sprljy.spr_u232B__u2590_(), sprpyq);
      }

      sprzvy[] a;
      int i = (a = sprljy.spr_u2536__u2590_()).length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         sprzvy sprzvy = a[ax];
         SlideColorScheme axx = new SlideColorScheme(this);
         axx.spr_u250B__u2153_(sprzvy);
         ax++;
         this.spr_u2020_.spr_u2579__u3004_(axx);
      }

      this.spr_u2026_.spr_u203C_.spr_u2533__u2539_();
      this.spr_u2026_.spr_u2026_.spr_u2533__u2539_();
   }

   public MasterTheme(sprrbca sprrbca, sprkyq sprkyq) {
      this(sprrbca);
      this.spr_u2018_ = sprkyq.spr_u00AE_;
      this.spr_u2527__u2539_(sprkyq.spr_u252F__u253B_());
      sprkyq.spr_u2022_.spr_u258E__u258F_(spr_u201D_);
   }


   private void spr_u2120__u2539_(sprhfr target) throws IllegalAccessException, InvocationTargetException, InstantiationException {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      this.spr_u2026_.spr_u25A6__u2539_(target, "themeElements", a);
      this.spr_u203C_.spr_u2021__u2539_(target);
      if (this.spr_u2020_.getCount() > 0) {
         sprhfr ax = target.spr_u25A1__u253B_("extraClrSchemeLst", a);
         Iterator axx;
         Iterator var10000 = axx = this.spr_u2020_.iterator();

         while (var10000.hasNext()) {
            SlideColorScheme axxx = (SlideColorScheme)axx.next();
            var10000 = axx;
            axxx.spr_u25A6__u2539_(ax, "extraClrScheme", a);
         }
      }

      if (this.spr_u2031_.spr_u2593__u00AC_() > 0) {
         sprhfr ax = target.spr_u25A1__u253B_("custClrLst", a);
         Iterator var7;
         Iterator var9 = var7 = this.spr_u2031_.iterator();

         while (var9.hasNext()) {
            sprimba var8 = (sprimba)var7.next();
            var9 = var7;
            var8.spr_u25A6__u2539_(ax, "custClr", a);
         }
      }

      this.spr_u201C_.spr_u2021__u2539_(target);
      target.spr_u25D1__u253A_("name", "", super.spr_u201D_, null);
   }

   private void spr_u2527__u2539_(sprhfr source) {
      String a = "http://schemas.openxmlformats.org/drawingml/2006/main";
      this.spr_u2026_.spr_u2587__u2539_(source, "themeElements", a);
      this.spr_u203C_.spr_u2587__u2539_(source, "objectDefaults", a);
      sprhfr ax;
      if ((ax = source.spr_u2120__u253A_("extraClrSchemeLst", a)) != null) {
         Iterator axx = ax.iterator();

         label42:
         while (true) {
            Iterator var10000 = axx;

            while (true) {
               if (!var10000.hasNext()) {
                  break label42;
               }

               sprhfr axxx;
               if ((axxx = (sprhfr)spresca.spr_u2527__u2158_((sprkgr)axx.next(), sprhfr.class)) == null) {
                  break;
               }

               if (!"extraClrScheme".equals(axxx.spr_u25A7__u253B_())) {
                  var10000 = axx;
               } else {
                  SlideColorScheme axxxx = new SlideColorScheme(this);
                  var10000 = axx;
                  axxxx.spr_u2527__u2539_(axxx);
                  this.spr_u2020_.spr_u2579__u3004_(axxxx);
               }
            }
         }
      }

      if ((ax = source.spr_u2120__u253A_("custClrLst", a)) != null) {
         Iterator var9;
         Iterator var12 = var9 = ax.iterator();

         while (var12.hasNext()) {
            sprhfr var10;
            if ((var10 = (sprhfr)spresca.spr_u2527__u2158_((sprkgr)var9.next(), sprhfr.class)) != null
               && "custClr".equals(var10.spr_u25A7__u253B_())) {
               var12 = var9;
            } else {
               sprimba var11 = new sprimba(this);
               var12 = var9;
               var11.spr_u2527__u2539_(var10);
               this.spr_u2031_.spr_u2523__u3027_/* $VF was: spr┣〧 */(var11);
            }
         }
      }

      this.spr_u201C_.spr_u2504__u2538_(source);
      super.spr_u201D_ = source.spr_u258A__u253B_("name", "", null);
   }
}
