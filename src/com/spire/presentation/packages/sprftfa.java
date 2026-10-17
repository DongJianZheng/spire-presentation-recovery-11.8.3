package com.spire.presentation.packages;

public class sprftfa {
   private final int[] spr_u201D_;
   private final sprdufa[] spr_u2031_;

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int j1 = 5 << 4 ^ (3 ^ 5) << 1;
      int k1 = 5 << 4 ^ (2 ^ 5) << 1;
      int l1 = 1 << 3;
      int i2 = s.length();
      char[] achar1 = new char[i2];
      boolean flag = true;
      int j;
      int l = j = i2 - 1;
      char[] achar = achar1;
      int k = l1;
      j1 = l;
      int i = k1;

      while (j1 >= 0) {
         k1 = j;
         int i1 = s.charAt(j);
         j--;
         achar[k1] = (char)(i1 ^ i);
         if (j < 0) {
            break;
         }

         i1 = j--;
         achar[i1] = (char)(s.charAt(i1) ^ k);
         j1 = j;
      }

      return new String(achar);
   }

   public sprftfa(int[] aint) {
      if (aint == null) {
         throw new sprkyja("entries");
      }

      if (aint.length == 0) {
         throw new sprawja(
            "entries",
            sprsly.spr_u2156__u201C_/* $VF was: spr⅖“ */(
               "3\u0003R\u001b\u0017\u0016\u0001\u0003R\u0018\u001c\u0012R\u0007\u0013\u001b\u0017\u0003\u0006\u0012R\u0012\u001c\u0003\u0000\u000eR\u0004\u001a\u0018\u0007\u001b\u0016W\u0010\u0012R\u0004\u0002\u0012\u0011\u001e\u0014\u001e\u0017\u0013\\"
            )
         );
      }

      sprvrx sprvrx = new sprvrx();
      boolean flag = false;

      int i;
      for (int j1 = i = 0; j1 < aint.length; j1 = i) {
         int j;
         int k = (j = aint[i]) >> 16 & 0xFF;
         int l = j >> 8 & 0xFF;
         int i1 = j & 0xFF;
         short short1 = (short)(k * 30 + l * 59 + i1 * 11);
         sprdufa sprdufa = new sprdufa(null);
         sprdufa.spr_u2031_ = short1;
         sprdufa.spr_u201D_ = i++;
         flag = spr_uFE34__u2021__uFEFF__u2014_/* $VF was: spr︴‡﻿— */(sprvrx, sprdufa, flag);
      }

      sprdufa[] asprdufa = new sprdufa[0];
      boolean flag1 = true;
      this.spr_u2031_ = (com.spire.presentation.packages.sprdufa[]) sprvrx.toArray(asprdufa);
      this.spr_u201D_ = aint;
   }

   public int spr_u00A9__u2019_/* $VF was: spr©’ */(int i) {
      int j = i;
      int k = i >> 16 & 0xFF;
      int l = j >> 8 & 0xFF;
      int i1 = j & 0xFF;
      short short1 = (short)(k * 30 + l * 59 + i1 * 11);
      int j1 = this.spr_u2031_.length;
      int k1 = 0;
      int l1 = -1;

      int i5;
      while (true) {
         if (j1 == k1) {
            i5 = l1;
            break;
         }

         int i2 = (j1 + k1) / 2;
         sprdufa sprdufa = this.spr_u2031_[i2];
         if (short1 == sprdufa.spr_u2031_) {
            if (sprdufa.spr_u203C_ != sprdufa) {
               sprdufa sprdufax = sprdufa;
               int j2 = 765;

               do {
                  int k2;
                  int l2 = (k2 = this.spr_u201D_[sprdufax.spr_u201D_]) >> 16 & 0xFF;
                  int i3 = k2 >> 8 & 0xFF;
                  int j3 = k2 & 0xFF;
                  int k3 = sprrgga.spr_u2538__u224B_/* $VF was: spr┸≋ */(l2 - k);
                  int l3 = sprrgga.spr_u2538__u224B_/* $VF was: spr┸≋ */(i3 - l);
                  int i4 = sprrgga.spr_u2538__u224B_/* $VF was: spr┸≋ */(j3 - i1);
                  int j4;
                  if ((j4 = k3 + l3 + i4) < j2) {
                     j2 = j4;
                     l1 = sprdufax.spr_u201D_;
                  }
               } while ((sprdufax = sprdufax.spr_u203C_).spr_u203C_ != sprdufa.spr_u203C_);

               i5 = l1;
            } else {
               i5 = l1 = sprdufa.spr_u201D_;
            }
            break;
         }

         if (short1 > sprdufa.spr_u2031_) {
            k1 = (int)((j1 + k1) / 2.0 + 0.5);
         } else {
            j1 = i2;
         }
      }

      if (i5 < 0) {
         sprftfa sprftfa;
         if (j1 == this.spr_u2031_.length) {
            sprftfa = this;
            j1--;
         } else {
            if (j1 > 0) {
               int k4 = this.spr_u2031_[j1].spr_u2031_ - short1;
               int l4;
               if ((l4 = short1 - this.spr_u2031_[j1 - 1].spr_u2031_) < k4) {
                  j1--;
               }
            }

            sprftfa = this;
         }

         l1 = sprftfa.spr_u2031_[j1].spr_u201D_;
      }

      return l1;
   }


    private static  boolean spr_uFE34__u2021__uFEFF__u2014_(sprvrx<sprdufa> arg0, sprdufa arg1, boolean arg2) {
        if (!arg2 || arg1.spr_u2031_ > 0) {
            sprvrx<sprdufa> sprvrx2;
            int n;
            block5: {
                int n2 = arg0.size();
                n = 0;
                arg1.spr_u203C_ = arg1;
                while (n2 != n) {
                    sprdufa sprdufa2;
                    int n3 = (n2 + n) / 2;
                    sprdufa sprdufa3 = arg0.spr_u232C__u00A9_(n3);
                    if (arg1.spr_u2031_ > sprdufa3.spr_u2031_) {
                        n = (int)((double)(n2 + n) / 2.0 + 0.5);
                        continue;
                    }
                    if (arg1.spr_u2031_ < sprdufa3.spr_u2031_) {
                        n2 = n3;
                        continue;
                    }
                    n = n3;
                    sprdufa sprdufa4 = sprdufa2 = sprdufa3;
                    while (sprdufa4.spr_u203C_ != sprdufa3) {
                        sprdufa4 = sprdufa2.spr_u203C_;
                    }
                    sprdufa2.spr_u203C_ = arg1;
                    sprvrx2 = arg0;
                    arg1.spr_u203C_ = sprdufa3;
                    break block5;
                }
                sprvrx2 = arg0;
            }
            sprvrx2.spr_u2328__u00A9_(n, arg1);
        }
        return arg2 || arg1.spr_u2031_ == 0;
    }
}
