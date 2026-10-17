package com.spire.presentation.packages;

import java.util.HashMap;
import java.util.Map;

public class sprhgk implements sprav {
   private Map<Integer, Character> spr_u201D_;
   private Map<Character, Integer> spr_u2031_;

   public sprhgk(String s) {
      this(s.toCharArray());
   }

   public sprhgk(char[] achar) {
      super();
      int j = 0;
      this.spr_u2031_ = new HashMap<>();
      this.spr_u201D_ = new HashMap<>();

      for (int i = 0; j != achar.length; j = i) {
         if (this.spr_u2031_.containsKey(achar[i])) {
            throw new IllegalArgumentException(
               new StringBuilder().insert(0, sprppba.spr_u2156__u201C_/* $VF was: spr⅖“ */("$a0x)w!`%4+q94$q4q#`%p`}.4!x0|!v%`z4")).append(achar[i]).toString()
            );
         }

         this.spr_u2031_.put(achar[i], i);
         this.spr_u201D_.put(i, achar[i++]);
      }
   }

   @Override
   public byte[] spr_u203C__u2013_/* $VF was: spr‼– */(char[] achar) {
      byte[] abyte;
      if (this.spr_u2031_.size() <= 256) {
         byte[] abyte2 = new byte[achar.length];
         byte b1 = 1;
         abyte = abyte2;

         int i;
         for (int l = i = 0; l != achar.length; l = i) {
            int k1 = i;
            b1 = this.spr_u2031_.get(achar[i]).byteValue();
            i++;
            abyte[k1] = b1;
         }
      } else {
         byte[] abyte1 = new byte[achar.length * 2];
         byte b0 = 1;
         abyte = abyte1;

         int k;
         for (int i1 = k = 0; i1 != achar.length; i1 = k) {
            int j = this.spr_u2031_.get(achar[k]);
            abyte[k * 2] = (byte)(j >> 8 & 0xFF);
            int j1 = k * 2 + 1;
            b0 = (byte)(j & 0xFF);
            k++;
            abyte[j1] = b0;
         }
      }

      return abyte;
   }

   @Override
   public int spr_u00A7__u2013_/* $VF was: spr§– */() {
      return this.spr_u2031_.size();
   }

   @Override
   public char[] spr_u215F__u2013_/* $VF was: spr⅟– */(byte[] abyte) {
      char[] achar;
      if (this.spr_u201D_.size() <= 256) {
         char[] achar2 = new char[abyte.length];
         char c1 = '\u0001';
         achar = achar2;

         int i;
         for (int j = i = 0; j != abyte.length; j = i) {
            int l = i;
            c1 = this.spr_u201D_.get(abyte[i] & 255);
            i++;
            achar[l] = c1;
         }
      } else {
         if ((abyte.length & 1) != 0) {
            throw new IllegalArgumentException(sprqjba.spr_u2156__u201C_/* $VF was: spr⅖“ */("'R<\u00051\\'@sW2A:]sD=AsL=U&QsV'W:K4\u0005<A7\u0005?@=B'M"));
         }

         char[] achar1 = new char[abyte.length / 2];
         char c0 = '\u0001';
         achar = achar1;

         byte b0;
         for (byte b1 = b0 = 0; b1 != abyte.length; b1 = b0) {
            int k = b0 / 2;
            c0 = this.spr_u201D_.get(abyte[b0] << 8 & 0xFF00 | abyte[b0 + 1] & 255);
            b0 += 2;
            achar[k] = c0;
         }
      }

      return achar;
   }
}
