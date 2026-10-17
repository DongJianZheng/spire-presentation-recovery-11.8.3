package com.spire.presentation.packages;


import com.spire.presentation.packages.sprhsh;
import com.spire.presentation.packages.sprmsfa;
import com.spire.presentation.packages.sprpsd;
import com.spire.presentation.packages.sprqpfa;
import com.spire.presentation.packages.sprrdia;
import com.spire.presentation.packages.sprunfa;
import java.awt.geom.AffineTransform;
import java.awt.image.RenderedImage;
import java.awt.Graphics2D;
import java.awt.HeadlessException;
import java.awt.image.BufferedImage;
import java.awt.print.Book;
import java.awt.print.PageFormat;
import java.awt.print.Pageable;
import java.awt.print.Printable;
import java.awt.print.PrinterException;
import java.awt.print.PrinterJob;
import java.io.File;
import javax.imageio.ImageIO;
import javax.print.PrintService;
import javax.print.attribute.PrintRequestAttributeSet;
import javax.print.attribute.standard.Chromaticity;
import javax.print.attribute.standard.Media;
import javax.print.attribute.standard.MediaSize;
import javax.print.attribute.standard.MediaSizeName;
import javax.print.attribute.standard.OrientationRequested;

public class sprvpfa extends PrinterJob {
   private Pageable spr_u2018_ = new Book();
   private String spr_u2020_;
   private int spr_u2026_;
   private PrintService spr_u203C_;
   private static final String spr_u201D_ = "src/test/resources/com/spire/ms/core/System/Drawing/Printing/Mock/";
   private PageFormat spr_u2031_;

   @Override
   public PageFormat validatePage(PageFormat pageformat) {
      throw new sprrdia();
   }

   @Override
   public String getUserName() {
      throw new sprrdia();
   }

   @Override
   public void setJobName(String s) {
      this.spr_u2020_ = s;
   }

   @Override
   public PageFormat pageDialog(PageFormat pageformat) throws HeadlessException {
      throw new sprrdia();
   }

   @Override
   public void setPrintable(Printable printable, PageFormat pageformat) {
      this.setPrintable(printable);
      this.spr_u2031_ = pageformat;
   }

   public String spr_u222D__u222B_/* $VF was: spr∭∫ */() {
      sprqpfa sprqpfa;
      return this.spr_u203C_ instanceof sprqpfa && (sprqpfa = (sprqpfa)this.spr_u203C_).spr_u25CD__u2515_/* $VF was: spr◍┕ */() != null
         ? sprqpfa.spr_u25CD__u2515_/* $VF was: spr◍┕ */()
         : sprpsd.spr_u2156__u201C_/* $VF was: spr⅖“ */("vB6U");
   }

   @Override
   public PageFormat defaultPage(PageFormat pageformat) {
      return pageformat;
   }

   @Override
   public void setCopies(int i) {
      this.spr_u2026_ = i;
   }

   @Override
   public synchronized void print(PrintRequestAttributeSet printrequestattributeset) {
      int i = 0;
      OrientationRequested orientationrequested = (OrientationRequested)printrequestattributeset.get(OrientationRequested.class);
      Chromaticity chromaticity = (Chromaticity)printrequestattributeset.get(Chromaticity.class);
      File file1 = new File(
         new StringBuilder()
            .insert(0, this.spr_u322E__u20DE__u251F_/* $VF was: spr㈮⃞┟ */())
            .append(this.spr_u2509__u2021_/* $VF was: spr┉‡ */())
            .append("_")
            .append(i)
            .append(this.spr_u222D__u222B_/* $VF was: spr∭∫ */())
            .toString()
      );
      BufferedImage bufferedimage;
      Graphics2D graphics2d = (bufferedimage = this.spr_u2020__u2021__uFEFF__u2014_/* $VF was: spr†‡﻿— */(
            (int)this.spr_u2031_.getPaper().getWidth(), (int)this.spr_u2031_.getPaper().getHeight(), chromaticity.equals(Chromaticity.COLOR)
         ))
         .createGraphics();
      Printable printable = this.spr_u253C__u201D__uFEFF__u2014_/* $VF was: spr┼”﻿— */().getPrintable(0);

      try {
         while (printable.print(graphics2d, this.spr_u2031_, i) == 0) {
            BufferedImage bufferedimage1 = this.spr_u2554__u201D__uFEFF__u2014_/* $VF was: spr╔”﻿— */(
               bufferedimage, MediaSize.getMediaSizeForName((MediaSizeName)printrequestattributeset.get(Media.class))
            );
            i++;
            ImageIO.write(bufferedimage1, sprhsh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0003\u000f\u0014"), file1);
            file1 = new File(
               new StringBuilder()
                  .insert(0, this.spr_u322E__u20DE__u251F_/* $VF was: spr㈮⃞┟ */())
                  .append(this.spr_u2509__u2021_/* $VF was: spr┉‡ */())
                  .append("_")
                  .append(i)
                  .append(this.spr_u222D__u222B_/* $VF was: spr∭∫ */())
                  .toString()
            );
            graphics2d = (bufferedimage = this.spr_u2020__u2021__uFEFF__u2014_/* $VF was: spr†‡﻿— */(
                  (int)this.spr_u2031_.getPaper().getWidth(), (int)this.spr_u2031_.getPaper().getHeight(), chromaticity.equals(Chromaticity.COLOR)
               ))
               .createGraphics();
         }
      } catch (Exception exception) {
         exception.printStackTrace();
      }
   }

   @Override
   public void setPrintService(PrintService printservice) {
      this.spr_u203C_ = printservice;
   }

   @Override
   public void cancel() {
      throw new sprrdia();
   }

   @Override
   public void setPageable(Pageable pageable) throws NullPointerException {
      if (pageable != null) {
         this.spr_u2018_ = pageable;
      } else {
         throw new NullPointerException();
      }
   }

   @Override
   public void print() throws PrinterException {
      throw new sprrdia();
   }

   @Override
   public boolean isCancelled() {
      throw new sprrdia();
   }

   @Override
   public String getJobName() {
      throw new sprrdia();
   }

   @Override
   public int getCopies() {
      throw new sprrdia();
   }

   @Override
   public boolean printDialog() throws HeadlessException {
      throw new sprrdia();
   }

   @Override
   public void setPrintable(Printable printable) {
      this.setPageable(new sprmsfa(this, this.defaultPage(new PageFormat()), printable));
   }

   private /* synthetic */ String spr_u322E__u20DE__u251F_() {
        sprqpfa sprqpfa2;
        if (this.spr_u203C_ instanceof sprqpfa && (sprqpfa2 = (sprqpfa)this.spr_u203C_).spr_u322E__u20DE__u251F_() != null) {
            return sprqpfa2.spr_u322E__u20DE__u251F_();
        }
        return spr_u201D_;
    }

   private /* synthetic */ String spr_u2509__u2021_() {
        sprqpfa sprqpfa2;
        if (this.spr_u203C_ instanceof sprqpfa && (sprqpfa2 = (sprqpfa)this.spr_u203C_).spr_u2591__u201D__uFEFF__u2014_() != null) {
            return sprqpfa2.spr_u2591__u201D__uFEFF__u2014_();
        }
        return sprpsd.spr_u2156__u201C_((String)"1_9U=m");
    }

   private /* synthetic */ BufferedImage spr_u2020__u2021__uFEFF__u2014_(int arg0, int arg1, boolean arg2) {
        int n = arg2 ? 1 : 11;
        return new BufferedImage(arg0, arg1, n);
    }

   private java.awt.print.Pageable spr_u253C__u201D__uFEFF__u2014_() {
      java.awt.print.Pageable recoveredValue0 = this.spr_u2018_;
      return recoveredValue0;
   }

   private java.awt.image.BufferedImage spr_u2554__u201D__uFEFF__u2014_(java.awt.image.BufferedImage arg0, javax.print.attribute.standard.MediaSize arg1) {
      java.awt.geom.AffineTransform recoveredValue1 = new java.awt.geom.AffineTransform();
      java.awt.geom.AffineTransform recoveredValue2 = recoveredValue1;
      float recoveredValue3 = ((javax.print.attribute.standard.MediaSize)(arg1)).getX((int)(1000));
      float recoveredValue4 = (recoveredValue3 * 10.0F);
      int recoveredValue5 = ((java.awt.image.BufferedImage)(arg0)).getWidth();
      float recoveredValue6 = (float)(recoveredValue5);
      float recoveredValue7 = (recoveredValue4 / recoveredValue6);
      double recoveredValue8 = (double)(recoveredValue7);
      float recoveredValue9 = ((javax.print.attribute.standard.MediaSize)(arg1)).getY((int)(1000));
      float recoveredValue10 = (recoveredValue9 * 10.0F);
      int recoveredValue11 = ((java.awt.image.BufferedImage)(arg0)).getHeight();
      float recoveredValue12 = (float)(recoveredValue11);
      float recoveredValue13 = (recoveredValue10 / recoveredValue12);
      double recoveredValue14 = (double)(recoveredValue13);
      ((java.awt.geom.AffineTransform)(recoveredValue1)).scale((double)(recoveredValue8), (double)(recoveredValue14));
      com.spire.presentation.packages.sprunfa recoveredValue16 = new com.spire.presentation.packages.sprunfa((java.awt.geom.AffineTransform)(recoveredValue2), (int)(2));
      java.awt.image.BufferedImage recoveredValue17 = ((com.spire.presentation.packages.sprunfa)(recoveredValue16)).spr_u2504__u201D__uFEFF__u2014_((java.awt.image.BufferedImage)(arg0), (java.awt.image.BufferedImage)(null));
      return (java.awt.image.BufferedImage)(recoveredValue17);
   }
}
