package com.spire.presentation.printing;

import com.spire.presentation.packages.sprjhq;

public class PrinterSettings extends sprjhq {
   private PageSettings spr_u2031_ = new PageSettings();

   public PageSettings getDefaultPageSettings() {
      return this.spr_u2031_;
   }

   @Override
   public int getFromPage() {
      return super.getFromPage();
   }

   @Override
   public void setToPage(int i) {
      super.setToPage(i);
   }

   @Override
   public void setPrintRange(int i) {
      super.setPrintRange(i);
   }

   @Override
   public void setCopies(short i) {
      super.setCopies((short)i);
   }

   @Override
   public void setMinimumPage(int i) {
      super.setMinimumPage(i);
   }

   @Override
   public void setMaximumPage(int i) {
      super.setMaximumPage(i);
   }

   @Override
   public void setPrintFileName(String s) {
      super.setPrintFileName(s);
   }

   @Override
   public short getCopies() {
      return super.getCopies();
   }

   @Override
   public void setFromPage(int i) {
      super.setFromPage(i);
   }

   public void setDuplex(Duplex duplex) {
      super.spr_u257A__u2530_/* $VF was: spr╺┰ */(duplex.getValue());
   }

   @Override
   public int getPrintRange() {
      return super.getPrintRange();
   }

   @Override
   public void setPrintToFile(boolean i) {
      super.setPrintToFile((boolean)i);
   }

   @Override
   public int getToPage() {
      return super.getToPage();
   }

   @Override
   public String getPrintFileName() {
      return super.getPrintFileName();
   }

   @Override
   public String getPrinterName() {
      return super.getPrinterName();
   }

   @Override
   public int getMaximumPage() {
      return super.getMaximumPage();
   }

   @Override
   public int getMinimumPage() {
      return super.getMinimumPage();
   }

   @Override
   public void setPrinterName(String s) {
      super.setPrinterName(s);
   }

   public com.spire.presentation.packages.sprljq spr_u258E__u2530_() {
      com.spire.presentation.printing.PageSettings recoveredValue0 = ((com.spire.presentation.printing.PrinterSettings)(this)).getDefaultPageSettings();
      return (com.spire.presentation.packages.sprljq)(recoveredValue0);
   }

}
