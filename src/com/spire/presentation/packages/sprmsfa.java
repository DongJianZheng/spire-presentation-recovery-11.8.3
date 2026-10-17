package com.spire.presentation.packages;

import java.awt.print.PageFormat;
import java.awt.print.Pageable;
import java.awt.print.Printable;

public class sprmsfa implements Pageable {
   public final sprvpfa spr_u2031_;

   private Printable spr_u203C_;
   private PageFormat spr_u201D_;

   @Override
   public int getNumberOfPages() {
      return -1;
   }

   @Override
   public Printable getPrintable(int i) throws IndexOutOfBoundsException {
      return this.spr_u203C_;
   }

   @Override
   public PageFormat getPageFormat(int i) {
      return this.spr_u201D_;
   }

   public sprmsfa(sprvpfa sprvpfa, PageFormat pageformat, Printable printable) {
      this.spr_u2031_ = sprvpfa;
      this.spr_u201D_ = pageformat;
      this.spr_u203C_ = printable;
   }
}
