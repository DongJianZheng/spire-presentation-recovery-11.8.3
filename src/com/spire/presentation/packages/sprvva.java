package com.spire.presentation.packages;

import java.io.IOException;

public abstract class sprvva extends sprkra {
   public abstract void spr_u2588__u201D_/* $VF was: spr█” */(sprope sprope) throws IOException;

   public sprvva spr_u253C__u201D_/* $VF was: spr┼” */() {
      return this;
   }

   public abstract boolean spr_u252F__u201D_/* $VF was: spr┯” */();

   public abstract int spr_u201D__u2021_/* $VF was: spr”‡ */() throws IOException;

   public static sprvva spr_u25D1__u2019_/* $VF was: spr◑’ */(byte[] abyte) throws IOException {
      sprgle sprgle = new sprgle(abyte);

      try {
         return sprgle.spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */();
      } catch (ClassCastException classcastexception) {
         throw new IOException(sprtny.spr_u2156__u201C_/* $VF was: spr⅖“ */("udxkyq6wsfybxle`6jtosfb%\u007fk6vbwsd{"));
      }
   }

   @Override
   public sprvva spr_u201C_/* $VF was: spr“ */() {
      return this;
   }

   public sprvva spr_u06E9__u201D_/* $VF was: spr۩” */() {
      return this;
   }

   public abstract boolean spr_u2502__u2021_/* $VF was: spr│‡ */(sprvva sprvva);

   @Override
   public final boolean equals(Object object) {
      return this == object ? true : object instanceof spra && this.spr_u2502__u2021_/* $VF was: spr│‡ */(((spra)object).spr_u201C_/* $VF was: spr“ */());
   }

   @Override
   public abstract int hashCode();
}
