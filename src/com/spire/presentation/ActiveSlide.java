package com.spire.presentation;

import com.spire.presentation.collections.OleObjectCollection;
import com.spire.presentation.collections.TagCollection;
import com.spire.presentation.drawing.BackgroundType;
import com.spire.presentation.drawing.ColorFormat;
import com.spire.presentation.drawing.ColorSchemeIndex;
import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.SchemeColor;
import com.spire.presentation.drawing.animation.TimeLine;
import com.spire.presentation.drawing.transition.BlindsSlideTransition;
import com.spire.presentation.drawing.transition.OptionalBlackTransition;
import com.spire.presentation.drawing.transition.SideDirectionTransition;
import com.spire.presentation.drawing.transition.SlideShowTransition;
import com.spire.presentation.drawing.transition.SplitSlideTransition;
import com.spire.presentation.drawing.transition.StripsSlideTransition;
import com.spire.presentation.drawing.transition.TransitionCornerDirection;
import com.spire.presentation.drawing.transition.TransitionDirection;
import com.spire.presentation.drawing.transition.TransitionEightDirection;
import com.spire.presentation.drawing.transition.TransitionInOutDirection;
import com.spire.presentation.drawing.transition.TransitionSideDirectionType;
import com.spire.presentation.drawing.transition.TransitionSpeed;
import com.spire.presentation.drawing.transition.TransitionSplitDirection;
import com.spire.presentation.drawing.transition.TransitionType;
import com.spire.presentation.drawing.transition.WheelSlideTransition;
import com.spire.presentation.drawing.transition.ZoomSlideTransition;
import com.spire.presentation.packages.spragp;
import com.spire.presentation.packages.spraky;
import com.spire.presentation.packages.spralq;
import com.spire.presentation.packages.sprbkz;
import com.spire.presentation.packages.sprbyq;
import com.spire.presentation.packages.sprcjz;
import com.spire.presentation.packages.sprcyaa;
import com.spire.presentation.packages.sprdpz;
import com.spire.presentation.packages.spredz;
import com.spire.presentation.packages.sprenr;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfeq;
import com.spire.presentation.packages.sprfica;
import com.spire.presentation.packages.sprfoz;
import com.spire.presentation.packages.sprgfr;
import com.spire.presentation.packages.sprgoca;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprihja;
import com.spire.presentation.packages.spriux;
import com.spire.presentation.packages.sprkez;
import com.spire.presentation.packages.sprkky;
import com.spire.presentation.packages.sprksaa;
import com.spire.presentation.packages.sprkyq;
import com.spire.presentation.packages.sprkzy;
import com.spire.presentation.packages.sprlgz;
import com.spire.presentation.packages.sprmy;
import com.spire.presentation.packages.sprlraa;
import com.spire.presentation.packages.sprlrca;
import com.spire.presentation.packages.sprlyx;
import com.spire.presentation.packages.sprmdca;
import com.spire.presentation.packages.sprnfr;
import com.spire.presentation.packages.sprniga;
import com.spire.presentation.packages.sprnjy;
import com.spire.presentation.packages.sprnkea;
import com.spire.presentation.packages.sprnwba;
import com.spire.presentation.packages.sprnxy;
import com.spire.presentation.packages.sprodr;
import com.spire.presentation.packages.sproky;
import com.spire.presentation.packages.sprokz;
import com.spire.presentation.packages.sprpcz;
import com.spire.presentation.packages.sprpvaa;
import com.spire.presentation.packages.sprpyq;
import com.spire.presentation.packages.sprqbs;
import com.spire.presentation.packages.sprqjy;
import com.spire.presentation.packages.sprqkz;
import com.spire.presentation.packages.sprqtx;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprrkz;
import com.spire.presentation.packages.sprrtaa;
import com.spire.presentation.packages.sprtyba;
import com.spire.presentation.packages.sprupaa;
import com.spire.presentation.packages.sprwvn;
import com.spire.presentation.packages.sprxbca;
import com.spire.presentation.packages.sprxcr;
import com.spire.presentation.packages.sprxmca;
import com.spire.presentation.packages.spryaz;
import com.spire.presentation.packages.spryfz;
import com.spire.presentation.packages.sprzlca;
import com.spire.presentation.packages.sprzmy;
import com.spire.presentation.packages.sprzmz;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public abstract class ActiveSlide extends PptObject implements ISlideComponent {
   public static final String spr_u21A0_ = "<xml xmlns:v=\"urn:schemas-microsoft-com:vml\" xmlns:o=\"urn:schemas-microsoft-com:office:office\" xmlns:p=\"urn:schemas-microsoft-com:office:powerpoint\" xmlns:oa=\"urn:schemas-microsoft-com:office:activation\"> <o:shapelayout v:ext=\"edit\"> <o:idmap v:ext=\"edit\" data=\"1\" /> </o:shapelayout><v:shapetype id=\"_x0000_t75\" coordsize=\"21600,21600\" o:spt=\"75\" o:preferrelative=\"t\" path=\"m@4@5l@4@11@9@11@9@5xe\" filled=\"f\" stroked=\"f\"><v:stroke joinstyle=\"miter\"/> <v:formulas><v:f eqn=\"if lineDrawn pixelLineWidth 0\"/><v:f eqn=\"sum @0 1 0\"/><v:f eqn=\"sum 0 0 @1\"/><v:f eqn=\"prod @2 1 2\"/><v:f eqn=\"prod @3 21600 pixelWidth\"/><v:f eqn=\"prod @3 21600 pixelHeight\"/><v:f eqn=\"sum @0 0 1\"/><v:f eqn=\"prod @6 1 2\"/><v:f eqn=\"prod @7 21600 pixelWidth\"/><v:f eqn=\"sum @8 21600 0\"/><v:f eqn=\"prod @7 21600 pixelHeight\"/><v:f eqn=\"sum @10 21600 0\"/></v:formulas><v:path o:extrusionok=\"f\" gradientshapeok=\"t\" o:connecttype=\"rect\"/><o:lock v:ext=\"edit\" aspectratio=\"t\"/></v:shapetype></xml>";
   private long spr_u233B_;
   private ExtensionList spr_u224C_;
   public GroupShape spr_u232D_;
   private sprrbca spr_u222E_;
   public static ActiveSlide[] spr_u232C_;
   private long spr_u224B_;
   public static final String spr_uFE34_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/notesSlide";
   public sprbyq spr_u2042_;
   public static final String spr_u2030_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideMaster";
   public static final String spr_uFE3C_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideLayout";
   public boolean spr_u2023_;
   public static final String spr_u2013_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/handoutMaster";
   public static final String spr_uFEFF__u2014_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/vmlDrawing";
   private sprxmca spr_u00AC_;
   private sprqbs spr_uFE3B_ = new sprqbs();
   private long spr_u203B_;
   public static sprpyq spr_u00A7_ = new sprpyq();
   public static Shape[] spr_u2046_;
   private ExtensionList spr_u2122_;
   private OleObjectCollection spr_u2021_;
   private sprlgz spr_u2022_;
   private String spr_u00AE_;
   private SlideShowTransition spr_u00A9_;
   private TimeLine spr_u2019_;
   public static final String spr_u00B6_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/slide";
   private sprnxy spr_u201C_;
   public boolean spr_u2018_;
   private long spr_u2020_;
   public SlideBackground spr_u2026_;
   public static final String spr_u203C_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/notesMaster";
   private sprkyq spr_u201D_;
   public sprfica spr_u2031_;

   public SlideBackground getSlideBackground() {
      return this.spr_u2026_;
   }

   public ActiveSlide[] spr_u2327__u2154_/* $VF was: spr⌧⅔ */() {
      return spr_u232C_;
   }

   public sprnxy spr_u25A7__u2153_/* $VF was: spr▧⅓ */() {
      return this.spr_u201C_;
   }

   public void spr_u2157__u3028_/* $VF was: spr⅗〨 */(sprgoca sprgoca) throws AppException, InstantiationException, IllegalAccessException, InvocationTargetException {
      spragp a;
      spragp spragpx = a = this.spr_u2328__u2154_/* $VF was: spr⌨⅔ */();
      this.spr_u203B_ = ((Long)spragpx.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(spragpx.size() - 1) & 4294967295L) + 1L;
      this.spr_u232D_.spr_u2508__u253F_/* $VF was: spr┈┿ */(sprgoca, a);
      this.spr_u2031_ = new sprfica(this);
   }

   public sprqbs spr_u2042__u2154_/* $VF was: spr⁂⅔ */() {
      return this.spr_uFE3B_;
   }

   public sprrbca spr_u222F__u2026_/* $VF was: spr∯… */() {
      return this.spr_u222E_;
   }

   @Override
   public Object getParent() {
      return this.spr_u222F__u2026_();
   }

   public Shape[] spr_u25D0__u2153_/* $VF was: spr◐⅓ */(PlaceholderEx placeholderex) {
      return spr_u2046_;
   }

   public Shape spr_u2247__u2154_/* $VF was: spr≇⅔ */(String s) {
      Iterator iterator = this.spr_u2556__u322D__u20DF_/* $VF was: spr╖㈭⃟ */().iterator();

      while (iterator.hasNext()) {
         Shape a;
         String ax;
         if ((ax = (a = (Shape)iterator.next()).getAlternativeText()) != null && ax.equals(s)) {
            return a;
         }
      }

      return null;
   }

   public ExtensionList spr_u2159__u2153_/* $VF was: spr⅙⅓ */() {
      return this.spr_u224C_;
   }

   public sprnxy spr_u2505__u2153_/* $VF was: spr┅⅓ */(String s, boolean i) throws Exception {
      if (this.spr_u201C_ == null) {
         this.spr_u201C_ = new sprnxy(this.spr_u222E_.spr_u2595__uFEFF__u2014_);
         this.spr_u222E_
            .spr_u2595__uFEFF__u2014_
            .spr_u2155__u2590_/* $VF was: spr⅕▐ */(
               this.spr_u201C_, null, "empty", s, this.spr_u222E_.spr_u2595__uFEFF__u2014_.spr_u2510__u2591_/* $VF was: spr┐░ */(sprnkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("+Xj\u0017s!h\u001b`\u0017"), "xml")
            )
            .spr_u201D_ = this;
         if (i) {
            this.spr_u2022_ = (sprlgz)this.spr_u201C_
               .spr_u252F__u253B_/* $VF was: spr┯┻ */()
               .spr_u2120__u253A_/* $VF was: spr℠┺ */("cSld", "http://schemas.openxmlformats.org/presentationml/2006/main");
         }
      }

      return this.spr_u201C_;
   }

   public void spr_u232E__u2153_/* $VF was: spr⌮⅓ */(sprwvn sprwvn, sprwvn sprwvn2, sprgoca sprgoca) throws Exception {
      this.spr_u00A9_ = new SlideShowTransition(this);
      this.spr_u224C_ = new ExtensionList();
      sprzmy a = sprgoca.spr_u2020_;
      spryaz spryaz = this.spr_u222E_.spr_u224B_.spr_u2019_.spr_u232B__u2122_/* $VF was: spr⌫™ */();
      sprnjy sprnjy = sprgoca.spr_u2018_;
      if (a != null && spryaz != null && sprnjy != null) {
         sprupaa sprupaa = sprnjy.spr_u2030__u2590_/* $VF was: spr‰▐ */().spr_u21C7__u2018_/* $VF was: spr⇇‘ */();
         sprwvn ax;
         spraky spraky = (spraky)((sprqjy)(ax = spryaz.spr_u2594__u2588_/* $VF was: spr▔█ */(sprgoca.spr_u2031_)).get(0)).spr_u2519__u2590_/* $VF was: spr┙▐ */(spraky.class);
         long j1 = 0L;
         this.spr_u2023_ = spraky.spr_u2585__u2587_/* $VF was: spr▅▇ */();
         this.spr_uFE34__u2154_/* $VF was: spr︴⅔ */(spraky.spr_u25A1__u2541_/* $VF was: spr□╁ */());
         sprgoca.spr_u201D_ = new spralq();

         int axx;
         for (long axxx = 0L; (j1 & 4294967295L) < ax.size(); j1 = ++axxx) {
            for (int l = axx = 0; l < sprwvn.size(); l = ++axx) {
               sprksaa axxxx;
               if ((axxxx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprwvn.get(axx), sprksaa.class)) != null) {
                  sprrtaa axxxxx;
                  if ((axxxxx = (sprrtaa)axxxx.spr_u2555__u25A2_/* $VF was: spr╕▢ */(sprcyaa.spr_u21A0_)) != null
                     && axxxxx.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u250F__u2543_/* $VF was: spr┏╃ */()
                     && axxxxx.spr_u2530__u2122_/* $VF was: spr┰™ */().spr_u2031__u2013_/* $VF was: spr‱– */() > 0) {
                     sproky axxxxxx;
                     if ((axxxxxx = (sproky)((sprqjy)axxxxx.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().spr_u203C_.get(0)).spr_u2519__u2590_/* $VF was: spr┙▐ */(sproky.class)) != null
                        && axxxxxx.spr_u2595__u258F_/* $VF was: spr▕▏ */() == (axxx & 4294967295L)) {
                        sprqjy axxxxxxx = (sprqjy)ax.get((int)(axxx & 4294967295L));
                        sprgoca.spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(axxxx, new sprlrca(axxx, axxxxxxx, axxxx));
                     }
                  } else if (!sprgoca.spr_u201D_.spr_u2444__u00A9_/* $VF was: spr⑄© */(axxxx)
                     && axxxx.spr_u25CF__u258A_/* $VF was: spr●▊ */() != null
                     && axxxx.spr_u25CF__u258A_/* $VF was: spr●▊ */().spr_u2326__u25A2_/* $VF was: spr⌦▢ */() != null) {
                     sprgoca.spr_u201D_.spr_u2545__u00AC_/* $VF was: spr╅¬ */(axxxx, new sprlrca(4294967295L, null, axxxx));
                  }
               }
            }
         }

         this.spr_u2031_ = new sprfica(this, sprgoca);
         this.spr_u232D_ = new GroupShape(this, sprwvn, sprgoca);

         int axxx;
         for (int i1 = axxx = 0; i1 < sprupaa.size(); i1 = ++axxx) {
            sprksaa sprksaa;
            sprlraa sprlraa;
            if ((sprksaa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprupaa.get(axxx), sprksaa.class)) != null
               && (sprlraa = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprksaa.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().get(0), sprlraa.class)) != null
               && sprlraa.spr_u2109__u25A2_/* $VF was: spr℉▢ */()) {
               this.spr_u2026_ = new SlideBackground(this, sprksaa, sprgoca);
            }
         }

         if (this.spr_u2026_ == null) {
            this.spr_u2026_ = new SlideBackground(this);
         }

         if (a.spr_u2521__u2590_/* $VF was: spr┡▐ */()) {
            this.spr_u2026_.setType(BackgroundType.NONE);
         }

         this.spr_u00AC_.spr_u2026_ = new TagCollection(sprgoca.spr_u203C_);
         spriux.spr_u215A__u2584_/* $VF was: spr⅚▄ */(this, new sprqtx(this.spr_u222E_, sprgoca));
      } else {
         throw new sprpvaa(sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("J7gq}vf&l8)&{3z3g\"h\"`9gx)\u0005e?m3)?zvk$f=l8'"));
      }
   }

   @Override
   public Presentation getPresentation() {
      return new Presentation(this.spr_u222E_);
   }

   public ActiveSlide(sprrbca sprrbca, sprkzy sprkzy, sprtyba sprtyba) throws Exception {
      this(sprrbca);
      this.spr_u322D__u20DF__u2153_/* $VF was: spr㈭⃟⅓ */(sprkzy, sprtyba);
   }

   public long getSlideID() {
      return this.spr_u2020_ & 4294967295L;
   }

   public void spr_u2502__u2153_/* $VF was: spr│⅓ */(sprtyba sprtyba) throws Exception {
      spragp spragp = this.spr_u2328__u2154_/* $VF was: spr⌨⅔ */();
      this.spr_u203B_ = ((Long)spragp.spr_u2153__u2326_/* $VF was: spr⅓⌦ */(spragp.size() - 1) & 4294967295L) + 1L;
      this.spr_u232D_.spr_u2551__u253F_/* $VF was: spr║┿ */(this.spr_u2328__u2154_/* $VF was: spr⌨⅔ */());
      this.spr_u2031_ = new sprfica(this);
      if (this.spr_u201D_ != null) {
         sprfeq.spr_u2242__u2530_/* $VF was: spr≂┰ */(this.spr_u201D_, this, sprtyba);
      }
   }

   public sprkyq spr_u253A__u2153_/* $VF was: spr┺⅓ */() {
      return this.spr_u201D_;
   }

   public abstract void applyTheme(SlideColorScheme slidecolorscheme);

   public sprxmca spr_u215D__u253F_/* $VF was: spr⅝┿ */() {
      return this.spr_u00AC_;
   }

   public abstract Theme getTheme();

   @Override
   public ActiveSlide getSlide() {
      return this;
   }

   public void spr_u2517__u2153_/* $VF was: spr┗⅓ */(String s) {
      if (s.length() == 12) {
         this.spr_u233B_ = Math.max(this.spr_u233B_, (Long.parseLong(sprraia.spr_u00A7__u222B__uFEFF__u2014_/* $VF was: spr§∫﻿— */(s, 0, 8)) & 4294967295L) + 1L);
      }
   }

   public void spr_u2588__u2153_/* $VF was: spr█⅓ */(sprzmz sprzmz, sprcjz sprcjz) throws Exception {
      int a;
      for (int j = a = this.getShapes().getCount() - 1; j >= 0; j = a) {
         this.getShapes().removeAt(a--);
      }

      if ("master-page".equals(sprzmz.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
         this.setName(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprzmz, sprrkz.class).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
         this.spr_u2026_.spr_u257E__u3027_/* $VF was: spr╾〧 */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprzmz, sprrkz.class).spr_u2155__u2516_/* $VF was: spr⅕┖ */(), sprcjz);
      }

      if ("page".equals(sprzmz.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) {
         this.setName(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprzmz, sprbkz.class).spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */());
         this.spr_u2026_.spr_u257E__u3027_/* $VF was: spr╾〧 */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprzmz, sprbkz.class).spr_u2155__u2516_/* $VF was: spr⅕┖ */(), sprcjz);
      }

      this.getShapes().spr_u2542__u2153_/* $VF was: spr╂⅓ */(sprzmz, sprcjz);
   }

   public OleObjectCollection getOleObjects() {
      return this.spr_u2021_;
   }

   public void spr_u2539__u2153_/* $VF was: spr┹⅓ */(sprkky sprkky) {
      sprkky sprkkyx;
      label242: {
         switch (sprkky.spr_u25A1__u258F_/* $VF was: spr□▏ */()) {
            case 0:
               this.spr_u00A9_.setType(TransitionType.CUT);
               this.spr_u00A9_.spr_u2021_ = new OptionalBlackTransition(TransitionType.CUT);
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 1) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, OptionalBlackTransition.class).setFromBlack(true);
                  sprkkyx = sprkky;
                  break label242;
               }
               break;
            case 1:
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 1) {
                  sprkkyx = sprkky;
                  this.spr_u00A9_.setType(TransitionType.RANDOM);
                  break label242;
               }
               break;
            case 2:
               this.spr_u00A9_.setType(TransitionType.BLINDS);
               this.spr_u00A9_.spr_u2021_ = new BlindsSlideTransition(TransitionType.BLINDS);
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, BlindsSlideTransition.class).setDirection(TransitionDirection.VERTICAL);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 1) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, BlindsSlideTransition.class).setDirection(TransitionDirection.HORIZONTAL);
                  sprkkyx = sprkky;
                  break label242;
               }
               break;
            case 3:
               this.spr_u00A9_.setType(TransitionType.CHECKER);
               this.spr_u00A9_.spr_u2021_ = new BlindsSlideTransition(TransitionType.CHECKER);
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, BlindsSlideTransition.class).setDirection(TransitionDirection.HORIZONTAL);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 1) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, BlindsSlideTransition.class).setDirection(TransitionDirection.VERTICAL);
                  sprkkyx = sprkky;
                  break label242;
               }
               break;
            case 4:
               this.spr_u00A9_.setType(TransitionType.COVER);
               this.spr_u00A9_.spr_u2021_ = new sprnfr(TransitionType.COVER);
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection.LEFT);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 1) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection.UP);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 2) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection.RIGHT);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 3) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection.DOWN);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 4) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection.LEFT_UP);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 5) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection.RIGHT_UP);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 6) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection.LEFT_DOWN);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 7) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection.RIGHT_DOWN);
                  sprkkyx = sprkky;
                  break label242;
               }
               break;
            case 5:
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  sprkkyx = sprkky;
                  this.spr_u00A9_.setType(TransitionType.DISSOLVE);
                  this.spr_u00A9_.spr_u2021_ = new sprxcr(TransitionType.DISSOLVE);
                  break label242;
               }
               break;
            case 6:
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  this.spr_u00A9_.setType(TransitionType.FADE);
                  this.spr_u00A9_.spr_u2021_ = new OptionalBlackTransition(TransitionType.FADE);
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, OptionalBlackTransition.class).setFromBlack(true);
                  sprkkyx = sprkky;
                  break label242;
               }
               break;
            case 7:
               this.spr_u00A9_.setType(TransitionType.PULL);
               this.spr_u00A9_.spr_u2021_ = new sprnfr(TransitionType.PULL);
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection.LEFT);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 1) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection.UP);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 2) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection.RIGHT);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 3) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection.DOWN);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 4) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection.LEFT_UP);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 5) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection.RIGHT_UP);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 6) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection.LEFT_DOWN);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 7) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, sprnfr.class).spr_u2328__u2539_/* $VF was: spr⌨┹ */(TransitionEightDirection.RIGHT_DOWN);
                  sprkkyx = sprkky;
                  break label242;
               }
               break;
            case 8:
               this.spr_u00A9_.setType(TransitionType.RANDOM_BAR);
               this.spr_u00A9_.spr_u2021_ = new BlindsSlideTransition(TransitionType.RANDOM_BAR);
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, BlindsSlideTransition.class).setDirection(TransitionDirection.HORIZONTAL);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 1) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, BlindsSlideTransition.class).setDirection(TransitionDirection.VERTICAL);
                  sprkkyx = sprkky;
                  break label242;
               }
               break;
            case 9:
               this.spr_u00A9_.setType(TransitionType.STRIPS);
               this.spr_u00A9_.spr_u2021_ = new StripsSlideTransition(TransitionType.STRIPS);
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 4) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, StripsSlideTransition.class).setDirection(TransitionCornerDirection.LEFT_UP);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 5) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, StripsSlideTransition.class).setDirection(TransitionCornerDirection.RIGHT_UP);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 6) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, StripsSlideTransition.class).setDirection(TransitionCornerDirection.LEFT_DOWN);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 7) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, StripsSlideTransition.class).setDirection(TransitionCornerDirection.RIGHT_DOWN);
                  sprkkyx = sprkky;
                  break label242;
               }
               break;
            case 10:
               this.spr_u00A9_.setType(TransitionType.WIPE);
               this.spr_u00A9_.spr_u2021_ = new SideDirectionTransition(TransitionType.WIPE);
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, SideDirectionTransition.class).setDirection(TransitionSideDirectionType.LEFT);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 1) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, SideDirectionTransition.class).setDirection(TransitionSideDirectionType.UP);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 2) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, SideDirectionTransition.class).setDirection(TransitionSideDirectionType.RIGHT);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 3) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, SideDirectionTransition.class).setDirection(TransitionSideDirectionType.DOWN);
                  sprkkyx = sprkky;
                  break label242;
               }
               break;
            case 11:
               this.spr_u00A9_.setType(TransitionType.ZOOM);
               this.spr_u00A9_.spr_u2021_ = new ZoomSlideTransition(TransitionType.ZOOM);
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, ZoomSlideTransition.class).setDirection(TransitionInOutDirection.OUT);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 1) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, ZoomSlideTransition.class).setDirection(TransitionInOutDirection.IN);
                  sprkkyx = sprkky;
                  break label242;
               }
            case 12:
            case 14:
            case 15:
            case 16:
            case 24:
            case 25:
            default:
               break;
            case 13:
               this.spr_u00A9_.setType(TransitionType.SPLIT);
               this.spr_u00A9_.spr_u2021_ = new SplitSlideTransition(TransitionType.SPLIT);
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, SplitSlideTransition.class).setDirection(TransitionSplitDirection.HORIZONTAL_OUT);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 1) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, SplitSlideTransition.class).setDirection(TransitionSplitDirection.HORIZONTAL_IN);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 2) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, SplitSlideTransition.class).setDirection(TransitionSplitDirection.VERTICAL_OUT);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 3) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, SplitSlideTransition.class).setDirection(TransitionSplitDirection.VERTICAL_IN);
                  sprkkyx = sprkky;
                  break label242;
               }
               break;
            case 17:
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  sprkkyx = sprkky;
                  this.spr_u00A9_.setType(TransitionType.DIAMOND);
                  break label242;
               }
               break;
            case 18:
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  sprkkyx = sprkky;
                  this.spr_u00A9_.setType(TransitionType.PLUS);
                  break label242;
               }
               break;
            case 19:
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  sprkkyx = sprkky;
                  this.spr_u00A9_.setType(TransitionType.WEDGE);
                  break label242;
               }
               break;
            case 20:
               this.spr_u00A9_.setType(TransitionType.PUSH);
               this.spr_u00A9_.spr_u2021_ = new SideDirectionTransition(TransitionType.PUSH);
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, SideDirectionTransition.class).setDirection(TransitionSideDirectionType.LEFT);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 1) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, SideDirectionTransition.class).setDirection(TransitionSideDirectionType.UP);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 2) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, SideDirectionTransition.class).setDirection(TransitionSideDirectionType.RIGHT);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 3) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, SideDirectionTransition.class).setDirection(TransitionSideDirectionType.DOWN);
                  sprkkyx = sprkky;
                  break label242;
               }
               break;
            case 21:
               this.spr_u00A9_.setType(TransitionType.COMB);
               this.spr_u00A9_.spr_u2021_ = new BlindsSlideTransition(TransitionType.COMB);
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, BlindsSlideTransition.class).setDirection(TransitionDirection.HORIZONTAL);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 1) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, BlindsSlideTransition.class).setDirection(TransitionDirection.VERTICAL);
                  sprkkyx = sprkky;
                  break label242;
               }
               break;
            case 22:
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  sprkkyx = sprkky;
                  this.spr_u00A9_.setType(TransitionType.NEWSFLASH);
                  break label242;
               }
               break;
            case 23:
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  sprkkyx = sprkky;
                  this.spr_u00A9_.setType(TransitionType.FADE);
                  break label242;
               }
               break;
            case 26:
               this.spr_u00A9_.setType(TransitionType.WHEEL);
               this.spr_u00A9_.spr_u2021_ = new WheelSlideTransition(TransitionType.WHEEL);
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 1) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, WheelSlideTransition.class).setSpokes(1);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 2) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, WheelSlideTransition.class).setSpokes(2);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 3) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, WheelSlideTransition.class).setSpokes(3);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 4) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, WheelSlideTransition.class).setSpokes(4);
                  sprkkyx = sprkky;
                  break label242;
               }

               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 8) {
                  spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u00A9_.spr_u2021_, WheelSlideTransition.class).setSpokes(8);
                  sprkkyx = sprkky;
                  break label242;
               }
               break;
            case 27:
               if (sprkky.spr_u3181__u2506_/* $VF was: sprㆁ┆ */() == 0) {
                  this.spr_u00A9_.setType(TransitionType.CIRCLE);
               }
         }

         sprkkyx = sprkky;
      }

      if (sprkkyx.spr_u2523__u2530_/* $VF was: spr┣┰ */() == 0) {
         sprkkyx = sprkky;
         this.spr_u00A9_.setSpeed(TransitionSpeed.SLOW);
      } else if (sprkky.spr_u2523__u2530_/* $VF was: spr┣┰ */() == 1) {
         sprkkyx = sprkky;
         this.spr_u00A9_.setSpeed(TransitionSpeed.MEDIUM);
      } else {
         if (sprkky.spr_u2523__u2530_/* $VF was: spr┣┰ */() == 2) {
            this.spr_u00A9_.setSpeed(TransitionSpeed.FAST);
         }

         sprkkyx = sprkky;
      }

      if ((sprkkyx.spr_u3027__u2585_/* $VF was: spr〧▅ */() & 1024) != 0) {
         this.spr_u00A9_.setAdvanceAfterTime(sprkky.spr_u215A__u2586_/* $VF was: spr⅚▆ */());
      }
   }

   public void spr_uFEFF__u2014__u2153_/* $VF was: spr﻿—⅓ */(ActiveSlide activeslide1) {
      int i = Math.min(this.getShapes().getCount(), activeslide1.getShapes().getCount());

      int a;
      for (int i1 = a = 0; i1 < i; i1 = ++a) {
         sprenr sprenr = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(activeslide1.getShapes().get(a), sprenr.class);
         sprenr sprenrx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.getShapes().get(a), sprenr.class);
         if (sprenr != null && sprenrx != null && sprenr.getTextFrame() != null && sprenr.getShapeStyle() != null) {
            sprodr sprodr = null;
            sprodr[] asprodr1 = new sprodr[1];
            boolean flag = true;
            asprodr1[0] = sprodr;
            sprodr[] asprodr = asprodr1;
            sprodr[] asprodr2 = asprodr;
            TextParagraphProperties[] atextparagraphproperties1 = new TextParagraphProperties[0];
            flag = true;
            TextParagraphProperties[] atextparagraphproperties = atextparagraphproperties1;

            label66: {
               try {
                  atextparagraphproperties = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprenr.getTextFrame(), sprxbca.class).spr_u258C__u3028_/* $VF was: spr▌〨 */(asprodr);
               } catch (Exception exception1) {
                  asprodr2 = asprodr;
                  exception1.printStackTrace();
                  break label66;
               }

               asprodr2 = asprodr;
            }

            sprodr = asprodr2[0];
            TextStyle textstyle = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprenrx.getTextFrame(), sprxbca.class).spr_u222D_;

            int ax;
            for (int l = ax = 0; l < atextparagraphproperties.length; l = ++ax) {
               TextParagraphProperties textparagraphproperties = textstyle.spr_u215F__u3027_/* $VF was: spr⅟〧 */(ax);

               label50: {
                  try {
                     textparagraphproperties.spr_u258E__u3027_/* $VF was: spr▎〧 */(atextparagraphproperties[ax]);
                  } catch (DocumentEditException documenteditexception) {
                     sprodr = sprodr;
                     documenteditexception.printStackTrace();
                     break label50;
                  }

                  sprodr = sprodr;
               }

               if (sprodr != null) {
                  FillFormat axx;
                  FillFormat fillformat1;
                  (axx = textparagraphproperties.getDefaultTextRangeProperties().getFill()).setFillType(FillFormatType.SOLID);

                  label58: {
                     try {
                        axx.getSolidColor().spr_u2522__u2557_/* $VF was: spr┢╗ */(sprgfr.spr_u203C_);
                     } catch (Exception exception) {
                        fillformat1 = axx;
                        exception.printStackTrace();
                        break label58;
                     }

                     fillformat1 = axx;
                  }

                  fillformat1.getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprodr.spr_u224C__u00B6_/* $VF was: spr≌¶ */());
               }
            }
         }
      }
   }

   public ColorFormat spr_u2592__u2153_/* $VF was: spr▒⅓ */(SchemeColor schemecolor) {
      ColorSchemeIndex a = this.spr_u2528__u2587_/* $VF was: spr┨▇ */().spr_u2590__u253B_/* $VF was: spr▐┻ */(schemecolor);
      return this.getTheme().getColorScheme().getByColorSchemeIndex(a);
   }

   public long spr_u2580__u2153_/* $VF was: spr▀⅓ */() {
      return this.spr_u203B_;
   }

   public TagCollection getTagsList() {
      return this.spr_u00AC_.spr_u2026_;
   }

   public void spr_u2590__u2153_/* $VF was: spr▐⅓ */(sprhfr sprhfr) throws Exception {
      this.spr_u00A9_ = new SlideShowTransition(sprhfr, this);
   }

   public SlideShowTransition getSlideShowTransition() {
      return this.spr_u00A9_;
   }

   public sprnxy spr_u203B__u2591_/* $VF was: spr※░ */() {
      return this.spr_u25A7__u2153_/* $VF was: spr▧⅓ */();
   }

   static {
      ActiveSlide[] aactiveslide = new ActiveSlide[0];
      boolean flag = true;
      spr_u232C_ = aactiveslide;
      Shape[] ashape = new Shape[0];
      flag = true;
      spr_u2046_ = ashape;
   }

   private spragp spr_u2328__u2154_/* $VF was: spr⌨⅔ */() {
      spragp map = new spragp();
      sprwvn duplicates = new sprwvn();
      map.spr_u2545__u00AC_/* $VF was: spr╅¬ */(this.spr_u232D_.getId(), this.spr_u232D_);
      spr_u2243__u2154_/* $VF was: spr≃⅔ */(this.spr_u232D_.getShapes(), map, duplicates);
      long id = 1L;
      for (int i = 0; i < duplicates.size(); i++) {
         while (map.spr_u215F__u00AC_/* $VF was: spr⅟¬ */(id)) {
            id++;
         }
         Shape shape = (Shape)duplicates.get(i);
         shape.spr_u253E__u253F_/* $VF was: spr┾┿ */(id++);
         map.spr_u2545__u00AC_/* $VF was: spr╅¬ */(shape.getId(), shape);
      }
      return map;
   }

   private static void spr_u2243__u2154_/* $VF was: spr≃⅔ */(ShapeCollection shapes, sprmy map, sprwvn duplicates) {
      for (Object object : shapes.spr_uFE3B_) {
         Shape shape = (Shape)object;
         if (!map.spr_u2444__u00A9_/* $VF was: spr⑄© */(shape.getId())) {
            map.spr_u2545__u00AC_/* $VF was: spr╅¬ */(shape.getId(), shape);
         } else {
            duplicates.add(shape);
         }
         map.spr_u257A__u00AC_/* $VF was: spr╺¬ */(shape.getId(), shape);
         if (shape instanceof GroupShape) {
            spr_u2243__u2154_/* $VF was: spr≃⅔ */(((GroupShape)shape).getShapes(), map, duplicates);
         }
      }
   }

   private void spr_u25A9__u2153_(com.spire.presentation.packages.sprwvn arg0, com.spire.presentation.packages.sprwvn arg1) {
      java.util.Iterator recoveredValue0 = ((java.lang.Iterable)(arg0)).iterator();
      java.util.Iterator recoveredValue1 = recoveredValue0;
      looprecoveredValue2: while (true) {
         boolean recoveredValue3 = ((java.util.Iterator)(recoveredValue1)).hasNext();
         if ((recoveredValue3 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue4 = ((java.util.Iterator)(recoveredValue1)).next();
            com.spire.presentation.Shape recoveredValue5 = (com.spire.presentation.Shape)((java.lang.Object)(recoveredValue4));
            com.spire.presentation.Shape recoveredValue6 = recoveredValue5;
            java.lang.Class recoveredValue7 = com.spire.presentation.GroupShape.class;
            int recoveredValue8 = com.spire.presentation.packages.sprovja.spr_u2122__u2446__uFEFF__u2014_((com.spire.presentation.packages.sprwvn)(arg1), (java.lang.Object)(recoveredValue6));
            java.lang.Object recoveredValue9 = com.spire.presentation.packages.spresca.spr_u2527__u2158_((java.lang.Object)(recoveredValue6), (java.lang.Class)(recoveredValue7));
            com.spire.presentation.GroupShape recoveredValue10 = (com.spire.presentation.GroupShape)((java.lang.Object)(recoveredValue9));
            com.spire.presentation.GroupShape recoveredValue11 = recoveredValue10;
            if (recoveredValue10 == null) {
               continue looprecoveredValue2;
            } else {
               com.spire.presentation.ShapeCollection recoveredValue12 = ((com.spire.presentation.GroupShape)(recoveredValue11)).getShapes();
               com.spire.presentation.packages.sprwvn recoveredValue13 = ((com.spire.presentation.collections.ShapeList)(recoveredValue12)).spr_uFE3B_;
               this.spr_u25A9__u2153_((com.spire.presentation.packages.sprwvn)(recoveredValue13), (com.spire.presentation.packages.sprwvn)(arg1));
               continue looprecoveredValue2;
            }
         }
      }
   }

   public String getName() {
      return this.spr_u00AE_;
   }

   public TimeLine getTimeline() {
      return this.spr_u2019_;
   }

   public Shape spr_u21A0__u2154_/* $VF was: spr↠⅔ */(String s) {
      Iterator iterator = this.spr_u2556__u322D__u20DF_/* $VF was: spr╖㈭⃟ */().iterator();

      while (iterator.hasNext()) {
         Shape a;
         String ax;
         if ((ax = (a = (Shape)iterator.next()).getName()) != null && ax.equals(s)) {
            return a;
         }
      }

      return null;
   }

   public sprwvn spr_u2556__u322D__u20DF_/* $VF was: spr╖㈭⃟ */() {
      sprwvn sprwvn = new sprwvn();
      this.spr_u25A9__u2153_/* $VF was: spr▩⅓ */(this.getShapes().spr_uFE3B_, sprwvn);
      return sprwvn;
   }

   public sprlgz spr_u25CF__u2153_/* $VF was: spr●⅓ */() {
      return this.spr_u2022_;
   }

   public ShapeCollection getShapes() {
      return this.spr_u232D_.getShapes();
   }

   public long spr_u232B__u2153_/* $VF was: spr⌫⅓ */() {
      synchronized (this) {
         return this.spr_u203B_++;
      }
   }

   public long spr_u2583__u2153_/* $VF was: spr▃⅓ */() {
      return this.spr_u224B_;
   }

   public String spr_u2586__u2153_/* $VF was: spr▆⅓ */() {
      String s = sprnkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("[\n4B4B[\u0001\u007fB>B4B4\u000f");
      Object[] aobject = new Object[1];
      boolean flag = true;
      aobject[0] = this.spr_u233B_++;
      return sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject);
   }

   public void spr_u2021__u2154_/* $VF was: spr‡⅔ */(sprzmz sprzmz, sprokz sprokz, sprcjz sprcjz, sprfoz sprfoz) throws Exception {
      this.getShapes().spr_u2046__u2153_/* $VF was: spr⁆⅓ */(sprzmz, sprcjz, sprfoz);
   }

   public ActiveSlide(sprrbca sprrbca) {
      this.spr_u233B_ = 1000L;
      this.spr_u224C_ = new ExtensionList();
      this.spr_u00AC_ = new sprxmca();
      this.spr_u2122_ = new ExtensionList();
      this.spr_u2018_ = false;
      this.spr_u222E_ = sprrbca;
      this.spr_u224B_ = sprrbca.spr_u233C__u2154_/* $VF was: spr⌼⅔ */();
      this.spr_u2021_ = new OleObjectCollection(this);
      this.spr_u2019_ = new TimeLine(this);
   }

   public void setName(String s) {
      this.spr_u00AE_ = s;
   }

   public void spr_u322D__u20DF__u2153_/* $VF was: spr㈭⃟⅓ */(sprkzy sprkzy, sprtyba sprtyba) throws Exception {
      this.spr_u201C_ = (sprnxy)sprkzy.spr_u2326__u253B_/* $VF was: spr⌦┻ */();
      spredz[] a;
      if ((
            a = ((ActiveSlide)(this.spr_u201C_.spr_u00AE_.spr_u201D_ = this))
               .spr_u201C_
               .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
               .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/vmlDrawing")
         ).length
         > 0) {
         this.spr_u201D_ = this.spr_u201C_.spr_u2046_.spr_u257B__u2591_/* $VF was: spr╻░ */(a[0].spr_u2504__u21C7_/* $VF was: spr┄⇇ */()).spr_u00B6_;
      }

      this.spr_u2022_ = sprkzy.spr_u2539__u2591_/* $VF was: spr┹░ */();
      this.spr_u2026_ = new SlideBackground(this);
      this.spr_u2026_.spr_u2587__u2539_/* $VF was: spr▇┹ */(this.spr_u2022_, "bg", sprkzy.spr_u25A0__u250E_/* $VF was: spr■┎ */());
      this.spr_u232D_ = new GroupShape(this, this.spr_u2022_.spr_u2532__u2591_/* $VF was: spr┲░ */(), sprtyba);
      if (this.spr_u2022_.spr_u2532__u2591_/* $VF was: spr┲░ */().spr_u2018_) {
         this.spr_u2018_ = true;
      }

      this.spr_u00AC_.spr_u2504__u2538_/* $VF was: spr┄┸ */(this.spr_u2022_);
      this.spr_u2021_.spr_u25CF__u2109_/* $VF was: spr●℉ */(this.spr_u2022_, sprtyba);
      this.spr_u2122_.spr_u2504__u2538_/* $VF was: spr┄┸ */(this.spr_u2022_);
      this.spr_u00AE_ = this.spr_u2022_.spr_u258A__u253B_/* $VF was: spr▊┻ */("name", "", null);
      this.spr_u232D_.spr_u203B_ = this;
   }

   public void spr_u232C__u2153_/* $VF was: spr⌬⅓ */(sprdpz sprdpz) throws Exception {
      if (this.spr_u201D_ != null) {
         sprfeq.spr_u258D__u2531_/* $VF was: spr▍┱ */(this.spr_u201D_, sprdpz);
      }

      sprdpz sprdpzx;
      label18: {
         this.spr_u232D_.spr_u232C__u2540_/* $VF was: spr⌬╀ */(sprdpz);
         this.spr_u2022_.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
         this.spr_u2026_.spr_u25A6__u2539_/* $VF was: spr▦┹ */(this.spr_u2022_, "bg", this.spr_u2022_.spr_u25A0__u250E_/* $VF was: spr■┎ */());
         this.spr_u2022_.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u232D_.spr_uFE3B_);
         this.spr_u00AC_.spr_u203B__u253A_/* $VF was: spr※┺ */(this.spr_u2022_);
         this.spr_u2021_.spr_u00AC__u3004_/* $VF was: spr¬〄 */(this.spr_u2022_, sprdpz);
         this.spr_u2122_.spr_u2021__u2539_/* $VF was: spr‡┹ */(this.spr_u2022_);
         this.spr_u2022_.spr_u25D1__u253A_/* $VF was: spr◑┺ */("name", "", this.spr_u00AE_, null);
         if (this.spr_u201D_ != null) {
            if (sprfeq.spr_u2449__u2530_/* $VF was: spr⑉┰ */(this.spr_u201D_, sprdpz)) {
               sprdpzx = sprdpz;
               this.spr_u201C_
                  .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                  .spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/vmlDrawing", this.spr_u201D_.spr_u00AE_.spr_u2018_);
               break label18;
            }

            this.spr_u201C_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u2444__u2590_/* $VF was: spr⑄▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/vmlDrawing");
         }

         sprdpzx = sprdpz;
      }

      sprdpzx.spr_u203B__u2592_/* $VF was: spr※▒ */(this.spr_u201C_.spr_u00AE_.spr_u2018_, true);
   }

   public sprkyq spr_u00AE__u2153_/* $VF was: spr®⅓ */() throws Exception {
      if (this.spr_u201D_ == null) {
         this.spr_u201C_.spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u2444__u2590_/* $VF was: spr⑄▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/vmlDrawing");
         this.spr_u201D_ = new sprkez(this.spr_u222E_.spr_u2595__uFEFF__u2014_);
         sprihja a = new sprihja(
            "<xml xmlns:v=\"urn:schemas-microsoft-com:vml\" xmlns:o=\"urn:schemas-microsoft-com:office:office\" xmlns:p=\"urn:schemas-microsoft-com:office:powerpoint\" xmlns:oa=\"urn:schemas-microsoft-com:office:activation\"> <o:shapelayout v:ext=\"edit\"> <o:idmap v:ext=\"edit\" data=\"1\" /> </o:shapelayout><v:shapetype id=\"_x0000_t75\" coordsize=\"21600,21600\" o:spt=\"75\" o:preferrelative=\"t\" path=\"m@4@5l@4@11@9@11@9@5xe\" filled=\"f\" stroked=\"f\"><v:stroke joinstyle=\"miter\"/> <v:formulas><v:f eqn=\"if lineDrawn pixelLineWidth 0\"/><v:f eqn=\"sum @0 1 0\"/><v:f eqn=\"sum 0 0 @1\"/><v:f eqn=\"prod @2 1 2\"/><v:f eqn=\"prod @3 21600 pixelWidth\"/><v:f eqn=\"prod @3 21600 pixelHeight\"/><v:f eqn=\"sum @0 0 1\"/><v:f eqn=\"prod @6 1 2\"/><v:f eqn=\"prod @7 21600 pixelWidth\"/><v:f eqn=\"sum @8 21600 0\"/><v:f eqn=\"prod @7 21600 pixelHeight\"/><v:f eqn=\"sum @10 21600 0\"/></v:formulas><v:path o:extrusionok=\"f\" gradientshapeok=\"t\" o:connecttype=\"rect\"/><o:lock v:ext=\"edit\" aspectratio=\"t\"/></v:shapetype></xml>"
         );
         this.spr_u201D_.spr_u3181__u253A_/* $VF was: sprㆁ┺ */(new sprniga(a));
         int i = 1;

         while (true) {
            String s1 = new StringBuilder()
               .insert(0, sprlyx.spr_u2156__u201C_/* $VF was: spr⅖“ */("yy&}ym$h!`8n%& d:M$h!`8n"))
               .append(i)
               .append(sprnkea.spr_u2156__u201C_/* $VF was: spr⅖“ */("*\u0004i\u001e"))
               .toString();
            if (this.spr_u222E_.spr_u2595__uFEFF__u2014_.spr_u2509_.get(s1) == null) {
               String s = s1;
               spryfz spryfz = new spryfz(s);
               spryfz.spr_u00B6_ = this.spr_u201D_;
               this.spr_u201D_.spr_u00AE_ = spryfz;
               spryfz.spr_u201C_ = "application/vnd.openxmlformats-officedocument.vmlDrawing";
               this.spr_u222E_.spr_u2595__uFEFF__u2014_.spr_u2586__u2591_/* $VF was: spr▆░ */(spryfz);
               spryfz spryfzx = new spryfz(sprqkz.spr_u2547__u2591_/* $VF was: spr╇░ */(spryfz.spr_u2018_));
               spryfzx.spr_u2020_ = new sprpcz();
               spryfzx.spr_u201C_ = "application/vnd.openxmlformats-package.relationships+xml";
               spryfzx.spr_u2020_.spr_u253A__u2590_/* $VF was: spr┺▐ */(true);
               this.spr_u222E_.spr_u2595__uFEFF__u2014_.spr_u2586__u2591_/* $VF was: spr▆░ */(spryfzx);
               spryfz.spr_u00B6_.spr_u2022_ = spryfzx.spr_u2020_;
               this.spr_u201C_
                  .spr_u2022_
                  .spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/vmlDrawing", spryfz.spr_u2018_)
                  .spr_u2588__u2590_/* $VF was: spr█▐ */(true);
               this.spr_u201D_.spr_u2515__u253B_/* $VF was: spr┕┻ */();
               break;
            }

            i++;
         }
      }

      return this.spr_u201D_;
   }

   public SlideBackground getDisplaySlideBackground() {
      SlideBackground a = this.spr_u2026_;
      if (this.spr_u2026_.spr_u2031_ == BackgroundType.NONE) {
         SlideBackground ax;
         if ((ax = ((sprzlca)((sprnwba)this).getLayout()).spr_u2026_).spr_u2031_ == BackgroundType.NONE) {
            SlideBackground axx;
            if ((axx = ((sprnwba)this).spr_u2585__u2153_/* $VF was: spr▅⅓ */().spr_u2026_).spr_u2031_ != BackgroundType.NONE) {
               a = axx;
            }
         } else {
            a = ax;
         }
      }

      new SlideBackground(this).spr_u2500__u2153_/* $VF was: spr─⅓ */(a);
      return a;
   }

   public sprpyq spr_u2528__u2587_/* $VF was: spr┨▇ */() {
      return spr_u00A7_;
   }

   public void spr_uFE34__u2154_/* $VF was: spr︴⅔ */(long i) {
      this.spr_u2020_ = i;
   }

   public void spr_u2540__u2153_/* $VF was: spr╀⅓ */(TextStyle textstyle) {
      Iterator iterator = this.spr_u2556__u322D__u20DF_/* $VF was: spr╖㈭⃟ */().iterator();

      label30:
      while (true) {
         Iterator iterator1 = iterator;

         while (iterator1.hasNext()) {
            sprenr a;
            if ((a = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((Shape)iterator.next(), sprenr.class)) == null
               || a.getTextFrame() == null
               || a.isPlaceholder()
                  && ((sprmdca)sprxbca.spr_u2243_.spr_u2580__u2521_/* $VF was: spr▀┡ */(a.getPlaceholder().getType())).spr_u2540_/* $VF was: spr╀ */()
                     != sprmdca.spr_u2018_.spr_u2540_/* $VF was: spr╀ */()) {
               continue label30;
            }

            if (a.spr_u2510__u253F_/* $VF was: spr┐┿ */().length > 0) {
               iterator1 = iterator;
            } else {
               spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a.getTextFrame(), sprxbca.class)
                  .spr_u222D_
                  .spr_u2504__u3028_/* $VF was: spr┄〨 */(textstyle, this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2159__u2583_/* $VF was: spr⅙▃ */());
               iterator1 = iterator;
            }
         }

         return;
      }
   }
}
