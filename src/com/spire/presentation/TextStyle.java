package com.spire.presentation;

import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfqy;
import com.spire.presentation.packages.sprfxba;
import com.spire.presentation.packages.sprhfr;
import com.spire.presentation.packages.sprhsh;
import com.spire.presentation.packages.sprioy;
import com.spire.presentation.packages.sprkgr;
import com.spire.presentation.packages.sprlcca;
import com.spire.presentation.packages.sprmy;
import com.spire.presentation.packages.spronca;
import com.spire.presentation.packages.sprozy;
import com.spire.presentation.packages.sprsyba;
import com.spire.presentation.packages.sprtxba;
import com.spire.presentation.packages.sprwhja;
import com.spire.presentation.packages.sprwpaa;
import com.spire.presentation.packages.sprzpca;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public class TextStyle implements ISlideComponent {
   public sprsyba spr_u2019_;
   public sprzpca[] spr_u00B6_;
   public Integer spr_u201C_;
   public static String[] spr_u2018_;
   private ISlideComponent spr_u2020_;
   public static sprmy spr_u2026_;
   private sprfxba spr_u203C_;
   public static TextStyle[] spr_u201D_;
   public TextParagraphProperties[] spr_u2031_;

   public TextParagraphProperties getListLevelTextStyle(int i) {
      if (i >= 0 && i <= 8) {
         return this.spr_u2031_[i + 1];
      } else {
         throw new IndexOutOfBoundsException(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00172-&$s,&2'a1$'66$=aca2/7aka}"));
      }
   }

   static {
      TextStyle[] atextstyle = new TextStyle[0];
      boolean flag = true;
      spr_u201D_ = atextstyle;
      String[] astring = new String[10];
      flag = true;
      astring[0] = "defPPr";
      astring[1] = "lvl1pPr";
      astring[2] = "lvl2pPr";
      astring[3] = "lvl3pPr";
      astring[4] = "lvl4pPr";
      astring[5] = "lvl5pPr";
      astring[6] = "lvl6pPr";
      astring[7] = "lvl7pPr";
      astring[8] = "lvl8pPr";
      astring[9] = "lvl9pPr";
      spr_u2018_ = astring;
      spr_u2026_ = sprhfr.spr_u2531__u253A_/* $VF was: spr┱┺ */(spr_u2018_);
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   public void spr_u21C6__u3028_/* $VF was: spr⇆〨 */(sprhfr sprhfr, String s, String s1) {
      String s2 = "http://schemas.openxmlformats.org/drawingml/2006/main";
      sprhfr sprhfrx;
      try {
         sprhfrx = sprhfr.spr_u25A1__u253B_/* $VF was: spr□┻ */(s, s1);
         this.spr_u2031_[0].spr_u25A0__u3028_/* $VF was: spr■〨 */(sprhfrx, spr_u2018_[0], s2, false);
      } catch (Exception exception) {
         throw new IllegalStateException(exception);
      }

      int a;
      for (int j = a = 1; j < 10; j = ++a) {
         if (this.spr_u2031_[a] != null) {
            try {
               this.spr_u2031_[a].spr_u25A0__u3028_/* $VF was: spr■〨 */(sprhfrx, spr_u2018_[a], s2, true);
            } catch (IllegalAccessException illegalaccessexception) {
               illegalaccessexception.printStackTrace();
            } catch (InstantiationException instantiationexception) {
               instantiationexception.printStackTrace();
            } catch (InvocationTargetException invocationtargetexception) {
               invocationtargetexception.printStackTrace();
            }
         }
      }
   }

   public TextParagraphProperties spr_u25CF__u3028_/* $VF was: spr●〨 */(TextParagraphProperties textparagraphproperties) {
      return textparagraphproperties == null ? this.spr_u2586__u3027_/* $VF was: spr▆〧 */(-1) : this.spr_u2031_[0].spr_u258D__u3027_/* $VF was: spr▍〧 */(textparagraphproperties);
   }

   public void spr_u233C__u3028_/* $VF was: spr⌼〨 */(sprfqy sprfqy) {
      TextStyle textstyle1;
      if (sprfqy != null) {
         int i = 0;
         sprwpaa a;
         if ((a = sprfqy.spr_u2519__u258F_/* $VF was: spr┙▏ */()).spr_u2593__u00AC_/* $VF was: spr▓¬ */() <= 0 && sprfqy.spr_u2031__u2590_/* $VF was: spr‱▐ */() < 0) {
            boolean flag1 = false;
         } else {
            boolean flag2 = true;
         }

         int ax;
         for (int k = ax = 0; k < a.spr_u2593__u00AC_/* $VF was: spr▓¬ */(); k = ++ax) {
            try {
               this.spr_u00B6_[0]
                  .spr_u2519__u258F_/* $VF was: spr┙▏ */()
                  .append(
                     new TabStop(
                        a.spr_u2534_/* $VF was: spr┴ */(ax).spr_u25A6_/* $VF was: spr▦ */() / 8.0F,
                        spronca.spr_u00B6__u2155_/* $VF was: spr¶⅕ */(a.spr_u2534_/* $VF was: spr┴ */(ax).spr_u2525__u2592_/* $VF was: spr┥▒ */())
                     )
                  );
            } catch (DocumentEditException documenteditexception) {
               documenteditexception.printStackTrace();
            }
         }

         this.spr_u00B6_[0].spr_u2031_.setDefaultTabSize(sprfqy.spr_u2031__u2590_/* $VF was: spr‱▐ */() < 0 ? Float.NaN : sprfqy.spr_u2031__u2590_/* $VF was: spr‱▐ */() / 8.0F);

         for (int l = ax = 0; l < sprfqy.spr_u2511__u258F_/* $VF was: spr┑▏ */().length; l = ++ax) {
            if (this.spr_u2031_[ax + 1] == null) {
               this.spr_u2585__u3027_/* $VF was: spr▅〧 */(ax + 1, this.spr_u2031_[0]);
            }

            boolean flag = false;
            if (sprfqy.spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */()[ax] >= 0) {
               this.spr_u2031_[ax + 1].spr_u2018_ = sprfqy.spr_u322E__u20DE__u258F_/* $VF was: spr㈮⃞▏ */()[ax] / 8.0F;
               flag = true;
            }

            if (sprfqy.spr_u2511__u258F_/* $VF was: spr┑▏ */()[ax] != -1) {
               this.spr_u2031_[ax + 1].spr_u2021_ = sprfqy.spr_u2511__u258F_/* $VF was: spr┑▏ */()[ax] / 8.0F;
               flag = true;
            }

            if (flag) {
               label56: {
                  try {
                     this.spr_u2031_[ax + 1].spr_u2022_.spr_u2519__u3004_/* $VF was: spr┙〄 */(this.spr_u00B6_[0].spr_u2519__u258F_/* $VF was: spr┙▏ */());
                  } catch (DocumentEditException documenteditexception1) {
                     textstyle1 = this;
                     documenteditexception1.printStackTrace();
                     break label56;
                  }

                  textstyle1 = this;
               }

               textstyle1.spr_u2031_[ax + 1].setDefaultTabSize(this.spr_u00B6_[0].spr_u2031_.getDefaultTabSize());
            }
         }
      }
   }

   public TextStyle(ISlideComponent islidecomponent) {
      sprzpca[] asprzpca = new sprzpca[10];
      boolean flag = true;
      this.spr_u00B6_ = asprzpca;
      TextParagraphProperties[] atextparagraphproperties = new TextParagraphProperties[10];
      flag = true;
      this.spr_u2031_ = atextparagraphproperties;
      this.spr_u201C_ = null;
      this.spr_u2020_ = islidecomponent;
      this.spr_u203C_ = new sprfxba(this);
      this.spr_u2585__u3027_/* $VF was: spr▅〧 */(0, null);
   }

   public void spr_u2504__u3028_/* $VF was: spr┄〨 */(TextStyle textstyle1, TextStyle textstyle2) {
      int a;
      for (int j = a = 0; j < 8; j = ++a) {
         TextParagraphProperties textparagraphproperties1 = textstyle1.getListLevelTextStyle(a);
         TextParagraphProperties textparagraphproperties2 = textstyle2.getListLevelTextStyle(a);
         if (textparagraphproperties1 != null || textparagraphproperties2 != null) {
            TextParagraphProperties textparagraphproperties = this.spr_u215F__u3027_/* $VF was: spr⅟〧 */(a);
            if (textparagraphproperties1 == null) {
               textparagraphproperties1 = textstyle1.getDefaultParagraphStyle();
            }

            if (textparagraphproperties2 == null) {
               textparagraphproperties2 = textstyle2.getDefaultParagraphStyle();
            }

            textparagraphproperties.spr_u252C__u3027_/* $VF was: spr┬〧 */(textparagraphproperties1, textparagraphproperties2);
         }
      }

      this.getDefaultParagraphStyle().spr_u252C__u3027_/* $VF was: spr┬〧 */(textstyle1.getDefaultParagraphStyle(), textstyle2.getDefaultParagraphStyle());
   }

   public TextParagraphProperties spr_u203B__u3028_/* $VF was: spr※〨 */(int i, TextParagraphProperties textparagraphproperties) {
      if (textparagraphproperties == null) {
         return this.spr_u2586__u3027_/* $VF was: spr▆〧 */(i);
      } else if (i < 0 || i > 8) {
         throw new IndexOutOfBoundsException(
            sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("bOXOB\nGDJOV\nC_]^\u000eFOS\u000eC@\n\u0003\u001b\u0000\u0004\u0016\nGDZO\\\\OF\u0000")
         );
      } else {
         return this.spr_u2031_[i + 1] != null ? this.spr_u2031_[i + 1].spr_u258D__u3027_/* $VF was: spr▍〧 */(textparagraphproperties) : textparagraphproperties;
      }
   }

   public void spr_u257A__u3028_/* $VF was: spr╺〨 */(sprioy sprioy, sprtxba sprtxba) throws DocumentEditException {
      TextStyle textstyle1;
      int a;
      for (int j = a = 0; j < sprioy.spr_u203C_.size(); j = a) {
         sprozy sprozy = (sprozy)sprioy.spr_u203C_.get(a);
         int k = a + 1;
         a++;
         this.spr_u2582__u3028_/* $VF was: spr▂〨 */(k, sprozy, sprtxba);
      }
   }

   private void spr_u2582__u3028_/* $VF was: spr▂〨 */(int levelIndex, sprozy ls, sprtxba ppt) throws DocumentEditException {
      this.spr_u2031_[levelIndex] = new TextParagraphProperties(ls, ppt);
      this.spr_u2031_[levelIndex].spr_u222E_ = this;
      this.spr_u00B6_[levelIndex] = sprzpca.spr_u2591__u2155_/* $VF was: spr░⅕ */(this.spr_u2031_[levelIndex]);
      this.spr_u00B6_[levelIndex].spr_u201D_ = this;
      this.spr_u2031_[levelIndex].spr_u203B_ = new sprlcca(this);
   }

   public TextParagraphProperties spr_u2586__u3027_/* $VF was: spr▆〧 */(int i) {
      if (i < -1 || i > 8) {
         throw new IndexOutOfBoundsException(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001f$%$?a:/7$+a>4 5s-28s(=a~p}oka:/'$!72-}"));
      } else {
         return this.spr_u2031_[i + 1] != null ? new TextParagraphProperties(this.spr_u2031_[i + 1]) : null;
      }
   }

   public TextParagraphProperties spr_u215F__u3027_/* $VF was: spr⅟〧 */(int i) {
      if (i >= 0 && i <= 8) {
         if (this.spr_u2031_[i + 1] == null) {
            this.spr_u2585__u3027_/* $VF was: spr▅〧 */(i + 1, this.spr_u2031_[0]);
         }

         return this.spr_u2031_[i + 1];
      } else {
         throw new IndexOutOfBoundsException(sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("|OF[O\u000eG[YZ\nLOZ]KO@\n\u001e\nODJ\n\u0016\n\u0000"));
      }
   }

   public void spr_u2540__u3027_/* $VF was: spr╀〧 */(TextStyle textstyle1) {
      if (textstyle1.spr_u00B6_.length != textstyle1.spr_u2031_.length) {
         throw new IndexOutOfBoundsException(sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\f-676- \u0011!.#2}\r6/45;a>4 5s#6a60& ?a'.s2<4!\"6o>\u001e?$%$?2}\r6/45;"));
      }

      int a;
      for (int j = a = 0; j < textstyle1.spr_u00B6_.length; j = ++a) {
         if (textstyle1.spr_u2031_[a] != null) {
            this.spr_u2031_[a] = new TextParagraphProperties(textstyle1.spr_u2031_[a]);
         } else {
            this.spr_u2031_[a] = null;
         }
      }
   }

   public TextStyle spr_u257B__u3028_/* $VF was: spr╻〨 */(ISlideComponent islidecomponent, TextStyle textstyle1) {
      TextStyle a;
      (a = new TextStyle(islidecomponent)).spr_u2540__u3027_/* $VF was: spr╀〧 */(textstyle1);

      try {
         this.getDefaultParagraphStyle().spr_u2590__u3027_/* $VF was: spr▐〧 */(a.getDefaultParagraphStyle());
      } catch (DocumentEditException documenteditexception2) {
         documenteditexception2.printStackTrace();
      }

      int ax;
      for (int j = ax = 0; j < 8; j = ++ax) {
         TextParagraphProperties axx;
         if ((axx = this.getListLevelTextStyle(ax)) != null) {
            try {
               axx.spr_u2590__u3027_/* $VF was: spr▐〧 */(a.spr_u215F__u3027_/* $VF was: spr⅟〧 */(ax));
            } catch (DocumentEditException documenteditexception) {
               documenteditexception.printStackTrace();
            }
         } else if (a.getListLevelTextStyle(ax) != null) {
            try {
               this.getDefaultParagraphStyle().spr_u2590__u3027_/* $VF was: spr▐〧 */(a.getListLevelTextStyle(ax));
            } catch (DocumentEditException documenteditexception1) {
               documenteditexception1.printStackTrace();
            }
         }
      }

      return a;
   }

   public TextParagraphProperties getDefaultParagraphStyle() {
      return this.spr_u2031_[0];
   }

   public void spr_u252D__u3028_/* $VF was: spr┭〨 */(TextStyle[] atextstyle) {
      int a;
      for (int i1 = a = 0; i1 < 8; i1 = ++a) {
         TextParagraphProperties ax;
         if ((ax = this.getListLevelTextStyle(a)) != null) {
            if (Double.isNaN(ax.spr_u2021_)) {
               if (!Double.isNaN(ax.spr_u2018_)) {
                  double d1 = Double.NaN;
                  double d2 = Double.NaN;

                  int axx;
                  for (int l = axx = 0; l < atextstyle.length; l = ++axx) {
                     TextParagraphProperties axxx;
                     if ((axxx = atextstyle[axx].getListLevelTextStyle(a)) != null) {
                        if (!Double.isNaN(axxx.spr_u2018_)) {
                           d2 = axxx.spr_u2018_;
                        }

                        if (!Double.isNaN(axxx.spr_u2021_)) {
                           d1 = d2 + axxx.spr_u2021_;
                        }
                     }
                  }

                  ax.spr_u2021_ = d1 - d2;
               }
            } else if (!Double.isNaN(ax.spr_u2018_)) {
               ax.spr_u2021_ = ax.spr_u2021_ - ax.spr_u2018_;
            } else {
               double d0 = Double.NaN;
               int axx;
               double d3 = d0;
               i1 = axx = atextstyle.length - 1;

               while (true) {
                  if (i1 < 0) {
                     d3 = d0;
                     break;
                  }

                  TextParagraphProperties axxx;
                  if ((axxx = atextstyle[axx].getListLevelTextStyle(a)) != null && !Double.isNaN(axxx.spr_u2018_)) {
                     d3 = d0 = axxx.spr_u2018_;
                     break;
                  }

                  i1 = --axx;
               }

               if (!Double.isNaN(d3)) {
                  ax.spr_u2021_ -= d0;
               }
            }
         }
      }
   }

   public TextParagraphProperties getOrCreateListLevelTextStyle(int i) {
      return this.spr_u215F__u3027_/* $VF was: spr⅟〧 */(i);
   }

   public void spr_u2587__u2539_/* $VF was: spr▇┹ */(sprhfr sprhfr, String s, String s1) {
      sprhfr sprhfrx;
      if ((sprhfrx = sprhfr.spr_u2120__u253A_/* $VF was: spr℠┺ */(s, s1)) != null) {
         Iterator iterator = sprhfrx.iterator();

         label49:
         while (true) {
            Iterator iterator1 = iterator;

            while (iterator1.hasNext()) {
               sprhfr ax;
               if ((ax = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */((sprkgr)iterator.next(), sprhfr.class)) == null) {
                  iterator1 = iterator;
               } else {
                  Object axx;
                  if ((axx = spr_u2026_.spr_u2447__u00A9_/* $VF was: spr⑇© */(ax.spr_u25A7__u253B_/* $VF was: spr▧┻ */())) != null) {
                     int i = (Integer)axx;
                     if (this.spr_u2031_[i] == null) {
                        this.spr_u2585__u3027_/* $VF was: spr▅〧 */(i, this.spr_u2031_[0]);
                     }

                     try {
                        this.spr_u2031_[i].spr_u2504__u2538_/* $VF was: spr┄┸ */(ax);
                        if (this.spr_u2031_[i].spr_u00B6_ != null) {
                           if (this.spr_u2031_[i].spr_u00B6_.getLatinFont() != null
                              && !sprwhja.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0001CD\u0003FZ").equals(this.spr_u2031_[i].spr_u00B6_.getLatinFont().getFontName())) {
                              this.spr_u2031_[i].spr_u2031_ = true;
                           }

                           if (this.spr_u2031_[i].spr_u00B6_.getEastAsianFont() != null
                              && !sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("j>/~$2").equals(this.spr_u2031_[i].spr_u00B6_.getEastAsianFont().getFontName())) {
                              this.spr_u2031_[i].spr_u222B_ = true;
                           }
                        }
                     } catch (DocumentEditException documenteditexception) {
                        documenteditexception.printStackTrace();
                     }
                     continue label49;
                  }

                  iterator1 = iterator;
               }
            }

            return;
         }
      }
   }

   public void spr_u3180__u3028_(TextParagraphProperties textparagraphproperties) {
      if (this.spr_u2019_ != null) {
         this.spr_u2019_.spr_u253B__u3027_/* $VF was: spr┻〧 */(textparagraphproperties);
      }
   }

   private void spr_u2585__u3027_/* $VF was: spr▅〧 */(int levelIndex, TextParagraphProperties source) {
      this.spr_u2031_[levelIndex] = source == null ? new TextParagraphProperties() : new TextParagraphProperties(source);
      this.spr_u2031_[levelIndex].spr_u222E_ = this;
      this.spr_u00B6_[levelIndex] = sprzpca.spr_u2591__u2155_/* $VF was: spr░⅕ */(this.spr_u2031_[levelIndex]);
      this.spr_u00B6_[levelIndex].spr_u201D_ = this;
   }

   @Override
   public Presentation getPresentation() throws Exception {
      return this.spr_u2020_ == null ? null : this.spr_u2020_.getPresentation();
   }

   @Override
   public ActiveSlide getSlide() throws Exception {
      return this.spr_u2020_ == null ? null : this.spr_u2020_.getSlide();
   }
}
