package com.spire.presentation;

public interface ILayout {
   ISlide[] getDependingSlides();

   SlideLayoutType getLayoutType();

   String getName();
}
