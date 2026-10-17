package com.spire.presentation.packages;

import java.awt.Image;
import java.awt.image.BufferedImage;
import java.util.Hashtable;
import javax.imageio.metadata.IIOMetadata;

public class sprwmja implements sprkq {
   private int spr_u2019_ = 0;
   private IIOMetadata spr_u00B6_;
   private float spr_u201C_;
   private sprclja spr_u2018_;
   private float spr_u2020_;
   private Image[] spr_u2026_;
   private Image spr_u203C_;
   public Hashtable spr_u201D_ = new Hashtable();
   private sprauja spr_u2031_;

   public Object spr_u322F__u20E0__u233A__uFEFF__u2014_/* $VF was: spr㈯⃠⌺﻿— */(String s, Object object) {
      return this.spr_u201D_.put(s, object);
   }

   public float spr_u2544__u250F_/* $VF was: spr╄┏ */() {
      return this.spr_u2020_;
   }

   public void spr_u2020__u2542_/* $VF was: spr†╂ */(float f) {
      this.spr_u201C_ = f;
   }

   public void spr_u233C__u233A__uFEFF__u2014_/* $VF was: spr⌼⌺﻿— */(Image image) {
      this.spr_u2447__u233A__uFEFF__u2014_/* $VF was: spr⑇⌺﻿— */(image);
   }

   public float spr_u2026__u2513_/* $VF was: spr…┓ */() {
      return this.spr_u201C_;
   }

   public sprwmja() {
   }

   public IIOMetadata spr_u2595__u233A__uFEFF__u2014_/* $VF was: spr▕⌺﻿— */() {
      return this.spr_u00B6_;
   }

   public sprwmja spr_u2578__u2509_/* $VF was: spr╸┉ */(boolean i) {
      Image image = this.spr_u25A4__u251A_/* $VF was: spr▤┚ */();
      Image[] aimage = this.spr_u2026_;
      if (i) {
         image = new BufferedImage(
            ((BufferedImage)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()).getColorModel(),
            ((BufferedImage)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()).copyData(null),
            ((BufferedImage)this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */()).isAlphaPremultiplied(),
            (Hashtable<?, ?>)this.spr_u201D_.clone()
         );
         if (this.spr_u2557__u2339__uFEFF__u2014_/* $VF was: spr╗⌹﻿— */() != null) {
            Image[] aimage1 = new Image[this.spr_u2557__u2339__uFEFF__u2014_/* $VF was: spr╗⌹﻿— */().length];
            boolean flag = true;
            aimage = aimage1;

            int j;
            for (int k = j = 0; k < this.spr_u2557__u2339__uFEFF__u2014_/* $VF was: spr╗⌹﻿— */().length; k = j) {
               int l = j;
               BufferedImage bufferedimage = new BufferedImage(
                  ((BufferedImage)this.spr_u2557__u2339__uFEFF__u2014_/* $VF was: spr╗⌹﻿— */()[j]).getColorModel(),
                  ((BufferedImage)this.spr_u2557__u2339__uFEFF__u2014_/* $VF was: spr╗⌹﻿— */()[j]).copyData(null),
                  ((BufferedImage)this.spr_u2557__u2339__uFEFF__u2014_/* $VF was: spr╗⌹﻿— */()[j]).isAlphaPremultiplied(),
                  (Hashtable<?, ?>)this.spr_u201D_.clone()
               );
               j++;
               aimage[l] = bufferedimage;
            }
         }
      }

      return new sprwmja(
         image, aimage, this.spr_u2525__u2506_/* $VF was: spr┥┆ */(), this.spr_u2026__u2513_/* $VF was: spr…┓ */(), this.spr_u2544__u250F_/* $VF was: spr╄┏ */(), this.spr_u2526_/* $VF was: spr┦ */()
      );
   }

   public sprclja spr_u2525__u2506_/* $VF was: spr┥┆ */() {
      return this.spr_u2018_;
   }

   public Object spr_u322C__u20DD__u2539_/* $VF was: spr㈬⃝┹ */(String s) {
      return this.spr_u201D_.get(s);
   }

   public Image spr_u25A4__u251A_/* $VF was: spr▤┚ */() {
      return this.spr_u21A0__u00AC_/* $VF was: spr↠¬ */();
   }

   public void spr_u3004__u233A__uFEFF__u2014_/* $VF was: spr〄⌺﻿— */(sprauja sprauja) {
      this.spr_u2031_ = sprauja;
   }

   public void spr_u2122__u2542_/* $VF was: spr™╂ */(float f) {
      this.spr_u2020_ = f;
   }

   @Override
   public Object spr_u322E__u20DE__u2013_/* $VF was: spr㈮⃞– */() {
      return this.spr_u2578__u2509_/* $VF was: spr╸┉ */(true);
   }

   public Image[] spr_u2557__u2339__uFEFF__u2014_/* $VF was: spr╗⌹﻿— */() {
      return this.spr_u2026_;
   }

   public Hashtable spr_u25A5__u251F_/* $VF was: spr▥┟ */() {
      return this.spr_u201D_;
   }

   public void spr_u322B__u20E1__u2339__uFEFF__u2014_/* $VF was: spr㈫⃡⌹﻿— */(IIOMetadata iiometadata) {
      this.spr_u00B6_ = iiometadata;
   }

   public sprauja spr_u2526_/* $VF was: spr┦ */() {
      return this.spr_u2031_;
   }

   public sprwmja(Image image, Image[] aimage, sprclja sprclja, float f, float f1, sprauja sprauja) {
      this.spr_u203C_ = image;
      this.spr_u2026_ = aimage;
      this.spr_u2018_ = sprclja;
      this.spr_u201C_ = f;
      this.spr_u2020_ = f1;
      this.spr_u2031_ = sprauja;
   }

   private Image spr_u21A0__u00AC_() {
      return this.spr_u203C_;
   }

   private void spr_u2447__u233A__uFEFF__u2014_(java.awt.Image arg0) {
      this.spr_u203C_ = arg0;
      return;
   }
}
