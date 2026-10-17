package com.spire.presentation.packages;


import com.spire.presentation.packages.sprctw;
import com.spire.presentation.packages.sprdqr;
import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.sprenr;
import com.spire.presentation.packages.sprexv;
import com.spire.presentation.packages.sprglr;
import com.spire.presentation.packages.sprgmga;
import com.spire.presentation.packages.sprgpr;
import com.spire.presentation.packages.sprgvx;
import com.spire.presentation.packages.sprhor;
import com.spire.presentation.packages.sprkez;
import com.spire.presentation.packages.sprlpca;
import com.spire.presentation.packages.sprmxv;
import com.spire.presentation.packages.sprnmga;
import com.spire.presentation.packages.spronr;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprpgr;
import com.spire.presentation.packages.sprrgv;
import com.spire.presentation.packages.sprrjr;
import com.spire.presentation.packages.sprrnr;
import com.spire.presentation.packages.sprszca;
import com.spire.presentation.packages.sprtor;
import com.spire.presentation.packages.sprurr;
import com.spire.presentation.packages.spruvv;
import com.spire.presentation.packages.sprvzs;
import com.spire.presentation.packages.sprxuv;
import com.spire.presentation.packages.spryir;
import com.spire.presentation.packages.sprzlr;
import com.spire.presentation.DocumentReadException;
import com.spire.presentation.ShapeNode;
import com.spire.presentation.ShapeType;
import java.util.ArrayList;

public class sprwjr {
   public static sprrnr spr_u2506__u253E_/* $VF was: spr┆┾ */(sprenr sprenr, sprurr sprurr) {
      sprenr.setShapeType(ShapeType.LINE);
      double d0 = new sprrnr(sprurr.spr_u3004__u2509_/* $VF was: spr〄┉ */(), sprurr.spr_u2525__u250A_/* $VF was: spr┥┊ */()).spr_u215A__u2525_/* $VF was: spr⅚┥ */()
         - sprurr.spr_u3004__u253D_/* $VF was: spr〄┽ */()
         - sprurr.spr_u215E__u253D_/* $VF was: spr⅞┽ */();
      return new sprrnr(spr_u252E__u253E_/* $VF was: spr┮┾ */(sprurr), d0, 0.0);
   }

   public static spronr[] spr_u00AC__u253E_/* $VF was: spr¬┾ */(sprhor sprhor, sprrnr sprrnr, sprglr sprglr, sprglr sprglr2, sprpgr sprpgr) {
      sprtor sprtor = new sprtor();
      sprtor sprtorx = new sprtor();
      sprrnr sprrnrx = sprglr.spr_uFE34__u2540_/* $VF was: spr︴╀ */();
      sprrnr sprrnrx__local21_14 = sprglr.spr_uFE34__u2540_/* $VF was: spr︴╀ */();
      sprwvn sprwvn = sprrnrx__local21_14.spr_u25D0__u253D_/* $VF was: spr◐┽ */(sprrnr.spr_u2247__u253E_/* $VF was: spr≇┾ */(), sprrnr.spr_u2521__u253D_/* $VF was: spr┡┽ */());
      sprwvn sprwvnx = sprrnrx__local21_14.spr_u25D0__u253D_/* $VF was: spr◐┽ */(sprrnr.spr_u233E__u253E_/* $VF was: spr⌾┾ */(), sprrnr.spr_u2578__u253E_/* $VF was: spr╸┾ */());
      int i = 0;
      int j = 0;

      int a;
      for (int k3 = a = 0; k3 < sprwvn.size() && i == 0; k3 = ++a) {
         sprtor sprtorxx = (sprtor)sprwvn.get(a);

         int ax;
         for (int l2 = ax = 0; l2 < sprwvnx.size(); l2 = ++ax) {
            sprtor sprtorxxx = (sprtor)sprwvnx.get(ax);
            int axx = sprtorxx.spr_u2595__u253E_/* $VF was: spr▕┾ */() + sprtorxxx.spr_u2595__u253E_/* $VF was: spr▕┾ */();
            int j1 = sprtorxx.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() + sprtorxxx.spr_u3180__u253D_/* $VF was: sprㆀ┽ */();
            if (axx == 0
               && j1 == 0
               && (
                  sprtorxx.spr_u2595__u253E_/* $VF was: spr▕┾ */() == 1 && sprglr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() < sprglr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                     || sprtorxx.spr_u2595__u253E_/* $VF was: spr▕┾ */() == -1 && sprglr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() > sprglr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
                     || sprtorxx.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() == 1 && sprglr.spr_u3181_() < sprglr.spr_u3181_()
                     || sprtorxx.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() == -1 && sprglr.spr_u3181_() > sprglr.spr_u3181_()
               )) {
               sprtor = sprtorxx;
               sprtorx = sprtorxxx;
               j = 1;
               i = 1;
               break;
            }
         }
      }

      if (i == 0) {
         for (int i3 = a = 0; i3 < sprwvn.size() && i == 0; i3 = ++a) {
            sprtor sprtorxx = (sprtor)sprwvn.get(a);

            int i2;
            for (int j3 = i2 = 0; j3 < sprwvnx.size(); j3 = ++i2) {
               sprtor sprtorxxx = (sprtor)sprwvnx.get(i2);
               int j2 = sprrnr.spr_u2247__u253E_/* $VF was: spr≇┾ */() > sprrnr.spr_u233E__u253E_/* $VF was: spr⌾┾ */()
                  ? sprtorxx.spr_u2595__u253E_/* $VF was: spr▕┾ */()
                  : sprtorxxx.spr_u2595__u253E_/* $VF was: spr▕┾ */();
               int k2 = sprrnr.spr_u2247__u253E_/* $VF was: spr≇┾ */() < sprrnr.spr_u233E__u253E_/* $VF was: spr⌾┾ */()
                  ? sprtorxx.spr_u2595__u253E_/* $VF was: spr▕┾ */()
                  : sprtorxxx.spr_u2595__u253E_/* $VF was: spr▕┾ */();
               int k1 = sprrnr.spr_u2521__u253D_/* $VF was: spr┡┽ */() > sprrnr.spr_u2578__u253E_/* $VF was: spr╸┾ */()
                  ? sprtorxx.spr_u3180__u253D_/* $VF was: sprㆀ┽ */()
                  : sprtorxxx.spr_u3180__u253D_/* $VF was: sprㆀ┽ */();
               int l1 = sprrnr.spr_u2521__u253D_/* $VF was: spr┡┽ */() < sprrnr.spr_u2578__u253E_/* $VF was: spr╸┾ */()
                  ? sprtorxx.spr_u3180__u253D_/* $VF was: sprㆀ┽ */()
                  : sprtorxxx.spr_u3180__u253D_/* $VF was: sprㆀ┽ */();
               if (j2 - k2 == -1 && k1 - l1 == -1) {
                  sprtor = sprtorxx;
                  sprtorx = sprtorxxx;
                  i = 1;
                  break;
               }
            }
         }
      }

      ArrayList arraylist;
      ArrayList arraylist1;
      label73: {
         arraylist = new ArrayList(4);
         arraylist.add(new spronr(sprrnr.spr_u2247__u253E_/* $VF was: spr≇┾ */(), sprrnr.spr_u2521__u253D_/* $VF was: spr┡┽ */()));
         if (i != 0) {
            if (j != 0) {
               sprzlr sprzlr = new sprzlr(sprrnr.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0, sprrnr.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0);
               sprzlr sprzlrx = new sprzlr(sprrnr.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / 2.0, sprrnr.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / 2.0);
               double d0 = sprhor.spr_u2551__u253D_/* $VF was: spr║┽ */(sprrjr.spr_uFEFF__u2014_);
               if (sprpgr == sprpgr.spr_u2020_) {
                  sprzlr = new sprzlr(d0, d0);
                  sprzlrx = new sprzlr(sprrnr.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - d0, sprrnr.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - d0);
                  arraylist1 = arraylist;
               } else {
                  if (sprpgr == sprpgr.spr_u2026_) {
                     sprzlr = new sprzlr(sprrnr.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - d0, sprrnr.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - d0);
                     sprzlrx = new sprzlr(d0, d0);
                  }

                  arraylist1 = arraylist;
               }

               arraylist1.add(
                  new spronr(
                     sprrnr.spr_u2247__u253E_/* $VF was: spr≇┾ */() + sprzlr.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprtor.spr_u2595__u253E_/* $VF was: spr▕┾ */(),
                     sprrnr.spr_u2521__u253D_/* $VF was: spr┡┽ */() + sprzlr.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * sprtor.spr_u3180__u253D_/* $VF was: sprㆀ┽ */()
                  )
               );
               arraylist.add(
                  new spronr(
                     sprrnr.spr_u233E__u253E_/* $VF was: spr⌾┾ */() + sprzlrx.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprtorx.spr_u2595__u253E_/* $VF was: spr▕┾ */(),
                     sprrnr.spr_u2578__u253E_/* $VF was: spr╸┾ */() + sprzlrx.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * sprtorx.spr_u3180__u253D_/* $VF was: sprㆀ┽ */()
                  )
               );
               arraylist1 = arraylist;
               break label73;
            }

            arraylist.add(
               new spronr(
                  sprrnr.spr_u2247__u253E_/* $VF was: spr≇┾ */() + sprrnr.spr_u222B__u00AC_/* $VF was: spr∫¬ */() * sprtor.spr_u2595__u253E_/* $VF was: spr▕┾ */(),
                  sprrnr.spr_u2521__u253D_/* $VF was: spr┡┽ */() + sprrnr.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() * sprtor.spr_u3180__u253D_/* $VF was: sprㆀ┽ */()
               )
            );
         }

         arraylist1 = arraylist;
      }

      arraylist1.add(new spronr(sprrnr.spr_u233E__u253E_/* $VF was: spr⌾┾ */(), sprrnr.spr_u2578__u253E_/* $VF was: spr╸┾ */()));
      spronr[] aspronr = new spronr[0];
      boolean flag = true;
      return (com.spire.presentation.packages.spronr[])arraylist.toArray(aspronr);
   }

   public static sprrnr spr_u2529__u253D_/* $VF was: spr┩┽ */(spronr[] aspronr) {
      if (aspronr.length <= 1) {
         return new sprrnr();
      }

      double d0 = -Double.MAX_VALUE;
      double d1 = -Double.MAX_VALUE;
      double d2 = Double.MAX_VALUE;
      double d3 = Double.MAX_VALUE;
      spronr[] a = aspronr;
      int i = aspronr.length;

      int ax;
      for (int k = ax = 0; k < i; k = ax) {
         spronr spronr = a[ax];
         d2 = Math.min(d2, spronr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         d3 = Math.min(d3, spronr.spr_u3181_());
         d0 = Math.max(d0, spronr.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */());
         ax++;
         d1 = Math.max(d1, spronr.spr_u3181_());
      }

      return new sprrnr(new spronr(d2, d3), new spronr(d0, d1));
   }

   public static sprrnr spr_u2502__u253E_/* $VF was: spr│┾ */(sprenr sprenr, spryir spryir) {
      sprenr.setShapeType(ShapeType.CURVED_ARC);
      sprenr.getAdjustments().get(0).setValue((float)spryir.spr_u00A9__u250B_/* $VF was: spr©┋ */());
      sprenr.getAdjustments().get(1).setValue((float)spryir.spr_u2013__u253E_/* $VF was: spr–┾ */());
      return new sprrnr(
         new spronr(spryir.spr_u2447__u253E_/* $VF was: spr⑇┾ */(), spryir.spr_u253B__u253E_/* $VF was: spr┻┾ */()),
         spryir.spr_u232B__u253D_/* $VF was: spr⌫┽ */(),
         spryir.spr_u232B__u253D_/* $VF was: spr⌫┽ */()
      );
   }

   public static void spr_u2023__u253E_/* $VF was: spr‣┾ */(spronr[] aspronr, double d0, double d1) {
      spronr spronr = spr_u2529__u253D_/* $VF was: spr┩┽ */(aspronr).spr_u250F__u232E_/* $VF was: spr┏⌮ */();

      int a;
      for (int j = a = 0; j < aspronr.length; j = a) {
         sprgpr ax = spronr.spr_u2327__u253E_/* $VF was: spr⌧┾ */(aspronr[a], spronr);
         int k = a;
         spronr spronrx = spronr.spr_u2532__u253D_/* $VF was: spr┲┽ */(ax.spr_u2595__u253E_/* $VF was: spr▕┾ */() * d0, ax.spr_u3180__u253D_/* $VF was: sprㆀ┽ */() * d1);
         a++;
         aspronr[k] = spronrx;
      }
   }

   public static void spr_u3027__u253D_(com.spire.presentation.ShapeNode arg0, com.spire.presentation.packages.spronr arg1, com.spire.presentation.packages.spronr[] arg2) {
      com.spire.presentation.packages.sprctw recoveredValue1 = new com.spire.presentation.packages.sprctw();
      com.spire.presentation.packages.sprctw recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprgwv recoveredValue3 = ((com.spire.presentation.packages.sprctw)(recoveredValue1)).spr_u233C__u2581_();
      com.spire.presentation.packages.sprwvv recoveredValue4 = ((com.spire.presentation.packages.sprgwv)(recoveredValue3)).spr_u2103__u257D_();
      com.spire.presentation.packages.sprmxv recoveredValue5 = ((com.spire.presentation.packages.sprwvv)(recoveredValue4)).spr_u322F__u20E0__u00AE_();
      com.spire.presentation.packages.sprgwv recoveredValue6 = ((com.spire.presentation.packages.sprctw)(recoveredValue2)).spr_u233C__u2581_();
      com.spire.presentation.packages.sprmxv[] recoveredValue7 = ((com.spire.presentation.packages.sprgwv)(recoveredValue6)).spr_u2533__u2547_();
      com.spire.presentation.packages.sprmxv recoveredValue8 = recoveredValue7[0];
      com.spire.presentation.packages.sprmxv recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprlpca recoveredValue10 = com.spire.presentation.packages.sprlpca.spr_u2026_;
      byte recoveredValue11 = ((com.spire.presentation.packages.sprlpca)(recoveredValue10)).spr_u2540_();
      ((com.spire.presentation.packages.sprmxv)(recoveredValue9)).spr_u2026__u257E_((byte)(recoveredValue11));
      com.spire.presentation.packages.spronr recoveredValue21 = new com.spire.presentation.packages.spronr((double)((((((com.spire.presentation.packages.spronr)((arg2[0]))).spr_u2546__uFEFF__u2014_()) - (((com.spire.presentation.packages.spronr)(arg1)).spr_u2546__uFEFF__u2014_())))), (double)((((((com.spire.presentation.packages.spronr)((arg2[0]))).spr_u3181_()) - (((com.spire.presentation.packages.spronr)(arg1)).spr_u3181_())))));
      com.spire.presentation.packages.sprwjr.spr_u252B__u253D_((com.spire.presentation.packages.sprmxv)(recoveredValue9), (com.spire.presentation.packages.spronr)(recoveredValue21));
      int recoveredValue22 = 1;
      int recoveredValue23 = (int)(recoveredValue22);
      int recoveredValue24 = (int)(recoveredValue22);
      looprecoveredValue25: while (true) {
         int recoveredValue26 = arg2.length;
         if (recoveredValue24 >= recoveredValue26) {
            try {
               com.spire.presentation.packages.sprwjr.spr_u250C__u253E_((com.spire.presentation.ShapeNode)(arg0), (com.spire.presentation.packages.sprctw)(recoveredValue2));
               return;
            } catch (com.spire.presentation.DocumentReadException recoveredValue27) {
               ((com.spire.presentation.DocumentReadException)(recoveredValue27)).printStackTrace();
               return;
            }
         } else {
            com.spire.presentation.packages.spronr recoveredValue29;
            double recoveredValue30;
            double recoveredValue31;
            double recoveredValue32;
            com.spire.presentation.packages.spronr recoveredValue33;
            double recoveredValue34;
            double recoveredValue35;
            int recoveredValue36;
            double recoveredValue37;
            com.spire.presentation.packages.spronr recoveredValue38 = new com.spire.presentation.packages.spronr((switch (0) { default -> {
               recoveredValue29 = arg2[recoveredValue23];
               recoveredValue30 = ((com.spire.presentation.packages.spronr)(recoveredValue29)).spr_u2546__uFEFF__u2014_();
               recoveredValue31 = ((com.spire.presentation.packages.spronr)(arg1)).spr_u2546__uFEFF__u2014_();
               recoveredValue32 = (recoveredValue30 - recoveredValue31);
               recoveredValue33 = arg2[recoveredValue23];
               recoveredValue34 = ((com.spire.presentation.packages.spronr)(recoveredValue33)).spr_u3181_();
               recoveredValue35 = ((com.spire.presentation.packages.spronr)(arg1)).spr_u3181_();
               recoveredValue36 = recoveredValue23 + (1);
               recoveredValue37 = (recoveredValue34 - recoveredValue35);
               yield (double)(recoveredValue32);
            } }), (double)(recoveredValue37));
            com.spire.presentation.packages.sprwjr.spr_u2594__u253D_((com.spire.presentation.packages.sprmxv)(recoveredValue9), (com.spire.presentation.packages.spronr)(recoveredValue38));
            int recoveredValue39 = (int)(recoveredValue36);
            int recoveredValue40 = (int)(recoveredValue36);
            recoveredValue23 = recoveredValue39;
            recoveredValue24 = recoveredValue40;
            continue looprecoveredValue25;
         }
      }
   }

   public static sprrnr spr_u203C__u253E_/* $VF was: spr‼┾ */(sprenr sprenr, sprurr sprurr) {
      double a = sprurr.spr_u2327__u21AE_/* $VF was: spr⌧↮ */().spr_u215A__u2525_/* $VF was: spr⅚┥ */() - sprurr.spr_u3004__u253D_/* $VF was: spr〄┽ */() - sprurr.spr_u215E__u253D_/* $VF was: spr⅞┽ */();
      double ax = sprurr.spr_u258C__u253E_/* $VF was: spr▌┾ */() * 2.0;
      sprenr sprenrx;
      if (sprurr.spr_u224C__u253C_/* $VF was: spr≌┼ */() && sprurr.spr_u2500__u253C_/* $VF was: spr─┼ */()) {
         sprenrx = sprenr;
         sprenr.setShapeType(ShapeType.LEFT_RIGHT_ARROW);
      } else if (!sprurr.spr_u224C__u253C_/* $VF was: spr≌┼ */() && sprurr.spr_u2500__u253C_/* $VF was: spr─┼ */()) {
         sprenrx = sprenr;
         sprenr.setShapeType(ShapeType.RIGHT_ARROW);
      } else if (sprurr.spr_u224C__u253C_/* $VF was: spr≌┼ */() && !sprurr.spr_u2500__u253C_/* $VF was: spr─┼ */()) {
         sprenrx = sprenr;
         sprenr.setShapeType(ShapeType.LEFT_ARROW);
      } else {
         sprenrx = sprenr;
         sprenr.setShapeType(ShapeType.RECTANGLE);
         ax = sprurr.spr_u2540__u253D_/* $VF was: spr╀┽ */() * 2.0;
      }

      if (sprenrx.getShapeType() != ShapeType.RECTANGLE) {
         sprenr.getAdjustments().get(0).spr_u2525__u2153_/* $VF was: spr┥⅓ */((long)(sprurr.spr_u2540__u253D_/* $VF was: spr╀┽ */() / sprurr.spr_u258C__u253E_/* $VF was: spr▌┾ */() * 100000.0));
         sprenr.getAdjustments().get(1).spr_u2525__u2153_/* $VF was: spr┥⅓ */((long)(sprurr.spr_u2586__u253D_/* $VF was: spr▆┽ */() / Math.min(a, ax) * 100000.0));
      }

      return new sprrnr(spr_u252E__u253E_/* $VF was: spr┮┾ */(sprurr), a, ax);
   }

   public static sprrnr spr_u257E__u253E_/* $VF was: spr╾┾ */(sprenr sprenr, spryir spryir, sprurr sprurr) {
      spryir spryirx = spryir;
      sprurr sprurrx;
      if (!sprurr.spr_u224C__u253C_/* $VF was: spr≌┼ */() && sprurr.spr_u2500__u253C_/* $VF was: spr─┼ */()) {
         if (spryir.spr_u254B__u253D_/* $VF was: spr╋┽ */()) {
            spryirx = spr_u258A__u253E_/* $VF was: spr▊┾ */(sprenr, spryir, sprurr);
            sprurrx = sprurr;
         } else {
            spryirx = spr_u2328__u253E_/* $VF was: spr⌨┾ */(sprenr, spryir, sprurr);
            sprurrx = sprurr;
         }
      } else if (sprurr.spr_u224C__u253C_/* $VF was: spr≌┼ */() && !sprurr.spr_u2500__u253C_/* $VF was: spr─┼ */()) {
         if (spryir.spr_u254B__u253D_/* $VF was: spr╋┽ */()) {
            spryirx = spr_u2328__u253E_/* $VF was: spr⌨┾ */(sprenr, spryir, sprurr);
            sprurrx = sprurr;
         } else {
            spryirx = spr_u258A__u253E_/* $VF was: spr▊┾ */(sprenr, spryir, sprurr);
            sprurrx = sprurr;
         }
      } else {
         if (sprurr.spr_u224C__u253C_/* $VF was: spr≌┼ */() && sprurr.spr_u2500__u253C_/* $VF was: spr─┼ */()) {
            spryirx = spr_u25D1__u253D_/* $VF was: spr◑┽ */(sprenr, spryir, sprurr);
         }

         sprurrx = sprurr;
      }

      if (!sprurrx.spr_u224C__u253C_/* $VF was: spr≌┼ */() && !sprurr.spr_u2500__u253C_/* $VF was: spr─┼ */()) {
         sprenr.setShapeType(ShapeType.BLOCK_ARC);
         sprenr.getAdjustments().get(0).setValue((float)spryir.spr_u00A9__u250B_/* $VF was: spr©┋ */());
         sprenr.getAdjustments().get(1).setValue((float)spryir.spr_u2013__u253E_/* $VF was: spr–┾ */());
         sprenr.getAdjustments()
            .get(2)
            .spr_u2525__u2153_/* $VF was: spr┥⅓ */((long)(sprurr.spr_u2540__u253D_/* $VF was: spr╀┽ */() * 2.0 / spryir.spr_u2242__u232E_/* $VF was: spr≂⌮ */() * 50000.0));
         spryirx = spryir.spr_u25A8__u00A9_/* $VF was: spr▨© */(spryir.spr_u2242__u232E_/* $VF was: spr≂⌮ */() + sprurr.spr_u2540__u253D_/* $VF was: spr╀┽ */());
      }

      return new sprrnr(
         new spronr(spryirx.spr_u2447__u253E_/* $VF was: spr⑇┾ */(), spryirx.spr_u253B__u253E_/* $VF was: spr┻┾ */()),
         spryirx.spr_u232B__u253D_/* $VF was: spr⌫┽ */(),
         spryirx.spr_u232B__u253D_/* $VF was: spr⌫┽ */()
      );
   }

   private static /* synthetic */ spronr spr_u252E__u253E_(sprurr arrowParams) {
        sprrnr a = arrowParams.spr_u2327__u21AE_();
        sprgpr a2 = a.spr_u258E__u253E_();
        spronr a3 = new spronr(a.spr_u2247__u253E_() - a2.spr_u2595__u253E_() * arrowParams.spr_u3004__u253D_(), a.spr_u2521__u253D_() - a2.spr_u3180__u253D_() * arrowParams.spr_u3004__u253D_());
        spronr a4 = new spronr(a.spr_u233E__u253E_() + a2.spr_u2595__u253E_() * arrowParams.spr_u215E__u253D_(), a.spr_u2578__u253E_() + a2.spr_u3180__u253D_() * arrowParams.spr_u215E__u253D_());
        return new sprrnr(a3, a4).spr_u250F__u232E_();
    }

   private static /* synthetic */ spryir spr_u258A__u253E_(sprenr shape, spryir arc, sprurr arrow) {
        sprenr sprenr2 = shape;
        spryir spryir2 = arc;
        sprenr sprenr3 = shape;
        sprenr3.setShapeType(ShapeType.LEFT_CIRCULAR_ARROW);
        spryir spryir3 = arc;
        double a = spryir3.spr_u25CD__u253D_(arrow.spr_u2586__u253D_());
        double a2 = sprdqr.spr_u257E__u253D_((double)(spryir3.spr_u00A9__u250B_() + a));
        arc = spryir2.spr_u25A8__u00A9_(spryir2.spr_u2242__u232E_() + arrow.spr_u258C__u253E_());
        sprurr sprurr2 = arrow;
        double a3 = sprurr2.spr_u2540__u253D_() * 2.0 / arc.spr_u2242__u232E_();
        double a4 = sprurr2.spr_u258C__u253E_() / arc.spr_u2242__u232E_();
        sprenr3.getAdjustments().get(0).spr_u2525__u2153_((long)(a3 * 50000.0));
        sprenr2.getAdjustments().get(1).setValue((float)a);
        sprenr2.getAdjustments().get(2).setValue((float)a2);
        sprenr2.getAdjustments().get(3).setValue((float)arc.spr_u2013__u253E_());
        sprenr2.getAdjustments().get(4).spr_u2525__u2153_((long)(a4 * 50000.0));
        return arc;
    }

   private static /* synthetic */ spryir spr_u2328__u253E_(sprenr shape, spryir arc, sprurr arrow) {
        sprenr sprenr2 = shape;
        spryir spryir2 = arc;
        sprenr sprenr3 = shape;
        sprenr3.setShapeType(ShapeType.CIRCULAR_ARROW);
        spryir spryir3 = arc;
        double a = spryir3.spr_u25CD__u253D_(arrow.spr_u2586__u253D_());
        double a2 = sprdqr.spr_u257E__u253D_((double)(spryir3.spr_u2013__u253E_() - a));
        arc = spryir2.spr_u25A8__u00A9_(spryir2.spr_u2242__u232E_() + arrow.spr_u258C__u253E_());
        sprurr sprurr2 = arrow;
        double a3 = sprurr2.spr_u2540__u253D_() * 2.0 / arc.spr_u2242__u232E_();
        double a4 = sprurr2.spr_u258C__u253E_() / arc.spr_u2242__u232E_();
        sprenr3.getAdjustments().get(0).spr_u2525__u2153_((long)(a3 * 50000.0));
        sprenr2.getAdjustments().get(1).setValue((float)a);
        sprenr2.getAdjustments().get(2).setValue((float)a2);
        sprenr2.getAdjustments().get(3).setValue((float)arc.spr_u00A9__u250B_());
        sprenr2.getAdjustments().get(4).spr_u2525__u2153_((long)(a4 * 50000.0));
        return arc;
    }

   private static void spr_u252B__u253D_(com.spire.presentation.packages.sprmxv arg0, com.spire.presentation.packages.spronr arg1) {
      com.spire.presentation.packages.spruvv recoveredValue1 = new com.spire.presentation.packages.spruvv();
      com.spire.presentation.packages.spruvv recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = "moveTo";
      com.spire.presentation.packages.sprgex recoveredValue4 = ((com.spire.presentation.packages.spruvv)(recoveredValue2)).spr_u2440__u257D_();
      double recoveredValue5 = ((com.spire.presentation.packages.spronr)(arg1)).spr_u2546__uFEFF__u2014_();
      double recoveredValue6 = (recoveredValue5 * 12700.0D);
      long recoveredValue7 = (long)(recoveredValue6);
      java.lang.String recoveredValue8 = java.lang.Long.toString((long)(recoveredValue7));
      ((com.spire.presentation.packages.sprgex)(recoveredValue4)).spr_u2550__u2581_((java.lang.String)(recoveredValue8));
      com.spire.presentation.packages.sprgex recoveredValue9 = ((com.spire.presentation.packages.spruvv)(recoveredValue2)).spr_u2440__u257D_();
      double recoveredValue10 = ((com.spire.presentation.packages.spronr)(arg1)).spr_u3181_();
      double recoveredValue11 = (recoveredValue10 * 12700.0D);
      long recoveredValue12 = (long)(recoveredValue11);
      java.lang.String recoveredValue13 = java.lang.Long.toString((long)(recoveredValue12));
      ((com.spire.presentation.packages.sprgex)(recoveredValue9)).spr_u2507__u2582_((java.lang.String)(recoveredValue13));
      com.spire.presentation.packages.sprgvx recoveredValue14 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue3), (com.spire.presentation.packages.sprvzs)(recoveredValue2));
      ((com.spire.presentation.packages.sprmxv)(arg0)).spr_u2505__u257E_((com.spire.presentation.packages.sprgvx)(recoveredValue14));
      return;
   }

   private static void spr_u2594__u253D_(com.spire.presentation.packages.sprmxv arg0, com.spire.presentation.packages.spronr arg1) {
      com.spire.presentation.packages.sprxuv recoveredValue1 = new com.spire.presentation.packages.sprxuv();
      com.spire.presentation.packages.sprxuv recoveredValue2 = recoveredValue1;
      java.lang.String recoveredValue3 = "lnTo";
      com.spire.presentation.packages.sprgex recoveredValue4 = ((com.spire.presentation.packages.sprxuv)(recoveredValue2)).spr_u2440__u257D_();
      double recoveredValue5 = ((com.spire.presentation.packages.spronr)(arg1)).spr_u2546__uFEFF__u2014_();
      double recoveredValue6 = (recoveredValue5 * 12700.0D);
      long recoveredValue7 = (long)(recoveredValue6);
      java.lang.String recoveredValue8 = java.lang.Long.toString((long)(recoveredValue7));
      ((com.spire.presentation.packages.sprgex)(recoveredValue4)).spr_u2550__u2581_((java.lang.String)(recoveredValue8));
      com.spire.presentation.packages.sprgex recoveredValue9 = ((com.spire.presentation.packages.sprxuv)(recoveredValue2)).spr_u2440__u257D_();
      double recoveredValue10 = ((com.spire.presentation.packages.spronr)(arg1)).spr_u3181_();
      double recoveredValue11 = (recoveredValue10 * 12700.0D);
      long recoveredValue12 = (long)(recoveredValue11);
      java.lang.String recoveredValue13 = java.lang.Long.toString((long)(recoveredValue12));
      ((com.spire.presentation.packages.sprgex)(recoveredValue9)).spr_u2507__u2582_((java.lang.String)(recoveredValue13));
      com.spire.presentation.packages.sprgvx recoveredValue14 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue3), (com.spire.presentation.packages.sprvzs)(recoveredValue2));
      ((com.spire.presentation.packages.sprmxv)(arg0)).spr_u2505__u257E_((com.spire.presentation.packages.sprgvx)(recoveredValue14));
      return;
   }

   private static com.spire.presentation.packages.spryir spr_u25D1__u253D_(com.spire.presentation.packages.sprenr arg0, com.spire.presentation.packages.spryir arg1, com.spire.presentation.packages.sprurr arg2) {
      com.spire.presentation.ShapeType recoveredValue0 = com.spire.presentation.ShapeType.LEFT_RIGHT_CIRCULAR_ARROW;
      ((com.spire.presentation.packages.sprenr)(arg0)).setShapeType((com.spire.presentation.ShapeType)(recoveredValue0));
      double recoveredValue1 = ((com.spire.presentation.packages.sprurr)(arg2)).spr_u2586__u253D_();
      double recoveredValue2 = ((com.spire.presentation.packages.spryir)(arg1)).spr_u25CD__u253D_((double)(recoveredValue1));
      double recoveredValue3 = recoveredValue2;
      double recoveredValue4 = ((com.spire.presentation.packages.spryir)(arg1)).spr_u2013__u253E_();
      double recoveredValue5 = (recoveredValue4 - recoveredValue3);
      double recoveredValue6 = com.spire.presentation.packages.sprdqr.spr_u257E__u253D_((double)(recoveredValue5));
      double recoveredValue7 = recoveredValue6;
      double recoveredValue8 = ((com.spire.presentation.packages.spryir)(arg1)).spr_u00A9__u250B_();
      double recoveredValue9 = (recoveredValue8 + recoveredValue3);
      double recoveredValue10 = com.spire.presentation.packages.sprdqr.spr_u257E__u253D_((double)(recoveredValue9));
      double recoveredValue11 = recoveredValue10;
      double recoveredValue12 = ((com.spire.presentation.packages.spryir)(arg1)).spr_u2242__u232E_();
      double recoveredValue13 = ((com.spire.presentation.packages.sprurr)(arg2)).spr_u258C__u253E_();
      double recoveredValue14 = (recoveredValue12 + recoveredValue13);
      com.spire.presentation.packages.spryir recoveredValue15 = ((com.spire.presentation.packages.spryir)(arg1)).spr_u25A8__u00A9_((double)(recoveredValue14));
      com.spire.presentation.packages.spryir recoveredValue16 = recoveredValue15;
      double recoveredValue17 = ((com.spire.presentation.packages.sprurr)(arg2)).spr_u2540__u253D_();
      double recoveredValue18 = (recoveredValue17 * 2.0D);
      double recoveredValue19 = ((com.spire.presentation.packages.spryir)(recoveredValue16)).spr_u2242__u232E_();
      double recoveredValue20 = (recoveredValue18 / recoveredValue19);
      double recoveredValue21 = recoveredValue20;
      double recoveredValue22 = ((com.spire.presentation.packages.sprurr)(arg2)).spr_u258C__u253E_();
      double recoveredValue23 = ((com.spire.presentation.packages.spryir)(recoveredValue16)).spr_u2242__u232E_();
      double recoveredValue24 = (recoveredValue22 / recoveredValue23);
      double recoveredValue25 = recoveredValue24;
      com.spire.presentation.collections.ShapeAdjustCollection recoveredValue26 = ((com.spire.presentation.packages.sprenr)(arg0)).getAdjustments();
      com.spire.presentation.ShapeAdjust recoveredValue27 = ((com.spire.presentation.collections.ShapeAdjustCollection)(recoveredValue26)).get((int)(0));
      double recoveredValue28 = (recoveredValue21 * 50000.0D);
      long recoveredValue29 = (long)(recoveredValue28);
      ((com.spire.presentation.ShapeAdjust)(recoveredValue27)).spr_u2525__u2153_((long)(recoveredValue29));
      com.spire.presentation.collections.ShapeAdjustCollection recoveredValue30 = ((com.spire.presentation.packages.sprenr)(arg0)).getAdjustments();
      com.spire.presentation.ShapeAdjust recoveredValue31 = ((com.spire.presentation.collections.ShapeAdjustCollection)(recoveredValue30)).get((int)(1));
      float recoveredValue32 = (float)(recoveredValue3);
      ((com.spire.presentation.ShapeAdjust)(recoveredValue31)).setValue((float)(recoveredValue32));
      com.spire.presentation.collections.ShapeAdjustCollection recoveredValue33 = ((com.spire.presentation.packages.sprenr)(arg0)).getAdjustments();
      com.spire.presentation.ShapeAdjust recoveredValue34 = ((com.spire.presentation.collections.ShapeAdjustCollection)(recoveredValue33)).get((int)(2));
      float recoveredValue35 = (float)(recoveredValue7);
      ((com.spire.presentation.ShapeAdjust)(recoveredValue34)).setValue((float)(recoveredValue35));
      com.spire.presentation.collections.ShapeAdjustCollection recoveredValue36 = ((com.spire.presentation.packages.sprenr)(arg0)).getAdjustments();
      com.spire.presentation.ShapeAdjust recoveredValue37 = ((com.spire.presentation.collections.ShapeAdjustCollection)(recoveredValue36)).get((int)(3));
      float recoveredValue38 = (float)(recoveredValue11);
      ((com.spire.presentation.ShapeAdjust)(recoveredValue37)).setValue((float)(recoveredValue38));
      com.spire.presentation.collections.ShapeAdjustCollection recoveredValue39 = ((com.spire.presentation.packages.sprenr)(arg0)).getAdjustments();
      com.spire.presentation.ShapeAdjust recoveredValue40 = ((com.spire.presentation.collections.ShapeAdjustCollection)(recoveredValue39)).get((int)(4));
      double recoveredValue41 = (recoveredValue25 * 50000.0D);
      long recoveredValue42 = (long)(recoveredValue41);
      ((com.spire.presentation.ShapeAdjust)(recoveredValue40)).spr_u2525__u2153_((long)(recoveredValue42));
      return (com.spire.presentation.packages.spryir)(recoveredValue16);
   }

   private static void spr_u250C__u253E_(com.spire.presentation.ShapeNode arg0, com.spire.presentation.packages.sprctw arg1) throws com.spire.presentation.DocumentReadException {
      com.spire.presentation.packages.sprrgv recoveredValue1 = new com.spire.presentation.packages.sprrgv();
      java.lang.String recoveredValue2 = "custGeom";
      com.spire.presentation.packages.sprgvx recoveredValue3 = com.spire.presentation.packages.sprgvx.spr_u2501__u2585_((java.lang.String)(recoveredValue2), (com.spire.presentation.packages.sprvzs)(arg1));
      ((com.spire.presentation.packages.sprrgv)(recoveredValue1)).spr_u2026__u257D_((com.spire.presentation.packages.sprgvx)(recoveredValue3));
      com.spire.presentation.packages.sprpdja recoveredValue5 = new com.spire.presentation.packages.sprpdja();
      com.spire.presentation.packages.sprpdja recoveredValue6 = recoveredValue5;
      com.spire.presentation.packages.sprgmga recoveredValue34;
      com.spire.presentation.packages.sprkez recoveredValue35;
      com.spire.presentation.packages.sprgmga recoveredValue36;
      com.spire.presentation.packages.sprkez recoveredValue37;
      tryExitrecoveredValue7: {
tryExitrecoveredValue8: {
try {
         com.spire.presentation.packages.sprgmga recoveredValue11 = new com.spire.presentation.packages.sprgmga((com.spire.presentation.packages.spreen)(recoveredValue6), (com.spire.presentation.packages.sprszca)((com.spire.presentation.packages.sprszca.spr_u2517__u2536_())));
         com.spire.presentation.packages.sprgmga recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprkez recoveredValue30;
         tryExitrecoveredValue13: {
   try {
            java.lang.String recoveredValue14 = "a";
            java.lang.String recoveredValue15 = "custGeom";
            ((com.spire.presentation.packages.sprctw)(arg1)).spr_u25A9__u2556_((java.lang.String)(recoveredValue14), (com.spire.presentation.packages.sprnmga)(recoveredValue12), (java.lang.String)(recoveredValue15));
            ((com.spire.presentation.packages.sprgmga)(recoveredValue12)).spr_u222D__u00AE_();
            ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u25CF__u2501_((long)(0L));
            com.spire.presentation.packages.sprkez recoveredValue21 = new com.spire.presentation.packages.sprkez((com.spire.presentation.packages.sprqkz)((((com.spire.presentation.packages.sprrbca)((((com.spire.presentation.Presentation)((((com.spire.presentation.ActiveSlide)((((com.spire.presentation.ShapeNode)(arg0)).getSlide()))).getPresentation()))).spr_u2547__u2154_()))).spr_u2595__uFEFF__u2014_)));
            com.spire.presentation.packages.sprkez recoveredValue22 = recoveredValue21;
            ((com.spire.presentation.packages.sprkez)(recoveredValue22)).spr_u25D1__u251F_((com.spire.presentation.packages.spreen)(recoveredValue6));
            com.spire.presentation.packages.sprepr recoveredValue23 = ((com.spire.presentation.ShapeNode)(arg0)).spr_u257C__u2026_();
            com.spire.presentation.packages.sprhfr recoveredValue24 = ((com.spire.presentation.packages.sprkez)(recoveredValue22)).spr_u252F__u253B_();
            ((com.spire.presentation.packages.sprepr)(recoveredValue23)).spr_u2527__u2539_((com.spire.presentation.packages.sprhfr)(recoveredValue24));
            recoveredValue30 = (com.spire.presentation.packages.sprkez)(recoveredValue22);
            break tryExitrecoveredValue13;
         } catch (java.lang.Throwable recoveredValue26) {
            joinrecoveredValue27: {
      if (recoveredValue12 == null) {
               
               break joinrecoveredValue27;
            } else {
               ((com.spire.presentation.packages.sprgmga)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
               
               break joinrecoveredValue27;
            }
            }
            throw recoveredValue26;
         }
         }
         if (recoveredValue12 == null) {
            recoveredValue34 = (com.spire.presentation.packages.sprgmga)(recoveredValue12);
recoveredValue35 = (com.spire.presentation.packages.sprkez)(recoveredValue30);
            break tryExitrecoveredValue7;
         } else {
            ((com.spire.presentation.packages.sprgmga)(recoveredValue12)).spr_u222C__uFEFF__u2014_();
            recoveredValue36 = (com.spire.presentation.packages.sprgmga)(recoveredValue12);
recoveredValue37 = (com.spire.presentation.packages.sprkez)(recoveredValue30);
            break tryExitrecoveredValue8;
         }
      } catch (java.lang.Throwable recoveredValue33) {
         if (recoveredValue6 == null) {
            throw recoveredValue33;
         } else {
            ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u222C__uFEFF__u2014_();
            throw recoveredValue33;
         }
      }
      }
      if (!(recoveredValue6 == null)) {
         ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u222C__uFEFF__u2014_();
         return;
      }
      return;

      }
      if (!(recoveredValue6 == null)) {
         ((com.spire.presentation.packages.sprpdja)(recoveredValue6)).spr_u222C__uFEFF__u2014_();
         return;
      }
      return;

   }
}
