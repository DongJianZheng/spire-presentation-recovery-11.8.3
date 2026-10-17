package com.spire.presentation.packages;

import java.io.File;
import java.io.IOException;

public class sprinn extends Thread {
   private final File spr_u2031_;

   public sprinn(File file1) {
      this.spr_u2031_ = file1;
   }

   public static void main(String[] astring) {
      File file1;
      if (astring.length == 1 && (file1 = new File(astring[0])).exists()) {
         long i = System.currentTimeMillis();

         while (!file1.delete() && file1.exists()) {
            try {
               Thread.sleep(10L);
            } catch (InterruptedException interruptedexception) {
            }

            if (System.currentTimeMillis() - i > 5000L) {
               System.err
                  .println(
                     new StringBuilder().insert(0, sprxry.spr_u2156__u201C_/* $VF was: spr⅖“ */("B{txe4o{u4sql{wq!`dyq4g}mq;4")).append(file1.getAbsolutePath()).toString()
                  );
               break;
            }
         }
      }

      System.exit(0);
   }

   @Override
   public void run() {
      if (!sprjkn.spr_u2584__u2022_/* $VF was: spr▄• */()) {
         try {
            Runtime runtime = Runtime.getRuntime();
            String[] astring = new String[5];
            boolean flag = true;
            boolean flag1 = false;
            astring[0] = System.getProperty("java.home") + sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("F2\u0000>F:\b&\b");
            astring[1] = sprxry.spr_u2156__u201C_/* $VF was: spr⅖“ */("9bd");
            astring[2] = System.getProperty(sprhyda.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u00031\u001f1G3\u00051\u001a#G \b$\u0001"));
            astring[3] = this.getClass().getName();
            astring[4] = this.spr_u2031_.getAbsolutePath();
            runtime.exec(astring);
            return;
         } catch (IOException ioexception) {
            ioexception.printStackTrace();
         }
      }
   }
}
