package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.IAutoShape;
import com.spire.presentation.DocumentEditException;
import com.spire.presentation.ISlide;
import com.spire.presentation.PlaceholderType;
import com.spire.presentation.PortionEx;
import com.spire.presentation.ParagraphEx;
import com.spire.presentation.Shape;
import com.spire.presentation.collections.MasterSlideCollection;
import com.spire.presentation.collections.ParagraphCollection;
import com.spire.presentation.collections.SlideCollection;
import com.spire.presentation.drawing.GraphicFrame;
import java.util.Iterator;

public final class sprwoca {
   private boolean spr_u2020_;
   private boolean spr_u2026_;
   private sprrbca spr_u203C_;
   private boolean spr_u201D_;
   private static final sprusca spr_u2031_;

   public sprwoca(sprrbca sprrbca) {
      this.spr_u203C_ = sprrbca;
   }

   public void spr_u257D__u2156_/* $VF was: spr╽⅖ */(ActiveSlide activeslide, ActiveSlide activeslide1) throws Exception {
      if (activeslide != null && activeslide1 != null) {
         Iterator iterator = activeslide1.getShapes().iterator();

         label43:
         while (true) {
            Iterator iterator1 = iterator;

            Shape a;
            while (true) {
               if (!iterator1.hasNext()) {
                  return;
               }

               if ((a = (Shape)iterator.next()).getPlaceholder() == null) {
                  continue label43;
               }

               PlaceholderType ax;
               if ((ax = a.getPlaceholder().getType()) == PlaceholderType.FOOTER) {
                  if (this.spr_u2122__u2590_/* $VF was: spr™▐ */()) {
                     break;
                  }

                  iterator1 = iterator;
               } else if (ax == PlaceholderType.SLIDE_NUMBER) {
                  if (this.spr_u258A__u2156_/* $VF was: spr▊⅖ */()) {
                     break;
                  }

                  iterator1 = iterator;
               } else {
                  if (ax != PlaceholderType.DATE_AND_TIME || this.spr_u2013__u2590_/* $VF was: spr–▐ */()) {
                     break;
                  }

                  iterator1 = iterator;
               }
            }

            spr_u2582__u2155_/* $VF was: spr▂⅕ */(activeslide, a);
         }
      }
   }

   public static void spr_u2584__u2156_/* $VF was: spr▄⅖ */(ActiveSlide activeslide) {
      activeslide.spr_u2031_.spr_u2155__u2156_/* $VF was: spr⅕⅖ */(activeslide);
   }

   public void spr_u2120__u2155_/* $VF was: spr℠⅕ */() {
      if (this.spr_u203C_ != null) {
         Iterator a;
         Iterator iterator1 = a = this.spr_u203C_.spr_u2511__u322E__u20DE_/* $VF was: spr┑㈮⃞ */().iterator();

         while (iterator1.hasNext()) {
            sprwmca ax = (sprwmca)a.next();
            iterator1 = a;
            this.spr_u3181__u2155_/* $VF was: sprㆁ⅕ */(ax.spr_u2031_);
         }

         iterator1 = a = this.spr_u203C_.spr_u224C__u2155_/* $VF was: spr≌⅕ */().iterator();

         while (iterator1.hasNext()) {
            sprzlca sprzlca = (sprzlca)a.next();
            iterator1 = a;
            sprzlca.spr_u2021_.spr_u2042__u2540_/* $VF was: spr⁂╀ */();
         }
      }
   }

   public void spr_u215E__u2155_/* $VF was: spr⅞⅕ */() {
      if (this.spr_u203C_ != null) {
         SlideCollection slidecollection = this.spr_u203C_.spr_u250A__u3181_/* $VF was: spr┊ㆁ */();

         int a;
         for (int k = a = 0; k < slidecollection.getCount(); k = a) {
            ISlide islide = slidecollection.get(a);
            a++;
            spr_u2543__u2156_/* $VF was: spr╃⅖ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(islide, sprnwba.class));
         }

         try {
            sprwvn sprwvn = this.spr_u203C_.spr_u06E9_;
            int j = 0;

            while (j < sprwvn.size()) {
               spr_u2543__u2156_/* $VF was: spr╃⅖ */((ActiveSlide)sprwvn.get(j++));
            }
         } catch (Exception exception) {
            spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
         }
      }
   }

   public void spr_u2550__u2590_/* $VF was: spr═▐ */(boolean i) throws Exception {
      this.spr_u2026_ = (boolean)i;
      this.spr_u215D__u2155_/* $VF was: spr⅝⅕ */(PlaceholderType.FOOTER, this.spr_u2026_);
      this.spr_u2120__u2155_/* $VF was: spr℠⅕ */();
   }

   public sprwoca() {
   }

   public void spr_u2513__u2156_/* $VF was: spr┓⅖ */(ActiveSlide activeslide, ActiveSlide activeslide1) throws Exception {
      spr_u215B__u2156_/* $VF was: spr⅛⅖ */(activeslide, activeslide1, PlaceholderType.DATE_AND_TIME, this.spr_u201D_);
      spr_u215B__u2156_/* $VF was: spr⅛⅖ */(activeslide, activeslide1, PlaceholderType.FOOTER, this.spr_u2026_);
      spr_u215B__u2156_/* $VF was: spr⅛⅖ */(activeslide, activeslide1, PlaceholderType.SLIDE_NUMBER, this.spr_u2020_);
   }

   public void spr_u2516__u2590_/* $VF was: spr┖▐ */(boolean i) throws Exception {
      this.spr_u201D_ = (boolean)i;
      this.spr_u215D__u2155_/* $VF was: spr⅝⅕ */(PlaceholderType.DATE_AND_TIME, this.spr_u201D_);
      this.spr_u2120__u2155_/* $VF was: spr℠⅕ */();
   }

   public void spr_u2511__u2587_/* $VF was: spr┑▇ */(String s) throws DocumentEditException {
      if (this.spr_u203C_ != null) {
         spr_u2535__u2156_/* $VF was: spr┵⅖ */(PlaceholderType.FOOTER, s, this.spr_u203C_.spr_u2511__u322E__u20DE_/* $VF was: spr┑㈮⃞ */());
         spr_u2535__u2156_/* $VF was: spr┵⅖ */(PlaceholderType.FOOTER, s, this.spr_u203C_.spr_u224C__u2155_/* $VF was: spr≌⅕ */());
         spr_u2535__u2156_/* $VF was: spr┵⅖ */(PlaceholderType.FOOTER, s, this.spr_u203C_.spr_u250A__u3181_/* $VF was: spr┊ㆁ */());
      }
   }

   public void spr_u250A__u2018_/* $VF was: spr┊‘ */() {
      if (this.spr_u203C_ != null) {
         MasterSlideCollection a;
         if ((a = this.spr_u203C_.spr_u2511__u322E__u20DE_/* $VF was: spr┑㈮⃞ */()) != null && a.getCount() > 0) {
            sprhmca ax;
            if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a.get(0), sprwmca.class).spr_u2031_) != null) {
               this.spr_u2026_ = ax.spr_u2122__u2590_/* $VF was: spr™▐ */();
               this.spr_u201D_ = ax.spr_u2013__u2590_/* $VF was: spr–▐ */();
               this.spr_u2020_ = ax.spr_u258A__u2156_/* $VF was: spr▊⅖ */();
            }
         }
      }
   }

   static {
      String[] astring = new String[12];
      boolean flag = true;
      astring[0] = sprezh.spr_u2156__u201C_/* $VF was: spr⅖“ */("cosksgjk5");
      astring[1] = sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0000O\u0004O\bV\u0004\b");
      astring[2] = sprezh.spr_u2156__u201C_/* $VF was: spr⅖“ */("cosksgjk3");
      astring[3] = sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0000O\u0004O\bV\u0004\u000e");
      astring[4] = sprezh.spr_u2156__u201C_/* $VF was: spr⅖“ */("cosksgjk1");
      astring[5] = sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0000O\u0004O\bV\u0004\f");
      astring[6] = sprezh.spr_u2156__u201C_/* $VF was: spr⅖“ */("cosksgjk?");
      astring[7] = sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0000O\u0004O\bV\u0004\u0002");
      astring[8] = sprezh.spr_u2156__u201C_/* $VF was: spr⅖“ */("jfzbzncb?7");
      astring[9] = sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005Z\u0015^\u0015R\f^P\n");
      astring[10] = sprezh.spr_u2156__u201C_/* $VF was: spr⅖“ */("jfzbzncb?5");
      astring[11] = sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0005Z\u0015^\u0015R\f^P\b");
      spr_u2031_ = new sprusca(astring);
   }

   public static void spr_u25A8__u2156_/* $VF was: spr▨⅖ */(ActiveSlide activeslide, PlaceholderType placeholdertype) {
      if (activeslide != null) {
         int a;
         for (int j = a = activeslide.getShapes().getCount() - 1; j >= 0; j = --a) {
            Shape ax;
            if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(activeslide.getShapes().get(a), Shape.class)).getPlaceholder() != null
               && ax.getPlaceholder().getType() == placeholdertype) {
               activeslide.getShapes().removeAt(a);
               activeslide.spr_u2031_.spr_u2122__u2155_/* $VF was: spr™⅕ */(ax);
            }
         }

         spr_u2584__u2156_/* $VF was: spr▄⅖ */(activeslide);
      }
   }

   public boolean spr_u2013__u2590_/* $VF was: spr–▐ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u258A__u2156_/* $VF was: spr▊⅖ */() {
      return this.spr_u2020_;
   }

   public void spr_u00A9__u2590_/* $VF was: spr©▐ */(String s) throws DocumentEditException {
      if (this.spr_u203C_ != null) {
         spr_u2535__u2156_/* $VF was: spr┵⅖ */(PlaceholderType.DATE_AND_TIME, s, this.spr_u203C_.spr_u2511__u322E__u20DE_/* $VF was: spr┑㈮⃞ */());
         spr_u2535__u2156_/* $VF was: spr┵⅖ */(PlaceholderType.DATE_AND_TIME, s, this.spr_u203C_.spr_u224C__u2155_/* $VF was: spr≌⅕ */());
         spr_u2535__u2156_/* $VF was: spr┵⅖ */(PlaceholderType.DATE_AND_TIME, s, this.spr_u203C_.spr_u250A__u3181_/* $VF was: spr┊ㆁ */());
      }
   }

   public static void spr_u250E__u2156_/* $VF was: spr┎⅖ */(ActiveSlide activeslide, ActiveSlide activeslide1, PlaceholderType placeholdertype) throws Exception {
      if (activeslide != null && activeslide1 != null) {
         Iterator iterator = activeslide1.getShapes().iterator();

         while (iterator.hasNext()) {
            Shape a;
            if ((a = (Shape)iterator.next()).getPlaceholder() != null && a.getPlaceholder().getType() == placeholdertype) {
               spr_u2582__u2155_/* $VF was: spr▂⅕ */(activeslide, a);
            }
         }
      }
   }

   public static void spr_u2582__u2155_/* $VF was: spr▂⅕ */(ActiveSlide activeslide, Shape shape) throws Exception {
      if (activeslide != null && shape != null) {
         int i = 0;
         sprenr sprenr = null;
         PlaceholderType placeholdertype = shape.getPlaceholder().getType();
         Iterator iterator = activeslide.getShapes().iterator();

         int i1;
         while (true) {
            if (iterator.hasNext()) {
               Shape a;
               if ((a = (Shape)iterator.next()).getPlaceholder() == null) {
                  continue;
               }

               if (a.getPlaceholder().getType() == placeholdertype && a.getPlaceholder().getIndex() == shape.getPlaceholder().getIndex()) {
                  int b1 = 1;
                  sprenr = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class);
                  i1 = b1;
                  break;
               }

               if (a.getPlaceholder().getType() != placeholdertype || a.getPlaceholder().getIndex() != 4294967295L) {
                  continue;
               }

               activeslide.spr_u2031_.spr_u2122__u2155_/* $VF was: spr™⅕ */(a);
               a.spr_u2159__u253E_/* $VF was: spr⅙┾ */(shape.getPlaceholder());
               a.spr_u2446__u253F_/* $VF was: spr⑆┿ */();
               int b0 = 1;
               sprenr = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(a, sprenr.class);
               i1 = b0;
               break;
            }

            i1 = i;
            break;
         }

         if (i1 == 0) {
            int k = activeslide.getShapes().spr_u215D__u3028_/* $VF was: spr⅝〨 */();
            Shape shape2 = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(activeslide.getShapes().get(k), Shape.class);
            shape2.setName(shape.getName());
            shape2.spr_u2159__u253E_/* $VF was: spr⅙┾ */(shape.getPlaceholder());
            sprenr = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(shape2, sprenr.class);
            sprenr sprenrx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(shape, sprenr.class);
            if (sprenr != null && sprenrx != null && sprenrx.getTextFrame() != null && sprenrx.getTextFrame().getParagraphs().getCount() > 0) {
               ParagraphCollection paragraphcollection = sprenrx.getTextFrame().getParagraphs();
               if (sprenr.getPlaceholder().getType() == PlaceholderType.SLIDE_NUMBER) {
                  int a;
                  if (paragraphcollection.get(0).getTextRanges().getCount() > 0) {
                     for (int l = a = 0; l < paragraphcollection.get(0).getTextRanges().getCount(); l = ++a) {
                        boolean flag = paragraphcollection.get(0).getTextRanges().get(a).spr_u251E__u2156_/* $VF was: spr┞⅖ */();
                        PortionEx portionex2 = new PortionEx();
                        if (!flag) {
                           portionex2 = new PortionEx();
                           PortionEx ax = portionex2;
                           ax.setText(paragraphcollection.get(0).getTextRanges().get(a).getText());
                           sprenr.getTextFrame().getParagraphs().get(0).getTextRanges().append(ax);
                        } else {
                           portionex2 = new PortionEx();
                           PortionEx portionex1 = portionex2;
                           portionex1.setText(paragraphcollection.get(0).getTextRanges().get(a).getText());
                           portionex1.addField(paragraphcollection.get(0).getTextRanges().get(a).getField().getType());
                           sprenr.getTextFrame().getParagraphs().get(0).getTextRanges().append(portionex1);
                        }
                     }
                  }
               } else if (paragraphcollection.get(0).getTextRanges().getCount() > 0
                  && paragraphcollection.get(0).getTextRanges().get(0).spr_u251E__u2156_/* $VF was: spr┞⅖ */()) {
                  sprenr.getTextFrame().setText("");
                  sprenr.getTextFrame()
                     .getParagraphs()
                     .get(0)
                     .getTextRanges()
                     .get(0)
                     .addField(paragraphcollection.get(0).getTextRanges().get(0).getField().getType());
               }
            }
         }

         if (sprenr != null && (placeholdertype == PlaceholderType.DATE_AND_TIME || placeholdertype == PlaceholderType.FOOTER)) {
            spr_u252F__u2156_/* $VF was: spr┯⅖ */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(shape, sprenr.class), sprenr);
         }

         spr_u2584__u2156_/* $VF was: spr▄⅖ */(activeslide);
      }
   }

   public static void spr_u2328__u2156_/* $VF was: spr⌨⅖ */(ActiveSlide activeslide) throws Exception {
      int a;
      for (int j = a = activeslide.getShapes().getCount() - 1; j >= 0; j = --a) {
         Shape ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(activeslide.getShapes().get(a), Shape.class)).getPlaceholder() != null
            && ax.getPlaceholder().getIndex() != 4294967295L) {
            ax.setFrame(new GraphicFrame(ax.getLeft(), ax.getTop(), ax.getWidth(), ax.getHeight(), false, false, 0.0F));
            ax.getPlaceholder().spr_u322D__u20DF__u2156_/* $VF was: spr㈭⃟⅖ */(4294967295L);
         }
      }
   }

   public void spr_u2156__u2156_/* $VF was: spr⅖⅖ */(boolean i) throws Exception {
      this.spr_u2020_ = (boolean)i;
      this.spr_u215D__u2155_/* $VF was: spr⅝⅕ */(PlaceholderType.SLIDE_NUMBER, this.spr_u2020_);
      this.spr_u2120__u2155_/* $VF was: spr℠⅕ */();
   }

   public void spr_u258C__u2155_/* $VF was: spr▌⅕ */(boolean i) throws Exception {
      if (this.spr_u203C_ != null && this.spr_u203C_.spr_u224C__u2155_/* $VF was: spr≌⅕ */().getCount() > 0) {
         sprzlca sprzlca = (sprzlca)this.spr_u203C_.spr_u224C__u2155_/* $VF was: spr≌⅕ */().get(0);
         Iterator iterator = this.spr_u203C_.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().iterator();

         while (iterator.hasNext()) {
            sprnwba a;
            if ((a = (sprnwba)iterator.next()).spr_u250D__u2153_/* $VF was: spr┍⅓ */().getSlideID() == sprzlca.getSlideID()) {
               if (i) {
                  spr_u250F__u2156_/* $VF was: spr┏⅖ */(a, a.spr_u250D__u2153_/* $VF was: spr┍⅓ */());
               } else {
                  spr_u2541__u2156_/* $VF was: spr╁⅖ */(a);
               }
            }
         }
      }
   }

   public void spr_u253C__u2156_/* $VF was: spr┼⅖ */() {
      if (this.spr_u203C_ != null) {
         SlideCollection slidecollection = this.spr_u203C_.spr_u250A__u3181_/* $VF was: spr┊ㆁ */();

         int a;
         for (int k = a = 0; k < slidecollection.getCount(); k = ++a) {
            ActiveSlide activeslide = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(slidecollection.get(a), sprnwba.class);

            try {
               spr_u224B__u2156_/* $VF was: spr≋⅖ */(activeslide, a + 1);
            } catch (DocumentEditException documenteditexception) {
               documenteditexception.printStackTrace();
            }
         }

         try {
            sprwvn sprwvn = this.spr_u203C_.spr_u06E9_;
            int j = 0;

            while (j < sprwvn.size()) {
               spr_u224B__u2156_/* $VF was: spr≋⅖ */((ActiveSlide)sprwvn.get(j), j++ + 1);
            }
         } catch (Exception exception) {
            spraqaa.spr_u232C__u25A4_/* $VF was: spr⌬▤ */(exception);
         }
      }
   }

   public boolean spr_u2122__u2590_/* $VF was: spr™▐ */() {
      return this.spr_u2026_;
   }

      public static void spr_u252F__u2156_(com.spire.presentation.packages.sprenr arg0, com.spire.presentation.packages.sprenr arg1) throws com.spire.presentation.DocumentEditException {
      if (arg0 == null) {
         return;
      } else {
         if (!(arg1 != null)) {
            return;
         }
         com.spire.presentation.ITextFrameProperties recoveredValue0 = ((com.spire.presentation.packages.sprenr)(arg1)).getTextFrame();
         com.spire.presentation.ITextFrameProperties recoveredValue1 = ((com.spire.presentation.packages.sprenr)(arg0)).getTextFrame();
         java.lang.String recoveredValue2 = ((com.spire.presentation.ITextFrameProperties)(recoveredValue1)).getText();
         ((com.spire.presentation.ITextFrameProperties)(recoveredValue0)).setText((java.lang.String)(recoveredValue2));
         return;
      }
   }



// Original spr⅝⅕ (Lcom/spire/presentation/PlaceholderType;Z)V flags=0x1002 Code SHA-256 715cdce9c71f2535c126083cc52c553b6233b6e6aea1c20b1a7e5a2f67d601dd
private void spr_u215D__u2155_/* $VF was: spr⅝⅕ */(PlaceholderType phType, boolean newVisibleState) throws Exception {
      if (this.spr_u203C_ != null) {
         int a;
         for (int var10000 = a = 0; var10000 < this.spr_u203C_.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().getCount(); var10000 = ++a) {
            sprnwba ax;
            Iterator axx = (ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(this.spr_u203C_.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().get(a), sprnwba.class))
               .spr_u250D__u2153_/* $VF was: spr┍⅓ */()
               .getShapes()
               .iterator();

            while (axx.hasNext()) {
               Shape axxx;
               if ((axxx = (Shape)axx.next()).getPlaceholder() != null && phType == axxx.getPlaceholder().getType()) {
                  if (newVisibleState) {
                     spr_u250E__u2156_/* $VF was: spr┎⅖ */(ax, ax.spr_u250D__u2153_/* $VF was: spr┍⅓ */(), phType);
                  } else {
                     spr_u25A8__u2156_/* $VF was: spr▨⅖ */(ax, phType);
                  }
               }
            }
         }
      }
   }

// Original spr╁⅖ (Lcom/spire/presentation/ActiveSlide;)V flags=0x100a Code SHA-256 1e17357c623842f9e034958881751561202152f38c001b1376c1d2495ca87a3e
private static void spr_u2541__u2156_/* $VF was: spr╁⅖ */(ActiveSlide slide) {
      if (slide != null) {
         spr_u25A8__u2156_/* $VF was: spr▨⅖ */(slide, PlaceholderType.DATE_AND_TIME);
         spr_u25A8__u2156_/* $VF was: spr▨⅖ */(slide, PlaceholderType.FOOTER);
         spr_u25A8__u2156_/* $VF was: spr▨⅖ */(slide, PlaceholderType.SLIDE_NUMBER);
      }
   }

// Original sprㆁ⅕ (Lcom/spire/presentation/packages/sprhmca;)V flags=0x1002 Code SHA-256 d686ef395cca6311877247879b2f04129546d2c63c51e33d7c1fba240fbfb109
private void spr_u3181__u2155_/* $VF was: sprㆁ⅕ */(sprhmca hf) {
      if (hf != null) {
         hf.spr_u2156__u2156_/* $VF was: spr⅖⅖ */(this.spr_u2020_);
         hf.spr_u2550__u2590_/* $VF was: spr═▐ */(this.spr_u2026_);
         hf.spr_u2516__u2590_/* $VF was: spr┖▐ */(this.spr_u201D_);
      }
   }

// Original spr≋⅖ (Lcom/spire/presentation/ActiveSlide;I)V flags=0x100a Code SHA-256 4d22bbe78fca50209999e8419ee540d45af3e2ceb3b29660a5ba7179964e8e85
private static void spr_u224B__u2156_/* $VF was: spr≋⅖ */(ActiveSlide slide, int slideIndex) throws DocumentEditException {
      Iterator a = slide.getShapes().iterator();

      while (a.hasNext()) {
         sprenr ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((Shape)a.next(), sprenr.class)) != null
            && ax.getPlaceholder() != null
            && ax.getPlaceholder().getType() == PlaceholderType.SLIDE_NUMBER) {
            ParagraphCollection axx = ax.getTextFrame().getParagraphs();
            int axxx = ax.getSlide().spr_u222F__u2026_/* $VF was: spr∯… */().spr_u2526_;
            int axxxx;
            if (axx.get(0).getTextRanges().getCount() > 0) {
               for (int var10000 = axxxx = 0; var10000 < axx.get(0).getTextRanges().getCount(); var10000 = ++axxxx) {
                  if (axx.get(0).getTextRanges().get(axxxx).spr_u251E__u2156_/* $VF was: spr┞⅖ */()) {
                     axx.get(0).getTextRanges().get(axxxx).setText(Integer.toString(axxx + slideIndex - 1));
                  }
               }
            }

            ActiveSlide[] axxxxx = ax.getSlide().spr_u2327__u2154_/* $VF was: spr⌧⅔ */();

            int axxxxxx;
            for (int var13 = axxxxxx = 0; var13 < axxxxx.length; var13 = ++axxxxxx) {
               int axxxxxxx;
               if (axxxxx[axxxxxx] instanceof sprwmca) {
                  for (int var14 = axxxxxxx = 0; var14 < axxxxx[axxxxxx].getShapes().getCount(); var14 = ++axxxxxxx) {
                     if (axxxxx[axxxxxx].getShapes().get(axxxxxxx).getPlaceholder() != null
                        && axxxxx[axxxxxx].getShapes().get(axxxxxxx).getPlaceholder().getType() == PlaceholderType.SLIDE_NUMBER) {
                        IAutoShape axxxxxxxx = (IAutoShape)axxxxx[axxxxxx].getShapes().get(axxxxxxx);
                        ax.getLocking()
                           .setAdjustHandlesProtection(
                              ax.getLocking().getAdjustHandlesProtection() ? true : axxxxxxxx.getLocking().getAdjustHandlesProtection()
                           );
                        ax.getLocking()
                           .setArrowheadChangesProtection(
                              ax.getLocking().getArrowheadChangesProtection() ? true : axxxxxxxx.getLocking().getArrowheadChangesProtection()
                           );
                        ax.getLocking()
                           .setAspectRatioProtection(ax.getLocking().getAspectRatioProtection() ? true : axxxxxxxx.getLocking().getAspectRatioProtection());
                        ax.getLocking()
                           .setEditPointProtection(ax.getLocking().getEditPointProtection() ? true : axxxxxxxx.getLocking().getEditPointProtection());
                        ax.getLocking().setGroupingProtection(ax.getLocking().getGroupingProtection() ? true : axxxxxxxx.getLocking().getGroupingProtection());
                        ax.getLocking().setPositionProtection(ax.getLocking().getPositionProtection() ? true : axxxxxxxx.getLocking().getPositionProtection());
                        ax.getLocking().setResizeProtection(ax.getLocking().getResizeProtection() ? true : axxxxxxxx.getLocking().getResizeProtection());
                        ax.getLocking().setRotationProtection(ax.getLocking().getRotationProtection() ? true : axxxxxxxx.getLocking().getRotationProtection());
                        ax.getLocking()
                           .setSelectionProtection(ax.getLocking().getSelectionProtection() ? true : axxxxxxxx.getLocking().getSelectionProtection());
                        ax.getLocking()
                           .setShapeTypeProtection(ax.getLocking().getShapeTypeProtection() ? true : axxxxxxxx.getLocking().getShapeTypeProtection());
                        ax.getLocking()
                           .setTextEditingProtection(ax.getLocking().getTextEditingProtection() ? true : axxxxxxxx.getLocking().getTextEditingProtection());
                     }
                  }
               }
            }
         }
      }
   }

// Original spr⅛⅖ (Lcom/spire/presentation/ActiveSlide;Lcom/spire/presentation/ActiveSlide;Lcom/spire/presentation/PlaceholderType;Z)V flags=0x100a Code SHA-256 0b01e8af0c624af7ad52376fc83c46c38c823c5c17c04299a6e341cb1644d602
private static void spr_u215B__u2156_/* $VF was: spr⅛⅖ */(ActiveSlide slide, ActiveSlide placeholdersCarrier, PlaceholderType phType, boolean requiredVisibleState) throws Exception {
      if (slide == null || placeholdersCarrier == null) return;
      boolean found = false;
      for (int index = slide.getShapes().getCount() - 1; index >= 0; --index) {
         Shape shape = spresca.spr_u2527__u2158_(slide.getShapes().get(index), Shape.class);
         if (shape.getPlaceholder() != null && shape.getPlaceholder().getType() == phType) {
            found = true;
            break;
         }
      }
      if (requiredVisibleState && !found) spr_u250E__u2156_(slide, placeholdersCarrier, phType);
   }

// Original spr╃⅖ (Lcom/spire/presentation/ActiveSlide;)V flags=0x100a Code SHA-256 08b42e52727ffd734f96ef8c6b134183646bd4d5616f6b42c10556b365f3f632
private static void spr_u2543__u2156_/* $VF was: spr╃⅖ */(ActiveSlide slide) {
      Iterator a = slide.getShapes().iterator();

      while (a.hasNext()) {
         sprenr ax;
         if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((Shape)a.next(), sprenr.class)) != null
            && ax.getPlaceholder() != null
            && ax.getPlaceholder().getType() == PlaceholderType.DATE_AND_TIME) {
            Iterator axx = ax.getTextFrame().getParagraphs().iterator();

            while (axx.hasNext()) {
               Iterator axxx = ((ParagraphEx)axx.next()).getTextRanges().iterator();

               while (axxx.hasNext()) {
                  PortionEx axxxx;
                  if ((axxxx = (PortionEx)axxx.next()).getField() != null) {
                     spr_u252E__u2156_/* $VF was: spr┮⅖ */(axxxx);
                  }
               }
            }
         }
      }
   }

// Original spr┏⅖ (Lcom/spire/presentation/ActiveSlide;Lcom/spire/presentation/ActiveSlide;)V flags=0x100a Code SHA-256 c594969da1f179b1b0087943263620fe0283e9c7c784794726ca40589891e518
private static void spr_u250F__u2156_/* $VF was: spr┏⅖ */(ActiveSlide slide, ActiveSlide placeholdersCarrier) throws Exception {
      if (slide != null && placeholdersCarrier != null) {
         spr_u250E__u2156_/* $VF was: spr┎⅖ */(slide, placeholdersCarrier, PlaceholderType.DATE_AND_TIME);
         spr_u250E__u2156_/* $VF was: spr┎⅖ */(slide, placeholdersCarrier, PlaceholderType.FOOTER);
         spr_u250E__u2156_/* $VF was: spr┎⅖ */(slide, placeholdersCarrier, PlaceholderType.SLIDE_NUMBER);
      }
   }

// Original spr┵⅖ (Lcom/spire/presentation/PlaceholderType;Ljava/lang/String;Lcom/spire/presentation/packages/sprww;)V flags=0x100a Code SHA-256 5c05ce2d7466762062edd8dc807cd2547c816d9c9e185a3ddefeafd23180f538
private static void spr_u2535__u2156_/* $VF was: spr┵⅖ */(PlaceholderType phType, String text, sprww slides) throws DocumentEditException {
      Iterator a = slides.iterator();

      while (a.hasNext()) {
         Iterator ax = ((ActiveSlide)a.next()).getShapes().iterator();

         while (ax.hasNext()) {
            sprenr axx;
            if ((axx = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((Shape)ax.next(), sprenr.class)) != null
               && axx.getPlaceholder() != null
               && axx.getPlaceholder().getType() == phType) {
               axx.getTextFrame().setText(text);
            }
         }
      }
   }

// Original spr┮⅖ (Lcom/spire/presentation/PortionEx;)V flags=0x100a Code SHA-256 920dbd1230e7cfef9d407ef53808cd19324f1eeece8c1c5c62f908e37d2abcf1
private static void spr_u252E__u2156_/* $VF was: spr┮⅖ */(PortionEx textRange) {
      if (textRange != null && textRange.getField() != null) {
         String a = sprezh.spr_u2156__u201C_/* $VF was: spr⅖“ */("CJ)()cj ! w~w~");
         PortionEx var10000;
         switch (spr_u2031_.spr_u2327__u2157_/* $VF was: spr⌧⅗ */(textRange.getField().getType().spr_u2447__u2158_/* $VF was: spr⑇⅘ */())) {
            case 0:
               a = sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("_\u0005_\u0005\u001cM\u001bFv,v,\u001cA\u001c\u0005_F\u0017A\u001c\u0018B\u0018B");
               var10000 = textRange;
               break;
            case 1:
               a = sprezh.spr_u2156__u201C_/* $VF was: spr⅖“ */("jc)')JCJC . w~w~");
               var10000 = textRange;
               break;
            case 2:
               a = sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("v,v,\u001cA\u001c\u0005_F\u001bM\u001c\u0018B\u0018B");
               var10000 = textRange;
               break;
            case 3:
               a = sprezh.spr_u2156__u201C_/* $VF was: spr⅖“ */("cj # CJC # w~");
               var10000 = textRange;
               break;
            case 4:
               a = sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("v,v,\u001cA\u001c\u0018B");
               var10000 = textRange;
               break;
            case 5:
               a = sprezh.spr_u2156__u201C_/* $VF was: spr⅖“ */("CJC # w~");
               var10000 = textRange;
               break;
            case 6:
               a = sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("v,\u001cN\u001c\u0005_F\u0014FB\u0018B\u0018\u001cA\u001c\tSF\u0001FV\f\u001cA\u001c\u0015O");
               var10000 = textRange;
               break;
            case 7:
               a = sprezh.spr_u2156__u201C_/* $VF was: spr⅖“ */("CJ)()cj ! w~w~)')of 4 cj)=)t} . zs");
               var10000 = textRange;
               break;
            case 8:
               a = sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("s)\u001c[\u001c\fV");
               var10000 = textRange;
               break;
            case 9:
               a = sprezh.spr_u2156__u201C_/* $VF was: spr⅖“ */("FO)=)jc 4 }t");
               var10000 = textRange;
               break;
            case 10:
               a = sprrqr.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tSF\u0001FV\f\u001cA\u001c\u0015O");
               var10000 = textRange;
               break;
            case 11:
               a = sprezh.spr_u2156__u201C_/* $VF was: spr⅖“ */("of 4 cj)=)t} . zs");
            default:
               var10000 = textRange;
         }

         var10000.setText(sprgtja.spr_u250E__u2523_/* $VF was: spr┎┣ */().spr_u21C6__u2030_/* $VF was: spr⇆‰ */(a));
      }
   }
}
