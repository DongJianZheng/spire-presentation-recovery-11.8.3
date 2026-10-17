package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

public class sprwbn {
   public static int spr_u2594__u21C6_/* $VF was: spr▔⇆ */(InputStream inputstream) {
      if (inputstream instanceof sprazm) {
         return ((sprazm)inputstream).spr_u2589__u222B_/* $VF was: spr▉∫ */();
      }

      if (inputstream instanceof sprrzm) {
         return ((sprrzm)inputstream).spr_u2589__u222B_/* $VF was: spr▉∫ */();
      }

      if (inputstream instanceof ByteArrayInputStream) {
         return ((ByteArrayInputStream)inputstream).available();
      }

      if (inputstream instanceof FileInputStream) {
         try {
            FileChannel filechannel;
            long i = (filechannel = ((FileInputStream)inputstream).getChannel()) != null ? filechannel.size() : 2147483647L;
            if (i < 2147483647L) {
               return (int)i;
            }
         } catch (IOException ioexception) {
         }
      }

      long j;
      return (j = Runtime.getRuntime().maxMemory()) > 2147483647L ? Integer.MAX_VALUE : (int)j;
   }
}
