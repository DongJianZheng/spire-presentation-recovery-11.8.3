package com.spire.presentation;

import com.spire.presentation.packages.spralq;
import com.spire.presentation.pdf.security.PdfConformanceLevel;
import com.spire.presentation.pdf.security.PdfSecurity;

public class SaveToPdfOption {
   private Order spr_u2018_;
   public spralq spr_u2020_;
   private PdfSecurity spr_u2026_;
   private PdfConformanceLevel spr_u203C_ = PdfConformanceLevel.None;
   private PageSlideCount spr_u201D_;
   private int spr_u2031_;

   public void setThreadsCount(int i) {
      SaveToPdfOption savetopdfoption1;
      if (i <= 1) {
         i = 1;
         savetopdfoption1 = this;
      } else {
         if (i >= 10) {
            i = 10;
         }

         savetopdfoption1 = this;
      }

      savetopdfoption1.spr_u2031_ = i;
   }

   public PageSlideCount getPageSlideCount() {
      return this.spr_u201D_;
   }

   public SaveToPdfOption() {
      this.spr_u2026_ = null;
      this.spr_u2031_ = 10;
      this.spr_u2020_ = new spralq();
      this.spr_u201D_ = PageSlideCount.One;
      this.spr_u2018_ = Order.Vertical;
   }

   public void setOrder(Order order) {
      this.spr_u2018_ = order;
   }

   public void setPageSlideCount(PageSlideCount pageslidecount) {
      this.spr_u201D_ = pageslidecount;
   }

   public PdfSecurity getPdfSecurity() {
      if (this.spr_u2026_ == null) {
         this.spr_u2026_ = new PdfSecurity();
      }

      return this.spr_u2026_;
   }

   public Order getOrder() {
      return this.spr_u2018_;
   }

   public PdfConformanceLevel getPdfConformanceLevel() {
      return this.spr_u203C_;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 2 << 3 ^ 2 ^ 5;
      int k1 = (3 ^ 5) << 4 ^ (2 ^ 5) << 1;
      int l1 = 4 << 4 ^ 5;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public void setPdfConformanceLevel(PdfConformanceLevel pdfconformancelevel) {
      this.spr_u203C_ = pdfconformancelevel;
   }

   public int getThreadsCount() {
      return this.spr_u2031_;
   }
}
