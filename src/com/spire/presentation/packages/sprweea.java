package com.spire.presentation.packages;

import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.awt.image.BufferedImage;

public class sprweea implements Transferable {
   private final BufferedImage spr_u2031_;

   public sprweea(BufferedImage bufferedimage) {
      this.spr_u2031_ = bufferedimage;
   }

   @Override
   public DataFlavor[] getTransferDataFlavors() {
      DataFlavor[] adataflavor = new DataFlavor[1];
      boolean flag = true;
      adataflavor[0] = DataFlavor.imageFlavor;
      return adataflavor;
   }

   @Override
   public Object getTransferData(DataFlavor dataflavor) throws UnsupportedFlavorException {
      if (this.isDataFlavorSupported(dataflavor)) {
         return this.spr_u2031_;
      } else {
         throw new UnsupportedFlavorException(dataflavor);
      }
   }

   @Override
   public boolean isDataFlavorSupported(DataFlavor dataflavor) {
      return DataFlavor.imageFlavor.equals(dataflavor);
   }
}
