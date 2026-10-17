package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.IndexColorModel;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import javax.imageio.ImageReadParam;
import javax.imageio.ImageReader;
import javax.imageio.ImageTypeSpecifier;
import javax.imageio.metadata.IIOMetadata;
import javax.imageio.spi.ImageReaderSpi;
import javax.imageio.stream.ImageInputStream;

public class sprpjea extends ImageReader {
   private sprvrx<sprmefa> spr_u00B6_;
   private spreen spr_u201C_ = null;
   private boolean spr_u2018_ = false;
   private Map<Integer, Integer> spr_u2020_;
   private sprrbfa spr_u2026_;
   private boolean spr_u203C_;
   private int spr_u201D_;
   private sprjgfa spr_u2031_ = null;

   @Override
   public IIOMetadata getStreamMetadata() throws IOException {
      return null;
   }

   @Override
   public IIOMetadata getImageMetadata(int i) throws IOException {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      sprmefa sprmefa = this.spr_u00B6_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
      return new sprrfea(this.spr_u2020_.get(i), sprmefa, this.spr_u2026_, this.spr_u2031_);
   }

   @Override
   public BufferedImage read(int i, ImageReadParam imagereadparam) throws IOException {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      if (imagereadparam == null) {
         imagereadparam = this.getDefaultReadParam();
      }

      if (i >= this.spr_u00B6_.size()) {
         return null;
      }

      sprmefa sprmefax;
      sprmefa sprmefax__local54_15 = sprmefax = this.spr_u00B6_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i);
      int[] aint = sprmefax__local54_15.spr_u2476__u00A7__uFEFF__u2014_/* $VF was: spr⑶§﻿— */(sprmefax__local54_15.spr_u2122__u2013_/* $VF was: spr™– */());
      BufferedImage bufferedimage = null;
      if (this.spr_u203C_) {
         bufferedimage = sprdvfa.spr_u2594__u201D__uFEFF__u2014_/* $VF was: spr▔”﻿— */(this.spr_u2026_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2026_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */(), 2498570);
         sprmefax__local54_15 = sprmefax__local54_15;
      } else {
         IndexColorModel indexcolormodel = this.spr_u21AE__u251C_/* $VF was: spr↮├ */(i);
         bufferedimage = new BufferedImage(
            indexcolormodel,
            indexcolormodel.createCompatibleWritableRaster(this.spr_u2026_.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2026_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()),
            false,
            null
         );
         sprmefax__local54_15 = sprmefax__local54_15;
      }

      int l1 = sprmefax__local54_15.spr_u250E__u250A_/* $VF was: spr┎┊ */();
      int j = sprmefax__local54_15.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() + l1;
      int k = sprmefax__local54_15.spr_u2580__u2509_/* $VF was: spr▀┉ */();
      int l = sprmefax__local54_15.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + k;

      int i1;
      int j1;
      for (int i2 = i1 = l1; i2 < j; i2 = ++i1) {
         for (int j2 = j1 = k; j2 < l; j2 = j1) {
            int k1 = j1 - k + (i1 - l1) * sprmefax__local54_15.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
            bufferedimage.setRGB(j1++, i1, aint[k1]);
         }
      }

      return bufferedimage;
   }

   @Override
   public int getHeight(int i) throws IOException {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      return this.spr_u00B6_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
   }

   public sprpjea(ImageReaderSpi imagereaderspi) {
      super(imagereaderspi);
      this.spr_u00B6_ = new sprvrx<>();
      this.spr_u201D_ = 0;
      this.spr_u203C_ = false;
      this.spr_u2020_ = new HashMap<>();
   }

   @Override
   public int getNumImages(boolean i) throws IOException {
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      return this.spr_u201D_;
   }

   @Override
   public int getWidth(int i) throws IOException {
      this.spr_u2515__u2521_/* $VF was: spr┕┡ */(i);
      this.spr_u2523__u2013_/* $VF was: spr┣– */();
      return this.spr_u00B6_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i).spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   @Override
   public void setInput(Object object) {
      sprpjea sprpjea;
      if (object instanceof spreen) {
         this.spr_u201C_ = (spreen)object;
         sprpjea = this;
      } else {
         label25: {
            label24:
            if (object instanceof ImageInputStream) {
               try {
                  this.spr_u201C_ = sprpdga.spr_u2578__u2020__uFEFF__u2014_/* $VF was: spr╸†﻿— */((ImageInputStream)object);
               } catch (IOException ioexception) {
                  this.spr_u201C_ = null;
                  break label24;
               }

               sprpjea = this;
               break label25;
            }

            sprpjea = this;
         }
      }

      if (sprpjea.spr_u201C_ == null) {
         throw new IllegalArgumentException(sprdkg.spr_u2156__u201C_/* $VF was: spr⅖“ */("'1\r0\u001c-\u000b<\u001a\u007f\u00071\u001e*\u001a\u007f\u001a&\u001e:O"));
      }
   }

   @Override
   public java.util.Iterator<javax.imageio.ImageTypeSpecifier> getImageTypes(int arg0) throws java.io.IOException {
      this.spr_u2515__u2521_((int)(arg0));
      java.util.ArrayList recoveredValue1 = new java.util.ArrayList((int)(1));
      java.util.ArrayList recoveredValue2 = recoveredValue1;
      boolean recoveredValue3 = this.spr_u203C_;
      if ((recoveredValue3 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprieea recoveredValue4 = this.spr_u2583__u00AC__uFEFF__u2014_((int)(arg0));
         com.spire.presentation.packages.sprieea recoveredValue5 = recoveredValue4;
         java.lang.Object recoveredValue6 = null;
         int recoveredValue7 = com.spire.presentation.packages.sprieea.spr_u2242__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue5));
         if (recoveredValue7 < 0) {
            byte[] recoveredValue8 = com.spire.presentation.packages.sprieea.spr_u222C__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue5));
            byte[] recoveredValue9 = com.spire.presentation.packages.sprieea.spr_u2532__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue5));
            byte[] recoveredValue10 = com.spire.presentation.packages.sprieea.spr_u2538__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue5));
            int recoveredValue11 = com.spire.presentation.packages.sprieea.spr_uFEFF__u2014__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue5));
            javax.imageio.ImageTypeSpecifier recoveredValue12 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue8), (byte[])(recoveredValue9), (byte[])(recoveredValue10), (byte[])((byte[])(recoveredValue6)), (int)(recoveredValue11), (int)(0));
            boolean recoveredValue13 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue12));
            java.util.Iterator recoveredValue14 = ((java.util.List)(recoveredValue2)).iterator();
            return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue14));
         } else {
            int recoveredValue15 = com.spire.presentation.packages.sprieea.spr_u251D__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue5));
            byte[] recoveredValue16 = new byte[recoveredValue15];
            byte[] recoveredValue17 = recoveredValue16;
            java.util.Arrays.fill((byte[])(recoveredValue17), (byte)((byte)(-1)));
            int recoveredValue18 = com.spire.presentation.packages.sprieea.spr_u2242__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue5));
            recoveredValue17[recoveredValue18] = (byte)(0);
            byte[] recoveredValue19 = com.spire.presentation.packages.sprieea.spr_u222C__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue5));
            byte[] recoveredValue20 = com.spire.presentation.packages.sprieea.spr_u2532__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue5));
            byte[] recoveredValue21 = com.spire.presentation.packages.sprieea.spr_u2538__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue5));
            int recoveredValue22 = com.spire.presentation.packages.sprieea.spr_uFEFF__u2014__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue5));
            javax.imageio.ImageTypeSpecifier recoveredValue23 = javax.imageio.ImageTypeSpecifier.createIndexed((byte[])(recoveredValue19), (byte[])(recoveredValue20), (byte[])(recoveredValue21), (byte[])(recoveredValue17), (int)(recoveredValue22), (int)(0));
            boolean recoveredValue24 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue23));
            java.util.Iterator recoveredValue25 = ((java.util.List)(recoveredValue2)).iterator();
            return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue25));
         }
      } else {
         javax.imageio.ImageTypeSpecifier recoveredValue26 = javax.imageio.ImageTypeSpecifier.createFromBufferedImageType((int)(6));
         boolean recoveredValue27 = ((java.util.List)(recoveredValue2)).add((java.lang.Object)(recoveredValue26));
         java.util.Iterator recoveredValue28 = ((java.util.List)(recoveredValue2)).iterator();
         return (java.util.Iterator<javax.imageio.ImageTypeSpecifier>)((java.util.Iterator)(recoveredValue28));
      }
   }

   
       private void spr_u2523__u2013_() throws java.io.IOException {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2018_;
      if ((recoveredValue0 ? 1 : 0) != 0) {
         return;
      } else {
         com.spire.presentation.packages.spreen recoveredValue1 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u201C_;
         if (!(recoveredValue1 != null)) {
            java.lang.IllegalArgumentException recoveredValue5 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprklg.spr_u2156__u201C_((java.lang.String)(("U|LgH2SpVw_f\u001ce]a\u001c|Sf\u001caYf"))))));
            throw recoveredValue5;
         }
         com.spire.presentation.packages.sprvsea recoveredValue8 = new com.spire.presentation.packages.sprvsea((com.spire.presentation.packages.spreen)((((com.spire.presentation.packages.sprpjea)(this)).spr_u201C_)));
         com.spire.presentation.packages.sprvsea recoveredValue9 = recoveredValue8;
         com.spire.presentation.packages.spryjea recoveredValue11 = new com.spire.presentation.packages.spryjea();
         com.spire.presentation.packages.spryjea recoveredValue12 = recoveredValue11;
         com.spire.presentation.packages.sprmsea recoveredValue13 = ((com.spire.presentation.packages.spryjea)(recoveredValue12)).spr_u250C__u2019_((com.spire.presentation.packages.sprvsea)(recoveredValue9), (com.spire.presentation.packages.sprofea)(null));
         com.spire.presentation.packages.sprjgfa recoveredValue14 = (com.spire.presentation.packages.sprjgfa)((java.lang.Object)(recoveredValue13));
         ((com.spire.presentation.packages.sprpjea)(this)).spr_u2031_ = recoveredValue14;
         com.spire.presentation.packages.sprjgfa recoveredValue15 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2031_;
         com.spire.presentation.packages.sprrbfa recoveredValue16 = ((com.spire.presentation.packages.sprjgfa)(recoveredValue15)).spr_u2530__u2122_();
         ((com.spire.presentation.packages.sprpjea)(this)).spr_u2026_ = recoveredValue16;
         com.spire.presentation.packages.sprjgfa recoveredValue17 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2031_;
         com.spire.presentation.packages.sprnna[] recoveredValue18 = ((com.spire.presentation.packages.sprjgfa)(recoveredValue17)).spr_u2476__u2516_();
         com.spire.presentation.packages.sprnna[] recoveredValue19 = recoveredValue18;
         boolean recoveredValue20 = this.spr_u2042__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprnna[])(recoveredValue18));
         if ((recoveredValue20 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprjgfa recoveredValue21 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2031_;
            com.spire.presentation.packages.sprnna[] recoveredValue22 = ((com.spire.presentation.packages.sprjgfa)(recoveredValue21)).spr_u2476__u2516_();
            com.spire.presentation.packages.sprnna[] recoveredValue23 = recoveredValue22;
            com.spire.presentation.packages.sprnna[] recoveredValue24 = recoveredValue22;
            int recoveredValue25 = recoveredValue24.length;
            int recoveredValue26 = recoveredValue25;
            int recoveredValue27 = 0;
            int recoveredValue28 = (int)(recoveredValue27);
            int recoveredValue29 = (int)(0);
            looprecoveredValue30: while (true) {
               if (recoveredValue29 >= recoveredValue26) {
                  java.util.Map recoveredValue31 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                  boolean recoveredValue32 = ((java.util.Map)(recoveredValue31)).isEmpty();
                  if ((recoveredValue32 ? 1 : 0) != 0) {
                     ((com.spire.presentation.packages.sprpjea)(this)).spr_u2018_ = ((1 & 1) != 0);
                     return;
                  } else {
                     com.spire.presentation.packages.sprvrx recoveredValue33 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u00B6_;
                     int recoveredValue34 = ((com.spire.presentation.packages.sprvrx)(recoveredValue33)).size();
                     if (recoveredValue34 <= 1) {
                        ((com.spire.presentation.packages.sprpjea)(this)).spr_u2018_ = ((1 & 1) != 0);
                        return;
                     } else {
                        ((com.spire.presentation.packages.sprpjea)(this)).spr_u203C_ = ((1 & 1) != 0);
                        ((com.spire.presentation.packages.sprpjea)(this)).spr_u2018_ = ((1 & 1) != 0);
                        return;
                     }
                  }
               } else {
                  com.spire.presentation.packages.sprnna recoveredValue35 = recoveredValue24[recoveredValue28];
                  com.spire.presentation.packages.sprnna recoveredValue36 = recoveredValue35;
                  boolean recoveredValue37 = ((java.lang.Object)(recoveredValue35) instanceof com.spire.presentation.packages.sprmefa);
                  if ((recoveredValue37 ? 1 : 0) == 0) {
                     boolean recoveredValue38 = ((java.lang.Object)(recoveredValue36) instanceof com.spire.presentation.packages.sprwifa);
                     if ((recoveredValue38 ? 1 : 0) == 0) {
                        int recoveredValue39 = recoveredValue28 + (1);
                        int recoveredValue40 = (int)(recoveredValue39);
                        int recoveredValue41 = (int)(recoveredValue39);
                        recoveredValue28 = recoveredValue40;
                        recoveredValue29 = recoveredValue41;
                        continue looprecoveredValue30;
                     } else {
                        com.spire.presentation.packages.sprwifa recoveredValue42 = (com.spire.presentation.packages.sprwifa)((java.lang.Object)(recoveredValue36));
                        boolean recoveredValue43 = ((com.spire.presentation.packages.sprwifa)(recoveredValue42)).spr_u2524__u2122__uFEFF__u2014_();
                        if ((recoveredValue43 ? 1 : 0) == 0) {
                           int recoveredValue44 = recoveredValue28 + (1);
                           int recoveredValue45 = (int)(recoveredValue44);
                           int recoveredValue46 = (int)(recoveredValue44);
                           recoveredValue28 = recoveredValue45;
                           recoveredValue29 = recoveredValue46;
                           continue looprecoveredValue30;
                        } else {
                           java.util.Map recoveredValue47 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                           int recoveredValue48 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u201D_;
                           java.lang.Integer recoveredValue49 = java.lang.Integer.valueOf((int)(recoveredValue48));
                           com.spire.presentation.packages.sprwifa recoveredValue50 = (com.spire.presentation.packages.sprwifa)((java.lang.Object)(recoveredValue36));
                           byte recoveredValue51 = ((com.spire.presentation.packages.sprwifa)(recoveredValue50)).spr_u06E9__u00A9__uFEFF__u2014_();
                           int recoveredValue52 = (recoveredValue51 & 255);
                           java.lang.Integer recoveredValue53 = java.lang.Integer.valueOf((int)(recoveredValue52));
                           java.lang.Object recoveredValue54 = ((java.util.Map)(recoveredValue47)).put((java.lang.Object)(recoveredValue49), (java.lang.Object)(recoveredValue53));
                           int recoveredValue55 = recoveredValue28 + (1);
                           int recoveredValue56 = (int)(recoveredValue55);
                           int recoveredValue57 = (int)(recoveredValue55);
                           recoveredValue28 = recoveredValue56;
                           recoveredValue29 = recoveredValue57;
                           continue looprecoveredValue30;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprvrx recoveredValue58 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u00B6_;
                     com.spire.presentation.packages.sprmefa recoveredValue59 = (com.spire.presentation.packages.sprmefa)((java.lang.Object)(recoveredValue36));
                     ((com.spire.presentation.packages.sprvrx)(recoveredValue58)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue59));
                     int recoveredValue60 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u201D_;
                     int recoveredValue61 = (recoveredValue60 + 1);
                     ((com.spire.presentation.packages.sprpjea)(this)).spr_u201D_ = recoveredValue61;
                     int recoveredValue62 = recoveredValue28 + (1);
                     int recoveredValue63 = (int)(recoveredValue62);
                     int recoveredValue64 = (int)(recoveredValue62);
                     recoveredValue28 = recoveredValue63;
                     recoveredValue29 = recoveredValue64;
                     continue looprecoveredValue30;
                  }
               }
            }
         } else {
            int recoveredValue65 = recoveredValue19.length;
            if (recoveredValue65 <= 1) {
               com.spire.presentation.packages.sprjgfa recoveredValue66 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2031_;
               com.spire.presentation.packages.sprnna[] recoveredValue67 = ((com.spire.presentation.packages.sprjgfa)(recoveredValue66)).spr_u2476__u2516_();
               com.spire.presentation.packages.sprnna[] recoveredValue68 = recoveredValue67;
               com.spire.presentation.packages.sprnna[] recoveredValue69 = recoveredValue67;
               int recoveredValue70 = recoveredValue69.length;
               int recoveredValue71 = recoveredValue70;
               int recoveredValue72 = 0;
               int recoveredValue73 = (int)(recoveredValue72);
               int recoveredValue74 = (int)(0);
               looprecoveredValue75: while (true) {
                  if (recoveredValue74 >= recoveredValue71) {
                     java.util.Map recoveredValue76 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                     boolean recoveredValue77 = ((java.util.Map)(recoveredValue76)).isEmpty();
                     if ((recoveredValue77 ? 1 : 0) != 0) {
                        ((com.spire.presentation.packages.sprpjea)(this)).spr_u2018_ = ((1 & 1) != 0);
                        return;
                     } else {
                        com.spire.presentation.packages.sprvrx recoveredValue78 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u00B6_;
                        int recoveredValue79 = ((com.spire.presentation.packages.sprvrx)(recoveredValue78)).size();
                        if (recoveredValue79 <= 1) {
                           ((com.spire.presentation.packages.sprpjea)(this)).spr_u2018_ = ((1 & 1) != 0);
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprpjea)(this)).spr_u203C_ = ((1 & 1) != 0);
                           ((com.spire.presentation.packages.sprpjea)(this)).spr_u2018_ = ((1 & 1) != 0);
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprnna recoveredValue80 = recoveredValue69[recoveredValue73];
                     com.spire.presentation.packages.sprnna recoveredValue81 = recoveredValue80;
                     boolean recoveredValue82 = ((java.lang.Object)(recoveredValue80) instanceof com.spire.presentation.packages.sprmefa);
                     if ((recoveredValue82 ? 1 : 0) == 0) {
                        boolean recoveredValue83 = ((java.lang.Object)(recoveredValue81) instanceof com.spire.presentation.packages.sprwifa);
                        if ((recoveredValue83 ? 1 : 0) == 0) {
                           int recoveredValue84 = recoveredValue73 + (1);
                           int recoveredValue85 = (int)(recoveredValue84);
                           int recoveredValue86 = (int)(recoveredValue84);
                           recoveredValue73 = recoveredValue85;
                           recoveredValue74 = recoveredValue86;
                           continue looprecoveredValue75;
                        } else {
                           com.spire.presentation.packages.sprwifa recoveredValue87 = (com.spire.presentation.packages.sprwifa)((java.lang.Object)(recoveredValue81));
                           boolean recoveredValue88 = ((com.spire.presentation.packages.sprwifa)(recoveredValue87)).spr_u2524__u2122__uFEFF__u2014_();
                           if ((recoveredValue88 ? 1 : 0) == 0) {
                              int recoveredValue89 = recoveredValue73 + (1);
                              int recoveredValue90 = (int)(recoveredValue89);
                              int recoveredValue91 = (int)(recoveredValue89);
                              recoveredValue73 = recoveredValue90;
                              recoveredValue74 = recoveredValue91;
                              continue looprecoveredValue75;
                           } else {
                              java.util.Map recoveredValue92 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                              int recoveredValue93 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u201D_;
                              java.lang.Integer recoveredValue94 = java.lang.Integer.valueOf((int)(recoveredValue93));
                              com.spire.presentation.packages.sprwifa recoveredValue95 = (com.spire.presentation.packages.sprwifa)((java.lang.Object)(recoveredValue81));
                              byte recoveredValue96 = ((com.spire.presentation.packages.sprwifa)(recoveredValue95)).spr_u06E9__u00A9__uFEFF__u2014_();
                              int recoveredValue97 = (recoveredValue96 & 255);
                              java.lang.Integer recoveredValue98 = java.lang.Integer.valueOf((int)(recoveredValue97));
                              java.lang.Object recoveredValue99 = ((java.util.Map)(recoveredValue92)).put((java.lang.Object)(recoveredValue94), (java.lang.Object)(recoveredValue98));
                              int recoveredValue100 = recoveredValue73 + (1);
                              int recoveredValue101 = (int)(recoveredValue100);
                              int recoveredValue102 = (int)(recoveredValue100);
                              recoveredValue73 = recoveredValue101;
                              recoveredValue74 = recoveredValue102;
                              continue looprecoveredValue75;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprvrx recoveredValue103 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprmefa recoveredValue104 = (com.spire.presentation.packages.sprmefa)((java.lang.Object)(recoveredValue81));
                        ((com.spire.presentation.packages.sprvrx)(recoveredValue103)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue104));
                        int recoveredValue105 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u201D_;
                        int recoveredValue106 = (recoveredValue105 + 1);
                        ((com.spire.presentation.packages.sprpjea)(this)).spr_u201D_ = recoveredValue106;
                        int recoveredValue107 = recoveredValue73 + (1);
                        int recoveredValue108 = (int)(recoveredValue107);
                        int recoveredValue109 = (int)(recoveredValue107);
                        recoveredValue73 = recoveredValue108;
                        recoveredValue74 = recoveredValue109;
                        continue looprecoveredValue75;
                     }
                  }
               }
            } else {
               com.spire.presentation.packages.sprjgfa recoveredValue110 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2031_;
               ((com.spire.presentation.packages.sprjgfa)(recoveredValue110)).spr_u257C__u2026__uFEFF__u2014_();
               com.spire.presentation.packages.sprjgfa recoveredValue111 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2031_;
               com.spire.presentation.packages.sprwifa recoveredValue113 = new com.spire.presentation.packages.sprwifa();
               ((com.spire.presentation.packages.sprjgfa)(recoveredValue111)).spr_u253A__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprnna)(recoveredValue113));
               com.spire.presentation.packages.sprjgfa recoveredValue114 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2031_;
               com.spire.presentation.packages.sprjgfa recoveredValue115 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2031_;
               com.spire.presentation.packages.sprmefa recoveredValue116 = this.spr_u2533__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprjgfa)(recoveredValue115), (com.spire.presentation.packages.sprnna[])(recoveredValue19));
               ((com.spire.presentation.packages.sprjgfa)(recoveredValue114)).spr_u253A__u2026__uFEFF__u2014_((com.spire.presentation.packages.sprnna)(recoveredValue116));
               ((com.spire.presentation.packages.sprpjea)(this)).spr_u203C_ = ((1 & 1) != 0);
               com.spire.presentation.packages.sprjgfa recoveredValue117 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2031_;
               com.spire.presentation.packages.sprnna[] recoveredValue118 = ((com.spire.presentation.packages.sprjgfa)(recoveredValue117)).spr_u2476__u2516_();
               com.spire.presentation.packages.sprnna[] recoveredValue119 = recoveredValue118;
               com.spire.presentation.packages.sprnna[] recoveredValue120 = recoveredValue118;
               int recoveredValue121 = recoveredValue120.length;
               int recoveredValue122 = recoveredValue121;
               int recoveredValue123 = 0;
               int recoveredValue124 = (int)(recoveredValue123);
               int recoveredValue125 = (int)(0);
               looprecoveredValue126: while (true) {
                  if (recoveredValue125 >= recoveredValue122) {
                     java.util.Map recoveredValue127 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                     boolean recoveredValue128 = ((java.util.Map)(recoveredValue127)).isEmpty();
                     if ((recoveredValue128 ? 1 : 0) != 0) {
                        ((com.spire.presentation.packages.sprpjea)(this)).spr_u2018_ = ((1 & 1) != 0);
                        return;
                     } else {
                        com.spire.presentation.packages.sprvrx recoveredValue129 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u00B6_;
                        int recoveredValue130 = ((com.spire.presentation.packages.sprvrx)(recoveredValue129)).size();
                        if (recoveredValue130 <= 1) {
                           ((com.spire.presentation.packages.sprpjea)(this)).spr_u2018_ = ((1 & 1) != 0);
                           return;
                        } else {
                           ((com.spire.presentation.packages.sprpjea)(this)).spr_u203C_ = ((1 & 1) != 0);
                           ((com.spire.presentation.packages.sprpjea)(this)).spr_u2018_ = ((1 & 1) != 0);
                           return;
                        }
                     }
                  } else {
                     com.spire.presentation.packages.sprnna recoveredValue131 = recoveredValue120[recoveredValue124];
                     com.spire.presentation.packages.sprnna recoveredValue132 = recoveredValue131;
                     boolean recoveredValue133 = ((java.lang.Object)(recoveredValue131) instanceof com.spire.presentation.packages.sprmefa);
                     if ((recoveredValue133 ? 1 : 0) == 0) {
                        boolean recoveredValue134 = ((java.lang.Object)(recoveredValue132) instanceof com.spire.presentation.packages.sprwifa);
                        if ((recoveredValue134 ? 1 : 0) == 0) {
                           int recoveredValue135 = recoveredValue124 + (1);
                           int recoveredValue136 = (int)(recoveredValue135);
                           int recoveredValue137 = (int)(recoveredValue135);
                           recoveredValue124 = recoveredValue136;
                           recoveredValue125 = recoveredValue137;
                           continue looprecoveredValue126;
                        } else {
                           com.spire.presentation.packages.sprwifa recoveredValue138 = (com.spire.presentation.packages.sprwifa)((java.lang.Object)(recoveredValue132));
                           boolean recoveredValue139 = ((com.spire.presentation.packages.sprwifa)(recoveredValue138)).spr_u2524__u2122__uFEFF__u2014_();
                           if ((recoveredValue139 ? 1 : 0) == 0) {
                              int recoveredValue140 = recoveredValue124 + (1);
                              int recoveredValue141 = (int)(recoveredValue140);
                              int recoveredValue142 = (int)(recoveredValue140);
                              recoveredValue124 = recoveredValue141;
                              recoveredValue125 = recoveredValue142;
                              continue looprecoveredValue126;
                           } else {
                              java.util.Map recoveredValue143 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                              int recoveredValue144 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u201D_;
                              java.lang.Integer recoveredValue145 = java.lang.Integer.valueOf((int)(recoveredValue144));
                              com.spire.presentation.packages.sprwifa recoveredValue146 = (com.spire.presentation.packages.sprwifa)((java.lang.Object)(recoveredValue132));
                              byte recoveredValue147 = ((com.spire.presentation.packages.sprwifa)(recoveredValue146)).spr_u06E9__u00A9__uFEFF__u2014_();
                              int recoveredValue148 = (recoveredValue147 & 255);
                              java.lang.Integer recoveredValue149 = java.lang.Integer.valueOf((int)(recoveredValue148));
                              java.lang.Object recoveredValue150 = ((java.util.Map)(recoveredValue143)).put((java.lang.Object)(recoveredValue145), (java.lang.Object)(recoveredValue149));
                              int recoveredValue151 = recoveredValue124 + (1);
                              int recoveredValue152 = (int)(recoveredValue151);
                              int recoveredValue153 = (int)(recoveredValue151);
                              recoveredValue124 = recoveredValue152;
                              recoveredValue125 = recoveredValue153;
                              continue looprecoveredValue126;
                           }
                        }
                     } else {
                        com.spire.presentation.packages.sprvrx recoveredValue154 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u00B6_;
                        com.spire.presentation.packages.sprmefa recoveredValue155 = (com.spire.presentation.packages.sprmefa)((java.lang.Object)(recoveredValue132));
                        ((com.spire.presentation.packages.sprvrx)(recoveredValue154)).spr_u3028__u00AC_((java.lang.Object)(recoveredValue155));
                        int recoveredValue156 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u201D_;
                        int recoveredValue157 = (recoveredValue156 + 1);
                        ((com.spire.presentation.packages.sprpjea)(this)).spr_u201D_ = recoveredValue157;
                        int recoveredValue158 = recoveredValue124 + (1);
                        int recoveredValue159 = (int)(recoveredValue158);
                        int recoveredValue160 = (int)(recoveredValue158);
                        recoveredValue124 = recoveredValue159;
                        recoveredValue125 = recoveredValue160;
                        continue looprecoveredValue126;
                     }
                  }
               }
            }
         }
      }
   }

   
       private /* synthetic */ void spr_u2515__u2521_(int arg0) {
           if (arg0 < 0) {
               throw new IndexOutOfBoundsException(sprklg.spr_u2156__u201C_((String)"{Qs[wu|XwD2\u00002\f3"));
           }
       }

   private java.awt.image.IndexColorModel spr_u21AE__u251C_(int arg0) throws java.io.IOException {
      this.spr_u2515__u2521_((int)(arg0));
      com.spire.presentation.packages.sprieea recoveredValue0 = this.spr_u2583__u00AC__uFEFF__u2014_((int)(arg0));
      com.spire.presentation.packages.sprieea recoveredValue1 = recoveredValue0;
      java.awt.image.IndexColorModel recoveredValue9 = new java.awt.image.IndexColorModel((int)((com.spire.presentation.packages.sprieea.spr_uFEFF__u2014__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue1)))), (int)((com.spire.presentation.packages.sprieea.spr_u251D__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue1)))), (byte[])((com.spire.presentation.packages.sprieea.spr_u222C__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue1)))), (byte[])((com.spire.presentation.packages.sprieea.spr_u2532__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue1)))), (byte[])((com.spire.presentation.packages.sprieea.spr_u2538__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue1)))), (int)((com.spire.presentation.packages.sprieea.spr_u2242__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue1)))));
      return (java.awt.image.IndexColorModel)(recoveredValue9);
   }

   private com.spire.presentation.packages.sprieea spr_u2583__u00AC__uFEFF__u2014_(int arg0) {
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.packages.sprvrx recoveredValue1 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u00B6_;
      java.lang.Object recoveredValue2 = ((com.spire.presentation.packages.sprvrx)(recoveredValue1)).spr_u232C__u00A9_((int)(arg0));
      com.spire.presentation.packages.sprmefa recoveredValue3 = (com.spire.presentation.packages.sprmefa)((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprvna recoveredValue4 = ((com.spire.presentation.packages.sprmefa)(recoveredValue3)).spr_u2579__u2512_();
      if (recoveredValue4 == null) {
         com.spire.presentation.packages.sprjgfa recoveredValue5 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2031_;
         com.spire.presentation.packages.sprvna recoveredValue6 = ((com.spire.presentation.packages.sprjgfa)(recoveredValue5)).spr_u2579__u2512_();
         com.spire.presentation.packages.sprvna recoveredValue7 = recoveredValue6;
         if (!(recoveredValue6 != null)) {
            java.lang.IllegalArgumentException recoveredValue11 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdkg.spr_u2156__u201C_((java.lang.String)(("\u001e>\u0002:\u001a+\u000b\u007fSbN1\u001b3\u0002"))))));
            throw recoveredValue11;
         }
         int recoveredValue12 = 256;
         byte[] recoveredValue13 = new byte[256];
         byte[] recoveredValue14 = recoveredValue13;
         byte[] recoveredValue15 = new byte[recoveredValue12];
         byte[] recoveredValue16 = recoveredValue15;
         byte[] recoveredValue17 = new byte[recoveredValue12];
         byte[] recoveredValue18 = recoveredValue17;
         int recoveredValue19 = 0;
         int recoveredValue20 = (int)(recoveredValue19);
         int recoveredValue21 = (int)(0);
         looprecoveredValue22: while (true) {
            int recoveredValue23 = ((com.spire.presentation.packages.sprvna)(recoveredValue7)).spr_u322F__u20E0__u2018_();
            if (recoveredValue21 >= recoveredValue23) {
               int recoveredValue24 = 0;
               if (recoveredValue12 != 2) {
                  if (recoveredValue12 != 4) {
                     if (recoveredValue12 == 8) {
                        int recoveredValue25 = 4;
                        java.util.Map recoveredValue26 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                        java.lang.Integer recoveredValue27 = java.lang.Integer.valueOf((int)(arg0));
                        boolean recoveredValue28 = ((java.util.Map)(recoveredValue26)).containsKey((java.lang.Object)(recoveredValue27));
                        boolean recoveredValue29 = recoveredValue28;
                        com.spire.presentation.packages.sprieea recoveredValue31 = new com.spire.presentation.packages.sprieea((com.spire.presentation.packages.sprufea)(null));
                        com.spire.presentation.packages.sprieea recoveredValue32 = recoveredValue31;
                        if ((recoveredValue29 ? 1 : 0) == 0) {
                           int recoveredValue33 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue31), (int)(-1));
                           byte[] recoveredValue34 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue32), (byte[])(recoveredValue14));
                           byte[] recoveredValue35 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue32), (byte[])(recoveredValue16));
                           byte[] recoveredValue36 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue32), (byte[])(recoveredValue18));
                           int recoveredValue37 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue32), (int)(recoveredValue12));
                           int recoveredValue38 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue32), (int)(recoveredValue25));
                           return (com.spire.presentation.packages.sprieea)(recoveredValue32);
                        } else {
                           java.util.Map recoveredValue39 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                           java.lang.Integer recoveredValue40 = java.lang.Integer.valueOf((int)(arg0));
                           java.lang.Object recoveredValue41 = ((java.util.Map)(recoveredValue39)).get((java.lang.Object)(recoveredValue40));
                           java.lang.Integer recoveredValue42 = (java.lang.Integer)((java.lang.Object)(recoveredValue41));
                           int recoveredValue43 = ((java.lang.Integer)(recoveredValue42)).intValue();
                           int recoveredValue44 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue31), (int)(recoveredValue43));
                           byte[] recoveredValue45 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue32), (byte[])(recoveredValue14));
                           byte[] recoveredValue46 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue32), (byte[])(recoveredValue16));
                           byte[] recoveredValue47 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue32), (byte[])(recoveredValue18));
                           int recoveredValue48 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue32), (int)(recoveredValue12));
                           int recoveredValue49 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue32), (int)(recoveredValue25));
                           return (com.spire.presentation.packages.sprieea)(recoveredValue32);
                        }
                     } else {
                        if (recoveredValue12 != 16) {
                           int recoveredValue50 = 8;
                           java.util.Map recoveredValue51 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                           java.lang.Integer recoveredValue52 = java.lang.Integer.valueOf((int)(arg0));
                           boolean recoveredValue53 = ((java.util.Map)(recoveredValue51)).containsKey((java.lang.Object)(recoveredValue52));
                           boolean recoveredValue54 = recoveredValue53;
                           com.spire.presentation.packages.sprieea recoveredValue56 = new com.spire.presentation.packages.sprieea((com.spire.presentation.packages.sprufea)(null));
                           com.spire.presentation.packages.sprieea recoveredValue57 = recoveredValue56;
                           if ((recoveredValue54 ? 1 : 0) == 0) {
                              int recoveredValue58 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue56), (int)(-1));
                              byte[] recoveredValue59 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue57), (byte[])(recoveredValue14));
                              byte[] recoveredValue60 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue57), (byte[])(recoveredValue16));
                              byte[] recoveredValue61 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue57), (byte[])(recoveredValue18));
                              int recoveredValue62 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue57), (int)(recoveredValue12));
                              int recoveredValue63 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue57), (int)(recoveredValue50));
                              return (com.spire.presentation.packages.sprieea)(recoveredValue57);
                           } else {
                              java.util.Map recoveredValue64 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                              java.lang.Integer recoveredValue65 = java.lang.Integer.valueOf((int)(arg0));
                              java.lang.Object recoveredValue66 = ((java.util.Map)(recoveredValue64)).get((java.lang.Object)(recoveredValue65));
                              java.lang.Integer recoveredValue67 = (java.lang.Integer)((java.lang.Object)(recoveredValue66));
                              int recoveredValue68 = ((java.lang.Integer)(recoveredValue67)).intValue();
                              int recoveredValue69 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue56), (int)(recoveredValue68));
                              byte[] recoveredValue70 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue57), (byte[])(recoveredValue14));
                              byte[] recoveredValue71 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue57), (byte[])(recoveredValue16));
                              byte[] recoveredValue72 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue57), (byte[])(recoveredValue18));
                              int recoveredValue73 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue57), (int)(recoveredValue12));
                              int recoveredValue74 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue57), (int)(recoveredValue50));
                              return (com.spire.presentation.packages.sprieea)(recoveredValue57);
                           }
                        } else {
                           int recoveredValue75 = 4;
                           java.util.Map recoveredValue76 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                           java.lang.Integer recoveredValue77 = java.lang.Integer.valueOf((int)(arg0));
                           boolean recoveredValue78 = ((java.util.Map)(recoveredValue76)).containsKey((java.lang.Object)(recoveredValue77));
                           boolean recoveredValue79 = recoveredValue78;
                           com.spire.presentation.packages.sprieea recoveredValue81 = new com.spire.presentation.packages.sprieea((com.spire.presentation.packages.sprufea)(null));
                           com.spire.presentation.packages.sprieea recoveredValue82 = recoveredValue81;
                           if ((recoveredValue79 ? 1 : 0) == 0) {
                              int recoveredValue83 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue81), (int)(-1));
                              byte[] recoveredValue84 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue82), (byte[])(recoveredValue14));
                              byte[] recoveredValue85 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue82), (byte[])(recoveredValue16));
                              byte[] recoveredValue86 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue82), (byte[])(recoveredValue18));
                              int recoveredValue87 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue82), (int)(recoveredValue12));
                              int recoveredValue88 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue82), (int)(recoveredValue75));
                              return (com.spire.presentation.packages.sprieea)(recoveredValue82);
                           } else {
                              java.util.Map recoveredValue89 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                              java.lang.Integer recoveredValue90 = java.lang.Integer.valueOf((int)(arg0));
                              java.lang.Object recoveredValue91 = ((java.util.Map)(recoveredValue89)).get((java.lang.Object)(recoveredValue90));
                              java.lang.Integer recoveredValue92 = (java.lang.Integer)((java.lang.Object)(recoveredValue91));
                              int recoveredValue93 = ((java.lang.Integer)(recoveredValue92)).intValue();
                              int recoveredValue94 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue81), (int)(recoveredValue93));
                              byte[] recoveredValue95 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue82), (byte[])(recoveredValue14));
                              byte[] recoveredValue96 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue82), (byte[])(recoveredValue16));
                              byte[] recoveredValue97 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue82), (byte[])(recoveredValue18));
                              int recoveredValue98 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue82), (int)(recoveredValue12));
                              int recoveredValue99 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue82), (int)(recoveredValue75));
                              return (com.spire.presentation.packages.sprieea)(recoveredValue82);
                           }
                        }
                     }
                  } else {
                     int recoveredValue100 = 2;
                     java.util.Map recoveredValue101 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                     java.lang.Integer recoveredValue102 = java.lang.Integer.valueOf((int)(arg0));
                     boolean recoveredValue103 = ((java.util.Map)(recoveredValue101)).containsKey((java.lang.Object)(recoveredValue102));
                     boolean recoveredValue104 = recoveredValue103;
                     com.spire.presentation.packages.sprieea recoveredValue106 = new com.spire.presentation.packages.sprieea((com.spire.presentation.packages.sprufea)(null));
                     com.spire.presentation.packages.sprieea recoveredValue107 = recoveredValue106;
                     if ((recoveredValue104 ? 1 : 0) == 0) {
                        int recoveredValue108 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue106), (int)(-1));
                        byte[] recoveredValue109 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue107), (byte[])(recoveredValue14));
                        byte[] recoveredValue110 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue107), (byte[])(recoveredValue16));
                        byte[] recoveredValue111 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue107), (byte[])(recoveredValue18));
                        int recoveredValue112 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue107), (int)(recoveredValue12));
                        int recoveredValue113 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue107), (int)(recoveredValue100));
                        return (com.spire.presentation.packages.sprieea)(recoveredValue107);
                     } else {
                        java.util.Map recoveredValue114 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                        java.lang.Integer recoveredValue115 = java.lang.Integer.valueOf((int)(arg0));
                        java.lang.Object recoveredValue116 = ((java.util.Map)(recoveredValue114)).get((java.lang.Object)(recoveredValue115));
                        java.lang.Integer recoveredValue117 = (java.lang.Integer)((java.lang.Object)(recoveredValue116));
                        int recoveredValue118 = ((java.lang.Integer)(recoveredValue117)).intValue();
                        int recoveredValue119 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue106), (int)(recoveredValue118));
                        byte[] recoveredValue120 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue107), (byte[])(recoveredValue14));
                        byte[] recoveredValue121 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue107), (byte[])(recoveredValue16));
                        byte[] recoveredValue122 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue107), (byte[])(recoveredValue18));
                        int recoveredValue123 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue107), (int)(recoveredValue12));
                        int recoveredValue124 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue107), (int)(recoveredValue100));
                        return (com.spire.presentation.packages.sprieea)(recoveredValue107);
                     }
                  }
               } else {
                  int recoveredValue125 = 1;
                  java.util.Map recoveredValue126 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                  java.lang.Integer recoveredValue127 = java.lang.Integer.valueOf((int)(arg0));
                  boolean recoveredValue128 = ((java.util.Map)(recoveredValue126)).containsKey((java.lang.Object)(recoveredValue127));
                  boolean recoveredValue129 = recoveredValue128;
                  com.spire.presentation.packages.sprieea recoveredValue131 = new com.spire.presentation.packages.sprieea((com.spire.presentation.packages.sprufea)(null));
                  com.spire.presentation.packages.sprieea recoveredValue132 = recoveredValue131;
                  if ((recoveredValue129 ? 1 : 0) == 0) {
                     int recoveredValue133 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue131), (int)(-1));
                     byte[] recoveredValue134 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue132), (byte[])(recoveredValue14));
                     byte[] recoveredValue135 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue132), (byte[])(recoveredValue16));
                     byte[] recoveredValue136 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue132), (byte[])(recoveredValue18));
                     int recoveredValue137 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue132), (int)(recoveredValue12));
                     int recoveredValue138 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue132), (int)(recoveredValue125));
                     return (com.spire.presentation.packages.sprieea)(recoveredValue132);
                  } else {
                     java.util.Map recoveredValue139 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                     java.lang.Integer recoveredValue140 = java.lang.Integer.valueOf((int)(arg0));
                     java.lang.Object recoveredValue141 = ((java.util.Map)(recoveredValue139)).get((java.lang.Object)(recoveredValue140));
                     java.lang.Integer recoveredValue142 = (java.lang.Integer)((java.lang.Object)(recoveredValue141));
                     int recoveredValue143 = ((java.lang.Integer)(recoveredValue142)).intValue();
                     int recoveredValue144 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue131), (int)(recoveredValue143));
                     byte[] recoveredValue145 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue132), (byte[])(recoveredValue14));
                     byte[] recoveredValue146 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue132), (byte[])(recoveredValue16));
                     byte[] recoveredValue147 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue132), (byte[])(recoveredValue18));
                     int recoveredValue148 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue132), (int)(recoveredValue12));
                     int recoveredValue149 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue132), (int)(recoveredValue125));
                     return (com.spire.presentation.packages.sprieea)(recoveredValue132);
                  }
               }
            } else {
               int recoveredValue150 = ((com.spire.presentation.packages.sprvna)(recoveredValue7)).spr_u2554__u2018_((int)(recoveredValue20));
               int recoveredValue151 = recoveredValue150;
               int recoveredValue152 = (recoveredValue151 >> 16);
               int recoveredValue153 = (recoveredValue152 & 255);
               byte recoveredValue154 = (byte)(recoveredValue153);
               recoveredValue14[recoveredValue20] = recoveredValue154;
               int recoveredValue155 = (recoveredValue151 >> 8);
               int recoveredValue156 = (recoveredValue155 & 255);
               byte recoveredValue157 = (byte)(recoveredValue156);
               recoveredValue16[recoveredValue20] = recoveredValue157;
               int recoveredValue158 = (recoveredValue151 >> 0);
               int recoveredValue159 = (recoveredValue158 & 255);
               byte recoveredValue160 = (byte)(recoveredValue159);
               int recoveredValue161 = recoveredValue20 + (1);
               recoveredValue18[recoveredValue20] = recoveredValue160;
               int recoveredValue162 = (int)(recoveredValue161);
               int recoveredValue163 = (int)(recoveredValue161);
               recoveredValue20 = recoveredValue162;
               recoveredValue21 = recoveredValue163;
               continue looprecoveredValue22;
            }
         }
      } else {
         com.spire.presentation.packages.sprvrx recoveredValue164 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u00B6_;
         java.lang.Object recoveredValue165 = ((com.spire.presentation.packages.sprvrx)(recoveredValue164)).spr_u232C__u00A9_((int)(arg0));
         com.spire.presentation.packages.sprmefa recoveredValue166 = (com.spire.presentation.packages.sprmefa)((java.lang.Object)(recoveredValue165));
         com.spire.presentation.packages.sprvna recoveredValue167 = ((com.spire.presentation.packages.sprmefa)(recoveredValue166)).spr_u2579__u2512_();
         com.spire.presentation.packages.sprvna recoveredValue168 = recoveredValue167;
         if (!(recoveredValue167 != null)) {
            java.lang.IllegalArgumentException recoveredValue172 = new java.lang.IllegalArgumentException((java.lang.String)((com.spire.presentation.packages.sprdkg.spr_u2156__u201C_((java.lang.String)(("\u001e>\u0002:\u001a+\u000b\u007fSbN1\u001b3\u0002"))))));
            throw recoveredValue172;
         }
         int recoveredValue173 = 256;
         byte[] recoveredValue174 = new byte[256];
         byte[] recoveredValue175 = recoveredValue174;
         byte[] recoveredValue176 = new byte[recoveredValue173];
         byte[] recoveredValue177 = recoveredValue176;
         byte[] recoveredValue178 = new byte[recoveredValue173];
         byte[] recoveredValue179 = recoveredValue178;
         int recoveredValue180 = 0;
         int recoveredValue181 = (int)(recoveredValue180);
         int recoveredValue182 = (int)(0);
         looprecoveredValue183: while (true) {
            int recoveredValue184 = ((com.spire.presentation.packages.sprvna)(recoveredValue168)).spr_u322F__u20E0__u2018_();
            if (recoveredValue182 >= recoveredValue184) {
               int recoveredValue185 = 0;
               if (recoveredValue173 != 2) {
                  if (recoveredValue173 != 4) {
                     if (recoveredValue173 == 8) {
                        int recoveredValue186 = 4;
                        java.util.Map recoveredValue187 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                        java.lang.Integer recoveredValue188 = java.lang.Integer.valueOf((int)(arg0));
                        boolean recoveredValue189 = ((java.util.Map)(recoveredValue187)).containsKey((java.lang.Object)(recoveredValue188));
                        boolean recoveredValue190 = recoveredValue189;
                        com.spire.presentation.packages.sprieea recoveredValue192 = new com.spire.presentation.packages.sprieea((com.spire.presentation.packages.sprufea)(null));
                        com.spire.presentation.packages.sprieea recoveredValue193 = recoveredValue192;
                        if ((recoveredValue190 ? 1 : 0) == 0) {
                           int recoveredValue194 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue192), (int)(-1));
                           byte[] recoveredValue195 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue193), (byte[])(recoveredValue175));
                           byte[] recoveredValue196 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue193), (byte[])(recoveredValue177));
                           byte[] recoveredValue197 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue193), (byte[])(recoveredValue179));
                           int recoveredValue198 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue193), (int)(recoveredValue173));
                           int recoveredValue199 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue193), (int)(recoveredValue186));
                           return (com.spire.presentation.packages.sprieea)(recoveredValue193);
                        } else {
                           java.util.Map recoveredValue200 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                           java.lang.Integer recoveredValue201 = java.lang.Integer.valueOf((int)(arg0));
                           java.lang.Object recoveredValue202 = ((java.util.Map)(recoveredValue200)).get((java.lang.Object)(recoveredValue201));
                           java.lang.Integer recoveredValue203 = (java.lang.Integer)((java.lang.Object)(recoveredValue202));
                           int recoveredValue204 = ((java.lang.Integer)(recoveredValue203)).intValue();
                           int recoveredValue205 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue192), (int)(recoveredValue204));
                           byte[] recoveredValue206 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue193), (byte[])(recoveredValue175));
                           byte[] recoveredValue207 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue193), (byte[])(recoveredValue177));
                           byte[] recoveredValue208 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue193), (byte[])(recoveredValue179));
                           int recoveredValue209 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue193), (int)(recoveredValue173));
                           int recoveredValue210 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue193), (int)(recoveredValue186));
                           return (com.spire.presentation.packages.sprieea)(recoveredValue193);
                        }
                     } else {
                        if (recoveredValue173 != 16) {
                           int recoveredValue211 = 8;
                           java.util.Map recoveredValue212 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                           java.lang.Integer recoveredValue213 = java.lang.Integer.valueOf((int)(arg0));
                           boolean recoveredValue214 = ((java.util.Map)(recoveredValue212)).containsKey((java.lang.Object)(recoveredValue213));
                           boolean recoveredValue215 = recoveredValue214;
                           com.spire.presentation.packages.sprieea recoveredValue217 = new com.spire.presentation.packages.sprieea((com.spire.presentation.packages.sprufea)(null));
                           com.spire.presentation.packages.sprieea recoveredValue218 = recoveredValue217;
                           if ((recoveredValue215 ? 1 : 0) == 0) {
                              int recoveredValue219 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue217), (int)(-1));
                              byte[] recoveredValue220 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue218), (byte[])(recoveredValue175));
                              byte[] recoveredValue221 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue218), (byte[])(recoveredValue177));
                              byte[] recoveredValue222 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue218), (byte[])(recoveredValue179));
                              int recoveredValue223 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue218), (int)(recoveredValue173));
                              int recoveredValue224 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue218), (int)(recoveredValue211));
                              return (com.spire.presentation.packages.sprieea)(recoveredValue218);
                           } else {
                              java.util.Map recoveredValue225 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                              java.lang.Integer recoveredValue226 = java.lang.Integer.valueOf((int)(arg0));
                              java.lang.Object recoveredValue227 = ((java.util.Map)(recoveredValue225)).get((java.lang.Object)(recoveredValue226));
                              java.lang.Integer recoveredValue228 = (java.lang.Integer)((java.lang.Object)(recoveredValue227));
                              int recoveredValue229 = ((java.lang.Integer)(recoveredValue228)).intValue();
                              int recoveredValue230 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue217), (int)(recoveredValue229));
                              byte[] recoveredValue231 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue218), (byte[])(recoveredValue175));
                              byte[] recoveredValue232 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue218), (byte[])(recoveredValue177));
                              byte[] recoveredValue233 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue218), (byte[])(recoveredValue179));
                              int recoveredValue234 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue218), (int)(recoveredValue173));
                              int recoveredValue235 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue218), (int)(recoveredValue211));
                              return (com.spire.presentation.packages.sprieea)(recoveredValue218);
                           }
                        } else {
                           int recoveredValue236 = 4;
                           java.util.Map recoveredValue237 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                           java.lang.Integer recoveredValue238 = java.lang.Integer.valueOf((int)(arg0));
                           boolean recoveredValue239 = ((java.util.Map)(recoveredValue237)).containsKey((java.lang.Object)(recoveredValue238));
                           boolean recoveredValue240 = recoveredValue239;
                           com.spire.presentation.packages.sprieea recoveredValue242 = new com.spire.presentation.packages.sprieea((com.spire.presentation.packages.sprufea)(null));
                           com.spire.presentation.packages.sprieea recoveredValue243 = recoveredValue242;
                           if ((recoveredValue240 ? 1 : 0) == 0) {
                              int recoveredValue244 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue242), (int)(-1));
                              byte[] recoveredValue245 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue243), (byte[])(recoveredValue175));
                              byte[] recoveredValue246 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue243), (byte[])(recoveredValue177));
                              byte[] recoveredValue247 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue243), (byte[])(recoveredValue179));
                              int recoveredValue248 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue243), (int)(recoveredValue173));
                              int recoveredValue249 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue243), (int)(recoveredValue236));
                              return (com.spire.presentation.packages.sprieea)(recoveredValue243);
                           } else {
                              java.util.Map recoveredValue250 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                              java.lang.Integer recoveredValue251 = java.lang.Integer.valueOf((int)(arg0));
                              java.lang.Object recoveredValue252 = ((java.util.Map)(recoveredValue250)).get((java.lang.Object)(recoveredValue251));
                              java.lang.Integer recoveredValue253 = (java.lang.Integer)((java.lang.Object)(recoveredValue252));
                              int recoveredValue254 = ((java.lang.Integer)(recoveredValue253)).intValue();
                              int recoveredValue255 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue242), (int)(recoveredValue254));
                              byte[] recoveredValue256 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue243), (byte[])(recoveredValue175));
                              byte[] recoveredValue257 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue243), (byte[])(recoveredValue177));
                              byte[] recoveredValue258 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue243), (byte[])(recoveredValue179));
                              int recoveredValue259 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue243), (int)(recoveredValue173));
                              int recoveredValue260 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue243), (int)(recoveredValue236));
                              return (com.spire.presentation.packages.sprieea)(recoveredValue243);
                           }
                        }
                     }
                  } else {
                     int recoveredValue261 = 2;
                     java.util.Map recoveredValue262 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                     java.lang.Integer recoveredValue263 = java.lang.Integer.valueOf((int)(arg0));
                     boolean recoveredValue264 = ((java.util.Map)(recoveredValue262)).containsKey((java.lang.Object)(recoveredValue263));
                     boolean recoveredValue265 = recoveredValue264;
                     com.spire.presentation.packages.sprieea recoveredValue267 = new com.spire.presentation.packages.sprieea((com.spire.presentation.packages.sprufea)(null));
                     com.spire.presentation.packages.sprieea recoveredValue268 = recoveredValue267;
                     if ((recoveredValue265 ? 1 : 0) == 0) {
                        int recoveredValue269 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue267), (int)(-1));
                        byte[] recoveredValue270 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue268), (byte[])(recoveredValue175));
                        byte[] recoveredValue271 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue268), (byte[])(recoveredValue177));
                        byte[] recoveredValue272 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue268), (byte[])(recoveredValue179));
                        int recoveredValue273 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue268), (int)(recoveredValue173));
                        int recoveredValue274 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue268), (int)(recoveredValue261));
                        return (com.spire.presentation.packages.sprieea)(recoveredValue268);
                     } else {
                        java.util.Map recoveredValue275 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                        java.lang.Integer recoveredValue276 = java.lang.Integer.valueOf((int)(arg0));
                        java.lang.Object recoveredValue277 = ((java.util.Map)(recoveredValue275)).get((java.lang.Object)(recoveredValue276));
                        java.lang.Integer recoveredValue278 = (java.lang.Integer)((java.lang.Object)(recoveredValue277));
                        int recoveredValue279 = ((java.lang.Integer)(recoveredValue278)).intValue();
                        int recoveredValue280 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue267), (int)(recoveredValue279));
                        byte[] recoveredValue281 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue268), (byte[])(recoveredValue175));
                        byte[] recoveredValue282 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue268), (byte[])(recoveredValue177));
                        byte[] recoveredValue283 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue268), (byte[])(recoveredValue179));
                        int recoveredValue284 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue268), (int)(recoveredValue173));
                        int recoveredValue285 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue268), (int)(recoveredValue261));
                        return (com.spire.presentation.packages.sprieea)(recoveredValue268);
                     }
                  }
               } else {
                  int recoveredValue286 = 1;
                  java.util.Map recoveredValue287 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                  java.lang.Integer recoveredValue288 = java.lang.Integer.valueOf((int)(arg0));
                  boolean recoveredValue289 = ((java.util.Map)(recoveredValue287)).containsKey((java.lang.Object)(recoveredValue288));
                  boolean recoveredValue290 = recoveredValue289;
                  com.spire.presentation.packages.sprieea recoveredValue292 = new com.spire.presentation.packages.sprieea((com.spire.presentation.packages.sprufea)(null));
                  com.spire.presentation.packages.sprieea recoveredValue293 = recoveredValue292;
                  if ((recoveredValue290 ? 1 : 0) == 0) {
                     int recoveredValue294 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue292), (int)(-1));
                     byte[] recoveredValue295 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue293), (byte[])(recoveredValue175));
                     byte[] recoveredValue296 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue293), (byte[])(recoveredValue177));
                     byte[] recoveredValue297 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue293), (byte[])(recoveredValue179));
                     int recoveredValue298 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue293), (int)(recoveredValue173));
                     int recoveredValue299 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue293), (int)(recoveredValue286));
                     return (com.spire.presentation.packages.sprieea)(recoveredValue293);
                  } else {
                     java.util.Map recoveredValue300 = ((com.spire.presentation.packages.sprpjea)(this)).spr_u2020_;
                     java.lang.Integer recoveredValue301 = java.lang.Integer.valueOf((int)(arg0));
                     java.lang.Object recoveredValue302 = ((java.util.Map)(recoveredValue300)).get((java.lang.Object)(recoveredValue301));
                     java.lang.Integer recoveredValue303 = (java.lang.Integer)((java.lang.Object)(recoveredValue302));
                     int recoveredValue304 = ((java.lang.Integer)(recoveredValue303)).intValue();
                     int recoveredValue305 = com.spire.presentation.packages.sprieea.spr_u3181__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue292), (int)(recoveredValue304));
                     byte[] recoveredValue306 = com.spire.presentation.packages.sprieea.spr_u3180__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue293), (byte[])(recoveredValue175));
                     byte[] recoveredValue307 = com.spire.presentation.packages.sprieea.spr_u25A2__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue293), (byte[])(recoveredValue177));
                     byte[] recoveredValue308 = com.spire.presentation.packages.sprieea.spr_u222F__u00A9__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue293), (byte[])(recoveredValue179));
                     int recoveredValue309 = com.spire.presentation.packages.sprieea.spr_u2522__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue293), (int)(recoveredValue173));
                     int recoveredValue310 = com.spire.presentation.packages.sprieea.spr_u2555__u00AC__uFEFF__u2014_((com.spire.presentation.packages.sprieea)(recoveredValue293), (int)(recoveredValue286));
                     return (com.spire.presentation.packages.sprieea)(recoveredValue293);
                  }
               }
            } else {
               int recoveredValue311 = ((com.spire.presentation.packages.sprvna)(recoveredValue168)).spr_u2554__u2018_((int)(recoveredValue181));
               int recoveredValue312 = recoveredValue311;
               int recoveredValue313 = (recoveredValue312 >> 16);
               int recoveredValue314 = (recoveredValue313 & 255);
               byte recoveredValue315 = (byte)(recoveredValue314);
               recoveredValue175[recoveredValue181] = recoveredValue315;
               int recoveredValue316 = (recoveredValue312 >> 8);
               int recoveredValue317 = (recoveredValue316 & 255);
               byte recoveredValue318 = (byte)(recoveredValue317);
               recoveredValue177[recoveredValue181] = recoveredValue318;
               int recoveredValue319 = (recoveredValue312 >> 0);
               int recoveredValue320 = (recoveredValue319 & 255);
               byte recoveredValue321 = (byte)(recoveredValue320);
               int recoveredValue322 = recoveredValue181 + (1);
               recoveredValue179[recoveredValue181] = recoveredValue321;
               int recoveredValue323 = (int)(recoveredValue322);
               int recoveredValue324 = (int)(recoveredValue322);
               recoveredValue181 = recoveredValue323;
               recoveredValue182 = recoveredValue324;
               continue looprecoveredValue183;
            }
         }
      }
   }

   private com.spire.presentation.packages.sprmefa spr_u2533__u00AC__uFEFF__u2014_(com.spire.presentation.packages.sprjgfa arg0, com.spire.presentation.packages.sprnna[] arg1) {
      com.spire.presentation.packages.sprmefa recoveredValue3 = new com.spire.presentation.packages.sprmefa((int)((((com.spire.presentation.packages.sprjgfa)(arg0)).spr_u222B__u00AC_())), (int)((((com.spire.presentation.packages.sprjgfa)(arg0)).spr_u2525__uFEFF__u2014_())));
      com.spire.presentation.packages.sprmefa recoveredValue4 = recoveredValue3;
      int recoveredValue5 = ((com.spire.presentation.packages.sprjgfa)(arg0)).spr_u222B__u00AC_();
      int recoveredValue6 = ((com.spire.presentation.packages.sprjgfa)(arg0)).spr_u2525__uFEFF__u2014_();
      int recoveredValue7 = (recoveredValue5 * recoveredValue6);
      int[] recoveredValue8 = new int[recoveredValue7];
      int[] recoveredValue9 = recoveredValue8;
      com.spire.presentation.packages.sprnna[] recoveredValue10 = arg1;
      int recoveredValue11 = arg1.length;
      int recoveredValue12 = recoveredValue11;
      int recoveredValue13 = 0;
      int recoveredValue14 = (int)(recoveredValue13);
      int recoveredValue15 = (int)(0);
      looprecoveredValue16: while (true) {
         if (recoveredValue15 >= recoveredValue12) {
            com.spire.presentation.packages.sprcrfa recoveredValue17 = ((com.spire.presentation.packages.sprmefa)(recoveredValue4)).spr_u2122__u2013_();
            ((com.spire.presentation.packages.sprmefa)(recoveredValue4)).spr_u252C__u00A7__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue17), (int[])(recoveredValue9));
            return (com.spire.presentation.packages.sprmefa)(recoveredValue4);
         } else {
            com.spire.presentation.packages.sprnna recoveredValue18 = recoveredValue10[recoveredValue14];
            com.spire.presentation.packages.sprnna recoveredValue19 = recoveredValue18;
            boolean recoveredValue20 = (recoveredValue18 instanceof com.spire.presentation.packages.sprmefa);
            if ((recoveredValue20 ? 1 : 0) == 0) {
               int recoveredValue21 = recoveredValue14 + (1);
               int recoveredValue22 = (int)(recoveredValue21);
               int recoveredValue23 = (int)(recoveredValue21);
               recoveredValue14 = recoveredValue22;
               recoveredValue15 = recoveredValue23;
               continue looprecoveredValue16;
            } else {
               com.spire.presentation.packages.sprmefa recoveredValue24 = (com.spire.presentation.packages.sprmefa)(recoveredValue19);
               com.spire.presentation.packages.sprmefa recoveredValue25 = recoveredValue24;
               com.spire.presentation.packages.sprcrfa recoveredValue26 = ((com.spire.presentation.packages.sprmefa)(recoveredValue24)).spr_u2122__u2013_();
               int[] recoveredValue27 = ((com.spire.presentation.packages.sprmefa)(recoveredValue24)).spr_u21A1__u2122__uFEFF__u2014_((com.spire.presentation.packages.sprcrfa)(recoveredValue26));
               int[] recoveredValue28 = recoveredValue27;
               int recoveredValue29 = ((com.spire.presentation.packages.sprmefa)(recoveredValue24)).spr_u250E__u250A_();
               int recoveredValue30 = recoveredValue29;
               int recoveredValue31 = ((com.spire.presentation.packages.sprmefa)(recoveredValue24)).spr_u2525__uFEFF__u2014_();
               int recoveredValue32 = (recoveredValue31 + recoveredValue30);
               int recoveredValue33 = recoveredValue32;
               int recoveredValue34 = ((com.spire.presentation.packages.sprmefa)(recoveredValue24)).spr_u2580__u2509_();
               int recoveredValue35 = recoveredValue34;
               int recoveredValue36 = ((com.spire.presentation.packages.sprmefa)(recoveredValue24)).spr_u222B__u00AC_();
               int recoveredValue37 = (recoveredValue36 + recoveredValue35);
               int recoveredValue38 = recoveredValue37;
               int recoveredValue39 = ((com.spire.presentation.packages.sprmefa)(recoveredValue4)).spr_u222B__u00AC_();
               int recoveredValue40 = (recoveredValue30 * recoveredValue39);
               int recoveredValue41 = (recoveredValue35 + recoveredValue40);
               int recoveredValue42 = recoveredValue41;
               int recoveredValue43 = 0;
               int recoveredValue44 = recoveredValue30;
               int recoveredValue45 = (int)(recoveredValue42);
               int recoveredValue46 = (int)(recoveredValue43);
               int recoveredValue47 = (int)(recoveredValue44);
               int recoveredValue48 = (int)(recoveredValue30);
               looprecoveredValue49: while (true) {
                  if (recoveredValue48 >= recoveredValue33) {
                     int recoveredValue50 = recoveredValue14 + (1);
                     int recoveredValue51 = (int)(recoveredValue50);
                     int recoveredValue52 = (int)(recoveredValue50);
                     recoveredValue14 = recoveredValue51;
                     recoveredValue15 = recoveredValue52;
                     continue looprecoveredValue16;
                  } else {
                     int recoveredValue53 = ((com.spire.presentation.packages.sprmefa)(recoveredValue25)).spr_u222B__u00AC_();
                     java.lang.System.arraycopy((java.lang.Object)(recoveredValue28), (int)(recoveredValue46), (java.lang.Object)(recoveredValue9), (int)(recoveredValue45), (int)(recoveredValue53));
                     int recoveredValue54 = ((com.spire.presentation.packages.sprmefa)(recoveredValue25)).spr_u222B__u00AC_();
                     int recoveredValue55 = (recoveredValue46 + recoveredValue54);
                     int recoveredValue56 = recoveredValue55;
                     int recoveredValue57 = ((com.spire.presentation.packages.sprmefa)(recoveredValue25)).spr_u222B__u00AC_();
                     int recoveredValue58 = (recoveredValue45 + recoveredValue57);
                     int recoveredValue59 = recoveredValue58;
                     int recoveredValue60 = ((com.spire.presentation.packages.sprmefa)(recoveredValue4)).spr_u222B__u00AC_();
                     int recoveredValue61 = (recoveredValue60 - recoveredValue38);
                     int recoveredValue62 = recoveredValue47 + (1);
                     int recoveredValue63 = (recoveredValue35 + recoveredValue61);
                     int recoveredValue64 = (recoveredValue58 + recoveredValue63);
                     int recoveredValue65 = recoveredValue64;
                     int recoveredValue66 = (int)(recoveredValue65);
                     int recoveredValue67 = (int)(recoveredValue56);
                     int recoveredValue68 = (int)(recoveredValue62);
                     int recoveredValue69 = (int)(recoveredValue62);
                     recoveredValue45 = recoveredValue66;
                     recoveredValue46 = recoveredValue67;
                     recoveredValue47 = recoveredValue68;
                     recoveredValue48 = recoveredValue69;
                     continue looprecoveredValue49;
                  }
               }
            }
         }
      }
   }

   private boolean spr_u2042__u00AC__uFEFF__u2014_(com.spire.presentation.packages.sprnna[] arg0) {
      com.spire.presentation.packages.sprnna[] recoveredValue0 = arg0;
      int recoveredValue1 = arg0.length;
      int recoveredValue2 = recoveredValue1;
      int recoveredValue3 = 0;
      int recoveredValue4 = (int)(recoveredValue3);
      int recoveredValue5 = (int)(0);
      looprecoveredValue6: while (true) {
         if (recoveredValue5 >= recoveredValue2) {
            return ((1 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprnna recoveredValue7 = recoveredValue0[recoveredValue4];
            boolean recoveredValue8 = (recoveredValue7 instanceof com.spire.presentation.packages.sprmefa);
            if ((recoveredValue8 ? 1 : 0) != 0) {
               int recoveredValue9 = recoveredValue4 + (1);
               int recoveredValue10 = (int)(recoveredValue9);
               int recoveredValue11 = (int)(recoveredValue9);
               recoveredValue4 = recoveredValue10;
               recoveredValue5 = recoveredValue11;
               continue looprecoveredValue6;
            } else {
               return ((0 & 1) != 0);
            }
         }
      }
   }
}
