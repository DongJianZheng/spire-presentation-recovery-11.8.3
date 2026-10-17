package com.spire.presentation.packages;

import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;

public class sprifh extends sprnfh {
   private final boolean spr_u203C_;
   private final int spr_u201D_;
   private final boolean[] spr_u2031_;

   public boolean spr_u2591__u2339_/* $VF was: spr░⌹ */() {
      return this.spr_u203C_;
   }

   public sprifh(InputStream inputstream, sprvlh sprvlh) throws IOException {
      super(inputstream);
      if (!sprvlh.spr_u252A__u232E_/* $VF was: spr┪⌮ */() && sprvlh.spr_u250A__u233A_/* $VF was: spr┊⌺ */() <= 0 && !sprvlh.spr_u2556__u232E_/* $VF was: spr╖⌮ */()) {
         this.spr_u201D_ = 0;
         this.spr_u203C_ = false;
         this.spr_u2031_ = null;
      } else {
         this.spr_u201D_ = this.in.read();
         if (this.spr_u201D_ < 0) {
            throw new EOFException(
               sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                  "\u0017H\u0002U\u0011D\u001b^\u0015\u0010\u0002B\u0017Q\u001fR\u001eURR\u000bD\u0017\u0010\u001dVRC\u0017A\u0007U\u001cS\u0017"
               )
            );
         }

         this.spr_u203C_ = sprvlh.spr_u252A__u232E_/* $VF was: spr┪⌮ */() && (this.spr_u201D_ & 128) == 128;
         boolean[] aboolean1 = new boolean[sprvlh.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().size()];
         boolean flag = true;
         this.spr_u2031_ = aboolean1;
         byte b0 = 0;
         int i = sprvlh.spr_u252A__u232E_/* $VF was: spr┪⌮ */() ? 6 : 7;
         int j = this.spr_u201D_;
         int k = 0;
         Iterator iterator = sprvlh.spr_u21C7__u2018_/* $VF was: spr⇇‘ */().iterator();

         label61:
         while (true) {
            for (Iterator iterator1 = iterator; iterator1.hasNext(); iterator1 = iterator) {
               sprvlh sprvlhx;
               if ((sprvlhx = (sprvlh)iterator.next()).spr_u2583__u232E_/* $VF was: spr▃⌮ */() != sprvhh.spr_u2026_) {
                  if (sprvlhx.spr_u253A__u2339_/* $VF was: spr┺⌹ */() != b0) {
                     return;
                  }

                  if (sprvlhx.spr_u2546__u222B_/* $VF was: spr╆∫ */()) {
                     this.spr_u2031_[k++] = true;
                  } else {
                     if (i < 0) {
                        if ((j = inputstream.read()) < 0) {
                           throw new EOFException(
                              sprkcp.spr_u2156__u201C_/* $VF was: spr⅖“ */(
                                 "\u000f\u001f\u001a\u0002\t\u0013\u0003\t\rG\u0007\u0006\u0019\fJ\u0005\u0013\u0013\u000fG\u0019\u0002\u001b\u0012\u000f\t\t\u0002"
                              )
                           );
                        }

                        i = 7;
                     }

                     boolean[] aboolean = this.spr_u2031_;
                     int l = k;
                     int[] aint = sprnfh.spr_u2519__uFE3C_/* $VF was: spr┙︼ */();
                     k++;
                     aboolean[l] = (j & aint[i]) > 0;
                     i--;
                  }
                  continue label61;
               }
            }

            return;
         }
      }
   }

   @Override
   public String toString() {
      StringBuilder stringbuilder = new StringBuilder();
      stringbuilder.append(sprdyg.spr_u2156__u201C_/* $VF was: spr⅖“ */("c7aZ"));
      stringbuilder.append(this.spr_u2591__u2339_/* $VF was: spr░⌹ */() ? sprkcp.spr_u2156__u201C_/* $VF was: spr⅖“ */("/\u001f\u001eG") : "");
      StringBuilder stringbuilder1;
      if (this.spr_u2031_ == null) {
         stringbuilder1 = stringbuilder;
         stringbuilder.append("*");
      } else {
         int i;
         for (int j = i = 0; j < this.spr_u2031_.length; j = ++i) {
            if (this.spr_u2031_[i]) {
               stringbuilder.append("1");
            } else {
               stringbuilder.append("0");
            }
         }

         stringbuilder1 = stringbuilder;
      }

      stringbuilder1.append(")");
      return stringbuilder.toString();
   }

   public boolean spr_u252B__u232E_/* $VF was: spr┫⌮ */(int i) {
      return this.spr_u2031_[i];
   }

   public static boolean[] spr_u2593__u232E_(com.spire.presentation.packages.sprifh arg0) {
      boolean[] recoveredValue0 = arg0.spr_u2031_;
      return recoveredValue0;
   }

   public static boolean spr_u00AE__u2339_(com.spire.presentation.packages.sprifh arg0) {
      boolean recoveredValue0 = ((com.spire.presentation.packages.sprifh)(arg0)).spr_u203C_;
      return recoveredValue0;
   }
}
