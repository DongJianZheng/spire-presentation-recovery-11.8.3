package com.spire.presentation.packages;

import java.util.Iterator;

public class sprosda {
   private sprwvn spr_u203C_;
   private byte[] spr_u201D_;
   private byte spr_u2031_;

   public sprosda(byte i) {
      this((byte)i, null);
   }

   public sprosda(byte[] abyte) {
      this.spr_u2031_ = abyte[0];
      int i = 0;
      int j;
      if ((j = abyte[1] & 255) > 128) {
         i = j - 128;
         j = 0;

         int k;
         for (int j1 = k = 0; j1 < i; j1 = k) {
            int l;
            j1 = l = j * 256;
            byte b0 = abyte[k + 2];
            k++;
            j = j1 + (b0 & 255);
         }
      } else if (j == 128) {
         throw new sprmmia(sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */("!&\u0010-\u0012!\u001a-\u0010h\u0018-\u001a/\u0000 T-\u001a+\u001b,\u001d&\u0013f"));
      }

      byte[] abyte1 = new byte[j];
      boolean flag1 = true;
      this.spr_u201D_ = abyte1;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 2 + i, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(this.spr_u201D_), 0, j);
      if ((this.spr_u2031_ & 255 & 32) == 32) {
         int i1 = 2 + i;
         int[] aint1 = new int[1];
         boolean flag = true;
         aint1[0] = i1;
         int[] aint = aint1;
         this.spr_u2020__u215F_/* $VF was: spr†⅟ */(abyte, aint, abyte.length);
         i1 = aint[0];
      }
   }

   public void spr_u2022__u215F_/* $VF was: spr•⅟ */(byte[] abyte, int[] aint, byte[] abyte1, int[] aint1, byte[][] abyte2) {
      abyte1[0] = abyte[aint[0]++];
      aint1[0] = abyte[aint[0]++] & 255;
      if ((aint1[0] & 128) == 128) {
         int i = aint1[0] & 127;
         aint1[0] = 0;

         int j;
         for (int k = j = 0; k < i; k = j) {
            int l = aint1[0] * 256 + (abyte[aint[0]++] & 255);
            j++;
            aint1[0] = l;
         }
      }

      byte[] abyte3 = new byte[aint1[0]];
      boolean flag = true;
      abyte2[0] = abyte3;
      sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), aint[0], sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2[0]), 0, aint1[0]);
   }

   public byte spr_u232E__u00AC_/* $VF was: spr⌮¬ */() {
      return this.spr_u2031_;
   }

   public void spr_u2046__u215E_/* $VF was: spr⁆⅞ */(String s) {
      if (s == null) {
         throw new sprkyja(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("E6O:M>N:"));
      }

      sprgfja sprgfja = sprbhja.spr_u252D__u215B_/* $VF was: spr┭⅛ */(s);

      try {
         byte[] abyte = this.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
         sprgfja.spr_u215F__u00A9_/* $VF was: spr⅟© */(abyte, 0, abyte.length);
      } finally {
         if (sprgfja != null) {
            sprgfja.spr_u222C__uFEFF__u2014_/* $VF was: spr∬﻿— */();
         }
      }
   }

   @Override
   public String toString() {
      sprghha sprghhax;
      sprghha sprghhax__local94_15 = sprghhax = new sprghha();
      String s = sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */(" )\u0013rT3D5T3E5");
      Object[] aobject = new Object[2];
      boolean flag = true;
      aobject[0] = sprlyja.spr_u232E__u222D__uFEFF__u2014_/* $VF was: spr⌮∭﻿— */(this.spr_u2031_, sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("{m"));
      aobject[1] = sprbcja.spr_u2026_;
      sprghha.spr_u2591__u21C7__uFEFF__u2014_/* $VF was: spr░⇇﻿— */(sprghhax__local94_15, s, aobject);
      s = sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0004\u0011&\u0013<\u001crT3D5T3E5");
      aobject = new Object[2];
      flag = true;
      aobject[0] = this.spr_u2540_/* $VF was: spr╀ */().length;
      aobject[1] = sprbcja.spr_u2026_;
      sprghha.spr_u2591__u21C7__uFEFF__u2014_/* $VF was: spr░⇇﻿— */(sprghhax__local94_15, s, aobject);
      sprghhax__local94_15.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("\tB3V:\u0019\u007f"));
      sprghhax__local94_15.spr_u253F__u2523_/* $VF was: spr┿┣ */(sprbcja.spr_u2026_);
      int i = 0;

      for (int j = i; j < this.spr_u2540_/* $VF was: spr╀ */().length; j = ++i) {
         s = sprsph.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u000fx\th");
         aobject = new Object[1];
         flag = true;
         aobject[0] = sprlyja.spr_u232E__u222D__uFEFF__u2014_/* $VF was: spr⌮∭﻿— */(this.spr_u2540_/* $VF was: spr╀ */()[i], sprtkm.spr_u2156__u201C_/* $VF was: spr⅖“ */("{m"));
         sprghha.spr_u2591__u21C7__uFEFF__u2014_/* $VF was: spr░⇇﻿— */(sprghhax__local94_15, s, aobject);
         if ((i + 1) % 16 == 0) {
            s = sprbcja.spr_u2026_;
            aobject = new Object[0];
            flag = true;
            sprghha.spr_u2591__u21C7__uFEFF__u2014_/* $VF was: spr░⇇﻿— */(sprghhax__local94_15, s, aobject);
         }
      }

      return sprghhax__local94_15.toString();
   }

   public void spr_u2020__u215F_/* $VF was: spr†⅟ */(byte[] abyte, int[] aint, int i) {
      byte b0 = 0;
      int j = 0;
      byte[] abyte1 = null;
      int[] aint4 = aint;

      while (aint4[0] < i - 1) {
         byte[] aint3 = new byte[1];
         boolean flag = true;
         aint3[0] = b0;
         byte[] abyte2 = (byte[])aint3;
         int[] aint3__int_array_735_135 = new int[1];
         flag = true;
         aint3__int_array_735_135[0] = j;
         int[] aint1 = aint3__int_array_735_135;
         byte[][] abyte4 = new byte[1][];
         flag = true;
         abyte4[0] = abyte1;
         byte[][] abyte3 = abyte4;
         this.spr_u2022__u215F_/* $VF was: spr•⅟ */(abyte, aint, abyte2, aint1, abyte3);
         b0 = abyte2[0];
         j = aint1[0];
         abyte1 = abyte4[0];
         if (b0 == 0) {
            aint4 = aint;
         } else {
            sprosda sprosda = this.spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(new sprosda(b0, abyte1));
            if ((b0 & 255 & 32) == 32) {
               int k = aint[0];
               aint3__int_array_735_135 = new int[1];
               flag = true;
               aint3__int_array_735_135[0] = k;
               int[] aint2 = aint3__int_array_735_135;
               sprosda.spr_u2020__u215F_/* $VF was: spr†⅟ */(abyte, aint2, k + j);
               k = aint3__int_array_735_135[0];
            }

            aint4 = aint;
            aint[0] += j;
         }
      }
   }

   public sprosda spr_uFE3C__u215E_/* $VF was: spr︼⅞ */(sprosda sprosda) {
      if (sprosda != null) {
         if (this.spr_u203C_ == null) {
            this.spr_u203C_ = new sprwvn();
         }

         this.spr_u203C_.spr_u3028__u00AC_/* $VF was: spr〨¬ */(sprosda);
      }

      return sprosda;
   }

   public sprosda spr_u232C__u00A9_/* $VF was: spr⌬© */(int i) {
      try {
         return this.spr_u203C_ != null && i < this.spr_u203C_.size() ? (sprosda)this.spr_u203C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i) : null;
      } catch (sprquha sprquha) {
         return null;
      }
   }

   public int spr_u2593__u00AC_/* $VF was: spr▓¬ */() {
      return this.spr_u203C_ == null ? 0 : this.spr_u203C_.size();
   }

   public void spr_u25A5__u232D_/* $VF was: spr▥⌭ */(byte[] abyte) {
      if (abyte != null) {
         this.spr_u201D_ = (byte[])abyte.clone();
      }
   }

   public boolean spr_u2518__u215F_/* $VF was: spr┘⅟ */(byte[] abyte) {
      return this.spr_u222C__u215F_/* $VF was: spr∬⅟ */(this.spr_u201D_, abyte);
   }

   public boolean spr_u2556__u215E_/* $VF was: spr╖⅞ */(byte[] abyte) {
      return this.spr_u222C__u215F_/* $VF was: spr∬⅟ */(this.spr_u00A7__u00AC_/* $VF was: spr§¬ */(), abyte);
   }

   public sprosda() {
      this((byte)0, null);
   }

   public int spr_u2031__u2013_/* $VF was: spr‱– */() {
      return this.spr_u201D_ != null ? this.spr_u201D_.length : 0;
   }

   public sprosda spr_u00A9__u215F_/* $VF was: spr©⅟ */(int i, byte j) {
      try {
         if (this.spr_u203C_ != null && i < this.spr_u203C_.size()) {
            sprosda sprosda;
            return (sprosda = (sprosda)this.spr_u203C_.spr_u232C__u00A9_/* $VF was: spr⌬© */(i)).spr_u232E__u00AC_/* $VF was: spr⌮¬ */() == j ? sprosda : null;
         } else {
            return null;
         }
      } catch (sprquha sprquha) {
         return null;
      }
   }

   public byte[] spr_u2540_/* $VF was: spr╀ */() {
      if (this.spr_u201D_ == null) {
         this.spr_u00A7__u00AC_/* $VF was: spr§¬ */();
      }

      return (byte[])this.spr_u201D_.clone();
   }

   public sprosda(byte i, byte[] abyte) {
      this.spr_u2031_ = (byte)i;
      this.spr_u201D_ = abyte;
   }

   public byte[] spr_u00A7__u00AC_/* $VF was: spr§¬ */() {
      byte[] abyte = null;
      if (this.spr_u2593__u00AC_/* $VF was: spr▓¬ */() > 0) {
         int i = 0;
         sprwvn sprwvn = new sprwvn();

         Iterator iterator;
         for (Iterator iterator1 = iterator = this.spr_u203C_.iterator(); iterator1.hasNext(); iterator1 = iterator) {
            byte[] abyte1 = ((sprosda)iterator.next()).spr_u00A7__u00AC_/* $VF was: spr§¬ */();
            sprwvn.spr_u3028__u00AC_/* $VF was: spr〨¬ */(abyte1);
            i += abyte1.length;
         }

         byte[] abyte4 = new byte[i];
         boolean flag6 = true;
         abyte = abyte4;
         int l = 0;

         int j;
         for (int j1 = j = 0; j1 < this.spr_u203C_.size(); j1 = j) {
            byte[] abyte3;
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte3 = (byte[])sprwvn.spr_u232C__u00A9_/* $VF was: spr⌬© */(j)),
               0,
               sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte),
               l,
               abyte3.length
            );
            j++;
            l += abyte3.length;
         }
      } else if (this.spr_u201D_ != null) {
         abyte = this.spr_u201D_;
      }

      int k = 0;
      byte[] abyte2;
      if (abyte != null) {
         int i1;
         sprosda sprosda;
         if ((i1 = abyte.length) > 127) {
            if (i1 <= 255) {
               byte[] abyte5 = new byte[3 + i1];
               boolean flag = true;
               abyte2 = abyte5;
               sprosda = this;
               sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), 3, i1);
               k = 129;
               abyte2[2] = (byte)i1;
            } else if (i1 <= 65535) {
               byte[] abyte6 = new byte[4 + i1];
               boolean flag1 = true;
               abyte2 = abyte6;
               sprosda = this;
               sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), 4, i1);
               k = 130;
               abyte2[2] = (byte)(i1 >> 8);
               abyte2[3] = (byte)i1;
            } else if (i1 <= 16777215) {
               byte[] abyte7 = new byte[5 + i1];
               boolean flag2 = true;
               abyte2 = abyte7;
               sprosda = this;
               sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), 5, i1);
               k = 131;
               abyte2[2] = (byte)(i1 >> 16);
               abyte2[3] = (byte)(i1 >> 8);
               abyte2[4] = (byte)i1;
            } else {
               byte[] abyte8 = new byte[6 + i1];
               boolean flag3 = true;
               abyte2 = abyte8;
               sprosda = this;
               sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), 6, i1);
               k = 132;
               abyte2[2] = (byte)(i1 >> 24);
               abyte2[3] = (byte)(i1 >> 16);
               abyte2[4] = (byte)(i1 >> 8);
               abyte2[5] = (byte)i1;
            }
         } else {
            byte[] abyte9 = new byte[2 + i1];
            boolean flag4 = true;
            abyte2 = abyte9;
            sprosda = this;
            sprkgka.spr_u2594__u2447__uFEFF__u2014_/* $VF was: spr▔⑇﻿— */(sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte), 0, sprvvja.spr_u2243__u2158_/* $VF was: spr≃⅘ */(abyte2), 2, i1);
            k = i1;
         }

         if (sprosda.spr_u201D_ == null) {
            this.spr_u201D_ = abyte;
         }
      } else {
         byte[] abyte10 = new byte[2];
         boolean flag5 = true;
         abyte2 = abyte10;
      }

      abyte2[0] = this.spr_u2031_;
      abyte2[1] = (byte)k;
      return abyte2;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = (2 ^ 5) << 3 ^ 4;
      int l1 = 5 << 4 ^ 2 ^ 5;
      int i2 = 1 << 3 ^ 3;
      int j2 = s.length();
      char[] achar1 = new char[j2];
      boolean flag = true;
      int j;
      int i1 = j = j2 - 1;
      char[] achar = achar1;
      int k = i2;
      int l = i1;
      int i = k1;

      while (l >= 0) {
         l1 = j;
         int j1 = s.charAt(j);
         j--;
         achar[l1] = (char)(j1 ^ i);
         if (j < 0) {
            break;
         }

         j1 = j--;
         achar[j1] = (char)(s.charAt(j1) ^ k);
         l = j;
      }

      return new String(achar);
   }

   private boolean spr_u222C__u215F_(byte[] arg0, byte[] arg1) {
      boolean var3 = arg0.length == arg1.length;
      int var4;
      if (var3) {
         for(int var10000 = var4 = 0; var10000 < arg0.length; var10000 = var4) {
            if (arg0[var4] != arg1[var4]) {
               return false;
            }

            ++var4;
         }
      }

      return var3;
   }
}
