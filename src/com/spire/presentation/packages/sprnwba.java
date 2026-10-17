package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.Comment;
import com.spire.presentation.Direction;
import com.spire.presentation.FileFormat;
import com.spire.presentation.GroupShape;
import com.spire.presentation.IAutoShape;
import com.spire.presentation.ICommentAuthor;
import com.spire.presentation.ILayout;
import com.spire.presentation.IShape;
import com.spire.presentation.ISlide;
import com.spire.presentation.ITextFrameProperties;
import com.spire.presentation.MasterTheme;
import com.spire.presentation.NotesSlide;
import com.spire.presentation.OleObject;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.PlaceholderEx;
import com.spire.presentation.PlaceholderSize;
import com.spire.presentation.PlaceholderType;
import com.spire.presentation.PortionEx;
import com.spire.presentation.PortionFormatEx;
import com.spire.presentation.Shape;
import com.spire.presentation.ShapeCollection;
import com.spire.presentation.ShapeType;
import com.spire.presentation.SlideBackground;
import com.spire.presentation.SlideColorScheme;
import com.spire.presentation.SlideLayoutType;
import com.spire.presentation.TextLineFormat;
import com.spire.presentation.Theme;
import com.spire.presentation.collections.SlideCollection;
import com.spire.presentation.drawing.BackgroundType;
import com.spire.presentation.drawing.EffectDag;
import com.spire.presentation.drawing.ExtensionList;
import com.spire.presentation.drawing.FillFormat;
import com.spire.presentation.drawing.FillFormatType;
import com.spire.presentation.drawing.FormatThreeD;
import com.spire.presentation.drawing.GraphicFrame;
import com.spire.presentation.drawing.animation.AnimationEffect;
import com.spire.presentation.drawing.animation.AnimationEffectType;
import java.awt.Color;
import java.awt.geom.Dimension2D;
import java.awt.geom.Point2D;
import java.awt.image.BufferedImage;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import javax.imageio.ImageIO;

public final class sprnwba extends ActiveSlide implements ISlide {
   public boolean spr_u233B_;
   private boolean spr_u224C_;
   private boolean spr_u232D_;
   private NotesSlide spr_u222E_;
   public boolean spr_u232C_;
   public static final String spr_u224B_ = "http://schemas.microsoft.com/office/powerpoint/2018/8/main";
   public float spr_u2042_;
   public spryfz spr_u2030_;
   private int spr_uFE3C_;
   private static final String spr_u2023_ = "http://schemas.microsoft.com/office/drawing/2013/main/command";
   public boolean spr_uFEFF__u2014_;
   private spredz spr_u00AC_;
   public sprlnca spr_uFE3B_;
   private static spralq spr_u203B_;
   public ArrayList spr_u00A7_;
   private sprzlca spr_u2046_;
   private static final String spr_u2122_ = "http://schemas.openxmlformats.org/officeDocument/2006/relationships/comments";
   public boolean spr_u2021_;
   public static spreoaa spr_u2022_;
   private static final String spr_u00AE_ = "http://schemas.microsoft.com/office/powerpoint/2013/main/command";
   public static final String spr_u00A9_ = "http://schemas.microsoft.com/office/2018/10/relationships/comments";
   public boolean spr_u2019_;
   public boolean spr_u2018_ = false;
   public ExtensionList spr_u00B6_ = new ExtensionList();
   public boolean spr_u201C_;
   private sprorr spr_u2020_;
   private spredz spr_u2026_;
   public sprzvy spr_u203C_;
   public float spr_u201D_;
   public sprpyq spr_u2031_;

   @Override
   public void setHidden(boolean i) {
      this.spr_u201C_ = !i;
   }

   public sprvkja spr_u25CD__u2153_/* $VF was: spr◍⅓ */(float f, float f1, boolean i) throws sprcqq {
      sprphja sprphja = this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2545__u2153_/* $VF was: spr╅⅓ */();
      return this.spr_u252C__u2153_/* $VF was: spr┬⅓ */(
         new sprlfja(
            (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * f),
            (int)sprrgga.spr_u2328__u203B__uFEFF__u2014_/* $VF was: spr⌨※﻿— */((int)sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * f1)
         ),
         (boolean)i
      );
   }

   @Override
   public void saveToFile(String s, FileFormat fileformat) throws Exception {
      this.getPresentation().getSlides().spr_u203C_ = new sprwvn();

      int a;
      for (int k = a = this.getPresentation().getSlides().spr_u2026_.size() - 1; k >= 0; k = --a) {
         ISlide islide = (ISlide)this.getPresentation().getSlides().spr_u2026_.get(a);
         this.getPresentation().getSlides().spr_u203C_.add(islide);
         if (islide.getSlideID() != this.getSlideID()) {
            this.getPresentation().getSlides().spr_u2026_.removeAt(a);
         }
      }

      this.getPresentation().saveToFile(s, fileformat);
      this.getPresentation().getSlides().spr_u2026_.clear();

      for (int j = a = this.getPresentation().getSlides().spr_u203C_.size() - 1; j >= 0; j = a) {
         ISlide islide1 = (ISlide)this.getPresentation().getSlides().spr_u203C_.get(a);
         SlideCollection slidecollection = this.getPresentation().getSlides();
         a--;
         slidecollection.spr_u2026_.add(islide1);
      }
   }

   @Override
   public void spr_u2102__u00B6_/* $VF was: sprℂ¶ */(sprmrz sprmrz, spralq spralq, int[] aint) throws IOException {
      sprphja a = this.getPresentation().getSlideSize().spr_u2545__u2153_/* $VF was: spr╅⅓ */();
      spralq spralqx = this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2020_;
      sprvkja sprvkja = new sprvkja((int)a.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), (int)a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 2498570);
      sprpdja ax = new sprpdja();
      sprvkja.spr_u2154__u233A__uFEFF__u2014_/* $VF was: spr⅔⌺﻿— */(ax, sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */());
      sprvkja.spr_u215F__u2517_/* $VF was: spr⅟┗ */(96.0F, 96.0F);
      sprwsz axx;
      (axx = new sprwsz((int)a.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), (int)a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 96.0F, 96.0F, false)).spr_u00A7_ = true;
      axx.spr_u2513__u25A0_/* $VF was: spr┓■ */(
         new sprgeja(-1.0F, -1.0F, a.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + 2.0F, a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + 2.0F),
         null,
         new sprybba(sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(Color.WHITE))
      );
      sprjhca sprjhca = new sprjhca();
      spraeca axxx = new spraeca(this, spralqx, sprjhca, axx);
      sprwvn axxxx;
      this.spr_u224C_ = (axxxx = this.getTimeline().getMainSequence().spr_uFE3B_).size() > 0;

      try {
         this.spr_u2326__u2153_/* $VF was: spr⌦⅓ */(axx, new sprduz(), spralqx, sprjhca);
      } catch (Exception exception1) {
         exception1.printStackTrace();
      }

      sprjjr axxxxx;
      (axxxxx = new sprjjr()).spr_u233E__u2540_/* $VF was: spr⌾╀ */(new sprxqr(sproxq.spr_u2020_));
      sprwvn sprwvnx = new sprwvn();
      float f = 0.0F;

      int axxxxxx;
      for (int l1 = axxxxxx = 0; l1 < axxxx.size(); l1 = ++axxxxxx) {
         AnimationEffect axxxxxxx;
         AnimationEffect animationeffect1;
         label283: {
            label282:
            if ((axxxxxxx = (AnimationEffect)axxxx.get(axxxxxx)).getAnimationEffectType() == AnimationEffectType.MEDIA_PLAY) {
               sprzwba sprzwba = (sprzwba)axxxxxxx.spr_u203C_;

               try {
                  String s = new StringBuilder()
                     .insert(0, sprmrz.spr_u322B__u20E1__u25A0_/* $VF was: spr㈫⃡■ */())
                     .append(this.getSlideNumber())
                     .append(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */(":\u001cdE"))
                     .toString();
                  String axxxxxxxx = new StringBuilder()
                     .insert(0, sprmrz.spr_u322B__u20E1__u25A0_/* $VF was: spr㈫⃡■ */())
                     .append(this.getSlideNumber())
                     .append(System.getProperty(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b(\u0002$@2\u000b1\u000f3\u000f5\u00013")))
                     .toString();
                  sprsyia.spr_u3181__u2326__uFEFF__u2014_/* $VF was: sprㆁ⌦﻿— */(axxxxxxxx);
                  sprzwba.getEmbeddedVideoData().saveToFile(s);
                  sprlkr.spr_u251D__u2540_/* $VF was: spr┝╀ */(s, axxxxxxxx, "png", sprmrz);
               } catch (Exception exception2) {
                  exception2.printStackTrace();
                  break label282;
               }

               animationeffect1 = axxxxxxx;
               break label283;
            }

            animationeffect1 = axxxxxxx;
         }

         float f1;
         label307: {
            if (animationeffect1.spr_u203B_ != null) {
               while (++axxxxxx < axxxx.size()) {
                  if (((AnimationEffect)axxxx.get(axxxxxx)).spr_u203C_ != axxxxxxx.spr_u203C_) {
                     f1 = f;
                     axxxxxx--;
                     break label307;
                  }
               }
            }

            f1 = f;
         }

         f = f1 + axxxxxxx.spr_u2013_.spr_u201D_;
         sprwvnx.add(axxxxxxx.spr_u203C_);

         try {
            axxxxxxx.spr_u203C_.spr_u2156__u253E_/* $VF was: spr⅖┾ */(axxxxxxx);
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      ShapeCollection shapecollection = this.getShapes();
      sprxqr sprxqr = null;

      for (Object shapeObject : shapecollection) {
         Shape shape1 = (Shape)shapeObject;
         if (sprwvnx.contains(shape1)) {
            if (sprxqr != null) {
               axxxxx.spr_u233E__u2540_/* $VF was: spr⌾╀ */(sprxqr);
            }

            sprxqr = new sprxqr(shape1.spr_u00A7__u253F_/* $VF was: spr§┿ */().spr_u2031_);
            sprxqr.spr_u2505__u2541_/* $VF was: spr┅╁ */(shape1);
            axxxxx.spr_u233E__u2540_/* $VF was: spr⌾╀ */(sprxqr);
            sprxqr = null;
         } else {
            sprxqr = sprxqr != null ? sprxqr : new sprxqr(sproxq.spr_u2020_);
            sprxqr.spr_u2505__u2541_/* $VF was: spr┅╁ */(shape1);
         }
      }

      if (sprxqr != null) {
         axxxxx.spr_u233E__u2540_/* $VF was: spr⌾╀ */(sprxqr);
      }

      axxxxx.spr_u252F__u2540_/* $VF was: spr┯╀ */(axx, axxx, sprvkja);
      this.spr_u2243__u2153_/* $VF was: spr≃⅓ */();
      if (this.spr_u2020_ != null) {
         BufferedImage bufferedimage = null;
         if (aint[0] != 0) {
            bufferedimage = (BufferedImage)spralq.spr_u2447__u00A9_/* $VF was: spr⑇© */(aint[0] - 1);
         }

         this.spr_u2020_.spr_u2501__u2541_/* $VF was: spr━╁ */(axxxxx, bufferedimage, sprmrz, aint);
      }

      int l;
      this.spr_uFE3C_ = (int)(
         (
               (l = this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2023__u2155_/* $VF was: spr‣⅕ */().spr_u2550__u2540_/* $VF was: spr═╀ */() * sprmrz.spr_u2543__u2541_/* $VF was: spr╃╁ */())
                  - f * sprmrz.spr_u2543__u2541_/* $VF was: spr╃╁ */()
            )
            / (sprwvnx.size() + 1)
      );
      if (this.spr_u224C_) {
         Iterator iterator;
         Iterator iterator1 = iterator = sprwvnx.iterator();

         while (iterator1.hasNext()) {
            Shape axxxxxxx = (Shape)iterator.next();
            iterator1 = iterator;
            this.spr_u258E__u2153_/* $VF was: spr▎⅓ */(axxxxx, axxxxxxx, sprmrz, aint);
         }
      }

      BufferedImage bufferedimage1;
      sprnwba sprnwba;
      if (this.spr_u224C_) {
         bufferedimage1 = axxxxx.spr_u322E__u20DE__uFEFF__u2014_/* $VF was: spr㈮⃞﻿— */().get(0).spr_u2523__u00A7_/* $VF was: spr┣§ */();
         sprnwba = this;
      } else {
         bufferedimage1 = axxxxx.spr_u215F__u2540_/* $VF was: spr⅟╀ */();
         sprnwba = this;
      }

      int i1 = sprnwba.spr_u2020_ != null ? (int)(this.spr_u2020_.spr_u203C_ / 1000L) * sprmrz.spr_u2543__u2541_/* $VF was: spr╃╁ */() : 0;
      int j1 = Math.max(l - aint[1] + i1, 0);
      String s4 = new StringBuilder().insert(0, sprmrz.spr_u322B__u20E1__u25A0_/* $VF was: spr㈫⃡■ */()).append("slide_%03d_frame_%05d.png").toString();
      Object[] aobject = new Object[2];
      boolean flag1 = true;
      aobject[0] = aint[0];
      aobject[1] = Integer.valueOf((int)(aint[1]++));
      String s2 = String.format(s4, aobject);

      try {
         ImageIO.write(bufferedimage1, "png", new File(s2));
      } catch (IOException ioexception) {
         ioexception.printStackTrace();
      }

      byte[] abyte1 = new byte[8192];
      boolean flag = true;
      byte[] abyte = abyte1;

      int axxxxxxx;
      for (int k1 = axxxxxxx = 0; k1 < j1; k1 = ++axxxxxxx) {
         BufferedInputStream bufferedinputstream = null;
         BufferedOutputStream bufferedoutputstream = null;

         try {
            bufferedinputstream = new BufferedInputStream(new FileInputStream(s2));
            String s5 = new StringBuilder().insert(0, sprmrz.spr_u322B__u20E1__u25A0_/* $VF was: spr㈫⃡■ */()).append("slide_%03d_frame_%05d.png").toString();
            aobject = new Object[2];
            flag1 = true;
            aobject[0] = aint[0];
            aobject[1] = Integer.valueOf((int)(aint[1]++));
            String s3 = String.format(s5, aobject);
            bufferedoutputstream = new BufferedOutputStream(new FileOutputStream(s3));
            BufferedInputStream bufferedinputstream1 = bufferedinputstream;

            int k;
            while ((k = bufferedinputstream1.read(abyte)) != -1) {
               bufferedinputstream1 = bufferedinputstream;
               bufferedoutputstream.write(abyte, 0, k);
            }

            bufferedoutputstream.flush();
         } catch (FileNotFoundException filenotfoundexception) {
            filenotfoundexception.printStackTrace();
         } catch (IOException ioexception1) {
            ioexception1.printStackTrace();
         } finally {
            if (bufferedoutputstream != null) {
               bufferedoutputstream.close();
            }

            if (bufferedinputstream != null) {
               bufferedinputstream.close();
            }
         }
      }
   }

   public int spr_u2553__u2153_/* $VF was: spr╓⅓ */() {
      return this.getSlideNumber() + this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2526_ - 1;
   }

   public void spr_u2122__u2153_/* $VF was: spr™⅓ */(sprbkz sprbkz, sprcjz sprcjz) throws sprcqq {
      Iterator iterator = this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2511__u322E__u20DE_/* $VF was: spr┑㈮⃞ */().iterator();

      label37:
      while (iterator.hasNext()) {
         sprwmca a;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (sprwmca)iterator.next()).getTheme().getName(), sprbkz.spr_u2530__u2594_/* $VF was: spr┰▔ */())) {
            Iterator iterator1 = a.spr_u224C__u2155_/* $VF was: spr≌⅕ */().iterator();

            while (iterator1.hasNext()) {
               sprzlca ax;
               if ((ax = (sprzlca)iterator1.next()).getLayoutType() == SlideLayoutType.BLANK) {
                  this.spr_u2046_ = ax;
                  break label37;
               }
            }
            break;
         }
      }

      this.spr_u232C_ = sprbkz.spr_u2155__u2516_/* $VF was: spr⅕┖ */().spr_u2530__u2593_/* $VF was: spr┰▓ */().spr_u2046__u2595_/* $VF was: spr⁆▕ */();

      sprnwba sprnwba;
      label23: {
         try {
            this.spr_u2588__u2153_/* $VF was: spr█⅓ */(sprbkz, sprcjz);
         } catch (Exception exception) {
            sprnwba = this;
            exception.printStackTrace();
            break label23;
         }

         sprnwba = this;
      }

      ((ActiveSlide)sprnwba).spr_u2031_ = new sprfica(this);
   }

   @Override
   public long getMasterSlideID() {
      return this.spr_u2585__u2153_/* $VF was: spr▅⅓ */().getSlideID();
   }

   @Override
   public void deleteComment(ICommentAuthor icommentauthor) {
      this.deleteComment(icommentauthor, null);
   }

   public sprnwba(sprrbca sprrbca, sprgly sprgly, sprtxba sprtxba, sprgoca[] asprgoca) throws sprcqq {
      this(sprrbca);

      try {
         this.spr_u253D__u2153_/* $VF was: spr┽⅓ */(sprgly, sprtxba, asprgoca);
      } catch (sprpvaa sprpvaa) {
         sprpvaa.printStackTrace();
      }
   }

   public sprnwba(sprrbca sprrbca, sprzxy sprzxy, sprtyba sprtyba) throws Exception {
      super(sprrbca, sprzxy, sprtyba);
      this.spr_u00A7_ = new ArrayList();
      this.spr_uFE3B_ = new sprlnca(this);
      this.spr_u06E9__u2154_/* $VF was: spr۩⅔ */(sprzxy);
   }

   @Override
   public sprpyq spr_u2528__u2587_/* $VF was: spr┨▇ */() {
      if (this.spr_u2031_ != null) {
         return this.spr_u2031_;
      } else {
         return this.spr_u2046_ != null ? this.spr_u2046_.spr_u2528__u2587_/* $VF was: spr┨▇ */() : super.spr_u2528__u2587_/* $VF was: spr┨▇ */();
      }
   }

   @Override
   public void deleteComment(ICommentAuthor icommentauthor, String s) {
      Comment[] a;
      if ((a = this.getComments(icommentauthor, s)) != null && a.length > 0) {
         Comment[] ax = a;
         int i = a.length;

         int axx;
         for (int k = axx = 0; k < i; k = axx) {
            Comment axxx = ax[axx];
            axx++;
            this.deleteComment(axxx);
         }
      }
   }

   @Override
   public void applyTheme(SlideColorScheme slidecolorscheme) {
      this.spr_uFE3B_.spr_u2519__u2156_/* $VF was: spr┙⅖ */().spr_u2507__u253B_/* $VF was: spr┇┻ */(slidecolorscheme.getColorScheme());
      if (this.spr_u2031_ == null && slidecolorscheme.spr_u2528__u2587_/* $VF was: spr┨▇ */() != null) {
         this.spr_u2031_ = new sprpyq();
      }

      if (this.spr_u2031_ != null) {
         this.spr_u2031_.spr_u2578__u253A_/* $VF was: spr╸┺ */(slidecolorscheme.spr_u2528__u2587_/* $VF was: spr┨▇ */());
      }
   }

   public sprzlca spr_u250D__u2153_/* $VF was: spr┍⅓ */() {
      return this.spr_u2046_;
   }

   @Override
   public void setTitle(String s) {
      try {
         int i = 0;

         int a;
         for (int k = a = 0; k < this.getShapes().getCount(); k = ++a) {
            if (this.getShapes().get(a).getPlaceholder() != null
               && (
                  this.getShapes().get(a).getPlaceholder().getType() == PlaceholderType.TITLE
                     || this.getShapes().get(a).getPlaceholder().getType() == PlaceholderType.CENTERED_TITLE
               )) {
               ((sprenr)this.getShapes().get(a)).getTextFrame().setText(s);
               i = 1;
            }
         }

         if (i == 0) {
            float f3 = (float)this.getPresentation().getSlideSize().getSize().getWidth() / 20.0F;
            float ax = (float)this.getPresentation().getSlideSize().getSize().getHeight() / 25.0F;
            float axx = (float)this.getPresentation().getSlideSize().getSize().getWidth() / 10.0F * 9.0F;
            float axxx = (float)this.getPresentation().getSlideSize().getSize().getHeight() / 6.0F;
            this.getShapes().spr_u00AC__u2154_/* $VF was: spr¬⅔ */(0, ShapeType.RECTANGLE, new sprgeja(f3, ax, axx, axxx));
            sprenr sprenr = (sprenr)this.getShapes().get(0);
            PlaceholderEx axxxx = new PlaceholderEx();
            axxxx.spr_u222D__u2156_/* $VF was: spr∭⅖ */(PlaceholderType.TITLE);
            axxxx.spr_u25CF__u2155_/* $VF was: spr●⅕ */(PlaceholderSize.FULL);
            axxxx.spr_u2042__u2157_/* $VF was: spr⁂⅗ */(Direction.HORIZONTAL);
            sprenr.spr_u2159__u253E_/* $VF was: spr⅙┾ */(axxxx);
            sprenr.getTextFrame().setText(s);
            sprenr.getTextFrame().getParagraphs().get(0).getTextRanges().get(0).getFormat().getFill().setFillType(FillFormatType.SOLID);
            sprenr.getTextFrame().getParagraphs().get(0).getTextRanges().get(0).getFormat().getFill().spr_u203C_.setColor(Color.BLACK);
            sprenr.getFill().setFillType(FillFormatType.NONE);
            sprenr.getLine().setFillType(FillFormatType.NONE);
            return;
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   @Override
   public Comment[] getComments(ICommentAuthor icommentauthor, String s) {
      if (icommentauthor == null && sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         return (Comment[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */(this.spr_u00A7_, Comment.class);
      }

      ArrayList arraylist = new ArrayList();
      Iterator iterator = this.spr_u00A7_.iterator();

      while (iterator.hasNext()) {
         Comment a;
         if ((a = (Comment)iterator.next()).spr_u2555__u2509_/* $VF was: spr╕┉ */() == icommentauthor && sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
            sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, a);
         } else if (icommentauthor == null && s.equals(a.getText())) {
            sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, a);
         } else if (a.spr_u2555__u2509_/* $VF was: spr╕┉ */() == icommentauthor && s.equals(a.getText())) {
            sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(arraylist, a);
         }
      }

      return (Comment[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */(arraylist, Comment.class);
   }

   @Override
   public Comment[] getComments() {
      return (Comment[])sprovja.spr_u2509__u2444__uFEFF__u2014_/* $VF was: spr┉⑄﻿— */(this.spr_u00A7_, Comment.class);
   }

   @Override
   public NotesSlide getNotesSlide() {
      return this.spr_u222E_;
   }

   @Override
   public ActiveSlide[] spr_u2327__u2154_/* $VF was: spr⌧⅔ */() {
      if (this.spr_u2046_ == null) {
         return com.spire.presentation.ActiveSlide.spr_u232C_;
      } else if (this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */() == null) {
         ActiveSlide[] aactiveslide = new ActiveSlide[1];
         boolean flag = true;
         aactiveslide[0] = this.spr_u2046_;
         return aactiveslide;
      } else {
         ActiveSlide[] aactiveslide1 = new ActiveSlide[2];
         boolean flag1 = true;
         aactiveslide1[0] = this.spr_u2046_;
         aactiveslide1[1] = this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */();
         return aactiveslide1;
      }
   }

   @Override
   public Theme getTheme() {
      if (this.spr_uFE3B_ != null && !this.spr_uFE3B_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         sprofr sprofr = new sprofr(this.spr_u222F__u2026_/* $VF was: spr∯… */(), this.spr_uFE3B__u2154_/* $VF was: spr︻⅔ */());
         sprofr.spr_u2530__u253A_/* $VF was: spr┰┺ */(this.spr_uFE3B_);
         return sprofr;
      } else {
         return this.spr_uFE3B__u2154_/* $VF was: spr︻⅔ */();
      }
   }

   @Override
   public sprnxy spr_u25A7__u2153_/* $VF was: spr▧⅓ */() {
      try {
         return this.spr_u2505__u2153_/* $VF was: spr┅⅓ */(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u001e1\u001an\u001d-\u0007%\u000b2A2\u0002(\n$@9\u0003-"), true);
      } catch (Exception exception) {
         exception.printStackTrace();
         return null;
      }
   }

   public void spr_u21C7__u00AE_/* $VF was: spr⇇® */(sprruha sprruha, String s) {
      int a;
      for (int j = a = 0; j < this.getShapes().getCount(); j = a) {
         IShape ishape = this.getShapes().get(a);
         a++;
         ishape.spr_u21C7__u00AE_/* $VF was: spr⇇® */(sprruha, s);
      }
   }

   @Override
   public boolean getShowMasterShape() {
      return this.spr_u232C_;
   }

   @Override
   public byte[] saveToSVG() {
      this.getPresentation().spr_u2526__u2155_/* $VF was: spr┦⅕ */();
      sprphja sprphja = new sprphja(
         (float)sprnmp.spr_u2522__u2523_/* $VF was: spr┢┣ */(this.getPresentation().getSlideSize().getSize().getWidth(), 72.0),
         (float)sprnmp.spr_u2522__u2523_/* $VF was: spr┢┣ */(this.getPresentation().getSlideSize().getSize().getHeight(), 72.0)
      );
      spralq spralq = new spralq();
      sprjhca a;
      sprjhca sprjhcax = a = new sprjhca();
      sprjhcax.spr_u2018_ = true;
      spryaaa ax;
      sprjhcax.spr_u2026_ = (ax = new spryaaa()).spr_u2519__u25A1_/* $VF was: spr┙□ */();

      try {
         sprsqn sprsqn = new sprsqn(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
         sprmrn sprmrn = null;
         sprnwba sprnwba;
         if (this.getPresentation().getSaveToSvgOption().isConvertPictureUsingGraphicTag()) {
            sprnwba = this;
            sprmrn = this.spr_u2514__u2153_/* $VF was: spr└⅓ */(ax.spr_u2517__u25A0_/* $VF was: spr┗■ */(), ax, spralq, a, FileFormat.OFD);
         } else {
            sprnwba = this;
            sprmrn = this.spr_u2030__u2153_/* $VF was: spr‰⅓ */(ax.spr_u2517__u25A0_/* $VF was: spr┗■ */(), ax, spralq, a);
         }

         if (sprnwba.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2556__u2155_/* $VF was: spr╖⅕ */()) {
            sprsqn = new sprsqn(this.spr_u2042_, sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + this.spr_u201D_);
         }

         sprsqn.spr_u3181__u2509_/* $VF was: sprㆁ┉ */(sprmrn);
         spreen spreen = new sprpdja();
         spronn axx = new spronn(new sprolp());
         axx.spr_u2328__u2508_/* $VF was: spr⌨┈ */(true);
         axx.spr_u222E__u2508_/* $VF was: spr∮┈ */(false);
         sprlas axxx = new sprlas(spreen, axx);
         axxx.spr_u215A__u2507_/* $VF was: spr⅚┇ */();
         axxx.spr_u2580__u2507_/* $VF was: spr▀┇ */(sprsqn);
         axxx.spr_u322E__u20DE__u00AC_/* $VF was: spr㈮⃞¬ */();
         return sprmvo.spr_u25A2__u2516_/* $VF was: spr▢┖ */(spreen);
      } finally {
         Iterator axx;
         for (Iterator iterator1 = axx = spralq.spr_u2551__u00AC_/* $VF was: spr║¬ */().iterator(); iterator1.hasNext(); iterator1 = axx) {
            ((sprxt)axx.next()).dispose();
         }
      }
   }

   @Override
   public int getSlideNumber() {
      return this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u250A__u3181_/* $VF was: spr┊ㆁ */().indexOf(this) + 1;
   }

   @Override
   public BufferedImage saveAsImage(int i, int j, boolean k) throws sprcqq {
      return k
         ? this.spr_u203B__u2154_/* $VF was: spr※⅔ */(new sprlfja(i, j), false).spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */()
         : this.spr_u2109__u2153_/* $VF was: spr℉⅓ */(i, j).spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */();
   }

   @Override
   public void addComment(ICommentAuthor icommentauthor, String s, Point2D point2d, Date date) {
      this.spr_u233A__u2026_/* $VF was: spr⌺… */(icommentauthor, s, sprsuja.spr_u2550__u232E__uFEFF__u2014_/* $VF was: spr═⌮﻿— */(point2d), sprgtja.spr_u2021__u2444__uFEFF__u2014_/* $VF was: spr‡⑄﻿— */(date));
   }

   public sprmrn spr_u2030__u2153_/* $VF was: spr‰⅓ */(boolean i, sprkrz sprkrz, spralq spralq, sprjhca sprjhca) {
      return this.spr_u2514__u2153_/* $VF was: spr└⅓ */((boolean)i, sprkrz, spralq, sprjhca, FileFormat.AUTO);
   }

   @Override
   public void deleteComment(Comment comment) {
      comment.spr_u2555__u2509_/* $VF was: spr╕┉ */().getCommentsList().remove(comment);
      this.spr_u00A7_.remove(comment);
   }

   @Override
   public void setSlideNumber(int i) {
      this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u250A__u3181_/* $VF was: spr┊ㆁ */().spr_u2539__u3004_/* $VF was: spr┹〄 */(i - 1, this);
   }

   @Override
   public void ungroup(GroupShape groupshape) {
      if (groupshape.spr_u00AC_ == null) {
         throw new sprquha(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */(", \u001d$N\u0006\u001c.\u001b1=)\u000f1\u000ba- \u0000a\u0000.\u001aa;/\t3\u00014\u001e`"));
      }

      ShapeCollection a = groupshape.spr_u00AC_;
      int i = groupshape.spr_u00AC_.indexOf(groupshape);

      int ax;
      for (int k = ax = 0; k < groupshape.spr_u2019_.getCount(); k = ++ax) {
         Shape axx;
         Shape[] ashape = (axx = (Shape)groupshape.spr_u2019_.get(ax)).spr_u2510__u253F_/* $VF was: spr┐┿ */();
         GraphicFrame graphicframe = null;

         sprnwba sprnwbax;
         label35: {
            try {
               graphicframe = axx.spr_u246B__u253F_/* $VF was: spr⑫┿ */(ashape);
            } catch (Exception exception1) {
               sprnwbax = this;
               exception1.printStackTrace();
               break label35;
            }

            sprnwbax = this;
         }

         sprnwbax.spr_u201D__u2154_/* $VF was: spr”⅔ */(groupshape, axx);
         a.spr_u2542__u2539_/* $VF was: spr╂┹ */(i, axx);
         float f = 0.0F;
         float f1 = 0.0F;

         sprnwba sprnwba;
         label30: {
            try {
               f = this.getShapes().get(i).getWidth();
               f1 = this.getShapes().get(i).getHeight();
            } catch (Exception exception) {
               sprnwba = this;
               exception.printStackTrace();
               break label30;
            }

            sprnwba = this;
         }

         IShape ishape = sprnwba.getShapes().get(i);
         float f2 = graphicframe.getLeft();
         float f3 = graphicframe.getTop();
         boolean flag = graphicframe.isFlipX();
         boolean flag1 = graphicframe.isFlipY();
         i++;
         ishape.setFrame(new GraphicFrame(f2, f3, f, f1, flag, flag1, graphicframe.getRotation()));
      }

      a.remove(groupshape);
   }

   @Override
   public void getReplaceAndFormatText(String s, String s1, PortionFormatEx portionformatex) {
      if (s == null || s1 == null) {
         throw new sprquha(
            sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "y\u0010`\u0012|\u0014p\"`\u0003}\u001fsQu\u001fpQz\u0014c'u\u001da\u00144\u0012u\u001f4\u001f{\u00054\u0013qQz\u0004x\u001d"
            )
         );
      }

      if (!s.equals("")) {
         if (portionformatex == null) {
            this.spr_u251E__u2153_/* $VF was: spr┞⅓ */(s, s1, true);
         } else {
            int a;
            for (int j = a = 0; j < ((com.spire.presentation.ActiveSlide)this).spr_u232D_.getShapes().getCount(); j = a) {
               IShape ishape = ((com.spire.presentation.ActiveSlide)this).spr_u232D_.getShapes().get(a);
               a++;
               spr_u2538__u2153_/* $VF was: spr┸⅓ */(ishape, s, s1, portionformatex);
            }
         }
      }
   }

   @Override
   public void replaceAllText(String s, String s1, boolean i) {
      this.spr_u00A7__u2154_/* $VF was: spr§⅔ */(s, s1, (boolean)i, true);
   }

   public sprmrn spr_u2242__u2153_/* $VF was: spr≂⅓ */(sprkrz sprkrz, spralq spralq, sprjhca sprjhca) {
      return this.spr_u2030__u2153_/* $VF was: spr‰⅓ */(true, sprkrz, spralq, sprjhca);
   }

   public sprgmja spr_u2109__u2153_/* $VF was: spr℉⅓ */(int i, int j) throws sprcqq {
      return this.spr_u2153__u3028_/* $VF was: spr⅓〨 */(new sprlfja(i, j));
   }

   public void spr_u257F__u2153_/* $VF was: spr╿⅓ */(sprzlca sprzlca) throws Exception {
      this.spr_u2018__u2153_/* $VF was: spr‘⅓ */(sprzlca);
      this.spr_u06E9__u2153_/* $VF was: spr۩⅓ */();
      this.spr_u2021__u2153_/* $VF was: spr‡⅓ */();
      this.spr_u2046_ = sprzlca;
      this.spr_u2019__u2153_/* $VF was: spr’⅓ */();
      this.spr_u2535__u2153_/* $VF was: spr┵⅓ */();
   }

   public PortionEx spr_u2046__u2154_/* $VF was: spr⁆⅔ */(String s, IShape ishape) throws Exception {
      if (ishape instanceof sprenr) {
         PortionEx a;
         if ((a = this.spr_u2554__u2153_/* $VF was: spr╔⅓ */(s, ((sprenr)ishape).getTextFrame())) != null) {
            return a;
         }
      } else if (ishape instanceof sprdgca) {
         sprdgca sprdgca = (sprdgca)ishape;

         int a;
         int ax;
         for (int l = a = 0; l < sprdgca.getTableRows().getCount(); l = ++a) {
            for (int k = ax = 0; k < sprdgca.getColumnsList().getCount(); k = ++ax) {
               PortionEx axx;
               if ((axx = this.spr_u2554__u2153_/* $VF was: spr╔⅓ */(s, sprdgca.get(ax, a).getTextFrame())) != null) {
                  return axx;
               }
            }
         }
      }

      return null;
   }

   public sprgmja spr_u224C__u2153_/* $VF was: spr≌⅓ */() throws sprcqq {
      sprphja a = this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2545__u2153_/* $VF was: spr╅⅓ */();
      return this.spr_u2153__u3028_/* $VF was: spr⅓〨 */(new sprlfja((int)a.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), (int)a.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));
   }

   @Override
   public BufferedImage saveAsImage() throws sprcqq {
      return this.spr_u224C__u2153_/* $VF was: spr≌⅓ */().spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */();
   }

   @Override
   public void spr_u232C__u2153_/* $VF was: spr⌬⅓ */(sprdpz sprdpz) throws Exception {
      sprnwba sprnwba;
      label141: {
         label140:
         if (sprcxba.spr_u2031_ && !this.spr_u2018_) {
            IAutoShape iautoshape = null;

            try {
               IAutoShape iautoshape1 = this.getShapes().spr_u2103__u2153_/* $VF was: spr℃⅓ */(ShapeType.RECTANGLE, new sprgeja(10.0F, 20.0F, 550.0F, 20.0F));
               iautoshape1.getLocking().setResizeProtection(true);
               iautoshape1.getLocking().setPositionProtection(true);
               iautoshape1.getLocking().setSelectionProtection(true);
               iautoshape1.getLocking().setTextEditingProtection(true);
               iautoshape1.getShapeStyle().getLineColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(Color.WHITE));
               iautoshape1.getFill().setFillType(FillFormatType.NONE);
               iautoshape1.appendTextFrame(sprsyy.spr_u00B6_[0]);
               PortionEx portionex = iautoshape1.getTextFrame().getTextRange();
               portionex.setFontHeight(16.0F);
               portionex.getFill().setFillType(FillFormatType.SOLID);
               portionex.getFill().getSolidColor().spr_u25A9__u00A7_/* $VF was: spr▩§ */(sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(Color.RED));
            } catch (Exception exception) {
               exception.printStackTrace();
               break label140;
            }

            sprnwba = this;
            break label141;
         }

         sprnwba = this;
      }

      sprnwba.spr_u2505__u2153_/* $VF was: spr┅⅓ */(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("n\u001e1\u001an\u001d-\u0007%\u000b2A2\u0002(\n$@9\u0003-"), true);
      this.spr_u203B__u2591_/* $VF was: spr※░ */()
         .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
         .spr_u2444__u2590_/* $VF was: spr⑄▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideLayout");
      if (this.spr_u250D__u2153_/* $VF was: spr┍⅓ */() != null) {
         this.spr_u203B__u2591_/* $VF was: spr※░ */()
            .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
            .spr_u2533__u2590_/* $VF was: spr┳▐ */(
               "http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideLayout",
               this.spr_u250D__u2153_/* $VF was: spr┍⅓ */().spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_
            );
      }

      this.spr_u203B__u2591_/* $VF was: spr※░ */()
         .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
         .spr_u2444__u2590_/* $VF was: spr⑄▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/notesSlide");
      if (this.getNotesSlide() != null) {
         this.getNotesSlide().spr_u232C__u2153_/* $VF was: spr⌬⅓ */(sprdpz);
         this.spr_u203B__u2591_/* $VF was: spr※░ */()
            .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
            .spr_u2533__u2590_/* $VF was: spr┳▐ */(
               "http://schemas.openxmlformats.org/officeDocument/2006/relationships/notesSlide", this.getNotesSlide().spr_u203B__u2591_/* $VF was: spr※░ */().spr_u00AE_.spr_u2018_
            );
      }

      this.getTimeline().spr_u2557__u2539_/* $VF was: spr╗┹ */(super.spr_u2042_);
      this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u2444__u2590_/* $VF was: spr⑄▐ */("http://schemas.microsoft.com/office/2007/relationships/media");
      super.spr_u232C__u2153_/* $VF was: spr⌬⅓ */(sprdpz);
      sprhfr sprhfrxx = this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2532__u253B_/* $VF was: spr┲┻ */(sprzxy.spr_u2031_, "http://schemas.openxmlformats.org/presentationml/2006/main");
      super.spr_u2042_.spr_u201D__u253A_/* $VF was: spr”┺ */(this.spr_u2556__u322D__u20DF_/* $VF was: spr╖㈭⃟ */());
      this.spr_u224B__u2154_/* $VF was: spr≋⅔ */();
      this.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfrxx);
      sprphja a = this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */();
      if (this.spr_u00A7_.size() == 0) {
         this.spr_u203B__u2591_/* $VF was: spr※░ */()
            .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
            .spr_u2444__u2590_/* $VF was: spr⑄▐ */(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("w\u001ey\u001cq\u001f`\u0002"));
      } else {
         String s = "http://schemas.openxmlformats.org/presentationml/2006/main";
         int ax;
         int j = ax = 0;

         while (true) {
            if (j >= this.spr_u00A7_.size()) {
               sprnwba = this;
               break;
            }

            if (((Comment)this.spr_u00A7_.get(ax)).spr_u00B6_) {
               s = "http://schemas.microsoft.com/office/powerpoint/2018/8/main";
               sprnwba = this;
               break;
            }

            j = ++ax;
         }

         if (sprnwba.spr_u2030_ == null) {
            this.spr_u2030_ = this.spr_u203B__u2591_/* $VF was: spr※░ */()
               .spr_u2046_
               .spr_u2013__u2592_/* $VF was: spr–▒ */(
                  "application/vnd.openxmlformats-officedocument.presentationml.comments+xml",
                  sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0000$\u0019\u0002\u0001,\u0003$\u00005"),
                  "xml"
               );
            this.spr_u2030_.spr_u00B6_ = new sprkez(this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2046_);
            this.spr_u2030_.spr_u00B6_.spr_u00AE_ = this.spr_u2030_;
            this.spr_u2030_
               .spr_u00B6_
               .spr_u224B__u253B_/* $VF was: spr≋┻ */(
                  new StringBuilder()
                     .insert(
                        0,
                        sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                           "M+\ty\u001d4\u0007q\u0003g\u0018{\u001f)S%_$S4\u0014z\u0012{\u0015}\u001fsL6$@79I6Qg\u0005u\u001fp\u0010x\u001ez\u0014)Sm\u0014gS+O(\u0001.\u0012y=g\u00054\ty\u001dz\u0002.\u0010)S|\u0005`\u0001.^;\u0002w\u0019q\u001cu\u0002:\u001ed\u0014z\ty\u001dr\u001ef\u001cu\u0005g_{\u0003s^p\u0003u\u0006}\u001fs\u001cx^&A$G;\u001cu\u0018zS4\ty\u001dz\u0002.\u0003)S|\u0005`\u0001.^;\u0002w\u0019q\u001cu\u0002:\u001ed\u0014z\ty\u001dr\u001ef\u001cu\u0005g_{\u0003s^{\u0017r\u0018w\u0014P\u001ew\u0004y\u0014z\u0005;C$A\"^f\u0014x\u0010`\u0018{\u001fg\u0019}\u0001gS4\ty\u001dz\u0002.\u0001)S"
                        )
                     )
                     .append(s)
                     .append(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("cA\u007f"))
                     .toString()
               );
         }

         sprhfr sprhfrx;
         sprhfr commentRoot_slot5 = sprhfrx = this.spr_u2030_.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */();
         String axx = commentRoot_slot5.spr_u25A0__u250E_/* $VF was: spr■┎ */();
         commentRoot_slot5.spr_u25A9__u250E_/* $VF was: spr▩┎ */();
         commentRoot_slot5.spr_uFE3C__u253B_/* $VF was: spr︼┻ */(
            sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("l\u001cx\u001fgKd@,I"), "http://schemas.microsoft.com/office/powerpoint/2018/8/main"
         );
         commentRoot_slot5.spr_uFE3C__u253B_/* $VF was: spr︼┻ */(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0003-\u00002T "), "http://schemas.openxmlformats.org/drawingml/2006/main");
         commentRoot_slot5.spr_uFE3C__u253B_/* $VF was: spr︼┻ */(
            sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\ty\u001dz\u0002.\u0003"), "http://schemas.openxmlformats.org/officeDocument/2006/relationships"
         );
         int axxx = 1;
         Iterator iterator = this.spr_u00A7_.iterator();

         while (iterator.hasNext()) {
            Comment axxxx;
            if ((axxxx = (Comment)iterator.next()).spr_u00B6_) {
               sprhfr axxxxx = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("cm", axx);
               axxxxx.spr_u250F__u253B_/* $VF was: spr┏┻ */("id", "", axxxx.spr_u00AC_);
               Comment comment1;
               if (axxxx.spr_u2555__u2509_/* $VF was: spr╕┉ */() != null) {
                  axxxxx.spr_u250F__u253B_/* $VF was: spr┏┻ */("authorId", "", ((sprjkca)axxxx.spr_u2555__u2509_/* $VF was: spr╕┉ */()).spr_u2019_);
                  comment1 = axxxx;
               } else {
                  axxxxx.spr_u250F__u253B_/* $VF was: spr┏┻ */("authorId", "", axxxx.spr_u2020_);
                  comment1 = axxxx;
               }

               if (!comment1.spr_u2021_.equals("")) {
                  axxxxx.spr_u250F__u253B_/* $VF was: spr┏┻ */("status", "", axxxx.spr_u2021_);
               }

               axxxxx.spr_u250F__u253B_/* $VF was: spr┏┻ */(
                  "created",
                  "",
                  axxxx.spr_u2121__u2157_/* $VF was: spr℡⅗ */()
                     .spr_u21C6__u2030_/* $VF was: spr⇆‰ */(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u00178\u0017l#\fC%\n\u0015&\tT,\u0003{\u001d2@'\b'"))
               );
               axxxxx.spr_u250F__u253B_/* $VF was: spr┏┻ */(
                  "startDate",
                  "",
                  axxxx.spr_u2121__u2157_/* $VF was: spr℡⅗ */()
                     .spr_u21C6__u2030_/* $VF was: spr⇆‰ */(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\bm\bm\\Y<9\u0015p%\\9.\u001cyKg\u0002:\u0017r\u0017"))
               );
               if (!axxxx.spr_uFE3B_.equals("")) {
                  axxxxx.spr_u250F__u253B_/* $VF was: spr┏┻ */("assignedTo", "", axxxx.spr_uFE3B_);
               }

               Comment comment2;
               label119: {
                  axxxxx.spr_u250F__u253B_/* $VF was: spr┏┻ */("title", "", axxxx.spr_u201D_.getText());
                  if (axxxx.spr_u2046_ != null) {
                     if (axxxxx.spr_u25D0__u253A_/* $VF was: spr◐┺ */() == axxxx.spr_u2046_.spr_u25D0__u253A_/* $VF was: spr◐┺ */()) {
                        comment2 = axxxx;
                        axxxxx.spr_u2554__u253B_/* $VF was: spr╔┻ */(axxxx.spr_u2046_);
                        break label119;
                     }

                     axxxxx.spr_u2554__u253B_/* $VF was: spr╔┻ */(axxxxx.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2026__u253B_/* $VF was: spr…┻ */(axxxx.spr_u2046_, true));
                  }

                  comment2 = axxxx;
               }

               Comment comment3;
               label113: {
                  if (comment2.spr_u2026_ != null) {
                     if (axxxxx.spr_u25D0__u253A_/* $VF was: spr◐┺ */() == axxxx.spr_u2026_.spr_u25D0__u253A_/* $VF was: spr◐┺ */()) {
                        comment3 = axxxx;
                        axxxxx.spr_u2554__u253B_/* $VF was: spr╔┻ */(axxxx.spr_u2026_);
                        break label113;
                     }

                     axxxxx.spr_u2554__u253B_/* $VF was: spr╔┻ */(axxxxx.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2026__u253B_/* $VF was: spr…┻ */(axxxx.spr_u2026_, true));
                  }

                  comment3 = axxxx;
               }

               Comment comment4;
               label107: {
                  if (comment3.spr_u203B_ != null) {
                     if (axxxxx.spr_u25D0__u253A_/* $VF was: spr◐┺ */() == axxxx.spr_u203B_.spr_u25D0__u253A_/* $VF was: spr◐┺ */()) {
                        comment4 = axxxx;
                        axxxxx.spr_u2554__u253B_/* $VF was: spr╔┻ */(axxxx.spr_u203B_);
                        break label107;
                     }

                     axxxxx.spr_u2554__u253B_/* $VF was: spr╔┻ */(axxxxx.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2026__u253B_/* $VF was: spr…┻ */(axxxx.spr_u203B_, true));
                  }

                  comment4 = axxxx;
               }

               if (comment4.spr_u25A6_/* $VF was: spr▦ */() != null) {
                  float f = 0.07972906F;
                  sprhfr axxxxxx = axxxxx.spr_u25A1__u253B_/* $VF was: spr□┻ */("pos", "http://schemas.microsoft.com/office/powerpoint/2018/8/main");
                  axxxxxx.spr_u2159__u253A_/* $VF was: spr⅙┺ */("x", "", axxxx.spr_u25A6_/* $VF was: spr▦ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * f);
                  axxxxxx.spr_u2159__u253A_/* $VF was: spr⅙┺ */("y", "", axxxx.spr_u25A6_/* $VF was: spr▦ */().spr_u3181_() * f);
               }

               Comment comment5;
               label100: {
                  if (axxxx.spr_u00AE_ != null) {
                     if (axxxxx.spr_u25D0__u253A_/* $VF was: spr◐┺ */() == axxxx.spr_u00AE_.spr_u25D0__u253A_/* $VF was: spr◐┺ */()) {
                        comment5 = axxxx;
                        axxxxx.spr_u2554__u253B_/* $VF was: spr╔┻ */(axxxx.spr_u00AE_);
                        break label100;
                     }

                     axxxxx.spr_u2554__u253B_/* $VF was: spr╔┻ */(axxxxx.spr_u25D0__u253A_/* $VF was: spr◐┺ */().spr_u2026__u253B_/* $VF was: spr…┻ */(axxxx.spr_u00AE_, true));
                  }

                  comment5 = axxxx;
               }

               ITextFrameProperties itextframeproperties;
               if ((itextframeproperties = comment5.spr_u201D_) instanceof sprxbca) {
                  ((sprxbca)itextframeproperties).spr_u25A6__u2539_/* $VF was: spr▦┹ */(axxxxx, "txBody", axx);
               }

               spredz[] aspredz1;
               Comment comment6;
               if ((
                     aspredz1 = this.spr_u203B__u2591_/* $VF was: spr※░ */()
                        .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                        .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.microsoft.com/office/2018/10/relationships/comments")
                  ).length
                  == 0) {
                  comment6 = axxxx;
                  this.spr_u203B__u2591_/* $VF was: spr※░ */()
                     .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                     .spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.microsoft.com/office/2018/10/relationships/comments", this.spr_u2030_.spr_u2018_);
               } else {
                  aspredz1[0].spr_u2326__u2542_/* $VF was: spr⌦╂ */(this.spr_u2030_.spr_u2018_);
                  comment6 = axxxx;
               }

               comment6.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(axxxxx);
            } else {
               sprhfr legacyComment_slot10 = null;
               legacyComment_slot10 = sprhfrx.spr_u25A1__u253B_/* $VF was: spr□┻ */("cm", axx);
               float f1 = 0.07972906F;
               sprhfr sprhfrxxx = null;
               sprhfrxxx = legacyComment_slot10.spr_u25A1__u253B_/* $VF was: spr□┻ */("pos", axx);
               sprhfrxxx.spr_u2159__u253A_/* $VF was: spr⅙┺ */("x", "", axxxx.spr_u25A6_/* $VF was: spr▦ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() * f1);
               sprhfrxxx.spr_u2159__u253A_/* $VF was: spr⅙┺ */("y", "", axxxx.spr_u25A6_/* $VF was: spr▦ */().spr_u3181_() * f1);
               sprhfrxxx = legacyComment_slot10.spr_u25A1__u253B_/* $VF was: spr□┻ */("text", axx);
               sprhfrxxx.spr_u2517__u253B_/* $VF was: spr┗┻ */(axxxx.getText());
               axxxx.spr_u2031_.spr_u2021__u2539_/* $VF was: spr‡┹ */(legacyComment_slot10);
               legacyComment_slot10.spr_u257C__u253A_/* $VF was: spr╼┺ */("authorId", "", axxxx.spr_u2555__u2509_/* $VF was: spr╕┉ */().getId() & 4294967295L);
               legacyComment_slot10.spr_u250F__u253B_/* $VF was: spr┏┻ */(
                  "dt",
                  "",
                  axxxx.spr_u2121__u2157_/* $VF was: spr℡⅗ */()
                     .spr_u21C6__u2030_/* $VF was: spr⇆‰ */(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("8\u00178\u0017l#\fC%\n\u0015&\tT,\u0003{\u001d2@'\b'"))
               );
               legacyComment_slot10.spr_u3027__u253B_/* $VF was: spr〧┻ */("idx", "", axxxx.spr_u00A7_);
               if (axxx != 0) {
                  spredz[] axxxxx;
                  if ((
                        axxxxx = this.spr_u203B__u2591_/* $VF was: spr※░ */()
                           .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                           .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/comments")
                     ).length
                     == 0) {
                     this.spr_u203B__u2591_/* $VF was: spr※░ */()
                        .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                        .spr_u2533__u2590_/* $VF was: spr┳▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/comments", this.spr_u2030_.spr_u2018_);
                  } else {
                     axxxxx[0].spr_u2326__u2542_/* $VF was: spr⌦╂ */(this.spr_u2030_.spr_u2018_);
                  }

                  axxx = 0;
               }
            }
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprvkja spr_u252C__u2153_/* $VF was: spr┬⅓ */(sprlfja sprlfja, boolean i) throws sprcqq {
      this.getPresentation().spr_u2526__u2155_/* $VF was: spr┦⅕ */();
      spralq spralq = this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2020_;
      sprvkja sprvkja;
      if (i) {
         sprvkja = new sprvkja(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 2498570);
      } else {
         sprvkja = new sprvkja(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 139273);
      }

      sprpdja sprpdja;
      sprpdja sprpdjax = sprpdja = new sprpdja();
      sprvkja.spr_u2154__u233A__uFEFF__u2014_/* $VF was: spr⅔⌺﻿— */(sprpdja, sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */());
      byte[] a = sprpdjax.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      sprvkja.spr_u215F__u2517_/* $VF was: spr⅟┗ */(96.0F, 96.0F);

      try {
         sprphja sprphja = this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2545__u2153_/* $VF was: spr╅⅓ */();
         sprwsz sprwsz = new sprwsz((int)sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), (int)sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 96.0F, 96.0F, false);
         boolean flag = false /* VF: Semaphore variable */;

         spralq spralqx;
         label184: {
            label183: {
               label182: {
                  label181: {
                     try {
                        flag = true;
                        sprwsz.spr_u00A7_ = true;
                        sprwsz.spr_u2513__u25A0_/* $VF was: spr┓■ */(
                           new sprgeja(-1.0F, -1.0F, sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + 2.0F, sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + 2.0F),
                           null,
                           new sprybba(sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(Color.WHITE))
                        );
                        sprjhca ax = new sprjhca();
                        int axx = 0;

                        int axxx;
                        for (int l = axxx = 0; l < this.getPresentation().getSlides().getCount(); l = ++axxx) {
                           if (this.getPresentation().getSlides().get(axxx) == this) {
                              axx = axxx;
                           }
                        }

                        if (sprcxba.spr_u215E__u3027_/* $VF was: spr⅞〧 */() && axx > 9) {
                           sprwsz = sprwsz;
                           this.spr_u2121__u2153_/* $VF was: spr℡⅓ */(sprwsz, spralq, ax);
                           flag = false;
                           break label182;
                        }

                        if (sprcxba.spr_u2031_ && axx > 9) {
                           sprwsz = sprwsz;
                           this.spr_u257D__u2153_/* $VF was: spr╽⅓ */(sprwsz, spralq, ax);
                           flag = false;
                           break label182;
                        }

                        this.spr_u2326__u2153_/* $VF was: spr⌦⅓ */(sprwsz, new sprduz(), spralq, ax);
                        flag = false;
                        break label181;
                     } catch (Exception exception) {
                        if (!this.spr_u2019_) {
                           exception.printStackTrace();
                           flag = false;
                        } else {
                           flag = false;
                        }
                     } finally {
                        if (flag) {
                           if (sprwsz != null) {
                              sprwsz.spr_u215D__u2122_/* $VF was: spr⅝™ */();
                           }
                        }
                     }

                     if (sprwsz != null) {
                        spralqx = spralq;
                        sprwsz.spr_u215D__u2122_/* $VF was: spr⅝™ */();
                        break label184;
                     }
                     break label183;
                  }

                  sprwsz = sprwsz;
               }

               if (sprwsz != null) {
                  spralqx = spralq;
                  sprwsz.spr_u215D__u2122_/* $VF was: spr⅝™ */();
                  break label184;
               }
            }

            spralqx = spralq;
         }

         spralqx.clear();
         sprcho sprcho = new sprcho(new sprolp());
         sprzyo sprzyo = new sprzyo(sprvkja);
         sprzyo.spr_u3020__u251A_/* $VF was: spr〠┚ */();
         sprzyo.spr_u2539__u2517_/* $VF was: spr┹┗ */();
         sprwsz.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u2595__u2508_/* $VF was: spr▕┈ */(new sprqgp());
         sprwsz.spr_u2510__u25A1_/* $VF was: spr┐□ */()
            .spr_u322B__u20E1__u00AC_/* $VF was: spr㈫⃡¬ */()
            .spr_u2539__u2520_/* $VF was: spr┹┠ */(
               (float)sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / sprwsz.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
               (float)sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / sprwsz.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            );
         sprcho.spr_u232E__u2519_/* $VF was: spr⌮┙ */(sprwsz.spr_u2510__u25A1_/* $VF was: spr┐□ */(), sprzyo);
         sprzyo.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         return sprvkja;
      } catch (sprcqq sprcqq) {
         throw sprcqq;
      } finally {
         ;
      }
   }

   static {
      String[] astring = new String[14];
      boolean flag = true;
      astring[0] = "audio";
      astring[1] = "chart";
      astring[2] = sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015}\u0010s\u0003u\u001cW\u001ex\u001ef\u0002");
      astring[3] = sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u0007 \t3\u000f,* \u001a ");
      astring[4] = sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015}\u0010s\u0003u\u001cX\u0010m\u001ea\u0005");
      astring[5] = sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("%\u0007 \t3\u000f,?4\u0007\"\u0005\u0012\u001a8\u0002$");
      astring[6] = "control";
      astring[7] = "oleObject";
      astring[8] = sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001u\u0012\u007f\u0010s\u0014");
      astring[9] = "hyperlink";
      astring[10] = "image";
      astring[11] = sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("2\u0002(\n$");
      astring[12] = "tags";
      astring[13] = "video";
      spr_u203B_ = sprpcz.spr_u2326__u2590_/* $VF was: spr⌦▐ */(astring);
   }

   public sprmrn spr_u2514__u2153_/* $VF was: spr└⅓ */(boolean i, sprkrz sprkrz, spralq spralq, sprjhca sprjhca, FileFormat fileformat) {
      sprwsz sprwsz = new sprwsz(
         (int)this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2539__u2589_/* $VF was: spr┹▉ */().getSize().getWidth(),
         (int)this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2539__u2589_/* $VF was: spr┹▉ */().getSize().getHeight(),
         72.0F,
         72.0F,
         (boolean)i
      );

      try {
         ((sprdtz)sprwsz).spr_u00A9_ = fileformat;
         if (fileformat == FileFormat.HTML) {
            sprwsz.spr_u00AC_ = this.getPresentation().getSaveToHtmlOption().isPureHtml();
         }

         int j = this.getPresentation().getSlides().indexOf(this);
         if (sprcxba.spr_u215E__u3027_/* $VF was: spr⅞〧 */() && j > 9) {
            this.spr_u2121__u2153_/* $VF was: spr℡⅓ */(sprwsz, spralq, sprjhca);
         } else if (sprcxba.spr_u2031_ && j > 9) {
            this.spr_u257D__u2153_/* $VF was: spr╽⅓ */(sprwsz, spralq, sprjhca);
         } else {
            if (this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2556__u2155_/* $VF was: spr╖⅕ */() && this.getNotesSlide() != null && this.getNotesSlide().spr_u232D_ != null) {
               spraeca spraeca = new spraeca(this, spralq, sprjhca, sprwsz);

               int a;
               for (int k1 = a = 0;
                  k1 < this.getNotesSlide().spr_u232D_.getShapes().getCount() && this.getNotesSlide().spr_u232D_.getShapes().get(a) instanceof sprenr;
                  k1 = ++a
               ) {
                  sprenr ax;
                  if ((ax = (sprenr)this.getNotesSlide().spr_u232D_.getShapes().get(a)).spr_u201C_ != null && !"‹#›".equals(ax.spr_u201C_.getText())) {
                     ax.spr_u2514__u253F_/* $VF was: spr└┿ */((float)this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2539__u2589_/* $VF was: spr┹▉ */().getSize().getHeight());
                     ax.spr_u25A0__u253F_/* $VF was: spr■┿ */(0.0F);
                     int axx = 1180;
                     ax.setWidth(1180);
                     this.spr_u2042_ = (float)this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2539__u2589_/* $VF was: spr┹▉ */().getSize().getWidth();
                     ax.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprwsz, spraeca);
                     spreoaa spreoaa = spr_u2022_;
                     sprsuja axxx = new sprsuja(ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), ax.spr_u3181_());
                     String[] astring = sprruha.spr_u25A0__u21C6__uFEFF__u2014_/* $VF was: spr■⇆﻿— */(ax.getTextFrame().getText(), "\r");
                     float f = 0.0F;

                     int axxxx;
                     for (k1 = axxxx = 0; k1 < astring.length; k1 = axxxx) {
                        sprphja axxxxx;
                        sprphja sprphjax = axxxxx = sprwsz.spr_u2120__u25A0_/* $VF was: spr℠■ */(astring[axxxx], axxx, spreoaa);
                        f = sprphjax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + 10.0F;
                        if (sprphjax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() > axx) {
                           int i1 = ax.getTextFrame().getText().length();
                           sprphja measuredPrefix_slot19 = new sprphja();
                           int axxxxxx;
                           k1 = axxxxxx = 0;

                           while (true) {
                              if (k1 >= i1) {
                                 break;
                              }

                              String s = ax.getTextFrame().getText().substring(0, i1 - axxxxxx);
                              if ((measuredPrefix_slot19 = sprwsz.spr_u2120__u25A0_/* $VF was: spr℠■ */(s, axxx, spreoaa)).spr_u222B__u00AC_/* $VF was: spr∫¬ */() <= axx) {
                                 break;
                              }

                              k1 = ++axxxxxx;
                           }

                           this.spr_u2042_ = measuredPrefix_slot19.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
                           f = (int)(
                                 axxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / measuredPrefix_slot19.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
                                    + (axxxxx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() % measuredPrefix_slot19.spr_u222B__u00AC_/* $VF was: spr∫¬ */() == 0.0F ? 0 : 1)
                              )
                              * (axxxxx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + 10.0F);
                        }

                        axxxx++;
                        this.spr_u201D_ += f;
                     }
                  }
               }
            }

            this.spr_u2326__u2153_/* $VF was: spr⌦⅓ */(sprwsz, sprkrz, spralq, sprjhca);
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }

      return sprwsz.spr_u2510__u25A1_/* $VF was: spr┐□ */();
   }

   public void spr_u2544__u2153_/* $VF was: spr╄⅓ */(boolean i) {
      this.spr_u232D_ = (boolean)i;
   }

   public int spr_u2154__u2153_/* $VF was: spr⅔⅓ */() {
      return this.spr_u00A7_.size();
   }

   @Override
   public void spr_u233A__u2026_/* $VF was: spr⌺… */(ICommentAuthor icommentauthor, String s, sprsuja sprsuja, sprgtja sprgtja) {
      if (icommentauthor == null) {
         throw new NullPointerException("author");
      }

      if (sprraia.spr_u2551__u2540_/* $VF was: spr║╀ */(s)) {
         throw new IllegalArgumentException(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005q\t`Qw\u0010z\u001f{\u00054\u0013qQq\u001cd\u0005m_"));
      }

      if (sprsuja == null) {
         throw new NullPointerException("position");
      }

      if (sprgtja == null) {
         throw new NullPointerException("dateTime");
      }

      Comment comment = new Comment(icommentauthor, s, this, sprsuja, sprgtja);
      this.addComment(comment);
   }

   public void spr_u257E__u2153_/* $VF was: spr╾⅓ */() throws sprcqq {
      if (this.spr_u2046_ != null) {
         try {
            this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u253D__u2154_/* $VF was: spr┽⅔ */().spr_u2513__u2156_/* $VF was: spr┓⅖ */(this, this.spr_u250D__u2153_/* $VF was: spr┍⅓ */());
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }
   }

   public void spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr sprhfr) throws Exception {
      sprhfr.spr_u2539__u253B_/* $VF was: spr┹┻ */();
      sprhfr.spr_u2554__u253B_/* $VF was: spr╔┻ */(this.spr_u25CF__u2153_/* $VF was: spr●⅓ */());
      sprpyq.spr_u00A7__u253B_/* $VF was: spr§┻ */(sprhfr, this.spr_u2031_);
      this.getSlideShowTransition().spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      super.spr_u2042_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      this.spr_u00B6_.spr_u2021__u2539_/* $VF was: spr‡┹ */(sprhfr);
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("show", "", this.spr_u201C_, true);
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("showMasterSp", "", this.spr_u232C_, true);
      sprhfr.spr_u258B__u253A_/* $VF was: spr▋┺ */("showMasterPhAnim", "", this.spr_u233B_, true);
      if (!this.spr_uFE3B_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
         this.spr_u203B__u2591_/* $VF was: spr※░ */()
            .spr_u2022_
            .spr_u2533__u2590_/* $VF was: spr┳▐ */(
               "http://schemas.openxmlformats.org/officeDocument/2006/relationships/themeOverride", this.spr_uFE3B_.spr_u232C__u2156_/* $VF was: spr⌬⅖ */()
            );
      } else {
         this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2022_.spr_u2444__u2590_/* $VF was: spr⑄▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/themeOverride");
      }
   }

   public sprnwba(sprrbca sprrbca) {
      super(sprrbca);
      this.spr_u00A7_ = new ArrayList();
      this.spr_uFE3B_ = new sprlnca(this);
   }

   public void spr_u3020__u3028_/* $VF was: spr〠〨 */(sprzlca sprzlca) {
      this.spr_u2018__u2153_/* $VF was: spr‘⅓ */(sprzlca);
      this.spr_u06E9__u2153_/* $VF was: spr۩⅓ */();
      this.spr_u2046_ = sprzlca;
      this.spr_u2535__u2153_/* $VF was: spr┵⅓ */();
   }

   public void spr_u2026__u2154_/* $VF was: spr…⅔ */(sprets sprets) {
      int a;
      for (int l = a = 0; l < sprets.spr_u251F__u2556_/* $VF was: spr┟╖ */().size(); l = ++a) {
         if (sprets.spr_u2031_.get(a) instanceof sprbfz) {
            int j = -1;
            int k = 0;
            sprbfz ax;
            String s = (ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprets.spr_u2031_.get(a), sprbfz.class)).spr_u2523__u00AC_/* $VF was: spr┣¬ */();
            float f = 0.07972906F;
            sprsuja axx = new sprsuja(
               ax.spr_u2120__u2500_/* $VF was: spr℠─ */().spr_u2556__u00AC_/* $VF was: spr╖¬ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() / 100 / f,
               ax.spr_u2120__u2500_/* $VF was: spr℠─ */().spr_u2556__u00AC_/* $VF was: spr╖¬ */().spr_u3181_() / 100 / f
            );
            sprgtja sprgtja = ax.spr_u2120__u2500_/* $VF was: spr℠─ */().spr_u2557__u2031_/* $VF was: spr╗‱ */();
            sprjkca sprjkca = null;

            for (Object author_slot12 : this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2530__u2155_/* $VF was: spr┰⅕ */()) {
               sprjkca sprjkcax = (sprjkca)author_slot12;
               if (ax.spr_u2555__u2509_/* $VF was: spr╕┉ */().equals(sprjkcax.getName()) && ax.spr_u257C__u2578_/* $VF was: spr╼╸ */().equals(sprjkcax.getInitials())) {
                  sprjkca = sprjkcax;
               }

               if (sprjkcax.getColorIndex() > j) {
                  j = sprjkcax.getColorIndex();
               }

               if (sprjkcax.getLastIndex() > k) {
                  k = sprjkcax.getLastIndex();
               }
            }

            if (sprjkca != null) {
               Comment comment = new Comment(sprjkca, s, this, axx, sprgtja);
               comment.spr_u00A7_ = (int)(ax.spr_u2120__u2500_/* $VF was: spr℠─ */().spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() & 4294967295L);
               sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(this.spr_u00A7_, comment);
               sprjkca.getCommentsList().spr_u2501__u3020_/* $VF was: spr━〠 */(comment);
            } else {
               sprjkca sprjkcax = new sprjkca(
                  this.spr_u222F__u2026_/* $VF was: spr∯… */(),
                  this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2530__u2155_/* $VF was: spr┰⅕ */().spr_u2020_++,
                  ax.spr_u2555__u2509_/* $VF was: spr╕┉ */(),
                  ax.spr_u257C__u2578_/* $VF was: spr╼╸ */(),
                  ++k,
                  ++j
               );
               sprovja.spr_u2122__u2446__uFEFF__u2014_/* $VF was: spr™⑆﻿— */(this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2530__u2155_/* $VF was: spr┰⅕ */().spr_u201D_, sprjkcax);
               Comment comment1 = new Comment(sprjkcax, s, this, axx, sprgtja);
               comment1.spr_u00A7_ = (int)(ax.spr_u2120__u2500_/* $VF was: spr℠─ */().spr_u250D__uFEFF__u2014_/* $VF was: spr┍﻿— */() & 4294967295L);
               sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(this.spr_u00A7_, comment1);
               sprjkcax.getCommentsList().spr_u2501__u3020_/* $VF was: spr━〠 */(comment1);
            }
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprvkja spr_u203B__u2154_/* $VF was: spr※⅔ */(sprlfja sprlfja, boolean i) throws sprcqq {
      spralq spralqx;
      this.getPresentation().spr_u2526__u2155_/* $VF was: spr┦⅕ */();
      spralq spralq = this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2020_;
      sprvkja sprvkja;
      sprnwba sprnwba;
      if (i) {
         sprvkja = new sprvkja(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 2498570);
         sprnwba = this;
      } else {
         sprvkja = new sprvkja(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 139273);
         sprnwba = this;
      }

      sprphja sprphja = sprnwba.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */();
      sprwsz a;
      (a = new sprwsz((int)sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), (int)sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 96.0F, 96.0F, true)).spr_u00A7_ = true;
      boolean flag = false /* VF: Semaphore variable */;

      label89: {
         label88: {
            label87: {
               try {
                  flag = true;
                  sprgeja sprgeja = new sprgeja(-1.0F, -1.0F, sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + 2.0F, sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + 2.0F);
                  Object object = null;
                  a.spr_u2513__u25A0_/* $VF was: spr┓■ */(sprgeja, null, new sprybba(sprmqja.spr_u2031__u233E__uFEFF__u2014_/* $VF was: spr‱⌾﻿— */(Color.WHITE)));
                  sprjhca ax = new sprjhca();
                  int axx = this.getPresentation().getSlides().indexOf(this);
                  sprvkja sprvkjax;
                  if (sprcxba.spr_u215E__u3027_/* $VF was: spr⅞〧 */() && axx > 9) {
                     sprvkjax = sprvkja;
                     this.spr_u2121__u2153_/* $VF was: spr℡⅓ */(a, spralq, ax);
                  } else if (sprcxba.spr_u2031_ && axx > 9) {
                     sprvkjax = sprvkja;
                     this.spr_u257D__u2153_/* $VF was: spr╽⅓ */(a, spralq, ax);
                  } else {
                     this.spr_u2326__u2153_/* $VF was: spr⌦⅓ */(a, new sprduz(), spralq, ax);
                     sprvkjax = sprvkja;
                  }

                  sprfrja sprfrja = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(sprvkjax);
                  sprcho sprcho = new sprcho();
                  sprqgp sprqgp = new sprqgp();
                  Dimension2D axxx = this.getPresentation().getSlideSize().getSizeOfPx();
                  float axxxx = (float)(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / axxx.getWidth());
                  float axxxxx = (float)(sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / axxx.getHeight());
                  sprqgp.spr_u2539__u2520_/* $VF was: spr┹┠ */(axxxx, axxxxx);
                  a.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u2595__u2508_/* $VF was: spr▕┈ */(sprqgp);
                  sprcho.spr_u222B__u2519_/* $VF was: spr∫┙ */(a.spr_u2510__u25A1_/* $VF was: spr┐□ */(), sprfrja);
                  sprfrja.spr_u222D__u00AE_/* $VF was: spr∭® */();
                  sprfrja.dispose();
                  flag = false;
                  break label87;
               } catch (Exception exception) {
                  flag = false;
               } finally {
                  if (flag) {
                     if (a != null) {
                        a.spr_u215D__u2122_/* $VF was: spr⅝™ */();
                     }
                  }
               }

               if (a != null) {
                  spralqx = spralq;
                  a.spr_u215D__u2122_/* $VF was: spr⅝™ */();
                  break label89;
               }
               break label88;
            }

            if (a != null) {
               spralqx = spralq;
               a.spr_u215D__u2122_/* $VF was: spr⅝™ */();
               break label89;
            }
         }

         spralqx = spralq;
      }

      spralqx.clear();
      return sprvkja;
   }

   @Override
   public String getTitle() {
      int a;
      for (int j = a = 0; j < this.getShapes().getCount(); j = ++a) {
         if (this.getShapes().get(a).getPlaceholder() != null
            && (
               this.getShapes().get(a).getPlaceholder().getType() == PlaceholderType.TITLE
                  || this.getShapes().get(a).getPlaceholder().getType() == PlaceholderType.CENTERED_TITLE
            )) {
            return ((sprenr)this.getShapes().get(a)).getTextFrame().getText();
         }
      }

      return new StringBuilder().insert(0, sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("=-\u0007%\u000ba")).append(this.getSlideNumber()).toString();
   }

   @Override
   public void setLayout(ILayout ilayout) throws Exception {
      this.spr_u2018__u2153_/* $VF was: spr‘⅓ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ilayout, sprzlca.class));
      this.spr_u06E9__u2153_/* $VF was: spr۩⅓ */();
      this.spr_u2021__u2153_/* $VF was: spr‡⅓ */();
      this.spr_u2046_ = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ilayout, sprzlca.class);
      this.spr_u2019__u2153_/* $VF was: spr’⅓ */();
      this.spr_u2535__u2153_/* $VF was: spr┵⅓ */();
   }

   @Override
   public BufferedImage saveAsImage(int i, int j) throws sprcqq {
      return this.spr_u2109__u2153_/* $VF was: spr℉⅓ */(i, j).spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */();
   }

   @Override
   public IShape[] getPlaceholderShapes(PlaceholderEx placeholderex) {
      return this.spr_u25D0__u2153_/* $VF was: spr◐⅓ */(placeholderex);
   }

   @Override
   public GroupShape groupShapes(ArrayList<Shape> arraylist) {
      return this.spr_u257A__u2153_/* $VF was: spr╺⅓ */(sprwvn.spr_u2503__u2510_/* $VF was: spr┃┐ */(arraylist));
   }

   @Override
   public void addComment(Comment comment) {
      sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(this.spr_u00A7_, comment);
      comment.spr_u2555__u2509_/* $VF was: spr╕┉ */().getCommentsList().spr_u2501__u3020_/* $VF was: spr━〠 */(comment);
      int i = 0;
      Iterator a = this.spr_u00A7_.iterator();

      while (a.hasNext()) {
         Comment ax;
         if ((ax = (Comment)a.next()).spr_u00A7_ > i) {
            i = ax.spr_u00A7_;
         }
      }

      comment.spr_u00A7_ = i + 1;
   }

   public GroupShape spr_u257A__u2153_/* $VF was: spr╺⅓ */(sprwvn sprwvn) {
      if (sprwvn.size() > 1) {
         GroupShape groupshape = new GroupShape(this);
         Shape shape1 = (Shape)sprwvn.get(0);
         float a = shape1.getFrame().getLeft();
         float f1 = shape1.getFrame().getTop();
         float f2 = 0.0F;
         float f3 = 0.0F;

         int ax;
         for (int k = ax = 0; k < sprwvn.size(); k = ++ax) {
            Shape axx;
            if ((axx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprwvn.get(ax), Shape.class)) != null) {
               groupshape.getShapes().spr_u253E__u2153_/* $VF was: spr┾⅓ */(axx);
               int axxx = groupshape.getShapes().spr_u253E__u2153_/* $VF was: spr┾⅓ */(axx);
               PlaceholderEx axxxx = axx.getPlaceholder();
               if (axx.getFrame().getLeft() < a) {
                  a = axx.getFrame().getLeft();
               }

               if (axx.getFrame().getTop() < f1) {
                  f1 = axx.getFrame().getTop();
               }

               if (axx.getFrame().getLeft() + axx.getFrame().getWidth() > f2) {
                  f2 = axx.getFrame().getLeft() + axx.getFrame().getWidth();
               }

               if (axx.getFrame().getTop() + axx.getFrame().getHeight() > f3) {
                  f3 = axx.getFrame().getTop() + axx.getFrame().getHeight();
               }

               this.getShapes().remove(axx);
               if (axxxx != null) {
                  ((Shape)groupshape.getShapes().get(axxx)).spr_u2042_ = axxxx;
               }
            }
         }

         this.getShapes().spr_u253E__u2153_/* $VF was: spr┾⅓ */(groupshape);
         groupshape.spr_u253E__u253F_/* $VF was: spr┾┿ */(2L);
         groupshape.setName(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0006\u001c.\u001b1=)\u000f1\u000bs"));
         groupshape.spr_u00B6_ = new sprpqz();
         groupshape.spr_u233B_ = new FillFormat(this);
         groupshape.spr_u203C_ = new EffectDag(this);
         groupshape.spr_u232B_ = new TextLineFormat(this);
         groupshape.spr_u2018_ = new FormatThreeD(this);
         ((sprpqz)groupshape.spr_u00B6_).spr_u00B6__u2591_/* $VF was: spr¶░ */(a, f1, f2 - a, f3 - f1);
         ((sprpqz)groupshape.spr_u00B6_).spr_u25A0__u2591_/* $VF was: spr■░ */(a, f1, f2 - a, f3 - f1);
         ((sprpqz)groupshape.spr_u00B6_).spr_u25CF__u2590_/* $VF was: spr●▐ */(new sprgeja(a, f1, f2 - a, f3 - f1));
         return groupshape;
      } else {
         return null;
      }
   }

   @Override
   public Shape[] spr_u25D0__u2153_/* $VF was: spr◐⅓ */(PlaceholderEx placeholderex) {
      if (this.spr_u2046_ == null) {
         return com.spire.presentation.ActiveSlide.spr_u2046_;
      }

      Shape shape = null;
      if (placeholderex.getIndex() == 4294967295L) {
         if (this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */() != null) {
            shape = ((com.spire.presentation.ActiveSlide)this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */()).spr_u2031_.spr_u253E__u2156_/* $VF was: spr┾⅖ */(placeholderex, null);
         }

         if (shape == null) {
            return com.spire.presentation.ActiveSlide.spr_u2046_;
         }

         Shape[] ashape1 = new Shape[1];
         boolean flag1 = true;
         ashape1[0] = shape;
         return ashape1;
      } else {
         Shape a;
         if ((a = ((com.spire.presentation.ActiveSlide)this.spr_u2046_).spr_u2031_.spr_u250D__u2156_/* $VF was: spr┍⅖ */(placeholderex)) != null && this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */() != null && a.spr_u2042_ != null) {
            shape = ((com.spire.presentation.ActiveSlide)this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */()).spr_u2031_.spr_u253E__u2156_/* $VF was: spr┾⅖ */(a.spr_u2042_, placeholderex);
         }

         if (a == null) {
            return com.spire.presentation.ActiveSlide.spr_u2046_;
         } else if (shape == null) {
            Shape[] ashape = new Shape[1];
            boolean flag = true;
            ashape[0] = a;
            return ashape;
         } else {
            Shape[] ashape2 = new Shape[2];
            boolean flag2 = true;
            ashape2[0] = a;
            ashape2[1] = shape;
            return ashape2;
         }
      }
   }

   public sprlnca spr_u2154__u3028_/* $VF was: spr⅔〨 */() {
      return this.spr_uFE3B_;
   }

   @Override
   public void spr_u2502__u2153_/* $VF was: spr│⅓ */(sprtyba sprtyba) throws Exception {
      sprnwba sprnwba;
      label39: {
         try {
            super.spr_u2502__u2153_/* $VF was: spr│⅓ */(sprtyba);
         } catch (Exception exception) {
            sprnwba = this;
            exception.printStackTrace();
            break label39;
         }

         sprnwba = this;
      }

      spredz[] a;
      if ((
               a = sprnwba.spr_u203B__u2591_/* $VF was: spr※░ */()
                  .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                  .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/slideLayout")
            )
            != null
         && a.length > 0) {
         this.spr_u00AC_ = a[0];
         spryfz ax;
         if ((ax = this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2046_.spr_u257B__u2591_/* $VF was: spr╻░ */(this.spr_u00AC_.spr_u2504__u21C7_/* $VF was: spr┄⇇ */())) != null) {
            this.spr_u3020__u3028_/* $VF was: spr〠〨 */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(ax.spr_u201D_, sprzlca.class));
         }
      }

      if ((
               a = this.spr_u203B__u2591_/* $VF was: spr※░ */()
                  .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                  .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/notesSlide")
            )
            != null
         && a.length > 0) {
         this.spr_u2026_ = a[0];
         spryfz spryfz;
         if ((spryfz = this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2046_.spr_u257B__u2591_/* $VF was: spr╻░ */(this.spr_u2026_.spr_u2504__u21C7_/* $VF was: spr┄⇇ */())) != null) {
            this.spr_u21C7__u2153_/* $VF was: spr⇇⅓ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(spryfz.spr_u201D_, NotesSlide.class));
         }
      }

      Iterator iterator = this.getShapes().iterator();

      while (iterator.hasNext()) {
         Object ax;
         if ((ax = iterator.next()) instanceof sprenr) {
            ((sprenr)ax).spr_u2515__u253B_/* $VF was: spr┕┻ */();
         }
      }
   }

   @Override
   public ArrayList getAllTextFrame() {
      return super.spr_u232D_.spr_u215F__u2155_/* $VF was: spr⅟⅕ */();
   }

   public void spr_u251E__u2153_/* $VF was: spr┞⅓ */(String s, String s1, boolean i) {
      this.spr_u25A0__u2153_/* $VF was: spr■⅓ */(s, s1, (boolean)i, true);
   }

   public void spr_u21C7__u2153_/* $VF was: spr⇇⅓ */(NotesSlide notesslide) {
      if ((this.spr_u222E_ = notesslide) != null) {
         if ((notesslide.spr_u2020_ = this).getPresentation().getNotesMaster() != null) {
            notesslide.spr_u201D_ = (sprmica)this.getPresentation().getNotesMaster();
            return;
         }

         sprmica a = new sprmica(this);
         notesslide.spr_u201D_ = this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u2447_ = a;
      }
   }

   @Override
   public void setShowMasterShape(boolean i) {
      this.spr_u232C_ = (boolean)i;
   }

   @Override
   public NotesSlide addNotesSlide() throws sprcqq {
      if (this.spr_u222E_ == null) {
         try {
            this.spr_u21C7__u2153_/* $VF was: spr⇇⅓ */(new NotesSlide(this));
         } catch (Exception exception) {
            exception.printStackTrace();
            return this.spr_u222E_;
         }

         return this.spr_u222E_;
      } else {
         return this.spr_u222E_;
      }
   }

   @Override
   public void setMasterSlideID(long i) {
      int a;
      for (int i1 = a = 0; i1 < this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2511__u322E__u20DE_/* $VF was: spr┑㈮⃞ */().spr_u201D_.size(); i1 = ++a) {
         if (((sprwmca)this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2511__u322E__u20DE_/* $VF was: spr┑㈮⃞ */().spr_u201D_.get(a)).getSlideID() == i) {
            this.spr_u2046_.spr_u2020_ = (sprwmca)this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2511__u322E__u20DE_/* $VF was: spr┑㈮⃞ */().spr_u201D_.get(a);

            int ax;
            for (int l = ax = 0; l < this.spr_u2585__u2153_/* $VF was: spr▅⅓ */().getLayouts().getCount(); l = ++ax) {
               if (((sprzlca)this.spr_u2585__u2153_/* $VF was: spr▅⅓ */().getLayouts().get(ax)).getLayoutType() == this.spr_u2046_.getLayoutType()) {
                  this.spr_u2046_ = (sprzlca)this.spr_u2585__u2153_/* $VF was: spr▅⅓ */().getLayouts().get(ax);
                  return;
               }

               if (ax == this.spr_u2585__u2153_/* $VF was: spr▅⅓ */().getLayouts().getCount() - 1) {
                  this.spr_u2046_ = (sprzlca)this.spr_u2585__u2153_/* $VF was: spr▅⅓ */().getLayouts().get(0);
               }
            }
            break;
         }
      }
   }

   @Override
   public void deleteComment(String s) {
      this.deleteComment(null, s);
   }

   public sprvkja spr_u2532__u2153_/* $VF was: spr┲⅓ */(float f, float f1) throws sprcqq {
      return this.spr_u25CD__u2153_/* $VF was: spr◍⅓ */(f, f1, false);
   }

   @Override
   public void replaceFirstText(String s, String s1, boolean i) {
      this.spr_u00A7__u2154_/* $VF was: spr§⅔ */(s, s1, (boolean)i, false);
   }

   public PortionEx spr_u2554__u2153_/* $VF was: spr╔⅓ */(String s, ITextFrameProperties itextframeproperties) throws Exception {
      ParagraphEx paragraphex1;
      int a;
      for (int j2 = a = 0; j2 < itextframeproperties.getParagraphs().getCount(); j2 = ++a) {
         ParagraphEx ax;
         if ((ax = itextframeproperties.getParagraphs().get(a)).getText().contains(s)) {
            int axx;
            int k = (axx = ax.getText().indexOf(s)) + s.length() - 1;
            int l = 0;
            int i1 = 0;

            int axxx;
            for (int l1 = axxx = 0; l1 < ax.getTextRanges().getCount(); l1 = axxx) {
               if (axx < ax.getTextRanges().get(axxx).getText().length()) {
                  l = axxx;
                  break;
               }

               String s7 = ax.getTextRanges().get(axxx).getText();
               axxx++;
               axx -= s7.length();
            }

            j2 = axxx = 0;

            while (true) {
               if (j2 >= ax.getTextRanges().getCount()) {
                  paragraphex1 = ax;
                  break;
               }

               if (k < ax.getTextRanges().get(axxx).getText().length()) {
                  i1 = axxx;
                  paragraphex1 = ax;
                  break;
               }

               String s6 = ax.getTextRanges().get(axxx).getText();
               axxx++;
               k -= s6.length();
               j2 = axxx;
            }

            String s2 = paragraphex1.getTextRanges().get(l).getText();
            PortionEx axxxx = new PortionEx();
            axxxx.spr_u2578__u2156_/* $VF was: spr╸⅖ */(ax.getTextRanges().get(l));
            axxxx.setText(s);
            if (l == i1) {
               if (axx == 0 && k == ax.getTextRanges().get(l).getText().length() - 1) {
                  return ax.getTextRanges().get(l);
               }

               if (axx == 0) {
                  String s5 = s2.substring(k + 1);
                  ax.getTextRanges().get(l).setText(s5);
                  ax.getTextRanges().insert(l, axxxx);
                  return axxxx;
               }

               if (k == ax.getTextRanges().get(l).getText().length() - 1) {
                  String s4 = s2.substring(0, axx);
                  ax.getTextRanges().get(l).setText(s4);
                  ax.getTextRanges().insert(l + 1, axxxx);
                  return axxxx;
               }

               String s3 = s2.substring(0, axx);
               String s1 = s2.substring(k + 1);
               ax.getTextRanges().get(l).setText(s3);
               ax.getTextRanges().insert(l + 1, axxxx);
               PortionEx axxxxx = new PortionEx();
               axxxxx.spr_u2578__u2156_/* $VF was: spr╸⅖ */(ax.getTextRanges().get(l));
               axxxxx.setText(s1);
               ax.getTextRanges().insert(l + 2, axxxxx);
               return axxxx;
            }

            int axxxxx;
            for (int i2 = axxxxx = l + 1; i2 < i1; i2 = axxxxx) {
               ax.getTextRanges().get(axxxxx++).setText("");
            }

            ax.getTextRanges().get(l).setText(ax.getTextRanges().get(l).getText().substring(0, axx));
            ParagraphEx paragraphex2;
            if (k >= ax.getTextRanges().get(i1).getText().length() - 1) {
               paragraphex2 = ax;
               ax.getTextRanges().get(i1).setText("");
            } else {
               paragraphex2 = ax;
               ax.getTextRanges().get(i1).setText(ax.getTextRanges().get(i1).getText().substring(k + 1));
            }

            paragraphex2.getTextRanges().insert(l + 1, axxxx);
            return axxxx;
         }
      }

      return null;
   }

   public sprvkja spr_u2153__u3028_/* $VF was: spr⅓〨 */(sprlfja sprlfja) throws sprcqq {
      return this.spr_u252C__u2153_/* $VF was: spr┬⅓ */(sprlfja, false);
   }

   @Override
   public ILayout getLayout() {
      return this.spr_u2046_;
   }

   @Override
   public Comment[] getComments(ICommentAuthor icommentauthor) {
      return this.getComments(icommentauthor, null);
   }

   public void spr_u2326__u2153_/* $VF was: spr⌦⅓ */(sprdtz sprdtz, sprkrz sprkrz, spralq spralq, sprjhca sprjhca) throws Exception {
      sprdtz sprdtzx;
      sprnwba sprnwbax;
      sprnwba sprnwba;
      GraphicFrame graphicframe = new GraphicFrame(
         0.0,
         0.0,
         this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().getSize().getWidth(),
         this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().getSize().getHeight(),
         false,
         false,
         0.0F
      );
      int i = 0;

      int a;
      for (int i2 = a = this.spr_u2046_.spr_u232D_.spr_u2019_.getCount() - 1; i2 >= 0; i2 = --a) {
         IShape ax;
         if ((ax = this.spr_u2046_.spr_u232D_.spr_u2019_.get(a)).getLeft() <= 0.0F
            && ax.getTop() <= 0.0F
            && ax.getLeft() + ax.getWidth() - graphicframe.getWidth() > -0.01
            && ax.getTop() + ax.getHeight() - graphicframe.getHeight() > -0.01
            && ax.getFill().getFillType() == FillFormatType.PICTURE
            && ax.getFill().getPictureFill().getPicture().getEmbedImage() != null
            && sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018y\u0010s\u0014;\u001bd\u0016")
               .equals(ax.getFill().getPictureFill().getPicture().getEmbedImage().getContentType())
            && (
               ax.getFill().getPictureFill().getPicture().spr_u2031__u2156_/* $VF was: spr‱⅖ */() == null
                  || ax.getFill().getPictureFill().getPicture().spr_u2031__u2156_/* $VF was: spr‱⅖ */().getCount() == 0
            )) {
            i = 1;

            int axx;
            for (int j1 = axx = 0; j1 < a; j1 = axx) {
               Shape shape3 = (Shape)this.spr_u2046_.spr_u232D_.spr_u2019_.get(axx);
               axx++;
               shape3.spr_u222C_ = false;
            }
            break;
         }
      }

      com.spire.presentation.SlideBackground slidebackground = super.spr_u2026_;
      if (super.spr_u2026_.getType() == BackgroundType.NONE && this.spr_u2046_ != null && i < 2) {
         slidebackground = this.spr_u2046_.spr_u2026_;
         if (this.spr_u2046_.spr_u2026_.getType() == BackgroundType.NONE && this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */() != null && i == 0) {
            slidebackground = this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */().spr_u2026_;
         }
      }

      if (sprkrz instanceof sprurz) {
         sprdtz.spr_u00A9_ = FileFormat.PDF;
      }

      spraeca spraeca = new spraeca(this, spralq, sprjhca, sprdtz);
      sprybba sprybba = null;
      spraeca spraecax;
      switch (sproaca.spr_u2031_[slidebackground.getType().ordinal()]) {
         case 2:
            sprfcba sprfcba = new sprfcba(graphicframe, sprdtz.spr_u203B__u2122_/* $VF was: spr※™ */(), null, this, spraeca);
            sprefa[] asprefa = new sprefa[2];
            boolean flag = true;
            boolean flag2 = false;
            asprefa[0] = new sprodr(sprmqja.spr_u252C__u25A1_/* $VF was: spr┬□ */());
            asprefa[1] = slidebackground.spr_u2511__u2153_/* $VF was: spr┑⅓ */(this);
            sprybba = new sprybba(sprfcba, asprefa);
            spraecax = spraeca;
            break;
         case 3:

            FillFormat ax;
            FillFormat fillformat1 = ax = slidebackground.spr_u2511__u2153_/* $VF was: spr┑⅓ */(this);
            sprybba sprybbax;
            if (fillformat1 != null) {
               sprfcba sprfcbax = new sprfcba(graphicframe, sprdtz.spr_u203B__u2122_/* $VF was: spr※™ */(), null, this, spraeca);
               sprefa[] asprefa1 = new sprefa[1];
               boolean flag1 = true;
               asprefa1[0] = new sprvwq(ax, slidebackground.getThemeColor().spr_u2528__u2557_/* $VF was: spr┨╗ */(this, sprodr.spr_u2018_));
               sprybbax = new sprybba(sprfcbax, asprefa1);
            } else {
               sprybbax = new sprybba(slidebackground.getThemeColor().spr_u258B__u2547_/* $VF was: spr▋╇ */(this, sprodr.spr_u2018_));
            }

            sprybba = sprybbax;
         case 1:
         default:
            spraecax = spraeca;
      }

      label495: {
         spraecax.spr_u215D__u2153_/* $VF was: spr⅝⅓ */(sprybba);
         if (sprybba != null) {
            if (sprybba.spr_u2583_/* $VF was: spr▃ */() == sprbhba.spr_u203C_ && !(sprdtz instanceof sprocba)) {
               if (sprdtz.spr_u00A9_ != FileFormat.XPS && sprdtz.spr_u00A9_ != FileFormat.PDF) {
                  GraphicFrame graphicframe2 = new GraphicFrame(
                     graphicframe.spr_u2524__u253A_/* $VF was: spr┤┺ */().spr_u250E__u250A_/* $VF was: spr┎┊ */(),
                     graphicframe.spr_u2524__u253A_/* $VF was: spr┤┺ */().spr_u2580__u2509_/* $VF was: spr▀┉ */(),
                     graphicframe.spr_u2524__u253A_/* $VF was: spr┤┺ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
                     graphicframe.spr_u2524__u253A_/* $VF was: spr┤┺ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
                     false,
                     false,
                     0.0F
                  );
                  float f3 = graphicframe2.getLeft();
                  float f4 = graphicframe2.getTop();
                  float f6 = graphicframe2.getWidth();
                  float f7 = graphicframe2.getHeight();
                  if (Float.isNaN(f3) || Float.isNaN(f4) || Float.isNaN(f6) || Float.isNaN(f7)) {
                     return;
                  }

                  sprdrja sprdrja = new sprdrja();
                  sprnwbax = this;
                  sprdrja.spr_u2023__u250A_/* $VF was: spr‣┊ */(new sprgeja(f3, f4, f6, f7));
                  sprdtz.spr_u232C__u25A1_/* $VF was: spr⌬□ */(sprdrja, new sprmgba(sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(0, 0, 0, 0), 0.0F), sprybba);
                  break label495;
               }

               sprvkja sprvkja;
               (sprvkja = new sprvkja(
                     (int)graphicframe.spr_u2524__u253A_/* $VF was: spr┤┺ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
                     (int)graphicframe.spr_u2524__u253A_/* $VF was: spr┤┺ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
                     2498570
                  ))
                  .spr_u215F__u2517_/* $VF was: spr⅟┗ */(96.0F, 96.0F);
               sprwsz sprwsz = new sprwsz((int)graphicframe.getWidth() * 4 / 3, (int)graphicframe.getHeight() * 4 / 3, 96.0F, 96.0F, false);

               try {
                  sprwsz.spr_u2513__u25A0_/* $VF was: spr┓■ */(graphicframe.spr_u2524__u253A_/* $VF was: spr┤┺ */(), null, sprybba);
                  sprcho sprcho = new sprcho(new sprolp());
                  sprzyo sprzyo;
                  sprzyo sprzyox = sprzyo = new sprzyo(sprvkja);
                  sprcho.spr_u222B__u2519_/* $VF was: spr∫┙ */(sprwsz.spr_u2510__u25A1_/* $VF was: spr┐□ */(), sprzyo.spr_u201C__u2517_/* $VF was: spr“┗ */());
                  sprzyox.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
                  sprcho.spr_u215D__u2122_/* $VF was: spr⅝™ */();
               } finally {
                  if (sprwsz != null) {
                     sprwsz.spr_u215D__u2122_/* $VF was: spr⅝™ */();
                  }
               }

               GraphicFrame graphicframe1 = new GraphicFrame(
                  graphicframe.spr_u2524__u253A_/* $VF was: spr┤┺ */().spr_u250E__u250A_/* $VF was: spr┎┊ */(),
                  graphicframe.spr_u2524__u253A_/* $VF was: spr┤┺ */().spr_u2580__u2509_/* $VF was: spr▀┉ */(),
                  graphicframe.spr_u2524__u253A_/* $VF was: spr┤┺ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
                  graphicframe.spr_u2524__u253A_/* $VF was: spr┤┺ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
                  false,
                  false,
                  0.0F
               );
               float f5 = graphicframe1.getLeft();
               float ax = graphicframe1.getTop();
               float axx = graphicframe1.getWidth();
               float f2 = graphicframe1.getHeight();
               if (Float.isNaN(f5) || Float.isNaN(ax) || Float.isNaN(axx) || Float.isNaN(f2)) {
                  return;
               }

               ((sprwsz)sprdtz).spr_u2541__u25A0_/* $VF was: spr╁■ */(sprvkja, (int)f5, (int)ax);
               sprnwbax = this;
               break label495;
            }

            if (sprdtz instanceof sprwsz && sprybba != null && sprybba.spr_u2583_/* $VF was: spr▃ */() == sprbhba.spr_u201C_) {
               this.spr_u2109__u3028_/* $VF was: spr℉〨 */((sprwsz)sprdtz, sprybba);
               sprnwbax = this;
               break label495;
            }

            sprdtz.spr_u2513__u25A0_/* $VF was: spr┓■ */(graphicframe.spr_u2524__u253A_/* $VF was: spr┤┺ */(), null, sprybba);
         }

         sprnwbax = this;
      }

      if (sprnwbax.spr_u232C_ && this.spr_u2046_ != null) {
         if (this.spr_u2046_.spr_u257E__u2541_/* $VF was: spr╾╁ */() && this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */() != null) {
            if (!this.spr_uFE3B_.spr_u250A__u2013_/* $VF was: spr┊– */()) {
               if (this.getTheme().getColorScheme() != null) {
                  ((MasterTheme)this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */().getTheme()).spr_u2026_.spr_u2031_ = this.getTheme().getColorScheme();
               }

               if (this.getTheme().getFontScheme() != null) {
                  ((MasterTheme)this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */().getTheme()).spr_u2026_.spr_u2026_ = this.getTheme().getFontScheme();
               }

               if (this.getTheme().getFormatScheme() != null) {
                  ((MasterTheme)this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */().getTheme()).spr_u2026_.spr_u203C_ = this.getTheme().getFormatScheme();
               }
            }

            if (i == 0) {
               this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */().spr_u232D_.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
            }
         }

         if (i < 2) {
            this.spr_u2046_.spr_u232D_.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
         }
      }

      label460: {
         if (!this.spr_u224C_) {
            if (!this.spr_u232D_) {
               super.spr_u232D_.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
               sprnwba = this;
               break label460;
            }

            sprwvn sprwvn = this.getTimeline().getMainSequence().spr_uFE3B_;
            spralq spralqx = new spralq();

            int i1;
            for (int k1 = i1 = 0; k1 < sprwvn.size(); k1 = ++i1) {
               AnimationEffect animationeffect;
               if ((animationeffect = (AnimationEffect)sprwvn.get(i1)).spr_u2023_ == sproxq.spr_u201D_) {
                  label569: {
                     if (animationeffect.spr_u203B_ != null) {
                        while (++i1 < sprwvn.size()) {
                           if (((AnimationEffect)sprwvn.get(i1)).spr_u203C_ != animationeffect.spr_u203C_) {
                              spralqx = spralqx;
                              i1--;
                              break label569;
                           }
                        }
                     }

                     spralqx = spralqx;
                  }

                  spralqx.spr_u2545__u00AC_/* $VF was: spr╅¬ */(super.spr_u232D_.getShapes().indexOf(animationeffect.spr_u203C_), animationeffect.spr_u203C_);
               }
            }

            for (Object key_slot13 : spralqx.keySet()) {
               Integer integer = (Integer)key_slot13;
               Shape shape1;
               if (!(shape1 = (Shape)spralqx.get(integer)).spr_u222C_) {
                  spralqx.remove(integer);
               } else {
                  shape1.spr_u222C_ = false;
               }
            }

            super.spr_u232D_.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
            Iterator iterator3;
            Iterator iterator4 = iterator3 = spralqx.keySet().iterator();

            while (iterator4.hasNext()) {
               Integer integer1 = (Integer)iterator3.next();
               Shape shape2 = (Shape)spralqx.get(integer1);
               iterator4 = iterator3;
               shape2.spr_u222C_ = true;
            }
         }

         sprnwba = this;
      }

      int l;
      for (int l1 = l = ((com.spire.presentation.ActiveSlide)sprnwba).spr_u232D_.getShapes().size() - 1; l1 >= 0; l1 = --l) {
         Shape shape;
         if ((shape = (Shape)super.spr_u232D_.getShapes().get(l)) instanceof sprenr && ((sprenr)shape).spr_u2022_) {
            super.spr_u232D_.getShapes().remove(shape);
         }
      }

      if (this.spr_u232C_ && this.spr_u2046_ != null) {
         if (this.spr_u2046_.spr_u257E__u2541_/* $VF was: spr╾╁ */() && this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */() != null) {
            Iterator iterator;
            Iterator iterator5 = iterator = this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */().getOleObjects().iterator();

            while (iterator5.hasNext()) {
               OleObject oleobject = (OleObject)iterator.next();
               iterator5 = iterator;
               oleobject.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
            }
         }

         Iterator iterator1;
         Iterator iterator6 = iterator1 = this.spr_u2046_.getOleObjects().iterator();

         while (iterator6.hasNext()) {
            OleObject oleobject1 = (OleObject)iterator1.next();
            iterator6 = iterator1;
            oleobject1.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
         }
      }

      Iterator iterator2;
      Iterator iterator7 = iterator2 = this.getOleObjects().iterator();

      while (iterator7.hasNext()) {
         OleObject oleobject2 = (OleObject)iterator2.next();
         iterator7 = iterator2;
         oleobject2.spr_u258E__u253F_/* $VF was: spr▎┿ */(sprdtz, spraeca);
      }

      sprdtz.spr_u2523__u250B_/* $VF was: spr┣┋ */(new sprqgp());
      if (sprcxba.spr_u2031_ || sprcxba.spr_u203C_) {
         label388: {
            if (sprdtz instanceof sprjwaa && ((sprjwaa)sprdtz).spr_u2020_) {
               if (this.getShapes().getCount() > 0) {
                  ((sprjwaa)sprdtz).spr_uFEFF__u2014_ = this.getShapes().get(this.getShapes().getCount() - 1).getId() + 1L;
                  sprdtzx = sprdtz;
                  break label388;
               }

               ((sprjwaa)sprdtz).spr_uFEFF__u2014_ = 1L;
            }

            sprdtzx = sprdtz;
         }

         sprcxba.spr_u2546__u3028_/* $VF was: spr╆〨 */(sprdtzx, this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u252B__u25A0_/* $VF was: spr┫■ */(), 72.0F, false, new sprphja());
      }
   }

   @Override
   public PortionEx getFindFirstTextAsRange(String s) {
      PortionEx portionex2;
      PortionEx portionex3;
      if (s != null && !s.equals("")) {
         int a;
         for (int j = a = 0; j < super.spr_u232D_.getShapes().getCount(); j = ++a) {
            if (super.spr_u232D_.getShapes().get(a) instanceof GroupShape) {
               Iterator iterator = ((GroupShape)super.spr_u232D_.getShapes().get(a)).getShapes().iterator();

               while (iterator.hasNext()) {
                  Object ax;
                  if ((ax = iterator.next()) instanceof sprenr || super.spr_u232D_.getShapes().get(a) instanceof sprenr) {
                     PortionEx portionex1 = null;

                     label53: {
                        try {
                           portionex1 = this.spr_u2046__u2154_/* $VF was: spr⁆⅔ */(s, (sprenr)ax);
                        } catch (Exception exception) {
                           portionex3 = portionex1;
                           exception.printStackTrace();
                           break label53;
                        }

                        portionex3 = portionex1;
                     }

                     if (portionex3 != null) {
                        return portionex1;
                     }
                  }
               }
            } else if (super.spr_u232D_.getShapes().get(a) instanceof sprenr || super.spr_u232D_.getShapes().get(a) instanceof sprenr) {
               PortionEx portionex = null;

               label62: {
                  try {
                     portionex = this.spr_u2046__u2154_/* $VF was: spr⁆⅔ */(s, super.spr_u232D_.getShapes().get(a));
                  } catch (Exception exception1) {
                     portionex2 = portionex;
                     exception1.printStackTrace();
                     break label62;
                  }

                  portionex2 = portionex;
               }

               if (portionex2 != null) {
                  return portionex;
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u222C__u2154_/* $VF was: spr∬⅔ */(spreen spreen) throws sprcqq {
      sprrpaa sprrpaa = new sprrpaa();
      sprjwaa sprjwaa = null;

      try {
         sprjwaa = new sprjwaa(
            (int)this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().getSize().getWidth(),
            (int)this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().getSize().getHeight(),
            72.0F,
            72.0F,
            72.0F,
            sprrpaa,
            null
         );
      } catch (sprftaa sprftaa) {
      }

      spralq spralq = new spralq();
      boolean flag = false /* VF: Semaphore variable */;

      label308: {
         try {
            flag = true;
            this.spr_u2326__u2153_/* $VF was: spr⌦⅓ */(sprjwaa, sprrpaa, spralq, new sprjhca());
            sprjwaa.spr_u215B__u3181_/* $VF was: spr⅛ㆁ */(spreen);
            flag = false;
            break label308;
         } catch (Exception exception) {
            exception.printStackTrace();
            flag = false;
         } finally {
            if (flag) {
               sprtca sprtca = (sprtca)spralq.values().iterator();

               try {
                  while (sprtca.hasNext()) {
                     ((sprxt)sprtca.next()).dispose();
                  }
               } finally {
                  if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprtca, sprxt.class)) {
                     ((sprxt)sprtca).dispose();
                  }
               }

               sprjwaa.spr_u215D__u2122_/* $VF was: spr⅝™ */();
            }
         }

         sprtca sprtca = (sprtca)spralq.values().iterator();

         try {
            while (sprtca.hasNext()) {
               ((sprxt)sprtca.next()).dispose();
            }
         } finally {
            if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprtca, sprxt.class)) {
               ((sprxt)sprtca).dispose();
            }
         }

         sprjwaa.spr_u215D__u2122_/* $VF was: spr⅝™ */();
         return;
      }

      sprtca sprtca = (sprtca)spralq.values().iterator();

      try {
         while (sprtca.hasNext()) {
            ((sprxt)sprtca.next()).dispose();
         }
      } finally {
         if (spresca.spr_u2533__u2157_/* $VF was: spr┳⅗ */(sprtca, sprxt.class)) {
            ((sprxt)sprtca).dispose();
         }
      }

      sprjwaa.spr_u215D__u2122_/* $VF was: spr⅝™ */();
   }

   public sprwmca spr_u2585__u2153_/* $VF was: spr▅⅓ */() {
      return this.spr_u2046_ == null ? null : this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */();
   }

   @Override
   public boolean getHidden() {
      return !this.spr_u201C_;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void spr_u2550__u2153_/* $VF was: spr═⅓ */(sprcjz sprcjz) throws sprcqq {
      sprnwba sprnwba;
      if ("".equals(this.getName()) || this.getName() == null) {
         this.setName(new StringBuilder().insert(0, sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u001d}\u0015q.")).append(this.getSlideID() & 4294967295L).toString());
      }

      sprbkz a = sprcjz.spr_u2020_.spr_u21C7__u2595_/* $VF was: spr⇇▕ */(this.getName());
      a.spr_u25A1__u2593_/* $VF was: spr□▓ */(this.spr_u2585__u2153_/* $VF was: spr▅⅓ */().getName() + "_" + this.spr_u250D__u2153_/* $VF was: spr┍⅓ */().getName());
      sprfoz sprfoz = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(sprcjz.spr_u2020_.spr_u2523__u2592_/* $VF was: spr┣▒ */(), sprfoz.class);
      String s = sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0015q\u0013:_<");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("s\u0001");
      aobject[1] = sprcjz.spr_u203B_++;
      sprokz ax;
      sprokz sprokzx = ax = sprfoz.spr_u2518__u2592_/* $VF was: spr┘▒ */(sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
      ax.spr_u2507__u2592_/* $VF was: spr┇▒ */();
      a.spr_u2503__u00AC_/* $VF was: spr┃¬ */(
         new StringBuilder()
            .insert(0, sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012\u0002(\n$"))
            .append(this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u250A__u3181_/* $VF was: spr┊ㆁ */().indexOf(this))
            .toString()
      );
      a.spr_u2154__u2591_/* $VF was: spr⅔░ */(ax);
      sprokzx.spr_u252A__u2593_/* $VF was: spr┪▓ */(sprsgz.spr_uFE3B_);
      ax.spr_u2530__u2593_/* $VF was: spr┰▓ */().spr_u2447__u25A0_/* $VF was: spr⑇■ */(false);
      sprokzx.spr_u2530__u2593_/* $VF was: spr┰▓ */().spr_u2589__u2595_/* $VF was: spr▉▕ */(false);
      sprokzx.spr_u2530__u2593_/* $VF was: spr┰▓ */().spr_u2581__u2595_/* $VF was: spr▁▕ */(false);
      sprokzx.spr_u2530__u2593_/* $VF was: spr┰▓ */().spr_u2019__u25A0_/* $VF was: spr’■ */(false);
      sprokzx.spr_u2530__u2593_/* $VF was: spr┰▓ */().spr_uFE34__u2595_/* $VF was: spr︴▕ */(this.spr_u232C_);
      SlideBackground axx = super.spr_u2026_;
      if (super.spr_u2026_.getType() == BackgroundType.NONE && this.spr_u2046_ != null) {
         axx = this.spr_u2046_.spr_u2026_;
         if (this.spr_u2046_.spr_u2026_.getType() == BackgroundType.NONE && this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */() != null) {
            axx = this.spr_u2046_.spr_u2585__u2153_/* $VF was: spr▅⅓ */().spr_u2026_;
         }
      }

      label59: {
         label58: {
            label57: {
               sprimz sprimz = null;
               sprimz sprimzx;
               switch (sproaca.spr_u2031_[axx.getType().ordinal()]) {
                  case 2:
                     sprimzx = new sprimz(axx.spr_u2511__u2153_/* $VF was: spr┑⅓ */(this));
                     break;
                  case 3:

                     FillFormat axxx;
                     FillFormat fillformat1 = axxx = axx.spr_u2511__u2153_/* $VF was: spr┑⅓ */(this);
                     sprimz sprimzxx = new sprimz();
                     if (fillformat1 != null) {
                        sprimzxx = new sprimz(
                           new sprvwq(axxx, axx.getThemeColor().spr_u2528__u2557_/* $VF was: spr┨╗ */(this, sprodr.spr_u2018_))
                        );
                     } else {
                        sprimzxx = new sprimz();
                     }

                     sprimz = sprimzxx;
                  case 1:
                  default:
                     try {
                        sprimzx = sprimz;
                     } catch (Exception exception3) {
                        exception3.printStackTrace();
                        break label57;
                     }
               }

               try {
                  sprimzx.spr_u232E__u2594_/* $VF was: spr⌮▔ */(ax.spr_u2530__u2593_/* $VF was: spr┰▓ */().spr_u2556__u254B_/* $VF was: spr╖╋ */(), this, sprcjz, sprodr.spr_u201D_);
                  break label58;
               } catch (Exception exception2) {
                  exception2.printStackTrace();
               }
            }

            try {
               sprnwba = this;
               break label59;
            } catch (Exception exception1) {
               exception1.printStackTrace();
               return;
            }
         }

         sprnwba = this;
      }

      try {
         sprnwba.getShapes().spr_u2046__u2153_/* $VF was: spr⁆⅓ */(a, sprcjz, (sprfoz)sprcjz.spr_u2020_.spr_u2523__u2592_/* $VF was: spr┣▒ */());
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   public sprzlca spr_u2031__u2154_/* $VF was: spr‱⅔ */() {
      return this.spr_u2046_;
   }

   @Override
   public Comment[] getComments(String s) {
      return this.getComments(null, s);
   }
   private void spr_u2243__u2153_/* $VF was: spr≃⅓ */() {
      com.spire.presentation.drawing.transition.TransitionType a = this.getSlideShowTransition().spr_u2021_.spr_u2031_;
      switch (sproaca.spr_u201D_[a.ordinal()]) {
         case 1:
            this.spr_u2020_ = new sprajr(this);
            return;
         case 2:
            this.spr_u2020_ = new sprgrr(this);
            return;
         case 3:
            this.spr_u2020_ = new sprohr(this);
            return;
         case 4:
            this.spr_u2020_ = new sprahr(this);
            return;
         case 5:
            this.spr_u2020_ = new sprdnr(this);
            return;
         case 6:
            this.spr_u2020_ = new spriqr(this);
            return;
         case 7:
            this.spr_u2020_ = new spripr(this);
            return;
         case 8:
            this.spr_u2020_ = new spralr(this);
            return;
         case 9:
            return;
      }
   }
   private void spr_u258E__u2153_/* $VF was: spr▎⅓ */(sprjjr layerManager, Shape animationShape, sprmrz options, int[] counter) {
         int a = (int)this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2545__u2153_/* $VF was: spr╅⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         int ax = (int)this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2545__u2153_/* $VF was: spr╅⅓ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         int axx = Math.max((int)(options.spr_u2543__u2541_/* $VF was: spr╃╁ */() * animationShape.spr_u00A7__u253F_/* $VF was: spr§┿ */().spr_u00B6_), 2);
         int axxx;
         int[] var10000 = new int[axxx = Math.max(4, axx / 100)];
         int var10002 = 1;
         int[] axxxx = var10000;
   
         int axxxxx;
         for (int var20 = axxxxx = 0; var20 < axxx; var20 = axxxxx) {
            var10002 = counter[1];
            int var10001 = axxxxx;
            var10002 += axxxxx * (axx / axxx + 1);
            axxxxx++;
            axxxx[var10001] = var10002;
         }
   
         java.util.concurrent.ThreadPoolExecutor var18;
         (var18 = new java.util.concurrent.ThreadPoolExecutor(axxx, axxx, 1L, java.util.concurrent.TimeUnit.SECONDS, new java.util.concurrent.LinkedBlockingQueue<>(50))).allowCoreThreadTimeOut(true);
         java.util.concurrent.CountDownLatch axxxxxx = new java.util.concurrent.CountDownLatch(axxx);
         java.util.concurrent.atomic.AtomicInteger[] var21 = new java.util.concurrent.atomic.AtomicInteger[axxx];
         boolean var28 = true;
         java.util.concurrent.atomic.AtomicInteger[] axxxxxxx = var21;
   
         int axxxxxxxx;
         for (int var22 = axxxxxxxx = 0; var22 < axxx; var22 = axxxxxxxx) {
            int var25 = axxxxxxxx;
            java.util.concurrent.atomic.AtomicInteger var29 = new java.util.concurrent.atomic.AtomicInteger(axxxx[axxxxxxxx]);
            axxxxxxxx++;
            axxxxxxx[var25] = var29;
         }
   
         for (int var23 = axxxxxxxx = 0; var23 < axxx; var23 = axxxxxxxx) {
            int axxxxxxxxx = axxxxxxxx;
            int axxxxxxxxxx;
            int axxxxxxxxxxx = Math.min((axxxxxxxxxx = axxxx[axxxxxxxx]) + axx / axxx + 1, axx + counter[1]);
            axxxxxxxx++;
            var18.submit(
               new spreyba(this, axxxxxxxxxx, axxxxxxxxxxx, animationShape, counter, axx, a, ax, layerManager, options, var18, axxxxxxx, axxxxxxxxx, axxxxxx)
            );
         }
         try {
            axxxxxx.await();
         } catch (InterruptedException var17) {
            var17.printStackTrace();
         }

         var18.shutdown();
         counter[1] += axx;
      }
   private void spr_u253D__u2153_/* $VF was: spr┽⅓ */(sprgly slide, sprtxba ppt, sprgoca[] ppt2003Slide) throws sprcqq, sprpvaa {
         sprnjy a;
         if ((a = slide.spr_u250E__u2590_/* $VF was: spr┎▐ */()) == null) {
            throw new sprpvaa(
               sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "2u\u001f3\u00054\u001ed\u0014zQd\u0003q\u0002q\u001f`\u0010`\u0018{\u001f:QG\u001d}\u0015qQ}\u00024\u0013f\u001e\u007f\u0014z_"
               )
            );
         }
   
         sprnwba var18;
         label61: {
            sprwvn ax;
            sprwvn axx;
            label56: {
               sprupaa var10000 = a.spr_u2030__u2590_/* $VF was: spr‰▐ */().spr_u21C7__u2018_/* $VF was: spr⇇‘ */();
               ax = sprgoca.spr_u2579__u322D__u20DF_/* $VF was: spr╹㈭⃟ */(var10000);
               axx = sprgoca.spr_u250B__u3181_/* $VF was: spr┋ㆁ */(var10000);
               boolean var10005 = false;
               ppt2003Slide[0] = new sprgoca(this, ppt, slide.spr_u258A__u2587_/* $VF was: spr▊▇ */(), a, slide.spr_u2521__u2543_/* $VF was: spr┡╃ */(), slide.spr_u250F__u2584_/* $VF was: spr┏▄ */());
               long axxx = slide.spr_u258A__u2587_/* $VF was: spr▊▇ */().spr_u2543__u258F_/* $VF was: spr╃▏ */();
               this.spr_u2046_ = this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u224C__u2155_/* $VF was: spr≌⅕ */().spr_u250D__u3004_/* $VF was: spr┍〄 */(axxx);
               sprwmca axxxx;
               if (this.spr_u2046_ == null && (axxxx = this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2511__u322E__u20DE_/* $VF was: spr┑㈮⃞ */().spr_u250D__u3004_/* $VF was: spr┍〄 */(axxx)) != null) {
                  SlideLayoutType axxxxx = spronca.spr_u215F__u2156_/* $VF was: spr⅟⅖ */(slide.spr_u258A__u2587_/* $VF was: spr▊▇ */().spr_u2122__u258F_/* $VF was: spr™▏ */());
                  this.spr_u2046_ = (sprzlca)axxxx.spr_u224C__u2155_/* $VF was: spr≌⅕ */().getByType(axxxxx);
                  label53:
                  if (this.spr_u2046_ == null) {
                     try {
                        this.spr_u2046_ = axxxx.spr_u2157__u2155_/* $VF was: spr⅗⅕ */(axxxxx);
                        axxxx.spr_u2018_.spr_u3020__u2109_/* $VF was: spr〠℉ */(this.spr_u2046_);
                     } catch (Exception axxxxxx) {
                        axxxxxx.printStackTrace();
                        break label53;
                     }
   
                     var18 = this;
                     break label56;
                  }
               }
   
               try {
                  var18 = this;
               } catch (Exception var14) {
                  var18 = this;
                  var14.printStackTrace();
                  break label61;
               }
            }
   
            try {
               var18.spr_u232E__u2153_/* $VF was: spr⌮⅓ */(ax, axx, ppt2003Slide[0]);
            } catch (Exception var13) {
               var18 = this;
               var13.printStackTrace();
               break label61;
            }
   
            var18 = this;
         }
   
         var18.spr_u2535__u2153_/* $VF was: spr┵⅓ */();
         this.spr_u203C_ = slide.spr_u232B__u2590_/* $VF was: spr⌫▐ */();
         this.spr_uFEFF__u2014_ = slide.spr_u258A__u2587_/* $VF was: spr▊▇ */().spr_u2554__u258F_/* $VF was: spr╔▏ */();
         super.spr_u2042_ = new sprbyq();
         this.spr_u232C_ = slide.spr_u258A__u2587_/* $VF was: spr▊▇ */().spr_u2547__u258F_/* $VF was: spr╇▏ */();
         sprkky var16;
         sprkky var20;
         if ((var16 = slide.spr_u252F__u258F_/* $VF was: spr┯▏ */()) == null) {
            this.spr_u201C_ = true;
            var20 = var16;
         } else {
            this.spr_u201C_ = (var16.spr_u3027__u2585_/* $VF was: spr〧▅ */() & 4) == 0;
            var20 = var16;
         }
   
         if (var20 != null) {
            this.spr_u2539__u2153_/* $VF was: spr┹⅓ */(var16);
         }
   
         if (ppt2003Slide[0].spr_u203C_ != null && ppt2003Slide[0].spr_u203C_.spr_u2121__u2587_/* $VF was: spr℡▇ */() != null) {
            sprets ax = ppt2003Slide[0].spr_u203C_.spr_u2121__u2587_/* $VF was: spr℡▇ */();
            this.spr_u2026__u2154_/* $VF was: spr…⅔ */(ax);
         }
      }
   private void spr_u2535__u2153_/* $VF was: spr┵⅓ */() {
         if (this.spr_u2046_ != null) {
            ((ActiveSlide)this.spr_u2046_).spr_u2031_.spr_u201D_ = new sprexba(this);
         }
      }

   private com.spire.presentation.Theme spr_uFE3B__u2154_() {
      return this.spr_u2046_ != null ? this.spr_u2046_.getTheme() : this.getPresentation().spr_u2547__u2154_().spr_u251F_;
   }

   private void spr_u06E9__u2154_/* $VF was: spr۩⅔ */(sprzxy elem) throws Exception {
         this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */().spr_u258E__u258F_/* $VF was: spr▎▏ */(spr_u203B_);
         this.spr_u2031_ = sprpyq.spr_u3028__u253A_/* $VF was: spr〨┺ */(elem);
         this.spr_u2590__u2153_/* $VF was: spr▐⅓ */(elem);
         super.spr_u2042_ = new sprbyq(elem);
         this.getTimeline().spr_u254B__u2539_/* $VF was: spr╋┹ */(super.spr_u2042_);
         this.spr_u00B6_.spr_u2504__u2538_/* $VF was: spr┄┸ */(elem);
         this.spr_u201C_ = elem.spr_u00AE__u253C_/* $VF was: spr®┼ */("show", "", true);
         this.spr_u232C_ = elem.spr_u00AE__u253C_/* $VF was: spr®┼ */("showMasterSp", "", true);
         this.spr_u233B_ = elem.spr_u00AE__u253C_/* $VF was: spr®┼ */("showMasterPhAnim", "", true);
         spredz[] a;
         if ((
               a = this.spr_u203B__u2591_/* $VF was: spr※░ */()
                  .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                  .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/comments")
            ).length
            > 0) {
            com.spire.presentation.collections.CommentAuthorCollection ax = this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u244A__uFEFF__u2014_;
            com.spire.presentation.collections.CommentAuthorCollection axx = this.getPresentation().spr_u2547__u2154_/* $VF was: spr╇⅔ */().spr_u251B_;
            this.spr_u2030_ = this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2046_.spr_u257B__u2591_/* $VF was: spr╻░ */(a[0].spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
            if (this.spr_u2030_ != null) {
               Iterator axxx;
               Iterator var10000 = axxx = this.spr_u2030_.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */().iterator();
   
               while (var10000.hasNext()) {
                  sprhfr axxxx = (sprhfr)axxx.next();
                  sprhfr axxxxx = axxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("pos", axxxx.spr_u25A0__u250E_/* $VF was: spr■┎ */());
                  sprhfr axxxxxx = axxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("text", axxxx.spr_u25A0__u250E_/* $VF was: spr■┎ */());
                  long axxxxxxx = axxxx.spr_u252D__u253B_/* $VF was: spr┭┻ */("authorId", "", 0L);
                  ICommentAuthor axxxxxxxx;
                  if ((axxxxxxxx = ax.spr_u250D__u3004_/* $VF was: spr┍〄 */(axxxxxxx)) == null) {
                     axxxxxxxx = axx.spr_u250D__u3004_/* $VF was: spr┍〄 */(axxxxxxx);
                  }
   
                  if (axxxxxxxx == null) {
                     throw new com.spire.presentation.DocumentReadException(
                        new StringBuilder()
                           .insert(
                              0,
                              sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                                 "-.\u0003,\u000b/\u001aa\f8N/\u0001/\u000b9\u00072\u001a$\u00005N \u001b5\u0006.\u001coN\u0000\u001b5\u0006.\u001c\b\naSa"
                              )
                           )
                           .append(axxxxxxx & 4294967295L)
                           .append(".")
                           .toString()
                     );
                  }
   
                  float axxxxxxxxx = 0.07972906F;
                  sprgtja axxxxxxxxxx = null;
                  if ("".equals(axxxx.spr_u258B__u253B_/* $VF was: spr▋┻ */("dt", ""))) {
                     axxxxxxxxxx = new sprgtja();
                  } else {
                     axxxxxxxxxx = spruwga.spr_u2539__u06E9__uFEFF__u2014_/* $VF was: spr┹۩﻿— */(axxxx.spr_u258B__u253B_/* $VF was: spr▋┻ */("dt", ""), 2);
                  }
   
                  Comment axxxxxxxxxxx;
                  Comment var23 = axxxxxxxxxxx = new Comment(
                     axxxxxxxx,
                     axxxxxx.spr_u201D__u253B_/* $VF was: spr”┻ */(),
                     this,
                     new sprsuja(axxxxx.spr_u2588__u253B_/* $VF was: spr█┻ */("x", "", 0.0F) / axxxxxxxxx, axxxxx.spr_u2588__u253B_/* $VF was: spr█┻ */("y", "", 0.0F) / axxxxxxxxx),
                     axxxxxxxxxx
                  );
                  var23.spr_u2031_.spr_u25A5__u2539_/* $VF was: spr▥┹ */(axxxx, axxxx.spr_u25A0__u250E_/* $VF was: spr■┎ */());
                  sprhfr axxxxxxxxxxxx;
                  sprhfr axxxxxxxxxxxxx;
                  sprhfr axxxxxxxxxxxxxx;
                  if (!var23.spr_u2031_.isEmpty()
                     && (
                           axxxxxxxxxxxx = axxxxxxxxxxx.spr_u2031_
                              .spr_u253C__u253A_/* $VF was: spr┼┺ */(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("o2\"F\"E$CW\\!G-F9EQ@W\\,F'795$CP@\"H$0WDW\f"))
                        )
                        != null
                     && (
                           axxxxxxxxxxxxx = axxxxxxxxxxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */(
                              sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("5\u00063\u000b \n(\u0000&'/\b."), "http://schemas.microsoft.com/office/powerpoint/2012/main"
                           )
                        )
                        != null
                     && (
                           axxxxxxxxxxxxxx = axxxxxxxxxxxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */(
                              sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("d\u0010f\u0014z\u0005W\u001c"), axxxxxxxxxxxxx.spr_u25A0__u250E_/* $VF was: spr■┎ */()
                           )
                        )
                        != null) {
                     String axxxxxxxxxxxxxxx = axxxxxxxxxxxxxx.spr_u251B__u253B_/* $VF was: spr┛┻ */("authorId");
                     String var10001 = axxxxxxxxxxxxxx.spr_u251B__u253B_/* $VF was: spr┛┻ */("idx");
                     axxxxxxxxxxx.spr_u203C_ = Integer.parseInt(axxxxxxxxxxxxxxx);
                     axxxxxxxxxxx.spr_u00A9_ = Integer.parseInt(var10001);
                  }
   
                  axxxxxxxxxxx.spr_u00A7_ = axxxx.spr_u251F__u253B_/* $VF was: spr┟┻ */("idx", "", 0);
                  var10000 = axxx;
                  sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(this.spr_u00A7_, axxxxxxxxxxx);
                  axxxxxxxx.getCommentsList().spr_u2501__u3020_/* $VF was: spr━〠 */(axxxxxxxxxxx);
               }
            }
         } else {
            this.spr_u2509__u2153_/* $VF was: spr┉⅓ */();
         }
   
         spredz[] var20;
         if ((
               var20 = this.spr_u203B__u2591_/* $VF was: spr※░ */()
                  .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                  .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.openxmlformats.org/officeDocument/2006/relationships/themeOverride")
            ).length
            > 0) {
            spryfz var21 = this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2046_.spr_u257B__u2591_/* $VF was: spr╻░ */(var20[0].spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
            this.spr_uFE3B_.spr_u2503__u2156_/* $VF was: spr┃⅖ */(this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2046_, var21);
         }
      }

   private void spr_u2509__u2153_/* $VF was: spr┉⅓ */() throws com.spire.presentation.DocumentReadException, com.spire.presentation.DocumentEditException {
         spredz[] a;
         if ((
                  a = this.spr_u203B__u2591_/* $VF was: spr※░ */()
                     .spr_u322F__u20E0__u253B_/* $VF was: spr㈯⃠┻ */()
                     .spr_u253B__u2590_/* $VF was: spr┻▐ */("http://schemas.microsoft.com/office/2018/10/relationships/comments")
               )
               != null
            && a.length > 0
            && a[0] != null
            && this.spr_u203B__u2591_/* $VF was: spr※░ */() != null
            && this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2046_ != null) {
            this.spr_u2030_ = this.spr_u203B__u2591_/* $VF was: spr※░ */().spr_u2046_.spr_u257B__u2591_/* $VF was: spr╻░ */(a[0].spr_u2504__u21C7_/* $VF was: spr┄⇇ */());
            if (this.spr_u2030_ != null) {
               if (this.getPresentation() == null || ((com.spire.presentation._Presentation)this.getPresentation()).spr_u2031_ == null || ((com.spire.presentation._Presentation)this.getPresentation()).spr_u2031_.spr_u244A__uFEFF__u2014_ == null || this.spr_u2030_.spr_u00B6_ == null) {
                  return;
               }
   
               com.spire.presentation.collections.CommentAuthorCollection ax = ((com.spire.presentation._Presentation)this.getPresentation()).spr_u2031_.spr_u244A__uFEFF__u2014_;
               com.spire.presentation.collections.CommentAuthorCollection axx = ((com.spire.presentation._Presentation)this.getPresentation()).spr_u2031_.spr_u251B_;
               Iterator axxx = this.spr_u2030_.spr_u00B6_.spr_u252F__u253B_/* $VF was: spr┯┻ */().iterator();
   
               while (axxx.hasNext()) {
                  sprhfr axxxx;
                  sprhfr var10000 = axxxx = (sprhfr)axxx.next();
                  String axxxxx = var10000.spr_u258A__u253B_/* $VF was: spr▊┻ */("authorId", "", "");
                  String axxxxxx = var10000.spr_u251B__u253B_/* $VF was: spr┛┻ */("status");
                  String axxxxxxx = var10000.spr_u251B__u253B_/* $VF was: spr┛┻ */("assignedTo");
                  ICommentAuthor axxxxxxxx;
                  if ((axxxxxxxx = ax.spr_u2509__u2516_/* $VF was: spr┉┖ */(axxxxx)) == null) {
                     axxxxxxxx = axx.spr_u2509__u2516_/* $VF was: spr┉┖ */(axxxxx);
                  }
   
                  if (axxxxxxxx == null) {
                  }
   
                  sprxbca axxxxxxxxx = new sprxbca(null);
                  axxxxxxxxx.spr_u2587__u2539_/* $VF was: spr▇┹ */(axxxx, "txBody", axxxx.spr_u25A0__u250E_/* $VF was: spr■┎ */());
                  String axxxxxxxxxx = axxxx.spr_u258A__u253B_/* $VF was: spr▊┻ */("id", "", "");
                  sprgtja axxxxxxxxxxx = null;
                  if ("".equals(axxxx.spr_u258B__u253B_/* $VF was: spr▋┻ */("created", ""))) {
                     axxxxxxxxxxx = new sprgtja();
                  } else {
                     axxxxxxxxxxx = spruwga.spr_u2539__u06E9__uFEFF__u2014_/* $VF was: spr┹۩﻿— */(axxxx.spr_u258B__u253B_/* $VF was: spr▋┻ */("created", ""), 2);
                  }
   
                  Comment axxxxxxxxxxxx = new Comment(axxxxxxxxxx, axxxxxxxx, axxxxxxxxx, this, axxxxxxxxxxx, axxxxxx, axxxxxxx);
                  if (axxxxxxxx == null) {
                     axxxxxxxxxxxx.spr_u2020_ = axxxxx;
                  }
   
                  sprhfr axxxxxxxxxxxxx;
                  if ((axxxxxxxxxxxxx = axxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("deMkLst", "http://schemas.microsoft.com/office/drawing/2013/main/command")) != null) {
                     axxxxxxxxxxxx.spr_u2046_ = axxxxxxxxxxxxx;
                  }
   
                  sprhfr axxxxxxxxxxxxxx;
                  if ((axxxxxxxxxxxxxx = axxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("txMkLst", "http://schemas.microsoft.com/office/drawing/2013/main/command")) != null) {
                     axxxxxxxxxxxx.spr_u2026_ = axxxxxxxxxxxxxx;
                  }
   
                  sprhfr axxxxxxxxxxxxxxx;
                  if ((axxxxxxxxxxxxxxx = axxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("sldMkLst", "http://schemas.microsoft.com/office/powerpoint/2013/main/command")) != null
                     )
                   {
                     axxxxxxxxxxxx.spr_u203B_ = axxxxxxxxxxxxxxx;
                  }
   
                  sprhfr axxxxxxxxxxxxxxxx;
                  if ((axxxxxxxxxxxxxxxx = axxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("pos", "http://schemas.microsoft.com/office/powerpoint/2018/8/main")) != null) {
                     float axxxxxxxxxxxxxxxxx = 0.07972906F;
                     sprsuja axxxxxxxxxxxxxxxxxx = new sprsuja(
                        axxxxxxxxxxxxxxxx.spr_u2588__u253B_/* $VF was: spr█┻ */("x", "", 0.0F) / axxxxxxxxxxxxxxxxx,
                        axxxxxxxxxxxxxxxx.spr_u2588__u253B_/* $VF was: spr█┻ */("y", "", 0.0F) / axxxxxxxxxxxxxxxxx
                     );
                     axxxxxxxxxxxx.spr_u252B__u2157_/* $VF was: spr┫⅗ */(axxxxxxxxxxxxxxxxxx);
                  }
   
                  sprhfr var22;
                  if ((var22 = axxxx.spr_u2120__u253A_/* $VF was: spr℠┺ */("replyLst", "http://schemas.microsoft.com/office/powerpoint/2018/8/main")) != null) {
                     axxxxxxxxxxxx.spr_u00AE_ = var22;
                  }
   
                  axxxxxxxxxxxx.spr_u2031_.spr_u25A5__u2539_/* $VF was: spr▥┹ */(axxxx, axxxx.spr_u25A0__u250E_/* $VF was: spr■┎ */());
                  this.spr_u00A7_.add(axxxxxxxxxxxx);
                  if (axxxxxxxx != null) {
                     axxxxxxxx.getCommentsList().spr_u2501__u3020_/* $VF was: spr━〠 */(axxxxxxxxxxxx);
                  }
               }
            }
         }
      }

   private void spr_u201D__u2154_/* $VF was: spr”⅔ */(GroupShape groupShape, Shape shape) {
         sprnpz a;
         if ((a = groupShape.spr_u222F__u2540_/* $VF was: spr∯╀ */()) != null) {
            boolean ax = a.spr_u2534__u2578_/* $VF was: spr┴╸ */();
            boolean axx = a.spr_u2590__u2578_/* $VF was: spr▐╸ */();
            sprnpz axxx;
            if ((axxx = shape.spr_u222F__u2540_/* $VF was: spr∯╀ */()) == null) {
               return;
            }
   
            if (ax) {
               axxx.spr_u2159__u254B_/* $VF was: spr⅙╋ */(ax);
               axxx.spr_u257B__u2540_/* $VF was: spr╻╀ */(axxx.spr_u250C__u00B6_/* $VF was: spr┌¶ */() + 180.0F);
            }
   
            if (axx) {
               axxx.spr_u250A__u2578_/* $VF was: spr┊╸ */(axx);
               axxx.spr_u257B__u2540_/* $VF was: spr╻╀ */(axxx.spr_u250C__u00B6_/* $VF was: spr┌¶ */() + 180.0F);
            }
         }
      }


   private static void spr_u2538__u2153_/* $VF was: spr┸⅓ */(IShape shape, String matchedString, String newValue, PortionFormatEx format) {
         if (shape instanceof GroupShape) {
            GroupShape a = (GroupShape)shape;
   
            int ax;
            for (int var10000 = ax = 0; var10000 < a.getShapes().getCount(); var10000 = ax) {
               IShape var10 = a.getShapes().get(ax);
               ax++;
               spr_u2538__u2153_/* $VF was: spr┸⅓ */(var10, matchedString, newValue, format);
            }
         } else {
            if (shape instanceof sprenr) {
               sprenr var8;
               spr_u232E__u2154_/* $VF was: spr⌮⅔ */((var8 = (sprenr)shape).getTextFrame(), matchedString, newValue, format);
               return;
            }
   
            if (shape instanceof sprdgca) {
               sprdgca a = (sprdgca)shape;
   
               int ax;
               int var9;
               for (int var11 = var9 = 0; var11 < a.getTableRows().getCount(); var11 = ++var9) {
                  for (int var12 = ax = 0; var12 < a.getColumnsList().getCount(); var12 = ax) {
                     ITextFrameProperties var13 = a.get(ax, var9).getTextFrame();
                     ax++;
                     spr_u232E__u2154_/* $VF was: spr⌮⅔ */(var13, matchedString, newValue, format);
                  }
               }
            }
         }
      }


   private static void spr_u232E__u2154_/* $VF was: spr⌮⅔ */(ITextFrameProperties textFrame, String matchedString, String newValue, PortionFormatEx format) {
         if (textFrame != null && textFrame.getText() != null && !"".equals(textFrame.getText())) {
            int a;
            for (int var10000 = a = 0; var10000 < textFrame.getParagraphs().getCount(); var10000 = ++a) {
               ParagraphEx ax = textFrame.getParagraphs().get(a);
   
               int axx;
               for (int var20 = axx = 0; var20 < ax.getTextRanges().getCount(); var20 = ++axx) {
                  PortionEx axxx = ax.getTextRanges().get(axx);
                  int axxxx = 0;
                  int axxxxx = -1;
                  sprvrx axxxxxx = new sprvrx();
                  PortionEx var21 = axxx;
   
                  while ((axxxxx = var21.getText().indexOf(matchedString, axxxx)) >= 0) {
                     var21 = axxx;
                     axxxxxx.add(axxxxx);
                     axxxx = axxxxx + matchedString.length();
                  }
   
                  int axxxxxxx;
                  for (int var22 = axxxxxxx = axxxxxx.size() - 1; var22 >= 0; var22 = --axxxxxxx) {
                     PortionEx axxxxxxxx = null;
   
                     try {
                        axxxxxxxx = new PortionEx(newValue);
                        axxxxxxxx.getFormat().spr_u2242__u2156_/* $VF was: spr≂⅖ */(format);
                        int axxxxxxxxx = (Integer)axxxxxx.get(axxxxxxx);
                        String axxxxxxxxxx = axxx.getText();
                        if (axxxxxxxxx == 0) {
                           ax.getTextRanges().insert(axx, axxxxxxxx);
                           axxx.setText(axxxxxxxxxx.substring(axxxxxxxxx + matchedString.length()));
                        } else {
                           axxx.setText(axxxxxxxxxx.substring(0, axxxxxxxxx));
                           ax.getTextRanges().insert(axx + 1, axxxxxxxx);
                           if (axxxxxxxxx + matchedString.length() < axxxxxxxxxx.length()) {
                              String axxxxxxxxxxx = axxxxxxxxxx.substring(axxxxxxxxx + matchedString.length());
                              PortionEx axxxxxxxxxxxx = new PortionEx(axxxxxxxxxxx);
                              axxxxxxxxxxxx.getFormat().spr_u2242__u2156_/* $VF was: spr≂⅖ */(axxx.getFormat());
                              ax.getTextRanges().insert(axx + 2, axxxxxxxxxxxx);
                           }
                        }
                     } catch (Exception axxxxxxxxx) {
                        axxxxxxxxx.printStackTrace();
                     }
                  }
               }
            }
         }
      }


   private void spr_u00A7__u2154_/* $VF was: spr§⅔ */(String matchedString, String newValue, boolean caseSensitive, boolean all) {
         if (matchedString != null && newValue != null) {
            if (!matchedString.equals("") && !matchedString.equals(newValue)) {
               if (!caseSensitive) {
                  matchedString = matchedString.toLowerCase();
               }
   
               int a;
               for (int var10000 = a = 0; var10000 < this.getShapes().getCount(); var10000 = ++a) {
                  if (this.getShapes().get(a) instanceof GroupShape) {
                     Iterator ax = ((GroupShape)this.getShapes().get(a)).getShapes().iterator();
   
                     while (ax.hasNext()) {
                        Object axx;
                        if ((axx = ax.next()) instanceof sprenr) {
                           sprenr axxx = (sprenr)axx;
                           Boolean axxxx = this.spr_u215F__u3028_/* $VF was: spr⅟〨 */(matchedString, newValue, (boolean)caseSensitive, (boolean)all, axxx);
                           if (!all && axxxx) {
                              return;
                           }
                        }
                     }
                  } else if (this.getShapes().get(a) instanceof sprenr || this.getShapes().get(a) instanceof sprdgca) {
                     Shape ax = (Shape)this.getShapes().get(a);
                     Boolean axx = this.spr_u215F__u3028_/* $VF was: spr⅟〨 */(matchedString, newValue, (boolean)caseSensitive, (boolean)all, ax);
                     if (!all && axx) {
                        return;
                     }
                  }
               }
            }
         } else {
            throw new sprquha(
               sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "y\u0010`\u0012|\u0014p\"`\u0003}\u001fsQu\u001fpQz\u0014c'u\u001da\u00144\u0012u\u001f4\u001f{\u00054\u0013qQz\u0004x\u001d"
               )
            );
         }
      }


   private boolean spr_u215F__u3028_/* $VF was: spr⅟〨 */(String matchedString, String newValue, boolean caseSensitive, boolean all, Shape shape) {
         if (shape instanceof sprenr) {
            return this.spr_u253F__u2153_/* $VF was: spr┿⅓ */(matchedString, newValue, (boolean)caseSensitive, (boolean)all, ((sprenr)shape).getTextFrame());
         }
   
         if (!(shape instanceof sprdgca)) {
            return false;
         }
   
         sprdgca a = (sprdgca)shape;
         boolean ax = false;
   
         int axx;
         int axxx;
         for (int var10000 = axx = 0; var10000 < a.getTableRows().getCount(); var10000 = ++axx) {
            for (int var10 = axxx = 0; var10 < a.getColumnsList().getCount(); var10 = ++axxx) {
               ax = this.spr_u253F__u2153_/* $VF was: spr┿⅓ */(
                  matchedString, newValue, (boolean)caseSensitive, (boolean)all, a.getTableRows().get(axx).get(axxx).getTextFrame()
               );
               if (!all && ax) {
                  return true;
               }
            }
         }
   
         return ax;
      }


   private boolean spr_u253F__u2153_/* $VF was: spr┿⅓ */(String matchedString, String newValue, boolean caseSensitive, boolean all, ITextFrameProperties textFrame) {
         if (textFrame == null) {
            return false;
         }
   
         String a = matchedString;
         String ax = textFrame.getText();
         if (!caseSensitive) {
            ax = ax.toLowerCase();
         }
   
         int axx;
         if (ax.contains(matchedString)) {
            for (int var10000 = axx = 0; var10000 < textFrame.getParagraphs().getCount(); var10000 = ++axx) {
               ParagraphEx axxx;
               String axxxx = (axxx = textFrame.getParagraphs().get(axx)).getText();
               if (!caseSensitive) {
                  axxxx = axxx.getText().toLowerCase();
               }
   
               int axxxxx = axxxx.indexOf(matchedString);
   
               int axxxxxx;
               for (int var17 = axxxxxx = 0; var17 < axxx.getTextRanges().getCount() && axxxxx >= 0; var17 = ++axxxxxx) {
                  PortionEx axxxxxxx = axxx.getTextRanges().get(axxxxxx);
                  if (axxxxx >= axxxxxxx.getText().length()) {
                     axxxxx -= axxxxxxx.getText().length();
                  } else if (axxxxx < axxxxxxx.getText().length()) {
                     if (axxxxx + matchedString.length() <= axxxxxxx.getText().length()) {
                        String axxxxxxxx = "";
                        if (axxxxx >= 1) {
                           axxxxxxxx = axxxxxxx.getText().substring(0, axxxxx - 1);
                        }
   
                        String axxxxxxxxx = axxxxxxx.getText().substring(axxxxx + matchedString.length());
                        axxxxxxx.setText(axxxxxxxx + axxxxxxxxx);
                        if (matchedString.length() == a.length()) {
                           axxxxxxx.setText(new StringBuilder().insert(0, axxxxxxxx).append(newValue).append(axxxxxxxxx).toString());
                        }
   
                        axxxxx = (!caseSensitive ? axxx.getText().toLowerCase() : axxx.getText()).indexOf(a);
                        matchedString = a;
                        axxxxxx = -1;
                        if (!all) {
                           return true;
                        }
                     } else {
                        String axxxxxxxx = matchedString.substring(0, axxxxxxx.getText().length() - axxxxx);
                        axxxxxxx.setText(axxxxxxx.getText().substring(0, axxxxx));
                        if (matchedString.length() == a.length()) {
                           axxxxxxx.setText(new StringBuilder().insert(0, axxxxxxx.getText()).append(newValue).toString());
                        }
   
                        matchedString = matchedString.substring(axxxxxxxx.length());
                        axxxxx = 0;
                     }
                  }
               }
            }
         }
   
         return false;
      }


private void spr_u2018__u2153_/* $VF was: spr‘⅓ */(sprzlca layout) {
         if (layout != null && layout.spr_u222F__u2026_/* $VF was: spr∯… */() != this.spr_u222F__u2026_/* $VF was: spr∯… */()) {
            try {
               throw new com.spire.presentation.DocumentEditException(
                  sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                     "=-\u0007%\u000ba\u0000.\u001aa\f$\u0002.\u0000&N6\u00075\u0006a\u001d \u0003$N1\u001c$\u001d$\u00005\u000f5\u0007.\u0000o"
                  )
               );
            } catch (com.spire.presentation.DocumentEditException a) {
               a.printStackTrace();
            }
         }
      }

private void spr_u06E9__u2153_/* $VF was: spr۩⅓ */() {
         if (this.spr_u2046_ != null) {
            ((ActiveSlide)this.spr_u2046_).spr_u2031_.spr_u201D_ = new sprkbca(this);
         }
      }

private void spr_u2021__u2153_/* $VF was: spr‡⅓ */() throws Exception {
         if (this.spr_u2046_ != null) {
            sprwoca.spr_u2328__u2156_/* $VF was: spr⌨⅖ */(this);
         }
      }

private void spr_u2019__u2153_/* $VF was: spr’⅓ */() throws sprcqq {
         if (this.spr_u2046_ != null) {
            try {
               this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u253D__u2154_/* $VF was: spr┽⅔ */().spr_u257D__u2156_/* $VF was: spr╽⅖ */(this, this.spr_u250D__u2153_/* $VF was: spr┍⅓ */());
            } catch (Exception a) {
               a.printStackTrace();
            }
         }
      }

   private void spr_u224B__u2154_/* $VF was: spr≋⅔ */() {
         sprhfr[] a;
         if ((
               a = this.spr_u25CF__u2153_/* $VF was: spr●⅓ */()
                  .spr_u2120__u253A_/* $VF was: spr℠┺ */("spTree", "http://schemas.openxmlformats.org/presentationml/2006/main")
                  .spr_u2122__u253C_/* $VF was: spr™┼ */("AlternateContent", "http://schemas.openxmlformats.org/markup-compatibility/2006")
            )
            != null) {
            sprhfr[] ax = a;
            int axx = a.length;
   
            int axxx;
            for (int var10000 = axxx = 0; var10000 < axx; var10000 = ++axxx) {
               sprhfr axxxx;
               sprhfr axxxxx = (axxxx = ax[axxx]).spr_u2120__u253A_/* $VF was: spr℠┺ */("Choice", "http://schemas.openxmlformats.org/markup-compatibility/2006");
   
               int axxxxxx;
               for (int var9 = axxxxxx = 0; var9 < this.getShapes().getCount(); var9 = ++axxxxxx) {
                  Shape axxxxxxx;
                  if ((axxxxxxx = (Shape)this.getShapes().get(axxxxxx)).spr_u2021_ == axxxx && !(axxxxxxx instanceof sprebca)) {
                     axxxxx.spr_u2554__u253B_/* $VF was: spr╔┻ */(axxxxxxx.spr_uFE3B_);
                     this.getShapes().remove(axxxxxxx);
                     break;
                  }
               }
            }
         }
      }


   private void spr_u2121__u2153_/* $VF was: spr℡⅓ */(sprdtz canvas, spralq imageCache, sprjhca renderingOptions) throws Exception {
         new GraphicFrame(
            0.0,
            0.0,
            this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().getSize().getWidth(),
            this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().getSize().getHeight(),
            false,
            false,
            0.0F
         );
         new spraeca(this, imageCache, renderingOptions);
         spreoaa a = new spreoaa(this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u252B__u25A0_/* $VF was: spr┫■ */(), 72.0F);
         a.spr_u257F__u00A7_/* $VF was: spr╿§ */(sprmqja.spr_u2586__u2547_/* $VF was: spr▆╇ */());
         a.spr_u2553__u250E_/* $VF was: spr╓┎ */(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u000b-\u0018$\u001a(\r "));
         a.spr_u2120__u25A4_/* $VF was: spr℠▤ */((short)15);
         String ax = sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("G\u0001}\u0003q_D\u0003q\u0002q\u001f`\u0010`\u0018{\u001f");
         sprsuja axx = new sprsuja(0.0F, 15.0F);
         sprphja axxx = canvas.spr_u2120__u25A0_/* $VF was: spr℠■ */(ax, axx, a);
         canvas.spr_u2507__u25A1_/* $VF was: spr┇□ */(ax, new sprgeja(axx, axxx), a);
         spreoaa axxxx = new spreoaa(this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u252B__u25A0_/* $VF was: spr┫■ */(), 72.0F);
         axxxx.spr_u257F__u00A7_/* $VF was: spr╿§ */(sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */());
         axxxx.spr_u2553__u250E_/* $VF was: spr╓┎ */(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u000b-\u0018$\u001a(\r "));
         axxxx.spr_u2120__u25A4_/* $VF was: spr℠▤ */((short)9);
         String axxxxx = sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "7f\u0014qQb\u0014f\u0002}\u001ezQ}\u00024\u001d}\u001c}\u0005q\u00154\u0005{Q%A4\u0001f\u0014g\u0014z\u0005u\u0005}\u001ezQg\u001d}\u0015q\u0002:Q@\u0019}\u00024\u001d}\u001c}\u0005}\u001ezQ}\u00024\u0014z\u0017{\u0003w\u0014pQp\u0004f\u0018z\u00164\u0003q\u0010p\u0018z\u00164\u001efQc\u0003}\u0005}\u001fsQD!@]4!D%L_"
         );
         sprsuja axxxxxx = new sprsuja(20.0F, 40.0F);
         sprphja axxxxxxx = canvas.spr_u2120__u25A0_/* $VF was: spr℠■ */(axxxxx, axxxxxx, axxxx);
         canvas.spr_u2507__u25A1_/* $VF was: spr┇□ */(axxxxx, new sprgeja(axxxxxx, axxxxxxx), axxxx);
         spreoaa axxxxxxxx = new spreoaa(this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u252B__u25A0_/* $VF was: spr┫■ */(), 72.0F);
         axxxxxxxx.spr_u257F__u00A7_/* $VF was: spr╿§ */(sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */());
         axxxxxxxx.spr_u2553__u250E_/* $VF was: spr╓┎ */(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u000b-\u0018$\u001a(\r "));
         axxxxxxxx.spr_u2120__u25A4_/* $VF was: spr℠▤ */((short)9);
         String axxxxxxxxx = sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "C\u0019q\u001f4\u0012{\u001fb\u0014f\u0005}\u001fsQD\u001ec\u0014f!{\u0018z\u00054\u0017}\u001dq\u00024\u0005{QD5R]L!G]\\%Y=4\u0010z\u001548Y0S48Qm\u001eaQw\u0010zQ{\u001fx\b4\u0016q\u00054\u0005|\u00144\u0017}\u0003g\u00054@$Qd\u0010s\u0014gQ{\u00174\u0017}\u001dq_"
         );
         sprsuja axxxxxxxxxx = new sprsuja(20.0F, 55.0F);
         sprphja axxxxxxxxxxx = canvas.spr_u2120__u25A0_/* $VF was: spr℠■ */(axxxxxxxxx, axxxxxxxxxx, axxxxxxxx);
         canvas.spr_u2507__u25A1_/* $VF was: spr┇□ */(axxxxxxxxx, new sprgeja(axxxxxxxxxx, axxxxxxxxxxx), axxxxxxxx);
         spreoaa axxxxxxxxxxxx = new spreoaa(this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u252B__u25A0_/* $VF was: spr┫■ */(), 72.0F);
         axxxxxxxxxxxx.spr_u257F__u00A7_/* $VF was: spr╿§ */(sprmqja.spr_u2519__u2547_/* $VF was: spr┙╇ */());
         axxxxxxxxxxxx.spr_u2509__u3180_/* $VF was: spr┉ㆀ */(true);
         axxxxxxxxxxxx.spr_u2553__u250E_/* $VF was: spr╓┎ */(sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("\t\u000b-\u0018$\u001a(\r "));
         axxxxxxxxxxxx.spr_u2120__u25A4_/* $VF was: spr℠▤ */((short)10);
         String axxxxxxxxxxxxx = sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "$d\u0016f\u0010p\u00144\u0005{QW\u001ey\u001cq\u0003w\u0018u\u001d44p\u0018`\u0018{\u001f4\u001erQG\u0001}\u0003q_D\u0003q\u0002q\u001f`\u0010`\u0018{\u001f"
         );
         sprsuja axxxxxxxxxxxxxx = new sprsuja(20.0F, 80.0F);
         sprphja axxxxxxxxxxxxxxx = canvas.spr_u2120__u25A0_/* $VF was: spr℠■ */(axxxxxxxxxxxxx, axxxxxxxxxxxxxx, axxxxxxxxxxxx);
         canvas.spr_u2507__u25A1_/* $VF was: spr┇□ */(axxxxxxxxxxxxx, new sprgeja(axxxxxxxxxxxxxx, axxxxxxxxxxxxxxx), axxxxxxxxxxxx);
      }


   private void spr_u257D__u2153_/* $VF was: spr╽⅓ */(sprdtz canvas, spralq imageCache, sprjhca renderingOptions) throws Exception {
         new GraphicFrame(
            0.0,
            0.0,
            this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().getSize().getWidth(),
            this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2539__u2589_/* $VF was: spr┹▉ */().getSize().getHeight(),
            false,
            false,
            0.0F
         );
         new spraeca(this, imageCache, renderingOptions);
         spreoaa a = new spreoaa(this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u252B__u25A0_/* $VF was: spr┫■ */(), 72.0F);
         a.spr_u257F__u00A7_/* $VF was: spr╿§ */(sprmqja.spr_u2586__u2547_/* $VF was: spr▆╇ */());
         a.spr_u2553__u250E_/* $VF was: spr╓┎ */(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("9q\u001db\u0014`\u0018w\u0010"));
         a.spr_u2120__u25A4_/* $VF was: spr℠▤ */((short)15);
         String ax = sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */("=1\u00073\u000bo>3\u000b2\u000b/\u001a \u001a(\u0001/");
         sprsuja axx = new sprsuja(0.0F, 15.0F);
         sprphja axxx = canvas.spr_u2120__u25A0_/* $VF was: spr℠■ */(ax, axx, a);
         canvas.spr_u2507__u25A1_/* $VF was: spr┇□ */(ax, new sprgeja(axx, axxx), a);
         spreoaa axxxx = new spreoaa(this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u252B__u25A0_/* $VF was: spr┫■ */(), 72.0F);
         axxxx.spr_u257F__u00A7_/* $VF was: spr╿§ */(sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */());
         axxxx.spr_u2553__u250E_/* $VF was: spr╓┎ */(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("9q\u001db\u0014`\u0018w\u0010"));
         axxxx.spr_u2120__u25A4_/* $VF was: spr℠▤ */((short)9);
         String axxxxx = sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0004\u00161\u00073\u000b%N-\u0007\"\u000b/\u001d$N(\u001da\u0002(\u0003(\u001a$\na\u001a.Np^a\u001e3\u000b2\u000b/\u001a \u001a(\u0001/N2\u0002(\n$\u001do"
         );
         sprsuja axxxxxx = new sprsuja(20.0F, 40.0F);
         sprphja axxxxxxx = canvas.spr_u2120__u25A0_/* $VF was: spr℠■ */(axxxxx, axxxxxx, axxxx);
         canvas.spr_u2507__u25A1_/* $VF was: spr┇□ */(axxxxx, new sprgeja(axxxxxx, axxxxxxx), axxxx);
         spreoaa axxxxxxxx = new spreoaa(this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u252B__u25A0_/* $VF was: spr┫■ */(), 72.0F);
         axxxxxxxx.spr_u257F__u00A7_/* $VF was: spr╿§ */(sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */());
         axxxxxxxx.spr_u2553__u250E_/* $VF was: spr╓┎ */(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("9q\u001db\u0014`\u0018w\u0010"));
         axxxxxxxx.spr_u2120__u25A4_/* $VF was: spr℠▤ */((short)9);
         String axxxxxxxxx = sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "9)\u000b/N\"\u0001/\u0018$\u001c5\u0007/\ta>.\u0019$\u001c\u0011\u0001(\u00005N'\u0007-\u000b2N5\u0001a>\u0005(m6\u0011=m&\u0015#\rN \u0000%N\b#\u0000)\u0004Ba\u0017.\u001ba\r \u0000a\u0001/\u00028N&\u000b5N5\u0006$N'\u00073\u001d5Np^a\u001e \t$\u001da\u0001'N'\u0007-\u000bo"
         );
         sprsuja axxxxxxxxxx = new sprsuja(20.0F, 55.0F);
         sprphja axxxxxxxxxxx = canvas.spr_u2120__u25A0_/* $VF was: spr℠■ */(axxxxxxxxx, axxxxxxxxxx, axxxxxxxx);
         canvas.spr_u2507__u25A1_/* $VF was: spr┇□ */(axxxxxxxxx, new sprgeja(axxxxxxxxxx, axxxxxxxxxxx), axxxxxxxx);
         spreoaa axxxxxxxxxxxx = new spreoaa(this.spr_u222F__u2026_/* $VF was: spr∯… */().spr_u252B__u25A0_/* $VF was: spr┫■ */(), 72.0F);
         axxxxxxxxxxxx.spr_u257F__u00A7_/* $VF was: spr╿§ */(sprmqja.spr_u2519__u2547_/* $VF was: spr┙╇ */());
         axxxxxxxxxxxx.spr_u2509__u3180_/* $VF was: spr┉ㆀ */(true);
         axxxxxxxxxxxx.spr_u2553__u250E_/* $VF was: spr╓┎ */(sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */("9q\u001db\u0014`\u0018w\u0010"));
         axxxxxxxxxxxx.spr_u2120__u25A4_/* $VF was: spr℠▤ */((short)10);
         String axxxxxxxxxxxxx = sprhjea.spr_u2156__u201C_/* $VF was: spr⅖“ */(
            "\u0013\u000b/\u000b6N8\u00014\u001ca\u0002(\u001d$\u0000\"\u000ba\u0001'N\u0012\u001e(\u001c$@\u0011\u001c$\u001d$\u00005\u000f5\u0007.\u0000o"
         );
         sprsuja axxxxxxxxxxxxxx = new sprsuja(20.0F, 80.0F);
         sprphja axxxxxxxxxxxxxxx = canvas.spr_u2120__u25A0_/* $VF was: spr℠■ */(axxxxxxxxxxxxx, axxxxxxxxxxxxxx, axxxxxxxxxxxx);
         canvas.spr_u2507__u25A1_/* $VF was: spr┇□ */(axxxxxxxxxxxxx, new sprgeja(axxxxxxxxxxxxxx, axxxxxxxxxxxxxxx), axxxxxxxxxxxx);
      }

   private void spr_u25A0__u2153_/* $VF was: spr■⅓ */(String matchedString, String newValue, boolean caseSensitive, boolean all) {
         if (matchedString != null && newValue != null) {
            if (!matchedString.equals("") && !matchedString.equals(newValue)) {
               if (!caseSensitive) {
                  matchedString = matchedString.toLowerCase();
               }
   
               int a;
               for (int var10000 = a = 0; var10000 < super.spr_u232D_.getShapes().getCount(); var10000 = ++a) {
                  if (super.spr_u232D_.getShapes().get(a) instanceof GroupShape) {
                     Iterator ax = ((GroupShape)super.spr_u232D_.getShapes().get(a)).getShapes().iterator();
   
                     while (ax.hasNext()) {
                        Object axx;
                        if ((axx = ax.next()) instanceof sprenr) {
                           sprenr axxx = (sprenr)axx;
                           boolean axxxx = this.spr_u2582__u2153_/* $VF was: spr▂⅓ */(matchedString, newValue, (boolean)caseSensitive, (boolean)all, axxx);
                           if (!all && axxxx) {
                              return;
                           }
                        }
                     }
                  } else if (super.spr_u232D_.getShapes().get(a) instanceof sprenr || super.spr_u232D_.getShapes().get(a) instanceof sprdgca) {
                     Shape ax = (Shape)super.spr_u232D_.getShapes().get(a);
                     boolean axx = this.spr_u2582__u2153_/* $VF was: spr▂⅓ */(matchedString, newValue, (boolean)caseSensitive, (boolean)all, ax);
                     if (!all && axx) {
                        return;
                     }
                  }
               }
            }
         } else {
            throw new sprquha(
               sprchm.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "y\u0010`\u0012|\u0014p\"`\u0003}\u001fsQu\u001fpQz\u0014c'u\u001da\u00144\u0012u\u001f4\u001f{\u00054\u0013qQz\u0004x\u001d"
               )
            );
         }
      }

   private boolean spr_u2582__u2153_/* $VF was: spr▂⅓ */(String matchedString, String newValue, boolean caseSensitive, boolean all, Shape shape) {
         if (shape instanceof sprenr) {
            return this.spr_u246B__u2154_/* $VF was: spr⑫⅔ */(matchedString, newValue, (boolean)caseSensitive, (boolean)all, ((sprenr)shape).getTextFrame());
         }
   
         if (!(shape instanceof sprdgca)) {
            return false;
         }
   
         sprdgca a = (sprdgca)shape;
         boolean ax = false;
   
         int axx;
         int axxx;
         for (int var10000 = axx = 0; var10000 < a.getTableRows().getCount(); var10000 = ++axx) {
            for (int var10 = axxx = 0; var10 < a.getColumnsList().getCount(); var10 = ++axxx) {
               ax = this.spr_u246B__u2154_/* $VF was: spr⑫⅔ */(matchedString, newValue, (boolean)caseSensitive, (boolean)all, a.get(axxx, axx).getTextFrame());
               if (!all && ax) {
                  return true;
               }
            }
         }
   
         return ax;
      }

   private boolean spr_u246B__u2154_/* $VF was: spr⑫⅔ */(String matchedString, String newValue, boolean caseSensitive, boolean all, ITextFrameProperties textFrame) {
         if (textFrame == null) {
            return false;
         }
   
         String a = matchedString;
         String ax = textFrame.getText();
         if (!caseSensitive) {
            ax = ax.toLowerCase();
         }
   
         int axx;
         if (ax.contains(matchedString)) {
            for (int var10000 = axx = 0; var10000 < textFrame.getParagraphs().getCount(); var10000 = ++axx) {
               ParagraphEx axxx;
               String axxxx = (axxx = textFrame.getParagraphs().get(axx)).getText();
               if (!caseSensitive) {
                  axxxx = axxx.getText().toLowerCase();
               }
   
               int axxxxx = axxxx.indexOf(matchedString);
   
               int axxxxxx;
               for (int var16 = axxxxxx = 0; var16 < axxx.getTextRanges().getCount() && axxxxx >= 0; var16 = ++axxxxxx) {
                  PortionEx axxxxxxx = axxx.getTextRanges().get(axxxxxx);
                  StringBuilder axxxxxxxx = new StringBuilder();
                  axxxxxxxx.append(axxxxxxx.getText());
                  if (axxxxx >= axxxxxxx.getText().length()) {
                     axxxxx -= axxxxxxx.getText().length();
                  } else if (axxxxx < axxxxxxx.getText().length()) {
                     if (axxxxx + matchedString.length() <= axxxxxxx.getText().length()) {
                        axxxxxxx.setText(axxxxxxx.getText().substring(0, axxxxx) + axxxxxxx.getText().substring(axxxxx + matchedString.length()));
                        if (matchedString.length() == a.length()) {
                           axxxxxxx.setText(axxxxxxxx.insert(axxxxx, newValue).toString());
                        }
   
                        axxxxx = (!caseSensitive ? axxx.getText().toLowerCase() : axxx.getText()).indexOf(a);
                        matchedString = a;
                        axxxxxx = -1;
                        if (!all) {
                           return true;
                        }
                     } else {
                        String axxxxxxxxx = matchedString.substring(0, axxxxxxx.getText().length() - axxxxx);
                        axxxxxxx.setText(
                           new StringBuilder()
                              .insert(0, axxxxxxx.getText().substring(0, axxxxx))
                              .append(axxxxxxx.getText().substring(axxxxx + (axxxxxxx.getText().length() - axxxxx)))
                              .toString()
                        );
                        if (matchedString.length() == a.length()) {
                           axxxxxxx.setText(axxxxxxxx.insert(axxxxx, newValue).toString());
                        }
   
                        matchedString = matchedString.substring(axxxxxxxxx.length());
                        axxxxx = 0;
                     }
                  }
               }
            }
         }
   
         return false;
      }
   private void spr_u2109__u3028_/* $VF was: spr℉〨 */(sprwsz canvas, sprybba fillParam) {
         try {
            sprgmja a = fillParam.spr_u2523__u00A7_/* $VF was: spr┣§ */();
            sprsuja ax = new sprsuja(fillParam.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), fillParam.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u3181_());
            sprphja axx = new sprphja(
               fillParam.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(), fillParam.spr_u2534__u2026_/* $VF was: spr┴… */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            );
            sprson axxx = new sprson(ax, axx, a.spr_u21AE__u233A__uFEFF__u2014_/* $VF was: spr↮⌺﻿— */("png"), null);
            canvas.spr_u2510__u25A1_/* $VF was: spr┐□ */().spr_u3181__u2509_/* $VF was: sprㆁ┉ */(axxx);
         } catch (Exception a) {
         }
      }

   public static int spr_u251D__u2153_(sprnwba owner) {
      return owner.spr_uFE3C_;
   }
}
