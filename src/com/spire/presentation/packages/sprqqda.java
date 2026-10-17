package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import java.awt.image.DataBuffer;
import java.awt.image.Raster;

public class sprqqda {
   private DataBuffer spr_u2019_;
   private BufferedImage spr_u00B6_;
   private int spr_u201C_;
   private int spr_u2018_;
   private int spr_u2020_;
   private int spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private Raster spr_u2031_;

   public sprqqda(int i, int j, int k, int l, BufferedImage bufferedimage) {
      this.spr_u201C_ = i;
      this.spr_u201D_ = j;
      this.spr_u2020_ = k;
      this.spr_u2018_ = l;
      this.spr_u00B6_ = bufferedimage;
      this.spr_u2031_ = this.spr_u00B6_.getRaster();
      this.spr_u2019_ = this.spr_u2031_.getDataBuffer();
      this.spr_u2026_ = this.spr_u258F__u2121_/* $VF was: spr▏℡ */();
      this.spr_u203C_ = this.spr_u2536__u2121_/* $VF was: spr┶℡ */();
   }

   public int spr_u25CF__u2121_/* $VF was: spr●℡ */() {
      return this.spr_u2019_.getElem(this.spr_u2026_++);
   }

   public void spr_u244A__u2121_/* $VF was: spr⑊℡ */() {
      this.spr_u2026_ = this.spr_u2026_ + this.spr_u203C_;
   }

   public void spr_u203B__u2121_/* $VF was: spr※℡ */(int i) {
      this.spr_u2019_.setElem(this.spr_u2026_++, i);
   }

   private int spr_u258F__u2121_() {
      int recoveredValue0 = this.spr_u201C_;
      int recoveredValue1 = this.spr_u201D_;
      java.awt.image.BufferedImage recoveredValue2 = this.spr_u00B6_;
      int recoveredValue3 = ((java.awt.image.BufferedImage)(recoveredValue2)).getWidth();
      int recoveredValue4 = (recoveredValue1 * recoveredValue3);
      int recoveredValue5 = (recoveredValue0 + recoveredValue4);
      java.awt.image.Raster recoveredValue6 = this.spr_u2031_;
      int recoveredValue7 = ((java.awt.image.Raster)(recoveredValue6)).getNumDataElements();
      int recoveredValue8 = (recoveredValue5 * recoveredValue7);
      return (int)(recoveredValue8);
   }

   private int spr_u2536__u2121_() {
      java.awt.image.BufferedImage recoveredValue0 = this.spr_u00B6_;
      int recoveredValue1 = ((java.awt.image.BufferedImage)(recoveredValue0)).getWidth();
      int recoveredValue2 = this.spr_u2020_;
      int recoveredValue3 = (recoveredValue1 - recoveredValue2);
      java.awt.image.Raster recoveredValue4 = this.spr_u2031_;
      int recoveredValue5 = ((java.awt.image.Raster)(recoveredValue4)).getNumDataElements();
      int recoveredValue6 = (recoveredValue3 * recoveredValue5);
      return (int)(recoveredValue6);
   }
}
