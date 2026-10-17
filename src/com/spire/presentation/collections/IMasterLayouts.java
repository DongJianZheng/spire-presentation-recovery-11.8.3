package com.spire.presentation.collections;

import com.spire.presentation.ILayout;
import com.spire.presentation.SlideLayoutType;

public interface IMasterLayouts {
   void removeMasterLayout(int i);

   ILayout getByType(SlideLayoutType slidelayouttype);

   int getCount();

   ILayout get(int i);
}
