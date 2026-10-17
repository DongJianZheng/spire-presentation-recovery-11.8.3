package com.spire.presentation.drawing;

import com.spire.presentation.packages.sprgmja;
import java.awt.image.BufferedImage;

public interface IImageData {
   String getContentType();

   int getWidth() throws Exception;

   int getHeight() throws Exception;

   @Override
   int hashCode();

   int getX() throws Exception;

   String getRelativePath();

   sprgmja spr_u2578__u00AE_/* $VF was: spr╸® */() throws Exception;

   int getY() throws Exception;

   BufferedImage getImage() throws Exception;

   byte[] getData();
}
