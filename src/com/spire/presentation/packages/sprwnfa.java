package com.spire.presentation.packages;

import javax.print.DocFlavor;
import javax.print.FlavorException;
import javax.print.PrintException;

public class sprwnfa extends PrintException implements FlavorException {
   private DocFlavor spr_u2031_;

   @Override
   public DocFlavor[] getUnsupportedFlavors() {
      DocFlavor[] adocflavor = new DocFlavor[1];
      boolean flag = true;
      adocflavor[0] = this.spr_u2031_;
      return adocflavor;
   }

   public sprwnfa(String s, DocFlavor docflavor) {
      super(s);
      this.spr_u2031_ = docflavor;
   }
}
