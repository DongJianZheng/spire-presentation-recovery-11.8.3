package com.spire.presentation.packages;

import java.awt.Image;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.Transferable;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;
import javax.swing.JComponent;
import javax.swing.TransferHandler;

public class sprwfea extends TransferHandler {
   public final sprglea spr_u2031_;

   @Override
   public Transferable createTransferable(JComponent jcomponent) {
      return new sprweea(sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_));
   }

   @Override
   public int getSourceActions(JComponent jcomponent) {
      return 1;
   }

   public sprwfea(sprglea sprglea) {
      this.spr_u2031_ = sprglea;
   }

   @Override
   public boolean canImport(JComponent jcomponent, DataFlavor[] adataflavor) {
      DataFlavor[] adataflavor1 = adataflavor;
      int i = adataflavor.length;

      int j;
      for (int k = j = 0; k < i; k = ++j) {
         if (adataflavor1[j].equals(DataFlavor.imageFlavor)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public boolean importData(JComponent jcomponent, Transferable transferable) {
      if (this.canImport(jcomponent, transferable.getTransferDataFlavors())) {
         try {
            Image image = (Image)transferable.getTransferData(DataFlavor.imageFlavor);
            sprglea.spr_u2524__u2120_/* $VF was: spr┤℠ */(this.spr_u2031_, sprcjea.spr_u250B__u2120_/* $VF was: spr┋℠ */(image));
            this.spr_u2031_.setIcon(new sprhfea(sprglea.spr_u233E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⌾﻿—﻿— */(this.spr_u2031_)));
            return true;
         } catch (UnsupportedFlavorException unsupportedflavorexception) {
         } catch (IOException ioexception) {
         }
      }

      return false;
   }
}
