package com.spire.presentation.diagrams;

public interface ISmartArt {
   SmartArtLayoutType getLayoutType();

   SmartArtStyleType getStyle();

   void setStyle(SmartArtStyleType smartartstyletype) throws Exception;

   ISmartArtNodeCollection getNodes();

   void reset() throws Exception;

   void setColorStyle(SmartArtColorType smartartcolortype) throws Exception;

   SmartArtColorType getColorStyle();
}
