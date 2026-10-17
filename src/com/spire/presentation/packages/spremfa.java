package com.spire.presentation.packages;

import java.awt.Composite;
import java.awt.CompositeContext;
import java.awt.RenderingHints;
import java.awt.image.ColorModel;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;

public final class spremfa implements Composite {
   private static final Class[] spr_u201D_;
   private Constructor spr_u2031_;

   public spremfa(Class oclass) {
      try {
         this.spr_u2031_ = oclass.getConstructor(spr_u201D_);
      } catch (NoSuchMethodException nosuchmethodexception) {
      }
   }

   @Override
   public CompositeContext createContext(ColorModel colormodel, ColorModel colormodel1, RenderingHints renderinghints) {
      try {
         Constructor constructor = this.spr_u2031_;
         Object[] aobject = new Object[3];
         boolean flag = true;
         aobject[0] = colormodel;
         aobject[1] = colormodel1;
         aobject[2] = renderinghints;
         return (CompositeContext)constructor.newInstance(aobject);
      } catch (IllegalArgumentException illegalargumentexception) {
      } catch (InstantiationException instantiationexception) {
      } catch (IllegalAccessException illegalaccessexception) {
      } catch (InvocationTargetException invocationtargetexception) {
      }

      return null;
   }

   static {
      Class[] aclass = new Class[3];
      boolean flag = true;
      aclass[0] = ColorModel.class;
      aclass[1] = ColorModel.class;
      aclass[2] = RenderingHints.class;
      spr_u201D_ = aclass;
   }
}
