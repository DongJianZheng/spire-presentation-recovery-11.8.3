package com.spire.presentation;

import com.spire.presentation.packages.spreen;
import com.spire.presentation.packages.spresca;
import com.spire.presentation.packages.sprfrca;
import com.spire.presentation.packages.sprftaa;
import com.spire.presentation.packages.sprgkz;
import com.spire.presentation.packages.sprjvaa;
import com.spire.presentation.packages.sprovja;
import com.spire.presentation.packages.sprpdja;
import com.spire.presentation.packages.sprraia;
import com.spire.presentation.packages.sprrbca;
import com.spire.presentation.packages.sprww;
import com.spire.presentation.packages.spryfz;
import java.util.ArrayList;
import java.util.Iterator;

public abstract class WavAudioCollection implements sprww {
   private static String[] spr_u2026_;
   private sprrbca spr_u203C_;
   private ArrayList spr_u201D_ = new ArrayList();
   private static int[][] spr_u2031_;

   public sprfrca spr_u21A0__u3004_/* $VF was: spr↠〄 */(String s) {
      Iterator iterator = this.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         sprfrca a;
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */((a = (sprfrca)iterator.next()).getPartName(), s)) {
            return a;
         }
      }

      return null;
   }

   public sprfrca spr_u2504__u2153_/* $VF was: spr┄⅓ */(String s) throws Exception {
      sprfrca a;
      return (a = this.spr_u21A0__u3004_/* $VF was: spr↠〄 */(s)) == null
         ? spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(
            this.get(sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(this.spr_u201D_, new sprfrca(this.spr_u203C_.spr_u2595__uFEFF__u2014_.spr_u257B__u2591_/* $VF was: spr╻░ */(s), this.spr_u203C_.spr_u2595__uFEFF__u2014_))),
            sprfrca.class
         )
         : a;
   }

   public boolean spr_u2440__u2516_/* $VF was: spr⑀┖ */(String s) {
      Iterator iterator = this.spr_u201D_.iterator();

      while (iterator.hasNext()) {
         if (sprraia.spr_u25A5__u21C6__uFEFF__u2014_/* $VF was: spr▥⇆﻿— */(((sprfrca)iterator.next()).getPartName(), s)) {
            return true;
         }
      }

      return false;
   }

   public void spr_u215C__u2505_/* $VF was: spr⅜┅ */(Object[] aobject, int i) {
      sprovja.spr_u232D__u2444__uFEFF__u2014_/* $VF was: spr⌭⑄﻿— */(this.spr_u201D_, aobject, i);
   }

   public IAudioData append(spreen spreen) throws Exception {
      sprpdja sprpdja = new sprpdja();
      byte[] abyte1 = new byte[4096];
      boolean flag = true;
      byte[] abyte = abyte1;
      spreen spreenx = spreen;

      int a;
      while ((a = spreenx.spr_u2586__u00AC_/* $VF was: spr▆¬ */(abyte, 0, abyte.length)) > 0) {
         spreenx = spreen;
         sprpdja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, a);
      }

      abyte = sprpdja.spr_u2584__u222B_/* $VF was: spr▄∫ */();
      return this.append(abyte, null, null);
   }

   @Override
   public Object getSyncRoot() {
      return this;
   }

   @Override
   public int size() {
      return this.getCount();
   }

   @Override
   public boolean isSynchronized() {
      return false;
   }

   public static int spr_u215E__u2153_/* $VF was: spr⅞⅓ */(byte[] abyte) {
      int a;
      for (int i1 = a = 0; i1 < spr_u2031_.length; i1 = ++a) {
         int[] aint = spr_u2031_[a];
         int j = 0;
         int ax;
         i1 = ax = 0;

         while (true) {
            if (i1 >= aint.length) {
               i1 = j;
               break;
            }

            int axx;
            byte axxx;
            if (((axxx = (byte)(~(((axx = aint[ax]) & 65535) >> 8))) & 255 & axx & 65535) != (axxx & 255 & abyte[ax] & 255)) {
               byte b1;
               i1 = b1 = 1;
               break;
            }

            i1 = ++ax;
         }

         if (i1 == 0) {
            return a;
         }
      }

      return -1;
   }

   public int spr_u257B__u2153_/* $VF was: spr╻⅓ */(sprfrca sprfrca) {
      sprfrca.spr_u201D_ = this.spr_u203C_;
      return sprovja.spr_u25D0__u2444__uFEFF__u2014_/* $VF was: spr◐⑄﻿— */(this.spr_u201D_, sprfrca);
   }

   public IAudioData append(IAudioData iaudiodata) throws Exception {
      if (this.spr_u21A0__u3004_/* $VF was: spr↠〄 */(spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iaudiodata, sprfrca.class).getPartName()) == iaudiodata) {
         return iaudiodata;
      }

      int i = spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iaudiodata, sprfrca.class).getPartName().lastIndexOf(46);
      return this.append(
         spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iaudiodata, sprfrca.class).spr_u2541__u2539_/* $VF was: spr╁┹ */(),
         null,
         i >= 0 ? spresca.spr_u2527__u2158_/* $VF was: spr┧⅘ */(iaudiodata, sprfrca.class).getPartName().substring(i + 1) : null
      );
   }

   public sprfrca append(byte[] abyte, String s, String s1) throws Exception {
      long a = sprjvaa.spr_u25CF__u2528_/* $VF was: spr●┨ */(abyte);
      Iterator iterator = this.spr_u201D_.iterator();

      sprfrca ax;
      label61:
      while (true) {
         Iterator iterator1 = iterator;

         while (iterator1.hasNext()) {
            if ((ax = (sprfrca)iterator.next()).spr_u2536__u2539_/* $VF was: spr┶┹ */() != a) {
               iterator1 = iterator;
            } else {
               if (ax.spr_u2541__u2539_/* $VF was: spr╁┹ */().length == abyte.length) {
                  byte[] abyte1 = ax.spr_u2541__u2539_/* $VF was: spr╁┹ */();
                  int j = 0;
                  int j1;
                  int axx;
                  int i1 = axx = 0;

                  while (true) {
                     if (i1 >= abyte.length) {
                        j1 = j;
                        break;
                     }

                     if (abyte[axx] != abyte1[axx]) {
                        byte b0;
                        j1 = b0 = 1;
                        break;
                     }

                     i1 = ++axx;
                  }

                  if (j1 == 0) {
                     break label61;
                  }
                  continue label61;
               }

               iterator1 = iterator;
            }
         }

         int l = spr_u215E__u2153_/* $VF was: spr⅞⅓ */(abyte);
         String s2 = sprgkz.spr_u2156__u201C_/* $VF was: spr⅖“ */(" \u001d%\u0001.G4\u0006*\u0006.\u001f/");
         String s3 = "audio";
         if (l >= 0) {
            s2 = spr_u2026_[l * 2];
            s3 = spr_u2026_[l * 2 + 1];
         }

         if (s == null || s.length() == 0) {
            s = s2;
         }

         if (s1 == null || s1.length() == 0) {
            s1 = s3;
         }

         spryfz spryfz;
         (spryfz = this.spr_u203C_.spr_u2595__uFEFF__u2014_.spr_u2013__u2592_/* $VF was: spr–▒ */(s, sprftaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("SP\fTSM\u0019D\u0015ASM\u0019D\u0015A"), s1)).spr_u2026_ = abyte;
         sprfrca sprfrcax;
         this.spr_u257B__u2153_/* $VF was: spr╻⅓ */(sprfrcax = new sprfrca(spryfz, this.spr_u203C_.spr_u2595__uFEFF__u2014_));
         return sprfrcax;
      }

      return ax;
   }

   public int getCount() {
      return this.spr_u201D_.size();
   }

   public WavAudioCollection(sprrbca sprrbca) {
      this.spr_u203C_ = sprrbca;
   }

   static {
      String[] astring = new String[10];
      boolean flag = true;
      astring[0] = "audio/wav";
      astring[1] = sprgkz.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\t7");
      astring[2] = sprftaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u001dU\u0018I\u0013\u000f\u0004\r\u0011SQW\u0011A");
      astring[3] = sprgkz.spr_u2156__u201C_/* $VF was: spr⅖“ */("6\u0005 ");
      astring[4] = sprftaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\tD\u0015OSU\u0012K\u0012O\u000bN");
      astring[5] = sprgkz.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0018r");
      astring[6] = sprftaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\tD\u0015OSU\u0012K\u0012O\u000bN");
      astring[7] = sprgkz.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\u0018r");
      astring[8] = sprftaa.spr_u2156__u201C_/* $VF was: spr⅖“ */("A\tD\u0015OSU\u0012K\u0012O\u000bN");
      astring[9] = sprgkz.spr_u2156__u201C_/* $VF was: spr⅖“ */(",\\ ");
      spr_u2026_ = astring;
      int[][] aint = new int[5][];
      flag = true;
      int[] aint1 = new int[16];
      boolean flag1 = true;
      aint1[0] = 82;
      aint1[1] = 73;
      aint1[2] = 70;
      aint1[3] = 70;
      aint1[4] = 65280;
      aint1[5] = 65280;
      aint1[6] = 65280;
      aint1[7] = 65280;
      aint1[8] = 87;
      aint1[9] = 65;
      aint1[10] = 86;
      aint1[11] = 69;
      aint1[12] = 102;
      aint1[13] = 109;
      aint1[14] = 116;
      aint1[15] = 32;
      aint[0] = aint1;
      int[] aint2 = new int[16];
      flag1 = true;
      aint2[0] = 48;
      aint2[1] = 38;
      aint2[2] = 178;
      aint2[3] = 117;
      aint2[4] = 142;
      aint2[5] = 102;
      aint2[6] = 207;
      aint2[7] = 17;
      aint2[8] = 166;
      aint2[9] = 217;
      aint2[10] = 0;
      aint2[11] = 170;
      aint2[12] = 0;
      aint2[13] = 98;
      aint2[14] = 206;
      aint2[15] = 108;
      aint[1] = aint2;
      int[] aint3 = new int[3];
      flag1 = true;
      aint3[0] = 73;
      aint3[1] = 68;
      aint3[2] = 51;
      aint[2] = aint3;
      int[] aint5 = new int[2];
      boolean flag2 = true;
      aint5[0] = 255;
      aint5[1] = 8176;
      aint[3] = aint5;
      int[] aint4 = new int[12];
      flag1 = true;
      aint4[0] = 0;
      aint4[1] = 0;
      aint4[2] = 0;
      aint4[3] = 65280;
      aint4[4] = 102;
      aint4[5] = 116;
      aint4[6] = 121;
      aint4[7] = 112;
      aint4[8] = 77;
      aint4[9] = 52;
      aint4[10] = 65;
      aint4[11] = 32;
      aint[4] = aint4;
      spr_u2031_ = aint;
   }

   public IAudioData append(byte[] abyte) throws Exception {
      return this.append((byte[])abyte.clone(), null, null);
   }

   public IAudioData get(int i) {
      return (sprfrca)this.spr_u201D_.get(i);
   }
}
