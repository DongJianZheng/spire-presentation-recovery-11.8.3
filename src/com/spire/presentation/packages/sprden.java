package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.InputStream;

public class sprden {
   private final byte[][] spr_u203C_;
   private final InputStream spr_u201D_;
   private final int spr_u2031_;

   public sprrvm spr_u2581__u21C6_/* $VF was: spr▁⇆ */() throws IOException {
      int i;
      if ((i = this.spr_u201D_.read()) < 0) {
         return new sprrvm(0);
      }

      sprrvm sprrvm = new sprrvm();

      sprden sprden;
      do {
         sprco sprco;
         if ((sprco = this.spr_u21A0__u2503_/* $VF was: spr↠┃ */(i)) instanceof sprdk) {
            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(((sprdk)sprco).spr_u2510__uFEFF__u2014_/* $VF was: spr┐﻿— */());
            sprden = this;
         } else {
            sprrvm.spr_u2153__u2502_/* $VF was: spr⅓│ */(sprco.spr_u201C_/* $VF was: spr“ */());
            sprden = this;
         }
      } while ((i = sprden.spr_u201D_.read()) >= 0);

      return sprrvm;
   }

   public sprxgf spr_u3180__u2502_/* $VF was: sprㆀ│ */(int i, int j, boolean k) throws IOException {
      if (!k) {
         byte[] abyte = ((sprmfn)this.spr_u201D_).spr_u21C7_/* $VF was: spr⇇ */();
         return sprnvm.spr_u06E9__u2503_/* $VF was: spr۩┃ */(i, j, abyte);
      } else {
         sprrvm sprrvm = this.spr_u2581__u21C6_/* $VF was: spr▁⇆ */();
         return sprnvm.spr_u25A6__u2502_/* $VF was: spr▦│ */(i, j, sprrvm);
      }
   }

   public sprxgf spr_u257D__u2502_/* $VF was: spr╽│ */(int i, int j) throws IOException {
      sprrvm sprrvm = this.spr_u2581__u21C6_/* $VF was: spr▁⇆ */();
      return sprnvm.spr_u2539__u2502_/* $VF was: spr┹│ */(i, j, sprrvm);
   }

   public sprco spr_u25A2__u2502_/* $VF was: spr▢│ */(int i) throws IOException {
      switch (i) {
         case 3:
            return new sprrfn(this);
         case 4:
            return new sproxm(this);
         case 5:
         case 6:
         case 7:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         default:
            throw new sprign(
               new StringBuilder()
                  .insert(0, sprwff.spr_u2156__u201C_/* $VF was: spr⅖“ */("guyu}l|;P^@;}yx~qo2~|x}n|owiw\u007f(;\"c"))
                  .append(Integer.toHexString(i))
                  .toString()
            );
         case 8:
            return new sprpcn(this);
         case 16:
            return new sprdfn(this);
         case 17:
            return new sprccn(this);
      }
   }

   public sprco spr_u2500__uFEFF__u2014_/* $VF was: spr─﻿— */() throws IOException {
      int i;
      return (i = this.spr_u201D_.read()) < 0 ? null : this.spr_u21A0__u2503_/* $VF was: spr↠┃ */(i);
   }

   public sprco spr_u2018__u2502_/* $VF was: spr‘│ */(int i, sprmfn sprmfn) throws IOException {
      switch (i) {
         case 3:
            return new sprgcn(sprmfn);
         case 4:
            return new sprxzm(sprmfn);
         case 5:
         case 6:
         case 7:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         default:
            try {
               return sprrzm.spr_u232B__u2502_/* $VF was: spr⌫│ */(i, sprmfn, this.spr_u203C_);
            } catch (IllegalArgumentException illegalargumentexception) {
               throw new sprign(sprwff.spr_u2156__u201C_/* $VF was: spr⅖“ */("x}i`nbow\u007f2hfiwz\u007f;v~f~qow\u007f"), illegalargumentexception);
            }
         case 8:
            throw new sprign(sprolha.spr_u2156__u201C_/* $VF was: spr⅖“ */("y{hfnm}oo#qvow<vof<`smownv\u007fwyg<fr`sgum{#4pyf<[25%3<;22$*"));
         case 16:
            throw new sprign(sprolha.spr_u2156__u201C_/* $VF was: spr⅖“ */("ofhp<niph#ipy#\u007flrphqi`hfx#ym\u007flxjrd<+ofy#D-*:,#$--2223;22.--*"));
         case 17:
            throw new sprign(sprwff.spr_u2156__u201C_/* $VF was: spr⅖“ */("a~cnwuq~a;\u007fnao2na~2x}uao`nqow\u007f2~|x}\u007f{uu;:hw~2C<-++2#<\"<*=#<*\"5#2"));
      }
   }

   public sprden(InputStream inputstream, int i) {
this(inputstream, i, new byte[11][]);
   }

   public sprju spr_u257B__u2502_/* $VF was: spr╻│ */() throws IOException {
      int i;
      if ((i = this.spr_u201D_.read()) < 0) {
         return null;
      } else {
         int j = i & 192;
         if (0 == j) {
            throw new sprign(sprolha.spr_u2156__u201C_/* $VF was: spr⅖“ */("rl<w}d{fx#savf\u007fw<esvrg"));
         } else {
            return (sprju)this.spr_u21A0__u2503_/* $VF was: spr↠┃ */(i);
         }
      }
   }

   public sprco spr_u00AE__u2502_/* $VF was: spr®│ */(int i) throws IOException {
      if (i >= 0 && i <= 30) {
         int j;
         if ((j = this.spr_u201D_.read()) < 0) {
            return null;
         } else if ((j & -33) != i) {
            throw new IOException(new StringBuilder().insert(0, sprolha.spr_u2156__u201C_/* $VF was: spr⅖“ */("vrfdsy`hfx#ugymhjzjyq<fr`svrwyqyg&#")).append(j).toString());
         } else {
            return this.spr_u21A0__u2503_/* $VF was: spr↠┃ */(j);
         }
      } else {
         throw new IllegalArgumentException(
            new StringBuilder().insert(0, sprwff.spr_u2156__u201C_/* $VF was: spr⅖“ */("{udz~rv;gu{mwiaz~;fzu;|n\u007fywi(;")).append(i).toString()
         );
      }
   }

   public sprco spr_u21A0__u2503_/* $VF was: spr↠┃ */(int i) throws IOException {
      this.spr_u252B__u222B_/* $VF was: spr┫∫ */(false);
      int j = sprrzm.spr_u2586__u21C6_/* $VF was: spr▆⇆ */(this.spr_u201D_, i);
      int k;
      if ((k = sprrzm.spr_u258F__u2501_/* $VF was: spr▏━ */(this.spr_u201D_, this.spr_u2031_, j == 3 || j == 4 || j == 16 || j == 17 || j == 8)) < 0) {
         if (0 == (i & 32)) {
            throw new IOException(sprwff.spr_u2156__u201C_/* $VF was: spr⅖“ */("{uv~tr|rf~?wwuuoz;bi{v{o{mw;wuqtvr||2~|x}n|owiw\u007f"));
         }

         sprozm sprozm = new sprozm(this.spr_u201D_, this.spr_u2031_);
         sprden sprden = new sprden(sprozm, this.spr_u2031_, this.spr_u203C_);
         int i1 = i & 192;
         return 0 != i1 ? new sprtvm(i1, j, sprden) : sprden.spr_u25A2__u2502_/* $VF was: spr▢│ */(j);
      } else {
         sprmfn sprmfn = new sprmfn(this.spr_u201D_, k, this.spr_u2031_);
         if (0 == (i & 224)) {
            return this.spr_u2018__u2502_/* $VF was: spr‘│ */(j, sprmfn);
         } else {
            sprden sprdenx = new sprden(sprmfn, sprmfn.spr_u2589__u222B_/* $VF was: spr▉∫ */(), this.spr_u203C_);
            int l = i & 192;
            if (0 != l) {
               boolean flag = (i & 32) != 0;
               return new sprucn(l, j, flag, sprdenx);
            } else {
               return sprdenx.spr_u25D0__u2502_/* $VF was: spr◐│ */(j);
            }
         }
      }
   }

   public sprden(InputStream inputstream, int i, byte[][] abyte) {
      this.spr_u201D_ = inputstream;
      this.spr_u2031_ = i;
      this.spr_u203C_ = abyte;
   }

   public sprco spr_u25D0__u2502_/* $VF was: spr◐│ */(int i) throws IOException {
      switch (i) {
         case 3:
            return new sprrfn(this);
         case 4:
            return new sproxm(this);
         case 5:
         case 6:
         case 7:
         case 9:
         case 10:
         case 11:
         case 12:
         case 13:
         case 14:
         case 15:
         default:
            throw new sprign(
               new StringBuilder()
                  .insert(0, sprolha.spr_u2156__u201C_/* $VF was: spr⅖“ */("vrhrlkm<GP#savf\u007fw<fr`svrwyqyg&#,{"))
                  .append(Integer.toHexString(i))
                  .toString()
            );
         case 8:
            return new sprpcn(this);
         case 16:
            return new sprmxm(this);
         case 17:
            return new sprbbn(this);
      }
   }

   public sprden(InputStream inputstream) {
      this(inputstream, sprwbn.spr_u2594__u21C6_/* $VF was: spr▔⇆ */(inputstream));
   }

   public sprco spr_u2544__u2502_/* $VF was: spr╄│ */(int i) throws IOException {
      return this.spr_u2018__u2502_/* $VF was: spr‘│ */(i, (sprmfn)this.spr_u201D_);
   }

   public sprden(byte[] abyte) {
      this(new ByteArrayInputStream(abyte), abyte.length);
   }

   private void spr_u252B__u222B_(boolean arg0) {
      java.io.InputStream recoveredValue0 = this.spr_u201D_;
      boolean recoveredValue1 = (recoveredValue0 instanceof com.spire.presentation.packages.sprozm);
      if ((recoveredValue1 ? 1 : 0) == 0) {
         return;
      } else {
         java.io.InputStream recoveredValue2 = this.spr_u201D_;
         com.spire.presentation.packages.sprozm recoveredValue3 = (com.spire.presentation.packages.sprozm)(recoveredValue2);
         ((com.spire.presentation.packages.sprozm)(recoveredValue3)).spr_u00AC__u222C_((boolean)(arg0));
         return;
      }
   }
}
