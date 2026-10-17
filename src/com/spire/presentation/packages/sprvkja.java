package com.spire.presentation.packages;

import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.DirectColorModel;
import java.awt.image.IndexColorModel;
import java.awt.image.WritableRaster;
import java.io.InputStream;
import javax.imageio.stream.ImageOutputStream;
import javax.imageio.stream.MemoryCacheImageInputStream;

public final class sprvkja extends sprgmja {
   private ColorModel spr_u203C_;
   private sprbhea spr_u201D_;
   public int spr_u2031_ ;

   public int spr_u2516__u233E__uFEFF__u2014_/* $VF was: spr┖⌾﻿— */(sprooja sprooja) {
      int i = 0;
      int j = 0;
      if (sprooja == null) {
         return sprmqja.spr_u2579__u2527_/* $VF was: spr╹┧ */(255, 255, 0, 255).spr_u2447__u2528_/* $VF was: spr⑇┨ */();
      }

      if (sprooja.spr_u2026_ == 1) {
         byte b0 = sprooja.spr_u2019_[j];
         j++;
         i = b0 & 255;
         sprooja.spr_u201D_++;
         if (sprooja.spr_u201D_ >= sprooja.spr_u201C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprooja.spr_u201C_.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
            sprooja.spr_u201D_ = sprooja.spr_u201C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            sprooja.spr_u00AE_++;
            int k = sprooja.spr_u00AE_ * sprooja.spr_u00A9_.spr_u25D1__u251B_/* $VF was: spr◑┛ */() + sprooja.spr_u201D_;
            byte[] abyte;
            if ((abyte = (byte[])sprooja.spr_u00A9_.spr_u233A__u251C_/* $VF was: spr⌺├ */().spr_u2542__u2326__uFEFF__u2014_/* $VF was: spr╂⌦﻿— */().spr_u2534__u00AE_/* $VF was: spr┴® */()).length > k) {
               byte[] abyte5 = new byte[abyte.length - k];
               boolean flag5 = true;
               sprooja.spr_u2019_ = abyte5;
               sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
                  sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), k, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprooja.spr_u2019_), 0, abyte.length - k
               );
            }

            boolean flag = false;
            return i;
         }
      } else if (sprooja.spr_u2026_ > 0) {
         if (sprooja.spr_u2018_ < 0) {
            sprooja.spr_u203C_ = sprooja.spr_u2019_[j++];
            sprooja.spr_u2018_ = 0;
            int l;
            if (sprooja.spr_u201D_ == sprooja.spr_u201C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() && (l = sprooja.spr_u201D_ & sprooja.spr_u2026_ - 1) != 0) {
               sprooja.spr_u203C_ = (short)(sprooja.spr_u203C_ << l * sprooja.spr_u2031_);
               sprooja.spr_u2018_ = l;
            }
         }

         sprooja.spr_u203C_ = (short)(sprooja.spr_u203C_ << sprooja.spr_u2031_);
         i = sprooja.spr_u203C_ >> 8 & sprooja.spr_u2020_;
         sprooja.spr_u201D_++;
         sprooja.spr_u2018_++;
         if (sprooja.spr_u2018_ >= sprooja.spr_u2026_) {
            sprooja.spr_u2018_ = -1;
         }

         if (sprooja.spr_u201D_ >= sprooja.spr_u201C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprooja.spr_u201C_.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
            sprooja.spr_u201D_ = sprooja.spr_u201C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            sprooja.spr_u00AE_++;
            int i1 = sprooja.spr_u00AE_ * sprooja.spr_u00A9_.spr_u222B__u00AC_/* $VF was: spr∫¬ */()
               + sprooja.spr_u201D_ * spr_u2536__u233E__uFEFF__u2014_/* $VF was: spr┶⌾﻿— */(sprooja.spr_u00A9_.spr_u2582__u2517_/* $VF was: spr▂┗ */()) / 8;
            byte[] abyte1 = (byte[])sprooja.spr_u00A9_.spr_u233A__u251C_/* $VF was: spr⌺├ */().spr_u2542__u2326__uFEFF__u2014_/* $VF was: spr╂⌦﻿— */().spr_u2534__u00AE_/* $VF was: spr┴® */();
            byte[] abyte3 = new byte[abyte1.length - i1];
            boolean flag3 = true;
            sprooja.spr_u2019_ = abyte3;
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte1), i1, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprooja.spr_u2019_), 0, abyte1.length - i1
            );
            boolean flag1 = false;
            sprooja.spr_u2018_ = -1;
            return i;
         }
      } else {
         int k1;
         if (sprooja.spr_u2026_ == -4) {
            i = sprtzja.spr_u2538__u2447__uFEFF__u2014_/* $VF was: spr┸⑇﻿— */(sprooja.spr_u2019_, 0);
            k1 = j;
         } else {
            i = sprooja.spr_u2019_[0] | sprooja.spr_u2019_[1] << 8 | sprooja.spr_u2019_[2] << 16 | 0xFF000000;
            k1 = j;
         }

         j = k1 - sprooja.spr_u2026_;
         sprooja.spr_u201D_++;
         if (sprooja.spr_u201D_ >= sprooja.spr_u201C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprooja.spr_u201C_.spr_u222B__u00AC_/* $VF was: spr∫¬ */()) {
            sprooja.spr_u201D_ = sprooja.spr_u201C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */();
            sprooja.spr_u00AE_++;
            int j1 = sprooja.spr_u00AE_ * sprooja.spr_u00A9_.spr_u222B__u00AC_/* $VF was: spr∫¬ */() + sprooja.spr_u201D_ * -sprooja.spr_u2026_;
            byte[] abyte2 = (byte[])sprooja.spr_u00A9_.spr_u233A__u251C_/* $VF was: spr⌺├ */().spr_u2542__u2326__uFEFF__u2014_/* $VF was: spr╂⌦﻿— */().spr_u2534__u00AE_/* $VF was: spr┴® */();
            byte[] abyte4 = new byte[abyte2.length - j1];
            boolean flag4 = true;
            sprooja.spr_u2019_ = abyte4;
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), j1, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprooja.spr_u2019_), 0, abyte2.length - j1
            );
            boolean flag2 = false;
         }
      }

      return i;
   }

   

   

   

   

   

   @Override
   public void spr_u2326__u233A__uFEFF__u2014_/* $VF was: spr⌦⌺﻿— */(ImageOutputStream imageoutputstream, spribga spribga, sprctja sprctja, spreen spreen) {
      sprwmja sprwmja = this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */();
      this.spr_u224C__u233A__uFEFF__u2014_/* $VF was: spr≌⌺﻿— */(sprctja, sprwmja);
      sprwmja.spr_u25A4__u251A_/* $VF was: spr▤┚ */().flush();
      spribga spribgax;
      if (!spribga.spr_u2525__u2506_/* $VF was: spr┥┆ */().equals(sprclja.spr_u21A0__u233A__uFEFF__u2014_/* $VF was: spr↠⌺﻿— */())
         && !spribga.spr_u2525__u2506_/* $VF was: spr┥┆ */().equals(sprclja.spr_u2594__u2339__uFEFF__u2014_/* $VF was: spr▔⌹﻿— */())
         && !spribga.spr_u2525__u2506_/* $VF was: spr┥┆ */().equals(sprclja.spr_u06E9__u233A__uFEFF__u2014_/* $VF was: spr۩⌺﻿— */())
         && !spribga.spr_u2525__u2506_/* $VF was: spr┥┆ */().equals(sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */())) {
         spribgax = spribga;
         spribga.spr_u215D__u2020__uFEFF__u2014_/* $VF was: spr⅝†﻿— */(imageoutputstream);
      } else {
         spribgax = spribga;
         spribga.spr_u215D__u2020__uFEFF__u2014_/* $VF was: spr⅝†﻿— */(spreen);
      }

      if (spribgax.spr_u2525__u2506_/* $VF was: spr┥┆ */().equals(sprclja.spr_u2594__u2339__uFEFF__u2014_/* $VF was: spr▔⌹﻿— */())) {
         if (this.spr_u00B6_) {
            spribga.spr_u2121__u2020__uFEFF__u2014_/* $VF was: spr℡†﻿— */();
            spribga.spr_u00A9__u2046__uFEFF__u2014_/* $VF was: spr©⁆﻿— */(sprwmja);
         } else {
            spribga.spr_u322C__u20DD__u2046__uFEFF__u2014_/* $VF was: spr㈬⃝⁆﻿— */(sprwmja);
         }
      } else if (spribga.spr_u2525__u2506_/* $VF was: spr┥┆ */().equals(sprclja.spr_u21A0__u233A__uFEFF__u2014_/* $VF was: spr↠⌺﻿— */())) {
         if (this.spr_u00B6_) {
            spribga.spr_u2121__u2020__uFEFF__u2014_/* $VF was: spr℡†﻿— */();
            spribga.spr_u00A9__u2046__uFEFF__u2014_/* $VF was: spr©⁆﻿— */(sprwmja);
         } else {
            spribga.spr_u322F__u20E0__u2046__uFEFF__u2014_/* $VF was: spr㈯⃠⁆﻿— */(this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
         }
      } else {
         spribga.spr_u322F__u20E0__u2046__uFEFF__u2014_/* $VF was: spr㈯⃠⁆﻿— */(this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */());
      }
   }

   

   

   

   public void spr_u2519__u233E__uFEFF__u2014_/* $VF was: spr┙⌾﻿— */(int i, int j, sprmqja sprmqja) {
      if (sprgmja.spr_u232C__u233A__uFEFF__u2014_/* $VF was: spr⌬⌺﻿— */(this.spr_u2582__u2517_/* $VF was: spr▂┗ */())) {
         throw new spreica(sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("~fYSD{Ho\rj^#ClY#^v]sBqYfI#Kl_#DnLdHp\rtDwE#DmIfUfI#]jUfA#Kl_nLw^-"));
      }

      if (!this.spr_u25CF__u233C__uFEFF__u2014_/* $VF was: spr●⌼﻿— */(i, j)) {
         throw new sprawja(
            sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "B[CTW\u0001I\u0000\u001a\u0016_TT\u001bTYT\u0011]\u0015N\u001dL\u0011\u001a\u0015T\u0010\u001a\u0018_\u0007ITN\u001c[\u001a\u001a\u0003S\u0010N\u001c\u0015\u001c_\u001d]\u001cN"
            )
         );
      }

      if (this.spr_u2524__u25D1_/* $VF was: spr┤◑ */()) {
         throw new spreica(sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("ADw@b]#_fJjBm\rj^#Lo_fLgT#AlNhHg"));
      }

      int k = this.spr_u2582__u2517_/* $VF was: spr▂┗ */();
      BufferedImage bufferedimage;
      BufferedImage bufferedimage1 = bufferedimage = this.spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */();
      int l = sprmqja.spr_u2447__u2528_/* $VF was: spr⑇┨ */();
      if (bufferedimage1.getType() == 1) {
         WritableRaster writableraster3 = bufferedimage.getRaster();
         int[] aint = new int[1];
         boolean flag2 = true;
         aint[0] = l;
         writableraster3.setDataElements(i, j, aint);
      } else if (k == 397319) {
         WritableRaster writableraster2 = bufferedimage.getRaster();
         short[] ashort1 = new short[1];
         boolean flag1 = true;
         ashort1[0] = (short)sprzpfa.spr_u21C7__u201D__uFEFF__u2014_/* $VF was: spr⇇”﻿— */(l);
         writableraster2.setDataElements(i, j, ashort1);
      } else if (k == 135173) {
         WritableRaster writableraster1 = bufferedimage.getRaster();
         short[] ashort = new short[1];
         boolean flag = true;
         ashort[0] = (short)sprzpfa.spr_u2042__u201D__uFEFF__u2014_/* $VF was: spr⁂”﻿— */(l);
         writableraster1.setDataElements(i, j, ashort);
      } else if (k == 135174) {
         WritableRaster writableraster = bufferedimage.getRaster();
         short[] ashort2 = new short[1];
         boolean flag3 = true;
         ashort2[0] = (short)sprzpfa.spr_u2518__u201D__uFEFF__u2014_/* $VF was: spr┘”﻿— */(l);
         writableraster.setDataElements(i, j, ashort2);
      } else {
         bufferedimage.setRGB(i, j, l);
      }
   }

   

   public static BufferedImage spr_u258B__u233C__uFEFF__u2014_/* $VF was: spr▋⌼﻿— */(sprvkja sprvkja) {
      return sprvkja == null ? null : sprvkja.spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */();
   }

   public static boolean spr_u2525__u233C__uFEFF__u2014_/* $VF was: spr┥⌼﻿— */(sprooja sprooja) {
      return sprooja == null
         ? false
         : sprooja.spr_u2018_ >= 0
            || sprooja.spr_u00AE_ < sprooja.spr_u201C_.spr_u3181_() + sprooja.spr_u201C_.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
               && sprooja.spr_u201D_ < sprooja.spr_u201C_.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + sprooja.spr_u201C_.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
   }

   

   public void spr_u2554__u233C__uFEFF__u2014_/* $VF was: spr╔⌼﻿— */() {
      sprmqja sprmqja = com.spire.presentation.packages.sprmqja.spr_u2556__u233A__uFEFF__u2014_/* $VF was: spr╖⌺﻿— */(95);
      if (this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() > 0 && this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() > 0) {
         sprmqja = this.spr_u2156__u251A_/* $VF was: spr⅖┚ */(0, this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() - 1).spr_u215C__u2530_/* $VF was: spr⅜┰ */();
      }

      this.spr_u2539__u233E__uFEFF__u2014_/* $VF was: spr┹⌾﻿— */(sprmqja, false);
   }

   public com.spire.presentation.packages.sprvkja spr_u222F__u233E__uFEFF__u2014_(com.spire.presentation.packages.sprgeja arg0, int arg1) {
      java.lang.Object recoveredValue0 = null;
      com.spire.presentation.packages.sprmnja recoveredValue1 = ((com.spire.presentation.packages.sprvkja)(this)).spr_u21A0__u00AC_();
      java.util.Iterator recoveredValue2 = ((com.spire.presentation.packages.sprmnja)(recoveredValue1)).iterator();
      java.util.Iterator recoveredValue3 = recoveredValue2;
      com.spire.presentation.packages.sprvkja recoveredValue4 = (com.spire.presentation.packages.sprvkja)((com.spire.presentation.packages.sprvkja)(recoveredValue0));
      looprecoveredValue5: while (true) {
         boolean recoveredValue6 = ((java.util.Iterator)(recoveredValue3)).hasNext();
         if ((recoveredValue6 ? 1 : 0) == 0) {
            return (com.spire.presentation.packages.sprvkja)(recoveredValue4);
         } else {
            java.lang.Object recoveredValue7 = ((java.util.Iterator)(recoveredValue3)).next();
            com.spire.presentation.packages.sprwmja recoveredValue8 = (com.spire.presentation.packages.sprwmja)((java.lang.Object)(recoveredValue7));
            com.spire.presentation.packages.sprwmja recoveredValue9 = recoveredValue8;
            com.spire.presentation.packages.sprwmja recoveredValue10 = this.spr_u2519__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprgeja)(arg0), (int)(arg1), (com.spire.presentation.packages.sprwmja)(recoveredValue9));
            com.spire.presentation.packages.sprwmja recoveredValue11 = recoveredValue10;
            if (recoveredValue4 != null) {
               ((com.spire.presentation.packages.sprvkja)(recoveredValue4)).spr_u2153__u233A__uFEFF__u2014_((com.spire.presentation.packages.sprwmja)(recoveredValue11), (boolean)(((1 & 1) != 0)));
               com.spire.presentation.packages.sprvkja recoveredValue12 = (com.spire.presentation.packages.sprvkja)(recoveredValue4);
               recoveredValue4 = recoveredValue12;
               continue looprecoveredValue5;
            } else {
               com.spire.presentation.packages.sprvkja recoveredValue14 = new com.spire.presentation.packages.sprvkja((com.spire.presentation.packages.sprwmja)(recoveredValue11));
               com.spire.presentation.packages.sprvkja recoveredValue15 = recoveredValue14;
               com.spire.presentation.packages.sprvkja recoveredValue16 = (com.spire.presentation.packages.sprvkja)(recoveredValue15);
               recoveredValue4 = recoveredValue16;
               continue looprecoveredValue5;
            }
         }
      }
   }

   public static sprvkja spr_u257C__u233E__uFEFF__u2014_/* $VF was: spr╼⌾﻿— */(BufferedImage bufferedimage) {
      if (bufferedimage == null) {
         return null;
      } else {
         return bufferedimage.getType() != 6 && bufferedimage.getType() != 7
            ? new sprvkja(bufferedimage, sprclja.spr_u25A8__u233A__uFEFF__u2014_/* $VF was: spr▨⌺﻿— */())
            : new sprvkja(bufferedimage, sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */());
      }
   }

   @Override
   public int spr_u25A1__u233A__uFEFF__u2014_/* $VF was: spr□⌺﻿— */() {
      ColorModel colormodel;
      int i;
      ColorModel colormodel1;
      label88: {
         colormodel1 = colormodel = ((BufferedImage)this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u25A4__u251A_/* $VF was: spr▤┚ */()).getColorModel();
         i = colormodel1.getPixelSize();
         if (colormodel1 instanceof IndexColorModel) {
            if (this.spr_u2518__u2517_/* $VF was: spr┘┗ */().equals(sprclja.spr_u21A0__u233A__uFEFF__u2014_/* $VF was: spr↠⌺﻿— */()) && i < 8) {
               i = 8;
               colormodel1 = colormodel;
               break label88;
            }

            if (this.spr_u2518__u2517_/* $VF was: spr┘┗ */().equals(sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */())) {
               sprwmja sprwmja;
               if ((sprwmja = this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */()).spr_u2595__u233A__uFEFF__u2014_/* $VF was: spr▕⌺﻿— */() instanceof sprbgea) {
                  int j;
                  if ((j = ((sprbgea)sprwmja.spr_u2595__u233A__uFEFF__u2014_/* $VF was: spr▕⌺﻿— */()).spr_u2523__u2120_/* $VF was: spr┣℠ */().spr_u222F__u2013__uFEFF__u2014_/* $VF was: spr∯–﻿— */()) == 1) {
                     return 196865;
                  }

                  if (j == 4) {
                     return 197634;
                  }

                  if (j == 8) {
                     return 198659;
                  }
               }
            } else if (i == 8) {
               return 198659;
            }
         }

         colormodel1 = colormodel;
      }

      if (colormodel1.getColorSpace() instanceof sprbvfa) {
         return 8207;
      }

      int k = sprgmja.spr_u2122__u2339__uFEFF__u2014_/* $VF was: spr™⌹﻿— */(this.spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */().getType(), i);
      if (sprgmja.spr_u2581__u00AC__uFEFF__u2014_/* $VF was: spr▁¬﻿— */(this.spr_u2031_) > 32) {
         return this.spr_u2031_;
      }

      if (this.spr_u2031_ == 397319) {
         return this.spr_u2031_;
      }

      if (this.spr_u2031_ == 139273) {
         return this.spr_u2031_;
      }

      if (k == 0) {
         if (this.spr_u2518__u2517_/* $VF was: spr┘┗ */().equals(sprclja.spr_u2590__u2339__uFEFF__u2014_/* $VF was: spr▐⌹﻿— */())) {
            return 2498570;
         }

         if (colormodel.getColorSpace().isCS_sRGB()) {
            int[] aint = colormodel.getComponentSize();
            if (colormodel.getNumComponents() == 3) {
               return aint[0] == 16 ? 1060876 : 137224;
            }

            if (colormodel.getNumComponents() == 4) {
               if (aint[0] == 16) {
                  return colormodel.isAlphaPremultiplied() ? 1851406 : 3424269;
               } else {
                  return colormodel.isAlphaPremultiplied() ? 925707 : 2498570;
               }
            } else {
               return k;
            }
         } else {
            return k;
         }
      } else {
         return k;
      }
   }

   public sprmqja spr_u253E__u233C__uFEFF__u2014_/* $VF was: spr┾⌼﻿— */(int i, int j) {
      return sprmqja.spr_u251E__u2019__uFEFF__u2014_/* $VF was: spr┞’﻿— */(this.spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */().getRGB(i, j));
   }

   

   

   public sprvkja spr_u253B__u233C__uFEFF__u2014_/* $VF was: spr┻⌼﻿— */(sprpeja sprpeja, int i) {
      return this.spr_u222F__u233E__uFEFF__u2014_/* $VF was: spr∯⌾﻿— */(
         new sprgeja(sprpeja.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), sprpeja.spr_u3181_(), sprpeja.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), sprpeja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()), i
      );
   }

   public void spr_u322F__u20E0__u233C__uFEFF__u2014_/* $VF was: spr㈯⃠⌼﻿— */(sprmqja sprmqja) {
      this.spr_u2539__u233E__uFEFF__u2014_/* $VF was: spr┹⌾﻿— */(sprmqja, true);
   }

   

   public synchronized void spr_u2326__u2120_/* $VF was: spr⌦℠ */(sprbnja sprbnja) {
      this.spr_u201D_.spr_u2326__u2120_/* $VF was: spr⌦℠ */(sprbnja);
   }

   public synchronized sprbnja spr_u2515__u233C__uFEFF__u2014_/* $VF was: spr┕⌼﻿— */(sprpeja sprpeja, int i, int j) {
      return this.spr_u25A2__u2121_/* $VF was: spr▢℡ */(sprpeja, i, j, false);
   }

   public synchronized sprbnja spr_u25A2__u2121_/* $VF was: spr▢℡ */(sprpeja sprpeja, int i, int j, boolean k) {
      return this.spr_u201D_.spr_u25A2__u2121_/* $VF was: spr▢℡ */(sprpeja, i, j, (boolean)k);
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u2585__u322F__u20E0_/* $VF was: spr▅㈯⃠ */(new sprpeja(0, 0, this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));
   }

   public static BufferedImage spr_u2578__u233E__uFEFF__u2014_/* $VF was: spr╸⌾﻿— */(int i, int j, int k) {
      return sprdvfa.spr_u2594__u201D__uFEFF__u2014_/* $VF was: spr▔”﻿— */(i, j, k);
   }

   public sprvkja spr_u2585__u322F__u20E0_/* $VF was: spr▅㈯⃠ */(sprpeja sprpeja) {
      return this.spr_u253B__u233C__uFEFF__u2014_/* $VF was: spr┻⌼﻿— */(sprpeja, this.spr_u2582__u2517_/* $VF was: spr▂┗ */());
   }

   @Override
   public Image[] spr_u2524__u233A__uFEFF__u2014_/* $VF was: spr┤⌺﻿— */(Image[] aimage) {
      if (aimage == null) {
         return null;
      }

      Image[] aimage2 = new Image[aimage.length];
      boolean flag = true;
      Image[] aimage1 = aimage2;

      int i;
      for (int j = i = 0; j < aimage1.length; j = i) {
         Image image;
         BufferedImage bufferedimage = (image = aimage[i]) instanceof BufferedImage ? (BufferedImage)image : null;
         if (bufferedimage == null) {
            String s = sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "!T\u0007O\u0004J\u001bH\u0000_\u0010\u001a\u001dW\u0015]\u0011\u001a\u0000C\u0004_T\u001d\u000f\n\t\u001d"
            );
            Object[] aobject = new Object[1];
            boolean flag1 = true;
            aobject[0] = image.toString();
            throw new sprkyja("src", sprraia.spr_u215C__u2031__uFEFF__u2014_/* $VF was: spr⅜‱﻿— */(s, aobject));
         }

         int k = i;
         BufferedImage bufferedimage1 = new BufferedImage(
            bufferedimage.getColorModel(), bufferedimage.copyData(null), bufferedimage.isAlphaPremultiplied(), null
         );
         i++;
         aimage1[k] = bufferedimage1;
      }

      return aimage1;
   }

   public static sprvkja spr_u2512__u233E__uFEFF__u2014_/* $VF was: spr┒⌾﻿— */(sprvkja sprvkja) {
      BufferedImage bufferedimage = new sprunfa(new AffineTransform(), 2).spr_u2504__u201D__uFEFF__u2014_/* $VF was: spr┄”﻿— */(spr_u258B__u233C__uFEFF__u2014_/* $VF was: spr▋⌼﻿— */(sprvkja), null);
      return new sprvkja(bufferedimage, sprvkja.spr_u2518__u2517_/* $VF was: spr┘┗ */());
   }

   public boolean spr_u232C__u233E__uFEFF__u2014_/* $VF was: spr⌬⌾﻿— */(sprooja sprooja, sprbnja sprbnja, int i, int j, int k, int l) {
      if (sprooja != null && sprbnja != null && sprbnja.spr_u233A__u251C_/* $VF was: spr⌺├ */() != null) {
         if (i >= 0 && j >= 0 && i + k <= sprbnja.spr_u222B__u00AC_/* $VF was: spr∫¬ */() && j + l <= sprbnja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) {
            sprooja.spr_u201C_.spr_u253E__u2122_/* $VF was: spr┾™ */(i);
            sprooja.spr_u201C_.spr_u2122__u00A7_/* $VF was: spr™§ */(j);
            sprooja.spr_u201C_.spr_u2504__u00A7_/* $VF was: spr┄§ */(k);
            sprooja.spr_u201C_.spr_u2519__u00A7_/* $VF was: spr┙§ */(l);
            sprooja.spr_u201D_ = i;
            sprooja.spr_u00AE_ = j;
            sprooja.spr_u2018_ = -1;
            byte[] abyte = (byte[])sprbnja.spr_u233A__u251C_/* $VF was: spr⌺├ */().spr_u2542__u2326__uFEFF__u2014_/* $VF was: spr╂⌦﻿— */().spr_u2534__u00AE_/* $VF was: spr┴® */();
            int i1 = j * sprbnja.spr_u25D1__u251B_/* $VF was: spr◑┛ */();
            sprooja sproojax;
            switch (sprbnja.spr_u2582__u2517_/* $VF was: spr▂┗ */()) {
               case 137224:

                  if ((sprbnja.spr_u2446__u2440_/* $VF was: spr⑆⑀ */() & 2048) != 0) {
                     sproojax = sprooja;
                     sprooja.spr_u2026_ = -3;
                     i1 += i * 3 >> 3;
                     break;
                  }
               case 139273:
               default:
                  sproojax = sprooja;
                  sprooja.spr_u2026_ = -(spr_u2536__u233E__uFEFF__u2014_/* $VF was: spr┶⌾﻿— */(sprbnja.spr_u2582__u2517_/* $VF was: spr▂┗ */()) >> 3);
                  i1 -= i * sprooja.spr_u2026_;
                  break;
               case 196865:
                  sproojax = sprooja;
                  sprooja.spr_u2031_ = sprooja.spr_u2020_ = 1;
                  sprooja.spr_u2026_ = 8;
                  i1 += i >> 3;
                  break;
               case 197634:
                  sproojax = sprooja;
                  sprooja.spr_u2020_ = 15;
                  sprooja.spr_u2031_ = 4;
                  sprooja.spr_u2026_ = 2;
                  i1 += i >> 1;
                  break;
               case 198659:
                  sproojax = sprooja;
                  sprooja.spr_u2020_ = 255;
                  sprooja.spr_u2031_ = 8;
                  sprooja.spr_u2026_ = 1;
                  i1 += i;
            }

            byte[] abyte1 = new byte[abyte.length - i1];
            boolean flag = true;
            sproojax.spr_u2019_ = abyte1;
            sprvvja.spr_u2026__u2449__uFEFF__u2014_/* $VF was: spr…⑉﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), i1, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(sprooja.spr_u2019_), 0, abyte.length - i1
            );
            sprooja.spr_u00A9_ = sprbnja;
            return true;
         } else {
            throw new sprquha();
         }
      } else {
         throw new sprquha();
      }
   }

   public sprmqja spr_u2156__u251A_/* $VF was: spr⅖┚ */(int i, int j) {
      if (!this.spr_u25CF__u233C__uFEFF__u2014_/* $VF was: spr●⌼﻿— */(i, j)) {
         throw new sprawja(
            new StringBuilder()
               .insert(0, sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\u0002z\r+"))
               .append(i)
               .append(sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */("X\u001a"))
               .append(j)
               .append(sprefg.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004#@v^w\raH#ClC.CfJbYj[f\rbCg\roHp^#YkLm\rtDgYk\u0002kHjJkY+"))
               .append(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */())
               .append(",")
               .append(this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */())
               .append(")")
               .toString()
         );
      } else if (this.spr_u2524__u25D1_/* $VF was: spr┤◑ */()) {
         throw new spreica(
            sprcoca.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "x\u001dN\u0019[\u0004\u001a\u0006_\u0013S\u001bTTS\u0007\u001a\u0015V\u0006_\u0015^\r\u001a\u0018U\u0017Q\u0011^"
            )
         );
      } else {
         int k;
         if ((k = this.spr_u2582__u2517_/* $VF was: spr▂┗ */()) == 397319) {
            return sprmqja.spr_u251E__u2019__uFEFF__u2014_/* $VF was: spr┞’﻿— */(
               sprzpfa.spr_u222F__u201D__uFEFF__u2014_/* $VF was: spr∯”﻿— */(((short[])this.spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */().getRaster().getDataElements(i, j, null))[0] & 65535)
            );
         } else if (k == 135173) {
            return sprmqja.spr_u251E__u2019__uFEFF__u2014_/* $VF was: spr┞’﻿— */(
               sprzpfa.spr_u257F__u201D__uFEFF__u2014_/* $VF was: spr╿”﻿— */(((short[])this.spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */().getRaster().getDataElements(i, j, null))[0] & 65535)
            );
         } else if (k == 135174) {
            return sprmqja.spr_u251E__u2019__uFEFF__u2014_/* $VF was: spr┞’﻿— */(
               sprzpfa.spr_u2103__u201D__uFEFF__u2014_/* $VF was: spr℃”﻿— */(((short[])this.spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */().getRaster().getDataElements(i, j, null))[0] & 65535)
            );
         } else if (k == 925707) {
            byte[] abyte;
            int l = (abyte = (byte[])this.spr_u203B__u233E__uFEFF__u2014_/* $VF was: spr※⌾﻿— */(i, j, this.spr_u2582__u2517_/* $VF was: spr▂┗ */())
                  .spr_u233A__u251C_/* $VF was: spr⌺├ */()
                  .spr_u2542__u2326__uFEFF__u2014_/* $VF was: spr╂⌦﻿— */()
                  .spr_u2534__u00AE_/* $VF was: spr┴® */())[3]
               & 255;
            float f = 255.0F / l;
            return sprmqja.spr_u251E__u2019__uFEFF__u2014_/* $VF was: spr┞’﻿— */(
               l << 24 | (int)(f * (abyte[2] & 0xFF)) << 16 | (int)(f * (abyte[1] & 0xFF)) << 8 | (int)(f * (abyte[0] & 0xFF))
            );
         } else if (k == 139273) {
            sprmqja sprmqja = this.spr_u253E__u233C__uFEFF__u2014_/* $VF was: spr┾⌼﻿— */(i, j);
            return sprmqja.spr_u251E__u2019__uFEFF__u2014_/* $VF was: spr┞’﻿— */((int)(-16777216L | sprmqja.spr_u2540_/* $VF was: spr╀ */()));
         } else if (sprgmja.spr_u232C__u233A__uFEFF__u2014_/* $VF was: spr⌬⌺﻿— */(k) && k == 198659) {
            return this.spr_u253E__u233C__uFEFF__u2014_/* $VF was: spr┾⌼﻿— */(i, j);
         } else if (k == 197634) {
            sprmqja sprmqjax = this.spr_u253E__u233C__uFEFF__u2014_/* $VF was: spr┾⌼﻿— */(i, j);
            return sprmqja.spr_u251E__u2019__uFEFF__u2014_/* $VF was: spr┞’﻿— */((int)(-16777216L | sprmqjax.spr_u2540_/* $VF was: spr╀ */()));
         } else {
            return this.spr_u253E__u233C__uFEFF__u2014_/* $VF was: spr┾⌼﻿— */(i, j);
         }
      }
   }

   

   public synchronized sprbnja spr_u3020__u233C__uFEFF__u2014_/* $VF was: spr〠⌼﻿— */(sprpeja sprpeja, int i, int j, sprbnja sprbnja) {
      throw new sprrdia();
   }

   

   private static int spr_u2536__u233E__uFEFF__u2014_(int arg0) {
      return sprgmja.spr_u2581__u00AC__uFEFF__u2014_(arg0);
   }

   private static spreen spr_u2155__u233C__uFEFF__u2014_(spreen arg0) {
      if (arg0 == null) {
         throw new sprquha(sprcoca.spr_u2156__u201C_("l\u0015V\u0001_TU\u0012\u001a\u001aO\u0018VTS\u0007\u001a\u001aU\u0000\u001a\u0002[\u0018S\u0010\u001a\u0012U\u0006\u001aSI\u0000H\u0011[\u0019\u001d"));
      } else {
         arg0.spr_u25CF__u2501_(0L);
         return arg0;
      }
   }

   private static String spr_u2022__u233E__uFEFF__u2014_(String arg0) {
      if (arg0 == null) {
         throw new sprkyja(sprefg.spr_u2156__u201C_("{bAvH#Be\r$KjAfCb@f\n#NbCmBw\raH#CvAo"));
      } else {
         return arg0;
      }
   }

   private void spr_u2121__u233C__uFEFF__u2014_(MemoryCacheImageInputStream arg0, sprclja arg1) {
      Object var3 = null;
      spribga var11;
      if ((arg1 == null ? (var11 = spribga.spr_u250C__u2046__uFEFF__u2014_(arg0)) : (var11 = spribga.spr_u2021__u2046__uFEFF__u2014_(arg1))) == null && arg1 == null) {
         throw new sprquha(sprefg.spr_u2156__u201C_("F_qBq\roBbIjCd\reDoH9\rVCpXs]l_wHg\reDoH#Kl_nLw"), sprcoca.spr_u2156__u201C_("S\u001aJ\u0001N"));
      } else if (var11 == null) {
         throw new sprkyja((new StringBuilder()).insert(0, sprefg.spr_u2156__u201C_("J@bJfnlIfN#Zb^#ClY#KlXmI#Kl_#Kl_nLw\u0017#")).append(arg1.toString()).toString());
      } else {
         try {
            var11.spr_u215D__u2020__uFEFF__u2014_(arg0);
            sprvkja var14;
            if (var11.spr_u2525__u2506_().equals(sprclja.spr_u2013__u222F__uFEFF__u2014_()) && arg1 == null) {
               sprwmja var5;
               sprwmja var13;
               for(sprwmja var15 = var5 = var13 = var11.spr_u2501__u2046__uFEFF__u2014_(); var15 != null; var15 = var13 = var11.spr_u233A__u2046__uFEFF__u2014_()) {
                  var5 = var13;
               }

               var14 = this;
               this.spr_u322B__u20E1__u233C__uFEFF__u2014_(var5);
               super.spr_u2153__u233A__uFEFF__u2014_(var5, false);
            } else {
               sprwmja var4;
               sprwmja var10002 = var4 = var11.spr_u2501__u2046__uFEFF__u2014_();
               this.spr_u322B__u20E1__u233C__uFEFF__u2014_(var4);
               super.spr_u2153__u233A__uFEFF__u2014_(var10002, false);

               for(sprwmja var10000 = var4 = var11.spr_u233A__u2046__uFEFF__u2014_(); var10000 != null; var10000 = var4 = var11.spr_u233A__u2046__uFEFF__u2014_()) {
                  super.spr_u2153__u233A__uFEFF__u2014_(var4, true);
               }

               var14 = this;
            }

            var14.spr_u2026_ |= 73728;
         } catch (sprwdda var9) {
            throw var9;
         } finally {
            if (var11 != null) {
               var11.dispose();
            }

         }

      }
   }

   private boolean spr_u25CF__u233C__uFEFF__u2014_(int arg0, int arg1) {
      return this.spr_u2247__u233E__uFEFF__u2014_(arg0, arg1, this.spr_u222B__u00AC_(), this.spr_u2525__uFEFF__u2014_());
   }

   private boolean spr_u2524__u25D1_() {
      return this.spr_u201D_.spr_u2524__u25D1_();
   }

   private void spr_u2539__u233E__uFEFF__u2014_(sprmqja arg0, boolean arg1) {
      sprvkja var3 = new sprvkja(this.spr_u222B__u00AC_(), this.spr_u2525__uFEFF__u2014_(), 2498570);
      BufferedImage var4 = this.spr_u2593__u233A__uFEFF__u2014_();
      BufferedImage var5 = var3.spr_u2593__u233A__uFEFF__u2014_();
      int var6 = var4.getWidth() + var4.getMinX();
      int var7 = var4.getHeight() + var4.getMinY();

      int var8;
      for(int var10000 = var8 = var4.getMinY(); var10000 < var7; var10000 = var8) {
         int var9;
         for(int var11 = var9 = var4.getMinX(); var11 < var6; var11 = var9) {
            int var10 = var4.getRGB(var9, var8);
            if (!sprgmja.spr_u2102__u233A__uFEFF__u2014_(this.spr_u2582__u2517_())) {
               var10 |= -16777216;
            }

            if (var10 != arg0.spr_u2447__u2528_() || arg0.spr_u2026__u00A9_() == 0 && !arg1) {
               var5.setRGB(var9, var8, var10);
            }

            ++var9;
         }

         ++var8;
      }

      this.spr_u2153__u233A__uFEFF__u2014_(var3.spr_u25A0__u2339__uFEFF__u2014_(), false);
   }

   private void spr_u322B__u20E1__u233C__uFEFF__u2014_(sprwmja arg0) {
      if (arg0 != null && arg0.spr_u322C__u20DD__u2539_(sprefg.spr_u2156__u201C_("sD{Hokl_nLw")) != null) {
         this.spr_u2031_ = (Integer)arg0.spr_u322C__u20DD__u2539_(sprcoca.spr_u2156__u201C_("J\u001dB\u0011V2U\u0006W\u0015N"));
      }

   }

   private boolean spr_u2247__u233E__uFEFF__u2014_(int arg0, int arg1, int arg2, int arg3) {
      if (arg0 < 0) {
         return ((0 & 1) != 0);
      } else {
         if (arg0 >= arg2) {
            return ((0 & 1) != 0);
         } else {
            if (arg1 < 0) {
               return ((0 & 1) != 0);
            } else {
               if (arg1 >= arg3) {
                  return ((0 & 1) != 0);
               } else {
                  return ((1 & 1) != 0);
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprbnja spr_u203B__u233E__uFEFF__u2014_(int arg0, int arg1, int arg2) {
      com.spire.presentation.packages.sprpeja recoveredValue1 = new com.spire.presentation.packages.sprpeja((int)(arg0), (int)(arg1), (int)(1), (int)(1));
      com.spire.presentation.packages.sprbnja recoveredValue2 = ((com.spire.presentation.packages.sprvkja)(this)).spr_u2515__u233C__uFEFF__u2014_((com.spire.presentation.packages.sprpeja)(recoveredValue1), (int)(1), (int)(arg2));
      com.spire.presentation.packages.sprbnja recoveredValue3 = recoveredValue2;
      ((com.spire.presentation.packages.sprvkja)(this)).spr_u2326__u2120_((com.spire.presentation.packages.sprbnja)(recoveredValue2));
      return (com.spire.presentation.packages.sprbnja)(recoveredValue3);
   }

   private static java.awt.Image spr_u2013__u233E__uFEFF__u2014_(com.spire.presentation.packages.sprgmja arg0, int arg1, int arg2) {
      if (!(arg0 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue3 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprefg.spr_u2156__u201C_((java.lang.String)(("BqDdDmLo"))))));
         throw recoveredValue3;
      }
      java.lang.Object recoveredValue4 = null;
      java.lang.Object recoveredValue5 = null;
      java.lang.Object recoveredValue6 = null;
      double recoveredValue7 = (double)(arg1);
      int recoveredValue8 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u222B__u00AC_();
      double recoveredValue9 = (double)(recoveredValue8);
      double recoveredValue10 = (recoveredValue7 / recoveredValue9);
      double recoveredValue11 = recoveredValue10;
      double recoveredValue12 = (double)(arg2);
      int recoveredValue13 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u2525__uFEFF__u2014_();
      double recoveredValue14 = (double)(recoveredValue13);
      double recoveredValue15 = (recoveredValue12 / recoveredValue14);
      double recoveredValue16 = recoveredValue15;
      int recoveredValue17 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u222B__u00AC_();
      if (recoveredValue17 != arg1) {
         int recoveredValue18 = 1;
         int recoveredValue19 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u2582__u2517_();
         boolean recoveredValue20 = com.spire.presentation.packages.sprgmja.spr_u232C__u233A__uFEFF__u2014_((int)(recoveredValue19));
         boolean recoveredValue21 = recoveredValue20;
         if (recoveredValue18 == 0) {
            com.spire.presentation.packages.sprwmja recoveredValue22 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u25A0__u2339__uFEFF__u2014_();
            java.awt.Image recoveredValue23 = ((com.spire.presentation.packages.sprwmja)(recoveredValue22)).spr_u25A4__u251A_();
            java.awt.Image recoveredValue24 = recoveredValue23;
            int recoveredValue25 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u222B__u00AC_();
            int recoveredValue26 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u2525__uFEFF__u2014_();
            java.awt.image.BufferedImage recoveredValue27 = com.spire.presentation.packages.sprdvfa.spr_u2594__u201D__uFEFF__u2014_((int)(recoveredValue25), (int)(recoveredValue26), (int)(2498570));
            java.awt.image.BufferedImage recoveredValue28 = recoveredValue27;
            java.awt.Graphics2D recoveredValue29 = ((java.awt.image.BufferedImage)(recoveredValue27)).createGraphics();
            java.awt.Graphics2D recoveredValue30 = recoveredValue29;
            boolean recoveredValue31 = ((java.awt.Graphics2D)(recoveredValue30)).drawImage((java.awt.Image)(recoveredValue24), (int)(0), (int)(0), (java.awt.image.ImageObserver)(null));
            ((java.awt.Graphics2D)(recoveredValue30)).dispose();
            if (recoveredValue18 == 0) {
               return (java.awt.Image)(recoveredValue28);
            } else {
               if (!((recoveredValue21 ? 1 : 0) == 0)) {
                  com.spire.presentation.packages.sprunfa recoveredValue34 = new com.spire.presentation.packages.sprunfa((java.awt.geom.AffineTransform)((java.awt.geom.AffineTransform.getScaleInstance((double)(recoveredValue11), (double)(recoveredValue16)))), (int)(2));
                  java.awt.image.BufferedImage recoveredValue35 = ((com.spire.presentation.packages.sprunfa)(recoveredValue34)).spr_u2504__u201D__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue28), (java.awt.image.BufferedImage)(null));
                  java.awt.image.BufferedImage recoveredValue36 = recoveredValue35;
                  int recoveredValue37 = (recoveredValue11 < 1.0D ? -1 : recoveredValue11 == 1.0D ? 0 : 1);
                  if (recoveredValue37 < 0) {
                     com.spire.presentation.packages.sprvkja recoveredValue40 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue36), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                     com.spire.presentation.packages.sprvkja recoveredValue41 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue40));
                     com.spire.presentation.packages.sprwmja recoveredValue42 = ((com.spire.presentation.packages.sprvkja)(recoveredValue41)).spr_u25A0__u2339__uFEFF__u2014_();
                     java.awt.Image recoveredValue43 = ((com.spire.presentation.packages.sprwmja)(recoveredValue42)).spr_u25A4__u251A_();
                     java.awt.image.BufferedImage recoveredValue44 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue43));
                     java.awt.image.BufferedImage recoveredValue45 = recoveredValue44;
                     return (java.awt.Image)(recoveredValue45);
                  } else {
                     int recoveredValue46 = (recoveredValue16 < 1.0D ? -1 : recoveredValue16 == 1.0D ? 0 : 1);
                     if (recoveredValue46 >= 0) {
                        return (java.awt.Image)(recoveredValue36);
                     } else {
                        com.spire.presentation.packages.sprvkja recoveredValue49 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue36), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                        com.spire.presentation.packages.sprvkja recoveredValue50 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue49));
                        com.spire.presentation.packages.sprwmja recoveredValue51 = ((com.spire.presentation.packages.sprvkja)(recoveredValue50)).spr_u25A0__u2339__uFEFF__u2014_();
                        java.awt.Image recoveredValue52 = ((com.spire.presentation.packages.sprwmja)(recoveredValue51)).spr_u25A4__u251A_();
                        java.awt.image.BufferedImage recoveredValue53 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue52));
                        java.awt.image.BufferedImage recoveredValue54 = recoveredValue53;
                        return (java.awt.Image)(recoveredValue54);
                     }
                  }
               }
               return (java.awt.Image)(recoveredValue28);
            }
         } else {
            if ((recoveredValue21 ? 1 : 0) != 0) {
               com.spire.presentation.packages.sprwmja recoveredValue55 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u25A0__u2339__uFEFF__u2014_();
               java.awt.Image recoveredValue56 = ((com.spire.presentation.packages.sprwmja)(recoveredValue55)).spr_u25A4__u251A_();
               java.awt.Image recoveredValue57 = recoveredValue56;
               int recoveredValue58 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u222B__u00AC_();
               int recoveredValue59 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u2525__uFEFF__u2014_();
               java.awt.image.BufferedImage recoveredValue60 = com.spire.presentation.packages.sprdvfa.spr_u2594__u201D__uFEFF__u2014_((int)(recoveredValue58), (int)(recoveredValue59), (int)(2498570));
               java.awt.image.BufferedImage recoveredValue61 = recoveredValue60;
               java.awt.Graphics2D recoveredValue62 = ((java.awt.image.BufferedImage)(recoveredValue60)).createGraphics();
               java.awt.Graphics2D recoveredValue63 = recoveredValue62;
               boolean recoveredValue64 = ((java.awt.Graphics2D)(recoveredValue63)).drawImage((java.awt.Image)(recoveredValue57), (int)(0), (int)(0), (java.awt.image.ImageObserver)(null));
               ((java.awt.Graphics2D)(recoveredValue63)).dispose();
               if (recoveredValue18 == 0) {
                  return (java.awt.Image)(recoveredValue61);
               } else {
                  if (!((recoveredValue21 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprunfa recoveredValue67 = new com.spire.presentation.packages.sprunfa((java.awt.geom.AffineTransform)((java.awt.geom.AffineTransform.getScaleInstance((double)(recoveredValue11), (double)(recoveredValue16)))), (int)(2));
                     java.awt.image.BufferedImage recoveredValue68 = ((com.spire.presentation.packages.sprunfa)(recoveredValue67)).spr_u2504__u201D__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue61), (java.awt.image.BufferedImage)(null));
                     java.awt.image.BufferedImage recoveredValue69 = recoveredValue68;
                     int recoveredValue70 = (recoveredValue11 < 1.0D ? -1 : recoveredValue11 == 1.0D ? 0 : 1);
                     if (recoveredValue70 < 0) {
                        com.spire.presentation.packages.sprvkja recoveredValue73 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue69), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                        com.spire.presentation.packages.sprvkja recoveredValue74 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue73));
                        com.spire.presentation.packages.sprwmja recoveredValue75 = ((com.spire.presentation.packages.sprvkja)(recoveredValue74)).spr_u25A0__u2339__uFEFF__u2014_();
                        java.awt.Image recoveredValue76 = ((com.spire.presentation.packages.sprwmja)(recoveredValue75)).spr_u25A4__u251A_();
                        java.awt.image.BufferedImage recoveredValue77 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue76));
                        java.awt.image.BufferedImage recoveredValue78 = recoveredValue77;
                        return (java.awt.Image)(recoveredValue78);
                     } else {
                        int recoveredValue79 = (recoveredValue16 < 1.0D ? -1 : recoveredValue16 == 1.0D ? 0 : 1);
                        if (recoveredValue79 >= 0) {
                           return (java.awt.Image)(recoveredValue69);
                        } else {
                           com.spire.presentation.packages.sprvkja recoveredValue82 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue69), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                           com.spire.presentation.packages.sprvkja recoveredValue83 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue82));
                           com.spire.presentation.packages.sprwmja recoveredValue84 = ((com.spire.presentation.packages.sprvkja)(recoveredValue83)).spr_u25A0__u2339__uFEFF__u2014_();
                           java.awt.Image recoveredValue85 = ((com.spire.presentation.packages.sprwmja)(recoveredValue84)).spr_u25A4__u251A_();
                           java.awt.image.BufferedImage recoveredValue86 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue85));
                           java.awt.image.BufferedImage recoveredValue87 = recoveredValue86;
                           return (java.awt.Image)(recoveredValue87);
                        }
                     }
                  }
                  return (java.awt.Image)(recoveredValue61);
               }
            } else {
               com.spire.presentation.packages.sprwmja recoveredValue88 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u25A0__u2339__uFEFF__u2014_();
               java.awt.Image recoveredValue89 = ((com.spire.presentation.packages.sprwmja)(recoveredValue88)).spr_u25A4__u251A_();
               java.awt.Image recoveredValue90 = ((java.awt.Image)(recoveredValue89)).getScaledInstance((int)(arg1), (int)(arg2), (int)(4));
               java.awt.Image recoveredValue91 = recoveredValue90;
               int recoveredValue92 = ((java.awt.Image)(recoveredValue90)).getWidth((java.awt.image.ImageObserver)(null));
               int recoveredValue93 = ((java.awt.Image)(recoveredValue91)).getHeight((java.awt.image.ImageObserver)(null));
               java.awt.image.BufferedImage recoveredValue94 = com.spire.presentation.packages.sprdvfa.spr_u2594__u201D__uFEFF__u2014_((int)(recoveredValue92), (int)(recoveredValue93), (int)(2498570));
               java.awt.image.BufferedImage recoveredValue95 = recoveredValue94;
               java.awt.Graphics2D recoveredValue96 = ((java.awt.image.BufferedImage)(recoveredValue94)).createGraphics();
               java.awt.Graphics2D recoveredValue97 = recoveredValue96;
               boolean recoveredValue98 = ((java.awt.Graphics2D)(recoveredValue97)).drawImage((java.awt.Image)(recoveredValue91), (int)(0), (int)(0), (java.awt.image.ImageObserver)(null));
               ((java.awt.Graphics2D)(recoveredValue97)).dispose();
               if (recoveredValue18 == 0) {
                  return (java.awt.Image)(recoveredValue95);
               } else {
                  if (!((recoveredValue21 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprunfa recoveredValue101 = new com.spire.presentation.packages.sprunfa((java.awt.geom.AffineTransform)((java.awt.geom.AffineTransform.getScaleInstance((double)(recoveredValue11), (double)(recoveredValue16)))), (int)(2));
                     java.awt.image.BufferedImage recoveredValue102 = ((com.spire.presentation.packages.sprunfa)(recoveredValue101)).spr_u2504__u201D__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue95), (java.awt.image.BufferedImage)(null));
                     java.awt.image.BufferedImage recoveredValue103 = recoveredValue102;
                     int recoveredValue104 = (recoveredValue11 < 1.0D ? -1 : recoveredValue11 == 1.0D ? 0 : 1);
                     if (recoveredValue104 < 0) {
                        com.spire.presentation.packages.sprvkja recoveredValue107 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue103), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                        com.spire.presentation.packages.sprvkja recoveredValue108 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue107));
                        com.spire.presentation.packages.sprwmja recoveredValue109 = ((com.spire.presentation.packages.sprvkja)(recoveredValue108)).spr_u25A0__u2339__uFEFF__u2014_();
                        java.awt.Image recoveredValue110 = ((com.spire.presentation.packages.sprwmja)(recoveredValue109)).spr_u25A4__u251A_();
                        java.awt.image.BufferedImage recoveredValue111 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue110));
                        java.awt.image.BufferedImage recoveredValue112 = recoveredValue111;
                        return (java.awt.Image)(recoveredValue112);
                     } else {
                        int recoveredValue113 = (recoveredValue16 < 1.0D ? -1 : recoveredValue16 == 1.0D ? 0 : 1);
                        if (recoveredValue113 >= 0) {
                           return (java.awt.Image)(recoveredValue103);
                        } else {
                           com.spire.presentation.packages.sprvkja recoveredValue116 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue103), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                           com.spire.presentation.packages.sprvkja recoveredValue117 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue116));
                           com.spire.presentation.packages.sprwmja recoveredValue118 = ((com.spire.presentation.packages.sprvkja)(recoveredValue117)).spr_u25A0__u2339__uFEFF__u2014_();
                           java.awt.Image recoveredValue119 = ((com.spire.presentation.packages.sprwmja)(recoveredValue118)).spr_u25A4__u251A_();
                           java.awt.image.BufferedImage recoveredValue120 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue119));
                           java.awt.image.BufferedImage recoveredValue121 = recoveredValue120;
                           return (java.awt.Image)(recoveredValue121);
                        }
                     }
                  }
                  return (java.awt.Image)(recoveredValue95);
               }
            }
         }
      } else {
         int recoveredValue122 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u2525__uFEFF__u2014_();
         if (recoveredValue122 == arg2) {
            int recoveredValue123 = 0;
            int recoveredValue124 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u2582__u2517_();
            boolean recoveredValue125 = com.spire.presentation.packages.sprgmja.spr_u232C__u233A__uFEFF__u2014_((int)(recoveredValue124));
            boolean recoveredValue126 = recoveredValue125;
            if (recoveredValue123 == 0) {
               com.spire.presentation.packages.sprwmja recoveredValue127 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u25A0__u2339__uFEFF__u2014_();
               java.awt.Image recoveredValue128 = ((com.spire.presentation.packages.sprwmja)(recoveredValue127)).spr_u25A4__u251A_();
               java.awt.Image recoveredValue129 = recoveredValue128;
               int recoveredValue130 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u222B__u00AC_();
               int recoveredValue131 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u2525__uFEFF__u2014_();
               java.awt.image.BufferedImage recoveredValue132 = com.spire.presentation.packages.sprdvfa.spr_u2594__u201D__uFEFF__u2014_((int)(recoveredValue130), (int)(recoveredValue131), (int)(2498570));
               java.awt.image.BufferedImage recoveredValue133 = recoveredValue132;
               java.awt.Graphics2D recoveredValue134 = ((java.awt.image.BufferedImage)(recoveredValue132)).createGraphics();
               java.awt.Graphics2D recoveredValue135 = recoveredValue134;
               boolean recoveredValue136 = ((java.awt.Graphics2D)(recoveredValue135)).drawImage((java.awt.Image)(recoveredValue129), (int)(0), (int)(0), (java.awt.image.ImageObserver)(null));
               ((java.awt.Graphics2D)(recoveredValue135)).dispose();
               if (recoveredValue123 == 0) {
                  return (java.awt.Image)(recoveredValue133);
               } else {
                  if (!((recoveredValue126 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprunfa recoveredValue139 = new com.spire.presentation.packages.sprunfa((java.awt.geom.AffineTransform)((java.awt.geom.AffineTransform.getScaleInstance((double)(recoveredValue11), (double)(recoveredValue16)))), (int)(2));
                     java.awt.image.BufferedImage recoveredValue140 = ((com.spire.presentation.packages.sprunfa)(recoveredValue139)).spr_u2504__u201D__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue133), (java.awt.image.BufferedImage)(null));
                     java.awt.image.BufferedImage recoveredValue141 = recoveredValue140;
                     int recoveredValue142 = (recoveredValue11 < 1.0D ? -1 : recoveredValue11 == 1.0D ? 0 : 1);
                     if (recoveredValue142 < 0) {
                        com.spire.presentation.packages.sprvkja recoveredValue145 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue141), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                        com.spire.presentation.packages.sprvkja recoveredValue146 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue145));
                        com.spire.presentation.packages.sprwmja recoveredValue147 = ((com.spire.presentation.packages.sprvkja)(recoveredValue146)).spr_u25A0__u2339__uFEFF__u2014_();
                        java.awt.Image recoveredValue148 = ((com.spire.presentation.packages.sprwmja)(recoveredValue147)).spr_u25A4__u251A_();
                        java.awt.image.BufferedImage recoveredValue149 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue148));
                        java.awt.image.BufferedImage recoveredValue150 = recoveredValue149;
                        return (java.awt.Image)(recoveredValue150);
                     } else {
                        int recoveredValue151 = (recoveredValue16 < 1.0D ? -1 : recoveredValue16 == 1.0D ? 0 : 1);
                        if (recoveredValue151 >= 0) {
                           return (java.awt.Image)(recoveredValue141);
                        } else {
                           com.spire.presentation.packages.sprvkja recoveredValue154 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue141), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                           com.spire.presentation.packages.sprvkja recoveredValue155 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue154));
                           com.spire.presentation.packages.sprwmja recoveredValue156 = ((com.spire.presentation.packages.sprvkja)(recoveredValue155)).spr_u25A0__u2339__uFEFF__u2014_();
                           java.awt.Image recoveredValue157 = ((com.spire.presentation.packages.sprwmja)(recoveredValue156)).spr_u25A4__u251A_();
                           java.awt.image.BufferedImage recoveredValue158 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue157));
                           java.awt.image.BufferedImage recoveredValue159 = recoveredValue158;
                           return (java.awt.Image)(recoveredValue159);
                        }
                     }
                  }
                  return (java.awt.Image)(recoveredValue133);
               }
            } else {
               if ((recoveredValue126 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprwmja recoveredValue160 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u25A0__u2339__uFEFF__u2014_();
                  java.awt.Image recoveredValue161 = ((com.spire.presentation.packages.sprwmja)(recoveredValue160)).spr_u25A4__u251A_();
                  java.awt.Image recoveredValue162 = recoveredValue161;
                  int recoveredValue163 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u222B__u00AC_();
                  int recoveredValue164 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u2525__uFEFF__u2014_();
                  java.awt.image.BufferedImage recoveredValue165 = com.spire.presentation.packages.sprdvfa.spr_u2594__u201D__uFEFF__u2014_((int)(recoveredValue163), (int)(recoveredValue164), (int)(2498570));
                  java.awt.image.BufferedImage recoveredValue166 = recoveredValue165;
                  java.awt.Graphics2D recoveredValue167 = ((java.awt.image.BufferedImage)(recoveredValue165)).createGraphics();
                  java.awt.Graphics2D recoveredValue168 = recoveredValue167;
                  boolean recoveredValue169 = ((java.awt.Graphics2D)(recoveredValue168)).drawImage((java.awt.Image)(recoveredValue162), (int)(0), (int)(0), (java.awt.image.ImageObserver)(null));
                  ((java.awt.Graphics2D)(recoveredValue168)).dispose();
                  if (recoveredValue123 == 0) {
                     return (java.awt.Image)(recoveredValue166);
                  } else {
                     if (!((recoveredValue126 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprunfa recoveredValue172 = new com.spire.presentation.packages.sprunfa((java.awt.geom.AffineTransform)((java.awt.geom.AffineTransform.getScaleInstance((double)(recoveredValue11), (double)(recoveredValue16)))), (int)(2));
                        java.awt.image.BufferedImage recoveredValue173 = ((com.spire.presentation.packages.sprunfa)(recoveredValue172)).spr_u2504__u201D__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue166), (java.awt.image.BufferedImage)(null));
                        java.awt.image.BufferedImage recoveredValue174 = recoveredValue173;
                        int recoveredValue175 = (recoveredValue11 < 1.0D ? -1 : recoveredValue11 == 1.0D ? 0 : 1);
                        if (recoveredValue175 < 0) {
                           com.spire.presentation.packages.sprvkja recoveredValue178 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue174), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                           com.spire.presentation.packages.sprvkja recoveredValue179 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue178));
                           com.spire.presentation.packages.sprwmja recoveredValue180 = ((com.spire.presentation.packages.sprvkja)(recoveredValue179)).spr_u25A0__u2339__uFEFF__u2014_();
                           java.awt.Image recoveredValue181 = ((com.spire.presentation.packages.sprwmja)(recoveredValue180)).spr_u25A4__u251A_();
                           java.awt.image.BufferedImage recoveredValue182 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue181));
                           java.awt.image.BufferedImage recoveredValue183 = recoveredValue182;
                           return (java.awt.Image)(recoveredValue183);
                        } else {
                           int recoveredValue184 = (recoveredValue16 < 1.0D ? -1 : recoveredValue16 == 1.0D ? 0 : 1);
                           if (recoveredValue184 >= 0) {
                              return (java.awt.Image)(recoveredValue174);
                           } else {
                              com.spire.presentation.packages.sprvkja recoveredValue187 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue174), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                              com.spire.presentation.packages.sprvkja recoveredValue188 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue187));
                              com.spire.presentation.packages.sprwmja recoveredValue189 = ((com.spire.presentation.packages.sprvkja)(recoveredValue188)).spr_u25A0__u2339__uFEFF__u2014_();
                              java.awt.Image recoveredValue190 = ((com.spire.presentation.packages.sprwmja)(recoveredValue189)).spr_u25A4__u251A_();
                              java.awt.image.BufferedImage recoveredValue191 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue190));
                              java.awt.image.BufferedImage recoveredValue192 = recoveredValue191;
                              return (java.awt.Image)(recoveredValue192);
                           }
                        }
                     }
                     return (java.awt.Image)(recoveredValue166);
                  }
               } else {
                  com.spire.presentation.packages.sprwmja recoveredValue193 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u25A0__u2339__uFEFF__u2014_();
                  java.awt.Image recoveredValue194 = ((com.spire.presentation.packages.sprwmja)(recoveredValue193)).spr_u25A4__u251A_();
                  java.awt.Image recoveredValue195 = ((java.awt.Image)(recoveredValue194)).getScaledInstance((int)(arg1), (int)(arg2), (int)(4));
                  java.awt.Image recoveredValue196 = recoveredValue195;
                  int recoveredValue197 = ((java.awt.Image)(recoveredValue195)).getWidth((java.awt.image.ImageObserver)(null));
                  int recoveredValue198 = ((java.awt.Image)(recoveredValue196)).getHeight((java.awt.image.ImageObserver)(null));
                  java.awt.image.BufferedImage recoveredValue199 = com.spire.presentation.packages.sprdvfa.spr_u2594__u201D__uFEFF__u2014_((int)(recoveredValue197), (int)(recoveredValue198), (int)(2498570));
                  java.awt.image.BufferedImage recoveredValue200 = recoveredValue199;
                  java.awt.Graphics2D recoveredValue201 = ((java.awt.image.BufferedImage)(recoveredValue199)).createGraphics();
                  java.awt.Graphics2D recoveredValue202 = recoveredValue201;
                  boolean recoveredValue203 = ((java.awt.Graphics2D)(recoveredValue202)).drawImage((java.awt.Image)(recoveredValue196), (int)(0), (int)(0), (java.awt.image.ImageObserver)(null));
                  ((java.awt.Graphics2D)(recoveredValue202)).dispose();
                  if (recoveredValue123 == 0) {
                     return (java.awt.Image)(recoveredValue200);
                  } else {
                     if (!((recoveredValue126 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprunfa recoveredValue206 = new com.spire.presentation.packages.sprunfa((java.awt.geom.AffineTransform)((java.awt.geom.AffineTransform.getScaleInstance((double)(recoveredValue11), (double)(recoveredValue16)))), (int)(2));
                        java.awt.image.BufferedImage recoveredValue207 = ((com.spire.presentation.packages.sprunfa)(recoveredValue206)).spr_u2504__u201D__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue200), (java.awt.image.BufferedImage)(null));
                        java.awt.image.BufferedImage recoveredValue208 = recoveredValue207;
                        int recoveredValue209 = (recoveredValue11 < 1.0D ? -1 : recoveredValue11 == 1.0D ? 0 : 1);
                        if (recoveredValue209 < 0) {
                           com.spire.presentation.packages.sprvkja recoveredValue212 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue208), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                           com.spire.presentation.packages.sprvkja recoveredValue213 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue212));
                           com.spire.presentation.packages.sprwmja recoveredValue214 = ((com.spire.presentation.packages.sprvkja)(recoveredValue213)).spr_u25A0__u2339__uFEFF__u2014_();
                           java.awt.Image recoveredValue215 = ((com.spire.presentation.packages.sprwmja)(recoveredValue214)).spr_u25A4__u251A_();
                           java.awt.image.BufferedImage recoveredValue216 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue215));
                           java.awt.image.BufferedImage recoveredValue217 = recoveredValue216;
                           return (java.awt.Image)(recoveredValue217);
                        } else {
                           int recoveredValue218 = (recoveredValue16 < 1.0D ? -1 : recoveredValue16 == 1.0D ? 0 : 1);
                           if (recoveredValue218 >= 0) {
                              return (java.awt.Image)(recoveredValue208);
                           } else {
                              com.spire.presentation.packages.sprvkja recoveredValue221 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue208), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                              com.spire.presentation.packages.sprvkja recoveredValue222 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue221));
                              com.spire.presentation.packages.sprwmja recoveredValue223 = ((com.spire.presentation.packages.sprvkja)(recoveredValue222)).spr_u25A0__u2339__uFEFF__u2014_();
                              java.awt.Image recoveredValue224 = ((com.spire.presentation.packages.sprwmja)(recoveredValue223)).spr_u25A4__u251A_();
                              java.awt.image.BufferedImage recoveredValue225 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue224));
                              java.awt.image.BufferedImage recoveredValue226 = recoveredValue225;
                              return (java.awt.Image)(recoveredValue226);
                           }
                        }
                     }
                     return (java.awt.Image)(recoveredValue200);
                  }
               }
            }
         } else {
            int recoveredValue227 = 1;
            int recoveredValue228 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u2582__u2517_();
            boolean recoveredValue229 = com.spire.presentation.packages.sprgmja.spr_u232C__u233A__uFEFF__u2014_((int)(recoveredValue228));
            boolean recoveredValue230 = recoveredValue229;
            if (recoveredValue227 == 0) {
               com.spire.presentation.packages.sprwmja recoveredValue231 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u25A0__u2339__uFEFF__u2014_();
               java.awt.Image recoveredValue232 = ((com.spire.presentation.packages.sprwmja)(recoveredValue231)).spr_u25A4__u251A_();
               java.awt.Image recoveredValue233 = recoveredValue232;
               int recoveredValue234 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u222B__u00AC_();
               int recoveredValue235 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u2525__uFEFF__u2014_();
               java.awt.image.BufferedImage recoveredValue236 = com.spire.presentation.packages.sprdvfa.spr_u2594__u201D__uFEFF__u2014_((int)(recoveredValue234), (int)(recoveredValue235), (int)(2498570));
               java.awt.image.BufferedImage recoveredValue237 = recoveredValue236;
               java.awt.Graphics2D recoveredValue238 = ((java.awt.image.BufferedImage)(recoveredValue236)).createGraphics();
               java.awt.Graphics2D recoveredValue239 = recoveredValue238;
               boolean recoveredValue240 = ((java.awt.Graphics2D)(recoveredValue239)).drawImage((java.awt.Image)(recoveredValue233), (int)(0), (int)(0), (java.awt.image.ImageObserver)(null));
               ((java.awt.Graphics2D)(recoveredValue239)).dispose();
               if (recoveredValue227 == 0) {
                  return (java.awt.Image)(recoveredValue237);
               } else {
                  if (!((recoveredValue230 ? 1 : 0) == 0)) {
                     com.spire.presentation.packages.sprunfa recoveredValue243 = new com.spire.presentation.packages.sprunfa((java.awt.geom.AffineTransform)((java.awt.geom.AffineTransform.getScaleInstance((double)(recoveredValue11), (double)(recoveredValue16)))), (int)(2));
                     java.awt.image.BufferedImage recoveredValue244 = ((com.spire.presentation.packages.sprunfa)(recoveredValue243)).spr_u2504__u201D__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue237), (java.awt.image.BufferedImage)(null));
                     java.awt.image.BufferedImage recoveredValue245 = recoveredValue244;
                     int recoveredValue246 = (recoveredValue11 < 1.0D ? -1 : recoveredValue11 == 1.0D ? 0 : 1);
                     if (recoveredValue246 < 0) {
                        com.spire.presentation.packages.sprvkja recoveredValue249 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue245), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                        com.spire.presentation.packages.sprvkja recoveredValue250 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue249));
                        com.spire.presentation.packages.sprwmja recoveredValue251 = ((com.spire.presentation.packages.sprvkja)(recoveredValue250)).spr_u25A0__u2339__uFEFF__u2014_();
                        java.awt.Image recoveredValue252 = ((com.spire.presentation.packages.sprwmja)(recoveredValue251)).spr_u25A4__u251A_();
                        java.awt.image.BufferedImage recoveredValue253 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue252));
                        java.awt.image.BufferedImage recoveredValue254 = recoveredValue253;
                        return (java.awt.Image)(recoveredValue254);
                     } else {
                        int recoveredValue255 = (recoveredValue16 < 1.0D ? -1 : recoveredValue16 == 1.0D ? 0 : 1);
                        if (recoveredValue255 >= 0) {
                           return (java.awt.Image)(recoveredValue245);
                        } else {
                           com.spire.presentation.packages.sprvkja recoveredValue258 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue245), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                           com.spire.presentation.packages.sprvkja recoveredValue259 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue258));
                           com.spire.presentation.packages.sprwmja recoveredValue260 = ((com.spire.presentation.packages.sprvkja)(recoveredValue259)).spr_u25A0__u2339__uFEFF__u2014_();
                           java.awt.Image recoveredValue261 = ((com.spire.presentation.packages.sprwmja)(recoveredValue260)).spr_u25A4__u251A_();
                           java.awt.image.BufferedImage recoveredValue262 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue261));
                           java.awt.image.BufferedImage recoveredValue263 = recoveredValue262;
                           return (java.awt.Image)(recoveredValue263);
                        }
                     }
                  }
                  return (java.awt.Image)(recoveredValue237);
               }
            } else {
               if ((recoveredValue230 ? 1 : 0) != 0) {
                  com.spire.presentation.packages.sprwmja recoveredValue264 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u25A0__u2339__uFEFF__u2014_();
                  java.awt.Image recoveredValue265 = ((com.spire.presentation.packages.sprwmja)(recoveredValue264)).spr_u25A4__u251A_();
                  java.awt.Image recoveredValue266 = recoveredValue265;
                  int recoveredValue267 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u222B__u00AC_();
                  int recoveredValue268 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u2525__uFEFF__u2014_();
                  java.awt.image.BufferedImage recoveredValue269 = com.spire.presentation.packages.sprdvfa.spr_u2594__u201D__uFEFF__u2014_((int)(recoveredValue267), (int)(recoveredValue268), (int)(2498570));
                  java.awt.image.BufferedImage recoveredValue270 = recoveredValue269;
                  java.awt.Graphics2D recoveredValue271 = ((java.awt.image.BufferedImage)(recoveredValue269)).createGraphics();
                  java.awt.Graphics2D recoveredValue272 = recoveredValue271;
                  boolean recoveredValue273 = ((java.awt.Graphics2D)(recoveredValue272)).drawImage((java.awt.Image)(recoveredValue266), (int)(0), (int)(0), (java.awt.image.ImageObserver)(null));
                  ((java.awt.Graphics2D)(recoveredValue272)).dispose();
                  if (recoveredValue227 == 0) {
                     return (java.awt.Image)(recoveredValue270);
                  } else {
                     if (!((recoveredValue230 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprunfa recoveredValue276 = new com.spire.presentation.packages.sprunfa((java.awt.geom.AffineTransform)((java.awt.geom.AffineTransform.getScaleInstance((double)(recoveredValue11), (double)(recoveredValue16)))), (int)(2));
                        java.awt.image.BufferedImage recoveredValue277 = ((com.spire.presentation.packages.sprunfa)(recoveredValue276)).spr_u2504__u201D__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue270), (java.awt.image.BufferedImage)(null));
                        java.awt.image.BufferedImage recoveredValue278 = recoveredValue277;
                        int recoveredValue279 = (recoveredValue11 < 1.0D ? -1 : recoveredValue11 == 1.0D ? 0 : 1);
                        if (recoveredValue279 < 0) {
                           com.spire.presentation.packages.sprvkja recoveredValue282 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue278), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                           com.spire.presentation.packages.sprvkja recoveredValue283 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue282));
                           com.spire.presentation.packages.sprwmja recoveredValue284 = ((com.spire.presentation.packages.sprvkja)(recoveredValue283)).spr_u25A0__u2339__uFEFF__u2014_();
                           java.awt.Image recoveredValue285 = ((com.spire.presentation.packages.sprwmja)(recoveredValue284)).spr_u25A4__u251A_();
                           java.awt.image.BufferedImage recoveredValue286 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue285));
                           java.awt.image.BufferedImage recoveredValue287 = recoveredValue286;
                           return (java.awt.Image)(recoveredValue287);
                        } else {
                           int recoveredValue288 = (recoveredValue16 < 1.0D ? -1 : recoveredValue16 == 1.0D ? 0 : 1);
                           if (recoveredValue288 >= 0) {
                              return (java.awt.Image)(recoveredValue278);
                           } else {
                              com.spire.presentation.packages.sprvkja recoveredValue291 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue278), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                              com.spire.presentation.packages.sprvkja recoveredValue292 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue291));
                              com.spire.presentation.packages.sprwmja recoveredValue293 = ((com.spire.presentation.packages.sprvkja)(recoveredValue292)).spr_u25A0__u2339__uFEFF__u2014_();
                              java.awt.Image recoveredValue294 = ((com.spire.presentation.packages.sprwmja)(recoveredValue293)).spr_u25A4__u251A_();
                              java.awt.image.BufferedImage recoveredValue295 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue294));
                              java.awt.image.BufferedImage recoveredValue296 = recoveredValue295;
                              return (java.awt.Image)(recoveredValue296);
                           }
                        }
                     }
                     return (java.awt.Image)(recoveredValue270);
                  }
               } else {
                  com.spire.presentation.packages.sprwmja recoveredValue297 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u25A0__u2339__uFEFF__u2014_();
                  java.awt.Image recoveredValue298 = ((com.spire.presentation.packages.sprwmja)(recoveredValue297)).spr_u25A4__u251A_();
                  java.awt.Image recoveredValue299 = ((java.awt.Image)(recoveredValue298)).getScaledInstance((int)(arg1), (int)(arg2), (int)(4));
                  java.awt.Image recoveredValue300 = recoveredValue299;
                  int recoveredValue301 = ((java.awt.Image)(recoveredValue299)).getWidth((java.awt.image.ImageObserver)(null));
                  int recoveredValue302 = ((java.awt.Image)(recoveredValue300)).getHeight((java.awt.image.ImageObserver)(null));
                  java.awt.image.BufferedImage recoveredValue303 = com.spire.presentation.packages.sprdvfa.spr_u2594__u201D__uFEFF__u2014_((int)(recoveredValue301), (int)(recoveredValue302), (int)(2498570));
                  java.awt.image.BufferedImage recoveredValue304 = recoveredValue303;
                  java.awt.Graphics2D recoveredValue305 = ((java.awt.image.BufferedImage)(recoveredValue303)).createGraphics();
                  java.awt.Graphics2D recoveredValue306 = recoveredValue305;
                  boolean recoveredValue307 = ((java.awt.Graphics2D)(recoveredValue306)).drawImage((java.awt.Image)(recoveredValue300), (int)(0), (int)(0), (java.awt.image.ImageObserver)(null));
                  ((java.awt.Graphics2D)(recoveredValue306)).dispose();
                  if (recoveredValue227 == 0) {
                     return (java.awt.Image)(recoveredValue304);
                  } else {
                     if (!((recoveredValue230 ? 1 : 0) == 0)) {
                        com.spire.presentation.packages.sprunfa recoveredValue310 = new com.spire.presentation.packages.sprunfa((java.awt.geom.AffineTransform)((java.awt.geom.AffineTransform.getScaleInstance((double)(recoveredValue11), (double)(recoveredValue16)))), (int)(2));
                        java.awt.image.BufferedImage recoveredValue311 = ((com.spire.presentation.packages.sprunfa)(recoveredValue310)).spr_u2504__u201D__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue304), (java.awt.image.BufferedImage)(null));
                        java.awt.image.BufferedImage recoveredValue312 = recoveredValue311;
                        int recoveredValue313 = (recoveredValue11 < 1.0D ? -1 : recoveredValue11 == 1.0D ? 0 : 1);
                        if (recoveredValue313 < 0) {
                           com.spire.presentation.packages.sprvkja recoveredValue316 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue312), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                           com.spire.presentation.packages.sprvkja recoveredValue317 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue316));
                           com.spire.presentation.packages.sprwmja recoveredValue318 = ((com.spire.presentation.packages.sprvkja)(recoveredValue317)).spr_u25A0__u2339__uFEFF__u2014_();
                           java.awt.Image recoveredValue319 = ((com.spire.presentation.packages.sprwmja)(recoveredValue318)).spr_u25A4__u251A_();
                           java.awt.image.BufferedImage recoveredValue320 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue319));
                           java.awt.image.BufferedImage recoveredValue321 = recoveredValue320;
                           return (java.awt.Image)(recoveredValue321);
                        } else {
                           int recoveredValue322 = (recoveredValue16 < 1.0D ? -1 : recoveredValue16 == 1.0D ? 0 : 1);
                           if (recoveredValue322 >= 0) {
                              return (java.awt.Image)(recoveredValue312);
                           } else {
                              com.spire.presentation.packages.sprvkja recoveredValue325 = new com.spire.presentation.packages.sprvkja((java.awt.Image)(recoveredValue312), (com.spire.presentation.packages.sprclja)((com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_())));
                              com.spire.presentation.packages.sprvkja recoveredValue326 = com.spire.presentation.packages.sprqbga.spr_u258E__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprvkja)(recoveredValue325));
                              com.spire.presentation.packages.sprwmja recoveredValue327 = ((com.spire.presentation.packages.sprvkja)(recoveredValue326)).spr_u25A0__u2339__uFEFF__u2014_();
                              java.awt.Image recoveredValue328 = ((com.spire.presentation.packages.sprwmja)(recoveredValue327)).spr_u25A4__u251A_();
                              java.awt.image.BufferedImage recoveredValue329 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue328));
                              java.awt.image.BufferedImage recoveredValue330 = recoveredValue329;
                              return (java.awt.Image)(recoveredValue330);
                           }
                        }
                     }
                     return (java.awt.Image)(recoveredValue304);
                  }
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprwmja spr_u2519__u233C__uFEFF__u2014_(com.spire.presentation.packages.sprgeja arg0, int arg1, com.spire.presentation.packages.sprwmja arg2) {
      java.awt.Image recoveredValue0 = ((com.spire.presentation.packages.sprwmja)(arg2)).spr_u25A4__u251A_();
      java.awt.image.BufferedImage recoveredValue1 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue0));
      java.awt.image.BufferedImage recoveredValue2 = recoveredValue1;
      java.lang.Object recoveredValue3 = null;
      int recoveredValue4 = ((com.spire.presentation.packages.sprvkja)(this)).spr_u2582__u2517_();
      if (recoveredValue4 != arg1) {
         float recoveredValue5 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u222B__u00AC_();
         int recoveredValue6 = (int)(recoveredValue5);
         float recoveredValue7 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2525__uFEFF__u2014_();
         int recoveredValue8 = (int)(recoveredValue7);
         java.awt.image.BufferedImage recoveredValue9 = com.spire.presentation.packages.sprdvfa.spr_u2594__u201D__uFEFF__u2014_((int)(recoveredValue6), (int)(recoveredValue8), (int)(arg1));
         java.awt.image.BufferedImage recoveredValue10 = recoveredValue9;
         java.awt.Graphics2D recoveredValue11 = ((java.awt.image.BufferedImage)(recoveredValue9)).createGraphics();
         java.awt.Graphics2D recoveredValue12 = recoveredValue11;
         tryExitrecoveredValue13: {
   try {
            float recoveredValue14 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2546__uFEFF__u2014_();
            int recoveredValue15 = (int)(recoveredValue14);
            int recoveredValue16 = -(recoveredValue15);
            float recoveredValue17 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u3181_();
            int recoveredValue18 = (int)(recoveredValue17);
            int recoveredValue19 = -(recoveredValue18);
            boolean recoveredValue20 = ((java.awt.Graphics2D)(recoveredValue12)).drawImage((java.awt.Image)(recoveredValue2), (int)(recoveredValue16), (int)(recoveredValue19), (java.awt.image.ImageObserver)(null));
            
            break tryExitrecoveredValue13;
         } catch (java.lang.Throwable recoveredValue22) {
            ((java.awt.Graphics2D)(recoveredValue12)).dispose();
            throw recoveredValue22;
         }
         }
         ((java.awt.Graphics2D)(recoveredValue12)).dispose();
         com.spire.presentation.packages.sprwmja recoveredValue23 = ((com.spire.presentation.packages.sprwmja)(arg2)).spr_u2578__u2509_((boolean)(((0 & 1) != 0)));
         com.spire.presentation.packages.sprwmja recoveredValue24 = recoveredValue23;
         ((com.spire.presentation.packages.sprwmja)(recoveredValue23)).spr_u233C__u233A__uFEFF__u2014_((java.awt.Image)(recoveredValue10));
         return (com.spire.presentation.packages.sprwmja)(recoveredValue23);
      } else {
         float recoveredValue25 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2546__uFEFF__u2014_();
         int recoveredValue26 = (int)(recoveredValue25);
         float recoveredValue27 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u3181_();
         int recoveredValue28 = (int)(recoveredValue27);
         float recoveredValue29 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u222B__u00AC_();
         int recoveredValue30 = (int)(recoveredValue29);
         float recoveredValue31 = ((com.spire.presentation.packages.sprgeja)(arg0)).spr_u2525__uFEFF__u2014_();
         int recoveredValue32 = (int)(recoveredValue31);
         java.awt.image.BufferedImage recoveredValue33 = com.spire.presentation.packages.sprpdga.spr_u232C__u2046__uFEFF__u2014_((java.awt.image.BufferedImage)(recoveredValue2), (int)(recoveredValue26), (int)(recoveredValue28), (int)(recoveredValue30), (int)(recoveredValue32));
         java.awt.image.BufferedImage recoveredValue34 = recoveredValue33;
         com.spire.presentation.packages.sprwmja recoveredValue35 = ((com.spire.presentation.packages.sprwmja)(arg2)).spr_u2578__u2509_((boolean)(((0 & 1) != 0)));
         com.spire.presentation.packages.sprwmja recoveredValue36 = recoveredValue35;
         ((com.spire.presentation.packages.sprwmja)(recoveredValue35)).spr_u233C__u233A__uFEFF__u2014_((java.awt.Image)(recoveredValue34));
         return (com.spire.presentation.packages.sprwmja)(recoveredValue35);
      }
   }


   public sprvkja(java.lang.String arg0, boolean arg1, com.spire.presentation.packages.sprclja arg2) {
      super();
      this.spr_u2031_ = 0;
      this.spr_u203C_ = null;
      com.spire.presentation.packages.sprbhea recoveredValue1 = new com.spire.presentation.packages.sprbhea((com.spire.presentation.packages.sprvkja)(this));
      this.spr_u201D_ = recoveredValue1;
      java.lang.Object recoveredValue2 = null;
      com.spire.presentation.packages.sprgfja recoveredValue20;
      tryExitrecoveredValue3: {
try {
         com.spire.presentation.packages.sprgfja recoveredValue5 = new com.spire.presentation.packages.sprgfja((java.lang.String)(arg0), (int)(3), (int)(1));
         com.spire.presentation.packages.sprgfja recoveredValue6 = recoveredValue5;
         recoveredValue20 = (com.spire.presentation.packages.sprgfja)(recoveredValue6);
         break tryExitrecoveredValue3;
      } catch (com.spire.presentation.packages.spreeja recoveredValue8) {
         com.spire.presentation.packages.sprquha recoveredValue19 = new com.spire.presentation.packages.sprquha((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprcoca.spr_u2156__u201C_((java.lang.String)(("$[\u0006[\u0019_\u0000_\u0006\u001a\u0002[\u0018O\u0011\u001a\u001dITT\u001bNTL\u0015V\u001d^T\u0006"))))))))).append((java.lang.String)(arg0))))).append((java.lang.String)((">")))))).toString())));
         throw recoveredValue19;
      }
      }
      java.io.InputStream recoveredValue28;
      tryExitrecoveredValue21: {
try {
         java.io.InputStream recoveredValue22 = ((com.spire.presentation.packages.sprgfja)(recoveredValue20)).spr_u2541__u2502_();
         java.io.InputStream recoveredValue23 = recoveredValue22;
         javax.imageio.stream.MemoryCacheImageInputStream recoveredValue25 = new javax.imageio.stream.MemoryCacheImageInputStream((java.io.InputStream)(recoveredValue23));
         this.spr_u2121__u233C__uFEFF__u2014_((javax.imageio.stream.MemoryCacheImageInputStream)(recoveredValue25), (com.spire.presentation.packages.sprclja)(arg2));
         recoveredValue28 = (java.io.InputStream)(recoveredValue23);
         break tryExitrecoveredValue21;
      } catch (java.lang.Throwable recoveredValue27) {
         if (recoveredValue20 == null) {
            throw recoveredValue27;
         } else {
            ((com.spire.presentation.packages.sprgfja)(recoveredValue20)).spr_u222C__uFEFF__u2014_();
            throw recoveredValue27;
         }
      }
      }
      if (!(recoveredValue20 == null)) {
         ((com.spire.presentation.packages.sprgfja)(recoveredValue20)).spr_u222C__uFEFF__u2014_();
         return;
      }
      return;
   }

   public sprvkja(com.spire.presentation.packages.spreen arg0, boolean arg1) {
      com.spire.presentation.packages.spreen recoveredValue0 = com.spire.presentation.packages.sprvkja.spr_u2155__u233C__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0));
      this((com.spire.presentation.packages.spreen)(recoveredValue0), (boolean)(arg1), (com.spire.presentation.packages.sprclja)(null));
      return;
   }

   public sprvkja(com.spire.presentation.packages.sprgmja arg0) {
      com.spire.presentation.packages.sprlfja recoveredValue0 = ((com.spire.presentation.packages.sprgmja)(arg0)).spr_u252F__u2013_();
      this((com.spire.presentation.packages.sprgmja)(arg0), (com.spire.presentation.packages.sprlfja)(recoveredValue0));
      return;
   }

   public sprvkja(com.spire.presentation.packages.sprwmja arg0) {
      super();
      this.spr_u2031_ = 0;
      this.spr_u203C_ = null;
      com.spire.presentation.packages.sprbhea recoveredValue1 = new com.spire.presentation.packages.sprbhea((com.spire.presentation.packages.sprvkja)(this));
      this.spr_u201D_ = recoveredValue1;
      super.spr_u2153__u233A__uFEFF__u2014_((com.spire.presentation.packages.sprwmja)(arg0), (boolean)(((0 & 1) != 0)));
      return;
   }

   public sprvkja(com.spire.presentation.packages.spreen arg0, boolean arg1, com.spire.presentation.packages.sprclja arg2) {
      super();
      this.spr_u2031_ = 0;
      this.spr_u203C_ = null;
      com.spire.presentation.packages.sprbhea recoveredValue1 = new com.spire.presentation.packages.sprbhea((com.spire.presentation.packages.sprvkja)(this));
      this.spr_u201D_ = recoveredValue1;
      java.io.InputStream recoveredValue2 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2541__u2502_();
      java.io.InputStream recoveredValue3 = recoveredValue2;
      javax.imageio.stream.MemoryCacheImageInputStream recoveredValue5 = new javax.imageio.stream.MemoryCacheImageInputStream((java.io.InputStream)(recoveredValue3));
      this.spr_u2121__u233C__uFEFF__u2014_((javax.imageio.stream.MemoryCacheImageInputStream)(recoveredValue5), (com.spire.presentation.packages.sprclja)(arg2));
      return;
   }

   public sprvkja(java.lang.String arg0) {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprvkja.spr_u2022__u233E__uFEFF__u2014_((java.lang.String)(arg0));
      this((java.lang.String)(recoveredValue0), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprclja)(null));
      return;
   }

   private sprvkja(java.awt.Image arg0, com.spire.presentation.packages.sprclja arg1, int arg2) {
      this((java.awt.Image)(arg0), (com.spire.presentation.packages.sprclja)(arg1));
      int recoveredValue0 = ((com.spire.presentation.packages.sprvkja)(this)).spr_u2582__u2517_();
      if (!(arg2 == recoveredValue0)) {
         com.spire.presentation.packages.sprrdia recoveredValue4 = new com.spire.presentation.packages.sprrdia((java.lang.String)((com.spire.presentation.packages.sprcoca.spr_u2156__u201C_((java.lang.String)(("7U\u001aL\u0011H\u0000S\u001a]Tj\u001dB\u0011V2U\u0006W\u0015NTS\u0007\u001a\u001aU\u0000\u001a\u001dW\u0004V\u0011W\u0011T\u0000_\u0010\u001a\r_\u0000\u0014"))))));
         throw recoveredValue4;
      }
      return;
   }

   public sprvkja(int arg0, int arg1, int arg2) {
      java.awt.image.BufferedImage recoveredValue0 = com.spire.presentation.packages.sprvkja.spr_u2578__u233E__uFEFF__u2014_((int)(arg0), (int)(arg1), (int)(arg2));
      com.spire.presentation.packages.sprclja recoveredValue1 = com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_();
      super((java.awt.Image)(recoveredValue0), (com.spire.presentation.packages.sprclja)(recoveredValue1));
      this.spr_u2031_ = 0;
      this.spr_u203C_ = null;
      com.spire.presentation.packages.sprbhea recoveredValue3 = new com.spire.presentation.packages.sprbhea((com.spire.presentation.packages.sprvkja)(this));
      this.spr_u201D_ = recoveredValue3;
      this.spr_u2031_ = arg2;
      int[] recoveredValue4 = com.spire.presentation.packages.spryoja.spr_u2540__u233A__uFEFF__u2014_((int)(arg2));
      int[] recoveredValue5 = recoveredValue4;
      int recoveredValue7;
      int recoveredValue8;
      int recoveredValue9;
      int recoveredValue14;
      int recoveredValue15;
      int recoveredValue20;
      int recoveredValue21;
      int recoveredValue26;
      java.awt.image.DirectColorModel recoveredValue27 = new java.awt.image.DirectColorModel((switch (0) { default -> {
         recoveredValue7 = com.spire.presentation.packages.sprgmja.spr_u2581__u00AC__uFEFF__u2014_((int)(arg2));
         recoveredValue8 = recoveredValue5[0];
         recoveredValue9 = recoveredValue5.length;
         joinrecoveredValue10: {
if (recoveredValue9 <= 1) {
         recoveredValue14 = (int)(0);
         break joinrecoveredValue10;
      } else {
         int recoveredValue12 = recoveredValue5[1];
         recoveredValue14 = (int)(recoveredValue12);
         break joinrecoveredValue10;
      }
      }
         recoveredValue15 = recoveredValue5.length;
         joinrecoveredValue16: {
if (recoveredValue15 <= 2) {
         recoveredValue20 = (int)(0);
         break joinrecoveredValue16;
      } else {
         int recoveredValue18 = recoveredValue5[2];
         recoveredValue20 = (int)(recoveredValue18);
         break joinrecoveredValue16;
      }
      }
         recoveredValue21 = recoveredValue5.length;
         joinrecoveredValue22: {
if (recoveredValue21 <= 3) {
         recoveredValue26 = (int)(0);
         break joinrecoveredValue22;
      } else {
         int recoveredValue24 = recoveredValue5[3];
         recoveredValue26 = (int)(recoveredValue24);
         break joinrecoveredValue22;
      }
      }
         yield (int)(recoveredValue7);
      } }), (int)(recoveredValue8), (int)(recoveredValue14), (int)(recoveredValue20), (int)(recoveredValue26));
      this.spr_u203C_ = recoveredValue27;
      return;
   }

   public sprvkja(com.spire.presentation.packages.sprgmja arg0, int arg1, int arg2) {
      java.awt.Image recoveredValue0 = com.spire.presentation.packages.sprvkja.spr_u2013__u233E__uFEFF__u2014_((com.spire.presentation.packages.sprgmja)(arg0), (int)(arg1), (int)(arg2));
      com.spire.presentation.packages.sprclja recoveredValue1 = com.spire.presentation.packages.sprclja.spr_u250A__u233A__uFEFF__u2014_();
      super((java.awt.Image)(recoveredValue0), (com.spire.presentation.packages.sprclja)(recoveredValue1));
      this.spr_u2031_ = 0;
      this.spr_u203C_ = null;
      com.spire.presentation.packages.sprbhea recoveredValue3 = new com.spire.presentation.packages.sprbhea((com.spire.presentation.packages.sprvkja)(this));
      this.spr_u201D_ = recoveredValue3;
      return;
   }

   public sprvkja(com.spire.presentation.packages.spreen arg0) {
      com.spire.presentation.packages.spreen recoveredValue0 = com.spire.presentation.packages.sprvkja.spr_u2155__u233C__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0));
      this((com.spire.presentation.packages.spreen)(recoveredValue0), (boolean)(((0 & 1) != 0)), (com.spire.presentation.packages.sprclja)(null));
      return;
   }

   public sprvkja(com.spire.presentation.packages.sprgmja arg0, com.spire.presentation.packages.sprlfja arg1) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprlfja)(arg1)).spr_u222B__u00AC_();
      int recoveredValue1 = ((com.spire.presentation.packages.sprlfja)(arg1)).spr_u2525__uFEFF__u2014_();
      this((com.spire.presentation.packages.sprgmja)(arg0), (int)(recoveredValue0), (int)(recoveredValue1));
      return;
   }

   public sprvkja(int arg0, int arg1, com.spire.presentation.packages.sprfrja arg2) {
      this((int)(arg0), (int)(arg1), (int)(2498570));
      if (arg2 == null) {
         com.spire.presentation.packages.sprquha recoveredValue1 = new com.spire.presentation.packages.sprquha();
         throw recoveredValue1;
      } else {
         if (arg0 <= 0) {
            com.spire.presentation.packages.sprquha recoveredValue3 = new com.spire.presentation.packages.sprquha();
            throw recoveredValue3;
         } else {
            if (!(arg1 > 0)) {
               com.spire.presentation.packages.sprquha recoveredValue5 = new com.spire.presentation.packages.sprquha();
               throw recoveredValue5;
            }
            com.spire.presentation.packages.sprwmja recoveredValue6 = ((com.spire.presentation.packages.sprvkja)(this)).spr_u25A0__u2339__uFEFF__u2014_();
            float recoveredValue7 = ((com.spire.presentation.packages.sprfrja)(arg2)).spr_u2500__u00B6_();
            ((com.spire.presentation.packages.sprwmja)(recoveredValue6)).spr_u2020__u2542_((float)(recoveredValue7));
            com.spire.presentation.packages.sprwmja recoveredValue8 = ((com.spire.presentation.packages.sprvkja)(this)).spr_u25A0__u2339__uFEFF__u2014_();
            float recoveredValue9 = ((com.spire.presentation.packages.sprfrja)(arg2)).spr_u233A__u00B6_();
            ((com.spire.presentation.packages.sprwmja)(recoveredValue8)).spr_u2122__u2542_((float)(recoveredValue9));
            return;
         }
      }
   }

   public sprvkja(int arg0, int arg1) {
      this((int)(arg0), (int)(arg1), (int)(2498570));
      return;
   }

   public sprvkja(java.lang.String arg0, boolean arg1) {
      java.lang.String recoveredValue0 = com.spire.presentation.packages.sprvkja.spr_u2022__u233E__uFEFF__u2014_((java.lang.String)(arg0));
      this((java.lang.String)(recoveredValue0), (boolean)(arg1), (com.spire.presentation.packages.sprclja)(null));
      return;
   }

   public sprvkja(java.awt.Image arg0, com.spire.presentation.packages.sprclja arg1) {
      super((java.awt.Image)(arg0), (com.spire.presentation.packages.sprclja)(arg1));
      this.spr_u2031_ = 0;
      this.spr_u203C_ = null;
      com.spire.presentation.packages.sprbhea recoveredValue1 = new com.spire.presentation.packages.sprbhea((com.spire.presentation.packages.sprvkja)(this));
      this.spr_u201D_ = recoveredValue1;
      return;
   }

   public sprvkja(com.spire.presentation.packages.sprvfia arg0, java.lang.String arg1) {
      super();
      this.spr_u2031_ = 0;
      this.spr_u203C_ = null;
      com.spire.presentation.packages.sprbhea recoveredValue1 = new com.spire.presentation.packages.sprbhea((com.spire.presentation.packages.sprvkja)(this));
      this.spr_u201D_ = recoveredValue1;
      java.lang.Class recoveredValue2 = ((com.spire.presentation.packages.sprvfia)(arg0)).spr_u21C7__u2503_();
      java.lang.Class recoveredValue3 = recoveredValue2;
      if (!(arg1 != null)) {
         com.spire.presentation.packages.sprquha recoveredValue20 = new com.spire.presentation.packages.sprquha((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprefg.spr_u2156__u201C_((java.lang.String)(("\u007ff^lXqNf\r$"))))))))).append((java.lang.String)(arg1))))).append((java.lang.String)((com.spire.presentation.packages.sprcoca.spr_u2156__u201C_((java.lang.String)(("\u001dTY\u001bO\u0018^TT\u001bNTX\u0011\u001a\u0012U\u0001T\u0010\u001a\u001dTTY\u0018[\u0007IT\u001d"))))))))).append((java.lang.String)((((java.lang.Class)(recoveredValue3)).toString())))))).append((java.lang.String)((com.spire.presentation.packages.sprefg.spr_u2156__u201C_((java.lang.String)(("$"))))))))).toString())));
         throw recoveredValue20;
      }
      java.io.InputStream recoveredValue21 = ((java.lang.Class)(recoveredValue3)).getResourceAsStream((java.lang.String)(arg1));
      java.io.InputStream recoveredValue22 = recoveredValue21;
      java.io.InputStream recoveredValue23 = ((java.lang.Class)(recoveredValue3)).getResourceAsStream((java.lang.String)(arg1));
      java.io.InputStream recoveredValue24 = recoveredValue23;
      if (!(recoveredValue22 != null)) {
         com.spire.presentation.packages.sprquha recoveredValue41 = new com.spire.presentation.packages.sprquha((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprcoca.spr_u2156__u201C_((java.lang.String)(("&_\u0007U\u0001H\u0017_T\u001d"))))))))).append((java.lang.String)(arg1))))).append((java.lang.String)((com.spire.presentation.packages.sprefg.spr_u2156__u201C_((java.lang.String)(("$\r`BvAg\rmBw\raH#KlXmI#Dm\r`Ab^p\r$"))))))))).append((java.lang.String)((((java.lang.Class)(recoveredValue3)).toString())))))).append((java.lang.String)((com.spire.presentation.packages.sprcoca.spr_u2156__u201C_((java.lang.String)(("\u001d"))))))))).toString())));
         throw recoveredValue41;
      }
      javax.imageio.stream.MemoryCacheImageInputStream recoveredValue43 = new javax.imageio.stream.MemoryCacheImageInputStream((java.io.InputStream)(recoveredValue22));
      this.spr_u2121__u233C__uFEFF__u2014_((javax.imageio.stream.MemoryCacheImageInputStream)(recoveredValue43), (com.spire.presentation.packages.sprclja)(null));
      return;
   }
}
