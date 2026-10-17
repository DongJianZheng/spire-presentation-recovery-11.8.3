package com.spire.presentation.packages;

import com.spire.presentation.ActiveSlide;
import com.spire.presentation.ISlideComponent;
import com.spire.presentation.Presentation;

public interface sprzia extends ISlideComponent {
   @Override
   ActiveSlide getSlide() throws Exception;

   @Override
   Presentation getPresentation() throws Exception;
}
