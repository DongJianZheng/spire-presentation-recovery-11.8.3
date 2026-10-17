package com.spire.presentation.packages;

import java.text.DecimalFormat;
import java.util.Iterator;

@sprtea
public class sprvjo extends spruno implements sprfp {
   @sprtea
   public sprvjo spr_u21C7__u250F_/* $VF was: spr⇇┏ */(sprgwn sprgwn) {
      if (sprgwn == null) {
         this.spr_u2544__u250E_/* $VF was: spr╄┎ */(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0019I\u0018l\u0015Z\u0019K\bA\u0013F"));
         return this;
      } else {
         this.spr_u258E__u2511_/* $VF was: spr▎┑ */(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0019\u0014*\u0015\u000f\u00189\u0014(\u0005\"\u001e%"), sprgwn.toString());
         return this;
      }
   }

   @sprtea
   public sprvjo spr_u2511__u2512_/* $VF was: spr┑┒ */(sprcwn sprcwn) {
      if (sprcwn == null) {
         return this;
      }

      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprcwn);
      return this;
   }

   @sprtea
   public sprvjo spr_u2326__u2512_/* $VF was: spr⌦┒ */(sprzjo sprzjo) {
      if (sprzjo == null) {
         throw new IllegalArgumentException(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("嬫彊贸溸旻仞ｴn\u0013F\bＡ乱胕乆穒"));
      }

      this.spr_u258E__u2511_/* $VF was: spr▎┑ */(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("7$\u001f?"), sprzjo.toString());
      return this;
   }

   @sprtea
   public Double spr_u252F__u2013_/* $VF was: spr┯– */() {
      String s;
      if (!sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s = this.spr_u215F__u2511_/* $VF was: spr⅟┑ */(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/A\u0006M")), null)
         && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0) {
         return sprssja.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */());
      } else {
         throw new IllegalArgumentException(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("嬦厼ｹ\u0018\u00181\u0014ｂ乼肶之稱"));
      }
   }

   @sprtea
   public sprdz spr_u2591__u2512_/* $VF was: spr░┒ */() {
      sprdz sprdz = this.spr_u21A1__u250E_/* $VF was: spr↡┎ */(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k;|\u000eI\u0012[\u001aG\u000eE"));
      sprvrx sprvrx = new sprvrx(sprdz.size());
      Object object = null;
      Iterator iterator;
      Iterator iterator1 = iterator = sprdz.iterator();

      while (iterator1.hasNext()) {
         sprnco sprnco = (sprnco)iterator.next();
         object = new sprmwn(sprnco);
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      }

      return sprvrx;
   }

   @sprtea
   public sprvjo spr_u322F__u20E0__u2512_/* $VF was: spr㈯⃠┒ */(Boolean obool) {
      if (obool == null) {
         this.spr_u2544__u250E_/* $VF was: spr╄┎ */(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"?\u0003$\u001a."));
         return this;
      } else {
         this.spr_u258E__u2511_/* $VF was: spr▎┑ */(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\\\u000eG\u0017M"), obool.toString().toLowerCase());
         return this;
      }
   }

   @sprtea
   public sprvjo spr_u2102__u2512_/* $VF was: sprℂ┒ */(sprmwn sprmwn) {
      if (sprmwn == null) {
         return this;
      }

      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprmwn);
      return this;
   }

   @sprtea
   public Boolean spr_u2582__u2512_/* $VF was: spr▂┒ */() {
      String s;
      return !sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s = this.spr_u215F__u2511_/* $VF was: spr⅟┑ */(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\"\u001d'")), null)
            && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0
         ? Boolean.parseBoolean(s)
         : true;
   }

   @sprtea
   public sprqsn spr_u257F__u00AC_/* $VF was: spr╿¬ */() {
      sprnco sprnco;
      return (sprnco = this.spr_u2022__u250E_/* $VF was: spr•┎ */("FillColor")) == null ? sprqsn.spr_u2508__u2512_/* $VF was: spr┈┒ */(0, 0, 0) : new sprqsn(sprnco);
   }

   @sprtea
   public sprdz spr_u2520__u2512_/* $VF was: spr┠┒ */() {
      sprdz sprdz = this.spr_u21A1__u250E_/* $VF was: spr↡┎ */(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("(M\u0004\\?G\u0018M"));
      sprvrx sprvrx = new sprvrx(sprdz.size());
      Object object = null;
      Iterator iterator;
      Iterator iterator1 = iterator = sprdz.iterator();

      while (iterator1.hasNext()) {
         sprnco sprnco = (sprnco)iterator.next();
         object = new sprcwn(sprnco);
         iterator1 = iterator;
         sprvrx.spr_u3028__u00AC_/* $VF was: spr〨¬ */(object);
      }

      return sprvrx;
   }

   @sprtea
   public sprvjo spr_u222E__u2512_/* $VF was: spr∮┒ */(sprqsn sprqsn) {
      if (sprqsn == null) {
         return this;
      }

      sprqsn.spr_u232D__u250E_/* $VF was: spr⌭┎ */(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0018\u00059\u001e \u0014\b\u001e'\u001e9"));
      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprqsn);
      return this;
   }

   @sprtea
   public sprvjo spr_u215E__u2512_/* $VF was: spr⅞┒ */(sprvdo sprvdo) {
      if (sprvdo == null) {
         this.spr_u2544__u250E_/* $VF was: spr╄┎ */(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("+M\u0015O\u0014\\"));
         return this;
      } else {
         this.spr_u258E__u2511_/* $VF was: spr▎┑ */(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("&.\u0018,\u0019?"), sprvdo.toString());
         return this;
      }
   }

   @sprtea
   public sprvjo spr_u232E__u250F_/* $VF was: spr⌮┏ */(Double d0) {
      if (d0 == null) {
         this.spr_u2544__u250E_/* $VF was: spr╄┎ */(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("4{\u001fI\u0010M"));
         return this;
      } else {
         this.spr_u258E__u2511_/* $VF was: spr▎┑ */(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0018\u0012*\u001d."), d0.toString());
         return this;
      }
   }

   @sprtea
   public sprvjo spr_u2505__u250F_/* $VF was: spr┅┏ */(sprqsn sprqsn) {
      if (sprqsn == null) {
         return this;
      }

      sprqsn.spr_u232D__u250E_/* $VF was: spr⌭┎ */("FillColor");
      this.spr_u224B__u250E_/* $VF was: spr≋┎ */(sprqsn);
      return this;
   }

   @sprtea
   public sprvjo(String s) {
      super(s);
   }

   @sprtea
   public sprvjo(sprnco sprnco) {
      super(sprnco);
   }

   @sprtea
   public sprgwn spr_u2512__u250F_/* $VF was: spr┒┏ */() {
      return sprgwn.spr_u2544__u201C_/* $VF was: spr╄“ */(this.spr_u215F__u2511_/* $VF was: spr⅟┑ */(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("z\u0019I\u0018l\u0015Z\u0019K\bA\u0013F")));
   }

   @sprtea
   public static sprvjo spr_u2538__u2512_/* $VF was: spr┸┒ */(sprkjo sprkjo) {
      if (sprkjo == null) {
         throw new IllegalArgumentException(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00025k乼肶之稱"));
      }

      sprvjo sprvjo = new sprvjo(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("(M\u0004\\3J\u0016M\u001f\\"));
      sprvjo.spr_u203C__u2512_/* $VF was: spr‼┒ */(sprkjo);
      return sprvjo;
   }

   @sprtea
   public sprvjo spr_u250F__u2512_/* $VF was: spr┏┒ */(Double d0) {
      if (d0 == null) {
         this.spr_u2544__u250E_/* $VF was: spr╄┎ */("LineWidth");
         return this;
      } else {
         this.spr_u258E__u2511_/* $VF was: spr▎┑ */("LineWidth", d0.toString());
         return this;
      }
   }

   @sprtea
   public sprzio spr_u2589__u2512_/* $VF was: spr▉┒ */(sprkjo sprkjo) {
      this.spr_u232D__u250E_/* $VF was: spr⌭┎ */(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("%.\t?>)\u001b.\u0012?"));
      this.spr_u203C__u2512_/* $VF was: spr‼┒ */(sprkjo);
      return new sprzio(this);
   }

   @sprtea
   public sprgwn spr_u2521__u2512_/* $VF was: spr┡┒ */() {
      return sprgwn.spr_u2544__u201C_/* $VF was: spr╄“ */(this.spr_u215F__u2511_/* $VF was: spr⅟┑ */(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0014I\u000el\u0015Z\u0019K\bA\u0013F")));
   }

   @sprtea
   public Boolean spr_u250E__u250F_/* $VF was: spr┎┏ */() {
      String s;
      return !sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s = this.spr_u215F__u2511_/* $VF was: spr⅟┑ */(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\"?\u0003$\u001a.")), null)
            && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0
         ? Boolean.parseBoolean(s)
         : false;
   }

   @sprtea
   public sprvjo spr_u2551__u2512_/* $VF was: spr║┒ */(Double d0) {
      if (d0 == null) {
         throw new IllegalArgumentException(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("嬫叟ｴ{\u0015R\u0019Ａ乱胕乆穒"));
      }

      DecimalFormat decimalformat = new DecimalFormat(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("AeRhRh"));
      this.spr_u258E__u2511_/* $VF was: spr▎┑ */(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("/A\u0006M"), decimalformat.format(d0));
      return this;
   }

   @sprtea
   public Boolean spr_u322D__u20DF__u2511_/* $VF was: spr㈭⃟┑ */() {
      String s;
      return !sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s = this.spr_u215F__u2511_/* $VF was: spr⅟┑ */("Italic"), null)
            && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0
         ? Boolean.parseBoolean(s)
         : false;
   }

   @sprtea
   public sprvjo() {
      super("Text");
   }

   @sprtea
   public Double spr_u2507__u2512_/* $VF was: spr┇┒ */() {
      String s;
      return !sprriia.spr_u250F__u2242__uFEFF__u2014_/* $VF was: spr┏≂﻿— */(s = this.spr_u215F__u2511_/* $VF was: spr⅟┑ */(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("9\u0018\u0012*\u001d.")), null)
            && sprraia.spr_u2542__u222B__uFEFF__u2014_/* $VF was: spr╂∫﻿— */(s).length() != 0
         ? sprssja.spr_u258C__u215A_/* $VF was: spr▌⅚ */(s, sprvfja.spr_u2042__u2243__uFEFF__u2014_/* $VF was: spr⁂≃﻿— */())
         : 1.0;
   }

   @sprtea
   public sprvjo spr_u2547__u2512_/* $VF was: spr╇┒ */(Boolean obool) {
      if (obool == null) {
         this.spr_u2544__u250E_/* $VF was: spr╄┎ */(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */(":A\u0010D"));
         return this;
      } else {
         this.spr_u258E__u2511_/* $VF was: spr▎┑ */(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("7\"\u001d'"), obool.toString().toLowerCase());
         return this;
      }
   }

   @sprtea
   public sprvjo spr_u21A0__u2512_/* $VF was: spr↠┒ */(sprgwn sprgwn) {
      if (sprgwn == null) {
         this.spr_u2544__u250E_/* $VF was: spr╄┎ */(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("k\u0014I\u000el\u0015Z\u0019K\bA\u0013F"));
         return this;
      } else {
         this.spr_u258E__u2511_/* $VF was: spr▎┑ */(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("\b\u0019*\u0003\u000f\u00189\u0014(\u0005\"\u001e%"), sprgwn.toString());
         return this;
      }
   }

   @sprtea
   public sprvjo spr_u2242__u250E_/* $VF was: spr≂┎ */(Boolean obool) {
      if (obool == null) {
         this.spr_u2544__u250E_/* $VF was: spr╄┎ */("Italic");
         return this;
      } else {
         this.spr_u258E__u2511_/* $VF was: spr▎┑ */("Italic", obool.toString());
         return this;
      }
   }

   @sprtea
   public sprqsn spr_u2509__u2512_/* $VF was: spr┉┒ */() {
      sprnco sprnco;
      return (sprnco = this.spr_u2022__u250E_/* $VF was: spr•┎ */(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("{\bZ\u0013C\u0019k\u0013D\u0013Z"))) == null
         ? null
         : new sprqsn(sprnco);
   }

   @sprtea
   public sprzjo spr_u250B__u00AC_/* $VF was: spr┋¬ */() {
      return sprzjo.spr_u2544__u201C_/* $VF was: spr╄“ */(this.spr_u215F__u2511_/* $VF was: spr⅟┑ */(sprbty.spr_u2156__u201C_/* $VF was: spr⅖“ */("7$\u001f?")));
   }

   @sprtea
   public sprvjo spr_u252B__u250F_/* $VF was: spr┫┏ */(long i) {
      return this.spr_u2326__u2512_/* $VF was: spr⌦┒ */(new sprzjo(i));
   }

   @sprtea
   public sprvdo spr_u322F__u20E0__u250E_/* $VF was: spr㈯⃠┎ */() {
      return sprvdo.spr_u2544__u201C_/* $VF was: spr╄“ */(this.spr_u215F__u2511_/* $VF was: spr⅟┑ */(sprtsa.spr_u2156__u201C_/* $VF was: spr⅖“ */("+M\u0015O\u0014\\")));
   }
}
