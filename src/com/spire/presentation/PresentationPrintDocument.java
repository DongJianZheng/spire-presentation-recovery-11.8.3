package com.spire.presentation;

import com.spire.presentation.packages.sprbhea;
import com.spire.presentation.packages.sprcxba;
import com.spire.presentation.packages.sprdeka;
import com.spire.presentation.packages.sprgwja;
import com.spire.presentation.packages.sprjhq;
import com.spire.presentation.packages.sprkaca;
import com.spire.presentation.packages.sprnmp;
import com.spire.presentation.packages.sprpeja;
import com.spire.presentation.packages.sprphja;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprrraa;
import com.spire.presentation.packages.sprxzja;
import com.spire.presentation.packages.sprgmja;
import com.spire.presentation.packages.sprgvja;
import com.spire.presentation.packages.sprfrja;
import com.spire.presentation.packages.sprfvja;
import com.spire.presentation.packages.sprmqja;
import com.spire.presentation.packages.sprnwba;
import com.spire.presentation.packages.sprqbga;
import com.spire.presentation.packages.sprwdda;
import com.spire.presentation.packages.sprwmja;
import com.spire.presentation.packages.sprznj;
import com.spire.presentation.packages.sprauja;
import com.spire.presentation.printing.PrintDocument;
import java.awt.Image;
import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.Collections;

public class PresentationPrintDocument extends PrintDocument {
   private Order spr_u2021_;
   private sprrraa spr_u2022_;
   private String[] spr_u00AE_;
   private sprrbca spr_u00A9_;
   public boolean spr_u2019_;
   private int spr_u00B6_;
   private int spr_u201C_;
   private ArrayList<Integer> spr_u2018_;
   private boolean spr_u2020_;
   private boolean spr_u2026_ = false;
   private int spr_u203C_;
   private PageSlideCount spr_u201D_;
   private boolean spr_u2031_;

   public PageSlideCount getSlideCountPerPageForPrint() {
      return this.spr_u201D_;
   }

   public void setSlideFrameForPrint(boolean i) {
      this.spr_u2031_ = (boolean)i;
   }

   public void setPrintOrder(Order order) {
      this.spr_u2021_ = order;
   }

   public void setGrayLevelForPrint(boolean i) {
      this.spr_u2020_ = (boolean)i;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void spr_u2591__u2153_/* $VF was: spr░⅓ */(sprdeka sprdeka) {
      super.spr_u2591__u2153_/* $VF was: spr░⅓ */(sprdeka);
      if (this.spr_u2019_) {
         this.spr_u00AE_ = this.spr_u00A9_.spr_u00A9__u2155_/* $VF was: spr©⅕ */();
         this.spr_u201D_ = this.spr_u00A9_.spr_u25A5__u2154_/* $VF was: spr▥⅔ */();
         this.spr_u2020_ = this.spr_u00A9_.spr_u2519__u2153_/* $VF was: spr┙⅓ */();
         this.spr_u2031_ = this.spr_u00A9_.spr_u2521__u2155_/* $VF was: spr┡⅕ */();
         this.spr_u2021_ = this.spr_u00A9_.spr_u253B__u2154_/* $VF was: spr┻⅔ */();
         this.spr_u201D_ = this.spr_u00A9_.spr_u25A5__u2154_/* $VF was: spr▥⅔ */();
      }

      if (this.spr_u00AE_ != null && this.spr_u00AE_.length > 0 && this.spr_u2018_.size() == 0) {
         int a;
         for (int l1 = a = 0; l1 < this.spr_u00AE_.length; l1 = ++a) {
            String ax;
            if ((ax = this.spr_u00AE_[a].trim()).contains("-")) {
               int axx = ax.indexOf("-");
               int axxx = Integer.parseInt(ax.substring(0, axx).trim());
               int l = Integer.parseInt(ax.substring(axx + 1).trim());

               for (int k1 = axxx; k1 <= l; k1 = axxx) {
                  this.spr_u2018_.add(axxx++);
               }
            } else {
               this.spr_u2018_.add(Integer.parseInt(ax));
            }
         }

         Collections.sort(this.spr_u2018_);
         this.spr_u203C_ = this.spr_u2018_.get(0);
         this.spr_u00B6_ = this.spr_u2018_.get(this.spr_u2018_.size() - 1);
      }

      if (this.spr_u201D_ != null && this.spr_u201D_.name() != null && PageSlideCount.valueOf(this.spr_u201D_.name()).getValue() != -1) {
         int i1 = this.spr_u201D_.getValue();
         sprphja sprphja = new sprphja((float)sprnmp.spr_u253C__u252B_/* $VF was: spr┼┫ */(7.5), (float)sprnmp.spr_u253C__u252B_/* $VF was: spr┼┫ */(10.0));
         sprphja sprphjax = new sprphja();
         sprphjax.spr_u2339__u00AC_/* $VF was: spr⌹¬ */((float)sprnmp.spr_u25A4__u2523_/* $VF was: spr▤┣ */(sprphja.spr_u222B__u00AC_/* $VF was: spr∫¬ */()));
         sprphjax.spr_u2581__u2539_/* $VF was: spr▁┹ */((float)sprnmp.spr_u25A4__u2523_/* $VF was: spr▤┣ */(sprphja.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()));
         new sprphja();
         sprpeja[] asprpeja3 = new sprpeja[i1];
         boolean flag = true;
         sprpeja[] asprpeja1 = asprpeja3;
         boolean j1 = sprcxba.spr_u2031_;
         switch (sprkaca.spr_u2031_[this.spr_u201D_.ordinal()]) {
            case 1:

               boolean flag2 = false;
               asprpeja1[0] = new sprpeja(80, 335, 665, 500);
               this.spr_u2122__u2153_/* $VF was: spr™⅓ */(sprdeka, asprpeja1, false);
               return;
            case 2:
               asprpeja1[0] = new sprpeja(160, 150, 480, 360);
               asprpeja1[1] = new sprpeja(160, 600, 480, 360);
               this.spr_u2122__u2153_/* $VF was: spr™⅓ */(sprdeka, asprpeja1, false);
               return;
            case 3:
               asprpeja1[0] = new sprpeja(80, 140, 318, 240);
               asprpeja1[1] = new sprpeja(80, 466, 318, 240);
               asprpeja1[2] = new sprpeja(80, 792, 318, 240);
               this.spr_u2122__u2153_/* $VF was: spr™⅓ */(sprdeka, asprpeja1, true);
               return;
            case 4:
               PresentationPrintDocument presentationprintdocument3;
               if (this.spr_u2021_ == Order.Horizontal) {
                  presentationprintdocument3 = this;
                  asprpeja1[0] = new sprpeja(80, 222, 318, 238);
                  asprpeja1[1] = new sprpeja(430, 222, 318, 238);
                  asprpeja1[2] = new sprpeja(80, 710, 318, 238);
                  asprpeja1[3] = new sprpeja(430, 710, 318, 238);
               } else {
                  if (this.spr_u2021_ == Order.Vertical) {
                     asprpeja1[0] = new sprpeja(80, 222, 318, 238);
                     asprpeja1[1] = new sprpeja(80, 710, 318, 238);
                     asprpeja1[2] = new sprpeja(430, 222, 318, 238);
                     asprpeja1[3] = new sprpeja(430, 710, 318, 238);
                  }

                  presentationprintdocument3 = this;
               }

               presentationprintdocument3.spr_u2122__u2153_/* $VF was: spr™⅓ */(sprdeka, asprpeja1, false);
               return;
            case 5:
               PresentationPrintDocument presentationprintdocument2;
               if (this.spr_u2021_ == Order.Horizontal) {
                  presentationprintdocument2 = this;
                  asprpeja1[0] = new sprpeja(80, 140, 316, 238);
                  asprpeja1[1] = new sprpeja(430, 140, 316, 238);
                  asprpeja1[2] = new sprpeja(80, 466, 316, 238);
                  asprpeja1[3] = new sprpeja(430, 466, 316, 238);
                  asprpeja1[4] = new sprpeja(80, 792, 316, 238);
                  asprpeja1[5] = new sprpeja(430, 792, 316, 238);
               } else {
                  if (this.spr_u2021_ == Order.Vertical) {
                     asprpeja1[0] = new sprpeja(80, 140, 316, 238);
                     asprpeja1[1] = new sprpeja(80, 466, 316, 238);
                     asprpeja1[2] = new sprpeja(80, 792, 316, 238);
                     asprpeja1[3] = new sprpeja(430, 140, 316, 238);
                     asprpeja1[4] = new sprpeja(430, 466, 316, 238);
                     asprpeja1[5] = new sprpeja(430, 792, 316, 238);
                  }

                  presentationprintdocument2 = this;
               }

               presentationprintdocument2.spr_u2122__u2153_/* $VF was: spr™⅓ */(sprdeka, asprpeja1, false);
               return;
            case 6:
               PresentationPrintDocument presentationprintdocument1;
               if (this.spr_u2021_ == Order.Horizontal) {
                  presentationprintdocument1 = this;
                  asprpeja1[0] = new sprpeja(80, 185, 201, 150);
                  asprpeja1[1] = new sprpeja(313, 185, 201, 150);
                  asprpeja1[2] = new sprpeja(546, 185, 201, 150);
                  asprpeja1[3] = new sprpeja(80, 510, 201, 150);
                  asprpeja1[4] = new sprpeja(313, 510, 201, 150);
                  asprpeja1[5] = new sprpeja(546, 510, 201, 150);
                  asprpeja1[6] = new sprpeja(80, 835, 201, 150);
                  asprpeja1[7] = new sprpeja(313, 835, 201, 150);
                  asprpeja1[8] = new sprpeja(546, 835, 201, 150);
               } else {
                  if (this.spr_u2021_ == Order.Vertical) {
                     asprpeja1[0] = new sprpeja(80, 185, 201, 150);
                     asprpeja1[1] = new sprpeja(80, 510, 201, 150);
                     asprpeja1[2] = new sprpeja(80, 835, 201, 150);
                     asprpeja1[3] = new sprpeja(313, 185, 201, 150);
                     asprpeja1[4] = new sprpeja(313, 510, 201, 150);
                     asprpeja1[5] = new sprpeja(313, 835, 201, 150);
                     asprpeja1[6] = new sprpeja(546, 185, 201, 150);
                     asprpeja1[7] = new sprpeja(546, 510, 201, 150);
                     asprpeja1[8] = new sprpeja(546, 835, 201, 150);
                  }

                  presentationprintdocument1 = this;
               }

               presentationprintdocument1.spr_u2122__u2153_/* $VF was: spr™⅓ */(sprdeka, asprpeja1, false);
               return;
            default:
               asprpeja1[0] = new sprpeja(80, 335, 665, 500);
               this.spr_u2122__u2153_/* $VF was: spr™⅓ */(sprdeka, asprpeja1, false);
         }
      } else {
         float f2 = sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u2122__u2013_/* $VF was: spr™– */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
               * sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u2328__u252F_/* $VF was: spr⌨┯ */().spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */()
            / 100.0F;
         float f3 = sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u2122__u2013_/* $VF was: spr™– */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
               * sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u2328__u252F_/* $VF was: spr⌨┯ */().spr_u3181_()
            / 100.0F;
         float f4 = this.spr_u2026_
            ? this.spr_u00A9_.spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()
            : this.spr_u2022_.spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u222B__u00AC_/* $VF was: spr∫¬ */();
         float f5 = this.spr_u2026_
            ? this.spr_u00A9_.spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2020__u2153_/* $VF was: spr†⅓ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
            : this.spr_u2022_.spr_u2539__u2589_/* $VF was: spr┹▉ */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
         float f6 = f2 / f4;
         float f = f3 / f5;
         float f1 = f4 / f5;
         if (f6 < f) {
            f5 = (f4 = sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u2122__u2013_/* $VF was: spr™– */().spr_u222B__u00AC_/* $VF was: spr∫¬ */()) / f1;
         } else {
            f4 = (f5 = sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u2122__u2013_/* $VF was: spr™– */().spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()) * f1;
         }

         sprpeja[] asprpeja2 = new sprpeja[1];
         boolean flag1 = true;
         sprpeja[] a = asprpeja2;
         a[0] = new sprpeja(
            0,
            0,
            (int)(f4 - sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u2440__u252F_/* $VF was: spr⑀┯ */() * 2.5F),
            (int)(f5 - sprdeka.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().spr_u222E__u252F_/* $VF was: spr∮┯ */() * 2.5F)
         );
         this.spr_u2122__u2153_/* $VF was: spr™⅓ */(sprdeka, a, false);
      }
   }

   public PresentationPrintDocument(sprrraa sprrraa) {
      this.spr_u2018_ = new ArrayList<>();
      if (sprrraa == null) {
         throw new NullPointerException("presentation");
      }

      this.spr_u2022_ = sprrraa;
      this.spr_u2026_ = false;
   }

   @Override
   public void print() {
      if (sprcxba.spr_u215E__u3027_/* $VF was: spr⅞〧 */() && this.spr_u00A9_.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().getCount() > 10 && this.getPrinterSettings().getToPage() > 10) {
         this.getPrinterSettings().setPrintRange(2);
         this.getPrinterSettings().setToPage(10);
      }

      super.print();
   }

   @Override
   public void spr_u2447__u2153_/* $VF was: spr⑇⅓ */(sprxzja sprxzja) {
      sprjhq a = this.getPrinterSettings();
      super.spr_u2447__u2153_/* $VF was: spr⑇⅓ */(sprxzja);
      switch (a.getPrintRange()) {
         case 0:

            this.spr_u203C_ = 1;
            this.spr_u00B6_ = this.spr_u2026_ ? this.spr_u00A9_.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().getCount() : this.spr_u2022_.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().spr_u253F__u3180_/* $VF was: spr┿ㆀ */();
            return;
         case 2:
            this.spr_u203C_ = a.getFromPage();
            this.spr_u00B6_ = a.getToPage();
            return;
         default:
            throw new IllegalStateException(sprbhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("V#p8s=l?w(gms?j#wmq,m*fc"));
      }
   }

   public void selectSlidesForPrint(String... astring) {
      this.spr_u00AE_ = astring;
   }

   public void setSlideCountPerPageForPrint(PageSlideCount pageslidecount) {
      this.spr_u201D_ = pageslidecount;
   }

   @Override
   public void spr_u2506__u2153_/* $VF was: spr┆⅓ */(sprgwja sprgwja) {
      super.spr_u2506__u2153_/* $VF was: spr┆⅓ */(sprgwja);
      sprgwja.spr_u2591__u2449__uFEFF__u2014_/* $VF was: spr░⑉﻿— */().setLandscape(new sprjhq().spr_u258E__u2530_/* $VF was: spr▎┰ */().getLandscape());
   }

   public boolean isGrayLevelForPrint() {
      return this.spr_u2020_;
   }

   public PresentationPrintDocument(sprrbca sprrbca) {
      this.spr_u2018_ = new ArrayList<>();
      if (sprrbca == null) {
         throw new NullPointerException("presentation");
      }

      this.spr_u00A9_ = sprrbca;
      this.spr_u2026_ = true;
   }

   public boolean isSlideFrameForPrint() {
      return this.spr_u2031_;
   }

   public Order getPrintOrder() {
      return this.spr_u2021_;
   }

   public PresentationPrintDocument(Presentation presentation) {
      this.spr_u2018_ = new ArrayList<>();
      if (presentation == null) {
         throw new NullPointerException("presentation");
      }

      this.spr_u00A9_ = presentation.spr_u2547__u2154_/* $VF was: spr╇⅔ */();
      this.spr_u2026_ = true;
   }


   private sprgmja spr_u2326__u2154_/* $VF was: spr⌦⅔ */(sprgmja image) throws sprwdda {
      BufferedImage a = image.spr_u2593__u233A__uFEFF__u2014_/* $VF was: spr▓⌺﻿— */();
      int ax = image.spr_u222B__u00AC_/* $VF was: spr∫¬ */();
      int axx = image.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */();
      BufferedImage axxx = new BufferedImage(ax, axx, a.getType());

      int axxxx;
      int axxxxx;
      for (int var10000 = axxxx = 0; var10000 < ax; var10000 = ++axxxx) {
         for (int var13 = axxxxx = 0; var13 < axx; var13 = axxxxx) {
            int axxxxxx;
            int axxxxxxx = (axxxxxx = a.getRGB(axxxx, axxxxx)) >> 16 & 0xFF;
            int axxxxxxxx = axxxxxx >> 8 & 0xFF;
            int axxxxxxxxx = axxxxxx & 0xFF;
            int axxxxxxxxxx = (int)(0.3 * axxxxxxx + 0.59 * axxxxxxxx + 0.11 * axxxxxxxxx);
            axxx.setRGB(axxxx, axxxxx++, spr_u2556__u2153_/* $VF was: spr╖⅓ */(0, axxxxxxxxxx, axxxxxxxxxx, axxxxxxxxxx));
         }
      }

      return this.spr_u201D__u2153_/* $VF was: spr”⅓ */(axxx, image);
   }

   private float spr_u215E__u3028_/* $VF was: spr⅞〨 */(Image nativeObject, String name) {
      Object a;
      return (a = nativeObject.getProperty(name, null)) != null && !Image.UndefinedProperty.equals(a) && a instanceof Float
         ? (Float)a
         : sprqbga.spr_u322E__u20DE__u2046__uFEFF__u2014_/* $VF was: spr㈮⃞⁆﻿— */();
   }

   private sprgmja spr_u201D__u2153_/* $VF was: spr”⅓ */(Image image, sprgmja msImage) {
      sprwmja a = new sprwmja(
         image,
         null,
         msImage.spr_u2518__u2517_/* $VF was: spr┘┗ */(),
         this.spr_u215E__u3028_/* $VF was: spr⅞〨 */(image, sprznj.spr_u2156__u201C_/* $VF was: spr⅖“ */("|}qU")),
         this.spr_u215E__u3028_/* $VF was: spr⅞〨 */(image, sprbhea.spr_u2156__u201C_/* $VF was: spr⅖“ */("g=j\u0014")),
         sprauja.spr_u2528__u2511_/* $VF was: spr┨┑ */()
      );
      msImage.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u222D_/* $VF was: spr∭ */();
      msImage.spr_u21A0__u00AC_/* $VF was: spr↠¬ */().spr_u2500__u233A__uFEFF__u2014_/* $VF was: spr─⌺﻿— */(a);
      return msImage;
   }

   private void spr_u2122__u2153_/* $VF was: spr™⅓ */(sprdeka e, sprpeja[] locations, boolean isThree) {
      int a;
      for (int var10000 = a = 0; var10000 < locations.length && this.spr_u203C_ <= this.spr_u00B6_; var10000 = ++a) {
         sprpeja ax = locations[a];
         sprgmja axx = null;

         label86: {
            try {
               axx = this.spr_u2026_
                  ? ((sprnwba)this.spr_u00A9_.spr_u250A__u3181_/* $VF was: spr┊ㆁ */().get(this.spr_u203C_ - 1)).spr_u2532__u2153_/* $VF was: spr┲⅓ */(2.0F, 2.0F)
                  : this.spr_u2022_.spr_u2555__u3181_/* $VF was: spr╕ㆁ */(this.spr_u203C_).spr_u3181__u322D__u20DF_/* $VF was: sprㆁ㈭⃟ */(2.0, 2.0);
            } catch (Exception var12) {
               
               var12.printStackTrace();
               break label86;
            }

            
         }

         if (this.spr_u2020_) {
            e.spr_u2243__u2026_/* $VF was: spr≃… */().spr_u2326__u00B6_/* $VF was: spr⌦¶ */(this.spr_u2326__u2154_/* $VF was: spr⌦⅔ */(axx), ax);
         } else {
            e.spr_u2243__u2026_/* $VF was: spr≃… */().spr_u2326__u00B6_/* $VF was: spr⌦¶ */(axx, ax);
         }

         sprfvja axxx;
         label81: {
            axxx = new sprfvja(sprmqja.spr_u254B__u25A1_/* $VF was: spr╋□ */());
            if (this.spr_u2031_) {
               if (this.spr_u201D_ != null && this.spr_u201D_.name() != null && PageSlideCount.valueOf(this.spr_u201D_.name()).getValue() != -1) {
                  
                  e.spr_u2243__u2026_/* $VF was: spr≃… */()
                     .spr_u2530__u00B6_/* $VF was: spr┰¶ */(
                        axxx, ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */(), ax.spr_u3181_(), ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */(), ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                     );
                  break label81;
               }

               e.spr_u2243__u2026_/* $VF was: spr≃… */()
                  .spr_u2530__u00B6_/* $VF was: spr┰¶ */(
                     axxx, ax.spr_u2546__uFEFF__u2014_/* $VF was: spr╆﻿— */() + 5, ax.spr_u3181_() + 5, ax.spr_u222B__u00AC_/* $VF was: spr∫¬ */() - 10, ax.spr_u2525__uFEFF__u2014_/* $VF was: spr┥﻿— */()
                  );
            }

            
         }

         int axxxx;
         if (this.spr_u201D_ == PageSlideCount.Three) {
            for (int var15 = axxxx = 0; var15 < 7; var15 = axxxx) {
               sprgvja[] var16 = new sprgvja[2];
               boolean var10002 = true;
               sprgvja[] axxxxx = var16;
               sprgvja axxxxxx = new sprgvja();
               axxxxxx.spr_u253E__u2122_/* $VF was: spr┾™ */(430);
               axxxxxx.spr_u2122__u00A7_/* $VF was: spr™§ */(locations[a].spr_u3181_() + (axxxx + 1) * 34);
               sprgvja axxxxxxx = new sprgvja();
               axxxxxxx.spr_u253E__u2122_/* $VF was: spr┾™ */(747);
               axxxxxxx.spr_u2122__u00A7_/* $VF was: spr™§ */(locations[a].spr_u3181_() + (axxxx + 1) * 34);
               axxxxx[0] = axxxxxx;
               axxxxx[1] = axxxxxxx;
               sprfrja var17 = e.spr_u2243__u2026_/* $VF was: spr≃… */();
               axxxx++;
               var17.spr_u2545__u00A7_/* $VF was: spr╅§ */(axxx, axxxxxx, axxxxxxx);
            }
         }

         this.spr_u201C_++;
         if (this.spr_u2018_.size() > 0 && this.spr_u201C_ < this.spr_u2018_.size()) {
            this.spr_u203C_ = this.spr_u2018_.get(this.spr_u201C_);
         } else {
            this.spr_u203C_++;
         }

         if (sprcxba.spr_u2031_ && this.spr_u203C_ > 10) {
            return;
         }

         if (sprcxba.spr_u215E__u3027_/* $VF was: spr⅞〧 */() && this.spr_u203C_ > 3) {
            return;
         }
      }

      e.spr_u2531__u2449__uFEFF__u2014_/* $VF was: spr┱⑉﻿— */(this.spr_u203C_ <= this.spr_u00B6_);
   }

   private static int spr_u2556__u2153_/* $VF was: spr╖⅓ */(int alpha, int red, int green, int blue) {
      int a = 0;
      return ((((a = 0 + alpha) << 8) + red << 8) + green << 8) + blue;
   }
}
