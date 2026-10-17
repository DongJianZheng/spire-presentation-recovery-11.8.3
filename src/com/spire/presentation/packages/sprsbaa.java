package com.spire.presentation.packages;

import java.util.Iterator;

@sprtea
public class sprsbaa implements Iterable, Iterator {
   private String spr_u2026_;
   private int spr_u203C_;
   private int spr_u201D_;
   private int spr_u2031_;

   public sprsbaa(String s) {
      this.spr_u2511__u00A7_/* $VF was: spr┑§ */(s);
   }

   public void spr_u2504_/* $VF was: spr┄ */() {
      this.spr_u203C_ = 0;
      this.spr_u201D_ = 0;
   }

   public int spr_u257B__u00A7_/* $VF was: spr╻§ */() {
      return this.spr_u201D_;
   }

   @Override
   public void remove() {
      throw new UnsupportedOperationException();
   }

   @Override
   public Iterator iterator() {
      return this;
   }

   public int spr_u233B__u2523_/* $VF was: spr⌻┣ */() {
      if (this.spr_u203C_ == 0) {
         throw new IllegalStateException(sprywh.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0002t2w\"h&n(hgr&igt(ngx\"\u007f):4n&h3\u007f#4"));
      } else {
         return this.spr_u2031_;
      }
   }

   public static int spr_u21C6__u2523_/* $VF was: spr⇆┣ */(String s) {
      int i = 0;

      sprsbaa a;
      for (sprsbaa sprsbaax = a = new sprsbaa(s); sprsbaax.hasNext(); i++) {
         sprsbaax = a;
      }

      return i;
   }

   @Override
   public Object next() {
      if (this.spr_u203C_ == 0) {
         throw new IllegalStateException(sprjbr.spr_u2156__u201C_/* $VF was: spr⅖“ */("zDJGZX^^PX\u001fB^Y\u001fDP^\u001fHZOQ\nL^^XKO[\u0004"));
      } else {
         return this.spr_u2031_;
      }
   }

   public void spr_u2511__u00A7_/* $VF was: spr┑§ */(String s) {
      this.spr_u2026_ = s == null ? "" : s;
      this.spr_u2504_/* $VF was: spr┄ */();
   }

   @Override
   public boolean hasNext() {
      int recoveredValue0 = this.spr_u203C_;
      java.lang.String recoveredValue1 = this.spr_u2026_;
      int recoveredValue2 = ((java.lang.String)(recoveredValue1)).length();
      if (recoveredValue0 < recoveredValue2) {
         java.lang.String recoveredValue3 = this.spr_u2026_;
         int recoveredValue4 = this.spr_u203C_;
         char recoveredValue5 = ((java.lang.String)(recoveredValue3)).charAt((int)(recoveredValue4));
         char recoveredValue6 = recoveredValue5;
         int recoveredValue7 = this.spr_u203C_;
         this.spr_u201D_ = recoveredValue7;
         int recoveredValue8 = this.spr_u203C_;
         int recoveredValue9 = (recoveredValue8 + 1);
         this.spr_u203C_ = recoveredValue9;
         boolean recoveredValue10 = com.spire.presentation.packages.sprpzz.spr_u00A7__u2523_((char)(recoveredValue6));
         if ((recoveredValue10 ? 1 : 0) == 0) {
            this.spr_u2031_ = recoveredValue6;
            return ((1 & 1) != 0);
         } else {
            int recoveredValue11 = this.spr_u203C_;
            java.lang.String recoveredValue12 = this.spr_u2026_;
            int recoveredValue13 = ((java.lang.String)(recoveredValue12)).length();
            if (recoveredValue11 >= recoveredValue13) {
               this.spr_u2031_ = recoveredValue6;
               return ((1 & 1) != 0);
            } else {
               java.lang.String recoveredValue14 = this.spr_u2026_;
               int recoveredValue15 = this.spr_u203C_;
               char recoveredValue16 = ((java.lang.String)(recoveredValue14)).charAt((int)(recoveredValue15));
               boolean recoveredValue17 = com.spire.presentation.packages.sprpzz.spr_u2503__u252A_((char)(recoveredValue16));
               if ((recoveredValue17 ? 1 : 0) == 0) {
                  this.spr_u2031_ = recoveredValue6;
                  return ((1 & 1) != 0);
               } else {
                  java.lang.String recoveredValue18 = this.spr_u2026_;
                  int recoveredValue19 = this.spr_u203C_;
                  char recoveredValue20 = ((java.lang.String)(recoveredValue18)).charAt((int)(recoveredValue19));
                  int recoveredValue21 = com.spire.presentation.packages.sprpzz.spr_u00B6__u2523_((char)(recoveredValue6), (char)(recoveredValue20));
                  this.spr_u2031_ = recoveredValue21;
                  int recoveredValue22 = this.spr_u203C_;
                  int recoveredValue23 = (recoveredValue22 + 1);
                  this.spr_u203C_ = recoveredValue23;
                  return ((1 & 1) != 0);
               }
            }
         }
      } else {
         return ((0 & 1) != 0);
      }
   }
}
