package com.spire.presentation.packages;

import java.awt.image.ImageObserver;

import java.awt.Graphics2D;
import java.awt.Image;
import java.awt.geom.AffineTransform;
import java.awt.image.AffineTransformOp;
import java.awt.image.BufferedImage;
import java.awt.image.ColorModel;
import java.awt.image.IndexColorModel;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.imageio.ImageIO;
import javax.imageio.stream.ImageInputStream;
import javax.imageio.stream.ImageOutputStream;
import javax.imageio.stream.MemoryCacheImageOutputStream;

public abstract class sprgmja implements sprxt, sprkq {
   private spribga spr_u2019_;
   public boolean spr_u00B6_;
   private spreen spr_u201C_;
   private final sprmnja spr_u2018_ = new sprmnja();
   private Object spr_u2020_;
   public int spr_u2026_ = 0;
   private ImageOutputStream spr_u203C_;
   public byte[] spr_u201D_;
   public int spr_u2031_;

   public static ImageInputStream spr_u2508__u233A__uFEFF__u2014_/* $VF was: spr┈⌺﻿— */(InputStream inputstream) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      byte[] abyte2 = new byte[10240];
      boolean flag = true;
      byte[] abyte = abyte2;
      int i = 0;
      InputStream inputstream1 = inputstream;

      while ((i = inputstream1.read(abyte)) >= 0) {
         inputstream1 = inputstream;
         bytearrayoutputstream.write(abyte, 0, i);
      }

      bytearrayoutputstream.close();
      byte[] abyte1 = bytearrayoutputstream.toByteArray();
      Object object = null;
      return ImageIO.createImageInputStream(new ByteArrayInputStream(abyte1));
   }

   public sprqmja spr_u2547__u233A__uFEFF__u2014_/* $VF was: spr╇⌺﻿— */(int i) {
      throw new sprrdia();
   }

   public static boolean spr_u2506__u233A__uFEFF__u2014_/* $VF was: spr┆⌺﻿— */(int i) {
      return (i & 1048576) != 0;
   }

   public static int spr_u2122__u2339__uFEFF__u2014_/* $VF was: spr™⌹﻿— */(int i, int j) {
      switch (i) {
         case 0:
         case 4:
         default:
            return 0;
         case 1:

            return j == 24 ? 137224 : 139273;
         case 2:
         case 6:
            return 2498570;
         case 3:
         case 7:
            return 925707;
         case 5:
            return 137224;
         case 8:
            return 135174;
         case 9:
            return 135173;
         case 10:
         case 13:
            return 198659;
         case 11:
            return 1052676;
         case 12:
            if (j == 1) {
               return 196865;
            } else {
               return j == 8 ? 198659 : 197634;
            }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2592__u2339__uFEFF__u2014_/* $VF was: spr▒⌹﻿— */(String s, sprclja sprclja) {
      sprgfja sprgfja = new sprgfja(s, 2);

      try {
         this.spr_u2339__u233A__uFEFF__u2014_/* $VF was: spr⌹⌺﻿— */(sprgfja, sprclja);
      } catch (Throwable throwable) {
         sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         throw throwable;
      }

      sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
   }

   public abstract void spr_u2326__u233A__uFEFF__u2014_/* $VF was: spr⌦⌺﻿— */(ImageOutputStream imageoutputstream, spribga spribga, sprctja sprctja, spreen spreen);

   public int[] spr_u253B__u233A__uFEFF__u2014_/* $VF was: spr┻⌺﻿— */() {
      throw new sprrdia();
   }

   public void spr_u257A__u2502_/* $VF was: spr╺│ */(boolean i) {
   }

   public sprgeja spr_u25A8__u2339__uFEFF__u2014_/* $VF was: spr▨⌹﻿— */(sprtnca<Integer> sprtnca) {
      sprtnca.spr_u2031_ = (Integer)2;
      return new sprgeja(0.0F, 0.0F, this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public void spr_u2539__u233A__uFEFF__u2014_/* $VF was: spr┹⌺﻿— */(int i) {
      this.spr_u2031_ = i;
   }

   @Override
   public void dispose() {
      if (this.spr_u201D_ == null) {
         this.spr_u2018_.spr_u222D_/* $VF was: spr∭ */();
      }
   }

   public void spr_u215F__u2517_/* $VF was: spr⅟┗ */(float f, float f1) {
      if (!(f <= 0.0F) && !(f1 <= 0.0F) && !Float.valueOf(f).isNaN() && !Float.valueOf(f1).isNaN()) {
         this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u2020__u2542_/* $VF was: spr†╂ */(f);
         this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u2122__u2542_/* $VF was: spr™╂ */(f1);
         this.spr_u2026_ |= 4096;
      } else {
         throw new sprquha(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\n<(<78.8(}3.z35)z+;139"));
      }
   }

   public static sprgmja spr_u250F__u233A__uFEFF__u2014_/* $VF was: spr┏⌺﻿— */(String s, boolean i) {
      if (!sprbhja.spr_u2547__u2516_/* $VF was: spr╇┖ */(s)) {
         throw new spreeja(s);
      } else {
         return new sprvkja(s, (boolean)i);
      }
   }

   public sprlfja spr_u252F__u2013_/* $VF was: spr┯– */() {
      return new sprlfja(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public sprcmja spr_u2579__u2512_/* $VF was: spr╹┒ */() {
      if (!(this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u25A4__u251A_/* $VF was: spr▤┚ */() instanceof BufferedImage)) {
         throw new sprrdia(sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("x/[8\u00173V2C$EaQ.E,V5DaV3RaD4G1X3C$S"));
      } else {
         ColorModel colormodel;
         if ((colormodel = ((BufferedImage)this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u25A4__u251A_/* $VF was: spr▤┚ */()).getColorModel()) instanceof IndexColorModel) {
            return this.spr_u2550__u233A__uFEFF__u2014_/* $VF was: spr═⌺﻿— */((IndexColorModel)colormodel);
         } else {
            return this.spr_u2582__u2517_/* $VF was: spr▂┗ */() == 198659 ? sprcmja.spr_u258C__u233B__uFEFF__u2014_/* $VF was: spr▌⌻﻿— */(256) : sprcmja.spr_u2122__u233B__uFEFF__u2014_/* $VF was: spr™⌻﻿— */();
         }
      }
   }

   public static boolean spr_u2504__u00AC__uFEFF__u2014_/* $VF was: spr┄¬﻿— */(int i) {
      return (i & 524288) != 0;
   }

   public BufferedImage spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */() {
      return (BufferedImage)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u25A4__u251A_/* $VF was: spr▤┚ */();
   }

   public void spr_u2042__u00AC_/* $VF was: spr⁂¬ */(String s) {
      this.spr_u2592__u2339__uFEFF__u2014_/* $VF was: spr▒⌹﻿— */(s, this.spr_u2518__u2517_/* $VF was: spr┘┗ */());
   }

   public void spr_u25A4__u00AE__uFEFF__u2014_/* $VF was: spr▤®﻿— */(int i) {
      if (!(this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u25A4__u251A_/* $VF was: spr▤┚ */() instanceof BufferedImage)) {
         throw new sprrdia(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001241#}(<))?/z;5/7<..z<(8z./-*2()?9"));
      }

      AffineTransform affinetransform;
      switch (i) {
         case 0:
            return;
         case 1:
            (affinetransform = AffineTransform.getRotateInstance(Math.PI / 2)).translate(0.0, -this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
            break;
         case 2:
            (affinetransform = AffineTransform.getScaleInstance(-1.0, -1.0)).translate(-this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), -this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
            break;
         case 3:
            (affinetransform = AffineTransform.getRotateInstance(-Math.PI / 2)).translate(-this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), 0.0);
            break;
         case 4:
            (affinetransform = AffineTransform.getScaleInstance(-1.0, 1.0)).translate(-this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), 0.0);
            break;
         case 5:
            (affinetransform = AffineTransform.getRotateInstance(Math.PI / 2)).scale(1.0, -1.0);
            break;
         case 6:
            (affinetransform = AffineTransform.getScaleInstance(1.0, -1.0)).translate(0.0, -this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
            break;
         case 7:
            affinetransform = AffineTransform.getRotateInstance(Math.PI / 2);
            affinetransform.scale(-1.0, 1.0);
            affinetransform.translate(-this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), -this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
            break;
         default:
            throw new sprquha();
      }

      sprunfa sprunfa = new sprunfa(affinetransform, 2);
      this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */()
         .spr_u233C__u233A__uFEFF__u2014_/* $VF was: spr⌼⌺﻿— */(
            sprunfa.spr_u2504__u201D__uFEFF__u2014_/* $VF was: spr┄”﻿— */((BufferedImage)this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u25A4__u251A_/* $VF was: spr▤┚ */(), null)
         );
   }

   public static sprgmja spr_u222E__u2507_/* $VF was: spr∮┇ */(String s) {
      if (s == null) {
         throw new sprkyja();
      } else if (s.length() == 0) {
         throw new sprquha();
      } else if (!sprbhja.spr_u2547__u2516_/* $VF was: spr╇┖ */(s)) {
         throw new spreeja();
      } else {
         return new sprvkja(s);
      }
   }

   public byte[] spr_u21AE__u233A__uFEFF__u2014_/* $VF was: spr↮⌺﻿— */(String s) {
      byte[] abyte = null;
      s = s.toUpperCase();
      if (this.spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */() != null && !s.equals(sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000bg\u0004p"))) {
         ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();

         try {
            ImageIO.write(this.spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */(), s, bytearrayoutputstream);
            abyte = bytearrayoutputstream.toByteArray();
            bytearrayoutputstream.close();
            return abyte;
         } catch (IOException ioexception) {
            ioexception.printStackTrace();
            return abyte;
         } catch (Exception exception) {
            exception.printStackTrace();
         }
      }

      return abyte;
   }

   // $VF: Handled exception range with multiple entry points by splitting it
   // $VF: Duplicated exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u233E__u2517_/* $VF was: spr⌾┗ */(sprctja sprctja) {
      if (sprctja == null) {
         throw new sprquha(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r;/;0?)?/z4)}42.},<64>s"), sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("R/T.S$E\u0011V3V,D"));
      }

      if (this.spr_u00B6_) {
         boolean flag = this.spr_u2595__u2339__uFEFF__u2014_/* $VF was: spr▕⌹﻿— */(sprctja);

         boolean flag1;
         try {
            if (flag) {
               flag1 = flag;
               this.spr_u2019_.spr_u2121__u2046__uFEFF__u2014_/* $VF was: spr℡⁆﻿— */();
            } else {
               if (!this.spr_u2581__u233A__uFEFF__u2014_/* $VF was: spr▁⌺﻿— */(this.spr_u2019_, sprctja)) {
                  throw new sprquha(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\r;/;0?)?/z4)}42.},<64>s"), sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("R/T.S$E\u0011V3V,D"));
               }

               sprwmja sprwmja = this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */();
               this.spr_u224C__u233A__uFEFF__u2014_/* $VF was: spr≌⌺﻿— */(sprctja, sprwmja);
               this.spr_u2019_.spr_u00A9__u2046__uFEFF__u2014_/* $VF was: spr©⁆﻿— */(sprwmja);
               flag1 = flag;
            }
         } catch (Throwable throwable) {
            if (flag) {
               this.spr_u2019_.spr_u2538__u2046__uFEFF__u2014_/* $VF was: spr┸⁆﻿— */(false);
               this.spr_u2019_.dispose();
               this.spr_u2019_ = null;
               if (this.spr_u203C_ != null) {
                  label105: {
                     try {
                        this.spr_u203C_.flush();
                        this.spr_u203C_.close();
                        this.spr_u203C_ = null;
                     } catch (IOException ioexception) {
                        try {
                           break label105;
                        } catch (sprwdda sprwdda) {
                           throw throwable;
                        }
                     }

                  }

                  try {
                     this.spr_u201C_.spr_u222D__u00AE_/* $VF was: spr∭® */();
                     this.spr_u201C_ = null;
                  } catch (sprwdda sprwddax) {
                     throw throwable;
                  }

                  throw throwable;
               }
            }

            throw throwable;
         }

         if (flag1) {
            this.spr_u2019_.spr_u2538__u2046__uFEFF__u2014_/* $VF was: spr┸⁆﻿— */(false);
            this.spr_u2019_.dispose();
            this.spr_u2019_ = null;
            if (this.spr_u203C_ != null) {
               label115: {
                  try {
                     this.spr_u203C_.flush();
                     this.spr_u203C_.close();
                     this.spr_u203C_ = null;
                  } catch (IOException ioexception1) {
                     try {
                        break label115;
                     } catch (sprwdda sprwddaxx) {
                        return;
                     }
                  }

               }

               try {
                  this.spr_u201C_.spr_u222D__u00AE_/* $VF was: spr∭® */();
                  this.spr_u201C_ = null;
                  return;
               } catch (sprwdda sprwddaxxx) {
                  return;
               }
            }
         }
      } else {
         throw new spreica(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000e;+?}78.559z.22/1>}88z>;168>}88<2(8"));
      }
   }

   public int spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() {
      return this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u25A4__u251A_/* $VF was: spr▤┚ */().getHeight(null);
   }

   @Override
   public abstract Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */();

   public void spr_u2510__u233A__uFEFF__u2014_/* $VF was: spr┐⌺﻿— */() {
   }

   public sprgmja(Image image) {
      this(image, sprclja.spr_u250A__u233A__uFEFF__u2014_/* $VF was: spr┊⌺﻿— */());
   }

   public sprgmja() {
      this.spr_u00B6_ = false;
      this.spr_u2019_ = null;
      this.spr_u203C_ = null;
      this.spr_u201C_ = null;
      this.spr_u201D_ = null;
   }

   public static sprgmja spr_u21C7__u201C_/* $VF was: spr⇇“ */(spreen spreen) {
      Object object = null;

      try {
         return new sprvkja(spreen);
      } catch (Exception exception) {
         spreen.spr_u2509__u2502_/* $VF was: spr┉│ */(0L, 0);
         return new sprznja(spreen);
      }
   }

   public static sprgmja spr_u2524__u2328_/* $VF was: spr┤⌨ */(byte[] abyte) {
      try {
         return sprvkja.spr_u257C__u233E__uFEFF__u2014_/* $VF was: spr╼⌾﻿— */(ImageIO.read(new ByteArrayInputStream(abyte)));
      } catch (Exception exception) {
         return spr_u21C7__u201C_/* $VF was: spr⇇“ */(new sprpdja(abyte));
      }
   }

   public sprlzia[] spr_u2449__u233A__uFEFF__u2014_/* $VF was: spr⑉⌺﻿— */() {
      sprlzia[] asprlzia = new sprlzia[1];
      boolean flag = true;
      asprlzia[0] = this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u2526_/* $VF was: spr┦ */().spr_u2590__u2157_/* $VF was: spr▐⅗ */();
      return asprlzia;
   }

   public static boolean spr_u232C__u233A__uFEFF__u2014_/* $VF was: spr⌬⌺﻿— */(int i) {
      return (i & 65536) != 0;
   }

   public sprclja spr_u2518__u2517_/* $VF was: spr┘┗ */() {
      return this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u2525__u2506_/* $VF was: spr┥┆ */();
   }

   public int spr_u2155__u2339__uFEFF__u2014_/* $VF was: spr⅕⌹﻿— */(sprauja sprauja) {
      this.spr_u254B__u2339__uFEFF__u2014_/* $VF was: spr╋⌹﻿— */(sprauja);
      return this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */();
   }

   public byte[] spr_u257E__u2339__uFEFF__u2014_/* $VF was: spr╾⌹﻿— */() {
      return this.spr_u201D_;
   }

   public sprqmja[] spr_u2103__u2339__uFEFF__u2014_/* $VF was: spr℃⌹﻿— */() {
      throw new sprrdia();
   }

   public static sprgmja spr_u258D__u2339__uFEFF__u2014_/* $VF was: spr▍⌹﻿— */(spreen spreen, boolean i) {
      return new sprvkja(spreen, (boolean)i);
   }

   public sprphja spr_u322E__u20DE__u2339__uFEFF__u2014_/* $VF was: spr㈮⃞⌹﻿— */() {
      return new sprphja(this.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */());
   }

   public void spr_u2551__u233A__uFEFF__u2014_/* $VF was: spr║⌺﻿— */(String s, sprpnja sprpnja, sprctja sprctja) {
      sprgfja sprgfja = new sprgfja(s, 2);
      this.spr_u2553__u233A__uFEFF__u2014_/* $VF was: spr╓⌺﻿— */(sprgfja, sprpnja, sprctja);
      if (!this.spr_u00B6_) {
         sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
      }
   }

   public sprgmja spr_u2513__u233A__uFEFF__u2014_/* $VF was: spr┓⌺﻿— */(int i) {
      AffineTransform affinetransform = AffineTransform.getScaleInstance(1.0 / i, 1.0 / i);
      AffineTransformOp affinetransformop = new AffineTransformOp(affinetransform, null);
      int j = this.spr_u222B__u00AC_/* $VF was: spr∫¬ */() / i;
      int k = this.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */() / i;
      BufferedImage bufferedimage;
      int l;
      if ((l = (bufferedimage = this.spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */()).getType()) == 0) {
         l = 2;
      }

      BufferedImage bufferedimage1;
      BufferedImage bufferedimage2 = bufferedimage1 = new BufferedImage(j, k, l);
      affinetransformop.filter(bufferedimage, bufferedimage1);
      return spr_u3028__u2339__uFEFF__u2014_/* $VF was: spr〨⌹﻿— */(bufferedimage2, this.spr_u2518__u2517_/* $VF was: spr┘┗ */(), this.spr_u25A1__u233A__uFEFF__u2014_/* $VF was: spr□⌺﻿— */());
   }

   public static int spr_u2581__u00AC__uFEFF__u2014_/* $VF was: spr▁¬﻿— */(int i) {
      return (i & 0xFF00) > 0 ? i >> 8 & 0xFF : 0;
   }

   public float spr_u2026__u2513_/* $VF was: spr…┓ */() {
      return this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u2026__u2513_/* $VF was: spr…┓ */() <= 1.0F
         ? sprqbga.spr_u322E__u20DE__u2046__uFEFF__u2014_/* $VF was: spr㈮⃞⁆﻿— */()
         : this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u2026__u2513_/* $VF was: spr…┓ */();
   }

   public void spr_u2153__u233A__uFEFF__u2014_/* $VF was: spr⅓⌺﻿— */(sprwmja sprwmja, boolean i) {
      if (!i) {
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u222D_/* $VF was: spr∭ */();
      }

      this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2500__u233A__uFEFF__u2014_/* $VF was: spr─⌺﻿— */(sprwmja);
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void spr_u2553__u233A__uFEFF__u2014_(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.sprpnja arg1, com.spire.presentation.packages.sprctja arg2) {
      if (!(arg1 != null)) {
         com.spire.presentation.packages.sprkyja recoveredValue4 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprvoy.spr_u2156__u201C_((java.lang.String)(("84>59?/"))))), (java.lang.String)(("Value cannot be null.")));
         throw recoveredValue4;
      }
      boolean recoveredValue5 = this.spr_u2476__u233A__uFEFF__u2014_((com.spire.presentation.packages.sprctja)(arg2));
      ((com.spire.presentation.packages.sprgmja)(this)).spr_u00B6_ = recoveredValue5;
      com.spire.presentation.packages.sprlzia recoveredValue6 = ((com.spire.presentation.packages.sprpnja)(arg1)).spr_u2022__u251F_();
      com.spire.presentation.packages.sprlzia recoveredValue7 = ((com.spire.presentation.packages.sprlzia)(recoveredValue6)).spr_u215C__u2530_();
      com.spire.presentation.packages.spribga recoveredValue8 = com.spire.presentation.packages.spribga.spr_u254B__u2020__uFEFF__u2014_((com.spire.presentation.packages.sprlzia)(recoveredValue7));
      com.spire.presentation.packages.spribga recoveredValue9 = recoveredValue8;
      boolean recoveredValue10 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u00B6_;
      ((com.spire.presentation.packages.spribga)(recoveredValue8)).spr_u2538__u2046__uFEFF__u2014_((boolean)(recoveredValue10));
      java.io.OutputStream recoveredValue29;
      javax.imageio.stream.MemoryCacheImageOutputStream recoveredValue30;
      java.io.OutputStream recoveredValue31;
      javax.imageio.stream.MemoryCacheImageOutputStream recoveredValue32;
      tryExitrecoveredValue11: {
tryExitrecoveredValue12: {
try {
         java.io.OutputStream recoveredValue13 = ((com.spire.presentation.packages.spreen)(arg0)).spr_u2593__u2502_();
         java.io.OutputStream recoveredValue14 = recoveredValue13;
         javax.imageio.stream.MemoryCacheImageOutputStream recoveredValue16 = new javax.imageio.stream.MemoryCacheImageOutputStream((java.io.OutputStream)(recoveredValue14));
         javax.imageio.stream.MemoryCacheImageOutputStream recoveredValue17 = recoveredValue16;
         ((com.spire.presentation.packages.sprgmja)(this)).spr_u2326__u233A__uFEFF__u2014_((javax.imageio.stream.ImageOutputStream)(recoveredValue17), (com.spire.presentation.packages.spribga)(recoveredValue9), (com.spire.presentation.packages.sprctja)(arg2), (com.spire.presentation.packages.spreen)(arg0));
         boolean recoveredValue18 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u00B6_;
         if ((recoveredValue18 ? 1 : 0) != 0) {
            ((com.spire.presentation.packages.sprgmja)(this)).spr_u203C_ = recoveredValue17;
            recoveredValue29 = (java.io.OutputStream)(recoveredValue14);
recoveredValue30 = (javax.imageio.stream.MemoryCacheImageOutputStream)(recoveredValue17);
            break tryExitrecoveredValue11;
         } else {
            ((javax.imageio.stream.MemoryCacheImageOutputStream)(recoveredValue17)).flush();
            ((com.spire.presentation.packages.spreen)(arg0)).spr_u222D__u00AE_();
            recoveredValue31 = (java.io.OutputStream)(recoveredValue14);
recoveredValue32 = (javax.imageio.stream.MemoryCacheImageOutputStream)(recoveredValue17);
            break tryExitrecoveredValue12;
         }
      } catch (java.io.IOException recoveredValue21) {
         try {
            com.spire.presentation.packages.sprwdda recoveredValue24 = new com.spire.presentation.packages.sprwdda((java.lang.String)((((java.io.IOException)(recoveredValue21)).getMessage())), (java.lang.Throwable)(recoveredValue21));
            throw recoveredValue24;
         } catch (java.lang.Throwable recoveredValue25) {
            boolean recoveredValue26 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u00B6_;
            if ((recoveredValue26 ? 1 : 0) != 0) {
               ((com.spire.presentation.packages.sprgmja)(this)).spr_u2019_ = recoveredValue9;
               ((com.spire.presentation.packages.sprgmja)(this)).spr_u201C_ = arg0;
               throw recoveredValue25;
            } else {
               ((com.spire.presentation.packages.spribga)(recoveredValue9)).dispose();
               throw recoveredValue25;
            }
         }
      } catch (java.lang.Throwable recoveredValue27) {
         boolean recoveredValue28 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u00B6_;
         if ((recoveredValue28 ? 1 : 0) != 0) {
            ((com.spire.presentation.packages.sprgmja)(this)).spr_u2019_ = recoveredValue9;
            ((com.spire.presentation.packages.sprgmja)(this)).spr_u201C_ = arg0;
            throw recoveredValue27;
         } else {
            ((com.spire.presentation.packages.spribga)(recoveredValue9)).dispose();
            throw recoveredValue27;
         }
      }
      }
      boolean recoveredValue33 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u00B6_;
      if (!((recoveredValue33 ? 1 : 0) != 0)) {
         ((com.spire.presentation.packages.spribga)(recoveredValue9)).dispose();
         return;
      }
      ((com.spire.presentation.packages.sprgmja)(this)).spr_u2019_ = recoveredValue9;
      ((com.spire.presentation.packages.sprgmja)(this)).spr_u201C_ = arg0;
      return;

      }
      boolean recoveredValue34 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u00B6_;
      if (!((recoveredValue34 ? 1 : 0) != 0)) {
         ((com.spire.presentation.packages.spribga)(recoveredValue9)).dispose();
         return;
      }
      ((com.spire.presentation.packages.sprgmja)(this)).spr_u2019_ = recoveredValue9;
      ((com.spire.presentation.packages.sprgmja)(this)).spr_u201C_ = arg0;
      return;

   }

   public void spr_u2551__u2339__uFEFF__u2014_/* $VF was: spr║⌹﻿— */(sprgmja sprgmja, sprctja sprctja) {
      if (sprgmja == null) {
         throw new sprkyja("image");
      }

      if (sprctja == null) {
         throw new sprquha(sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("g E Z$C$Ea^2\u0017/X5\u00177V-^%\u0019"), sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("84>59?/\n<(<7."));
      }

      if (this.spr_u00B6_) {
         if (this.spr_u2581__u233A__uFEFF__u2014_/* $VF was: spr▁⌺﻿— */(this.spr_u2019_, sprctja)) {
            sprmnja sprmnja;
            if ((sprmnja = sprgmja.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()) != null && sprmnja.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
               sprwmja sprwmja = sprmnja.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */();
               this.spr_u224C__u233A__uFEFF__u2014_/* $VF was: spr≌⌺﻿— */(sprctja, sprwmja);
               this.spr_u2019_.spr_u00A9__u2046__uFEFF__u2014_/* $VF was: spr©⁆﻿— */(sprwmja);
            }
         } else {
            throw new sprquha(sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("g E Z$C$Ea^2\u0017/X5\u00177V-^%\u0019"), sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("84>59?/\n<(<7."));
         }
      } else {
         throw new spreica(sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("d A$\u0017,R5_.SaD)X4[%\u0017#RaT [-R%\u0017#R'X3R"));
      }
   }

   public static InputStream spr_u25D0__u2339__uFEFF__u2014_/* $VF was: spr◐⌹﻿— */(ImageInputStream imageinputstream) throws IOException {
      ByteArrayOutputStream bytearrayoutputstream = new ByteArrayOutputStream();
      byte[] abyte2 = new byte[10240];
      boolean flag = true;
      byte[] abyte = abyte2;
      int i = 0;
      ImageInputStream imageinputstream1 = imageinputstream;

      while ((i = imageinputstream1.read(abyte)) >= 0) {
         imageinputstream1 = imageinputstream;
         bytearrayoutputstream.write(abyte, 0, i);
      }

      bytearrayoutputstream.close();
      byte[] abyte1 = bytearrayoutputstream.toByteArray();
      Object object = null;
      return new ByteArrayInputStream(abyte1);
   }

   public static int spr_u2538__u233A__uFEFF__u2014_/* $VF was: spr┸⌺﻿— */(int i) {
      switch (i) {
         case 135173:

            return 9;
         case 135174:
            return 8;
         case 137224:
            return 5;
         case 139273:
            return 1;
         case 196865:
         case 197634:
            return 12;
         case 198659:
            return 13;
         case 397319:
         case 1060876:
         case 1851406:
         case 3424269:
         default:
            return 2;
         case 925707:
            return 7;
         case 1052676:
            return 11;
         case 2498570:
            return 6;
      }
   }

   public int spr_u2582__u2517_/* $VF was: spr▂┗ */() {
      return this.spr_u25A1__u233A__uFEFF__u2014_/* $VF was: spr□⌺﻿— */();
   }

   public static sprgmja spr_u2159__u2339__uFEFF__u2014_/* $VF was: spr⅙⌹﻿— */(spreen spreen, boolean i, boolean j) {
      return spr_u258D__u2339__uFEFF__u2014_/* $VF was: spr▍⌹﻿— */(spreen, (boolean)i);
   }

   public sprgmja(Image image, sprclja sprclja) {
      this.spr_u00B6_ = false;
      this.spr_u2019_ = null;
      this.spr_u203C_ = null;
      this.spr_u201C_ = null;
      this.spr_u201D_ = null;
      this.spr_u2153__u233A__uFEFF__u2014_/* $VF was: spr⅓⌺﻿— */(
         new sprwmja(
            image,
            null,
            sprclja,
            this.spr_u215E__u3028_/* $VF was: spr⅞〨 */(image, sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */(">-3\u0005")),
            this.spr_u215E__u3028_/* $VF was: spr⅞〨 */(image, sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("%G(n")),
            sprauja.spr_u2528__u2511_/* $VF was: spr┨┑ */()
         ),
         false
      );
   }

   public int spr_u2528__u21C7_() {
      com.spire.presentation.packages.sprclja recoveredValue0 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2518__u2517_();
      boolean recoveredValue1 = ((com.spire.presentation.packages.sprclja)(recoveredValue0)).spr_u257D__u233A__uFEFF__u2014_();
      if (!((recoveredValue1 ? 1 : 0) == 0)) {
         int recoveredValue2 = this.spr_u2031__u233A__uFEFF__u2014_();
         return (int)(recoveredValue2);
      }
      com.spire.presentation.packages.sprclja recoveredValue3 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2518__u2517_();
      boolean recoveredValue4 = ((com.spire.presentation.packages.sprclja)(recoveredValue3)).spr_u25CF__u2339__uFEFF__u2014_();
      if (!((recoveredValue4 ? 1 : 0) == 0)) {
         return (int)(327683);
      }
      java.lang.IllegalStateException recoveredValue8 = new java.lang.IllegalStateException((java.lang.String)((com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(("B/\\/X6YaC8G$\u0017.Qa^,V&R"))))));
      throw recoveredValue8;
   }

   public int spr_u2247__u233A__uFEFF__u2014_/* $VF was: spr≇⌺﻿— */(sprauja sprauja, int i) {
      this.spr_u254B__u2339__uFEFF__u2014_/* $VF was: spr╋⌹﻿— */(sprauja);
      if (i >= 0 && i < this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2593__u00AC_/* $VF was: spr▓¬ */()) {
         this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2541__u233A__uFEFF__u2014_/* $VF was: spr╁⌺﻿— */(i);
         return 0;
      } else {
         throw new sprzxia(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001cz:?3?/3>z8(/5/z29>//(8>}33z\u001a\u001e\u0014qs"));
      }
   }

   public sprctja spr_u322E__u20DE__u233A__uFEFF__u2014_/* $VF was: spr㈮⃞⌺﻿— */(sprlzia sprlzia) {
      throw new sprrdia();
   }

   public void spr_u2509__u233A__uFEFF__u2014_/* $VF was: spr┉⌺﻿— */(int i) {
      throw new sprrdia();
   }

   public abstract Image[] spr_u2524__u233A__uFEFF__u2014_/* $VF was: spr┤⌺﻿— */(Image[] aimage);

   public void spr_u2018__u233A__uFEFF__u2014_/* $VF was: spr‘⌺﻿— */(sprqmja sprqmja) {
      throw new sprrdia();
   }

   public void spr_u224C__u233A__uFEFF__u2014_/* $VF was: spr≌⌺﻿— */(sprctja sprctja, sprwmja sprwmja) {
      int i = this.spr_u2582__u2517_/* $VF was: spr▂┗ */();
      sprwmja.spr_u322F__u20E0__u233A__uFEFF__u2014_/* $VF was: spr㈯⃠⌺﻿— */(sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("G(O$[\u0007X3Z C"), i);
      sprwmja.spr_u322F__u20E0__u233A__uFEFF__u2014_/* $VF was: spr㈯⃠⌺﻿— */(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */("84..*\r3%?1"), spr_u2581__u00AC__uFEFF__u2014_/* $VF was: spr▁¬﻿— */(i));
      sprwmja.spr_u322F__u20E0__u233A__uFEFF__u2014_/* $VF was: spr㈯⃠⌺﻿— */(sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("%G(o"), this.spr_u2026__u2513_/* $VF was: spr…┓ */());
      sprwmja.spr_u322F__u20E0__u233A__uFEFF__u2014_/* $VF was: spr㈯⃠⌺﻿— */(sprvoy.spr_u2156__u201C_/* $VF was: spr⅖“ */(">-3\u0004"), this.spr_u2544__u250F_/* $VF was: spr╄┏ */());
      if (sprctja != null) {
         sprjuja[] asprjuja;
         Object[] aobject2 = new Object[(asprjuja = sprctja.spr_u2544__u2022_/* $VF was: spr╄• */()).length];
         boolean flag = true;
         Object[] aobject = aobject2;
         int j = 0;
         sprjuja[] asprjuja1 = asprjuja;
         int k = asprjuja.length;

         int l;
         for (int i1 = l = 0; i1 < k; i1 = l) {
            sprjuja sprjuja = asprjuja1[l];
            aobject2 = new Object[4];
            flag = true;
            aobject2[0] = sprjuja.spr_u25A1__u215B_/* $VF was: spr□⅛ */().spr_u2590__u2157_/* $VF was: spr▐⅗ */();
            aobject2[1] = sprjuja.spr_u25A1__u201C_/* $VF was: spr□“ */();
            aobject2[2] = sprjuja.spr_u2583_/* $VF was: spr▃ */();
            aobject2[3] = sprjuja.spr_u222F__u233B__uFEFF__u2014_/* $VF was: spr∯⌻﻿— */();
            Object[] aobject1 = aobject2;
            int j1 = j++;
            l++;
            aobject[j1] = aobject1;
         }

         sprwmja.spr_u322F__u20E0__u233A__uFEFF__u2014_/* $VF was: spr㈯⃠⌺﻿— */(sprwbf.spr_u2156__u201C_/* $VF was: spr⅖“ */("R/T.S$E\u0011V3V,R5R3D"), aobject);
      }
   }

   public static boolean spr_u2102__u233A__uFEFF__u2014_/* $VF was: sprℂ⌺﻿— */(int i) {
      return (i & 262144) != 0;
   }

   public static sprgmja spr_u3028__u2339__uFEFF__u2014_/* $VF was: spr〨⌹﻿— */(Image image, sprclja sprclja, int i) {
      if (image instanceof BufferedImage) {
         return new sprvkja(image, sprclja);
      }

      BufferedImage bufferedimage;
      Graphics2D graphics2d;
      (graphics2d = (bufferedimage = sprdvfa.spr_u2594__u201D__uFEFF__u2014_/* $VF was: spr▔”﻿— */(image.getWidth(null), image.getHeight(null), i)).createGraphics())
         .drawImage(image, 0, 0, null);
      graphics2d.dispose();
      return new sprvkja(bufferedimage, sprclja);
   }

   public void spr_u258A__u2339__uFEFF__u2014_(com.spire.presentation.packages.sprcmja arg0) {
      com.spire.presentation.packages.sprwmja recoveredValue0 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u25A0__u2339__uFEFF__u2014_();
      java.awt.Image recoveredValue1 = ((com.spire.presentation.packages.sprwmja)(recoveredValue0)).spr_u25A4__u251A_();
      boolean recoveredValue2 = ((java.lang.Object)(recoveredValue1) instanceof java.awt.image.BufferedImage);
      if (!((recoveredValue2 ? 1 : 0) != 0)) {
         com.spire.presentation.packages.sprrdia recoveredValue6 = new com.spire.presentation.packages.sprrdia((java.lang.String)((com.spire.presentation.packages.sprvoy.spr_u2156__u201C_((java.lang.String)(("\u001241#}(<))?/z;5/7<..z<(8z./-*2()?9"))))));
         throw recoveredValue6;
      }
      com.spire.presentation.packages.sprwmja recoveredValue7 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u25A0__u2339__uFEFF__u2014_();
      java.awt.Image recoveredValue8 = ((com.spire.presentation.packages.sprwmja)(recoveredValue7)).spr_u25A4__u251A_();
      java.awt.image.BufferedImage recoveredValue9 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue8));
      java.awt.image.BufferedImage recoveredValue10 = recoveredValue9;
      java.awt.image.ColorModel recoveredValue11 = ((java.awt.image.BufferedImage)(recoveredValue9)).getColorModel();
      java.awt.image.ColorModel recoveredValue12 = recoveredValue11;
      boolean recoveredValue13 = ((java.lang.Object)(recoveredValue11) instanceof java.awt.image.IndexColorModel);
      if ((recoveredValue13 ? 1 : 0) == 0) {
         return;
      } else {
         java.awt.image.IndexColorModel recoveredValue14 = (java.awt.image.IndexColorModel)((java.lang.Object)(recoveredValue12));
         this.spr_u2530__u233A__uFEFF__u2014_((com.spire.presentation.packages.sprcmja)(arg0), (java.awt.image.BufferedImage)(recoveredValue10), (java.awt.image.IndexColorModel)(recoveredValue14));
         return;
      }
   }

   public sprwmja spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */() {
      return this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */();
   }

   public sprgmja spr_u258B__u2339__uFEFF__u2014_/* $VF was: spr▋⌹﻿— */(int i, int j) {
      BufferedImage bufferedimage;
      int k;
      if ((k = (bufferedimage = this.spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */()).getType()) == 0) {
         k = 2;
      }

      BufferedImage bufferedimage1 = new BufferedImage(i, j, k);
      Graphics2D graphics2d = bufferedimage1.createGraphics();
      graphics2d.drawImage(bufferedimage, 0, 0, i, j, null);
      graphics2d.dispose();
      return spr_u3028__u2339__uFEFF__u2014_/* $VF was: spr〨⌹﻿— */(bufferedimage1, this.spr_u2518__u2517_/* $VF was: spr┘┗ */(), this.spr_u25A1__u233A__uFEFF__u2014_/* $VF was: spr□⌺﻿— */());
   }

   public abstract int spr_u25A1__u233A__uFEFF__u2014_/* $VF was: spr□⌺﻿— */();

   public sprgmja spr_u25A2__u2339__uFEFF__u2014_/* $VF was: spr▢⌹﻿— */(int i, int j, sprvta sprvta, sprrgja sprrgja) {
      if (i >= 0 && j >= 0 && (i <= 0 || j != 0)) {
         return spr_u3028__u2339__uFEFF__u2014_/* $VF was: spr〨⌹﻿— */(
            this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u25A4__u251A_/* $VF was: spr▤┚ */().getScaledInstance(i, j, 1),
            this.spr_u2518__u2517_/* $VF was: spr┘┗ */(),
            this.spr_u25A1__u233A__uFEFF__u2014_/* $VF was: spr□⌺﻿— */()
         );
      } else {
         throw new sprxlia();
      }
   }

   public void spr_u2154__u233A__uFEFF__u2014_/* $VF was: spr⅔⌺﻿— */(spreen spreen, sprclja sprclja) {
      byte[] abyte;
      if ((abyte = this.spr_u21AE__u233A__uFEFF__u2014_/* $VF was: spr↮⌺﻿— */(sprclja.spr_u232D__uFEFF__u2014_/* $VF was: spr⌭﻿— */().toLowerCase())) != null && abyte.length > 0) {
         sprqlca.spr_u25A5__u2516_/* $VF was: spr▥┖ */(new sprpdja(abyte), spreen);
      } else {
         this.spr_u251D__u233A__uFEFF__u2014_/* $VF was: spr┝⌺﻿— */(spreen, sprclja, true);
      }
   }

   public float spr_u2544__u250F_/* $VF was: spr╄┏ */() {
      return this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u2544__u250F_/* $VF was: spr╄┏ */() <= 1.0F
         ? sprqbga.spr_u322E__u20DE__u2046__uFEFF__u2014_/* $VF was: spr㈮⃞⁆﻿— */()
         : this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u2544__u250F_/* $VF was: spr╄┏ */();
   }

   public int spr_u233A__u233A__uFEFF__u2014_/* $VF was: spr⌺⌺﻿— */() {
      return this.spr_u2031_;
   }

   public void spr_u2013__u233A__uFEFF__u2014_/* $VF was: spr–⌺﻿— */(byte[] abyte) {
      this.spr_u201D_ = abyte;
   }

   public int spr_u222B__u00AC_/* $VF was: spr∫¬ */() {
      return this.spr_u25A0__u2339__uFEFF__u2014_/* $VF was: spr■⌹﻿— */().spr_u25A4__u251A_/* $VF was: spr▤┚ */().getWidth(null);
   }

   public static boolean spr_u2579__u2339__uFEFF__u2014_/* $VF was: spr╹⌹﻿— */(int i) {
      return (i & 2097152) != 0;
   }

   public void spr_u244A__u2509_/* $VF was: spr⑊┉ */(Object object) {
      this.spr_u2020_ = object;
   }

   public Object spr_u232E__u00AC_/* $VF was: spr⌮¬ */() {
      return this.spr_u2020_;
   }

   public sprmnja spr_u21A0__u00AC_/* $VF was: spr↠¬ */() {
      return this.spr_u2018_;
   }

   private boolean spr_u2581__u233A__uFEFF__u2014_(spribga arg0, sprctja arg1) {
      if (arg0.spr_u2525__u2506_().equals(sprclja.spr_u2594__u2339__uFEFF__u2014_())) {
         return this.spr_u253B__u2339__uFEFF__u2014_(arg1);
      } else if (arg0.spr_u2525__u2506_().equals(sprclja.spr_u21A0__u233A__uFEFF__u2014_())) {
         return this.spr_u2030__u233A__uFEFF__u2014_(arg1);
      } else {
         return arg0.spr_u2525__u2506_().equals(sprclja.spr_u2013__u222F__uFEFF__u2014_()) ? this.spr_u3027__u233A__uFEFF__u2014_(arg1) : false;
      }
   }

   private void spr_u254B__u2339__uFEFF__u2014_(sprauja arg0) {
      sprauja[] var3;
      int var4 = (var3 = this.spr_u250D__u233A__uFEFF__u2014_()).length;

      int var5;
      for(int var10000 = var5 = 0; var10000 < var4; var10000 = var5) {
         sprauja var6 = var3[var5];
         if (sprlzia.spr_u215C__u2327__uFEFF__u2014_(arg0.spr_u2590__u2157_(), var6.spr_u2590__u2157_())) {
            return;
         }

         ++var5;
      }

      throw new sprzxia(sprwbf.spr_u2156__u201C_("vaP$Y$E(TaR3E.EaX\"T4E3R%\u0017(Yap\u0005~j\u0019"));
   }

   private float spr_u215E__u3028_(Image arg0, String arg1) {
      Object var3;
      return (var3 = arg0.getProperty(arg1, (ImageObserver)null)) != null && !Image.UndefinedProperty.equals(var3) && var3 instanceof Float ? (Float)var3 : (float)sprqbga.spr_u322E__u20DE__u2046__uFEFF__u2014_();
   }

   private boolean spr_u253B__u2339__uFEFF__u2014_(com.spire.presentation.packages.sprctja arg0) {
      boolean recoveredValue0 = this.spr_u2555__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprctja)(arg0), (int)(23));
      return recoveredValue0;
   }

   private boolean spr_u2030__u233A__uFEFF__u2014_(com.spire.presentation.packages.sprctja arg0) {
      boolean recoveredValue0 = this.spr_u2555__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprctja)(arg0), (int)(21));
      return recoveredValue0;
   }

   private boolean spr_u3027__u233A__uFEFF__u2014_(com.spire.presentation.packages.sprctja arg0) {
      boolean recoveredValue0 = this.spr_u2555__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprctja)(arg0), (int)(22));
      return recoveredValue0;
   }

   private boolean spr_u2476__u233A__uFEFF__u2014_(com.spire.presentation.packages.sprctja arg0) {
      boolean recoveredValue0 = this.spr_u2555__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprctja)(arg0), (int)(18));
      return recoveredValue0;
   }

   private void spr_u2339__u233A__uFEFF__u2014_(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.sprclja arg1) {
      this.spr_u251D__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprclja)(arg1), (boolean)(false));
      return;
   }

   private boolean spr_u2595__u2339__uFEFF__u2014_(com.spire.presentation.packages.sprctja arg0) {
      boolean recoveredValue0 = this.spr_u2555__u2339__uFEFF__u2014_((com.spire.presentation.packages.sprctja)(arg0), (int)(20));
      return recoveredValue0;
   }

   private com.spire.presentation.packages.sprcmja spr_u2550__u233A__uFEFF__u2014_(java.awt.image.IndexColorModel arg0) {
      int recoveredValue0 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2582__u2517_();
      int recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != 196865) {
         boolean recoveredValue2 = ((java.awt.image.IndexColorModel)(arg0)).hasAlpha();
         if ((recoveredValue2 ? 1 : 0) == 0) {
            if (recoveredValue1 != 196865) {
               int recoveredValue3 = (0 | 0);
               if (recoveredValue1 == 196865) {
                  int recoveredValue4 = (recoveredValue3 | 0);
                  com.spire.presentation.packages.sprmqja[] recoveredValue5 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                  com.spire.presentation.packages.sprcmja recoveredValue6 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue4), (com.spire.presentation.packages.sprmqja[])(recoveredValue5));
                  return (com.spire.presentation.packages.sprcmja)(recoveredValue6);
               } else {
                  if (recoveredValue1 == 197634) {
                     int recoveredValue7 = (recoveredValue3 | 0);
                     com.spire.presentation.packages.sprmqja[] recoveredValue8 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                     com.spire.presentation.packages.sprcmja recoveredValue9 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue7), (com.spire.presentation.packages.sprmqja[])(recoveredValue8));
                     return (com.spire.presentation.packages.sprcmja)(recoveredValue9);
                  } else {
                     int recoveredValue10 = (recoveredValue3 | 4);
                     com.spire.presentation.packages.sprmqja[] recoveredValue11 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                     com.spire.presentation.packages.sprcmja recoveredValue12 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue10), (com.spire.presentation.packages.sprmqja[])(recoveredValue11));
                     return (com.spire.presentation.packages.sprcmja)(recoveredValue12);
                  }
               }
            } else {
               int recoveredValue13 = (0 | 2);
               if (recoveredValue1 == 196865) {
                  int recoveredValue14 = (recoveredValue13 | 0);
                  com.spire.presentation.packages.sprmqja[] recoveredValue15 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                  com.spire.presentation.packages.sprcmja recoveredValue16 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue14), (com.spire.presentation.packages.sprmqja[])(recoveredValue15));
                  return (com.spire.presentation.packages.sprcmja)(recoveredValue16);
               } else {
                  if (recoveredValue1 == 197634) {
                     int recoveredValue17 = (recoveredValue13 | 0);
                     com.spire.presentation.packages.sprmqja[] recoveredValue18 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                     com.spire.presentation.packages.sprcmja recoveredValue19 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue17), (com.spire.presentation.packages.sprmqja[])(recoveredValue18));
                     return (com.spire.presentation.packages.sprcmja)(recoveredValue19);
                  } else {
                     int recoveredValue20 = (recoveredValue13 | 4);
                     com.spire.presentation.packages.sprmqja[] recoveredValue21 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                     com.spire.presentation.packages.sprcmja recoveredValue22 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue20), (com.spire.presentation.packages.sprmqja[])(recoveredValue21));
                     return (com.spire.presentation.packages.sprcmja)(recoveredValue22);
                  }
               }
            }
         } else {
            boolean recoveredValue23 = com.spire.presentation.packages.spryoja.spr_u2593__u2339__uFEFF__u2014_((int)(recoveredValue1), (int)(262144));
            if ((recoveredValue23 ? 1 : 0) == 0) {
               if (recoveredValue1 != 196865) {
                  int recoveredValue24 = (0 | 0);
                  if (recoveredValue1 == 196865) {
                     int recoveredValue25 = (recoveredValue24 | 0);
                     com.spire.presentation.packages.sprmqja[] recoveredValue26 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                     com.spire.presentation.packages.sprcmja recoveredValue27 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue25), (com.spire.presentation.packages.sprmqja[])(recoveredValue26));
                     return (com.spire.presentation.packages.sprcmja)(recoveredValue27);
                  } else {
                     if (recoveredValue1 == 197634) {
                        int recoveredValue28 = (recoveredValue24 | 0);
                        com.spire.presentation.packages.sprmqja[] recoveredValue29 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                        com.spire.presentation.packages.sprcmja recoveredValue30 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue28), (com.spire.presentation.packages.sprmqja[])(recoveredValue29));
                        return (com.spire.presentation.packages.sprcmja)(recoveredValue30);
                     } else {
                        int recoveredValue31 = (recoveredValue24 | 4);
                        com.spire.presentation.packages.sprmqja[] recoveredValue32 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                        com.spire.presentation.packages.sprcmja recoveredValue33 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue31), (com.spire.presentation.packages.sprmqja[])(recoveredValue32));
                        return (com.spire.presentation.packages.sprcmja)(recoveredValue33);
                     }
                  }
               } else {
                  int recoveredValue34 = (0 | 2);
                  if (recoveredValue1 == 196865) {
                     int recoveredValue35 = (recoveredValue34 | 0);
                     com.spire.presentation.packages.sprmqja[] recoveredValue36 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                     com.spire.presentation.packages.sprcmja recoveredValue37 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue35), (com.spire.presentation.packages.sprmqja[])(recoveredValue36));
                     return (com.spire.presentation.packages.sprcmja)(recoveredValue37);
                  } else {
                     if (recoveredValue1 == 197634) {
                        int recoveredValue38 = (recoveredValue34 | 0);
                        com.spire.presentation.packages.sprmqja[] recoveredValue39 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                        com.spire.presentation.packages.sprcmja recoveredValue40 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue38), (com.spire.presentation.packages.sprmqja[])(recoveredValue39));
                        return (com.spire.presentation.packages.sprcmja)(recoveredValue40);
                     } else {
                        int recoveredValue41 = (recoveredValue34 | 4);
                        com.spire.presentation.packages.sprmqja[] recoveredValue42 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                        com.spire.presentation.packages.sprcmja recoveredValue43 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue41), (com.spire.presentation.packages.sprmqja[])(recoveredValue42));
                        return (com.spire.presentation.packages.sprcmja)(recoveredValue43);
                     }
                  }
               }
            } else {
               if (recoveredValue1 != 196865) {
                  int recoveredValue44 = (1 | 0);
                  if (recoveredValue1 == 196865) {
                     int recoveredValue45 = (recoveredValue44 | 0);
                     com.spire.presentation.packages.sprmqja[] recoveredValue46 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                     com.spire.presentation.packages.sprcmja recoveredValue47 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue45), (com.spire.presentation.packages.sprmqja[])(recoveredValue46));
                     return (com.spire.presentation.packages.sprcmja)(recoveredValue47);
                  } else {
                     if (recoveredValue1 == 197634) {
                        int recoveredValue48 = (recoveredValue44 | 0);
                        com.spire.presentation.packages.sprmqja[] recoveredValue49 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                        com.spire.presentation.packages.sprcmja recoveredValue50 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue48), (com.spire.presentation.packages.sprmqja[])(recoveredValue49));
                        return (com.spire.presentation.packages.sprcmja)(recoveredValue50);
                     } else {
                        int recoveredValue51 = (recoveredValue44 | 4);
                        com.spire.presentation.packages.sprmqja[] recoveredValue52 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                        com.spire.presentation.packages.sprcmja recoveredValue53 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue51), (com.spire.presentation.packages.sprmqja[])(recoveredValue52));
                        return (com.spire.presentation.packages.sprcmja)(recoveredValue53);
                     }
                  }
               } else {
                  int recoveredValue54 = (1 | 2);
                  if (recoveredValue1 == 196865) {
                     int recoveredValue55 = (recoveredValue54 | 0);
                     com.spire.presentation.packages.sprmqja[] recoveredValue56 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                     com.spire.presentation.packages.sprcmja recoveredValue57 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue55), (com.spire.presentation.packages.sprmqja[])(recoveredValue56));
                     return (com.spire.presentation.packages.sprcmja)(recoveredValue57);
                  } else {
                     if (recoveredValue1 == 197634) {
                        int recoveredValue58 = (recoveredValue54 | 0);
                        com.spire.presentation.packages.sprmqja[] recoveredValue59 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                        com.spire.presentation.packages.sprcmja recoveredValue60 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue58), (com.spire.presentation.packages.sprmqja[])(recoveredValue59));
                        return (com.spire.presentation.packages.sprcmja)(recoveredValue60);
                     } else {
                        int recoveredValue61 = (recoveredValue54 | 4);
                        com.spire.presentation.packages.sprmqja[] recoveredValue62 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                        com.spire.presentation.packages.sprcmja recoveredValue63 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue61), (com.spire.presentation.packages.sprmqja[])(recoveredValue62));
                        return (com.spire.presentation.packages.sprcmja)(recoveredValue63);
                     }
                  }
               }
            }
         }
      } else {
         com.spire.presentation.packages.sprclja recoveredValue64 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
         com.spire.presentation.packages.sprwmja recoveredValue65 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u25A0__u2339__uFEFF__u2014_();
         com.spire.presentation.packages.sprclja recoveredValue66 = ((com.spire.presentation.packages.sprwmja)(recoveredValue65)).spr_u2525__u2506_();
         boolean recoveredValue67 = ((com.spire.presentation.packages.sprclja)(recoveredValue64)).equals((java.lang.Object)(recoveredValue66));
         if ((recoveredValue67 ? 1 : 0) == 0) {
            boolean recoveredValue68 = ((java.awt.image.IndexColorModel)(arg0)).hasAlpha();
            if ((recoveredValue68 ? 1 : 0) == 0) {
               if (recoveredValue1 != 196865) {
                  int recoveredValue69 = (0 | 0);
                  if (recoveredValue1 == 196865) {
                     int recoveredValue70 = (recoveredValue69 | 0);
                     com.spire.presentation.packages.sprmqja[] recoveredValue71 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                     com.spire.presentation.packages.sprcmja recoveredValue72 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue70), (com.spire.presentation.packages.sprmqja[])(recoveredValue71));
                     return (com.spire.presentation.packages.sprcmja)(recoveredValue72);
                  } else {
                     if (recoveredValue1 == 197634) {
                        int recoveredValue73 = (recoveredValue69 | 0);
                        com.spire.presentation.packages.sprmqja[] recoveredValue74 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                        com.spire.presentation.packages.sprcmja recoveredValue75 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue73), (com.spire.presentation.packages.sprmqja[])(recoveredValue74));
                        return (com.spire.presentation.packages.sprcmja)(recoveredValue75);
                     } else {
                        int recoveredValue76 = (recoveredValue69 | 4);
                        com.spire.presentation.packages.sprmqja[] recoveredValue77 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                        com.spire.presentation.packages.sprcmja recoveredValue78 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue76), (com.spire.presentation.packages.sprmqja[])(recoveredValue77));
                        return (com.spire.presentation.packages.sprcmja)(recoveredValue78);
                     }
                  }
               } else {
                  int recoveredValue79 = (0 | 2);
                  if (recoveredValue1 == 196865) {
                     int recoveredValue80 = (recoveredValue79 | 0);
                     com.spire.presentation.packages.sprmqja[] recoveredValue81 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                     com.spire.presentation.packages.sprcmja recoveredValue82 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue80), (com.spire.presentation.packages.sprmqja[])(recoveredValue81));
                     return (com.spire.presentation.packages.sprcmja)(recoveredValue82);
                  } else {
                     if (recoveredValue1 == 197634) {
                        int recoveredValue83 = (recoveredValue79 | 0);
                        com.spire.presentation.packages.sprmqja[] recoveredValue84 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                        com.spire.presentation.packages.sprcmja recoveredValue85 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue83), (com.spire.presentation.packages.sprmqja[])(recoveredValue84));
                        return (com.spire.presentation.packages.sprcmja)(recoveredValue85);
                     } else {
                        int recoveredValue86 = (recoveredValue79 | 4);
                        com.spire.presentation.packages.sprmqja[] recoveredValue87 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                        com.spire.presentation.packages.sprcmja recoveredValue88 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue86), (com.spire.presentation.packages.sprmqja[])(recoveredValue87));
                        return (com.spire.presentation.packages.sprcmja)(recoveredValue88);
                     }
                  }
               }
            } else {
               boolean recoveredValue89 = com.spire.presentation.packages.spryoja.spr_u2593__u2339__uFEFF__u2014_((int)(recoveredValue1), (int)(262144));
               if ((recoveredValue89 ? 1 : 0) == 0) {
                  if (recoveredValue1 != 196865) {
                     int recoveredValue90 = (0 | 0);
                     if (recoveredValue1 == 196865) {
                        int recoveredValue91 = (recoveredValue90 | 0);
                        com.spire.presentation.packages.sprmqja[] recoveredValue92 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                        com.spire.presentation.packages.sprcmja recoveredValue93 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue91), (com.spire.presentation.packages.sprmqja[])(recoveredValue92));
                        return (com.spire.presentation.packages.sprcmja)(recoveredValue93);
                     } else {
                        if (recoveredValue1 == 197634) {
                           int recoveredValue94 = (recoveredValue90 | 0);
                           com.spire.presentation.packages.sprmqja[] recoveredValue95 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                           com.spire.presentation.packages.sprcmja recoveredValue96 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue94), (com.spire.presentation.packages.sprmqja[])(recoveredValue95));
                           return (com.spire.presentation.packages.sprcmja)(recoveredValue96);
                        } else {
                           int recoveredValue97 = (recoveredValue90 | 4);
                           com.spire.presentation.packages.sprmqja[] recoveredValue98 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                           com.spire.presentation.packages.sprcmja recoveredValue99 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue97), (com.spire.presentation.packages.sprmqja[])(recoveredValue98));
                           return (com.spire.presentation.packages.sprcmja)(recoveredValue99);
                        }
                     }
                  } else {
                     int recoveredValue100 = (0 | 2);
                     if (recoveredValue1 == 196865) {
                        int recoveredValue101 = (recoveredValue100 | 0);
                        com.spire.presentation.packages.sprmqja[] recoveredValue102 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                        com.spire.presentation.packages.sprcmja recoveredValue103 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue101), (com.spire.presentation.packages.sprmqja[])(recoveredValue102));
                        return (com.spire.presentation.packages.sprcmja)(recoveredValue103);
                     } else {
                        if (recoveredValue1 == 197634) {
                           int recoveredValue104 = (recoveredValue100 | 0);
                           com.spire.presentation.packages.sprmqja[] recoveredValue105 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                           com.spire.presentation.packages.sprcmja recoveredValue106 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue104), (com.spire.presentation.packages.sprmqja[])(recoveredValue105));
                           return (com.spire.presentation.packages.sprcmja)(recoveredValue106);
                        } else {
                           int recoveredValue107 = (recoveredValue100 | 4);
                           com.spire.presentation.packages.sprmqja[] recoveredValue108 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                           com.spire.presentation.packages.sprcmja recoveredValue109 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue107), (com.spire.presentation.packages.sprmqja[])(recoveredValue108));
                           return (com.spire.presentation.packages.sprcmja)(recoveredValue109);
                        }
                     }
                  }
               } else {
                  if (recoveredValue1 != 196865) {
                     int recoveredValue110 = (1 | 0);
                     if (recoveredValue1 == 196865) {
                        int recoveredValue111 = (recoveredValue110 | 0);
                        com.spire.presentation.packages.sprmqja[] recoveredValue112 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                        com.spire.presentation.packages.sprcmja recoveredValue113 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue111), (com.spire.presentation.packages.sprmqja[])(recoveredValue112));
                        return (com.spire.presentation.packages.sprcmja)(recoveredValue113);
                     } else {
                        if (recoveredValue1 == 197634) {
                           int recoveredValue114 = (recoveredValue110 | 0);
                           com.spire.presentation.packages.sprmqja[] recoveredValue115 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                           com.spire.presentation.packages.sprcmja recoveredValue116 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue114), (com.spire.presentation.packages.sprmqja[])(recoveredValue115));
                           return (com.spire.presentation.packages.sprcmja)(recoveredValue116);
                        } else {
                           int recoveredValue117 = (recoveredValue110 | 4);
                           com.spire.presentation.packages.sprmqja[] recoveredValue118 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                           com.spire.presentation.packages.sprcmja recoveredValue119 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue117), (com.spire.presentation.packages.sprmqja[])(recoveredValue118));
                           return (com.spire.presentation.packages.sprcmja)(recoveredValue119);
                        }
                     }
                  } else {
                     int recoveredValue120 = (1 | 2);
                     if (recoveredValue1 == 196865) {
                        int recoveredValue121 = (recoveredValue120 | 0);
                        com.spire.presentation.packages.sprmqja[] recoveredValue122 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                        com.spire.presentation.packages.sprcmja recoveredValue123 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue121), (com.spire.presentation.packages.sprmqja[])(recoveredValue122));
                        return (com.spire.presentation.packages.sprcmja)(recoveredValue123);
                     } else {
                        if (recoveredValue1 == 197634) {
                           int recoveredValue124 = (recoveredValue120 | 0);
                           com.spire.presentation.packages.sprmqja[] recoveredValue125 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                           com.spire.presentation.packages.sprcmja recoveredValue126 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue124), (com.spire.presentation.packages.sprmqja[])(recoveredValue125));
                           return (com.spire.presentation.packages.sprcmja)(recoveredValue126);
                        } else {
                           int recoveredValue127 = (recoveredValue120 | 4);
                           com.spire.presentation.packages.sprmqja[] recoveredValue128 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
                           com.spire.presentation.packages.sprcmja recoveredValue129 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(recoveredValue127), (com.spire.presentation.packages.sprmqja[])(recoveredValue128));
                           return (com.spire.presentation.packages.sprcmja)(recoveredValue129);
                        }
                     }
                  }
               }
            }
         } else {
            com.spire.presentation.packages.sprmqja[] recoveredValue130 = this.spr_u253E__u2339__uFEFF__u2014_((java.awt.image.IndexColorModel)(arg0));
            com.spire.presentation.packages.sprcmja recoveredValue131 = com.spire.presentation.packages.sprcmja.spr_u2440__u233B__uFEFF__u2014_((int)(0), (com.spire.presentation.packages.sprmqja[])(recoveredValue130));
            return (com.spire.presentation.packages.sprcmja)(recoveredValue131);
         }
      }
   }

   private void spr_u251D__u233A__uFEFF__u2014_(com.spire.presentation.packages.spreen arg0, com.spire.presentation.packages.sprclja arg1, boolean arg2) {
      com.spire.presentation.packages.sprclja recoveredValue0 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2518__u2517_();
      com.spire.presentation.packages.sprlzia recoveredValue1 = ((com.spire.presentation.packages.sprclja)(recoveredValue0)).spr_u2590__u2157_();
      com.spire.presentation.packages.sprclja recoveredValue2 = com.spire.presentation.packages.sprclja.spr_u2013__u222F__uFEFF__u2014_();
      com.spire.presentation.packages.sprlzia recoveredValue3 = ((com.spire.presentation.packages.sprclja)(recoveredValue2)).spr_u2590__u2157_();
      boolean recoveredValue4 = ((com.spire.presentation.packages.sprlzia)(recoveredValue1)).equals((java.lang.Object)(recoveredValue3));
      if ((recoveredValue4 ? 1 : 0) != 0) {
         com.spire.presentation.packages.sprlzia recoveredValue5 = com.spire.presentation.packages.spribga.spr_u06E9__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprclja)(arg1));
         com.spire.presentation.packages.sprlzia recoveredValue6 = ((com.spire.presentation.packages.sprlzia)(recoveredValue5)).spr_u215C__u2530_();
         com.spire.presentation.packages.sprpnja recoveredValue7 = com.spire.presentation.packages.spribga.spr_u222E__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprlzia)(recoveredValue6));
         com.spire.presentation.packages.sprpnja recoveredValue8 = recoveredValue7;
         if ((arg2 ? 1 : 0) == 0) {
            ((com.spire.presentation.packages.sprgmja)(this)).spr_u2553__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprpnja)(recoveredValue8), (com.spire.presentation.packages.sprctja)(null));
            return;
         } else {
            if (recoveredValue8 == null) {
               ((com.spire.presentation.packages.sprgmja)(this)).spr_u2553__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprpnja)(recoveredValue8), (com.spire.presentation.packages.sprctja)(null));
               return;
            } else {
               com.spire.presentation.packages.sprlzia recoveredValue9 = ((com.spire.presentation.packages.sprpnja)(recoveredValue8)).spr_u2022__u251F_();
               com.spire.presentation.packages.sprlzia recoveredValue10 = com.spire.presentation.packages.spribga.spr_u06E9__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprclja)(arg1));
               com.spire.presentation.packages.sprlzia recoveredValue11 = ((com.spire.presentation.packages.sprlzia)(recoveredValue10)).spr_u215C__u2530_();
               boolean recoveredValue12 = ((com.spire.presentation.packages.sprlzia)(recoveredValue9)).equals((java.lang.Object)(recoveredValue11));
               if (!((recoveredValue12 ? 1 : 0) != 0)) {
                  com.spire.presentation.packages.sprkyja recoveredValue32 = new com.spire.presentation.packages.sprkyja((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvoy.spr_u2156__u201C_((java.lang.String)((">59?>z35)z;5(49zu"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprlzia)((((com.spire.presentation.packages.sprclja)(arg1)).spr_u2590__u2157_()))).toString())))))).append((java.lang.String)((com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(("h\u0017\"X%R\"\n"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprpnja)(recoveredValue8)).spr_u2578__u233A__uFEFF__u2014_())))))).append((java.lang.String)((":")))))).append((java.lang.Object)((((com.spire.presentation.packages.sprpnja)(recoveredValue8)).spr_u322F__u20E0__u233B__uFEFF__u2014_())))))).toString())));
                  throw recoveredValue32;
               }
               ((com.spire.presentation.packages.sprgmja)(this)).spr_u2553__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprpnja)(recoveredValue8), (com.spire.presentation.packages.sprctja)(null));
               return;
            }
         }
      } else {
         com.spire.presentation.packages.sprclja recoveredValue33 = com.spire.presentation.packages.sprclja.spr_u2013__u222F__uFEFF__u2014_();
         com.spire.presentation.packages.sprlzia recoveredValue34 = ((com.spire.presentation.packages.sprclja)(recoveredValue33)).spr_u2590__u2157_();
         com.spire.presentation.packages.sprlzia recoveredValue35 = ((com.spire.presentation.packages.sprclja)(arg1)).spr_u2590__u2157_();
         boolean recoveredValue36 = ((com.spire.presentation.packages.sprlzia)(recoveredValue34)).equals((java.lang.Object)(recoveredValue35));
         if ((recoveredValue36 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprlzia recoveredValue37 = com.spire.presentation.packages.spribga.spr_u06E9__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprclja)(arg1));
            com.spire.presentation.packages.sprlzia recoveredValue38 = ((com.spire.presentation.packages.sprlzia)(recoveredValue37)).spr_u215C__u2530_();
            com.spire.presentation.packages.sprpnja recoveredValue39 = com.spire.presentation.packages.spribga.spr_u222E__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprlzia)(recoveredValue38));
            com.spire.presentation.packages.sprpnja recoveredValue40 = recoveredValue39;
            if ((arg2 ? 1 : 0) == 0) {
               ((com.spire.presentation.packages.sprgmja)(this)).spr_u2553__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprpnja)(recoveredValue40), (com.spire.presentation.packages.sprctja)(null));
               return;
            } else {
               if (recoveredValue40 == null) {
                  ((com.spire.presentation.packages.sprgmja)(this)).spr_u2553__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprpnja)(recoveredValue40), (com.spire.presentation.packages.sprctja)(null));
                  return;
               } else {
                  com.spire.presentation.packages.sprlzia recoveredValue41 = ((com.spire.presentation.packages.sprpnja)(recoveredValue40)).spr_u2022__u251F_();
                  com.spire.presentation.packages.sprlzia recoveredValue42 = com.spire.presentation.packages.spribga.spr_u06E9__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprclja)(arg1));
                  com.spire.presentation.packages.sprlzia recoveredValue43 = ((com.spire.presentation.packages.sprlzia)(recoveredValue42)).spr_u215C__u2530_();
                  boolean recoveredValue44 = ((com.spire.presentation.packages.sprlzia)(recoveredValue41)).equals((java.lang.Object)(recoveredValue43));
                  if (!((recoveredValue44 ? 1 : 0) != 0)) {
                     com.spire.presentation.packages.sprkyja recoveredValue64 = new com.spire.presentation.packages.sprkyja((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvoy.spr_u2156__u201C_((java.lang.String)((">59?>z35)z;5(49zu"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprlzia)((((com.spire.presentation.packages.sprclja)(arg1)).spr_u2590__u2157_()))).toString())))))).append((java.lang.String)((com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(("h\u0017\"X%R\"\n"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprpnja)(recoveredValue40)).spr_u2578__u233A__uFEFF__u2014_())))))).append((java.lang.String)((":")))))).append((java.lang.Object)((((com.spire.presentation.packages.sprpnja)(recoveredValue40)).spr_u322F__u20E0__u233B__uFEFF__u2014_())))))).toString())));
                     throw recoveredValue64;
                  }
                  ((com.spire.presentation.packages.sprgmja)(this)).spr_u2553__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprpnja)(recoveredValue40), (com.spire.presentation.packages.sprctja)(null));
                  return;
               }
            }
         } else {
            com.spire.presentation.packages.sprclja recoveredValue65 = com.spire.presentation.packages.sprclja.spr_u2590__u2339__uFEFF__u2014_();
            com.spire.presentation.packages.sprclja recoveredValue66 = recoveredValue65;
            com.spire.presentation.packages.sprlzia recoveredValue67 = com.spire.presentation.packages.spribga.spr_u06E9__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprclja)(recoveredValue66));
            com.spire.presentation.packages.sprlzia recoveredValue68 = ((com.spire.presentation.packages.sprlzia)(recoveredValue67)).spr_u215C__u2530_();
            com.spire.presentation.packages.sprpnja recoveredValue69 = com.spire.presentation.packages.spribga.spr_u222E__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprlzia)(recoveredValue68));
            com.spire.presentation.packages.sprpnja recoveredValue70 = recoveredValue69;
            if ((arg2 ? 1 : 0) == 0) {
               ((com.spire.presentation.packages.sprgmja)(this)).spr_u2553__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprpnja)(recoveredValue70), (com.spire.presentation.packages.sprctja)(null));
               return;
            } else {
               if (recoveredValue70 == null) {
                  ((com.spire.presentation.packages.sprgmja)(this)).spr_u2553__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprpnja)(recoveredValue70), (com.spire.presentation.packages.sprctja)(null));
                  return;
               } else {
                  com.spire.presentation.packages.sprlzia recoveredValue71 = ((com.spire.presentation.packages.sprpnja)(recoveredValue70)).spr_u2022__u251F_();
                  com.spire.presentation.packages.sprlzia recoveredValue72 = com.spire.presentation.packages.spribga.spr_u06E9__u2046__uFEFF__u2014_((com.spire.presentation.packages.sprclja)(recoveredValue66));
                  com.spire.presentation.packages.sprlzia recoveredValue73 = ((com.spire.presentation.packages.sprlzia)(recoveredValue72)).spr_u215C__u2530_();
                  boolean recoveredValue74 = ((com.spire.presentation.packages.sprlzia)(recoveredValue71)).equals((java.lang.Object)(recoveredValue73));
                  if (!((recoveredValue74 ? 1 : 0) != 0)) {
                     com.spire.presentation.packages.sprkyja recoveredValue94 = new com.spire.presentation.packages.sprkyja((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprvoy.spr_u2156__u201C_((java.lang.String)((">59?>z35)z;5(49zu"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprlzia)((((com.spire.presentation.packages.sprclja)(recoveredValue66)).spr_u2590__u2157_()))).toString())))))).append((java.lang.String)((com.spire.presentation.packages.sprwbf.spr_u2156__u201C_((java.lang.String)(("h\u0017\"X%R\"\n"))))))))).append((java.lang.String)((((com.spire.presentation.packages.sprpnja)(recoveredValue70)).spr_u2578__u233A__uFEFF__u2014_())))))).append((java.lang.String)((":")))))).append((java.lang.Object)((((com.spire.presentation.packages.sprpnja)(recoveredValue70)).spr_u322F__u20E0__u233B__uFEFF__u2014_())))))).toString())));
                     throw recoveredValue94;
                  }
                  ((com.spire.presentation.packages.sprgmja)(this)).spr_u2553__u233A__uFEFF__u2014_((com.spire.presentation.packages.spreen)(arg0), (com.spire.presentation.packages.sprpnja)(recoveredValue70), (com.spire.presentation.packages.sprctja)(null));
                  return;
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprauja[] spr_u250D__u233A__uFEFF__u2014_() {
      com.spire.presentation.packages.sprclja recoveredValue0 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2518__u2517_();
      com.spire.presentation.packages.sprclja recoveredValue1 = recoveredValue0;
      com.spire.presentation.packages.sprclja recoveredValue2 = com.spire.presentation.packages.sprclja.spr_u2594__u2339__uFEFF__u2014_();
      boolean recoveredValue3 = ((com.spire.presentation.packages.sprclja)(recoveredValue0)).equals((java.lang.Object)(recoveredValue2));
      if ((recoveredValue3 ? 1 : 0) == 0) {
         com.spire.presentation.packages.sprclja recoveredValue4 = com.spire.presentation.packages.sprclja.spr_u21A0__u233A__uFEFF__u2014_();
         boolean recoveredValue5 = ((com.spire.presentation.packages.sprclja)(recoveredValue1)).equals((java.lang.Object)(recoveredValue4));
         if ((recoveredValue5 ? 1 : 0) == 0) {
            com.spire.presentation.packages.sprclja recoveredValue6 = com.spire.presentation.packages.sprclja.spr_u2013__u222F__uFEFF__u2014_();
            boolean recoveredValue7 = ((com.spire.presentation.packages.sprclja)(recoveredValue1)).equals((java.lang.Object)(recoveredValue6));
            if ((recoveredValue7 ? 1 : 0) == 0) {
               com.spire.presentation.packages.sprauja[] recoveredValue8 = new com.spire.presentation.packages.sprauja[1];
               com.spire.presentation.packages.sprauja recoveredValue9 = com.spire.presentation.packages.sprauja.spr_u2528__u2511_();
               ((java.lang.Object[])(recoveredValue8))[0] = recoveredValue9;
               return (com.spire.presentation.packages.sprauja[])(recoveredValue8);
            } else {
               com.spire.presentation.packages.sprauja[] recoveredValue10 = new com.spire.presentation.packages.sprauja[3];
               com.spire.presentation.packages.sprauja recoveredValue11 = com.spire.presentation.packages.sprauja.spr_u2528__u2511_();
               ((java.lang.Object[])(recoveredValue10))[0] = recoveredValue11;
               com.spire.presentation.packages.sprauja recoveredValue12 = com.spire.presentation.packages.sprauja.spr_u215E__u21A0_();
               ((java.lang.Object[])(recoveredValue10))[1] = recoveredValue12;
               com.spire.presentation.packages.sprauja recoveredValue13 = com.spire.presentation.packages.sprauja.spr_u00AE__u250B_();
               ((java.lang.Object[])(recoveredValue10))[2] = recoveredValue13;
               return (com.spire.presentation.packages.sprauja[])(recoveredValue10);
            }
         } else {
            com.spire.presentation.packages.sprauja[] recoveredValue14 = new com.spire.presentation.packages.sprauja[1];
            com.spire.presentation.packages.sprauja recoveredValue15 = com.spire.presentation.packages.sprauja.spr_u215E__u21A0_();
            ((java.lang.Object[])(recoveredValue14))[0] = recoveredValue15;
            return (com.spire.presentation.packages.sprauja[])(recoveredValue14);
         }
      } else {
         com.spire.presentation.packages.sprauja[] recoveredValue16 = new com.spire.presentation.packages.sprauja[1];
         com.spire.presentation.packages.sprauja recoveredValue17 = com.spire.presentation.packages.sprauja.spr_u2528__u2511_();
         ((java.lang.Object[])(recoveredValue16))[0] = recoveredValue17;
         return (com.spire.presentation.packages.sprauja[])(recoveredValue16);
      }
   }

   private boolean spr_u2555__u2339__uFEFF__u2014_(com.spire.presentation.packages.sprctja arg0, int arg1) {
      int recoveredValue0 = 0;
      if (arg0 == null) {
         return ((recoveredValue0 & 1) != 0);
      } else {
         com.spire.presentation.packages.sprjuja[] recoveredValue1 = ((com.spire.presentation.packages.sprctja)(arg0)).spr_u2544__u2022_();
         if (recoveredValue1 == null) {
            return ((recoveredValue0 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprjuja[] recoveredValue2 = ((com.spire.presentation.packages.sprctja)(arg0)).spr_u2544__u2022_();
            com.spire.presentation.packages.sprjuja[] recoveredValue3 = recoveredValue2;
            int recoveredValue4 = recoveredValue2.length;
            int recoveredValue5 = recoveredValue4;
            int recoveredValue6 = 0;
            int recoveredValue7 = (int)(recoveredValue0);
            int recoveredValue8 = (int)(recoveredValue6);
            int recoveredValue9 = (int)(0);
            looprecoveredValue10: while (true) {
               if (recoveredValue9 >= recoveredValue5) {
                  return ((recoveredValue7 & 1) != 0);
               } else {
                  com.spire.presentation.packages.sprjuja recoveredValue11 = recoveredValue3[recoveredValue8];
                  com.spire.presentation.packages.sprjuja recoveredValue12 = recoveredValue11;
                  if (!(recoveredValue11 != null)) {
                     com.spire.presentation.packages.sprkyja recoveredValue16 = new com.spire.presentation.packages.sprkyja((java.lang.String)((com.spire.presentation.packages.sprvoy.spr_u2156__u201C_((java.lang.String)(("-;/;0z>;3})z??}4(61"))))));
                     throw recoveredValue16;
                  }
                  com.spire.presentation.packages.sprfkja recoveredValue17 = ((com.spire.presentation.packages.sprjuja)(recoveredValue12)).spr_u25A1__u215B_();
                  com.spire.presentation.packages.sprfkja recoveredValue18 = com.spire.presentation.packages.sprfkja.spr_u201C_;
                  boolean recoveredValue19 = ((java.lang.Object)(recoveredValue17)).equals((java.lang.Object)(recoveredValue18));
                  if ((recoveredValue19 ? 1 : 0) == 0) {
                     int recoveredValue20 = recoveredValue8 + (1);
                     int recoveredValue21 = (int)(recoveredValue7);
                     int recoveredValue22 = (int)(recoveredValue20);
                     int recoveredValue23 = (int)(recoveredValue20);
                     recoveredValue7 = recoveredValue21;
                     recoveredValue8 = recoveredValue22;
                     recoveredValue9 = recoveredValue23;
                     continue looprecoveredValue10;
                  } else {
                     int recoveredValue24 = ((com.spire.presentation.packages.sprjuja)(recoveredValue12)).spr_u25A1__u201C_();
                     if (recoveredValue24 != arg1) {
                        int recoveredValue25 = recoveredValue8 + (1);
                        int recoveredValue26 = (int)(recoveredValue7);
                        int recoveredValue27 = (int)(recoveredValue25);
                        int recoveredValue28 = (int)(recoveredValue25);
                        recoveredValue7 = recoveredValue26;
                        recoveredValue8 = recoveredValue27;
                        recoveredValue9 = recoveredValue28;
                        continue looprecoveredValue10;
                     } else {
                        int recoveredValue29 = 1;
                        int recoveredValue30 = recoveredValue8 + (1);
                        int recoveredValue31 = (int)(recoveredValue29);
                        int recoveredValue32 = (int)(recoveredValue30);
                        int recoveredValue33 = (int)(recoveredValue30);
                        recoveredValue7 = recoveredValue31;
                        recoveredValue8 = recoveredValue32;
                        recoveredValue9 = recoveredValue33;
                        continue looprecoveredValue10;
                     }
                  }
               }
            }
         }
      }
   }

   private com.spire.presentation.packages.sprmqja[] spr_u253E__u2339__uFEFF__u2014_(java.awt.image.IndexColorModel arg0) {
      java.lang.Class recoveredValue0 = com.spire.presentation.packages.sprmqja.class;
      int recoveredValue1 = ((java.awt.image.IndexColorModel)(arg0)).getMapSize();
      java.lang.Object[] recoveredValue2 = com.spire.presentation.packages.sprjgga.spr_u215A__u2042__uFEFF__u2014_((java.lang.Class)(recoveredValue0), (int)(recoveredValue1));
      com.spire.presentation.packages.sprmqja[] recoveredValue3 = (com.spire.presentation.packages.sprmqja[])((java.lang.Object)(recoveredValue2));
      com.spire.presentation.packages.sprmqja[] recoveredValue4 = recoveredValue3;
      int recoveredValue5 = 0;
      int recoveredValue6 = (int)(recoveredValue5);
      int recoveredValue7 = (int)(0);
      looprecoveredValue8: while (true) {
         int recoveredValue9 = recoveredValue4.length;
         if (recoveredValue7 >= recoveredValue9) {
            return (com.spire.presentation.packages.sprmqja[])(recoveredValue4);
         } else {
            int recoveredValue10 = ((java.awt.image.IndexColorModel)(arg0)).getRGB((int)(recoveredValue6));
            com.spire.presentation.packages.sprmqja recoveredValue11 = com.spire.presentation.packages.sprmqja.spr_u251E__u2019__uFEFF__u2014_((int)(recoveredValue10));
            int recoveredValue12 = recoveredValue6 + (1);
            ((java.lang.Object[])(recoveredValue4))[recoveredValue6] = recoveredValue11;
            int recoveredValue13 = (int)(recoveredValue12);
            int recoveredValue14 = (int)(recoveredValue12);
            recoveredValue6 = recoveredValue13;
            recoveredValue7 = recoveredValue14;
            continue looprecoveredValue8;
         }
      }
   }

   private int spr_u2031__u233A__uFEFF__u2014_() {
      com.spire.presentation.packages.sprwmja recoveredValue0 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u25A0__u2339__uFEFF__u2014_();
      java.awt.Image recoveredValue1 = ((com.spire.presentation.packages.sprwmja)(recoveredValue0)).spr_u25A4__u251A_();
      java.awt.image.BufferedImage recoveredValue2 = (java.awt.image.BufferedImage)((java.lang.Object)(recoveredValue1));
      java.awt.image.ColorModel recoveredValue3 = ((java.awt.image.BufferedImage)(recoveredValue2)).getColorModel();
      java.awt.image.ColorModel recoveredValue4 = recoveredValue3;
      int recoveredValue5 = this.spr_u224B__u233A__uFEFF__u2014_((java.awt.image.ColorModel)(recoveredValue4));
      int recoveredValue6 = recoveredValue5;
      joinrecoveredValue7: {
if (recoveredValue5 != 5) {
         if (recoveredValue6 != 9) {
            if (recoveredValue6 != 6) {
               joinrecoveredValue8: {
         if (recoveredValue6 != 3) {
                  
                  break joinrecoveredValue8;
               } else {
                  int recoveredValue10 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_;
                  int recoveredValue11 = (recoveredValue10 | 128);
                  ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_ = recoveredValue11;
                  
                  break joinrecoveredValue8;
               }
               }
               
               break joinrecoveredValue7;
            } else {
               int recoveredValue14 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_;
               int recoveredValue15 = (recoveredValue14 | 64);
               ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_ = recoveredValue15;
               
               break joinrecoveredValue7;
            }
         } else {
            int recoveredValue17 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_;
            int recoveredValue18 = (recoveredValue17 | 32);
            ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_ = recoveredValue18;
            
            break joinrecoveredValue7;
         }
      } else {
         int recoveredValue20 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_;
         int recoveredValue21 = (recoveredValue20 | 16);
         ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_ = recoveredValue21;
         
         break joinrecoveredValue7;
      }
      }
      boolean recoveredValue23 = ((java.awt.image.ColorModel)(recoveredValue4)).hasAlpha();
      joinrecoveredValue24: {
if ((recoveredValue23 ? 1 : 0) == 0) {
         
         break joinrecoveredValue24;
      } else {
         int recoveredValue26 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_;
         int recoveredValue27 = (recoveredValue26 | 2);
         ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_ = recoveredValue27;
         
         break joinrecoveredValue24;
      }
      }
      com.spire.presentation.packages.sprclja recoveredValue29 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2518__u2517_();
      com.spire.presentation.packages.sprclja recoveredValue30 = com.spire.presentation.packages.sprclja.spr_u25A8__u233A__uFEFF__u2014_();
      boolean recoveredValue31 = ((com.spire.presentation.packages.sprclja)(recoveredValue29)).equals((java.lang.Object)(recoveredValue30));
      joinrecoveredValue32: {
if ((recoveredValue31 ? 1 : 0) != 0) {
         
         break joinrecoveredValue32;
      } else {
         com.spire.presentation.packages.sprwmja recoveredValue34 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u25A0__u2339__uFEFF__u2014_();
         float recoveredValue35 = ((com.spire.presentation.packages.sprwmja)(recoveredValue34)).spr_u2026__u2513_();
         int recoveredValue36 = (recoveredValue35 > 0.0F ? 1 : recoveredValue35 == 0.0F ? 0 : -1);
         if (recoveredValue36 > 0) {
            int recoveredValue37 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_;
            int recoveredValue38 = (recoveredValue37 | 4096);
            ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_ = recoveredValue38;
            
            break joinrecoveredValue32;
         } else {
            com.spire.presentation.packages.sprwmja recoveredValue40 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u25A0__u2339__uFEFF__u2014_();
            float recoveredValue41 = ((com.spire.presentation.packages.sprwmja)(recoveredValue40)).spr_u2544__u250F_();
            int recoveredValue42 = (recoveredValue41 > 0.0F ? 1 : recoveredValue41 == 0.0F ? 0 : -1);
            if (recoveredValue42 <= 0) {
               
               break joinrecoveredValue32;
            } else {
               int recoveredValue44 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_;
               int recoveredValue45 = (recoveredValue44 | 4096);
               ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_ = recoveredValue45;
               
               break joinrecoveredValue32;
            }
         }
      }
      }
      com.spire.presentation.packages.sprclja recoveredValue47 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2518__u2517_();
      com.spire.presentation.packages.sprclja recoveredValue48 = com.spire.presentation.packages.sprclja.spr_u06E9__u233A__uFEFF__u2014_();
      boolean recoveredValue49 = ((com.spire.presentation.packages.sprclja)(recoveredValue47)).equals((java.lang.Object)(recoveredValue48));
      joinrecoveredValue50: {
if ((recoveredValue49 ? 1 : 0) == 0) {
         
         break joinrecoveredValue50;
      } else {
         int recoveredValue52 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_;
         int recoveredValue53 = (recoveredValue52 | 8);
         ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_ = recoveredValue53;
         
         break joinrecoveredValue50;
      }
      }
      int recoveredValue55 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2026_;
      return (int)(recoveredValue55);
   }

   private int spr_u224B__u233A__uFEFF__u2014_(java.awt.image.ColorModel arg0) {
      com.spire.presentation.packages.sprclja recoveredValue0 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u2518__u2517_();
      com.spire.presentation.packages.sprclja recoveredValue1 = com.spire.presentation.packages.sprclja.spr_u06E9__u233A__uFEFF__u2014_();
      boolean recoveredValue2 = ((com.spire.presentation.packages.sprclja)(recoveredValue0)).equals((java.lang.Object)(recoveredValue1));
      if ((recoveredValue2 ? 1 : 0) == 0) {
         java.awt.color.ColorSpace recoveredValue3 = ((java.awt.image.ColorModel)(arg0)).getColorSpace();
         int recoveredValue4 = ((java.awt.color.ColorSpace)(recoveredValue3)).getType();
         return (int)(recoveredValue4);
      } else {
         java.awt.color.ColorSpace recoveredValue5 = ((java.awt.image.ColorModel)(arg0)).getColorSpace();
         int recoveredValue6 = ((java.awt.color.ColorSpace)(recoveredValue5)).getType();
         if (recoveredValue6 != 5) {
            java.awt.color.ColorSpace recoveredValue7 = ((java.awt.image.ColorModel)(arg0)).getColorSpace();
            int recoveredValue8 = ((java.awt.color.ColorSpace)(recoveredValue7)).getType();
            return (int)(recoveredValue8);
         } else {
            int recoveredValue9 = ((java.awt.image.ColorModel)(arg0)).getPixelSize();
            if (!(recoveredValue9 != 24)) {
               return (int)(3);
            }
            java.awt.color.ColorSpace recoveredValue10 = ((java.awt.image.ColorModel)(arg0)).getColorSpace();
            int recoveredValue11 = ((java.awt.color.ColorSpace)(recoveredValue10)).getType();
            return (int)(recoveredValue11);
         }
      }
   }

   private void spr_u2530__u233A__uFEFF__u2014_(com.spire.presentation.packages.sprcmja arg0, java.awt.image.BufferedImage arg1, java.awt.image.IndexColorModel arg2) {
      boolean recoveredValue0 = this.spr_u2517__u233A__uFEFF__u2014_((com.spire.presentation.packages.sprcmja)(arg0));
      boolean recoveredValue1 = recoveredValue0;
      int recoveredValue2 = ((java.awt.image.IndexColorModel)(arg2)).getNumComponents();
      int recoveredValue3 = recoveredValue2;
      int recoveredValue9;
      joinrecoveredValue4: {
if (recoveredValue2 >= 4) {
         recoveredValue9 = (int)(recoveredValue3);
         break joinrecoveredValue4;
      } else {
         if ((recoveredValue1 ? 1 : 0) == 0) {
            recoveredValue9 = (int)(recoveredValue3);
            break joinrecoveredValue4;
         } else {
            int recoveredValue7 = recoveredValue3 + (1);
            recoveredValue9 = (int)(recoveredValue7);
            break joinrecoveredValue4;
         }
      }
      }
      int recoveredValue10 = ((java.awt.image.IndexColorModel)(arg2)).getMapSize();
      int recoveredValue11 = recoveredValue10;
      int recoveredValue12 = (recoveredValue10 * recoveredValue9);
      byte[] recoveredValue13 = new byte[recoveredValue12];
      byte[] recoveredValue14 = recoveredValue13;
      int recoveredValue15 = 0;
      int recoveredValue16 = (int)(recoveredValue15);
      int recoveredValue17 = (int)(0);
      looprecoveredValue18: while (true) {
         if (recoveredValue17 >= recoveredValue11) {
            int recoveredValue20;
            com.spire.presentation.packages.sprmqja[] recoveredValue21;
            int recoveredValue22;
            int recoveredValue28;
            java.awt.image.IndexColorModel recoveredValue29 = new java.awt.image.IndexColorModel((switch (0) { default -> {
               recoveredValue20 = ((java.awt.image.IndexColorModel)(arg2)).getPixelSize();
               recoveredValue21 = ((com.spire.presentation.packages.sprcmja)(arg0)).spr_u2510__u2013_();
               recoveredValue22 = recoveredValue21.length;
               joinrecoveredValue23: {
      if ((recoveredValue1 ? 1 : 0) != 0) {
               recoveredValue28 = (int)(1);
               break joinrecoveredValue23;
            } else {
               boolean recoveredValue25 = ((java.awt.image.IndexColorModel)(arg2)).hasAlpha();
               if ((recoveredValue25 ? 1 : 0) == 0) {
                  recoveredValue28 = (int)(0);
                  break joinrecoveredValue23;
               } else {
                  recoveredValue28 = (int)(1);
                  break joinrecoveredValue23;
               }
            }
            }
               yield (int)(recoveredValue20);
            } }), (int)(recoveredValue22), (byte[])(recoveredValue14), (int)(0), (boolean)(((recoveredValue28 & 1) != 0)));
            java.awt.image.IndexColorModel recoveredValue30 = recoveredValue29;
            this.spr_u3180__u233A__uFEFF__u2014_((java.awt.image.BufferedImage)(arg1), (java.awt.image.IndexColorModel)(recoveredValue30));
            return;
         } else {
            com.spire.presentation.packages.sprmqja[] recoveredValue31 = ((com.spire.presentation.packages.sprcmja)(arg0)).spr_u2510__u2013_();
            com.spire.presentation.packages.sprmqja[] recoveredValue32 = ((com.spire.presentation.packages.sprcmja)(arg0)).spr_u2510__u2013_();
            int recoveredValue33 = recoveredValue32.length;
            int recoveredValue34 = (recoveredValue16 % recoveredValue33);
            com.spire.presentation.packages.sprmqja recoveredValue35 = recoveredValue31[recoveredValue34];
            com.spire.presentation.packages.sprmqja recoveredValue36 = recoveredValue35;
            int recoveredValue37 = (recoveredValue16 * recoveredValue9);
            byte recoveredValue38 = ((com.spire.presentation.packages.sprmqja)(recoveredValue36)).spr_u2557__uFE3C_();
            recoveredValue14[recoveredValue37] = recoveredValue38;
            int recoveredValue39 = (recoveredValue16 * recoveredValue9);
            int recoveredValue40 = (recoveredValue39 + 1);
            byte recoveredValue41 = ((com.spire.presentation.packages.sprmqja)(recoveredValue36)).spr_u2584__u2020_();
            recoveredValue14[recoveredValue40] = recoveredValue41;
            int recoveredValue42 = (recoveredValue16 * recoveredValue9);
            int recoveredValue43 = (recoveredValue42 + 2);
            byte recoveredValue44 = ((com.spire.presentation.packages.sprmqja)(recoveredValue36)).spr_u2512__u00AC_();
            recoveredValue14[recoveredValue43] = recoveredValue44;
            joinrecoveredValue45: {
      if (recoveredValue9 <= 3) {
               
               break joinrecoveredValue45;
            } else {
               int recoveredValue47 = (recoveredValue16 * recoveredValue9);
               int recoveredValue48 = (recoveredValue47 + 3);
               byte recoveredValue49 = ((com.spire.presentation.packages.sprmqja)(recoveredValue36)).spr_u2026__u00A9_();
               recoveredValue14[recoveredValue48] = recoveredValue49;
               
               break joinrecoveredValue45;
            }
            }
            int recoveredValue51 = recoveredValue16 + (1);
            int recoveredValue52 = (int)(recoveredValue51);
            int recoveredValue53 = (int)(recoveredValue51);
            recoveredValue16 = recoveredValue52;
            recoveredValue17 = recoveredValue53;
            continue looprecoveredValue18;
         }
      }
   }

   private void spr_u3180__u233A__uFEFF__u2014_(java.awt.image.BufferedImage arg0, java.awt.image.IndexColorModel arg1) {
      java.awt.image.BufferedImage recoveredValue5 = new java.awt.image.BufferedImage((int)((((java.awt.image.BufferedImage)(arg0)).getWidth((java.awt.image.ImageObserver)(null)))), (int)((((java.awt.image.BufferedImage)(arg0)).getHeight((java.awt.image.ImageObserver)(null)))), (int)((com.spire.presentation.packages.sprgmja.spr_u2538__u233A__uFEFF__u2014_((int)((((com.spire.presentation.packages.sprgmja)(this)).spr_u2582__u2517_()))))), (java.awt.image.IndexColorModel)(arg1));
      java.awt.image.BufferedImage recoveredValue6 = recoveredValue5;
      java.awt.image.Raster recoveredValue7 = ((java.awt.image.BufferedImage)(arg0)).getData();
      ((java.awt.image.BufferedImage)(recoveredValue6)).setData((java.awt.image.Raster)(recoveredValue7));
      com.spire.presentation.packages.sprwmja recoveredValue8 = ((com.spire.presentation.packages.sprgmja)(this)).spr_u25A0__u2339__uFEFF__u2014_();
      ((com.spire.presentation.packages.sprwmja)(recoveredValue8)).spr_u233C__u233A__uFEFF__u2014_((java.awt.Image)(recoveredValue6));
      return;
   }

   private boolean spr_u2517__u233A__uFEFF__u2014_(com.spire.presentation.packages.sprcmja arg0) {
      com.spire.presentation.packages.sprmqja[] recoveredValue0 = ((com.spire.presentation.packages.sprcmja)(arg0)).spr_u2510__u2013_();
      com.spire.presentation.packages.sprmqja[] recoveredValue1 = recoveredValue0;
      int recoveredValue2 = recoveredValue0.length;
      int recoveredValue3 = recoveredValue2;
      int recoveredValue4 = 0;
      int recoveredValue5 = (int)(recoveredValue4);
      int recoveredValue6 = (int)(0);
      looprecoveredValue7: while (true) {
         if (recoveredValue6 >= recoveredValue3) {
            return ((0 & 1) != 0);
         } else {
            com.spire.presentation.packages.sprmqja recoveredValue8 = recoveredValue1[recoveredValue5];
            byte recoveredValue9 = ((com.spire.presentation.packages.sprmqja)(recoveredValue8)).spr_u2026__u00A9_();
            if (!(recoveredValue9 != 0)) {
               return ((1 & 1) != 0);
            }
            int recoveredValue10 = recoveredValue5 + (1);
            int recoveredValue11 = (int)(recoveredValue10);
            int recoveredValue12 = (int)(recoveredValue10);
            recoveredValue5 = recoveredValue11;
            recoveredValue6 = recoveredValue12;
            continue looprecoveredValue7;
         }
      }
   }
}
