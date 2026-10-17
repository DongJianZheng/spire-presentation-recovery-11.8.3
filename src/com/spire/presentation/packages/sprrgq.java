package com.spire.presentation.packages;

import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.Proxy.Type;

public final class sprrgq {
   public final sprbfq spr_u203C_;
   public final Proxy spr_u201D_;
   public final InetSocketAddress spr_u2031_;

   public sprbfq spr_u233E__u2534_/* $VF was: spr⌾┴ */() {
      return this.spr_u203C_;
   }

   public InetSocketAddress spr_u2519__u2534_/* $VF was: spr┙┴ */() {
      return this.spr_u2031_;
   }

   public Proxy spr_u2533__u2535_/* $VF was: spr┳┵ */() {
      return this.spr_u201D_;
   }

   public boolean spr_u3028__u2535_/* $VF was: spr〨┵ */() {
      return this.spr_u203C_.spr_u201C_ != null && this.spr_u201D_.type() == Type.HTTP;
   }

   @Override
   public boolean equals(Object object) {
      if (object instanceof sprrgq) {
         sprrgq sprrgq = (sprrgq)object;
         return this.spr_u203C_.equals(sprrgq.spr_u203C_) && this.spr_u201D_.equals(sprrgq.spr_u201D_) && this.spr_u2031_.equals(sprrgq.spr_u2031_);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      int i = 17;
      i = 31 * i + this.spr_u203C_.hashCode();
      i = 31 * i + this.spr_u201D_.hashCode();
      return 31 * i + this.spr_u2031_.hashCode();
   }

   public sprrgq(sprbfq sprbfq, Proxy proxy, InetSocketAddress inetsocketaddress) {
      if (sprbfq == null) {
         throw new NullPointerException(sprzna.spr_u2156__u201C_/* $VF was: spr⅖“ */("homylxz+46)e|ge"));
      }

      if (proxy == null) {
         throw new NullPointerException(sprrfz.spr_u2156__u201C_/* $VF was: spr⅖“ */("\u0012J\r@\u001b\u0018_\u0005BV\u0017T\u000e"));
      }

      if (inetsocketaddress == null) {
         throw new NullPointerException(sprzna.spr_u2156__u201C_/* $VF was: spr⅖“ */("`el\u007fZdj`l\u007fHomylxz+46)e|ge"));
      }

      this.spr_u203C_ = sprbfq;
      this.spr_u201D_ = proxy;
      this.spr_u2031_ = inetsocketaddress;
   }

   public static String spr_u2156__u201C_/* $VF was: spr⅖“ */(String s) {
      int k1 = 4 << 4 ^ 2 << 2 ^ 1;
      int l1 = 5 << 3 ^ 4;
      int i2 = (2 ^ 5) << 3 ^ 3;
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
}
