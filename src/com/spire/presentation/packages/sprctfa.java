package com.spire.presentation.packages;

import java.awt.image.BufferedImage;
import javax.imageio.ImageReader;
import javax.imageio.event.IIOReadUpdateListener;

public class sprctfa implements IIOReadUpdateListener {
   public final sprjlfa spr_u2031_;

   @Override
   public void thumbnailUpdate(ImageReader imagereader, BufferedImage bufferedimage, int i, int j, int k, int l, int i1, int j1, int[] aint) {
   }

   @Override
   public void thumbnailPassComplete(ImageReader imagereader, BufferedImage bufferedimage) {
   }

   @Override
   public void imageUpdate(ImageReader imagereader, BufferedImage bufferedimage, int i, int j, int k, int l, int i1, int j1, int[] aint) {
      sprjlfa.spr_u2031__u201D__uFEFF__u2014_/* $VF was: spr‱”﻿— */(this.spr_u2031_, bufferedimage, i, j, k, l, i1, j1, aint);
   }

   @Override
   public void thumbnailPassStarted(ImageReader imagereader, BufferedImage bufferedimage, int i, int j, int k, int l, int i1, int j1, int k1, int[] aint) {
   }

   @Override
   public void passComplete(ImageReader imagereader, BufferedImage bufferedimage) {
      sprjlfa.spr_u2155__u201C__uFEFF__u2014_/* $VF was: spr⅕“﻿— */(this.spr_u2031_, bufferedimage);
   }

   @Override
   public void passStarted(ImageReader imagereader, BufferedImage bufferedimage, int i, int j, int k, int l, int i1, int j1, int k1, int[] aint) {
      sprjlfa.spr_uFE3B__u201D__uFEFF__u2014_/* $VF was: spr︻”﻿— */(this.spr_u2031_, bufferedimage, i, j, k, l, i1, j1, k1, aint);
   }

   public sprctfa(sprjlfa sprjlfa) {
      this.spr_u2031_ = sprjlfa;
   }
}
