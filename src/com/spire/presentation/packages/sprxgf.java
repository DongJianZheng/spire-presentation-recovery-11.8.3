package com.spire.presentation.packages;

import java.io.IOException;
import java.io.OutputStream;

public abstract class sprxgf extends sprqqe {
   public abstract void spr_u25A2__u222D_/* $VF was: spr▢∭ */(sproen sproen, boolean flag) throws IOException;

   @Override
   public final boolean equals(Object object) {
      return this == object ? true : object instanceof sprco && this.spr_u2528__u222D_/* $VF was: spr┨∭ */(((sprco)object).spr_u201C_/* $VF was: spr“ */());
   }

   public abstract int spr_u2578__u222E_/* $VF was: spr╸∮ */(boolean flag) throws IOException;

   @Override
   public void spr_u2556__uFE34_/* $VF was: spr╖︴ */(OutputStream outputstream) throws IOException {
      sproen writer = sproen.spr_u25D0__u2501_/* $VF was: spr◐━ */(outputstream);
      writer.spr_u3180__u2501_/* $VF was: sprㆀ━ */(this, true);
      writer.spr_u25D1__u2501_/* $VF was: spr◑━ */();
   }

   @Override
   public void spr_u2512__u222D_/* $VF was: spr┒∭ */(OutputStream outputstream, String s) throws IOException {
      sproen writer = sproen.spr_u2504__u2502_/* $VF was: spr┄│ */(outputstream, s);
      writer.spr_u3180__u2501_/* $VF was: sprㆀ━ */(this, true);
      writer.spr_u25D1__u2501_/* $VF was: spr◑━ */();
   }

   @Override
   public final sprxgf spr_u201C_/* $VF was: spr“ */() {
      return this;
   }

   public sprxgf spr_u253C__u201D_/* $VF was: spr┼” */() {
      return this;
   }

   public final boolean spr_u2327__u222E_/* $VF was: spr⌧∮ */(sprxgf sprxgf) {
      return this == sprxgf || this.spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf);
   }

   public abstract boolean spr_u25CD__u222D_/* $VF was: spr◍∭ */();

   public static sprxgf spr_u25D1__u2019_/* $VF was: spr◑’ */(byte[] abyte) throws IOException {
      sprrzm sprrzm = new sprrzm(abyte);

      try {
         sprxgf sprxgf = sprrzm.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
         if (sprrzm.available() != 0) {
            throw new IOException(
               sprmbka.spr_u2156__u201C_/* $VF was: spr⅖“ */("&d\u0017n\u0002<\u0007}\u0017}Cx\u0006h\u0006\u007f\u0017y\u0007<\nrCo\u0017n\u0006}\u000e")
            );
         } else {
            return sprxgf;
         }
      } catch (ClassCastException classcastexception) {
         throw new IOException(
            sprycb.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "X\u0004U\u000bT\u0011\u001b\u0017^\u0006T\u0002U\fH\u0000\u001b\nY\u000f^\u0006OER\u000b\u001b\u0016O\u0017^\u0004V"
            )
         );
      }
   }

   public final boolean spr_u2594__u222E_/* $VF was: spr▔∮ */(sprco sprco) {
      return this == sprco || null != sprco && this.spr_u2528__u222D_/* $VF was: spr┨∭ */(sprco.spr_u201C_/* $VF was: spr“ */());
   }

   public abstract boolean spr_u2528__u222D_/* $VF was: spr┨∭ */(sprxgf sprxgf);

   public sprxgf spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return this;
   }

   @Override
   public abstract int hashCode();
}
