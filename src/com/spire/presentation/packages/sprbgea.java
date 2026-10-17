package com.spire.presentation.packages;

import com.spire.presentation.data.table.DataColumn;
import com.sun.imageio.plugins.png.PNGMetadata;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.imageio.metadata.IIOInvalidTreeException;
import javax.imageio.metadata.IIOMetadata;
import org.w3c.dom.Node;

public class sprbgea extends IIOMetadata {
   private static final int spr_u201C_ = 3;
   private static final int spr_u2018_ = 2;
   private final sprbnea spr_u2020_;
   private static final int spr_u2026_ = 0;
   private static final int spr_u203C_ = 6;
   private final boolean spr_u201D_;
   private static final int spr_u2031_ = 4;

   public sprbnea spr_u2505__u2013__uFEFF__u2014_/* $VF was: spr┅–﻿— */() {
      return this.spr_u2020_;
   }

   public String spr_u3181__uFEFF__u2014__uFEFF__u2014_/* $VF was: sprㆁ﻿—﻿— */() {
      spryiea spryiea;
      return (spryiea = this.spr_u215E__u21A0_/* $VF was: spr⅞↠ */()) == null ? "" : spryiea.spr_u246B__u2531_/* $VF was: spr⑫┱ */();
   }

   public void spr_u2541__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╁﻿—﻿— */(double d0) {
      this.spr_u2501__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr━﻿—﻿— */(d0, d0);
   }

   public sprpiea spr_u2517__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┗﻿—﻿— */() {
      return (sprpiea)this.spr_u2020_.spr_u2584__u2013__uFEFF__u2014_/* $VF was: spr▄–﻿— */("tRNS");
   }

   public double[] spr_u2327__u253A_/* $VF was: spr⌧┺ */() {
      sprwkea sprwkea;
      if ((sprwkea = this.spr_u2020_.spr_u00B6__u2013__uFEFF__u2014_/* $VF was: spr¶–﻿— */("pHYs", true)) == null) {
         double[] adouble = new double[2];
         boolean flag = true;
         adouble[0] = -1.0;
         adouble[1] = -1.0;
         return adouble;
      } else {
         return ((sprmhea)sprwkea).spr_u201C__u2013__uFEFF__u2014_/* $VF was: spr“–﻿— */();
      }
   }

   public void spr_u2501__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr━﻿—﻿— */(double d0, double d1) {
      sprmhea sprmhea = new sprmhea(this.spr_u2020_.spr_u2018_);
      sprmhea.spr_u2019__u2013__uFEFF__u2014_/* $VF was: spr’–﻿— */(d0, d1);
      this.spr_u2509__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┉﻿—﻿— */(sprmhea);
   }

   public sprzgea spr_uFE3C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr︼﻿—﻿— */() {
      return (sprzgea)this.spr_u2020_.spr_u2584__u2013__uFEFF__u2014_/* $VF was: spr▄–﻿— */("sPLT");
   }

   public void spr_u2509__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┉﻿—﻿— */(sprwkea sprwkea) {
      this.spr_u253C__u2120_/* $VF was: spr┼℠ */(sprwkea, true);
   }

   @Override
   public void mergeTree(String s, Node node) throws IIOInvalidTreeException {
      this.spr_u2556__u2120_/* $VF was: spr╖℠ */().mergeTree(s, node);
   }

   public List<sprhkea> spr_u322C__u20DD__u2120_/* $VF was: spr㈬⃝℠ */() {
      return (List<sprhkea>)(List<?>)this.spr_u2020_.spr_u2509__u2516_/* $VF was: spr┉┖ */("tEXt");
   }

   public sprdeea spr_u00AC__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr¬﻿—﻿— */(String s, String s1) {
      return this.spr_u253E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┾﻿—﻿— */(s, s1, false, false);
   }

   public List<sprmjea> spr_u2120__u2120_/* $VF was: spr℠℠ */() {
      return (List<sprmjea>)(List<?>)this.spr_u2020_.spr_u2509__u2516_/* $VF was: spr┉┖ */("zTXt");
   }

   public sprzhea spr_u2502__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr│﻿—﻿— */() {
      return (sprzhea)this.spr_u2020_.spr_u2584__u2013__uFEFF__u2014_/* $VF was: spr▄–﻿— */("hIST");
   }

   public spryiea spr_u215E__u21A0_/* $VF was: spr⅞↠ */() {
      return (spryiea)this.spr_u2020_.spr_u2584__u2013__uFEFF__u2014_/* $VF was: spr▄–﻿— */("tIME");
   }

   public sprdfea spr_u250A__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┊﻿—﻿— */() {
      return (sprdfea)this.spr_u2020_.spr_u2584__u2013__uFEFF__u2014_/* $VF was: spr▄–﻿— */("PLTE");
   }

   @Override
   public boolean isReadOnly() {
      return false;
   }

   public spruiea spr_u2155__u2120_/* $VF was: spr⅕℠ */() {
      return (spruiea)this.spr_u2020_.spr_u2584__u2013__uFEFF__u2014_/* $VF was: spr▄–﻿— */("sBIT");
   }

   public List<? extends sprdeea> spr_u2546__u2120_/* $VF was: spr╆℠ */(String s) {
      ArrayList arraylist;
      (arraylist = new ArrayList()).addAll(this.spr_u2020_.spr_u3004__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr〄﻿—﻿— */("tEXt", s));
      arraylist.addAll(this.spr_u2020_.spr_u3004__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr〄﻿—﻿— */("zTXt", s));
      arraylist.addAll(this.spr_u2020_.spr_u3004__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr〄﻿—﻿— */("iTXt", s));
      return arraylist;
   }

   public spryiea spr_u203C__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr‼﻿—﻿— */() {
      return this.spr_u2592__u2120_/* $VF was: spr▒℠ */(0);
   }

   public sprmkea spr_u2026__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr…﻿—﻿— */() {
      return (sprmkea)this.spr_u2020_.spr_u2584__u2013__uFEFF__u2014_/* $VF was: spr▄–﻿— */("iCCP");
   }

   public sprmhea spr_u246B__u2120_/* $VF was: spr⑫℠ */() {
      return (sprmhea)this.spr_u2020_.spr_u2584__u2013__uFEFF__u2014_/* $VF was: spr▄–﻿— */("pHYs");
   }

   public sprumea spr_u2553__u2120_/* $VF was: spr╓℠ */() {
      return (sprumea)this.spr_u2020_.spr_u2584__u2013__uFEFF__u2014_/* $VF was: spr▄–﻿— */("cHRM");
   }

   public sprwjea spr_u244A__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⑊﻿—﻿— */() {
      return (sprwjea)this.spr_u2020_.spr_u2584__u2013__uFEFF__u2014_/* $VF was: spr▄–﻿— */("gAMA");
   }

   public spryiea spr_u2544__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╄﻿—﻿— */(int i, int j, int k, int l, int i1, int j1) {
      spryiea spryiea = new spryiea(this.spr_u2020_.spr_u2018_);
      spryiea.spr_u2022__u2013__uFEFF__u2014_/* $VF was: spr•–﻿— */(i, j, k, l, i1, j1);
      this.spr_u253C__u2120_/* $VF was: spr┼℠ */(spryiea, true);
      return spryiea;
   }

   @Override
   public Node getAsTree(String s) {
      return this.spr_u2556__u2120_/* $VF was: spr╖℠ */().getAsTree(s);
   }

   public sprbgea(sprbnea sprbnea) {
      this.spr_u2020_ = sprbnea;
      if (sprbnea instanceof sprzcea) {
         this.spr_u201D_ = false;
      } else {
         this.spr_u201D_ = true;
      }
   }

   public com.sun.imageio.plugins.png.PNGMetadata spr_u2556__u2120_() {
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue1 = new com.sun.imageio.plugins.png.PNGMetadata();
      com.sun.imageio.plugins.png.PNGMetadata recoveredValue2 = recoveredValue1;
      this.spr_u2159__u2120_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2));
      this.spr_uFE3B__uFEFF__u2014__uFEFF__u2014_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2));
      this.spr_u25A2__u2120_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2));
      this.spr_u232D__uFEFF__u2014__uFEFF__u2014_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2));
      this.spr_u2550__uFEFF__u2014__uFEFF__u2014_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2));
      this.spr_u06E9__u2013__uFEFF__u2014_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2));
      this.spr_u2517__u2120_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2));
      this.spr_u2030__uFEFF__u2014__uFEFF__u2014_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2));
      this.spr_u2585__u2120_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2));
      this.spr_u251A__uFEFF__u2014__uFEFF__u2014_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2));
      this.spr_u2546__uFEFF__u2014__uFEFF__u2014_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2));
      this.spr_u2523__uFEFF__u2014__uFEFF__u2014_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2));
      this.spr_u25D0__u2120_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2));
      this.spr_u2531__u2120_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2));
      this.spr_u2444__uFEFF__u2014__uFEFF__u2014_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2));
      this.spr_u2543__u2120_((com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2));
      return (com.sun.imageio.plugins.png.PNGMetadata)(recoveredValue2);
   }

   @Override
   public void reset() {
   }

   public sprdeea spr_u253E__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┾﻿—﻿— */(String s, String s1, boolean i, boolean j) {
      if (j && !i) {
         throw new sprseea(sprbao.spr_u2156__u201C_/* $VF was: spr⅖“ */("e\u001ch\u0013i\t&\u001ei\u0010v\u000fc\u000eu]h\u0012h]j\u001cr\u0014h]r\u0018~\t"));
      }

      sprdeea sprdeeax;
      sprdeea sprdeea;
      if (i) {
         sprdeea = j ? (sprdeeax = new sprmjea(this.spr_u2020_.spr_u2018_)) : (sprdeeax = new sprhkea(this.spr_u2020_.spr_u2018_));
      } else {
         ((sprkmea)(sprdeeax = new sprkmea(this.spr_u2020_.spr_u2018_))).spr_u2528__u2013__uFEFF__u2014_/* $VF was: spr┨–﻿— */(s);
         sprdeea = sprdeeax;
      }

      sprdeea.spr_u250A__u2013__uFEFF__u2014_/* $VF was: spr┊–﻿— */(s, s1);
      this.spr_u253C__u2120_/* $VF was: spr┼℠ */(sprdeeax, true);
      return sprdeeax;
   }

   public void spr_u253C__u2120_/* $VF was: spr┼℠ */(sprwkea sprwkea, boolean i) {
      sprzcea sprzcea = this.spr_u2505__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┅﻿—﻿— */();
      if (this.spr_u201D_) {
         throw new sprseea(
            DataColumn.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "\u0012\u0013\u001f\u001c\u001e\u0006Q\u0001\u0014\u0006Q\u0011\u0019\u0007\u001f\u0019QHQ\u0000\u0014\u0013\u0015\u001d\u001f\u001e\bR\u001c\u0017\u0005\u0013\u0015\u0013\u0005\u0013"
            )
         );
      }

      if (i) {
         sprafea.spr_u215A__u2013__uFEFF__u2014_/* $VF was: spr⅚–﻿— */(sprzcea.spr_u00AC__u00AC__uFEFF__u2014_/* $VF was: spr¬¬﻿— */(), new sprjiea(this, sprwkea));
      }

      sprzcea.spr_u2534__u2013__uFEFF__u2014_/* $VF was: spr┴–﻿— */(sprwkea);
   }

   public sprnjea spr_u2518__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┘﻿—﻿— */() {
      return (sprnjea)this.spr_u2020_.spr_u2584__u2013__uFEFF__u2014_/* $VF was: spr▄–﻿— */("sRGB");
   }

   public List<sprkmea> spr_u2018__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr‘﻿—﻿— */() {
      return (List<sprkmea>)(List<?>)this.spr_u2020_.spr_u2509__u2516_/* $VF was: spr┉┖ */("iTXt");
   }

   public sprpiea spr_u253F__u2120_/* $VF was: spr┿℠ */() {
      sprpiea sprpiea = new sprpiea(this.spr_u2020_.spr_u2018_);
      this.spr_u2509__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┉﻿—﻿— */(sprpiea);
      return sprpiea;
   }

   public sprdfea spr_u252A__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┪﻿—﻿— */() {
      sprdfea sprdfea = new sprdfea(this.spr_u2020_.spr_u2018_);
      this.spr_u2509__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┉﻿—﻿— */(sprdfea);
      return sprdfea;
   }

   public spryiea spr_u2592__u2120_/* $VF was: spr▒℠ */(int i) {
      spryiea spryiea = new spryiea(this.spr_u2020_.spr_u2018_);
      spryiea.spr_u25A7__u2013__uFEFF__u2014_/* $VF was: spr▧–﻿— */(i);
      this.spr_u2509__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr┉﻿—﻿— */(spryiea);
      return spryiea;
   }

   public spranea spr_u2514__u2120_/* $VF was: spr└℠ */() {
      return (spranea)this.spr_u2020_.spr_u2584__u2013__uFEFF__u2014_/* $VF was: spr▄–﻿— */("bKGD");
   }

   public sprggea spr_u2523__u2120_/* $VF was: spr┣℠ */() {
      return (sprggea)this.spr_u2020_.spr_u2584__u2013__uFEFF__u2014_/* $VF was: spr▄–﻿— */("IHDR");
   }

   public String spr_u222D__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr∭﻿—﻿— */(String s) {
      List list;
      if ((list = this.spr_u2546__u2120_/* $VF was: spr╆℠ */(s)).isEmpty()) {
         return "";
      }

      StringBuilder stringbuilder = new StringBuilder();
      Iterator iterator;
      Iterator iterator1 = iterator = list.iterator();

      while (iterator1.hasNext()) {
         sprdeea sprdeea = (sprdeea)iterator.next();
         iterator1 = iterator;
         stringbuilder.append(sprdeea.spr_u2157__u2555_/* $VF was: spr⅗╕ */()).append("\n");
      }

      return stringbuilder.toString().trim();
   }

   private com.spire.presentation.packages.sprzcea spr_u2505__uFEFF__u2014__uFEFF__u2014_() {
      com.spire.presentation.packages.sprbnea recoveredValue0 = this.spr_u2020_;
      com.spire.presentation.packages.sprzcea recoveredValue1 = (com.spire.presentation.packages.sprzcea)(recoveredValue0);
      return (com.spire.presentation.packages.sprzcea)(recoveredValue1);
   }

   private void spr_u2531__u2120_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      com.spire.presentation.packages.spryiea recoveredValue0 = ((com.spire.presentation.packages.sprbgea)(this)).spr_u215E__u21A0_();
      com.spire.presentation.packages.spryiea recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         int recoveredValue2 = ((com.spire.presentation.packages.spryiea)(recoveredValue1)).spr_u2580__uFEFF__u2014__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tIME_year = recoveredValue2;
         int recoveredValue3 = ((com.spire.presentation.packages.spryiea)(recoveredValue1)).spr_u25A4__uFEFF__u2014__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tIME_month = recoveredValue3;
         int recoveredValue4 = ((com.spire.presentation.packages.spryiea)(recoveredValue1)).spr_u2541__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tIME_day = recoveredValue4;
         int recoveredValue5 = ((com.spire.presentation.packages.spryiea)(recoveredValue1)).spr_u2155__uFEFF__u2014__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tIME_hour = recoveredValue5;
         int recoveredValue6 = ((com.spire.presentation.packages.spryiea)(recoveredValue1)).spr_u252E__u253D_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tIME_minute = recoveredValue6;
         int recoveredValue7 = ((com.spire.presentation.packages.spryiea)(recoveredValue1)).spr_u2515__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tIME_second = recoveredValue7;
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tIME_present = ((1 & 1) != 0);
         return;
      } else {
         return;
      }
   }

   private void spr_u2550__uFEFF__u2014__uFEFF__u2014_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      com.spire.presentation.packages.sprwjea recoveredValue0 = ((com.spire.presentation.packages.sprbgea)(this)).spr_u244A__uFEFF__u2014__uFEFF__u2014_();
      com.spire.presentation.packages.sprwjea recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         return;
      } else {
         double recoveredValue2 = ((com.spire.presentation.packages.sprwjea)(recoveredValue1)).spr_u2547__u2593_();
         double recoveredValue3 = recoveredValue2;
         double recoveredValue4 = (recoveredValue3 * 100000.0D);
         double recoveredValue5 = (recoveredValue4 + 0.5D);
         int recoveredValue6 = (int)(recoveredValue5);
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).gAMA_gamma = recoveredValue6;
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).gAMA_present = ((1 & 1) != 0);
         return;
      }
   }

   private void spr_u2159__u2120_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      com.spire.presentation.packages.sprggea recoveredValue0 = ((com.spire.presentation.packages.sprbgea)(this)).spr_u2523__u2120_();
      com.spire.presentation.packages.sprggea recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).IHDR_present = ((1 & 1) != 0);
         int recoveredValue2 = ((com.spire.presentation.packages.sprggea)(recoveredValue1)).spr_u215F__uFEFF__u2014__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).IHDR_width = recoveredValue2;
         int recoveredValue3 = ((com.spire.presentation.packages.sprggea)(recoveredValue1)).spr_u21A1__u224B_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).IHDR_height = recoveredValue3;
         int recoveredValue4 = ((com.spire.presentation.packages.sprggea)(recoveredValue1)).spr_u222F__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).IHDR_bitDepth = recoveredValue4;
         int recoveredValue5 = ((com.spire.presentation.packages.sprggea)(recoveredValue1)).spr_u25A6__uFEFF__u2014__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).IHDR_colorType = recoveredValue5;
         int recoveredValue6 = ((com.spire.presentation.packages.sprggea)(recoveredValue1)).spr_u2155__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).IHDR_compressionMethod = recoveredValue6;
         int recoveredValue7 = ((com.spire.presentation.packages.sprggea)(recoveredValue1)).spr_u2581__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).IHDR_filterMethod = recoveredValue7;
         int recoveredValue8 = ((com.spire.presentation.packages.sprggea)(recoveredValue1)).spr_u2590__uFEFF__u2014__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).IHDR_interlaceMethod = recoveredValue8;
         return;
      } else {
         return;
      }
   }

   private void spr_uFE3B__uFEFF__u2014__uFEFF__u2014_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      com.spire.presentation.packages.sprdfea recoveredValue0 = ((com.spire.presentation.packages.sprbgea)(this)).spr_u250A__uFEFF__u2014__uFEFF__u2014_();
      com.spire.presentation.packages.sprdfea recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         byte[][] recoveredValue2 = ((com.spire.presentation.packages.sprdfea)(recoveredValue1)).spr_u2020__u250D_();
         byte[][] recoveredValue3 = recoveredValue2;
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).PLTE_present = ((1 & 1) != 0);
         byte[] recoveredValue4 = recoveredValue3[0];
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).PLTE_red = recoveredValue4;
         byte[] recoveredValue5 = recoveredValue3[1];
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).PLTE_green = recoveredValue5;
         byte[] recoveredValue6 = recoveredValue2[2];
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).PLTE_blue = recoveredValue6;
         return;
      } else {
         return;
      }
   }

   private void spr_u25A2__u2120_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      com.spire.presentation.packages.spranea recoveredValue0 = ((com.spire.presentation.packages.sprbgea)(this)).spr_u2514__u2120_();
      com.spire.presentation.packages.spranea recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         int recoveredValue2 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).IHDR_colorType;
         if (recoveredValue2 != 3) {
            int recoveredValue3 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).IHDR_colorType;
            if (recoveredValue3 == 0) {
               ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).bKGD_colorType = 0;
               int recoveredValue4 = ((com.spire.presentation.packages.spranea)(recoveredValue1)).spr_uFEFF__u2014__u2013__uFEFF__u2014_();
               ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).bKGD_gray = recoveredValue4;
               ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).bKGD_present = ((1 & 1) != 0);
               return;
            } else {
               int recoveredValue5 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).IHDR_colorType;
               if (recoveredValue5 != 4) {
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).bKGD_colorType = 2;
                  int[] recoveredValue6 = ((com.spire.presentation.packages.spranea)(recoveredValue1)).spr_u00B6__u25A1_();
                  int[] recoveredValue7 = recoveredValue6;
                  int recoveredValue8 = recoveredValue6[0];
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).bKGD_red = recoveredValue8;
                  int recoveredValue9 = recoveredValue7[1];
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).bKGD_green = recoveredValue9;
                  int recoveredValue10 = recoveredValue7[2];
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).bKGD_blue = recoveredValue10;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).bKGD_present = ((1 & 1) != 0);
                  return;
               } else {
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).bKGD_colorType = 0;
                  int recoveredValue11 = ((com.spire.presentation.packages.spranea)(recoveredValue1)).spr_uFEFF__u2014__u2013__uFEFF__u2014_();
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).bKGD_gray = recoveredValue11;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).bKGD_present = ((1 & 1) != 0);
                  return;
               }
            }
         } else {
            ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).bKGD_colorType = 3;
            int recoveredValue12 = ((com.spire.presentation.packages.spranea)(recoveredValue1)).spr_uFE3C__u2013__uFEFF__u2014_();
            ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).bKGD_index = recoveredValue12;
            ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).bKGD_present = ((1 & 1) != 0);
            return;
         }
      } else {
         return;
      }
   }

   private void spr_u232D__uFEFF__u2014__uFEFF__u2014_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      com.spire.presentation.packages.sprumea recoveredValue0 = ((com.spire.presentation.packages.sprbgea)(this)).spr_u2553__u2120_();
      com.spire.presentation.packages.sprumea recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         double recoveredValue2 = ((com.spire.presentation.packages.sprumea)(recoveredValue1)).spr_u2536__u2013__uFEFF__u2014_();
         int recoveredValue3 = com.spire.presentation.packages.spriiea.spr_u254B__u2013__uFEFF__u2014_((double)(recoveredValue2));
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).cHRM_whitePointX = recoveredValue3;
         double recoveredValue4 = ((com.spire.presentation.packages.sprumea)(recoveredValue1)).spr_u2586__u2013__uFEFF__u2014_();
         int recoveredValue5 = com.spire.presentation.packages.spriiea.spr_u254B__u2013__uFEFF__u2014_((double)(recoveredValue4));
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).cHRM_whitePointY = recoveredValue5;
         double recoveredValue6 = ((com.spire.presentation.packages.sprumea)(recoveredValue1)).spr_u25CF__uFEFF__u2014__uFEFF__u2014_();
         int recoveredValue7 = com.spire.presentation.packages.spriiea.spr_u254B__u2013__uFEFF__u2014_((double)(recoveredValue6));
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).cHRM_redX = recoveredValue7;
         double recoveredValue8 = ((com.spire.presentation.packages.sprumea)(recoveredValue1)).spr_u232C__u2013__uFEFF__u2014_();
         int recoveredValue9 = com.spire.presentation.packages.spriiea.spr_u254B__u2013__uFEFF__u2014_((double)(recoveredValue8));
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).cHRM_redY = recoveredValue9;
         double recoveredValue10 = ((com.spire.presentation.packages.sprumea)(recoveredValue1)).spr_u2326__u2013__uFEFF__u2014_();
         int recoveredValue11 = com.spire.presentation.packages.spriiea.spr_u254B__u2013__uFEFF__u2014_((double)(recoveredValue10));
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).cHRM_greenX = recoveredValue11;
         double recoveredValue12 = ((com.spire.presentation.packages.sprumea)(recoveredValue1)).spr_u2019__u00AC__uFEFF__u2014_();
         int recoveredValue13 = com.spire.presentation.packages.spriiea.spr_u254B__u2013__uFEFF__u2014_((double)(recoveredValue12));
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).cHRM_greenY = recoveredValue13;
         double recoveredValue14 = ((com.spire.presentation.packages.sprumea)(recoveredValue1)).spr_uFE3B__u2013__uFEFF__u2014_();
         int recoveredValue15 = com.spire.presentation.packages.spriiea.spr_u254B__u2013__uFEFF__u2014_((double)(recoveredValue14));
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).cHRM_blueX = recoveredValue15;
         double recoveredValue16 = ((com.spire.presentation.packages.sprumea)(recoveredValue1)).spr_u2591__uFEFF__u2014__uFEFF__u2014_();
         int recoveredValue17 = com.spire.presentation.packages.spriiea.spr_u254B__u2013__uFEFF__u2014_((double)(recoveredValue16));
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).cHRM_blueY = recoveredValue17;
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).cHRM_present = ((1 & 1) != 0);
         return;
      } else {
         return;
      }
   }

   private void spr_u2444__uFEFF__u2014__uFEFF__u2014_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      com.spire.presentation.packages.sprpiea recoveredValue0 = ((com.spire.presentation.packages.sprbgea)(this)).spr_u2517__uFEFF__u2014__uFEFF__u2014_();
      com.spire.presentation.packages.sprpiea recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         int recoveredValue2 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).IHDR_colorType;
         int recoveredValue3 = recoveredValue2;
         if (recoveredValue2 != 3) {
            if (recoveredValue3 != 0) {
               if (recoveredValue3 != 2) {
                  return;
               } else {
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tRNS_colorType = 2;
                  int[] recoveredValue4 = ((com.spire.presentation.packages.sprpiea)(recoveredValue1)).spr_u00B6__u25A1_();
                  int[] recoveredValue5 = recoveredValue4;
                  int recoveredValue6 = recoveredValue4[0];
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tRNS_red = recoveredValue6;
                  int recoveredValue7 = recoveredValue5[1];
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tRNS_green = recoveredValue7;
                  int recoveredValue8 = recoveredValue5[2];
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tRNS_blue = recoveredValue8;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tRNS_present = ((1 & 1) != 0);
                  return;
               }
            } else {
               ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tRNS_colorType = 0;
               int recoveredValue9 = ((com.spire.presentation.packages.sprpiea)(recoveredValue1)).spr_uFEFF__u2014__u2013__uFEFF__u2014_();
               ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tRNS_gray = recoveredValue9;
               ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tRNS_present = ((1 & 1) != 0);
               return;
            }
         } else {
            ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tRNS_colorType = 3;
            byte[] recoveredValue10 = ((com.spire.presentation.packages.sprpiea)(recoveredValue1)).spr_u2582__uFEFF__u2014__uFEFF__u2014_();
            ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tRNS_alpha = recoveredValue10;
            ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tRNS_present = ((1 & 1) != 0);
            return;
         }
      } else {
         return;
      }
   }

   private void spr_u2523__uFEFF__u2014__uFEFF__u2014_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      com.spire.presentation.packages.sprnjea recoveredValue0 = ((com.spire.presentation.packages.sprbgea)(this)).spr_u2518__uFEFF__u2014__uFEFF__u2014_();
      com.spire.presentation.packages.sprnjea recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         return;
      } else {
         int recoveredValue2 = ((com.spire.presentation.packages.sprnjea)(recoveredValue1)).spr_u2523__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sRGB_renderingIntent = recoveredValue2;
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sRGB_present = ((1 & 1) != 0);
         return;
      }
   }

   private void spr_u251A__uFEFF__u2014__uFEFF__u2014_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      com.spire.presentation.packages.spruiea recoveredValue0 = ((com.spire.presentation.packages.sprbgea)(this)).spr_u2155__u2120_();
      com.spire.presentation.packages.spruiea recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         int recoveredValue2 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).IHDR_colorType;
         int recoveredValue3 = recoveredValue2;
         if (recoveredValue2 == 0) {
            int recoveredValue4 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u2500__u2013__uFEFF__u2014_();
            ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_grayBits = recoveredValue4;
            if (recoveredValue3 == 4) {
               int recoveredValue5 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u2103__u2013__uFEFF__u2014_();
               ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_alphaBits = recoveredValue5;
               ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
               ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
               return;
            } else {
               if (recoveredValue3 != 6) {
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                  return;
               } else {
                  int recoveredValue6 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u2103__u2013__uFEFF__u2014_();
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_alphaBits = recoveredValue6;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                  return;
               }
            }
         } else {
            if (recoveredValue3 != 4) {
               if (recoveredValue3 == 2) {
                  int[] recoveredValue7 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u00B6__u25A1_();
                  int[] recoveredValue8 = recoveredValue7;
                  int recoveredValue9 = recoveredValue8[0];
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_redBits = recoveredValue9;
                  int recoveredValue10 = recoveredValue8[1];
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_greenBits = recoveredValue10;
                  int recoveredValue11 = recoveredValue7[2];
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_blueBits = recoveredValue11;
                  if (recoveredValue3 == 4) {
                     int recoveredValue12 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u2103__u2013__uFEFF__u2014_();
                     ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_alphaBits = recoveredValue12;
                     ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                     ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                     return;
                  } else {
                     if (recoveredValue3 != 6) {
                        ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                        ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                        return;
                     } else {
                        int recoveredValue13 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u2103__u2013__uFEFF__u2014_();
                        ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_alphaBits = recoveredValue13;
                        ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                        ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                        return;
                     }
                  }
               } else {
                  if (recoveredValue3 == 3) {
                     int[] recoveredValue14 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u00B6__u25A1_();
                     int[] recoveredValue15 = recoveredValue14;
                     int recoveredValue16 = recoveredValue15[0];
                     ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_redBits = recoveredValue16;
                     int recoveredValue17 = recoveredValue15[1];
                     ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_greenBits = recoveredValue17;
                     int recoveredValue18 = recoveredValue14[2];
                     ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_blueBits = recoveredValue18;
                     if (recoveredValue3 == 4) {
                        int recoveredValue19 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u2103__u2013__uFEFF__u2014_();
                        ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_alphaBits = recoveredValue19;
                        ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                        ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                        return;
                     } else {
                        if (recoveredValue3 != 6) {
                           ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                           ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                           return;
                        } else {
                           int recoveredValue20 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u2103__u2013__uFEFF__u2014_();
                           ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_alphaBits = recoveredValue20;
                           ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                           ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                           return;
                        }
                     }
                  } else {
                     if (recoveredValue3 != 6) {
                        if (recoveredValue3 == 4) {
                           int recoveredValue21 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u2103__u2013__uFEFF__u2014_();
                           ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_alphaBits = recoveredValue21;
                           ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                           ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                           return;
                        } else {
                           if (recoveredValue3 != 6) {
                              ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                              ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                              return;
                           } else {
                              int recoveredValue22 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u2103__u2013__uFEFF__u2014_();
                              ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_alphaBits = recoveredValue22;
                              ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                              ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                              return;
                           }
                        }
                     } else {
                        int[] recoveredValue23 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u00B6__u25A1_();
                        int[] recoveredValue24 = recoveredValue23;
                        int recoveredValue25 = recoveredValue24[0];
                        ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_redBits = recoveredValue25;
                        int recoveredValue26 = recoveredValue24[1];
                        ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_greenBits = recoveredValue26;
                        int recoveredValue27 = recoveredValue23[2];
                        ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_blueBits = recoveredValue27;
                        if (recoveredValue3 == 4) {
                           int recoveredValue28 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u2103__u2013__uFEFF__u2014_();
                           ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_alphaBits = recoveredValue28;
                           ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                           ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                           return;
                        } else {
                           if (recoveredValue3 != 6) {
                              ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                              ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                              return;
                           } else {
                              int recoveredValue29 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u2103__u2013__uFEFF__u2014_();
                              ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_alphaBits = recoveredValue29;
                              ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                              ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                              return;
                           }
                        }
                     }
                  }
               }
            } else {
               int recoveredValue30 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u2500__u2013__uFEFF__u2014_();
               ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_grayBits = recoveredValue30;
               if (recoveredValue3 == 4) {
                  int recoveredValue31 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u2103__u2013__uFEFF__u2014_();
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_alphaBits = recoveredValue31;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                  ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                  return;
               } else {
                  if (recoveredValue3 != 6) {
                     ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                     ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                     return;
                  } else {
                     int recoveredValue32 = ((com.spire.presentation.packages.spruiea)(recoveredValue1)).spr_u2103__u2013__uFEFF__u2014_();
                     ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_alphaBits = recoveredValue32;
                     ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_colorType = recoveredValue3;
                     ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sBIT_present = ((1 & 1) != 0);
                     return;
                  }
               }
            }
         }
      } else {
         return;
      }
   }

   private void spr_u2517__u2120_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      com.spire.presentation.packages.sprmkea recoveredValue0 = ((com.spire.presentation.packages.sprbgea)(this)).spr_u2026__uFEFF__u2014__uFEFF__u2014_();
      com.spire.presentation.packages.sprmkea recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprmkea)(recoveredValue1)).spr_u2585__uFEFF__u2014__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).iCCP_profileName = recoveredValue2;
         int recoveredValue3 = ((com.spire.presentation.packages.sprmkea)(recoveredValue1)).spr_u250B__u2502_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).iCCP_compressionMethod = recoveredValue3;
         byte[] recoveredValue4 = ((com.spire.presentation.packages.sprmkea)(recoveredValue1)).spr_u2538__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).iCCP_compressedProfile = recoveredValue4;
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).iCCP_present = ((1 & 1) != 0);
         return;
      } else {
         return;
      }
   }

   private void spr_u2585__u2120_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      com.spire.presentation.packages.sprmhea recoveredValue0 = ((com.spire.presentation.packages.sprbgea)(this)).spr_u246B__u2120_();
      com.spire.presentation.packages.sprmhea recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         long recoveredValue2 = ((com.spire.presentation.packages.sprmhea)(recoveredValue1)).spr_u2509__u2013__uFEFF__u2014_();
         int recoveredValue3 = (int)(recoveredValue2);
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).pHYs_pixelsPerUnitXAxis = recoveredValue3;
         long recoveredValue4 = ((com.spire.presentation.packages.sprmhea)(recoveredValue1)).spr_u2593__uFEFF__u2014__uFEFF__u2014_();
         int recoveredValue5 = (int)(recoveredValue4);
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).pHYs_pixelsPerUnitYAxis = recoveredValue5;
         int recoveredValue6 = ((com.spire.presentation.packages.sprmhea)(recoveredValue1)).spr_u2154__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).pHYs_unitSpecifier = recoveredValue6;
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).pHYs_present = ((1 & 1) != 0);
         return;
      } else {
         return;
      }
   }

   private void spr_u06E9__u2013__uFEFF__u2014_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      com.spire.presentation.packages.sprzhea recoveredValue0 = ((com.spire.presentation.packages.sprbgea)(this)).spr_u2502__uFEFF__u2014__uFEFF__u2014_();
      com.spire.presentation.packages.sprzhea recoveredValue1 = recoveredValue0;
      if (recoveredValue0 == null) {
         return;
      } else {
         int[] recoveredValue2 = ((com.spire.presentation.packages.sprzhea)(recoveredValue1)).spr_u2514__u2013__uFEFF__u2014_();
         int[] recoveredValue3 = recoveredValue2;
         int recoveredValue4 = recoveredValue3.length;
         char[] recoveredValue5 = new char[recoveredValue4];
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).hIST_histogram = recoveredValue5;
         int recoveredValue6 = 0;
         int recoveredValue7 = (int)(recoveredValue6);
         int recoveredValue8 = (int)(0);
         looprecoveredValue9: while (true) {
            int recoveredValue10 = recoveredValue3.length;
            if (recoveredValue8 >= recoveredValue10) {
               ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).hIST_present = ((1 & 1) != 0);
               return;
            } else {
               char[] recoveredValue11 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).hIST_histogram;
               int recoveredValue12 = recoveredValue3[recoveredValue7];
               char recoveredValue13 = (char)(recoveredValue12);
               int recoveredValue14 = recoveredValue7 + (1);
               recoveredValue11[recoveredValue7] = recoveredValue13;
               int recoveredValue15 = (int)(recoveredValue14);
               int recoveredValue16 = (int)(recoveredValue14);
               recoveredValue7 = recoveredValue15;
               recoveredValue8 = recoveredValue16;
               continue looprecoveredValue9;
            }
         }
      }
   }

   private void spr_u25D0__u2120_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprbgea)(this)).spr_u322C__u20DD__u2120_();
      java.util.Iterator recoveredValue1 = ((java.util.List)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      java.util.Iterator recoveredValue3 = (java.util.Iterator)(recoveredValue1);
      looprecoveredValue4: while (true) {
         boolean recoveredValue5 = ((java.util.Iterator)(recoveredValue3)).hasNext();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue6 = ((java.util.Iterator)(recoveredValue2)).next();
            com.spire.presentation.packages.sprhkea recoveredValue7 = (com.spire.presentation.packages.sprhkea)(recoveredValue6);
            com.spire.presentation.packages.sprhkea recoveredValue8 = recoveredValue7;
            java.util.ArrayList recoveredValue9 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tEXt_keyword;
            java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprhkea)(recoveredValue8)).spr_u2447_();
            boolean recoveredValue11 = ((java.util.ArrayList)(recoveredValue9)).add((java.lang.Object)(recoveredValue10));
            java.util.ArrayList recoveredValue12 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).tEXt_text;
            java.lang.String recoveredValue13 = ((com.spire.presentation.packages.sprhkea)(recoveredValue8)).spr_u2157__u2555_();
            boolean recoveredValue14 = ((java.util.ArrayList)(recoveredValue12)).add((java.lang.Object)(recoveredValue13));
            java.util.Iterator recoveredValue15 = (java.util.Iterator)(recoveredValue2);
            recoveredValue3 = recoveredValue15;
            continue looprecoveredValue4;
         }
      }
   }

   private void spr_u2546__uFEFF__u2014__uFEFF__u2014_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      com.spire.presentation.packages.sprzgea recoveredValue0 = ((com.spire.presentation.packages.sprbgea)(this)).spr_uFE3C__uFEFF__u2014__uFEFF__u2014_();
      com.spire.presentation.packages.sprzgea recoveredValue1 = recoveredValue0;
      if (recoveredValue0 != null) {
         java.lang.String recoveredValue2 = ((com.spire.presentation.packages.sprzgea)(recoveredValue1)).spr_u2533__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sPLT_paletteName = recoveredValue2;
         int recoveredValue3 = ((com.spire.presentation.packages.sprzgea)(recoveredValue1)).spr_u2542__u2013__uFEFF__u2014_();
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sPLT_sampleDepth = recoveredValue3;
         int[] recoveredValue4 = ((com.spire.presentation.packages.sprzgea)(recoveredValue1)).spr_u2579__u2512_();
         int[] recoveredValue5 = recoveredValue4;
         int recoveredValue6 = ((com.spire.presentation.packages.sprzgea)(recoveredValue1)).spr_u2582__u2013__uFEFF__u2014_();
         int recoveredValue7 = recoveredValue6;
         int[] recoveredValue8 = new int[recoveredValue6];
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sPLT_red = recoveredValue8;
         int[] recoveredValue9 = new int[recoveredValue7];
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sPLT_green = recoveredValue9;
         int[] recoveredValue10 = new int[recoveredValue7];
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sPLT_blue = recoveredValue10;
         int[] recoveredValue11 = new int[recoveredValue7];
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sPLT_alpha = recoveredValue11;
         int[] recoveredValue12 = new int[recoveredValue7];
         ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sPLT_frequency = recoveredValue12;
         int recoveredValue13 = 0;
         int recoveredValue14 = 0;
         int recoveredValue15 = (int)(recoveredValue13);
         int recoveredValue16 = (int)(recoveredValue14);
         int recoveredValue17 = (int)(recoveredValue13);
         looprecoveredValue18: while (true) {
            int recoveredValue19 = recoveredValue5.length;
            if (recoveredValue17 >= recoveredValue19) {
               ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sPLT_present = ((1 & 1) != 0);
               return;
            } else {
               int[] recoveredValue20 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sPLT_red;
               int recoveredValue21 = recoveredValue5[recoveredValue15];
               int recoveredValue22 = recoveredValue15 + (1);
               recoveredValue20[recoveredValue16] = recoveredValue21;
               int[] recoveredValue23 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sPLT_green;
               int recoveredValue24 = recoveredValue5[recoveredValue22];
               int recoveredValue25 = recoveredValue22 + (1);
               recoveredValue23[recoveredValue16] = recoveredValue24;
               int[] recoveredValue26 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sPLT_blue;
               int recoveredValue27 = recoveredValue5[recoveredValue25];
               int recoveredValue28 = recoveredValue25 + (1);
               recoveredValue26[recoveredValue16] = recoveredValue27;
               int[] recoveredValue29 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sPLT_alpha;
               int recoveredValue30 = recoveredValue5[recoveredValue28];
               int recoveredValue31 = recoveredValue28 + (1);
               recoveredValue29[recoveredValue16] = recoveredValue30;
               int[] recoveredValue32 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).sPLT_frequency;
               int recoveredValue33 = recoveredValue5[recoveredValue31];
               int recoveredValue34 = recoveredValue31 + (1);
               int recoveredValue35 = recoveredValue16 + (1);
               recoveredValue32[recoveredValue16] = recoveredValue33;
               int recoveredValue36 = (int)(recoveredValue34);
               int recoveredValue37 = (int)(recoveredValue35);
               int recoveredValue38 = (int)(recoveredValue34);
               recoveredValue15 = recoveredValue36;
               recoveredValue16 = recoveredValue37;
               recoveredValue17 = recoveredValue38;
               continue looprecoveredValue18;
            }
         }
      } else {
         return;
      }
   }

   private void spr_u2030__uFEFF__u2014__uFEFF__u2014_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprbgea)(this)).spr_u2018__uFEFF__u2014__uFEFF__u2014_();
      java.util.Iterator recoveredValue1 = ((java.util.List)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      java.util.Iterator recoveredValue3 = (java.util.Iterator)(recoveredValue1);
      looprecoveredValue4: while (true) {
         boolean recoveredValue5 = ((java.util.Iterator)(recoveredValue3)).hasNext();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue6 = ((java.util.Iterator)(recoveredValue2)).next();
            com.spire.presentation.packages.sprkmea recoveredValue7 = (com.spire.presentation.packages.sprkmea)(recoveredValue6);
            com.spire.presentation.packages.sprkmea recoveredValue8 = recoveredValue7;
            java.util.ArrayList recoveredValue9 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).iTXt_keyword;
            java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprkmea)(recoveredValue8)).spr_u2447_();
            boolean recoveredValue11 = ((java.util.ArrayList)(recoveredValue9)).add((java.lang.Object)(recoveredValue10));
            java.util.ArrayList recoveredValue12 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).iTXt_compressionFlag;
            boolean recoveredValue13 = ((com.spire.presentation.packages.sprkmea)(recoveredValue8)).spr_u2517__u203C_();
            java.lang.Boolean recoveredValue14 = java.lang.Boolean.valueOf((boolean)(recoveredValue13));
            boolean recoveredValue15 = ((java.util.ArrayList)(recoveredValue12)).add((java.lang.Object)(recoveredValue14));
            java.util.ArrayList recoveredValue16 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).iTXt_compressionMethod;
            int recoveredValue17 = ((com.spire.presentation.packages.sprkmea)(recoveredValue8)).spr_u250B__u2502_();
            java.lang.Integer recoveredValue18 = java.lang.Integer.valueOf((int)(recoveredValue17));
            boolean recoveredValue19 = ((java.util.ArrayList)(recoveredValue16)).add((java.lang.Object)(recoveredValue18));
            java.util.ArrayList recoveredValue20 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).iTXt_languageTag;
            java.lang.String recoveredValue21 = ((com.spire.presentation.packages.sprkmea)(recoveredValue8)).spr_u2527__u2013__uFEFF__u2014_();
            boolean recoveredValue22 = ((java.util.ArrayList)(recoveredValue20)).add((java.lang.Object)(recoveredValue21));
            java.util.ArrayList recoveredValue23 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).iTXt_translatedKeyword;
            java.lang.String recoveredValue24 = ((com.spire.presentation.packages.sprkmea)(recoveredValue8)).spr_u258A__u2013__uFEFF__u2014_();
            boolean recoveredValue25 = ((java.util.ArrayList)(recoveredValue23)).add((java.lang.Object)(recoveredValue24));
            java.util.ArrayList recoveredValue26 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).iTXt_text;
            java.lang.String recoveredValue27 = ((com.spire.presentation.packages.sprkmea)(recoveredValue8)).spr_u2157__u2555_();
            boolean recoveredValue28 = ((java.util.ArrayList)(recoveredValue26)).add((java.lang.Object)(recoveredValue27));
            java.util.Iterator recoveredValue29 = (java.util.Iterator)(recoveredValue2);
            recoveredValue3 = recoveredValue29;
            continue looprecoveredValue4;
         }
      }
   }

   private void spr_u2543__u2120_(com.sun.imageio.plugins.png.PNGMetadata arg0) {
      java.util.List recoveredValue0 = ((com.spire.presentation.packages.sprbgea)(this)).spr_u2120__u2120_();
      java.util.Iterator recoveredValue1 = ((java.util.List)(recoveredValue0)).iterator();
      java.util.Iterator recoveredValue2 = recoveredValue1;
      java.util.Iterator recoveredValue3 = (java.util.Iterator)(recoveredValue1);
      looprecoveredValue4: while (true) {
         boolean recoveredValue5 = ((java.util.Iterator)(recoveredValue3)).hasNext();
         if ((recoveredValue5 ? 1 : 0) == 0) {
            return;
         } else {
            java.lang.Object recoveredValue6 = ((java.util.Iterator)(recoveredValue2)).next();
            com.spire.presentation.packages.sprmjea recoveredValue7 = (com.spire.presentation.packages.sprmjea)(recoveredValue6);
            com.spire.presentation.packages.sprmjea recoveredValue8 = recoveredValue7;
            java.util.ArrayList recoveredValue9 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).zTXt_keyword;
            java.lang.String recoveredValue10 = ((com.spire.presentation.packages.sprmjea)(recoveredValue8)).spr_u2447_();
            boolean recoveredValue11 = ((java.util.ArrayList)(recoveredValue9)).add((java.lang.Object)(recoveredValue10));
            java.util.ArrayList recoveredValue12 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).zTXt_compressionMethod;
            int recoveredValue13 = ((com.spire.presentation.packages.sprmjea)(recoveredValue8)).spr_u250B__u2502_();
            java.lang.Integer recoveredValue14 = java.lang.Integer.valueOf((int)(recoveredValue13));
            boolean recoveredValue15 = ((java.util.ArrayList)(recoveredValue12)).add((java.lang.Object)(recoveredValue14));
            java.util.ArrayList recoveredValue16 = ((com.sun.imageio.plugins.png.PNGMetadata)(arg0)).zTXt_text;
            java.lang.String recoveredValue17 = ((com.spire.presentation.packages.sprmjea)(recoveredValue8)).spr_u2157__u2555_();
            boolean recoveredValue18 = ((java.util.ArrayList)(recoveredValue16)).add((java.lang.Object)(recoveredValue17));
            java.util.Iterator recoveredValue19 = (java.util.Iterator)(recoveredValue2);
            recoveredValue3 = recoveredValue19;
            continue looprecoveredValue4;
         }
      }
   }
}
