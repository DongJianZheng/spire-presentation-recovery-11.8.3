package com.spire.presentation.packages;

import java.util.Locale;
import javax.print.PrintService;
import javax.print.PrintServiceLookup;
import javax.print.DocFlavor.SERVICE_FORMATTED;
import javax.print.attribute.HashAttributeSet;
import javax.print.attribute.HashPrintRequestAttributeSet;
import javax.print.attribute.PrintRequestAttributeSet;
import javax.print.attribute.standard.CopiesSupported;
import javax.print.attribute.standard.MediaPrintableArea;
import javax.print.attribute.standard.MediaSizeName;
import javax.print.attribute.standard.PrinterName;

public class sprjpfa {
   public static PrintService spr_u2524_/* $VF was: spr┤ */(String s) {
      HashAttributeSet hashattributeset = new HashAttributeSet();
      hashattributeset.add(new PrinterName(s, Locale.getDefault()));
      PrintService[] aprintservice = PrintServiceLookup.lookupPrintServices(null, hashattributeset);
      return aprintservice.length == 0 ? null : aprintservice[0];
   }

   public static String spr_u2326__u2021__uFEFF__u2014_/* $VF was: spr⌦‡﻿— */() {
      PrintService printservice;
      return (printservice = PrintServiceLookup.lookupDefaultPrintService()) == null ? null : printservice.getName();
   }

   public static int spr_u232B__u2021__uFEFF__u2014_/* $VF was: spr⌫‡﻿— */(CopiesSupported copiessupported) {
      int[][] aint;
      if ((aint = copiessupported.getMembers()).length != 1 && aint[0].length != 2) {
         throw new sprquha(
            sprsly.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               ";\u0019\u0004\u0016\u001e\u001e\u0016W1\u0018\u0002\u001e\u0017\u0004!\u0002\u0002\u0007\u001d\u0005\u0006\u0012\u0016W\u0004\u0016\u001e\u0002\u0017"
            )
         );
      } else {
         return aint[0][1];
      }
   }

   public static sprgeja spr_u322D__u20DF__u201D__uFEFF__u2014_/* $VF was: spr㈭⃟”﻿— */(MediaPrintableArea mediaprintablearea) {
      return new sprgeja(
         mediaprintablearea.getX(25400) * 96.0F,
         mediaprintablearea.getY(25400) * 96.0F,
         mediaprintablearea.getWidth(25400) * 96.0F,
         mediaprintablearea.getHeight(25400) * 96.0F
      );
   }

   public static boolean spr_u2243__u2021__uFEFF__u2014_/* $VF was: spr≃‡﻿— */(String s) {
      return spr_u2524_/* $VF was: spr┤ */(s) != null;
   }

   public static String[] spr_u2023__u252F_/* $VF was: spr‣┯ */() {
      PrintService[] aprintservice;
      int i;
      String[] astring1 = new String[i = (aprintservice = PrintServiceLookup.lookupPrintServices(null, null)).length];
      boolean flag = true;
      String[] astring = astring1;

      int j;
      for (int k = j = 0; k < i; k = j) {
         int l = j;
         String s = aprintservice[j].getName();
         j++;
         astring[l] = s;
      }

      return astring;
   }

   public static sprgeja spr_u2590__u201D__uFEFF__u2014_/* $VF was: spr▐”﻿— */(sprljq sprljq) {
      MediaPrintableArea mediaprintablearea = new MediaPrintableArea(0, 0, 1, 1, 25400);
      sprjhq sprjhq = sprljq.spr_u00B6__u252F_/* $VF was: spr¶┯ */();
      PrintService printservice = spr_u2524_/* $VF was: spr┤ */(sprjhq.getPrinterName());
      PrintRequestAttributeSet printrequestattributeset = spr_u25D0__u201D__uFEFF__u2014_/* $VF was: spr◐”﻿— */(sprjhq);
      printrequestattributeset.add(MediaSizeName.ISO_A4);
      MediaPrintableArea[] amediaprintablearea;
      if (printservice.isAttributeCategorySupported(MediaPrintableArea.class)
         && (
               amediaprintablearea = (MediaPrintableArea[])printservice.getSupportedAttributeValues(
                  MediaPrintableArea.class, SERVICE_FORMATTED.PRINTABLE, printrequestattributeset
               )
            )
            != null
         && amediaprintablearea.length > 0
         && (mediaprintablearea = amediaprintablearea[0]) == null) {
         mediaprintablearea = (MediaPrintableArea)printservice.getDefaultAttributeValue(MediaPrintableArea.class);
      }

      return spr_u322D__u20DF__u201D__uFEFF__u2014_/* $VF was: spr㈭⃟”﻿— */(mediaprintablearea);
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 3 ^ 5;
      int k1 = (2 ^ 5) << 4 ^ 2 << 2 ^ 1;
      int l1 = (2 ^ 5) << 4 ^ (3 ^ 5) << 1;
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

   public static PrintRequestAttributeSet spr_u25D0__u201D__uFEFF__u2014_/* $VF was: spr◐”﻿— */(sprjhq sprjhq) {
      return new HashPrintRequestAttributeSet();
   }
}
