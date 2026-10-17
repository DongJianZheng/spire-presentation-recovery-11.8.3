package com.spire.presentation.packages;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.imageio.stream.ImageOutputStream;

public class sprzgea extends sprclea {
   private int[] spr_u2026_;
   public static final String spr_u203C_ = "sPLT";
   private String spr_u201D_;
   private int spr_u2031_;

   public int[] spr_u2579__u2512_/* $VF was: spr╹┒ */() {
      return this.spr_u2026_;
   }

   @Override
   public sprpfea spr_u2121__u2013__uFEFF__u2014_/* $VF was: spr℡–﻿— */() {
      try {
         ByteArrayOutputStream bytearrayoutputstream;
         ImageOutputStream imageoutputstream;
         ImageOutputStream imageoutputstream1 = imageoutputstream = ImageIO.createImageOutputStream(bytearrayoutputstream = new ByteArrayOutputStream());
         imageoutputstream.write(spriiea.spr_u201D_.spr_u2557__u2513_/* $VF was: spr╗┓ */(this.spr_u201D_));
         imageoutputstream.write(0);
         imageoutputstream1.write((byte)this.spr_u2031_);
         int i = this.spr_u2582__u2013__uFEFF__u2014_/* $VF was: spr▂–﻿— */();

         int j;
         for (int i1 = j = 0; i1 < i; i1 = j) {
            int k;
            for (int l = k = 0; l < 4; l = ++k) {
               if (this.spr_u2031_ == 8) {
                  spriiea.spr_u00A9__u00AC__uFEFF__u2014_/* $VF was: spr©¬﻿— */(imageoutputstream, (byte)this.spr_u2026_[j * 5 + k]);
               } else {
                  spriiea.spr_u2156__u2013__uFEFF__u2014_/* $VF was: spr⅖–﻿— */(imageoutputstream, this.spr_u2026_[j * 5 + k]);
               }
            }

            int j1 = j * 5 + 4;
            j++;
            spriiea.spr_u2156__u2013__uFEFF__u2014_/* $VF was: spr⅖–﻿— */(imageoutputstream, this.spr_u2026_[j1]);
         }

         byte[] abyte = bytearrayoutputstream.toByteArray();
         bytearrayoutputstream.close();
         sprpfea sprpfea;
         (sprpfea = this.spr_u2594__u2013__uFEFF__u2014_/* $VF was: spr▔–﻿— */(abyte.length, false)).spr_u2031_ = abyte;
         return sprpfea;
      } catch (IOException ioexception) {
         throw new sprseea(ioexception);
      }
   }

   public void spr_u2158__u2013__uFEFF__u2014_/* $VF was: spr⅘–﻿— */(int i) {
      this.spr_u2031_ = i;
   }

   @Override
   public void spr_u253A__u2013__uFEFF__u2014_/* $VF was: spr┺–﻿— */(sprpfea sprpfea) {
      int i = -1;
      int j;
      int i3 = j = 0;

      while (true) {
         if (i3 >= sprpfea.spr_u2031_.length) {
            i3 = i;
            break;
         }

         if (sprpfea.spr_u2031_[j] == 0) {
            i3 = i = j;
            break;
         }

         i3 = ++j;
      }

      if (i3 > 0 && i <= sprpfea.spr_u2031_.length - 2) {
         this.spr_u201D_ = spriiea.spr_u201D_.spr_u252C__u215B_/* $VF was: spr┬⅛ */(sprpfea.spr_u2031_, 0, i);
         int j2 = i + 2;
         this.spr_u2031_ = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, i + 1);
         j = (sprpfea.spr_u2031_.length - j2) / (this.spr_u2031_ == 8 ? 6 : 10);
         int[] aint = new int[j * 5];
         boolean flag = true;
         this.spr_u2026_ = aint;
         int l1 = 0;

         int i2;
         for (int l2 = i2 = 0; l2 < j; l2 = i2) {
            int k;
            int l;
            int i1;
            int j1;
            sprpfea sprpfeax;
            if (this.spr_u2031_ == 8) {
               sprpfeax = sprpfea;
               k = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, j2);
               l = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, ++j2);
               i1 = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, ++j2);
               j1 = spriiea.spr_u2339__u2013__uFEFF__u2014_/* $VF was: spr⌹–﻿— */(sprpfea.spr_u2031_, ++j2);
               j2++;
            } else {
               sprpfeax = sprpfea;
               i = j2 + 2;
               k = spriiea.spr_u2242__u2013__uFEFF__u2014_/* $VF was: spr≂–﻿— */(sprpfea.spr_u2031_, j2);
               int k2 = i + 2;
               l = spriiea.spr_u2242__u2013__uFEFF__u2014_/* $VF was: spr≂–﻿— */(sprpfea.spr_u2031_, i);
               i = k2 + 2;
               i1 = spriiea.spr_u2242__u2013__uFEFF__u2014_/* $VF was: spr≂–﻿— */(sprpfea.spr_u2031_, k2);
               j2 = i + 2;
               j1 = spriiea.spr_u2242__u2013__uFEFF__u2014_/* $VF was: spr≂–﻿— */(sprpfea.spr_u2031_, i);
            }

            int k1 = spriiea.spr_u2242__u2013__uFEFF__u2014_/* $VF was: spr≂–﻿— */(sprpfeax.spr_u2031_, j2);
            j2 += 2;
            this.spr_u2026_[l1++] = k;
            this.spr_u2026_[l1++] = l;
            this.spr_u2026_[l1++] = i1;
            this.spr_u2026_[l1++] = j1;
            int j3 = l1++;
            i2++;
            this.spr_u2026_[j3] = k1;
         }
      } else {
         throw new sprseea(sprzro.spr_u2156__u201C_/* $VF was: spr⅖“ */("\nh\f)\u001bY$]Hj\u0000|\u0006bR)\u0006fHz\ry\t{\t}\u0007{Ho\u0007|\u0006m"));
      }
   }

   public int spr_u2542__u2013__uFEFF__u2014_/* $VF was: spr╂–﻿— */() {
      return this.spr_u2031_;
   }

   @Override
   public void spr_u203C__u2013__uFEFF__u2014_/* $VF was: spr‼–﻿— */(sprwkea sprwkea) {
      sprzgea sprzgeax;
      sprzgea sprzgeax__local137_15 = sprzgeax = (sprzgea)sprwkea;
      this.spr_u201D_ = sprzgeax__local137_15.spr_u201D_;
      this.spr_u2031_ = sprzgeax__local137_15.spr_u2031_;
      int[] aint = new int[sprzgeax__local137_15.spr_u2026_.length];
      boolean flag = true;
      this.spr_u2026_ = aint;
      System.arraycopy(sprzgeax__local137_15.spr_u2026_, 0, this.spr_u2026_, 0, this.spr_u2026_.length);
   }

   public int spr_u2582__u2013__uFEFF__u2014_/* $VF was: spr▂–﻿— */() {
      return this.spr_u2026_.length / 5;
   }

   @Override
   public sprtfea spr_u215B__uFEFF__u2014__uFEFF__u2014_/* $VF was: spr⅛﻿—﻿— */() {
      return sprtfea.spr_u2031_;
   }

   public sprzgea(sprndea sprndea) {
      super("sPLT", sprndea);
   }

   public void spr_uFE34__u2013__uFEFF__u2014_/* $VF was: spr︴–﻿— */(String s) {
      this.spr_u201D_ = s;
   }

   public String spr_u2533__u2013__uFEFF__u2014_/* $VF was: spr┳–﻿— */() {
      return this.spr_u201D_;
   }

   public void spr_u215E__u2013__uFEFF__u2014_/* $VF was: spr⅞–﻿— */(int[] aint) {
      this.spr_u2026_ = aint;
   }
}
