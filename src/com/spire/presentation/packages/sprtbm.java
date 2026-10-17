package com.spire.presentation.packages;

import java.io.ByteArrayInputStream;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.channels.FileChannel;

public class sprtbm {
   private static final long spr_u2031_ = Runtime.getRuntime().maxMemory();

   public static int spr_u2594__u21C6_/* $VF was: spr▔⇆ */(InputStream inputstream) {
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

      return spr_u2031_ > 2147483647L ? Integer.MAX_VALUE : (int)spr_u2031_;
   }
}
