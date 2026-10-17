package com.spire.presentation.packages;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

public final class sprjzp {
   private boolean spr_u00B6_;
   private long spr_u201C_;
   private final String spr_u2018_;
   private final File[] spr_u2020_;
   private final long[] spr_u203C_;
   private final File[] spr_u201D_;
   private sprwdq spr_u2031_;
   public final sprfaq spr_u2026_;


   public sprjzp(sprfaq cache, String key, sprccq marker) {
      this(cache, key);
   }

   private sprjzp(sprfaq cache, String key) {
      this.spr_u2026_ = cache;
      this.spr_u2018_ = key;
      int count = sprfaq.spr_u2444__u2534_(cache);
      this.spr_u203C_ = new long[count];
      this.spr_u201D_ = new File[count];
      this.spr_u2020_ = new File[count];
      StringBuilder name = new StringBuilder(key).append('.');
      int prefixLength = name.length();
      for (int index = 0; index < count; index++) {
         name.append(index);
         this.spr_u201D_[index] = new File(sprfaq.spr_u2531__u2535_(cache), name.toString());
         name.append(sprqwg.spr_u2156__u201C_("<#\u007f'"));
         this.spr_u2020_[index] = new File(sprfaq.spr_u2531__u2535_(cache), name.toString());
         name.setLength(prefixLength);
      }
   }

   public sprfcq spr_u2541__u2536_/* $VF was: spr╁┶ */() {
      if (!Thread.holdsLock(this.spr_u2026_)) {
         throw new AssertionError();
      }

      sprrca[] asprrca1 = new sprrca[sprfaq.spr_u2444__u2534_/* $VF was: spr⑄┴ */(this.spr_u2026_)];
      boolean flag = true;
      sprrca[] asprrca = asprrca1;
      long[] along = (long[])this.spr_u203C_.clone();

      try {
         int i;
         for (int l = i = 0; l < sprfaq.spr_u2444__u2534_/* $VF was: spr⑄┴ */(this.spr_u2026_); l = i) {
            spreba spreba = sprfaq.spr_u25D0__u2535_/* $VF was: spr◐┵ */(this.spr_u2026_);
            int i1 = i;
            sprrca sprrca = spreba.spr_u2586__u00AE_/* $VF was: spr▆® */(this.spr_u201D_[i]);
            i++;
            asprrca[i1] = sprrca;
         }

         return new sprfcq(this.spr_u2026_, this.spr_u2018_, this.spr_u201C_, asprrca, along, null);
      } catch (FileNotFoundException filenotfoundexception) {
         int j;
         for (int k = j = 0; k < sprfaq.spr_u2444__u2534_/* $VF was: spr⑄┴ */(this.spr_u2026_) && asprrca[j] != null; k = j) {
            sprtpp.spr_u25A1__u2535_/* $VF was: spr□┵ */(asprrca[j++]);
         }

         return null;
      }
   }

   public void spr_u258C__u2535_/* $VF was: spr▌┵ */(sprhla sprhla) throws IOException {
      long[] along = this.spr_u203C_;
      int i = this.spr_u203C_.length;

      int j;
      for (int l = j = 0; l < i; l = j) {
         long k = along[j];
         j++;
         sprhla.spr_u2592__u00A9_/* $VF was: spr▒© */(32).spr_u2541__u00AE_/* $VF was: spr╁® */(k);
      }
   }

   public static sprwdq spr_u2516__u2535_(sprjzp arg0) {
      return arg0.spr_u2031_;
   }


   public static String spr_u2103__u2535_(sprjzp entry) {
      return entry.spr_u2018_;
   }

   public static File[] spr_u215D__u2535_(sprjzp entry) {
      return entry.spr_u2020_;
   }

   public static File[] spr_u322B__u20E1__u2535_(sprjzp entry) {
      return entry.spr_u201D_;
   }

   public static long spr_u2579__u2535_(sprjzp entry) {
      return entry.spr_u201C_;
   }

   public static long[] spr_u257E__u2535_(sprjzp entry) {
      return entry.spr_u203C_;
   }

   public static long spr_u250B__u2534_(sprjzp entry, long sequence) {
      entry.spr_u201C_ = sequence;
      return entry.spr_u201C_;
   }

   public static sprwdq spr_u25D1__u2535_(sprjzp entry, sprwdq editor) {
      entry.spr_u2031_ = editor;
      return entry.spr_u2031_;
   }

   public static boolean spr_u233E__u2535_(sprjzp entry, boolean readable) {
      entry.spr_u00B6_ = readable;
      return entry.spr_u00B6_;
   }

   public static boolean spr_u215F__u2535_(sprjzp arg0) {
      return arg0.spr_u00B6_;
   }

   public static void spr_u250A__u2534_(com.spire.presentation.packages.sprjzp arg0, java.lang.String[] arg1) throws java.io.IOException {
      arg0.spr_u2023__u2534_((java.lang.String[])(arg1));
      return;
   }

   private void spr_u2023__u2534_(java.lang.String[] arg0) throws java.io.IOException {
      int recoveredValue0 = arg0.length;
      com.spire.presentation.packages.sprfaq recoveredValue1 = ((com.spire.presentation.packages.sprjzp)(this)).spr_u2026_;
      int recoveredValue2 = com.spire.presentation.packages.sprfaq.spr_u2444__u2534_((com.spire.presentation.packages.sprfaq)(recoveredValue1));
      if (!(recoveredValue0 == recoveredValue2)) {
         java.io.IOException recoveredValue3 = this.spr_u2447__u2535_((java.lang.String[])(arg0));
         throw recoveredValue3;
      }
      try {
         int recoveredValue4 = 0;
         int recoveredValue5 = (int)(recoveredValue4);
         looprecoveredValue6: while (true) {
            int recoveredValue7 = arg0.length;
            if (recoveredValue5 >= recoveredValue7) {
               return;
            } else {
               long[] recoveredValue8 = ((com.spire.presentation.packages.sprjzp)(this)).spr_u203C_;
               java.lang.String recoveredValue9 = arg0[recoveredValue5];
               long recoveredValue10 = java.lang.Long.parseLong((java.lang.String)(recoveredValue9));
               int recoveredValue11 = recoveredValue5 + (1);
               recoveredValue8[recoveredValue5] = recoveredValue10;
               int recoveredValue12 = (int)(recoveredValue11);
               recoveredValue5 = recoveredValue12;
               continue looprecoveredValue6;
            }
         }
      } catch (java.lang.NumberFormatException recoveredValue13) {
         java.io.IOException recoveredValue14 = this.spr_u2447__u2535_((java.lang.String[])(arg0));
         throw recoveredValue14;
      }
   }

   private java.io.IOException spr_u2447__u2535_(java.lang.String[] arg0) throws java.io.IOException {
      java.io.IOException recoveredValue9 = new java.io.IOException((java.lang.String)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((((java.lang.StringBuilder)((new java.lang.StringBuilder()))).insert((int)(0), (java.lang.String)((com.spire.presentation.packages.sprtsn.spr_u2156__u201C_((java.lang.String)(("oY\u007fOjRyC\u007fS:]uBhY{[:[sY\u007f\r:"))))))))).append((java.lang.String)((java.util.Arrays.toString((java.lang.Object[])(arg0)))))))).toString())));
      throw recoveredValue9;
   }
}
