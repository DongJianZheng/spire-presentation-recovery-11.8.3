package com.spire.presentation.packages;

import java.security.AlgorithmParameters;
import java.security.spec.AlgorithmParameterSpec;

public class sprmfi {
   public static AlgorithmParameterSpec spr_u258B__u233C_/* $VF was: spr▋⌼ */(AlgorithmParameters algorithmparameters, Class[] aclass) {
      try {
         return algorithmparameters.getParameterSpec(AlgorithmParameterSpec.class);
      } catch (Exception exception1) {
         int i;
         for (int j = i = 0; j != aclass.length; j = ++i) {
            if (aclass[i] != null) {
               try {
                  return algorithmparameters.getParameterSpec(aclass[i]);
               } catch (Exception exception) {
               }
            }
         }

         return null;
      }
   }
}
