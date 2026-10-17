package com.spire.presentation.packages;

import java.awt.Composite;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import javax.imageio.ImageIO;

@sprtea
public class sprvyo extends sprqso {
   private static final int spr_u2026_ = 4;
   private static final double spr_u203C_ = 0.0254;
   private static final int spr_u201D_ = 1;
   private static final int spr_u2031_ = 2;

   public static sprgmja spr_u203C__u251B_/* $VF was: spr‼┛ */(String s) {
      sprgfja sprgfja = new sprgfja(s, 3);

      try {
         return spr_uFEFF__u2014__u251C_/* $VF was: spr﻿—├ */(sprgfja);
      } finally {
         if (sprgfja != null) {
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public void spr_u222E__u251B_/* $VF was: spr∮┛ */(spreen spreen) {
      this.spr_u251D__u2517_/* $VF was: spr┝┗ */();
      spr_u2155__u251B_/* $VF was: spr⅕┛ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */(), spreen);
   }

   public sprvkja spr_u3180__u251B_/* $VF was: sprㆀ┛ */(spreen spreen, int i, boolean j, boolean[] aboolean) {
      if (i == 0) {
         throw new sprquha(sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002\\3\u0014?Y7S3\u00140[$Y7@v]%\u0014#Z%A&D9F\"Q2\u001a"));
      }

      aboolean[0] = false;
      spreen.spr_u25CF__u2501_/* $VF was: spr●━ */(0L);
      if (sprsto.spr_u2031__u251C_/* $VF was: spr‱├ */(i)) {
         aboolean[0] = false;
         sprdfo sprdfo = new sprdfo(spreen);
         sprzeo sprzeo = com.spire.presentation.packages.sprzeo.spr_u25A2__u2518_/* $VF was: spr▢┘ */(sprdfo, new sprlmo(null));
         sprphja sprphja = sprdfo.spr_u00AC__u2519_/* $VF was: spr¬┙ */();
         sprcno sprcno = new sprcno(null);
         sprcno.spr_u2538__u00A9_/* $VF was: spr┸© */(1);
         sprcno.spr_u2588__u2515_/* $VF was: spr█┕ */((boolean)j);
         float f = sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         float f1 = sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         float f2 = f / f1;
         if (f > 2048.0F) {
            f = 2048.0F;
            f1 = (int)(2048.0F / f2);
            sprphja = new sprphja(f, f1);
            aboolean[0] = true;
         }

         sprmrn sprmrn;
         if ((sprmrn = sprzeo.spr_u2514__u2518_/* $VF was: spr└┘ */(sprphja, sprcno)) == null) {
            throw new sprquha(
               new StringBuilder()
                  .insert(0, sprpeka.spr_u2156__u201C_/* $VF was: spr⅖“ */("UEd\rh@`Jd\rgBs@`Y!Dr\roBu\rrXq]n_uHe\u0003!khAdkn_lLu\u0010"))
                  .append(i)
                  .toString()
            );
         }

         sprvkja sprvkja = new sprvkja((int)f, (int)f1);
         sprfrja sprfrja = new sprzyo(sprvkja).spr_u201C__u2517_/* $VF was: spr“┗ */();
         new sprcho(sprzeo.spr_u2031_.spr_u244A__u00A9_/* $VF was: spr⑊© */()).spr_u222D__u2519_/* $VF was: spr∭┙ */(sprmrn, sprphja, sprfrja, 0.0F, 0.0F, f, f1);
         return sprvkja;
      } else {
         return i == 8 ? spr_u2109__u251B_/* $VF was: spr℉┛ */(spreen) : spr_u21A1__u251B_/* $VF was: spr↡┛ */(spreen);
      }
   }

   @Override
   public void spr_u2550__u251A_/* $VF was: spr═┚ */(spreen spreen, int i) {
      switch (i) {
         case 5:

            this.spr_u322D__u20DF__u251B_/* $VF was: spr㈭⃟┛ */(spreen, 80);
            return;
         case 6:
            this.spr_u233B__u251C_/* $VF was: spr⌻├ */(spreen);
            return;
         case 7:
            this.spr_u222F__u2517_/* $VF was: spr∯┗ */(spreen);
            return;
         case 8:
            this.spr_u2446__u251B_/* $VF was: spr⑆┛ */(spreen, 5, 0);
            return;
         case 9:
            this.spr_u222E__u251B_/* $VF was: spr∮┛ */(spreen);
            return;
         default:
            throw new IllegalStateException(sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("w7Z8[\"\u0014%U Qv]8\u0014\"\\?Gv];U1QvR9F;U\"\u001a"));
      }
   }

   public static void spr_u233E__u251C_/* $VF was: spr⌾├ */(sprgmja sprgmja, spreen spreen) {
      switch (spr_u2102__u2517_/* $VF was: sprℂ┗ */(sprgmja.spr_u2518__u2517_/* $VF was: spr┘┗ */())) {
         case 2:
         case 3:

            spr_u215E__u251B_/* $VF was: spr⅞┛ */((sprznja)sprgmja, spreen);
            return;
         case 4:
         case 6:
         case 7:
         case 8:
         case 9:
         default: {
            sprvyo sprvyo = new sprvyo((sprvkja)sprgmja);
            sprvyo.spr_u233B__u251C_/* $VF was: spr⌻├ */(spreen);
            sprvyo.spr_u258E__u251B_/* $VF was: spr▎┛ */(null);
            return;
         }
         case 5: {
            sprvyo sprvyox = new sprvyo((sprvkja)sprgmja);
            sprvyox.spr_u322D__u20DF__u251B_/* $VF was: spr㈭⃟┛ */(spreen, 80);
            sprvyox.spr_u258E__u251B_/* $VF was: spr▎┛ */(null);
         }
      }
   }

   public sprvyo(byte[] abyte) {
      sprvyo sprvyo;
      label21: {
         try {
            this.spr_u322D__u20DF__u2517_/* $VF was: spr㈭⃟┗ */(new sprvkja(new sprpdja(abyte)));
         } catch (sprquha sprquha) {
            if (sprsto.spr_u2510__u251B_/* $VF was: spr┐┛ */(abyte)) {
               abyte = sprsto.spr_u233C__u251C_/* $VF was: spr⌼├ */(new sprujo(new sprpdja(abyte)), abyte.length);
               sprvyo = this;
               this.spr_u322D__u20DF__u2517_/* $VF was: spr㈭⃟┗ */(new sprvkja(new sprpdja(abyte)));
               break label21;
            }

            throw sprquha;
         }

         sprvyo = this;
      }

      sprvyo.spr_u2510__u2517_/* $VF was: spr┐┗ */(abyte);
   }

   public sprpeja spr_u2122__u2013_/* $VF was: spr™– */() {
      return new sprpeja(0, 0, this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public void spr_u2243__u251C_/* $VF was: spr≃├ */(spruap spruap) {
      if (!sprsto.spr_u2522__u251B_/* $VF was: spr┢┛ */(
         this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      )) {
         boolean flag = spruap.spr_u258A__u251B_/* $VF was: spr▊┛ */() == 2;
         if (flag) {
            sprvkja sprvkja = spr_u2501__u251B_/* $VF was: spr━┛ */(
               this.spr_u3020__u00AC_/* $VF was: spr〠¬ */(), spruap.spr_u322D__u20DF__u2508_/* $VF was: spr㈭⃟┈ */(), spruap.spr_u25D1__u2508_/* $VF was: spr◑┈ */()
            );
            this.spr_u258E__u251B_/* $VF was: spr▎┛ */(spr_u2030__u251B_/* $VF was: spr‰┛ */(sprvkja, spruap.spr_u258A__u251B_/* $VF was: spr▊┛ */()));
         } else {
            sprvkja sprvkjax = spr_u2030__u251B_/* $VF was: spr‰┛ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */(), spruap.spr_u258A__u251B_/* $VF was: spr▊┛ */());
            this.spr_u258E__u251B_/* $VF was: spr▎┛ */(spr_u2501__u251B_/* $VF was: spr━┛ */(sprvkjax, spruap.spr_u322D__u20DF__u2508_/* $VF was: spr㈭⃟┈ */(), spruap.spr_u25D1__u2508_/* $VF was: spr◑┈ */()));
         }
      }
   }

   @sprtea
   public sprvyo(sprqso sprqso, sprlfja sprlfja) {
      sprvkja sprvkja = new sprvkja(sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
      sprfrja sprfrja;
      (sprfrja = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(sprvkja))
         .spr_u2326__u00B6_/* $VF was: spr⌦¶ */(
            sprqso.spr_u25A4__u251A_/* $VF was: spr▤┚ */(), new sprpeja(0, 0, sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
         );
      this.spr_u322D__u20DF__u2517_/* $VF was: spr㈭⃟┗ */(sprvkja);
      sprfrja.spr_u222D__u00AE_/* $VF was: spr∭® */();
      sprfrja.dispose();
   }

   public static sprgmja spr_uFEFF__u2014__u251C_/* $VF was: spr﻿—├ */(spreen spreen) {
      return sprgmja.spr_u21C7__u201C_/* $VF was: spr⇇“ */(spreen);
   }

   public void spr_u233B__u251B_/* $VF was: spr⌻┛ */(sprwgp sprwgp) {
      sprmqja sprmqjax = sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(0, 0, 0, 0);
      sprmqja sprmqjax__local188_15 = sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */();
      sprvyo sprvyo = new sprvyo(
         this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), this.spr_u2026__u2513_/* $VF was: spr…┓ */(), this.spr_u2544__u250F_/* $VF was: spr╄┏ */(), 2498570
      );

      int i;
      int j;
      for (int l = i = 0; l < this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(); l = ++i) {
         for (int k = j = 0; k < this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(); k = ++j) {
            sprwbp sprwbp = com.spire.presentation.packages.sprwbp.spr_u25D0__u2520_/* $VF was: spr◐┠ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2156__u251A_/* $VF was: spr⅖┚ */(i, j));
            sprvyo.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2519__u233E__uFEFF__u2014_/* $VF was: spr┙⌾﻿— */(i, j, sprwgp.spr_u322C__u20DD__u2528_/* $VF was: spr㈬⃝┨ */(sprwbp) ? sprmqjax__local188_15 : sprmqjax__local188_15);
         }
      }

      this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().dispose();
      this.spr_u258E__u251B_/* $VF was: spr▎┛ */(sprvyo.spr_u3020__u00AC_/* $VF was: spr〠¬ */());
      sprvyo.spr_u258E__u251B_/* $VF was: spr▎┛ */(null);
   }

   @sprtea
   public sprvyo(sprgmja sprgmja) {
      this.spr_u322D__u20DF__u2517_/* $VF was: spr㈭⃟┗ */(sprgmja);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprvyo spr_u2018__u251C_/* $VF was: spr‘├ */(sprpeja sprpeja, sprlfja sprlfja, float f, float f1) {
      sprvyo sprvyo;
      sprfrja sprfrjax = sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(
         (sprvyo = new sprvyo(
               sprlfja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprlfja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), f, f1, this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2582__u2517_/* $VF was: spr▂┗ */()
            ))
            .spr_u3020__u00AC_/* $VF was: spr〠¬ */()
      );
      boolean flag = false /* VF: Semaphore variable */;

      sprfrja sprfrjax__local224_15 = sprfrjax;
      label96: {
         try {
            flag = true;
            sprfrjax__local224_15.spr_u253D__u250F_/* $VF was: spr┽┏ */(7);
            sprfrjax__local224_15.spr_u2526__u232E__uFEFF__u2014_/* $VF was: spr┦⌮﻿— */(2);
            sprrkja sprrkja = new sprrkja();
            boolean flag1 = false /* VF: Semaphore variable */;

            try {
               flag1 = true;
               sprrkja.spr_u252A__u250A_/* $VF was: spr┪┊ */(3);
               sprfrjax__local224_15.spr_u2508__u2339__uFEFF__u2014_/* $VF was: spr┈⌹﻿— */(
                  this.spr_u3020__u00AC_/* $VF was: spr〠¬ */(),
                  sprvyo.spr_u2122__u2013_/* $VF was: spr™– */(),
                  sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(),
                  sprpeja.spr_u3181_(),
                  sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
                  sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
                  2,
                  sprrkja
               );
               flag1 = false;
            } finally {
               if (flag1) {
                  if (sprrkja != null) {
                     sprrkja.dispose();
                  }
               }
            }

            if (sprrkja != null) {
               sprrkja.dispose();
               flag = false;
               break label96;
            }

            flag = false;
         } finally {
            if (flag) {
               if (sprfrjax__local224_15 != null) {
                  sprfrjax__local224_15.dispose();
               }
            }
         }

      }

      if (sprfrjax__local224_15 != null) {
         sprfrjax__local224_15.dispose();
         return sprvyo;
      } else {
         return sprvyo;
      }
   }

   @sprtea
   public sprvyo(sprvkja sprvkja) {
      this.spr_u322D__u20DF__u2517_/* $VF was: spr㈭⃟┗ */(sprvkja);
   }

   public void spr_u2020__u251B_/* $VF was: spr†┛ */(sprylp sprylp) {
      this.spr_u258E__u251B_/* $VF was: spr▎┛ */(spr_u3181__u251B_/* $VF was: sprㆁ┛ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */(), sprylp, false));
   }

   public static void spr_u2578__u251B_/* $VF was: spr╸┛ */(sprvkja sprvkja, String s) {
      sprvyo sprvyo = new sprvyo(sprvkja);
      sprgfja sprgfja = new sprgfja(new StringBuilder().insert(0, s).append(sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("xD8S")).toString(), 2);

      try {
         sprvyo.spr_u233B__u251C_/* $VF was: spr⌻├ */(sprgfja);
      } finally {
         if (sprgfja != null) {
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
       public void spr_u2157__u2517_(sprgeja arg0, sprvyo arg1, sprgeja arg2, boolean arg3, boolean arg4) {
        sprfrja sprfrja2;
        sprfrja sprfrja3;
        block13: {
            sprfrja3 = sprfrja.spr_u222C__u2339__uFEFF__u2014_((sprgmja)arg1.spr_u3020__u00AC_());
            try {
                sprfqja sprfqja2;
                sprfqja sprfqja3;
                block12: {
                    sprfrja3.spr_u253D__u250F_(5);
                    sprfrja3.spr_u251D__u00A7_(3);
                    int n = arg3 ? -1 : 1;
                    int n2 = arg4 ? -1 : 1;
                    sprfqja3 = new sprfqja((float)n, 0.0f, 0.0f, (float)n2, 0.0f, 0.0f);
                    try {
                        block11: {
                            sprgeja sprgeja2 = arg2;
                            float f = arg3 ? -sprgeja2.spr_u2546__uFEFF__u2014_() - arg2.spr_u222B__u00AC_() : sprgeja2.spr_u2546__uFEFF__u2014_();
                            sprgeja sprgeja3 = arg2;
                            float f2 = arg4 ? -sprgeja3.spr_u3181_() - arg2.spr_u2525__uFEFF__u2014_() : sprgeja3.spr_u3181_();
                            sprsuja[] sprsujaArray = new sprsuja[3];
                            sprsujaArray[0] = new sprsuja(f, f2);
                            sprsujaArray[1] = new sprsuja(f + arg2.spr_u222B__u00AC_(), f2);
                            sprsujaArray[2] = new sprsuja(f, f2 + arg2.spr_u2525__uFEFF__u2014_());
                            sprsuja[] sprsujaArray2 = sprsujaArray;
                            sprfrja3.spr_u2521__u2122_(sprfqja3);
                            sprrkja sprrkja2 = new sprrkja();
                            try {
                                sprrkja2.spr_u252A__u250A_(3);
                                sprfrja3.spr_u252E__u2339__uFEFF__u2014_((sprgmja)this.spr_u3020__u00AC_(), sprsujaArray2, arg0, 2, sprrkja2);
                                if (sprrkja2 == null) break block11;
                                sprfqja2 = sprfqja3;
                            }
                            catch (Throwable throwable) {
                                if (sprrkja2 != null) {
                                    sprrkja2.dispose();
                                }
                                throw throwable;
                            }
                            sprrkja2.dispose();
                            break block12;
                        }
                        sprfqja2 = sprfqja3;
                    }
                    catch (Throwable throwable) {
                        if (sprfqja3 != null) {
                            sprfqja3.dispose();
                        }
                        throw throwable;
                    }
                }
                if (sprfqja2 != null) {
                    sprfrja2 = sprfrja3;
                    sprfqja3.dispose();
                    break block13;
                }
                sprfrja2 = sprfrja3;
            }
            catch (Throwable throwable) {
                if (sprfrja3 != null) {
                    sprfrja3.dispose();
                }
                throw throwable;
            }
        }
        if (sprfrja2 != null) {
            sprfrja3.dispose();
            return;
        }
    }

   @Override
   public void spr_u2504__u2517_/* $VF was: spr┄┗ */() {
      sprvyo sprvyo = new sprvyo(
         this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), this.spr_u2026__u2513_/* $VF was: spr…┓ */(), this.spr_u2544__u250F_/* $VF was: spr╄┏ */(), 137224
      );
      sprpeja sprpeja = this.spr_u2122__u2013_/* $VF was: spr™– */();
      this.spr_u2519__u251B_/* $VF was: spr┙┛ */(sprpeja, sprvyo, sprpeja);
      this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().dispose();
      this.spr_u258E__u251B_/* $VF was: spr▎┛ */(sprvyo.spr_u3020__u00AC_/* $VF was: spr〠¬ */());
      sprvyo.spr_u258E__u251B_/* $VF was: spr▎┛ */(null);
   }

   public void spr_u233B__u251C_/* $VF was: spr⌻├ */(spreen spreen) {
      this.spr_u251D__u2517_/* $VF was: spr┝┗ */();
      if (sprnsp.spr_u2154__u252A_/* $VF was: spr⅔┪ */() == 0) {
         spr_uFEFF__u2014__u251B_/* $VF was: spr﻿—┛ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */(), spreen);
      } else {
         sprpdja sprpdja = new sprpdja();
         spr_uFEFF__u2014__u251B_/* $VF was: spr﻿—┛ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */(), sprpdja);
         spr_u21A0__u251B_/* $VF was: spr↠┛ */(sprpdja, spreen, this.spr_u2026__u2513_/* $VF was: spr…┓ */(), this.spr_u2544__u250F_/* $VF was: spr╄┏ */());
      }
   }

   public static byte[] spr_u2587__u251B_/* $VF was: spr▇┛ */(sprqso sprqso) {
      sprpdja sprpdja = new sprpdja();

      try {
         spr_u233E__u251C_/* $VF was: spr⌾├ */(sprqso.spr_u25A4__u251A_/* $VF was: spr▤┚ */(), sprpdja);
         return sprmvo.spr_u25A2__u2516_/* $VF was: spr▢┖ */(sprpdja);
      } finally {
         if (sprpdja != null) {
            sprpdja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public boolean spr_u25A1__u251B_/* $VF was: spr□┛ */() {
      switch (this.spr_u2339__u251C_/* $VF was: spr⌹├ */()) {
         case 0:

            return spr_u2156__u251B_/* $VF was: spr⅖┛ */(spr_u233C__u251B_/* $VF was: spr⌼┛ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2582__u2517_/* $VF was: spr▂┗ */()));
         case 1:
            return spr_u2587__u251A_/* $VF was: spr▇┚ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2579__u2512_/* $VF was: spr╹┒ */());
         case 2:
            return false;
         default:
            return false;
      }
   }

   public sprwhp spr_u215B__u2517_/* $VF was: spr⅛┗ */() {
      sprvyo sprvyo = null;

      try {
         return (sprvyo = this.spr_u2242__u251B_/* $VF was: spr≂┛ */()).spr_u2120__u251A_/* $VF was: spr℠┚ */(false);
      } finally {
         if (sprvyo != this && sprvyo != null) {
            sprvyo.spr_u215D__u2122_/* $VF was: spr⅝™ */();
         }
      }
   }

   @sprtea
   public void spr_u222C__u251B_/* $VF was: spr∬┛ */(sprwbp sprwbp) {
      this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u322F__u20E0__u233C__uFEFF__u2014_/* $VF was: spr㈯⃠⌼﻿— */(sprwbp.spr_u2031__u2520_/* $VF was: spr‱┠ */());
   }

   public int spr_u251E__u251B_/* $VF was: spr┞┛ */() {
      return sprvkja.spr_u2581__u00AC__uFEFF__u2014_/* $VF was: spr▁¬﻿— */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2582__u2517_/* $VF was: spr▂┗ */());
   }

   public sprxro spr_u252D__u251B_/* $VF was: spr┭┛ */() {
      sprpeja sprpeja = new sprpeja(
         0, 0, this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
      );
      sprbnja sprbnja = this.spr_u3020__u00AC_/* $VF was: spr〠¬ */()
         .spr_u2515__u233C__uFEFF__u2014_/* $VF was: spr┕⌼﻿— */(sprpeja, 3, this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2582__u2517_/* $VF was: spr▂┗ */());
      return new sprxro(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */(), sprbnja);
   }

   public void spr_u322D__u20DF__u251B_/* $VF was: spr㈭⃟┛ */(spreen spreen, int i) {
      this.spr_u251D__u2517_/* $VF was: spr┝┗ */();
      spr_u258B__u251A_/* $VF was: spr▋┚ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */(), spreen, i);
   }

   public void spr_uFE3C__u251C_/* $VF was: spr︼├ */(int i, int j, sprwbp sprwbp) {
      this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2519__u233E__uFEFF__u2014_/* $VF was: spr┙⌾﻿— */(i, j, sprwbp.spr_u2031__u2520_/* $VF was: spr‱┠ */());
   }

   @sprtea
   public void spr_u258D__u251B_/* $VF was: spr▍┛ */(sprvyo sprvyo, sprctja sprctja) {
      this.spr_u25A4__u251A_/* $VF was: spr▤┚ */().spr_u2551__u2339__uFEFF__u2014_/* $VF was: spr║⌹﻿— */(sprvyo.spr_u25A4__u251A_/* $VF was: spr▤┚ */(), sprctja);
   }

   public void spr_u2446__u251B_/* $VF was: spr⑆┛ */(spreen spreen, int i, int j) {
      this.spr_u251D__u2517_/* $VF was: spr┝┗ */();
      sprcyo sprcyo = new sprcyo();

      try {
         sprcyo.spr_u2546__u2517_/* $VF was: spr╆┗ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */(), spreen, i, j, false);
      } finally {
         if (sprcyo != null) {
            sprcyo.spr_u215D__u2122_/* $VF was: spr⅝™ */();
         }
      }
   }

   public void spr_u215A__u2517_/* $VF was: spr⅚┗ */(int i, int j, int k) {
      this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2519__u233E__uFEFF__u2014_/* $VF was: spr┙⌾﻿— */(i, j, sprmqja.spr_u251E__u2019__uFEFF__u2014_/* $VF was: spr┞’﻿— */(k));
   }

   public sprvyo(int i, int j, float f, float f1, int k) {
      if (spr_u21AE__u251C_/* $VF was: spr↮├ */(k) == 1) {
         k = 2498570;
      }

      sprvkja sprvkja = new sprvkja(i, j, k);
      sprvkja.spr_u215F__u2517_/* $VF was: spr⅟┗ */(f, f1);
      this.spr_u322D__u20DF__u2517_/* $VF was: spr㈭⃟┗ */(sprvkja);
   }

      public void spr_u2519__u251B_(com.spire.presentation.packages.sprpeja arg0, com.spire.presentation.packages.sprvyo arg1, com.spire.presentation.packages.sprpeja arg2) {
      com.spire.presentation.packages.sprvkja recoveredValue0 = arg1.spr_u3020__u00AC_();
      com.spire.presentation.packages.sprfrja recoveredValue1 = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(recoveredValue0));
      com.spire.presentation.packages.sprfrja recoveredValue2 = recoveredValue1;
      tryExitrecoveredValue3: {
try {
         ((com.spire.presentation.packages.sprfrja)(recoveredValue2)).spr_u253D__u250F_((int)(7));
         com.spire.presentation.packages.sprvkja recoveredValue4 = this.spr_u3020__u00AC_();
         ((com.spire.presentation.packages.sprfrja)(recoveredValue2)).spr_u2243__u00B6_((com.spire.presentation.packages.sprgmja)(recoveredValue4), (com.spire.presentation.packages.sprpeja)(arg2), (com.spire.presentation.packages.sprpeja)(arg0), (int)(2));
         
         break tryExitrecoveredValue3;
      } catch (java.lang.Throwable recoveredValue6) {
         if (recoveredValue2 == null) {
            throw recoveredValue6;
         } else {
            ((com.spire.presentation.packages.sprfrja)(recoveredValue2)).dispose();
            throw recoveredValue6;
         }
      }
      }
      if (!(recoveredValue2 == null)) {
         ((com.spire.presentation.packages.sprfrja)(recoveredValue2)).dispose();
         return;
      }
      return;
   }


   @sprtea
   public void spr_u2539__u251B_/* $VF was: spr┹┛ */(sprxro sprxro) {
      this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2326__u2120_/* $VF was: spr⌦℠ */(sprxro.spr_u201D_);
   }

   public sprvyo(spreen spreen) {
      this(sprmvo.spr_u25A2__u2516_/* $VF was: spr▢┖ */(spreen));
   }

   public byte[] spr_u2153__u2517_/* $VF was: spr⅓┗ */() {
      if (spr_u21AE__u251C_/* $VF was: spr↮├ */(spr_u233C__u251B_/* $VF was: spr⌼┛ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2582__u2517_/* $VF was: spr▂┗ */())) != 0) {
         return null;
      }

      if (!spr_u2156__u251B_/* $VF was: spr⅖┛ */(spr_u233C__u251B_/* $VF was: spr⌼┛ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2582__u2517_/* $VF was: spr▂┗ */()))) {
         return null;
      }

      sprwhp sprwhp;
      return (sprwhp = spr_u322F__u20E0__u251B_/* $VF was: spr㈯⃠┛ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */(), true)).spr_u258A__u2527_/* $VF was: spr▊┧ */()
         ? sprwhp.spr_u233E__u2520_/* $VF was: spr⌾┠ */()
         : null;
   }

   public sprvyo(int i, int j, float f, float f1) {
      this(i, j, f, f1, 2498570);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public sprvyo(int i, int j, int k, int l, byte[] abyte, sprwbp[] asprwbp) {
      sprvkja sprvkja = new sprvkja(i, j, l);

      try {
         int i1;
         if (asprwbp != null) {
            for (int j1 = i1 = 0; j1 < sprvkja.spr_u2579__u2512_/* $VF was: spr╹┒ */().spr_u2510__u2013_/* $VF was: spr┐– */().length && i1 < asprwbp.length; j1 = i1) {
               sprmqja[] asprmqja = sprvkja.spr_u2579__u2512_/* $VF was: spr╹┒ */().spr_u2510__u2013_/* $VF was: spr┐– */();
               int k1 = i1;
               sprmqja sprmqja = asprwbp[i1].spr_u2031__u2520_/* $VF was: spr‱┠ */();
               i1++;
               asprmqja[k1] = sprmqja;
            }
         }

         sprpeja sprpeja = new sprpeja(0, 0, i, j);
         sprbnja sprbnja = sprvkja.spr_u2515__u233C__uFEFF__u2014_/* $VF was: spr┕⌼﻿— */(sprpeja, 2, l);

         try {
            sprtlia.spr_u2508__u222F__uFEFF__u2014_/* $VF was: spr┈∯﻿— */(abyte, 0, sprbnja.spr_u233A__u251C_/* $VF was: spr⌺├ */(), abyte.length);
         } catch (Throwable throwable) {
            sprvkja.spr_u2326__u2120_/* $VF was: spr⌦℠ */(sprbnja);
            throw throwable;
         }

         sprvkja.spr_u2326__u2120_/* $VF was: spr⌦℠ */(sprbnja);
         this.spr_u322D__u20DF__u2517_/* $VF was: spr㈭⃟┗ */(sprvkja);
      } catch (Exception exception) {
         sprvkja.dispose();
      }
   }

   @sprtea
   public void spr_u215F__u2517_/* $VF was: spr⅟┗ */(float f, float f1) {
      this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u215F__u2517_/* $VF was: spr⅟┗ */(f, f1);
   }

   @sprtea
   public sprvyo(sprqso sprqso) {
      this.spr_u322D__u20DF__u2517_/* $VF was: spr㈭⃟┗ */(new sprvkja(sprqso.spr_u25A4__u251A_/* $VF was: spr▤┚ */()));
   }

   public static byte[] spr_u2022__u251C_/* $VF was: spr•├ */(byte[] abyte) {
      if (sprnsp.spr_u2154__u252A_/* $VF was: spr⅔┪ */() == 0) {
         return abyte;
      }

      boolean flag = abyte[0] == 66 && abyte[1] == 77;
      if (!flag) {
         return abyte;
      }

      long i = 12L;
      long j = sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, 10) & 65535;
      boolean flag1 = sprtzja.spr_u2589__u2447__uFEFF__u2014_/* $VF was: spr▉⑇﻿— */(abyte, 14) == i;
      if ((sprtzja.spr_u233C__u2447__uFEFF__u2014_/* $VF was: spr⌼⑇﻿— */(abyte, flag1 ? 24 : 28) & 65535 & 4294967295L) == 16L) {
         sprgmja sprgmjax = sprgmja.spr_u21C7__u201C_/* $VF was: spr⇇“ */(new sprpdja(abyte));

         try {
            sprgmja sprgmjax__local616_21 = (sprgmja)sprgmjax.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();

            try {
               sprfrja sprfrja = sprero.spr_u2592__u251A_/* $VF was: spr▒┚ */(sprgmjax__local616_21);

               try {
                  sprgmjax__local616_21.spr_u25A4__u00AE__uFEFF__u2014_/* $VF was: spr▤®﻿— */(6);
                  switch ((int)j) {
                     case 54:

                        sprfrja.spr_u257E__u00A7_/* $VF was: spr╾§ */(sprgmjax__local616_21, new sprgvja(-(sprgmjax__local616_21.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - 6), -1));
                        sprfrja.spr_u257E__u00A7_/* $VF was: spr╾§ */(sprgmjax__local616_21, new sprgvja(6, 0));
                        break;
                     case 66:
                        sprfrja.spr_u257E__u00A7_/* $VF was: spr╾§ */(sprgmjax__local616_21, sprgvja.spr_u201D_);
                        break;
                     case 70:
                        sprfrja.spr_u257E__u00A7_/* $VF was: spr╾§ */(sprgmjax__local616_21, new sprgvja(sprgmjax__local616_21.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - 8, 1));
                        sprfrja.spr_u257E__u00A7_/* $VF was: spr╾§ */(sprgmjax__local616_21, new sprgvja(-8, 0));
                  }

                  sprpdja sprpdja = new sprpdja();
                  spr_u2520__u251B_/* $VF was: spr┠┛ */(sprgmjax__local616_21, sprpdja);
                  return sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
               } finally {
                  if (sprfrja != null) {
                     sprfrja.dispose();
                  }
               }
            } finally {
               if (sprgmjax__local616_21 != null) {
                  sprgmjax__local616_21.dispose();
               }
            }
         } finally {
            if (sprgmjax != null) {
               sprgmjax.dispose();
            }
         }
      } else {
         return abyte;
      }
   }

   public sprvyo(sprpip sprpip) {
      if (sprpip.spr_u2449__u250A_/* $VF was: spr⑉┊ */() != 2) {
         throw new IllegalArgumentException(sprprca.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002Q.@#F3\u00144F#G>\u0014?GvQ.D3W\"Q2\u001a"));
      }

      sprvdja sprvdja = (sprvdja)spriap.spr_u257D__u251A_/* $VF was: spr╽┚ */(sprpip);

      try {
         this.spr_u322D__u20DF__u2517_/* $VF was: spr㈭⃟┗ */((sprvkja)sprvdja.spr_u2523__u00A7_/* $VF was: spr┣§ */());
         this.spr_u2510__u2517_/* $VF was: spr┐┗ */(sprpip.spr_u2013__u2508_/* $VF was: spr–┈ */());
      } finally {
         if (sprvdja != null) {
            sprvdja.dispose();
         }
      }
   }

   public int spr_u2339__u251C_/* $VF was: spr⌹├ */() {
      return spr_u21AE__u251C_/* $VF was: spr↮├ */(spr_u233C__u251B_/* $VF was: spr⌼┛ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2582__u2517_/* $VF was: spr▂┗ */()));
   }

   public sprvyo spr_u25A0__u251A_/* $VF was: spr■┚ */(sprpeja sprpeja) {
      sprvyo sprvyo = new sprvyo(
         sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(),
         sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(),
         this.spr_u2026__u2513_/* $VF was: spr…┓ */(),
         this.spr_u2544__u250F_/* $VF was: spr╄┏ */(),
         this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2582__u2517_/* $VF was: spr▂┗ */()
      );
      this.spr_u2519__u251B_/* $VF was: spr┙┛ */(sprpeja, sprvyo, sprvyo.spr_u2122__u2013_/* $VF was: spr™– */());
      sprvyo.spr_u3027__u251A_/* $VF was: spr〧┚ */(this.spr_u2328__u2509_/* $VF was: spr⌨┉ */());
      return sprvyo;
   }

   @sprtea
   public void spr_u233E__u2517_/* $VF was: spr⌾┗ */(sprctja sprctja) {
      this.spr_u25A4__u251A_/* $VF was: spr▤┚ */().spr_u233E__u2517_/* $VF was: spr⌾┗ */(sprctja);
   }

   public sprwhp spr_u2120__u251A_/* $VF was: spr℠┚ */(boolean i) {
      if (i) {
         byte[] abyte = new sprjso().spr_u2514__u251B_/* $VF was: spr└┛ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */());
         return new sprwhp(abyte, null, false, 2, 1, null);
      }

      switch (spr_u21AE__u251C_/* $VF was: spr↮├ */(spr_u233C__u251B_/* $VF was: spr⌼┛ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2582__u2517_/* $VF was: spr▂┗ */()))) {
         case 0:

            return spr_u322F__u20E0__u251B_/* $VF was: spr㈯⃠┛ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */(), false);
         case 1:
            return spr_u253B__u251B_/* $VF was: spr┻┛ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */(), this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2579__u2512_/* $VF was: spr╹┒ */());
         case 2:
            return spr_u2339__u251B_/* $VF was: spr⌹┛ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */());
         default:
            throw new IllegalStateException(sprpeka.spr_u2156__u201C_/* $VF was: spr⅖“ */("TCjCnZo\rbBmBs\rr]`Nd\u0003"));
      }
   }

   @Override
   public void spr_u25A8__u251A_/* $VF was: spr▨┚ */(String s, int i) {
      sprgfja sprgfja = sprbhja.spr_u252D__u215B_/* $VF was: spr┭⅛ */(s);

      try {
         this.spr_u2550__u251A_/* $VF was: spr═┚ */(sprgfja, i);
      } finally {
         if (sprgfja != null) {
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   public static boolean spr_u2046__u2517_/* $VF was: spr⁆┗ */(sprvkja sprvkja) {
      return sprgmja.spr_u2102__u233A__uFEFF__u2014_/* $VF was: sprℂ⌺﻿— */(sprvkja.spr_u2582__u2517_/* $VF was: spr▂┗ */());
   }

   public int spr_u2156__u251A_/* $VF was: spr⅖┚ */(int i, int j) {
      return this.spr_u3020__u00AC_/* $VF was: spr〠¬ */().spr_u2156__u251A_/* $VF was: spr⅖┚ */(i, j).spr_u2447__u2528_/* $VF was: spr⑇┨ */();
   }

   public sprvkja spr_u25D0__u251A_/* $VF was: spr◐┚ */() {
      return this.spr_u3020__u00AC_/* $VF was: spr〠¬ */();
   }

   public void spr_u222F__u2517_/* $VF was: spr∯┗ */(spreen spreen) {
      this.spr_u251D__u2517_/* $VF was: spr┝┗ */();
      spr_u2520__u251B_/* $VF was: spr┠┛ */(this.spr_u3020__u00AC_/* $VF was: spr〠¬ */(), spreen);
   }

   public sprvyo(int i, int j) {
      this(i, j, 96.0F, 96.0F);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean spr_u2339__u2517_/* $VF was: spr⌹┗ */(byte[] abyte) {
      ByteArrayInputStream bytearrayinputstream = null;

      boolean flag;
      label120: {
         label121: {
            boolean flag1;
            try {
               try {
                  BufferedImage bufferedimage;
                  if ((bufferedimage = ImageIO.read(bytearrayinputstream = new ByteArrayInputStream(abyte))) == null) {
                     flag = false;
                     break label121;
                  }

                  flag1 = bufferedimage.getColorModel().hasAlpha();
               } catch (IOException ioexception4) {
                  flag = false;
                  break label120;
               }
            } catch (Throwable throwable) {
               if (bytearrayinputstream != null) {
                  try {
                     bytearrayinputstream.close();
                  } catch (IOException ioexception) {
                     throw throwable;
                  }

                  throw throwable;
               }

               throw throwable;
            }

            if (bytearrayinputstream != null) {
               try {
                  bytearrayinputstream.close();
                  return flag1;
               } catch (IOException ioexception3) {
               }
            }

            return flag1;
         }

         if (bytearrayinputstream != null) {
            try {
               bytearrayinputstream.close();
               return flag;
            } catch (IOException ioexception2) {
            }
         }

         return flag;
      }

      if (bytearrayinputstream != null) {
         try {
            bytearrayinputstream.close();
            return flag;
         } catch (IOException ioexception1) {
         }
      }

      return flag;
   }

   public sprvyo(int i, int j, int k) {
      this(i, j, 96.0F, 96.0F, k);
   }
   private sprvkja spr_u3020__u00AC_/* $VF was: spr〠¬ */() {
      return (sprvkja)this.spr_u25A4__u251A_/* $VF was: spr▤┚ */();
   }

   private static int spr_u233C__u251B_(int arg0) {
      switch (arg0) {
         case 135173:
         case 135174:
         case 1060876:

            return 137224;
         case 137224:
         case 139273:
         case 196865:
         case 197634:
         case 198659:
         case 925707:
         case 2498570:
            return arg0;
         case 397319:
         case 1851406:
         case 3424269:
         default:
            return 2498570;
         case 1052676:
            return 137224;
      }
   }

   private static int spr_u21AE__u251C_(int arg0) {
      switch (arg0) {
         case 135173:
         case 135174:
         case 137224:
         case 139273:
         case 397319:
         case 925707:
         case 1060876:
         case 1851406:
         case 2498570:
         case 3424269:

            return 0;
         case 196865:
         case 197634:
         case 198659:
            return 1;
         case 1052676:
            return 2;
         default:
            throw new IllegalStateException(sprpeka.spr_u2156__u201C_("xoFoBvC!]hUdA!Kn_lLu\u0003"));
      }
   }

   private static sprvkja spr_u2501__u251B_(sprvkja arg0, float arg1, float arg2) {
      if (spruap.spr_u2026__u251B_(arg2) && spruap.spr_u2547__u251B_(arg1)) {
         return arg0;
      } else {
         sprylp var3 = new sprylp();
         var3.spr_uFEFF__u2014__u2520_(sprokp.spr_u2518__u2527_(arg1, arg2));
         return spr_u203B__u251C_(arg0, var3);
      }
   }

   private static sprvkja spr_u2030__u251B_(sprvkja arg0, int arg1) {
      switch (arg1) {
         case 0:

            return arg0;
         case 1:
            sprylp var3 = new sprylp();
            var3.spr_uFEFF__u2014__u2520_(sprokp.spr_u21A0__u2520_());
            return spr_u203B__u251C_(arg0, var3);
         case 2:
            sprylp var2 = new sprylp();
            var2.spr_uFEFF__u2014__u2520_(sprokp.spr_u21A0__u2520_());
            var2.spr_u2508__u2527_(0.5F);
            return spr_u203B__u251C_(arg0, var2);
         default:
            throw new IllegalStateException(sprpeka.spr_u2156__u201C_("xoFoBvC!NnAn_!@nId\u0003"));
      }
   }

   private static void spr_uFEFF__u2014__u251B_(sprgmja arg0, spreen arg1) {
      arg0.spr_u2553__u233A__uFEFF__u2014_(arg1, sprrso.spr_u258C__u251B_(sprclja.spr_u2590__u2339__uFEFF__u2014_()), (sprctja)null);
   }

   private static boolean spr_u2156__u251B_(int arg0) {
      return (arg0 & 262144) != 0;
   }

   private static sprwhp spr_u322F__u20E0__u251B_(sprvkja arg0, boolean arg1) {
      boolean var2;
      if (!(var2 = spr_u2046__u2517_(arg0)) && arg1) {
         return new sprwhp(sprkpp.spr_u2031_, sprkpp.spr_u2031_, false, 0, 8, (sprwbp[])null);
      } else {
         byte[] var10000 = new byte[arg1 ? 0 : arg0.spr_u222B__u00AC_() * arg0.spr_u2525__uFEFF__u2014_() * 3];
         int var10002 = 1;
         byte[] var3 = var10000;
         var10000 = new byte[var2 ? arg0.spr_u222B__u00AC_() * arg0.spr_u2525__uFEFF__u2014_() : 0];
         var10002 = 1;
         byte[] var4 = var10000;
         boolean var5 = false;
         int var6 = 0;
         int var7 = 0;
         sprvyo var8 = new sprvyo(arg0);

         int var9;
         for(int var17 = var9 = 0; var17 < arg0.spr_u2525__uFEFF__u2014_(); var17 = var9) {
            int var10;
            for(int var18 = var10 = 0; var18 < arg0.spr_u222B__u00AC_(); var18 = var10) {
               int var11 = var8.spr_u2156__u251A_(var10, var9);
               sprwbp var12 = new sprwbp(var11);
               if (var2) {
                  byte var13 = (byte)var12.spr_u2026__u00A9_();
                  var4[var7++] = var13;
                  if ((var13 & 255) < 255) {
                     var5 = true;
                  }
               }

               if (!arg1) {
                  int var10003 = var6;
                  byte var10004 = (byte)var12.spr_u2557__uFE3C_();
                  ++var6;
                  var3[var10003] = var10004;
                  var10002 = var6;
                  var10003 = (byte)var12.spr_u2584__u2020_();
                  ++var6;
                  var3[var10002] = (byte)var10003;
                  int var19 = var6;
                  var10002 = (byte)var12.spr_u2512__u00AC_();
                  ++var6;
                  var3[var19] = (byte)var10002;
               }

               ++var10;
            }

            ++var9;
         }

         return new sprwhp(var3, var4, var5, 0, 8, (sprwbp[])null);
      }
   }

   private static void spr_u2520__u251B_(sprgmja arg0, spreen arg1) {
      arg0.spr_u2553__u233A__uFEFF__u2014_(arg1, sprrso.spr_u258C__u251B_(sprclja.spr_u25A8__u233A__uFEFF__u2014_()), (sprctja)null);
   }

   private void spr_u258E__u251B_(sprvkja arg0) {
      this.spr_u2544__u251A_(arg0);
   }


    private static /* synthetic */ sprrkja spr_u2023__u251B_(sprylp arg0) {
        sprrkja sprrkja2 = new sprrkja();
        if (arg0.spr_u2580__u2527_()) {
            sprrkja2.spr_u2508__u2527_(arg0.spr_u25A6__u2527_());
        }
        if (arg0.spr_u2247__u2520_().length > 0) {
            sprrkja2.spr_u25A7__u233B__uFEFF__u2014_(sprvyo.spr_u250C__u251B_(arg0.spr_u2247__u2520_()));
        }
        if (!arg0.spr_u2541__u2527_().spr_u251D__u2520_()) {
            sprrkja2.spr_u2551__u233B__uFEFF__u2014_(sprvyo.spr_u2580__u251B_(arg0.spr_u2541__u2527_()));
        }
        if (arg0.spr_u2501__u2527_() != null) {
            sprrkja2.spr_u250C__u233B__uFEFF__u2014_(arg0.spr_u2501__u2527_().spr_u25A7__u2528_().spr_u2031__u2520_(), arg0.spr_u2501__u2527_().spr_u2508__u2528_().spr_u2031__u2520_());
        }
        return sprrkja2;
    }
    private static /* synthetic */ void spr_u215E__u251B_(sprznja arg0, spreen arg1) {
        sprvyo sprvyo2;
        sprvyo sprvyo3;
        block19: {
            sprvyo3 = new sprvyo(1, 1);
            try {
                block18: {
                    sprvyo sprvyo4 = sprvyo3;
                    sprvyo4.spr_u25D0__u251A_().spr_u215F__u2517_(arg0.spr_u2026__u2513_(), arg0.spr_u2544__u250F_());
                    sprfrja sprfrja2 = sprero.spr_u2592__u251A_((sprgmja)sprvyo4.spr_u25D0__u251A_());
                    try {
                        sprznja sprznja2 = new sprznja(arg1);
                        try {
                            spreen spreen2;
                            block20: {
                                block16: {
                                    sprfrja sprfrja3 = sprero.spr_u2592__u251A_((sprgmja)sprznja2);
                                    try {
                                        sprpeja sprpeja2 = arg0.spr_u232D__u2517_().spr_u2122__u2013_();
                                        sprfrja3.spr_u2242__u2339__uFEFF__u2014_((sprgmja)arg0, sprpeja2);
                                        if (sprfrja3 == null) break block16;
                                        spreen2 = arg1;
                                    }
                                    catch (Throwable throwable) {
                                        if (sprfrja3 != null) {
                                            sprfrja3.dispose();
                                        }
                                        throw throwable;
                                    }
                                    sprfrja3.dispose();
                                    break block20;
                                }
                                spreen2 = arg1;
                            }
                            spreen2.spr_u222D__u00AE_();
                        }
                        finally {
                            if (sprznja2 != null) {
                                sprznja2.dispose();
                            }
                        }
                        if (sprfrja2 == null) break block18;
                        sprvyo2 = sprvyo3;
                    }
                    catch (Throwable throwable) {
                        if (sprfrja2 != null) {
                            sprfrja2.dispose();
                        }
                        throw throwable;
                    }
                    sprfrja2.dispose();
                    break block19;
                }
                sprvyo2 = sprvyo3;
            }
            catch (Throwable throwable) {
                if (sprvyo3 != null) {
                    sprvyo3.spr_u215D__u2122_();
                }
                throw throwable;
            }
        }
        if (sprvyo2 != null) {
            sprvyo3.spr_u215D__u2122_();
            return;
        }
    }

    private static /* synthetic */ void spr_u21A0__u251B_(spreen arg0, spreen arg1, double arg2, double arg3) {
        String string;
        arg0.spr_u25CF__u2501_(0L);
        sprmzo sprmzo2 = new sprmzo(arg0);
        sprruo sprruo2 = new sprruo(arg1);
        byte[] byArray = sprmzo2.spr_u2046__u2514_(8);
        sprruo2.spr_u2581__u2513_(byArray, 0, 8);
        int n = 0;
        do {
            sprmzo sprmzo3 = sprmzo2;
            long l = sprmzo3.spr_u00AC__u2518_() & 0xFFFFFFFFL;
            byte[] byArray2 = sprmzo3.spr_u2046__u2514_(4);
            byte[] byArray3 = sprmzo3.spr_u2046__u2514_((int)(l & 0xFFFFFFFFL));
            long l2 = sprmzo3.spr_u00AC__u2518_() & 0xFFFFFFFFL;
            string = sprszca.spr_u2536__u215B_().spr_u2532__u2518_(byArray2);
            if ("pHYs".equals(string)) {
                n = 1;
            }
            if ("IDAT".equals(string) && n == 0) {
                sprruo sprruo3 = sprruo2;
                sprruo sprruo4 = sprruo2;
                sprruo sprruo5 = sprruo2;
                sprruo5.spr_u2121__u251A_(9L);
                byte[] byArray4 = new byte[4];
                byArray4[0] = 112;
                byArray4[1] = 72;
                byArray4[2] = 89;
                byArray4[3] = 115;
                sprruo5.spr_u2581__u2513_(byArray4, 0, 4);
                sprruo4.spr_u2121__u251A_(sprpkja.spr_u2538__u2444__uFEFF__u2014_((Double)sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(arg2 / 0.0254))));
                sprruo4.spr_u2121__u251A_(sprpkja.spr_u2538__u2444__uFEFF__u2014_((Double)sprrgga.spr_u2328__u203B__uFEFF__u2014_((double)(arg3 / 0.0254))));
                sprruo3.spr_u00AE__u2503_((byte)1);
                sprruo3.spr_u2121__u251A_(0L);
                n = 1;
            }
            sprruo sprruo6 = sprruo2;
            sprruo2.spr_u2121__u251A_(l);
            sprruo6.spr_u2581__u2513_(byArray2, 0, 4);
            sprruo6.spr_u2581__u2513_(byArray3, 0, (int)(l & 0xFFFFFFFFL));
            sprruo2.spr_u2121__u251A_(l2);
        } while (!"IEND".equals(string));
        sprruo2.spr_u222D__u00AE_();
    }

    private static /* synthetic */ sprvkja spr_u21A1__u251B_(spreen arg0) {
        if (arg0 == null || arg0.spr_u2031__u2013_() == 0L) {
            return new sprvkja(sprsto.spr_u2524__u251B_());
        }
        return new sprvkja(arg0);
    }

    private /* synthetic */ sprvyo spr_u2242__u251B_() {
        if (this.spr_u3020__u00AC_().spr_u2582__u2517_() != 2498570) {
            sprpeja sprpeja2;
            sprvyo sprvyo2 = new sprvyo(this.spr_u222B__u00AC_(), this.spr_u2525__uFEFF__u2014_(), this.spr_u2026__u2513_(), this.spr_u2544__u250F_(), 2498570);
            sprvyo sprvyo3 = this;
            sprpeja sprpeja3 = sprpeja2 = sprvyo3.spr_u2122__u2013_();
            sprvyo3.spr_u2519__u251B_(sprpeja3, sprvyo2, sprpeja3);
            return sprvyo2;
        }
        sprvyo sprvyo4 = this;
        return sprvyo4;
    }

    private static /* synthetic */ sprwhp spr_u2339__u251B_(sprvkja arg0) {
        int n = 8;
        return new sprwhp(arg0.spr_u257E__u2339__uFEFF__u2014_(), new byte[0], false, 2, n, null);
    }

    private static /* synthetic */ sprytja spr_u2580__u251B_(sprjdp arg0) {
        int n;
        sprytja sprytja2 = new sprytja();
        int n2 = n = 0;
        while (n2 < 5) {
            int n3;
            int n4 = n3 = 0;
            while (n4 < 5) {
                int n5 = n;
                sprytja2.spr_u25A4__u233B__uFEFF__u2014_(n5, n3, arg0.spr_u21AE__u2013_(n5, n3++));
                n4 = n3;
            }
            n2 = ++n;
        }
        return sprytja2;
    }

    private static /* synthetic */ sprzuja[] spr_u250C__u251B_(sprhfp[] arg0) {
        int n;
        sprzuja[] sprzujaArray = new sprzuja[arg0.length];
        int n2 = n = 0;
        while (n2 < arg0.length) {
            sprzuja sprzuja2 = new sprzuja();
            int n3 = n;
            sprzuja2.spr_u2511__u233B__uFEFF__u2014_(arg0[n].spr_u21C7__u2520_().spr_u2031__u2520_());
            sprzuja2.spr_u00A7__u233C__uFEFF__u2014_(arg0[n3].spr_u2538__u2520_().spr_u2031__u2520_());
            sprzujaArray[n3] = sprzuja2;
            n2 = ++n;
        }
        return sprzujaArray;
    }
    private static /* synthetic */ sprwhp spr_u253B__u251B_(sprvkja arg0, sprcmja arg1) {
        sprwhp sprwhp2;
        block13: {
            sprbnja sprbnja2 = null;
            try {
                int n;
                sprbnja sprbnja3;
                int n2;
                sprvkja sprvkja2 = arg0;
                int n3 = sprvyo.spr_u233C__u251B_(sprvkja2.spr_u2582__u2517_());
                sprvkja sprvkja3 = arg0;
                sprbnja2 = sprvkja2.spr_u2515__u233C__uFEFF__u2014_(new sprpeja(0, 0, arg0.spr_u222B__u00AC_(), arg0.spr_u2525__uFEFF__u2014_()), 1, n3);
                switch (sprbnja2.spr_u2582__u2517_()) {
                    case 196865: {
                        n2 = 1;
                        sprbnja3 = sprbnja2;
                        break;
                    }
                    case 197634: {
                        n2 = 4;
                        sprbnja3 = sprbnja2;
                        break;
                    }
                    case 198659: {
                        n2 = 8;
                        sprbnja3 = sprbnja2;
                        break;
                    }
                    default: {
                        throw new IllegalStateException(sprprca.spr_u2156__u201C_((String)"w7Z8[\"\u0014&U$G3\u0014\"\\?GvD?L3XvR9F;U\"\u001a"));
                    }
                }
                if (sprbnja3.spr_u25D1__u251B_() < 0) {
                    throw new IllegalStateException(sprpeka.spr_u2156__u201C_((String)"l!OhYlLq\riLr\r`\roHfLuDwH!^u_hId\r`Ce\ruEh^!Dr\roBu\rxHu\rrXq]n_uHe\u0003"));
                }
                int n4 = (int)sprrgga.spr_u2019__u2042__uFEFF__u2014_((double)((float)sprbnja2.spr_u222B__u00AC_() * (float)n2 / 8.0f));
                byte[] byArray = new byte[n4 * sprbnja2.spr_u2525__uFEFF__u2014_()];
                boolean bl = sprvyo.spr_u2587__u251A_(arg1);
                byte[] byArray2 = new byte[bl ? sprbnja2.spr_u222B__u00AC_() * sprbnja2.spr_u2525__uFEFF__u2014_() : 0];
                boolean bl2 = false;
                int n5 = 0;
                int n6 = 0;
                long l = sprbnja2.spr_u233A__u251C_().spr_u2023__u232B__uFEFF__u2014_();
                int n7 = n = 0;
                while (n7 < sprbnja2.spr_u2525__uFEFF__u2014_()) {
                    sprtlia.spr_u2506__u222F__uFEFF__u2014_((sprrgja)new sprrgja(l), (byte[])byArray, (int)n6, (int)n4);
                    if (bl) {
                        int n8;
                        int n9 = n8 = 0;
                        while (n9 < sprbnja2.spr_u222B__u00AC_()) {
                            byte by = (byte)sprvyo.spr_u00AE__u251C_(byArray, n2, arg1, n6, n8).spr_u2026__u00A9_();
                            byArray2[n5++] = by;
                            if ((by & 0xFF) < 255) {
                                bl2 = true;
                            }
                            n9 = ++n8;
                        }
                    }
                    n6 += n4;
                    l += (long)sprbnja2.spr_u25D1__u251B_();
                    n7 = ++n;
                }
                sprwhp2 = new sprwhp(byArray, byArray2, bl2, 1, n2, sprvyo.spr_u00B6__u251B_(arg1));
                if (sprbnja2 == null) break block13;
            }
            catch (Throwable throwable) {
                if (sprbnja2 != null) {
                    arg0.spr_u2326__u2120_(sprbnja2);
                }
                throw throwable;
            }
            arg0.spr_u2326__u2120_(sprbnja2);
        }
        return sprwhp2;
    }

    private static /* synthetic */ sprwbp spr_u00AE__u251C_(byte[] arg0, int arg1, sprcmja arg2, int arg3, int arg4) {
        int n = (int)sprrgga.spr_u2547__u2042__uFEFF__u2014_((double)((float)arg4 * (float)arg1 / 8.0f));
        byte by = arg0[arg3 + n];
        int n2 = arg4 * arg1 % 8;
        int n3 = (1 << arg1) - 1;
        int n4 = (by & 0xFF & n3 << n2) >> n2;
        return sprwbp.spr_u25D0__u2520_((sprmqja)arg2.spr_u2510__u2013_()[n4]);
    }
    private static /* synthetic */ sprvkja spr_u3181__u251B_(sprvkja arg0, sprylp arg1, boolean arg2) {
        sprrkja sprrkja2 = sprvyo.spr_u2023__u251B_(arg1);
        try {
            sprvkja sprvkja2;
            sprzuja sprzuja2;
            sprvkja sprvkja3;
            block12: {
                block11: {
                    int n;
                    int n2 = n = arg2 ? arg0.spr_u2582__u2517_() : 2498570;
                    if (sprvyo.spr_u21AE__u251C_(arg0.spr_u2582__u2517_()) == 1 || arg1.spr_u2501__u2527_() != null) {
                        n = 2498570;
                    }
                    sprvkja3 = new sprvkja(arg0.spr_u222B__u00AC_(), arg0.spr_u2525__uFEFF__u2014_(), n);
                    sprvkja3.spr_u215F__u2517_(arg0.spr_u2026__u2513_(), arg0.spr_u2544__u250F_());
                    sprzuja[] sprzujaArray = null;
                    if (arg1.spr_u2247__u2520_().length > 0) {
                        int n3;
                        sprzujaArray = new sprzuja[arg1.spr_u2247__u2520_().length];
                        int n4 = n3 = 0;
                        while (n4 < sprzujaArray.length) {
                            sprzuja sprzuja3 = sprzuja2 = new sprzuja();
                            sprylp sprylp2 = arg1;
                            sprzuja3.spr_u2511__u233B__uFEFF__u2014_(sprylp2.spr_u2247__u2520_()[n3].spr_u21C7__u2520_().spr_u2031__u2520_());
                            int n5 = n3++;
                            sprzuja3.spr_u00A7__u233C__uFEFF__u2014_(sprylp2.spr_u2247__u2520_()[n5].spr_u2538__u2520_().spr_u2031__u2520_());
                            sprzujaArray[n5] = sprzuja2;
                            n4 = n3;
                        }
                    }
                    sprfrja sprfrja2 = sprero.spr_u2592__u251A_((sprgmja)sprvkja3);
                    try {
                        if (sprzujaArray != null) {
                            sprfrja2.spr_u21A0__u00AC_().setComposite((Composite)new sprzrja(sprzujaArray));
                        }
                        sprfrja2.spr_u2508__u2339__uFEFF__u2014_((sprgmja)arg0, new sprpeja(0, 0, arg0.spr_u222B__u00AC_(), arg0.spr_u2525__uFEFF__u2014_()), 0.0f, 0.0f, (float)arg0.spr_u222B__u00AC_(), (float)arg0.spr_u2525__uFEFF__u2014_(), 2, sprrkja2);
                        if (sprfrja2 == null) break block11;
                        sprvkja2 = arg0;
                    }
                    catch (Throwable throwable) {
                        if (sprfrja2 != null) {
                            sprfrja2.dispose();
                        }
                        throw throwable;
                    }
                    sprfrja2.dispose();
                    break block12;
                }
                sprvkja2 = arg0;
            }
            sprvkja2.dispose();
            return sprvkja3;
        }
        finally {
            if (sprrkja2 != null) {
                sprrkja2.dispose();
            }
        }
    }

    private static /* synthetic */ sprwbp[] spr_u00B6__u251B_(sprcmja arg0) {
        int n;
        sprmqja[] sprmqjaArray = arg0.spr_u2510__u2013_();
        sprwbp[] sprwbpArray = new sprwbp[sprmqjaArray.length];
        int n2 = n = 0;
        while (n2 < sprmqjaArray.length) {
            int n3 = n++;
            sprwbpArray[n3] = sprwbp.spr_u25D0__u2520_((sprmqja)sprmqjaArray[n3]);
            n2 = n;
        }
        return sprwbpArray;
    }

    private static /* synthetic */ sprvkja spr_u2109__u251B_(spreen arg0) {
        return new sprvkja(arg0);
    }

    private static /* synthetic */ boolean spr_u2587__u251A_(sprcmja arg0) {
        int n;
        sprmqja[] sprmqjaArray = arg0.spr_u2510__u2013_();
        int n2 = sprmqjaArray.length;
        int n3 = n = 0;
        while (n3 < n2) {
            if ((sprmqjaArray[n].spr_u2026__u00A9_() & 0xFF) != 255) {
                return true;
            }
            n3 = ++n;
        }
        return false;
    }
    private static /* synthetic */ void spr_u258B__u251A_(sprgmja arg0, spreen arg1, int arg2) {
        sprctja sprctja2;
        sprctja sprctja3;
        block11: {
            sprpnja sprpnja2 = sprrso.spr_u258C__u251B_((sprclja)sprclja.spr_u06E9__u233A__uFEFF__u2014_());
            sprctja3 = new sprctja();
            try {
                sprctja3.spr_u2544__u2022_()[0] = new sprjuja(sprfkja.spr_u00AE_, arg2);
                try {
                    arg0.spr_u2553__u233A__uFEFF__u2014_(arg1, sprpnja2, sprctja3);
                    sprctja2 = sprctja3;
                }
                catch (sprzxia sprzxia2) {
                    block10: {
                        arg1.spr_u25CF__u2501_(0L);
                        sprvkja sprvkja2 = new sprvkja(arg0);
                        try {
                            if (sprvkja2.spr_u2026__u2513_() != arg0.spr_u2026__u2513_() || sprvkja2.spr_u2544__u250F_() != arg0.spr_u2544__u250F_()) {
                                sprvkja2.spr_u215F__u2517_(arg0.spr_u2026__u2513_(), arg0.spr_u2544__u250F_());
                            }
                            sprvkja2.spr_u2553__u233A__uFEFF__u2014_(arg1, sprpnja2, sprctja3);
                            if (sprvkja2 == null) break block10;
                            sprctja2 = sprctja3;
                        }
                        catch (Throwable throwable) {
                            if (sprvkja2 != null) {
                                sprvkja2.dispose();
                            }
                            throw throwable;
                        }
                        sprvkja2.dispose();
                        break block11;
                    }
                    sprctja2 = sprctja3;
                }
            }
            catch (Throwable throwable) {
                if (sprctja3 != null) {
                    sprctja3.dispose();
                }
                throw throwable;
            }
        }
        if (sprctja2 != null) {
            sprctja3.dispose();
            return;
        }
    }

    private static sprvkja spr_u203B__u251C_(sprvkja arg0, sprylp arg1) {
        return spr_u3181__u251B_(arg0, arg1, true);
    }

    private static void spr_u2155__u251B_(sprgmja arg0, spreen arg1) {
        arg0.spr_u2553__u233A__uFEFF__u2014_(
            arg1,
            sprrso.spr_u258C__u251B_(sprclja.spr_u21A0__u233A__uFEFF__u2014_()),
            (sprctja)null
        );
    }
}
