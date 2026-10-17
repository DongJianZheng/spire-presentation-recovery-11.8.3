package com.spire.presentation.packages;

import java.awt.Shape;
import java.awt.geom.Area;

public final class sprlmja {
   private sprhbja spr_u203C_;
   private byte[] spr_u201D_;
   private Shape spr_u2031_;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean spr_u251C__u233B__uFEFF__u2014_/* $VF was: spr├⌻﻿— */(sprtnca<Integer> sprtnca) {
      if (this.spr_u203C_ != null && sprtnca != null && (Integer)sprtnca.spr_u2031_ != 0) {
         sprrjja sprrjja = this.spr_u203C_.spr_u2583_/* $VF was: spr▃ */();
         switch (sproqja.spr_u2031_[sprrjja.ordinal()]) {
            case 1:

               sprtnca.spr_u2031_ = (Integer)this.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
               break;
            case 2:
               sprtnca.spr_u2031_ = (Integer)this.spr_u2593__u00AC_/* $VF was: spr▓¬ */();
               break;
            default:
               throw new sprrdia(new StringBuilder().insert(0, sprrzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("S,M,I5HbT'A+I,\u00066_2Cb")).append(sprrjja).toString());
         }

         return true;
      } else {
         return false;
      }
   }

   public void spr_u233A__u00AE_/* $VF was: spr⌺® */(byte[] abyte) {
      this.spr_u201D_ = abyte;
      sprdrja sprdrja;
      this.spr_u2031_ = (sprdrja = spr_u3004__u233B__uFEFF__u2014_/* $VF was: spr〄⌻﻿— */(this.spr_u201D_)).spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2026__u2046__uFEFF__u2014_/* $VF was: spr…⁆﻿— */(null);
      this.spr_u203C_ = new sprhbja(sprdrja);
   }

   public Shape spr_u258E__u233B__uFEFF__u2014_/* $VF was: spr▎⌻﻿— */() {
      return this.spr_u2031_;
   }

   public static void spr_u25D1__u233B__uFEFF__u2014_/* $VF was: spr◑⌻﻿— */(sprtnca<sprgeja[]> sprtnca, sprgeja sprgeja) {
      sprgeja[] asprgeja2 = new sprgeja[((sprgeja[])sprtnca.spr_u2031_).length + 1];
      boolean flag = true;
      sprgeja[] asprgeja = asprgeja2;

      int i;
      for (int j = i = 0; j < ((sprgeja[])sprtnca.spr_u2031_).length; j = i) {
         int k = i;
         sprgeja sprgejax = ((sprgeja[])sprtnca.spr_u2031_)[i];
         i++;
         asprgeja[k] = sprgejax;
      }

      if (((sprgeja[])sprtnca.spr_u2031_).length != 0) {
         sprgeja[] asprgeja1 = new sprgeja[0];
         boolean flag1 = true;
         sprtnca.spr_u2031_ = (sprgeja[])asprgeja1;
      }

      asprgeja[asprgeja.length - 1] = sprgeja;
      sprtnca.spr_u2031_ = (sprgeja[])asprgeja;
   }

   public byte[] spr_u2534__u00AE_/* $VF was: spr┴® */() {
      return this.spr_u201D_;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public byte[] spr_u201D__u233B__uFEFF__u2014_/* $VF was: spr”⌻﻿— */() {
      if (this.spr_u203C_ == null) {
         throw new sprkyja(
            sprhbga.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001a\u001e\u000f\u0012\u0007\u0015H\u0018\t\u0015\u0006\u0014\u001c[\n\u001eH\u0015\u001d\u0017\u0004")
         );
      }

      sprrjja sprrjja = this.spr_u203C_.spr_u2583_/* $VF was: spr▃ */();
      byte[] abyte4 = new byte[0];
      boolean flag2 = true;
      byte[] abyte = abyte4;
      int i = 0;
      byte b0 = 4;
      sprfrja sprfrja = com.spire.presentation.packages.sprfrja.spr_u222C__u2339__uFEFF__u2014_/* $VF was: spr∬⌹﻿— */(new sprvkja(1, 1));
      if (!this.spr_u203C_.spr_u2122__u232D__uFEFF__u2014_/* $VF was: spr™⌭﻿— */(sprfrja) && !this.spr_u203C_.spr_u233C__u232D__uFEFF__u2014_/* $VF was: spr⌼⌭﻿— */(sprfrja)) {
         switch (sproqja.spr_u2031_[sprrjja.ordinal()]) {
            case 1:

               sprgeja[] asprgeja = this.spr_u2541__u233B__uFEFF__u2014_/* $VF was: spr╁⌻﻿— */();
               byte[] abyte2 = new byte[12 + asprgeja.length * 16];
               boolean flag = true;
               abyte = abyte2;
               System.arraycopy(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */(abyte2.length - 4), 0, abyte, i, 4);
               i += b0;
               System.arraycopy(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */(sprrjja.ordinal()), 0, abyte, i, 4);
               i += b0;
               System.arraycopy(sprtzja.spr_u2521__u2447__uFEFF__u2014_/* $VF was: spr┡⑇﻿— */(asprgeja.length), 0, abyte, i, 4);
               i += b0;
               sprgeja[] asprgeja1 = asprgeja;
               int j1 = asprgeja.length;

               int l;
               for (int i2 = l = 0; i2 < j1; i2 = l) {
                  sprgeja sprgejax;
                  sprgeja sprgejax__local108_27 = sprgejax = asprgeja1[l];
                  System.arraycopy(sprtzja.spr_u2159__u2446__uFEFF__u2014_/* $VF was: spr⅙⑆﻿— */(sprgejax__local108_27.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()), 0, abyte, i, 4);
                  i += b0;
                  System.arraycopy(sprtzja.spr_u2159__u2446__uFEFF__u2014_/* $VF was: spr⅙⑆﻿— */(sprgejax__local108_27.spr_u3181_()), 0, abyte, i, 4);
                  i += b0;
                  System.arraycopy(sprtzja.spr_u2159__u2446__uFEFF__u2014_/* $VF was: spr⅙⑆﻿— */(sprgejax__local108_27.spr_u222B__u00AC_/* $VF was: spr∫¬ */()), 0, abyte, i, 4);
                  i += b0;
                  System.arraycopy(sprtzja.spr_u2159__u2446__uFEFF__u2014_/* $VF was: spr⅙⑆﻿— */(sprgejax__local108_27.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()), 0, abyte, i, 4);
                  l++;
                  i += b0;
               }
               break;
            case 2:
               sprtnca sprtnca = new sprtnca(null);
               int j = this.spr_u2501__u233B__uFEFF__u2014_/* $VF was: spr━⌻﻿— */(sprtnca);
               byte[] abyte1 = new byte[8 + ((byte[])sprtnca.spr_u2031_).length];
               byte b1 = 1;
               abyte = abyte1;
               System.arraycopy(sprtzja.spr_u2159__u2446__uFEFF__u2014_/* $VF was: spr⅙⑆﻿— */(j + 4), 0, abyte, i, 4);
               int i1;
               int k1 = i1 = i + b0;
               System.arraycopy(sprtzja.spr_u2159__u2446__uFEFF__u2014_/* $VF was: spr⅙⑆﻿— */(sprrjja.ordinal()), 0, abyte, i1, 4);
               i = k1 + b0;

               int k;
               for (int l1 = k = 0; l1 < ((byte[])sprtnca.spr_u2031_).length; l1 = k) {
                  int j2 = i + k;
                  b1 = ((byte[])sprtnca.spr_u2031_)[k];
                  k++;
                  abyte[j2] = b1;
               }
               break;
            case 3:
               byte[] abyte3 = new byte[0];
               boolean flag1 = true;
               return abyte3;
            default:
               throw new sprrdia(new StringBuilder().insert(0, sprrzz.spr_u2156__u201C_/* $VF was: spr⅖“ */("S,M,I5HbT'A+I,\u00066_2Cb")).append(sprrjja).toString());
         }
      }

      return abyte;
   }

   public sprlmja spr_u215C__u2530_/* $VF was: spr⅜┰ */() {
      return new sprlmja(this.spr_u203C_.spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */(), (Shape)((Area)this.spr_u258E__u233B__uFEFF__u2014_/* $VF was: spr▎⌻﻿— */()).clone());
   }

   public sprlmja(sprhbja sprhbja, Shape shape) {
      this.spr_u203C_ = sprhbja;
      this.spr_u2031_ = shape;
      this.spr_u201D_ = this.spr_u201D__u233B__uFEFF__u2014_/* $VF was: spr”⌻﻿— */();
   }

   public sprdrja spr_u2502__u233C__uFEFF__u2014_/* $VF was: spr│⌼﻿— */() {
      return spr_u3004__u233B__uFEFF__u2014_/* $VF was: spr〄⌻﻿— */(this.spr_u201D_);
   }

   private static sprdrja spr_u3004__u233B__uFEFF__u2014_(byte[] arg0) {
      if (arg0 != null && arg0.length != 0) {
         int var1;
         int var2 = ((var1 = sprtzja.spr_u2538__u2447__uFEFF__u2014_(arg0, 0)) - 4) / 4;
         int var3 = sprtzja.spr_u2538__u2447__uFEFF__u2014_(arg0, 4);
         sprsuja[] var10000 = new sprsuja[var2];
         byte var10002 = 1;
         sprsuja[] var4 = var10000;
         byte[] var7 = new byte[var2];
         var10002 = 1;
         byte[] var5 = var7;
         if (var2 > 0) {
            if (var3 != sprrjja.spr_u2031_.ordinal()) {
               throw new sprrdia();
            }

            int var6;
            for(int var8 = var6 = 0; var8 < var2; var8 = var6) {
               var4[var6] = new sprsuja(sprtzja.spr_u25A5__u2446__uFEFF__u2014_(arg0, 8 + var6 * 4), sprtzja.spr_u25A5__u2446__uFEFF__u2014_(arg0, 8 + var6 * 4 + 4));
               int var10003 = 4 + var1;
               int var10001 = var6;
               var10002 = arg0[var10003 + var6 / 2];
               ++var6;
               var5[var10001] = var10002;
            }
         }

         return new sprdrja(var4, var5);
      } else {
         return new sprdrja();
      }
   }

   private int spr_u2593__u00AC_() {
      return this.spr_u203C_.spr_u2523__u232E__uFEFF__u2014_();
   }

   private com.spire.presentation.packages.sprgeja[] spr_u2541__u233B__uFEFF__u2014_() {
      com.spire.presentation.packages.sprrdia recoveredValue1 = new com.spire.presentation.packages.sprrdia();
      throw recoveredValue1;
   }

   private int spr_u2501__u233B__uFEFF__u2014_(com.spire.presentation.packages.sprtnca<byte[]> arg0) {
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      com.spire.presentation.packages.sprhbja recoveredValue3 = ((com.spire.presentation.packages.sprlmja)(this)).spr_u203C_;
      java.awt.geom.PathIterator recoveredValue4 = ((com.spire.presentation.packages.sprhbja)(recoveredValue3)).getPathIterator((java.awt.geom.AffineTransform)(null));
      java.awt.geom.PathIterator recoveredValue5 = recoveredValue4;
      float[] recoveredValue6 = new float[6];
      float[] recoveredValue7 = recoveredValue6;
      java.util.ArrayList recoveredValue9 = new java.util.ArrayList();
      java.util.ArrayList recoveredValue10 = recoveredValue9;
      java.awt.geom.PathIterator recoveredValue11 = (java.awt.geom.PathIterator)(recoveredValue5);
      looprecoveredValue12: while (true) {
         boolean recoveredValue13 = ((java.awt.geom.PathIterator)(recoveredValue11)).isDone();
         if ((recoveredValue13 ? 1 : 0) != 0) {
            int recoveredValue14 = ((java.util.List)(recoveredValue2)).size();
            int recoveredValue15 = (recoveredValue14 * 4);
            int recoveredValue16 = (recoveredValue15 * 2);
            int recoveredValue17 = ((java.util.List)(recoveredValue10)).size();
            int recoveredValue18 = (recoveredValue16 + recoveredValue17);
            byte[] recoveredValue19 = new byte[recoveredValue18];
            byte[] recoveredValue20 = recoveredValue19;
            int recoveredValue21 = 0;
            java.util.Iterator recoveredValue22 = ((java.util.List)(recoveredValue2)).iterator();
            java.util.Iterator recoveredValue23 = recoveredValue22;
            int recoveredValue24 = (int)(recoveredValue21);
            java.util.Iterator recoveredValue25 = (java.util.Iterator)(recoveredValue22);
            looprecoveredValue26: while (true) {
               boolean recoveredValue27 = ((java.util.Iterator)(recoveredValue25)).hasNext();
               if ((recoveredValue27 ? 1 : 0) == 0) {
                  int recoveredValue28 = 0;
                  int recoveredValue29 = (int)(recoveredValue28);
                  int recoveredValue30 = (int)(0);
                  looprecoveredValue31: while (true) {
                     int recoveredValue32 = ((java.util.List)(recoveredValue10)).size();
                     if (recoveredValue30 >= recoveredValue32) {
                        ((com.spire.presentation.packages.sprtnca)(arg0)).spr_u2031_ = recoveredValue20;
                        int recoveredValue33 = ((java.util.List)(recoveredValue2)).size();
                        int recoveredValue34 = (recoveredValue33 * 4);
                        int recoveredValue35 = (recoveredValue34 * 2);
                        return (int)(recoveredValue35);
                     } else {
                        int recoveredValue36 = recoveredValue20.length;
                        int recoveredValue37 = ((java.util.List)(recoveredValue10)).size();
                        int recoveredValue38 = (recoveredValue36 - recoveredValue37);
                        int recoveredValue39 = (recoveredValue38 + recoveredValue29);
                        java.lang.Object recoveredValue40 = ((java.util.List)(recoveredValue10)).get((int)(recoveredValue29));
                        java.lang.Integer recoveredValue41 = (java.lang.Integer)((java.lang.Object)(recoveredValue40));
                        byte recoveredValue42 = ((java.lang.Integer)(recoveredValue41)).byteValue();
                        int recoveredValue43 = recoveredValue29 + (1);
                        recoveredValue20[recoveredValue39] = recoveredValue42;
                        int recoveredValue44 = (int)(recoveredValue43);
                        int recoveredValue45 = (int)(recoveredValue43);
                        recoveredValue29 = recoveredValue44;
                        recoveredValue30 = recoveredValue45;
                        continue looprecoveredValue31;
                     }
                  }
               } else {
                  java.lang.Object recoveredValue46 = ((java.util.Iterator)(recoveredValue23)).next();
                  com.spire.presentation.packages.sprsuja recoveredValue47 = (com.spire.presentation.packages.sprsuja)((java.lang.Object)(recoveredValue46));
                  com.spire.presentation.packages.sprsuja recoveredValue48 = recoveredValue47;
                  float recoveredValue49 = ((com.spire.presentation.packages.sprsuja)(recoveredValue48)).spr_u2546__uFEFF__u2014_();
                  byte[] recoveredValue50 = com.spire.presentation.packages.sprtzja.spr_u2159__u2446__uFEFF__u2014_((float)(recoveredValue49));
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue50), (int)(0), (java.lang.Object)(recoveredValue20), (int)(recoveredValue24), (int)(4));
                  float recoveredValue51 = ((com.spire.presentation.packages.sprsuja)(recoveredValue48)).spr_u3181_();
                  byte[] recoveredValue52 = com.spire.presentation.packages.sprtzja.spr_u2159__u2446__uFEFF__u2014_((float)(recoveredValue51));
                  int recoveredValue53 = recoveredValue24 + (8);
                  int recoveredValue54 = (recoveredValue24 + 4);
                  java.lang.System.arraycopy((java.lang.Object)(recoveredValue52), (int)(0), (java.lang.Object)(recoveredValue20), (int)(recoveredValue54), (int)(4));
                  int recoveredValue55 = (int)(recoveredValue53);
                  java.util.Iterator recoveredValue56 = (java.util.Iterator)(recoveredValue23);
                  recoveredValue24 = recoveredValue55;
                  recoveredValue25 = recoveredValue56;
                  continue looprecoveredValue26;
               }
            }
         } else {
            int recoveredValue57 = ((java.awt.geom.PathIterator)(recoveredValue5)).currentSegment((float[])(recoveredValue7));
            switch (recoveredValue57) {
               case 0: case 1: {
               java.util.ArrayList recoveredValue58 = (java.util.ArrayList)(recoveredValue2);
               looprecoveredValue59: while (true) {
                  if (0 != 0) {
                     java.util.ArrayList recoveredValue60 = (java.util.ArrayList)(recoveredValue58);
                     recoveredValue58 = recoveredValue60;
                     continue looprecoveredValue59;
                  } else {
                     com.spire.presentation.packages.sprsuja recoveredValue64 = new com.spire.presentation.packages.sprsuja((float)((recoveredValue7[0])), (float)((recoveredValue7[1])));
                     boolean recoveredValue65 = ((java.util.List)(recoveredValue58)).add((java.lang.Object)(recoveredValue64));
                     java.lang.Integer recoveredValue66 = java.lang.Integer.valueOf((int)(0));
                     boolean recoveredValue67 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue66));
                     ((java.awt.geom.PathIterator)(recoveredValue5)).next();
                     java.awt.geom.PathIterator recoveredValue68 = (java.awt.geom.PathIterator)(recoveredValue5);
                     recoveredValue11 = recoveredValue68;
                     continue looprecoveredValue12;
                  }
               }
               }
               case 2: {
               com.spire.presentation.packages.sprsuja recoveredValue72 = new com.spire.presentation.packages.sprsuja((float)((recoveredValue7[0])), (float)((recoveredValue7[1])));
               boolean recoveredValue73 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue72));
               com.spire.presentation.packages.sprsuja recoveredValue77 = new com.spire.presentation.packages.sprsuja((float)((recoveredValue7[2])), (float)((recoveredValue7[3])));
               boolean recoveredValue78 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue77));
               java.lang.Integer recoveredValue79 = java.lang.Integer.valueOf((int)(2));
               boolean recoveredValue80 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue79));
               java.lang.Integer recoveredValue81 = java.lang.Integer.valueOf((int)(2));
               boolean recoveredValue82 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue81));
               ((java.awt.geom.PathIterator)(recoveredValue5)).next();
               java.awt.geom.PathIterator recoveredValue83 = (java.awt.geom.PathIterator)(recoveredValue5);
               recoveredValue11 = recoveredValue83;
               continue looprecoveredValue12;
               }
               case 3: {
               com.spire.presentation.packages.sprsuja recoveredValue87 = new com.spire.presentation.packages.sprsuja((float)((recoveredValue7[0])), (float)((recoveredValue7[1])));
               boolean recoveredValue88 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue87));
               com.spire.presentation.packages.sprsuja recoveredValue92 = new com.spire.presentation.packages.sprsuja((float)((recoveredValue7[2])), (float)((recoveredValue7[3])));
               boolean recoveredValue93 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue92));
               com.spire.presentation.packages.sprsuja recoveredValue97 = new com.spire.presentation.packages.sprsuja((float)((recoveredValue7[4])), (float)((recoveredValue7[5])));
               boolean recoveredValue98 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue97));
               java.lang.Integer recoveredValue99 = java.lang.Integer.valueOf((int)(3));
               boolean recoveredValue100 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue99));
               java.lang.Integer recoveredValue101 = java.lang.Integer.valueOf((int)(3));
               boolean recoveredValue102 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue101));
               java.lang.Integer recoveredValue103 = java.lang.Integer.valueOf((int)(3));
               boolean recoveredValue104 = ((java.util.List)(recoveredValue10)).add((java.lang.Object)(recoveredValue103));
               ((java.awt.geom.PathIterator)(recoveredValue5)).next();
               java.awt.geom.PathIterator recoveredValue105 = (java.awt.geom.PathIterator)(recoveredValue5);
               recoveredValue11 = recoveredValue105;
               continue looprecoveredValue12;
               }
               case 4: default: {
               ((java.awt.geom.PathIterator)(recoveredValue5)).next();
               java.awt.geom.PathIterator recoveredValue106 = (java.awt.geom.PathIterator)(recoveredValue5);
               recoveredValue11 = recoveredValue106;
               continue looprecoveredValue12;
               }
            }
         }
      }
   }
}
