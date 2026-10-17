package com.spire.presentation.printing;

import com.spire.presentation.packages.sprjeca;
import com.spire.presentation.packages.sprjhq;

public class PrintDocument extends sprjeca {
   private PageSettings spr_u201D_;
   private PrinterSettings spr_u2031_ = new PrinterSettings();

   @Override
   public void print() {
      super.print();
   }

   public void setPrintController(StandardPrintController standardprintcontroller) {
      super.spr_uFE3B__u2153_/* $VF was: spr︻⅓ */(standardprintcontroller);
   }

   public void setPrintController(PreviewPrintController previewprintcontroller) {
      super.spr_uFE3B__u2153_/* $VF was: spr︻⅓ */(previewprintcontroller);
   }

   public PrinterSettings getPrinterSettings() {
      return this.spr_u2031_;
   }

   public PrintDocument() {
      this.spr_u201D_ = new PageSettings();
   }

   @Override
   public void setDocumentName(String s) {
      super.setDocumentName(s);
   }

   @Override
   public String getDocumentName() {
      return super.getDocumentName();
   }

   @Override
   public boolean getOriginAtMargins() {
      return super.getOriginAtMargins();
   }

   public PageSettings getDefaultPageSettings() {
      return this.spr_u201D_;
   }

   @Override
   public void spr_u2541__u252F_/* $VF was: spr╁┯ */(sprjhq sprjhq) {
      if (sprjhq == null) {
         sprjhq = new PrinterSettings();
      }

      if (sprjhq instanceof PrinterSettings) {
         this.spr_u2031_ = (PrinterSettings)sprjhq;
      }

      super.spr_u2541__u252F_/* $VF was: spr╁┯ */(sprjhq);
   }

   @Override
   public void setOriginAtMargins(boolean i) {
      super.setOriginAtMargins((boolean)i);
   }

   public com.spire.presentation.packages.sprjhq spr_u00B6__u252F_() {
      com.spire.presentation.printing.PrinterSettings recoveredValue0 = ((com.spire.presentation.printing.PrintDocument)(this)).getPrinterSettings();
      return (com.spire.presentation.packages.sprjhq)(recoveredValue0);
   }

   public com.spire.presentation.packages.sprljq spr_u258E__u2530_() {
      com.spire.presentation.printing.PageSettings recoveredValue0 = ((com.spire.presentation.printing.PrintDocument)(this)).getDefaultPageSettings();
      return (com.spire.presentation.packages.sprljq)(recoveredValue0);
   }

}
