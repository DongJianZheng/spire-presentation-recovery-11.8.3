package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;
import javax.imageio.stream.ImageOutputStream;

public abstract class sprwkea {
   private boolean spr_u00A9_ = false;
   public final boolean spr_u2019_;
   private static final Map<String, sprfba> spr_u00B6_ = new HashMap<>();
   public int spr_u201C_ = -1;
   public final boolean spr_u2018_;
   public final String spr_u2020_;
   public final boolean spr_u2026_;
   public long spr_u203C_;
   public int spr_u201D_ = -1;
   public final sprndea spr_u2031_;

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201D_;
   }

   public abstract sprtfea spr_u215B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅛﻿—﻿— */();

   @Override
   public String toString() {
      return new StringBuilder()
         .insert(0, spryvi.spr_u2156__u201C_/* $VF was: spr⅖“ */("G5Q3O}M9\u0019}"))
         .append(this.spr_u2020_)
         .append(sprnwj.spr_u2156__u201C_/* $VF was: spr⅖“ */("m;!v#."))
         .append(this.spr_u201D_)
         .append(spryvi.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00042B;W8P`"))
         .append(this.spr_u203C_)
         .append(sprnwj.spr_u2156__u201C_/* $VF was: spr⅖“ */("d3.."))
         .append(this.getClass().getSimpleName())
         .toString();
   }

   public long spr_u257B__u00A7_/* $VF was: spr╻§ */() {
      return this.spr_u203C_;
   }

   public void spr_u2507__u2525_/* $VF was: spr┇┥ */(long i) {
      this.spr_u203C_ = i;
   }

   public boolean spr_u2588__u2013__uFEFF__u2014_/* $VF was: spr█–﻿— */() {
      return this.spr_u00A9_;
   }

   public void spr_u2516__u2013__uFEFF__u2014_/* $VF was: spr┖–﻿— */(boolean i) {
      this.spr_u00A9_ = (boolean)i;
   }

   public static void spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */(String s, sprfba sprfba) {
      spr_u00B6_.put(s, sprfba);
   }

   public abstract boolean spr_u3180__u2013__uFEFF__u2014_/* $VF was: sprㆀ–﻿— */();

   public final void spr_u2543__u2013__uFEFF__u2014_/* $VF was: spr╃–﻿— */(ImageOutputStream imageoutputstream) {
      sprpfea sprpfea;
      if ((sprpfea = this.spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */()) == null) {
         throw new sprmnea(
            new StringBuilder().insert(0, spryvi.spr_u2156__u201C_/* $VF was: spr⅖“ */("3Q1H}G5Q3O}\u0005}G/A<P4K3\u0004;E4H8@}B2V}")).append(this).toString()
         );
      }

      sprpfea.spr_u2447__u2013__uFEFF__u2014_/* $VF was: spr⑇–﻿— */(imageoutputstream);
   }

   public abstract void spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea sprpfea);

   public abstract sprpfea spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */();

   public final int spr_u2580__u2013__uFEFF__u2014_/* $VF was: spr▀–﻿— */() {
      return this.spr_u201C_;
   }

   public final void spr_u222B__u2013__uFEFF__u2014_/* $VF was: spr∫–﻿— */(int i) {
      this.spr_u201C_ = i;
   }

   public final sprpfea spr_u2594__u2013__uFEFF__u2014_/* $VF was: spr▔–﻿— */(int i, boolean j) {
      return new sprpfea(i, sprafea.spr_u2030__u2013__uFEFF__u2014_/* $VF was: spr‰–﻿— */(this.spr_u2020_), (boolean)j);
   }

   public sprwkea(String s, sprndea sprndea) {
      this.spr_u203C_ = 0L;
      this.spr_u2020_ = s;
      this.spr_u2031_ = sprndea;
      this.spr_u2026_ = sprafea.spr_u258F__u2013__uFEFF__u2014_/* $VF was: spr▏–﻿— */(s);
      this.spr_u2019_ = sprafea.spr_u250E__u2013__uFEFF__u2014_/* $VF was: spr┎–﻿— */(s);
      this.spr_u2018_ = sprafea.spr_u2525__u2013__uFEFF__u2014_/* $VF was: spr┥–﻿— */(s);
   }

   public static sprwkea spr_u251D__u2013__uFEFF__u2014_/* $VF was: spr┝–﻿— */(String s, sprndea sprndea) {
      sprwkea sprwkea = null;

      try {
         sprfba sprfba;
         if ((sprfba = spr_u00B6_.get(s)) != null) {
            sprwkea = sprfba.spr_u2515__u2018_/* $VF was: spr┕‘ */(sprndea);
         }
      } catch (Exception exception) {
      }

      if (sprwkea == null) {
         sprwkea = new sprmiea(s, sprndea);
      }

      return sprwkea;
   }

   public static sprwkea spr_u25A1__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr□﻿—﻿— */(sprpfea sprpfea, sprndea sprndea) {
      sprwkea sprwkea = spr_u251D__u2013__uFEFF__u2014_/* $VF was: spr┝–﻿— */(sprafea.spr_u257A__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr╺﻿—﻿— */(sprpfea.spr_u2026_), sprndea);
      sprwkea.spr_u201D_ = sprpfea.spr_u203C_;
      sprwkea.spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea);
      return sprwkea;
   }

   static {
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("IDAT", new sprsiea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("IHDR", new sprslea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("PLTE", new sprcfea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("IEND", new sprxcea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("tEXt", new sprqjea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("iTXt", new sprjmea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("zTXt", new sprhhea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("bKGD", new sprfhea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("gAMA", new sprsdea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("pHYs", new sprqgea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("iCCP", new spregea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("tIME", new sprikea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("tRNS", new sprqcea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("cHRM", new sprymea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("sBIT", new sprqmea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("sRGB", new sprlkea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("hIST", new sprfkea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("sPLT", new sprgeea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("oFFs", new sprpgea());
      spr_u2529__u2013__uFEFF__u2014_/* $VF was: spr┩–﻿— */("sTER", new sprbdea());
   }

   public abstract void spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea sprwkea);

   public static boolean spr_u2586__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr▆﻿—﻿— */(String s) {
      return spr_u00B6_.containsKey(s);
   }

   public static <T extends sprwkea> T spr_u2517__u2013__uFEFF__u2014_/* $VF was: spr┗–﻿— */(T sprwkea, sprndea sprndea) {
      sprwkea sprwkeax;
      if ((sprwkeax = spr_u251D__u2013__uFEFF__u2014_/* $VF was: spr┝–﻿— */(sprwkea.spr_u2020_, sprndea)).getClass() != sprwkea.getClass()) {
         throw new sprmnea(
            new StringBuilder()
               .insert(0, sprnwj.spr_u2156__u201C_/* $VF was: spr⅖“ */("q,wmp!r>`mp!|#z#tmp%f#xw3"))
               .append(sprwkeax.getClass())
               .append(" ")
               .append(sprwkea.getClass())
               .toString()
         );
      }

      sprwkeax.spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea);
      return (T)sprwkeax;
   }
}
